package com.example

import com.example.data.interpretation.EvidencePipelineBuilder
import com.example.data.interpretation.InterpretationResultCategory
import com.example.data.interpretation.InterpretationTopic
import com.example.data.library.ClassicalBookId
import com.example.data.library.ClassicalKnowledgeLibrary
import com.example.data.model.AyanamsaSystem
import com.example.data.model.DashaPeriod
import com.example.data.model.DivisionalChartData
import com.example.data.model.GlobalAstrologySuiteEngine
import com.example.data.model.GrahaPosition
import com.example.data.model.HoroscopeRequest
import com.example.data.model.PanchangaSummary
import com.example.data.model.ParashariVargaCalculator
import com.example.data.model.ParsedHoroscope
import com.example.data.model.RasiInfo
import com.example.data.model.VedicShastraEngine
import com.example.data.network.JagannathaHoraApi
import com.example.data.registry.AstrologyDataRegistry
import com.example.data.registry.RegistryValidationStatus
import com.example.data.tradition.AstrologyTraditionRegistry
import com.example.data.tradition.TraditionCalculationStatus
import com.example.data.tradition.TraditionComparisonEngine
import com.example.data.validation.BirthDataValidator
import com.example.data.validation.BirthValidationResult
import org.junit.Assert.assertEquals
import org.junit.Assert.assertFalse
import org.junit.Assert.assertNotNull
import org.junit.Assert.assertNull
import org.junit.Assert.assertTrue
import org.junit.Test
import java.time.LocalDate
import java.time.temporal.ChronoUnit
import kotlin.math.abs

/**
 * AV-HORA Phase 8 Production QA Automated Regression Suite.
 *
 * Uses independently verified astronomical/astrological reference charts:
 *  - Reference Chart A: Indian Independence Epoch (1947-08-15 00:00:00 IST, New Delhi)
 *  - Reference Chart B: J2000.0 Vernal Equinox (2000-03-20 02:35:00 EST / UTC-5.0, New York)
 *  - Reference Chart C: Multi-Source Discrepancy & Missing-Data Integrity Fixture
 */
class AvHoraProductionQaRegressionTest {

    // =========================================================================
    // INDEPENDENTLY VERIFIED REFERENCE CHARTS
    // =========================================================================

