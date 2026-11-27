package com.example.data.model

import com.example.data.local.CanonicalShastraVerseEntity

/**
 * Specification and metadata for the 10 Canonical Jyotish Shastras (#39..#48)
 * stored in the `canonical_ten_shastra_verses` Room table.
 */
enum class CanonicalGranthaSpec(
    val granthaCode: String,
    val granthaOrder: Int,
    val toolId: String,
    val moduleNumber: Int,
    val tabTitle: String,
    val headerTitle: String,
    val authorSanskrit: String,
    val subtitle: String,
    val systemBadge: String
) {
    BHAVA_KUTUHALA(
        granthaCode = "BHAVA_KUTUHALA",
        granthaOrder = 1,
        toolId = "bhava_kutuhala_codex",
        moduleNumber = 39,
        tabTitle = "भावकुतूहलम् (Bhava Kutuhala)",
        headerTitle = "भावकुतूहलम् • Bhava Kutuhala (Jivanatha Daivajna)",
        authorSanskrit = "जीवनाथ दैवज्ञ (Jivanatha Daivajna)",
        subtitle = "A Book on Birth Charts by Jivanatha Daivajna • Sanskrit, Hindi & English",
        systemBadge = "17 ADHYAYAS • BHAVA PHALA"
    ),
    JAIMINI_SUTRAS(
        granthaCode = "JAIMINI_SUTRAS",
        granthaOrder = 2,
        toolId = "jaimini_sutras_codex",
        moduleNumber = 40,
        tabTitle = "जैमिनिसूत्राणि (Jaimini Sutras)",
        headerTitle = "जैमिनिसूत्राणि • Upadesa Sutras of Jaimini (Adhyayas 1 & 2)",
        authorSanskrit = "महर्षि जैमिनि (Maharshi Jaimini)",
        subtitle = "The Upadesa Sutras of Jaimini, Adhyayas 1 and 2 • Chara Karakas, Rashi Drishti, Arudha & Karakamsha",
        systemBadge = "ADHYAYAS 1 & 2 • UPADESA SUTRAS"
    ),
    LAGHU_PARASHARI(
        granthaCode = "LAGHU_PARASHARI",
        granthaOrder = 3,
        toolId = "laghu_parashari_codex",
        moduleNumber = 41,
        tabTitle = "लघुपाराशरी (Laghu Parashari)",
        headerTitle = "लघुपाराशरी (उडुदायप्रदीपः) • Laghu Parashari",
        authorSanskrit = "पाराशर सम्प्रदाय (42 Shlokas • Ududaya Pradipa)",
        subtitle = "Functional Lords, Kendradhipatya Dosha, Raja Yoga & Maraka Rules across 12 Ascendants",
        systemBadge = "42 SHLOKAS • FUNCTIONAL LORDS"
    ),
    LAGHU_JATAKA(
        granthaCode = "LAGHU_JATAKA",
        granthaOrder = 4,
        toolId = "laghu_jataka_codex",
        moduleNumber = 42,
        tabTitle = "लघुजातकम् (Laghu Jataka)",
        headerTitle = "लघुजातकम् (वराहमिहिरः) • Laghu Jataka of Varahamihira",
        authorSanskrit = "आचार्य वराहमिहिर (Acharya Varahamihira)",
        subtitle = "Varahamihira's Short Book of Birth Astrology • 13 Concise Chapters in Arya Meter",
        systemBadge = "13 ADHYAYAS • SVALPA JATAKA"
    ),
    VRIDDHA_YAVANA_VOL2(
        granthaCode = "VRIDDHA_YAVANA_VOL2",
        granthaOrder = 5,
        toolId = "vriddha_yavana_codex",
        moduleNumber = 43,
        tabTitle = "वृद्धयवनजातकम् (Minaraja Vol 2)",
        headerTitle = "वृद्धयवनजातकम् (मीनराजः, अ० ४०-७१) • Vriddha Yavana Jataka Vol 2",
        authorSanskrit = "यवनेश्वर मीनराज (Minaraja • Chapters 40–71)",
        subtitle = "Birth Astrology by Minaraja: Vol 2, Chapters 40 to 71 • Conjunctions, Raja Yogas & Livelihood",
        systemBadge = "CHAPTERS 40–71 • MINARAJA"
    ),
    JATAKABHARANA(
        granthaCode = "JATAKABHARANA",
        granthaOrder = 6,
        toolId = "jatakabharana_codex",
        moduleNumber = 44,
        tabTitle = "जातकाभरणम् (Jatakabharana)",
        headerTitle = "जातकाभरणम् (ढुण्ढिराजः) • Jatakabharana of Dhundhiraja",
        authorSanskrit = "दैवज्ञ ढुण्ढिराज (Daivajna Dhundhiraja)",
        subtitle = "Birth Years (60 Samvatsaras), Panchanga, House Results, Yogas & Dasha",
        systemBadge = "60 SAMVATSARAS • YOGAS & DASHA"
    ),
    JATAKA_ALANKARA(
        granthaCode = "JATAKA_ALANKARA",
        granthaOrder = 7,
        toolId = "jataka_alankara_codex",
        moduleNumber = 45,
        tabTitle = "जातकालङ्कारः (Jataka Alankara)",
        headerTitle = "जातकालङ्कारः (गणेशदैवज्ञः) • Jataka Alankara",
        authorSanskrit = "गणेश दैवज्ञ (Ganesha Daivajna, 1613 CE)",
        subtitle = "A Short Book in Classical Verse on Birth Charts by Ganesha Daivajna",
        systemBadge = "7 ADHYAYAS • CLASSICAL METERS"
    ),
    CHAMATKARA_CHINTAMANI(
        granthaCode = "CHAMATKARA_CHINTAMANI",
        granthaOrder = 8,
        toolId = "chamatkara_chintamani_codex",
        moduleNumber = 46,
        tabTitle = "चमत्कारचिन्तामणिः (Chamatkara Chintamani)",
        headerTitle = "चमत्कारचिन्तामणिः (नारायणभट्टः) • Chamatkara Chintamani",
        authorSanskrit = "आचार्य नारायणभट्ट (Acharya Narayana Bhatta)",
        subtitle = "One Lively Verse for Each Planet in Each of the 12 Houses (9 × 12 = 108 Verses)",
        systemBadge = "108 VERSES • 9 GRAHAS × 12 BHAVAS"
    ),
    BHRIGU_SUTRAM(
        granthaCode = "BHRIGU_SUTRAM",
        granthaOrder = 9,
        toolId = "bhrigu_sutram_codex",
        moduleNumber = 47,
        tabTitle = "भृगुसूत्रम् (Bhrigu Sutram)",
        headerTitle = "भृगुसूत्रम् (महर्षिभृगुः) • Bhrigu Sutram",
        authorSanskrit = "महर्षि भृगु (Maharshi Bhrigu)",
        subtitle = "Short Sutras on Each Planet in Each of the 12 Houses with Specific Activation Ages",
        systemBadge = "9 GRAHAS × 12 BHAVAS • BHAGYODAYA AGES"
    ),
    MANASAGARI(
        granthaCode = "MANASAGARI",
        granthaOrder = 10,
        toolId = "manasagari_codex",
        moduleNumber = 48,
        tabTitle = "मानसागरी (Manasagari)",
        headerTitle = "मानसागरी (मानसागराचार्यः) • Manasagari",
        authorSanskrit = "मानसागराचार्य (Manasagaracharya)",
        subtitle = "Birth Details, 12 House Lords across Houses, Raja Yogas & Vimshottari/Yogini Dashas",
        systemBadge = "5 ADHYAYAS • BHAVESHA & YOGINI DASHA"
    ),
    MUHURAT_CHINTAMANI(
        granthaCode = "MUHURAT_CHINTAMANI",
        granthaOrder = 11,
        toolId = "muhurat_chintamani_codex",
        moduleNumber = 49,
        tabTitle = "मुहूर्तचिन्तामणिः (Muhurat Chintamani)",
        headerTitle = "मुहूर्तचिन्तामणिः (राम दैवज्ञः) • Muhurat Chintamani",
        authorSanskrit = "आचार्य राम दैवज्ञ (Acharya Rama Daivajna, 1600 CE)",
        subtitle = "Choosing the Right Time for Rites and Travel • 14 Prakaranas on Panchanga, Samskara, Vivaha, Yatra & Vastu",
        systemBadge = "14 PRAKARANAS • RITES & TRAVEL"
    ),
    MUHURAT_GANAPATI(
        granthaCode = "MUHURAT_GANAPATI",
        granthaOrder = 12,
        toolId = "muhurat_ganapati_codex",
        moduleNumber = 50,
        tabTitle = "मुहूर्तगणपतिः (Muhurat Ganapati)",
        headerTitle = "मुहूर्तगणपतिः (गणपति दैवज्ञः) • Muhurat Ganapati",
        authorSanskrit = "गणपति दैवज्ञ (Ganapati Daivajna, 1685 CE)",
        subtitle = "Ganapati's Book of Good Times for Every Rite • 22 Prakaranas on Lagna-Bala, Samskaras, Commerce & Pratishtha",
        systemBadge = "22 PRAKARANAS • EVERY RITE"
    ),
    MUHURAT_MARTANDA(
        granthaCode = "MUHURAT_MARTANDA",
        granthaOrder = 13,
        toolId = "muhurat_martanda_codex",
        moduleNumber = 51,
        tabTitle = "मुहूर्तमार्तण्डः (Muhurat Martanda)",
        headerTitle = "मुहूर्तमार्तण्डः (नारायण दैवज्ञः) • Muhurat Martanda",
        authorSanskrit = "आचार्य नारायण दैवज्ञ (Narayana Daivajna, 1571 CE)",
        subtitle = "Narayana Daivajna's Classical Book on Muhurat • 11 Prakaranas (160 Verses with Martanda-Vallabha Tika)",
        systemBadge = "11 PRAKARANAS • 160 VERSES"
    ),
    VIVAHA_VRINDAVANA(
        granthaCode = "VIVAHA_VRINDAVANA",
        granthaOrder = 14,
        toolId = "vivaha_vrindavana_codex",
        moduleNumber = 52,
        tabTitle = "विवाहवृन्दावनम् (Vivaha Vrindavana)",
        headerTitle = "विवाहवृन्दावनम् (केशवार्कः) • Vivaha Vrindavana",
        authorSanskrit = "आचार्य केशवार्क (Acharya Keshavarka)",
        subtitle = "Classical Book on Vivah Muhurat • 17 Adhyayas on Tribala, Ashtakoota Melapaka, Dashadosha & Godhuli Lagna",
        systemBadge = "17 ADHYAYAS • VIVAH MUHURAT"
    ),
    PRASNA_MARGA(
        granthaCode = "PRASNA_MARGA",
        granthaOrder = 15,
        toolId = "prasna_marga_codex",
        moduleNumber = 53,
        tabTitle = "प्रश्नमार्गः (Prasna Marga)",
        headerTitle = "प्रश्नमार्गः (पनक्काट्टु नम्पूतिरिः) • Prasna Marga",
        authorSanskrit = "पनक्काट्टु नम्पूतिरि (Panakkattu Namboothiri, 1649 CE)",
        subtitle = "The Kerala Book of Prashna, the Question Chart • 32 Adhyayas on Ashtamangala, Arudha, Trisphuta, Badhaka & Deva-Prashna",
        systemBadge = "32 ADHYAYAS • KERALA PRASHNA"
    ),
    DAIVAJNA_VALLABHA(
        granthaCode = "DAIVAJNA_VALLABHA",
        granthaOrder = 16,
        toolId = "daivajna_vallabha_codex",
        moduleNumber = 54,
        tabTitle = "दैवज्ञवल्लभा (Daivajna Vallabha)",
        headerTitle = "दैवज्ञवल्लभा (वराहमिहिरः) • Daivajna Vallabha",
        authorSanskrit = "आचार्य वराहमिहिर (Attributed to Varahamihira)",
        subtitle = "A Book on Prashna Attributed to Varahamihira • 15 Adhyayas on Dhatu-Mula-Jiva, Victory, Travelers, Illness & Lost Articles",
        systemBadge = "15 ADHYAYAS • PRASHNA SHASTRA"
    ),
    SHATPANCHASHIKA(
        granthaCode = "SHATPANCHASHIKA",
        granthaOrder = 17,
        toolId = "shatpanchashika_codex",
        moduleNumber = 55,
        tabTitle = "षट्पञ्चाशिका (Shatpanchashika)",
        headerTitle = "षट्पञ्चाशिका (पृथुयशस्) • Shatpanchashika",
        authorSanskrit = "आचार्य पृथुयशस् (Acharya Prithuyashas • 56 Verses)",
        subtitle = "Prithuyashas's Fifty-Six Verses on the Question Chart • 7 Adhyayas on Shirshodaya, Gamagama, Victory, Travelers & Lost Property",
        systemBadge = "56 SHLOKAS • 7 ADHYAYAS"
    ),
    TAJIKA_NILAKANTHI(
        granthaCode = "TAJIKA_NILAKANTHI",
        granthaOrder = 18,
        toolId = "tajika_nilakanthi_codex",
        moduleNumber = 56,
        tabTitle = "ताजिकनीलकण्ठी (Tajika Nilakanthi)",
        headerTitle = "ताजिकनीलकण्ठी (नीलकण्ठ दैवज्ञः) • Tajika Nilakanthi",
        authorSanskrit = "आचार्य नीलकण्ठ दैवज्ञ (Nilakantha Daivajna, 1587 CE)",
        subtitle = "Nilakantha's Book of the Yearly Chart • Sajnana & Varsha Tantra on Muntha, Panchavargiya Bala, 16 Tajika Yogas,Varsheshvara, 50 Sahams & Mudda Dasha",
        systemBadge = "SAJNANA & VARSHA TANTRA • 16 TAJIKA YOGAS"
    ),
    HAYANARATNA(
        granthaCode = "HAYANARATNA",
        granthaOrder = 19,
        toolId = "hayanaratna_codex",
        moduleNumber = 57,
        tabTitle = "हायनरत्नम् (Hayanaratna)",
        headerTitle = "हायनरत्नम् (बलभद्र दैवज्ञः) • Hayanaratna",
        authorSanskrit = "आचार्य बलभद्र दैवज्ञ (Balabhadra Daivajna, 1649 CE)",
        subtitle = "Balabhadra's Classical Book on the Year Chart • 8 Adhyayas on Dhruvanka, Dvadashavarga, Muthashila/Kamboola, Tri-Pataki Chakra, Sahams & 4 Annual Dashas",
        systemBadge = "8 ADHYAYAS • ENCYCLOPEDIC VARSHAPHALA"
    ),
    KARMA_VIPAKA_SAMHITA(
        granthaCode = "KARMA_VIPAKA_SAMHITA",
        granthaOrder = 20,
        toolId = "karma_vipaka_samhita_codex",
        moduleNumber = 58,
        tabTitle = "कर्मविपाकसंहिता (Karma Vipaka Samhita)",
        headerTitle = "कर्मविपाकसंहिता (शिव-पार्वती संवादः) • Karma Vipaka Samhita",
        authorSanskrit = "भगवान् सदाशिवः (Shiva-Parvati Samvada • 108 Nakshatra-Padas)",
        subtitle = "Birth Stars, Past Deeds and Their Remedies • 27 Nakshatras × 4 Padas = 108 Charana Prarabdha Karma Diagnostics & Prayashchitta Upayas",
        systemBadge = "108 NAKSHATRA PADAS • PRARABDHA & UPAYA"
    ),
    VIRA_SIMHAVALOKA(
        granthaCode = "VIRA_SIMHAVALOKA",
        granthaOrder = 21,
        toolId = "vira_simhavaloka_codex",
        moduleNumber = 59,
        tabTitle = "वीरसिंहावलोकः (Vira Simhavaloka)",
        headerTitle = "वीरसिंहावलोकः (महाराज वीरसिंहदेवः) • Vira Simhavaloka",
        authorSanskrit = "महाराज वीरसिंहदेवः (King Virasimhadeva of Gwalior, 1383 CE)",
        subtitle = "King Virasimha on the Stars and Past Deeds Behind Illness • Triple Synthesis of Jyotisha, Karmavipaka Prayashchitta & Ayurvedic Chikitsa",
        systemBadge = "TRISKANDHA MEDICAL JYOTISHA • 1383 CE"
    ),
    BHADRABAHU_SAMHITA(
        granthaCode = "BHADRABAHU_SAMHITA",
        granthaOrder = 22,
        toolId = "bhadrabahu_samhita_codex",
        moduleNumber = 60,
        tabTitle = "भद्रबाहुसंहिता (Bhadrabahu Samhita)",
        headerTitle = "भद्रबाहुसंहिता (आचार्य भद्रबाहुः) • Bhadrabahu Samhita",
        authorSanskrit = "श्रुतकेवली आचार्य भद्रबाहुः (Shrutakevali Acharya Bhadrabahu)",
        subtitle = "Bhadrabahu's Omens for Wars, Rain, Planets and Dreams • 27 Adhyayas on Utpata, Vrishti-Vijnana, Graha-Yuddha, Arghakanda, Yatra & Maha-Svapna",
        systemBadge = "27 ADHYAYAS • JAINA SAMHITA SHASTRA"
    ),
    YUGA_PURANA(
        granthaCode = "YUGA_PURANA",
        granthaOrder = 23,
        toolId = "yuga_purana_codex",
        moduleNumber = 61,
        tabTitle = "युगपुराणम् (Yuga Purana)",
        headerTitle = "युगपुराणम् (वृद्धगर्गसंहिता) • Yuga Purana of Garga",
        authorSanskrit = "महर्षि वृद्धगर्गः (Maharshi Vriddha Garga • 115 Shlokas)",
        subtitle = "Garga's Book on the Ages and the Kali Age • Skanda-Shiva Dialogue on the 4 Yugas, Saptarshi-Chara, Kali Epoch & Tishya Renewal",
        systemBadge = "115 SHLOKAS • GARGA SAMHITA"
    ),
    NIRNAYASINDHU(
        granthaCode = "NIRNAYASINDHU",
        granthaOrder = 24,
        toolId = "nirnayasindhu_codex",
        moduleNumber = 62,
        tabTitle = "निर्णयसिन्धुः (Nirnayasindhu)",
        headerTitle = "निर्णयसिन्धुः (कमलाकरभट्टः) • Nirnayasindhu",
        authorSanskrit = "आचार्य कमलाकरभट्टः (Kamalakara Bhatta of Kashi, 1612 CE)",
        subtitle = "Dates for Vratas, Mahalaya and Shraddha • 3 Paricchedas on Tithi-Vedha, 5 Diurnal Windows, Ekadashi/Navaratri, 16-Day Mahalaya & Kutapa Kala",
        systemBadge = "3 PARICCHEDAS • VRATA & MAHALAYA"
    ),
    DEVA_KERALAM(
        granthaCode = "DEVA_KERALAM",
        granthaOrder = 25,
        toolId = "deva_keralam_codex",
        moduleNumber = 63,
        tabTitle = "देवकेरलम् (Deva Keralam Nadi)",
        headerTitle = "देवकेरलम् / चन्द्रकलानाडी (अच्युतः) • Deva Keralam (Selections)",
        authorSanskrit = "केरलीय आचार्य अच्युतः (Acharya Achyuta • Chandrakala Nadi)",
        subtitle = "Selected Rules from the Deva Keralam Nadi Text • 150 Nadi-Amshas (0°12' Arc), Rasi-Tulya-Navamsa & Dasha-Gochara Trinal Timing",
        systemBadge = "150 NADI AMSHAS • CHANDRAKALA NADI"
    ),
    RATNA_JYOTISHA_SANGRAHA(
        granthaCode = "RATNA_JYOTISHA_SANGRAHA",
        granthaOrder = 26,
        toolId = "ratna_jyotisha_sangraha_codex",
        moduleNumber = 64,
        tabTitle = "रत्नज्योतिषसंग्रहः (Ratna Jyotisha Sangraha)",
        headerTitle = "रत्नज्योतिषसंग्रहः (पञ्चग्रन्थसारः) • Ratna Jyotisha Sangraha",
        authorSanskrit = "पञ्चग्रन्थसारः (Brihat Samhita, Garuda Purana, Jataka Parijata, Rasa Jala Nidhi & Bhavaprakasha)",
        subtitle = "Gemstones in Astrology: Verses from Five Texts • Navaratna Correspondences, Quality Tests, 1-5-9 Trinal Selection, Muhurta & Upratnas",
        systemBadge = "5 TEXTS • NAVARATNA & AYURVEDA"
    );

    companion object {
        fun fromToolId(toolId: String): CanonicalGranthaSpec? =
            entries.find { it.toolId == toolId }

        fun fromGranthaCode(code: String): CanonicalGranthaSpec? =
            entries.find { it.granthaCode == code }
    }
}

