package com.example.data.registry

import com.example.data.model.AntardashaSubPeriod
import com.example.data.model.AyanamsaComparisonReport
import com.example.data.model.AyanamsaSystem
import com.example.data.model.BhriguNandiNadiReport
import com.example.data.model.BirthTimeRectificationReport
import com.example.data.model.ConditionalAndKalachakraReport
import com.example.data.model.DashaPeriod
import com.example.data.model.DeepGlobalShastraEngine
import com.example.data.model.GlobalAstrologySuiteEngine
import com.example.data.model.GlobalWesternHellenisticTajikaReport
import com.example.data.model.GocharaTransitSummary
import com.example.data.model.GrahaPosition
import com.example.data.model.JaiminiArgalaAndDrishtiReport
import com.example.data.model.KpCuspItem
import com.example.data.model.LaghuParashariLagnaRule
import com.example.data.model.ParsedHoroscope
import com.example.data.model.PratyantardashaSubPeriod
import com.example.data.model.ProfessionalShastraProfile
import com.example.data.model.RasiInfo
import com.example.data.model.SarvatobhadraAndKakshyaReport
import com.example.data.model.ShastraRuleAndPredictionEngine
import com.example.data.model.SookshmaDashaSubPeriod
import com.example.data.model.SpecialistPhaseOneEngine
import com.example.data.model.SpecialistPhaseThreeEngine
import com.example.data.model.SpecialistPhaseTwoEngine
import com.example.data.model.SudarshanaAndDrishtiReport
import com.example.data.model.VedicShastraEngine
import com.example.data.model.YoginiDashaPeriod
import java.time.Instant
import java.util.Locale
import kotlin.math.abs
import kotlin.math.floor

/**
 * The 16 canonical astrological data modules plus supplementary global/panchanga records
 * tracked by the AV-HORA Central Data Registry.
 */
enum class AstrologyDataDomain(
    val order: Int,
    val title: String,
    val shortLabel: String
) {
    BIRTH_DATA(1, "1. Birth Data & Calculation Settings", "Birth Data"),
    PLANETARY_LONGITUDE(2, "2. Planetary Longitude", "Longitude"),
    SIGN_HOUSE_PLACEMENTS(3, "3. Sign & House Placements", "Sign & House"),
    NAKSHATRA_PADA(4, "4. Nakshatra & Pada", "Nakshatra"),
    PLANETARY_DIGNITY(5, "5. Planetary Dignity & Avastha", "Dignity"),
    ASPECTS(6, "6. Aspects (Parashari, Jaimini, Tajika)", "Aspects"),
    CONJUNCTIONS(7, "7. Conjunctions & Planetary War", "Conjunctions"),
    RETROGRADE_COMBUSTION(8, "8. Retrograde & Combustion", "Retro / Combust"),
    DIVISIONAL_CHARTS(9, "9. Divisional Charts (Vargas)", "Divisional"),
    SHADBALA(10, "10. Shadbala Planetary Strength", "Shadbala"),
    BHAVABALA(11, "11. Bhavabala House Strength", "Bhavabala"),
    ASHTAKAVARGA(12, "12. Ashtakavarga (SAV / Kakshya / Pinda)", "Ashtakavarga"),
    YOGAS(13, "13. Classical & Tajika Yogas", "Yogas"),
    DASHA_PERIODS(14, "14. Dasha Periods (Multi-System)", "Dashas"),
    TRANSITS(15, "15. Transits (Gochara & SBC Vedha)", "Transits"),
    JAIMINI_FACTORS(16, "16. Jaimini Factors", "Jaimini")
}

/**
 * Strict validation classification separating verified calculations, unverified local
 * approximations, missing source payloads, unsupported calculations, and cross-source conflicts.
 * Unavailable data is NEVER coerced to zero.
 */
enum class RegistryValidationStatus(
    val label: String,
    val shortLabel: String,
    val description: String
) {
    AVAILABLE_VERIFIED(
        label = "Available (Verified)",
        shortLabel = "Verified",
        description = "Directly returned by the astronomical backend or deterministically computed from verified coordinates with consistent invariants."
    ),
    AVAILABLE_UNVERIFIED(
        label = "Unverified / Local Approximation",
        shortLabel = "Unverified",
        description = "Computed via a local analytical formula or heuristic rather than a verified ephemeris or full canonical classical algorithm."
    ),
    MISSING_DATA(
        label = "Missing Data",
        shortLabel = "Missing",
        description = "Field is supported by the data pipeline, but absent or null for the active chart payload. Never substituted with zero or AI."
    ),
    UNSUPPORTED_CALCULATION(
        label = "Unsupported Calculation",
        shortLabel = "Unsupported",
        description = "No calculation engine currently implements this astronomical or classical measurement."
    ),
    CONFLICTING_SOURCES(
        label = "Conflicting Sources",
        shortLabel = "Conflicting",
        description = "Two independent sources or traditions produced differing values for this measurement; both source values are preserved verbatim."
    )
}

/**
 * Target interface destination inside AV-HORA where a registered data field is presented.
 */
enum class RegistryDestinationTarget(
    val destinationKey: String,
    val sectionKey: String?,
    val displayLabel: String
) {
    DASHBOARD("HOME", null, "Dashboard"),
    KUNDALI_FORM("KUNDALI", "BIRTH_FORM", "Kundali Calculator & Birth Form"),
    KUNDALI_WORKSPACE("KUNDALI", null, "Kundali D-1 Workspace"),
    GRAHAS_EPHEMERIS("GRAHAS", null, "Planets & Ephemeris Table"),
    VARGA_ATLAS("VARGA_CHARTS", null, "Divisional Charts Atlas"),
    PRECISION_LAB("PRECISION_LAB", null, "Chakra & Precision Lab"),
    LIFE_INSIGHTS_PLANETS("LIFE_INSIGHTS", "PLANETS_HOUSES", "Life Insights · Planets & Houses"),
    LIFE_INSIGHTS_YOGAS("LIFE_INSIGHTS", "YOGAS_RULES", "Life Insights · Yogas & Rules"),
    LIFE_INSIGHTS_TIMELINE("LIFE_INSIGHTS", "TIME_STUDIO", "Life Insights · Time & Dashas Studio"),
    LIFE_INSIGHTS_SHASTRA("LIFE_INSIGHTS", "SHASTRA_LIBRARY", "Life Insights · Shastra Library"),
    REPORTS_EXPORT("REPORTS", null, "Reports & Verification Export"),
    DATA_COVERAGE("DATA_COVERAGE", null, "Data Coverage & Registry")
}

/**
 * Preserves both conflicting source readings verbatim without overwriting either.
 */
data class SourceConflictDetail(
    val sourceALabel: String,
    val sourceAValue: String,
    val sourceBLabel: String,
    val sourceBValue: String,
    val resolutionNote: String
)

/**
 * Complete Central Data Registry entry storing all 9 required metadata attributes plus
 * strictly separated raw calculation value vs rule-based interpretation and UI destination.
 */
data class AstrologyDataFieldRecord(
    val id: String,
    val domain: AstrologyDataDomain,
    val fieldName: String,
    val dataType: String,
    val astrologyTradition: String,
    val calculationSource: String,
    val calculationSettings: String,
    val unit: String,
    val validationStatus: RegistryValidationStatus,
    val lastUpdatedTimestamp: String,
    val dependencies: List<String>,
    val rawValueSummary: String?, // Explicitly NULL when missing or unsupported (never "0")
    val interpretedSummary: String? = null, // Never overwrites rawValueSummary
    val conflictDetail: SourceConflictDetail? = null,
    val destination: RegistryDestinationTarget
) {
    val hasRawValue: Boolean
        get() = !rawValueSummary.isNullOrBlank()
}

/**
 * Deterministic same-sign planetary conjunction computed purely from natal Graha positions.
 * Orb is explicitly nullable when one or both planets lack numeric longitude (never defaulted to 0.0).
 */
data class PlanetaryConjunctionItem(
    val rasi: RasiInfo,
    val house: Int,
    val planetA: GrahaPosition,
    val planetB: GrahaPosition,
    val angularOrbDegrees: Double?, // Null when longitude unavailable — NEVER 0.0
    val isExactCloseConjunction: Boolean,
    val isPlanetaryWarCandidate: Boolean
)

/**
 * Cross-source combustion & retrograde audit row per planet preserving API flag alongside
 * independent Sun-longitude separation check without mutating the source flag.
 */
data class RetrogradeCombustionAuditItem(
    val graha: GrahaPosition,
    val apiRetrogradeFlag: Boolean,
    val apiCombustFlag: Boolean,
    val angularDistanceFromSunDeg: Double?, // Null if Sun or planet longitude missing
    val classicalCombustionOrbDeg: Double?, // Null for Sun, Rahu, Ketu
    val longitudeDerivedCombust: Boolean?, // Null when distance or orb inapplicable/missing
    val hasCombustionConflict: Boolean,
    val statusNote: String
)

data class RegistryCoverageSummary(
    val totalFields: Int,
    val availableVerifiedCount: Int,
    val availableUnverifiedCount: Int,
    val missingDataCount: Int,
    val unsupportedCount: Int,
    val conflictingSourcesCount: Int
)

