package com.example.data.model

import java.time.LocalDate
import java.time.LocalTime
import java.time.format.DateTimeFormatter
import java.util.Locale
import kotlin.math.abs
import kotlin.math.floor
import kotlin.math.roundToInt
import kotlin.math.sin

/**
 * Phase 1 Specialist Astrology Engine:
 * 1. Birth Time Rectification (BTR) & Divisional Cuspal Boundary Sensitivity (D-1, D-9, D-10, D-60, KP Sub-Lord, Pranapada, Kunda, Tattwa)
 * 2. 3-Ring Concentric Sudarshana Chakra (Lagna, Chandra, Surya), Sphuta Drishti (Virupas 0..60), Graha Yuddha & 64th Navamsa / 22nd Drekkana
 * 3. Personalized Future-Date Muhurta Chintamani Electional Search (Tarabala, Chandrabala, Panchaka Rahita & Activity Nakshatra Suitability)
 */

data class DivisionalBoundaryMargin(
    val vargaCode: String,
    val vargaTitle: String,
    val activeSign: RasiInfo,
    val activeSubLabel: String,
    val secondsToPreviousCusp: Int,
    val secondsToNextCusp: Int,
    val isHighlyTimeSensitive: Boolean
)

data class BtrCandidateOffset(
    val offsetSeconds: Int,
    val formattedTime: String,
    val d9Lagna: RasiInfo,
    val d10Lagna: RasiInfo,
    val d60Deity: String,
    val kpSubLord: String,
    val pranapadaRasi: RasiInfo,
    val kundaRasi: RasiInfo,
    val alignmentScore: Int,
    val alignmentReason: String
)

data class BirthTimeRectificationReport(
    val baseTime: String,
    val shiftedTime: String,
    val offsetSeconds: Int,
    val shiftedLagnaLongitude: Double,
    val shiftedLagnaFormatted: String,
    val pranapadaRasi: RasiInfo,
    val pranapadaDegreeFormatted: String,
    val isPranapadaAligned: Boolean,
    val kundaRasi: RasiInfo,
    val isKundaAligned: Boolean,
    val birthTattwa: String,
    val d60ShastiamshaDeity: String,
    val d60Nature: String,
    val boundaryMargins: List<DivisionalBoundaryMargin>,
    val currentAlignmentScore: Int,
    val recommendedCandidate: BtrCandidateOffset,
    val topCandidates: List<BtrCandidateOffset>
)

data class SudarshanaHouseItem(
    val houseNumber: Int, // 1..12
    val lagnaRasi: RasiInfo,
    val lagnaOccupants: List<String>,
    val chandraRasi: RasiInfo,
    val chandraOccupants: List<String>,
    val suryaRasi: RasiInfo,
    val suryaOccupants: List<String>,
    val compositeStrengthPercent: Int,
    val synthesisNote: String
)

data class SphutaDrishtiEntry(
    val aspectingGraha: String,
    val aspectingSymbol: String,
    val targetGraha: String,
    val targetSymbol: String,
    val angularSeparationDeg: Double,
    val virupas: Double, // 0..60
    val aspectTypeLabel: String,
    val effectQuality: String
)

data class GrahaYuddhaReport(
    val isWarActive: Boolean,
    val planetA: String,
    val planetB: String,
    val separationDegrees: Double,
    val victorPlanet: String,
    val shastraNote: String
)

data class KarmicVulnerabilityPoints(
    val khara22ndDrekkanaSign: RasiInfo,
    val khara22ndDrekkanaLord: String,
    val drekkanaNature: String,
    val navamsa64thFromLagnaSign: RasiInfo,
    val navamsa64thFromLagnaLord: String,
    val navamsa64thFromMoonSign: RasiInfo,
    val navamsa64thFromMoonLord: String,
    val mrityuBhagaStatus: String
)

data class SudarshanaAndDrishtiReport(
    val nativeAgeYears: Int,
    val activeSudarshanaYearHouse: Int,
    val houses: List<SudarshanaHouseItem>,
    val topSphutaDrishtis: List<SphutaDrishtiEntry>,
    val grahaYuddha: GrahaYuddhaReport,
    val karmicPoints: KarmicVulnerabilityPoints
)

enum class ElectionalActivity(
    val title: String,
    val sanskritTitle: String,
    val favoredNakshatraIndices: Set<Int>,
    val idealLagnaElements: Set<String>
) {
    VIVAH_MARRIAGE(
        title = "Marriage & Union",
        sanskritTitle = "Vivaha Muhurta",
        favoredNakshatraIndices = setOf(3, 4, 6, 9, 10, 11, 12, 14, 16, 21, 25, 26),
        idealLagnaElements = setOf("Air", "Earth", "Water")
    ),
    VYAPAR_BUSINESS(
        title = "Business & Launch",
        sanskritTitle = "Vyapara / Karya",
        favoredNakshatraIndices = setOf(0, 3, 6, 7, 11, 12, 14, 16, 20, 21, 22, 26),
        idealLagnaElements = setOf("Fire", "Earth", "Air")
    ),
    BHOOMI_PROPERTY(
        title = "Property & Home",
        sanskritTitle = "Griha Pravesha / Bhoomi",
        favoredNakshatraIndices = setOf(3, 4, 7, 11, 16, 20, 21, 22, 25, 26),
        idealLagnaElements = setOf("Earth", "Water")
    ),
    YATRA_TRAVEL(
        title = "Global Travel",
        sanskritTitle = "Desha Yatra",
        favoredNakshatraIndices = setOf(0, 4, 6, 7, 12, 14, 16, 21, 22, 26),
        idealLagnaElements = setOf("Fire", "Air")
    ),
    VIDYA_EDUCATION(
        title = "Education & Diksha",
        sanskritTitle = "Vidyarambha",
        favoredNakshatraIndices = setOf(0, 3, 4, 6, 7, 12, 13, 14, 21, 22, 26),
        idealLagnaElements = setOf("Air", "Fire")
    ),
    UPACHARA_MEDICAL(
        title = "Healing & Therapy",
        sanskritTitle = "Arogya / Bhaishajya",
        favoredNakshatraIndices = setOf(0, 3, 6, 7, 12, 14, 16, 21, 23, 26),
        idealLagnaElements = setOf("Water", "Earth")
    )
}

