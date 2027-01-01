package com.example.ui.screens

import androidx.activity.compose.BackHandler
import androidx.compose.animation.AnimatedVisibility
import androidx.compose.animation.fadeIn
import androidx.compose.animation.fadeOut
import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.clickable
import androidx.compose.foundation.gestures.detectTapGestures
import androidx.compose.foundation.gestures.detectTransformGestures
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.WindowInsets
import androidx.compose.foundation.layout.aspectRatio
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.heightIn
import androidx.compose.foundation.layout.navigationBars
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.statusBars
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.layout.windowInsetsPadding
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.LazyRow
import androidx.compose.foundation.lazy.itemsIndexed
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.ArrowBack
import androidx.compose.material.icons.filled.CalendarMonth
import androidx.compose.material.icons.filled.Call
import androidx.compose.material.icons.filled.Chat
import androidx.compose.material.icons.filled.Close
import androidx.compose.material.icons.filled.Favorite
import androidx.compose.material.icons.filled.Share
import androidx.compose.material.icons.filled.ZoomIn
import androidx.compose.material.icons.outlined.FavoriteBorder
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.HorizontalDivider
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.ModalBottomSheet
import androidx.compose.material3.OutlinedButton
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.material3.rememberModalBottomSheetState
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableFloatStateOf
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.graphicsLayer
import androidx.compose.ui.input.pointer.pointerInput
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.compose.ui.window.Dialog
import androidx.compose.ui.window.DialogProperties
import com.example.data.AppLanguage
import com.example.data.Artwork
import com.example.data.GalleryData
import com.example.ui.components.ArtworkCard
import com.example.ui.components.GalleryImage
import com.example.ui.components.GoldOrnamentDivider
import com.example.ui.components.StatusBadge
import com.example.ui.theme.AntiqueGold
import com.example.ui.theme.DeepWalnut
import com.example.ui.theme.ElevatedBronze
import com.example.ui.theme.GoldBorderSubtle
import com.example.ui.theme.GoldWash
import com.example.ui.theme.HairlineUmber
import com.example.ui.theme.MutedParchment
import com.example.ui.theme.ObsidianEspresso
import com.example.ui.theme.QuietStone
import com.example.ui.theme.ScrimDark
import com.example.ui.theme.WarmIvory
import com.example.util.GalleryActions

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun ArtworkDetailScreen(
    artwork: Artwork,
    lang: AppLanguage,
    isFavourite: Boolean,
    favouriteIds: Set<String>,
    onBack: () -> Unit,
    onToggleFavourite: (String) -> Unit,
    onOpenArtwork: (String) -> Unit
) {
    val context = LocalContext.current
    var showZoomDialog by remember { mutableStateOf(false) }
    var showViewingSheet by remember { mutableStateOf(false) }
    val related = remember(artwork.id) {
        GalleryData.artworks
            .filter { it.id != artwork.id && (it.category == artwork.category || it.artistEn == artwork.artistEn) }
            .ifEmpty { GalleryData.artworks.filter { it.id != artwork.id } }
            .take(4)
    }

    BackHandler(onBack = onBack)

    Box(
        modifier = Modifier
            .fillMaxSize()
            .background(ObsidianEspresso)
    ) {
        LazyColumn(
            modifier = Modifier.fillMaxSize(),
            contentPadding = PaddingValues(bottom = 44.dp)
        ) {
            // Large artwork hero plate with tap-to-zoom
            item {
                Box(
                    modifier = Modifier
                        .fillMaxWidth()
                        .aspectRatio(0.92f)
                        .background(DeepWalnut)
                        .testTag("artwork_zoom_surface")
                        .clickable { showZoomDialog = true }
                ) {
                    GalleryImage(
                        drawableRes = artwork.drawableRes,
                        imageUrl = artwork.imageUrl,
                        contentDescription = "${artwork.title(lang)} by ${artwork.artist(lang)}",
                        modifier = Modifier.fillMaxSize()
                    )

                    // Top scrim for back / actions
                    Box(
                        modifier = Modifier
                            .fillMaxWidth()
                            .height(120.dp)
                            .align(Alignment.TopCenter)
                            .background(
                                Brush.verticalGradient(
                                    listOf(ObsidianEspresso.copy(alpha = 0.78f), Color.Transparent)
                                )
                            )
                    )

                    // Floating top bar
                    Row(
                        modifier = Modifier
                            .fillMaxWidth()
                            .windowInsetsPadding(WindowInsets.statusBars)
                            .padding(horizontal = 12.dp, vertical = 10.dp),
                        horizontalArrangement = Arrangement.SpaceBetween,
                        verticalAlignment = Alignment.CenterVertically
                    ) {
                        CircularOverlayIconButton(
                            onClick = onBack,
                            testTag = "detail_back_button"
                        ) {
                            Icon(
                                imageVector = Icons.AutoMirrored.Filled.ArrowBack,
                                contentDescription = if (lang == AppLanguage.UR) "واپس" else "Back",
                                tint = WarmIvory,
                                modifier = Modifier.size(20.dp)
                            )
                        }
                        Row(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                            CircularOverlayIconButton(
                                onClick = { GalleryActions.shareArtwork(context, artwork, lang) },
                                testTag = "detail_share_button"
                            ) {
                                Icon(
                                    imageVector = Icons.Filled.Share,
                                    contentDescription = if (lang == AppLanguage.UR) "شیئر کریں" else "Share",
                                    tint = WarmIvory,
                                    modifier = Modifier.size(19.dp)
                                )
                            }
                            CircularOverlayIconButton(
                                onClick = { onToggleFavourite(artwork.id) },
                                testTag = "detail_fav_button"
                            ) {
                                Icon(
                                    imageVector = if (isFavourite) Icons.Filled.Favorite else Icons.Outlined.FavoriteBorder,
                                    contentDescription = if (lang == AppLanguage.UR) "پسندیدہ" else "Favourite",
                                    tint = if (isFavourite) AntiqueGold else WarmIvory,
                                    modifier = Modifier.size(20.dp)
                                )
                            }
                        }
                    }

                    // Bottom zoom affordance pill
                    Surface(
                        modifier = Modifier
                            .align(Alignment.BottomEnd)
                            .padding(14.dp),
                        shape = RoundedCornerShape(20.dp),
                        color = ObsidianEspresso.copy(alpha = 0.78f),
                        border = BorderStroke(0.7.dp, GoldBorderSubtle)
                    ) {
                        Row(
                            verticalAlignment = Alignment.CenterVertically,
                            horizontalArrangement = Arrangement.spacedBy(5.dp),
                            modifier = Modifier.padding(horizontal = 10.dp, vertical = 6.dp)
                        ) {
                            Icon(
                                imageVector = Icons.Filled.ZoomIn,
                                contentDescription = null,
                                tint = AntiqueGold,
                                modifier = Modifier.size(15.dp)
                            )
                            Text(
                                text = if (lang == AppLanguage.UR) "زوم" else "Tap to Zoom",
                                style = MaterialTheme.typography.labelSmall,
                                color = WarmIvory
                            )
                        }
                    }
                }
            }

            // Artwork provenance & details
            item {
                Column(
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(horizontal = 20.dp, vertical = 22.dp),
                    verticalArrangement = Arrangement.spacedBy(16.dp)
                ) {
                    Row(
                        modifier = Modifier.fillMaxWidth(),
                        horizontalArrangement = Arrangement.SpaceBetween,
                        verticalAlignment = Alignment.CenterVertically
                    ) {
                        Row(
                            verticalAlignment = Alignment.CenterVertically,
                            horizontalArrangement = Arrangement.spacedBy(10.dp)
                        ) {
                            StatusBadge(status = artwork.status, lang = lang)
                            Text(
                                text = artwork.id,
                                style = MaterialTheme.typography.labelMedium,
                                color = QuietStone
                            )
                        }
                        Text(
                            text = GalleryData.categoryLabel(artwork.category, lang).uppercase(),
                            style = MaterialTheme.typography.labelSmall,
                            color = AntiqueGold
                        )
                    }

                    Column(verticalArrangement = Arrangement.spacedBy(4.dp)) {
                        Text(
                            text = artwork.title(lang),
                            style = MaterialTheme.typography.displayMedium,
                            color = WarmIvory
                        )
                        Text(
                            text = artwork.artist(lang),
                            style = MaterialTheme.typography.titleLarge.copy(
                                fontWeight = FontWeight.Normal,
                                fontSize = 19.sp
                            ),
                            color = MutedParchment
                        )
                    }

                    Text(
                        text = GalleryData.formatPkr(artwork.pricePkr, lang),
                        style = MaterialTheme.typography.headlineMedium.copy(
                            color = AntiqueGold,
                            fontWeight = FontWeight.SemiBold
                        )
                    )

                    // Action Buttons: WhatsApp, Request a viewing, Call
                    Column(verticalArrangement = Arrangement.spacedBy(10.dp)) {
                        Button(
                            onClick = { GalleryActions.inquireArtwork(context, artwork, lang) },
                            shape = RoundedCornerShape(8.dp),
                            colors = ButtonDefaults.buttonColors(
                                containerColor = AntiqueGold,
                                contentColor = ObsidianEspresso
                            ),
                            modifier = Modifier
                                .fillMaxWidth()
                                .heightIn(min = 52.dp)
                                .testTag("inquire_whatsapp_button")
                        ) {
                            Icon(
                                imageVector = Icons.Filled.Chat,
                                contentDescription = null,
                                modifier = Modifier.size(18.dp)
                            )
                            Spacer(modifier = Modifier.width(8.dp))
                            Text(
                                text = if (lang == AppLanguage.UR) "واٹس ایپ پر رابطہ کریں" else "Inquire on WhatsApp",
                                style = MaterialTheme.typography.labelLarge
                            )
                        }

                        Row(
                            modifier = Modifier.fillMaxWidth(),
                            horizontalArrangement = Arrangement.spacedBy(10.dp)
                        ) {
                            OutlinedButton(
                                onClick = { showViewingSheet = true },
                                shape = RoundedCornerShape(8.dp),
                                border = BorderStroke(1.dp, GoldBorderSubtle),
                                colors = ButtonDefaults.outlinedButtonColors(contentColor = WarmIvory),
                                modifier = Modifier
                                    .weight(1.3f)
                                    .heightIn(min = 48.dp)
                                    .testTag("request_viewing_button")
                            ) {
                                Icon(
                                    imageVector = Icons.Filled.CalendarMonth,
                                    contentDescription = null,
                                    tint = AntiqueGold,
                                    modifier = Modifier.size(17.dp)
                                )
                                Spacer(modifier = Modifier.width(6.dp))
                                Text(
                                    text = if (lang == AppLanguage.UR) "دیدار بک کریں" else "Request Viewing",
                                    style = MaterialTheme.typography.labelLarge
                                )
                            }

                            OutlinedButton(
                                onClick = { GalleryActions.dialGallery(context) },
                                shape = RoundedCornerShape(8.dp),
                                border = BorderStroke(1.dp, HairlineUmber),
                                colors = ButtonDefaults.outlinedButtonColors(contentColor = WarmIvory),
                                modifier = Modifier
                                    .weight(0.75f)
                                    .heightIn(min = 48.dp)
                                    .testTag("call_gallery_button")
                            ) {
                                Icon(
                                    imageVector = Icons.Filled.Call,
                                    contentDescription = null,
                                    tint = AntiqueGold,
                                    modifier = Modifier.size(17.dp)
                                )
                                Spacer(modifier = Modifier.width(6.dp))
                                Text(
                                    text = if (lang == AppLanguage.UR) "کال" else "Call",
                                    style = MaterialTheme.typography.labelLarge
                                )
                            }
                        }
                    }

                    // Curator's note
                    Text(
                        text = artwork.description(lang),
                        style = MaterialTheme.typography.bodyLarge,
                        color = MutedParchment
                    )

                    // Specs card
                    Surface(
                        modifier = Modifier.fillMaxWidth(),
                        shape = RoundedCornerShape(10.dp),
                        color = DeepWalnut,
                        border = BorderStroke(0.85.dp, HairlineUmber)
                    ) {
                        Column(
                            modifier = Modifier.padding(16.dp),
                            verticalArrangement = Arrangement.spacedBy(12.dp)
                        ) {
                            DetailRow(
                                label = if (lang == AppLanguage.UR) "میڈیم" else "Medium",
                                value = artwork.medium(lang)
                            )
                            HorizontalDivider(thickness = 0.6.dp, color = HairlineUmber)
                            DetailRow(
                                label = if (lang == AppLanguage.UR) "سائز" else "Dimensions",
                                value = artwork.dimensionsInches
                            )
                            HorizontalDivider(thickness = 0.6.dp, color = HairlineUmber)
                            DetailRow(
                                label = if (lang == AppLanguage.UR) "سال" else "Year",
                                value = artwork.year.toString()
                            )
                            HorizontalDivider(thickness = 0.6.dp, color = HairlineUmber)
                            DetailRow(
                                label = if (lang == AppLanguage.UR) "فریمنگ" else "Framing",
                                value = artwork.framing(lang)
                            )
                            HorizontalDivider(thickness = 0.6.dp, color = HairlineUmber)
                            DetailRow(
                                label = if (lang == AppLanguage.UR) "تصدیق" else "Authenticity",
                                value = if (lang == AppLanguage.UR) "فنکار کے دستخط شدہ سند کے ساتھ" else "Signed Certificate Included"
                            )
                        }
                    }

                    GoldOrnamentDivider(modifier = Modifier.padding(top = 6.dp))

                    Text(
                        text = if (lang == AppLanguage.UR) "مزید منتخب فن پارے" else "You May Also Admire",
                        style = MaterialTheme.typography.headlineMedium,
                        color = WarmIvory
                    )
                }
            }

            item {
                LazyRow(
                    contentPadding = PaddingValues(horizontal = 20.dp),
                    horizontalArrangement = Arrangement.spacedBy(12.dp),
                    modifier = Modifier.windowInsetsPadding(WindowInsets.navigationBars)
                ) {
                    itemsIndexed(related, key = { _, art -> art.id }) { idx, art ->
                        ArtworkCard(
                            artwork = art,
                            lang = lang,
                            isFavourite = art.id in favouriteIds,
                            onToggleFavourite = { onToggleFavourite(art.id) },
                            onClick = { onOpenArtwork(art.id) },
                            staggerIndex = idx,
                            modifier = Modifier.width(205.dp)
                        )
                    }
                }
            }
        }
    }

    // Pinch-to-zoom & double-tap lightbox viewer
    AnimatedVisibility(visible = showZoomDialog, enter = fadeIn(), exit = fadeOut()) {
        Dialog(
            onDismissRequest = { showZoomDialog = false },
            properties = DialogProperties(usePlatformDefaultWidth = false)
        ) {
            var scale by remember { mutableFloatStateOf(1f) }
            var offset by remember { mutableStateOf(Offset.Zero) }

            Box(
                modifier = Modifier
                    .fillMaxSize()
                    .background(ScrimDark)
                    .pointerInput(Unit) {
                        detectTapGestures(
                            onDoubleTap = {
                                if (scale > 1.1f) {
                                    scale = 1f
                                    offset = Offset.Zero
                                } else {
                                    scale = 2.6f
                                }
                            }
                        )
                    }
                    .pointerInput(Unit) {
                        detectTransformGestures { _, pan, zoom, _ ->
                            val newScale = (scale * zoom).coerceIn(1f, 4f)
                            scale = newScale
                            if (newScale > 1f) {
                                offset = Offset(
                                    x = (offset.x + pan.x).coerceIn(-600f, 600f),
                                    y = (offset.y + pan.y).coerceIn(-800f, 800f)
                                )
                            } else {
                                offset = Offset.Zero
                            }
                        }
                    }
            ) {
                GalleryImage(
                    drawableRes = artwork.drawableRes,
                    imageUrl = artwork.imageUrl,
                    contentDescription = artwork.title(lang),
                    contentScale = ContentScale.Fit,
                    modifier = Modifier
                        .fillMaxSize()
                        .graphicsLayer {
                            scaleX = scale
                            scaleY = scale
                            translationX = offset.x
                            translationY = offset.y
                        }
                )
                IconButton(
                    onClick = { showZoomDialog = false },
                    modifier = Modifier
                        .align(Alignment.TopEnd)
                        .windowInsetsPadding(WindowInsets.statusBars)
                        .padding(12.dp)
                ) {
                    Box(
                        modifier = Modifier
                            .size(40.dp)
                            .clip(CircleShape)
                            .background(ObsidianEspresso.copy(alpha = 0.85f))
                            .border(0.7.dp, GoldBorderSubtle, CircleShape),
                        contentAlignment = Alignment.Center
                    ) {
                        Icon(
                            imageVector = Icons.Filled.Close,
                            contentDescription = "Close zoom",
                            tint = WarmIvory
                        )
                    }
                }
                Text(
                    text = if (lang == AppLanguage.UR) "زوم کرنے کے لیے دو انگلیاں یا ڈبل ٹیپ استعمال کریں" else "Pinch or double-tap to inspect brushwork",
                    style = MaterialTheme.typography.labelSmall,
                    color = MutedParchment,
                    modifier = Modifier
                        .align(Alignment.BottomCenter)
                        .windowInsetsPadding(WindowInsets.navigationBars)
                        .padding(bottom = 24.dp)
                )
            }
        }
    }

    // Request a private viewing sheet
    if (showViewingSheet) {
        val slots = if (lang == AppLanguage.UR) {
            listOf("کل دوپہر 2:00 بجے", "اس جمعہ شام 5:00 بجے", "اس ہفتہ دوپہر 1:00 بجے", "اپنا وقت طے کریں")
        } else {
            listOf("Tomorrow, 2:00 PM", "This Friday, 5:00 PM", "This Saturday, 1:00 PM", "Flexible / Custom Time")
        }
        ModalBottomSheet(
            onDismissRequest = { showViewingSheet = false },
            sheetState = rememberModalBottomSheetState(skipPartiallyExpanded = true),
            containerColor = DeepWalnut
        ) {
            Column(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(horizontal = 20.dp)
                    .padding(bottom = 28.dp),
                verticalArrangement = Arrangement.spacedBy(12.dp)
            ) {
                Text(
                    text = if (lang == AppLanguage.UR) "نجی دیدار کی درخواست" else "Request a Private Viewing",
                    style = MaterialTheme.typography.headlineMedium,
                    color = WarmIvory
                )
                Text(
                    text = if (lang == AppLanguage.UR) {
                        "${artwork.titleUr} کے لیے اپنا موزوں وقت منتخب کریں۔ ہم واٹس ایپ پر تصدیق کریں گے۔"
                    } else {
                        "Choose a preferred time to view ${artwork.titleEn} at our Gulberg III salon."
                    },
                    style = MaterialTheme.typography.bodyMedium,
                    color = MutedParchment
                )
                slots.forEach { slot ->
                    Surface(
                        modifier = Modifier
                            .fillMaxWidth()
                            .heightIn(min = 52.dp)
                            .clickable {
                                showViewingSheet = false
                                GalleryActions.requestViewing(context, artwork, slot, lang)
                            },
                        shape = RoundedCornerShape(8.dp),
                        color = ElevatedBronze,
                        border = BorderStroke(0.8.dp, HairlineUmber)
                    ) {
                        Row(
                            modifier = Modifier.padding(horizontal = 16.dp, vertical = 14.dp),
                            verticalAlignment = Alignment.CenterVertically,
                            horizontalArrangement = Arrangement.SpaceBetween
                        ) {
                            Text(
                                text = slot,
                                style = MaterialTheme.typography.titleMedium,
                                color = WarmIvory
                            )
                            Text(
                                text = "WhatsApp →",
                                style = MaterialTheme.typography.labelMedium,
                                color = AntiqueGold
                            )
                        }
                    }
                }
            }
        }
    }
}

@Composable
private fun CircularOverlayIconButton(
    onClick: () -> Unit,
    testTag: String,
    content: @Composable () -> Unit
) {
    IconButton(
        onClick = onClick,
        modifier = Modifier.testTag(testTag)
    ) {
        Box(
            modifier = Modifier
                .size(40.dp)
                .clip(CircleShape)
                .background(ObsidianEspresso.copy(alpha = 0.72f))
                .border(0.75.dp, GoldBorderSubtle, CircleShape),
            contentAlignment = Alignment.Center
        ) {
            content()
        }
    }
}

@Composable
private fun DetailRow(label: String, value: String) {
    Row(
        modifier = Modifier.fillMaxWidth(),
        horizontalArrangement = Arrangement.SpaceBetween,
        verticalAlignment = Alignment.Top
    ) {
        Text(
            text = label,
            style = MaterialTheme.typography.bodyMedium,
            color = QuietStone,
            modifier = Modifier.weight(0.36f)
        )
        Text(
            text = value,
            style = MaterialTheme.typography.bodyMedium.copy(fontWeight = FontWeight.Medium),
            color = WarmIvory,
            modifier = Modifier.weight(0.64f)
        )
    }
}
