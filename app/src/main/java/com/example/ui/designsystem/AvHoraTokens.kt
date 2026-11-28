package com.example.ui.designsystem

import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.runtime.Composable
import androidx.compose.runtime.CompositionLocalProvider
import androidx.compose.runtime.Immutable
import androidx.compose.runtime.ReadOnlyComposable
import androidx.compose.runtime.staticCompositionLocalOf
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.Shape
import androidx.compose.ui.text.TextStyle
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.Dp
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.ui.theme.AvBronzeDark
import com.example.ui.theme.AvBronzeDarkContainer
import com.example.ui.theme.AvBronzeLight
import com.example.ui.theme.AvBronzeLightContainer
import com.example.ui.theme.AvCautionDark
import com.example.ui.theme.AvCautionDarkContainer
import com.example.ui.theme.AvCautionLight
import com.example.ui.theme.AvCautionLightContainer
import com.example.ui.theme.AvEspressoAbyss
import com.example.ui.theme.AvEspressoBorder
import com.example.ui.theme.AvEspressoBorderSubtle
import com.example.ui.theme.AvEspressoElevated
import com.example.ui.theme.AvEspressoHighlight
import com.example.ui.theme.AvEspressoSurface
import com.example.ui.theme.AvGoldDark
import com.example.ui.theme.AvGoldDarkBright
import com.example.ui.theme.AvGoldDarkContainer
import com.example.ui.theme.AvGoldLight
import com.example.ui.theme.AvGoldLightBright
import com.example.ui.theme.AvGoldLightContainer
import com.example.ui.theme.AvInfoDark
import com.example.ui.theme.AvInfoDarkContainer
import com.example.ui.theme.AvInfoLight
import com.example.ui.theme.AvInfoLightContainer
import com.example.ui.theme.AvInkEspressoMuted
import com.example.ui.theme.AvInkEspressoPrimary
import com.example.ui.theme.AvInkEspressoSecondary
import com.example.ui.theme.AvInkIvoryMuted
import com.example.ui.theme.AvInkIvoryPrimary
import com.example.ui.theme.AvInkIvorySecondary
import com.example.ui.theme.AvIvoryBorder
import com.example.ui.theme.AvIvoryBorderSubtle
import com.example.ui.theme.AvIvoryCanvas
import com.example.ui.theme.AvIvoryLinen
import com.example.ui.theme.AvIvoryPaper
import com.example.ui.theme.AvIvoryStone
import com.example.ui.theme.AvPositiveDark
import com.example.ui.theme.AvPositiveDarkContainer
import com.example.ui.theme.AvPositiveLight
import com.example.ui.theme.AvPositiveLightContainer
import com.example.ui.theme.AvWarningDark
import com.example.ui.theme.AvWarningDarkContainer
import com.example.ui.theme.AvWarningLight
import com.example.ui.theme.AvWarningLightContainer
import com.example.ui.theme.CinzelFontFamily
import com.example.ui.theme.EditorialSerifFontFamily
import com.example.ui.theme.InterFontFamily
import com.example.ui.theme.JetBrainsMonoFontFamily
import com.example.ui.theme.NotoDevanagariFontFamily
import com.example.ui.theme.NotoSansDevanagariFontFamily
import com.example.ui.theme.PlusJakartaFontFamily

// =============================================================================
// 1. COLOUR TOKENS
// =============================================================================
@Immutable
data class AvHoraColorTokens(
    val isDark: Boolean,
    val canvas: Color,
    val surface: Color,
    val surfaceSubtle: Color,
    val surfaceElevated: Color,
    val surfaceInteractive: Color,
    val inkPrimary: Color,
    val inkSecondary: Color,
    val inkMuted: Color,
    val gold: Color,
    val goldEmphasis: Color,
    val goldContainer: Color,
    val onGold: Color,
    val bronze: Color,
    val bronzeContainer: Color,
    val onBronze: Color,
    val border: Color,
    val borderSubtle: Color,
    val borderAccent: Color,
    val warning: Color,
    val warningContainer: Color,
    val caution: Color,
    val cautionContainer: Color,
    val positive: Color,
    val positiveContainer: Color,
    val info: Color,
    val infoContainer: Color,
    val scrim: Color,
    val focusRing: Color
)

