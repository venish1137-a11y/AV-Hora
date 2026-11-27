package com.example.data.model

import com.example.data.local.CanonicalShastraVerseEntity

/**
 * Canonical Trilingual Corpus (Part 1: Granthas 1 to 5):
 * 1. Bhava Kutuhala (भावकुतूहलम्) — Jivanatha Daivajna (17 Adhyayas)
 * 2. Jaimini Sutras (जैमिनिसूत्राणि / उपदेशसूत्राणि) — Maharshi Jaimini (Adhyayas 1 & 2, 8 Padas)
 * 3. Laghu Parashari (लघुपाराशरी / उडुदायप्रदीपः) — Functional Lords, Raja Yoga & Maraka Rules (5 Adhyayas / 42 Shlokas)
 * 4. Laghu Jataka (लघुजातकम्) — Acharya Varahamihira (13 Adhyayas)
 * 5. Vriddha Yavana Jataka, Vol 2 (वृद्धयवनजातकम् — मीनराजः) — Chapters 40 to 71
 */
object DecaGranthasPartOneCorpus {

    fun getPartOneVerses(): List<CanonicalShastraVerseEntity> =
        bhavaKutuhalaVerses() +
            jaiminiSutrasVerses() +
            laghuParashariVerses() +
            laghuJatakaVerses() +
            vriddhaYavanaVol2Verses()

