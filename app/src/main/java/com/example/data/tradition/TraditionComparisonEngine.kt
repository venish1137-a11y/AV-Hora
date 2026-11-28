package com.example.data.tradition

import java.util.Locale
import kotlin.math.abs

data class PlanetPositionComparisonRow(
    val planetId: String,
    val displayName: String,
    val traditionASign: String,
    val traditionADegree: String,
    val traditionBSign: String,
    val traditionBDegree: String,
    val angularDeltaDeg: Double?, // Null if either longitude missing
    val isSignDifferent: Boolean,
    val isOnlyInOneTradition: Boolean
)

data class HouseAssignmentComparisonRow(
    val planetId: String,
    val displayName: String,
    val houseA: String, // e.g., "H1 (Whole-Sign)" or "Unsupported"
    val houseB: String,
    val isHouseDifferent: Boolean
)

data class InterpretativeApproachComparisonRow(
    val dimension: String,
    val traditionAValue: String,
    val traditionBValue: String
)

data class ComparisonPoint(
    val title: String,
    val detail: String
)

data class ComparisonUnavailableRow(
    val traditionName: String,
    val featureName: String,
    val status: TraditionCalculationStatus,
    val reason: String
)

/**
 * Pure side-by-side comparison between any two independent astrology traditions.
 * Strictly NEVER merges contradictory readings into one artificial prediction.
 */
data class TraditionComparisonReport(
    val snapshotA: TraditionChartSnapshot,
    val snapshotB: TraditionChartSnapshot,
    val nonSynthesisGuardrail: String,
    val planetaryPositionDiffs: List<PlanetPositionComparisonRow>,
    val houseAssignmentDiffs: List<HouseAssignmentComparisonRow>,
    val interpretativeApproachDiffs: List<InterpretativeApproachComparisonRow>,
    val areasOfAgreement: List<ComparisonPoint>,
    val areasOfDisagreement: List<ComparisonPoint>,
    val unavailableCalculations: List<ComparisonUnavailableRow>
)

object TraditionComparisonEngine {

    private fun shortestDelta(lonA: Double, lonB: Double): Double {
        val diff = abs(((lonA % 360.0) + 360.0) % 360.0 - ((lonB % 360.0) + 360.0) % 360.0)
        return if (diff > 180.0) 360.0 - diff else diff
    }

