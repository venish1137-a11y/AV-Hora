package com.example

import com.example.data.interpretation.EvidencePipelineBuilder
import com.example.data.interpretation.InterpretationTopic
import com.example.data.library.ClassicalBookId
import com.example.data.library.ClassicalKnowledgeLibrary
import com.example.data.library.RuleConditionStatus
import com.example.data.library.TextualAuthorityType
import com.example.data.model.DashaPeriod
import com.example.data.model.GrahaPosition
import com.example.data.model.HoroscopeRequest
import com.example.data.model.PanchangaSummary
import com.example.data.model.ParsedHoroscope
import com.example.data.model.RasiInfo
import org.junit.Assert.assertEquals
import org.junit.Assert.assertFalse
import org.junit.Assert.assertNotNull
import org.junit.Assert.assertNull
import org.junit.Assert.assertTrue
import org.junit.Test

class ClassicalKnowledgeLibraryTest {

    private fun buildSampleChart(): ParsedHoroscope {
        // Exalted Sun in D-1 (Aries) but Debilitated in D-9 Navamsa (Libra) -> clear Step 6 exception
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
            navamsaRasi = RasiInfo.LIBRA
        )
        // Venus within combustion orb of Sun (3° away) while API flag is false -> Step 6 source conflict
        val venus = GrahaPosition(
            id = "venus",
            name = "Venus",
            sanskritName = "Shukra",
            shortLabel = "Ve",
            symbol = "♀",
            rasi = RasiInfo.ARIES,
            house = 1,
            degreeInSign = 13.0,
            fullLongitude = 13.0,
            formattedDegree = "13°00'00\"",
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
            degreeInSign = 12.0,
            fullLongitude = 42.0,
            formattedDegree = "12°00'00\"",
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
            degreeInSign = 15.0,
            fullLongitude = 285.0,
            formattedDegree = "15°00'00\"",
            nakshatra = "Shravana",
            nakshatraLord = "Moon",
            pada = 2,
            isRetrograde = true,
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
            responseTimeMs = 95L,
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
                    lord = "Saturn",
                    startDate = "2018-01-01",
                    endDate = "2037-01-01",
                    durationYears = "19",
                    isCurrent = true
                )
            ),
            dynamicSections = emptyList(),
            divisionalCharts = emptyList()
        )
    }

    @Test
    fun prioritizedSixBooks_areOrderedCorrectly_andBrihatJatakaHonestyEnforced() {
        val summaries = ClassicalKnowledgeLibrary.getBookSummaries()
        assertEquals(6, summaries.size)
        assertEquals(
            listOf(
                ClassicalBookId.PHALADEEPIKA,
                ClassicalBookId.BRIHAT_PARASHARA_HORA_SHASTRA,
                ClassicalBookId.BRIHAT_JATAKA,
                ClassicalBookId.SARAVALI,
                ClassicalBookId.JATAKA_PARIJATA,
                ClassicalBookId.UTTARA_KALAMRITA
            ),
            summaries.map { it.bookId }
        )

        // Brihat Jataka must have ZERO fabricated records and an explicit unavailability notice
        val brihatJataka = summaries.first { it.bookId == ClassicalBookId.BRIHAT_JATAKA }
        assertFalse(brihatJataka.hasPrimarySourceLoaded)
        assertEquals(0, brihatJataka.recordCount)
        assertNotNull(brihatJataka.unavailabilityNotice)
        assertTrue(brihatJataka.unavailabilityNotice!!.contains("Brihat Jataka"))
        assertTrue(brihatJataka.unavailabilityNotice!!.contains("Laghu Jataka"))
        assertTrue(ClassicalKnowledgeLibrary.search(bookFilter = ClassicalBookId.BRIHAT_JATAKA).isEmpty())

        // The other 5 prioritized texts must all be indexed with real records
        summaries.filter { it.bookId != ClassicalBookId.BRIHAT_JATAKA }.forEach { s ->
            assertTrue("${s.bookId} should have indexed local records", s.hasPrimarySourceLoaded)
            assertTrue("${s.bookId} record count should be > 0", s.recordCount > 0)
        }
    }

    @Test
    fun zeroFabricatedBibliographicMetadata_andStrictAuthoritySeparation() {
        val all = ClassicalKnowledgeLibrary.allRecords()
        assertTrue("Library should index bundled records across 5 priority works", all.size >= 25)

        all.forEach { rec ->
            // Must never invent print edition, translator, or page numbers when absent in local corpora
            assertNull("Edition must not be invented for ${rec.citationId}", rec.edition)
            assertNull("Translator must not be invented for ${rec.citationId}", rec.translator)
            assertNull("Page number must not be invented for ${rec.citationId}", rec.pageNumber)
            assertTrue("Source provenance must be non-blank for ${rec.citationId}", rec.sourceProvenance.isNotBlank())
            assertEquals(TextualAuthorityType.TRADITIONAL_TEXTUAL_EXTRACT, rec.authorityType)
            assertFalse("Modern commentary note should be separated from literal meaning", rec.modernCommentary.isNullOrBlank())
        }
    }

    @Test
    fun devanagariAndIastExtractor_separatesScriptsWithoutModification() {
        val sample = """
            मेषवृषभमिथुनकर्कटसिंहकन्यातुलावृश्चिकधनुर्मकरकुम्भमीनाः।
            IAST: Meṣa-Vṛṣabha-Mithuna-Karkaṭa-Siṃha-Kanyā-Tulā
        """.trimIndent()

        val (dev, iast) = ClassicalKnowledgeLibrary.extractDevanagariAndIast(sample)
        assertEquals("मेषवृषभमिथुनकर्कटसिंहकन्यातुलावृश्चिकधनुर्मकरकुम्भमीनाः।", dev)
        assertEquals("Meṣa-Vṛṣabha-Mithuna-Karkaṭa-Siṃha-Kanyā-Tulā", iast)
    }

    @Test
    fun searchAndCitationLookup_returnAccurateResults() {
        val firstPd = ClassicalKnowledgeLibrary.getByCitationId("CIT-PD-01")
        assertNotNull(firstPd)
        assertEquals(ClassicalBookId.PHALADEEPIKA, firstPd!!.bookId)

        val byIdSearch = ClassicalKnowledgeLibrary.search(query = "CIT-PD-01")
        assertEquals(1, byIdSearch.size)
        assertEquals("CIT-PD-01", byIdSearch.first().citationId)

        val bphsOnly = ClassicalKnowledgeLibrary.search(bookFilter = ClassicalBookId.BRIHAT_PARASHARA_HORA_SHASTRA)
        assertTrue(bphsOnly.isNotEmpty())
        assertTrue(bphsOnly.all { it.bookId == ClassicalBookId.BRIHAT_PARASHARA_HORA_SHASTRA })

        val careerFiltered = ClassicalKnowledgeLibrary.search(topicFilter = InterpretationTopic.CAREER_VOCATION)
        assertTrue(careerFiltered.isNotEmpty())
        assertTrue(careerFiltered.all { InterpretationTopic.CAREER_VOCATION in it.linkedTopics })
    }

    @Test
    fun sixStepChartApplicationProtocol_populatesAllSixSteps_andDetectsExceptions() {
        val chart = buildSampleChart()
        val sampleRecord = ClassicalKnowledgeLibrary.allRecords().first()
        val report = ClassicalKnowledgeLibrary.applyVerseToChart(sampleRecord, chart)

        // Step 1: Original verse / availability notice
        assertTrue(report.step1AvailabilityNotice.isNotBlank())
        // Step 2: Literal meaning + distinct modern commentary note
        assertTrue(report.step2LiteralMeaning.isNotBlank())
        assertTrue(report.step2ModernCommentaryNote.isNotBlank())
        // Step 3: Astrological principle
        assertTrue(report.step3AstrologicalPrinciple.contains(sampleRecord.bookTitle))
        // Step 4: Relevant verified birth-chart factors
        assertTrue(report.step4RelevantBirthChartFactors.any { it.contains("Sidereal Lagna", ignoreCase = true) })
        // Step 5: Condition evaluation explanation
        assertTrue(report.step5CompleteConditionsExplanation.isNotBlank())
        // Step 6: Empirical exceptions detected against the sample chart
        assertTrue(
            "Step 6 must catch D-1 vs D-9 Navamsa contradiction on Sun",
            report.step6ExceptionsAndContradictions.any { it.contains("Navamsa (D-9) Contradiction", ignoreCase = true) }
        )
        assertTrue(
            "Step 6 must catch API combustion flag vs solar angle conflict on Venus",
            report.step6ExceptionsAndContradictions.any { it.contains("Source Data Conflict", ignoreCase = true) }
        )
        assertTrue(
            "Step 6 must note retrograde nuance on Saturn",
            report.step6ExceptionsAndContradictions.any { it.contains("Retrograde (Vakri)", ignoreCase = true) }
        )
    }

    @Test
    fun unsupportedMetricRule_neverClaimsCompleteSatisfied() {
        val chart = buildSampleChart()
        val shadbalaOrBhavaRecord = ClassicalKnowledgeLibrary.allRecords()
            .firstOrNull { it.requiresUnsupportedMetrics.isNotEmpty() }
        assertNotNull("Expected at least one classical rule referencing Shadbala/Bhavabala/Ayurdaya/Gochara", shadbalaOrBhavaRecord)

        val report = ClassicalKnowledgeLibrary.applyVerseToChart(shadbalaOrBhavaRecord!!, chart)
        assertFalse(
            "Rule requiring unsupported metrics must never report COMPLETE_SATISFIED",
            report.step5ConditionStatus == RuleConditionStatus.COMPLETE_SATISFIED
        )
        assertTrue(
            report.step6ExceptionsAndContradictions.any { it.contains("Calculation Boundary Exception", ignoreCase = true) }
        )
    }

    @Test
    fun phase6EvidencePipeline_embedsRealPhase7CitationIds() {
        val chart = buildSampleChart()
        val dossier = EvidencePipelineBuilder.buildDossier(
            parsed = chart,
            traditionId = "vedic_jyotish",
            topic = InterpretationTopic.CAREER_VOCATION,
            evaluatedAtIso = "2026-11-27T23:59:00Z"
        )

        val citationRegex = Regex("""\[CIT-[A-Z]+-\d+\]""")
        val matchedRules = dossier.applicableClassicalRules.filter { citationRegex.containsMatchIn(it) }
        val matchedSources = dossier.allowedSourceReferences.filter { citationRegex.containsMatchIn(it) }

        assertTrue("Phase 6 Step 11 must cite Phase 7 classical library IDs", matchedRules.isNotEmpty())
        assertTrue("Phase 6 allowedSourceReferences must whitelist Phase 7 citation labels", matchedSources.isNotEmpty())

        // Every cited ID in Phase 6 must resolve to a real record in ClassicalKnowledgeLibrary
        val idRegex = Regex("""CIT-[A-Z]+-\d+""")
        matchedSources.forEach { label ->
            val id = idRegex.find(label)?.value
            assertNotNull(id)
            assertNotNull("Citation $id must resolve in Phase 7 library", ClassicalKnowledgeLibrary.getByCitationId(id!!))
        }
    }
}
