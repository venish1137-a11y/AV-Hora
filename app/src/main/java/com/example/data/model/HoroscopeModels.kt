package com.example.data.model

import androidx.compose.runtime.compositionLocalOf
import com.squareup.moshi.Json
import com.squareup.moshi.JsonClass

@JsonClass(generateAdapter = true)
data class HoroscopeRequest(
    @param:Json(name = "date") val date: String = "1990-01-01",
    @param:Json(name = "time") val time: String = "06:30:00",
    @param:Json(name = "latitude") val latitude: Double = 12.9716,
    @param:Json(name = "longitude") val longitude: Double = 77.5946,
    @param:Json(name = "timezone") val timezone: Double = 5.5,
    @param:Json(name = "place") val place: String = "Bengaluru"
) {
    fun toCurlCommand(endpointUrl: String): String {
        val safePlace = place
            .replace("\\", "\\\\")
            .replace("\"", "\\\"")
            .replace("'", "'\\''")
        val safeUrl = endpointUrl.replace("\"", "\\\"")
        return """
            curl -X POST "$safeUrl" \
              -H "Content-Type: application/json" \
              -d '{
                "date": "$date",
                "time": "$time",
                "latitude": $latitude,
                "longitude": $longitude,
                "timezone": $timezone,
                "place": "$safePlace"
              }'
        """.trimIndent()
    }
}

data class CityPreset(
    val name: String,
    val country: String,
    val latitude: Double,
    val longitude: Double,
    val timezone: Double
)

val DEFAULT_CITY_PRESETS = listOf(
    CityPreset("Bengaluru", "India", 12.9716, 77.5946, 5.5),
    CityPreset("New Delhi", "India", 28.6139, 77.2090, 5.5),
    CityPreset("Mumbai", "India", 19.0760, 72.8777, 5.5),
    CityPreset("Varanasi", "India", 25.3176, 82.9739, 5.5),
    CityPreset("Ujjain", "India", 23.1765, 75.7885, 5.5),
    CityPreset("Chennai", "India", 13.0827, 80.2707, 5.5),
    CityPreset("Hyderabad", "India", 17.3850, 78.4867, 5.5),
    CityPreset("Kolkata", "India", 22.5726, 88.3639, 5.5),
    CityPreset("Pune", "India", 18.5204, 73.8567, 5.5),
    CityPreset("Ahmedabad", "India", 23.0225, 72.5714, 5.5),
    CityPreset("Jaipur", "India", 26.9124, 75.7873, 5.5),
    CityPreset("Kochi", "India", 9.9312, 76.2673, 5.5),
    CityPreset("Puri", "India", 19.8135, 85.8312, 5.5),
    CityPreset("Haridwar", "India", 29.9457, 78.1642, 5.5),
    CityPreset("Kathmandu", "Nepal", 27.7172, 85.3240, 5.75),
    CityPreset("Colombo", "Sri Lanka", 6.9271, 79.8612, 5.5),
    CityPreset("Dubai", "UAE", 25.2048, 55.2708, 4.0),
    CityPreset("Abu Dhabi", "UAE", 24.4539, 54.3773, 4.0),
    CityPreset("Doha", "Qatar", 25.2854, 51.5310, 3.0),
    CityPreset("London", "UK", 51.5074, -0.1278, 0.0),
    CityPreset("New York", "USA", 40.7128, -74.0060, -5.0),
    CityPreset("San Francisco", "USA", 37.7749, -122.4194, -8.0),
    CityPreset("Los Angeles", "USA", 34.0522, -118.2437, -8.0),
    CityPreset("Chicago", "USA", 41.8781, -87.6298, -6.0),
    CityPreset("Houston", "USA", 29.7604, -95.3698, -6.0),
    CityPreset("Toronto", "Canada", 43.6532, -79.3832, -5.0),
    CityPreset("Vancouver", "Canada", 49.2827, -123.1207, -8.0),
    CityPreset("Paris", "France", 48.8566, 2.3522, 1.0),
    CityPreset("Berlin", "Germany", 52.5200, 13.4050, 1.0),
    CityPreset("Zurich", "Switzerland", 47.3769, 8.5417, 1.0),
    CityPreset("Amsterdam", "Netherlands", 52.3676, 4.9041, 1.0),
    CityPreset("Singapore", "Singapore", 1.3521, 103.8198, 8.0),
    CityPreset("Kuala Lumpur", "Malaysia", 3.1390, 101.6869, 8.0),
    CityPreset("Bangkok", "Thailand", 13.7563, 100.5018, 7.0),
    CityPreset("Hong Kong", "China", 22.3193, 114.1694, 8.0),
    CityPreset("Tokyo", "Japan", 35.6762, 139.6503, 9.0),
    CityPreset("Seoul", "South Korea", 37.5665, 126.9780, 9.0),
    CityPreset("Sydney", "Australia", -33.8688, 151.2093, 10.0),
    CityPreset("Melbourne", "Australia", -37.8136, 144.9631, 10.0),
    CityPreset("Auckland", "New Zealand", -36.8485, 174.7633, 12.0),
    CityPreset("São Paulo", "Brazil", -23.5505, -46.6333, -3.0),
    CityPreset("Johannesburg", "South Africa", -26.2041, 28.0473, 2.0),
    CityPreset("Port Louis", "Mauritius", -20.1609, 57.5012, 4.0),
    CityPreset("Ayodhya", "India", 26.7922, 82.1998, 5.5),
    CityPreset("Rishikesh", "India", 30.0869, 78.2676, 5.5),
    CityPreset("Edinburgh", "UK", 55.9533, -3.1883, 0.0)
)

