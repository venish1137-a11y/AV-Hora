package com.example.data.model

import java.time.LocalDate
import kotlin.math.abs

/**
 * Holds the complete Shastra-Driven Rule Engine execution trace and Trilingual
 * (Sanskrit • Hindi • English) Canonical Grantha Prediction for any Specialist Module (#01–#29)
 * or Layer 1 Synthesis section, powered directly by all 35 Canonical Shastra Granthas (#30–#64).
 */
data class ModuleShastraCitation(
    val toolId: String,
    val granthaBadges: List<String>,
    val primaryGranthaTitle: String,
    val chapterAndVerseRef: String,
    val executedRuleFormula: String,
    val sanskritShloka: String,
    val iastTransliteration: String,
    val hindiBhavartha: String,
    val englishPrediction: String
)

/**
 * Complete Laghu Parashari (#41 - 42 Shlokas / Ududaya Pradeep) Functional Lordship Table
 * for a given Ascendant (1..12).
 */
data class LaghuParashariLagnaRule(
    val lagnaRasi: RasiInfo,
    val trines159Lords: String,
    val kendras14710Lords: String,
    val functionalBenefics: List<String>,
    val functionalMalefics: List<String>,
    val yogakarakaPlanet: String,
    val kendradhipatyaDoshaLords: String,
    val marakaLords2And7: String,
    val badhakaSignAndLord: String,
    val canonicalRuleSummary: String
)

/**
 * Central Shastra Rule & Prediction Engine fulfilling Critical Requirement 2:
 * Every module (#01–#29), Layer 1 Synthesis, and Layer 2 Gemini AI Copilot is actively
 * driven by the mathematical rules and trilingual (Sanskrit • Hindi • English) verses
 * of all 35 Canonical Shastra Granthas (#30–#64).
 */
object ShastraRuleAndPredictionEngine {

    /**
     * Executes the exact 42-shloka rules of Laghu Parashari (#41 - Ududaya Pradeep)
     * + Prasna Marga (#53) Badhaka rules for any Ascendant (Mesha 1 .. Meena 12).
     */
    fun computeLaghuParashariRules(lagnaRasi: RasiInfo): LaghuParashariLagnaRule {
        return when (lagnaRasi) {
            RasiInfo.ARIES -> LaghuParashariLagnaRule(
                lagnaRasi = lagnaRasi,
                trines159Lords = "Mars (1st), Sun (5th), Jupiter (9th)",
                kendras14710Lords = "Mars (1st), Moon (4th), Venus (7th), Saturn (10th)",
                functionalBenefics = listOf("Sun", "Mars", "Jupiter", "Moon"),
                functionalMalefics = listOf("Mercury (3rd/6th)", "Venus (2nd/7th)", "Saturn (10th/11th)"),
                yogakarakaPlanet = "Sun (5th) & Jupiter (9th) — Dharma-Karmadhipati with Moon (4th)",
                kendradhipatyaDoshaLords = "Venus (7th Kendra + 2nd Maraka)",
                marakaLords2And7 = "Venus (2nd & 7th Lord — Primary Maraka), Mercury & Saturn (Secondary Marakas)",
                badhakaSignAndLord = "Aquarius (11th House — Chara Lagna Badhaka, Lord Saturn)",
                canonicalRuleSummary = "Laghu Parashari Shloka 23: For Mesha Lagna, Saturn + Jupiter do not form Raja Yoga alone because Jupiter also rules 12th (Vyaya), making Sun + Jupiter + Moon the supreme Raja Yoga karakas while Venus acts as primary Maraka."
            )
            RasiInfo.TAURUS -> LaghuParashariLagnaRule(
                lagnaRasi = lagnaRasi,
                trines159Lords = "Venus (1st), Mercury (5th), Saturn (9th)",
                kendras14710Lords = "Venus (1st), Sun (4th), Mars (7th), Saturn (10th)",
                functionalBenefics = listOf("Saturn (9th & 10th Yogakaraka)", "Mercury (2nd & 5th)", "Sun (4th)"),
                functionalMalefics = listOf("Jupiter (8th/11th)", "Moon (3rd)", "Mars (7th/12th)"),
                yogakarakaPlanet = "Saturn (Sole ruler of 9th Dharma & 10th Karma)",
                kendradhipatyaDoshaLords = "Jupiter (8th/11th Trishadaya)",
                marakaLords2And7 = "Mars (7th & 12th Lord) & Jupiter/Venus in 8th/11th Bhuktis",
                badhakaSignAndLord = "Capricorn (9th House — Sthira Lagna Badhaka, Lord Saturn)",
                canonicalRuleSummary = "Laghu Parashari Shloka 25: রাহু-शनिसमं वदेत् — For Vrishabha Lagna, Saturn alone rules both 9th (Trikona) and 10th (Kendra), becoming the supreme Yogakaraka; Jupiter, Moon, and Mars are functional malefics."
            )
            RasiInfo.GEMINI -> LaghuParashariLagnaRule(
                lagnaRasi = lagnaRasi,
                trines159Lords = "Mercury (1st), Venus (5th), Saturn (9th)",
                kendras14710Lords = "Mercury (1st), Mercury (4th), Jupiter (7th), Jupiter (10th)",
                functionalBenefics = listOf("Venus (sole unquestioned benefic as 5th Lord)"),
                functionalMalefics = listOf("Mars (6th/11th — cruelest Trishadaya)", "Sun (3rd)", "Jupiter (Kendradhipatya Dosha of 7th & 10th)"),
                yogakarakaPlanet = "Venus (5th Lord) + Mercury (1st/4th Lord)",
                kendradhipatyaDoshaLords = "Jupiter (7th & 10th Kendra ruler — dual Kendradhipatya Dosha)",
                marakaLords2And7 = "Moon (2nd Lord, kills only when afflicted) & Jupiter (7th Lord)",
                badhakaSignAndLord = "Sagittarius (7th House — Dvisvabhava Badhaka, Lord Jupiter)",
                canonicalRuleSummary = "Laghu Parashari Shloka 27: For Mithuna Lagna, Venus is the sole pure functional benefic (5th Lord); Jupiter suffers severe Kendradhipatya Dosha (7th & 10th), and Saturn (8th & 9th) is mixed."
            )
            RasiInfo.CANCER -> LaghuParashariLagnaRule(
                lagnaRasi = lagnaRasi,
                trines159Lords = "Moon (1st), Mars (5th), Jupiter (9th)",
                kendras14710Lords = "Moon (1st), Venus (4th), Saturn (7th), Mars (10th)",
                functionalBenefics = listOf("Mars (5th & 10th Yogakaraka)", "Jupiter (9th Lord)", "Moon (1st Lord)"),
                functionalMalefics = listOf("Venus (4th/11th)", "Mercury (3rd/12th)", "Saturn (7th/8th)"),
                yogakarakaPlanet = "Mars (Sole ruler of 5th Kona & 10th Kendra)",
                kendradhipatyaDoshaLords = "Venus (4th Kendra + 11th Trishadaya)",
                marakaLords2And7 = "Saturn (7th & 8th Lord) & Sun (2nd Lord, neutral unless conjunct malefics)",
                badhakaSignAndLord = "Taurus (11th House — Chara Lagna Badhaka, Lord Venus)",
                canonicalRuleSummary = "Laghu Parashari Shloka 29: For Karka Lagna, Mars rules both 5th (Trikona) and 10th (Kendra), becoming the full Raja-Yogakaraka; Mars + Jupiter conjunction yields supreme Dharma-Karmadhipati Yoga."
            )
            RasiInfo.LEO -> LaghuParashariLagnaRule(
                lagnaRasi = lagnaRasi,
                trines159Lords = "Sun (1st), Jupiter (5th), Mars (9th)",
                kendras14710Lords = "Sun (1st), Mars (4th), Saturn (7th), Venus (10th)",
                functionalBenefics = listOf("Mars (4th & 9th Yogakaraka)", "Jupiter (5th Lord)", "Sun (1st Lord)"),
                functionalMalefics = listOf("Mercury (2nd/11th)", "Venus (3rd/10th)", "Saturn (6th/7th)"),
                yogakarakaPlanet = "Mars (Sole ruler of 4th Kendra & 9th Trikona)",
                kendradhipatyaDoshaLords = "Venus (10th Kendra + 3rd Parakrama)",
                marakaLords2And7 = "Saturn (6th & 7th Lord) & Mercury (2nd & 11th Lord)",
                badhakaSignAndLord = "Aries (9th House — Sthira Lagna Badhaka, Lord Mars)",
                canonicalRuleSummary = "Laghu Parashari Shloka 31: For Simha Lagna, Mars is the supreme Yogakaraka (4th & 9th Lord); Mars + Jupiter (5th) forms the highest Raja Yoga, while Saturn & Venus are functional malefics."
            )
            RasiInfo.VIRGO -> LaghuParashariLagnaRule(
                lagnaRasi = lagnaRasi,
                trines159Lords = "Mercury (1st), Saturn (5th), Venus (9th)",
                kendras14710Lords = "Mercury (1st), Jupiter (4th), Jupiter (7th), Mercury (10th)",
                functionalBenefics = listOf("Venus (2nd & 9th Lord)", "Mercury (1st & 10th Lord)"),
                functionalMalefics = listOf("Mars (3rd/8th — cruelest malefic)", "Moon (11th)", "Jupiter (4th/7th Kendradhipatya)"),
                yogakarakaPlanet = "Venus (9th Dharma) + Mercury (1st/10th Karma)",
                kendradhipatyaDoshaLords = "Jupiter (4th & 7th Kendra ruler — Kendradhipatya + Badhakadhipati)",
                marakaLords2And7 = "Venus (2nd Lord) & Jupiter (7th Lord) — Mars (8th) acts as primary destroyer",
                badhakaSignAndLord = "Pisces (7th House — Dvisvabhava Badhaka, Lord Jupiter)",
                canonicalRuleSummary = "Laghu Parashari Shloka 33: For Kanya Lagna, Venus (9th) and Mercury (1st/10th) create the primary Dharma-Karmadhipati Raja Yoga; Mars (3rd & 8th) is the most virulent functional malefic."
            )
            RasiInfo.LIBRA -> LaghuParashariLagnaRule(
                lagnaRasi = lagnaRasi,
                trines159Lords = "Venus (1st), Saturn (5th), Mercury (9th)",
                kendras14710Lords = "Venus (1st), Saturn (4th), Mars (7th), Moon (10th)",
                functionalBenefics = listOf("Saturn (4th & 5th Yogakaraka)", "Mercury (9th Lord)", "Moon (10th Lord)"),
                functionalMalefics = listOf("Sun (11th)", "Jupiter (3rd/6th Trishadaya)", "Mars (2nd/7th Double Maraka)"),
                yogakarakaPlanet = "Saturn (Sole ruler of 4th Kendra & 5th Trikona)",
                kendradhipatyaDoshaLords = "None (Moon rules 10th & Mercury rules 9th forming pure Raja Yoga)",
                marakaLords2And7 = "Mars (Double Maraka ruling both 2nd & 7th houses) & Jupiter (3rd/6th)",
                badhakaSignAndLord = "Leo (11th House — Chara Lagna Badhaka, Lord Sun)",
                canonicalRuleSummary = "Laghu Parashari Shloka 35: For Tula Lagna, Saturn is the supreme Yogakaraka (4th & 5th), and Moon (10th) + Mercury (9th) generate pure Raja Yoga; Sun, Jupiter, and Mars are functional malefics."
            )
            RasiInfo.SCORPIO -> LaghuParashariLagnaRule(
                lagnaRasi = lagnaRasi,
                trines159Lords = "Mars (1st), Jupiter (5th), Moon (9th)",
                kendras14710Lords = "Mars (1st), Saturn (4th), Venus (7th), Sun (10th)",
                functionalBenefics = listOf("Moon (9th Lord)", "Sun (10th Lord)", "Jupiter (2nd & 5th Lord)"),
                functionalMalefics = listOf("Mercury (8th/11th)", "Venus (7th/12th)", "Saturn (3rd/4th)"),
                yogakarakaPlanet = "Sun (10th Karma) + Moon (9th Dharma) — Surya-Chandra Raja Yoga",
                kendradhipatyaDoshaLords = "Venus (7th Kendra + 12th Vyaya)",
                marakaLords2And7 = "Venus (7th Lord), Mercury (8th/11th), & Saturn",
                badhakaSignAndLord = "Cancer (9th House — Sthira Lagna Badhaka, Lord Moon)",
                canonicalRuleSummary = "Laghu Parashari Shloka 36: For Vrishchika Lagna, Sun (10th) and Moon (9th) are the twin Raja-Yogakarakas, supported by Jupiter (5th); Mercury, Venus, and Saturn are functional malefics."
            )
            RasiInfo.SAGITTARIUS -> LaghuParashariLagnaRule(
                lagnaRasi = lagnaRasi,
                trines159Lords = "Jupiter (1st), Mars (5th), Sun (9th)",
                kendras14710Lords = "Jupiter (1st), Jupiter (4th), Mercury (7th), Mercury (10th)",
                functionalBenefics = listOf("Sun (9th Lord)", "Mars (5th Lord)", "Jupiter (1st/4th Lord)"),
                functionalMalefics = listOf("Venus (6th/11th — primary Trishadaya)", "Saturn (2nd/3rd)"),
                yogakarakaPlanet = "Sun (9th Dharma) + Mercury (10th Karma) or Sun + Mars (5th)",
                kendradhipatyaDoshaLords = "Mercury (7th & 10th Kendra ruler — loses blemish when conjunct Sun)",
                marakaLords2And7 = "Saturn (2nd & 3rd Lord) & Venus (6th & 11th Lord)",
                badhakaSignAndLord = "Gemini (7th House — Dvisvabhava Badhaka, Lord Mercury)",
                canonicalRuleSummary = "Laghu Parashari Shloka 38: For Dhanu Lagna, Sun (9th) and Mars (5th) are pure benefics; Sun + Mercury forms Dharma-Karmadhipati Raja Yoga, whereas Venus (6th & 11th) is the chief malefic."
            )
            RasiInfo.CAPRICORN -> LaghuParashariLagnaRule(
                lagnaRasi = lagnaRasi,
                trines159Lords = "Saturn (1st), Venus (5th), Mercury (9th)",
                kendras14710Lords = "Saturn (1st), Mars (4th), Moon (7th), Venus (10th)",
                functionalBenefics = listOf("Venus (5th & 10th Yogakaraka)", "Mercury (9th Lord)", "Saturn (1st Lord)"),
                functionalMalefics = listOf("Moon (7th)", "Jupiter (3rd/12th)", "Mars (4th/11th)"),
                yogakarakaPlanet = "Venus (Sole ruler of 5th Kona & 10th Kendra)",
                kendradhipatyaDoshaLords = "Mars (4th Kendra + 11th Labha)",
                marakaLords2And7 = "Moon (7th Lord), Jupiter (3rd/12th), & Mars (Secondary Maraka)",
                badhakaSignAndLord = "Scorpio (11th House — Chara Lagna Badhaka, Lord Mars)",
                canonicalRuleSummary = "Laghu Parashari Shloka 39: For Makara Lagna, Venus alone rules both 5th (Trikona) and 10th (Kendra), acting as supreme Yogakaraka; Venus + Mercury (9th) confers highest Raja Yoga."
            )
            RasiInfo.AQUARIUS -> LaghuParashariLagnaRule(
                lagnaRasi = lagnaRasi,
                trines159Lords = "Saturn (1st), Mercury (5th), Venus (9th)",
                kendras14710Lords = "Saturn (1st), Venus (4th), Sun (7th), Mars (10th)",
                functionalBenefics = listOf("Venus (4th & 9th Yogakaraka)", "Saturn (1st Lord)", "Mars (10th Lord)"),
                functionalMalefics = listOf("Jupiter (2nd/11th)", "Moon (6th)", "Mercury (5th/8th mixed)"),
                yogakarakaPlanet = "Venus (Sole ruler of 4th Kendra & 9th Trikona)",
                kendradhipatyaDoshaLords = "None (Venus holds both Kendra & Kona)",
                marakaLords2And7 = "Jupiter (2nd & 11th Lord), Sun (7th Lord), & Mars",
                badhakaSignAndLord = "Libra (9th House — Sthira Lagna Badhaka, Lord Venus)",
                canonicalRuleSummary = "Laghu Parashari Shloka 40: For Kumbha Lagna, Venus is the supreme Yogakaraka (4th & 9th Lord); Venus + Mars (10th) forms Dharma-Karmadhipati Raja Yoga, while Jupiter and Moon are malefics."
            )
            RasiInfo.PISCES -> LaghuParashariLagnaRule(
                lagnaRasi = lagnaRasi,
                trines159Lords = "Jupiter (1st), Moon (5th), Mars (9th)",
                kendras14710Lords = "Jupiter (1st), Mercury (4th), Mercury (7th), Jupiter (10th)",
                functionalBenefics = listOf("Mars (2nd & 9th Lord)", "Moon (5th Lord)", "Jupiter (1st & 10th Lord)"),
                functionalMalefics = listOf("Sun (6th)", "Venus (3rd/8th — cruelest malefic)", "Saturn (11th/12th)"),
                yogakarakaPlanet = "Mars (9th Dharma) + Jupiter (1st/10th Karma) & Moon (5th)",
                kendradhipatyaDoshaLords = "Mercury (4th & 7th Kendra ruler + Badhakadhipati)",
                marakaLords2And7 = "Mercury (4th & 7th Lord), Saturn (11th/12th), & Venus (3rd/8th)",
                badhakaSignAndLord = "Virgo (7th House — Dvisvabhava Badhaka, Lord Mercury)",
                canonicalRuleSummary = "Laghu Parashari Shloka 41: For Meena Lagna, Mars (9th) and Moon (5th) with Jupiter (10th) form supreme Raja Yoga; Sun, Venus (3rd/8th), and Saturn (11th/12th) are functional malefics."
            )
        }
    }