    // =========================================================================
    // 1. BHAVA KUTUHALA (भावकुतूहलम् — Jivanatha Daivajna, 17 Adhyayas)
    // =========================================================================
    private fun bhavaKutuhalaVerses(): List<CanonicalShastraVerseEntity> = listOf(
        CanonicalShastraVerseEntity(
            id = 101L,
            granthaCode = "BHAVA_KUTUHALA",
            granthaOrder = 1,
            skandhaCode = "BHAVA_PHALA_1_TO_6",
            chapterNumber = 1,
            verseReference = "Adhyayas 1–3 • Shlokas 1.1–3.42",
            domainCategory = "TANU_DHANA_SAHAJA",
            titleSanskrit = "अध्यायः १–३ • लग्नादिभावबलं तनु-धन-सहजभावफलं च (जीवनाथदैवज्ञः)",
            titleHindi = "अध्याय १–३ • भावबल निर्णय तथा तनु, धन एवं सहज भाव फल (भावकुतूहलम्)",
            titleEnglish = "Adhyayas 1–3 • Bhava Strength & Results of the 1st, 2nd & 3rd Houses",
            shlokaSanskrit = """
                नत्वा श्रीजगदीश्वरं गणपतिं वाणीं गुरुं भास्करम् ।
                बालानां सुखबोधनाय कुरुते श्रीजीवनाथः सुधीः ॥ १.१ ॥
                यद्भावपो केन्द्रत्रिकोणवर्ती स्वोच्चस्वभे मित्रयुतोक्षितो वा ।
                तद्भावसम्पत्तिमुशन्ति तज्ज्ञाः पापैर्युते नीचे रिपौ विनाशम् ॥ १.१४ ॥
                धनेशलाभेशयुतौ त्रिकोणे कोटिश्वरो जायत एव मर्त्यः ॥ २.१८ ॥
                IAST: yadbhāvapo kendratrikoṇavartī svoccasvabhe mitrayutokṣito vā |
                tadbhāvasampattimuśanti tajjñāḥ pāpairyute nīce ripau vināśam || 1.14 ||
                dhaneśalābheśayutau trikoṇe koṭiśvaro jāyata eva martyaḥ || 2.18 ||
            """.trimIndent(),
            arthHindi = """
                भावार्थ (भावकुतूहलम् १–३): मैथिल पण्डित आचार्य जीवनाथ दैवज्ञ मंगलाचरण करते हुए 'भावकुतूहलम्' का प्रारम्भ करते हैं:
                १. भाव-पुष्टि का मूल सूत्र (१.१४): जिस भाव का स्वामी केन्द्र (१, ४, ७, १०) या त्रिकोण (५, ९) में हो, अपनी उच्च या स्वराशि में हो अथवा मित्र व शुभ ग्रहों से युत/दृष्ट हो, उस भाव की पूर्ण समृद्धि होती है।
                २. तनु एवं कोटिश्वर धन योग (२.१८): लग्नेश के बलवान होने पर उत्तम आरोग्य, यश और दीर्घायु मिलती है। यदि धनेश (द्वितीयेश) और लाभेश (एकादशेश) परस्पर युत होकर केन्द्र या त्रिकोण में बैठें, तो जातक निश्चय ही कोटिश्वर (महाधनी) और विद्वान् होता है।
                ३. सहज एवं पराक्रम (अध्याय ३): तृतीय भाव में पापग्रह (सूर्य, मंगल, शनि, राहु) जातक को अजेय पराक्रमी और शत्रुहन्ता बनाते हैं, जबकि शुभ ग्रह धैर्यवान् और भ्रातृ-प्रेमी बनाते हैं।
            """.trimIndent(),
            meaningEnglish = """
                Translation & Commentary (Bhava Kutuhala Adhyayas 1–3): Composed by Pandit Jivanatha Daivajna of Mithila, Bhava Kutuhala is celebrated for its lucid synthesis of 12-house natal horoscopy:
                1. Law of House Prosperity (1.14): Whenever a Bhava Lord occupies a Kendra or Trikona, sits in its exaltation or own sign, or receives the conjunction/aspect of friendly benefics, every signification of that house flourishes.
                2. Kotishwara Millionaire Yoga (2.18): When the 2nd Lord (Dhana) and 11th Lord (Labha) conjoin or exchange signs in a Kendra or Trikona while the Ascendant Lord is strong, the native rises to multi-millionaire status and eloquence.
                3. Valor & Siblings (Adhyaya 3): Natural malefics in the 3rd house grant dauntless courage and self-made victory, whereas benefics grant harmonious sibling bonds.
            """.trimIndent(),
            chartRuleKey = "BK_TANU_DHANA_SAHAJA"
        ),
        CanonicalShastraVerseEntity(
            id = 102L,
            granthaCode = "BHAVA_KUTUHALA",
            granthaOrder = 1,
            skandhaCode = "BHAVA_PHALA_1_TO_6",
            chapterNumber = 4,
            verseReference = "Adhyayas 4–7 • Shlokas 4.1–7.48",
            domainCategory = "SUKHA_PUTRA_KALATRA",
            titleSanskrit = "अध्यायः ४–७ • सुख-पुत्र-रिपु-कलत्रभावफलाध्यायः (वाहन-प्रज्ञा-दाम्पत्यम्)",
            titleHindi = "अध्याय ४–७ • सुख, वाहन, पुत्र-प्रज्ञा, शत्रु-विजय एवं कलत्र भाव फल",
            titleEnglish = "Adhyayas 4–7 • 4th to 7th Houses: Conveyances, Estates, Intellect, Rivals & Marriage",
            shlokaSanskrit = """
                चतुर्थपे भाग्यगते सुखे वा शुक्रेण युक्ते बहुयानभाक् स्यात् ।
                पञ्चमपो लग्नगतो गुरुर्वा करोति पुत्रान् विदुषः सुशीलान् ॥ ४.९, ५.६ ॥
                षष्ठेश्वरे दुःस्थगते रिपूणां नाशो भवेद् दारपतौ शुभाढ्ये ।
                सौन्दर्ययुक्तं लभते कलत्रं भाग्योदयो दारसमागमाच्च ॥ ६.८, ७.१४ ॥
                IAST: caturthape bhāgyagate sukhe vā śukreṇa yukte bahuyānabhāk syāt |
                pañcamapo lagnagato gururvā karoti putrān viduṣaḥ suśīlān || 4.9, 5.6 ||
            """.trimIndent(),
            arthHindi = """
                भावार्थ (भावकुतूहलम् ४–७): आचार्य जीवनाथ चतुर्थ से सप्तम भाव तक के विशिष्ट योग बताते हैं:
                १. वाहन एवं प्रासाद योग (अध्याय ४): चतुर्थेश नवम या चतुर्थ में शुक्र/गुरु से युत हो, तो जातक को अनेक वाहन, विशाल भवन और मातृ-सुख प्राप्त होता है।
                २. प्रज्ञा एवं कुलदीपक सन्तान (अध्याय ५): पंचमेश लग्न या त्रिकोण में गुरु से दृष्ट हो, तो जातक कुशाग्र-बुद्धि, शास्त्रज्ञ और यशस्वी सन्तान से युक्त होता है।
                ३. शत्रु-मर्दन एवं विवाह-भाग्योदय (अध्याय ६–७): षष्ठेश ६, ८, १२ में हो तो शत्रुओं का स्वतः नाश होता है। सप्तमेश और शुक्र के शुभ या उच्चस्थ होने पर विवाह के पश्चात् जातक का विशेष भाग्योदय होता है।
            """.trimIndent(),
            meaningEnglish = """
                Translation & Commentary (Bhava Kutuhala Adhyayas 4–7):
                1. Vahana & Mansion Yoga (Adhyaya 4): When the 4th Lord occupies the 4th or 9th house conjoined with Venus or Jupiter, the native acquires palatial homes, landed estates, and luxury vehicles.
                2. Scholarly Intellect & Progeny (Adhyaya 5): The 5th Lord in the Lagna or a Trikona aspected by Jupiter bestows penetrating intelligence, authorship, and virtuous children.
                3. Victory over Rivals & Post-Marriage Fortune (Adhyayas 6–7): The 6th Lord relegated to a Dusthana (6/8/12) destroys competitors; a well-dignified 7th Lord and Venus trigger a major surge in fortune immediately following marriage.
            """.trimIndent(),
            chartRuleKey = "BK_SUKHA_PUTRA_KALATRA"
        ),
        CanonicalShastraVerseEntity(
            id = 103L,
            granthaCode = "BHAVA_KUTUHALA",
            granthaOrder = 1,
            skandhaCode = "BHAVA_PHALA_8_TO_12",
            chapterNumber = 8,
            verseReference = "Adhyayas 8–12 • Shlokas 8.1–12.36",
            domainCategory = "AYUS_DHARMA_KARMA_LABHA",
            titleSanskrit = "अध्यायः ८–१२ • अष्टम-भाग्य-कर्म-लाभ-व्ययभावफलाध्यायः",
            titleHindi = "अध्याय ८–१२ • आयु, भाग्य, राजयोग-कर्म, एकादश लाभ एवं व्यय भाव विचार",
            titleEnglish = "Adhyayas 8–12 • Longevity, Fortune, Career Authority, Gains & Spiritual Liberation",
            shlokaSanskrit = """
                अष्टमपो लग्नगतो बली चेद् दीर्घायुरारोग्ययुतो मनुष्यः ।
                भाग्याधिपे कर्मगते दशेशे भाग्यस्थिते राजसमानकीर्तिः ॥ ८.५, ९.१२ ॥
                दशमगे दिननाथे भौमे वा दिग्वलैर्युते नृपतिः ।
                एकादशे सर्वग्रहाः प्रकुर्युर्नानाविधं लाभमसंशयं हि ॥ १०.७, ११.२ ॥
                IAST: bhāgyādhipe karmagate daśeśe bhāgyasthite rājasamānakīrtiḥ || 9.12 ||
                ekādaśe sarvagrahāḥ prakuryurnānāvidhaṃ lābhamasaṃśayaṃ hi || 11.2 ||
            """.trimIndent(),
            arthHindi = """
                भावार्थ (भावकुतूहलम् ८–१२):
                १. अष्टम एवं दीर्घायु (अध्याय ८): अष्टमेश और लग्नेश बलवान हों तथा शनि शुभ-स्थित हो तो जातक निरोगी एवं दीर्घायु होता है।
                २. धर्म-कर्माधिपति राजयोग (अध्याय ९–१०): नवमेश दशम में और दशमेश नवम में हो (अथवा दोनों की युति हो), तथा दशम भाव में दिग्बली सूर्य या मंगल हो, तो जातक राजा के समान प्रतापी, उच्च प्रशासक और लोकविख्यात होता है।
                ३. एकादश सर्वग्रह लाभ नियम (अध्याय ११–१२): एकादश भाव (लाभ स्थान) में स्थित सभी ग्रह (शुभ हों या पाप) नाना प्रकार के धन-लाभ देते हैं; तथा द्वादश में शुभ ग्रह सत्कार्यों में व्यय और मोक्ष-गति देते हैं।
            """.trimIndent(),
            meaningEnglish = """
                Translation & Commentary (Bhava Kutuhala Adhyayas 8–12):
                1. Longevity & sudden legacies (Adhyaya 8): A strong 8th Lord allied with the Ascendant Lord grants long life, research mastery, and unearned legacies.
                2. Dharma-Karmadhipati & Digbala Authority (Adhyayas 9–10): Exchange or conjunction between the 9th and 10th lords, or the Sun/Mars holding directional strength (Digbala) in the 10th house, elevates the native to supreme executive command.
                3. Universal 11th-House Gains & 12th-House Moksha (Adhyayas 11–12): All planets posited in the 11th house yield manifold financial gains without exception, while benefics in the 12th house confer philanthropic honor and spiritual emancipation.
            """.trimIndent(),
            chartRuleKey = "BK_AYUS_DHARMA_KARMA_LABHA"
        ),
        CanonicalShastraVerseEntity(
            id = 104L,
            granthaCode = "BHAVA_KUTUHALA",
            granthaOrder = 1,
            skandhaCode = "YOGA_GOCHARA_STRI",
            chapterNumber = 13,
            verseReference = "Adhyayas 13–17 • Shlokas 13.1–17.44",
            domainCategory = "RAJAYOGA_GOCHARA_STRI",
            titleSanskrit = "अध्यायः १३–१७ • केमद्रुमभङ्ग-राजयोग-गोचर-स्त्रीजातकाध्यायः",
            titleHindi = "अध्याय १३–१७ • केमद्रुम-भंग राजयोग, गोचर-वेध, अरिष्ट-भंग एवं स्त्रीजातक",
            titleEnglish = "Adhyayas 13–17 • Kemadruma-Bhanga, Sovereign Raja Yogas, Gochara Transits & Stri-Jataka",
            shlokaSanskrit = """
                लग्नाद्वा चन्द्रतो वापि केन्द्रे तिष्ठन्ति चेद् ग्रहाः ।
                केमद्रुमो न वक्तव्यो राजयोगो भवेद्ध्रुवम् ॥ १३.८ ॥
                गोचरे शुभदः सौम्यो द्वितीये च चतुर्थके ।
                षष्ठेऽष्टमे दशमे च गुरुः पञ्चमभाग्यगः ॥ १५.४ ॥
                IAST: lagnādvā candrato vāpi kendre tiṣṭhanti ced grahāḥ |
                kemadrumo na vaktavyo rājayogo bhaveddhruvam || 13.8 ||
            """.trimIndent(),
            arthHindi = """
                भावार्थ (भावकुतूहलम् १३–१७): आचार्य जीवनाथ दैवज्ञ अंतिम पाँच अध्यायों में राजयोग, केमद्रुम-भंग, गोचर और स्त्रीजातक का सार देते हैं:
                १. केमद्रुम-भंग राजयोग (१३.८): यदि लग्न से अथवा चन्द्रमा से केन्द्र (१, ४, ७, १०) में कोई भी ग्रह स्थित हो, तो केमद्रुम दोष कभी नहीं कहना चाहिए; प्रत्युत वह भंग होकर प्रबल राजयोग में परिवर्तित हो जाता है।
                २. गोचर एवं वेध नियम (अध्याय १५): चन्द्रराशि से गोचर में बृहस्पति २, ५, ७, ९, ११ में, शनि ३, ६, ११ में तथा बुध २, ४, ६, ८, १०, ११ में परम शुभ फल देते हैं।
                ३. अरिष्ट-भंग एवं स्त्रीजातक (अध्याय १६–१७): केन्द्रस्थ गुरु/शुक्र समस्त अरिष्टों का नाश करते हैं तथा सप्तम-अष्टम की शुद्धि अखण्ड सौभाग्य देती है।
            """.trimIndent(),
            meaningEnglish = """
                Translation & Commentary (Bhava Kutuhala Adhyayas 13–17):
                1. Kemadruma-Bhanga Raja Yoga (13.8): If any planet occupies a Kendra (1st, 4th, 7th, or 10th) from either the Ascendant or the Moon, Kemadruma is completely canceled and transformed into a protective Raja Yoga.
                2. Gochara Transit Matrix (Adhyaya 15): From the natal Moon, transiting Jupiter in 2, 5, 7, 9, 11, Saturn in 3, 6, 11, and Mercury in 2, 4, 6, 8, 10, 11 deliver auspicious milestones when unobstructed by Vedha.
                3. Arishta Cancellation & Stri-Jataka (Adhyayas 16–17): Benefics in Kendras and an unafflicted 7th/8th axis guarantee vitality and marital felicity.
            """.trimIndent(),
            chartRuleKey = "BK_RAJAYOGA_GOCHARA"
        )
    )