/**
 * Unified immutable snapshot connecting every verified & local astrological engine output
 * with the Central Data Registry for a given ParsedHoroscope.
 */
data class AstrologyDataSnapshot(
    val parsed: ParsedHoroscope,
    val evaluatedAtIso: String,
    val shastra: ProfessionalShastraProfile,
    val laghuParashari: LaghuParashariLagnaRule,
    val antardashas: List<AntardashaSubPeriod>,
    val pratyantardashas: List<PratyantardashaSubPeriod>,
    val sookshmadashas: List<SookshmaDashaSubPeriod>,
    val yoginiDashas: List<YoginiDashaPeriod>,
    val jaiminiChara: JaiminiArgalaAndDrishtiReport,
    val conditionalDashas: ConditionalAndKalachakraReport,
    val gochara: GocharaTransitSummary,
    val kpCusps: List<KpCuspItem>,
    val sudarshanaDrishti: SudarshanaAndDrishtiReport,
    val sbcKakshya: SarvatobhadraAndKakshyaReport,
    val westernTajika: GlobalWesternHellenisticTajikaReport,
    val bnnReport: BhriguNandiNadiReport,
    val btrReport: BirthTimeRectificationReport,
    val ayanamsaKpComparison: AyanamsaComparisonReport,
    val conjunctions: List<PlanetaryConjunctionItem>,
    val retrogradeCombustionAudit: List<RetrogradeCombustionAuditItem>,
    val hasApiSavChakra: Boolean,
    val apiSavRawTotal: Int?,
    val navamsaLongitudeConflicts: List<String>,
    val kpVsWholeSignHouseDiffs: List<String>,
    val siderealVsTropicalSignShifts: List<String>,
    val registryRecords: List<AstrologyDataFieldRecord>,
    val coverageSummary: RegistryCoverageSummary
) {
    fun recordsByDomain(domain: AstrologyDataDomain): List<AstrologyDataFieldRecord> =
        registryRecords.filter { it.domain == domain }

    fun recordsByStatus(status: RegistryValidationStatus): List<AstrologyDataFieldRecord> =
        registryRecords.filter { it.validationStatus == status }
}

object AstrologyDataRegistry {

    private val CLASSICAL_COMBUSTION_ORBS = mapOf(
        "moon" to 12.0,
        "mars" to 17.0,
        "mercury" to 14.0,
        "jupiter" to 11.0,
        "venus" to 10.0,
        "saturn" to 15.0
    )

    private val PLANETARY_WAR_CANDIDATES = setOf("mars", "mercury", "jupiter", "venus", "saturn")

    fun buildSnapshot(
        parsed: ParsedHoroscope,
        evaluatedAtIso: String = Instant.now().toString()
    ): AstrologyDataSnapshot {
        val shastra = VedicShastraEngine.analyzeHoroscope(parsed)
        val laghuParashari = ShastraRuleAndPredictionEngine.computeLaghuParashariRules(parsed.lagnaRasi)

        val currentMaha: DashaPeriod? = parsed.dashas.firstOrNull { it.isCurrent } ?: parsed.dashas.firstOrNull()
        val antardashas = currentMaha?.let { VedicShastraEngine.computeAntardashas(it) }.orEmpty()
        val currentAntar = antardashas.firstOrNull { it.isCurrent } ?: antardashas.firstOrNull()
        val pratyantardashas = currentAntar?.let { GlobalAstrologySuiteEngine.computePratyantardashas(it) }.orEmpty()
        val currentPratyantar = pratyantardashas.firstOrNull { it.isCurrent } ?: pratyantardashas.firstOrNull()
        val sookshmadashas = currentPratyantar?.let { DeepGlobalShastraEngine.computeSookshmaDashas(it) }.orEmpty()

        val yoginiDashas = GlobalAstrologySuiteEngine.computeYoginiDashas(parsed)
        val jaiminiChara = DeepGlobalShastraEngine.computeJaiminiCharaDashaAndArgala(parsed)
        val conditionalDashas = SpecialistPhaseTwoEngine.computeConditionalAndKalachakraDashas(parsed)
        val gochara = GlobalAstrologySuiteEngine.computeLiveGochara(parsed)
        val kpCusps = GlobalAstrologySuiteEngine.computeKpCuspalMatrix(parsed)
        val sudarshanaDrishti = SpecialistPhaseOneEngine.computeSudarshanaAndDrishti(parsed)
        val sbcKakshya = SpecialistPhaseTwoEngine.computeSarvatobhadraAndKakshya(parsed)
        val westernTajika = SpecialistPhaseTwoEngine.computeGlobalWesternHellenisticTajika(parsed)
        val bnnReport = SpecialistPhaseThreeEngine.computeBhriguNandiNadi(parsed)
        val btrReport = SpecialistPhaseOneEngine.computeBtrAnalysis(parsed, 0)
        val ayanamsaKpComparison = DeepGlobalShastraEngine.computeAyanamsaComparison(parsed, AyanamsaSystem.KP_NEW)

        val conjunctions = computeConjunctions(parsed)
        val retroCombustAudit = computeRetrogradeCombustionAudit(parsed)

        val apiSavSection = parsed.divisionalCharts.firstOrNull {
            it.key.equals("sarvashtakavarga_chakra", ignoreCase = true) ||
                it.code.equals("SAV", ignoreCase = true)
        }
        val hasApiSavChakra = apiSavSection != null ||
            parsed.rawJson.contains("sarvashtakavarga", ignoreCase = true)
        val apiSavRawTotal = if (hasApiSavChakra) shastra.ashtakavarga.totalBindus else null

        // Check cross-source Navamsa (D-9) placement vs mathematical longitude division (3°20' per pada)
        val navamsaConflicts = computeNavamsaConflicts(parsed)

        // Check cross-tradition Whole-Sign vs KP Placidus house differences
        val kpHouseDiffs = computeKpVsWholeSignHouseDiffs(parsed, kpCusps)

        // Check Sidereal (Lahiri) vs Tropical (Western) sign shifts
        val tropicalShifts = westernTajika.planetComparisons
            .filter { !it.isSameSignInBoth }
            .map { "${it.grahaName}: Sidereal ${it.siderealSign.sanskritName} vs Tropical ${it.tropicalSign.englishName}" }

        val ayanamsaSetting = parsed.panchanga.ayanamsa.takeIf { isPresentText(it) } ?: "Lahiri (API Default)"
        val tzFormatted = String.format(Locale.US, "UTC%+.2f", parsed.request.timezone)
        val coreSettings = "Sidereal $ayanamsaSetting · Whole-Sign Bhava · $tzFormatted"

        val records = buildRegistryRecords(
            parsed = parsed,
            evaluatedAtIso = evaluatedAtIso,
            coreSettings = coreSettings,
            shastra = shastra,
            laghuParashari = laghuParashari,
            currentMaha = currentMaha,
            antardashas = antardashas,
            pratyantardashas = pratyantardashas,
            sookshmadashas = sookshmadashas,
            yoginiDashas = yoginiDashas,
            jaiminiChara = jaiminiChara,
            conditionalDashas = conditionalDashas,
            gochara = gochara,
            kpCusps = kpCusps,
            sudarshanaDrishti = sudarshanaDrishti,
            sbcKakshya = sbcKakshya,
            westernTajika = westernTajika,
            bnnReport = bnnReport,
            conjunctions = conjunctions,
            retroCombustAudit = retroCombustAudit,
            hasApiSavChakra = hasApiSavChakra,
            apiSavRawTotal = apiSavRawTotal,
            navamsaConflicts = navamsaConflicts,
            kpHouseDiffs = kpHouseDiffs,
            tropicalShifts = tropicalShifts
        )

        val summary = RegistryCoverageSummary(
            totalFields = records.size,
            availableVerifiedCount = records.count { it.validationStatus == RegistryValidationStatus.AVAILABLE_VERIFIED },
            availableUnverifiedCount = records.count { it.validationStatus == RegistryValidationStatus.AVAILABLE_UNVERIFIED },
            missingDataCount = records.count { it.validationStatus == RegistryValidationStatus.MISSING_DATA },
            unsupportedCount = records.count { it.validationStatus == RegistryValidationStatus.UNSUPPORTED_CALCULATION },
            conflictingSourcesCount = records.count { it.validationStatus == RegistryValidationStatus.CONFLICTING_SOURCES }
        )

        return AstrologyDataSnapshot(
            parsed = parsed,
            evaluatedAtIso = evaluatedAtIso,
            shastra = shastra,
            laghuParashari = laghuParashari,
            antardashas = antardashas,
            pratyantardashas = pratyantardashas,
            sookshmadashas = sookshmadashas,
            yoginiDashas = yoginiDashas,
            jaiminiChara = jaiminiChara,
            conditionalDashas = conditionalDashas,
            gochara = gochara,
            kpCusps = kpCusps,
            sudarshanaDrishti = sudarshanaDrishti,
            sbcKakshya = sbcKakshya,
            westernTajika = westernTajika,
            bnnReport = bnnReport,
            btrReport = btrReport,
            ayanamsaKpComparison = ayanamsaKpComparison,
            conjunctions = conjunctions,
            retrogradeCombustionAudit = retroCombustAudit,
            hasApiSavChakra = hasApiSavChakra,
            apiSavRawTotal = apiSavRawTotal,
            navamsaLongitudeConflicts = navamsaConflicts,
            kpVsWholeSignHouseDiffs = kpHouseDiffs,
            siderealVsTropicalSignShifts = tropicalShifts,
            registryRecords = records,
            coverageSummary = summary
        )
    }