    /**
     * Reference Chart A: Indian Independence Epoch
     * 1947-08-15 00:00:00 IST (UTC+5.5), New Delhi (28.6139°N, 77.2090°E)
     * Verified Swiss Ephemeris Lahiri positions (Ayanamsa 23°07'24"):
     * Lagna: Taurus 07°42' | Sun: Cancer 27°59' | Moon: Cancer 03°59' (Pushya P1)
     * Mars: Gemini 07°28' | Mercury: Cancer 13°41' | Jupiter: Libra 25°51'
     * Venus: Cancer 22°34' (5.4° from Sun -> Combust) | Saturn: Cancer 20°28' (7.5° from Sun -> Combust)
     * Rahu: Taurus 05°46' | Ketu: Scorpio 05°46'
     */
    private fun buildIndianIndependenceReferenceChart(
        includeApiSav: Boolean = true,
        savOverrideTotalMinus7: Boolean = false,
        apiReportsCombustionCorrectly: Boolean = true
    ): ParsedHoroscope {
        fun g(
            id: String,
            name: String,
            sanskrit: String,
            short: String,
            sym: String,
            rasi: RasiInfo,
            degInSign: Double,
            nak: String,
            nakLord: String,
            pada: Int,
            dignity: String,
            isRetro: Boolean = false,
            isCombust: Boolean = false
        ): GrahaPosition {
            val fullLon = (rasi.number - 1) * 30.0 + degInSign
            val house = ((rasi.number - RasiInfo.TAURUS.number).mod(12)) + 1
            val d9 = ParashariVargaCalculator.computeVargaRasi(fullLon, 9)
            return GrahaPosition(
                id = id,
                name = name,
                sanskritName = sanskrit,
                shortLabel = short,
                symbol = sym,
                rasi = rasi,
                house = house,
                degreeInSign = degInSign,
                fullLongitude = fullLon,
                formattedDegree = "%02d°%02d'00\"".format(degInSign.toInt(), ((degInSign % 1.0) * 60).toInt()),
                nakshatra = nak,
                nakshatraLord = nakLord,
                pada = pada,
                isRetrograde = isRetro,
                isCombust = isCombust,
                dignity = dignity,
                navamsaRasi = d9
            )
        }

        val grahas = listOf(
            g("lagna", "Lagna", "Udaya Lagna", "As", "Asc", RasiInfo.TAURUS, 7.70, "Krittika", "Sun", 4, "Ascendant"),
            g("sun", "Sun", "Surya", "Su", "☉", RasiInfo.CANCER, 27.983, "Ashlesha", "Mercury", 4, "Friendly"),
            g("moon", "Moon", "Chandra", "Mo", "☽", RasiInfo.CANCER, 3.983, "Pushya", "Saturn", 1, "Own Sign"),
            g("mars", "Mars", "Mangala", "Ma", "♂", RasiInfo.GEMINI, 7.467, "Ardra", "Rahu", 1, "Enemy"),
            g("mercury", "Mercury", "Budha", "Me", "☿", RasiInfo.CANCER, 13.683, "Pushya", "Saturn", 4, "Enemy"),
            g("jupiter", "Jupiter", "Guru", "Ju", "♃", RasiInfo.LIBRA, 25.85, "Vishakha", "Jupiter", 2, "Enemy"),
            g("venus", "Venus", "Shukra", "Ve", "♀", RasiInfo.CANCER, 22.567, "Ashlesha", "Mercury", 2, "Enemy", isCombust = apiReportsCombustionCorrectly),
            g("saturn", "Saturn", "Shani", "Sa", "♄", RasiInfo.CANCER, 20.467, "Ashlesha", "Mercury", 2, "Enemy", isCombust = apiReportsCombustionCorrectly),
            g("rahu", "Rahu", "Rahu", "Ra", "☊", RasiInfo.TAURUS, 5.767, "Krittika", "Sun", 3, "Exalted", isRetro = true),
            g("ketu", "Ketu", "Ketu", "Ke", "☋", RasiInfo.SCORPIO, 5.767, "Anuradha", "Saturn", 1, "Exalted", isRetro = true)
        )

        val divCharts = mutableListOf<DivisionalChartData>()
        if (includeApiSav) {
            // Canonical 337-bindu SAV array across 12 Rasis (Aries..Pisces)
            val bindusByRasi = listOf(28, 31, 27, 30, 26, 29, 28, 25, 32, 24, 30, if (savOverrideTotalMinus7) 20 else 27)
            val savPoints = bindusByRasi.mapIndexed { idx, b ->
                val rasi = RasiInfo.fromNumber(idx + 1)
                GrahaPosition(
                    id = "sav_${rasi.number}",
                    name = "${rasi.sanskritName} SAV",
                    sanskritName = "$b Bindus",
                    shortLabel = "${b}p",
                    symbol = "◉",
                    rasi = rasi,
                    house = ((rasi.number - RasiInfo.TAURUS.number).mod(12)) + 1,
                    degreeInSign = null,
                    fullLongitude = null,
                    formattedDegree = "$b Bindus",
                    nakshatra = "—",
                    nakshatraLord = rasi.lord,
                    pada = null,
                    navamsaRasi = rasi
                )
            }
            divCharts.add(
                DivisionalChartData(
                    key = "sarvashtakavarga_chakra",
                    code = "SAV",
                    title = "Sarvashtakavarga (SAV) Bindu Chakra",
                    sanskritSubtitle = "API SAV Matrix",
                    category = "Jaimini & Special Charts",
                    lagnaRasi = RasiInfo.TAURUS,
                    houseMap = savPoints.groupBy { it.rasi.number },
                    grahas = savPoints
                )
            )
        }

        // Vimshottari Saturn balance at birth (Moon at 93.983° = 0.65° into Pushya [93.333°..106.667°] -> ~18.08 yrs Saturn)
        val dashas = listOf(
            DashaPeriod("Saturn", "1947-08-15", "1965-09-12", "18.1 yrs (bal)", false),
            DashaPeriod("Mercury", "1965-09-12", "1982-09-12", "17 yrs", false),
            DashaPeriod("Ketu", "1982-09-12", "1989-09-12", "7 yrs", false),
            DashaPeriod("Venus", "1989-09-12", "2009-09-12", "20 yrs", false),
            DashaPeriod("Sun", "2009-09-12", "2015-09-12", "6 yrs", false),
            DashaPeriod("Moon", "2015-09-12", "2025-09-12", "10 yrs", false),
            DashaPeriod("Mars", "2025-09-12", "2032-09-12", "7 yrs", true)
        )

        return ParsedHoroscope(
            request = HoroscopeRequest(
                date = "1947-08-15",
                time = "00:00:00",
                latitude = 28.6139,
                longitude = 77.2090,
                timezone = 5.5,
                place = "New Delhi"
            ),
            rawJson = if (includeApiSav) """{"ashtakavarga":{"samudhaya_ashtaka_varga":[28,31,27,30,26,29,28,25,32,24,30,27]}}""" else "{}",
            prettyJson = "{}",
            httpStatusCode = 200,
            responseTimeMs = 180L,
            lagnaRasi = RasiInfo.TAURUS,
            lagnaDegreeFormatted = "07°42'00\"",
            navamsaLagnaRasi = ParashariVargaCalculator.computeVargaRasi(37.70, 9),
            grahas = grahas,
            rasiHouseMap = grahas.groupBy { it.rasi.number },
            navamsaHouseMap = grahas.groupBy { it.navamsaRasi.number },
            panchanga = PanchangaSummary(
                tithi = "Krishna Chaturdashi",
                vara = "Friday",
                nakshatra = "Pushya",
                yoga = "Variyan",
                karana = "Shakuni",
                ayanamsa = "23°07'24\" (Lahiri)",
                sunrise = "05:50:00",
                sunset = "19:01:00"
            ),
            dashas = dashas,
            dynamicSections = emptyList(),
            divisionalCharts = divCharts
        )
    }

