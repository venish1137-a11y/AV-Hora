package com.example.data.local

import android.content.Context
import androidx.room.Dao
import androidx.room.Database
import androidx.room.Entity
import androidx.room.Insert
import androidx.room.OnConflictStrategy
import androidx.room.PrimaryKey
import androidx.room.Query
import androidx.room.Room
import androidx.room.RoomDatabase
import androidx.room.Transaction
import androidx.room.Update
import androidx.room.migration.Migration
import androidx.sqlite.db.SupportSQLiteDatabase
import kotlinx.coroutines.flow.Flow

/**
 * Dedicated Room entity for storing user birth chart profiles offline on the device
 * so users never have to re-enter birth details (Name, Date, Time, Place, Lat/Lon, Timezone),
 * and can load their full Vedic Kundli offline via the embedded cached ephemeris payload.
 */
@Entity(tableName = "birth_chart_profiles")
data class BirthChartProfileEntity(
    @PrimaryKey(autoGenerate = true) val id: Long = 0,
    val name: String,
    val relationshipTag: String = "Self",
    val date: String,
    val time: String,
    val latitude: Double,
    val longitude: Double,
    val timezone: Double,
    val place: String,
    val notes: String = "",
    val isDefaultProfile: Boolean = false,
    val isFavorite: Boolean = false,
    val cachedRawJson: String = "",
    val cachedLagnaName: String = "",
    val cachedMoonRasi: String = "",
    val cachedNakshatra: String = "",
    val lastUsedAtEpochMillis: Long = System.currentTimeMillis(),
    val updatedAtEpochMillis: Long = System.currentTimeMillis()
)

@Entity(tableName = "saved_horoscopes")
data class SavedHoroscopeEntity(
    @PrimaryKey(autoGenerate = true) val id: Long = 0,
    val title: String,
    val date: String,
    val time: String,
    val latitude: Double,
    val longitude: Double,
    val timezone: Double,
    val place: String,
    val rawJsonResponse: String,
    val lagnaName: String,
    val moonRasiName: String,
    val nakshatraName: String,
    val httpStatusCode: Int,
    val responseTimeMs: Long,
    val savedAtEpochMillis: Long = System.currentTimeMillis(),
    val personName: String = "",
    val relationshipTag: String = "Self",
    val notes: String = "",
    val isFavorite: Boolean = false
)

@Dao
interface HoroscopeDao {
    // ==================== OFFLINE BIRTH CHART PROFILES ====================

    @Query(
        "SELECT id, name, relationshipTag, date, time, latitude, longitude, timezone, place, notes, " +
            "isDefaultProfile, isFavorite, SUBSTR(cachedRawJson, 1, 32000) AS cachedRawJson, " +
            "cachedLagnaName, cachedMoonRasi, cachedNakshatra, lastUsedAtEpochMillis, updatedAtEpochMillis " +
            "FROM birth_chart_profiles " +
            "ORDER BY isDefaultProfile DESC, isFavorite DESC, lastUsedAtEpochMillis DESC"
    )
    fun getAllBirthProfiles(): Flow<List<BirthChartProfileEntity>>

    @Query("SELECT COUNT(*) FROM birth_chart_profiles")
    suspend fun getBirthProfilesCount(): Int

    @Query(
        "SELECT * FROM birth_chart_profiles " +
            "ORDER BY isDefaultProfile DESC, lastUsedAtEpochMillis DESC LIMIT 1"
    )
    suspend fun getDefaultOrLatestBirthProfile(): BirthChartProfileEntity?

    @Query("SELECT * FROM birth_chart_profiles WHERE id = :id LIMIT 1")
    suspend fun getBirthProfileById(id: Long): BirthChartProfileEntity?

    @Query(
        "SELECT * FROM birth_chart_profiles " +
            "WHERE date = :date AND time = :time AND LOWER(place) = LOWER(:place) " +
            "ORDER BY updatedAtEpochMillis DESC LIMIT 1"
    )
    suspend fun findMatchingBirthProfile(date: String, time: String, place: String): BirthChartProfileEntity?

    @Query(
        "SELECT * FROM birth_chart_profiles " +
            "WHERE LOWER(name) = LOWER(:name) AND date = :date AND time = :time " +
            "ORDER BY updatedAtEpochMillis DESC LIMIT 1"
    )
    suspend fun findProfileByNameAndBirthTime(name: String, date: String, time: String): BirthChartProfileEntity?

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun insertBirthProfile(profile: BirthChartProfileEntity): Long

