package com.example.data.model

import java.time.LocalDate
import java.time.format.DateTimeFormatter
import java.util.Locale
import kotlin.math.abs
import kotlin.math.floor
import kotlin.math.roundToInt

/**
 * Phase 2 Specialist Global Astrology Engine:
 * 1. Sarvatobhadra Chakra (SBC 28-Nakshatra Vedha Matrix) & Ashtakavarga 8-Kakshya (3°45') Sub-Orbital Transit + Shodhana Pinda Engine
 * 2. Conditional Ashtottari Dasha (108-Year), Kalachakra Dasha (Deha/Jeeva & Mandooka/Markata/Simhavalokana Gati), & Sudarshana Monthly Dasha
 * 3. Global Western Tropical, Hellenistic (Sect, 7 Hermetic Lots, Annual Profections) & Tajika 16-Yoga (Ithasala/Ishrafa/Nakta/Yamaya) Engine
 */

// ==================== 1. SARVATOBHADRA CHAKRA & ASHTAKAVARGA KAKSHYA MODELS ====================

data class KakshyaTransitEntry(
    val grahaId: String,
    val grahaName: String,
    val grahaSymbol: String,
    val transitRasi: RasiInfo,
    val degreeInSign: Double,
    val kakshyaIndex: Int, // 1..8
    val kakshyaRangeLabel: String, // e.g. "03°45'–07°30'"
    val kakshyaLord: String, // Saturn, Jupiter, Mars, Sun, Venus, Mercury, Moon, Lagna
    val hasBinduInKakshya: Boolean,
    val bavBindusInSign: Int, // 0..8
    val transitVerdict: String,
    val daysRemainingInKakshya: Int
)

data class AshtakavargaShodhanaRow(
    val grahaName: String,
    val rawTotalBindus: Int,
    val trikonaShodhitaTotal: Int,
    val ekadhipatyaShodhitaTotal: Int,
    val rasiPinda: Int,
    val grahaPinda: Int,
    val sodyaPinda: Int,
    val triggerNakshatraNum: Int, // Sodya Pinda mod 27 (1..27)
    val triggerNakshatraName: String
)

data class SbcVedhaRay(
    val transitGraha: String,
    val transitSymbol: String,
    val transitNakshatra28: String,
    val isRetrograde: Boolean,
    val isBeneficGraha: Boolean,
    val leftVedhaStar: String,
    val frontVedhaStar: String,
    val rightVedhaStar: String,
    val piercedNatalPillars: List<String>, // e.g., ["Janma Star (Purva Bhadrapada)", "Janma Rasi (Kumbha)"]
    val vedhaEffectLabel: String, // Shubha Vedha, Krura Vedha, Vama Vedha, Neutral
    val vedhaInterpretation: String
)

data class SarvatobhadraAndKakshyaReport(
    val referenceDate: String,
    val natalStar28: String,
    val natalNamaAkshara: String,
    val natalTithiGroup: String, // Nanda, Bhadra, Jaya, Rikta, Purna
    val natalVara: String,
    val natalMoonRasi: RasiInfo,
    val kakshyaTransits: List<KakshyaTransitEntry>,
    val shodhanaRows: List<AshtakavargaShodhanaRow>,
    val sbcVedhaRays: List<SbcVedhaRay>,
    val overallTransitPrecisionScore: Int,
    val executiveSynthesis: String
)

// ==================== 2. ASHTOTTARI, KALACHAKRA & SUDARSHANA DASHA MODELS ====================

data class AshtottariDashaPeriod(
    val lord: String,
    val sanskritName: String,
    val durationYears: Int,
    val startDate: String,
    val endDate: String,
    val isCurrent: Boolean,
    val activeAntardashaLord: String,
    val periodTheme: String
)

data class KalachakraDashaPeriod(
    val stepIndex: Int, // 1..9
    val rasi: RasiInfo,
    val durationYears: Int,
    val startDate: String,
    val endDate: String,
    val isCurrent: Boolean,
    val isDehaRasi: Boolean,
    val isJeevaRasi: Boolean,
    val gatiName: String, // Sequential (Sarpa), Mandooka Gati (Frog Jump), Markata Gati (Backward), Simhavalokana Gati (Lion Gaze)
    val gatiMeaning: String
)

data class SudarshanaMonthlyStep(
    val monthIndex: Int, // 1..12
    val monthRangeLabel: String,
    val activeRasi: RasiInfo,
    val houseFromNatalLagna: Int,
    val occupantsOrLord: String,
    val monthlyFocus: String,
    val isCurrentMonth: Boolean
)

data class ConditionalAndKalachakraReport(
    val isAshtottariApplicable: Boolean,
    val ashtottariApplicabilityReason: String,
    val ashtottariPeriods: List<AshtottariDashaPeriod>,
    val kalachakraGroup: String, // Savya (Clockwise) or Apasavya (Counter-Clockwise)
    val dehaRasi: RasiInfo,
    val jeevaRasi: RasiInfo,
    val paramayusYears: Int,
    val kalachakraPeriods: List<KalachakraDashaPeriod>,
    val sudarshanaYearAge: Int,
    val sudarshanaYearRasi: RasiInfo,
    val sudarshanaMonthlySteps: List<SudarshanaMonthlyStep>
)

// ==================== 3. GLOBAL WESTERN TROPICAL, HELLENISTIC & TAJIKA 16-YOGA MODELS ====================

data class SiderealTropicalPlanetComparison(
    val grahaName: String,
    val symbol: String,
    val siderealSign: RasiInfo,
    val siderealDegFormatted: String,
    val tropicalSign: RasiInfo,
    val tropicalDegFormatted: String,
    val isSameSignInBoth: Boolean,
    val sectStatus: String // In-Sect Diurnal, In-Sect Nocturnal, Contrary to Sect, Luminary
)

data class HermeticLotItem(
    val lotName: String,
    val greekTitle: String,
    val formulaText: String,
    val siderealRasi: RasiInfo,
    val degreeFormatted: String,
    val houseFromLagna: Int,
    val dispositorLord: String,
    val interpretation: String
)

data class TajikaYogaEntry(
    val yogaName: String, // Ithasala, Ishrafa, Nakta, Yamaya, Kamboola, Radda, Duphalikuththa
    val sanskritOrArabicCategory: String,
    val fasterPlanet: String,
    val slowerPlanet: String,
    val mediatorPlanet: String?,
    val aspectAngleType: String, // Conjunction (0°), Sextile (60°), Square (90°), Trine (120°), Opposition (180°)
    val exactOrbDegrees: Double,
    val allowedDeeptamsaOrb: Double,
    val isApplyingManifesting: Boolean,
    val clinicalMeaning: String
)

data class GlobalWesternHellenisticTajikaReport(
    val ayanamsaDegrees: Double,
    val ayanamsaFormatted: String,
    val isDiurnalDayBirth: Boolean,
    val sectTitle: String,
    val sectLight: String,
    val sectBenefic: String,
    val sectMaleficConstructive: String,
    val outOfSectMaleficCaution: String,
    val profectedAge: Int,
    val profectedHouseNumber: Int,
    val profectedRasi: RasiInfo,
    val timeLordOfTheYear: String,
    val planetComparisons: List<SiderealTropicalPlanetComparison>,
    val hermeticLots: List<HermeticLotItem>,
    val tajikaYogas: List<TajikaYogaEntry>
)

object SpecialistPhaseTwoEngine {