    /**
     * Reference Chart B: J2000.0 Vernal Equinox (New York, Negative Timezone UTC-5.0)
     * 2000-03-20 02:35:00 EST (07:35:00 UT)
     * Tropical Sun = 00°00' Aries (0.00°) | Sidereal Lahiri Sun = 06°08' Pisces (336.14°)
     * Ayanamsa = 23°51'25" (23.857°)
     */
    private fun buildVernalEquinoxNewYorkReferenceChart(): ParsedHoroscope {
        val sun = GrahaPosition(
            id = "sun",
            name = "Sun",
            sanskritName = "Surya",
            shortLabel = "Su",
            symbol = "☉",
            rasi = RasiInfo.PISCES,
            house = 3,
            degreeInSign = 6.15,
            fullLongitude = 336.15,
            formattedDegree = "06°09'00\"",
            nakshatra = "Uttara Bhadrapada",
            nakshatraLord = "Saturn",
            pada = 1,
            dignity = "Friendly",
            navamsaRasi = RasiInfo.LEO
        )
        val moon = GrahaPosition(
            id = "moon",
            name = "Moon",
            sanskritName = "Chandra",
            shortLabel = "Mo",
            symbol = "☽",
            rasi = RasiInfo.VIRGO,
            house = 9,
            degreeInSign = 10.50,
            fullLongitude = 160.50,
            formattedDegree = "10°30'00\"",
            nakshatra = "Hasta",
            nakshatraLord = "Moon",
            pada = 1,
            dignity = "Friendly",
            navamsaRasi = RasiInfo.ARIES
        )
        val lagna = GrahaPosition(
            id = "lagna",
            name = "Lagna",
            sanskritName = "Udaya Lagna",
            shortLabel = "As",
            symbol = "Asc",
            rasi = RasiInfo.CAPRICORN,
            house = 1,
            degreeInSign = 12.0,
            fullLongitude = 282.0,
            formattedDegree = "12°00'00\"",
            nakshatra = "Shravana",
            nakshatraLord = "Moon",
            pada = 1,
            dignity = "Ascendant",
            navamsaRasi = RasiInfo.ARIES
        )
        val grahas = listOf(lagna, sun, moon)
        return ParsedHoroscope(
            request = HoroscopeRequest(
                date = "2000-03-20",
                time = "02:35:00",
                latitude = 40.7128,
                longitude = -74.0060,
                timezone = -5.0,
                place = "New York"
            ),
            rawJson = "{}",
            prettyJson = "{}",
            httpStatusCode = 200,
            responseTimeMs = 150L,
            lagnaRasi = RasiInfo.CAPRICORN,
            lagnaDegreeFormatted = "12°00'00\"",
            navamsaLagnaRasi = RasiInfo.ARIES,
            grahas = grahas,
            rasiHouseMap = grahas.groupBy { it.rasi.number },
            navamsaHouseMap = grahas.groupBy { it.navamsaRasi.number },
            panchanga = PanchangaSummary(
                tithi = "Purnima",
                vara = "Monday",
                nakshatra = "Hasta",
                yoga = "Vriddhi",
                karana = "Bava",
                ayanamsa = "23°51'25\" (Lahiri)",
                sunrise = "06:00:00",
                sunset = "18:07:00"
            ),
            dashas = listOf(
                DashaPeriod("Moon", "2000-03-20", "2009-10-12", "9.6 yrs (bal)", false),
                DashaPeriod("Mars", "2009-10-12", "2016-10-12", "7 yrs", false),
                DashaPeriod("Rahu", "2016-10-12", "2034-10-12", "18 yrs", true)
            ),
            dynamicSections = emptyList(),
            divisionalCharts = emptyList()
        )
    }

    // =========================================================================
    // QA #1: BIRTH DATA VALIDATION
    // =========================================================================

    @Test
    fun qa01_birthDataValidator_rejectsImpossibleDatesTimesAndCoords_acceptsLeapYears() {
        // Valid leap day (2000 is divisible by 400)
        val leapOk = BirthDataValidator.validate("2000-02-29", "06:30", "12.9716", "77.5946", "5.5", "Bengaluru")
        assertTrue("2000-02-29 should be valid", leapOk is BirthValidationResult.Valid)
        assertEquals("06:30:00", (leapOk as BirthValidationResult.Valid).request.time)

        // Invalid non-leap day & impossible calendar dates
        assertTrue(BirthDataValidator.validate("2025-02-29", "06:30:00", "12.9", "77.5", "5.5", "Bengaluru") is BirthValidationResult.Invalid)
        assertTrue(BirthDataValidator.validate("2025-02-30", "06:30:00", "12.9", "77.5", "5.5", "Bengaluru") is BirthValidationResult.Invalid)
        assertTrue(BirthDataValidator.validate("1990-13-01", "06:30:00", "12.9", "77.5", "5.5", "Bengaluru") is BirthValidationResult.Invalid)
        assertTrue(BirthDataValidator.validate("not-a-date", "06:30:00", "12.9", "77.5", "5.5", "Bengaluru") is BirthValidationResult.Invalid)

        // Invalid clock times — must NEVER silently coerce to 00:00:00
        assertTrue(BirthDataValidator.validate("1990-01-01", "24:00:00", "12.9", "77.5", "5.5", "Bengaluru") is BirthValidationResult.Invalid)
        assertTrue(BirthDataValidator.validate("1990-01-01", "12:60:00", "12.9", "77.5", "5.5", "Bengaluru") is BirthValidationResult.Invalid)
        assertTrue(BirthDataValidator.validate("1990-01-01", "xx:yy", "12.9", "77.5", "5.5", "Bengaluru") is BirthValidationResult.Invalid)

        // Out-of-range coordinates, NaN, timezone, blank place
        assertTrue(BirthDataValidator.validate("1990-01-01", "06:30:00", "95.0", "77.5", "5.5", "Bengaluru") is BirthValidationResult.Invalid)
        assertTrue(BirthDataValidator.validate("1990-01-01", "06:30:00", "12.9", "181.0", "5.5", "Bengaluru") is BirthValidationResult.Invalid)
        assertTrue(BirthDataValidator.validate("1990-01-01", "06:30:00", "NaN", "77.5", "5.5", "Bengaluru") is BirthValidationResult.Invalid)
        assertTrue(BirthDataValidator.validate("1990-01-01", "06:30:00", "12.9", "77.5", "-15.0", "Bengaluru") is BirthValidationResult.Invalid)
        assertTrue(BirthDataValidator.validate("1990-01-01", "06:30:00", "12.9", "77.5", "5.5", "   ") is BirthValidationResult.Invalid)
    }

