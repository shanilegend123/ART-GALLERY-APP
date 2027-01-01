package com.example.data

import android.util.Log
import com.google.firebase.Firebase
import com.google.firebase.ai.GenerativeModel
import com.google.firebase.ai.ai
import com.google.firebase.ai.type.Content
import com.google.firebase.ai.type.QuotaExceededException
import com.google.firebase.ai.type.RequestTimeoutException
import com.google.firebase.ai.type.ServerException
import com.google.firebase.ai.type.ThinkingLevel
import com.google.firebase.ai.type.content
import com.google.firebase.ai.type.generationConfig
import com.google.firebase.ai.type.thinkingConfig
import kotlinx.coroutines.CancellationException
import kotlinx.coroutines.TimeoutCancellationException
import kotlinx.coroutines.currentCoroutineContext
import kotlinx.coroutines.ensureActive
import kotlinx.coroutines.withTimeout

private const val TAG = "ArtAdvisorService"
private const val PRIMARY_TIMEOUT_MS = 25_000L
private const val FALLBACK_TIMEOUT_MS = 35_000L

private val TRANSIENT_HTTP_STATUS_REGEX = Regex("\\b(?:429|503|504)\\b")
private val NON_TRANSIENT_HTTP_STATUS_REGEX = Regex("\\b(?:400|401|403)\\b")
private val TRANSIENT_SERVER_ERROR_PHRASES = listOf(
    "unavailable",
    "overloaded",
    "high demand",
    "resource exhausted",
    "resource_exhausted",
    "quota",
    "rate limit",
    "too many requests",
    "deadline exceeded",
)

val RECOMMENDED_ID_REGEX = Regex("\\[REC:([A-Z0-9,\\s-]+)]")

/**
 * Isolated Gemini AI Art Advisor service backed by Firebase AI Logic.
 * Grounds every answer in Zarin Gallery's local catalog and recommends real artwork IDs.
 */
class ArtAdvisorService {

    private fun buildCatalogContext(): String = buildString {
        appendLine("You are the senior Art Advisor and Curator at Zarin Gallery in Gulberg III, Lahore, Pakistan.")
        appendLine("Recommend ONLY artworks from the gallery catalog below based on the visitor's room, lighting, wall size, mood, taste, and PKR budget.")
        appendLine("Keep responses warm, refined, concise (3–6 short sentences or bullet reasons). Explain briefly why each suggested work suits their space.")
        appendLine("Prefer Available works, mention if a piece is Reserved or Sold.")
        appendLine("If the user writes in Urdu (or requests Urdu), reply in polished Urdu. Otherwise reply in refined English.")
        appendLine("ALWAYS end your message with a single line listing the 1 to 3 recommended artwork IDs strictly in this format: [REC:ZG-001,ZG-004]")
        appendLine("If no artwork fits closely, still mention our Custom Commission service.")
        appendLine()
        appendLine("CATALOG:")
        GalleryData.artworks.forEach { art ->
            appendLine(
                "- ${art.id} | ${art.titleEn} by ${art.artistEn} | ${art.category.name} | " +
                    "${art.dimensionsInches} | ${art.year} | PKR ${art.pricePkr} | ${art.status.name} | " +
                    "Palette: ${art.paletteTags.joinToString(", ")} | ${art.descriptionEn}"
            )
        }
    }

    private fun createModel(modelName: String, level: ThinkingLevel): GenerativeModel =
        Firebase.ai.generativeModel(
            modelName = modelName,
            generationConfig = generationConfig {
                temperature = 0.7f
                maxOutputTokens = 1024
                thinkingConfig = thinkingConfig {
                    thinkingLevel = level
                }
            },
            systemInstruction = content {
                text(buildCatalogContext())
            }
        )

    private val primaryModel by lazy {
        // gemini-4-hydrogen rejects MINIMAL with HTTP 400; LOW keeps latency crisp.
        createModel(modelName = "gemini-4-hydrogen", level = ThinkingLevel.LOW)
    }

    private val fallbackModel by lazy {
        createModel(modelName = "gemini-3.5-flash-lite", level = ThinkingLevel.MINIMAL)
    }

    private fun isTransientAiFailure(e: Exception): Boolean {
        if (e is RequestTimeoutException || e is QuotaExceededException) {
            return true
        }
        if (e is ServerException) {
            val message = e.message.orEmpty().lowercase()
            if ("app check" in message || NON_TRANSIENT_HTTP_STATUS_REGEX.containsMatchIn(message)) {
                return false
            }
            return TRANSIENT_HTTP_STATUS_REGEX.containsMatchIn(message) ||
                TRANSIENT_SERVER_ERROR_PHRASES.any { phrase -> phrase in message }
        }
        return false
    }

    private suspend fun <T> runWithFallback(
        block: suspend (GenerativeModel) -> T
    ): T {
        try {
            return withTimeout(PRIMARY_TIMEOUT_MS) { block(primaryModel) }
        } catch (e: TimeoutCancellationException) {
            currentCoroutineContext().ensureActive()
            Log.w(TAG, "Primary model timed out after ${PRIMARY_TIMEOUT_MS}ms; falling back", e)
        } catch (e: CancellationException) {
            throw e
        } catch (e: Exception) {
            if (!isTransientAiFailure(e)) {
                throw e
            }
            Log.w(TAG, "Primary model hit transient failure; falling back", e)
        }
        return withTimeout(FALLBACK_TIMEOUT_MS) { block(fallbackModel) }
    }

    suspend fun streamAdvisorReply(
        history: List<AdvisorMessage>,
        userMessage: String,
        language: AppLanguage,
        onPartialText: (visibleText: String) -> Unit
    ): AdvisorReply {
        val chatHistory: List<Content> = history
            .filter { it.text.isNotBlank() && !it.isStreaming }
            .takeLast(8)
            .map { msg ->
                val role = if (msg.isUser) "user" else "model"
                content(role) { text(msg.text) }
            }

        val promptWithLangHint = if (language == AppLanguage.UR) {
            "$userMessage\n(Please respond in Urdu.)"
        } else {
            userMessage
        }

        val fullText = runWithFallback { model ->
            val chat = model.startChat(history = chatHistory)
            val buffer = StringBuilder()
            chat.sendMessageStream(promptWithLangHint).collect { chunk ->
                val delta = chunk.text
                if (!delta.isNullOrEmpty()) {
                    buffer.append(delta)
                    onPartialText(stripRecommendationTag(buffer.toString()))
                }
            }
            buffer.toString()
        }

        val ids = parseRecommendedIds(fullText)
        val cleanText = stripRecommendationTag(fullText)
        return AdvisorReply(cleanText = cleanText, recommendedIds = ids)
    }

    private fun parseRecommendedIds(raw: String): List<String> {
        val match = RECOMMENDED_ID_REGEX.find(raw) ?: return emptyList()
        return match.groupValues[1]
            .split(",")
            .map { it.trim() }
            .filter { id -> GalleryData.artworkById(id) != null }
            .distinct()
            .take(3)
    }

    private fun stripRecommendationTag(raw: String): String =
        raw.replace(RECOMMENDED_ID_REGEX, "")
            .replace(Regex("\\[REC:[^\\]]*$"), "")
            .trim()
}

data class AdvisorReply(
    val cleanText: String,
    val recommendedIds: List<String>
)
