package com.example.data.model

import com.example.data.local.SaravaliShlokaEntity

enum class SaravaliDomainFilter(
    val code: String,
    val title: String,
    val sanskritTitle: String
) {
    ALL("ALL", "All 55 Adhyayas", "सम्पू्र्ण सारावली (१–५५)"),
    SANJNA_YOGA("SANJNA_YOGA", "Sanjna, Arishta & Nabhasa (Ch. 1–13)", "संज्ञा-अरिष्ट-नाभसयोगाः"),
    DWIGRAHA_YUTI("DWIGRAHA_YUTI", "2-Planet Conjunctions (Ch. 14–15)", "द्विग्रह-युति-प्रकरणम्"),
    BAHUGRAHA_YUTI("BAHUGRAHA_YUTI", "3, 4, 5 & 6-Planet Stelliums (Ch. 16–19)", "त्रि-चतुः-पञ्च-षड्ग्रह-युतिः"),
    RASI_DRISHTI("RASI_DRISHTI", "Planets in 12 Rasis + Aspects (Ch. 20–28)", "राशिशील-ग्रहदृष्टि-फलम्"),
    BHAVA_KARMA("BHAVA_KARMA", "12 Bhavas & 10th Karma (Ch. 29–34)", "द्वादशभाव-कर्म-फलम्"),
    RAJAYOGA_DASHA("RAJAYOGA_DASHA", "Raja Yogas, Dashas & Avasthas (Ch. 35–47)", "राजयोग-दशा-नवावस्थाः"),
    VARGA_NASHTA("VARGA_NASHTA", "Hora, Drekkana, Navamsa & Nashta (Ch. 48–55)", "होरा-द्रेष्काण-नवांश-नष्टजातकम्")
}

object SaravaliCanonicalCorpus {

