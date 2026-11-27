package com.example

import android.content.Context
import android.graphics.Canvas
import androidx.room.Room
import androidx.test.core.app.ApplicationProvider
import com.example.data.local.AppDatabase
import com.example.data.local.BirthChartProfileEntity
import com.example.data.local.SavedHoroscopeEntity
import com.example.data.model.BphsCanonicalCorpus
import com.example.data.model.BrihatSamhitaCanonicalCorpus
import com.example.data.model.DecaGranthasCanonicalCorpus
import com.example.data.model.HoraSaraCanonicalCorpus
import com.example.data.model.HoroscopeRequest
import com.example.data.model.JatakaParijataCanonicalCorpus
import com.example.data.model.JatakaTattvaCanonicalCorpus
import com.example.data.model.PhaladeepikaCanonicalCorpus
import com.example.data.model.RasiInfo
import com.example.data.model.SaravaliCanonicalCorpus
import com.example.data.model.SarvarthaChintamaniCanonicalCorpus
import com.example.data.model.ShastraChartMatchEvaluator
import com.example.data.model.UttaraKalamritaCanonicalCorpus
import com.example.data.model.VedicShastraEngine
import com.example.data.network.HoroscopeResponseParser
import com.example.data.network.JagannathaHoraApi
import com.example.data.repository.HoroscopeRepository
import com.example.ui.components.collectAllBookmarkedShlokas
import com.example.data.model.ShastraRuleAndPredictionEngine
import com.example.ui.viewmodel.AiPreferredLanguage
import com.example.ui.viewmodel.AppDestination
import com.example.ui.viewmodel.HoroscopeUiState
import com.example.ui.viewmodel.PartnerSynastryUiState
import com.example.data.model.DeepGlobalShastraEngine
import com.example.data.model.DeterministicLayerOneSynthesizer
import com.example.data.model.GlobalAstrologySuiteEngine
import com.example.data.model.SpecialistPhaseOneEngine
import com.example.data.model.SpecialistPhaseTwoEngine
import com.example.data.model.SpecialistPhaseThreeEngine
import com.example.util.CompleteAstrologyGuidePdfExporter
import com.example.util.CompleteAstrologyPdfContent
import com.example.util.LifeInsightsReadableFormatter
import com.example.util.PdfPageSink
import kotlinx.coroutines.flow.first
import kotlinx.coroutines.runBlocking
import org.junit.Assert.assertEquals
import org.junit.Assert.assertFalse
import org.junit.Assert.assertTrue
import org.junit.Test
import org.junit.runner.RunWith
import org.robolectric.RobolectricTestRunner
import org.robolectric.annotation.Config
import org.robolectric.annotation.GraphicsMode

@RunWith(RobolectricTestRunner::class)
@Config(sdk = [36])
class ExampleRobolectricTest {

    @Test
    fun `read string from context`() {
        val context = ApplicationProvider.getApplicationContext<Context>()
        val appName = context.getString(R.string.app_name)
        assertEquals("Jagannatha Hora", appName)
    }