    @Update
    suspend fun updateBirthProfile(profile: BirthChartProfileEntity)

    @Query("UPDATE birth_chart_profiles SET isDefaultProfile = 0")
    suspend fun clearAllDefaultProfileFlags()

    @Query("UPDATE birth_chart_profiles SET isDefaultProfile = CASE WHEN id = :id THEN 1 ELSE 0 END")
    suspend fun setDefaultProfileFlag(id: Long)

    @Query(
        "UPDATE birth_chart_profiles " +
            "SET isFavorite = :isFavorite, updatedAtEpochMillis = :updatedAt " +
            "WHERE id = :id"
    )
    suspend fun updateProfileFavorite(
        id: Long,
        isFavorite: Boolean,
        updatedAt: Long = System.currentTimeMillis()
    )

    @Query(
        "UPDATE birth_chart_profiles " +
            "SET lastUsedAtEpochMillis = :timestamp " +
            "WHERE id = :id"
    )
    suspend fun touchProfileLastUsed(id: Long, timestamp: Long = System.currentTimeMillis())

    @Query("DELETE FROM birth_chart_profiles WHERE id = :id")
    suspend fun deleteBirthProfileById(id: Long)

    @Query("DELETE FROM birth_chart_profiles")
    suspend fun deleteAllBirthProfiles()

    // ==================== SAVED HOROSCOPE SNAPSHOTS ====================

    @Query(
        "SELECT id, title, date, time, latitude, longitude, timezone, place, " +
            "SUBSTR(rawJsonResponse, 1, 32000) AS rawJsonResponse, " +
            "lagnaName, moonRasiName, nakshatraName, httpStatusCode, responseTimeMs, savedAtEpochMillis, " +
            "personName, relationshipTag, notes, isFavorite " +
            "FROM saved_horoscopes ORDER BY isFavorite DESC, savedAtEpochMillis DESC"
    )
    fun getAllSavedHoroscopes(): Flow<List<SavedHoroscopeEntity>>

    @Query(
        "SELECT * FROM saved_horoscopes " +
            "WHERE date = :date AND time = :time AND LOWER(place) = LOWER(:place) " +
            "ORDER BY savedAtEpochMillis DESC LIMIT 1"
    )
    suspend fun findCachedHoroscopeByDetails(date: String, time: String, place: String): SavedHoroscopeEntity?

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun insertHoroscope(entity: SavedHoroscopeEntity): Long

    @Query("UPDATE saved_horoscopes SET isFavorite = :isFavorite WHERE id = :id")
    suspend fun updateSavedHoroscopeFavorite(id: Long, isFavorite: Boolean)

    @Query("DELETE FROM saved_horoscopes WHERE id = :id")
    suspend fun deleteHoroscopeById(id: Long)

    @Query("DELETE FROM saved_horoscopes")
    suspend fun deleteAllSavedHoroscopes()

    @Transaction
    suspend fun clearAllOfflineChartData() {
        deleteAllBirthProfiles()
        deleteAllSavedHoroscopes()
    }

    // ==================== BRIHAT PARASHARA HORA SHASTRA (BPHS) TRILINGUAL DATABASE ====================

    @Query("SELECT * FROM bphs_shastra_verses ORDER BY chapterNumber ASC, id ASC")
    fun getAllBphsVerses(): Flow<List<BphsShlokaEntity>>

    @Query("SELECT COUNT(*) FROM bphs_shastra_verses")
    suspend fun getBphsVersesCount(): Int

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun insertBphsVerses(verses: List<BphsShlokaEntity>)

    @Query("UPDATE bphs_shastra_verses SET isBookmarked = :isBookmarked WHERE id = :id")
    suspend fun updateBphsVerseBookmark(id: Long, isBookmarked: Boolean)

    // ==================== BRIHAT SAMHITA SHASTRA (VARAHAMIHIRA) TRILINGUAL DATABASE ====================

    @Query("SELECT * FROM brihat_samhita_verses ORDER BY chapterNumber ASC, id ASC")
    fun getAllBrihatSamhitaVerses(): Flow<List<BrihatSamhitaShlokaEntity>>

    @Query("SELECT COUNT(*) FROM brihat_samhita_verses")
    suspend fun getBrihatSamhitaVersesCount(): Int

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun insertBrihatSamhitaVerses(verses: List<BrihatSamhitaShlokaEntity>)