    // =========================================================================
    // 2. JAIMINI SUTRAS (जैमिनिसूत्राणि / उपदेशसूत्राणि — Adhyayas 1 & 2, 8 Padas)
    // =========================================================================
    private fun jaiminiSutrasVerses(): List<CanonicalShastraVerseEntity> = listOf(
        CanonicalShastraVerseEntity(
            id = 201L,
            granthaCode = "JAIMINI_SUTRAS",
            granthaOrder = 2,
            skandhaCode = "ADHYAYA_1_UPADESA",
            chapterNumber = 1,
            verseReference = "Adhyaya 1 • Pada 1 • Sutras 1.1.1–1.1.32",
            domainCategory = "CHARA_KARAKA_DRISHTI_ARGALA",
            titleSanskrit = "अध्यायः १ पादः १ • उपदेशसूत्राणि (राशिदृष्टिः, सप्त/अष्टचरकारकाः, अर्गला च)",
            titleHindi = "अध्याय १ पाद १ • जैमिनि उपदेश सूत्र (राशि-दृष्टि, आत्मकारकादि चरकारक एवं अर्गला)",
            titleEnglish = "Adhyaya 1 Pada 1 • Upadesa Sutras: Rasi Drishti, Chara Karakas (AK to DK) & Argala",
            shlokaSanskrit = """
                उपदेशं व्याख्यास्यामः ॥ १.१.१ ॥
                अभिपश्यन्त्यृक्षाणि पार्श्वभं च ॥ १.१.२–४ ॥
                आत्माधिकः कलादिभिर्नभोगः सप्तमवमपापानाम् ॥ १.१.११ ॥
                तस्यां सरणौ अमात्यस्ततो भ्राता ततो माता ततः पुत्रस्ततो ज्ञातिस्ततो दाराश्च ॥ १.१.१२–१८ ॥
                चतुर्थद्वितीय एकादशास्तदंशा अर्गलाः ॥ १.१.५–७ ॥
                IAST: upadeśaṃ vyākhyāsyāmaḥ || 1.1.1 ||
                ātmādhikaḥ kalādibhirnabhogaḥ saptamavamapāpānām || 1.1.11 ||
            """.trimIndent(),
            arthHindi = """
                भावार्थ (जैमिनि सूत्र १.१): महर्षि जैमिनि अपने अमर 'उपदेश सूत्र' का प्रारम्भ करते हुए पाराशरी से भिन्न तीन मूलभूत स्तम्भ स्थापित करते हैं:
                १. राशि-दृष्टि (Rasi Drishti, १.१.२–४): चर राशियाँ (१, ४, ७, १०) अपने समीपस्थ स्थिर को छोड़कर शेष तीन स्थिर राशियों को देखती हैं; स्थिर राशियाँ (२, ५, ८, ११) समीपस्थ चर को छोड़कर शेष तीन चर राशियों को देखती हैं; और द्विस्वभाव राशियाँ (३, ६, ९, १२) परस्पर एक-दूसरे को पूर्ण दृष्टि से देखती हैं।
                २. सप्त चर-कारक (१.१.११–१८): राशि के भीतर सर्वाधिक अंश-कला-विकला वाले ग्रह को 'आत्मकारक (AK)' तथा अवरोही क्रम में 'अमात्यकारक (AmK)', 'भ्रातृकारक (BK)', 'मातृकारक (MK)', 'पुत्रकारक (PK)', 'ज्ञातिकारक (GK)' और सबसे कम अंश वाले ग्रह को 'दाराकारक (DK)' कहते हैं। आत्मकारक कुण्डली का सम्राट् है।
                ३. अर्गला एवं विरोधार्गला (१.१.५–१०): किसी भी भाव या ग्रह से २, ४, ११वें स्थान के ग्रह 'शुभ/पाप अर्गला' (हस्तक्षेप) करते हैं तथा १२, १०, ३रे स्थान के ग्रह उसका 'विरोधार्गला' (बाधा निवारण) करते हैं; ५वें स्थान में केतु या ३रे स्थान में ३ पापग्रह 'विपरीता अर्गला' बनाते हैं।
            """.trimIndent(),
            meaningEnglish = """
                Translation & Commentary (Jaimini Sutras Adhyaya 1 Pada 1): Maharshi Jaimini opens the Upadesa Sutras with the three foundational pillars of Jaimini astrology:
                1. Rasi Drishti (Sign Aspects, 1.1.2–4): Movable signs aspect all Fixed signs except the adjacent one; Fixed signs aspect all Movable signs except the adjacent one; Dual signs mutually aspect all other Dual signs—along with all planets occupying them.
                2. Chara Karakas (1.1.11–18): Ranked by degree within their sign (ignoring sign number), the planet at the highest degree is the Atmakaraka (AK — King of the Chart & Soul Significator), followed in descending degree order by Amatyakaraka (AmK — Career/Minister), Bhratrukaraka (BK), Matrukaraka (MK), Putrakaraka (PK), Gnatikaraka (GK), and Darakaraka (DK — Spouse).
                3. Argala & Virodhargala (1.1.5–10): Planets in the 2nd, 4th, and 11th houses from any sign/planet exert decisive Argala (intervention), while planets in the 12th, 10th, and 3rd cause Virodhargala (obstruction).
            """.trimIndent(),
            chartRuleKey = "JS_1_1_KARAKA_DRISHTI_ARGALA"
        ),
        CanonicalShastraVerseEntity(
            id = 202L,
            granthaCode = "JAIMINI_SUTRAS",
            granthaOrder = 2,
            skandhaCode = "ADHYAYA_1_UPADESA",
            chapterNumber = 2,
            verseReference = "Adhyaya 1 • Pada 2 • Sutras 1.2.1–1.2.124",
            domainCategory = "KARAKAMSA_SWAMSA",
            titleSanskrit = "अध्यायः १ पादः २ • कारकांश-स्वांशफलाध्यायः (इष्टदेवता-मोक्ष-वृत्तिनिर्णयः)",
            titleHindi = "अध्याय १ पाद २ • कारकांश एवं स्वांश लग्न अध्याय (आत्मकारक का नवांश, इष्टदेवता व वृत्ति)",
            titleEnglish = "Adhyaya 1 Pada 2 • Karakamsa & Swamsa Lagna: Soul Purpose, Ista-Devata & Profession",
            shlokaSanskrit = """
                अथ स्वांशो ग्रहाणां फलं ब्रूयात् ॥ १.२.१ ॥
                तत्र रवौ राजकार्यपरो नित्यम्, पूर्णेन्दौ भोगी विद्याजीवी च ॥ १.२.६२–६३ ॥
                जीवे कर्मयोगी शास्त्रविच्च, भृगौ राजकीयः शतवर्षी च ॥ १.२.६६–६७ ॥
                केतौ मोक्षं याति पापक्षेत्रे च काशीवासः ॥ १.२.७२, १.२.११६ ॥
                IAST: atha svāṃśo grahāṇāṃ phalaṃ brūyāt || 1.2.1 ||
                tatra ravau rājakāryaparo nityam, pūrṇendau bhogī vidyājīvī ca || 1.2.62–63 ||
            """.trimIndent(),
            arthHindi = """
                भावार्थ (जैमिनि सूत्र १.२): प्रथम अध्याय के द्वितीय पाद में महर्षि जैमिनि 'कारकांश लग्न' (आत्मकारक ग्रह नवांश कुण्डली D-9 में जिस राशि में स्थित होता है) से आत्मा के लक्ष्य, आजीविका और मोक्ष का विश्लेषण करते हैं:
                १. कारकांश राशि एवं ग्रह फल: कारकांश में या उससे दशम/लग्न में सूर्य हो तो राजसेवा व प्रशासन; पूर्ण चन्द्र व शुक्र हो तो विद्वान्, लेखक व वैभवशाली; मंगल हो तो रक्षा/रसायन/तकनीक; बुध हो तो वाणिज्य व कला; गुरु हो तो तत्त्वज्ञानी, दार्शनिक व धर्मनिष्ठ होता है।
                २. इष्टदेवता एवं मोक्ष (१.२.७२–११६): कारकांश से द्वादश भाव में स्थित ग्रह से जातक की 'इष्टदेवता' तथा मोक्ष का विचार किया जाता है। यदि कारकांश से १२वें में केतु या शुभ ग्रह हो, तो जातक परमपद (मोक्ष) प्राप्त करता है; और कारकांश से ५वें/९वें में गुरु-चन्द्र-शुक्र हों तो महान् ग्रन्थकार बनता है।
            """.trimIndent(),
            meaningEnglish = """
                Translation & Commentary (Jaimini Sutras Adhyaya 1 Pada 2): Pada 2 is devoted entirely to Karakamsa (the Navamsa sign occupied by the Atmakaraka):
                1. Karakamsa Career & Temperament: Sun in/aspecting Karakamsa gives state service and leadership; full Moon and Venus give literary mastery and luxury; Mars gives technical/strategic command; Mercury gives commerce and scholarship; Jupiter gives philosophical wisdom and dharmic authority.
                2. Ista-Devata & Moksha (1.2.72–116): The 12th house from Karakamsa reveals the guiding Ista-Devata and spiritual liberation; Ketu or benefics in the 12th from Karakamsa grant final emancipation (Moksha), while Jupiter/Mercury/Venus in the 5th from Karakamsa produce renowned authors and scholars.
            """.trimIndent(),
            chartRuleKey = "JS_1_2_KARAKAMSA"
        ),
        CanonicalShastraVerseEntity(
            id = 203L,
            granthaCode = "JAIMINI_SUTRAS",
            granthaOrder = 2,
            skandhaCode = "ADHYAYA_1_UPADESA",
            chapterNumber = 3,
            verseReference = "Adhyaya 1 • Padas 3 & 4 • Sutras 1.3.1–1.4.49",
            domainCategory = "ARUDHA_UPAPADA_RAJAYOGA",
            titleSanskrit = "अध्यायः १ पादः ३–४ • आरूढपद-दारपद-उपपदलग्नफलाध्यायः",
            titleHindi = "अध्याय १ पाद ३–४ • आरूढ लग्न (AL), श्रीमन्त योग एवं उपपद लग्न (UL) विवाह विचार",
            titleEnglish = "Adhyaya 1 Padas 3 & 4 • Arudha Lagna (AL) Status, Srimanta Wealth & Upapada (UL) Marriage",
            shlokaSanskrit = """
                यावदीशाश्रयं पदमृक्षाणाम् ॥ १.१.२९ / १.३.१ ॥
                स्वस्थे दारः, सुतस्थे तु तथैव ॥ १.१.३० ॥
                पदात् द्वादशे पापे व्ययः, एकादशे तु लाभो महान् ॥ १.३.४–८ ॥
                उपपदं पदं पश्यतोऽनुचरात्, तत्र शुभयुते दृष्टे वा स्त्रीसुखं दीर्घं च ॥ १.४.१–६ ॥
                IAST: yāvadīśāśrayaṃ padamṛkṣāṇām || 1.1.29 ||
                upapadaṃ padaṃ paśyato'nucarāt, tatra śubhayute dṛṣṭe vā strīsukhaṃ dīrghaṃ ca || 1.4.1–6 ||
            """.trimIndent(),
            arthHindi = """
                भावार्थ (जैमिनि सूत्र १.३ एवं १.४): महर्षि जैमिनि 'आरूढ पद (AL)' और 'उपपद लग्न (UL)' का अद्वितीय सिद्धांत देते हैं:
                १. आरूढ लग्न (AL — लोक-प्रतीति एवं ऐश्वर्य, पाद ३): लग्न से लग्नेश जितनी राशि आगे हो, लग्नेश से उतनी ही राशि आगे गिनने पर 'आरूढ लग्न (AL)' बनता है (यदि वह १ या ७वें पड़े तो उससे १०वां स्थान लिया जाता है)। AL से ११वें भाव में शुभ या उच्च ग्रह हों तो जातक बिना प्रयास के अपार धन पाता है; तथा AL और दारापद (A7) में मैत्री हो तो समाज में महान् प्रतिष्ठा मिलती है।
                २. उपपद लग्न (UL — विवाह एवं दाम्पत्य, पाद ४): द्वादश भाव के आरूढ पद को 'उपपद (UL)' कहते हैं। उपपद में या उपपद से द्वितीय भाव में शुभ ग्रह हों अथवा स्वराशि/उच्च का ग्रह हो, तो जीवनसाथी अत्यंत गुणवान्, कुलवान् और दीर्घायु होता है।
            """.trimIndent(),
            meaningEnglish = """
                Translation & Commentary (Jaimini Sutras Adhyaya 1 Padas 3 & 4):
                1. Arudha Lagna (AL — Tangible Manifestation & Status, Pada 3): Count as many signs from the Lagna Lord as the Lagna Lord is away from the Lagna (applying the 10th-house exception if it falls in the 1st or 7th). Benefics or exalted planets in the 11th from AL bestow effortless wealth (Srimanta Yoga), while planets in the 1st/7th/10th from AL elevate public renown.
                2. Upapada Lagna (UL — Marriage & Spouse Longevity, Pada 4): The Arudha Pada of the 12th house is the Upapada (UL). Benefics occupying or aspecting the UL and the 2nd from UL ensure a noble spouse and lifelong marital harmony.
            """.trimIndent(),
            chartRuleKey = "JS_1_3_4_ARUDHA_UPAPADA"
        ),
        CanonicalShastraVerseEntity(
            id = 204L,
            granthaCode = "JAIMINI_SUTRAS",
            granthaOrder = 2,
            skandhaCode = "ADHYAYA_2_AYUS_DASHA",
            chapterNumber = 4,
            verseReference = "Adhyaya 2 • Padas 1 to 4 • Sutras 2.1.1–2.4.37",
            domainCategory = "AYURDAYA_CHARA_STHIRA_DASHA",
            titleSanskrit = "अध्यायः २ पादः १–४ • त्रिविधायुर्दायः कक्ष्याह्रासवृद्धी चर-स्थिर-शूलदशाश्च",
            titleHindi = "अध्याय २ पाद १–४ • जैमिनि त्रिविध आयुर्दाय, कक्ष्या वृद्धि/ह्रास तथा चर, स्थिर व नवांश दशा",
            titleEnglish = "Adhyaya 2 Padas 1–4 • Three-Pair Ayurdaya, Kakshya Vriddhi & Jaimini Chara/Sthira Dashas",
            shlokaSanskrit = """
                पितृलाभेशयोः प्राणिस्तथा मन्देन्दुलग्नयोः ।
                लग्नहोरापतिभ्यां च त्रिधायायुर्निधीयते ॥ २.१.१–३ ॥
                चरमे स्थिरे द्वन्द्वे वा दीर्घं मध्यं तथाऽल्पकम् ॥ २.१.४–६ ॥
                केंद्रत्रिकोणेषु गुरौ चन्द्रे वा कक्ष्यावृद्धिः ॥ २.१.२२ ॥
                पद्मक्रमो व्युत्क्रमश्च नवमस्य प्रकृतितश्चरदशायाम् ॥ २.३–४ ॥
                IAST: pitṛlābheśayoḥ prāṇistathā mandendulagnayoḥ |
                lagnahorāpatibhyāṃ caidhāyurnidhīyate || 2.1.1–3 ||
            """.trimIndent(),
            arthHindi = """
                भावार्थ (जैमिनि सूत्र अध्याय २, पाद १–४): द्वितीय अध्याय में महर्षि जैमिनि आयु-निर्णय (Ayurdaya) और राशि-दशाओं (Chara, Sthira, Shoola, Navamsa Dasha) का गणितीय नियम देते हैं:
                १. त्रि-युग्म जैमिनि आयुर्दाय (२.१.१–६): (क) लग्नेश व अष्टमेश, (ख) लग्न व चन्द्रमा, तथा (ग) लग्न व होरा लग्न—इन तीन युग्मों के चर, स्थिर व द्विस्वभाव राशियों में होने से दीर्घायु, मध्यायु या अल्पायु निर्धारित होती है।
                २. कक्ष्या-वृद्धि (२.१.२२): यदि बृहस्पति लग्न या आत्मकारक के साथ हो अथवा शुभ ग्रह केन्द्र-त्रिकोण में हों, तो 'कक्ष्या-वृद्धि' होकर मध्यायु दीर्घायु में और दीर्घायु शतायु में परिवर्तित हो जाती है।
                ३. जैमिनि चर दशा (पाद ३–४): नवम भाव के विषमपद या समपद होने के अनुसार मेषादि राशियों की सव्य (Padakrama) या अपसव्य (Vyutkrama) चर दशा चलती है। जिस राशि की दशा में आत्मकारक, अमात्यकारक, दाराकारक या पंचमेश/नवमेश हों, उस दशा में सर्वोच्च राजयोग फलित होता है।
            """.trimIndent(),
            meaningEnglish = """
                Translation & Commentary (Jaimini Sutras Adhyaya 2 Padas 1–4):
                1. Three-Pair Jaimini Ayurdaya (2.1.1–6): Longevity compartment (Alpayu, Madhyayu, Purnayu) is determined by the sign modalities (Movable, Fixed, Dual) of three pairs: (a) Lagna Lord & 8th Lord, (b) Lagna & Moon, and (c) Lagna & Hora Lagna.
                2. Kakshya-Vriddhi Upgrade (2.1.22): When Jupiter or Venus occupies the Lagna/Atmakaraka or unblemished Kendras/Trikonas, Kakshya-Vriddhi upgrades the longevity bracket by one full tier.
                3. Jaimini Chara Dasha (Padas 3–4): Sign-based periods progress zodiacally (Padakrama) or anti-zodiacally (Vyutkrama) according to the odd/even group of the 9th house from Lagna, with each sign's duration measured by the distance to its lord.
            """.trimIndent(),
            chartRuleKey = "JS_2_AYUS_CHARA_DASHA"
        )
    )