// =============================================================================
// 2. TYPOGRAPHY TOKENS (Editorial Serif + Modern Sans + Tabular Mono + Devanagari)
// =============================================================================
@Immutable
data class AvHoraTypographyTokens(
    val editorialDisplay: TextStyle,
    val editorialHeading: TextStyle,
    val editorialSubheading: TextStyle,
    val inscriptionOverline: TextStyle,
    val sectionTitle: TextStyle,
    val cardTitle: TextStyle,
    val body: TextStyle,
    val bodyCompact: TextStyle,
    val caption: TextStyle,
    val tableHeader: TextStyle,
    val tableCell: TextStyle,
    val numericMetric: TextStyle,
    val numericTabular: TextStyle,
    val devanagariVerse: TextStyle,
    val devanagariLabel: TextStyle
)

// =============================================================================
// 3. SPACING TOKENS (Strict 4dp / 8dp Architectural Grid)
// =============================================================================
@Immutable
data class AvHoraSpacingTokens(
    val xxs: Dp = 4.dp,
    val xs: Dp = 8.dp,
    val sm: Dp = 12.dp,
    val md: Dp = 16.dp,
    val lg: Dp = 20.dp,
    val xl: Dp = 24.dp,
    val xxl: Dp = 32.dp,
    val sectionGap: Dp = 24.dp,
    val screenPaddingMobile: Dp = 16.dp,
    val screenPaddingTablet: Dp = 24.dp,
    val screenPaddingDesktop: Dp = 32.dp
)

// =============================================================================
// 4. BORDER TOKENS
// =============================================================================
@Immutable
data class AvHoraBorderTokens(
    val hairline: Dp = 0.75.dp,
    val standard: Dp = 1.dp,
    val emphasis: Dp = 1.5.dp,
    val focusWidth: Dp = 2.dp
)

// =============================================================================
// 5. SHADOW / ELEVATION TOKENS (Restrained Editorial Depth)
// =============================================================================
@Immutable
data class AvHoraShadowTokens(
    val none: Dp = 0.dp,
    val cardElevation: Dp,
    val elevatedCard: Dp,
    val tooltipElevation: Dp,
    val modalElevation: Dp,
    val navigationElevation: Dp
)

// =============================================================================
// 6. RADIUS TOKENS
// =============================================================================
@Immutable
data class AvHoraRadiusTokens(
    val xs: Dp = 6.dp,
    val sm: Dp = 10.dp,
    val md: Dp = 14.dp,
    val lg: Dp = 18.dp,
    val xl: Dp = 22.dp,
    val pill: Dp = 999.dp,
    val cardShape: Shape = RoundedCornerShape(14.dp),
    val buttonShape: Shape = RoundedCornerShape(10.dp),
    val modalShape: Shape = RoundedCornerShape(18.dp),
    val tooltipShape: Shape = RoundedCornerShape(10.dp),
    val panelShape: Shape = RoundedCornerShape(14.dp),
    val tableShape: Shape = RoundedCornerShape(14.dp),
    val pillShape: Shape = RoundedCornerShape(999.dp)
)

// =============================================================================
// 7. ICON TOKENS
// =============================================================================
@Immutable
data class AvHoraIconTokens(
    val xs: Dp = 14.dp,
    val sm: Dp = 18.dp,
    val md: Dp = 20.dp,
    val lg: Dp = 24.dp,
    val badgeContainer: Dp = 40.dp,
    val touchTargetMin: Dp = 48.dp
)

// =============================================================================
// 8. BUTTON TOKENS
// =============================================================================
@Immutable
data class AvHoraButtonTokens(
    val minHeight: Dp = 48.dp,
    val compactMinHeight: Dp = 48.dp,
    val horizontalPadding: Dp = 18.dp,
    val verticalPadding: Dp = 12.dp,
    val iconGap: Dp = 8.dp,
    val shape: Shape = RoundedCornerShape(10.dp)
)

