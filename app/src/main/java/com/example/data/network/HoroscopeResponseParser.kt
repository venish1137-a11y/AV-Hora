package com.example.data.network

import com.example.data.model.ApiSection
import com.example.data.model.DashaPeriod
import com.example.data.model.DivisionalChartData
import com.example.data.model.GrahaPosition
import com.example.data.model.HoroscopeRequest
import com.example.data.model.PanchangaSummary
import com.example.data.model.ParsedHoroscope
import com.example.data.model.RasiInfo
import org.json.JSONArray
import org.json.JSONObject
import java.time.LocalDate
import java.time.format.DateTimeFormatter
import kotlin.math.abs
import kotlin.math.floor

object HoroscopeResponseParser {

    private data class PlanetMeta(
        val id: String,
        val englishName: String,
        val sanskritName: String,
        val shortLabel: String,
        val symbol: String,
        val aliases: Set<String>,
        val exaltedRasi: RasiInfo?,
        val debilitatedRasi: RasiInfo?,
        val ownRasis: Set<RasiInfo>
    )

    private val KNOWN_PLANETS = listOf(
        PlanetMeta(
            id = "lagna",
            englishName = "Ascendant",
            sanskritName = "Lagna",
            shortLabel = "As",
            symbol = "Asc",
            aliases = setOf("ascendant", "lagna", "asc", "as", "1st house", "rising", "udaya lagna"),
            exaltedRasi = null,
            debilitatedRasi = null,
            ownRasis = emptySet()
        ),
        PlanetMeta(
            id = "sun",
            englishName = "Sun",
            sanskritName = "Surya",
            shortLabel = "Su",
            symbol = "☉",
            aliases = setOf("sun", "surya", "su", "sy", "ravi", "aditya"),
            exaltedRasi = RasiInfo.ARIES,
            debilitatedRasi = RasiInfo.LIBRA,
            ownRasis = setOf(RasiInfo.LEO)
        ),
        PlanetMeta(
            id = "moon",
            englishName = "Moon",
            sanskritName = "Chandra",
            shortLabel = "Mo",
            symbol = "☽",
            aliases = setOf("moon", "chandra", "mo", "ch", "soma", "indu"),
            exaltedRasi = RasiInfo.TAURUS,
            debilitatedRasi = RasiInfo.SCORPIO,
            ownRasis = setOf(RasiInfo.CANCER)
        ),
        PlanetMeta(
            id = "mars",
            englishName = "Mars",
            sanskritName = "Mangala",
            shortLabel = "Ma",
            symbol = "♂",
            aliases = setOf("mars", "mangala", "mangal", "ma", "kuja", "bhauma"),
            exaltedRasi = RasiInfo.CAPRICORN,
            debilitatedRasi = RasiInfo.CANCER,
            ownRasis = setOf(RasiInfo.ARIES, RasiInfo.SCORPIO)
        ),
        PlanetMeta(
            id = "mercury",
            englishName = "Mercury",
            sanskritName = "Budha",
            shortLabel = "Me",
            symbol = "☿",
            aliases = setOf("mercury", "budha", "budh", "me", "bu"),
            exaltedRasi = RasiInfo.VIRGO,
            debilitatedRasi = RasiInfo.PISCES,
            ownRasis = setOf(RasiInfo.GEMINI, RasiInfo.VIRGO)
        ),
        PlanetMeta(
            id = "jupiter",
            englishName = "Jupiter",
            sanskritName = "Guru",
            shortLabel = "Ju",
            symbol = "♃",
            aliases = setOf("jupiter", "guru", "ju", "gu", "brihaspati"),
            exaltedRasi = RasiInfo.CANCER,
            debilitatedRasi = RasiInfo.CAPRICORN,
            ownRasis = setOf(RasiInfo.SAGITTARIUS, RasiInfo.PISCES)
        ),
        PlanetMeta(
            id = "venus",
            englishName = "Venus",
            sanskritName = "Shukra",
            shortLabel = "Ve",
            symbol = "♀",
            aliases = setOf("venus", "shukra", "sukra", "ve", "sk"),
            exaltedRasi = RasiInfo.PISCES,
            debilitatedRasi = RasiInfo.VIRGO,
            ownRasis = setOf(RasiInfo.TAURUS, RasiInfo.LIBRA)
        ),
        PlanetMeta(
            id = "saturn",
            englishName = "Saturn",
            sanskritName = "Shani",
            shortLabel = "Sa",
            symbol = "♄",
            aliases = setOf("saturn", "shani", "sani", "sa", "manda"),
            exaltedRasi = RasiInfo.LIBRA,
            debilitatedRasi = RasiInfo.ARIES,
            ownRasis = setOf(RasiInfo.CAPRICORN, RasiInfo.AQUARIUS)
        ),
        PlanetMeta(
            id = "rahu",
            englishName = "Rahu",
            sanskritName = "Rahu",
            shortLabel = "Ra",
            symbol = "☊",
            aliases = setOf("rahu", "raagu", "ragu", "ra", "north node", "true node", "mean node", "dragon head"),
            exaltedRasi = RasiInfo.TAURUS,
            debilitatedRasi = RasiInfo.SCORPIO,
            ownRasis = setOf(RasiInfo.AQUARIUS)
        ),
        PlanetMeta(
            id = "ketu",
            englishName = "Ketu",
            sanskritName = "Ketu",
            shortLabel = "Ke",
            symbol = "☋",
            aliases = setOf("ketu", "kethu", "ke", "south node", "dragon tail"),
            exaltedRasi = RasiInfo.SCORPIO,
            debilitatedRasi = RasiInfo.TAURUS,
            ownRasis = setOf(RasiInfo.SCORPIO)
        ),
        PlanetMeta(
            id = "uranus",
            englishName = "Uranus",
            sanskritName = "Aruna",
            shortLabel = "Ur",
            symbol = "♅",
            aliases = setOf("uranus", "ur", "aruna"),
            exaltedRasi = null,
            debilitatedRasi = null,
            ownRasis = emptySet()
        ),
        PlanetMeta(
            id = "neptune",
            englishName = "Neptune",
            sanskritName = "Varuna",
            shortLabel = "Ne",
            symbol = "♆",
            aliases = setOf("neptune", "ne", "varuna"),
            exaltedRasi = null,
            debilitatedRasi = null,
            ownRasis = emptySet()
        ),
        PlanetMeta(
            id = "pluto",
            englishName = "Pluto",
            sanskritName = "Yama",
            shortLabel = "Pl",
            symbol = "♇",
            aliases = setOf("pluto", "pl", "yama"),
            exaltedRasi = null,
            debilitatedRasi = null,
            ownRasis = emptySet()
        ),
        PlanetMeta(
            id = "mandi",
            englishName = "Mandi / Gulika",
            sanskritName = "Mandi",
            shortLabel = "Md",
            symbol = "Mn",
            aliases = setOf("mandi", "gulika", "md", "gk"),
            exaltedRasi = null,
            debilitatedRasi = null,
            ownRasis = emptySet()
        )
    )

    private val NAKSHATRAS = listOf(
        "Ashwini" to "Ketu",
        "Bharani" to "Venus",
        "Krittika" to "Sun",
        "Rohini" to "Moon",
        "Mrigashira" to "Mars",
        "Ardra" to "Rahu",
        "Punarvasu" to "Jupiter",
        "Pushya" to "Saturn",
        "Ashlesha" to "Mercury",
        "Magha" to "Ketu",
        "Purva Phalguni" to "Venus",
        "Uttara Phalguni" to "Sun",
        "Hasta" to "Moon",
        "Chitra" to "Mars",
        "Swati" to "Rahu",
        "Vishakha" to "Jupiter",
        "Anuradha" to "Saturn",
        "Jyeshtha" to "Mercury",
        "Mula" to "Ketu",
        "Purva Ashadha" to "Venus",
        "Uttara Ashadha" to "Sun",
        "Shravana" to "Moon",
        "Dhanishta" to "Mars",
        "Shatabhisha" to "Rahu",
        "Purva Bhadrapada" to "Jupiter",
        "Uttara Bhadrapada" to "Saturn",
        "Revati" to "Mercury"
    )

    private val VIMSHOTTARI_YEARS = listOf(
        "Ketu" to 7.0,
        "Venus" to 20.0,
        "Sun" to 6.0,
        "Moon" to 10.0,
        "Mars" to 7.0,
        "Rahu" to 18.0,
        "Jupiter" to 16.0,
        "Saturn" to 19.0,
        "Mercury" to 17.0
    )

    private val TITHI_NAMES = listOf(
        "Shukla Pratipada", "Shukla Dwitiya", "Shukla Tritiya", "Shukla Chaturthi", "Shukla Panchami",
        "Shukla Shashthi", "Shukla Saptami", "Shukla Ashtami", "Shukla Navami", "Shukla Dashami",
        "Shukla Ekadashi", "Shukla Dwadashi", "Shukla Trayodashi", "Shukla Chaturdashi", "Purnima",
        "Krishna Pratipada", "Krishna Dwitiya", "Krishna Tritiya", "Krishna Chaturthi", "Krishna Panchami",
        "Krishna Shashthi", "Krishna Saptami", "Krishna Ashtami", "Krishna Navami", "Krishna Dashami",
        "Krishna Ekadashi", "Krishna Dwadashi", "Krishna Trayodashi", "Krishna Chaturdashi", "Amavasya"
    )

    private val YOGA_NAMES = listOf(
        "Vishkumbha", "Priti", "Ayushman", "Saubhagya", "Shobhana", "Atiganda", "Sukarma", "Dhriti",
        "Shula", "Ganda", "Vriddhi", "Dhruva", "Vyaghata", "Harshana", "Vajra", "Siddhi", "Vyatipata",
        "Variyan", "Parigha", "Shiva", "Siddha", "Sadhya", "Shubha", "Shukla", "Brahma", "Indra", "Vaidhriti"
    )

    fun parse(
        request: HoroscopeRequest,
        rawJson: String,
        httpStatusCode: Int,
        responseTimeMs: Long
    ): ParsedHoroscope {
        val trimmed = rawJson.trim()
        val rootObj = runCatching {
            if (trimmed.startsWith("{")) {
                JSONObject(trimmed)
            } else if (trimmed.startsWith("[")) {
                JSONObject().put("items", JSONArray(trimmed))
            } else {
                JSONObject().put("response", trimmed)
            }
        }.getOrElse {
            JSONObject().put("raw_response", rawJson)
        }

        // Avoid allocating multi-megabyte pretty-printed strings on large responses
        val prettyJson = if (rawJson.length <= 32_000) {
            runCatching { rootObj.toString(2) }.getOrDefault(rawJson)
        } else {
            "{ \"status\": \"Parsed Jagannatha Hora Shastra Compendium (${rawJson.length} bytes)\" }"
        }

        // 1. Extract dynamic sections into structured, bounded Vedic tables & cards
        val dynamicSections = extractDynamicSections(rootObj)

        // 2. Extract planets & ascendant (prioritizing horoscope.divisional_charts.D-1_rasi when present)
        val extractedPlanets = mutableMapOf<String, GrahaPosition>()
        extractStructuredJagannathaPlanets(rootObj, extractedPlanets)
        if (extractedPlanets.isEmpty()) {
            extractPlanetsRecursive(rootObj, extractedPlanets)
        }

        // Check if Rahu is present without Ketu; if so, derive Ketu at +180°
        val rahu = extractedPlanets["rahu"]
        if (rahu != null && !extractedPlanets.containsKey("ketu") && rahu.fullLongitude != null) {
            val ketuLon = (rahu.fullLongitude + 180.0).mod(360.0)
            extractedPlanets["ketu"] = buildGrahaFromLongitude(
                meta = KNOWN_PLANETS.first { it.id == "ketu" },
                fullLongitude = ketuLon,
                isRetrograde = true
            )
        }

        // Determine Lagna Rasi
        val lagnaPosition = extractedPlanets["lagna"] ?: extractStandaloneLagna(rootObj)
        val lagnaRasi = lagnaPosition?.rasi ?: RasiInfo.SAGITTARIUS
        val navamsaLagnaRasi = lagnaPosition?.navamsaRasi ?: RasiInfo.fromNumber(lagnaRasi.number)
        val lagnaDegreeFormatted = lagnaPosition?.formattedDegree ?: "—"

        // Ensure Lagna is in the list of grahas first, followed by standard grahas in Vedic order
        val finalGrahas = mutableListOf<GrahaPosition>()
        val orderedIds = KNOWN_PLANETS.map { it.id }

        if (lagnaPosition != null) {
            finalGrahas.add(lagnaPosition.copy(house = 1))
        } else {
            finalGrahas.add(
                GrahaPosition(
                    id = "lagna",
                    name = "Ascendant",
                    sanskritName = "Lagna",
                    shortLabel = "As",
                    symbol = "Asc",
                    rasi = lagnaRasi,
                    house = 1,
                    degreeInSign = null,
                    fullLongitude = null,
                    formattedDegree = lagnaDegreeFormatted,
                    nakshatra = "—",
                    nakshatraLord = "—",
                    pada = null,
                    navamsaRasi = navamsaLagnaRasi
                )
            )
        }

        // Compute Jaimini Chara Karakas for the 7 planets (Sun..Saturn) if degrees are available
        val sevenPlanetIds = setOf("sun", "moon", "mars", "mercury", "jupiter", "venus", "saturn")
        val karakaLabels = listOf("AK", "AmK", "BK", "MK", "PK", "GK", "DK")
        val computedKarakas = extractedPlanets.values
            .filter { it.id in sevenPlanetIds && it.degreeInSign != null }
            .sortedByDescending { it.degreeInSign ?: 0.0 }
            .mapIndexed { index, graha -> graha.id to (karakaLabels.getOrNull(index) ?: "") }
            .toMap()

        val sunLon = extractedPlanets["sun"]?.fullLongitude

        for (id in orderedIds) {
            if (id == "lagna") continue
            val g = extractedPlanets[id] ?: continue
            val houseFromLagna = ((g.rasi.number - lagnaRasi.number).mod(12)) + 1
            val karaka = g.karaka.ifBlank { computedKarakas[id] ?: "" }
            val isCombust = if (g.isCombust) {
                true
            } else if (sunLon != null && g.fullLongitude != null && id in setOf("mars", "mercury", "jupiter", "venus", "saturn")) {
                val diff = abs((g.fullLongitude - sunLon + 180.0).mod(360.0) - 180.0)
                diff < 8.5
            } else {
                false
            }
            finalGrahas.add(
                g.copy(
                    house = if (g.house in 1..12) g.house else houseFromLagna,
                    karaka = karaka,
                    isCombust = isCombust
                )
            )
        }

        // Also add any additional custom points extracted that weren't in orderedIds
        for ((key, g) in extractedPlanets) {
            if (key !in orderedIds) {
                val houseFromLagna = ((g.rasi.number - lagnaRasi.number).mod(12)) + 1
                finalGrahas.add(g.copy(house = if (g.house in 1..12) g.house else houseFromLagna))
            }
        }

        // Build Rasi (D-1) and Navamsa (D-9) house maps keyed by Rasi number (1..12)
        val rasiHouseMap = (1..12).associateWith { rasiNum ->
            finalGrahas.filter { it.rasi.number == rasiNum }
        }
        val navamsaHouseMap = (1..12).associateWith { rasiNum ->
            finalGrahas.filter { it.navamsaRasi.number == rasiNum }
        }

        // Extract Panchanga
        val panchanga = extractPanchanga(rootObj, request, finalGrahas, lagnaRasi)

        // Extract or compute Dashas
        val dashas = extractDashas(rootObj, request, finalGrahas.firstOrNull { it.id == "moon" })

        // Extract all Divisional Vargas (D-1..D-144) & Special Shastra Charts (Chandra, Surya, Karakamsa, Arudha, Upagraha, Sphuta)
        val divisionalCharts = extractAllDivisionalAndShastraCharts(
            rootObj = rootObj,
            d1Grahas = finalGrahas,
            lagnaRasi = lagnaRasi,
            navamsaLagnaRasi = navamsaLagnaRasi,
            rasiHouseMap = rasiHouseMap,
            navamsaHouseMap = navamsaHouseMap
        )

        val baseParsed = ParsedHoroscope(
            request = request,
            rawJson = if (rawJson.length <= 32_000) rawJson else "",
            prettyJson = prettyJson,
            httpStatusCode = httpStatusCode,
            responseTimeMs = responseTimeMs,
            lagnaRasi = lagnaRasi,
            lagnaDegreeFormatted = lagnaDegreeFormatted,
            navamsaLagnaRasi = navamsaLagnaRasi,
            grahas = finalGrahas,
            rasiHouseMap = rasiHouseMap,
            navamsaHouseMap = navamsaHouseMap,
            panchanga = panchanga,
            dashas = dashas,
            dynamicSections = dynamicSections,
            divisionalCharts = divisionalCharts
        )
        val compactRaw = if (rawJson.length <= 32_000) rawJson else toCompactStorageJson(baseParsed)
        return baseParsed.copy(rawJson = compactRaw)
    }

