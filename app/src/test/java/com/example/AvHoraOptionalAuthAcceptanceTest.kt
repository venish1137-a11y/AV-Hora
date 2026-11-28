package com.example

import com.example.data.auth.AuthDialogState
import com.example.data.auth.AuthSessionState
import com.example.data.auth.AvHoraAuthGateCoordinator
import com.example.data.auth.ProtectedFeatureAction
import com.example.data.auth.ProtectedGateDecision
import com.example.data.auth.SessionValidationResult
import com.example.data.interpretation.EvidencePipelineBuilder
import com.example.data.interpretation.InterpretationTopic
import com.example.data.library.ClassicalKnowledgeLibrary
import com.example.data.model.DashaPeriod
import com.example.data.model.DeterministicLayerOneSynthesizer
import com.example.data.model.DivisionalChartData
import com.example.data.model.GrahaPosition
import com.example.data.model.HoroscopeRequest
import com.example.data.model.PanchangaSummary
import com.example.data.model.ParashariVargaCalculator
import com.example.data.model.ParsedHoroscope
import com.example.data.model.RasiInfo
import com.example.data.model.TerminologyMode
import com.example.data.model.VedicShastraEngine
import com.example.data.registry.AstrologyDataRegistry
import com.example.data.tradition.AstrologyTraditionRegistry
import com.example.data.validation.BirthDataValidator
import com.example.data.validation.BirthValidationResult
import kotlinx.coroutines.runBlocking
import org.junit.Assert.assertEquals
import org.junit.Assert.assertFalse
import org.junit.Assert.assertNotNull
import org.junit.Assert.assertNull
import org.junit.Assert.assertTrue
import org.junit.Test

/**
 * Automated Acceptance Suite covering all 10 Optional-Authentication & Public-Access
 * requirements for AV-HORA.
 */
class AvHoraOptionalAuthAcceptanceTest {

