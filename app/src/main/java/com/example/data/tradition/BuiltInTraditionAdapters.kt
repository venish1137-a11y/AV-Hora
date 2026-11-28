package com.example.data.tradition

import com.example.data.model.AyanamsaSystem
import com.example.data.model.DeepGlobalShastraEngine
import com.example.data.model.GlobalAstrologySuiteEngine
import com.example.data.model.GrahaPosition
import com.example.data.model.ParsedHoroscope
import com.example.data.model.RasiInfo
import com.example.data.model.ShastraRuleAndPredictionEngine
import com.example.data.model.SpecialistPhaseOneEngine
import com.example.data.model.SpecialistPhaseTwoEngine
import com.example.data.model.VedicShastraEngine
import java.time.LocalDate
import java.util.Locale
import kotlin.math.abs
import kotlin.math.floor

/**
 * Extensible Central Registry of independent Astrology Tradition Adapters.
 * Built-in core modules:
 * 1. Vedic Jyotish (Parashari Sidereal Lahiri)
 * 2. Western Tropical Astrology
 * 3. Western Sidereal Astrology (Fagan-Bradley)
 * Independent extension adapters:
 * 4. KP System (Krishnamurti Paddhati)
 * 5. Jaimini Sutras
 * 6. Tajika & Varshaphal
 * Additional future traditions can be plugged in via [registerAdapter].
 */
object AstrologyTraditionRegistry {

    private val adapters = linkedMapOf<String, AstrologyTraditionAdapter>(
        VedicJyotishAdapter.id to VedicJyotishAdapter,
        WesternTropicalAdapter.id to WesternTropicalAdapter,
        WesternSiderealAdapter.id to WesternSiderealAdapter,
        KpSystemAdapter.id to KpSystemAdapter,
        JaiminiSutrasAdapter.id to JaiminiSutrasAdapter,
        TajikaVarshaphalAdapter.id to TajikaVarshaphalAdapter
    )

    fun allAdapters(): List<AstrologyTraditionAdapter> = adapters.values.toList()

    fun coreAdapters(): List<AstrologyTraditionAdapter> =
        adapters.values.filter { it.spec.tier == TraditionTier.CORE_MODULE }

    fun extensionAdapters(): List<AstrologyTraditionAdapter> =
        adapters.values.filter { it.spec.tier == TraditionTier.EXTENSION_ADAPTER }

    fun getById(id: String): AstrologyTraditionAdapter? = adapters[id]

    fun registerAdapter(adapter: AstrologyTraditionAdapter) {
        adapters[adapter.id] = adapter
    }

    fun unregisterAdapter(id: String) {
        // Core modules stay registered; custom test/extension adapters may be removed
        if (id !in setOf(VedicJyotishAdapter.id, WesternTropicalAdapter.id, WesternSiderealAdapter.id)) {
            adapters.remove(id)
        }
    }
}

// =============================================================================
// SHARED PURE MATH HELPERS (NO CROSS-TRADITION DATA MUTATION)
// =============================================================================

private fun normalizeDeg360(deg: Double): Double = ((deg % 360.0) + 360.0) % 360.0

private fun formatDegInSignDms(degInSign: Double): String {
    val norm = ((degInSign % 30.0) + 30.0) % 30.0
    val d = floor(norm).toInt()
    val remMin = (norm - d) * 60.0
    val m = floor(remMin).toInt()
    val s = floor((remMin - m) * 60.0).toInt()
    return String.format(Locale.US, "%02d°%02d'%02d\"", d, m, s)
}

private fun parseDmsOrNull(text: String?): Double? {
    if (text.isNullOrBlank()) return null
    val match = Regex("""(\d+)\s*°\s*(\d+)\s*'(?:\s*(\d+)\s*")?""").find(text) ?: return null
    val d = match.groupValues[1].toDoubleOrNull() ?: return null
    val m = match.groupValues[2].toDoubleOrNull() ?: 0.0
    val s = match.groupValues.getOrNull(3)?.toDoubleOrNull() ?: 0.0
    return d + m / 60.0 + s / 3600.0
}

private fun siderealLonOf(graha: GrahaPosition): Double? =
    graha.fullLongitude ?: graha.degreeInSign?.let { (graha.rasi.number - 1) * 30.0 + it }

private fun siderealLagnaLonOf(parsed: ParsedHoroscope): Double? {
    val degInSign = parseDmsOrNull(parsed.lagnaDegreeFormatted) ?: return null
    return normalizeDeg360((parsed.lagnaRasi.number - 1) * 30.0 + degInSign)
}

private fun shortestArc(lonA: Double, lonB: Double): Double {
    val d = abs(normalizeDeg360(lonA) - normalizeDeg360(lonB))
    return if (d > 180.0) 360.0 - d else d
}

private data class PtolemaicAspectDef(val name: String, val exactAngle: Double, val maxOrb: Double)

private val PTOLEMAIC_ASPECTS = listOf(
    PtolemaicAspectDef("Conjunction (0°)", 0.0, 8.0),
    PtolemaicAspectDef("Sextile (60°)", 60.0, 6.0),
    PtolemaicAspectDef("Square (90°)", 90.0, 7.0),
    PtolemaicAspectDef("Trine (120°)", 120.0, 8.0),
    PtolemaicAspectDef("Opposition (180°)", 180.0, 8.0)
)

private fun computePtolemaicAspects(
    placements: List<TraditionPlanetPlacement>,
    paradigmLabel: String
): List<TraditionEvaluatedAspect> {
    val result = mutableListOf<TraditionEvaluatedAspect>()
    val bodies = placements.filter { it.longitude360 != null }
    for (i in bodies.indices) {
        for (j in i + 1 until bodies.size) {
            val a = bodies[i]
            val b = bodies[j]
            val lonA = a.longitude360 ?: continue
            val lonB = b.longitude360 ?: continue
            val arc = shortestArc(lonA, lonB)
            val matched = PTOLEMAIC_ASPECTS.minByOrNull { abs(arc - it.exactAngle) }
            if (matched != null) {
                val orb = abs(arc - matched.exactAngle)
                if (orb <= matched.maxOrb) {
                    result.add(
                        TraditionEvaluatedAspect(
                            fromPlanet = a.traditionPlanetName,
                            toPlanet = b.traditionPlanetName,
                            aspectName = matched.name,
                            exactAngleDeg = arc,
                            strengthOrOrbLabel = String.format(Locale.US, "Orb %.2f° (max %.0f°)", orb, matched.maxOrb),
                            paradigm = paradigmLabel
                        )
                    )
                }
            }
        }
    }
    return result.sortedBy { it.exactAngleDeg ?: 999.0 }
}

private val WESTERN_TRADITIONAL_RULERS = mapOf(
    1 to "Mars", 2 to "Venus", 3 to "Mercury", 4 to "Moon",
    5 to "Sun", 6 to "Mercury", 7 to "Venus", 8 to "Mars / Pluto",
    9 to "Jupiter", 10 to "Saturn", 11 to "Saturn / Uranus", 12 to "Jupiter / Neptune"
)

private val WESTERN_SIGN_ELEMENTS = mapOf(
    1 to "Fire", 5 to "Fire", 9 to "Fire",
    2 to "Earth", 6 to "Earth", 10 to "Earth",
    3 to "Air", 7 to "Air", 11 to "Air",
    4 to "Water", 8 to "Water", 12 to "Water"
)

private val WESTERN_SIGN_MODALITIES = mapOf(
    1 to "Cardinal", 4 to "Cardinal", 7 to "Cardinal", 10 to "Cardinal",
    2 to "Fixed", 5 to "Fixed", 8 to "Fixed", 11 to "Fixed",
    3 to "Mutable", 6 to "Mutable", 9 to "Mutable", 12 to "Mutable"
)

private val NAVAGRAHA_IDS = setOf("sun", "moon", "mars", "mercury", "jupiter", "venus", "saturn", "rahu", "ketu")

// =============================================================================
// 1. CORE MODULE: VEDIC JYOTISH (PARASHARI SIDEREAL LAHIRI)
// =============================================================================

object VedicJyotishAdapter : AstrologyTraditionAdapter {
    override val id: String = "vedic_jyotish"