    private data class VargaChartSpec(
        val key: String,
        val code: String,
        val title: String,
        val sanskritSubtitle: String,
        val category: String,
        val divisor: Int
    )

    private val CANONICAL_VARGA_SPECS = listOf(
        VargaChartSpec("D-1_rasi", "D-1", "D-1 Rasi Chakra", "Kshetra • Physical Body, Personality & Root Destiny", "Core Vargas (D-1 to D-12)", 1),
        VargaChartSpec("D-2_hora", "D-2", "D-2 Hora Chakra", "Horamsha • Wealth, Resources & Financial Prosperity", "Core Vargas (D-1 to D-12)", 2),
        VargaChartSpec("D-3_drekkana", "D-3", "D-3 Drekkana Chakra", "Dreshkana • Siblings, Courage, Initiative & Co-borns", "Core Vargas (D-1 to D-12)", 3),
        VargaChartSpec("D-4_chaturthamsa", "D-4", "D-4 Chaturthamsa Chakra", "Turyamsha • Property, Land, Residence & Bhagyam", "Core Vargas (D-1 to D-12)", 4),
        VargaChartSpec("D-5_panchamsa", "D-5", "D-5 Panchamsa Chakra", "Panchamamsha • Spiritual Merit, Authority & Fame", "Core Vargas (D-1 to D-12)", 5),
        VargaChartSpec("D-6_shashthamsa", "D-6", "D-6 Shashthamsa Chakra", "Shashthamsha • Health, Acute Obstacles & Healing", "Core Vargas (D-1 to D-12)", 6),
        VargaChartSpec("D-7_saptamsa", "D-7", "D-7 Saptamsa Chakra", "Saptamamsha • Children, Progeny & Creative Legacy", "Core Vargas (D-1 to D-12)", 7),
        VargaChartSpec("D-8_ashtamsa", "D-8", "D-8 Ashtamsa Chakra", "Ashtamamsha • Longevity & Sudden Transformations", "Core Vargas (D-1 to D-12)", 8),
        VargaChartSpec("D-9_navamsa", "D-9", "D-9 Navamsa Chakra", "Dharmamsha • Marriage, Spouse, Dharma & Inner Fruit", "Core Vargas (D-1 to D-12)", 9),
        VargaChartSpec("D-10_dasamsa", "D-10", "D-10 Dasamsa Chakra", "Dashamamsha • Career, Profession, Status & Karma", "Core Vargas (D-1 to D-12)", 10),
        VargaChartSpec("D-11_rudramsa", "D-11", "D-11 Rudramsa Chakra", "Ekadashamsha • Gains, Labha & Victory Over Adversity", "Core Vargas (D-1 to D-12)", 11),
        VargaChartSpec("D-12_dwadasamsa", "D-12", "D-12 Dwadasamsa Chakra", "Dwadashamsha • Parents, Heritage & Ancestral Lineage", "Core Vargas (D-1 to D-12)", 12),
        VargaChartSpec("D-16_shodasamsa", "D-16", "D-16 Shodasamsa Chakra", "Kalamsa • Vehicles, Conveyances, Luxury & Sukha", "Higher Vargas (D-16 to D-144)", 16),
        VargaChartSpec("D-20_vimsamsa", "D-20", "D-20 Vimsamsa Chakra", "Vimshamsha • Upasana, Bhakti & Spiritual Progress", "Higher Vargas (D-16 to D-144)", 20),
        VargaChartSpec("D-24_chaturvimsamsa", "D-24", "D-24 Siddhamsa Chakra", "Chaturvimshamsha • Higher Learning, Vidya & Wisdom", "Higher Vargas (D-16 to D-144)", 24),
        VargaChartSpec("D-27_nakshatramsa", "D-27", "D-27 Bhamsa Chakra", "Saptavimshamsha • Inherent Strengths & Subtle Nature", "Higher Vargas (D-16 to D-144)", 27),
        VargaChartSpec("D-30_trimsamsa", "D-30", "D-30 Trimsamsa Chakra", "Trimshamsha • Arishta, Doshas & Subconscious Karmas", "Higher Vargas (D-16 to D-144)", 30),
        VargaChartSpec("D-40_khavedamsa", "D-40", "D-40 Khavedamsa Chakra", "Chatvarimshamsha • Maternal Legacy & Auspiciousness", "Higher Vargas (D-16 to D-144)", 40),
        VargaChartSpec("D-45_akshavedamsa", "D-45", "D-45 Akshavedamsa Chakra", "Panchachatvarimshamsha • Paternal Legacy & Character", "Higher Vargas (D-16 to D-144)", 45),
        VargaChartSpec("D-60_shashtiamsa", "D-60", "D-60 Shashtiamsa Chakra", "Shashtyamsha • Past-Life Sanchita Karma & Root Blueprint", "Higher Vargas (D-16 to D-144)", 60),
        VargaChartSpec("D-81_navanavamsa", "D-81", "D-81 Navanavamsa Chakra", "Navanavamsha • Harmonic 81st Micro-Divisional Chart", "Higher Vargas (D-16 to D-144)", 81),
        VargaChartSpec("D-108_ashtottaramsa", "D-108", "D-108 Ashtottaramsa Chakra", "Ashtottaramsha • 108-Pada Cosmic Nakshatra Mandala", "Higher Vargas (D-16 to D-144)", 108),
        VargaChartSpec("D-144_dwadasadwadasamsa", "D-144", "D-144 Dwadasadwadasamsa", "Dwadashadwadashamsha • 144th Karmic Lineage Division", "Higher Vargas (D-16 to D-144)", 144)
    )

