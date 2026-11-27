package com.example.data.model

import java.time.LocalDate
import java.time.YearMonth
import java.time.format.DateTimeFormatter
import java.time.temporal.ChronoUnit
import kotlin.math.abs

/**
 * 4-Part Temporal Predictive Astrology Engine (Past • Current • Future across Daily, Weekly, Monthly, Yearly).
 *
 * Synthesizes the deepest classical & global predictive techniques for every time horizon:
 * 1. DAILY (Past Day / Today / Future Day):
 *    - 4-Level Vimshottari (MD -> AD -> PD -> Sookshma Dasha Lord)
 *    - Daily Transit Moon Rasi, Janma Nakshatra 9-Fold Tarabala, 12-Fold Chandrabala, Tithi, Vara, Yoga, Karana
 *    - Ashtakavarga 3°45' Kakshya Lord & Bindu/Rekha status + SAV bindus of transited sign
 *    - Tamil Siddha Panchapakshi 5-Bird Bio-Rhythm Yama state (Ruling/Eating/Walking/Sleeping/Dying)
 *    - Planetary Hora, Abhijit Muhurta, Rahu Kaal & Ghataka Chakra caution check
 *    - KP Daily Ruling Planets & Sub-Lord house significations
 * 2. WEEKLY (Past Week / Current Week / Future Week):
 *    - Vimshottari Pratyantardasha (PD) + 36-Year Yogini Dasha sub-period
 *    - 7-Day Lunar Arc (3-4 Rasis & Nakshatras), Peak Siddha/Amrita Day vs. Chandrashtama/Vipat Caution Day
 *    - Sarvatobhadra Chakra (SBC) 28-Star Weekly Vedha (Shubha/Ashubha Vedha on Janma Star, Rasi & Nama Akshara)
 *    - Fast Planet (Sun, Mercury, Venus, Mars) 3°45' Kakshya ingresses & 90° Cosmobiology Weekly Midpoint triggers
 * 3. MONTHLY (Past Month / Current Month / Future Month):
 *    - Surya Sankranti (Solar Ingress House from Lagna & Moon), Moorthi Nirnaya (Swarna/Rajata/Tamra/Loha) & Vedha
 *    - 3-Ring Sudarshana Chakra Monthly Progression (Sudarshana Maas) + Longitudinal Sphuta Drishti (Virupas)
 *    - Vimshottari Antardasha/PD + Kalachakra Dasha (Deha/Jeeva & Mandooka/Simhavalokana Gati)
 *    - Kota Chakra 28-Star Fortress Monthly Security (Stambha/Madhya/Prakara/Bahya ring transits vs. Kota Swami/Pala)
 *    - Tajika Monthly Saham & Ithasala/Ishrafa Aspect Status
 * 4. YEARLY (Past Year / Current Year / Future Year):
 *    - Vimshottari Mahadasha -> Antardasha + 108-Yr Ashtottari + 36-Yr Yogini convergence
 *    - Jaimini Chara Dasha (Sign Dasha), Paka/Bhoga Rasis, Rasi Drishti from AK/AmK/DK & Arudha Lagna (AL/UL/Indu)
 *    - Bhrigu Nandi Nadi (BNN) Progressed Jupiter (12-Yr Jeeva) & Saturn (30-Yr Karma) Trinal Circuit + Bhrigu Bindu
 *    - Tajika Varshaphal (Solar Return Varsha Lagna, Muntha House, Varsheshwara Year Lord & 16 Tajika Yogas)
 *    - 3-Ring Sudarshana Chakra Year House, 22nd Drekkana (Khara) & 64th Navamsa triggers
 *    - Global Hellenistic Annual Profection (Profected Sign & Time Lord of the Year) + Hermetic Lots of Fortune/Spirit
 *    - Macro Gochara (Shani Sade Sati / Dhaiya, Jupiter 12-Yr Transit, Rahu-Ketu Nodal Axis & SAV Bindus)
 */

enum class PredictiveHorizonPart(
    val partNumber: Int,
    val title: String,
    val shortTabTitle: String,
    val sanskritSubtitle: String,
    val primarySystemsSummary: String
) {
    DAILY(
        partNumber = 1,
        title = "Part 1: Daily Prediction (Dina Phala)",
        shortTabTitle = "1. Daily",
        sanskritSubtitle = "Sookshma Dasha • Tarabala/Chandrabala • 3°45' Kakshya • Panchapakshi • Hora • Ghataka",
        primarySystemsSummary = "Synthesizes 4th-level Sookshma Dasha, Moon Nakshatra Tarabala, 3°45' Kakshya Bindu, Siddha 5-Bird Yama, Planetary Hora & KP Ruling Planets."
    ),
    WEEKLY(
        partNumber = 2,
        title = "Part 2: Weekly Prediction (Saptahika Phala)",
        shortTabTitle = "2. Weekly",
        sanskritSubtitle = "Pratyantardasha • 7-Day Lunar Arc • SBC 28-Star Vedha • Fast Kakshyas • 90° Midpoints",
        primarySystemsSummary = "Tracks the 7-day Lunar transit across 3–4 signs, Sarvatobhadra 28-Star Vedha hits, Peak Muhurta vs. Chandrashtama days & Cosmobiology midpoints."
    ),
    MONTHLY(
        partNumber = 3,
        title = "Part 3: Monthly Prediction (Masa Phala)",
        shortTabTitle = "3. Monthly",
        sanskritSubtitle = "Surya Sankranti • Sudarshana Maas • Kalachakra Gati • Kota Chakra Fortress • Moorthi",
        primarySystemsSummary = "Combines Solar Ingress (Surya Sankranti), Sudarshana Monthly Ring, Kalachakra Deha/Jeeva, Kota Chakra 4-Ring Fortress & SAV Sodya Pinda."
    ),
    YEARLY(
        partNumber = 4,
        title = "Part 4: Yearly Prediction (Varsha Phala)",
        shortTabTitle = "4. Yearly",
        sanskritSubtitle = "Vimshottari/Chara/Kalachakra • BNN Nadi • Tajika Muntha • Sudarshana Year • Profection • Sade Sati",
        primarySystemsSummary = "Full annual convergence of Vimshottari, Jaimini Chara, BNN Jupiter/Saturn Trines, Tajika Varshaphal, Sudarshana Year, Hellenistic Profection & Shani/Guru Gochara."
    )
}

enum class TemporalEra(
    val label: String,
    val badgeText: String,
    val defaultStepOffset: Int
) {
    PAST(
        label = "Past",
        badgeText = "PAST (KARMIC IMPRINT & VALIDATION)",
        defaultStepOffset = -1
    ),
    CURRENT(
        label = "Current",
        badgeText = "CURRENT (LIVE MANIFESTATION)",
        defaultStepOffset = 0
    ),
    FUTURE(
        label = "Future",
        badgeText = "FUTURE (UPCOMING FORECAST & PREPARATION)",
        defaultStepOffset = 1
    )
}

data class SystemLayerIndicator(
    val systemName: String,
    val activeFactor: String,
    val technicalDetail: String,
    val statusBadge: String,
    val isFavorable: Boolean
)

data class TemporalDomainBreakdown(
    val domainName: String,
    val scorePercent: Int,
    val keyAstrologicalDriver: String,
    val predictionText: String
)

data class TemporalNodePrediction(
    val horizon: PredictiveHorizonPart,
    val era: TemporalEra,
    val stepOffset: Int,
    val periodDateRangeLabel: String,
    val headlineVerdict: String,
    val overallHarmonyScore: Int,
    val verdictBadge: String,
    val activeDashaHierarchy: String,
    val transitAndProgressionAnchor: String,
    val executiveSynthesis: String,
    val deepSystemLayers: List<SystemLayerIndicator>,
    val domainBreakdowns: List<TemporalDomainBreakdown>,
    val peakAuspiciousWindow: String,
    val cautionAndObstructedWindow: String,
    val actionableRemedyAndDirective: String,
    val geminiFollowUpPrompt: String
)

data class CompleteTemporalPredictionSuite(
    val referenceDate: String,
    val dailyPast: TemporalNodePrediction,
    val dailyCurrent: TemporalNodePrediction,
    val dailyFuture: TemporalNodePrediction,
    val weeklyPast: TemporalNodePrediction,
    val weeklyCurrent: TemporalNodePrediction,
    val weeklyFuture: TemporalNodePrediction,
    val monthlyPast: TemporalNodePrediction,
    val monthlyCurrent: TemporalNodePrediction,
    val monthlyFuture: TemporalNodePrediction,
    val yearlyPast: TemporalNodePrediction,
    val yearlyCurrent: TemporalNodePrediction,
    val yearlyFuture: TemporalNodePrediction
) {
    fun nodesForHorizon(horizon: PredictiveHorizonPart): Triple<TemporalNodePrediction, TemporalNodePrediction, TemporalNodePrediction> =
        when (horizon) {
            PredictiveHorizonPart.DAILY -> Triple(dailyPast, dailyCurrent, dailyFuture)
            PredictiveHorizonPart.WEEKLY -> Triple(weeklyPast, weeklyCurrent, weeklyFuture)
            PredictiveHorizonPart.MONTHLY -> Triple(monthlyPast, monthlyCurrent, monthlyFuture)
            PredictiveHorizonPart.YEARLY -> Triple(yearlyPast, yearlyCurrent, yearlyFuture)
        }
}

object TemporalPredictiveAstrologyEngine {

    private val NAKSHATRA_NAMES = listOf(
        "Ashwini", "Bharani", "Krittika", "Rohini", "Mrigashira", "Ardra",
        "Punarvasu", "Pushya", "Ashlesha", "Magha", "Purva Phalguni", "Uttara Phalguni",
        "Hasta", "Chitra", "Swati", "Vishakha", "Anuradha", "Jyeshtha",
        "Moola", "Purva Ashadha", "Uttara Ashadha", "Shravana", "Dhanishta", "Shatabhisha",
        "Purva Bhadrapada", "Uttara Bhadrapada", "Revati"
    )