// =============================================================================
// 9. TABLE TOKENS
// =============================================================================
@Immutable
data class AvHoraTableTokens(
    val headerBackground: Color,
    val headerText: Color,
    val rowEvenBackground: Color,
    val rowOddBackground: Color,
    val rowSelectedBackground: Color,
    val dividerColor: Color,
    val headerMinHeight: Dp = 44.dp,
    val rowMinHeight: Dp = 48.dp,
    val cellHorizontalPadding: Dp = 12.dp,
    val cellVerticalPadding: Dp = 10.dp
)

// =============================================================================
// 10. CARD TOKENS
// =============================================================================
@Immutable
data class AvHoraCardTokens(
    val background: Color,
    val subtleBackground: Color,
    val borderColor: Color,
    val accentBorderColor: Color,
    val contentPadding: PaddingValues = PaddingValues(18.dp),
    val compactPadding: PaddingValues = PaddingValues(14.dp),
    val shape: Shape = RoundedCornerShape(14.dp),
    val elevation: Dp
)

// =============================================================================
// 11. NAVIGATION TOKENS
// =============================================================================
@Immutable
data class AvHoraNavigationTokens(
    val containerBackground: Color,
    val railBackground: Color,
    val activeIndicatorBackground: Color,
    val activeContent: Color,
    val inactiveContent: Color,
    val dividerColor: Color,
    val sidebarExpandedWidth: Dp = 252.dp,
    val sidebarCollapsedWidth: Dp = 82.dp,
    val mobileBarMinHeight: Dp = 68.dp,
    val itemMinTouchTarget: Dp = 48.dp
)

// =============================================================================
// 12. CHART TOKENS (Astronomical Diagrams, Kundali Grids, SAV & Strength Graphs)
// =============================================================================
@Immutable
data class AvHoraChartTokens(
    val canvasBackground: Color,
    val gridLinePrimary: Color,
    val gridLineSecondary: Color,
    val axisLabel: Color,
    val seriesGold: Color,
    val seriesBronze: Color,
    val seriesSage: Color,
    val seriesSlate: Color,
    val seriesTerracotta: Color,
    val highlightFill: Color,
    val strokePrimary: Dp = 1.25.dp,
    val strokeHairline: Dp = 0.75.dp
)

// =============================================================================
// 13. TOOLTIP TOKENS
// =============================================================================
@Immutable
data class AvHoraTooltipTokens(
    val background: Color,
    val borderColor: Color,
    val titleColor: Color,
    val bodyColor: Color,
    val maxWidth: Dp = 300.dp,
    val padding: PaddingValues = PaddingValues(horizontal = 14.dp, vertical = 10.dp),
    val shape: Shape = RoundedCornerShape(10.dp)
)

// =============================================================================
// 14. MODAL TOKENS
// =============================================================================
@Immutable
data class AvHoraModalTokens(
    val background: Color,
    val borderColor: Color,
    val scrimColor: Color,
    val maxWidth: Dp = 540.dp,
    val contentPadding: PaddingValues = PaddingValues(24.dp),
    val shape: Shape = RoundedCornerShape(18.dp)
)

// =============================================================================
// 15. EXPANDABLE PANEL TOKENS
// =============================================================================
@Immutable
data class AvHoraPanelTokens(
    val background: Color,
    val expandedBackground: Color,
    val borderColor: Color,
    val expandedBorderColor: Color,
    val headerMinHeight: Dp = 56.dp,
    val headerPadding: PaddingValues = PaddingValues(horizontal = 16.dp, vertical = 12.dp),
    val bodyPadding: PaddingValues = PaddingValues(start = 16.dp, end = 16.dp, bottom = 16.dp),
    val shape: Shape = RoundedCornerShape(14.dp)
)

