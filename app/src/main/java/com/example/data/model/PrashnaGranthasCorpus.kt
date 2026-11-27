package com.example.data.model

import com.example.data.local.CanonicalShastraVerseEntity

/**
 * Canonical Trilingual Corpus for the 3 Classical Prashna (Horary) Granthas (#53..#55):
 * 15. Prasna Marga (प्रश्नमार्गः — पनक्काट्टु नम्पूतिरि, 1649 CE) — The Kerala book of prashna, the question chart
 * 16. Daivajna Vallabha (दैवज्ञवल्लभा — वराहमिहिरः) — A book on prashna attributed to Varahamihira
 * 17. Shatpanchashika (षट्पञ्चाशिका — आचार्य पृथुयशस्) — Prithuyashas's fifty-six verses on the question chart
 */
object PrashnaGranthasCorpus {

    fun getPrashnaVerses(): List<CanonicalShastraVerseEntity> = listOf(
        // =====================================================================
        // 15. PRASNA MARGA (प्रश्नमार्गः — पनक्काट्टु नम्पूतिरि, 1649 CE)
        // =====================================================================
        CanonicalShastraVerseEntity(
            id = 1501L,
            granthaCode = "PRASNA_MARGA",
            granthaOrder = 15,
            skandhaCode = "ASHTAMANGALA_ARUDHA_ADHYAYA",
            chapterNumber = 1,
            verseReference = "Prasna Marga • Purvardha Adhyayas 1–8 (Pramana, Ashtamangala, Nimitta & Arudha-Udaya-Chhatra)",
            domainCategory = "Kerala Ashtamangala Prashna, Arudha-Udaya-Chhatra & Nimitta",
            titleSanskrit = "प्रश्नमार्गेऽष्टमङ्गलविधिः आरूढोदयछत्रराशिनिरूपणं च",
            titleHindi = "प्रश्नमार्ग (केरलीय महाग्रन्थ): अष्टमङ्गल विधान, आरूढ-उदय-छत्र राशि एवं निमित्त विचार",
            titleEnglish = "Prasna Marga: Kerala Ashtamangala Horary Method, Arudha-Udaya-Chhatra Signs & Omens",
            shlokaSanskrit = """
                आरूढमुदयं छत्रं त्रिविधं लग्नमुच्यते।
                आरूढं वस्तुरूपं स्यादुदयो देह उच्यते॥१॥
                स्वर्णराशिप्रयोगेण वराटैर्वाष्टमङ्गलैः।
                प्रष्टुः सङ्कल्पमाज्ञाय दैवज्ञः फलमादिशेत्॥२॥
                (Ārūḍham udayaṃ chatraṃ trividhaṃ lagnam ucyate |
                Ārūḍhaṃ vasturūpaṃ syād udayo deha ucyate ||1||
                Svarṇarāśiprayogeṇa varāṭair vāṣṭamaṅgalaiḥ |
                Praṣṭuḥ saṅkalpam ājñāya daivajñaḥ phalam ādiśet ||2||)
            """.trimIndent(),
            arthHindi = """
                भावार्थ (पनक्काट्टु नम्पूतिरि कृत प्रश्नमार्गः — पूर्वार्ध अध्याय १–८):
                १. त्रिविध प्रश्न लग्न (आरूढ, उदय एवं छत्र): १६४९ ई० में केरल के एडक्कड़ (Edakkad) में रचित ३२ अध्यायों के इस सर्वोच्च प्रश्न-ग्रन्थ में तीन मुख्य लग्नों का समन्वय किया गया है—'आरूढ राशि' (स्वर्णराशि या वराटिका/कौड़ियों द्वारा निर्धारित बीज राशि) को प्रश्न की आत्मा/वस्तु, 'उदय लग्न' (तत्काल उदित राशि) को देह और 'छत्र राशि' को सहायक आवरण माना गया है।
                २. अष्टमङ्गल एवं निमित्त: दैवज्ञ को १०८ वराटिकाओं (कौड़ियों) के तीन भाग कर अष्टमङ्गल संख्या (यथा विषम-सम संख्या) और प्रश्नकर्ता के स्पर्श, श्वास एवं दीप-शिखा के निमित्त से प्रष्टा के मन का गूढ़ संकल्प और भविष्य फल कहना चाहिए।
            """.trimIndent(),
            meaningEnglish = """
                Translation & Commentary (Prasna Marga of Panakkattu Namboothiri, 1649 CE — Adhyayas 1–8):
                1. The Three Horary Ascendants (Arudha, Udaya & Chhatra): Composed in Kerala in 1649 CE in 32 exhaustive chapters (Purvardha & Uttarardha), Prasna Marga is the crown jewel of Indian horary astrology. It synthesizes three reference points: the Arudha Rashi (determined by placing gold/coin on the zodiac diagram or via cowrie shells) as the inner seed/soul of the question, the Udaya Lagna (astronomical rising sign) as the physical body, and the Chhatra Rashi (umbrella sign) as the protective canopy.
                2. Ashtamangala Cowrie Calculation & Nimitta: By dividing 108 consecrated cowries into three heaps (Past, Present, Future) alongside breath (Swara), bodily touch (Anga-Sparsha), and lamp-flame omens (Dipa-Lakshana), the astrologer reads the querent's unvoiced thought and destiny.
            """.trimIndent(),
            chartRuleKey = "PM_ASHTAMANGALA_ARUDHA"
        ),
        CanonicalShastraVerseEntity(
            id = 1502L,
            granthaCode = "PRASNA_MARGA",
            granthaOrder = 15,
            skandhaCode = "TRISPHUTA_MRITYU_ROGA_ADHYAYA",
            chapterNumber = 9,
            verseReference = "Prasna Marga • Purvardha Adhyayas 9–14 (Trisphuta, Chatusphuta, Prana-Deha-Mrityu & Roga-Nidana)",
            domainCategory = "Trisphuta, Prana-Deha-Mrityu Sphutas & Medical Horary (Roga-Prashna)",
            titleSanskrit = "त्रिस्फुट-चतुःस्फुट-प्राणदेहमृत्युस्फुटानि रोगनिदानबाधकविचारश्च",
            titleHindi = "प्रश्नमार्ग: त्रिस्फुट, प्राण-देह-मृत्यु स्फुट, बाधक स्थान एवं रोग-निदान विचार",
            titleEnglish = "Prasna Marga: Trisphuta, Prana-Deha-Mrityu Sphutas, Badhaka House & Medical Diagnostics",
            shlokaSanskrit = """
                लग्नं चन्द्रश्च गुलिकस्त्रिस्फुटं योगतः स्मृतम्।
                प्राणो देहश्च मृत्युश्च स्फुटैरायुर्विचिन्त्यते॥१॥
                चरस्थिरद्विस्वभावलग्नानां क्रमशः स्मृताः।
                एकादशं नवमं च सप्तमं बाधकस्थलम्॥२॥
                (Lagnaṃ candraśca gulikas trisphuṭaṃ yogataḥ smṛtam |
                Prāṇo dehaśca mṛtyuśca sphuṭair āyur vicintyate ||1||
                Carasthiradvisvabhāvalagnānāṃ kramaśaḥ smṛtāḥ |
                Ekādaśaṃ navamaṃ ca saptamaṃ bādhakasthalam ||2||)
            """.trimIndent(),
            arthHindi = """
                भावार्थ (प्रश्नमार्गः — अध्याय ९–१४: त्रिस्फुट, बाधक स्थान एवं रोग-प्रश्न):
                १. त्रिस्फुट एवं प्राण-देह-मृत्यु स्फुट: उदय लग्न, चन्द्रमा और गुलिक (मान्दि) के स्पष्ट अंशों के योग से 'त्रिस्फुट' बनता है (इसमें सूर्य जोड़ने पर चतुःस्फुट)। इसी प्रकार लग्न × ५ + गुलिक से 'प्राणस्फुट', चन्द्र × ८ + गुलिक से 'देहस्फुट' तथा गुलिक × ७ + सूर्य से 'मृत्युस्फुट' निकालकर रोगी के जीवन और स्वास्थ्य का अचूक निर्णय किया जाता है।
                २. बाधक स्थान का सार्वभौम सूत्र: चर राशि (१, ४, ७, १०) के लिए एकादश भाव (११वां), स्थिर राशि (२, ५, ८, ११) के लिए नवम भाव (९वां) तथा द्विस्वभाव राशि (३, ६, ९, १२) के लिए सप्तम भाव (७वां) 'बाधक स्थान' और उसका स्वामी 'बाधकेश' होता है।
            """.trimIndent(),
            meaningEnglish = """
                Translation & Commentary (Prasna Marga — Adhyayas 9–14: Sensitive Points, Badhaka & Medical Horary):
                1. Trisphuta & Prana-Deha-Mrityu Sphutas: Adding the longitudes of the Ascendant, Moon, and Gulika (Mandi) yields the sensitive Trisphuta point (adding the Sun gives Chatusphuta). Comparing Prana-Sphuta (5 × Lagna + Gulika), Deha-Sphuta (8 × Moon + Gulika), and Mrityu-Sphuta (7 × Gulika + Sun) reveals vitality vs. crisis in medical questions.
                2. The Canonical Badhaka Rule: Prasna Marga is the primary classical source for the Badhaka (obstruction) house rule: for Movable (Chara) signs, the 11th house is Badhaka; for Fixed (Sthira) signs, the 9th house is Badhaka; and for Dual (Dvisvabhava) signs, the 7th house is Badhaka.
            """.trimIndent(),
            chartRuleKey = "PM_TRISPHUTA_BADHAKA"
        ),
        CanonicalShastraVerseEntity(
            id = 1503L,
            granthaCode = "PRASNA_MARGA",
            granthaOrder = 15,
            skandhaCode = "VIVAHA_SANTANA_KARMA_ADHYAYA",
            chapterNumber = 17,
            verseReference = "Prasna Marga • Uttarardha Adhyayas 17–23 (Vivaha, Santana, Santana-Pratibandha & Karma Prashna)",
            domainCategory = "Marriage Horary, Progeny (Santana-Tithi) & Career Questions",
            titleSanskrit = "प्रश्नमार्गे विवाह-सन्तान-आजीविकाप्रश्ननिर्णयः",
            titleHindi = "प्रश्नमार्ग (उत्तरार्ध): विवाह प्रश्न, सन्तान-तिथि एवं आजीविका-राजयोग प्रश्न",
            titleEnglish = "Prasna Marga: Marriage Horary, Progeny Diagnostics (Santana-Tithi) & Livelihood Questions",
            shlokaSanskrit = """
                आरूढलग्नयोः सप्तमस्थे शुक्रे शुभान्विते।
                शीघ्रं विवाहसिद्धिः स्यात् पञ्चमे गुरुदर्शनात्॥१॥
                पञ्चमेशे सुतस्थाने गुरौ वा केन्द्रकोणगे।
                अनपत्यत्वदोषस्य शान्तिर्भवति निश्चितम्॥२॥
                (Ārūḍhalagnayoḥ saptamasthe śukre śubhānvite |
                Śīghraṃ vivāhasiddhiḥ syāt pañcame gurudarśanāt ||1||
                Pañcameśe sutasthāne gurau vā kendrakoṇage |
                Anapatyatvadoṣasya śāntir bhavati niścitam ||2||)
            """.trimIndent(),
            arthHindi = """
                भावार्थ (प्रश्नमार्गः — उत्तरार्ध अध्याय १७–२३: विवाह एवं सन्तान प्रश्न):
                १. विवाह सिद्धि योग: प्रश्न के आरूढ या उदय लग्न से सप्तम भाव में शुक्र या सप्तमेश शुभ ग्रहों से युक्त/दृष्ट हो तथा लग्नेश-सप्तमेश में इत्थशाल/दृष्टि सम्बन्ध हो, तो शीघ्र विवाह सम्पन्न होता है।
                २. सन्तान-प्राप्ति एवं प्रतिबन्ध निवारण: पञ्चमेश स्वस्थान या केन्द्र-त्रिकोण में हो और बृहस्पति की दृष्टि पञ्चम भाव पर हो (तथा सूर्य-चन्द्र के अन्तर से निकाली गई 'सन्तान-तिथि' शुक्ल पक्ष की शुभ तिथि हो), तो सन्तान-बाधा दूर होकर उत्तम सन्तति प्राप्त होती है।
            """.trimIndent(),
            meaningEnglish = """
                Translation & Commentary (Prasna Marga — Adhyayas 17–23: Marriage & Progeny Horary):
                1. Marriage Fulfillment: When Venus or the 7th lord occupies or aspects the 7th from the Arudha or Udaya Lagna under benefic influence, or when the 1st and 7th lords connect in kendras/trikonas, marriage takes place swiftly.
                2. Progeny & Santana-Tithi: When the 5th lord and Jupiter occupy or aspect Kendras/Trikonas and the lunar Santana-Tithi (computed from the Moon-Sun elongation × 5) falls in the bright fortnight free of affliction, progeny obstacles are overcome.
            """.trimIndent(),
            chartRuleKey = "PM_VIVAHA_SANTANA"
        ),
        CanonicalShastraVerseEntity(
            id = 1504L,
            granthaCode = "PRASNA_MARGA",
            granthaOrder = 15,
            skandhaCode = "DEVA_PRASHNA_PARIHARA_ADHYAYA",
            chapterNumber = 24,
            verseReference = "Prasna Marga • Uttarardha Adhyayas 24–32 (Deva-Prashna, Chora-Nashta, Svapna & Parihara)",
            domainCategory = "Temple Horary (Deva-Prashna), Lost Property & Remedial Parihara",
            titleSanskrit = "देवप्रश्न-नष्टद्रव्य-चोरस्वरूप-दोषपरिहाराध्यायाः",
            titleHindi = "प्रश्नमार्ग: देव-प्रश्न (मन्दिर सान्निध्य), नष्ट-द्रव्य लाभ एवं वैदिक परिहार विधान",
            titleEnglish = "Prasna Marga: Temple Horary (Deva-Prashna), Recovery of Lost Articles & Remedial Pariharas",
            shlokaSanskrit = """
                चतुर्थभावतो देवसान्निध्यं परिकल्पयेत्।
                अष्टमाद् दूषणं विद्यान्निमित्तैश्च शुभाशुभम्॥१॥
                लाभे शुभग्रहे दृष्टे लग्नेशेन समन्विते।
                नष्टद्रव्यस्य संप्राप्तिर्दानाच्च दुरितक्षयः॥२॥
                (Caturthabhāvato devasānnidhyaṃ parikalpayet |
                Aṣṭamād dūṣaṇaṃ vidyān nimittaiśca śubhāśubham ||1||
                Lābhe śubhagrahe dṛṣṭe lagneśena samanvite |
                Naṣṭadravyasya saṃprāptir dānācca duritakṣayaḥ ||2||)
            """.trimIndent(),
            arthHindi = """
                भावार्थ (प्रश्नमार्गः — अध्याय २४–३२: देव-प्रश्न, नष्टद्रव्य एवं परिहार):
                १. देव-प्रश्न एवं सान्निध्य: मन्दिर या कुलदेवता के प्रश्न में लग्न से मूर्ति, चतुर्थ से देव-सान्निध्य (चैतन्य), पञ्चम से देव-बिम्ब, सप्तम से उत्सव/आभूषण, अष्टम से सान्निध्य-दोष और नवम/दशम से पुजारी व प्रबन्धन का विचार किया जाता है।
                २. नष्टद्रव्य प्राप्ति एवं परिहार: एकादश भाव में शुभ ग्रह हो या लग्नेश-द्वितीयेश-एकादशेश का सम्बन्ध हो तो खोई हुई वस्तु शीघ्र मिल जाती है। जप, होम, दान और प्रायश्चित्त से बाधक एवं कर्मज दोषों का पूर्ण शमन होता है।
            """.trimIndent(),
            meaningEnglish = """
                Translation & Commentary (Prasna Marga — Adhyayas 24–32: Deva-Prashna, Lost Articles & Remedies):
                1. Deva-Prashna (Sacred Presence Diagnostics): In temple and family-deity questions, the 4th house reveals divine presence (Chaitanya), the 5th the sacred image, the 8th any ritual blemish, and the 9th/10th the temple administration and priests.
                2. Recovery of Lost Articles & Parihara: Benefics in the 2nd or 11th house or an aspect between the 1st and 11th lords ensures swift recovery of lost property, while targeted Mantra, Homa, and Dana neutralize karmic and Badhaka afflictions.
            """.trimIndent(),
            chartRuleKey = "PM_DEVA_NASHTA_PARIHARA"
        ),

        // =====================================================================
        // 16. DAIVAJNA VALLABHA (दैवज्ञवल्लभा — वराहमिहिरः)
        // =====================================================================
        CanonicalShastraVerseEntity(
            id = 1601L,
            granthaCode = "DAIVAJNA_VALLABHA",
            granthaOrder = 16,
            skandhaCode = "CHINTA_AYAVYAYA_ADHYAYA",
            chapterNumber = 1,
            verseReference = "Daivajna Vallabha • Adhyayas 1–3 (Chintatattva, Ayavyaya & Labhalabha Adhyaya)",
            domainCategory = "Nature of the Querent's Thought (Dhatu-Mula-Jiva) & Gain vs. Loss",
            titleSanskrit = "दैवज्ञवल्लभायां चिन्तातत्त्व-धातुमूलजीव-लाभालाभाध्यायाः",
            titleHindi = "दैवज्ञवल्लभा (वराहमिहिर): चिन्तातत्त्व (धातु-मूल-जीव), आय-व्यय एवं लाभालाभ अध्याय",
            titleEnglish = "Daivajna Vallabha of Varahamihira: Diagnosing the Unspoken Question (Dhatu-Mula-Jiva) & Gain vs. Loss",
            shlokaSanskrit = """
                लग्नेन्दुबलसंयोगात् प्रष्टुः कार्यं विनिर्दिशेत्।
                धातुमूलं तथा जीवं क्रमान्मेषादिराशिषु॥१॥
                केन्द्रत्रिकोणगाः सौम्याः पापास्त्रिषडायस्थिताः।
                तदा कार्यस्य संसिद्धिर्लाभश्चैवात्र निश्चयः॥२॥
                (Lagnendubalasaṃyogāt praṣṭuḥ kāryaṃ vinirdiśet |
                Dhātumūlaṃ tathā jīvaṃ kramān meṣādirāśiṣu ||1||
                Kendratrikoṇagāḥ saumyāḥ pāpās triṣaḍāyasthitāḥ |
                Tadā kāryasya saṃsiddhir lābhaścaivātra niścayaḥ ||2||)
            """.trimIndent(),
            arthHindi = """
                भावार्थ (आचार्य वराहमिहिर प्रणीत दैवज्ञवल्लभा — अध्याय १–३):
                १. मूक-प्रश्न (धातु-मूल-जीव) एवं भाव-चिन्ता: मेष आदि १२ राशियाँ क्रमशः धातु (खनिज/स्वर्ण: १, ४, ७, १०), मूल (वृक्ष/धान्य/भूमि: २, ५, ८, ११) और जीव (मनुष्य/पशु: ३, ६, ९, १२) संज्ञक होती हैं। लग्न, चन्द्रमा या दशम में जो ग्रह बली हो, उसी के अनुसार प्रष्टा के मन की अचिन्तित बात जानी जाती है।
                २. कार्य-सिद्धि एवं लाभ सूत्र: जब शुभ ग्रह (गुरु, शुक्र, बुध, पूर्ण चन्द्र) केन्द्र (१, ४, ७, १०) और त्रिकोण (५, ९) में हों तथा पापग्रह ३, ६, ११ में स्थित हों, तो प्रश्नकर्ता को निश्चित कार्य-सिद्धि और अर्थ-लाभ होता है।
            """.trimIndent(),
            meaningEnglish = """
                Translation & Commentary (Daivajna Vallabha attributed to Varahamihira — Adhyayas 1–3):
                1. Diagnosing the Silent Question (Dhatu-Mula-Jiva): In this classical 15-chapter treatise on Prashna, the zodiac signs starting from Aries cycle sequentially through Dhatu (Mineral/Inanimate: 1, 4, 7, 10), Mula (Vegetable/Grain/Land: 2, 5, 8, 11), and Jiva (Living Beings/People: 3, 6, 9, 12). The strongest planet influencing the Ascendant, Moon, or 10th house reveals the exact subject of the querent's unspoken thought.
                2. Certainty of Gain & Fulfillment: When benefics occupy Kendras and Trikonas and malefics occupy the 3rd, 6th, and 11th houses, the undertaking succeeds with immediate financial gain.
            """.trimIndent(),
            chartRuleKey = "DV_CHINTA_LABHALABHA"
        ),
        CanonicalShastraVerseEntity(
            id = 1602L,
            granthaCode = "DAIVAJNA_VALLABHA",
            granthaOrder = 16,
            skandhaCode = "YATRA_VIJAYA_ROGA_ADHYAYA",
            chapterNumber = 4,
            verseReference = "Daivajna Vallabha • Adhyayas 4–8 (Proshita-Agamana, Jayaparajaya, Durgabhanga & Roga Adhyaya)",
            domainCategory = "Return of Travelers, Victory in Disputes/Litigation & Recovery from Illness",
            titleSanskrit = "दैवज्ञवल्लभायां प्रोषितागमन-जयपराजय-रोगिजीविताध्यायाः",
            titleHindi = "दैवज्ञवल्लभा: प्रवासी-आगमन, विवाद/युद्ध में जय-पराजय एवं रोगी आरोग्य विचार",
            titleEnglish = "Daivajna Vallabha: Return of Absent Travelers, Victory in Contests & Recovery of the Sick",
            shlokaSanskrit = """
                चरे लग्ने चरांशे वा प्रवासी शीघ्रमाव्रजेत्।
                लग्नसप्तमयोर्बलाज्जयो वाथ पराजयः॥१॥
                लग्नेशबलसंयुक्तो जीवः केन्द्रे यदा स्थितः।
                रोगी मुच्येत गदतः शीघ्रमारोग्यमाप्नुयात्॥२॥
                (Care lagne carāṃśe vā pravāsī śīghram āvrajet |
                Lagnasaptamayor balāj jayo vātha parājayaḥ ||1||
                Lagneśabalasaṃyukto jīvaḥ kendre yadā sthitaḥ |
                Rogī mucyeta gadataḥ śīghram ārogyam āpnuyāt ||2||)
            """.trimIndent(),
            arthHindi = """
                भावार्थ (दैवज्ञवल्लभा — अध्याय ४–८: प्रवासी, जय-पराजय एवं रोग विचार):
                १. प्रवासी आगमन एवं जय-पराजय: चर लग्न या चर नवांश में प्रश्न हो तथा ग्रह चतुर्थ या सप्तम से लग्न की ओर दृष्टि डालें, तो परदेश गया व्यक्ति शीघ्र घर लौट आता है। प्रथम, दशम और एकादश भाव में बलवान् ग्रह प्रष्टा/आक्रमणकर्ता की विजय तथा सप्तम व चतुर्थ में बलवान् ग्रह प्रतिपक्षी की शक्ति दर्शाते हैं।
                २. रोग-मुक्ति योग: लग्नेश बलवान् हो और देवगुरु बृहस्पति केन्द्र में स्थित होकर लग्न या चन्द्रमा को देखे, तो रोगी शीघ्र ही रोग-मुक्त होकर पूर्ण स्वास्थ्य लाभ करता है।
            """.trimIndent(),
            meaningEnglish = """
                Translation & Commentary (Daivajna Vallabha — Adhyayas 4–8: Travelers, Contests & Illness):
                1. Return of the Traveler & Victory in Contests: A Movable (Chara) Ascendant or Navamsa with planets aspecting the Lagna or 4th house indicates the swift return of an absent traveler. In disputes, litigation, or contests, the relative strength of the 1st/10th/11th houses vs. the 7th/4th houses determines victory or compromise.
                2. Recovery from Illness: When the Ascendant lord is strong and Jupiter occupies a Kendra aspecting the Lagna or Moon, the patient recovers rapidly.
            """.trimIndent(),
            chartRuleKey = "DV_YATRA_VIJAYA_ROGA"
        ),
        CanonicalShastraVerseEntity(
            id = 1603L,
            granthaCode = "DAIVAJNA_VALLABHA",
            granthaOrder = 16,
            skandhaCode = "NASHTA_VRISHTI_SVAPNA_ADHYAYA",
            chapterNumber = 9,
            verseReference = "Daivajna Vallabha • Adhyayas 9–15 (Stri-Prasava, Nashtadravya, Vrishti, Krayavikraya & Svapna)",
            domainCategory = "Lost Articles, Weather/Rain, Trade & Dream Interpretation",
            titleSanskrit = "दैवज्ञवल्लभायां नष्टद्रव्य-वृष्टि-क्रयविक्रय-स्वप्नचिन्ताध्यायाः",
            titleHindi = "दैवज्ञवल्लभा: नष्टद्रव्य प्राप्ति, वृष्टि-योग, क्रय-विक्रय एवं स्वप्न-विचार अध्याय",
            titleEnglish = "Daivajna Vallabha: Lost Property, Rainfall Prediction, Commercial Trade & Dream Horary",
            shlokaSanskrit = """
                शीर्षोदये शुभे लग्ने पूर्णचन्द्रेण वीक्षिते।
                नष्टं लभेत द्रव्यं हि जलराशौ च सुवृष्टिदम्॥१॥
                द्रेक्काणैर्ग्रहसंयुक्तैः स्वप्नदृष्टं विनिर्दिशेत्।
                शुभग्रहयुते लग्ने स्वप्नः कल्याणदायकः॥२॥
                (Śīrṣodaye śubhe lagne pūrṇacandreṇa vīkṣite |
                Naṣṭaṃ labheta dravyaṃ hi jalarāśau ca suvṛṣṭidam ||1||
                Drekkāṇair grahasaṃyuktaiḥ svapnadṛṣṭaṃ vinirdiśet |
                Śubhagrahayute lagne svapnaḥ kalyāṇadāyakaḥ ||2||)
            """.trimIndent(),
            arthHindi = """
                भावार्थ (दैवज्ञवल्लभा — अध्याय ९–१५: नष्टद्रव्य, वृष्टि, व्यापार एवं स्वप्न):
                १. नष्टद्रव्य एवं वृष्टि योग: शीर्षोदय और शुभ लग्न पर पूर्ण बली चन्द्रमा या शुभ ग्रहों की दृष्टि हो, तो खोया हुआ धन/वस्तु पुनः प्राप्त हो जाती है। जल-राशि (कर्क, वृश्चिक, मीन, मकर) में चन्द्रमा और शुक्र का योग उत्तम वर्षा और कृषि-समृद्धि देता है।
                २. स्वप्न-चिन्ता: उदित लग्न के द्रेष्काण और उस पर सूर्य (अग्नि/राजा), चन्द्र (जल/श्वेत वस्तु), गुरु (देव/ब्राह्मण) या शुक्र (लक्ष्मी/उद्यान) के प्रभाव से प्रष्टा द्वारा देखे गए स्वप्न और उसके शुभ फल का निर्णय किया जाता है।
            """.trimIndent(),
            meaningEnglish = """
                Translation & Commentary (Daivajna Vallabha — Adhyayas 9–15: Lost Property, Rain, Trade & Dreams):
                1. Lost Property & Rainfall: A Shirshodaya (head-rising) benefic Ascendant aspected by a bright Moon or benefics guarantees recovery of lost articles. Moon and Venus in watery signs (Cancer, Scorpio, Pisces) during the rainy season bring abundant rainfall and agricultural prosperity.
                2. Dream Diagnostics (Svapna-Chinta): The rising Drekkana and its planetary ruler/occupants reveal the imagery of an unremembered dream and its auspicious fulfillment when benefics aspect the Lagna.
            """.trimIndent(),
            chartRuleKey = "DV_NASHTA_VRISHTI_SVAPNA"
        ),

        // =====================================================================
        // 17. SHATPANCHASHIKA (षट्पञ्चाशिका — आचार्य पृथुयशस्)
        // =====================================================================
        CanonicalShastraVerseEntity(
            id = 1701L,
            granthaCode = "SHATPANCHASHIKA",
            granthaOrder = 17,
            skandhaCode = "HORA_ABHIPRAYA_ADHYAYA",
            chapterNumber = 1,
            verseReference = "Shatpanchashika • Adhyaya 1 (Hora / Abhipraya Adhyaya, Shlokas 1–7)",
            domainCategory = "Prithuyashas's Opening Sutras: Shirshodaya vs. Prishthodaya & Kendra Power",
            titleSanskrit = "षट्पञ्चाशिकायां प्रथमो होराध्यायः (शीर्षोदय-पृष्ठोदय-केन्द्रबलनिरूपणम्)",
            titleHindi = "षट्पञ्चाशिका (आचार्य पृथुयशस् — ५६ श्लोक): प्रथम होराध्याय (शीर्षोदय-पृष्ठोदय व कार्यसिद्धि)",
            titleEnglish = "Shatpanchashika of Prithuyashas (Adhyaya 1): Shirshodaya vs. Prishthodaya Signs & Horary Success",
            shlokaSanskrit = """
                प्रणिपत्य रविं मूर्ध्ना वराहमिहिरात्मजः।
                पृथुयशाः प्रवक्ष्यामि प्रश्ने षट्पञ्चाशिकाम्॥१॥
                शीर्षोदयेषु लग्नेषु मित्रस्वोच्चगतेषु च।
                शुभेषु केन्द्रे सिद्ध्यन्ति कार्याणि न विपर्यये॥२॥
                (Praṇipatya raviṃ mūrdhnā varāhamihirātmajaḥ |
                Pṛthuyaśāḥ pravakṣyāmi praśne ṣaṭpañcāśikām ||1||
                Śīrṣodayeṣu lagneṣu mitrasvoccagateṣu ca |
                Śubheṣu kendre siddhyanti kāryāṇi na viparyaye ||2||)
            """.trimIndent(),
            arthHindi = """
                भावार्थ (वराहमिहिर-पुत्र पृथुयशस् कृत षट्पञ्चाशिका — प्रथम होराध्याय, श्लोक १–७):
                १. ग्रन्थ प्रतिज्ञा एवं शीर्षोदय-पृष्ठोदय सिद्धान्त: वराहमिहिर के पुत्र आचार्य पृथुयशस् सूर्य को प्रणाम कर ५६ श्लोकों वाली इस विश्वप्रसिद्ध 'षट्पञ्चाशिका' का उपदेश करते हैं। जब प्रश्न लग्न 'शीर्षोदय' राशि (मिथुन, सिंह, कन्या, तुला, वृश्चिक, कुम्भ; रेवती उभयात्मिका) हो तथा शुभ ग्रह स्वराशि, मित्रराशि या उच्चराशि में होकर केन्द्र (१, ४, ७, १०) या त्रिकोण (५, ९) में हों, तो सभी कार्य निर्विघ्न सिद्ध होते हैं। पृष्ठोदय (मेष, वृष, कर्क, धनु, मकर) और पापयुक्त लग्न में कार्य में विलम्ब या विघ्न आता है।
            """.trimIndent(),
            meaningEnglish = """
                Translation & Commentary (Shatpanchashika of Prithuyashas — Adhyaya 1, Verses 1–7):
                1. Bowing to the Sun, Prithuyashas, son of Varahamihira, expounds the celebrated Shatpanchashika (56 verses across 7 chapters, immortalized by Bhattotpala's commentary). Its foundational rule declares: When a Shirshodaya (head-rising: Gemini, Leo, Virgo, Libra, Scorpio, Aquarius; Pisces is Ubhayodaya) sign rises and natural benefics occupy Kendras or Trikonas in own, friendly, or exalted signs, the querent's undertaking succeeds effortlessly; the reverse holds for afflicted Prishthodaya signs.
            """.trimIndent(),
            chartRuleKey = "SP_HORA_SHIRSHODAYA"
        ),
        CanonicalShastraVerseEntity(
            id = 1702L,
            granthaCode = "SHATPANCHASHIKA",
            granthaOrder = 17,
            skandhaCode = "GAMAGAMA_JAYAPARAJAYA_ADHYAYA",
            chapterNumber = 2,
            verseReference = "Shatpanchashika • Adhyayas 2–3 (Gamagama & Jayaparajaya Adhyaya, Shlokas 8–25)",
            domainCategory = "Departure vs. Return (Chara-Sthira-Dvisvabhava) & Victory vs. Defeat",
            titleSanskrit = "षट्पञ्चाशिकायां गमागम-जयपराजयाध्यायौ (चरस्थिरद्विस्वभावविमर्शः)",
            titleHindi = "षट्पञ्चाशिका (अध्याय २–३): गमागम एवं जय-पराजय अध्याय (चर-स्थिर-द्विस्वभाव रहस्य)",
            titleEnglish = "Shatpanchashika (Adhyayas 2–3): Going & Returning (Gamagama) and Victory vs. Defeat",
            shlokaSanskrit = """
                चरे चलाचले वापि गमनं परिकीर्तितम्।
                स्थिरे न गमनं प्रोक्तं विपरीतं तु चिन्तयेत्॥१॥
                लग्नाद्दशमगे सौम्ये लाभे वा रिपुनाशनम्।
                पौरे जयो भवेन्नित्यं यायिनः सप्तमे शुभे॥२॥
                (Care calācale vāpi gamanaṃ parikīrtitam |
                Sthire na gamanaṃ proktaṃ viparītaṃ tu cintayet ||1||
                Lagnād daśamage saumye lābhe vā ripunāśanam |
                Paure jayo bhaven nityaṃ yāyinaḥ saptame śubhe ||2||)
            """.trimIndent(),
            arthHindi = """
                भावार्थ (षट्पञ्चाशिका — अध्याय २–३: गमागम एवं जय-पराजय):
                १. चर-स्थिर-द्विस्वभाव का गमागम सूत्र: चर राशि (१, ४, ७, १०) में परिवर्तन व प्रस्थान सिद्ध होता है; स्थिर राशि (२, ५, ८, ११) में स्थायित्व (प्रस्थान न होना, और यदि रोग या अशुभ की शङ्का हो तो उसका भी परिवर्तन न होना) होता है; तथा द्विस्वभाव राशि (३, ६, ९, १२) में लग्न के पूर्वार्ध/उत्तरार्ध और नवांश के अनुसार मिश्रित फल होता है।
                २. पौर एवं यायी की जय-पराजय: लग्न, दशम और एकादश भाव में शुभ व बली ग्रह होने पर 'पौर' (नागरिक/रक्षक/प्रष्टा) की विजय होती है तथा सप्तम में शुभ बल होने पर 'यायी' (यात्रा करने वाले/आगन्तुक) को सफलता मिलती है।
            """.trimIndent(),
            meaningEnglish = """
                Translation & Commentary (Shatpanchashika — Adhyayas 2–3: Gamagama & Jayaparajaya):
                1. The Chara-Sthira-Dvisvabhava Law of Movement: Movable (Chara) signs signify movement, change, and departure; Fixed (Sthira) signs signify permanence and staying put; Dual (Dvisvabhava) signs partake of both according to the rising half and Navamsa.
                2. Citizen (Paura) vs. Traveler/Challenger (Yayi): Benefics and strong planets in the 1st, 10th, and 11th houses give victory to the resident/querent (Paura), while strength in the 7th house favors the traveler or opposing party (Yayi).
            """.trimIndent(),
            chartRuleKey = "SP_GAMAGAMA_VIJAYA"
        ),
        CanonicalShastraVerseEntity(
            id = 1703L,
            granthaCode = "SHATPANCHASHIKA",
            granthaOrder = 17,
            skandhaCode = "SHUBHASHUBHA_PROSHITA_ADHYAYA",
            chapterNumber = 4,
            verseReference = "Shatpanchashika • Adhyayas 4–5 (Shubhashubha-Lakshana & Proshitagamana Adhyaya, Shlokas 26–43)",
            domainCategory = "Auspicious vs. Inauspicious Signs & Return of the Absent Traveler",
            titleSanskrit = "षट्पञ्चाशिकायां शुभाशुभलक्षण-प्रोषितागमनाध्यायौ",
            titleHindi = "षट्पञ्चाशिका (अध्याय ४–५): शुभाशुभ लक्षण एवं प्रोषित (प्रवासी) आगमन अध्याय",
            titleEnglish = "Shatpanchashika (Adhyayas 4–5): Auspicious/Inauspicious Indicators & Return of the Traveler",
            shlokaSanskrit = """
                त्रिकोणकेन्द्रोपगताः सुसौम्याः कुर्वन्ति कार्यं त्वरितं नृणां हि।
                चतुर्थगे चन्द्रमसि प्रशस्ते प्रवासितोऽभ्येति गृहं सुखेन॥१॥
                सप्तमस्थे ग्रहे वक्रे लग्नं पश्यति वा शुभे।
                प्रोषितः पुनरायाति चिरायापि स्वमन्दिरम्॥२॥
                (Trikoṇakendropagatāḥ susaumyāḥ kurvanti kāryaṃ tvaritaṃ nṛṇāṃ hi |
                Caturthage candramasi praśaste pravāsito'bhyeti gṛhaṃ sukhena ||1||
                Saptamasthe grahe vakre lagnaṃ paśyati vā śubhe |
                Proṣitaḥ punar āyāti cirāyāpi svamandiram ||2||)
            """.trimIndent(),
            arthHindi = """
                भावार्थ (षट्पञ्चाशिका — अध्याय ४–५: शुभाशुभ लक्षण एवं प्रवासी आगमन):
                १. त्वरित कार्यसिद्धि: जब शुभ ग्रह केन्द्र (१, ४, ७, १०) और त्रिकोण (५, ९) में तथा पापग्रह ३, ६, ११ में स्थित हों, तो प्रश्नकर्ता का कार्य शीघ्र ही सिद्ध हो जाता है।
                २. प्रवासी की गृह-वापसी: चतुर्थ भाव में शुभ चन्द्रमा या शुभ ग्रह हो, अथवा सप्तम/अष्टम से कोई ग्रह वक्री होकर लग्न की ओर आ रहा हो या लग्न को देख रहा हो, तो प्रवासी व्यक्ति सकुशल अपने घर लौट आता है।
            """.trimIndent(),
            meaningEnglish = """
                Translation & Commentary (Shatpanchashika — Adhyayas 4–5: Shubhashubha & Proshitagamana):
                1. Swift Accomplishment: Natural benefics in Kendras and Trikonas alongside malefics in the 3rd, 6th, and 11th houses bring rapid fulfillment of the querent's wishes.
                2. Return of the Traveler: When the Moon or a benefic occupies the 4th house, or when a retrograde planet in the 7th/6th aspects the Ascendant, the absent traveler returns home safely.
            """.trimIndent(),
            chartRuleKey = "SP_SHUBHASHUBHA_PROSHITA"
        ),
        CanonicalShastraVerseEntity(
            id = 1704L,
            granthaCode = "SHATPANCHASHIKA",
            granthaOrder = 17,
            skandhaCode = "NASHTAPRAPTI_STRICHINTA_ADHYAYA",
            chapterNumber = 6,
            verseReference = "Shatpanchashika • Adhyayas 6–7 (NashtapJrapti & Garbha/Stri-Chinta Adhyaya, Shlokas 44–56)",
            domainCategory = "Recovery of Lost Articles, Direction/Description & Progeny/Partner Horary",
            titleSanskrit = "षट्पञ्चाशिकायां नष्टप्राप्ति-गर्भस्त्रीचिन्ताध्यायौ (श्लो० ४४-५६)",
            titleHindi = "षट्पञ्चाशिका (अध्याय ६–७): नष्ट-द्रव्य प्राप्ति, दिशा-वर्णन एवं गर्भ/स्त्री-चिन्ता अध्याय",
            titleEnglish = "Shatpanchashika (Adhyayas 6–7): Recovery of Lost Property, Directions & Partner/Progeny Horary",
            shlokaSanskrit = """
                लग्नं द्विरसालग्नं वा सौम्यैर्युतवीक्षितं यदा भवति।
                नष्टं लब्धं विद्याद् दिशं च लग्नाधिपाद् ब्रूयात्॥१॥
                लग्नेन्दुसप्तमस्थैः शुभैर्विवाहश्च पुत्रलाभश्च।
                इति षट्पञ्चाशिकायां पृथुयशसा कीर्तितं सकलम्॥२॥
                (Lagnaṃ dvirasālagnaṃ vā saumyair yutavīkṣitaṃ yadā bhavati |
                Naṣṭaṃ labdhaṃ vidyād diśaṃ ca lagnādhipād brūyāt ||1||
                Lagnendusaptamasthaiḥ śubhair vivāhaśca putralābhaśca |
                Iti ṣaṭpañcāśikāyāṃ pṛthuyaśasā kīrtitaṃ sakalam ||2||)
            """.trimIndent(),
            arthHindi = """
                भावार्थ (षट्पञ्चाशिका — अध्याय ६–७: नष्टप्राप्ति एवं स्त्री/गर्भ चिन्ता, श्लोक ४४–५६):
                १. नष्ट-द्रव्य लाभ एवं दिशा-निर्णय: यदि लग्न या द्विस्वभाव लग्न शुभ ग्रहों से युक्त या दृष्ट हो तथा चन्द्रमा द्वितीय, चतुर्थ, दशम या एकादश में हो, तो खोई हुई वस्तु अवश्य मिल जाती है। वस्तु की दिशा लग्न या लग्नेश से तथा उसका रंग-रूप लग्न/नवांश के स्वामी से जाना जाता है।
                २. विवाह एवं सन्तान चिन्ता: लग्न, चन्द्रमा, पञ्चम और सप्तम भाव में शुभ ग्रहों का बल होने पर उत्तम विवाह एवं सन्तान की प्राप्ति होती है। इस प्रकार आचार्य पृथुयशस् कृत ५६ श्लोकों की षट्पञ्चाशिका सम्पूर्ण होती है।
            """.trimIndent(),
            meaningEnglish = """
                Translation & Commentary (Shatpanchashika — Adhyayas 6–7, Verses 44–56: Lost Articles & Partner/Progeny):
                1. Recovery of Lost Property & Direction: When the Ascendant (especially a Dual or Shirshodaya sign) is conjoined or aspected by benefics with the Moon in a Kendra or the 2nd/11th house, the lost article is still near and will be recovered; the direction is indicated by the Ascendant/its lord, and the appearance/age of the finder by the rising Drekkana/Navamsa lord.
                2. Marriage & Progeny Culmination: Benefics fortifying the 1st, 5th, and 7th from the Lagna and Moon assure auspicious marriage and healthy progeny—thus concluding Prithuyashas's 56-verse masterpiece on the question chart.
            """.trimIndent(),
            chartRuleKey = "SP_NASHTA_STRI_GARBHA"
        )
    )
}