    private fun isPresentText(value: String?): Boolean {
        if (value.isNullOrBlank()) return false
        val trimmed = value.trim()
        return trimmed != "—" && trimmed != "-" && !trimmed.equals("N/A", ignoreCase = true) && !trimmed.equals("Unknown", ignoreCase = true)
    }

    private fun angularSeparation(lonA: Double, lonB: Double): Double {
        val diff = abs(lonA - lonB) % 360.0
        return if (diff > 180.0) 360.0 - diff else diff
    }

    private fun computeConjunctions(parsed: ParsedHoroscope): List<PlanetaryConjunctionItem> {
        val result = mutableListOf<PlanetaryConjunctionItem>()
        val groupedByRasi = parsed.grahas.groupBy { it.rasi.number }
        groupedByRasi.forEach { (rasiNum, planetsInSign) ->
            if (planetsInSign.size < 2) return@forEach
            val rasi = RasiInfo.fromNumber(rasiNum)
            for (i in planetsInSign.indices) {
                for (j in i + 1 until planetsInSign.size) {
                    val a = planetsInSign[i]
                    val b = planetsInSign[j]
                    val lonA = a.fullLongitude ?: a.degreeInSign?.let { (a.rasi.number - 1) * 30.0 + it }
                    val lonB = b.fullLongitude ?: b.degreeInSign?.let { (b.rasi.number - 1) * 30.0 + it }
                    val orb = if (lonA != null && lonB != null) angularSeparation(lonA, lonB) else null
                    val warCandidate = orb != null && orb <= 1.0 &&
                        a.id.lowercase() in PLANETARY_WAR_CANDIDATES &&
                        b.id.lowercase() in PLANETARY_WAR_CANDIDATES
                    result.add(
                        PlanetaryConjunctionItem(
                            rasi = rasi,
                            house = a.house,
                            planetA = a,
                            planetB = b,
                            angularOrbDegrees = orb,
                            isExactCloseConjunction = orb != null && orb <= 6.0,
                            isPlanetaryWarCandidate = warCandidate
                        )
                    )
                }
            }
        }
        return result.sortedWith(compareBy<PlanetaryConjunctionItem> { it.angularOrbDegrees ?: Double.MAX_VALUE }.thenBy { it.house })
    }

    private fun computeRetrogradeCombustionAudit(parsed: ParsedHoroscope): List<RetrogradeCombustionAuditItem> {
        val sun = parsed.grahas.firstOrNull { it.id.equals("sun", ignoreCase = true) || it.name.equals("Sun", ignoreCase = true) }
        val sunLon = sun?.fullLongitude ?: sun?.degreeInSign?.let { (sun.rasi.number - 1) * 30.0 + it }

        return parsed.grahas.map { g ->
            val key = g.id.lowercase()
            val gLon = g.fullLongitude ?: g.degreeInSign?.let { (g.rasi.number - 1) * 30.0 + it }
            val orbLimit = CLASSICAL_COMBUSTION_ORBS[key]
            val sunDist = if (sunLon != null && gLon != null && key != "sun") {
                angularSeparation(sunLon, gLon)
            } else {
                null
            }
            // Retrograde Venus (8°) & Mercury (12°) classical Surya Siddhanta narrowed orbs
            val effectiveOrb = when {
                orbLimit == null -> null
                key == "venus" && g.isRetrograde -> 8.0
                key == "mercury" && g.isRetrograde -> 12.0
                else -> orbLimit
            }
            val derivedCombust = if (sunDist != null && effectiveOrb != null) {
                sunDist <= effectiveOrb
            } else {
                null
            }
            val hasConflict = derivedCombust != null && derivedCombust != g.isCombust
            val note = when {
                key == "sun" -> "Solar luminary (combustion not applicable)"
                key == "rahu" || key == "ketu" -> "Lunar node (always mean retrograde; combustion not applicable)"
                sunDist == null -> "Solar separation unavailable (missing numeric longitude)"
                hasConflict -> "Conflict: API combust=${g.isCombust}, Sun separation=${String.format(Locale.US, "%.2f°", sunDist)} vs ${effectiveOrb?.toInt()}° orb"
                derivedCombust == true -> "Combust within ${String.format(Locale.US, "%.2f°", sunDist)} of Sun (orb ${effectiveOrb?.toInt()}°)"
                else -> "Clear of Sun (${String.format(Locale.US, "%.2f°", sunDist)} separation)"
            }
            RetrogradeCombustionAuditItem(
                graha = g,
                apiRetrogradeFlag = g.isRetrograde,
                apiCombustFlag = g.isCombust,
                angularDistanceFromSunDeg = sunDist,
                classicalCombustionOrbDeg = effectiveOrb,
                longitudeDerivedCombust = derivedCombust,
                hasCombustionConflict = hasConflict,
                statusNote = note
            )
        }
    }

    private fun computeNavamsaConflicts(parsed: ParsedHoroscope): List<String> {
        val conflicts = mutableListOf<String>()
        parsed.grahas.forEach { g ->
            val fullLon = g.fullLongitude ?: g.degreeInSign?.let { (g.rasi.number - 1) * 30.0 + it }
            if (fullLon != null) {
                val navamsaIndex = (floor(fullLon / (30.0 / 9.0)).toInt()).mod(12) + 1
                val mathNavamsa = RasiInfo.fromNumber(navamsaIndex)
                if (mathNavamsa != g.navamsaRasi) {
                    conflicts.add("${g.name}: API D-9=${g.navamsaRasi.sanskritName} vs Lon-derived D-9=${mathNavamsa.sanskritName}")
                }
            }
        }
        return conflicts
    }

    private fun computeKpVsWholeSignHouseDiffs(
        parsed: ParsedHoroscope,
        kpCusps: List<KpCuspItem>
    ): List<String> {
        if (kpCusps.size < 12) return emptyList()
        val cuspLongitudes = kpCusps.sortedBy { it.houseNumber }.map { cusp ->
            val deg = parseDmsToDegrees(cusp.cuspDegreeFormatted)
            if (deg != null) (cusp.cuspRasi.number - 1) * 30.0 + deg else (cusp.cuspRasi.number - 1) * 30.0
        }
        val diffs = mutableListOf<String>()
        parsed.grahas.forEach { g ->
            val lon = g.fullLongitude ?: g.degreeInSign?.let { (g.rasi.number - 1) * 30.0 + it } ?: return@forEach
            val kpHouse = findKpHouseForLongitude(lon, cuspLongitudes)
            if (kpHouse != null && kpHouse != g.house) {
                diffs.add("${g.name}: Whole-Sign H${g.house} vs KP Cusp H$kpHouse")
            }
        }
        return diffs
    }

    private fun parseDmsToDegrees(dms: String): Double? {
        val match = Regex("""(\d+)°\s*(\d+)'(?:\s*(\d+)")?""").find(dms) ?: return null
        val d = match.groupValues[1].toDoubleOrNull() ?: return null
        val m = match.groupValues[2].toDoubleOrNull() ?: 0.0
        val s = match.groupValues.getOrNull(3)?.toDoubleOrNull() ?: 0.0
        return d + m / 60.0 + s / 3600.0
    }

    private fun findKpHouseForLongitude(lon: Double, cusps: List<Double>): Int? {
        if (cusps.size != 12) return null
        val normalizedLon = ((lon % 360.0) + 360.0) % 360.0
        for (i in 0 until 12) {
            val start = ((cusps[i] % 360.0) + 360.0) % 360.0
            val end = ((cusps[(i + 1) % 12] % 360.0) + 360.0) % 360.0
            val inRange = if (start <= end) {
                normalizedLon >= start && normalizedLon < end
            } else {
                normalizedLon >= start || normalizedLon < end
            }
            if (inRange) return i + 1
        }
        return null
    }

