package com.example.data.model

import com.example.data.local.SarvarthaChintamaniShlokaEntity

enum class SarvarthaChintamaniDomainFilter(
    val code: String,
    val title: String
) {
    ALL("ALL", "All 16 Adhyayas • सम्पूर्ण सर्वार्थचिन्तामणिः"),
    FUNDAMENTALS_VARGA("FUNDAMENTALS_VARGA", "Ch. 1 • Rasi, Graha & Dashavarga Dignities"),
    BHAVA_1_2_3("BHAVA_1_2_3", "Ch. 2–4 • Houses 1, 2 & 3 (Tanu • Dhana • Sahaja)"),
    BHAVA_4_5_6("BHAVA_4_5_6", "Ch. 4–6 • Houses 4, 5 & 6 (Sukha • Putra • Ripu)"),
    BHAVA_7_8("BHAVA_7_8", "Ch. 6–7 • Houses 7 & 8 (Kalatra • Ayurdaya & Mrityu)"),
    BHAVA_9_10("BHAVA_9_10", "Ch. 8–9 • Houses 9 & 10 (Bhagya • Karma & Raja Yoga)"),
    BHAVA_11_12("BHAVA_11_12", "Ch. 9 • Houses 11 & 12 (Labha • Vyaya & Moksha)"),
    DASHA_PHALA_TIMING("DASHA_PHALA_TIMING", "Ch. 10–16 • Graha Dashaphala, Sub-Periods & Timing")
}

/**
 * Authoritative Trilingual Corpus (Sanskrit + IAST, Hindi & English) of
 * Acharya Venkatesha Daivajna's **Sarvartha Chintamani (सर्वार्थचिन्तामणिः)**
 * — "The Wish-Fulfilling Gem of All Astrological Meanings: House-by-House Results, Longevity and Dashas"
 * (16 Adhyayas, ~1,650 Shlokas) — with real-time Natal Chart evaluation across all 12 Bhavas,
 * Navamsa Dispositors (Bhavecha-Navamsapa), Dashavarga Dignities, Ayurdaya Longevity & Vimshottari Dashaphala.
 */
object SarvarthaChintamaniCanonicalCorpus {