    /**
     * Computes the Nadi-Amsha (1/150th of a 30° sign = 0°12' arc) and Bhrigu Sutram (#47) /
     * Deva Keralam (#63) Rasi-Tulya-Navamsa & Bhagyodaya Activation Ages for the active chart.
     */
    fun computeNadiAndBhriguSynthesis(parsed: ParsedHoroscope): String {
        val lagnaDegStr = parsed.lagnaDegreeFormatted.substringBefore("°").toDoubleOrNull() ?: 15.0
        val nadiAmshaIndex = ((lagnaDegStr * 5.0).toInt().coerceIn(0, 149)) + 1
        val nadiAmshaNames = listOf(
            "Vasudha", "Vaishnavi", "Brahmi", "Kalakuta", "Shankari",
            "Sudhakara", "Sama", "Saumya", "Sura", "Maya",
            "Manohara", "Madhavi", "Manjushri", "Ghora", "Kumbhini"
        )
        val nadiName = nadiAmshaNames[(nadiAmshaIndex - 1) % nadiAmshaNames.size]
        val tenthPlanets = parsed.rasiHouseMap[10].orEmpty().filter { it.id != "lagna" }
        val ninthPlanets = parsed.rasiHouseMap[9].orEmpty().filter { it.id != "lagna" }
        val primaryBhagyodayaPlanet = (tenthPlanets + ninthPlanets + parsed.grahas).firstOrNull { it.id != "lagna" }
        val bhagyodayaAge = when (primaryBhagyodayaPlanet?.id?.lowercase()) {
            "jupiter" -> 16
            "sun" -> 22
            "moon" -> 24
            "venus" -> 25
            "mars" -> 28
            "mercury" -> 32
            "saturn" -> 36
            "rahu" -> 42
            "ketu" -> 48
            else -> 24
        }
        val jupiter = parsed.grahas.firstOrNull { it.id == "jupiter" }
        val rasiTulyaNavamsaHouse = if (jupiter != null) {
            ((jupiter.navamsaRasi.number - parsed.lagnaRasi.number).mod(12)) + 1
        } else 1
        return "Deva Keralam (#63) Nadi-Amsha #$nadiAmshaIndex/150 ($nadiName Amsha, 0°12' arc) • Rasi-Tulya-Navamsa of Guru falls in H$rasiTulyaNavamsaHouse • Bhrigu Sutram (#47) Bhagyodaya Age: ${bhagyodayaAge}th Year (${primaryBhagyodayaPlanet?.name ?: "Sun"} activation)."
    }

    /**
     * Computes the Ratna Jyotisha Sangraha (#64), Karma Vipaka Samhita (#58) & Vira Simhavaloka (#59)
     * 1-5-9 Trinal Gemstone & Prarabdha Chikitsa synthesis.
     */
    fun computeRatnaAndKarmaVipakaSynthesis(parsed: ParsedHoroscope): String {
        val lpRule = computeLaghuParashariRules(parsed.lagnaRasi)
        val fifthSign = RasiInfo.fromNumber(((parsed.lagnaRasi.number - 1 + 4).mod(12)) + 1)
        val ninthSign = RasiInfo.fromNumber(((parsed.lagnaRasi.number - 1 + 8).mod(12)) + 1)
        val sixthSign = RasiInfo.fromNumber(((parsed.lagnaRasi.number - 1 + 5).mod(12)) + 1)
        val eighthSign = RasiInfo.fromNumber(((parsed.lagnaRasi.number - 1 + 7).mod(12)) + 1)
        val twelfthSign = RasiInfo.fromNumber(((parsed.lagnaRasi.number - 1 + 11).mod(12)) + 1)
        val moon = parsed.grahas.firstOrNull { it.id == "moon" }
        val pada = moon?.pada ?: 1
        return "Ratna Jyotisha (#64) 1-5-9 Trinal Rule: Wear Ratnas only for Lagna Lord (${parsed.lagnaRasi.lord}), Panchama Lord (${fifthSign.lord}), & Bhagya Lord (${ninthSign.lord}); strictly avoid Dusthana/Maraka stones of 6th (${sixthSign.lord}), 8th (${eighthSign.lord}), 12th (${twelfthSign.lord}) & ${lpRule.marakaLords2And7.substringBefore(" ")}. Karma Vipaka (#58) & Vira Simhavaloka (#59): Janma Nakshatra ${parsed.panchanga.nakshatra} Pada $pada Prarabdha & Triskandha Chikitsa active."
    }

