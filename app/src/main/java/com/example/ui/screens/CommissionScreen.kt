package com.example.ui.screens

import androidx.activity.compose.BackHandler
import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.ExperimentalLayoutApi
import androidx.compose.foundation.layout.FlowRow
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.WindowInsets
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.heightIn
import androidx.compose.foundation.layout.navigationBars
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.statusBars
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.layout.windowInsetsPadding
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.ArrowBack
import androidx.compose.material.icons.filled.Brush
import androidx.compose.material.icons.filled.Chat
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.OutlinedTextFieldDefaults
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import com.example.data.AppLanguage
import com.example.data.CommissionDraft
import com.example.data.GalleryData
import com.example.ui.theme.AntiqueGold
import com.example.ui.theme.DeepWalnut
import com.example.ui.theme.GoldBorderSubtle
import com.example.ui.theme.GoldWash
import com.example.ui.theme.HairlineUmber
import com.example.ui.theme.MutedParchment
import com.example.ui.theme.ObsidianEspresso
import com.example.ui.theme.QuietStone
import com.example.ui.theme.WarmIvory
import com.example.util.GalleryActions

@OptIn(ExperimentalLayoutApi::class)
@Composable
fun CommissionScreen(
    lang: AppLanguage,
    draft: CommissionDraft,
    onDraftChange: (CommissionDraft) -> Unit,
    onDraftSubmitted: () -> Unit,
    onBack: () -> Unit
) {
    val context = LocalContext.current
    val artTypes = if (lang == AppLanguage.UR) GalleryData.commissionArtTypesUr else GalleryData.commissionArtTypesEn

    BackHandler(onBack = onBack)

    Column(
        modifier = Modifier
            .fillMaxSize()
            .background(ObsidianEspresso)
    ) {
        // Header bar
        Row(
            modifier = Modifier
                .fillMaxWidth()
                .windowInsetsPadding(WindowInsets.statusBars)
                .padding(horizontal = 8.dp, vertical = 6.dp),
            verticalAlignment = Alignment.CenterVertically
        ) {
            IconButton(onClick = onBack, modifier = Modifier.testTag("commission_back_button")) {
                Icon(
                    imageVector = Icons.AutoMirrored.Filled.ArrowBack,
                    contentDescription = if (lang == AppLanguage.UR) "واپس" else "Back",
                    tint = WarmIvory
                )
            }
            Text(
                text = if (lang == AppLanguage.UR) "کمیشن آرٹ" else "Commission a Work",
                style = MaterialTheme.typography.headlineMedium,
                color = WarmIvory
            )
        }

        LazyColumn(
            modifier = Modifier.fillMaxSize(),
            contentPadding = PaddingValues(start = 16.dp, end = 16.dp, top = 8.dp, bottom = 36.dp),
            verticalArrangement = Arrangement.spacedBy(20.dp)
        ) {
            item {
                Text(
                    text = if (lang == AppLanguage.UR) {
                        "اپنی دیوار، رنگوں اور ذوق کے مطابق ہمارے فنکاروں سے منفرد فن پارہ تخلیق کروائیں۔"
                    } else {
                        "Work directly with Zarin Gallery artists to create a one-of-a-kind painting tailored to your wall dimensions and palette."
                    },
                    style = MaterialTheme.typography.bodyLarge,
                    color = MutedParchment
                )
            }

            // Art type selector
            item {
                Column(verticalArrangement = Arrangement.spacedBy(10.dp)) {
                    Text(
                        text = if (lang == AppLanguage.UR) "فن کی قسم" else "ARTWORK TYPE",
                        style = MaterialTheme.typography.labelMedium,
                        color = AntiqueGold
                    )
                    FlowRow(
                        horizontalArrangement = Arrangement.spacedBy(8.dp),
                        verticalArrangement = Arrangement.spacedBy(8.dp)
                    ) {
                        artTypes.forEach { type ->
                            val selected = draft.artType == type
                            SelectablePill(
                                label = type,
                                selected = selected,
                                onClick = { onDraftChange(draft.copy(artType = type)) }
                            )
                        }
                    }
                }
            }

            // Size selector
            item {
                Column(verticalArrangement = Arrangement.spacedBy(10.dp)) {
                    Text(
                        text = if (lang == AppLanguage.UR) "موزوں سائز" else "PREFERRED SIZE",
                        style = MaterialTheme.typography.labelMedium,
                        color = AntiqueGold
                    )
                    FlowRow(
                        horizontalArrangement = Arrangement.spacedBy(8.dp),
                        verticalArrangement = Arrangement.spacedBy(8.dp)
                    ) {
                        GalleryData.commissionSizes.forEach { size ->
                            val selected = draft.size == size
                            SelectablePill(
                                label = size,
                                selected = selected,
                                onClick = { onDraftChange(draft.copy(size = size)) }
                            )
                        }
                    }
                }
            }

            // Budget selector
            item {
                Column(verticalArrangement = Arrangement.spacedBy(10.dp)) {
                    Text(
                        text = if (lang == AppLanguage.UR) "بجٹ کی حد (PKR)" else "ESTIMATED BUDGET (PKR)",
                        style = MaterialTheme.typography.labelMedium,
                        color = AntiqueGold
                    )
                    FlowRow(
                        horizontalArrangement = Arrangement.spacedBy(8.dp),
                        verticalArrangement = Arrangement.spacedBy(8.dp)
                    ) {
                        GalleryData.commissionBudgets.forEach { budget ->
                            val selected = draft.budget == budget
                            SelectablePill(
                                label = budget,
                                selected = selected,
                                onClick = { onDraftChange(draft.copy(budget = budget)) }
                            )
                        }
                    }
                }
            }

            // Notes
            item {
                Column(verticalArrangement = Arrangement.spacedBy(8.dp)) {
                    Text(
                        text = if (lang == AppLanguage.UR) "رنگ، کمرے اور خیال کی تفصیل" else "ROOM, PALETTE & NOTES",
                        style = MaterialTheme.typography.labelMedium,
                        color = AntiqueGold
                    )
                    OutlinedTextField(
                        value = draft.notes,
                        onValueChange = { onDraftChange(draft.copy(notes = it)) },
                        placeholder = {
                            Text(
                                text = if (lang == AppLanguage.UR) {
                                    "مثال: ڈرائنگ روم کی کریم دیوار، سنہری اور اخروٹی رنگ، 4 ہفتے کا وقت..."
                                } else {
                                    "e.g. Warm walnut living room, touches of antique gold & ivory, target delivery date..."
                                },
                                color = QuietStone,
                                style = MaterialTheme.typography.bodyMedium
                            )
                        },
                        minLines = 4,
                        shape = RoundedCornerShape(10.dp),
                        colors = OutlinedTextFieldDefaults.colors(
                            focusedBorderColor = AntiqueGold,
                            unfocusedBorderColor = HairlineUmber,
                            focusedContainerColor = DeepWalnut,
                            unfocusedContainerColor = DeepWalnut,
                            focusedTextColor = WarmIvory,
                            unfocusedTextColor = WarmIvory,
                            cursorColor = AntiqueGold
                        ),
                        modifier = Modifier
                            .fillMaxWidth()
                            .testTag("commission_notes_input")
                    )
                }
            }

            // Live Summary Card
            item {
                Surface(
                    modifier = Modifier.fillMaxWidth(),
                    shape = RoundedCornerShape(12.dp),
                    color = GoldWash,
                    border = BorderStroke(0.85.dp, GoldBorderSubtle)
                ) {
                    Column(
                        modifier = Modifier.padding(16.dp),
                        verticalArrangement = Arrangement.spacedBy(8.dp)
                    ) {
                        Row(
                            verticalAlignment = Alignment.CenterVertically,
                            horizontalArrangement = Arrangement.spacedBy(8.dp)
                        ) {
                            Icon(
                                imageVector = Icons.Filled.Brush,
                                contentDescription = null,
                                tint = AntiqueGold,
                                modifier = Modifier.size(18.dp)
                            )
                            Text(
                                text = if (lang == AppLanguage.UR) "درخواست کا خلاصہ" else "Commission Summary",
                                style = MaterialTheme.typography.titleMedium,
                                color = WarmIvory
                            )
                        }
                        Text(
                            text = "${draft.artType}  •  ${draft.size}",
                            style = MaterialTheme.typography.bodyMedium.copy(fontWeight = FontWeight.Medium),
                            color = WarmIvory
                        )
                        Text(
                            text = draft.budget,
                            style = MaterialTheme.typography.bodyMedium,
                            color = AntiqueGold
                        )
                        Text(
                            text = if (lang == AppLanguage.UR) {
                                "آپ کی تفصیل محفوظ ہے — واٹس ایپ پر ہمارے کیوریٹر سے گفتگو شروع کریں۔"
                            } else {
                                "Draft auto-saved locally. Sending opens WhatsApp with your commission brief."
                            },
                            style = MaterialTheme.typography.bodySmall,
                            color = MutedParchment
                        )
                    }
                }
            }

            item {
                Button(
                    onClick = {
                        GalleryActions.sendCommission(context, draft, lang)
                        onDraftSubmitted()
                    },
                    shape = RoundedCornerShape(8.dp),
                    colors = ButtonDefaults.buttonColors(
                        containerColor = AntiqueGold,
                        contentColor = ObsidianEspresso
                    ),
                    modifier = Modifier
                        .fillMaxWidth()
                        .windowInsetsPadding(WindowInsets.navigationBars)
                        .heightIn(min = 52.dp)
                        .testTag("commission_submit_button")
                ) {
                    Icon(
                        imageVector = Icons.Filled.Chat,
                        contentDescription = null,
                        modifier = Modifier.size(18.dp)
                    )
                    Spacer(modifier = Modifier.width(8.dp))
                    Text(
                        text = if (lang == AppLanguage.UR) "واٹس ایپ پر خلاصہ بھیجیں" else "Send Summary to WhatsApp",
                        style = MaterialTheme.typography.labelLarge
                    )
                }
            }
        }
    }
}

@Composable
private fun SelectablePill(
    label: String,
    selected: Boolean,
    onClick: () -> Unit
) {
    Surface(
        modifier = Modifier
            .heightIn(min = 48.dp)
            .clickable(onClick = onClick),
        shape = RoundedCornerShape(24.dp),
        color = if (selected) AntiqueGold else DeepWalnut,
        border = BorderStroke(
            width = 0.85.dp,
            color = if (selected) AntiqueGold else HairlineUmber
        )
    ) {
        Box(
            contentAlignment = Alignment.Center,
            modifier = Modifier.padding(horizontal = 16.dp, vertical = 10.dp)
        ) {
            Text(
                text = label,
                style = MaterialTheme.typography.labelLarge.copy(
                    fontWeight = if (selected) FontWeight.SemiBold else FontWeight.Medium
                ),
                color = if (selected) ObsidianEspresso else MutedParchment
            )
        }
    }
}