    @Test
    fun `parser extracts planets navamsa and dashas from json`() {
        val sampleJson = """
            {
              "ascendant": {
                "sign": "Sagittarius",
                "longitude": 254.25
              },
              "planets": {
                "Sun": { "longitude": 256.45, "retrograde": false },
                "Moon": { "longitude": 320.10, "retrograde": false },
                "Mars": { "longitude": 225.80, "retrograde": false },
                "Mercury": { "longitude": 270.30, "retrograde": false },
                "Jupiter": { "longitude": 75.15, "retrograde": false },
                "Venus": { "longitude": 295.40, "retrograde": false },
                "Saturn": { "longitude": 261.20, "retrograde": false },
                "Rahu": { "longitude": 292.50, "retrograde": true }
              },
              "panchanga": {
                "tithi": "Shukla Chaturthi",
                "vara": "Monday"
              }
            }
        """.trimIndent()

        val parsed = HoroscopeResponseParser.parse(
            request = HoroscopeRequest(),
            rawJson = sampleJson,
            httpStatusCode = 200,
            responseTimeMs = 120L
        )

        assertEquals(RasiInfo.SAGITTARIUS, parsed.lagnaRasi)
        val sun = parsed.grahas.first { it.id == "sun" }
        assertEquals(RasiInfo.SAGITTARIUS, sun.rasi)
        assertEquals(1, sun.house)

        val ketu = parsed.grahas.first { it.id == "ketu" }
        assertEquals(RasiInfo.CANCER, ketu.rasi)
        assertTrue(parsed.dashas.isNotEmpty())
        assertTrue(parsed.divisionalCharts.size >= 16)
        assertTrue(parsed.divisionalCharts.any { it.code == "D-1" })
        assertTrue(parsed.divisionalCharts.any { it.code == "D-9" })
        assertTrue(parsed.divisionalCharts.any { it.code == "Chandra" })
        assertTrue(parsed.divisionalCharts.any { it.code == "Surya" })

        val shastra = VedicShastraEngine.analyzeHoroscope(parsed)
        assertEquals(7, shastra.jaiminiPoints.charaKarakas.size)
        assertEquals(337, shastra.ashtakavarga.totalBindus)
        assertEquals(12, shastra.ashtakavarga.houseBindus.size)
        assertTrue(shastra.classicalYogas.isNotEmpty())
        val antardashas = VedicShastraEngine.computeAntardashas(parsed.dashas.first())
        assertEquals(9, antardashas.size)
    }

    @Test
    fun `kuja dosha is gated strictly to houses 1 2 4 7 8 12`() {
        val marsHouse3Json = """
            {
              "ascendant": { "sign": "Aries", "longitude": 10.0 },
              "planets": {
                "Sun": { "longitude": 40.0, "retrograde": false },
                "Moon": { "longitude": 70.0, "retrograde": false },
                "Mars": { "longitude": 75.0, "retrograde": false },
                "Mercury": { "longitude": 105.0, "retrograde": false },
                "Jupiter": { "longitude": 135.0, "retrograde": false },
                "Venus": { "longitude": 165.0, "retrograde": false },
                "Saturn": { "longitude": 285.0, "retrograde": false },
                "Rahu": { "longitude": 310.0, "retrograde": true },
                "Ketu": { "longitude": 130.0, "retrograde": true }
              },
              "panchanga": { "tithi": "Shukla Dwitiya", "vara": "Sunday", "nakshatra": "Ardra" }
            }
        """.trimIndent()

        val marsHouse7Json = """
            {
              "ascendant": { "sign": "Aries", "longitude": 10.0 },
              "planets": {
                "Sun": { "longitude": 40.0, "retrograde": false },
                "Moon": { "longitude": 70.0, "retrograde": false },
                "Mars": { "longitude": 195.0, "retrograde": false },
                "Mercury": { "longitude": 105.0, "retrograde": false },
                "Jupiter": { "longitude": 135.0, "retrograde": false },
                "Venus": { "longitude": 165.0, "retrograde": false },
                "Saturn": { "longitude": 285.0, "retrograde": false },
                "Rahu": { "longitude": 310.0, "retrograde": true },
                "Ketu": { "longitude": 130.0, "retrograde": true }
              },
              "panchanga": { "tithi": "Shukla Dwitiya", "vara": "Sunday", "nakshatra": "Ardra" }
            }
        """.trimIndent()

        val house3Chart = HoroscopeResponseParser.parse(HoroscopeRequest(), marsHouse3Json, 200, 10L)
        val house3Yogas = VedicShastraEngine.analyzeHoroscope(house3Chart).classicalYogas
        assertFalse(house3Yogas.any {
            it.name.contains("Kuja Dosha", ignoreCase = true) || it.name.contains("Manglik", ignoreCase = true)
        })

        val house7Chart = HoroscopeResponseParser.parse(HoroscopeRequest(), marsHouse7Json, 200, 10L)
        val house7Yogas = VedicShastraEngine.analyzeHoroscope(house7Chart).classicalYogas
        assertTrue(house7Yogas.any {
            it.isDosha && (it.name.contains("Kuja Dosha", ignoreCase = true) || it.name.contains("Manglik", ignoreCase = true))
        })
    }