data class PersonalizedMuhurtaDayItem(
    val dateIso: String,
    val weekdayName: String,
    val transitMoonRasi: RasiInfo,
    val transitNakshatra: String,
    val tithiName: String,
    val taraNumber: Int, // 1..9
    val taraName: String,
    val isTarabalaAuspicious: Boolean,
    val chandraHouseFromNatalMoon: Int, // 1..12
    val isChandrabalaAuspicious: Boolean,
    val panchakaStatus: String,
    val isPanchakaClean: Boolean,
    val activitySuitabilityNote: String,
    val goldenWindowHours: String,
    val totalMuhurtaScore: Int, // 0..100
    val verdictBadge: String
)

object SpecialistPhaseOneEngine {

    private val SHASTIAMSHA_DEITIES = listOf(
        "Ghora" to "Inauspicious", "Rakshasa" to "Inauspicious", "Deva" to "Auspicious",
        "Kubera" to "Auspicious", "Yaksha" to "Auspicious", "Kinnara" to "Auspicious",
        "Bhrashta" to "Inauspicious", "Kulaghna" to "Inauspicious", "Garala" to "Inauspicious",
        "Vahni" to "Inauspicious", "Maya" to "Inauspicious", "Purishaka" to "Inauspicious",
        "Apampati" to "Auspicious", "Marutwan" to "Auspicious", "Kaala" to "Inauspicious",
        "Sarpa" to "Inauspicious", "Amrita" to "Auspicious", "Indu" to "Auspicious",
        "Mridu" to "Auspicious", "Komala" to "Auspicious", "Heramba" to "Auspicious",
        "Brahma" to "Auspicious", "Vishnu" to "Auspicious", "Maheshwara" to "Auspicious",
        "Deva" to "Auspicious", "Ardra" to "Auspicious", "Kalinasa" to "Auspicious",
        "Kshitishwara" to "Auspicious", "Kamalakara" to "Auspicious", "Gulika" to "Inauspicious",
        "Mrityu" to "Inauspicious", "Kaala" to "Inauspicious", "Davagni" to "Inauspicious",
        "Ghora" to "Inauspicious", "Yama" to "Inauspicious", "Kantaka" to "Inauspicious",
        "Sudha" to "Auspicious", "Amrita" to "Auspicious", "Purnachandra" to "Auspicious",
        "Vishadagdha" to "Inauspicious", "Kulanasa" to "Inauspicious", "Vamshakshaya" to "Inauspicious",
        "Utpata" to "Inauspicious", "Kaala" to "Inauspicious", "Saumya" to "Auspicious",
        "Komala" to "Auspicious", "Sheetala" to "Auspicious", "Karaladamshtra" to "Inauspicious",
        "Chandramukhi" to "Auspicious", "Praveena" to "Auspicious", "Kalapavaka" to "Inauspicious",
        "Dandayudha" to "Inauspicious", "Nirmala" to "Auspicious", "Saumya" to "Auspicious",
        "Krura" to "Inauspicious", "Atheetala" to "Auspicious", "Amrita" to "Auspicious",
        "Payodhi" to "Auspicious", "Bhramana" to "Inauspicious", "Chandra Rekha" to "Auspicious"
    )

    private val TARA_NAMES = listOf(
        "Janma (Body Caution)",
        "Sampat (Wealth & Prosperity)",
        "Vipat (Obstacles)",
        "Kshema (Well-Being & Safety)",
        "Pratyak (Delays)",
        "Sadhana (Accomplishment)",
        "Naidhana (High Caution)",
        "Mitra (Friendly Support)",
        "Parama Mitra (Supreme Harmony)"
    )

    private val VIMSHOTTARI_LORDS = listOf(
        "Ketu" to 7.0,
        "Venus" to 20.0,
        "Sun" to 6.0,
        "Moon" to 10.0,
        "Mars" to 7.0,
        "Rahu" to 18.0,
        "Jupiter" to 16.0,
        "Saturn" to 19.0,
        "Mercury" to 17.0
    )

    private fun computeKpSubLord(longitude: Double): String {
        val normLon = longitude.mod(360.0)
        val nakSpan = 360.0 / 27.0
        val nakIdx = floor(normLon / nakSpan).toInt().coerceIn(0, 26)
        val starLordIdx = nakIdx % 9
        val degInsideStar = normLon % nakSpan
        var cursor = 0.0
        for (i in 0 until 9) {
            val (lord, yrs) = VIMSHOTTARI_LORDS[(starLordIdx + i) % 9]
            val subSpan = nakSpan * (yrs / 120.0)
            if (degInsideStar <= cursor + subSpan || i == 8) {
                return lord
            }
            cursor += subSpan
        }
        return VIMSHOTTARI_LORDS[starLordIdx].first
    }

    private val MRITYU_BHAGA_DEGREES_MOON = mapOf(
        1 to 26.0, 2 to 12.0, 3 to 13.0, 4 to 25.0, 5 to 24.0, 6 to 11.0,
        7 to 26.0, 8 to 14.0, 9 to 13.0, 10 to 25.0, 11 to 5.0, 12 to 12.0
    )

