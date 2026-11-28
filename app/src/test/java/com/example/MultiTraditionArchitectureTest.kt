package com.example

import com.example.data.model.DashaPeriod
import com.example.data.model.GrahaPosition
import com.example.data.model.HoroscopeRequest
import com.example.data.model.PanchangaSummary
import com.example.data.model.ParsedHoroscope
import com.example.data.model.RasiInfo
import com.example.data.tradition.AstrologyTraditionAdapter
import com.example.data.tradition.AstrologyTraditionRegistry
import com.example.data.tradition.AstrologyTraditionSpec
import com.example.data.tradition.TraditionAspectRuleSpec
import com.example.data.tradition.TraditionCalculationConfig
import com.example.data.tradition.TraditionCalculationStatus
import com.example.data.tradition.TraditionChartSnapshot
import com.example.data.tradition.TraditionChartStructureSpec
import com.example.data.tradition.TraditionComparisonEngine
import com.example.data.tradition.TraditionHouseSystemSpec
import com.example.data.tradition.TraditionInterpretativeRuleSpec
import com.example.data.tradition.TraditionPlanetDefinition
import com.example.data.tradition.TraditionTier
import com.example.data.tradition.TraditionTimingTechniqueSpec
import com.example.data.tradition.TraditionValidationRequirement
import com.example.data.tradition.TraditionZodiacSettings
import org.junit.Assert.assertEquals
import org.junit.Assert.assertFalse
import org.junit.Assert.assertNotEquals
import org.junit.Assert.assertNotNull
import org.junit.Assert.assertNull
import org.junit.Assert.assertTrue
import org.junit.Test

class MultiTraditionArchitectureTest {

    private fun buildSampleParsedHoroscope(): ParsedHoroscope {
        // Sun at 10° Aries sidereal (~3°45' Taurus tropical when ayanamsa = 23°45'12")
        val sun = GrahaPosition(
            id = "sun",
            name = "Sun",
            sanskritName = "Surya",
            shortLabel = "Su",
            symbol = "☉",
            rasi = RasiInfo.ARIES,
            house = 1,
            degreeInSign = 10.0,
            fullLongitude = 10.0,
            formattedDegree = "10°00'00\"",
            nakshatra = "Ashwini",
            nakshatraLord = "Ketu",
            pada = 4,
            isRetrograde = false,
            isCombust = false,
            dignity = "Exalted",
            navamsaRasi = RasiInfo.CANCER
        )
        // Moon at 20° Taurus sidereal (~13°45' Gemini tropical)
        val moon = GrahaPosition(
            id = "moon",
            name = "Moon",
            sanskritName = "Chandra",
            shortLabel = "Mo",
            symbol = "☽",
            rasi = RasiInfo.TAURUS,
            house = 2,
            degreeInSign = 20.0,
            fullLongitude = 50.0,
            formattedDegree = "20°00'00\"",
            nakshatra = "Rohini",
            nakshatraLord = "Moon",
            pada = 4,
            isRetrograde = false,
            isCombust = false,
            dignity = "Exalted",
            navamsaRasi = RasiInfo.CANCER
        )
        // Saturn at 29°30' Aquarius sidereal -> Fagan-Bradley (~-0.88°) stays Aquarius, Tropical (+23.75°) shifts to Pisces
        val saturn = GrahaPosition(
            id = "saturn",
            name = "Saturn",
            sanskritName = "Shani",
            shortLabel = "Sa",
            symbol = "♄",
            rasi = RasiInfo.AQUARIUS,
            house = 11,
            degreeInSign = 29.5,
            fullLongitude = 329.5,
            formattedDegree = "29°30'00\"",
            nakshatra = "Purva Bhadrapada",
            nakshatraLord = "Jupiter",
            pada = 3,
            isRetrograde = false,
            isCombust = false,
            dignity = "Moolatrikona",
            navamsaRasi = RasiInfo.GEMINI
        )
        val grahas = listOf(sun, moon, saturn)
        return ParsedHoroscope(
            request = HoroscopeRequest(
                date = "1992-04-24",
                time = "06:30:00",
                latitude = 12.9716,
                longitude = 77.5946,
                timezone = 5.5,
                place = "Bengaluru"
            ),
            rawJson = "{}",
            prettyJson = "{}",
            httpStatusCode = 200,
            responseTimeMs = 110L,
            lagnaRasi = RasiInfo.ARIES,
            lagnaDegreeFormatted = "04°00'00\"",
            navamsaLagnaRasi = RasiInfo.GEMINI,
            grahas = grahas,
            rasiHouseMap = grahas.groupBy { it.rasi.number },
            navamsaHouseMap = grahas.groupBy { it.navamsaRasi.number },
            panchanga = PanchangaSummary(
                tithi = "Shukla Sapthami",
                vara = "Friday",
                nakshatra = "Rohini",
                yoga = "Siddha",
                karana = "Gara",
                ayanamsa = "23°45'12\"",
                sunrise = "06:02:00",
                sunset = "18:33:00"
            ),
            dashas = listOf(
                DashaPeriod(
                    lord = "Moon",
                    startDate = "1990-01-01",
                    endDate = "2035-01-01",
                    durationYears = "10",
                    isCurrent = true
                )
            ),
            dynamicSections = emptyList(),
            divisionalCharts = emptyList()
        )
    }

