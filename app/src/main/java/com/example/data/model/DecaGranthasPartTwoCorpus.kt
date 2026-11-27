package com.example.data.model

import com.example.data.local.CanonicalShastraVerseEntity

/**
 * Part 2 of the 10 Canonical Jyotish Granthas Corpus (Granthas 6..10):
 * 6. Jatakabharana (जातकाभरणम् — ढुण्ढिराजः) — Birth Years, House Results, Yogas & Dasha
 * 7. Jataka Alankara (जातकालङ्कारः — गणेशदैवज्ञः) — Short Book in Verse on Birth Charts
 * 8. Chamatkara Chintamani (चमत्कारचिन्तामणिः — नारायणभट्टः) — One Lively Verse per Planet in 12 Houses
 * 9. Bhrigu Sutram (भृगुसूत्रम् — महर्षिभृगुः) — Short Sutras on Each Planet in 12 Houses
 * 10. Manasagari (मानसागरी — मानसागराचार्यः) — Birth Details, House Lords, Yogas & Dashas
 */
object DecaGranthasPartTwoCorpus {

    fun getPartTwoVerses(): List<CanonicalShastraVerseEntity> = listOf(
        // =====================================================================
        // 6. JATAKABHARANA (जातकाभरणम् — दैवज्ञ ढुण्ढिराजः)
        // =====================================================================
        CanonicalShastraVerseEntity(
            id = 601L,
            granthaCode = "JATAKABHARANA",
            granthaOrder = 6,
            skandhaCode = "SAMVATSARA_PANCHANGA_ADHYAYA",
            chapterNumber = 1,
            verseReference = "Jatakabharana • Samvatsara-Ayana-Ritu-Masa-Vara-Nakshatra-Yoga-Karana Adhyaya",
            domainCategory = "Birth Years (60 Samvatsaras) & Panchanga Natal Phala",
            titleSanskrit = "षष्टिसंवत्सर-अयन-ऋतु-मास-तिथि-वार-नक्षत्र-योग-करण-जन्मफलानि",
            titleHindi = "षष्टि संवत्सर (प्रभवादि ६० वर्ष), अयन, ऋतु, मास एवं पञ्चाङ्ग जन्मफल",
            titleEnglish = "Natal Results of the 60 Jovian Years (Samvatsaras), Solstices, Seasons, Lunar Months & Five Limbs",
            shlokaSanskrit = """
                प्रभवादिषष्ट्यब्देषु जातः क्रमेण संचयपरः सत्यवादी श्रीमान् पण्डितः।
                उत्तरायणे जातो दीर्घायुस्तेजस्वी परोपकारी दक्षिणायाने तु कर्मठो धीरः॥१॥
                शुक्लपक्षे बली चन्द्रः सर्वभावेषु मङ्गलं तनोति कृष्णपक्षे तु ज्ञानवैराग्यदायकः।
                स्ववारे बलवान् ग्रहः स्वदशायां च राज्यश्रीकीर्तिसुखसम्पदः प्रयच्छति॥२॥
                (Prabhavādi-ṣaṣṭyabdeṣu jātaḥ krameṇa saṃcayaparaḥ satyavādī śrīmān paṇḍitaḥ |
                Uttarāyaṇe jāto dīrghāyus tejasvī paropakārī dakṣiṇāyāne tu karmaṭho dhīraḥ ||1||
                Śuklapakṣe balī candraḥ sarvabhāveṣu maṅgalaṃ tanoti kṛṣṇapakṣe tu jñānavairāgyadāyakaḥ |
                Svavāre balavān grahaḥ svadaśāyāṃ ca rājyaśrī-kīrti-sukha-sampadaḥ prayacchati ||2||)
            """.trimIndent(),
            arthHindi = """
                भावार्थ (दैवज्ञ ढुण्ढिराज कृत जातकाभरणम् — संवत्सर एवं पञ्चाङ्ग जन्मफल):
                १. षष्टि संवत्सर एवं अयन फल: प्रभवादि ६० संवत्सरों के चक्र में जन्म लेने वाले जातक अपने संवत्सर के स्वामी के अनुसार संचयशील, सत्यवादी, श्रीसम्पन्न और विद्वान् होते हैं। उत्तरायण सूर्य में जन्मा जातक दीर्घायु, तेजस्वी एवं परोपकारी होता है, जबकि दक्षिणायन में जन्मा जातक कर्मनिष्ठ एवं धैर्यवान् होता है।
                २. पक्ष एवं वारेश फल: शुक्ल पक्ष का बली चन्द्रमा सभी १२ भावों में शुभत्व का विस्तार करता है; कृष्ण पक्ष का चन्द्रमा गूढ़ ज्ञान और आध्यात्मिक वैराग्य प्रदान करता है। जन्मवार का स्वामी (वारेश) यदि कुण्डली में बलवान् हो तो अपनी दशा में राज्य-लक्ष्मी, कीर्ति और सुख-सम्पत्ति देता है।
            """.trimIndent(),
            meaningEnglish = """
                Translation & Commentary (Jatakabharana of Dhundhiraja — Birth Years & Panchanga):
                1. The 60 Samvatsaras & Solstices: Dhundhiraja uniquely opens Jatakabharana with exhaustive portraits of births across the 60 Jovian years (Prabhava, Vibhava, Shukla, Pramoda, etc.), the 2 Ayanas (Uttarayana conferring radiance and longevity; Dakshinayana conferring industrious perseverance), the 6 Ritus (seasons), and the 12 Lunar Months (Chaitra to Phalguna).
                2. Lunar Fortnight & Natal Weekday Lord (Varesha): A bright-half (Shukla Paksha) Moon amplifies auspiciousness across all houses, whereas a dark-half (Krishna Paksha) Moon deepens introspection and esoteric wisdom. When the ruler of the natal weekday (Varesha) is dignified in a Kendra or Trikona, its Dasha bestows royal prosperity, fame, and lasting happiness.
            """.trimIndent(),
            chartRuleKey = "JB_SAMVATSARA_PANCHANGA"
        ),
        CanonicalShastraVerseEntity(
            id = 602L,
            granthaCode = "JATAKABHARANA",
            granthaOrder = 6,
            skandhaCode = "BHAVA_RAJAYOGA_ADHYAYA",
            chapterNumber = 2,
            verseReference = "Jatakabharana • Bhava Phala, Balarishta & Raja-Yoga Adhyaya",
            domainCategory = "12 House Results, Arishta Cancellation & Raja Yogas",
            titleSanskrit = "द्वादशभावफलानि बालारिष्टभङ्ग-राजयोगनिरूपणं च",
            titleHindi = "द्वादश भाव फल, बालारिष्ट भङ्ग एवं राजयोग निरूपण",
            titleEnglish = "Twelve Bhava Results, Cancellation of Early Afflictions & Royal Yogas",
            shlokaSanskrit = """
                लग्ने देवगुरौ पूर्णचन्द्रे वा केन्द्रकोणगे।
                अरिष्टं नाशमायाति तमः सूर्योदये यथा॥१॥
                कर्मेशलग्नेशयोगात् भाग्येशेनाभिवीक्षितात्।
                जातकाभरणोक्तोऽयं राजयोगो महाफलः॥२॥
                (Lagne devagurau pūrṇacandre vā kendrakoṇage |
                Ariṣṭaṃ nāśam āyāti tamaḥ sūryodaye yathā ||1||
                Karmeśa-lagneśa-yogāt bhāgyeśenābhivīkṣitāt |
                Jātakābharaṇokto'yaṃ rājayogo mahāphalaḥ ||2||)
            """.trimIndent(),
            arthHindi = """
                भावार्थ (जातकाभरणम् — भावफल, अरिष्टभङ्ग एवं राजयोग):
                १. अरिष्टभङ्ग कवच: यदि देवगुरु बृहस्पति अथवा पूर्ण बली चन्द्रमा लग्न, केन्द्र या त्रिकोण में स्थित होकर अन्य भावों पर दृष्टि डालें, तो समस्त अरिष्ट उसी प्रकार नष्ट हो जाते हैं जैसे सूर्योदय होने पर अन्धकार!
                २. जातकाभरण महा-राजयोग: दशमेश (कर्मेश) और लग्नेश का संयोग हो तथा उस पर नवमेश (भाग्येश) की शुभ दृष्टि पड़े, तो जातकाभरण में वर्णित यह महा-राजयोग जातक को उच्च पद, वाहन, छत्र-चामर और अखण्ड ऐश्वर्य प्रदान करता है।
            """.trimIndent(),
            meaningEnglish = """
                Translation & Commentary (Jatakabharana — House Results & Raja Yogas):
                1. Supreme Arishta-Bhanga Shield: When Jupiter or a full, bright Moon occupies the Ascendant, a Kendra, or a Trikona, all early afflictions and obstacles dissolve just as darkness vanishes at sunrise.
                2. Jatakabharana Maha-Raja-Yoga: When the 10th lord (Karmesha) and the 1st lord (Lagnesha) conjoin and receive the aspect of the 9th lord (Bhagyesha), the native rises to supreme authority, enjoys royal insignia, and commands enduring wealth.
            """.trimIndent(),
            chartRuleKey = "JB_BHAVA_ARISHTA_RAJAYOGA"
        ),
        CanonicalShastraVerseEntity(
            id = 603L,
            granthaCode = "JATAKABHARANA",
            granthaOrder = 6,
            skandhaCode = "DASHA_AYURDAYA_ADHYAYA",
            chapterNumber = 3,
            verseReference = "Jatakabharana • Dasha-Phala & Ayurdaya Adhyaya",
            domainCategory = "Planetary Dasha Phala & Longevity Rules",
            titleSanskrit = "ग्रहाणां महादशा-अन्तर्दशाफलानि आयुर्दायविवेचनं च",
            titleHindi = "ग्रहों की महादशा-अन्तर्दशा के फल एवं आयुर्दाय विवेचन",
            titleEnglish = "Fructification of Mahadashas, Antardashas & Longevity Determination",
            shlokaSanskrit = """
                स्वोच्चमूलत्रिकोणस्थो मित्रक्षेत्रगतोऽपि वा।
                दशायां कुरुते सौख्यं धनधान्ययशांसि च॥१॥
                दशानाथस्य संबन्धाद् भावानां फलमीरयेत्।
                अन्तर्दशासु सर्वेषां तारतम्येन पण्डितः॥२॥
                (Svocca-mūlatrikoṇastho mitrakṣetragato'pi vā |
                Daśāyāṃ kurute saukhyaṃ dhanadhānyayaśāṃsi ca ||1||
                Daśānāthasya saṃbandhād bhāvānāṃ phalam īrayet |
                Antardaśāsu sarveṣāṃ tāratamyena paṇḍitaḥ ||2||)
            """.trimIndent(),
            arthHindi = """
                भावार्थ (जातकाभरणम् — दशाफल एवं आयुर्दाय):
                १. महादशा फल सूत्र: जो ग्रह अपनी उच्च राशि, मूलत्रिकोण अथवा मित्र राशि में स्थित हो, वह अपनी महादशा आने पर उत्तम सुख, धन-धान्य, मान-सम्मान और यश की वृद्धि करता है।
                २. अन्तर्दशा तारतम्य: दशानाथ से सम्बन्ध रखने वाले भावों और ग्रहों के बलाबल के तारतम्य (अनुपात) से ही विद्वान् ज्योतिषी को महादशा एवं अन्तर्दशा के फलों का सूक्ष्म निर्णय करना चाहिए।
            """.trimIndent(),
            meaningEnglish = """
                Translation & Commentary (Jatakabharana — Dasha & Antardasha Synthesis):
                1. Dignified Mahadasha Fruits: A planet placed in its exaltation, Moolatrikona, or friendly sign produces abundant comfort, treasury, agricultural/commercial prosperity, and renown during its Mahadasha.
                2. Proportional Antardasha Evaluation: The wise astrologer must synthesize the results of sub-periods (Antardashas) proportionally according to the house lordships, residential strength, and mutual relationship (Sambandha) between the Mahadasha lord and Antardasha lord.
            """.trimIndent(),
            chartRuleKey = "JB_AYURDAYA_DASHA"
        ),

        // =====================================================================
        // 7. JATAKA ALANKARA (जातकालङ्कारः — गणेशदैवज्ञः, 1613 CE)
        // =====================================================================
        CanonicalShastraVerseEntity(
            id = 701L,
            granthaCode = "JATAKA_ALANKARA",
            granthaOrder = 7,
            skandhaCode = "SANJNA_BHAVA_ADHYAYA",
            chapterNumber = 1,
            verseReference = "Jataka Alankara • Adhyayas 1–2 (Sanjna & Bhavadhyaya, Shragdhara Meter)",
            domainCategory = "Poetic Bhava Sutras & Planetary Nature",
            titleSanskrit = "जातकालङ्कारे संज्ञा-भावफलनिरूपणम् (स्रग्धरावृत्तम्)",
            titleHindi = "जातकालङ्कार (गणेश दैवज्ञ): संज्ञा एवं भावफल निरूपण",
            titleEnglish = "Ornaments of Natal Astrology: Planetary Natures & Twelve Bhava Signatures",
            shlokaSanskrit = """
                लग्नेशो बलवान् सुहृद्भवगतः केन्द्रे त्रिकोणेऽथवा
                दीर्घायुर्धनवान् कुलीनसुभगो विद्याविनोदी नरः।
                धनेशे शुभसंयुतेऽथ शुभदृग्योगात् कुबेरोपमः
                पापैरीक्षितसंयुते तु विकलो वित्तक्षयार्तश्च सः॥१॥
                (Lagneśo balavān suhṛdbhavagataḥ kendre trikoṇe'thavā
                dīrghāyur dhanavān kulīnasubhago vidyāvinodī naraḥ |
                Dhaneśe śubhasaṃyute'tha śubhadṛgyogāt kuberopamaḥ
                pāpair īkṣitasaṃyute tu vikalo vittakṣayārtaśca saḥ ||1||)
            """.trimIndent(),
            arthHindi = """
                भावार्थ (गणेश दैवज्ञ कृत जातकालङ्कारः — भावफल अध्याय):
                १. लग्नेश एवं धनेश का अलङ्कार सूत्र: यदि लग्नेश बलवान् होकर मित्र के घर में, केन्द्र (१, ४, ७, १०) या त्रिकोण (५, ९) में स्थित हो, तो जातक दीर्घायु, धनी, कुलीन, सौभाग्यशाली तथा विद्या-काव्य के विनोद में रमण करने वाला होता है। यदि धनेश शुभ ग्रहों से युक्त या दृष्ट हो तो जातक कुबेर के समान धनवान् होता है; किन्तु पापग्रहों से पीड़ित होने पर धन-क्षय का सामना करता है।
            """.trimIndent(),
            meaningEnglish = """
                Translation & Commentary (Jataka Alankara of Ganesha Daivajna — Bhavadhyaya):
                1. Composed in exquisite classical Sanskrit meters (primarily Sragdhara and Shardulavikridita) in 1613 CE by Ganesha Daivajna of Gopagiri, Jataka Alankara states: When the Ascendant lord is strong in a friendly sign, Kendra, or Trikona, the native is long-lived, wealthy, noble, fortunate, and delights in scholarship and the arts. When the 2nd lord is conjoined or aspected by benefics, the native rivals Kubera in wealth.
            """.trimIndent(),
            chartRuleKey = "JA_SANJNA_BHAVA"
        ),
        CanonicalShastraVerseEntity(
            id = 702L,
            granthaCode = "JATAKA_ALANKARA",
            granthaOrder = 7,
            skandhaCode = "YOGA_VISHAKANYA_ADHYAYA",
            chapterNumber = 3,
            verseReference = "Jataka Alankara • Adhyayas 3–4 (Yoga & Vishakanya Adhyaya)",
            domainCategory = "Raja Yogas, Harsha-Sarala-Vimala & Vishakanya Cancellation",
            titleSanskrit = "योगालङ्कार-राजयोग-विषकन्यायोगभङ्गनिरूपणम्",
            titleHindi = "राजयोग, भाग्योदय योग एवं विषकन्या-दोष भङ्ग निरूपण",
            titleEnglish = "Royal Combinations, Fortunate Yogas & Cancellation of Afflictions",
            shlokaSanskrit = """
                राहुः पञ्चमगो दिवाकरयुतो लग्ने कुजो वक्रगः
                षष्ठे वा दशमे शनिर्भृगुसुतः केन्द्रे त्रिकोणे गुरुः।
                एवं योगवरैरलङ्कृततनुर्जातो नरो भूपतिः
                सप्तम्यां शुक्रेन्दुजीवसहिते दोषोऽपि नश्येत् क्षणात्॥१॥
                (Rāhuḥ pañcamago divākarayuto lagne kujo vakragaḥ
                ṣaṣṭhe vā daśame śanir bhṛgusutaḥ kendre trikoṇe guruḥ |
                Evaṃ yogavarair alaṅkṛtatanur jāto naro bhūpatiḥ
                saptamyāṃ śukrendujīvasahite doṣo'pi naśyet kṣaṇāt ||1||)
            """.trimIndent(),
            arthHindi = """
                भावार्थ (जातकालङ्कारः — योग एवं दोष-परिहार अध्याय):
                १. विशिष्ट राजयोग एवं दोष-भङ्ग: जब दशम या षष्ठ में शनि, केन्द्र में शुक्र और त्रिकोण में बृहस्पति स्थित हों, तो ऐसे श्रेष्ठ योगों से अलङ्कृत जातक राजा या उच्च शासक के समान ऐश्वर्य भोगता है। जातकालङ्कार का प्रसिद्ध सिद्धांत है कि सप्तम भाव में या सप्तमेश के साथ यदि शुक्र, चन्द्रमा या बृहस्पति स्थित हों, तो विषकन्या आदि समस्त वैवाहिक एवं अरिष्ट दोष क्षणभर में नष्ट हो जाते हैं।
            """.trimIndent(),
            meaningEnglish = """
                Translation & Commentary (Jataka Alankara — Yoga & Dosha-Bhanga Adhyaya):
                1. Royal Ornaments & Marital Shield: When Saturn occupies the 6th or 10th, Venus occupies a Kendra, and Jupiter graces a Trikona, the native adorned with such combinations rules with sovereign authority. Furthermore, Ganesha Daivajna dedicates a famous chapter to Vishakanya and marital afflictions, declaring that if Venus, Moon, or Jupiter occupies or aspects the 7th house/lord, all marital blemishes are immediately neutralized.
            """.trimIndent(),
            chartRuleKey = "JA_RAJAYOGA_VISHAKANYA"
        ),
        CanonicalShastraVerseEntity(
            id = 703L,
            granthaCode = "JATAKA_ALANKARA",
            granthaOrder = 7,
            skandhaCode = "AYURDAYA_VANSHA_ADHYAYA",
            chapterNumber = 5,
            verseReference = "Jataka Alankara • Adhyayas 5–7 (Ayurdaya & Vansha Adhyaya)",
            domainCategory = "Longevity Pillars & Scholarly Lineage",
            titleSanskrit = "आयुर्दाय-अष्टमेशलग्नेशबल-वंशवर्णनाध्यायः",
            titleHindi = "आयुर्दाय निर्णय (लग्नेश-अष्टमेश-दशमेश बल) एवं वंश-प्रशस्ति",
            titleEnglish = "Longevity Pillars (1st, 8th, 10th & Saturn) & Lineage Prosperity",
            shlokaSanskrit = """
                लग्नेशोऽष्टमनायकश्च दशमस्वामीशनैश्चरस्तथा
                एतेषां बलतः प्रमाणमखिलं चायुष्यमाचक्षते।
                केन्द्रे कोणगृहे च जीवनिकरौ पूर्णायुषं यच्छतः
                सद्वंशे जननं यशश्च विपुलं ज्ञानं च लोकोत्तरम्॥१॥
                (Lagneśo'ṣṭamanāyakaśca daśamasvāmī śanaiścarastathā
                eteṣāṃ balataḥ pramāṇam akhilaṃ cāyuṣyam ācakṣate |
                Kendre koṇagṛhe ca jīvanikarau pūrṇāyuṣaṃ yacchataḥ
                sadvaṃśe jananaṃ yaśaśca vipulaṃ jñānaṃ ca lokottaram ||1||)
            """.trimIndent(),
            arthHindi = """
                भावार्थ (जातकालङ्कारः — आयुर्दाय एवं वंश अध्याय):
                १. आयु के चार स्तम्भ: लग्नेश, अष्टमेश, दशमेश और आयुष्कारक शनि—इन चारों के बलाबल से ही जातक की पूर्ण आयु का प्रमाण जाना जाता है। केन्द्र और त्रिकोण में शुभ एवं बली ग्रह पूर्णायु, कुलीन वंश में प्रतिष्ठा, विपुल यश और लोकोत्तर ज्ञान प्रदान करते हैं।
            """.trimIndent(),
            meaningEnglish = """
                Translation & Commentary (Jataka Alankara — Ayurdaya & Vansha Adhyaya):
                1. The Four Longevity Pillars: Ganesha Daivajna teaches that the total span of life is measured through the combined strength of four factors: the 1st lord (Lagnesha), the 8th lord (Ashtamesha), the 10th lord (Karmesha), and Saturn (Ayushkaraka). Strong benefics in Kendras and Trikonas grant full longevity (Purnayus), prestige to one's family lineage, and transcendent scholarship.
            """.trimIndent(),
            chartRuleKey = "JA_AYUS_VANSHA"
        ),

        // =====================================================================
        // 8. CHAMATKARA CHINTAMANI (चमत्कारचिन्तामणिः — नारायणभट्टः)
        // =====================================================================
        CanonicalShastraVerseEntity(
            id = 801L,
            granthaCode = "CHAMATKARA_CHINTAMANI",
            granthaOrder = 8,
            skandhaCode = "SURYA_CHANDRA_MANGALA_12BHAVA",
            chapterNumber = 1,
            verseReference = "Chamatkara Chintamani • Chapters 1–3 (Surya, Chandra & Bhauma in 12 Houses — 36 Verses)",
            domainCategory = "Sun, Moon & Mars across the 12 Houses",
            titleSanskrit = "चमत्कारचिन्तामणौ सूर्य-चन्द्र-भौमानां द्वादशभावफलानि",
            titleHindi = "चमत्कारचिन्तामणि: सूर्य, चन्द्र एवं मङ्गल के १२ भावों के जीवन्त श्लोक",
            titleEnglish = "Lively Verses on Sun, Moon & Mars across the Twelve Houses",
            shlokaSanskrit = """
                प्रचण्डो रविर्लग्नगः स्वाभिमानी दशमस्थो नृपस्तुल्यकीर्तिः प्रतापी।
                सुधांशुस्तनौ रूपवान् सौम्यचित्तः सुखे वाहनश्रीर्यशोवान् दशमस्थः॥१॥
                कुजो विक्रमे सोदरारिप्रमाथी दशमस्थो महीपालतुल्यः प्रतापी।
                षष्ठे शत्रुहन्ता धने वित्तनाशो कलत्रे कुजो दारपीडां करोति॥२॥
                (Pracaṇḍo ravir lagnagaḥ svābhimānī daśamastho nṛpastulyakīrtiḥ pratāpī |
                Sudhāṃśus tanau rūpavān saumyacittaḥ sukhe vāhanaśrīr yaśovān daśamasthaḥ ||1||
                Kujo vikrame sodarāripramāthī daśamastho mahīpālatulyaḥ pratāpī |
                Ṣaṣṭhe śatruhantā dhane vittanāśo kalatre kujo dārapīḍāṃ karoti ||2||)
            """.trimIndent(),
            arthHindi = """
                भावार्थ (नारायणभट्ट कृत चमत्कारचिन्तामणिः — सूर्य, चन्द्र एवं मङ्गल):
                १. सूर्य एवं चन्द्रमा के चमत्कारी श्लोक: लग्न में सूर्य जातक को प्रचण्ड तेजस्वी और स्वाभिमानी बनाता है, जबकि दशम भाव में सूर्य राजा के समान कीर्ति और प्रताप देता है। लग्न में शुभ चन्द्रमा रूपवान् एवं सौम्यचित्त बनाता है, चतुर्थ में वाहन-सुख तथा दशम में यशस्वी कर्म देता है।
                २. मङ्गल के १२ भावों का सूत्र: तृतीय (पराक्रम) या षष्ठ भाव में मङ्गल शत्रुओं का मर्दन करने वाला और अजेय पराक्रमी बनाता है; दशम भाव में भूपाल के समान प्रतापी बनाता है; किन्तु द्वितीय और सप्तम भाव में वाणी एवं दाम्पत्य में उग्रता से सावधानी अपेक्षित रखता है।
            """.trimIndent(),
            meaningEnglish = """
                Translation & Commentary (Chamatkara Chintamani of Narayana Bhatta — Sun, Moon & Mars):
                1. Composed by Narayana Bhatta in exactly 108 sparkling verses (1 lively verse per planet across each of the 12 houses), Chamatkara Chintamani captures the unmistakable behavioral signature of every house placement: Sun in the 1st grants fierce self-respect; Sun in the 10th bestows royal renown; Moon in the 1st gives beauty and serenity; Moon in the 4th and 10th grants conveyances and spotless fame.
                2. Mars in the 3rd, 6th, and 10th houses crushes rivals and confers executive valor (Digbala in the 10th), whereas in the 2nd and 7th houses it demands restraint in speech and partnership.
            """.trimIndent(),
            chartRuleKey = "CC_SURYA_CHANDRA_BHAUMA"
        ),
        CanonicalShastraVerseEntity(
            id = 802L,
            granthaCode = "CHAMATKARA_CHINTAMANI",
            granthaOrder = 8,
            skandhaCode = "BUDHA_GURU_12BHAVA",
            chapterNumber = 4,
            verseReference = "Chamatkara Chintamani • Chapters 4–5 (Budha & Brihaspati in 12 Houses — 24 Verses)",
            domainCategory = "Mercury & Jupiter across the 12 Houses",
            titleSanskrit = "चमत्कारचिन्तामणौ बुध-बृहस्पत्योः द्वादशभावफलानि",
            titleHindi = "चमत्कारचिन्तामणि: बुध एवं देवगुरु बृहस्पति के १२ भावों के श्लोक",
            titleEnglish = "Lively Verses on Mercury & Jupiter across the Twelve Houses",
            shlokaSanskrit = """
                बुधो लग्नगो नीतिमान् काव्यकर्ता धने मिष्टवाक् पञ्चमे मन्त्रवेत्ता।
                दशमस्थो बुधः सर्वकर्मप्रवीणो लाभे बहुद्रव्यलाभो मेधावी॥१॥
                गुरुर्लग्नगो धार्मिको दीर्घजीवी पञ्चमे सुधीः पुत्रवान् मन्त्रसिद्धिः।
                नवमे तपोदानशीलो यशस्वी दशमे कीर्तिमान् सर्वपूज्यो महात्मा॥२॥
                (Budho lagnago nītimān kāvyakartā dhane miṣṭavāk pañcame mantravettā |
                Daśamastho budhaḥ sarvakarmapravīṇo lābhe bahudravyalābho medhāvī ||1||
                Gurur lagnago dhārmiko dīrghajīvī pañcame sudhīḥ putravān mantrasiddhiḥ |
                Navame tapodānaśīlo yaśasvī daśame kīrtimān sarvapūjyo mahātmā ||2||)
            """.trimIndent(),
            arthHindi = """
                भावार्थ (चमत्कारचिन्तामणिः — बुध एवं बृहस्पति के भावफल):
                १. बुध का द्वादशभाव चमत्कार: लग्न में बुध जातक को नीतिज्ञ एवं काव्य-साहित्य का रचयिता बनाता है; द्वितीय भाव में मधुरभाषी वक्ता, पञ्चम में मन्त्र और परामर्श का ज्ञाता, दशम में सर्वकर्म-प्रवीण तथा एकादश में मेधा से बहुविध धन अर्जित करने वाला बनाता है।
                २. देवगुरु बृहस्पति का द्वादशभाव चमत्कार: लग्न में गुरु जातक को धार्मिक व दीर्घायु, पञ्चम में प्रखर मेधा व सुपुत्रवान्, नवम में तपस्वी, दानी व भाग्यशाली तथा दशम में सर्वपूज्य महात्मा व उच्च यश वाला बनाता है।
            """.trimIndent(),
            meaningEnglish = """
                Translation & Commentary (Chamatkara Chintamani — Mercury & Jupiter in the 12 Houses):
                1. Mercury's House Signatures: In the 1st house, Mercury makes one diplomatic and poetic; in the 2nd, sweet-spoken and articulate; in the 5th, an expert in counsel and sacred formulas; in the 10th, accomplished in multiple professions; in the 11th, richly rewarded through intellect.
                2. Jupiter's House Signatures: In the 1st house (Digbala), Jupiter confers dharma and longevity; in the 5th, deep wisdom and noble progeny; in the 9th, spiritual merit, philanthropy, and fortune; in the 10th, universal reverence and noble deeds.
            """.trimIndent(),
            chartRuleKey = "CC_BUDHA_GURU"
        ),
        CanonicalShastraVerseEntity(
            id = 803L,
            granthaCode = "CHAMATKARA_CHINTAMANI",
            granthaOrder = 8,
            skandhaCode = "SHUKRA_SHANI_12BHAVA",
            chapterNumber = 6,
            verseReference = "Chamatkara Chintamani • Chapters 6–7 (Shukra & Shani in 12 Houses — 24 Verses)",
            domainCategory = "Venus & Saturn across the 12 Houses",
            titleSanskrit = "चमत्कारचिन्तामणौ शुक्र-शनैश्चरयोः द्वादशभावफलानि",
            titleHindi = "चमत्कारचिन्तामणि: शुक्र एवं शनि के १२ भावों के जीवन्त श्लोक",
            titleEnglish = "Lively Verses on Venus & Saturn across the Twelve Houses",
            shlokaSanskrit = """
                भृगुस्तनुगो कान्तिमान् भोगयुक्तः सुखे वाहनैर्मन्दिरे राजतुल्यः।
                व्यये भोगसौख्यं प्रदत्ते सदैव लाभे कामिनीकाञ्चनाप्तिं करोति॥१॥
                शनिर्विक्रमे शौर्यवान् षष्ठभावे रिपुघ्नोऽष्टमे दीर्घमायुर्ददाति।
                लाभे सर्वलाभप्रदः सूर्यपुत्रो दशमस्थो नृणां कर्मसिद्धिं तनोति॥२॥
                (Bhṛgus tanugo kāntimān bhogayuktaḥ sukhe vāhanair mandire rājatulyaḥ |
                Vyaye bhogasaukhyaṃ pradatte sadaiva lābhe kāminī-kāñcanāptiṃ karoti ||1||
                Śanir vikrame śauryavān ṣaṣṭhabhāve ripughno'ṣṭame dīrgham āyur dadāti |
                Lābhe sarvalābhapradaḥ sūryaputro daśamastho nṛṇāṃ karmasiddhiṃ tanoti ||2||)
            """.trimIndent(),
            arthHindi = """
                भावार्थ (चमत्कारचिन्तामणिः — शुक्र एवं शनि के भावफल):
                १. शुक्र का द्वादशभाव चमत्कार: लग्न में शुक्र जातक को कान्तिमान् और रसिक, चतुर्थ भाव (दिग्बली) में उत्तम वाहन एवं राजभवन के समान सुख, एकादश में स्वर्ण-सम्पदा की प्राप्ति तथा द्वादश भाव में जीवनभर उत्तम भोग-वैभव प्रदान करता है।
                २. शनि का द्वादशभाव चमत्कार: तृतीय भाव में शनि धैर्यवान् व पराक्रमी, षष्ठ भाव में शत्रुहन्ता, अष्टम भाव में दीर्घायु देने वाला, दशम भाव में महती कर्मसिद्धि तथा एकादश भाव में समस्त प्रकार के स्थायी लाभ देने वाला होता है।
            """.trimIndent(),
            meaningEnglish = """
                Translation & Commentary (Chamatkara Chintamani — Venus & Saturn in the 12 Houses):
                1. Venus's House Signatures: In the 1st house, Venus bestows magnetic charm and aesthetic refinement; in the 4th house (Digbala), luxury conveyances and palatial comfort; in the 11th, abundant gold and social fulfillment; and uniquely in the 12th house, uninterrupted material pleasures and bed-comforts.
                2. Saturn's House Signatures: Saturn excels in the Upachaya houses (3rd, 6th, 10th, 11th)—conferring grit in the 3rd, victory over adversaries in the 6th, monumental career mastery in the 10th, and vast gains in the 11th—while in the 8th house it lengthens longevity.
            """.trimIndent(),
            chartRuleKey = "CC_SHUKRA_SHANI"
        ),
        CanonicalShastraVerseEntity(
            id = 804L,
            granthaCode = "CHAMATKARA_CHINTAMANI",
            granthaOrder = 8,
            skandhaCode = "RAHU_KETU_12BHAVA",
            chapterNumber = 8,
            verseReference = "Chamatkara Chintamani • Chapters 8–9 (Rahu & Ketu in 12 Houses — 24 Verses)",
            domainCategory = "Rahu & Ketu across the 12 Houses",
            titleSanskrit = "चमत्कारचिन्तामणौ राहु-केत्वोः द्वादशभावफलानि",
            titleHindi = "चमत्कारचिन्तामणि: राहु एवं केतु के १२ भावों के जीवन्त श्लोक",
            titleEnglish = "Lively Verses on Rahu & Ketu across the Twelve Houses",
            shlokaSanskrit = """
                राहुर्विक्रमे विक्रमी भाग्यशाली रिपौ शत्रुहन्ता दशमस्थो यशस्वी।
                लाभे बहुवित्तप्रदः सैंहिकेयो कुटुम्बे कलत्रे विवादावहः स्यात्॥१॥
                केतुर्विक्रमे धैर्यवान् षष्ठभावे जयी द्वादशे मोक्षमार्गे रतः स्यात्।
                नवमे तपोनिष्ठधीरो महात्मा लाभे नैकधा लाभसम्पत्तिकर्ता॥२॥
                (Rāhur vikrame vikramī bhāgyaśālī ripau śatruhantā daśamastho yaśasvī |
                Lābhe bahuvittapradaḥ saiṃhikeyo kuṭumbe kalatre vivādāvahaḥ syāt ||1||
                Ketur vikrame dhairyavān ṣaṣṭhabhāve jayī dvādaśe mokṣamārge rataḥ syāt |
                Navame taponiṣṭhadhīro mahātmā lābhe naikadhā lābhasampattikartā ||2||)
            """.trimIndent(),
            arthHindi = """
                भावार्थ (चमत्कारचिन्तामणिः — राहु एवं केतु के भावफल):
                १. राहु का द्वादशभाव चमत्कार: तृतीय (पराक्रम), षष्ठ (रिपु), दशम (कर्म) और एकादश (लाभ) भाव में राहु जातक को अद्भुत पराक्रमी, शत्रुजयी, प्रसिद्ध और विपुल धन-लाभ प्राप्त करने वाला बनाता है; जबकि द्वितीय व सप्तम में वाणी व साझेदारी में संयम आवश्यक है।
                २. केतु का द्वादशभाव चमत्कार: तृतीय, षष्ठ एवं एकादश में केतु साहस, विजय और अनेक प्रकार से लाभ देता है; नवम में तपस्या तथा द्वादश भाव में मोक्ष-मार्ग एवं आध्यात्मिक सिद्धि प्रदान करता है।
            """.trimIndent(),
            meaningEnglish = """
                Translation & Commentary (Chamatkara Chintamani — Rahu & Ketu in the 12 Houses):
                1. Rahu's House Signatures: Narayana Bhatta highlights Rahu's extraordinary power in the 3rd, 6th, 10th, and 11th houses—bestowing fearless enterprise in the 3rd, triumph over competitors in the 6th, public prominence in the 10th, and windfall gains in the 11th.
                2. Ketu's House Signatures: Ketu in the 3rd, 6th, and 11th yields valor, victory, and multifaceted gains, while in the 9th and especially the 12th house (Moksha-sthana) it awakens spiritual liberation and intuitive mastery.
            """.trimIndent(),
            chartRuleKey = "CC_RAHU_KETU"
        ),

        // =====================================================================
        // 9. BHRIGU SUTRAM (भृगुसूत्रम् — महर्षिभृगुः)
        // =====================================================================
        CanonicalShastraVerseEntity(
            id = 901L,
            granthaCode = "BHRIGU_SUTRAM",
            granthaOrder = 9,
            skandhaCode = "SURYA_CHANDRA_MANGALA_SUTRAS",
            chapterNumber = 1,
            verseReference = "Bhrigu Sutram • Chapters 1–3 (Surya, Chandra & Mangala in 12 Houses)",
            domainCategory = "Bhrigu Sutras: Sun, Moon & Mars + Specific Activation Ages",
            titleSanskrit = "भृगुसूत्रे सूर्य-चन्द्र-भौमानां द्वादशभावसूत्राणि भाग्योदयवर्षाणि च",
            titleHindi = "भृगुसूत्रम्: सूर्य, चन्द्र एवं मङ्गल के द्वादश भाव सूत्र व भाग्योदय वर्ष",
            titleEnglish = "Bhrigu Sutras on Sun, Moon & Mars across 12 Houses with Specific Activation Ages",
            shlokaSanskrit = """
                अथ भृगुसूत्रम्—रविर्लग्ने स्वाभिमानी पितृभक्तः पञ्चदशे द्वाविंशे वर्षे भाग्योदयः।
                दशमे रविः राजमान्यः अष्टादशे द्वात्रिंशे वर्षे राज्यलाभः॥१॥
                चन्द्रो लग्ने सुमुखः चन्द्रे चतुर्थे चतुर्विंशे वर्षे वाहनगृहसुखम्।
                भौमस्तृतीये दशमे वा अष्टाविंशे वर्षे भूमिलाभः सेनापतित्वं च॥२॥
                (Atha bhṛgusūtram—ravir lagne svābhimānī pitṛbhaktaḥ pañcadaśe dvāviṃśe varṣe bhāgyodayaḥ |
                Daśame raviḥ rājamānyaḥ aṣṭādaśe dvātriṃśe varṣe rājyalābhaḥ ||1||
                Candro lagne sumukhaḥ candre caturthe caturviṃśe varṣe vāhanagṛhasukham |
                Bhaumas tṛtīye daśame vā aṣṭāviṃśe varṣe bhūmilābhaḥ senāpatitvaṃ ca ||2||)
            """.trimIndent(),
            arthHindi = """
                भावार्थ (महर्षि भृगु प्रणीत भृगुसूत्रम् — सूर्य, चन्द्र एवं मङ्गल):
                १. भृगु सूत्र (सूर्य): लग्न में सूर्य जातक को स्वाभिमानी व तेजस्वी बनाता है तथा १५वें और २२वें वर्ष में विशेष उन्नति देता है। दशम में सूर्य राजमान्य बनाता है और १८वें व ३२वें वर्ष में उच्च पद एवं राज्य-लाभ कराता है।
                २. भृगु सूत्र (चन्द्र एवं मङ्गल): चतुर्थ या शुभ भाव में चन्द्रमा २४वें वर्ष में उत्तम गृह-वाहन सुख देता है। तृतीय, षष्ठ या दशम भाव में मङ्गल २८वें वर्ष में भूमि-सम्पत्ति एवं सेनापति/प्रशासक के समान अधिकार प्रदान करता है।
            """.trimIndent(),
            meaningEnglish = """
                Translation & Commentary (Bhrigu Sutram of Maharshi Bhrigu — Sun, Moon & Mars):
                1. Bhrigu Sutram is famous for pairing terse aphorisms on each planet in the 12 houses with exact milestone years (Naisargika Bhagyodaya Ages): Sun in the 1st or 10th activates authority and career elevation in the 22nd and 32nd years of life.
                2. Moon in the 1st, 4th, or 9th activates residential comfort, conveyances, and public favor in the 24th year; Mars in the 3rd, 6th, or 10th activates landed property and executive command in the 28th year.
            """.trimIndent(),
            chartRuleKey = "BS_SURYA_CHANDRA_MANGALA"
        ),
        CanonicalShastraVerseEntity(
            id = 902L,
            granthaCode = "BHRIGU_SUTRAM",
            granthaOrder = 9,
            skandhaCode = "BUDHA_GURU_SUTRAS",
            chapterNumber = 4,
            verseReference = "Bhrigu Sutram • Chapters 4–5 (Budha & Guru in 12 Houses)",
            domainCategory = "Bhrigu Sutras: Mercury (32nd yr) & Jupiter (16th/32nd yr)",
            titleSanskrit = "भृगुसूत्रे बुध-जीवाभ्यां द्वादशभावसूत्राणि षोडश-द्वात्रिंशद्वर्षफलानि च",
            titleHindi = "भृगुसूत्रम्: बुध (३२वां वर्ष) एवं गुरु (१६वां व ३२वां वर्ष) के भाव सूत्र",
            titleEnglish = "Bhrigu Sutras on Mercury & Jupiter across 12 Houses (16th & 32nd Year Milestones)",
            shlokaSanskrit = """
                बुधो लग्ने धने चतुर्थे पञ्चमे नवमे दशमे वा गणितशास्त्रज्ञो वाग्मी द्वात्रिंशे वर्षे महती कीर्तिः।
                जीवो लग्ने पञ्चमे नवमे दशमे वा ब्रह्मज्ञानी षोडशे द्वात्रिंशे वर्षे महद्भाग्योदयः॥१॥
                (Budho lagne dhane caturthe pañcame navame daśame vā gaṇitaśāstrajño vāgmī dvātriṃśe varṣe mahatī kīrtiḥ |
                Jīvo lagne pañcame navame daśame vā brahmajñānī ṣoḍaśe dvātriṃśe varṣe mahadbhāgyodayaḥ ||1||)
            """.trimIndent(),
            arthHindi = """
                भावार्थ (भृगुसूत्रम् — बुध एवं बृहस्पति के भाव सूत्र):
                १. बुध एवं गुरु के भृगु सूत्र: लग्न, द्वितीय, चतुर्थ, पञ्चम, नवम या दशम भाव में बुध जातक को गणित-ज्योतिष एवं वाणी में निपुण बनाता है तथा ३२वें वर्ष में महती कीर्ति और भाग्योदय प्रदान करता है। केन्द्र या त्रिकोण में बृहस्पति जातक को ब्रह्मज्ञानी व विद्वान् बनाता है तथा १६वें एवं ३२वें वर्ष में महान् भाग्योदय करता है।
            """.trimIndent(),
            meaningEnglish = """
                Translation & Commentary (Bhrigu Sutram — Mercury & Jupiter):
                1. Maharshi Bhrigu declares that when Mercury occupies the 1st, 2nd, 4th, 5th, 9th, or 10th house, the native excels in mathematics, astrology, commerce, and eloquence, achieving a major breakthrough in the 32nd year. When Jupiter occupies a Kendra or Trikona, the native attains wisdom and experiences major fortune milestones in the 16th and 32nd years.
            """.trimIndent(),
            chartRuleKey = "BS_BUDHA_GURU"
        ),
        CanonicalShastraVerseEntity(
            id = 903L,
            granthaCode = "BHRIGU_SUTRAM",
            granthaOrder = 9,
            skandhaCode = "SHUKRA_SHANI_SUTRAS",
            chapterNumber = 6,
            verseReference = "Bhrigu Sutram • Chapters 6–7 (Shukra & Shani in 12 Houses)",
            domainCategory = "Bhrigu Sutras: Venus (25th yr) & Saturn (36th yr)",
            titleSanskrit = "भृगुसूत्रे शुक्र-मन्दयोः द्वादशभावसूत्राणि पञ्चविंश-षट्त्रिंशद्वर्षफलानि च",
            titleHindi = "भृगुसूत्रम्: शुक्र (२५वां वर्ष) एवं शनि (३६वां वर्ष) के द्वादश भाव सूत्र",
            titleEnglish = "Bhrigu Sutras on Venus (25th Year) & Saturn (36th Year) across 12 Houses",
            shlokaSanskrit = """
                शुक्रो लग्ने चतुर्थे सप्तमे नवमे दशमे द्वादशे वा पञ्चविंशे वर्षे लक्ष्मीप्राप्तिः वाहनसुखं च।
                शनिस्तृतीये षष्ठे दशमे लाभे वा षट्त्रिंशे द्वाचत्वारिंशे वर्षे राजयोगसमानं फलम्॥१॥
                (Śukro lagne caturthe saptame navame daśame dvādaśe vā pañcaviṃśe varṣe lakṣmīprāptiḥ vāhanasukhaṃ ca |
                Śanis tṛtīye ṣaṣṭhe daśame lābhe vā ṣaṭtriṃśe dvācatvāriṃśe varṣe rājayogasamānaṃ phalam ||1||)
            """.trimIndent(),
            arthHindi = """
                भावार्थ (भृगुसूत्रम् — शुक्र एवं शनि के भाव सूत्र):
                १. शुक्र एवं शनि के भृगु सूत्र: लग्न, चतुर्थ, सप्तम, नवम, दशम, एकादश या द्वादश में शुभ शुक्र २५वें वर्ष में विशेष लक्ष्मी-प्राप्ति, विवाह-सौख्य और वाहन-सुख देता है। तृतीय, षष्ठ, दशम या एकादश में अथवा स्व-उच्च राशि में स्थित शनि ३६वें एवं ४२वें वर्ष में राजयोग के समान स्थायी उत्कर्ष प्रदान करता है।
            """.trimIndent(),
            meaningEnglish = """
                Translation & Commentary (Bhrigu Sutram — Venus & Saturn):
                1. Venus in favorable houses triggers wealth, marriage, and luxury conveyances in the 25th year of life. Saturn placed in the 3rd, 6th, 10th, or 11th house (or in its own/exalted sign) unlocks enduring Raja-Yoga-like stability and authority in the 36th and 42nd years.
            """.trimIndent(),
            chartRuleKey = "BS_SHUKRA_SHANI"
        ),
        CanonicalShastraVerseEntity(
            id = 904L,
            granthaCode = "BHRIGU_SUTRAM",
            granthaOrder = 9,
            skandhaCode = "RAHU_KETU_SUTRAS",
            chapterNumber = 8,
            verseReference = "Bhrigu Sutram • Chapters 8–9 (Rahu & Ketu in 12 Houses — 42nd/48th yrs)",
            domainCategory = "Bhrigu Sutras: Rahu (42nd yr) & Ketu (48th yr)",
            titleSanskrit = "भृगुसूत्रे राहु-केत्वोः द्वादशभावसूत्राणि द्वाचत्वारिंश-अष्टचत्वारिंशद्वर्षफलानि च",
            titleHindi = "भृगुसूत्रम्: राहु (४२वां वर्ष) एवं केतु (४८वां वर्ष) के द्वादश भाव सूत्र",
            titleEnglish = "Bhrigu Sutras on Rahu (42nd Year) & Ketu (48th Year) across 12 Houses",
            shlokaSanskrit = """
                राहुस्तृतीये षष्ठे दशमे एकादशे वा द्वाचत्वारिंशे वर्षे अकस्माद् राजसम्मानं बहुधनलाभश्च।
                केतुस्तृतीये षष्ठे नवमे द्वादशे वा पञ्चचत्वारिंशे अष्टचत्वारिंशे वर्षे आध्यात्मिकसिद्धिः कीर्तिश्च॥१॥
                (Rāhus tṛtīye ṣaṣṭhe daśame ekādaśe vā dvācatvāriṃśe varṣe akasmād rājasammānaṃ bahudhanalābhaśca |
                Ketus tṛtīye ṣaṣṭhe navame dvādaśe vā pañcacatvāriṃśe aṣṭacatvāriṃśe varṣe ādhyātmikasiddhiḥ kīrtiśca ||1||)
            """.trimIndent(),
            arthHindi = """
                भावार्थ (भृगुसूत्रम् — राहु एवं केतु के भाव सूत्र):
                १. राहु एवं केतु के भृगु सूत्र: तृतीय, षष्ठ, दशम या एकादश भाव में स्थित राहु ४२वें वर्ष में आकस्मिक राज-सम्मान एवं विपुल धन-लाभ कराता है। तृतीय, षष्ठ, नवम, एकादश या द्वादश भाव में स्थित केतु ४५वें से ४८वें वर्ष में आध्यात्मिक सिद्धि, गुप्त विद्या और उच्च कीर्ति प्रदान करता है।
            """.trimIndent(),
            meaningEnglish = """
                Translation & Commentary (Bhrigu Sutram — Rahu & Ketu):
                1. Rahu in the 3rd, 6th, 10th, or 11th house brings sudden political/public distinction and substantial wealth in the 42nd year. Ketu in the 3rd, 6th, 9th, 11th, or 12th house brings spiritual culmination, intuitive wisdom, and honor between the 45th and 48th years.
            """.trimIndent(),
            chartRuleKey = "BS_RAHU_KETU_AGES"
        ),

        // =====================================================================
        // 10. MANASAGARI (मानसागरी — मानसागराचार्यः)
        // =====================================================================
        CanonicalShastraVerseEntity(
            id = 1001L,
            granthaCode = "MANASAGARI",
            granthaOrder = 10,
            skandhaCode = "JANMA_BHAVESHA_ADHYAYA",
            chapterNumber = 1,
            verseReference = "Manasagari • Adhyayas 1–2 (Janma-Prakarana & Dvadasha-Bhavesha Phala)",
            domainCategory = "Birth Details, Panchanga & 12 House Lords in 12 Houses",
            titleSanskrit = "मानसागर्यां जन्मप्रकरणं द्वादशभावेशानां भावफलानि च",
            titleHindi = "मानसागरी: जन्म-प्रकरण (तिथि-वार-नक्षत्र-योग) एवं द्वादश भावेश फल",
            titleEnglish = "Manasagari: Birth Particulars, Lunar Mansions & the 12 House Lords across Houses",
            shlokaSanskrit = """
                मानसागरनाम्नीयं होराशास्त्रमनुत्तमम्।
                जन्मकालिकतिथ्यादिभावेशानां फलं ब्रुवे॥१॥
                लग्नेशः केन्द्रकोणस्थो धनेशो लाभसंस्थितः।
                लाभेशो धनभावे वा महाधनपतिर्नरः॥२॥
                (Mānasāgaranāmnīyaṃ horāśāstram anuttamam |
                Janmakālikatithyādi-bhāveśānāṃ phalaṃ bruve ||1||
                Lagneśaḥ kendrakoṇastho dhaneśo lābhasaṃsthitaḥ |
                Lābheśo dhanabhāve vā mahādhanapatir naraḥ ||2||)
            """.trimIndent(),
            arthHindi = """
                भावार्थ (मानसागराचार्य कृत मानसागरी — जन्मप्रकरण एवं द्वादश भावेश फल):
                १. जन्म-प्रकरण एवं भावेश सिद्धांत: मानसागरी संहिता में जन्मकालीन संवत्सर, अयन, मास, तिथि, वार, नक्षत्र (विशेषतः गण्डमूल व अभुक्तमूल विवेचन) तथा १२ भावेशों के १२ भावों में बैठने का अत्यन्त विस्तृत वर्णन है।
                २. महाधनपति योग: जब लग्नेश केन्द्र या त्रिकोण में हो तथा धनेश एकादश भाव में या लाभेश द्वितीय भाव में स्थित हो (अथवा दोनों में राशि परिवर्तन हो), तो जातक महाधनपति और उदार ऐश्वर्यशाली होता है।
            """.trimIndent(),
            meaningEnglish = """
                Translation & Commentary (Manasagari — Birth Details & House Lords):
                1. Manasagari is one of the most revered encyclopedic texts of North and Western Indian Jyotish, celebrated for its exhaustive tables of birth details (Tithi, Vara, Nakshatra with Gandamoola analysis, Yoga, Karana) and the systematic results of all 12 house lords placed across the 12 houses (144 Bhavesha combinations).
                2. Maha-Dhanapati Yoga: When the 1st lord occupies a Kendra or Trikona while the 2nd lord occupies the 11th or the 11th lord occupies the 2nd, the native commands great wealth and generosity.
            """.trimIndent(),
            chartRuleKey = "MS_JANMA_BHAVESHA"
        ),
        CanonicalShastraVerseEntity(
            id = 1002L,
            granthaCode = "MANASAGARI",
            granthaOrder = 10,
            skandhaCode = "RAJAYOGA_STRI_ADHYAYA",
            chapterNumber = 3,
            verseReference = "Manasagari • Adhyayas 3–4 (Nabhasa, Raja-Yoga & Stri-Jataka)",
            domainCategory = "Manasagari Raja Yogas, Pancha Mahapurusha & Stri Jataka",
            titleSanskrit = "मानसागर्यां राजयोग-पञ्चमहापुरुष-स्त्रीजातकनिरूपणम्",
            titleHindi = "मानसागरी: राजयोग, पञ्चमहापुरुष एवं स्त्री-जातक के विशिष्ट योग",
            titleEnglish = "Manasagari Royal Combinations, Great-Person Yogas & Female Horoscopy",
            shlokaSanskrit = """
                राहुणा सहितः केन्द्रे त्रिकोणे वा शुभग्रहः।
                अथवा नवमेशश्च दशमेशेन संयुतः॥१॥
                एकराशिगताः सर्वे शुभग्रहाः केन्द्रसंस्थिताः।
                मानसागरनिर्दिष्टो राजयोगो नृपोपमः॥२॥
                (Rāhuṇā sahitaḥ kendre trikoṇe vā śubhagrahaḥ |
                Athavā navameśaśca daśameśena saṃyutaḥ ||1||
                Ekarāśigatāḥ sarve śubhagrahāḥ kendrasaṃsthitāḥ |
                Mānasāgaranirdiṣṭo rājayogo nṛpopamaḥ ||2||)
            """.trimIndent(),
            arthHindi = """
                भावार्थ (मानसागरी — राजयोग एवं विशिष्ट योग प्रकरण):
                १. मानसागरी धर्म-कर्माधिपति एवं केन्द्र-त्रिकोण राजयोग: जब नवमेश और दशमेश का संयोग हो अथवा शुभ ग्रह केन्द्र-त्रिकोण में स्व-उच्च राशि में स्थित हों, तो मानसागरी में वर्णित यह राजयोग जातक को भूपाल के समान अधिकार और वैभव प्रदान करता है।
                २. शुभ ग्रहों का केन्द्र में एकत्र या परस्पर दृष्टि-सम्बन्ध परिवार, कुल और समाज में अक्षय कीर्ति स्थापित करता है।
            """.trimIndent(),
            meaningEnglish = """
                Translation & Commentary (Manasagari — Raja Yogas & Special Combinations):
                1. Manasagari details distinctive Raja Yogas formed by the conjunction or mutual aspect of the 9th and 10th lords, Pancha Mahapurusha Yogas in Kendras, and concentrations of natural benefics in angles, elevating the native to sovereign status and lasting honor.
            """.trimIndent(),
            chartRuleKey = "MS_RAJAYOGA_STRI"
        ),
        CanonicalShastraVerseEntity(
            id = 1003L,
            granthaCode = "MANASAGARI",
            granthaOrder = 10,
            skandhaCode = "VIMSHOTTARI_YOGINI_DASHA_ADHYAYA",
            chapterNumber = 5,
            verseReference = "Manasagari • Adhyaya 5 (Vimshottari, Ashtottari & Yogini Dasha Phala)",
            domainCategory = "Manasagari Dasha-Antardasha & Yogini Dasha System",
            titleSanskrit = "मानसागर्यां विंशोत्तरी-अष्टोत्तरी-योगिनीदशाफलनिरूपणम्",
            titleHindi = "मानसागरी: विंशोत्तरी, अष्टोत्तरी एवं ८ योगिनी दशाओं (मङ्गलादि) का फल",
            titleEnglish = "Manasagari Mahadasha-Antardasha Synthesis & the 8 Yogini Dashas",
            shlokaSanskrit = """
                मङ्गला पिङ्गला धन्या भ्रामरी भद्रिका तथा।
                उल्का सिद्धा तथा संकटा योगिन्योऽष्टौ प्रकीर्तिताः॥१॥
                विंशोत्तरीदशानाथः शुभस्थाने बलान्वितः।
                अन्तर्दशासु शुभदः सिद्धाधन्यादियोगिनी॥२॥
                (Maṅgalā piṅgalā dhanyā bhrāmarī bhadrikā tathā |
                Ulkā siddhā tathā saṃkaṭā yoginyo'ṣṭau prakīrtitāḥ ||1||
                Viṃśottarīdaśānāthaḥ śubhasthāne balānvitaḥ |
                Antardaśāsu śubhadaḥ siddhā-dhanyādi-yoginī ||2||)
            """.trimIndent(),
            arthHindi = """
                भावार्थ (मानसागरी — विंशोत्तरी एवं योगिनी दशा अध्याय):
                १. अष्ट योगिनी दशा चक्र: मङ्गला (१ वर्ष, चन्द्र), पिङ्गला (२ वर्ष, सूर्य), धन्या (३ वर्ष, गुरु), भ्रामरी (४ वर्ष, मङ्गल), भद्रिका (५ वर्ष, बुध), उल्का (६ वर्ष, शनि), सिद्धा (७ वर्ष, शुक्र) और संकटा (८ वर्ष, राहु)—मानसागरी में इन ८ योगिनी दशाओं (३६ वर्षीय चक्र) तथा विंशोत्तरी महादशा-अन्तर्दशा का अनूठा समन्वय किया गया है।
                २. जब विंशोत्तरी महादशानाथ शुभ स्थान में बलवान् हो तथा मङ्गला, धन्या, भद्रिका या सिद्धा योगिनी का समन्वय हो, तब जातक को सर्वतोमुखी सिद्धि, धन और राजसम्मान प्राप्त होता है।
            """.trimIndent(),
            meaningEnglish = """
                Translation & Commentary (Manasagari — Vimshottari & Yogini Dasha Chapter):
                1. Manasagari is a primary classical authority on combining the 120-year Vimshottari Dasha with the 36-year cycle of the 8 Yogini Dashas: Mangala (1 yr, Moon), Pingala (2 yrs, Sun), Dhanya (3 yrs, Jupiter), Bhramari (4 yrs, Mars), Bhadrika (5 yrs, Mercury), Ulka (6 yrs, Saturn), Siddha (7 yrs, Venus), and Sankata (8 yrs, Rahu).
                2. When a dignified Vimshottari Dasha lord aligns with auspicious Yogini periods (Mangala, Dhanya, Bhadrika, Siddha), the native experiences rapid material and spiritual fulfillment.
            """.trimIndent(),
            chartRuleKey = "MS_VIMSHOTTARI_YOGINI_DASHA"
        )
    )
}
