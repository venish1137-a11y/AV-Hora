package com.example.data.model

import com.example.data.local.JatakaParijataShlokaEntity

enum class JatakaParijataDomainFilter(
    val code: String,
    val title: String,
    val sanskritTitle: String
) {
    ALL("ALL", "All 18 Adhyayas", "सम्पूर्ण जातकपारिजातः (१–१८)"),
    RASI_GRAHA_BALA("RASI_GRAHA_BALA", "Rasi, Vargas & Bala (Ch. 1–3)", "राशि-दशवर्ग-ग्रहबलम्"),
    AYURDAYA_ARISHTA("AYURDAYA_ARISHTA", "Longevity & Arishta-Bhanga (Ch. 4–6)", "अरिष्टभङ्ग-आयुर्दाय-मारकाः"),
    ROYAL_RAJAYOGAS("ROYAL_RAJAYOGAS", "Royal & Parijata Yogas (Ch. 7)", "महाराजयोग-कल्पद्रुमयोगाः"),
    YUTI_NABHASA_CHANDRA("YUTI_NABHASA_CHANDRA", "Conjunctions, Nabhasa & Lunar (Ch. 8–10)", "द्विग्रह-नाभस-चन्द्रयोगाः"),
    BHAVA_1_TO_8("BHAVA_1_TO_8", "Houses 1 to 8 Deep Analysis (Ch. 11–13)", "तन्यादि-अष्टमभाव-विचारः"),
    BHAVA_9_TO_12("BHAVA_9_TO_12", "Houses 9 to 12, Dharma & Karma (Ch. 14–15)", "भाग्य-कर्म-लाभ-मोक्षभावाः"),
    KALACHAKRA_DASHA("KALACHAKRA_DASHA", "Kalachakra, Vimshottari & SAV (Ch. 16–18)", "कालचक्र-विंशोत्तरी-अष्टकवर्गाः")
}

object JatakaParijataCanonicalCorpus {

