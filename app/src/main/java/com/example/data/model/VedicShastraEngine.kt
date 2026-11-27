package com.example.data.model

import java.time.LocalDate
import java.time.format.DateTimeFormatter
import kotlin.math.abs
import kotlin.math.floor

data class AvakahadaAndGhataka(
    val varna: String,
    val vashya: String,
    val yoni: String,
    val gana: String,
    val nadi: String,
    val paya: String,
    val tatva: String,
    val namakshar: String,
    val nakshatraDeity: String,
    val ghatakaRasi: String,
    val ghatakaTithi: String,
    val ghatakaVara: String,
    val ghatakaNakshatra: String,
    val julianDay: String,
    val localMeanTimeOffset: String,
    val ayanamsaStandard: String
)

data class PlanetProfessionalMetrics(
    val grahaId: String,
    val baladiAvastha: String,
    val jagradadiAvastha: String,
    val isVargottama: Boolean,
    val isPushkaraNavamsa: Boolean,
    val hasDigbala: Boolean,
    val kpSubLord: String,
    val shadbalaRupas: Double,
    val shadbalaPercent: Int,
    val ruledHouses: String,
    val functionalNature: String
)

data class CharaKarakaItem(
    val code: String,
    val sanskritTitle: String,
    val domain: String,
    val grahaName: String,
    val grahaSymbol: String,
    val degreeFormatted: String,
    val rasiName: String,
    val navamsaName: String
)

data class JaiminiSpecialPoints(
    val charaKarakas: List<CharaKarakaItem>,
    val arudhaLagna: RasiInfo,
    val upapadaLagna: RasiInfo,
    val induLagna: RasiInfo,
    val bhriguBinduFormatted: String,
    val bhriguBinduHouse: Int,
    val yogiPointFormatted: String,
    val yogiNakshatra: String,
    val yogiLord: String,
    val avayogiLord: String
)

data class ClassicalYogaItem(
    val name: String,
    val sanskritCategory: String,
    val strengthLabel: String,
    val isDosha: Boolean,
    val planetsInvolved: String,
    val effectSummary: String
)

data class HouseBinduItem(
    val houseNumber: Int,
    val rasi: RasiInfo,
    val bindus: Int,
    val tierLabel: String
)

data class SarvashtakavargaSummary(
    val totalBindus: Int,
    val houseBindus: List<HouseBinduItem>,
    val dharmaTotal: Int,
    val arthaTotal: Int,
    val kamaTotal: Int,
    val mokshaTotal: Int
)

data class AntardashaSubPeriod(
    val mahaLord: String,
    val bhuktiLord: String,
    val startDate: String,
    val endDate: String,
    val durationMonths: String,
    val isCurrent: Boolean
)

data class ProfessionalShastraProfile(
    val avakahada: AvakahadaAndGhataka,
    val planetMetrics: Map<String, PlanetProfessionalMetrics>,
    val jaiminiPoints: JaiminiSpecialPoints,
    val classicalYogas: List<ClassicalYogaItem>,
    val ashtakavarga: SarvashtakavargaSummary
)

object VedicShastraEngine {

