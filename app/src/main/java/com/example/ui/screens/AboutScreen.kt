package com.example.ui.screens

import androidx.activity.compose.BackHandler
import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.WindowInsets
import androidx.compose.foundation.layout.aspectRatio
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.heightIn
import androidx.compose.foundation.layout.navigationBars
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.statusBars
import androidx.compose.foundation.layout.windowInsetsPadding
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.ArrowBack
import androidx.compose.material.icons.filled.Verified
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import com.example.R
import com.example.data.AppLanguage
import com.example.data.GalleryData
import com.example.ui.components.GalleryImage
import com.example.ui.components.GoldOrnamentDivider
import com.example.ui.theme.AntiqueGold
import com.example.ui.theme.DeepWalnut
import com.example.ui.theme.GoldWash
import com.example.ui.theme.HairlineUmber
import com.example.ui.theme.MutedParchment
import com.example.ui.theme.ObsidianEspresso
import com.example.ui.theme.QuietStone
import com.example.ui.theme.WarmIvory

@Composable
fun AboutScreen(
    lang: AppLanguage,
    onBack: () -> Unit,
    onOpenCommission: () -> Unit
) {
    BackHandler(onBack = onBack)

    LazyColumn(
        modifier = Modifier
            .fillMaxSize()
            .background(ObsidianEspresso),
        contentPadding = PaddingValues(bottom = 36.dp),
        verticalArrangement = Arrangement.spacedBy(20.dp)
    ) {
        item {
            Box(
                modifier = Modifier
                    .fillMaxWidth()
                    .aspectRatio(16f / 10f)
            ) {
                GalleryImage(
                    drawableRes = R.drawable.img_exhibition_hero,
                    contentDescription = GalleryData.galleryInfo.name(lang),
                    modifier = Modifier.fillMaxSize()
                )
                Box(
                    modifier = Modifier
                        .fillMaxSize()
                        .background(
                            Brush.verticalGradient(
                                listOf(ObsidianEspresso.copy(alpha = 0.65f), ObsidianEspresso.copy(alpha = 0.92f))
                            )
                        )
                )
                IconButton(
                    onClick = onBack,
                    modifier = Modifier
                        .windowInsetsPadding(WindowInsets.statusBars)
                        .padding(8.dp)
                        .align(Alignment.TopStart)
                ) {
                    Icon(
                        imageVector = Icons.AutoMirrored.Filled.ArrowBack,
                        contentDescription = if (lang == AppLanguage.UR) "واپس" else "Back",
                        tint = WarmIvory
                    )
                }
                Column(
                    modifier = Modifier
                        .align(Alignment.BottomStart)
                        .padding(horizontal = 20.dp, vertical = 20.dp),
                    verticalArrangement = Arrangement.spacedBy(4.dp)
                ) {
                    Text(
                        text = if (lang == AppLanguage.UR) "قائم شدہ 2016 • لاہور" else "ESTABLISHED 2016 • LAHORE",
                        style = MaterialTheme.typography.labelMedium,
                        color = AntiqueGold
                    )
                    Text(
                        text = GalleryData.galleryInfo.name(lang),
                        style = MaterialTheme.typography.displayMedium,
                        color = WarmIvory
                    )
                }
            }
        }

        item {
            Column(
                modifier = Modifier.padding(horizontal = 20.dp),
                verticalArrangement = Arrangement.spacedBy(14.dp)
            ) {
                Text(
                    text = if (lang == AppLanguage.UR) {
                        "زرین گیلری لاہور کے قلب میں عصری پاکستانی فنونِ لطیفہ، جدید خطاطی اور ثقافتی ورثے کا ایک پرسکون مرکز ہے۔ ہم جمع کاروں اور فنکاروں کو خوبصورتی، اصالت اور اعتماد کے رشتے میں جوڑتے ہیں۔"
                    } else {
                        "Founded in the heart of Gulberg III, Zarin Gallery curates museum-grade contemporary Pakistani oil paintings, gilded calligraphy, and atmospheric heritage works. Our salon bridges enduring South Asian craft with modern architectural interiors."
                    },
                    style = MaterialTheme.typography.bodyLarge,
                    color = MutedParchment
                )

                // Highlights strip
                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.spacedBy(10.dp)
                ) {
                    StatCard("10+", if (lang == AppLanguage.UR) "سال" else "Years", Modifier.weight(1f))
                    StatCard("28+", if (lang == AppLanguage.UR) "فنکار" else "Artists", Modifier.weight(1f))
                    StatCard("450+", if (lang == AppLanguage.UR) "فن پارے" else "Placed Works", Modifier.weight(1f))
                }

                GoldOrnamentDivider(modifier = Modifier.padding(vertical = 4.dp))

                Text(
                    text = if (lang == AppLanguage.UR) "نمائندگی کردہ فنکار" else "Represented Artists",
                    style = MaterialTheme.typography.headlineMedium,
                    color = WarmIvory
                )

                Column(verticalArrangement = Arrangement.spacedBy(10.dp)) {
                    GalleryData.artists.forEach { artist ->
                        Surface(
                            modifier = Modifier.fillMaxWidth(),
                            shape = RoundedCornerShape(10.dp),
                            color = DeepWalnut,
                            border = BorderStroke(0.75.dp, HairlineUmber)
                        ) {
                            Row(
                                modifier = Modifier
                                    .fillMaxWidth()
                                    .padding(horizontal = 16.dp, vertical = 14.dp),
                                horizontalArrangement = Arrangement.SpaceBetween,
                                verticalAlignment = Alignment.CenterVertically
                            ) {
                                Column(verticalArrangement = Arrangement.spacedBy(2.dp)) {
                                    Text(
                                        text = if (lang == AppLanguage.UR) artist.nameUr else artist.nameEn,
                                        style = MaterialTheme.typography.titleLarge.copy(fontWeight = FontWeight.Medium),
                                        color = WarmIvory
                                    )
                                    Text(
                                        text = if (lang == AppLanguage.UR) artist.specialtyUr else artist.specialtyEn,
                                        style = MaterialTheme.typography.bodySmall,
                                        color = MutedParchment
                                    )
                                }
                                Text(
                                    text = if (lang == AppLanguage.UR) artist.cityUr else artist.cityEn,
                                    style = MaterialTheme.typography.labelMedium,
                                    color = AntiqueGold
                                )
                            }
                        }
                    }
                }

                // Promise card
                Surface(
                    modifier = Modifier.fillMaxWidth(),
                    shape = RoundedCornerShape(12.dp),
                    color = GoldWash,
                    border = BorderStroke(0.85.dp, AntiqueGold.copy(alpha = 0.4f))
                ) {
                    Row(
                        modifier = Modifier.padding(16.dp),
                        horizontalArrangement = Arrangement.spacedBy(12.dp),
                        verticalAlignment = Alignment.Top
                    ) {
                        Box(
                            modifier = Modifier
                                .size(38.dp)
                                .clip(CircleShape)
                                .background(ObsidianEspresso.copy(alpha = 0.7f)),
                            contentAlignment = Alignment.Center
                        ) {
                            Icon(
                                imageVector = Icons.Filled.Verified,
                                contentDescription = null,
                                tint = AntiqueGold,
                                modifier = Modifier.size(20.dp)
                            )
                        }
                        Column(verticalArrangement = Arrangement.spacedBy(4.dp)) {
                            Text(
                                text = if (lang == AppLanguage.UR) "اصالت کی ضمانت" else "Provenance & Framing Promise",
                                style = MaterialTheme.typography.titleMedium,
                                color = WarmIvory
                            )
                            Text(
                                text = if (lang == AppLanguage.UR) {
                                    "ہر فن پارہ فنکار کے دستخط شدہ تصدیقی سرٹیفکیٹ، محفوظ پیکنگ اور پورے پاکستان میں ترسیل کی سہولت کے ساتھ پیش کیا جاتا ہے۔"
                                } else {
                                    "Every acquisition includes a signed certificate of authenticity, archival custom framing, and insured white-glove delivery across Pakistan and worldwide."
                                },
                                style = MaterialTheme.typography.bodySmall,
                                color = MutedParchment
                            )
                        }
                    }
                }

                Button(
                    onClick = onOpenCommission,
                    shape = RoundedCornerShape(8.dp),
                    colors = ButtonDefaults.buttonColors(
                        containerColor = AntiqueGold,
                        contentColor = ObsidianEspresso
                    ),
                    modifier = Modifier
                        .fillMaxWidth()
                        .windowInsetsPadding(WindowInsets.navigationBars)
                        .heightIn(min = 50.dp)
                ) {
                    Text(
                        text = if (lang == AppLanguage.UR) "اپنی مرضی کا فن پارہ بنوائیں" else "Request a Bespoke Commission",
                        style = MaterialTheme.typography.labelLarge
                    )
                }
            }
        }
    }
}

@Composable
private fun StatCard(value: String, label: String, modifier: Modifier = Modifier) {
    Surface(
        modifier = modifier,
        shape = RoundedCornerShape(10.dp),
        color = DeepWalnut,
        border = BorderStroke(0.75.dp, HairlineUmber)
    ) {
        Column(
            modifier = Modifier.padding(vertical = 16.dp, horizontal = 8.dp),
            horizontalAlignment = Alignment.CenterHorizontally,
            verticalArrangement = Arrangement.spacedBy(2.dp)
        ) {
            Text(
                text = value,
                style = MaterialTheme.typography.headlineLarge,
                color = AntiqueGold
            )
            Text(
                text = label,
                style = MaterialTheme.typography.labelSmall,
                color = QuietStone
            )
        }
    }
}
