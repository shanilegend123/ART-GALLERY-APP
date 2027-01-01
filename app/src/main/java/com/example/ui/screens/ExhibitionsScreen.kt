package com.example.ui.screens

import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.background
import androidx.compose.foundation.border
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
import androidx.compose.foundation.lazy.itemsIndexed
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.CalendarMonth
import androidx.compose.material.icons.filled.LocationOn
import androidx.compose.material.icons.filled.Person
import androidx.compose.material.icons.filled.Schedule
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedButton
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.unit.dp
import com.example.data.AppLanguage
import com.example.data.GalleryData
import com.example.ui.components.GalleryImage
import com.example.ui.components.SlideInSection
import com.example.ui.theme.AntiqueGold
import com.example.ui.theme.AvailableBg
import com.example.ui.theme.AvailableEmerald
import com.example.ui.theme.DeepWalnut
import com.example.ui.theme.GoldBorderSubtle
import com.example.ui.theme.GoldWash
import com.example.ui.theme.HairlineUmber
import com.example.ui.theme.MutedParchment
import com.example.ui.theme.ObsidianEspresso
import com.example.ui.theme.QuietStone
import com.example.ui.theme.WarmIvory
import com.example.util.GalleryActions

@Composable
fun ExhibitionsScreen(
    lang: AppLanguage,
    bottomPadding: PaddingValues = PaddingValues(bottom = 28.dp)
) {
    val context = LocalContext.current

    LazyColumn(
        modifier = Modifier
            .fillMaxSize()
            .background(ObsidianEspresso),
        contentPadding = PaddingValues(
            start = 16.dp,
            end = 16.dp,
            top = 18.dp,
            bottom = bottomPadding.calculateBottomPadding() + 24.dp
        ),
        verticalArrangement = Arrangement.spacedBy(20.dp)
    ) {
        item {
            Column(verticalArrangement = Arrangement.spacedBy(4.dp)) {
                Text(
                    text = if (lang == AppLanguage.UR) "نمائش گاہ" else "CURATED PROGRAMME",
                    style = MaterialTheme.typography.labelMedium,
                    color = AntiqueGold
                )
                Text(
                    text = if (lang == AppLanguage.UR) "نمائشیں" else "Exhibitions",
                    style = MaterialTheme.typography.displayMedium,
                    color = WarmIvory
                )
                Text(
                    text = if (lang == AppLanguage.UR) {
                        "لاہور میں ہماری آنے والی، جاری اور گزشتہ نمائشوں کا شیڈول۔"
                    } else {
                        "Upcoming openings, current showcases, and archival shows in Lahore."
                    },
                    style = MaterialTheme.typography.bodyMedium,
                    color = MutedParchment
                )
            }
        }

        itemsIndexed(GalleryData.exhibitions, key = { _, ex -> ex.id }) { idx, exhibition ->
            val isPast = exhibition.statusEn.equals("Past", ignoreCase = true)
            val badgeBg = when {
                exhibition.isUpcoming -> GoldWash
                !isPast -> AvailableBg
                else -> ObsidianEspresso.copy(alpha = 0.72f)
            }
            val badgeFg = when {
                exhibition.isUpcoming -> AntiqueGold
                !isPast -> AvailableEmerald
                else -> QuietStone
            }

            SlideInSection(fromLeft = idx % 2 == 0, delayMillis = idx * 60) {
                Surface(
                    modifier = Modifier
                        .fillMaxWidth()
                        .testTag("exhibition_card_${exhibition.id}"),
                    shape = RoundedCornerShape(12.dp),
                    color = DeepWalnut,
                    border = BorderStroke(
                        width = 0.85.dp,
                        color = if (exhibition.isUpcoming) GoldBorderSubtle else HairlineUmber
                    )
                ) {
                    Column {
                        Box(
                            modifier = Modifier
                                .fillMaxWidth()
                                .aspectRatio(16f / 9f)
                                .clip(RoundedCornerShape(topStart = 12.dp, topEnd = 12.dp))
                        ) {
                            GalleryImage(
                                drawableRes = exhibition.drawableRes,
                                contentDescription = exhibition.title(lang),
                                modifier = Modifier.fillMaxSize()
                            )
                            Box(
                                modifier = Modifier
                                    .fillMaxSize()
                                    .background(
                                        Brush.verticalGradient(
                                            listOf(Color.Transparent, DeepWalnut.copy(alpha = 0.82f))
                                        )
                                    )
                            )
                            Box(
                                modifier = Modifier
                                    .align(Alignment.TopStart)
                                    .padding(12.dp)
                                    .clip(RoundedCornerShape(4.dp))
                                    .background(badgeBg)
                                    .border(0.7.dp, badgeFg.copy(alpha = 0.6f), RoundedCornerShape(4.dp))
                                    .padding(horizontal = 10.dp, vertical = 4.dp)
                            ) {
                                Text(
                                    text = exhibition.status(lang).uppercase(),
                                    style = MaterialTheme.typography.labelSmall,
                                    color = badgeFg
                                )
                            }
                        }

                        Column(
                            modifier = Modifier.padding(18.dp),
                            verticalArrangement = Arrangement.spacedBy(10.dp)
                        ) {
                            Text(
                                text = exhibition.dateLabel(lang).uppercase(),
                                style = MaterialTheme.typography.labelMedium,
                                color = AntiqueGold
                            )
                            Text(
                                text = exhibition.title(lang),
                                style = MaterialTheme.typography.headlineMedium,
                                color = WarmIvory
                            )
                            Text(
                                text = exhibition.description(lang),
                                style = MaterialTheme.typography.bodyMedium,
                                color = MutedParchment
                            )

                            Column(
                                verticalArrangement = Arrangement.spacedBy(6.dp),
                                modifier = Modifier.padding(top = 4.dp)
                            ) {
                                Row(
                                    verticalAlignment = Alignment.CenterVertically,
                                    horizontalArrangement = Arrangement.spacedBy(8.dp)
                                ) {
                                    Icon(
                                        imageVector = Icons.Filled.Schedule,
                                        contentDescription = null,
                                        tint = QuietStone,
                                        modifier = Modifier.size(16.dp)
                                    )
                                    Text(
                                        text = exhibition.timeLabel(lang),
                                        style = MaterialTheme.typography.bodySmall,
                                        color = QuietStone
                                    )
                                }
                                Row(
                                    verticalAlignment = Alignment.CenterVertically,
                                    horizontalArrangement = Arrangement.spacedBy(8.dp)
                                ) {
                                    Icon(
                                        imageVector = Icons.Filled.LocationOn,
                                        contentDescription = null,
                                        tint = QuietStone,
                                        modifier = Modifier.size(16.dp)
                                    )
                                    Text(
                                        text = exhibition.venue(lang),
                                        style = MaterialTheme.typography.bodySmall,
                                        color = QuietStone
                                    )
                                }
                                Row(
                                    verticalAlignment = Alignment.CenterVertically,
                                    horizontalArrangement = Arrangement.spacedBy(8.dp)
                                ) {
                                    Icon(
                                        imageVector = Icons.Filled.Person,
                                        contentDescription = null,
                                        tint = QuietStone,
                                        modifier = Modifier.size(16.dp)
                                    )
                                    Text(
                                        text = exhibition.curator(lang),
                                        style = MaterialTheme.typography.bodySmall,
                                        color = QuietStone
                                    )
                                }
                            }

                            if (!isPast) {
                                Spacer(modifier = Modifier.height(4.dp))
                                OutlinedButton(
                                    onClick = { GalleryActions.addExhibitionToCalendar(context, exhibition, lang) },
                                    shape = RoundedCornerShape(8.dp),
                                    border = BorderStroke(1.dp, AntiqueGold),
                                    colors = ButtonDefaults.outlinedButtonColors(contentColor = AntiqueGold),
                                    modifier = Modifier
                                        .fillMaxWidth()
                                        .heightIn(min = 48.dp)
                                        .testTag("add_calendar_${exhibition.id}")
                                ) {
                                    Icon(
                                        imageVector = Icons.Filled.CalendarMonth,
                                        contentDescription = null,
                                        modifier = Modifier.size(17.dp)
                                    )
                                    Spacer(modifier = Modifier.width(8.dp))
                                    Text(
                                        text = if (lang == AppLanguage.UR) "کیلنڈر میں شامل کریں (.ics)" else "Add to Calendar (.ics)",
                                        style = MaterialTheme.typography.labelLarge
                                    )
                                }
                            }
                        }
                    }
                }
            }
        }
    }
}
