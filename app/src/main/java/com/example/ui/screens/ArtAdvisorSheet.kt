package com.example.ui.screens

import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.ExperimentalLayoutApi
import androidx.compose.foundation.layout.FlowRow
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxHeight
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.heightIn
import androidx.compose.foundation.layout.imePadding
import androidx.compose.foundation.layout.navigationBarsPadding
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.lazy.rememberLazyListState
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.ArrowForward
import androidx.compose.material.icons.automirrored.filled.Send
import androidx.compose.material.icons.filled.AutoAwesome
import androidx.compose.material.icons.filled.Close
import androidx.compose.material.icons.filled.DeleteOutline
import androidx.compose.material.icons.filled.ErrorOutline
import androidx.compose.material3.CircularProgressIndicator
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.HorizontalDivider
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.ModalBottomSheet
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.OutlinedTextFieldDefaults
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.material3.rememberModalBottomSheetState
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.saveable.rememberSaveable
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.data.AdvisorMessage
import com.example.data.AdvisorUiState
import com.example.data.AppLanguage
import com.example.data.Artwork
import com.example.data.GalleryData
import com.example.ui.components.GalleryImage
import com.example.ui.components.StatusBadge
import com.example.ui.theme.AntiqueGold
import com.example.ui.theme.DeepWalnut
import com.example.ui.theme.ElevatedBronze
import com.example.ui.theme.ErrorTerracotta
import com.example.ui.theme.GoldBorderSubtle
import com.example.ui.theme.GoldWash
import com.example.ui.theme.HairlineUmber
import com.example.ui.theme.MutedParchment
import com.example.ui.theme.ObsidianEspresso
import com.example.ui.theme.QuietStone
import com.example.ui.theme.WarmIvory

