package com.example.data.model

import com.example.data.local.CanonicalShastraVerseEntity

/**
 * Canonical Trilingual Corpus for the 4 Classical Muhurta & Vivaha Granthas (#49..#52):
 * 11. Muhurat Chintamani (मुहूर्तचिन्तामणिः — आचार्य राम दैवज्ञः, 1600 CE) — Choosing the right time for rites and travel
 * 12. Muhurat Ganapati (मुहूर्तगणपतिः — गणपति दैवज्ञः, 1685 CE) — Ganapati's book of good times for every rite
 * 13. Muhurat Martanda (मुहूर्तमार्तण्डः — नारायण दैवज्ञः, 1571 CE) — Narayana Daivajna's classical book on muhurat
 * 14. Vivaha Vrindavana (विवाहवृन्दावनम् — केशवार्कः) — Classical book on Vivah Muhurat
 */
object MuhurtaGranthasCorpus {

    fun getMuhurtaVerses(): List<CanonicalShastraVerseEntity> = listOf(
        // =====================================================================
        // 11. MUHURAT CHINTAMANI (मुहूर्तचिन्तामणिः — आचार्य राम दैवज्ञः, 1600 CE)
        // =====================================================================
        CanonicalShastraVerseEntity(
            id = 1101L,
            granthaCode = "MUHURAT_CHINTAMANI",
            granthaOrder = 11,
            skandhaCode = "SHUBHASHUBHA_NAKSHATRA_PRAKARANA",
            chapterNumber = 1,
            verseReference = "Muhurta Chintamani • Prakaranas 1–2 (Shubhashubha & Nakshatra Prakarana)",
            domainCategory = "Panchanga Shuddhi, 7 Nakshatra Kulas & Tarabala-Chandrabala",
            titleSanskrit = "मुहूर्तचिन्तामणौ शुभाशुभ-नक्षत्रप्रकरणे पञ्चाङ्गशुद्धि-ताराचन्द्रबलनिरूपणम्",
            titleHindi = "मुहूर्तचिन्तामणि (राम दैवज्ञ): शुभाशुभ एवं नक्षत्र प्रकरण (सप्तविध नक्षत्र संज्ञा व तारा-चन्द्रबल)",
            titleEnglish = "Muhurta Chintamani: Electional Purity, Sevenfold Nakshatra Temperaments, Tarabala & Chandrabala",
            shlokaSanskrit = """
                तिथिर्वारश्च नक्षत्रं योगः करणमेव च।
                पञ्चाङ्गशुद्धिमादाय कुर्यात् कर्माणि पण्डितः॥१॥
                ध्रुवमृदुक्षिप्रचरोग्रतीक्ष्णमिश्राणि भानि क्रमशः फलं ददुः।
                ताराबलं चन्द्रबलं च शुद्धं सर्वार्थसिद्धिं जनयत्यवश्यम्॥२॥
                (Tithir vāraśca nakṣatraṃ yogaḥ karaṇam eva ca |
                Pañcāṅgaśuddhim ādāya kuryāt karmāṇi paṇḍitaḥ ||1||
                Dhruva-mṛdu-kṣipra-carogra-tīkṣṇa-miśrāṇi bhāni kramaśaḥ phalaṃ daduḥ |
                Tārābalaṃ candrabalaṃ ca śuddhaṃ sarvārthasiddhiṃ janayaty avaśyam ||2||)
            """.trimIndent(),
            arthHindi = """
                भावार्थ (आचार्य राम दैवज्ञ कृत मुहूर्तचिन्तामणिः — शुभाशुभ एवं नक्षत्र प्रकरण):
                १. पञ्चाङ्ग शुद्धि एवं दग्धा-मृत्युयोग परिहार: तिथि (रिक्ता व अमावास्या वर्जन), वार, नक्षत्र, योग (व्यतीपात व वैधृति वर्जन) और करण (विष्टि/भद्रा वर्जन)—इन पाँचों अङ्गों की शुद्धि देखकर ही विद्वान् को शुभ कार्य आरम्भ करने चाहिए।
                २. सप्तविध नक्षत्र एवं तारा-चन्द्रबल: नक्षत्रों के ७ वर्ग हैं—ध्रुव/स्थिर (रोहिणी, तीनों उत्तरा—गृहप्रवेश, राज्याभिषेक व बीजारोपण हेतु), मृदु (मृगशिरा, रेवती, चित्रा, अनुराधा—वस्त्रालङ्कार व मित्रता हेतु), क्षिप्र/लघु (अश्विनी, पुष्य, हस्त—यात्रा, व्यापार व विद्यारम्भ हेतु), चर (पुनर्वसु, स्वाती, श्रवण, धनिष्ठा, शतभिषा—वाहन व गमनागमन हेतु), उग्र, तीक्ष्ण और मिश्र। जन्म नक्षत्र से शुभ ताराबल (सम्पत्, क्षेम, साधक, मित्र, परममित्र) तथा जन्मराशि से शुभ चन्द्रबल (१, ३, ६, ७, १०, ११) होने पर सर्वार्थसिद्धि प्राप्त होती है।
            """.trimIndent(),
            meaningEnglish = """
                Translation & Commentary (Muhurta Chintamani of Acharya Rama Daivajna, 1600 CE — Prakaranas 1–2):
                1. Five-Limb Panchanga Shuddhi: Composed in Kashi in Shaka 1522 (1600 CE), Muhurta Chintamani is the supreme manual of Vedic electional astrology. It opens by mandating purification of Tithi (avoiding Rikta 4/9/14 and Amavasya for auspicious rites), Vara, Nakshatra, Yoga (avoiding Vyatipata, Vaidhriti, and Dagdha combinations), and Karana (avoiding Vishti/Bhadra).
                2. Sevenfold Nakshatra Classification & Tarabala-Chandrabala: Rites must match the temperament of the active star: Dhruva/Fixed (Rohini, 3 Uttaras) for foundations and coronations; Mridu/Soft (Mrigashira, Chitra, Anuradha, Revati) for fine arts and friendships; Kshipra/Swift (Ashwini, Pushya, Hasta) for commerce, medicine, and short journeys; Chara/Movable (Punarvasu, Swati, Shravana, Dhanishta, Shatabhisha) for vehicles and travel. Purity of Tarabala (2nd Sampat, 4th Kshema, 6th Sadhaka, 8th Mitra, 9th Parama-Mitra) and Chandrabala (Moon in 1, 3, 6, 7, 10, 11 from Janma Rashi) guarantees success.
            """.trimIndent(),
            chartRuleKey = "MC_SHUBHASHUBHA_NAKSHATRA"
        ),
        CanonicalShastraVerseEntity(
            id = 1102L,
            granthaCode = "MUHURAT_CHINTAMANI",
            granthaOrder = 11,
            skandhaCode = "SAMSKARA_VIVAHA_PRAKARANA",
            chapterNumber = 5,
            verseReference = "Muhurta Chintamani • Prakaranas 5–7 (Samskara, Vivaha & Dviragamana Prakarana)",
            domainCategory = "16 Vedic Samskaras, Vivaha Muhurta & Lagna Shuddhi",
            titleSanskrit = "संस्कार-विवाह-द्विरागमनप्रकरणेषु गुरुशुक्रबलं लग्नशुद्धिश्च",
            titleHindi = "संस्कार, विवाह एवं द्विरागमन प्रकरण: गुरु-शुक्र बल एवं विवाह लग्न शुद्धि",
            titleEnglish = "Rites of Passage (Samskaras), Marriage Elections, Jupiter-Venus Strength & Lagna Purification",
            shlokaSanskrit = """
                गुरौ भृगौ वास्तमिते शिशुत्वे वृद्धत्वभाजि क्षयगे न कुर्यात्।
                विवाहयज्ञोपवीतप्रतिष्ठाः केन्द्रे त्रिकोणे शुभदः सुरेज्यः॥१॥
                लग्नाद् व्यये द्यूतगृहे च पापाः वर्ज्या विवाहेऽष्टमगश्च भौमः।
                केन्द्रत्रिकोणायगताः सुसौम्याः कुर्वन्ति दाम्पत्यसुखं चिरं हि॥२॥
                (Gurau bhṛgau vāstamite śiśutve vṛddhatvabhāji kṣayage na kuryāt |
                Vivāha-yajñopavīta-pratiṣṭhāḥ kendre trikoṇe śubhadaḥ surejyaḥ ||1||
                Lagnād vyaye dyūtagṛhe ca pāpāḥ varjyā vivāhe'ṣṭamagaśca bhaumaḥ |
                Kendratrikoṇāyagatāḥ susaumyāḥ kurvanti dāmpatyasukhaṃ ciraṃ hi ||2||)
            """.trimIndent(),
            arthHindi = """
                भावार्थ (मुहूर्तचिन्तामणिः — संस्कार, विवाह एवं द्विरागमन प्रकरण):
                १. गुरु एवं शुक्र के अस्तोदय विचार: देवगुरु बृहस्पति अथवा शुक्र के अस्त (Combust) काल में, उनके बालत्व या वृद्धत्व काल में तथा सिंहस्थ/मकरस्थ दोषकाल में विवाह, उपनयन (यज्ञोपवीत), देवप्रतिष्ठा और गृहारम्भ आदि कार्य नहीं करने चाहिए।
                २. विवाह लग्न शुद्धि: विवाह लग्न से सप्तम, अष्टम और द्वादश भाव ग्रह-रहित (विशेषतः पापग्रह एवं अष्टम मङ्गल से रहित) होने चाहिए तथा केन्द्र (१, ४, १०), त्रिकोण (५, ९) और एकादश भाव में शुभ ग्रह (गुरु, शुक्र, बुध) स्थित होने पर अखण्ड दाम्पत्य सुख प्राप्त होता है।
            """.trimIndent(),
            meaningEnglish = """
                Translation & Commentary (Muhurta Chintamani — Samskara & Vivaha Prakaranas):
                1. Jupiter & Venus Heliacal Visibility: Major life-cycle sacraments—Upanayana (sacred thread), Vivaha (marriage), temple consecration, and housewarming—must never be performed when Jupiter or Venus is heliacally set (Combust/Astamaya) or in infancy/senescence (Balya/Vriddhatva).
                2. Vivaha Lagna Shuddhi: In the elected marriage chart, the 7th, 8th, and 12th houses must be free of malefics (especially avoiding Mars in the 8th), while natural benefics (Jupiter, Venus, Mercury) occupying Kendras, Trikonas, or the 11th house confer lifelong conjugal felicity.
            """.trimIndent(),
            chartRuleKey = "MC_SAMSKARA_VIVAHA"
        ),
        CanonicalShastraVerseEntity(
            id = 1103L,
            granthaCode = "MUHURAT_CHINTAMANI",
            granthaOrder = 11,
            skandhaCode = "YATRA_RAJYABHISHEKA_PRAKARANA",
            chapterNumber = 9,
            verseReference = "Muhurta Chintamani • Prakaranas 9–10 (Raja-Abhisheka & Yatra Prakarana)",
            domainCategory = "Travel Elections (Yatra), Dishashoola, Yogini Vasa & Sammukha Chandra",
            titleSanskrit = "राजाभिषेक-यात्राप्रकरणयोः दिक्शूल-योगिनीवास-सम्मुखचन्द्रविचारः",
            titleHindi = "यात्रा एवं राज्याभिषेक प्रकरण: दिशाशूल, योगिनी-वास एवं सम्मुख चन्द्र विचार",
            titleEnglish = "Choosing the Right Time for Travel & Investiture: Directional Taboos, Yogini & Facing Moon",
            shlokaSanskrit = """
                शूलं रवौ शुक्रबुधे प्रतीच्यां सोमे शनौ प्राग्दिशि दक्षिणायाम्।
                गुरौ कुजे चोत्तरतः प्रयाणे वर्ज्यं बुधैर्यात्रिककार्यसिद्ध्यै॥१॥
                चन्द्रः पुरस्तात् सुखसम्पदर्थो दक्षिणतो द्रव्यकरः प्रयाणे।
                पृष्ठे तु नाशो वामगतो विषादो लग्ने शुभे सिद्धिमुपैति याता॥२॥
                (Śūlaṃ ravau śukrabudhe pratīcyāṃ some śanau prāgdiśi dakṣiṇāyām |
                Gurau kuje cottarataḥ prayāṇe varjyaṃ budhair yātrikakāryasiddhyai ||1||
                Candraḥ purastāt sukhasampadartho dakṣiṇato dravyakaraḥ prayāṇe |
                Pṛṣṭhe tu nāśo vāmagato viṣādo lagne śubhe siddhim upaiti yātā ||2||)
            """.trimIndent(),
            arthHindi = """
                भावार्थ (मुहूर्तचिन्तामणिः — यात्रा एवं राज्याभिषेक प्रकरण):
                १. वारानुसार दिशाशूल (Dishashoola): रविवार व शुक्रवार को पश्चिम दिशा में, सोमवार व शनिवार को पूर्व दिशा में, गुरुवार को दक्षिण दिशा में तथा मङ्गलवार व बुधवार को उत्तर दिशा में यात्रा में दिशाशूल होता है (अत्यावश्यक यात्रा में परिहार-द्रव्य ग्रहण कर प्रस्थान करें)।
                २. यात्रा में चन्द्रमा की दिशा एवं लग्न: यात्रा के समय सम्मुख (सामने) या दाहिने (दक्षिण पार्श्व) का चन्द्रमा सुख, धन और कार्य-सिद्धि देता है, जबकि पीठ पीछे या बाएँ चन्द्रमा कष्टप्रद होता है। यात्रा लग्न के केन्द्र में शुभ ग्रह और ३, ६, ११ में पापग्रह होने पर यात्री सकुशल मनोरथ सिद्ध कर लौटता है।
            """.trimIndent(),
            meaningEnglish = """
                Translation & Commentary (Muhurta Chintamani — Yatra & Raja-Abhisheka Prakaranas):
                1. Weekday Directional Taboos (Dishashoola): For safe and victorious travel, avoid departing West on Sunday and Friday, East on Monday and Saturday, South on Thursday, and North on Tuesday and Wednesday (unless mitigated by classical Prasthana remedies).
                2. Facing Moon (Sammukha Chandra) & Travel Lagna: Traveling toward the direction of the transiting Moon (Sammukha) or keeping the Moon to one's right confers wealth and safe arrival, whereas a Moon behind or to the left brings delays. Benefics in Kendras and malefics in the 3rd, 6th, or 11th of the departure Lagna ensure complete success of the journey.
            """.trimIndent(),
            chartRuleKey = "MC_YATRA_DIRECTION"
        ),
        CanonicalShastraVerseEntity(
            id = 1104L,
            granthaCode = "MUHURAT_CHINTAMANI",
            granthaOrder = 11,
            skandhaCode = "VASTU_GRIHAPRAVESHA_PRAKARANA",
            chapterNumber = 11,
            verseReference = "Muhurta Chintamani • Prakaranas 11–12 (Vastu & Griha-Pravesha Prakarana)",
            domainCategory = "Architecture (Vastu), Foundation Laying & Housewarming (Griha-Pravesha)",
            titleSanskrit = "वास्तु-गृहप्रवेशप्रकरणयोः राहुमुख-कलशचक्र-स्थिरलग्ननिरूपणम्",
            titleHindi = "वास्तु एवं गृहप्रवेश प्रकरण: वास्तुपुरुष, राहुमुख, कलशचक्र एवं स्थिर लग्न शुद्धि",
            titleEnglish = "Vastu Foundation & Housewarming Elections: Vastu-Purusha, Kalasha-Chakra & Fixed Ascendants",
            shlokaSanskrit = """
                स्थिरांशलग्ने स्थिरभे सुवारे शुक्लस्य पक्षे शुभयोगयुक्ते।
                गृहप्रवेशो धनधान्यपुत्रवृद्धिं करोत्यष्टमशुद्धिलग्ने॥१॥
                लग्नात् सुखे केन्द्रगते सुरेज्ये शुक्रेऽथवा बन्धुसुखे समृद्धिः।
                रिपौ कुजे लाभगते च मन्दे वास्तुस्थिरत्वं लभते चिराय॥२॥
                (Sthirāṃśalagne sthirabhe suvāre śuklasya pakṣe śubhayogayukte |
                Gṛhapraveśo dhanadhānyaputravṛddhiṃ karoty aṣṭamaśuddhilagne ||1||
                Lagnāt sukhe kendragate surejye śukre'thavā bandhusukhe samṛddhiḥ |
                Ripau kuje lābhagate ca mande vāstusthiratvaṃ labhate cirāya ||2||)
            """.trimIndent(),
            arthHindi = """
                भावार्थ (मुहूर्तचिन्तामणिः — वास्तु एवं गृहप्रवेश प्रकरण):
                १. गृहप्रवेश मुहूर्त सूत्र: स्थिर राशि के लग्न (वृषभ, सिंह, वृश्चिक, कुम्भ), स्थिर नवांश, स्थिर/मृदु नक्षत्र, शुभ वार (सोम, बुध, गुरु, शुक्र) और शुक्ल पक्ष में अष्टम-शुद्ध लग्न में किया गया नूतन गृहप्रवेश धन-धान्य और वंश-वृद्धि करने वाला होता है।
                २. चतुर्थ भाव एवं वास्तु स्थायित्व: गृहप्रवेश लग्न से चतुर्थ या केन्द्र में बृहस्पति अथवा शुक्र हों तथा तृतीय, षष्ठ या एकादश में मङ्गल/शनि हों, तो वह भवन दीर्घकाल तक सुख-शान्ति और ऐश्वर्य का केन्द्र बना रहता है।
            """.trimIndent(),
            meaningEnglish = """
                Translation & Commentary (Muhurta Chintamani — Vastu & Griha-Pravesha Prakaranas):
                1. Housewarming Election (Griha-Pravesha): Entering a new home during the waxing fortnight (Shukla Paksha) on a benefic weekday under a Fixed Ascendant (Taurus, Leo, Scorpio, Aquarius), Fixed Navamsa, and Dhruva/Mridu Nakshatra with an unblemished 8th house brings lasting wealth, grain, and family growth.
                2. 4th House Fortification: When Jupiter or Venus occupies the 4th house or a Kendra while Mars and Saturn occupy Upachaya houses (3rd, 6th, 11th), the dwelling enjoys multi-generational stability and domestic harmony.
            """.trimIndent(),
            chartRuleKey = "MC_VASTU_GRIHAPRAVESHA"
        ),

        // =====================================================================
        // 12. MUHURAT GANAPATI (मुहूर्तगणपतिः — गणपति दैवज्ञः, 1685 CE)
        // =====================================================================
        CanonicalShastraVerseEntity(
            id = 1201L,
            granthaCode = "MUHURAT_GANAPATI",
            granthaOrder = 12,
            skandhaCode = "PANCHANGA_LAGNA_PRAKARANA",
            chapterNumber = 1,
            verseReference = "Muhurta Ganapati • Prakaranas 1–9 (Samvatsara to Lagna Prakarana)",
            domainCategory = "Ganapati's Ninefold Time Limbs & Lagna-Bala Rules",
            titleSanskrit = "मुहूर्तगणपतौ संवत्सर-मास-तिथि-वार-नक्षत्र-योग-करण-लग्नप्रकरणानि",
            titleHindi = "मुहूर्तगणपति (गणपति दैवज्ञ): संवत्सर से लग्न पर्यन्त ९ काल-अङ्ग एवं लग्नबल",
            titleEnglish = "Ganapati's Book of Good Times: The Nine Temporal Limbs & Supreme Power of the Elected Lagna",
            shlokaSanskrit = """
                लम्बेदरं विघ्नहरं प्रणम्य मुहूर्तशास्त्रं गणपतिस्तनोति।
                तिथ्यादिदोषाः शतशोऽपि नश्यन्त्येकस्य लग्नस्य बलेन सद्यः॥१॥
                केन्द्रे त्रिकोणे च शुभग्रहाढ्ये पापैस्त्रिषड्ायगतैर्विशुद्धे।
                लग्ने कृतं कर्म समस्तसिद्धिं ददाति नृणां गणपतिप्रणीतम्॥२॥
                (Lambodaraṃ vighnaharaṃ praṇamya muhūrtaśāstraṃ gaṇapatis tanoti |
                Tithyādidoṣāḥ śataśo'pi naśyanty ekasya lagnasya balena sadyaḥ ||1||
                Kendre trikoṇe ca śubhagrahāḍhye pāpais triṣaḍāyagatair viśuddhe |
                Lagne kṛtaṃ karma samastasiddhiṃ dadāti nṛṇāṃ gaṇapatipraṇītam ||2||)
            """.trimIndent(),
            arthHindi = """
                भावार्थ (गणपति दैवज्ञ कृत मुहूर्तगणपतिः — पञ्चाङ्ग एवं लग्न प्रकरण):
                १. लग्न शुद्धि की सर्वोच्चता: रावल हरिराम के पुत्र गणपति दैवज्ञ (१६८५ ई०) कहते हैं कि तिथि, वार, नक्षत्र आदि के सौ दोष भी केवल एक सुदृढ़ और शुद्ध लग्न के बल से तत्क्षण नष्ट हो जाते हैं!
                २. सर्वसिद्धिकर मुहूर्त लग्न: जिस मुहूर्त लग्न के केन्द्र (१, ४, ७, १०) और त्रिकोण (५, ९) में शुभ ग्रह (गुरु, शुक्र, बुध, पूर्ण चन्द्र) हों तथा पापग्रह तृतीय, षष्ठ और एकादश (३, ६, ११) में स्थित हों, उस लग्न में किया गया प्रत्येक संस्कार और कर्म पूर्ण सिद्धि देता है।
            """.trimIndent(),
            meaningEnglish = """
                Translation & Commentary (Muhurta Ganapati of Ganapati Daivajna, 1685 CE — Prakaranas 1–9):
                1. Supremacy of the Elected Ascendant: Composed in 22 comprehensive Prakaranas by Ganapati Daivajna (son of Hari Shankar / Raval Harirama), Muhurta Ganapati systematically treats Samvatsara, Ayana, Ritu, Masa, Tithi, Vara, Nakshatra, Yoga, Karana, and Lagna. Its cardinal aphorism declares that a hundred minor Panchanga blemishes are immediately neutralized by the strength of a single fortified Ascendant (Lagna-Bala).
                2. The Ideal Electional Chart: When natural benefics occupy Kendras and Trikonas while malefics are placed in the 3rd, 6th, and 11th houses (Trishadaya), any rite initiated in that Lagna attains complete fulfillment.
            """.trimIndent(),
            chartRuleKey = "MG_PANCHANGA_LAGNA_BALA"
        ),
        CanonicalShastraVerseEntity(
            id = 1202L,
            granthaCode = "MUHURAT_GANAPATI",
            granthaOrder = 12,
            skandhaCode = "SAMSKARA_VIDYA_UPANAYANA_PRAKARANA",
            chapterNumber = 12,
            verseReference = "Muhurta Ganapati • Prakaranas 12–16 (Garbhadhana, Namakarana, Vidyarambha, Upanayana & Vivaha)",
            domainCategory = "Every Life Rite: Naming, Education, Sacred Thread & Marriage",
            titleSanskrit = "मुहूर्तगणपतौ नामकरण-अन्नप्राशन-विद्यारम्भ-उपनयन-विवाहप्रकरणानि",
            titleHindi = "मुहूर्तगणपति: नामकरण, अन्नप्राशन, विद्यारम्भ, उपनयन एवं विवाह के शुभ मुहूर्त",
            titleEnglish = "Good Times for Every Rite: Naming, First Solid Food, Initiation into Learning, Upanayana & Marriage",
            shlokaSanskrit = """
                अन्नप्राशनमुत्तमं दशमभे शुद्धे विधौ मङ्गलं
                विद्यारम्भविधौ बुधो बलियुतः केन्द्रे गुरुर्वा भृगुः।
                विप्रस्योपनये बली दिनमणिश्चन्द्रो गुरौ वा बली
                कन्यादानविधौ च सप्तमगृहं शुद्धं सदा शस्यते॥१॥
                (Annaprāśanam uttamaṃ daśamabhe śuddhe vidhau maṅgalaṃ
                vidyārambhavidhau budho baliyutaḥ kendre gurur vā bhṛguḥ |
                Viprasyopanaye balī dinamaṇiś candro gurau vā balī
                kanyādānavidhau ca saptamagṛhaṃ śuddhaṃ sadā śasyate ||1||)
            """.trimIndent(),
            arthHindi = """
                भावार्थ (मुहूर्तगणपतिः — संस्कार प्रकरण):
                १. प्रत्येक संस्कार का विशिष्ट ग्रह-बल: अन्नप्राशन संस्कार में दशम भाव और चन्द्रमा की शुद्धि; विद्यारम्भ एवं अक्षरारम्भ में बुध, गुरु या शुक्र का केन्द्र/त्रिकोण में बली होना; उपनयन (यज्ञोपवीत) में सूर्य, चन्द्र और बृहस्पति का बल; तथा विवाह (कन्यादान) में सप्तम व अष्टम भाव की पूर्ण शुद्धि परम आवश्यक है।
            """.trimIndent(),
            meaningEnglish = """
                Translation & Commentary (Muhurta Ganapati — Rites of Passage Prakaranas):
                1. Specific Planetary Guardians for Each Rite: Ganapati Daivajna assigns distinct planetary requirements for every ceremony: an unblemished 10th house and strong Moon for Annaprashana (first solid food); a strong Mercury, Jupiter, or Venus in angles/trines for Vidyarambha (commencing education); a strong Sun, Moon, and Jupiter for Upanayana (Vedic initiation); and an unblemished 7th and 8th house for Vivaha.
            """.trimIndent(),
            chartRuleKey = "MG_SAMSKARA_RITES"
        ),
        CanonicalShastraVerseEntity(
            id = 1203L,
            granthaCode = "MUHURAT_GANAPATI",
            granthaOrder = 12,
            skandhaCode = "KRISHI_VYAVAHARA_PRATISHTHA_PRAKARANA",
            chapterNumber = 18,
            verseReference = "Muhurta Ganapati • Prakaranas 18–22 (Vastu, Yatra, Krishi, Vyavahara & Deva-Pratishtha)",
            domainCategory = "Commerce, Agriculture, Legal/State Affairs & Consecration",
            titleSanskrit = "मुहूर्तगणपतौ कृषि-वाणिज्य-व्यवहार-देवप्रतिष्ठाप्रकरणानि",
            titleHindi = "मुहूर्तगणपति: कृषि, व्यापार-वाणिज्य, राजकाज एवं देव-प्रतिष्ठा मुहूर्त",
            titleEnglish = "Good Times for Commerce, Agriculture, Treasury, Statecraft & Temple Consecration",
            shlokaSanskrit = """
                वाणिज्ये क्रयविक्रये च सुलभं क्षिप्रं ध्रुवं वा भवेत्
                केन्द्रे सौम्ययुते धनायभवने लाभप्रदं सर्वदा।
                देवानां च निवेशने गुरुबले लग्ने शुभे सुस्थिरे
                राष्ट्रक्षेमकरं भवत्यविकलं शास्त्रोक्तमार्गेण हि॥१॥
                (Vāṇijye krayavikraye ca sulabhaṃ kṣipraṃ dhruvaṃ vā bhavet
                kendre saumyayute dhanāyabhavane lābhapradaṃ sarvadā |
                Devānāṃ ca niveśane gurubale lagne śubhe susthire
                rāṣṭrakṣemakaraṃ bhavaty avikalaṃ śāstroktamārgeṇa hi ||1||)
            """.trimIndent(),
            arthHindi = """
                भावार्थ (मुहूर्तगणपतिः — वाणिज्य, कृषि एवं प्रतिष्ठा प्रकरण):
                १. व्यापार एवं क्रय-विक्रय मुहूर्त: क्षिप्र नक्षत्र (अश्विनी, पुष्य, हस्त) में क्रय और मृदु/चर नक्षत्र में विक्रय तथा द्वितीय, दशम और एकादश भाव में बुध/गुरु/शुक्र की स्थिति वाणिज्य में निरन्तर लाभ देती है।
                २. देव-प्रतिष्ठा एवं जलाशय: उत्तरायण सूर्य, गुरु-शुक्र उदय और स्थिर या द्विस्वभाव शुभ लग्न में की गई देव-प्रतिष्ठा कुल और राष्ट्र का कल्याण करती है।
            """.trimIndent(),
            meaningEnglish = """
                Translation & Commentary (Muhurta Ganapati — Commerce, Agriculture & Consecration):
                1. Commercial & Financial Elections: Buying under Kshipra stars (Ashwini, Pushya, Hasta) and selling or expanding under Chara/Mridu stars with Mercury, Jupiter, or Venus fortifying the 2nd, 10th, and 11th houses yields abundant profit.
                2. Consecration (Deva-Pratishtha): Installing sacred images or public institutions during Uttarayana with strong Jupiter and a Fixed/Dual benefic Ascendant brings enduring prosperity to the community.
            """.trimIndent(),
            chartRuleKey = "MG_VYAVAHARA_KRISHI"
        ),

        // =====================================================================
        // 13. MUHURAT MARTANDA (मुहूर्तमार्तण्डः — नारायण दैवज्ञः, 1571 CE)
        // =====================================================================
        CanonicalShastraVerseEntity(
            id = 1301L,
            granthaCode = "MUHURAT_MARTANDA",
            granthaOrder = 13,
            skandhaCode = "TYAJYA_NAKSHATRA_PRAKARANA",
            chapterNumber = 1,
            verseReference = "Muhurta Martanda • Prakaranas 1–2 (Tyajya & Nakshatra Prakarana, with Martanda-Vallabha Tika)",
            domainCategory = "Tyajya Ghati Avoidance, Abhijit Muhurta & Nakshatra Rules",
            titleSanskrit = "मुहूर्तमार्तण्डे त्याज्य-नक्षत्रप्रकरणयोः अभिजित्-अमृतघटी-दोषपरिहारनिरूपणम्",
            titleHindi = "मुहूर्तमार्तण्ड (नारायण दैवज्ञ): त्याज्य एवं नक्षत्र प्रकरण (अभिजित् मुहूर्त व अमृत घटी)",
            titleEnglish = "Muhurta Martanda of Narayana Daivajna: Inauspicious Ghatis (Tyajya), Abhijit Muhurta & Star Rules",
            shlokaSanskrit = """
                त्याज्यं घटीचतुष्कं हि विषनाड्यां शुभक्रियां।
                अमृतं सिद्धियोगश्च सर्वदोषहरो मतः॥१॥
                चक्रायुधो यथा दैत्यान् हन्ति युद्धे सुदर्शनः।
                तथाभिजिन्मुहूर्तोऽपि दोषान् हन्ति सहस्रशः॥२॥
                (Tyājyaṃ ghaṭīcatuṣkaṃ hi viṣanāḍyāṃ śubhakriyām |
                Amṛtaṃ siddhiyogaśca sarvadoṣaharo mataḥ ||1||
                Cakrāyudho yathā daityān hanti yuddhe sudarśanaḥ |
                Tathābhijinmuhūrto'pi doṣān hanti sahasraśaḥ ||2||)
            """.trimIndent(),
            arthHindi = """
                भावार्थ (आचार्य नारायण दैवज्ञ कृत मुहूर्तमार्तण्डः — त्याज्य एवं नक्षत्र प्रकरण):
                १. विषघटी त्याग एवं अमृतघटी ग्रहण: शकाब्द १४९३ (१५७१ ई०) में रचित १६० श्लोकों के इस अद्वितीय ग्रन्थ (स्वकृत 'मार्तण्डवल्लभा' टीका सहित) में नारायण दैवज्ञ कहते हैं कि प्रत्येक नक्षत्र में निर्धारित ४ घटी के 'विषनाडी/त्याज्य काल' को शुभ कार्यों में छोड़ देना चाहिए तथा 'अमृत घटी' व सिद्धियोग को ग्रहण करना चाहिए।
                २. अभिजित् मुहूर्त का सुदर्शन-समान प्रताप: जिस प्रकार भगवान् विष्णु का सुदर्शन चक्र युद्ध में दैत्यों का नाश कर देता है, उसी प्रकार मध्याह्न का 'अभिजित् मुहूर्त' (बुधवार को छोड़कर) सहस्रों पञ्चाङ्ग दोषों का नाश कर कार्य सिद्ध करता है।
            """.trimIndent(),
            meaningEnglish = """
                Translation & Commentary (Muhurta Martanda of Narayana Daivajna, 1571 CE — Prakaranas 1–2):
                1. Vishanadi (Tyajya) vs. Amrita Ghatis: Composed in 1571 CE in 11 Prakaranas (160 verses in diverse classical meters accompanied by the author's own Martanda-Vallabha commentary), Muhurta Martanda opens with the exact calculation of the 4 inauspicious Ghatis (96 minutes of Vishanadi/Tyajya) in each Nakshatra to be avoided, contrasted with the auspicious Amrita-Ghatis.
                2. Power of Abhijit Muhurta: Just as Lord Vishnu's Sudarshana discus destroys demons in battle, the midday solar Abhijit Muhurta (except on Wednesdays when traveling North) neutralizes thousands of electional flaws.
            """.trimIndent(),
            chartRuleKey = "MM_TYAJYA_ABHIJIT"
        ),
        CanonicalShastraVerseEntity(
            id = 1302L,
            granthaCode = "MUHURAT_MARTANDA",
            granthaOrder = 13,
            skandhaCode = "SAMSKARA_VIVAHA_AGNYADHANA_PRAKARANA",
            chapterNumber = 3,
            verseReference = "Muhurta Martanda • Prakaranas 3–5 (Samskara, Vivaha & Agnyadhana Prakarana)",
            domainCategory = "Martanda Samskara, Vivaha & Sacred Fire Rules",
            titleSanskrit = "मुहूर्तमार्तण्डे संस्कार-विवाह-अग्न्याधानप्रकरणानि",
            titleHindi = "मुहूर्तमार्तण्ड: संस्कार, विवाह (त्रिबल व जामित्र शुद्धि) एवं अग्न्याधान प्रकरण",
            titleEnglish = "Muhurta Martanda on Rites, Marriage (Jamitra & Tribala Purity) & Sacred Fire Installation",
            shlokaSanskrit = """
                जामित्रं सप्तमं स्थानं शुद्धं कार्यं विवाहितुः।
                चन्द्रसूर्यगुरूणां च बलं स्त्रीपुंसयोः शुभम्॥१॥
                आधाने भार्गवो जीवो बुधो वा केन्द्रकोणगः।
                यजमानस्य दीर्घायुः प्रजावृद्धिं करोति हि॥२॥
                (Jāmitraṃ saptamaṃ sthānaṃ śuddhaṃ kāryaṃ vivāhituḥ |
                Candrasūryagurūṇāṃ ca balaṃ strīpuṃsayoḥ śubham ||1||
                Ādhāne bhārgavo jīvo budho vā kendrakoṇagaḥ |
                Yajamānasya dīrghāyuḥ prajāvṛddhiṃ karoti hi ||2||)
            """.trimIndent(),
            arthHindi = """
                भावार्थ (मुहूर्तमार्तण्डः — संस्कार, विवाह एवं अग्न्याधान प्रकरण):
                १. जामित्र शुद्धि एवं त्रिबल: नारायण दैवज्ञ विवाह में 'जामित्र' (लग्न व चन्द्र से सप्तम स्थान) की पूर्ण निर्दोषता तथा वर के लिए सूर्य-बल, कन्या के लिए गुरु-बल और दोनों के लिए चन्द्र-बल (त्रिबल शुद्धि) को अनिवार्य बताते हैं।
                २. अग्न्याधान एवं यज्ञ मुहूर्त: वैदिक अग्न्याधान एवं हवन-यज्ञ के समय शुक्र, गुरु या बुध का केन्द्र/त्रिकोण में होना यजमान को दीर्घायु, तेज और सन्तति-समृद्धि देता है।
            """.trimIndent(),
            meaningEnglish = """
                Translation & Commentary (Muhurta Martanda — Samskara, Vivaha & Agnyadhana):
                1. Jamitra Purity & Threefold Strength: Narayana Daivajna emphasizes complete purity of the Jamitra (7th house from the Ascendant and Moon) in marriage elections, together with Sun-strength (Surya-Bala) for the groom, Jupiter-strength (Guru-Bala) for the bride, and Moon-strength (Chandra-Bala) for both.
                2. Agnyadhana (Sacred Fire & Ritual Initiation): Installing sacred fire or initiating major spiritual vows when Venus, Jupiter, or Mercury occupies a Kendra or Trikona grants longevity and lineage prosperity.
            """.trimIndent(),
            chartRuleKey = "MM_VIVAHA_AGNYADHANA"
        ),
        CanonicalShastraVerseEntity(
            id = 1303L,
            granthaCode = "MUHURAT_MARTANDA",
            granthaOrder = 13,
            skandhaCode = "VASTU_YATRA_GOCHARA_PRAKARANA",
            chapterNumber = 6,
            verseReference = "Muhurta Martanda • Prakaranas 6–11 (Vastu, Yatra, Sankranti & Gochara Prakarana)",
            domainCategory = "Vastu, Travel, Solar Ingress (Sankranti) & Gochara Vedha",
            titleSanskrit = "मुहूर्तमार्तण्डे वास्तु-यात्रा-संक्रान्ति-गोचरप्रकरणानि",
            titleHindi = "मुहूर्तमार्तण्ड: वास्तु, यात्रा, संक्रान्ति पुण्यकाल एवं गोचर-वेध प्रकरण",
            titleEnglish = "Muhurta Martanda on Architecture, Travel, Solar Ingresses (Sankranti) & Gochara Vedha",
            shlokaSanskrit = """
                रवेस्त्रिदशदिग्भागे चन्द्रस्य तृतीयेऽर्कजे।
                षष्ठे लाभे च गोचारे सर्वसिद्धिः प्रजायते॥१॥
                गुरुर्द्विपञ्चसप्तस्थो नवैकादशगोऽपि वा।
                जन्मराशेः शुभं कुर्यादवेधो यदि तिष्ठति॥२॥
                (Raves tridaśadigbhāge candrasya tṛtīye'rkaje |
                Ṣaṣṭhe lābhe ca gocāre sarvasiddhiḥ prajāyate ||1||
                Gurur dvipañcasaptastho navaikādaśago'pi vā |
                Janmarāśeḥ śubhaṃ kuryād avedho yadi tiṣṭhati ||2||)
            """.trimIndent(),
            arthHindi = """
                भावार्थ (मुहूर्तमार्तण्डः — वास्तु, यात्रा, संक्रान्ति एवं गोचर प्रकरण):
                १. गोचर सिद्धि सूत्र: जन्मराशि से सूर्य व मङ्गल ३, ६, १०, ११ भावों में तथा शनि ३, ६, ११ भावों में गोचर करते समय सर्वार्थसिद्धि देते हैं।
                २. गुरु गोचर एवं वेध विचार: देवगुरु बृहस्पति जन्मराशि से २, ५, ७, ९ और ११वें भाव में गोचर करते हुए यदि वेध-रहित (अविद्ध) हों, तो विवाह, पदोन्नति और समस्त शुभ कार्यों के द्वार खोल देते हैं।
            """.trimIndent(),
            meaningEnglish = """
                Translation & Commentary (Muhurta Martanda — Vastu, Yatra, Sankranti & Gochara Prakaranas):
                1. Transit Fructification (Gochara): Sun and Mars transiting the 3rd, 6th, 10th, and 11th from the natal Moon, and Saturn transiting the 3rd, 6th, and 11th, confer victory in undertakings.
                2. Unobstructed Jupiter Transit: Jupiter transiting the 2nd, 5th, 7th, 9th, or 11th from the natal Moon without Vedha obstruction opens the primary auspicious window for marriage, housewarming, and career elevation.
            """.trimIndent(),
            chartRuleKey = "MM_GOCHARA_SANKRANTI"
        ),

        // =====================================================================
        // 14. VIVAHA VRINDAVANA (विवाहवृन्दावनम् — केशवार्कः)
        // =====================================================================
        CanonicalShastraVerseEntity(
            id = 1401L,
            granthaCode = "VIVAHA_VRINDAVANA",
            granthaOrder = 14,
            skandhaCode = "TRIBALA_GURUSHUKRA_ADHYAYA",
            chapterNumber = 1,
            verseReference = "Vivaha Vrindavana • Adhyayas 1–4 (Varsha-Masa, Guru-Shukra Astamaya & Tribala Shuddhi)",
            domainCategory = "Marriage Months, Guru-Shukra Visibility & Bride-Groom Tribala Shuddhi",
            titleSanskrit = "विवाहवृन्दावने सूर्य-चन्द्र-गुरुत्रिबलशुद्धिः गुरुशुक्रास्तमयविचारश्च",
            titleHindi = "विवाहवृन्दावनम् (केशवार्क): वर-कन्या त्रिबल शुद्धि (सूर्य, गुरु, चन्द्र बल) एवं गुरु-शुक्र अस्त विचार",
            titleEnglish = "Vivaha Vrindavana of Keshavarka: Solar Months, Heliacal Visibility & Threefold Strength (Tribala)",
            shlokaSanskrit = """
                माघे फाल्गुनवैशाखज्येष्ठेषु च शुभो विधिः।
                मार्गशीर्षे तथा प्रोक्तो विवाहो मुनिपुङ्गवैः॥१॥
                वरस्य भास्करबलं कन्यायाश्च बृहस्पतिः।
                उभयोश्चन्द्रमाः शुद्धो विवाहे त्रिबलं स्मृतम्॥२॥
                (Māghe phālgunavaiśākhajyeṣṭheṣu ca śubho vidhiḥ |
                Mārgaśīrṣe tathā prokto vivāho munipuṅgavaiḥ ||1||
                Varasya bhāskarabalaṃ kanyāyāśca bṛhaspatiḥ |
                Ubhayoś candramāḥ śuddho vivāhe tribalaṃ smṛtam ||2||)
            """.trimIndent(),
            arthHindi = """
                भावार्थ (आचार्य केशवार्क कृत विवाहवृन्दावनम् — मास एवं त्रिबल शुद्धि अध्याय):
                १. प्रशस्त विवाह मास: मार्गशीर्ष, माघ, फाल्गुन, वैशाख और ज्येष्ठ मास विवाह के लिए सर्वोत्तम कहे गए हैं (गुरु एवं शुक्र के उदय काल में)।
                २. विवाह का प्रसिद्ध 'त्रिबल' सूत्र: वर की जन्मराशि से सूर्य का बल (३, ६, १०, ११ में परम शुभ; १, २, ५, ७, ९ में पूजनीय), कन्या की जन्मराशि से बृहस्पति का बल (२, ५, ७, ९, ११ में परम शुभ; १, ३, ६, १० में पूजा से शुद्ध) तथा वर-कन्या दोनों की जन्मराशियों से चन्द्रमा का बल (१, ३, ६, ७, १०, ११)—इसे विवाहवृन्दावन में 'त्रिबल शुद्धि' कहा गया है।
            """.trimIndent(),
            meaningEnglish = """
                Translation & Commentary (Vivaha Vrindavana of Keshavarka — Adhyayas 1–4):
                1. Auspicious Marriage Months: Keshavarka's Vivaha Vrindavana (composed in 17 chapters dedicated exclusively to marriage astrology) designates Margashirsha, Magha, Phalguna, Vaishakha, and Jyeshtha as the primary solar/lunar months for nuptials when Jupiter and Venus are heliacally visible.
                2. The Classical Tribala (Threefold Strength) Doctrine: Marriage timing requires (a) Surya-Bala for the groom (Sun in 3, 6, 10, 11 from groom's Moon sign), (b) Guru-Bala for the bride (Jupiter in 2, 5, 7, 9, 11 from bride's Moon sign), and (c) Chandra-Bala for both bride and groom (Moon in 1, 3, 6, 7, 10, 11 from their respective Moon signs).
            """.trimIndent(),
            chartRuleKey = "VV_TRIBALA_SHUDDHI"
        ),
        CanonicalShastraVerseEntity(
            id = 1402L,
            granthaCode = "VIVAHA_VRINDAVANA",
            granthaOrder = 14,
            skandhaCode = "MELAPAKA_ASHTAKOOTA_ADHYAYA",
            chapterNumber = 5,
            verseReference = "Vivaha Vrindavana • Adhyayas 5–8 (Varna-Vashya-Tara-Yoni-GrahaMaitri-Gana-Bhakoota-Nadi Melapaka)",
            domainCategory = "36-Point Ashtakoota Melapaka, Nadi-Bhakoota & Sapta-Shalaka Vedha",
            titleSanskrit = "विवाहवृन्दावने वरकन्यामेलापकं नाडीभकूटविचारः सप्तशलाकाचक्रं च",
            titleHindi = "विवाहवृन्दावनम्: अष्टकूट मेलापक (३६ गुण), नाड़ी-भकूट परिहार एवं सप्तशलाका वेध चक्र",
            titleEnglish = "Vivaha Vrindavana: 36-Point Ashtakoota Melapaka, Nadi/Bhakoota Exceptions & Sapta-Shalaka Grid",
            shlokaSanskrit = """
                वर्णो वश्यं तथा तारा योनिश्च ग्रहचारुता।
                गणो भकूटं नाडी च विवाहेऽष्टौ गुणाः स्मृताः॥१॥
                राशीशैक्ये सुहृत्त्वे वा भकूटं नैव दुष्यति।
                एकनक्षत्रभिन्नर्क्षे पादभेदे न नाडिका॥२॥
                (Varṇo vaśyaṃ tathā tārā yoniśca grahacārutā |
                Gaṇo bhakūṭaṃ nāḍī ca vivāhe'ṣṭau guṇāḥ smṛtāḥ ||1||
                Rāśīśaikye suhṛttve vā bhakūṭaṃ naiva duṣyati |
                Ekanakṣatrabhinnarkṣe pādabhede na nāḍikā ||2||)
            """.trimIndent(),
            arthHindi = """
                भावार्थ (विवाहवृन्दावनम् — मेलापक एवं सप्तशलाका अध्याय):
                १. अष्टकूट ३६-गुण मेलापक: वर्ण (१), वश्य (२), तारा (३), योनि (४), ग्रहमैत्री (५), गण (६), भकूट (७) और नाड़ी (८)—इन ८ कूटों के ३६ गुणों तथा 'सप्तशलाका चक्र' (नक्षत्र वेध) का सूक्ष्म परीक्षण विवाह से पूर्व करना चाहिए।
                २. भकूट एवं नाड़ी दोष का शास्त्रीय परिहार: यदि वर और कन्या की चन्द्रराशियों के स्वामी एक ही ग्रह हों (जैसे मेष-वृश्चिक, वृष-तुला) अथवा परस्पर घनिष्ठ मित्र हों, तो षडाष्टक/द्विर्द्वादश भकूट दोष समाप्त हो जाता है। इसी प्रकार राशीश मैत्री एवं नक्षत्र/राशि-चरण भेद से एकनाड़ी दोष का भी परिहार होता है।
            """.trimIndent(),
            meaningEnglish = """
                Translation & Commentary (Vivaha Vrindavana — Melapaka & Sapta-Shalaka Adhyayas):
                1. The Eight Kootas (36 Points) & Sapta-Shalaka Vedha: Keshavarka details the 8 Kootas—Varna (1), Vashya (2), Tara (3), Yoni (4), Graha-Maitri (5), Gana (6), Bhakoota (7), and Nadi (8)—alongside the 7-line Sapta-Shalaka Nakshatra Vedha diagram.
                2. Classical Cancellation (Parihara) of Bhakoota & Nadi Dosha: When the lords of the bride's and groom's Moon signs are the same planet or mutual friends (Graha-Maitri), Bhakoota blemishes are neutralized; similarly, differing signs/padas with friendly sign lords mitigate Nadi Dosha.
            """.trimIndent(),
            chartRuleKey = "VV_ASHTAKOOTA_MELAPAKA"
        ),
        CanonicalShastraVerseEntity(
            id = 1403L,
            granthaCode = "VIVAHA_VRINDAVANA",
            granthaOrder = 14,
            skandhaCode = "LATADI_DASHADOSHA_ADHYAYA",
            chapterNumber = 9,
            verseReference = "Vivaha Vrindavana • Adhyayas 9–12 (Lata, Pataka, Vedha, Ekargala & Dashadosha)",
            domainCategory = "Ten Marriage Muhurta Blemishes (Dashadosha: Lata, Pataka, Ekargala, Jamitra)",
            titleSanskrit = "विवाहवृन्दावने लता-पताका-एकलर्गल-वेध-जामित्रादि-दशदोषनिरूपणम्",
            titleHindi = "विवाहवृन्दावनम्: लता, पताका, एकार्गल, वेध, बाण व क्रान्तिसाम्य (महापात) दशदोष विचार",
            titleEnglish = "Vivaha Vrindavana: The Ten Electional Blemishes (Lata, Pataka, Vedha, Ekargala, Jamitra, Baana)",
            shlokaSanskrit = """
                लता पताका वेधश्च एकार्गलमथापि च।
                जामित्रं बाणदोषश्च क्रान्तिसाम्यं विवर्जयेत्॥१॥
                नक्षत्रं रोहिणी मृगः मघा हस्तोऽनुराधिका।
                मूलं रेवत्युत्तराणि स्वाती पाणिग्रहे शुभाः॥२॥
                (Latā patākā vedhaśca ekārgalam athāpi ca |
                Jāmitraṃ bāṇadoṣaśca krāntisāmyaṃ vivarjayet ||1||
                Nakṣatraṃ rohiṇī mṛgaḥ maghā hasto'nurādhikā |
                Mūlaṃ revaty uttarāṇi svātī pāṇigrahe śubhāḥ ||2||)
            """.trimIndent(),
            arthHindi = """
                भावार्थ (विवाहवृन्दावनम् — लतादि दशदोष एवं विवाह नक्षत्र अध्याय):
                १. दशदोष त्याग: विवाह मुहूर्त में लता (सूर्य से १२वें, गुरु से ३रे, मंगल से ३रे, शनि से ७वें नक्षत्र पर चन्द्रमा का लता-स्पर्श), पताका, वेध, एकार्गल, जामित्र दोष, पञ्चबाण (रोग, अग्नि, राज, चोर, मृत्यु बाण) और क्रान्तिसाम्य (वैधृति/व्यतीपात महापात)—इन १० महादोषों का परित्याग करना चाहिए।
                २. ११ परम शुभ विवाह नक्षत्र: रोहिणी, मृगशिरा, मघा, उत्तराफाल्गुनी, हस्त, स्वाती, अनुराधा, मूल, उत्तराषाढा, उत्तराभाद्रपद और रेवती—ये ११ नक्षत्र पाणिग्रहण (विवाह) में सर्वोत्तम हैं।
            """.trimIndent(),
            meaningEnglish = """
                Translation & Commentary (Vivaha Vrindavana — Dashadosha & Panigrahana Stars):
                1. The Ten Marriage Blemishes (Dashadosha): Keshavarka devotes extensive chapters to computing and avoiding the 10 classical marriageMuhurta afflictions: Lata (forward/backward planetary star kicks onto the day's Nakshatra), Pataka, Vedha, Ekargala, Jamitra-Dosha, Pancha-Baana (5 solar degree arrows), and Krantisamya (Mahapata).
                2. The Eleven Supreme Panigrahana Nakshatras: Rohini, Mrigashira, Magha, Uttara Phalguni, Hasta, Swati, Anuradha, Moola, Uttara Ashadha, Uttara Bhadrapada, and Revati are the eleven canonical stars for the marriage ceremony.
            """.trimIndent(),
            chartRuleKey = "VV_LATADI_DASHADOSHA"
        ),
        CanonicalShastraVerseEntity(
            id = 1404L,
            granthaCode = "VIVAHA_VRINDAVANA",
            granthaOrder = 14,
            skandhaCode = "VIVAHA_LAGNA_GODHULI_ADHYAYA",
            chapterNumber = 13,
            verseReference = "Vivaha Vrindavana • Adhyayas 13–17 (Vivaha Lagna Shuddhi, Navamsa & Godhuli Lagna)",
            domainCategory = "Vivaha Lagna Shuddhi, 7th/8th House Purity & Godhuli Muhurta",
            titleSanskrit = "विवाहवृन्दावने विवाहलग्नशुद्धिः सप्तमाष्टमशुद्धिर्गोधूलिलग्नं च",
            titleHindi = "विवाहवृन्दावनम्: विवाह लग्न शुद्धि, सप्तम-अष्टम शुद्धि एवं गोधूलि लग्न विधान",
            titleEnglish = "Vivaha Vrindavana: Marriage Ascendant Purification, 7th/8th House Shield & Godhuli Twilight Lagna",
            shlokaSanskrit = """
                लग्ने व्यये सप्तमेऽष्टमे च पापा न कार्याः शुभदास्त्रिकोणकेन्द्रे।
                शुक्रेज्यसौम्या यदि केन्द्रसंस्थाः सौभाग्यलक्ष्मीं वितरन्ति नित्यम्॥१॥
                अस्तं प्रयाति सवितर्युदिते न तारे गोधूलिलग्नमखिलं दुरितं निहन्ति।
                तेजस्विनो भृगुगुरू यदि केन्द्रकोणे दाम्पत्यमक्षयसुखं लभते चिराय॥२॥
                (Lagne vyaye saptame'ṣṭame ca pāpā na kāryāḥ śubhadās trikoṇakendre |
                Śukrejyasaumyā yadi kendrasaṃsthāḥ saubhāgyalakṣmīṃ vitaranti nityam ||1||
                Astaṃ prayāti savitary udite na tāre godhūlilagnam akhilaṃ duritaṃ nihanti |
                Tejasvino bhṛgugurū yadi kendrakoṇe dāmpatyam akṣayasukhaṃ labhate cirāya ||2||)
            """.trimIndent(),
            arthHindi = """
                भावार्थ (विवाहवृन्दावनम् — विवाह लग्न एवं गोधूलि लग्न अध्याय):
                १. विवाह लग्न एवं सप्तम-अष्टम शुद्धि: विवाह लग्न से प्रथम, सप्तम, अष्टम और द्वादश भाव में पापग्रह नहीं होने चाहिए। शुक्र, गुरु और बुध केन्द्र-त्रिकोण में तथा पापग्रह ३, ६, ११ में होने पर अखण्ड सौभाग्य एवं लक्ष्मी की प्राप्ति होती है।
                २. गोधूलि लग्न का महत्त्व: सूर्यास्त के समय जब तारे पूर्णतः उदित न हुए हों, वह 'गोधूलि बेला' अनेक सूक्ष्म लग्न-दोषों का नाश करने वाली कही गई है; विशेषतः जब गुरु और शुक्र केन्द्र या त्रिकोण में बलवान् हों तो दाम्पत्य जीवन अक्षय सुख से परिपूर्ण रहता है।
            """.trimIndent(),
            meaningEnglish = """
                Translation & Commentary (Vivaha Vrindavana — Adhyayas 13–17: Vivaha Lagna & Godhuli):
                1. Marriage Ascendant & Mangalya-Sthana Purity: In the marriage Lagna chart, the 1st, 7th, 8th (Mangalya-sthana), and 12th houses must be free of malefic occupants, while Venus, Jupiter, and Mercury in Kendras/Trikonas and malefics in 3/6/11 bestow enduring marital harmony and fortune.
                2. Godhuli (Golden Twilight) Lagna: The sunset twilight window (Godhuli), when the solar disc touches the western horizon before stars fully appear, acts as a powerful universal purifier when fortified by angular/trinal Jupiter and Venus.
            """.trimIndent(),
            chartRuleKey = "VV_VIVAHA_LAGNA_GODHULI"
        )
    )
}
