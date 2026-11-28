package com.example

import com.example.data.model.DashaPeriod
import com.example.data.model.GrahaPosition
import com.example.data.model.HoroscopeRequest
import com.example.data.model.PanchangaSummary
import com.example.data.model.ParsedHoroscope
import com.example.data.model.RasiInfo
import com.example.data.registry.AstrologyDataDomain
import com.example.data.registry.AstrologyDataRegistry
import com.example.data.registry.RegistryValidationStatus
import org.junit.Assert.assertEquals
import org.junit.Assert.assertFalse
import org.junit.Assert.assertNotNull
import org.junit.Assert.assertNull
import org.junit.Assert.assertTrue
import org.junit.Test

class AstrologyDataRegistryTest {

    private fun buildSampleParsedHoroscope(
        venusCombustFlagInApi: Boolean = false,
        includeNumericLongitudes: Boolean = true
    ): ParsedHoroscope {
        val sun = GrahaPosition(
            id = "sun",
            name = "Sun",
            sanskritName = "Surya",
            shortLabel = "Su",
            symbol = "☉",
            rasi = RasiInfo.ARIES,
            house = 1,
            degreeInSign = if (includeNumericLongitudes) 10.0 else null,
            fullLongitude = if (includeNumericLongitudes) 10.0 else null,
            formattedDegree = if (includeNumericLongitudes) "10°00'00\"" else "",
            nakshatra = "Ashwini",
            nakshatraLord = "Ketu",
            pada = 4,
            isRetrograde = false,
            isCombust = false,
            dignity = "Exalted",
            navamsaRasi = RasiInfo.CANCER
        )
        val venus = GrahaPosition(
            id = "venus",
            name = "Venus",
            sanskritName = "Shukra",
            shortLabel = "Ve",
            symbol = "♀",
            rasi = RasiInfo.ARIES,
            house = 1,
            degreeInSign = if (includeNumericLongitudes) 14.0 else null,
            fullLongitude = if (includeNumericLongitudes) 14.0 else null,
            formattedDegree = if (includeNumericLongitudes) "14°00'00\"" else "",
            nakshatra = "Bharani",
            nakshatraLord = "Venus",
            pada = 1,
            isRetrograde = false,
            isCombust = venusCombustFlagInApi,
            dignity = "Neutral",
            navamsaRasi = RasiInfo.LEO
        )
        val moon = GrahaPosition(
            id = "moon",
            name = "Moon",
            sanskritName = "Chandra",
            shortLabel = "Mo",
            symbol = "☽",
            rasi = RasiInfo.TAURUS,
            house = 2,
            degreeInSign = if (includeNumericLongitudes) 5.0 else null,
            fullLongitude = if (includeNumericLongitudes) 35.0 else null,
            formattedDegree = if (includeNumericLongitudes) "05°00'00\"" else "",
            nakshatra = "Krittika",
            nakshatraLord = "Sun",
            pada = 3,
            isRetrograde = false,
            isCombust = false,
            dignity = "Exalted",
            navamsaRasi = RasiInfo.AQUARIUS
        )
        val grahas = listOf(sun, venus, moon)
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
            responseTimeMs = 120L,
            lagnaRasi = RasiInfo.ARIES,
            lagnaDegreeFormatted = "08°15'00\"",
            navamsaLagnaRasi = RasiInfo.GEMINI,
            grahas = grahas,
            rasiHouseMap = grahas.groupBy { it.rasi.number },
            navamsaHouseMap = grahas.groupBy { it.navamsaRasi.number },
            panchanga = PanchangaSummary(
                tithi = "Shukla Sapthami",
                vara = "Friday",
                nakshatra = "Krittika",
                yoga = "Siddha",
                karana = "Gara",
                ayanamsa = "23°45'12\"",
                sunrise = "06:02:00",
                sunset = "18:33:00"
            ),
            dashas = listOf(
                DashaPeriod(
                    lord = "Sun",
                    startDate = "1990-01-01",
                    endDate = "2035-01-01",
                    durationYears = "6",
                    isCurrent = true
                )
            ),
            dynamicSections = emptyList(),
            divisionalCharts = emptyList()
        )
    }

    @Test
    fun registry_coversAll16DomainsAndRecordsAll9MetadataFields() {
        val snapshot = AstrologyDataRegistry.buildSnapshot(
            parsed = buildSampleParsedHoroscope(),
            evaluatedAtIso = "2026-11-27T23:30:00Z"
        )

        val coveredDomains = snapshot.registryRecords.map { it.domain }.toSet()
        assertEquals(AstrologyDataDomain.entries.toSet(), coveredDomains)

        snapshot.registryRecords.forEach { rec ->
            assertTrue("Missing fieldName for ${rec.id}", rec.fieldName.isNotBlank())
            assertTrue("Missing dataType for ${rec.id}", rec.dataType.isNotBlank())
            assertTrue("Missing astrologyTradition for ${rec.id}", rec.astrologyTradition.isNotBlank())
            assertTrue("Missing calculationSource for ${rec.id}", rec.calculationSource.isNotBlank())
            assertTrue("Missing calculationSettings for ${rec.id}", rec.calculationSettings.isNotBlank())
            assertTrue("Missing unit for ${rec.id}", rec.unit.isNotBlank())
            assertEquals("2026-11-27T23:30:00Z", rec.lastUpdatedTimestamp)
            assertNotNull(rec.dependencies)
        }
    }

    @Test
    fun unsupportedCalculations_haveNullRawValueAndNeverCoerceToZero() {
        val snapshot = AstrologyDataRegistry.buildSnapshot(buildSampleParsedHoroscope())

        val bhavabala = snapshot.registryRecords.first { it.id == "bhavabala_classical_matrix" }
        assertEquals(RegistryValidationStatus.UNSUPPORTED_CALCULATION, bhavabala.validationStatus)
        assertNull(bhavabala.rawValueSummary)

        val sixFoldShadbala = snapshot.registryRecords.first { it.id == "shadbala_classical_sixfold" }
        assertEquals(RegistryValidationStatus.UNSUPPORTED_CALCULATION, sixFoldShadbala.validationStatus)
        assertNull(sixFoldShadbala.rawValueSummary)

        val pranaDasha = snapshot.registryRecords.first { it.id == "vimshottari_prana_dasha_l5" }
        assertEquals(RegistryValidationStatus.UNSUPPORTED_CALCULATION, pranaDasha.validationStatus)
        assertNull(pranaDasha.rawValueSummary)
    }

    @Test
    fun missingLongitudes_preserveNullOrbInsteadOfZeroAndFlagMissingData() {
        val snapshot = AstrologyDataRegistry.buildSnapshot(
            buildSampleParsedHoroscope(includeNumericLongitudes = false)
        )

        val lonRecord = snapshot.registryRecords.first { it.id == "sidereal_planetary_longitudes" }
        assertEquals(RegistryValidationStatus.MISSING_DATA, lonRecord.validationStatus)
        assertNull(lonRecord.rawValueSummary)

        assertTrue(snapshot.conjunctions.isNotEmpty())
        assertNull("Missing longitudes must yield null orb, never 0.0", snapshot.conjunctions.first().angularOrbDegrees)
    }

    @Test
    fun combustionConflict_isDetectedWithoutOverwritingApiFlag() {
        // Sun at 10° Aries, Venus at 14° Aries (4° separation < 10° combustion orb), but API says isCombust=false
        val snapshot = AstrologyDataRegistry.buildSnapshot(
            buildSampleParsedHoroscope(venusCombustFlagInApi = false, includeNumericLongitudes = true)
        )

        val retroCombust = snapshot.registryRecords.first { it.id == "retrograde_and_combustion" }
        assertEquals(RegistryValidationStatus.CONFLICTING_SOURCES, retroCombust.validationStatus)
        assertNotNull(retroCombust.conflictDetail)

        val venusAudit = snapshot.retrogradeCombustionAudit.first { it.graha.id == "venus" }
        assertFalse("Raw API flag must remain false (never overwritten)", venusAudit.apiCombustFlag)
        assertEquals(true, venusAudit.longitudeDerivedCombust)
        assertTrue(venusAudit.hasCombustionConflict)
    }
}