    override val spec: AstrologyTraditionSpec = AstrologyTraditionSpec(
        id = id,
        displayName = "Vedic Jyotish (Parashari)",
        nativeOrClassicalTitle = "पाराशरी वैदिक ज्योतिष",
        tier = TraditionTier.CORE_MODULE,
        summary = "Classical Indian sidereal astrology anchored to Chitrapaksha (Lahiri) Ayanamsa, Whole-Sign Rasi houses, Navagrahas, Shodashavarga divisional charts, and Nakshatra-based Vimshottari Dasha.",
        calculationConfiguration = TraditionCalculationConfig(
            coordinateFrame = "Geocentric Sidereal Ecliptic (Nirayana)",
            referencePlane = "Fixed-Star Ecliptic (Spica / Chitra at 180°)",
            nodeType = "Mean/True Rahu & Ketu as returned by Jagannatha Hora API",
            dayBoundaryRule = "Local Sunrise-to-Sunrise (Vedic Vara & Panchanga)",
            defaultOrbPhilosophy = "Sign-to-Sign + BPHS Continuous Sphuta Drishti (0–60 Virupas)",
            primaryEngineSource = "Jagannatha Hora REST API (/horoscope) + VedicShastraEngine"
        ),
        zodiacSettings = TraditionZodiacSettings(
            zodiacType = "Sidereal (Nirayana)",
            ayanamsaName = "True Chitrapaksha (Lahiri)",
            offsetFromLahiriDeg = 0.0,
            signNomenclature = "Sanskrit Rasi (Mesha through Meena)"
        ),
        houseSystem = TraditionHouseSystemSpec(
            systemName = "Whole-Sign Rasi Bhava",
            cuspMethod = "Entire Ascendant sign (0°–30°) constitutes House 1 (Tanu Bhava)",
            status = TraditionCalculationStatus.VERIFIED,
            notes = "Matches BPHS Rasi-Bhava correspondence; Sripati Bhava Chalit cusps are not computed."
        ),
        planetaryDefinitions = listOf(
            TraditionPlanetDefinition("sun", "Surya (Sun)", "☉", "Atma / Soul & Authority", true),
            TraditionPlanetDefinition("moon", "Chandra (Moon)", "☽", "Manas / Mind & Dasha Seed", true),
            TraditionPlanetDefinition("mars", "Mangala (Mars)", "♂", "Bhumi / Drive & Courage", true),
            TraditionPlanetDefinition("mercury", "Budha (Mercury)", "☿", "Buddhi / Speech & Intellect", true),
            TraditionPlanetDefinition("jupiter", "Guru (Jupiter)", "♃", "Jeeva / Wisdom & Dharma", true),
            TraditionPlanetDefinition("venus", "Shukra (Venus)", "♀", "Kalatra / Harmony & Art", true),
            TraditionPlanetDefinition("saturn", "Shani (Saturn)", "♄", "Ayu / Discipline & Karma", true),
            TraditionPlanetDefinition("rahu", "Rahu (North Node)", "☊", "Chhaya Graha / Material Amplification", true),
            TraditionPlanetDefinition("ketu", "Ketu (South Node)", "☋", "Chhaya Graha / Detachment & Moksha", true)
        ),
        aspectRules = TraditionAspectRuleSpec(
            paradigmName = "Parashari Graha Drishti (Planetary Aspects)",
            supportedAspects = listOf(
                "All Grahas: 7th House (180° Full Aspect)",
                "Mars (Mangala): 4th & 8th Special Aspects",
                "Jupiter (Guru): 5th & 9th Special Aspects",
                "Saturn (Shani): 3rd & 10th Special Aspects",
                "Continuous BPHS Sphuta Drishti (0–60 Virupas)"
            ),
            orbPolicy = "Full-sign planetary aspect plus continuous BPHS Virupa curve",
            signBasedOrDegreeBased = "Whole-Sign + Continuous Longitude Virupas"
        ),
        chartStructures = listOf(
            TraditionChartStructureSpec("D-1", "Rasi Chart", "Root physical manifestation & house lordships", TraditionCalculationStatus.VERIFIED),
            TraditionChartStructureSpec("D-9", "Navamsa Chart", "Dharma, marriage & planetary maturity", TraditionCalculationStatus.VERIFIED),
            TraditionChartStructureSpec("D-10", "Dasamsa Chart", "Career, karma & public standing", TraditionCalculationStatus.VERIFIED),
            TraditionChartStructureSpec("D-2..D-60", "Shodashavarga Suite", "16 Parashari harmonic divisions from API", TraditionCalculationStatus.VERIFIED)
        ),
        timingTechniques = listOf(
            TraditionTimingTechniqueSpec("vimshottari_l1_l4", "Vimshottari Dasha (L1–L4)", "Nakshatra Dasha", "120-year lunar-mansion planetary period hierarchy (Maha/Antar/Pratyantar/Sookshma)", TraditionCalculationStatus.VERIFIED),
            TraditionTimingTechniqueSpec("yogini_dasha", "Yogini Dasha (36-Year)", "Nakshatra Dasha", "8-Yogini cyclical planetary periods", TraditionCalculationStatus.VERIFIED),
            TraditionTimingTechniqueSpec("gochara_transits", "Gochara Planetary Transits", "Sidereal Transit", "Transits counted from Natal Moon & Lagna with Vedha", TraditionCalculationStatus.LOCAL_APPROXIMATION),
            TraditionTimingTechniqueSpec("prana_dasha_l5", "Prana Dasha (Level 5)", "Nakshatra Dasha", "Minute-level 5th Vimshottari sub-period", TraditionCalculationStatus.UNSUPPORTED)
        ),
        interpretativeRules = TraditionInterpretativeRuleSpec(
            primaryFramework = "Brihat Parashara Hora Shastra & Laghu Parashari Functional Lordship",
            dignityModel = "Uchcha (Exalted), Moolatrikona, Swakshetra, Mitra/Sama/Shatru, Neecha + Avastha & Vargottama",
            houseSignificationMethod = "Kendra (1/4/7/10), Trikona (1/5/9), Upachaya (3/6/10/11), Dusthana (6/8/12), Maraka (2/7)",
            synthesisGuardrail = "Functional benefics/malefics depend strictly on Sidereal Lagna and must never be transferred to Western Tropical signs."
        ),
        sourceReferences = listOf(
            "Brihat Parashara Hora Shastra (BPHS)",
            "Laghu Parashari (Ududaya Pradeep)",
            "Phaladeepika (Mantreswara)",
            "Saravali (Kalyana Varma)"
        ),
        validationRequirements = listOf(
            TraditionValidationRequirement("Sidereal Lahiri Ephemeris Longitudes", TraditionCalculationStatus.VERIFIED, "Supplied directly by Jagannatha Hora REST API."),
            TraditionValidationRequirement("Classical 6-Fold Parashari Shadbala", TraditionCalculationStatus.UNSUPPORTED, "Current engine provides local heuristic strength index only."),
            TraditionValidationRequirement("Classical Bhavabala (House Strength)", TraditionCalculationStatus.UNSUPPORTED, "Bhavadhipati, Bhavadigbala & Bhavadrishti Bala are not implemented.")
        )
    )

    override fun evaluate(parsed: ParsedHoroscope): TraditionChartSnapshot {
        val shastra = VedicShastraEngine.analyzeHoroscope(parsed)
        val lp = ShastraRuleAndPredictionEngine.computeLaghuParashariRules(parsed.lagnaRasi)
        val drishti = SpecialistPhaseOneEngine.computeSudarshanaAndDrishti(parsed)
        val gochara = GlobalAstrologySuiteEngine.computeLiveGochara(parsed)
        val yogini = GlobalAstrologySuiteEngine.computeYoginiDashas(parsed)

        val vedicBodies = parsed.grahas.filter { it.id.lowercase() in NAVAGRAHA_IDS }
            .ifEmpty { parsed.grahas }

        val placements = vedicBodies.map { g ->
            val lon = siderealLonOf(g)
            TraditionPlanetPlacement(
                planetId = g.id.lowercase(),
                traditionPlanetName = "${g.sanskritName} (${g.name})",
                symbol = g.symbol,
                longitude360 = lon,
                signIndex1To12 = g.rasi.number,
                signName = g.rasi.sanskritName,
                formattedDegreeInSign = g.formattedDegree.ifBlank { lon?.let { formatDegInSignDms(it) } ?: "Unavailable" },
                houseNumber = g.house,
                houseSystemLabel = "Whole-Sign Rasi Bhava",
                motionOrDignityNote = listOfNotNull(
                    g.dignity.takeIf { it.isNotBlank() },
                    if (g.isRetrograde) "Vakri (R)" else null,
                    if (g.isCombust) "Asta (Combust)" else null
                ).joinToString(" · ").ifBlank { "Standard" },
                status = if (lon != null) TraditionCalculationStatus.VERIFIED else TraditionCalculationStatus.MISSING_DATA
            )
        }

        val cusps = (1..12).map { h ->
            val rasiNum = ((parsed.lagnaRasi.number - 1 + (h - 1)).mod(12)) + 1
            val rasi = RasiInfo.fromNumber(rasiNum)
            TraditionHouseCusp(
                houseNumber = h,
                signName = rasi.sanskritName,
                cuspDegreeFormatted = "00°00'–30°00' (Whole Sign)",
                lordOrSignificator = rasi.lord,
                status = TraditionCalculationStatus.VERIFIED
            )
        }

        val aspects = drishti.topSphutaDrishtis.take(10).map { d ->
            TraditionEvaluatedAspect(
                fromPlanet = d.aspectingGraha,
                toPlanet = d.targetGraha,
                aspectName = d.aspectTypeLabel,
                exactAngleDeg = d.angularSeparationDeg,
                strengthOrOrbLabel = String.format(Locale.US, "%.1f/60 Virupas", d.virupas),
                paradigm = "Parashari Sphuta Drishti"
            )
        }

        val currentMaha = parsed.dashas.firstOrNull { it.isCurrent } ?: parsed.dashas.firstOrNull()
        val antars = currentMaha?.let { VedicShastraEngine.computeAntardashas(it) }.orEmpty()
        val currentAntar = antars.firstOrNull { it.isCurrent } ?: antars.firstOrNull()
        val currentYogini = yogini.firstOrNull { it.isCurrent }

        val timings = listOf(
            TraditionEvaluatedTiming(
                techniqueId = "vimshottari_l1_l4",
                techniqueName = "Vimshottari Mahadasha / Antardasha",
                category = "Nakshatra Dasha",
                activePeriodLabel = currentMaha?.let { m -> "${m.lord} MD / ${currentAntar?.bhuktiLord ?: "—"} AD" },
                dateRangeLabel = currentAntar?.let { "${it.startDate} – ${it.endDate}" } ?: currentMaha?.let { "${it.startDate} – ${it.endDate}" },
                status = if (currentMaha != null) TraditionCalculationStatus.VERIFIED else TraditionCalculationStatus.MISSING_DATA,
                note = "120-year Parashari Nakshatra timeline anchored to Sidereal Moon."
            ),
            TraditionEvaluatedTiming(
                techniqueId = "yogini_dasha",
                techniqueName = "Yogini Dasha (36-Year)",
                category = "Nakshatra Dasha",
                activePeriodLabel = currentYogini?.let { "${it.yoginiName} (${it.planetaryLord})" },
                dateRangeLabel = currentYogini?.let { "${it.startDate} – ${it.endDate}" },
                status = if (currentYogini != null) TraditionCalculationStatus.VERIFIED else TraditionCalculationStatus.MISSING_DATA,
                note = "Classical 8-Yogini cyclical progression."
            ),
            TraditionEvaluatedTiming(
                techniqueId = "gochara_transits",
                techniqueName = "Gochara Transits & Sade Sati",
                category = "Sidereal Transit",
                activePeriodLabel = gochara.sadeSatiStatus,
                dateRangeLabel = "Ref ${gochara.referenceDate}",
                status = TraditionCalculationStatus.LOCAL_APPROXIMATION,
                note = "Computed via local J2000 mean-orbital propagation (not Swiss Ephemeris)."
            ),
            TraditionEvaluatedTiming(
                techniqueId = "prana_dasha_l5",
                techniqueName = "Prana Dasha (Level 5)",
                category = "Nakshatra Dasha",
                activePeriodLabel = null,
                dateRangeLabel = null,
                status = TraditionCalculationStatus.UNSUPPORTED,
                note = "Level-5 minute-scale Prana Dasha is not implemented in the current engine."
            )
        )

        val findings = listOf(
            TraditionInterpretativeFinding(
                category = "Functional Lordship (Laghu Parashari)",
                title = "${parsed.lagnaRasi.sanskritName} Lagna Functional Matrix",
                basisCalculation = "Sidereal Lagna ${parsed.lagnaRasi.sanskritName} ${parsed.lagnaDegreeFormatted}",
                interpretativeStatement = "Benefics: ${lp.functionalBenefics.joinToString(", ")} · Malefics: ${lp.functionalMalefics.joinToString(", ")} · Yogakaraka: ${lp.yogakarakaPlanet}."
            ),
            TraditionInterpretativeFinding(
                category = "Classical Yogas (BPHS)",
                title = "${shastra.classicalYogas.count { !it.isDosha }} Active Yogas / ${shastra.classicalYogas.count { it.isDosha }} Dosha Checks",
                basisCalculation = "Whole-Sign D-1 & D-9 placements",
                interpretativeStatement = shastra.classicalYogas.take(3).joinToString(" · ") { it.name }.ifBlank { "No primary named classical yogas detected." }
            )
        )

        val unavailable = listOf(
            TraditionUnavailableItem("Classical Bhavabala (House Strength)", TraditionCalculationStatus.UNSUPPORTED, "Bhavadhipati, Bhavadigbala & Bhavadrishti Bala are not implemented."),
            TraditionUnavailableItem("Classical 6-Fold Shadbala Sub-Balas", TraditionCalculationStatus.UNSUPPORTED, "Only heuristic composite percentage is computed locally."),
            TraditionUnavailableItem("Prana Dasha (Level 5)", TraditionCalculationStatus.UNSUPPORTED, "Dasha engine resolves L1–L4 only."),
            TraditionUnavailableItem("Sripati / True Bhava Chalit Cusps", TraditionCalculationStatus.UNSUPPORTED, "Whole-Sign Rasi Bhava is used.")
        )

        return TraditionChartSnapshot(
            traditionId = id,
            spec = spec,
            ascendantSignIndex = parsed.lagnaRasi.number,
            ascendantSignName = parsed.lagnaRasi.sanskritName,
            ascendantDegreeFormatted = parsed.lagnaDegreeFormatted.ifBlank { "Unavailable" },
            planetaryPlacements = placements,
            houseCusps = cusps,
            evaluatedAspects = aspects,
            evaluatedTimings = timings,
            interpretativeFindings = findings,
            unavailableCalculations = unavailable
        )
    }
}