enum class RasiInfo(
    val number: Int,
    val sanskritName: String,
    val englishName: String,
    val shortCode: String,
    val symbol: String,
    val lord: String,
    val element: String
) {
    ARIES(1, "Mesha", "Aries", "Ar", "♈", "Mars", "Fire"),
    TAURUS(2, "Vrishabha", "Taurus", "Ta", "♉", "Venus", "Earth"),
    GEMINI(3, "Mithuna", "Gemini", "Ge", "♊", "Mercury", "Air"),
    CANCER(4, "Karka", "Cancer", "Cn", "♋", "Moon", "Water"),
    LEO(5, "Simha", "Leo", "Le", "♌", "Sun", "Fire"),
    VIRGO(6, "Kanya", "Virgo", "Vi", "♍", "Mercury", "Earth"),
    LIBRA(7, "Tula", "Libra", "Li", "♎", "Venus", "Air"),
    SCORPIO(8, "Vrischika", "Scorpio", "Sc", "♏", "Mars", "Water"),
    SAGITTARIUS(9, "Dhanu", "Sagittarius", "Sg", "♐", "Jupiter", "Fire"),
    CAPRICORN(10, "Makara", "Capricorn", "Cp", "♑", "Saturn", "Earth"),
    AQUARIUS(11, "Kumbha", "Aquarius", "Aq", "♒", "Saturn", "Air"),
    PISCES(12, "Meena", "Pisces", "Pi", "♓", "Jupiter", "Water");

    companion object {
        fun fromNumber(num: Int): RasiInfo {
            val normalized = ((num - 1).mod(12)) + 1
            return entries.first { it.number == normalized }
        }

        fun fromNameOrNull(text: String?): RasiInfo? {
            if (text.isNullOrBlank()) return null
            val cleaned = text.trim().lowercase()
            cleaned.toIntOrNull()?.let { if (it in 1..12) return fromNumber(it) }
            return entries.firstOrNull { rasi ->
                cleaned == rasi.sanskritName.lowercase() ||
                    cleaned == rasi.englishName.lowercase() ||
                    cleaned == rasi.shortCode.lowercase() ||
                    cleaned.startsWith(rasi.sanskritName.lowercase()) ||
                    cleaned.startsWith(rasi.englishName.lowercase()) ||
                    (rasi == ARIES && cleaned.startsWith("mesh")) ||
                    (rasi == TAURUS && (cleaned.startsWith("vrish") || cleaned.startsWith("rishab"))) ||
                    (rasi == GEMINI && cleaned.startsWith("mith")) ||
                    (rasi == CANCER && (cleaned.startsWith("kark") || cleaned.startsWith("katak"))) ||
                    (rasi == LEO && cleaned.startsWith("simh")) ||
                    (rasi == VIRGO && cleaned.startsWith("kany")) ||
                    (rasi == LIBRA && cleaned.startsWith("tul")) ||
                    (rasi == SCORPIO && (cleaned.startsWith("vrisch") || cleaned.startsWith("vrishch"))) ||
                    (rasi == SAGITTARIUS && cleaned.startsWith("dhan")) ||
                    (rasi == CAPRICORN && cleaned.startsWith("makar")) ||
                    (rasi == AQUARIUS && cleaned.startsWith("kumbh")) ||
                    (rasi == PISCES && cleaned.startsWith("meen"))
            }
        }
    }
}

