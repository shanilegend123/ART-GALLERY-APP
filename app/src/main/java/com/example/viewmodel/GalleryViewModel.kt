package com.example.viewmodel

import android.app.Application
import android.util.Log
import androidx.lifecycle.AndroidViewModel
import androidx.lifecycle.viewModelScope
import com.example.data.AdvisorMessage
import com.example.data.AdvisorUiState
import com.example.data.AppLanguage
import com.example.data.AppScreen
import com.example.data.ArtAdvisorService
import com.example.data.Artwork
import com.example.data.ArtworkCategory
import com.example.data.CommissionDraft
import com.example.data.EnquiryDraft
import com.example.data.GalleryData
import com.example.data.GallerySort
import com.example.data.GalleryTab
import com.example.data.PreferencesStore
import kotlinx.coroutines.CancellationException
import kotlinx.coroutines.TimeoutCancellationException
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.SharingStarted
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.combine
import kotlinx.coroutines.flow.stateIn
import kotlinx.coroutines.launch
import java.util.UUID

private const val TAG = "GalleryViewModel"

class GalleryViewModel(application: Application) : AndroidViewModel(application) {

    private val prefs = PreferencesStore(application.applicationContext)
    private val advisorService = ArtAdvisorService()

    val favouriteIds: StateFlow<Set<String>> = prefs.favouriteIds
        .stateIn(viewModelScope, SharingStarted.WhileSubscribed(5_000), setOf("ZG-001", "ZG-004"))

    val language: StateFlow<AppLanguage> = prefs.language
        .stateIn(viewModelScope, SharingStarted.WhileSubscribed(5_000), AppLanguage.EN)

    val enquiryDraft: StateFlow<EnquiryDraft> = prefs.enquiryDraft
        .stateIn(viewModelScope, SharingStarted.WhileSubscribed(5_000), EnquiryDraft())

    val commissionDraft: StateFlow<CommissionDraft> = prefs.commissionDraft
        .stateIn(viewModelScope, SharingStarted.WhileSubscribed(5_000), CommissionDraft())

    private val _selectedCategory = MutableStateFlow(ArtworkCategory.ALL)
    val selectedCategory: StateFlow<ArtworkCategory> = _selectedCategory.asStateFlow()

    private val _searchQuery = MutableStateFlow("")
    val searchQuery: StateFlow<String> = _searchQuery.asStateFlow()

    private val _sortOrder = MutableStateFlow(GallerySort.NEWEST)
    val sortOrder: StateFlow<GallerySort> = _sortOrder.asStateFlow()

    private val _backStack = MutableStateFlow<List<AppScreen>>(listOf(AppScreen.Tab(GalleryTab.HOME)))
    val currentScreen: StateFlow<AppScreen> = _backStack
        .combine(_backStack) { stack, _ -> stack.lastOrNull() ?: AppScreen.Tab(GalleryTab.HOME) }
        .stateIn(viewModelScope, SharingStarted.WhileSubscribed(5_000), AppScreen.Tab(GalleryTab.HOME))

    val canNavigateBack: StateFlow<Boolean> = _backStack
        .combine(_backStack) { stack, _ -> stack.size > 1 }
        .stateIn(viewModelScope, SharingStarted.WhileSubscribed(5_000), false)

    val filteredArtworks: StateFlow<List<Artwork>> = combine(
        _selectedCategory,
        _searchQuery,
        _sortOrder,
        language
    ) { category, query, sort, lang ->
        val trimmed = query.trim().lowercase()
        GalleryData.artworks
            .filter { art ->
                (category == ArtworkCategory.ALL || art.category == category) &&
                    (trimmed.isEmpty() ||
                        art.titleEn.lowercase().contains(trimmed) ||
                        art.titleUr.lowercase().contains(trimmed) ||
                        art.artistEn.lowercase().contains(trimmed) ||
                        art.artistUr.lowercase().contains(trimmed) ||
                        art.mediumEn.lowercase().contains(trimmed) ||
                        art.id.lowercase().contains(trimmed) ||
                        art.paletteTags.any { it.contains(trimmed) } ||
                        GalleryData.categoryLabel(art.category, lang).lowercase().contains(trimmed))
            }
            .let { list ->
                when (sort) {
                    GallerySort.NEWEST -> list.sortedByDescending { it.year }
                    GallerySort.PRICE_LOW -> list.sortedBy { it.pricePkr }
                    GallerySort.PRICE_HIGH -> list.sortedByDescending { it.pricePkr }
                    GallerySort.SIZE_LARGEST -> list.sortedByDescending { it.areaSqInches }
                }
            }
    }.stateIn(viewModelScope, SharingStarted.WhileSubscribed(5_000), GalleryData.artworks)

    private val _isAdvisorOpen = MutableStateFlow(false)
    val isAdvisorOpen: StateFlow<Boolean> = _isAdvisorOpen.asStateFlow()

    private val _advisorMessages = MutableStateFlow<List<AdvisorMessage>>(emptyList())
    val advisorMessages: StateFlow<List<AdvisorMessage>> = _advisorMessages.asStateFlow()

    private val _advisorState = MutableStateFlow<AdvisorUiState>(AdvisorUiState.Idle)
    val advisorState: StateFlow<AdvisorUiState> = _advisorState.asStateFlow()

    fun selectTab(tab: GalleryTab) {
        _backStack.value = listOf(AppScreen.Tab(tab))
    }

    fun openCategoryInGallery(category: ArtworkCategory) {
        _selectedCategory.value = category
        _backStack.value = listOf(AppScreen.Tab(GalleryTab.GALLERY))
    }