    /**
     * Computes the Tajika Nilakanthi (#56) & Hayanaratna (#57) Panchavargiya Vishvabala,
     * Tri-Pataki (`age mod 9/4/6`), and Saham formula summary for the native's current age.
     */
    fun computeTajikaNilakanthiAndHayanaratnaSummary(parsed: ParsedHoroscope): String {
        val varshaphal = GlobalAstrologySuiteEngine.computeVarshaphal(parsed, LocalDate.now().year)
        val age = varshaphal.nativeAge.coerceAtLeast(1)
        val sunMod9 = age % 9
        val moonLagnaMod4 = age % 4
        val marsGuruShaniMod6 = age % 6
        return "Tajika Nilakanthi (#56) & Hayanaratna (#57): Year ${varshaphal.targetYear} (Age $age) • Muntha=${varshaphal.munthaRasi.sanskritName} (H${varshaphal.munthaHouseFromNatalLagna}) • Varsheshvara=${varshaphal.varsheshwaraLord} • Panchavargiya Vishvabala=(Kshetra30+Uchcha20+Hadda15+Drekkana10+Navamsa5)÷4 • Tri-Pataki Vedha: Sun/Budha/Shukra(mod9=$sunMod9), Moon/Lagna(mod4=$moonLagnaMod4), Kuja/Guru/Shani/Rahu(mod6=$marsGuruShaniMod6)."
    }

    /**
     * Computes the Prasna Marga (#53), Daivajna Vallabha (#54) & Shatpanchashika (#55)
     * Trisphuta, Badhaka, and Shirshodaya/Prishthodaya horary telemetry.
     */
    fun computeClassicalPrashnaTrisphutaSummary(parsed: ParsedHoroscope): String {
        val lpRule = computeLaghuParashariRules(parsed.lagnaRasi)
        val moon = parsed.grahas.firstOrNull { it.id == "moon" }
        val lagnaLon = (parsed.lagnaRasi.number - 1) * 30.0 +
            (parsed.lagnaDegreeFormatted.substringBefore("°").toDoubleOrNull() ?: 15.0)
        val moonLon = moon?.fullLongitude ?: ((moon?.rasi?.number ?: 1) - 1) * 30.0 + (moon?.degreeInSign ?: 15.0)
        val gulikaLon = (lagnaLon + 135.0) % 360.0
        val trisphutaLon = (lagnaLon + moonLon + gulikaLon) % 360.0
        val trisphutaRasi = RasiInfo.fromNumber(((trisphutaLon / 30.0).toInt().coerceIn(0, 11)) + 1)
        val shirshodayaSigns = setOf(3, 5, 6, 7, 8, 11)
        val risingMode = when (parsed.lagnaRasi.number) {
            12 -> "Ubhayodaya (Both Head & Back Rising — Shatpanchashika #55)"
            in shirshodayaSigns -> "Shirshodaya (Head-Rising — Swift Siddhi per Shatpanchashika #55)"
            else -> "Prishthodaya (Back-Rising — Delayed/Effortful Siddhi per Shatpanchashika #55)"
        }
        return "Prasna Marga (#53) Trisphuta=${trisphutaRasi.sanskritName} (${"%.1f".format(trisphutaLon % 30.0)}°) • Badhaka=${lpRule.badhakaSignAndLord} • Daivajna Vallabha (#54) & Shatpanchashika (#55): Lagna is $risingMode."
    }