    @Test
    fun `shastra chart evaluator strictly excludes non-matching rules across all 10 corpora`() {
        // Taurus Lagna (38.0°): Moon in H12 Aries Bharani (idx 1), Jupiter in H2, Sun+Venus in H3 (22° apart),
        // Mars+Ketu in H6 (14° apart), Mercury+Saturn in H8 (16° apart), Moon+Rahu in H12 (12° apart).
        // Zero Kendra planets, zero debilitations, zero 3-planet conjunctions, zero planetary wars, Mars in H6.
        val cleanChartJson = """
            {
              "ascendant": { "sign": "Taurus", "longitude": 38.0 },
              "planets": {
                "Sun": { "longitude": 94.0, "retrograde": false },
                "Moon": { "longitude": 14.0, "retrograde": false },
                "Mars": { "longitude": 192.0, "retrograde": false },
                "Mercury": { "longitude": 246.0, "retrograde": false },
                "Jupiter": { "longitude": 72.0, "retrograde": false },
                "Venus": { "longitude": 116.0, "retrograde": false },
                "Saturn": { "longitude": 262.0, "retrograde": false },
                "Rahu": { "longitude": 26.0, "retrograde": true },
                "Ketu": { "longitude": 206.0, "retrograde": true }
              },
              "panchanga": { "tithi": "Shukla Tritiya", "vara": "Wednesday", "nakshatra": "Bharani" }
            }
        """.trimIndent()

        val chart = HoroscopeResponseParser.parse(HoroscopeRequest(), cleanChartJson, 200, 10L)

        // Mutually exclusive Nakshatra range rules
        val earlyStar = ShastraChartMatchEvaluator.evaluate("KVS_ASHWINI_TO_MAGHA", parsed = chart)
        val lateStar = ShastraChartMatchEvaluator.evaluate("KVS_PHALGUNI_TO_REVATI", parsed = chart)
        assertTrue(earlyStar.isMatched)
        assertFalse(lateStar.isMatched)

        // Planetary war, 3-planet conjunction, and Pancha Mahapurusha/Raja Yoga must NOT match
        assertFalse(ShastraChartMatchEvaluator.evaluate("BS_GRAHA_YUDDHA", parsed = chart).isMatched)
        assertFalse(ShastraChartMatchEvaluator.evaluate("SV_TRIGRAHA_YUTI", parsed = chart).isMatched)
        assertFalse(ShastraChartMatchEvaluator.evaluate("RAJA_MAHAPURUSHA_YOGAS", parsed = chart).isMatched)

        // Verify all 10 canonical corpora filter down to a strict subset of matched verses
        val bphs = BphsCanonicalCorpus.getSeedVerses()
        val bphsMatched = bphs.count { ShastraChartMatchEvaluator.evaluate(it.chartRuleKey, it.verseReference, it.titleEnglish, chart).isMatched }
        assertTrue("Expected strict subset for BPHS, got $bphsMatched/${bphs.size}", bphsMatched in 1 until bphs.size)

        val bs = BrihatSamhitaCanonicalCorpus.getSeedVerses()
        val bsMatched = bs.count { ShastraChartMatchEvaluator.evaluate(it.chartRuleKey, it.verseReference, it.titleEnglish, chart).isMatched }
        assertTrue("Expected strict subset for Brihat Samhita, got $bsMatched/${bs.size}", bsMatched in 1 until bs.size)

        val pd = PhaladeepikaCanonicalCorpus.getSeedVerses()
        val pdMatched = pd.count { ShastraChartMatchEvaluator.evaluate(it.chartRuleKey, it.verseReference, it.titleEnglish, chart).isMatched }
        assertTrue("Expected strict subset for Phaladeepika, got $pdMatched/${pd.size}", pdMatched in 1 until pd.size)

        val sv = SaravaliCanonicalCorpus.getSeedVerses()
        val svMatched = sv.count { ShastraChartMatchEvaluator.evaluate(it.chartRuleKey, it.verseReference, it.titleEnglish, chart).isMatched }
        assertTrue("Expected strict subset for Saravali, got $svMatched/${sv.size}", svMatched in 1 until sv.size)

        val jp = JatakaParijataCanonicalCorpus.getSeedVerses()
        val jpMatched = jp.count { ShastraChartMatchEvaluator.evaluate(it.chartRuleKey, it.verseReference, it.titleEnglish, chart).isMatched }
        assertTrue("Expected strict subset for Jataka Parijata, got $jpMatched/${jp.size}", jpMatched in 1 until jp.size)

        val sc = SarvarthaChintamaniCanonicalCorpus.getSeedVerses()
        val scMatched = sc.count { ShastraChartMatchEvaluator.evaluate(it.chartRuleKey, it.verseReference, it.titleEnglish, chart).isMatched }
        assertTrue("Expected strict subset for Sarvartha Chintamani, got $scMatched/${sc.size}", scMatched in 1 until sc.size)

        val uk = UttaraKalamritaCanonicalCorpus.getSeedVerses()
        val ukMatched = uk.count { ShastraChartMatchEvaluator.evaluate(it.chartRuleKey, it.verseReference, it.titleEnglish, chart).isMatched }
        assertTrue("Expected strict subset for Uttara Kalamrita, got $ukMatched/${uk.size}", ukMatched in 1 until uk.size)

        val jt = JatakaTattvaCanonicalCorpus.getSeedVerses()
        val jtMatched = jt.count { ShastraChartMatchEvaluator.evaluate(it.chartRuleKey, it.verseReference, it.titleEnglish, chart).isMatched }
        assertTrue("Expected strict subset for Jataka Tattva, got $jtMatched/${jt.size}", jtMatched in 1 until jt.size)

        val hs = HoraSaraCanonicalCorpus.getSeedVerses()
        val hsMatched = hs.count { ShastraChartMatchEvaluator.evaluate(it.chartRuleKey, it.verseReference, it.titleEnglish, chart).isMatched }
        assertTrue("Expected strict subset for Hora Sara, got $hsMatched/${hs.size}", hsMatched in 1 until hs.size)

        val deca = DecaGranthasCanonicalCorpus.getSeedVerses()
        val decaMatched = deca.count { ShastraChartMatchEvaluator.evaluate(it.chartRuleKey, it.verseReference, it.titleEnglish, chart).isMatched }
        assertTrue("Expected strict subset for Deca Granthas, got $decaMatched/${deca.size}", decaMatched in 1 until deca.size)
    }