    // =========================================================================
    // QA #2: TIME-ZONE CONVERSION & JULIAN DAY PRECISION
    // =========================================================================

    @Test
    fun qa02_timezoneConversion_rolloversFormattingAndJulianDayMatchMeeusReference() {
        // Indian Independence: 1947-08-15 00:00:00 UTC+5.5 -> 1947-08-14 18:30:00 UT (prev-day rollover)
        val indReq = buildIndianIndependenceReferenceChart().request
        val indUtc = BirthDataValidator.toUtcDateTime(indReq)
        assertNotNull(indUtc)
        assertEquals("1947-08-14", indUtc!!.isoUtcDate)
        assertEquals("18:30:00", indUtc.isoUtcTime)
        assertEquals(-1, indUtc.dayShift)

        val indJd = BirthDataValidator.computeJulianDay(indReq)!!
        assertEquals("Indian Independence JD must match 2432412.2708", 2432412.270833, indJd, 0.0005)

        val delhiLmtMin = BirthDataValidator.computeLmtOffsetMinutes(indReq.longitude, indReq.timezone)
        assertEquals("New Delhi LMT offset vs 82.5°E IST meridian", -21.164, delhiLmtMin, 0.01)

        // Vernal Equinox New York: 2000-03-20 02:35:00 UTC-5.0 -> 2000-03-20 07:35:00 UT
        val nyReq = buildVernalEquinoxNewYorkReferenceChart().request
        val nyUtc = BirthDataValidator.toUtcDateTime(nyReq)
        assertNotNull(nyUtc)
        assertEquals("2000-03-20", nyUtc!!.isoUtcDate)
        assertEquals("07:35:00", nyUtc.isoUtcTime)
        val nyJd = BirthDataValidator.computeJulianDay(nyReq)!!
        assertEquals("Vernal Equinox 2000 JD must match 2451623.8160", 2451623.815972, nyJd, 0.0005)

        // New Year's Eve negative timezone -> next-year UTC rollover
        val nyeUtc = BirthDataValidator.toUtcDateTime(
            HoroscopeRequest("2000-12-31", "22:30:00", 40.7128, -74.0060, -5.0, "New York")
        )
        assertEquals("2001-01-01", nyeUtc!!.isoUtcDate)
        assertEquals("03:30:00", nyeUtc.isoUtcTime)
        assertEquals(1, nyeUtc.dayShift)

        // Signed UTC formatting (never "UTC+-5.0")
        assertEquals("UTC+5.5", BirthDataValidator.formatUtcOffset(5.5))
        assertEquals("UTC+5.75", BirthDataValidator.formatUtcOffset(5.75))
        assertEquals("UTC+0.0", BirthDataValidator.formatUtcOffset(0.0))
        assertEquals("UTC-5.0", BirthDataValidator.formatUtcOffset(-5.0))
    }

    // =========================================================================
    // QA #3: CALCULATION-SOURCE CONSISTENCY & MULTI-SOURCE DISCREPANCY AUDIT
    // =========================================================================

    @Test
    fun qa03_multiSourceDiscrepancy_combustionAndSavConflictsNeverHidden() {
        // API falsely sets isCombust=false for Venus (5.4° from Sun) and Saturn (7.5° from Sun)
        val conflictChart = buildIndianIndependenceReferenceChart(
            includeApiSav = true,
            savOverrideTotalMinus7 = true, // 330 != 337
            apiReportsCombustionCorrectly = false
        )
        val snapshot = AstrologyDataRegistry.buildSnapshot(conflictChart)

        // Every visible registry field MUST identify its calculation source
        snapshot.registryRecords.forEach { rec ->
            assertTrue("Missing calculationSource on ${rec.id}", rec.calculationSource.isNotBlank())
            assertTrue("Missing astrologyTradition on ${rec.id}", rec.astrologyTradition.isNotBlank())
        }

        // Combustion conflict detected without mutating raw API flag
        val combustRecord = snapshot.registryRecords.first { it.id == "retrograde_and_combustion" }
        assertEquals(RegistryValidationStatus.CONFLICTING_SOURCES, combustRecord.validationStatus)
        assertNotNull(combustRecord.conflictDetail)
        val venusAudit = snapshot.retrogradeCombustionAudit.first { it.graha.id == "venus" }
        assertFalse("Raw API flag must not be overwritten", venusAudit.apiCombustFlag)
        assertEquals(true, venusAudit.longitudeDerivedCombust)
        assertTrue(venusAudit.hasCombustionConflict)

        // SAV sum 330 != 337 conflict detected explicitly
        val savRecord = snapshot.registryRecords.first { it.id == "sarvashtakavarga_bindus" }
        assertEquals(RegistryValidationStatus.CONFLICTING_SOURCES, savRecord.validationStatus)
        assertNotNull(savRecord.conflictDetail)
    }