// =============================================================================
// 2. CORE MODULE: WESTERN TROPICAL ASTROLOGY
// =============================================================================

object WesternTropicalAdapter : AstrologyTraditionAdapter {
    override val id: String = "western_tropical"

    override val spec: AstrologyTraditionSpec = AstrologyTraditionSpec(
        id = id,
        displayName = "Western Tropical Astrology",
        nativeOrClassicalTitle = "Seasonal Tropical & Hellenistic Framework",
        tier = TraditionTier.CORE_MODULE,
        summary = "Equinox-anchored Tropical zodiac (0° Aries = Vernal Equinox), Ptolemaic geometric degree aspects, Tropical Whole-Sign houses, Diurnal/Nocturnal Sect, Annual Profections, and Hermetic Lots.",
        calculationConfiguration = TraditionCalculationConfig(
            coordinateFrame = "Geocentric Tropical Ecliptic (Sayana)",
            referencePlane = "Vernal Equinox (0° Aries) derived by adding natal Lahiri Ayanamsa to verified sidereal longitudes",
            nodeType = "North Node & South Node (converted to Tropical ecliptic)",
            dayBoundaryRule = "Diurnal (Sun above horizon) vs Nocturnal (Sun below horizon) Sect",
            defaultOrbPhilosophy = "Ptolemaic Major Geometric Orbs (0°/120°/180°: 8°, 90°: 7°, 60°: 6°)",
            primaryEngineSource = "Verified Sidereal Longitudes + SpecialistPhaseTwoEngine (Tropical & Hellenistic)"
        ),
        zodiacSettings = TraditionZodiacSettings(
            zodiacType = "Tropical (Sayana)",
            ayanamsaName = "None — Vernal Equinox 0° Aries (Sidereal + Precession Ayanamsa)",
            offsetFromLahiriDeg = null,
            signNomenclature = "Western Zodiac (Aries through Pisces)"
        ),
        houseSystem = TraditionHouseSystemSpec(
            systemName = "Tropical Whole-Sign Houses",
            cuspMethod = "Entire Tropical Ascendant sign constitutes House 1; Placidus/Koch quadrant cusps are explicitly unsupported",
            status = TraditionCalculationStatus.VERIFIED,
            notes = "Computed strictly from the Tropical Ascendant — NEVER shares Vedic Sidereal house assignments."
        ),
        planetaryDefinitions = listOf(
            TraditionPlanetDefinition("sun", "Sun", "☉", "Core Vitality & Diurnal Sect Light", true),
            TraditionPlanetDefinition("moon", "Moon", "☽", "Emotional Instinct & Nocturnal Sect Light", true),
            TraditionPlanetDefinition("mercury", "Mercury", "☿", "Cognition & Communication", true),
            TraditionPlanetDefinition("venus", "Venus", "♀", "Nocturnal Benefic / Values & Relational Harmony", true),
            TraditionPlanetDefinition("mars", "Mars", "♂", "Nocturnal Malefic / Assertion & Action", true),
            TraditionPlanetDefinition("jupiter", "Jupiter", "♃", "Diurnal Benefic / Expansion & Coherence", true),
            TraditionPlanetDefinition("saturn", "Saturn", "♄", "Diurnal Malefic / Structure & Limits", true),
            TraditionPlanetDefinition("uranus", "Uranus", "♅", "Outer Modern Body (if returned in ephemeris)", false),
            TraditionPlanetDefinition("neptune", "Neptune", "♆", "Outer Modern Body (if returned in ephemeris)", false),
            TraditionPlanetDefinition("pluto", "Pluto", "♇", "Outer Modern Body (if returned in ephemeris)", false),
            TraditionPlanetDefinition("rahu", "North Node", "☊", "Ascending Lunar Node", false),
            TraditionPlanetDefinition("ketu", "South Node", "☋", "Descending Lunar Node", false)
        ),
        aspectRules = TraditionAspectRuleSpec(
            paradigmName = "Ptolemaic Geometric Degree Aspects",
            supportedAspects = listOf(
                "Conjunction (0° · orb 8°)",
                "Sextile (60° · orb 6°)",
                "Square (90° · orb 7°)",
                "Trine (120° · orb 8°)",
                "Opposition (180° · orb 8°)"
            ),
            orbPolicy = "Symmetric degree-based ecliptic separation orbs",
            signBasedOrDegreeBased = "Degree-Based Ecliptic Arc"
        ),
        chartStructures = listOf(
            TraditionChartStructureSpec("NATAL_TROPICAL", "Tropical Natal Wheel", "Seasonal zodiac natal positions & Ptolemaic aspects", TraditionCalculationStatus.VERIFIED),
            TraditionChartStructureSpec("HELLENISTIC_LOTS", "7 Hermetic Lots & Sect", "Lot of Fortune, Spirit, Eros, Necessity, Courage, Victory, Nemesis", TraditionCalculationStatus.VERIFIED),
            TraditionChartStructureSpec("PLACIDUS_QUADRANT", "Placidus / Koch Quadrant Wheel", "Exact trigonometric MC/IC & intermediate house cusps", TraditionCalculationStatus.UNSUPPORTED)
        ),
        timingTechniques = listOf(
            TraditionTimingTechniqueSpec("annual_profections", "Annual Profections & Time-Lord", "Hellenistic Time-Lord", "Whole-sign 1-house-per-year profection identifying the Lord of the Year", TraditionCalculationStatus.VERIFIED),
            TraditionTimingTechniqueSpec("secondary_progressions", "Secondary Progressions (Day-for-a-Year)", "Symbolic Progression", "Ephemeris positions N days after birth for age N", TraditionCalculationStatus.UNSUPPORTED),
            TraditionTimingTechniqueSpec("solar_arc_directions", "Solar Arc Directions", "Symbolic Direction", "Advancing all natal points by progressed Solar arc", TraditionCalculationStatus.UNSUPPORTED),
            TraditionTimingTechniqueSpec("tropical_live_transits", "Tropical Geocentric Transits", "Tropical Transit", "Exact Swiss Ephemeris live tropical transits", TraditionCalculationStatus.UNSUPPORTED)
        ),
        interpretativeRules = TraditionInterpretativeRuleSpec(
            primaryFramework = "Hellenistic Sect + Modern Western Element/Modality & Geometric Aspect Synthesis",
            dignityModel = "Diurnal/Nocturnal Sect, Domicile Rulership & Ptolemaic Aspect Geometry",
            houseSignificationMethod = "Angular (1/4/7/10), Succedent (2/5/8/11), Cadent (3/6/9/12) in Tropical Whole-Sign",
            synthesisGuardrail = "Vimshottari Dasha and Vedic Nakshatra rulerships are strictly excluded from Western Tropical analysis."
        ),
        sourceReferences = listOf(
            "Claudius Ptolemy — Tetrabiblos",
            "Vettius Valens — Anthology (Sect, Profections & Hermetic Lots)",
            "William Lilly — Christian Astrology",
            "Robert Hand — Planets in Transit / Horoscope Symbols"
        ),
        validationRequirements = listOf(
            TraditionValidationRequirement("Tropical Conversion (Sidereal + Precession Ayanamsa)", TraditionCalculationStatus.VERIFIED, "Uses exact natal ayanamsa offset from verified sidereal longitudes."),
            TraditionValidationRequirement("Secondary Progressions & Solar Arc", TraditionCalculationStatus.UNSUPPORTED, "Requires multi-day ephemeris lookup after birth epoch; never substituted with Vedic Dasha."),
            TraditionValidationRequirement("True Placidus / Koch Quadrant Cusps", TraditionCalculationStatus.UNSUPPORTED, "Requires sidereal time + obliquity spherical trigonometry for exact MC/cusps.")
        )
    )