    fun getSeedVerses(): List<JatakaParijataShlokaEntity> = listOf(
        // =====================================================================
        // 1. ADHYAYA 1: RASI-SHILA-ADHYAYA (RASI NATURE & PARIJATADI VARGAS)
        // =====================================================================
        JatakaParijataShlokaEntity(
            id = 1L,
            skandhaCode = "RASI_BALA_AYURDAYA",
            chapterNumber = 1,
            verseReference = "Adhyaya 1 • Shlokas 1.1–62 (Rasi-Shila-Adhyaya)",
            domainCategory = "RASI_GRAHA_BALA",
            titleSanskrit = "अध्यायः १: राशिशिलाध्यायः (कालाङ्ग-राशिस्वरूप-पारिजातादि-दशवर्गसंज्ञा)",
            titleHindi = "अध्याय १: राशिशिलाध्याय — कालपुरुष के अंग, १२ राशियों का स्वरूप एवं पारिजातादि दशवर्ग बल",
            titleEnglish = "Chapter 1: Rasi-Shila — Kalapurusha Limbs, 12 Rasi Natures & Parijata-adi Dashavarga Dignities",
            shlokaSanskrit = """
                सूर्यादिग्रहसङ्घैर्ये सेविताः कमलासनाः ।
                अगस्त्यप्रमुखाः प्राज्ञास्तान्नत्वा वच्मि जातकम् ॥ १.१ ॥
                गर्गपराशरप्रमुखैर्यदुक्तं होराशास्त्रं सुविस्तृतम् ।
                तत्सारं सङ्गृहीत्वा वैद्यनाथो वदत्यदः ॥ १.२ ॥
                पारिजातमुत्तमं च गोपुरं सिंहासनम् ।
                पारावतं देवलोकं ब्रह्मलोकमतः परम् ॥ १.५८ ॥
                IAST: sūryādigrahasaṅghairye sevitāḥ kamalāsanāḥ |
                agastyapramukhāḥ prājñāstānnatvā vacmi jātakam || 1.1 ||
                pārijātamuttamaṃ ca gopuraṃ siṃhāsanam |
                pārāvataṃ devalokaṃ brahmalokamataḥ param || 1.58 ||
            """.trimIndent(),
            arthHindi = """
                हिन्दी अनुवाद एवं भावार्थ (आचार्य वैद्यनाथ दीक्षित कृत जातकपारिजात, अध्याय १):
                १. मंगलाचरण एवं ग्रन्थ का उद्देश्य (१.१–२): आचार्य वैद्यनाथ दीक्षित सूर्यनारायण, ब्रह्मा तथा महर्षि अगस्त्य को प्रणाम कर कहते हैं कि महर्षि गर्ग, पाराशर, वराहमिहिर और कल्याणवर्मा के विस्तृत होराशास्त्र का अमृत-सार एकत्र कर मैं इस 'जातकपारिजात' (देववृक्ष पारिजात के समान फलप्रद ग्रन्थ) की रचना करता हूँ।
                २. पारिजातादि दशवर्ग बल (१.५८): जब कोई ग्रह दशवर्ग (राशि D-1, होरा D-2, द्रेष्काण D-3, सप्तमांश D-7, नवांश D-9, दशमांश D-10, द्वादशांश D-12, षोडशांश D-16, त्रिंशांश D-30, षष्ट्यंश D-60) में २ से १० बार स्व/उच्च/मूलत्रिकोण में होता है, तो क्रमशः पारिजात (२), उत्तम (३), गोपुर (४), सिंहासन (५), पारावत (६), देवलोक (७), ब्रह्मलोक (८), ऐरावत (९) और श्रीधाम (१०) संज्ञा पाकर सर्वोच्च राजयोग प्रदान करता है।
            """.trimIndent(),
            meaningEnglish = """
                English Translation & Classical Commentary (Jataka Parijata of Acharya Vaidyanatha Dikshita, Adhyaya 1):
                1. Invocation & Purpose (1.1–2): Bowing to the Sun-god, Brahma, and Sage Agastya, Acharya Vaidyanatha Dikshita distills the vast ocean of Garga, Parashara, Varahamihira, and Kalyanavarma into *Jataka Parijata*—the wish-fulfilling celestial Parijata tree of natal astrology.
                2. Parijata-adi Dashavarga Dignities (1.58): Establishes the 12 Rasis (Shirshodaya/Prishthodaya/Ubhayodaya) and the famous Dashavarga dignity ladder: a planet occupying its own, exaltation, or Moolatrikona sign in 2 to 10 divisional charts attains *Parijata* (2), *Uttama* (3), *Gopura* (4), *Simhasana* (5), *Paravata* (6), *Devaloka* (7), *Brahmaloka* (8), *Airavata* (9), and *Sridhama* (10) status.
            """.trimIndent(),
            chartRuleKey = "JP_RASI_PARIJATADI_VARGA"
        ),

        // =====================================================================
        // 2. ADHYAYA 2: GRAHA-SWARUPA-BALA-ADHYAYA (SHADBALA, RASHMIS & UPAGRAHAS)
        // =====================================================================
        JatakaParijataShlokaEntity(
            id = 2L,
            skandhaCode = "RASI_BALA_AYURDAYA",
            chapterNumber = 2,
            verseReference = "Adhyaya 2 • Shlokas 2.1–88 (Graha-Swarupa-Bala-Adhyaya)",
            domainCategory = "RASI_GRAHA_BALA",
            titleSanskrit = "अध्यायः २: ग्रहस्वरूपबलाध्यायः (नवग्रह-मान्द्याद्युपग्रह-षड्बल-रश्मिजालम्)",
            titleHindi = "अध्याय २: ग्रहस्वरूपबलाध्याय — नवग्रह स्वरूप, मान्दि/गुलिक उपग्रह, षड्बल, रश्मि एवं दशावस्था",
            titleEnglish = "Chapter 2: Graha-Swarupa-Bala — Planetary Natures, Mandi/Gulika Upagrahas, Shadbala, Rays & 10 Avasthas",
            shlokaSanskrit = """
                आत्मा रवौ शशिनि चेतो बलन्तु भौमे
                वाणी बुधस्य कमलासनमन्त्रिणो धीः ।
                कामो भृगौ रविजनेस्तुःखं क्रमेण
                राज्ञां फलं शुभकराः प्रदिशन्ति वीर्यात् ॥ २.३ ॥
                स्थानं दिग्बलचेष्टाकालदृग्वैसर्गिकं बलम् ।
                षड्बलं समवेतं चेद्ग्रहाः कुर्वन्ति मङ्गलम् ॥ २.४५ ॥
                IAST: ātmā ravau śaśini ceto balantu bhaume
                vāṇī budhasya kamalāsanamantriṇo dhīḥ |
                kāmo bhṛgau ravijanestu duḥkhaṃ krameṇa
                rājñāṃ phalaṃ śubhakarāḥ pradiśanti vīryāt || 2.3 ||
            """.trimIndent(),
            arthHindi = """
                हिन्दी अनुवाद एवं भावार्थ (जातकपारिजात, अध्याय २ — ग्रहस्वरूप एवं षड्बल):
                १. कालपुरुष के प्राण एवं कारकत्व (२.३): सूर्य आत्मा है, चन्द्रमा मन है, मंगल सत्व/पराक्रम है, बुध वाणी है, बृहस्पति ज्ञान व प्रज्ञा है, शुक्र काम/भोग-ऐश्वर्य है और शनि दुःख/संयम का कारक है। ये ग्रह जब षड्बल (स्थान, दिग्बल, काल, चेष्टा, नैसर्गिक एवं दृग्बल) से युक्त होते हैं, तब राजकीय सुख और कल्याण देते हैं।
                २. उपग्रह एवं ग्रह-रश्मियाँ (२.१२–८०): मान्दि (गुलिक), यमघण्टक, अर्धप्रहर, काल, परिधि और धूम आदि उपग्रहों का गणित, ग्रहों की रश्मि-संख्या (सूर्य १०, चन्द्र ९, मंगल ५, बुध ५, गुरु ९, शुक्र ७, शनि ५) तथा दीप्त-स्वस्थ-मुदित-शांत आदि १० अवस्थाओं का विस्तृत निरूपण है।
            """.trimIndent(),
            meaningEnglish = """
                English Translation & Classical Commentary (Jataka Parijata, Adhyaya 2 — Planetary Strength & Upagrahas):
                1. Soul & Significations of the Grahas (2.3): The Sun is the Soul (*Atma*), Moon the Mind (*Chetas*), Mars Executive Strength (*Bala*), Mercury Speech (*Vani*), Jupiter Wisdom (*Dhi*), Venus Desire/Refinement (*Kama*), and Saturn Stoic Endurance (*Duhkha*). Fortified in Six-Fold Strength (*Shadbala*), they confer royal felicity.
                2. Upagrahas, Planetary Rays (Rashmis) & 10 Avasthas (2.12–80): Details the mathematical longitudes of Mandi/Gulika, Yamaghantaka, Ardhaprahara, and Dhooma; the Planetary Ray (*Rashmi*) counts; and the 10 Avasthas (*Swastha, Deepta, Mudita, Shanta, Shakta, Prapidita, Dina, Khala, Vikala, Bhita*).
            """.trimIndent(),
            chartRuleKey = "JP_GRAHA_SHADBALA_UPAGRAHA"
        ),

        // =====================================================================
        // 3. ADHYAYA 3: VIYONI-JANMA & ADHANA-ADHYAYA (CONCEPTION & BIRTH)
        // =====================================================================
        JatakaParijataShlokaEntity(
            id = 3L,
            skandhaCode = "RASI_BALA_AYURDAYA",
            chapterNumber = 3,
            verseReference = "Adhyaya 3 • Shlokas 3.1–78 (Viyoni-Adhana-Janma-Adhyaya)",
            domainCategory = "RASI_GRAHA_BALA",
            titleSanskrit = "अध्यायः ३: वियोनिजन्माधानाध्यायः (निषेकलग्न-गर्भमासनाथ-जन्मकालनिर्णयः)",
            titleHindi = "अध्याय ३: आधान (निषेक) लग्न, गर्भ के १० मासों के स्वामी ग्रह एवं उत्तम जन्म के लक्षण",
            titleEnglish = "Chapter 3: Adhana & Birth — Conception Horoscopy, 10 Gestational Month Lords & Noble Birth Indicators",
            shlokaSanskrit = """
                सितकुजगुरुसूर्यचन्द्रशनैश्चरबुधाश्च निषेकपाः ।
                लग्नपतिरंशुमाली चन्द्रश्च क्रमान्मासपाः स्मृताः ॥ ३.२४ ॥
                केन्द्रत्रिकोणगे जीवे लग्नेशे बलसंयुते ।
                दीप्तग्रहेण संदृष्टे जायते कुलदीपकः ॥ ३.५६ ॥
                IAST: sitakujagurusūryacandraśanaiścarabudhāśca niṣekapāḥ |
                lagnapatiraṃśumālī candraśca kramānmāsapāḥ smṛtāḥ || 3.24 ||
                kendratrikoṇage jīve lagneśe balasaṃyute |
                dīptagraheṇa saṃdṛṣṭe jāyate kuladīpakaḥ || 3.56 ||
            """.trimIndent(),
            arthHindi = """
                हिन्दी अनुवाद एवं भावार्थ (जातकपारिजात, अध्याय ३ — आधान एवं जन्म विज्ञान):
                १. गर्भ के १० मासों के अधिपति (३.२४): निषेक (गर्भाधान) से जन्म तक १० चंद्र-मासों के स्वामी क्रमशः १. शुक्र, २. मंगल, ३. गुरु, ४. सूर्य, ५. चन्द्रमा, ६. शनि, ७. बुध, ८. आधान-लग्नेश, ९. सूर्य और १०. चन्द्रमा होते हैं। जिस मास का स्वामी बली होता है, उस मास में गर्भस्थ शिशु का विशेष विकास होता है।
                २. कुलदीपक जन्म योग (३.५६): जब बृहस्पति केंद्र या त्रिकोण में हो, लग्नेश पूर्ण बलवान हो और उच्च/दीप्त ग्रह की दृष्टि लग्न पर हो, तो जातक अपने कुल और समाज को आलोकित करने वाला 'कुलदीपक' होता है।
            """.trimIndent(),
            meaningEnglish = """
                English Translation & Classical Commentary (Jataka Parijata, Adhyaya 3 — Conception & Natal Elevation):
                1. The 10 Gestational Month Lords (3.24): From conception (*Adhana*) to delivery, the 10 lunar months are ruled sequentially by: (1) Venus, (2) Mars, (3) Jupiter, (4) Sun, (5) Moon, (6) Saturn, (7) Mercury, (8) Adhana-Lagna Lord, (9) Sun, and (10) Moon.
                2. Kuladipaka (Torchbearer of the Lineage) Yoga (3.56): When Jupiter occupies a Kendra or Trikona, the Ascendant Lord is strong, and a blazing (*Deepta*) planet aspects the Lagna, the native becomes a distinguished luminary of their family and society.
            """.trimIndent(),
            chartRuleKey = "JP_ADHANA_KULADIPAKA"
        ),

        // =====================================================================
        // 4. ADHYAYA 4: BALARISHTA & ARISHTA-BHANGA-ADHYAYA
        // =====================================================================
        JatakaParijataShlokaEntity(
            id = 4L,
            skandhaCode = "RASI_BALA_AYURDAYA",
            chapterNumber = 4,
            verseReference = "Adhyaya 4 • Shlokas 4.1–105 (Balarishta & Arishta-Bhanga-Adhyaya)",
            domainCategory = "AYURDAYA_ARISHTA",
            titleSanskrit = "अध्यायः ४: बालारिष्ट-अरिष्टभङ्गाध्यायः (रक्षाकवच-योगाः)",
            titleHindi = "अध्याय ४: बालारिष्ट एवं महा-अरिष्टभंग योग (गुरु-शुक्र-चन्द्र-राहु रक्षा कवच)",
            titleEnglish = "Chapter 4: Balarishta & Supreme Arishta-Bhanga (Planetary Vitality & Protection Shields)",
            shlokaSanskrit = """
                वाचस्पतिर्वा भृगुनन्दनो वा केन्द्रेऽथवा कोणे बलान्वितश्चेत् ।
                पूर्णो विधुः सौम्यनिरीक्षितो वा निहन्ति सद्यो निखिलारिष्टम् ॥ ४.६८ ॥
                षष्ठे तृतीये दशमे च लाभे राहुः स्थितः सौम्यनिरीक्षितश्चेत् ।
                करोति सद्यः शिशुरक्षणं हि वल्मीकवद्वृद्धिमथायुरग्र्यम् ॥ ४.७४ ॥
                IAST: vācaspatirvā bhṛgunandano vā kendre'thavā koṇe balānvitaścet |
                pūrṇo vidhuḥ saumyanirīkṣito vā nihanti sadyo nikhilāriṣṭam || 4.68 ||
                ṣaṣṭhe tṛtīye daśame ca lābhe rāhuḥ sthitaḥ saumyanirīkṣitaścet |
                karoti sadyaḥ śiśurakṣaṇaṃ hi valmīkavadvṛddhimathāyuragryam || 4.74 ||
            """.trimIndent(),
            arthHindi = """
                हिन्दी अनुवाद एवं भावार्थ (जातकपारिजात, अध्याय ४ — अरिष्टभंग रक्षा सूत्र):
                १. गुरु-शुक्र-चन्द्र रक्षा कवच (४.६८): यदि देवगुरु बृहस्पति अथवा दैत्यगुरु शुक्र बलवान होकर केंद्र (१, ४, ७, १०) या त्रिकोण (५, ९) में स्थित हों, अथवा पूर्ण चन्द्रमा शुभ ग्रहों से दृष्ट हो, तो वे समस्त अरिष्टों और संकटों का तत्क्षण नाश कर देते हैं।
                २. उपचय राहु रक्षा सूत्र (४.७४): यदि राहु ३रे, ६ठे, १०वें या ११वें (उपचय) भाव में स्थित होकर शुभ ग्रहों से दृष्ट हो, तो वह तत्काल रक्षा कर जातक को दीर्घायु और उत्तरोत्तर बढ़ती हुई समृद्धि प्रदान करता है।
            """.trimIndent(),
            meaningEnglish = """
                English Translation & Classical Commentary (Jataka Parijata, Adhyaya 4 — Arishta-Bhanga Shields):
                1. Jupiter, Venus & Waxing Moon Shield (4.68): If a strong Jupiter or Venus occupies a Kendra (1, 4, 7, 10) or Trikona (5, 9), or if a bright waxing Moon is aspected by benefics, all early and life-threatening afflictions are neutralized immediately.
                2. Upachaya Rahu Protection Rule (4.74): If Rahu is placed in the 3rd, 6th, 10th, or 11th house and receives the aspect of a benefic planet, it acts as a powerful protective shield granting robust longevity and progressive prosperity.
            """.trimIndent(),
            chartRuleKey = "JP_ARISHTA_BHANGA"
        ),

        // =====================================================================
        // 5. ADHYAYA 5: AYURDAYA-ADHYAYA (LONGEVITY SYSTEMS & 3-PAIRS RULE)
        // =====================================================================
        JatakaParijataShlokaEntity(
            id = 5L,
            skandhaCode = "RASI_BALA_AYURDAYA",
            chapterNumber = 5,
            verseReference = "Adhyaya 5 • Shlokas 5.1–124 (Ayurdaya-Adhyaya)",
            domainCategory = "AYURDAYA_ARISHTA",
            titleSanskrit = "अध्यायः ५: आयुर्दायाध्यायः (पिण्डायु-निसर्गायु-अंशायु-त्रियुग्म-आयुर्निर्णयः)",
            titleHindi = "अध्याय ५: आयुर्दाय प्रकरण — पिंडायु, निसर्गायु, अंशायु एवं त्रि-युग्म से अल्पायु/मध्यायु/पूर्णायु निर्णय",
            titleEnglish = "Chapter 5: Ayurdaya — Longevity via Pindayu, Nisargayu, Amsayu & the Three-Pairs Doctrine",
            shlokaSanskrit = """
                लग्नाष्टमेशौ शशिसूर्यपुत्रौ लग्नेन्दुहोरे इति युग्मकाणि ।
                चरादिराशिस्थितिभेदतस्तु स्वल्पायुरादिं प्रवदन्ति तज्ज्ञाः ॥ ५.५५ ॥
                केन्द्रे त्रिकोणे च शुभग्रहाः स्युः पापास्त्रिषडायगताश्च सर्वे ।
                अष्टेशलग्नेशबलेन युक्ते पूर्णायुरेतत्कथितं मुनीन्द्रैः ॥ ५.६२ ॥
                IAST: lagnāṣṭameśau śaśisūryaputrau lagnenduhore iti yugmakāṇi |
                carādirāśisthitibhedatastu svalpāyurādiṃ pravadanti tajjñāḥ || 5.55 ||
                kendre trikoṇe ca śubhagrahāḥ syuḥ pāpāstriṣaḍāyagatāśca sarve |
                aṣṭeśalagneśabalena yukte pūrṇāyuretatkathitaṃ munīndraiḥ || 5.62 ||
            """.trimIndent(),
            arthHindi = """
                हिन्दी अनुवाद एवं भावार्थ (जातकपारिजात, अध्याय ५ — आयुर्दाय निर्णय):
                आचार्य वैद्यनाथ दीक्षित ने आयु-गणित की ४ प्रणालियों (पिंडायु, निसर्गायु, अंशायु और जीवशर्मा मत) के साथ प्रसिद्ध 'त्रि-युग्म' (Three-Pairs) नियम स्पष्ट किया है:
                १. त्रि-युग्म आयु सूत्र (५.५५): (क) लग्नेश व अष्टमेश, (ख) चन्द्रमा व शनि, तथा (ग) लग्न व होरा-लग्न — इन ३ युग्मों के चर, स्थिर या द्विस्वभाव राशियों में होने से पूर्णायु (७०–१००+ वर्ष), मध्यायु (३२–७० वर्ष) एवं अल्पायु का सूक्ष्म निर्णय होता है।
                २. पूर्णायु योग (५.६२): जब शुभ ग्रह केंद्र-त्रिकोण में हों, पाप ग्रह ३, ६, ११वें भाव में हों तथा लग्नेश और अष्टमेश बली हों, तो जातक शतायु/पूर्णायु होता है।
            """.trimIndent(),
            meaningEnglish = """
                English Translation & Classical Commentary (Jataka Parijata, Adhyaya 5 — Longevity & The Three-Pairs Rule):
                Vaidyanatha Dikshita synthesizes mathematical longevity (*Pindayu, Nisargayu, Amsayu, Jeeva-Sarma*) with the classical **Three-Pairs (*Tri-Yugma*) Longevity Rule** (5.55):
                1. The Three Pairs: (a) Lagna Lord & 8th Lord, (b) Moon & Saturn, and (c) Lagna & Hora Lagna. Based on their placement in Movable (*Chara*), Fixed (*Sthira*), or Dual (*Dwiswabhava*) signs, the chart is classified into *Purnayu* (Full life, 70–100+ yrs), *Madhyayu* (Middle life, 32–70 yrs), or *Alpayu* (with Kakshya-Vriddhi upgrades when Jupiter/Lagna Lord is strong).
                2. Purnayu Confirmation (5.62): Benefics in Kendras/Trikonas, malefics in 3, 6, 11, and fortified 1st and 8th lords guarantee long, healthy life.
            """.trimIndent(),
            chartRuleKey = "JP_AYURDAYA_TRIYUGMA"
        ),

        // =====================================================================
        // 6. ADHYAYA 6: ROGA, MARAKA & NIRYANA-ADHYAYA
        // =====================================================================
        JatakaParijataShlokaEntity(
            id = 6L,
            skandhaCode = "RASI_BALA_AYURDAYA",
            chapterNumber = 6,
            verseReference = "Adhyaya 6 • Shlokas 6.1–102 (Roga-Maraka-Niryana-Adhyaya)",
            domainCategory = "AYURDAYA_ARISHTA",
            titleSanskrit = "अध्यायः ६: रोग-मारक-निर्याणाध्यायः (वात-पित्त-कफ-निदानं मारकस्थाननिर्णयश्च)",
            titleHindi = "अध्याय ६: आयुर्वेदिक त्रिदोष रोग निदान, द्वितीय-सप्तम मारक विचार एवं ऊर्ध्वगति/मोक्ष",
            titleEnglish = "Chapter 6: Ayurvedic Tridosha Medical Astrology, 2nd/7th Maraka Rules & Spiritual Departure",
            shlokaSanskrit = """
                पित्तं दिवाकरकुजौ कफवातचन्द्रौ
                वातात्मकौ रविसुतश्च फणीन्द्रकेतू ।
                विद्यात्त्रिदोषममरेज्यसितौ च सौम्यः
                षष्ठाष्टमस्थितिवशाद्गदमादिशेच्च ॥ ६.७ ॥
                आयुःस्थानं तुरीयार्धं व्ययधीधर्मसप्तमम् ।
                द्वितीयं मारकस्थानं सप्तमं च विशेषतः ॥ ६.४८ ॥
                IAST: pittaṃ divākarakujau kaphavātacandrau
                vātātmakau ravisutaśca phaṇīndraketū |
                vidyāttridoṣamamarejyasitau ca saumyaḥ
                ṣaṣṭhāṣṭamasthitivaśādgadamādiśecca || 6.7 ||
            """.trimIndent(),
            arthHindi = """
                हिन्दी अनुवाद एवं भावार्थ (जातकपारिजात, अध्याय ६ — त्रिदोष चिकित्सा ज्योतिष एवं मारक निर्णय):
                १. त्रिदोष प्रकृति (६.७): सूर्य और मंगल 'पित्त' प्रधान हैं, चन्द्रमा और शुक्र 'कफ-वात' प्रधान हैं, शनि और राहु-केतु 'वात' प्रधान हैं, बृहस्पति 'कफ' प्रधान है तथा बुध 'त्रिदोष' (वात-पित्त-कफ) कारक है। ६ठे और ८वें भाव में स्थित या दृष्ट ग्रहों से शरीर के दोष और आरोग्य का निदान किया जाता है।
                २. मारक एवं आयु-रक्षक स्थान (६.४८): ८वाँ और ३रा भाव आयु-स्थान हैं, जबकि उनसे १२वें होने के कारण ७वाँ और २रा भाव 'मारक' (स्वास्थ्य-संवेदनशील) स्थान कहलाते हैं। बृहस्पति या शुभ ग्रह १२वें भाव में हों तो जातक को उत्तम लोक और मोक्ष प्राप्त होता है।
            """.trimIndent(),
            meaningEnglish = """
                English Translation & Classical Commentary (Jataka Parijata, Adhyaya 6 — Medical Astrology & Maraka):
                1. Ayurvedic Tridosha Mapping (6.7): Sun and Mars govern *Pitta* (fire/bile); Moon and Venus govern *Kapha-Vata* (water/phlegm); Saturn and Nodes govern *Vata* (wind/nerves); Jupiter governs *Kapha*; and Mercury governs balanced *Tridosha*. Placements in the 6th and 8th houses diagnose constitutional vulnerabilities.
                2. Longevity vs. Maraka Houses (6.48): The 8th and 3rd houses are the seats of longevity (*Ayus-sthana*); hence the 12th from them—the 7th and 2nd houses—act as health-sensitive *Maraka* houses during their sub-periods.
            """.trimIndent(),
            chartRuleKey = "JP_ROGA_MARAKA"
        ),

        // =====================================================================
        // 7. ADHYAYA 7 (PART I): RAJAYOGA-ADHYAYA I (SOVEREIGN & PARIJATA YOGAS)
        // =====================================================================
        JatakaParijataShlokaEntity(
            id = 7L,
            skandhaCode = "RAJAYOGA_NABHASA_CHANDRA",
            chapterNumber = 7,
            verseReference = "Adhyaya 7 (Part I) • Shlokas 7.1–95 (Rajayoga-Adhyaya I)",
            domainCategory = "ROYAL_RAJAYOGAS",
            titleSanskrit = "अध्यायः ७ (पूर्वार्धः): राजयोगाध्यायः — कल्पद्रुम(पारिजात)-लक्ष्मी-काहल-पर्वत-शङ्ख-भेरीयोगाः",
            titleHindi = "अध्याय ७ (भाग १): राजयोगाध्याय — कल्पद्रुम (पारिजात), लक्ष्मी, काहल, पर्वत, शंख, भेरी एवं श्रीनाथ राजयोग",
            titleEnglish = "Chapter 7 (Part I): Royal Yogas — Kalpadruma (Parijata), Lakshmi, Kahala, Parvata, Sankha & Bheri Yogas",
            shlokaSanskrit = """
                लग्नेशस्य गृहेशितुर्यदधिपस्तद्राशिनाथो यदि
                स्वोच्चे वा स्वगृहेऽथवा बल्युतः केन्द्रे त्रिकोणे स्थितः ।
                कल्पद्रुम इतीरितः स हि नृपो विद्याविनोदान्वितः
                पर्यायेण च पारिजात उदितो धर्मैकतानात्मकः ॥ ७.१३८ ॥
                धर्मेन्दुकोणपतयो यदि केन्द्रसंस्थाः
                लक्ष्मीकटाक्षपरिपूर्णतनुः स राजा ॥ ७.६१ ॥
                IAST: lagneśasya gṛheśituryadadhipastadrāśinātho yadi
                svocce vā svagṛhe'thavā balayutaḥ kendre trikoṇe sthitaḥ |
                kalpadruma itīritaḥ sa hi nṛpo vidyāvinodānvitaḥ
                paryāyeṇa ca pārijāta udito dharmaikatānātmakaḥ || 7.138 ||
            """.trimIndent(),
            arthHindi = """
                हिन्दी अनुवाद एवं भावार्थ (जातकपारिजात, अध्याय ७ भाग १ — कल्पद्रुम/पारिजात एवं विशिष्ट राजयोग):
                ग्रन्थ के नाम 'जातकपारिजात' का आधार यही प्रसिद्ध 'पारिजात (कल्पद्रुम) राजयोग' है:
                १. पारिजात (कल्पद्रुम) राजयोग (७.१३८): लग्नेश जिस राशि में हो उसका स्वामी (Dispositor), और वह स्वामी जिस राशि या नवांश में हो उसका स्वामी — यदि ये केंद्र या त्रिकोण में स्वराशि या उच्च राशि में स्थित हों, तो 'पारिजात (कल्पद्रुम) योग' बनता है। ऐसा जातक राजा के समान ऐश्वर्यशाली, विद्वान, धर्मनिष्ठ और कीर्तिमान होता है।
                २. लक्ष्मी, शंख, भेरी एवं पर्वत योग: ९वें भाव का स्वामी और शुक्र केंद्र/त्रिकोण में स्व/उच्च राशि में हों तो 'लक्ष्मी योग'; ५वें व ६ठे या लग्नेश-षष्ठेश के विशेष केंद्र संबंध से शंख, भेरी, काहल एवं पर्वत राजयोग बनते हैं।
            """.trimIndent(),
            meaningEnglish = """
                English Translation & Classical Commentary (Jataka Parijata, Adhyaya 7 Part I — Parijata & Royal Yogas):
                The very title of Vaidyanatha's treatise celebrates the **Parijata (Kalpadruma) Yoga** expounded in Chapter 7:
                1. Parijata / Kalpadruma Yoga (7.138): Trace (a) the Lagna Lord, (b) its Rasi dispositor, (c) that dispositor's Rasi dispositor, and (d) its Navamsa dispositor. If these dispositors occupy Kendras (1, 4, 7, 10) or Trikonas (5, 9) in own or exaltation signs, **Parijata (Kalpadruma) Yoga** is formed—producing a ruler or leader devoted to Dharma, learning, and prosperity.
                2. Lakshmi, Sankha, Bheri, Kahala & Parvata Yogas: When the 9th lord and Venus are strong in Kendras/Trikonas, **Lakshmi Yoga** bestows immense fortune; **Sankha** (5th & 6th lords in mutual Kendras with strong Lagna lord) and **Bheri** (planets in 1, 2, 7, 12 with strong 9th lord) confer royal authority and long life.
            """.trimIndent(),
            chartRuleKey = "JP_PARIJATA_ROYAL_YOGAS"
        ),

        // =====================================================================
        // 8. ADHYAYA 7 (PART II): PANCHA-MAHAPURUSHA, NEECHA-BHANGA & VIPARITA RAJA YOGAS
        // =====================================================================
        JatakaParijataShlokaEntity(
            id = 8L,
            skandhaCode = "RAJAYOGA_NABHASA_CHANDRA",
            chapterNumber = 7,
            verseReference = "Adhyaya 7 (Part II) • Shlokas 7.96–182 (Rajayoga-Adhyaya II)",
            domainCategory = "ROYAL_RAJAYOGAS",
            titleSanskrit = "अध्यायः ७ (उत्तरार्धः): पञ्चमहापुरुष-नीचभङ्ग-धर्मकर्माधिपति-विपरीतराजयोगाः",
            titleHindi = "अध्याय ७ (भाग २): पंचमहापुरुष योग, नीचभंग राजयोग, धर्म-कर्माधिपति एवं विपरीत राजयोग",
            titleEnglish = "Chapter 7 (Part II): Pancha-Mahapurusha, Neecha-Bhanga, Dharma-Karmadhipati & Viparita Raja Yogas",
            shlokaSanskrit = """
                नीचे स्थितस्तदधिपोच्चगतेश्वरो वा
                चन्द्रात्कण्टकगतो यदि राज्यदः स्यात् ।
                धर्मेण कर्मपतिना सहितेक्षितो वा
                राजा भवेद्भुवनविश्रुतकीर्तिशाली ॥ ७.११२, ७.१२५ ॥
                IAST: nīce sthitastadadhipoccagateśvaro vā
                candrātkaṇṭakagato yadi rājyadaḥ syāt |
                dharmeṇa karmapatinā sahitekṣito vā
                rājā bhavedbhuvanaviśrutakīrtiśālī || 7.112, 7.125 ||
            """.trimIndent(),
            arthHindi = """
                हिन्दी अनुवाद एवं भावार्थ (जातकपारिजात, अध्याय ७ भाग २ — नीचभंग एवं धर्म-कर्माधिपति राजयोग):
                १. नीचभंग राजयोग (७.११२): यदि कोई ग्रह नीच राशि में हो, किंतु उस राशि का स्वामी अथवा उस राशि में उच्च होने वाला ग्रह चंद्रमा या लग्न से केंद्र (कण्टक) में स्थित हो, तो नीचत्व भंग होकर प्रबल 'नीचभंग राजयोग' बनता है जो संघर्ष के बाद असाधारण उत्थान देता है।
                २. धर्म-कर्माधिपति एवं पंचमहापुरुष योग (७.१२५): नवमेश (धर्म) और दशमेश (कर्म) की युति, दृष्टि या परिवर्तन जातक को विश्व-विख्यात कीर्ति और उच्च नेतृत्व प्रदान करता है। साथ ही केंद्रस्थ मंगल, बुध, गुरु, शुक्र और शनि से रुचक, भद्र, हंस, मालव्य एवं शश महापुरुष योग बनते हैं।
            """.trimIndent(),
            meaningEnglish = """
                English Translation & Classical Commentary (Jataka Parijata, Adhyaya 7 Part II — Neecha-Bhanga & Dharma-Karma):
                1. Neecha-Bhanga Raja Yoga (7.112): When a debilitated planet's sign-lord, or the planet that becomes exalted in that sign, is positioned in a Kendra (*Kantaka*) from the Lagna or Moon, debilitation is canceled and transformed into a potent **Neecha-Bhanga Raja Yoga**.
                2. Dharma-Karmadhipati & Pancha-Mahapurusha Yogas (7.125): Conjunction, mutual aspect, or exchange between the 9th lord (*Dharma*) and 10th lord (*Karma*), alongside *Ruchaka, Bhadra, Hamsa, Malavya, and Sasa* Mahapurusha Yogas, elevates the native to world-renowned leadership.
            """.trimIndent(),
            chartRuleKey = "JP_NEECHABHANGA_DHARMAKARMA"
        ),

        // =====================================================================
        // 9. ADHYAYA 8: DWIGRAHA-ADI-YOGA-ADHYAYA (2 TO 6-PLANET CONJUNCTIONS)
        // =====================================================================
        JatakaParijataShlokaEntity(
            id = 9L,
            skandhaCode = "RAJAYOGA_NABHASA_CHANDRA",
            chapterNumber = 8,
            verseReference = "Adhyaya 8 • Shlokas 8.1–118 (Dwigraha-Adi-Yoga-Adhyaya)",
            domainCategory = "YUTI_NABHASA_CHANDRA",
            titleSanskrit = "अध्यायः ८: द्विग्रहादि-संसर्गयोगाध्यायः (द्वि-त्रि-चतुः-पञ्च-षड्ग्रहयुतिः)",
            titleHindi = "अध्याय ८: द्विग्रहादि योग प्रकरण — २, ३, ४, ५ एवं ६ ग्रहों के संयोग तथा भाव-अनुसार फल",
            titleEnglish = "Chapter 8: Dwigraha-Adi Yogas — Conjunctions of 2, 3, 4, 5 & 6 Planets Modified by House Placement",
            shlokaSanskrit = """
                रविचन्द्रयुतौ सुयन्त्रवित् रविसौम्यौ निपुणो यशोयुतः ।
                शशिजीवयुतौ दृढव्रतो बुधशुक्रौ सुभगो धनाधिपः ॥ ८.४–१० ॥
                चत्वारः सहिता ग्रहा यदि शुभक्षेत्रे नृपः पण्डितः ।
                पञ्चैकत्र गताः प्रभावसहिताः कुर्वन्ति पृथ्वीपतिम् ॥ ८.८४, ८.९८ ॥
                IAST: ravicandrayutau suyantravit ravisaumyau nipuṇo yaśoyutaḥ |
                śaśijīvayutau dṛḍhavrato budhaśukrau subhago dhanādhipaḥ || 8.4–10 ||
                catvāraḥ sahitā grahā yadi śubhakṣetre nṛpaḥ paṇḍitaḥ |
                pañcaikatra gatāḥ prabhāvasahitāḥ kurvanti pṛthvīpatim || 8.84, 8.98 ||
            """.trimIndent(),
            arthHindi = """
                हिन्दी अनुवाद एवं भावार्थ (जातकपारिजात, अध्याय ८ — द्विग्रहादि संसर्ग योग):
                वैद्यनाथ दीक्षित ने २ से ६ ग्रहों की युतियों का केवल सामान्य फल ही नहीं, अपितु वे युतियाँ लग्न, चतुर्थ, सप्तम, दशम या नवम भाव में होने पर क्या विशेष राजयोग बनाती हैं, इसका भी निरूपण किया है:
                • सूर्य+बुध (बुधादित्य), चन्द्र+गुरु (गजकेसरी), बुध+शुक्र (लक्ष्मी-नारायण), गुरु+शुक्र एवं मंगल+गुरु जब केंद्र या त्रिकोण में युत हों, तो जातक परम विद्वान, वाग्मी और कोषाध्यक्ष/राजा के समान धनी होता है।
                • ४ या ५ ग्रहों की शुभ राशि/भाव में युति जातक को प्रभावशाली नेता, संस्थापक या उच्च आध्यात्मिक विभूति बनाती है।
            """.trimIndent(),
            meaningEnglish = """
                English Translation & Classical Commentary (Jataka Parijata, Adhyaya 8 — Multi-Planet Conjunctions by House):
                Vaidyanatha Dikshita extends classical conjunction theory by showing how 2, 3, 4, 5, and 6-planet conjunctions transform depending on whether they fall in the 1st, 4th, 5th, 7th, 9th, or 10th houses:
                • Sun+Mercury, Moon+Jupiter, Mercury+Venus, Jupiter+Venus, and Mars+Jupiter in Kendras or Trikonas confer high scholarship, eloquence, and command over wealth.
                • Four or five planets conjoining in an auspicious house with strong Shadbala produce an influential leader, institution-builder, or sage.
            """.trimIndent(),
            chartRuleKey = "JP_DWIGRAHA_YUTI"
        ),

        // =====================================================================
        // 10. ADHYAYA 9: MANDUKA-ADI-NABHASA-YOGA-ADHYAYA (32 NABHASA & SPECIAL YOGAS)
        // =====================================================================
        JatakaParijataShlokaEntity(
            id = 10L,
            skandhaCode = "RAJAYOGA_NABHASA_CHANDRA",
            chapterNumber = 9,
            verseReference = "Adhyaya 9 • Shlokas 9.1–96 (Manduka-Adi-Nabhasa-Yoga-Adhyaya)",
            domainCategory = "YUTI_NABHASA_CHANDRA",
            titleSanskrit = "अध्यायः ९: मण्डूकादि-नाभसयोगाध्यायः (द्वात्रिंशन्नाभसयोगाः कृषि-वाणिज्ययोगाश्च)",
            titleHindi = "अध्याय ९: नाभस योग प्रकरण — ३२ आश्रय-दल-आकृति-संख्या नाभस योग एवं विशेष संपत्ति योग",
            titleEnglish = "Chapter 9: The 32 Nabhasa Yogas (Ashraya, Dala, Akriti & Sankhya) & Special Wealth Formations",
            shlokaSanskrit = """
                रज्जुर्मुसलं नलमित्याश्रययोगास्त्रयः समाख्याताः ।
                माला सर्पश्च दलौ विंशतिराकृतिभवाः सप्त सङ्ख्याख्याः ॥ ९.२ ॥
                सर्वर्क्षगताः सप्त ग्रहाः प्रकुर्वन्ति वल्लकीयोगम् ।
                गीतज्ञं नृत्यविदं बहुधनसौख्यान्वितं पुरुषम् ॥ ९.६५ ॥
                IAST: rajjurmusalaṃ nalamityāśrayayogāstrayaḥ samākhyātāḥ |
                mālā sarpaśca dalau viṃśatirākṛtibhavāḥ sapta saṅkhyākhyāḥ || 9.2 ||
                sarvarkṣagatāḥ sapta grahāḥ prakurvanti vallakīyogam |
                gītajñaṃ nṛtyavidaṃ bahudhanasaukhyānvitaṃ puruṣam || 9.65 ||
            """.trimIndent(),
            arthHindi = """
                हिन्दी अनुवाद एवं भावार्थ (जातकपारिजात, अध्याय ९ — ३२ नाभस योग):
                • ३ आश्रय योग: रज्जु (चर राशियों में ग्रह — भ्रमणशील, महत्त्वाकांक्षी), मुसल (स्थिर राशियों में — स्थायी धन, दृढ़निश्चयी), नल (द्विस्वभाव राशियों में — बहुमुखी प्रतिभा, चतुर)।
                • २ दल योग: माला/स्रक् (केंद्रों में शुभ ग्रह — सदा सुखी, वाहन-संपत्ति युक्त) एवं सर्प।
                • २० आकृति एवं ७ संख्या योग: गदा, शकट, विहग, शृंगाटक (त्रिकोण १, ५, ९ में ग्रह), हल, वज्र, यव, कमल, वापी, चक्र, समुद्र तथा वल्लकी (७ राशियों में ग्रह), दामिनी (६), पाश (५), केदार (४), शूल (३), युग (२), गोल (१) — ये नाभस योग जीवन की समग्र दिशा तय करते हैं।
            """.trimIndent(),
            meaningEnglish = """
                English Translation & Classical Commentary (Jataka Parijata, Adhyaya 9 — The 32 Nabhasa Yogas):
                • 3 Ashraya Yogas: *Rajju* (planets in movable signs — enterprising, globally mobile), *Musala* (fixed signs — stable wealth, resolute), *Nala* (dual signs — versatile, intellectually agile).
                • 2 Dala Yogas: *Mala/Srak* (benefics in three Kendras — lifelong affluence and joy) and *Sarpa*.
                • 20 Akriti & 7 Sankhya Yogas: Geometric patterns (*Kamala, Vapi, Shringataka, Hal, Chakra, Samudra*) and sign-spread counts (*Vallaki* across 7 signs down to *Gola* in 1 sign) that shape the overarching life pattern across all Dashas.
            """.trimIndent(),
            chartRuleKey = "JP_NABHASA_YOGAS"
        ),

        // =====================================================================
        // 11. ADHYAYA 10: CHANDRA-SURYA-YOGA-ADHYAYA (LUNAR, ADHI & SOLAR YOGAS)
        // =====================================================================
        JatakaParijataShlokaEntity(
            id = 11L,
            skandhaCode = "RAJAYOGA_NABHASA_CHANDRA",
            chapterNumber = 10,
            verseReference = "Adhyaya 10 • Shlokas 10.1–82 (Chandra-Surya-Yoga-Adhyaya)",
            domainCategory = "YUTI_NABHASA_CHANDRA",
            titleSanskrit = "अध्यायः १०: चन्द्र-सूर्ययोगाध्यायः (सुनफा-अनफा-दुरुधरा-केमद्रुमभङ्ग-अधि-वसुमतीयोगाः)",
            titleHindi = "अध्याय १०: चन्द्र एवं सूर्य योग — सुनफा, अनफा, दुरुधरा, केमद्रुम-भंग, चन्द्राधि योग एवं वसुमती योग",
            titleEnglish = "Chapter 10: Lunar & Solar Yogas — Sunapha, Anapha, Durudhara, Kemadruma-Bhanga, Adhi & Vasumati Yogas",
            shlokaSanskrit = """
                चन्द्रात्षष्ठसप्तमाष्टमगताः सौम्या अधियोगकृतः ।
                मन्त्रिसेनापतिराजा भवन्ति बलभेदतः क्रमशः ॥ १०.३१ ॥
                लग्नादतीव वसुमान् वसुमतीयोगाच्च चन्द्रे तथा
                सौम्यैरुपचयसंस्थैर्महाधनी जायते पुरुषः ॥ १०.४२ ॥
                IAST: candrātṣaṣṭhasaptamāṣṭamagatāḥ saumyā adhiyogakṛtaḥ |
                mantrisenāpatirājā bhavanti balabhedataḥ kramaśaḥ || 10.31 ||
                lagnādatīva vasumān vasumatīyogācca candre tathā
                saumyairupacayasaṃsthairmahādhanī jāyate puruṣaḥ || 10.42 ||
            """.trimIndent(),
            arthHindi = """
                हिन्दी अनुवाद एवं भावार्थ (जातकपारिजात, अध्याय १० — चन्द्र एवं वसुमती योग):
                १. चन्द्राधि एवं लग्नाधि योग (१०.३१): चन्द्रमा अथवा लग्न से ६ठे, ७वें और ८वें भाव में शुभ ग्रह (बुध, गुरु, शुक्र) स्थित हों, तो 'अधि योग' बनता है जो ग्रह-बल के अनुसार जातक को मंत्री, सेनापति या राजा के समान उच्च पद देता है।
                २. वसुमती योग (१०.४२): लग्न से अथवा चन्द्रमा से उपचय भावों (३, ६, १०, ११) में शुभ ग्रह स्थित हों, तो 'वसुमती योग' बनता है जो जातक को अथाह स्व-अर्जित धन-संपदा का स्वामी बनाता है।
                ३. केमद्रुम-भंग: यदि चन्द्रमा से अथवा लग्न से केंद्र में कोई ग्रह हो, या चन्द्रमा पूर्ण बली/शुभ-दृष्ट हो, तो केमद्रुम भंग होकर राजयोग में बदल जाता है।
            """.trimIndent(),
            meaningEnglish = """
                English Translation & Classical Commentary (Jataka Parijata, Adhyaya 10 — Lunar, Adhi & Vasumati Yogas):
                1. Chandradhi & Lagnadhi Yoga (10.31): Natural benefics (Mercury, Jupiter, Venus) placed in the 6th, 7th, and 8th houses from the Moon or Lagna form **Adhi Yoga**, making the native a minister, commander, or sovereign according to planetary strength.
                2. Vasumati Yoga (10.42): Benefics occupying the Upachaya houses (3, 6, 10, 11) from the Ascendant or Moon generate **Vasumati Yoga**, bestowing abundant self-made liquid wealth.
                3. Kemadruma-Bhanga: Any planet in a Kendra from Lagna or Moon, or Moon conjunct/aspected by benefics in Navamsa, cancels Kemadruma and restores lunar prosperity.
            """.trimIndent(),
            chartRuleKey = "JP_CHANDRA_ADHI_VASUMATI"
        ),

        // =====================================================================
        // 12. ADHYAYA 11: PRATHAMA-DVITIYA-TRITIYA-BHAVA (HOUSES 1, 2 & 3)
        // =====================================================================
        JatakaParijataShlokaEntity(
            id = 12L,
            skandhaCode = "DWADASHABHAVA_KALACHAKRA",
            chapterNumber = 11,
            verseReference = "Adhyaya 11 • Shlokas 11.1–112 (Tanu-Dhana-Sahaja-Bhava-Adhyaya)",
            domainCategory = "BHAVA_1_TO_8",
            titleSanskrit = "अध्यायः ११: प्रथम-द्वितीय-तृतीयभावाध्यायः (तनु-धन-सहजभावविचारः)",
            titleHindi = "अध्याय ११: प्रथम, द्वितीय एवं तृतीय भाव — देह-गौरव, महाधन योग, वाणी एवं पराक्रम विचार",
            titleEnglish = "Chapter 11: Houses 1, 2 & 3 — Tanu (Vitality & Dignity), Dhana (Treasury & Speech) & Sahaja (Valor)",
            shlokaSanskrit = """
                लग्नेशोऽतिबली केन्द्रे त्रिकोणे गुरुवीक्षितः ।
                दीर्घायुर्धनवान् श्रीमान् राजपूज्यो भवेन्नरः ॥ ११.१२ ॥
                धनेशलाभेशयुतौ केन्द्रे कोणेऽथवा स्थितौ ।
                तद्दशायां महालक्ष्मीं लभते नात्र संशयः ॥ ११.५४ ॥
                IAST: lagneśo'tibalī kendre trikoṇe guruvīkṣitaḥ |
                dīrghāyurdhanavān śrīmān rājapūjyo bhavennaraḥ || 11.12 ||
                dhaneśalābheśayutau kendre koṇe'thavā sthitau |
                taddaśāyāṃ mahālakṣmīṃ labhate nātra saṃśayaḥ || 11.54 ||
            """.trimIndent(),
            arthHindi = """
                हिन्दी अनुवाद एवं भावार्थ (जातकपारिजात, अध्याय ११ — प्रथम, द्वितीय एवं तृतीय भाव):
                वैद्यनाथ दीक्षित ने ५ अध्यायों (११ से १५) में १२ भावों का अत्यंत गहन विश्लेषण किया है:
                • १. तनु भाव (लग्न): लग्नेश अतिबली होकर केंद्र/त्रिकोण में गुरु से दृष्ट हो, तो जातक दीर्घायु, श्रीमान्, यशस्वी और राजपूज्य होता है।
                • २. धन एवं वाणी भाव: धनेश (२रे का स्वामी) और लाभेश (११वें का स्वामी) केंद्र या त्रिकोण में युत हों या परस्पर दृष्ट हों, तो उनकी दशा में निश्चय ही महालक्ष्मी की प्राप्ति होती है। २रे भाव में बुध/गुरु मधुर एवं विद्वत्तापूर्ण वाणी देते हैं।
                • ३. सहज (पराक्रम) भाव: ३रे भाव और तृतीयेश पर शुभ प्रभाव भ्रातृ-सुख देता है, जबकि ३रे में सूर्य/मंगल/शनि अजेय साहस देते हैं।
            """.trimIndent(),
            meaningEnglish = """
                English Translation & Classical Commentary (Jataka Parijata, Adhyaya 11 — Houses 1, 2 & 3):
                Vaidyanatha Dikshita's celebrated 5-chapter treatise on the 12 Houses (Ch. 11–15) begins with the first three Bhavas:
                • 1st House (Tanu): A strong Ascendant Lord in a Kendra or Trikona aspected by Jupiter bestows longevity, personal magnetism, wealth, and royal honor (11.12).
                • 2nd House (Dhana & Vak): When the 2nd lord and 11th lord conjoin or aspect each other in a Kendra or Trikona, the native attains *Mahalakshmi* (great wealth) during their Dasha periods (11.54).
                • 3rd House (Sahaja): Governs siblings, courage, initiative, and heroic enterprise.
            """.trimIndent(),
            chartRuleKey = "JP_BHAVA_1_2_3"
        ),

        // =====================================================================
        // 13. ADHYAYA 12: CHATURTHA-PANCHAMA-BHAVA (HOUSES 4 & 5)
        // =====================================================================
        JatakaParijataShlokaEntity(
            id = 13L,
            skandhaCode = "DWADASHABHAVA_KALACHAKRA",
            chapterNumber = 12,
            verseReference = "Adhyaya 12 • Shlokas 12.1–128 (Sukha-Putra-Bhava-Adhyaya)",
            domainCategory = "BHAVA_1_TO_8",
            titleSanskrit = "अध्यायः १२: चतुर्थ-पञ्चमभावाध्यायः (सुख-वाहन-विद्या-बुद्धि-सन्तानविचारः)",
            titleHindi = "अध्याय १२: चतुर्थ एवं पञ्चम भाव — भूमि-भवन-वाहन सुख, उच्च शिक्षा, प्रज्ञा एवं संतान योग",
            titleEnglish = "Chapter 12: Houses 4 & 5 — Sukha (Estates, Vehicles, Education) & Putra (Wisdom, Mantra & Progeny)",
            shlokaSanskrit = """
                सुखेशे बलसंयुक्ते भृगुजेन्दुसमन्विते ।
                प्रासादवाहनैर्युक्तो बन्धुपूज्यो भवेन्नरः ॥ १२.१८ ॥
                पञ्चमेशे गुरौ चैव केन्द्रे कोणे बलान्विते ।
                त्रिकालज्ञो महाप्राज्ञः सुपुत्रो राजवल्लभः ॥ १२.७६ ॥
                IAST: sukheśe balasaṃyukte bhṛgujendusanvite |
                prāsādavāhanairyukto bandhupūjyo bhavennaraḥ || 12.18 ||
                pañcameśe gurau caiva kendre koṇe balānvite |
                trikālajño mahāprājñaḥ suputro rājavallabhaḥ || 12.76 ||
            """.trimIndent(),
            arthHindi = """
                हिन्दी अनुवाद एवं भावार्थ (जातकपारिजात, अध्याय १२ — चतुर्थ एवं पञ्चम भाव):
                • ४. चतुर्थ भाव (सुख, वाहन, भूमि, माता): यदि चतुर्थेश बलवान होकर शुक्र या चन्द्रमा से युक्त/दृष्ट हो और केंद्र/त्रिकोण में हो, तो जातक भव्य भवन (प्रासाद), उत्तम वाहनों का स्वामी और बंधु-बांधवों में पूजनीय होता है।
                • ५. पंचम भाव (बुद्धि, विद्या, मंत्र, संतान): यदि पंचमेश और बृहस्पति केंद्र या त्रिकोण में बली हों, तो जातक सूक्ष्मदर्शी महाप्राज्ञ, शास्त्रज्ञ, सुपुत्रवान और राजसलाहकार होता है।
            """.trimIndent(),
            meaningEnglish = """
                English Translation & Classical Commentary (Jataka Parijata, Adhyaya 12 — Houses 4 & 5):
                • 4th House (Sukha, Vahana & Estates): When the 4th lord is strong in a Kendra/Trikona and associated with Venus or Moon, the native is blessed with palatial residences, fine vehicles, academic degrees, and the esteem of kinsmen (12.18).
                • 5th House (Buddhi, Mantra & Santana): When the 5th lord and Jupiter are strong in Kendras or Trikonas, the native possesses prophetic insight, deep scholarship, worthy progeny, and high advisory stature (12.76).
            """.trimIndent(),
            chartRuleKey = "JP_BHAVA_4_5"
        ),

        // =====================================================================
        // 14. ADHYAYA 13: SHASHTHA-SAPTAMA-ASHTAMA-BHAVA (HOUSES 6, 7 & 8)
        // =====================================================================
        JatakaParijataShlokaEntity(
            id = 14L,
            skandhaCode = "DWADASHABHAVA_KALACHAKRA",
            chapterNumber = 13,
            verseReference = "Adhyaya 13 • Shlokas 13.1–94 (Ripu-Kalatra-Randhra-Bhava-Adhyaya)",
            domainCategory = "BHAVA_1_TO_8",
            titleSanskrit = "अध्यायः १३: षष्ठ-सप्तम-अष्टमभावाध्यायः (शत्रुजय-कलत्रसौभाग्य-आयुःप्रकरणम्)",
            titleHindi = "अध्याय १३: षष्ठ, सप्तम एवं अष्टम भाव — शत्रु-विजय, विवाह एवं जीवनसाथी सौभाग्य तथा आयु-रन्ध्र",
            titleEnglish = "Chapter 13: Houses 6, 7 & 8 — Ripu (Victory over Rivals), Kalatra (Marriage & Spouse) & Randhra",
            shlokaSanskrit = """
                सप्तमेशे शुभयुते स्वोच्चे स्वभवनेऽथवा ।
                सुकलत्रो महाभोगी विवाहात्सम्पदश्नुते ॥ १३.३८ ॥
                अष्टमेशे स्वभवने लग्नेशे बलसंयुते ।
                दीर्घायुर्निष्कळङ्कश्च लभते चाक्षयं धनम् ॥ १३.७४ ॥
                IAST: saptameśe śubhayute svocce svabhavane'thavā |
                sukalatro mahābhogī vivāhātsampadaśnute || 13.38 ||
                aṣṭameśe svabhavane lagneśe balasaṃyute |
                dīrghāyurniṣkaḷaṅkaśca labhate cākṣayaṃ dhanam || 13.74 ||
            """.trimIndent(),
            arthHindi = """
                हिन्दी अनुवाद एवं भावार्थ (जातकपारिजात, अध्याय १३ — षष्ठ, सप्तम एवं अष्टम भाव):
                • ६. षष्ठ भाव: ६ठे भाव में पाप ग्रह या बलवान लग्नेश शत्रुओं पर विजय और स्पर्धा में सफलता देते हैं।
                • ७. सप्तम भाव (कलत्र/विवाह): यदि सप्तमेश शुभ ग्रहों से युक्त/दृष्ट होकर स्वराशि या उच्च राशि में हो, तो जातक को गुणवान जीवनसाथी मिलता है और विवाह के पश्चात् विशेष भाग्योदय एवं ऐश्वर्य प्राप्त होता है (१३.३८)।
                • ८. अष्टम भाव (आयु एवं गुप्त संपदा): यदि अष्टमेश स्वराशि में हो और लग्नेश बलवान हो, तो जातक दीर्घायु, निष्कलंक और पैतृक/आकस्मिक अक्षय धन प्राप्त करने वाला होता है (१३.७४)।
            """.trimIndent(),
            meaningEnglish = """
                English Translation & Classical Commentary (Jataka Parijata, Adhyaya 13 — Houses 6, 7 & 8):
                • 6th House (Ripu): Malefics in the 6th with a strong Lagna lord grant triumph over competitors and legal challenges.
                • 7th House (Kalatra): When the 7th lord is in own or exaltation sign and aspected by benefics, the native enjoys a devoted, noble spouse and experiences a major surge in fortune following marriage (13.38).
                • 8th House (Randhra/Ayus): When the 8th lord occupies its own sign and the Ascendant lord is strong, the native enjoys long life, unblemished reputation, and legacy/research wealth (13.74).
            """.trimIndent(),
            chartRuleKey = "JP_BHAVA_6_7_8"
        ),

        // =====================================================================
        // 15. ADHYAYA 14: NAVAMA-DASHAMA-BHAVA (HOUSES 9 & 10 — DHARMA & KARMA)
        // =====================================================================
        JatakaParijataShlokaEntity(
            id = 15L,
            skandhaCode = "DWADASHABHAVA_KALACHAKRA",
            chapterNumber = 14,
            verseReference = "Adhyaya 14 • Shlokas 14.1–104 (Bhagya-Karma-Bhava-Adhyaya)",
            domainCategory = "BHAVA_9_TO_12",
            titleSanskrit = "अध्यायः १४: नवम-दशमभावाध्यायः (भाग्य-धर्म-राज्य-कर्म-सत्कीर्तिविचारः)",
            titleHindi = "अध्याय १४: नवम एवं दशम भाव — भाग्योदय, धर्म, आजीविका, राज्याधिकार एवं अक्षय कीर्ति",
            titleEnglish = "Chapter 14: Houses 9 & 10 — Bhagya (Fortune & Dharma) and Karma (Career, Authority & Fame)",
            shlokaSanskrit = """
                भाग्याधिपे केन्द्रेगते गुरुशुक्रसमन्विते ।
                पितृभाग्ययुतो राजा धर्मात्मा कीर्तिमान् भवेत् ॥ १४.१५ ॥
                दशमेशे बलवति केन्द्रे कोणे शुभान्विते ।
                सत्कीर्तिमान् राजमान्यो बहुव्यापारवित्तभाक् ॥ १४.५८ ॥
                IAST: bhāgyādhipe kendregate guruśukrasamanvite |
                pitṛbhāgyayuto rājā dharmātmā kīrtimān bhavet || 14.15 ||
                daśameśe balavati kendre koṇe śubhānvite |
                satkīrtimān rājamānyo bahuvyāpāravittabhāk || 14.58 ||
            """.trimIndent(),
            arthHindi = """
                हिन्दी अनुवाद एवं भावार्थ (जातकपारिजात, अध्याय १४ — नवम भाग्य एवं दशम कर्म भाव):
                • ९. नवम भाव (भाग्य एवं धर्म): यदि भाग्येश (९वें का स्वामी) केंद्र में गुरु या शुक्र से युक्त/दृष्ट हो, तो जातक पैतृक सौभाग्य से मंडित, धर्मात्मा, दानी और राजा के समान कीर्तिमान होता है (१४.१५)।
                • १०. दशम भाव (कर्म, राज्य एवं आजीविका): यदि दशमेश बलवान होकर केंद्र या त्रिकोण में शुभ ग्रहों से युक्त हो, तो जातक सत्कीर्तिमान, राजमान्य और बड़े व्यापार/प्रशासन से विपुल धन अर्जित करने वाला होता है (१४.५८)। सूर्य, चन्द्र या लग्न से १०वें भाव के स्वामी का नवांशेश जातक के मुख्य व्यवसाय का निर्धारण करता है।
            """.trimIndent(),
            meaningEnglish = """
                English Translation & Classical Commentary (Jataka Parijata, Adhyaya 14 — Houses 9 & 10):
                • 9th House (Bhagya & Dharma): When the 9th lord occupies a Kendra with Jupiter or Venus, the native enjoys ancestral blessings, ethical leadership, philanthropy, and sovereign fame (14.15).
                • 10th House (Karma, Rajya & Profession): When the 10th lord is strong in a Kendra or Trikona with benefics, the native attains noble renown (*Sat-Kirti*), high administrative or commercial authority, and lasting wealth (14.58).
            """.trimIndent(),
            chartRuleKey = "JP_BHAVA_9_10"
        ),

        // =====================================================================
        // 16. ADHYAYA 15: EKADASHA-DWADASHA-BHAVA & PRAVRAJYA (HOUSES 11 & 12)
        // =====================================================================
        JatakaParijataShlokaEntity(
            id = 16L,
            skandhaCode = "DWADASHABHAVA_KALACHAKRA",
            chapterNumber = 15,
            verseReference = "Adhyaya 15 • Shlokas 15.1–78 (Labha-Vyaya-Pravrajya-Adhyaya)",
            domainCategory = "BHAVA_9_TO_12",
            titleSanskrit = "अध्यायः १५: एकादश-द्वादशभाव-प्रव्रज्यायोगाध्यायः (लाभ-व्यय-सायुज्यमोक्षविचारः)",
            titleHindi = "अध्याय १५: एकादश एवं द्वादश भाव — सर्वलाभ सिद्धि, शुभ व्यय, सायुज्य मोक्ष एवं प्रव्रज्या योग",
            titleEnglish = "Chapter 15: Houses 11 & 12 — Labha (Multifaceted Gains), Vyaya, Sayujya Moksha & Pravrajya",
            shlokaSanskrit = """
                लाभेशे केन्द्रकोणस्थे लग्नेशेन समन्विते ।
                अनायासेन लभते बहुवित्तं मनोरथान् ॥ १५.११ ॥
                व्यये शुभग्रहे पूर्णे केतौ वा गुरुसंयुते ।
                सायुज्यपदमाप्नोति ज्ञाननिष्ठो महामनाः ॥ १५.४६ ॥
                IAST: lābheśe kendrakoṇasthe lagneśena samanvite |
                anāyāsena labhate bahuvittaṃ manorathān || 15.11 ||
                vyaye śubhagrahe pūrṇe ketau vā gurusaṃyute |
                sāyujyapadamāpnoti jñānaniṣṭho mahāmanāḥ || 15.46 ||
            """.trimIndent(),
            arthHindi = """
                हिन्दी अनुवाद एवं भावार्थ (जातकपारिजात, अध्याय १५ — एकादश, द्वादश भाव एवं मोक्ष):
                • ११. एकादश भाव (लाभ): यदि लाभेश (११वें का स्वामी) केंद्र या त्रिकोण में लग्नेश या धनेश से संबद्ध हो, तो जातक को अल्प प्रयास से ही प्रचुर धन और समस्त मनोरथों की सिद्धि प्राप्त होती है (१५.११)।
                • १२. द्वादश भाव (शुभ व्यय एवं सायुज्य मोक्ष): यदि १२वें भाव में शुभ ग्रह या केतु बृहस्पति से युक्त/दृष्ट हो, तो जातक धर्मार्थ व्यय करने वाला, उदारमना, आत्मज्ञानी और अंततः परम 'सायुज्य मोक्ष' का अधिकारी होता है (१५.४६)।
            """.trimIndent(),
            meaningEnglish = """
                English Translation & Classical Commentary (Jataka Parijata, Adhyaya 15 — Houses 11 & 12 and Moksha):
                • 11th House (Labha): When the 11th lord is placed in a Kendra or Trikona connected with the Lagna lord or 2nd lord, the native effortlessly realizes major financial gains and cherished ambitions (15.11).
                • 12th House (Vyaya & Sayujya Moksha): When benefics or Ketu aspected by Jupiter occupy the 12th house, the native spends on noble causes, attains philosophical illumination, and reaches final liberation (*Sayujya Moksha*, 15.46).
            """.trimIndent(),
            chartRuleKey = "JP_BHAVA_11_12_MOKSHA"
        ),

        // =====================================================================
        // 17. ADHYAYAS 16–17: STRI-JATAKA & ASHTAKAVARGA-ADHYAYA
        // =====================================================================
        JatakaParijataShlokaEntity(
            id = 17L,
            skandhaCode = "DWADASHABHAVA_KALACHAKRA",
            chapterNumber = 17,
            verseReference = "Adhyayas 16–17 • Shlokas 16.1–64 & 17.1–85",
            domainCategory = "KALACHAKRA_DASHA",
            titleSanskrit = "अध्यायः १६–१७: स्त्रीजातक-अष्टकवर्गाध्यायः (त्रिंशांश-सौभाग्य-रेखापिण्डनिर्णयः)",
            titleHindi = "अध्याय १६–१७: स्त्री-जातक (त्रिंशांश एवं सौभाग्य योग) तथा अष्टकवर्ग रेखा एवं शोध्य पिण्ड",
            titleEnglish = "Chapters 16–17: Stri-Jataka (Partner Horoscopy & Trimsamsa) and Ashtakavarga Bindu & Pinda Rules",
            shlokaSanskrit = """
                लग्नेन्दोः समराशिस्थौ शुभदृष्टौ पतिव्रताम् ।
                कुरुतः सप्तमे सौम्ये राजपत्नीं सुपुत्रिणीम् ॥ १६.८ ॥
                अष्टकवर्गे त्रिंशदधिकबिन्दुयुते गृहे ।
                तद्भावफलमाप्नोति पूर्णं गोचरकालतः ॥ १७.५२ ॥
                IAST: lagnendoḥ samarāśisthau śubhadṛṣṭau pativratām |
                kurutaḥ saptame saumye rājapatnīṃ suputriṇīm || 16.8 ||
                aṣṭakavarge triṃśadadhikabinduyute gṛhe |
                tadbhāvaphalamāpnoti pūrṇaṃ gocarakālataḥ || 17.52 ||
            """.trimIndent(),
            arthHindi = """
                हिन्दी अनुवाद एवं भावार्थ (जातकपारिजात, अध्याय १६–१७ — स्त्री-जातक एवं अष्टकवर्ग):
                १. दांपत्य सौभाग्य एवं त्रिंशांश (अध्याय १६): लग्न और चन्द्रमा शुभ ग्रहों से दृष्ट हों तथा ७वें/८वें भाव में शुभ बल हो, तो उत्तम वैवाहिक सुख, राजसम्मान और योग्य संतान की प्राप्ति होती है। कुज-शुक्र-बुध-गुरु-शनि के त्रिंशांश (D-30) से स्वभाव की सात्त्विकता परखी जाती है।
                २. अष्टकवर्ग सर्वाष्टक बल (अध्याय १७): जिस राशि/भाव में सर्वाष्टकवर्ग के ३० या अधिक बिंदु होते हैं, उस भाव से संबंधित फल दशा और गोचर में पूर्ण वैभव के साथ फलीभूत होते हैं।
            """.trimIndent(),
            meaningEnglish = """
                English Translation & Classical Commentary (Jataka Parijata, Adhyayas 16–17 — Stri-Jataka & Ashtakavarga):
                1. Partner Horoscopy & Trimsamsa (Ch. 16): Fortified Lagna, Moon, and 7th house aspected by benefics bestow marital harmony, high social standing, and noble children; *Trimsamsa (D-30)* refines character analysis.
                2. Ashtakavarga 30+ Bindu Rule (Ch. 17.52): Any house accumulating 30 or more Sarvashtakavarga bindus delivers its promised fruits in full measure whenever transited by benefics or activated by Dasha.
            """.trimIndent(),
            chartRuleKey = "JP_STRI_ASHTAKAVARGA"
        ),

        // =====================================================================
        // 18. ADHYAYA 18: KALACHAKRA & VIMSHOTTARI DASHAPHALA-ADHYAYA
        // =====================================================================
        JatakaParijataShlokaEntity(
            id = 18L,
            skandhaCode = "DWADASHABHAVA_KALACHAKRA",
            chapterNumber = 18,
            verseReference = "Adhyaya 18 • Shlokas 18.1–165 (Kalachakra & Vimshottari-Dasha-Adhyaya)",
            domainCategory = "KALACHAKRA_DASHA",
            titleSanskrit = "अध्यायः १८: कालचक्र-विंशोत्तरीदशाफलाध्यायः (सव्य-अपसव्य-देहजीव-गतिक्रमः)",
            titleHindi = "अध्याय १८: कालचक्र दशा (सव्य/अपसव्य, देह-जीव राशि एवं मण्डूक/सिंहावलोकन गति) तथा विंशोत्तरी दशा",
            titleEnglish = "Chapter 18: Kalachakra Dasha (Savya/Apasavya, Deha/Jeeva & Gati Jumps) & Vimshottari Dasha Fruition",
            shlokaSanskrit = """
                अश्विन्यादित्रिकं सव्यं रोहिण्यादित्रिकं परम् ।
                अपसव्यमिति प्रोक्तं कालचक्रं महर्षिभिः ॥ १८.४ ॥
                आद्योऽंशो देहसंज्ञः स्यादन्त्यो जीव इतीरितः ।
                मण्डूकमर्कटौ सिंहगतिश्चेति गतिस्त्रिधा ॥ १८.१५, १८.२२ ॥
                IAST: aśvinyāditrikaṃ savyaṃ rohiṇyāditrikaṃ param |
                apasavyamiti proktaṃ kālacakraṃ maharṣibhiḥ || 18.4 ||
                ādyo'ṃśo dehasaṃjñaḥ syādantyo jīva itīritaḥ |
                maṇḍūkamarkaṭau siṃhagatiśceti gatistridhā || 18.15, 18.22 ||
            """.trimIndent(),
            arthHindi = """
                हिन्दी अनुवाद एवं भावार्थ (जातकपारिजात, अध्याय १८ — कालचक्र एवं विंशोत्तरी दशा प्रकरण):
                जातकपारिजात का १८वाँ अध्याय 'कालचक्र दशा' के सबसे प्रामाणिक शास्त्रीय स्रोतों में से एक है:
                १. सव्य एवं अपसव्य चक्र (१८.४): जन्म नक्षत्र के अनुसार अश्विनी, भरणी, कृत्तिका आदि त्रिक 'सव्य' (दक्षिणावर्त) और रोहिणी, मृगशिरा, आर्द्रा आदि त्रिक 'अपसव्य' (वामावर्त) चक्र के अंतर्गत आते हैं।
                २. देह एवं जीव राशि तथा ३ विशेष गतियाँ (१८.१५–२२): कालचक्र की प्रथम राशि 'देह' (शरीर/स्वास्थ्य) और अंतिम राशि 'जीव' (आत्मा/चेतना) कहलाती है। जब दशा एक राशि से कूदकर दूसरी राशि में जाती है, तो उसे मण्डूक गति (मेढक की तरह १ राशि छोड़कर कूदना), मर्कट गति (पीछे लौटना) और सिंहावलोकन गति (त्रिकोण/५-९ कूद) कहते हैं, जो जीवन में बड़े परिवर्तन (Turning Points) लाती हैं।
            """.trimIndent(),
            meaningEnglish = """
                English Translation & Classical Commentary (Jataka Parijata, Adhyaya 18 — Kalachakra & Vimshottari Dashas):
                Chapter 18 of *Jataka Parijata* is one of the most authoritative classical expositions of **Kalachakra Dasha** alongside **Vimshottari Dasha**:
                1. Savya & Apasavya Cycles (18.4): Alternating triads of Nakshatras (starting with Ashwini-Bharani-Krittika) belong to the *Savya* (clockwise) wheel, while alternating triads (starting with Rohini-Mrigashira-Ardra) belong to the *Apasavya* (counter-clockwise) wheel.
                2. Deha & Jeeva Rasis and Gati Transitions (18.15–22): The first Navamsa sign of the cycle is the **Deha Rasi** (physical body) and the ninth is the **Jeeva Rasi** (vital consciousness). Non-linear sign transitions—**Mandooka Gati** (frog leap over one sign), **Markata Gati** (backward step), and **Simhavalokana Gati** (lion's trinal gaze)—mark major life turning points, evaluated together with active Vimshottari Mahadasha and Bhukti.
            """.trimIndent(),
            chartRuleKey = "JP_KALACHAKRA_VIMSHOTTARI"
        )
    )

