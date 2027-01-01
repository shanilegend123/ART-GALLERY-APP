package com.example.ui.screens

import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.Canvas
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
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
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Call
import androidx.compose.material.icons.filled.Chat
import androidx.compose.material.icons.filled.Directions
import androidx.compose.material.icons.filled.Email
import androidx.compose.material.icons.filled.LocationOn
import androidx.compose.material.icons.filled.Public
import androidx.compose.material.icons.filled.Schedule
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedButton
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.OutlinedTextFieldDefaults
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import com.example.data.AppLanguage
import com.example.data.EnquiryDraft
import com.example.data.GalleryData
import com.example.ui.components.GoldOrnamentDivider
import com.example.ui.theme.AntiqueGold
import com.example.ui.theme.DeepWalnut
import com.example.ui.theme.ElevatedBronze
import com.example.ui.theme.GoldBorderSubtle
import com.example.ui.theme.GoldWash
import com.example.ui.theme.HairlineUmber
import com.example.ui.theme.MutedParchment
import com.example.ui.theme.ObsidianEspresso
import com.example.ui.theme.QuietStone
import com.example.ui.theme.WarmIvory
import com.example.util.GalleryActions

@Composable
fun ContactScreen(
    lang: AppLanguage,
    draft: EnquiryDraft,
    onDraftChange: (EnquiryDraft) -> Unit,
    onDraftSubmitted: () -> Unit,
    onOpenCommission: () -> Unit,
    onOpenAbout: () -> Unit,
    bottomPadding: PaddingValues = PaddingValues(bottom = 28.dp)
) {
    val context = LocalContext.current
    val info = GalleryData.galleryInfo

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
        verticalArrangement = Arrangement.spacedBy(18.dp)
    ) {
        item {
            Column(verticalArrangement = Arrangement.spacedBy(4.dp)) {
                Text(
                    text = if (lang == AppLanguage.UR) "لاہور سیلون" else "VISIT & INQUIRE",
                    style = MaterialTheme.typography.labelMedium,
                    color = AntiqueGold
                )
                Text(
                    text = if (lang == AppLanguage.UR) "رابطہ" else "Contact",
                    style = MaterialTheme.typography.displayMedium,
                    color = WarmIvory
                )
            }
        }

        // Quick action tiles: Call, WhatsApp, Email
        item {
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.spacedBy(10.dp)
            ) {
                QuickContactTile(
                    icon = Icons.Filled.Call,
                    label = if (lang == AppLanguage.UR) "کال" else "Call",
                    onClick = { GalleryActions.dialGallery(context) },
                    modifier = Modifier.weight(1f).testTag("contact_call")
                )
                QuickContactTile(
                    icon = Icons.Filled.Chat,
                    label = if (lang == AppLanguage.UR) "واٹس ایپ" else "WhatsApp",
                    onClick = {
                        GalleryActions.openWhatsApp(
                            context,
                            if (lang == AppLanguage.UR) "السلام علیکم زرین گیلری!" else "Hello Zarin Gallery, I would like to speak with a curator."
                        )
                    },
                    highlighted = true,
                    modifier = Modifier.weight(1f).testTag("contact_whatsapp")
                )
                QuickContactTile(
                    icon = Icons.Filled.Email,
                    label = if (lang == AppLanguage.UR) "ای میل" else "Email",
                    onClick = { GalleryActions.sendEmail(context) },
                    modifier = Modifier.weight(1f).testTag("contact_email")
                )
            }
        }

        // Social Links Row
        item {
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.spacedBy(10.dp)
            ) {
                SocialPill("Instagram", { GalleryActions.openUrl(context, info.instagramUrl) }, Modifier.weight(1f))
                SocialPill("Facebook", { GalleryActions.openUrl(context, info.facebookUrl) }, Modifier.weight(1f))
                SocialPill("TikTok", { GalleryActions.openUrl(context, info.tiktokUrl) }, Modifier.weight(1f))
            }
        }

        // Address, Hours & Stylized Map Preview + Get Directions
        item {
            Surface(
                modifier = Modifier.fillMaxWidth(),
                shape = RoundedCornerShape(12.dp),
                color = DeepWalnut,
                border = BorderStroke(0.85.dp, HairlineUmber)
            ) {
                Column(
                    modifier = Modifier.padding(16.dp),
                    verticalArrangement = Arrangement.spacedBy(14.dp)
                ) {
                    // Stylized dark architectural Gulberg map card
                    Box(
                        modifier = Modifier
                            .fillMaxWidth()
                            .height(148.dp)
                            .clip(RoundedCornerShape(8.dp))
                            .background(ObsidianEspresso)
                            .clickable { GalleryActions.openUrl(context, info.mapsUrl) }
                    ) {
                        Canvas(modifier = Modifier.fillMaxSize()) {
                            val gridColor = HairlineUmber.copy(alpha = 0.7f)
                            for (i in 1..6) {
                                val x = size.width * (i / 7f)
                                drawLine(gridColor, Offset(x, 0f), Offset(x, size.height), strokeWidth = 1.5f)
                            }
                            for (j in 1..4) {
                                val y = size.height * (j / 5f)
                                drawLine(gridColor, Offset(0f, y), Offset(size.width, y), strokeWidth = 1.5f)
                            }
                            // MM Alam Road diagonal boulevard accent
                            drawLine(
                                AntiqueGold.copy(alpha = 0.45f),
                                Offset(0f, size.height * 0.78f),
                                Offset(size.width, size.height * 0.22f),
                                strokeWidth = 6f
                            )
                            drawLine(
                                MutedParchment.copy(alpha = 0.25f),
                                Offset(size.width * 0.25f, 0f),
                                Offset(size.width * 0.65f, size.height),
                                strokeWidth = 4f
                            )
                            // Location pin glow
                            val pinCenter = Offset(size.width * 0.52f, size.height * 0.48f)
                            drawCircle(
                                brush = Brush.radialGradient(
                                    colors = listOf(AntiqueGold.copy(alpha = 0.42f), AntiqueGold.copy(alpha = 0f)),
                                    center = pinCenter,
                                    radius = 52f
                                ),
                                radius = 52f,
                                center = pinCenter
                            )
                            drawCircle(AntiqueGold, radius = 9f, center = pinCenter)
                        }
                        Box(
                            modifier = Modifier
                                .align(Alignment.BottomStart)
                                .padding(10.dp)
                                .clip(RoundedCornerShape(4.dp))
                                .background(ObsidianEspresso.copy(alpha = 0.85f))
                                .padding(horizontal = 8.dp, vertical = 4.dp)
                        ) {
                            Text(
                                text = "MM ALAM RD • GULBERG III, LAHORE",
                                style = MaterialTheme.typography.labelSmall,
                                color = AntiqueGold
                            )
                        }
                    }

                    Row(
                        verticalAlignment = Alignment.Top,
                        horizontalArrangement = Arrangement.spacedBy(10.dp)
                    ) {
                        Icon(
                            imageVector = Icons.Filled.LocationOn,
                            contentDescription = null,
                            tint = AntiqueGold,
                            modifier = Modifier.size(19.dp)
                        )
                        Column(verticalArrangement = Arrangement.spacedBy(2.dp)) {
                            Text(
                                text = if (lang == AppLanguage.UR) "پتہ" else "Address",
                                style = MaterialTheme.typography.labelMedium,
                                color = QuietStone
                            )
                            Text(
                                text = info.address(lang),
                                style = MaterialTheme.typography.bodyMedium,
                                color = WarmIvory
                            )
                        }
                    }

                    Row(
                        verticalAlignment = Alignment.Top,
                        horizontalArrangement = Arrangement.spacedBy(10.dp)
                    ) {
                        Icon(
                            imageVector = Icons.Filled.Schedule,
                            contentDescription = null,
                            tint = AntiqueGold,
                            modifier = Modifier.size(19.dp)
                        )
                        Column(verticalArrangement = Arrangement.spacedBy(2.dp)) {
                            Text(
                                text = if (lang == AppLanguage.UR) "اوقاتِ کار" else "Opening Hours",
                                style = MaterialTheme.typography.labelMedium,
                                color = QuietStone
                            )
                            Text(
                                text = info.hours(lang),
                                style = MaterialTheme.typography.bodyMedium,
                                color = WarmIvory
                            )
                        }
                    }

                    OutlinedButton(
                        onClick = { GalleryActions.openUrl(context, info.mapsUrl) },
                        shape = RoundedCornerShape(8.dp),
                        border = BorderStroke(1.dp, AntiqueGold),
                        colors = ButtonDefaults.outlinedButtonColors(contentColor = AntiqueGold),
                        modifier = Modifier
                            .fillMaxWidth()
                            .heightIn(min = 48.dp)
                            .testTag("get_directions_button")
                    ) {
                        Icon(
                            imageVector = Icons.Filled.Directions,
                            contentDescription = null,
                            modifier = Modifier.size(18.dp)
                        )
                        Spacer(modifier = Modifier.width(8.dp))
                        Text(
                            text = if (lang == AppLanguage.UR) "گوگل میپس پر راستہ دیکھیں" else "Get Directions",
                            style = MaterialTheme.typography.labelLarge
                        )
                    }
                }
            }
        }

        // Enquiry form (persisted draft -> WhatsApp)
        item {
            Surface(
                modifier = Modifier.fillMaxWidth(),
                shape = RoundedCornerShape(12.dp),
                color = DeepWalnut,
                border = BorderStroke(0.85.dp, HairlineUmber)
            ) {
                Column(
                    modifier = Modifier.padding(18.dp),
                    verticalArrangement = Arrangement.spacedBy(12.dp)
                ) {
                    Text(
                        text = if (lang == AppLanguage.UR) "پیغام بھیجیں" else "Send an Enquiry",
                        style = MaterialTheme.typography.headlineMedium,
                        color = WarmIvory
                    )
                    Text(
                        text = if (lang == AppLanguage.UR) {
                            "آپ کا ڈرافٹ خودکار محفوظ رہتا ہے۔ جمع کرانے پر واٹس ایپ کھل جائے گا۔"
                        } else {
                            "Drafts auto-save locally. Submitting opens WhatsApp with your message ready."
                        },
                        style = MaterialTheme.typography.bodySmall,
                        color = QuietStone
                    )

                    val fieldColors = OutlinedTextFieldDefaults.colors(
                        focusedBorderColor = AntiqueGold,
                        unfocusedBorderColor = HairlineUmber,
                        focusedContainerColor = ObsidianEspresso,
                        unfocusedContainerColor = ObsidianEspresso,
                        focusedTextColor = WarmIvory,
                        unfocusedTextColor = WarmIvory,
                        cursorColor = AntiqueGold
                    )

                    OutlinedTextField(
                        value = draft.name,
                        onValueChange = { onDraftChange(draft.copy(name = it)) },
                        label = { Text(if (lang == AppLanguage.UR) "آپ کا نام" else "Your Name", color = QuietStone) },
                        singleLine = true,
                        colors = fieldColors,
                        shape = RoundedCornerShape(8.dp),
                        modifier = Modifier
                            .fillMaxWidth()
                            .testTag("enquiry_name_input")
                    )
                    OutlinedTextField(
                        value = draft.phone,
                        onValueChange = { onDraftChange(draft.copy(phone = it)) },
                        label = { Text(if (lang == AppLanguage.UR) "فون نمبر" else "Phone Number", color = QuietStone) },
                        singleLine = true,
                        colors = fieldColors,
                        shape = RoundedCornerShape(8.dp),
                        modifier = Modifier
                            .fillMaxWidth()
                            .testTag("enquiry_phone_input")
                    )
                    OutlinedTextField(
                        value = draft.message,
                        onValueChange = { onDraftChange(draft.copy(message = it)) },
                        label = { Text(if (lang == AppLanguage.UR) "پیغام" else "Message", color = QuietStone) },
                        minLines = 3,
                        colors = fieldColors,
                        shape = RoundedCornerShape(8.dp),
                        modifier = Modifier
                            .fillMaxWidth()
                            .testTag("enquiry_message_input")
                    )

                    Button(
                        onClick = {
                            GalleryActions.sendEnquiry(context, draft, lang)
                            onDraftSubmitted()
                        },
                        enabled = draft.name.isNotBlank() && draft.message.isNotBlank(),
                        shape = RoundedCornerShape(8.dp),
                        colors = ButtonDefaults.buttonColors(
                            containerColor = AntiqueGold,
                            contentColor = ObsidianEspresso,
                            disabledContainerColor = ElevatedBronze,
                            disabledContentColor = QuietStone
                        ),
                        modifier = Modifier
                            .fillMaxWidth()
                            .heightIn(min = 50.dp)
                            .testTag("enquiry_submit_button")
                    ) {
                        Icon(
                            imageVector = Icons.Filled.Chat,
                            contentDescription = null,
                            modifier = Modifier.size(18.dp)
                        )
                        Spacer(modifier = Modifier.width(8.dp))
                        Text(
                            text = if (lang == AppLanguage.UR) "واٹس ایپ پر بھیجیں" else "Send via WhatsApp",
                            style = MaterialTheme.typography.labelLarge
                        )
                    }
                }
            }
        }

        // Secondary links to Commission & About
        item {
            Column(verticalArrangement = Arrangement.spacedBy(12.dp)) {
                GoldOrnamentDivider()
                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.spacedBy(10.dp)
                ) {
                    OutlinedButton(
                        onClick = onOpenCommission,
                        shape = RoundedCornerShape(8.dp),
                        border = BorderStroke(0.85.dp, HairlineUmber),
                        colors = ButtonDefaults.outlinedButtonColors(contentColor = WarmIvory),
                        modifier = Modifier.weight(1f).heightIn(min = 48.dp)
                    ) {
                        Text(if (lang == AppLanguage.UR) "کمیشن درخواست" else "Commission")
                    }
                    OutlinedButton(
                        onClick = onOpenAbout,
                        shape = RoundedCornerShape(8.dp),
                        border = BorderStroke(0.85.dp, HairlineUmber),
                        colors = ButtonDefaults.outlinedButtonColors(contentColor = WarmIvory),
                        modifier = Modifier.weight(1f).heightIn(min = 48.dp)
                    ) {
                        Text(if (lang == AppLanguage.UR) "گیلری کا تعارف" else "About Us")
                    }
                }
            }
        }
    }
}