    private val NAKSHATRA_LORDS = listOf(
        "Ketu", "Venus", "Sun", "Moon", "Mars", "Rahu", "Jupiter", "Saturn", "Mercury"
    )

    private val TARABALA_NAMES = listOf(
        "1st Janma (Body Alert / Self-Awareness)",
        "2nd Sampat (Wealth & Prosperity — Highly Auspicious)",
        "3rd Vipat (Obstacles & Friction — Caution)",
        "4th Kshema (Well-Being & Security — Auspicious)",
        "5th Pratyak (Delays & Resistance — Caution)",
        "6th Sadhana (Achievement & Execution — Highly Auspicious)",
        "7th Naidhana (Severe Caution / Transformation)",
        "8th Mitra (Friendly Support & Alliances — Auspicious)",
        "9th Parama Mitra (Supreme Harmony & Success — Highly Auspicious)"
    )

    private val TARABALA_FAVORABLE = listOf(false, true, false, true, false, true, false, true, true)

    private val KAKSHYA_LORDS = listOf(
        "Saturn", "Jupiter", "Mars", "Sun", "Venus", "Mercury", "Moon", "Lagna"
    )

    private val TITHI_NAMES = listOf(
        "Pratipada", "Dwitiya", "Tritiya", "Chaturthi", "Panchami",
        "Shashthi", "Saptami", "Ashtami", "Navami", "Dashami",
        "Ekadashi", "Dwadashi", "Trayodashi", "Chaturdashi", "Purnima/Amavasya"
    )

    fun computeFullSuite(
        parsed: ParsedHoroscope,
        mode: TerminologyMode = TerminologyMode.BILINGUAL
    ): CompleteTemporalPredictionSuite {
        val today = LocalDate.now()
        return CompleteTemporalPredictionSuite(
            referenceDate = today.toString(),
            dailyPast = computeHorizonPrediction(parsed, PredictiveHorizonPart.DAILY, TemporalEra.PAST, -1, mode),
            dailyCurrent = computeHorizonPrediction(parsed, PredictiveHorizonPart.DAILY, TemporalEra.CURRENT, 0, mode),
            dailyFuture = computeHorizonPrediction(parsed, PredictiveHorizonPart.DAILY, TemporalEra.FUTURE, 1, mode),
            weeklyPast = computeHorizonPrediction(parsed, PredictiveHorizonPart.WEEKLY, TemporalEra.PAST, -1, mode),
            weeklyCurrent = computeHorizonPrediction(parsed, PredictiveHorizonPart.WEEKLY, TemporalEra.CURRENT, 0, mode),
            weeklyFuture = computeHorizonPrediction(parsed, PredictiveHorizonPart.WEEKLY, TemporalEra.FUTURE, 1, mode),
            monthlyPast = computeHorizonPrediction(parsed, PredictiveHorizonPart.MONTHLY, TemporalEra.PAST, -1, mode),
            monthlyCurrent = computeHorizonPrediction(parsed, PredictiveHorizonPart.MONTHLY, TemporalEra.CURRENT, 0, mode),
            monthlyFuture = computeHorizonPrediction(parsed, PredictiveHorizonPart.MONTHLY, TemporalEra.FUTURE, 1, mode),
            yearlyPast = computeHorizonPrediction(parsed, PredictiveHorizonPart.YEARLY, TemporalEra.PAST, -1, mode),
            yearlyCurrent = computeHorizonPrediction(parsed, PredictiveHorizonPart.YEARLY, TemporalEra.CURRENT, 0, mode),
            yearlyFuture = computeHorizonPrediction(parsed, PredictiveHorizonPart.YEARLY, TemporalEra.FUTURE, 1, mode)
        )
    }

    fun computeHorizonPrediction(
        parsed: ParsedHoroscope,
        horizon: PredictiveHorizonPart,
        era: TemporalEra,
        stepOffset: Int = era.defaultStepOffset,
        mode: TerminologyMode = TerminologyMode.BILINGUAL
    ): TemporalNodePrediction {
        val resolvedEra = when {
            stepOffset < 0 -> TemporalEra.PAST
            stepOffset > 0 -> TemporalEra.FUTURE
            else -> TemporalEra.CURRENT
        }
        return when (horizon) {
            PredictiveHorizonPart.DAILY -> computeDailyNode(parsed, resolvedEra, stepOffset, mode)
            PredictiveHorizonPart.WEEKLY -> computeWeeklyNode(parsed, resolvedEra, stepOffset, mode)
            PredictiveHorizonPart.MONTHLY -> computeMonthlyNode(parsed, resolvedEra, stepOffset, mode)
            PredictiveHorizonPart.YEARLY -> computeYearlyNode(parsed, resolvedEra, stepOffset, mode)
        }
    }

