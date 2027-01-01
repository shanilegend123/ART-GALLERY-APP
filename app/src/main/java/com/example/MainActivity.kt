package com.example

import android.graphics.Color
import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.SystemBarStyle
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.animation.Crossfade
import androidx.compose.animation.core.tween
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.BoxWithConstraints
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.WindowInsets
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.statusBars
import androidx.compose.foundation.layout.widthIn
import androidx.compose.foundation.layout.windowInsetsPadding
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.AutoAwesome
import androidx.compose.material3.ExtendedFloatingActionButton
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.CompositionLocalProvider
import androidx.compose.runtime.getValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.LocalLayoutDirection
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.unit.LayoutDirection
import androidx.compose.ui.unit.dp
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import androidx.lifecycle.viewmodel.compose.viewModel
import com.example.data.AppLanguage
import com.example.data.AppScreen
import com.example.data.GalleryData
import com.example.data.GalleryTab
import com.example.ui.components.GalleryBottomNav
import com.example.ui.components.GalleryTopBar
import com.example.ui.screens.AboutScreen
import com.example.ui.screens.ArtAdvisorSheet
import com.example.ui.screens.ArtworkDetailScreen
import com.example.ui.screens.CommissionScreen
import com.example.ui.screens.ContactScreen
import com.example.ui.screens.ExhibitionsScreen
import com.example.ui.screens.FavouritesScreen
import com.example.ui.screens.GalleryScreen
import com.example.ui.screens.HomeScreen
import com.example.ui.theme.AntiqueGold
import com.example.ui.theme.ObsidianEspresso
import com.example.ui.theme.ZarinGalleryTheme
import com.example.viewmodel.GalleryViewModel

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        // STEP 1: Configure Firebase App Check with launch intent before any UI or ViewModels.
        configureAppCheck(this, intent)

        // STEP 2: Enable full edge-to-edge dark luxury system bars.
        enableEdgeToEdge(
            statusBarStyle = SystemBarStyle.dark(Color.TRANSPARENT),
            navigationBarStyle = SystemBarStyle.dark(Color.TRANSPARENT)
        )

        setContent {
            ZarinGalleryApp()
        }
    }
}