    private fun extractAllDivisionalAndShastraCharts(
        rootObj: JSONObject,
        d1Grahas: List<GrahaPosition>,
        lagnaRasi: RasiInfo,
        navamsaLagnaRasi: RasiInfo,
        rasiHouseMap: Map<Int, List<GrahaPosition>>,
        navamsaHouseMap: Map<Int, List<GrahaPosition>>
    ): List<DivisionalChartData> {
        val charts = mutableListOf<DivisionalChartData>()
        val hObj = rootObj.optJSONObject("horoscope") ?: rootObj
        val divChartsJson = hObj.optJSONObject("divisional_charts")

        val specByKey = CANONICAL_VARGA_SPECS.associateBy { it.key.lowercase() }

        if (divChartsJson != null && divChartsJson.length() > 0) {
            val rawKeys = divChartsJson.keys().asSequence().toList()
            val canonicalOrder = CANONICAL_VARGA_SPECS.map { it.key }
            val sortedKeys = canonicalOrder.filter { it in rawKeys } + rawKeys.filter { it !in canonicalOrder }

            for (vKey in sortedKeys) {
                val vObj = divChartsJson.optJSONObject(vKey) ?: continue
                val spec = specByKey[vKey.lowercase()]
                val code = spec?.code ?: vKey.substringBefore("_").uppercase()
                val title = spec?.title ?: formatVargaTitle(vKey).substringBefore(" (")
                val subtitle = spec?.sanskritSubtitle
                    ?: formatVargaTitle(vKey).substringAfter("(", "").trimEnd(')').ifBlank { "Vedic Divisional Chart" }
                val divNum = code.removePrefix("D-").toIntOrNull() ?: 16
                val category = spec?.category ?: if (divNum <= 12) "Core Vargas (D-1 to D-12)" else "Higher Vargas (D-16 to D-144)"

                val parsedChart = parseSingleVargaJsonToChartData(
                    key = vKey,
                    code = code,
                    title = title,
                    sanskritSubtitle = subtitle,
                    category = category,
                    vObj = vObj,
                    d1Grahas = d1Grahas,
                    fallbackLagna = lagnaRasi
                )
                if (parsedChart != null) {
                    charts.add(parsedChart)
                }
            }
        } else {
            // Compute the 16 classical Shodashavarga charts from D-1 longitudes when loading from compact JSON
            for (spec in CANONICAL_VARGA_SPECS.filter { it.divisor <= 60 }) {
                if (spec.divisor == 1) {
                    charts.add(
                        DivisionalChartData(
                            key = spec.key,
                            code = spec.code,
                            title = spec.title,
                            sanskritSubtitle = spec.sanskritSubtitle,
                            category = spec.category,
                            lagnaRasi = lagnaRasi,
                            houseMap = rasiHouseMap,
                            grahas = d1Grahas
                        )
                    )
                } else if (spec.divisor == 9) {
                    val d9Grahas = d1Grahas.map { g ->
                        val h = ((g.navamsaRasi.number - navamsaLagnaRasi.number).mod(12)) + 1
                        g.copy(rasi = g.navamsaRasi, house = h)
                    }
                    charts.add(
                        DivisionalChartData(
                            key = spec.key,
                            code = spec.code,
                            title = spec.title,
                            sanskritSubtitle = spec.sanskritSubtitle,
                            category = spec.category,
                            lagnaRasi = navamsaLagnaRasi,
                            houseMap = (1..12).associateWith { rNum -> d9Grahas.filter { it.rasi.number == rNum } },
                            grahas = d9Grahas
                        )
                    )
                } else {
                    val vGrahas = d1Grahas.map { g ->
                        val lon = g.fullLongitude ?: ((g.rasi.number - 1) * 30.0 + (g.degreeInSign ?: 15.0))
                        val vRasi = computeHarmonicVargaRasi(lon, spec.divisor)
                        val degInVarga = (lon.mod(30.0 / spec.divisor)) * spec.divisor
                        g.copy(
                            rasi = vRasi,
                            degreeInSign = degInVarga,
                            formattedDegree = formatDegreesMinutesSeconds(degInVarga)
                        )
                    }
                    val vLagna = vGrahas.firstOrNull { it.id == "lagna" }?.rasi ?: lagnaRasi
                    val vGrahasWithHouses = vGrahas.map { g ->
                        g.copy(house = ((g.rasi.number - vLagna.number).mod(12)) + 1)
                    }
                    charts.add(
                        DivisionalChartData(
                            key = spec.key,
                            code = spec.code,
                            title = spec.title,
                            sanskritSubtitle = spec.sanskritSubtitle,
                            category = spec.category,
                            lagnaRasi = vLagna,
                            houseMap = (1..12).associateWith { rNum -> vGrahasWithHouses.filter { it.rasi.number == rNum } },
                            grahas = vGrahasWithHouses
                        )
                    )
                }
            }
        }

        // Now add Special & Jaimini Shastra Charts!
        // 1. Chandra Kundali (Moon Chart)
        val moonRasi = d1Grahas.firstOrNull { it.id == "moon" }?.rasi ?: lagnaRasi
        val chandraGrahas = d1Grahas.map { g ->
            g.copy(house = ((g.rasi.number - moonRasi.number).mod(12)) + 1)
        }
        charts.add(
            DivisionalChartData(
                key = "chandra_kundali",
                code = "Chandra",
                title = "Chandra Kundali (Moon Chart)",
                sanskritSubtitle = "Janma Rasi Lagna • Mind, Emotions, Public Life & Gochara",
                category = "Jaimini & Special Charts",
                lagnaRasi = moonRasi,
                houseMap = rasiHouseMap,
                grahas = chandraGrahas
            )
        )

        // 2. Surya Kundali (Sun Chart)
        val sunRasi = d1Grahas.firstOrNull { it.id == "sun" }?.rasi ?: lagnaRasi
        val suryaGrahas = d1Grahas.map { g ->
            g.copy(house = ((g.rasi.number - sunRasi.number).mod(12)) + 1)
        }
        charts.add(
            DivisionalChartData(
                key = "surya_kundali",
                code = "Surya",
                title = "Surya Kundali (Sun Chart)",
                sanskritSubtitle = "Sudarshana / Atma Lagna • Vitality, Authority, Father & Soul",
                category = "Jaimini & Special Charts",
                lagnaRasi = sunRasi,
                houseMap = rasiHouseMap,
                grahas = suryaGrahas
            )
        )

        // 3. Karakamsa Kundali (Atmakaraka's Navamsa Sign as Lagna in D-9)
        val atmakarakaGraha = d1Grahas.firstOrNull { it.karaka.equals("AK", ignoreCase = true) }
            ?: d1Grahas.filter { it.id !in setOf("lagna", "rahu", "ketu") }.maxByOrNull { it.degreeInSign ?: 0.0 }
        val karakamsaRasi = atmakarakaGraha?.navamsaRasi ?: navamsaLagnaRasi
        val d9SourceChart = charts.firstOrNull { it.code == "D-9" }
        val karakamsaBaseGrahas = d9SourceChart?.grahas ?: d1Grahas.map { g -> g.copy(rasi = g.navamsaRasi) }
        val karakamsaGrahas = karakamsaBaseGrahas.map { g ->
            g.copy(house = ((g.rasi.number - karakamsaRasi.number).mod(12)) + 1)
        }
        charts.add(
            DivisionalChartData(
                key = "karakamsa_kundali",
                code = "Karakamsa",
                title = "Jaimini Karakamsa Kundali",
                sanskritSubtitle = "Atmakaraka (${atmakarakaGraha?.name ?: "AK"}) in ${karakamsaRasi.sanskritName} Navamsa • Soul's Svadharma",
                category = "Jaimini & Special Charts",
                lagnaRasi = karakamsaRasi,
                houseMap = (1..12).associateWith { rNum -> karakamsaGrahas.filter { it.rasi.number == rNum } },
                grahas = karakamsaGrahas
            )
        )

        // 4. Jaimini Arudha Pada Chakra (A1 Arudha Lagna to A12 Upapada)
        val arudhaObj = hObj.optJSONObject("arudha_padhas")?.optJSONObject("bhava_arudhas")
        if (arudhaObj != null && arudhaObj.length() > 0) {
            val arudhaPoints = mutableListOf<GrahaPosition>()
            val a1Rasi = RasiInfo.fromNameOrNull(arudhaObj.optString("A1")) ?: lagnaRasi
            val padaNames = mapOf(
                "A1" to ("Arudha Lagna (AL)" to "Maya, Status & Public Image"),
                "A2" to ("Dhana Pada (A2)" to "Speech, Family & Accumulated Wealth"),
                "A3" to ("Vikrama Pada (A3)" to "Valour, Siblings & Communication"),
                "A4" to ("Matri Pada (A4)" to "Home, Mother, Vehicles & Happiness"),
                "A5" to ("Mantra Pada (A5)" to "Intelligence, Mantra & Progeny"),
                "A6" to ("Roga Pada (A6)" to "Conflict, Service & Overcoming Rivals"),
                "A7" to ("Dara Pada (A7)" to "Partnerships, Business & Relationships"),
                "A8" to ("Mrityu Pada (A8)" to "Transformation, Occult & Longevity"),
                "A9" to ("Bhagya Pada (A9)" to "Dharma, Guru, Grace & Higher Fortune"),
                "A10" to ("Rajya Pada (A10)" to "Karma, Career, Command & Prestige"),
                "A11" to ("Labha Pada (A11)" to "Gains, Fulfillment & Aspirations"),
                "A12" to ("Upapada Lagna (UL)" to "Marriage, Spouse & Sacred Commitments")
            )
            for (i in 1..12) {
                val pKey = "A$i"
                val signStr = arudhaObj.optString(pKey, "")
                val rasi = RasiInfo.fromNameOrNull(signStr) ?: continue
                val (fullTitle, desc) = padaNames[pKey] ?: (pKey to "Jaimini Arudha Pada")
                val shortCode = when (pKey) {
                    "A1" -> "AL"
                    "A12" -> "UL"
                    else -> pKey
                }
                val houseFromAL = ((rasi.number - a1Rasi.number).mod(12)) + 1
                arudhaPoints.add(
                    GrahaPosition(
                        id = pKey.lowercase(),
                        name = fullTitle,
                        sanskritName = desc,
                        shortLabel = shortCode,
                        symbol = "◈",
                        rasi = rasi,
                        house = houseFromAL,
                        degreeInSign = null,
                        fullLongitude = null,
                        formattedDegree = "Lord: ${rasi.lord}",
                        nakshatra = "—",
                        nakshatraLord = rasi.lord,
                        pada = null,
                        dignity = if (pKey in setOf("A1", "A10", "A12")) "Primary Jaimini Pada" else "",
                        navamsaRasi = rasi
                    )
                )
            }
            if (arudhaPoints.isNotEmpty()) {
                val combined = arudhaPoints + d1Grahas.filter { it.id != "lagna" }.map { g ->
                    g.copy(house = ((g.rasi.number - a1Rasi.number).mod(12)) + 1)
                }
                charts.add(
                    DivisionalChartData(
                        key = "arudha_pada_chakra",
                        code = "Arudha",
                        title = "Jaimini Arudha Pada Chakra (AL & UL)",
                        sanskritSubtitle = "A1 Arudha Lagna in ${a1Rasi.sanskritName} • All 12 Bhava Padas & Grahas",
                        category = "Jaimini & Special Charts",
                        lagnaRasi = a1Rasi,
                        houseMap = (1..12).associateWith { rNum -> combined.filter { it.rasi.number == rNum } },
                        grahas = combined
                    )
                )
            }
        }

        // 5. Special Lagnas & Upagrahas Chakra
        val specialLagnasObj = hObj.optJSONObject("special_lagnas")
        val upagrahasObj = hObj.optJSONObject("upagrahas")
        if (specialLagnasObj != null || upagrahasObj != null) {
            val specialPoints = mutableListOf<GrahaPosition>()
            var horaLagnaRasi = lagnaRasi

            val specialShortMap = mapOf(
                "bhava_lagna" to ("BL" to "Bhava Lagna"),
                "hora_lagna" to ("HL" to "Hora Lagna (Wealth)"),
                "ghati_lagna" to ("GL" to "Ghati Lagna (Power)"),
                "vighati_lagna" to ("VL" to "Vighati Lagna"),
                "pranapada_lagna" to ("PP" to "Pranapada Lagna"),
                "indu_lagna" to ("IL" to "Indu Lagna (Prosperity)"),
                "sree_lagna" to ("SL" to "Sree Lagna (Lakshmi Grace)"),
                "kunda_lagna" to ("KL" to "Kunda Lagna"),
                "varnada_lagna" to ("VnL" to "Varnada Lagna")
            )
            specialLagnasObj?.keys()?.forEach { k ->
                val pObj = specialLagnasObj.optJSONObject(k) ?: return@forEach
                val rasi = RasiInfo.fromNameOrNull(pObj.optString("sign")) ?: return@forEach
                val deg = pObj.optDouble("longitude").takeIf { !it.isNaN() }
                if (k.equals("hora_lagna", ignoreCase = true)) horaLagnaRasi = rasi
                val (shortLbl, niceName) = specialShortMap[k.lowercase()] ?: (k.take(2).uppercase() to formatKeyTitle(k))
                specialPoints.add(
                    GrahaPosition(
                        id = k.lowercase(),
                        name = niceName,
                        sanskritName = "Vishesha Lagna",
                        shortLabel = shortLbl,
                        symbol = "✦",
                        rasi = rasi,
                        house = ((rasi.number - lagnaRasi.number).mod(12)) + 1,
                        degreeInSign = deg,
                        fullLongitude = deg?.let { (rasi.number - 1) * 30.0 + it },
                        formattedDegree = deg?.let { formatDegreesMinutesSeconds(it) } ?: "—",
                        nakshatra = "—",
                        nakshatraLord = rasi.lord,
                        pada = null,
                        dignity = "Special Lagna",
                        navamsaRasi = rasi
                    )
                )
            }

            val upagrahaShortMap = mapOf(
                "dhuma" to ("Dh" to "Dhuma"),
                "vyatipata" to ("Vy" to "Vyatipata"),
                "parivesha" to ("Pv" to "Parivesha"),
                "indrachapa" to ("Ic" to "Indrachapa (Kodanda)"),
                "upaketu" to ("Uk" to "Upaketu"),
                "kaala" to ("Kl" to "Kaala"),
                "mrityu" to ("Mr" to "Mrityu"),
                "arthaprahara" to ("Ap" to "Arthaprahara"),
                "yamaghantaka" to ("Yg" to "Yamaghantaka"),
                "gulika" to ("Gk" to "Gulika"),
                "mandi" to ("Md" to "Mandi")
            )
            upagrahasObj?.keys()?.forEach { k ->
                val pObj = upagrahasObj.optJSONObject(k) ?: return@forEach
                val rasi = RasiInfo.fromNameOrNull(pObj.optString("sign")) ?: return@forEach
                val deg = pObj.optDouble("longitude").takeIf { !it.isNaN() }
                val (shortLbl, niceName) = upagrahaShortMap[k.lowercase()] ?: (k.take(2).replaceFirstChar { it.uppercase() } to formatKeyTitle(k))
                specialPoints.add(
                    GrahaPosition(
                        id = "upagraha_${k.lowercase()}",
                        name = niceName,
                        sanskritName = "Upagraha",
                        shortLabel = shortLbl,
                        symbol = "◌",
                        rasi = rasi,
                        house = ((rasi.number - lagnaRasi.number).mod(12)) + 1,
                        degreeInSign = deg,
                        fullLongitude = deg?.let { (rasi.number - 1) * 30.0 + it },
                        formattedDegree = deg?.let { formatDegreesMinutesSeconds(it) } ?: "—",
                        nakshatra = "—",
                        nakshatraLord = rasi.lord,
                        pada = null,
                        dignity = "Aprakasha / Upagraha",
                        navamsaRasi = rasi
                    )
                )
            }

            if (specialPoints.isNotEmpty()) {
                charts.add(
                    DivisionalChartData(
                        key = "special_lagnas_upagrahas",
                        code = "Upagraha",
                        title = "Vishesha Lagnas & Upagrahas Chakra",
                        sanskritSubtitle = "Hora (${horaLagnaRasi.sanskritName}), Ghati, Sree Lagna, Mandi, Gulika & Dhuma",
                        category = "Jaimini & Special Charts",
                        lagnaRasi = lagnaRasi,
                        houseMap = (1..12).associateWith { rNum -> specialPoints.filter { it.rasi.number == rNum } },
                        grahas = specialPoints
                    )
                )
            }
        }

        // 6. Mathematical Sphutas Chakra
        val sphutaObj = hObj.optJSONObject("sphuta")
        if (sphutaObj != null && sphutaObj.length() > 0) {
            val sphutaPoints = mutableListOf<GrahaPosition>()
            val sphutaShortMap = mapOf(
                "trisphuta" to "Tri",
                "chatusphuta" to "Cha",
                "panchasphuta" to "Pan",
                "prana_sphuta" to "Prn",
                "deha_sphuta" to "Deh",
                "mrityu_sphuta" to "Mrt",
                "sookshma_trisphuta" to "STr",
                "beeja_sphuta" to "Bee",
                "kshetra_sphuta" to "Ksh",
                "tithi_sphuta" to "Tit",
                "yoga_sphuta" to "Yog",
                "yogi_sphuta" to "Ygi",
                "avayogi_sphuta" to "Avy",
                "rahu_tithi_sphuta" to "RTi",
                "bhrigu_bindu" to "BB"
            )
            sphutaObj.keys().forEach { k ->
                val pObj = sphutaObj.optJSONObject(k) ?: return@forEach
                val rasi = RasiInfo.fromNameOrNull(pObj.optString("sign")) ?: return@forEach
                val deg = pObj.optDouble("longitude").takeIf { !it.isNaN() }
                val shortLbl = sphutaShortMap[k.lowercase()] ?: k.take(3).replaceFirstChar { it.uppercase() }
                sphutaPoints.add(
                    GrahaPosition(
                        id = "sphuta_${k.lowercase()}",
                        name = formatKeyTitle(k),
                        sanskritName = "Sphuta Bindu",
                        shortLabel = shortLbl,
                        symbol = "⟡",
                        rasi = rasi,
                        house = ((rasi.number - lagnaRasi.number).mod(12)) + 1,
                        degreeInSign = deg,
                        fullLongitude = deg?.let { (rasi.number - 1) * 30.0 + it },
                        formattedDegree = deg?.let { formatDegreesMinutesSeconds(it) } ?: "—",
                        nakshatra = "—",
                        nakshatraLord = rasi.lord,
                        pada = null,
                        dignity = "Mathematical Sphuta",
                        navamsaRasi = rasi
                    )
                )
            }
            if (sphutaPoints.isNotEmpty()) {
                charts.add(
                    DivisionalChartData(
                        key = "sphuta_chakra",
                        code = "Sphuta",
                        title = "Bhrigu Bindu & Mathematical Sphutas Chakra",
                        sanskritSubtitle = "Prana, Deha, Mrityu, Beeja, Kshetra, Yogi & Bhrigu Bindu",
                        category = "Jaimini & Special Charts",
                        lagnaRasi = lagnaRasi,
                        houseMap = (1..12).associateWith { rNum -> sphutaPoints.filter { it.rasi.number == rNum } },
                        grahas = sphutaPoints
                    )
                )
            }
        }

        // 7. Sarvashtakavarga (SAV) Bindu Chakra
        val savArr = hObj.optJSONObject("ashtakavarga")?.optJSONArray("samudhaya_ashtaka_varga")
        if (savArr != null && savArr.length() == 12) {
            val savPoints = (0 until 12).map { idx ->
                val rasi = RasiInfo.fromNumber(idx + 1)
                val bindus = savArr.optInt(idx, 28)
                val tier = when {
                    bindus >= 30 -> "Shubha (Strong ≥30)"
                    bindus >= 28 -> "Madhyama (Balanced)"
                    else -> "Ksheena (<28 Bindus)"
                }
                GrahaPosition(
                    id = "sav_${rasi.number}",
                    name = "${rasi.sanskritName} SAV Rekhas",
                    sanskritName = "$bindus Sarvashtakavarga Bindus",
                    shortLabel = "${bindus}p",
                    symbol = "◉",
                    rasi = rasi,
                    house = ((rasi.number - lagnaRasi.number).mod(12)) + 1,
                    degreeInSign = null,
                    fullLongitude = null,
                    formattedDegree = "$bindus Bindus",
                    nakshatra = "—",
                    nakshatraLord = rasi.lord,
                    pada = null,
                    dignity = tier,
                    navamsaRasi = rasi
                )
            }
            val combinedSav = savPoints + d1Grahas.filter { it.id != "lagna" }
            charts.add(
                DivisionalChartData(
                    key = "sarvashtakavarga_chakra",
                    code = "SAV",
                    title = "Sarvashtakavarga (SAV) Bindu Chakra",
                    sanskritSubtitle = "337 Total Rekhas • Bindu Strength & Planetary Occupants per Rasi",
                    category = "Jaimini & Special Charts",
                    lagnaRasi = lagnaRasi,
                    houseMap = (1..12).associateWith { rNum -> combinedSav.filter { it.rasi.number == rNum } },
                    grahas = combinedSav
                )
            )
        }

        return charts
    }