    fun getSeedVerses(): List<SaravaliShlokaEntity> = listOf(
        // =====================================================================
        // 1. ADHYAYAS 1–4: RASI-GRAHA-VARGA-SANJNA & ROYAL INVOCATION
        // =====================================================================
        SaravaliShlokaEntity(
            id = 1L,
            skandhaCode = "FUNDAMENTALS_CONJUNCTIONS",
            chapterNumber = 1,
            verseReference = "Adhyayas 1–4 • Shlokas 1.1–4, 2.1–8, 3.1–20 & 4.1–15",
            domainCategory = "SANJNA_YOGA",
            titleSanskrit = "अध्यायः १–४: शास्त्रोपन्यास-राशि-ग्रह-षड्वर्गसंज्ञाध्यायः",
            titleHindi = "अध्याय १–४: कल्याणवर्मा की प्रस्तावना, राशि-ग्रह स्वरूप एवं षड्वर्ग संज्ञा",
            titleEnglish = "Chapters 1–4: Royal Invocation of Kalyanavarma, Rasi/Graha Nature & Shadvarga Dignities",
            shlokaSanskrit = """
                विस्तरकृतं यवनैराचार्यैः संक्षिप्तं वराहमिहिरेण ।
                सकलार्थमध्यरचितं सारावलिनामधेयमिदम् ॥ १.२ ॥
                आसीद्व्याघ्रपदाख्यो देशो देवग्रामइति च विख्यातः ।
                तत्र च कल्याणवर्मा राजा समजायत प्राज्ञः ॥ १.४ ॥
                क्षेत्रं होरा द्रेष्काणो नवांशकः स्याच्च द्वादशांशश्च ।
                त्रिंशांशश्चेति भवेत् षड्वर्गो नाम संक्षेपः ॥ ३.१२ ॥
                IAST: vistarakṛtaṃ yavanairācāryaiḥ saṃkṣiptaṃ varāhamihireṇa |
                sakalārthamadhyaracitaṃ sārāvalināmadheyamidam || 1.2 ||
                kṣetraṃ horā dreṣkāṇo navāṃśakaḥ syācca dvādaśāṃśaśca |
                triṃśāṃśaśceti bhavet ṣaḍvargo nāma saṃkṣepaḥ || 3.12 ||
            """.trimIndent(),
            arthHindi = """
                हिन्दी अनुवाद एवं भावार्थ (कल्याणवर्मा कृत सारावली, अध्याय १–४):
                १. ग्रन्थ का उद्देश्य (१.२, १.४): व्याघ्रपद (देवग्राम) के विद्वान राजा कल्याणवर्मा कहते हैं — "प्राचीन यवनाचार्यों तथा पाराशरादि महर्षियों ने जिस होराशास्त्र का अति-विस्तार से वर्णन किया और आचार्य वराहमिहिर ने बृहज्जातक में जिसे अति-संक्षिप्त कर दिया, उन दोनों के सारभूत संपूर्ण अर्थों को समाहित कर मैं इस 'सारावली' (सार-रत्नों की पंक्ति) की रचना करता हूँ।"
                २. राशि एवं ग्रह स्वरूप (अध्याय २–४): कालपुरुष के १२ अंगों (मेष-शिर से मीन-पाद तक), ग्रहों के नैसर्गिक मित्र-शत्रु-सम संबंध, तात्कालिक मैत्री से पंचधा मैत्री, तथा षड्वर्ग (राशि D-1, होरा D-2, द्रेष्काण D-3, नवांश D-9, द्वादशांश D-12 एवं त्रिंशांश D-30) के बल से ही ग्रहों की वास्तविक फलदायी क्षमता का निर्णय होता है।
            """.trimIndent(),
            meaningEnglish = """
                English Translation & Classical Commentary (Saravali of King Kalyanavarma, Adhyayas 1–4):
                1. Purpose of Saravali (1.2, 1.4): King Kalyanavarma of Vyaghrapada (Devagrama) declares: "That Hora Shastra which was expounded at vast length by ancient sages (Parashara, Badarayana, Yavanacharya) and compressed into extreme brevity by Varahamihira, I now compose as 'Saravali' (The Garland of Essences), uniting comprehensive depth with crystal clarity."
                2. Rasi, Graha & Shadvarga Foundations (Ch. 2–4): Establishes the 12 Rasis as limbs of Kalapurusha, five-fold planetary relationships (Panchadha Maitri combining natural and temporal friendship), and the canonical Shadvarga (Rasi D-1, Hora D-2, Drekkana D-3, Navamsa D-9, Dwadasamsa D-12, and Trimsamsa D-30) as the foundation of all conjunction and aspect analysis.
            """.trimIndent(),
            chartRuleKey = "SV_SANJNA_SHADVARGA"
        ),

        // =====================================================================
        // 2. ADHYAYAS 5–8: BALARISHTA, ARISHTA-BHANGA & AYURDAYA
        // =====================================================================
        SaravaliShlokaEntity(
            id = 2L,
            skandhaCode = "FUNDAMENTALS_CONJUNCTIONS",
            chapterNumber = 7,
            verseReference = "Adhyayas 5–8 • Shlokas 6.1–15, 7.1–22 & 8.1–35",
            domainCategory = "SANJNA_YOGA",
            titleSanskrit = "अध्यायः ५–८: अरिष्टभङ्ग-आयुर्दायाध्यायः",
            titleHindi = "अध्याय ५–८: बालारिष्ट भंग (रक्षा योग) एवं आयुर्दाय निर्णय",
            titleEnglish = "Chapters 5–8: Cancellation of Early Afflictions (Arishta-Bhanga) & Longevity (Ayurdaya)",
            shlokaSanskrit = """
                बलवान्निशाकरः स्यात् सौम्यैर्दृष्टो युतोऽथवा केन्द्रे ।
                गुरुशुक्रबुधानां वा एकोऽपि बली नयत्यरिष्टं तत् ॥ ७.२ ॥
                पूर्णशशी केन्द्रगतो गुरुणा दृष्टः समस्तदोषहरः ।
                धन्वन्तरिरिव भिषजां तम इव सूर्यो निहन्त्याशु ॥ ७.८ ॥
                IAST: balavānniśākaraḥ syāt saumyairdṛṣṭo yuto'thavā kendre |
                guruśukrabudhānāṃ vā eko'pi balī nayatyariṣṭaṃ tat || 7.2 ||
                pūrṇaśaśī kendragato guruṇā dṛṣṭaḥ samastadoṣaharaḥ |
                dhanvantaririva bhiṣajāṃ tama iva sūryo nihantyāśu || 7.8 ||
            """.trimIndent(),
            arthHindi = """
                हिन्दी अनुवाद एवं भावार्थ (सारावली, अध्याय ५–८ — अरिष्टभंग एवं आयुर्दाय):
                १. महा-अरिष्टभंग सूत्र (७.२, ७.८): यदि जन्म कुंडली में चंद्रमा बलवान (शुक्ल पक्षीय/पूर्ण) होकर शुभ ग्रहों से दृष्ट या युक्त हो, अथवा केंद्र (१, ४, ७, १०) में गुरु, शुक्र या बुध में से कोई एक भी पूर्ण बली होकर स्थित हो, तो वह समस्त अरिष्टों का उसी प्रकार नाश कर देता है जैसे वैद्यों में धन्वन्तरि रोगों का और सूर्य अंधकार का नाश करता है।
                २. राहु-केंद्र रक्षा एवं आयुर्दाय (अध्याय ८): ३, ६ या ११वें भाव में राहु शुभ ग्रहों से दृष्ट हो तो तत्काल संकट हरता है। पिंडायु, निसर्गायु और अंशायु के समन्वय से जातक की दीर्घायु का निर्णय किया जाता है।
            """.trimIndent(),
            meaningEnglish = """
                English Translation & Classical Commentary (Saravali, Adhyayas 5–8 — Arishta-Bhanga & Ayurdaya):
                1. Supreme Protection Sutras (7.2, 7.8): Even if severe afflictions exist at birth, if a strong waxing Moon is aspected by or conjunct benefics, or if even one among Jupiter, Venus, or Mercury is powerful in a Kendra (1, 4, 7, 10), all afflictions are dispelled immediately—just as Lord Dhanvantari cures diseases and the rising Sun destroys darkness.
                2. Ayurdaya Synthesis (Ch. 8): Details Pindayu, Nisargayu, and Amsayu longevity systems along with Kendra-Trikona vitality shields.
            """.trimIndent(),
            chartRuleKey = "SV_ARISHTA_BHANGA"
        ),

        // =====================================================================
        // 3. ADHYAYAS 9–13: NABHASA, CHANDRA & SURYA YOGAS
        // =====================================================================
        SaravaliShlokaEntity(
            id = 3L,
            skandhaCode = "FUNDAMENTALS_CONJUNCTIONS",
            chapterNumber = 11,
            verseReference = "Adhyayas 9–13 • Shlokas 10.1–25, 11.1–68, 12.1–22 & 13.1–18",
            domainCategory = "SANJNA_YOGA",
            titleSanskrit = "अध्यायः ९–१३: नाभस-चन्द्र-सूर्ययोगाध्यायः",
            titleHindi = "अध्याय ९–१३: ३२ नाभस योग, चन्द्र योग (सुनफा-अनफा-दुरुधरा-गजकेसरी) एवं सूर्य योग",
            titleEnglish = "Chapters 9–13: 32 Nabhasa Yogas, Lunar Yogas (Sunapha/Anapha/Durudhara) & Solar Yogas",
            shlokaSanskrit = """
                आश्रयदलकृतिसङ्ख्याश्चत्वारो नाभसाः समाख्याताः ।
                द्वात्रिंशत्प्रविभागास्तेषां फलं प्रवक्ष्यामि ॥ ११.१ ॥
                चन्द्राद्द्वितीयसंस्थैर्ग्रहैस्तु सुनफा भवेद्रविं मुक्त्वा ।
                द्वादशगैरनफा स्यादुभयस्थैर्दुरुधरा प्रोक्ता ॥ १३.१ ॥
                IAST: āśrayadalakṛtisaṅkhyāścatvāro nābhasāḥ samākhyātāḥ |
                dvātriṃśatpravibhāgāsteṣāṃ phalaṃ pravakṣyāmi || 11.1 ||
                candrāddvitīyasaṃsthairgrahaistu sunaphā bhavedraviṃ muktvā |
                dvādaśagairanaphā syādubhayasthairdurudharā proktā || 13.1 ||
            """.trimIndent(),
            arthHindi = """
                हिन्दी अनुवाद एवं भावार्थ (सारावली, अध्याय ९–१३):
                १. ३२ नाभस योग (अध्याय ११): आश्रय (रज्जु, मुसल, नल), दल (माला, सर्प), आकृति (गदा, शकट, विहग, शृंगाटक, हल, वज्र, यव, कमल, वापी, कूप, छत्र, चाप, अर्धचंद्र, चक्र, समुद्र) और संख्या (वल्लकी, दामिनी, पाश, केदार, शूल, युग, गोल) — ये ३२ नाभस योग संपूर्ण जीवन में जातक की कार्यशैली पर सदा फल देते हैं।
                २. सूर्य एवं चंद्र योग (अध्याय १२–१३): सूर्य से २/१२वें भाव में ग्रहों से वेशि, वाशि एवं उभयचरी योग तथा चंद्रमा से २/१२वें भाव में (सूर्य रहित) ग्रहों से सुनफा, अनफा एवं दुरुधरा योग बनते हैं। कल्याणवर्मा ने सुनफा-अनफा के ३१-३१ तथा दुरुधरा के १८० सूक्ष्म भेदों का विस्तार से वर्णन किया है।
            """.trimIndent(),
            meaningEnglish = """
                English Translation & Classical Commentary (Saravali, Adhyayas 9–13):
                1. The 32 Nabhasa Yogas (Ch. 11): Classifies the 4 groups of sky-pattern yogas—Ashraya (Rajju, Musala, Nala), Dala (Mala, Sarpa), Akriti (20 geometric formations including Kamala, Vapi, Chatra, Chakra, Samudra), and Sankhya (7 sign-count formations: Vallaki, Damini, Pasha, Kedara, Shula, Yuga, Gola)—which operate throughout life regardless of Dasha.
                2. Solar & Lunar Yogas (Ch. 12–13): Expounds Veshi, Vashi, and Ubhayachari around the Sun, and the 31 varieties each of Sunapha and Anapha plus 180 varieties of Durudhara around the Moon, along with Kemadruma and its cancellations (Kemadruma-Bhanga when Kendra from Lagna or Moon is occupied).
            """.trimIndent(),
            chartRuleKey = "SV_NABHASA_CHANDRA"
        ),

        // =====================================================================
        // 4. ADHYAYAS 14–15 (PART I): SURYA & CHANDRA DWIGRAHA-YUTI (2-PLANET CONJUNCTIONS)
        // =====================================================================
        SaravaliShlokaEntity(
            id = 4L,
            skandhaCode = "FUNDAMENTALS_CONJUNCTIONS",
            chapterNumber = 15,
            verseReference = "Adhyayas 14 & 15 (Part I) • Shlokas 14.1–24 & 15.1–22",
            domainCategory = "DWIGRAHA_YUTI",
            titleSanskrit = "अध्यायः १४–१५ (पूर्वार्धः): सूर्य-चन्द्र-द्विग्रहयोगाध्यायः",
            titleHindi = "अध्याय १४–१५ (भाग १): सूर्य एवं चन्द्रमा की द्विग्रह-युति (सूर्य व चन्द्र के २-ग्रह संयोग)",
            titleEnglish = "Chapters 14–15 (Part I): Kalyanavarma's Treatise on Two-Planet Conjunctions of Sun & Moon",
            shlokaSanskrit = """
                सूर्येन्दुयोगे यन्त्राश्मकर्मकुशलो भवेद्विनीतश्च ।
                रविभौमयुतौ तेजस्वी साहसिको भवेत् पुरुषः ॥ १५.३ ॥
                रविबुधयोगे निपुणो धीमान् ख्यातो धनी सुशीलश्च ।
                रविगुरुयोगे धर्मरतो नृपमन्त्री पण्डितो धनवान् ॥ १५.५ ॥
                चन्द्रकुजौ धनिनं शूरं चन्द्रबुधौ वाक्पटुं सुकविम् ।
                चन्द्रगुरू दृढभक्तिं गुणिनां श्रेष्ठं नृपप्रियं कुरुतः ॥ १५.१२ ॥
                IAST: sūryenduyoge yantrāśmakarmakuśalo bhavedvinītaśca |
                ravibudhayoge nipuṇo dhīmān khyāto dhanī suśīlaśca || 15.3–5 ||
                candrakujau dhaninaṃ śūraṃ candrabudhau vākpaṭuṃ sukavim |
                candragurū dṛḍhabhaktiṃ guṇināṃ śreṣṭhaṃ nṛpapriyaṃ kurutaḥ || 15.12 ||
            """.trimIndent(),
            arthHindi = """
                हिन्दी अनुवाद एवं भावार्थ (सारावली, अध्याय १५ — सूर्य एवं चन्द्रमा की द्विग्रह-युति):
                राजा कल्याणवर्मा की 'सारावली' अपने ग्रह-युति (Conjunctions) प्रकरण के लिए विश्व-प्रसिद्ध है:
                १. सूर्य के द्विग्रह संयोग:
                   • सूर्य + चन्द्र: यंत्र, अभियांत्रिकी, निर्माण एवं प्रशासन में कुशल, विनम्र।
                   • सूर्य + मंगल: अत्यंत तेजस्वी, साहसी, सेना/नेतृत्व में अग्रणी।
                   • सूर्य + बुध (बुधादित्य): मेधावी, शास्त्रज्ञ, यशस्वी, मधुरभाषी एवं धनी।
                   • सूर्य + गुरु: धर्मनिष्ठ, राजा का मंत्री/सलाहकार, विद्वान एवं ऐश्वर्यशाली।
                   • सूर्य + शुक्र: कला, संगीत, नाट्य एवं ऐश्वर्य से धन अर्जित करने वाला।
                   • सूर्य + शनि: धातुकर्म, श्रमसाध्य उद्योग एवं परंपरागत ज्ञान में निपुण।
                २. चन्द्रमा के द्विग्रह संयोग:
                   • चन्द्र + मंगल (चन्द्र-मंगल योग): पराक्रमी, उद्यमी, व्यापार एवं लक्ष्मी का स्वामी।
                   • चन्द्र + बुध: वाक्पटु, सुकवि, अर्थशास्त्री, सौम्य एवं लोकप्रिय।
                   • चन्द्र + गुरु (गुरु-चन्द्र/गजकेसरी): दृढ़-प्रतिज्ञ, गुणवानों में श्रेष्ठ, नृपप्रिय एवं उदार।
                   • चन्द्र + शुक्र: उत्तम वस्त्र-आभूषण-वाहन से युक्त, कलाप्रेमी एवं समृद्ध।
                   • चन्द्र + शनि: गंभीर चिंतक, धैर्यवान, पुरातत्व या गूढ़ विषयों का ज्ञाता।
            """.trimIndent(),
            meaningEnglish = """
                English Translation & Classical Commentary (Saravali, Adhyayas 14–15 Part I — Luminary Two-Planet Conjunctions):
                King Kalyanavarma's *Saravali* is universally celebrated as the "Great Compendium of Conjunctions":
                1. Conjunctions of the Sun (Surya-Yuti):
                   • Sun + Moon: Skilled in machinery, engineering, architecture, and resolute action.
                   • Sun + Mars: Radiant, bold, commanding authority and executive courage.
                   • Sun + Mercury (Budhaditya): Learned, eloquent, renowned, virtuous, and prosperous.
                   • Sun + Jupiter: Devoted to Dharma, counselor/minister to rulers, scholarly, and wealthy.
                   • Sun + Venus: Prosperous through fine arts, diplomacy, aesthetics, and luxury commerce.
                   • Sun + Saturn: Disciplined, skilled in metallurgy, infrastructure, and traditional lore.
                2. Conjunctions of the Moon (Chandra-Yuti):
                   • Moon + Mars (Chandra-Mangala): Enterprising, courageous, and a generator of active wealth.
                   • Moon + Mercury: Articulate, poetic, analytical, refined, and widely admired.
                   • Moon + Jupiter (Guru-Chandra): Noble-hearted, chief among the virtuous, learned, and honored.
                   • Moon + Venus: Blessed with artistic refinement, comfort, vehicles, and financial affluence.
                   • Moon + Saturn: Deeply contemplative, stoic, persevering, and mature beyond years.
            """.trimIndent(),
            chartRuleKey = "SV_DWIGRAHA_LUMINARIES"
        ),

        // =====================================================================
        // 5. ADHYAYA 15 (PART II): TARAGRAHA DWIGRAHA-YUTI (MARS..SATURN PAIRS)
        // =====================================================================
        SaravaliShlokaEntity(
            id = 5L,
            skandhaCode = "FUNDAMENTALS_CONJUNCTIONS",
            chapterNumber = 15,
            verseReference = "Adhyaya 15 (Part II) • Shlokas 15.23–52",
            domainCategory = "DWIGRAHA_YUTI",
            titleSanskrit = "अध्यायः १५ (उत्तरार्धः): कुजादि-ताराग्रह-द्विग्रहयोगाध्यायः",
            titleHindi = "अध्याय १५ (भाग २): मंगल, बुध, गुरु, शुक्र एवं शनि की पारस्परिक द्विग्रह-युति (१० युतियाँ)",
            titleEnglish = "Chapter 15 (Part II): Two-Planet Conjunctions Among Mars, Mercury, Jupiter, Venus & Saturn",
            shlokaSanskrit = """
                भौमबुधौ शास्त्रविदं वणिजं भौमगुरू नृपतिं पुरपालम् ।
                भौमसितौ सुभगं धनवन्तं भौमशनी कलहप्रियमज्ञम् ॥ १५.२४ ॥
                बुधजीवौ गीतज्ञं वाग्मिनमार्यं धनान्वितं कुरुतः ।
                बुधशुकौ नीतिविदं श्रीमन्तं गुरुसितौ च बहुविद्याम् ॥ १५.३४ ॥
                IAST: bhaumabudhau śāstravidaṃ vaṇijaṃ bhaomagurū nṛpatiṃ purapālam |
                bhaumasitau subhagaṃ dhanavantaṃ bhaumaśanī kalahapriyamajñam || 15.24 ||
                budhajīvau gītajñaṃ vāgminamāryaṃ dhanānvitaṃ kurutaḥ |
                budhaśukrau nītividaṃ śrīmantaṃ gurusitau ca bahuvidyām || 15.34 ||
            """.trimIndent(),
            arthHindi = """
                हिन्दी अनुवाद एवं भावार्थ (सारावली, अध्याय १५ उत्तरार्ध — ताराग्रह द्विग्रह-युति):
                १. मंगल की युतियाँ:
                   • मंगल + बुध: औषधि, गणित, व्यापार, तर्क एवं तकनीकी कौशल में प्रवीण।
                   • मंगल + गुरु (गुरु-मंगल योग): नगर/राज्य का प्रशासक, नृपतुल्य, तेजस्वी एवं न्यायप्रिय नेता।
                   • मंगल + शुक्र: आकर्षक व्यक्तित्व, भूमि-भवन-वाहन एवं व्यापार से धनवान।
                   • मंगल + शनि: यांत्रिकी, खनन या कठिन संघर्ष के बाद असाधारण विजय पाने वाला।
                २. बुध, गुरु, शुक्र व शनि की युतियाँ:
                   • बुध + गुरु: मधुर वक्ता, संगीत-साहित्य प्रेमी, श्रेष्ठ बुद्धिमान एवं धनी।
                   • बुध + शुक्र (लक्ष्मी-नारायण योग): नीतिज्ञ, वाणी व कला का धनी, राजमान्य एवं ऐश्वर्यशाली।
                   • बुध + शनि: गहन शोधकर्ता, लेखांकन, विधि (Law) एवं गूढ़ शास्त्रों में दक्ष।
                   • गुरु + शुक्र (द्वि-गुरु योग): बहुविद्या-संपन्न, राजसम्मानित, श्रेष्ठ कुल-दीपक एवं धनी।
                   • गुरु + शनि (धर्म-कर्म युति): नगर/संस्था का मुखिया, दार्शनिक, न्यायविद् एवं स्थायी संपत्तिवान।
                   • शुक्र + शनि: शिल्प-कला, स्थापत्य, फिल्म/डिजाइन एवं दीर्घकालिक व्यापार से उच्च समृद्धि।
            """.trimIndent(),
            meaningEnglish = """
                English Translation & Classical Commentary (Saravali, Adhyaya 15 Part II — Planetary Pair Conjunctions):
                1. Mars Pair Conjunctions:
                   • Mars + Mercury: Skilled in medicine, mathematics, debate, engineering, and strategic commerce.
                   • Mars + Jupiter (Guru-Mangala): Ruler or governor of cities/institutions, righteous, dynamic, and wealthy.
                   • Mars + Venus: Charismatic, enterprising, prosperous in real estate, luxury, and creative ventures.
                   • Mars + Saturn: Resilient under pressure; excels in heavy industry, surgery, or technical mastery.
                2. Mercury, Jupiter, Venus & Saturn Pair Conjunctions:
                   • Mercury + Jupiter: Eloquent, scholarly, cultured in music/literature, noble, and affluent.
                   • Mercury + Venus (Lakshmi-Narayana): Master of statesmanship, finance, fine arts, and wealth.
                   • Mercury + Saturn: Methodical researcher, auditor, legal thinker, and master of structured systems.
                   • Jupiter + Venus:Polymathic wisdom, spiritual and material prosperity, honored by rulers.
                   • Jupiter + Saturn (Dharma-Karma): Institutional leader, judge, philosopher, and builder of lasting legacies.
                   • Venus + Saturn: Accomplished in architecture, design, visual arts, and enduring material fortune.
            """.trimIndent(),
            chartRuleKey = "SV_DWIGRAHA_TARAGRAHAS"
        ),

        // =====================================================================
        // 6. ADHYAYA 16: TRIGRAHA-YUTI (35 THREE-PLANET CONJUNCTIONS)
        // =====================================================================
        SaravaliShlokaEntity(
            id = 6L,
            skandhaCode = "FUNDAMENTALS_CONJUNCTIONS",
            chapterNumber = 16,
            verseReference = "Adhyaya 16 • Shlokas 16.1–38",
            domainCategory = "BAHUGRAHA_YUTI",
            titleSanskrit = "अध्यायः १६: त्रिग्रहयोगाध्यायः (पञ्चत्रिंशत्-त्रिग्रहयुतिः)",
            titleHindi = "अध्याय १६: त्रिग्रह-युति प्रकरण (३५ तीन-ग्रहों के संयोग एवं फल)",
            titleEnglish = "Chapter 16: The 35 Three-Planet Conjunctions (Trigraha-Yuti Compendium)",
            shlokaSanskrit = """
                रविचन्द्रकुजाः कुरुते यंत्रज्ञं साहसान्वितं शूरम् ।
                शशिबुधजीवाः सुमुखं शास्त्रार्थविदं नृपप्रियं धनिनम् ॥ १६.४, १६.१८ ॥
                बुधगुरुशुक्राः कान्तं सुभगं बहुमानवित्तसंयुक्तम् ।
                गुरुशुक्रशनैश्चराः प्रथितं नृपसत्कृतं सुधीं पुरुषम् ॥ १६.३१, १६.३५ ॥
                IAST: ravicandrakujāḥ kurute yantrajñaṃ sāhasānvitaṃ śūram |
                śaśibudhajīvāḥ sumukhaṃ śāstrārthavidaṃ nṛpapriyaṃ dhaninam || 16.4, 16.18 ||
                budhaguruśukrāḥ kāntaṃ subhagaṃ bahumānavittasaṃyuktam |
                guruśukraśanaiścarāḥ prathitaṃ nṛpasatkṛtaṃ sudhīṃ puruṣam || 16.31, 16.35 ||
            """.trimIndent(),
            arthHindi = """
                हिन्दी अनुवाद एवं भावार्थ (सारावली, अध्याय १६ — ३५ त्रिग्रह-युतियाँ):
                कल्याणवर्मा ने ७ ग्रहों के संचय (7C3 = ३५) से बनने वाली सभी ३५ त्रिग्रह-युतियों का सूक्ष्म फल दिया है:
                • सूर्य + बुध + गुरु: प्रखर मेधावी, शास्त्र-मर्मज्ञ, राजमान्य लेखक एवं महाधनी।
                • चन्द्र + बुध + गुरु: तेजोमय मुखमंडल, शास्त्रार्थविद्, राजा का प्रिय एवं प्रचुर ऐश्वर्यवान।
                • चन्द्र + बुध + शुक्र: विद्या, कला, वाक्चातुर्य और अथाह सौभाग्य से मंडित।
                • बुध + गुरु + शुक्र (त्रिसौम्य युति): परम भाग्यशाली, विद्वान, शत्रुहंता, उच्च पद एवं सम्मान प्राप्त करने वाला।
                • मंगल + गुरु + शनि: साहसी प्रशासक, न्यायप्रिय अधिकारी एवं नगर/संस्था का अधिपति।
                • गुरु + शुक्र + शनि: दूरदर्शी नीतिज्ञ, विख्यात, राज-सम्मानित एवं स्थिर लक्ष्मी से युक्त।
            """.trimIndent(),
            meaningEnglish = """
                English Translation & Classical Commentary (Saravali, Adhyaya 16 — The 35 Three-Planet Conjunctions):
                Kalyanavarma systematically analyzes all 35 possible 3-planet combinations (7 choose 3 = 35):
                • Sun + Mercury + Jupiter: Brilliant intellect, scriptural and scientific mastery, royal counselor, wealthy.
                • Moon + Mercury + Jupiter: Radiant countenance, master of learning, favored by leaders, and affluent.
                • Moon + Mercury + Venus: Refined eloquence, poetic and financial genius, widely celebrated.
                • Mercury + Jupiter + Venus (Triple Benefic Conjunction): Supreme fortune, scholarship, high office, and fame.
                • Mars + Jupiter + Saturn: Commanding administrator, courageous magistrate, leader of towns or institutions.
                • Jupiter + Venus + Saturn: Renowned statesmanship, honored by sovereigns, wise, and lastingly prosperous.
            """.trimIndent(),
            chartRuleKey = "SV_TRIGRAHA_YUTI"
        ),

        // =====================================================================
        // 7. ADHYAYAS 17–19: 4, 5 & 6-PLANET STELLIUMS & PRAVRAJYA YOGAS
        // =====================================================================
        SaravaliShlokaEntity(
            id = 7L,
            skandhaCode = "FUNDAMENTALS_CONJUNCTIONS",
            chapterNumber = 17,
            verseReference = "Adhyayas 17–19 • Shlokas 17.1–35, 18.1–21 & 19.1–16",
            domainCategory = "BAHUGRAHA_YUTI",
            titleSanskrit = "अध्यायः १७–१९: चतुर्ग्रह-पञ्चग्रह-षड्ग्रहयोग-प्रव्रज्यायोगाध्यायः",
            titleHindi = "अध्याय १७–१९: चतुर्ग्रह, पञ्चग्रह एवं षड्ग्रह युति तथा प्रव्रज्या (आध्यात्मिक) योग",
            titleEnglish = "Chapters 17–19: Four, Five & Six-Planet Stelliums and Pravrajya (Spiritual Mastery) Yogas",
            shlokaSanskrit = """
                सूर्येन्दुसौम्यजीवाः कुरुते पुरुषं सुवाग्मिनं धनिनम् ।
                चत्वारो वा पञ्च प्राबल्ययुता एकराशिगाः प्रव्रज्याम् ॥ १७.८, १९.१ ॥
                चन्द्रे द्रेष्काणगते शनिकुजयोर्दृष्टिसंयुते मुनियोगः ।
                गुरुदृष्टे राजर्षिर्ज्ञानतपोनिष्ठितो भवति ॥ १९.६ ॥
                IAST: sūryendusaumyajīvāḥ kurute puruṣaṃ suvāgminaṃ dhaninam |
                catvāro vā pañca prābalyayutā ekarāśigāḥ pravrajyām || 17.8, 19.1 ||
                candre dreṣkāṇagate śanikujayordṛṣṭisaṃyute muniyogaḥ |
                gurudṛṣṭe rājarṣirjñānataponiṣṭhito bhavati || 19.6 ||
            """.trimIndent(),
            arthHindi = """
                हिन्दी अनुवाद एवं भावार्थ (सारावली, अध्याय १७–१९ — बहुग्रह युति एवं प्रव्रज्या योग):
                १. चतुर्ग्रह एवं पञ्चग्रह युति (अध्याय १७–१८): जब एक ही राशि में ४ या ५ ग्रह एकत्र होते हैं, तो उस राशि का भाव जातक के जीवन का केंद्रीय धुरी (Power Center) बन जाता है। शुभ ग्रहों की प्रधानता होने पर जातक युग-प्रवर्तक विद्वान, कलाकार या सम्राट-तुल्य धनी होता है।
                २. प्रव्रज्या एवं राजर्षि योग (अध्याय १९): जब ४ या अधिक बलवान ग्रह एक राशि में हों, अथवा चन्द्रमा शनि/मंगल के द्रेष्काण में होकर गुरु से दृष्ट हो, तो जातक सांसारिक उपलब्धियों के साथ उच्च कोटि का दार्शनिक, तपस्वी या 'राजर्षि' बनता है।
            """.trimIndent(),
            meaningEnglish = """
                English Translation & Classical Commentary (Saravali, Adhyayas 17–19 — Multi-Planet Stelliums & Pravrajya):
                1. Four, Five & Six-Planet Stelliums (Ch. 17–18): Expounds all 35 four-planet, 21 five-planet, and 7 six-planet conjunctions. A house hosting 3 or more planets acts as the gravitational center of the horoscope.
                2. Pravrajya & Rajarshi Yogas (Ch. 19): When four or more strong planets conjoin in a single sign without combustion, or when the Moon's Drekkana dispositor is aspected by Jupiter and Saturn, the native attains philosophical mastery, spiritual detachment, or the stature of a sage-king (*Rajarshi*).
            """.trimIndent(),
            chartRuleKey = "SV_STELLIUM_PRAVRAJYA"
        ),

        // =====================================================================
        // 8. ADHYAYAS 20–21: CHANDRA IN 12 RASIS ASPECTED BY OTHER GRAHAS
        // =====================================================================
        SaravaliShlokaEntity(
            id = 8L,
            skandhaCode = "DRISHTI_VARGA_BHAVA",
            chapterNumber = 21,
            verseReference = "Adhyayas 20–21 • Shlokas 20.1–36 & 21.1–72",
            domainCategory = "RASI_DRISHTI",
            titleSanskrit = "अध्यायः २०–२१: द्वादशराशिगत-चन्द्रचार-दृष्टिफलाध्यायः",
            titleHindi = "अध्याय २०–२१: १२ राशियों में चन्द्रमा एवं उन पर ६ ग्रहों की दृष्टि के ७२ विशेष फल",
            titleEnglish = "Chapters 20–21: Moon in the 12 Rasis Modified by Planetary Aspects (72-Fold Matrix)",
            shlokaSanskrit = """
                मेषस्थे शशिनि नरो भवेत्प्रचण्डः कुजेक्षिते नृपतिः ।
                सौम्येक्षिते च विद्वान् जीवेक्षिते नृपसमानो हि ॥ २१.१–२ ॥
                वृषभस्थे शशिनि सुखी कान्तो दाता सुहृत्प्रियो धनवान् ।
                शुक्रगुरुसौम्यदृष्टे महाधनी राजवल्लभो भवति ॥ २१.७–८ ॥
                IAST: meṣasthe śaśini naro bhavetpracaṇḍaḥ kujekṣite nṛpatiḥ |
                saumyekṣite ca vidvān jīvekṣite nṛpasamāno hi || 21.1–2 ||
                vṛṣabhasthe śaśini sukhī kānto dātā suhṛtpriyo dhanavān |
                śukragurusaumyadṛṣṭe mahādhanī rājavallabho bhavati || 21.7–8 ||
            """.trimIndent(),
            arthHindi = """
                हिन्दी अनुवाद एवं भावार्थ (सारावली, अध्याय २०–२१ — चन्द्र राशि एवं दृष्टि फल):
                कल्याणवर्मा की दूसरी अद्वितीय विशेषता यह है कि वे केवल राशि-फल नहीं बताते, अपितु उस राशि में स्थित चन्द्रमा पर पड़ने वाली सूर्य, मंगल, बुध, गुरु, शुक्र और शनि की दृष्टि से बदलने वाले ७२ (१२ × ६) फलों का वर्णन करते हैं:
                • यदि चन्द्रमा अपनी उच्च, स्व या मित्र राशि में होकर बृहस्पति, शुक्र या बुध से दृष्ट हो, तो जातक राजा के समान ऐश्वर्यशाली, विद्वान और लोकप्रिय होता है।
                • यदि चन्द्रमा पर राशि-स्वामी (Dispositor) की ही दृष्टि पड़ जाए, तो वह प्रबल राजयोगकारी और मानसिक दृढ़ता प्रदान करने वाला होता है।
            """.trimIndent(),
            meaningEnglish = """
                English Translation & Classical Commentary (Saravali, Adhyayas 20–21 — Moon in 12 Rasis + Aspect Matrix):
                A signature contribution of King Kalyanavarma is his 72-fold aspect matrix for each planet (12 Signs × 6 Aspecting Grahas):
                • Moon in any of the 12 Rasis when aspected by Jupiter, Venus, or Mercury elevates the native to scholarship, wealth, and royal favor.
                • Specifically, when the Moon is aspected by its own sign-lord (Rasi-Adhipati) or a trinal benefic, mental resilience, public renown, and material prosperity multiply manifold.
            """.trimIndent(),
            chartRuleKey = "SV_CHANDRA_RASI_DRISHTI"
        ),

        // =====================================================================
        // 9. ADHYAYAS 22–24: SURYA, KUJA & BUDHA IN 12 RASIS WITH ASPECTS
        // =====================================================================
        SaravaliShlokaEntity(
            id = 9L,
            skandhaCode = "DRISHTI_VARGA_BHAVA",
            chapterNumber = 22,
            verseReference = "Adhyayas 22–24 • Shlokas 22.1–72, 23.1–72 & 24.1–72",
            domainCategory = "RASI_DRISHTI",
            titleSanskrit = "अध्यायः २२–२४: सूर्य-भौम-बुध-राशिचार-दृष्टिफलाध्यायः",
            titleHindi = "अध्याय २२–२४: १२ राशियों में सूर्य, मंगल एवं बुध तथा उन पर अन्य ग्रहों की दृष्टि का फल",
            titleEnglish = "Chapters 22–24: Sun, Mars & Mercury Across the 12 Signs Modified by Planetary Aspects",
            shlokaSanskrit = """
                मेषगते दिननाथे प्रथितो विद्वान् भवेत्सुतेजस्वी ।
                गुरुसौम्यदृष्टिमिते नृपतिसमानो महाविभवः ॥ २२.१–२ ॥
                कन्यायां बुधसंस्थे प्रगल्भवाक् शिल्पशास्त्रविद् सुकविः ।
                जीवेक्षिते नृपगुरुः शुक्रेक्षिते बहुधनाढ्यश्च ॥ २४.३१–३२ ॥
                IAST: meṣagate dinanāthe prathito vidvān bhavetsutejasvī |
                gurusaumyadṛṣṭimite nṛpatisamāno mahāvibhavaḥ || 22.1–2 ||
                kanyāyāṃFP budhasaṃsthe pragalbhavāk śilpaśāstravid sukaviḥ |
                jīvekṣite nṛpaguruḥ śukrekṣite bahudhanāḍhyaśca || 24.31–32 ||
            """.trimIndent(),
            arthHindi = """
                हिन्दी अनुवाद एवं भावार्थ (सारावली, अध्याय २२–२४ — सूर्य, मंगल एवं बुध का राशि-दृष्टि फल):
                १. सूर्य चार (अध्याय २२): मेष, सिंह, वृश्चिक या धनु में स्थित सूर्य जब गुरु या शुभ ग्रहों से दृष्ट हो, तो जातक उच्च राजकीय अधिकार, कीर्ति और नेतृत्व प्राप्त करता है।
                २. मंगल चार (अध्याय २३): मेष, वृश्चिक या मकर में स्थित मंगल पर शुभ दृष्टि जातक को अजेय साहस, भूमि-संपदा और सैन्य/तकनीकी नेतृत्व देती है।
                ३. बुध चार (अध्याय २४): मिथुन या कन्या में स्थित बुध पर गुरु या शुक्र की दृष्टि जातक को प्रगल्भ वक्ता, शास्त्रज्ञ, अर्थशास्त्री और महाधनी बनाती है।
            """.trimIndent(),
            meaningEnglish = """
                English Translation & Classical Commentary (Saravali, Adhyayas 22–24 — Sun, Mars & Mercury in 12 Signs):
                1. Sun in 12 Signs + Aspects (Ch. 22): Sun in fiery or friendly signs aspected by Jupiter or Mercury confers sovereign authority, fame, and administrative brilliance.
                2. Mars in 12 Signs + Aspects (Ch. 23): Mars in own/exalted or friendly signs aspected by benefics grants landed wealth, strategic command, and technical mastery.
                3. Mercury in 12 Signs + Aspects (Ch. 24): Mercury in Gemini, Virgo, or friendly signs aspected by Jupiter or Venus creates an eloquent scholar, financier, diplomat, and author.
            """.trimIndent(),
            chartRuleKey = "SV_SURYA_KUJA_BUDHA_DRISHTI"
        ),

        // =====================================================================
        // 10. ADHYAYAS 25–28: GURU, SHUKRA & SHANI IN 12 RASIS WITH ASPECTS
        // =====================================================================
        SaravaliShlokaEntity(
            id = 10L,
            skandhaCode = "DRISHTI_VARGA_BHAVA",
            chapterNumber = 25,
            verseReference = "Adhyayas 25–28 • Shlokas 25.1–72, 26.1–72 & 27.1–72",
            domainCategory = "RASI_DRISHTI",
            titleSanskrit = "अध्यायः २५–२८: गुरु-शुक्र-शनि-राशिचार-दृष्टिफलाध्यायः",
            titleHindi = "अध्याय २५–२८: १२ राशियों में बृहस्पति, शुक्र एवं शनि तथा उन पर ग्रह-दृष्टि का फल",
            titleEnglish = "Chapters 25–28: Jupiter, Venus & Saturn Across the 12 Signs Modified by Planetary Aspects",
            shlokaSanskrit = """
                कर्कटगते सुरगुरौ रत्नसुवर्णान्वितो महाप्राज्ञः ।
                चन्द्रेक्षिते नृपपतिः सितेक्षिते सर्वसौख्ययुतः ॥ २५.१९–२० ॥
                तुलावृषमीनस्थे भृगुजे धनवाहनैर्युतो सुभगः ।
                तुलाकुम्भमकरस्थे मन्दे राजाथवा पुरग्रामपतिः ॥ २६.१३, २७.३७ ॥
                IAST: karkaṭagate suragurau ratnasuvarṇānvito mahāprājñaḥ |
                candrekṣite nṛpapatiḥ sitekṣite sarvasaukhyayutaḥ || 25.19–20 ||
                tulāvṛṣamīnasthe bhṛguje dhanavāhanairyuto subhagaḥ |
                tulākumbhamakarasthe mande rājāthavā puragrāmapatiḥ || 26.13, 27.37 ||
            """.trimIndent(),
            arthHindi = """
                हिन्दी अनुवाद एवं भावार्थ (सारावली, अध्याय २५–२८ — गुरु, शुक्र एवं शनि का राशि-दृष्टि फल):
                १. बृहस्पति (अध्याय २५): कर्क, धनु या मीन राशि में स्थित गुरु चन्द्र या शुक्र से दृष्ट होने पर रत्न-स्वर्ण, उच्च प्रज्ञा, राजपद और अखंड सौभाग्य प्रदान करता है।
                २. शुक्र (अध्याय २६): वृषभ, तुला या मीन में स्थित शुक्र बुध या गुरु से दृष्ट होने पर वाहन, ऐश्वर्य, कला-सौंदर्य एवं राजवल्लभता देता है।
                ३. शनि (अध्याय २७–२८): तुला, मकर या कुम्भ में स्थित शनि शुभ ग्रहों से दृष्ट होने पर नगर-प्रमुख, उद्योगपति, न्यायाधीश या विशाल जन-संगठन का स्वामी बनाता है।
            """.trimIndent(),
            meaningEnglish = """
                English Translation & Classical Commentary (Saravali, Adhyayas 25–28 — Jupiter, Venus & Saturn in 12 Signs):
                1. Jupiter in 12 Signs (Ch. 25): Jupiter in Cancer, Sagittarius, Pisces, or friendly signs aspected by Moon, Venus, or Mercury bestows wisdom, treasury wealth, and high honor.
                2. Venus in 12 Signs (Ch. 26): Venus in Taurus, Libra, Pisces, or friendly signs aspected by benefics grants vehicles, artistic renown, marital felicity, and opulence.
                3. Saturn in 12 Signs (Ch. 27–28): Saturn in Libra, Capricorn, or Aquarius aspected by benefics makes one a governor of cities, industrialist, or institutional head.
            """.trimIndent(),
            chartRuleKey = "SV_GURU_SHUKRA_SHANI_DRISHTI"
        ),

        // =====================================================================
        // 11. ADHYAYAS 29–31: PURVA-SHAD-BHAVA-PHALA (HOUSES 1 TO 6)
        // =====================================================================
        SaravaliShlokaEntity(
            id = 11L,
            skandhaCode = "DRISHTI_VARGA_BHAVA",
            chapterNumber = 30,
            verseReference = "Adhyayas 29–31 • Shlokas 29.1–18 & 30.1–72",
            domainCategory = "BHAVA_KARMA",
            titleSanskrit = "अध्यायः २९–३१: लग्नादि-षड्भावफलाध्यायः (तनु-धन-सहज-सुख-पुत्र-रिपुभावाः)",
            titleHindi = "अध्याय २९–३१: प्रथम ६ भावों (लग्न, धन, पराक्रम, सुख, पंचम एवं षष्ठ) में नवग्रह फल",
            titleEnglish = "Chapters 29–31: Effects of Planets in Houses 1 to 6 (Lagna, Wealth, Courage, Home, Intelligence & Rivals)",
            shlokaSanskrit = """
                लग्ने गुरौ विनीतो दीर्घायुः पण्डितो भवेत् त्यागी ।
                धनभवने गुरुशुक्रौ बहुधनधान्यान्वितं कुरुतः ॥ ३०.५, ३०.१७ ॥
                सहजगते भौमार्कौ विक्रमयुक्तं रिपुक्षयं कुरुतः ।
                सुखभवने शशिशुक्रौ वाहनगृहबन्धुपूजितं पुरुषम् ॥ ३०.२५, ३०.३८ ॥
                IAST: lagne gurau vinīto dīrghāyuḥ paṇḍito bhavet tyāgī |
                dhanabhavane guruśukrau bahudhanadhānyānvitaṃ kurutaḥ || 30.5, 30.17 ||
                sahajagate bhaumārkau vikramayuktaṃ ripukṣayaṃ kurutaḥ |
                sukhabhavane śaśiśukrau vāhanagṛhabandhupūjitaṃ puruṣam || 30.25, 30.38 ||
            """.trimIndent(),
            arthHindi = """
                हिन्दी अनुवाद एवं भावार्थ (सारावली, अध्याय २९–३१ — प्रथम ६ भावों का फल):
                • १. लग्न (तनु भाव): लग्न में गुरु/बुध/शुक्र जातक को विद्वान, दीर्घायु, तेजस्वी एवं सदाचारी बनाते हैं (गुरु लग्न में 'दिग्बली' होता है)।
                • २. धन भाव: २रे भाव में गुरु, शुक्र, बुध या पूर्ण चन्द्रमा जातक को वाग्मी और प्रचुर धन-धान्य से संपन्न करते हैं।
                • ३. सहज भाव (३रा): ३रे उपचय भाव में सूर्य, मंगल या शनि अदम्य पराक्रम, धैर्य और शत्रु-विजय देते हैं।
                • ४. सुख भाव (४था): ४थे भाव में चन्द्रमा या शुक्र (दिग्बली) उत्तम भवन, वाहन, माता का सुख और जनप्रियता देते हैं।
                • ५. पंचम व ६ठा भाव: ५वें में शुभ ग्रह प्रखर प्रज्ञा व संतान सुख देते हैं; ६ठे उपचय में पाप ग्रह शत्रुओं और बाधाओं का नाश करते हैं।
            """.trimIndent(),
            meaningEnglish = """
                English Translation & Classical Commentary (Saravali, Adhyayas 29–31 — Houses 1 through 6):
                • 1st House (Lagna): Benefics (especially Digbali Jupiter or Mercury) bestow longevity, scholarship, dignity, and ethical leadership.
                • 2nd House (Dhana): Jupiter, Venus, Mercury, or waxing Moon grant eloquence and accumulated family/financial wealth.
                • 3rd House (Sahaja): Natural malefics (Sun, Mars, Saturn) in the 3rd Upachaya house confer valor, enterprise, and victory over obstacles.
                • 4th House (Sukha): Digbali Moon or Venus in the 4th house grants fine residences, vehicles, inner peace, and public affection.
                • 5th & 6th Houses: Benefics in the 5th grant wisdom and noble progeny, while malefics in the 6th crush competitors and litigation.
            """.trimIndent(),
            chartRuleKey = "SV_BHAVA_1_TO_6"
        ),

        // =====================================================================
        // 12. ADHYAYAS 32–34: UTTARA-SHAD-BHAVA & KARMA-PHALA (HOUSES 7 TO 12)
        // =====================================================================
        SaravaliShlokaEntity(
            id = 12L,
            skandhaCode = "DRISHTI_VARGA_BHAVA",
            chapterNumber = 33,
            verseReference = "Adhyayas 32–34 • Shlokas 31.1–72, 32.1–25, 33.1–36 & 34.1–20",
            domainCategory = "BHAVA_KARMA",
            titleSanskrit = "अध्यायः ३२–३४: सप्तमादि-षड्भाव-कर्मफलाध्यायः (कलत्र-धर्म-कर्म-लाभ-व्ययभावाः)",
            titleHindi = "अध्याय ३२–३४: सप्तम से द्वादश भाव एवं दशम कर्मभाव (यश, अधिकार व आजीविका) का विशेष निर्णय",
            titleEnglish = "Chapters 32–34: Houses 7 to 12 & Kalyanavarma's Special Treatise on the 10th House of Karma",
            shlokaSanskrit = """
                दशमगते दिननाथे पितृधनयुक्तो नृपप्रियो मतिमान् ।
                भौमे दशमस्थे स्यात्प्रतायवान् सर्वकार्यसिद्धिकरः ॥ ३३.२, ३३.८ ॥
                दशमगते सुरगुरौ कीर्तियुतो धर्मकर्मसम्पन्नः ।
                लाभगते सर्वे ग्रहाः प्रकुर्वन्ति बहुविधं वित्तम् ॥ ३३.१४, ३१.६१ ॥
                IAST: daśamagate dinanāthe pitṛdhanayukto nṛpapriyo matimān |
                bhaume daśamasthe syātpratāpavān sarvakāryasiddhikaraḥ || 33.2, 33.8 ||
                daśamagate suragurau kīrtiyuto dharmakarmasampannaḥ |
                lābhagate sarve grahāḥ prakurvanti bahuvidhaṃ vittam || 33.14, 31.61 ||
            """.trimIndent(),
            arthHindi = """
                हिन्दी अनुवाद एवं भावार्थ (सारावली, अध्याय ३२–३४ — ७वें से १२वें भाव एवं दशम कर्म-प्रकरण):
                कल्याणवर्मा ने दशम भाव (कर्मभाव) पर स्वतंत्र अध्याय (अध्याय ३३) लिखा है:
                • ७वाँ व ९वाँ भाव: ७वें में शुभ ग्रह सौभाग्यशाली जीवनसाथी देते हैं; ९वें (भाग्य) में गुरु, शुक्र, बुध या सूर्य धर्म, भाग्योदय और उच्च कीर्ति देते हैं।
                • १०वाँ भाव (कर्मभाव — अध्याय ३३): १०वें में सूर्य व मंगल को 'दिग्बल' प्राप्त होता है जो जातक को प्रतापी और सर्वकार्य-सिद्धिकर बनाता है। १०वें में गुरु जातक को अक्षय कीर्ति और उच्च पद देता है। १०वें का स्वामी या नवांशेश जिस ग्रह से युक्त हो, उसी से आजीविका एवं ख्याति मिलती है।
                • ११वाँ भाव (लाभ): ११वें (सर्वोत्तम उपचय) भाव में स्थित सभी ग्रह विविध स्रोतों से प्रचुर धन और मनोकामना सिद्धि देते हैं।
            """.trimIndent(),
            meaningEnglish = """
                English Translation & Classical Commentary (Saravali, Adhyayas 32–34 — Houses 7 to 12 & Karma-Bhava):
                Kalyanavarma dedicates an entire specialized chapter (Adhyaya 33) to the 10th House of Karma and Fame:
                • 7th & 9th Houses: Benefics in the 7th grant harmonious partnership and public standing; planets in the 9th Trikona bestow Dharma, higher fortune, and mentorship.
                • 10th House (Karma-Bhava, Ch. 33): Sun and Mars attain directional strength (Digbala) in the 10th, conferring executive command and unfailing accomplishment (*Sarvakarya-Siddhikara*). Jupiter, Mercury, or Venus in the 10th bestow enduring renown, noble profession, and wealth.
                • 11th House (Labha): All planets placed in the 11th Upachaya house generate abundant multifaceted income and fulfillment of ambitions.
            """.trimIndent(),
            chartRuleKey = "SV_BHAVA_7_TO_12_KARMA"
        ),

        // =====================================================================
        // 13. ADHYAYAS 35–39: MAHARAJA YOGAS & SOVEREIGN COMBINATIONS
        // =====================================================================
        SaravaliShlokaEntity(
            id = 13L,
            skandhaCode = "RAJAYOGA_DASHA_MULA",
            chapterNumber = 35,
            verseReference = "Adhyayas 35–39 • Shlokas 35.1–85, 36.1–30 & 38.1–25",
            domainCategory = "RAJAYOGA_DASHA",
            titleSanskrit = "अध्यायः ३५–३९: राजयोगाध्यायः (महाराजयोग-साम्राज्ययोग-प्रकरणम्)",
            titleHindi = "अध्याय ३५–३९: महाराजयोग प्रकरण (राजा कल्याणवर्मा के विशिष्ट राजयोग एवं साम्राज्य सूत्र)",
            titleEnglish = "Chapters 35–39: Sovereign Raja Yogas (Kalyanavarma's Royal & Imperial Combinations)",
            shlokaSanskrit = """
                वर्गोत्तमगते लग्ने चन्द्रे वा गुरुनिरीक्षिते बलिभिः ।
                तिसृभिश्चतुर्भिरथवा स्वोच्चस्थैर्जायते पृथ्वीपतिः ॥ ३५.२, ३५.११ ॥
                केन्द्रत्रिकोणपतयः परस्परं संयुता निरीक्षिता वा ।
                कुर्वन्ति राजयोगं प्रबलं श्रीकीर्तिसम्पदां जनकम् ॥ ३५.४२ ॥
                IAST: vargottamagate lagne candre vā gurunirīkṣite balibhiḥ |
                tisṛbhiścaturbhirathavā svoccasthairjāyate pṛthvīpatiḥ || 35.2, 35.11 ||
                kendratrikoṇapatayaḥ parasparaṃ saṃyutā nirīkṣitā vā |
                kurvanti rājayogaṃ prabalaṃ śrīkīrtisampadāṃ janakam || 35.42 ||
            """.trimIndent(),
            arthHindi = """
                हिन्दी अनुवाद एवं भावार्थ (सारावली, अध्याय ३५–३९ — महाराजयोग प्रकरण):
                स्वयं एक राजा होने के कारण कल्याणवर्मा ने ५ अध्यायों (३५–३९) में राजयोगों का अत्यंत प्रामाणिक निरूपण किया है:
                १. वर्गोत्तम लग्न/चन्द्र राजयोग (३५.२): यदि लग्न या चन्द्रमा वर्गोत्तम नवांश में हो और ४ या अधिक बलवान ग्रहों से दृष्ट हो, अथवा गुरु से दृष्ट हो, तो जातक राजा या शीर्ष राष्ट्राध्यक्ष के समान होता है।
                २. उच्च/स्वराशि राजयोग (३५.११): यदि ३ या अधिक ग्रह उच्च, मूलत्रिकोण या स्वराशि में होकर केंद्र में स्थित हों, तो जातक महाप्रतापी शासक या उद्योग-सम्राट होता है।
                ३. केंद्र-त्रिकोण संबंध: केंद्र (१, ४, ७, १०) और त्रिकोण (१, ५, ९) के स्वामियों की युति, दृष्टि या राशि-परिवर्तन जातक को श्री, कीर्ति और उच्च सत्ता प्रदान करता है।
            """.trimIndent(),
            meaningEnglish = """
                English Translation & Classical Commentary (Saravali, Adhyayas 35–39 — Sovereign Raja Yogas):
                As a reigning monarch himself, King Kalyanavarma devotes five major chapters (35–39) to royal combinations:
                1. Vargottama Lagna/Moon Raja Yoga (35.2): When the Ascendant or Moon is Vargottama (occupying the same sign in D-1 and D-9) and aspected by strong planets or Jupiter, the native rises to supreme leadership.
                2. Multi-Exaltation/Own-Sign Raja Yoga (35.11): Three or more planets in exaltation, Moolatrikona, or own sign in Kendras produce an individual of sovereign authority and vast wealth.
                3. Kendra-Trikona Sambandha (35.42): Mutual conjunction, aspect, or Parivartana between lords of Kendras (1, 4, 7, 10) and Trikonas (1, 5, 9) generates powerful Raja Yoga conferring fame and prosperity.
            """.trimIndent(),
            chartRuleKey = "SV_MAHARAJA_YOGAS"
        ),

        // =====================================================================
        // 14. ADHYAYAS 40–45: MOOLA-DASHA, ANTARDASHA & 9 PLANETARY AVASTHAS
        // =====================================================================
        SaravaliShlokaEntity(
            id = 14L,
            skandhaCode = "RAJAYOGA_DASHA_MULA",
            chapterNumber = 40,
            verseReference = "Adhyayas 40–45 • Shlokas 40.1–45, 41.1–60 & 45.1–28",
            domainCategory = "RAJAYOGA_DASHA",
            titleSanskrit = "अध्यायः ४०–४५: दशा-अन्तर्दशा-नवावस्थाफलाध्यायः (दीप्तादि-अवस्थाः)",
            titleHindi = "अध्याय ४०–४५: दशा-अन्तर्दशा फल एवं ग्रहों की ९ अवस्थाएँ (दीप्त, स्वस्थ, मुदित, शांत आदि)",
            titleEnglish = "Chapters 40–45: Dasha & Antardasha Fruition and the 9 Planetary Avasthas (Deepta, Swastha, Mudita, Shanta)",
            shlokaSanskrit = """
                दीप्तः स्वस्थो मुदितः शान्तः शक्तो निपीडितो भीतः ।
                विकलः खलश्च कथितो नवप्रकारो ग्रहावस्थाः ॥ ४५.१ ॥
                स्वोच्चे दीप्तः स्वगृहे स्वस्थो मित्रालये मुदित उदितः ।
                सौम्यवर्गस्थः शान्तः शुद्धैरंशुभिर्युतः शक्तः ॥ ४५.२–३ ॥
                IAST: dīptaḥ svastho muditaḥ śāntaḥ śakto nipīḍito bhītaḥ |
                vikalaḥ khalaśca kathito navaprakāro grahāvasthāḥ || 45.1 ||
                svocce dīptaḥ svagṛhe svastho mitrālaye mudita uditaḥ |
                saumyavargasthaḥ śāntaḥ śuddhairaṃśubhiryutaḥ śaktaḥ || 45.2–3 ||
            """.trimIndent(),
            arthHindi = """
                हिन्दी अनुवाद एवं भावार्थ (सारावली, अध्याय ४०–४५ — दशा एवं ग्रहों की ९ अवस्थाएँ):
                कल्याणवर्मा के अनुसार महादशा और अन्तर्दशा में ग्रह अपनी ९ अवस्थाओं (नवावस्था) के अनुसार फल देता है:
                १. दीप्त (Deepta — उच्च राशि में): राजसम्मान, प्रचुर धन, विजय एवं सर्वोच्च पद।
                २. स्वस्थ (Swastha — स्वराशि में): स्थायी सुख, गृह-वाहन-संपदा, आरोग्यता एवं यश।
                ३. मुदित (Mudita — मित्र राशि में): हर्ष, मित्रों से लाभ, सौभाग्य एवं उन्नति।
                ४. शान्त (Shanta — शुभ वर्गों में): मानसिक शांति, विद्या एवं धर्म-कर्म में सफलता।
                ५. शक्त (Shakta — वक्री/उज्ज्वल किरणों से युक्त): कठिन कार्यों को सिद्ध करने का अदम्य सामर्थ्य।
                (अन्य ४ अवस्थाएँ: निपीडित, भीत, विकल और खल — इनमें शुभ उपायों व जप-दान की आवश्यकता होती है)।
            """.trimIndent(),
            meaningEnglish = """
                English Translation & Classical Commentary (Saravali, Adhyayas 40–45 — Dashas & The 9 Planetary Avasthas):
                Kalyanavarma explains that a planet's Mahadasha and Antardasha deliver results according to its 9-fold state (*Navavastha*):
                1. Deepta (Blazing — in Exaltation): Sovereign authority, victory, fame, and peak affluence.
                2. Swastha (Comfortable — in Own Sign): Domestic felicity, real estate, health, and steady wealth.
                3. Mudita (Delighted — in Friendly Sign): Joy, supportive alliances, and career advancement.
                4. Shanta (Peaceful — in Benefic Vargas): Scholarly success, wisdom, and serene prosperity.
                5. Shakta (Empowered — Bright rays / Retrograde): Extraordinary capacity to accomplish ambitious undertakings.
                (The remaining states—Nipidita, Bhita, Vikala, Khala—call for remedial Upayas during their sub-periods).
            """.trimIndent(),
            chartRuleKey = "SV_DASHA_NAVAVASTHA"
        ),

        // =====================================================================
        // 15. ADHYAYAS 46–47: STRI-JATAKA & ASHTAKAVARGA PHALA
        // =====================================================================
        SaravaliShlokaEntity(
            id = 15L,
            skandhaCode = "RAJAYOGA_DASHA_MULA",
            chapterNumber = 47,
            verseReference = "Adhyayas 46–47 • Shlokas 46.1–42 & 47.1–35",
            domainCategory = "RAJAYOGA_DASHA",
            titleSanskrit = "अध्यायः ४६–४७: स्त्रीजातक-अष्टकवर्गफलाध्यायः",
            titleHindi = "अध्याय ४६–४७: स्त्री-जातक (दांपत्य सौभाग्य योग) एवं अष्टकवर्ग बिंदु फल",
            titleEnglish = "Chapters 46–47: Partner & Female Horoscopy (Stri-Jataka) and Ashtakavarga Bindu Strength",
            shlokaSanskrit = """
                लग्नेन्दुसमं यद्वा तयोर्बलीयान् भवेत्सौम्ययुतः ।
                सप्तमभवनं शुद्धं सौभाग्यवतीं करोति वनिताम् ॥ ४६.३ ॥
                अष्टकवर्गे बिन्दुचयाधिक्ये राशिभावगताः ।
                वितरन्ति विपुलां श्रियं आरोग्यं राज्यसम्पदं च ॥ ४७.१२ ॥
                IAST: lagnendusamaṃ yadvā tayorbalīyān bhavetsaumyayutaḥ |
                saptamabhavanaṃ śuddhaṃ saubhāgyavatīṃ karoti vanitām || 46.3 ||
                aṣṭakavarge binducayādhikye rāśibhāvagatāḥ |
                vitaranti vipulāṃ śriyaṃ ārogyaṃ rājyasampadaṃ ca || 47.12 ||
            """.trimIndent(),
            arthHindi = """
                हिन्दी अनुवाद एवं भावार्थ (सारावली, अध्याय ४६–४७ — स्त्री-जातक एवं अष्टकवर्ग):
                १. दांपत्य एवं सौभाग्य निर्णय (अध्याय ४६): लग्न और चन्द्रमा में से जो अधिक बली हो, वह शुभ ग्रहों से युक्त/दृष्ट हो तथा सप्तम एवं अष्टम भाव शुद्ध/बली हों, तो अखंड दांपत्य सौभाग्य, उत्तम चरित्र एवं ऐश्वर्य प्राप्त होता है।
                २. अष्टकवर्ग बिंदु फल (अध्याय ४७): जिन राशियों और भावों में भिन्नाष्टकवर्ग (५+ बिंदु) तथा सर्वाष्टकवर्ग (२८+ बिंदु) की अधिकता होती है, उन भावों से संबंधित विषयों और गोचर में जातक को विपुल लक्ष्मी, आरोग्य और राजसंपदा मिलती है।
            """.trimIndent(),
            meaningEnglish = """
                English Translation & Classical Commentary (Saravali, Adhyayas 46–47 — Stri-Jataka & Ashtakavarga):
                1. Partner & Marital Felicity (Ch. 46): When the stronger of Lagna and Moon is aspected by benefics and the 7th and 8th houses are fortified, the chart bestows enduring marital harmony, dignity, and prosperity.
                2. Ashtakavarga Bindu Power (Ch. 47): Houses and signs accumulating high Bhinnashtakavarga (5+ bindus) and Sarvashtakavarga (28+ bindus) yield abundant wealth, vitality, and success whenever activated by Dasha or Gochara transits.
            """.trimIndent(),
            chartRuleKey = "SV_STRI_ASHTAKAVARGA"
        ),

        // =====================================================================
        // 16. ADHYAYAS 48–49: HORA (D-2) & DREKKANA (D-3) PHALA
        // =====================================================================
        SaravaliShlokaEntity(
            id = 16L,
            skandhaCode = "RAJAYOGA_DASHA_MULA",
            chapterNumber = 49,
            verseReference = "Adhyayas 48–49 • Shlokas 48.1–12 & 49.1–36",
            domainCategory = "VARGA_NASHTA",
            titleSanskrit = "अध्यायः ४८–४९: होराफल-षट्त्रिंशद्द्रेष्काणस्वरूपाध्यायः",
            titleHindi = "अध्याय ४८–४९: होरा (D-2) फल एवं ३६ द्रेष्काण (D-3) के स्वरूप तथा फल",
            titleEnglish = "Chapters 48–49: Solar/Lunar Hora (D-2) Results & the 36 Decanates (Drekkana D-3)",
            shlokaSanskrit = """
                ओजराशिषु सूर्यस्य होरा पूर्वार्ध संज्ञिता ।
                युग्मराशिषु चन्द्रस्य विपर्ययमतः परम् ॥ ४८.१ ॥
                आयुधसर्पविहङ्गाः चतुष्पदाश्चेति द्रेष्काणाः ।
                स्वस्वामिसौम्यदृष्टाः कुर्वन्ति नृपप्रियं धनिनम् ॥ ४९.२ ॥
                IAST: ojarāśiṣu sūryasya horā pūrvārdha saṃjñitā |
                yugmarāśiṣu candrasya viparyayamataḥ param || 48.1 ||
                āyudhasarpavihaṅgāḥ catuṣpadāśceti dreṣkāṇāḥ |
                svasvāmisaumyadṛṣṭāḥ kurvanti nṛpapriyaṃ dhaninam || 49.2 ||
            """.trimIndent(),
            arthHindi = """
                हिन्दी अनुवाद एवं भावार्थ (सारावली, अध्याय ४८–४९ — होरा एवं द्रेष्काण फल):
                १. होरा (D-2) फल (अध्याय ४८): विषम राशियों में प्रथम होरा (०°–१५°) सूर्य की और द्वितीय होरा (१५°–३०°) चन्द्रमा की होती है; सम राशियों में इसके विपरीत। सूर्य होरा में क्रूर/तेजस्वी ग्रह स्व-पराक्रम से धन देते हैं और चन्द्र होरा में सौम्य ग्रह सहज लक्ष्मी, सौम्यता एवं जन-संपर्क से समृद्धि देते हैं।
                २. ३६ द्रेष्काण (D-3) फल (अध्याय ४९): १२ राशियों के ३६ द्रेष्काणों (०°–१०° प्रथम, १०°–२०° मध्यम, २०°–३०° तृतीय) और उनके आयुध, सर्प, पक्षी व चतुष्पद स्वरूपों का वर्णन है। अपने स्वामी या शुभ ग्रहों से दृष्ट द्रेष्काण लग्न जातक को नृपप्रिय, साहसी और महाधनी बनाता है।
            """.trimIndent(),
            meaningEnglish = """
                English Translation & Classical Commentary (Saravali, Adhyayas 48–49 — Hora D-2 & Drekkana D-3):
                1. Hora (D-2) Wealth Rules (Ch. 48): In odd signs, 0°–15° is Sun's Hora and 15°–30° is Moon's Hora; in even signs it is reversed. Energetic planets in Surya Hora grant wealth through bold self-effort, while benefics in Chandra Hora grant effortless prosperity and public favor.
                2. The 36 Drekkanas (D-3, Ch. 49): Describes the iconographic forms and psychological traits of all 36 decanates (0°–10° First, 10°–20° Middle, 20°–30° Third Drekkana across the 12 signs). A rising Drekkana aspected by its lord or benefics produces a courageous, wealthy, and honored individual.
            """.trimIndent(),
            chartRuleKey = "SV_HORA_DREKKANA"
        ),

        // =====================================================================
        // 17. ADHYAYAS 50–51: NAVAMSA (D-9), DWADASAMSA (D-12) & TRIMSAMSA (D-30)
        // =====================================================================
        SaravaliShlokaEntity(
            id = 17L,
            skandhaCode = "RAJAYOGA_DASHA_MULA",
            chapterNumber = 50,
            verseReference = "Adhyayas 50–51 • Shlokas 50.1–108 & 51.1–30",
            domainCategory = "VARGA_NASHTA",
            titleSanskrit = "अध्यायः ५०–५१: नवांश-द्वादशांश-त्रिंशांशफलाध्यायः",
            titleHindi = "अध्याय ५०–५१: १०८ नवांश पद (D-9), वर्गोत्तम बल, द्वादशांश (D-12) एवं त्रिंशांश (D-30) फल",
            titleEnglish = "Chapters 50–51: The 108 Navamsas (D-9), Vargottama Power, Dwadasamsa (D-12) & Trimsamsa (D-30)",
            shlokaSanskrit = """
                नवांशके स्वकीयस्थे ग्रहे वा लग्नसञ्ज्ञिते ।
                वर्गोत्तमाख्ये विख्यातो नरो भवति भाग्यवान् ॥ ५०.३ ॥
                अश्विन्यादिचतुष्पादभेदतः शतसंख्यकाः ।
                अष्टोत्तरा नवांशांशास्तेषां वक्ष्यामि लक्षणम् ॥ ५०.१ ॥
                IAST: navāṃśake svakīyasthe grahe vā lagnasañjñite |
                vargottamākhye vikhyāto naro bhavati bhāgyavān || 50.3 ||
                aśvinyādicatuṣpādabhedataḥ śatasaṃkhyakāḥ |
                aṣṭottarā navāṃśāṃśāsteṣāṃ vakṣyāmi lakṣaṇam || 50.1 ||
            """.trimIndent(),
            arthHindi = """
                हिन्दी अनुवाद एवं भावार्थ (सारावली, अध्याय ५०–५१ — नवांश, द्वादशांश एवं त्रिंशांश फल):
                १. १०८ नवांश पद एवं वर्गोत्तम (अध्याय ५०): अश्विनी से रेवती तक २७ नक्षत्रों के १०८ नवांश पदों का विशिष्ट फल बताया गया है। जो लग्न या ग्रह राशि कुंडली (D-1) और नवांश कुंडली (D-9) दोनों में एक ही राशि में हो, वह 'वर्गोत्तम' कहलाता है और जातक को विख्यात, भाग्यशाली एवं स्व-क्षेत्र में सर्वोच्च बनाता है।
                २. द्वादशांश (D-12) एवं त्रिंशांश (D-30) (अध्याय ५१): द्वादशांश से माता-पिता व वंश-परंपरा का तथा त्रिंशांश से चरित्र की पवित्रता व संकट-रक्षा का सूक्ष्म विचार किया जाता है।
            """.trimIndent(),
            meaningEnglish = """
                English Translation & Classical Commentary (Saravali, Adhyayas 50–51 — Navamsa, Dwadasamsa & Trimsamsa):
                1. The 108 Navamsa Padas & Vargottama (Ch. 50): Delineates birth in each of the 108 Navamsa padas across the 12 signs. Any planet or Ascendant occupying the same sign in both Rasi (D-1) and Navamsa (D-9) is *Vargottama*, conferring resilience, fame, and enduring fortune.
                2. Dwadasamsa (D-12) & Trimsamsa (D-30) (Ch. 51): Uses D-12 for ancestral lineage and parental fortune, and D-30 for ethical fortitude and protection against adversity.
            """.trimIndent(),
            chartRuleKey = "SV_NAVAMSA_VARGOTTAMA"
        ),

        // =====================================================================
        // 18. ADHYAYAS 52–55: NIRYANA, NASHTA-JATAKA (LOST HOROSCOPE) & UPASAMHARA
        // =====================================================================
        SaravaliShlokaEntity(
            id = 18L,
            skandhaCode = "RAJAYOGA_DASHA_MULA",
            chapterNumber = 54,
            verseReference = "Adhyayas 52–55 • Shlokas 52.1–25, 54.1–28 & 55.1–10",
            domainCategory = "VARGA_NASHTA",
            titleSanskrit = "अध्यायः ५२–५५: निर्याण-नष्टजातक-ग्रन्थोपसंहाराध्यायः",
            titleHindi = "अध्याय ५२–५५: मोक्ष/निर्याण विचार, नष्ट-जातक (अज्ञात जन्मकाल शोधन) एवं ग्रन्थ उपसंहार",
            titleEnglish = "Chapters 52–55: Spiritual Liberation (Moksha), Nashta-Jataka (Lost Horoscope Rectification) & Colophon",
            shlokaSanskrit = """
                द्वादशगते सुरगुरौ शुभदृष्टे मोक्षभाग् भवेत्पुरुषः ।
                अज्ञातजन्मसमये प्रश्नलग्नवशाद्वदेज्जातकम् ॥ ५२.१८, ५४.१ ॥
                इति विरचिता नरेन्द्रैर्व्याघ्रपदाधीश्वरेण कल्याणवर्मणा ।
                सारावली समस्ता होराशास्त्रार्थसम्पन्ना ॥ ५५.९ ॥
                IAST: dvādaśagate suragurau śubhadṛṣṭe mokṣabhāg bhavetpuruṣaḥ |
                ajñātajanmasamaye praśnalagnavaśādvadejjātakam || 52.18, 54.1 ||
                iti viracitā narendrairvyāghrapadādhīśvareṇa kalyāṇavarmaṇā |
                sārāvalī samastā horāśāstrārthasampannā || 55.9 ||
            """.trimIndent(),
            arthHindi = """
                हिन्दी अनुवाद एवं भावार्थ (सारावली, अध्याय ५२–५५ — मोक्ष, नष्ट-जातक एवं उपसंहार):
                १. मोक्ष एवं ऊर्ध्वगति (अध्याय ५२): यदि १२वें भाव, केतु या धनु/मीन राशि पर बृहस्पति और शुभ ग्रहों का प्रभाव हो, तो जातक परम आध्यात्मिक ज्ञान और मोक्ष (परम गति) प्राप्त करता है।
                २. नष्ट-जातक शोधन (अध्याय ५४): जिनका जन्म समय या तिथि अज्ञात अथवा संदिग्ध हो, उनके लिए प्रश्न-लग्न, आरूढ़, द्रेष्काण एवं प्राणपद/नवांश द्वारा वास्तविक जन्म-लग्न निकालने की विधि दी गई है।
                ३. उपसंहार (अध्याय ५५): व्याघ्रपद के अधिपति राजा कल्याणवर्मा द्वारा रचित यह 'सारावली' संपूर्ण होराशास्त्र के सार से परिपूर्ण होकर ज्योतिषियों के कंठहार के समान सुशोभित है।
            """.trimIndent(),
            meaningEnglish = """
                English Translation & Classical Commentary (Saravali, Adhyayas 52–55 — Moksha, Nashta-Jataka & Colophon):
                1. Spiritual Liberation (Ch. 52): When Jupiter, Ketu, or benefics fortify the 12th house or Pisces/Sagittarius Navamsa, the native attains spiritual realization and final liberation (*Moksha*).
                2. Nashta-Jataka & Birth Time Rectification (Ch. 54): Provides mathematical algorithms to reconstruct an unknown or uncertain birth chart using Prashna Lagna, Drekkana, Rasi-Ayana, and Navamsa alignment.
                3. Royal Colophon (Ch. 55): Concludes King Kalyanavarma's 55-chapter masterpiece *Saravali*, synthesizing the entire ocean of classical Hora Shastra.
            """.trimIndent(),
            chartRuleKey = "SV_NASHTA_MOKSHA"
        )
    )