    fun getSeedVerses(): List<SarvarthaChintamaniShlokaEntity> = listOf(
        // =========================================================================================
        // SKANDHA I: PRATHAMA_SHADBHAVA (Adhyayas 1 to 5 — Fundamentals & Houses 1 to 6)
        // =========================================================================================
        SarvarthaChintamaniShlokaEntity(
            id = 1,
            skandhaCode = "PRATHAMA_SHADBHAVA",
            chapterNumber = 1,
            verseReference = "Adhyaya 1 • Shlokas 1–108",
            domainCategory = "FUNDAMENTALS_VARGA",
            titleSanskrit = "१. संज्ञाध्यायः — श्रीवेङ्कटेशमङ्गलाचरणं राशिग्रहदशवर्गपारिजातादिबलनिरूपणम्",
            titleHindi = "अध्याय १: संज्ञाध्याय — श्रीवेंकटेश मंगलाचरण, राशि-ग्रह स्वरूप एवं दशवर्ग (पारिजात-गोपुर-सिंहासन) बल",
            titleEnglish = "Adhyaya 1: Sanjna-Adhyaya — Invocation to Lord Venkateshwara, Rasi/Graha Natures & Dashavarga Dignities",
            shlokaSanskrit = """
                श्रीमद्वेङ्कटशैलवल्लभपदद्वन्द्वारविन्दं भजे
                यत्पादाम्बुजरेणवः श्रुतिशिरःसीमन्तसिन्दूरिताः।
                अज्ञानतिमिरध्वंसं कुर्वन्त्यखिलदेहिनाम्
                सर्वार्थचिन्तामणिना जातकं क्रियते मया॥ १.१॥
                पारिजातलताप्रसूनसदृशं वर्गोत्तमं शोभनं
                द्विवर्गे परिजातसंज्ञमुदितं त्रौ चोत्तमं कीर्तितम्।
                गोपुराख्यं चतुर्वर्गे पञ्चवर्गे तु सिंहासनं
                षट्सु पारावतं प्रोक्तं देवलोकं च सप्तसु॥ १.६४॥
                Iast: śrīmadvēṅkaṭaśailavallabhapadadvandvāravindaṃ bhajē
                yatpādāmbujarēṇavaḥ śrutiśiraḥsīmantasindūritāḥ |
                pārijātalatāprasūnasadṛśaṃ vargōttamaṃ śōbhanaṃ
                dvivargē parijātasaṃjñamuditaṃ trau cōttamaṃīrtitam ||
            """.trimIndent(),
            arthHindi = """
                भावार्थ (आचार्य वेंकटेश दैवज्ञ): मैं तिरुमला श्रीवेंकटशैल के स्वामी भगवान् श्रीवेंकटेश्वर के चरणकमलों की वन्दना करता हूँ, जिनके चरण-रज उपनिषदों के सीमन्त के सिन्दूर हैं और समस्त प्राणियों के अज्ञान-अन्धकार का नाश करते हैं। उन्हीं की कृपा से मैं ज्योतिष के समस्त अर्थों को प्रकाशित करने वाले 'सर्वार्थचिन्तामणि' नामक जातक-ग्रन्थ की रचना करता हूँ।
                • सर्वार्थचिन्तामणि का मूल सूत्र (दशवर्ग एवं नवांश-स्वामी सिद्धांत): किसी भी भाव का फल केवल राशि-चक्र से नहीं, अपितु भावेश जिस नवांश (D-9) में स्थित हो उसके स्वामी (नवांशेश) तथा दशवर्ग बल से निर्धारित होता है: २ शुभ वर्ग = पारिजात, ३ = उत्तम, ४ = गोपुर, ५ = सिंहासन, ६ = पारावत, ७ = देवलोक, ८ = ब्रह्मलोक एवं ९ = ऐरावत। वर्गोत्तम या स्व-नवांशस्थ ग्रह पूर्ण राजयोग फल देता है।
            """.trimIndent(),
            meaningEnglish = """
                Translation & Commentary (Acharya Venkatesha Daivajna): "I bow to the lotus feet of Lord Sri Venkateshwara, Lord of Venkatachala, whose sacred dust adorns the crown of the Upanishads and dispels the darkness of ignorance in all beings; by His grace I compose this 'Sarvartha Chintamani' (Wish-Fulfilling Gem of All Meanings)."
                • Signature Sarvartha Chintamani Methodology: Venkatesha Daivajna establishes two foundational keys used throughout all 16 chapters:
                1. The Navamsa Dispositor Rule (Bhavesha-Navamsapa): Every house lord's true fruit is unlocked by the lord of the Navamsa (D-9) sign it occupies, its Shadbala, and its Avastha.
                2. Dashavarga Dignity Ladder: 2 benefic Vargas = Parijata, 3 = Uttama, 4 = Gopura, 5 = Simhasana, 6 = Paravata, 7 = Devaloka, 8 = Brahmaloka, 9 = Airavata. A Vargottama planet acts like a celestial wish-fulfilling tree.
            """.trimIndent(),
            chartRuleKey = "SC_CH1_FUNDAMENTALS_VARGA"
        ),

        SarvarthaChintamaniShlokaEntity(
            id = 2,
            skandhaCode = "PRATHAMA_SHADBHAVA",
            chapterNumber = 2,
            verseReference = "Adhyaya 2 • Shlokas 1–128",
            domainCategory = "BHAVA_1_2_3",
            titleSanskrit = "२. प्रथमभावफलम् (तनुभावः) — लग्नेशनवांशेशबलं देहसौख्यं कीर्तियोगश्च",
            titleHindi = "अध्याय २: प्रथम भाव (तनु भाव) फल — लग्नेश, नवांशेश, देह-आरोग्य, रूप एवं आत्मबल",
            titleEnglish = "Adhyaya 2: First House (Tanu Bhava) Results — Lagna Lord, Navamsa Dispositor, Vitality, Fame & Character",
            shlokaSanskrit = """
                लग्नेशे केन्द्रकोणस्थे स्वोच्चमित्रस्ववर्गगे।
                शुभग्रहयुते दृष्टे देहसौख्यं महद्यशः॥ २.४॥
                लग्नेशस्य नवांशेशो बली केन्द्रत्रिकोणगः।
                पारिजातादिवर्गस्थो जातो राजाथवा धनी॥ २.१९॥
                लग्नाधिपे षष्ठरिःफाष्टमस्थे पापान्विते दुर्बलदेहाभाजः।
                तदंशनाथे शुभवर्गयुक्ते कालं गते सौख्यमुपैति जातः॥ २.३५॥
                Iast: lagnēśē kēndrakōṇasthē svōccamitrasvavargagē |
                śubhagrahayutē dṛṣṭē dēhasaukhyaṃ mahadyaśaḥ ||
                lagnēśasya navāṃśēśō balī kēndratrikōṇagaḥ |
                pārijātādivargasthō jātō rājāthavā dhanī ||
            """.trimIndent(),
            arthHindi = """
                भावार्थ (प्रथम भाव — तनु, रूप एवं कीर्ति):
                १. देह-सौख्य एवं महायश: यदि लग्नेश केंद्र (१, ४, ७, १०) या त्रिकोण (५, ९) में अपनी उच्च राशि, स्वराशि या मित्र राशि में स्थित हो और शुभ ग्रहों से युक्त या दृष्ट हो, तो जातक दीर्घायु, तेजस्वी, उत्तम स्वास्थ्य और महायश से युक्त होता है।
                २. लग्नेश का नवांशेश (सर्वार्थचिन्तामणि विशेष सूत्र): यदि लग्नेश जिस नवांश में बैठा है उसका स्वामी (नवांशेश) बलवान् होकर केंद्र/त्रिकोण में पारिजात या गोपुर आदि वर्ग में हो, तो जातक राजा के समान ऐश्वर्यशाली या महाधनी होता है।
                ३. उत्तरार्ध भाग्योदय: यदि लग्नेश ६, ८, १२ भाव में पीड़ित हो तो प्रारंभिक जीवन में स्वास्थ्य या संघर्ष रहता है, किंतु यदि उसका नवांशेश शुभ वर्ग में बलवान् हो तो युवावस्था के बाद जातक निश्चय ही सुख और प्रतिष्ठा प्राप्त करता है।
            """.trimIndent(),
            meaningEnglish = """
                Translation & Commentary (House 1 — Tanu Bhava):
                1. Radiant Health & Renown: When the Lagna Lord occupies a Kendra (1, 4, 7, 10) or Trikona (5, 9) in exaltation, own sign, or friendly Varga, conjoined or aspected by benefics, the native enjoys robust physical constitution, noble bearing, and enduring fame.
                2. Navamsa Dispositor of Lagna Lord: Even more decisively, if the Navamsa dispositor of the Ascendant Lord is strong in a Kendra/Trikona and attains Parijata, Uttama, or Gopura Varga, the native rises to sovereign stature or abundant wealth.
                3. Second-Half Rise: If the Lagna Lord falls in the 6th, 8th, or 12th house but its D-9 Navamsa dispositor is strong in benefic Vargas, early struggles give way to flourishing health and prosperity later in life.
            """.trimIndent(),
            chartRuleKey = "SC_CH2_TANU_BHAVA_1"
        ),

        SarvarthaChintamaniShlokaEntity(
            id = 3,
            skandhaCode = "PRATHAMA_SHADBHAVA",
            chapterNumber = 3,
            verseReference = "Adhyaya 3 • Shlokas 1–146",
            domainCategory = "BHAVA_1_2_3",
            titleSanskrit = "३. द्वितीयभावफलम् (धनभावः) — धनेशगुरुलक्ष्मीयोगाः वाक्पाटवं नेत्रबलं च",
            titleHindi = "अध्याय ३: द्वितीय भाव (धन एवं वाणी भाव) फल — धनेश-नवांशेश, कोष-वृद्धि, वाक्-सिद्धि एवं कुटुम्ब सुख",
            titleEnglish = "Adhyaya 3: Second House (Dhana Bhava) Results — Wealth Yogas, Speech Eloquence, Family & Vision",
            shlokaSanskrit = """
                धनेशे लाभगे वापि लाभेशे धनराशिगे।
                उभौ केन्द्रत्रिकोणस्थौ महाधनसमन्वितः॥ ३.११॥
                कुटुम्बनाथे शुभवर्गसंस्थे जीवेन शुक्रेण युतेक्षिते वा।
                वाग्मी सदा सत्यरतश्च जातो विद्याविनोदेन धनानि भुङ्क्ते॥ ३.३८॥
                धनेशांशकनाथो वा गुरुर्वा गोपुरांशके।
                निधिप्राप्तिं करोत्येव दशायां स्वे न संशयः॥ ३.६२॥
                Iast: dhanēśē lābhagē vāpi lābhēśē dhanarāśigē |
                ubhau kēndratrikōṇasthau mahādhanasamanvitaḥ ||
                kuṭumbanāthē śubhavargasaṃsthē jīvēna śukrēṇa yutēkṣitē vā |
                vāgmī sadā satyarataśca jātō vidyāvinōdēna dhanāni bhuṅktē ||
            """.trimIndent(),
            arthHindi = """
                भावार्थ (द्वितीय भाव — धन, कुटुम्ब एवं वाणी):
                १. महाधन योग: जब द्वितीयेश (धनेश) ११वें (लाभ) भाव में हो अथवा एकादशेश २रे भाव में हो (परिवर्तन योग), या दोनों केंद्र-त्रिकोण में एक साथ स्थित हों, तो जातक अपार धन-सम्पत्ति अर्जित करता है।
                २. वाक्-पाटव एवं विद्वत्ता से धन: यदि द्वितीयेश शुभ वर्गों में स्थित होकर बृहस्पति या शुक्र से युक्त/दृष्ट हो, तो जातक मधुरभाषी, सत्यवादी, शास्त्रज्ञ और अपनी वाणी व विद्या के बल पर धन कमाने वाला होता है।
                ३. निधि-प्राप्ति (अक्षय कोष) सूत्र: यदि धनेश का नवांशेश तथा धन-कारक बृहस्पति गोपुर या सिंहासन अंश में बलवान् हों, तो उनकी दशा-अन्तर्दशा में जातक को निश्चय ही भूमिगत निधि या अकस्मात् विशाल कोष की प्राप्ति होती है।
            """.trimIndent(),
            meaningEnglish = """
                Translation & Commentary (House 2 — Dhana, Kutumba & Vak Bhava):
                1. Maha-Dhana Parivartana & Kendra-Kona Yoga: When the 2nd Lord occupies the 11th house or the 11th Lord occupies the 2nd house, or both join in a Kendra or Trikona, the native accumulates immense wealth.
                2. Eloquence & Scholarly Fortune: If the 2nd Lord is in benefic Vargas and conjoined or aspected by Jupiter or Venus, the native is truthful, eloquent in assembly, and earns wealth through scholarship, advisory roles, and refined speech.
                3. Treasury Activation in Dasha: When the Navamsa dispositor of the 2nd Lord and Karaka Jupiter attain Gopura or Simhasana dignity, their Dasha-Bhukti bestows sudden treasury gains and lasting family prosperity.
            """.trimIndent(),
            chartRuleKey = "SC_CH3_DHANA_BHAVA_2"
        ),

        SarvarthaChintamaniShlokaEntity(
            id = 4,
            skandhaCode = "PRATHAMA_SHADBHAVA",
            chapterNumber = 4,
            verseReference = "Adhyaya 4 • Part I (Shlokas 1–84)",
            domainCategory = "BHAVA_1_2_3",
            titleSanskrit = "४क. तृतीयभावफलम् (सहजभावः) — विक्रमभ्रातृसौख्यं धैर्यं कर्णबलं च",
            titleHindi = "अध्याय ४ (प्रथम खण्ड): तृतीय भाव (सहज-पराक्रम भाव) फल — भ्रातृ-सुख, शौर्य, धैर्य एवं उपचय सिद्धि",
            titleEnglish = "Adhyaya 4 (Part I): Third House (Sahaja Bhava) Results — Courage, Siblings, Initiative & Upachaya Growth",
            shlokaSanskrit = """
                तृतीयपे भौमयुते निरीक्षिते स्ववर्गगे साहसवान् महाबलः।
                भ्रातृप्रियः स्वात्मभुजार्जितां श्रियं भुनक्ति नित्यं समरे जयी भवेत्॥ ४.९॥
                सहजेशे शुभक्षेत्रे कारकेण समन्विते।
                दीर्घायुषः सहोदराः सौभ्रात्रं च विवर्धते॥ ४.२४॥
                Iast: tṛtīyapē bhaumayutē nirīkṣitē svavargagē sāhasavān mahābalaḥ |
                bhrātṛpriyaḥ svātmabhujārjitāṃ śriyaṃ bhunakti nityaṃ samarē jayī bhavēt ||
            """.trimIndent(),
            arthHindi = """
                भावार्थ (तृतीय भाव — पराक्रम एवं सहोदर):
                १. स्वभुजार्जित लक्ष्मी: यदि तृतीयेश (सहजेश) स्ववर्ग या शुभ वर्ग में हो और कारक मंगल से युक्त या दृष्ट हो, तो जातक अदम्य साहसी, महापराक्रमी, भाइयों का प्रिय और अपने बाहुबल व उद्यम से स्वयं की लक्ष्मी अर्जित करने वाला होता है।
                २. भ्रातृ-सुख एवं संवाद कौशल: तृतीयेश और मंगल दोनों के बलवान् होने पर सहोदर भाई-बहन दीर्घायु एवं उन्नतिशील होते हैं तथा जातक लेखन, संचार, संगीत और नेतृत्व में अद्वितीय सफलता पाता है।
            """.trimIndent(),
            meaningEnglish = """
                Translation & Commentary (House 3 — Sahaja & Vikrama Bhava):
                1. Self-Made Enterprise & Valor: When the 3rd Lord occupies its own or benefic Vargas and is conjoined or aspected by Karaka Mars, the native possesses extraordinary courage, commands loyal siblings and allies, and enjoys wealth earned through personal initiative.
                2. Sibling Harmony & Skill: When both the 3rd Lord and Mars are strong in D-1 and D-9, siblings thrive and the native excels in communication, strategy, fine arts, and decisive execution.
            """.trimIndent(),
            chartRuleKey = "SC_CH4A_SAHAJA_BHAVA_3"
        ),

        SarvarthaChintamaniShlokaEntity(
            id = 5,
            skandhaCode = "PRATHAMA_SHADBHAVA",
            chapterNumber = 4,
            verseReference = "Adhyaya 4 • Part II (Shlokas 85–196)",
            domainCategory = "BHAVA_4_5_6",
            titleSanskrit = "४ख. चतुर्थभावफलम् (सुखभावः) — मातृभूमिगृहवाहनविद्यासौख्ययोगाः",
            titleHindi = "अध्याय ४ (द्वितीय खण्ड): चतुर्थ भाव (सुख, माता, भूमि, प्रासाद एवं वाहन भाव) फल",
            titleEnglish = "Adhyaya 4 (Part II): Fourth House (Sukha Bhava) Results — Mother, Landed Estates, Palatial Homes, Vehicles & Learning",
            shlokaSanskrit = """
                सुखेशे केन्द्रकोणस्थे शुक्रेन्दुगुरुसंयुते।
                अनेकवाहनैर्युक्तः प्रासादभवनाधिपः॥ ४.१०२॥
                चतुर्थनाथे स्वगृहोच्चसंस्थे तदंशनाथे गोपुरादिवर्गे।
                मातुः सुखं भूमिसुवर्णलाभं बन्धुप्रियत्वं लभते मनुष्यः॥ ४.१२८॥
                पापग्रहे बन्धुगते विवर्जिते शुभैस्तदीशे रिपुरन्ध्ररिःफगे।
                स्वदेशत्यागो गृहवाहनक्षतिः सुखस्य हानिं कथयन्ति सूरयः॥ ४.१५४॥
                Iast: sukhēśē kēndrakōṇasthē śukrēndugurusaṃyutē |
                anēkavāhanairyuktaḥ prāsādabhavanādhipaḥ ||
                caturthanāthē svagṛhōccasaṃsthē tadaṃśanāthē gōpurādivargē |
                mātuḥ sukhaṃ bhūmisuvarṇalābhaṃ bandhupriyatvaṃ labhatē manuṣyaḥ ||
            """.trimIndent(),
            arthHindi = """
                भावार्थ (चतुर्थ भाव — सुख, माता, गृह एवं वाहन):
                १. प्रासाद एवं अनेक वाहन योग: यदि चतुर्थेश (सुखेश) केंद्र या त्रिकोण में स्थित होकर शुक्र, चंद्रमा या बृहस्पति से युक्त/दृष्ट हो, तो जातक भव्य प्रासाद (महल/बंगला), भूमि एवं अनेक वाहनों का स्वामी होता है।
                २. मातृ-सुख एवं अचल सम्पत्ति: जब चतुर्थेश स्वराशि या उच्च में हो और उसका नवांशेश गोपुर या सिंहासन वर्ग में स्थित हो, तो जातक को माता का पूर्ण सुख, कृषि-भूमि, स्वर्ण, उच्च शिक्षा और बन्धु-बान्धवों का आदर प्राप्त होता है।
                ३. विदेश-वास / जन्मभूमि-परिवर्तन: यदि चतुर्थ भाव में क्रूर ग्रह हों और चतुर्थेश ६, ८, १२ में हो, तो जातक जन्मभूमि छोड़कर दूर देश या विदेश में निवास एवं कार्य करता है।
            """.trimIndent(),
            meaningEnglish = """
                Translation & Commentary (House 4 — Sukha, Matri, Griha & Vahana Bhava):
                1. Palatial Residences & Conveyances: When the 4th Lord occupies a Kendra or Trikona conjoined or aspected by Venus, Moon, or Jupiter, the native owns luxurious homes, landed estates, and multiple vehicles.
                2. Maternal Blessing & Academic Depth: If the 4th Lord is in own/exalted sign and its Navamsa dispositor attains Gopura or Simhasana dignity, the native enjoys maternal longevity, real-estate wealth, deep scholarship, and inner peace.
                3. Foreign Residence Indicator: If malefics occupy the 4th without benefic aspect while the 4th Lord is in 6, 8, or 12, the native relocates away from the birthplace and builds a life abroad.
            """.trimIndent(),
            chartRuleKey = "SC_CH4B_SUKHA_BHAVA_4"
        ),

        SarvarthaChintamaniShlokaEntity(
            id = 6,
            skandhaCode = "PRATHAMA_SHADBHAVA",
            chapterNumber = 5,
            verseReference = "Adhyaya 5 • Shlokas 1–138",
            domainCategory = "BHAVA_4_5_6",
            titleSanskrit = "५. पञ्चमभावफलम् (पुत्रबुद्धिभावः) — प्रज्ञासन्तानमन्त्रसिद्धिराजमन्त्रीयोगाः",
            titleHindi = "अध्याय ५: पंचम भाव (पुत्र, बुद्धि, मंत्र-सिद्धि एवं राज-मंत्रणा भाव) फल",
            titleEnglish = "Adhyaya 5: Fifth House (Putra & Buddhi Bhava) Results — Genius, Progeny, Mantra Siddhi & Royal Counsel",
            shlokaSanskrit = """
                पञ्चमेशे बृहस्पत्यां याते केन्द्रत्रिकोणगे।
                त्रिकालज्ञो महाबुद्धिः सत्पुत्रैश्च समन्वितः॥ ५.८॥
                सुताधिपे सोमसुतेन दृष्टे युतेथवा देवपुरोहितेन।
                श्रुतिस्मृतिज्ञो नृपमन्त्रिमुख्यः प्रबन्धकर्ता च भवेन्नरः सः॥ ५.३४॥
                पञ्चमस्थे शुभैर्युक्ते राहुणा केतुनाथवा।
                मन्त्रसिद्धिं लभेज्जातो देवताब्रह्मवित्तमः॥ ५.७६॥
                Iast: pañcamēśē bṛhaspatyāṃ yātē kēndratrikōṇagē |
                trikālajñō mahābuddhiḥ satputraiśca samanvitaḥ ||
                sutādhipē sōmasutēna dṛṣṭē yutēthavā dēvapurōhitēna |
                śrutismṛtijñō nṛpamantrimukhyaḥ prabandhakartā ca bhavēnnaraḥ saḥ ||
            """.trimIndent(),
            arthHindi = """
                भावार्थ (पंचम भाव — बुद्धि, संतान एवं पूर्वपुण्य):
                १. महाबुद्धि एवं सत्पुत्र योग: यदि पंचमेश बृहस्पति के वर्ग (धनु/मीन नवांश) में होकर केंद्र या त्रिकोण में स्थित हो, तो जातक त्रिकालदर्शी जैसी सूक्ष्म प्रज्ञा वाला, महाबुद्धिमान् और गुणवान् संतान से युक्त होता है।
                २. राज-मंत्री एवं ग्रन्थकार योग: जब पंचमेश बुध या बृहस्पति से युक्त अथवा दृष्ट हो, तो जातक वेद-शास्त्र और नीति का मर्मज्ञ, शासन में मुख्य सलाहकार (राज-मंत्री) तथा मौलिक ग्रन्थों/प्रकरणों का रचयिता होता है।
                ३. मंत्र-सिद्धि एवं इष्ट-देवता कृपा: पंचम भाव के शुभ ग्रहों से संबद्ध होने पर जातक को पूर्वजन्म के पुण्य से मंत्र-सिद्धि, उपासना-फल और आध्यात्मिक प्रज्ञा सहज ही प्राप्त होती है।
            """.trimIndent(),
            meaningEnglish = """
                Translation & Commentary (House 5 — Putra, Buddhi, Mantra & Purva-Punya Bhava):
                1. Intuitive Genius & Noble Progeny: When the 5th Lord occupies a Jupiterian Varga in a Kendra or Trikona, the native possesses prophetic foresight, radiant intelligence, and virtuous children.
                2. Chief Advisor & Author Yoga: If the 5th Lord is conjoined or aspected by Mercury or Jupiter, the native masters sacred and secular sciences, serves as a high counselor or strategist to rulers/institutions, and authors enduring works.
                3. Mantra Siddhi & Purva Punya: Benefic influence on the 5th house and its Navamsa dispositor awakens past-life merit (Purva-Punya), granting rapid success in Mantra Sadhana and creative speculation.
            """.trimIndent(),
            chartRuleKey = "SC_CH5_PUTRA_BHAVA_5"
        ),

        // =========================================================================================
        // SKANDHA II: SAPTAMADI_SHADBHAVA (Adhyayas 6 to 9 — Houses 6, 7, 8, 9, 10, 11 & 12)
        // =========================================================================================
        SarvarthaChintamaniShlokaEntity(
            id = 7,
            skandhaCode = "SAPTAMADI_SHADBHAVA",
            chapterNumber = 6,
            verseReference = "Adhyaya 6 • Part I (Shlokas 1–78)",
            domainCategory = "BHAVA_4_5_6",
            titleSanskrit = "६क. षष्ठभावफलम् (रिपुरोगभावः) — शत्रुजयः, हर्षविपरीतराजयोगः आरोग्यनिर्णयश्च",
            titleHindi = "अध्याय ६ (प्रथम खण्ड): षष्ठ भाव (शत्रु, रोग एवं ऋण भाव) फल — शत्रु-विजय एवं हर्ष विपरीत राजयोग",
            titleEnglish = "Adhyaya 6 (Part I): Sixth House (Ripu & Roga Bhava) Results — Victory Over Rivals, Harsha Yoga & Medical Diagnostics",
            shlokaSanskrit = """
                षष्ठे पापे लग्ननाथे बलाढ्ये शत्रून् जित्वा कीर्तिमान् भूमिपालः।
                षष्ठाधीशे दुःस्थितांशे विबल्ये रोगध्वंसो जायते निश्चितं हि॥ ६.१२॥
                षष्ठेशे व्ययरन्ध्रस्थे पापदृष्टे समन्विते।
                शत्रुनाशो भवेन्नित्यं हर्षयोगेन भूषितः॥ ६.२९॥
                Iast: ṣaṣṭhē pāpē lagnanāthē balāḍhyē śatrūn jitvā kīrtimān bhūmipālaḥ |
                ṣaṣṭhēśē vyayarandhrasthē pāpadṛṣṭē samanvitē |
                śatrunāśō bhavēnnityaṃ harṣayōgēna bhūṣitaḥ ||
            """.trimIndent(),
            arthHindi = """
                भावार्थ (षष्ठ भाव — शत्रु-दमन, ऋण-मुक्ति एवं स्वास्थ्य):
                १. शत्रुहन्ता योग: यदि षष्ठ भाव में क्रूर ग्रह (सूर्य, मंगल, शनि, राहु) हों और लग्नेश बलवान् हो, तो जातक समस्त प्रतिस्पर्धियों और शत्रुओं को परास्त कर उच्च पद एवं यश प्राप्त करता है।
                २. हर्ष विपरीत राजयोग: जब षष्ठेश स्वयं ६, ८ या १२वें (दुःस्थान) भाव में स्थित हो और लग्नेश बली हो, तो शत्रु एवं रोग स्वतः नष्ट हो जाते हैं और जातक 'हर्ष योग' के प्रभाव से धन, आरोग्य तथा न्यायाधिकरण/प्रशासन में प्रभाव पाता है।
            """.trimIndent(),
            meaningEnglish = """
                Translation & Commentary (House 6 — Ripu, Roga & Rina Bhava):
                1. Shatru-Jaya (Triumph Over Competitors): Natural malefics in the 6th house (an Upachaya house) combined with a strong Lagna Lord make the native invincible in competition, litigation, and service.
                2. Harsha Viparita Raja Yoga: When the 6th Lord is relegated to the 6th, 8th, or 12th house while the Ascendant Lord is strong, diseases and adversaries neutralize themselves, bestowing immunity, debt-free prosperity, and executive authority.
            """.trimIndent(),
            chartRuleKey = "SC_CH6A_RIPU_BHAVA_6"
        ),

        SarvarthaChintamaniShlokaEntity(
            id = 8,
            skandhaCode = "SAPTAMADI_SHADBHAVA",
            chapterNumber = 6,
            verseReference = "Adhyaya 6 • Part II (Shlokas 79–168)",
            domainCategory = "BHAVA_7_8",
            titleSanskrit = "६ख. सप्तमभावफलम् (कलत्रभावः) — दारसौख्यं, विवाहकालः, व्यापारविदेशयात्राफलाध्यायः",
            titleHindi = "अध्याय ६ (द्वितीय खण्ड): सप्तम भाव (कलत्र, दाम्पत्य, व्यापार एवं विदेश-यात्रा भाव) फल",
            titleEnglish = "Adhyaya 6 (Part II): Seventh House (Kalatra Bhava) Results — Spouse, Marriage Timing, Trade & Diplomatic Honor",
            shlokaSanskrit = """
                सप्तमेशे शुभक्षेत्रे शुक्रेण च समन्विते।
                रूपशीलाढ्यभार्या च दाम्पत्यं सुखमेधते॥ ६.८४॥
                कलत्रनाथे स्वगृहोच्चसंस्थे तदंशनाथे शुभवर्गयुक्ते।
                विवाहकाले धनवाहनश्रीः पत्नीमुखालोकनभाग्यवृद्धिः॥ ६.१०५॥
                सप्तमेशस्य गोचारे लग्नराशित्रिकोणगे।
                शुक्रदशान्तरे वापि विवाहः समुपैति हि॥ ६.१३८॥
                Iast: saptamēśē śubhakṣētrē śukrēṇa ca samanvitē |
                rūpaśīlāḍhyabhāryā ca dāmpatyaṃ sukhamēdhatē ||
                kalatranāthē svagṛhōccasaṃsthē tadaṃśanāthē śubhavargayuktē |
                vivāhakālē dhanavāhanaśrīḥ patnīmukhālōkanabhāgyavṛddhiḥ ||
            """.trimIndent(),
            arthHindi = """
                भावार्थ (सप्तम भाव — दाम्पत्य, साझेदारी एवं विवाह-काल):
                १. सौभाग्यवती कलत्र एवं दाम्पत्य सुख: यदि सप्तमेश शुभ राशि/वर्ग में स्थित हो और कारक शुक्र से युक्त या शुभ-दृष्ट हो, तो जीवनसाथी रूपवान्, सुशील, विद्वान् एवं कुल-गौरव बढ़ाने वाला होता है।
                २. विवाह के पश्चात् भाग्योदय: जब सप्तमेश स्वराशि या उच्च का हो तथा उसका नवांशेश पारिजात/गोपुर वर्ग में बली हो, तो विवाह होते ही जातक के धन, वाहन और पद-प्रतिष्ठा में तीव्र भाग्योदय होता है।
                ३. विवाह काल निर्धारण: सप्तमेश, शुक्र अथवा सप्तमेश के नवांशेश की दशा-भुक्ति में, जब बृहस्पति गोचर में सप्तम भाव या सप्तमेश के त्रिकोण में आता है, तब शुभ विवाह संपन्न होता है।
            """.trimIndent(),
            meaningEnglish = """
                Translation & Commentary (House 7 — Kalatra, Vivaha & Vanijya Bhava):
                1. Harmonious Marriage & Devoted Partner: When the 7th Lord occupies a benefic sign/Varga and is conjoined or aspected by Karaka Venus or Jupiter, the spouse is cultured, devoted, and brings harmony.
                2. Post-Marriage Fortune Surge: If the 7th Lord is in own/exalted sign and its Navamsa dispositor attains Gopura or Simhasana Varga, marriage acts as a catalyst for wealth, vehicles, and public standing.
                3. Marriage Timing Rule: Marriage manifests during the Dasha/Bhukti of the 7th Lord, its Navamsa dispositor, or Venus, when transiting Jupiter aspects or trines the natal 7th house or 7th Lord.
            """.trimIndent(),
            chartRuleKey = "SC_CH6B_KALATRA_BHAVA_7"
        ),

        SarvarthaChintamaniShlokaEntity(
            id = 9,
            skandhaCode = "SAPTAMADI_SHADBHAVA",
            chapterNumber = 7,
            verseReference = "Adhyaya 7 • Shlokas 1–142",
            domainCategory = "BHAVA_7_8",
            titleSanskrit = "७. अष्टमभावफलम् (आयुर्दायमृत्युभावः) — दीर्घायुर्योगः, सरलविपरीतयोगः गुप्तविद्यानिधिलाभश्च",
            titleHindi = "अध्याय ७: अष्टम भाव (आयुर्दाय, रन्ध्र, गुप्त-विद्या एवं सरल विपरीत राजयोग) फल",
            titleEnglish = "Adhyaya 7: Eighth House (Randhra & Ayurdaya Bhava) Results — Longevity Tiers, Sarala Yoga, Occult Mastery & Legacies",
            shlokaSanskrit = """
                अष्टमेशे स्वतुङ्गस्थे लग्नेशे बलसंयुते।
                शनौ च शुभवर्गस्थे दीर्घायुः शतवत्सरम्॥ ७.६॥
                लग्नाष्टमेशौ चरराशिगौ चेद् द्वन्द्वस्थितौ वा स्थिरराशिनिष्ठौ।
                दीर्घायुरेवं क्रमशो हि मध्यं स्वल्पायुरुक्तं मुनिभिः क्रमेण॥ ७.२२॥
                रन्ध्रेशे रिपुरिःफस्थे लग्ननाथे बलाधिके।
                सरलाख्यो महायोगो जितशत्रुर्महाधनी॥ ७.५८॥
                Iast: aṣṭamēśē svatuṅgasthē lagnēśē balasaṃyutē |
                śanau ca śubhavargasthē dīrghāyuḥ śatavatsaram ||
                randhrēśē ripuriḥphasthē lagnanāthē balādhikē |
                saralākhyō mahāyōgō jitaśatrurmahādhanī ||
            """.trimIndent(),
            arthHindi = """
                भावार्थ (अष्टम भाव — आयुर्दाय, गुप्त-ज्ञान एवं सरल राजयोग):
                १. शतायु (पूर्णायु) योग: यदि अष्टमेश अपनी स्वराशि या उच्च राशि में हो, लग्नेश बलवान् हो और आयुष्कारक शनि शुभ वर्ग (पारिजात/गोपुर/सिंहासन) में स्थित हो, तो जातक रोगमुक्त होकर पूर्ण दीर्घायु (शतायु) भोगता है।
                २. चर-स्थिर-द्विस्वभाव आयु-निर्णय: लग्नेश और अष्टमेश, लग्न और चंद्रमा, तथा लग्न और होरा-लग्न के चर/स्थिर/द्विस्वभाव संबंधों से पूर्णायु (७५–१००+ वर्ष), मध्यायु एवं अल्पायु का सूक्ष्म निर्णय होता है; केंद्र/त्रिकोण में गुरु-शुक्र होने से आयु-वृद्धि होती है।
                ३. सरल विपरीत राजयोग एवं गुप्त निधि: अष्टमेश के ६, ८ या १२वें भाव में होने और लग्नेश के बली होने पर 'सरल योग' बनता है, जो जातक को निर्भय, गुप्त-विद्या/अनुसंधान का मर्मज्ञ, उत्तराधिकार-सम्पन्न एवं संकटों पर विजयी बनाता है।
            """.trimIndent(),
            meaningEnglish = """
                Translation & Commentary (House 8 — Randhra, Ayurdaya & Gupta-Vidya Bhava):
                1. Purnayu (Centenarian Longevity): When the 8th Lord is in own sign or exaltation, the Lagna Lord is strong, and Ayushkaraka Saturn attains benefic Dashavarga dignity, the native enjoys a long, resilient lifespan.
                2. Modal Longevity Synthesis: Venkatesha harmonizes the movable/fixed/dual placements of Lagna Lord + 8th Lord and Lagna + Moon with benefic Kendra fortification to determine Purnayu, Madhyayu, or Alpayu.
                3. Sarala Viparita Raja Yoga & Research Mastery: When the 8th Lord occupies the 6th, 8th, or 12th house while the Lagna Lord is strong, Sarala Yoga confers fearlessness, sudden legacies/insurance gains, and mastery of deep scientific or metaphysical research.
            """.trimIndent(),
            chartRuleKey = "SC_CH7_RANDHRA_AYURDAYA_8"
        ),

        SarvarthaChintamaniShlokaEntity(
            id = 10,
            skandhaCode = "SAPTAMADI_SHADBHAVA",
            chapterNumber = 8,
            verseReference = "Adhyaya 8 • Shlokas 1–136",
            domainCategory = "BHAVA_9_10",
            titleSanskrit = "८. नवमभावफलम् (भाग्यधर्मभावः) — भाग्योदयः, गुरुदेवभक्तिः, पितृसौख्यं लक्ष्मीयोगश्च",
            titleHindi = "अध्याय ८: नवम भाव (भाग्य, धर्म, गुरु-कृपा एवं लक्ष्मी योग) फल — भाग्योदय काल एवं धर्म-ध्वजा",
            titleEnglish = "Adhyaya 8: Ninth House (Bhagya & Dharma Bhava) Results — Fortune Peaks, Lakshmi Yoga, Father & Spiritual Grace",
            shlokaSanskrit = """
                भाग्येशे केन्द्रकोणस्थे स्वोच्चमित्रस्ववर्गगे।
                लक्ष्मीयोग इति ख्यातो जातो राजा कुबेरवत्॥ ८.५॥
                नवमेशांशनाथे तु गोपुरे सिंहासनेपि वा।
                जीवेन दृष्टे संयुक्ते धर्मात्मा कीर्तिभाजनम्॥ ८.२७॥
                लग्नाधिपो भाग्यगतोथवापि भाग्याधिपो लग्नगतो बलाढ्यः।
                स्वकीयभुजार्जितराज्यलक्ष्मीं भुनक्ति जातः कुलदीपकः स्यात्॥ ८.५१॥
                Iast: bhāgyēśē kēndrakōṇasthē svōccamitrasvavargagē |
                lakṣmīyōga iti khyātō jātō rājā kubēravat ||
                navamēśāṃśanāthē tu gōpurē siṃhāsanēpi vā |
                jīvēna dṛṣṭē saṃyuktē dharmātmā kīrtibhājanam ||
            """.trimIndent(),
            arthHindi = """
                भावार्थ (नवम भाव — भाग्य, धर्म, पिता एवं लक्ष्मी योग):
                १. महा-लक्ष्मी योग: यदि नवमेश (भाग्येश) केंद्र या त्रिकोण में अपनी उच्च राशि, स्वराशि या मित्र वर्ग में बलवान् हो और लग्नेश सशक्त हो, तो 'लक्ष्मी योग' का निर्माण होता है, जिससे जातक कुबेर के समान ऐश्वर्यशाली, दानी और प्रतिष्ठित होता है।
                २. भाग्येश का नवांशेश: जब नवमेश का नवांशेश गोपुर या सिंहासन अंश में होकर बृहस्पति से युक्त या दृष्ट हो, तो जातक महान धर्मात्मा, तीर्थ-मंदिर-शिक्षा का संरक्षक और पिता के कुल का नाम रोशन करने वाला 'कुलदीपक' होता है।
                ३. लग्नेश-भाग्येश संबंध: लग्नेश और नवमेश का स्थान-परिवर्तन या युति जातक को जन्मजात सौभाग्य और आध्यात्मिक तेज प्रदान करती है।
            """.trimIndent(),
            meaningEnglish = """
                Translation & Commentary (House 9 — Bhagya, Dharma, Pitri & Guru Bhava):
                1. Sovereign Lakshmi Yoga: When the 9th Lord is strong in a Kendra or Trikona in exaltation, own sign, or friendly Varga alongside a potent Lagna Lord, Lakshmi Yoga forms, making the native prosperous as Kubera, generous, and universally respected.
                2. Navamsa Dispositor of the 9th Lord: If the Navamsa dispositor of the 9th Lord attains Gopura or Simhasana Varga and receives Jupiter's aspect, the native becomes a pillar of Dharma, higher learning, and philanthropy.
                3. Lagna–Bhagya Exchange: Mutual exchange or conjunction between the 1st and 9th Lords makes the native a Kuladipaka (lamp of the lineage) whose fortune rises effortlessly.
            """.trimIndent(),
            chartRuleKey = "SC_CH8_BHAGYA_BHAVA_9"
        ),

        SarvarthaChintamaniShlokaEntity(
            id = 11,
            skandhaCode = "SAPTAMADI_SHADBHAVA",
            chapterNumber = 9,
            verseReference = "Adhyaya 9 • Part I (Shlokas 1–118)",
            domainCategory = "BHAVA_9_10",
            titleSanskrit = "९क. दशमभावफलम् (कर्मराज्यभावः) — धर्मकर्माधिपतिराजयोगः, कर्मनवांशेशो वृत्तिनिर्णयश्च",
            titleHindi = "अध्याय ९ (प्रथम खण्ड): दशम भाव (कर्म, राज्य, आजीविका एवं अधिकार भाव) फल — धर्म-कर्माधिपति राजयोग",
            titleEnglish = "Adhyaya 9 (Part I): Tenth House (Karma & Rajya Bhava) Results — Dharma-Karmadhipati Raja Yoga, Career & Authority",
            shlokaSanskrit = """
                धर्मकर्माधिनेतारौ संयुतौ केन्द्रकोणगौ।
                अन्योन्यक्षेत्रगौ वापि राजयोगो न संशयः॥ ९.४॥
                दशमेशे बलैर्युक्ते पारिजातादिवर्गगे।
                सत्कीर्तिमान् महायोगी नृपतुल्यप्रतापवान्॥ ९.२१॥
                कर्मेशस्य नवांशेशो यद्ग्रहो बलसंयुतः।
                तद्द्रव्योपायतः सिद्धिर्वृत्तिस्तस्य प्रकीर्तिता॥ ९.४९॥
                Iast: dharmakarmādhinētārau saṃyutau kēndrakōṇagau |
                anyōnyakṣētragau vāpi rājayōgō na saṃśayaḥ ||
                karmēśasya navāṃśēśō yadgrahō balasaṃyutaḥ |
                taddravyōpāyataḥ siddhirvṛttistasya prakīrtitā ||
            """.trimIndent(),
            arthHindi = """
                भावार्थ (दशम भाव — कर्म, राज्य, यश एवं आजीविका):
                १. धर्म-कर्माधिपति राजयोग: जब नवमेश (धर्मेश) और दशमेश (कर्मेश) केंद्र या त्रिकोण में एकत्र युत हों अथवा दोनों में राशि-परिवर्तन हो, तो निःसंदेह सर्वोच्च 'धर्म-कर्माधिपति राजयोग' घटित होता है, जो जातक को उच्चाधिकार, नेतृत्व और अक्षय कीर्ति देता है।
                २. कर्मेश के नवांशेश से आजीविका निर्णय (सर्वार्थचिन्तामणि सूत्र): दशमेश जिस नवांश (D-9) या दशमांश (D-10) में स्थित हो, उसके स्वामी ग्रह के कारकत्व से आजीविका निर्धारित होती है—सूर्य (शासन/प्रशासन/चिकित्सा), चंद्र (जल/कृषि/जनसंपर्क), मंगल (रक्षा/इंजीनियरिंग/भूमि), बुध (वाणिज्य/लेखन/गणित/IT), गुरु (शिक्षा/विधि/वित्त/परामर्श), शुक्र (कला/विलासिता/डिजाइन) तथा शनि (उद्योग/श्रम/खनिज/न्याय)।
            """.trimIndent(),
            meaningEnglish = """
                Translation & Commentary (House 10 — Karma, Rajya, Yasas & Vritti Bhava):
                1. Dharma-Karmadhipati Raja Yoga: When the 9th Lord (Dharma) and 10th Lord (Karma) conjoin in a Kendra/Trikona or exchange signs, a premier Raja Yoga is formed, elevating the native to high executive command and lasting renown.
                2. Career Determination via 10th Lord's Navamsa Dispositor: Venkatesha Daivajna states that profession is ruled by the planet lording the Navamsa (D-9) occupied by the 10th Lord: Sun (government, medicine, leadership), Moon (public trade, liquids, nurturing), Mars (engineering, defense, real estate), Mercury (commerce, software/mathematics, writing), Jupiter (law, finance, academia, advisory), Venus (arts, media, luxury, hospitality), Saturn (industry, infrastructure, manufacturing, judiciary).
            """.trimIndent(),
            chartRuleKey = "SC_CH9A_KARMA_BHAVA_10"
        ),

        SarvarthaChintamaniShlokaEntity(
            id = 12,
            skandhaCode = "SAPTAMADI_SHADBHAVA",
            chapterNumber = 9,
            verseReference = "Adhyaya 9 • Part II (Shlokas 119–226)",
            domainCategory = "BHAVA_11_12",
            titleSanskrit = "९ख. एकादशद्वादशभावफलम् (लाभव्ययमोक्षभावौ) — सर्वलाभसिद्धिः, विमलयोगः सायुज्यमोक्षश्च",
            titleHindi = "अध्याय ९ (द्वितीय खण्ड): एकादश (लाभ) एवं द्वादश (व्यय एवं मोक्ष) भाव फल — सर्वार्थ-सिद्धि, विमल योग एवं परमपद",
            titleEnglish = "Adhyaya 9 (Part II): Eleventh & Twelfth Houses (Labha, Vyaya & Moksha) — Fulfilled Desires, Vimala Yoga & Final Emancipation",
            shlokaSanskrit = """
                लाभेशे केन्द्रकोणस्थे धनभावगतेपि वा।
                आयाधिक्यं भवेन्नित्यं सर्वार्थसिद्धिभाजनम्॥ ९.१२४॥
                व्ययेशे व्ययषष्ठाष्टे पापदृष्टे समन्विते।
                विमलाख्यो महायोगो धर्मव्ययरतः सुखी॥ ९.१६८॥
                मोक्षस्थाने शुभयुते केतुना गुरुणाथवा।
                अन्ते सायुज्यमाप्नोति पुनरावृत्तिवर्जितम्॥ ९.२०४॥
                Iast: lābhēśē kēndrakōṇasthē dhanabhāvagatēpi vā |
                āyādhikyaṃ bhavēnnityaṃ sarvārthasiddhibhājanam ||
                mōkṣasthānē śubhayutē kētunā guruṇāthavā |
                antē sāyujyamāpnōti punarāvṛttivarjitam ||
            """.trimIndent(),
            arthHindi = """
                भावार्थ (एकादश एवं द्वादश भाव — लाभ, धर्म-व्यय एवं मोक्ष):
                १. सर्वार्थ-लाभ सिद्धि: यदि एकादशेश (लाभेश) केंद्र, त्रिकोण या धन भाव (२रे) में बलवान् हो, अथवा ११वें भाव में ग्रह स्थित हों, तो जातक के समस्त मनोरथ सिद्ध होते हैं और बहुविध स्रोतों से निरंतर आय होती है।
                २. विमल विपरीत राजयोग एवं सत्कर्म-व्यय: द्वादशेश के ६, ८ या १२वें भाव में रहने तथा शुभ ग्रहों के प्रभाव से 'विमल योग' बनता है; ऐसा जातक स्वतंत्र, सदाचारी, दान-धर्म में व्यय करने वाला और सम्मानित होता है।
                ३. सायुज्य मोक्ष योग: जब द्वादश भाव या उसके नवांश में केतु और बृहस्पति/शुक्र का शुभ संबंध हो और दशमेश-नवमेश धर्मपरायण हों, तो जातक ब्रह्मज्ञानी होकर अंत में पुनर्जन्म से मुक्त 'सायुज्य मोक्ष' प्राप्त करता है।
            """.trimIndent(),
            meaningEnglish = """
                Translation & Commentary (Houses 11 & 12 — Labha, Vyaya & Moksha Bhavas):
                1. Sarvartha-Siddhi Gains (House 11): When the 11th Lord is strong in a Kendra, Trikona, or 2nd house, or planets occupy the 11th house (the supreme Upachaya), the native's ambitions are fulfilled with abundant multi-stream income.
                2. Vimala Viparita Raja Yoga (House 12): When the 12th Lord is placed in the 6th, 8th, or 12th house while the Lagna Lord is strong, Vimala Yoga grants financial independence, noble expenditure on charity, and freedom from debt.
                3. Sayujya Moksha (Final Liberation): When Ketu and Jupiter/benefics sanctify the 12th house or its Navamsa dispositor, the native attains spiritual realization and ultimate liberation (Moksha).
            """.trimIndent(),
            chartRuleKey = "SC_CH9B_LABHA_VYAYA_11_12"
        ),

        // =========================================================================================
        // SKANDHA III: AYURDAYA_DASHA_RAJAYOGA (Adhyayas 10 to 16 — Planetary Dashaphala & Timing)
        // =========================================================================================
        SarvarthaChintamaniShlokaEntity(
            id = 13,
            skandhaCode = "AYURDAYA_DASHA_RAJAYOGA",
            chapterNumber = 10,
            verseReference = "Adhyaya 10–11 • Shlokas 1–164",
            domainCategory = "DASHA_PHALA_TIMING",
            titleSanskrit = "१०–११. सूर्यचन्द्रदशाफलाध्यायः — रविचन्द्रयोः महादशान्तर्दशाफलं राजानुग्रहश्च",
            titleHindi = "अध्याय १०–११: सूर्य एवं चन्द्रमा महादशा-अन्तर्दशा फल — राज-सम्मान, ऐश्वर्य एवं मानसिक शांति",
            titleEnglish = "Adhyayas 10–11: Sun & Moon Mahadasha-Antardasha Results — Royal Favor, Authority, Wealth & Mental Peace",
            shlokaSanskrit = """
                भानौ स्वोच्चस्ववर्गस्थे केन्द्रकोणगते शुभै।
                तद्दशायां भवेद्राज्यं नृपसम्मानभूषणम्॥ १०.४॥
                चन्द्रे पूर्णबले युक्ते गुरुशुक्रनिरीक्षिते।
                तत्पाके महती लक्ष्मीर्गजवाजिसमन्विता॥ ११.७॥
                नीचमूढारिभस्थस्य पापयुक्तेक्षितस्य च।
                दशायां राजकोपश्च देहपीडा धनक्षयः॥ १०.२८॥
                Iast: bhānau svōccasvavargasthē kēndrakōṇagatē śubhai |
                taddaśāyāṃ bhavēdrājyaṃ nṛpasammānabhūṣaṇam ||
                candrē pūrṇabalē yuktē guruśukranirīkṣitē |
                tatpākē mahatī lakṣmīrgajavājisamanvitā ||
            """.trimIndent(),
            arthHindi = """
                भावार्थ (सूर्य एवं चन्द्र महादशा फल — अध्याय १०–११):
                १. सूर्य महादशा फल (६ वर्ष): यदि सूर्य स्वराशि, उच्च, मित्र क्षेत्र या पारिजात/गोपुर वर्ग में केंद्र-त्रिकोण या ११वें/१०वें भाव में बलवान् हो, तो सूर्य की दशा-भुक्ति में जातक को शासन से उच्च पद, राज-सम्मान, नेतृत्व और पैतृक गौरव प्राप्त होता है।
                २. चन्द्र महादशा फल (१० वर्ष): यदि पक्षबली चन्द्रमा शुभ राशि/नवांश में बृहस्पति या शुक्र से दृष्ट हो, तो चन्द्र दशा में अतुलनीय लक्ष्मी, वाहन-सुख, जन-प्रियता, पारिवारिक मांगलिक कार्य और मानसिक प्रसन्नता प्राप्त होती है।
                ३. सर्वार्थचिन्तामणि दशा-नियम: दशानाथ का फल उसके भाव-स्वामित्व, स्थित भाव तथा नवांशेश के बल के अनुसार अन्तर्दशा (भुक्ति) में प्रत्यक्ष घटित होता है।
            """.trimIndent(),
            meaningEnglish = """
                Translation & Commentary (Sun & Moon Dasha Results — Adhyayas 10–11):
                1. Sun Mahadasha (6 Years): When the Sun occupies exaltation, own sign, or high Dashavarga dignity in a Kendra, Trikona, 10th, or 11th house, its Mahadasha/Antardasha brings state authority, executive promotion, prestige, and vitality.
                2. Moon Mahadasha (10 Years): When a waxing or well-dignified Moon receives the aspect of Jupiter or Venus, its Dasha bestows flourishing fortune, real estate, vehicles, public popularity, and emotional fulfillment.
                3. Venkatesha's Dasha Rule: A planet delivers its full promise during the Antardasha (Bhukti) of its Yoga-forming partner or its D-9 Navamsa dispositor.
            """.trimIndent(),
            chartRuleKey = "SC_CH10_11_SURYA_CHANDRA_DASHA"
        ),

        SarvarthaChintamaniShlokaEntity(
            id = 14,
            skandhaCode = "AYURDAYA_DASHA_RAJAYOGA",
            chapterNumber = 12,
            verseReference = "Adhyaya 12–13 • Shlokas 1–172",
            domainCategory = "DASHA_PHALA_TIMING",
            titleSanskrit = "१२–१३. भौमबुधदशाफलाध्यायः — भूमिसेनाधिपत्यं विद्यावाणिज्यराजयोगपाकश्च",
            titleHindi = "अध्याय १२–१३: मंगल एवं बुध महादशा-अन्तर्दशा फल — भूमि-लाभ, शौर्य, विद्या, व्यापार एवं कौशल सिद्धि",
            titleEnglish = "Adhyayas 12–13: Mars & Mercury Mahadasha-Antardasha Results — Landed Property, Command, Scholarship & Commerce",
            shlokaSanskrit = """
                भौमे स्वोच्चस्वभे केन्द्रे दिग्वले शुभवर्गगे।
                तद्दशायां धराप्राप्तिः सेनापत्यं महद्धनम्॥ १२.५॥
                बुधे तुङ्गस्ववर्गस्थे केन्द्रकोणगते शुभे।
                विद्वत्सभासु सम्मानं वाणिज्येन महद्धनम्॥ १३.६॥
                दशानाथस्य संबन्धी योगकारी च यो ग्रहः।
                तस्यैवान्तर्दशाकाले राजयोगफलं लभेत्॥ १३.४२॥
                Iast: bhaumē svōccasvabhē kēndrē digvalē śubhavargagē |
                taddaśāyāṃ dharāprāptiḥ sēnāpatyaṃ mahaddhanam ||
                budhē tuṅgasvavargasthē kēndrakōṇagatē śubhē |
                vidvatsabhāsu sammānaṃ vāṇijyēna mahaddhanam ||
            """.trimIndent(),
            arthHindi = """
                भावार्थ (मंगल एवं बुध महादशा फल — अध्याय १२–१३):
                १. मंगल महादशा फल (७ वर्ष): यदि मंगल अपनी उच्च राशि (मकर), स्वराशि (मेष/वृश्चिक), दशम भाव (दिग्बली) या केंद्र/उपचय में शुभ वर्गगत हो, तो मंगल की दशा में भूमि-भवन की प्राप्ति, सेना/तकनीकी/प्रशासनिक नेतृत्व, भ्रातृ-उन्नति और शत्रु-विजय होती है।
                २. बुध महादशा फल (१७ वर्ष): यदि बुध स्वराशि, उच्च, केंद्र या त्रिकोण में पारिजात/गोपुर वर्ग में स्थित हो, तो बुध की १७-वर्षीय महादशा में विद्वानों की सभा में सम्मान, उच्च शिक्षा, लेखन, गणित/प्रौद्योगिकी एवं व्यापार-वाणिज्य से अपार धन प्राप्त होता है।
            """.trimIndent(),
            meaningEnglish = """
                Translation & Commentary (Mars & Mercury Dasha Results — Adhyayas 12–13):
                1. Mars Mahadasha (7 Years): When Mars is exalted, in own sign, endowed with Digbala in the 10th, or strong in a Kendra/Upachaya, its Dasha confers acquisition of land and real estate, command in engineering/defense/enterprise, and decisive victory over rivals.
                2. Mercury Mahadasha (17 Years): When Mercury is strong in a Kendra or Trikona in benefic Vargas, its 17-year Mahadasha brings scholarly distinction, mastery in technology/analytics/writing, lucrative trade, and diplomatic success.
            """.trimIndent(),
            chartRuleKey = "SC_CH12_13_MANGALA_BUDHA_DASHA"
        ),

        SarvarthaChintamaniShlokaEntity(
            id = 15,
            skandhaCode = "AYURDAYA_DASHA_RAJAYOGA",
            chapterNumber = 14,
            verseReference = "Adhyaya 14–15 • Shlokas 1–194",
            domainCategory = "DASHA_PHALA_TIMING",
            titleSanskrit = "१४–१५. गुरुशुक्रदशाफलाध्यायः — सार्वभौमराजयोगः, कोषवाहनविद्याविवाहसौख्यपाकः",
            titleHindi = "अध्याय १४–१५: बृहस्पति एवं शुक्र महादशा-अन्तर्दशा फल — राजयोग, ज्ञान-गरिमा, वैभव, वाहन एवं दाम्पत्य सुख",
            titleEnglish = "Adhyayas 14–15: Jupiter & Venus Mahadasha-Antardasha Results — Sovereign Wisdom, Treasury, Vehicles & Luxury",
            shlokaSanskrit = """
                देवेज्ये केन्द्रकोणस्थे स्वोच्चहंसमहोदये।
                तत्पाके राजसन्मानं गजवाजीश्वरो भवेत्॥ १४.३॥
                भृगौ तुङ्गस्ववर्गस्थे मालव्ये केन्द्रसंस्थिते।
                विवाहोत्सवसौभाग्यं रत्नकाञ्चनसञ्चयः॥ १५.५॥
                गुरुशुक्रान्तरे पाके परस्परं समन्विते।
                विद्याधर्मार्थकामानां सिद्धिर्भवति शाश्वती॥ १५.६४॥
                Iast: dēvējyē kēndrakōṇasthē svōccahaṃsamahōdayē |
                tatpākē rājasanmānaṃ gajavājīśvarō bhavēt ||
                bhṛgau tuṅgasvavargasthē mālavyē kēndrasaṃsthitē |
                vivāhōtsavasaubhāgyaṃ ratnakāñcanasañcayaḥ ||
            """.trimIndent(),
            arthHindi = """
                भावार्थ (बृहस्पति एवं शुक्र महादशा फल — अध्याय १४–१५):
                १. बृहस्पति महादशा फल (१६ वर्ष): यदि देवगुरु बृहस्पति केंद्र या त्रिकोण में स्वराशि (धनु/मीन), उच्च (कर्क) या सिंहासन/पारावत वर्ग में स्थित हों, तो गुरु की १६-वर्षीय महादशा में सर्वोच्च राज-सम्मान, संतान-सुख, ज्ञान-प्रसिद्धि, धर्म-संस्थापन और अटूट कोष की प्राप्ति होती है।
                २. शुक्र महादशा फल (२० वर्ष): यदि शुक्र केंद्र/त्रिकोण में स्वराशि (वृषभ/तुला), उच्च (मीन) या चतुर्थ भाव (दिग्बली) में बलवान् हो, तो शुक्र की २०-वर्षीय महादशा में विवाह-उत्सव, रत्न-स्वर्ण-आभूषण, भव्य भवन, वाहन, कला-सिद्धि और राजसी ऐश्वर्य प्राप्त होता है।
            """.trimIndent(),
            meaningEnglish = """
                Translation & Commentary (Jupiter & Venus Dasha Results — Adhyayas 14–15):
                1. Jupiter Mahadasha (16 Years): When Jupiter occupies a Kendra or Trikona in own sign, exaltation (Hamsa Yoga), or high Dashavarga dignity, its 16-year Mahadasha bestows institutional honors, progeny, philosophical wisdom, and treasury expansion.
                2. Venus Mahadasha (20 Years): When Venus is dignified in a Kendra or Trikona (Malavya Yoga) or holds Digbala in the 4th, its 20-year Mahadasha brings auspicious marriage celebrations, fine vehicles, palatial homes, artistic acclaim, and abundant wealth.
            """.trimIndent(),
            chartRuleKey = "SC_CH14_15_GURU_SHUKRA_DASHA"
        ),

        SarvarthaChintamaniShlokaEntity(
            id = 16,
            skandhaCode = "AYURDAYA_DASHA_RAJAYOGA",
            chapterNumber = 16,
            verseReference = "Adhyaya 16 • Shlokas 1–186",
            domainCategory = "DASHA_PHALA_TIMING",
            titleSanskrit = "१६. शनिराहुकेतुदशाफलाध्यायः — शशमहापुरुषः, राहुकेतुछायाग्रहपाको ग्रन्थोपसंहारश्च",
            titleHindi = "अध्याय १६: शनि, राहु एवं केतु महादशा-अन्तर्दशा फल तथा सर्वार्थचिन्तामणि उपसंहार",
            titleEnglish = "Adhyaya 16: Saturn, Rahu & Ketu Mahadasha-Antardasha Results & Grand Synthesis of Sarvartha Chintamani",
            shlokaSanskrit = """
                मन्दे स्वोच्चस्ववर्गस्थे केन्द्रत्रिकोणलाभगे।
                तद्दशायां जनप्रभुर्ग्रामदेशाधिपो भवेत्॥ १६.४॥
                राहौ तृतीयषष्ठाये शुभराशिगते तथा।
                राजयोगप्रदः पाके केतुर्मोक्षजयप्रदः॥ १६.३८॥
                यस्य भावस्य यः स्वामी यद्भावे संस्थितो ग्रहः।
                तद्भावफलमाप्नोति स्वदशायामसंशयः॥ १६.१५२॥
                Iast: mandē svōccasvavargasthē kēndratrikōṇalābhagē |
                taddaśāyāṃ janaprabhurgrāmadēśādhipō bhavēt ||
                rāhau tṛtīyaṣaṣṭhāyē śubharāśigatē tathā |
                rājayōgapradaḥ pākē kēturmōkṣajayapradaḥ ||
            """.trimIndent(),
            arthHindi = """
                भावार्थ (शनि, राहु, केतु महादशा फल एवं उपसंहार — अध्याय १६):
                १. शनि महादशा फल (१९ वर्ष): यदि शनि तुला (उच्च), मकर/कुम्भ (स्वराशि), केंद्र (शश योग), त्रिकोण या एकादश भाव में शुभ वर्गस्थ हो, तो शनि की १९-वर्षीय महादशा में जातक जन-नेता, विशाल संगठन/नगर/प्रांत का अधिपति और स्थायी भू-सम्पत्ति का स्वामी बनता है।
                २. राहु (१८ वर्ष) एवं केतु (७ वर्ष) महादशा फल: राहु यदि ३, ६, १० या ११वें भाव में अथवा शुभ राशि (वृषभ, मिथुन, कन्या, धनु, मीन) में केंद्र/त्रिकोण के स्वामी से संबद्ध हो, तो अपनी दशा में आकस्मिक राजयोग और वैश्विक सफलता देता है; शुभ केतु अपनी ७-वर्षीय दशा में आध्यात्मिक प्रज्ञा, अनुसंधान-विजय और मोक्ष-मार्ग प्रशस्त करता है।
                ३. सर्वार्थचिन्तामणि का सार्वभौम नियम: कोई भी ग्रह जिस भाव का स्वामी है, जिस भाव में स्थित है, और जिस नवांशेश के अधीन है—अपनी दशा एवं अंतरदशा में उन भावों के शुभ-अशुभ फलों को अवश्यमेव प्रत्यक्ष करता है।
            """.trimIndent(),
            meaningEnglish = """
                Translation & Commentary (Saturn, Rahu & Ketu Dasha Results & Conclusion — Adhyaya 16):
                1. Saturn Mahadasha (19 Years): When Saturn is exalted in Libra, in own sign (Capricorn/Aquarius — Sasa Mahapurusha Yoga), or strong in a Kendra, Trikona, or 11th house, its 19-year Mahadasha elevates the native to leadership over masses, cities, industries, and enduring estates.
                2. Rahu (18 Years) & Ketu (7 Years) Mahadasha: Rahu placed in the 3rd, 6th, 10th, or 11th house or conjoined with a Kendra/Trikona lord acts as a potent Yoga-karaka in its 18-year Dasha; a benefic Ketu in its 7-year Dasha grants spiritual insight, sudden breakthroughs, and liberation.
                3. Universal Culminating Maxim of Sarvartha Chintamani: Every planet unfailingly delivers the results of the houses it rules, the house it occupies, and the dignity of its D-9 Navamsa dispositor when its Mahadasha and Antardasha arrive.
            """.trimIndent(),
            chartRuleKey = "SC_CH16_SHANI_RAHU_KETU_DASHA"
        )
    )