    private fun parseSingleVargaJsonToChartData(
        key: String,
        code: String,
        title: String,
        sanskritSubtitle: String,
        category: String,
        vObj: JSONObject,
        d1Grahas: List<GrahaPosition>,
        fallbackLagna: RasiInfo
    ): DivisionalChartData? {
        val d1ById = d1Grahas.associateBy { it.id }
        val parsedMap = mutableMapOf<String, GrahaPosition>()

        vObj.keys().forEach { bodyKey ->
            val meta = matchPlanetMeta(bodyKey) ?: return@forEach
            val bodyJson = vObj.optJSONObject(bodyKey) ?: return@forEach
            val signStr = bodyJson.optString("sign", "")
            val rasi = RasiInfo.fromNameOrNull(signStr) ?: return@forEach
            val deg = bodyJson.optDouble("longitude").takeIf { !it.isNaN() }
            val d1Ref = d1ById[meta.id]
            val fullLon = deg?.let { (rasi.number - 1) * 30.0 + it.mod(30.0) }
            val (calcNak, calcLord, calcPada) = if (fullLon != null) computeNakshatraAndPada(fullLon) else Triple("—", "—", null)

            parsedMap[meta.id] = GrahaPosition(
                id = meta.id,
                name = meta.englishName,
                sanskritName = meta.sanskritName,
                shortLabel = meta.shortLabel,
                symbol = meta.symbol,
                rasi = rasi,
                house = 1,
                degreeInSign = deg,
                fullLongitude = fullLon,
                formattedDegree = deg?.let { formatDegreesMinutesSeconds(it) } ?: "—",
                nakshatra = if (code == "D-1") (d1Ref?.nakshatra ?: calcNak) else calcNak,
                nakshatraLord = if (code == "D-1") (d1Ref?.nakshatraLord ?: calcLord) else calcLord,
                pada = if (code == "D-1") (d1Ref?.pada ?: calcPada) else calcPada,
                isRetrograde = d1Ref?.isRetrograde ?: (meta.id in setOf("rahu", "ketu")),
                isCombust = d1Ref?.isCombust ?: false,
                dignity = computeDignity(meta, rasi),
                karaka = d1Ref?.karaka ?: "",
                navamsaRasi = d1Ref?.navamsaRasi ?: rasi
            )
        }

        if (parsedMap.isEmpty()) return null
        val vLagna = parsedMap["lagna"]?.rasi ?: fallbackLagna
        val orderedIds = KNOWN_PLANETS.map { it.id }
        val orderedList = orderedIds.mapNotNull { id ->
            val g = parsedMap[id] ?: return@mapNotNull null
            val h = ((g.rasi.number - vLagna.number).mod(12)) + 1
            g.copy(house = h)
        }
        val hMap = (1..12).associateWith { rNum -> orderedList.filter { it.rasi.number == rNum } }

        return DivisionalChartData(
            key = key,
            code = code,
            title = title,
            sanskritSubtitle = sanskritSubtitle,
            category = category,
            lagnaRasi = vLagna,
            houseMap = hMap,
            grahas = orderedList
        )
    }

    private fun computeHarmonicVargaRasi(fullLongitude: Double, divisor: Int): RasiInfo {
        val norm = fullLongitude.mod(360.0)
        val span = 30.0 / divisor
        val totalParts = floor(norm / span).toInt()
        val rasiNum = (totalParts.mod(12)) + 1
        return RasiInfo.fromNumber(rasiNum)
    }

    private fun extractStructuredJagannathaPlanets(
        rootObj: JSONObject,
        out: MutableMap<String, GrahaPosition>
    ) {
        val hObj = rootObj.optJSONObject("horoscope") ?: rootObj
        val divCharts = hObj.optJSONObject("divisional_charts") ?: return
        val d1Obj = divCharts.optJSONObject("D-1_rasi")
            ?: divCharts.optJSONObject("D1")
            ?: divCharts.optJSONObject("rasi")
            ?: return
        val d9Obj = divCharts.optJSONObject("D-9_navamsa")
            ?: divCharts.optJSONObject("D9")
            ?: divCharts.optJSONObject("navamsa")

        val nakPadaObj = hObj.optJSONObject("nakshatra_pada")
        val statesObj = hObj.optJSONObject("planetary_states")
        val karakasObj = hObj.optJSONObject("chara_karakas")

        val retroSet = mutableSetOf<String>()
        val combustSet = mutableSetOf<String>()
        statesObj?.optJSONArray("retrograde_planets")?.let { arr ->
            for (i in 0 until arr.length()) {
                matchPlanetMeta(arr.optString(i))?.let { retroSet.add(it.id) }
            }
        }
        statesObj?.optJSONArray("combusted_planets")?.let { arr ->
            for (i in 0 until arr.length()) {
                matchPlanetMeta(arr.optString(i))?.let { combustSet.add(it.id) }
            }
        }

        val karakaByPlanetId = mutableMapOf<String, String>()
        val karakaShortMap = mapOf(
            "atma_karaka" to "AK",
            "amatya_karaka" to "AmK",
            "bhratri_karaka" to "BK",
            "maitri_karaka" to "MK",
            "matri_karaka" to "MK",
            "pitri_karaka" to "PiK",
            "putra_karaka" to "PK",
            "jnaati_karaka" to "GK",
            "gnati_karaka" to "GK",
            "data_karaka" to "DK",
            "dara_karaka" to "DK"
        )
        karakasObj?.keys()?.forEach { k ->
            val kItem = karakasObj.optJSONObject(k) ?: return@forEach
            val pName = kItem.optString("planet")
            val meta = matchPlanetMeta(pName) ?: return@forEach
            karakaByPlanetId[meta.id] = karakaShortMap[k.lowercase()] ?: formatKeyTitle(k)
        }

        d1Obj.keys().forEach { bodyKey ->
            val meta = matchPlanetMeta(bodyKey) ?: return@forEach
            val pObj = d1Obj.optJSONObject(bodyKey) ?: return@forEach
            val baseGraha = parseSinglePlanetObject(meta, pObj) ?: return@forEach

            // Enrich with D-9 Navamsa sign if available
            val d9Rasi = d9Obj?.optJSONObject(bodyKey)?.optString("sign")
                ?.let { RasiInfo.fromNameOrNull(it) }
                ?: baseGraha.navamsaRasi

            // Enrich with Nakshatra & Pada if available
            val nakEntry = nakPadaObj?.optJSONObject(bodyKey)
            val nakName = nakEntry?.optString("nakshatra")?.takeIf { it.isNotBlank() } ?: baseGraha.nakshatra
            val nakLord = nakEntry?.optString("nakshatra_lord")?.takeIf { it.isNotBlank() } ?: baseGraha.nakshatraLord
            val nakPada = if (nakEntry != null && nakEntry.has("pada")) nakEntry.optInt("pada") else baseGraha.pada

            val isRetro = baseGraha.isRetrograde || meta.id in retroSet
            val isCombust = baseGraha.isCombust || meta.id in combustSet
            val karaka = karakaByPlanetId[meta.id] ?: baseGraha.karaka

            out[meta.id] = baseGraha.copy(
                navamsaRasi = d9Rasi,
                nakshatra = nakName,
                nakshatraLord = nakLord,
                pada = nakPada,
                isRetrograde = isRetro,
                isCombust = isCombust,
                karaka = karaka
            )
        }
    }

    private fun matchPlanetMeta(rawName: String?): PlanetMeta? {
        if (rawName.isNullOrBlank()) return null
        val cleaned = rawName.trim().lowercase()
            .replace("_", " ")
            .replace("-", " ")
        return KNOWN_PLANETS.firstOrNull { meta ->
            cleaned == meta.id ||
                cleaned == meta.englishName.lowercase() ||
                cleaned == meta.sanskritName.lowercase() ||
                cleaned == meta.shortLabel.lowercase() ||
                meta.aliases.any { alias ->
                    cleaned == alias ||
                        cleaned.startsWith("$alias ") ||
                        cleaned.startsWith("$alias(")
                }
        }
    }

    private fun extractPlanetsRecursive(
        node: Any?,
        out: MutableMap<String, GrahaPosition>,
        parentKey: String = ""
    ) {
        // Avoid overwriting D1 planet positions with non-D1 divisional charts or ruler tables
        val lowerParent = parentKey.lowercase()
        if (lowerParent.contains("navamsa") || lowerParent == "d9" || lowerParent == "d-9" ||
            lowerParent.contains("amsa") || lowerParent.contains("hora") || lowerParent.contains("drekkana") ||
            lowerParent.contains("bala") || lowerParent.contains("arudha") ||
            Regex("\\bd[-_]?([2-9]|[1-5][0-9]|60)\\b").containsMatchIn(lowerParent)
        ) {
            return
        }

        when (node) {
            is JSONObject -> {
                val keys = node.keys().asSequence().toList()

                // Case A: Is this JSONObject itself a single planet record?
                val nameField = node.optString("name")
                    .ifBlank { node.optString("planet") }
                    .ifBlank { node.optString("graha") }
                    .ifBlank { node.optString("body") }
                val matchedFromField = matchPlanetMeta(nameField)
                if (matchedFromField != null) {
                    parseSinglePlanetObject(matchedFromField, node)?.let {
                        out.putIfAbsent(matchedFromField.id, it)
                    }
                }

                // Case A2: Is this JSONObject a House/Rasi cell with "sign"/"rasi" and "planets"/"grahas" list?
                val cellSignStr = firstStringOrNull(node, "sign", "rasi", "rashi", "sign_name", "rasi_name")
                val cellSignNum = firstIntOrNull(node, "sign_num", "rasi_num", "sign_id", "rasi_id")
                val cellRasi = RasiInfo.fromNameOrNull(cellSignStr)
                    ?: cellSignNum?.let { if (it in 1..12) RasiInfo.fromNumber(it) else null }
                val cellHouse = firstIntOrNull(node, "house", "bhava", "house_num", "house_number") ?: 0
                if (cellRasi != null) {
                    if (cellHouse == 1 && !out.containsKey("lagna")) {
                        val lagnaMeta = KNOWN_PLANETS.first { it.id == "lagna" }
                        out["lagna"] = buildGrahaFromRasiOnly(lagnaMeta, cellRasi, false).copy(house = 1)
                    }
                    val cellPlanets = node.opt("planets") ?: node.opt("grahas") ?: node.opt("occupants")
                    if (cellPlanets != null) {
                        extractPlanetsInRasiBucket(cellRasi, cellPlanets, out, cellHouse)
                    }
                }

                // Case B: Check if keys of this JSONObject are planet names (e.g. {"Sun": {...}, "Moon": {...}})
                for (key in keys) {
                    val value = node.opt(key)
                    val matchedMeta = matchPlanetMeta(key)
                    if (matchedMeta != null) {
                        when (value) {
                            is JSONObject -> {
                                parseSinglePlanetObject(matchedMeta, value)?.let {
                                    out.putIfAbsent(matchedMeta.id, it)
                                }
                            }
                            is Number -> {
                                val lon = value.toDouble()
                                if (lon in 0.0..360.0) {
                                    out.putIfAbsent(matchedMeta.id, buildGrahaFromLongitude(matchedMeta, lon))
                                }
                            }
                            is JSONArray -> {
                                parsePlanetFromArrayTuple(matchedMeta, value)?.let {
                                    out.putIfAbsent(matchedMeta.id, it)
                                }
                            }
                            is String -> {
                                parsePlanetFromString(matchedMeta, value)?.let {
                                    out.putIfAbsent(matchedMeta.id, it)
                                }
                            }
                        }
                    } else {
                        // Case C: Could key be a Rasi name or Sign number (1..12) mapping to planets in that Rasi?
                        val rasiFromKey = RasiInfo.fromNameOrNull(key)
                        if (rasiFromKey != null && (lowerParent.contains("rasi") || lowerParent.contains("chart") || lowerParent.contains("d1") || lowerParent.contains("sign") || lowerParent.contains("house"))) {
                            extractPlanetsInRasiBucket(rasiFromKey, value, out)
                        } else if (value is JSONObject || value is JSONArray) {
                            extractPlanetsRecursive(value, out, key)
                        }
                    }
                }
            }
            is JSONArray -> {
                for (i in 0 until node.length()) {
                    val item = node.opt(i)
                    if (item is JSONObject) {
                        extractPlanetsRecursive(item, out, parentKey)
                    } else if (item is JSONArray && item.length() >= 2) {
                        // Tuple array like ["Sun", 256.45] or ["Sun", "Sagittarius", 16.45]
                        val firstStr = item.optString(0)
                        val meta = matchPlanetMeta(firstStr)
                        if (meta != null) {
                            parsePlanetFromArrayTuple(meta, item)?.let {
                                out.putIfAbsent(meta.id, it)
                            }
                        }
                    }
                }
            }
        }
    }

    private fun extractPlanetsInRasiBucket(
        rasi: RasiInfo,
        bucketValue: Any?,
        out: MutableMap<String, GrahaPosition>,
        houseOverride: Int = 0
    ) {
        when (bucketValue) {
            is JSONArray -> {
                for (i in 0 until bucketValue.length()) {
                    val item = bucketValue.opt(i)
                    if (item is String) {
                        val isRetro = item.contains("(R)", ignoreCase = true) || item.contains("*R", ignoreCase = true)
                        val cleanName = item.replace("(R)", "", ignoreCase = true)
                            .replace("[R]", "", ignoreCase = true)
                            .trim()
                        val meta = matchPlanetMeta(cleanName)
                        if (meta != null && !out.containsKey(meta.id)) {
                            out[meta.id] = buildGrahaFromRasiOnly(meta, rasi, isRetro).copy(house = houseOverride)
                        }
                    } else if (item is JSONObject) {
                        extractPlanetsRecursive(item, out, rasi.englishName)
                    }
                }
            }
            is String -> {
                bucketValue.split(",", "/", ";").forEach { token ->
                    val trimmed = token.trim()
                    if (trimmed.isNotEmpty()) {
                        val isRetro = trimmed.contains("(R)", ignoreCase = true)
                        val cleanName = trimmed.replace("(R)", "", ignoreCase = true).trim()
                        val meta = matchPlanetMeta(cleanName)
                        if (meta != null && !out.containsKey(meta.id)) {
                            out[meta.id] = buildGrahaFromRasiOnly(meta, rasi, isRetro).copy(house = houseOverride)
                        }
                    }
                }
            }
        }
    }