    // =========================================================================
    // 3. LAGHU PARASHARI (लघुपाराशरी / उडुदायप्रदीपः — 42 Shlokas in 5 Adhyayas)
    // =========================================================================
    private fun laghuParashariVerses(): List<CanonicalShastraVerseEntity> = listOf(
        CanonicalShastraVerseEntity(
            id = 301L,
            granthaCode = "LAGHU_PARASHARI",
            granthaOrder = 3,
            skandhaCode = "SANJNA_YOGAKARAKA",
            chapterNumber = 1,
            verseReference = "Adhyayas 1–2 • Shlokas 1–16 (Sanjna & Yogakaraka)",
            domainCategory = "FUNCTIONAL_LORDS_YOGAKARAKA",
            titleSanskrit = "अध्यायः १–२ • संज्ञाध्यायो योगकारकाध्यायश्च (त्रिकोणेश-केन्द्रेश-केन्द्राधिपत्यदोषः)",
            titleHindi = "अध्याय १–२ • लघुपाराशरी मूल सिद्धान्त (त्रिषडाय, केन्द्राधिपत्य दोष एवं योगकारक नियम)",
            titleEnglish = "Adhyayas 1–2 • Functional Benefics/Malefics, Kendradhipatya Dosha & Yogakaraka Law",
            shlokaSanskrit = """
                सर्वे त्रिकोणनेतारो ग्रहाः शुभफलप्रदाः ।
                पतयस्त्रिषडायानां यदि पापाय केवलम् ॥ ५ ॥
                न दिशन्ति शुभं नृणां सौम्याः केन्द्राधिपा यदि ।
                क्रूराश्चेदशुभं ह्येतत्प्रबलं उत्तरोत्तरम् ॥ ८ ॥
                केन्द्रत्रिकोणनेतारौ दोषयुक्तौ अपि स्वयम् ।
                सम्बन्धमात्रान्बलिनौ भवेतां योगकारकौ ॥ १३ ॥
                IAST: sarve trikoṇanetāro grahāḥ śubhaphalapradāḥ |
                patayastriṣaḍāyānāṃ yadi pāpāya kevalam || 5 ||
                kendratrikoṇanetārau doṣayuktau api svayam |
                sambandhamātrānbalinau bhavetāṃ yogakārakau || 13 ||
            """.trimIndent(),
            arthHindi = """
                भावार्थ (लघुपाराशरी / उडुदायप्रदीपः श्लोक १–१६): पाराशरी दशा-फल की कुंजीभूत 'लघुपाराशरी' के सर्वोच्च सूत्र:
                १. त्रिकोणेश एवं त्रिषडायेश नियम (श्लोक ५): सभी त्रिकोणों (१, ५, ९) के स्वामी ग्रह सदैव शुभ फलदायक होते हैं; जबकि त्रिषडाय (३, ६, ११) के स्वामी ग्रह पापफलदायक होते हैं।
                २. अष्टमेश एवं परतन्त्र नियम (श्लोक ६–७): अष्टमेश (जो लग्न से द्वादश का नवम है) परतन्त्र होता है और दूसरी राशि के अनुसार फल देता है, किन्तु यदि वह लग्नेश भी हो (जैसे मेष में मंगल, तुला में शुक्र) तो सर्वथा शुभ होता है।
                ३. केन्द्राधिपत्य दोष (श्लोक ८): नैसर्गिक शुभ ग्रह (गुरु, शुक्र, शुभ बुध, पूर्ण चन्द्र) यदि केन्द्र (४, ७, १०) के स्वामी हों तो शुभ फल नहीं देते (केन्द्राधिपत्य दोष); और नैसर्गिक क्रूर ग्रह (सूर्य, मंगल, शनि) केन्द्र के स्वामी होकर अपना क्रूर-दोष त्याग देते हैं।
                ४. सर्वोच्च राजयोगकारक सूत्र (श्लोक १३–१४): जो एक ही ग्रह केन्द्र और त्रिकोण दोनों का स्वामी हो (जैसे वृषभ/तुला में शनि, कर्क/सिंह में मंगल, मकर/कुम्भ में शुक्र), अथवा केन्द्रेश और त्रिकोणेश का परस्पर सम्बन्ध (क्षेत्र, दृष्टि, युति) हो, तो वे दोषयुक्त होते हुए भी प्रबल 'राजयोगकारक' बन जाते हैं।
            """.trimIndent(),
            meaningEnglish = """
                Translation & Commentary (Laghu Parashari / Ududaya Pradipa, Shlokas 1–16): The foundational axioms of Parashari functional lordship:
                1. Trikona vs. Trishadaya Rule (Shloka 5): Lords of Trikonas (1st, 5th, 9th) are universally auspicious in all Lagnas, whereas lords of Trishadaya houses (3rd, 6th, 11th) act as functional malefics.
                2. Paratantra & 8th-Lord Exception (Shlokas 6–7): The 2nd and 12th lords act according to their co-tenants and other sign lordship; the 8th lord is auspicious if it simultaneously rules the 1st house (Mars for Aries, Venus for Libra) or is the Sun/Moon.
                3. Kendradhipatya Dosha (Shloka 8): Natural benefics (Jupiter, Venus, Mercury, waxing Moon) lose their beneficence when ruling Kendras (4, 7, 10), whereas natural malefics shed their maleficence when ruling Kendras.
                4. Supreme Yogakaraka Law (Shlokas 13–14): A single planet ruling both a Kendra and a Trikona—or a Kendra lord and Trikona lord linked by exchange, conjunction, or mutual aspect—becomes a sovereign Raja-Yogakaraka.
            """.trimIndent(),
            chartRuleKey = "LP_YOGAKARAKA_KENDRADHIPATYA"
        ),
        CanonicalShastraVerseEntity(
            id = 302L,
            granthaCode = "LAGHU_PARASHARI",
            granthaOrder = 3,
            skandhaCode = "MARAKA_RAHU_KETU",
            chapterNumber = 3,
            verseReference = "Adhyaya 3 • Shlokas 17–24 (Rahu-Ketu & Maraka Rules)",
            domainCategory = "MARAKA_RAHU_KETU",
            titleSanskrit = "अध्यायः ३ • राहुकेतुस्वभावो मारकनिर्णयाध्यायश्च (द्वितीय-सप्तमेश-शनिमारकत्वम्)",
            titleHindi = "अध्याय ३ • राहु-केतु का छाया-योगकारक नियम एवं द्वितीय-सप्तम मारक निर्णय",
            titleEnglish = "Adhyaya 3 • Rahu-Ketu Chhaya Yogakaraka Rule & 2nd/7th House Maraka Hierarchy",
            shlokaSanskrit = """
                यद्यद्भावगतावापि यद्यद्भावेशसंयुतौ ।
                तत्तत्फलानि प्रबलौ प्रदिशेतां तमोग्रहौ ॥ १७ ॥
                केन्द्रकोणे तदायाताौ भवेतां योगकारकौ ॥ १८ ॥
                आयुषोऽन्त्यं स्थलं प्राप्य द्वितीयद्वादशाधिपौ ।
                सप्तमेशो विशेषेण प्रबलौ मारकौ स्मृतौ ॥ १९–२० ॥
                IAST: yadyadbhāvagatāvāpi yadyadbhāveśasaṃyutau |
                tattatphalāni prabalau pradiśetāṃ tamograhau || 17 ||
                kendrakoṇe tadāyātau bhavetāṃ yogakārakau || 18 ||
            """.trimIndent(),
            arthHindi = """
                भावार्थ (लघुपाराशरी श्लोक १७–२४):
                १. राहु-केतु का योगकारकत्व (श्लोक १७–१८): छायाग्रह राहु और केतु जिस भाव में बैठते हैं और जिस भावेश के साथ युत होते हैं, उसी के अनुसार प्रबल फल देते हैं। यदि राहु या केतु केन्द्र में बैठकर त्रिकोणेश से युत/दृष्ट हो, या त्रिकोण में बैठकर केन्द्रेश से युत/दृष्ट हो, तो वह स्वयं 'प्रबल राजयोगकारक' बन जाता है।
                २. मारक निर्णय एवं शनि का अपवाद (श्लोक १९–२४): अष्टम से अष्टम (तृतीय) और तृतीय से अष्टम (दशम) परमायु स्थान हैं; उनसे द्वादश होने के कारण द्वितीय और सप्तम भाव मारक स्थान हैं। द्वितीयेश, सप्तमेश और उन भावों में स्थित पापग्रह मारक होते हैं; और पापकर्मा शनि यदि मारक के साथ सम्बन्ध करे तो अन्य सभी मारकों का अतिक्रमण कर स्वयं प्रबल मारक बन जाता है।
            """.trimIndent(),
            meaningEnglish = """
                Translation & Commentary (Laghu Parashari, Shlokas 17–24):
                1. Rahu & Ketu as Chhaya Yogakarakas (Shlokas 17–18): The lunar nodes Rahu and Ketu adopt the functional nature of the house they occupy and the lord they conjoin. If posited in a Kendra and conjoined/aspected by a Trikona lord—or posited in a Trikona and linked with a Kendra lord—Rahu or Ketu acts as a first-rate Raja-Yogakaraka.
                2. Maraka Hierarchy & Saturn's Rule (Shlokas 19–24): Because the 8th and 3rd houses govern longevity, the 12th from them—the 7th and 2nd houses—are Maraka (vitality-testing) houses. The 2nd lord is stronger than the 7th lord as a Maraka, and Saturn associated with a Maraka lord supersedes all others during vitality-sensitive periods.
            """.trimIndent(),
            chartRuleKey = "LP_RAHU_KETU_MARAKA"
        ),
        CanonicalShastraVerseEntity(
            id = 303L,
            granthaCode = "LAGHU_PARASHARI",
            granthaOrder = 3,
            skandhaCode = "DASHA_PHALA_ADHYAYA",
            chapterNumber = 4,
            verseReference = "Adhyayas 4–5 • Shlokas 25–42 (Dasha-Phala & Lagna Matrix)",
            domainCategory = "DASHA_ANTARDASHA_SAMBANDHA",
            titleSanskrit = "अध्यायः ४–५ • दशाफलाध्यायो द्वादशलग्नयोगकारकनिर्णयश्च",
            titleHindi = "अध्याय ४–५ • विंशोत्तरी महादशा-अन्तर्दशा फल एवं १२ लग्नों के शुभ-अशुभ ग्रह",
            titleEnglish = "Adhyayas 4–5 • Vimshottari Dasha-Antardasha Fruition & 12-Lagna Functional Matrix",
            shlokaSanskrit = """
                स्वदशायां फलं ब्रूयुर्ग्रहाः स्वात्मगुणान्वितम् ।
                समानधर्मिणां तेषां मध्यकाले फलं स्मृतम् ॥ २५ ॥
                असम्बन्धितयोगे तु योगकारकदायके ।
                राहुकेत्वोर्दशापाके शुभं ब्रूयाद्विचक्षणः ॥ ३६ ॥
                IAST: svadaśāyāṃ phalaṃ brūyurgrahāḥ svātmaguṇānvitam |
                samānadharmiṇāṃ teṣāṃ madhyakāle phalaṃ smṛtam || 25 ||
            """.trimIndent(),
            arthHindi = """
                भावार्थ (लघुपाराशरी श्लोक २५–४२):
                १. महादशा एवं समधर्मी अन्तर्दशा (श्लोक २५–३२): प्रत्येक ग्रह अपनी महादशा में अपने भाव-स्वामित्व और सम्बन्ध के अनुसार फल देता है, किन्तु वह फल उसकी अपनी अन्तर्दशा में पूर्ण न मिलकर उसके 'समानधर्मी' (सहयोगी केन्द्रेश/त्रिकोणेश) ग्रह की अन्तर्दशा में सर्वाधिक फलित होता है।
                २. असम्बन्धी शुभ ग्रह की भुक्ति एवं राहु-केतु (श्लोक ३३–३६): यदि किसी राजयोगकारक ग्रह की महादशा में असम्बन्धी शुभ त्रिकोणेश की भुक्ति आए या शुभ-स्थित राहु/केतु की भुक्ति आए, तो वह भी राजयोग के फल को आगे बढ़ाती है।
                ३. द्वादश लग्न सारणी (अध्याय ५): मेष से मीन तक प्रत्येक लग्न के लिए कौन-सा ग्रह शुभ, पापी, योगकारक और मारक है, उसका अचूक निर्णय इसी नियम से किया जाता है।
            """.trimIndent(),
            meaningEnglish = """
                Translation & Commentary (Laghu Parashari, Shlokas 25–42):
                1. The Samadharmi Antardasha Principle (Shlokas 25–32): A Mahadasha lord delivers its peak Raja or Dhana Yoga results not in its own Swa-Bhukti, but during the Antardasha (Bhukti) of a 'Samadharmi' planet—one sharing functional auspiciousness and mutual Sambandha (exchange, conjunction, or aspect).
                2. Unconnected Benefics & Nodes in Dasha (Shlokas 33–36): During a Yogakaraka's Mahadasha, the Antardasha of an auspicious Trikona lord or a Kendra/Trikona-placed Rahu/Ketu amplifies royal success.
                3. 12-Lagna Functional Matrix (Adhyaya 5): Applies these 42 verses systematically across Aries through Pisces ascendants.
            """.trimIndent(),
            chartRuleKey = "LP_DASHA_LAGNA_MATRIX"
        )
    )