    /**
     * 1. Computes Birth Time Rectification (BTR) & Divisional Cuspal Sensitivity for a given time offset in seconds.
     */
    fun computeBtrAnalysis(
        parsed: ParsedHoroscope,
        offsetSeconds: Int
    ): BirthTimeRectificationReport {
        val baseTimeStr = parsed.request.time
        val shiftedTimeStr = shiftTimeString(baseTimeStr, offsetSeconds)

        // Base Lagna longitude in 0..360
        val degParts = Regex("(\\d+)").findAll(parsed.lagnaDegreeFormatted).map { it.value.toDouble() }.toList()
        val baseDegInSign = if (degParts.isNotEmpty()) {
            (degParts.getOrNull(0) ?: 15.0) + ((degParts.getOrNull(1) ?: 0.0) / 60.0) + ((degParts.getOrNull(2) ?: 0.0) / 3600.0)
        } else 15.0
        val baseLagnaLon = ((parsed.lagnaRasi.number - 1) * 30.0 + baseDegInSign.coerceIn(0.0, 29.999)).mod(360.0)

        // Sidereal Ascendant moves ~360 deg per 86164 seconds (0.004178079 deg/sec)
        val degPerSec = 360.0 / 86164.09
        val shiftedLagnaLon = (baseLagnaLon + offsetSeconds * degPerSec).mod(360.0)
        val shiftedSignIdx = floor(shiftedLagnaLon / 30.0).toInt().coerceIn(0, 11)
        val shiftedLagnaRasi = RasiInfo.fromNumber(shiftedSignIdx + 1)
        val shiftedDegInSign = shiftedLagnaLon % 30.0
        val dInt = floor(shiftedDegInSign).toInt()
        val mInt = floor((shiftedDegInSign - dInt) * 60.0).toInt()
        val sInt = floor(((shiftedDegInSign - dInt) * 60.0 - mInt) * 60.0).toInt()
        val shiftedLagnaFormatted = "${shiftedLagnaRasi.sanskritName} %02d°%02d'%02d\"".format(dInt, mInt, sInt)

        // Moon Nakshatra & Rasi for Kunda / Pranapada verification
        val moonGraha = parsed.grahas.firstOrNull { it.id == "moon" }
        val moonRasiNum = moonGraha?.rasi?.number ?: 1
        val moonNakIdx = GlobalAstrologySuiteEngine.NAKSHATRA_NAMES.indexOfFirst {
            (moonGraha?.nakshatra ?: parsed.panchanga.nakshatra).contains(it.take(5), ignoreCase = true)
        }.let { if (it >= 0) it else 0 }

        val sunLon = parsed.grahas.firstOrNull { it.id == "sun" }?.fullLongitude
            ?: (((parsed.lagnaRasi.number + 2) % 12) * 30.0 + 12.0)

        val candidateAtCurrent = evaluateCandidateOffset(
            baseTimeStr = baseTimeStr,
            baseLagnaLon = baseLagnaLon,
            sunLon = sunLon,
            moonRasiNum = moonRasiNum,
            moonNakIdx = moonNakIdx,
            offsetSeconds = offsetSeconds
        )

        // Scan [-15m..+15m] in 30-second steps to find top aligned timestamps
        val scannedCandidates = (-18..18).map { step ->
            evaluateCandidateOffset(
                baseTimeStr = baseTimeStr,
                baseLagnaLon = baseLagnaLon,
                sunLon = sunLon,
                moonRasiNum = moonRasiNum,
                moonNakIdx = moonNakIdx,
                offsetSeconds = step * 30
            )
        }.sortedWith(compareByDescending<BtrCandidateOffset> { it.alignmentScore }.thenBy { abs(it.offsetSeconds) })

        val bestCandidate = scannedCandidates.firstOrNull() ?: candidateAtCurrent

        // Compute boundary margins for D-1, D-9, D-10, D-60, and KP Sub-Lord
        val margins = listOf(
            computeBoundaryMargin("D-1", "Rasi Lagna (30°)", shiftedLagnaLon, 30.0, shiftedLagnaRasi, shiftedLagnaRasi.lord, degPerSec),
            computeBoundaryMargin("D-9", "Navamsa Lagna (3°20')", shiftedLagnaLon, 30.0 / 9.0, candidateAtCurrent.d9Lagna, "Lord: ${candidateAtCurrent.d9Lagna.lord}", degPerSec),
            computeBoundaryMargin("D-10", "Dashamsha Lagna (3°00')", shiftedLagnaLon, 3.0, candidateAtCurrent.d10Lagna, "Career Varga", degPerSec),
            computeBoundaryMargin("D-60", "Shastiamsha (0°30')", shiftedLagnaLon, 0.5, shiftedLagnaRasi, candidateAtCurrent.d60Deity, degPerSec),
            computeBoundaryMargin("KP-Sub", "KP Cusp Sub-Lord", shiftedLagnaLon, 1.111, shiftedLagnaRasi, "Sub: ${candidateAtCurrent.kpSubLord}", degPerSec)
        )

        // Tattwa 24-minute cycle (5 elements: Akasha, Vayu, Tejas, Jala, Prithvi)
        val timeParts = shiftedTimeStr.split(":")
        val totalMinutesFromSunrise = (((timeParts.getOrNull(0)?.toIntOrNull() ?: 6) * 60 +
            (timeParts.getOrNull(1)?.toIntOrNull() ?: 30)) - 360).mod(1440)
        val tattwaSlot = (totalMinutesFromSunrise % 24)
        val birthTattwa = when {
            tattwaSlot < 4 -> "Prithvi (Earth • Stability)"
            tattwaSlot < 9 -> "Jala (Water • Intuition)"
            tattwaSlot < 14 -> "Tejas (Fire • Vitality)"
            tattwaSlot < 19 -> "Vayu (Air • Intellect)"
            else -> "Akasha (Ether • Spirit)"
        }

        val d60Index = floor((shiftedDegInSign / 0.5)).toInt().coerceIn(0, 59)
        val (d60Deity, d60Nature) = SHASTIAMSHA_DEITIES[d60Index]

        val isPranapadaTrineToMoon = ((candidateAtCurrent.pranapadaRasi.number - moonRasiNum).mod(12)) in setOf(0, 4, 8, 6)
        val kundaNakIdx = floor(((shiftedLagnaLon * 81.0).mod(360.0)) / (360.0 / 27.0)).toInt().coerceIn(0, 26)
        val isKundaTrineToStar = ((kundaNakIdx - moonNakIdx).mod(9)) in setOf(0, 4, 8)

        return BirthTimeRectificationReport(
            baseTime = baseTimeStr,
            shiftedTime = shiftedTimeStr,
            offsetSeconds = offsetSeconds,
            shiftedLagnaLongitude = shiftedLagnaLon,
            shiftedLagnaFormatted = shiftedLagnaFormatted,
            pranapadaRasi = candidateAtCurrent.pranapadaRasi,
            pranapadaDegreeFormatted = "%02d°%02d'".format(
                floor(((sunLon + totalMinutesFromSunrise * 0.25).mod(30.0))).toInt(),
                floor((((sunLon + totalMinutesFromSunrise * 0.25).mod(1.0)) * 60.0)).toInt()
            ),
            isPranapadaAligned = isPranapadaTrineToMoon,
            kundaRasi = candidateAtCurrent.kundaRasi,
            isKundaAligned = isKundaTrineToStar,
            birthTattwa = birthTattwa,
            d60ShastiamshaDeity = d60Deity,
            d60Nature = d60Nature,
            boundaryMargins = margins,
            currentAlignmentScore = candidateAtCurrent.alignmentScore,
            recommendedCandidate = bestCandidate,
            topCandidates = scannedCandidates.take(4)
        )
    }