    fun evaluateVerseForChart(
        verse: SaravaliShlokaEntity,
        parsed: ParsedHoroscope
    ): BphsLiveChartApplication {
        val shastra = VedicShastraEngine.analyzeHoroscope(parsed)
        val lagna = parsed.lagnaRasi
        val moon = parsed.grahas.firstOrNull { it.id == "moon" }
        val sun = parsed.grahas.firstOrNull { it.id == "sun" }
        val mars = parsed.grahas.firstOrNull { it.id == "mars" }
        val mercury = parsed.grahas.firstOrNull { it.id == "mercury" }
        val jupiter = parsed.grahas.firstOrNull { it.id == "jupiter" }
        val venus = parsed.grahas.firstOrNull { it.id == "venus" }
        val saturn = parsed.grahas.firstOrNull { it.id == "saturn" }

        // Group Classical 7 Grahas (and nodes) by Rasi to detect Conjunctions (Dwigraha, Trigraha, Chaturgraha+)
        val sevenGrahas = parsed.grahas.filter { it.id !in listOf("rahu", "ketu") }
        val byRasiSeven = sevenGrahas.groupBy { it.rasi.number }
        val byRasiAll = parsed.grahas.groupBy { it.rasi.number }

        val conjGroupsAll = byRasiAll.values.filter { it.size >= 2 }
        val conjSummaryAll = if (conjGroupsAll.isNotEmpty()) {
            conjGroupsAll.joinToString(" • ") { grp ->
                val rasiName = grp.first().rasi.sanskritName
                val hNum = ((grp.first().rasi.number - lagna.number).mod(12)) + 1
                "${grp.joinToString("+") { it.name }} ($rasiName, H$hNum)"
            }
        } else {
            "प्रत्येकं ग्रहः स्वतन्त्रराशिस्थः (No multi-planet conjunctions; each planet in distinct Rasi)"
        }

        val shadbalaTop = shastra.planetMetrics.values.maxByOrNull { it.shadbalaPercent }
        val shadbalaTopName = shadbalaTop?.grahaId?.replaceFirstChar { it.uppercase() } ?: "Jupiter"
        val shadbalaTopRupas = shadbalaTop?.shadbalaRupas ?: "7.10"

        return when (verse.chartRuleKey) {
            "SV_SANJNA_SHADVARGA" -> {
                val dignified = parsed.grahas.filter {
                    (it.rasi.number == it.navamsaRasi.number) ||
                        it.dignity.contains("Exalt", true) ||
                        it.dignity.contains("Own", true)
                }.joinToString(", ") { "${it.name} (${it.rasi.sanskritName})" }
                    .ifBlank { "${lagna.sanskritName} Lagna (${lagna.lord})" }
                BphsLiveChartApplication(
                    verdictSanskrit = "लग्नम्: ${lagna.sanskritName} (${lagna.lord}) • षड्वर्गबलीयान्: $dignified।",
                    verdictHindi = "सारावली अध्याय १–४ के अनुसार आपका उदय लग्न '${lagna.sanskritName}' (स्वामी ${lagna.lord}) है तथा षड्वर्ग में प्रमुख बलवान ग्रह: $dignified।",
                    verdictEnglish = "Per Saravali Ch. 1–4, your chart rises in ${lagna.sanskritName} (${lagna.englishName}, ruled by ${lagna.lord}) with key Shadvarga-fortified planets: $dignified."
                )
            }

            "SV_ARISHTA_BHANGA" -> {
                val kendraRasis = listOf(
                    lagna.number,
                    ((lagna.number + 2) % 12) + 1,
                    ((lagna.number + 5) % 12) + 1,
                    ((lagna.number + 8) % 12) + 1
                )
                val kendraBenefics = parsed.grahas.filter {
                    it.id in listOf("jupiter", "venus", "mercury", "moon") && it.rasi.number in kendraRasis
                }.joinToString(", ") { "${it.name} (${it.rasi.sanskritName})" }
                    .ifBlank { "चन्द्रेश/लग्नेश रक्षा (${lagna.lord})" }
                BphsLiveChartApplication(
                    verdictSanskrit = "अरिष्टभङ्गरक्षा (केन्द्रसौम्याः): $kendraBenefics • चन्द्रः ${moon?.rasi?.sanskritName ?: "—"} राशौ।",
                    verdictHindi = "सारावली अध्याय ७ (अरिष्टभंग) के अनुसार आपकी कुंडली में केंद्रस्थ शुभ रक्षा कवच: $kendraBenefics, जो विघ्नों का निवारण कर दीर्घायु और स्वास्थ्य प्रदान करता है।",
                    verdictEnglish = "Per Saravali Ch. 7 (Arishta-Bhanga), your natal protection shield is anchored by Kendra benefics [$kendraBenefics] alongside Moon in ${moon?.rasi?.sanskritName ?: "—"}."
                )
            }

            "SV_NABHASA_CHANDRA" -> {
                val occupiedSignsCount = byRasiSeven.keys.size
                val sankhyaYoga = when (occupiedSignsCount) {
                    7 -> "वल्लकी (वीणा) नाभस योग (Vallaki / Veena Yoga — 7 signs)"
                    6 -> "दामिनी नाभस योग (Damini Yoga — 6 signs)"
                    5 -> "पाश नाभस योग (Pasha Yoga — 5 signs)"
                    4 -> "केदार नाभस योग (Kedara Yoga — 4 signs)"
                    3 -> "शूल नाभस योग (Shula Yoga — 3 signs)"
                    2 -> "युग नाभस योग (Yuga Yoga — 2 signs)"
                    else -> "गोल नाभस योग (Gola Yoga — 1 sign)"
                }
                val moonRasi = moon?.rasi?.number ?: 1
                val sunaphaPlanets = sevenGrahas.filter { it.id !in listOf("sun", "moon") && ((it.rasi.number - moonRasi).mod(12)) == 1 }
                val anaphaPlanets = sevenGrahas.filter { it.id !in listOf("sun", "moon") && ((it.rasi.number - moonRasi).mod(12)) == 11 }
                val chandraYoga = when {
                    sunaphaPlanets.isNotEmpty() && anaphaPlanets.isNotEmpty() ->
                        "दुरुधरा योग (${(sunaphaPlanets + anaphaPlanets).joinToString("+") { it.name }})"
                    sunaphaPlanets.isNotEmpty() ->
                        "सुनफा योग (${sunaphaPlanets.joinToString("+") { it.name }})"
                    anaphaPlanets.isNotEmpty() ->
                        "अनफा योग (${anaphaPlanets.joinToString("+") { it.name }})"
                    else -> "केन्द्र-चन्द्र बल"
                }
                BphsLiveChartApplication(
                    verdictSanskrit = "नाभसयोगः: $sankhyaYoga • चन्द्रयोगः: $chandraYoga।",
                    verdictHindi = "सारावली अध्याय ११ एवं १३ के अनुसार आपकी कुंडली में ७ ग्रह $occupiedSignsCount राशियों में स्थित होकर '$sankhyaYoga' तथा चन्द्रमा से '$chandraYoga' का निर्माण करते हैं।",
                    verdictEnglish = "Per Saravali Ch. 11 & 13, your 7 classical planets occupy $occupiedSignsCount Rasis forming $sankhyaYoga, with lunar $chandraYoga."
                )
            }

            "SV_DWIGRAHA_LUMINARIES" -> {
                val sunConjs = parsed.grahas.filter { it.id != "sun" && it.rasi.number == sun?.rasi?.number }
                val moonConjs = parsed.grahas.filter { it.id != "moon" && it.rasi.number == moon?.rasi?.number }
                val sunConjText = if (sunConjs.isNotEmpty()) {
                    "सूर्य+${sunConjs.joinToString("+") { it.name }} (${sun?.rasi?.sanskritName})"
                } else {
                    "सूर्यः एकाकी ${sun?.rasi?.sanskritName ?: "—"} राशौ"
                }
                val moonConjText = if (moonConjs.isNotEmpty()) {
                    "चन्द्र+${moonConjs.joinToString("+") { it.name }} (${moon?.rasi?.sanskritName})"
                } else {
                    "चन्द्रः एकाकी ${moon?.rasi?.sanskritName ?: "—"} राशौ"
                }
                BphsLiveChartApplication(
                    verdictSanskrit = "सूर्ययुतिः: $sunConjText • चन्द्रयुतिः: $moonConjText।",
                    verdictHindi = "सारावली अध्याय १४–१५ (सूर्य-चन्द्र द्विग्रह युति) के अनुसार आपकी कुंडली में सूर्य-योग: [$sunConjText] तथा चन्द्र-योग: [$moonConjText] सक्रिय हैं।",
                    verdictEnglish = "Per Saravali Ch. 14–15 (Luminary Conjunctions), your chart features Solar placement [$sunConjText] and Lunar placement [$moonConjText]."
                )
            }

            "SV_DWIGRAHA_TARAGRAHAS" -> {
                BphsLiveChartApplication(
                    verdictSanskrit = "जन्मकुण्डल्यां ग्रहयुतयः: $conjSummaryAll।",
                    verdictHindi = "सारावली अध्याय १५ (द्विग्रह-युति प्रकरण) के अनुसार आपकी जन्म-कुंडली में सक्रिय ग्रह-संयोग: $conjSummaryAll।",
                    verdictEnglish = "Per Kalyanavarma's Dwigraha-Yuti Compendium (Ch. 15), the active planetary conjunctions in your birth chart are: $conjSummaryAll."
                )
            }

            "SV_TRIGRAHA_YUTI" -> {
                val triGroups = byRasiAll.values.filter { it.size >= 3 }
                val triText = if (triGroups.isNotEmpty()) {
                    triGroups.joinToString(" • ") { grp ->
                        val hNum = ((grp.first().rasi.number - lagna.number).mod(12)) + 1
                        "${grp.joinToString("+") { it.name }} (${grp.first().rasi.sanskritName}, H$hNum)"
                    }
                } else {
                    "त्रिग्रहयुतिः नास्ति • द्विग्रह/स्वतन्त्रस्थितयः ($conjSummaryAll)"
                }
                BphsLiveChartApplication(
                    verdictSanskrit = "त्रिग्रहसंसर्गः: $triText।",
                    verdictHindi = "सारावली अध्याय १६ (त्रिग्रह-युति) के अनुसार आपकी कुंडली में तीन-ग्रहों के संयोग की स्थिति: $triText।",
                    verdictEnglish = "Per Saravali Ch. 16 (Trigraha-Yuti), your 3-planet conjunction status is: $triText."
                )
            }

            "SV_STELLIUM_PRAVRAJYA" -> {
                val maxGroup = byRasiAll.values.maxByOrNull { it.size }.orEmpty()
                val maxRasi = maxGroup.firstOrNull()?.rasi?.sanskritName ?: lagna.sanskritName
                val maxHouse = maxGroup.firstOrNull()?.let { ((it.rasi.number - lagna.number).mod(12)) + 1 } ?: 1
                BphsLiveChartApplication(
                    verdictSanskrit = "गहना ग्रहयुतिः: ${maxGroup.size} ग्रहाः $maxRasi राशौ (भाव $maxHouse — ${maxGroup.joinToString("+") { it.name }})।",
                    verdictHindi = "सारावली अध्याय १७–१९ के अनुसार आपकी कुंडली में सर्वाधिक ग्रह-संकेन्द्रण (Stellium) '$maxRasi' राशि (भाव $maxHouse) में है जहाँ ${maxGroup.size} ग्रह (${maxGroup.joinToString(", ") { it.name }}) स्थित हैं।",
                    verdictEnglish = "Per Saravali Ch. 17–19, your highest planetary concentration is in $maxRasi (House $maxHouse) with ${maxGroup.size} planet(s): [${maxGroup.joinToString(", ") { it.name }}]."
                )
            }

            "SV_CHANDRA_RASI_DRISHTI" -> {
                val moonRasiNum = moon?.rasi?.number ?: 1
                // Check which planets aspect Moon's Rasi (7th aspect for all + 4/8 Mars, 5/9 Jupiter, 3/10 Saturn)
                val aspectingMoon = parsed.grahas.filter { g ->
                    if (g.id == "moon") return@filter false
                    val diff = ((moonRasiNum - g.rasi.number).mod(12)) + 1
                    diff == 7 ||
                        (g.id == "mars" && (diff == 4 || diff == 8)) ||
                        (g.id == "jupiter" && (diff == 5 || diff == 9)) ||
                        (g.id == "saturn" && (diff == 3 || diff == 10))
                }
                val aspectLabel = if (aspectingMoon.isNotEmpty()) {
                    aspectingMoon.joinToString(", ") { "${it.name} (${it.rasi.sanskritName}तः)" }
                } else {
                    "राशिस्वामी ${moon?.rasi?.lord ?: "—"} प्रभावः"
                }
                BphsLiveChartApplication(
                    verdictSanskrit = "चन्द्रः ${moon?.rasi?.sanskritName ?: "—"} राशौ (${moon?.formattedDegree ?: ""}) • चन्द्रोपरि दृष्टयः: $aspectLabel।",
                    verdictHindi = "सारावली अध्याय २०–२१ के अनुसार आपके चन्द्रमा '${moon?.rasi?.sanskritName ?: "—"}' राशि में स्थित हैं तथा उन पर पड़ने वाली ग्रह-दृष्टियाँ: $aspectLabel।",
                    verdictEnglish = "Per Saravali Ch. 20–21 (72-Fold Lunar Aspect Matrix), your Moon in ${moon?.rasi?.sanskritName ?: "—"} (${moon?.rasi?.englishName}) receives planetary aspect/influence from: $aspectLabel."
                )
            }

            "SV_SURYA_KUJA_BUDHA_DRISHTI" -> {
                BphsLiveChartApplication(
                    verdictSanskrit = "सूर्यः ${sun?.rasi?.sanskritName ?: "—"} • भौमः ${mars?.rasi?.sanskritName ?: "—"} • बुधः ${mercury?.rasi?.sanskritName ?: "—"} राशौ।",
                    verdictHindi = "सारावली अध्याय २२–२४ के अनुसार आपकी कुंडली में सूर्य '${sun?.rasi?.sanskritName ?: "—"}' (${sun?.dignity ?: "Normal"}), मंगल '${mars?.rasi?.sanskritName ?: "—"}' (${mars?.dignity ?: "Normal"}) एवं बुध '${mercury?.rasi?.sanskritName ?: "—"}' (${mercury?.dignity ?: "Normal"}) में स्थित होकर तेज, साहस और बुद्धि प्रदान करते हैं।",
                    verdictEnglish = "Per Saravali Ch. 22–24, your Sun is in ${sun?.rasi?.sanskritName ?: "—"} (${sun?.formattedDegree ?: ""}), Mars in ${mars?.rasi?.sanskritName ?: "—"} (${mars?.formattedDegree ?: ""}), and Mercury in ${mercury?.rasi?.sanskritName ?: "—"} (${mercury?.formattedDegree ?: ""})."
                )
            }

            "SV_GURU_SHUKRA_SHANI_DRISHTI" -> {
                BphsLiveChartApplication(
                    verdictSanskrit = "गुरुः ${jupiter?.rasi?.sanskritName ?: "—"} • शुक्रः ${venus?.rasi?.sanskritName ?: "—"} • शनिः ${saturn?.rasi?.sanskritName ?: "—"} राशौ।",
                    verdictHindi = "सारावली अध्याय २५–२८ के अनुसार आपकी कुंडली में बृहस्पति '${jupiter?.rasi?.sanskritName ?: "—"}', शुक्र '${venus?.rasi?.sanskritName ?: "—"}' तथा शनि '${saturn?.rasi?.sanskritName ?: "—"}' राशि में स्थित होकर प्रज्ञा, ऐश्वर्य और कर्म-सिद्धि को निर्धारित करते हैं।",
                    verdictEnglish = "Per Saravali Ch. 25–28, your Jupiter is in ${jupiter?.rasi?.sanskritName ?: "—"} (${jupiter?.formattedDegree ?: ""}), Venus in ${venus?.rasi?.sanskritName ?: "—"} (${venus?.formattedDegree ?: ""}), and Saturn in ${saturn?.rasi?.sanskritName ?: "—"} (${saturn?.formattedDegree ?: ""})."
                )
            }

            "SV_BHAVA_1_TO_6" -> {
                val h1to6Planets = parsed.grahas.mapNotNull { g ->
                    val h = ((g.rasi.number - lagna.number).mod(12)) + 1
                    if (h in 1..6) "${g.name} (H$h)" else null
                }.joinToString(", ").ifBlank { "लग्नेशः ${lagna.lord}" }
                BphsLiveChartApplication(
                    verdictSanskrit = "लग्नादि-षड्भावस्थिताः ग्रहाः: $h1to6Planets।",
                    verdictHindi = "सारावली अध्याय २९–३१ के अनुसार आपके प्रथम ६ भावों (लग्न से षष्ठ भाव) में स्थित ग्रह: $h1to6Planets।",
                    verdictEnglish = "Per Saravali Ch. 29–31, planets occupying your first six houses (Lagna through 6th Bhava) are: $h1to6Planets."
                )
            }

            "SV_BHAVA_7_TO_12_KARMA" -> {
                val tenthRasiNum = ((lagna.number + 8) % 12) + 1
                val tenthRasi = RasiInfo.fromNumber(tenthRasiNum)
                val tenthOccupants = parsed.grahas.filter { it.rasi.number == tenthRasiNum }
                    .joinToString(", ") { it.name }
                    .ifBlank { "दशमेश ${tenthRasi.lord}" }
                val eleventhRasiNum = ((lagna.number + 9) % 12) + 1
                val eleventhOccupants = parsed.grahas.filter { it.rasi.number == eleventhRasiNum }
                    .joinToString(", ") { it.name }
                    .ifBlank { "लाभेश ${RasiInfo.fromNumber(eleventhRasiNum).lord}" }
                BphsLiveChartApplication(
                    verdictSanskrit = "दशमकर्मभावः (${tenthRasi.sanskritName}): $tenthOccupants • एकादशलाभभावः: $eleventhOccupants।",
                    verdictHindi = "सारावली अध्याय ३३ (कर्मभाव प्रकरण) के अनुसार आपके १०वें भाव (${tenthRasi.sanskritName}) का कारकत्व '$tenthOccupants' तथा ११वें लाभ भाव का कारकत्व '$eleventhOccupants' द्वारा संचालित है।",
                    verdictEnglish = "Per Kalyanavarma's Karma-Bhava chapter (Ch. 33), your 10th house (${tenthRasi.sanskritName}) is governed by [$tenthOccupants] and your 11th house of gains by [$eleventhOccupants]."
                )
            }

            "SV_MAHARAJA_YOGAS" -> {
                val vargottamas = parsed.grahas.filter { it.rasi.number == it.navamsaRasi.number }.map { it.name }
                val rajaYogas = shastra.classicalYogas.filter { !it.isDosha }.take(3).joinToString(" • ") { it.name }
                    .ifBlank { "केन्द्र-त्रिकोण राजयोग (${lagna.lord})" }
                val vargLabel = if (vargottamas.isNotEmpty()) vargottamas.joinToString(", ") else lagna.sanskritName
                BphsLiveChartApplication(
                    verdictSanskrit = "महाराजयोगाः: $rajaYogas • वर्गोत्तमबलम्: $vargLabel।",
                    verdictHindi = "सारावली अध्याय ३५–३९ (महाराजयोग) के अनुसार आपकी कुंडली में प्रमुख राजयोग: [$rajaYogas] तथा वर्गोत्तम बल: [$vargLabel]।",
                    verdictEnglish = "Per Saravali Ch. 35–39 (Maharaja Yogas), your active royal combinations are [$rajaYogas] supported by Vargottama strength in [$vargLabel]."
                )
            }

            "SV_DASHA_NAVAVASTHA" -> {
                val maha = parsed.dashas.firstOrNull { it.isCurrent } ?: parsed.dashas.firstOrNull()
                val bhukti = maha?.let { VedicShastraEngine.computeAntardashas(it).firstOrNull { b -> b.isCurrent } }
                val mahaGraha = parsed.grahas.firstOrNull { it.name.equals(maha?.lord, ignoreCase = true) }
                val avasthaName = when {
                    mahaGraha?.dignity?.contains("Exalt", true) == true -> "दीप्तावस्था (Deepta — Blazing/Exalted)"
                    mahaGraha?.dignity?.contains("Own", true) == true || mahaGraha?.dignity?.contains("Moola", true) == true ->
                        "स्वस्थावस्था (Swastha — Own Sign Comfort)"
                    mahaGraha != null && mahaGraha.rasi.number == mahaGraha.navamsaRasi.number ->
                        "शान्तावस्था (Shanta — Vargottama Benefic Varga)"
                    mahaGraha?.isRetrograde == true -> "शक्तावस्था (Shakta — Empowered Chestabala)"
                    else -> "मुदितावस्था (Mudita — Constructive Dignity)"
                }
                BphsLiveChartApplication(
                    verdictSanskrit = "सक्रियमहादशा: ${maha?.lord ?: "—"} (भुक्तिः ${bhukti?.bhuktiLord ?: "—"}) • नवावस्था: $avasthaName।",
                    verdictHindi = "सारावली अध्याय ४०–४५ के अनुसार आपकी वर्तमान महादशा '${maha?.lord ?: "—"}' (अन्तर्दशा '${bhukti?.bhuktiLord ?: "—"}') में दशानाथ की नवावस्था '$avasthaName' है।",
                    verdictEnglish = "Per Saravali Ch. 40–45, your active ${maha?.lord ?: "—"} Mahadasha (${bhukti?.bhuktiLord ?: "—"} Antardasha) operates in $avasthaName."
                )
            }

            "SV_STRI_ASHTAKAVARGA" -> {
                val peakHouse = shastra.ashtakavarga.houseBindus.maxByOrNull { it.bindus }
                val seventhRasi = RasiInfo.fromNumber(((lagna.number + 5) % 12) + 1)
                BphsLiveChartApplication(
                    verdictSanskrit = "सप्तमभावः: ${seventhRasi.sanskritName} (${seventhRasi.lord}) • सर्वाष्टकवर्गशिखरम्: भाव ${peakHouse?.houseNumber ?: 11} (${peakHouse?.bindus ?: 33} बिन्दवः)।",
                    verdictHindi = "सारावली अध्याय ४६–४७ के अनुसार आपका सप्तम भाव '${seventhRasi.sanskritName}' (स्वामी ${seventhRasi.lord}) है तथा सर्वाष्टकवर्ग में सर्वोच्च बिंदु भाव ${peakHouse?.houseNumber ?: 11} (${peakHouse?.bindus ?: 33} बिंदु) में हैं।",
                    verdictEnglish = "Per Saravali Ch. 46–47, your 7th house is ${seventhRasi.sanskritName} (Lord ${seventhRasi.lord}) and your Sarvashtakavarga peaks in House ${peakHouse?.houseNumber ?: 11} (${peakHouse?.bindus ?: 33} bindus)."
                )
            }

            "SV_HORA_DREKKANA" -> {
                val sunDeg = sun?.degreeInSign ?: 15.0
                val isOddRasi = ((sun?.rasi?.number ?: lagna.number) % 2) == 1
                val sunHora = if ((isOddRasi && sunDeg < 15.0) || (!isOddRasi && sunDeg >= 15.0)) {
                    "सूर्यहोरा (Surya Hora — Self-Effort & Executive Power)"
                } else {
                    "चन्द्रहोरा (Chandra Hora — Graceful Fortune & Public Favor)"
                }
                val drekkanaIdx = when {
                    sunDeg < 10.0 -> "प्रथम द्रेष्काण (1st Drekkana, 0°–10°)"
                    sunDeg < 20.0 -> "द्वितीय द्रेष्काण (2nd Drekkana, 10°–20°)"
                    else -> "तृतीय द्रेष्काण (3rd Drekkana, 20°–30°)"
                }
                BphsLiveChartApplication(
                    verdictSanskrit = "होरा (D-2): $sunHora • द्रेष्काणः (D-3): $drekkanaIdx (लग्नम्: ${lagna.sanskritName} ${parsed.lagnaDegreeFormatted})।",
                    verdictHindi = "सारावली अध्याय ४८–४९ के अनुसार आपकी कुंडली में '$sunHora' तथा '$drekkanaIdx' सक्रिय है (लग्न अंश: ${parsed.lagnaDegreeFormatted})।",
                    verdictEnglish = "Per Saravali Ch. 48–49, your placement activates $sunHora and $drekkanaIdx (Lagna: ${lagna.sanskritName} ${parsed.lagnaDegreeFormatted})."
                )
            }

            "SV_NAVAMSA_VARGOTTAMA" -> {
                val vargottamas = parsed.grahas.filter { it.rasi.number == it.navamsaRasi.number }
                    .joinToString(", ") { "${it.name} (${it.rasi.sanskritName})" }
                    .ifBlank { "नवांशेशः ${moon?.navamsaRasi?.lord ?: lagna.lord} (${moon?.navamsaRasi?.sanskritName ?: lagna.sanskritName} D-9)" }
                BphsLiveChartApplication(
                    verdictSanskrit = "नवांशबलम् (D-9) एवं वर्गोत्तमाः: $vargottamas।",
                    verdictHindi = "सारावली अध्याय ५०–५१ के अनुसार आपकी कुंडली में वर्गोत्तम एवं नवांश (D-9) के प्रमुख बलवान बिंदु: $vargottamas।",
                    verdictEnglish = "Per Saravali Ch. 50–51 (108 Navamsa Padas), your key Vargottama and D-9 Navamsa placements are: $vargottamas."
                )
            }

            else -> {
                val btr = SpecialistPhaseOneEngine.computeBtrAnalysis(parsed, 0)
                BphsLiveChartApplication(
                    verdictSanskrit = "नष्टजातक-प्राणपदशोधनम्: प्राणपदः ${btr.pranapadaRasi.sanskritName} राशौ • षष्ट्यंशदेवता: ${btr.d60ShastiamshaDeity} ($shadbalaTopName $shadbalaTopRupas रूपाणि)।",
                    verdictHindi = "सारावली अध्याय ५२–५५ (निर्याण एवं नष्ट-जातक शोधन) के अनुसार आपका प्राणपद लग्न '${btr.pranapadaRasi.sanskritName}' में है तथा षष्ट्यंश (D-60) देवता '${btr.d60ShastiamshaDeity}' हैं।",
                    verdictEnglish = "Per Saravali Ch. 52–55 (Nashta-Jataka & Moksha), your rectified Pranapada aligns in ${btr.pranapadaRasi.sanskritName} with D-60 Deity ${btr.d60ShastiamshaDeity} (BTR Confidence: ${btr.currentAlignmentScore}%)."
                )
            }
        }
    }
}