    override fun evaluate(parsed: ParsedHoroscope): TraditionChartSnapshot {
        val wt = SpecialistPhaseTwoEngine.computeGlobalWesternHellenisticTajika(parsed)
        val ayanamsaDeg = wt.ayanamsaDegrees

        val siderealLagnaLon = siderealLagnaLonOf(parsed)
        val tropicalLagnaLon = siderealLagnaLon?.let { normalizeDeg360(it + ayanamsaDeg) }
        val tropicalAscSignNum = tropicalLagnaLon?.let { (floor(it / 30.0).toInt() % 12) + 1 }
        val tropicalAscRasi = tropicalAscSignNum?.let { RasiInfo.fromNumber(it) }

        val placements = parsed.grahas.map { g ->
            val sidLon = siderealLonOf(g)
            val tropLon = sidLon?.let { normalizeDeg360(it + ayanamsaDeg) }
            val tropSignNum = tropLon?.let { (floor(it / 30.0).toInt() % 12) + 1 }
            val tropRasi = tropSignNum?.let { RasiInfo.fromNumber(it) }
            val tropHouse = if (tropSignNum != null && tropicalAscSignNum != null) {
                ((tropSignNum - tropicalAscSignNum).mod(12)) + 1
            } else {
                null
            }
            val displayName = when (g.id.lowercase()) {
                "rahu" -> "North Node"
                "ketu" -> "South Node"
                else -> g.name
            }
            val sectInfo = wt.planetComparisons.firstOrNull { it.grahaName.equals(g.name, ignoreCase = true) }?.sectStatus
            TraditionPlanetPlacement(
                planetId = g.id.lowercase(),
                traditionPlanetName = displayName,
                symbol = g.symbol,
                longitude360 = tropLon,
                signIndex1To12 = tropSignNum,
                signName = tropRasi?.englishName ?: "Unavailable",
                formattedDegreeInSign = tropLon?.let { formatDegInSignDms(it) } ?: "Unavailable",
                houseNumber = tropHouse,
                houseSystemLabel = "Tropical Whole-Sign",
                motionOrDignityNote = listOfNotNull(
                    sectInfo,
                    if (g.isRetrograde) "Retrograde" else null
                ).joinToString(" · ").ifBlank { "Tropical Placement" },
                status = if (tropLon != null) TraditionCalculationStatus.VERIFIED else TraditionCalculationStatus.MISSING_DATA
            )
        }

        val cusps = if (tropicalAscSignNum != null) {
            (1..12).map { h ->
                val sNum = ((tropicalAscSignNum - 1 + (h - 1)).mod(12)) + 1
                val r = RasiInfo.fromNumber(sNum)
                TraditionHouseCusp(
                    houseNumber = h,
                    signName = r.englishName,
                    cuspDegreeFormatted = "00°00'–30°00' (Tropical Whole-Sign)",
                    lordOrSignificator = WESTERN_TRADITIONAL_RULERS[sNum],
                    status = TraditionCalculationStatus.VERIFIED
                )
            }
        } else {
            (1..12).map { h ->
                TraditionHouseCusp(h, null, null, null, TraditionCalculationStatus.MISSING_DATA)
            }
        }

        val aspects = computePtolemaicAspects(placements, "Western Ptolemaic Geometric")

        val profectedTropicalSignNum = tropicalAscSignNum?.let { asc ->
            ((asc - 1 + (wt.profectedHouseNumber - 1)).mod(12)) + 1
        }
        val profectedTropicalSign = profectedTropicalSignNum?.let { RasiInfo.fromNumber(it) }
        val profectedLord = profectedTropicalSignNum?.let { WESTERN_TRADITIONAL_RULERS[it]?.substringBefore(" /") }

        val timings = listOf(
            TraditionEvaluatedTiming(
                techniqueId = "annual_profections",
                techniqueName = "Hellenistic Annual Profection",
                category = "Hellenistic Time-Lord",
                activePeriodLabel = profectedTropicalSign?.let {
                    "Age ${wt.profectedAge} · House ${wt.profectedHouseNumber} (${it.englishName}) · Lord: ${profectedLord ?: "—"}"
                },
                dateRangeLabel = "Current Solar Year (Age ${wt.profectedAge})",
                status = if (profectedTropicalSign != null) TraditionCalculationStatus.VERIFIED else TraditionCalculationStatus.MISSING_DATA,
                note = "Computed strictly from Tropical Whole-Sign Ascendant."
            ),
            TraditionEvaluatedTiming(
                techniqueId = "secondary_progressions",
                techniqueName = "Secondary Progressions (Day-for-a-Year)",
                category = "Symbolic Progression",
                activePeriodLabel = null,
                dateRangeLabel = null,
                status = TraditionCalculationStatus.UNSUPPORTED,
                note = "Requires secondary ephemeris calculation N days post-birth; never substituted with Vedic Dasha."
            ),
            TraditionEvaluatedTiming(
                techniqueId = "solar_arc_directions",
                techniqueName = "Solar Arc Directions",
                category = "Symbolic Direction",
                activePeriodLabel = null,
                dateRangeLabel = null,
                status = TraditionCalculationStatus.UNSUPPORTED,
                note = "Requires progressed Sun arc; currently unsupported."
            ),
            TraditionEvaluatedTiming(
                techniqueId = "tropical_live_transits",
                techniqueName = "Live Tropical Geocentric Transits",
                category = "Tropical Transit",
                activePeriodLabel = null,
                dateRangeLabel = null,
                status = TraditionCalculationStatus.UNSUPPORTED,
                note = "Verified live tropical ephemeris feed is not connected."
            )
        )

        val elementCounts = placements.mapNotNull { it.signIndex1To12?.let { s -> WESTERN_SIGN_ELEMENTS[s] } }
            .groupingBy { it }.eachCount()
        val modalityCounts = placements.mapNotNull { it.signIndex1To12?.let { s -> WESTERN_SIGN_MODALITIES[s] } }
            .groupingBy { it }.eachCount()

        val findings = listOf(
            TraditionInterpretativeFinding(
                category = "Hellenistic Sect",
                title = wt.sectTitle,
                basisCalculation = "Sun position relative to horizon (${parsed.request.time})",
                interpretativeStatement = "Sect Light: ${wt.sectLight} · In-Sect Benefic: ${wt.sectBenefic} · Constructive Malefic: ${wt.sectMaleficConstructive} · Out-of-Sect Caution: ${wt.outOfSectMaleficCaution}."
            ),
            TraditionInterpretativeFinding(
                category = "Tropical Element & Modality Balance",
                title = "Seasonal Sign Distribution",
                basisCalculation = "Tropical longitudes (+${wt.ayanamsaFormatted} from Lahiri)",
                interpretativeStatement = "Elements: ${elementCounts.entries.joinToString(", ") { "${it.key} ${it.value}" }} · Modalities: ${modalityCounts.entries.joinToString(", ") { "${it.key} ${it.value}" }}."
            )
        )

        val unavailable = listOf(
            TraditionUnavailableItem("Secondary Progressions (Day-for-a-Year)", TraditionCalculationStatus.UNSUPPORTED, "Requires multi-day post-birth ephemeris lookup."),
            TraditionUnavailableItem("Solar Arc Directions", TraditionCalculationStatus.UNSUPPORTED, "Depends on Secondary Progressed Sun longitude."),
            TraditionUnavailableItem("Placidus / Koch / Regiomontanus Quadrant Cusps", TraditionCalculationStatus.UNSUPPORTED, "Exact spherical MC/IC and quadrant cusps not computed; Tropical Whole-Sign is used instead."),
            TraditionUnavailableItem("Live Tropical Ephemeris Transits", TraditionCalculationStatus.UNSUPPORTED, "No live tropical ephemeris transit feed connected.")
        )

        return TraditionChartSnapshot(
            traditionId = id,
            spec = spec,
            ascendantSignIndex = tropicalAscSignNum,
            ascendantSignName = tropicalAscRasi?.englishName ?: "Unavailable",
            ascendantDegreeFormatted = tropicalLagnaLon?.let { formatDegInSignDms(it) } ?: "Unavailable",
            planetaryPlacements = placements,
            houseCusps = cusps,
            evaluatedAspects = aspects,
            evaluatedTimings = timings,
            interpretativeFindings = findings,
            unavailableCalculations = unavailable
        )
    }
}

// =============================================================================
// 3. CORE MODULE: WESTERN SIDEREAL ASTROLOGY (FAGAN-BRADLEY)
// =============================================================================

object WesternSiderealAdapter : AstrologyTraditionAdapter {
    override val id: String = "western_sidereal"