    @Test
    fun allRegisteredTraditions_defineAllTenRequiredPillars() {
        val adapters = AstrologyTraditionRegistry.allAdapters()
        assertTrue("Expected at least 3 core + 3 extension adapters", adapters.size >= 6)
        assertEquals(3, AstrologyTraditionRegistry.coreAdapters().size)
        assertTrue(AstrologyTraditionRegistry.extensionAdapters().size >= 3)

        adapters.forEach { adapter ->
            val s = adapter.spec
            assertTrue("${s.id}: calculationConfiguration missing", s.calculationConfiguration.coordinateFrame.isNotBlank())
            assertTrue("${s.id}: zodiacSettings missing", s.zodiacSettings.zodiacType.isNotBlank())
            assertTrue("${s.id}: houseSystem missing", s.houseSystem.systemName.isNotBlank())
            assertTrue("${s.id}: planetaryDefinitions empty", s.planetaryDefinitions.isNotEmpty())
            assertTrue("${s.id}: aspectRules missing", s.aspectRules.supportedAspects.isNotEmpty())
            assertTrue("${s.id}: chartStructures empty", s.chartStructures.isNotEmpty())
            assertTrue("${s.id}: timingTechniques empty", s.timingTechniques.isNotEmpty())
            assertTrue("${s.id}: interpretativeRules missing", s.interpretativeRules.primaryFramework.isNotBlank())
            assertTrue("${s.id}: sourceReferences empty", s.sourceReferences.isNotEmpty())
            assertTrue("${s.id}: validationRequirements empty", s.validationRequirements.isNotEmpty())
        }
    }

