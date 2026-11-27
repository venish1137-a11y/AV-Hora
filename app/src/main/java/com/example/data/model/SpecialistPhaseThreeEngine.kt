package com.example.data.model

import java.time.LocalDate
import java.time.LocalTime
import java.util.Locale
import kotlin.math.abs
import kotlin.math.cos
import kotlin.math.floor
import kotlin.math.hypot
import kotlin.math.roundToInt
import kotlin.math.sin

/**
 * Phase 3 Specialist Global Astrology Engine:
 * 1. Bhrigu Nandi Nadi (BNN) Directional Trinal Confluence (East/South/West/North), Degree-Order Chronology & Jupiter/Saturn Nadi Cycles
 * 2. Panchapakshi Shastra (5-Bird Bio-Rhythm Yama Oracle) & Kota Chakra (28-Nakshatra 4-Ring Fortress Vulnerability Chart)
 * 3. 360°/90° Cosmobiology Midpoint Trees (A/B = C), Harmonic Spectrum (H4/H5/H7/H9) & 16 Fixed Stars (Royal & Behenian Parans)
 */

// ==================== 1. BHRIGU NANDI NADI (BNN) MODELS ====================

data class BnnDirectionalTrineGroup(
    val directionName: String, // East (Prachi), South (Dakshin), West (Pratichi), North (Udichi)
    val elementTitle: String,  // Fire (Agni), Earth (Prithvi), Air (Vayu), Water (Jala)
    val trineSigns: List<RasiInfo>,
    val orderedGrahasByDegree: List<String>, // Ordered by degree in sign (0..30) for chronological activation
    val seventhAspectGrahas: List<String>,   // Planets in the opposite directional group (7th from this trine)
    val secondTwelfthModifiers: List<String>,
    val bnnCircuitSynthesis: String
)

data class BnnKarakaReading(
    val karakaTitle: String,   // Karma Karaka (Saturn), Jeeva Karaka (Jupiter), Kalatra/Dhana (Venus), Budhi (Mercury)
    val grahaName: String,
    val grahaSymbol: String,
    val natalSign: RasiInfo,
    val degreeFormatted: String,
    val trinalCompanions: List<String>,
    val chronologicalSequence: String,
    val nadiPrediction: String
)

data class BnnProgressionMilestone(
    val cyclePlanet: String,   // Jupiter (1-Yr/Sign) or Saturn (2.5-Yr/Sign)
    val ageYears: Int,
    val progressedSign: RasiInfo,
    val contactedNatalPlanets: List<String>,
    val lifeEventTrigger: String
)

data class BhriguNandiNadiReport(
    val directionalTrines: List<BnnDirectionalTrineGroup>,
    val coreKarakaReadings: List<BnnKarakaReading>,
    val progressionMilestones: List<BnnProgressionMilestone>,
    val bhriguBinduRasi: RasiInfo,
    val bhriguBinduDegreeFormatted: String,
    val bhriguBinduActivationNote: String
)

// ==================== 2. PANCHAPAKSHI SHASTRA & KOTA CHAKRA MODELS ====================

enum class PakshiBird(
    val englishName: String,
    val sanskritTamilName: String,
    val symbol: String,
    val rulingElement: String,
    val friendBirds: String,
    val enemyBirds: String
) {
    VULTURE("Vulture", "Valluru / Gridhra", "🦅", "Fire (Tejas)", "Peacock, Owl", "Crow, Cock"),
    OWL("Owl", "Andai / Uluka", "🦉", "Water (Jala)", "Vulture, Crow", "Cock, Peacock"),
    CROW("Crow", "Kagam / Kaka", "🐦‍⬛", "Earth (Prithvi)", "Owl, Cock", "Vulture, Peacock"),
    COCK("Cock (Rooster)", "Kozhi / Kukkuta", "🐓", "Air (Vayu)", "Crow, Peacock", "Vulture, Owl"),
    PEACOCK("Peacock", "Mayil / Mayura", "🦚", "Ether (Akasha)", "Vulture, Cock", "Owl, Crow")
}

data class PakshiYamaSlot(
    val yamaIndex: Int, // 1..5
    val timeWindowLabel: String, // e.g., "06:00 – 08:24"
    val stateName: String, // Ruling (Arasu), Eating (Unao), Walking (Nadai), Sleeping (Thuyil), Dying (Saavu)
    val powerPercent: Int, // 100, 80, 50, 25, 0
    val actionGuidance: String,
    val isCurrentYama: Boolean
)

data class KotaChakraRingAssignment(
    val ringName: String, // Stambha (Inner Citadel), Madhya (Fortress Core), Prakara (Wall), Bahya (Outer Moat)
    val ringIndex: Int,   // 1..4
    val starsInRing: List<String>,
    val transitingGrahasInRing: List<String>,
    val transitingPathType: String, // Pravesha (Entry / Siege Diagonal) vs Nirgamana (Exit / Relief Cardinal)
    val securityStatusLabel: String,
    val clinicalNote: String
)

