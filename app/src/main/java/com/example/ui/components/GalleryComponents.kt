package com.example.ui.components

import androidx.compose.animation.AnimatedVisibility
import androidx.compose.animation.core.FastOutSlowInEasing
import androidx.compose.animation.core.LinearEasing
import androidx.compose.animation.core.RepeatMode
import androidx.compose.animation.core.Spring
import androidx.compose.animation.core.animateFloat
import androidx.compose.animation.core.animateFloatAsState
import androidx.compose.animation.core.infiniteRepeatable
import androidx.compose.animation.core.rememberInfiniteTransition
import androidx.compose.animation.core.spring
import androidx.compose.animation.core.tween
import androidx.compose.animation.fadeIn
import androidx.compose.animation.slideInHorizontally
import androidx.compose.animation.slideInVertically
import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.Canvas
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.clickable
import androidx.compose.foundation.interaction.MutableInteractionSource
import androidx.compose.foundation.interaction.collectIsPressedAsState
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
import androidx.compose.foundation.layout.offset
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.layout.windowInsetsPadding
import androidx.compose.foundation.lazy.LazyRow
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.AutoAwesome
import androidx.compose.material.icons.filled.Collections
import androidx.compose.material.icons.filled.Event
import androidx.compose.material.icons.filled.Favorite
import androidx.compose.material.icons.filled.Home
import androidx.compose.material.icons.filled.Phone
import androidx.compose.material.icons.outlined.BrokenImage
import androidx.compose.material.icons.outlined.Collections
import androidx.compose.material.icons.outlined.Event
import androidx.compose.material.icons.outlined.FavoriteBorder
import androidx.compose.material.icons.outlined.Home
import androidx.compose.material.icons.outlined.Phone
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.HorizontalDivider
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.Path
import androidx.compose.ui.graphics.graphicsLayer
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.platform.LocalInspectionMode
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import coil.compose.SubcomposeAsyncImage
import coil.request.ImageRequest
import com.example.data.AppLanguage
import com.example.data.Artwork
import com.example.data.ArtworkCategory
import com.example.data.ArtworkStatus
import com.example.data.GalleryData
import com.example.data.GalleryTab
import com.example.ui.theme.AntiqueGold
import com.example.ui.theme.AvailableBg
import com.example.ui.theme.AvailableEmerald
import com.example.ui.theme.DeepWalnut
import com.example.ui.theme.ElevatedBronze
import com.example.ui.theme.GoldBorderSubtle
import com.example.ui.theme.GoldWash
import com.example.ui.theme.HairlineUmber
import com.example.ui.theme.MutedParchment
import com.example.ui.theme.ObsidianEspresso
import com.example.ui.theme.QuietStone
import com.example.ui.theme.ReservedAmber
import com.example.ui.theme.ReservedBg
import com.example.ui.theme.SoldBg
import com.example.ui.theme.SoldCrimson
import com.example.ui.theme.WarmIvory
import kotlinx.coroutines.delay

@Composable
fun ShimmerBox(modifier: Modifier = Modifier) {
    val transition = rememberInfiniteTransition(label = "shimmer")
    val translate by transition.animateFloat(
        initialValue = 0f,
        targetValue = 900f,
        animationSpec = infiniteRepeatable(
            animation = tween(durationMillis = 1250, easing = LinearEasing),
            repeatMode = RepeatMode.Restart
        ),
        label = "shimmerOffset"
    )
    val brush = Brush.linearGradient(
        colors = listOf(DeepWalnut, ElevatedBronze, DeepWalnut),
        start = Offset(translate - 300f, 0f),
        end = Offset(translate, 220f)
    )
    Box(modifier = modifier.background(brush))
}