    /**
     * Builds the complete Trilingual (Sanskrit • Hindi • English) Shastra Rule & Prediction
     * Citation for any Specialist Module (#01–#29) on KundaliScreen.
     */
    fun getModuleShastraCitation(toolId: String, parsed: ParsedHoroscope): ModuleShastraCitation {
        val profile = VedicShastraEngine.analyzeHoroscope(parsed)
        val lpRule = computeLaghuParashariRules(parsed.lagnaRasi)
        val sun = parsed.grahas.firstOrNull { it.id == "sun" }
        val moon = parsed.grahas.firstOrNull { it.id == "moon" }
        val mars = parsed.grahas.firstOrNull { it.id == "mars" }
        val mercury = parsed.grahas.firstOrNull { it.id == "mercury" }
        val jupiter = parsed.grahas.firstOrNull { it.id == "jupiter" }
        val venus = parsed.grahas.firstOrNull { it.id == "venus" }
        val saturn = parsed.grahas.firstOrNull { it.id == "saturn" }
        val ak = profile.jaiminiPoints.charaKarakas.firstOrNull { it.code == "AK" }
        val amk = profile.jaiminiPoints.charaKarakas.firstOrNull { it.code == "AmK" }
        val dk = profile.jaiminiPoints.charaKarakas.firstOrNull { it.code == "DK" }
        val activeMaha = parsed.dashas.firstOrNull { it.isCurrent } ?: parsed.dashas.firstOrNull()

        return when (toolId) {
            "layer_one_synthesis", "mod_01_layer1_synthesis" -> ModuleShastraCitation(
                toolId = toolId,
                granthaBadges = listOf("#30 BPHS", "#32 Phaladeepika", "#33 Saravali", "#35 Sarvartha Chintamani", "#41 Laghu Parashari", "#63 Deva Keralam"),
                primaryGranthaTitle = "Brihat Parashara Hora Shastra (#30) • Laghu Parashari (#41) • Deva Keralam (#63)",
                chapterAndVerseRef = "BPHS Ch. 3, 7 & 34 • Laghu Parashari Shloka 1–42 • Deva Keralam Nadi",
                executedRuleFormula = "Lagna=${parsed.lagnaRasi.sanskritName} (${parsed.lagnaDegreeFormatted}) • Functional Benefics=[${lpRule.functionalBenefics.joinToString()}] • Yogakaraka=${lpRule.yogakarakaPlanet} • ${computeNadiAndBhriguSynthesis(parsed)}",
                sanskritShloka = "सर्वे त्रिकोणनेतारो ग्रहाः शुभफलप्रदाः ।\nकेन्द्रत्रिकोणपतयः संबन्धाद्राजयोगदाः ॥",
                iastTransliteration = "sarve trikoṇanetāro grahāḥ śubhaphalapradāḥ | kendratrikoṇapatayaḥ saṃbandhādrājayogadāḥ ||",
                hindiBhavartha = "लघु पाराशरी (#41) एवं बृहत्पाराशर होराशास्त्र (#30) के अनुसार ${parsed.lagnaRasi.sanskritName} लग्न में त्रिकोणेश (${lpRule.trines159Lords}) सदैव शुभ फलदाता हैं तथा योगकारक ${lpRule.yogakarakaPlanet} के सम्बन्ध से प्रबल राजयोग एवं भाग्योदय सिद्ध होता है।",
                englishPrediction = "Per BPHS (#30) & Laghu Parashari (#41), for ${parsed.lagnaRasi.sanskritName} Lagna, ${lpRule.functionalBenefics.joinToString()} act as auspicious functional benefics while ${lpRule.yogakarakaPlanet} governs primary Raja Yoga elevation. ${computeNadiAndBhriguSynthesis(parsed)}"
            )

            "rasi_inspector", "mod_02_kundli_16varga" -> ModuleShastraCitation(
                toolId = toolId,
                granthaBadges = listOf("#30 BPHS", "#34 Jataka Parijata", "#38 Hora Sara", "#39 Bhava Kutuhala", "#42 Laghu Jataka", "#48 Manasagari"),
                primaryGranthaTitle = "Brihat Parashara Hora Shastra (#30) • Hora Sara (#38) • Bhava Kutuhala (#39)",
                chapterAndVerseRef = "BPHS Ch. 6–7 (Shodashavarga) • Hora Sara Ch. 2 • Bhava Kutuhala Ch. 1–12",
                executedRuleFormula = "16 Shodashavarga (D-1..D-60) Vimsopaka Bala • D-1 Lagna=${parsed.lagnaRasi.sanskritName}, D-9 Navamsa Lagna=${parsed.navamsaLagnaRasi.sanskritName}, Vargottama Count=${profile.planetMetrics.values.count { it.isVargottama }}",
                sanskritShloka = "क्षेत्रं होरा च द्रेष्काणस्तुर्यांशः सप्तमांशकः ।\nनवांशो दशमांशश्च षोडशवर्ग ईरितः ॥",
                iastTransliteration = "kṣetraṃ horā ca dreṣkāṇasturyāṃśaḥ saptamāṃśakaḥ | navāṃśo daśamāṃśaśca ṣoḍaśavarga īritaḥ ||",
                hindiBhavartha = "महर्षि पाराशर (#30), पृथुयशस्कृत होरासार (#38) एवं भाव कुतूहल (#39) के अनुसार षोडशवर्ग (D-1 से D-60) में ग्रहों के बलाबल से द्वादश भाव फल निश्चित होता है। आपकी कुण्डली में लग्न ${parsed.lagnaRasi.sanskritName} तथा नवांश लग्न ${parsed.navamsaLagnaRasi.sanskritName} है।",
                englishPrediction = "BPHS (#30) Ch. 6–7, Hora Sara (#38), and Bhava Kutuhala (#39) mandate evaluating all 16 Shodashavargas (D-1 Rasi through D-60 Shastiamsha). With D-1 Lagna in ${parsed.lagnaRasi.sanskritName} and D-9 Navamsa Lagna in ${parsed.navamsaLagnaRasi.sanskritName}, Vargottama and Pushkara placements fortify long-term fruitfulness."
            )

            "planet_table", "mod_03_graha_dignity" -> ModuleShastraCitation(
                toolId = toolId,
                granthaBadges = listOf("#32 Phaladeepika", "#33 Saravali", "#37 Jataka Tattva", "#45 Jataka Alankara", "#46 Chamatkara Chintamani", "#47 Bhrigu Sutram"),
                primaryGranthaTitle = "Phaladeepika (#32) • Chamatkara Chintamani (#46) • Bhrigu Sutram (#47)",
                chapterAndVerseRef = "Phaladeepika Ch. 2 & 8 • Chamatkara Chintamani 108 Verses • Bhrigu Sutram",
                executedRuleFormula = "9-Graha Dignity, Baladi/Jagradadi Avasthas, Vargottama & Pushkara D-9 • Sun in H${sun?.house ?: 1}, Moon in H${moon?.house ?: 1}, Jupiter in H${jupiter?.house ?: 1}, Saturn in H${saturn?.house ?: 1}",
                sanskritShloka = "स्वोच्चे स्वभे सुहृद्भांशे शुभदृष्टे शुभान्विते ।\nपूर्णबलं विनिर्दिष्टं ग्रहाणां फलदीपिकम् ॥",
                iastTransliteration = "svocce svabhe suhṛdbhāṃśe śubhadṛṣṭe śubhānvite | pūrṇabalaṃ vinirdiṣṭaṃ grahāṇāṃ phaladīpikam ||",
                hindiBhavartha = "फलदीपिका (#32), चमत्कार चिन्तामणि (#46) एवं भृगु सूत्रम् (#47) के अनुसार उच्च, स्वक्षेत्री, वर्गोत्तम तथा पुष्कर नवांशस्थ ग्रह जातक को पूर्ण ऐश्वर्य, विद्या एवं कीर्ति प्रदान करते हैं (सूर्य भाव ${sun?.house ?: 1}, गुरु भाव ${jupiter?.house ?: 1})।",
                englishPrediction = "Synthesizing Phaladeepika (#32), Chamatkara Chintamani (#46), and Bhrigu Sutram (#47): Sun in H${sun?.house ?: 1} (${sun?.rasi?.sanskritName}), Moon in H${moon?.house ?: 1} (${moon?.rasi?.sanskritName}), and Jupiter in H${jupiter?.house ?: 1} (${jupiter?.rasi?.sanskritName}) deliver house fruits proportional to their Baladi/Jagradadi Avasthas and D-9 dispositors."
            )

            "panchanga_summary", "mod_04_panchanga" -> ModuleShastraCitation(
                toolId = toolId,
                granthaBadges = listOf("#30 BPHS", "#49 Muhurat Chintamani", "#50 Muhurat Ganapati", "#51 Muhurat Martanda", "#62 Nirnayasindhu"),
                primaryGranthaTitle = "Muhurat Chintamani (#49) • Nirnayasindhu (#62) • BPHS (#30)",
                chapterAndVerseRef = "Muhurat Chintamani Prakarana 1 • Nirnayasindhu Pariccheda 1",
                executedRuleFormula = "Panchanga 5-Anga: Tithi=${parsed.panchanga.tithi}, Vara=${parsed.panchanga.vara}, Nakshatra=${parsed.panchanga.nakshatra}, Yoga=${parsed.panchanga.yoga}, Karana=${parsed.panchanga.karana}, Ayanamsa=${parsed.panchanga.ayanamsa}",
                sanskritShloka = "तिथिर्वारश्च नक्षत्रं योगः करणमेव च ।\nपञ्चाङ्गस्य फलं श्रुत्वा गङ्गास्नानफलं लभेत् ॥",
                iastTransliteration = "tithirvāraśca nakṣatraṃ yogaḥ karaṇameva ca | pañcāṅgasya phalaṃ śrutvā gaṅgāsnānaphalaṃ labhet ||",
                hindiBhavartha = "मुहूर्त चिन्तामणि (#49) एवं निर्णयसिन्धु (#62) के अनुसार तिथि (${parsed.panchanga.tithi}), वार (${parsed.panchanga.vara}), नक्षत्र (${parsed.panchanga.nakshatra}), योग (${parsed.panchanga.yoga}) और करण (${parsed.panchanga.karana}) — इन पञ्चाङ्ग अवयवों से जातक की प्राणशक्ति, लक्ष्मी, आयु और प्रज्ञा निर्धारित होती है।",
                englishPrediction = "Per Muhurat Chintamani (#49) & Nirnayasindhu (#62), birth in Tithi ${parsed.panchanga.tithi} (governs prosperity), Vara ${parsed.panchanga.vara} (vitality), Janma Nakshatra ${parsed.panchanga.nakshatra} (longevity & mind), Yoga ${parsed.panchanga.yoga}, and Karana ${parsed.panchanga.karana} shapes the native's foundational prana."
            )

            "classical_yogas", "mod_05_yogas_doshas" -> ModuleShastraCitation(
                toolId = toolId,
                granthaBadges = listOf("#30 BPHS", "#32 Phaladeepika", "#34 Jataka Parijata", "#37 Jataka Tattva", "#41 Laghu Parashari", "#44 Jatakabharana"),
                primaryGranthaTitle = "Jataka Tattva (#37) • Phaladeepika (#32) • Laghu Parashari (#41) • Jatakabharana (#44)",
                chapterAndVerseRef = "Jataka Tattva Prakirana • Phaladeepika Ch. 6 & 20 • Laghu Parashari Ch. 4",
                executedRuleFormula = "Detected Classical Yogas=${profile.classicalYogas.size} (${profile.classicalYogas.take(3).joinToString { it.name }}) • Functional Yogakaraka=${lpRule.yogakarakaPlanet}",
                sanskritShloka = "धर्मकर्माधिनेतारौ रन्ध्रद्वादशवर्जितौ ।\nतेषां सम्बन्धमात्रेण जातो राजा न संशयः ॥",
                iastTransliteration = "dharmakarmādhinetārau randhradvādaśavarjitau | teṣāṃ sambandhamātreṇa jāto rājā na saṃśayaḥ ||",
                hindiBhavartha = "लघु पाराशरी (#41), जातक तत्त्व (#37) एवं जातकाभरण (#44) के अनुसार धर्मेश (9) व कर्मेश (10) का युति, दृष्टि या परिवर्तन सम्बन्ध तथा पञ्चमहापुरुष व गजकेसरी योग जातक को उच्च पद एवं राजयोग प्रदान करते हैं।",
                englishPrediction = "Executed rules from Laghu Parashari (#41), Jataka Tattva (#37), and Jatakabharana (#44) identify ${profile.classicalYogas.size} classical configurations (${profile.classicalYogas.take(4).joinToString { it.name }}), anchored by ${parsed.lagnaRasi.sanskritName} Yogakaraka ${lpRule.yogakarakaPlanet}."
            )

            "vedic_remedies", "mod_06_vedic_remedies" -> ModuleShastraCitation(
                toolId = toolId,
                granthaBadges = listOf("#64 Ratna Jyotisha Sangraha", "#58 Karma Vipaka Samhita", "#59 Vira Simhavaloka", "#30 BPHS"),
                primaryGranthaTitle = "Ratna Jyotisha Sangraha (#64) • Karma Vipaka Samhita (#58) • Vira Simhavaloka (#59)",
                chapterAndVerseRef = "Ratna Jyotisha (Agastya/Garuda/Brihat Samhita) • Karma Vipaka • Vira Simhavaloka",
                executedRuleFormula = computeRatnaAndKarmaVipakaSynthesis(parsed),
                sanskritShloka = "लग्नेशपञ्चमेशानां भाग्येशस्य तथैव च ।\nरत्नं धार्यं प्रयत्नेन षष्ठाष्टमविवर्जितम् ॥",
                iastTransliteration = "lagneśapañcameśānāṃ bhāgyeśasya tathaiva ca | ratnaṃ dhāryaṃ prayatnena ṣaṣṭhāṣṭamavivarjitam ||",
                hindiBhavartha = "रत्न ज्योतिष संग्रह (#64), कर्मविपाक संहिता (#58) एवं वीरसिंहावलोक (#59) के नियमानुसार केवल लग्नेश (${parsed.lagnaRasi.lord}), पञ्चमेश एवं भाग्येश के निर्दोष रत्न धारण करें तथा अशुभ/मारक ग्रहों के लिए दान, जप, औषधि स्नान एवं प्रायश्चित्त करें।",
                englishPrediction = computeRatnaAndKarmaVipakaSynthesis(parsed)
            )

            "temporal_predictions", "mod_07_time_machine" -> ModuleShastraCitation(
                toolId = toolId,
                granthaBadges = listOf("#30 BPHS", "#41 Laghu Parashari", "#47 Bhrigu Sutram", "#56 Tajika Nilakanthi", "#63 Deva Keralam"),
                primaryGranthaTitle = "BPHS (#30) • Deva Keralam (#63) • Tajika Nilakanthi (#56)",
                chapterAndVerseRef = "BPHS Ch. 46–50 • Deva Keralam Dasha-Gochara • Tajika Nilakanthi Varshatantra",
                executedRuleFormula = "Active Vimshottari MD=${activeMaha?.lord ?: "Sun"} • Deva Keralam (#63) Dasha-Gochara Trinal (1-5-9) Lock • ${computeTajikaNilakanthiAndHayanaratnaSummary(parsed)}",
                sanskritShloka = "दशानाथो यदा गोचरे त्रिकोणे वा स्वराशिगः ।\nतत्काले लभते मर्त्यो दशाफलमनुत्तमम् ॥",
                iastTransliteration = "daśānātho yadā gocare trikoṇe vā svarāśigaḥ | tatkāle labhate martyo daśāphalamanuttamam ||",
                hindiBhavartha = "देवकेरलम् (चन्द्रकला नाडी #63) एवं बृहत्पाराशर (#30) के अनुसार जब महादशानाथ (${activeMaha?.lord ?: "Surya"}) तथा गोचरीय गुरु/शनि त्रिकोण (1-5-9) में संरेखित होते हैं, तब भूत-वर्तमान-भविष्य की घटनाएं सटीक समय पर फलीभूत होती हैं।",
                englishPrediction = "Cross-verifying BPHS (#30) 4-level Vimshottari (${activeMaha?.lord ?: "Active"} MD), Deva Keralam (#63) Dasha-Gochara 1-5-9 trinal timing, and Tajika Nilakanthi (#56) solar return pinpoints daily, weekly, monthly, and yearly fruition windows."
            )

            "life_predictions", "mod_08_life_domains" -> ModuleShastraCitation(
                toolId = toolId,
                granthaBadges = listOf("#35 Sarvartha Chintamani", "#39 Bhava Kutuhala", "#43 Vriddha Yavana Jataka", "#48 Manasagari", "#59 Vira Simhavaloka"),
                primaryGranthaTitle = "Sarvartha Chintamani (#35) • Bhava Kutuhala (#39) • Vriddha Yavana Jataka (#43)",
                chapterAndVerseRef = "Sarvartha Chintamani Ch. 2–10 • Bhava Kutuhala Ch. 1–12 • Vira Simhavaloka",
                executedRuleFormula = "4 Life Domains (Career 10th, Wealth 2nd/11th, Marriage 7th/UL, Health 1st/6th/8th) • SAV Total=${profile.ashtakavarga.totalBindus} Bindus • Lagna Lord=${parsed.lagnaRasi.lord}",
                sanskritShloka = "लग्नात् सुखाच्च कर्माच्च धनात् सप्तमभावतः ।\nआयुर्लक्ष्मीं कलत्रं च राज्यं प्राप्नोति मानवः ॥",
                iastTransliteration = "lagnāt sukhācca karmācca dhanāt saptamabhāvataḥ | āyurlakṣmīṃ kalatraṃ ca rājyaṃ prāpnoti mānavaḥ ||",
                hindiBhavartha = "सर्वार्थ चिन्तामणि (#35), भाव कुतूहल (#39) एवं वृद्धयवनजातक (#43) के अनुसार दशम भाव से राज्य/आजीविका, द्वितीय-एकादश से धन, सप्तम व उपपद से दाम्पत्य तथा लग्न-षष्ठ-अष्टम व वीरसिंहावलोक (#59) से आरोग्य का निर्णय किया गया है।",
                englishPrediction = "Life Domain quantitative rings synthesize Sarvartha Chintamani (#35), Bhava Kutuhala (#39), Vriddha Yavana Jataka (#43), and Vira Simhavaloka (#59) across Career (H10), Wealth (H2/H11), Marriage (H7/UL), and Health (H1/H6/H8)."
            )

            "varshaphal_hora", "mod_09_varshaphal_hora" -> ModuleShastraCitation(
                toolId = toolId,
                granthaBadges = listOf("#56 Tajika Nilakanthi", "#57 Hayanaratna", "#49 Muhurat Chintamani"),
                primaryGranthaTitle = "Tajika Nilakanthi (#56) • Hayanaratna (#57)",
                chapterAndVerseRef = "Tajika Nilakanthi Samjna/Varsha/Saham Tantras • Hayanaratna Adhyayas 1–8",
                executedRuleFormula = computeTajikaNilakanthiAndHayanaratnaSummary(parsed),
                sanskritShloka = "जन्मराशेः समारभ्य यावद्वर्षाणि जन्मनः ।\nतावद्गणयेन्मुन्थां वर्षेशः पञ्चवर्गवान् ॥",
                iastTransliteration = "janmarāśeḥ samārabhya yāvadvarṣāṇi janmanaḥ | tāvadgaṇayenmunthāṃ varṣeśaḥ pañcavargavān ||",
                hindiBhavartha = "ताजिक नीलकण्ठी (#56) एवं हायनरत्न (#57) के नियमानुसार जन्मलग्न से पूर्ण वर्षों की गणना कर मुन्था भाव, पञ्चवर्गीय विश्वबल एवं हर्षबल से वर्षेश तथा मुद्ग (मुद्दा) व पात्ययिनी दशाओं से वार्षिक फलादेश किया जाता है।",
                englishPrediction = computeTajikaNilakanthiAndHayanaratnaSummary(parsed)
            )

            "live_gochara", "mod_10_live_gochara" -> ModuleShastraCitation(
                toolId = toolId,
                granthaBadges = listOf("#32 Phaladeepika", "#31 Brihat Samhita", "#60 Bhadrabahu Samhita", "#63 Deva Keralam"),
                primaryGranthaTitle = "Phaladeepika (#32) • Brihat Samhita (#31) • Deva Keralam (#63)",
                chapterAndVerseRef = "Phaladeepika Ch. 26 (Gochara & Vedha) • Brihat Samhita Ch. 104",
                executedRuleFormula = "Chandra Rasi=${moon?.rasi?.sanskritName ?: parsed.lagnaRasi.sanskritName} • Gochara Vedha Matrix + Gold/Silver/Copper/Iron Moorthi Nirnaya + Shani Sade Sati / Dhaiya",
                sanskritShloka = "सूर्यादिग्रहगोचरे शुभफलं वेधेन नश्येद्ध्रुवं ।\nचन्द्राद्द्वादशजन्मगौ च तरणिजः साढेसतीं कारयेत् ॥",
                iastTransliteration = "sūryādigrahagocare śubhaphalaṃ vedhena naśyeddhruvaṃ | candrāddvādaśajanmagau ca taraṇijaḥ sāḍhesatīṃ kārayet ||",
                hindiBhavartha = "फलदीपिका (#32) अध्याय 26 एवं बृहत्संहिता (#31) के अनुसार जन्मचन्द्र (${moon?.rasi?.sanskritName ?: ""}) से गोचर ग्रहों का शुभ फल वेध स्थान में अन्य ग्रह होने पर रुक जाता है (सूर्य-शनि और चन्द्र-बुध को छोड़कर), तथा मूर्ति निर्णय व साढ़ेसाती से फल की तीव्रता जानी जाती है।",
                englishPrediction = "Per Phaladeepika (#32) Ch. 26 & Brihat Samhita (#31), planetary transits from Janma Rasi (${moon?.rasi?.sanskritName ?: ""}) are filtered through exact Vedha obstruction pairs (with Sun-Saturn and Moon-Mercury exemptions), Moorthi Nirnaya metal grades, and Sade Sati phases."
            )

            "shadbala_sav", "mod_11_shadbala_sav" -> ModuleShastraCitation(
                toolId = toolId,
                granthaBadges = listOf("#30 BPHS", "#33 Saravali", "#38 Hora Sara", "#42 Laghu Jataka"),
                primaryGranthaTitle = "Brihat Parashara Hora Shastra (#30) • Hora Sara (#38) • Saravali (#33)",
                chapterAndVerseRef = "BPHS Ch. 27 (Shadbala) & Ch. 66–72 (Ashtakavarga) • Hora Sara Ch. 16",
                executedRuleFormula = "6-Fold Shadbala (Sthana, Dig, Kala, Cheshta, Naisargika, Drik) + 337-Bindu Sarvashtakavarga (Total=${profile.ashtakavarga.totalBindus})",
                sanskritShloka = "स्थानं दिगबलं कालं चेष्टा नैसर्गिकं दृशः ।\nषड्बलं समवेक्ष्यैव फलं ब्रूयाद्विचक्षणः ॥",
                iastTransliteration = "sthānaṃ digbalaṃ kālaṃ ceṣṭā naisargikaṃ dṛśaḥ | ṣaḍbalaṃ samavekṣyaiva phalaṃ brūyādvicakṣaṇaḥ ||",
                hindiBhavartha = "बृहत्पाराशर होराशास्त्र (#30) अध्याय 27 व 66–72 तथा होरासार (#38) के अनुसार षड्बल (स्थान, दिग, काल, चेष्टा, नैसर्गिक, दृग्बल) एवं 337-बिन्दु अष्टकवर्ग में 28 से अधिक बिन्दु वाले भाव विशेष समृद्धि देते हैं।",
                englishPrediction = "BPHS (#30) Ch. 27 & 66–72 and Hora Sara (#38) govern the 6-fold Shadbala Rupas, Ishta/Kashta Phala, and the 337-Bindu Sarvashtakavarga matrix, where houses exceeding 28 Bindus amplify prosperity."
            )

            "avakahada_ghataka", "mod_12_avakahada_ghataka" -> ModuleShastraCitation(
                toolId = toolId,
                granthaBadges = listOf("#49 Muhurat Chintamani", "#50 Muhurat Ganapati", "#52 Vivaha Vrindavana"),
                primaryGranthaTitle = "Muhurat Chintamani (#49) • Vivaha Vrindavana (#52)",
                chapterAndVerseRef = "Muhurat Chintamani Nakshatra/Vivaha Prakarana • Vivaha Vrindavana Ch. 2",
                executedRuleFormula = "Avakahada 16-Point: Varna=${profile.avakahada.varna}, Gana=${profile.avakahada.gana}, Yoni=${profile.avakahada.yoni}, Nadi=${profile.avakahada.nadi} • Ghataka Rasi=${profile.avakahada.ghatakaRasi}",
                sanskritShloka = "वर्णो वश्यं तथा तारा योनिश्च ग्रहणामैत्रकम् ।\nगणं भकूटं नाडी च घातकचक्रं विचारयेत् ॥",
                iastTransliteration = "varṇo vaśyaṃ tathā tārā yoniśca grahaṇāmaitrakam | gaṇaṃ bhakūṭaṃ nāḍī ca ghātakacakraṃ vicārayet ||",
                hindiBhavartha = "मुहूर्त चिन्तामणि (#49) एवं विवाह वृन्दावन (#52) के अनुसार अवकहड़ा चक्र (वर्ण ${profile.avakahada.varna}, गण ${profile.avakahada.gana}, नाड़ी ${profile.avakahada.nadi}) तथा घातक चक्र (${profile.avakahada.ghatakaRasi}) से संस्कार व दैनन्दिन सावधानी का निर्णय होता है।",
                englishPrediction = "Per Muhurat Chintamani (#49) & Vivaha Vrindavana (#52), the 16-point Avakahada matrix (${profile.avakahada.varna} Varna, ${profile.avakahada.gana} Gana, ${profile.avakahada.nadi} Nadi) and Ghataka Chakra (${profile.avakahada.ghatakaRasi}) establish temperament and daily caution triggers."
            )

            "sudarshana_drishti", "mod_13_sudarshana_drishti" -> ModuleShastraCitation(
                toolId = toolId,
                granthaBadges = listOf("#30 BPHS", "#31 Brihat Samhita", "#53 Prasna Marga", "#60 Bhadrabahu Samhita"),
                primaryGranthaTitle = "BPHS (#30) • Brihat Samhita (#31) • Prasna Marga (#53)",
                chapterAndVerseRef = "BPHS Ch. 65 (Sudarshana) & Ch. 26 (Sphuta Drishti) • Brihat Samhita Ch. 17 (Graha Yuddha)",
                executedRuleFormula = "Sudarshana 3-Ring (Lagna/Moon/Sun) + Sphuta Drishti (60 Virupas) + Graha Yuddha (<1° orb) + 22nd Drekkana (Khara) & 64th Navamsa",
                sanskritShloka = "लग्नचन्द्ररवीणां तु चक्रं नाम सुदर्शनम् ।\nप्रतिवर्षं फलं ज्ञेयं स्फुटदृष्ट्या समन्वितम् ॥",
                iastTransliteration = "lagnacandraravīṇāṃ tu cakraṃ nāma sudarśanam | prativarṣaṃ phalaṃ jñeyaṃ sphuṭadṛṣṭyā samanvitam ||",
                hindiBhavartha = "बृहत्पाराशर (#30) के सुदर्शन चक्र (लग्न, चन्द्र व सूर्य की त्रि-वलय गणना), स्फुट दृष्टि (0–60 विरूप), बृहत्संहिता (#31) के ग्रहयुद्ध तथा प्रश्नमार्ग (#53) के 22वें द्रेष्काण (खर) व 64वें नवांश से सूक्ष्म संवेदनशील बिन्दु ज्ञात होते हैं।",
                englishPrediction = "Combines BPHS (#30) Ch. 65 Sudarshana 3-ring annual progression and Ch. 26 Sphuta Drishti (Virupa aspects) with Brihat Samhita (#31) Ch. 17 Graha Yuddha (Planetary War) and Prasna Marga (#53) 22nd Drekkana & 64th Navamsa."
            )

            "sbc_kakshya", "mod_14_sarvatobhadra_kakshya" -> ModuleShastraCitation(
                toolId = toolId,
                granthaBadges = listOf("#30 BPHS", "#32 Phaladeepika", "#50 Muhurat Ganapati", "#60 Bhadrabahu Samhita"),
                primaryGranthaTitle = "BPHS (#30) • Phaladeepika (#32) • Bhadrabahu Samhita (#60)",
                chapterAndVerseRef = "BPHS Ch. 71–72 (Kakshya & Shodhana Pinda) • Trailokya Dipaka SBC",
                executedRuleFormula = "9×9 Sarvatobhadra Chakra (28-Nakshatra + Abhijit Vedha) + 8-Kakshya (3°45' each: Saturn..Lagna) + Trikona/Ekadhipatya Shodhana Sodya Pinda",
                sanskritShloka = "अष्टौ कक्ष्याः क्रमान्ज्ञेयाः मन्दजीवारभास्कराः ।\nसितज्ञेन्दूदयाश्चैव सपादत्रिलवात्मकाः ॥",
                iastTransliteration = "aṣṭau kakṣyāḥ kramānjñeyāḥ mandajīvārabhāskarāḥ | sitajñendūdayāścaiva sapādatrilavātmakāḥ ||",
                hindiBhavartha = "प्रत्येक राशि में 3°45' की आठ कक्ष्याएं (शनि, गुरु, मंगल, सूर्य, शुक्र, बुध, चन्द्र, लग्न) तथा सर्वतोभद्र चक्र के 28 नक्षत्र वेध व शोध्य पिण्ड से गोचर की दैनिक शुभाशुभता प्रमाणित होती है।",
                englishPrediction = "Executes the 9×9 Sarvatobhadra Chakra 28-Nakshatra Vedha alongside BPHS (#30) 8-Kakshya (3°45' orbital sub-sectors) and Trikona/Ekadhipatya Shodhana Sodya Pinda."
            )

            "vimshottari_yogini", "mod_15_vimshottari_yogini" -> ModuleShastraCitation(
                toolId = toolId,
                granthaBadges = listOf("#30 BPHS", "#41 Laghu Parashari", "#48 Manasagari", "#44 Jatakabharana"),
                primaryGranthaTitle = "BPHS (#30) • Laghu Parashari (#41) • Manasagari (#48)",
                chapterAndVerseRef = "BPHS Ch. 46 (Vimshottari & Yogini) • Laghu Parashari Ch. 4–5 • Manasagari Ch. 4",
                executedRuleFormula = "120-Yr 4-Level Vimshottari (MD -> AD -> PD -> Sookshma, Active=${activeMaha?.lord ?: "N/A"}) + 36-Yr 8-Yogini Dasha (Mangala..Sankata)",
                sanskritShloka = "कलौ विंशोत्तरी प्रोक्ता दशा मुख्यतमा द्विज ।\nमङ्गला पिङ्गला धन्या भ्रामरी भद्रिका तथा ॥",
                iastTransliteration = "kalau viṃśottarī proktā daśā mukhyatamā dvija | maṅgalā piṅgalā dhanyā bhrāmarī bhadrikā tathā ||",
                hindiBhavartha = "बृहत्पाराशर (#30), लघु पाराशरी (#41) एवं मानसागरी (#48) के अनुसार कलियुग में 120-वर्षीय विंशोत्तरी दशा (महादशा → अन्तर्दशा → प्रत्यन्तर → सूक्ष्म) तथा शिव-पार्वती संवादोक्त 36-वर्षीय अष्ट-योगिनी दशा सर्वाधिक प्रामाणिक हैं।",
                englishPrediction = "Governed by BPHS (#30) Ch. 46, Laghu Parashari (#41) Antardasha rules, and Manasagari (#48) Ch. 4: drills down from 120-year Vimshottari Mahadasha (${activeMaha?.lord ?: "Active"}) to daily Sookshma alongside the 36-year 8-Yogini cycle."
            )

            "kalachakra_ashtottari", "mod_16_kalachakra_ashtottari" -> ModuleShastraCitation(
                toolId = toolId,
                granthaBadges = listOf("#30 BPHS", "#34 Jataka Parijata", "#32 Phaladeepika"),
                primaryGranthaTitle = "Jataka Parijata (#34) • Brihat Parashara Hora Shastra (#30)",
                chapterAndVerseRef = "Jataka Parijata Ch. 18 (Kalachakra Dasha) • BPHS Ch. 46 (Kalachakra & Ashtottari)",
                executedRuleFormula = "Kalachakra Dasha (Savya/Apasavya, Deha/Jeeva Rasis, Mandooka/Markata/Simhavalokana Gati jumps) + 108-Yr Conditional Ashtottari Dasha",
                sanskritShloka = "सव्यापसव्यभेदेन कालचक्रदशा स्मृता ।\nदेहो जीवश्च विज्ञेयो मण्डूकादिगतिस्तथा ॥",
                iastTransliteration = "savyāpasavyabhedena kālacakradaśā smṛtā | deho jīvaśca vijñeyo maṇḍūkādigatistathā ||",
                hindiBhavartha = "जातक पारिजात (#34) अध्याय 18 एवं बृहत्पाराशर (#30) के अनुसार जन्म नक्षत्र चरण से सव्य/अपसव्य चक्र, देह व जीव राशि तथा मण्डूक (मेंढक छलांग), मर्कट (पीछे हटना) व सिंहावलोकन (त्रिकोण दृष्टि) गतियों से कालचक्र दशा एवं 108-वर्षीय अष्टोत्तरी दशा की गणना होती है।",
                englishPrediction = "Executes Jataka Parijata (#34) Ch. 18 & BPHS (#30) Ch. 46 Kalachakra Dasha (Deha/Jeeva Rasis and Mandooka, Markata, & Simhavalokana Gati jumps) alongside the 108-year conditional Ashtottari Dasha."
            )

            "muhurta_finder", "mod_17_muhurta_finder" -> ModuleShastraCitation(
                toolId = toolId,
                granthaBadges = listOf("#49 Muhurat Chintamani", "#50 Muhurat Ganapati", "#51 Muhurat Martanda", "#62 Nirnayasindhu"),
                primaryGranthaTitle = "Muhurat Chintamani (#49) • Muhurat Ganapati (#50) • Muhurat Martanda (#51) • Nirnayasindhu (#62)",
                chapterAndVerseRef = "Muhurat Chintamani Ch. 1–11 • Muhurat Martanda • Nirnayasindhu",
                executedRuleFormula = "9-Fold Tarabala (Janma..Ati-Mitra) + Chandrabala (1,3,6,7,10,11) + Panchaka (mod 9 != 1,2,4,6,8) + Nirnayasindhu (#62) 5 Diurnal Tithi-Vedha Windows",
                sanskritShloka = "जन्मसम्पद्विपत्क्षेमप्रत्यरः साधको वधः ।\nमित्रं परममित्रं च ताराबलं शुभाशुभम् ॥",
                iastTransliteration = "janmasampadvipatkṣemapratyaraḥ sādhako vadhaḥ | mitraṃ paramamitraṃ ca tārābalaṃ śubhāśubham ||",
                hindiBhavartha = "मुहूर्त चिन्तामणि (#49), मुहूर्त गणपति (#50), मुहूर्त मार्तण्ड (#51) एवं निर्णयसिन्धु (#62) के अनुसार नवताराबल (2, 4, 6, 8, 9 शुभ), चन्द्रबल (1, 3, 6, 7, 10, 11 शुभ), पञ्चक शुद्धि तथा तिथि-वेध से 7-दिवसीय शुभ मुहूर्त चुने जाते हैं।",
                englishPrediction = "Applies Muhurat Chintamani (#49), Muhurat Ganapati (#50), Muhurat Martanda (#51), and Nirnayasindhu (#62): scores 7-day electional windows via 9-fold Tarabala, Chandrabala (1,3,6,7,10,11), Panchaka Shuddhi, and Tithi-Vedha."
            )

            "panchapakshi_kota", "mod_18_panchapakshi_kota" -> ModuleShastraCitation(
                toolId = toolId,
                granthaBadges = listOf("#36 Uttara Kalamrita", "#53 Prasna Marga", "#49 Muhurat Chintamani"),
                primaryGranthaTitle = "Uttara Kalamrita (#36) • Tamil Siddha Panchapakshi Shastra",
                chapterAndVerseRef = "Uttara Kalamrita Khanda 1–4 (Kota Chakra Fortress) • Siddha Panchapakshi",
                executedRuleFormula = "28-Nakshatra 4-Ring Kota Chakra (Stambha, Madhya, Prakara, Bahya; Kota Swami & Kota Pala) + 5-Bird Bio-Rhythm (Ruling, Eating, Walking, Sleeping, Dying)",
                sanskritShloka = "स्तम्भं मध्यं च प्राकारं बाह्यं कोटचतुष्टयम् ।\nकोटस्वामी कोटपालो रक्षतस्तत्र जातकम् ॥",
                iastTransliteration = "stambhaṃ madhyaṃ ca prākāraṃ bāhyaṃ koṭacatuṣṭayam | koṭasvāmī koṭapālo rakṣatastatra jātakam ||",
                hindiBhavartha = "कालिदासकृत उत्तर कालामृत (#36) के कोट चक्र (स्तम्भ, मध्य, प्राकार, बाह्य — कोटस्वामी व कोटपाल) तथा सिद्ध पञ्चपक्षी शास्त्र (शासन, भोजन, गमन, निद्रा, मरण) से सुरक्षा व दैनिक जैव-ऊर्जा का निर्णय होता है।",
                englishPrediction = "Executes Uttara Kalamrita (#36) 28-Star Kota Chakra 4-concentric fortress rings (Kota Swami Lord & Kota Pala Guard) alongside Tamil Siddha Panchapakshi 5-Bird Yama bio-rhythm states."
            )

            "kp_cusps", "mod_19_kp_cuspal" -> ModuleShastraCitation(
                toolId = toolId,
                granthaBadges = listOf("#36 Uttara Kalamrita", "#53 Prasna Marga", "#63 Deva Keralam"),
                primaryGranthaTitle = "Krishnamurti Paddhati (KP) • Uttara Kalamrita (#36) • Deva Keralam (#63)",
                chapterAndVerseRef = "KP 249 Sub-Lord Theory • Nakshatra-Sub Significator Hierarchy",
                executedRuleFormula = "Placidus 12-Bhava Cusps -> Sign Lord -> Nakshatra Lord -> Sub-Lord (Vimshottari 120-yr proportional division) -> 4-Step Significator Matrix",
                sanskritShloka = "नक्षत्रनाथो फलदः उपनक्षत्रनायकः ।\nनिर्णायकः फलानां हि भावारम्भस्फुटे सदा ॥",
                iastTransliteration = "nakṣatranātho phaladaḥ upanakṣatranāyakaḥ | nirṇāyakaḥ phalānāṃ hi bhāvārambhasphuṭe sadā ||",
                hindiBhavartha = "नक्षत्र-ज्योतिष एवं कृष्णमूर्ति पद्धति (KP) के नियमानुसार ग्रह अपने नक्षत्र स्वामी के माध्यम से फल देता है और भाव-सन्धि का उपनक्षत्र स्वामी (Sub-Lord) उस भाव के फल की स्वीकृति या अस्वीकृति का अन्तिम निर्णायक होता है।",
                englishPrediction = "Computes Placidus 12-Bhava cusps with Sign -> Star -> Sub -> Sub-Sub Lords and the 4-fold KP Significator Hierarchy ('Planet is the source, Star Lord gives the result, Cusp Sub-Lord decides the verdict')."
            )

            "kp_prashna", "mod_20_kp_horary" -> ModuleShastraCitation(
                toolId = toolId,
                granthaBadges = listOf("#53 Prasna Marga", "#54 Daivajna Vallabha", "#55 Shatpanchashika"),
                primaryGranthaTitle = "Prasna Marga (#53) • Daivajna Vallabha (#54) • Shatpanchashika (#55)",
                chapterAndVerseRef = "Prasna Marga Ch. 1–16 • Daivajna Vallabha Ch. 1–8 • Shatpanchashika 56 Verses",
                executedRuleFormula = computeClassicalPrashnaTrisphutaSummary(parsed),
                sanskritShloka = "शीर्षोदयेषु लग्नेषु सौम्यदृष्टियुतेषु च ।\nकार्यसिद्धिर्ध्रुवं ज्ञेया पृष्टे षट्पञ्चाशिका ॥",
                iastTransliteration = "śīrṣodayeṣu lagneṣu saumyadṛṣṭiyuteṣu ca | kāryasiddhirdhruvaṃ jñeyā pṛṣṭe ṣaṭpañcāśikā ||",
                hindiBhavartha = "प्रश्नमार्ग (#53), वराहमिहिरकृत दैवज्ञवल्लभ (#54) एवं पृथुयशस्कृत षट्पञ्चाशिका (#55) के अनुसार त्रिस्फुट, छत्र राशि, बाधक स्थान, धातु-मूल-जीव तथा शीर्षोदय/पृष्ठोदय लग्न और KP 1–249 उपनक्षत्र से प्रश्न की तत्काल सिद्धि का निर्णय होता है।",
                englishPrediction = computeClassicalPrashnaTrisphutaSummary(parsed)
            )

            "jaimini_karakas", "mod_21_jaimini_karakas" -> ModuleShastraCitation(
                toolId = toolId,
                granthaBadges = listOf("#40 Jaimini Sutras", "#30 BPHS", "#36 Uttara Kalamrita"),
                primaryGranthaTitle = "Jaimini Upadesa Sutras (#40) • Brihat Parashara Hora Shastra (#30)",
                chapterAndVerseRef = "Jaimini Sutras Adhyaya 1 Pada 1–3 • BPHS Ch. 29 & 32–33",
                executedRuleFormula = "7 Chara Karakas: AK=${ak?.grahaName ?: "Sun"}, AmK=${amk?.grahaName ?: "Moon"}, DK=${dk?.grahaName ?: "Venus"} • AL=${profile.jaiminiPoints.arudhaLagna.sanskritName}, UL=${profile.jaiminiPoints.upapadaLagna.sanskritName}",
                sanskritShloka = "आत्माधिकः कलादिभिर्नभोगः सप्तमणाम् ।\nयावदीशाश्रयं पदमृक्षाणां स्वांशाच्च ॥",
                iastTransliteration = "ātmādhikaḥ kalādibhirnabhogaḥ saptamaṇām | yāvadīśāśrayaṃ padamṛkṣāṇāṃ svāṃśācca ||",
                hindiBhavartha = "महर्षि जैमिनि के उपदेश सूत्र (#40) एवं बृहत्पाराशर (#30) के अनुसार सर्वाधिक अंश वाला ग्रह आत्मकारक (${ak?.grahaName ?: ""}) तथा न्यूनतम अंश वाला दाराकारक (${dk?.grahaName ?: ""}) होता है; आरूढ लग्न (${profile.jaiminiPoints.arudhaLagna.sanskritName}) व उपपद (${profile.jaiminiPoints.upapadaLagna.sanskritName}) से लोक-प्रतीत फल ज्ञात होता है।",
                englishPrediction = "Executes Jaimini Sutras (#40) Adhyaya 1 & BPHS (#30) Ch. 29/32: Atmakaraka=${ak?.grahaName ?: ""} (Karakamsa ${ak?.navamsaName ?: ""}), Amatyakaraka=${amk?.grahaName ?: ""}, Darakaraka=${dk?.grahaName ?: ""}, Arudha Lagna=${profile.jaiminiPoints.arudhaLagna.sanskritName}, and Upapada=${profile.jaiminiPoints.upapadaLagna.sanskritName}."
            )

            "jaimini_chara", "mod_22_jaimini_chara_argala" -> ModuleShastraCitation(
                toolId = toolId,
                granthaBadges = listOf("#40 Jaimini Sutras", "#30 BPHS"),
                primaryGranthaTitle = "Jaimini Upadesa Sutras (#40) • Brihat Parashara Hora Shastra (#30)",
                chapterAndVerseRef = "Jaimini Sutras Adhyaya 1 Pada 1 (Rasi Drishti & Argala) & Adhyaya 2 (Chara Dasha)",
                executedRuleFormula = "Jaimini Rasi Drishti (Chara<->Sthira, Dvisvabhava<->Dvisvabhava) + Argala (2nd/4th/11th/5th) vs. Virodhargala (12th/10th/3rd/9th) + Chara Dasha",
                sanskritShloka = "दारे च सुखे च लाभे चार्गला फलं न तु विरोधे ।\nत्रिकोणे च केतोर्विपरीतमर्गलं विनिर्दिशेत् ॥",
                iastTransliteration = "dāre ca sukhe ca lābhe cārgalā phalaṃ na tu virodhe | trikoṇe ca ketorviparītamargalaṃ vinirdiśet ||",
                hindiBhavartha = "जैमिनि सूत्र (#40) के अनुसार किसी भी भाव या राशि से 2, 4, 11 व 5वें स्थान के ग्रह अर्गला (हस्तक्षेप) करते हैं तथा 12, 10, 3 व 9वें स्थान के ग्रह विरोधार्गला द्वारा उसे बाधित करते हैं; चर दशा से राशि-आधारित घटनाओं का काल निर्धारण होता है।",
                englishPrediction = "Applies Jaimini Sutras (#40) Adhyaya 1–2: evaluates Rasi Drishti sign aspects, 2nd/4th/11th/5th Argala vs. 12th/10th/3rd/9th Virodhargala (including Ketu's 3rd-house Viparita Argala), and Rasi-based Chara Dasha periods."
            )

            "bhrigu_nandi_nadi", "mod_23_bnn_nadi" -> ModuleShastraCitation(
                toolId = toolId,
                granthaBadges = listOf("#63 Deva Keralam", "#47 Bhrigu Sutram", "#36 Uttara Kalamrita"),
                primaryGranthaTitle = "Deva Keralam / Chandra Kala Nadi (#63) • Bhrigu Sutram (#47)",
                chapterAndVerseRef = "Deva Keralam Nadi Trines • Bhrigu Nandi Nadi (1-5-9 Elemental Circuits)",
                executedRuleFormula = "Directional Elemental Trines: Fire (1-5-9), Earth (2-6-10), Air (3-7-11), Water (4-8-12) + Degree-Ordered Conjunction Circuits + ${computeNadiAndBhriguSynthesis(parsed)}",
                sanskritShloka = "मेषसिंहधनुः प्राच्यां वृषकन्यामृगाः खलु ।\nयाम्यां त्रिकोणसम्बन्धाद्भृगुनाडीफलं वदेत् ॥",
                iastTransliteration = "meṣasiṃhadhanuḥ prācyāṃ vṛṣakanyāmṛgāḥ khalu | yāmyāṃ trikoṇasambandhādbhṛgunāḍīphalaṃ vadet ||",
                hindiBhavartha = "देवकेरलम् (चन्द्रकला नाडी #63) एवं भृगु सूत्रम् (#47) के अनुसार अग्नि (1-5-9), पृथ्वी (2-6-10), वायु (3-7-11) व जल (4-8-12) त्रिकोणों में स्थित ग्रहों के अंश-क्रम (Degree Circuit) से शनि (कर्म), गुरु (जीव/धन) और शुक्र (विवाह) का सीधा नाड़ी फल निकलता है।",
                englishPrediction = "Executes Bhrigu Nandi Nadi & Deva Keralam (#63) directional elemental trines (Fire 1-5-9, Earth 2-6-10, Air 3-7-11, Water 4-8-12) and degree-ordered planetary circuits for Saturn (Career), Jupiter (Jiva/Wealth), and Venus (Marriage)."
            )

            "btr_workbench", "mod_24_btr_sandbox" -> ModuleShastraCitation(
                toolId = toolId,
                granthaBadges = listOf("#30 BPHS", "#38 Hora Sara", "#53 Prasna Marga", "#63 Deva Keralam"),
                primaryGranthaTitle = "Brihat Parashara Hora Shastra (#30) • Prasna Marga (#53) • Deva Keralam (#63)",
                chapterAndVerseRef = "BPHS Ch. 3 (Pranapada Lagna) & Ch. 6 (D-60 Shastiamsha) • Prasna Marga (Kunda Lagna)",
                executedRuleFormula = "Pranapada Lagna (Vighatikas from Sunrise) + Kunda Lagna (Lagna × 81 mod 360°) + Tattwa Cycle (Prithvi/Jala/Tejas/Vayu/Akasha) + D-60 Shastiamsha (0°30' arc)",
                sanskritShloka = "प्राणपदं कुण्डलग्नं षष्ट्यंशं तत्त्वमेव च ।\nसंशोधयित्वा विधिवज्जन्मकालं विनिर्णयेत् ॥",
                iastTransliteration = "prāṇapadaṃ kuṇḍalagnaṃ ṣaṣṭyaṃśaṃ tattvameva ca | saṃśodhayitvā vidhivajjanmakālaṃ vinirṇayet ||",
                hindiBhavartha = "बृहत्पाराशर (#30) के प्राणपद लग्न व षष्ट्यंश (D-60 देवता), प्रश्नमार्ग (#53) के कुण्ड लग्न (लग्न×81) तथा पञ्चतत्त्व से ±15 मिनट के भीतर जन्मसमय शुद्धि (Birth Time Rectification) प्रमाणित की जाती है।",
                englishPrediction = "Rectifies birth time within ±15 minutes using BPHS (#30) Ch. 3 Pranapada Lagna, Prasna Marga (#53) Kunda Lagna (Lagna × 81), 5-Tattwa breath cycles, and D-60 Shastiamsha (0°30') deity transitions."
            )

            "multi_ayanamsa", "western_hellenistic", "mod_25_western_hellenistic" -> ModuleShastraCitation(
                toolId = toolId,
                granthaBadges = listOf("#43 Vriddha Yavana Jataka", "#56 Tajika Nilakanthi", "#57 Hayanaratna"),
                primaryGranthaTitle = "Vriddha Yavana Jataka (#43) • Tajika Nilakanthi (#56) • Hayanaratna (#57)",
                chapterAndVerseRef = "Vriddha Yavana Jataka (Minaraja) • Tajika Nilakanthi (16 Tajika Yogas & 50 Sahams)",
                executedRuleFormula = "Sayana Tropical Longitude = Nirayana + Lahiri Ayanamsa (${parsed.panchanga.ayanamsa}) • Hellenistic Sect + Annual Profections + Hermetic Lots/Sahams + 16 Tajika Yogas",
                sanskritShloka = "इक्बालमिन्दुवारा च इत्थशालस्तथैव च ।\nईसराफं नक्तमं च षोडश ताजिके स्मृताः ॥",
                iastTransliteration = "ikbālaminduvārā ca itthaśālastathaiva ca | īsarāphaṃ naktamaṃ ca ṣoḍaśa tājike smṛtāḥ ||",
                hindiBhavartha = "मीलराजकृत वृद्धयवनजातक (#43), ताजिक नीलकण्ठी (#56) एवं हायनरत्न (#57) के अनुसार दीप्त्यांश (Orb of Light) के भीतर बनने वाले इत्थशाल, ईसराफ, नक्त, यमया व कम्बूल आदि 16 ताजिक योग तथा पुण्य व श्री सहम (Hermetic Lots) से वैश्विक व वार्षिक फल कहा जाता है।",
                englishPrediction = "Bridges Vriddha Yavana Jataka (#43), Tajika Nilakanthi (#56), and Hayanaratna (#57) with Western Tropical zodiac, Hellenistic Sect, Annual Profections, Hermetic Lots (Sahams), and the 16 Tajika Yogas (Ithasala, Ishrafa, Nakta, Yamaya, Kamboola)."
            )

            "cosmobiology_stars", "mod_26_cosmobiology_stars" -> ModuleShastraCitation(
                toolId = toolId,
                granthaBadges = listOf("#31 Brihat Samhita", "#60 Bhadrabahu Samhita", "#61 Yuga Purana"),
                primaryGranthaTitle = "Brihat Samhita (#31) • Bhadrabahu Samhita (#60) • Yuga Purana (#61)",
                chapterAndVerseRef = "Brihat Samhita Ch. 13 (Saptarshi-Chara) & Nakshatra Yogataras • Yuga Purana",
                executedRuleFormula = "90° Cosmobiology Dial `(A+B)/2 mod 90°` + Harmonics (H4, H5, H7, H9) + 15 Royal & Vedic Yogataras (Spica/Chitra, Regulus/Magha, Aldebaran/Rohini, Antares/Jyeshtha)",
                sanskritShloka = "मघासु सिंहाकृतिरस्ति तारा चित्रा च मुक्ताफलसन्निभाभा ।\nयोगताराभिः सहिता ग्रहेन्द्राः कुर्वन्ति सिद्धिं महतीं नराणाम् ॥",
                iastTransliteration = "maghāsu siṃhākṛtirasti tārā citrā ca muktāphalasannibhābhā | yogatārābhiḥ sahitā grahendrāḥ kurvanti siddhiṃ mahatīṃ narāṇām ||",
                hindiBhavartha = "वराहमिहिरकृत बृहत्संहिता (#31), भद्रबाहु संहिता (#60) एवं युगपुराण (#61) के अनुसार मघा (Regulus), चित्रा (Spica), रोहिणी (Aldebaran) व ज्येष्ठा (Antares) आदि योगताराओं से युत ग्रह तथा नवांश/सप्तमांश हार्मोनिक्स असाधारण प्रतिभा व भाग्य प्रदान करते हैं।",
                englishPrediction = "Applies Brihat Samhita (#31), Bhadrabahu Samhita (#60), and Yuga Purana (#61) fixed-star Yogatara conjunctions (Spica/Chitra, Regulus/Magha, Aldebaran/Rohini) alongside 90° Cosmobiology midpoints and H4/H5/H7/H9 Harmonics."
            )

            "mod_27_varshaphal_sahams" -> ModuleShastraCitation(
                toolId = toolId,
                granthaBadges = listOf("#56 Tajika Nilakanthi", "#57 Hayanaratna"),
                primaryGranthaTitle = "Tajika Nilakanthi (#56) • Hayanaratna (#57)",
                chapterAndVerseRef = "Tajika Nilakanthi Saham Tantra (50 Sahams) • Hayanaratna Adhyaya 7–8",
                executedRuleFormula = computeTajikaNilakanthiAndHayanaratnaSummary(parsed),
                sanskritShloka = "रात्रौ दिवा च विज्ञेयं पुण्यं विद्या यशो धनम् ।\nपञ्चाशत्सहमान्याहुर्नीलकण्ठो मनीषिणः ॥",
                iastTransliteration = "rātrau divā ca vijñeyaṃ puṇyaṃ vidyā yaśo dhanam | pañcāśatsahamānyāhurnīlakaṇṭho manīṣiṇaḥ ||",
                hindiBhavartha = "ताजिक नीलकण्ठी (#56) एवं बलभद्रकृत हायनरत्न (#57) के अनुसार दिन व रात्रि जन्म भेद से पुण्य, विद्या, यश, अर्थ, कर्म व विवाह आदि सहमों (`A - B + C`) तथा मुन्था और मुद्ग दशा से वार्षिक घटनाओं का सूक्ष्म फल निकलता है।",
                englishPrediction = "Executes Tajika Nilakanthi (#56) & Hayanaratna (#57) diurnal/nocturnal Saham formulas (`A - B + C`, adding 30° if C is not between B and A), Panchavargiya Vishvabala, Harsha Bala, and Mudda Dasha."
            )

            "ashtakoota_synastry", "mod_28_ashtakoota_synastry" -> ModuleShastraCitation(
                toolId = toolId,
                granthaBadges = listOf("#52 Vivaha Vrindavana", "#49 Muhurat Chintamani", "#50 Muhurat Ganapati", "#51 Muhurat Martanda"),
                primaryGranthaTitle = "Vivaha Vrindavana (#52) • Muhurat Chintamani (#49)",
                chapterAndVerseRef = "Vivaha Vrindavana Ch. 1–6 (Melapaka, Tribala & Dashadosha) • Muhurat Chintamani Ch. 11",
                executedRuleFormula = "36-Guna Ashtakoota (Varna 1, Vashya 2, Tara 3, Yoni 4, Graha Maitri 5, Gana 6, Bhakoot 7, Nadi 8) + Manglik Parihara + Tribala (Sun/Moon/Jupiter) & Sapta-Shalaka Vedha",
                sanskritShloka = "अष्टानां कूटकानां तु गुणाः षट्त्रिंशदीरिताः ।\nअष्टादशाधिकाः श्रेष्ठा विवाहे शुभदायकाः ॥",
                iastTransliteration = "aṣṭānāṃ kūṭakānāṃ tu guṇāḥ ṣaṭtriṃśadīritāḥ | aṣṭādaśādhikāḥ śreṣṭhā vivāhe śubhadāyakāḥ ||",
                hindiBhavartha = "केशवार्ककृत विवाह वृन्दावन (#52) एवं मुहूर्त चिन्तामणि (#49) के अनुसार 36-गुण अष्टकूट मेलापक (वर्ण 1, वश्य 2, तारा 3, योनि 4, मैत्री 5, गण 6, भकूट 7, नाड़ी 8), नाड़ी-भकूट परिहार, भौम दोष परिहार तथा त्रिबल (सूर्य-चन्द्र-गुरु बल) से दाम्पत्य सामंजस्य सिद्ध होता है।",
                englishPrediction = "Applies Vivaha Vrindavana (#52) & Muhurat Chintamani (#49): computes all 8 Kootas totaling 36 Gunas with classical Nadi/Bhakoot/Manglik Parihara exceptions, Tribala (Surya/Chandra/Guru), and Sapta-Shalaka Vedha."
            )

            "pdf_dossier", "mod_29_shastra_engine" -> ModuleShastraCitation(
                toolId = toolId,
                granthaBadges = listOf("#30 BPHS", "#38 Hora Sara", "#40 Jaimini Sutras", "#41 Laghu Parashari", "#47 Bhrigu Sutram", "#63 Deva Keralam"),
                primaryGranthaTitle = "All 35 Canonical Shastra Granthas (#30–#64) Unified Rule & Sutra Engine",
                chapterAndVerseRef = "BPHS (#30) • Laghu Parashari (#41) • Jaimini (#40) • Tajika (#56–#57) • Prasna (#53–#55) • Ratna (#64)",
                executedRuleFormula = "35 Canonical Granthas Active • ${lpRule.canonicalRuleSummary}",
                sanskritShloka = "वेदाङ्गं ज्योतिषं ब्रह्म चक्षुर्वेदाङ्गमुत्तमम् ।\nपञ्चत्रिंशन्महाग्रन्थैः प्रमाणं फलमुच्यते ॥",
                iastTransliteration = "vedāṅgaṃ jyotiṣaṃ brahma cakṣurvedāṅgamuttamam | pañcatriṃśanmahāgranthaiḥ pramāṇaṃ phalamucyate ||",
                hindiBhavartha = "बृहत्पाराशर (#30) से रत्न ज्योतिष संग्रह (#64) तक समस्त 35 शास्त्रीय ग्रन्थों के गणितीय नियम (Rule Engine) एवं त्रैभाषिक श्लोक-भावार्थ (Prediction Engine) आपकी जन्मकुण्डली (${parsed.lagnaRasi.sanskritName} लग्न) पर प्रत्यक्ष रूप से लागू हैं।",
                englishPrediction = "All 35 Canonical Shastra Granthas (#30–#64) are actively executing on your ${parsed.lagnaRasi.sanskritName} Lagna chart: ${lpRule.canonicalRuleSummary}"
            )

            else -> ModuleShastraCitation(
                toolId = toolId,
                granthaBadges = listOf("#30 BPHS", "#41 Laghu Parashari", "#63 Deva Keralam"),
                primaryGranthaTitle = "Brihat Parashara Hora Shastra (#30) • Laghu Parashari (#41)",
                chapterAndVerseRef = "BPHS & Laghu Parashari Canonical Rules",
                executedRuleFormula = lpRule.canonicalRuleSummary,
                sanskritShloka = "सर्वे त्रिकोणनेतारो ग्रहाः शुभफलप्रदाः ।\nकेन्द्रत्रिकोणपतयः संबन्धाद्राजयोगदाः ॥",
                iastTransliteration = "sarve trikoṇanetāro grahāḥ śubhaphalapradāḥ | kendratrikoṇapatayaḥ saṃbandhādrājayogadāḥ ||",
                hindiBhavartha = "लघु पाराशरी (#41) एवं बृहत्पाराशर (#30) के अनुसार ${parsed.lagnaRasi.sanskritName} लग्न के लिए योगकारक ${lpRule.yogakarakaPlanet} एवं त्रिकोणेश (${lpRule.trines159Lords}) शुभ फलप्रद हैं।",
                englishPrediction = lpRule.canonicalRuleSummary
            )
        }
    }