    @Test
    fun `calculator-first state AwaitingBirthInput is part of HoroscopeUiState`() {
        val state: HoroscopeUiState = HoroscopeUiState.AwaitingBirthInput
        assertTrue(state is HoroscopeUiState.AwaitingBirthInput)
    }

    @Test
    fun `clearAllOfflineChartData wipes profiles and snapshots while preserving shastra verses`() = runBlocking {
        val context = ApplicationProvider.getApplicationContext<Context>()
        val db = Room.inMemoryDatabaseBuilder(context, AppDatabase::class.java)
            .allowMainThreadQueries()
            .build()
        try {
            val dao = db.horoscopeDao()
            dao.insertBphsVerses(BphsCanonicalCorpus.getSeedVerses())
            dao.insertBirthProfile(
                BirthChartProfileEntity(
                    name = "Test Profile",
                    date = "1995-03-15",
                    time = "08:00:00",
                    latitude = 12.9716,
                    longitude = 77.5946,
                    timezone = 5.5,
                    place = "Bengaluru"
                )
            )
            dao.insertHoroscope(
                SavedHoroscopeEntity(
                    title = "Test Snapshot",
                    date = "1995-03-15",
                    time = "08:00:00",
                    latitude = 12.9716,
                    longitude = 77.5946,
                    timezone = 5.5,
                    place = "Bengaluru",
                    rawJsonResponse = "{}",
                    lagnaName = "Mesha",
                    moonRasiName = "Simha",
                    nakshatraName = "Magha",
                    httpStatusCode = 200,
                    responseTimeMs = 15L
                )
            )

            assertEquals(1, dao.getBirthProfilesCount())
            assertEquals(1, dao.getAllSavedHoroscopes().first().size)
            assertTrue(dao.getBphsVersesCount() > 0)

            dao.clearAllOfflineChartData()

            assertEquals(0, dao.getBirthProfilesCount())
            assertEquals(0, dao.getAllBirthProfiles().first().size)
            assertEquals(0, dao.getAllSavedHoroscopes().first().size)
            assertTrue(dao.getBphsVersesCount() > 0)
        } finally {
            db.close()
        }
    }