data class GrahaPosition(
    val id: String,
    val name: String,
    val sanskritName: String,
    val shortLabel: String,
    val symbol: String,
    val rasi: RasiInfo,
    val house: Int, // 1..12 from Lagna
    val degreeInSign: Double?, // 0.0..30.0
    val fullLongitude: Double?, // 0.0..360.0
    val formattedDegree: String,
    val nakshatra: String,
    val nakshatraLord: String,
    val pada: Int?,
    val isRetrograde: Boolean = false,
    val isCombust: Boolean = false,
    val dignity: String = "",
    val karaka: String = "",
    val navamsaRasi: RasiInfo,
    val extraAttributes: Map<String, String> = emptyMap()
)

data class PanchangaSummary(
    val tithi: String = "—",
    val vara: String = "—",
    val nakshatra: String = "—",
    val yoga: String = "—",
    val karana: String = "—",
    val ayanamsa: String = "—",
    val sunrise: String = "—",
    val sunset: String = "—",
    val rasiOfMoon: String = "—",
    val lagnaSummary: String = "—"
)

data class DashaPeriod(
    val lord: String,
    val startDate: String,
    val endDate: String,
    val durationYears: String = "",
    val isCurrent: Boolean = false,
    val subPeriods: List<String> = emptyList()
)

sealed class ApiSection {
    abstract val title: String

    data class KeyValueSection(
        override val title: String,
        val entries: List<Pair<String, String>>
    ) : ApiSection()

    data class TableSection(
        override val title: String,
        val headers: List<String>,
        val rows: List<List<String>>
    ) : ApiSection()
}

data class DivisionalChartData(
    val key: String,
    val code: String,
    val title: String,
    val sanskritSubtitle: String,
    val category: String,
    val lagnaRasi: RasiInfo,
    val houseMap: Map<Int, List<GrahaPosition>>,
    val grahas: List<GrahaPosition>
)

data class ParsedHoroscope(
    val request: HoroscopeRequest,
    val rawJson: String,
    val prettyJson: String,
    val httpStatusCode: Int,
    val responseTimeMs: Long,
    val lagnaRasi: RasiInfo,
    val lagnaDegreeFormatted: String,
    val navamsaLagnaRasi: RasiInfo,
    val grahas: List<GrahaPosition>,
    val rasiHouseMap: Map<Int, List<GrahaPosition>>, // Rasi 1..12 -> Grahas in D1
    val navamsaHouseMap: Map<Int, List<GrahaPosition>>, // Rasi 1..12 -> Grahas in D9
    val panchanga: PanchangaSummary,
    val dashas: List<DashaPeriod>,
    val dynamicSections: List<ApiSection>,
    val divisionalCharts: List<DivisionalChartData> = emptyList(),
    val extraVargas: Map<String, Map<Int, List<String>>> = emptyMap()
)

