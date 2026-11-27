package com.example.data.repository

import android.content.Context
import com.example.R
import com.example.data.firebase.OperationType
import com.example.data.firebase.handleFirestoreError
import com.example.data.model.ParsedHoroscope
import com.google.firebase.Firebase
import com.google.firebase.Timestamp
import com.google.firebase.auth.auth
import com.google.firebase.firestore.DocumentId
import com.google.firebase.firestore.DocumentSnapshot
import com.google.firebase.firestore.FieldValue
import com.google.firebase.firestore.FirebaseFirestore
import com.google.firebase.firestore.IgnoreExtraProperties
import com.google.firebase.firestore.ServerTimestamp
import com.google.firebase.firestore.snapshots
import kotlinx.coroutines.CancellationException
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.catch
import kotlinx.coroutines.flow.emitAll
import kotlinx.coroutines.flow.flow
import kotlinx.coroutines.flow.map
import kotlinx.coroutines.tasks.await
import java.util.UUID

@IgnoreExtraProperties
data class CloudHoroscopeRecord(
    @DocumentId val id: String = "",
    val userId: String = "",
    val title: String = "",
    val date: String = "1990-01-01",
    val time: String = "06:30:00",
    val latitude: Double = 12.9716,
    val longitude: Double = 77.5946,
    val timezone: Double = 5.5,
    val place: String = "Bengaluru",
    val rawJsonResponse: String = "{}",
    val lagnaName: String = "",
    val moonRasiName: String = "",
    val nakshatraName: String = "",
    val aiReading: String? = null,
    @ServerTimestamp val createdAt: Timestamp? = null,
    @ServerTimestamp val updatedAt: Timestamp? = null
)

class CloudHoroscopeRepository(private val db: FirebaseFirestore) {

    constructor(context: Context) : this(
        FirebaseFirestore.getInstance(
            context.applicationContext.getString(R.string.firestore_database_id)
        )
    )

    private val auth = Firebase.auth

    private fun requireUserId(): String {
        return auth.currentUser?.uid
            ?: throw IllegalStateException("User must be signed in with Google before accessing Firestore.")
    }

    fun observeUserHoroscopes(userId: String? = null): Flow<List<CloudHoroscopeRecord>> = flow {
        val uid = userId ?: requireUserId()
        val path = "users/$uid/horoscopes"
        emitAll(
            db.collection("users").document(uid).collection("horoscopes")
                .snapshots()
                .map { snapshot ->
                    snapshot.toObjects(
                        CloudHoroscopeRecord::class.java,
                        DocumentSnapshot.ServerTimestampBehavior.ESTIMATE
                    ).sortedByDescending { it.createdAt ?: Timestamp(0, 0) }
                }
                .catch { error ->
                    if (error is Exception) {
                        handleFirestoreError(error, OperationType.LIST, path)
                    }
                    throw error
                }
        )
    }

    suspend fun createHoroscopeRecord(
        title: String,
        date: String,
        time: String,
        latitude: Double,
        longitude: Double,
        timezone: Double,
        place: String,
        rawJsonResponse: String,
        lagnaName: String,
        moonRasiName: String,
        nakshatraName: String,
        aiReading: String? = null
    ): Result<String> {
        val uid = try {
            requireUserId()
        } catch (e: Exception) {
            return Result.failure(e)
        }
        val docId = "chart_${UUID.randomUUID().toString().replace("-", "").take(16)}"
        val docRef = db.collection("users").document(uid).collection("horoscopes").document(docId)
        val payload = mapOf(
            "userId" to uid,
            "title" to title.take(120).ifBlank { "$place ($date)" },
            "date" to date.take(20),
            "time" to time.take(20),
            "latitude" to latitude,
            "longitude" to longitude,
            "timezone" to timezone,
            "place" to place.take(120),
            "rawJsonResponse" to rawJsonResponse.take(195000).ifBlank { "{}" },
            "lagnaName" to lagnaName.take(80).ifBlank { "—" },
            "moonRasiName" to moonRasiName.take(80).ifBlank { "—" },
            "nakshatraName" to nakshatraName.take(80).ifBlank { "—" },
            "aiReading" to aiReading?.take(49000),
            "createdAt" to FieldValue.serverTimestamp(),
            "updatedAt" to FieldValue.serverTimestamp()
        ).filterValues { it != null }

        return try {
            docRef.set(payload).await()
            Result.success(docId)
        } catch (e: CancellationException) {
            throw e
        } catch (e: Exception) {
            handleFirestoreError(e, OperationType.CREATE, docRef.path)
            Result.failure(e)
        }
    }