    override val spec: AstrologyTraditionSpec = AstrologyTraditionSpec(
        id = id,
        displayName = "Western Sidereal (Fagan-Bradley)",
        nativeOrClassicalTitle = "Cyril Fagan & Donald Bradley Sidereal School",
        tier = TraditionTier.CORE_MODULE,
        summary = "Western sidereal tradition anchored to the Fagan-Bradley Ayanamsa (Aldebaran/Antares 15° Taurus/Scorpio, Δ +0°52'40\" vs Lahiri), combining fixed-star zodiac placement with Western Ptolemaic aspect geometry.",
        calculationConfiguration = TraditionCalculationConfig(
            coordinateFrame = "Geocentric Sidereal Ecliptic (Fagan-Bradley Synetic Vernal Point)",
            referencePlane = "Fagan-Bradley fiducial (Aldebaran 15°00' Taurus · Δ +0°52'40\" from Lahiri)",
            nodeType = "North & South Lunar Nodes shifted to Fagan-Bradley frame",
            dayBoundaryRule = "Standard civil/local clock with angular-foreground emphasis",
            defaultOrbPhilosophy = "Ptolemaic Geometric Orbs (0°/60°/90°/120°/180°)",
            primaryEngineSource = "Verified Sidereal Longitudes + DeepGlobalShastraEngine (FAGAN_BRADLEY)"
        ),
        zodiacSettings = TraditionZodiacSettings(
            zodiacType = "Sidereal (Fagan-Bradley)",
            ayanamsaName = "Fagan-Bradley (SVP)",
            offsetFromLahiriDeg = AyanamsaSystem.FAGAN_BRADLEY.offsetDegFromLahiri,
            signNomenclature = "Western Sidereal Signs (Aries through Pisces)"
        ),
        houseSystem = TraditionHouseSystemSpec(
            systemName = "Sidereal Whole-Sign (Campanus/Porphyry Unsupported)",
            cuspMethod = "Whole-Sign from Fagan-Bradley Ascendant; Campanus/Porphyry quadrant cusps explicitly marked unsupported",
            status = TraditionCalculationStatus.VERIFIED,
            notes = "Calculated independently from the Fagan-Bradley shifted Ascendant."
        ),
        planetaryDefinitions = listOf(
            TraditionPlanetDefinition("sun", "Sun", "☉", "Solar Vitality & Solunar Return Anchor", true),
            TraditionPlanetDefinition("moon", "Moon", "☽", "Lunar Instinct & Lunar Return Anchor", true),
            TraditionPlanetDefinition("mercury", "Mercury", "☿", "Mental Expression", true),
            TraditionPlanetDefinition("venus", "Venus", "♀", "Relational & Aesthetic Focus", true),
            TraditionPlanetDefinition("mars", "Mars", "♂", "Dynamic Drive", true),
            TraditionPlanetDefinition("jupiter", "Jupiter", "♃", "Expansion & Synthesis", true),
            TraditionPlanetDefinition("saturn", "Saturn", "♄", "Consolidation & Realism", true),
            TraditionPlanetDefinition("uranus", "Uranus", "♅", "Outer Modern Body (if returned)", false),
            TraditionPlanetDefinition("neptune", "Neptune", "♆", "Outer Modern Body (if returned)", false),
            TraditionPlanetDefinition("pluto", "Pluto", "♇", "Outer Modern Body (if returned)", false)
        ),
        aspectRules = TraditionAspectRuleSpec(
            paradigmName = "Western Ptolemaic Aspects (In Sidereal Frame)",
            supportedAspects = listOf("Conjunction (0°)", "Sextile (60°)", "Square (90°)", "Trine (120°)", "Opposition (180°)"),
            orbPolicy = "Standard Western degree orbs; angular separations are invariant under ayanamsa shift while sign boundaries shift",
            signBasedOrDegreeBased = "Degree-Based Ecliptic Arc"
        ),
        chartStructures = listOf(
            TraditionChartStructureSpec("SIDEREAL_FB_NATAL", "Fagan-Bradley Natal Chart", "Fixed-star Western sidereal placements", TraditionCalculationStatus.VERIFIED),
            TraditionChartStructureSpec("SOLAR_RETURN_SSR", "Sidereal Solar Return (SSR)", "Annual return of Sun to exact sidereal Fagan-Bradley longitude", TraditionCalculationStatus.UNSUPPORTED),
            TraditionChartStructureSpec("LUNAR_RETURN_SLR", "Sidereal Lunar Return (SLR)", "Monthly return of Moon to exact sidereal Fagan-Bradley longitude", TraditionCalculationStatus.UNSUPPORTED)
        ),
        timingTechniques = listOf(
            TraditionTimingTechniqueSpec("sidereal_solar_return", "Sidereal Solar Return (SSR)", "Solar Return", "Fagan-Bradley signature annual return chart", TraditionCalculationStatus.UNSUPPORTED),
            TraditionTimingTechniqueSpec("sidereal_lunar_return", "Sidereal Lunar Return (SLR)", "Lunar Return", "Monthly sidereal lunar return timing", TraditionCalculationStatus.UNSUPPORTED),
            TraditionTimingTechniqueSpec("quotidian_progression", "Quotidian / Secondary Progressions", "Symbolic Progression", "Western sidereal progressed angles and planets", TraditionCalculationStatus.UNSUPPORTED)
        ),
        interpretativeRules = TraditionInterpretativeRuleSpec(
            primaryFramework = "Fagan-Bradley Angular Foreground (1/4/7/10 Emphasis) & Ptolemaic Geometry",
            dignityModel = "Sidereal sign placement with Western planetary archetypes & angular prominence",
            houseSignificationMethod = "Angular foreground houses (1, 4, 7, 10) take precedence over traditional sign rulerships",
            synthesisGuardrail = "Uses Fagan-Bradley Ayanamsa (+0°52'40\" from Lahiri) and Western timing — never conflated with Lahiri Vedic Dasha."
        ),
        sourceReferences = listOf(
            "Cyril Fagan & R.C. Firebrace — Primer of Sidereal Astrology",
            "Donald A. Bradley — Solar and Lunar Returns",
            "Kenneth Bowser — An Introduction to Western Sidereal Astrology"
        ),
        validationRequirements = listOf(
            TraditionValidationRequirement("Fagan-Bradley Ayanamsa Offset (+0°52'40\")", TraditionCalculationStatus.VERIFIED, "Applied cleanly to verified sidereal longitudes via DeepGlobalShastraEngine."),
            TraditionValidationRequirement("Campanus / Porphyry House Cusps", TraditionCalculationStatus.UNSUPPORTED, "Requires topocentric quadrant house solver."),
            TraditionValidationRequirement("Sidereal Solar & Lunar Return Ephemeris", TraditionCalculationStatus.UNSUPPORTED, "Requires iterative ephemeris root-finding for exact solar/lunar return timestamps.")
        )
    )

    override fun evaluate(parsed: ParsedHoroscope): TraditionChartSnapshot {
        val offset = AyanamsaSystem.FAGAN_BRADLEY.offsetDegFromLahiri // +0.877778°
        val comparison = DeepGlobalShastraEngine.computeAyanamsaComparison(parsed, AyanamsaSystem.FAGAN_BRADLEY)

        val sidLagnaLon = siderealLagnaLonOf(parsed)
        // Changing ayanamsa by +offset shifts sidereal longitude by -offset (since sidereal = tropical - ayanamsa)
        val fbLagnaLon = sidLagnaLon?.let { normalizeDeg360(it - offset) }
        val fbAscSignNum = fbLagnaLon?.let { (floor(it / 30.0).toInt() % 12) + 1 }
        val fbAscRasi = fbAscSignNum?.let { RasiInfo.fromNumber(it) }

        val placements = parsed.grahas.map { g ->
            val sidLon = siderealLonOf(g)
            val fbLon = sidLon?.let { normalizeDeg360(it - offset) }
            val fbSignNum = fbLon?.let { (floor(it / 30.0).toInt() % 12) + 1 }
            val fbRasi = fbSignNum?.let { RasiInfo.fromNumber(it) }
            val fbHouse = if (fbSignNum != null && fbAscSignNum != null) {
                ((fbSignNum - fbAscSignNum).mod(12)) + 1
            } else {
                null
            }
            val shiftedFromLahiri = fbSignNum != null && fbSignNum != g.rasi.number
            val displayName = when (g.id.lowercase()) {
                "rahu" -> "North Node"
                "ketu" -> "South Node"
                else -> g.name
            }
            TraditionPlanetPlacement(
                planetId = g.id.lowercase(),
                traditionPlanetName = displayName,
                symbol = g.symbol,
                longitude360 = fbLon,
                signIndex1To12 = fbSignNum,
                signName = fbRasi?.englishName ?: "Unavailable",
                formattedDegreeInSign = fbLon?.let { formatDegInSignDms(it) } ?: "Unavailable",
                houseNumber = fbHouse,
                houseSystemLabel = "Fagan-Bradley Whole-Sign",
                motionOrDignityNote = listOfNotNull(
                    if (shiftedFromLahiri) "Sign-shifted vs Lahiri" else "Aligned with Lahiri sign",
                    if (g.isRetrograde) "Retrograde" else null
                ).joinToString(" · "),
                status = if (fbLon != null) TraditionCalculationStatus.VERIFIED else TraditionCalculationStatus.MISSING_DATA
            )
        }

        val cusps = if (fbAscSignNum != null) {
            (1..12).map { h ->
                val sNum = ((fbAscSignNum - 1 + (h - 1)).mod(12)) + 1
                val r = RasiInfo.fromNumber(sNum)
                TraditionHouseCusp(
                    houseNumber = h,
                    signName = r.englishName,
                    cuspDegreeFormatted = "00°00'–30°00' (FB Whole-Sign)",
                    lordOrSignificator = WESTERN_TRADITIONAL_RULERS[sNum],
                    status = TraditionCalculationStatus.VERIFIED
                )
            }
        } else {
            (1..12).map { h -> TraditionHouseCusp(h, null, null, null, TraditionCalculationStatus.MISSING_DATA) }
        }

        val aspects = computePtolemaicAspects(placements, "Western Sidereal Ptolemaic")

        val timings = listOf(
            TraditionEvaluatedTiming(
                techniqueId = "sidereal_solar_return",
                techniqueName = "Sidereal Solar Return (SSR)",
                category = "Solar Return",
                activePeriodLabel = null,
                dateRangeLabel = null,
                status = TraditionCalculationStatus.UNSUPPORTED,
                note = "Requires exact ephemeris return-timestamp solver for Fagan-Bradley Sun longitude."
            ),
            TraditionEvaluatedTiming(
                techniqueId = "sidereal_lunar_return",
                techniqueName = "Sidereal Lunar Return (SLR)",
                category = "Lunar Return",
                activePeriodLabel = null,
                dateRangeLabel = null,
                status = TraditionCalculationStatus.UNSUPPORTED,
                note = "Requires exact monthly ephemeris Moon return solver."
            ),
            TraditionEvaluatedTiming(
                techniqueId = "quotidian_progression",
                techniqueName = "Quotidian / Secondary Progressions",
                category = "Symbolic Progression",
                activePeriodLabel = null,
                dateRangeLabel = null,
                status = TraditionCalculationStatus.UNSUPPORTED,
                note = "Multi-day post-birth ephemeris lookup not implemented."
            )
        )

        val angularPlanets = placements.filter { it.houseNumber in setOf(1, 4, 7, 10) }
        val findings = listOf(
            TraditionInterpretativeFinding(
                category = "Fagan-Bradley Angular Foreground",
                title = "${angularPlanets.size} Foreground Planets in Angular Houses (1/4/7/10)",
                basisCalculation = "Fagan-Bradley Ayanamsa (${comparison.exactAyanamsaDms}, ${comparison.deltaFromLahiriDms} vs Lahiri)",
                interpretativeStatement = if (angularPlanets.isEmpty()) {
                    "No planets fall in angular foreground houses under Fagan-Bradley Whole-Sign."
                } else {
                    "Foreground emphasis: ${angularPlanets.joinToString(", ") { "${it.traditionPlanetName} (H${it.houseNumber} ${it.signName})" }}."
                }
            ),
            TraditionInterpretativeFinding(
                category = "Ayanamsa Boundary Sensitivity",
                title = "${comparison.shiftedCount} Body(ies) Shift Sign vs Lahiri",
                basisCalculation = "Δ +0°52'40\" Fiducial Shift (Spica vs Aldebaran/Antares)",
                interpretativeStatement = "Planets near 0°–1° of a Lahiri sign shift into the preceding sign in Fagan-Bradley without altering exact inter-planetary Ptolemaic angles."
            )
        )

        val unavailable = listOf(
            TraditionUnavailableItem("Sidereal Solar Return (SSR) Chart", TraditionCalculationStatus.UNSUPPORTED, "Requires exact return-moment ephemeris solver."),
            TraditionUnavailableItem("Sidereal Lunar Return (SLR) Chart", TraditionCalculationStatus.UNSUPPORTED, "Requires exact monthly lunar return ephemeris solver."),
            TraditionUnavailableItem("Campanus / Porphyry House Cusps", TraditionCalculationStatus.UNSUPPORTED, "Spherical quadrant house solver not implemented; Whole-Sign used.")
        )

        return TraditionChartSnapshot(
            traditionId = id,
            spec = spec,
            ascendantSignIndex = fbAscSignNum,
            ascendantSignName = fbAscRasi?.englishName ?: "Unavailable",
            ascendantDegreeFormatted = fbLagnaLon?.let { formatDegInSignDms(it) } ?: "Unavailable",
            planetaryPlacements = placements,
            houseCusps = cusps,
            evaluatedAspects = aspects,
            evaluatedTimings = timings,
            interpretativeFindings = findings,
            unavailableCalculations = unavailable
        )
    }
}