@OptIn(ExperimentalMaterial3Api::class, ExperimentalLayoutApi::class)
@Composable
fun ArtAdvisorSheet(
    lang: AppLanguage,
    messages: List<AdvisorMessage>,
    advisorState: AdvisorUiState,
    onSend: (String) -> Unit,
    onClear: () -> Unit,
    onOpenArtwork: (String) -> Unit,
    onDismiss: () -> Unit
) {
    val sheetState = rememberModalBottomSheetState(skipPartiallyExpanded = true)
    var inputText by rememberSaveable { mutableStateOf("") }
    val listState = rememberLazyListState()

    val starters = if (lang == AppLanguage.UR) {
        listOf(
            "گرم لکڑی کے ڈرائنگ روم کے لیے سنہری فن پارہ تجویز کریں",
            "150,000 روپے کے اندر بہترین انتخاب",
            "مطالعہ گاہ کے لیے خطاطی کا فن پارہ"
        )
    } else {
        listOf(
            "Warm living room with walnut furniture, budget PKR 350k",
            "Calligraphy statement piece under PKR 300,000",
            "Compact landscape gift under PKR 150,000"
        )
    }

    LaunchedEffect(messages.size, messages.lastOrNull()?.text?.length) {
        if (messages.isNotEmpty()) {
            listState.animateScrollToItem(messages.lastIndex)
        }
    }

    ModalBottomSheet(
        onDismissRequest = onDismiss,
        sheetState = sheetState,
        containerColor = DeepWalnut,
        dragHandle = null
    ) {
        Column(
            modifier = Modifier
                .fillMaxWidth()
                .fillMaxHeight(0.88f)
                .navigationBarsPadding()
                .imePadding()
        ) {
            // Header
            Row(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(horizontal = 16.dp, vertical = 14.dp),
                verticalAlignment = Alignment.CenterVertically,
                horizontalArrangement = Arrangement.SpaceBetween
            ) {
                Row(
                    verticalAlignment = Alignment.CenterVertically,
                    horizontalArrangement = Arrangement.spacedBy(10.dp)
                ) {
                    Box(
                        modifier = Modifier
                            .size(40.dp)
                            .clip(CircleShape)
                            .background(GoldWash)
                            .border(0.75.dp, GoldBorderSubtle, CircleShape),
                        contentAlignment = Alignment.Center
                    ) {
                        Icon(
                            imageVector = Icons.Filled.AutoAwesome,
                            contentDescription = null,
                            tint = AntiqueGold,
                            modifier = Modifier.size(20.dp)
                        )
                    }
                    Column {
                        Text(
                            text = if (lang == AppLanguage.UR) "آرٹ ایڈوائزر" else "Art Advisor",
                            style = MaterialTheme.typography.titleLarge,
                            color = WarmIvory
                        )
                        Text(
                            text = if (lang == AppLanguage.UR) "زرین گیلری کیوریٹر" else "Powered by Gemini • Zarin Catalog",
                            style = MaterialTheme.typography.labelSmall,
                            color = QuietStone
                        )
                    }
                }

                Row(verticalAlignment = Alignment.CenterVertically) {
                    if (messages.isNotEmpty()) {
                        IconButton(onClick = onClear) {
                            Icon(
                                imageVector = Icons.Filled.DeleteOutline,
                                contentDescription = if (lang == AppLanguage.UR) "چیٹ صاف کریں" else "Clear chat",
                                tint = MutedParchment
                            )
                        }
                    }
                    IconButton(onClick = onDismiss, modifier = Modifier.testTag("close_advisor_button")) {
                        Icon(
                            imageVector = Icons.Filled.Close,
                            contentDescription = if (lang == AppLanguage.UR) "بند کریں" else "Close",
                            tint = WarmIvory
                        )
                    }
                }
            }
            HorizontalDivider(thickness = 0.75.dp, color = HairlineUmber)

            // Messages area
            LazyColumn(
                state = listState,
                modifier = Modifier
                    .weight(1f)
                    .fillMaxWidth()
                    .background(ObsidianEspresso),
                contentPadding = PaddingValues(16.dp),
                verticalArrangement = Arrangement.spacedBy(14.dp)
            ) {
                if (messages.isEmpty()) {
                    item {
                        Column(
                            modifier = Modifier
                                .fillMaxWidth()
                                .padding(top = 12.dp),
                            verticalArrangement = Arrangement.spacedBy(14.dp)
                        ) {
                            Text(
                                text = if (lang == AppLanguage.UR) {
                                    "اپنا کمرہ، دیوار کا رنگ اور بجٹ بتائیں — میں ہمارے 12 فن پاروں میں سے بہترین انتخاب تجویز کروں گا۔"
                                } else {
                                    "Tell me about your room, lighting, colour palette, and budget — I'll recommend pieces directly from our Lahore collection."
                                },
                                style = MaterialTheme.typography.bodyLarge,
                                color = MutedParchment
                            )
                            Text(
                                text = if (lang == AppLanguage.UR) "تجاویز آزمائیں" else "TRY ASKING",
                                style = MaterialTheme.typography.labelSmall,
                                color = AntiqueGold
                            )
                            FlowRow(
                                horizontalArrangement = Arrangement.spacedBy(8.dp),
                                verticalArrangement = Arrangement.spacedBy(8.dp)
                            ) {
                                starters.forEach { prompt ->
                                    Surface(
                                        modifier = Modifier
                                            .heightIn(min = 48.dp)
                                            .clickable { onSend(prompt) },
                                        shape = RoundedCornerShape(10.dp),
                                        color = DeepWalnut,
                                        border = BorderStroke(0.8.dp, GoldBorderSubtle)
                                    ) {
                                        Box(
                                            contentAlignment = Alignment.CenterStart,
                                            modifier = Modifier.padding(horizontal = 14.dp, vertical = 10.dp)
                                        ) {
                                            Text(
                                                text = prompt,
                                                style = MaterialTheme.typography.bodySmall,
                                                color = WarmIvory
                                            )
                                        }
                                    }
                                }
                            }
                        }
                    }
                }

                items(messages, key = { it.id }) { msg ->
                    ChatBubble(
                        message = msg,
                        lang = lang,
                        onOpenArtwork = { id ->
                            onDismiss()
                            onOpenArtwork(id)
                        }
                    )
                }

                if (advisorState is AdvisorUiState.Error) {
                    item {
                        Surface(
                            modifier = Modifier.fillMaxWidth(),
                            shape = RoundedCornerShape(10.dp),
                            color = ErrorTerracotta.copy(alpha = 0.14f),
                            border = BorderStroke(0.8.dp, ErrorTerracotta.copy(alpha = 0.6f))
                        ) {
                            Row(
                                modifier = Modifier.padding(12.dp),
                                horizontalArrangement = Arrangement.spacedBy(10.dp),
                                verticalAlignment = Alignment.CenterVertically
                            ) {
                                Icon(
                                    imageVector = Icons.Filled.ErrorOutline,
                                    contentDescription = null,
                                    tint = ErrorTerracotta,
                                    modifier = Modifier.size(20.dp)
                                )
                                Text(
                                    text = advisorState.message,
                                    style = MaterialTheme.typography.bodySmall,
                                    color = WarmIvory
                                )
                            }
                        }
                    }
                }
            }

            HorizontalDivider(thickness = 0.75.dp, color = HairlineUmber)

            // Input bar
            Row(
                modifier = Modifier
                    .fillMaxWidth()
                    .background(DeepWalnut)
                    .padding(horizontal = 12.dp, vertical = 10.dp),
                verticalAlignment = Alignment.CenterVertically,
                horizontalArrangement = Arrangement.spacedBy(8.dp)
            ) {
                OutlinedTextField(
                    value = inputText,
                    onValueChange = { inputText = it },
                    placeholder = {
                        Text(
                            text = if (lang == AppLanguage.UR) "اپنا کمرہ اور بجٹ بیان کریں..." else "Describe your space & budget...",
                            color = QuietStone,
                            style = MaterialTheme.typography.bodyMedium
                        )
                    },
                    maxLines = 3,
                    shape = RoundedCornerShape(24.dp),
                    colors = OutlinedTextFieldDefaults.colors(
                        focusedBorderColor = AntiqueGold,
                        unfocusedBorderColor = HairlineUmber,
                        focusedContainerColor = ObsidianEspresso,
                        unfocusedContainerColor = ObsidianEspresso,
                        focusedTextColor = WarmIvory,
                        unfocusedTextColor = WarmIvory,
                        cursorColor = AntiqueGold
                    ),
                    modifier = Modifier
                        .weight(1f)
                        .testTag("advisor_input")
                )

                val isBusy = advisorState == AdvisorUiState.Thinking
                val canSend = inputText.isNotBlank() && !isBusy

                Surface(
                    modifier = Modifier
                        .size(48.dp)
                        .clip(CircleShape)
                        .testTag("advisor_send_button")
                        .clickable(enabled = canSend) {
                            val toSend = inputText
                            inputText = ""
                            onSend(toSend)
                        },
                    color = if (canSend) AntiqueGold else ElevatedBronze
                ) {
                    Box(contentAlignment = Alignment.Center) {
                        if (isBusy) {
                            CircularProgressIndicator(
                                modifier = Modifier.size(20.dp),
                                color = AntiqueGold,
                                strokeWidth = 2.dp
                            )
                        } else {
                            Icon(
                                imageVector = Icons.AutoMirrored.Filled.Send,
                                contentDescription = if (lang == AppLanguage.UR) "بھیجیں" else "Send",
                                tint = if (canSend) ObsidianEspresso else QuietStone,
                                modifier = Modifier.size(20.dp)
                            )
                        }
                    }
                }
            }
        }
    }
}

