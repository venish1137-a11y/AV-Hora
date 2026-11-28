package com.example.ui.theme

import androidx.compose.ui.graphics.Color

// =============================================================================
// AV-HORA GLOBAL DESIGN SYSTEM — PALETTE PRIMITIVES
// Identity: Classical Indian Astronomical Research • Luxury Editorial • Modern Analytics
// =============================================================================

// 1. Warm Ivory Surfaces (Light Editorial Canvas & Manuscript Stock)
val AvIvoryCanvas = Color(0xFFF7F3EB)          // Primary warm archival ivory canvas
val AvIvoryPaper = Color(0xFFFFFDF9)           // Elevated editorial card & table surface
val AvIvoryLinen = Color(0xFFEFE9DC)           // Secondary recessed panel / sidebar surface
val AvIvoryStone = Color(0xFFE5DDD0)           // Subtle alternating table row / pressed surface
val AvIvoryBorder = Color(0xFFD6CBB8)          // Crisp architectural hairline border
val AvIvoryBorderSubtle = Color(0xFFE6DEC9)    // Low-emphasis divider rule

// 2. Deep Espresso Surfaces (Dark Observatory Study & Fine-Print Ink)
val AvEspressoAbyss = Color(0xFF14100D)        // Deep espresso primary dark background
val AvEspressoSurface = Color(0xFF1C1713)      // Primary elevated card / sidebar dark surface
val AvEspressoElevated = Color(0xFF251E19)     // Interactive / modal / table header dark surface
val AvEspressoHighlight = Color(0xFF302720)    // Hover / focused / active dark container
val AvEspressoBorder = Color(0xFF3E332A)       // Warm espresso hairline rule
val AvEspressoBorderSubtle = Color(0xFF2B231D) // Quiet internal separator

// 3. Typographic Ink Scales (WCAG AA/AAA Verified)
val AvInkEspressoPrimary = Color(0xFF1E1814)   // High-contrast ink on Warm Ivory
val AvInkEspressoSecondary = Color(0xFF544940) // Analytical body & metadata on Warm Ivory
val AvInkEspressoMuted = Color(0xFF6D6156)     // Captions & muted axis labels on Warm Ivory

val AvInkIvoryPrimary = Color(0xFFF4EFE6)      // High-contrast warm ivory ink on Deep Espresso
val AvInkIvorySecondary = Color(0xFFC9BEB0)    // Analytical body & metadata on Deep Espresso
val AvInkIvoryMuted = Color(0xFF9E9183)        // Captions & muted axis labels on Deep Espresso

// 4. Antique Gold Accents (Restrained Astronomical Brass & Illuminated Leaf)
val AvGoldDark = Color(0xFFD4AF5A)             // Antique gold for Dark Espresso surfaces
val AvGoldDarkBright = Color(0xFFE6C982)       // Highlighted gold text/border in Dark mode
val AvGoldDarkContainer = Color(0xFF332813)    // Tinted antique gold badge/pill background (Dark)

val AvGoldLight = Color(0xFF8A6518)            // Deep antique brass gold for Light Ivory surfaces (AA+)
val AvGoldLightBright = Color(0xFFA67C24)      // Secondary gold accent in Light mode
val AvGoldLightContainer = Color(0xFFF4E9CE)   // Soft parchment-gold pill fill (Light)

// 5. Muted Bronze Accents (Secondary Structural Metal & Classical Instrumentation)
val AvBronzeDark = Color(0xFFBA946C)           // Muted brushed bronze for Dark Espresso surfaces
val AvBronzeDarkContainer = Color(0xFF2D231A)  // Soft bronze container (Dark)

val AvBronzeLight = Color(0xFF6E5034)          // Deep burnished bronze for Light Ivory surfaces
val AvBronzeLightContainer = Color(0xFFECE2D6) // Soft bronze pill fill (Light)

// 6. Carefully Controlled Semantic & Warning Colours (Zero Neon Glare)
val AvWarningDark = Color(0xFFE07A68)          // Controlled cinnabar terracotta (Dark)
val AvWarningDarkContainer = Color(0xFF3B1E19)
val AvWarningLight = Color(0xFFA63D2F)         // Classical vermilion/cinnabar (Light)
val AvWarningLightContainer = Color(0xFFF9E5E2)

val AvCautionDark = Color(0xFFDFB05C)          // Controlled warm ochre (Dark)
val AvCautionDarkContainer = Color(0xFF362813)
val AvCautionLight = Color(0xFF8F5E14)         // Archival ochre (Light)
val AvCautionLightContainer = Color(0xFFF7EBD5)

val AvPositiveDark = Color(0xFF6BB892)         // Muted botanical sage (Dark)
val AvPositiveDarkContainer = Color(0xFF193026)
val AvPositiveLight = Color(0xFF246347)        // Deep archival sage (Light)
val AvPositiveLightContainer = Color(0xFFE1F0E8)

val AvInfoDark = Color(0xFF88AFCF)             // Quiet astronomical slate blue (Dark)
val AvInfoDarkContainer = Color(0xFF1A2936)
val AvInfoLight = Color(0xFF2F536E)            // Deep research slate blue (Light)
val AvInfoLightContainer = Color(0xFFE3EDF5)

// =============================================================================
// LEGACY COMPATIBILITY ALIASES (Mapped cleanly to AV-HORA Palette)
// Preserves source compatibility across all 80 existing files without breaking imports.
// =============================================================================
val CosmicMidnight = AvEspressoAbyss
val CosmicSurface = AvEspressoSurface
val CosmicCard = AvEspressoElevated
val CosmicCardElevated = AvEspressoHighlight
val CosmicBorder = AvEspressoBorder

val SuryaGold = AvGoldDark
val SuryaGoldBright = AvGoldDarkBright
val SuryaGoldDim = AvGoldLight
val SaffronAmber = AvBronzeDark
val SindoorCoral = AvWarningDark

val BudhaTeal = AvPositiveDark
val ShukraRose = AvWarningDark
val ShaniIndigo = AvInfoDark
val GuruViolet = AvBronzeDark

val StarlightIvory = AvInkIvoryPrimary
val ParchmentMuted = AvInkIvorySecondary
val ParchmentSubtle = AvInkIvoryMuted

val ParchmentBackground = AvIvoryCanvas
val ParchmentSurface = AvIvoryLinen
val ParchmentCard = AvIvoryPaper
val ParchmentInk = AvInkEspressoPrimary
val TempleAmber = AvGoldLight
val TempleMaroon = AvWarningLight

val MidnightBackground = AvEspressoAbyss
val MidnightSurface = AvEspressoSurface
val MidnightCard = AvEspressoElevated
val MidnightCardElevated = AvEspressoHighlight
val MidnightBorder = AvEspressoBorder
val MidnightBorderSubtle = AvEspressoBorderSubtle
val SoftGold = AvGoldDark
val SoftGoldBright = AvGoldDarkBright
val SoftGoldMuted = AvGoldLight
val SoftGoldContainerDark = AvGoldDarkContainer
val TextPrimaryDark = AvInkIvoryPrimary
val TextSecondaryDark = AvInkIvorySecondary
val TextMutedDark = AvInkIvoryMuted
val AlabasterBackground = AvIvoryCanvas
val AlabasterSurface = AvIvoryLinen
val AlabasterCard = AvIvoryPaper
val AlabasterBorder = AvIvoryBorder
val DeepSlateInk = AvInkEspressoPrimary
val SlateSecondaryInk = AvInkEspressoSecondary
val WarmGoldLight = AvGoldLight
val WarmGoldContainerLight = AvGoldLightContainer
