package com.example.data.interpretation

import com.example.data.tradition.TraditionCalculationStatus
import com.example.data.tradition.TraditionChartSnapshot

/**
 * The 8 mandatory result categories for the AV-HORA Phase 6 Evidence-Based
 * Astrology Interpretation Engine. Every pipeline step and conclusion is
 * explicitly labeled with one of these categories.
 */
enum class InterpretationResultCategory(
    val displayLabel: String,
    val description: String
) {
    VERIFIED_FACT(
        displayLabel = "VERIFIED FACT",
        description = "Directly computed or verified astronomical / ephemeris data without interpretative inference."
    ),
    CLASSICAL_RULE(
        displayLabel = "CLASSICAL RULE",
        description = "Documented rule from a recognized classical or tradition-specific reference source."
    ),
    SUPPORTING_INDICATION(
        displayLabel = "SUPPORTING INDICATION",
        description = "Verified chart factor that constructively reinforces the topic under analysis."
    ),
    OPPOSING_INDICATION(
        displayLabel = "OPPOSING INDICATION",
        description = "Verified chart factor that challenges, restricts, or complicates the topic."
    ),
    MIXED_INDICATION(
        displayLabel = "MIXED INDICATION",
        description = "Genuine contradiction or competing testimony where supporting and opposing factors coexist."
    ),
    INTERPRETATIVE_CONCLUSION(
        displayLabel = "INTERPRETATIVE CONCLUSION",
        description = "Reasoned synthesis derived strictly from verified facts, rules, and weighed indications."
    ),
    INSUFFICIENT_DATA(
        displayLabel = "INSUFFICIENT DATA",
        description = "Required astronomical input, divisional chart, or timing engine is unavailable or unsupported."
    ),
    UNVERIFIED(
        displayLabel = "UNVERIFIED",
        description = "Derived from a local heuristic approximation or unverified source requiring independent check."
    );

    companion object {
        fun fromWireLabel(raw: String?): InterpretationResultCategory {
            if (raw.isNullOrBlank()) return UNVERIFIED
            val normalized = raw.trim().uppercase().replace('-', '_').replace(' ', '_')
            return entries.firstOrNull {
                it.name == normalized || it.displayLabel.replace(' ', '_') == normalized
            } ?: UNVERIFIED
        }
    }
}

enum class ConfidenceLevel(val label: String) {
    HIGH("High"),
    MODERATE("Moderate"),
    LIMITED("Limited"),
    LOW("Low")
}

/**
 * Explicitly separates three distinct dimensions of certainty so users never confuse
 * mathematical precision of planetary positions with predictive certainty about life events.
 */
data class ConfidenceUncertaintyProfile(
    val calculationConfidence: ConfidenceLevel,
    val calculationConfidenceRationale: String,
    val interpretativeConfidence: ConfidenceLevel,
    val interpretativeConfidenceRationale: String,
    val predictiveUncertainty: ConfidenceLevel, // Higher = greater uncertainty about future outcomes
    val predictiveUncertaintyRationale: String
)