    // =========================================================================
    // QA #4 & #5 & #13: ZODIAC, AYANAMSA, HOUSE SYSTEM & TRADITION SEPARATION
    // =========================================================================

    @Test
    fun qa04_05_13_ayanamsaDeltasHouseSystemsAndTraditionSeparationOnVernalEquinox() {
        val equinox = buildVernalEquinoxNewYorkReferenceChart()

        // 1. Ayanamsa configuration deltas from Lahiri
        assertEquals(0.0, AyanamsaSystem.LAHIRI.offsetDegFromLahiri, 0.0001)
        assertEquals(-0.101389, AyanamsaSystem.KP_NEW.offsetDegFromLahiri, 0.0001)
        assertEquals(-1.438889, AyanamsaSystem.BV_RAMAN.offsetDegFromLahiri, 0.0001)
        assertEquals(0.877778, AyanamsaSystem.FAGAN_BRADLEY.offsetDegFromLahiri, 0.0001)
        assertEquals(-1.352778, AyanamsaSystem.YUKTESHWAR.offsetDegFromLahiri, 0.0001)

        // 2. Multi-tradition comparison on J2000 Vernal Equinox:
        // Vedic Sidereal Sun = Pisces 06°08' vs Western Tropical Sun = Aries 00°00' (~23.86° shift!)
        val vedic = AstrologyTraditionRegistry.getById("vedic_jyotish")!!.evaluate(equinox)
        val tropical = AstrologyTraditionRegistry.getById("western_tropical")!!.evaluate(equinox)
        val westSidereal = AstrologyTraditionRegistry.getById("western_sidereal")!!.evaluate(equinox)

        val vedicSun = vedic.planetaryPlacements.first { it.planetId == "sun" }
        val tropSun = tropical.planetaryPlacements.first { it.planetId == "sun" }
        val sidSun = westSidereal.planetaryPlacements.first { it.planetId == "sun" }

        assertEquals(12, vedicSun.signIndex1To12) // Pisces
        assertEquals(1, tropSun.signIndex1To12)   // Aries
        assertEquals(12, sidSun.signIndex1To12)   // Pisces
        val tropSunDegInSign = tropSun.longitude360!!.mod(30.0)
        assertTrue(
            "Tropical Sun at Vernal Equinox should be within 0.2° of 0° Aries (got $tropSunDegInSign)",
            tropSunDegInSign < 0.2 || tropSunDegInSign > 29.8
        )

        // 3. House systems: Placidus/Equal must remain UNSUPPORTED, never silently substituting Vedic houses
        assertTrue(
            tropical.unavailableCalculations.any {
                it.featureName.contains("Placidus", ignoreCase = true) && it.status == TraditionCalculationStatus.UNSUPPORTED
            }
        )
        assertTrue(
            westSidereal.unavailableCalculations.any {
                it.featureName.contains("Campanus", ignoreCase = true) && it.status == TraditionCalculationStatus.UNSUPPORTED
            }
        )
        assertTrue(
            "Western Tropical must never present Vimshottari Dasha",
            tropical.evaluatedTimings.none { it.techniqueName.contains("Vimshottari", ignoreCase = true) }
        )

        val comparison = TraditionComparisonEngine.compare(vedic, tropical)
        assertTrue(comparison.planetaryPositionDiffs.any { it.planetId == "sun" && it.isSignDifferent })
        assertTrue(comparison.nonSynthesisGuardrail.contains("never merged", ignoreCase = true))
    }

    // =========================================================================
    // QA #6 & #7: PLANETARY & PARASHARI DIVISIONAL CHART CALCULATIONS
    // =========================================================================

