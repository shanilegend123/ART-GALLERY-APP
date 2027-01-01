package com.example.ui.screens

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.BoxWithConstraints
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.heightIn
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.lazy.grid.GridCells
import androidx.compose.foundation.lazy.grid.GridItemSpan
import androidx.compose.foundation.lazy.grid.LazyVerticalGrid
import androidx.compose.foundation.lazy.grid.itemsIndexed
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Chat
import androidx.compose.material.icons.outlined.FavoriteBorder
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.unit.dp
import com.example.data.AppLanguage
import com.example.data.GalleryData
import com.example.ui.components.ArtworkCard
import com.example.ui.components.EmptyStateView
import com.example.ui.theme.AntiqueGold
import com.example.ui.theme.MutedParchment
import com.example.ui.theme.ObsidianEspresso
import com.example.ui.theme.WarmIvory
import com.example.util.GalleryActions

@Composable
fun FavouritesScreen(
    lang: AppLanguage,
    favouriteIds: Set<String>,
    onToggleFavourite: (String) -> Unit,
    onOpenArtwork: (String) -> Unit,
    onExploreGallery: () -> Unit,
    bottomPadding: PaddingValues = PaddingValues(bottom = 28.dp)
) {
    val context = LocalContext.current
    val savedArtworks = GalleryData.artworks.filter { it.id in favouriteIds }

    BoxWithConstraints(
        modifier = Modifier
            .fillMaxSize()
            .background(ObsidianEspresso)
    ) {
        val columns = when {
            maxWidth >= 900.dp -> 4
            maxWidth >= 600.dp -> 3
            else -> 2
        }

        LazyVerticalGrid(
            columns = GridCells.Fixed(columns),
            modifier = Modifier.fillMaxSize(),
            contentPadding = PaddingValues(
                start = 16.dp,
                end = 16.dp,
                top = 18.dp,
                bottom = bottomPadding.calculateBottomPadding() + 24.dp
            ),
            horizontalArrangement = Arrangement.spacedBy(12.dp),
            verticalArrangement = Arrangement.spacedBy(14.dp)
        ) {
            item(span = { GridItemSpan(maxLineSpan) }) {
                Column(verticalArrangement = Arrangement.spacedBy(10.dp)) {
                    Column(verticalArrangement = Arrangement.spacedBy(4.dp)) {
                        Text(
                            text = if (lang == AppLanguage.UR) "ذاتی انتخاب" else "YOUR SHORTLIST",
                            style = MaterialTheme.typography.labelMedium,
                            color = AntiqueGold
                        )
                        Text(
                            text = if (lang == AppLanguage.UR) "پسندیدہ فن پارے" else "Favourites",
                            style = MaterialTheme.typography.displayMedium,
                            color = WarmIvory
                        )
                        Text(
                            text = if (lang == AppLanguage.UR) {
                                "${savedArtworks.size} محفوظ فن پارے"
                            } else {
                                "${savedArtworks.size} saved ${if (savedArtworks.size == 1) "piece" else "pieces"} stored on this device."
                            },
                            style = MaterialTheme.typography.bodyMedium,
                            color = MutedParchment
                        )
                    }

                    if (savedArtworks.isNotEmpty()) {
                        Button(
                            onClick = { GalleryActions.shareShortlist(context, savedArtworks, lang) },
                            shape = RoundedCornerShape(8.dp),
                            colors = ButtonDefaults.buttonColors(
                                containerColor = AntiqueGold,
                                contentColor = ObsidianEspresso
                            ),
                            modifier = Modifier
                                .fillMaxWidth()
                                .heightIn(min = 48.dp)
                                .testTag("inquire_shortlist_button")
                        ) {
                            Row(verticalAlignment = Alignment.CenterVertically) {
                                Icon(
                                    imageVector = Icons.Filled.Chat,
                                    contentDescription = null,
                                    modifier = Modifier.size(18.dp)
                                )
                                Spacer(modifier = Modifier.width(8.dp))
                                Text(
                                    text = if (lang == AppLanguage.UR) {
                                        "فہرست پر واٹس ایپ مشورہ لیں"
                                    } else {
                                        "Discuss Shortlist on WhatsApp"
                                    },
                                    style = MaterialTheme.typography.labelLarge
                                )
                            }
                        }
                    }
                }
            }

            if (savedArtworks.isEmpty()) {
                item(span = { GridItemSpan(maxLineSpan) }) {
                    EmptyStateView(
                        icon = Icons.Outlined.FavoriteBorder,
                        title = if (lang == AppLanguage.UR) "ابھی کوئی فن پارہ محفوظ نہیں" else "Your Shortlist is Empty",
                        subtitle = if (lang == AppLanguage.UR) {
                            "گیلری سے اپنے پسندیدہ فن پاروں پر دل کا بٹن دبائیں تاکہ وہ یہاں محفوظ رہیں۔"
                        } else {
                            "Tap the heart icon on any painting to curate your personal collection shortlist."
                        },
                        actionLabel = if (lang == AppLanguage.UR) "گیلری دیکھیں" else "Browse Gallery",
                        onAction = onExploreGallery
                    )
                }
            } else {
                itemsIndexed(savedArtworks, key = { _, art -> art.id }) { idx, art ->
                    ArtworkCard(
                        artwork = art,
                        lang = lang,
                        isFavourite = true,
                        onToggleFavourite = { onToggleFavourite(art.id) },
                        onClick = { onOpenArtwork(art.id) },
                        staggerIndex = idx
                    )
                }
            }
        }
    }
}