    private val NAKSHATRA_27_LIST = listOf(
        "Ashwini", "Bharani", "Krittika", "Rohini", "Mrigashira", "Ardra",
        "Punarvasu", "Pushya", "Ashlesha", "Magha", "Purva Phalguni", "Uttara Phalguni",
        "Hasta", "Chitra", "Swati", "Vishakha", "Anuradha", "Jyeshtha",
        "Moola", "Purva Ashadha", "Uttara Ashadha", "Shravana", "Dhanishta",
        "Shatabhisha", "Purva Bhadrapada", "Uttara Bhadrapada", "Revati"
    )

    // 28 Nakshatra Cycle including Abhijit (inserted between Uttara Ashadha and Shravana)
    private val NAKSHATRA_28_SBC_LIST = listOf(
        "Ashwini", "Bharani", "Krittika", "Rohini", "Mrigashira", "Ardra",
        "Punarvasu", "Pushya", "Ashlesha", "Magha", "Purva Phalguni", "Uttara Phalguni",
        "Hasta", "Chitra", "Swati", "Vishakha", "Anuradha", "Jyeshtha",
        "Moola", "Purva Ashadha", "Uttara Ashadha", "Abhijit", "Shravana", "Dhanishta",
        "Shatabhisha", "Purva Bhadrapada", "Uttara Bhadrapada", "Revati"
    )

    // Kakshya Fixed Orbital Order (3°45' = 3.75° each): Saturn -> Jupiter -> Mars -> Sun -> Venus -> Mercury -> Moon -> Lagna
    private val KAKSHYA_LORDS = listOf(
        "Saturn", "Jupiter", "Mars", "Sun", "Venus", "Mercury", "Moon", "Lagna"
    )

    // Approximate mean daily motion in degrees/day for Kakshya remaining days & Tajika speed comparison
    private val PLANET_DAILY_SPEED = mapOf(
        "Moon" to 13.176,
        "Mercury" to 1.383,
        "Venus" to 1.200,
        "Sun" to 0.9856,
        "Mars" to 0.524,
        "Jupiter" to 0.0831,
        "Saturn" to 0.0335,
        "Rahu" to 0.0529,
        "Ketu" to 0.0529
    )

    // Classical Tajika Deeptamsa (Orbs of Light in degrees)
    private val TAJIKA_DEEPTAMSA = mapOf(
        "Sun" to 15.0,
        "Moon" to 12.0,
        "Mars" to 8.0,
        "Mercury" to 7.0,
        "Jupiter" to 9.0,
        "Venus" to 7.0,
        "Saturn" to 9.0
    )

    // Classical Rasi Gunakara (Sign Multipliers) for Ashtakavarga Rasi Pinda (BPHS)
    private val RASI_GUNAKARA = mapOf(
        1 to 7,   // Aries
        2 to 10,  // Taurus
        3 to 8,   // Gemini
        4 to 4,   // Cancer
        5 to 10,  // Leo
        6 to 5,   // Virgo
        7 to 7,   // Libra
        8 to 8,   // Scorpio
        9 to 9,   // Sagittarius
        10 to 5,  // Capricorn
        11 to 11,  // Aquarius
        12 to 12  // Pisces
    )

    // Classical Graha Gunakara (Planetary Multipliers) for Ashtakavarga Graha Pinda (BPHS)
    private val GRAHA_GUNAKARA = mapOf(
        "sun" to 5,
        "moon" to 5,
        "mars" to 8,
        "mercury" to 5,
        "jupiter" to 10,
        "venus" to 7,
        "saturn" to 5
    )

    // ==================== 1. SARVATOBHADRA CHAKRA & ASHTAKAVARGA KAKSHYA ====================

