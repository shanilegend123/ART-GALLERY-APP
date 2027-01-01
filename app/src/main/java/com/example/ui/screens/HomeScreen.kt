package com.example.ui.screens

import androidx.compose.animation.core.LinearEasing
import androidx.compose.animation.core.animateDpAsState
import androidx.compose.animation.core.animateFloat
import androidx.compose.animation.core.infiniteRepeatable
import androidx.compose.animation.core.rememberInfiniteTransition
import androidx.compose.animation.core.RepeatMode
import androidx.compose.animation.core.tween
import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.aspectRatio
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.heightIn
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.LazyRow
import androidx.compose.foundation.lazy.itemsIndexed
import androidx.compose.foundation.pager.HorizontalPager
import androidx.compose.foundation.pager.rememberPagerState
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.ArrowForward
import androidx.compose.material.icons.filled.AutoAwesome
import androidx.compose.material.icons.filled.Brush
import androidx.compose.material.icons.filled.Event
import androidx.compose.material.icons.filled.Museum
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedButton
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.graphicsLayer
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.data.AppLanguage
import com.example.data.ArtworkCategory
import com.example.data.GalleryData
import com.example.ui.components.ArtworkCard
import com.example.ui.components.CategoryChipRow
import com.example.ui.components.GalleryImage
import com.example.ui.components.GoldOrnamentDivider
import com.example.ui.components.SlideInSection
import com.example.ui.theme.AntiqueGold
import com.example.ui.theme.DeepWalnut
import com.example.ui.theme.ElevatedBronze
import com.example.ui.theme.GoldBorderSubtle
import com.example.ui.theme.GoldWash
import com.example.ui.theme.HairlineUmber
import com.example.ui.theme.MutedParchment
import com.example.ui.theme.ObsidianEspresso
import com.example.ui.theme.QuietStone
import com.example.ui.theme.ScrimGradientBottom
import com.example.ui.theme.ScrimGradientTop
import com.example.ui.theme.WarmIvory
import kotlinx.coroutines.delay