    @Query("UPDATE brihat_samhita_verses SET isBookmarked = :isBookmarked WHERE id = :id")
    suspend fun updateBrihatSamhitaVerseBookmark(id: Long, isBookmarked: Boolean)

    // ==================== PHALADEEPIKA SHASTRA (MANTRESHVARA) TRILINGUAL DATABASE ====================

    @Query("SELECT * FROM phaladeepika_shastra_verses ORDER BY chapterNumber ASC, id ASC")
    fun getAllPhaladeepikaVerses(): Flow<List<PhaladeepikaShlokaEntity>>

    @Query("SELECT COUNT(*) FROM phaladeepika_shastra_verses")
    suspend fun getPhaladeepikaVersesCount(): Int

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun insertPhaladeepikaVerses(verses: List<PhaladeepikaShlokaEntity>)

    @Query("UPDATE phaladeepika_shastra_verses SET isBookmarked = :isBookmarked WHERE id = :id")
    suspend fun updatePhaladeepikaVerseBookmark(id: Long, isBookmarked: Boolean)

    // ==================== SARAVALI SHASTRA (KALYANAVARMA) TRILINGUAL DATABASE ====================

    @Query("SELECT * FROM saravali_shastra_verses ORDER BY chapterNumber ASC, id ASC")
    fun getAllSaravaliVerses(): Flow<List<SaravaliShlokaEntity>>

    @Query("SELECT COUNT(*) FROM saravali_shastra_verses")
    suspend fun getSaravaliVersesCount(): Int

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun insertSaravaliVerses(verses: List<SaravaliShlokaEntity>)

    @Query("UPDATE saravali_shastra_verses SET isBookmarked = :isBookmarked WHERE id = :id")
    suspend fun updateSaravaliVerseBookmark(id: Long, isBookmarked: Boolean)

    // ==================== JATAKA PARIJATA SHASTRA (VAIDYANATHA DIKSHITA) TRILINGUAL DATABASE ====================

    @Query("SELECT * FROM jataka_parijata_shastra_verses ORDER BY chapterNumber ASC, id ASC")
    fun getAllJatakaParijataVerses(): Flow<List<JatakaParijataShlokaEntity>>

    @Query("SELECT COUNT(*) FROM jataka_parijata_shastra_verses")
    suspend fun getJatakaParijataVersesCount(): Int

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun insertJatakaParijataVerses(verses: List<JatakaParijataShlokaEntity>)

    @Query("UPDATE jataka_parijata_shastra_verses SET isBookmarked = :isBookmarked WHERE id = :id")
    suspend fun updateJatakaParijataVerseBookmark(id: Long, isBookmarked: Boolean)

    // ==================== SARVARTHA CHINTAMANI SHASTRA (VENKATESHA DAIVAJNA) TRILINGUAL DATABASE ====================

    @Query("SELECT * FROM sarvartha_chintamani_shastra_verses ORDER BY chapterNumber ASC, id ASC")
    fun getAllSarvarthaChintamaniVerses(): Flow<List<SarvarthaChintamaniShlokaEntity>>

    @Query("SELECT COUNT(*) FROM sarvartha_chintamani_shastra_verses")
    suspend fun getSarvarthaChintamaniVersesCount(): Int

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun insertSarvarthaChintamaniVerses(verses: List<SarvarthaChintamaniShlokaEntity>)

    @Query("UPDATE sarvartha_chintamani_shastra_verses SET isBookmarked = :isBookmarked WHERE id = :id")
    suspend fun updateSarvarthaChintamaniVerseBookmark(id: Long, isBookmarked: Boolean)

    // ==================== UTTARA KALAMRITA SHASTRA (MAHAKAVI KALIDASA) TRILINGUAL DATABASE ====================

    @Query("SELECT * FROM uttara_kalamrita_shastra_verses ORDER BY chapterNumber ASC, id ASC")
    fun getAllUttaraKalamritaVerses(): Flow<List<UttaraKalamritaShlokaEntity>>

    @Query("SELECT COUNT(*) FROM uttara_kalamrita_shastra_verses")
    suspend fun getUttaraKalamritaVersesCount(): Int

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun insertUttaraKalamritaVerses(verses: List<UttaraKalamritaShlokaEntity>)