    @Test
    fun vedicSidereal_andWesternTropical_keepPositionsSeparateAndNeverCrossApplyTimingOrHouses() {
        val parsed = buildSampleParsedHoroscope()
        val vedic = AstrologyTraditionRegistry.getById("vedic_jyotish")!!.evaluate(parsed)
        val westernTropical = AstrologyTraditionRegistry.getById("western_tropical")!!.evaluate(parsed)
        val westernSidereal = AstrologyTraditionRegistry.getById("western_sidereal")!!.evaluate(parsed)

        // 1. Vedic Sidereal Sun (10° Aries) vs Western Tropical Sun (~3.75° Taurus): strictly separate signs & longitudes
        val vedicSun = vedic.planetaryPlacements.first { it.planetId == "sun" }
        val tropicalSun = westernTropical.planetaryPlacements.first { it.planetId == "sun" }
        assertEquals(1, vedicSun.signIndex1To12)
        assertEquals(2, tropicalSun.signIndex1To12)
        assertNotEquals(vedicSun.longitude360, tropicalSun.longitude360)
        val delta = tropicalSun.longitude360!! - vedicSun.longitude360!!
        assertTrue("Expected ~23.75° ayanamsa offset, got $delta", delta in 23.5..24.0)

        // 2. Non-conflation of timing techniques:
        // Western Tropical & Western Sidereal must NEVER include Vimshottari Dasha
        assertFalse(
            "Western Tropical must never use Vimshottari Dasha",
            westernTropical.evaluatedTimings.any { it.techniqueName.contains("Vimshottari", ignoreCase = true) }
        )
        assertFalse(
            "Western Sidereal must never use Vimshottari Dasha",
            westernSidereal.evaluatedTimings.any { it.techniqueName.contains("Vimshottari", ignoreCase = true) }
        )
        // Vedic Jyotish must NEVER present Secondary Progressions or Solar Arc Directions as Vedic Dasha
        assertFalse(
            "Vedic Jyotish must never include Western Secondary Progressions",
            vedic.evaluatedTimings.any { it.techniqueName.contains("Progression", ignoreCase = true) }
        )
        assertFalse(
            "Vedic Jyotish must never include Western Solar Arc Directions",
            vedic.evaluatedTimings.any { it.techniqueName.contains("Solar Arc", ignoreCase = true) }
        )

        // 3. Non-conflation of house systems:
        // Lagna is 04°00' Aries sidereal (~27°45' Aries tropical), Sun is 10°00' Aries sidereal (~03°45' Taurus tropical).
        // Vedic Sidereal Whole-Sign assigns Sun to House 1, whereas Western Tropical Whole-Sign assigns Sun to House 2!
        assertEquals(1, vedicSun.houseNumber)
        assertEquals(2, tropicalSun.houseNumber)
        assertNotEquals(vedicSun.houseSystemLabel, tropicalSun.houseSystemLabel)
        assertTrue(
            "Western Tropical must explicitly list Placidus/Koch quadrant cusps as UNSUPPORTED",
            westernTropical.unavailableCalculations.any {
                it.featureName.contains("Placidus", ignoreCase = true) && it.status == TraditionCalculationStatus.UNSUPPORTED
            }
        )
    }

    @Test
    fun comparisonEngine_reportsAllSixDimensionsWithoutSynthesizingContradictions() {
        val parsed = buildSampleParsedHoroscope()
        val vedic = AstrologyTraditionRegistry.getById("vedic_jyotish")!!.evaluate(parsed)
        val westernTropical = AstrologyTraditionRegistry.getById("western_tropical")!!.evaluate(parsed)

        val report = TraditionComparisonEngine.compare(vedic, westernTropical)

        assertTrue(report.nonSynthesisGuardrail.contains("never merged", ignoreCase = true))
        assertTrue(report.planetaryPositionDiffs.isNotEmpty())
        assertTrue(report.planetaryPositionDiffs.any { it.planetId == "sun" && it.isSignDifferent })
        assertTrue(report.houseAssignmentDiffs.isNotEmpty())
        assertTrue(report.houseAssignmentDiffs.any { it.planetId == "sun" && it.isHouseDifferent })
        assertTrue(report.interpretativeApproachDiffs.size >= 6)
        assertTrue(report.areasOfAgreement.isNotEmpty())
        assertTrue(report.areasOfDisagreement.isNotEmpty())
        assertTrue(report.unavailableCalculations.isNotEmpty())
    }