    @Suppress("LongParameterList")
    private fun buildRegistryRecords(
        parsed: ParsedHoroscope,
        evaluatedAtIso: String,
        coreSettings: String,
        shastra: ProfessionalShastraProfile,
        laghuParashari: LaghuParashariLagnaRule,
        currentMaha: DashaPeriod?,
        antardashas: List<AntardashaSubPeriod>,
        pratyantardashas: List<PratyantardashaSubPeriod>,
        sookshmadashas: List<SookshmaDashaSubPeriod>,
        yoginiDashas: List<YoginiDashaPeriod>,
        jaiminiChara: JaiminiArgalaAndDrishtiReport,
        conditionalDashas: ConditionalAndKalachakraReport,
        gochara: GocharaTransitSummary,
        kpCusps: List<KpCuspItem>,
        sudarshanaDrishti: SudarshanaAndDrishtiReport,
        sbcKakshya: SarvatobhadraAndKakshyaReport,
        westernTajika: GlobalWesternHellenisticTajikaReport,
        bnnReport: BhriguNandiNadiReport,
        conjunctions: List<PlanetaryConjunctionItem>,
        retroCombustAudit: List<RetrogradeCombustionAuditItem>,
        hasApiSavChakra: Boolean,
        apiSavRawTotal: Int?,
        navamsaConflicts: List<String>,
        kpHouseDiffs: List<String>,
        tropicalShifts: List<String>
    ): List<AstrologyDataFieldRecord> {
        val list = mutableListOf<AstrologyDataFieldRecord>()

        // 1. BIRTH DATA & CALCULATION SETTINGS
        val hasBirthInput = parsed.request.date.isNotBlank() && parsed.request.time.isNotBlank() && parsed.request.place.isNotBlank()
        list.add(
            AstrologyDataFieldRecord(
                id = "birth_coordinates_time",
                domain = AstrologyDataDomain.BIRTH_DATA,
                fieldName = "Birth Date, Time & Geographic Coordinates",
                dataType = "HoroscopeRequest (ISO Date, HH:MM:SS, Lat/Lon, UTC Offset)",
                astrologyTradition = "Multi-Tradition Core",
                calculationSource = "User Birth Input -> Jagannatha Hora REST API (/horoscope)",
                calculationSettings = coreSettings,
                unit = "YYYY-MM-DD · HH:MM:SS · °N/°E · UTC hrs",
                validationStatus = if (hasBirthInput) RegistryValidationStatus.AVAILABLE_VERIFIED else RegistryValidationStatus.MISSING_DATA,
                lastUpdatedTimestamp = evaluatedAtIso,
                dependencies = emptyList(),
                rawValueSummary = if (hasBirthInput) {
                    "${parsed.request.date} ${parsed.request.time} · ${parsed.request.place} (${String.format(Locale.US, "%.4f°, %.4f°", parsed.request.latitude, parsed.request.longitude)}, UTC${String.format(Locale.US, "%+.2f", parsed.request.timezone)})"
                } else null,
                destination = RegistryDestinationTarget.KUNDALI_FORM
            )
        )

        val hasAyanamsa = isPresentText(parsed.panchanga.ayanamsa)
        list.add(
            AstrologyDataFieldRecord(
                id = "ayanamsa_and_panchanga",
                domain = AstrologyDataDomain.BIRTH_DATA,
                fieldName = "Ayanamsa & Natal Panchanga (Tithi, Vara, Yoga, Karana)",
                dataType = "PanchangaSummary (Strings)",
                astrologyTradition = "Parashari Vedic",
                calculationSource = "Jagannatha Hora REST API (/horoscope)",
                calculationSettings = coreSettings,
                unit = "DMS / Classical Panchanga Limbs",
                validationStatus = if (hasAyanamsa && isPresentText(parsed.panchanga.tithi)) {
                    RegistryValidationStatus.AVAILABLE_VERIFIED
                } else {
                    RegistryValidationStatus.MISSING_DATA
                },
                lastUpdatedTimestamp = evaluatedAtIso,
                dependencies = listOf("birth_coordinates_time"),
                rawValueSummary = if (hasAyanamsa || isPresentText(parsed.panchanga.tithi)) {
                    "Ayanamsa: ${parsed.panchanga.ayanamsa} · Tithi: ${parsed.panchanga.tithi} · Vara: ${parsed.panchanga.vara} · Yoga: ${parsed.panchanga.yoga}"
                } else null,
                destination = RegistryDestinationTarget.DASHBOARD
            )
        )

        val hasSunriseSunset = isPresentText(parsed.panchanga.sunrise) && isPresentText(parsed.panchanga.sunset)
        list.add(
            AstrologyDataFieldRecord(
                id = "local_sunrise_sunset",
                domain = AstrologyDataDomain.BIRTH_DATA,
                fieldName = "Local Sunrise & Sunset Timestamps",
                dataType = "Pair<String?, String?>",
                astrologyTradition = "Parashari Vedic / Hellenistic Sect",
                calculationSource = "Jagannatha Hora REST API (/horoscope)",
                calculationSettings = "Topocentric horizon at birth coordinates",
                unit = "Local Wall Time (HH:MM:SS)",
                validationStatus = if (hasSunriseSunset) RegistryValidationStatus.AVAILABLE_VERIFIED else RegistryValidationStatus.MISSING_DATA,
                lastUpdatedTimestamp = evaluatedAtIso,
                dependencies = listOf("birth_coordinates_time"),
                rawValueSummary = if (hasSunriseSunset) {
                    "Sunrise ${parsed.panchanga.sunrise} · Sunset ${parsed.panchanga.sunset}"
                } else null,
                destination = RegistryDestinationTarget.DASHBOARD
            )
        )

        // 2. PLANETARY LONGITUDE
        val planetsWithLongitude = parsed.grahas.count { it.fullLongitude != null || it.degreeInSign != null }
        val totalGrahas = parsed.grahas.size
        val lonStatus = when {
            totalGrahas == 0 || planetsWithLongitude == 0 -> RegistryValidationStatus.MISSING_DATA
            planetsWithLongitude < totalGrahas -> RegistryValidationStatus.MISSING_DATA
            else -> RegistryValidationStatus.AVAILABLE_VERIFIED
        }
        list.add(
            AstrologyDataFieldRecord(
                id = "sidereal_planetary_longitudes",
                domain = AstrologyDataDomain.PLANETARY_LONGITUDE,
                fieldName = "Sidereal Planetary Longitudes (Graha Sphuta)",
                dataType = "List<GrahaPosition> (fullLongitude: Double?, degreeInSign: Double?)",
                astrologyTradition = "Parashari Vedic",
                calculationSource = "Jagannatha Hora REST API (/horoscope)",
                calculationSettings = coreSettings,
                unit = "Degrees (0°–360° & 0°–30° DMS)",
                validationStatus = lonStatus,
                lastUpdatedTimestamp = evaluatedAtIso,
                dependencies = listOf("birth_coordinates_time", "ayanamsa_and_panchanga"),
                rawValueSummary = if (planetsWithLongitude > 0) {
                    "$planetsWithLongitude/$totalGrahas bodies with numeric longitude · Lagna ${parsed.lagnaRasi.sanskritName} ${parsed.lagnaDegreeFormatted}"
                } else null,
                destination = RegistryDestinationTarget.GRAHAS_EPHEMERIS
            )
        )

        list.add(
            AstrologyDataFieldRecord(
                id = "tropical_vs_sidereal_longitudes",
                domain = AstrologyDataDomain.PLANETARY_LONGITUDE,
                fieldName = "Tropical vs Sidereal Zodiac Conversion",
                dataType = "List<SiderealTropicalPlanetComparison>",
                astrologyTradition = "Western / Hellenistic vs Parashari",
                calculationSource = "SpecialistPhaseTwoEngine.computeGlobalWesternHellenisticTajika",
                calculationSettings = "Tropical = Sidereal + Ayanamsa (${westernTajika.ayanamsaFormatted})",
                unit = "Degrees (0°–360°)",
                validationStatus = if (tropicalShifts.isNotEmpty()) {
                    RegistryValidationStatus.CONFLICTING_SOURCES
                } else if (planetsWithLongitude > 0) {
                    RegistryValidationStatus.AVAILABLE_VERIFIED
                } else {
                    RegistryValidationStatus.MISSING_DATA
                },
                lastUpdatedTimestamp = evaluatedAtIso,
                dependencies = listOf("sidereal_planetary_longitudes", "ayanamsa_and_panchanga"),
                rawValueSummary = if (westernTajika.planetComparisons.isNotEmpty()) {
                    "${westernTajika.planetComparisons.size} bodies converted · ${tropicalShifts.size} sign-boundary shifts across ${westernTajika.ayanamsaFormatted} Ayanamsa"
                } else null,
                conflictDetail = if (tropicalShifts.isNotEmpty()) {
                    SourceConflictDetail(
                        sourceALabel = "Parashari Sidereal (Lahiri)",
                        sourceAValue = "${parsed.lagnaRasi.sanskritName} Lagna · ${parsed.grahas.take(3).joinToString(", ") { "${it.name} in ${it.rasi.sanskritName}" }}",
                        sourceBLabel = "Western Tropical (+${westernTajika.ayanamsaFormatted})",
                        sourceBValue = tropicalShifts.take(3).joinToString(" | "),
                        resolutionNote = "Expected cross-tradition frame divergence (Sidereal vs Tropical); neither coordinate frame overwrites the other."
                    )
                } else null,
                destination = RegistryDestinationTarget.PRECISION_LAB
            )
        )

        list.add(
            AstrologyDataFieldRecord(
                id = "planetary_velocity_and_declination",
                domain = AstrologyDataDomain.PLANETARY_LONGITUDE,
                fieldName = "True Geocentric Velocity (°/day), Latitude & Declination",
                dataType = "Nullable<EphemerisKinematics>",
                astrologyTradition = "Multi-Tradition Core",
                calculationSource = "Unimplemented in Current Engine",
                calculationSettings = "Requires Swiss Ephemeris / JPL DE kinematic vectors",
                unit = "°/day · °Lat · °Dec",
                validationStatus = RegistryValidationStatus.UNSUPPORTED_CALCULATION,
                lastUpdatedTimestamp = evaluatedAtIso,
                dependencies = listOf("birth_coordinates_time"),
                rawValueSummary = null,
                destination = RegistryDestinationTarget.DATA_COVERAGE
            )
        )

        // 3. SIGN & HOUSE PLACEMENTS
        list.add(
            AstrologyDataFieldRecord(
                id = "sign_and_whole_sign_houses",
                domain = AstrologyDataDomain.SIGN_HOUSE_PLACEMENTS,
                fieldName = "Rasi Sign & Whole-Sign House Placements (D-1)",
                dataType = "Map<Int, List<GrahaPosition>> (Houses 1..12)",
                astrologyTradition = "Parashari Vedic",
                calculationSource = "Jagannatha Hora REST API (/horoscope)",
                calculationSettings = "Whole-Sign Bhava from Sidereal Lagna (${parsed.lagnaRasi.sanskritName})",
                unit = "Rasi (1–12) · Bhava (1–12)",
                validationStatus = if (parsed.grahas.isNotEmpty()) RegistryValidationStatus.AVAILABLE_VERIFIED else RegistryValidationStatus.MISSING_DATA,
                lastUpdatedTimestamp = evaluatedAtIso,
                dependencies = listOf("sidereal_planetary_longitudes"),
                rawValueSummary = if (parsed.grahas.isNotEmpty()) {
                    "Lagna H1: ${parsed.lagnaRasi.sanskritName} (${parsed.lagnaRasi.englishName}) · ${parsed.rasiHouseMap.count { it.value.isNotEmpty() }} occupied houses across ${parsed.grahas.size} bodies"
                } else null,
                destination = RegistryDestinationTarget.KUNDALI_WORKSPACE
            )
        )

        list.add(
            AstrologyDataFieldRecord(
                id = "kp_cuspal_house_placements",
                domain = AstrologyDataDomain.SIGN_HOUSE_PLACEMENTS,
                fieldName = "KP Placidus House Cusps & Cross-System House Comparison",
                dataType = "List<KpCuspItem> (12 Cusps)",
                astrologyTradition = "KP System vs Parashari Whole-Sign",
                calculationSource = "GlobalAstrologySuiteEngine.computeKpCuspalMatrix",
                calculationSettings = "Local Placidus cusp approximation from Lagna longitude & latitude",
                unit = "Cusp DMS · Sign/Star/Sub/Sub-Sub Lords",
                validationStatus = when {
                    kpCusps.size < 12 -> RegistryValidationStatus.MISSING_DATA
                    kpHouseDiffs.isNotEmpty() -> RegistryValidationStatus.CONFLICTING_SOURCES
                    else -> RegistryValidationStatus.AVAILABLE_UNVERIFIED
                },
                lastUpdatedTimestamp = evaluatedAtIso,
                dependencies = listOf("sidereal_planetary_longitudes", "birth_coordinates_time"),
                rawValueSummary = if (kpCusps.isNotEmpty()) {
                    "12 KP Cusps computed · 1st Cusp Sub-Lord: ${kpCusps.first().subLord} · ${kpHouseDiffs.size} house-boundary shifts vs Whole-Sign"
                } else null,
                conflictDetail = if (kpHouseDiffs.isNotEmpty()) {
                    SourceConflictDetail(
                        sourceALabel = "Parashari Whole-Sign Bhava",
                        sourceAValue = "Equal 30° sign-aligned houses from ${parsed.lagnaRasi.sanskritName}",
                        sourceBLabel = "KP Placidus Approximation (GlobalAstrologySuiteEngine)",
                        sourceBValue = kpHouseDiffs.take(4).joinToString(" | "),
                        resolutionNote = "Whole-Sign and Placidus house cusps naturally shift placements near cusp boundaries; note KP cusps here are local approximations, not topocentric Swiss Ephemeris cusps."
                    )
                } else null,
                destination = RegistryDestinationTarget.GRAHAS_EPHEMERIS
            )
        )

        // 4. NAKSHATRA & PADA
        val withNakshatra = parsed.grahas.count { isPresentText(it.nakshatra) }
        val withPada = parsed.grahas.count { it.pada != null }
        val moon = parsed.grahas.firstOrNull { it.id.equals("moon", ignoreCase = true) || it.name.equals("Moon", ignoreCase = true) }
        list.add(
            AstrologyDataFieldRecord(
                id = "nakshatra_pada_sublord",
                domain = AstrologyDataDomain.NAKSHATRA_PADA,
                fieldName = "27-Nakshatra, Pada (1–4) & KP Star/Sub-Lord",
                dataType = "String (Nakshatra) · Int? (Pada 1..4) · String (Sub-Lord)",
                astrologyTradition = "Parashari Vedic & KP System",
                calculationSource = "Jagannatha Hora REST API + VedicShastraEngine.computeKpSubLord",
                calculationSettings = "27 Lunar Mansions (13°20' each, 3°20' per Pada, 120-yr Vimshottari sub-divisions)",
                unit = "Nakshatra (1–27) · Pada (1–4)",
                validationStatus = if (withNakshatra == totalGrahas && withPada > 0 && totalGrahas > 0) {
                    RegistryValidationStatus.AVAILABLE_VERIFIED
                } else {
                    RegistryValidationStatus.MISSING_DATA
                },
                lastUpdatedTimestamp = evaluatedAtIso,
                dependencies = listOf("sidereal_planetary_longitudes"),
                rawValueSummary = if (withNakshatra > 0) {
                    "Janma Nakshatra: ${moon?.nakshatra ?: parsed.panchanga.nakshatra} (Pada ${moon?.pada?.toString() ?: "Unavailable"}) · $withNakshatra/$totalGrahas stars, $withPada/$totalGrahas padas"
                } else null,
                destination = RegistryDestinationTarget.GRAHAS_EPHEMERIS
            )
        )

        // 5. PLANETARY DIGNITY
        val withDignity = parsed.grahas.count { isPresentText(it.dignity) }
        val vargottamaList = parsed.grahas.filter { shastra.planetMetrics[it.id]?.isVargottama == true }.map { it.name }
        list.add(
            AstrologyDataFieldRecord(
                id = "essential_dignity_and_avastha",
                domain = AstrologyDataDomain.PLANETARY_DIGNITY,
                fieldName = "Essential Dignity, Avastha, Vargottama & Pushkara Navamsa",
                dataType = "Map<String, PlanetProfessionalMetrics>",
                astrologyTradition = "Parashari Vedic",
                calculationSource = "Jagannatha Hora REST API + VedicShastraEngine.analyzeHoroscope",
                calculationSettings = "Classical Exaltation/Moolatrikona/Own/Friend/Enemy & Baladi/Jagradadi Avasthas",
                unit = "Categorical Dignity & State Flags",
                validationStatus = if (withDignity > 0 && shastra.planetMetrics.isNotEmpty()) {
                    RegistryValidationStatus.AVAILABLE_VERIFIED
                } else {
                    RegistryValidationStatus.MISSING_DATA
                },
                lastUpdatedTimestamp = evaluatedAtIso,
                dependencies = listOf("sidereal_planetary_longitudes", "sign_and_whole_sign_houses", "divisional_charts_shodashavarga"),
                rawValueSummary = if (withDignity > 0) {
                    "$withDignity/$totalGrahas dignity records · Vargottama: ${if (vargottamaList.isEmpty()) "None" else vargottamaList.joinToString(", ")}"
                } else null,
                interpretedSummary = "Functional Benefics (${parsed.lagnaRasi.sanskritName}): ${laghuParashari.functionalBenefics.joinToString(", ")} · Malefics: ${laghuParashari.functionalMalefics.joinToString(", ")}",
                destination = RegistryDestinationTarget.LIFE_INSIGHTS_PLANETS
            )
        )

        // 6. ASPECTS
        list.add(
            AstrologyDataFieldRecord(
                id = "sphuta_drishti_aspects",
                domain = AstrologyDataDomain.ASPECTS,
                fieldName = "Parashari Sphuta Drishti (Virupa Aspects), Jaimini Rasi Drishti & Tajika Orbs",
                dataType = "List<SphutaDrishtiEntry> + Rasi Drishti + List<TajikaYogaEntry>",
                astrologyTradition = "Parashari, Jaimini & Tajika",
                calculationSource = "SpecialistPhaseOneEngine.computeSudarshanaAndDrishti + DeepGlobalShastraEngine + SpecialistPhaseTwoEngine",
                calculationSettings = "BPHS Continuous Virupa Aspect Curve (0–60) + Sign Aspects + Deeptamsa Orbs",
                unit = "Virupas (0–60) & Angular Orb (°)",
                validationStatus = if (sudarshanaDrishti.topSphutaDrishtis.isNotEmpty()) {
                    RegistryValidationStatus.AVAILABLE_VERIFIED
                } else {
                    RegistryValidationStatus.MISSING_DATA
                },
                lastUpdatedTimestamp = evaluatedAtIso,
                dependencies = listOf("sidereal_planetary_longitudes", "sign_and_whole_sign_houses"),
                rawValueSummary = if (sudarshanaDrishti.topSphutaDrishtis.isNotEmpty()) {
                    "${sudarshanaDrishti.topSphutaDrishtis.size} Parashari Virupa aspects · ${westernTajika.tajikaYogas.size} Tajika orb configurations · Lagna Rasi Drishti: ${jaiminiChara.rasiDrishtiOnLagna}"
                } else null,
                destination = RegistryDestinationTarget.PRECISION_LAB
            )
        )

        // 7. CONJUNCTIONS
        val closeConjCount = conjunctions.count { it.isExactCloseConjunction }
        list.add(
            AstrologyDataFieldRecord(
                id = "planetary_conjunctions_yuddha",
                domain = AstrologyDataDomain.CONJUNCTIONS,
                fieldName = "Same-Sign Conjunctions (Yuti) & Planetary War (Graha Yuddha)",
                dataType = "List<PlanetaryConjunctionItem> + GrahaYuddhaReport",
                astrologyTradition = "Parashari Vedic & Multi-Tradition",
                calculationSource = "AstrologyDataRegistry.computeConjunctions + SpecialistPhaseOneEngine.computeSudarshanaAndDrishti",
                calculationSettings = "Co-occupancy in D-1 Rasi; close orb <=6°, Graha Yuddha <=1° among star-planets",
                unit = "Angular Orb (°) / Boolean War Flag",
                validationStatus = if (parsed.grahas.isNotEmpty()) RegistryValidationStatus.AVAILABLE_VERIFIED else RegistryValidationStatus.MISSING_DATA,
                lastUpdatedTimestamp = evaluatedAtIso,
                dependencies = listOf("sidereal_planetary_longitudes", "sign_and_whole_sign_houses"),
                rawValueSummary = if (parsed.grahas.isNotEmpty()) {
                    "${conjunctions.size} same-sign pairs ($closeConjCount within 6°) · Graha Yuddha: ${if (sudarshanaDrishti.grahaYuddha.isWarActive) "${sudarshanaDrishti.grahaYuddha.planetA} vs ${sudarshanaDrishti.grahaYuddha.planetB}" else "None active"}"
                } else null,
                destination = RegistryDestinationTarget.GRAHAS_EPHEMERIS
            )
        )

        // 8. RETROGRADE & COMBUSTION
        val combustConflicts = retroCombustAudit.filter { it.hasCombustionConflict }
        val retroNames = parsed.grahas.filter { it.isRetrograde }.map { it.name }
        val combustNames = parsed.grahas.filter { it.isCombust }.map { it.name }
        list.add(
            AstrologyDataFieldRecord(
                id = "retrograde_and_combustion",
                domain = AstrologyDataDomain.RETROGRADE_COMBUSTION,
                fieldName = "Retrograde (Vakri) & Combustion (Asta) Status",
                dataType = "List<RetrogradeCombustionAuditItem> (Boolean flags + Sun separation °)",
                astrologyTradition = "Parashari Vedic",
                calculationSource = "Jagannatha Hora REST API vs Surya Siddhanta Solar Orb Check",
                calculationSettings = "API isRetrograde/isCombust flags cross-checked against Sun longitude separation orbs",
                unit = "Boolean Flag · Solar Separation (°)",
                validationStatus = when {
                    parsed.grahas.isEmpty() -> RegistryValidationStatus.MISSING_DATA
                    combustConflicts.isNotEmpty() -> RegistryValidationStatus.CONFLICTING_SOURCES
                    else -> RegistryValidationStatus.AVAILABLE_VERIFIED
                },
                lastUpdatedTimestamp = evaluatedAtIso,
                dependencies = listOf("sidereal_planetary_longitudes"),
                rawValueSummary = if (parsed.grahas.isNotEmpty()) {
                    "Retrograde: ${if (retroNames.isEmpty()) "None" else retroNames.joinToString(", ")} · API Combust: ${if (combustNames.isEmpty()) "None" else combustNames.joinToString(", ")}"
                } else null,
                conflictDetail = if (combustConflicts.isNotEmpty()) {
                    SourceConflictDetail(
                        sourceALabel = "Jagannatha Hora API (isCombust flag)",
                        sourceAValue = combustConflicts.joinToString(" | ") { "${it.graha.name}: combust=${it.apiCombustFlag}" },
                        sourceBLabel = "Surya Siddhanta Sun-Longitude Orb Check",
                        sourceBValue = combustConflicts.joinToString(" | ") {
                            "${it.graha.name}: combust=${it.longitudeDerivedCombust} (Δ${String.format(Locale.US, "%.2f°", it.angularDistanceFromSunDeg ?: 0.0)} vs ${it.classicalCombustionOrbDeg?.toInt()}° orb)"
                        },
                        resolutionNote = "API combustion flag differs from classical solar-separation orb. Raw API flag is preserved verbatim alongside computed solar separation."
                    )
                } else null,
                destination = RegistryDestinationTarget.GRAHAS_EPHEMERIS
            )
        )

        // 9. DIVISIONAL CHARTS
        val expectedVargaCount = 16
        val returnedVargaCount = parsed.divisionalCharts.size
        list.add(
            AstrologyDataFieldRecord(
                id = "divisional_charts_shodashavarga",
                domain = AstrologyDataDomain.DIVISIONAL_CHARTS,
                fieldName = "Shodashavarga Divisional Charts (D-1 to D-60)",
                dataType = "List<DivisionalChartData> (${returnedVargaCount} charts parsed)",
                astrologyTradition = "Parashari Vedic",
                calculationSource = "Jagannatha Hora REST API (/horoscope divisional charts)",
                calculationSettings = "Parashari Shodashavarga harmonic divisions from API payload",
                unit = "Sign placements (1–12) per Varga",
                validationStatus = when {
                    returnedVargaCount == 0 -> RegistryValidationStatus.MISSING_DATA
                    navamsaConflicts.isNotEmpty() -> RegistryValidationStatus.CONFLICTING_SOURCES
                    returnedVargaCount < expectedVargaCount -> RegistryValidationStatus.AVAILABLE_VERIFIED
                    else -> RegistryValidationStatus.AVAILABLE_VERIFIED
                },
                lastUpdatedTimestamp = evaluatedAtIso,
                dependencies = listOf("sidereal_planetary_longitudes"),
                rawValueSummary = if (returnedVargaCount > 0) {
                    "$returnedVargaCount divisional charts returned (${parsed.divisionalCharts.take(6).joinToString(", ") { it.code }}${if (returnedVargaCount > 6) "…" else ""}) · D-9 Lagna: ${parsed.navamsaLagnaRasi.sanskritName}"
                } else null,
                conflictDetail = if (navamsaConflicts.isNotEmpty()) {
                    SourceConflictDetail(
                        sourceALabel = "Jagannatha Hora API Navamsa (D-9)",
                        sourceAValue = navamsaConflicts.take(3).joinToString(" | "),
                        sourceBLabel = "Direct Longitude Division (floor(lon / 3.3333°))",
                        sourceBValue = "${navamsaConflicts.size} body(ies) differ near pada boundary",
                        resolutionNote = "Rounding or micro-ayanamsa difference near a 3°20' Navamsa boundary; API D-9 placement is preserved verbatim."
                    )
                } else null,
                destination = RegistryDestinationTarget.VARGA_ATLAS
            )
        )

        // 10. SHADBALA
        list.add(
            AstrologyDataFieldRecord(
                id = "shadbala_local_composite",
                domain = AstrologyDataDomain.SHADBALA,
                fieldName = "Planetary Strength Index (Local Heuristic Composite)",
                dataType = "Map<String, PlanetProfessionalMetrics> (shadbalaRupas: Double, shadbalaPercent: Int)",
                astrologyTradition = "Parashari Vedic",
                calculationSource = "VedicShastraEngine.computePlanetMetrics (Local Heuristic)",
                calculationSettings = "Dignity + Digbala + Retrograde + Vargottama composite (68%–165% range)",
                unit = "Rupas (approx.) & %",
                validationStatus = if (shastra.planetMetrics.isNotEmpty()) {
                    RegistryValidationStatus.AVAILABLE_UNVERIFIED
                } else {
                    RegistryValidationStatus.MISSING_DATA
                },
                lastUpdatedTimestamp = evaluatedAtIso,
                dependencies = listOf("essential_dignity_and_avastha", "retrograde_and_combustion"),
                rawValueSummary = if (shastra.planetMetrics.isNotEmpty()) {
                    val top = shastra.planetMetrics.entries.maxByOrNull { it.value.shadbalaPercent }
                    val low = shastra.planetMetrics.entries.minByOrNull { it.value.shadbalaPercent }
                    "Approximate composite for ${shastra.planetMetrics.size} bodies · Peak: ${top?.key?.replaceFirstChar { it.uppercase() }} (${top?.value?.shadbalaPercent}%) · Lowest: ${low?.key?.replaceFirstChar { it.uppercase() }} (${low?.value?.shadbalaPercent}%)"
                } else null,
                destination = RegistryDestinationTarget.GRAHAS_EPHEMERIS
            )
        )

        list.add(
            AstrologyDataFieldRecord(
                id = "shadbala_classical_sixfold",
                domain = AstrologyDataDomain.SHADBALA,
                fieldName = "Classical 6-Fold Parashari Shadbala (Sthana, Dig, Kala, Cheshta, Naisargika, Drik)",
                dataType = "Nullable<SixFoldShadbalaMatrix>",
                astrologyTradition = "Parashari Vedic (BPHS Ch. 27)",
                calculationSource = "Unimplemented in Current Engine",
                calculationSettings = "Requires declination, ayana, tribhaaga, cheshta velocity & full drik matrix",
                unit = "Virupas / Shashtiamsas / Rupas",
                validationStatus = RegistryValidationStatus.UNSUPPORTED_CALCULATION,
                lastUpdatedTimestamp = evaluatedAtIso,
                dependencies = listOf("sidereal_planetary_longitudes", "planetary_velocity_and_declination", "local_sunrise_sunset"),
                rawValueSummary = null,
                destination = RegistryDestinationTarget.DATA_COVERAGE
            )
        )

        // 11. BHAVABALA (HONESTLY UNSUPPORTED — NEVER FABRICATED OR COERCED TO 0)
        list.add(
            AstrologyDataFieldRecord(
                id = "bhavabala_classical_matrix",
                domain = AstrologyDataDomain.BHAVABALA,
                fieldName = "Bhavabala (Bhavadhipati, Bhavadigbala & Bhavadrishti Bala)",
                dataType = "Nullable<BhavabalaHouseMatrix> (12 Houses)",
                astrologyTradition = "Parashari Vedic (BPHS Ch. 27)",
                calculationSource = "Unimplemented in Current Engine",
                calculationSettings = "Requires classical 6-fold Shadbala of house lords + Bhava Sandhi cusps + Drishti Virupas",
                unit = "Rupas / Virupas",
                validationStatus = RegistryValidationStatus.UNSUPPORTED_CALCULATION,
                lastUpdatedTimestamp = evaluatedAtIso,
                dependencies = listOf("shadbala_classical_sixfold", "sphuta_drishti_aspects", "sign_and_whole_sign_houses"),
                rawValueSummary = null,
                destination = RegistryDestinationTarget.DATA_COVERAGE
            )
        )

        // 12. ASHTAKAVARGA
        val savSum = shastra.ashtakavarga.totalBindus
        val savConflict = hasApiSavChakra && savSum != 337
        list.add(
            AstrologyDataFieldRecord(
                id = "sarvashtakavarga_bindus",
                domain = AstrologyDataDomain.ASHTAKAVARGA,
                fieldName = "Sarvashtakavarga (SAV) 12-House Bindu Matrix",
                dataType = "SarvashtakavargaSummary (12 HouseBinduItem + Purushartha Totals)",
                astrologyTradition = "Parashari Vedic",
                calculationSource = if (hasApiSavChakra) {
                    "Jagannatha Hora REST API (sarvashtakavarga_chakra)"
                } else {
                    "VedicShastraEngine.computeAshtakavarga (Local Fallback)"
                },
                calculationSettings = "7-Planet + Lagna Benefic Points across 12 Signs (Canonical Sum = 337)",
                unit = "Bindus (Rekhas)",
                validationStatus = when {
                    shastra.ashtakavarga.houseBindus.size < 12 -> RegistryValidationStatus.MISSING_DATA
                    savConflict -> RegistryValidationStatus.CONFLICTING_SOURCES
                    hasApiSavChakra -> RegistryValidationStatus.AVAILABLE_VERIFIED
                    else -> RegistryValidationStatus.AVAILABLE_UNVERIFIED
                },
                lastUpdatedTimestamp = evaluatedAtIso,
                dependencies = listOf("sign_and_whole_sign_houses"),
                rawValueSummary = if (shastra.ashtakavarga.houseBindus.size == 12) {
                    "Total $savSum bindus · Dharma ${shastra.ashtakavarga.dharmaTotal} · Artha ${shastra.ashtakavarga.arthaTotal} · Kama ${shastra.ashtakavarga.kamaTotal} · Moksha ${shastra.ashtakavarga.mokshaTotal}"
                } else null,
                conflictDetail = if (savConflict) {
                    SourceConflictDetail(
                        sourceALabel = "API sarvashtakavarga_chakra Parsed Sum",
                        sourceAValue = "$savSum total bindus",
                        sourceBLabel = "Canonical Parashari 7-Planet SAV Invariant",
                        sourceBValue = "337 total bindus",
                        resolutionNote = "Parsed SAV sum differs from standard 337-bindu classical invariant (may include Lagna BAV or partial sign payload)."
                    )
                } else null,
                destination = RegistryDestinationTarget.GRAHAS_EPHEMERIS
            )
        )

        list.add(
            AstrologyDataFieldRecord(
                id = "ashtakavarga_kakshya_shodhana",
                domain = AstrologyDataDomain.ASHTAKAVARGA,
                fieldName = "Ashtakavarga 8-Kakshya Transits & Trikona/Ekadhipatya Shodhana Pinda",
                dataType = "List<KakshyaTransitEntry> + List<AshtakavargaShodhanaRow>",
                astrologyTradition = "Parashari Vedic",
                calculationSource = "SpecialistPhaseTwoEngine.computeSarvatobhadraAndKakshya",
                calculationSettings = "3°45' Kakshya sub-orbits + Trikona/Ekadhipatya reductions (local BAV model)",
                unit = "Bindus (0–8) · Sodya Pinda",
                validationStatus = if (sbcKakshya.shodhanaRows.isNotEmpty()) {
                    RegistryValidationStatus.AVAILABLE_UNVERIFIED
                } else {
                    RegistryValidationStatus.MISSING_DATA
                },
                lastUpdatedTimestamp = evaluatedAtIso,
                dependencies = listOf("sarvashtakavarga_bindus", "gochara_live_transits"),
                rawValueSummary = if (sbcKakshya.shodhanaRows.isNotEmpty()) {
                    "${sbcKakshya.kakshyaTransits.size} Kakshya transit checks · ${sbcKakshya.shodhanaRows.size} planet Shodhana Pinda rows"
                } else null,
                destination = RegistryDestinationTarget.PRECISION_LAB
            )
        )

        // 13. YOGAS
        val yogaCount = shastra.classicalYogas.count { !it.isDosha }
        val doshaCount = shastra.classicalYogas.count { it.isDosha }
        list.add(
            AstrologyDataFieldRecord(
                id = "classical_and_tajika_yogas",
                domain = AstrologyDataDomain.YOGAS,
                fieldName = "Classical Parashari Yogas, Doshas & Tajika 16-Yogas",
                dataType = "List<ClassicalYogaItem> + List<TajikaYogaEntry>",
                astrologyTradition = "Parashari Vedic & Tajika",
                calculationSource = "VedicShastraEngine.analyzeHoroscope + SpecialistPhaseTwoEngine.computeGlobalWesternHellenisticTajika",
                calculationSettings = "Deterministic house/sign/dignity rule evaluation + Deeptamsa orb checks",
                unit = "Rule Matches (Count & Trigger Planets)",
                validationStatus = if (parsed.grahas.isNotEmpty()) RegistryValidationStatus.AVAILABLE_VERIFIED else RegistryValidationStatus.MISSING_DATA,
                lastUpdatedTimestamp = evaluatedAtIso,
                dependencies = listOf("sign_and_whole_sign_houses", "essential_dignity_and_avastha", "sphuta_drishti_aspects"),
                rawValueSummary = if (parsed.grahas.isNotEmpty()) {
                    "$yogaCount classical Yogas · $doshaCount Dosha flags · ${westernTajika.tajikaYogas.size} Tajika orb configurations"
                } else null,
                interpretedSummary = shastra.classicalYogas.take(2).joinToString(" | ") { "${it.name}: ${it.effectSummary}" }.ifBlank { null },
                destination = RegistryDestinationTarget.LIFE_INSIGHTS_YOGAS
            )
        )

        // 14. DASHA PERIODS
        val currentAntar = antardashas.firstOrNull { it.isCurrent } ?: antardashas.firstOrNull()
        val currentPratyantar = pratyantardashas.firstOrNull { it.isCurrent } ?: pratyantardashas.firstOrNull()
        val currentSookshma = sookshmadashas.firstOrNull { it.isCurrent } ?: sookshmadashas.firstOrNull()
        list.add(
            AstrologyDataFieldRecord(
                id = "vimshottari_maha_antardasha",
                domain = AstrologyDataDomain.DASHA_PERIODS,
                fieldName = "Vimshottari Mahadasha (L1) & Antardasha (L2)",
                dataType = "List<DashaPeriod> + List<AntardashaSubPeriod>",
                astrologyTradition = "Parashari Vedic",
                calculationSource = "Jagannatha Hora REST API (Mahadasha) + VedicShastraEngine.computeAntardashas",
                calculationSettings = "120-Year Savana/Solar proportional subdivisions from natal Moon Nakshatra",
                unit = "ISO Dates · Years / Months",
                validationStatus = if (parsed.dashas.isNotEmpty() && currentMaha != null) {
                    RegistryValidationStatus.AVAILABLE_VERIFIED
                } else {
                    RegistryValidationStatus.MISSING_DATA
                },
                lastUpdatedTimestamp = evaluatedAtIso,
                dependencies = listOf("nakshatra_pada_sublord", "birth_coordinates_time"),
                rawValueSummary = if (currentMaha != null) {
                    "Maha: ${currentMaha.lord} (${currentMaha.startDate} – ${currentMaha.endDate}) · Antar: ${currentAntar?.bhuktiLord ?: "Unavailable"}"
                } else null,
                destination = RegistryDestinationTarget.LIFE_INSIGHTS_TIMELINE
            )
        )

        list.add(
            AstrologyDataFieldRecord(
                id = "subordinate_and_alternative_dashas",
                domain = AstrologyDataDomain.DASHA_PERIODS,
                fieldName = "Pratyantardasha (L3), Sookshma (L4), Yogini, Chara, Ashtottari & Kalachakra",
                dataType = "Multi-System Dasha Lists (L3, L4, Yogini, Chara, Ashtottari, Kalachakra)",
                astrologyTradition = "Parashari, Jaimini & Conditional Systems",
                calculationSource = "GlobalAstrologySuiteEngine + DeepGlobalShastraEngine + SpecialistPhaseTwoEngine",
                calculationSettings = "Proportional L3/L4 subdivision; 36-yr Yogini; 108-yr Ashtottari; Savya/Apasavya Kalachakra",
                unit = "ISO Dates · Days / Hours / Years",
                validationStatus = if (pratyantardashas.isNotEmpty() || yoginiDashas.isNotEmpty()) {
                    RegistryValidationStatus.AVAILABLE_VERIFIED
                } else {
                    RegistryValidationStatus.MISSING_DATA
                },
                lastUpdatedTimestamp = evaluatedAtIso,
                dependencies = listOf("vimshottari_maha_antardasha", "nakshatra_pada_sublord"),
                rawValueSummary = if (currentPratyantar != null || yoginiDashas.isNotEmpty()) {
                    "L3: ${currentPratyantar?.pratyantarLord ?: "—"} · L4: ${currentSookshma?.sookshmaLord ?: "—"} · Yogini: ${yoginiDashas.firstOrNull { it.isCurrent }?.yoginiName ?: "—"} · Chara: ${jaiminiChara.charaDashas.firstOrNull { it.isCurrent }?.rasi?.sanskritName ?: "—"}"
                } else null,
                destination = RegistryDestinationTarget.LIFE_INSIGHTS_TIMELINE
            )
        )

        list.add(
            AstrologyDataFieldRecord(
                id = "vimshottari_prana_dasha_l5",
                domain = AstrologyDataDomain.DASHA_PERIODS,
                fieldName = "Vimshottari Prana Dasha (Level 5 Sub-Sub-Sub-Sub Period)",
                dataType = "Nullable<List<PranaDashaPeriod>>",
                astrologyTradition = "Parashari Vedic",
                calculationSource = "Unimplemented in Current Engine",
                calculationSettings = "Requires minute-level L5 subdivision of active Sookshma Dasha",
                unit = "Hours / Minutes",
                validationStatus = RegistryValidationStatus.UNSUPPORTED_CALCULATION,
                lastUpdatedTimestamp = evaluatedAtIso,
                dependencies = listOf("subordinate_and_alternative_dashas"),
                rawValueSummary = null,
                destination = RegistryDestinationTarget.DATA_COVERAGE
            )
        )

        // 15. TRANSITS
        list.add(
            AstrologyDataFieldRecord(
                id = "gochara_live_transits",
                domain = AstrologyDataDomain.TRANSITS,
                fieldName = "Live Gochara Planetary Transits, Vedha, Sade Sati & SBC 28-Star Rays",
                dataType = "GocharaTransitSummary + SarvatobhadraAndKakshyaReport",
                astrologyTradition = "Parashari Vedic (Gochara & SBC)",
                calculationSource = "GlobalAstrologySuiteEngine.computeLiveGochara + SpecialistPhaseTwoEngine (Local Mean-Orbital Approximation)",
                calculationSettings = "Analytical mean orbital propagation from J2000 reference epoch (not Swiss Ephemeris)",
                unit = "Transit Sign · House from Moon/Lagna · SAV Bindus",
                validationStatus = if (gochara.planets.isNotEmpty()) {
                    RegistryValidationStatus.AVAILABLE_UNVERIFIED
                } else {
                    RegistryValidationStatus.MISSING_DATA
                },
                lastUpdatedTimestamp = evaluatedAtIso,
                dependencies = listOf("sign_and_whole_sign_houses", "nakshatra_pada_sublord", "sarvashtakavarga_bindus"),
                rawValueSummary = if (gochara.planets.isNotEmpty()) {
                    "Ref ${gochara.referenceDate} · ${gochara.planets.size} transiting bodies · Sade Sati: ${gochara.sadeSatiStatus} · ${sbcKakshya.sbcVedhaRays.size} SBC rays"
                } else null,
                destination = RegistryDestinationTarget.LIFE_INSIGHTS_TIMELINE
            )
        )

        list.add(
            AstrologyDataFieldRecord(
                id = "swiss_ephemeris_live_transits",
                domain = AstrologyDataDomain.TRANSITS,
                fieldName = "True Ephemeris Real-Time Geocentric Transit Positions (JPL / Swiss Ephemeris)",
                dataType = "Nullable<VerifiedEphemerisTransits>",
                astrologyTradition = "Multi-Tradition Core",
                calculationSource = "Unimplemented in Current Engine",
                calculationSettings = "Requires live backend transit endpoint or embedded Swiss Ephemeris",
                unit = "Arcsecond Sidereal Longitude (° ' \")",
                validationStatus = RegistryValidationStatus.UNSUPPORTED_CALCULATION,
                lastUpdatedTimestamp = evaluatedAtIso,
                dependencies = listOf("birth_coordinates_time"),
                rawValueSummary = null,
                destination = RegistryDestinationTarget.DATA_COVERAGE
            )
        )

        // 16. JAIMINI FACTORS
        val ak = shastra.jaiminiPoints.charaKarakas.firstOrNull { it.code == "AK" }
        list.add(
            AstrologyDataFieldRecord(
                id = "jaimini_karakas_arudhas_argala",
                domain = AstrologyDataDomain.JAIMINI_FACTORS,
                fieldName = "Jaimini 7 Chara Karakas (AK–DK), Arudha/Upapada/Indu Lagna, Argala & Chara Dasha",
                dataType = "JaiminiSpecialPoints + JaiminiArgalaAndDrishtiReport",
                astrologyTradition = "Jaimini Sutras",
                calculationSource = "VedicShastraEngine.analyzeHoroscope + DeepGlobalShastraEngine.computeJaiminiCharaDashaAndArgala",
                calculationSettings = "7-Karaka scheme (Sun–Saturn by sign longitude), Parashara/Jaimini Arudha exception rules",
                unit = "Karaka Rank · Rasi Sign · Argala Houses",
                validationStatus = if (shastra.jaiminiPoints.charaKarakas.size >= 7) {
                    RegistryValidationStatus.AVAILABLE_VERIFIED
                } else {
                    RegistryValidationStatus.MISSING_DATA
                },
                lastUpdatedTimestamp = evaluatedAtIso,
                dependencies = listOf("sidereal_planetary_longitudes", "sign_and_whole_sign_houses", "divisional_charts_shodashavarga"),
                rawValueSummary = if (shastra.jaiminiPoints.charaKarakas.isNotEmpty()) {
                    "AK: ${ak?.grahaName ?: "Unavailable"} (${ak?.degreeFormatted ?: "—"}) · AL: ${shastra.jaiminiPoints.arudhaLagna.sanskritName} · UL: ${shastra.jaiminiPoints.upapadaLagna.sanskritName} · Bhrigu Bindu: ${shastra.jaiminiPoints.bhriguBinduFormatted}"
                } else null,
                destination = RegistryDestinationTarget.GRAHAS_EPHEMERIS
            )
        )

        // Supplementary Multi-Tradition Verified Engines (BNN & Hellenistic)
        list.add(
            AstrologyDataFieldRecord(
                id = "bnn_trines_and_hellenistic_lots",
                domain = AstrologyDataDomain.JAIMINI_FACTORS,
                fieldName = "Bhrigu Nandi Nadi Trinal Circuits, Hellenistic Sect, Profections & 7 Hermetic Lots",
                dataType = "BhriguNandiNadiReport + GlobalWesternHellenisticTajikaReport",
                astrologyTradition = "Bhrigu Nandi Nadi & Hellenistic",
                calculationSource = "SpecialistPhaseThreeEngine.computeBhriguNandiNadi + SpecialistPhaseTwoEngine",
                calculationSettings = "Directional 1-5-9 element trines by degree order; Whole-Sign Annual Profections; Day/Night Lot formulas",
                unit = "Sign Circuits · Hermetic Lot DMS · Profected House",
                validationStatus = if (bnnReport.directionalTrines.isNotEmpty() && westernTajika.hermeticLots.isNotEmpty()) {
                    RegistryValidationStatus.AVAILABLE_VERIFIED
                } else {
                    RegistryValidationStatus.MISSING_DATA
                },
                lastUpdatedTimestamp = evaluatedAtIso,
                dependencies = listOf("sidereal_planetary_longitudes", "sign_and_whole_sign_houses"),
                rawValueSummary = "4 BNN Trines · ${westernTajika.sectTitle} · Profected H${westernTajika.profectedHouseNumber} (${westernTajika.timeLordOfTheYear}) · ${westernTajika.hermeticLots.size} Hermetic Lots",
                destination = RegistryDestinationTarget.PRECISION_LAB
            )
        )

        return list
    }
}