enum class InterpretationTopic(
    val id: String,
    val title: String,
    val subtitle: String,
    val vedicHouses: List<Int>,
    val westernHouses: List<Int>,
    val keyVargaCodes: List<String>,
    val naturalSignificators: List<String>
) {
    GENERAL_NATIVITY(
        id = "general_nativity",
        title = "Core Nativity & Temperament",
        subtitle = "Ascendant, Moon, Sun, primary dignities & structural balance",
        vedicHouses = listOf(1, 5, 9, 10),
        westernHouses = listOf(1, 4, 7, 10),
        keyVargaCodes = listOf("D-1", "D-9"),
        naturalSignificators = listOf("sun", "moon", "jupiter", "saturn")
    ),
    CAREER_VOCATION(
        id = "career_vocation",
        title = "Career, Vocation & Public Role",
        subtitle = "10th, 6th, 2nd & 11th houses, Dasamsa (D-10) & vocational lords",
        vedicHouses = listOf(10, 6, 2, 11),
        westernHouses = listOf(10, 6, 2),
        keyVargaCodes = listOf("D-1", "D-10", "D-9"),
        naturalSignificators = listOf("saturn", "sun", "mercury", "jupiter")
    ),
    RELATIONSHIPS_PARTNERSHIP(
        id = "relationships_partnership",
        title = "Partnerships & Marriage",
        subtitle = "7th, 2nd, 11th houses, Navamsa (D-9), Venus/Jupiter & 7th lord",
        vedicHouses = listOf(7, 2, 11, 4),
        westernHouses = listOf(7, 5, 11),
        keyVargaCodes = listOf("D-1", "D-9"),
        naturalSignificators = listOf("venus", "jupiter", "moon", "mars")
    ),
    FINANCE_RESOURCES(
        id = "finance_resources",
        title = "Finance, Assets & Sustainability",
        subtitle = "2nd, 11th, 5th & 9th houses, Hora/Chaturthamsa & Ashtakavarga",
        vedicHouses = listOf(2, 11, 5, 9),
        westernHouses = listOf(2, 8, 11),
        keyVargaCodes = listOf("D-1", "D-2", "D-4", "D-9"),
        naturalSignificators = listOf("jupiter", "venus", "mercury")
    ),
    MIND_PSYCHOLOGY(
        id = "mind_psychology",
        title = "Mind, Focus & Emotional Resilience",
        subtitle = "Moon, Mercury, 4th & 5th houses, Nakshatra / Sect balance",
        vedicHouses = listOf(4, 5, 1, 12),
        westernHouses = listOf(4, 3, 12),
        keyVargaCodes = listOf("D-1", "D-9"),
        naturalSignificators = listOf("moon", "mercury", "jupiter")
    ),
    VITALITY_HEALTH(
        id = "vitality_health",
        title = "Vitality & Stress Indicators",
        subtitle = "Ascendant, 6th, 8th & 12th houses (non-medical astrological analysis)",
        vedicHouses = listOf(1, 6, 8, 12),
        westernHouses = listOf(1, 6, 8, 12),
        keyVargaCodes = listOf("D-1", "D-6", "D-9"),
        naturalSignificators = listOf("sun", "moon", "mars", "saturn")
    ),
    TIMING_WINDOW(
        id = "timing_window",
        title = "Current Timing Window",
        subtitle = "Tradition-specific active Dasha / Profection & transit status",
        vedicHouses = listOf(1, 10, 9, 7),
        westernHouses = listOf(1, 10, 7, 4),
        keyVargaCodes = listOf("D-1", "D-9", "D-10"),
        naturalSignificators = listOf("saturn", "jupiter", "moon", "sun")
    ),
    CUSTOM_INQUIRY(
        id = "custom_inquiry",
        title = "Custom Research Question",
        subtitle = "Evaluate a specific question strictly against verified chart data",
        vedicHouses = listOf(1, 4, 7, 10),
        westernHouses = listOf(1, 4, 7, 10),
        keyVargaCodes = listOf("D-1", "D-9"),
        naturalSignificators = listOf("sun", "moon", "jupiter", "saturn")
    )
}

/**
 * Trace record for each of the 12 structured pipeline steps.
 */
data class PipelineStepTrace(
    val stepNumber: Int,
    val title: String,
    val category: InterpretationResultCategory,
    val summary: String,
    val items: List<String>
)

/**
 * Mandatory 8-part Evidence Panel attached to every important conclusion.
 */
data class ConclusionEvidencePanel(
    val relevantPlanetaryPlacements: List<String>,
    val relevantHousesAndLords: List<String>,
    val supportingFactors: List<String>,
    val opposingFactors: List<String>,
    val applicableClassicalRules: List<String>,
    val sourceReferences: List<String>,
    val interpretativeLimitations: List<String>,
    val confidenceAndUncertainty: ConfidenceUncertaintyProfile
)

/**
 * One reasoned conclusion produced by Step 12, backed by its full Evidence Panel.
 */
data class EvidenceBasedConclusion(
    val id: String,
    val category: InterpretationResultCategory,
    val title: String,
    val statement: String,
    val hasExplicitContradiction: Boolean,
    val evidencePanel: ConclusionEvidencePanel
)

/**
 * Pre-AI deterministic dossier containing Steps 1–11 derived exclusively from
 * verified calculations and tradition adapters. Used both as live pre-AI transparency
 * and as the sole factual ground truth supplied to Firebase AI Logic.
 */
data class DeterministicEvidenceDossier(
    val traditionId: String,
    val traditionName: String,
    val traditionSnapshot: TraditionChartSnapshot,
    val topic: InterpretationTopic,
    val customQuestion: String?,
    val evaluatedAtIso: String,
    val steps1To11: List<PipelineStepTrace>,
    val relevantPlacements: List<String>,
    val relevantHousesAndLords: List<String>,
    val dignityAndStrengthNotes: List<String>,
    val divisionalEvidence: List<String>,
    val yogaOrConfigurationEvidence: List<String>,
    val timingAndTransitEvidence: List<String>,
    val supportingIndications: List<String>,
    val opposingIndications: List<String>,
    val contradictions: List<String>,
    val applicableClassicalRules: List<String>,
    val allowedSourceReferences: List<String>,
    val missingOrUnsupportedFactors: List<String>,
    val baselineConfidence: ConfidenceUncertaintyProfile,
    val verifiedMetricCount: Int,
    val approximateMetricCount: Int,
    val missingOrUnsupportedCount: Int
)

/**
 * Complete 12-Step Evidence-Based Astrology Interpretation Report.
 */
data class EvidenceInterpretationReport(
    val dossier: DeterministicEvidenceDossier,
    val languageLabel: String,
    val executiveSummary: String,
    val overallCategory: InterpretationResultCategory,
    val contradictionNotice: String?,
    val allTwelveSteps: List<PipelineStepTrace>,
    val conclusions: List<EvidenceBasedConclusion>,
    val confidenceProfile: ConfidenceUncertaintyProfile,
    val methodologicalLimitations: List<String>,
    val integrityAuditNotes: List<String>
)