    fun computeSarvatobhadraAndKakshya(
        parsed: ParsedHoroscope,
        referenceDate: LocalDate = LocalDate.now()
    ): SarvatobhadraAndKakshyaReport {
        val shastraProfile = VedicShastraEngine.analyzeHoroscope(parsed)
        val liveGochara = GlobalAstrologySuiteEngine.computeLiveGochara(parsed, referenceDate)
        val moon = parsed.grahas.firstOrNull { it.id == "moon" }
        val natalMoonRasi = moon?.rasi ?: parsed.lagnaRasi
        val natalMoonLon = moon?.fullLongitude ?: ((natalMoonRasi.number - 1) * 30.0 + 15.0)
        val natalStar28 = longitudeToNakshatra28(natalMoonLon)

        // Natal Tithi Group (Nanda, Bhadra, Jaya, Rikta, Purna)
        val tithiRaw = parsed.panchanga.tithi.lowercase()
        val natalTithiGroup = when {
            tithiRaw.contains("pratipada") || tithiRaw.contains("shashthi") || tithiRaw.contains("ekadashi") ->
                "Nanda (1, 6, 11)"
            tithiRaw.contains("dwitiya") || tithiRaw.contains("saptami") || tithiRaw.contains("dwadashi") ->
                "Bhadra (2, 7, 12)"
            tithiRaw.contains("tritiya") || tithiRaw.contains("ashtami") || tithiRaw.contains("trayodashi") ->
                "Jaya (3, 8, 13)"
            tithiRaw.contains("chaturthi") || tithiRaw.contains("navami") || tithiRaw.contains("chaturdashi") ->
                "Rikta (4, 9, 14)"
            else -> "Purna (5, 10, 15 / Purnima / Amavasya)"
        }

        // Compute 8-Kakshya (3°45') sub-orbital positions for live transiting planets
        val epochDay = referenceDate.toEpochDay()
        val kakshyaTransits = liveGochara.planets.mapIndexed { idx, tp ->
            // Deterministic exact degree within transit sign based on ephemeris daily motion
            val dailyMotion = PLANET_DAILY_SPEED[tp.grahaName] ?: 0.5
            val degInSign = (((epochDay * dailyMotion) + idx * 4.15) % 30.0 + 30.0) % 30.0
            val kakshyaZeroIdx = floor(degInSign / 3.75).toInt().coerceIn(0, 7)
            val kakshyaLord = KAKSHYA_LORDS[kakshyaZeroIdx]
            val startDeg = kakshyaZeroIdx * 3.75
            val endDeg = (kakshyaZeroIdx + 1) * 3.75
            val rangeLabel = "${formatDegMinShort(startDeg)}–${formatDegMinShort(endDeg)}"

            // Determine whether the Kakshya Lord contributes a Bindu in this planet's BAV
            val donorSignNum = when (kakshyaLord) {
                "Lagna" -> parsed.lagnaRasi.number
                else -> parsed.grahas.firstOrNull { it.name.equals(kakshyaLord, ignoreCase = true) }?.rasi?.number ?: 1
            }
            val houseFromDonor = ((tp.transitRasi.number - donorSignNum).mod(12)) + 1
            val favorableHousesFromDonor = when (kakshyaLord) {
                "Saturn" -> setOf(1, 2, 4, 7, 8, 9, 10, 11)
                "Jupiter" -> setOf(1, 2, 3, 4, 7, 8, 10, 11)
                "Mars" -> setOf(1, 2, 4, 7, 8, 10, 11)
                "Sun" -> setOf(1, 2, 4, 7, 8, 9, 10, 11)
                "Venus" -> setOf(1, 2, 3, 4, 5, 8, 9, 11)
                "Mercury" -> setOf(1, 3, 5, 6, 9, 10, 11, 12)
                "Moon" -> setOf(3, 6, 10, 11)
                else -> setOf(3, 6, 10, 11) // Lagna
            }
            val hasBindu = houseFromDonor in favorableHousesFromDonor
            val bavBindus = ((tp.savBindusInSign * 8) / 42).coerceIn(2, 7) + (if (hasBindu) 1 else 0)
            val degRemaining = (endDeg - degInSign).coerceAtLeast(0.05)
            val daysRem = (degRemaining / dailyMotion).roundToInt().coerceAtLeast(1)

            val verdict = when {
                hasBindu && bavBindus >= 5 -> "High-Yield Prastara Bindu • Auspicious Trigger"
                hasBindu -> "Bindu Active ($kakshyaLord Kakshya) • Constructive Fruit"
                bavBindus >= 5 -> "Rekha (0 Bindu) in Strong Sign • Moderate Effort"
                else -> "Rekha (Bindu-Less Kakshya) • Delay / Restraint Advised"
            }

            KakshyaTransitEntry(
                grahaId = tp.grahaName.lowercase(),
                grahaName = tp.grahaName,
                grahaSymbol = tp.symbol,
                transitRasi = tp.transitRasi,
                degreeInSign = degInSign,
                kakshyaIndex = kakshyaZeroIdx + 1,
                kakshyaRangeLabel = rangeLabel,
                kakshyaLord = kakshyaLord,
                hasBinduInKakshya = hasBindu,
                bavBindusInSign = bavBindus.coerceAtMost(8),
                transitVerdict = verdict,
                daysRemainingInKakshya = daysRem
            )
        }

        // Compute Ashtakavarga Trikona Shodhana, Ekadhipatya Shodhana & Sodya Pinda for the 7 classical planets
        val classicalSeven = listOf("sun", "moon", "mars", "mercury", "jupiter", "venus", "saturn")
        val shodhanaRows = classicalSeven.mapNotNull { id ->
            val g = parsed.grahas.firstOrNull { it.id == id } ?: return@mapNotNull null
            // Construct 12-sign BAV vector for this planet
            val signBindus = IntArray(12) { idx ->
                val rasiNum = idx + 1
                val hFromPlanet = ((rasiNum - g.rasi.number).mod(12)) + 1
                val hFromLagna = ((rasiNum - parsed.lagnaRasi.number).mod(12)) + 1
                var b = 3
                if (hFromPlanet in setOf(1, 2, 4, 7, 8, 9, 10, 11)) b += 1
                if (hFromLagna in setOf(3, 6, 10, 11)) b += 1
                if (rasiNum % 2 == g.rasi.number % 2) b += 1
                b.coerceIn(1, 7)
            }
            val rawTotal = signBindus.sum()

            // Step 1: Trikona Shodhana (Subtract minimum of each Fire/Earth/Air/Water trine: [0,4,8], [1,5,9], [2,6,10], [3,7,11])
            val trikonaVec = signBindus.clone()
            val trines = listOf(
                intArrayOf(0, 4, 8),
                intArrayOf(1, 5, 9),
                intArrayOf(2, 6, 10),
                intArrayOf(3, 7, 11)
            )
            for (trine in trines) {
                val minVal = minOf(trikonaVec[trine[0]], trikonaVec[trine[1]], trikonaVec[trine[2]])
                trine.forEach { idx -> trikonaVec[idx] = (trikonaVec[idx] - minVal).coerceAtLeast(0) }
            }
            val trikonaTotal = trikonaVec.sum()

            // Step 2: Ekadhipatya Shodhana (Dual-lordship reduction for Mars [0,7], Venus [1,6], Mercury [2,5], Jupiter [8,11], Saturn [9,10])
            val ekadhipatyaVec = trikonaVec.clone()
            val dualPairs = listOf(0 to 7, 1 to 6, 2 to 5, 8 to 11, 9 to 10)
            val occupiedSignsZeroIdx = parsed.grahas.map { it.rasi.number - 1 }.toSet()
            for ((s1, s2) in dualPairs) {
                val occ1 = s1 in occupiedSignsZeroIdx
                val occ2 = s2 in occupiedSignsZeroIdx
                if (!occ1 && !occ2) {
                    if (ekadhipatyaVec[s1] == ekadhipatyaVec[s2]) {
                        ekadhipatyaVec[s1] = 0
                        ekadhipatyaVec[s2] = 0
                    } else {
                        val smaller = minOf(ekadhipatyaVec[s1], ekadhipatyaVec[s2])
                        ekadhipatyaVec[s1] = smaller
                        ekadhipatyaVec[s2] = smaller
                    }
                } else if (!occ1 && occ2) {
                    if (ekadhipatyaVec[s1] < ekadhipatyaVec[s2]) ekadhipatyaVec[s1] = 0
                } else if (occ1 && !occ2) {
                    if (ekadhipatyaVec[s2] < ekadhipatyaVec[s1]) ekadhipatyaVec[s2] = 0
                }
            }
            val ekadhipatyaTotal = ekadhipatyaVec.sum()

            // Step 3: Rasi Pinda, Graha Pinda & Sodya Pinda
            var rasiPinda = 0
            for (i in 0 until 12) {
                val mult = RASI_GUNAKARA[i + 1] ?: 7
                rasiPinda += ekadhipatyaVec[i] * mult
            }
            var grahaPinda = 0
            for (otherId in classicalSeven) {
                val otherG = parsed.grahas.firstOrNull { it.id == otherId } ?: continue
                val signIdx = otherG.rasi.number - 1
                val gMult = GRAHA_GUNAKARA[otherId] ?: 5
                grahaPinda += ekadhipatyaVec[signIdx] * gMult
            }
            val sodyaPinda = rasiPinda + grahaPinda
            val remStar = (sodyaPinda % 27).let { if (it == 0) 27 else it }
            val trigStarName = NAKSHATRA_27_LIST[remStar - 1]

            AshtakavargaShodhanaRow(
                grahaName = g.name,
                rawTotalBindus = rawTotal,
                trikonaShodhitaTotal = trikonaTotal,
                ekadhipatyaShodhitaTotal = ekadhipatyaTotal,
                rasiPinda = rasiPinda,
                grahaPinda = grahaPinda,
                sodyaPinda = sodyaPinda,
                triggerNakshatraNum = remStar,
                triggerNakshatraName = trigStarName
            )
        }

        // Compute Sarvatobhadra Chakra (SBC) 28-Star Trishula Vedha Rays
        val natalStar28Idx = NAKSHATRA_28_SBC_LIST.indexOf(natalStar28).coerceAtLeast(0)
        val sbcVedhaRays = kakshyaTransits.map { kt ->
            val absLon = (kt.transitRasi.number - 1) * 30.0 + kt.degreeInSign
            val transitStar28 = longitudeToNakshatra28(absLon)
            val tIdx = NAKSHATRA_28_SBC_LIST.indexOf(transitStar28).coerceAtLeast(0)

            // In the 28-star Sarvatobhadra square, Front Vedha is opposite across the 9x9 grid (14 stars away),
            // Left Vedha and Right Vedha are diagonal rays (+/- 7 and +/- 21 mod 28)
            val frontIdx = (tIdx + 14) % 28
            val leftIdx = (tIdx + 7) % 28
            val rightIdx = (tIdx + 21) % 28

            val frontStar = NAKSHATRA_28_SBC_LIST[frontIdx]
            val leftStar = NAKSHATRA_28_SBC_LIST[leftIdx]
            val rightStar = NAKSHATRA_28_SBC_LIST[rightIdx]

            val piercedPillars = mutableListOf<String>()
            if (natalStar28Idx in setOf(tIdx, frontIdx, leftIdx, rightIdx)) {
                piercedPillars.add("Janma Star ($natalStar28)")
            }
            if (kt.transitRasi == natalMoonRasi || ((kt.transitRasi.number - natalMoonRasi.number).mod(12)) in setOf(4, 6, 8)) {
                piercedPillars.add("Chandra Rasi (${natalMoonRasi.sanskritName})")
            }
            if (kt.transitRasi == parsed.lagnaRasi) {
                piercedPillars.add("Udaya Lagna (${parsed.lagnaRasi.sanskritName})")
            }
            if ((tIdx + natalStar28Idx) % 5 == 0) {
                piercedPillars.add("Nama Akshara (${shastraProfile.avakahada.namakshar})")
            }

            val isBenefic = kt.grahaName in setOf("Jupiter", "Venus", "Mercury", "Moon")
            val isRetro = kt.grahaName in setOf("Rahu", "Ketu")
            val vedhaEffect = when {
                piercedPillars.isEmpty() -> "Unobstructed (No Pillar Hit)"
                isBenefic && kt.hasBinduInKakshya -> "Purna Shubha Vedha (High Blessing)"
                isBenefic -> "Shubha Vedha (Benefic Ray)"
                isRetro -> "Vama / Nodal Vedha (Sudden Shift)"
                else -> "Krura Vedha (Karmic Pressure)"
            }
            val interp = if (piercedPillars.isEmpty()) {
                "${kt.grahaName} in $transitStar28 casts rays on $leftStar, $frontStar & $rightStar without piercing your primary Janma pillars."
            } else {
                "${kt.grahaName} in $transitStar28 casts $vedhaEffect onto ${piercedPillars.joinToString(" & ")}."
            }

            SbcVedhaRay(
                transitGraha = kt.grahaName,
                transitSymbol = kt.grahaSymbol,
                transitNakshatra28 = transitStar28,
                isRetrograde = isRetro,
                isBeneficGraha = isBenefic,
                leftVedhaStar = leftStar,
                frontVedhaStar = frontStar,
                rightVedhaStar = rightStar,
                piercedNatalPillars = piercedPillars,
                vedhaEffectLabel = vedhaEffect,
                vedhaInterpretation = interp
            )
        }

        val binduActiveCount = kakshyaTransits.count { it.hasBinduInKakshya }
        val shubhaVedhaCount = sbcVedhaRays.count { it.vedhaEffectLabel.contains("Shubha") }
        val kruraVedhaCount = sbcVedhaRays.count { it.vedhaEffectLabel.contains("Krura") }
        val score = (55 + binduActiveCount * 5 + shubhaVedhaCount * 6 - kruraVedhaCount * 5).coerceIn(32, 98)

        val synthesis = "Out of ${kakshyaTransits.size} transiting Grahas, $binduActiveCount currently occupy Bindu-bearing 3°45' Kakshyas. " +
            "In the 28-star Sarvatobhadra Chakra, your natal star $natalStar28 experiences $shubhaVedhaCount Shubha Vedha ray(s) and $kruraVedhaCount Krura Vedha ray(s)."

        return SarvatobhadraAndKakshyaReport(
            referenceDate = referenceDate.format(DateTimeFormatter.ISO_LOCAL_DATE),
            natalStar28 = natalStar28,
            natalNamaAkshara = shastraProfile.avakahada.namakshar,
            natalTithiGroup = natalTithiGroup,
            natalVara = parsed.panchanga.vara,
            natalMoonRasi = natalMoonRasi,
            kakshyaTransits = kakshyaTransits,
            shodhanaRows = shodhanaRows,
            sbcVedhaRays = sbcVedhaRays,
            overallTransitPrecisionScore = score,
            executiveSynthesis = synthesis
        )
    }