// =============================================================================
// AGGREGATE DESIGN SYSTEM OBJECT
// =============================================================================
@Immutable
data class AvHoraDesignSystem(
    val colors: AvHoraColorTokens,
    val typography: AvHoraTypographyTokens,
    val spacing: AvHoraSpacingTokens,
    val borders: AvHoraBorderTokens,
    val shadows: AvHoraShadowTokens,
    val radius: AvHoraRadiusTokens,
    val icons: AvHoraIconTokens,
    val buttons: AvHoraButtonTokens,
    val tables: AvHoraTableTokens,
    val cards: AvHoraCardTokens,
    val navigation: AvHoraNavigationTokens,
    val charts: AvHoraChartTokens,
    val tooltips: AvHoraTooltipTokens,
    val modals: AvHoraModalTokens,
    val panels: AvHoraPanelTokens
)

private fun buildTypographyTokens(): AvHoraTypographyTokens = AvHoraTypographyTokens(
    editorialDisplay = TextStyle(
        fontFamily = EditorialSerifFontFamily,
        fontWeight = FontWeight.SemiBold,
        fontSize = 30.sp,
        lineHeight = 36.sp,
        letterSpacing = (-0.3).sp
    ),
    editorialHeading = TextStyle(
        fontFamily = EditorialSerifFontFamily,
        fontWeight = FontWeight.Bold,
        fontSize = 22.sp,
        lineHeight = 28.sp,
        letterSpacing = (-0.15).sp
    ),
    editorialSubheading = TextStyle(
        fontFamily = EditorialSerifFontFamily,
        fontWeight = FontWeight.SemiBold,
        fontSize = 18.sp,
        lineHeight = 24.sp
    ),
    inscriptionOverline = TextStyle(
        fontFamily = CinzelFontFamily,
        fontWeight = FontWeight.SemiBold,
        fontSize = 10.5.sp,
        lineHeight = 14.sp,
        letterSpacing = 1.1.sp
    ),
    sectionTitle = TextStyle(
        fontFamily = PlusJakartaFontFamily,
        fontWeight = FontWeight.SemiBold,
        fontSize = 15.sp,
        lineHeight = 21.sp,
        letterSpacing = 0.1.sp
    ),
    cardTitle = TextStyle(
        fontFamily = PlusJakartaFontFamily,
        fontWeight = FontWeight.SemiBold,
        fontSize = 14.5.sp,
        lineHeight = 20.sp
    ),
    body = TextStyle(
        fontFamily = InterFontFamily,
        fontWeight = FontWeight.Normal,
        fontSize = 14.sp,
        lineHeight = 21.5.sp
    ),
    bodyCompact = TextStyle(
        fontFamily = InterFontFamily,
        fontWeight = FontWeight.Normal,
        fontSize = 13.sp,
        lineHeight = 19.sp
    ),
    caption = TextStyle(
        fontFamily = PlusJakartaFontFamily,
        fontWeight = FontWeight.Medium,
        fontSize = 11.5.sp,
        lineHeight = 16.sp,
        letterSpacing = 0.2.sp
    ),
    tableHeader = TextStyle(
        fontFamily = PlusJakartaFontFamily,
        fontWeight = FontWeight.SemiBold,
        fontSize = 11.5.sp,
        lineHeight = 16.sp,
        letterSpacing = 0.45.sp
    ),
    tableCell = TextStyle(
        fontFamily = InterFontFamily,
        fontWeight = FontWeight.Normal,
        fontSize = 13.sp,
        lineHeight = 18.sp
    ),
    numericMetric = TextStyle(
        fontFamily = JetBrainsMonoFontFamily,
        fontWeight = FontWeight.SemiBold,
        fontSize = 20.sp,
        lineHeight = 25.sp,
        fontFeatureSettings = "tnum"
    ),
    numericTabular = TextStyle(
        fontFamily = JetBrainsMonoFontFamily,
        fontWeight = FontWeight.Medium,
        fontSize = 12.5.sp,
        lineHeight = 17.sp,
        fontFeatureSettings = "tnum"
    ),
    devanagariVerse = TextStyle(
        fontFamily = NotoDevanagariFontFamily,
        fontWeight = FontWeight.Medium,
        fontSize = 15.sp,
        lineHeight = 24.sp
    ),
    devanagariLabel = TextStyle(
        fontFamily = NotoSansDevanagariFontFamily,
        fontWeight = FontWeight.Medium,
        fontSize = 12.5.sp,
        lineHeight = 18.sp
    )
)