    suspend fun saveParsedHoroscopeToCloud(
        title: String,
        parsed: ParsedHoroscope,
        aiReading: String? = null
    ): Result<String> {
        val moon = parsed.grahas.firstOrNull { it.id == "moon" }
        val compactJson = com.example.data.network.HoroscopeResponseParser.toCompactStorageJson(parsed)
        return createHoroscopeRecord(
            title = title.ifBlank { "${parsed.request.place} (${parsed.request.date})" },
            date = parsed.request.date,
            time = parsed.request.time,
            latitude = parsed.request.latitude,
            longitude = parsed.request.longitude,
            timezone = parsed.request.timezone,
            place = parsed.request.place,
            rawJsonResponse = compactJson,
            lagnaName = "${parsed.lagnaRasi.sanskritName} (${parsed.lagnaRasi.englishName})",
            moonRasiName = moon?.let { "${it.rasi.sanskritName} (${it.rasi.englishName})" } ?: parsed.panchanga.rasiOfMoon,
            nakshatraName = moon?.nakshatra?.takeIf { it != "—" } ?: parsed.panchanga.nakshatra,
            aiReading = aiReading
        )
    }

    suspend fun getHoroscopeById(
        horoscopeId: String,
        ownerUserId: String? = null
    ): Result<CloudHoroscopeRecord?> {
        val uid = ownerUserId ?: try {
            requireUserId()
        } catch (e: Exception) {
            return Result.failure(e)
        }
        val docRef = db.collection("users").document(uid).collection("horoscopes").document(horoscopeId)
        return try {
            val snap = docRef.get().await()
            Result.success(
                snap.toObject(
                    CloudHoroscopeRecord::class.java,
                    DocumentSnapshot.ServerTimestampBehavior.ESTIMATE
                )
            )
        } catch (e: CancellationException) {
            throw e
        } catch (e: Exception) {
            handleFirestoreError(e, OperationType.GET, docRef.path)
            Result.failure(e)
        }
    }

    suspend fun updateHoroscopeAiReading(
        horoscopeId: String,
        aiReading: String
    ): Result<Unit> {
        val uid = try {
            requireUserId()
        } catch (e: Exception) {
            return Result.failure(e)
        }
        val docRef = db.collection("users").document(uid).collection("horoscopes").document(horoscopeId)
        return try {
            docRef.update(
                mapOf(
                    "aiReading" to aiReading.take(49000),
                    "updatedAt" to FieldValue.serverTimestamp()
                )
            ).await()
            Result.success(Unit)
        } catch (e: CancellationException) {
            throw e
        } catch (e: Exception) {
            handleFirestoreError(e, OperationType.UPDATE, docRef.path)
            Result.failure(e)
        }
    }

    suspend fun deleteCloudHoroscope(horoscopeId: String): Result<Unit> {
        val uid = try {
            requireUserId()
        } catch (e: Exception) {
            return Result.failure(e)
        }
        val docRef = db.collection("users").document(uid).collection("horoscopes").document(horoscopeId)
        return try {
            docRef.delete().await()
            Result.success(Unit)
        } catch (e: CancellationException) {
            throw e
        } catch (e: Exception) {
            handleFirestoreError(e, OperationType.DELETE, docRef.path)
            Result.failure(e)
        }
    }
}