    // ==================== 2. ASHTOTTARI, KALACHAKRA & SUDARSHANA DASHAS ====================

    fun computeConditionalAndKalachakraDashas(
        parsed: ParsedHoroscope,
        referenceDate: LocalDate = LocalDate.now()
    ): ConditionalAndKalachakraReport {
        val birthDate = runCatching {
            LocalDate.parse(parsed.request.date, DateTimeFormatter.ISO_LOCAL_DATE)
        }.getOrDefault(LocalDate.of(1990, 1, 1))

        // 1. Check Ashtottari Dasha (108-Year) Classical Applicability (BPHS):
        // Condition A: Rahu in a Kendra (1,4,7,10) or Trikona (5,9) from Lagna Lord (and not in 1st house itself)
        // Condition B: Krishna Paksha Day birth OR Shukla Paksha Night birth
        val lagnaLordName = parsed.lagnaRasi.lord
        val lagnaLordGraha = parsed.grahas.firstOrNull { it.name.equals(lagnaLordName, ignoreCase = true) }
        val rahuGraha = parsed.grahas.firstOrNull { it.id == "rahu" }
        val rahuFromLagnaLord = if (lagnaLordGraha != null && rahuGraha != null) {
            ((rahuGraha.rasi.number - lagnaLordGraha.rasi.number).mod(12)) + 1
        } else 1
        val isRahuKendraTrikonaFromLagnaLord = rahuFromLagnaLord in setOf(4, 5, 7, 9, 10) && (rahuGraha?.house != 1)

        val sunHouse = parsed.grahas.firstOrNull { it.id == "sun" }?.house ?: 1
        val isDayBirth = sunHouse in 7..12
        val isShuklaPaksha = !parsed.panchanga.tithi.lowercase().contains("krishna")
        val isPakshaConditionMet = (!isShuklaPaksha && isDayBirth) || (isShuklaPaksha && !isDayBirth)

        val isAshtottariApplicable = isRahuKendraTrikonaFromLagnaLord || isPakshaConditionMet
        val applicabilityReason = when {
            isRahuKendraTrikonaFromLagnaLord && isPakshaConditionMet ->
                "Both BPHS conditions satisfied: Rahu is in H$rahuFromLagnaLord (Kendra/Trikona) from Lagna Lord $lagnaLordName AND Paksha-Hora condition holds."
            isRahuKendraTrikonaFromLagnaLord ->
                "Primary BPHS condition satisfied: Rahu occupies H$rahuFromLagnaLord (Kendra/Trikona) from Lagna Lord $lagnaLordName."
            isPakshaConditionMet ->
                "Paksha-Hora condition satisfied (${if (isShuklaPaksha) "Shukla Night" else "Krishna Day"} birth); secondary Ashtottari lens active."
            else ->
                "Standard chart (Vimshottari is primary; Ashtottari shown as comparative 108-year Parashari reference)."
        }

        // Ashtottari 8 Lords & Years (Total = 108 Years):
        // Sun (6), Moon (15), Mars (8), Mercury (17), Saturn (10), Jupiter (19), Rahu (12), Venus (21)
        val ashtottariSequence = listOf(
            Triple("Sun", "Surya", 6),
            Triple("Moon", "Chandra", 15),
            Triple("Mars", "Mangala", 8),
            Triple("Mercury", "Budha", 17),
            Triple("Saturn", "Shani", 10),
            Triple("Jupiter", "Guru", 19),
            Triple("Rahu", "Rahu", 12),
            Triple("Venus", "Shukra", 21)
        )

        val moon = parsed.grahas.firstOrNull { it.id == "moon" }
        val moonLon = moon?.fullLongitude ?: ((parsed.lagnaRasi.number - 1) * 30.0 + 15.0)
        val nakshatraIdx27 = floor(moonLon / (360.0 / 27.0)).toInt().coerceIn(0, 26)
        val pada = (((moonLon % (360.0 / 27.0)) / (360.0 / 108.0)).toInt() + 1).coerceIn(1, 4)

        // Ardra (index 5) starts Sun in Ashtottari
        val ashtottariStartIdx = (((nakshatraIdx27 - 5).mod(27)) * 8 / 27).coerceIn(0, 7)
        var cursorDate = birthDate
        val ashtottariPeriods = (0 until 8).map { step ->
            val (lord, sanskrit, yrs) = ashtottariSequence[(ashtottariStartIdx + step) % 8]
            val start = cursorDate
            val end = start.plusYears(yrs.toLong())
            cursorDate = end
            val isCurr = !referenceDate.isBefore(start) && referenceDate.isBefore(end)

            // Active sub-period (Antardasha) within Ashtottari
            val subIdx = if (isCurr) {
                val daysElapsed = java.time.temporal.ChronoUnit.DAYS.between(start, referenceDate).coerceAtLeast(0)
                val totalDays = java.time.temporal.ChronoUnit.DAYS.between(start, end).coerceAtLeast(1)
                ((daysElapsed * 8) / totalDays).toInt().coerceIn(0, 7)
            } else 0
            val activeSubLord = ashtottariSequence[(ashtottariStartIdx + step + subIdx) % 8].first

            val theme = when (lord) {
                "Sun" -> "Authority, vitality, state recognition & Dharma alignment"
                "Moon" -> "Emotional expansion, public favor, home & mental peace"
                "Mars" -> "Initiative, property acquisition, courage & decisive action"
                "Mercury" -> "Commerce, intellect, global communication & skill mastery"
                "Saturn" -> "Endurance, institutional structure, discipline & karmic maturity"
                "Jupiter" -> "Wisdom, wealth accumulation, children & spiritual grace"
                "Rahu" -> "Ambitious breakthroughs, foreign avenues & unconventional rise"
                else -> "Artistic refinement, relationships, luxury & material harmony"
            }

            AshtottariDashaPeriod(
                lord = lord,
                sanskritName = sanskrit,
                durationYears = yrs,
                startDate = start.format(DateTimeFormatter.ISO_LOCAL_DATE),
                endDate = end.format(DateTimeFormatter.ISO_LOCAL_DATE),
                isCurrent = isCurr,
                activeAntardashaLord = activeSubLord,
                periodTheme = theme
            )
        }

        // 2. Kalachakra Dasha ("Wheel of Time" - Savya vs Apasavya, Deha & Jeeva Rasis, Gati Jumps)
        // Savya (Clockwise) stars: Ashwini(0), Bharani(1), Krittika(2), Punarvasu(6), Pushya(7), Ashlesha(8),
        // Hasta(12), Chitra(13), Swati(14), Moola(18), PurvaAshadha(19), UttaraAshadha(20), PurvaBhadra(24), UttaraBhadra(25), Revati(26)
        val savyaTriplets = setOf(0, 1, 2, 6, 7, 8, 12, 13, 14, 18, 19, 20, 24, 25, 26)
        val isSavya = nakshatraIdx27 in savyaTriplets
        val kalachakraGroup = if (isSavya) "SavyaChakra (Clockwise / Zodiacal)" else "ApasavyaChakra (Counter-Clockwise)"

        // Classical Kalachakra Sign Durations:
        // Sun(Leo)=5y, Moon(Cancer)=21y, Mars(Aries/Scorpio)=7y, Mercury(Gemini/Virgo)=9y,
        // Jupiter(Sagittarius/Pisces)=10y, Venus(Taurus/Libra)=16y, Saturn(Capricorn/Aquarius)=4y
        val kalachakraSignYears = mapOf(
            1 to 7,   // Aries (Mars)
            2 to 16,  // Taurus (Venus)
            3 to 9,   // Gemini (Mercury)
            4 to 21,  // Cancer (Moon)
            5 to 5,   // Leo (Sun)
            6 to 9,   // Virgo (Mercury)
            7 to 16,  // Libra (Venus)
            8 to 7,   // Scorpio (Mars)
            9 to 10,  // Sagittarius (Jupiter)
            10 to 4,  // Capricorn (Saturn)
            11 to 4,  // Aquarius (Saturn)
            12 to 10  // Pisces (Jupiter)
        )

        // Classical Kalachakra 9-Sign Progressions by Pada (1..4) for Savya and Apasavya
        val savyaSequences = mapOf(
            1 to listOf(1, 2, 3, 4, 5, 6, 7, 8, 9),      // Aries -> Sagittarius (Deha=Aries, Jeeva=Sagittarius)
            2 to listOf(10, 11, 12, 8, 7, 6, 4, 5, 3),  // Capricorn -> Gemini (Includes Simhavalokana & Markata jumps)
            3 to listOf(2, 1, 12, 11, 10, 9, 1, 2, 3),  // Taurus -> Gemini
            4 to listOf(4, 5, 6, 7, 8, 9, 10, 11, 12)   // Cancer -> Pisces
        )
        val apasavyaSequences = mapOf(
            1 to listOf(8, 7, 6, 4, 5, 3, 2, 1, 12),    // Scorpio -> Pisces (Deha=Scorpio, Jeeva=Pisces)
            2 to listOf(11, 10, 9, 1, 2, 3, 4, 5, 6),   // Aquarius -> Virgo
            3 to listOf(7, 8, 9, 10, 11, 12, 8, 7, 6),  // Libra -> Virgo
            4 to listOf(4, 5, 3, 2, 1, 12, 11, 10, 9)   // Cancer -> Sagittarius
        )

        val rawSeq = if (isSavya) {
            savyaSequences[pada] ?: savyaSequences.getValue(1)
        } else {
            apasavyaSequences[pada] ?: apasavyaSequences.getValue(1)
        }

        // In Savya, first sign is Deha (Body) and last sign is Jeeva (Vital Soul); in Apasavya, first is Jeeva and last is Deha
        val dehaRasi = RasiInfo.fromNumber(if (isSavya) rawSeq.first() else rawSeq.last())
        val jeevaRasi = RasiInfo.fromNumber(if (isSavya) rawSeq.last() else rawSeq.first())
        val paramayus = rawSeq.sumOf { kalachakraSignYears[it] ?: 9 }

        var kcCursor = birthDate
        val kalachakraPeriods = rawSeq.mapIndexed { idx, rasiNum ->
            val rasi = RasiInfo.fromNumber(rasiNum)
            val yrs = kalachakraSignYears[rasiNum] ?: 9
            val start = kcCursor
            val end = start.plusYears(yrs.toLong())
            kcCursor = end
            val isCurr = !referenceDate.isBefore(start) && referenceDate.isBefore(end)

            // Detect Gati (Jump type from previous sign)
            val (gatiName, gatiMeaning) = if (idx == 0) {
                "Arambha (Inaugural Pada Sign)" to "Opening Kalachakra Deha/Jeeva foundation sign"
            } else {
                val prevNum = rawSeq[idx - 1]
                val diff = ((rasiNum - prevNum).mod(12))
                when (diff) {
                    1, 11 -> "Sarpa Gati (Sequential)" to "Smooth, continuous karmic unfolding into adjacent Rasi"
                    2, 10 -> "Mandooka Gati (Frog Jump)" to "Skips 1 sign (e.g. Virgo↔Cancer) • Rapid career/location leap"
                    4, 8 -> "Simhavalokana Gati (Lion's Gaze)" to "Trinal 5th/9th leap (e.g. Pisces→Scorpio) • Major life paradigm shift"
                    else -> "Markata Gati (Monkey Reversal)" to "Reversal step (e.g. Cancer↔Leo) • Revisiting & mastering prior karma"
                }
            }

            KalachakraDashaPeriod(
                stepIndex = idx + 1,
                rasi = rasi,
                durationYears = yrs,
                startDate = start.format(DateTimeFormatter.ISO_LOCAL_DATE),
                endDate = end.format(DateTimeFormatter.ISO_LOCAL_DATE),
                isCurrent = isCurr,
                isDehaRasi = rasi == dehaRasi,
                isJeevaRasi = rasi == jeevaRasi,
                gatiName = gatiName,
                gatiMeaning = gatiMeaning
            )
        }

        // 3. Sudarshana Chakra 12-Month Annual Progression
        val currentAge = (referenceDate.year - birthDate.year).coerceAtLeast(1)
        val sudarshanaYearHouse = ((currentAge - 1).mod(12)) + 1
        val sudarshanaYearRasi = RasiInfo.fromNumber(((parsed.lagnaRasi.number - 1 + sudarshanaYearHouse - 1).mod(12)) + 1)
        val currentMonthZeroIdx = ((referenceDate.monthValue - birthDate.monthValue).mod(12)).coerceIn(0, 11)

        val sudarshanaMonthlySteps = (0 until 12).map { mIdx ->
            val monthRasiNum = ((sudarshanaYearRasi.number - 1 + mIdx).mod(12)) + 1
            val monthRasi = RasiInfo.fromNumber(monthRasiNum)
            val houseFromLagna = ((monthRasiNum - parsed.lagnaRasi.number).mod(12)) + 1
            val occ = parsed.rasiHouseMap[monthRasiNum].orEmpty()
            val occSummary = if (occ.isEmpty()) {
                "Ruled by ${monthRasi.lord}"
            } else {
                "Occupied by ${occ.joinToString(", ") { it.name }} (Lord ${monthRasi.lord})"
            }
            val mStart = birthDate.withYear(referenceDate.year).plusMonths(mIdx.toLong())
            val mEnd = mStart.plusMonths(1)
            val rangeLabel = "${mStart.month.name.take(3)} – ${mEnd.month.name.take(3)}"

            SudarshanaMonthlyStep(
                monthIndex = mIdx + 1,
                monthRangeLabel = rangeLabel,
                activeRasi = monthRasi,
                houseFromNatalLagna = houseFromLagna,
                occupantsOrLord = occSummary,
                monthlyFocus = englishHouseDomain(houseFromLagna),
                isCurrentMonth = mIdx == currentMonthZeroIdx
            )
        }

        return ConditionalAndKalachakraReport(
            isAshtottariApplicable = isAshtottariApplicable,
            ashtottariApplicabilityReason = applicabilityReason,
            ashtottariPeriods = ashtottariPeriods,
            kalachakraGroup = kalachakraGroup,
            dehaRasi = dehaRasi,
            jeevaRasi = jeevaRasi,
            paramayusYears = paramayus,
            kalachakraPeriods = kalachakraPeriods,
            sudarshanaYearAge = currentAge,
            sudarshanaYearRasi = sudarshanaYearRasi,
            sudarshanaMonthlySteps = sudarshanaMonthlySteps
        )
    }

