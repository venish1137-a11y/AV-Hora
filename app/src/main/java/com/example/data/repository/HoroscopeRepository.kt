package com.example.data.repository

import com.example.data.local.BirthChartProfileEntity
import com.example.data.local.BphsShlokaEntity
import com.example.data.local.BrihatSamhitaShlokaEntity
import com.example.data.local.HoroscopeDao
import com.example.data.local.JatakaParijataShlokaEntity
import com.example.data.local.PhaladeepikaShlokaEntity
import com.example.data.local.SaravaliShlokaEntity
import com.example.data.local.SarvarthaChintamaniShlokaEntity
import com.example.data.local.SavedHoroscopeEntity
import com.example.data.local.UttaraKalamritaShlokaEntity
import com.example.data.local.JatakaTattvaShlokaEntity
import com.example.data.local.HoraSaraShlokaEntity
import com.example.data.local.CanonicalShastraVerseEntity
import com.example.data.model.BphsCanonicalCorpus
import com.example.data.model.BrihatSamhitaCanonicalCorpus
import com.example.data.model.CanonicalGranthaSpec
import com.example.data.model.DecaGranthasCanonicalCorpus
import com.example.data.model.HoraSaraCanonicalCorpus
import com.example.data.model.HoroscopeRequest
import com.example.data.model.JatakaParijataCanonicalCorpus
import com.example.data.model.JatakaTattvaCanonicalCorpus
import com.example.data.model.ParsedHoroscope
import com.example.data.model.PhaladeepikaCanonicalCorpus
import com.example.data.model.SaravaliCanonicalCorpus
import com.example.data.model.SarvarthaChintamaniCanonicalCorpus
import com.example.data.model.UttaraKalamritaCanonicalCorpus
import com.example.data.network.HoroscopeResponseParser
import com.example.data.network.JagannathaHoraApi
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.withContext

sealed class HoroscopeCallResult {
    data class Success(
        val parsed: ParsedHoroscope,
        val isFromOfflineCache: Boolean = false
    ) : HoroscopeCallResult()

    data class Error(
        val message: String,
        val statusCode: Int? = null,
        val errorBody: String? = null
    ) : HoroscopeCallResult()
}