// =============================================================================
// 4. INDEPENDENT ADAPTER: KP SYSTEM (KRISHNAMURTI PADDHATI)
// =============================================================================

object KpSystemAdapter : AstrologyTraditionAdapter {
    override val id: String = "kp_system"

    override val spec: AstrologyTraditionSpec = AstrologyTraditionSpec(
        id = id,
        displayName = "KP System (Krishnamurti Paddhati)",
        nativeOrClassicalTitle = "कृष्णमूर्ति पद्धति (KP Sub-Lord)",
        tier = TraditionTier.EXTENSION_ADAPTER,
        summary = "Stellar sidereal astrology using KP New Ayanamsa (Δ -0°06'05\" vs Lahiri), Placidus house cusps, and 249-division Sign/Star/Sub/Sub-Sub Lord significator hierarchy.",
        calculationConfiguration = TraditionCalculationConfig(
            coordinateFrame = "Geocentric Sidereal Ecliptic (KP New Ayanamsa)",
            referencePlane = "Krishnamurti Ayanamsa (Δ -0°06'05\" from Lahiri)",
            nodeType = "Rahu & Ketu acting as agents of sign lord & conjoined/aspecting planets",
            dayBoundaryRule = "Local astronomical time for Ruling Planets (RP)",
            defaultOrbPhilosophy = "Western Ptolemaic aspects applied to Cuspal Sub-Lords",
            primaryEngineSource = "GlobalAstrologySuiteEngine.computeKpCuspalMatrix + DeepGlobalShastraEngine (KP_NEW)"
        ),
        zodiacSettings = TraditionZodiacSettings(
            zodiacType = "Sidereal (KP New)",
            ayanamsaName = "Krishnamurti New (KP)",
            offsetFromLahiriDeg = AyanamsaSystem.KP_NEW.offsetDegFromLahiri,
            signNomenclature = "KP Sidereal Signs (Aries–Pisces / Mesha–Meena)"
        ),
        houseSystem = TraditionHouseSystemSpec(
            systemName = "Placidus House Cusps (Local Approximation)",
            cuspMethod = "Unequal Placidus cusps with Sign Lord, Star Lord, Sub-Lord & Sub-Sub-Lord per cusp",
            status = TraditionCalculationStatus.LOCAL_APPROXIMATION,
            notes = "Cuspal longitudes are derived via local Placidus approximation; independent of Parashari Whole-Sign."
        ),
        planetaryDefinitions = VedicJyotishAdapter.spec.planetaryDefinitions,
        aspectRules = TraditionAspectRuleSpec(
            paradigmName = "KP Cuspal Significator & Western Aspect Orbs",
            supportedAspects = listOf("Star-Lord -> Sub-Lord Commitment Hierarchy", "Conjunction (0°)", "Sextile (60°)", "Square (90°)", "Trine (120°)", "Opposition (180°)"),
            orbPolicy = "Sub-lord decides event promise; Star-lord delivers results",
            signBasedOrDegreeBased = "Cuspal Degree-Based (Placidus)"
        ),
        chartStructures = listOf(
            TraditionChartStructureSpec("KP_BHAVA", "KP Placidus Cuspal Matrix", "12 House Cusps with Sign/Star/Sub/Sub-Sub Lords", TraditionCalculationStatus.LOCAL_APPROXIMATION),
            TraditionChartStructureSpec("KP_HORARY_249", "KP 1–249 Horary Sub Table", "Prashna seed-number horary analysis", TraditionCalculationStatus.VERIFIED)
        ),
        timingTechniques = listOf(
            TraditionTimingTechniqueSpec("kp_vimshottari", "KP Vimshottari Dasha + Ruling Planets", "Stellar Dasha", "Dasha/Bhukti/Antara lords verified through house significators", TraditionCalculationStatus.VERIFIED)
        ),
        interpretativeRules = TraditionInterpretativeRuleSpec(
            primaryFramework = "4-Step KP Significator & Cuspal Sub-Lord Promise Rule",
            dignityModel = "House-cusp sub-lord commitment overrides classical sign exaltation/debilitation",
            houseSignificationMethod = "Occupant of star -> Planet in house -> Owner of star -> Cusp lord",
            synthesisGuardrail = "KP Placidus house placement is distinct from Parashari Whole-Sign and never overwrites D-1."
        ),
        sourceReferences = listOf(
            "Prof. K.S. Krishnamurti — KP Readers I–VI",
            "K. Subramaniam — KP Stellar Astrology"
        ),
        validationRequirements = listOf(
            TraditionValidationRequirement("Topocentric Exact Placidus Cusps", TraditionCalculationStatus.LOCAL_APPROXIMATION, "Currently approximated locally from Lagna longitude and latitude.")
        )
    )

    override fun evaluate(parsed: ParsedHoroscope): TraditionChartSnapshot {
        val kpCusps = GlobalAstrologySuiteEngine.computeKpCuspalMatrix(parsed)
        val kpReport = DeepGlobalShastraEngine.computeAyanamsaComparison(parsed, AyanamsaSystem.KP_NEW)
        val offset = AyanamsaSystem.KP_NEW.offsetDegFromLahiri

        val cuspLons = kpCusps.sortedBy { it.houseNumber }.map { c ->
            val deg = parseDmsOrNull(c.cuspDegreeFormatted) ?: 0.0
            normalizeDeg360((c.cuspRasi.number - 1) * 30.0 + deg)
        }

        fun findKpHouse(lon: Double): Int? {
            if (cuspLons.size != 12) return null
            val n = normalizeDeg360(lon)
            for (i in 0 until 12) {
                val start = cuspLons[i]
                val end = cuspLons[(i + 1) % 12]
                val inside = if (start <= end) (n >= start && n < end) else (n >= start || n < end)
                if (inside) return i + 1
            }
            return null
        }

        val sidLagnaLon = siderealLagnaLonOf(parsed)
        val kpLagnaLon = sidLagnaLon?.let { normalizeDeg360(it - offset) }
        val kpAscSignNum = kpLagnaLon?.let { (floor(it / 30.0).toInt() % 12) + 1 }
        val kpAscRasi = kpAscSignNum?.let { RasiInfo.fromNumber(it) }

        val rowMap = kpReport.rows.associateBy { it.grahaName.lowercase() }
        val placements = parsed.grahas.filter { it.id.lowercase() in NAVAGRAHA_IDS }.map { g ->
            val sidLon = siderealLonOf(g)
            val kpLon = sidLon?.let { normalizeDeg360(it - offset) }
            val kpSignNum = kpLon?.let { (floor(it / 30.0).toInt() % 12) + 1 }
            val kpRasi = kpSignNum?.let { RasiInfo.fromNumber(it) }
            val kpRow = rowMap[g.name.lowercase()]
            TraditionPlanetPlacement(
                planetId = g.id.lowercase(),
                traditionPlanetName = g.name,
                symbol = g.symbol,
                longitude360 = kpLon,
                signIndex1To12 = kpSignNum,
                signName = kpRasi?.sanskritName ?: "Unavailable",
                formattedDegreeInSign = kpLon?.let { formatDegInSignDms(it) } ?: "Unavailable",
                houseNumber = kpLon?.let { findKpHouse(it) },
                houseSystemLabel = "KP Placidus (Approx)",
                motionOrDignityNote = "Sub-Lord: ${kpRow?.kpSubLord ?: "N/A"}",
                status = TraditionCalculationStatus.LOCAL_APPROXIMATION
            )
        }

        val cusps = kpCusps.map { c ->
            TraditionHouseCusp(
                houseNumber = c.houseNumber,
                signName = c.cuspRasi.sanskritName,
                cuspDegreeFormatted = c.cuspDegreeFormatted,
                lordOrSignificator = "SL:${c.starLord} · Sub:${c.subLord}",
                status = TraditionCalculationStatus.LOCAL_APPROXIMATION
            )
        }

        val aspects = computePtolemaicAspects(placements, "KP Western-Aspect Geometry")
        val currentMaha = parsed.dashas.firstOrNull { it.isCurrent } ?: parsed.dashas.firstOrNull()
        val timings = listOf(
            TraditionEvaluatedTiming(
                techniqueId = "kp_vimshottari",
                techniqueName = "KP Vimshottari Significator Period",
                category = "Stellar Dasha",
                activePeriodLabel = currentMaha?.let { "${it.lord} Dasha (1st Cusp Sub: ${kpCusps.firstOrNull()?.subLord ?: "—"})" },
                dateRangeLabel = currentMaha?.let { "${it.startDate} – ${it.endDate}" },
                status = if (currentMaha != null) TraditionCalculationStatus.VERIFIED else TraditionCalculationStatus.MISSING_DATA,
                note = "Evaluates active Dasha lord against KP Placidus house significators."
            )
        )

        val findings = listOf(
            TraditionInterpretativeFinding(
                category = "KP Cuspal Sub-Lords",
                title = "Key Angular Cusp Sub-Lords (H1, H7, H10)",
                basisCalculation = "KP New Ayanamsa (${kpReport.exactAyanamsaDms}) & Placidus Approximation",
                interpretativeStatement = "H1 Sub: ${kpCusps.getOrNull(0)?.subLord ?: "—"} · H7 Sub: ${kpCusps.getOrNull(6)?.subLord ?: "—"} · H10 Sub: ${kpCusps.getOrNull(9)?.subLord ?: "—"}."
            )
        )

        val unavailable = listOf(
            TraditionUnavailableItem("Exact Topocentric Swiss Ephemeris Placidus Cusps", TraditionCalculationStatus.LOCAL_APPROXIMATION, "Current cusps use local Placidus approximation formula.")
        )

        return TraditionChartSnapshot(
            traditionId = id,
            spec = spec,
            ascendantSignIndex = kpAscSignNum,
            ascendantSignName = kpAscRasi?.sanskritName ?: "Unavailable",
            ascendantDegreeFormatted = kpLagnaLon?.let { formatDegInSignDms(it) } ?: "Unavailable",
            planetaryPlacements = placements,
            houseCusps = cusps,
            evaluatedAspects = aspects,
            evaluatedTimings = timings,
            interpretativeFindings = findings,
            unavailableCalculations = unavailable
        )
    }
}