    private fun evaluateCandidateOffset(
        baseTimeStr: String,
        baseLagnaLon: Double,
        sunLon: Double,
        moonRasiNum: Int,
        moonNakIdx: Int,
        offsetSeconds: Int
    ): BtrCandidateOffset {
        val degPerSec = 360.0 / 86164.09
        val shiftedLon = (baseLagnaLon + offsetSeconds * degPerSec).mod(360.0)
        val signIdx = floor(shiftedLon / 30.0).toInt().coerceIn(0, 11)
        val degInSign = shiftedLon % 30.0

        // D-9 Navamsa Lagna
        val d9SignNum = (floor(shiftedLon / (30.0 / 9.0)).toInt().mod(12)) + 1
        val d9Lagna = RasiInfo.fromNumber(d9SignNum)

        // D-10 Dashamsha Lagna (Odd signs start from same sign; Even signs start from 9th from sign)
        val d10Part = floor(degInSign / 3.0).toInt().coerceIn(0, 9)
        val isOddSign = ((signIdx + 1) % 2 == 1)
        val d10StartSign = if (isOddSign) signIdx else (signIdx + 8) % 12
        val d10Lagna = RasiInfo.fromNumber(((d10StartSign + d10Part) % 12) + 1)

        // D-60 Deity
        val d60Idx = floor(degInSign / 0.5).toInt().coerceIn(0, 59)
        val (d60Deity, d60Nature) = SHASTIAMSHA_DEITIES[d60Idx]

        // KP Sub-Lord
        val kpSub = computeKpSubLord(shiftedLon)

        // Pranapada Lagna (BPHS formula using Vighatikas from sunrise)
        val shiftedTimeStr = shiftTimeString(baseTimeStr, offsetSeconds)
        val tParts = shiftedTimeStr.split(":")
        val secFromSunrise = (((tParts.getOrNull(0)?.toIntOrNull() ?: 6) * 3600 +
            (tParts.getOrNull(1)?.toIntOrNull() ?: 30) * 60 +
            (tParts.getOrNull(2)?.toIntOrNull() ?: 0)) - 6 * 3600).mod(86400)
        val vighatikas = secFromSunrise / 24.0
        val sunSignIdx = floor(sunLon / 30.0).toInt().coerceIn(0, 11)
        val sunModalityOffset = when ((sunSignIdx + 1) % 3) {
            1 -> 0.0   // Chara (Movable): count from Sun itself
            2 -> 240.0 // Sthira (Fixed): count from 9th sign from Sun
            else -> 120.0 // Dwiswabhava (Dual): count from 5th sign from Sun
        }
        val pranapadaLon = (sunLon + sunModalityOffset + (vighatikas / 15.0) * 30.0).mod(360.0)
        val pranapadaRasi = RasiInfo.fromNumber((floor(pranapadaLon / 30.0).toInt().coerceIn(0, 11)) + 1)

        // Kunda Lagna = (LagnaLon * 81) mod 360
        val kundaLon = (shiftedLon * 81.0).mod(360.0)
        val kundaRasi = RasiInfo.fromNumber((floor(kundaLon / 30.0).toInt().coerceIn(0, 11)) + 1)
        val kundaNakIdx = floor(kundaLon / (360.0 / 27.0)).toInt().coerceIn(0, 26)

        // Score classical BTR criteria (Pranapada trine/7th to Moon or Lagna, Kunda Nakshatra trine to Janma Nakshatra, Auspicious D-60)
        var score = 62
        val reasons = mutableListOf<String>()
        if (((pranapadaRasi.number - moonRasiNum).mod(12)) in setOf(0, 4, 8, 6)) {
            score += 14
            reasons.add("Pranapada trines Chandra")
        }
        if (((kundaNakIdx - moonNakIdx).mod(9)) in setOf(0, 4, 8)) {
            score += 14
            reasons.add("Kunda Star trines Janma Star")
        }
        if (d60Nature == "Auspicious") {
            score += 8
            reasons.add("Shubha D-60 ($d60Deity)")
        }
        val rulingNakLord = VIMSHOTTARI_LORDS[moonNakIdx % 9].first
        if (kpSub.equals(rulingNakLord, ignoreCase = true) || d9Lagna.lord.equals(rulingNakLord, ignoreCase = true)) {
            score += 6
            reasons.add("RP Sub/D9 Match ($kpSub)")
        }

        return BtrCandidateOffset(
            offsetSeconds = offsetSeconds,
            formattedTime = shiftedTimeStr,
            d9Lagna = d9Lagna,
            d10Lagna = d10Lagna,
            d60Deity = "$d60Deity ($d60Nature)",
            kpSubLord = kpSub,
            pranapadaRasi = pranapadaRasi,
            kundaRasi = kundaRasi,
            alignmentScore = score.coerceIn(50, 99),
            alignmentReason = if (reasons.isNotEmpty()) reasons.joinToString(" • ") else "Standard Natal Baseline"
        )
    }