fun avHoraLightDesignSystem(): AvHoraDesignSystem {
    val colors = AvHoraColorTokens(
        isDark = false,
        canvas = AvIvoryCanvas,
        surface = AvIvoryPaper,
        surfaceSubtle = AvIvoryLinen,
        surfaceElevated = AvIvoryPaper,
        surfaceInteractive = AvIvoryStone,
        inkPrimary = AvInkEspressoPrimary,
        inkSecondary = AvInkEspressoSecondary,
        inkMuted = AvInkEspressoMuted,
        gold = AvGoldLight,
        goldEmphasis = AvGoldLightBright,
        goldContainer = AvGoldLightContainer,
        onGold = AvIvoryPaper,
        bronze = AvBronzeLight,
        bronzeContainer = AvBronzeLightContainer,
        onBronze = AvIvoryPaper,
        border = AvIvoryBorder,
        borderSubtle = AvIvoryBorderSubtle,
        borderAccent = AvGoldLight.copy(alpha = 0.40f),
        warning = AvWarningLight,
        warningContainer = AvWarningLightContainer,
        caution = AvCautionLight,
        cautionContainer = AvCautionLightContainer,
        positive = AvPositiveLight,
        positiveContainer = AvPositiveLightContainer,
        info = AvInfoLight,
        infoContainer = AvInfoLightContainer,
        scrim = Color(0x661E1814),
        focusRing = AvGoldLight
    )
    return AvHoraDesignSystem(
        colors = colors,
        typography = buildTypographyTokens(),
        spacing = AvHoraSpacingTokens(),
        borders = AvHoraBorderTokens(),
        shadows = AvHoraShadowTokens(
            cardElevation = 1.dp,
            elevatedCard = 3.dp,
            tooltipElevation = 4.dp,
            modalElevation = 8.dp,
            navigationElevation = 2.dp
        ),
        radius = AvHoraRadiusTokens(),
        icons = AvHoraIconTokens(),
        buttons = AvHoraButtonTokens(),
        tables = AvHoraTableTokens(
            headerBackground = AvIvoryLinen,
            headerText = AvInkEspressoSecondary,
            rowEvenBackground = AvIvoryPaper,
            rowOddBackground = AvIvoryCanvas.copy(alpha = 0.68f),
            rowSelectedBackground = AvGoldLightContainer.copy(alpha = 0.65f),
            dividerColor = AvIvoryBorderSubtle
        ),
        cards = AvHoraCardTokens(
            background = AvIvoryPaper,
            subtleBackground = AvIvoryLinen,
            borderColor = AvIvoryBorder,
            accentBorderColor = AvGoldLight.copy(alpha = 0.42f),
            elevation = 1.dp
        ),
        navigation = AvHoraNavigationTokens(
            containerBackground = AvIvoryPaper,
            railBackground = AvIvoryLinen,
            activeIndicatorBackground = AvGoldLightContainer,
            activeContent = AvGoldLight,
            inactiveContent = AvInkEspressoSecondary,
            dividerColor = AvIvoryBorder
        ),
        charts = AvHoraChartTokens(
            canvasBackground = AvIvoryPaper,
            gridLinePrimary = AvGoldLight.copy(alpha = 0.55f),
            gridLineSecondary = AvIvoryBorder,
            axisLabel = AvInkEspressoSecondary,
            seriesGold = AvGoldLight,
            seriesBronze = AvBronzeLight,
            seriesSage = AvPositiveLight,
            seriesSlate = AvInfoLight,
            seriesTerracotta = AvWarningLight,
            highlightFill = AvGoldLightContainer.copy(alpha = 0.55f)
        ),
        tooltips = AvHoraTooltipTokens(
            background = AvEspressoSurface,
            borderColor = AvGoldDark.copy(alpha = 0.45f),
            titleColor = AvGoldDarkBright,
            bodyColor = AvInkIvoryPrimary
        ),
        modals = AvHoraModalTokens(
            background = AvIvoryPaper,
            borderColor = AvIvoryBorder,
            scrimColor = colors.scrim
        ),
        panels = AvHoraPanelTokens(
            background = AvIvoryPaper,
            expandedBackground = AvIvoryCanvas,
            borderColor = AvIvoryBorder,
            expandedBorderColor = AvGoldLight.copy(alpha = 0.45f)
        )
    )
}