/**
 * Unified Canonical Corpus and Live Chart Evaluator for all 26 Shastras (#39..#64).
 */
object DecaGranthasCanonicalCorpus {

    fun getSeedVerses(): List<CanonicalShastraVerseEntity> =
        DecaGranthasPartOneCorpus.getPartOneVerses() +
            DecaGranthasPartTwoCorpus.getPartTwoVerses() +
            MuhurtaGranthasCorpus.getMuhurtaVerses() +
            PrashnaGranthasCorpus.getPrashnaVerses() +
            TajikaGranthasCorpus.getTajikaVerses() +
            SamhitaKarmaGranthasCorpus.getSamhitaKarmaVerses() +
            YugaNadiRatnaGranthasCorpus.getYugaNadiRatnaVerses()

    fun getSeedVersesForGrantha(granthaCode: String): List<CanonicalShastraVerseEntity> =
        getSeedVerses().filter { it.granthaCode == granthaCode }

    fun evaluateVerseForChart(
        verse: CanonicalShastraVerseEntity,
        parsed: ParsedHoroscope
    ): BphsLiveChartApplication {
        val shastra = VedicShastraEngine.analyzeHoroscope(parsed)
        val lagnaRasi = parsed.lagnaRasi
        val lagnaSign = lagnaRasi.englishName
        val lagnaLord = lagnaRasi.lord

        val rasi2 = RasiInfo.fromNumber(((lagnaRasi.number - 1 + 1) % 12) + 1)
        val rasi5 = RasiInfo.fromNumber(((lagnaRasi.number - 1 + 4) % 12) + 1)
        val rasi7 = RasiInfo.fromNumber(((lagnaRasi.number - 1 + 6) % 12) + 1)
        val rasi8 = RasiInfo.fromNumber(((lagnaRasi.number - 1 + 7) % 12) + 1)
        val rasi9 = RasiInfo.fromNumber(((lagnaRasi.number - 1 + 8) % 12) + 1)
        val rasi10 = RasiInfo.fromNumber(((lagnaRasi.number - 1 + 9) % 12) + 1)
        val rasi11 = RasiInfo.fromNumber(((lagnaRasi.number - 1 + 10) % 12) + 1)

        val secondLord = rasi2.lord
        val fifthLord = rasi5.lord
        val seventhLord = rasi7.lord
        val eighthLord = rasi8.lord
        val ninthLord = rasi9.lord
        val tenthLord = rasi10.lord
        val eleventhLord = rasi11.lord

        val lagnaLordRow = findPlanet(parsed, lagnaLord)
        val ninthLordRow = findPlanet(parsed, ninthLord)
        val tenthLordRow = findPlanet(parsed, tenthLord)
        val sunRow = parsed.grahas.firstOrNull { it.id == "sun" }
        val moonRow = parsed.grahas.firstOrNull { it.id == "moon" }
        val marsRow = parsed.grahas.firstOrNull { it.id == "mars" }
        val mercuryRow = parsed.grahas.firstOrNull { it.id == "mercury" }
        val jupiterRow = parsed.grahas.firstOrNull { it.id == "jupiter" }
        val venusRow = parsed.grahas.firstOrNull { it.id == "venus" }
        val saturnRow = parsed.grahas.firstOrNull { it.id == "saturn" }
        val rahuRow = parsed.grahas.firstOrNull { it.id == "rahu" }
        val ketuRow = parsed.grahas.firstOrNull { it.id == "ketu" }

        val kendraTrikona = setOf(1, 4, 5, 7, 9, 10)
        val upachaya = setOf(3, 6, 10, 11)

        val charaKarakas = shastra.jaiminiPoints.charaKarakas
        val atmakaraka = charaKarakas.firstOrNull()
        val amatyakaraka = charaKarakas.getOrNull(1)
        val darakaraka = charaKarakas.lastOrNull()

        return when (verse.chartRuleKey) {
            // 1. BHAVA KUTUHALA
            "BK_TANU_DHANA_SAHAJA" -> {
                val lHouse = lagnaLordRow?.house ?: 1
                val dRow = findPlanet(parsed, secondLord)
                val strong = lHouse in kendraTrikona
                BphsLiveChartApplication(
                    verdictSanskrit = "लग्नेशः $lagnaLord ($lHouse-भावे), धनेशः $secondLord (${dRow?.house ?: 2}-भावे) — ${if (strong) "तनु-धन-विक्रमभावानां शुभपुष्टिः" else "समबल-तनुधनभावः"}।",
                    verdictHindi = "भावकुतूहलम् निर्णय: आपके ${lagnaRasi.sanskritName} ($lagnaSign) लग्न का स्वामी $lagnaLord भाव $lHouse में और धनेश $secondLord भाव ${dRow?.house ?: 2} में है (${if (strong) "केन्द्र/त्रिकोण बल से उत्तम आत्मबल, संचित धन एवं पराक्रम" else "परिश्रम से आत्मबल एवं धन संचय"})।",
                    verdictEnglish = "Bhava Kutuhala Verdict: Ascendant lord $lagnaLord in H$lHouse & 2nd lord $secondLord in H${dRow?.house ?: 2} — ${if (strong) "strong Kendra/Trikona placement energizing vitality, speech, and self-made enterprise" else "steady self-effort builds vitality and family treasury"}.",
                    badgeLabel = "Lagna ${lagnaRasi.sanskritName} • Lord $lagnaLord H$lHouse"
                )
            }
            "BK_SUKHA_PUTRA_KALATRA" -> {
                val fifthRow = findPlanet(parsed, fifthLord)
                val seventhRow = findPlanet(parsed, seventhLord)
                BphsLiveChartApplication(
                    verdictSanskrit = "पञ्चमेशः $fifthLord (${fifthRow?.house ?: 5}-भावे), सप्तमेशः $seventhLord (${seventhRow?.house ?: 7}-भावे), गुरुः (${jupiterRow?.house ?: 1}-भावे)।",
                    verdictHindi = "भावकुतूहलम् निर्णय: पञ्चमेश $fifthLord भाव ${fifthRow?.house ?: 5} में, सप्तमेश $seventhLord भाव ${seventhRow?.house ?: 7} में तथा गुरु भाव ${jupiterRow?.house ?: 1} में स्थित होकर सुख, प्रज्ञा एवं दाम्पत्य को आलोकित करते हैं।",
                    verdictEnglish = "Bhava Kutuhala Verdict: 5th lord $fifthLord in H${fifthRow?.house ?: 5}, 7th lord $seventhLord in H${seventhRow?.house ?: 7}, and Jupiter in H${jupiterRow?.house ?: 1} govern domestic peace, intellect, and partnership harmony.",
                    badgeLabel = "5L $fifthLord H${fifthRow?.house ?: 5} • 7L $seventhLord H${seventhRow?.house ?: 7}"
                )
            }
            "BK_AYUS_DHARMA_KARMA_LABHA" -> {
                val nHouse = ninthLordRow?.house ?: 9
                val tHouse = tenthLordRow?.house ?: 10
                BphsLiveChartApplication(
                    verdictSanskrit = "भाग्येशः $ninthLord ($nHouse-भावे), कर्मेशः $tenthLord ($tHouse-भावे), लाभेशः $eleventhLord।",
                    verdictHindi = "भावकुतूहलम् निर्णय: भाग्येश $ninthLord (भाव $nHouse) और कर्मेश $tenthLord (भाव $tHouse) का विन्यास आयु, धर्म, उच्च कर्म और एकादश लाभ को पुष्ट करता है।",
                    verdictEnglish = "Bhava Kutuhala Verdict: 9th lord $ninthLord (H$nHouse) and 10th lord $tenthLord (H$tHouse) anchor fortune, righteous action, and sustained income with 11th lord $eleventhLord.",
                    badgeLabel = "9L $ninthLord H$nHouse • 10L $tenthLord H$tHouse"
                )
            }
            "BK_RAJAYOGA_GOCHARA" -> {
                val mSign = moonRow?.rasi?.sanskritName ?: lagnaRasi.sanskritName
                val jHouse = jupiterRow?.house ?: 1
                BphsLiveChartApplication(
                    verdictSanskrit = "चन्द्रराशिः $mSign, गुरुः $jHouse-भावे, कर्मेश-भाग्येशौ ($tenthLord-$ninthLord) राजयोगकारकौ।",
                    verdictHindi = "भावकुतूहलम् निर्णय: आपकी जन्म चन्द्रराशि $mSign है; गोचर एवं जन्मकुण्डली में गुरु (भाव $jHouse) तथा भाग्येश-कर्मेश ($ninthLord-$tenthLord) राजयोग एवं कार्यसिद्धि के मुख्य आधार हैं।",
                    verdictEnglish = "Bhava Kutuhala Verdict: Natal Moon in $mSign with Jupiter in H$jHouse and 9L-10L ($ninthLord-$tenthLord) axis governs Raja-Yoga activation and transit (Gochara) fructification.",
                    badgeLabel = "Moon $mSign • Jupiter H$jHouse"
                )
            }

            // 2. JAIMINI SUTRAS
            "JS_1_1_KARAKA_DRISHTI_ARGALA" -> {
                val akName = atmakaraka?.grahaName ?: lagnaLord
                val amkName = amatyakaraka?.grahaName ?: tenthLord
                val dkName = darakaraka?.grahaName ?: seventhLord
                BphsLiveChartApplication(
                    verdictSanskrit = "आत्मकारकः $akName (${atmakaraka?.navamsaName ?: lagnaRasi.sanskritName}), अमात्यकारकः $amkName, दाराकारकः $dkName — जैमिनिराशिदृष्टिः अर्गला च।",
                    verdictHindi = "जैमिनिसूत्र निर्णय: आपकी कुण्डली में आत्मकारक (AK) $akName, अमात्यकारक (AmK) $amkName तथा दाराकारक (DK) $dkName हैं। चर-स्थिर-द्विस्वभाव राशि दृष्टि एवं २/४/११ भावों की शुभ अर्गला सक्रिय है।",
                    verdictEnglish = "Jaimini Sutra 1.1 Verdict: Your Atmakaraka (AK) is $akName (Navamsa: ${atmakaraka?.navamsaName ?: lagnaRasi.sanskritName}), Amatyakaraka (AmK) is $amkName, and Darakaraka (DK) is $dkName, operating through Jaimini Rashi Drishti and 2nd/4th/11th house Argala.",
                    badgeLabel = "AK $akName • AmK $amkName • DK $dkName"
                )
            }
            "JS_1_2_KARAKAMSA" -> {
                val akName = atmakaraka?.grahaName ?: lagnaLord
                val akNavamsa = atmakaraka?.navamsaName ?: parsed.navamsaLagnaRasi.sanskritName
                BphsLiveChartApplication(
                    verdictSanskrit = "आत्मकारकः $akName (कारकांशः $akNavamsa) — स्वोपास्यदेवता-मोक्षज्ञानयोगाः।",
                    verdictHindi = "जैमिनिसूत्र (अ० १ पा० २) निर्णय: आत्मकारक $akName और कारकांश राशि $akNavamsa आपके आध्यात्मिक उत्कर्ष, इष्ट-साधना और विद्या-कौशल का निर्धारण करते हैं।",
                    verdictEnglish = "Jaimini Sutra 1.2 Verdict: Atmakaraka $akName in Karakamsha Rasi $akNavamsa anchors your Svamsha signature for spiritual calling, scholarly mastery, and inner vocation.",
                    badgeLabel = "Karakamsha: $akNavamsa (AK $akName)"
                )
            }
            "JS_1_3_4_ARUDHA_UPAPADA" -> {
                val alRasi = shastra.jaiminiPoints.arudhaLagna
                val ulRasi = shastra.jaiminiPoints.upapadaLagna
                BphsLiveChartApplication(
                    verdictSanskrit = "लग्नपदम् (आरूढलग्नं AL) ${alRasi.sanskritName}-राशौ, उपपदम् (UL) ${ulRasi.sanskritName}-राशौ।",
                    verdictHindi = "जैमिनिसूत्र (अ० १ पा० ३-४) निर्णय: आपका आरूढ लग्न (AL / पद लग्न) ${alRasi.sanskritName} (${alRasi.englishName}) राशि में तथा उपपद लग्न (UL) ${ulRasi.sanskritName} राशि में स्थित है, जो सामाजिक प्रतिष्ठा, आर्थिक छवि और दाम्पत्य को दर्शाते हैं।",
                    verdictEnglish = "Jaimini Sutra 1.3–4 Verdict: Your Arudha Lagna (AL) falls in ${alRasi.sanskritName} (${alRasi.englishName}) and Upapada Lagna (UL) in ${ulRasi.sanskritName}, governing public status, material rise, and spouse dharma.",
                    badgeLabel = "AL: ${alRasi.sanskritName} • UL: ${ulRasi.sanskritName}"
                )
            }
            "JS_2_AYUS_CHARA_DASHA" -> {
                val sHouse = saturnRow?.house ?: 8
                val lHouse = lagnaLordRow?.house ?: 1
                BphsLiveChartApplication(
                    verdictSanskrit = "कक्ष्यात्रय-आयुर्निर्णयः — लग्नेशः $lagnaLord ($lHouse-भावे), शनिः ($sHouse-भावे), चरदशाक्रमः ${lagnaRasi.sanskritName}-आदिः।",
                    verdictHindi = "जैमिनिसूत्र (द्वितीयाध्याय) निर्णय: लग्नेश $lagnaLord (भाव $lHouse) और शनि (भाव $sHouse) के युग्म-समन्वय से आयु-कक्ष्या का निर्धारण होता है तथा ${lagnaRasi.sanskritName} लग्न से जैमिनि चर दशा का राशि-क्रम संचालित होता है।",
                    verdictEnglish = "Jaimini Sutra Adhyaya 2 Verdict: Three-pair longevity synthesis evaluates Lagna lord $lagnaLord (H$lHouse) and Saturn (H$sHouse), while Jaimini Chara Dasha unfolds from ${lagnaRasi.sanskritName}.",
                    badgeLabel = "Chara Dasha Root: ${lagnaRasi.sanskritName}"
                )
            }

            // 3. LAGHU PARASHARI
            "LP_YOGAKARAKA_KENDRADHIPATYA" -> {
                val yogakarakaInfo = when (lagnaSign) {
                    "Taurus", "Libra" -> "शनि (Saturn) इस लग्न में परम योगकारक (केन्द्र + त्रिकोण स्वामी) है"
                    "Cancer", "Leo" -> "मङ्गल (Mars) इस लग्न में परम योगकारक (केन्द्र + त्रिकोण स्वामी) है"
                    "Capricorn", "Aquarius" -> "शुक्र (Venus) इस लग्न में परम योगकारक (केन्द्र + त्रिकोण स्वामी) है"
                    else -> "नवमेश $ninthLord और दशमेश $tenthLord का धर्म-कर्माधिपति सम्बन्ध प्रमुख योगकारक है"
                }
                BphsLiveChartApplication(
                    verdictSanskrit = "${lagnaRasi.sanskritName}-लग्ने भाग्येशः $ninthLord, कर्मेशः $tenthLord — लघुपाराशरी-योगकारकसिद्धान्तः।",
                    verdictHindi = "लघुपाराशरी निर्णय: ${lagnaRasi.sanskritName} ($lagnaSign) लग्न के लिए $yogakarakaInfo। त्रिकोणेश ($fifthLord, $ninthLord) सदैव शुभ फलदाता हैं।",
                    verdictEnglish = "Laghu Parashari Verdict: For ${lagnaRasi.sanskritName} ($lagnaSign) Ascendant, trine lords ($fifthLord, $ninthLord) are unconditionally auspicious while 9L $ninthLord + 10L $tenthLord drive primary Raja-Yoga.",
                    badgeLabel = "${lagnaRasi.sanskritName} • 9L $ninthLord + 10L $tenthLord"
                )
            }
            "LP_RAHU_KETU_MARAKA" -> {
                val rSign = rahuRow?.rasi?.sanskritName ?: lagnaRasi.sanskritName
                val kSign = ketuRow?.rasi?.sanskritName ?: lagnaRasi.sanskritName
                val rDisp = rahuRow?.rasi?.lord ?: lagnaLord
                val kDisp = ketuRow?.rasi?.lord ?: seventhLord
                BphsLiveChartApplication(
                    verdictSanskrit = "राहुः $rSign-राशौ (राशीशः $rDisp), केतुः $kSign-राशौ (राशीशः $kDisp), द्वितीयासप्तमेशौ $secondLord-$seventhLord।",
                    verdictHindi = "लघुपाराशरी निर्णय: राहु $rSign राशि (भाव ${rahuRow?.house ?: 1}) में अपने राशीश $rDisp के अनुसार तथा केतु $kSign राशि (भाव ${ketuRow?.house ?: 7}) में अपने राशीश $kDisp के अनुसार फल देंगे। इस लग्न के द्वितीयेश $secondLord और सप्तमेश $seventhLord हैं।",
                    verdictEnglish = "Laghu Parashari Verdict: Rahu in $rSign (H${rahuRow?.house ?: 1}) acts through dispositor $rDisp and Ketu in $kSign (H${ketuRow?.house ?: 7}) through dispositor $kDisp; 2nd/7th lords are $secondLord & $seventhLord.",
                    badgeLabel = "Rahu→$rDisp • Ketu→$kDisp"
                )
            }
            "LP_DASHA_LAGNA_MATRIX" -> {
                val nHouse = ninthLordRow?.house ?: 9
                val tHouse = tenthLordRow?.house ?: 10
                val activeMaha = parsed.dashas.firstOrNull { it.isCurrent } ?: parsed.dashas.firstOrNull()
                BphsLiveChartApplication(
                    verdictSanskrit = "उडुदायप्रदीप-दशाफलम् — भाग्येशः $ninthLord ($nHouse-भावे), कर्मेशः $tenthLord ($tHouse-भावे), वर्तमानदशा ${activeMaha?.lord ?: lagnaLord}।",
                    verdictHindi = "लघुपाराशरी (उडुदायप्रदीप) निर्णय: आपकी कुण्डली में भाग्येश $ninthLord (भाव $nHouse) और कर्मेश $tenthLord (भाव $tHouse) की महादशा-अन्तर्दशा सर्वाधिक राजयोगकारक है (वर्तमान महादशा: ${activeMaha?.lord ?: lagnaLord})।",
                    verdictEnglish = "Laghu Parashari Dasha Verdict: Mutual periods of 9th lord $ninthLord (H$nHouse) and 10th lord $tenthLord (H$tHouse) deliver peak Raja-Yoga fructification (Active MD: ${activeMaha?.lord ?: lagnaLord}).",
                    badgeLabel = "9L $ninthLord ↔ 10L $tenthLord"
                )
            }

            // 4. LAGHU JATAKA
            "LJ_PRADESHA_AYUS" -> {
                val jHouse = jupiterRow?.house ?: 1
                val vHouse = venusRow?.house ?: 1
                val mHouse = mercuryRow?.house ?: 1
                val beneficInKendra = listOf(jHouse, vHouse, mHouse).any { it in setOf(1, 4, 7, 10) }
                BphsLiveChartApplication(
                    verdictSanskrit = "लघुजातक-आयुर्बलम् — गुरुः ($jHouse-भावे), शुक्रः ($vHouse-भावे), बुधः ($mHouse-भावे) — ${if (beneficInKendra) "केन्द्रस्थशुभैरिष्टसिद्धिः" else "स्वबलपुष्टिरक्षा"}।",
                    verdictHindi = "लघुजातकम् (वराहमिहिर) निर्णय: गुरु (भाव $jHouse), शुक्र (भाव $vHouse) एवं बुध (भाव $mHouse) की स्थिति ${if (beneficInKendra) "केन्द्र में होने से प्रबल अरिष्ट-भङ्ग कवच और दीर्घायु प्रदान करती है" else "कुण्डली के भावबल और जीवन-ऊर्जा को सन्तुलित रखती है"}।",
                    verdictEnglish = "Laghu Jataka Verdict: With Jupiter (H$jHouse), Venus (H$vHouse), and Mercury (H$mHouse), ${if (beneficInKendra) "benefic angular presence forms Varahamihira's protective shield for vitality and longevity" else "planetary dignity sustains steady vitality"}.",
                    badgeLabel = if (beneficInKendra) "Kendra Benefic Shield" else "Steady Vitality"
                )
            }
            "LJ_ASHTAKAVARGA_KARMA_YOGA" -> {
                val tHouse = tenthLordRow?.house ?: 10
                val sunHouse = sunRow?.house ?: 1
                val moonHouse = moonRow?.house ?: 1
                BphsLiveChartApplication(
                    verdictSanskrit = "दशमेशः $tenthLord ($tHouse-भावे), सूर्यः ($sunHouse-भावे), चन्द्रः ($moonHouse-भावे) — कर्मयोगाष्टकवर्गबलम्।",
                    verdictHindi = "लघुजातकम् निर्णय: दशमेश $tenthLord (भाव $tHouse), सूर्य (भाव $sunHouse) एवं चन्द्रमा (भाव $moonHouse) की स्थिति से जातक की आजीविका, अष्टकवर्ग शुभ-बिन्दु और राजयोग का उत्कर्ष सिद्ध होता है।",
                    verdictEnglish = "Laghu Jataka Verdict: 10th lord $tenthLord in H$tHouse alongside Sun (H$sunHouse) and Moon (H$moonHouse) shapes livelihood acquisition and Ashtakavarga transit strength.",
                    badgeLabel = "10L $tenthLord H$tHouse • Sun H$sunHouse"
                )
            }

            // 5. VRIDDHA YAVANA JATAKA VOL 2
            "VYJ_40_46_YUTIS" -> {
                val houseGroups = parsed.grahas.groupBy { it.house }.filter { it.value.size >= 2 }
                val yutiDesc = if (houseGroups.isEmpty()) {
                    "Distinct single-planet house placements"
                } else {
                    houseGroups.entries.joinToString("; ") { (h, list) ->
                        "H$h (${list.joinToString("+") { it.name }})"
                    }
                }
                BphsLiveChartApplication(
                    verdictSanskrit = "मीनराज-वृद्धयवनजातकम् (अ० ४०-४६) — ग्रहसंयोगविमर्शः ($yutiDesc)।",
                    verdictHindi = "वृद्धयवनजातकम् (मीनराज अ० ४०-४६) निर्णय: आपकी कुण्डली में ग्रह-युति विन्यास: $yutiDesc। मीनराज के अनुसार शुभ व केन्द्र-त्रिकोण स्वामियों का संयोग मेधा और ऐश्वर्य बढ़ाता है।",
                    verdictEnglish = "Vriddha Yavana Jataka (Ch. 40–46) Verdict: Planetary conjunction pattern in your chart: $yutiDesc.",
                    badgeLabel = "${houseGroups.size} Active Yuti House(s)"
                )
            }
            "VYJ_47_55_RAJAYOGA" -> {
                val kendraPlanets = parsed.grahas.filter { it.house in setOf(1, 4, 7, 10) }.map { it.name }
                BphsLiveChartApplication(
                    verdictSanskrit = "मीनराज-राजयोगाध्यायः (अ० ४७-५५) — केन्द्रस्थाः ग्रहाः (${kendraPlanets.joinToString(", ").ifBlank { lagnaLord }})।",
                    verdictHindi = "वृद्धयवनजातकम् (अ० ४७-५५) निर्णय: केन्द्र भावों (१, ४, ७, १०) में स्थित ग्रह [${kendraPlanets.joinToString(", ").ifBlank { lagnaLord }}] मीनराज के अनुसार प्रशासनिक क्षमता, नेतृत्व और लक्ष्मी-प्राप्ति के स्तम्भ हैं।",
                    verdictEnglish = "Vriddha Yavana Jataka (Ch. 47–55) Verdict: Planets occupying Kendras [${kendraPlanets.joinToString(", ").ifBlank { lagnaLord }}] anchor Minaraja's royal and leadership combinations.",
                    badgeLabel = "Kendra Grahas: ${kendraPlanets.size}"
                )
            }
            "VYJ_56_71_STRI_KARMA" -> {
                val tenthPlanets = parsed.grahas.filter { it.house == 10 }.map { it.name }
                val tRasi = tenthLordRow?.rasi?.sanskritName ?: rasi10.sanskritName
                BphsLiveChartApplication(
                    verdictSanskrit = "मीनराज-कर्माजीविकाध्यायः (अ० ५६-७१) — दशमेशः $tenthLord ($tRasi), दशमस्थाः [${tenthPlanets.joinToString(", ").ifBlank { "दशमेशदृष्टिः" }}]।",
                    verdictHindi = "वृद्धयवनजातकम् (अ० ५६-७१) निर्णय: दशमेश $tenthLord ($tRasi, भाव ${tenthLordRow?.house ?: 10}) आपके व्यवसाय, सदाचार और सामाजिक यश की दिशा निर्धारित करता है।",
                    verdictEnglish = "Vriddha Yavana Jataka (Ch. 56–71) Verdict: 10th lord $tenthLord in $tRasi (H${tenthLordRow?.house ?: 10}) defines career specialization and ethical legacy.",
                    badgeLabel = "10L $tenthLord ($tRasi)"
                )
            }

            // 6. JATAKABHARANA
            "JB_SAMVATSARA_PANCHANGA" -> {
                val sunSign = sunRow?.rasi?.sanskritName ?: lagnaRasi.sanskritName
                val moonSign = moonRow?.rasi?.sanskritName ?: lagnaRasi.sanskritName
                val moonNak = parsed.panchanga.nakshatra
                BphsLiveChartApplication(
                    verdictSanskrit = "जातकाभरण-पञ्चाङ्गफलम् — सूर्यः $sunSign-राशौ, चन्द्रः $moonSign-राशौ ($moonNak-नक्षत्रे, वारः ${parsed.panchanga.vara})।",
                    verdictHindi = "जातकाभरणम् (ढुण्ढिराज) निर्णय: सूर्य $sunSign राशि में तथा चन्द्रमा $moonSign राशि ($moonNak नक्षत्र, ${parsed.panchanga.vara}) में स्थित होकर आपके जन्म-संवत्सर, ऋतु और पञ्चाङ्ग बल को आलोकित कर रहे हैं।",
                    verdictEnglish = "Jatakabharana Verdict: Natal Sun in $sunSign and Moon in $moonSign ($moonNak Nakshatra, ${parsed.panchanga.vara}) establish your seasonal, solar, and lunar Panchanga foundation.",
                    badgeLabel = "Sun $sunSign • Star $moonNak"
                )
            }
            "JB_BHAVA_ARISHTA_RAJAYOGA" -> {
                val lHouse = lagnaLordRow?.house ?: 1
                val tHouse = tenthLordRow?.house ?: 10
                val nHouse = ninthLordRow?.house ?: 9
                BphsLiveChartApplication(
                    verdictSanskrit = "जातकाभरण-राजयोगः — लग्नेशः $lagnaLord ($lHouse), कर्मेशः $tenthLord ($tHouse), भाग्येशः $ninthLord ($nHouse)।",
                    verdictHindi = "जातकाभरणम् निर्णय: लग्नेश $lagnaLord (भाव $lHouse), कर्मेश $tenthLord (भाव $tHouse) और भाग्येश $ninthLord (भाव $nHouse) का समन्वय ढुण्ढिराज-सम्मत अरिष्ट-भङ्ग एवं राजयोग का निर्माण करता है।",
                    verdictEnglish = "Jatakabharana Verdict: The alignment of 1L $lagnaLord (H$lHouse), 10L $tenthLord (H$tHouse), and 9L $ninthLord (H$nHouse) forms Dhundhiraja's protective and royal yoga matrix.",
                    badgeLabel = "1L H$lHouse • 9L H$nHouse • 10L H$tHouse"
                )
            }
            "JB_AYURDAYA_DASHA" -> {
                val dignified = parsed.grahas.filter { it.house in kendraTrikona }.map { it.name }
                BphsLiveChartApplication(
                    verdictSanskrit = "जातकाभरण-दशाफलम् — केन्द्रत्रिकोणस्थाः ग्रहाः [${dignified.joinToString(", ").ifBlank { lagnaLord }}] स्वदशायां शुभफलदाः।",
                    verdictHindi = "जातकाभरणम् दशा निर्णय: केन्द्र एवं त्रिकोण में स्थित ग्रह [${dignified.joinToString(", ").ifBlank { lagnaLord }}] अपनी महादशा और अन्तर्दशा में विशेष धन-धान्य, स्वास्थ्य और यश प्रदान करते हैं।",
                    verdictEnglish = "Jatakabharana Dasha Verdict: Planets placed in Kendras/Trikonas [${dignified.joinToString(", ").ifBlank { lagnaLord }}] deliver peak prosperity and recognition during their Mahadasha/Antardasha.",
                    badgeLabel = "${dignified.size} Kendra/Trikona Dasha Lords"
                )
            }

            // 7. JATAKA ALANKARA
            "JA_SANJNA_BHAVA" -> {
                val lHouse = lagnaLordRow?.house ?: 1
                val dRow = findPlanet(parsed, secondLord)
                BphsLiveChartApplication(
                    verdictSanskrit = "जातकालङ्कार-भावसूत्रम् — लग्नेशः $lagnaLord ($lHouse-भावे), धनेशः $secondLord (${dRow?.house ?: 2}-भावे)।",
                    verdictHindi = "जातकालङ्कार (गणेश दैवज्ञ) निर्णय: लग्नेश $lagnaLord भाव $lHouse में और धनेश $secondLord भाव ${dRow?.house ?: 2} में स्थित होकर जातक के पाण्डित्य, कुलीनता और कोष-बल को अलङ्कृत करते हैं।",
                    verdictEnglish = "Jataka Alankara Verdict: Lagna lord $lagnaLord in H$lHouse and 2nd lord $secondLord in H${dRow?.house ?: 2} adorn the chart with scholarship, dignity, and financial resilience.",
                    badgeLabel = "1L $lagnaLord H$lHouse • 2L $secondLord H${dRow?.house ?: 2}"
                )
            }
            "JA_RAJAYOGA_VISHAKANYA" -> {
                val jHouse = jupiterRow?.house ?: 1
                val vHouse = venusRow?.house ?: 1
                val sHouse = saturnRow?.house ?: 1
                BphsLiveChartApplication(
                    verdictSanskrit = "जातकालङ्कार-योगभङ्गः — गुरुः ($jHouse-भावे), शुक्रः ($vHouse-भावे), शनिः ($sHouse-भावे)।",
                    verdictHindi = "जातकालङ्कार निर्णय: गुरु (भाव $jHouse), शुक्र (भाव $vHouse) एवं शनि (भाव $sHouse) की स्थिति से कुण्डली के वैवाहिक एवं अरिष्ट दोषों का परिहार होकर राजयोग-तुल्य सुख प्राप्त होता है।",
                    verdictEnglish = "Jataka Alankara Verdict: Jupiter (H$jHouse), Venus (H$vHouse), and Saturn (H$sHouse) neutralize afflictions and fortify royal and marital harmony.",
                    badgeLabel = "Guru H$jHouse • Shukra H$vHouse • Shani H$sHouse"
                )
            }
            "JA_AYUS_VANSHA" -> {
                val eRow = findPlanet(parsed, eighthLord)
                BphsLiveChartApplication(
                    verdictSanskrit = "आयुःस्तम्भचतुष्टयम् — लग्नेशः $lagnaLord, अष्टमेशः $eighthLord (H${eRow?.house ?: 8}), दशमेशः $tenthLord, शनिः (H${saturnRow?.house ?: 8})।",
                    verdictHindi = "जातकालङ्कार आयुर्दाय निर्णय: आयु के चार स्तम्भ—लग्नेश $lagnaLord (भाव ${lagnaLordRow?.house ?: 1}), अष्टमेश $eighthLord (भाव ${eRow?.house ?: 8}), दशमेश $tenthLord (भाव ${tenthLordRow?.house ?: 10}) और शनि (भाव ${saturnRow?.house ?: 8})—आपकी जीवन-ऊर्जा एवं वंश-कीर्ति के आधार हैं।",
                    verdictEnglish = "Jataka Alankara Four Pillars of Longevity: 1L $lagnaLord (H${lagnaLordRow?.house ?: 1}), 8L $eighthLord (H${eRow?.house ?: 8}), 10L $tenthLord (H${tenthLordRow?.house ?: 10}), and Saturn (H${saturnRow?.house ?: 8}).",
                    badgeLabel = "4 Longevity Pillars Active"
                )
            }

            // 8. CHAMATKARA CHINTAMANI
            "CC_SURYA_CHANDRA_BHAUMA" -> {
                val sH = sunRow?.house ?: 1
                val cH = moonRow?.house ?: 1
                val mH = marsRow?.house ?: 1
                BphsLiveChartApplication(
                    verdictSanskrit = "चमत्कारचिन्तामणिः — सूर्यः $sH-भावे, चन्द्रः $cH-भावे, भौमः $mH-भावे।",
                    verdictHindi = "चमत्कारचिन्तामणि (नारायणभट्ट) निर्णय: आपकी कुण्डली में सूर्य भाव $sH में (तेज एवं आत्मगौरव), चन्द्रमा भाव $cH में (मनोबल एवं सौम्यता) तथा मङ्गल भाव $mH में (साहस एवं कार्य-ऊर्जा) स्थित होकर अपना जीवन्त फल दे रहे हैं।",
                    verdictEnglish = "Chamatkara Chintamani Verdict: In your chart, Sun occupies H$sH (authority & vitality), Moon occupies H$cH (empathy & public grace), and Mars occupies H$mH (courage & executive drive).",
                    badgeLabel = "Sun H$sH • Moon H$cH • Mars H$mH"
                )
            }
            "CC_BUDHA_GURU" -> {
                val bH = mercuryRow?.house ?: 1
                val gH = jupiterRow?.house ?: 1
                BphsLiveChartApplication(
                    verdictSanskrit = "चमत्कारचिन्तामणिः — बुधः $bH-भावे (${mercuryRow?.rasi?.sanskritName ?: ""}), बृहस्पतिः $gH-भावे (${jupiterRow?.rasi?.sanskritName ?: ""})।",
                    verdictHindi = "चमत्कारचिन्तामणि निर्णय: आपकी कुण्डली में बुध भाव $bH में (बौद्धिक कौशल, वाणी व नीति) तथा देवगुरु बृहस्पति भाव $gH में (प्रज्ञा, धर्म एवं सौभाग्य) का चमत्कारी फल प्रदान कर रहे हैं।",
                    verdictEnglish = "Chamatkara Chintamani Verdict: Mercury in H$bH (${mercuryRow?.rasi?.sanskritName ?: ""}) energizes analytical eloquence and skill, while Jupiter in H$gH (${jupiterRow?.rasi?.sanskritName ?: ""}) bestows wisdom and protective grace.",
                    badgeLabel = "Mercury H$bH • Jupiter H$gH"
                )
            }
            "CC_SHUKRA_SHANI" -> {
                val vH = venusRow?.house ?: 1
                val sH = saturnRow?.house ?: 1
                BphsLiveChartApplication(
                    verdictSanskrit = "चमत्कारचिन्तामणिः — शुक्रः $vH-भावे (${venusRow?.rasi?.sanskritName ?: ""}), शनिः $sH-भावे (${saturnRow?.rasi?.sanskritName ?: ""})।",
                    verdictHindi = "चमत्कारचिन्तामणि निर्णय: शुक्र भाव $vH में कला, सौन्दर्य एवं सुख-वैभव का तथा शनि भाव $sH में ${if (sH in upachaya) "उपचय बल से प्रबल कर्मसिद्धि एवं शत्रुजय का" else "धैर्य, अनुशासन एवं दीर्घकालिक स्थिरता का"} निर्माण करता है।",
                    verdictEnglish = "Chamatkara Chintamani Verdict: Venus in H$vH governs aesthetic refinement and comfort, while Saturn in H$sH confers ${if (sH in upachaya) "potent Upachaya victory and career mastery" else "enduring discipline and perseverance"}.",
                    badgeLabel = "Venus H$vH • Saturn H$sH"
                )
            }
            "CC_RAHU_KETU" -> {
                val rH = rahuRow?.house ?: 1
                val kH = ketuRow?.house ?: 7
                BphsLiveChartApplication(
                    verdictSanskrit = "चमत्कारचिन्तामणिः — राहुः $rH-भावे (${rahuRow?.rasi?.sanskritName ?: ""}), केतुः $kH-भावे (${ketuRow?.rasi?.sanskritName ?: ""})।",
                    verdictHindi = "चमत्कारचिन्तामणि निर्णय: राहु भाव $rH में ${if (rH in upachaya) "उपचय स्थान में होने से साहस और आकस्मिक उन्नति" else "असाधारण महत्त्वाकांक्षा और नवीन शोध"} तथा केतु भाव $kH में सूक्ष्म अन्तर्दृष्टि एवं आध्यात्मिक बोध प्रदान करता है।",
                    verdictEnglish = "Chamatkara Chintamani Verdict: Rahu in H$rH (${rahuRow?.rasi?.sanskritName ?: ""}) drives ${if (rH in upachaya) "powerful Upachaya ambition and breakthroughs" else "unconventional strategy"}, while Ketu in H$kH (${ketuRow?.rasi?.sanskritName ?: ""}) sharpens intuitive detachment.",
                    badgeLabel = "Rahu H$rH • Ketu H$kH"
                )
            }

            // 9. BHRIGU SUTRAM
            "BS_SURYA_CHANDRA_MANGALA" -> {
                val sH = sunRow?.house ?: 1
                val cH = moonRow?.house ?: 1
                val mH = marsRow?.house ?: 1
                BphsLiveChartApplication(
                    verdictSanskrit = "भृगुसूत्र-भाग्योदयवर्षाणि — सूर्यः (H$sH, २२-वर्षे), चन्द्रः (H$cH, २४-वर्षे), भौमः (H$mH, २८-वर्षे)।",
                    verdictHindi = "भृगुसूत्रम् निर्णय: सूर्य भाव $sH में (२२वें वर्ष में आत्मोन्नति), चन्द्रमा भाव $cH में (२४वें वर्ष में मानसिक व गृह-वाहन सुख) तथा मङ्गल भाव $mH में (२८वें वर्ष में भूमि व पराक्रम सिद्धि) भृगु-भाग्योदय चक्र को सक्रिय करते हैं।",
                    verdictEnglish = "Bhrigu Sutram Activation Verdict: Sun in H$sH (22nd year milestone), Moon in H$cH (24th year milestone), and Mars in H$mH (28th year milestone) mark key Bhrigu progression years.",
                    badgeLabel = "Bhrigu Ages: 22 • 24 • 28"
                )
            }
            "BS_BUDHA_GURU" -> {
                val bH = mercuryRow?.house ?: 1
                val gH = jupiterRow?.house ?: 1
                BphsLiveChartApplication(
                    verdictSanskrit = "भृगुसूत्र-भाग्योदयः — गुरुः (H$gH, १६/३२-वर्षे), बुधः (H$bH, ३२-वर्षे)।",
                    verdictHindi = "भृगुसूत्रम् निर्णय: बृहस्पति भाव $gH में १६वें और ३२वें वर्ष में तथा बुध भाव $bH में ३२वें वर्ष में विद्या, व्यापार और प्रतिष्ठा का विशेष भाग्योदय प्रदान करते हैं।",
                    verdictEnglish = "Bhrigu Sutram Activation Verdict: Jupiter in H$gH (16th & 32nd years) and Mercury in H$bH (32nd year) trigger intellectual, commercial, and dharmic rise.",
                    badgeLabel = "Bhrigu Ages: 16 • 32 (Guru/Budha)"
                )
            }
            "BS_SHUKRA_SHANI" -> {
                val vH = venusRow?.house ?: 1
                val sH = saturnRow?.house ?: 1
                BphsLiveChartApplication(
                    verdictSanskrit = "भृगुसूत्र-भाग्योदयः — शुक्रः (H$vH, २५-वर्षे), शनिः (H$sH, ३६/४२-वर्षे)।",
                    verdictHindi = "भृगुसूत्रम् निर्णय: शुक्र भाव $vH में २५वें वर्ष में लक्ष्मी एवं दाम्पत्य-वैभव तथा शनि भाव $sH में ३६वें और ४२वें वर्ष में स्थायी कर्म-सिद्धि एवं पदोन्नति प्रदान करते हैं।",
                    verdictEnglish = "Bhrigu Sutram Activation Verdict: Venus in H$vH activates wealth and marital fortune in the 25th year, while Saturn in H$sH consolidates enduring authority in the 36th & 42nd years.",
                    badgeLabel = "Bhrigu Ages: 25 (Shukra) • 36 (Shani)"
                )
            }
            "BS_RAHU_KETU_AGES" -> {
                val rH = rahuRow?.house ?: 1
                val kH = ketuRow?.house ?: 7
                BphsLiveChartApplication(
                    verdictSanskrit = "भृगुसूत्र-भाग्योदयः — राहुः (H$rH, ४२-वर्षे), केतुः (H$kH, ४५-४८-वर्षे)।",
                    verdictHindi = "भृगुसूत्रम् निर्णय: राहु भाव $rH में ४२वें वर्ष में आकस्मिक उत्कर्ष तथा केतु भाव $kH में ४५वें से ४८वें वर्ष के मध्य आध्यात्मिक बोध और विशेष सम्मान प्रदान करते हैं।",
                    verdictEnglish = "Bhrigu Sutram Activation Verdict: Rahu in H$rH triggers sudden elevation in the 42nd year, while Ketu in H$kH awakens spiritual and scholarly culmination in the 45th–48th years.",
                    badgeLabel = "Bhrigu Ages: 42 (Rahu) • 48 (Ketu)"
                )
            }

            // 10. MANASAGARI
            "MS_JANMA_BHAVESHA" -> {
                val lHouse = lagnaLordRow?.house ?: 1
                val dHouse = findPlanet(parsed, secondLord)?.house ?: 2
                val eHouse = findPlanet(parsed, eleventhLord)?.house ?: 11
                BphsLiveChartApplication(
                    verdictSanskrit = "मानसागरी-भावेशचक्रम् — लग्नेशः $lagnaLord (H$lHouse), धनेशः $secondLord (H$dHouse), लाभेशः $eleventhLord (H$eHouse)।",
                    verdictHindi = "मानसागरी निर्णय: लग्नेश $lagnaLord भाव $lHouse में, धनेश $secondLord भाव $dHouse में तथा लाभेश $eleventhLord भाव $eHouse में स्थित होकर आपके जन्म-प्रकरण एवं धन-लाभ चक्र को संचालित कर रहे हैं।",
                    verdictEnglish = "Manasagari Bhavesha Verdict: 1st lord $lagnaLord (H$lHouse), 2nd lord $secondLord (H$dHouse), and 11th lord $eleventhLord (H$eHouse) structure your natal wealth and house-lord matrix.",
                    badgeLabel = "1L H$lHouse • 2L H$dHouse • 11L H$eHouse"
                )
            }
            "MS_RAJAYOGA_STRI" -> {
                val nHouse = ninthLordRow?.house ?: 9
                val tHouse = tenthLordRow?.house ?: 10
                val kendraBenefics = listOfNotNull(jupiterRow, venusRow, mercuryRow, moonRow)
                    .filter { it.house in setOf(1, 4, 7, 10) }
                    .map { it.name }
                BphsLiveChartApplication(
                    verdictSanskrit = "मानसागरी-राजयोगः — भाग्येश-कर्मेशौ ($ninthLord H$nHouse, $tenthLord H$tHouse), केन्द्रशुभाः [${kendraBenefics.joinToString(", ").ifBlank { lagnaLord }}]।",
                    verdictHindi = "मानसागरी राजयोग निर्णय: नवमेश $ninthLord (भाव $nHouse) और दशमेश $tenthLord (भाव $tHouse) तथा केन्द्रस्थ शुभ ग्रह [${kendraBenefics.joinToString(", ").ifBlank { lagnaLord }}] मानसागरी-सम्मत राजयोग और कुल-प्रतिष्ठा प्रदान करते हैं।",
                    verdictEnglish = "Manasagari Raja-Yoga Verdict: 9L $ninthLord (H$nHouse), 10L $tenthLord (H$tHouse), and angular benefics [${kendraBenefics.joinToString(", ").ifBlank { lagnaLord }}] confer prestige and leadership.",
                    badgeLabel = "9L $ninthLord • 10L $tenthLord"
                )
            }
            "MS_VIMSHOTTARI_YOGINI_DASHA" -> {
                val moonNak = parsed.panchanga.nakshatra
                val activeMaha = parsed.dashas.firstOrNull { it.isCurrent } ?: parsed.dashas.firstOrNull()
                BphsLiveChartApplication(
                    verdictSanskrit = "मानसागरी-दशासमन्वयः — जन्मनक्षत्रम् $moonNak, विंशोत्तरीदशा ${activeMaha?.lord ?: lagnaLord}, अष्टयोगिनीदशाचक्रम्।",
                    verdictHindi = "मानसागरी दशा निर्णय: आपके जन्मनक्षत्र ($moonNak) से संचालित विंशोत्तरी महादशा (${activeMaha?.lord ?: lagnaLord}) तथा मङ्गला-धन्या-भद्रिका-सिद्धा आदि अष्ट-योगिनी दशाओं का समन्वय जीवन के सटीक फलादेश की कुञ्जी है।",
                    verdictEnglish = "Manasagari Dasha Synthesis: Anchored in natal Nakshatra $moonNak (active MD: ${activeMaha?.lord ?: lagnaLord}), the synchronization of Vimshottari Mahadasha and the 36-year Eight Yogini Dasha cycle governs event timing.",
                    badgeLabel = "Star $moonNak • MD ${activeMaha?.lord ?: lagnaLord}"
                )
            }

            // 11. MUHURAT CHINTAMANI
            "MC_SHUBHASHUBHA_NAKSHATRA" -> {
                val p = parsed.panchanga
                val moonRasi = moonRow?.rasi?.sanskritName ?: lagnaRasi.sanskritName
                BphsLiveChartApplication(
                    verdictSanskrit = "मुहूर्तचिन्तामणि-पञ्चाङ्गशुद्धिः — तिथिः ${p.tithi}, वारः ${p.vara}, नक्षत्रम् ${p.nakshatra}, योगः ${p.yoga}, करणम् ${p.karana} (जन्मराशिः $moonRasi)।",
                    verdictHindi = "मुहूर्तचिन्तामणि निर्णय: आपका जन्म पञ्चाङ्ग (${p.tithi}, ${p.vara}, ${p.nakshatra} नक्षत्र, ${p.yoga} योग, ${p.karana} करण) एवं चन्द्रराशि $moonRasi आपके ताराबल (२/४/६/८/९) और चन्द्रबल (१/३/६/७/१०/११) का आधार है।",
                    verdictEnglish = "Muhurta Chintamani Verdict: Your natal 5-limb Panchanga (${p.tithi}, ${p.vara}, ${p.nakshatra}, ${p.yoga}, ${p.karana}) and Moon sign $moonRasi anchor your personal Tarabala and Chandrabala electional filter.",
                    badgeLabel = "${p.nakshatra} • $moonRasi"
                )
            }
            "MC_SAMSKARA_VIVAHA" -> {
                val jH = jupiterRow?.house ?: 1
                val vH = venusRow?.house ?: 1
                val mH = marsRow?.house ?: 1
                BphsLiveChartApplication(
                    verdictSanskrit = "संस्कार-विवाहबलम् — गुरुः $jH-भावे (${jupiterRow?.rasi?.sanskritName ?: ""}), शुक्रः $vH-भावे (${venusRow?.rasi?.sanskritName ?: ""}), भौमः $mH-भावे।",
                    verdictHindi = "मुहूर्तचिन्तामणि संस्कार/विवाह निर्णय: आपकी कुण्डली में गुरु भाव $jH में, शुक्र भाव $vH में तथा मङ्गल भाव $mH में स्थित है; शुभ संस्कारों हेतु गुरु-शुक्र का उदय और सप्तम/अष्टम शुद्धि अनिवार्य है।",
                    verdictEnglish = "Muhurta Chintamani Samskara/Vivaha Verdict: With natal Jupiter in H$jH, Venus in H$vH, and Mars in H$mH, auspicious rites require heliacally visible Jupiter/Venus and unblemished 7th/8th houses.",
                    badgeLabel = "Guru H$jH • Shukra H$vH"
                )
            }
            "MC_YATRA_DIRECTION" -> {
                val vara = parsed.panchanga.vara
                val shoolaDir = when {
                    vara.contains("Sun", true) || vara.contains("Fri", true) -> "West (पश्चिम दिशाशूल)"
                    vara.contains("Mon", true) || vara.contains("Sat", true) -> "East (पूर्व दिशाशूल)"
                    vara.contains("Thu", true) -> "South (दक्षिण दिशाशूल)"
                    else -> "North (उत्तर दिशाशूल)"
                }
                BphsLiveChartApplication(
                    verdictSanskrit = "यात्राप्रकरणम् — जन्मवारः $vara ($shoolaDir), चन्द्रराशिः ${moonRow?.rasi?.sanskritName ?: lagnaRasi.sanskritName}।",
                    verdictHindi = "मुहूर्तचिन्तामणि यात्रा निर्णय: आपके जन्मवार $vara के अनुसार $shoolaDir वर्जित है; यात्रा में सम्मुख या दक्षिण-पार्श्व चन्द्रमा और केन्द्रस्थ शुभ ग्रह सर्वार्थसिद्धि देते हैं।",
                    verdictEnglish = "Muhurta Chintamani Travel Verdict: For weekday $vara, Dishashoola is $shoolaDir; traveling with a facing or right-hand Moon and angular benefics ensures safe, victorious journeys.",
                    badgeLabel = "$vara • $shoolaDir"
                )
            }
            "MC_VASTU_GRIHAPRAVESHA" -> {
                val fourthSign = RasiInfo.fromNumber(((lagnaRasi.number - 1 + 3) % 12) + 1)
                val fourthLord = fourthSign.lord
                val fRow = findPlanet(parsed, fourthLord)
                BphsLiveChartApplication(
                    verdictSanskrit = "वास्तु-गृहप्रवेशबलम् — चतुर्थेशः $fourthLord (H${fRow?.house ?: 4}), गुरुः (H${jupiterRow?.house ?: 1}), शुक्रः (H${venusRow?.house ?: 1})।",
                    verdictHindi = "मुहूर्तचिन्तामणि वास्तु निर्णय: चतुर्थ भाव (${fourthSign.sanskritName}) का स्वामी $fourthLord भाव ${fRow?.house ?: 4} में है; गृहप्रवेश हेतु स्थिर लग्न, शुक्ल पक्ष और अष्टम शुद्धि आपके लिए सर्वाधिक शुभ फलदायी है।",
                    verdictEnglish = "Muhurta Chintamani Vastu Verdict: 4th house (${fourthSign.sanskritName}) lord $fourthLord is in H${fRow?.house ?: 4}; Fixed Ascendants in Shukla Paksha with an unblemished 8th house maximize domestic prosperity.",
                    badgeLabel = "4L $fourthLord H${fRow?.house ?: 4} • Vastu"
                )
            }

            // 12. MUHURAT GANAPATI
            "MG_PANCHANGA_LAGNA_BALA" -> {
                val kendraBenefics = listOfNotNull(jupiterRow, venusRow, mercuryRow, moonRow)
                    .filter { it.house in kendraTrikona }
                    .map { "${it.name}(H${it.house})" }
                BphsLiveChartApplication(
                    verdictSanskrit = "मुहूर्तगणपति-लग्नबलम् — लग्नम् ${lagnaRasi.sanskritName}, केन्द्रत्रिकोणशुभाः [${kendraBenefics.joinToString(", ").ifBlank { lagnaLord }}]।",
                    verdictHindi = "मुहूर्तगणपति निर्णय: गणपति दैवज्ञ के सूत्रानुसार लग्न (${lagnaRasi.sanskritName}) एवं केन्द्र-त्रिकोण के शुभ ग्रह [${kendraBenefics.joinToString(", ").ifBlank { lagnaLord }}] सौ पञ्चाङ्ग दोषों का निवारण कर कार्य सिद्ध करते हैं।",
                    verdictEnglish = "Muhurta Ganapati Verdict: Per Ganapati Daivajna, ${lagnaRasi.sanskritName} Lagna fortified by [${kendraBenefics.joinToString(", ").ifBlank { lagnaLord }}] neutralizes minor Panchanga blemishes.",
                    badgeLabel = "Lagna-Bala: ${kendraBenefics.size} Benefic(s)"
                )
            }
            "MG_SAMSKARA_RITES" -> {
                val bH = mercuryRow?.house ?: 1
                val gH = jupiterRow?.house ?: 1
                val vH = venusRow?.house ?: 1
                BphsLiveChartApplication(
                    verdictSanskrit = "संस्कारप्रकरणम् — बुधः (H$bH), गुरुः (H$gH), शुक्रः (H$vH), दशमेशः $tenthLord।",
                    verdictHindi = "मुहूर्तगणपति संस्कार निर्णय: विद्यारम्भ व उपनयन हेतु बुध (H$bH) व गुरु (H$gH), अन्नप्राशन हेतु दशमेश $tenthLord तथा विवाह हेतु शुक्र (H$vH) व सप्तमेश $seventhLord आपके मुख्य संस्कार-कारक हैं।",
                    verdictEnglish = "Muhurta Ganapati Rites Verdict: Mercury (H$bH) & Jupiter (H$gH) govern Vidyarambha/Upanayana, 10L $tenthLord governs Annaprashana, and Venus (H$vH) & 7L $seventhLord govern Vivaha.",
                    badgeLabel = "Budha H$bH • Guru H$gH • Shukra H$vH"
                )
            }
            "MG_VYAVAHARA_KRISHI" -> {
                val dRow = findPlanet(parsed, secondLord)
                val eRow = findPlanet(parsed, eleventhLord)
                BphsLiveChartApplication(
                    verdictSanskrit = "वाणिज्य-व्यवहारबलम् — धनेशः $secondLord (H${dRow?.house ?: 2}), लाभेशः $eleventhLord (H${eRow?.house ?: 11}), जन्मनक्षत्रम् ${parsed.panchanga.nakshatra}।",
                    verdictHindi = "मुहूर्तगणपति व्यापार निर्णय: धनेश $secondLord (भाव ${dRow?.house ?: 2}) और लाभेश $eleventhLord (भाव ${eRow?.house ?: 11}) के बल तथा क्षिप्र/मृदु/ध्रुव नक्षत्रों के चयन से वाणिज्य एवं निवेश में स्थायी लाभ मिलता है।",
                    verdictEnglish = "Muhurta Ganapati Commerce Verdict: Aligning 2nd lord $secondLord (H${dRow?.house ?: 2}) and 11th lord $eleventhLord (H${eRow?.house ?: 11}) with Kshipra/Dhruva stars maximizes commercial and agricultural returns.",
                    badgeLabel = "2L $secondLord • 11L $eleventhLord"
                )
            }

            // 13. MUHURAT MARTANDA
            "MM_TYAJYA_ABHIJIT" -> {
                val p = parsed.panchanga
                BphsLiveChartApplication(
                    verdictSanskrit = "मुहूर्तमार्तण्ड-त्याज्याभिजित् — नक्षत्रम् ${p.nakshatra}, योगः ${p.yoga}, अभिजित्-अमृतघटीबलम्।",
                    verdictHindi = "मुहूर्तमार्तण्ड (नारायण दैवज्ञ) निर्णय: आपके जन्मनक्षत्र ${p.nakshatra} से मित्र/साधक/सम्पत्/क्षेम तारा में विषघटी का त्याग कर अमृत-घटी एवं मध्याह्न 'अभिजित् मुहूर्त' का वरण सुदर्शन चक्र के समान दोषनाशक है।",
                    verdictEnglish = "Muhurta Martanda Verdict: Selecting Amrita-Ghatis and the midday Abhijit Muhurta (while avoiding the 4 Vishanadi/Tyajya Ghatis) from natal star ${p.nakshatra} neutralizes electional obstacles.",
                    badgeLabel = "Abhijit & Amrita Ghati • ${p.nakshatra}"
                )
            }
            "MM_VIVAHA_AGNYADHANA" -> {
                val seventhOccupants = parsed.grahas.filter { it.house == 7 }.map { it.name }
                val jamitraClean = seventhOccupants.none { it in listOf("Saturn", "Mars", "Rahu", "Ketu", "Sun") }
                BphsLiveChartApplication(
                    verdictSanskrit = "जामित्रशुद्धिः (७-भावः) — ${if (jamitraClean) "पापग्रहरहित-जामित्रबलम्" else "सप्तमस्थानग्रहविमर्शः (${seventhOccupants.joinToString()})"}।",
                    verdictHindi = "मुहूर्तमार्तण्ड विवाह निर्णय: जामित्र (सप्तम भाव, स्वामी $seventhLord) ${if (jamitraClean) "क्रूर ग्रहों से मुक्त होकर शुभ दाम्पत्य बल देता है" else "में [${seventhOccupants.joinToString()}] होने से त्रिबल एवं जामित्र शुद्धि आवश्यक है"}।",
                    verdictEnglish = "Muhurta Martanda Jamitra Verdict: 7th house (ruled by $seventhLord) ${if (jamitraClean) "is free of natural malefics, supporting strong Jamitra purity" else "contains [${seventhOccupants.joinToString()}], calling for careful Tribala & Jamitra purification"}.",
                    badgeLabel = if (jamitraClean) "Jamitra Shuddha (H7)" else "Jamitra Parihara Needed"
                )
            }
            "MM_GOCHARA_SANKRANTI" -> {
                val g = GlobalAstrologySuiteEngine.computeLiveGochara(parsed)
                BphsLiveChartApplication(
                    verdictSanskrit = "मार्तण्ड-गोचरवेधः — चन्द्रराशिः ${moonRow?.rasi?.sanskritName ?: lagnaRasi.sanskritName}, ${g.sadeSatiStatus}।",
                    verdictHindi = "मुहूर्तमार्तण्ड गोचर निर्णय: आपकी चन्द्रराशि ${moonRow?.rasi?.sanskritName ?: lagnaRasi.sanskritName} से ${g.jupiterTransitSummary} तथा शनि स्थिति: ${g.sadeSatiStatus}। अविद्ध गुरु गोचर शुभ कार्यों का मुख्य द्वार है।",
                    verdictEnglish = "Muhurta Martanda Gochara Verdict: From natal Moon in ${moonRow?.rasi?.sanskritName ?: lagnaRasi.sanskritName}, ${g.jupiterTransitSummary} and ${g.sadeSatiStatus} govern current electional windows.",
                    badgeLabel = g.sadeSatiStatus.take(24)
                )
            }

            // 14. VIVAHA VRINDAVANA
            "VV_TRIBALA_SHUDDHI" -> {
                val mSign = moonRow?.rasi?.sanskritName ?: lagnaRasi.sanskritName
                val gSign = jupiterRow?.rasi?.sanskritName ?: lagnaRasi.sanskritName
                val sSign = sunRow?.rasi?.sanskritName ?: lagnaRasi.sanskritName
                BphsLiveChartApplication(
                    verdictSanskrit = "विवाहवृन्दावन-त्रिबलम् — चन्द्रराशिः $mSign, गुरुः $gSign-राशौ, सूर्यः $sSign-राशौ।",
                    verdictHindi = "विवाहवृन्दावनम् (केशवार्क) निर्णय: आपकी जन्म चन्द्रराशि $mSign है; विवाह मुहूर्त हेतु इस राशि से वर को सूर्य-बल (३, ६, १०, ११), कन्या को गुरु-बल (२, ५, ७, ९, ११) और दोनों को चन्द्र-बल (१, ३, ६, ७, १०, ११) की त्रिबल शुद्धि देखी जाती है।",
                    verdictEnglish = "Vivaha Vrindavana Tribala Verdict: Anchored in your natal Moon sign $mSign, Keshavarka's Tribala requires Surya-Bala (3, 6, 10, 11), Guru-Bala (2, 5, 7, 9, 11), and Chandra-Bala (1, 3, 6, 7, 10, 11).",
                    badgeLabel = "Tribala Anchor: Moon $mSign"
                )
            }
            "VV_ASHTAKOOTA_MELAPAKA" -> {
                val avk = shastra.avakahada
                val mLord = moonRow?.rasi?.lord ?: lagnaLord
                BphsLiveChartApplication(
                    verdictSanskrit = "अष्टकूटमेलापकम् — राशीशः $mLord, गणः ${avk.gana}, नाडी ${avk.nadi}, योनिः ${avk.yoni}, वर्णः ${avk.varna}।",
                    verdictHindi = "विवाहवृन्दावनम् मेलापक निर्णय: आपकी चन्द्रराशि का स्वामी $mLord है तथा अष्टकूट में ${avk.varna} वर्ण, ${avk.gana} गण, ${avk.yoni} योनि और ${avk.nadi} नाड़ी है। राशीश मैत्री होने पर भकूट व नाड़ी दोष का शास्त्रीय परिहार होता है।",
                    verdictEnglish = "Vivaha Vrindavana Melapaka Verdict: Your Moon sign lord is $mLord with ${avk.varna} Varna, ${avk.gana} Gana, ${avk.yoni} Yoni, and ${avk.nadi} Nadi for 36-point Ashtakoota & Sapta-Shalaka matching.",
                    badgeLabel = "${avk.gana} Gana • ${avk.nadi} Nadi"
                )
            }
            "VV_LATADI_DASHADOSHA" -> {
                val nak = parsed.panchanga.nakshatra
                val vivahaStars = listOf("Rohini", "Mrigashira", "Magha", "Uttara Phalguni", "Hasta", "Swati", "Anuradha", "Moola", "Uttara Ashadha", "Uttara Bhadrapada", "Revati")
                val isVivahaStar = vivahaStars.any { nak.contains(it, ignoreCase = true) }
                BphsLiveChartApplication(
                    verdictSanskrit = "दशदोष-पाणिग्रहणनक्षत्रम् — जन्मनक्षत्रम् $nak (${if (isVivahaStar) "प्रशस्तविवाहनक्षत्रवर्गः" else "ताराबलशुद्ध्या ग्राह्यम्"})।",
                    verdictHindi = "विवाहवृन्दावनम् दशदोष निर्णय: आपका जन्मनक्षत्र $nak है; विवाह मुहूर्त में रोहिणी, मृगशिरा, मघा, तीनों उत्तरा, हस्त, स्वाती, अनुराधा, मूल व रेवती में लता-पताका-एकार्गल-वेध-बाण-क्रान्तिसाम्य से रहित दिन सर्वोत्तम है।",
                    verdictEnglish = "Vivaha Vrindavana Dashadosha Verdict: From natal star $nak, selecting one of the 11 Panigrahana Nakshatras free from Lata, Pataka, Ekargala, Vedha, Baana, and Krantisamya ensures an unblemished ceremony.",
                    badgeLabel = "Star $nak • 10-Dosha Filter"
                )
            }
            "VV_VIVAHA_LAGNA_GODHULI" -> {
                val seventhRow = findPlanet(parsed, seventhLord)
                val eighthRow = findPlanet(parsed, eighthLord)
                BphsLiveChartApplication(
                    verdictSanskrit = "विवाहलग्न-माङ्गल्यशुद्धिः — सप्तमेशः $seventhLord (H${seventhRow?.house ?: 7}), अष्टमेशः $eighthLord (H${eighthRow?.house ?: 8}), गोधूलिलग्नबलम्।",
                    verdictHindi = "विवाहवृन्दावनम् लग्न निर्णय: आपकी कुण्डली में सप्तमेश $seventhLord (भाव ${seventhRow?.house ?: 7}) और माङ्गल्येश $eighthLord (भाव ${eighthRow?.house ?: 8}) हैं; विवाह लग्न में १, ७, ८, १२ की शुद्धि और गुरु-शुक्र केन्द्रबल अखण्ड सौभाग्य देते हैं।",
                    verdictEnglish = "Vivaha Vrindavana Lagna Verdict: With natal 7L $seventhLord (H${seventhRow?.house ?: 7}) and 8L $eighthLord (H${eighthRow?.house ?: 8}), purifying houses 1, 7, 8, and 12 or electing a fortified Godhuli Lagna seals lifelong conjugal harmony.",
                    badgeLabel = "7L $seventhLord H${seventhRow?.house ?: 7} • 8L $eighthLord H${eighthRow?.house ?: 8}"
                )
            }

            // 15. PRASNA MARGA
            "PM_ASHTAMANGALA_ARUDHA" -> {
                val alRasi = shastra.jaiminiPoints.arudhaLagna
                val chhatraRasi = RasiInfo.fromNumber(((alRasi.number - 1 + lagnaRasi.number) % 12) + 1)
                BphsLiveChartApplication(
                    verdictSanskrit = "प्रश्नमार्ग-त्रिविधलग्नम् — आरूढम् ${alRasi.sanskritName}, उदयलग्नम् ${lagnaRasi.sanskritName}, छत्रराशिः ${chhatraRasi.sanskritName}।",
                    verdictHindi = "प्रश्नमार्ग निर्णय: आपकी कुण्डली में आरूढ राशि ${alRasi.sanskritName}, उदय लग्न ${lagnaRasi.sanskritName} (स्वामी $lagnaLord) तथा छत्र राशि ${chhatraRasi.sanskritName} (स्वामी ${chhatraRasi.lord}) हैं—इन तीनों का समन्वय प्रश्न के गूढ़ संकल्प को प्रकाशित करता है।",
                    verdictEnglish = "Prasna Marga Verdict: Your Arudha Rashi is ${alRasi.sanskritName}, Udaya Lagna is ${lagnaRasi.sanskritName} (lord $lagnaLord), and Chhatra Rashi is ${chhatraRasi.sanskritName} (lord ${chhatraRasi.lord}).",
                    badgeLabel = "Arudha ${alRasi.sanskritName} • Chhatra ${chhatraRasi.sanskritName}"
                )
            }
            "PM_TRISPHUTA_BADHAKA" -> {
                val badhakaHouse = when (lagnaRasi.number) {
                    1, 4, 7, 10 -> 11
                    2, 5, 8, 11 -> 9
                    else -> 7
                }
                val badhakaRasi = RasiInfo.fromNumber(((lagnaRasi.number - 1 + badhakaHouse - 1) % 12) + 1)
                val badhakesha = badhakaRasi.lord
                val bRow = findPlanet(parsed, badhakesha)
                BphsLiveChartApplication(
                    verdictSanskrit = "बाधकस्थानम् $badhakaHouse-भावः (${badhakaRasi.sanskritName}), बाधकेशः $badhakesha (H${bRow?.house ?: badhakaHouse})।",
                    verdictHindi = "प्रश्नमार्ग बाधक एवं त्रिस्फुट निर्णय: ${lagnaRasi.sanskritName} लग्न के लिए भाव $badhakaHouse (${badhakaRasi.sanskritName}) बाधक स्थान है तथा बाधकेश $badhakesha भाव ${bRow?.house ?: badhakaHouse} में स्थित है।",
                    verdictEnglish = "Prasna Marga Badhaka Verdict: For ${lagnaRasi.sanskritName} Ascendant, H$badhakaHouse (${badhakaRasi.sanskritName}) is the Badhaka Sthana and Badhakesha $badhakesha occupies H${bRow?.house ?: badhakaHouse}.",
                    badgeLabel = "Badhaka H$badhakaHouse • Lord $badhakesha"
                )
            }
            "PM_VIVAHA_SANTANA" -> {
                val fRow = findPlanet(parsed, fifthLord)
                val sRow = findPlanet(parsed, seventhLord)
                val gH = jupiterRow?.house ?: 1
                val vH = venusRow?.house ?: 1
                BphsLiveChartApplication(
                    verdictSanskrit = "विवाहसन्तानप्रश्नः — सप्तमेशः $seventhLord (H${sRow?.house ?: 7}), पञ्चमेशः $fifthLord (H${fRow?.house ?: 5}), गुरुः (H$gH), शुक्रः (H$vH)।",
                    verdictHindi = "प्रश्नमार्ग विवाह/सन्तान निर्णय: सप्तमेश $seventhLord (भाव ${sRow?.house ?: 7}) व शुक्र (भाव $vH) विवाह-योग को तथा पञ्चमेश $fifthLord (भाव ${fRow?.house ?: 5}) व गुरु (भाव $gH) सन्तान-प्राप्ति को बल देते हैं।",
                    verdictEnglish = "Prasna Marga Vivaha/Santana Verdict: 7th lord $seventhLord (H${sRow?.house ?: 7}) & Venus (H$vH) govern marriage fulfillment, while 5th lord $fifthLord (H${fRow?.house ?: 5}) & Jupiter (H$gH) govern progeny.",
                    badgeLabel = "5L $fifthLord H${fRow?.house ?: 5} • 7L $seventhLord H${sRow?.house ?: 7}"
                )
            }
            "PM_DEVA_NASHTA_PARIHARA" -> {
                val fourthRasi = RasiInfo.fromNumber(((lagnaRasi.number - 1 + 3) % 12) + 1)
                val fourthRow = findPlanet(parsed, fourthRasi.lord)
                val eleventhRow = findPlanet(parsed, eleventhLord)
                BphsLiveChartApplication(
                    verdictSanskrit = "देवसान्निध्यं चतुर्थेशः ${fourthRasi.lord} (H${fourthRow?.house ?: 4}), नष्टलाभेशः $eleventhLord (H${eleventhRow?.house ?: 11})।",
                    verdictHindi = "प्रश्नमार्ग देव-प्रश्न एवं नष्टद्रव्य निर्णय: चतुर्थेश ${fourthRasi.lord} (भाव ${fourthRow?.house ?: 4}) कुलदेव/मन्दिर सान्निध्य को तथा लाभेश $eleventhLord (भाव ${eleventhRow?.house ?: 11}) अभीष्ट वस्तु की प्राप्ति को दर्शाता है।",
                    verdictEnglish = "Prasna Marga Deva & Recovery Verdict: 4th lord ${fourthRasi.lord} (H${fourthRow?.house ?: 4}) indicates sacred Deva-Sannidhya, while 11th lord $eleventhLord (H${eleventhRow?.house ?: 11}) governs recovery and gains.",
                    badgeLabel = "Deva 4L ${fourthRasi.lord} • Labha 11L $eleventhLord"
                )
            }

            // 16. DAIVAJNA VALLABHA
            "DV_CHINTA_LABHALABHA" -> {
                val dhatuMulaJiva = when (lagnaRasi.number % 3) {
                    1 -> "Dhatu (धातु — खनिज/स्वर्ण/द्रव्य)"
                    2 -> "Mula (मूल — भूमि/वृक्ष/धान्य)"
                    else -> "Jiva (जीव — मनुष्य/चेतन प्राणी)"
                }
                BphsLiveChartApplication(
                    verdictSanskrit = "दैवज्ञवल्लभा-चिन्तातत्त्वम् — लग्नम् ${lagnaRasi.sanskritName} ($dhatuMulaJiva), लग्नेशः $lagnaLord (H${lagnaLordRow?.house ?: 1})।",
                    verdictHindi = "दैवज्ञवल्लभा (वराहमिहिर) निर्णय: उदित ${lagnaRasi.sanskritName} राशि '$dhatuMulaJiva' संज्ञक है तथा लग्नेश $lagnaLord भाव ${lagnaLordRow?.house ?: 1} में स्थित होकर कार्य-सिद्धि एवं अर्थ-लाभ की दिशा दर्शाता है।",
                    verdictEnglish = "Daivajna Vallabha Verdict: Rising ${lagnaRasi.sanskritName} belongs to the $dhatuMulaJiva class with Lagna lord $lagnaLord in H${lagnaLordRow?.house ?: 1} guiding unspoken thought and material gain.",
                    badgeLabel = "${lagnaRasi.sanskritName} • ${dhatuMulaJiva.substringBefore(" ")}"
                )
            }
            "DV_YATRA_VIJAYA_ROGA" -> {
                val lHouse = lagnaLordRow?.house ?: 1
                val gHouse = jupiterRow?.house ?: 1
                val strong = lHouse in kendraTrikona || gHouse in setOf(1, 4, 7, 10)
                BphsLiveChartApplication(
                    verdictSanskrit = "जयपराजय-आरोग्यविमर्शः — लग्नेशः $lagnaLord (H$lHouse), गुरुः (H$gHouse) — ${if (strong) "शीघ्रविजयारोग्यसिद्धिः" else "प्रयत्नेन कार्यसिद्धिः"}।",
                    verdictHindi = "दैवज्ञवल्लभा निर्णय: लग्नेश $lagnaLord (भाव $lHouse) और बृहस्पति (भाव $gHouse) ${if (strong) "केन्द्र/त्रिकोण बल से विवाद में विजय, प्रवासी के सकुशल आगमन और शीघ्र आरोग्य" else "धैर्य एवं परिश्रम से कार्य-सफलता"} का संकेत देते हैं।",
                    verdictEnglish = "Daivajna Vallabha Verdict: Lagna lord $lagnaLord (H$lHouse) and Jupiter (H$gHouse) indicate ${if (strong) "swift victory, safe return of travelers, and rapid recovery" else "gradual success through steady effort"}.",
                    badgeLabel = "1L $lagnaLord H$lHouse • Guru H$gHouse"
                )
            }
            "DV_NASHTA_VRISHTI_SVAPNA" -> {
                val waterSigns = setOf(4, 8, 12, 10)
                val moonInWater = (moonRow?.rasi?.number ?: 1) in waterSigns
                val venusInWater = (venusRow?.rasi?.number ?: 1) in waterSigns
                BphsLiveChartApplication(
                    verdictSanskrit = "नष्टद्रव्य-वृष्टि-स्वप्नचिन्ता — चन्द्रः ${moonRow?.rasi?.sanskritName ?: ""}, शुक्रः ${venusRow?.rasi?.sanskritName ?: ""} (${if (moonInWater || venusInWater) "जलराशियोगः सुवृष्टिकरः" else "समवृष्टिः सुस्वप्नफलम्"})।",
                    verdictHindi = "दैवज्ञवल्लभा निर्णय: चन्द्रमा (${moonRow?.rasi?.sanskritName ?: ""}) और शुक्र (${venusRow?.rasi?.sanskritName ?: ""}) की स्थिति ${if (moonInWater || venusInWater) "जलीय राशि के प्रभाव से उत्तम वृष्टि एवं नष्टद्रव्य प्राप्ति" else "सौम्य स्वप्न-फल एवं व्यापारिक सन्तुलन"} प्रदान करती है।",
                    verdictEnglish = "Daivajna Vallabha Verdict: Moon in ${moonRow?.rasi?.sanskritName ?: ""} and Venus in ${venusRow?.rasi?.sanskritName ?: ""} indicate ${if (moonInWater || venusInWater) "favorable watery-sign fertility/rain and recovery of lost items" else "auspicious dream fulfillment and balanced trade"}.",
                    badgeLabel = "Moon ${moonRow?.rasi?.sanskritName ?: ""} • Venus ${venusRow?.rasi?.sanskritName ?: ""}"
                )
            }

            // 17. SHATPANCHASHIKA
            "SP_HORA_SHIRSHODAYA" -> {
                val shirshodayaNums = setOf(3, 5, 6, 7, 8, 11)
                val riseType = when {
                    lagnaRasi.number in shirshodayaNums -> "Shirshodaya (शीर्षोदय राशि — त्वरित कार्यसिद्धि)"
                    lagnaRasi.number == 12 -> "Ubhayodaya (उभयोदय राशि — उभयमुखी सिद्धि)"
                    else -> "Prishthodaya (पृष्ठोदय राशि — परिश्रमपूर्वक सिद्धि)"
                }
                BphsLiveChartApplication(
                    verdictSanskrit = "षट्पञ्चाशिका-होराध्यायः — लग्नम् ${lagnaRasi.sanskritName} ($riseType), लग्नेशः $lagnaLord (H${lagnaLordRow?.house ?: 1})।",
                    verdictHindi = "षट्पञ्चाशिका (पृथुयशस्) निर्णय: आपकी ${lagnaRasi.sanskritName} राशि '$riseType' है तथा लग्नेश $lagnaLord भाव ${lagnaLordRow?.house ?: 1} में स्थित है।",
                    verdictEnglish = "Shatpanchashika Adhyaya 1 Verdict: Your ${lagnaRasi.sanskritName} Ascendant is $riseType with lord $lagnaLord in H${lagnaLordRow?.house ?: 1}.",
                    badgeLabel = "${lagnaRasi.sanskritName} • ${riseType.substringBefore(" ")}"
                )
            }
            "SP_GAMAGAMA_VIJAYA" -> {
                val modality = when (lagnaRasi.number) {
                    1, 4, 7, 10 -> "Chara (चर — गमन/परिवर्तन सूचक)"
                    2, 5, 8, 11 -> "Sthira (स्थिर — स्थायित्व/अगमन सूचक)"
                    else -> "Dvisvabhava (द्विस्वभाव — उभय/नवांशानुसार)"
                }
                val tH = tenthLordRow?.house ?: 10
                BphsLiveChartApplication(
                    verdictSanskrit = "गमागम-जयपराजयः — लग्नस्वभावः $modality, दशमेशः $tenthLord (H$tH)।",
                    verdictHindi = "षट्पञ्चाशिका (अध्याय २–३) निर्णय: ${lagnaRasi.sanskritName} लग्न की प्रकृति '$modality' है तथा दशमेश $tenthLord भाव $tH में होकर पौर-यायी के बलाबल को निर्धारित करता है।",
                    verdictEnglish = "Shatpanchashika Adhyayas 2–3 Verdict: ${lagnaRasi.sanskritName} is $modality with 10th lord $tenthLord in H$tH governing movement vs. permanence and victory in contests.",
                    badgeLabel = "${modality.substringBefore(" ")} • 10L H$tH"
                )
            }
            "SP_SHUBHASHUBHA_PROSHITA" -> {
                val kendraBenefics = listOfNotNull(jupiterRow, venusRow, mercuryRow, moonRow)
                    .filter { it.house in kendraTrikona }
                    .map { "${it.name}(H${it.house})" }
                val mH = moonRow?.house ?: 1
                BphsLiveChartApplication(
                    verdictSanskrit = "शुभाशुभ-प्रोषितागमनम् — केन्द्रत्रिकोणसौम्याः [${kendraBenefics.joinToString(", ").ifBlank { lagnaLord }}], चन्द्रः (H$mH)।",
                    verdictHindi = "षट्पञ्चाशिका (अध्याय ४–५) निर्णय: केन्द्र-त्रिकोण में शुभ ग्रह [${kendraBenefics.joinToString(", ").ifBlank { lagnaLord }}] तथा भाव $mH में चन्द्रमा कार्य की सफलता और प्रवासी के शुभ समाचार के सूचक हैं।",
                    verdictEnglish = "Shatpanchashika Adhyayas 4–5 Verdict: Benefics in Kendras/Trikonas [${kendraBenefics.joinToString(", ").ifBlank { lagnaLord }}] and Moon in H$mH govern swift accomplishment and safe return.",
                    badgeLabel = "Moon H$mH • ${kendraBenefics.size} Kendra/Trikona Benefics"
                )
            }
            "SP_NASHTA_STRI_GARBHA" -> {
                val dir = when (lagnaRasi.number % 4) {
                    1 -> "East (पूर्व दिशा)"
                    2 -> "South (दक्षिण दिशा)"
                    3 -> "West (पश्चिम दिशा)"
                    else -> "North (उत्तर दिशा)"
                }
                BphsLiveChartApplication(
                    verdictSanskrit = "नष्टप्राप्ति-स्त्रीचिन्ता — लग्नदिशा $dir, पञ्चमेशः $fifthLord, सप्तमेशः $seventhLord, लाभेशः $eleventhLord।",
                    verdictHindi = "षट्पञ्चाशिका (अध्याय ६–७) निर्णय: लग्न के अनुसार मुख्य दिशा '$dir' है तथा लाभेश $eleventhLord, पञ्चमेश $fifthLord और सप्तमेश $seventhLord क्रमशः नष्ट-द्रव्य प्राप्ति, सन्तति और दाम्पत्य सिद्धि के कारक हैं।",
                    verdictEnglish = "Shatpanchashika Adhyayas 6–7 Verdict: Rising sign points to $dir while 11L $eleventhLord, 5L $fifthLord, and 7L $seventhLord govern recovery of lost articles, progeny, and marriage.",
                    badgeLabel = "$dir • 11L $eleventhLord"
                )
            }

            // 18. TAJIKA NILAKANTHI
            "TN_SAJNANA_MUNTHA_BALA" -> {
                val vp = GlobalAstrologySuiteEngine.computeVarshaphal(parsed, java.time.LocalDate.now().year)
                val munthaGood = vp.munthaHouseFromNatalLagna in setOf(1, 2, 3, 5, 9, 10, 11)
                BphsLiveChartApplication(
                    verdictSanskrit = "ताजिकनीलकण्ठी-संज्ञातन्त्रम् — वर्षलग्नम् ${vp.varshaLagna.sanskritName}, मुन्था ${vp.munthaRasi.sanskritName} (H${vp.munthaHouseFromNatalLagna} — ${if (munthaGood) "शुभफलदा" else "मिश्रफलदा"}), मुन्थेशः ${vp.munthaLord}।",
                    verdictHindi = "ताजिकनीलकण्ठी (संज्ञातन्त्र) निर्णय: चालू वर्ष (${vp.targetYear}, आयु ${vp.nativeAge} वर्ष) में वर्षलग्न ${vp.varshaLagna.sanskritName} है तथा मुन्था ${vp.munthaRasi.sanskritName} राशि (भाव ${vp.munthaHouseFromNatalLagna}) में स्थित है, जिसका स्वामी ${vp.munthaLord} है।",
                    verdictEnglish = "Tajika Nilakanthi Sajnana Verdict: In your ${vp.targetYear} Solar Return (age ${vp.nativeAge}), Varsha Lagna is ${vp.varshaLagna.sanskritName} and Muntha progresses to ${vp.munthaRasi.sanskritName} (H${vp.munthaHouseFromNatalLagna}, lord ${vp.munthaLord}).",
                    badgeLabel = "Muntha ${vp.munthaRasi.sanskritName} (H${vp.munthaHouseFromNatalLagna})"
                )
            }
            "TN_SHODASHA_TAJIKA_YOGAS" -> {
                val vp = GlobalAstrologySuiteEngine.computeVarshaphal(parsed, java.time.LocalDate.now().year)
                val lDeg = lagnaLordRow?.degreeInSign ?: 5.0
                val tDeg = tenthLordRow?.degreeInSign ?: 12.0
                val diff = kotlin.math.abs(lDeg - tDeg)
                val yogaName = if (diff <= 9.0) "Ithasala / Kamboola Yoga (इत्थशाल/कम्बूल योग)" else "Ikabala / Nakta Yoga (इक्कबाल/नक्त योग)"
                BphsLiveChartApplication(
                    verdictSanskrit = "षोडशताजिकयोगविमर्शः — लग्नेश-कर्मेशयोः कोणात्मकमन्तरम् ${String.format("%.1f", diff)}° ($yogaName), वर्षेशः ${vp.varsheshwaraLord}।",
                    verdictHindi = "ताजिकनीलकण्ठी (षोडश योग) निर्णय: लग्नेश $lagnaLord (${String.format("%.1f", lDeg)}°) और दशमेश $tenthLord (${String.format("%.1f", tDeg)}°) के दीप्तांश के अनुसार '$yogaName' सक्रिय है।",
                    verdictEnglish = "Tajika Nilakanthi 16-Yogas Verdict: With Lagna lord $lagnaLord (${String.format("%.1f", lDeg)}°) and 10th lord $tenthLord (${String.format("%.1f", tDeg)}°) separated by ${String.format("%.1f", diff)}° within sign, $yogaName governs annual fulfillment.",
                    badgeLabel = "${yogaName.substringBefore(" ")} • Δ${String.format("%.1f", diff)}°"
                )
            }
            "TN_VARSHESHVARA_BHAVA" -> {
                val vp = GlobalAstrologySuiteEngine.computeVarshaphal(parsed, java.time.LocalDate.now().year)
                val vRow = findPlanet(parsed, vp.varsheshwaraLord)
                BphsLiveChartApplication(
                    verdictSanskrit = "वर्षतन्त्र-वर्षेश्वरनिर्णयः — वर्षेश्वरः ${vp.varsheshwaraLord} (H${vRow?.house ?: 1}), वर्षलग्नेशः ${vp.varshaLagna.lord}, मुन्थेशः ${vp.munthaLord}।",
                    verdictHindi = "ताजिकनीलकण्ठी (वर्षतन्त्र) निर्णय: पञ्चाधिकारियों में से इस वर्ष के वर्षेश्वर '${vp.varsheshwaraLord}' (जन्म भाव ${vRow?.house ?: 1}) हैं, वर्षलग्नेश ${vp.varshaLagna.lord} एवं मुन्थेश ${vp.munthaLord} हैं।",
                    verdictEnglish = "Tajika Nilakanthi Varsha Tantra Verdict: Among the five office-bearers, your Varsheshvara (Year Lord) is ${vp.varsheshwaraLord} (H${vRow?.house ?: 1}), supported by Varsha Lagnesha ${vp.varshaLagna.lord} and Munthesha ${vp.munthaLord}.",
                    badgeLabel = "Varsheshvara ${vp.varsheshwaraLord} • Munthesha ${vp.munthaLord}"
                )
            }
            "TN_SAHAMS_MUDDA_DASHA" -> {
                val vp = GlobalAstrologySuiteEngine.computeVarshaphal(parsed, java.time.LocalDate.now().year)
                val sunLon = sunRow?.fullLongitude ?: (( (sunRow?.rasi?.number ?: 1) - 1) * 30.0 + (sunRow?.degreeInSign ?: 10.0))
                val moonLon = moonRow?.fullLongitude ?: (((moonRow?.rasi?.number ?: 1) - 1) * 30.0 + (moonRow?.degreeInSign ?: 15.0))
                val lagnaLon = (lagnaRasi.number - 1) * 30.0
                val punyaLon = ((moonLon - sunLon + lagnaLon) % 360.0 + 360.0) % 360.0
                val punyaRasi = RasiInfo.fromNumber(((punyaLon / 30.0).toInt() % 12) + 1)
                BphsLiveChartApplication(
                    verdictSanskrit = "पुण्यसहमम् ${punyaRasi.sanskritName} (${String.format("%.1f", punyaLon % 30.0)}°, स्वामी ${punyaRasi.lord}), वार्षिकमुद्दादशा वर्षेश्वरः ${vp.varsheshwaraLord}।",
                    verdictHindi = "ताजिकनीलकण्ठी (सहम एवं मुद्दा दशा) निर्णय: आपका पुण्य सहम ${punyaRasi.sanskritName} राशि (${String.format("%.1f", punyaLon % 30.0)}°, सहमेश ${punyaRasi.lord}) में पड़ता है तथा ३६०-दिवसीय मुद्दा व पात्यायिनी दशा से फलित होता है।",
                    verdictEnglish = "Tajika Nilakanthi Sahams & Dasha Verdict: Your Punya Sahama (Lot of Fortune) falls in ${punyaRasi.sanskritName} (${String.format("%.1f", punyaLon % 30.0)}°, lord ${punyaRasi.lord}), timed by the 360-day Mudda and Patyayini Dashas.",
                    badgeLabel = "Punya Sahama ${punyaRasi.sanskritName} (${punyaRasi.lord})"
                )
            }

            // 19. HAYANARATNA
            "HR_DHRUVANKA_DVADASHAVARGA" -> {
                val vp = GlobalAstrologySuiteEngine.computeVarshaphal(parsed, java.time.LocalDate.now().year)
                BphsLiveChartApplication(
                    verdictSanskrit = "हायनरत्न-ध्रुवाङ्कबलम् — गतवर्षाणि ${vp.nativeAge}, वर्षलग्नम् ${vp.varshaLagna.sanskritName} (स्वामी ${vp.varshaLagna.lord}), द्वादशवर्गीविश्वबलम्।",
                    verdictHindi = "हायनरत्न (बलभद्र दैवज्ञ) निर्णय: ${vp.nativeAge} पूर्ण वर्षों के ध्रुवाङ्क से साधित वर्षलग्न ${vp.varshaLagna.sanskritName} (स्वामी ${vp.varshaLagna.lord}) एवं वर्षेश्वर ${vp.varsheshwaraLord} पञ्चवर्गी तथा द्वादशवर्गी बल से पुष्ट हैं।",
                    verdictEnglish = "Hayanaratna Adhyayas 1–2 Verdict: Computed via Dhruvanka for ${vp.nativeAge} completed years, Varsha Lagna ${vp.varshaLagna.sanskritName} (lord ${vp.varshaLagna.lord}) and Varsheshvara ${vp.varsheshwaraLord} govern 12-fold Dvadashavarga strength.",
                    badgeLabel = "Age ${vp.nativeAge} • Varsha ${vp.varshaLagna.sanskritName}"
                )
            }
            "HR_MUTTHASHILA_KAMBOOLA" -> {
                val vp = GlobalAstrologySuiteEngine.computeVarshaphal(parsed, java.time.LocalDate.now().year)
                val mHouse = moonRow?.house ?: 1
                val kGrade = if (mHouse in kendraTrikona) "Uttama Kamboola (उत्तम कम्बूल योग)" else "Madhyama Muthashila (मध्यम मुत्थशिल योग)"
                BphsLiveChartApplication(
                    verdictSanskrit = "मुत्थशिल-कम्बूलविवेकः — चन्द्रः (H$mHouse), लग्नेशः $lagnaLord, वर्षेशः ${vp.varsheshwaraLord} — $kGrade।",
                    verdictHindi = "हायनरत्न (अध्याय ३–४) निर्णय: चन्द्रमा (भाव $mHouse), लग्नेश $lagnaLord एवं वर्षेश्वर ${vp.varsheshwaraLord} के सम्बन्ध से '$kGrade' निर्मित हो रहा है जो रद्द/मणऊ दोष से मुक्त होने पर अभीष्ट सिद्धि देता है।",
                    verdictEnglish = "Hayanaratna Adhyayas 3–4 Verdict: Moon (H$mHouse), Lagna lord $lagnaLord, and Varsheshvara ${vp.varsheshwaraLord} activate $kGrade when free of Radda and Manau afflictions.",
                    badgeLabel = "${kGrade.substringBefore(" ")} • Moon H$mHouse"
                )
            }
            "HR_TRIPATAKI_CHAKRA" -> {
                val vp = GlobalAstrologySuiteEngine.computeVarshaphal(parsed, java.time.LocalDate.now().year)
                val rem9 = if (vp.nativeAge % 9 == 0) 9 else (vp.nativeAge % 9)
                val rem4 = if (vp.nativeAge % 4 == 0) 4 else (vp.nativeAge % 4)
                val rem6 = if (vp.nativeAge % 6 == 0) 6 else (vp.nativeAge % 6)
                val progMoonRasi = RasiInfo.fromNumber((((moonRow?.rasi?.number ?: 1) - 1 + rem9) % 12) + 1)
                BphsLiveChartApplication(
                    verdictSanskrit = "त्रिपताकीचक्रम् — नवशेषः $rem9, चतुःशेषः $rem4, षट्शेषः $rem6; त्रिपताकीचन्द्रः ${progMoonRasi.sanskritName}।",
                    verdictHindi = "हायनरत्न (त्रिपताकी चक्र) निर्णय: आयु (${vp.nativeAge} वर्ष) से नव-भाजित शेष $rem9, चतुर्भाजित शेष $rem4 तथा षड्भाजित शेष $rem6 है; त्रिपताकी चक्र में चालित चन्द्रमा ${progMoonRasi.sanskritName} राशि में स्थित है।",
                    verdictEnglish = "Hayanaratna Tri-Pataki Verdict: For age ${vp.nativeAge}, modulo remainders are 9→$rem9 (Sun/Moon/Mars/Jupiter/Saturn forward), 4→$rem4 (Mercury reverse), and 6→$rem6 (Venus/Rahu reverse), placing Tri-Pataki Moon in ${progMoonRasi.sanskritName}.",
                    badgeLabel = "Tri-Pataki Moon ${progMoonRasi.sanskritName} ($rem9/$rem4/$rem6)"
                )
            }
            "HR_SAHAMA_DASHAS_MASA" -> {
                val vLon = venusRow?.fullLongitude ?: (((venusRow?.rasi?.number ?: 1) - 1) * 30.0 + (venusRow?.degreeInSign ?: 10.0))
                val sLon = saturnRow?.fullLongitude ?: (((saturnRow?.rasi?.number ?: 1) - 1) * 30.0 + (saturnRow?.degreeInSign ?: 15.0))
                val lagnaLon = (lagnaRasi.number - 1) * 30.0
                val vivahaSahamLon = ((vLon - sLon + lagnaLon) % 360.0 + 360.0) % 360.0
                val vivahaRasi = RasiInfo.fromNumber(((vivahaSahamLon / 30.0).toInt() % 12) + 1)
                BphsLiveChartApplication(
                    verdictSanskrit = "हायनरत्न-सहमदशाविवेकः — विवाहसहमम् ${vivahaRasi.sanskritName} (स्वामी ${vivahaRasi.lord}), मुद्दा-योगिनी-पात्यायिनी-हद्ददशाः।",
                    verdictHindi = "हायनरत्न (अध्याय ७–८) निर्णय: विवाह/कार्य सहम ${vivahaRasi.sanskritName} राशि (स्वामी ${vivahaRasi.lord}) में है तथा ४ वार्षिक दशाओं (मुद्दा, योगिनी, पात्यायिनी, हद्द) एवं मासप्रवेश द्वारा वर्ष के मासानुमास फलों का निर्धारण होता है।",
                    verdictEnglish = "Hayanaratna Adhyayas 7–8 Verdict: Vivaha Sahama falls in ${vivahaRasi.sanskritName} (lord ${vivahaRasi.lord}), while the 4 annual Dashas (Mudda, Yogini, Patyayini, Hadda) and Masa-Pravesha charts time monthly events.",
                    badgeLabel = "Sahama ${vivahaRasi.sanskritName} • 4 Annual Dashas"
                )
            }

            // 20. KARMA VIPAKA SAMHITA
            "KVS_NAKSHATRA_PADA_MIRROR" -> {
                val star = parsed.panchanga.nakshatra
                val pada = moonRow?.pada ?: 1
                val navRasi = moonRow?.navamsaRasi?.sanskritName ?: parsed.navamsaLagnaRasi.sanskritName
                BphsLiveChartApplication(
                    verdictSanskrit = "कर्मविपाकसंहिता-नक्षत्रचरणदर्पणः — जन्मनक्षत्रम् $star (चरणः $pada, नवांशः $navRasi, स्वामी ${moonRow?.nakshatraLord ?: lagnaLord})।",
                    verdictHindi = "कर्मविपाकसंहिता निर्णय: आपका जन्म '$star' नक्षत्र के चरण $pada (नवांश $navRasi, नक्षत्रेश ${moonRow?.nakshatraLord ?: lagnaLord}) में हुआ है, जो १०८ नक्षत्र-चरणों में आपके पूर्वजन्म के संचित एवं प्रारब्ध पुण्य का दर्पण है।",
                    verdictEnglish = "Karma Vipaka Samhita Verdict: Born in $star Nakshatra, Pada $pada ($navRasi Navamsa, ruled by ${moonRow?.nakshatraLord ?: lagnaLord}), marking your specific locus among the 108 karmic Nakshatra-Charanas.",
                    badgeLabel = "$star • Pada $pada ($navRasi)"
                )
            }
            "KVS_ASHWINI_TO_MAGHA" -> {
                val star = parsed.panchanga.nakshatra
                val pada = moonRow?.pada ?: 1
                val starDeity = shastra.avakahada.nakshatraDeity
                BphsLiveChartApplication(
                    verdictSanskrit = "नक्षत्रप्रारब्धशान्तिः — जन्मतारा $star (चरणः $pada), अधिष्ठातृदेवता $starDeity, गोसेवा-औषधदानम्।",
                    verdictHindi = "कर्मविपाकसंहिता (अश्विन्यादि खण्ड) निर्णय: आपके जन्म-नक्षत्र '$star' (चरण $pada) के अधिष्ठातृ देवता '$starDeity' हैं; इनकी आराधना, औषधि/अन्न दान और गो-सेवा से पूर्वजन्म के ऋण शान्त होकर आरोग्य एवं भाग्योदय होता है।",
                    verdictEnglish = "Karma Vipaka Samhita (Ashwini–Magha) Verdict: Your birth star $star (Pada $pada) is presided over by deity $starDeity; honoring $starDeity along with medicine/grain charity clears residual past-life obligations.",
                    badgeLabel = "$star Pada $pada • Deity $starDeity"
                )
            }
            "KVS_PHALGUNI_TO_REVATI" -> {
                val star = parsed.panchanga.nakshatra
                val pada = moonRow?.pada ?: 1
                val ninthRasi = RasiInfo.fromNumber(((lagnaRasi.number - 1 + 8) % 12) + 1)
                BphsLiveChartApplication(
                    verdictSanskrit = "महादानप्रायश्चित्तम् — जन्मतारा $star (चरणः $pada), भाग्येशः ${ninthRasi.lord} — अन्नवस्त्रदीपविद्यादानसिद्धिः।",
                    verdictHindi = "कर्मविपाकसंहिता (फाल्गुन्यादि खण्ड) निर्णय: जन्मतारा '$star' (चरण $pada) और नवमेश ${ninthRasi.lord} के अनुसार अन्नदान, दीपदान एवं विद्यादान आपके पूर्वजन्म के पुण्यों को जागृत कर अक्षय कीर्ति देते हैं।",
                    verdictEnglish = "Karma Vipaka Samhita (Phalguni–Revati) Verdict: With birth star $star (Pada $pada) and 9th lord ${ninthRasi.lord}, food charity (Anna-dana), lamp offerings (Dipa-dana), and knowledge sharing (Vidya-dana) unlock your highest Prarabdha merit.",
                    badgeLabel = "$star • 9L ${ninthRasi.lord}"
                )
            }
            "KVS_NAVAGRAHA_PRAYASHCHITTA" -> {
                val sixthRasi = RasiInfo.fromNumber(((lagnaRasi.number - 1 + 5) % 12) + 1)
                val eighthRasi = RasiInfo.fromNumber(((lagnaRasi.number - 1 + 7) % 12) + 1)
                BphsLiveChartApplication(
                    verdictSanskrit = "नवग्रहप्रायश्चित्तकल्पः — षष्ठेशः ${sixthRasi.lord}, अष्टमेशः ${eighthRasi.lord} — जपदानवृक्षारोपणैर्ग्रहपीडाशान्तिः।",
                    verdictHindi = "कर्मविपाकसंहिता (नवग्रह शान्ति) निर्णय: आपकी कुण्डली में षष्ठेश ${sixthRasi.lord} और अष्टमेश ${eighthRasi.lord} से सम्बन्धित प्रारब्ध की शान्ति हेतु तत्तद् ग्रह-मन्त्र जप, अश्वत्थ (पीपल) सिंचन एवं दान-पुण्य परम कल्याणकारी हैं।",
                    verdictEnglish = "Karma Vipaka Navagraha Verdict: Propitiating 6th lord ${sixthRasi.lord} and 8th lord ${eighthRasi.lord} through targeted mantra Japa, Ashvattha tree care, and charity dissolves karmic obstacles.",
                    badgeLabel = "6L ${sixthRasi.lord} • 8L ${eighthRasi.lord}"
                )
            }

            // 21. VIRA SIMHAVALOKA
            "VSA_TRISKANDHA_NIDANA" -> {
                val sixthRasi = RasiInfo.fromNumber(((lagnaRasi.number - 1 + 5) % 12) + 1)
                val nadi = shastra.avakahada.nadi
                val tatva = shastra.avakahada.tatva
                BphsLiveChartApplication(
                    verdictSanskrit = "वीरसिंहावलोक-त्रिस्कन्धनिदानम् — लग्नेशः $lagnaLord (H${lagnaLordRow?.house ?: 1}), षष्ठेशः ${sixthRasi.lord}, नाडी $nadi ($tatva तत्त्वम्)।",
                    verdictHindi = "वीरसिंहावलोक (त्रिस्कन्ध निदान) निर्णय: आपकी ${lagnaRasi.sanskritName} कुण्डली में लग्नेश $lagnaLord (भाव ${lagnaLordRow?.house ?: 1}), रोगेश ${sixthRasi.lord} तथा आयुर्वेदिक '$nadi' नाडी ($tatva तत्त्व)—ज्योतिष, कर्मविपाक एवं आयुर्वेद के समन्वय से स्वास्थ्य रक्षा का मार्ग दिखाते हैं।",
                    verdictEnglish = "Vira Simhavaloka Triskandha Verdict: Combining Lagna lord $lagnaLord (H${lagnaLordRow?.house ?: 1}), 6th lord ${sixthRasi.lord}, and constitutional $nadi Nadi ($tatva Tatva) aligns Jyotisha, Karmavipaka, and Ayurveda for holistic vitality.",
                    badgeLabel = "$nadi Nadi • 6L ${sixthRasi.lord}"
                )
            }
            "VSA_JVARA_PANDU_PRAMEHA" -> {
                val sunH = sunRow?.house ?: 1
                val marsH = marsRow?.house ?: 1
                val venH = venusRow?.house ?: 1
                BphsLiveChartApplication(
                    verdictSanskrit = "ज्वरपाण्डुप्रमेहविवेकः — सूर्यः (H$sunH), भौमः (H$marsH), शुक्रः (H$venH) — गुडूचीत्रिफलादानादिभिरारोग्यम्।",
                    verdictHindi = "वीरसिंहावलोक निर्णय: सूर्य (भाव $sunH), मंगल (भाव $marsH) और शुक्र (भाव $venH) की स्थिति के अनुसार पित्त/कफ सन्तुलन, सूर्यार्घ्य, औषधि-दान तथा आमलकी-गुडूची-त्रिफला का सेवन उत्तम स्वास्थ्य देता है।",
                    verdictEnglish = "Vira Simhavaloka Metabolic Verdict: With Sun in H$sunH, Mars in H$marsH, and Venus in H$venH, balancing Pitta-Kapha through Surya Arghya, medical charity, and Amalaki/Guduchi/Triphala preserves metabolic vigor.",
                    badgeLabel = "Sun H$sunH • Mars H$marsH • Venus H$venH"
                )
            }
            "VSA_VATA_HRID_NETRA_MANASA" -> {
                val satH = saturnRow?.house ?: 1
                val moonH = moonRow?.house ?: 1
                val mercH = mercuryRow?.house ?: 1
                BphsLiveChartApplication(
                    verdictSanskrit = "वातहृन्नेत्रमानसविवेकः — शनिः (H$satH), चन्द्रः (H$moonH), बुधः (H$mercH) — दीपदानब्राह्मीघृतारोग्यसिद्धिः।",
                    verdictHindi = "वीरसिंहावलोक निर्णय: शनि (भाव $satH), चन्द्र (भाव $moonH) व बुध (भाव $mercH) के अनुसार नाड़ी-बल, नेत्र-तेज व मानसिक शान्ति हेतु दीपदान, ध्यान एवं ब्राह्मी/अश्वगन्धा रसायन हितकर हैं।",
                    verdictEnglish = "Vira Simhavaloka Neuro-Ocular Verdict: With Saturn in H$satH, Moon in H$moonH, and Mercury in H$mercH, temple lamp offerings (Dipa-dana), meditation, and Medhya Rasayanas (Brahmi/Ashwagandha) fortify nerves, eyes, and mind.",
                    badgeLabel = "Shani H$satH • Moon H$moonH • Budha H$mercH"
                )
            }
            "VSA_SANTANA_RASAYANA" -> {
                val gH = jupiterRow?.house ?: 1
                val fRow = findPlanet(parsed, fifthLord)
                BphsLiveChartApplication(
                    verdictSanskrit = "सन्तानरसायनतन्त्रम् — पञ्चमेशः $fifthLord (H${fRow?.house ?: 5}), गुरुः (H$gH) — आचाररसायनदीर्घायुः।",
                    verdictHindi = "वीरसिंहावलोक (सन्तान एवं रसायन) निर्णय: पञ्चमेश $fifthLord (भाव ${fRow?.house ?: 5}) एवं बृहस्पति (भाव $gH) वंश-वृद्धि व ओज के कारक हैं; सत्य, दान व दया रूपी 'आचार रसायन' सर्वव्याधिनाशक है।",
                    verdictEnglish = "Vira Simhavaloka Rasayana Verdict: 5th lord $fifthLord (H${fRow?.house ?: 5}) and Jupiter (H$gH) govern progeny and Ojas, crowned by King Virasimha's Achara Rasayana (truth, charity, and compassion).",
                    badgeLabel = "5L $fifthLord H${fRow?.house ?: 5} • Guru H$gH"
                )
            }

            // 22. BHADRABAHU SAMHITA
            "BBS_UTPATA_VRISHTI" -> {
                val venRasi = venusRow?.rasi?.sanskritName ?: ""
                val mercRasi = mercuryRow?.rasi?.sanskritName ?: ""
                val guruRasi = jupiterRow?.rasi?.sanskritName ?: ""
                BphsLiveChartApplication(
                    verdictSanskrit = "भद्रबाहुसंहिता-वृष्टिसुभिक्षम् — शुक्रः ($venRasi), बुधः ($mercRasi), गुरुः ($guruRasi) — सुभिक्षक्षेमयोगः।",
                    verdictHindi = "भद्रबाहुसंहिता (उत्पात एवं वृष्टि खण्ड) निर्णय: शुक्र ($venRasi), बुध ($mercRasi) और गुरु ($guruRasi) का समन्वय मेघ-गर्भ की पुष्टि, उत्तम वृष्टि, सुभिक्ष और धन-धान्य की समृद्धि दर्शाता है।",
                    verdictEnglish = "Bhadrabahu Samhita Meteorology Verdict: Venus in $venRasi, Mercury in $mercRasi, and Jupiter in $guruRasi support auspicious moisture conception, timely rainfall, and agricultural abundance (Subhiksha).",
                    badgeLabel = "Shukra $venRasi • Guru $guruRasi"
                )
            }
            "BBS_GRAHACHARA_YUDDHA" -> {
                val sud = SpecialistPhaseOneEngine.computeSudarshanaAndDrishti(parsed)
                val gyNote = sud.grahaYuddha.shastraNote
                BphsLiveChartApplication(
                    verdictSanskrit = "भद्रबाहु-ग्रहचारग्रहयुद्धम् — लग्नम् ${lagnaRasi.sanskritName}, अर्घकाण्डसौम्यबलम् — $gyNote",
                    verdictHindi = "भद्रबाहुसंहिता (ग्रहचार एवं अर्घकाण्ड) निर्णय: ${lagnaRasi.sanskritName} लग्न में शुभ ग्रहों (गुरु, शुक्र, बुध) का बल व्यापार एवं राष्ट्र-शान्ति के लिए अनुकूल है ($gyNote)।",
                    verdictEnglish = "Bhadrabahu Samhita Graha-Yuddha & Arghakanda Verdict: In ${lagnaRasi.sanskritName} Lagna, benefic planetary luster governs favorable trade and civic peace ($gyNote).",
                    badgeLabel = "Graha-Chara • ${lagnaRasi.sanskritName}"
                )
            }
            "BBS_YATRA_VIJAYA_SHAKUNA" -> {
                val lHouse = lagnaLordRow?.house ?: 1
                val sRow = findPlanet(parsed, seventhLord)
                val yayiStrong = lHouse in kendraTrikona
                BphsLiveChartApplication(
                    verdictSanskrit = "भद्रबाहु-यात्राविजयशकुनम् — लग्नेशः $lagnaLord (H$lHouse), सप्तमेशः $seventhLord (H${sRow?.house ?: 7}) — ${if (yayiStrong) "यातुर्ध्रुवविजयः" else "पौरबलसमन्वयः"}।",
                    verdictHindi = "भद्रबाहुसंहिता (यात्रा एवं विजय) निर्णय: लग्नेश $lagnaLord (भाव $lHouse) और सप्तमेश $seventhLord (भाव ${sRow?.house ?: 7}) की स्थिति ${if (yayiStrong) "अनुकूल पवन व अष्ट-मंगल शकुनों के साथ प्रस्थान करने वाले (यायी) की विजय" else "स्थिर नीति व रक्षात्मक पक्ष की प्रबलता"} दर्शाती है।",
                    verdictEnglish = "Bhadrabahu Samhita Yatra & Vijaya Verdict: Lagna lord $lagnaLord (H$lHouse) vs. 7th lord $seventhLord (H${sRow?.house ?: 7}) indicates ${if (yayiStrong) "decisive victory for the initiator (Yayi) with favorable wind and Ashta-Mangala omens" else "strength through defensive consolidation"}.",
                    badgeLabel = "1L $lagnaLord H$lHouse • 7L $seventhLord H${sRow?.house ?: 7}"
                )
            }
            "BBS_MAHA_SVAPNA" -> {
                val mRasi = moonRow?.rasi?.sanskritName ?: ""
                val gH = jupiterRow?.house ?: 1
                BphsLiveChartApplication(
                    verdictSanskrit = "भद्रबाहु-महास्वप्नाध्यायः — चन्द्रराशिः $mRasi, गुरुः (H$gH) — चतुर्दशमहास्वप्नराज्यश्रीसूचकः।",
                    verdictHindi = "भद्रबाहुसंहिता (महास्वप्नाध्याय) निर्णय: चन्द्र राशि $mRasi तथा भाव $gH में बृहस्पति के प्रभाव से चतुर्थ प्रहर/अरुणोदय के शुभ स्वप्न (गज, वृषभ, सिंह, लक्ष्मी, पूर्णकुम्भ, पद्म) शीघ्र राजश्री व प्रज्ञा देते हैं।",
                    verdictEnglish = "Bhadrabahu Samhita Maha-Svapna Verdict: With Moon in $mRasi and Jupiter in H$gH, fourth-watch and dawn dreams of the 14 Great Symbols (elephant, bull, lion, Lakshmi, lotus lake, brimming vase) manifest swift fortune.",
                    badgeLabel = "Maha-Svapna • Moon $mRasi"
                )
            }

            // 23. YUGA PURANA
            "YP_CHATURYUGA_DHARMA" -> {
                val ninthRasi = RasiInfo.fromNumber(((lagnaRasi.number - 1 + 8) % 12) + 1)
                val gH = jupiterRow?.house ?: 1
                BphsLiveChartApplication(
                    verdictSanskrit = "युगपुराण-धर्मचतुष्पादः — धर्मेशः ${ninthRasi.lord}, गुरुः (H$gH), जन्मनक्षत्रम् ${parsed.panchanga.nakshatra}।",
                    verdictHindi = "युगपुराण (गर्गसंहिता) निर्णय: आपकी कुण्डली में नवमेश (धर्मेश) ${ninthRasi.lord} तथा बृहस्पति (भाव $gH) धर्म के चार स्तम्भों—सत्य, तप, शौच और दया—की प्रबलता दर्शाते हैं।",
                    verdictEnglish = "Yuga Purana Dharma Verdict: 9th lord ${ninthRasi.lord} and Jupiter (H$gH) anchor the four pillars of Dharma (truth, austerity, purity, and compassion) in your chart.",
                    badgeLabel = "9L ${ninthRasi.lord} • Guru H$gH"
                )
            }
            "YP_KALI_GRAHACHARA" -> {
                val satRasi = saturnRow?.rasi?.sanskritName ?: ""
                val marsRasi = marsRow?.rasi?.sanskritName ?: ""
                BphsLiveChartApplication(
                    verdictSanskrit = "कलियुग-ग्रहचारविमर्शः — शनिः ($satRasi), भौमः ($marsRasi) — दानसत्यनामसङ्कीर्तनैर्दोषशान्तिः।",
                    verdictHindi = "युगपुराण (कलियुग खण्ड) निर्णय: शनि ($satRasi) और मंगल ($marsRasi) के गोचर/जन्म प्रभाव में गर्गोक्त 'दानमेकं कलौ प्रोक्तं' के अनुसार अन्नदान, सत्य और भगवन्नाम-स्मरण सर्वोच्च रक्षा-कवच हैं।",
                    verdictEnglish = "Yuga Purana Kali-Yuga Verdict: With Saturn in $satRasi and Mars in $marsRasi, Maharshi Garga's prescription of charity (Dana), truthfulness, and sacred remembrance neutralizes epochal turbulence.",
                    badgeLabel = "Shani $satRasi • Kuja $marsRasi"
                )
            }
            "YP_TISHYA_GURU_RENEWAL" -> {
                val sunRasi = sunRow?.rasi?.sanskritName ?: ""
                val moonRasi = moonRow?.rasi?.sanskritName ?: ""
                val guruRasi = jupiterRow?.rasi?.sanskritName ?: ""
                BphsLiveChartApplication(
                    verdictSanskrit = "तिष्यबृहस्पति-पुनरुदययोगः — सूर्यः ($sunRasi), चन्द्रः ($moonRasi), गुरुः ($guruRasi) — कृतयुगचेतनाभ्युदयः।",
                    verdictHindi = "युगपुराण (पुनरुदय खण्ड) निर्णय: सूर्य ($sunRasi), चन्द्र ($moonRasi) एवं गुरु ($guruRasi) का त्रिकोण/केन्द्र समन्वय आपके जीवन में सात्त्विक प्रज्ञा एवं आध्यात्मिक पुनरुदय का कारक है।",
                    verdictEnglish = "Yuga Purana Renewal Verdict: Sun ($sunRasi), Moon ($moonRasi), and Jupiter ($guruRasi) align to awaken Sattvic wisdom and spiritual renewal.",
                    badgeLabel = "Surya $sunRasi • Guru $guruRasi"
                )
            }

            // 24. NIRNAYASINDHU
            "NS_TITHI_VYAPTI" -> {
                val tithi = parsed.panchanga.tithi
                val vara = parsed.panchanga.vara
                BphsLiveChartApplication(
                    verdictSanskrit = "निर्णयसिन्धु-तिथिव्याप्तिः — जन्मतिथिः $tithi, वारः $vara, सूर्योदयः ${parsed.panchanga.sunrise}।",
                    verdictHindi = "निर्णयसिन्धु (प्रथम परिच्छेद) निर्णय: आपकी जन्म-तिथि '$tithi' एवं वार '$vara' (सूर्योदय ${parsed.panchanga.sunrise}) है; देवकर्म में पूर्वाह्ण/मध्याह्न और पितृकर्म में अपराह्न-व्यापिनी तिथि ग्राह्य है।",
                    verdictEnglish = "Nirnayasindhu Tithi-Vyapti Verdict: Your natal Tithi is $tithi on $vara (Sunrise ${parsed.panchanga.sunrise}); Deva rites follow Purvahna/Madhyahna Vyapti while Pitri rites require Aparahna Vyapti.",
                    badgeLabel = "$tithi • $vara"
                )
            }
            "NS_EKADASHI_PARVA" -> {
                val tithi = parsed.panchanga.tithi
                val star = parsed.panchanga.nakshatra
                BphsLiveChartApplication(
                    verdictSanskrit = "निर्णयसिन्धु-व्रतपर्वनिर्णयः — जन्मतिथिः $tithi, जन्मतारा $star — अरुणोदयशुद्धैकादशीमहापर्वसिद्धिः।",
                    verdictHindi = "निर्णयसिन्धु (द्वितीय परिच्छेद) निर्णय: जन्मतिथि '$tithi' एवं नक्षत्र '$star' के अनुसार दशमी-वेध रहित अरुणोदय-शुद्धा एकादशी तथा नक्षत्र-युत जयन्ती व्रत आपके लिए विशेष फलदायी हैं।",
                    verdictEnglish = "Nirnayasindhu Vrata Verdict: Aligned with your natal Tithi ($tithi) and Nakshatra ($star), observing Arunodaya-pure Ekadashi (free of Dashami vedha) and Jayanti Vratas multiplies spiritual merit.",
                    badgeLabel = "Vrata • $tithi ($star)"
                )
            }
            "NS_MAHALAYA_SHRADDHA" -> {
                val tithi = parsed.panchanga.tithi
                val sunRasi = sunRow?.rasi?.sanskritName ?: ""
                BphsLiveChartApplication(
                    verdictSanskrit = "निर्णयसिन्धु-महालयश्राद्धम् — जन्मतिथिः $tithi, सूर्यराशिः $sunRasi — अपराह्णकुतपकालतर्पणसिद्धिः।",
                    verdictHindi = "निर्णयसिन्धु (तृतीय परिच्छेद) निर्णय: महालय (पितृपक्ष) में अपराह्न-व्यापिनी तिथि तथा दिन के ८वें मुहूर्त 'कुतप काल' में किया गया पितृ-तर्पण व अन्नदान वंश की उन्नति करता है।",
                    verdictEnglish = "Nirnayasindhu Mahalaya Verdict: During the 16-day Mahalaya Pitri-Paksha, performing Tarpana and charity during the 8th Muhurta (Kutapa Kala) within Aparahna confers ancestral blessings.",
                    badgeLabel = "Mahalaya • Kutapa (8th Muhurta)"
                )
            }
            "NS_SAMSKARA_SHUDDHI" -> {
                val gCombust = jupiterRow?.isCombust == true
                val vCombust = venusRow?.isCombust == true
                val purityNote = if (!gCombust && !vCombust) "गुरु-शुक्रौ उदितौ (संस्कारशुद्धिकरौ)" else "गुरु/शुक्रमौढ्यविमर्शः"
                BphsLiveChartApplication(
                    verdictSanskrit = "निर्णयसिन्धु-संस्कारशुद्धिः — गुरुः (${jupiterRow?.rasi?.sanskritName ?: ""}), शुक्रः (${venusRow?.rasi?.sanskritName ?: ""}) — $purityNote।",
                    verdictHindi = "निर्णयसिन्धु (संस्कार निर्णय): आपकी कुण्डली में गुरु और शुक्र की स्थिति ($purityNote) के अनुसार अधिकमास एवं गुरु-शुक्रास्त से मुक्त काल में किए गए संस्कार पूर्ण सिद्धि देते हैं।",
                    verdictEnglish = "Nirnayasindhu Samskara Purity Verdict: With Jupiter in ${jupiterRow?.rasi?.sanskritName ?: ""} and Venus in ${venusRow?.rasi?.sanskritName ?: ""} ($purityNote), electing rites outside Adhikamasa and heliacal combustion ensures auspiciousness.",
                    badgeLabel = "Guru-Shukra Shuddhi"
                )
            }

            // 25. DEVA KERALAM (CHANDRAKALA NADI)
            "DK_NADI_150_AMSHA" -> {
                val degText = parsed.lagnaDegreeFormatted.takeWhile { it.isDigit() || it == '.' }
                val lagnaDeg = degText.toDoubleOrNull() ?: (moonRow?.degreeInSign ?: 12.4)
                val rawAmsha = ((lagnaDeg / 0.2).toInt().coerceIn(0, 149)) + 1
                val nadiAmshaNum = when (lagnaRasi.number) {
                    1, 4, 7, 10 -> rawAmsha
                    2, 5, 8, 11 -> 151 - rawAmsha
                    else -> ((rawAmsha + 74) % 150) + 1
                }
                BphsLiveChartApplication(
                    verdictSanskrit = "देवकेरल-चन्द्रकलानाड्यंशः — लग्नम् ${lagnaRasi.sanskritName}, नाड्यंशसंख्या #$nadiAmshaNum / १५० (१२-कलामानम्)।",
                    verdictHindi = "देवकेरलम् (चन्द्रकला नाडी) निर्णय: आपकी ${lagnaRasi.sanskritName} लग्न कुण्डली १५० नाड्यंशों में से नाड्यंश संख्या #$nadiAmshaNum (०°१२' कला सूक्ष्म विभाग) में उदित है।",
                    verdictEnglish = "Deva Keralam 150-Nadi Verdict: Your ${lagnaRasi.sanskritName} Ascendant falls in Nadi-Amsha #$nadiAmshaNum out of 150 (0°12' arc division following Chara/Sthira/Dvisvabhava order).",
                    badgeLabel = "${lagnaRasi.sanskritName} • Nadi-Amsha #$nadiAmshaNum/150"
                )
            }
            "DK_RASI_TULYA_NAVAMSA" -> {
                val lagnaLordNav = lagnaLordRow?.navamsaRasi ?: parsed.navamsaLagnaRasi
                val houseInD1 = ((lagnaLordNav.number - lagnaRasi.number + 12) % 12) + 1
                BphsLiveChartApplication(
                    verdictSanskrit = "देवकेरल-राशितुल्यनवांशः — लग्नेशः $lagnaLord नवांशे ${lagnaLordNav.sanskritName} (लग्नात् $houseInD1-भावे), भाग्येशः $ninthLord, कर्मेशः $tenthLord।",
                    verdictHindi = "देवकेरलम् (राशि-तुल्य-नवांश) निर्णय: लग्नेश $lagnaLord नवांश में ${lagnaLordNav.sanskritName} राशि में है, जो जन्मलग्न से $houseInD1-वें भाव में पड़कर भाग्येश $ninthLord व कर्मेश $tenthLord के साथ सूक्ष्म नाडी-फल देता है।",
                    verdictEnglish = "Deva Keralam Rasi-Tulya-Navamsa Verdict: Lagna lord $lagnaLord occupies ${lagnaLordNav.sanskritName} in D-9, projecting onto House $houseInD1 from natal Lagna alongside 9L $ninthLord and 10L $tenthLord.",
                    badgeLabel = "1L D-9 → H$houseInD1 (${lagnaLordNav.sanskritName})"
                )
            }
            "DK_DASHA_GOCHARA_LOCK" -> {
                val activeMaha = parsed.dashas.firstOrNull { it.isCurrent } ?: parsed.dashas.firstOrNull()
                val mdLord = activeMaha?.lord ?: lagnaLord
                val mdRow = findPlanet(parsed, mdLord)
                val mdRasi = mdRow?.rasi?.sanskritName ?: lagnaRasi.sanskritName
                val mdNav = mdRow?.navamsaRasi?.sanskritName ?: parsed.navamsaLagnaRasi.sanskritName
                BphsLiveChartApplication(
                    verdictSanskrit = "देवकेरल-दशागोचरसन्धानम् — दशानाथः $mdLord (राशिः $mdRasi, नवांशः $mdNav) — गोचरगुरुत्रिकोणकाले महाभाग्योदयः।",
                    verdictHindi = "देवकेरलम् (दशा-गोचर सन्धान) निर्णय: वर्तमान दशानाथ $mdLord की जन्मराशि ($mdRasi) अथवा नवांश ($mdNav) के त्रिकोण (१, ५, ९) या सप्तम में जब गोचर का गुरु आता है, तब भाग्योदय घटित होता है।",
                    verdictEnglish = "Deva Keralam Dasha-Gochara Verdict: During your active $mdLord Dasha, major fulfillments trigger when transiting Jupiter trines or aspects $mdLord's Rasi ($mdRasi) or Navamsa ($mdNav).",
                    badgeLabel = "MD $mdLord ($mdRasi / D-9 $mdNav)"
                )
            }
            "DK_NADI_YOGA_SHANTI" -> {
                val gH = jupiterRow?.house ?: 1
                val vH = venusRow?.house ?: 1
                val mH = mercuryRow?.house ?: 1
                BphsLiveChartApplication(
                    verdictSanskrit = "देवकेरल-नाडीयोगशान्तिः — गुरुः (H$gH), शुक्रः (H$vH), बुधः (H$mH) — कुलदैवतपूजामृत्युञ्जयजपाभ्यां कल्याणम्।",
                    verdictHindi = "देवकेरलम् (योग एवं शान्ति) निर्णय: गुरु (भाव $gH), शुक्र (भाव $vH) एवं बुध (भाव $mH) प्रज्ञा और लक्ष्मी योग बनाते हैं तथा दशा-सन्धि में कुलदेवता पूजन व महामृत्युंजय जप रक्षा करते हैं।",
                    verdictEnglish = "Deva Keralam Nadi Yoga & Shanti Verdict: Jupiter (H$gH), Venus (H$vH), and Mercury (H$mH) confer wisdom and prosperity, while Kula-Daivata worship protects across Dasha-Sandhi junctions.",
                    badgeLabel = "Guru H$gH • Shukra H$vH • Budha H$mH"
                )
            }

            // 26. RATNA JYOTISHA SANGRAHA
            "RJS_NAVARATNA_GRAHA" -> {
                val gemMap = mapOf(
                    "Sun" to "Manikya (माणिक्य / Ruby)",
                    "Moon" to "Mukta (मुक्ता / Pearl)",
                    "Mars" to "Pravala (प्रवाल / Red Coral)",
                    "Mercury" to "Marakata (मरकत / Emerald)",
                    "Jupiter" to "Pushparaga (पुष्पराग / Yellow Sapphire)",
                    "Venus" to "Vajra (वज्र / Diamond)",
                    "Saturn" to "Nilam (इन्द्रनील / Blue Sapphire)"
                )
                val lagnaGem = gemMap[lagnaLord] ?: "Manikya (Ruby)"
                BphsLiveChartApplication(
                    verdictSanskrit = "रत्नज्योतिषसंग्रहः — लग्नेशः $lagnaLord, मुख्यरत्नम् $lagnaGem।",
                    verdictHindi = "रत्नज्योतिष संग्रह (नवरत्न विधान) निर्णय: आपके लग्नेश '$lagnaLord' का शास्त्रीय महारत्न '$lagnaGem' है, जो ओज, आरोग्य एवं आत्मबल प्रदान करता है।",
                    verdictEnglish = "Ratna Jyotisha Sangraha Navaratna Verdict: For your Ascendant lord $lagnaLord, the primary classical gemstone is $lagnaGem.",
                    badgeLabel = "1L $lagnaLord • ${lagnaGem.substringBefore(" ")}"
                )
            }
            "RJS_PARIKSHA_GUNA_DOSHA" -> {
                val ninthRasi = RasiInfo.fromNumber(((lagnaRasi.number - 1 + 8) % 12) + 1)
                BphsLiveChartApplication(
                    verdictSanskrit = "रत्नपरीक्षाविवेकः — स्निग्धं गुरु स्वच्छमरेखमव्रणं तेजोयुतं रत्नं भाग्येशाय (${ninthRasi.lord}) शुभदम्।",
                    verdictHindi = "रत्नज्योतिष संग्रह (गरुडपुराण व बृहत्संहिता परीक्षा): लग्नेश $lagnaLord एवं भाग्येश ${ninthRasi.lord} हेतु त्रास, व्रण, काकपद व बिन्दु दोष से रहित स्निग्ध एवं तेजस्वी रत्न ही धारण करें।",
                    verdictEnglish = "Ratna Jyotisha Quality Verdict: For Lagna lord $lagnaLord and 9th lord ${ninthRasi.lord}, select only a lustrous, heavy, transparent, unblemished stone free of cracks (Trasa) and dark spots (Bindu).",
                    badgeLabel = "5 Ratna-Gunas • Zero Dosha"
                )
            }
            "RJS_TRIKONA_DHARANA" -> {
                val fifthRasi = RasiInfo.fromNumber(((lagnaRasi.number - 1 + 4) % 12) + 1)
                val ninthRasi = RasiInfo.fromNumber(((lagnaRasi.number - 1 + 8) % 12) + 1)
                val sixthRasi = RasiInfo.fromNumber(((lagnaRasi.number - 1 + 5) % 12) + 1)
                val eighthRasi = RasiInfo.fromNumber(((lagnaRasi.number - 1 + 7) % 12) + 1)
                BphsLiveChartApplication(
                    verdictSanskrit = "त्रिकोणरत्नचयनम् — धार्याः लग्नेशः ($lagnaLord), पञ्चमेशः (${fifthRasi.lord}), भाग्येशः (${ninthRasi.lord}); त्याज्यौ ६/८-नाथौ (${sixthRasi.lord}/${eighthRasi.lord})।",
                    verdictHindi = "रत्नज्योतिष संग्रह (त्रिकोण नियम) निर्णय: आपकी ${lagnaRasi.sanskritName} लग्न कुण्डली में लग्नेश ($lagnaLord), पञ्चमेश (${fifthRasi.lord}) और नवमेश (${ninthRasi.lord}) के रत्न धारणीय हैं; षष्ठेश (${sixthRasi.lord}) व अष्टमेश (${eighthRasi.lord}) के लिए केवल जप-दान करें।",
                    verdictEnglish = "Ratna Jyotisha Trinal Selection Verdict: For ${lagnaRasi.sanskritName} Ascendant, wear gemstones of 1L ($lagnaLord), 5L (${fifthRasi.lord}), and 9L (${ninthRasi.lord}); pacify 6L (${sixthRasi.lord}) and 8L (${eighthRasi.lord}) via mantra and charity rather than gems.",
                    badgeLabel = "Wear 1L/5L/9L ($lagnaLord/${fifthRasi.lord}/${ninthRasi.lord})"
                )
            }
            "RJS_AYURVEDA_UPARATNA" -> {
                val ninthRasi = RasiInfo.fromNumber(((lagnaRasi.number - 1 + 8) % 12) + 1)
                val uparatnaMap = mapOf(
                    "Sun" to "Red Garnet (सूर्यकान्त) & Bilva-Mula",
                    "Moon" to "Moonstone (चन्द्रकान्त) & Khirni-Mula",
                    "Mars" to "Carnelian (मूँगिया) & Anantamula",
                    "Mercury" to "Peridot (पेरिडॉट) & Vidhara-Mula",
                    "Jupiter" to "Citrine (सुनहला) & Haridra/Kadali-Mula",
                    "Venus" to "Sphatika/Opal (स्फटिक) & Sarpunkha-Mula",
                    "Saturn" to "Amethyst/Iolite (नीली) & Shami-Mula"
                )
                val upa = uparatnaMap[ninthRasi.lord] ?: "Sphatika & Bilva-Mula"
                BphsLiveChartApplication(
                    verdictSanskrit = "रसजलनिधि-भावप्रकाशोपरत्नम् — भाग्येशः ${ninthRasi.lord}, उपरत्नमूलिका $upa।",
                    verdictHindi = "रत्नज्योतिष संग्रह (रसजलनिधि एवं भावप्रकाश) निर्णय: भाग्येश ${ninthRasi.lord} के लिए महारत्न के विकल्प रूप में '$upa' धारण करना ओज, मेधा एवं स्वास्थ्य के लिए उत्तम है।",
                    verdictEnglish = "Ratna Jyotisha Upratna & Mulika Verdict: For your 9th lord ${ninthRasi.lord}, the classical Upratna and herbal root alternative is $upa.",
                    badgeLabel = "9L ${ninthRasi.lord} • ${upa.substringBefore(" ")}"
                )
            }
            else -> {
                BphsLiveChartApplication(
                    verdictSanskrit = "लग्नम् ${lagnaRasi.sanskritName} (लग्नेशः $lagnaLord, कर्मेशः $tenthLord) — शास्त्रोक्तफलसक्रियता।",
                    verdictHindi = "आपकी ${lagnaRasi.sanskritName} लग्न कुण्डली में लग्नेश $lagnaLord एवं दशमेश $tenthLord के अनुसार यह शास्त्रीय सूत्र सक्रिय है।",
                    verdictEnglish = "Active in your ${lagnaRasi.sanskritName} ($lagnaSign) Ascendant chart via Lagna lord $lagnaLord and 10th lord $tenthLord.",
                    badgeLabel = "${lagnaRasi.sanskritName} • $lagnaLord"
                )
            }
        }
    }

    private fun findPlanet(parsed: ParsedHoroscope, name: String): GrahaPosition? =
        parsed.grahas.firstOrNull { it.name.equals(name, ignoreCase = true) }
}
