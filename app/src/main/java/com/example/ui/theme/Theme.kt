package com.example.ui.theme

import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Shapes
import androidx.compose.material3.darkColorScheme
import androidx.compose.runtime.Composable
import androidx.compose.ui.unit.dp

private val ZarinDarkColorScheme = darkColorScheme(
    primary = AntiqueGold,
    onPrimary = ObsidianEspresso,
    primaryContainer = BurnishedGold,
    onPrimaryContainer = WarmIvory,
    secondary = LuminousGold,
    onSecondary = ObsidianEspresso,
    secondaryContainer = ElevatedBronze,
    onSecondaryContainer = WarmIvory,
    tertiary = MutedParchment,
    onTertiary = ObsidianEspresso,
    background = ObsidianEspresso,
    onBackground = WarmIvory,
    surface = DeepWalnut,
    onSurface = WarmIvory,
    surfaceVariant = ElevatedBronze,
    onSurfaceVariant = MutedParchment,
    surfaceContainerLowest = ObsidianEspresso,
    surfaceContainerLow = DeepWalnut,
    surfaceContainer = ElevatedBronze,
    surfaceContainerHigh = HighSurfaceUmber,
    surfaceContainerHighest = HairlineUmber,
    outline = HairlineUmber,
    outlineVariant = SoftHairline,
    error = ErrorTerracotta,
    onError = ObsidianEspresso,
)

private val ZarinShapes = Shapes(
    extraSmall = RoundedCornerShape(2.dp),
    small = RoundedCornerShape(6.dp),
    medium = RoundedCornerShape(10.dp),
    large = RoundedCornerShape(16.dp),
    extraLarge = RoundedCornerShape(24.dp),
)

@Composable
fun ZarinGalleryTheme(
    isUrdu: Boolean = false,
    content: @Composable () -> Unit
) {
    MaterialTheme(
        colorScheme = ZarinDarkColorScheme,
        typography = buildGalleryTypography(isUrdu = isUrdu),
        shapes = ZarinShapes,
        content = content
    )
}