@Composable
private fun ChatBubble(
    message: AdvisorMessage,
    lang: AppLanguage,
    onOpenArtwork: (String) -> Unit
) {
    Column(
        modifier = Modifier.fillMaxWidth(),
        horizontalAlignment = if (message.isUser) Alignment.End else Alignment.Start,
        verticalArrangement = Arrangement.spacedBy(8.dp)
    ) {
        Surface(
            modifier = Modifier.fillMaxWidth(0.88f),
            shape = RoundedCornerShape(
                topStart = 14.dp,
                topEnd = 14.dp,
                bottomStart = if (message.isUser) 14.dp else 4.dp,
                bottomEnd = if (message.isUser) 4.dp else 14.dp
            ),
            color = if (message.isUser) GoldWash else DeepWalnut,
            border = BorderStroke(
                width = 0.8.dp,
                color = if (message.isUser) GoldBorderSubtle else HairlineUmber
            )
        ) {
            if (message.text.isBlank() && message.isStreaming) {
                Row(
                    modifier = Modifier.padding(14.dp),
                    verticalAlignment = Alignment.CenterVertically,
                    horizontalArrangement = Arrangement.spacedBy(10.dp)
                ) {
                    CircularProgressIndicator(
                        modifier = Modifier.size(16.dp),
                        color = AntiqueGold,
                        strokeWidth = 2.dp
                    )
                    Text(
                        text = if (lang == AppLanguage.UR) "مجموعے کا جائزہ لیا جا رہا ہے..." else "Curating recommendations...",
                        style = MaterialTheme.typography.bodySmall,
                        color = MutedParchment
                    )
                }
            } else {
                Text(
                    text = message.text,
                    style = MaterialTheme.typography.bodyMedium,
                    color = WarmIvory,
                    modifier = Modifier.padding(horizontal = 14.dp, vertical = 12.dp)
                )
            }
        }

        // Interactive artwork recommendation cards linked directly to detail screen
        if (!message.isUser && message.recommendedIds.isNotEmpty()) {
            val recommendedWorks = message.recommendedIds.mapNotNull { GalleryData.artworkById(it) }
            Column(
                modifier = Modifier.fillMaxWidth(0.92f),
                verticalArrangement = Arrangement.spacedBy(8.dp)
            ) {
                recommendedWorks.forEach { artwork ->
                    RecommendedArtworkRow(
                        artwork = artwork,
                        lang = lang,
                        onClick = { onOpenArtwork(artwork.id) }
                    )
                }
            }
        }
    }
}