    @Test
    fun `ensureStarterProfilesSeeded populates all shastra tables without seeding sample profiles`() = runBlocking {
        val context = ApplicationProvider.getApplicationContext<Context>()
        val db = Room.inMemoryDatabaseBuilder(context, AppDatabase::class.java)
            .allowMainThreadQueries()
            .build()
        try {
            val dao = db.horoscopeDao()
            val repo = HoroscopeRepository(JagannathaHoraApi.create(), dao)

            repo.ensureStarterProfilesSeeded()

            // No sample birth profiles should ever be pre-seeded
            assertEquals(0, dao.getBirthProfilesCount())
            assertEquals(0, dao.getAllSavedHoroscopes().first().size)

            // All 10 Shastra tables should be populated with real auto-generated row IDs
            assertTrue(dao.getBphsVersesCount() > 0)
            assertTrue(dao.getBrihatSamhitaVersesCount() > 0)
            assertTrue(dao.getPhaladeepikaVersesCount() > 0)
            assertTrue(dao.getSaravaliVersesCount() > 0)
            assertTrue(dao.getJatakaParijataVersesCount() > 0)
            assertTrue(dao.getSarvarthaChintamaniVersesCount() > 0)
            assertTrue(dao.getUttaraKalamritaVersesCount() > 0)
            assertTrue(dao.getJatakaTattvaVersesCount() > 0)
            assertTrue(dao.getHoraSaraVersesCount() > 0)
            assertTrue(dao.getAllDecaShastraVerses().first().isNotEmpty())

            // Verify bookmarking a seeded Shastra verse persists cleanly in Room
            val firstVerse = dao.getAllBphsVerses().first().first()
            assertTrue(firstVerse.id > 0L)
            repo.toggleBphsVerseBookmark(firstVerse.id, true)
            val updatedBphs = dao.getAllBphsVerses().first()
            val updatedVerse = updatedBphs.first { it.id == firstVerse.id }
            assertTrue(updatedVerse.isBookmarked)

            // Verify unified Bookmarked Shlokas Vault aggregates saved verses across tables
            val decaFirst = dao.getAllDecaShastraVerses().first().first()
            repo.toggleDecaShastraVerseBookmark(decaFirst.id, true)
            val updatedDeca = dao.getAllDecaShastraVerses().first()
            val aggregated = collectAllBookmarkedShlokas(
                bphsVerses = updatedBphs,
                onToggleBphsBookmark = { _, _ -> },
                brihatSamhitaVerses = emptyList(),
                onToggleBrihatSamhitaBookmark = { _, _ -> },
                phaladeepikaVerses = emptyList(),
                onTogglePhaladeepikaBookmark = { _, _ -> },
                saravaliVerses = emptyList(),
                onToggleSaravaliBookmark = { _, _ -> },
                jatakaParijataVerses = emptyList(),
                onToggleJatakaParijataBookmark = { _, _ -> },
                sarvarthaChintamaniVerses = emptyList(),
                onToggleSarvarthaChintamaniBookmark = { _, _ -> },
                uttaraKalamritaVerses = emptyList(),
                onToggleUttaraKalamritaBookmark = { _, _ -> },
                jatakaTattvaVerses = emptyList(),
                onToggleJatakaTattvaBookmark = { _, _ -> },
                horaSaraVerses = emptyList(),
                onToggleHoraSaraBookmark = { _, _ -> },
                decaShastraVerses = updatedDeca,
                onToggleDecaShastraBookmark = { _, _ -> }
            )
            assertEquals(2, aggregated.size)
            assertTrue(aggregated.any { it.granthaCode == "BPHS" })
            assertTrue(aggregated.any { it.granthaCode == decaFirst.granthaCode })
        } finally {
            db.close()
        }
    }