    private fun parseSinglePlanetObject(meta: PlanetMeta, obj: JSONObject): GrahaPosition? {
        // 1. Check full longitude (0..360)
        val fullLon = firstDoubleOrNull(
            obj,
            "longitude", "full_longitude", "lon", "long", "full_degree", "abs_degree",
            "total_degree", "sidereal_longitude", "degrees", "norm_degree"
        )
        // 2. Check sign / rasi
        val signStr = firstStringOrNull(
            obj,
            "sign", "rasi", "rashi", "zodiac_sign", "sign_name", "rasi_name", "current_sign"
        )
        val signNum = firstIntOrNull(obj, "sign_num", "rasi_num", "sign_id", "rasi_id", "sign_index")
        var rasi = RasiInfo.fromNameOrNull(signStr)
            ?: signNum?.let { if (it in 1..12) RasiInfo.fromNumber(it) else if (it in 0..11) RasiInfo.fromNumber(it + 1) else null }

        // 3. Check degree in sign (0..30)
        var degInSign = firstDoubleOrNull(
            obj,
            "degree", "deg", "sign_degree", "degree_in_sign", "pos", "longitude_in_sign"
        )

        var resolvedFullLon = fullLon
        if (resolvedFullLon != null && resolvedFullLon in 0.0..360.0) {
            if (rasi != null && resolvedFullLon < 30.0 && degInSign == null) {
                degInSign = resolvedFullLon
                resolvedFullLon = (rasi.number - 1) * 30.0 + degInSign
            } else {
                val computedRasiNum = (floor(resolvedFullLon / 30.0).toInt().mod(12)) + 1
                if (rasi == null) {
                    rasi = RasiInfo.fromNumber(computedRasiNum)
                }
                if (degInSign == null) {
                    degInSign = resolvedFullLon.mod(30.0)
                }
            }
        } else if (rasi != null && degInSign != null) {
            resolvedFullLon = (rasi.number - 1) * 30.0 + degInSign.mod(30.0)
        }

        // If degree was formatted as a DMS string like "16° 24' 12\""
        val dmsStr = firstStringOrNull(obj, "dms", "formatted_degree", "degree_str", "position", "longitude_dms")
        if (degInSign == null && dmsStr != null) {
            parseDmsToDegrees(dmsStr)?.let { parsedDeg ->
                if (parsedDeg <= 30.0 && rasi != null) {
                    degInSign = parsedDeg
                    resolvedFullLon = (rasi.number - 1) * 30.0 + parsedDeg
                } else if (parsedDeg in 0.0..360.0) {
                    resolvedFullLon = parsedDeg
                    val computedRasiNum = (floor(parsedDeg / 30.0).toInt().mod(12)) + 1
                    if (rasi == null) rasi = RasiInfo.fromNumber(computedRasiNum)
                    degInSign = parsedDeg.mod(30.0)
                }
            }
        }

        if (rasi == null) return null

        val house = firstIntOrNull(obj, "house", "bhava", "house_num", "bhava_num") ?: 0
        val isRetro = obj.optBoolean("retrograde", false) ||
            obj.optBoolean("is_retrograde", false) ||
            obj.optBoolean("isRetro", false) ||
            obj.optString("retro", "").equals("true", ignoreCase = true) ||
            obj.optString("motion", "").contains("retro", ignoreCase = true) ||
            (firstDoubleOrNull(obj, "speed", "daily_motion")?.let { it < 0.0 } == true) ||
            meta.id in setOf("rahu", "ketu")

        val explicitNakshatra = firstStringOrNull(obj, "nakshatra", "star", "nakshatra_name", "constellation")
        val explicitNakshatraLord = firstStringOrNull(obj, "nakshatra_lord", "star_lord", "nak_lord", "ruler")
        val explicitPada = firstIntOrNull(obj, "pada", "quarter", "nakshatra_pada", "charan")

        val (calcNak, calcNakLord, calcPada) = if (resolvedFullLon != null) {
            computeNakshatraAndPada(resolvedFullLon)
        } else {
            Triple("—", "—", null)
        }

        val explicitNavamsaStr = firstStringOrNull(obj, "navamsa", "navamsha", "d9", "d9_sign", "navamsa_sign")
        val explicitNavamsaRasi = RasiInfo.fromNameOrNull(explicitNavamsaStr)
        val navamsaRasi = explicitNavamsaRasi ?: if (resolvedFullLon != null) {
            computeNavamsaRasi(resolvedFullLon)
        } else {
            rasi
        }

        val formattedDeg = when {
            degInSign != null -> formatDegreesMinutesSeconds(degInSign)
            !dmsStr.isNullOrBlank() -> dmsStr
            else -> "—"
        }

        val dignity = firstStringOrNull(obj, "dignity", "avastha", "status")
            ?: computeDignity(meta, rasi)

        val karaka = firstStringOrNull(obj, "karaka", "chara_karaka", "jaimini_karaka") ?: ""

        // Capture any additional interesting attributes on the planet object
        val extraMap = mutableMapOf<String, String>()
        val standardKeys = setOf(
            "name", "planet", "graha", "body", "longitude", "full_longitude", "lon", "long",
            "sign", "rasi", "rashi", "degree", "deg", "house", "bhava", "nakshatra", "star",
            "pada", "retrograde", "is_retrograde", "navamsa", "d9", "dignity", "karaka"
        )
        obj.keys().forEach { k ->
            if (k.lowercase() !in standardKeys) {
                val v = obj.opt(k)
                if (v is String || v is Number || v is Boolean) {
                    extraMap[formatKeyTitle(k)] = v.toString()
                }
            }
        }

        return GrahaPosition(
            id = meta.id,
            name = meta.englishName,
            sanskritName = meta.sanskritName,
            shortLabel = meta.shortLabel,
            symbol = meta.symbol,
            rasi = rasi,
            house = house,
            degreeInSign = degInSign,
            fullLongitude = resolvedFullLon,
            formattedDegree = formattedDeg,
            nakshatra = explicitNakshatra ?: calcNak,
            nakshatraLord = explicitNakshatraLord ?: calcNakLord,
            pada = explicitPada ?: calcPada,
            isRetrograde = isRetro,
            dignity = dignity,
            karaka = karaka,
            navamsaRasi = navamsaRasi,
            extraAttributes = extraMap
        )
    }

    private fun parsePlanetFromArrayTuple(meta: PlanetMeta, arr: JSONArray): GrahaPosition? {
        // Could be [lon, ...], or ["Sun", lon], or [rasiNum, degreeInSign], or ["Sagittarius", 16.4]
        val numbers = mutableListOf<Double>()
        var rasi: RasiInfo? = null
        var isRetro = meta.id in setOf("rahu", "ketu")

        for (i in 0 until arr.length()) {
            when (val elem = arr.opt(i)) {
                is Number -> numbers.add(elem.toDouble())
                is String -> {
                    if (elem.equals("R", ignoreCase = true) || elem.contains("retro", ignoreCase = true)) {
                        isRetro = true
                    } else {
                        val maybeRasi = RasiInfo.fromNameOrNull(elem)
                        if (maybeRasi != null && rasi == null) {
                            rasi = maybeRasi
                        } else {
                            elem.toDoubleOrNull()?.let { numbers.add(it) }
                        }
                    }
                }
            }
        }

        if (rasi != null && numbers.isNotEmpty()) {
            val deg = numbers.first()
            val fullLon = if (deg <= 30.0) (rasi.number - 1) * 30.0 + deg else deg
            return buildGrahaFromLongitude(meta, fullLon, isRetro)
        }
        if (numbers.size >= 2 && numbers[0] in 1.0..12.0 && numbers[0] == floor(numbers[0]) && numbers[1] < 30.0) {
            val signIndex = numbers[0].toInt()
            val fullLon = (signIndex - 1) * 30.0 + numbers[1]
            return buildGrahaFromLongitude(meta, fullLon, isRetro)
        }
        if (numbers.isNotEmpty() && numbers[0] in 0.0..360.0) {
            return buildGrahaFromLongitude(meta, numbers[0], isRetro)
        }
        if (rasi != null) {
            return buildGrahaFromRasiOnly(meta, rasi, isRetro)
        }
        return null
    }

    private fun parsePlanetFromString(meta: PlanetMeta, text: String): GrahaPosition? {
        val trimmed = text.trim()
        trimmed.toDoubleOrNull()?.let { lon ->
            if (lon in 0.0..360.0) return buildGrahaFromLongitude(meta, lon)
        }
        val isRetro = trimmed.contains("(R)", ignoreCase = true) || trimmed.contains("retro", ignoreCase = true)
        for (rasi in RasiInfo.entries) {
            if (trimmed.contains(rasi.englishName, ignoreCase = true) ||
                trimmed.contains(rasi.sanskritName, ignoreCase = true)
            ) {
                val deg = parseDmsToDegrees(trimmed)
                return if (deg != null && deg <= 30.0) {
                    buildGrahaFromLongitude(meta, (rasi.number - 1) * 30.0 + deg, isRetro)
                } else {
                    buildGrahaFromRasiOnly(meta, rasi, isRetro)
                }
            }
        }
        return null
    }

    private fun buildGrahaFromLongitude(
        meta: PlanetMeta,
        fullLongitude: Double,
        isRetrograde: Boolean = meta.id in setOf("rahu", "ketu")
    ): GrahaPosition {
        val normLon = fullLongitude.mod(360.0)
        val rasiNum = (floor(normLon / 30.0).toInt().mod(12)) + 1
        val rasi = RasiInfo.fromNumber(rasiNum)
        val degInSign = normLon.mod(30.0)
        val (nak, nakLord, pada) = computeNakshatraAndPada(normLon)
        val navamsaRasi = computeNavamsaRasi(normLon)

        return GrahaPosition(
            id = meta.id,
            name = meta.englishName,
            sanskritName = meta.sanskritName,
            shortLabel = meta.shortLabel,
            symbol = meta.symbol,
            rasi = rasi,
            house = 0,
            degreeInSign = degInSign,
            fullLongitude = normLon,
            formattedDegree = formatDegreesMinutesSeconds(degInSign),
            nakshatra = nak,
            nakshatraLord = nakLord,
            pada = pada,
            isRetrograde = isRetrograde,
            dignity = computeDignity(meta, rasi),
            navamsaRasi = navamsaRasi
        )
    }

    private fun buildGrahaFromRasiOnly(
        meta: PlanetMeta,
        rasi: RasiInfo,
        isRetrograde: Boolean
    ): GrahaPosition {
        return GrahaPosition(
            id = meta.id,
            name = meta.englishName,
            sanskritName = meta.sanskritName,
            shortLabel = meta.shortLabel,
            symbol = meta.symbol,
            rasi = rasi,
            house = 0,
            degreeInSign = null,
            fullLongitude = null,
            formattedDegree = "—",
            nakshatra = "—",
            nakshatraLord = "—",
            pada = null,
            isRetrograde = isRetrograde,
            dignity = computeDignity(meta, rasi),
            navamsaRasi = rasi
        )
    }

    private fun extractStandaloneLagna(root: JSONObject): GrahaPosition? {
        val lagnaMeta = KNOWN_PLANETS.first { it.id == "lagna" }
        for (key in listOf("ascendant", "lagna", "asc", "rising_sign", "lagna_sign")) {
            val v = root.opt(key) ?: continue
            when (v) {
                is JSONObject -> parseSinglePlanetObject(lagnaMeta, v)?.let { return it }
                is Number -> return buildGrahaFromLongitude(lagnaMeta, v.toDouble(), false)
                is String -> {
                    parsePlanetFromString(lagnaMeta, v)?.let { return it }
                    RasiInfo.fromNameOrNull(v)?.let { return buildGrahaFromRasiOnly(lagnaMeta, it, false) }
                }
            }
        }
        return null
    }

    private fun applyExplicitVargaIfPresent(
        root: JSONObject,
        navamsaMap: Map<Int, List<GrahaPosition>>
    ) {
        // Navamsa positions are already computed accurately from planet longitudes or planet.navamsa fields.
    }

    private fun computeNakshatraAndPada(fullLongitude: Double): Triple<String, String, Int> {
        val norm = fullLongitude.mod(360.0)
        val nakSpan = 360.0 / 27.0 // 13.3333333°
        val padaSpan = nakSpan / 4.0 // 3.3333333°
        val nakIndex = floor(norm / nakSpan).toInt().coerceIn(0, 26)
        val remInNak = norm - (nakIndex * nakSpan)
        val pada = (floor(remInNak / padaSpan).toInt() + 1).coerceIn(1, 4)
        val (name, lord) = NAKSHATRAS[nakIndex]
        return Triple(name, lord, pada)
    }

    private fun computeNavamsaRasi(fullLongitude: Double): RasiInfo {
        val norm = fullLongitude.mod(360.0)
        val navamsaSpan = 30.0 / 9.0 // 3° 20'
        val totalPadas = floor(norm / navamsaSpan).toInt()
        val navamsaRasiNum = (totalPadas.mod(12)) + 1
        return RasiInfo.fromNumber(navamsaRasiNum)
    }

    private fun computeDignity(meta: PlanetMeta, rasi: RasiInfo): String {
        return when {
            meta.exaltedRasi == rasi -> "Exalted (Uchcha)"
            meta.debilitatedRasi == rasi -> "Debilitated (Neecha)"
            rasi in meta.ownRasis -> "Own Sign (Swakshetra)"
            else -> ""
        }
    }

    fun formatDegreesMinutesSeconds(degrees: Double): String {
        val totalSeconds = kotlin.math.round(abs(degrees) * 3600.0).toInt()
        val d = totalSeconds / 3600
        val m = (totalSeconds % 3600) / 60
        val s = totalSeconds % 60
        return "%02d° %02d' %02d\"".format(d, m, s)
    }

    private fun parseDmsToDegrees(text: String): Double? {
        val regex = Regex("""(\d+(?:\.\d+)?)\s*[°d:\s]\s*(\d+(?:\.\d+)?)?\s*['m:\s]?\s*(\d+(?:\.\d+)?)?""")
        val match = regex.find(text) ?: return null
        val d = match.groupValues.getOrNull(1)?.toDoubleOrNull() ?: return null
        val m = match.groupValues.getOrNull(2)?.toDoubleOrNull() ?: 0.0
        val s = match.groupValues.getOrNull(3)?.toDoubleOrNull() ?: 0.0
        return d + (m / 60.0) + (s / 3600.0)
    }

    private fun extractPanchanga(
        root: JSONObject,
        request: HoroscopeRequest,
        grahas: List<GrahaPosition>,
        lagnaRasi: RasiInfo
    ): PanchangaSummary {
        val horoscopeObj = root.optJSONObject("horoscope")
        val calendarInfo = horoscopeObj?.optJSONObject("calendar_info")
        val panchangaObj = calendarInfo
            ?: root.optJSONObject("panchanga")
            ?: root.optJSONObject("panchang")
            ?: root.optJSONObject("birth_details")
            ?: root.optJSONObject("metadata")
            ?: root

        val sun = grahas.firstOrNull { it.id == "sun" }
        val moon = grahas.firstOrNull { it.id == "moon" }

        val computedTithi = if (sun?.fullLongitude != null && moon?.fullLongitude != null) {
            val diff = (moon.fullLongitude - sun.fullLongitude).mod(360.0)
            val idx = floor(diff / 12.0).toInt().coerceIn(0, 29)
            TITHI_NAMES[idx]
        } else "—"

        val computedYoga = if (sun?.fullLongitude != null && moon?.fullLongitude != null) {
            val sum = (moon.fullLongitude + sun.fullLongitude).mod(360.0)
            val idx = floor(sum / (360.0 / 27.0)).toInt().coerceIn(0, 26)
            YOGA_NAMES[idx]
        } else "—"

        val computedVara = runCatching {
            val dt = LocalDate.parse(request.date, DateTimeFormatter.ISO_LOCAL_DATE)
            when (dt.dayOfWeek.value) {
                1 -> "Somavara (Monday)"
                2 -> "Mangalavara (Tuesday)"
                3 -> "Budhavara (Wednesday)"
                4 -> "Guruvara (Thursday)"
                5 -> "Shukravara (Friday)"
                6 -> "Shanivara (Saturday)"
                else -> "Ravivara (Sunday)"
            }
        }.getOrDefault("—")

        val tithi = findScalarValue(panchangaObj, "Tithi", "tithi")
            ?: findScalarValue(root, "tithi")
            ?: computedTithi
        val vara = findScalarValue(panchangaObj, "Day", "vara", "weekday", "day", "vaara")
            ?: findScalarValue(root, "vara", "weekday")
            ?: computedVara
        val nakshatra = findScalarValue(panchangaObj, "Nakshatram", "nakshatra", "janma_nakshatra", "moon_nakshatra", "star")
            ?: moon?.let { if (it.nakshatra != "—") "${it.nakshatra} (Pada ${it.pada ?: 1})" else null }
            ?: "—"
        val yoga = findScalarValue(panchangaObj, "Yoga", "yoga", "nitya_yoga")
            ?: findScalarValue(root, "yoga")
            ?: computedYoga
        val karana = findScalarValue(panchangaObj, "Karana", "karana", "karan")
            ?: findScalarValue(root, "karana")
            ?: "—"
        val ayanamsaVal = horoscopeObj?.optDouble("ayanamsa_value")?.takeIf { !it.isNaN() }
        val ayanamsa = ayanamsaVal?.let { "Lahiri (${formatDegreesMinutesSeconds(it)})" }
            ?: findScalarValue(panchangaObj, "ayanamsa", "ayanamsha")
            ?: findScalarValue(root, "ayanamsa", "ayanamsha")
            ?: "Lahiri (Chitrapaksha)"
        val sunrise = findScalarValue(panchangaObj, "Sun Rise", "sunrise", "sun_rise")
            ?: findScalarValue(root, "sunrise")
            ?: "—"
        val sunset = findScalarValue(panchangaObj, "Sun Set", "sunset", "sun_set")
            ?: findScalarValue(root, "sunset")
            ?: "—"

        val rasiOfMoon = moon?.let { "${it.rasi.sanskritName} (${it.rasi.englishName})" }
            ?: findScalarValue(panchangaObj, "Raasi", "moon_sign", "rasi", "chandra_rasi")
            ?: findScalarValue(root, "moon_sign", "rasi", "chandra_rasi")
            ?: "—"

        val lagnaSummary = "${lagnaRasi.sanskritName} (${lagnaRasi.englishName})"

        return PanchangaSummary(
            tithi = tithi,
            vara = vara,
            nakshatra = nakshatra,
            yoga = yoga,
            karana = karana,
            ayanamsa = ayanamsa,
            sunrise = sunrise,
            sunset = sunset,
            rasiOfMoon = rasiOfMoon,
            lagnaSummary = lagnaSummary
        )
    }