fun avHoraDarkDesignSystem(): AvHoraDesignSystem {
    val colors = AvHoraColorTokens(
        isDark = true,
        canvas = AvEspressoAbyss,
        surface = AvEspressoSurface,
        surfaceSubtle = AvEspressoElevated,
        surfaceElevated = AvEspressoElevated,
        surfaceInteractive = AvEspressoHighlight,
        inkPrimary = AvInkIvoryPrimary,
        inkSecondary = AvInkIvorySecondary,
        inkMuted = AvInkIvoryMuted,
        gold = AvGoldDark,
        goldEmphasis = AvGoldDarkBright,
        goldContainer = AvGoldDarkContainer,
        onGold = AvEspressoAbyss,
        bronze = AvBronzeDark,
        bronzeContainer = AvBronzeDarkContainer,
        onBronze = AvEspressoAbyss,
        border = AvEspressoBorder,
        borderSubtle = AvEspressoBorderSubtle,
        borderAccent = AvGoldDark.copy(alpha = 0.42f),
        warning = AvWarningDark,
        warningContainer = AvWarningDarkContainer,
        caution = AvCautionDark,
        cautionContainer = AvCautionDarkContainer,
        positive = AvPositiveDark,
        positiveContainer = AvPositiveDarkContainer,
        info = AvInfoDark,
        infoContainer = AvInfoDarkContainer,
        scrim = Color(0x99080604),
        focusRing = AvGoldDarkBright
    )
    return AvHoraDesignSystem(
        colors = colors,
        typography = buildTypographyTokens(),
        spacing = AvHoraSpacingTokens(),
        borders = AvHoraBorderTokens(),
        shadows = AvHoraShadowTokens(
            cardElevation = 0.dp,
            elevatedCard = 2.dp,
            tooltipElevation = 6.dp,
            modalElevation = 10.dp,
            navigationElevation = 0.dp
        ),
        radius = AvHoraRadiusTokens(),
        icons = AvHoraIconTokens(),
        buttons = AvHoraButtonTokens(),
        tables = AvHoraTableTokens(
            headerBackground = AvEspressoElevated,
            headerText = AvInkIvorySecondary,
            rowEvenBackground = AvEspressoSurface,
            rowOddBackground = AvEspressoAbyss.copy(alpha = 0.55f),
            rowSelectedBackground = AvGoldDarkContainer.copy(alpha = 0.72f),
            dividerColor = AvEspressoBorderSubtle
        ),
        cards = AvHoraCardTokens(
            background = AvEspressoSurface,
            subtleBackground = AvEspressoElevated,
            borderColor = AvEspressoBorder,
            accentBorderColor = AvGoldDark.copy(alpha = 0.44f),
            elevation = 0.dp
        ),
        navigation = AvHoraNavigationTokens(
            containerBackground = AvEspressoSurface,
            railBackground = AvEspressoAbyss,
            activeIndicatorBackground = AvGoldDarkContainer,
            activeContent = AvGoldDarkBright,
            inactiveContent = AvInkIvorySecondary,
            dividerColor = AvEspressoBorder
        ),
        charts = AvHoraChartTokens(
            canvasBackground = AvEspressoSurface,
            gridLinePrimary = AvGoldDark.copy(alpha = 0.50f),
            gridLineSecondary = AvEspressoBorder,
            axisLabel = AvInkIvorySecondary,
            seriesGold = AvGoldDark,
            seriesBronze = AvBronzeDark,
            seriesSage = AvPositiveDark,
            seriesSlate = AvInfoDark,
            seriesTerracotta = AvWarningDark,
            highlightFill = AvGoldDarkContainer.copy(alpha = 0.65f)
        ),
        tooltips = AvHoraTooltipTokens(
            background = AvEspressoHighlight,
            borderColor = AvGoldDark.copy(alpha = 0.52f),
            titleColor = AvGoldDarkBright,
            bodyColor = AvInkIvoryPrimary
        ),
        modals = AvHoraModalTokens(
            background = AvEspressoSurface,
            borderColor = AvEspressoBorder,
            scrimColor = colors.scrim
        ),
        panels = AvHoraPanelTokens(
            background = AvEspressoSurface,
            expandedBackground = AvEspressoElevated,
            borderColor = AvEspressoBorder,
            expandedBorderColor = AvGoldDark.copy(alpha = 0.48f)
        )
    )
}