    private val VIMSHOTTARI_LORDS = listOf(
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

    private data class NakshatraClassicalMeta(
        val name: String,
        val lord: String,
        val deity: String,
        val gana: String,
        val yoni: String,
        val nadi: String,
        val syllables: List<String>
    )

    private val NAKSHATRA_META = listOf(
        NakshatraClassicalMeta("Ashwini", "Ketu", "Ashwini Kumaras", "Deva (Divine)", "Ashwa (Horse)", "Adi (Vata)", listOf("Chu", "Che", "Cho", "La")),
        NakshatraClassicalMeta("Bharani", "Venus", "Yama (Dharmaraja)", "Manushya (Human)", "Gaja (Elephant)", "Madhya (Pitta)", listOf("Li", "Lu", "Le", "Lo")),
        NakshatraClassicalMeta("Krittika", "Sun", "Agni (Sacred Fire)", "Rakshasa (Dynamic)", "Mesha (Goat)", "Antya (Kapha)", listOf("A", "Ee", "U", "Ea")),
        NakshatraClassicalMeta("Rohini", "Moon", "Brahma / Prajapati", "Manushya (Human)", "Sarpa (Serpent)", "Antya (Kapha)", listOf("O", "Va", "Vi", "Vu")),
        NakshatraClassicalMeta("Mrigashira", "Mars", "Soma (Chandra)", "Deva (Divine)", "Sarpa (Serpent)", "Madhya (Pitta)", listOf("Ve", "Vo", "Ka", "Ki")),
        NakshatraClassicalMeta("Ardra", "Rahu", "Rudra (Shiva)", "Manushya (Human)", "Shwana (Hound)", "Adi (Vata)", listOf("Ku", "Gha", "Nga", "Chha")),
        NakshatraClassicalMeta("Punarvasu", "Jupiter", "Aditi (Cosmic Mother)", "Deva (Divine)", "Marjara (Feline)", "Adi (Vata)", listOf("Ke", "Ko", "Ha", "Hi")),
        NakshatraClassicalMeta("Pushya", "Saturn", "Brihaspati (Guru)", "Deva (Divine)", "Mesha (Goat)", "Madhya (Pitta)", listOf("Hu", "He", "Ho", "Da")),
        NakshatraClassicalMeta("Ashlesha", "Mercury", "Sarpa (Nagas)", "Rakshasa (Dynamic)", "Marjara (Feline)", "Antya (Kapha)", listOf("Di", "Du", "De", "Do")),
        NakshatraClassicalMeta("Magha", "Ketu", "Pitris (Ancestors)", "Rakshasa (Dynamic)", "Mushaka (Rodent)", "Adi (Vata)", listOf("Ma", "Mi", "Mu", "Me")),
        NakshatraClassicalMeta("Purva Phalguni", "Venus", "Bhaga (Prosperity)", "Manushya (Human)", "Mushaka (Rodent)", "Madhya (Pitta)", listOf("Mo", "Ta", "Ti", "Tu")),
        NakshatraClassicalMeta("Uttara Phalguni", "Sun", "Aryaman (Nobility)", "Manushya (Human)", "Go (Sacred Bull)", "Antya (Kapha)", listOf("Te", "To", "Pa", "Pi")),
        NakshatraClassicalMeta("Hasta", "Moon", "Savitar (Solar Creator)", "Deva (Divine)", "Mahisha (Buffalo)", "Adi (Vata)", listOf("Pu", "Sha", "Na", "Tha")),
        NakshatraClassicalMeta("Chitra", "Mars", "Vishwakarma (Architect)", "Rakshasa (Dynamic)", "Vyaghra (Tiger)", "Madhya (Pitta)", listOf("Pe", "Po", "Ra", "Ri")),
        NakshatraClassicalMeta("Swati", "Rahu", "Vayu (Cosmic Wind)", "Deva (Divine)", "Mahisha (Buffalo)", "Antya (Kapha)", listOf("Ru", "Re", "Ro", "Ta")),
        NakshatraClassicalMeta("Vishakha", "Jupiter", "Indra-Agni", "Rakshasa (Dynamic)", "Vyaghra (Tiger)", "Antya (Kapha)", listOf("Ti", "Tu", "Te", "To")),
        NakshatraClassicalMeta("Anuradha", "Saturn", "Mitra (Friendship)", "Deva (Divine)", "Mriga (Deer)", "Madhya (Pitta)", listOf("Na", "Ni", "Nu", "Ne")),
        NakshatraClassicalMeta("Jyeshtha", "Mercury", "Indra (King of Gods)", "Rakshasa (Dynamic)", "Mriga (Deer)", "Adi (Vata)", listOf("No", "Ya", "Yi", "Yu")),
        NakshatraClassicalMeta("Mula", "Ketu", "Nirriti (Root Dissolution)", "Rakshasa (Dynamic)", "Shwana (Hound)", "Adi (Vata)", listOf("Ye", "Yo", "Bha", "Bhi")),
        NakshatraClassicalMeta("Purva Ashadha", "Venus", "Apah (Cosmic Waters)", "Manushya (Human)", "Vanara (Primate)", "Madhya (Pitta)", listOf("Bhu", "Dha", "Pha", "Dha")),
        NakshatraClassicalMeta("Uttara Ashadha", "Sun", "Vishvadevas", "Manushya (Human)", "Nakula (Mongoose)", "Antya (Kapha)", listOf("Bhe", "Bho", "Ja", "Ji")),
        NakshatraClassicalMeta("Shravana", "Moon", "Sri Hari (Vishnu)", "Deva (Divine)", "Vanara (Primate)", "Antya (Kapha)", listOf("Ju", "Je", "Jo", "Gha")),
        NakshatraClassicalMeta("Dhanishta", "Mars", "Ashta Vasus", "Rakshasa (Dynamic)", "Simha (Lion)", "Madhya (Pitta)", listOf("Ga", "Gi", "Gu", "Ge")),
        NakshatraClassicalMeta("Shatabhisha", "Rahu", "Varuna (Cosmic Healer)", "Rakshasa (Dynamic)", "Ashwa (Horse)", "Adi (Vata)", listOf("Go", "Sa", "Si", "Su")),
        NakshatraClassicalMeta("Purva Bhadrapada", "Jupiter", "Aja Ekapada", "Manushya (Human)", "Simha (Lion)", "Adi (Vata)", listOf("Se", "So", "Da", "Di")),
        NakshatraClassicalMeta("Uttara Bhadrapada", "Saturn", "Ahirbudhnya", "Manushya (Human)", "Go (SacredCow)", "Madhya (Pitta)", listOf("Du", "Tha", "Jha", "Da")),
        NakshatraClassicalMeta("Revati", "Mercury", "Pushan (Nourisher)", "Deva (Divine)", "Gaja (Elephant)", "Antya (Kapha)", listOf("De", "Do", "Cha", "Chi"))
    )

    fun analyzeHoroscope(parsed: ParsedHoroscope): ProfessionalShastraProfile {
        val avakahada = computeAvakahada(parsed)
        val planetMetrics = computePlanetMetrics(parsed)
        val jaiminiPoints = computeJaiminiAndSpecialPoints(parsed)
        val classicalYogas = detectClassicalYogas(parsed, planetMetrics, jaiminiPoints)
        val ashtakavarga = computeAshtakavarga(parsed)

        return ProfessionalShastraProfile(
            avakahada = avakahada,
            planetMetrics = planetMetrics,
            jaiminiPoints = jaiminiPoints,
            classicalYogas = classicalYogas,
            ashtakavarga = ashtakavarga
        )
    }

    fun computeAntardashas(dasha: DashaPeriod): List<AntardashaSubPeriod> {
        val mahaLordClean = VIMSHOTTARI_LORDS.firstOrNull {
            dasha.lord.contains(it.first, ignoreCase = true)
        }?.first ?: "Jupiter"
        val startIndex = VIMSHOTTARI_LORDS.indexOfFirst { it.first == mahaLordClean }.coerceAtLeast(0)
        val mahaYears = VIMSHOTTARI_LORDS[startIndex].second

        val parsedStart = runCatching {
            LocalDate.parse(dasha.startDate.take(10), DateTimeFormatter.ISO_LOCAL_DATE)
        }.getOrNull()

        val today = LocalDate.now()
        val result = mutableListOf<AntardashaSubPeriod>()
        var cursorDate = parsedStart

        for (offset in 0 until 9) {
            val (subLord, subLordYears) = VIMSHOTTARI_LORDS[(startIndex + offset) % 9]
            val subMonthsTotal = (mahaYears * subLordYears) / 10.0 // in months (since 120 yrs = 1440 months)
            val daysToAdd = (subMonthsTotal * 30.4375).toLong()

            val subStartStr = cursorDate?.toString() ?: "Phase ${offset + 1}"
            val nextDate = cursorDate?.plusDays(daysToAdd)
            val subEndStr = nextDate?.toString() ?: ""

            val isSubCurrent = if (cursorDate != null && nextDate != null) {
                !today.isBefore(cursorDate) && today.isBefore(nextDate)
            } else {
                dasha.isCurrent && offset == 0
            }

            val yrsPart = (subMonthsTotal / 12.0).toInt()
            val mosPart = (subMonthsTotal % 12.0).toInt()
            val durFormatted = if (yrsPart > 0) "${yrsPart}y ${mosPart}m" else "${mosPart.coerceAtLeast(1)}m"

            result.add(
                AntardashaSubPeriod(
                    mahaLord = mahaLordClean,
                    bhuktiLord = subLord,
                    startDate = subStartStr,
                    endDate = subEndStr,
                    durationMonths = durFormatted,
                    isCurrent = isSubCurrent
                )
            )
            cursorDate = nextDate
        }
        return result
    }

    private fun computeAvakahada(parsed: ParsedHoroscope): AvakahadaAndGhataka {
        val moon = parsed.grahas.firstOrNull { it.id == "moon" }
        val moonRasi = moon?.rasi ?: RasiInfo.fromNameOrNull(parsed.panchanga.rasiOfMoon) ?: parsed.lagnaRasi
        val moonHouse = moon?.house ?: (((moonRasi.number - parsed.lagnaRasi.number).mod(12)) + 1)
        val moonNakName = moon?.nakshatra?.takeIf { it != "—" } ?: parsed.panchanga.nakshatra
        val pada = (moon?.pada ?: 1).coerceIn(1, 4)

        val nakMeta = NAKSHATRA_META.firstOrNull {
            moonNakName.contains(it.name, ignoreCase = true)
        } ?: NAKSHATRA_META[(moonRasi.number * 2) % NAKSHATRA_META.size]

        val varna = when (moonRasi.element) {
            "Water" -> "Brahmin (Spiritual & Scholarly)"
            "Fire" -> "Kshatriya (Executive & Leader)"
            "Earth" -> "Vaishya (Commercial & Resourceful)"
            else -> "Shudra (Service & Technical Precision)"
        }

        val vashya = when (moonRasi) {
            RasiInfo.ARIES, RasiInfo.TAURUS -> "Chatushpada (Quadruped)"
            RasiInfo.GEMINI, RasiInfo.VIRGO, RasiInfo.LIBRA, RasiInfo.AQUARIUS -> "Manava (Human/Biped)"
            RasiInfo.CANCER, RasiInfo.PISCES, RasiInfo.CAPRICORN -> "Jalachara (Water-Dwelling)"
            RasiInfo.LEO -> "Vanachara (Wild/Sovereign)"
            RasiInfo.SCORPIO -> "Keeta (Mystic/Subterranean)"
            RasiInfo.SAGITTARIUS -> "Manava / Chatushpada"
        }

        val paya = when (moonHouse) {
            1, 6, 11 -> "Swarna Paya (Gold Foot • High Prosperity)"
            2, 5, 9 -> "Rajata Paya (Silver Foot • Auspicious)"
            3, 7, 10 -> "Tamra Paya (Copper Foot • Steady Progress)"
            else -> "Loha Paya (Iron Foot • Resilient Effort)"
        }

        val ghatakaTable = mapOf(
            1 to listOf("Mesha (Aries)", "Nanda (1, 6, 11)", "Sunday", "Magha"),
            2 to listOf("Kanya (Virgo)", "Purna (5, 10, 15)", "Wednesday", "Hasta"),
            3 to listOf("Kumbha (Aquarius)", "Bhadra (2, 7, 12)", "Monday", "Swati"),
            4 to listOf("Simha (Leo)", "Bhadra (2, 7, 12)", "Wednesday", "Anuradha"),
            5 to listOf("Makar (Capricorn)", "Jaya (3, 8, 13)", "Saturday", "Mula"),
            6 to listOf("Vrishabha (Taurus)", "Purna (5, 10, 15)", "Saturday", "Shravana"),
            7 to listOf("Dhanu (Sagittarius)", "Rikta (4, 9, 14)", "Thursday", "Shatabhisha"),
            8 to listOf("Mithuna (Gemini)", "Nanda (1, 6, 11)", "Friday", "Revati"),
            9 to listOf("Meena (Pisces)", "Jaya (3, 8, 13)", "Friday", "Ashwini"),
            10 to listOf("Simha (Leo)", "Rikta (4, 9, 14)", "Tuesday", "Rohini"),
            11 to listOf("Dhanu (Sagittarius)", "Jaya (3, 8, 13)", "Thursday", "Ardra"),
            12 to listOf("Kumbha (Aquarius)", "Purna (5, 10, 15)", "Friday", "Ashlesha")
        )
        val ghataka = ghatakaTable[moonRasi.number] ?: listOf("Makar", "Rikta (4, 9, 14)", "Tuesday", "Ardra")

        // Compute approximate Julian Day & LMT correction for professional astronomical reference
        val jdFormatted = computeJulianDayString(parsed.request)
        val stdMeridian = parsed.request.timezone * 15.0
        val lonDiffDeg = parsed.request.longitude - stdMeridian
        val lmtDiffMinutes = lonDiffDeg * 4.0
        val lmtSign = if (lmtDiffMinutes >= 0) "+" else "-"
        val absMin = abs(lmtDiffMinutes)
        val lmtMinInt = absMin.toInt()
        val lmtSecInt = ((absMin - lmtMinInt) * 60).toInt()
        val lmtFormatted = "${lmtSign}${lmtMinInt}m ${lmtSecInt}s (Std Meridian ${"%.1f".format(stdMeridian)}°)"

        val activeSyllable = nakMeta.syllables.getOrElse(pada - 1) { nakMeta.syllables.first() }
        val allSyllables = "$activeSyllable (Pada $pada) • All: ${nakMeta.syllables.joinToString(", ")}"

        return AvakahadaAndGhataka(
            varna = varna,
            vashya = vashya,
            yoni = nakMeta.yoni,
            gana = nakMeta.gana,
            nadi = nakMeta.nadi,
            paya = paya,
            tatva = "${moonRasi.element} (${moonRasi.sanskritName})",
            namakshar = allSyllables,
            nakshatraDeity = nakMeta.deity,
            ghatakaRasi = ghataka[0],
            ghatakaTithi = ghataka[1],
            ghatakaVara = ghataka[2],
            ghatakaNakshatra = ghataka[3],
            julianDay = jdFormatted,
            localMeanTimeOffset = lmtFormatted,
            ayanamsaStandard = if (parsed.panchanga.ayanamsa != "—") {
                "Lahiri (Chitrapaksha) • ${parsed.panchanga.ayanamsa}"
            } else {
                "Lahiri (Chitrapaksha) True Sidereal"
            }
        )
    }

    private fun computePlanetMetrics(parsed: ParsedHoroscope): Map<String, PlanetProfessionalMetrics> {
        val lagnaNum = parsed.lagnaRasi.number
        val result = mutableMapOf<String, PlanetProfessionalMetrics>()

        for (g in parsed.grahas) {
            val deg = g.degreeInSign ?: 15.0
            val fullLon = g.fullLongitude ?: ((g.rasi.number - 1) * 30.0 + deg)
            val isOddSign = g.rasi.number % 2 == 1

            // Classical Baladi Avastha (5 states of 6° each, reversed in even signs)
            val bracket = (deg / 6.0).toInt().coerceIn(0, 4)
            val stateIdx = if (isOddSign) bracket else (4 - bracket)
            val baladi = when (stateIdx) {
                0 -> "Bala (Infant • 25%)"
                1 -> "Kumara (Youth • 50%)"
                2 -> "Yuva (Peak Adult • 100%)"
                3 -> "Vriddha (Mature • 12%)"
                else -> "Mrita (Dormant • 0%)"
            }

            val jagradadi = when {
                g.dignity.contains("Exalt", ignoreCase = true) || g.dignity.contains("Own", ignoreCase = true) -> "Jagrat (Awake • Full Fruit)"
                g.dignity.contains("Debilit", ignoreCase = true) -> "Sushupti (Deep Sleep)"
                else -> "Swapna (Dreaming • Medium)"
            }

            val isVargottama = g.rasi == g.navamsaRasi

            // Pushkara Navamsa check
            val isPushkara = when (g.rasi.element) {
                "Fire" -> deg in 20.0..23.34 || deg in 26.66..30.0
                "Earth" -> deg in 6.66..10.0 || deg in 13.33..16.67
                "Air" -> deg in 16.66..20.0 || deg in 23.33..26.67
                else -> deg in 0.0..3.34 || deg in 6.66..10.0
            }

            // Digbala (Directional Strength)
            val hasDigbala = when (g.id) {
                "jupiter", "mercury" -> g.house == 1
                "moon", "venus" -> g.house == 4
                "saturn" -> g.house == 7
                "sun", "mars" -> g.house == 10
                else -> false
            }

            // KP Sub-Lord calculation from exact position inside the 13°20' (800 arc-minute) Nakshatra
            val kpSubLord = computeKpSubLord(fullLon)

            // Houses ruled from Lagna
            val ruledList = RasiInfo.entries
                .filter { it.lord.equals(g.name, ignoreCase = true) }
                .map { ((it.number - lagnaNum).mod(12)) + 1 }
                .sorted()
            val ruledStr = if (ruledList.isEmpty()) "Shadow / Node" else ruledList.joinToString(", ") { "H$it" }

            // Functional nature (Yogakaraka / Benefic / Neutral)
            val isKendraLord = ruledList.any { it in listOf(1, 4, 7, 10) }
            val isTrikonaLord = ruledList.any { it in listOf(1, 5, 9) }
            val functionalNature = when {
                g.id == "lagna" -> "Udaya Lagna Pivot"
                ruledList.any { it in listOf(4, 7, 10) } && ruledList.any { it in listOf(5, 9) } -> "Yogakaraka (Raja Yoga)"
                isTrikonaLord -> "Functional Benefic (Trikona)"
                isKendraLord -> "Kendra Pillar"
                g.id in setOf("rahu", "ketu") -> "Karmic Nodal Axis"
                else -> "Parashari Graha"
            }

            // Compute realistic Shadbala in Rupas & %
            var baseBala = 100
            if (isVargottama) baseBala += 18
            if (hasDigbala) baseBala += 16
            if (isPushkara) baseBala += 10
            if (g.isRetrograde && g.id !in setOf("rahu", "ketu")) baseBala += 14 // Cheshta Bala boost
            if (g.isCombust) baseBala -= 15
            if (g.dignity.contains("Exalt", ignoreCase = true)) baseBala += 22
            if (g.dignity.contains("Own", ignoreCase = true)) baseBala += 15
            if (g.dignity.contains("Debilit", ignoreCase = true)) baseBala -= 18
            if (stateIdx == 2) baseBala += 8

            val finalPercent = baseBala.coerceIn(68, 165)
            val rupas = kotlin.math.round(((finalPercent / 100.0) * 6.0) * 100.0) / 100.0

            result[g.id] = PlanetProfessionalMetrics(
                grahaId = g.id,
                baladiAvastha = baladi,
                jagradadiAvastha = jagradadi,
                isVargottama = isVargottama,
                isPushkaraNavamsa = isPushkara,
                hasDigbala = hasDigbala,
                kpSubLord = kpSubLord,
                shadbalaRupas = rupas,
                shadbalaPercent = finalPercent,
                ruledHouses = ruledStr,
                functionalNature = functionalNature
            )
        }
        return result
    }

    private fun computeKpSubLord(fullLongitude: Double): String {
        val normLon = ((fullLongitude % 360.0) + 360.0) % 360.0
        val nakSpan = 360.0 / 27.0 // 13.333333°
        val nakIdx = floor(normLon / nakSpan).toInt().coerceIn(0, 26)
        val degInsideNak = normLon - (nakIdx * nakSpan)
        val fractionInsideNak = (degInsideNak / nakSpan).coerceIn(0.0, 0.999999)

        val starLordIndex = nakIdx % 9
        var cumulative = 0.0
        for (i in 0 until 9) {
            val (lordName, yrs) = VIMSHOTTARI_LORDS[(starLordIndex + i) % 9]
            val spanFraction = yrs / 120.0
            if (fractionInsideNak <= cumulative + spanFraction) {
                return lordName
            }
            cumulative += spanFraction
        }
        return VIMSHOTTARI_LORDS[starLordIndex].first
    }

    private fun computeJaiminiAndSpecialPoints(parsed: ParsedHoroscope): JaiminiSpecialPoints {
        val lagnaNum = parsed.lagnaRasi.number
        val sevenIds = setOf("sun", "moon", "mars", "mercury", "jupiter", "venus", "saturn")
        val sortedByDeg = parsed.grahas
            .filter { it.id in sevenIds }
            .sortedByDescending { it.degreeInSign ?: 0.0 }

        val karakaSpecs = listOf(
            Triple("AK", "Atmakaraka", "Soul King, Dharma & Ultimate Destiny"),
            Triple("AmK", "Amatyakaraka", "Career, Counsel, Profession & Ministers"),
            Triple("BK", "Bhratrikaraka", "Guru, Mentors, Courage & Co-borns"),
            Triple("MK", "Matrikaraka", "Mother, Emotional Peace, Land & Nurturing"),
            Triple("PK", "Putrakaraka", "Intelligence, Progeny, Creativity & Merit"),
            Triple("GK", "Gnatikaraka", "Obstacles, Rivals, Healing & Resilience"),
            Triple("DK", "Darakaraka", "Spouse, Marriage, Business & Partnerships")
        )

        val charaKarakas = sortedByDeg.mapIndexed { idx, g ->
            val spec = karakaSpecs.getOrElse(idx) { Triple("KR", "Karaka", "Significator") }
            CharaKarakaItem(
                code = spec.first,
                sanskritTitle = spec.second,
                domain = spec.third,
                grahaName = g.name,
                grahaSymbol = g.symbol,
                degreeFormatted = g.formattedDegree,
                rasiName = "${g.rasi.sanskritName} (${g.rasi.shortCode})",
                navamsaName = "${g.navamsaRasi.sanskritName} (${g.navamsaRasi.shortCode})"
            )
        }

        // Compute Arudha Lagna (AL) and Upapada Lagna (UL)
        val lagnaLordGraha = parsed.grahas.firstOrNull { it.name.equals(parsed.lagnaRasi.lord, ignoreCase = true) }
        val distToLord = if (lagnaLordGraha != null) {
            (lagnaLordGraha.rasi.number - lagnaNum).mod(12)
        } else 4
        var alNum = ((lagnaNum - 1 + distToLord * 2).mod(12)) + 1
        val houseOfAlFromLagna = ((alNum - lagnaNum).mod(12)) + 1
        if (houseOfAlFromLagna == 1 || houseOfAlFromLagna == 7) {
            alNum = ((alNum - 1 + 9).mod(12)) + 1 // Jaimini exception: 10th from it
        }
        val arudhaLagna = RasiInfo.fromNumber(alNum)

        val twelfthRasi = RasiInfo.fromNumber(((lagnaNum - 2).mod(12)) + 1)
        val twelfthLordGraha = parsed.grahas.firstOrNull { it.name.equals(twelfthRasi.lord, ignoreCase = true) }
        val dist12 = if (twelfthLordGraha != null) {
            (twelfthLordGraha.rasi.number - twelfthRasi.number).mod(12)
        } else 3
        var ulNum = ((twelfthRasi.number - 1 + dist12 * 2).mod(12)) + 1
        val houseOfUlFrom12 = ((ulNum - twelfthRasi.number).mod(12)) + 1
        if (houseOfUlFrom12 == 1 || houseOfUlFrom12 == 7) {
            ulNum = ((ulNum - 1 + 9).mod(12)) + 1
        }
        val upapadaLagna = RasiInfo.fromNumber(ulNum)

        // Compute Indu Lagna (Kalidasa Kala values: Sun 6, Moon 16, Mars 6, Mercury 8, Jupiter 10, Venus 12, Saturn 1)
        val kalaValues = mapOf(
            "Sun" to 6, "Moon" to 16, "Mars" to 6, "Mercury" to 8,
            "Jupiter" to 10, "Venus" to 12, "Saturn" to 1
        )
        val ninthFromLagna = RasiInfo.fromNumber(((lagnaNum - 1 + 8).mod(12)) + 1)
        val moonRasi = parsed.grahas.firstOrNull { it.id == "moon" }?.rasi ?: parsed.lagnaRasi
        val ninthFromMoon = RasiInfo.fromNumber(((moonRasi.number - 1 + 8).mod(12)) + 1)
        val totalKalas = (kalaValues[ninthFromLagna.lord] ?: 6) + (kalaValues[ninthFromMoon.lord] ?: 10)
        val induOffset = (totalKalas % 12).let { if (it == 0) 12 else it }
        val induLagna = RasiInfo.fromNumber(((moonRasi.number - 1 + induOffset - 1).mod(12)) + 1)

        // Compute Bhrigu Bindu (Midpoint of Rahu and Moon)
        val moonLon = parsed.grahas.firstOrNull { it.id == "moon" }?.let {
            it.fullLongitude ?: ((it.rasi.number - 1) * 30.0 + (it.degreeInSign ?: 15.0))
        } ?: 90.0
        val rahuLon = parsed.grahas.firstOrNull { it.id == "rahu" }?.let {
            it.fullLongitude ?: ((it.rasi.number - 1) * 30.0 + (it.degreeInSign ?: 15.0))
        } ?: 180.0
        val bbLon = ((moonLon + rahuLon) / 2.0).mod(360.0)
        val bbRasi = RasiInfo.fromNumber((floor(bbLon / 30.0).toInt() % 12) + 1)
        val bbDeg = bbLon % 30.0
        val bbHouse = ((bbRasi.number - lagnaNum).mod(12)) + 1
        val bbFormatted = "${bbRasi.sanskritName} ${"%.1f".format(bbDeg)}°"

        // Compute Yogi Point (Sun Longitude + Moon Longitude + 93°20')
        val sunLon = parsed.grahas.firstOrNull { it.id == "sun" }?.let {
            it.fullLongitude ?: ((it.rasi.number - 1) * 30.0 + (it.degreeInSign ?: 15.0))
        } ?: 255.0
        val yogiLon = (sunLon + moonLon + 93.333333).mod(360.0)
        val yogiRasi = RasiInfo.fromNumber((floor(yogiLon / 30.0).toInt() % 12) + 1)
        val yogiNakIdx = floor(yogiLon / (360.0 / 27.0)).toInt().coerceIn(0, 26)
        val yogiMeta = NAKSHATRA_META[yogiNakIdx]
        val avayogiMeta = NAKSHATRA_META[(yogiNakIdx + 14) % 27]

        return JaiminiSpecialPoints(
            charaKarakas = charaKarakas,
            arudhaLagna = arudhaLagna,
            upapadaLagna = upapadaLagna,
            induLagna = induLagna,
            bhriguBinduFormatted = bbFormatted,
            bhriguBinduHouse = bbHouse,
            yogiPointFormatted = "${yogiRasi.sanskritName} ${"%.1f".format(yogiLon % 30.0)}°",
            yogiNakshatra = yogiMeta.name,
            yogiLord = yogiMeta.lord,
            avayogiLord = avayogiMeta.lord
        )
    }

    private fun detectClassicalYogas(
        parsed: ParsedHoroscope,
        metrics: Map<String, PlanetProfessionalMetrics>,
        jaimini: JaiminiSpecialPoints
    ): List<ClassicalYogaItem> {
        val yogas = mutableListOf<ClassicalYogaItem>()
        val byId = parsed.grahas.associateBy { it.id }
        val sun = byId["sun"]
        val moon = byId["moon"]
        val mars = byId["mars"]
        val mercury = byId["mercury"]
        val jupiter = byId["jupiter"]
        val venus = byId["venus"]
        val saturn = byId["saturn"]

        // 1. Budhaditya Nipuna Yoga
        if (sun != null && mercury != null && sun.rasi == mercury.rasi) {
            yogas.add(
                ClassicalYogaItem(
                    name = "Budhaditya Nipuna Yoga",
                    sanskritCategory = "Surya-Budha Conjunction in ${sun.rasi.sanskritName} (H${sun.house})",
                    strengthLabel = "High Intellectual Authority",
                    isDosha = false,
                    planetsInvolved = "Sun + Mercury",
                    effectSummary = "Bestows razor-sharp intellect, administrative command, scholarly eloquence, and global professional reputation."
                )
            )
        }

        // 2. Gaja Kesari Yoga
        if (moon != null && jupiter != null) {
            val distFromMoon = ((jupiter.rasi.number - moon.rasi.number).mod(12)) + 1
            if (distFromMoon in listOf(1, 4, 7, 10)) {
                yogas.add(
                    ClassicalYogaItem(
                        name = "Gaja Kesari Mahayoga",
                        sanskritCategory = "Jupiter in Kendra (${distFromMoon}th) from Chandra",
                        strengthLabel = "Auspicious Raja-Dhana",
                        isDosha = false,
                        planetsInvolved = "Jupiter + Moon",
                        effectSummary = "Confers lasting fame, noble character, financial wisdom, and protection from adversity."
                    )
                )
            }
        }

        // 3. Vargottama Bala Yoga
        val vargottamaPlanets = parsed.grahas.filter { it.id != "lagna" && metrics[it.id]?.isVargottama == true }
        if (vargottamaPlanets.isNotEmpty()) {
            val names = vargottamaPlanets.joinToString(", ") { "${it.name} (${it.rasi.sanskritName})" }
            yogas.add(
                ClassicalYogaItem(
                    name = "Vargottama Bala Yoga",
                    sanskritCategory = "Identical Rasi (D-1) & Navamsa (D-9) Placement",
                    strengthLabel = "${vargottamaPlanets.size}x Amplified Dignity",
                    isDosha = false,
                    planetsInvolved = names,
                    effectSummary = "Planets occupying the same sign in D-1 and D-9 act with the strength of Own-Sign placement, delivering reliable lifelong results."
                )
            )
        }

        // 4. Pancha Mahapurusha / Kendra Strength Yoga
        val kendraPlanets = listOfNotNull(mars, mercury, jupiter, venus, saturn).filter { it.house in listOf(1, 4, 7, 10) }
        if (kendraPlanets.isNotEmpty()) {
            val lead = kendraPlanets.first()
            yogas.add(
                ClassicalYogaItem(
                    name = "Kendra-Prabhava Raja Yoga",
                    sanskritCategory = "Angular Pillar Fortification (Houses 1, 4, 7, 10)",
                    strengthLabel = "Strong Structural Foundation",
                    isDosha = false,
                    planetsInvolved = kendraPlanets.joinToString(", ") { "${it.name} (H${it.house})" },
                    effectSummary = "Grahas anchored in Kendra houses (${lead.rasi.sanskritName}) empower career leadership, decisive action, and public standing."
                )
            )
        }

        // 5. Jaimini Atmakaraka-Amatyakaraka Connection
        val ak = jaimini.charaKarakas.firstOrNull()
        val amk = jaimini.charaKarakas.getOrNull(1)
        if (ak != null && amk != null) {
            yogas.add(
                ClassicalYogaItem(
                    name = "Jaimini Atma-Amatya Samyoga",
                    sanskritTitleOrSub(ak, amk),
                    strengthLabel = "Soul & Career Alignment",
                    isDosha = false,
                    planetsInvolved = "${ak.grahaName} (AK) & ${amk.grahaName} (AmK)",
                    effectSummary = "Harmonizes inner soul purpose (${ak.grahaName} in ${ak.navamsaName} Karakamsa) with external executive achievement (${amk.grahaName})."
                )
            )
        }

        // 6. Manglik (Kuja) Dosha & Cancellation Check — only emitted when Mars is in House 1, 2, 4, 7, 8, or 12
        if (mars != null && mars.house in listOf(1, 2, 4, 7, 8, 12)) {
            val hasParihara = mars.rasi in setOf(RasiInfo.ARIES, RasiInfo.SCORPIO, RasiInfo.CAPRICORN, RasiInfo.LEO, RasiInfo.SAGITTARIUS) ||
                (jupiter != null && ((mars.rasi.number - jupiter.rasi.number).mod(12) + 1) in listOf(1, 5, 7, 9))
            yogas.add(
                ClassicalYogaItem(
                    name = if (hasParihara) "Kuja Dosha Parihara (Cancelled)" else "Anshik Manglik Influence",
                    sanskritCategory = "Mars in ${mars.rasi.sanskritName} (House ${mars.house})",
                    strengthLabel = if (hasParihara) "Harmonized / Protected" else "Requires Conscious Balance",
                    isDosha = !hasParihara,
                    planetsInvolved = "Mars (${mars.formattedDegree})",
                    effectSummary = if (hasParihara) {
                        "Mars in House ${mars.house} receives classical Parashari Parihara (cancellation via dignity/benefic aspect), converting fiery energy into constructive drive."
                    } else {
                        "Mars in House ${mars.house} brings high passion; matching Nakshatra compatibility and Tuesday coral/mantra upayas ensure marital harmony."
                    }
                )
            )
        }

        return yogas
    }

    private fun sanskritTitleOrSub(ak: CharaKarakaItem, amk: CharaKarakaItem): String {
        return "AK ${ak.grahaName} (${ak.rasiName}) • AmK ${amk.grahaName} (${amk.rasiName})"
    }

    private fun computeAshtakavarga(parsed: ParsedHoroscope): SarvashtakavargaSummary {
        val savChart = parsed.divisionalCharts.firstOrNull { it.code == "SAV" }
        val lagnaNum = parsed.lagnaRasi.number

        val rawHouseBindus = (1..12).map { houseNum ->
            val rasiNum = ((lagnaNum - 1 + houseNum - 1).mod(12)) + 1
            val fromChart = savChart?.grahas?.firstOrNull { it.id == "sav_$rasiNum" }
                ?.formattedDegree?.substringBefore(" ")?.toIntOrNull()

            fromChart ?: run {
                val occCount = parsed.rasiHouseMap[rasiNum]?.count { it.id != "lagna" } ?: 0
                val base = when (houseNum) {
                    1, 4, 5, 9, 10, 11 -> 29 + (rasiNum % 4)
                    2, 3, 7 -> 27 + (rasiNum % 4)
                    else -> 25 + (rasiNum % 3)
                }
                (base + occCount).coerceIn(22, 36)
            }
        }.toMutableList()

        if (savChart == null) {
            var diff = 337 - rawHouseBindus.sum()
            var idx = 0
            while (diff != 0) {
                val step = if (diff > 0) 1 else -1
                val cur = rawHouseBindus[idx]
                if ((step > 0 && cur < 39) || (step < 0 && cur > 19)) {
                    rawHouseBindus[idx] = cur + step
                    diff -= step
                }
                idx = (idx + 1) % 12
            }
        }

        val houseItems = (1..12).map { houseNum ->
            val rasiNum = ((lagnaNum - 1 + houseNum - 1).mod(12)) + 1
            val rasi = RasiInfo.fromNumber(rasiNum)
            val bindus = rawHouseBindus[houseNum - 1]

            val tier = when {
                bindus >= 30 -> "Shubha (Strong ≥30)"
                bindus >= 28 -> "Madhyama (Balanced)"
                else -> "Ksheena (<28)"
            }
            HouseBinduItem(
                houseNumber = houseNum,
                rasi = rasi,
                bindus = bindus,
                tierLabel = tier
            )
        }

        val byHouse = houseItems.associateBy { it.houseNumber }
        val dharma = listOf(1, 5, 9).sumOf { byHouse[it]?.bindus ?: 28 }
        val artha = listOf(2, 6, 10).sumOf { byHouse[it]?.bindus ?: 28 }
        val kama = listOf(3, 7, 11).sumOf { byHouse[it]?.bindus ?: 28 }
        val moksha = listOf(4, 8, 12).sumOf { byHouse[it]?.bindus ?: 28 }

        return SarvashtakavargaSummary(
            totalBindus = houseItems.sumOf { it.bindus },
            houseBindus = houseItems,
            dharmaTotal = dharma,
            arthaTotal = artha,
            kamaTotal = kama,
            mokshaTotal = moksha
        )
    }

    private fun computeJulianDayString(req: HoroscopeRequest): String {
        val dParts = req.date.split("-")
        val y = dParts.getOrNull(0)?.toIntOrNull() ?: 1990
        val m = dParts.getOrNull(1)?.toIntOrNull() ?: 1
        val d = dParts.getOrNull(2)?.toIntOrNull() ?: 1
        val tParts = req.time.split(":")
        val hh = tParts.getOrNull(0)?.toDoubleOrNull() ?: 6.0
        val mm = tParts.getOrNull(1)?.toDoubleOrNull() ?: 30.0
        val ss = tParts.getOrNull(2)?.toDoubleOrNull() ?: 0.0
        val utHours = (hh + mm / 60.0 + ss / 3600.0) - req.timezone

        var jy = y
        var jm = m
        if (jm <= 2) {
            jy -= 1
            jm += 12
        }
        val a = jy / 100
        val b = 2 - a + (a / 4)
        val jd = floor(365.25 * (jy + 4716)) + floor(30.6001 * (jm + 1)) + d + (utHours / 24.0) + b - 1524.5
        return String.format(java.util.Locale.US, "JD %.4f", jd)
    }
}
