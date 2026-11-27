package com.example.data.model

import com.example.data.local.CanonicalShastraVerseEntity

/**
 * Canonical Sanskrit, Hindi, and English Shastra Corpus for the 3 Classical Karmavipaka,
 * Astro-Medical & Samhita Granthas (#58..#60):
 * 20. Karma Vipaka Samhita (कर्मविपाकसंहिता — शिव-पार्वती संवादः: Birth Stars, Past Deeds & Remedies)
 * 21. Vira Simhavaloka (वीरसिंहावलोकः — महाराज वीरसिंहदेवः, 1383 CE: Stars, Past Deeds & Ayurvedic Healing)
 * 22. Bhadrabahu Samhita (भद्रबाहुसंहिता — आचार्य भद्रबाहुः: Omens for Wars, Rain, Planets & Dreams)
 */
object SamhitaKarmaGranthasCorpus {

    fun getSamhitaKarmaVerses(): List<CanonicalShastraVerseEntity> = listOf(
        // =====================================================================
        // 20. KARMA VIPAKA SAMHITA (कर्मविपाकसंहिता — जन्म-नक्षत्र-चरण, पूर्वकर्म एवं प्रायश्चित्त)
        // =====================================================================
        CanonicalShastraVerseEntity(
            id = 2001L,
            granthaCode = "KARMA_VIPAKA_SAMHITA",
            granthaOrder = 20,
            skandhaCode = "PRARABDHA_NAKSHATRA_KHANDA",
            chapterNumber = 1,
            verseReference = "Adhyaya 1 • शिव-पार्वती संवादः • Shlokas 1–36",
            domainCategory = "KARMA_GATI_108_PADAS",
            titleSanskrit = "कर्मविपाकसिद्धान्तः — सञ्चितप्रारब्धक्रियमाणकर्माणि नक्षत्रपाददर्पणश्च",
            titleHindi = "कर्मविपाक सिद्धांत — संचित, प्रारब्ध व क्रियमाण कर्म तथा १०८ नक्षत्र-चरण दर्पण",
            titleEnglish = "Karma Vipaka Foundations: Sanchita, Prarabdha & The 108 Nakshatra-Padas as Mirror of Past Deeds",
            shlokaSanskrit = """
                अवश्यमनुभोक्तव्यं कृतं कर्म शुभाशुभम् ।
                नाभुक्तं क्षीयते कर्म कल्पकोटिशतैरपि ॥ १ ॥
                अश्विन्यादिरवत्यन्तं सप्तविंशतितारकाः ।
                चतुष्पादसमायुक्ता अष्टोत्तरशतं स्मृताः ॥ २ ॥
                यस्मिन्नृक्षे च चरणे जायते मानवो भुवि ।
                तत्सूचयति पूर्वस्मिन् भवे कर्म कृतं स्वतः ॥ ३ ॥
                जपदानतपोहोमव्रतैर्युक्तो विधानतः ।
                प्रारब्धजं महद्दुःखं शमयेच्छिवशासनात् ॥ ४ ॥
                
                [IAST: avaśyamanubhoktavyaṃ kṛtaṃ karma śubhāśubham |
                nābhuktaṃ kṣīyate karma kalpakoṭiśatairapi || 1 ||
                aśvinyādiravatyantaṃ saptaviṃśatitārakāḥ |
                catuṣpādasamāyuktā aṣṭottaraśataṃ smṛtāḥ || 2 ||
                yasminnṛkṣe ca caraṇe jāyate mānavo bhuvi |
                tatsūcayati pūrvasmin bhave karma kṛtaṃ svataḥ || 3 ||
                japadānatapohomavratairyukto vidhānataḥ |
                prārabdhajaṃ mahadduḥkhaṃ śamayecchivaśāsanāt || 4 ||]
            """.trimIndent(),
            arthHindi = """
                'कर्मविपाकसंहिता' (भगवान् सदाशिव एवं जगदम्बा पार्वती संवाद) के प्रथमाध्याय में जन्म-नक्षत्र के माध्यम से पूर्वजन्म के कर्मों और उनके परिहार का मूल सिद्धान्त प्रतिपादित है:
                १. कर्म की अटल गति: जीव द्वारा पूर्वजन्मों में किया गया शुभ अथवा अशुभ कर्म (कायिक, वाचिक व मानसिक) बिना भोगे या बिना शास्त्रीय प्रायश्चित्त के सौ करोड़ कल्पों में भी नष्ट नहीं होता।
                २. १०८ नक्षत्र-चरण दर्पण: अश्विनी से लेकर रेवती पर्यन्त २७ नक्षत्रों के ४-४ चरण (कुल २७ × ४ = १०८ नक्षत्र-चरण / नवांश) होते हैं। मनुष्य जिस नक्षत्र और जिस चरण में जन्म लेता है, वह चरण उसके पूर्वजन्म के संचित एवं प्रारब्ध कर्मों का प्रत्यक्ष दर्पण होता है।
                ३. कर्मविपाक एवं शान्ति विधान: यद्यपि प्रारब्ध कर्म प्रबल होता है, तथापि भगवान् शिव के वचनानुसार विधिवत् जप, दान, तप, होम, गो-सेवा, वृक्षारोपण एवं आर्त-प्राणी की रक्षा से घोर प्रारब्ध-जनित रोग व दारिद्र्य भी शान्त हो जाते हैं।
            """.trimIndent(),
            meaningEnglish = """
                In the opening dialogue between Lord Shiva and Goddess Parvati in the Karma Vipaka Samhita, the foundational law of karmic ripening (Vipaka) through the birth stars is revealed:
                1. The Law of Karmic Ripening: Every auspicious and inauspicious deed performed by body (Kayika), speech (Vachika), or mind (Manasika) must bear fruit; unexperienced karma does not vanish even across hundreds of millions of kalpas unless consciously transmuted.
                2. The 108 Nakshatra-Padas as Karmic Mirror: From Ashwini to Revati, the 27 Nakshatras each contain 4 Padas (quarters), forming 108 distinct Nakshatra-Charanas (corresponding to the 108 Navamsas). The exact Nakshatra and Pada rising on the Moon at birth encodes the soul's specific past-life lineage, deeds, and unfinished obligations.
                3. Transmutation through Upaya: By performing prescribed Japa (mantra recitation), Dana (targeted charity), Tapas (austerity), Homa (sacred fire offerings), and compassionate service, severe Prarabdha afflictions are pacified.
            """.trimIndent(),
            chartRuleKey = "KVS_NAKSHATRA_PADA_MIRROR"
        ),
        CanonicalShastraVerseEntity(
            id = 2002L,
            granthaCode = "KARMA_VIPAKA_SAMHITA",
            granthaOrder = 20,
            skandhaCode = "PRARABDHA_NAKSHATRA_KHANDA",
            chapterNumber = 2,
            verseReference = "Adhyayas 2–10 • अश्विन्यादि-मघान्तनक्षत्रविपाकः • Shlokas 1–94",
            domainCategory = "ASHWINI_TO_MAGHA_VIPAKA",
            titleSanskrit = "अश्विन्यादिमघान्तनक्षत्रचरणेषु पूर्वजन्मचरितं तच्छान्तिविधानं च",
            titleHindi = "अश्विनी से मघा पर्यन्त नक्षत्र-चरणों का पूर्वजन्म वृत्तान्त एवं प्रायश्चित्त विधान",
            titleEnglish = "Karma Vipaka (Adhyayas 2–10): Past-Life Deeds & Remedies for Ashwini through Magha Nakshatras",
            shlokaSanskrit = """
                अश्विनीप्रथमे पादे जातो वैद्यकुले पुरा ।
                भेषजं याचमानाय दत्तवान् स कृपानिधिः ॥ १ ॥
                भरणीचरणे जातो धर्मनिर्णयकारकः ।
                रोहिणीजातपुरुषो गोसेवापूजने रतः ॥ २ ॥
                आर्द्रायां वाऽथवाश्लेषामूले जातो यदा नरः ।
                पितृदेवद्विजातीनां तोषणं कारयेद्बुधः ॥ ३ ॥
                तिलधेनुप्रदानेन रुद्रसूक्तजपेन च ।
                नक्षत्रदोषशान्तिः स्यादारोग्यं च प्रजायते ॥ ४ ॥
                
                [IAST: aśvinīprathame pāde jāto vaidyakule purā |
                bheṣajaṃ yācamānāya dattavān sa kṛpānidhiḥ || 1 ||
                bharaṇīcaraṇe jāto dharmanirṇayakārakaḥ |
                rohiṇījātapuruṣo gosevāpūjane rataḥ || 2 ||
                ārdrāyāṃ vā'thavāśleṣāmūle jāto yadā naraḥ |
                pitṛdevadvijātīnāṃ toṣaṇaṃ kārayedbudhaḥ || 3 ||
                tiladhenupradānena rudrasūktajapena ca |
                nakṣatradoṣaśāntiḥ syādārogyaṃ ca prajāyate || 4 ||]
            """.trimIndent(),
            arthHindi = """
                अध्याय २ से १० में अश्विनी, भरणी, कृत्तिका, रोहिणी, मृगशिरा, आर्द्रा, पुनर्वसु, पुष्य, आश्लेषा और मघा नक्षत्रों के चारों चरणों में जन्मे जातकों के पूर्वजन्म के कर्म एवं शान्ति-उपाय वर्णित हैं:
                १. अश्विनी एवं भरणी: अश्विनी नक्षत्र में जन्मा जातक पूर्वजन्म में औषधि-दानी, प्राणरक्षक अथवा देवार्चन में रत रहने के कारण इस जन्म में तेजस्वी व आरोग्यवान् होता है; यदि किसी चरण में ऋण शेष हो तो अश्विनीकुमारों का पूजन एवं औषधि-दान विहित है। भरणी में धर्म-निर्णय में चूक की शान्ति हेतु यम-तर्पण एवं तिल-दान कहा गया है।
                २. कृत्तिका, रोहिणी एवं मृगशिरा: कृत्तिका में अग्निहोत्र/गायत्री जप, रोहिणी में गो-सेवा एवं दुग्ध-दान तथा मृगशिरा में सोम-पूजन से पूर्वजन्म के मानसिक व पारिवारिक ऋणों की शुद्धि होती है।
                ३. आर्द्रा, पुनर्वसु, पुष्य, आश्लेषा एवं मघा: आर्द्रा में रुद्राभिषेक, पुष्य में गुरु-बृहस्पति एवं पीत-वस्त्र दान, आश्लेषा में नाग-शान्ति/सर्पसूक्त पाठ तथा मघा नक्षत्र में पितृ-तर्पण एवं अन्नदान करने से वंशवृद्धि, संतान-सुख और दीर्घायु की प्राप्ति होती है।
            """.trimIndent(),
            meaningEnglish = """
                Adhyayas 2 through 10 of the Karma Vipaka Samhita detail the past-life narratives and remedial rites for the four Padas of Ashwini through Magha:
                1. Ashwini & Bharani: Birth in Ashwini reflects past-life service in healing and vitality; any residual karmic debt is cleared by donating medicines and worshiping the Ashwini Kumaras. Bharani birth calls for Dharmaraja/Yama propitiation and sesame (Tila) charity to clear past judicial or ethical debts.
                2. Krittika, Rohini & Mrigashira: Krittika natives purify fiery speech-karma through Agnihotra and Gayatri Japa; Rohini natives flourish through cow protection (Go-Seva) and अन्न/milk charity; Mrigashira natives gain mental peace through Soma/Shiva worship.
                3. Ardra, Punarvasu, Pushya, Ashlesha & Magha: Ardra requires Rudrabhisheka to calm storm-like emotional debts; Pushya rewards Guru-seva and gold/turmeric charity; Ashlesha requires Sarpa-Sukta and Naga-Shanti to resolve subtle ancestral knots; Magha mandates Pitri-Tarpana and feeding the needy to unlock lineage blessings.
            """.trimIndent(),
            chartRuleKey = "KVS_ASHWINI_TO_MAGHA"
        ),
        CanonicalShastraVerseEntity(
            id = 2003L,
            granthaCode = "KARMA_VIPAKA_SAMHITA",
            granthaOrder = 20,
            skandhaCode = "PRARABDHA_NAKSHATRA_KHANDA",
            chapterNumber = 11,
            verseReference = "Adhyayas 11–27 • पूर्वाफाल्गुन्यादि-रेवत्यन्तनक्षत्रविपाकः • Shlokas 1–128",
            domainCategory = "PHALGUNI_TO_REVATI_VIPAKA",
            titleSanskrit = "पूर्वाफाल्गुन्यादिरेवत्यन्तनक्षत्रचरणविपाकः प्रायश्चित्तदानविधिः",
            titleHindi = "पूर्वाफाल्गुनी से रेवती पर्यन्त नक्षत्र-चरणों का पूर्वजन्म फल एवं दान-प्रायश्चित्त विधि",
            titleEnglish = "Karma Vipaka (Adhyayas 11–27): Past-Life Deeds & Remedies for Purva Phalguni through Revati",
            shlokaSanskrit = """
                फाल्गुन्यां हस्तचित्रासु स्वातिविशाखयोरपि ।
                अनुराधाज्येष्ठामूलपूर्वाषाढासु जन्म चेत् ॥ १ ॥
                उत्तराश्रवणाधनिष्ठाशतभिषासु च ।
                भाद्रपदाद्वये रेवत्यां पादभेदेन वीक्षयेत् ॥ २ ॥
                अन्नदानेन दारिद्र्यं वस्त्रदानेन गौरवम् ।
                भूमिदानेन च स्थैर्यं गोदानेन गतिं लभेत् ॥ ३ ॥
                सुवर्णरजतदानेन ग्रहपीडा प्रशाम्यति ।
                दीपदानेन चक्षुष्यं विद्यादानं परं मतम् ॥ ४ ॥
                
                [IAST: phālgunyāṃ hastacitrāsu svātiviśākhayorapi |
                anurādhājyeṣṭhāmūlapūrvāṣāḍhāsu janma cet || 1 ||
                uttarāśravaṇādhaniṣṭhāśatabhiṣāsu ca |
                bhādrapadādvaye revatyāṃ pādabhedena vīkṣayet || 2 ||
                annadānena dāridryaṃ vastradānena gauravam |
                bhūmidānena ca sthairyaṃ godānena gatiṃ labhet || 3 ||
                suvarṇarajatadānena grahapīḍā praśāmyati |
                dīpadānena cakṣuṣyaṃ vidyādānaṃ paraṃ matam || 4 ||]
            """.trimIndent(),
            arthHindi = """
                अध्याय ११ से २७ में पूर्वाफाल्गुनी से रेवती पर्यन्त १७ नक्षत्रों के ६८ चरणों का पूर्वजन्म-विपाक एवं विशिष्ट दान-विधान वर्णित है:
                १. फाल्गुनी, हस्त, चित्रा, स्वाती एवं विशाखा: फाल्गुनी द्वय में सौभाग्य-द्रव्य व सूर्य-अर्घ्य, हस्त में सविता-आराधना, चित्रा में शिल्प/वस्त्र-दान, स्वाती में वायु-तत्त्व शुद्धि व प्राणायाम तथा विशाखा में इन्द्राग्नि पूजन से प्रारब्ध के अवरोध दूर होते हैं।
                २. अनुराधा, ज्येष्ठा, मूल एवं आषाढ़ा द्वय: अनुराधा में मित्र-धर्म पालन, ज्येष्ठा और मूल (गण्डमूल चरण) में इन्द्र व निर्ऋति शान्ति तथा सप्तधान्य दान, और पूर्वाषाढ़ा/उत्तराषाढ़ा में जल-दान (प्याऊ/सरोवर) व विश्वेदेव पूजन से अखण्ड कीर्ति मिलती है।
                ३. श्रवण, धनिष्ठा, शतभिषा, भाद्रपदा एवं रेवती: श्रवण में विष्णु-सहस्रनाम, शतभिषा में वरुण-जप व औषधि-दान, भाद्रपदा में रुद्र-शान्ति तथा रेवती में पूषा-आराधना व मार्ग-सहायता विहित है।
                ४. महादान सूत्र: अन्नदान से दरिद्रता का नाश, वस्त्रदान से समाज में गौरव, भूमि/आवास सहयोग से स्थायित्व, गो-सेवा से सद्गति, दीपदान से नेत्र-ज्योति व प्रज्ञा तथा विद्यादान से सर्वोच्च कल्याण प्राप्त होता है।
            """.trimIndent(),
            meaningEnglish = """
                Adhyayas 11 through 27 cover the remaining 17 Nakshatras (68 Padas) from Purva Phalguni to Revati and codify the universal karmic remedies:
                1. Phalguni, Hasta, Chitra, Swati & Vishakha: Phalguni natives strengthen relational karma through Surya worship and auspicious gifts; Hasta through Savitur/Gayatri; Chitra through garment charity; Swati through Prana-seva; Vishakha through Indragni offerings.
                2. Anuradha, Jyeshtha, Mula & Ashadha: Jyeshtha and Mula Gandanta Padas prescribe Indra/Nirriti propitiation and seven-grain (Saptadhanya) charity; the Ashadhas reward water charity (providing clean drinking water) and Vishvedeva honors.
                3. Shravana to Revati: Shravana calls for Vishnu Sahasranama; Shatabhisha (the 100 physicians star) calls for Varuna mantra and medical charity; Purva/Uttara Bhadrapada call for Rudra/Ahirbudhnya peace rites; Revati calls for Pushan worship and aiding travelers.
                4. Specific Karmic Antidotes: Food charity (Anna-dana) eradicates poverty; clothing charity bestows honor; shelter/land support grants stability; lamp offerings (Dipa-dana) restore eyesight and clarity; knowledge sharing (Vidya-dana) confers supreme merit.
            """.trimIndent(),
            chartRuleKey = "KVS_PHALGUNI_TO_REVATI"
        ),
        CanonicalShastraVerseEntity(
            id = 2004L,
            granthaCode = "KARMA_VIPAKA_SAMHITA",
            granthaOrder = 20,
            skandhaCode = "GRAHA_BHAVA_PRAYASHCHITTA",
            chapterNumber = 28,
            verseReference = "Uttara Khanda • नवग्रह-पीडा-प्रायश्चित्तकल्पः • Shlokas 1–54",
            domainCategory = "NAVAGRAHA_KARMA_SHANTI",
            titleSanskrit = "नवग्रहदोषजकर्मविपाकः — सूर्यचन्द्रादिनवग्रहपीडालक्षणं शान्तिहोमश्च",
            titleHindi = "नवग्रह कर्मविपाक — सूर्य से केतु पर्यन्त ग्रह-पीड़ा के पूर्वजन्म कारण एवं शान्ति-होम",
            titleEnglish = "Karma Vipaka Uttara Khanda: Past-Life Causes of the Nine Planetary Afflictions & Homa Remedies",
            shlokaSanskrit = """
                सूर्यपीडा पितृद्रोहाच्चन्द्रपीडा तु मातृकात् ।
                भ्रातृपीडा कुजात्प्रोक्ता बुधाद्विद्यापहारतः ॥ १ ॥
                गुरुपीडा द्विजगुरुनिन्दनात्प्रभवेद् ध्रुवम् ।
                स्त्रीपीडनाद्भृगोर्दोषः शनेः प्राणिविहिंसनात् ॥ २ ॥
                राहुकेतुभवो दोषः सर्पवृक्षनिपातनात् ।
                तत्तद्ग्रहजपैर्दानैरश्वत्थारोपणेन च ।
                शान्तिं प्रयान्ति वेगेन शिवपार्वतिभाषितम् ॥ ३ ॥
                
                [IAST: sūryapīḍā pitṛdrohāccandrapīḍā tu mātṛkāt |
                bhrātṛpīḍā kujātproktā budhādvidyāpahārataḥ || 1 ||
                gurupīḍā dvijagurunindanātprabhaved dhruvam |
                strīpīḍanādbhṛgordoṣaḥ śaneḥ prāṇivihiṃsanāt || 2 ||
                rāuketubhavo doṣaḥ sarpavṛkṣanipātanāt |
                tattadgrahajapairdānairaśvatthāropaṇena ca |
                śāntiṃ prayānti vegena śivapārvatibhāṣitam || 3 ||]
            """.trimIndent(),
            arthHindi = """
                'कर्मविपाकसंहिता' के उत्तरखण्ड में नवग्रहों के पीड़ित या अशुभ स्थानगत होने के पीछे छिपे पूर्वजन्म के कर्म-कारण और उनके सटीक उपायों का सार दिया गया है:
                १. सूर्य एवं चन्द्र दोष: कुण्डली में सूर्य-पीड़ा पूर्वजन्म में पिता या धर्मस्थान के प्रति अनादर का संकेत देती है (उपाय: सूर्य-अर्घ्य, आदित्यहृदय पाठ, गेहूँ/ताम्र दान); चन्द्र-पीड़ा माता या जल-स्रोतों के अनादर से होती है (उपाय: शिव-अभिषेक, तण्डुल/रजत दान)।
                २. मंगल, बुध एवं गुरु दोष: मंगल दोष भ्रातृ-विवाद या भूमि-हरण से (उपाय: प्रवाल/मसूर दान, हनुमान/कार्तिकेय उपासना); बुध दोष विद्या या वाणी के दुरुपयोग से (उपाय: विष्णु-सहस्रनाम, विद्यादान); तथा गुरु दोष गुरुजनों या विद्वानों के अपमान से होता है (उपाय: गुरु-सेवा, पीपल/अश्वत्थ सिंचन, स्वर्ण/चने की दाल का दान)।
                ३. शुक्र, शनि एवं राहु-केतु दोष: शुक्र दोष स्त्री-अनादर से (उपाय: नारी-सम्मान, गो-घृत/श्वेत वस्त्र दान); शनि दोष सेवकों या निर्बल प्राणियों को सताने से (उपाय: दीन-दुखियों की सेवा, तिल/तेल/लौह दान); तथा राहु-केतु दोष पवित्र वृक्षों को काटने या नाग-हिंसा से होता है (उपाय: अश्वत्थ/पीपल-नीम वृक्षारोपण, नाग-पञ्चमी पूजन एवं दुर्गा/गणेश आराधना)।
            """.trimIndent(),
            meaningEnglish = """
                In the concluding section of the Karma Vipaka Samhita, Lord Shiva summarizes the karmic etiology of planetary afflictions across the nine Grahas and their restorative remedies:
                1. Sun & Moon: Afflicted Sun points to past disrespect toward father figures or sacred trusts (Remedy: Sunrise Arghya, Aditya Hridaya, wheat/copper charity); afflicted Moon points to maternal grief or wasting water (Remedy: Shiva Abhisheka, rice/silver charity).
                2. Mars, Mercury & Jupiter: Mars affliction stems from fraternal conflict or land disputes (Remedy: red lentil charity, courage in protecting the weak); Mercury from misuse of speech or withholding knowledge (Remedy: Vishnu Sahasranama, book/education charity); Jupiter from disrespecting teachers or sacred wisdom (Remedy: honoring mentors, watering Ashvattha/Peepal trees, yellow grain charity).
                3. Venus, Saturn & Rahu-Ketu: Venus affliction arises from mistreating partners (Remedy: respecting women, ghee/white cloth charity); Saturn from harshness toward laborers or animals (Remedy: serving the elderly and destitute, sesame/oil charity); Rahu-Ketu from felling sacred groves or harming serpents (Remedy: planting Peepal/Neem trees and Durga/Ganesha worship).
            """.trimIndent(),
            chartRuleKey = "KVS_NAVAGRAHA_PRAYASHCHITTA"
        ),

        // =====================================================================
        // 21. VIRA SIMHAVALOKA (वीरसिंहावलोकः — महाराज वीरसिंहदेवः, १३८३ ई०)
        // =====================================================================
        CanonicalShastraVerseEntity(
            id = 2101L,
            granthaCode = "VIRA_SIMHAVALOKA",
            granthaOrder = 21,
            skandhaCode = "TRISKANDHA_NIDANA",
            chapterNumber = 1,
            verseReference = "Prस्तावना एवं रोगनिदानप्रकरणम् • Shlokas 1–48",
            domainCategory = "JYOTISHA_DHARMA_AYURVEDA",
            titleSanskrit = "वीरसिंहावलोकः — ज्योतिषधर्मशास्त्रायुर्वेदानां त्रिवेणीसंगमो रोगनिदानं च",
            titleHindi = "वीरसिंहावलोक — ज्योतिष, धर्मशास्त्र (कर्मविपाक) एवं आयुर्वेद की त्रिवेणी द्वारा रोग-निदान",
            titleEnglish = "Vira Simhavaloka I: The Triple Synthesis of Jyotisha, Karmavipaka & Ayurveda in Disease Diagnosis",
            shlokaSanskrit = """
                ज्योतिःशास्त्रं धर्मशास्त्रं वैद्यकं च मतं त्रयम् ।
                समालोक्य कृतो ग्रन्थो वीरसिंहावलोककः ॥ १ ॥
                पूर्वजन्मकृतं पापं व्याधिरूपेण बाधते ।
                तच्छान्तिरौषधैर्दानैर्जपहोमैश्च जायते ॥ २ ॥
                षष्ठाष्टमव्ययगताः पापा देहप्रतापकाः ।
                लग्नेशे निर्बले चन्द्रं पश्यन्तो रोगकारकाः ॥ ३ ॥
                प्रायश्चित्तं च भैषज्यं दैवयुक्तिव्यपाश्रयम् ।
                उभयं कुरुते प्राज्ञः शीघ्रमारोग्यमाप्नुयात् ॥ ४ ॥
                
                [IAST: jyotiḥśāstraṃ dharmaśāstraṃ vaidyakaṃ ca mataṃ trayam |
                samālokya kṛto grantho vīrasiṃhāvalokakaḥ || 1 ||
                pūrvajanmakṛtaṃ pāpaṃ vyādhirūpeṇa bādhate |
                tacchāntirauṣadhairdānairjapahomaiśca jāyate || 2 ||
                ṣaṣṭhāṣṭamavyayagatāḥ pāpā dehapratāpakāḥ |
                lagneśe nirbale candraṃ paśyanto rogakārakāḥ || 3 ||
                prāyaścittaṃ ca bhaiṣajyaṃ daivayuktivyapāśrayam |
                ubhayaṃ kurute prājñaḥ śīghramārogyamāpnuyāt || 4 ||]
            """.trimIndent(),
            arthHindi = """
                तोमरवंशीय ग्वालियर नरेश महाराज वीरसिंहदेव द्वारा १३८३ ई० में रचित 'वीरसिंहावलोकः' भारतीय चिकित्सा-ज्योतिष का अद्वितीय ग्रन्थ है, जो प्रत्येक रोग का विश्लेषण तीन दृष्टियों से करता है:
                १. त्रि-स्तरीय निदान एवं चिकित्सा (Threefold Method): महाराज वीरसिंह ने प्रत्येक रोग के लिए (क) ज्योतिष शास्त्र (कौन-सा ग्रह, नक्षत्र और ६/८/१२ भाव रोग उत्पन्न कर रहा है), (ख) धर्मशास्त्र / कर्मविपाक (किस पूर्वजन्म के कर्म से वह रोग उत्पन्न हुआ और उसका दान/प्रायश्चित्त क्या है), तथा (ग) आयुर्वेद शास्त्र (वात-पित्त-कफ दोष के अनुसार कौन-सा क्वाथ, चूर्ण, घृत या रसायन देना है)—इन तीनों का एक साथ विधान किया है।
                २. ज्योतिषीय रोग-मूल: जब लग्नेश निर्बल हो और ६ (रोग), ८ (आयु/दीर्घरोग) या १२ (व्यय/शय्या) भाव में स्थित पापग्रह चन्द्रमा या लग्न को पीड़ित करें, तब पूर्वजन्म का अशुभ कर्म 'व्याधि' (बीमारी) के रूप में प्रकट होता है।
                ३. दैव-व्यपाश्रय एवं युक्ति-व्यपाश्रय का समन्वय: केवल औषधि से कर्मजनित रोग नहीं मिटता और केवल मंत्र से शारीरिक दोष तत्काल शान्त नहीं होता; अतः बुद्धिमान् को प्रायश्चित्त/जप-दान (दैव-व्यपाश्रय) और आयुर्वेदिक भैषज्य (युक्ति-व्यपाश्रय) दोनों साथ करने चाहिए।
            """.trimIndent(),
            meaningEnglish = """
                Composed in 1383 CE by King Virasimhadeva of the Tomara dynasty of Gwalior, Vira Simhavaloka is the monumental treatise uniting three classical sciences—Jyotisha (Astrology), Dharmashastra (Karmavipaka), and Vaidyaka (Ayurveda):
                1. The Three-Pronged Diagnostic Architecture: For every illness, King Virasimha systematically presents: (a) the Astrological Cause (planetary combinations in the 1st, 6th, 8th, and 12th houses and birth Nakshatra), (b) the Karmic Cause & Prayashchitta (the past-life deed behind the ailment and its ritual/charitable expiation), and (c) the Ayurvedic Prescription (clinical herbal decoctions, ghritas, and rasayanas).
                2. Astrological Etiology of Disease: When the Ascendant lord is weak and malefics occupying the 6th, 8th, or 12th house afflict the Lagna or Moon, latent Prarabdha karma manifests as bodily disease.
                3. Dual Healing (Daiva-Vyapashraya & Yukti-Vyapashraya): Combining spiritual remediation (mantra, charity, homa) with rational Ayurvedic medicine uproots both the karmic seed and the physiological dosha.
            """.trimIndent(),
            chartRuleKey = "VSA_TRISKANDHA_NIDANA"
        ),
        CanonicalShastraVerseEntity(
            id = 2102L,
            granthaCode = "VIRA_SIMHAVALOKA",
            granthaOrder = 21,
            skandhaCode = "ROGA_ADHIKARA_1",
            chapterNumber = 2,
            verseReference = "Prakaranas 2–18 • ज्वरातिसारपाण्डुकुष्ठप्रमेहाधिकारः • Shlokas 1–92",
            domainCategory = "JVARA_PANDU_PRAMEHA_CHIKITSA",
            titleSanskrit = "ज्वरातिसारपाण्डुरक्तपित्तकुष्ठप्रमेहरोगाणां ग्रहकर्मभैषज्यनिर्णयः",
            titleHindi = "ज्वर, अतिसार, पाण्डु, रक्तपित्त, चर्मरोग एवं प्रमेह के ग्रह-योग, कर्मविपाक एवं आयुर्वेदिक उपचार",
            titleEnglish = "Vira Simhavaloka II: Fevers (Jvara), Anemia (Pandu), Skin & Metabolic Disorders — Stars, Karma & Herbs",
            shlokaSanskrit = """
                सूर्याराभ्यां पित्तज्वरो लग्नषष्ठगताभ्याम् ।
                चन्द्रमन्दयुतौ शीतज्वरः कफसमुद्भवः ॥ १ ॥
                रविणा पीडिते चन्द्रे पाण्डुरोगः प्रजायते ।
                शनिभौमयुते षष्ठे कुष्ठं रक्तप्रदूषणम् ॥ २ ॥
                शुद्रे षष्ठाष्टमस्थे तु कुजमन्दनिरीक्षिते ।
                प्रमेहो मधुमेहश्च जायते देहिनां ध्रुवम् ॥ ३ ॥
                गुडूच्यामलकीनिम्बत्रिफलाक्वाथसेवनात् ।
                सूर्यार्चनप्रदानाभ्यां प्रशमं यान्ति तद्गदाः ॥ ४ ॥
                
                [IAST: sūryārābhyāṃ pittajvaro lagnaṣaṣṭhagatābhyām |
                candramandayutau śītajvaraḥ kaphasamudbhavaḥ || 1 ||
                raviṇā pīḍite candre pāṇḍurogaḥ prajāyate |
                śanibhaumayute ṣaṣṭhe kuṣṭhaṃ raktapradūṣaṇam || 2 ||
                śukre ṣaṣṭhāṣṭamasthe tu kujamandanirīkṣite |
                prameho madhumehaśca jāyate dehināṃ dhruvam || 3 ||
                guḍūcyāmalakīnimbatriphalākvāthasevanāt |
                sūryārcanapradānābhyāṃ praśamaṃ yānti tadgadāḥ || 4 ||]
            """.trimIndent(),
            arthHindi = """
                'वीरसिंहावलोकः' के ज्वर, पाण्डु, कुष्ठ एवं प्रमेह प्रकरणों में ग्रह-योग, कर्म-शान्ति और आयुर्वेदिक औषधियों का समन्वित विधान है:
                १. ज्वर एवं रक्तपित्त (Fevers & Pitta Disorders): लग्न या षष्ठ भाव में सूर्य-मंगल की युति/दृष्टि से तीव्र पित्त-ज्वर एवं रक्तपित्त होता है; चन्द्र-शनि के योग से शीत/कफज ज्वर होता है। शान्ति हेतु रुद्रजप, जल/औषधि-दान तथा आयुर्वेद में गुडूची (गिलोय), नागरमोथा व पर्पटक का क्वाथ विहित है।
                २. पाण्डुरोग एवं कामला (Anemia & Hepatic Disorders): सूर्य और मंगल/शनि द्वारा चन्द्रमा एवं गुरु के पीड़ित होने से पाण्डु और कामला (पीलिया) रोग होते हैं। इसके लिए स्वर्ण/हरिद्रा दान, सूर्य-उपासना तथा त्रिफला, पुनर्नवा एवं लौह/मण्डूर भस्म का प्रयोग कहा गया है।
                ३. चर्मरोग एवं प्रमेह/मधुमेह (Skin & Metabolic/Urinary Conditions): ६/८ भाव में शनि-मंगल-राहु के योग से रक्तदोष व चर्मरोग तथा शुक्र-गुरु के ६/८ में मंगल-शनि से पीड़ित होने पर प्रमेह/मधुमेह की प्रवृत्ति होती है। उपाय: सूर्य-अर्घ्य, रजत/अन्न दान तथा निम्ब, मंजिष्ठा, आमलकी, हरिद्रा और शिलाजीत रसायन का सेवन।
            """.trimIndent(),
            meaningEnglish = """
                In the clinical chapters on Jvara (fevers), Pandu (anemia/jaundice), Kushtha (skin disorders), and Prameha (metabolic/urinary conditions), King Virasimha integrates astrological diagnosis with Karmavipaka and Ayurvedic pharmacology:
                1. Jvara (Fevers & Inflammation): Sun and Mars afflicting the 1st or 6th house trigger acute Pitta fevers; Moon and Saturn produce Kapha/cold fevers. Remediation combines Rudra Japa and medicine charity with Guduchi (Tinospora cordifolia), Musta, and Parpataka decoctions.
                2. Pandu & Kamala (Anemia & Liver Ailments): Affliction of the Moon and Jupiter by fiery/malefic planets produces Pandu. Treated via Surya propitiation, turmeric/gold charity, and Punarnava, Triphala, and Amalaki formulations.
                3. Kushtha & Prameha (Dermatological & Metabolic Disorders): Saturn-Mars-Rahu in the 6th/8th house irritate the blood and skin, while Venus/Jupiter afflicted in the 6th/8th by Mars and Saturn predispose to Prameha. Treated via charitable service, Surya/Shukra shanti, and Neem, Manjishtha, Amalaki, and Haridra regimens.
            """.trimIndent(),
            chartRuleKey = "VSA_JVARA_PANDU_PRAMEHA"
        ),
        CanonicalShastraVerseEntity(
            id = 2103L,
            granthaCode = "VIRA_SIMHAVALOKA",
            granthaOrder = 21,
            skandhaCode = "ROGA_ADHIKARA_2",
            chapterNumber = 3,
            verseReference = "Prakaranas 19–38 • वातव्याधिहृद्रोगनेत्रोन्मादापस्माराधिकारः • Shlokas 1–104",
            domainCategory = "VATA_HRIDROGA_NETRA_UNMADA",
            titleSanskrit = "वातव्याधिहृद्रोगनेत्ररोगोन्मादापस्माराणां ज्योतिषकर्मवैद्यकविवेकः",
            titleHindi = "वातव्याधि, हृद्रोग, नेत्ररोग, उन्माद एवं अपस्मार (मानसिक/नाड़ी रोग) का त्रिविध निदान व उपचार",
            titleEnglish = "Vira Simhavaloka III: Neurological (Vata), Cardiac, Ocular & Mental Ailments — Stars, Karma & Herbs",
            shlokaSanskrit = """
                शनौ लग्नगते वापि सप्तमस्थे बलान्विते ।
                गुरुशुक्रविहीने च वातव्याधिः प्रजायते ॥ १ ॥
                चतुर्थस्थे रवौ पापैर्युक्ते हृद्रोगसम्भवः ।
                द्वितीयद्वादशस्थौ तु रविचन्द्रौ विलोचनौ ।
                पापयुक्तौ नेत्ररोगं कुरुतः पूर्वकर्मतः ॥ २ ॥
                चन्द्रे राहुयुते क्षीणे बुधे पापैश्च पीडिते ।
                उन्मादो वाऽथवापस्मारो जायते मानसानिलात् ॥ ३ ॥
                ब्राह्मीशङ्खपुष्पीसिद्धं घृतं दशमूलान्वितम् ।
                दीपदानं जपश्चैव सर्वदोषप्रणाशनम् ॥ ४ ॥
                
                [IAST: śanau lagnagate vāpi saptamasthe balānvite |
                guruśukravihīne ca vātavyādhiḥ prajāyate || 1 ||
                caturthasthe ravau pāpairyukte hṛdrogasambhavaḥ |
                dvitīyadvādaśasthau tu ravicandrau vilocanau |
                pāpayuktau netrarogaṃ kurutaḥ pūrvakarmataḥ || 2 ||
                candre rāhuyute kṣīṇe budhe pāpaiśca pīḍite |
                unmādo vā'thavāpasmāro jāyate mānasānilāt || 3 ||
                brāhmīśaṅkhapuṣpīsiddhaṃ ghṛtaṃ daśamūlānvitam |
                dīpadānaṃ japaścaiva sarvadoṣapraṇāśanam || 4 ||]
            """.trimIndent(),
            arthHindi = """
                'वीरसिंहावलोकः' के तृतीय खण्ड में वातव्याधि, हृद्रोग, नेत्ररोग तथा मानसिक/स्नायविक रोगों (उन्माद, अपस्मार, अनिद्रा) का सूक्ष्म विवेचन है:
                १. वातव्याधि एवं सन्धिवात (Vata & Neuromuscular Disorders): लग्न, सप्तम या अष्टम में शनि और राहु के प्रभाव से तथा गुरु-शुक्र की शुभ दृष्टि न होने से वातव्याधि और जोड़ों का दर्द होता है। उपाय: तिल-तैल दान, शनि-शान्ति तथा दशमूल क्वाथ, रास्ना और अश्वगन्धा का सेवन।
                २. हृद्रोग (Cardiac Care): चतुर्थ भाव (हृदय स्थान) और सूर्य के पापग्रहों से पीड़ित होने पर हृदय-पीड़ा होती है। उपाय: आदित्यहृदय स्तोत्र, ताम्र/स्वर्ण दान तथा अर्जुन की छाल (अर्जुनारिष्ट/अर्जुनक्षीरपाक) का सेवन।
                ३. नेत्ररोग (Ocular Health): द्वितीय भाव (दायाँ नेत्र — सूर्य) और द्वादश भाव (बायाँ नेत्र — चन्द्र) पापपीड़ित होने पर नेत्ररोग होते हैं। उपाय: मन्दिर में घृत-दीपदान, चाक्षुषोपनिषद् पाठ तथा त्रिफला घृत से नेत्र-तर्पण।
                ४. उन्माद एवं अपस्मार (Mental & Nervous Balance): क्षीण चन्द्रमा और बुध के राहु/शनि से पीड़ित होने पर मानसिक उद्वेग या अपस्मार होता है। उपाय: महामृत्युंजय/चन्द्र-बुध जप, गो-दुग्ध दान तथा ब्राह्मी, शंखपुष्पी और वचा सिद्ध घृत का सेवन।
            """.trimIndent(),
            meaningEnglish = """
                In the third clinical division of Vira Simhavaloka, King Virasimha examines Vata (neurological/rheumatic), Hridroga (cardiac), Netraroga (ocular), and Manasika (cognitive/nervous) disorders:
                1. Vata Vyadhi (Neurological & Joint Disorders): Saturn and Rahu afflicting the 1st, 7th, or 8th house without benefic aspect from Jupiter or Venus provoke Vata imbalance. Treated with sesame/oil charity, Shani propitiation, and Dashamula, Rasna, and Ashwagandha.
                2. Hridroga (Cardiac Health): Affliction of the 4th house and the Sun by malefics strains the heart. Treated with Aditya Hridaya Stotra, solar charity, and Terminalia arjuna (Arjuna Kshirapaka).
                3. Netraroga (Eye Ailments): The Sun (right eye, 2nd house) and Moon (left eye, 12th house) afflicted by malefics cause visual weakness. Treated with temple lamp offerings (Dipa-dana), Chakshushopanishad recitation, and Triphala Ghrita.
                4. Unmada & Apasmara (Nervous & Emotional Afflictions): Waning Moon and Mercury afflicted by Rahu/Saturn disturb Manovaha Srotas. Treated with Chandra-Budha shanti, silver/milk charity, and Medhya Rasayanas (Brahmi and Shankhapushpi Ghrita).
            """.trimIndent(),
            chartRuleKey = "VSA_VATA_HRID_NETRA_MANASA"
        ),
        CanonicalShastraVerseEntity(
            id = 2104L,
            granthaCode = "VIRA_SIMHAVALOKA",
            granthaOrder = 21,
            skandhaCode = "SANTANA_RASAYANA_KHANDA",
            chapterNumber = 4,
            verseReference = "Prakaranas 39–52 • स्त्रीबालरोगसन्तानरसायनप्रकरणम् • Shlokas 1–78",
            domainCategory = "SANTANA_BALAROGA_RASAYANA",
            titleSanskrit = "वन्ध्यात्वबालरोगशान्तिः सन्तानप्रदं हरिवंशश्रवणं रसायनतन्त्रं च",
            titleHindi = "सन्तान-बाधा निवारण, बालरोग शान्ति, हरिवंश-गोपालमन्त्र विधान एवं दीर्घायु रसायन तन्त्र",
            titleEnglish = "Vira Simhavaloka IV: Fertility, Pediatric Protection (Balarishta), Harivamsha & Longevity Rasayana",
            shlokaSanskrit = """
                पञ्चमेशे सुतस्थाने गुरुणा च समन्विते ।
                सन्तानसिद्धिराख्याता पापैर्वन्ध्यात्वमादिशेत् ॥ १ ॥
                हरिवंशपुराणस्य श्रवणाद्गोप्रदानतः ।
                सन्तानगोपालजपात्पुत्रं लभेत निश्चयात् ॥ २ ॥
                बालग्रहादिदोषेषु रक्षामन्त्रेण मन्त्रितम् ।
                वचाकुष्ठयुतं सर्पिर्बालकानां सुखप्रदम् ॥ ३ ॥
                आचाररसायनं नित्यं सत्यं दानं दया दमः ।
                सर्वव्याधिहरं प्रोक्तं वीरसिंहेन भूपता ॥ ४ ॥
                
                [IAST: pañcameśe sutasthāne guruṇā ca samanvite |
                santānasiddhirākhyātā pāpairvandhyātvamādiśet || 1 ||
                harivaṃśapurāṇasya śravaṇādgopradānataḥ |
                santānagopālajapātputraṃ labheta niścayāt || 2 ||
                bālagrahādidoṣeṣu rakṣāmantreṇa mantritam |
                vacākuṣṭhayutaṃ sarpirbālakānāṃ sukhapradam || 3 ||
                ācārarasāyanaṃ nityaṃ satyaṃ dānaṃ dayā damaḥ |
                sarvavyādhiharaṃ proktaṃ vīrasiṃhena bhūpatā || 4 ||]
            """.trimIndent(),
            arthHindi = """
                'वीरसिंहावलोकः' के चतुर्थ एवं अन्तिम भाग में स्त्रीरोग, सन्तान-प्राप्ति, बालरोग (बालारिष्ट) तथा रसायन-वाजीकरण का समन्वय है:
                १. सन्तान-बाधा निवारण: पञ्चम भाव और पञ्चमेश पर गुरु की दृष्टि सन्तान-सुख देती है, जबकि पञ्चम में राहु/शनि/मंगल का प्रभाव पूर्वजन्म के सर्प/वृक्ष/पितृ ऋण से सन्तान में विलम्ब कराता है। इसके निवारणार्थ हरिवंश पुराण का श्रवण, सन्तान-गोपाल मन्त्र जप, अश्वत्थ-प्रदक्षिणा तथा आयुर्वेद में शतावरी व फलघृत का सेवन कहा गया है।
                २. बालारिष्ट एवं बालरोग शान्ति: शिशु की कुण्डली में चन्द्रमा पीड़ित होने पर रक्षा-मन्त्र, कुमाराभिषेक तथा आयुर्वेद में स्वर्णप्राशन एवं वचा-अश्वगन्धा घृत से शिशु की रोग-प्रतिरोधक शक्ति बढ़ती है।
                ३. आचार रसायन (Achara Rasayana): महाराज वीरसिंह निष्कर्ष रूप में कहते हैं कि सत्यभाषण, दानशीलता, प्राणिमात्र पर दया, जितेन्द्रियता और माता-पिता व गुरु की सेवा—यह 'आचार रसायन' है, जो समस्त ग्रहदोषों और रोगों का मूलोच्छेद कर दीर्घायु प्रदान करता है।
            """.trimIndent(),
            meaningEnglish = """
                In the final division of Vira Simhavaloka, King Virasimha addresses fertility (Santana), pediatric protection (Balaroga/Balarishta), and rejuvenative longevity (Rasayana):
                1. Progeny & Fertility: The 5th house, 5th lord, and Jupiter fortified grant healthy progeny; affliction by Rahu, Saturn, or Mars indicates ancestral or Naga karmic debts delaying childbirth. Remediation combines reciting the Harivamsha Purana, Santana Gopala Mantra, circumambulating the sacred Ashvattha tree, and Ayurvedic Shatavari/Phala Ghrita.
                2. Pediatric Protection (Balarishta Shanti): When the natal Moon is afflicted in infancy, protective Raksha-mantras and Ayurvedic Swarnaprashana / Vacha-ghrita fortify immunity.
                3. Achara Rasayana (Behavioral Elixir): King Virasimha concludes that truthfulness, charity, compassion toward all beings, self-mastery, and reverence for elders constitute the supreme Achara Rasayana—neutralizing both planetary afflictions and constitutional diseases.
            """.trimIndent(),
            chartRuleKey = "VSA_SANTANA_RASAYANA"
        ),

        // =====================================================================
        // 22. BHADRABAHU SAMHITA (भद्रबाहुसंहिता — आचार्य भद्रबाहुः: युद्ध, वृष्टि, ग्रहचार एवं स्वप्न)
        // =====================================================================
        CanonicalShastraVerseEntity(
            id = 2201L,
            granthaCode = "BHADRABAHU_SAMHITA",
            granthaOrder = 22,
            skandhaCode = "UTPATA_VRISHTI_KHANDA",
            chapterNumber = 1,
            verseReference = "Adhyayas 1–8 • उत्पात-गर्भलक्षण-वृष्टिविज्ञानम् • Shlokas 1–84",
            domainCategory = "UTPATA_GARBHA_VRISHTI",
            titleSanskrit = "भद्रबाहुसंहिता — दिव्यान्तरिक्षभौमोत्पाता गर्भधारणं सुवृष्टिदुर्भिक्षलक्षणं च",
            titleHindi = "भद्रबाहु संहिता (अध्याय १–८) — त्रिविध उत्पात, मेघ-गर्भधारण एवं सुवृष्टि-अनावृष्टि विज्ञान",
            titleEnglish = "Bhadrabahu Samhita (Adhyayas 1–8): Celestial Portents (Utpata), Cloud Conception & Rainfall Forecasting",
            shlokaSanskrit = """
                श्रुतकेवलिना प्रोक्ता भद्रबाहुमहर्षिणा ।
                संहिता लोकहिताय शुभं चाशुभलक्षणम् ॥ १ ॥
                दिव्यं चान्तरिक्षं च भौमं चोत्पातलक्षणम् ।
                उल्कापातः परिवेषो धूमकेतुर्दिशां दहः ॥ २ ॥
                मार्गशीर्षे च पौषे च यदा गर्भो धृतो भवेत् ।
                आर्द्रादिषु च नक्षत्रेषु सुवृष्टिः सर्वसस्यदा ॥ ३ ॥
                शुद्रे बुधयुते सौम्ये जलेशाधिष्ठिते गृहे ।
                प्रभूतसलिला भूमिः सुभिक्षं क्षेममादिशेत् ॥ ४ ॥
                
                [IAST: śrutakevalinā proktā bhadrabāhumaharṣiṇā |
                saṃhitā lokahitāya śubhaṃ cāśubhalakṣaṇam || 1 ||
                divyaṃ cāntarikṣaṃ ca bhaumaṃ cotpātalakṣaṇam |
                ulkāpātaḥ pariveṣo dhūmaketurdiśāṃ dahaḥ || 2 ||
                mārgaśīrṣe ca pauṣe ca yadā garbho dhṛto bhavet |
                ārdrādiṣu ca nakṣatreṣu suvṛṣṭiḥ sarvasasyadā || 3 ||
                śukre budhayute saumye jaleśādhiṣṭhite gṛhe |
                prabhūtasalilā bhūmiḥ subhikṣaṃ kṣemamādiśet || 4 ||]
            """.trimIndent(),
            arthHindi = """
                अन्तिम श्रुतकेवली आचार्य भद्रबाहु द्वारा प्रणीत 'भद्रबाहुसंहिता' (२७ अध्याय) भारतीय एवं जैन संहिता-ज्योतिष का सर्वोच्च ग्रन्थ है। इसके प्रथम ८ अध्यायों में त्रिविध उत्पात और वृष्टि-विज्ञान का वर्णन है:
                १. त्रिविध उत्पात (Threefold Omens): (क) दिव्य उत्पात (ग्रह-नक्षत्र वैपरीत्य, उल्कापात, धूमकेतु), (ख) आन्तरिक्ष उत्पात (सूर्य-चन्द्र परिवेष/प्रभामण्डल, गन्धर्व-नगर, दिग्दाह, असमय विद्युत्), और (ग) भौम उत्पात (भूकम्प, जलाशयों का सूखना, अकाल पुष्प/फल)।
                २. मेघ-गर्भधारण एवं १९५ दिन का नियम (Cloud Conception & Monsoon Law): मार्गशीर्ष और पौष मास में जब चन्द्रमा पूर्वाषाढ़ा, उत्तराषाढ़ा, रोहिणी या आर्द्रा आदि जलीय नक्षत्रों में हो तथा सौम्य वायु और स्निग्ध मेघ दिखाई दें, तब 'मेघ-गर्भ' धारण होता है, जो ठीक १९५ दिनों बाद वर्षा ऋतु में भरपूर सुवृष्टि देता है।
                ३. सुभिक्ष एवं सुवृष्टि योग: जब शुक्र और बुध जलीय राशियों (कर्क, मकर, मीन) में या गुरु से दृष्ट होकर उदित हों, तब प्रचुर वर्षा, उत्तम कृषि-उत्पादन (सुभिक्ष) और प्रजा में सुख-शान्ति रहती है।
            """.trimIndent(),
            meaningEnglish = """
                Composed by Shrutakevali Acharya Bhadrabahu, the Bhadrabahu Samhita (27 Adhyayas) is the foundational Jaina-Jyotisha Samhita treatise on meteorological, planetary, military, and dream omens. Adhyayas 1–8 cover Utpata (portents) and Vrishti-Vijnana (meteorology):
                1. Threefold Portents (Tri-Utpata): Celestial (Divya: meteors/Ulka, comets/Dhumaketu, planetary collisions), Atmospheric (Antariksha: solar/lunar halos/Parivesha, sky-glow/Digdaha, wind shifts), and Terrestrial (Bhauma: earthquakes, unseasonal blooming).
                2. Cloud Conception (Garbha-Lakshana): Moisture conceived when the Moon transits watery constellations (Purvashadha, Uttarashadha, Rohini, Ardra) in Margashirsha and Pausha matures over 195 days into abundant monsoon rains.
                3. Subhiksha (Agricultural Abundance): When Venus and Mercury occupy watery signs or receive Jupiter's aspect without malefic obstruction, the earth enjoys plentiful rain, bumper harvests, and civic prosperity.
            """.trimIndent(),
            chartRuleKey = "BBS_UTPATA_VRISHTI"
        ),
        CanonicalShastraVerseEntity(
            id = 2202L,
            granthaCode = "BHADRABAHU_SAMHITA",
            granthaOrder = 22,
            skandhaCode = "GRAHACHARA_YUDDHA_KHANDA",
            chapterNumber = 9,
            verseReference = "Adhyayas 9–17 • नवग्रहचार-ग्रहयुद्ध-अर्घकाण्डम् • Shlokas 1–110",
            domainCategory = "GRAHACHARA_YUDDHA_ARGHAKANDA",
            titleSanskrit = "भद्रबाहुसंहिता (अ० ९–१७) — सूर्यादिग्रहचारो ग्रहयुद्धं राष्ट्रार्घकाण्डं च",
            titleHindi = "भद्रबाहु संहिता (अध्याय ९–१७) — सूर्यादि ग्रहचार, ग्रह-युद्ध के ४ भेद एवं अर्घकाण्ड (व्यापार/मूल्य विचार)",
            titleEnglish = "Bhadrabahu Samhita (Adhyayas 9–17): Planetary Transits, Fourfold Planetary Wars & Commodity Cycles",
            shlokaSanskrit = """
                उल्लेखं भेदकं चैव अंशुमर्दनमेव च ।
                अपसव्यं चतुर्थं तु ग्रहयुद्धं चतुर्विधम् ॥ १ ॥
                उदक्स्थो बलवान् ज्ञेयो दक्षिणस्थस्तु हीयते ।
                शुक्रजीवबुधा जीयुः सुभिक्षं क्षेमकारकाः ॥ २ ॥
                भौममन्दजयश्चैव युद्धदुर्भिक्षसूचकः ।
                रोहिणीशकटं भिन्द्याद्यदि भौमः शनैश्चरः ।
                राष्ट्रक्षोभो महान् प्रोक्तो भद्रबाहुमुनीश्वरैः ॥ ३ ॥
                धान्यस्वर्णरसानां च वृद्धिक्षयविवेचनम् ।
                संक्रान्तिलग्नतः कार्यमर्घकाण्डविशारदैः ॥ ४ ॥
                
                [IAST: ullekhaṃ bhedakaṃ caiva aṃśumardanameva ca |
                apasavyaṃ caturthaṃ tu grahayuddhaṃ caturvidham || 1 ||
                udakstho balavān jñeyo dakṣiṇasthastu hīyate |
                śukrajīvabudhā jīyuḥ subhikṣaṃ kṣemakārakāḥ || 2 ||
                bhaumamandajayaścaiva yuddhadurbhikṣasūcakaḥ |
                rohiṇīśakaṭaṃ bhindyādyadi bhaumaḥ śanaiścaraḥ |
                rāṣṭrakṣobho mahān prokto bhadrabāhumunīśvaraiḥ || 3 ||
                dhānyasvarṇarasānāṃ ca vṛddhikṣayavivecanam |
                saṃkrāntilagnataḥ kāryamarghakāṇḍaviśāradaiḥ || 4 ||]
            """.trimIndent(),
            arthHindi = """
                'भद्रबाहुसंहिता' के अध्याय ९ से १७ में नवग्रहों के गोचर (ग्रहचार), ग्रह-युद्ध और राष्ट्र एवं व्यापार-मूल्य (अर्घकाण्ड) पर पड़ने वाले प्रभावों का विशद वर्णन है:
                १. चतुर्विध ग्रह-युद्ध (Fourfold Planetary War): ताराग्रहों (मंगल, बुध, गुरु, शुक्र, शनि) के मध्य चार प्रकार का युद्ध होता है—(१) उल्लेख (बिम्बों का स्पर्श), (२) भेदक (एक ग्रह द्वारा दूसरे का भेदन), (३) अंशुमर्दन (किरणों का टकराना) और (४) अपसव्य (दक्षिण-उत्तर गमन)। युद्ध में जो ग्रह उत्तर दिशा (उच्च शर/Latitude) में और कान्तिमान् होता है, वही विजयी होता है।
                २. राष्ट्र एवं युद्ध फल: यदि ग्रह-युद्ध में गुरु, शुक्र या बुध विजयी हों तो राष्ट्र में शान्ति, सुभिक्ष और व्यापार की वृद्धि होती है; यदि मंगल या शनि विजयी हों अथवा रोहिणी-शकट भेदन हो तो राष्ट्रों में युद्ध, अग्निभय और महँगाई होती है।
                ३. अर्घकाण्ड (Commodity & Market Forecasting): प्रत्येक संक्रान्ति और अमावस्या/पूर्णिमा के लग्न तथा उस राशि के स्वामी के बलाबल से धान्य, स्वर्ण, रजत, वस्त्र और तैल आदि के मूल्यों में तेजी-मन्दी का सटीक पूर्वानुमान किया जाता है।
            """.trimIndent(),
            meaningEnglish = """
                Adhyayas 9 through 17 of the Bhadrabahu Samhita examine planetary transits (Graha-Chara), planetary wars (Graha-Yuddha), geopolitical conflict, and market cycles (Arghakanda):
                1. The Four Types of Planetary War (Graha-Yuddha): Among the five starry planets (Mars, Mercury, Jupiter, Venus, Saturn), Bhadrabahu distinguishes four modes of war—Ullekha (grazing rims), Bheda (occultation), Amshumardana (clashing rays), and Apasavya (passing south/north). The planet standing to the North with brighter luster is victorious.
                2. Geopolitical & War Omens: Victory of Jupiter, Venus, or Mercury heralds peace, diplomacy, and prosperity; victory of Mars or Saturn, or piercing of the Rohini Shakata (wain of Aldebaran), warns of military conflict and drought.
                3. Arghakanda (Commodity & Price Cycles): By analyzing the Ascendant at solar ingresses (Sankranti) and lunations alongside planetary aspects, experts forecast price rises and abundance in grains, gold, textiles, and oils.
            """.trimIndent(),
            chartRuleKey = "BBS_GRAHACHARA_YUDDHA"
        ),
        CanonicalShastraVerseEntity(
            id = 2203L,
            granthaCode = "BHADRABAHU_SAMHITA",
            granthaOrder = 22,
            skandhaCode = "YATRA_VIJAYA_KHANDA",
            chapterNumber = 18,
            verseReference = "Adhyayas 18–25 • यात्रा-प्रस्थान-शकुन-जयपराजयनिर्णयः • Shlokas 1–88",
            domainCategory = "YATRA_SHAKUNA_VIJAYA",
            titleSanskrit = "भद्रबाहुसंहिता (अ० १८–२५) — विजययात्रा शकुनानि पवनस्वरविजयश्च",
            titleHindi = "भद्रबाहु संहिता (अध्याय १८–२५) — विजय-यात्रा, मंगल शकुन, पवन-विचार एवं युद्ध में जय-पराजय निर्णय",
            titleEnglish = "Bhadrabahu Samhita (Adhyayas 18–25): Military Expeditions, Auspicious Omens (Shakuna) & Victory",
            shlokaSanskrit = """
                प्रस्थाने पूर्णकुम्भश्च धेनुः सवत्सा द्विजस्तथा ।
                श्वेतपुष्पं फलं छत्रं ध्वजः सिद्धिकराः स्मृताः ॥ १ ॥
                अनुकूले वहेद्वायौ स्निग्धगम्भीरनिःस्वने ।
                लग्नेशे केन्द्रसंस्थे च यातुर्विजयमादिशेत् ॥ २ ॥
                प्रतिकूलो मरुद्वाति रूक्षः शर्करायुतः ।
                सप्तमस्थे बलिष्ठे च पौरस्य जयमादिशेत् ॥ ३ ॥
                धर्मन्यायपरो राजा प्रजापालनतत्परः ।
                ग्रहानुकूल्यमासाद्य लभते विजयं ध्रुवम् ॥ ४ ॥
                
                [IAST: prasthāne pūrṇakumbhaśca dhenuḥ savatsā dvijastathā |
                śvetapuṣpaṃ phalaṃ chatraṃ dhvajaḥ siddhikarāḥ smṛtāḥ || 1 ||
                anukūle vahedvāyau snigdhagambhīraniḥsvane |
                lagneśe kendrasaṃsthe ca yāturvijayamādiśet || 2 ||
                pratikūlo marudvāti rūkṣaḥ śarkarāyutaḥ |
                saptamasthe baliṣṭhe ca paurasya jayamādiśet || 3 ||
                dharmanyāyaparo rājā prajāpālanatatparaḥ |
                grahānukūlyamāsādya labhate vijayaṃ dhruvam || 4 ||]
            """.trimIndent(),
            arthHindi = """
                'भद्रबाहुसंहिता' के अध्याय १८ से २५ में यात्रा-प्रस्थान, शकुन-निमित्त और युद्ध/विवाद में जय-पराजय के नियम वर्णित हैं:
                १. प्रस्थान के अष्ट-मंगल शकुन: यात्रा या अभियान के प्रस्थान काल में पूर्ण जल-कलश, बछड़े सहित गाय, विद्वान्, श्वेत पुष्प, फल, छत्र, ध्वजा और दर्पण का दर्शन अथवा घण्टा/शंख की मधुर ध्वनि निश्चित विजय का संकेत देती है।
                २. पवन एवं लग्न विचार: प्रस्थान के समय यदि पीठ के पीछे से अनुकूल, शीतल व सुगन्धित वायु बहे तथा लग्नेश केन्द्र (१,४,७,१०) में शुभ ग्रहों से युक्त हो, तो यायी (प्रस्थान करने वाले) की विजय होती है; इसके विपरीत सामने से धूल भरी प्रतिकूल आँधी चले और सप्तम भाव बली हो तो पौर (रक्षक) की विजय होती है।
                ३. धर्म एवं न्याय का बल: भद्रबाहु मुनि कहते हैं कि जो शासक या साधक सत्य, अहिंसा, न्याय और प्रजा-हित में तत्पर रहता है, ग्रह और निमित्त भी उसी का साथ देकर उसे ध्रुव विजय प्रदान करते हैं।
            """.trimIndent(),
            meaningEnglish = """
                Adhyayas 18 through 25 of the Bhadrabahu Samhita set forth the laws of expeditions (Yatra), field omens (Shakuna), wind diagnostics (Pavanalakshana), and victory in campaigns:
                1. Auspicious Departure Omens (Ashta-Mangala Shakuna): Sighting a full water pitcher (Purna-Kumbha), a cow with her calf, a scholar, white flowers, fresh fruit, a royal parasol (Chhatra), a banner (Dhvaja), or hearing a resonant bell/conch at departure guarantees the success of an expedition.
                2. Wind & Horary Ascendant in Conflict: A smooth, fragrant tailwind behind the traveler coupled with a strong Ascendant lord in a Kendra bestows victory upon the marcher (Yayi); a harsh headwind and a stronger 7th house favor the defender (Paura).
                3. Ethical Sovereignty: Acharya Bhadrabahu emphasizes that a leader devoted to Dharma, justice, and public welfare naturally aligns with benefic celestial currents and achieves lasting victory.
            """.trimIndent(),
            chartRuleKey = "BBS_YATRA_VIJAYA_SHAKUNA"
        ),
        CanonicalShastraVerseEntity(
            id = 2204L,
            granthaCode = "BHADRABAHU_SAMHITA",
            granthaOrder = 22,
            skandhaCode = "MAHA_SVAPNA_KHANDA",
            chapterNumber = 26,
            verseReference = "Adhyayas 26–27 • महास्वप्नाध्यायः स्वप्नफलकालश्च • Shlokas 1–96",
            domainCategory = "MAHA_SVAPNA_ADHYAYA",
            titleSanskrit = "भद्रबाहुसंहिता (अ० २६–२७) — चतुर्दशमहास्वप्नाः स्वप्नप्रहरकालफलं च",
            titleHindi = "भद्रबाहु संहिता (अध्याय २६–२७) — चतुर्दश/षोडश महास्वप्न, रात्रि के ४ प्रहरों का स्वप्न-काल एवं फल",
            titleEnglish = "Bhadrabahu Samhita (Adhyayas 26–27): The Great Dreams (Maha-Svapna), Night Watches & Dream Timing",
            shlokaSanskrit = """
                गजो वृषो केसरी च लक्ष्मीर्माला सुधाकरः ।
                दिवाकरो महाकुम्भः पद्मखण्डो महोदधिः ॥ १ ॥
                विमानं रत्नराशिश्च निर्धूमोऽग्निरनुत्तमः ।
                एते महास्वप्नगणा राज्यश्रीज्ञानसूचकाः ॥ २ ॥
                प्रथमे प्रहरे संवत्सराद् द्वितीये षड्भिरेव च ।
                तृतीये त्रिमासात्फलं तुर्ये दशदिनैर्भवेत् ॥ ३ ॥
                अरुणोदयवेलायां दृष्टः स्वप्नः सद्यःफलः ।
                दुःस्वप्नदर्शने प्रातर्देवपूजा जपः स्मृतः ॥ ४ ॥
                
                [IAST: gajo vṛṣo kesarī ca lakṣmīrmālā sudhākaraḥ |
                divākaro mahākumbhaḥ padmakhaṇḍo mahodadhiḥ || 1 ||
                vimānaṃ ratnarāśiśca nirdhūmo'gniranuttamaḥ |
                ete mahāsvapnagaṇā rājyaśrījñānasūcakāḥ || 2 ||
                prathame prahare saṃvatsarād dvitīye ṣaḍbhireva ca |
                tṛtīye trimāsātphalaṃ turye daśadinairbhavet || 3 ||
                aruṇodayavelāyāṃ dṛṣṭaḥ svapnaḥ sadyaḥphalaḥ |
                duḥsvapnadarśane prātardevapūjā japaḥ smṛtaḥ || 4 ||]
            """.trimIndent(),
            arthHindi = """
                'भद्रबाहुसंहिता' के अन्तिम अध्यायों (२६–२७) में प्रसिद्ध 'महास्वप्नाध्याय' वर्णित है, जिसमें शुभ-अशुभ स्वप्नों और उनके फलित होने के समय का सटीक नियम दिया गया है:
                १. चतुर्दश/षोडश महास्वप्न (The Great Auspicious Dreams): स्वप्न में श्वेत गजराज, श्वेत वृषभ, सिंह, अभिषेकयुक्त लक्ष्मी, पुष्पमाला, पूर्ण चन्द्रमा, उदित सूर्य, पूर्ण कलश, पद्म-सरोवर, क्षीर-समुद्र, देव-विमान, रत्न-राशि और निर्धूम प्रज्वलित अग्नि का दर्शन—ये महास्वप्न महान राजयोग, ऐश्वर्य, उत्तम सन्तान और आध्यात्मिक उत्कर्ष के सूचक हैं।
                २. रात्रि के ४ प्रहरों के अनुसार स्वप्न-फल की अवधि:
                   - प्रथम प्रहर में देखा गया स्वप्न १ वर्ष में फल देता है।
                   - द्वितीय प्रहर का स्वप्न ६ मास में फल देता है।
                   - तृतीय प्रहर का स्वप्न ३ मास (या १ मास) में फल देता है।
                   - चतुर्थ प्रहर (ब्रह्ममुहूर्त) का स्वप्न १० दिनों में और अरुणोदय काल का स्वप्न तत्काल फलित होता है (बशर्ते स्वप्न के बाद पुनः निद्रा न ली जाए)।
                ३. दुःस्वप्न शान्ति: यदि अशुभ स्वप्न दिखाई दे तो प्रातः स्नान कर देवार्चन, गायत्री/णमोकार/महामृत्युंजय जप और अश्वत्थ/तुलसी के समक्ष प्रार्थना करने से दुःस्वप्न का दोष नष्ट हो जाता है।
            """.trimIndent(),
            meaningEnglish = """
                In the crowning Adhyayas (26–27) of the Bhadrabahu Samhita, Acharya Bhadrabahu presents the celebrated Maha-Svapna-Adhyaya on dream interpretation and timing:
                1. The Fourteen/Sixteen Great Dreams (Maha-Svapna): Seeing a white elephant (Gaja), a noble white bull (Vrishabha), a lion (Kesari), Goddess Lakshmi, fragrant garlands, the full Moon, the rising Sun, a brimming golden vase (Mahakumbha), a lotus lake (Padmakhanda), a vast ocean, a celestial palace (Vimana), a heap of jewels (Ratnarashi), or a smokeless sacred fire heralds sovereign fortune, illustrious progeny, and spiritual awakening.
                2. Timing of Dream Fulfillment by Night Watch (Prahara):
                   - First Prahara of night: bears fruit within 1 year.
                   - Second Prahara: bears fruit within 6 months.
                   - Third Prahara: bears fruit within 3 months.
                   - Fourth Prahara (Brahma Muhurta): bears fruit within 10 days, and a dream at dawn (Arunodaya) manifests almost immediately if one stays awake in meditation.
                3. Neutralizing Bad Dreams (Duhsvapna Shanti): Morning bath, sacred mantra recitation, charity, and prayer before the sacred Ashvattha tree dissolve inauspicious dream portents.
            """.trimIndent(),
            chartRuleKey = "BBS_MAHA_SVAPNA"
        )
    )
}