    private fun computeBoundaryMargin(
        code: String,
        title: String,
        longitude: Double,
        spanDegrees: Double,
        activeSign: RasiInfo,
        subLabel: String,
        degPerSec: Double
    ): DivisionalBoundaryMargin {
        val posInSpan = longitude.mod(spanDegrees)
        val secToPrev = (posInSpan / degPerSec).roundToInt().coerceAtLeast(1)
        val secToNext = ((spanDegrees - posInSpan) / degPerSec).roundToInt().coerceAtLeast(1)
        val minMargin = minOf(secToPrev, secToNext)
        return DivisionalBoundaryMargin(
            vargaCode = code,
            vargaTitle = title,
            activeSign = activeSign,
            activeSubLabel = subLabel,
            secondsToPreviousCusp = secToPrev,
            secondsToNextCusp = secToNext,
            isHighlyTimeSensitive = minMargin <= 120
        )
    }

    fun shiftTimeString(baseTime: String, offsetSeconds: Int): String {
        return runCatching {
            val parts = baseTime.trim().split(":")
            val h = parts.getOrNull(0)?.toIntOrNull()?.coerceIn(0, 23) ?: 6
            val m = parts.getOrNull(1)?.toIntOrNull()?.coerceIn(0, 59) ?: 30
            val s = parts.getOrNull(2)?.toIntOrNull()?.coerceIn(0, 59) ?: 0
            val shifted = LocalTime.of(h, m, s).plusSeconds(offsetSeconds.toLong())
            "%02d:%02d:%02d".format(shifted.hour, shifted.minute, shifted.second)
        }.getOrDefault(baseTime)
    }