    @Test
    fun `purushartha four pillars sum strictly to 337 SAV bindus and synastry state exists`() {
        val sampleJson = """
            {
              "ascendant": { "sign": "Leo", "longitude": 135.0 },
              "planets": {
                "Sun": { "longitude": 140.0, "retrograde": false },
                "Moon": { "longitude": 50.0, "retrograde": false },
                "Mars": { "longitude": 215.0, "retrograde": false },
                "Mercury": { "longitude": 152.0, "retrograde": false },
                "Jupiter": { "longitude": 255.0, "retrograde": false },
                "Venus": { "longitude": 175.0, "retrograde": false },
                "Saturn": { "longitude": 305.0, "retrograde": false },
                "Rahu": { "longitude": 10.0, "retrograde": true },
                "Ketu": { "longitude": 190.0, "retrograde": true }
              },
              "panchanga": { "tithi": "Shukla Dashami", "vara": "Thursday", "nakshatra": "Rohini" }
            }
        """.trimIndent()

        val parsed = HoroscopeResponseParser.parse(HoroscopeRequest(), sampleJson, 200, 10L)
        val sav = VedicShastraEngine.analyzeHoroscope(parsed).ashtakavarga
        assertEquals(337, sav.dharmaTotal + sav.arthaTotal + sav.kamaTotal + sav.mokshaTotal)
        assertEquals(PartnerSynastryUiState.Idle, PartnerSynastryUiState.Idle)
    }