val LocalAvHoraDesignSystem = staticCompositionLocalOf { avHoraDarkDesignSystem() }

object AvHoraTheme {
    val tokens: AvHoraDesignSystem
        @Composable
        @ReadOnlyComposable
        get() = LocalAvHoraDesignSystem.current

    val colors: AvHoraColorTokens
        @Composable
        @ReadOnlyComposable
        get() = LocalAvHoraDesignSystem.current.colors

    val typography: AvHoraTypographyTokens
        @Composable
        @ReadOnlyComposable
        get() = LocalAvHoraDesignSystem.current.typography

    val spacing: AvHoraSpacingTokens
        @Composable
        @ReadOnlyComposable
        get() = LocalAvHoraDesignSystem.current.spacing

    val borders: AvHoraBorderTokens
        @Composable
        @ReadOnlyComposable
        get() = LocalAvHoraDesignSystem.current.borders

    val shadows: AvHoraShadowTokens
        @Composable
        @ReadOnlyComposable
        get() = LocalAvHoraDesignSystem.current.shadows

    val radius: AvHoraRadiusTokens
        @Composable
        @ReadOnlyComposable
        get() = LocalAvHoraDesignSystem.current.radius

    val icons: AvHoraIconTokens
        @Composable
        @ReadOnlyComposable
        get() = LocalAvHoraDesignSystem.current.icons

    val buttons: AvHoraButtonTokens
        @Composable
        @ReadOnlyComposable
        get() = LocalAvHoraDesignSystem.current.buttons

    val tables: AvHoraTableTokens
        @Composable
        @ReadOnlyComposable
        get() = LocalAvHoraDesignSystem.current.tables

    val cards: AvHoraCardTokens
        @Composable
        @ReadOnlyComposable
        get() = LocalAvHoraDesignSystem.current.cards

    val navigation: AvHoraNavigationTokens
        @Composable
        @ReadOnlyComposable
        get() = LocalAvHoraDesignSystem.current.navigation

    val charts: AvHoraChartTokens
        @Composable
        @ReadOnlyComposable
        get() = LocalAvHoraDesignSystem.current.charts

    val tooltips: AvHoraTooltipTokens
        @Composable
        @ReadOnlyComposable
        get() = LocalAvHoraDesignSystem.current.tooltips

    val modals: AvHoraModalTokens
        @Composable
        @ReadOnlyComposable
        get() = LocalAvHoraDesignSystem.current.modals

    val panels: AvHoraPanelTokens
        @Composable
        @ReadOnlyComposable
        get() = LocalAvHoraDesignSystem.current.panels
}

@Composable
fun ProvideAvHoraDesignTokens(
    darkTheme: Boolean,
    content: @Composable () -> Unit
) {
    val system = if (darkTheme) avHoraDarkDesignSystem() else avHoraLightDesignSystem()
    CompositionLocalProvider(LocalAvHoraDesignSystem provides system) {
        content()
    }
}