    /**
     * 2. Computes the 3-Ring Concentric Sudarshana Chakra (Udaya Lagna, Chandra Lagna, Surya Lagna),
     * Exact Longitudinal Sphuta Drishti (in Virupas 0..60), Graha Yuddha, and 64th Navamsa / 22nd Drekkana.
     */
    fun computeSudarshanaAndDrishti(parsed: ParsedHoroscope): SudarshanaAndDrishtiReport {
        val lagnaRasiNum = parsed.lagnaRasi.number
        val moonGraha = parsed.grahas.firstOrNull { it.id == "moon" }
        val sunGraha = parsed.grahas.firstOrNull { it.id == "sun" }
        val moonRasiNum = moonGraha?.rasi?.number ?: ((lagnaRasiNum + 3) % 12 + 1)
        val sunRasiNum = sunGraha?.rasi?.number ?: ((lagnaRasiNum + 8) % 12 + 1)

        val birthYear = parsed.request.date.take(4).toIntOrNull() ?: 1990
        val currentYear = LocalDate.now().year
        val nativeAge = (currentYear - birthYear).coerceAtLeast(1)
        val activeSudarshanaHouse = ((nativeAge - 1).mod(12)) + 1

        val benefics = setOf("jupiter", "venus", "mercury", "moon")

        val houses = (1..12).map { h ->
            val lRasi = RasiInfo.fromNumber(((lagnaRasiNum + h - 2).mod(12)) + 1)
            val cRasi = RasiInfo.fromNumber(((moonRasiNum + h - 2).mod(12)) + 1)
            val sRasi = RasiInfo.fromNumber(((sunRasiNum + h - 2).mod(12)) + 1)

            val lOcc = parsed.rasiHouseMap[lRasi.number].orEmpty()
            val cOcc = parsed.rasiHouseMap[cRasi.number].orEmpty()
            val sOcc = parsed.rasiHouseMap[sRasi.number].orEmpty()

            var score = 58
            score += lOcc.count { it.id in benefics } * 9
            score += cOcc.count { it.id in benefics } * 8
            score += sOcc.count { it.id in benefics } * 7
            if (lOcc.any { it.name.equals(lRasi.lord, ignoreCase = true) }) score += 10
            if (cOcc.any { it.name.equals(cRasi.lord, ignoreCase = true) }) score += 8
            if (h in setOf(1, 4, 5, 7, 9, 10, 11)) score += 6
            val finalStrength = score.coerceIn(42, 98)

            val domainName = englishHouseDomain(h).substringAfter("(").substringBefore(")")
            val synthesis = buildString {
                append("$domainName: ")
                append("Lagna=${lRasi.sanskritName} (${if (lOcc.isEmpty()) "Lord ${lRasi.lord}" else lOcc.joinToString { it.shortLabel }}), ")
                append("Chandra=${cRasi.sanskritName} (${if (cOcc.isEmpty()) "Lord ${cRasi.lord}" else cOcc.joinToString { it.shortLabel }}), ")
                append("Surya=${sRasi.sanskritName} (${if (sOcc.isEmpty()) "Lord ${sRasi.lord}" else sOcc.joinToString { it.shortLabel }}).")
            }

            SudarshanaHouseItem(
                houseNumber = h,
                lagnaRasi = lRasi,
                lagnaOccupants = lOcc.map { it.shortLabel },
                chandraRasi = cRasi,
                chandraOccupants = cOcc.map { it.shortLabel },
                suryaRasi = sRasi,
                suryaOccupants = sOcc.map { it.shortLabel },
                compositeStrengthPercent = finalStrength,
                synthesisNote = synthesis
            )
        }

        // Exact Longitudinal Sphuta Drishti (Virupas 0..60)
        val drishtis = mutableListOf<SphutaDrishtiEntry>()
        for (a in parsed.grahas) {
            val lonA = a.fullLongitude ?: ((a.rasi.number - 1) * 30.0 + (a.degreeInSign ?: 15.0))
            for (b in parsed.grahas) {
                if (a.id == b.id) continue
                val lonB = b.fullLongitude ?: ((b.rasi.number - 1) * 30.0 + (b.degreeInSign ?: 15.0))
                val angle = (lonB - lonA).mod(360.0)
                val (virupas, aspectLabel) = computeSphutaDrishtiVirupas(a.id, angle)
                if (virupas >= 32.0) {
                    val isBenefic = a.id in benefics
                    drishtis.add(
                        SphutaDrishtiEntry(
                            aspectingGraha = a.name,
                            aspectingSymbol = a.symbol,
                            targetGraha = b.name,
                            targetSymbol = b.symbol,
                            angularSeparationDeg = angle,
                            virupas = virupas,
                            aspectTypeLabel = aspectLabel,
                            effectQuality = if (isBenefic) "Shubha (Fortifying)" else "Intensifying / Karmic"
                        )
                    )
                }
            }
        }
        val sortedDrishtis = drishtis.sortedByDescending { it.virupas }.take(8)

        // Graha Yuddha (Planetary War) among Mars, Mercury, Jupiter, Venus, Saturn
        val truePlanets = parsed.grahas.filter {
            it.id in setOf("mars", "mercury", "jupiter", "venus", "saturn")
        }
        var closestPair: Pair<GrahaPosition, GrahaPosition>? = null
        var minDiff = 360.0
        for (i in truePlanets.indices) {
            for (j in i + 1 until truePlanets.size) {
                val p1 = truePlanets[i]
                val p2 = truePlanets[j]
                val l1 = p1.fullLongitude ?: ((p1.rasi.number - 1) * 30.0 + (p1.degreeInSign ?: 15.0))
                val l2 = p2.fullLongitude ?: ((p2.rasi.number - 1) * 30.0 + (p2.degreeInSign ?: 15.0))
                val rawDiff = abs(l1 - l2)
                val diff = minOf(rawDiff, 360.0 - rawDiff)
                if (diff < minDiff) {
                    minDiff = diff
                    closestPair = p1 to p2
                }
            }
        }

        val grahaYuddha = if (closestPair != null) {
            val (p1, p2) = closestPair
            val isWar = minDiff <= 1.0
            // Venus & Jupiter have brightest discs / northern latitude priority in Surya Siddhanta
            val brightnessRank = listOf("venus", "jupiter", "mars", "mercury", "saturn")
            val victor = if (brightnessRank.indexOf(p1.id) <= brightnessRank.indexOf(p2.id)) p1.name else p2.name
            GrahaYuddhaReport(
                isWarActive = isWar,
                planetA = p1.name,
                planetB = p2.name,
                separationDegrees = minDiff,
                victorPlanet = victor,
                shastraNote = if (isWar) {
                    "Active Graha Yuddha (< 1°00' orb): $victor prevails by disc brilliance & latitude; strengthen the other planet via Upaya."
                } else {
                    "No Graha Yuddha active (closest true-planet pair ${p1.name}–${p2.name} separated by ${String.format(Locale.US, "%.2f°", minDiff)} > 1°00' threshold)."
                }
            )
        } else {
            GrahaYuddhaReport(false, "Mars", "Saturn", 45.0, "None", "No Graha Yuddha active.")
        }

        // 22nd Drekkana (Khara) & 64th Navamsa
        val khara22Sign = RasiInfo.fromNumber(((lagnaRasiNum + 6).mod(12)) + 1) // 8th sign from Lagna
        val drekkanaNature = when (khara22Sign.number) {
            1, 5, 9 -> "Ayudha / Chatushpada (Fiery Decanate)"
            4, 8, 12 -> "Sarpa / Pakshi (Mystic Water Decanate)"
            else -> "Nigada / Humanoid Decanate"
        }
        val d9LagnaSign = parsed.navamsaLagnaRasi
        val nav64FromLagna = RasiInfo.fromNumber(((d9LagnaSign.number + 6).mod(12)) + 1)
        val moonD9Sign = moonGraha?.navamsaRasi ?: d9LagnaSign
        val nav64FromMoon = RasiInfo.fromNumber(((moonD9Sign.number + 6).mod(12)) + 1)

        val moonDeg = moonGraha?.degreeInSign ?: 15.0
        val mbDeg = MRITYU_BHAGA_DEGREES_MOON[moonRasiNum] ?: 26.0
        val mbDist = abs(moonDeg - mbDeg)
        val mrityuBhagaStatus = if (mbDist <= 1.0) {
            "Chandra within ${String.format(Locale.US, "%.2f°", mbDist)} of sensitive Mrityu Bhaga ($mbDeg°) — Mahamrityunjaya Japa recommended."
        } else {
            "Clear of Mrityu Bhaga (${String.format(Locale.US, "%.1f°", mbDist)} safety margin from sensitive $mbDeg° degree)."
        }

        return SudarshanaAndDrishtiReport(
            nativeAgeYears = nativeAge,
            activeSudarshanaYearHouse = activeSudarshanaHouse,
            houses = houses,
            topSphutaDrishtis = sortedDrishtis,
            grahaYuddha = grahaYuddha,
            karmicPoints = KarmicVulnerabilityPoints(
                khara22ndDrekkanaSign = khara22Sign,
                khara22ndDrekkanaLord = khara22Sign.lord,
                drekkanaNature = drekkanaNature,
                navamsa64thFromLagnaSign = nav64FromLagna,
                navamsa64thFromLagnaLord = nav64FromLagna.lord,
                navamsa64thFromMoonSign = nav64FromMoon,
                navamsa64thFromMoonLord = nav64FromMoon.lord,
                mrityuBhagaStatus = mrityuBhagaStatus
            )
        )
    }

