package com.example.ui.theme

import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Shapes
import androidx.compose.material3.darkColorScheme
import androidx.compose.material3.lightColorScheme
import androidx.compose.runtime.Composable
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.unit.dp

private val CosmicDarkColorScheme = darkColorScheme(
    primary = SuryaGold,
    onPrimary = CosmicMidnight,
    primaryContainer = Color(0xFF33280B),
    onPrimaryContainer = SuryaGoldBright,
    secondary = BudhaTeal,
    onSecondary = CosmicMidnight,
    secondaryContainer = Color(0xFF0F3538),
    onSecondaryContainer = Color(0xFFA7F3D0),
    tertiary = SaffronAmber,
    onTertiary = CosmicMidnight,
    tertiaryContainer = Color(0xFF3B2308),
    onTertiaryContainer = Color(0xFFFDE68A),
    background = CosmicMidnight,
    onBackground = StarlightIvory,
    surface = CosmicSurface,
    onSurface = StarlightIvory,
    surfaceVariant = CosmicCard,
    onSurfaceVariant = ParchmentMuted,
    outline = CosmicBorder,
    outlineVariant = Color(0xFF1F294D)
)

private val SacredParchmentLightColorScheme = lightColorScheme(
    primary = TempleAmber,
    onPrimary = Color.White,
    primaryContainer = Color(0xFFFEF3C7),
    onPrimaryContainer = Color(0xFF451A03),
    secondary = Color(0xFF0F766E),
    onSecondary = Color.White,
    secondaryContainer = Color(0xFFCCFBF1),
    onSecondaryContainer = Color(0xFF134E4A),
    tertiary = TempleMaroon,
    onTertiary = Color.White,
    tertiaryContainer = Color(0xFFFEE2E2),
    onTertiaryContainer = Color(0xFF450A0A),
    background = ParchmentBackground,
    onBackground = ParchmentInk,
    surface = ParchmentCard,
    onSurface = ParchmentInk,
    surfaceVariant = ParchmentSurface,
    onSurfaceVariant = Color(0xFF57534E),
    outline = Color(0xFFD6CFC2),
    outlineVariant = Color(0xFFE7E0D3)
)

val AppShapes = Shapes(
    extraSmall = RoundedCornerShape(8.dp),
    small = RoundedCornerShape(12.dp),
    medium = RoundedCornerShape(16.dp),
    large = RoundedCornerShape(20.dp),
    extraLarge = RoundedCornerShape(24.dp)
)

@Composable
fun MyApplicationTheme(
    darkTheme: Boolean = true,
    content: @Composable () -> Unit
) {
    val colorScheme = if (darkTheme) CosmicDarkColorScheme else SacredParchmentLightColorScheme

    MaterialTheme(
        colorScheme = colorScheme,
        typography = Typography,
        shapes = AppShapes,
        content = content
    )
}