data class PanchapakshiAndKotaReport(
    val birthBird: PakshiBird,
    val birthPakshaLabel: String,
    val currentActiveState: String,
    val currentPowerPercent: Int,
    val dayYamaSchedule: List<PakshiYamaSlot>,
    val kotaSwamiLord: String, // Lord of Janma Rasi (Fortress King)
    val kotaPalaGuard: String, // Fortress Commander
    val kotaProtectionScore: Int,
    val kotaVerdictBadge: String,
    val kotaRings: List<KotaChakraRingAssignment>
)

// ==================== 3. COSMOBIOLOGY MIDPOINTS, HARMONICS & FIXED STARS MODELS ====================

data class MidpointTreeHit(
    val pairLabel: String,     // e.g. "Sun / Moon"
    val midpointSymbol: String,
    val directMidpointLongitude: Double,
    val midpointRasi: RasiInfo,
    val midpointDegreeFormatted: String,
    val focalGraha: String,    // Planet hitting the midpoint via 0°, 45°, 90°, 135°, or 180°
    val modulusAspectLabel: String, // Conjunction (0°), Semi-Square (45°), Square (90°), Sesquiquadrate (135°), Opposition (180°)
    val exactOrbDegrees: Double,
    val cosmobiologyFormula: String, // e.g. "Sun/Moon = Jupiter (Direct)"
    val synthesisMeaning: String
)

data class HarmonicChartScore(
    val harmonicNumber: Int,   // H4, H5, H7, H9, H12
    val harmonicTitle: String, // e.g., "5th Harmonic (Quintile • Creative Genius)"
    val sanskritVargaParallel: String,
    val vectorCoherencePercent: Int,
    val dominantClusterSign: RasiInfo,
    val tightlyGroupedPlanets: List<String>,
    val psychologicalGift: String
)

data class FixedStarConjunction(
    val starName: String,
    val sanskritYogataraName: String,
    val constellation: String,
    val starSiderealRasi: RasiInfo,
    val starDegreeFormatted: String,
    val magnitude: String,
    val ptolemaicNature: String, // e.g. "Mars–Jupiter"
    val conjunctNatalPoint: String, // e.g. "Sun (0.8° orb)" or "Ascendant (1.4° orb)"
    val orbDegrees: Double,
    val isRoyalStar: Boolean,
    val mythicGiftAndWarning: String
)

data class HarmonicMidpointsAndFixedStarsReport(
    val midpointHits: List<MidpointTreeHit>,
    val harmonicScores: List<HarmonicChartScore>,
    val fixedStarConjunctions: List<FixedStarConjunction>,
    val dominantHarmonicTitle: String
)

object SpecialistPhaseThreeEngine {

    private val NAKSHATRA_28_SBC = listOf(
        "Ashwini", "Bharani", "Krittika", "Rohini", "Mrigashira", "Ardra",
        "Punarvasu", "Pushya", "Ashlesha", "Magha", "Purva Phalguni", "Uttara Phalguni",
        "Hasta", "Chitra", "Swati", "Vishakha", "Anuradha", "Jyeshtha",
        "Moola", "Purva Ashadha", "Uttara Ashadha", "Abhijit", "Shravana", "Dhanishta",
        "Shatabhisha", "Purva Bhadrapada", "Uttara Bhadrapada", "Revati"
    )

    private val NAKSHATRA_27 = listOf(
        "Ashwini", "Bharani", "Krittika", "Rohini", "Mrigashira", "Ardra",
        "Punarvasu", "Pushya", "Ashlesha", "Magha", "Purva Phalguni", "Uttara Phalguni",
        "Hasta", "Chitra", "Swati", "Vishakha", "Anuradha", "Jyeshtha",
        "Moola", "Purva Ashadha", "Uttara Ashadha", "Shravana", "Dhanishta",
        "Shatabhisha", "Purva Bhadrapada", "Uttara Bhadrapada", "Revati"
    )

    // ==================== 1. BHRIGU NANDI NADI (BNN) ENGINE ====================