    fun openArtworkDetail(artworkId: String) {
        val current = _backStack.value
        if (current.lastOrNull() == AppScreen.ArtworkDetail(artworkId)) return
        _backStack.value = current + AppScreen.ArtworkDetail(artworkId)
    }

    fun openCommission() {
        val current = _backStack.value
        if (current.lastOrNull() == AppScreen.Commission) return
        _backStack.value = current + AppScreen.Commission
    }

    fun openAbout() {
        val current = _backStack.value
        if (current.lastOrNull() == AppScreen.About) return
        _backStack.value = current + AppScreen.About
    }

    fun navigateBack(): Boolean {
        val current = _backStack.value
        if (current.size <= 1) return false
        _backStack.value = current.dropLast(1)
        return true
    }

    fun setCategory(category: ArtworkCategory) {
        _selectedCategory.value = category
    }

    fun setSearchQuery(query: String) {
        _searchQuery.value = query
    }

    fun setSortOrder(sort: GallerySort) {
        _sortOrder.value = sort
    }

    fun resetGalleryFilters() {
        _selectedCategory.value = ArtworkCategory.ALL
        _searchQuery.value = ""
        _sortOrder.value = GallerySort.NEWEST
    }

    fun toggleFavourite(artworkId: String) {
        viewModelScope.launch {
            prefs.toggleFavourite(artworkId)
        }
    }

    fun toggleLanguage() {
        viewModelScope.launch {
            val next = if (language.value == AppLanguage.EN) AppLanguage.UR else AppLanguage.EN
            prefs.setLanguage(next)
        }
    }

    fun updateEnquiryDraft(draft: EnquiryDraft) {
        viewModelScope.launch {
            prefs.saveEnquiryDraft(draft)
        }
    }

    fun clearEnquiryDraft() {
        viewModelScope.launch {
            prefs.clearEnquiryDraft()
        }
    }

    fun updateCommissionDraft(draft: CommissionDraft) {
        viewModelScope.launch {
            prefs.saveCommissionDraft(draft)
        }
    }

    fun clearCommissionDraft() {
        viewModelScope.launch {
            prefs.clearCommissionDraft()
        }
    }

    fun openAdvisor() {
        _isAdvisorOpen.value = true
    }

    fun closeAdvisor() {
        _isAdvisorOpen.value = false
    }

    fun clearAdvisorChat() {
        _advisorMessages.value = emptyList()
        _advisorState.value = AdvisorUiState.Idle
    }

    fun sendAdvisorMessage(rawPrompt: String) {
        val prompt = rawPrompt.trim()
        if (prompt.isEmpty() || _advisorState.value == AdvisorUiState.Thinking) return

        val historySnapshot = _advisorMessages.value
        val userMsg = AdvisorMessage(
            id = UUID.randomUUID().toString(),
            isUser = true,
            text = prompt
        )
        val assistantId = UUID.randomUUID().toString()
        val streamingPlaceholder = AdvisorMessage(
            id = assistantId,
            isUser = false,
            text = "",
            isStreaming = true
        )

        _advisorMessages.value = historySnapshot + userMsg + streamingPlaceholder
        _advisorState.value = AdvisorUiState.Thinking

        viewModelScope.launch {
            try {
                val reply = advisorService.streamAdvisorReply(
                    history = historySnapshot,
                    userMessage = prompt,
                    language = language.value,
                    onPartialText = { partial ->
                        _advisorMessages.value = _advisorMessages.value.map { msg ->
                            if (msg.id == assistantId) {
                                msg.copy(text = partial, isStreaming = true)
                            } else {
                                msg
                            }
                        }
                    }
                )
                if (reply.cleanText.isBlank()) {
                    _advisorMessages.value = _advisorMessages.value.filterNot { it.id == assistantId }
                    _advisorState.value = AdvisorUiState.Error(
                        if (language.value == AppLanguage.UR) {
                            "اسسٹنٹ کی جانب سے کوئی جواب موصول نہیں ہوا۔ براہ کرم دوبارہ کوشش کریں۔"
                        } else {
                            "The Art Advisor returned an empty response. Please try again."
                        }
                    )
                } else {
                    _advisorMessages.value = _advisorMessages.value.map { msg ->
                        if (msg.id == assistantId) {
                            msg.copy(
                                text = reply.cleanText,
                                recommendedIds = reply.recommendedIds,
                                isStreaming = false
                            )
                        } else {
                            msg
                        }
                    }
                    _advisorState.value = AdvisorUiState.Idle
                }
            } catch (e: TimeoutCancellationException) {
                Log.e(TAG, "Art advisor timed out", e)
                _advisorMessages.value = _advisorMessages.value.filterNot { it.id == assistantId }
                _advisorState.value = AdvisorUiState.Error(
                    if (language.value == AppLanguage.UR) {
                        "درخواست کا وقت ختم ہو گیا۔ براہ کرم دوبارہ کوشش کریں۔"
                    } else {
                        "Request timed out. Please check your connection and try again."
                    }
                )
            } catch (e: CancellationException) {
                throw e
            } catch (e: Exception) {
                Log.e(TAG, "Art advisor request failed", e)
                _advisorMessages.value = _advisorMessages.value.filterNot { it.id == assistantId }
                val fallbackMsg = if (language.value == AppLanguage.UR) {
                    "آرٹ ایڈوائزر سے رابطہ نہ ہو سکا: ${e.localizedMessage ?: "نامعلوم خرابی"}"
                } else {
                    e.localizedMessage ?: "Unable to reach the Art Advisor. Please try again."
                }
                _advisorState.value = AdvisorUiState.Error(fallbackMsg)
            }
        }
    }
}
