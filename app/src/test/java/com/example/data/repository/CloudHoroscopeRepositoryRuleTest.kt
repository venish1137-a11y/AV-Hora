package com.example.data.repository

import com.example.base.FirestoreEmulatorTestBase
import com.google.firebase.firestore.FirebaseFirestoreException
import kotlinx.coroutines.flow.first
import kotlinx.coroutines.runBlocking
import kotlinx.coroutines.withTimeout
import org.junit.Assert.assertEquals
import org.junit.Assert.assertNotNull
import org.junit.Assert.assertTrue
import org.junit.Test

class CloudHoroscopeRepositoryRuleTest : FirestoreEmulatorTestBase() {

    @Test
    fun createAndObserveHoroscope_authenticatedOwner_succeeds() = runBlocking {
        val aliceUid = signInTestUser(ALICE_EMAIL)
        val repository = CloudHoroscopeRepository(firestore)

        val createResult = withTimeout(DEFAULT_TIMEOUT_MS) {
            repository.createHoroscopeRecord(
                title = "Bengaluru Birth Chart",
                date = "1990-01-01",
                time = "06:30:00",
                latitude = 12.9716,
                longitude = 77.5946,
                timezone = 5.5,
                place = "Bengaluru",
                rawJsonResponse = "{\"ascendant\":\"Sagittarius\"}",
                lagnaName = "Dhanu (Sagittarius)",
                moonRasiName = "Kumbha (Aquarius)",
                nakshatraName = "Shatabhisha",
                aiReading = "Favorable Jupiter placement."
            )
        }
        assertTrue(createResult.isSuccess)
        val docId = createResult.getOrThrow()

        val emitted = withTimeout(FLOW_TIMEOUT_MS) {
            repository.observeUserHoroscopes(aliceUid).first { list -> list.any { it.id == docId } }
        }
        assertTrue(emitted.any { it.id == docId && it.place == "Bengaluru" })
    }

    @Test
    fun getHoroscopeById_crossUserAccess_failsWithPermissionDenied() = runBlocking {
        val aliceUid = signInTestUser(ALICE_EMAIL)
        val aliceRepo = CloudHoroscopeRepository(firestore)
        val docId = withTimeout(DEFAULT_TIMEOUT_MS) {
            aliceRepo.createHoroscopeRecord(
                title = "Alice Private Chart",
                date = "1990-01-01",
                time = "06:30:00",
                latitude = 12.9716,
                longitude = 77.5946,
                timezone = 5.5,
                place = "Bengaluru",
                rawJsonResponse = "{\"ascendant\":\"Sagittarius\"}",
                lagnaName = "Dhanu",
                moonRasiName = "Kumbha",
                nakshatraName = "Shatabhisha"
            ).getOrThrow()
        }

        signInTestUser(BOB_EMAIL)
        val bobRepo = CloudHoroscopeRepository(firestore)
        val crossResult = withTimeout(DEFAULT_TIMEOUT_MS) {
            bobRepo.getHoroscopeById(docId, ownerUserId = aliceUid)
        }
        assertTrue(crossResult.isFailure)
        val fsEx = crossResult.exceptionOrNull()?.unwrapFirestoreException()
        assertNotNull(fsEx)
        assertEquals(FirebaseFirestoreException.Code.PERMISSION_DENIED, fsEx?.code)
    }

    @Test
    fun observeHoroscopes_unauthenticatedUser_failsWithPermissionDenied() = runBlocking {
        val aliceUid = signInTestUser(ALICE_EMAIL)
        auth.signOut()
        val repository = CloudHoroscopeRepository(firestore)

        var caught: Throwable? = null
        try {
            withTimeout(FLOW_TIMEOUT_MS) {
                repository.observeUserHoroscopes(aliceUid).first()
            }
        } catch (t: Throwable) {
            caught = t
        }
        assertNotNull(caught)
        val fsEx = caught?.unwrapFirestoreException()
        assertNotNull(fsEx)
        assertEquals(FirebaseFirestoreException.Code.PERMISSION_DENIED, fsEx?.code)
    }

    private companion object {
        const val ALICE_EMAIL = "alice@test.com"
        const val BOB_EMAIL = "bob@test.com"
        const val DEFAULT_TIMEOUT_MS = 5000L
        const val FLOW_TIMEOUT_MS = 4000L
    }
}
