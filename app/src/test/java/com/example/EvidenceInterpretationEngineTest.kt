package com.example

import com.example.data.interpretation.ConfidenceLevel
import com.example.data.interpretation.EvidenceAiInterpretationEngine
import com.example.data.interpretation.EvidencePipelineBuilder
import com.example.data.interpretation.InterpretationResultCategory
import com.example.data.interpretation.InterpretationTopic
import com.example.data.model.DashaPeriod
import com.example.data.model.GrahaPosition
import com.example.data.model.HoroscopeRequest
import com.example.data.model.PanchangaSummary
import com.example.data.model.ParsedHoroscope
import com.example.data.model.RasiInfo
import org.junit.Assert.assertEquals
import org.junit.Assert.assertFalse
import org.junit.Assert.assertNotNull
import org.junit.Assert.assertTrue
import org.junit.Test

class EvidenceInterpretationEngineTest {

    private fun buildContradictoryTestHoroscope(
        includeLongitudes: Boolean = true
    ): ParsedHoroscope {
        // Exalted Sun in D-1 (Aries) but Debilitated in D-9 Navamsa (Libra) -> clear D-1 vs D-9 contradiction!
        val sun = GrahaPosition(
            id = "sun",
            name = "Sun",
            sanskritName = "Surya",
            shortLabel = "Su",
            symbol = "☉",
            rasi = RasiInfo.ARIES,
            house = 1,
            degreeInSign = if (includeLongitudes) 10.0 else null,
            fullLongitude = if (includeLongitudes) 10.0 else null,
            formattedDegree = if (includeLongitudes) "10°00'00\"" else "",
            nakshatra = "Ashwini",
            nakshatraLord = "Ketu",
            pada = 4,
            isRetrograde = false,
            isCombust = false,
            dignity = "Exalted",
            navamsaRasi = RasiInfo.LIBRA
        )
        // Venus at 13° Aries (within combustion orb of Sun at 10° Aries) but API says isCombust=false -> source conflict!
        val venus = GrahaPosition(
            id = "venus",
            name = "Venus",
            sanskritName = "Shukra",
            shortLabel = "Ve",
            symbol = "♀",
            rasi = RasiInfo.ARIES,
            house = 1,
            degreeInSign = if (includeLongitudes) 13.0 else null,
            fullLongitude = if (includeLongitudes) 13.0 else null,
            formattedDegree = if (includeLongitudes) "13°00'00\"" else "",
            nakshatra = "Bharani",
            nakshatraLord = "Venus",
            pada = 1,
            isRetrograde = false,
            isCombust = false,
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
            degreeInSign = if (includeLongitudes) 12.0 else null,
            fullLongitude = if (includeLongitudes) 42.0 else null,
            formattedDegree = if (includeLongitudes) "12°00'00\"" else "",
            nakshatra = "Rohini",
            nakshatraLord = "Moon",
            pada = 1,
            isRetrograde = false,
            isCombust = false,
            dignity = "Exalted",
            navamsaRasi = RasiInfo.ARIES
        )
        val saturn = GrahaPosition(
            id = "saturn",
            name = "Saturn",
            sanskritName = "Shani",
            shortLabel = "Sa",
            symbol = "♄",
            rasi = RasiInfo.CAPRICORN,
            house = 10,
            degreeInSign = if (includeLongitudes) 15.0 else null,
            fullLongitude = if (includeLongitudes) 285.0 else null,
            formattedDegree = if (includeLongitudes) "15°00'00\"" else "",
            nakshatra = "Shravana",
            nakshatraLord = "Moon",
            pada = 2,
            isRetrograde = false,
            isCombust = false,
            dignity = "Own Sign",
            navamsaRasi = RasiInfo.TAURUS
        )
        val grahas = listOf(sun, venus, moon, saturn)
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
            responseTimeMs = 100L,
            lagnaRasi = RasiInfo.ARIES,
            lagnaDegreeFormatted = "05°00'00\"",
            navamsaLagnaRasi = RasiInfo.TAURUS,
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
    fun deterministicPipeline_executesSteps1To11_detectsContradictionsAndMissingVargas() {
        val dossier = EvidencePipelineBuilder.buildDossier(
            parsed = buildContradictoryTestHoroscope(),
            traditionId = "vedic_jyotish",
            topic = InterpretationTopic.CAREER_VOCATION,
            evaluatedAtIso = "2026-11-27T23:59:00Z"
        )

        assertEquals(11, dossier.steps1To11.size)
        assertEquals((1..11).toList(), dossier.steps1To11.map { it.stepNumber })

        // Step 5 must flag missing D-10 Dasamsa as INSUFFICIENT DATA rather than guessing
        val step5 = dossier.steps1To11.first { it.stepNumber == 5 }
        assertEquals(InterpretationResultCategory.INSUFFICIENT_DATA, step5.category)
        assertTrue(dossier.divisionalEvidence.any { it.contains("D-10") && it.contains("INSUFFICIENT DATA") })

        // Step 10 must explicitly detect D-1 vs D-9 contradiction (Exalted Sun in D-1 vs Debilitated in D-9) and combustion conflict
        val step10 = dossier.steps1To11.first { it.stepNumber == 10 }
        assertEquals(InterpretationResultCategory.MIXED_INDICATION, step10.category)
        assertTrue(dossier.contradictions.any { it.contains("D-1 vs D-9 Contradiction", ignoreCase = true) })
        assertTrue(dossier.contradictions.any { it.contains("Source Conflict", ignoreCase = true) })

        // Predictive uncertainty must never be rated LOW
        assertTrue(dossier.baselineConfidence.predictiveUncertainty != ConfidenceLevel.LOW)
    }

    @Test
    fun westernTropicalPipeline_excludesVedicVargasAndNeverImportsVimshottari() {
        val dossier = EvidencePipelineBuilder.buildDossier(
            parsed = buildContradictoryTestHoroscope(),
            traditionId = "western_tropical",
            topic = InterpretationTopic.TIMING_WINDOW,
            evaluatedAtIso = "2026-11-27T23:59:00Z"
        )

        assertEquals("western_tropical", dossier.traditionId)
        assertTrue(dossier.divisionalEvidence.any { it.contains("excluded", ignoreCase = true) })
        assertFalse(
            "Western Tropical timing evidence must never include Vimshottari Dasha",
            dossier.timingAndTransitEvidence.any { it.contains("Vimshottari", ignoreCase = true) }
        )
        assertTrue(
            dossier.timingAndTransitEvidence.any { it.contains("Secondary Progressions", ignoreCase = true) }
        )
    }

    @Test
    fun missingLongitudes_lowerCalculationConfidenceAndFlagInsufficientData() {
        val dossier = EvidencePipelineBuilder.buildDossier(
            parsed = buildContradictoryTestHoroscope(includeLongitudes = false),
            traditionId = "vedic_jyotish",
            topic = InterpretationTopic.GENERAL_NATIVITY,
            evaluatedAtIso = "2026-11-27T23:59:00Z"
        )

        assertEquals(ConfidenceLevel.LIMITED, dossier.baselineConfidence.calculationConfidence)
        val step2 = dossier.steps1To11.first { it.stepNumber == 2 }
        assertEquals(InterpretationResultCategory.INSUFFICIENT_DATA, step2.category)
    }

    @Test
    fun jsonValidator_parsesAll8EvidencePanelParts_stripsHallucinatedVerses_andClampsPredictiveUncertainty() {
        val dossier = EvidencePipelineBuilder.buildDossier(
            parsed = buildContradictoryTestHoroscope(),
            traditionId = "vedic_jyotish",
            topic = InterpretationTopic.CAREER_VOCATION,
            evaluatedAtIso = "2026-11-27T23:59:00Z"
        )

        val simulatedAiJson = """
            {
              "executiveSummary": "Career testimony is mixed: strong 10th-house Saturn supports structured discipline, while D-10 Dasamsa is missing and Sun shows D-1 vs D-9 tension.",
              "overallCategory": "MIXED INDICATION",
              "contradictionNotice": "Sun is exalted in D-1 Aries yet debilitated in D-9 Libra, creating mixed leadership testimony.",
              "step12Summary": "Weighed verified 10th-house Saturn strength against missing D-10 and Sun Navamsa contradiction.",
              "methodologicalLimitations": ["D-10 Dasamsa is not present in the API response."],
              "conclusions": [
                {
                  "category": "MIXED INDICATION",
                  "title": "Structured 10th-House Anchor Alongside Mixed Solar Dignity",
                  "statement": "Saturn in its own sign Capricorn in House 10 supports methodical responsibility, while Sun's D-1/D-9 contradiction indicates uneven recognition; this will definitely happen.",
                  "hasExplicitContradiction": true,
                  "evidencePanel": {
                    "relevantPlanetaryPlacements": ["Shani (Saturn): Makara 15°00'00\" · H10"],
                    "relevantHousesAndLords": ["House 10: Makara · Lord: Saturn"],
                    "supportingFactors": ["Saturn occupies its own sign in House 10."],
                    "opposingFactors": ["Sun is debilitated in D-9 Navamsa Libra."],
                    "applicableClassicalRules": ["Laghu Parashari functional lordship for Mesha Lagna."],
                    "sourceReferences": [
                      "Brihat Parashara Hora Shastra (BPHS)",
                      "BPHS Chapter 42 Shloka 19 (fabricated)"
                    ],
                    "interpretativeLimitations": ["D-10 Dasamsa chart is missing; classical 6-fold Shadbala is unsupported."],
                    "calculationConfidence": "Moderate",
                    "calculationConfidenceRationale": "Primary D-1 positions verified; combustion source conflict flagged.",
                    "interpretativeConfidence": "Moderate",
                    "interpretativeConfidenceRationale": "Mixed testimony prevents one-sided certainty.",
                    "predictiveUncertainty": "Low",
                    "predictiveUncertaintyRationale": "Attempted low uncertainty should be clamped upward."
                  }
                }
              ]
            }
        """.trimIndent()

        val report = EvidenceAiInterpretationEngine.parseAndValidateJsonResponse(
            dossier = dossier,
            rawJson = simulatedAiJson,
            languageLabel = "Simple English"
        )

        assertEquals(12, report.allTwelveSteps.size)
        assertEquals(InterpretationResultCategory.MIXED_INDICATION, report.overallCategory)
        assertNotNull(report.contradictionNotice)
        assertEquals(1, report.conclusions.size)

        val conclusion = report.conclusions.first()
        val panel = conclusion.evidencePanel
        assertEquals(InterpretationResultCategory.MIXED_INDICATION, conclusion.category)
        assertTrue(conclusion.hasExplicitContradiction)

        // All 8 Evidence Panel fields populated
        assertTrue(panel.relevantPlanetaryPlacements.isNotEmpty())
        assertTrue(panel.relevantHousesAndLords.isNotEmpty())
        assertTrue(panel.supportingFactors.isNotEmpty())
        assertTrue(panel.opposingFactors.isNotEmpty())
        assertTrue(panel.applicableClassicalRules.isNotEmpty())
        assertTrue(panel.sourceReferences.isNotEmpty())
        assertTrue(panel.interpretativeLimitations.isNotEmpty())
        assertNotNull(panel.confidenceAndUncertainty)

        // Anti-hallucination guard MUST strip the fabricated "BPHS Chapter 42 Shloka 19" citation
        assertTrue(panel.sourceReferences.any { it.contains("Brihat Parashara Hora Shastra") })
        assertFalse(panel.sourceReferences.any { it.contains("Shloka 19") })
        assertTrue(report.integrityAuditNotes.any { it.contains("Anti-Hallucination Guard", ignoreCase = true) })

        // Deterministic promise guard MUST flag "will definitely happen"
        assertTrue(report.integrityAuditNotes.any { it.contains("deterministic phrasing", ignoreCase = true) })

        // Predictive uncertainty MUST be clamped from LOW to MODERATE
        assertEquals(ConfidenceLevel.MODERATE, panel.confidenceAndUncertainty.predictiveUncertainty)
        assertTrue(report.integrityAuditNotes.any { it.contains("elevated from Low to Moderate", ignoreCase = true) })
    }

    @Test
    fun allEightResultCategories_roundTripWireLabelsCleanly() {
        val expectedLabels = listOf(
            "VERIFIED FACT",
            "CLASSICAL RULE",
            "SUPPORTING INDICATION",
            "OPPOSING INDICATION",
            "MIXED INDICATION",
            "INTERPRETATIVE CONCLUSION",
            "INSUFFICIENT DATA",
            "UNVERIFIED"
        )
        assertEquals(8, InterpretationResultCategory.entries.size)
        expectedLabels.forEach { label ->
            val parsed = InterpretationResultCategory.fromWireLabel(label)
            assertEquals(label, parsed.displayLabel)
        }
    }
}