    private fun computeSphutaDrishtiVirupas(planetId: String, angle: Double): Pair<Double, String> {
        // Special full 60-Virupa aspects per BPHS
        if (planetId == "mars" && (angle in 82.0..108.0 || angle in 202.0..228.0)) {
            val peak = if (angle < 150.0) 90.0 else 210.0
            val v = (60.0 - abs(angle - peak) * 1.4).coerceIn(30.0, 60.0)
            return v to if (peak == 90.0) "Special 4th Aspect" else "Special 8th Aspect"
        }
        if ((planetId == "jupiter" || planetId == "rahu" || planetId == "ketu") &&
            (angle in 112.0..138.0 || angle in 232.0..258.0)
        ) {
            val peak = if (angle < 180.0) 120.0 else 240.0
            val v = (60.0 - abs(angle - peak) * 1.4).coerceIn(32.0, 60.0)
            return v to if (peak == 120.0) "Special 5th Trine Aspect" else "Special 9th Trine Aspect"
        }
        if (planetId == "saturn" && (angle in 52.0..78.0 || angle in 262.0..288.0)) {
            val peak = if (angle < 150.0) 60.0 else 270.0
            val v = (60.0 - abs(angle - peak) * 1.4).coerceIn(30.0, 60.0)
            return v to if (peak == 60.0) "Special 3rd Aspect" else "Special 10th Karma Aspect"
        }
        // Universal 7th House Opposition (180 deg)
        if (angle in 155.0..205.0) {
            val v = (60.0 - abs(angle - 180.0) * 1.2).coerceIn(25.0, 60.0)
            return v to "Direct 7th Opposition"
        }
        // Conjunction (1st House / Yuti)
        if (angle <= 16.0 || angle >= 344.0) {
            val dist = if (angle <= 16.0) angle else 360.0 - angle
            val v = (60.0 - dist * 1.6).coerceIn(32.0, 60.0)
            return v to "Graha Yuti (Conjunction)"
        }
        return 0.0 to "Minor"
    }