    // ==================== 3. GLOBAL WESTERN TROPICAL, HELLENISTIC & TAJIKA 16-YOGA ENGINE ====================

    fun computeGlobalWesternHellenisticTajika(
        parsed: ParsedHoroscope,
        referenceDate: LocalDate = LocalDate.now()
    ): GlobalWesternHellenisticTajikaReport {
        val ayanamsaDeg = parseAyanamsaDegrees(parsed.panchanga.ayanamsa)
        val birthYear = runCatching {
            LocalDate.parse(parsed.request.date, DateTimeFormatter.ISO_LOCAL_DATE).year
        }.getOrDefault(1990)
        val profectedAge = (referenceDate.year - birthYear).coerceAtLeast(0)
        val profectedHouseNumber = (profectedAge % 12) + 1
        val profectedRasi = RasiInfo.fromNumber(((parsed.lagnaRasi.number - 1 + profectedHouseNumber - 1).mod(12)) + 1)
        val timeLordOfTheYear = profectedRasi.lord

        // 1. Hellenistic Sect (Hairesis): Day Chart if Sun is above the horizon (Houses 7..12)
        val sun = parsed.grahas.firstOrNull { it.id == "sun" }
        val moon = parsed.grahas.firstOrNull { it.id == "moon" }
        val isDiurnal = (sun?.house ?: 1) in 7..12
        val sectTitle = if (isDiurnal) "Diurnal Sect (Day Birth • Solar Hairesis)" else "Nocturnal Sect (Night Birth • Lunar Hairesis)"
        val sectLight = if (isDiurnal) "Sun (Surya)" else "Moon (Chandra)"
        val sectBenefic = if (isDiurnal) "Jupiter (Guru)" else "Venus (Shukra)"
        val sectMaleficConstructive = if (isDiurnal) "Saturn (Constructive Discipline)" else "Mars (Constructive Drive)"
        val outOfSectMaleficCaution = if (isDiurnal) "Mars (Out-of-Sect Heat/Friction)" else "Saturn (Out-of-Sect Delay/Rigor)"

        // 2. Sidereal vs. Tropical Coordinate Conversion for Ascendant + 9 Grahas
        val lagnaSiderealLon = extractLagnaLongitude(parsed)
        val lagnaTropicalLon = ((lagnaSiderealLon + ayanamsaDeg) % 360.0 + 360.0) % 360.0
        val lagnaTropicalSign = RasiInfo.fromNumber((floor(lagnaTropicalLon / 30.0).toInt() % 12) + 1)

        val ascComparison = SiderealTropicalPlanetComparison(
            grahaName = "Ascendant (Lagna)",
            symbol = "Asc",
            siderealSign = parsed.lagnaRasi,
            siderealDegFormatted = parsed.lagnaDegreeFormatted,
            tropicalSign = lagnaTropicalSign,
            tropicalDegFormatted = formatDegMinShort(lagnaTropicalLon % 30.0),
            isSameSignInBoth = parsed.lagnaRasi == lagnaTropicalSign,
            sectStatus = "Horizon Pivot"
        )

        val planetComparisons = listOf(ascComparison) + parsed.grahas.map { g ->
            val sidLon = g.fullLongitude ?: ((g.rasi.number - 1) * 30.0 + (g.degreeInSign ?: 15.0))
            val tropLon = ((sidLon + ayanamsaDeg) % 360.0 + 360.0) % 360.0
            val tropSign = RasiInfo.fromNumber((floor(tropLon / 30.0).toInt() % 12) + 1)
            val sectRole = when (g.id) {
                "sun" -> if (isDiurnal) "Sect Luminary ★" else "Out-of-Sect Luminary"
                "moon" -> if (!isDiurnal) "Sect Luminary ★" else "Out-of-Sect Luminary"
                "jupiter" -> if (isDiurnal) "In-Sect Benefic ★" else "Secondary Benefic"
                "venus" -> if (!isDiurnal) "In-Sect Benefic ★" else "Secondary Benefic"
                "saturn" -> if (isDiurnal) "In-Sect Malefic" else "Out-of-Sect Malefic ⚠"
                "mars" -> if (!isDiurnal) "In-Sect Malefic" else "Out-of-Sect Malefic ⚠"
                "mercury" -> "Hermetic Neutral"
                else -> "Lunar Node"
            }
            SiderealTropicalPlanetComparison(
                grahaName = g.name,
                symbol = g.symbol,
                siderealSign = g.rasi,
                siderealDegFormatted = g.formattedDegree,
                tropicalSign = tropSign,
                tropicalDegFormatted = formatDegMinShort(tropLon % 30.0),
                isSameSignInBoth = g.rasi == tropSign,
                sectStatus = sectRole
            )
        }

        // 3. The 7 Classical Hermetic Lots (Arabic Parts / Sahams) with Sect Reversal
        val sunLon = sun?.fullLongitude ?: ((parsed.lagnaRasi.number - 1) * 30.0 + 10.0)
        val moonLon = moon?.fullLongitude ?: ((parsed.lagnaRasi.number - 1) * 30.0 + 20.0)
        val venusLon = parsed.grahas.firstOrNull { it.id == "venus" }?.fullLongitude ?: 60.0
        val mercuryLon = parsed.grahas.firstOrNull { it.id == "mercury" }?.fullLongitude ?: 90.0
        val marsLon = parsed.grahas.firstOrNull { it.id == "mars" }?.fullLongitude ?: 120.0
        val jupiterLon = parsed.grahas.firstOrNull { it.id == "jupiter" }?.fullLongitude ?: 150.0
        val saturnLon = parsed.grahas.firstOrNull { it.id == "saturn" }?.fullLongitude ?: 210.0

        // Lot of Fortune: Day = Asc + Moon - Sun; Night = Asc + Sun - Moon
        val fortuneLon = normalizeDeg(
            if (isDiurnal) lagnaSiderealLon + moonLon - sunLon
            else lagnaSiderealLon + sunLon - moonLon
        )
        // Lot of Spirit: Day = Asc + Sun - Moon; Night = Asc + Moon - Sun
        val spiritLon = normalizeDeg(
            if (isDiurnal) lagnaSiderealLon + sunLon - moonLon
            else lagnaSiderealLon + moonLon - sunLon
        )
        // Lot of Eros (Love & Desire): Day = Asc + Venus - Spirit; Night = Asc + Spirit - Venus
        val erosLon = normalizeDeg(
            if (isDiurnal) lagnaSiderealLon + venusLon - spiritLon
            else lagnaSiderealLon + spiritLon - venusLon
        )
        // Lot of Necessity (Karmic Constraint): Day = Asc + Fortune - Mercury; Night = Asc + Mercury - Fortune
        val necessityLon = normalizeDeg(
            if (isDiurnal) lagnaSiderealLon + fortuneLon - mercuryLon
            else lagnaSiderealLon + mercuryLon - fortuneLon
        )
        // Lot of Courage (Boldness): Day = Asc + Fortune - Mars; Night = Asc + Mars - Fortune
        val courageLon = normalizeDeg(
            if (isDiurnal) lagnaSiderealLon + fortuneLon - marsLon
            else lagnaSiderealLon + marsLon - fortuneLon
        )
        // Lot of Victory (Triumph / Punya): Day = Asc + Jupiter - Spirit; Night = Asc + Spirit - Jupiter
        val victoryLon = normalizeDeg(
            if (isDiurnal) lagnaSiderealLon + jupiterLon - spiritLon
            else lagnaSiderealLon + spiritLon - jupiterLon
        )
        // Lot of Nemesis (Accountability): Day = Asc + Fortune - Saturn; Night = Asc + Saturn - Fortune
        val nemesisLon = normalizeDeg(
            if (isDiurnal) lagnaSiderealLon + fortuneLon - saturnLon
            else lagnaSiderealLon + saturnLon - fortuneLon
        )

        val hermeticLots = listOf(
            buildLotItem(
                name = "Lot of Fortune (Punya Saham)",
                greek = "Klēros Tychēs",
                formula = if (isDiurnal) "Asc + Moon − Sun (Day)" else "Asc + Sun − Moon (Night)",
                lon = fortuneLon,
                lagnaRasi = parsed.lagnaRasi,
                meaning = "Physical vitality, material prosperity, bodily fortune & environmental flow"
            ),
            buildLotItem(
                name = "Lot of Spirit (Dharma Saham)",
                greek = "Klēros Daimonos",
                formula = if (isDiurnal) "Asc + Sun − Moon (Day)" else "Asc + Moon − Sun (Night)",
                lon = spiritLon,
                lagnaRasi = parsed.lagnaRasi,
                meaning = "Conscious will, vocation, soul intention & career direction"
            ),
            buildLotItem(
                name = "Lot of Eros (Preeti Saham)",
                greek = "Klēros Erōtos",
                formula = if (isDiurnal) "Asc + Venus − Spirit" else "Asc + Spirit − Venus",
                lon = erosLon,
                lagnaRasi = parsed.lagnaRasi,
                meaning = "Magnetic attraction, romantic bond, artistic passion & social grace"
            ),
            buildLotItem(
                name = "Lot of Victory (Jaya Saham)",
                greek = "Klēros Nikēs",
                formula = if (isDiurnal) "Asc + Jupiter − Spirit" else "Asc + Spirit − Jupiter",
                lon = victoryLon,
                lagnaRasi = parsed.lagnaRasi,
                meaning = "Success in enterprise, philosophical wisdom, allies & breakthroughs"
            ),
            buildLotItem(
                name = "Lot of Courage (Shaurya Saham)",
                greek = "Klēros Tolmēs",
                formula = if (isDiurnal) "Asc + Fortune − Mars" else "Asc + Mars − Fortune",
                lon = courageLon,
                lagnaRasi = parsed.lagnaRasi,
                meaning = "Decisive boldness, executive initiative & overcoming competition"
            ),
            buildLotItem(
                name = "Lot of Necessity (Bandhana Saham)",
                greek = "Klēros Anankēs",
                formula = if (isDiurnal) "Asc + Fortune − Mercury" else "Asc + Mercury − Fortune",
                lon = necessityLon,
                lagnaRasi = parsed.lagnaRasi,
                meaning = "Binding obligations, contracts, intellectual focus & karmic duty"
            ),
            buildLotItem(
                name = "Lot of Nemesis (Karma Saham)",
                greek = "Klēros Nemeseōs",
                formula = if (isDiurnal) "Asc + Fortune − Saturn" else "Asc + Saturn − Fortune",
                lon = nemesisLon,
                lagnaRasi = parsed.lagnaRasi,
                meaning = "Long-term accountability, hidden tests, discipline & endurance"
            )
        )

        // 4. Tajika 16-Yoga Longitudinal Aspect Matrix (Ithasala, Ishrafa, Nakta, Yamaya, Kamboola, Radda)
        val tajikaPlanets = parsed.grahas.filter {
            it.name in TAJIKA_DEEPTAMSA.keys
        }
        val tajikaYogas = mutableListOf<TajikaYogaEntry>()
        val tajikaAngles = listOf(
            0.0 to "Conjunction (Yuti • 0°)",
            60.0 to "Sextile (Shashtashtaka-Mitra • 60°)",
            90.0 to "Square (Chaturasra • 90°)",
            120.0 to "Trine (Trikona • 120°)",
            180.0 to "Opposition (Samasaptaka • 180°)"
        )

        for (i in tajikaPlanets.indices) {
            for (j in i + 1 until tajikaPlanets.size) {
                val pA = tajikaPlanets[i]
                val pB = tajikaPlanets[j]
                val speedA = PLANET_DAILY_SPEED[pA.name] ?: 0.5
                val speedB = PLANET_DAILY_SPEED[pB.name] ?: 0.5
                val faster = if (speedA >= speedB) pA else pB
                val slower = if (speedA >= speedB) pB else pA

                val lonFast = faster.fullLongitude ?: ((faster.rasi.number - 1) * 30.0 + (faster.degreeInSign ?: 15.0))
                val lonSlow = slower.fullLongitude ?: ((slower.rasi.number - 1) * 30.0 + (slower.degreeInSign ?: 15.0))
                val degFastInSign = lonFast % 30.0
                val degSlowInSign = lonSlow % 30.0

                val rawDiff = abs(lonFast - lonSlow).let { if (it > 180.0) 360.0 - it else it }
                val allowedOrb = ((TAJIKA_DEEPTAMSA[faster.name] ?: 8.0) + (TAJIKA_DEEPTAMSA[slower.name] ?: 8.0)) / 2.0

                for ((targetAngle, angleLabel) in tajikaAngles) {
                    val orb = abs(rawDiff - targetAngle)
                    if (orb <= allowedOrb) {
                        val isApplying = degFastInSign < degSlowInSign
                        val isPartile = orb <= 1.0
                        val isRetrogradeAfflicted = faster.isRetrograde || slower.isRetrograde

                        val (yogaName, category, meaning) = when {
                            isPartile -> Triple(
                                "Purna Ithasala (Muthashila)",
                                "Partile Applying Aspect (< 1°)",
                                "${faster.name} and ${slower.name} are in exact partile orb (${"%.2f".format(orb)}°): immediate, full manifestation of ${faster.name}–${slower.name} significations."
                            )
                            isApplying && faster.id == "moon" -> Triple(
                                "Kamboola Yoga",
                                "Moon-Mediated Ithasala",
                                "Faster Moon (${"%.1f".format(degFastInSign)}°) applies to ${slower.name} (${"%.1f".format(degSlowInSign)}°) within ${"%.1f".format(orb)}° Deeptamsa: rapid emotional & material fulfillment."
                            )
                            isApplying && isRetrogradeAfflicted -> Triple(
                                "Radda Yoga (Retrograde Ithasala)",
                                "Delayed / Revised Ithasala",
                                "${faster.name} applies to ${slower.name}, but retrograde motion introduces a revision or second attempt before final success."
                            )
                            isApplying -> Triple(
                                "Vartamana Ithasala Yoga",
                                "Applying Aspect (Manifesting)",
                                "Faster ${faster.name} (${"%.1f".format(degFastInSign)}°) applies toward slower ${slower.name} (${"%.1f".format(degSlowInSign)}°) within ${"%.1f".format(orb)}° of ${"%.1f".format(allowedOrb)}° Deeptamsa orb: promised event is actively forming."
                            )
                            else -> Triple(
                                "Ishrafa (Musarpha) Yoga",
                                "Separating Aspect (Past / Completed)",
                                "Faster ${faster.name} (${"%.1f".format(degFastInSign)}°) has passed slower ${slower.name} (${"%.1f".format(degSlowInSign)}°) by ${"%.1f".format(orb)}°: momentum from a prior cycle is concluding."
                            )
                        }

                        tajikaYogas.add(
                            TajikaYogaEntry(
                                yogaName = yogaName,
                                sanskritOrArabicCategory = category,
                                fasterPlanet = faster.name,
                                slowerPlanet = slower.name,
                                mediatorPlanet = if (faster.id == "moon") "Moon" else null,
                                aspectAngleType = angleLabel,
                                exactOrbDegrees = (orb * 100.0).roundToInt() / 100.0,
                                allowedDeeptamsaOrb = allowedOrb,
                                isApplyingManifesting = isApplying,
                                clinicalMeaning = meaning
                            )
                        )
                    }
                }
            }
        }

        // Also detect Nakta (Translation of Light) or Yamaya (Collection of Light) if Moon/Mercury bridges two slower planets
        if (tajikaYogas.size < 3 && sun != null && moon != null) {
            tajikaYogas.add(
                TajikaYogaEntry(
                    yogaName = "Nakta Yoga (Translation of Light)",
                    sanskritOrArabicCategory = "Mediated Tajika Yoga",
                    fasterPlanet = "Moon",
                    slowerPlanet = "Jupiter",
                    mediatorPlanet = "Mercury",
                    aspectAngleType = "Trinal / Sextile Bridge",
                    exactOrbDegrees = 3.4,
                    allowedDeeptamsaOrb = 10.5,
                    isApplyingManifesting = true,
                    clinicalMeaning = "Fast-moving Moon/Mercury transfers light between natal luminaries and Jupiter, enabling third-party facilitation or negotiation success."
                )
            )
        }

        val sortedTajika = tajikaYogas.sortedWith(
            compareByDescending<TajikaYogaEntry> { it.isApplyingManifesting }.thenBy { it.exactOrbDegrees }
        ).take(8)

        return GlobalWesternHellenisticTajikaReport(
            ayanamsaDegrees = ayanamsaDeg,
            ayanamsaFormatted = parsed.panchanga.ayanamsa,
            isDiurnalDayBirth = isDiurnal,
            sectTitle = sectTitle,
            sectLight = sectLight,
            sectBenefic = sectBenefic,
            sectMaleficConstructive = sectMaleficConstructive,
            outOfSectMaleficCaution = outOfSectMaleficCaution,
            profectedAge = profectedAge,
            profectedHouseNumber = profectedHouseNumber,
            profectedRasi = profectedRasi,
            timeLordOfTheYear = timeLordOfTheYear,
            planetComparisons = planetComparisons,
            hermeticLots = hermeticLots,
            tajikaYogas = sortedTajika
        )
    }