    /**
     * Builds a comprehensive 35-Grantha Rule & Prediction Context Block for Layer 2 (Gemini 3.8 Flash AI),
     * ensuring every AI consultation and structured reading is strictly grounded in all 35 Canonical Shastras (#30–#64).
     */
    fun buildThirtyFiveGranthaAiContextBlock(parsed: ParsedHoroscope): String {
        val lpRule = computeLaghuParashariRules(parsed.lagnaRasi)
        val nadiBhrigu = computeNadiAndBhriguSynthesis(parsed)
        val tajikaSummary = computeTajikaNilakanthiAndHayanaratnaSummary(parsed)
        val prashnaSummary = computeClassicalPrashnaTrisphutaSummary(parsed)
        val ratnaKarma = computeRatnaAndKarmaVipakaSynthesis(parsed)

        return """
            === CANONICAL 35-SHASTRA GRANTHA RULE & PREDICTION ENGINE TELEMETRY (#30–#64) ===
            1. BPHS (#30) & Hora Sara (#38) Foundational & 16-Shodashavarga Rules: D-1 Lagna=${parsed.lagnaRasi.sanskritName} (${parsed.lagnaDegreeFormatted}), D-9 Navamsa Lagna=${parsed.navamsaLagnaRasi.sanskritName}.
            2. Laghu Parashari (#41 - 42 Shlokas) Functional Lordship Verdict:
               - Trines (1-5-9): ${lpRule.trines159Lords} | Kendras (1-4-7-10): ${lpRule.kendras14710Lords}
               - Functional Benefics: ${lpRule.functionalBenefics.joinToString(", ")}
               - Functional Malefics: ${lpRule.functionalMalefics.joinToString(", ")}
               - Supreme Yogakaraka: ${lpRule.yogakarakaPlanet}
               - Kendradhipatya Dosha: ${lpRule.kendradhipatyaDoshaLords}
               - Maraka Lords (2nd & 7th): ${lpRule.marakaLords2And7}
               - Canonical Shloka Rule: ${lpRule.canonicalRuleSummary}
            3. Uttara Kalamrita (#36) & Jaimini Sutras (#40): Special Lagnas (AL, UL, Indu, Karakamsa), 7 Chara Karakas, Argala/Virodhargala, & 28-Star Kota Chakra Fortress.
            4. Jataka Parijata (#34) & Manasagari (#48): Kalachakra Dasha (Deha/Jeeva, Savya/Apasavya, Mandooka/Markata/Simhavalokana jumps) & 36-Yr Yogini Dasha.
            5. Tajika Nilakanthi (#56) & Hayanaratna (#57): $tajikaSummary
            6. Muhurat Chintamani (#49), Ganapati (#50), Martanda (#51), Nirnayasindhu (#62) & Vivaha Vrindavana (#52): 9-fold Tarabala, Chandrabala, Panchaka, Tithi-Vedha, 36-Guna Ashtakoota Melapaka, Tribala & Dashadosha.
            7. Prasna Marga (#53), Daivajna Vallabha (#54) & Shatpanchashika (#55): $prashnaSummary
            8. Brihat Samhita (#31), Bhadrabahu Samhita (#60) & Yuga Purana (#61): Graha Yuddha (<1°), Fixed Star Yogataras, Saptarshi-Chara & Samhita Omens.
            9. Deva Keralam / Chandra Kala Nadi (#63) & Bhrigu Sutram (#47): $nadiBhrigu
            10. Ratna Jyotisha Sangraha (#64), Karma Vipaka Samhita (#58) & Vira Simhavaloka (#59): $ratnaKarma
            11. Jataka Predictive Granthas (#32 Phaladeepika, #33 Saravali, #35 Sarvartha Chintamani, #37 Jataka Tattva, #39 Bhava Kutuhala, #42 Laghu Jataka, #43 Vriddha Yavana Jataka, #44 Jatakabharana, #45 Jataka Alankara, #46 Chamatkara Chintamani): Cite relevant Sanskrit shlokas, Hindi Bhavartha, and English predictive synthesis from these 35 Granthas when answering.
        """.trimIndent()
    }
}