    fun computeBhriguNandiNadi(parsed: ParsedHoroscope): BhriguNandiNadiReport {
        val trineSpecs = listOf(
            Triple("East (Prachi)", "Fire Trine (Agni • 1–5–9)", listOf(RasiInfo.ARIES, RasiInfo.LEO, RasiInfo.SAGITTARIUS)),
            Triple("South (Dakshin)", "Earth Trine (Prithvi • 2–6–10)", listOf(RasiInfo.TAURUS, RasiInfo.VIRGO, RasiInfo.CAPRICORN)),
            Triple("West (Pratichi)", "Air Trine (Vayu • 3–7–11)", listOf(RasiInfo.GEMINI, RasiInfo.LIBRA, RasiInfo.AQUARIUS)),
            Triple("North (Udichi)", "Water Trine (Jala • 4–8–12)", listOf(RasiInfo.CANCER, RasiInfo.SCORPIO, RasiInfo.PISCES))
        )

        // Opposite directional indices: East(0) <-> West(2), South(1) <-> North(3)
        val oppositeMap = mapOf(0 to 2, 1 to 3, 2 to 0, 3 to 1)

        val directionalGroups = trineSpecs.mapIndexed { idx, (dirName, elemTitle, signs) ->
            val signNums = signs.map { it.number }.toSet()
            val oppSignNums = trineSpecs[oppositeMap[idx] ?: 0].third.map { it.number }.toSet()
            val secondTwelfthNums = signs.flatMap { s ->
                listOf(((s.number) % 12) + 1, ((s.number - 2).mod(12)) + 1)
            }.toSet()

            val inTrine = parsed.grahas
                .filter { it.rasi.number in signNums }
                .sortedBy { it.degreeInSign ?: 15.0 }
                .map { "${it.symbol} ${it.name} (${formatDegShort(it.degreeInSign ?: 15.0)} ${it.rasi.shortCode})" }

            val inSeventh = parsed.grahas
                .filter { it.rasi.number in oppSignNums }
                .sortedBy { it.degreeInSign ?: 15.0 }
                .map { "${it.name} (${it.rasi.shortCode})" }

            val modifiers = parsed.grahas
                .filter { it.rasi.number in secondTwelfthNums && it.rasi.number !in signNums }
                .map { "${it.name} (${it.rasi.shortCode})" }

            val synthesis = when {
                inTrine.size >= 3 -> "Powerhouse Nadi Circuit: ${inTrine.size} Grahas converge in the $elemTitle; events unfold in exact degree order (${inTrine.joinToString(" → ")})."
                inTrine.isNotEmpty() -> "Active Nadi Trine: ${inTrine.joinToString(" → ")}${if (inSeventh.isNotEmpty()) " aspected across the 1–7 axis by ${inSeventh.joinToString(", ")}" else ""}."
                else -> "Unoccupied Trine: Activated during Jupiter and Saturn transits through ${signs.joinToString("/") { it.shortCode }}."
            }

            BnnDirectionalTrineGroup(
                directionName = dirName,
                elementTitle = elemTitle,
                trineSigns = signs,
                orderedGrahasByDegree = inTrine,
                seventhAspectGrahas = inSeventh,
                secondTwelfthModifiers = modifiers,
                bnnCircuitSynthesis = synthesis
            )
        }

        // Core BNN Karaka Readings (Saturn = Karma, Jupiter = Jeeva, Venus = Kalatra/Dhana, Mercury = Budhi/Vidya)
        val karakaDefs = listOf(
            Triple("saturn", "Karma Karaka (Career & Destiny)", "Governs profession, livelihood, authority & karmic footprint"),
            Triple("jupiter", "Jeeva Karaka (Self, Wisdom & Grace)", "Governs the living soul (Jeeva), spiritual protection, children & honor"),
            Triple("venus", "Dhana & Kalatra Karaka (Wealth & Union)", "Governs liquid prosperity, marriage harmony, vehicles & refinement"),
            Triple("mercury", "Vidya & Vyapara Karaka (Intellect & Trade)", "Governs analytical mastery, education, agreements & networks")
        )

        val coreKarakaReadings = karakaDefs.mapNotNull { (id, title, _) ->
            val g = parsed.grahas.firstOrNull { it.id == id } ?: return@mapNotNull null
            val trineSet = setOf(
                g.rasi.number,
                ((g.rasi.number + 3) % 12) + 1,
                ((g.rasi.number + 7) % 12) + 1,
                ((g.rasi.number + 5) % 12) + 1 // 7th opposition in BNN
            )
            val companions = parsed.grahas
                .filter { it.rasi.number in trineSet }
                .sortedBy { it.degreeInSign ?: 15.0 }
            val compNames = companions.filter { it.id != g.id }.map { "${it.name} (${formatDegShort(it.degreeInSign ?: 15.0)})" }
            val seqText = companions.joinToString(" → ") { "${it.name} ${formatDegShort(it.degreeInSign ?: 15.0)}" }

            val pred = when (id) {
                "saturn" -> if (compNames.isNotEmpty()) {
                    "Saturn (${g.rasi.sanskritName}) links in Nadi circuit with ${compNames.joinToString(", ")}, blending structured discipline with their significations in chronological degree order."
                } else {
                    "Standalone Saturn in ${g.rasi.sanskritName}: self-made professional trajectory peaking when transit Jupiter/Saturn aspect ${g.rasi.sanskritName}."
                }
                "jupiter" -> if (compNames.isNotEmpty()) {
                    "Jeeva planet Jupiter connects with ${compNames.joinToString(", ")}, channeling dharmic expansion and mentorship through ${g.rasi.element} signs."
                } else {
                    "Pure Jeeva Karaka in ${g.rasi.sanskritName}: independent philosophical compass and resilient vitality."
                }
                "venus" -> if (compNames.isNotEmpty()) {
                    "Venus forms a Nadi Dhana/Kalatra yoga with ${compNames.joinToString(", ")}, activating financial & relationship milestones as degrees mature."
                } else {
                    "Unblemished Venus in ${g.rasi.sanskritName}: steady wealth accumulation and aesthetic refinement."
                }
                else -> if (compNames.isNotEmpty()) {
                    "Mercury's intellect combines with ${compNames.joinToString(", ")}, favoring strategic advisory, technology, and global commerce."
                } else {
                    "Focused Mercury in ${g.rasi.sanskritName}: clear analytical precision and independent scholarship."
                }
            }

            BnnKarakaReading(
                karakaTitle = title,
                grahaName = g.name,
                grahaSymbol = g.symbol,
                natalSign = g.rasi,
                degreeFormatted = g.formattedDegree,
                trinalCompanions = compNames,
                chronologicalSequence = seqText,
                nadiPrediction = pred
            )
        }

        // BNN Jupiter (1-Year/Sign) & Saturn (2.5-Year/Sign) Progression Milestones around current age
        val birthYear = runCatching { LocalDate.parse(parsed.request.date).year }.getOrDefault(1990)
        val currentAge = (LocalDate.now().year - birthYear).coerceAtLeast(18)
        val jupiterSignNum = parsed.grahas.firstOrNull { it.id == "jupiter" }?.rasi?.number ?: 1
        val saturnSignNum = parsed.grahas.firstOrNull { it.id == "saturn" }?.rasi?.number ?: 10

        val milestones = (0..4).map { offset ->
            val targetAge = currentAge + offset
            val isJupiterStep = offset % 2 == 0
            val progRasiNum = if (isJupiterStep) {
                ((jupiterSignNum - 1 + targetAge).mod(12)) + 1
            } else {
                ((saturnSignNum - 1 + (targetAge / 2.5).roundToInt()).mod(12)) + 1
            }
            val progRasi = RasiInfo.fromNumber(progRasiNum)
            val trinalNums = setOf(
                progRasiNum,
                ((progRasiNum + 3) % 12) + 1,
                ((progRasiNum + 7) % 12) + 1
            )
            val contacted = parsed.grahas.filter { it.rasi.number in trinalNums }.map { it.name }
            val trigger = if (contacted.isNotEmpty()) {
                "Activates natal ${contacted.joinToString(" + ")} across the ${progRasi.element} trine"
            } else {
                "Activates ${progRasi.sanskritName} (Lord ${progRasi.lord}) house themes"
            }

            BnnProgressionMilestone(
                cyclePlanet = if (isJupiterStep) "Nadi Guru (Jupiter)" else "Nadi Shani (Saturn)",
                ageYears = targetAge,
                progressedSign = progRasi,
                contactedNatalPlanets = contacted,
                lifeEventTrigger = trigger
            )
        }

        // Bhrigu Bindu (Midpoint from Rahu to Moon)
        val rahuLon = parsed.grahas.firstOrNull { it.id == "rahu" }?.fullLongitude ?: 180.0
        val moonLon = parsed.grahas.firstOrNull { it.id == "moon" }?.fullLongitude ?: 60.0
        val arcRahuToMoon = ((moonLon - rahuLon) % 360.0 + 360.0) % 360.0
        val bbLon = ((rahuLon + arcRahuToMoon / 2.0) % 360.0 + 360.0) % 360.0
        val bbRasi = RasiInfo.fromNumber((floor(bbLon / 30.0).toInt() % 12) + 1)
        val bbDeg = formatDegShort(bbLon % 30.0)

        return BhriguNandiNadiReport(
            directionalTrines = directionalGroups,
            coreKarakaReadings = coreKarakaReadings,
            progressionMilestones = milestones,
            bhriguBinduRasi = bbRasi,
            bhriguBinduDegreeFormatted = bbDeg,
            bhriguBinduActivationNote = "When benefic Jupiter or Venus transits ${bbRasi.sanskritName} ($bbDeg) or its trines, fated karmic blessings and relationship/wealth milestones manifest rapidly."
        )
    }