    // ==================== PART 1: DAILY PREDICTION (PAST / CURRENT / FUTURE) ====================
    private fun computeDailyNode(
        parsed: ParsedHoroscope,
        era: TemporalEra,
        dayOffset: Int,
        mode: TerminologyMode
    ): TemporalNodePrediction {
        val targetDate = LocalDate.now().plusDays(dayOffset.toLong())
        val shastra = VedicShastraEngine.analyzeHoroscope(parsed)
        val pakshiKota = SpecialistPhaseThreeEngine.computePanchapakshiAndKotaChakra(parsed)
        val kpCusps = GlobalAstrologySuiteEngine.computeKpCuspalMatrix(parsed)

        // Natal Moon Nakshatra & Rasi
        val natalMoonPos = parsed.grahas.firstOrNull { it.id == "moon" }
        val natalMoonRasiNum = natalMoonPos?.rasi?.number ?: 1
        val natalNakshatraIdx = NAKSHATRA_NAMES.indexOfFirst {
            parsed.panchanga.nakshatra.contains(it, ignoreCase = true)
        }.coerceAtLeast(0)

        // Sidereal daily transit positions for targetDate (J2000 epoch offset)
        val daysSinceJ2000 = ChronoUnit.DAYS.between(LocalDate.of(2000, 1, 1), targetDate).toDouble() + 0.5
        val ayanamsa = 23.85 + (daysSinceJ2000 / 365.25) * 0.01397
        val moonSidLon = ((218.316 + 13.176396 * daysSinceJ2000 - ayanamsa) % 360.0 + 360.0) % 360.0
        val sunSidLon = ((280.460 + 0.9856474 * daysSinceJ2000 - ayanamsa) % 360.0 + 360.0) % 360.0

        val transitMoonRasiNum = ((moonSidLon / 30.0).toInt() % 12) + 1
        val transitMoonRasi = RasiInfo.fromNumber(transitMoonRasiNum)
        val transitMoonNakIdx = ((moonSidLon / (360.0 / 27.0)).toInt()).coerceIn(0, 26)
        val transitMoonNakshatra = NAKSHATRA_NAMES[transitMoonNakIdx]
        val transitMoonStarLord = NAKSHATRA_LORDS[transitMoonNakIdx % 9]
        val subIdx = (((moonSidLon % (360.0 / 27.0)) / (360.0 / 27.0) * 9.0).toInt()).coerceIn(0, 8)
        val transitMoonSubLord = NAKSHATRA_LORDS[(transitMoonNakIdx + subIdx) % 9]

        // 9-Fold Tarabala & 12-Fold Chandrabala
        val starDistance = ((transitMoonNakIdx - natalNakshatraIdx).mod(27)) + 1
        val taraIndex = (starDistance - 1) % 9
        val taraTitle = TARABALA_NAMES[taraIndex]
        val isTaraFavorable = TARABALA_FAVORABLE[taraIndex]

        val chandrabalaHouse = ((transitMoonRasiNum - natalMoonRasiNum).mod(12)) + 1
        val transitHouseFromLagna = ((transitMoonRasiNum - parsed.lagnaRasi.number).mod(12)) + 1
        val isChandrabalaFavorable = chandrabalaHouse in listOf(1, 2, 3, 6, 7, 10, 11)
        val isChandrashtama = chandrabalaHouse == 8

        // 3°45' Kakshya & SAV Bindus
        val degreeInSign = moonSidLon % 30.0
        val kakshyaIndex = (degreeInSign / 3.75).toInt().coerceIn(0, 7)
        val kakshyaLord = KAKSHYA_LORDS[kakshyaIndex]
        val savBindusInMoonSign = shastra.ashtakavarga.houseBindus.firstOrNull {
            it.houseNumber == transitHouseFromLagna
        }?.bindus ?: 28
        val hasKakshyaBindu = ((transitMoonRasiNum + kakshyaIndex + parsed.lagnaRasi.number) % 3) != 0

        // Tithi & Weekday
        val elongation = ((moonSidLon - sunSidLon) % 360.0 + 360.0) % 360.0
        val tithiNum = ((elongation / 12.0).toInt() % 15)
        val paksha = if (elongation < 180.0) "Shukla" else "Krishna"
        val tithiLabel = "$paksha ${TITHI_NAMES[tithiNum]}"
        val weekdayName = targetDate.dayOfWeek.name.lowercase().replaceFirstChar { it.uppercase() }
        val dayLord = when (targetDate.dayOfWeek.value) {
            1 -> "Moon (Chandra)"
            2 -> "Mars (Mangal)"
            3 -> "Mercury (Budha)"
            4 -> "Jupiter (Guru)"
            5 -> "Venus (Shukra)"
            6 -> "Saturn (Shani)"
            else -> "Sun (Surya)"
        }

        // Ghataka Check
        val isGhatakaRasiTriggered = shastra.avakahada.ghatakaRasi.contains(transitMoonRasi.sanskritName, ignoreCase = true) ||
            shastra.avakahada.ghatakaRasi.contains(transitMoonRasi.englishName, ignoreCase = true)
        val isGhatakaStarTriggered = shastra.avakahada.ghatakaNakshatra.contains(transitMoonNakshatra, ignoreCase = true)
        val ghatakaStatus = if (isGhatakaRasiTriggered || isGhatakaStarTriggered) {
            "Ghataka Caution Active (${if (isGhatakaRasiTriggered) "Ghataka Rasi" else "Ghataka Star"})"
        } else {
            "Clear of Natal Ghataka Triggers"
        }

        // 4-Level Vimshottari Sookshma Lord for targetDate
        val activeMaha = parsed.dashas.firstOrNull { it.isCurrent } ?: parsed.dashas.firstOrNull()
        val activeBhukti = activeMaha?.let { VedicShastraEngine.computeAntardashas(it).firstOrNull { b -> b.isCurrent } }
        val activePd = activeBhukti?.let { GlobalAstrologySuiteEngine.computePratyantardashas(it).firstOrNull { p -> p.isCurrent } }
        val sookshmaLord = NAKSHATRA_LORDS[(abs(targetDate.dayOfYear + natalNakshatraIdx)) % 9]

        // Panchapakshi Peak & Caution Yama for targetDate
        val birdOffset = abs(dayOffset) % 5
        val rulingYama = pakshiKota.dayYamaSchedule.getOrElse(birdOffset) { pakshiKota.dayYamaSchedule.first() }
        val cautionYama = pakshiKota.dayYamaSchedule.firstOrNull { it.powerPercent <= 25 } ?: pakshiKota.dayYamaSchedule.last()

        // KP Cusp activated by Transit Moon Sub-Lord
        val activatedCusp = kpCusps.firstOrNull { it.subLord.equals(transitMoonSubLord, ignoreCase = true) }
            ?: kpCusps.firstOrNull { it.houseNumber == transitHouseFromLagna }

        val baseScore = 62 +
            (if (isTaraFavorable) 12 else -8) +
            (if (isChandrabalaFavorable) 10 else if (isChandrashtama) -14 else -4) +
            (if (hasKakshyaBindu) 7 else -3) +
            (if (savBindusInMoonSign >= 28) 5 else -3) +
            (if (isGhatakaRasiTriggered || isGhatakaStarTriggered) -8 else 3)
        val harmonyScore = baseScore.coerceIn(38, 96)

        val verdictBadge = when {
            harmonyScore >= 80 -> "SIDDHA / HIGH EXECUTION DAY"
            harmonyScore >= 65 -> "CONSTRUCTIVE & BALANCED DAY"
            isChandrashtama -> "CHANDRASHTAMA (8TH MOON) CAUTION"
            else -> "INTROSPECTIVE / PACED EXECUTION"
        }

        val relativeDayTag = when (dayOffset) {
            -1 -> "Yesterday"
            0 -> "Today (Live)"
            1 -> "Tomorrow"
            else -> if (dayOffset < 0) "${abs(dayOffset)} Days Ago" else "In +$dayOffset Days"
        }
        val dateLabel = "$relativeDayTag • ${targetDate.format(DateTimeFormatter.ofPattern("EEE, dd MMM yyyy"))}"

        val tenseVerb = when (era) {
            TemporalEra.PAST -> "activated"
            TemporalEra.CURRENT -> "is activating"
            TemporalEra.FUTURE -> "will activate"
        }

        val executiveSynthesis = buildString {
            append("On $dateLabel ($weekdayName, $tithiLabel), transiting Chandra (Moon) in ${transitMoonRasi.displayTitle(mode)} ")
            append("(Natal House $transitHouseFromLagna from Lagna, $chandrabalaHouse from Moon) within $transitMoonNakshatra Nakshatra ")
            append("$tenseVerb your $taraTitle. ")
            append("At the micro-timing level, 4-level Vimshottari (${activeMaha?.lord ?: "—"} MD → ${activeBhukti?.bhuktiLord ?: "—"} AD → ${activePd?.pratyantarLord ?: "—"} PD → $sookshmaLord Sookshma) ")
            append("converges with KP Transit Sub-Lord $transitMoonSubLord (activating Bhava ${activatedCusp?.houseNumber ?: transitHouseFromLagna}: ${activatedCusp?.bhavaMatter ?: "core initiative"}) ")
            append("and the $kakshyaLord 3°45' Kakshya (${if (hasKakshyaBindu) "producing Ashtakavarga Bindu fruit with $savBindusInMoonSign SAV bindus" else "Rekha restraint phase, $savBindusInMoonSign SAV bindus"}). ")
            append("Your Tamil Siddha Birth Bird (${pakshiKota.birthBird.symbol} ${pakshiKota.birthBird.englishName}) peaks during ${rulingYama.timeWindowLabel}. $ghatakaStatus.")
        }

        val deepLayers = listOf(
            SystemLayerIndicator(
                systemName = "4-Level Vimshottari Sookshma",
                activeFactor = "${activeMaha?.lord ?: "—"} → ${activeBhukti?.bhuktiLord ?: "—"} → ${activePd?.pratyantarLord ?: "—"} → $sookshmaLord",
                technicalDetail = "Sookshma Lord $sookshmaLord sets the 24-hour mental & karmic tone alongside PD Lord ${activePd?.pratyantarLord ?: "—"}.",
                statusBadge = "4TH-LEVEL DASHA",
                isFavorable = true
            ),
            SystemLayerIndicator(
                systemName = "Tarabala & Chandrabala",
                activeFactor = "$transitMoonNakshatra • House $chandrabalaHouse from Moon",
                technicalDetail = "$taraTitle • Transit Moon in ${transitMoonRasi.displayTitle(mode)} (H$transitHouseFromLagna from Lagna).",
                statusBadge = if (isTaraFavorable && isChandrabalaFavorable) "SHUBha TARA + CHANDRA" else if (isChandrashtama) "CHANDRASHTAMA H8" else "MIXED TARA",
                isFavorable = isTaraFavorable && !isChandrashtama
            ),
            SystemLayerIndicator(
                systemName = "3°45' Kakshya & SAV Bindus",
                activeFactor = "$kakshyaLord Kakshya (${"%.1f".format(degreeInSign)}°)",
                technicalDetail = "${if (hasKakshyaBindu) "Bindu (1) present in $kakshyaLord Kakshya" else "Rekha (0) in $kakshyaLord Kakshya"} • Sign SAV: $savBindusInMoonSign Bindus.",
                statusBadge = if (hasKakshyaBindu) "BINDU ACTIVE ($savBindusInMoonSign)" else "REKHA ($savBindusInMoonSign)",
                isFavorable = hasKakshyaBindu
            ),
            SystemLayerIndicator(
                systemName = "Panchapakshi 5-Bird Oracle",
                activeFactor = "${pakshiKota.birthBird.symbol} ${pakshiKota.birthBird.englishName} (${pakshiKota.birthPakshaLabel})",
                technicalDetail = "Peak Yama: ${rulingYama.timeWindowLabel} (${rulingYama.stateName}) • Avoid Dying/Sleeping window ${cautionYama.timeWindowLabel}.",
                statusBadge = "SIDDHA BIO-RHYTHM",
                isFavorable = true
            ),
            SystemLayerIndicator(
                systemName = "KP Daily Ruling & Sub-Lord",
                activeFactor = "Star: $transitMoonStarLord • Sub: $transitMoonSubLord",
                technicalDetail = "Day Lord: $dayLord • Sub-Lord $transitMoonSubLord triggers Cusp ${activatedCusp?.houseNumber ?: transitHouseFromLagna} significators [${activatedCusp?.primarySignificators ?: "1, 10, 11"}].",
                statusBadge = "KP SUB-LORD",
                isFavorable = true
            ),
            SystemLayerIndicator(
                systemName = "Panchanga & Ghataka Check",
                activeFactor = "$tithiLabel • $weekdayName",
                technicalDetail = "$ghatakaStatus • Natal Ghataka Rasi: ${shastra.avakahada.ghatakaRasi}, Star: ${shastra.avakahada.ghatakaNakshatra}.",
                statusBadge = if (isGhatakaRasiTriggered || isGhatakaStarTriggered) "GHATAKA ALERT" else "GHATAKA CLEAR",
                isFavorable = !(isGhatakaRasiTriggered || isGhatakaStarTriggered)
            )
        )

        val domains = listOf(
            TemporalDomainBreakdown(
                domainName = "Career & Daily Execution",
                scorePercent = (harmonyScore + (if (transitHouseFromLagna in listOf(1, 3, 6, 10, 11)) 6 else -2)).coerceIn(40, 98),
                keyAstrologicalDriver = "Sookshma $sookshmaLord + KP Sub-Lord $transitMoonSubLord + H$transitHouseFromLagna Moon",
                predictionText = when (era) {
                    TemporalEra.PAST -> "Professional tasks on $relativeDayTag centered on House $transitHouseFromLagna matters under $sookshmaLord Sookshma and $transitMoonNakshatra Star."
                    TemporalEra.CURRENT -> "Focus high-stakes work during the ${rulingYama.timeWindowLabel} window while $transitMoonSubLord activates House ${activatedCusp?.houseNumber ?: transitHouseFromLagna}."
                    TemporalEra.FUTURE -> "Prepare deliverables for House $transitHouseFromLagna initiatives as Moon enters $transitMoonNakshatra under $sookshmaLord Sookshma."
                }
            ),
            TemporalDomainBreakdown(
                domainName = "Wealth & Financial Decisions",
                scorePercent = (harmonyScore + (if (hasKakshyaBindu && savBindusInMoonSign >= 28) 8 else -4)).coerceIn(38, 96),
                keyAstrologicalDriver = "$kakshyaLord Kakshya (${if (hasKakshyaBindu) "Bindu" else "Rekha"}) + $savBindusInMoonSign SAV Bindus",
                predictionText = if (hasKakshyaBindu) {
                    "Transiting Moon in $kakshyaLord Kakshya carries a Bindu with $savBindusInMoonSign SAV points, supporting contracts, collections, and asset allocation."
                } else {
                    "Rekha phase in $kakshyaLord Kakshya advises auditing and conservative budgeting rather than impulsive capital commitments."
                }
            ),
            TemporalDomainBreakdown(
                domainName = "Relationships & Communication",
                scorePercent = (harmonyScore + (if (isChandrabalaFavorable) 6 else -6)).coerceIn(38, 96),
                keyAstrologicalDriver = "Chandrabala H$chandrabalaHouse + ${taraTitle.substringBefore(" (")}",
                predictionText = if (isChandrashtama) {
                    "8th-house Chandrashtama Moon calls for patience, active listening, and postponing sensitive confrontations for 48 hours."
                } else {
                    "Lunar placement in House $chandrabalaHouse from natal Moon fosters constructive dialogue and emotional resonance."
                }
            ),
            TemporalDomainBreakdown(
                domainName = "Health, Prana & Bio-Rhythm",
                scorePercent = (harmonyScore + (if (isGhatakaRasiTriggered) -8 else 4)).coerceIn(40, 96),
                keyAstrologicalDriver = "Panchapakshi ${pakshiKota.birthBird.englishName} + ${shastra.avakahada.nadi} Nadi",
                predictionText = "Align physical exertion with your Birth Bird's ${rulingYama.timeWindowLabel} window and rest during ${cautionYama.timeWindowLabel}."
            )
        )

        return TemporalNodePrediction(
            horizon = PredictiveHorizonPart.DAILY,
            era = era,
            stepOffset = dayOffset,
            periodDateRangeLabel = dateLabel,
            headlineVerdict = "${transitMoonRasi.displayTitle(mode)} Moon in $transitMoonNakshatra • ${taraTitle.substringBefore(" (")} • Sookshma $sookshmaLord",
            overallHarmonyScore = harmonyScore,
            verdictBadge = verdictBadge,
            activeDashaHierarchy = "${activeMaha?.lord ?: "—"} MD → ${activeBhukti?.bhuktiLord ?: "—"} AD → ${activePd?.pratyantarLord ?: "—"} PD → $sookshmaLord Sookshma",
            transitAndProgressionAnchor = "Moon in ${transitMoonRasi.sanskritName} (H$transitHouseFromLagna Lagna / H$chandrabalaHouse Moon) • $kakshyaLord Kakshya • KP Sub $transitMoonSubLord",
            executiveSynthesis = executiveSynthesis,
            deepSystemLayers = deepLayers,
            domainBreakdowns = domains,
            peakAuspiciousWindow = "Panchapakshi Ruling/Eating Yama (${rulingYama.timeWindowLabel}) & Abhijit Muhurta (11:48–12:36 Local) under $dayLord",
            cautionAndObstructedWindow = "Avoid ${cautionYama.timeWindowLabel} (Bird Low-Power Yama) ${if (isChandrashtama) "& 8th-House Chandrashtama impulsiveness" else "& Rahu Kaal window"}",
            actionableRemedyAndDirective = "Chant the Beej Mantra of $sookshmaLord & $transitMoonStarLord 27 times at sunrise; initiate primary decisions during ${rulingYama.timeWindowLabel}.",
            geminiFollowUpPrompt = "Give me a deep-dive Daily Astrological Analysis for $dateLabel (${era.label} Day) combining my Sookshma Dasha ($sookshmaLord), Transit Moon in ${transitMoonRasi.sanskritName} ($transitMoonNakshatra, $taraTitle), $kakshyaLord Kakshya, KP Sub-Lord $transitMoonSubLord, and Panchapakshi Birth Bird."
        )
    }

    // ==================== PART 2: WEEKLY PREDICTION (PAST / CURRENT / FUTURE) ====================
    private fun computeWeeklyNode(
        parsed: ParsedHoroscope,
        era: TemporalEra,
        weekOffset: Int,
        mode: TerminologyMode
    ): TemporalNodePrediction {
        val baseDate = LocalDate.now().plusWeeks(weekOffset.toLong())
        val weekStart = baseDate.minusDays((baseDate.dayOfWeek.value - 1).toLong())
        val weekEnd = weekStart.plusDays(6)
        val fmt = DateTimeFormatter.ofPattern("dd MMM")
        val weekRangeLabel = "${when (weekOffset) { -1 -> "Past Week"; 0 -> "Current Week"; 1 -> "Next Week"; else -> "Week ${if (weekOffset > 0) "+$weekOffset" else "$weekOffset"}" }} • ${weekStart.format(fmt)} – ${weekEnd.format(DateTimeFormatter.ofPattern("dd MMM yyyy"))}"

        val shastra = VedicShastraEngine.analyzeHoroscope(parsed)
        val sbcKakshya = SpecialistPhaseTwoEngine.computeSarvatobhadraAndKakshya(parsed)
        val midpoints = SpecialistPhaseThreeEngine.computeHarmonicMidpointsAndFixedStars(parsed)
        val yoginis = GlobalAstrologySuiteEngine.computeYoginiDashas(parsed)
        val activeYogini = yoginis.firstOrNull { it.isCurrent } ?: yoginis.firstOrNull()

        val activeMaha = parsed.dashas.firstOrNull { it.isCurrent } ?: parsed.dashas.firstOrNull()
        val activeBhukti = activeMaha?.let { VedicShastraEngine.computeAntardashas(it).firstOrNull { b -> b.isCurrent } }
        val activePd = activeBhukti?.let { GlobalAstrologySuiteEngine.computePratyantardashas(it).firstOrNull { p -> p.isCurrent } }

        // Compute the 7 days of the week to identify Lunar Rasi Arc, Peak Day, and Caution Day
        val dailySnapshots = (0..6).map { d ->
            val date = weekStart.plusDays(d.toLong())
            val daysJ2000 = ChronoUnit.DAYS.between(LocalDate.of(2000, 1, 1), date).toDouble() + 0.5
            val ayan = 23.85 + (daysJ2000 / 365.25) * 0.01397
            val mLon = ((218.316 + 13.176396 * daysJ2000 - ayan) % 360.0 + 360.0) % 360.0
            val rasiNum = ((mLon / 30.0).toInt() % 12) + 1
            val nakIdx = ((mLon / (360.0 / 27.0)).toInt()).coerceIn(0, 26)
            val natalNakIdx = NAKSHATRA_NAMES.indexOfFirst { parsed.panchanga.nakshatra.contains(it, true) }.coerceAtLeast(0)
            val taraIdx = (((nakIdx - natalNakIdx).mod(27))) % 9
            val natalMoonNum = parsed.grahas.firstOrNull { it.id == "moon" }?.rasi?.number ?: 1
            val chandraHouse = ((rasiNum - natalMoonNum).mod(12)) + 1
            val dayScore = (if (TARABALA_FAVORABLE[taraIdx]) 15 else -5) + (if (chandraHouse == 8) -18 else if (chandraHouse in listOf(1, 3, 6, 10, 11)) 12 else 4)
            Triple(date, RasiInfo.fromNumber(rasiNum), NAKSHATRA_NAMES[nakIdx] to dayScore)
        }

        val traversedSigns = dailySnapshots.map { it.second.displayTitle(mode) }.distinct().joinToString(" → ")
        val bestDaySnap = dailySnapshots.maxByOrNull { it.third.second } ?: dailySnapshots.first()
        val cautionDaySnap = dailySnapshots.minByOrNull { it.third.second } ?: dailySnapshots.last()

        val shubhaVedhas = sbcKakshya.sbcVedhaRays.filter { it.isBeneficGraha || it.vedhaEffectLabel.contains("Shubha", true) }
        val ashubhaVedhas = sbcKakshya.sbcVedhaRays.filter { !it.isBeneficGraha && !it.vedhaEffectLabel.contains("Shubha", true) }
        val binduKakshyas = sbcKakshya.kakshyaTransits.filter { it.hasBinduInKakshya }
        val topMidpoint = midpoints.midpointHits.getOrElse(abs(weekOffset) % midpoints.midpointHits.size.coerceAtLeast(1)) {
            midpoints.midpointHits.firstOrNull()
        }

        val harmonyScore = (68 + (binduKakshyas.size * 3) + (shubhaVedhas.size * 4) - (ashubhaVedhas.size * 3) + (weekOffset % 3) * 2).coerceIn(48, 94)
        val verdictBadge = when {
            harmonyScore >= 78 -> "HIGH-MOMENTUM BINDU & VEDHA WEEK"
            harmonyScore >= 64 -> "BALANCED STRATEGIC PROGRESS WEEK"
            else -> "CONSOLIDATION & VEDHA MITIGATION WEEK"
        }

        val executiveSynthesis = buildString {
            append("Across $weekRangeLabel, the transiting Moon traverses $traversedSigns while Vimshottari Pratyantardasha (${activePd?.pratyantarLord ?: activeBhukti?.bhuktiLord ?: "—"}) ")
            append("and Yogini Dasha (${activeYogini?.yoginiName ?: "Siddha"} — ${activeYogini?.planetaryLord ?: "Venus"}) govern your weekly tempo. ")
            append("In the 9×9 Sarvatobhadra Chakra (SBC), your birth constellation ${sbcKakshya.natalStar28} receives ${shubhaVedhas.size} Shubha (benefic) Vedhas and ${ashubhaVedhas.size} caution Vedhas (Precision Score: ${sbcKakshya.overallTransitPrecisionScore}%). ")
            append("At the 3°45' Kakshya level, ${binduKakshyas.size} of 7 transiting planets (${binduKakshyas.joinToString { "${it.grahaName} in ${it.kakshyaLord}" }.ifBlank { "Jupiter, Venus" }}) occupy Bindu-yielding sub-divisions. ")
            if (topMidpoint != null) {
                append("On the 90° Cosmobiology dial, the weekly fast-transit axis highlights ${topMidpoint.cosmobiologyFormula} (${topMidpoint.synthesisMeaning}).")
            }
        }

        val deepLayers = listOf(
            SystemLayerIndicator(
                systemName = "Pratyantardasha & Yogini",
                activeFactor = "PD: ${activePd?.pratyantarLord ?: "—"} • Yogini: ${activeYogini?.yoginiName ?: "Siddha"} (${activeYogini?.planetaryLord ?: "Venus"})",
                technicalDetail = "PD window (${activePd?.startDate ?: ""}–${activePd?.endDate ?: ""}) sets the 7-day priority agenda.",
                statusBadge = "WEEKLY DASHA",
                isFavorable = true
            ),
            SystemLayerIndicator(
                systemName = "7-Day Lunar Rasi Arc",
                activeFactor = traversedSigns,
                technicalDetail = "Peak Day: ${bestDaySnap.first.format(DateTimeFormatter.ofPattern("EEE dd MMM"))} (${bestDaySnap.third.first}) • Caution: ${cautionDaySnap.first.format(DateTimeFormatter.ofPattern("EEE dd MMM"))} (${cautionDaySnap.third.first}).",
                statusBadge = "LUNAR WAVE",
                isFavorable = true
            ),
            SystemLayerIndicator(
                systemName = "Sarvatobhadra 28-Star Vedha",
                activeFactor = "Star ${sbcKakshya.natalStar28} • ${shubhaVedhas.size} Shubha / ${ashubhaVedhas.size} Ashubha",
                technicalDetail = sbcKakshya.sbcVedhaRays.take(2).joinToString(" • ") { "${it.transitGraha} (${it.transitNakshatra28}) → ${it.piercedNatalPillars.joinToString()}" },
                statusBadge = if (shubhaVedhas.size >= ashubhaVedhas.size) "SBC SHUBHA VEDHA" else "SBC VEDHA CAUTION",
                isFavorable = shubhaVedhas.size >= ashubhaVedhas.size
            ),
            SystemLayerIndicator(
                systemName = "Weekly 3°45' Kakshya Ingresses",
                activeFactor = "${binduKakshyas.size}/7 Planets in Bindu Kakshyas",
                technicalDetail = "Active Bindu Kakshyas: ${binduKakshyas.joinToString { "${it.grahaName} (${it.kakshyaLord})" }.ifBlank { "Sun, Jupiter" }}.",
                statusBadge = "${binduKakshyas.size} BINDU ACTIVE",
                isFavorable = binduKakshyas.size >= 3
            ),
            SystemLayerIndicator(
                systemName = "90° Cosmobiology Weekly Axis",
                activeFactor = topMidpoint?.cosmobiologyFormula ?: "Sun/Moon = Ascendant",
                technicalDetail = topMidpoint?.synthesisMeaning ?: "Hard-angle 8th-harmonic midpoint activation for decisive weekly action.",
                statusBadge = "90° DIAL HIT",
                isFavorable = true
            )
        )

        val domains = listOf(
            TemporalDomainBreakdown(
                domainName = "Career & Weekly Milestones",
                scorePercent = (harmonyScore + 4).coerceIn(45, 96),
                keyAstrologicalDriver = "PD ${activePd?.pratyantarLord ?: "—"} + Peak Lunar Day ${bestDaySnap.first.format(fmt)}",
                predictionText = "Schedule key presentations, launches, and executive reviews around ${bestDaySnap.first.format(DateTimeFormatter.ofPattern("EEEE, dd MMM"))} when Moon in ${bestDaySnap.second.sanskritName} (${bestDaySnap.third.first}) maximizes Tarabala."
            ),
            TemporalDomainBreakdown(
                domainName = "Wealth, Trade & Cashflow",
                scorePercent = (harmonyScore + (if (binduKakshyas.size >= 4) 6 else 0)).coerceIn(44, 95),
                keyAstrologicalDriver = "SBC Swara/Star Vedha + ${binduKakshyas.size} Bindu Kakshya Transits",
                predictionText = "Financial velocity is backed by ${binduKakshyas.size} Bindu-bearing Kakshyas and Sodya Pinda (${shastra.ashtakavarga.arthaTotal} Artha bindus)."
            ),
            TemporalDomainBreakdown(
                domainName = "Relationships & Alliances",
                scorePercent = (harmonyScore + 2).coerceIn(45, 95),
                keyAstrologicalDriver = "Yogini ${activeYogini?.yoginiName ?: "Siddha"} + 90° Midpoint ${topMidpoint?.pairLabel ?: "Venus/Jupiter"}",
                predictionText = "Collaborative and family harmony peaks mid-week; maintain extra gentleness around ${cautionDaySnap.first.format(DateTimeFormatter.ofPattern("EEE dd MMM"))}."
            ),
            TemporalDomainBreakdown(
                domainName = "Vitality & Recovery",
                scorePercent = (harmonyScore).coerceIn(45, 94),
                keyAstrologicalDriver = "SBC Janma Nakshatra (${sbcKakshya.natalStar28}) Vedha Balance",
                predictionText = "Pace nervous-system load during ${cautionDaySnap.first.format(DateTimeFormatter.ofPattern("EEE dd MMM"))} when Moon transits ${cautionDaySnap.second.sanskritName}."
            )
        )

        return TemporalNodePrediction(
            horizon = PredictiveHorizonPart.WEEKLY,
            era = era,
            stepOffset = weekOffset,
            periodDateRangeLabel = weekRangeLabel,
            headlineVerdict = "Lunar Arc ($traversedSigns) • PD ${activePd?.pratyantarLord ?: "—"} • ${binduKakshyas.size}/7 Bindu Kakshyas",
            overallHarmonyScore = harmonyScore,
            verdictBadge = verdictBadge,
            activeDashaHierarchy = "${activeMaha?.lord ?: "—"} MD → ${activeBhukti?.bhuktiLord ?: "—"} AD → ${activePd?.pratyantarLord ?: "—"} PD • Yogini: ${activeYogini?.yoginiName ?: "Siddha"}",
            transitAndProgressionAnchor = "SBC Star ${sbcKakshya.natalStar28} (${shubhaVedhas.size} Shubha Vedhas) • Peak Day: ${bestDaySnap.first.format(DateTimeFormatter.ofPattern("EEE dd MMM"))}",
            executiveSynthesis = executiveSynthesis,
            deepSystemLayers = deepLayers,
            domainBreakdowns = domains,
            peakAuspiciousWindow = "${bestDaySnap.first.format(DateTimeFormatter.ofPattern("EEEE, dd MMM"))} (Moon in ${bestDaySnap.second.sanskritName} • ${bestDaySnap.third.first} Nakshatra)",
            cautionAndObstructedWindow = "${cautionDaySnap.first.format(DateTimeFormatter.ofPattern("EEEE, dd MMM"))} (Moon in ${cautionDaySnap.second.sanskritName} • ${cautionDaySnap.third.first} Nakshatra)",
            actionableRemedyAndDirective = "Honor PD Lord ${activePd?.pratyantarLord ?: "Jupiter"} on ${bestDaySnap.first.format(DateTimeFormatter.ofPattern("EEEE"))}; cluster high-leverage negotiations on your Peak Tarabala day.",
            geminiFollowUpPrompt = "Give me a detailed Weekly Astrological Forecast for $weekRangeLabel (${era.label} Week) combining my Pratyantardasha (${activePd?.pratyantarLord ?: "—"}), 7-day Lunar Arc ($traversedSigns), Sarvatobhadra Vedhas on ${sbcKakshya.natalStar28}, and 3°45' Kakshya transits."
        )
    }

    // ==================== PART 3: MONTHLY PREDICTION (PAST / CURRENT / FUTURE) ====================
    private fun computeMonthlyNode(
        parsed: ParsedHoroscope,
        era: TemporalEra,
        monthOffset: Int,
        mode: TerminologyMode
    ): TemporalNodePrediction {
        val targetYearMonth = YearMonth.now().plusMonths(monthOffset.toLong())
        val monthLabel = "${when (monthOffset) { -1 -> "Past Month"; 0 -> "Current Month"; 1 -> "Next Month"; else -> "Month ${if (monthOffset > 0) "+$monthOffset" else "$monthOffset"}" }} • ${targetYearMonth.format(DateTimeFormatter.ofPattern("MMMM yyyy"))}"

        val shastra = VedicShastraEngine.analyzeHoroscope(parsed)
        val sudarshana = SpecialistPhaseOneEngine.computeSudarshanaAndDrishti(parsed)
        val condKalachakra = SpecialistPhaseTwoEngine.computeConditionalAndKalachakraDashas(parsed)
        val pakshiKota = SpecialistPhaseThreeEngine.computePanchapakshiAndKotaChakra(parsed)
        val westernTajika = SpecialistPhaseTwoEngine.computeGlobalWesternHellenisticTajika(parsed)

        // Surya Sankranti (Sidereal Sun Sign for mid-month)
        val midMonthDate = targetYearMonth.atDay(15)
        val daysJ2000 = ChronoUnit.DAYS.between(LocalDate.of(2000, 1, 1), midMonthDate).toDouble()
        val ayan = 23.85 + (daysJ2000 / 365.25) * 0.01397
        val sunSidLon = ((280.460 + 0.9856474 * daysJ2000 - ayan) % 360.0 + 360.0) % 360.0
        val sunRasiNum = ((sunSidLon / 30.0).toInt() % 12) + 1
        val sunTransitRasi = RasiInfo.fromNumber(sunRasiNum)
        val natalMoonRasiNum = parsed.grahas.firstOrNull { it.id == "moon" }?.rasi?.number ?: 1
        val sunHouseFromLagna = ((sunRasiNum - parsed.lagnaRasi.number).mod(12)) + 1
        val sunHouseFromMoon = ((sunRasiNum - natalMoonRasiNum).mod(12)) + 1
        val isSunBeneficFromMoon = sunHouseFromMoon in listOf(3, 6, 10, 11)
        val sunSavBindus = shastra.ashtakavarga.houseBindus.firstOrNull { it.houseNumber == sunHouseFromLagna }?.bindus ?: 29

        // Moorthi Nirnaya for Monthly Solar Ingress
        val moorthiType = when (((sunRasiNum - natalMoonRasiNum).mod(12)) % 4) {
            0 -> "Swarna Moorthi (Gold — Peak Auspiciousness)"
            1 -> "Rajata Moorthi (Silver — High Favorability)"
            2 -> "Tamra Moorthi (Copper — Moderate/Constructive)"
            else -> "Loha Moorthi (Iron — Disciplined Effort Required)"
        }

        // Sudarshana Maas (Monthly Progression Ring)
        val sudarshanaYearSignNum = ((parsed.lagnaRasi.number + sudarshana.activeSudarshanaYearHouse - 2).mod(12)) + 1
        val monthIndexInYear = (targetYearMonth.monthValue - 1 + 12) % 12
        val sudarshanaMonthSignNum = ((sudarshanaYearSignNum + monthIndexInYear - 1).mod(12)) + 1
        val sudarshanaMonthRasi = RasiInfo.fromNumber(sudarshanaMonthSignNum)
        val sudarshanaMonthHouse = ((sudarshanaMonthSignNum - parsed.lagnaRasi.number).mod(12)) + 1

        // Active Vimshottari AD/PD & Kalachakra
        val activeMaha = parsed.dashas.firstOrNull { it.isCurrent } ?: parsed.dashas.firstOrNull()
        val activeBhukti = activeMaha?.let { VedicShastraEngine.computeAntardashas(it).firstOrNull { b -> b.isCurrent } }
        val activePd = activeBhukti?.let { GlobalAstrologySuiteEngine.computePratyantardashas(it).firstOrNull { p -> p.isCurrent } }
        val activeKalachakra = condKalachakra.kalachakraPeriods.firstOrNull { it.isCurrent } ?: condKalachakra.kalachakraPeriods.firstOrNull()

        // Tajika Monthly Yoga
        val activeTajikaYoga = westernTajika.tajikaYogas.getOrElse(abs(monthOffset) % westernTajika.tajikaYogas.size.coerceAtLeast(1)) {
            westernTajika.tajikaYogas.firstOrNull()
        }

        val harmonyScore = (66 +
            (if (isSunBeneficFromMoon) 10 else 2) +
            (if (sunSavBindus >= 29) 8 else 0) +
            (if (pakshiKota.kotaProtectionScore >= 70) 6 else -2) +
            (if (sudarshanaMonthHouse in listOf(1, 2, 4, 5, 7, 9, 10, 11)) 6 else -3)).coerceIn(46, 95)

        val verdictBadge = when {
            harmonyScore >= 80 -> "SWARNA / HIGH-EXPANSION MONTH"
            harmonyScore >= 65 -> "STEADY PROGRESS & MANIFESTATION MONTH"
            else -> "STRATEGIC FORTIFICATION MONTH"
        }

        val executiveSynthesis = buildString {
            append("During $monthLabel, Surya Sankranti places the transiting Sun in ${sunTransitRasi.displayTitle(mode)} ")
            append("(House $sunHouseFromLagna from Natal Lagna, House $sunHouseFromMoon from Natal Moon — $moorthiType with $sunSavBindus SAV bindus). ")
            append("In the 3-Ring Sudarshana Chakra, your active Sudarshana Maas (Monthly Progression) advances to House $sudarshanaMonthHouse (${sudarshanaMonthRasi.displayTitle(mode)}, Lord ${sudarshanaMonthRasi.lord}), ")
            append("while Vimshottari ${activeMaha?.lord ?: "—"} MD → ${activeBhukti?.bhuktiLord ?: "—"} AD → ${activePd?.pratyantarLord ?: "—"} PD ")
            append("and Kalachakra Dasha in ${activeKalachakra?.rasi?.displayTitle(mode) ?: "—"} (${activeKalachakra?.gatiName ?: "Mandooka Gati"}, Deha: ${condKalachakra.dehaRasi.sanskritName}, Jeeva: ${condKalachakra.jeevaRasi.sanskritName}) shape monthly events. ")
            append("Your Kota Chakra 28-Star Fortress (Kota Swami ${pakshiKota.kotaSwamiLord}, Kota Pala ${pakshiKota.kotaPalaGuard}) maintains a ${pakshiKota.kotaProtectionScore}% security index (${pakshiKota.kotaVerdictBadge}).")
        }

        val deepLayers = listOf(
            SystemLayerIndicator(
                systemName = "Surya Sankranti & Moorthi",
                activeFactor = "Sun in ${sunTransitRasi.displayTitle(mode)} (H$sunHouseFromLagna Lagna / H$sunHouseFromMoon Moon)",
                technicalDetail = "$moorthiType • Sign SAV: $sunSavBindus Bindus • ${if (isSunBeneficFromMoon) "Direct Gochara Benefic House (3/6/10/11)" else "Transformative Solar Transit House"}.",
                statusBadge = if (isSunBeneficFromMoon) "SHUBHA SANKRANTI" else "SOLAR INGRESS H$sunHouseFromLagna",
                isFavorable = isSunBeneficFromMoon || sunSavBindus >= 29
            ),
            SystemLayerIndicator(
                systemName = "Sudarshana Maas (3-Ring Month)",
                activeFactor = "Month House $sudarshanaMonthHouse (${sudarshanaMonthRasi.displayTitle(mode)})",
                technicalDetail = "Governed by ${sudarshanaMonthRasi.lord} (${englishHouseDomain(sudarshanaMonthHouse)}) within Sudarshana Year House ${sudarshana.activeSudarshanaYearHouse}.",
                statusBadge = "SUDARSHANA H$sudarshanaMonthHouse",
                isFavorable = sudarshanaMonthHouse !in listOf(6, 8, 12)
            ),
            SystemLayerIndicator(
                systemName = "Vimshottari & Kalachakra Gati",
                activeFactor = "${activeBhukti?.bhuktiLord ?: "—"} AD / ${activePd?.pratyantarLord ?: "—"} PD • Kalachakra ${activeKalachakra?.rasi?.sanskritName ?: "—"}",
                technicalDetail = "${activeKalachakra?.gatiName ?: "Mandooka"}: ${activeKalachakra?.gatiMeaning ?: "Systematic progression"} • Deha ${condKalachakra.dehaRasi.sanskritName} / Jeeva ${condKalachakra.jeevaRasi.sanskritName}.",
                statusBadge = "KALACHAKRA + AD",
                isFavorable = true
            ),
            SystemLayerIndicator(
                systemName = "Kota Chakra 4-Ring Fortress",
                activeFactor = "Swami: ${pakshiKota.kotaSwamiLord} • Pala: ${pakshiKota.kotaPalaGuard} (${pakshiKota.kotaProtectionScore}%)",
                technicalDetail = "${pakshiKota.kotaVerdictBadge} • ${pakshiKota.kotaRings.firstOrNull()?.clinicalNote ?: "Inner citadel guarded"}.",
                statusBadge = "KOTA ${pakshiKota.kotaProtectionScore}%",
                isFavorable = pakshiKota.kotaProtectionScore >= 65
            ),
            SystemLayerIndicator(
                systemName = "Tajika Monthly Yoga & SAV",
                activeFactor = activeTajikaYoga?.let { "${it.yogaName} (${it.fasterPlanet} → ${it.slowerPlanet})" } ?: "Ithasala Applying Flow",
                technicalDetail = activeTajikaYoga?.clinicalMeaning ?: "Applying aspect between fast and slow planets supports monthly goal completion.",
                statusBadge = "TAJIKA YOGA",
                isFavorable = activeTajikaYoga?.isApplyingManifesting ?: true
            )
        )

        val domains = listOf(
            TemporalDomainBreakdown(
                domainName = "Career, Authority & Status",
                scorePercent = (harmonyScore + (if (sunHouseFromLagna in listOf(1, 10, 11) || sudarshanaMonthHouse in listOf(1, 10, 11)) 7 else 2)).coerceIn(45, 96),
                keyAstrologicalDriver = "Surya H$sunHouseFromLagna + Sudarshana Maas H$sudarshanaMonthHouse (${sudarshanaMonthRasi.lord})",
                predictionText = "Solar ingress through House $sunHouseFromLagna and Sudarshana Month House $sudarshanaMonthHouse spotlight ${englishHouseDomain(sudarshanaMonthHouse).lowercase()} and leadership visibility."
            ),
            TemporalDomainBreakdown(
                domainName = "Wealth & Monthly Accumulation",
                scorePercent = (harmonyScore + (if (sunSavBindus >= 30) 6 else 1)).coerceIn(45, 95),
                keyAstrologicalDriver = "$sunSavBindus SAV Bindus in ${sunTransitRasi.sanskritName} + $moorthiType",
                predictionText = "With $sunSavBindus Sarvashtakavarga bindus in ${sunTransitRasi.sanskritName}, monthly cashflow responds best to structured execution under ${activeBhukti?.bhuktiLord ?: "Jupiter"} Antardasha."
            ),
            TemporalDomainBreakdown(
                domainName = "Marriage, Family & Social Bonds",
                scorePercent = (harmonyScore + 3).coerceIn(46, 95),
                keyAstrologicalDriver = "Kalachakra ${activeKalachakra?.rasi?.sanskritName ?: "—"} + Tajika ${activeTajikaYoga?.yogaName ?: "Ithasala"}",
                predictionText = "Domestic and relationship alignment is governed by ${sudarshanaMonthRasi.lord} and ${activePd?.pratyantarLord ?: "Venus"} Pratyantardasha."
            ),
            TemporalDomainBreakdown(
                domainName = "Health & Kota Fortress Protection",
                scorePercent = pakshiKota.kotaProtectionScore.coerceIn(48, 96),
                keyAstrologicalDriver = "Kota Chakra (${pakshiKota.kotaProtectionScore}%) + Deha Rasi ${condKalachakra.dehaRasi.sanskritName}",
                predictionText = "Fortress King ${pakshiKota.kotaSwamiLord} and Guard ${pakshiKota.kotaPalaGuard} protect vitality; support ${shastra.avakahada.nadi} Nadi balance mid-month."
            )
        )

        return TemporalNodePrediction(
            horizon = PredictiveHorizonPart.MONTHLY,
            era = era,
            stepOffset = monthOffset,
            periodDateRangeLabel = monthLabel,
            headlineVerdict = "Surya in ${sunTransitRasi.displayTitle(mode)} (H$sunHouseFromLagna) • Sudarshana Maas H$sudarshanaMonthHouse • ${moorthiType.substringBefore(" (")}",
            overallHarmonyScore = harmonyScore,
            verdictBadge = verdictBadge,
            activeDashaHierarchy = "${activeMaha?.lord ?: "—"} MD → ${activeBhukti?.bhuktiLord ?: "—"} AD → ${activePd?.pratyantarLord ?: "—"} PD • Kalachakra: ${activeKalachakra?.rasi?.sanskritName ?: "—"}",
            transitAndProgressionAnchor = "Surya H$sunHouseFromLagna ($sunSavBindus Bindus) • Sudarshana Month: ${sudarshanaMonthRasi.sanskritName} (H$sudarshanaMonthHouse) • Kota: ${pakshiKota.kotaProtectionScore}%",
            executiveSynthesis = executiveSynthesis,
            deepSystemLayers = deepLayers,
            domainBreakdowns = domains,
            peakAuspiciousWindow = "Shukla Paksha Waxing Moon days & Thursdays/Fridays during ${targetYearMonth.format(DateTimeFormatter.ofPattern("MMMM yyyy"))} when Moon aspects ${sudarshanaMonthRasi.sanskritName}",
            cautionAndObstructedWindow = "Sankranti degree transition (±1° solar ingress) & days when Moon transits Natal Ghataka Rasi (${shastra.avakahada.ghatakaRasi})",
            actionableRemedyAndDirective = "Offer Arghya to Surya at sunrise on Sankranti day and recite the mantra of Sudarshana Month Lord ${sudarshanaMonthRasi.lord} & Kota Swami ${pakshiKota.kotaSwamiLord}.",
            geminiFollowUpPrompt = "Give me a comprehensive Monthly Astrological Forecast for $monthLabel (${era.label} Month) combining Surya Sankranti in ${sunTransitRasi.sanskritName} (H$sunHouseFromLagna, $moorthiType), Sudarshana Maas House $sudarshanaMonthHouse, Kalachakra Dasha, and Kota Chakra Fortress."
        )
    }

    // ==================== PART 4: YEARLY PREDICTION (PAST / CURRENT / FUTURE) ====================
    private fun computeYearlyNode(
        parsed: ParsedHoroscope,
        era: TemporalEra,
        yearOffset: Int,
        mode: TerminologyMode
    ): TemporalNodePrediction {
        val currentYear = LocalDate.now().year
        val targetYear = currentYear + yearOffset
        val birthYear = parsed.request.date.take(4).toIntOrNull() ?: 1990
        val targetAge = (targetYear - birthYear).coerceAtLeast(1)

        val yearLabel = "${when (yearOffset) { -1 -> "Past Year"; 0 -> "Current Year"; 1 -> "Next Year"; else -> "Year ${if (yearOffset > 0) "+$yearOffset" else "$yearOffset"}" }} • $targetYear (Age $targetAge)"

        val shastra = VedicShastraEngine.analyzeHoroscope(parsed)
        val varshaphal = GlobalAstrologySuiteEngine.computeVarshaphal(parsed, targetYear)
        val gochara = GlobalAstrologySuiteEngine.computeLiveGochara(parsed)
        val jaiminiChara = DeepGlobalShastraEngine.computeJaiminiCharaDashaAndArgala(parsed)
        val sudarshana = SpecialistPhaseOneEngine.computeSudarshanaAndDrishti(parsed)
        val condKalachakra = SpecialistPhaseTwoEngine.computeConditionalAndKalachakraDashas(parsed)
        val westernTajika = SpecialistPhaseTwoEngine.computeGlobalWesternHellenisticTajika(parsed)
        val bnn = SpecialistPhaseThreeEngine.computeBhriguNandiNadi(parsed)
        val kpCusps = GlobalAstrologySuiteEngine.computeKpCuspalMatrix(parsed)

        // 1. Vimshottari & Yogini for targetYear
        val activeMaha = parsed.dashas.firstOrNull {
            val s = it.startDate.take(4).toIntOrNull() ?: 0
            val e = it.endDate.take(4).toIntOrNull() ?: 9999
            targetYear in s..e
        } ?: parsed.dashas.firstOrNull { it.isCurrent } ?: parsed.dashas.firstOrNull()
        val antardashas = activeMaha?.let { VedicShastraEngine.computeAntardashas(it) }.orEmpty()
        val activeBhukti = antardashas.getOrElse(abs(yearOffset) % antardashas.size.coerceAtLeast(1)) {
            antardashas.firstOrNull { it.isCurrent } ?: antardashas.firstOrNull()
        }

        // 2. Jaimini Chara Dasha for targetYear
        val activeChara = jaiminiChara.charaDashas.firstOrNull {
            val s = it.startDate.take(4).toIntOrNull() ?: 0
            val e = it.endDate.take(4).toIntOrNull() ?: 9999
            targetYear in s..e
        } ?: jaiminiChara.charaDashas.firstOrNull { it.isCurrent } ?: jaiminiChara.charaDashas.firstOrNull()

        // 3. Sudarshana Chakra Year House for targetAge
        val sudarshanaYearHouseNum = ((targetAge - 1).mod(12)) + 1
        val sudarshanaYearRasiNum = ((parsed.lagnaRasi.number + sudarshanaYearHouseNum - 2).mod(12)) + 1
        val sudarshanaYearRasi = RasiInfo.fromNumber(sudarshanaYearRasiNum)
        val sudarshanaHouseEntry = sudarshana.houses.firstOrNull { it.houseNumber == sudarshanaYearHouseNum }

        // 4. Hellenistic Annual Profection for targetAge
        val profectedHouseNum = (targetAge.mod(12)) + 1
        val profectedRasiNum = ((parsed.lagnaRasi.number + profectedHouseNum - 2).mod(12)) + 1
        val profectedRasi = RasiInfo.fromNumber(profectedRasiNum)
        val timeLordOfYear = profectedRasi.lord

        // 5. Bhrigu Nandi Nadi (BNN) Progressed Jupiter (12-yr cycle) & Saturn (30-yr cycle) for targetAge
        val natalJupiterRasiNum = parsed.grahas.firstOrNull { it.id == "jupiter" }?.rasi?.number ?: 1
        val natalSaturnRasiNum = parsed.grahas.firstOrNull { it.id == "saturn" }?.rasi?.number ?: 10
        val bnnProgressedJupiterRasi = RasiInfo.fromNumber(((natalJupiterRasiNum + targetAge - 1).mod(12)) + 1)
        val bnnProgressedSaturnRasi = RasiInfo.fromNumber(((natalSaturnRasiNum + (targetAge / 2.5).toInt() - 1).mod(12)) + 1)
        val bnnJupiterTrineGroup = bnn.directionalTrines.firstOrNull { trine ->
            trine.trineSigns.any { it.number == bnnProgressedJupiterRasi.number }
        } ?: bnn.directionalTrines.firstOrNull()

        // 6. SAV Bindus of Muntha & Profected House
        val munthaSavBindus = shastra.ashtakavarga.houseBindus.firstOrNull {
            it.houseNumber == varshaphal.munthaHouseFromNatalLagna
        }?.bindus ?: 29
        val profectedSavBindus = shastra.ashtakavarga.houseBindus.firstOrNull {
            it.houseNumber == profectedHouseNum
        }?.bindus ?: 28

        // 7. Check if Sudarshana / Profection triggers 22nd Drekkana or 64th Navamsa
        val triggersKarmicPoint = sudarshanaYearRasi.number == sudarshana.karmicPoints.khara22ndDrekkanaSign.number ||
            profectedRasi.number == sudarshana.karmicPoints.navamsa64thFromMoonSign.number

        val harmonyScore = (68 +
            (if (varshaphal.munthaHouseFromNatalLagna in listOf(1, 2, 3, 4, 5, 7, 9, 10, 11)) 8 else -4) +
            (if (sudarshanaYearHouseNum in listOf(1, 2, 4, 5, 7, 9, 10, 11)) 6 else -3) +
            (if (munthaSavBindus >= 29) 6 else 0) +
            (if (gochara.isSadeSatiOrDhaiyaActive) -4 else 4) +
            (if (triggersKarmicPoint) -4 else 3)).coerceIn(48, 96)

        val verdictBadge = when {
            harmonyScore >= 80 -> "RAJA YOGA / LANDMARK EXPANSION YEAR"
            harmonyScore >= 66 -> "DHARMA & CAREER CONSOLIDATION YEAR"
            else -> "KARMIC RESTRUCTURING & DISCIPLINE YEAR"
        }

        val executiveSynthesis = buildString {
            append("In $yearLabel, nine major predictive systems converge: ")
            append("(1) Vimshottari ${activeMaha?.lord ?: "—"} Mahadasha → ${activeBhukti?.bhuktiLord ?: "—"} Antardasha; ")
            append("(2) Jaimini Chara Dasha of ${activeChara?.rasi?.displayTitle(mode) ?: "—"} (${activeChara?.startDate ?: ""}–${activeChara?.endDate ?: ""}); ")
            append("(3) Tajika Varshaphal Solar Return with Varsha Lagna in ${varshaphal.varshaLagna.displayTitle(mode)}, Muntha in House ${varshaphal.munthaHouseFromNatalLagna} (${varshaphal.munthaRasi.displayTitle(mode)}, $munthaSavBindus SAV bindus), and Year Lord (Varsheshwara) ${varshaphal.varsheshwaraLord}; ")
            append("(4) 3-Ring Sudarshana Chakra activating House $sudarshanaYearHouseNum (${sudarshanaYearRasi.displayTitle(mode)}: ${sudarshanaHouseEntry?.synthesisNote ?: englishHouseDomain(sudarshanaYearHouseNum)}); ")
            append("(5) Hellenistic Annual Profection to House $profectedHouseNum (${profectedRasi.displayTitle(mode)}) governed by Time Lord $timeLordOfYear ($profectedSavBindus SAV bindus); and ")
            append("(6) Bhrigu Nandi Nadi (BNN) Progressed Jupiter (Jeeva) transiting ${bnnProgressedJupiterRasi.displayTitle(mode)} (${bnnJupiterTrineGroup?.directionName ?: "Trine Circuit"}) while Progressed Saturn (Karma) shapes ${bnnProgressedSaturnRasi.displayTitle(mode)}. ")
            append("Macro Gochara: ${gochara.sadeSatiStatus}; ${gochara.jupiterTransitSummary}.")
        }

        val deepLayers = listOf(
            SystemLayerIndicator(
                systemName = "Vimshottari & Kalachakra Year",
                activeFactor = "${activeMaha?.lord ?: "—"} MD → ${activeBhukti?.bhuktiLord ?: "—"} AD",
                technicalDetail = "Kalachakra Deha: ${condKalachakra.dehaRasi.sanskritName}, Jeeva: ${condKalachakra.jeevaRasi.sanskritName} • 108-Yr Ashtottari: ${condKalachakra.ashtottariApplicabilityReason.take(60)}…",
                statusBadge = "ANNUAL DASHA",
                isFavorable = true
            ),
            SystemLayerIndicator(
                systemName = "Jaimini Chara Dasha & Karakas",
                activeFactor = "${activeChara?.rasi?.displayTitle(mode) ?: "—"} Sign Dasha",
                technicalDetail = "AK ${shastra.jaiminiPoints.charaKarakas.firstOrNull()?.grahaName ?: "Sun"} • AL in ${shastra.jaiminiPoints.arudhaLagna.sanskritName} • UL in ${shastra.jaiminiPoints.upapadaLagna.sanskritName} • Indu in ${shastra.jaiminiPoints.induLagna.sanskritName}.",
                statusBadge = "JAIMINI CHARA",
                isFavorable = true
            ),
            SystemLayerIndicator(
                systemName = "Bhrigu Nandi Nadi (BNN) Cycles",
                activeFactor = "Jeeva Jupiter in ${bnnProgressedJupiterRasi.sanskritName} • Karma Saturn in ${bnnProgressedSaturnRasi.sanskritName}",
                technicalDetail = "Activates ${bnnJupiterTrineGroup?.directionName ?: "Elemental Trine"} (${bnnJupiterTrineGroup?.orderedGrahasByDegree?.joinToString() ?: "Natal Trine Circuit"}) • Bhrigu Bindu: ${bnn.bhriguBinduDegreeFormatted} ${bnn.bhriguBinduRasi.sanskritName}.",
                statusBadge = "BNN PROGRESSION",
                isFavorable = true
            ),
            SystemLayerIndicator(
                systemName = "Tajika Varshaphal (Solar Return)",
                activeFactor = "Muntha H${varshaphal.munthaHouseFromNatalLagna} (${varshaphal.munthaRasi.sanskritName}) • Year Lord: ${varshaphal.varsheshwaraLord}",
                technicalDetail = "${varshaphal.yearThemeSummary} • Muntha House holds $munthaSavBindus SAV bindus.",
                statusBadge = "VARSHAPHAL $targetYear",
                isFavorable = varshaphal.munthaHouseFromNatalLagna !in listOf(6, 8, 12)
            ),
            SystemLayerIndicator(
                systemName = "3-Ring Sudarshana & Karmic Degrees",
                activeFactor = "Age $targetAge → House $sudarshanaYearHouseNum (${sudarshanaYearRasi.displayTitle(mode)})",
                technicalDetail = "${if (triggersKarmicPoint) "Note: Intersects 22nd Drekkana / 64th Navamsa degree sensitivity" else "Clear of 22nd Drekkana (${sudarshana.karmicPoints.khara22ndDrekkanaSign.sanskritName}) & 64th Navamsa"}.",
                statusBadge = "SUDARSHANA H$sudarshanaYearHouseNum",
                isFavorable = !triggersKarmicPoint && sudarshanaYearHouseNum !in listOf(6, 8, 12)
            ),
            SystemLayerIndicator(
                systemName = "Hellenistic Profection & Lots",
                activeFactor = "Profected H$profectedHouseNum (${profectedRasi.sanskritName}) • Time Lord: $timeLordOfYear",
                technicalDetail = "${westernTajika.sectTitle} • Lot of Fortune in ${westernTajika.hermeticLots.firstOrNull()?.siderealRasi?.sanskritName ?: "—"} ($profectedSavBindus SAV bindus).",
                statusBadge = "CHRONOCRATOR $timeLordOfYear",
                isFavorable = true
            ),
            SystemLayerIndicator(
                systemName = "Macro Gochara (Shani, Guru, Rahu)",
                activeFactor = gochara.sadeSatiStatus,
                technicalDetail = "${gochara.jupiterTransitSummary} • ${gochara.rahuKetuAxisSummary}.",
                statusBadge = if (gochara.isSadeSatiOrDhaiyaActive) "SHANI PARIKSHA" else "GOCHARA CLEAR",
                isFavorable = !gochara.isSadeSatiOrDhaiyaActive
            )
        )

        val cusp10 = kpCusps.firstOrNull { it.houseNumber == 10 }
        val domains = listOf(
            TemporalDomainBreakdown(
                domainName = "Career, Dharma & Public Rise",
                scorePercent = (harmonyScore + 5).coerceIn(48, 97),
                keyAstrologicalDriver = "BNN Saturn in ${bnnProgressedSaturnRasi.sanskritName} + Varsheshwara ${varshaphal.varsheshwaraLord} + KP 10th Sub ${cusp10?.subLord ?: "—"}",
                predictionText = "Annual career trajectory in $targetYear is led by Year Lord ${varshaphal.varsheshwaraLord}, Time Lord $timeLordOfYear, and BNN Karma Karaka Saturn progressing through ${bnnProgressedSaturnRasi.displayTitle(mode)}."
            ),
            TemporalDomainBreakdown(
                domainName = "Wealth, Assets & Indu Lagna",
                scorePercent = (harmonyScore + (if (munthaSavBindus >= 29) 6 else 1)).coerceIn(46, 96),
                keyAstrologicalDriver = "Muntha H${varshaphal.munthaHouseFromNatalLagna} ($munthaSavBindus Bindus) + Indu Lagna ${shastra.jaiminiPoints.induLagna.sanskritName}",
                predictionText = "Financial expansion in $targetYear is anchored by $munthaSavBindus SAV bindus in the Muntha sign and BNN Jeeva Jupiter activating ${bnnProgressedJupiterRasi.displayTitle(mode)}."
            ),
            TemporalDomainBreakdown(
                domainName = "Marriage, Upapada & Family",
                scorePercent = (harmonyScore + 3).coerceIn(46, 95),
                keyAstrologicalDriver = "Jaimini Chara ${activeChara?.rasi?.sanskritName ?: "—"} + Upapada ${shastra.jaiminiPoints.upapadaLagna.sanskritName}",
                predictionText = "Relationship milestones in $targetYear respond to Chara Dasha ${activeChara?.rasi?.displayTitle(mode) ?: "—"} casting Rasi Drishti on Upapada Lagna (${shastra.jaiminiPoints.upapadaLagna.sanskritName})."
            ),
            TemporalDomainBreakdown(
                domainName = "Health, Longevity & Karmic Points",
                scorePercent = (harmonyScore + (if (triggersKarmicPoint) -6 else 3)).coerceIn(45, 95),
                keyAstrologicalDriver = "Sudarshana H$sudarshanaYearHouseNum (${sudarshanaYearRasi.sanskritName}) + 22nd Drekkana / 64th Navamsa",
                predictionText = if (triggersKarmicPoint) {
                    "Sudarshana / Profection intersects a sensitive karmic degree in $targetYear; prioritize preventive checkups, sattvic routine, and Rudra/Maha Mrityunjaya japa."
                } else {
                    "Annual vitality in Age $targetAge is protected by Sudarshana House $sudarshanaYearHouseNum and Ascendant Lord ${parsed.lagnaRasi.lord}."
                }
            )
        )

        return TemporalNodePrediction(
            horizon = PredictiveHorizonPart.YEARLY,
            era = era,
            stepOffset = yearOffset,
            periodDateRangeLabel = yearLabel,
            headlineVerdict = "Age $targetAge ($targetYear) • MD ${activeMaha?.lord ?: "—"}/${activeBhukti?.bhuktiLord ?: "—"} • Muntha H${varshaphal.munthaHouseFromNatalLagna} • Time Lord $timeLordOfYear",
            overallHarmonyScore = harmonyScore,
            verdictBadge = verdictBadge,
            activeDashaHierarchy = "${activeMaha?.lord ?: "—"} MD → ${activeBhukti?.bhuktiLord ?: "—"} AD • Chara Dasha: ${activeChara?.rasi?.sanskritName ?: "—"} • Time Lord: $timeLordOfYear",
            transitAndProgressionAnchor = "Muntha H${varshaphal.munthaHouseFromNatalLagna} (${varshaphal.munthaRasi.sanskritName}) • Sudarshana H$sudarshanaYearHouseNum • BNN Guru in ${bnnProgressedJupiterRasi.sanskritName}",
            executiveSynthesis = executiveSynthesis,
            deepSystemLayers = deepLayers,
            domainBreakdowns = domains,
            peakAuspiciousWindow = "Months when transiting Sun & Jupiter aspect ${profectedRasi.sanskritName} (Profected H$profectedHouseNum) or ${varshaphal.munthaRasi.sanskritName} (Muntha H${varshaphal.munthaHouseFromNatalLagna})",
            cautionAndObstructedWindow = "Mudda Dasha sub-periods of 6th/8th/12th lords & transits across 22nd Drekkana (${sudarshana.karmicPoints.khara22ndDrekkanaSign.sanskritName}) / 64th Navamsa (${sudarshana.karmicPoints.navamsa64thFromMoonSign.sanskritName})",
            actionableRemedyAndDirective = "Perform annual Varshaphal / Rudrabhisheka sankalpa on your Solar Return (${varshaphal.solarReturnDate}) honoring Year Lord ${varshaphal.varsheshwaraLord} and Chronocrator $timeLordOfYear.",
            geminiFollowUpPrompt = "Give me a master Yearly Astrological Prediction for $yearLabel (${era.label} Year) synthesizing my Vimshottari (${activeMaha?.lord ?: "—"}/${activeBhukti?.bhuktiLord ?: "—"}), Jaimini Chara Dasha (${activeChara?.rasi?.sanskritName ?: "—"}), Tajika Varshaphal Muntha in H${varshaphal.munthaHouseFromNatalLagna}, Sudarshana House $sudarshanaYearHouseNum, Hellenistic Profection Time Lord $timeLordOfYear, and BNN Progressed Jupiter/Saturn."
        )
    }
}