    @Test
    fun `complete creative guide pdf renders complete multi-page document with all rules and chart-matched sources`() {
        val sampleJson = """
            {
              "ascendant": { "sign": "Leo", "longitude": 135.0 },
              "planets": {
                "Sun": { "longitude": 140.0, "retrograde": false },
                "Moon": { "longitude": 50.0, "retrograde": false },
                "Mars": { "longitude": 215.0, "retrograde": false },
                "Mercury": { "longitude": 152.0, "retrograde": false },
                "Jupiter": { "longitude": 255.0, "retrograde": false },
                "Venus": { "longitude": 175.0, "retrograde": false },
                "Saturn": { "longitude": 305.0, "retrograde": false },
                "Rahu": { "longitude": 10.0, "retrograde": true },
                "Ketu": { "longitude": 190.0, "retrograde": true }
              },
              "panchanga": { "tithi": "Shukla Dashami", "vara": "Thursday", "nakshatra": "Rohini" }
            }
        """.trimIndent()

        val parsed = HoroscopeResponseParser.parse(
            HoroscopeRequest(date = "1995-08-15", time = "09:30", place = "New Delhi"),
            sampleJson,
            200,
            10L
        )
        val shastra = VedicShastraEngine.analyzeHoroscope(parsed)
        val lpRule = ShastraRuleAndPredictionEngine.computeLaghuParashariRules(parsed.lagnaRasi)

        val rules = CompleteAstrologyPdfContent.buildMasterInterpretationRules(parsed, shastra, lpRule)
        assertEquals(12, rules.size)

        val matchedGroups = CompleteAstrologyPdfContent.collectChartMatchedShastraGroups(parsed)
        assertTrue("Expected matched Shastra Granthas for chart", matchedGroups.isNotEmpty())
        assertTrue(
            "Every matched verse must carry non-empty match reason and plain-English meaning",
            matchedGroups.all { g -> g.verses.all { it.matchReason.isNotBlank() && it.meaningEnglish.isNotBlank() } }
        )

        val bibliography = CompleteAstrologyPdfContent.buildMasterBibliography()
        assertTrue("Expected 35 Granthas + 4 engines in bibliography", bibliography.size >= 39)

        var startedPages = 0
        var finishedPages = 0
        val testSink = object : PdfPageSink {
            override fun beginPage(width: Int, height: Int, pageNumber: Int): Canvas {
                assertEquals(595, width)
                assertEquals(842, height)
                startedPages += 1
                assertEquals(startedPages, pageNumber)
                return Canvas()
            }

            override fun endPage() {
                finishedPages += 1
            }
        }

        val totalPages = CompleteAstrologyGuidePdfExporter.renderCompleteGuideToSink(
            sink = testSink,
            nativeName = "Test Native",
            parsed = parsed,
            aiSummary = "Personalized Gemini summary covering career, marriage, and spiritual growth."
        )
        assertTrue("Complete Guide PDF should auto-paginate into a full multi-page handbook", totalPages >= 10)
        assertEquals(totalPages, startedPages)
        assertEquals(totalPages, finishedPages)
    }

    @Test
    fun `life insights destination and all 9 ai language translator options are configured`() {
        assertTrue(AppDestination.entries.contains(AppDestination.LIFE_INSIGHTS))
        assertTrue(AppDestination.entries.contains(AppDestination.AI_JYOTISH))
        assertEquals(9, AiPreferredLanguage.entries.size)
        assertTrue(
            AiPreferredLanguage.entries.all { lang ->
                lang.displayLabel.isNotBlank() &&
                    lang.nativeScriptLabel.isNotBlank() &&
                    lang.promptInstruction.isNotBlank()
            }
        )
        val context = ApplicationProvider.getApplicationContext<Context>()
        assertEquals("Life Insights", context.getString(R.string.nav_life_insights))
        assertEquals("AI Language", context.getString(R.string.nav_ai))
    }