    @Query("UPDATE uttara_kalamrita_shastra_verses SET isBookmarked = :isBookmarked WHERE id = :id")
    suspend fun updateUttaraKalamritaVerseBookmark(id: Long, isBookmarked: Boolean)

    // ==================== JATAKA TATTVA SHASTRA (ACHARYA MAHADEVA PATHAKA) TRILINGUAL DATABASE ====================

    @Query("SELECT * FROM jataka_tattva_shastra_verses ORDER BY chapterNumber ASC, id ASC")
    fun getAllJatakaTattvaVerses(): Flow<List<JatakaTattvaShlokaEntity>>

    @Query("SELECT COUNT(*) FROM jataka_tattva_shastra_verses")
    suspend fun getJatakaTattvaVersesCount(): Int

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun insertJatakaTattvaVerses(verses: List<JatakaTattvaShlokaEntity>)

    @Query("UPDATE jataka_tattva_shastra_verses SET isBookmarked = :isBookmarked WHERE id = :id")
    suspend fun updateJatakaTattvaVerseBookmark(id: Long, isBookmarked: Boolean)

    // ==================== HORA SARA SHASTRA (ACHARYA PRITHUYASHAS) TRILINGUAL DATABASE ====================

    @Query("SELECT * FROM hora_sara_shastra_verses ORDER BY chapterNumber ASC, id ASC")
    fun getAllHoraSaraVerses(): Flow<List<HoraSaraShlokaEntity>>

    @Query("SELECT COUNT(*) FROM hora_sara_shastra_verses")
    suspend fun getHoraSaraVersesCount(): Int

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun insertHoraSaraVerses(verses: List<HoraSaraShlokaEntity>)

    @Query("UPDATE hora_sara_shastra_verses SET isBookmarked = :isBookmarked WHERE id = :id")
    suspend fun updateHoraSaraVerseBookmark(id: Long, isBookmarked: Boolean)

    // ==================== 10 CANONICAL JYOTISH SHASTRAS (BHAVA KUTUHALA TO MANASAGARI) TRILINGUAL DATABASE ====================

    @Query("SELECT * FROM canonical_ten_shastra_verses ORDER BY granthaOrder ASC, chapterNumber ASC, id ASC")
    fun getAllDecaShastraVerses(): Flow<List<CanonicalShastraVerseEntity>>

    @Query("SELECT COUNT(*) FROM canonical_ten_shastra_verses WHERE granthaCode = :granthaCode")
    suspend fun getDecaShastraCountByGrantha(granthaCode: String): Int

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun insertDecaShastraVerses(verses: List<CanonicalShastraVerseEntity>)

    @Query("UPDATE canonical_ten_shastra_verses SET isBookmarked = :isBookmarked WHERE id = :id")
    suspend fun updateDecaShastraVerseBookmark(id: Long, isBookmarked: Boolean)
}

/**
 * Room Entity storing canonical chapters and shlokas from Maharshi Parashara's
 * Brihat Parashara Hora Shastra (बृहत्पाराशरहोराशास्त्रम्) in Sanskrit, Hindi, and English.
 */
@Entity(tableName = "bphs_shastra_verses")
data class BphsShlokaEntity(
    @PrimaryKey(autoGenerate = true) val id: Long = 0,
    val khandaCode: String,          // "PURVA_KHANDA" or "UTTARA_KHANDA"
    val chapterNumber: Int,          // Canonical BPHS Adhyaya number (1..97)
    val verseReference: String,      // e.g. "Adhyaya 3 • Shlokas 11–22"
    val domainCategory: String,      // e.g. "GRAHA_SWARUPA", "RASI_BHAVA", "SHODASHAVARGA", etc.
    val titleSanskrit: String,       // Devanagari Sanskrit Adhyaya title
    val titleHindi: String,          // Hindi Adhyaya title
    val titleEnglish: String,        // English Adhyaya title
    val shlokaSanskrit: String,      // Original Sanskrit Shloka (Devanagari + IAST transliteration)
    val arthHindi: String,           // Complete Hindi translation & commentary (भावार्थ)
    val meaningEnglish: String,      // Complete English translation & technical commentary
    val chartRuleKey: String,        // Key used to dynamically evaluate this BPHS sutra against the active birth chart
    val isBookmarked: Boolean = false
)

/**
 * Room Entity storing canonical chapters and shlokas from Acharya Varahamihira's
 * Brihat Samhita (बृहत्संहिता) in Sanskrit, Hindi, and English.
 */