@Composable
fun GalleryImage(
    drawableRes: Int,
    contentDescription: String,
    modifier: Modifier = Modifier,
    imageUrl: String? = null,
    contentScale: ContentScale = ContentScale.Crop
) {
    val context = LocalContext.current
    val isPreview = LocalInspectionMode.current
    val previewPainter = if (isPreview) painterResource(drawableRes) else null
    val modelData: Any = if (!imageUrl.isNullOrBlank()) imageUrl else drawableRes

    SubcomposeAsyncImage(
        model = ImageRequest.Builder(context)
            .data(modelData)
            .crossfade(280)
            .build(),
        contentDescription = contentDescription,
        contentScale = contentScale,
        modifier = modifier,
        loading = {
            if (previewPainter != null) {
                androidx.compose.foundation.Image(
                    painter = previewPainter,
                    contentDescription = contentDescription,
                    contentScale = contentScale,
                    modifier = Modifier.fillMaxSize()
                )
            } else {
                ShimmerBox(modifier = Modifier.fillMaxSize())
            }
        },
        error = {
            Box(
                modifier = Modifier
                    .fillMaxSize()
                    .background(ElevatedBronze),
                contentAlignment = Alignment.Center
            ) {
                Icon(
                    imageVector = Icons.Outlined.BrokenImage,
                    contentDescription = contentDescription,
                    tint = QuietStone,
                    modifier = Modifier.size(28.dp)
                )
            }
        }
    )
}

@Composable
fun StatusBadge(
    status: ArtworkStatus,
    lang: AppLanguage,
    modifier: Modifier = Modifier
) {
    val (bg, fg) = when (status) {
        ArtworkStatus.AVAILABLE -> AvailableBg to AvailableEmerald
        ArtworkStatus.RESERVED -> ReservedBg to ReservedAmber
        ArtworkStatus.SOLD -> SoldBg to SoldCrimson
    }
    Box(
        modifier = modifier
            .clip(RoundedCornerShape(4.dp))
            .background(bg)
            .border(0.75.dp, fg.copy(alpha = 0.55f), RoundedCornerShape(4.dp))
            .padding(horizontal = 8.dp, vertical = 3.dp)
    ) {
        Text(
            text = GalleryData.statusLabel(status, lang).uppercase(),
            style = MaterialTheme.typography.labelSmall,
            color = fg,
            maxLines = 1
        )
    }
}

@Composable
fun GoldOrnamentDivider(
    modifier: Modifier = Modifier
) {
    Row(
        modifier = modifier.fillMaxWidth(),
        verticalAlignment = Alignment.CenterVertically,
        horizontalArrangement = Arrangement.Center
    ) {
        HorizontalDivider(
            modifier = Modifier.weight(1f),
            thickness = 0.75.dp,
            color = HairlineUmber
        )
        Canvas(
            modifier = Modifier
                .padding(horizontal = 12.dp)
                .size(8.dp)
        ) {
            val path = Path().apply {
                moveTo(size.width / 2f, 0f)
                lineTo(size.width, size.height / 2f)
                lineTo(size.width / 2f, size.height)
                lineTo(0f, size.height / 2f)
                close()
            }
            drawPath(path, color = AntiqueGold)
        }
        HorizontalDivider(
            modifier = Modifier.weight(1f),
            thickness = 0.75.dp,
            color = HairlineUmber
        )
    }
}

@Composable
fun SlideInSection(
    fromLeft: Boolean,
    delayMillis: Int = 80,
    modifier: Modifier = Modifier,
    content: @Composable () -> Unit
) {
    var visible by remember { mutableStateOf(false) }
    LaunchedEffect(Unit) {
        delay(delayMillis.toLong())
        visible = true
    }
    AnimatedVisibility(
        visible = visible,
        modifier = modifier,
        enter = fadeIn(tween(420, easing = FastOutSlowInEasing)) +
            slideInHorizontally(
                animationSpec = tween(460, easing = FastOutSlowInEasing),
                initialOffsetX = { fullWidth ->
                    val offset = (fullWidth * 0.08f).toInt().coerceAtLeast(28)
                    if (fromLeft) -offset else offset
                }
            )
    ) {
        content()
    }
}