@Composable
private fun RecommendedArtworkRow(
    artwork: Artwork,
    lang: AppLanguage,
    onClick: () -> Unit
) {
    Surface(
        modifier = Modifier
            .fillMaxWidth()
            .clickable(onClick = onClick),
        shape = RoundedCornerShape(10.dp),
        color = ElevatedBronze,
        border = BorderStroke(0.85.dp, GoldBorderSubtle)
    ) {
        Row(
            modifier = Modifier
                .fillMaxWidth()
                .padding(8.dp),
            verticalAlignment = Alignment.CenterVertically,
            horizontalArrangement = Arrangement.spacedBy(12.dp)
        ) {
            GalleryImage(
                drawableRes = artwork.drawableRes,
                imageUrl = artwork.imageUrl,
                contentDescription = artwork.title(lang),
                modifier = Modifier
                    .size(64.dp)
                    .clip(RoundedCornerShape(6.dp))
            )
            Column(
                modifier = Modifier.weight(1f),
                verticalArrangement = Arrangement.spacedBy(2.dp)
            ) {
                Text(
                    text = artwork.title(lang),
                    style = MaterialTheme.typography.titleLarge.copy(fontSize = 16.sp, lineHeight = 20.sp),
                    color = WarmIvory,
                    maxLines = 1,
                    overflow = TextOverflow.Ellipsis
                )
                Text(
                    text = "${artwork.artist(lang)} • ${artwork.dimensionsInches}",
                    style = MaterialTheme.typography.bodySmall,
                    color = QuietStone,
                    maxLines = 1,
                    overflow = TextOverflow.Ellipsis
                )
                Spacer(modifier = Modifier.height(2.dp))
                Row(
                    verticalAlignment = Alignment.CenterVertically,
                    horizontalArrangement = Arrangement.spacedBy(8.dp)
                ) {
                    Text(
                        text = GalleryData.formatPkr(artwork.pricePkr, lang),
                        style = MaterialTheme.typography.labelMedium.copy(fontWeight = FontWeight.SemiBold),
                        color = AntiqueGold
                    )
                    StatusBadge(status = artwork.status, lang = lang)
                }
            }
            Icon(
                imageVector = Icons.AutoMirrored.Filled.ArrowForward,
                contentDescription = "Open artwork",
                tint = AntiqueGold,
                modifier = Modifier
                    .padding(end = 4.dp)
                    .size(18.dp)
            )
        }
    }
}