    private fun extractDashas(
        root: JSONObject,
        request: HoroscopeRequest,
        moon: GrahaPosition?
    ): List<DashaPeriod> {
        val result = mutableListOf<DashaPeriod>()

        // Look for explicit dasha keys in root
        for (key in listOf("dasha", "dashas", "vimshottari", "vimshottari_dasha", "mahadasha", "mahadashas", "dasa")) {
            val node = root.opt(key) ?: continue
            when (node) {
                is JSONArray -> {
                    for (i in 0 until node.length()) {
                        val item = node.optJSONObject(i) ?: continue
                        val lord = firstStringOrNull(item, "lord", "planet", "mahadasha", "dasa_lord", "name", "ruler") ?: continue
                        val start = firstStringOrNull(item, "start", "start_date", "from", "begin") ?: "—"
                        val end = firstStringOrNull(item, "end", "end_date", "to", "until") ?: "—"
                        val duration = firstStringOrNull(item, "duration", "years", "period") ?: ""
                        val isCurrent = item.optBoolean("is_current", false) || item.optBoolean("current", false)
                        result.add(
                            DashaPeriod(
                                lord = lord,
                                startDate = start,
                                endDate = end,
                                durationYears = duration,
                                isCurrent = isCurrent
                            )
                        )
                    }
                }
                is JSONObject -> {
                    val nestedArr = node.optJSONArray("periods")
                        ?: node.optJSONArray("mahadashas")
                        ?: node.optJSONArray("dashas")
                    if (nestedArr != null) {
                        for (i in 0 until nestedArr.length()) {
                            val item = nestedArr.optJSONObject(i) ?: continue
                            val lord = firstStringOrNull(item, "lord", "planet", "name") ?: continue
                            val start = firstStringOrNull(item, "start", "start_date", "from") ?: "—"
                            val end = firstStringOrNull(item, "end", "end_date", "to") ?: "—"
                            result.add(DashaPeriod(lord = lord, startDate = start, endDate = end))
                        }
                    } else {
                        node.keys().forEach { k ->
                            val v = node.opt(k)
                            if (v is JSONObject) {
                                val start = firstStringOrNull(v, "start", "start_date", "from") ?: "—"
                                val end = firstStringOrNull(v, "end", "end_date", "to") ?: "—"
                                result.add(DashaPeriod(lord = formatKeyTitle(k), startDate = start, endDate = end))
                            } else if (v is String) {
                                result.add(DashaPeriod(lord = formatKeyTitle(k), startDate = v, endDate = ""))
                            }
                        }
                    }
                }
            }
        }

        if (result.isNotEmpty()) return result

        // Compute authentic Vimshottari Mahadasha sequence from Moon's sidereal longitude & birth date
        val moonLon = moon?.fullLongitude ?: return emptyList()
        val birthDate = runCatching { LocalDate.parse(request.date, DateTimeFormatter.ISO_LOCAL_DATE) }.getOrNull()
            ?: return emptyList()

        val nakSpan = 360.0 / 27.0
        val normMoon = moonLon.mod(360.0)
        val nakIndex = floor(normMoon / nakSpan).toInt().coerceIn(0, 26)
        val fractionTraversed = (normMoon - (nakIndex * nakSpan)) / nakSpan
        val fractionRemaining = (1.0 - fractionTraversed).coerceIn(0.0, 1.0)

        val startDashaIndex = nakIndex % 9
        var cursorDate = birthDate
        val today = LocalDate.now()

        for (offset in 0 until 9) {
            val idx = (startDashaIndex + offset) % 9
            val (lord, fullYears) = VIMSHOTTARI_YEARS[idx]
            val effectiveYears = if (offset == 0) fullYears * fractionRemaining else fullYears
            val daysToAdd = (effectiveYears * 365.2425).toLong()
            val endDate = cursorDate.plusDays(daysToAdd)
            val isCurrent = !today.isBefore(cursorDate) && today.isBefore(endDate)

            result.add(
                DashaPeriod(
                    lord = lord,
                    startDate = cursorDate.toString(),
                    endDate = endDate.toString(),
                    durationYears = if (offset == 0) "%.1f yrs (bal)".format(effectiveYears) else "${fullYears.toInt()} yrs",
                    isCurrent = isCurrent
                )
            )
            cursorDate = endDate
        }

        return result
    }

    private fun stripHtmlTags(raw: String): String {
        return raw
            .replace(Regex("(?i)<br\\s*/?>"), " • ")
            .replace(Regex("<[^>]+>"), "")
            .replace("&nbsp;", " ")
            .replace("&amp;", "&")
            .replace(Regex("\\s+"), " ")
            .trim()
    }

    private fun extractDynamicSections(root: JSONObject): List<ApiSection> {
        val horoscopeObj = root.optJSONObject("horoscope")
        if (horoscopeObj != null && horoscopeObj.optJSONObject("divisional_charts") != null) {
            return extractStructuredJagannathaSections(root, horoscopeObj)
        }

        val sections = mutableListOf<ApiSection>()
        val topLevelScalars = mutableListOf<Pair<String, String>>()

        val keys = root.keys().asSequence().toList()
        for (key in keys) {
            when (val value = root.opt(key)) {
                is String, is Number, is Boolean -> {
                    topLevelScalars.add(formatKeyTitle(key) to formatScalarNumber(value))
                }
                is JSONObject -> {
                    parseObjectIntoSections(formatKeyTitle(key), value, sections)
                }
                is JSONArray -> {
                    parseArrayIntoSections(formatKeyTitle(key), value, sections)
                }
            }
        }

        if (topLevelScalars.isNotEmpty()) {
            sections.add(0, ApiSection.KeyValueSection("Overview & Metadata", topLevelScalars))
        }
        return deduplicateSectionTitles(sections)
    }

    private fun extractStructuredJagannathaSections(
        root: JSONObject,
        horoscope: JSONObject
    ): List<ApiSection> {
        val sections = mutableListOf<ApiSection>()

        // 1. Birth Details & Calendar Almanac (Panchanga)
        val birthDetails = root.optJSONObject("birth_details")
        val calendarInfo = horoscope.optJSONObject("calendar_info")
        val panchangEntries = mutableListOf<Pair<String, String>>()
        if (birthDetails != null) {
            birthDetails.keys().forEach { k ->
                panchangEntries.add(formatKeyTitle(k) to formatScalarNumber(birthDetails.opt(k)))
            }
        }
        horoscope.optDouble("ayanamsa_value").takeIf { !it.isNaN() }?.let {
            panchangEntries.add("Ayanamsa (Lahiri)" to formatDegreesMinutesSeconds(it))
        }
        horoscope.optDouble("julian_day").takeIf { !it.isNaN() }?.let {
            panchangEntries.add("Julian Day" to "%.4f".format(it))
        }
        if (panchangEntries.isNotEmpty()) {
            sections.add(ApiSection.KeyValueSection("Birth Coordinates & Astronomical Constants", panchangEntries))
        }

        if (calendarInfo != null) {
            val calEntries = mutableListOf<Pair<String, String>>()
            calendarInfo.keys().forEach { k ->
                val cleanKey = k.trimEnd(':').trim()
                calEntries.add(cleanKey to formatScalarNumber(calendarInfo.opt(k)))
            }
            if (calEntries.isNotEmpty()) {
                sections.add(ApiSection.KeyValueSection("Vedic Panchanga & Muhurta Almanac", calEntries))
            }
        }

        // 2. Graha Sphuta (D-1 Rasi + Nakshatra Pada + Planetary States)
        val divCharts = horoscope.optJSONObject("divisional_charts")
        val d1Obj = divCharts?.optJSONObject("D-1_rasi")
        val nakObj = horoscope.optJSONObject("nakshatra_pada")
        if (d1Obj != null) {
            val grahaRows = mutableListOf<List<String>>()
            val orderedBodies = listOf("Ascendant", "Sun", "Moon", "Mars", "Mercury", "Jupiter", "Venus", "Saturn", "Rahu", "Ketu")
            val bodyKeys = orderedBodies + d1Obj.keys().asSequence().filter { it !in orderedBodies }.toList()
            for (body in bodyKeys) {
                val bObj = d1Obj.optJSONObject(body) ?: continue
                val sign = bObj.optString("sign", "—")
                val deg = bObj.optDouble("longitude")
                val degFormatted = if (!deg.isNaN()) formatDegreesMinutesSeconds(deg) else "—"
                val nInfo = nakObj?.optJSONObject(body)
                val nakName = nInfo?.optString("nakshatra", "—") ?: "—"
                val pada = nInfo?.optInt("pada", 0)?.takeIf { it > 0 }?.toString() ?: "—"
                val nakLord = nInfo?.optString("nakshatra_lord", "—") ?: "—"
                grahaRows.add(listOf(body, sign, degFormatted, nakName, "Pada $pada", nakLord))
            }
            if (grahaRows.isNotEmpty()) {
                sections.add(
                    ApiSection.TableSection(
                        title = "Graha Sphuta & Nakshatra Pada (D-1 Rasi)",
                        headers = listOf("Graha / Body", "Rasi (Sign)", "Longitude", "Nakshatra", "Pada", "Star Lord"),
                        rows = grahaRows
                    )
                )
            }
        }

        val planetaryStates = horoscope.optJSONObject("planetary_states")
        if (planetaryStates != null) {
            val stateEntries = mutableListOf<Pair<String, String>>()
            planetaryStates.keys().forEach { k ->
                stateEntries.add(formatKeyTitle(k) to formatScalarNumber(planetaryStates.opt(k)))
            }
            val retroArr = horoscope.optJSONArray("retrograde_planets")
            if (retroArr != null && stateEntries.none { it.first.contains("Retrograde", ignoreCase = true) }) {
                stateEntries.add("Retrograde Planets" to formatScalarNumber(retroArr))
            }
            if (stateEntries.isNotEmpty()) {
                sections.add(ApiSection.KeyValueSection("Planetary Dignities & States (Avasthas)", stateEntries))
            }
        }

        // 3. Bhavas, Special Lagnas, Upagrahas, Sphutas & Sahams
        val specialLagnas = horoscope.optJSONObject("special_lagnas")
        if (specialLagnas != null) {
            sections.add(buildSignLongitudeTable("Special Lagnas (Bhava, Hora, Ghati, Vighati, Sree, Varnada)", "Lagna Type", specialLagnas))
        }

        val upagrahas = horoscope.optJSONObject("upagrahas")
        if (upagrahas != null) {
            sections.add(buildSignLongitudeTable("Upagrahas & Aprakasha Grahas (Mandi, Gulika, Dhuma, etc.)", "Upagraha", upagrahas))
        }

        val sphutaObj = horoscope.optJSONObject("sphuta")
        if (sphutaObj != null) {
            sections.add(buildSignLongitudeTable("Mathematical Sphutas (Bhrigu Bindu, Prana, Deha, Mrityu, Tri/Chatusphuta)", "Sphuta Point", sphutaObj))
        }

        val sahamsObj = horoscope.optJSONObject("sahams")
        if (sahamsObj != null) {
            sections.add(buildSignLongitudeTable("Tajaka & Parashari Sahams (36 Sensitive Points)", "Saham Name", sahamsObj))
        }

        // 4. Shodashavarga & 23 Divisional Charts
        if (divCharts != null) {
            val vargaKeys = divCharts.keys().asSequence().toList()
            for (vKey in vargaKeys) {
                val vObj = divCharts.optJSONObject(vKey) ?: continue
                val cleanTitle = formatVargaTitle(vKey)
                sections.add(buildSignLongitudeTable(cleanTitle, "Graha", vObj))
            }
        }

        // 5. Jaimini Chara Karakas & Arudha Padas
        val charaKarakas = horoscope.optJSONObject("chara_karakas")
        if (charaKarakas != null) {
            val karakaRows = mutableListOf<List<String>>()
            charaKarakas.keys().forEach { k ->
                val kObj = charaKarakas.optJSONObject(k) ?: return@forEach
                val planet = kObj.optString("planet", "—")
                val sign = kObj.optString("sign", "—")
                val lon = kObj.optDouble("longitude")
                val lonStr = if (!lon.isNaN()) formatDegreesMinutesSeconds(lon) else "—"
                karakaRows.add(listOf(formatKeyTitle(k), planet, sign, lonStr))
            }
            if (karakaRows.isNotEmpty()) {
                sections.add(
                    ApiSection.TableSection(
                        title = "Jaimini Chara Karakas (Atmakaraka to Darakaraka)",
                        headers = listOf("Jaimini Karaka", "Graha", "Rasi", "Degree"),
                        rows = karakaRows
                    )
                )
            }
        }

        val arudhaPadhas = horoscope.optJSONObject("arudha_padhas")
        if (arudhaPadhas != null) {
            val bhavaArudha = arudhaPadhas.optJSONObject("bhava_arudhas")
            if (bhavaArudha != null) {
                val entries = bhavaArudha.keys().asSequence().map { k ->
                    "Arudha Pada ${k.uppercase()} (House ${k.removePrefix("A")})" to formatScalarNumber(bhavaArudha.opt(k))
                }.toList()
                if (entries.isNotEmpty()) {
                    sections.add(ApiSection.KeyValueSection("Jaimini Bhava Arudha Padas (A1 Lagna Pada to A12 Upapada)", entries))
                }
            }
            val dchartArudhas = arudhaPadhas.optJSONObject("dchart_arudhas")
            if (dchartArudhas != null) {
                val headers = listOf("Varga Chart", "A1 (AL)", "A2", "A3", "A4", "A5", "A6", "A7 (Darapada)", "A9", "A10 (Rajyapada)", "A12 (UL)")
                val padKeys = listOf("A1", "A2", "A3", "A4", "A5", "A6", "A7", "A9", "A10", "A12")
                val rows = mutableListOf<List<String>>()
                dchartArudhas.keys().forEach { vKey ->
                    val vPadObj = dchartArudhas.optJSONObject(vKey) ?: return@forEach
                    rows.add(listOf(formatKeyTitle(vKey)) + padKeys.map { pk -> vPadObj.optString(pk, "—") })
                }
                if (rows.isNotEmpty()) {
                    sections.add(ApiSection.TableSection("Divisional Arudha Padas Across Vargas", headers, rows))
                }
            }
        }

        // 6. Shadbala, Bhava Bala, Vimsopaka Bala & Ashtakavarga
        val shadBala = horoscope.optJSONObject("shad_bala")
        if (shadBala != null) {
            formatShadBalaSections(shadBala, sections)
        }

        val otherBala = horoscope.optJSONObject("other_bala")
        if (otherBala != null) {
            val entries = otherBala.keys().asSequence().map { k ->
                formatKeyTitle(k) to formatBalaValue(otherBala.opt(k))
            }.toList()
            if (entries.isNotEmpty()) {
                sections.add(ApiSection.KeyValueSection("Auxiliary Planetary & Directional Strengths (Other Bala)", entries))
            }
        }

        val vimsopaka = horoscope.optJSONObject("vimsopaka_bala")
        if (vimsopaka != null) {
            val vRows = mutableListOf<List<String>>()
            val vCategories = vimsopaka.keys().asSequence().toList()
            val planets = listOf("Sun", "Moon", "Mars", "Mercury", "Jupiter", "Venus", "Saturn", "Rahu", "Ketu")
            for (p in planets) {
                val rowVals = mutableListOf(p)
                var hasAny = false
                for (cat in vCategories) {
                    val catObj = vimsopaka.optJSONObject(cat)
                    val score = catObj?.opt(p)
                    if (score != null) hasAny = true
                    rowVals.add(formatScalarNumber(score))
                }
                if (hasAny) vRows.add(rowVals)
            }
            if (vRows.isNotEmpty()) {
                sections.add(
                    ApiSection.TableSection(
                        title = "Vimsopaka Bala (20-Point Divisional Strength)",
                        headers = listOf("Graha") + vCategories.map { formatKeyTitle(it) },
                        rows = vRows
                    )
                )
            }
        }

        val ashtakavarga = horoscope.optJSONObject("ashtakavarga")
        if (ashtakavarga != null) {
            formatAshtakavargaSections(ashtakavarga, sections)
        }

        // 7. Parashari Yogas, Raja Yogas, Doshas & Aspects
        val yogasObj = horoscope.optJSONObject("yogas")
        if (yogasObj != null) {
            val summaryObj = yogasObj.optJSONObject("summary")
            if (summaryObj != null) {
                val sumEntries = summaryObj.keys().asSequence().map { k ->
                    formatKeyTitle(k) to formatScalarNumber(summaryObj.opt(k))
                }.toList()
                if (sumEntries.isNotEmpty()) {
                    sections.add(ApiSection.KeyValueSection("Parashari & Raja Yoga Summary", sumEntries))
                }
            }
            val rajaYogaList = yogasObj.optJSONObject("raja_yoga_list")
            if (rajaYogaList != null && rajaYogaList.length() > 0) {
                sections.add(buildYogaTable("Classical Raja Yogas Found in Chart", rajaYogaList))
            }
            val yogaList = yogasObj.optJSONObject("yoga_list")
            if (yogaList != null && yogaList.length() > 0) {
                sections.add(buildYogaTable("Classical Parashari & Nabhasa Yogas (${yogaList.length()} Combinations)", yogaList))
            }
        }

        val doshasObj = horoscope.optJSONObject("doshas")
        if (doshasObj != null) {
            val doshaEntries = mutableListOf<Pair<String, String>>()
            doshasObj.keys().forEach { k ->
                val rawVal = doshasObj.optString(k, "")
                val cleanText = stripHtmlTags(rawVal)
                if (cleanText.isNotBlank()) {
                    doshaEntries.add(formatKeyTitle(k) to cleanText)
                }
            }
            if (doshaEntries.isNotEmpty()) {
                sections.add(ApiSection.KeyValueSection("Classical Dosha Analysis (Kala Sarpa, Manglik, Pitru, Guru Chandala, Ganda Moola)", doshaEntries))
            }
        }

        val saturnTransits = horoscope.optJSONObject("saturn_transits")
        if (saturnTransits != null) {
            val transitEntries = saturnTransits.keys().asSequence().map { k ->
                formatKeyTitle(k) to formatScalarNumber(saturnTransits.opt(k))
            }.toList()
            if (transitEntries.isNotEmpty()) {
                sections.add(ApiSection.KeyValueSection("Shani Gochara & Sade Sati (Saturn Transit Periods)", transitEntries))
            }
        }

        // 8. Graha Dashas & Rasi Dashas (Summarized cleanly into Mahadasha/Antardasha milestones)
        val grahaDashas = horoscope.optJSONObject("graha_dashas")
        if (grahaDashas != null) {
            formatDashaSystemGroup("Nakshatra / Graha Dasha", grahaDashas, sections)
        }
        val rasiDashas = horoscope.optJSONObject("rasi_dashas")
        if (rasiDashas != null) {
            formatDashaSystemGroup("Jaimini / Rasi Dasha", rasiDashas, sections)
        }

        return deduplicateSectionTitles(sections)
    }