@Entity(tableName = "brihat_samhita_verses")
data class BrihatSamhitaShlokaEntity(
    @PrimaryKey(autoGenerate = true) val id: Long = 0,
    val vibhagaCode: String,         // "GRAHA_CHARA", "SAMHITA_VASTU", or "JATAKA_GOCHARA"
    val chapterNumber: Int,          // Canonical Brihat Samhita Adhyaya number (1..106)
    val verseReference: String,      // e.g. "Adhyaya 15 • Shlokas 1–31"
    val domainCategory: String,      // e.g. "DAIVAJNA_TANTRA", "GRAHA_CHARA", "NAKSHATRA_VYUHA", etc.
    val titleSanskrit: String,       // Devanagari Sanskrit Adhyaya title
    val titleHindi: String,          // Hindi Adhyaya title
    val titleEnglish: String,        // English Adhyaya title
    val shlokaSanskrit: String,      // Original Sanskrit Shloka (Devanagari + IAST transliteration)
    val arthHindi: String,           // Complete Hindi translation & commentary (भावार्थ)
    val meaningEnglish: String,      // Complete English translation & technical commentary
    val chartRuleKey: String,        // Key used to dynamically evaluate this Brihat Samhita sutra against the active birth chart
    val isBookmarked: Boolean = false
)

/**
 * Room Entity storing canonical chapters and shlokas from Acharya Mantreshwara's
 * Phaladeepika (फलदीपिका — On Strength, Livelihood and Yogas) in Sanskrit, Hindi, and English.
 */
@Entity(tableName = "phaladeepika_shastra_verses")
data class PhaladeepikaShlokaEntity(
    @PrimaryKey(autoGenerate = true) val id: Long = 0,
    val skandhaCode: String,         // "STRENGTH_LIVELIHOOD", "YOGAS_RAJAYOGA", or "BHAVA_DASHA_GOCHARA"
    val chapterNumber: Int,          // Canonical Phaladeepika Adhyaya number (1..28)
    val verseReference: String,      // e.g. "Adhyaya 5 • Shlokas 1–9"
    val domainCategory: String,      // e.g. "BALA_VARGA", "KARMA_JIVA", "YOGA_VIPARITA", etc.
    val titleSanskrit: String,       // Devanagari Sanskrit Adhyaya title
    val titleHindi: String,          // Hindi Adhyaya title
    val titleEnglish: String,        // English Adhyaya title
    val shlokaSanskrit: String,      // Original Sanskrit Shloka (Devanagari + IAST transliteration)
    val arthHindi: String,           // Complete Hindi translation & commentary (भावार्थ)
    val meaningEnglish: String,      // Complete English translation & technical commentary
    val chartRuleKey: String,        // Key used to dynamically evaluate this Phaladeepika sutra against the active birth chart
    val isBookmarked: Boolean = false
)

/**
 * Room Entity storing canonical chapters and shlokas from King Kalyanavarma's
 * Saravali (सारावली — Great Compendium of Conjunctions & Jataka Shastra, 55 Adhyayas)
 * in Sanskrit, Hindi, and English.
 */
@Entity(tableName = "saravali_shastra_verses")
data class SaravaliShlokaEntity(
    @PrimaryKey(autoGenerate = true) val id: Long = 0,
    val skandhaCode: String,         // "FUNDAMENTALS_CONJUNCTIONS", "DRISHTI_VARGA_BHAVA", or "RAJAYOGA_DASHA_MULA"
    val chapterNumber: Int,          // Canonical Saravali Adhyaya number (1..55)
    val verseReference: String,      // e.g. "Adhyaya 15 • Shlokas 1–42"
    val domainCategory: String,      // e.g. "DWIGRAHA_YUTI", "BAhugraha_YUTI", "CHANDRA_DRISHTI", etc.
    val titleSanskrit: String,       // Devanagari Sanskrit Adhyaya title
    val titleHindi: String,          // Hindi Adhyaya title
    val titleEnglish: String,        // English Adhyaya title
    val shlokaSanskrit: String,      // Original Sanskrit Shloka (Devanagari + IAST transliteration)
    val arthHindi: String,           // Complete Hindi translation & commentary (भावार्थ)
    val meaningEnglish: String,      // Complete English translation & technical commentary
    val chartRuleKey: String,        // Key used to dynamically evaluate this Saravali sutra against the active birth chart
    val isBookmarked: Boolean = false
)