    fun evaluateVerseForChart(
        verse: JatakaParijataShlokaEntity,
        parsed: ParsedHoroscope
    ): BphsLiveChartApplication {
        val shastra = VedicShastraEngine.analyzeHoroscope(parsed)
        val lagna = parsed.lagnaRasi
        val sun = parsed.grahas.firstOrNull { it.id == "sun" }
        val moon = parsed.grahas.firstOrNull { it.id == "moon" }
        val mars = parsed.grahas.firstOrNull { it.id == "mars" }
        val mercury = parsed.grahas.firstOrNull { it.id == "mercury" }
        val jupiter = parsed.grahas.firstOrNull { it.id == "jupiter" }
        val venus = parsed.grahas.firstOrNull { it.id == "venus" }
        val saturn = parsed.grahas.firstOrNull { it.id == "saturn" }
        val rahu = parsed.grahas.firstOrNull { it.id == "rahu" }

        val shadbalaTop = shastra.planetMetrics.values.maxByOrNull { it.shadbalaPercent }
        val shadbalaTopName = shadbalaTop?.grahaId?.replaceFirstChar { it.uppercase() } ?: "Jupiter"
        val shadbalaTopRupas = shadbalaTop?.shadbalaRupas ?: "7.10"

        return when (verse.chartRuleKey) {
            "JP_RASI_PARIJATADI_VARGA" -> {
                val vargottamas = parsed.grahas.filter { it.rasi.number == it.navamsaRasi.number }
                    .joinToString(", ") { "${it.name} (${it.rasi.sanskritName})" }
                    .ifBlank { "${lagna.sanskritName} (${lagna.lord})" }
                BphsLiveChartApplication(
                    verdictSanskrit = "उदयलग्नम्: ${lagna.sanskritName} (${lagna.lord}) • पारिजातादि-वर्गोत्तमबलम्: $vargottamas।",
                    verdictHindi = "जातकपारिजात अध्याय १ (राशिशिलाध्याय) के अनुसार आपका उदय लग्न '${lagna.sanskritName}' (स्वामी ${lagna.lord}) है तथा दशवर्ग/वर्गोत्तम बली ग्रह: $vargottamas।",
                    verdictEnglish = "Per Jataka Parijata Ch. 1, your rising sign is ${lagna.sanskritName} (${lagna.englishName}, Lord ${lagna.lord}) with Parijata/Vargottama divisional strength in: $vargottamas."
                )
            }

            "JP_GRAHA_SHADBALA_UPAGRAHA" -> {
                val digbalis = shastra.planetMetrics.values.filter { it.hasDigbala }
                    .joinToString(", ") { it.grahaId.replaceFirstChar { c -> c.uppercase() } }
                    .ifBlank { shadbalaTopName }
                BphsLiveChartApplication(
                    verdictSanskrit = "षड्बलाग्रणीः: $shadbalaTopName ($shadbalaTopRupas रूपाणि) • दिग्बलिनः: $digbalis।",
                    verdictHindi = "जातकपारिजात अध्याय २ के अनुसार आपकी कुंडली में सर्वोच्च षड्बली और रश्मि-संपन्न ग्रह '$shadbalaTopName' ($shadbalaTopRupas रूप) हैं तथा दिग्बली प्रभाव: $digbalis।",
                    verdictEnglish = "Per Jataka Parijata Ch. 2, your Shadbala & Rashmi leader is $shadbalaTopName ($shadbalaTopRupas Rupas, ${shadbalaTop?.shadbalaPercent ?: 118}%), with Digbala held by: $digbalis."
                )
            }

            "JP_ADHANA_KULADIPAKA" -> {
                val lagnaLordGraha = parsed.grahas.firstOrNull { it.name.equals(lagna.lord, ignoreCase = true) }
                val jupHouse = jupiter?.let { ((it.rasi.number - lagna.number).mod(12)) + 1 } ?: 1
                BphsLiveChartApplication(
                    verdictSanskrit = "लग्नेशः ${lagna.lord} (${lagnaLordGraha?.rasi?.sanskritName ?: "—"} राशौ) • गुरुः भाव $jupHouse (${jupiter?.rasi?.sanskritName ?: "—"})।",
                    verdictHindi = "जातकपारिजात अध्याय ३ (कुलदीपक सूत्र) के अनुसार आपके लग्नेश '${lagna.lord}' (${lagnaLordGraha?.rasi?.sanskritName ?: "—"}) और बृहस्पति भाव $jupHouse (${jupiter?.rasi?.sanskritName ?: "—"}) में स्थित होकर वंश-गौरव एवं प्रज्ञा प्रदान करते हैं।",
                    verdictEnglish = "Per Jataka Parijata Ch. 3 (Kuladipaka Sutra), your Lagna Lord ${lagna.lord} in ${lagnaLordGraha?.rasi?.sanskritName ?: "—"} and Jupiter in House $jupHouse (${jupiter?.rasi?.sanskritName ?: "—"}) anchor lineage dignity and wisdom."
                )
            }

            "JP_ARISHTA_BHANGA" -> {
                val rahuHouse = rahu?.let { ((it.rasi.number - lagna.number).mod(12)) + 1 } ?: 3
                val kendraTrikonaHouses = setOf(1, 4, 5, 7, 9, 10)
                val protectors = parsed.grahas.filter {
                    it.id in listOf("jupiter", "venus", "mercury", "moon") &&
                        (((it.rasi.number - lagna.number).mod(12)) + 1) in kendraTrikonaHouses
                }.joinToString(", ") { it.name }.ifBlank { lagna.lord }
                BphsLiveChartApplication(
                    verdictSanskrit = "अरिष्टभङ्गकवचम् (केन्द्रकोणसौम्याः): $protectors • राहुः भाव $rahuHouse (${rahu?.rasi?.sanskritName ?: "—"})।",
                    verdictHindi = "जातकपारिजात अध्याय ४ के अनुसार आपकी कुंडली में केंद्र-त्रिकोण के शुभ रक्षक ग्रह [$protectors] तथा भाव $rahuHouse में स्थित राहु आपका अरिष्टभंग रक्षा कवच निर्मित करते हैं।",
                    verdictEnglish = "Per Jataka Parijata Ch. 4, your Arishta-Bhanga vitality shield is formed by Kendra/Trikona benefics [$protectors] and Rahu in House $rahuHouse (${rahu?.rasi?.sanskritName ?: "—"})."
                )
            }

            "JP_AYURDAYA_TRIYUGMA" -> {
                val eighthRasi = RasiInfo.fromNumber(((lagna.number + 6) % 12) + 1)
                BphsLiveChartApplication(
                    verdictSanskrit = "त्रियुग्मपरीक्षा: १. लग्नेश-अष्टमेशौ (${lagna.lord} / ${eighthRasi.lord}) • २. चन्द्र-शनी (${moon?.rasi?.sanskritName ?: "—"} / ${saturn?.rasi?.sanskritName ?: "—"})।",
                    verdictHindi = "जातकपारिजात अध्याय ५ (आयुर्दाय त्रि-युग्म सूत्र) के अनुसार (१) लग्नेश ${lagna.lord} व अष्टमेश ${eighthRasi.lord} तथा (२) चन्द्र (${moon?.rasi?.sanskritName ?: "—"}) व शनि (${saturn?.rasi?.sanskritName ?: "—"}) के बल से पूर्णायु/दीर्घायु योग पुष्ट होता है।",
                    verdictEnglish = "Per Jataka Parijata Ch. 5 (Three-Pairs Ayurdaya Rule), Pair 1 (Lagna Lord ${lagna.lord} & 8th Lord ${eighthRasi.lord}) and Pair 2 (Moon in ${moon?.rasi?.sanskritName ?: "—"} & Saturn in ${saturn?.rasi?.sanskritName ?: "—"}) fortify your longevity tier."
                )
            }

            "JP_ROGA_MARAKA" -> {
                val nadi = shastra.avakahada.nadi
                val secondLord = RasiInfo.fromNumber((lagna.number % 12) + 1).lord
                val seventhLord = RasiInfo.fromNumber(((lagna.number + 5) % 12) + 1).lord
                BphsLiveChartApplication(
                    verdictSanskrit = "आयुर्वेदनाडी: $nadi • द्वितीयेशः $secondLord • सप्तमेशः $seventhLord।",
                    verdictHindi = "जातकपारिजात अध्याय ६ के अनुसार आपकी आयुर्वेदिक नाड़ी प्रकृति '$nadi' है तथा द्वितीयेश ($secondLord) एवं सप्तमेश ($seventhLord) की दशा-अन्तर्दशा में स्वास्थ्य एवं संयम का ध्यान रखना शुभकर है।",
                    verdictEnglish = "Per Jataka Parijata Ch. 6, your Ayurvedic Nadi constitution is $nadi, with 2nd Lord ($secondLord) and 7th Lord ($seventhLord) acting as the primary health-sensitive indicators."
                )
            }

            "JP_PARIJATA_ROYAL_YOGAS" -> {
                // Trace Parijata (Kalpadruma) chain: Lagna -> Lagna Lord -> its Rasi Dispositor -> its Navamsa Dispositor
                val lagnaLordGraha = parsed.grahas.firstOrNull { it.name.equals(lagna.lord, ignoreCase = true) }
                val disp1Rasi = lagnaLordGraha?.rasi ?: lagna
                val disp1LordGraha = parsed.grahas.firstOrNull { it.name.equals(disp1Rasi.lord, ignoreCase = true) }
                val navDispRasi = lagnaLordGraha?.navamsaRasi ?: parsed.navamsaLagnaRasi
                BphsLiveChartApplication(
                    verdictSanskrit = "पारिजात(कल्पद्रुम)शृङ्खला: लग्नेशः ${lagna.lord} (${disp1Rasi.sanskritName}) → राशिनाथः ${disp1Rasi.lord} (${disp1LordGraha?.rasi?.sanskritName ?: "—"}) → नवांशनाथः ${navDispRasi.lord} (${navDispRasi.sanskritName} D-9)।",
                    verdictHindi = "जातकपारिजात अध्याय ७ (कल्पद्रुम/पारिजात योग श्लोक ७.१३८) की शृंखला: आपके लग्नेश '${lagna.lord}' (${disp1Rasi.sanskritName} में) → उनके राशिनाथ '${disp1Rasi.lord}' (${disp1LordGraha?.rasi?.sanskritName ?: "—"} में) → नवांशनाथ '${navDispRasi.lord}' (${navDispRasi.sanskritName} नवांश में) आपके राजयोग व भाग्योदय के मुख्य स्तंभ हैं।",
                    verdictEnglish = "Applying Vaidyanatha's signature Parijata (Kalpadruma) Yoga chain (Ch. 7.138): Lagna Lord ${lagna.lord} (in ${disp1Rasi.sanskritName}) → Rasi Dispositor ${disp1Rasi.lord} (in ${disp1LordGraha?.rasi?.sanskritName ?: "—"}) → Navamsa Dispositor ${navDispRasi.lord} (in ${navDispRasi.sanskritName} D-9)."
                )
            }

            "JP_NEECHABHANGA_DHARMAKARMA" -> {
                val ninthLord = RasiInfo.fromNumber(((lagna.number + 7) % 12) + 1).lord
                val tenthLord = RasiInfo.fromNumber(((lagna.number + 8) % 12) + 1).lord
                val topYogas = shastra.classicalYogas.filter { !it.isDosha }.take(3).joinToString(" • ") { it.name }
                    .ifBlank { "धर्म-कर्माधिपति समन्वय ($ninthLord + $tenthLord)" }
                BphsLiveChartApplication(
                    verdictSanskrit = "धर्मेशः $ninthLord • कर्मेशः $tenthLord • प्रमुखाः राजयोगाः: $topYogas।",
                    verdictHindi = "जातकपारिजात अध्याय ७ (भाग २) के अनुसार आपके धर्मेश ($ninthLord) व कर्मेश ($tenthLord) तथा सक्रिय राजयोग: [$topYogas]।",
                    verdictEnglish = "Per Jataka Parijata Ch. 7 (Part II), your 9th Lord ($ninthLord) and 10th Lord ($tenthLord) combine with active classical yogas: [$topYogas]."
                )
            }

            "JP_DWIGRAHA_YUTI" -> {
                val conjGroups = parsed.grahas.groupBy { it.rasi.number }.values.filter { it.size >= 2 }
                val conjText = if (conjGroups.isNotEmpty()) {
                    conjGroups.joinToString(" • ") { grp ->
                        val hNum = ((grp.first().rasi.number - lagna.number).mod(12)) + 1
                        "${grp.joinToString("+") { it.name }} (${grp.first().rasi.sanskritName}, H$hNum)"
                    }
                } else {
                    "सर्वे ग्रहाः पृथग्राशिस्थाः (All planets in distinct signs)"
                }
                BphsLiveChartApplication(
                    verdictSanskrit = "द्विग्रहादि-संसर्गयोगाः: $conjText।",
                    verdictHindi = "जातकपारिजात अध्याय ८ के अनुसार आपकी कुंडली में भाव-अनुसार सक्रिय ग्रह-युतियाँ: $conjText।",
                    verdictEnglish = "Per Jataka Parijata Ch. 8 (Dwigraha-Adi Yogas), your house-modified planetary conjunctions are: $conjText."
                )
            }

            "JP_NABHASA_YOGAS" -> {
                val sevenGrahas = parsed.grahas.filter { it.id !in listOf("rahu", "ketu") }
                val signCount = sevenGrahas.map { it.rasi.number }.distinct().size
                val sankhyaName = when (signCount) {
                    7 -> "वल्लकी (वीणा) योग (7 Rasis)"
                    6 -> "दामिनी योग (6 Rasis)"
                    5 -> "पाश योग (5 Rasis)"
                    4 -> "केदार योग (4 Rasis)"
                    3 -> "शूल योग (3 Rasis)"
                    2 -> "युग योग (2 Rasis)"
                    else -> "गोल योग (1 Rasi)"
                }
                BphsLiveChartApplication(
                    verdictSanskrit = "सङ्ख्या-नाभसयोगः: $sankhyaName ($signCount राशिषु सप्तग्रहाः)।",
                    verdictHindi = "जातकपारिजात अध्याय ९ के अनुसार आपके ७ मुख्य ग्रह $signCount राशियों में विस्तृत होकर '$sankhyaName' बनाते हैं।",
                    verdictEnglish = "Per Jataka Parijata Ch. 9, your 7 classical planets span $signCount signs forming the Nabhasa $sankhyaName."
                )
            }

            "JP_CHANDRA_ADHI_VASUMATI" -> {
                val moonNum = moon?.rasi?.number ?: lagna.number
                val adhiPlanets = parsed.grahas.filter {
                    it.id in listOf("mercury", "jupiter", "venus") &&
                        (((it.rasi.number - moonNum).mod(12)) + 1) in setOf(6, 7, 8)
                }
                val upachayaBenefics = parsed.grahas.filter {
                    it.id in listOf("mercury", "jupiter", "venus") &&
                        (((it.rasi.number - lagna.number).mod(12)) + 1) in setOf(3, 6, 10, 11)
                }
                val adhiLabel = if (adhiPlanets.isNotEmpty()) {
                    "चन्द्राधियोगः (${adhiPlanets.joinToString("+") { it.name }})"
                } else {
                    "केमद्रुमभङ्ग/चन्द्रकेन्द्रबलम्"
                }
                val vasumatiLabel = if (upachayaBenefics.isNotEmpty()) {
                    "वसुमतीयोगः (${upachayaBenefics.joinToString("+") { it.name }})"
                } else {
                    "चन्द्रराशिः ${moon?.rasi?.sanskritName ?: "—"}"
                }
                BphsLiveChartApplication(
                    verdictSanskrit = "$adhiLabel • $vasumatiLabel।",
                    verdictHindi = "जातकपारिजात अध्याय १० के अनुसार आपकी कुंडली में चन्द्र-सूर्य विशेष स्थिति: [$adhiLabel] तथा [$vasumatiLabel]।",
                    verdictEnglish = "Per Jataka Parijata Ch. 10 (Chandra & Vasumati Yogas), your chart activates [$adhiLabel] and [$vasumatiLabel]."
                )
            }

            "JP_BHAVA_1_2_3" -> {
                val secondRasi = RasiInfo.fromNumber((lagna.number % 12) + 1)
                val eleventhRasi = RasiInfo.fromNumber(((lagna.number + 9) % 12) + 1)
                BphsLiveChartApplication(
                    verdictSanskrit = "लग्नेशः ${lagna.lord} • धनेशः ${secondRasi.lord} (${secondRasi.sanskritName}) • लाभेशः ${eleventhRasi.lord} (${eleventhRasi.sanskritName})।",
                    verdictHindi = "जातकपारिजात अध्याय ११ के अनुसार आपके लग्नेश '${lagna.lord}', धनेश '${secondRasi.lord}' और लाभेश '${eleventhRasi.lord}' के संबंध से देह-गौरव, वाणी और महालक्ष्मी धन-योग संचालित होते हैं।",
                    verdictEnglish = "Per Jataka Parijata Ch. 11 (Houses 1–3), your vitality, speech, and wealth yogas are governed by Lagna Lord ${lagna.lord}, 2nd Lord ${secondRasi.lord}, and 11th Lord ${eleventhRasi.lord}."
                )
            }

            "JP_BHAVA_4_5" -> {
                val fourthRasi = RasiInfo.fromNumber(((lagna.number + 2) % 12) + 1)
                val fifthRasi = RasiInfo.fromNumber(((lagna.number + 3) % 12) + 1)
                BphsLiveChartApplication(
                    verdictSanskrit = "चतुर्थेशः (सुखेशः): ${fourthRasi.lord} (${fourthRasi.sanskritName}) • पञ्चमेशः (धीनाथः): ${fifthRasi.lord} (${fifthRasi.sanskritName})।",
                    verdictHindi = "जातकपारिजात अध्याय १२ के अनुसार आपके सुख-वाहन-भवन के स्वामी चतुर्थेश '${fourthRasi.lord}' (${fourthRasi.sanskritName}) और विद्या-बुद्धि-संतान के स्वामी पंचमेश '${fifthRasi.lord}' (${fifthRasi.sanskritName}) हैं।",
                    verdictEnglish = "Per Jataka Parijata Ch. 12 (Houses 4 & 5), your estates/vehicles are ruled by 4th Lord ${fourthRasi.lord} (${fourthRasi.sanskritName}) and your intelligence/progeny by 5th Lord ${fifthRasi.lord} (${fifthRasi.sanskritName})."
                )
            }

            "JP_BHAVA_6_7_8" -> {
                val seventhRasi = RasiInfo.fromNumber(((lagna.number + 5) % 12) + 1)
                val eighthRasi = RasiInfo.fromNumber(((lagna.number + 6) % 12) + 1)
                val ul = shastra.jaiminiPoints.upapadaLagna
                BphsLiveChartApplication(
                    verdictSanskrit = "सप्तमेशः ${seventhRasi.lord} (${seventhRasi.sanskritName}) • उपपदलग्नम् (UL): ${ul.sanskritName} • अष्टमेशः ${eighthRasi.lord}।",
                    verdictHindi = "जातकपारिजात अध्याय १३ के अनुसार आपके दांपत्य भाव के स्वामी सप्तमेश '${seventhRasi.lord}' (${seventhRasi.sanskritName}, उपपद: ${ul.sanskritName}) और आयु/रन्ध्रेश '${eighthRasi.lord}' हैं।",
                    verdictEnglish = "Per Jataka Parijata Ch. 13 (Houses 6–8), your marriage & partnership domain is led by 7th Lord ${seventhRasi.lord} (${seventhRasi.sanskritName}, Upapada ${ul.sanskritName}) and longevity by 8th Lord ${eighthRasi.lord}."
                )
            }

            "JP_BHAVA_9_10" -> {
                val ninthRasi = RasiInfo.fromNumber(((lagna.number + 7) % 12) + 1)
                val tenthRasi = RasiInfo.fromNumber(((lagna.number + 8) % 12) + 1)
                val tenthOccupants = parsed.grahas.filter { it.rasi.number == tenthRasi.number }
                    .joinToString(", ") { it.name }.ifBlank { "दशमेश ${tenthRasi.lord}" }
                BphsLiveChartApplication(
                    verdictSanskrit = "भाग्येशः (H9): ${ninthRasi.lord} (${ninthRasi.sanskritName}) • कर्मेशः (H10): ${tenthRasi.lord} (${tenthRasi.sanskritName} — $tenthOccupants)।",
                    verdictHindi = "जातकपारिजात अध्याय १४ के अनुसार आपके भाग्येश '${ninthRasi.lord}' (${ninthRasi.sanskritName}) और कर्म/राज्येश '${tenthRasi.lord}' (${tenthRasi.sanskritName}, प्रभाव: $tenthOccupants) आपके धर्म, अधिकार और सत्कीर्ति के मुख्य कारक हैं।",
                    verdictEnglish = "Per Jataka Parijata Ch. 14 (Houses 9 & 10), your Dharma & fortune are governed by 9th Lord ${ninthRasi.lord} (${ninthRasi.sanskritName}) and your career & fame by 10th Lord ${tenthRasi.lord} (${tenthRasi.sanskritName} — $tenthOccupants)."
                )
            }

            "JP_BHAVA_11_12_MOKSHA" -> {
                val eleventhRasi = RasiInfo.fromNumber(((lagna.number + 9) % 12) + 1)
                val twelfthRasi = RasiInfo.fromNumber(((lagna.number + 10) % 12) + 1)
                BphsLiveChartApplication(
                    verdictSanskrit = "लाभेशः (H11): ${eleventhRasi.lord} (${eleventhRasi.sanskritName}) • व्ययेशः/मोक्षभावः (H12): ${twelfthRasi.lord} (${twelfthRasi.sanskritName})।",
                    verdictHindi = "जातकपारिजात अध्याय १५ के अनुसार आपके एकादश लाभ भाव के स्वामी '${eleventhRasi.lord}' (${eleventhRasi.sanskritName}) और द्वादश (शुभ व्यय/मोक्ष) भाव के स्वामी '${twelfthRasi.lord}' (${twelfthRasi.sanskritName}) हैं।",
                    verdictEnglish = "Per Jataka Parijata Ch. 15 (Houses 11 & 12), your gains and fulfillment are ruled by 11th Lord ${eleventhRasi.lord} (${eleventhRasi.sanskritName}) and spiritual liberation by 12th Lord ${twelfthRasi.lord} (${twelfthRasi.sanskritName})."
                )
            }

            "JP_STRI_ASHTAKAVARGA" -> {
                val highBinduHouses = shastra.ashtakavarga.houseBindus.filter { it.bindus >= 30 }
                    .joinToString(", ") { "H${it.houseNumber} (${it.bindus})" }
                    .ifBlank {
                        val peak = shastra.ashtakavarga.houseBindus.maxByOrNull { it.bindus }
                        "H${peak?.houseNumber ?: 11} (${peak?.bindus ?: 33} bindus)"
                    }
                BphsLiveChartApplication(
                    verdictSanskrit = "त्रिंशदधिकबिन्दुस्थानानि (30+ SAV Bindus): $highBinduHouses।",
                    verdictHindi = "जातकपारिजात अध्याय १६–१७ (श्लोक १७.५२) के अनुसार आपकी कुंडली में ३०+ बिंदु वाले महाबली सर्वाष्टकवर्ग भाव: $highBinduHouses।",
                    verdictEnglish = "Per Jataka Parijata Ch. 16–17 (30+ SAV Bindu Rule), your powerhouse Sarvashtakavarga houses are: $highBinduHouses."
                )
            }

            else -> {
                val kc = SpecialistPhaseTwoEngine.computeConditionalAndKalachakraDashas(parsed)
                val curKc = kc.kalachakraPeriods.firstOrNull { it.isCurrent } ?: kc.kalachakraPeriods.firstOrNull()
                val maha = parsed.dashas.firstOrNull { it.isCurrent } ?: parsed.dashas.firstOrNull()
                val bhukti = maha?.let { VedicShastraEngine.computeAntardashas(it).firstOrNull { b -> b.isCurrent } }
                BphsLiveChartApplication(
                    verdictSanskrit = "कालचक्रम् (${kc.kalachakraGroup}): देहराशिः ${kc.dehaRasi.sanskritName} • जीवराशिः ${kc.jeevaRasi.sanskritName} • सक्रियदशा: ${curKc?.rasi?.sanskritName ?: "—"} (${curKc?.gatiName ?: "—"}) एवं विंशोत्तरी ${maha?.lord ?: "—"}-${bhukti?.bhuktiLord ?: "—"}।",
                    verdictHindi = "जातकपारिजात अध्याय १८ (कालचक्र एवं विंशोत्तरी दशा) के अनुसार आपका कालचक्र '${kc.kalachakraGroup}' है, देह राशि '${kc.dehaRasi.sanskritName}', जीव राशि '${kc.jeevaRasi.sanskritName}', वर्तमान कालचक्र राशि '${curKc?.rasi?.sanskritName ?: "—"}' (${curKc?.gatiName ?: "—"}) तथा विंशोत्तरी महादशा '${maha?.lord ?: "—"}' (अन्तर्दशा '${bhukti?.bhuktiLord ?: "—"}') सक्रिय है।",
                    verdictEnglish = "Per Jataka Parijata Ch. 18 (Kalachakra & Vimshottari), your chart belongs to ${kc.kalachakraGroup} with Deha=${kc.dehaRasi.sanskritName}, Jeeva=${kc.jeevaRasi.sanskritName}, active Kalachakra sign ${curKc?.rasi?.sanskritName ?: "—"} (${curKc?.gatiName ?: "—"}), and Vimshottari ${maha?.lord ?: "—"} MD / ${bhukti?.bhuktiLord ?: "—"} AD."
                )
            }
        }
    }
}