    private fun buildSignLongitudeTable(
        title: String,
        entityHeader: String,
        obj: JSONObject
    ): ApiSection.TableSection {
        val rows = mutableListOf<List<String>>()
        val orderedBodies = listOf("Ascendant", "Sun", "Moon", "Mars", "Mercury", "Jupiter", "Venus", "Saturn", "Rahu", "Ketu")
        val allKeys = obj.keys().asSequence().toList()
        val sortedKeys = orderedBodies.filter { it in allKeys } + allKeys.filter { it !in orderedBodies }

        for (k in sortedKeys) {
            val v = obj.opt(k)
            if (v is JSONObject) {
                val sign = v.optString("sign", "—")
                val rasiInfo = RasiInfo.fromNameOrNull(sign)
                val signDisplay = if (rasiInfo != null) "${rasiInfo.sanskritName} (${rasiInfo.englishName})" else sign
                val lon = v.optDouble("longitude")
                val lonStr = if (!lon.isNaN()) formatDegreesMinutesSeconds(lon) else "—"
                val lord = rasiInfo?.lord ?: "—"
                rows.add(listOf(formatKeyTitle(k), signDisplay, lonStr, lord))
            } else {
                rows.add(listOf(formatKeyTitle(k), formatScalarNumber(v), "—", "—"))
            }
        }
        return ApiSection.TableSection(
            title = title,
            headers = listOf(entityHeader, "Rasi (Sign)", "Degree (DMS)", "Sign Lord"),
            rows = rows
        )
    }

    private fun formatVargaTitle(rawKey: String): String {
        val vargaDescriptions = mapOf(
            "D-1_rasi" to "D-1 Rasi Chart (Physical Body & General Destiny)",
            "D-2_hora" to "D-2 Hora Chart (Wealth & Financial Prosperity)",
            "D-3_drekkana" to "D-3 Drekkana Chart (Siblings, Courage & Initiative)",
            "D-4_chaturthamsa" to "D-4 Chaturthamsa Chart (Property, Residence & Fortune)",
            "D-5_panchamsa" to "D-5 Panchamsa Chart (Fame, Authority & Spiritual Merit)",
            "D-6_shashthamsa" to "D-6 Shashthamsa Chart (Health & Obstacles)",
            "D-7_saptamsa" to "D-7 Saptamsa Chart (Children, Progeny & Creative Legacy)",
            "D-8_ashtamsa" to "D-8 Ashtamsa Chart (Longevity & Sudden Transformations)",
            "D-9_navamsa" to "D-9 Navamsa Chart (Dharma, Marriage & Inner Fruit of Planets)",
            "D-10_dasamsa" to "D-10 Dasamsa Chart (Career, Profession & Karma)",
            "D-11_rudramsa" to "D-11 Rudramsa Chart (Gains & Victory over Adversity)",
            "D-12_dwadasamsa" to "D-12 Dwadasamsa Chart (Parents & Ancestral Lineage)",
            "D-16_shodasamsa" to "D-16 Shodasamsa Chart (Vehicles, Comforts & Inner Happiness)",
            "D-20_vimsamsa" to "D-20 Vimsamsa Chart (Upasana, Devotion & Spiritual Progress)",
            "D-24_chaturvimsamsa" to "D-24 Siddhamsa Chart (Higher Learning, Vidya & Wisdom)",
            "D-27_nakshatramsa" to "D-27 Bhamsa / Saptavimsamsa Chart (Inherent Strengths & Weaknesses)",
            "D-30_trimsamsa" to "D-30 Trimsamsa Chart (Arishta, Misfortunes & Subconscious Karmas)",
            "D-40_khavedamsa" to "D-40 Khavedamsa Chart (Maternal Legacy & Auspicious Events)",
            "D-45_akshavedamsa" to "D-45 Akshavedamsa Chart (Paternal Legacy & Ethical Character)",
            "D-60_shashtiamsa" to "D-60 Shashtiamsa Chart (Past-Life Karma & Root Blueprint)"
        )
        return vargaDescriptions[rawKey] ?: "Varga Chart • ${formatKeyTitle(rawKey)}"
    }

    private fun formatShadBalaSections(
        shadBalaObj: JSONObject,
        sections: MutableList<ApiSection>
    ) {
        val matrix = shadBalaObj.optJSONArray("shad_bala")
        if (matrix != null && matrix.length() > 0) {
            val rowLabels = listOf(
                "Sthana Bala (Positional)",
                "Dig Bala (Directional)",
                "Kaala Bala (Temporal)",
                "Cheshta Bala (Motional)",
                "Naisargika Bala (Natural)",
                "Drik Bala (Aspectual)",
                "Total Shadbala (Virupas)",
                "Shadbala in Rupas",
                "Relative Strength Ratio"
            )
            val headers = listOf("Shadbala Component", "Sun", "Moon", "Mars", "Mercury", "Jupiter", "Venus", "Saturn")
            val rows = mutableListOf<List<String>>()
            for (i in 0 until matrix.length()) {
                val arr = matrix.optJSONArray(i) ?: continue
                val label = rowLabels.getOrElse(i) { "Component #${i + 1}" }
                val vals = (0 until arr.length().coerceAtMost(7)).map { idx ->
                    formatScalarNumber(arr.opt(idx))
                }
                rows.add(listOf(label) + vals)
            }
            if (rows.isNotEmpty()) {
                sections.add(ApiSection.TableSection("Shadbala Six-Fold Planetary Strength Matrix", headers, rows))
            }
        }

        val bhavaBala = shadBalaObj.optJSONArray("bhava_bala")
        if (bhavaBala != null && bhavaBala.length() > 0) {
            val first = bhavaBala.opt(0)
            if (first is JSONArray) {
                val rows = mutableListOf<List<String>>()
                for (h in 0 until 12) {
                    val hRow = mutableListOf("Bhava ${h + 1} (${RasiInfo.fromNumber(h + 1).sanskritName})")
                    for (r in 0 until bhavaBala.length()) {
                        val subArr = bhavaBala.optJSONArray(r)
                        if (subArr != null && h < subArr.length()) {
                            hRow.add(formatScalarNumber(subArr.opt(h)))
                        }
                    }
                    rows.add(hRow)
                }
                val colHeaders = listOf("House / Bhava") + (0 until bhavaBala.length()).map { idx ->
                    when (idx) {
                        0 -> "Bhavadhipati Bala"
                        1 -> "Bhava Digbala"
                        2 -> "Bhava Drishti Bala"
                        3 -> "Total Bhava Bala"
                        else -> "Metric ${idx + 1}"
                    }
                }
                sections.add(ApiSection.TableSection("Bhava Bala (12 House Strengths)", colHeaders, rows))
            }
        }
    }

    private fun formatBalaValue(value: Any?): String {
        if (value is JSONArray) {
            val planets = listOf("Sun", "Moon", "Mars", "Mercury", "Jupiter", "Venus", "Saturn", "Rahu", "Ketu")
            if (value.length() in 7..9 && (0 until value.length()).all { value.opt(it) is Number }) {
                return (0 until value.length()).joinToString(" • ") { idx ->
                    "${planets.getOrElse(idx) { "P${idx + 1}" }}: ${formatScalarNumber(value.opt(idx))}"
                }
            }
        }
        return formatScalarNumber(value)
    }

    private fun formatAshtakavargaSections(
        ashtaka: JSONObject,
        sections: MutableList<ApiSection>
    ) {
        val sav = ashtaka.optJSONArray("samudhaya_ashtaka_varga")
        val rasiPindas = ashtaka.optJSONArray("raasi_pindas")
        val grahaPindas = ashtaka.optJSONArray("graha_pindas")

        if (sav != null && sav.length() == 12) {
            val rows = (0 until 12).map { idx ->
                val rasi = RasiInfo.fromNumber(idx + 1)
                val bindus = sav.optInt(idx, 0)
                val strength = when {
                    bindus >= 30 -> "Very Strong (Shubha)"
                    bindus >= 28 -> "Balanced (Madhyama)"
                    else -> "Needs Support ($bindus rekhas)"
                }
                listOf("${rasi.number}. ${rasi.sanskritName} (${rasi.englishName})", bindus.toString(), rasi.lord, strength)
            }
            sections.add(
                ApiSection.TableSection(
                    title = "Sarvashtakavarga (Samudaya Bindus per Rasi)",
                    headers = listOf("Rasi (Sign)", "SAV Bindus", "Sign Lord", "Strength Assessment"),
                    rows = rows
                )
            )
        }

        val bhinna = ashtaka.optJSONObject("binna_ashtaka_varga")
        if (bhinna != null) {
            val signShort = (1..12).map { RasiInfo.fromNumber(it).sanskritName.take(3) }
            val headers = listOf("Body") + signShort + listOf("Total")
            val rows = mutableListOf<List<String>>()
            bhinna.keys().forEach { body ->
                val arr = bhinna.optJSONArray(body) ?: return@forEach
                val binduList = (0 until arr.length().coerceAtMost(12)).map { arr.optInt(it, 0) }
                val total = binduList.sum()
                rows.add(listOf(formatKeyTitle(body)) + binduList.map { it.toString() } + listOf(total.toString()))
            }
            if (rows.isNotEmpty()) {
                sections.add(
                    ApiSection.TableSection(
                        title = "Bhinna Ashtakavarga (Individual Planetary Rekhas in 12 Rasis)",
                        headers = headers,
                        rows = rows
                    )
                )
            }
        }

        val pindaEntries = mutableListOf<Pair<String, String>>()
        if (rasiPindas != null) pindaEntries.add("Rasi Pindas" to formatBalaValue(rasiPindas))
        if (grahaPindas != null) pindaEntries.add("Graha Pindas" to formatBalaValue(grahaPindas))
        if (pindaEntries.isNotEmpty()) {
            sections.add(ApiSection.KeyValueSection("Ashtakavarga Sodhya Pindas (Rasi & Graha Pindas)", pindaEntries))
        }
    }