/**
 * Room Entity storing canonical chapters and shlokas from Acharya Vaidyanatha Dikshita's
 * Jataka Parijata (जातकपारिजातः — Houses, Royal Yogas, Longevity and Kalachakra, 18 Adhyayas)
 * in Sanskrit, Hindi, and English.
 */
@Entity(tableName = "jataka_parijata_shastra_verses")
data class JatakaParijataShlokaEntity(
    @PrimaryKey(autoGenerate = true) val id: Long = 0,
    val skandhaCode: String,         // "RASI_BALA_AYURDAYA", "RAJAYOGA_NABHASA_CHANDRA", or "DWADASHABHAVA_KALACHAKRA"
    val chapterNumber: Int,          // Canonical Jataka Parijata Adhyaya number (1..18)
    val verseReference: String,      // e.g. "Adhyaya 7 • Shlokas 1–182"
    val domainCategory: String,      // e.g. "RASI_PARIJATADI_VARGA", "AYURDAYA_MARAKA", "ROYAL_RAJAYOGAS", etc.
    val titleSanskrit: String,       // Devanagari Sanskrit Adhyaya title
    val titleHindi: String,          // Hindi Adhyaya title
    val titleEnglish: String,        // English Adhyaya title
    val shlokaSanskrit: String,      // Original Sanskrit Shloka (Devanagari + IAST transliteration)
    val arthHindi: String,           // Complete Hindi translation & commentary (भावार्थ)
    val meaningEnglish: String,      // Complete English translation & technical commentary
    val chartRuleKey: String,        // Key used to dynamically evaluate this Jataka Parijata sutra against the active birth chart
    val isBookmarked: Boolean = false
)

/**
 * Room Entity storing canonical chapters and shlokas from Acharya Venkatesha Daivajna's
 * Sarvartha Chintamani (सर्वार्थचिन्तामणिः — House-by-House Results, Longevity and Dashas, 16 Adhyayas)
 * in Sanskrit, Hindi, and English.
 */
@Entity(tableName = "sarvartha_chintamani_shastra_verses")
data class SarvarthaChintamaniShlokaEntity(
    @PrimaryKey(autoGenerate = true) val id: Long = 0,
    val skandhaCode: String,         // "PRATHAMA_SHADBHAVA", "SAPTAMADI_SHADBHAVA", or "AYURDAYA_DASHA_RAJAYOGA"
    val chapterNumber: Int,          // Canonical Sarvartha Chintamani Adhyaya number (1..16)
    val verseReference: String,      // e.g. "Adhyaya 2 • Shlokas 1–132"
    val domainCategory: String,      // e.g. "BHAVA_1_2_TANU_DHANA", "BHAVA_9_10_DHARMA_KARMA", "AYURDAYA_DASHA", etc.
    val titleSanskrit: String,       // Devanagari Sanskrit Adhyaya title
    val titleHindi: String,          // Hindi Adhyaya title
    val titleEnglish: String,        // English Adhyaya title
    val shlokaSanskrit: String,      // Original Sanskrit Shloka (Devanagari + IAST transliteration)
    val arthHindi: String,           // Complete Hindi translation & commentary (भावार्थ)
    val meaningEnglish: String,      // Complete English translation & technical commentary
    val chartRuleKey: String,        // Key used to dynamically evaluate this Sarvartha Chintamani sutra against the active birth chart
    val isBookmarked: Boolean = false
)

/**
 * Room Entity storing canonical chapters and shlokas from Mahakavi Kalidasa's
 * Uttara Kalamrita (उत्तरकालामृतम् — Kalidasa's Book of Birth Charts and Planet Periods,
 * Prathama & Dwitiya Khanda) in Sanskrit, Hindi, and English.
 */
