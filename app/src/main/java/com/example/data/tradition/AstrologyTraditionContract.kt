package com.example.data.tradition

import com.example.data.model.ParsedHoroscope

/**
 * Fidelity status for any calculation inside a tradition adapter.
 * Strictly separates verified data from local approximations, missing payloads, and unsupported algorithms.
 */
enum class TraditionCalculationStatus(
    val label: String,
    val shortLabel: String
) {
    VERIFIED("Verified Calculation", "Verified"),
    LOCAL_APPROXIMATION("Local Approximation", "Approx"),
    MISSING_DATA("Missing in Source Payload", "Missing"),
    UNSUPPORTED("Unsupported in Engine", "Unsupported")
}

enum class TraditionTier(val label: String) {
    CORE_MODULE("Core Tradition Module"),
    EXTENSION_ADAPTER("Independent Adapter")
}

// =============================================================================
// 10 REQUIRED PER-TRADITION SPECIFICATION PILLARS
// =============================================================================

data class TraditionCalculationConfig(
    val coordinateFrame: String,
    val referencePlane: String,
    val nodeType: String,
    val dayBoundaryRule: String,
    val defaultOrbPhilosophy: String,
    val primaryEngineSource: String
)

data class TraditionZodiacSettings(
    val zodiacType: String, // "Sidereal" or "Tropical"
    val ayanamsaName: String, // e.g., "True Chitrapaksha (Lahiri)", "Fagan-Bradley", "None (0° Aries = Vernal Equinox)"
    val offsetFromLahiriDeg: Double?, // Null when Tropical (dynamic precession ~24°)
    val signNomenclature: String // e.g., "Sanskrit Rasi (Mesha–Meena)" vs "Western Zodiac (Aries–Pisces)"
)

data class TraditionHouseSystemSpec(
    val systemName: String,
    val cuspMethod: String,
    val status: TraditionCalculationStatus,
    val notes: String
)

data class TraditionPlanetDefinition(
    val id: String,
    val traditionName: String,
    val symbol: String,
    val roleInTradition: String,
    val isPrimaryInTradition: Boolean
)

data class TraditionAspectRuleSpec(
    val paradigmName: String,
    val supportedAspects: List<String>,
    val orbPolicy: String,
    val signBasedOrDegreeBased: String
)

data class TraditionChartStructureSpec(
    val code: String,
    val title: String,
    val purpose: String,
    val status: TraditionCalculationStatus
)

data class TraditionTimingTechniqueSpec(
    val id: String,
    val name: String,
    val category: String, // e.g., "Nakshatra Dasha", "Rasi Dasha", "Symbolic Progression", "Hellenistic Time-Lord", "Solar Return"
    val description: String,
    val status: TraditionCalculationStatus
)

data class TraditionInterpretativeRuleSpec(
    val primaryFramework: String,
    val dignityModel: String,
    val houseSignificationMethod: String,
    val synthesisGuardrail: String
)

data class TraditionValidationRequirement(
    val requirement: String,
    val currentStatus: TraditionCalculationStatus,
    val detail: String
)

/**
 * Complete 10-pillar independent specification of an astrology tradition.
 */
data class AstrologyTraditionSpec(
    val id: String,
    val displayName: String,
    val nativeOrClassicalTitle: String,
    val tier: TraditionTier,
    val summary: String,
    val calculationConfiguration: TraditionCalculationConfig,
    val zodiacSettings: TraditionZodiacSettings,
    val houseSystem: TraditionHouseSystemSpec,
    val planetaryDefinitions: List<TraditionPlanetDefinition>,
    val aspectRules: TraditionAspectRuleSpec,
    val chartStructures: List<TraditionChartStructureSpec>,
    val timingTechniques: List<TraditionTimingTechniqueSpec>,
    val interpretativeRules: TraditionInterpretativeRuleSpec,
    val sourceReferences: List<String>,
    val validationRequirements: List<TraditionValidationRequirement>
)

// =============================================================================
// ISOLATED PER-TRADITION EVALUATED CHART SNAPSHOT
// =============================================================================

data class TraditionPlanetPlacement(
    val planetId: String,
    val traditionPlanetName: String,
    val symbol: String,
    val longitude360: Double?, // Null if unavailable — NEVER 0.0
    val signIndex1To12: Int?, // 1=Aries/Mesha .. 12=Pisces/Meena; Null if unavailable
    val signName: String, // In THIS tradition's nomenclature (e.g. "Mesha" vs "Aries")
    val formattedDegreeInSign: String, // "Unavailable" if missing
    val houseNumber: Int?, // Strictly THIS tradition's house system; Null if unsupported
    val houseSystemLabel: String,
    val motionOrDignityNote: String,
    val status: TraditionCalculationStatus
)

data class TraditionHouseCusp(
    val houseNumber: Int,
    val signName: String?,
    val cuspDegreeFormatted: String?,
    val lordOrSignificator: String?,
    val status: TraditionCalculationStatus
)

data class TraditionEvaluatedAspect(
    val fromPlanet: String,
    val toPlanet: String,
    val aspectName: String,
    val exactAngleDeg: Double?,
    val strengthOrOrbLabel: String,
    val paradigm: String
)

data class TraditionEvaluatedTiming(
    val techniqueId: String,
    val techniqueName: String,
    val category: String,
    val activePeriodLabel: String?, // Explicitly NULL when unsupported or missing
    val dateRangeLabel: String?,
    val status: TraditionCalculationStatus,
    val note: String
)

data class TraditionInterpretativeFinding(
    val category: String,
    val title: String,
    val basisCalculation: String,
    val interpretativeStatement: String
)

data class TraditionUnavailableItem(
    val featureName: String,
    val status: TraditionCalculationStatus,
    val reason: String
)

data class TraditionChartSnapshot(
    val traditionId: String,
    val spec: AstrologyTraditionSpec,
    val ascendantSignIndex: Int?,
    val ascendantSignName: String,
    val ascendantDegreeFormatted: String,
    val planetaryPlacements: List<TraditionPlanetPlacement>,
    val houseCusps: List<TraditionHouseCusp>,
    val evaluatedAspects: List<TraditionEvaluatedAspect>,
    val evaluatedTimings: List<TraditionEvaluatedTiming>,
    val interpretativeFindings: List<TraditionInterpretativeFinding>,
    val unavailableCalculations: List<TraditionUnavailableItem>
)

/**
 * Extensible Adapter Contract.
 * Any future astrology tradition (e.g., Hellenistic Whole-Sign, Chinese BaZi/Zi Wei Dou Shu,
 * Mayan, Uranian/Hamburg School, Medieval Arabic) implements this interface independently
 * and registers with [AstrologyTraditionRegistry] without modifying existing traditions.
 */
interface AstrologyTraditionAdapter {
    val id: String
    val spec: AstrologyTraditionSpec
    fun evaluate(parsed: ParsedHoroscope): TraditionChartSnapshot
}