@Composable
fun ArtworkCard(
    artwork: Artwork,
    lang: AppLanguage,
    isFavourite: Boolean,
    onToggleFavourite: () -> Unit,
    onClick: () -> Unit,
    staggerIndex: Int = 0,
    modifier: Modifier = Modifier
) {
    var appeared by remember { mutableStateOf(false) }
    LaunchedEffect(artwork.id) {
        delay((staggerIndex.coerceAtMost(8) * 55L))
        appeared = true
    }

    val interactionSource = remember { MutableInteractionSource() }
    val isPressed by interactionSource.collectIsPressedAsState()
    val cardScale by animateFloatAsState(
        targetValue = if (isPressed) 0.985f else 1f,
        animationSpec = spring(stiffness = Spring.StiffnessMediumLow),
        label = "cardScale"
    )
    val imageScale by animateFloatAsState(
        targetValue = if (isPressed) 1.06f else 1f,
        animationSpec = tween(durationMillis = 320, easing = FastOutSlowInEasing),
        label = "imgScale"
    )

    AnimatedVisibility(
        visible = appeared,
        modifier = modifier,
        enter = fadeIn(tween(360)) + slideInVertically(
            animationSpec = tween(400, easing = FastOutSlowInEasing),
            initialOffsetY = { 26 }
        )
    ) {
        Surface(
            modifier = Modifier
                .fillMaxWidth()
                .graphicsLayer {
                    scaleX = cardScale
                    scaleY = cardScale
                }
                .testTag("artwork_card_${artwork.id}")
                .clickable(
                    interactionSource = interactionSource,
                    indication = androidx.compose.material3.ripple(color = AntiqueGold.copy(alpha = 0.25f)),
                    onClick = onClick
                ),
            shape = RoundedCornerShape(10.dp),
            color = DeepWalnut,
            border = BorderStroke(
                width = 0.85.dp,
                color = if (isPressed) AntiqueGold else HairlineUmber
            ),
            tonalElevation = 2.dp
        ) {
            Column {
                Box(
                    modifier = Modifier
                        .fillMaxWidth()
                        .aspectRatio(0.84f)
                        .clip(RoundedCornerShape(topStart = 10.dp, topEnd = 10.dp))
                        .background(ObsidianEspresso)
                ) {
                    GalleryImage(
                        drawableRes = artwork.drawableRes,
                        imageUrl = artwork.imageUrl,
                        contentDescription = "${artwork.title(lang)} by ${artwork.artist(lang)}",
                        modifier = Modifier
                            .fillMaxSize()
                            .graphicsLayer {
                                scaleX = imageScale
                                scaleY = imageScale
                            }
                    )
                    // Subtle vignette bottom scrim for cohesive gallery mood
                    Box(
                        modifier = Modifier
                            .fillMaxWidth()
                            .height(54.dp)
                            .align(Alignment.BottomCenter)
                            .background(
                                Brush.verticalGradient(
                                    listOf(Color.Transparent, ObsidianEspresso.copy(alpha = 0.65f))
                                )
                            )
                    )
                    StatusBadge(
                        status = artwork.status,
                        lang = lang,
                        modifier = Modifier
                            .align(Alignment.TopStart)
                            .padding(8.dp)
                    )
                    // 48dp touch target heart button
                    IconButton(
                        onClick = onToggleFavourite,
                        modifier = Modifier
                            .align(Alignment.TopEnd)
                            .testTag("fav_btn_${artwork.id}")
                    ) {
                        Box(
                            modifier = Modifier
                                .size(34.dp)
                                .clip(CircleShape)
                                .background(ObsidianEspresso.copy(alpha = 0.72f))
                                .border(0.6.dp, GoldBorderSubtle, CircleShape),
                            contentAlignment = Alignment.Center
                        ) {
                            Icon(
                                imageVector = if (isFavourite) Icons.Filled.Favorite else Icons.Outlined.FavoriteBorder,
                                contentDescription = if (lang == AppLanguage.UR) "پسندیدہ" else "Toggle favourite",
                                tint = if (isFavourite) AntiqueGold else WarmIvory,
                                modifier = Modifier.size(18.dp)
                            )
                        }
                    }
                    Text(
                        text = artwork.dimensionsInches,
                        style = MaterialTheme.typography.labelSmall,
                        color = WarmIvory.copy(alpha = 0.88f),
                        modifier = Modifier
                            .align(Alignment.BottomStart)
                            .padding(horizontal = 10.dp, vertical = 8.dp)
                    )
                }

                Column(
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(horizontal = 12.dp, vertical = 12.dp),
                    verticalArrangement = Arrangement.spacedBy(3.dp)
                ) {
                    Text(
                        text = artwork.artist(lang).uppercase(),
                        style = MaterialTheme.typography.labelSmall,
                        color = QuietStone,
                        maxLines = 1,
                        overflow = TextOverflow.Ellipsis
                    )
                    Text(
                        text = artwork.title(lang),
                        style = MaterialTheme.typography.titleLarge.copy(fontSize = 18.sp, lineHeight = 22.sp),
                        color = WarmIvory,
                        maxLines = 1,
                        overflow = TextOverflow.Ellipsis
                    )
                    Spacer(modifier = Modifier.height(2.dp))
                    Text(
                        text = GalleryData.formatPkr(artwork.pricePkr, lang),
                        style = MaterialTheme.typography.labelLarge.copy(
                            fontWeight = FontWeight.SemiBold,
                            letterSpacing = 0.4.sp
                        ),
                        color = AntiqueGold,
                        maxLines = 1
                    )
                }
            }
        }
    }
}