@Entity(tableName = "uttara_kalamrita_shastra_verses")
data class UttaraKalamritaShlokaEntity(
    @PrimaryKey(autoGenerate = true) val id: Long = 0,
    val khandaCode: String,          // "PRATHAMA_KHANDA_PHALA", "PRATHAMA_KHANDA_KARAKATVA", or "DWITIYA_KHANDA_DASHA_KOTA"
    val chapterNumber: Int,          // Canonical Uttara Kalamrita Kahandam / Section number (1..16)
    val verseReference: String,      // e.g. "Prathama Khanda • Kahandam 2 • Shlokas 1–18"
    val domainCategory: String,      // e.g. "LAGNA_ARUDHA_UPAPADA", "VAKRA_UCHCHA_RAJAYOGA", "BHAVA_GRAHA_KARAKATVA", etc.
    val titleSanskrit: String,       // Devanagari Sanskrit Kahandam title
    val titleHindi: String,          // Hindi Kahandam title
    val titleEnglish: String,        // English Kahandam title
    val shlokaSanskrit: String,      // Original Sanskrit Shloka (Devanagari + IAST transliteration)
    val arthHindi: String,           // Complete Hindi translation & commentary (भावार्थ)
    val meaningEnglish: String,      // Complete English translation & technical commentary
    val chartRuleKey: String,        // Key used to dynamically evaluate this Uttara Kalamrita sutra against the active birth chart
    val isBookmarked: Boolean = false
)

/**
 * Room Entity storing canonical Tattvas and aphoristic Sanskrit Sutras from Acharya Mahadeva Pathaka's
 * Jataka Tattva (जातकतत्त्वम् — A Book on Birth Charts in Short Sutras by Mahadeva, 5 Tattvas:
 * Sanjna, Sutika, Prakirna, Stri-Jataka & Dasha Tattva) in Sanskrit, Hindi, and English.
 */
@Entity(tableName = "jataka_tattva_shastra_verses")
data class JatakaTattvaShlokaEntity(
    @PrimaryKey(autoGenerate = true) val id: Long = 0,
    val tattvaCode: String,          // "SANJNA_SUTIKA_TATTVA", "PRAKIRNA_BHAVA_TATTVA", or "RAJAYOGA_STRI_DASHA_TATTVA"
    val chapterNumber: Int,          // Canonical Jataka Tattva Prakasha / Sutra Cluster number (1..16)
    val verseReference: String,      // e.g. "Prakirna Tattva (III) • Viveka 2 • Sutras B.1–B.48"
    val domainCategory: String,      // e.g. "SANJNA_SUTIKA_AYUS", "DHANA_SAHAJA_SUKHA", "PUTRA_ROGA_KALATRA", etc.
    val titleSanskrit: String,       // Devanagari Sanskrit Tattva / Viveka title
    val titleHindi: String,          // Hindi Tattva / Viveka title
    val titleEnglish: String,        // English Tattva / Viveka title
    val shlokaSanskrit: String,      // Original Sanskrit Sutras & Shlokas (Devanagari + IAST transliteration)
    val arthHindi: String,           // Complete Hindi translation & commentary (भावार्थ)
    val meaningEnglish: String,      // Complete English translation & technical commentary
    val chartRuleKey: String,        // Key used to dynamically evaluate this Jataka Tattva sutra cluster against the active birth chart
    val isBookmarked: Boolean = false
)

/**
 * Room Entity storing canonical Adhyayas and Shlokas from Acharya Prithuyashas's (son of Varahamihira)
 * Hora Sara (होरासारः — A Book on Birth Astrology Attributed to Prithuyashas, 32 Adhyayas)
 * in Sanskrit, Hindi, and English.
 */
@Entity(tableName = "hora_sara_shastra_verses")
data class HoraSaraShlokaEntity(
    @PrimaryKey(autoGenerate = true) val id: Long = 0,
    val skandhaCode: String,         // "RASI_AYURDAYA_ARISTHA", "GRAHA_BHAVA_PHALA", or "CHANDRA_RAJAYOGA_NAKSHATRA_STRI"
    val chapterNumber: Int,          // Canonical Hora Sara Adhyaya / Cluster number (1..16 covering Adhyayas 1..32)
    val verseReference: String,      // e.g. "Adhyaya 19 • Shlokas 1–38"
    val domainCategory: String,      // e.g. "RASI_SUTIKA_AYUS", "GRAHA_12_BHAVA", "KENDRA_BHAVESHA_YUTI", etc.
    val titleSanskrit: String,       // Devanagari Sanskrit Adhyaya title
    val titleHindi: String,          // Hindi Adhyaya title
    val titleEnglish: String,        // English Adhyaya title
    val shlokaSanskrit: String,      // Original Sanskrit Shlokas (Devanagari + IAST transliteration)
    val arthHindi: String,           // Complete Hindi translation & commentary (भावार्थ)
    val meaningEnglish: String,      // Complete English translation & technical commentary
    val chartRuleKey: String,        // Key used to dynamically evaluate this Hora Sara adhyaya against the active birth chart
    val isBookmarked: Boolean = false
)