@Composable
fun HomeScreen(
    lang: AppLanguage,
    favouriteIds: Set<String>,
    onToggleFavourite: (String) -> Unit,
    onOpenArtwork: (String) -> Unit,
    onOpenCategory: (ArtworkCategory) -> Unit,
    onOpenAllGallery: () -> Unit,
    onOpenExhibitions: () -> Unit,
    onOpenCommission: () -> Unit,
    onOpenAbout: () -> Unit,
    onOpenAdvisor: () -> Unit,
    bottomPadding: PaddingValues = PaddingValues(bottom = 28.dp)
) {
    val slides = GalleryData.heroSlides
    val pagerState = rememberPagerState(pageCount = { slides.size })
    val featured = GalleryData.artworks.filter { it.isFeatured }
    val upcoming = GalleryData.exhibitions.firstOrNull { it.isUpcoming } ?: GalleryData.exhibitions.first()

    // Auto-advance hero every 5 seconds while not dragging
    LaunchedEffect(pagerState.settledPage) {
        delay(5_000L)
        if (!pagerState.isScrollInProgress) {
            val next = (pagerState.currentPage + 1) % slides.size
            pagerState.animateScrollToPage(next, animationSpec = tween(750))
        }
    }

    LazyColumn(
        modifier = Modifier
            .fillMaxSize()
            .background(ObsidianEspresso),
        contentPadding = bottomPadding,
        verticalArrangement = Arrangement.spacedBy(28.dp)
    ) {
        // 1. Full-width hero slider with slow zoom & swipe
        item {
            Box(
                modifier = Modifier
                    .fillMaxWidth()
                    .height(470.dp)
            ) {
                HorizontalPager(
                    state = pagerState,
                    modifier = Modifier.fillMaxSize()
                ) { page ->
                    val slide = slides[page]
                    val zoomTransition = rememberInfiniteTransition(label = "kenBurns_$page")
                    val scale by zoomTransition.animateFloat(
                        initialValue = 1.0f,
                        targetValue = 1.08f,
                        animationSpec = infiniteRepeatable(
                            animation = tween(9000, easing = LinearEasing),
                            repeatMode = RepeatMode.Reverse
                        ),
                        label = "heroScale"
                    )
                    Box(modifier = Modifier.fillMaxSize()) {
                        GalleryImage(
                            drawableRes = slide.drawableRes,
                            contentDescription = slide.title(lang),
                            modifier = Modifier
                                .fillMaxSize()
                                .graphicsLayer {
                                    scaleX = scale
                                    scaleY = scale
                                }
                        )
                        // Dramatic top & bottom gallery scrim
                        Box(
                            modifier = Modifier
                                .fillMaxSize()
                                .background(
                                    Brush.verticalGradient(
                                        0.0f to ScrimGradientTop,
                                        0.42f to Color.Transparent,
                                        0.72f to ObsidianEspresso.copy(alpha = 0.78f),
                                        1.0f to ScrimGradientBottom
                                    )
                                )
                        )
                        Column(
                            modifier = Modifier
                                .align(Alignment.BottomStart)
                                .fillMaxWidth()
                                .padding(horizontal = 20.dp, vertical = 34.dp),
                            verticalArrangement = Arrangement.spacedBy(10.dp)
                        ) {
                            Text(
                                text = slide.eyebrow(lang),
                                style = MaterialTheme.typography.labelMedium,
                                color = AntiqueGold
                            )
                            Text(
                                text = slide.title(lang),
                                style = MaterialTheme.typography.displayLarge.copy(
                                    fontSize = if (lang == AppLanguage.UR) 34.sp else 42.sp,
                                    lineHeight = if (lang == AppLanguage.UR) 44.sp else 46.sp
                                ),
                                color = WarmIvory
                            )
                            Text(
                                text = slide.subtitle(lang),
                                style = MaterialTheme.typography.bodyLarge,
                                color = MutedParchment,
                                maxLines = 2,
                                overflow = TextOverflow.Ellipsis
                            )
                            Spacer(modifier = Modifier.height(6.dp))
                            Button(
                                onClick = {
                                    val targetId = slide.targetArtworkId
                                    if (targetId != null) onOpenArtwork(targetId) else onOpenAllGallery()
                                },
                                shape = RoundedCornerShape(6.dp),
                                colors = ButtonDefaults.buttonColors(
                                    containerColor = AntiqueGold,
                                    contentColor = ObsidianEspresso
                                ),
                                contentPadding = PaddingValues(horizontal = 22.dp, vertical = 14.dp),
                                modifier = Modifier
                                    .heightIn(min = 48.dp)
                                    .testTag("hero_cta_${slide.id}")
                            ) {
                                Text(
                                    text = slide.cta(lang),
                                    style = MaterialTheme.typography.labelLarge
                                )
                                Spacer(modifier = Modifier.width(8.dp))
                                Icon(
                                    imageVector = Icons.AutoMirrored.Filled.ArrowForward,
                                    contentDescription = null,
                                    modifier = Modifier.size(16.dp)
                                )
                            }
                        }
                    }
                }

                // Indicator dots
                Row(
                    modifier = Modifier
                        .align(Alignment.BottomEnd)
                        .padding(horizontal = 20.dp, vertical = 20.dp),
                    horizontalArrangement = Arrangement.spacedBy(6.dp),
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    repeat(slides.size) { idx ->
                        val active = pagerState.currentPage == idx
                        val width by animateDpAsState(
                            targetValue = if (active) 24.dp else 7.dp,
                            label = "dotWidth"
                        )
                        Box(
                            modifier = Modifier
                                .height(6.dp)
                                .width(width)
                                .clip(CircleShape)
                                .background(if (active) AntiqueGold else WarmIvory.copy(alpha = 0.45f))
                        )
                    }
                }
            }
        }

        // 2. Category chips (slide from left)
        item {
            SlideInSection(fromLeft = true, delayMillis = 60) {
                Column(verticalArrangement = Arrangement.spacedBy(12.dp)) {
                    Text(
                        text = if (lang == AppLanguage.UR) "اقسامِ فن" else "CURATED DISCIPLINES",
                        style = MaterialTheme.typography.labelMedium,
                        color = QuietStone,
                        modifier = Modifier.padding(horizontal = 16.dp)
                    )
                    CategoryChipRow(
                        selected = ArtworkCategory.ALL,
                        lang = lang,
                        onSelect = { onOpenCategory(it) },
                        categories = listOf(
                            ArtworkCategory.OIL,
                            ArtworkCategory.PORTRAITS,
                            ArtworkCategory.CALLIGRAPHY,
                            ArtworkCategory.LANDSCAPES,
                            ArtworkCategory.CITYSCAPES,
                            ArtworkCategory.ABSTRACT
                        )
                    )
                }
            }
        }

        // 3. Featured artworks carousel (slide from right)
        item {
            SlideInSection(fromLeft = false, delayMillis = 120) {
                Column(verticalArrangement = Arrangement.spacedBy(14.dp)) {
                    Row(
                        modifier = Modifier
                            .fillMaxWidth()
                            .padding(horizontal = 16.dp),
                        horizontalArrangement = Arrangement.SpaceBetween,
                        verticalAlignment = Alignment.Bottom
                    ) {
                        Column(verticalArrangement = Arrangement.spacedBy(2.dp)) {
                            Text(
                                text = if (lang == AppLanguage.UR) "نمایاں فن پارے" else "Featured Artworks",
                                style = MaterialTheme.typography.headlineLarge,
                                color = WarmIvory
                            )
                            Text(
                                text = if (lang == AppLanguage.UR) "موسمِ خزاں کا خصوصی انتخاب" else "Hand-selected by our curatorial desk",
                                style = MaterialTheme.typography.bodySmall,
                                color = QuietStone
                            )
                        }
                        TextButton(
                            onClick = onOpenAllGallery,
                            modifier = Modifier.heightIn(min = 48.dp)
                        ) {
                            Text(
                                text = if (lang == AppLanguage.UR) "سب دیکھیں" else "View All",
                                style = MaterialTheme.typography.labelLarge,
                                color = AntiqueGold
                            )
                        }
                    }

                    LazyRow(
                        contentPadding = PaddingValues(horizontal = 16.dp),
                        horizontalArrangement = Arrangement.spacedBy(14.dp)
                    ) {
                        itemsIndexed(featured, key = { _, art -> art.id }) { idx, art ->
                            ArtworkCard(
                                artwork = art,
                                lang = lang,
                                isFavourite = art.id in favouriteIds,
                                onToggleFavourite = { onToggleFavourite(art.id) },
                                onClick = { onOpenArtwork(art.id) },
                                staggerIndex = idx,
                                modifier = Modifier.width(232.dp)
                            )
                        }
                    }
                }
            }
        }

        // 4. Upcoming Exhibition Banner (slide from left)
        item {
            SlideInSection(fromLeft = true, delayMillis = 160) {
                Surface(
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(horizontal = 16.dp)
                        .testTag("upcoming_exhibition_banner")
                        .clickable(onClick = onOpenExhibitions),
                    shape = RoundedCornerShape(12.dp),
                    color = DeepWalnut,
                    border = BorderStroke(0.9.dp, GoldBorderSubtle)
                ) {
                    Column {
                        Box(
                            modifier = Modifier
                                .fillMaxWidth()
                                .aspectRatio(16f / 9f)
                                .clip(RoundedCornerShape(topStart = 12.dp, topEnd = 12.dp))
                        ) {
                            GalleryImage(
                                drawableRes = upcoming.drawableRes,
                                contentDescription = upcoming.title(lang),
                                modifier = Modifier.fillMaxSize()
                            )
                            Box(
                                modifier = Modifier
                                    .fillMaxSize()
                                    .background(
                                        Brush.verticalGradient(
                                            listOf(Color.Transparent, DeepWalnut.copy(alpha = 0.88f))
                                        )
                                    )
                            )
                            Row(
                                modifier = Modifier
                                    .align(Alignment.TopStart)
                                    .padding(12.dp)
                                    .clip(RoundedCornerShape(4.dp))
                                    .background(ObsidianEspresso.copy(alpha = 0.82f))
                                    .padding(horizontal = 10.dp, vertical = 5.dp),
                                verticalAlignment = Alignment.CenterVertically,
                                horizontalArrangement = Arrangement.spacedBy(6.dp)
                            ) {
                                Icon(
                                    imageVector = Icons.Filled.Event,
                                    contentDescription = null,
                                    tint = AntiqueGold,
                                    modifier = Modifier.size(13.dp)
                                )
                                Text(
                                    text = upcoming.status(lang).uppercase(),
                                    style = MaterialTheme.typography.labelSmall,
                                    color = AntiqueGold
                                )
                            }
                        }

                        Column(
                            modifier = Modifier.padding(18.dp),
                            verticalArrangement = Arrangement.spacedBy(8.dp)
                        ) {
                            Text(
                                text = upcoming.dateLabel(lang).uppercase(),
                                style = MaterialTheme.typography.labelMedium,
                                color = AntiqueGold
                            )
                            Text(
                                text = upcoming.title(lang),
                                style = MaterialTheme.typography.headlineMedium,
                                color = WarmIvory
                            )
                            Text(
                                text = upcoming.description(lang),
                                style = MaterialTheme.typography.bodyMedium,
                                color = MutedParchment,
                                maxLines = 3,
                                overflow = TextOverflow.Ellipsis
                            )
                            Spacer(modifier = Modifier.height(4.dp))
                            OutlinedButton(
                                onClick = onOpenExhibitions,
                                shape = RoundedCornerShape(6.dp),
                                border = BorderStroke(1.dp, AntiqueGold),
                                colors = ButtonDefaults.outlinedButtonColors(contentColor = AntiqueGold),
                                modifier = Modifier.heightIn(min = 48.dp)
                            ) {
                                Text(
                                    text = if (lang == AppLanguage.UR) "نمائش کی تفصیلات" else "Exhibition Details",
                                    style = MaterialTheme.typography.labelLarge
                                )
                            }
                        }
                    }
                }
            }
        }

        // 5. Gemini Art Advisor Invitation (slide from right)
        item {
            SlideInSection(fromLeft = false, delayMillis = 200) {
                Surface(
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(horizontal = 16.dp)
                        .testTag("home_advisor_card")
                        .clickable(onClick = onOpenAdvisor),
                    shape = RoundedCornerShape(12.dp),
                    color = ElevatedBronze,
                    border = BorderStroke(0.9.dp, GoldBorderSubtle)
                ) {
                    Row(
                        modifier = Modifier
                            .fillMaxWidth()
                            .padding(20.dp),
                        verticalAlignment = Alignment.CenterVertically,
                        horizontalArrangement = Arrangement.spacedBy(16.dp)
                    ) {
                        Box(
                            modifier = Modifier
                                .size(54.dp)
                                .clip(CircleShape)
                                .background(GoldWash),
                            contentAlignment = Alignment.Center
                        ) {
                            Icon(
                                imageVector = Icons.Filled.AutoAwesome,
                                contentDescription = null,
                                tint = AntiqueGold,
                                modifier = Modifier.size(26.dp)
                            )
                        }
                        Column(
                            modifier = Modifier.weight(1f),
                            verticalArrangement = Arrangement.spacedBy(4.dp)
                        ) {
                            Text(
                                text = if (lang == AppLanguage.UR) "آرٹ ایڈوائزر سے مشورہ کریں" else "Personal Art Advisor",
                                style = MaterialTheme.typography.titleLarge,
                                color = WarmIvory
                            )
                            Text(
                                text = if (lang == AppLanguage.UR) {
                                    "اپنا کمرہ، رنگ اور بجٹ بتائیں تاکہ ہم بہترین فن پارے تجویز کریں۔"
                                } else {
                                    "Describe your room, palette & budget for tailored picks from our collection."
                                },
                                style = MaterialTheme.typography.bodySmall,
                                color = MutedParchment
                            )
                        }
                        Icon(
                            imageVector = Icons.AutoMirrored.Filled.ArrowForward,
                            contentDescription = null,
                            tint = AntiqueGold
                        )
                    }
                }
            }
        }

        // 6. Commission & About secondary entry cards
        item {
            SlideInSection(fromLeft = true, delayMillis = 220) {
                Column(
                    modifier = Modifier.padding(horizontal = 16.dp),
                    verticalArrangement = Arrangement.spacedBy(16.dp)
                ) {
                    GoldOrnamentDivider()
                    Row(
                        modifier = Modifier.fillMaxWidth(),
                        horizontalArrangement = Arrangement.spacedBy(12.dp)
                    ) {
                        Surface(
                            modifier = Modifier
                                .weight(1f)
                                .testTag("open_commission_card")
                                .clickable(onClick = onOpenCommission),
                            shape = RoundedCornerShape(10.dp),
                            color = DeepWalnut,
                            border = BorderStroke(0.85.dp, HairlineUmber)
                        ) {
                            Column(
                                modifier = Modifier.padding(16.dp),
                                verticalArrangement = Arrangement.spacedBy(8.dp)
                            ) {
                                Icon(
                                    imageVector = Icons.Filled.Brush,
                                    contentDescription = null,
                                    tint = AntiqueGold,
                                    modifier = Modifier.size(22.dp)
                                )
                                Text(
                                    text = if (lang == AppLanguage.UR) "کمیشن آرٹ" else "Commission Art",
                                    style = MaterialTheme.typography.titleLarge.copy(fontSize = 18.sp),
                                    color = WarmIvory
                                )
                                Text(
                                    text = if (lang == AppLanguage.UR) "اپنی پسند کے مطابق فن پارہ بنوائیں" else "Bespoke sizes & palettes",
                                    style = MaterialTheme.typography.bodySmall,
                                    color = QuietStone
                                )
                            }
                        }

                        Surface(
                            modifier = Modifier
                                .weight(1f)
                                .testTag("open_about_card")
                                .clickable(onClick = onOpenAbout),
                            shape = RoundedCornerShape(10.dp),
                            color = DeepWalnut,
                            border = BorderStroke(0.85.dp, HairlineUmber)
                        ) {
                            Column(
                                modifier = Modifier.padding(16.dp),
                                verticalArrangement = Arrangement.spacedBy(8.dp)
                            ) {
                                Icon(
                                    imageVector = Icons.Filled.Museum,
                                    contentDescription = null,
                                    tint = AntiqueGold,
                                    modifier = Modifier.size(22.dp)
                                )
                                Text(
                                    text = if (lang == AppLanguage.UR) "ہمارے بارے میں" else "About Gallery",
                                    style = MaterialTheme.typography.titleLarge.copy(fontSize = 18.sp),
                                    color = WarmIvory
                                )
                                Text(
                                    text = if (lang == AppLanguage.UR) "لاہور میں ہمارا ورثہ اور فنکار" else "Heritage, artists & vision",
                                    style = MaterialTheme.typography.bodySmall,
                                    color = QuietStone
                                )
                            }
                        }
                    }

                    // Subtle footer
                    Text(
                        text = "${GalleryData.galleryInfo.name(lang)}  •  ${GalleryData.galleryInfo.city(lang)}",
                        style = MaterialTheme.typography.labelSmall.copy(fontWeight = FontWeight.Normal),
                        color = QuietStone,
                        modifier = Modifier
                            .align(Alignment.CenterHorizontally)
                            .padding(top = 6.dp)
                    )
                }
            }
        }
    }
}
