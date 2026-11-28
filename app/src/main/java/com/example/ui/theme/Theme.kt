package com.example.ui.theme

import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Shapes
import androidx.compose.material3.darkColorScheme
import androidx.compose.material3.lightColorScheme
import androidx.compose.runtime.Composable
import androidx.compose.ui.unit.dp
import com.example.ui.designsystem.ProvideAvHoraDesignTokens

// =============================================================================
// AV-HORA DARK THEME — DEEP ESPRESSO, ANTIQUE GOLD & MUTED BRONZE
// =============================================================================
private val AvHoraDarkColorScheme = darkColorScheme(
    primary = AvGoldDark,
    onPrimary = AvEspressoAbyss,
    primaryContainer = AvGoldDarkContainer,
    onPrimaryContainer = AvGoldDarkBright,
    secondary = AvBronzeDark,
    onSecondary = AvEspressoAbyss,
    secondaryContainer = AvBronzeDarkContainer,
    onSecondaryContainer = AvInkIvoryPrimary,
    tertiary = AvPositiveDark,
    onTertiary = AvEspressoAbyss,
    tertiaryContainer = AvPositiveDarkContainer,
    onTertiaryContainer = AvInkIvoryPrimary,
    error = AvWarningDark,
    onError = AvEspressoAbyss,
    errorContainer = AvWarningDarkContainer,
    onErrorContainer = AvInkIvoryPrimary,
    background = AvEspressoAbyss,
    onBackground = AvInkIvoryPrimary,
    surface = AvEspressoSurface,
    onSurface = AvInkIvoryPrimary,
    surfaceVariant = AvEspressoElevated,
    onSurfaceVariant = AvInkIvorySecondary,
    outline = AvEspressoBorder,
    outlineVariant = AvEspressoBorderSubtle
)

// =============================================================================
// AV-HORA LIGHT THEME — WARM IVORY, ANTIQUE BRASS GOLD & MUTED BRONZE
// =============================================================================
private val AvHoraLightColorScheme = lightColorScheme(
    primary = AvGoldLight,
    onPrimary = AvIvoryPaper,
    primaryContainer = AvGoldLightContainer,
    onPrimaryContainer = AvInkEspressoPrimary,
    secondary = AvBronzeLight,
    onSecondary = AvIvoryPaper,
    secondaryContainer = AvBronzeLightContainer,
    onSecondaryContainer = AvInkEspressoPrimary,
    tertiary = AvPositiveLight,
    onTertiary = AvIvoryPaper,
    tertiaryContainer = AvPositiveLightContainer,
    onTertiaryContainer = AvInkEspressoPrimary,
    error = AvWarningLight,
    onError = AvIvoryPaper,
    errorContainer = AvWarningLightContainer,
    onErrorContainer = AvInkEspressoPrimary,
    background = AvIvoryCanvas,
    onBackground = AvInkEspressoPrimary,
    surface = AvIvoryPaper,
    onSurface = AvInkEspressoPrimary,
    surfaceVariant = AvIvoryLinen,
    onSurfaceVariant = AvInkEspressoSecondary,
    outline = AvIvoryBorder,
    outlineVariant = AvIvoryBorderSubtle
)

val AppShapes = Shapes(
    extraSmall = RoundedCornerShape(6.dp),
    small = RoundedCornerShape(10.dp),
    medium = RoundedCornerShape(14.dp),
    large = RoundedCornerShape(18.dp),
    extraLarge = RoundedCornerShape(22.dp)
)

@Composable
fun MyApplicationTheme(
    darkTheme: Boolean = true,
    content: @Composable () -> Unit
) {
    val colorScheme = if (darkTheme) AvHoraDarkColorScheme else AvHoraLightColorScheme

    ProvideAvHoraDesignTokens(darkTheme = darkTheme) {
        MaterialTheme(
            colorScheme = colorScheme,
            typography = Typography,
            shapes = AppShapes,
            content = content
        )
    }
}