    fun compare(
        snapshotA: TraditionChartSnapshot,
        snapshotB: TraditionChartSnapshot
    ): TraditionComparisonReport {
        val mapA = snapshotA.planetaryPlacements.associateBy { it.planetId }
        val mapB = snapshotB.planetaryPlacements.associateBy { it.planetId }
        val allIds = (snapshotA.planetaryPlacements.map { it.planetId } + snapshotB.planetaryPlacements.map { it.planetId }).distinct()

        // 1. Differences in planetary positions
        val planetDiffs = allIds.map { pid ->
            val pA = mapA[pid]
            val pB = mapB[pid]
            val delta = if (pA?.longitude360 != null && pB?.longitude360 != null) {
                shortestDelta(pA.longitude360, pB.longitude360)
            } else {
                null
            }
            val signDiff = if (pA?.signIndex1To12 != null && pB?.signIndex1To12 != null) {
                pA.signIndex1To12 != pB.signIndex1To12
            } else {
                pA == null || pB == null
            }
            PlanetPositionComparisonRow(
                planetId = pid,
                displayName = pA?.traditionPlanetName ?: pB?.traditionPlanetName ?: pid.replaceFirstChar { it.uppercase() },
                traditionASign = pA?.signName ?: "Not Used",
                traditionADegree = pA?.formattedDegreeInSign ?: "—",
                traditionBSign = pB?.signName ?: "Not Used",
                traditionBDegree = pB?.formattedDegreeInSign ?: "—",
                angularDeltaDeg = delta,
                isSignDifferent = signDiff,
                isOnlyInOneTradition = pA == null || pB == null
            )
        }

        // 2. Differences in house assignments
        val houseDiffs = allIds.map { pid ->
            val pA = mapA[pid]
            val pB = mapB[pid]
            val hALabel = when {
                pA == null -> "Not Used"
                pA.houseNumber != null -> "H${pA.houseNumber}"
                else -> "Unsupported"
            }
            val hBLabel = when {
                pB == null -> "Not Used"
                pB.houseNumber != null -> "H${pB.houseNumber}"
                else -> "Unsupported"
            }
            val hDiff = pA?.houseNumber != pB?.houseNumber
            HouseAssignmentComparisonRow(
                planetId = pid,
                displayName = pA?.traditionPlanetName ?: pB?.traditionPlanetName ?: pid,
                houseA = hALabel,
                houseB = hBLabel,
                isHouseDifferent = hDiff
            )
        }

        // 3. Different interpretative approaches
        val approachDiffs = listOf(
            InterpretativeApproachComparisonRow(
                dimension = "Zodiac Frame",
                traditionAValue = "${snapshotA.spec.zodiacSettings.zodiacType} · ${snapshotA.spec.zodiacSettings.ayanamsaName}",
                traditionBValue = "${snapshotB.spec.zodiacSettings.zodiacType} · ${snapshotB.spec.zodiacSettings.ayanamsaName}"
            ),
            InterpretativeApproachComparisonRow(
                dimension = "House System",
                traditionAValue = "${snapshotA.spec.houseSystem.systemName} (${snapshotA.spec.houseSystem.status.shortLabel})",
                traditionBValue = "${snapshotB.spec.houseSystem.systemName} (${snapshotB.spec.houseSystem.status.shortLabel})"
            ),
            InterpretativeApproachComparisonRow(
                dimension = "Aspect Paradigm",
                traditionAValue = "${snapshotA.spec.aspectRules.paradigmName} (${snapshotA.spec.aspectRules.signBasedOrDegreeBased})",
                traditionBValue = "${snapshotB.spec.aspectRules.paradigmName} (${snapshotB.spec.aspectRules.signBasedOrDegreeBased})"
            ),
            InterpretativeApproachComparisonRow(
                dimension = "Timing Techniques",
                traditionAValue = snapshotA.spec.timingTechniques.joinToString(", ") { "${it.name} [${it.status.shortLabel}]" },
                traditionBValue = snapshotB.spec.timingTechniques.joinToString(", ") { "${it.name} [${it.status.shortLabel}]" }
            ),
            InterpretativeApproachComparisonRow(
                dimension = "Interpretative Core",
                traditionAValue = snapshotA.spec.interpretativeRules.primaryFramework,
                traditionBValue = snapshotB.spec.interpretativeRules.primaryFramework
            ),
            InterpretativeApproachComparisonRow(
                dimension = "Dignity Model",
                traditionAValue = snapshotA.spec.interpretativeRules.dignityModel,
                traditionBValue = snapshotB.spec.interpretativeRules.dignityModel
            ),
            InterpretativeApproachComparisonRow(
                dimension = "Primary Sources",
                traditionAValue = snapshotA.spec.sourceReferences.joinToString("; "),
                traditionBValue = snapshotB.spec.sourceReferences.joinToString("; ")
            )
        )

        // 4. Areas of Agreement (strictly empirical from evaluated snapshots)
        val agreements = mutableListOf<ComparisonPoint>()
        if (snapshotA.ascendantSignIndex != null && snapshotA.ascendantSignIndex == snapshotB.ascendantSignIndex) {
            agreements.add(
                ComparisonPoint(
                    title = "Matching Ascendant Sign Index",
                    detail = "Both traditions place the Ascendant in sign #${snapshotA.ascendantSignIndex} (${snapshotA.ascendantSignName} / ${snapshotB.ascendantSignName})."
                )
            )
        }
        val sameSignPlanets = planetDiffs.filter { !it.isSignDifferent && !it.isOnlyInOneTradition }
        if (sameSignPlanets.isNotEmpty()) {
            agreements.add(
                ComparisonPoint(
                    title = "${sameSignPlanets.size} Planet(s) Remain in the Same Zodiac Sign",
                    detail = sameSignPlanets.joinToString(", ") { "${it.displayName} (${it.traditionASign} / ${it.traditionBSign})" }
                )
            )
        }
        val sameHousePlanets = houseDiffs.filter { !it.isHouseDifferent && it.houseA.startsWith("H") }
        if (sameHousePlanets.isNotEmpty()) {
            agreements.add(
                ComparisonPoint(
                    title = "${sameHousePlanets.size} Planet(s) Retain Identical House Number",
                    detail = sameHousePlanets.joinToString(", ") { "${it.displayName} (${it.houseA})" }
                )
            )
        }
        val sameLonPlanets = planetDiffs.filter { (it.angularDeltaDeg ?: 99.0) < 0.01 }
        if (sameLonPlanets.isNotEmpty()) {
            agreements.add(
                ComparisonPoint(
                    title = "Identical Ecliptic Longitudes (${sameLonPlanets.size} bodies)",
                    detail = "Both traditions share the exact same sidereal reference longitude (Δ0.00°) while applying different interpretative/timing lenses."
                )
            )
        }
        if (snapshotA.spec.zodiacSettings.zodiacType.startsWith("Sidereal") &&
            snapshotB.spec.zodiacSettings.zodiacType.startsWith("Sidereal")
        ) {
            agreements.add(
                ComparisonPoint(
                    title = "Shared Sidereal Ecliptic Philosophy",
                    detail = "Both traditions anchor zodiac signs to the fixed-star background rather than the tropical vernal equinox."
                )
            )
        }
        // Inter-planetary angular separation is geometrically invariant between any two zodiac frames!
        if (snapshotA.planetaryPlacements.isNotEmpty() && snapshotB.planetaryPlacements.isNotEmpty()) {
            agreements.add(
                ComparisonPoint(
                    title = "Invariant Inter-Planetary Ecliptic Geometry",
                    detail = "Exact angular separations between planets (conjunctions, oppositions, trines, squares) remain physically identical across zodiac coordinate frames even when sign boundaries shift."
                )
            )
        }

        // 5. Areas of Disagreement (strictly empirical, NEVER merged)
        val disagreements = mutableListOf<ComparisonPoint>()
        if (snapshotA.ascendantSignIndex != null && snapshotB.ascendantSignIndex != null &&
            snapshotA.ascendantSignIndex != snapshotB.ascendantSignIndex
        ) {
            disagreements.add(
                ComparisonPoint(
                    title = "Ascendant Sign Shift",
                    detail = "${snapshotA.spec.displayName} places Ascendant in ${snapshotA.ascendantSignName} (${snapshotA.ascendantDegreeFormatted}), whereas ${snapshotB.spec.displayName} places Ascendant in ${snapshotB.ascendantSignName} (${snapshotB.ascendantDegreeFormatted})."
                )
            )
        }
        val shiftedSignPlanets = planetDiffs.filter { it.isSignDifferent && !it.isOnlyInOneTradition }
        if (shiftedSignPlanets.isNotEmpty()) {
            disagreements.add(
                ComparisonPoint(
                    title = "${shiftedSignPlanets.size} Planet(s) Occupy Different Zodiac Signs",
                    detail = shiftedSignPlanets.joinToString(" · ") { row ->
                        val deltaTxt = row.angularDeltaDeg?.let { String.format(Locale.US, " [Δ%.2f°]", it) } ?: ""
                        "${row.displayName}: ${row.traditionASign} vs ${row.traditionBSign}$deltaTxt"
                    }
                )
            )
        }
        val shiftedHousePlanets = houseDiffs.filter { it.isHouseDifferent && it.houseA.startsWith("H") && it.houseB.startsWith("H") }
        if (shiftedHousePlanets.isNotEmpty()) {
            disagreements.add(
                ComparisonPoint(
                    title = "${shiftedHousePlanets.size} Planet(s) Assigned to Different Houses",
                    detail = shiftedHousePlanets.joinToString(" · ") { "${it.displayName}: ${it.houseA} vs ${it.houseB}" }
                )
            )
        }
        if (snapshotA.spec.aspectRules.paradigmName != snapshotB.spec.aspectRules.paradigmName) {
            disagreements.add(
                ComparisonPoint(
                    title = "Non-Interchangeable Aspect Paradigms",
                    detail = "${snapshotA.spec.displayName} uses ${snapshotA.spec.aspectRules.paradigmName}, whereas ${snapshotB.spec.displayName} uses ${snapshotB.spec.aspectRules.paradigmName}."
                )
            )
        }
        val timingCategoriesA = snapshotA.spec.timingTechniques.map { it.category }.toSet()
        val timingCategoriesB = snapshotB.spec.timingTechniques.map { it.category }.toSet()
        if (timingCategoriesA != timingCategoriesB) {
            disagreements.add(
                ComparisonPoint(
                    title = "Distinct Timing Frameworks",
                    detail = "${snapshotA.spec.displayName} uses ${timingCategoriesA.joinToString("/")} while ${snapshotB.spec.displayName} uses ${timingCategoriesB.joinToString("/")}. Timing techniques are never cross-applied between traditions."
                )
            )
        }
        val exclusivePlanets = planetDiffs.filter { it.isOnlyInOneTradition }
        if (exclusivePlanets.isNotEmpty()) {
            disagreements.add(
                ComparisonPoint(
                    title = "Different Planetary Sets (${exclusivePlanets.size} body differences)",
                    detail = exclusivePlanets.joinToString(", ") { "${it.displayName} (${it.traditionASign} / ${it.traditionBSign})" }
                )
            )
        }

        // 6. Combined Unavailable / Unsupported Calculations
        val unavailableRows = buildList {
            snapshotA.unavailableCalculations.forEach { u ->
                add(ComparisonUnavailableRow(snapshotA.spec.displayName, u.featureName, u.status, u.reason))
            }
            snapshotB.unavailableCalculations.forEach { u ->
                add(ComparisonUnavailableRow(snapshotB.spec.displayName, u.featureName, u.status, u.reason))
            }
        }

        return TraditionComparisonReport(
            snapshotA = snapshotA,
            snapshotB = snapshotB,
            nonSynthesisGuardrail = "Side-by-Side Comparison Only: ${snapshotA.spec.displayName} and ${snapshotB.spec.displayName} operate on independent astronomical and interpretative foundations. Contradictory placements, houses, or timing signals are intentionally preserved side-by-side and never merged into one artificial prediction.",
            planetaryPositionDiffs = planetDiffs,
            houseAssignmentDiffs = houseDiffs,
            interpretativeApproachDiffs = approachDiffs,
            areasOfAgreement = agreements,
            areasOfDisagreement = disagreements,
            unavailableCalculations = unavailableRows
        )
    }
}