@Composable
fun CategoryChipRow(
    selected: ArtworkCategory,
    lang: AppLanguage,
    onSelect: (ArtworkCategory) -> Unit,
    contentPadding: PaddingValues = PaddingValues(horizontal = 16.dp),
    categories: List<ArtworkCategory> = ArtworkCategory.entries
) {
    LazyRow(
        contentPadding = contentPadding,
        horizontalArrangement = Arrangement.spacedBy(8.dp)
    ) {
        items(categories, key = { it.id }) { category ->
            val active = category == selected
            Surface(
                modifier = Modifier
                    .heightIn(min = 48.dp)
                    .testTag("category_chip_${category.id}")
                    .clickable(onClick = { onSelect(category) }),
                shape = RoundedCornerShape(24.dp),
                color = if (active) AntiqueGold else DeepWalnut,
                border = BorderStroke(
                    width = 0.85.dp,
                    color = if (active) AntiqueGold else HairlineUmber
                )
            ) {
                Box(
                    contentAlignment = Alignment.Center,
                    modifier = Modifier.padding(horizontal = 18.dp, vertical = 10.dp)
                ) {
                    Text(
                        text = GalleryData.categoryLabel(category, lang),
                        style = MaterialTheme.typography.labelLarge.copy(
                            letterSpacing = if (lang == AppLanguage.UR) 0.sp else 0.5.sp
                        ),
                        color = if (active) ObsidianEspresso else MutedParchment,
                        maxLines = 1
                    )
                }
            }
        }
    }
}

private data class NavItemSpec(
    val tab: GalleryTab,
    val labelEn: String,
    val labelUr: String,
    val activeIcon: ImageVector,
    val inactiveIcon: ImageVector
)

private val navItems = listOf(
    NavItemSpec(GalleryTab.HOME, "Home", "ہوم", Icons.Filled.Home, Icons.Outlined.Home),
    NavItemSpec(GalleryTab.GALLERY, "Gallery", "گیلری", Icons.Filled.Collections, Icons.Outlined.Collections),
    NavItemSpec(GalleryTab.EXHIBITIONS, "Shows", "نمائشیں", Icons.Filled.Event, Icons.Outlined.Event),
    NavItemSpec(GalleryTab.FAVOURITES, "Saved", "پسندیدہ", Icons.Filled.Favorite, Icons.Outlined.FavoriteBorder),
    NavItemSpec(GalleryTab.CONTACT, "Contact", "رابطہ", Icons.Filled.Phone, Icons.Outlined.Phone),
)