    /**
     * 3. Scans a 7-day future window starting at [startOffsetDays] from today for the user's chosen
     * [ElectionalActivity], personalized to the native's Janma Nakshatra (Tarabala) and Janma Rasi (Chandrabala).
     */
    fun computePersonalizedMuhurtaScan(
        parsed: ParsedHoroscope,
        activity: ElectionalActivity,
        startOffsetDays: Int
    ): List<PersonalizedMuhurtaDayItem> {
        val moonGraha = parsed.grahas.firstOrNull { it.id == "moon" }
        val natalMoonRasiNum = moonGraha?.rasi?.number ?: parsed.lagnaRasi.number
        val natalNakIdx = GlobalAstrologySuiteEngine.NAKSHATRA_NAMES.indexOfFirst {
            (moonGraha?.nakshatra ?: parsed.panchanga.nakshatra).contains(it.take(5), ignoreCase = true)
        }.let { if (it >= 0) it else 0 }

        val startDate = LocalDate.now().plusDays(startOffsetDays.toLong())
        val tithiNames = listOf(
            "Pratipada", "Dwitiya", "Tritiya", "Chaturthi", "Panchami",
            "Shashthi", "Saptami", "Ashtami", "Navami", "Dashami",
            "Ekadashi", "Dwadashi", "Trayodashi", "Chaturdashi", "Purnima/Amavasya"
        )

        return (0 until 7).map { dayStep ->
            val targetDate = startDate.plusDays(dayStep.toLong())
            val dateIso = targetDate.format(DateTimeFormatter.ISO_LOCAL_DATE)
            val weekdayName = targetDate.dayOfWeek.name.lowercase()
                .replaceFirstChar { it.titlecase(Locale.US) }

            // Compute sidereal Moon longitude at 09:00 local time on targetDate
            val yr = targetDate.year
            val mo = targetDate.monthValue
            val dy = targetDate.dayOfMonth
            val a = (14 - mo) / 12
            val y = yr + 4800 - a
            val m = mo + 12 * a - 3
            val jdn = dy + (153 * m + 2) / 5 + 365 * y + y / 4 - y / 100 + y / 400 - 32045
            val dFromJ2000 = (jdn - 2451545).toDouble() + 0.15
            val ayanamsa = 23.853 + (dFromJ2000 / 365.25) * (50.29 / 3600.0)
            val moonTrop = (218.316 + 13.176396 * dFromJ2000).mod(360.0)
            val moonAnom = Math.toRadians((134.963 + 13.064993 * dFromJ2000).mod(360.0))
            val moonSid = (moonTrop + 6.289 * sin(moonAnom) - ayanamsa).mod(360.0)
            val sunSid = ((280.460 + 0.9856474 * dFromJ2000) - ayanamsa).mod(360.0)

            val transitNakIdx = floor(moonSid / (360.0 / 27.0)).toInt().coerceIn(0, 26)
            val transitNakshatra = GlobalAstrologySuiteEngine.NAKSHATRA_NAMES[transitNakIdx]
            val transitMoonRasi = RasiInfo.fromNumber((floor(moonSid / 30.0).toInt().coerceIn(0, 11)) + 1)

            // Tithi (1..30)
            val elongation = (moonSid - sunSid).mod(360.0)
            val tithiNum = (floor(elongation / 12.0).toInt().coerceIn(0, 29)) + 1
            val pakshaPrefix = if (tithiNum <= 15) "Shukla" else "Krishna"
            val tithiName = "$pakshaPrefix ${tithiNames[(tithiNum - 1) % 15]}"

            // 1. Personal Tarabala (1..9 from Natal Nakshatra)
            val starCount = ((transitNakIdx - natalNakIdx).mod(27)) + 1
            val taraNum = ((starCount - 1) % 9) + 1
            val taraName = TARA_NAMES[taraNum - 1]
            val isTaraAuspicious = taraNum in setOf(2, 4, 6, 8, 9)

            // 2. Personal Chandrabala (Transit Moon House from Natal Moon)
            val chandraHouse = ((transitMoonRasi.number - natalMoonRasiNum).mod(12)) + 1
            val isChandraAuspicious = chandraHouse in setOf(1, 3, 6, 7, 10, 11)

            // 3. Panchaka Rahita Check: (Tithi + Vara + Nakshatra + Lagna) mod 9
            val varaNum = (targetDate.dayOfWeek.value % 7) + 1
            val panchakaSum = tithiNum + varaNum + (transitNakIdx + 1) + parsed.lagnaRasi.number
            val panchakaRem = panchakaSum % 9
            val (panchakaStatus, isPanchakaClean) = when (panchakaRem) {
                1 -> "Mrityu Panchaka (Avoid Morning)" to false
                2 -> "Agni Panchaka (Caution)" to false
                4 -> "Raja Panchaka (Avoid Govt/Legal)" to false
                6 -> "Chora Panchaka (Avoid Travel)" to false
                8 -> "Roga Panchaka (Avoid Medical)" to false
                else -> "Panchaka Rahita (Shubha)" to true
            }

            // 4. Activity-specific Nakshatra match
            val isStarIdealForActivity = transitNakIdx in activity.favoredNakshatraIndices
            val isRiktaTithi = (tithiNum % 15) in setOf(4, 9, 14)

            var score = 46
            if (isTaraAuspicious) score += 22
            if (isChandraAuspicious) score += 18
            if (isPanchakaClean) score += 8
            if (isStarIdealForActivity) score += 10
            if (isRiktaTithi) score -= 12
            val finalScore = score.coerceIn(28, 98)

            val verdict = when {
                finalScore >= 85 -> "Uttama (Supreme Muhurta)"
                finalScore >= 70 -> "Shubha (Auspicious)"
                finalScore >= 55 -> "Madhyama (Moderate)"
                else -> "Parihara / Caution"
            }

            val goldenWindow = when (targetDate.dayOfWeek.value) {
                1 -> "09:15–10:45 & 11:48–12:36 (Abhijit)"
                2 -> "09:00–10:30 & 11:48–12:36 (Abhijit)"
                3 -> "07:30–09:00 & 14:00–15:30 (Labha/Amrita)"
                4 -> "06:30–08:00 & 11:48–12:36 (Guru Shubha)"
                5 -> "08:15–10:15 & 11:48–12:36 (Shukra Amrita)"
                6 -> "09:30–11:00 & 13:30–15:00 (Siddha)"
                else -> "07:45–09:15 & 11:48–12:36 (Surya Abhijit)"
            }

            val suitabilityNote = if (isStarIdealForActivity) {
                "$transitNakshatra is classically prescribed for ${activity.title} (${activity.sanskritTitle})."
            } else {
                "$transitNakshatra offers general support; utilize Abhijit Muhurta ($goldenWindow)."
            }

            PersonalizedMuhurtaDayItem(
                dateIso = dateIso,
                weekdayName = weekdayName,
                transitMoonRasi = transitMoonRasi,
                transitNakshatra = transitNakshatra,
                tithiName = tithiName,
                taraNumber = taraNum,
                taraName = taraName,
                isTarabalaAuspicious = isTaraAuspicious,
                chandraHouseFromNatalMoon = chandraHouse,
                isChandrabalaAuspicious = isChandraAuspicious,
                panchakaStatus = panchakaStatus,
                isPanchakaClean = isPanchakaClean,
                activitySuitabilityNote = suitabilityNote,
                goldenWindowHours = goldenWindow,
                totalMuhurtaScore = finalScore,
                verdictBadge = verdict
            )
        }
    }
}