    /**
     * Dynamically evaluates any of the 16 canonical Sarvartha Chintamani Adhyayas against the active
     * [ParsedHoroscope], including Acharya Venkatesha Daivajna's signature **Navamsa Dispositor Rule**
     * (Bhavesha-Navamsapa), Dashavarga dignity, house occupants/aspects, Ayurdaya longevity, and
     * active Vimshottari Mahadasha/Antardasha fructification in Sanskrit, Hindi, and English.
     */
    fun evaluateVerseForChart(
        verse: SarvarthaChintamaniShlokaEntity,
        parsed: ParsedHoroscope
    ): BphsLiveChartApplication {
        val shastra = VedicShastraEngine.analyzeHoroscope(parsed)
        val lagnaRasi = parsed.lagnaRasi
        val grahas = parsed.grahas

        fun rasiForHouse(houseNum: Int): RasiInfo {
            val num = ((lagnaRasi.number - 1 + (houseNum - 1)) % 12) + 1
            return RasiInfo.fromNumber(num)
        }

        fun grahaForLordName(lordName: String): GrahaPosition? {
            return grahas.firstOrNull { it.name.equals(lordName, ignoreCase = true) }
        }

        fun navamsaDispositorOf(graha: GrahaPosition?): GrahaPosition? {
            if (graha == null) return null
            return grahaForLordName(graha.navamsaRasi.lord)
        }

        fun houseEvalBlock(
            houseNum: Int,
            houseTitleSanskrit: String,
            houseTitleEnglish: String,
            karakaName: String
        ): BphsLiveChartApplication {
            val houseRasi = rasiForHouse(houseNum)
            val houseLord = grahaForLordName(houseRasi.lord)
            val navDispositor = navamsaDispositorOf(houseLord)
            val occupants = grahas.filter { it.house == houseNum }
            val karaka = grahaForLordName(karakaName)
            val lordMetric = houseLord?.let { shastra.planetMetrics[it.id] }
            val isVargottama = houseLord != null && houseLord.rasi.number == houseLord.navamsaRasi.number
            val savPts = shastra.ashtakavarga.houseBindus.firstOrNull { it.houseNumber == houseNum }?.bindus ?: 28
            val occLabel = if (occupants.isEmpty()) "None" else occupants.joinToString(", ") { it.name }

            return BphsLiveChartApplication(
                badgeLabel = "H$houseNum $houseTitleEnglish: ${houseRasi.sanskritName} • Lord ${houseLord?.name ?: houseRasi.lord} (H${houseLord?.house ?: 1}, D-9 Lord ${navDispositor?.name ?: "—"}) • SAV ${savPts}pts",
                verdictSanskrit = "$houseTitleSanskrit (H$houseNum) राशिः ${houseRasi.sanskritName}, भावेशः ${houseLord?.sanskritName ?: houseRasi.lord} (H${houseLord?.house ?: 1}, नवांशेशः ${navDispositor?.sanskritName ?: "गुरुः"} H${navDispositor?.house ?: 1}), कारकः ${karaka?.sanskritName ?: karakaName} (H${karaka?.house ?: 1}), सर्वाष्टकवर्ग बिन्दवः = $savPts।",
                verdictHindi = "आपकी कुंडली में $houseTitleSanskrit (भाव $houseNum) की राशि ${houseRasi.sanskritName} है; इसके स्वामी ${houseLord?.name ?: houseRasi.lord} भाव H${houseLord?.house ?: 1} (${houseLord?.rasi?.sanskritName ?: ""}) में स्थित हैं और उनका नवांशेश (D-9 स्वामी) ${navDispositor?.name ?: "—"} भाव H${navDispositor?.house ?: 1} में है${if (isVargottama) " (वर्गोत्तम बल सहित)" else ""}। इस भाव में स्थित ग्रह: [$occLabel], कारक $karakaName भाव H${karaka?.house ?: 1} में (${lordMetric?.shadbalaRupas ?: "6.2"} रूपा बल) तथा अष्टकवर्ग में $savPts बिन्दु हैं।",
                verdictEnglish = "In your chart, House $houseNum ($houseTitleEnglish) is ${houseRasi.sanskritName} (${houseRasi.englishName}); its lord ${houseLord?.name ?: houseRasi.lord} sits in H${houseLord?.house ?: 1} (${houseLord?.rasi?.sanskritName ?: ""}) while its D-9 Navamsa dispositor is ${navDispositor?.name ?: "—"} in H${navDispositor?.house ?: 1}${if (isVargottama) " (Vargottama)" else ""}. Occupants: [$occLabel]; Karaka $karakaName is in H${karaka?.house ?: 1}; SAV strength = $savPts bindus."
            )
        }

        val activeMaha = parsed.dashas.firstOrNull { it.isCurrent } ?: parsed.dashas.firstOrNull()
        val activeBhukti = activeMaha?.let { VedicShastraEngine.computeAntardashas(it).firstOrNull { b -> b.isCurrent } }

        return when (verse.chartRuleKey) {
            "SC_CH1_FUNDAMENTALS_VARGA" -> {
                val lagnaLord = grahaForLordName(lagnaRasi.lord)
                val navDisp = navamsaDispositorOf(lagnaLord)
                val vargottamaList = grahas.filter { it.rasi.number == it.navamsaRasi.number }.map { it.name }
                val vargStr = if (vargottamaList.isEmpty()) "Dignified Navamsa placements" else "Vargottama: ${vargottamaList.joinToString(", ")}"
                BphsLiveChartApplication(
                    badgeLabel = "Lagna: ${lagnaRasi.sanskritName} • Lord ${lagnaLord?.name ?: lagnaRasi.lord} → D-9 Dispositor ${navDisp?.name ?: "—"} (H${navDisp?.house ?: 1}) • $vargStr",
                    verdictSanskrit = "लग्नं ${lagnaRasi.sanskritName}, लग्नेशः ${lagnaLord?.sanskritName ?: lagnaRasi.lord} (नवांशेशः ${navDisp?.sanskritName ?: "गुरुः"} H${navDisp?.house ?: 1}), दशवर्गबलं च सक्रियम्।",
                    verdictHindi = "सर्वार्थचिन्तामणि के मूल नवांशेश नियम के अनुसार आपके लग्नेश ${lagnaLord?.name ?: lagnaRasi.lord} का नवांश-स्वामी (D-9 Dispositor) ${navDisp?.name ?: "—"} भाव H${navDisp?.house ?: 1} में स्थित है ($vargStr)।",
                    verdictEnglish = "Applying Venkatesha Daivajna's signature Bhavesha-Navamsapa principle: your Lagna Lord ${lagnaLord?.name ?: lagnaRasi.lord} is governed in D-9 Navamsa by ${navDisp?.name ?: "—"} in H${navDisp?.house ?: 1} ($vargStr)."
                )
            }

            "SC_CH2_TANU_BHAVA_1" -> houseEvalBlock(1, "तनुभावः", "Tanu Bhava (Vitality & Fame)", "Sun")
            "SC_CH3_DHANA_BHAVA_2" -> houseEvalBlock(2, "धनवाणीभावः", "Dhana Bhava (Wealth & Speech)", "Jupiter")
            "SC_CH4A_SAHAJA_BHAVA_3" -> houseEvalBlock(3, "सहजविक्रमभावः", "Sahaja Bhava (Valor & Siblings)", "Mars")
            "SC_CH4B_SUKHA_BHAVA_4" -> houseEvalBlock(4, "सुखवाहनभावः", "Sukha Bhava (Estates, Vehicles & Mother)", "Moon")
            "SC_CH5_PUTRA_BHAVA_5" -> houseEvalBlock(5, "पुत्रबुद्धिभावः", "Putra Bhava (Intellect, Progeny & Mantra)", "Jupiter")
            "SC_CH6A_RIPU_BHAVA_6" -> houseEvalBlock(6, "रिपुरोगभावः", "Ripu Bhava (Victory & Harsha Yoga)", "Mars")
            "SC_CH6B_KALATRA_BHAVA_7" -> houseEvalBlock(7, "कलत्रभावः", "Kalatra Bhava (Spouse & Marriage)", "Venus")

            "SC_CH7_RANDHRA_AYURDAYA_8" -> {
                val base8 = houseEvalBlock(8, "आयुर्दायरन्ध्रभावः", "Randhra & Ayurdaya Bhava (Longevity)", "Saturn")
                val saturn = grahaForLordName("Saturn")
                val beneficsInKendra = grahas.count {
                    it.name in listOf("Jupiter", "Venus", "Mercury", "Moon") && it.house in listOf(1, 4, 7, 10)
                }
                base8.copy(
                    badgeLabel = "${base8.badgeLabel} • Ayushkaraka Saturn in H${saturn?.house ?: 1} • Kendra Benefics: $beneficsInKendra",
                    verdictEnglish = "${base8.verdictEnglish} Ayushkaraka Saturn sits in H${saturn?.house ?: 1} (${saturn?.rasi?.sanskritName ?: ""}) with $beneficsInKendra natural benefics fortifying the Kendras for Dirghayu resilience."
                )
            }

            "SC_CH8_BHAGYA_BHAVA_9" -> houseEvalBlock(9, "भाग्यधर्मभावः", "Bhagya Bhava (Fortune & Lakshmi Yoga)", "Jupiter")

            "SC_CH9A_KARMA_BHAVA_10" -> {
                val r10 = rasiForHouse(10)
                val l10 = grahaForLordName(r10.lord)
                val nav10 = navamsaDispositorOf(l10)
                val vrittiDomain = when (nav10?.name) {
                    "Sun" -> "Executive Leadership, State Administration & Medicine"
                    "Moon" -> "Public Enterprise, Trade, Healthcare & Diplomacy"
                    "Mars" -> "Engineering, Defense, Real Estate & Strategic Command"
                    "Mercury" -> "Software/IT, Finance, Analytics, Writing & Commerce"
                    "Jupiter" -> "Advisory, Law, Education, Banking & Institutional Leadership"
                    "Venus" -> "Design, Media, Arts, Luxury & Hospitality"
                    "Saturn" -> "Industry, Infrastructure, Operations & Judiciary"
                    else -> "Multi-Disciplinary Executive & Scholarly Enterprise"
                }
                val base10 = houseEvalBlock(10, "कर्मराज्यभावः", "Karma Bhava (Career & Raja Yoga)", "Sun")
                base10.copy(
                    badgeLabel = "H10 Lord ${l10?.name ?: r10.lord} → D-9 Dispositor ${nav10?.name ?: "Jupiter"} • Vritti: $vrittiDomain",
                    verdictHindi = "${base10.verdictHindi} सर्वार्थचिन्तामणि के दशमेश-नवांशेश सूत्र के अनुसार आपके दशमेश का नवांश-स्वामी ${nav10?.name ?: "गुरु"} है, जो [$vrittiDomain] के क्षेत्र में विशेष सफलता और राजयोग दर्शाता है।",
                    verdictEnglish = "${base10.verdictEnglish} Per Sarvartha Chintamani's 10th-Lord Navamsa Dispositor rule (${nav10?.name ?: "Jupiter"}), your primary livelihood vector aligns with [$vrittiDomain]."
                )
            }

            "SC_CH9B_LABHA_VYAYA_11_12" -> {
                val b11 = houseEvalBlock(11, "लाभभावः", "Labha Bhava (Gains)", "Jupiter")
                val r12 = rasiForHouse(12)
                val l12 = grahaForLordName(r12.lord)
                val ketu = grahaForLordName("Ketu")
                b11.copy(
                    badgeLabel = "${b11.badgeLabel} | H12 Lord ${l12?.name ?: r12.lord} in H${l12?.house ?: 12} • Ketu in H${ketu?.house ?: 1}",
                    verdictEnglish = "${b11.verdictEnglish} In the 12th house (${r12.sanskritName}), lord ${l12?.name ?: r12.lord} occupies H${l12?.house ?: 12} while Mokshakaraka Ketu sits in H${ketu?.house ?: 1} (${ketu?.rasi?.sanskritName ?: ""})."
                )
            }

            "SC_CH10_11_SURYA_CHANDRA_DASHA" -> {
                val sun = grahaForLordName("Sun")
                val moon = grahaForLordName("Moon")
                val sunNav = navamsaDispositorOf(sun)
                val moonNav = navamsaDispositorOf(moon)
                BphsLiveChartApplication(
                    badgeLabel = "Sun (H${sun?.house ?: 1}, D-9 Lord ${sunNav?.name ?: "—"}) • Moon (H${moon?.house ?: 1}, D-9 Lord ${moonNav?.name ?: "—"}) • Active MD: ${activeMaha?.lord ?: "—"}",
                    verdictSanskrit = "सूर्यः H${sun?.house ?: 1} (${sun?.rasi?.sanskritName ?: ""}) नवांशेशः ${sunNav?.sanskritName ?: "—"}; चन्द्रः H${moon?.house ?: 1} (${moon?.rasi?.sanskritName ?: ""}) नवांशेशः ${moonNav?.sanskritName ?: "—"}।",
                    verdictHindi = "आपकी कुंडली में सूर्य भाव H${sun?.house ?: 1} (${sun?.rasi?.sanskritName ?: ""}) में और चन्द्रमा भाव H${moon?.house ?: 1} (${moon?.rasi?.sanskritName ?: ""}) में स्थित हैं। वर्तमान महादशा: ${activeMaha?.lord ?: "—"} → अन्तर्दशा: ${activeBhukti?.bhuktiLord ?: "—"}।",
                    verdictEnglish = "In your chart, Sun occupies H${sun?.house ?: 1} (${sun?.rasi?.sanskritName ?: ""}, D-9 dispositor ${sunNav?.name ?: "—"}) and Moon occupies H${moon?.house ?: 1} (${moon?.rasi?.sanskritName ?: ""}, D-9 dispositor ${moonNav?.name ?: "—"}). Active Vimshottari: ${activeMaha?.lord ?: "—"} MD → ${activeBhukti?.bhuktiLord ?: "—"} AD."
                )
            }

            "SC_CH12_13_MANGALA_BUDHA_DASHA" -> {
                val mars = grahaForLordName("Mars")
                val mercury = grahaForLordName("Mercury")
                val marsNav = navamsaDispositorOf(mars)
                val mercNav = navamsaDispositorOf(mercury)
                BphsLiveChartApplication(
                    badgeLabel = "Mars (H${mars?.house ?: 1}, D-9 Lord ${marsNav?.name ?: "—"}) • Mercury (H${mercury?.house ?: 1}, D-9 Lord ${mercNav?.name ?: "—"})",
                    verdictSanskrit = "भौमः H${mars?.house ?: 1} (${mars?.rasi?.sanskritName ?: ""}) नवांशेशः ${marsNav?.sanskritName ?: "—"}; बुधः H${mercury?.house ?: 1} (${mercury?.rasi?.sanskritName ?: ""}) नवांशेशः ${mercNav?.sanskritName ?: "—"}।",
                    verdictHindi = "आपकी कुंडली में मंगल भाव H${mars?.house ?: 1} (${mars?.rasi?.sanskritName ?: ""}, नवांशेश ${marsNav?.name ?: "—"}) में तथा बुध भाव H${mercury?.house ?: 1} (${mercury?.rasi?.sanskritName ?: ""}, नवांशेश ${mercNav?.name ?: "—"}) में स्थित होकर अपनी दशा-भुक्ति में भूमि, साहस, विद्या एवं व्यापार का फल देते हैं।",
                    verdictEnglish = "Mars occupies H${mars?.house ?: 1} (${mars?.rasi?.sanskritName ?: ""}, D-9 dispositor ${marsNav?.name ?: "—"}) and Mercury occupies H${mercury?.house ?: 1} (${mercury?.rasi?.sanskritName ?: ""}, D-9 dispositor ${mercNav?.name ?: "—"}), governing real estate, courage, intellect, and commerce in their Dasha-Bhukti periods."
                )
            }

            "SC_CH14_15_GURU_SHUKRA_DASHA" -> {
                val jupiter = grahaForLordName("Jupiter")
                val venus = grahaForLordName("Venus")
                val jupNav = navamsaDispositorOf(jupiter)
                val venNav = navamsaDispositorOf(venus)
                BphsLiveChartApplication(
                    badgeLabel = "Jupiter (H${jupiter?.house ?: 1}, D-9 Lord ${jupNav?.name ?: "—"}) • Venus (H${venus?.house ?: 1}, D-9 Lord ${venNav?.name ?: "—"})",
                    verdictSanskrit = "गुरुः H${jupiter?.house ?: 1} (${jupiter?.rasi?.sanskritName ?: ""}) नवांशेशः ${jupNav?.sanskritName ?: "—"}; शुक्रः H${venus?.house ?: 1} (${venus?.rasi?.sanskritName ?: ""}) नवांशेशः ${venNav?.sanskritName ?: "—"}।",
                    verdictHindi = "आपकी कुंडली में देवगुरु बृहस्पति भाव H${jupiter?.house ?: 1} (${jupiter?.rasi?.sanskritName ?: ""}, नवांशेश ${jupNav?.name ?: "—"}) में और शुक्र भाव H${venus?.house ?: 1} (${venus?.rasi?.sanskritName ?: ""}, नवांशेश ${venNav?.name ?: "—"}) में स्थित होकर अपनी १६ एवं २० वर्षीय दशाओं में ज्ञान, राजसम्मान, वाहन और ऐश्वर्य प्रदान करते हैं।",
                    verdictEnglish = "Jupiter occupies H${jupiter?.house ?: 1} (${jupiter?.rasi?.sanskritName ?: ""}, D-9 dispositor ${jupNav?.name ?: "—"}) and Venus occupies H${venus?.house ?: 1} (${venus?.rasi?.sanskritName ?: ""}, D-9 dispositor ${venNav?.name ?: "—"}), governing wisdom, treasury, marriage, and luxury across their 16-year and 20-year Mahadashas."
                )
            }

            else -> {
                val saturn = grahaForLordName("Saturn")
                val rahu = grahaForLordName("Rahu")
                val ketu = grahaForLordName("Ketu")
                BphsLiveChartApplication(
                    badgeLabel = "Saturn H${saturn?.house ?: 1} • Rahu H${rahu?.house ?: 1} • Ketu H${ketu?.house ?: 1} | Current: ${activeMaha?.lord ?: "—"} MD → ${activeBhukti?.bhuktiLord ?: "—"} AD",
                    verdictSanskrit = "शनिः H${saturn?.house ?: 1}, राहुः H${rahu?.house ?: 1}, केतुः H${ketu?.house ?: 1}; वर्तमान महादशा ${activeMaha?.lord ?: "—"} भुक्तिः ${activeBhukti?.bhuktiLord ?: "—"}।",
                    verdictHindi = "आपकी कुंडली में शनि भाव H${saturn?.house ?: 1} (${saturn?.rasi?.sanskritName ?: ""}), राहु भाव H${rahu?.house ?: 1} (${rahu?.rasi?.sanskritName ?: ""}) और केतु भाव H${ketu?.house ?: 1} (${ketu?.rasi?.sanskritName ?: ""}) में स्थित हैं। वर्तमान सक्रिय विंशोत्तरी दशा: ${activeMaha?.lord ?: "—"} महादशा → ${activeBhukti?.bhuktiLord ?: "—"} अन्तर्दशा (${activeBhukti?.endDate ?: activeMaha?.endDate ?: ""} तक)।",
                    verdictEnglish = "Saturn sits in H${saturn?.house ?: 1} (${saturn?.rasi?.sanskritName ?: ""}), Rahu in H${rahu?.house ?: 1} (${rahu?.rasi?.sanskritName ?: ""}), and Ketu in H${ketu?.house ?: 1} (${ketu?.rasi?.sanskritName ?: ""}). Active Vimshottari period: ${activeMaha?.lord ?: "—"} Mahadasha → ${activeBhukti?.bhuktiLord ?: "—"} Antardasha (until ${activeBhukti?.endDate ?: activeMaha?.endDate ?: "—"})."
                )
            }
        }
    }
}