enum class TerminologyMode(
    val label: String,
    val shortChipLabel: String,
    val description: String
) {
    BILINGUAL(
        label = "Bilingual (Sanskrit + English)",
        shortChipLabel = "Bilingual",
        description = "Shows both Vedic Sanskrit & Global English terms (e.g. Mesha / Aries, Guru / Jupiter)"
    ),
    VEDIC_SANSKRIT(
        label = "Vedic Sanskrit",
        shortChipLabel = "Sanskrit",
        description = "Classical Jyotish Shastra terms (e.g. Mesha Rasi, Guru, Tanu Bhava, Vimshottari)"
    ),
    GLOBAL_ENGLISH(
        label = "Global English",
        shortChipLabel = "English",
        description = "International Western-friendly terms (e.g. Aries Sign, Jupiter, 1st House / Ascendant)"
    );

    fun next(): TerminologyMode {
        val all = entries
        return all[(ordinal + 1) % all.size]
    }
}

val LocalTerminologyMode = compositionLocalOf { TerminologyMode.BILINGUAL }

fun RasiInfo.displayTitle(mode: TerminologyMode): String = when (mode) {
    TerminologyMode.BILINGUAL -> "$sanskritName ($englishName)"
    TerminologyMode.VEDIC_SANSKRIT -> "$sanskritName Rasi"
    TerminologyMode.GLOBAL_ENGLISH -> englishName
}

fun RasiInfo.primaryLabel(mode: TerminologyMode): String = when (mode) {
    TerminologyMode.BILINGUAL -> "$sanskritName • $englishName"
    TerminologyMode.VEDIC_SANSKRIT -> sanskritName
    TerminologyMode.GLOBAL_ENGLISH -> englishName
}

fun GrahaPosition.displayTitle(mode: TerminologyMode): String = when (mode) {
    TerminologyMode.BILINGUAL -> "$name ($sanskritName)"
    TerminologyMode.VEDIC_SANSKRIT -> sanskritName
    TerminologyMode.GLOBAL_ENGLISH -> name
}

fun GrahaPosition.houseLabel(mode: TerminologyMode): String = when (mode) {
    TerminologyMode.BILINGUAL -> "Bhava H$house"
    TerminologyMode.VEDIC_SANSKRIT -> "${sanskritBhavaName(house)} (H$house)"
    TerminologyMode.GLOBAL_ENGLISH -> "House $house"
}

fun sanskritBhavaName(house: Int): String = when (((house - 1).mod(12)) + 1) {
    1 -> "Tanu Bhava"
    2 -> "Dhana Bhava"
    3 -> "Sahaja Bhava"
    4 -> "Sukha Bhava"
    5 -> "Putra Bhava"
    6 -> "Ripu Bhava"
    7 -> "Yuvati Bhava"
    8 -> "Randhra Bhava"
    9 -> "Dharma Bhava"
    10 -> "Karma Bhava"
    11 -> "Labha Bhava"
    12 -> "Vyaya Bhava"
    else -> "Bhava $house"
}

fun englishHouseDomain(house: Int): String = when (((house - 1).mod(12)) + 1) {
    1 -> "1st House (Self & Vitality)"
    2 -> "2nd House (Wealth & Speech)"
    3 -> "3rd House (Courage & Siblings)"
    4 -> "4th House (Home & Peace)"
    5 -> "5th House (Creativity & Progeny)"
    6 -> "6th House (Service & Health)"
    7 -> "7th House (Marriage & Partnerships)"
    8 -> "8th House (Transformation & Longevity)"
    9 -> "9th House (Fortune & Higher Wisdom)"
    10 -> "10th House (Career & Status)"
    11 -> "11th House (Gains & Network)"
    12 -> "12th House (Liberation & Foreign)"
    else -> "House $house"
}