class HoroscopeRepository(
    private val api: JagannathaHoraApi,
    private val dao: HoroscopeDao
) {
    val birthProfiles: Flow<List<BirthChartProfileEntity>> = dao.getAllBirthProfiles()
    val savedHoroscopes: Flow<List<SavedHoroscopeEntity>> = dao.getAllSavedHoroscopes()
    val bphsVerses: Flow<List<BphsShlokaEntity>> = dao.getAllBphsVerses()
    val brihatSamhitaVerses: Flow<List<BrihatSamhitaShlokaEntity>> = dao.getAllBrihatSamhitaVerses()
    val phaladeepikaVerses: Flow<List<PhaladeepikaShlokaEntity>> = dao.getAllPhaladeepikaVerses()
    val saravaliVerses: Flow<List<SaravaliShlokaEntity>> = dao.getAllSaravaliVerses()
    val jatakaParijataVerses: Flow<List<JatakaParijataShlokaEntity>> = dao.getAllJatakaParijataVerses()
    val sarvarthaChintamaniVerses: Flow<List<SarvarthaChintamaniShlokaEntity>> = dao.getAllSarvarthaChintamaniVerses()
    val uttaraKalamritaVerses: Flow<List<UttaraKalamritaShlokaEntity>> = dao.getAllUttaraKalamritaVerses()
    val jatakaTattvaVerses: Flow<List<JatakaTattvaShlokaEntity>> = dao.getAllJatakaTattvaVerses()
    val horaSaraVerses: Flow<List<HoraSaraShlokaEntity>> = dao.getAllHoraSaraVerses()
    val decaShastraVerses: Flow<List<CanonicalShastraVerseEntity>> = dao.getAllDecaShastraVerses()

    /**
     * Seeds the 35 Canonical Shastra Granthas (#30–#64: Brihat Parashara Hora Shastra,
     * Brihat Samhita, Phaladeepika, Saravali, Jataka Parijata, Sarvartha Chintamani, Uttara Kalamrita,
     * Jataka Tattva, Hora Sara & the 26 Deca/Extended Shastras) into Room on first run.
     * Does not seed any sample birth profiles.
     */
    suspend fun ensureStarterProfilesSeeded() = withContext(Dispatchers.IO) {
        if (dao.getBphsVersesCount() == 0) {
            dao.insertBphsVerses(BphsCanonicalCorpus.getSeedVerses())
        }
        if (dao.getBrihatSamhitaVersesCount() == 0) {
            dao.insertBrihatSamhitaVerses(BrihatSamhitaCanonicalCorpus.getSeedVerses())
        }
        if (dao.getPhaladeepikaVersesCount() == 0) {
            dao.insertPhaladeepikaVerses(PhaladeepikaCanonicalCorpus.getSeedVerses())
        }
        if (dao.getSaravaliVersesCount() == 0) {
            dao.insertSaravaliVerses(SaravaliCanonicalCorpus.getSeedVerses())
        }
        if (dao.getJatakaParijataVersesCount() == 0) {
            dao.insertJatakaParijataVerses(JatakaParijataCanonicalCorpus.getSeedVerses())
        }
        if (dao.getSarvarthaChintamaniVersesCount() == 0) {
            dao.insertSarvarthaChintamaniVerses(SarvarthaChintamaniCanonicalCorpus.getSeedVerses())
        }
        if (dao.getUttaraKalamritaVersesCount() == 0) {
            dao.insertUttaraKalamritaVerses(UttaraKalamritaCanonicalCorpus.getSeedVerses())
        }
        if (dao.getJatakaTattvaVersesCount() == 0) {
            dao.insertJatakaTattvaVerses(JatakaTattvaCanonicalCorpus.getSeedVerses())
        }
        if (dao.getHoraSaraVersesCount() == 0) {
            dao.insertHoraSaraVerses(HoraSaraCanonicalCorpus.getSeedVerses())
        }
        CanonicalGranthaSpec.entries.forEach { spec ->
            if (dao.getDecaShastraCountByGrantha(spec.granthaCode) == 0) {
                dao.insertDecaShastraVerses(DecaGranthasCanonicalCorpus.getSeedVersesForGrantha(spec.granthaCode))
            }
        }
    }

    suspend fun getStartupProfile(): BirthChartProfileEntity? = withContext(Dispatchers.IO) {
        dao.getDefaultOrLatestBirthProfile()
    }

    suspend fun parseBirthProfileOffline(profile: BirthChartProfileEntity): ParsedHoroscope? =
        withContext(Dispatchers.Default) {
            if (profile.cachedRawJson.isBlank()) return@withContext null
            runCatching {
                val req = HoroscopeRequest(
                    date = profile.date,
                    time = profile.time,
                    latitude = profile.latitude,
                    longitude = profile.longitude,
                    timezone = profile.timezone,
                    place = profile.place
                )
                HoroscopeResponseParser.parse(
                    request = req,
                    rawJson = profile.cachedRawJson,
                    httpStatusCode = 200,
                    responseTimeMs = 0L
                )
            }.getOrNull()
        }

    suspend fun fetchHoroscope(
        request: HoroscopeRequest,
        personName: String = "",
        relationshipTag: String = "Self",
        autoPersistProfile: Boolean = true
    ): HoroscopeCallResult = withContext(Dispatchers.IO) {
        var lastError: HoroscopeCallResult.Error? = null
        for (attempt in 1..2) {
            val startMs = System.currentTimeMillis()
            try {
                val response = api.calculateHoroscope(request)
                val elapsedMs = System.currentTimeMillis() - startMs
                val statusCode = response.code()

                if (response.isSuccessful) {
                    val rawBody = response.body()?.string().orEmpty()
                    if (rawBody.isBlank()) {
                        lastError = HoroscopeCallResult.Error(
                            message = "Server returned an empty response body (HTTP $statusCode).",
                            statusCode = statusCode
                        )
                    } else {
                        val parsed = HoroscopeResponseParser.parse(
                            request = request,
                            rawJson = rawBody,
                            httpStatusCode = statusCode,
                            responseTimeMs = elapsedMs
                        )
                        if (autoPersistProfile) {
                            autoSyncProfileWithParsedChart(
                                personName = personName,
                                relationshipTag = relationshipTag,
                                parsed = parsed
                            )
                        }
                        return@withContext HoroscopeCallResult.Success(parsed, isFromOfflineCache = false)
                    }
                } else {
                    val errorBody = response.errorBody()?.string().orEmpty()
                    lastError = HoroscopeCallResult.Error(
                        message = "HTTP $statusCode ${response.message().ifBlank { "Error from endpoint" }}",
                        statusCode = statusCode,
                        errorBody = errorBody.ifBlank { null }
                    )
                    if (statusCode in 400..499) {
                        break
                    }
                }
            } catch (e: Exception) {
                lastError = HoroscopeCallResult.Error(
                    message = e.localizedMessage ?: "Network error while connecting to Jagannatha Hora API."
                )
            }
        }

        // Never substitute an offline cached chart when the server explicitly rejected the request (4xx)
        val lastStatus = lastError?.statusCode
        if (lastStatus != null && lastStatus in 400..499) {
            return@withContext lastError ?: HoroscopeCallResult.Error("Client request rejected (HTTP $lastStatus).")
        }

        // Offline Fallback: Only match cached Room records with identical date, time, place, coordinates, and timezone
        val matchingProfile = dao.findMatchingBirthProfile(
            date = request.date,
            time = request.time,
            place = request.place
        )
        if (matchingProfile != null &&
            matchingProfile.cachedRawJson.isNotBlank() &&
            kotlin.math.abs(matchingProfile.latitude - request.latitude) <= 0.001 &&
            kotlin.math.abs(matchingProfile.longitude - request.longitude) <= 0.001 &&
            kotlin.math.abs(matchingProfile.timezone - request.timezone) <= 0.001
        ) {
            val cachedParsed = parseBirthProfileOffline(matchingProfile)
            if (cachedParsed != null) {
                return@withContext HoroscopeCallResult.Success(cachedParsed, isFromOfflineCache = true)
            }
        }

        val matchingSaved = dao.findCachedHoroscopeByDetails(
            date = request.date,
            time = request.time,
            place = request.place
        )
        if (matchingSaved != null &&
            matchingSaved.rawJsonResponse.isNotBlank() &&
            kotlin.math.abs(matchingSaved.latitude - request.latitude) <= 0.001 &&
            kotlin.math.abs(matchingSaved.longitude - request.longitude) <= 0.001 &&
            kotlin.math.abs(matchingSaved.timezone - request.timezone) <= 0.001
        ) {
            val cachedParsed = runCatching { parseSavedEntity(matchingSaved) }.getOrNull()
            if (cachedParsed != null) {
                return@withContext HoroscopeCallResult.Success(cachedParsed, isFromOfflineCache = true)
            }
        }

        lastError ?: HoroscopeCallResult.Error("Unable to reach Jagannatha Hora API and no exact matching offline Room cache found.")
    }

    private suspend fun autoSyncProfileWithParsedChart(
        personName: String,
        relationshipTag: String,
        parsed: ParsedHoroscope
    ) {
        val resolvedName = personName.trim().ifBlank { parsed.request.place }
        val existing = dao.findProfileByNameAndBirthTime(
            name = resolvedName,
            date = parsed.request.date,
            time = parsed.request.time
        ) ?: dao.findMatchingBirthProfile(
            date = parsed.request.date,
            time = parsed.request.time,
            place = parsed.request.place
        )
        val moon = parsed.grahas.firstOrNull { it.id == "moon" }
        val compactJson = HoroscopeResponseParser.toCompactStorageJson(parsed)
        val lagnaLabel = "${parsed.lagnaRasi.sanskritName} (${parsed.lagnaRasi.englishName})"
        val moonLabel = moon?.let { "${it.rasi.sanskritName} (${it.rasi.englishName})" }
            ?: parsed.panchanga.rasiOfMoon
        val nakshatraLabel = moon?.nakshatra?.takeIf { it != "—" } ?: parsed.panchanga.nakshatra
        val now = System.currentTimeMillis()

        if (existing != null) {
            dao.updateBirthProfile(
                existing.copy(
                    name = personName.trim().ifBlank { existing.name },
                    date = parsed.request.date,
                    time = parsed.request.time,
                    latitude = parsed.request.latitude,
                    longitude = parsed.request.longitude,
                    timezone = parsed.request.timezone,
                    place = parsed.request.place,
                    cachedRawJson = compactJson,
                    cachedLagnaName = lagnaLabel,
                    cachedMoonRasi = moonLabel,
                    cachedNakshatra = nakshatraLabel,
                    lastUsedAtEpochMillis = now,
                    updatedAtEpochMillis = now
                )
            )
        } else {
            val isFirst = dao.getBirthProfilesCount() == 0
            dao.insertBirthProfile(
                BirthChartProfileEntity(
                    name = resolvedName,
                    relationshipTag = relationshipTag.ifBlank { "Self" },
                    date = parsed.request.date,
                    time = parsed.request.time,
                    latitude = parsed.request.latitude,
                    longitude = parsed.request.longitude,
                    timezone = parsed.request.timezone,
                    place = parsed.request.place,
                    isDefaultProfile = isFirst,
                    isFavorite = isFirst,
                    cachedRawJson = compactJson,
                    cachedLagnaName = lagnaLabel,
                    cachedMoonRasi = moonLabel,
                    cachedNakshatra = nakshatraLabel,
                    lastUsedAtEpochMillis = now,
                    updatedAtEpochMillis = now
                )
            )
        }
    }

    suspend fun saveOrUpdateBirthProfile(
        id: Long = 0L,
        name: String,
        relationshipTag: String,
        date: String,
        time: String,
        latitude: Double,
        longitude: Double,
        timezone: Double,
        place: String,
        notes: String,
        isDefaultProfile: Boolean,
        isFavorite: Boolean,
        parsedHoroscope: ParsedHoroscope? = null
    ): Long = withContext(Dispatchers.IO) {
        val now = System.currentTimeMillis()
        val existing = if (id > 0L) {
            dao.getBirthProfileById(id)
        } else {
            dao.findProfileByNameAndBirthTime(name.trim(), date.trim(), time.trim())
        }

        val moon = parsedHoroscope?.grahas?.firstOrNull { it.id == "moon" }
        val compactJson = parsedHoroscope?.let { HoroscopeResponseParser.toCompactStorageJson(it) }
            ?: existing?.cachedRawJson.orEmpty()
        val lagnaLabel = parsedHoroscope?.let { "${it.lagnaRasi.sanskritName} (${it.lagnaRasi.englishName})" }
            ?: existing?.cachedLagnaName.orEmpty()
        val moonLabel = parsedHoroscope?.let {
            moon?.let { m -> "${m.rasi.sanskritName} (${m.rasi.englishName})" } ?: it.panchanga.rasiOfMoon
        } ?: existing?.cachedMoonRasi.orEmpty()
        val nakshatraLabel = parsedHoroscope?.let {
            moon?.nakshatra?.takeIf { n -> n != "—" } ?: it.panchanga.nakshatra
        } ?: existing?.cachedNakshatra.orEmpty()

        if (isDefaultProfile) {
            dao.clearAllDefaultProfileFlags()
        }

        val entityToSave = BirthChartProfileEntity(
            id = existing?.id ?: 0L,
            name = name.trim().ifBlank { place.trim() },
            relationshipTag = relationshipTag.ifBlank { "Self" },
            date = date.trim(),
            time = time.trim(),
            latitude = latitude,
            longitude = longitude,
            timezone = timezone,
            place = place.trim(),
            notes = notes.trim(),
            isDefaultProfile = isDefaultProfile || (existing?.isDefaultProfile == true),
            isFavorite = isFavorite,
            cachedRawJson = compactJson,
            cachedLagnaName = lagnaLabel,
            cachedMoonRasi = moonLabel,
            cachedNakshatra = nakshatraLabel,
            lastUsedAtEpochMillis = now,
            updatedAtEpochMillis = now
        )

        dao.insertBirthProfile(entityToSave)
    }

    suspend fun setDefaultBirthProfile(id: Long) = withContext(Dispatchers.IO) {
        dao.setDefaultProfileFlag(id)
        dao.touchProfileLastUsed(id, System.currentTimeMillis())
    }

    suspend fun toggleBirthProfileFavorite(id: Long, isFavorite: Boolean) = withContext(Dispatchers.IO) {
        dao.updateProfileFavorite(id, isFavorite, System.currentTimeMillis())
    }

    suspend fun touchBirthProfileUsed(id: Long) = withContext(Dispatchers.IO) {
        dao.touchProfileLastUsed(id, System.currentTimeMillis())
    }

    suspend fun deleteBirthProfile(id: Long) = withContext(Dispatchers.IO) {
        dao.deleteBirthProfileById(id)
    }

    suspend fun clearAllOfflineCharts() = withContext(Dispatchers.IO) {
        dao.clearAllOfflineChartData()
    }

    suspend fun saveHoroscope(
        title: String,
        parsed: ParsedHoroscope,
        personName: String = "",
        relationshipTag: String = "Self",
        notes: String = ""
    ): Long = withContext(Dispatchers.IO) {
        val moon = parsed.grahas.firstOrNull { it.id == "moon" }
        val compactJson = HoroscopeResponseParser.toCompactStorageJson(parsed)
        val displayTitle = title.ifBlank {
            val prefix = personName.trim().ifBlank { parsed.request.place }
            "$prefix • ${parsed.request.place} (${parsed.request.date})"
        }
        val entity = SavedHoroscopeEntity(
            title = displayTitle,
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
            httpStatusCode = parsed.httpStatusCode,
            responseTimeMs = parsed.responseTimeMs,
            personName = personName.trim(),
            relationshipTag = relationshipTag.ifBlank { "Self" },
            notes = notes.trim()
        )
        // Also ensure the profile exists in birth_chart_profiles so user never has to re-enter it
        autoSyncProfileWithParsedChart(
            personName = personName.ifBlank { title },
            relationshipTag = relationshipTag,
            parsed = parsed
        )
        dao.insertHoroscope(entity)
    }

    suspend fun parseSavedEntity(entity: SavedHoroscopeEntity): ParsedHoroscope = withContext(Dispatchers.Default) {
        val req = HoroscopeRequest(
            date = entity.date,
            time = entity.time,
            latitude = entity.latitude,
            longitude = entity.longitude,
            timezone = entity.timezone,
            place = entity.place
        )
        HoroscopeResponseParser.parse(
            request = req,
            rawJson = entity.rawJsonResponse,
            httpStatusCode = entity.httpStatusCode,
            responseTimeMs = entity.responseTimeMs
        )
    }

    suspend fun deleteSavedHoroscope(id: Long) = withContext(Dispatchers.IO) {
        dao.deleteHoroscopeById(id)
    }

    suspend fun toggleSavedHoroscopeFavorite(id: Long, isFavorite: Boolean) = withContext(Dispatchers.IO) {
        dao.updateSavedHoroscopeFavorite(id, isFavorite)
    }

    suspend fun toggleBphsVerseBookmark(id: Long, isBookmarked: Boolean) = withContext(Dispatchers.IO) {
        dao.updateBphsVerseBookmark(id, isBookmarked)
    }

    suspend fun toggleBrihatSamhitaVerseBookmark(id: Long, isBookmarked: Boolean) = withContext(Dispatchers.IO) {
        dao.updateBrihatSamhitaVerseBookmark(id, isBookmarked)
    }

    suspend fun togglePhaladeepikaVerseBookmark(id: Long, isBookmarked: Boolean) = withContext(Dispatchers.IO) {
        dao.updatePhaladeepikaVerseBookmark(id, isBookmarked)
    }

    suspend fun toggleSaravaliVerseBookmark(id: Long, isBookmarked: Boolean) = withContext(Dispatchers.IO) {
        dao.updateSaravaliVerseBookmark(id, isBookmarked)
    }

    suspend fun toggleJatakaParijataVerseBookmark(id: Long, isBookmarked: Boolean) = withContext(Dispatchers.IO) {
        dao.updateJatakaParijataVerseBookmark(id, isBookmarked)
    }

    suspend fun toggleSarvarthaChintamaniVerseBookmark(id: Long, isBookmarked: Boolean) = withContext(Dispatchers.IO) {
        dao.updateSarvarthaChintamaniVerseBookmark(id, isBookmarked)
    }

    suspend fun toggleUttaraKalamritaVerseBookmark(id: Long, isBookmarked: Boolean) = withContext(Dispatchers.IO) {
        dao.updateUttaraKalamritaVerseBookmark(id, isBookmarked)
    }

    suspend fun toggleJatakaTattvaVerseBookmark(id: Long, isBookmarked: Boolean) = withContext(Dispatchers.IO) {
        dao.updateJatakaTattvaVerseBookmark(id, isBookmarked)
    }

    suspend fun toggleHoraSaraVerseBookmark(id: Long, isBookmarked: Boolean) = withContext(Dispatchers.IO) {
        dao.updateHoraSaraVerseBookmark(id, isBookmarked)
    }

    suspend fun toggleDecaShastraVerseBookmark(id: Long, isBookmarked: Boolean) = withContext(Dispatchers.IO) {
        dao.updateDecaShastraVerseBookmark(id, isBookmarked)
    }
}