    // =========================================================================
    // 4. LAGHU JATAKA (लघुजातकम् — Acharya Varahamihira, 13 Adhyayas)
    // =========================================================================
    private fun laghuJatakaVerses(): List<CanonicalShastraVerseEntity> = listOf(
        CanonicalShastraVerseEntity(
            id = 401L,
            granthaCode = "LAGHU_JATAKA",
            granthaOrder = 4,
            skandhaCode = "PRADESHA_JANMA_AYUS",
            chapterNumber = 1,
            verseReference = "Adhyayas 1–6 • Shlokas 1.1–6.18",
            domainCategory = "RASI_GRAHA_AYUS_ARISHTA",
            titleSanskrit = "अध्यायः १–६ • राशिग्रहप्रभेदो निषेकजन्मारिष्टायुर्दायाध्यायश्च (वराहमिहिरः)",
            titleHindi = "अध्याय १–६ • राशि-ग्रह प्रभेद, जन्म-विचार, अरिष्ट-भंग एवं आयुर्दाय (लघुजातकम्)",
            titleEnglish = "Adhyayas 1–6 • Rasi & Graha Foundations, Birth, Arishta Cancellation & Ayurdaya",
            shlokaSanskrit = """
                यदुपचितं अन्यजन्मनि शुभाशुभं तस्य कर्मणः पक्तिम् ।
                व्यञ्जयति शास्त्रमेतत् तमसि द्रव्याणि दीप इव ॥ १.३ ॥
                बलवान् गुरुर्लग्नस्थः सर्वारिष्टानि नाशयत्याशु ।
                स्वोच्चसुहृद्वर्गस्थाः कुर्वन्ति ग्रहाः परमायुः ॥ ५.७, ६.२ ॥
                IAST: yadupacitaṃ anyajanmani śubhāśubhaṃ tasya karmaṇaḥ paktim |
                vyañjayati śāstrametat tamasi dravyāṇi dīpa iva || 1.3 ||
            """.trimIndent(),
            arthHindi = """
                भावार्थ (लघुजातकम् १–६): आचार्य वराहमिहिर अपने 'बृहज्जातक' के साररूप 'लघुजातकम्' में कहते हैं:
                १. होराशास्त्र की दीप-उपमा (१.३): पूर्वजन्म में अर्जित शुभ-अशुभ कर्मों के परिपाक (प्रारब्ध) को यह होरा-शास्त्र ठीक उसी प्रकार प्रकाशित कर देता है, जैसे अन्धकार में रखी वस्तुओं को दीपक दिखा देता है।
                २. अरिष्ट-भंग एवं परमायु (अध्याय ५–६): लग्न या केन्द्र में स्थित बलवान् देवगुरु बृहस्पति अकेले ही समस्त अरिष्टों का नाश कर देते हैं; तथा स्वोच्च, स्वराशि और मित्र वर्गों में स्थित ग्रह जातक को परमायु और उत्तम स्वास्थ्य प्रदान करते हैं।
            """.trimIndent(),
            meaningEnglish = """
                Translation & Commentary (Laghu Jataka Adhyayas 1–6): Acharya Varahamihira distills his magnum opus into Laghu Jataka ('The Concise Nativity'):
                1. The Lamp Metaphor of Horoscopy (1.3): Just as a lamp illuminates objects hidden in darkness, the science of Hora reveals the ripening of auspicious and inauspicious karmas accumulated in past lives.
                2. Arishta-Bhanga & Longevity (Adhyayas 5–6): A strong Jupiter in the Ascendant or Kendra single-handedly dispels all natal afflictions, while planets in exaltation, own sign, and friendly Vargas confer full longevity.
            """.trimIndent(),
            chartRuleKey = "LJ_PRADESHA_AYUS"
        ),
        CanonicalShastraVerseEntity(
            id = 402L,
            granthaCode = "LAGHU_JATAKA",
            granthaOrder = 4,
            skandhaCode = "ASHTAKAVARGA_KARMA_YOGA",
            chapterNumber = 7,
            verseReference = "Adhyayas 7–13 • Shlokas 7.1–13.16",
            domainCategory = "ASHTAKAVARGA_RAJAYOGA_NASHTA",
            titleSanskrit = "अध्यायः ७–१३ • अष्टकवर्ग-जीवाजीव-राजयोग-नाभस-स्त्रीजातक-नष्टजातकाध्यायः",
            titleHindi = "अध्याय ७–१३ • अष्टकवर्ग, आजीविका (जीवाजीव), राजयोग, नाभस, स्त्रीजातक एवं नष्टजातक",
            titleEnglish = "Adhyayas 7–13 • Ashtakavarga, Livelihood, Raja Yogas, Nabhasa, Stri-Jataka & Lost Horoscopes",
            shlokaSanskrit = """
                अष्टकवर्गे बिन्दुभिः शुभफलमाधिक्यतो विनिर्दिश्यम् ।
                अर्थसम्पदं दशमेशो यस्य नवांशे तदीशाच्च ॥ ७.१, ८.२ ॥
                वर्गोत्तमगैश्चन्द्रादिभिश्च चत्वारिंशदादिभिर्योगैः ।
                राजानः प्रसूयन्ते नाभसयोगाश्च कीर्तिताः ॥ ९.४, १०.१ ॥
                IAST: aṣṭakavarge bindubhiḥ śubhaphalamādhikyato vinirdiśyam |
                arthasampadaṃ daśameśo yasya navāṃśe tadīśācca || 7.1, 8.2 ||
            """.trimIndent(),
            arthHindi = """
                भावार्थ (लघुजातकम् ७–१३):
                १. अष्टकवर्ग एवं जीवाजीव (अध्याय ७–८): अष्टकवर्ग में जिस राशि/भाव में शुभ बिन्दुओं (रेखाओं) की अधिकता हो (विशेषतः ३०+ सर्वाष्टकवर्ग बिन्दु), वहाँ गोचर और दशा में महान् अभ्युदय होता है। आजीविका और धन की प्राप्ति दशम भाव के ग्रहों तथा दशमेश के नवांशेश से होती है।
                २. राजयोग, नाभस एवं स्त्रीजातक (अध्याय ९–११): वर्गोत्तम या स्वोच्च ग्रहों के केन्द्र में होने से राजयोग बनता है; नाभस योग जीवन भर प्रभावी रहते हैं; तथा स्त्रीजातक में सप्तम-अष्टम व त्रिंशांश से सौभाग्य देखा जाता है।
                ३. नष्टजातक (अध्याय १३): प्रश्न-लग्न, द्रेष्काण और ऋतु से अज्ञात जन्मसमय का पुनर्निर्माण किया जाता है।
            """.trimIndent(),
            meaningEnglish = """
                Translation & Commentary (Laghu Jataka Adhyayas 7–13):
                1. Ashtakavarga & Livelihood (Adhyayas 7–8): Houses and signs rich in Ashtakavarga bindus (especially 30+ in Sarvashtakavarga) yield abundant prosperity during transits and Dashas; career and wealth flow through the 10th-house planets and the Navamsa dispositor of the 10th Lord.
                2. Raja Yogas, Nabhasa & Stri-Jataka (Adhyayas 9–11): Vargottama or exalted planets in Kendras generate sovereign Raja Yogas; Nabhasa patterns shape lifelong vocation; and Stri-Jataka evaluates the 7th, 8th, and Trimshamsa (D-30).
                3. Nashtajataka (Adhyaya 13): Reconstructs unknown birth charts from Prashna Lagna and Drekkana.
            """.trimIndent(),
            chartRuleKey = "LJ_ASHTAKAVARGA_KARMA_YOGA"
        )
    )