    @Test
    fun qa06_07_parashariVargaCalculator_matchesClassicalBphsDefinitionsAcrossOddAndEvenSigns() {
        // D-2 Hora (BPHS 6.5-6): Odd sign 0-15° -> Leo, 15-30° -> Cancer; Even sign reversed
        assertEquals(RasiInfo.LEO, ParashariVargaCalculator.computeVargaRasi(10.0, 2))      // Aries 10°
        assertEquals(RasiInfo.CANCER, ParashariVargaCalculator.computeVargaRasi(20.0, 2))   // Aries 20°
        assertEquals(RasiInfo.CANCER, ParashariVargaCalculator.computeVargaRasi(40.0, 2))   // Taurus 10°
        assertEquals(RasiInfo.LEO, ParashariVargaCalculator.computeVargaRasi(50.0, 2))      // Taurus 20°

        // D-3 Drekkana (BPHS 6.7-8): 1st, 5th, 9th from sign
        assertEquals(RasiInfo.TAURUS, ParashariVargaCalculator.computeVargaRasi(35.0, 3))    // Taurus 5° -> Taurus
        assertEquals(RasiInfo.VIRGO, ParashariVargaCalculator.computeVargaRasi(45.0, 3))     // Taurus 15° -> Virgo
        assertEquals(RasiInfo.CAPRICORN, ParashariVargaCalculator.computeVargaRasi(55.0, 3)) // Taurus 25° -> Capricorn

        // D-4 Chaturthamsa (BPHS 6.9): 1st, 4th, 7th, 10th from sign
        assertEquals(RasiInfo.CANCER, ParashariVargaCalculator.computeVargaRasi(10.0, 4))    // Aries 10° (part 1) -> Cancer
        assertEquals(RasiInfo.LIBRA, ParashariVargaCalculator.computeVargaRasi(16.0, 4))     // Aries 16° (part 2) -> Libra

        // D-7 Saptamsa (BPHS 6.10): Odd from same sign; Even from 7th sign
        assertEquals(RasiInfo.ARIES, ParashariVargaCalculator.computeVargaRasi(2.0, 7))       // Aries 2° -> Aries
        assertEquals(RasiInfo.SCORPIO, ParashariVargaCalculator.computeVargaRasi(32.0, 7))   // Taurus 2° -> 7th = Scorpio

        // D-9 Navamsa on Indian Independence Reference Chart:
        // Lagna Taurus 07°42' (37.70°) -> Pisces; Sun Cancer 27°59' (117.983°) -> Pisces; Moon Cancer 03°59' (93.983°) -> Leo
        assertEquals(RasiInfo.PISCES, ParashariVargaCalculator.computeVargaRasi(37.70, 9))
        assertEquals(RasiInfo.PISCES, ParashariVargaCalculator.computeVargaRasi(117.983, 9))
        assertEquals(RasiInfo.LEO, ParashariVargaCalculator.computeVargaRasi(93.983, 9))

        // D-10 Dasamsa (BPHS 6.12): Odd from same sign; Even from 9th sign
        assertEquals(RasiInfo.ARIES, ParashariVargaCalculator.computeVargaRasi(1.0, 10))     // Aries 1° -> Aries
        assertEquals(RasiInfo.CAPRICORN, ParashariVargaCalculator.computeVargaRasi(31.0, 10)) // Taurus 1° -> 9th = Capricorn

        // D-12 Dwadasamsa (BPHS 6.13): Always starts from same sign
        assertEquals(RasiInfo.CANCER, ParashariVargaCalculator.computeVargaRasi(91.0, 12))   // Cancer 1° -> Cancer
        assertEquals(RasiInfo.LEO, ParashariVargaCalculator.computeVargaRasi(93.0, 12))       // Cancer 3° -> Leo

        // D-30 Trimsamsa (BPHS 6.18-19): Classical unequal divisions
        assertEquals(RasiInfo.ARIES, ParashariVargaCalculator.computeVargaRasi(3.0, 30))       // Odd 0-5° -> Aries
        assertEquals(RasiInfo.AQUARIUS, ParashariVargaCalculator.computeVargaRasi(8.0, 30))    // Odd 5-10° -> Aquarius
        assertEquals(RasiInfo.SAGITTARIUS, ParashariVargaCalculator.computeVargaRasi(15.0, 30)) // Odd 10-18° -> Sagittarius
        assertEquals(RasiInfo.VIRGO, ParashariVargaCalculator.computeVargaRasi(38.0, 30))      // Even 5-12° -> Virgo
        assertEquals(RasiInfo.SCORPIO, ParashariVargaCalculator.computeVargaRasi(58.0, 30))    // Even 25-30° -> Scorpio
    }

    // =========================================================================
    // QA #8 & #9: SHADBALA, BHAVABALA & ASHTAKAVARGA INTEGRITY
    // =========================================================================

    @Test
    fun qa08_09_missingSavIsNeverFabricated_andUnsupportedStrengthsRemainNull() {
        val chartWithoutSav = buildIndianIndependenceReferenceChart(includeApiSav = false)
        val shastraNoSav = VedicShastraEngine.analyzeHoroscope(chartWithoutSav)
        assertFalse("Missing SAV must set isVerifiedFromApi=false", shastraNoSav.ashtakavarga.isVerifiedFromApi)
        assertTrue("Missing SAV must NOT fabricate 12 fake house bindus", shastraNoSav.ashtakavarga.houseBindus.isEmpty())

        val snapshotNoSav = AstrologyDataRegistry.buildSnapshot(chartWithoutSav)
        val savRec = snapshotNoSav.registryRecords.first { it.id == "sarvashtakavarga_bindus" }
        assertEquals(RegistryValidationStatus.MISSING_DATA, savRec.validationStatus)
        assertNull("Missing SAV must have null rawValueSummary, not 0 or fake 337", savRec.rawValueSummary)

        // Verified API SAV sums cleanly to 337 and reports AVAILABLE_VERIFIED
        val chartWithSav = buildIndianIndependenceReferenceChart(includeApiSav = true)
        val shastraWithSav = VedicShastraEngine.analyzeHoroscope(chartWithSav)
        assertTrue(shastraWithSav.ashtakavarga.isVerifiedFromApi)
        assertEquals(337, shastraWithSav.ashtakavarga.totalBindus)
        assertEquals(
            337,
            shastraWithSav.ashtakavarga.dharmaTotal +
                shastraWithSav.ashtakavarga.arthaTotal +
                shastraWithSav.ashtakavarga.kamaTotal +
                shastraWithSav.ashtakavarga.mokshaTotal
        )
        val snapshotWithSav = AstrologyDataRegistry.buildSnapshot(chartWithSav)
        assertEquals(
            RegistryValidationStatus.AVAILABLE_VERIFIED,
            snapshotWithSav.registryRecords.first { it.id == "sarvashtakavarga_bindus" }.validationStatus
        )

        // Shadbala & Bhavabala honesty
        val heuristicShadbala = snapshotWithSav.registryRecords.first { it.id == "shadbala_local_composite" }
        assertEquals(RegistryValidationStatus.AVAILABLE_UNVERIFIED, heuristicShadbala.validationStatus)
        val classicalShadbala = snapshotWithSav.registryRecords.first { it.id == "shadbala_classical_sixfold" }
        assertEquals(RegistryValidationStatus.UNSUPPORTED_CALCULATION, classicalShadbala.validationStatus)
        assertNull(classicalShadbala.rawValueSummary)
        val bhavabala = snapshotWithSav.registryRecords.first { it.id == "bhavabala_classical_matrix" }
        assertEquals(RegistryValidationStatus.UNSUPPORTED_CALCULATION, bhavabala.validationStatus)
        assertNull(bhavabala.rawValueSummary)
    }