    private fun buildYogaTable(title: String, yogaDict: JSONObject): ApiSection.TableSection {
        val rows = mutableListOf<List<String>>()
        yogaDict.keys().forEach { yKey ->
            val arr = yogaDict.optJSONArray(yKey)
            if (arr != null && arr.length() >= 4) {
                val chart = arr.optString(0, "D1")
                val yogaName = arr.optString(1, formatKeyTitle(yKey))
                val rule = stripHtmlTags(arr.optString(2, "—"))
                val interpretation = stripHtmlTags(arr.optString(3, "—"))
                rows.add(listOf(yogaName, chart, rule, interpretation))
            } else {
                rows.add(listOf(formatKeyTitle(yKey), "D1", "—", formatScalarNumber(yogaDict.opt(yKey))))
            }
        }
        return ApiSection.TableSection(
            title = title,
            headers = listOf("Yoga Name", "Varga", "Shastra Rule", "Classical Phala (Result)"),
            rows = rows
        )
    }

    private fun formatDashaSystemGroup(
        groupPrefix: String,
        dashaDict: JSONObject,
        sections: MutableList<ApiSection>
    ) {
        val keys = dashaDict.keys().asSequence().toList()
        for (k in keys) {
            val arr = dashaDict.optJSONArray(k) ?: continue
            if (arr.length() == 0) continue

            // Extract major transitions (Mahadasha/Antardasha boundary changes) so each dasha system is a crisp ~25-row table
            val summarizedRows = mutableListOf<List<String>>()
            var lastMahaAntar = ""
            for (i in 0 until arr.length()) {
                val item = arr.opt(i)
                if (item is JSONArray && item.length() >= 2) {
                    val periodLabel = item.optString(0, "—")
                    val startTimestamp = item.optString(1, "—")
                    val parts = periodLabel.split("-")
                    val maha = parts.getOrNull(0)?.trim() ?: periodLabel
                    val antar = parts.getOrNull(1)?.trim() ?: "—"
                    val pratyantar = parts.getOrNull(2)?.trim() ?: "—"
                    val mahaAntarKey = "$maha-$antar"
                    if (mahaAntarKey != lastMahaAntar && summarizedRows.size < 27) {
                        lastMahaAntar = mahaAntarKey
                        summarizedRows.add(listOf(maha, antar, pratyantar, startTimestamp.substringBefore(" ")))
                    }
                }
            }
            if (summarizedRows.isNotEmpty()) {
                sections.add(
                    ApiSection.TableSection(
                        title = "$groupPrefix • ${formatKeyTitle(k)}",
                        headers = listOf("Mahadasha", "Antardasha (Bhukti)", "Starting Sub-Lord", "Start Date"),
                        rows = summarizedRows
                    )
                )
            }
        }
    }

    private fun deduplicateSectionTitles(sections: List<ApiSection>): List<ApiSection> {
        val seenCounts = mutableMapOf<String, Int>()
        return sections.map { sec ->
            val count = (seenCounts[sec.title] ?: 0) + 1
            seenCounts[sec.title] = count
            if (count == 1) {
                sec
            } else {
                val uniqueTitle = "${sec.title} ($count)"
                when (sec) {
                    is ApiSection.KeyValueSection -> sec.copy(title = uniqueTitle)
                    is ApiSection.TableSection -> sec.copy(title = uniqueTitle)
                }
            }
        }
    }

    private fun parseObjectIntoSections(
        title: String,
        obj: JSONObject,
        sections: MutableList<ApiSection>
    ) {
        val scalars = mutableListOf<Pair<String, String>>()
        val subObjects = mutableListOf<Pair<String, JSONObject>>()
        val subArrays = mutableListOf<Pair<String, JSONArray>>()

        val keys = obj.keys().asSequence().toList()
        for (k in keys) {
            when (val v = obj.opt(k)) {
                is String, is Number, is Boolean -> scalars.add(formatKeyTitle(k) to stripHtmlTags(formatScalarNumber(v)))
                is JSONObject -> subObjects.add(k to v)
                is JSONArray -> {
                    if (isPrimitiveArray(v)) {
                        val joined = (0 until v.length()).map { formatScalarNumber(v.opt(it)) }.joinToString(", ")
                        scalars.add(formatKeyTitle(k) to joined.ifBlank { "—" })
                    } else {
                        subArrays.add(k to v)
                    }
                }
            }
        }

        if (scalars.isNotEmpty()) {
            sections.add(ApiSection.KeyValueSection(title, scalars))
        }

        if (subObjects.isNotEmpty()) {
            val allPrimitiveSubObjects = subObjects.all { (_, sub) ->
                sub.keys().asSequence().all { sk ->
                    val sv = sub.opt(sk)
                    sv is String || sv is Number || sv is Boolean || (sv is JSONArray && isPrimitiveArray(sv))
                }
            }
            if (allPrimitiveSubObjects && subObjects.size >= 2) {
                val colKeys = LinkedHashSet<String>()
                subObjects.forEach { (_, sub) ->
                    sub.keys().forEach { colKeys.add(it) }
                }
                val orderedCols = colKeys.take(8)
                val headers = listOf("Name") + orderedCols.map { formatKeyTitle(it) }
                val rows = subObjects.map { (rowKey, sub) ->
                    listOf(formatKeyTitle(rowKey)) + orderedCols.map { col ->
                        val cell = sub.opt(col)
                        if (cell is JSONArray) {
                            (0 until cell.length()).joinToString(", ") { formatScalarNumber(cell.opt(it)) }
                        } else {
                            formatScalarNumber(cell)
                        }
                    }
                }
                sections.add(ApiSection.TableSection(title, headers, rows))
            } else {
                for ((subKey, subObj) in subObjects) {
                    parseObjectIntoSections("$title • ${formatKeyTitle(subKey)}", subObj, sections)
                }
            }
        }

        for ((arrKey, arr) in subArrays) {
            parseArrayIntoSections("$title • ${formatKeyTitle(arrKey)}", arr, sections)
        }
    }

    private fun parseArrayIntoSections(
        title: String,
        arr: JSONArray,
        sections: MutableList<ApiSection>
    ) {
        if (arr.length() == 0) return
        val first = arr.opt(0)
        if (first is JSONObject) {
            val scalarCols = LinkedHashSet<String>()
            val nestedCols = LinkedHashSet<String>()

            for (i in 0 until arr.length()) {
                val item = arr.optJSONObject(i) ?: continue
                item.keys().forEach { k ->
                    val v = item.opt(k)
                    if (v is JSONObject || (v is JSONArray && !isPrimitiveArray(v))) {
                        nestedCols.add(k)
                    } else if (v != null && v != JSONObject.NULL) {
                        scalarCols.add(k)
                    }
                }
            }

            val orderedScalarCols = scalarCols.take(8)
            if (orderedScalarCols.isNotEmpty()) {
                val headers = orderedScalarCols.map { formatKeyTitle(it) }
                val rows = (0 until arr.length().coerceAtMost(50)).mapNotNull { idx ->
                    val item = arr.optJSONObject(idx) ?: return@mapNotNull null
                    orderedScalarCols.map { col -> formatScalarNumber(item.opt(col)) }
                }
                if (rows.isNotEmpty()) {
                    sections.add(ApiSection.TableSection(title, headers, rows))
                }
            }

            if (nestedCols.isNotEmpty()) {
                for (i in 0 until arr.length().coerceAtMost(20)) {
                    val item = arr.optJSONObject(i) ?: continue
                    val rowLabel = firstStringOrNull(
                        item,
                        "name", "lord", "planet", "graha", "rasi", "sign", "varga", "division", "title", "house", "type"
                    ) ?: "#${i + 1}"
                    for (nestedKey in nestedCols) {
                        val nestedVal = item.opt(nestedKey) ?: continue
                        val subTitle = "$title • ${formatKeyTitle(rowLabel)} (${formatKeyTitle(nestedKey)})"
                        when (nestedVal) {
                            is JSONObject -> parseObjectIntoSections(subTitle, nestedVal, sections)
                            is JSONArray -> parseArrayIntoSections(subTitle, nestedVal, sections)
                        }
                    }
                }
            }
        } else {
            val entries = (0 until arr.length().coerceAtMost(50)).map { idx ->
                "Item ${idx + 1}" to formatScalarNumber(arr.opt(idx))
            }
            sections.add(ApiSection.KeyValueSection(title, entries))
        }
    }

    private fun isPrimitiveArray(arr: JSONArray): Boolean {
        for (i in 0 until arr.length()) {
            val elem = arr.opt(i)
            if (elem is JSONObject || elem is JSONArray) return false
        }
        return true
    }

    private fun formatScalarNumber(value: Any?): String {
        return when (value) {
            null, JSONObject.NULL -> "—"
            is Boolean -> if (value) "Yes" else "No"
            is Double -> if (value == floor(value)) value.toLong().toString() else "%.2f".format(value).trimEnd('0').trimEnd('.')
            is Float -> "%.2f".format(value).trimEnd('0').trimEnd('.')
            is JSONArray -> {
                if (value.length() == 0) "—"
                else (0 until value.length())
                    .map { formatScalarNumber(value.opt(it)) }
                    .filter { it.isNotBlank() && it != "—" }
                    .joinToString(", ")
                    .ifBlank { "—" }
            }
            is JSONObject -> {
                val keys = value.keys().asSequence().toList()
                if (keys.isEmpty()) "—"
                else keys.mapNotNull { k ->
                    val v = formatScalarNumber(value.opt(k))
                    if (v == "—" || v.isBlank()) null else "${formatKeyTitle(k)}: $v"
                }.joinToString(" • ").ifBlank { "—" }
            }
            else -> {
                val str = value.toString().trim()
                if (str.startsWith("{") && str.endsWith("}")) {
                    runCatching { formatScalarNumber(JSONObject(str)) }.getOrDefault(str)
                } else if (str.startsWith("[") && str.endsWith("]")) {
                    runCatching { formatScalarNumber(JSONArray(str)) }.getOrDefault(str)
                } else {
                    str.ifBlank { "—" }
                }
            }
        }
    }

    private fun findScalarValue(obj: JSONObject, vararg keys: String): String? {
        for (k in keys) {
            val iter = obj.keys()
            while (iter.hasNext()) {
                val actualKey = iter.next()
                if (actualKey.equals(k, ignoreCase = true)) {
                    val v = obj.opt(actualKey)
                    if (v is String && v.isNotBlank()) return v
                    if (v is Number) return formatScalarNumber(v)
                    if (v is JSONObject) {
                        firstStringOrNull(v, "name", "value", "title", "label")?.let { return it }
                    }
                }
            }
        }
        return null
    }

    private fun firstStringOrNull(obj: JSONObject, vararg keys: String): String? {
        for (k in keys) {
            val iter = obj.keys()
            while (iter.hasNext()) {
                val actualKey = iter.next()
                if (actualKey.equals(k, ignoreCase = true)) {
                    val v = obj.opt(actualKey)
                    if (v is String && v.isNotBlank() && v != "null") return v
                }
            }
        }
        return null
    }

    private fun firstDoubleOrNull(obj: JSONObject, vararg keys: String): Double? {
        for (k in keys) {
            val iter = obj.keys()
            while (iter.hasNext()) {
                val actualKey = iter.next()
                if (actualKey.equals(k, ignoreCase = true)) {
                    when (val v = obj.opt(actualKey)) {
                        is Number -> return v.toDouble()
                        is String -> v.toDoubleOrNull()?.let { return it }
                    }
                }
            }
        }
        return null
    }

    private fun firstIntOrNull(obj: JSONObject, vararg keys: String): Int? {
        for (k in keys) {
            val iter = obj.keys()
            while (iter.hasNext()) {
                val actualKey = iter.next()
                if (actualKey.equals(k, ignoreCase = true)) {
                    when (val v = obj.opt(actualKey)) {
                        is Number -> return v.toInt()
                        is String -> v.toIntOrNull()?.let { return it }
                    }
                }
            }
        }
        return null
    }

    fun formatKeyTitle(rawKey: String): String {
        return rawKey
            .replace(Regex("(?<=[a-z])(?=[A-Z])"), " ")
            .replace(Regex("(?<=[A-Z])(?=[A-Z][a-z])"), " ")
            .replace("_", " ")
            .replace("-", " ")
            .split(" ")
            .filter { it.isNotBlank() }
            .joinToString(" ") { word ->
                word.replaceFirstChar { if (it.isLowerCase()) it.titlecase() else it.toString() }
            }
    }

    /**
     * Produces a compact, valid JSON representation guaranteed to be under 32 KB
     * so SQLite CursorWindow (2 MB limit) and Firestore document size limits are never exceeded,
     * while preserving all planetary longitudes, rasis, panchanga, and dashas for re-parsing.
     */
    fun toCompactStorageJson(parsed: ParsedHoroscope, maxChars: Int = 32_000): String {
        val raw = parsed.rawJson.trim()
        if (raw.length in 2..maxChars) {
            return raw
        }
        return runCatching {
            val root = JSONObject()
            val planetsObj = JSONObject()
            for (g in parsed.grahas) {
                val pObj = JSONObject()
                pObj.put("name", g.name)
                pObj.put("rasi", g.rasi.englishName)
                pObj.put("rasi_num", g.rasi.number)
                pObj.put("house", g.house)
                if (g.fullLongitude != null) pObj.put("longitude", g.fullLongitude)
                if (g.degreeInSign != null) pObj.put("degree", g.degreeInSign)
                pObj.put("retrograde", g.isRetrograde)
                pObj.put("combust", g.isCombust)
                pObj.put("nakshatra", g.nakshatra)
                pObj.put("nakshatra_lord", g.nakshatraLord)
                if (g.pada != null) pObj.put("pada", g.pada)
                if (g.karaka.isNotBlank()) pObj.put("karaka", g.karaka)
                planetsObj.put(g.id, pObj)
            }
            root.put("planets", planetsObj)

            val panchangaObj = JSONObject()
                .put("vara", parsed.panchanga.vara)
                .put("tithi", parsed.panchanga.tithi)
                .put("nakshatra", parsed.panchanga.nakshatra)
                .put("yoga", parsed.panchanga.yoga)
                .put("karana", parsed.panchanga.karana)
                .put("ayanamsa", parsed.panchanga.ayanamsa)
                .put("sunrise", parsed.panchanga.sunrise)
                .put("sunset", parsed.panchanga.sunset)
            root.put("panchanga", panchangaObj)

            val dashasArr = JSONArray()
            for (d in parsed.dashas) {
                dashasArr.put(
                    JSONObject()
                        .put("lord", d.lord)
                        .put("start_date", d.startDate)
                        .put("end_date", d.endDate)
                        .put("duration", d.durationYears)
                        .put("is_current", d.isCurrent)
                )
            }
            root.put("dashas", dashasArr)
            root.toString()
        }.getOrElse {
            "{\"ascendant\":\"${parsed.lagnaRasi.englishName}\"}"
        }
    }
}