@Composable
fun GalleryBottomNav(
    activeTab: GalleryTab?,
    favouriteCount: Int,
    lang: AppLanguage,
    onSelectTab: (GalleryTab) -> Unit,
    modifier: Modifier = Modifier
) {
    Surface(
        modifier = modifier.fillMaxWidth(),
        color = ObsidianEspresso.copy(alpha = 0.96f),
        tonalElevation = 0.dp
    ) {
        Column(modifier = Modifier.windowInsetsPadding(WindowInsets.navigationBars)) {
            HorizontalDivider(thickness = 0.75.dp, color = HairlineUmber)
            Row(
                modifier = Modifier
                    .fillMaxWidth()
                    .heightIn(min = 66.dp)
                    .padding(horizontal = 4.dp, vertical = 4.dp),
                horizontalArrangement = Arrangement.SpaceEvenly,
                verticalAlignment = Alignment.CenterVertically
            ) {
                navItems.forEach { spec ->
                    val selected = activeTab == spec.tab
                    val tint = if (selected) AntiqueGold else QuietStone
                    Box(
                        modifier = Modifier
                            .weight(1f)
                            .heightIn(min = 54.dp)
                            .clip(RoundedCornerShape(10.dp))
                            .testTag("nav_${spec.tab.route}")
                            .clickable(onClick = { onSelectTab(spec.tab) }),
                        contentAlignment = Alignment.Center
                    ) {
                        Column(
                            horizontalAlignment = Alignment.CenterHorizontally,
                            verticalArrangement = Arrangement.spacedBy(3.dp)
                        ) {
                            Box(contentAlignment = Alignment.TopEnd) {
                                Icon(
                                    imageVector = if (selected) spec.activeIcon else spec.inactiveIcon,
                                    contentDescription = if (lang == AppLanguage.UR) spec.labelUr else spec.labelEn,
                                    tint = tint,
                                    modifier = Modifier.size(22.dp)
                                )
                                if (spec.tab == GalleryTab.FAVOURITES && favouriteCount > 0) {
                                    Box(
                                        modifier = Modifier
                                            .offset(x = 8.dp, y = (-4).dp)
                                            .size(16.dp)
                                            .clip(CircleShape)
                                            .background(AntiqueGold),
                                        contentAlignment = Alignment.Center
                                    ) {
                                        Text(
                                            text = favouriteCount.coerceAtMost(9).toString(),
                                            style = MaterialTheme.typography.labelSmall.copy(
                                                fontSize = 9.sp,
                                                fontWeight = FontWeight.Bold
                                            ),
                                            color = ObsidianEspresso
                                        )
                                    }
                                }
                            }
                            Text(
                                text = if (lang == AppLanguage.UR) spec.labelUr else spec.labelEn,
                                style = MaterialTheme.typography.labelSmall.copy(
                                    letterSpacing = if (lang == AppLanguage.UR) 0.sp else 0.4.sp,
                                    fontWeight = if (selected) FontWeight.SemiBold else FontWeight.Medium
                                ),
                                color = tint,
                                maxLines = 1
                            )
                        }
                    }
                }
            }
        }
    }
}

