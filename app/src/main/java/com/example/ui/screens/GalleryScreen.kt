package com.example.ui.screens

import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.BoxWithConstraints
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.heightIn
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.lazy.grid.GridCells
import androidx.compose.foundation.lazy.grid.GridItemSpan
import androidx.compose.foundation.lazy.grid.LazyVerticalGrid
import androidx.compose.foundation.lazy.grid.itemsIndexed
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Close
import androidx.compose.material.icons.filled.Search
import androidx.compose.material.icons.filled.Sort
import androidx.compose.material.icons.outlined.SearchOff
import androidx.compose.material3.DropdownMenu
import androidx.compose.material3.DropdownMenuItem
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.OutlinedTextFieldDefaults
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.unit.dp
import com.example.data.AppLanguage
import com.example.data.Artwork
import com.example.data.ArtworkCategory
import com.example.data.GalleryData
import com.example.data.GallerySort
import com.example.ui.components.ArtworkCard
import com.example.ui.components.CategoryChipRow
import com.example.ui.components.EmptyStateView
import com.example.ui.theme.AntiqueGold
import com.example.ui.theme.DeepWalnut
import com.example.ui.theme.ElevatedBronze
import com.example.ui.theme.HairlineUmber
import com.example.ui.theme.MutedParchment
import com.example.ui.theme.ObsidianEspresso
import com.example.ui.theme.QuietStone
import com.example.ui.theme.WarmIvory