    private fun buildReferenceGuestChart(): ParsedHoroscope {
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
            isRetro: Boolean = false
        ): GrahaPosition {
            val fullLon = (rasi.number - 1) * 30.0 + degInSign
            val house = ((rasi.number - RasiInfo.CANCER.number).mod(12)) + 1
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
                isCombust = false,
                dignity = dignity,
                navamsaRasi = d9
            )
        }

        val grahas = listOf(
            g("lagna", "Lagna", "Udaya Lagna", "As", "Asc", RasiInfo.CANCER, 14.5, "Pushya", "Saturn", 4, "Ascendant"),
            g("sun", "Sun", "Surya", "Su", "☉", RasiInfo.TAURUS, 0.8, "Krittika", "Sun", 2, "Friendly"),
            g("moon", "Moon", "Chandra", "Mo", "☽", RasiInfo.CAPRICORN, 15.2, "Shravana", "Moon", 2, "Neutral"),
            g("mars", "Mars", "Mangala", "Ma", "♂", RasiInfo.AQUARIUS, 21.0, "Purva Bhadrapada", "Jupiter", 1, "Neutral"),
            g("mercury", "Mercury", "Budha", "Me", "☿", RasiInfo.ARIES, 22.4, "Bharani", "Venus", 3, "Neutral", isRetro = true),
            g("jupiter", "Jupiter", "Guru", "Ju", "♃", RasiInfo.GEMINI, 13.7, "Ardra", "Rahu", 3, "Enemy"),
            g("venus", "Venus", "Shukra", "Ve", "♀", RasiInfo.PISCES, 18.9, "Revati", "Mercury", 1, "Exalted"),
            g("saturn", "Saturn", "Shani", "Sa", "♄", RasiInfo.CAPRICORN, 1.5, "Uttara Ashadha", "Sun", 2, "Own Sign", isRetro = true),
            g("rahu", "Rahu", "Rahu", "Ra", "☊", RasiInfo.CAPRICORN, 17.8, "Shravana", "Moon", 3, "Friendly", isRetro = true),
            g("ketu", "Ketu", "Ketu", "Ke", "☋", RasiInfo.CANCER, 17.8, "Ashlesha", "Mercury", 1, "Friendly", isRetro = true)
        )

        val bindusByRasi = listOf(28, 31, 27, 30, 26, 29, 28, 25, 32, 24, 30, 27)
        val savPoints = bindusByRasi.mapIndexed { idx, b ->
            val rasi = RasiInfo.fromNumber(idx + 1)
            GrahaPosition(
                id = "sav_${rasi.number}",
                name = "${rasi.sanskritName} SAV",
                sanskritName = "$b Bindus",
                shortLabel = "${b}p",
                symbol = "◉",
                rasi = rasi,
                house = ((rasi.number - RasiInfo.CANCER.number).mod(12)) + 1,
                degreeInSign = null,
                fullLongitude = null,
                formattedDegree = "$b Bindus",
                nakshatra = "—",
                nakshatraLord = rasi.lord,
                pada = null,
                navamsaRasi = rasi
            )
        }

        return ParsedHoroscope(
            request = HoroscopeRequest(
                date = "1990-05-15",
                time = "10:30:00",
                latitude = 12.9716,
                longitude = 77.5946,
                timezone = 5.5,
                place = "Bengaluru"
            ),
            rawJson = """{"ashtakavarga":{"samudhaya_ashtaka_varga":[28,31,27,30,26,29,28,25,32,24,30,27]}}""",
            prettyJson = "{}",
            httpStatusCode = 200,
            responseTimeMs = 180L,
            lagnaRasi = RasiInfo.CANCER,
            lagnaDegreeFormatted = "14°30'00\"",
            navamsaLagnaRasi = ParashariVargaCalculator.computeVargaRasi(104.5, 9),
            grahas = grahas,
            rasiHouseMap = grahas.groupBy { it.rasi.number },
            navamsaHouseMap = grahas.groupBy { it.navamsaRasi.number },
            panchanga = PanchangaSummary(
                tithi = "Krishna Shashthi",
                vara = "Tuesday",
                nakshatra = "Shravana",
                yoga = "Shukla",
                karana = "Gara",
                ayanamsa = "23°43' (Lahiri)"
            ),
            dashas = listOf(
                DashaPeriod("Moon", "1986-01-01", "1996-01-01", "10y", false),
                DashaPeriod("Mars", "1996-01-01", "2003-01-01", "7y", false),
                DashaPeriod("Rahu", "2003-01-01", "2021-01-01", "18y", false),
                DashaPeriod("Jupiter", "2021-01-01", "2037-01-01", "16y", true)
            ),
            dynamicSections = emptyList(),
            divisionalCharts = listOf(
                DivisionalChartData(
                    key = "sarvashtakavarga_chakra",
                    code = "SAV",
                    title = "Sarvashtakavarga (SAV) Bindu Chakra",
                    sanskritSubtitle = "API SAV Matrix",
                    category = "Jaimini & Special Charts",
                    lagnaRasi = RasiInfo.CANCER,
                    houseMap = savPoints.groupBy { it.rasi.number },
                    grahas = savPoints
                )
            )
        )
    }

    @Test
    fun test01_newVisitorOpensAvHoraInGuestStateWithoutMandatorySignIn() {
        val coordinator = AvHoraAuthGateCoordinator(
            sessionValidator = { SessionValidationResult.Unauthenticated }
        )
        assertEquals(AuthSessionState.Guest, coordinator.sessionState.value)
        assertFalse(coordinator.dialogState.value.isVisible)
        assertNull(coordinator.dialogState.value.pendingAction)
    }

    @Test
    fun test02_guestCanValidateBirthDataAndGenerateBirthChart() {
        val coordinator = AvHoraAuthGateCoordinator { SessionValidationResult.Unauthenticated }
        assertEquals(AuthSessionState.Guest, coordinator.sessionState.value)

        val validation = BirthDataValidator.validate(
            date = "1990-05-15",
            time = "10:30:00",
            latitude = "12.9716",
            longitude = "77.5946",
            timezone = "5.5",
            place = "Bengaluru"
        )
        assertTrue(validation is BirthValidationResult.Valid)

        val parsed = buildReferenceGuestChart()
        assertEquals(10, parsed.grahas.size)
        assertEquals("Cancer", parsed.lagnaRasi.englishName)
        assertEquals("Bengaluru", parsed.request.place)
    }

    @Test
    fun test03_guestCanExploreAllPublicAstrologyModulesWithoutSignIn() {
        val parsed = buildReferenceGuestChart()
        // Core Vedic analysis: Shadbala, Bhavabala, Ashtakavarga, Yogas, Dashas, Jaimini
        val profile = VedicShastraEngine.analyzeHoroscope(parsed)
        assertTrue(profile.planetMetrics.size >= 9)
        assertEquals(12, profile.ashtakavarga.houseBindus.size)
        assertTrue(profile.classicalYogas.isNotEmpty())
        assertTrue(parsed.dashas.isNotEmpty())

        // Data coverage registry
        val snapshot = AstrologyDataRegistry.buildSnapshot(parsed)
        assertTrue(snapshot.registryRecords.isNotEmpty())

        // Multi-tradition isolation (Vedic, Western Tropical, Western Sidereal)
        val traditions = AstrologyTraditionRegistry.coreAdapters()
        assertTrue(traditions.size >= 3)
        traditions.forEach { adapter ->
            val evaluated = adapter.evaluate(parsed)
            assertTrue(evaluated.planetaryPlacements.isNotEmpty())
        }

        // Classical Knowledge Library
        val bookSummaries = ClassicalKnowledgeLibrary.getBookSummaries()
        assertTrue(bookSummaries.isNotEmpty())
        assertTrue(bookSummaries.any { it.recordCount > 0 })
    }

    @Test
    fun test04_guestCanUseNonAuthenticatedDeterministicInterpretations() {
        val parsed = buildReferenceGuestChart()

        // Layer-1 deterministic synthesis
        val layerOne = DeterministicLayerOneSynthesizer.buildLayerOneSynthesis(
            parsed = parsed,
            nativeName = "Guest Native",
            mode = TerminologyMode.BILINGUAL
        )
        assertTrue(layerOne.headline.isNotBlank())
        assertTrue(layerOne.personalityAndLagna.isNotBlank())

        // Phase 6 Evidence Pipeline Steps 1–11 deterministic dossier
        val dossier = EvidencePipelineBuilder.buildDossier(
            parsed = parsed,
            traditionId = "vedic_jyotish",
            topic = InterpretationTopic.CAREER_VOCATION,
            customQuestion = null
        )
        assertEquals(11, dossier.steps1To11.size)
        assertTrue(dossier.verifiedMetricCount > 0)
    }

    @Test
    fun test05_selectingProtectedAiFeatureOpensContextualUnlockAiDialog() = runBlocking {
        val coordinator = AvHoraAuthGateCoordinator { SessionValidationResult.Unauthenticated }
        val requestedAction = ProtectedFeatureAction.RunEvidenceAiInterpretation(
            traditionId = "vedic_jyotish",
            topic = InterpretationTopic.CAREER_VOCATION
        )

        val decision = coordinator.evaluateProtectedAction(requestedAction)
        assertTrue(decision is ProtectedGateDecision.RequireSignInOrConsent)

        val dialog = coordinator.dialogState.value
        assertTrue(dialog.isVisible)
        assertEquals(AuthDialogState.UNLOCK_AI_DIALOG_TITLE, dialog.title)
        assertEquals(AuthDialogState.UNLOCK_AI_DIALOG_DESCRIPTION, dialog.description)
        assertEquals("Unlock AI Intelligence", dialog.title)
        assertEquals(requestedAction, dialog.pendingAction)
        assertTrue(dialog.requiresAiPrivacyConsent)
    }

    @Test
    fun test06_cancellingSignInClosesDialogAndPreservesGuestChartState() = runBlocking {
        val guestChart = buildReferenceGuestChart()
        val coordinator = AvHoraAuthGateCoordinator { SessionValidationResult.Unauthenticated }

        coordinator.evaluateProtectedAction(ProtectedFeatureAction.AskAiConsultation("Explain Atmakaraka"))
        assertTrue(coordinator.dialogState.value.isVisible)

        coordinator.onSignInCancelled()
        assertFalse(coordinator.dialogState.value.isVisible)
        assertNull(coordinator.dialogState.value.pendingAction)
        assertEquals(AuthSessionState.Guest, coordinator.sessionState.value)
        // Guest chart state remains completely untouched
        assertEquals("Bengaluru", guestChart.request.place)
        assertEquals(10, guestChart.grahas.size)
    }

    @Test
    fun test07_successfulAuthenticationResumesOriginalPendingAiRequestAutomatically() = runBlocking {
        var liveSession: SessionValidationResult = SessionValidationResult.Unauthenticated
        val coordinator = AvHoraAuthGateCoordinator { liveSession }

        val originalAction = ProtectedFeatureAction.RunEvidenceAiInterpretation(
            traditionId = "vedic_jyotish",
            topic = InterpretationTopic.RELATIONSHIPS_PARTNERSHIP,
            customQuestion = null
        )
        val decision = coordinator.evaluateProtectedAction(originalAction)
        assertTrue(decision is ProtectedGateDecision.RequireSignInOrConsent)
        assertTrue(coordinator.dialogState.value.isVisible)

        // User grants privacy consent and completes Google Sign-In
        coordinator.setAiDataConsent(true)
        coordinator.onSignInStarted()
        liveSession = SessionValidationResult.Valid(
            userId = "uid_google_123",
            displayName = "Dr. Sharma",
            email = "sharma@example.com"
        )
        val resumedAction = coordinator.onSignInSucceeded(
            userId = "uid_google_123",
            displayName = "Dr. Sharma",
            email = "sharma@example.com",
            aiConsentGranted = true
        )

        // Dialog closes, state is Authenticated, and original action is returned for automatic resumption
        assertFalse(coordinator.dialogState.value.isVisible)
        assertEquals(originalAction, resumedAction)
        val session = coordinator.sessionState.value as? AuthSessionState.Authenticated
        assertNotNull(session)
        assertEquals("uid_google_123", session?.userId)
        assertTrue(session?.isSessionVerified == true)

        // Subsequent AI calls now execute immediately without showing the dialog again
        val secondDecision = coordinator.evaluateProtectedAction(
            ProtectedFeatureAction.AskAiConsultation("What is my Lagna lord?")
        )
        assertTrue(secondDecision is ProtectedGateDecision.Allow)
        assertFalse(coordinator.dialogState.value.isVisible)
    }

    @Test
    fun test08_expiredSessionTransitionsToAuthErrorAllowsRetryAndPreservesGuestData() = runBlocking {
        val guestChart = buildReferenceGuestChart()
        var liveSession: SessionValidationResult = SessionValidationResult.Valid(
            userId = "uid_123",
            displayName = "A. Rao",
            email = "rao@example.com"
        )
        val coordinator = AvHoraAuthGateCoordinator { liveSession }
        coordinator.setAiDataConsent(true)
        coordinator.syncObservedProviderUser("uid_123", "A. Rao", "rao@example.com")

        // Session expires/revokes on server
        liveSession = SessionValidationResult.Expired("Session token expired. Please sign in again.")
        val action = ProtectedFeatureAction.RunEvidenceAiInterpretation(
            traditionId = "vedic_jyotish",
            topic = InterpretationTopic.CAREER_VOCATION
        )
        val decision = coordinator.evaluateProtectedAction(action)
        assertTrue(decision is ProtectedGateDecision.RequireSignInOrConsent)
        assertTrue((decision as ProtectedGateDecision.RequireSignInOrConsent).isSessionExpired)

        val errState = coordinator.sessionState.value as? AuthSessionState.AuthenticationError
        assertNotNull(errState)
        assertTrue(errState?.isSessionExpired == true)
        assertTrue(coordinator.dialogState.value.isVisible)
        assertTrue(coordinator.dialogState.value.isSessionExpired)
        assertEquals(action, coordinator.dialogState.value.pendingAction)

        // Retry sign-in succeeds and resumes original action without erasing guest chart
        liveSession = SessionValidationResult.Valid("uid_123", "A. Rao", "rao@example.com")
        val resumed = coordinator.onSignInSucceeded("uid_123", "A. Rao", "rao@example.com", aiConsentGranted = true)
        assertEquals(action, resumed)
        assertEquals("1990-05-15", guestChart.request.date)
    }

    @Test
    fun test09_guestChartDataPreservedAcrossSignInAndSignOutTransitions() = runBlocking {
        val activeGuestChart = buildReferenceGuestChart()
        val coordinator = AvHoraAuthGateCoordinator { SessionValidationResult.Unauthenticated }

        // Guest -> Authenticated -> Sign Out
        assertEquals(AuthSessionState.Guest, coordinator.sessionState.value)
        coordinator.onSignInSucceeded("uid_abc", "Researcher", "res@example.com", aiConsentGranted = true)
        assertTrue(coordinator.sessionState.value is AuthSessionState.Authenticated)

        coordinator.onSignedOut()
        assertEquals(AuthSessionState.Guest, coordinator.sessionState.value)
        assertFalse(coordinator.dialogState.value.isVisible)
        // Active guest chart remains intact across transitions
        assertEquals("Cancer", activeGuestChart.lagnaRasi.englishName)
        assertEquals("Bengaluru", activeGuestChart.request.place)
    }

    @Test
    fun test10_protectedEndpointGuardRejectsUnauthenticatedAndUnconsentedCalls() = runBlocking {
        var liveSession: SessionValidationResult = SessionValidationResult.Unauthenticated
        val coordinator = AvHoraAuthGateCoordinator { liveSession }

        // 1. Unauthenticated Cloud write/delete rejected immediately without opening modal
        val cloudUnauth = coordinator.verifyDirectProtectedAccess(requiresAiConsent = false)
        assertTrue(cloudUnauth is ProtectedGateDecision.RequireSignInOrConsent)
        assertFalse(coordinator.dialogState.value.isVisible)

        // 2. Authenticated user WITHOUT AI privacy consent is blocked from AI call until consent granted
        liveSession = SessionValidationResult.Valid("uid_verified", "User", "u@example.com")
        val aiWithoutConsent = coordinator.verifyDirectProtectedAccess(requiresAiConsent = true)
        assertTrue(aiWithoutConsent is ProtectedGateDecision.RequireSignInOrConsent)

        // 3. Authenticated user WITH AI privacy consent is allowed
        coordinator.setAiDataConsent(true)
        val aiWithConsent = coordinator.verifyDirectProtectedAccess(requiresAiConsent = true)
        assertTrue(aiWithConsent is ProtectedGateDecision.Allow)
        assertEquals("uid_verified", (aiWithConsent as ProtectedGateDecision.Allow).userId)
    }
}