    // =========================================================================
    // QA #10: YOGA VERIFICATION
    // =========================================================================

    @Test
    fun qa10_yogaVerification_detectsBudhadityaOnIndependenceChartAndVargottamaAccuracy() {
        val chart = buildIndianIndependenceReferenceChart()
        val shastra = VedicShastraEngine.analyzeHoroscope(chart)

        assertTrue(
            "Sun + Mercury in Cancer H3 must trigger Budhaditya Yoga",
            shastra.classicalYogas.any { it.name.contains("Budhaditya", ignoreCase = true) }
        )
        // Moon in D-1 Cancer vs D-9 Leo -> must NOT be falsely marked Vargottama
        assertEquals(false, shastra.planetMetrics["moon"]?.isVargottama)
    }

    // =========================================================================
    // QA #11: DASHA DATE ACCURACY & SUB-PERIOD CONTINUITY AUDIT
    // =========================================================================

    @Test
    fun qa11_dashaDateContinuity_andSubPeriodSpanConsistencyAudit() {
        val chart = buildIndianIndependenceReferenceChart()
        val venusMaha = chart.dashas.first { it.lord == "Venus" } // 20 years: 1989-09-12 to 2009-09-12
        val antardashas = VedicShastraEngine.computeAntardashas(venusMaha)

        assertEquals(9, antardashas.size)
        assertEquals("Venus", antardashas.first().bhuktiLord)
        assertEquals("Ketu", antardashas.last().bhuktiLord)
        assertEquals(venusMaha.startDate, antardashas.first().startDate)

        // Verify strict contiguous date chaining without gaps or overlaps
        for (i in 0 until antardashas.lastIndex) {
            assertEquals(antardashas[i].endDate, antardashas[i + 1].startDate)
        }

        // Verify Pratyantardashas chain cleanly inside first Antardasha
        val pds = GlobalAstrologySuiteEngine.computePratyantardashas(antardashas.first())
        assertEquals(9, pds.size)
        assertEquals(antardashas.first().startDate, pds.first().startDate)
        for (i in 0 until pds.lastIndex) {
            assertEquals(pds[i].endDate, pds[i + 1].startDate)
        }

        // Audit drift between 20-year Mahadasha end date and summed Antardasha end date
        val mahaEnd = LocalDate.parse(venusMaha.endDate)
        val lastAdEnd = LocalDate.parse(antardashas.last().endDate)
        val driftDays = abs(ChronoUnit.DAYS.between(mahaEnd, lastAdEnd))
        assertTrue("20-year Antardasha sum drift should be <= 5 days (measured $driftDays days)", driftDays <= 5)
    }

    // =========================================================================
    // QA #12: GEOCENTRIC TRANSIT (GOCHARA) ASTRONOMICAL VERIFICATION
    // =========================================================================