@Composable
fun GalleryScreen(
    lang: AppLanguage,
    artworks: List<Artwork>,
    selectedCategory: ArtworkCategory,
    searchQuery: String,
    sortOrder: GallerySort,
    favouriteIds: Set<String>,
    onSelectCategory: (ArtworkCategory) -> Unit,
    onSearchChange: (String) -> Unit,
    onSortChange: (GallerySort) -> Unit,
    onResetFilters: () -> Unit,
    onToggleFavourite: (String) -> Unit,
    onOpenArtwork: (String) -> Unit,
    bottomPadding: PaddingValues = PaddingValues(bottom = 28.dp)
) {
    var sortMenuExpanded by remember { mutableStateOf(false) }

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
                Column(verticalArrangement = Arrangement.spacedBy(14.dp)) {
                    Column(verticalArrangement = Arrangement.spacedBy(4.dp)) {
                        Text(
                            text = if (lang == AppLanguage.UR) "مکمل مجموعہ" else "THE COLLECTION",
                            style = MaterialTheme.typography.labelMedium,
                            color = AntiqueGold
                        )
                        Text(
                            text = if (lang == AppLanguage.UR) "گیلری" else "Gallery",
                            style = MaterialTheme.typography.displayMedium,
                            color = WarmIvory
                        )
                    }

                    // Search bar
                    OutlinedTextField(
                        value = searchQuery,
                        onValueChange = onSearchChange,
                        modifier = Modifier
                            .fillMaxWidth()
                            .testTag("gallery_search_input"),
                        placeholder = {
                            Text(
                                text = if (lang == AppLanguage.UR) {
                                    "عنوان، فنکار، رنگ یا آئی ڈی تلاش کریں..."
                                } else {
                                    "Search title, artist, medium, or ID..."
                                },
                                color = QuietStone,
                                style = MaterialTheme.typography.bodyMedium
                            )
                        },
                        leadingIcon = {
                            Icon(
                                imageVector = Icons.Filled.Search,
                                contentDescription = null,
                                tint = AntiqueGold
                            )
                        },
                        trailingIcon = {
                            if (searchQuery.isNotEmpty()) {
                                IconButton(onClick = { onSearchChange("") }) {
                                    Icon(
                                        imageVector = Icons.Filled.Close,
                                        contentDescription = if (lang == AppLanguage.UR) "صاف کریں" else "Clear search",
                                        tint = MutedParchment
                                    )
                                }
                            }
                        },
                        singleLine = true,
                        shape = RoundedCornerShape(10.dp),
                        colors = OutlinedTextFieldDefaults.colors(
                            focusedBorderColor = AntiqueGold,
                            unfocusedBorderColor = HairlineUmber,
                            focusedContainerColor = DeepWalnut,
                            unfocusedContainerColor = DeepWalnut,
                            focusedTextColor = WarmIvory,
                            unfocusedTextColor = WarmIvory,
                            cursorColor = AntiqueGold
                        )
                    )

                    // Category chips
                    CategoryChipRow(
                        selected = selectedCategory,
                        lang = lang,
                        onSelect = onSelectCategory,
                        contentPadding = PaddingValues(0.dp)
                    )

                    // Count + Sort dropdown
                    Row(
                        modifier = Modifier.fillMaxWidth(),
                        horizontalArrangement = Arrangement.SpaceBetween,
                        verticalAlignment = Alignment.CenterVertically
                    ) {
                        Text(
                            text = if (lang == AppLanguage.UR) {
                                "${artworks.size} فن پارے دستیاب"
                            } else {
                                "${artworks.size} ${if (artworks.size == 1) "artwork" else "artworks"}"
                            },
                            style = MaterialTheme.typography.bodySmall,
                            color = QuietStone
                        )

                        Box {
                            Surface(
                                modifier = Modifier
                                    .heightIn(min = 48.dp)
                                    .testTag("gallery_sort_button")
                                    .clickable { sortMenuExpanded = true },
                                shape = RoundedCornerShape(8.dp),
                                color = DeepWalnut,
                                border = BorderStroke(0.85.dp, HairlineUmber)
                            ) {
                                Row(
                                    verticalAlignment = Alignment.CenterVertically,
                                    modifier = Modifier.padding(horizontal = 12.dp, vertical = 8.dp)
                                ) {
                                    Icon(
                                        imageVector = Icons.Filled.Sort,
                                        contentDescription = null,
                                        tint = AntiqueGold,
                                        modifier = Modifier.size(16.dp)
                                    )
                                    Spacer(modifier = Modifier.width(6.dp))
                                    Text(
                                        text = GalleryData.sortLabel(sortOrder, lang),
                                        style = MaterialTheme.typography.labelMedium,
                                        color = WarmIvory
                                    )
                                }
                            }

                            DropdownMenu(
                                expanded = sortMenuExpanded,
                                onDismissRequest = { sortMenuExpanded = false },
                                containerColor = ElevatedBronze
                            ) {
                                GallerySort.entries.forEach { option ->
                                    DropdownMenuItem(
                                        text = {
                                            Text(
                                                text = GalleryData.sortLabel(option, lang),
                                                color = if (option == sortOrder) AntiqueGold else WarmIvory,
                                                style = MaterialTheme.typography.bodyMedium
                                            )
                                        },
                                        onClick = {
                                            onSortChange(option)
                                            sortMenuExpanded = false
                                        }
                                    )
                                }
                            }
                        }
                    }
                    Spacer(modifier = Modifier.height(2.dp))
                }
            }

            if (artworks.isEmpty()) {
                item(span = { GridItemSpan(maxLineSpan) }) {
                    EmptyStateView(
                        icon = Icons.Outlined.SearchOff,
                        title = if (lang == AppLanguage.UR) "کوئی فن پارہ نہیں ملا" else "No Artworks Found",
                        subtitle = if (lang == AppLanguage.UR) {
                            "تلاش یا فلٹرز کو تبدیل کر کے دوبارہ کوشش کریں۔"
                        } else {
                            "Try clearing your search or choosing a different category."
                        },
                        actionLabel = if (lang == AppLanguage.UR) "فلٹرز صاف کریں" else "Reset Filters",
                        onAction = onResetFilters
                    )
                }
            } else {
                itemsIndexed(artworks, key = { _, art -> art.id }) { idx, art ->
                    ArtworkCard(
                        artwork = art,
                        lang = lang,
                        isFavourite = art.id in favouriteIds,
                        onToggleFavourite = { onToggleFavourite(art.id) },
                        onClick = { onOpenArtwork(art.id) },
                        staggerIndex = idx
                    )
                }
            }
        }
    }
}