    // =========================================================================
    // 5. VRIDDHA YAVANA JATAKA, VOL 2 (वृद्धयवनजातकम् — Minaraja, Chapters 40–71)
    // =========================================================================
    private fun vriddhaYavanaVol2Verses(): List<CanonicalShastraVerseEntity> = listOf(
        CanonicalShastraVerseEntity(
            id = 501L,
            granthaCode = "VRIDDHA_YAVANA_VOL2",
            granthaOrder = 5,
            skandhaCode = "ADHYAYA_40_TO_53",
            chapterNumber = 40,
            verseReference = "Vol. 2 • Adhyayas 40–46 • Dwigraha & Trigraha Yutis",
            domainCategory = "YUTI_40_46",
            titleSanskrit = "अध्यायः ४०–४६ • द्विग्रह-त्रिग्रह-चतुर्ग्रहसंयोगफलाध्यायः (मीनराजकृतः)",
            titleHindi = "अध्याय ४०–४६ • वृद्धयवनजातक (भाग २): द्विग्रह, त्रिग्रह एवं बहुग्रह युति फल (मीनराज)",
            titleEnglish = "Chapters 40–46 • Minaraja's Two-Planet, Three-Planet & Multi-Planet Conjunctions",
            shlokaSanskrit = """
                रविचन्द्रसमायोगे शिल्पशास्त्रविचक्षणः ।
                चन्द्रजीवसमायोगे धर्मशीलः कुलप्रदीपः ॥ ४०.२, ४१.८ ॥
                बुधशुक्रसमायोगे वाग्मी धनसमन्वितः ।
                त्रयाणां शुभखेटानां योगे राजा भवेन्नरः ॥ ४३.१२, ४५.४ ॥
                IAST: candrajīvasamāyoge dharmaśīlaḥ kulapradīpaḥ || 41.8 ||
                budhaśukrasamāyoge vāgmī dhanasamanvitaḥ || 43.12 ||
            """.trimIndent(),
            arthHindi = """
                भावार्थ (वृद्धयवनजातकम्, भाग २, अध्याय ४०–४६): यवनेश्वर मीनराज द्वारा रचित 'वृद्धयवनजातक' के द्वितीय खण्ड (अध्याय ४०–४६) में द्विग्रह और त्रिग्रह संयोगों का विस्तृत वर्णन है:
                १. द्विग्रह संयोग: सूर्य-बुध की युति से शास्त्रज्ञ व राजमान्य; चन्द्र-गुरु की युति से धर्मात्मा, कुलदीपक और धनी; बुध-शुक्र की युति से वाग्मी, संगीत-कला प्रेमी और कोषाध्यक्ष; तथा गुरु-शुक्र की युति से सर्वोच्च नीतिज्ञ व राजमन्त्रणा प्रमुख होता है।
                २. त्रिग्रह एवं चतुर्ग्रह संयोग (अध्याय ४४–४६): जब तीन या चार ग्रह (विशेषतः चन्द्र, बुध, गुरु, शुक्र) एक ही भाव में युत होते हैं, तो जातक राजा के समान ऐश्वर्यशाली, सेनापति या विशाल संस्थान का अधिपति होता है।
            """.trimIndent(),
            meaningEnglish = """
                Translation & Commentary (Vriddha Yavana Jataka Vol. 2, Chapters 40–46): In Chapters 40 through 46 of Volume 2, Minaraja presents an encyclopedic treatment of 2-planet, 3-planet, and 4-planet conjunctions:
                1. Two-Planet Yutis (Ch. 40–43): Sun-Mercury produces an erudite administrator; Moon-Jupiter produces a dharmic pillar of the family; Mercury-Venus produces an eloquent financier and connoisseur of arts; Jupiter-Venus produces a chief counselor and treasury head.
                2. Three- & Four-Planet Conjunctions (Ch. 44–46): Three or more planets conjoining in a Kendra or Trikona forge sovereign authority and multi-domain mastery.
            """.trimIndent(),
            chartRuleKey = "VYJ_40_46_YUTIS"
        ),
        CanonicalShastraVerseEntity(
            id = 502L,
            granthaCode = "VRIDDHA_YAVANA_VOL2",
            granthaOrder = 5,
            skandhaCode = "ADHYAYA_40_TO_53",
            chapterNumber = 47,
            verseReference = "Vol. 2 • Adhyayas 47–55 • Pravrajya, Nabhasa & Raja Yogas",
            domainCategory = "RAJAYOGA_47_55",
            titleSanskrit = "अध्यायः ४७–५५ • प्रव्रज्या-नाभस-सार्वभौमराजयोगाध्यायः",
            titleHindi = "अध्याय ४७–५५ • प्रव्रज्या (संन्यास), नाभस योग एवं सार्वभौम राजयोग अध्याय",
            titleEnglish = "Chapters 47–55 • Ascetic Yogas, Nabhasa Patterns & Minaraja's Sovereign Raja Yogas",
            shlokaSanskrit = """
                स्वोच्चस्थैस्त्रिभिराद्यैश्च केन्द्रकोणसमाश्रितैः ।
                जायते पृथिवीनाथो मीनराजस्य भाषितम् ॥ ५१.३ ॥
                लग्नाधिपो बली केन्द्रे गुरुशुक्रनिरीक्षितः ।
                चामरछत्रसंयुक्तो राजयोगो महाफलः ॥ ५२.११ ॥
                IAST: svoccasthaistribhirādyaiśca kendrakoṇasamāśritaiḥ |
                jāyate pṛthivīnātho mīnarājasya bhāṣitam || 51.3 ||
            """.trimIndent(),
            arthHindi = """
                भावार्थ (वृद्धयवनजातकम्, अध्याय ४७–५५):
                १. प्रव्रज्या एवं तत्त्वज्ञान (अध्याय ४७–४८): एक राशि में चार ग्रह और चन्द्रमा पर शनि/गुरु का प्रभाव जातक को दार्शनिक या संन्यासी बनाता है।
                २. मीनराज के सार्वभौम राजयोग (अध्याय ५१–५५): तीन या अधिक ग्रह स्वोच्च या स्वराशि में होकर केन्द्र-त्रिकोण में बैठें, अथवा बलवान् लग्नेश केन्द्र में गुरु और शुक्र से दृष्ट हो, तो जातक छत्र-चामर से सुशोभित राजतुल्य पद, अखण्ड कीर्ति और दीर्घायु प्राप्त करता है।
            """.trimIndent(),
            meaningEnglish = """
                Translation & Commentary (Vriddha Yavana Jataka Vol. 2, Chapters 47–55):
                1. Pravrajya & Philosophical Renunciation (Ch. 47–48): Multi-planet clusters aspected by Saturn or Jupiter turn the mind toward spiritual mastery and renunciation.
                2. Minaraja's Sovereign Raja Yogas (Ch. 51–55): Three or more planets in exaltation or own sign in Kendras/Trikonas, or a powerful Ascendant Lord in a Kendra aspected by Jupiter and Venus, confer royal insignia, vast estates, and enduring fame.
            """.trimIndent(),
            chartRuleKey = "VYJ_47_55_RAJAYOGA"
        ),
        CanonicalShastraVerseEntity(
            id = 503L,
            granthaCode = "VRIDDHA_YAVANA_VOL2",
            granthaOrder = 5,
            skandhaCode = "ADHYAYA_56_TO_71",
            chapterNumber = 56,
            verseReference = "Vol. 2 • Adhyayas 56–71 • Stri-Jataka, Drekkana, Karma & Niryana",
            domainCategory = "STRI_KARMA_56_71",
            titleSanskrit = "अध्यायः ५६–७१ • स्त्रीजातक-द्रेष्काण-नवांश-कर्मजीव-अरिष्टनिर्याणाध्यायः",
            titleHindi = "अध्याय ५६–७१ • स्त्रीजातक, द्रेष्काण-नवांश स्वरूप, कर्मजीव एवं उपसंहार (अध्याय ५६–७१)",
            titleEnglish = "Chapters 56–71 • Stri-Jataka, Drekkana/Navamsa Forms, Livelihood & Concluding Synthesis",
            shlokaSanskrit = """
                सप्तमे शुभसंयुक्ते सौम्यराशौ निशाकरे ।
                पतिव्रता महाभागा राजपत्नी प्रजायते ॥ ५६.४ ॥
                दशमस्थैर्ग्रहैर्वृत्तिं नवांशेशेन वा वदेत् ।
                इति वृद्धयवने शास्त्रे मीनराजेन कीर्तितम् ॥ ६४.२, ७१.२० ॥
                IAST: daśamasthairgrahairvṛttiṃ navāṃśeśena vā vadet |
                iti vṛddhayavane śāstre mīnarājena kīrtitam || 64.2, 71.20 ||
            """.trimIndent(),
            arthHindi = """
                भावार्थ (वृद्धयवनजातकम्, अध्याय ५६–७१):
                १. स्त्रीजातक एवं सौभाग्य (अध्याय ५६–५९): चन्द्रमा और लग्न सौम्य राशियों में हों तथा सप्तम-अष्टम भाव शुभ-दृष्ट हों, तो स्त्री राजपत्नी के समान ऐश्वर्यशालिनी और सुभगा होती है।
                २. द्रेष्काण, नवांश एवं कर्मजीव (अध्याय ६०–७१): जन्म-लग्न के द्रेष्काण (D-3) और नवांश (D-9) से जातक का बाह्य व आन्तरिक व्यक्तित्व तथा दशम भाव व दशमेश के नवांशेश से आजीविका एवं जीवन के उत्तरार्ध की सिद्धि निश्चित होती है।
            """.trimIndent(),
            meaningEnglish = """
                Translation & Commentary (Vriddha Yavana Jataka Vol. 2, Chapters 56–71):
                1. Stri-Jataka & Queenly Felicity (Ch. 56–59): Harmonious Lagna and Moon placements paired with benefic influence on the 7th and 8th houses bestow queenly fortune and marital longevity.
                2. Drekkana, Navamsa & Karma-Jiva Culmination (Ch. 60–71): The rising Drekkana (D-3) and Navamsa (D-9) define physical stature and inner skill, while 10th-house occupants and the 10th Lord's Navamsa ruler govern career success through the close of Chapter 71.
            """.trimIndent(),
            chartRuleKey = "VYJ_56_71_STRI_KARMA"
        )
    )
}