// =============================================================================
// 5. INDEPENDENT ADAPTER: JAIMINI SUTRAS
// =============================================================================

object JaiminiSutrasAdapter : AstrologyTraditionAdapter {
    override val id: String = "jaimini_sutras"

    override val spec: AstrologyTraditionSpec = AstrologyTraditionSpec(
        id = id,
        displayName = "Jaimini Sutras",
        nativeOrClassicalTitle = "जैमिनी उपदेश सूत्र",
        tier = TraditionTier.EXTENSION_ADAPTER,
        summary = "Sign-based Vedic system built on 7 Chara Karakas (variable significators by sign degree), Arudha Padas (AL/UL), Rasi Drishti (sign aspects), Argala, and Chara Rasi Dasha.",
        calculationConfiguration = TraditionCalculationConfig(
            coordinateFrame = "Geocentric Sidereal Ecliptic (Lahiri)",
            referencePlane = "Chitrapaksha Sidereal Zodiac",
            nodeType = "7-Karaka Scheme (Sun–Saturn; Rahu excluded from 7-Karaka ranking)",
            dayBoundaryRule = "Natal Sidereal Rasi & Navamsa (Karakamsa)",
            defaultOrbPhilosophy = "Sign-to-Sign Rasi Drishti (Movable/Fixed/Dual rules)",
            primaryEngineSource = "VedicShastraEngine (Jaimini) + DeepGlobalShastraEngine (Chara Dasha & Argala)"
        ),
        zodiacSettings = VedicJyotishAdapter.spec.zodiacSettings,
        houseSystem = TraditionHouseSystemSpec(
            systemName = "Jaimini Rasi & Arudha Reference Houses",
            cuspMethod = "Whole-Sign houses evaluated from Lagna, Arudha Lagna (AL), and Karakamsa",
            status = TraditionCalculationStatus.VERIFIED,
            notes = "Uses Rasi-level houses and Arudha reflection rules."
        ),
        planetaryDefinitions = VedicJyotishAdapter.spec.planetaryDefinitions.take(7),
        aspectRules = TraditionAspectRuleSpec(
            paradigmName = "Jaimini Rasi Drishti & Argala Intervention",
            supportedAspects = listOf(
                "Movable signs aspect Fixed signs (except adjacent)",
                "Fixed signs aspect Movable signs (except adjacent)",
                "Dual signs mutually aspect all other Dual signs",
                "Argala (2nd, 4th, 11th) & Virodhargala (12th, 10th, 3rd)"
            ),
            orbPolicy = "Pure sign-to-sign Rasi Drishti (no degree orb required)",
            signBasedOrDegreeBased = "Strictly Sign-Based"
        ),
        chartStructures = listOf(
            TraditionChartStructureSpec("RASI_ARUDHA", "Rasi + Arudha Lagna (AL) / Upapada (UL)", "Tangible projection & relationship manifestation", TraditionCalculationStatus.VERIFIED),
            TraditionChartStructureSpec("KARAKAMSA", "Karakamsa (Atmakaraka in D-9)", "Soul vocation & spiritual trajectory", TraditionCalculationStatus.VERIFIED)
        ),
        timingTechniques = listOf(
            TraditionTimingTechniqueSpec("jaimini_chara_dasha", "Jaimini Chara Dasha", "Rasi Dasha", "Sign-based progression determined by house distance to sign lord", TraditionCalculationStatus.VERIFIED),
            TraditionTimingTechniqueSpec("narayana_dasha", "Narayana / Shoola Dasha", "Rasi Dasha", "Advanced Jaimini conditional sign Dashas", TraditionCalculationStatus.UNSUPPORTED)
        ),
        interpretativeRules = TraditionInterpretativeRuleSpec(
            primaryFramework = "Variable Chara Karaka Roles (AK–DK), Arudha Padas & Argala",
            dignityModel = "Karaka rank by highest degree in sign + Karakamsa D-9 placement",
            houseSignificationMethod = "Houses counted from Lagna, Arudha Lagna (AL), and Atmakaraka",
            synthesisGuardrail = "Jaimini Rasi Drishti and Chara Dasha are evaluated independently from Parashari Graha Drishti and Vimshottari."
        ),
        sourceReferences = listOf(
            "Maharishi Jaimini — Jaimini Upadesa Sutras",
            "K.N. Rao — Predicting Through Jaimini's Chara Dasha"
        ),
        validationRequirements = listOf(
            TraditionValidationRequirement("7 Chara Karakas & Chara Dasha", TraditionCalculationStatus.VERIFIED, "Computed deterministically from verified sidereal longitudes."),
            TraditionValidationRequirement("Narayana & Sthira Dashas", TraditionCalculationStatus.UNSUPPORTED, "Not yet implemented.")
        )
    )

    override fun evaluate(parsed: ParsedHoroscope): TraditionChartSnapshot {
        val shastra = VedicShastraEngine.analyzeHoroscope(parsed)
        val chara = DeepGlobalShastraEngine.computeJaiminiCharaDashaAndArgala(parsed)
        val karakaByPlanet = shastra.jaiminiPoints.charaKarakas.associateBy { it.grahaName.lowercase() }

        val placements = parsed.grahas.filter { it.id.lowercase() in NAVAGRAHA_IDS }.map { g ->
            val lon = siderealLonOf(g)
            val k = karakaByPlanet[g.name.lowercase()]
            TraditionPlanetPlacement(
                planetId = g.id.lowercase(),
                traditionPlanetName = "${g.sanskritName} (${g.name})",
                symbol = g.symbol,
                longitude360 = lon,
                signIndex1To12 = g.rasi.number,
                signName = g.rasi.sanskritName,
                formattedDegreeInSign = g.formattedDegree.ifBlank { lon?.let { formatDegInSignDms(it) } ?: "Unavailable" },
                houseNumber = g.house,
                houseSystemLabel = "Jaimini Whole-Sign",
                motionOrDignityNote = k?.let { "${it.code} · ${it.sanskritTitle}" } ?: "Node / Non-7-Karaka",
                status = if (lon != null) TraditionCalculationStatus.VERIFIED else TraditionCalculationStatus.MISSING_DATA
            )
        }

        val cusps = (1..12).map { h ->
            val rasiNum = ((parsed.lagnaRasi.number - 1 + (h - 1)).mod(12)) + 1
            val rasi = RasiInfo.fromNumber(rasiNum)
            TraditionHouseCusp(h, rasi.sanskritName, "Whole-Sign Rasi", rasi.lord, TraditionCalculationStatus.VERIFIED)
        }

        val aspects = listOf(
            TraditionEvaluatedAspect("Rasi Drishti", "Lagna (${parsed.lagnaRasi.sanskritName})", "Sign Aspect", null, chara.rasiDrishtiOnLagna, "Jaimini Rasi Drishti"),
            TraditionEvaluatedAspect("Rasi Drishti", "Atmakaraka", "Sign Aspect", null, chara.rasiDrishtiOnAtmakaraka, "Jaimini Rasi Drishti")
        )

        val currentChara = chara.charaDashas.firstOrNull { it.isCurrent } ?: chara.charaDashas.firstOrNull()
        val timings = listOf(
            TraditionEvaluatedTiming(
                techniqueId = "jaimini_chara_dasha",
                techniqueName = "Jaimini Chara Rasi Dasha",
                category = "Rasi Dasha",
                activePeriodLabel = currentChara?.let { "${it.rasi.sanskritName} (H${it.houseFromLagna}, ${it.durationYears} yrs)" },
                dateRangeLabel = currentChara?.let { "${it.startDate} – ${it.endDate}" },
                status = if (currentChara != null) TraditionCalculationStatus.VERIFIED else TraditionCalculationStatus.MISSING_DATA,
                note = "Progression: ${chara.progressionDirection}."
            ),
            TraditionEvaluatedTiming(
                techniqueId = "narayana_dasha",
                techniqueName = "Narayana / Shoola Dasha",
                category = "Rasi Dasha",
                activePeriodLabel = null,
                dateRangeLabel = null,
                status = TraditionCalculationStatus.UNSUPPORTED,
                note = "Advanced Jaimini conditional sign Dashas not implemented."
            )
        )

        val ak = shastra.jaiminiPoints.charaKarakas.firstOrNull { it.code == "AK" }
        val findings = listOf(
            TraditionInterpretativeFinding(
                category = "Chara Karakas & Arudhas",
                title = "AK: ${ak?.grahaName ?: "—"} · AL: ${shastra.jaiminiPoints.arudhaLagna.sanskritName} · UL: ${shastra.jaiminiPoints.upapadaLagna.sanskritName}",
                basisCalculation = "7-Karaka longitude order & Arudha reflection",
                interpretativeStatement = "Argala: ${chara.primaryArgalaSummary} · Virodhargala: ${chara.virodhargalaSummary}."
            )
        )

        val unavailable = listOf(
            TraditionUnavailableItem("Narayana & Sthira Dasha", TraditionCalculationStatus.UNSUPPORTED, "Not yet implemented in Jaimini engine.")
        )

        return TraditionChartSnapshot(
            traditionId = id,
            spec = spec,
            ascendantSignIndex = parsed.lagnaRasi.number,
            ascendantSignName = parsed.lagnaRasi.sanskritName,
            ascendantDegreeFormatted = parsed.lagnaDegreeFormatted.ifBlank { "Unavailable" },
            planetaryPlacements = placements,
            houseCusps = cusps,
            evaluatedAspects = aspects,
            evaluatedTimings = timings,
            interpretativeFindings = findings,
            unavailableCalculations = unavailable
        )
    }
}

