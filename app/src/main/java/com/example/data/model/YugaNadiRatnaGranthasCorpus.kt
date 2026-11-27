package com.example.data.model

import com.example.data.local.CanonicalShastraVerseEntity

/**
 * Canonical Sanskrit, Hindi, and English Shastra Corpus for the 4 Classical Yuga, Dharma-Tithi,
 * Nadi & Gemological Granthas (#61..#64):
 * 23. Yuga Purana (युगपुराणम् — वृद्धगर्गसंहिता: Garga's Book on the Ages and the Kali Age)
 * 24. Nirnayasindhu (निर्णयसिन्धुः — कमलाकरभट्टः, 1612 CE: Dates for Vratas, Mahalaya and Shraddha)
 * 25. Deva Keralam (देवकेरलम् / चन्द्रकलानाडी — अच्युतः: Selected Rules from the Deva Keralam Nadi Text)
 * 26. Ratna Jyotisha Sangraha (रत्नज्योतिषसंग्रहः — पञ्चग्रन्थसारः: Gemstones in Astrology from Five Texts)
 */
object YugaNadiRatnaGranthasCorpus {

    fun getYugaNadiRatnaVerses(): List<CanonicalShastraVerseEntity> = listOf(
        // =====================================================================
        // 23. YUGA PURANA (युगपुराणम् — वृद्धगर्गसंहिता: चतुर्युग एवं कलियुग-चरितम्)
        // =====================================================================
        CanonicalShastraVerseEntity(
            id = 2301L,
            granthaCode = "YUGA_PURANA",
            granthaOrder = 23,
            skandhaCode = "CHATURYUGA_DHARMA_KHANDA",
            chapterNumber = 1,
            verseReference = "Vriddha Garga Samhita • Yuga Purana • Shlokas 1–37",
            domainCategory = "KRITA_TRETA_DVAPARA_KALI",
            titleSanskrit = "युगपुराणम् (पूर्वभागः) — स्कन्दशिवसंवादे कृतत्रेताद्वापरयुगधर्मवर्णनम्",
            titleHindi = "युगपुराण (पूर्वभाग) — स्कन्द-शिव संवाद में कृत, त्रेता एवं द्वापर युग के धर्म-लक्षण",
            titleEnglish = "Yuga Purana I (Shlokas 1–37): The Skanda-Shiva Dialogue on the Krita, Treta & Dvapara Ages",
            shlokaSanskrit = """
                पुरा शक्रस्य चोत्पत्तौ स्कन्दः पप्रच्छ शङ्करम् ।
                युगानां चरितं ब्रूहि लोकानां च शुभाशुभम् ॥ १ ॥
                ततः कृतयुगं नाम प्रथमं समपद्यत ।
                धर्मे चतुष्पदे तस्मिन् सत्ये तिष्ठन्ति मानवाः ॥ २ ॥
                त्रेतायां त्रिपदो धर्मो यज्ञदानतपःप्रियः ।
                द्वापरे द्विपदो धर्मः शास्त्रभेदाः प्रवर्तिताः ॥ ३ ॥
                सप्तर्षींश्चरतो व्योम्नि नक्षत्राणि क्रमेण तु ।
                कालचक्रगतिं दृष्ट्वा गर्गः प्राह युगागमम् ॥ ४ ॥
                
                [IAST: purā śakrasya cotpattau skandaḥ papraccha śaṅkaram |
                yugānāṃ caritaṃ brūhi lokānāṃ ca śubhāśubham || 1 ||
                tataḥ kṛtayugaṃ nāma prathamaṃ samapadyata |
                dharme catuṣpade tasmin satye tiṣṭhanti mānavāḥ || 2 ||
                tretāyāṃ tripado dharmo yajñadānatapaḥpriyaḥ |
                dvāpare dvipado dharmaḥ śāstrabhedāḥ pravartitāḥ || 3 ||
                saptarṣīṃścarato vyomni nakṣatrāṇi krameṇa tu |
                kālacakragatiṃ dṛṣṭvā gargaḥ prāha yugāgamam || 4 ||]
            """.trimIndent(),
            arthHindi = """
                महर्षि वृद्धगर्ग प्रणीत 'गर्गसंहिता' के अन्तर्गत 'युगपुराणम्' (११५ श्लोक) में भगवान् शंकर और सेनापति कार्तिकेय (स्कन्द) के संवाद रूप में चारों युगों के कालचक्र का वर्णन है:
                १. कृतयुग (Satya/Krita Yuga): प्रथम युग 'कृतयुग' में धर्म अपने चारों चरणों (सत्य, तप, शौच और दया) पर पूर्ण रूप से प्रतिष्ठित रहता है। मनुष्य दीर्घायु, रोगरहित, अहिंसक और सहज सत्यनिष्ठ होते हैं।
                २. त्रेता एवं द्वापर युग: त्रेतायुग में धर्म के तीन चरण शेष रहते हैं तथा यज्ञ, दान और तपस्या की प्रधानता होती है। द्वापरयुग में धर्म दो चरणों पर टिकता है, शास्त्रों की अनेक शाखाएँ हो जाती हैं तथा महाभारत युद्ध के पश्चात् युग-सन्धि का आरम्भ होता है।
                ३. सप्तर्षि चार एवं कालचक्र: आकाश में सप्तर्षि मण्डल प्रत्येक नक्षत्र में १००-१०० वर्ष विचरण करता हुआ (२७०० वर्षों के सप्तर्षि-चक्र में) युगों के उत्थान-पतन की सूचना देता है।
            """.trimIndent(),
            meaningEnglish = """
                Preserved as a historic chapter of the Vriddha Garga Samhita (115 verses in Anushtubh meter), the Yuga Purana opens with Karttikeya (Skanda) questioning Lord Shiva on the character of the four world ages (Yugas):
                1. Krita (Satya) Yuga: In the first golden age, Dharma stands firmly on all four pillars (truth, austerity, purity, and compassion); humanity is long-lived, free from deceit, and naturally meditative.
                2. Treta & Dvapara Yugas: In the Treta age, Dharma retains three quarters and Vedic sacrifices, charity, and discipline flourish; in the Dvapara age, Dharma stands on two quarters, philosophical schools multiply, and the great Bharata war marks the transition toward the Kali epoch.
                3. The Saptarshi Chronometer: Watching the Seven Sages (Saptarshis) traverse each of the 27 Nakshatras for a century apiece (the 2,700-year Saptarshi cycle), Maharshi Garga records the astronomical clock of the Yugas.
            """.trimIndent(),
            chartRuleKey = "YP_CHATURYUGA_DHARMA"
        ),
        CanonicalShastraVerseEntity(
            id = 2302L,
            granthaCode = "YUGA_PURANA",
            granthaOrder = 23,
            skandhaCode = "KALIYUGA_ITIHASA_KHANDA",
            chapterNumber = 2,
            verseReference = "Vriddha Garga Samhita • Yuga Purana • Shlokas 38–85",
            domainCategory = "KALI_YUGACHARITA_GRAHACHARA",
            titleSanskrit = "युगपुराणम् (मध्यभागः) — कलियुगप्रवृत्तिर्ग्रहसङ्गतिर्युगसन्धिफलं च",
            titleHindi = "युगपुराण (मध्यभाग) — कलियुग का स्वरूप, ग्रह-युति, राजकीय परिवर्तन एवं युग-सन्धि",
            titleEnglish = "Yuga Purana II (Shlokas 38–85): Characteristics of the Kali Age, Planetary Conjunctions & Historical Shifts",
            shlokaSanskrit = """
                ततः कलियुगे घोरे एकपादो भवेद्वृषः ।
                सत्यहीना नरास्तत्र लोभक्रोधवशानुगाः ॥ १ ॥
                चैत्रशुक्लप्रतिपदि सूर्याचन्द्रमसोर्युतौ ।
                मघासु सप्तर्षयस्तु तिष्ठन्ति कलिमादिशेत् ॥ २ ॥
                यदा सूर्यसुतो रौद्रो भौमेन सह सङ्गतः ।
                अनावृष्टिर्भयं घोरं राष्ट्रभङ्गश्च जायते ॥ ३ ॥
                दानमेकं कलौ प्रोक्तं सत्यं नामसङ्कीर्तनम् ।
                येन तरन्ति मनुजाः कलिदोषमसंशयम् ॥ ४ ॥
                
                [IAST: tataḥ kaliyuge ghore ekapādo bhavedvṛṣaḥ |
                satyahīnā narāstatra lobhakrodhavaśānugāḥ || 1 ||
                caitraśuklapratipadi sūryācandramasoryutau |
                maghāsu saptarṣayastu tiṣṭhanti kalimādiśet || 2 ||
                yadā sūryasuto raudro bhaumena saha saṅgataḥ |
                anāvṛṣṭirbhayaṃ ghoraṃ rāṣṭrabhaṅgaśca jāyate || 3 ||
                dānamekaṃ kalau proktaṃ satyaṃ nāmasaṅkīrtanam |
                yena taranti manujāḥ kalidoṣamasaṃśayam || 4 ||]
            """.trimIndent(),
            arthHindi = """
                'युगपुराणम्' के मध्यभाग (श्लोक ३८–८५) में कलियुग के ज्योतिषीय आरम्भ, ऐतिहासिक राजवंशों (मगध, उज्जयिनी, यवन-शक काल) और ग्रह-युतियों के प्रभाव का वर्णन है:
                १. कलियुग में धर्म का एक चरण: कलियुग में धर्म रूपी वृषभ केवल एक चरण (दान एवं दया) पर खड़ा रहता है। जब सप्तर्षि मघा नक्षत्र में स्थित थे और समस्त ग्रह मेष के प्रारम्भ में एकत्र हुए, तब कलियुग का आरम्भ हुआ।
                २. शनि-मंगल युति एवं संहिता फल: गर्ग मुनि कहते हैं कि जब-जब आकाश में शनि और मंगल की उग्र युति या समसप्तक दृष्टि होती है अथवा गुरु-शुक्र अस्त होते हैं, तब-तब जनपदों में सत्ता-परिवर्तन, अनावृष्टि और सामाजिक उथल-पुथल होती है।
                ३. कलियुग का सर्वोच्च धर्म: कृतयुग में जो फल सहस्र वर्षों के ध्यान से, त्रेता में यज्ञ से और द्वापर में परिचर्या से मिलता था, कलियुग में वही अक्षय पुण्य केवल अन्नदान, सत्यभाषण, परोपकार और भगवन्नाम-स्मरण से सहज प्राप्त हो जाता है।
            """.trimIndent(),
            meaningEnglish = """
                In the central section of the Yuga Purana (verses 38–85), Garga chronicles the astronomical epoch of the Kali Age, historical dynastic transitions across Pataliputra, Ujjayini, and Mathura, and planetary mundane triggers:
                1. Dharma on One Pillar in Kali: In the Kali Age, the Bull of Dharma stands upon a single leg (charity and compassion). Its astronomical epoch opened when the Seven Sages stood in Magha Nakshatra and the planets clustered at the head of Aries at Chaitra Shukla Pratipada.
                2. Mundane Saturn-Mars Conjunctions: Whenever Saturn and Mars conjoin or oppose in critical constellations while Jupiter and Venus are combust, kingdoms experience political upheaval and irregular rains.
                3. The Saving Grace of Kali: What required arduous meditation in Krita, grand sacrifices in Treta, and elaborate temple service in Dvapara is accomplished swiftly in Kali through charity (Dana), truthfulness, and remembrance of the Divine Name.
            """.trimIndent(),
            chartRuleKey = "YP_KALI_GRAHACHARA"
        ),
        CanonicalShastraVerseEntity(
            id = 2303L,
            granthaCode = "YUGA_PURANA",
            granthaOrder = 23,
            skandhaCode = "YUGANTA_PUNARUDAYA_KHANDA",
            chapterNumber = 3,
            verseReference = "Vriddha Garga Samhita • Yuga Purana • Shlokas 86–115",
            domainCategory = "TWELVE_REGIONS_RENEWAL",
            titleSanskrit = "युगपुराणम् (उत्तरभागः) — द्वादशमण्डलरक्षा धर्मपुनरुदयश्च",
            titleHindi = "युगपुराण (उत्तरभाग) — द्वादश पवित्र मण्डल, सज्जन-रक्षा एवं धर्म का पुनरुदय",
            titleEnglish = "Yuga Purana III (Shlokas 86–115): The Twelve Sacred Sanctuaries & the Dawn of Dharmic Renewal",
            shlokaSanskrit = """
                द्वादशैतानि राष्ट्राणि मण्डलानि युगे क्षये ।
                रक्षितानि सुरैः सद्भिर्धर्मशीलाश्रयाणि च ॥ १ ॥
                यदा सूर्यश्च चन्द्रश्च तथा तिष्यबृहस्पती ।
                एकराशौ समेष्यन्ति प्रपत्स्यति तदा कृतम् ॥ २ ॥
                कालेन पच्यते विश्वं कालो हि दुरतिक्रमः ।
                युगपुराणमाख्यातं गर्गेण मुनिपुङ्गवेन ॥ ३ ॥
                य इदं शृणुयान्नित्यं कालचक्रस्य निर्णयम् ।
                स सर्वपापनिर्मुक्तः प्राप्नोति परमां गतिम् ॥ ४ ॥
                
                [IAST: dvādaśaitāni rāṣṭrāṇi maṇḍalāni yuge kṣaye |
                rakṣitāni suraiḥ sadbhirdharmaśīlāśrayāṇi ca || 1 ||
                yadā sūryaśca candraśca tathā tiṣyabṛhaspatī |
                ekarāśau sameṣyanti prapatsyati tadā kṛtam || 2 ||
                kālena pacyate viśvaṃ kālo hi duratikramaḥ |
                yugapurāṇamākhyātaṃ gargeṇa munipuṅgavena || 3 ||
                ya idaṃ śṛṇuyānnityaṃ kālacakrasya nirṇayam |
                sa sarvapāpanirmuktaḥ prāpnoti paramāṃ gatim || 4 ||]
            """.trimIndent(),
            arthHindi = """
                'युगपुराणम्' के उत्तरभाग (श्लोक ८६–११५) में युग-सन्धि के समय सुरक्षित रहने वाले १२ धर्म-मण्डलों तथा नवीन कृतयुग के सूर्योदय का ज्योतिषीय सूत्र दिया गया है:
                १. द्वादश धर्म-मण्डल: युग-सन्धि के कठिन काल में भी जो १२ क्षेत्र व आश्रम सत्य, अहिंसा, अतिथि-सत्कार और स्वाध्याय में रत रहते हैं, देवता और कालचक्र स्वयं उनकी रक्षा करते हैं।
                २. पुष्य (तिष्य) में सूर्य-चन्द्र-गुरु का महायोग: जब सूर्य, चन्द्रमा और देवगुरु बृहस्पति एक साथ कर्क राशि के पुष्य (तिष्य) नक्षत्र में एकत्र होते हैं, तब अज्ञान का अन्धकार मिटता है और पुनः सत्य-प्रधान कृतयुग की चेतना का अभ्युदय होता है।
                ३. फलश्रुति: महर्षि गर्ग कहते हैं कि जो साधक कालचक्र और युगों की इस गति को समझकर धर्म में स्थिर रहता है, वह काल के भय से मुक्त होकर परम गति को प्राप्त करता है।
            """.trimIndent(),
            meaningEnglish = """
                In the closing verses of the Yuga Purana (86–115), Maharshi Garga describes the twelve protected sanctuaries of Dharma and the astronomical alignment heralding the return of the Golden Age:
                1. The Twelve Sanctuaries (Dvadasha Mandalas): Even during turbulent transitions of the Yuga, twelve regions and communities that uphold truth, non-violence, hospitality, and Vedic wisdom remain divinely sheltered.
                2. The Great Pushya Conjunction (Surya-Chandra-Brihaspati in Tishya): When the Sun, Moon, and Jupiter conjoin in the auspicious constellation of Pushya (Tishya) in Cancer, spiritual awakening dawns and the cycle of Krita consciousness is renewed.
                3. Phalashruti: Understanding the grand rhythm of the Kalachakra frees the seeker from anxiety and anchors daily life in timeless Dharma.
            """.trimIndent(),
            chartRuleKey = "YP_TISHYA_GURU_RENEWAL"
        ),

        // =====================================================================
        // 24. NIRNAYASINDHU (निर्णयसिन्धुः — कमलाकरभट्टः, १६१२ ई०: व्रत, महालय एवं श्राद्ध)
        // =====================================================================
        CanonicalShastraVerseEntity(
            id = 2401L,
            granthaCode = "NIRNAYASINDHU",
            granthaOrder = 24,
            skandhaCode = "PRATHAMA_PARICCHEDA_TITHI",
            chapterNumber = 1,
            verseReference = "Pariccheda I • तिथिवेध-व्याप्तिनिर्णयः • Shlokas 1–68",
            domainCategory = "TITHI_VEDHA_VYAPTI",
            titleSanskrit = "निर्णयसिन्धुः (प्रथमपरिच्छेदः) — तिथिवेधः पञ्चविधकालव्याप्तिः संवत्सरनिर्णयश्च",
            titleHindi = "निर्णयसिन्धु (प्रथम परिच्छेद) — तिथि-वेध, ५ काल-व्याप्तियाँ (अरुणोदय से निशीथ) एवं संवत्सर निर्णय",
            titleEnglish = "Nirnayasindhu I (Pariccheda 1): Tithi Vedha Rules & the Five Sacred Diurnal Windows (Vyapti)",
            shlokaSanskrit = """
                नत्वा रामं पितृंश्चैव कमलाकरशर्मणा ।
                धर्मशास्त्रार्थतत्त्वज्ञैर्निर्णयसिन्धुरुच्यते ॥ १ ॥
                तिथिर्द्विधा समपूणा खण्डा चेति प्रकीर्तिता ।
                अरुणोदयवेधश्च प्रातर्मध्याह्नयोस्तथा ॥ २ ॥
                सायाह्ने च प्रदोषे च निशीथे कर्मभेदतः ।
                यस्मिन् काले विहितं कर्म सा तिथिस्तत्र गृह्यते ॥ ३ ॥
                दैवे कर्मणि पूर्वाह्णः पित्र्ये चापराह्ण इष्यते ।
                प्रदोषव्यापिनी ग्राह्या शिवरात्रिव्रतादिषु ॥ ४ ॥
                
                [IAST: natvā rāmaṃ pitṛṃścaiva kamalākaraśarmaṇā |
                dharmaśāstrārthatattvajñairnirṇayasindhurucyate || 1 ||
                tithirdvidhā sampūrṇā khaṇḍā ceti prakīrtitā |
                aruṇodayavedhaśca prātarmadhyāhnayostathā || 2 ||
                sāyāhne ca pradoṣe ca niśīthe karmabhedataḥ |
                yasmin kāle vihitaṃ karma sā tithistatra gṛhyate || 3 ||
                daive karmaṇi pūrvāhṇaḥ pitrye cāparāhṇa iṣyate |
                pradoṣavyāpinī grāhyā śivarātrivratādiṣu || 4 ||]
            """.trimIndent(),
            arthHindi = """
                काशी के मूर्धन्य विद्वान् आचार्य कमलाकरभट्ट द्वारा १६१२ ई० में रचित 'निर्णयसिन्धुः' भारतीय पर्व, व्रत, महालय और श्राद्ध के तिथि-निर्णय का सर्वोच्च प्रमाण-ग्रन्थ है। इसके प्रथम परिच्छेद के मुख्य नियम हैं:
                १. दिन के ५ भाग (Panchadha Divasa-Vibhaga): सूर्योदय से सूर्यास्त तक के दिनमान (३० घटी) को ५ बराबर भागों (६-६ घटी) में बाँटा जाता है—(१) प्रातः (सूर्योदय से ६ घटी), (२) संगव (६ से १२ घटी), (३) मध्याह्न (१२ से १८ घटी), (४) अपराह्न (१८ से २४ घटी) और (५) सायाह्न (२४ से ३० घटी)। इसके अतिरिक्त सूर्योदय से ४ घटी पूर्व 'अरुणोदय', सूर्यास्त के बाद ६ घटी 'प्रदोष' तथा मध्यरात्रि की २ घटी 'निशीथ' कहलाती है।
                २. कर्मकाल-व्याप्ति का महान् सूत्र: जिस व्रत, पर्व या श्राद्ध का मुख्य कर्म जिस काल में विहित है, उस काल में विद्यमान रहने वाली तिथि ही ग्राह्य होती है—जैसे देवकर्म में पूर्वाह्ण/मध्याह्न, पितृकर्म (श्राद्ध) में अपराह्न, गणेश/चतुर्थी व शिवरात्रि में प्रदोष/निशीथ तथा एकादशी में अरुणोदय-शुद्धा तिथि।
            """.trimIndent(),
            meaningEnglish = """
                Composed in 1612 CE by Kamalakara Bhatta of Varanasi, the Nirnayasindhu ("Ocean of Decisions") is the definitive Dharmashastra-Jyotisha authority governing the determination of sacred dates (Tithis), Vratas, festivals, and ancestral rites:
                1. The Fivefold Division of Daytime (Pancha-Kala): The daytime arc from sunrise to sunset (30 ghatis) is divided into five 6-ghati segments: Pratah (0–6), Sangava (6–12), Madhyahna (12–18), Aparahna (18–24), and Sayahna (24–30), supplemented by Arunodaya (4 ghatis before sunrise), Pradosha (first 6 ghatis after sunset), and Nishitha (midnight window).
                2. The Golden Rule of Karma-Kala Vyapti: A Tithi must be selected on the civil day when it prevails during the specific ritual window prescribed for that observance—Purvahna/Madhyahna for Deva rites, Aparahna for Pitri/Shraddha rites, Pradosha/Nishitha for Shiva/Krishna observances, and Arunodaya purity for Ekadashi fasting.
            """.trimIndent(),
            chartRuleKey = "NS_TITHI_VYAPTI"
        ),
        CanonicalShastraVerseEntity(
            id = 2402L,
            granthaCode = "NIRNAYASINDHU",
            granthaOrder = 24,
            skandhaCode = "DVITIYA_PARICCHEDA_VRATA",
            chapterNumber = 2,
            verseReference = "Pariccheda II • संवत्सरव्रतपर्वनिर्णयः (एकादशी-नवरात्र-दीपावली) • Shlokas 1–112",
            domainCategory = "EKADASHI_NAVARATRI_PARVA",
            titleSanskrit = "निर्णयसिन्धुः (द्वितीयपरिच्छेदः) — एकादशीरामजन्माष्टमीनवरात्रदीपावलीनिर्णयः",
            titleHindi = "निर्णयसिन्धु (द्वितीय परिच्छेद) — एकादशी, रामनवमी, जन्माष्टमी, नवरात्र एवं दीपावली पर्व-निर्णय",
            titleEnglish = "Nirnayasindhu II (Pariccheda 2): Determining Ekadashi, Ramanavami, Janmashtami, Navaratri & Dipavali",
            shlokaSanskrit = """
                दशमीवेधसंयुक्ता वर्जनीया सदा बुधैः ।
                अरुणोदयवेधे तु द्वादशीं समुपोषयेत् ॥ १ ॥
                चैत्रे मासि नवम्यां तु मध्याह्ने रामजन्मभम् ।
                रोहिणीयुतनिशीथे तु कृष्णाष्टमी महाफला ॥ २ ॥
                आश्विने शुक्लपक्षे तु प्रतिपत्सुमङ्गलप्रदा ।
                अमावास्या प्रदोषे तु लक्ष्मीपूजा सुखप्रदा ॥ ३ ॥
                ग्रहणे संक्रमे चैव सूतके स्नानदानयोः ।
                पुण्यं कोटिगुणं प्रोक्तं कमलाकरसूरिणा ॥ ४ ॥
                
                [IAST: daśamīvedhasaṃyuktā varjanīyā sadā budhaiḥ |
                aruṇodayavedhe tu dvādaśīṃ samupoṣayet || 1 ||
                caitre māsi navamyāṃ tu madhyāhne rāmajanmabham |
                rohiṇīyutaniśīthe tu kṛṣṇāṣṭamī mahāphalā || 2 ||
                āśvine śuklapakṣe tu pratipatsumaṅgalapradā |
                amāvāsyā pradoṣe tu lakṣmīpūjā sukhapradā || 3 ||
                grahaṇe saṃkrame caiva sūtake snānadānayoḥ |
                puṇyaṃ koṭiguṇaṃ proktaṃ kamalākarasūriṇā || 4 ||]
            """.trimIndent(),
            arthHindi = """
                'निर्णयसिन्धुः' के द्वितीय परिच्छेद में वर्ष भर के समस्त व्रतों और महापर्वों का सूक्ष्म निर्णय किया गया है:
                १. एकादशी व्रत निर्णय: दशमी से विद्ध (अरुणोदय काल में दशमी स्पर्श वाली) एकादशी का उपवास सर्वथा त्याज्य है; दशमी-वेध होने पर अगले दिन द्वादशी-युक्त (शुद्धा) एकादशी का व्रत करना चाहिए और त्रयोदशी में हरिवासर व्यतीत कर पारण करना चाहिए।
                २. रामनवमी एवं श्रीकृष्ण जन्माष्टमी: चैत्र शुक्ल नवमी में मध्याह्न-व्यापिनी (पुनर्वसु नक्षत्र युक्त) तिथि रामनवमी के लिए तथा भाद्रपद कृष्ण अष्टमी में निशीथ-व्यापिनी (रोहिणी नक्षत्र युक्त) तिथि जन्माष्टमी के लिए सर्वश्रेष्ठ है।
                ३. शारदीय नवरात्र, विजयादशमी एवं दीपावली: आश्विन शुक्ल प्रतिपदा (अमावस्या-वेध रहित पूर्वाह्ण काल) में कलश-स्थापन, श्रवण नक्षत्र युक्त अपराह्न में विजयादशमी (सीमोल्लंघन) तथा कार्तिक अमावस्या के प्रदोष एवं निशीथ काल में महालक्ष्मी पूजन और दीपदान करना चाहिए।
            """.trimIndent(),
            meaningEnglish = """
                In Pariccheda II of the Nirnayasindhu, Kamalakara Bhatta establishes the exact astronomical rules for annual Vratas and festivals across the lunar months:
                1. Ekadashi Vrata Rule: An Ekadashi touched by Dashami during Arunodaya (4 ghatis before sunrise) is strictly avoided (Dashami-Viddha); the fast is shifted to the following day with Dvadashi, and Parana (breaking the fast) is performed after the first quarter of Dvadashi (Harivasara).
                2. Ramanavami & Janmashtami: Chaitra Shukla Navami prevailing at Madhyahna (midday, ideally with Punarvasu) governs Sri Rama Navami; Bhadrapada Krishna Ashtami prevailing at Nishitha (midnight, ideally with Rohini) governs Sri Krishna Janmashtami.
                3. Navaratri, Vijayadashami & Dipavali: Ashvina Shukla Pratipada during Purvahna (free of Amavasya vedha) governs Ghatasthapana; Dashami at Aparahna with Shravana star governs Vijayadashami; Kartika Amavasya spanning Pradosha and Nishitha governs Dipavali Lakshmi Puja.
            """.trimIndent(),
            chartRuleKey = "NS_EKADASHI_PARVA"
        ),
        CanonicalShastraVerseEntity(
            id = 2403L,
            granthaCode = "NIRNAYASINDHU",
            granthaOrder = 24,
            skandhaCode = "TRITIYA_PARICCHEDA_MAHALAYA",
            chapterNumber = 3,
            verseReference = "Pariccheda III • पितृपक्षमहालयापराह्णश्राद्धनिर्णयः • Shlokas 1–94",
            domainCategory = "MAHALAYA_SHRADDHA_KUTAPA",
            titleSanskrit = "निर्णयसिन्धुः (तृतीयपरिच्छेदः) — महालयश्राद्धपक्षः कुतपरौहिणमुहूर्तौ च",
            titleHindi = "निर्णयसिन्धु (तृतीय परिच्छेद) — सोलह श्राद्ध (महालय पक्ष), कुतप-रौहिण काल एवं एकोद्दिष्ट/पार्वण निर्णय",
            titleEnglish = "Nirnayasindhu III (Pariccheda 3): Mahalaya Pitri-Paksha, Kutapa/Rohina Windows & Shraddha Timing",
            shlokaSanskrit = """
                भाद्रपदे कृष्णपक्षे प्रतिपत्प्रभृतिक्रमात् ।
                अमावास्यान्तं पित्र्यं महालय उदाहृतः ॥ १ ॥
                कन्यागते सवितरि पितरः यान्ति वै सुतान् ।
                अपराह्णव्यापिनी या सा तिथिः श्राद्धकर्मणि ॥ २ ॥
                अष्टमो दिवसो भागः कुतपः परिकीर्तितः ।
                तत्र दत्तं पितृभ्यस्तु अक्षय्यं भवति ध्रुवम् ॥ ३ ॥
                मघायां भरणीचैव व्यतीपाते गजच्छाये ।
                श्राद्धं कृतं तु तत्सर्वं गयाश्राद्धसमं फलम् ॥ ४ ॥
                
                [IAST: bhādrapade kṛṣṇapakṣe pratipatprabhṛtikramāt |
                amāvāsyāntaṃ pitryaṃ mahālaya udāhṛtaḥ || 1 ||
                kanyāgate savitari pitaraḥ yānti vai sutān |
                aparāhṇavyāpinī yā sā tithiḥ śrāddhakarmaṇi || 2 ||
                aṣṭamo divaso bhāgaḥ kutapaḥ parikīrtitaḥ |
                tatra dattaṃ pitṛbhyastu akṣayyaṃ bhavati dhruvam || 3 ||
                maghāyāṃ bharaṇīcaiva vyatīpāte gajacchāye |
                śrāddhaṃ kṛtaṃ tu tatsarvaṃ gayāśrāddhasamaṃ phalam || 4 ||]
            """.trimIndent(),
            arthHindi = """
                'निर्णयसिन्धुः' के तृतीय परिच्छेद (उत्तरार्ध) में महालय (पितृपक्ष) और वार्षिक श्राद्ध के सूक्ष्म नियम निर्धारित किए गए हैं:
                १. महालय पितृपक्ष एवं कन्यागत सूर्य: आश्विन (अमान्त भाद्रपद) कृष्ण प्रतिपदा से सर्वपितृ अमावस्या तक के १६ दिन 'महालय पक्ष' कहलाते हैं। सूर्य के कन्या राशि में रहने पर पितर अपने वंशजों से तर्पण व अन्न-जल की अपेक्षा रखते हैं।
                २. अपराह्न एवं कुतप मुहूर्त का नियम: श्राद्ध के लिए वह तिथि ली जाती है जो दिन के चौथे भाग 'अपराह्न' (सूर्योदय से १८ से २४ घटी के बीच) में विद्यमान हो। दिन के १५ मुहूर्तों में से ८वाँ मुहूर्त 'कुतप काल' और ९वाँ 'रौहिण काल' कहलाता है—इसमें काले तिल, कुश और श्रद्धा से किया गया तर्पण व पिण्डदान अक्षय फल देता है।
                ३. मघा, भरणी एवं गजच्छाया योग: पितृपक्ष में भरणी नक्षत्र, मघा नक्षत्र (त्रयोदशी) और गजच्छाया योग में किया गया श्राद्ध गया-तीर्थ में किए गए श्राद्ध के समान कोटिगुणा फलदायी होता है।
            """.trimIndent(),
            meaningEnglish = """
                In Pariccheda III of the Nirnayasindhu, Kamalakara Bhatta codifies the laws of Mahalaya (Pitri-Paksha) and annual Shraddha ceremonies:
                1. The Sixteen Days of Mahalaya: From Pratipada through Amavasya of the dark fortnight leading into Ashvina (while the Sun transits Virgo/Kanya), ancestors visit their descendants to receive Tarpana and offerings.
                2. The Aparahna & Kutapa Rule: For any Shraddha (Parvana or Ekoddishta), the Tithi that covers the Aparahna window (the 4th fifth of the daytime, ghatis 18 to 24 after sunrise) is mandatory. Within midday-to-afternoon, the 8th Muhurta of the day is the sacred Kutapa Kala and the 9th is Rohina—offerings with black sesame (Tila) and Kusha grass during Kutapa grant inexhaustible ancestral blessings.
                3. Bharani, Magha & Gajacchaya Yoga: Performing Shraddha under Bharani, Magha-Trayodashi, or Gajacchaya Yoga during Mahalaya equals the merit of performing Shraddha at Gaya.
            """.trimIndent(),
            chartRuleKey = "NS_MAHALAYA_SHRADDHA"
        ),
        CanonicalShastraVerseEntity(
            id = 2404L,
            granthaCode = "NIRNAYASINDHU",
            granthaOrder = 24,
            skandhaCode = "TRITIYA_PARICCHEDA_SAMSKARA",
            chapterNumber = 4,
            verseReference = "Pariccheda III (Purvardha) • संस्कार-अधिमास-धर्मनिर्णयः • Shlokas 1–76",
            domainCategory = "ADHIMASA_SAMSKARA_SHUDDHI",
            titleSanskrit = "निर्णयसिन्धुः — मलमासगुरुशुक्रास्तनिर्णयः षोडशसंस्कारकालशुद्धिश्च",
            titleHindi = "निर्णयसिन्धु — अधिकमास (पुरुषोत्तम मास), गुरु-शुक्रास्त एवं षोडश संस्कार काल-शुद्धि",
            titleEnglish = "Nirnayasindhu IV: Intercalary Months (Adhikamasa), Heliacal Combustions & Samskara Purity",
            shlokaSanskrit = """
                असंक्रान्तिमासोऽधिमासः प्रकीर्तितः ।
                तत्र काम्यानि कर्माणि वर्जयेन्मतिमान्नरः ॥ १ ॥
                गुरौ शुक्रे च मूढे तु बाल्ये वृद्धत्व एव च ।
                विवाहादिशुभारम्भो न कार्यः सुखमिच्छता ॥ २ ॥
                नित्यं नैमित्तिकं कर्म जपदानार्चनादिकम् ।
                मलमासेऽपि कर्तव्यं पुरुषोत्तमप्रीतये ॥ ३ ॥
                देशाचारं कुलाचारं शास्त्रदृष्ट्या विचारयेत् ।
                सन्देहे निर्णयसिन्धुः प्रमाणं धर्मनिर्णये ॥ ४ ॥
                
                [IAST: asaṃkrāntimāso'dhimāsaḥ prakīrtitaḥ |
                tatra kāmyāni karmāṇi varjayenmatimānnaraḥ || 1 ||
                gurau śukre ca mūḍhe tu bālye vṛddhatva eva ca |
                vivāhādiśubhārambho na kāryaḥ sukhamicchatā || 2 ||
                nityaṃ naimittikaṃ karma japadānārcanādikam |
                malamāse'pi kartavyaṃ puruṣottamaprītaye || 3 ||
                deśācāraṃ kulācāraṃ शास्त्रदृष्ट्या vicārayet |
                sandehe nirṇayasindhuḥ pramāṇaṃ dharmanirṇaye || 4 ||]
            """.trimIndent(),
            arthHindi = """
                'निर्णयसिन्धुः' के संस्कार एवं काल-शुद्धि प्रकरण में अधिकमास, क्षयमास और गुरु-शुक्रास्त के धर्मशास्त्रीय नियम स्पष्ट किए गए हैं:
                १. अधिकमास (मलमास / पुरुषोत्तम मास): जिस चान्द्र मास में कोई सूर्य-संक्रान्ति नहीं होती, वह 'अधिकमास' कहलाता है। इसमें विवाह, गृहारम्भ, गृहप्रवेश, उपनयन और देव-प्रतिष्ठा जैसे काम्य (नूतन) शुभ कर्म वर्जित हैं; किन्तु नित्य-नैमित्तिक पूजन, भागवत-श्रवण, जप, तीर्थस्नान और दीपदान कोटिगुणा फल देते हैं।
                २. गुरु-शुक्र अस्त (Maudhya), बाल्य एवं वृद्धत्व: गुरु और शुक्र के सूर्यास्त/सूर्योदय के समीप अस्त होने, उदित होने के बाद कुछ दिन 'बाल्य' और अस्त से पूर्व कुछ दिन 'वृद्धत्व' अवस्था में रहने पर विवाह व प्रतिष्ठा आदि संस्कार नहीं किए जाते।
            """.trimIndent(),
            meaningEnglish = """
                In the Samskara and Kala-Shuddhi chapters of Pariccheda III, Kamalakara Bhatta resolves questions on intercalary months (Adhikamasa) and planetary combustions:
                1. Adhikamasa (Purushottama Masa): A lunar month containing no solar ingress (Asankranti-Masa) is an intercalary month. First-time elective rites (Kamya Karmas such as marriage, Upanayana, housewarming, and temple consecration) are suspended, whereas Nitya/Naimittika duties, Japa, charity, and Purushottama devotion yield manifold merit.
                2. Jupiter & Venus Combustion (Maudhya), Balya & Vriddhatva: During the heliacal combustion of Jupiter or Venus, as well as the days of planetary infancy (Balya right after heliacal rise) and senescence (Vriddhatva right before setting), marriage and major initiations are deferred.
            """.trimIndent(),
            chartRuleKey = "NS_SAMSKARA_SHUDDHI"
        ),

        // =====================================================================
        // 25. DEVA KERALAM / CHANDRAKALA NADI (देवकेरलम् — चन्द्रकलानाडी: अच्युतः)
        // =====================================================================
        CanonicalShastraVerseEntity(
            id = 2501L,
            granthaCode = "DEVA_KERALAM",
            granthaOrder = 25,
            skandhaCode = "NADI_AMSHA_SIDDHANTA",
            chapterNumber = 1,
            verseReference = "Prathama Khanda • १५० नाड्यंश-विभागः • Shlokas 1–52",
            domainCategory = "NADI_150_AMSHA_SYSTEM",
            titleSanskrit = "देवकेरलम् (चन्द्रकलानाडी) — पञ्चाशदधिकशतनाड्यंशाः चरस्थिरद्विस्वभावक्रमश्च",
            titleHindi = "देवकेरलम् (चन्द्रकला नाडी) — १५० नाड्यंश विभाग (१२ कला) एवं चर-स्थिर-द्विस्वभाव क्रम",
            titleEnglish = "Deva Keralam I: The 150 Nadi-Amshas (12' Arc Divisions) & Chara-Sthira-Dvisvabhava Sequence",
            shlokaSanskrit = """
                प्रणम्य केरलाधीशाच्युतेन मुनिभाषिताम् ।
                चन्द्रकलामिमां नाडीं वक्ष्ये लोकहितैषिणीम् ॥ १ ॥
                एकैकस्मिन् भवेद्राशौ नाड्यंशाः शतपञ्चकम् ।
                सार्धं वै द्वादशकलामानमेकस्य कीर्तितम् ॥ २ ॥
                चरे ह्याद्यक्रमो ज्ञेयः स्थिरे व्युत्क्रम उच्यते ।
                द्विस्वभावे मध्यभागाद् गणयेन्नाडिकाविदः ॥ ३ ॥
                वसुधा वैष्णवी ब्राह्मी काلاكूट्यादिसंज्ञकाः ।
                जन्मकालोदिते नाड्यंशे भाग्यं सूक्ष्मं विनिर्दिशेत् ॥ ४ ॥
                
                [IAST: praṇamya keralādhīśācyutena munibhāṣitām |
                candrakalāmimāṃ nāḍīṃ vakṣye lokahitaiṣiṇīm || 1 ||
                ekaikasmin bhavedrāśau nāḍyaṃśāḥ śatapañcakam |
                sārdhaṃ vai dvādaśakalāmānamekasya kīrtitam || 2 ||
                care hyādyakramo jñeyaḥ sthire vyutkrama ucyate |
                dvisvabhāve madhyabhāgād gaṇayennāḍikāvidaḥ || 3 ||
                vasudhā vaiṣṇavī brāhmī kālakūṭyādisaṃjñakāḥ |
                janmakālodite nāḍyaṃśe bhāgyaṃ sūkṣmaṃ vinirdiśet || 4 ||]
            """.trimIndent(),
            arthHindi = """
                केरलीय आचार्य अच्युत द्वारा संकलित 'देवकेरलम्' (प्रसिद्ध नाम 'चन्द्रकला नाडी', ८०००+ श्लोक) नाडी-ज्योतिष का सर्वोच्च ग्रन्थ है। इसके प्रथम खण्ड में १५० नाड्यंशों का गणितीय रहस्य दिया गया है:
                १. १५० नाड्यंश (150 Nadi-Amshas per Sign): ३०° (१८०० कला) की एक राशि को १५० सूक्ष्म भागों में बाँटा जाता है, जिससे प्रत्येक 'नाड्यंश' का मान केवल १२ कला (0°12' arc, अर्थात् लगभग ४८ सेकण्ड का उदयकाल) होता है। इसी कारण जुड़वाँ बच्चों के भाग्य का अन्तर नाड्यंश से स्पष्ट हो जाता है।
                २. चर, स्थिर और द्विस्वभाव गणना क्रम:
                   - चर राशियों (मेष, कर्क, तुला, मकर) में १ से १५० तक सीधा (Direct) क्रम चलता है (वसुधा से लेकर कालकूट/चम्पका आदि तक)।
                   - स्थिर राशियों (वृषभ, सिंह, वृश्चिक, कुम्भ) में १५० से १ तक उल्टा (Reverse) क्रम चलता है।
                   - द्विस्वभाव राशियों (मिथुन, कन्या, धनु, मीन) में मध्य (७६वाँ नाड्यंश) से गणना प्रारम्भ होती है।
            """.trimIndent(),
            meaningEnglish = """
                Compiled by Acharya Achyuta of Kerala, Deva Keralam (celebrated as the Chandrakala Nadi) is the premier Sanskrit treatise of the Nadi tradition. Its opening section establishes the 150 Nadi-Amsha framework:
                1. The 150 Nadi-Amshas (0°12' Arc Each): Every 30° zodiacal sign (1,800 arc-minutes) is divided into 150 equal Nadi-Amshas of 12 arc-minutes (0°12') each—roughly 48 seconds of rising time—explaining why even twins born a minute apart follow distinct life trajectories.
                2. Modality-Based Ordering (Chara, Sthira, Dvisvabhava):
                   - In Movable signs (Aries, Cancer, Libra, Capricorn), the 150 named Nadi-Amshas (beginning with Vasudha, Vaishnavi, Brahmi...) run in direct order from 1 to 150.
                   - In Fixed signs (Taurus, Leo, Scorpio, Aquarius), they run in reverse order from 150 down to 1.
                   - In Dual signs (Gemini, Virgo, Sagittarius, Pisces), the sequence starts from the midpoint (76th Nadi-Amsha).
            """.trimIndent(),
            chartRuleKey = "DK_NADI_150_AMSHA"
        ),
        CanonicalShastraVerseEntity(
            id = 2502L,
            granthaCode = "DEVA_KERALAM",
            granthaOrder = 25,
            skandhaCode = "LAGNA_BHAVA_NADI_KHANDA",
            chapterNumber = 2,
            verseReference = "Selections • द्वादशलग्न-भावस्फुटनाडीसूत्रम् • Shlokas 1–88",
            domainCategory = "LAGNA_KARAKA_BHAVA_NADI",
            titleSanskrit = "देवकेरलम् — द्वादशलग्ननाडीफलं भावेशकारकसंयोगसूत्रं च",
            titleHindi = "देवकेरलम् (चयनित सूत्र) — द्वादश लग्न नाडी-फल, भावेश-कारक युति एवं सूक्ष्म भाग्य-निर्णय",
            titleEnglish = "Deva Keralam II (Selections): Nadi Rules Across the 12 Ascendants & Bhavesha-Karaka Synthesis",
            shlokaSanskrit = """
                मेषादिद्वादशलग्ने नाड्यंशे शुभसंयुते ।
                लग्नेशे केन्द्रकोणस्थे राजयोगो महान् भवेत् ॥ १ ॥
                धनेशो लाभराशिस्थो लाभेशो धनराशिगः ।
                गुरुदृष्टो महानाड्यां कोटिश्रीमान् भवेन्नरः ॥ २ ॥
                भाग्येशे कर्मराशिस्थे कर्मेशे भाग्यसंस्थिते ।
                स्वोच्चमित्रांशगे नाड्यां कीर्तिमान् राजवल्लभः ॥ ३ ॥
                शुद्रे सप्तमनाड्यंशे सौम्यदृष्टे सुभार्यकः ।
                पञ्चमेशे गुरुयुते सुपुत्रो वंशवर्धनः ॥ ४ ॥
                
                [IAST: meṣādidvādaśalagne nāḍyaṃśe śubhasaṃyute |
                lagneśe kendrakoṇasthe rājayogo mahān bhavet || 1 ||
                dhaneśo lābharāśistho lābheśo dhanarāśigaḥ |
                gurudṛṣṭo mahānāḍyāṃ koṭiśrīmān bhavennaraḥ || 2 ||
                bhāgyeśe karmarāśisthe karmeśe bhāgyasaṃsthite |
                svoccamitrāṃśage nāḍyāṃ kīrtimān rājavallabhaḥ || 3 ||
                śukre saptamanāḍyaṃśe saumyadṛṣṭe subhāryakaḥ |
                pañcameśe guruyute suputro vaṃśavardhanaḥ || 4 ||]
            """.trimIndent(),
            arthHindi = """
                'देवकेरलम्' के चयनित लग्न एवं भाव-नाडी सूत्रों में भावेश, कारक और नवांश/नाड्यंश के समन्वय से फल-कथन के अचूक नियम दिए गए हैं:
                १. लग्न-नाड्यंश एवं केन्द्र-त्रिकोण राजयोग: जब जन्म-नाड्यंश शुभ संज्ञक (जैसे वसुधा, वैष्णवी, कमला, सुधा, पंकजा आदि) हो और लग्नेश केन्द्र या त्रिकोण में उच्च नवांश में हो, तो जातक अपने कुल को आलोकित करने वाला राजयोगी होता है।
                २. धनेश-लाभेश परिवर्तन (Mahalakshmi Nadi Yoga): द्वितीयेश एकादश में और एकादशेश द्वितीय में हो अथवा दोनों पर बृहस्पति की दृष्टि हो, तो नाडी-सिद्धान्तानुसार जातक विपुल सम्पत्ति व कोष का स्वामी होता है।
                ३. धर्म-कर्माधिपति एवं नवांश सूत्र: देवकेरलम् का विशेष नियम है कि राशि कुण्डली (D-1) के ग्रह जिस नवांश (D-9) में बैठते हैं, उस नवांश की राशि को राशि-कुण्डली पर आरोपित (Rasi-Tulya-Navamsa) करके भी फल देखा जाता है—नवमेश और दशमेश का राशि या नवांश में सम्बन्ध जातक को उच्च सत्ता एवं कीर्ति प्रदान करता है।
            """.trimIndent(),
            meaningEnglish = """
                In the selected Lagna and Bhava Nadi verses of Deva Keralam, Acharya Achyuta demonstrates how Nadi-Amsha, Rasi-Tulya-Navamsa (projecting D-9 placements onto the D-1 wheel), and house lords combine:
                1. Auspicious Nadi-Amsha & Lagna Lord: When birth occurs in a benefic Nadi-Amsha (such as Vasudha, Vaishnavi, Kamala, or Sudha) and the Ascendant lord occupies a Kendra/Trikona in a friendly or exalted Navamsa, the native rises to high distinction.
                2. Dhana-Labha Nadi Exchange: Parivartana or mutual aspect between the 2nd and 11th lords aspected by Jupiter in D-1 or Rasi-Tulya-Navamsa generates immense wealth.
                3. Rasi-Tulya-Navamsa (D-9 Projected on D-1): A signature rule of Deva Keralam is evaluating a planet's Navamsa sign directly as a house from the natal Lagna—when the 9th and 10th lords connect across Rasi and Navamsa, royal authority manifests.
            """.trimIndent(),
            chartRuleKey = "DK_RASI_TULYA_NAVAMSA"
        ),
        CanonicalShastraVerseEntity(
            id = 2503L,
            granthaCode = "DEVA_KERALAM",
            granthaOrder = 25,
            skandhaCode = "GOCHARA_DASHA_NADI_KHANDA",
            chapterNumber = 3,
            verseReference = "Selections • दशा-गोचरनाडीसमन्वयसूत्रम् • Shlokas 1–74",
            domainCategory = "DASHA_GOCHARA_NADI_LOCK",
            titleSanskrit = "देवकेरलम् — दशाभुक्तिगोचरसन्धानं गुरुशनिराहुभ्रमणफलं च",
            titleHindi = "देवकेरलम् (चयनित सूत्र) — दशा-भुक्ति और गुरु-शनि-राहु के गोचर का सूक्ष्म काल-निर्णय",
            titleEnglish = "Deva Keralam III (Selections): Precision Timing via Dasha-Bhukti & Jupiter-Saturn-Rahu Transits",
            shlokaSanskrit = """
                दशानाथस्य राश्यंशे त्रिकोणे वा यदा गुरुः ।
                गोचरेण समायाति तदा भाग्यं प्रवर्तते ॥ १ ॥
                भुक्तिनाथत्रिकोणे वा तत्सप्तमगते गुरौ ।
                विवाहः पुत्रलाभश्च राज्यप्राप्तिर्न संशयः ॥ २ ॥
                दशानाथात्त्रिकोणस्थे मन्दे वा राहुकेतुषु ।
                स्थानभेदं प्रवासं वा देहपीडां विनिर्दिशेत् ॥ ३ ॥
                सूर्ये तद्राशिसंप्राप्ते मासं चापि विनिर्दिशेत् ।
                चन्द्रे तन्नक्षत्रगते दिनं प्राहुर्मनीषिणः ॥ ४ ॥
                
                [IAST: daśānāthasya rāśyaṃśe trikoṇe vā yadā guruḥ |
                gocareṇa samāyāti tadā bhāgyaṃ pravartate || 1 ||
                bhuktināthatrikoṇe vā tatsaptamagate gurau |
                vivāhaḥ putralābhaśca rājyaprāptirna saṃśayaḥ || 2 ||
                daśānāthāttrikoṇasthe mande vā rāhuketuṣu |
                sthānabhedaṃ pravāsaṃ vā dehapīḍāṃ vinirdiśet || 3 ||
                sūrye tadrāśisaṃprāpte māsaṃ cāpi vinirdiśet |
                candre tannakṣatragate dinaṃ prāhurmanīṣiṇaḥ || 4 ||]
            """.trimIndent(),
            arthHindi = """
                'देवकेरलम्' का सबसे प्रसिद्ध एवं व्यावहारिक अंश इसका 'दशा-भुक्ति-गोचर सन्धान' (Timing of Events by Dasha + Transit Lock) है:
                १. गुरु का त्रिकोण गोचर (Jupiter's Trinal Transit Trigger): किसी भी महादशा या अन्तर्दशा का शुभ फल ठीक उस वर्ष घटित होता है जब गोचर का बृहस्पति महादशानाथ अथवा भुक्तिनाथ की जन्म-राशि (D-1), नवांश-राशि (D-9) या उनके त्रिकोण (१, ५, ९) अथवा सप्तम में प्रवेश करता है।
                २. शनि एवं राहु-केतु का गोचर: जब गोचर का शनि या राहु-केतु दशानाथ/लग्नेश/अष्टमेश के त्रिकोण या युति में आता है, तब स्थान-परिवर्तन, प्रवास, कार्य-बदलाव या स्वास्थ्य-सावधानी का समय होता है।
                ३. मास एवं दिन का निर्धारण (Pinpointing Month & Day): गुरु से वर्ष, गोचर के सूर्य के उस राशि/त्रिकोण में आने से 'मास' और चन्द्रमा के उस नक्षत्र में आने से घटना का सटीक 'दिन' निर्धारित होता है।
            """.trimIndent(),
            meaningEnglish = """
                Deva Keralam is renowned for its crystal-clear synthesis of Vimshottari Dasha-Bhukti with planetary transits (Gochara) to pinpoint the exact year, month, and day of life events:
                1. Jupiter's Rasi/Navamsa Trine Rule (Year Trigger): Promised auspicious events (marriage, childbirth, career elevation) in a Dasha or Bhukti materialize when transiting Jupiter enters the natal Rasi sign, the Navamsa sign, or the 5th/9th/7th therefrom of the Dasha/Bhukti lord.
                2. Saturn & Rahu-Ketu Transit Rule: When transiting Saturn or Rahu-Ketu passes over or trines the Dasha lord, 8th lord, or Ascendant, relocation, intense workload, or karmic restructuring occurs.
                3. Sun & Moon Micro-Timing (Month & Day): While Jupiter fixes the year, the transiting Sun entering that sign/trine fixes the month, and the transiting Moon reaching the corresponding Nakshatra fixes the day.
            """.trimIndent(),
            chartRuleKey = "DK_DASHA_GOCHARA_LOCK"
        ),
        CanonicalShastraVerseEntity(
            id = 2504L,
            granthaCode = "DEVA_KERALAM",
            granthaOrder = 25,
            skandhaCode = "YOGA_PARIHARA_NADI_KHANDA",
            chapterNumber = 4,
            verseReference = "Selections • नाडीयोग-पूर्वजन्म-शान्तिसूत्रम् • Shlokas 1–64",
            domainCategory = "NADI_YOGA_SHANTI",
            titleSanskrit = "देवकेरलम् — सप्तविंशतियोगनाडीफलं कुलदैवतशान्तिविधानं च",
            titleHindi = "देवकेरलम् (चयनित सूत्र) — विशिष्ट नाडी-योग, कुलदेवता कृपा एवं दशा-सन्धि शान्ति",
            titleEnglish = "Deva Keralam IV (Selections): Special Nadi Yogas, Lineage Deity Grace & Dasha-Sandhi Remedies",
            shlokaSanskrit = """
                गुरुशुक्रबुधैर्लग्ने दृष्टे वा केन्द्रसंस्थिते ।
                अनेकशास्त्रतत्त्वज्ञो धर्मात्मा कीर्तिभाग्भवेत् ॥ १ ॥
                राहुकेत्वन्तरे पापे दशासन्धौ विशेषतः ।
                मृत्युञ्जयजपं कुर्याद्दुर्गासूक्तं च पाठयेत् ॥ २ ॥
                कुलदैवतपूजां च ब्राह्मणभोजनं तथा ।
                कृत्वा नाडीगतान् दोषान् शमयेदच्युतोदितम् ॥ ३ ॥
                
                [IAST: guruśukrabudhairlagne dṛṣṭe vā kendrasaṃsthite |
                anekaśāstratattvajño dharmātmā kīrtibhāgbhavet || 1 ||
                rāuketvantare pāpe daśāsandhau viśeṣataḥ |
                mṛtyuñjayajapaṃ kuryāddurgāsūktaṃ ca pāṭhayet || 2 ||
                kuladaivatapūjāṃ ca brāhmaṇabhojanaṃ tathā |
                kṛtvā nāḍīgatān doṣān śamayedacyutoditam || 3 ||]
            """.trimIndent(),
            arthHindi = """
                'देवकेरलम्' के चतुर्थ चयनित खण्ड में विशिष्ट नाडी-योगों और दशा-सन्धि (दो महादशाओं के सन्धिकाल) के उपायों का वर्णन है:
                १. सरस्वती-लक्ष्मी नाडी योग: यदि लग्न या चन्द्रमा पर गुरु, शुक्र और बुध का प्रभाव हो, तो जातक अनेक शास्त्रों का मर्मज्ञ, वाग्मी, धर्मात्मा और समाज में पूजित होता है।
                २. दशा-सन्धि एवं राहु-केतु अन्तर्दशा शान्ति: अच्युताचार्य कहते हैं कि दो महादशाओं की सन्धि (विशेषतः सूर्य-मंगल, चन्द्र-मंगल या शुक्र-सूर्य सन्धि) तथा राहु-केतु की अन्तर्दशा में कुलदेवता का पूजन, महामृत्युंजय जप, दुर्गासूक्त पाठ और अन्नदान करने से समस्त अरिष्ट कट जाते हैं।
            """.trimIndent(),
            meaningEnglish = """
                In the fourth selection from Deva Keralam, Acharya Achyuta outlines special Nadi combinations and remedial prescriptions for Dasha-Sandhi (junctions between planetary periods):
                1. Saraswati-Lakshmi Nadi Yoga: When Jupiter, Venus, and Mercury aspect the Ascendant or occupy Kendras, the native attains mastery of sacred sciences, eloquence, and lasting renown.
                2. Dasha-Sandhi & Nodal Sub-Period Protection: During transitions between Mahadashas (Dasha-Sandhi) or challenging sub-periods of Rahu and Ketu, honoring the family deity (Kula-Daivata), reciting the Mahamrityunjaya Mantra and Durga Sukta, and offering food charity turn potential crises into spiritual breakthroughs.
            """.trimIndent(),
            chartRuleKey = "DK_NADI_YOGA_SHANTI"
        ),

        // =====================================================================
        // 26. RATNA JYOTISHA SANGRAHA (रत्नज्योतिषसंग्रहः — पञ्चग्रन्थसारः: ५ ग्रन्थों से रत्न-ज्योतिष)
        // =====================================================================
        CanonicalShastraVerseEntity(
            id = 2601L,
            granthaCode = "RATNA_JYOTISHA_SANGRAHA",
            granthaOrder = 26,
            skandhaCode = "NAVARATNA_GRAHA_KHANDA",
            chapterNumber = 1,
            verseReference = "Sangraha I (Jataka Parijata 2.21 & Brihat Samhita 80) • नवरत्न-नवग्रहसम्बन्धः",
            domainCategory = "NAVARATNA_GRAHA_CORRESPONDENCE",
            titleSanskrit = "रत्नज्योतिषसंग्रहः (१) — सूर्यादिनवग्रहाणां माणिक्यादिनवरत्नव्यवस्था",
            titleHindi = "रत्नज्योतिष संग्रह (१) — जातकपारिजात एवं बृहत्संहिता से नवग्रह और नवरत्नों का शास्त्रीय विधान",
            titleEnglish = "Ratna Jyotisha Sangraha I: The Nine Planetary Gemstones (Navaratna) from Jataka Parijata & Brihat Samhita",
            shlokaSanskrit = """
                माणिक्यं तरणेः सुजात्यममलं मुक्ताफलं शीतगोः
                माहेयस्य च विद्रुमं मरकतं सौम्यस्य गारुत्मतम् ।
                देवेज्यस्य च पुष्परागमुसुराचार्यस्य वज्रं शनेः
                नीलं निर्मलमन्ययोश्च गदिते गोमेदवैदूर्यके ॥ १ ॥
                रत्नेन शुभजातेन धृतेन विधिवन्नृणाम् ।
                ग्रहाः प्रसादमभ्येत्य ददत्यायुः श्रियं यशः ॥ २ ॥
                
                [IAST: māṇikyaṃ taraṇeḥ sujātyamamalaṃ muktāphalaṃ śītagoḥ
                māheyasya ca vidrumaṃ marakataṃ saumyasya gārutmatam |
                devejyasya ca puṣparāgamasurācāryasya vajraṃ śaneḥ
                nīlaṃ nirmalamanyayośca gadite gomedavaidūryake || 1 ||
                ratnena śubhajātena dhṛtena vidhivannṛṇām |
                grahāḥ prasādamabhyetya dadatyāyuḥ śriyaṃ yaśaḥ || 2 ||]
            """.trimIndent(),
            arthHindi = """
                'रत्नज्योतिषसंग्रहः' में पाँच प्रामाणिक ग्रन्थों—(१) जातकपारिजात, (२) वराहमिहिर की बृहत्संहिता (रत्नपरीक्षाध्याय ८०–८३), (३) गरुडपुराण (अध्याय ६८–८०), (४) रसजलनिधि और (५) भावप्रकाश—से रत्न-ज्योतिष के मूल श्लोक संकलित हैं। प्रथम खण्ड में नवग्रहों के नवरत्न कहे गए हैं:
                १. सूर्य (Sun): उत्तम जाति का निर्मल माणिक्य (Ruby / Padmaraga)।
                २. चन्द्रमा (Moon): चन्द्र-कान्ति सम उज्ज्वल मुक्ता / मोती (Natural Pearl)।
                ३. मंगल (Mars): सिन्दूर-वर्ण विद्रुम / मूँगा (Red Coral)।
                ४. बुध (Mercury): मयूर-कण्ठ सम हरित मरकत / पन्ना (Emerald / Garutmata)।
                ५. बृहस्पति (Jupiter): स्वर्ण-पीत आभायुक्त पुष्पराग / पुखराज (Yellow Sapphire)।
                ६. शुक्र (Venus): षट्कोण दीप्तिमान् वज्र / हीरा (Diamond)।
                ७. शनि (Saturn): इन्द्रनील / नीलम (Blue Sapphire)।
                ८. राहु एवं केतु (Rahu & Ketu): राहु के लिए गोमेद (Hessonite) और केतु के लिए वैदूर्य / लहसुनिया (Chrysoberyl Cat's Eye)।
            """.trimIndent(),
            meaningEnglish = """
                Ratna Jyotisha Sangraha compiles the authoritative Sanskrit verses on astrological gemology from five classical texts—Jataka Parijata (2.21), Varahamihira's Brihat Samhita (Ch. 80–83), Garuda Purana (Ch. 68–80), Rasa Jala Nidhi, and Bhavaprakasha. Chapter 1 establishes the canonical Navaratna correspondence:
                1. Sun (Surya): Pure, well-formed Manikya (Ruby).
                2. Moon (Chandra): Lustrous, unblemished Mukta (Natural Pearl).
                3. Mars (Mangala): Deep vermilion Vidruma / Pravala (Red Coral).
                4. Mercury (Budha): Verdant Marakata / Garutmata (Emerald).
                5. Jupiter (Brihaspati): Golden-yellow Pushparaga (Yellow Sapphire).
                6. Venus (Shukra): Brilliant, symmetrical Vajra (Diamond).
                7. Saturn (Shani): Clear Indranila / Nilam (Blue Sapphire).
                8. Rahu & Ketu: Honey-toned Gomeda (Hessonite Garnet) for Rahu, and chatoyant Vaidurya (Cat's Eye) for Ketu.
            """.trimIndent(),
            chartRuleKey = "RJS_NAVARATNA_GRAHA"
        ),
        CanonicalShastraVerseEntity(
            id = 2602L,
            granthaCode = "RATNA_JYOTISHA_SANGRAHA",
            granthaOrder = 26,
            skandhaCode = "RATNA_PARIKSHA_KHANDA",
            chapterNumber = 2,
            verseReference = "Sangraha II (Garuda Purana 68–80 & Brihat Samhita 80) • रत्नगुणदोषपरीक्षा",
            domainCategory = "RATNA_GUNA_DOSHA_PARIKSHA",
            titleSanskrit = "रत्नज्योतिषसंग्रहः (२) — गरुडपुराणबृहत्संहितयोः सुजातरत्नगुणाः पञ्चदोषाश्च",
            titleHindi = "रत्नज्योतिष संग्रह (२) — गरुडपुराण एवं बृहत्संहिता के अनुसार श्रेष्ठ रत्न के गुण व ५ त्याज्य दोष",
            titleEnglish = "Ratna Jyotisha Sangraha II: Gemstone Quality Tests (Guna) & Flaws to Avoid (Dosha) from Garuda Purana",
            shlokaSanskrit = """
                स्निग्धं गुरु स्वच्छमरेखमव्रणं
                तेजोयुतं रत्नमुदाहृतं शुभम् ।
                सत्रसरेणुं सव्रणं च काकपदं
                बिन्दुद्विच्छायं परिवर्जयेद्बुधः ॥ १ ॥
                यथा हि रत्नं गुणसंयुतं धृतं
                करोति लक्ष्मीं विजयायुषोन्नतिम् ।
                तथैव दोषोपहतं भयावहं
                तस्मात्परीक्ष्यं मणिशास्त्रकोविदैः ॥ २ ॥
                
                [IAST: snigdhaṃ guru svacchamarekhamavraṇaṃ
                tejoyutaṃ ratnamudāhṛtaṃ śubham |
                satrasareṇuṃ savraṇaṃ ca kākapadaṃ
                bindudvicchāyaṃ parivarjayedbudhaḥ || 1 ||
                yathā hi ratnaṃ guṇasaṃyutaṃ dhṛtaṃ
                karoti lakṣmīṃ vijayāyuṣonnatim |
                tathaiva doṣopahataṃ bhayāvahaṃ
                tasmātparīkṣyaṃ maṇiśāstrakovidaiḥ || 2 ||]
            """.trimIndent(),
            arthHindi = """
                'रत्नज्योतिषसंग्रहः' के द्वितीय खण्ड में महर्षि वेदव्यास प्रणीत 'गरुडपुराण' (रत्नपरीक्षा खण्ड, अध्याय ६८–८०) और आचार्य वराहमिहिर की 'बृहत्संहिता' (अध्याय ८०–८३) के अनुसार रत्नों के शुभ लक्षण एवं त्याज्य दोष दिए गए हैं:
                १. श्रेष्ठ रत्न के ५ गुण (Five Auspicious Qualities): (१) स्निग्ध (चिकना एवं सौम्य चमक वाला), (२) गुरु (अपने आकार के अनुपात में भारी/उच्च घनत्व वाला), (३) स्वच्छ (पारदर्शी एवं निर्मल), (४) अरेख/अव्रण (भीतरी दरार व गड्ढे से रहित), तथा (५) तेजोयुत (अन्धकार या धूप में किरणें बिखेरने वाला)।
                २. रत्नों के त्याज्य दोष (Flaws to Reject): त्रास (भीतरी दरार/Crack), रेणु (बालू जैसे कण), व्रण (गड्ढा/गर्त), काकपद (कौए के पंजे जैसा चिह्न), बिन्दु (काला या लाल धब्बा), अभ्रक-पटल (पपड़ी) और द्विच्छाय (बदरंग/मृत आभा)—ऐसे दोषयुक्त रत्न को धारण नहीं करना चाहिए, अपितु परीक्षा करके निर्दोष रत्न या शुद्ध उपरत्न ही धारण करना चाहिए।
            """.trimIndent(),
            meaningEnglish = """
                Drawing from the Garuda Purana (Ratna-Pariksha Adhyayas 68–80) and Varahamihira's Brihat Samhita (Ch. 80–83), Section II details the gemological criteria for selecting auspicious stones:
                1. The Five Hallmarks of aSuperior Gemstone (Pancha-Guna): (a) Snigdha (smooth, unctuous luster), (b) Guru (high specific gravity/weight in the hand), (c) Svaccha (clear transparency and uniform saturation), (d) Arekha/Avrana (free of internal fissures or pits), and (e) Tejoyuta (radiating lively brilliance).
                2. Inauspicious Flaws to Reject (Ratna-Doshas): Trasa (internal feathers/cracks), Renu (gritty inclusions), Vrana (surface cavities), Kakapada (crow's-foot fractures), Bindu (dark/reddish spots), and Dvicchaya (dull, two-toned deadness). Classical texts emphasize that a clean, natural Upratna (secondary gem) is far superior to a cracked primary stone.
            """.trimIndent(),
            chartRuleKey = "RJS_PARIKSHA_GUNA_DOSHA"
        ),
        CanonicalShastraVerseEntity(
            id = 2603L,
            granthaCode = "RATNA_JYOTISHA_SANGRAHA",
            granthaOrder = 26,
            skandhaCode = "LAGNA_TRIKONA_DHARANA",
            chapterNumber = 3,
            verseReference = "Sangraha III • लग्नत्रिकोणेशरत्नचयनं धारणमुहूर्तविधिः",
            domainCategory = "TRIKONA_RATNA_SELECTION",
            titleSanskrit = "रत्नज्योतिषसंग्रहः (३) — लग्नपञ्चमनवमेशरत्नधारणं धातुमुद्रिकामुहूर्तविधिश्च",
            titleHindi = "रत्नज्योतिष संग्रह (३) — लग्नेश, पञ्चमेश व भाग्येश के अनुकूल रत्न, धातु, अँगुली एवं धारण-मुहूर्त",
            titleEnglish = "Ratna Jyotisha Sangraha III: Choosing Gemstones by Trinal Lords (1st, 5th, 9th), Metals, Fingers & Muhurta",
            shlokaSanskrit = """
                लग्नेशस्य सुतेशस्य भाग्येशस्य च धारयेत् ।
                रत्नं त्रिकोणनाथानां सर्वदा श्रीविवर्धनम् ॥ १ ॥
                षष्ठाष्टमव्ययेशानां मारकस्य न धारयेत् ।
                जपदानादिभिस्तेषां शान्तिं कुर्याद्विचक्षणः ॥ २ ॥
                स्वर्णे सूर्यगुरोः प्रवालमपि च चन्द्रेन्दुशुद्रे रजतं
                नीलं लोहमये बुधस्य हरितं स्वर्णे कनिष्ठाङ्गुलौ ।
                तद्वासरशुभहोरायां प्राणादिप्रतिष्ठापूर्वकम्
                धृत्वा रत्नमवाप्नुयान्नरवरः सौभाग्यमारोग्यकम् ॥ ३ ॥
                
                [IAST: lagneśasya suteśasya bhāgyeśasya ca dhārayet |
                ratnaṃ trikoṇanāthānāṃ sarvadā śrīvivardhanam || 1 ||
                ṣaṣṭhāṣṭamavyayeśānāṃ mārakasya na dhārayet |
                japadānādibhisteṣāṃ śāntiṃ kuryādvicakṣaṇaḥ || 2 ||
                svarṇe sūryaguroḥ pravālamapi ca candrenduśukre rajataṃ
                nīlaṃ lohamaye budhasya haritaṃ svarṇe kaniṣṭhāṅgulau |
                tadvāsaraśubhahorāyāṃ prāṇādipratiṣṭhāpūrvakam
                dhṛtvā ratnamavāpnuyānnaravaraḥ saubhāgyamārogyakam || 3 ||]
            """.trimIndent(),
            arthHindi = """
                'रत्नज्योतिषसंग्रहः' के तृतीय खण्ड में जन्म-कुण्डली के अनुसार रत्न-चयन, धातु, अँगुली और धारण-मुहूर्त का सुस्पष्ट नियम दिया गया है:
                १. त्रिकोणेश (१, ५, ९) का स्वर्णिम नियम: सदैव लग्नेश (१ला भाव — स्वास्थ्य व व्यक्तित्व), पञ्चमेश (५वाँ भाव — प्रज्ञा, इष्ट व सन्तान) और नवमेश (९वाँ भाव — भाग्य व धर्म) के रत्न ही धारण करने चाहिए, क्योंकि ये तीनों भाव जीवन के रक्षा-कवच हैं।
                २. ६, ८, १२ एवं मारकेश निषेध: केवल ६, ८, १२ भाव के स्वामी या प्रबल मारक ग्रह का रत्न धारण कर उसे बल नहीं देना चाहिए; अपितु अशुभ भावेशों की शान्ति जप और दान से करनी चाहिए।
                ३. धातु, अँगुली एवं मुहूर्त:
                   - माणिक्य (सूर्य) व मूँगा (मंगल): स्वर्ण या ताम्र में अनामिका (Ring Finger) में, रविवार/मंगलवार को सूर्य/मंगल की होरा में।
                   - पुखराज (गुरु): स्वर्ण में तर्जनी (Index Finger) में, गुरुवार को गुरु की होरा में।
                   - पन्ना (बुध): स्वर्ण में कनिष्ठिका (Little Finger) में, बुधवार को बुध की होरा में।
                   - मोती (चन्द्र) व हीरा/ओपल (शुक्र): रजत/चाँदी या प्लैटिनम में कनिष्ठिका/मध्यमा में, सोमवार/शुक्रवार को।
                   - नीलम (शनि): पंचधातु या रजत में मध्यमा (Middle Finger) में, शनिवार को परीक्षा के पश्चात्।
            """.trimIndent(),
            meaningEnglish = """
                Section III of the Ratna Jyotisha Sangraha codifies the astrological rules for gemstone prescription, metal settings, finger placement, and electional consecration:
                1. The Trinal Lord Rule (1st, 5th & 9th Lords): Gemstones should be worn for the functional benefics of the Ascendant—specifically the 1st lord (Lagnesha — vitality and self), 5th lord (Panchamesha — intelligence and merit), and 9th lord (Bhagyesha — fortune and grace).
                2. Avoiding Dusthana Lords (6th, 8th, 12th): One should never wear the gemstone of a pure 6th, 8th, or 12th lord or primary Maraka; instead, malefic lords are pacified through Mantra Japa and Dana (charity).
                3. Metal Settings, Fingers & Hora Consecration:
                   - Ruby (Sun) & Coral (Mars): Gold/copper on the Ring Finger (Anamika) on Sunday/Tuesday morning during the planet's Hora.
                   - Yellow Sapphire (Jupiter): Gold on the Index Finger (Tarjani) on Thursday during Jupiter's Hora.
                   - Emerald (Mercury): Gold on the Little Finger (Kanishthika) on Wednesday during Mercury's Hora.
                   - Pearl (Moon) & Diamond/White Sapphire (Venus): Silver/platinum on the Little or Middle Finger on Monday/Friday.
                   - Blue Sapphire (Saturn): Panchadhatu/silver on the Middle Finger (Madhyama) on Saturday evening only when Saturn is a functional Yogakaraka and after trial.
            """.trimIndent(),
            chartRuleKey = "RJS_TRIKONA_DHARANA"
        ),
        CanonicalShastraVerseEntity(
            id = 2604L,
            granthaCode = "RATNA_JYOTISHA_SANGRAHA",
            granthaOrder = 26,
            skandhaCode = "AYURVEDA_UPARATNA_KHANDA",
            chapterNumber = 4,
            verseReference = "Sangraha IV (Rasa Jala Nidhi & Bhavaprakasha) • रत्नभस्मगुणोपरत्नौषधीयप्रभावः",
            domainCategory = "RASASHASTRA_UPARATNA_OJAS",
            titleSanskrit = "रत्नज्योतिषसंग्रहः (४) — रसजलनिधिभावप्रकाशयोः रत्नभस्मगुणा उपरत्नमूलिकाश्च",
            titleHindi = "रत्नज्योतिष संग्रह (४) — रसजलनिधि एवं भावप्रकाश के अनुसार नवरत्नों के औषधीय गुण, उपरत्न एवं जड़ी-मूल",
            titleEnglish = "Ratna Jyotisha Sangraha IV: Ayurvedic Properties of Gems, Upratnas & Herbal Roots from Rasa Jala Nidhi & Bhavaprakasha",
            shlokaSanskrit = """
                माणिक्यं दीपनं वृष्यं कफवातामयापहम् ।
                मुक्ता शीता च चक्षुष्या रक्तपित्तप्रशामनी ॥ १ ॥
                प्रवालं दीपनं पाचनं विषभूतहरं परम् ।
                ताक्ष्यं ज्वरच्छर्दिहरं पुष्परागं तु मेध्यकम् ॥ २ ॥
                वज्रं चायुष्करं हृद्यं नीलं वातबलासहृत् ।
                सूर्यकान्तं चन्द्रकान्तं स्फटिकं तुरुष्कं तथा ।
                उपरत्नानि धार्याणि बिल्वमूलादिभिः सह ॥ ३ ॥
                
                [IAST: māṇikyaṃ dīpanaṃ vṛṣyaṃ kaphavātāmayāpaham |
                muktā śītā ca cakṣuṣyā raktapittapraśāmanī || 1 ||
                pravālaṃ dīpanaṃ pācanaṃ viṣabhūtaharaṃ param |
                tākṣyaṃ jvaracchardiharaṃ puṣparāgaṃ tu medhyakam || 2 ||
                vajraṃ cāyuṣkaraṃ hṛdyaṃ nīlaṃ vātabalāsahṛt |
                sūryakāntaṃ candrakāntaṃ sphaṭikaṃ turuṣkaṃ tathā |
                uparatnāni dhāryāṇi bilvamūlādibhiḥ saha || 3 ||]
            """.trimIndent(),
            arthHindi = """
                'रत्नज्योतिषसंग्रहः' के चतुर्थ खण्ड में भूदेव मुखर्जी के 'रसजलनिधि' और आचार्य भावमिश्र के 'भावप्रकाश निघण्टु' (धात्वादि वर्ग) से नवरत्नों के आयुर्वेदिक गुण, उपरत्न और वनस्पति-मूल (जड़) संकलित हैं:
                १. नवरत्नों के आयुर्वेदिक गुण:
                   - माणिक्य (Ruby): अग्निदीपक, ओजवर्धक एवं कफ-वात नाशक।
                   - मुक्ता (Pearl): शीतवीर्य, नेत्रज्योति-वर्धक, हृद्य एवं रक्तपित्त/मानसिक उद्वेग शामक।
                   - प्रवाल (Coral): पाचन-शक्ति एवं रक्तकण-वर्धक, विष व भूतबाधा नाशक।
                   - मरकत/पन्ना (Emerald): ज्वर, वमन, अजीर्ण व स्नायविक दुर्बलता नाशक।
                   - पुखराज (Yellow Sapphire): मेध्य (स्मरणशक्ति वर्धक) व पाण्डु/यकृत रक्षक; वज्र (Diamond): सर्वोच्च रसायन व हृद्य; नीलम: वात-कफ शामक।
                २. शास्त्रीय उपरत्न एवं औषधि-मूल (Upratnas & Planetary Roots): महारत्न के अभाव में सूर्य के लिए सूर्यकान्त/लालड़ी व बिल्व-मूल, चन्द्र के लिए चन्द्रकान्त/मूनस्टोन व खिरनी-मूल, मंगल के लिए मूँगिया/अनन्तमूल, बुध के लिए पन्ना-उपरत्न (पेरिडॉट/ओनिक्स) व विधारा-मूल, गुरु के लिए सुनहला (Citrine) व केले/हल्दी की जड़, शुक्र के लिए स्फटिक/ओपल व सरपोंखा-मूल तथा शनि के लिए नीली (Amethyst/Iolite) व बिछुआ/शमी-मूल धारण करना समान रूप से कल्याणकारी है।
            """.trimIndent(),
            meaningEnglish = """
                In Section IV of the Ratna Jyotisha Sangraha, verses from Rasa Jala Nidhi and Bhavaprakasha Nighantu illuminate the Ayurvedic energetics of the nine gems alongside their classical Upratnas (secondary stones) and planetary roots (Mulikas):
                1. Ayurvedic Energetics of the Navaratnas:
                   - Manikya (Ruby): Kindles digestive fire (Dipana), builds Ojas, and pacifies Kapha-Vata.
                   - Mukta (Pearl): Cooling (Shita-virya), strengthens eyesight (Chakshushya), and calms Pitta and mental agitation.
                   - Pravala (Coral): Digestive, hematinic, and protective.
                   - Marakata (Emerald):Soothes fevers, nausea, and nervous exhaustion.
                   - Pushparaga (Yellow Sapphire): Medhya (cognitive tonic); Vajra (Diamond): supreme cardiac tonic (Hridya) and Rasayana; Nilam: pacifies Vata-Kapha.
                2. Classical Upratnas & Herbal Roots: When primary gems are unavailable, texts prescribe Red Garnet / Bilva root for Sun, Moonstone / Khirni root for Moon, Carnelian / Anantamula for Mars, Peridot / Vidhara root for Mercury, Citrine / Banana-Turmeric root for Jupiter, Rock Crystal (Sphatika) or White Zircon / Sarpunkha root for Venus, and Amethyst or Iolite (Kakanili) / Shami root for Saturn.
            """.trimIndent(),
            chartRuleKey = "RJS_AYURVEDA_UPARATNA"
        )
    )
}