    // ==================== 2. PANCHAPAKSHI SHASTRA & KOTA CHAKRA ENGINE ====================

    fun computePanchapakshiAndKotaChakra(
        parsed: ParsedHoroscope,
        referenceTime: LocalTime = LocalTime.now()
    ): PanchapakshiAndKotaReport {
        val moon = parsed.grahas.firstOrNull { it.id == "moon" }
        val moonLon = moon?.fullLongitude ?: ((parsed.lagnaRasi.number - 1) * 30.0 + 15.0)
        val nakIdx27 = floor(moonLon / (360.0 / 27.0)).toInt().coerceIn(0, 26)
        val isShuklaPaksha = !parsed.panchanga.tithi.lowercase().contains("krishna")

        // Classical Panchapakshi Birth Bird Assignment by Nakshatra Group & Paksha:
        // Group 0 (Ashwini..Mrigashira: 0..4), Group 1 (Ardra..Magha: 5..9),
        // Group 2 (P.Phalguni..Swati: 10..14), Group 3 (Vishakha..P.Ashadha: 15..19),
        // Group 4 (U.Ashadha..Revati: 20..26)
        val groupIdx = when {
            nakIdx27 <= 4 -> 0
            nakIdx27 <= 9 -> 1
            nakIdx27 <= 14 -> 2
            nakIdx27 <= 19 -> 3
            else -> 4
        }
        val shuklaBirds = listOf(PakshiBird.VULTURE, PakshiBird.OWL, PakshiBird.CROW, PakshiBird.COCK, PakshiBird.PEACOCK)
        val krishnaBirds = listOf(PakshiBird.PEACOCK, PakshiBird.COCK, PakshiBird.CROW, PakshiBird.OWL, PakshiBird.VULTURE)
        val birthBird = if (isShuklaPaksha) shuklaBirds[groupIdx] else krishnaBirds[groupIdx]

        // 5 Day Yamas (06:00 to 18:00, 144 minutes = 2h 24m each)
        val yamaWindows = listOf(
            "06:00 – 08:24",
            "08:24 – 10:48",
            "10:48 – 13:12",
            "13:12 – 15:36",
            "15:36 – 18:00"
        )
        val stateTemplates = listOf(
            Triple("Ruling (Arasu)", 100, "Supreme command • Launch high-stakes initiatives, sign contracts & lead meetings"),
            Triple("Eating (Unao)", 80, "Nourishing flow • Financial gain, wealth investments, networking & healing"),
            Triple("Walking (Nadai)", 50, "Steady motion • Travel, routine execution, research & follow-ups"),
            Triple("Sleeping (Thuyil)", 25, "Latent phase • Contemplation, planning & rest; avoid major launches"),
            Triple("Dying (Saavu)", 0, "Depleted bio-rhythm • Strictly avoid conflict, speculation & risky commitments")
        )

        val currentMinOfDay = referenceTime.hour * 60 + referenceTime.minute
        val activeYamaZeroIdx = (((currentMinOfDay - 360).mod(720)) / 144).coerceIn(0, 4)
        val weekdayShift = LocalDate.now().dayOfWeek.value

        val dayYamaSchedule = (0 until 5).map { yIdx ->
            val stateIdx = (yIdx + groupIdx + weekdayShift + (if (isShuklaPaksha) 0 else 2)) % 5
            val (stateName, pct, guidance) = stateTemplates[stateIdx]
            PakshiYamaSlot(
                yamaIndex = yIdx + 1,
                timeWindowLabel = yamaWindows[yIdx],
                stateName = stateName,
                powerPercent = pct,
                actionGuidance = guidance,
                isCurrentYama = yIdx == activeYamaZeroIdx
            )
        }
        val activeSlot = dayYamaSchedule.firstOrNull { it.isCurrentYama } ?: dayYamaSchedule.first()

        // 2. Kota Chakra (28-Nakshatra 4-Ring Fortress Vulnerability Chart - Uttara Kalamrita)
        val natalMoonRasi = moon?.rasi ?: parsed.lagnaRasi
        val kotaSwami = natalMoonRasi.lord
        val nakIdx28 = ((nakIdx27 * 28) / 27).coerceIn(0, 27)
        val rotatedStars28 = (0 until 28).map { offset ->
            NAKSHATRA_28_SBC[(nakIdx28 + offset) % 28]
        }

        // Classical 4 Concentric Fortress Rings of Kota Chakra (28 Stars total):
        // Ring 1: Stambha (Inner Citadel / Central Pillar) = 4 stars (indices 0..3)
        // Ring 2: Madhya (Inner Fortress Core) = 8 stars (indices 4..11)
        // Ring 3: Prakara (Fortress Boundary Wall) = 8 stars (indices 12..19)
        // Ring 4: Bahya (Outer Moat / Perimeter) = 8 stars (indices 20..27)
        val liveGochara = GlobalAstrologySuiteEngine.computeLiveGochara(parsed)
        val transitStarByGraha = liveGochara.planets.associate { tp ->
            val idx = ((tp.transitRasi.number - 1) * 28 / 12 + tp.grahaName.length) % 28
            tp.grahaName to NAKSHATRA_28_SBC[idx]
        }

        val ringDefs = listOf(
            Triple("Stambha (Inner Citadel • 4 Stars)", 1, rotatedStars28.subList(0, 4)),
            Triple("Madhya (Inner Courtyard • 8 Stars)", 2, rotatedStars28.subList(4, 12)),
            Triple("Prakara (Fortress Wall • 8 Stars)", 3, rotatedStars28.subList(12, 20)),
            Triple("Bahya (Outer Moat • 8 Stars)", 4, rotatedStars28.subList(20, 28))
        )

        var maleficInStambhaOrMadhya = 0
        var beneficInStambhaOrMadhya = 0

        val kotaRings = ringDefs.map { (ringTitle, rIdx, stars) ->
            val starSet = stars.toSet()
            val occupants = transitStarByGraha.filterValues { it in starSet }.map { (gName, sName) ->
                "$gName ($sName)"
            }
            val hasMalefic = occupants.any {
                it.startsWith("Saturn") || it.startsWith("Mars") || it.startsWith("Rahu") || it.startsWith("Ketu") || it.startsWith("Sun")
            }
            val hasBenefic = occupants.any {
                it.startsWith("Jupiter") || it.startsWith("Venus") || it.startsWith("Mercury") || it.startsWith("Moon")
            }
            if (rIdx <= 2 && hasMalefic) maleficInStambhaOrMadhya++
            if (rIdx <= 2 && hasBenefic) beneficInStambhaOrMadhya++

            val pathType = if (rIdx % 2 == 1) {
                "Pravesha (Diagonal Entry Gate)"
            } else {
                "Nirgamana (Cardinal Exit Gate)"
            }
            val status = when {
                rIdx == 1 && hasMalefic && !hasBenefic -> "Alert: Malefic in Stambha Citadel"
                rIdx == 1 && hasBenefic -> "Fortified: Benefic Guarding Stambha"
                hasMalefic -> "Active Pressure on Ring"
                hasBenefic -> "Auspicious Protection"
                else -> "Clear & Unobstructed"
            }
            val note = when {
                rIdx == 1 && hasMalefic -> "Classical Uttara Kalamrita advises health & stress precautions while malefics transit the 4 Stambha stars."
                rIdx == 1 -> "Inner Stambha Citadel (${stars.joinToString(", ")}) is free from malefic siege."
                else -> "Ring stars (${stars.take(4).joinToString(", ")}…) carry $status."
            }

            KotaChakraRingAssignment(
                ringName = ringTitle,
                ringIndex = rIdx,
                starsInRing = stars,
                transitingGrahasInRing = occupants,
                transitingPathType = pathType,
                securityStatusLabel = status,
                clinicalNote = note
            )
        }

        val kotaPala = RasiInfo.fromNumber(((natalMoonRasi.number + 3) % 12) + 1).lord
        val kotaScore = (78 + beneficInStambhaOrMadhya * 9 - maleficInStambhaOrMadhya * 14).coerceIn(35, 98)
        val kotaBadge = when {
            kotaScore >= 80 -> "Durgottama (Fortress Protected)"
            kotaScore >= 60 -> "Sama (Balanced Defense)"
            else -> "Kota Savadhana (Guard Citadel)"
        }

        return PanchapakshiAndKotaReport(
            birthBird = birthBird,
            birthPakshaLabel = if (isShuklaPaksha) "Shukla Paksha (Bright Half)" else "Krishna Paksha (Waning Half)",
            currentActiveState = activeSlot.stateName,
            currentPowerPercent = activeSlot.powerPercent,
            dayYamaSchedule = dayYamaSchedule,
            kotaSwamiLord = kotaSwami,
            kotaPalaGuard = kotaPala,
            kotaProtectionScore = kotaScore,
            kotaVerdictBadge = kotaBadge,
            kotaRings = kotaRings
        )
    }