/**
 * Room Entity storing canonical Adhyayas, Sutras, and Shlokas for the 10 Classical Jyotish Shastras:
 * 1. Bhava Kutuhala (Jivanatha Daivajna)
 * 2. Jaimini Sutras (Upadesa Sutras, Adhyayas 1 & 2 by Maharshi Jaimini)
 * 3. Laghu Parashari (Ududaya Pradipa: Functional Lords, Raja Yoga & Maraka Rules)
 * 4. Laghu Jataka (Acharya Varahamihira's Short Book of Birth Astrology)
 * 5. Vriddha Yavana Jataka, Vol 2 (Minaraja, Chapters 40–71)
 * 6. Jatakabharana (Dhundhiraja Daivajna: Birth Years, Houses, Yogas & Dashas)
 * 7. Jataka Alankara (Ganesa Daivajna: Ornate Verse on Birth Charts)
 * 8. Chamatkara Chintamani (Narayana Bhatta: Planets in 12 Houses)
 * 9. Bhrigu Sutram (Maharshi Bhrigu: Short Sutras on Planets in 12 Houses)
 * 10. Manasagari (Kalyanaji / Manasagara: Birth Details, House Lords, Yogas & Dashas)
 * in Sanskrit, Hindi, and English.
 */
@Entity(tableName = "canonical_ten_shastra_verses")
data class CanonicalShastraVerseEntity(
    @PrimaryKey(autoGenerate = true) val id: Long = 0,
    val granthaCode: String,         // e.g. "BHAVA_KUTUHALA", "JAIMINI_SUTRAS", "LAGHU_PARASHARI", etc.
    val granthaOrder: Int,           // 1..10 ordering across the 10 Shastras
    val skandhaCode: String,         // Sub-division / Khanda / Adhyaya group code
    val chapterNumber: Int,          // Canonical Adhyaya / Sutra / Section number
    val verseReference: String,      // e.g. "Adhyaya 1 • Pada 1 • Sutras 1.1.1–1.1.32"
    val domainCategory: String,      // Domain filter code within the Grantha
    val titleSanskrit: String,       // Devanagari Sanskrit Adhyaya / Sutra title
    val titleHindi: String,          // Hindi Adhyaya / Sutra title
    val titleEnglish: String,        // English Adhyaya / Sutra title
    val shlokaSanskrit: String,      // Original Sanskrit Shlokas / Sutras (Devanagari + IAST transliteration)
    val arthHindi: String,           // Complete Hindi translation & commentary (भावार्थ)
    val meaningEnglish: String,      // Complete English translation & technical commentary
    val chartRuleKey: String,        // Key used to dynamically evaluate this verse/sutra against the active birth chart
    val isBookmarked: Boolean = false
)

@Database(
    entities = [
        SavedHoroscopeEntity::class,
        BirthChartProfileEntity::class,
        BphsShlokaEntity::class,
        BrihatSamhitaShlokaEntity::class,
        PhaladeepikaShlokaEntity::class,
        SaravaliShlokaEntity::class,
        JatakaParijataShlokaEntity::class,
        SarvarthaChintamaniShlokaEntity::class,
        UttaraKalamritaShlokaEntity::class,
        JatakaTattvaShlokaEntity::class,
        HoraSaraShlokaEntity::class,
        CanonicalShastraVerseEntity::class
    ],
    version = 19,
    exportSchema = false
)
abstract class AppDatabase : RoomDatabase() {
    abstract fun horoscopeDao(): HoroscopeDao

    companion object {
        @Volatile
        private var INSTANCE: AppDatabase? = null

        val MIGRATION_18_19 = object : Migration(18, 19) {
            override fun migrate(db: SupportSQLiteDatabase) {
                db.execSQL("DELETE FROM birth_chart_profiles")
                db.execSQL("DELETE FROM saved_horoscopes")
            }
        }

        fun getInstance(context: Context): AppDatabase {
            return INSTANCE ?: synchronized(this) {
                val instance = Room.databaseBuilder(
                    context.applicationContext,
                    AppDatabase::class.java,
                    "jagannatha_hora_cache.db"
                )
                    .addMigrations(MIGRATION_18_19)
                    .fallbackToDestructiveMigration(true)
                    .build()
                INSTANCE = instance
                instance
            }
        }
    }
}