@Composable
private fun QuickContactTile(
    icon: ImageVector,
    label: String,
    onClick: () -> Unit,
    highlighted: Boolean = false,
    modifier: Modifier = Modifier
) {
    Surface(
        modifier = modifier
            .heightIn(min = 76.dp)
            .clickable(onClick = onClick),
        shape = RoundedCornerShape(10.dp),
        color = if (highlighted) GoldWash else DeepWalnut,
        border = BorderStroke(0.85.dp, if (highlighted) GoldBorderSubtle else HairlineUmber)
    ) {
        Column(
            modifier = Modifier.padding(vertical = 14.dp, horizontal = 8.dp),
            horizontalAlignment = Alignment.CenterHorizontally,
            verticalArrangement = Arrangement.spacedBy(6.dp)
        ) {
            Box(
                modifier = Modifier
                    .size(34.dp)
                    .clip(CircleShape)
                    .background(if (highlighted) AntiqueGold else ElevatedBronze),
                contentAlignment = Alignment.Center
            ) {
                Icon(
                    imageVector = icon,
                    contentDescription = label,
                    tint = if (highlighted) ObsidianEspresso else AntiqueGold,
                    modifier = Modifier.size(18.dp)
                )
            }
            Text(
                text = label,
                style = MaterialTheme.typography.labelLarge.copy(fontWeight = FontWeight.Medium),
                color = WarmIvory
            )
        }
    }
}

@Composable
private fun SocialPill(
    label: String,
    onClick: () -> Unit,
    modifier: Modifier = Modifier
) {
    Surface(
        modifier = modifier
            .heightIn(min = 48.dp)
            .clickable(onClick = onClick),
        shape = RoundedCornerShape(8.dp),
        color = DeepWalnut,
        border = BorderStroke(0.75.dp, HairlineUmber)
    ) {
        Row(
            modifier = Modifier.padding(horizontal = 8.dp, vertical = 10.dp),
            horizontalArrangement = Arrangement.Center,
            verticalAlignment = Alignment.CenterVertically
        ) {
            Icon(
                imageVector = Icons.Filled.Public,
                contentDescription = null,
                tint = AntiqueGold,
                modifier = Modifier.size(14.dp)
            )
            Spacer(modifier = Modifier.width(5.dp))
            Text(
                text = label,
                style = MaterialTheme.typography.labelMedium,
                color = MutedParchment
            )
        }
    }
}