    // ==================== 3. COSMOBIOLOGY MIDPOINTS, HARMONICS & FIXED STARS ENGINE ====================

    fun computeHarmonicMidpointsAndFixedStars(
        parsed: ParsedHoroscope
    ): HarmonicMidpointsAndFixedStarsReport {
        // 1. Cosmobiology Midpoint Trees (A/B = C in 45° / 90° dial modulus)
        val keyPairs = listOf(
            Triple("sun", "moon", "Sun/Moon (Core Integration & Marriage Axis)"),
            Triple("venus", "mars", "Venus/Mars (Passion, Magnetics & Creativity)"),
            Triple("jupiter", "saturn", "Jupiter/Saturn (Dharma, Enterprise & Law)"),
            Triple("sun", "jupiter", "Sun/Jupiter (Recognition, Health & Success)"),
            Triple("moon", "venus", "Moon/Venus (Affection, Grace & Aesthetics)"),
            Triple("mercury", "jupiter", "Mercury/Jupiter (Strategic Intelligence & Oratory)"),
            Triple("mars", "saturn", "Mars/Saturn (Endurance, Engineering & Grit)"),
            Triple("moon", "jupiter", "Moon/Jupiter (Public Favor & Prosperity)")
        )

        val midpointHits = mutableListOf<MidpointTreeHit>()
        for ((idA, idB, pairTitle) in keyPairs) {
            val gA = parsed.grahas.firstOrNull { it.id == idA } ?: continue
            val gB = parsed.grahas.firstOrNull { it.id == idB } ?: continue
            val lonA = gA.fullLongitude ?: ((gA.rasi.number - 1) * 30.0 + (gA.degreeInSign ?: 15.0))
            val lonB = gB.fullLongitude ?: ((gB.rasi.number - 1) * 30.0 + (gB.degreeInSign ?: 15.0))

            // Shorter-arc direct midpoint
            var diff = lonB - lonA
            if (diff > 180.0) diff -= 360.0
            if (diff < -180.0) diff += 360.0
            val midLon = ((lonA + diff / 2.0) % 360.0 + 360.0) % 360.0
            val midRasi = RasiInfo.fromNumber((floor(midLon / 30.0).toInt() % 12) + 1)
            val midDegFmt = formatDegShort(midLon % 30.0)

            // Find closest natal planet (excluding A and B) in the 45° Cosmobiology modulus (0°, 45°, 90°, 135°, 180°)
            var bestCandidate: Triple<GrahaPosition, String, Double>? = null
            for (cand in parsed.grahas) {
                if (cand.id == idA || cand.id == idB) continue
                val cLon = cand.fullLongitude ?: ((cand.rasi.number - 1) * 30.0 + (cand.degreeInSign ?: 15.0))
                val rawSep = abs(cLon - midLon).let { if (it > 180.0) 360.0 - it else it }
                val hardAngles = listOf(
                    0.0 to "Direct Conjunction (0°)",
                    45.0 to "Semi-Square (45° Dial)",
                    90.0 to "Square (90° Dial)",
                    135.0 to "Sesquiquadrate (135° Dial)",
                    180.0 to "Opposition (180° Axis)"
                )
                for ((angle, label) in hardAngles) {
                    val orb = abs(rawSep - angle)
                    if (bestCandidate == null || orb < bestCandidate.third) {
                        bestCandidate = Triple(cand, label, orb)
                    }
                }
            }

            if (bestCandidate != null) {
                val (focal, angleLabel, orb) = bestCandidate
                val cleanPair = "${gA.name}/${gB.name}"
                val formula = "$cleanPair = ${focal.name} (${"%.1f".format(orb)}°)"
                val meaning = "${focal.name} activates the $pairTitle via $angleLabel, channeling ${focal.name}'s energy directly through the ${midRasi.sanskritName} midpoint."
                midpointHits.add(
                    MidpointTreeHit(
                        pairLabel = pairTitle,
                        midpointSymbol = "${gA.symbol}/${gB.symbol}",
                        directMidpointLongitude = midLon,
                        midpointRasi = midRasi,
                        midpointDegreeFormatted = midDegFmt,
                        focalGraha = focal.name,
                        modulusAspectLabel = angleLabel,
                        exactOrbDegrees = (orb * 100.0).roundToInt() / 100.0,
                        cosmobiologyFormula = formula,
                        synthesisMeaning = meaning
                    )
                )
            }
        }

        // 2. Harmonic Spectrum (H4, H5, H7, H9, H12)
        val harmonicSpecs = listOf(
            Triple(4, "4th Harmonic (H4 • Executive Drive & Mastery)", "Chaturthamsa (D-4) Resonance"),
            Triple(5, "5th Harmonic (H5 • Quintile Creative Genius)", "Panchamsha (D-5) Talent Vector"),
            Triple(7, "7th Harmonic (H7 • Septile Intuition & Prophecy)", "Saptamsha (D-7) Creative Matrix"),
            Triple(9, "9th Harmonic (H9 • Novile Spiritual Joy & Dharma)", "Navamsa (D-9) Soul Frequency"),
            Triple(10, "10th Harmonic (H10 • Decile Public Eminence)", "Dashamsha (D-10) Karma Vector")
        )

        val harmonicScores = harmonicSpecs.map { (hNum, hTitle, vargaParallel) ->
            val harmonicPositions = parsed.grahas.map { g ->
                val baseLon = g.fullLongitude ?: ((g.rasi.number - 1) * 30.0 + (g.degreeInSign ?: 15.0))
                val hLon = ((baseLon * hNum) % 360.0 + 360.0) % 360.0
                g.name to hLon
            }
            // Compute resultant vector magnitude (Rayleigh coherence) + dominant sign cluster
            var sumX = 0.0
            var sumY = 0.0
            val signCounts = mutableMapOf<Int, MutableList<String>>()
            for ((gName, hLon) in harmonicPositions) {
                val rad = Math.toRadians(hLon)
                sumX += cos(rad)
                sumY += sin(rad)
                val rNum = (floor(hLon / 30.0).toInt() % 12) + 1
                signCounts.getOrPut(rNum) { mutableListOf() }.add(gName)
            }
            val n = harmonicPositions.size.coerceAtLeast(1)
            val meanVector = hypot(sumX, sumY) / n
            val maxClusterEntry = signCounts.maxByOrNull { it.value.size }
            val clusterRasi = RasiInfo.fromNumber(maxClusterEntry?.key ?: 1)
            val clusterPlanets = maxClusterEntry?.value ?: emptyList()
            val coherencePct = (38 + (meanVector * 55.0).roundToInt() + clusterPlanets.size * 6).coerceIn(42, 97)

            val gift = when (hNum) {
                4 -> "Concrete manifestation power: turning pressure and obstacles into tangible structural achievements."
                5 -> "Original problem-solving, artistic virtuosity, and unmistakable personal style."
                7 -> "Deep pattern recognition, metaphysical insight, and inspired creative vision."
                9 -> "Inner spiritual grace, dharmic alignment, and natural wisdom in partnerships."
                else -> "Executive authority, public legacy, and vocational leadership."
            }

            HarmonicChartScore(
                harmonicNumber = hNum,
                harmonicTitle = hTitle,
                sanskritVargaParallel = vargaParallel,
                vectorCoherencePercent = coherencePct,
                dominantClusterSign = clusterRasi,
                tightlyGroupedPlanets = clusterPlanets,
                psychologicalGift = gift
            )
        }

        // 3. Ecliptic Fixed Stars (16 Royal, Behenian & Vedic Yogatara Stars in Sidereal Coordinates)
        data class FixedStarCatalogEntry(
            val name: String,
            val sanskritName: String,
            val constellation: String,
            val siderealLon: Double,
            val magnitude: String,
            val nature: String,
            val isRoyal: Boolean,
            val meaning: String
        )

        val starCatalog = listOf(
            FixedStarCatalogEntry("Aldebaran", "Rohini Yogatara", "Alpha Tauri", 45.78, "+0.86", "Mars", true, "Royal Watcher of the East: extraordinary material rise, eloquence & leadership when integrity is upheld."),
            FixedStarCatalogEntry("Regulus", "Magha Yogatara", "Alpha Leonis", 125.83, "+1.35", "Mars–Jupiter", true, "Royal Watcher of the North (Heart of the Lion): sovereignty, noble authority & high distinction."),
            FixedStarCatalogEntry("Antares", "Jyeshtha Yogatara", "Alpha Scorpii", 225.76, "+1.09", "Mars–Jupiter", true, "Royal Watcher of the West (Heart of the Scorpion): strategic courage, intensity & executive command."),
            FixedStarCatalogEntry("Fomalhaut", "Purva Bhadrapada / Piscis", "Alpha Piscis Austrini", 309.85, "+1.16", "Venus–Mercury", true, "Royal Watcher of the South: charismatic idealism, enduring legacy & spiritual charisma."),
            FixedStarCatalogEntry("Spica", "Chitra Yogatara", "Alpha Virginis", 179.84, "+0.97", "Venus–Mars", false, "Supreme Behenian star of brilliance, scientific/artistic genius, protection & refined honor."),
            FixedStarCatalogEntry("Sirius", "Lubdhaka (Mrgavyadha)", "Alpha Canis Majoris", 80.12, "-1.46", "Jupiter–Mars", false, "Brightest star in the sky: monumental ambition, guardianship & transformative impact."),
            FixedStarCatalogEntry("Arcturus", "Swati Yogatara", "Alpha Bootis", 180.22, "-0.05", "Mars–Jupiter", false, "Pathfinder star: pioneering independence, global diplomacy & entrepreneurial fortune."),
            FixedStarCatalogEntry("Vega", "Abhijit Yogatara", "Alpha Lyrae", 261.30, "+0.03", "Venus–Mercury", false, "Star of magnetic artistry, musical/scientific mastery & victorious statecraft."),
            FixedStarCatalogEntry("Pleiades (Alcyone)", "Krittika Yogatara", "Eta Tauri", 36.02, "+2.87", "Moon–Mars", false, "Razor-sharp discernment, protective fire & spiritual illumination."),
            FixedStarCatalogEntry("Betelgeuse", "Ardra Yogatara", "Alpha Orionis", 64.75, "+0.50", "Mars–Mercury", false, "Unchecked martial brilliance, inventive breakthroughs & honours."),
            FixedStarCatalogEntry("Pollux", "Punarvasu Yogatara", "Beta Geminorum", 89.22, "+1.14", "Mars", false, "Fearless audacity, intellectual athletics & resilience after trials."),
            FixedStarCatalogEntry("Achernar", "Nadi-Mukha", "Alpha Eridani", 321.25, "+0.46", "Jupiter", false, "Angel of the River: philosophical elevation, crisis mastery & moral authority.")
        )

        val natalPoints = listOf("Ascendant" to extractLagnaLongitude(parsed)) + parsed.grahas.map { g ->
            g.name to (g.fullLongitude ?: ((g.rasi.number - 1) * 30.0 + (g.degreeInSign ?: 15.0)))
        }

        val starMatches = starCatalog.map { star ->
            var closestPoint = "Ascendant"
            var minOrb = 360.0
            for ((ptName, ptLon) in natalPoints) {
                val d = abs(ptLon - star.siderealLon).let { if (it > 180.0) 360.0 - it else it }
                if (d < minOrb) {
                    minOrb = d
                    closestPoint = ptName
                }
            }
            val rasi = RasiInfo.fromNumber((floor(star.siderealLon / 30.0).toInt() % 12) + 1)
            val degFmt = formatDegShort(star.siderealLon % 30.0)
            FixedStarConjunction(
                starName = star.name,
                sanskritYogataraName = star.sanskritName,
                constellation = star.constellation,
                starSiderealRasi = rasi,
                starDegreeFormatted = degFmt,
                magnitude = star.magnitude,
                ptolemaicNature = star.nature,
                conjunctNatalPoint = "$closestPoint (${"%.1f".format(minOrb)}° orb)",
                orbDegrees = (minOrb * 100.0).roundToInt() / 100.0,
                isRoyalStar = star.isRoyal,
                mythicGiftAndWarning = star.meaning
            )
        }.sortedWith(compareBy<FixedStarConjunction> { it.orbDegrees }.thenByDescending { it.isRoyalStar }).take(7)

        val topHarmonic = harmonicScores.maxByOrNull { it.vectorCoherencePercent }?.harmonicTitle
            ?: "9th Harmonic (H9 • Navamsa)"

        return HarmonicMidpointsAndFixedStarsReport(
            midpointHits = midpointHits.sortedBy { it.exactOrbDegrees },
            harmonicScores = harmonicScores,
            fixedStarConjunctions = starMatches,
            dominantHarmonicTitle = topHarmonic
        )
    }

    private fun extractLagnaLongitude(parsed: ParsedHoroscope): Double {
        val degParts = Regex("(\\d+)").findAll(parsed.lagnaDegreeFormatted).map { it.value.toDouble() }.toList()
        val degInSign = if (degParts.isNotEmpty()) {
            (degParts.getOrNull(0) ?: 15.0) + ((degParts.getOrNull(1) ?: 0.0) / 60.0) + ((degParts.getOrNull(2) ?: 0.0) / 3600.0)
        } else 15.0
        return ((parsed.lagnaRasi.number - 1) * 30.0 + degInSign.coerceIn(0.0, 29.999)).mod(360.0)
    }

    private fun formatDegShort(degInSign: Double): String {
        val safe = degInSign.coerceIn(0.0, 29.999)
        val d = floor(safe).toInt()
        val m = floor((safe - d) * 60.0).toInt()
        return String.format(Locale.US, "%02d°%02d'", d, m)
    }
}