@Composable
fun GalleryTopBar(
    lang: AppLanguage,
    activeTab: GalleryTab?,
    isExpanded: Boolean,
    favouriteCount: Int,
    onSelectTab: (GalleryTab) -> Unit,
    onToggleLanguage: () -> Unit,
    onOpenAdvisor: () -> Unit,
    modifier: Modifier = Modifier
) {
    Surface(
        modifier = modifier.fillMaxWidth(),
        color = ObsidianEspresso.copy(alpha = 0.94f)
    ) {
        Column {
            Row(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(horizontal = 16.dp, vertical = 10.dp),
                verticalAlignment = Alignment.CenterVertically,
                horizontalArrangement = Arrangement.SpaceBetween
            ) {
                Row(
                    verticalAlignment = Alignment.CenterVertically,
                    modifier = Modifier
                        .heightIn(min = 48.dp)
                        .clickable { onSelectTab(GalleryTab.HOME) }
                ) {
                    Text(
                        text = GalleryData.galleryInfo.name(lang),
                        style = MaterialTheme.typography.headlineMedium.copy(
                            fontSize = if (lang == AppLanguage.UR) 21.sp else 23.sp,
                            letterSpacing = if (lang == AppLanguage.UR) 0.sp else 1.2.sp
                        ),
                        color = WarmIvory
                    )
                    Spacer(modifier = Modifier.width(6.dp))
                    Box(
                        modifier = Modifier
                            .size(5.dp)
                            .clip(CircleShape)
                            .background(AntiqueGold)
                    )
                }

                if (isExpanded) {
                    Row(
                        horizontalArrangement = Arrangement.spacedBy(4.dp),
                        verticalAlignment = Alignment.CenterVertically
                    ) {
                        navItems.forEach { spec ->
                            val selected = activeTab == spec.tab
                            val label = if (lang == AppLanguage.UR) spec.labelUr else spec.labelEn
                            val display = if (spec.tab == GalleryTab.FAVOURITES && favouriteCount > 0) {
                                "$label ($favouriteCount)"
                            } else label
                            Surface(
                                modifier = Modifier
                                    .heightIn(min = 48.dp)
                                    .clickable { onSelectTab(spec.tab) },
                                color = if (selected) GoldWash else Color.Transparent,
                                shape = RoundedCornerShape(8.dp)
                            ) {
                                Box(
                                    contentAlignment = Alignment.Center,
                                    modifier = Modifier.padding(horizontal = 12.dp)
                                ) {
                                    Text(
                                        text = display,
                                        style = MaterialTheme.typography.labelLarge,
                                        color = if (selected) AntiqueGold else MutedParchment
                                    )
                                }
                            }
                        }
                    }
                }

                Row(
                    verticalAlignment = Alignment.CenterVertically,
                    horizontalArrangement = Arrangement.spacedBy(8.dp)
                ) {
                    // Art Advisor button in top bar for instant discovery
                    Surface(
                        modifier = Modifier
                            .heightIn(min = 48.dp)
                            .testTag("open_advisor_top")
                            .clickable(onClick = onOpenAdvisor),
                        shape = RoundedCornerShape(24.dp),
                        color = GoldWash,
                        border = BorderStroke(0.85.dp, GoldBorderSubtle)
                    ) {
                        Row(
                            verticalAlignment = Alignment.CenterVertically,
                            horizontalArrangement = Arrangement.spacedBy(5.dp),
                            modifier = Modifier.padding(horizontal = 12.dp, vertical = 8.dp)
                        ) {
                            Icon(
                                imageVector = Icons.Filled.AutoAwesome,
                                contentDescription = if (lang == AppLanguage.UR) "آرٹ ایڈوائزر" else "Art Advisor",
                                tint = AntiqueGold,
                                modifier = Modifier.size(15.dp)
                            )
                            Text(
                                text = if (lang == AppLanguage.UR) "مشورہ" else "Advisor",
                                style = MaterialTheme.typography.labelMedium,
                                color = AntiqueGold
                            )
                        }
                    }

                    // EN / اردو toggle
                    Surface(
                        modifier = Modifier
                            .heightIn(min = 48.dp)
                            .testTag("language_toggle")
                            .clickable(onClick = onToggleLanguage),
                        shape = RoundedCornerShape(24.dp),
                        color = DeepWalnut,
                        border = BorderStroke(0.85.dp, HairlineUmber)
                    ) {
                        Box(
                            contentAlignment = Alignment.Center,
                            modifier = Modifier.padding(horizontal = 14.dp, vertical = 8.dp)
                        ) {
                            Text(
                                text = if (lang == AppLanguage.UR) "EN" else "اردو",
                                style = MaterialTheme.typography.labelMedium.copy(fontWeight = FontWeight.SemiBold),
                                color = WarmIvory
                            )
                        }
                    }
                }
            }
            HorizontalDivider(thickness = 0.6.dp, color = HairlineUmber.copy(alpha = 0.7f))
        }
    }
}

@Composable
fun EmptyStateView(
    icon: ImageVector,
    title: String,
    subtitle: String,
    actionLabel: String? = null,
    onAction: (() -> Unit)? = null,
    modifier: Modifier = Modifier
) {
    Column(
        modifier = modifier
            .fillMaxWidth()
            .padding(horizontal = 32.dp, vertical = 48.dp),
        horizontalAlignment = Alignment.CenterHorizontally,
        verticalArrangement = Arrangement.spacedBy(12.dp)
    ) {
        Box(
            modifier = Modifier
                .size(72.dp)
                .clip(CircleShape)
                .background(GoldWash)
                .border(0.85.dp, GoldBorderSubtle, CircleShape),
            contentAlignment = Alignment.Center
        ) {
            Icon(
                imageVector = icon,
                contentDescription = title,
                tint = AntiqueGold,
                modifier = Modifier.size(30.dp)
            )
        }
        Text(
            text = title,
            style = MaterialTheme.typography.headlineMedium,
            color = WarmIvory,
            textAlign = TextAlign.Center
        )
        Text(
            text = subtitle,
            style = MaterialTheme.typography.bodyMedium,
            color = MutedParchment,
            textAlign = TextAlign.Center
        )
        if (actionLabel != null && onAction != null) {
            Spacer(modifier = Modifier.height(6.dp))
            Button(
                onClick = onAction,
                shape = RoundedCornerShape(8.dp),
                colors = ButtonDefaults.buttonColors(
                    containerColor = AntiqueGold,
                    contentColor = ObsidianEspresso
                ),
                modifier = Modifier.heightIn(min = 48.dp)
            ) {
                Text(
                    text = actionLabel,
                    style = MaterialTheme.typography.labelLarge
                )
            }
        }
    }
}