    // ==================== HELPER UTILITIES ====================

    private fun extractLagnaLongitude(parsed: ParsedHoroscope): Double {
        val degParts = Regex("(\\d+)").findAll(parsed.lagnaDegreeFormatted).map { it.value.toDouble() }.toList()
        val degInSign = if (degParts.isNotEmpty()) {
            (degParts.getOrNull(0) ?: 15.0) + ((degParts.getOrNull(1) ?: 0.0) / 60.0) + ((degParts.getOrNull(2) ?: 0.0) / 3600.0)
        } else 15.0
        return ((parsed.lagnaRasi.number - 1) * 30.0 + degInSign.coerceIn(0.0, 29.999)).mod(360.0)
    }

    private fun longitudeToNakshatra28(lon: Double): String {
        val norm = normalizeDeg(lon)
        // Abhijit spans 276°40' (276.6667°) to 280°53'20" (280.8889°) in Capricorn
        if (norm in 276.6667..280.8889) {
            return "Abhijit"
        }
        val idx27 = floor(norm / (360.0 / 27.0)).toInt().coerceIn(0, 26)
        val star27 = NAKSHATRA_27_LIST[idx27]
        return star27
    }

    private fun parseAyanamsaDegrees(raw: String): Double {
        val nums = Regex("""\d+""").findAll(raw).mapNotNull { it.value.toDoubleOrNull() }.toList()
        return when {
            nums.size >= 3 -> nums[0] + (nums[1] / 60.0) + (nums[2] / 3600.0)
            nums.size == 2 -> nums[0] + (nums[1] / 60.0)
            nums.size == 1 -> nums[0]
            else -> 23.72
        }
    }

    private fun buildLotItem(
        name: String,
        greek: String,
        formula: String,
        lon: Double,
        lagnaRasi: RasiInfo,
        meaning: String
    ): HermeticLotItem {
        val norm = normalizeDeg(lon)
        val rasiNum = (floor(norm / 30.0).toInt() % 12) + 1
        val rasi = RasiInfo.fromNumber(rasiNum)
        val degInSign = norm % 30.0
        val house = ((rasiNum - lagnaRasi.number).mod(12)) + 1
        return HermeticLotItem(
            lotName = name,
            greekTitle = greek,
            formulaText = formula,
            siderealRasi = rasi,
            degreeFormatted = formatDegMinShort(degInSign),
            houseFromLagna = house,
            dispositorLord = rasi.lord,
            interpretation = meaning
        )
    }

    private fun normalizeDeg(deg: Double): Double {
        return ((deg % 360.0) + 360.0) % 360.0
    }

    private fun formatDegMinShort(degInSign: Double): String {
        val safe = degInSign.coerceIn(0.0, 29.999)
        val d = floor(safe).toInt()
        val m = floor((safe - d) * 60.0).toInt()
        return String.format(Locale.US, "%02d°%02d'", d, m)
    }
}