    @Test
    fun `readable life insights chapters explain planetary position results cleanly without float artifacts`() {
        val libraJson = """
            {
              "ascendant": { "sign": "Libra", "longitude": 198.14 },
              "planets": {
                "Sun": { "longitude": 210.0, "retrograde": false },
                "Moon": { "longitude": 55.0, "retrograde": false },
                "Mars": { "longitude": 150.0, "retrograde": false },
                "Mercury": { "longitude": 218.0, "retrograde": false },
                "Jupiter": { "longitude": 255.0, "retrograde": false },
                "Venus": { "longitude": 225.0, "retrograde": false },
                "Saturn": { "longitude": 305.0, "retrograde": false },
                "Rahu": { "longitude": 15.0, "retrograde": true },
                "Ketu": { "longitude": 195.0, "retrograde": true }
              },
              "panchanga": { "tithi": "Shukla Dashami", "vara": "Friday", "nakshatra": "Mrigashira" }
            }
        """.trimIndent()

        val parsed = HoroscopeResponseParser.parse(
            HoroscopeRequest(date = "1995-11-05", time = "05:30", place = "Ahmedabad"),
            libraJson,
            200,
            10L
        )
        val shastra = VedicShastraEngine.analyzeHoroscope(parsed)

        // Verify Shadbala Rupas has zero IEEE 754 float noise (e.g. no 7.5600000000000005)
        shastra.planetMetrics.values.forEach { m ->
            val asStr = m.shadbalaRupas.toString()
            val decimals = asStr.substringAfter(".", "")
            assertTrue("Expected <=2 decimal places for Rupas, got $asStr", decimals.length <= 2)
        }

        val lpRule = ShastraRuleAndPredictionEngine.computeLaghuParashariRules(parsed.lagnaRasi)
        val layerOne = DeterministicLayerOneSynthesizer.buildLayerOneSynthesis(parsed, "Test User")
        assertFalse(
            "Synthesis text should never contain unformatted IEEE 754 floats",
            layerOne.personalityAndLagna.contains("0000000")
        )

        val chapters = LifeInsightsReadableFormatter.buildReadableLifeChapters(
            parsed = parsed,
            shastra = shastra,
            lpRule = lpRule,
            layerOne = layerOne,
            kpCusps = GlobalAstrologySuiteEngine.computeKpCuspalMatrix(parsed),
            jaiminiChara = DeepGlobalShastraEngine.computeJaiminiCharaDashaAndArgala(parsed),
            btr = SpecialistPhaseOneEngine.computeBtrAnalysis(parsed, 0),
            sudarshana = SpecialistPhaseOneEngine.computeSudarshanaAndDrishti(parsed),
            condKalachakra = SpecialistPhaseTwoEngine.computeConditionalAndKalachakraDashas(parsed),
            westernTajika = SpecialistPhaseTwoEngine.computeGlobalWesternHellenisticTajika(parsed),
            bnn = SpecialistPhaseThreeEngine.computeBhriguNandiNadi(parsed),
            pakshiKota = SpecialistPhaseThreeEngine.computePanchapakshiAndKotaChakra(parsed),
            midpointsStars = SpecialistPhaseThreeEngine.computeHarmonicMidpointsAndFixedStars(parsed)
        )

        assertEquals(10, chapters.size)
        chapters.forEach { ch ->
            assertTrue("Chapter ${ch.chapterNumber} needs quickSummary", ch.quickSummary.isNotBlank())
            assertTrue("Chapter ${ch.chapterNumber} needs planetary position results", ch.positionResults.isNotEmpty())
            assertTrue("Chapter ${ch.chapterNumber} needs coordinated timing window", ch.timingWindow.timingSummary.isNotBlank())
            assertTrue("Chapter ${ch.chapterNumber} needs chart-matched Shastra proof verses", ch.matchedShastraProofs.isNotEmpty())
            assertTrue("Chapter ${ch.chapterNumber} needs keyTakeaways", ch.keyTakeaways.isNotEmpty())
            assertTrue("Chapter ${ch.chapterNumber} needs technicalProofLines", ch.technicalProofLines.isNotEmpty())
        }

        // Verify Live Triple Coordination (Life + Time + Shastra synced together)
        val matchedGroups = CompleteAstrologyPdfContent.collectChartMatchedShastraGroups(parsed)
        val tripleSync = LifeInsightsReadableFormatter.buildLiveTripleCoordination(
            parsed = parsed,
            shastra = shastra,
            westernTajika = SpecialistPhaseTwoEngine.computeGlobalWesternHellenisticTajika(parsed),
            matchedGroups = matchedGroups,
            chapters = chapters,
            harmonyScore = 78
        )
        assertTrue(tripleSync.lifeFocusLabel.contains("Libra"))
        assertTrue(tripleSync.shastraProofLabel.contains("Matched"))
        assertTrue(tripleSync.triggeredChapterNumbers.isNotEmpty())
        assertTrue(tripleSync.activePeriodLifeExplanation.isNotBlank())

        // Chapter 1 specifically explains Libra Rising + Chart Ruler Venus in House 2
        val ch1 = chapters.first()
        assertTrue(ch1.positionResults.any { it.placementBadge.contains("Venus in House 2") })
        assertTrue(ch1.positionResults.any { it.plainEnglishResult.contains("wealth", ignoreCase = true) })
    }
}