    @Test
    fun customFutureTraditionAdapter_canBeRegisteredEvaluatedComparedAndUnregistered() {
        val customId = "hellenistic_test_adapter"
        val customAdapter = object : AstrologyTraditionAdapter {
            override val id: String = customId
            override val spec: AstrologyTraditionSpec = AstrologyTraditionSpec(
                id = customId,
                displayName = "Hellenistic Whole-Sign",
                nativeOrClassicalTitle = "Dorotheus & Vettius Valens",
                tier = TraditionTier.EXTENSION_ADAPTER,
                summary = "Classical Hellenistic Tropical Whole-Sign system with Annual Profections and Zodiacal Releasing.",
                calculationConfiguration = TraditionCalculationConfig(
                    coordinateFrame = "Geocentric Tropical",
                    referencePlane = "Ecliptic",
                    nodeType = "Traditional Lunar Nodes",
                    dayBoundaryRule = "Sect (Diurnal / Nocturnal by Sun above/below horizon)",
                    defaultOrbPhilosophy = "Sign-based Whole-Sign Configurations",
                    primaryEngineSource = "Extensible Test Adapter"
                ),
                zodiacSettings = TraditionZodiacSettings(
                    zodiacType = "Tropical",
                    ayanamsaName = "None (0° Aries Vernal Equinox)",
                    offsetFromLahiriDeg = null,
                    signNomenclature = "Hellenistic Greek/Latin Zodiac"
                ),
                houseSystem = TraditionHouseSystemSpec(
                    systemName = "Hellenistic Whole-Sign (Zoidion = Topos)",
                    cuspMethod = "0° of Rising Sign = 1st Place",
                    status = TraditionCalculationStatus.VERIFIED,
                    notes = "Independent Hellenistic Whole-Sign topoi."
                ),
                planetaryDefinitions = listOf(
                    TraditionPlanetDefinition("sun", "Helios (Sun)", "☉", "Diurnal sect leader", true)
                ),
                aspectRules = TraditionAspectRuleSpec(
                    paradigmName = "Whole-Sign Configurations (Martyria)",
                    supportedAspects = listOf("Conjunction", "Sextile", "Square", "Trine", "Opposition"),
                    orbPolicy = "Whole-Sign + 3° degree-based tight testimony",
                    signBasedOrDegreeBased = "Sign-Based"
                ),
                chartStructures = listOf(
                    TraditionChartStructureSpec("NATAL_TOPOI", "12 Hellenistic Topoi", "Whole-sign places + Lot of Fortune", TraditionCalculationStatus.VERIFIED)
                ),
                timingTechniques = listOf(
                    TraditionTimingTechniqueSpec("profections", "Annual Profections", "Hellenistic Time-Lord", "1 sign per year of life", TraditionCalculationStatus.UNSUPPORTED)
                ),
                interpretativeRules = TraditionInterpretativeRuleSpec(
                    primaryFramework = "Sect, Domicile Lords, Egyptian Bounds, Lots",
                    dignityModel = "Domicile, Exaltation, Triplicity, Bound, Decan",
                    houseSignificationMethod = "12 Hellenistic Topoi & Good/Bad Places",
                    synthesisGuardrail = "Never mixed with Vedic Dasha or modern psychological outer-planet rulerships."
                ),
                sourceReferences = listOf("Vettius Valens — Anthology", "Dorotheus of Sidon — Carmen Astrologicum"),
                validationRequirements = listOf(
                    TraditionValidationRequirement("Sect & Lot of Fortune", TraditionCalculationStatus.UNSUPPORTED, "Requires exact horizon altitude")
                )
            )

            override fun evaluate(parsed: ParsedHoroscope): TraditionChartSnapshot {
                return TraditionChartSnapshot(
                    traditionId = id,
                    spec = spec,
                    ascendantSignIndex = 2,
                    ascendantSignName = "Taurus",
                    ascendantDegreeFormatted = "02°00'00\"",
                    planetaryPlacements = emptyList(),
                    houseCusps = emptyList(),
                    evaluatedAspects = emptyList(),
                    evaluatedTimings = emptyList(),
                    interpretativeFindings = emptyList(),
                    unavailableCalculations = emptyList()
                )
            }
        }

        try {
            AstrologyTraditionRegistry.registerAdapter(customAdapter)
            assertNotNull(AstrologyTraditionRegistry.getById(customId))

            val parsed = buildSampleParsedHoroscope()
            val vedic = AstrologyTraditionRegistry.getById("vedic_jyotish")!!.evaluate(parsed)
            val hellenistic = AstrologyTraditionRegistry.getById(customId)!!.evaluate(parsed)
            val report = TraditionComparisonEngine.compare(vedic, hellenistic)

            assertEquals("Vedic Jyotish (Parashari)", report.snapshotA.spec.displayName)
            assertEquals("Hellenistic Whole-Sign", report.snapshotB.spec.displayName)
            assertTrue(report.areasOfDisagreement.any { it.title.contains("Ascendant", ignoreCase = true) })
        } finally {
            AstrologyTraditionRegistry.unregisterAdapter(customId)
            assertNull(AstrologyTraditionRegistry.getById(customId))
        }
    }
}