@Composable
private fun ZarinGalleryApp(
    viewModel: GalleryViewModel = viewModel()
) {
    val lang by viewModel.language.collectAsStateWithLifecycle()
    val currentScreen by viewModel.currentScreen.collectAsStateWithLifecycle()
    val favouriteIds by viewModel.favouriteIds.collectAsStateWithLifecycle()
    val filteredArtworks by viewModel.filteredArtworks.collectAsStateWithLifecycle()
    val selectedCategory by viewModel.selectedCategory.collectAsStateWithLifecycle()
    val searchQuery by viewModel.searchQuery.collectAsStateWithLifecycle()
    val sortOrder by viewModel.sortOrder.collectAsStateWithLifecycle()
    val enquiryDraft by viewModel.enquiryDraft.collectAsStateWithLifecycle()
    val commissionDraft by viewModel.commissionDraft.collectAsStateWithLifecycle()
    val isAdvisorOpen by viewModel.isAdvisorOpen.collectAsStateWithLifecycle()
    val advisorMessages by viewModel.advisorMessages.collectAsStateWithLifecycle()
    val advisorState by viewModel.advisorState.collectAsStateWithLifecycle()

    val isUrdu = lang == AppLanguage.UR
    val layoutDirection = if (isUrdu) LayoutDirection.Rtl else LayoutDirection.Ltr

    ZarinGalleryTheme(isUrdu = isUrdu) {
        CompositionLocalProvider(LocalLayoutDirection provides layoutDirection) {
            BoxWithConstraints(
                modifier = Modifier
                    .fillMaxSize()
                    .background(ObsidianEspresso)
            ) {
                val isExpanded = maxWidth >= 840.dp
                val activeTab = (currentScreen as? AppScreen.Tab)?.tab
                val showChrome = currentScreen is AppScreen.Tab

                Scaffold(
                    containerColor = ObsidianEspresso,
                    contentWindowInsets = WindowInsets(0, 0, 0, 0),
                    topBar = {
                        if (showChrome) {
                            Box(
                                modifier = Modifier
                                    .fillMaxWidth()
                                    .background(ObsidianEspresso.copy(alpha = 0.94f))
                                    .windowInsetsPadding(WindowInsets.statusBars)
                            ) {
                                GalleryTopBar(
                                    lang = lang,
                                    activeTab = activeTab,
                                    isExpanded = isExpanded,
                                    favouriteCount = favouriteIds.size,
                                    onSelectTab = viewModel::selectTab,
                                    onToggleLanguage = viewModel::toggleLanguage,
                                    onOpenAdvisor = viewModel::openAdvisor
                                )
                            }
                        }
                    },
                    bottomBar = {
                        if (showChrome && !isExpanded) {
                            GalleryBottomNav(
                                activeTab = activeTab,
                                favouriteCount = favouriteIds.size,
                                lang = lang,
                                onSelectTab = viewModel::selectTab
                            )
                        }
                    },
                    floatingActionButton = {
                        if (showChrome && activeTab == GalleryTab.HOME) {
                            ExtendedFloatingActionButton(
                                onClick = viewModel::openAdvisor,
                                containerColor = AntiqueGold,
                                contentColor = ObsidianEspresso,
                                icon = {
                                    Icon(
                                        imageVector = Icons.Filled.AutoAwesome,
                                        contentDescription = null
                                    )
                                },
                                text = {
                                    Text(
                                        text = if (isUrdu) "آرٹ ایڈوائزر" else "Art Advisor",
                                        style = MaterialTheme.typography.labelLarge
                                    )
                                },
                                modifier = Modifier.testTag("fab_art_advisor")
                            )
                        }
                    }
                ) { innerPadding ->
                    Box(
                        modifier = Modifier
                            .fillMaxSize()
                            .padding(top = innerPadding.calculateTopPadding()),
                        contentAlignment = Alignment.TopCenter
                    ) {
                        val contentModifier = if (isExpanded && showChrome) {
                            Modifier
                                .widthIn(max = 1120.dp)
                                .fillMaxSize()
                        } else {
                            Modifier.fillMaxSize()
                        }

                        val tabBottomPadding = PaddingValues(bottom = innerPadding.calculateBottomPadding() + 18.dp)

                        Column(modifier = contentModifier) {
                            Crossfade(
                                targetState = currentScreen,
                                animationSpec = tween(260),
                                label = "screenTransition"
                            ) { screen ->
                                when (screen) {
                                    is AppScreen.Tab -> when (screen.tab) {
                                        GalleryTab.HOME -> HomeScreen(
                                            lang = lang,
                                            favouriteIds = favouriteIds,
                                            onToggleFavourite = viewModel::toggleFavourite,
                                            onOpenArtwork = viewModel::openArtworkDetail,
                                            onOpenCategory = viewModel::openCategoryInGallery,
                                            onOpenAllGallery = { viewModel.selectTab(GalleryTab.GALLERY) },
                                            onOpenExhibitions = { viewModel.selectTab(GalleryTab.EXHIBITIONS) },
                                            onOpenCommission = viewModel::openCommission,
                                            onOpenAbout = viewModel::openAbout,
                                            onOpenAdvisor = viewModel::openAdvisor,
                                            bottomPadding = PaddingValues(bottom = innerPadding.calculateBottomPadding() + 84.dp)
                                        )
                                        GalleryTab.GALLERY -> GalleryScreen(
                                            lang = lang,
                                            artworks = filteredArtworks,
                                            selectedCategory = selectedCategory,
                                            searchQuery = searchQuery,
                                            sortOrder = sortOrder,
                                            favouriteIds = favouriteIds,
                                            onSelectCategory = viewModel::setCategory,
                                            onSearchChange = viewModel::setSearchQuery,
                                            onSortChange = viewModel::setSortOrder,
                                            onResetFilters = viewModel::resetGalleryFilters,
                                            onToggleFavourite = viewModel::toggleFavourite,
                                            onOpenArtwork = viewModel::openArtworkDetail,
                                            bottomPadding = tabBottomPadding
                                        )
                                        GalleryTab.EXHIBITIONS -> ExhibitionsScreen(
                                            lang = lang,
                                            bottomPadding = tabBottomPadding
                                        )
                                        GalleryTab.FAVOURITES -> FavouritesScreen(
                                            lang = lang,
                                            favouriteIds = favouriteIds,
                                            onToggleFavourite = viewModel::toggleFavourite,
                                            onOpenArtwork = viewModel::openArtworkDetail,
                                            onExploreGallery = { viewModel.selectTab(GalleryTab.GALLERY) },
                                            bottomPadding = tabBottomPadding
                                        )
                                        GalleryTab.CONTACT -> ContactScreen(
                                            lang = lang,
                                            draft = enquiryDraft,
                                            onDraftChange = viewModel::updateEnquiryDraft,
                                            onDraftSubmitted = viewModel::clearEnquiryDraft,
                                            onOpenCommission = viewModel::openCommission,
                                            onOpenAbout = viewModel::openAbout,
                                            bottomPadding = tabBottomPadding
                                        )
                                    }
                                    is AppScreen.ArtworkDetail -> {
                                        val art = GalleryData.artworkById(screen.artworkId) ?: GalleryData.artworks.first()
                                        ArtworkDetailScreen(
                                            artwork = art,
                                            lang = lang,
                                            isFavourite = art.id in favouriteIds,
                                            favouriteIds = favouriteIds,
                                            onBack = { viewModel.navigateBack() },
                                            onToggleFavourite = viewModel::toggleFavourite,
                                            onOpenArtwork = viewModel::openArtworkDetail
                                        )
                                    }
                                    is AppScreen.Commission -> CommissionScreen(
                                        lang = lang,
                                        draft = commissionDraft,
                                        onDraftChange = viewModel::updateCommissionDraft,
                                        onDraftSubmitted = viewModel::clearCommissionDraft,
                                        onBack = { viewModel.navigateBack() }
                                    )
                                    is AppScreen.About -> AboutScreen(
                                        lang = lang,
                                        onBack = { viewModel.navigateBack() },
                                        onOpenCommission = viewModel::openCommission
                                    )
                                }
                            }
                        }
                    }
                }

                if (isAdvisorOpen) {
                    ArtAdvisorSheet(
                        lang = lang,
                        messages = advisorMessages,
                        advisorState = advisorState,
                        onSend = viewModel::sendAdvisorMessage,
                        onClear = viewModel::clearAdvisorChat,
                        onOpenArtwork = viewModel::openArtworkDetail,
                        onDismiss = viewModel::closeAdvisor
                    )
                }
            }
        }
    }
}