    @Test
    fun qa12_gocharaTransits_respectGeocentricEphemerisAndInnerPlanetElongationLimits() {
        val chart = buildIndianIndependenceReferenceChart()

        // J2000.0 Epoch (2000-01-01 12:00 UT) verified JPL Horizons Sidereal (Lahiri ~23.85°) longitudes:
        // Sun: ~256.5° (Sagittarius 16.5°) | Mercury: ~248.1° (Sagittarius 8.1°) | Venus: ~217.6° (Scorpio 7.6°) | Mars: ~304.0° (Aquarius 4.0°)
        val j2000 = GlobalAstrologySuiteEngine.computeLiveGochara(chart, LocalDate.of(2000, 1, 1))
        val byName = j2000.planets.associateBy { it.grahaName }

        fun parseDegInSign(formatted: String): Double {
            val nums = Regex("""\d+""").findAll(formatted).map { it.value.toDouble() }.toList()
            val d = nums.getOrElse(0) { 0.0 }
            val m = nums.getOrElse(1) { 0.0 }
            val s = nums.getOrElse(2) { 0.0 }
            return d + m / 60.0 + s / 3600.0
        }

        fun fullLon(map: Map<String, com.example.data.model.GocharaPlanetItem>, name: String): Double {
            val p = map[name]!!
            return (p.transitRasi.number - 1) * 30.0 + parseDegInSign(p.transitDegreeFormatted)
        }

        fun angDiff(a: Double, b: Double): Double {
            val d = abs(a - b) % 360.0
            return if (d > 180.0) 360.0 - d else d
        }

        assertEquals("J2000 Sun sidereal", 256.5, fullLon(byName, "Sun"), 1.5)
        assertEquals("J2000 Mercury geocentric sidereal", 248.1, fullLon(byName, "Mercury"), 2.5)
        assertEquals("J2000 Venus geocentric sidereal", 217.6, fullLon(byName, "Venus"), 2.5)
        assertEquals("J2000 Mars geocentric sidereal", 304.0, fullLon(byName, "Mars"), 2.5)

        // Physical geocentric invariant across all 12 months of 2026:
        // Mercury can NEVER exceed 28.5° elongation from Sun; Venus can NEVER exceed 48.5° elongation from Sun!
        for (month in 1..12) {
            val gochara = GlobalAstrologySuiteEngine.computeLiveGochara(chart, LocalDate.of(2026, month, 15))
            val map = gochara.planets.associateBy { it.grahaName }
            val sunLon = fullLon(map, "Sun")
            val mercLon = fullLon(map, "Mercury")
            val venLon = fullLon(map, "Venus")

            val mercElong = angDiff(sunLon, mercLon)
            val venElong = angDiff(sunLon, venLon)
            assertTrue("2026-$month Mercury elongation $mercElong° exceeds physical 28.5° geocentric limit", mercElong <= 28.5)
            assertTrue("2026-$month Venus elongation $venElong° exceeds physical 48.5° geocentric limit", venElong <= 48.5)
        }
    }

    // =========================================================================
    // QA #14 & #15: EVIDENCE INTERPRETATION & CLASSICAL REFERENCES
    // =========================================================================

    @Test
    fun qa14_15_evidencePipelineAndClassicalLibraryEnforceProvenanceAndHonesty() {
        val chart = buildIndianIndependenceReferenceChart(includeApiSav = true)
        val dossier = EvidencePipelineBuilder.buildDossier(
            parsed = chart,
            traditionId = "vedic_jyotish",
            topic = InterpretationTopic.CAREER_VOCATION,
            evaluatedAtIso = "2026-11-27T23:59:00Z"
        )

        assertEquals(11, dossier.steps1To11.size)
        assertTrue(dossier.steps1To11.any { it.category == InterpretationResultCategory.VERIFIED_FACT })
        // D-10 Dasamsa is absent from fixture -> Step 5 must explicitly mark INSUFFICIENT_DATA
        val step5 = dossier.steps1To11.first { it.stepNumber == 5 }
        assertEquals(InterpretationResultCategory.INSUFFICIENT_DATA, step5.category)
        assertTrue(dossier.divisionalEvidence.any { it.contains("D-10") && it.contains("INSUFFICIENT DATA") })

        // Classical library provenance: Brihat Jataka must honestly report 0 verified verses (never fabricated)
        val bjSummary = ClassicalKnowledgeLibrary.getBookSummaries().first { it.bookId == ClassicalBookId.BRIHAT_JATAKA }
        assertFalse(bjSummary.hasPrimarySourceLoaded)
        assertEquals(0, bjSummary.recordCount)
        assertNotNull(bjSummary.unavailabilityNotice)
    }

    // =========================================================================
    // QA #18 & #20: API SECURITY & REPORT EXPORT FORMATTING
    // =========================================================================

    @Test
    fun qa18_20_apiSecurityAndReportExportFormatting() {
        // HTTPS-only endpoint enforcement
        assertTrue("API BASE_URL must use HTTPS", JagannathaHoraApi.BASE_URL.startsWith("https://"))
        assertTrue("API ENDPOINT_URL must use HTTPS", JagannathaHoraApi.ENDPOINT_URL.startsWith("https://"))

        // Safe cURL escaping for quotes & apostrophes
        val trickyReq = HoroscopeRequest(
            date = "2000-03-20",
            time = "02:35:00",
            latitude = 47.5615,
            longitude = -52.7126,
            timezone = -3.5,
            place = """St. John's "Harbor""""
        )
        val curl = trickyReq.toCurlCommand(JagannathaHoraApi.ENDPOINT_URL)
        assertTrue("Single quote must be shell-escaped", curl.contains("""St. John'\''s"""))
        assertTrue("Double quotes must be JSON-escaped", curl.contains("""\"Harbor\""""))

        // Shareable report text must format negative timezone as UTC-5.0, never UTC+-5.0
        val nyChart = buildVernalEquinoxNewYorkReferenceChart()
        val reportText = GlobalAstrologySuiteEngine.buildGlobalHoroscopeReportText(
            nativeName = "Equinox Test",
            parsed = nyChart,
            aiSummary = null
        )
        assertTrue("Report must contain properly signed UTC-5.0", reportText.contains("UTC-5.0"))
        assertFalse("Report must NEVER contain malformed UTC+-5.0", reportText.contains("UTC+-"))
    }
}