// =============================================================================
// 6. INDEPENDENT ADAPTER: TAJIKA & VARSHAPHAL
// =============================================================================

object TajikaVarshaphalAdapter : AstrologyTraditionAdapter {
    override val id: String = "tajika_varshaphal"

    override val spec: AstrologyTraditionSpec = AstrologyTraditionSpec(
        id = id,
        displayName = "Tajika & Varshaphal",
        nativeOrClassicalTitle = "ताजिक वर्षफल (Annual Solar Return)",
        tier = TraditionTier.EXTENSION_ADAPTER,
        summary = "Indo-Persian annual horoscopy featuring Deeptamsa orb applying/separating aspects (Ithasala, Ishrafa, Nakta), Muntha progression, Varsheshwara (Year Lord), and Mudda Dasha.",
        calculationConfiguration = TraditionCalculationConfig(
            coordinateFrame = "Geocentric Sidereal Ecliptic (Lahiri)",
            referencePlane = "Sidereal Solar Return Anniversary & Deeptamsa Orb Geometry",
            nodeType = "7 Visible Planets (Sun–Saturn) for Tajika 16-Yoga speeds",
            dayBoundaryRule = "Annual Solar Return Anniversary Epoch",
            defaultOrbPhilosophy = "Planetary Deeptamsa Orbs (Sun 15°, Moon 12°, Jup/Sat 9°, Mars 8°, Merc/Ven 7°)",
            primaryEngineSource = "GlobalAstrologySuiteEngine.computeVarshaphal + SpecialistPhaseTwoEngine (Tajika 16-Yogas)"
        ),
        zodiacSettings = VedicJyotishAdapter.spec.zodiacSettings,
        houseSystem = TraditionHouseSystemSpec(
            systemName = "Varsha Lagna Annual Whole-Sign",
            cuspMethod = "Annual progressed Varsha Lagna & Muntha sign placement",
            status = TraditionCalculationStatus.LOCAL_APPROXIMATION,
            notes = "Varsha Lagna uses classical Dhruva annual progression approximation."
        ),
        planetaryDefinitions = VedicJyotishAdapter.spec.planetaryDefinitions.take(7),
        aspectRules = TraditionAspectRuleSpec(
            paradigmName = "Tajika Applying / Separating Deeptamsa Orbs",
            supportedAspects = listOf("Ithasala (Applying)", "Ishrafa (Separating)", "Nakta (Translation of Light)", "Yamaya", "0°/60°/90°/120°/180° Tajika Aspects"),
            orbPolicy = "Mean of the two planets' classical Deeptamsa orbs",
            signBasedOrDegreeBased = "Degree-Based with Relative Planetary Speed"
        ),
        chartStructures = listOf(
            TraditionChartStructureSpec("VARSHAPHAL", "Annual Varshaphal Chart", "Annual Lagna, Muntha & Varsheshwara", TraditionCalculationStatus.LOCAL_APPROXIMATION)
        ),
        timingTechniques = listOf(
            TraditionTimingTechniqueSpec("mudda_dasha", "Mudda Dasha (Annual 365-Day)", "Solar Return Dasha", "Proportional 1-year compression of planetary periods", TraditionCalculationStatus.LOCAL_APPROXIMATION),
            TraditionTimingTechniqueSpec("patyayini_dasha", "Patyayini Dasha", "Solar Return Dasha", "Degree-based Tajika annual Dasha", TraditionCalculationStatus.UNSUPPORTED)
        ),
        interpretativeRules = TraditionInterpretativeRuleSpec(
            primaryFramework = "Tajika Nilakanthi 16-Yogas, Muntha House & Varsheshwara Strength",
            dignityModel = "Panchavargiya Bala (not fully computed) & applying vs separating orb dynamics",
            houseSignificationMethod = "Annual Muntha house from Varsha Lagna and Natal Lagna",
            synthesisGuardrail = "Tajika applying/separating aspects are evaluated strictly by planetary speed and Deeptamsa orb, not Parashari sign aspects."
        ),
        sourceReferences = listOf(
            "Nilakantha — Tajika Nilakanthi",
            "Balabhadra — Hayana Ratna"
        ),
        validationRequirements = listOf(
            TraditionValidationRequirement("Exact Solar-Return Instant Ephemeris", TraditionCalculationStatus.LOCAL_APPROXIMATION, "Uses classical Dhruva offset approximation rather than exact ephemeris root-finding."),
            TraditionValidationRequirement("Panchavargiya Bala & Patyayini Dasha", TraditionCalculationStatus.UNSUPPORTED, "Not yet implemented.")
        )
    )

    override fun evaluate(parsed: ParsedHoroscope): TraditionChartSnapshot {
        val currentYear = LocalDate.now().year
        val varsha = GlobalAstrologySuiteEngine.computeVarshaphal(parsed, currentYear)
        val wt = SpecialistPhaseTwoEngine.computeGlobalWesternHellenisticTajika(parsed)

        val placements = parsed.grahas.filter { it.id.lowercase() in setOf("sun", "moon", "mars", "mercury", "jupiter", "venus", "saturn") }.map { g ->
            val lon = siderealLonOf(g)
            val houseFromVarsha = ((g.rasi.number - varsha.varshaLagna.number).mod(12)) + 1
            TraditionPlanetPlacement(
                planetId = g.id.lowercase(),
                traditionPlanetName = "${g.sanskritName} (${g.name})",
                symbol = g.symbol,
                longitude360 = lon,
                signIndex1To12 = g.rasi.number,
                signName = g.rasi.sanskritName,
                formattedDegreeInSign = g.formattedDegree.ifBlank { lon?.let { formatDegInSignDms(it) } ?: "Unavailable" },
                houseNumber = houseFromVarsha,
                houseSystemLabel = "Varsha Lagna Whole-Sign ($currentYear)",
                motionOrDignityNote = if (g.name.equals(varsha.varsheshwaraLord, ignoreCase = true)) "Varsheshwara (Year Lord)" else "Natal Ref in Varsha Frame",
                status = TraditionCalculationStatus.LOCAL_APPROXIMATION
            )
        }

        val cusps = (1..12).map { h ->
            val rasiNum = ((varsha.varshaLagna.number - 1 + (h - 1)).mod(12)) + 1
            val rasi = RasiInfo.fromNumber(rasiNum)
            TraditionHouseCusp(h, rasi.sanskritName, "Varsha Whole-Sign", rasi.lord, TraditionCalculationStatus.LOCAL_APPROXIMATION)
        }

        val aspects = wt.tajikaYogas.take(10).map { ty ->
            TraditionEvaluatedAspect(
                fromPlanet = ty.fasterPlanet,
                toPlanet = ty.slowerPlanet,
                aspectName = "${ty.yogaName} · ${ty.aspectAngleType}",
                exactAngleDeg = ty.exactOrbDegrees,
                strengthOrOrbLabel = String.format(Locale.US, "Orb %.1f° / %.1f° (%s)", ty.exactOrbDegrees, ty.allowedDeeptamsaOrb, if (ty.isApplyingManifesting) "Applying" else "Separating"),
                paradigm = "Tajika Deeptamsa Orb"
            )
        }

        val activeMudda = varsha.muddaDashas.firstOrNull()
        val timings = listOf(
            TraditionEvaluatedTiming(
                techniqueId = "mudda_dasha",
                techniqueName = "Mudda Dasha ($currentYear Annual Cycle)",
                category = "Solar Return Dasha",
                activePeriodLabel = activeMudda?.let { "${it.lord} (${it.durationDays} days) · Year Lord: ${varsha.varsheshwaraLord}" },
                dateRangeLabel = varsha.solarReturnDate,
                status = TraditionCalculationStatus.LOCAL_APPROXIMATION,
                note = "Muntha in ${varsha.munthaRasi.sanskritName} (H${varsha.munthaHouseFromNatalLagna} from Natal Lagna)."
            ),
            TraditionEvaluatedTiming(
                techniqueId = "patyayini_dasha",
                techniqueName = "Patyayini Dasha",
                category = "Solar Return Dasha",
                activePeriodLabel = null,
                dateRangeLabel = null,
                status = TraditionCalculationStatus.UNSUPPORTED,
                note = "Patyayini annual Dasha is not implemented."
            )
        )

        val findings = listOf(
            TraditionInterpretativeFinding(
                category = "Annual Varshaphal Focus ($currentYear)",
                title = "Varsha Lagna: ${varsha.varshaLagna.sanskritName} · Muntha: ${varsha.munthaRasi.sanskritName} · Varsheshwara: ${varsha.varsheshwaraLord}",
                basisCalculation = "Age ${varsha.nativeAge} Solar Return Approximation",
                interpretativeStatement = varsha.yearThemeSummary
            )
        )

        val unavailable = listOf(
            TraditionUnavailableItem("Panchavargiya Bala (5-Fold Tajika Strength)", TraditionCalculationStatus.UNSUPPORTED, "Not yet implemented."),
            TraditionUnavailableItem("Patyayini Dasha", TraditionCalculationStatus.UNSUPPORTED, "Not yet implemented."),
            TraditionUnavailableItem("Exact Ephemeris Solar-Return Chart", TraditionCalculationStatus.LOCAL_APPROXIMATION, "Uses Dhruva annual progression approximation.")
        )

        return TraditionChartSnapshot(
            traditionId = id,
            spec = spec,
            ascendantSignIndex = varsha.varshaLagna.number,
            ascendantSignName = varsha.varshaLagna.sanskritName,
            ascendantDegreeFormatted = "Varsha Lagna ($currentYear)",
            planetaryPlacements = placements,
            houseCusps = cusps,
            evaluatedAspects = aspects,
            evaluatedTimings = timings,
            interpretativeFindings = findings,
            unavailableCalculations = unavailable
        )
    }
}
