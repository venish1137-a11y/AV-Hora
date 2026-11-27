package com.example.data.model

import com.example.data.local.BrihatSamhitaShlokaEntity

enum class BrihatSamhitaDomainFilter(
    val code: String,
    val labelEnglish: String,
    val labelHindi: String,
    val labelSanskrit: String
) {
    ALL("ALL", "All Adhyayas (18)", "सम्पूर्ण अध्याय (१८)", "सर्वाध्यायाः"),
    DAIVAJNA_TANTRA("DAIVAJNA_TANTRA", "1. Daivajna & Tri-Skandha", "१. दैवज्ञ एवं त्रिस्कन्ध ज्योतिष", "सांवत्सरसूत्रम्"),
    GRAHA_CHARA("GRAHA_CHARA", "2. Navagraha Chara & Eclipses", "२. नवग्रह चार एवं ग्रहण", "ग्रहचाराध्यायः"),
    NAKSHATRA_BHAKTI("NAKSHATRA_BHAKTI", "3. Kurma, Nakshatra & Graha Bhakti", "३. कूर्मविभाग एवं नक्षत्र-ग्रह भक्ति", "नक्षत्रग्रहभक्तिः"),
    GRAHA_YUDDHA_GARBHA("GRAHA_YUDDHA_GARBHA", "4. Planetary War & Cosmic Ecology", "४. ग्रहयुद्ध एवं गर्भाधान-प्रवर्षण", "ग्रहयुद्धगर्भाधानम्"),
    VASTU_DAKARGALA("VASTU_DAKARGALA", "5. Vastu-Vidya, Dakargala & Trees", "५. वास्तुविद्या, दकार्गल एवं वृक्षायुर्वेद", "वास्तुदकार्गलम्"),
    PURUSHA_MAHAPURUSHA("PURUSHA_MAHAPURUSHA", "6. Purusha Lakshana & Mahapurusha", "६. पुरुषलक्षण एवं पञ्चमहापुरुष", "महापुरुषलक्षणम्"),
    RATNA_PARIKSHA("RATNA_PARIKSHA", "7. Ratna-Pariksha (Sacred Gemology)", "७. रत्नपरीक्षा (नवरत्न विज्ञान)", "रत्नपरीक्षा"),
    SHAKUNA_GOCHARA("SHAKUNA_GOCHARA", "8. Shakuna, Nakshatra-Jataka & Gochara", "८. शाकुन, नक्षत्र-जातक एवं गोचर", "नक्षत्रजातकगोचरः");

    val title: String
        get() = "$labelHindi • $labelEnglish"
}

object BrihatSamhitaCanonicalCorpus {

    fun getSeedVerses(): List<BrihatSamhitaShlokaEntity> = listOf(
        // 1. Adhyayas 1–2 — Upanayana & Samvatsara-Sutra (Daivajna Qualifications & Tri-Skandha Jyotish)
        BrihatSamhitaShlokaEntity(
            vibhagaCode = "GRAHA_CHARA",
            chapterNumber = 2,
            verseReference = "Brihat Samhita • Adhyayas 1–2 • Shlokas 1–9",
            domainCategory = BrihatSamhitaDomainFilter.DAIVAJNA_TANTRA.code,
            titleSanskrit = "अध्यायः १–२ • उपनयनाध्यायः एवं सांवत्सरसूत्राध्यायः (त्रिस्कन्धज्योतिषम्)",
            titleHindi = "अध्याय १–२ • मंगलाचरण, दैवज्ञ लक्षण एवं त्रिस्कन्ध ज्योतिष (तन्त्र, होरा, संहिता)",
            titleEnglish = "Chapters 1–2 • Invocation to Surya, Qualifications of the Astrologer & Tri-Skandha Jyotish",
            shlokaSanskrit = """
                जयति जगतः प्रसूतिर्विश्वात्मा सहजभूषणं नभसः ।
                द्रुतकनकसदृशदशशत मयूखमालाचितः सविता ॥ १.१ ॥
                ज्योतिःशास्त्रमनेकभेदविषयं स्कन्धत्रयाधिष्ठितं
                तत्कात्स्न्योनपनेयमाह मुनिभिः संक्षेपतो वक्ष्यते ।
                अप्रत्यक्षमिदं निमित्तमथवा प्रत्यक्षमेवंविधं
                नादैवज्ञसमोऽस्ति कश्चिदवनीनाथस्य सन्मन्त्रिणाम् ॥ २.४ ॥
                IAST: jayati jagataḥ prasūtir viśvātmā sahajabhūṣaṇaṁ nabhasaḥ |
                drutakanakasadṛśadaśaśata mayūkhamālācitaḥ savitā || 1.1 ||
                jyotiḥśāstram anekabhedaviṣayaṁ skandhatrayādhiṣṭhitaṁ...
            """.trimIndent(),
            arthHindi = """
                हिन्दी अनुवाद एवं भावार्थ:
                आचार्य वराहमिहिर भगवान् सूर्य (सविता) को प्रणाम करते हुए बृहत्संहिता का आरम्भ करते हैं — "संसार के उत्पादक, विश्वात्मा, आकाश के स्वाभाविक आभूषण तथा पिघले हुए स्वर्ण के समान सहस्र किरणों की माला से सुशोभित भगवान् सूर्य सर्वोत्कृष्ट हैं।" (१.१)
                ज्योतिष शास्त्र अनेक विषयों से युक्त तथा तीन स्कन्धों (१. तन्त्र/गणित — ग्रहगति एवं खगोल, २. होरा/जातक — जन्मकुण्डली फलित, ३. संहिता — गोचर, नक्षत्रव्यूह, वास्तु, रत्न, शकुन एवं मेदिनी ज्योतिष) में प्रतिष्ठित है। जिस प्रकार अन्धकार में बिना दीपक के कुछ नहीं दिखता, उसी प्रकार दैवज्ञ (ज्योतिषी) के बिना मनुष्य का मार्ग अन्धकारमय है।
            """.trimIndent(),
            meaningEnglish = """
                English Translation & Classical Commentary:
                Acharya Varahamihira opens the Brihat Samhita with a majestic hymn to Savita (the Sun God): "Victory to the Sun, the generator of the universe, the Soul of all beings, the natural ornament of the firmament, garlanded with a thousand rays resplendent like molten gold!" (1.1)
                In Chapter 2 (Samvatsara-Sutra), he defines Jyotish Shastra as resting upon Three Pillars (Tri-Skandha):
                1. Tantra (Ganita): Mathematical astronomy, planetary longitudes, Sphutas, and eclipse computation.
                2. Hora (Jataka): Natal horoscopy, Lagna, Vargas, Yogas, and Dasha timing.
                3. Samhita: Universal & natural astrology encompassing planetary transits (Gochara), Nakshatra-Bhakti, Vastu-Vidya, Ratna-Pariksha (gemology), Purusha-Lakshana, and Shakuna.
            """.trimIndent(),
            chartRuleKey = "BS_SURYA_TRISKANDHA"
        ),

        // 2. Adhyaya 3 — Aditya-Chara (Solar Motion, Ayana & Seasons)
        BrihatSamhitaShlokaEntity(
            vibhagaCode = "GRAHA_CHARA",
            chapterNumber = 3,
            verseReference = "Brihat Samhita • Adhyaya 3 • Shlokas 1–6",
            domainCategory = BrihatSamhitaDomainFilter.GRAHA_CHARA.code,
            titleSanskrit = "अध्यायः ३ • आदित्यचाराध्यायः (उत्तरायण-दक्षिणायन-सूर्यगतिः)",
            titleHindi = "अध्याय ३ • आदित्यचाराध्याय (सूर्य का उत्तरायण-दक्षिणायन भ्रमण एवं ऋतु प्रभाव)",
            titleEnglish = "Chapter 3 • Aditya-Chara (Solar Motion, Solstices, Ayana & Vitality)",
            shlokaSanskrit = """
                आश्लेषार्धाद्दक्षिणमुत्तरमयनं रवेर्धनिष्ठाद्यम् ।
                नूनं कदाचिदासीद्येनोक्तं पूर्वशास्त्रेषु ॥ ३.१ ॥
                साम्प्रतमयनं सवितुः कर्कटकाद्यं मृगादितश्चान्यत् ।
                उक्ताभावो विकृतिः प्रत्यक्षपरीक्षणैर्व्यक्तिः ॥ ३.२ ॥
                IAST: āśleṣārdhād dakṣiṇam uttaram ayanaṁ raver dhaniṣṭhādyam |
                sāmpratam ayanaṁ savituḥ karkaṭakādyaṁ mṛgāditaś cānyat || 3.1-2 ||
            """.trimIndent(),
            arthHindi = """
                हिन्दी अनुवाद एवं भावार्थ:
                आचार्य वराहमिहिर अयन-चलन (Precession of the Equinoxes) का ऐतिहासिक एवं वैज्ञानिक प्रमाण देते हुए कहते हैं कि प्राचीन वेदांग ज्योतिष काल में सूर्य का दक्षिणायन आश्लेषा के अर्धभाग से और उत्तरायण धनिष्ठा के आदि से होता था; किन्तु वर्तमान काल में उत्तरायण मकर राशि (मृगादि) के प्रारम्भ से तथा दक्षिणायन कर्क राशि (कर्कटादि) के प्रारम्भ से होता है। प्रत्यक्ष वेध (Direct Astronomical Observation) से ही अयन की शुद्धि की जानी चाहिए। कुंडली में सूर्य की अयन-बल (उत्तरायण में चेष्टाबल) और तेजस्विता से जातक के आत्मबल, आरोग्य एवं राजसम्मान का निर्णय होता है।
            """.trimIndent(),
            meaningEnglish = """
                English Translation & Classical Commentary:
                In Aditya-Chara (Ch. 3), Varahamihira records one of the earliest explicit astronomical observations of the Precession of the Equinoxes (Ayanamsa): whereas ancient Vedanga texts placed the solstices at mid-Ashlesha and the start of Dhanishtha, in his era Uttarayana (northward solar course) commenced at 0° Makara (Capricorn) and Dakshinayana at 0° Karkata (Cancer), verified through direct observational instruments (Pratyaksha-Parikshana).
                In natal and Samhita astrology, a Sun endowed with Uttarayana Chestabala and clear directional strength grants radiant vitality, administrative authority, and robust immunity.
            """.trimIndent(),
            chartRuleKey = "BS_ADITYA_CHARA"
        ),

        // 3. Adhyaya 4 — Chandra-Chara (Lunar Motion, Shringonnati & Tara Samagama)
        BrihatSamhitaShlokaEntity(
            vibhagaCode = "GRAHA_CHARA",
            chapterNumber = 4,
            verseReference = "Brihat Samhita • Adhyaya 4 • Shlokas 1–16",
            domainCategory = BrihatSamhitaDomainFilter.GRAHA_CHARA.code,
            titleSanskrit = "अध्यायः ४ • चन्द्रचाराध्यायः (शृङ्गोन्नतिः एवं चन्द्रसंयोगफलम्)",
            titleHindi = "अध्याय ४ • चन्द्रचाराध्याय (चन्द्रमा की गति, पक्षबल, शृंगोन्नति एवं तारा-समागम)",
            titleEnglish = "Chapter 4 • Chandra-Chara (Lunar Motion, Paksha-Bala & Nakshatra Passage)",
            shlokaSanskrit = """
                नित्यमधःस्थस्येन्दोर्भाभिर्भानोः सितं भवत्यर्धम् ।
                स्वच्छाययाऽन्यदसदसत् कुम्भस्येवातपस्थस्य ॥ ४.१ ॥
                सौम्यः सुधाकरो नित्यं शुक्लपक्षे विशेषतः ।
                रोहिणीशकटं भित्त्वा याति चेत्कष्टमादिशेत् ॥ ४.८ ॥
                IAST: nityam adhaḥsthasyendor bhābhir bhānoḥ sitaṁ bhavaty ardham |
                svacchāyayā'nyad asितं kumbhasyevātapasthasya || 4.1 ||
            """.trimIndent(),
            arthHindi = """
                हिन्दी अनुवाद एवं भावार्थ:
                चन्द्रमा की कलाओं (Tithis & Paksha) का वैज्ञानिक कारण स्पष्ट करते हुए वराहमिहिर कहते हैं: "सूर्य से नीचे की कक्षा में स्थित चन्द्रमा का आधा भाग सदैव सूर्य की किरणों से प्रकाशित होकर श्वेत चमकता है और दूसरा आधा भाग अपनी ही छाया के कारण अन्धकारमय रहता है—ठीक धूप में रखे हुए घड़े के समान।" (४.१)
                सूर्य से जैसे-जैसे चन्द्रमा की कोणीय दूरी (१२° प्रति तिथि) बढ़ती है, शुक्लपक्ष में उसका पक्षबल (Paksha-Bala) बढ़ता है। शुभ ग्रहों (बुध, गुरु, शुक्र) से युक्त या दृष्ट तथा पूर्ण पक्षबली चन्द्रमा मानसिक प्रसन्नता, ऐश्वर्य और लोक-प्रियता प्रदान करता है।
            """.trimIndent(),
            meaningEnglish = """
                English Translation & Classical Commentary:
                Varahamihira explains the astrophysical cause of lunar phases (Tithis): "Situated in an orbit below the Sun, half of the Moon's sphere is perpetually illuminated by solar rays while the other half remains dark in its own shadow, just like a water jar placed in sunlight." (4.1)
                As the Moon separates from the Sun by 12° per Tithi during Shukla Paksha (waxing fortnight), its Paksha-Bala (lunar digital strength) increases. In a natal chart, the Moon's Tithi, Janma Nakshatra, and benefic aspects govern emotional resilience, public favor, and Soma-rasa vitality.
            """.trimIndent(),
            chartRuleKey = "BS_CHANDRA_CHARA"
        ),

        // 4. Adhyaya 5 — Rahu-Chara (Scientific Eclipse Theory & Nodal Impact)
        BrihatSamhitaShlokaEntity(
            vibhagaCode = "GRAHA_CHARA",
            chapterNumber = 5,
            verseReference = "Brihat Samhita • Adhyaya 5 • Shlokas 8–18",
            domainCategory = BrihatSamhitaDomainFilter.GRAHA_CHARA.code,
            titleSanskrit = "अध्यायः ५ • राहुचाराध्यायः (सूर्यचन्द्रग्रहणतत्त्वम् एवं पर्वफलम्)",
            titleHindi = "अध्याय ५ • राहुचाराध्याय (सूर्य-चन्द्र ग्रहण का खगोलीय सिद्धांत एवं राहु-केतु फल)",
            titleEnglish = "Chapter 5 • Rahu-Chara (Astronomical Cause of Eclipses & Nodal Axis)",
            shlokaSanskrit = """
                भूच्छायायां स्वग्रहणे भास्करंर्कग्रहे विशति चन्द्रः ।
                प्रग्रहणमतः पश्चान्नेन्दोर्भानोश्च पूर्वार्धात् ॥ ५.८ ॥
                एवमुपरागकारणं उक्तं मिहिरेण शास्त्रदृष्ट्या च ।
                जन्मर्क्षे यावत्स्थो राहुः पीडां करोति तावत्सः ॥ ५.१३ ॥
                IAST: bhūcchāyāyāṁ svagrahaṇe bhāskaram arkagrahe viśati candraḥ |
                pragrahaṇam ataḥ paścān nendor bhānoś ca pūrvārdhāt || 5.8 ||
            """.trimIndent(),
            arthHindi = """
                हिन्दी अनुवाद एवं भावार्थ:
                राहुचाराध्याय में आचार्य वराहमिहिर पौराणिक कथाओं से ऊपर उठकर ग्रहण का विशुद्ध खगोलीय सिद्धांत प्रतिपादित करते हैं: "चन्द्रग्रहण के समय चन्द्रमा पृथ्वी की विशाल छाया (भूच्छाया) में प्रवेश करता है, और सूर्यग्रहण के समय चन्द्रमा नीचे से आकर सूर्य के बिम्ब को ढक लेता है।" (५.८)
                राहु और केतु क्रान्तिवृत्त (Ecliptic) और चन्द्रकक्षा के दो सम्पात-बिन्दु (Nodes) हैं। जन्मकुण्डली में राहु-केतु जिस राशि एवं भाव की धुरी (Nodal Axis) पर स्थित होते हैं, अथवा सूर्य/चन्द्रमा के जितने समीप होते हैं, उस भाव में तीव्र प्रारब्ध, शोध और आकस्मिक परिवर्तन उत्पन्न करते हैं।
            """.trimIndent(),
            meaningEnglish = """
                English Translation & Classical Commentary:
                In Rahu-Chara (Ch. 5), Varahamihira states the exact scientific cause of eclipses: "In a lunar eclipse, the Moon enters the shadow of the Earth (Bhu-Chhaya); in a solar eclipse, the Moon enters the solar disc and obscures it from view." (5.8)
                Rahu and Ketu are the ascending and descending lunar nodes (Sampata-Bindus) where the Moon's orbit intersects the ecliptic. In horoscopy and transit (Gochara), Rahu and Ketu's axis across the houses and their proximity to the luminaries indicate areas of intense karmic acceleration, unconventional breakthroughs, and spiritual awakening.
            """.trimIndent(),
            chartRuleKey = "BS_RAHU_CHARA"
        ),

        // 5. Adhyayas 6–7 — Bhauma-Chara & Budha-Chara (Mars Retrograde & Mercury Motion)
        BrihatSamhitaShlokaEntity(
            vibhagaCode = "GRAHA_CHARA",
            chapterNumber = 6,
            verseReference = "Brihat Samhita • Adhyayas 6–7 • Shlokas 1–14",
            domainCategory = BrihatSamhitaDomainFilter.GRAHA_CHARA.code,
            titleSanskrit = "अध्यायः ६–७ • भौमचाराध्यायः एवं बुधचाराध्यायः (वक्रगतिः एवं उदयास्तः)",
            titleHindi = "अध्याय ६–७ • भौमचार एवं बुधचार (मंगल की वक्र गति एवं बुध का उदयास्त विवेचन)",
            titleEnglish = "Chapters 6–7 • Bhauma-Chara & Budha-Chara (Mars Retrograde & Mercury's Gait)",
            shlokaSanskrit = """
                वक्री कुजः स्वभवने शुभकृन्नराणां
                तुङ्गेऽपि वा बल्युतो जयदः प्रदिष्टः ।
                प्रायेण सूर्यतनयोऽर्कसमीपचारी
                प्रज्ञापटुत्वममलां च मतिं ददाति ॥ ६.३, ७.२ ॥
                IAST: vakrī kujaḥ svabhavane śubhakṛn narāṇāṁ
                tuṅge'pi vā balayuto jayadaḥ pradiṣṭaḥ |
                prāyeṇa sūryatanayo'rkasamīpacārī prajñāpaṭutvam amalāṁ ca matiṁ dadāti ||
            """.trimIndent(),
            arthHindi = """
                हिन्दी अनुवाद एवं भावार्थ:
                मंगल (भौम) के ५ प्रकार के वक्र-मुखों (उष्ण, अश्रुमुख, व्याल आदि) और बुध की ७ गतियों (प्राकृत, मिश्र, संक्षिप्त, तीक्ष्ण, योगान्त, घोर, पापा) का वर्णन करते हुए वराहमिहिर कहते हैं कि स्वराशि (मेष/वृश्चिक) या उच्च (मकर) का बली मंगल जातक को अदम्य साहस, भूमि-लाभ और विजय देता है। वहीं सूर्य के समीप चलने वाला बुध जब अस्त-दोष से मुक्त एवं शुभ युक्त होता है, तब तीक्ष्ण प्रज्ञा, वाक्-पटुता, गणित और व्यापारिक कौशल प्रदान करता है।
            """.trimIndent(),
            meaningEnglish = """
                English Translation & Classical Commentary:
                In Chapters 6 and 7, Varahamihira classifies the retrograde loops (Vakra-Gati) of Mars and the seven orbital gaits (Gatis) of Mercury as it oscillates near the Sun.
                A dignified Mars in Aries, Scorpio, or Capricorn (or endowed with Digbala in the 10th house) bestows executive courage, technical mastery, and victory in competition. Mercury—when well-placed or forming Budhaditya Yoga—grants analytical brilliance, eloquence, commercial acumen, and mastery over Shastras.
            """.trimIndent(),
            chartRuleKey = "BS_BHAUMA_BUDHA"
        ),

        // 6. Adhyaya 8 — Brihaspati-Chara (60-Year Jovian Samvatsara Cycle)
        BrihatSamhitaShlokaEntity(
            vibhagaCode = "GRAHA_CHARA",
            chapterNumber = 8,
            verseReference = "Brihat Samhita • Adhyaya 8 • Shlokas 1–27",
            domainCategory = BrihatSamhitaDomainFilter.GRAHA_CHARA.code,
            titleSanskrit = "अध्यायः ८ • बृहस्पतिचाराध्यायः (षष्टिसंवत्सरचक्रम् — प्रभवादि-अक्षयान्तम्)",
            titleHindi = "अध्याय ८ • बृहस्पतिचाराध्याय (देवगुरु बृहस्पति का ६०-वर्षीय संवत्सर चक्र एवं द्वादश-वर्षीय युग)",
            titleEnglish = "Chapter 8 • Brihaspati-Chara (The 60-Year Jovian Samvatsara Cycle & Guru Transit)",
            shlokaSanskrit = """
                भानोरपक्रमवशाद् गमनेन तस्य
                संवत्सराः स्युर्गुरोर्नक्षत्रचारतः ।
                प्रभवादिः षष्टिरियं द्वादशयुगभाजितैर्वर्षैः
                सौम्यैश्चरन् बृहस्पतिरायुःश्रीवृद्धिदो जगतः ॥ ८.१-२ ॥
                IAST: bhānor apakramavaśād gamanena tasya saṁvatsarāḥ syur guror nakṣatracārataḥ |
                prabhavādiḥ ṣaṣṭir iyaṁ dvādaśayugabhājitair varṣaiḥ || 8.1-2 ||
            """.trimIndent(),
            arthHindi = """
                हिन्दी अनुवाद एवं भावार्थ:
                देवगुरु बृहस्पति के नक्षत्र-भ्रमण (प्रति राशि लगभग १ वर्ष) से १२-वर्षीय गुरु-युग तथा ५ युगों का ६०-वर्षीय संवत्सर चक्र (प्रभव, विभव, शुक्ल, प्रमोद, प्रजापति... से अक्षय तक) निर्मित होता है। वराहमिहिर कहते हैं कि बृहस्पति जब अपनी शुभ गति से जन्मराशि से २, ५, ७, ९ और ११वें भाव में गोचर करते हैं अथवा जन्मकुण्डली में केन्द्र/त्रिकोण में स्थित होते हैं, तब वे ज्ञान, संतान, धर्म, प्रतिष्ठा और आर्थिक समृद्धि का विस्तार करते हैं।
            """.trimIndent(),
            meaningEnglish = """
                English Translation & Classical Commentary:
                In Brihaspati-Chara (Ch. 8), Varahamihira expounds the 60-Year Jovian Samvatsara Cycle (divided into 12-year Yugas of 5 years each, governed by Vishnu, Brihaspati, Indra, Agni, Tvashta, etc., from Prabhava to Akshaya) based on Jupiter's sidereal motion through the Nakshatras.
                In both natal horoscopy and Gochara, Brihaspati (Jupiter) is the supreme Jeeva Karaka: its placement in Kendra/Trikona or transit through the 2nd, 5th, 7th, 9th, and 11th houses from the natal Moon brings wisdom, grace, progeny, and expansion of fortune.
            """.trimIndent(),
            chartRuleKey = "BS_BRIHASPATI_CHARA"
        ),

        // 7. Adhyayas 9–10 — Shukra-Chara & Shanaishchara-Chara (Venus Vithis & Saturn's 30-Year Cycle)
        BrihatSamhitaShlokaEntity(
            vibhagaCode = "GRAHA_CHARA",
            chapterNumber = 9,
            verseReference = "Brihat Samhita • Adhyayas 9–10 • Shlokas 1–21",
            domainCategory = BrihatSamhitaDomainFilter.GRAHA_CHARA.code,
            titleSanskrit = "अध्यायः ९–१० • शुक्रचाराध्यायः एवं शनैश्चरचाराध्यायः (नववीथयः एवं शनिनक्षत्रचारः)",
            titleHindi = "अध्याय ९–१० • शुक्रचार (नववीथी विज्ञान) एवं शनैश्चरचार (शनि का ३०-वर्षीय राशि/नक्षत्र भ्रमण)",
            titleEnglish = "Chapters 9–10 • Shukra-Chara (Nine Celestial Vithis of Venus) & Shanaishchara-Chara (Saturn's Cycle)",
            shlokaSanskrit = """
                नागगजैरावतवृषगोऽजमृगवैश्वानराम्बुवीथीषु ।
                चरति भृगुसुतः क्रमशो नक्षत्रैस्त्रिभिरुदग्दक्षिणः ॥ ९.१ ॥
                सप्तविंशतिभानां तु चारं सूर्यसुतश्चरन् ।
                त्रिंशदब्दैर्नृणां कर्मपाकं दिशति निश्चयात् ॥ १०.१ ॥
                IAST: nāgagajairāvatavṛṣago'jamṛgavaiśvānarāmbuvīthīṣu |
                carati bhṛgusutaḥ kramaśo... saptaviṁśatibhānāṁ tu cāraṁ sūryasutaś caran ||
            """.trimIndent(),
            arthHindi = """
                हिन्दी अनुवाद एवं भावार्थ:
                अध्याय ९ में वराहमिहिर शुक्र के भ्रमण-पथ को ९ वीथियों (नागवीथी, गजवीथी, ऐरावतवीथी, वृषभवीथी, गोवीथी, अजवीथी, मृगवीथी, अग्निवीथी और अम्बुवीथी — प्रत्येक में ३ नक्षत्र) में विभाजित करते हैं। उत्तर की वीथियों (नाग, गज, ऐरावत) में शुक्र का भ्रमण अत्यन्त समृद्धिदायक माना गया है।
                अध्याय १० (शनैश्चरचार) में शनि के २७ नक्षत्रों व १२ राशियों में ३०-वर्षीय भ्रमण का फल वर्णित है। जन्मराशि से ३, ६ और ११वें भाव में शनि का गोचर विजय व लाभ देता है, जबकि १२, १, २ में साढ़ेसाती के माध्यम से कर्म-शोधन व अनुशासन सिखाता है।
            """.trimIndent(),
            meaningEnglish = """
                English Translation & Classical Commentary:
                In Shukra-Chara (Ch. 9), Varahamihira divides the 27 Nakshatras into Nine Celestial Lanes (Nava-Vithis: Naga, Gaja, Airavata, Vrishabha, Go, Aja, Mriga, Agni, and Ambu Vithi). Venus moving through the northern Vithis brings abundant prosperity, artistic refinement, and harmonious relationships.
                In Shanaishchara-Chara (Ch. 10), he details Saturn's 30-year sidereal revolution (~2.5 years per Rasi). Saturn in Upachaya houses (3rd, 6th, 11th from Lagna or Moon) grants enduring achievement, while its passage across the 12th, 1st, and 2nd lunar signs (Sade Sati) forged karmic maturity and resilience.
            """.trimIndent(),
            chartRuleKey = "BS_SHUKRA_SHANI_CHARA"
        ),

        // 8. Adhyaya 14 — Kurma-Vibhaga (Ninefold Directional & Geographical Mapping of 27 Nakshatras)
        BrihatSamhitaShlokaEntity(
            vibhagaCode = "SAMHITA_VASTU",
            chapterNumber = 14,
            verseReference = "Brihat Samhita • Adhyaya 14 • Shlokas 1–33",
            domainCategory = BrihatSamhitaDomainFilter.NAKSHATRA_BHAKTI.code,
            titleSanskrit = "अध्यायः १४ • कूर्मविभागाध्यायः (नक्षत्रदिग्विभागः — प्रागादि-अष्टदिशाः)",
            titleHindi = "अध्याय १४ • कूर्मविभागाध्याय (२७ नक्षत्रों का ९ दिशाओं एवं भू-मण्डल में विभाजन)",
            titleEnglish = "Chapter 14 • Kurma-Vibhaga (Ninefold Directional & Geographical Mapping of the 27 Nakshatras)",
            shlokaSanskrit = """
                नक्षत्रैर्वर्गैर्दिशो विभक्ताः कृत्तिकादिभिः क्रमशः ।
                मध्ये प्रदक्षिणक्रमेण पूर्वं ततोऽग्निकोणादिः ॥ १४.१ ॥
                कृत्तिका-रोहिणी-मृगशिरसो मध्यदेशे, आर्द्रादि-त्रयं प्राच्याम्,
                मघादि आग्नेय्याम्, हस्तचित्रास्वाती दक्षिणायाम् ॥ १४.२-४ ॥
                IAST: nakṣatrair vargair diśo vibhaktāḥ kṛttikādibhiḥ kramaśaḥ |
                madhye pradakṣiṇakrameṇa pūrvaṁ tato'gnikoṇādiḥ || 14.1 ||
            """.trimIndent(),
            arthHindi = """
                हिन्दी अनुवाद एवं भावार्थ:
                कूर्मविभागाध्याय में आचार्य वराहमिहिर कृत्तिका से लेकर रेवती तक के २७ नक्षत्रों को ३-३ के ९ वर्गों में बाँटकर मध्यभाग तथा ८ दिशाओं (पूर्व, आग्नेय, दक्षिण, नैऋत्य, पश्चिम, वायव्य, उत्तर, ईशान) में स्थापित करते हैं:
                • मध्य: कृत्तिका, रोहिणी, मृगशिरा • पूर्व: आर्द्रा, पुनर्वसु, पुष्य • आग्नेय: आश्लेषा, मघा, पूर्वाफाल्गुनी • दक्षिण: उत्तराफाल्गुनी, हस्त, चित्रा • नैऋत्य: स्वाती, विशाखा, अनुराधा • पश्चिम: ज्येष्ठा, मूल, पूर्वाषाढ़ा • वायव्य: उत्तराषाढ़ा, श्रवण, धनिष्ठा • उत्तर: शतभिषा, पूर्वाभाद्रपद, उत्तराभाद्रपद • ईशान: रेवती, अश्विनी, भरणी। इससे जातक की भाग्योदय दिशा का सटीक ज्ञान होता है।
            """.trimIndent(),
            meaningEnglish = """
                English Translation & Classical Commentary:
                In Kurma-Vibhaga (Ch. 14), Varahamihira maps the 27 Nakshatras in triads of 3 across the Center and the Eight Cardinal/Ordinal Directions (Pradakshina clockwise order starting from Krittika):
                • Center: Krittika, Rohini, Mrigashira • East: Ardra, Punarvasu, Pushya • Southeast: Ashlesha, Magha, Purva Phalguni • South: Uttara Phalguni, Hasta, Chitra • Southwest: Swati, Vishakha, Anuradha • West: Jyeshtha, Mula, Purva Ashadha • Northwest: Uttara Ashadha, Shravana, Dhanishtha • North: Shatabhisha, Purva Bhadrapada, Uttara Bhadrapada • Northeast: Revati, Ashwini, Bharani.
                This Kurma Chakra reveals the auspicious geographical directions for a native's career, travel, and residence based on their Janma Nakshatra.
            """.trimIndent(),
            chartRuleKey = "BS_KURMA_VIBHAGA"
        ),

        // 9. Adhyaya 15 — Nakshatra-Bhakti (Vocations & Significations of All 27 Nakshatras)
        BrihatSamhitaShlokaEntity(
            vibhagaCode = "SAMHITA_VASTU",
            chapterNumber = 15,
            verseReference = "Brihat Samhita • Adhyaya 15 • Shlokas 1–31",
            domainCategory = BrihatSamhitaDomainFilter.NAKSHATRA_BHAKTI.code,
            titleSanskrit = "अध्यायः १५ • नक्षत्रभक्त्यध्यायः (अश्विन्यादि-सप्तविंशतिनक्षत्रकारकत्वम्)",
            titleHindi = "अध्याय १५ • नक्षत्रभक्त्यध्याय (२७ नक्षत्रों के अधिदेवता, कार्यक्षेत्र, स्वभाव एवं कर्म-अधिकार)",
            titleEnglish = "Chapter 15 • Nakshatra-Bhakti (Deities, Vocations & Karmic Domains of the 27 Nakshatras)",
            shlokaSanskrit = """
                अश्विन्यां तुरगैश्चिकित्सकगणाः प्राज्ञाइच रूप्यान्विताः
                भरण्यां निशिताः स्थिराश्च कृषका रोहिण्यां सुव्रताः ।
                पुष्ये धार्मिकभूपमन्त्रिण इह श्रवणे श्रुतज्ञाः सदा
                रेवत्यां जलजातरत्नधनिनो नक्षत्रभक्तिः स्मृता ॥ १५.१-२५ ॥
                IAST: aśvinyāṁ turagaiś cikitsakagaṇāḥ prājñāś ca rūpyānvitāḥ...
                puṣye dhārmikabhūpamantriṇa iha śravaṇe śrutajñāḥ sadā ||
            """.trimIndent(),
            arthHindi = """
                हिन्दी अनुवाद एवं भावार्थ:
                अध्याय १५ (नक्षत्रभक्ति) में वराहमिहिर प्रत्येक नक्षत्र के अधीन आने वाले व्यवसायों, गुणों और व्यक्तियों का सूक्ष्म वर्णन करते हैं:
                • अश्विनी: चिकित्सक, अश्व/वाहन विशेषज्ञ, तेजस्वी • रोहिणी: स्थिर बुद्धि, कृषि-वाणिज्य व कला प्रेमी • पुनर्वसु/पुष्य: विद्वान, धर्मात्मा, राजमन्त्री, शिक्षक • मघा/पूर्वाफाल्गुनी: प्रशासन, नेतृत्व, कला व ऐश्वर्य • हस्त/चित्रा: शिल्प, वास्तुकला, रत्न व तकनीकी कौशल • अनुराधा/ज्येष्ठा: कूटनीति, संगठन व रक्षा • मूल/श्रवण/धनिष्ठा: अनुसंधान, वेद-शास्त्र, संगीत व वैश्विक ख्याति • उत्तराभाद्रपद/रेवती: आध्यात्मिक ज्ञान, सामुद्रिक व्यापार व परोपकार।
            """.trimIndent(),
            meaningEnglish = """
                English Translation & Classical Commentary:
                In Nakshatra-Bhakti (Ch. 15), Varahamihira catalogs the specific human vocations, psychological gifts, and worldly domains governed by each of the 27 Nakshatras from Ashwini to Revati:
                • Ashwini: Physicians, healers, transport & rapid pioneers • Rohini: Agriculture, commerce, artistic creation & stability • Pushya: Ministers, counselors, righteous leaders & scholars • Magha: Royal administration, heritage & authority • Hasta/Chitra: Craftsmen, architects, designers, engineers & gemologists • Anuradha/Jyeshtha: Diplomats, strategists & executives • Shravana/Dhanishtha: Learned scholars, communicators & musicians • Revati: International commerce, wealth & spiritual guidance.
            """.trimIndent(),
            chartRuleKey = "BS_NAKSHATRA_BHAKTI"
        ),

        // 10. Adhyaya 16 — Graha-Bhakti-Yoga (Planetary Jurisdictions & Archetypes)
        BrihatSamhitaShlokaEntity(
            vibhagaCode = "SAMHITA_VASTU",
            chapterNumber = 16,
            verseReference = "Brihat Samhita • Adhyaya 16 • Shlokas 1–42",
            domainCategory = BrihatSamhitaDomainFilter.NAKSHATRA_BHAKTI.code,
            titleSanskrit = "अध्यायः १६ • ग्रहभक्तियोगाध्यायः (सूर्यादिनवग्रहाधिकारक्षेत्राणि)",
            titleHindi = "अध्याय १६ • ग्रहभक्तियोगाध्याय (सूर्यादि नवग्रहों के अधिकार-क्षेत्र, धातु, वर्ग एवं आजीविका)",
            titleEnglish = "Chapter 16 • Graha-Bhakti-Yoga (Jurisdictions, Vocations & Archetypes of the Nine Grahas)",
            shlokaSanskrit = """
                भानुर्नृपप्रवरवैद्यसुवर्णकारान्
                चन्द्रो द्विजान् सलिलजानि च भूषणानि ।
                भौमः चमूपतिसुवर्णकृताग्निजीवान्
                ज्ञः शिल्पकाव्यगणितज्ञकलाविदश्च ॥ १६.१-१८ ॥
                गुरुर्द्विजेन्द्रनृपमन्त्रिधर्मशीलाञ्
                छुक्रः कलायुवतिरत्नसुगन्धवस्त्रम् ।
                सौरिः कृषीवललोहकारवृद्धान् ॥ १६.२०-३५ ॥
                IAST: bhānur nṛpapravaravaidyasuvarṇakārān candro dvijān salilajāni ca bhūṣaṇāni |
                bhaumaḥ camūpatisuvarṇakṛtāgnijīvān jñaḥ śilpakāvyagaṇitajñakalāvidaś ca ||
            """.trimIndent(),
            arthHindi = """
                हिन्दी अनुवाद एवं भावार्थ:
                ग्रहभक्तियोगाध्याय में वराहमिहिर बताते हैं कि कौन-सा ग्रह समाज के किस वर्ग, व्यवसाय और तत्त्व का स्वामी है:
                • सूर्य: राजा, राष्ट्राध्यक्ष, उच्चाधिकारी, चिकित्सक, सुवर्ण एवं तेजस्वी नेतृत्व।
                • चन्द्रमा: जलीय पदार्थ, मोती, कृषि, औषधि, माता एवं जनसम्पर्क।
                • मंगल: सेनापति, रक्षा, अग्नि-ऊर्जा, धातुकर्म, शल्य-चिकित्सा एवं भूमि।
                • बुध: गणितज्ञ, लेखक, अभियन्ता (Engineers), शिल्पकार, ज्योतिषी एवं वाणिज्य।
                • गुरु: न्यायाधीश, दार्शनिक, आचार्य, वित्त-प्रबन्धक एवं धर्मज्ञ।
                • शुक्र: कला, संगीत, वस्त्र, रत्न, सौन्दर्य, चलचित्र एवं विलासिता।
                • शनि: खनिज, लौह-उद्योग, श्रम-संगठन, कृषि एवं दीर्घकालिक सेवा।
            """.trimIndent(),
            meaningEnglish = """
                English Translation & Classical Commentary:
                In Graha-Bhakti-Yoga (Ch. 16), Varahamihira defines the societal, professional, and material jurisdictions of each planet:
                • Sun (Surya): Heads of state, executives, physicians, gold, and sovereign leadership.
                • Moon (Chandra): Pearls, marine wealth, healing herbs, agriculture, hospitality, and public welfare.
                • Mars (Bhauma): Commanders, defense forces, metallurgists, surgeons, energy engineers, and land.
                • Mercury (Budha): Mathematicians, software/data analysts, writers, accountants, diplomats, and traders.
                • Jupiter (Brihaspati): Judges, professors, treasury advisors, spiritual preceptors, and ethicists.
                • Venus (Shukra): Fine arts, luxury goods, gems, textiles, design, cinema, and diplomacy.
                • Saturn (Shani): Mining, heavy industry, real estate infrastructure, agriculture, and disciplined labor.
            """.trimIndent(),
            chartRuleKey = "BS_GRAHA_BHAKTI"
        ),

        // 11. Adhyaya 17 — Graha-Yuddha (Four Types of Planetary War)
        BrihatSamhitaShlokaEntity(
            vibhagaCode = "SAMHITA_VASTU",
            chapterNumber = 17,
            verseReference = "Brihat Samhita • Adhyaya 17 • Shlokas 1–27",
            domainCategory = BrihatSamhitaDomainFilter.GRAHA_YUDDHA_GARBHA.code,
            titleSanskrit = "अध्यायः १७ • ग्रहयुद्धाध्यायः (भेद-उल्लेख-अंशुमर्दन-अपसव्ययुद्धानि)",
            titleHindi = "अध्याय १७ • ग्रहयुद्धाध्याय (ताराग्रहों के ४ प्रकार के युद्ध — भेद, उल्लेख, अंशुमर्दन एवं अपसव्य)",
            titleEnglish = "Chapter 17 • Graha-Yuddha (The Four Modes of Planetary War & Victor Criteria)",
            shlokaSanskrit = """
                वियति चरतां ग्रहाणामुपर्युपर्यात्ममार्गसंस्थानाम् ।
                अतिदूराद् दृग्विषये समतामिव संप्रयातानाम् ॥ १७.१ ॥
                भेदोल्लेखांशुमर्दापसव्यसंज्ञाश्चतुर्विधा युद्धे ।
                उदग्यीयान् स्निग्धो बृहत्तनुर्जयी युद्धे ॥ १७.३-११ ॥
                IAST: viyati caratāṁ grahāṇām upary upary ātmamārgasaṁsthānām...
                bhedollekhāṁśumardāpasavyasaṁjñāś caturvidhā yuddhe || 17.1-11 ||
            """.trimIndent(),
            arthHindi = """
                हिन्दी अनुवाद एवं भावार्थ:
                आचार्य वराहमिहिर स्पष्ट करते हैं कि आकाश में ग्रह अपनी-अपनी अलग कक्षाओं में ऊपर-नीचे भ्रमण करते हैं, किन्तु पृथ्वी से देखने पर जब दो ताराग्रह (मंगल, बुध, गुरु, शुक्र, शनि) १ अंश (1° देशान्तर) के भीतर आ जाते हैं, तब उसे 'ग्रहयुद्ध' कहते हैं। यह ४ प्रकार का होता है:
                १. भेद (Bheda — एक बिम्ब द्वारा दूसरे को ढकना), २. उल्लेख (Ullekha — बिम्बों का स्पर्श), ३. अंशुमर्दन (Amshumardana — किरणों का टकराव), ४. अपसव्य (Apasavya — एक का उत्तर व दूसरे का दक्षिण से गमन)।
                युद्ध में जो ग्रह उत्तर क्रान्ति (Northern Declination) में हो, अधिक कान्तिमान और बड़े बिम्ब वाला हो, वह 'विजयी' (Victor) होता है। शुक्र प्रायः उत्तर या दक्षिण दोनों स्थितियों में बली रहता है।
            """.trimIndent(),
            meaningEnglish = """
                English Translation & Classical Commentary:
                In Graha-Yuddha (Ch. 17), Varahamihira explains that although planets travel in distinct orbital planes at different altitudes, when two Tara-Grahas (Mars, Mercury, Jupiter, Venus, Saturn) come within 1° of ecliptical longitude and close latitude, they enter Planetary War (Graha Yuddha), classified into four types:
                1. Bheda (Occultation), 2. Ullekha (Grazing of rims), 3. Amshumardana (Intermingling of rays), and 4. Apasavya (Passing south/north within 1°).
                The planet with higher northern latitude (Utkrama), brighter lustre, and larger apparent disc emerges as the Victor (Jayi), transferring added strength to its house significations.
            """.trimIndent(),
            chartRuleKey = "BS_GRAHA_YUDDHA"
        ),

        // 12. Adhyayas 21–28 — Garbhadhana, Rohini-Swati-Ashadha Yoga & Cosmic Ecology
        BrihatSamhitaShlokaEntity(
            vibhagaCode = "SAMHITA_VASTU",
            chapterNumber = 21,
            verseReference = "Brihat Samhita • Adhyayas 21–28 • Shlokas 1–19",
            domainCategory = BrihatSamhitaDomainFilter.GRAHA_YUDDHA_GARBHA.code,
            titleSanskrit = "अध्यायः २१–२८ • गर्भाधान-रोहिणीस्वात्याषाढयोगाध्यायाः (मेघगर्भः एवं ऋतुसमृद्धिः)",
            titleHindi = "अध्याय २१–२८ • गर्भाधान, प्रवर्षण एवं रोहिणी-स्वाती-आषाढ़ योग (जलतत्त्व एवं समृद्धि विज्ञान)",
            titleEnglish = "Chapters 21–28 • Garbhadhana, Pravarsana & Lunar-Elemental Prosperity Cycles",
            shlokaSanskrit = """
                अन्नं जगतः प्राणाः प्रावृट्कालस्य चान्नमायत्तम् ।
                यस्मादतः परीक्ष्यः प्रावृट्कालः प्रयत्नेन ॥ २१.१ ॥
                सौम्यग्रहदृष्ट्युते चन्द्रमसि जलेश्वरे च बल्युक्ते ।
                भवति सुभिक्षं क्षेमं प्रज्ञासौख्यं च लोकानाम् ॥ २१.१४ ॥
                IAST: annaṁ jagataḥ prāṇāḥ prāvṛṭkālasya cānnam āyattam |
                yasmād ataḥ parīkṣyaḥ prāvṛṭkālaḥ prayatnena || 21.1 ||
            """.trimIndent(),
            arthHindi = """
                हिन्दी अनुवाद एवं भावार्थ:
                "अन्न ही जगत् का प्राण है और अन्न वर्षा-ऋतु के सन्तुलन पर आश्रित है।" (२१.१) वराहमिहिर यहाँ १९५ दिनों के मेघ-गर्भाधान चक्र तथा रोहिणी, स्वाती और आषाढ़ा नक्षत्रों में चन्द्रमा व जलीय ग्रहों (शुक्र, चन्द्र, गुरु) के योग का विश्लेषण करते हैं। व्यक्तिगत कुंडली में भी जल-तत्त्व की राशियों (कर्क, वृश्चिक, मीन) और शुक्र-चन्द्र के बल से जातक के जीवन में भावनात्मक सन्तुलन, रस, सुख-साधन और अन्न-धन की प्रचुरता का विचार किया जाता है।
            """.trimIndent(),
            meaningEnglish = """
                English Translation & Classical Commentary:
                "Food is the life-breath of the world, and food depends upon the seasonal rains; therefore the laws of atmospheric conception must be carefully examined." (21.1)
                Across Chapters 21–28, Varahamihira formulates the 195-day meteorological gestation cycle (Garbhadhana) and the lunar yogas at Rohini, Swati, and Ashadha. In personal horoscopy, the strength of the watery signs (Cancer, Scorpio, Pisces) and the watery planets (Moon and Venus) governs emotional nourishment, liquid assets, domestic peace, and material abundance.
            """.trimIndent(),
            chartRuleKey = "BS_JALA_TATTVA_PROSPERITY"
        ),

        // 13. Adhyayas 47 & 53 — Mayura-Chitraka & Vastu-Vidya (81-Pada Vastu Purusha Mandala)
        BrihatSamhitaShlokaEntity(
            vibhagaCode = "SAMHITA_VASTU",
            chapterNumber = 53,
            verseReference = "Brihat Samhita • Adhyaya 53 • Shlokas 1–68",
            domainCategory = BrihatSamhitaDomainFilter.VASTU_DAKARGALA.code,
            titleSanskrit = "अध्यायः ५३ • वास्तुविद्याध्यायः (वास्तुपुरुषमण्डलम् एवं एकाशीतिपदवास्तुचक्रम्)",
            titleHindi = "अध्याय ५३ • वास्तुविद्याध्याय (वास्तुपुरुष मण्डल, ८१-पद चक्र एवं लग्नानुसार गृह-दिशा निर्णय)",
            titleEnglish = "Chapter 53 • Vastu-Vidya (The 81-Pada Vastu Purusha Mandala & Directional Harmony)",
            shlokaSanskrit = """
                वास्तुज्ञानमथातः कमलभवान्मुनिपरम्परयायातम् ।
                क्रियते वराहमिहिरेण दैवविदां प्रीतये स्पष्टम् ॥ ५३.१ ॥
                ईशानकोणशिरसं नैऋत्ये पादसंस्थितं पुरुषम् ।
                एकाशीतिपदेऽस्मिन् ब्रह्मा मध्ये सदा पूज्यः ॥ ५३.२-५१ ॥
                IAST: vāstujñānam athātaḥ kamalabhavān muniparamparayāyātam |
                īśānakoṇaśirasaṁ naiṛtye pādasaṁsthitaṁ puruṣam || 53.1-51 ||
            """.trimIndent(),
            arthHindi = """
                हिन्दी अनुवाद एवं भावार्थ:
                वास्तुविद्याध्याय में आचार्य वराहमिहिर ब्रह्मा से मुनि-परम्परा द्वारा प्राप्त वास्तुशास्त्र का प्रतिपादन करते हैं:
                • वास्तुपुरुष का सिर ईशान कोण (North-East) में, चरण नैऋत्य कोण (South-West) में तथा नाभि/हृदय मध्य के ९ पदों में स्थित 'ब्रह्मस्थान' में होता है।
                • ८१-पद (9×9) आवासीय वास्तुमण्डल और ६४-पद (8×8) मन्दिर/प्रासाद वास्तुमण्डल में ४५ देवता निवास करते हैं।
                • जन्मलग्न और राशि के तत्त्व व स्वामी के अनुसार ईशान में पूजा/ध्यान, पूर्व में मुख्य आलोक, आग्नेय में अग्नि-कार्य, नैऋत्य में स्थायित्व और मध्य ब्रह्मस्थान को खुला व पवित्र रखने से गृह में आरोग्य, लक्ष्मी और शांति का वास होता है।
            """.trimIndent(),
            meaningEnglish = """
                English Translation & Classical Commentary:
                In Vastu-Vidya (Ch. 53)—the foundational classical treatise on Indian architecture—Varahamihira presents the 81-Pada (9×9 residential) and 64-Pada (8×8 sacred/temple) Vastu Purusha Mandala:
                • The Cosmic Vastu Purusha lies with his head in the Northeast (Ishana), feet in the Southwest (Nairitya), and heart at the central 9-square Brahmasthana ruled by Brahma.
                • Forty-five Vedic deities preside over the inner and outer Padas. Aligning one's workspace and home entrance with the directional lord of one's Lagna and strongest Kendra planet harmonizes environmental Prana with natal destiny.
            """.trimIndent(),
            chartRuleKey = "BS_VASTU_VIDYA"
        ),

        // 14. Adhyayas 54–55 — Dakargala & Vrikshayurveda (Hydrology & Sacred Nakshatra Flora)
        BrihatSamhitaShlokaEntity(
            vibhagaCode = "SAMHITA_VASTU",
            chapterNumber = 54,
            verseReference = "Brihat Samhita • Adhyayas 54–55 • Shlokas 1–31",
            domainCategory = BrihatSamhitaDomainFilter.VASTU_DAKARGALA.code,
            titleSanskrit = "अध्यायः ५४–५५ • दकार्गलाध्यायः एवं वृक्षायुर्वेदाध्यायः (भूमिजलशिरा एवं शुभवृक्षाः)",
            titleHindi = "अध्याय ५४–५५ • दकार्गल (भूगर्भ जल-शिरा विज्ञान) एवं वृक्षायुर्वेद (पवित्र वृक्ष एवं वनस्पति उपाय)",
            titleEnglish = "Chapters 54–55 • Dakargala (Hydrology) & Vrikshayurveda (Botanical Science & Sacred Trees)",
            shlokaSanskrit = """
                धर्म्यं यशस्यं च वदाम्यतोऽहं दकार्गलं येन जलोपलब्धिः ।
                पुंभिर्यथैवाङ्गगताः शिरास्तथा क्षितावप्यूर्ध्वमधश्च संस्थिताः ॥ ५४.१ ॥
                प्रान्तच्छायाविनिर्मुक्ता न मनोज्ञा जलाशयाः ।
                यस्मादतो जलप्रान्तेष्वारामान् विनिवेशयेत् ॥ ५५.१ ॥
                IAST: dharmyaṁ yaśasyaṁ ca vadāmy ato'haṁ dakārgalaṁ yena jalopalabdhiḥ |
                puṁbhir yathaivāṅgagatāḥ śirās tathā kṣitāv apy ūrdhvam adhaś ca saṁsthitāḥ || 54.1 ||
            """.trimIndent(),
            arthHindi = """
                हिन्दी अनुवाद एवं भावार्थ:
                "जिस प्रकार मनुष्य के शरीर में रक्तवाहिनी शिराएँ (Veins) व्याप्त हैं, उसी प्रकार पृथ्वी के भीतर भी ऊर्ध्व और अधोगामी जल-शिराएँ (Subterranean Aquifers) प्रवाहित होती हैं।" (५४.१)
                अध्याय ५५ (वृक्षायुर्वेद) में वराहमिहिर अशोक, पुन्नाग, शिरीष, बिल्व, अश्वत्थ (पीपल), वट, आम्र और नीम आदि वृक्षों के रोपण, मृदा-संस्कार और औषधीय/आध्यात्मिक महत्त्व का वर्णन करते हैं। जन्म नक्षत्र के आराध्य वृक्ष (Nakshatra Vriksha) का रोपण एवं संवर्धन सर्वोत्तम पर्यावरण-सम्मत वैदिक ग्रह-शांति उपाय है।
            """.trimIndent(),
            meaningEnglish = """
                English Translation & Classical Commentary:
                "Just as veins run throughout the human body, so too do subterranean water veins course higher and lower within the Earth." (54.1)
                In Dakargala (Ch. 54) and Vrikshayurveda (Ch. 55), Varahamihira pioneers hydrogeology and botanical ecology—explaining how surface flora, soil color, and ant-hills reveal underground aquifers, and how cultivating sacred trees (Ashoka, Bilva, Ashwattha, Banyan, Neem, Arjuna) purifies the environment and serves as a living Nakshatra remedy (Vriksha-Upaya).
            """.trimIndent(),
            chartRuleKey = "BS_VRIKSHAYURVEDA"
        ),

        // 15. Adhyayas 68–69 — Purusha-Lakshana & Pancha-Mahapurusha Lakshana
        BrihatSamhitaShlokaEntity(
            vibhagaCode = "SAMHITA_VASTU",
            chapterNumber = 69,
            verseReference = "Brihat Samhita • Adhyayas 68–69 • Shlokas 1–40",
            domainCategory = BrihatSamhitaDomainFilter.PURUSHA_MAHAPURUSHA.code,
            titleSanskrit = "अध्यायः ६८–६९ • पुरुषलक्षणाध्यायः एवं पञ्चमहापुरुषलक्षणाध्यायः (हंस-मालव्य-भद्र-रुचक-शशाः)",
            titleHindi = "अध्याय ६८–६९ • पुरुषलक्षण एवं पञ्चमहापुरुष लक्षण (हंस, मालव्य, भद्र, रुचक एवं शश महापुरुष योग)",
            titleEnglish = "Chapters 68–69 • Purusha-Lakshana & The Five Mahapurusha Archetypes (Hamsa to Shasha)",
            shlokaSanskrit = """
                ताराग्रहाः स्वभवने स्वोच्चे वा केन्द्रसंस्थिताः ।
                कुर्वन्ति पञ्च पुरुषान् हंसो मालव्यको भद्रः ॥ ६९.१ ॥
                रुचकः शशश्चेति पञ्चैते महापुरुषाः प्रकीर्तिताः ।
                सत्त्वाधिक्याद् गुणैर्युक्ता राजानो वा तत्समाः ॥ ६९.२ ॥
                IAST: tārāgrahāḥ svabhavane svocce vā kendrasaṁsthitāḥ |
                kurvanti pañca puruṣān haṁso mālavyako bhadraḥ | rucakaḥ śaśaś ceti... || 69.1-2 ||
            """.trimIndent(),
            arthHindi = """
                हिन्दी अनुवाद एवं भावार्थ:
                अध्याय ६९ (पञ्चमहापुरुषलक्षण) में आचार्य वराहमिहिर ५ ताराग्रहों (गुरु, शुक्र, बुध, मंगल, शनि) के स्वराशि या उच्चराशि में होकर केन्द्र (१, ४, ७, १०) में स्थित होने से बनने वाले ५ महापुरुष योगों एवं उनके शारीरिक-मानसिक लक्षणों का वर्णन करते हैं:
                १. हंस महापुरुष (गुरु): सात्त्विक तेज, मधुर स्वर, शास्त्रज्ञ, न्यायप्रिय एवं उदार।
                २. मालव्य महापुरुष (शुक्र): आकर्षक व्यक्तित्व, कला-रत्न प्रेमी, समृद्ध एवं सौम्य।
                ३. भद्र महापुरुष (बुध): प्रखर बुद्धि, वाग्मी, गणित-वाणिज्य-शिल्प में निपुण एवं दीर्घायु।
                ४. रुचक महापुरुष (मंगल): साहसी, सेनानायक/प्रशासक, दृढ़-संकल्प एवं विजयी।
                ५. शश महापुरुष (शनि): संगठनकर्ता, नीतिज्ञ, गम्भीर एवं जनसमूह का नेतृत्व करने वाला।
            """.trimIndent(),
            meaningEnglish = """
                English Translation & Classical Commentary:
                In Pancha-Mahapurusha Lakshana (Ch. 69), Varahamihira delineates the five great human archetypes born when the five Tara-Grahas occupy their own or exaltation sign in a Kendra (1st, 4th, 7th, or 10th house):
                1. Hamsa (Jupiter): Noble bearing, golden complexion, deep love of Dharma and wisdom.
                2. Malavya (Venus): Graceful physique, artistic brilliance, prosperity, and refined charisma.
                3. Bhadra (Mercury): Lion-like poise, intellectual mastery, eloquence, and skill in sciences and commerce.
                4. Ruchaka (Mars): Fearless leadership, athletic vigor, strategic command, and executive triumph.
                5. Shasha (Saturn): Disciplined authority, organizational genius, resilience, and stewardship over large enterprises.
            """.trimIndent(),
            chartRuleKey = "BS_PANCHA_MAHAPURUSHA"
        ),

        // 16. Adhyayas 80–83 — Ratna-Pariksha (Sacred Gemology of Navaratnas)
        BrihatSamhitaShlokaEntity(
            vibhagaCode = "SAMHITA_VASTU",
            chapterNumber = 80,
            verseReference = "Brihat Samhita • Adhyayas 80–83 • Shlokas 1–18",
            domainCategory = BrihatSamhitaDomainFilter.RATNA_PARIKSHA.code,
            titleSanskrit = "अध्यायः ८०–८३ • रत्नपरीक्षाध्यायः (वज्र-मुक्ता-पद्मराग-मरकत-लक्षणम्)",
            titleHindi = "अध्याय ८०–८३ • रत्नपरीक्षाध्याय (हीरा, मोती, माणिक्य, पन्ना आदि रत्नों की गुणवत्ता एवं ग्रह-सम्बन्ध)",
            titleEnglish = "Chapters 80–83 • Ratna-Pariksha (Classical Gemology, Quality Grading & Planetary Gems)",
            shlokaSanskrit = """
                रत्नेन शुभेन नृणां भवति श्रीरायुषो बलस्य च वृद्धिः ।
                दोषवता रत्नेन तु लक्ष्मीरपयाति नश्यति च सौख्यम् ॥ ८०.१ ॥
                स्निग्धं विशुद्धमच्छं गुरु रश्मिवदव्रणं सुसंस्थानम् ।
                रत्नं प्रशस्तमुक्तं ग्रहपीडाशान्तये धार्यम् ॥ ८०.५ ॥
                IAST: ratnena śubhena nṛṇāṁ bhavati śrīr āyuṣo balasya ca vṛddhiḥ...
                snigdhaṁ viśuddham acchaṁ guru raśmivad avraṇaṁ susaṁsthānam || 80.1-5 ||
            """.trimIndent(),
            arthHindi = """
                हिन्दी अनुवाद एवं भावार्थ:
                रत्नपरीक्षा (अध्याय ८०–८३) में आचार्य वराहमिहिर वज्र (हीरा — शुक्र), मुक्ता (मोती — चन्द्रमा), पद्मराग (माणिक्य — सूर्य), और मरकत (पन्ना — बुध) आदि रत्नों की उत्पत्ति, वर्ण, भार और परीक्षा का वैज्ञानिक वर्णन करते हैं:
                "शुभ एवं निर्दोष रत्न धारण करने से मनुष्य की श्री (लक्ष्मी), आयु और बल की वृद्धि होती है। जो रत्न स्निग्ध (चमकदार), विशुद्ध, पारदर्शी, समुचित भार वाला, किरणों से युक्त और दरार/धब्बे (व्रण) से रहित हो, वही ग्रह-पीड़ा शांति व भाग्योदय के लिए धारण करने योग्य है।"
            """.trimIndent(),
            meaningEnglish = """
                English Translation & Classical Commentary:
                Across Chapters 80–83 (Ratna-Pariksha), Varahamihira establishes the classical science of gemology covering Diamond (Vajra — Venus), Pearl (Mukta — Moon), Ruby (Padmaraga — Sun), and Emerald (Marakata — Mercury):
                "An auspicious, flawless gem bestows prosperity, longevity, and vitality upon the wearer. A gem that is smooth, pure, transparent, weighty, radiant with internal fire, free from cracks or inclusions (Avranam), and symmetrical is praised by the sages for planetary propitiation."
            """.trimIndent(),
            chartRuleKey = "BS_RATNA_PARIKSHA"
        ),

        // 17. Adhyayas 86–96 — Shakuna-Shastra (Nimitta, Auspicious Omens & Present-Moment Synchronicity)
        BrihatSamhitaShlokaEntity(
            vibhagaCode = "JATAKA_GOCHARA",
            chapterNumber = 86,
            verseReference = "Brihat Samhita • Adhyaya 86 • Shlokas 1–15",
            domainCategory = BrihatSamhitaDomainFilter.SHAKUNA_GOCHARA.code,
            titleSanskrit = "अध्यायः ८६–९६ • शाकुनाध्यायः (निमित्तज्ञानम् एवं जन्मान्तरकर्मसूचनम्)",
            titleHindi = "अध्याय ८६–९६ • शाकुनाध्याय (शकुन-निमित्त शास्त्र, यात्रा-मुहूर्त एवं प्रारब्ध संकेत)",
            titleEnglish = "Chapters 86–96 • Shakuna-Shastra (Science of Omens, Synchronicity & Electional Nimitta)",
            shlokaSanskrit = """
                अन्यजन्मान्तरकृतं कर्म पुंसां शुभाशुभम् ।
                यत्तस्य शकुनः पाकं निवेदयति गच्छताम् ॥ ८६.५ ॥
                दिग्देशकालबलतः सौम्यग्रहतारकानुकूल्ये च ।
                शकुनः शुभप्रदः स्यात् कार्यारम्भे प्रयाणे वा ॥ ८६.११ ॥
                IAST: anyajanmāntarakṛtaṁ karma puṁsāṁ śubhāśubham |
                yat tasya śakunaḥ pākaṁ nivedayati gacchatām || 86.5 ||
            """.trimIndent(),
            arthHindi = """
                हिन्दी अनुवाद एवं भावार्थ:
                शाकुनाध्याय का प्रसिद्ध दार्शनिक श्लोक है: "मनुष्य द्वारा पूर्वजन्म में किया गया जो शुभ अथवा अशुभ कर्म (प्रारब्ध) है, यात्रा या किसी कार्य के आरम्भ के समय उपस्थित होने वाला 'शकुन' (निमित्त) उसी कर्म के परिपाक (फलीभूत होने) की सूचना देता है।" (८६.५)
                जब ताराबल, चन्द्रबल, होरा और पंचपक्षी अनुकूल हों तथा शुभ निमित्त दिखाई दें, तब आरम्भ किया गया कार्य निश्चय ही सिद्धि को प्राप्त करता है।
            """.trimIndent(),
            meaningEnglish = """
                English Translation & Classical Commentary:
                In Shakuna-Shastra (Ch. 86.5), Varahamihira states the profound philosophical principle unifying natal horoscopy and horary/electional omens (Nimitta):
                "Whatever auspicious or inauspicious karma a person has accumulated in previous lives, the omen (Shakuna) appearing at the commencement of a journey or undertaking announces the ripening (Paka) of that very karma."
                When strong natal Tarabala, Chandrabala, Planetary Hora, and Panchapakshi bio-rhythms converge with favorable directional signs, actions achieve effortless fulfillment.
            """.trimIndent(),
            chartRuleKey = "BS_SHAKUNA_MUHURTA"
        ),

        // 18. Adhyayas 98–104 — Tithi-Karma, Nakshatra-Jataka & Gochara-Adhyaya (Canonical Transit Rules)
        BrihatSamhitaShlokaEntity(
            vibhagaCode = "JATAKA_GOCHARA",
            chapterNumber = 104,
            verseReference = "Brihat Samhita • Adhyayas 98–104 • Shlokas 1–47",
            domainCategory = BrihatSamhitaDomainFilter.SHAKUNA_GOCHARA.code,
            titleSanskrit = "अध्यायः ९८–१०४ • तिथिकर्म-नक्षत्रजातक-गोचराध्यायाः (चन्द्रराशितो नवग्रहगोचरफलम्)",
            titleHindi = "अध्याय ९८–१०४ • तिथिकर्म, नक्षत्र-जातक एवं गोचराध्याय (जन्मराशि से नवग्रहों का गोचर फल)",
            titleEnglish = "Chapters 98–104 • Tithi-Karma, Nakshatra-Jataka & Gochara-Adhyaya (Planetary Transits from Moon)",
            shlokaSanskrit = """
                सूर्यः षष्ठे तृतीये दशमभवने लाभसंस्थश्च शस्तः
                चन्द्रः आद्ये तृतीये षष्ठदशमगतो लाभसप्तमस्थश्च ।
                भौमः सौरी च लाभे रिपुसहजगतो देवमन्त्री द्विपञ्च-
                सप्तैकादशनवमे भृगुतनयोऽप्युत्तमः स्यादुपचये ॥ १०४.१-१२ ॥
                IAST: sūryaḥ ṣaṣṭhe tṛtīye daśamabhavane lābhasaṁsthaś ca śastaḥ...
                bhaumaḥ saurī ca lābhe ripusahajagato devamantrī dvipañcasaptaikādaśanavame || 104.1-12 ||
            """.trimIndent(),
            arthHindi = """
                हिन्दी अनुवाद एवं भावार्थ:
                अध्याय १०४ (गोचराध्याय) में आचार्य वराहमिहिर जन्म-चन्द्रराशि से सभी ग्रहों के शुभ गोचर भावों का प्रामाणिक सूत्र देते हैं:
                • सूर्य: जन्मराशि से ३, ६, १० और ११वें भाव में शुभ फलदायी (विजय, पदोन्नति व आरोग्य)।
                • चन्द्रमा: १, ३, ६, ७, १० और ११वें भाव में सुख, धन और मानसिक प्रसन्नता देने वाला।
                • मंगल एवं शनि: ३, ६ और ११वें (उपचय) भावों में शत्रु-विजय, भूमि/धन लाभ व पराक्रम देने वाले।
                • बुध: २, ४, ६, ८, १० और ११वें भाव में विद्या, वाणिज्य व सम्मान देने वाला।
                • बृहस्पति: २, ५, ७, ९ और ११वें भाव में परम शुभ (राजसम्मान, धन, विवाह व संतान सुख)।
                • शुक्र: १, २, ३, ४, ५, ८, ९, ११ और १२वें भाव में भोग, ऐश्वर्य और वैवाहिक सुख प्रदाता।
            """.trimIndent(),
            meaningEnglish = """
                English Translation & Classical Commentary:
                In Chapter 104 (Gochara-Adhyaya)—the ultimate classical source for Vedic transit astrology—Varahamihira codifies the auspicious transit houses reckoned from the natal Moon (Janma Rasi):
                • Sun: Auspicious in 3rd, 6th, 10th, and 11th houses (authority, vitality, career success).
                • Moon: Auspicious in 1st, 3rd, 6th, 7th, 10th, and 11th houses (comfort, gains, emotional joy).
                • Mars & Saturn: Auspicious in 3rd, 6th, and 11th Upachaya houses (victory over obstacles, wealth, endurance).
                • Mercury: Auspicious in 2nd, 4th, 6th, 8th, 10th, and 11th houses (intellect, trade, recognition).
                • Jupiter: Auspicious in 2nd, 5th, 7th, 9th, and 11th houses (fortune, wisdom, marriage, prosperity).
                • Venus: Auspicious in 1st, 2nd, 3rd, 4th, 5th, 8th, 9th, 11th, and 12th houses (luxury, arts, harmony).
            """.trimIndent(),
            chartRuleKey = "BS_GOCHARA_ADHYAYA"
        )
    )

    /**
     * Dynamically evaluates how a given Brihat Samhita Adhyaya applies to the user's active birth chart
     * in Sanskrit, Hindi, and English.
     */
    fun evaluateVerseForChart(
        verse: BrihatSamhitaShlokaEntity,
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
        val ketu = parsed.grahas.firstOrNull { it.id == "ketu" }
        val gochara = GlobalAstrologySuiteEngine.computeLiveGochara(parsed)

        return when (verse.chartRuleKey) {
            "BS_SURYA_TRISKANDHA" -> BphsLiveChartApplication(
                verdictSanskrit = "आत्मा रविः ${sun?.rasi?.sanskritName ?: "—"} राशौ (${sun?.formattedDegree ?: ""}) • जन्मलग्नं ${lagna.sanskritName} • त्रिस्कन्धगणितं सिद्धम्।",
                verdictHindi = "वराहमिहिर के मंगलाचरण एवं त्रिस्कन्ध सूत्र के अनुसार आपकी कुंडली में आत्मा के कारक सूर्य ${sun?.rasi?.sanskritName ?: "—"} राशि (${sun?.formattedDegree ?: ""}) में स्थित हैं तथा जन्मलग्न ${lagna.sanskritName} है। गणित (तन्त्र), जातक (होरा) एवं गोचर (संहिता) तीनों स्कन्ध आपकी कुंडली में समन्वित हैं।",
                verdictEnglish = "Per Brihat Samhita Ch. 1–2, your solar soul-significator Savita (Sun) is placed in ${sun?.rasi?.sanskritName ?: "—"} (${sun?.formattedDegree ?: ""}) with ${lagna.sanskritName} (${lagna.englishName}) rising, uniting Tantra (mathematical ephemeris), Hora (natal chart), and Samhita (transit & natural harmony)."
            )

            "BS_ADITYA_CHARA" -> {
                val sunRasiNum = sun?.rasi?.number ?: 1
                val ayanaSa = if (sunRasiNum in listOf(10, 11, 12, 1, 2, 3)) "उत्तरायणे (मकारादि-षड्राशिषु)" else "दक्षिणायने (कर्कादि-षड्राशिषु)"
                val ayanaHi = if (sunRasiNum in listOf(10, 11, 12, 1, 2, 3)) "उत्तरायण (चेष्टाबली)" else "दक्षिणायन"
                val ayanaEn = if (sunRasiNum in listOf(10, 11, 12, 1, 2, 3)) "Uttarayana (Northward course with high Chestabala)" else "Dakshinayana (Southward solar course)"
                BphsLiveChartApplication(
                    verdictSanskrit = "जन्मकाले सूर्यः ${sun?.rasi?.sanskritName ?: "—"} राशौ $ayanaSa स्थितः • अयनमानम्: ${parsed.panchanga.ayanamsa}।",
                    verdictHindi = "आदित्यचाराध्याय (अध्याय ३) के अनुसार आपके जन्म समय सूर्य ${sun?.rasi?.sanskritName ?: "—"} राशि में '$ayanaHi' स्थिति में हैं तथा अयनमान ${parsed.panchanga.ayanamsa} है।",
                    verdictEnglish = "Per Aditya-Chara (Ch. 3), your natal Sun in ${sun?.rasi?.sanskritName ?: "—"} is in $ayanaEn, calibrated at Sidereal Ayanamsa ${parsed.panchanga.ayanamsa}."
                )
            }

            "BS_CHANDRA_CHARA" -> BphsLiveChartApplication(
                verdictSanskrit = "चन्द्रः ${moon?.rasi?.sanskritName ?: parsed.panchanga.rasiOfMoon} राशौ • ${parsed.panchanga.nakshatra} नक्षत्रे • तिथिः ${parsed.panchanga.tithi}।",
                verdictHindi = "चन्द्रचाराध्याय (अध्याय ४) के अनुसार आपकी कुंडली में चन्द्रमा ${moon?.rasi?.sanskritName ?: parsed.panchanga.rasiOfMoon} राशि, '${parsed.panchanga.nakshatra}' नक्षत्र तथा '${parsed.panchanga.tithi}' तिथि में स्थित होकर आपके मन और भावनात्मक बल का संचालन कर रहे हैं।",
                verdictEnglish = "Per Chandra-Chara (Ch. 4), your natal Moon is placed in ${moon?.rasi?.sanskritName ?: parsed.panchanga.rasiOfMoon} across ${parsed.panchanga.nakshatra} Nakshatra on ${parsed.panchanga.tithi} Tithi, shaping your Paksha-Bala and mental disposition."
            )

            "BS_RAHU_CHARA" -> BphsLiveChartApplication(
                verdictSanskrit = "राहुः ${rahu?.rasi?.sanskritName ?: "—"} राशौ (भावः ${rahu?.house ?: 1}) • केतुः ${ketu?.rasi?.sanskritName ?: "—"} राशौ (भावः ${ketu?.house ?: 7})।",
                verdictHindi = "राहुचाराध्याय (अध्याय ५) के अनुसार आपकी कुंडली में राहु ${rahu?.rasi?.sanskritName ?: "—"} राशि (${rahu?.house ?: 1}वें भाव) में और केतु ${ketu?.rasi?.sanskritName ?: "—"} राशि (${ketu?.house ?: 7}वें भाव) की धुरी पर स्थित हैं। वर्तमान गोचर: ${gochara.rahuKetuAxisSummary}।",
                verdictEnglish = "Per Rahu-Chara (Ch. 5), your natal nodal axis spans Rahu in ${rahu?.rasi?.sanskritName ?: "—"} (House ${rahu?.house ?: 1}) and Ketu in ${ketu?.rasi?.sanskritName ?: "—"} (House ${ketu?.house ?: 7}). Live nodal transit: ${gochara.rahuKetuAxisSummary}."
            )

            "BS_BHAUMA_BUDHA" -> BphsLiveChartApplication(
                verdictSanskrit = "भौमः ${mars?.rasi?.sanskritName ?: "—"} राशौ (${if (mars?.isRetrograde == true) "वक्री" else "मार्गी"}) • बुधः ${mercury?.rasi?.sanskritName ?: "—"} राशौ (${if (mercury?.isCombust == true) "अस्तः" else "उदितः"})।",
                verdictHindi = "अध्याय ६–७ के अनुसार आपकी कुंडली में मंगल ${mars?.rasi?.sanskritName ?: "—"} राशि (${mars?.house ?: 1}वें भाव, ${if (mars?.isRetrograde == true) "वक्री" else "मार्गी"}) में तथा बुध ${mercury?.rasi?.sanskritName ?: "—"} राशि (${mercury?.house ?: 1}वें भाव, ${if (mercury?.isCombust == true) "सूर्य-समीप/अस्त" else "उदित"}) में स्थित हैं।",
                verdictEnglish = "Per Chapters 6–7, your natal Mars is in ${mars?.rasi?.sanskritName ?: "—"} (H${mars?.house ?: 1}, ${if (mars?.isRetrograde == true) "Retrograde" else "Direct"}) and Mercury is in ${mercury?.rasi?.sanskritName ?: "—"} (H${mercury?.house ?: 1}, ${if (mercury?.isCombust == true) "Heliacally Combust" else "Heliacally Rising"})."
            )

            "BS_BRIHASPATI_CHARA" -> BphsLiveChartApplication(
                verdictSanskrit = "जन्मगुरुः ${jupiter?.rasi?.sanskritName ?: "—"} राशौ (भावः ${jupiter?.house ?: 1}) • गोचरगुरुः: ${gochara.jupiterTransitSummary}।",
                verdictHindi = "बृहस्पतिचाराध्याय (अध्याय ८) के अनुसार आपकी जन्मकुंडली में देवगुरु बृहस्पति ${jupiter?.rasi?.sanskritName ?: "—"} राशि (${jupiter?.house ?: 1}वें भाव) में स्थित हैं तथा वर्तमान गोचर में: ${gochara.jupiterTransitSummary}।",
                verdictEnglish = "Per Brihaspati-Chara (Ch. 8), your natal Jupiter occupies ${jupiter?.rasi?.sanskritName ?: "—"} (House ${jupiter?.house ?: 1}), and in live Samvatsara transit: ${gochara.jupiterTransitSummary}."
            )

            "BS_SHUKRA_SHANI_CHARA" -> BphsLiveChartApplication(
                verdictSanskrit = "शुक्रः ${venus?.rasi?.sanskritName ?: "—"} (${venus?.nakshatra ?: ""}) • शनिः ${saturn?.rasi?.sanskritName ?: "—"} • साढ़ेसाती: ${gochara.sadeSatiStatus}।",
                verdictHindi = "अध्याय ९–१० के अनुसार आपकी कुंडली में शुक्र ${venus?.rasi?.sanskritName ?: "—"} राशि (${venus?.nakshatra ?: ""} नक्षत्र-वीथी) में और शनि ${saturn?.rasi?.sanskritName ?: "—"} राशि (${saturn?.nakshatra ?: ""}) में स्थित हैं। वर्तमान शनि साढ़ेसाती स्थिति: ${gochara.sadeSatiStatus}।",
                verdictEnglish = "Per Chapters 9–10, your natal Venus is in ${venus?.rasi?.sanskritName ?: "—"} (${venus?.nakshatra ?: ""} Vithi) and Saturn is in ${saturn?.rasi?.sanskritName ?: "—"} (${saturn?.nakshatra ?: ""}). Live Shani Sade Sati status: ${gochara.sadeSatiStatus}."
            )

            "BS_KURMA_VIBHAGA" -> {
                val star = parsed.panchanga.nakshatra
                BphsLiveChartApplication(
                    verdictSanskrit = "जन्मनक्षत्रम् '${star}' — कूर्मचक्रे भाग्योदयदिशाविचारः।",
                    verdictHindi = "कूर्मविभागाध्याय (अध्याय १४) के अनुसार आपका जन्म नक्षत्र '${star}' है और लग्न राशि '${lagna.sanskritName}' है, जिसके आधार पर आपके कार्यक्षेत्र एवं यात्रा के लिए अनुकूल दिशा का निर्धारण होता है।",
                    verdictEnglish = "Per Kurma-Vibhaga (Ch. 14), your Janma Nakshatra is $star with ${lagna.sanskritName} Ascendant, mapping your auspicious geographical and directional sectors on Varahamihira's 9-fold Kurma mandala."
                )
            }

            "BS_NAKSHATRA_BHAKTI" -> BphsLiveChartApplication(
                verdictSanskrit = "जन्मनक्षत्रम्: ${parsed.panchanga.nakshatra} (अधिदेवता: ${shastra.avakahada.nakshatraDeity}, गणः: ${shastra.avakahada.gana})।",
                verdictHindi = "नक्षत्रभक्ति (अध्याय १५) के अनुसार आपका जन्म नक्षत्र '${parsed.panchanga.nakshatra}' (देवता: ${shastra.avakahada.nakshatraDeity}, गण: ${shastra.avakahada.gana}) है, जो आपकी स्वाभाविक प्रतिभा एवं कर्म-अधिकार को दर्शाता है।",
                verdictEnglish = "Per Nakshatra-Bhakti (Ch. 15), your birth star is ${parsed.panchanga.nakshatra} (presiding deity: ${shastra.avakahada.nakshatraDeity}, Gana: ${shastra.avakahada.gana}), defining your innate vocational calling and temperament."
            )

            "BS_GRAHA_BHAKTI" -> {
                val topShadbala = shastra.planetMetrics.values.maxByOrNull { it.shadbalaPercent }
                val leader = topShadbala?.grahaId?.replaceFirstChar { it.uppercase() } ?: lagna.lord
                BphsLiveChartApplication(
                    verdictSanskrit = "प्रबलतमो ग्रहभक्तिनाथः — $leader (लग्नेशः ${lagna.lord}, दशमस्थ/दशमेशसमन्वितः)।",
                    verdictHindi = "ग्रहभक्तियोगाध्याय (अध्याय १६) के अनुसार आपकी कुंडली में सर्वाधिक बली ग्रह '$leader' और लग्नेश '${lagna.lord}' हैं, जिनके अधिकार-क्षेत्र (आजीविका एवं धातु/तत्त्व) आपके करियर के मुख्य स्तम्भ हैं।",
                    verdictEnglish = "Per Graha-Bhakti-Yoga (Ch. 16), your dominant planetary significator is $leader alongside Lagna Lord ${lagna.lord}, indicating primary career alignment with their classical professional domains."
                )
            }

            "BS_GRAHA_YUDDHA" -> {
                val sud = SpecialistPhaseOneEngine.computeSudarshanaAndDrishti(parsed)
                val war = sud.grahaYuddha
                val warSa = if (war.isWarActive) "सक्रियं युद्धम्: ${war.planetA} प्रति ${war.planetB} (विजयी: ${war.victorPlanet})" else "नास्ति प्रत्यक्षं ग्रहयुद्धम् (निकटतमौ: ${war.planetA}/${war.planetB} ${war.separationDegrees}°)"
                val warHi = if (war.isWarActive) "आपकी कुंडली में ${war.planetA} और ${war.planetB} के मध्य ग्रहयुद्ध सक्रिय है (${war.separationDegrees}° अंतर), जिसमें '${war.victorPlanet}' विजयी हैं।" else "आपकी कुंडली में १° के भीतर कोई ग्रहयुद्ध नहीं है (सबसे निकट ताराग्रह: ${war.planetA} व ${war.planetB}, अंतर: ${war.separationDegrees}°)—अतः सभी ताराग्रह स्वतंत्र बल रखते हैं।"
                val warEn = if (war.isWarActive) "Active Planetary War between ${war.planetA} and ${war.planetB} (${war.separationDegrees}° orb), with ${war.victorPlanet} emerging as the Victor (Jayi)." else "No 1° Planetary War is active in your chart (closest pair: ${war.planetA} & ${war.planetB} at ${war.separationDegrees}°), preserving independent planetary rays."
                BphsLiveChartApplication(
                    verdictSanskrit = "ग्रहयुद्धस्थितिः — $warSa।",
                    verdictHindi = "ग्रहयुद्धाध्याय (अध्याय १७): $warHi",
                    verdictEnglish = "Per Graha-Yuddha (Ch. 17): $warEn"
                )
            }

            "BS_JALA_TATTVA_PROSPERITY" -> BphsLiveChartApplication(
                verdictSanskrit = "जलकारकौ चन्द्रशुक्रौ — चन्द्रः ${moon?.rasi?.sanskritName ?: "—"} राशौ, शुक्रः ${venus?.rasi?.sanskritName ?: "—"} राशौ • इन्दुलग्नम्: ${shastra.jaiminiPoints.induLagna.sanskritName}।",
                verdictHindi = "अध्याय २१–२८ के अनुसार आपकी कुंडली में जल व समृद्धि के कारक चन्द्रमा (${moon?.rasi?.sanskritName ?: "—"}) और शुक्र (${venus?.rasi?.sanskritName ?: "—"}) तथा धन का इन्दु लग्न (${shastra.jaiminiPoints.induLagna.sanskritName}) आपके जीवन में सुख-सम्पदा का आधार हैं।",
                verdictEnglish = "Per Chapters 21–28, your lunar and Venusian prosperity indicators—Moon in ${moon?.rasi?.sanskritName ?: "—"}, Venus in ${venus?.rasi?.sanskritName ?: "—"}, and Indu Lagna in ${shastra.jaiminiPoints.induLagna.sanskritName}—govern material abundance and emotional harmony."
            )

            "BS_VASTU_VIDYA" -> BphsLiveChartApplication(
                verdictSanskrit = "जन्मलग्नं ${lagna.sanskritName} (${lagna.element} तत्त्वम्, नाथः ${lagna.lord}) • चतुर्थभावः (गृहसुखम्) वास्तुपुरुषमण्डलेन विचार्यः।",
                verdictHindi = "वास्तुविद्याध्याय (अध्याय ५३) के अनुसार आपके जन्मलग्न '${lagna.sanskritName}' (तत्त्व: ${lagna.element}, स्वामी: ${lagna.lord}) एवं चतुर्थ भाव के बल से आपके निवास/कार्यस्थल में ईशान कोण और ब्रह्मस्थान की पवित्रता विशेष सौभाग्यवर्धक है।",
                verdictEnglish = "Per Vastu-Vidya (Ch. 53), calibrating your home and workspace Vastu Purusha Mandala to your ${lagna.sanskritName} Ascendant (${lagna.element} element, ruled by ${lagna.lord}) and 4th house fortifies domestic peace and prosperity."
            )

            "BS_VRIKSHAYURVEDA" -> BphsLiveChartApplication(
                verdictSanskrit = "जन्मनक्षत्रम् ${parsed.panchanga.nakshatra} (तत्त्वम्: ${shastra.avakahada.tatva}, नाडी: ${shastra.avakahada.nadi}) — आराध्यवृक्षसेवनं शुभदम्।",
                verdictHindi = "दकार्गल एवं वृक्षायुर्वेद (अध्याय ५४–५५) के अनुसार आपके जन्म नक्षत्र '${parsed.panchanga.nakshatra}' (तत्त्व: ${shastra.avakahada.tatva}, आयुर्वेदिक नाड़ी: ${shastra.avakahada.nadi}) से सम्बन्धित पवित्र वृक्ष का रोपण एवं जल-संरक्षण सर्वोत्तम सात्त्विक उपाय है।",
                verdictEnglish = "Per Dakargala & Vrikshayurveda (Ch. 54–55), nurturing the sacred Nakshatra tree aligned with your birth star ${parsed.panchanga.nakshatra} (Tatva: ${shastra.avakahada.tatva}, Ayurvedic Nadi: ${shastra.avakahada.nadi}) harmonizes your vitality with nature."
            )

            "BS_PANCHA_MAHAPURUSHA" -> {
                val mahapurusha = shastra.classicalYogas.filter {
                    it.name.contains("Hamsa", ignoreCase = true) ||
                        it.name.contains("Malavya", ignoreCase = true) ||
                        it.name.contains("Bhadra", ignoreCase = true) ||
                        it.name.contains("Ruchaka", ignoreCase = true) ||
                        it.name.contains("Shasha", ignoreCase = true) ||
                        it.name.contains("Mahapurusha", ignoreCase = true)
                }
                val mpNames = mahapurusha.joinToString(", ") { it.name }.ifBlank {
                    shastra.classicalYogas.take(2).joinToString(", ") { it.name }.ifBlank { "लग्न-केन्द्र बल" }
                }
                BphsLiveChartApplication(
                    verdictSanskrit = "पञ्चमहापुरुष/प्रमुखयोगाः — $mpNames।",
                    verdictHindi = "अध्याय ६९ (पञ्चमहापुरुष लक्षण) के अनुसार आपकी कुंडली में सक्रिय महापुरुष/प्रमुख राजयोग: $mpNames, जो आपके व्यक्तित्व को विशिष्ट नेतृत्व एवं सात्त्विक प्रभाव प्रदान करते हैं।",
                    verdictEnglish = "Per Pancha-Mahapurusha Lakshana (Ch. 69), key Mahapurusha / Kendra signatures active in your horoscope include: $mpNames."
                )
            }

            "BS_RATNA_PARIKSHA" -> {
                val activeMaha = parsed.dashas.firstOrNull { it.isCurrent } ?: parsed.dashas.firstOrNull()
                BphsLiveChartApplication(
                    verdictSanskrit = "लग्नेशः ${lagna.lord} • भाग्येश/दशानाथः ${activeMaha?.lord ?: "—"} — विशुद्धरत्नधारणं श्रीवृद्धिकरम्।",
                    verdictHindi = "रत्नपरीक्षा (अध्याय ८०–८३) के सिद्धांत के अनुसार आपके लग्नेश '${lagna.lord}' तथा त्रिकोणेश/महादशा स्वामी '${activeMaha?.lord ?: "—"}' के अनुकूल निर्दोष रत्न अथवा उपरत्न का धारण श्री, आरोग्य और बल की वृद्धि करता है।",
                    verdictEnglish = "Per Ratna-Pariksha (Ch. 80–83), selecting a flawless, high-clarity gemstone aligned with your Lagna Lord (${lagna.lord}) and favorable Trikona/Dasha Lord (${activeMaha?.lord ?: "—"}) enhances vitality and fortune."
                )
            }

            "BS_SHAKUNA_MUHURTA" -> {
                val pk = SpecialistPhaseThreeEngine.computePanchapakshiAndKotaChakra(parsed)
                BphsLiveChartApplication(
                    verdictSanskrit = "जन्मपक्षी: ${pk.birthBird.sanskritTamilName} (${pk.currentActiveState} ${pk.currentPowerPercent}%) • कोटचक्रबलम्: ${pk.kotaProtectionScore}%।",
                    verdictHindi = "शाकुनाध्याय (अध्याय ८६) के अनुसार वर्तमान मुहूर्त में आपका जन्म-पक्षी '${pk.birthBird.englishName}' (${pk.currentActiveState}, बल: ${pk.currentPowerPercent}%) तथा कोट-चक्र सुरक्षा स्कोर ${pk.kotaProtectionScore}% (${pk.kotaVerdictBadge}) है।",
                    verdictEnglish = "Per Shakuna-Shastra (Ch. 86), your present Nimitta & bio-rhythm shows Birth Bird ${pk.birthBird.englishName} in ${pk.currentActiveState} (${pk.currentPowerPercent}% power) with Kota Chakra Fortress protection at ${pk.kotaProtectionScore}% (${pk.kotaVerdictBadge})."
                )
            }

            else -> {
                val beneficTransits = gochara.planets.filter { it.isBeneficFromMoon }
                val beneficNames = beneficTransits.joinToString(", ") { "${it.grahaName} (H${it.houseFromMoon})" }
                    .ifBlank { "गुरु/शुक्र गोचर" }
                BphsLiveChartApplication(
                    verdictSanskrit = "जन्मराशेः (${parsed.panchanga.rasiOfMoon}) शुभगोचरस्थाः ग्रहाः — $beneficNames।",
                    verdictHindi = "गोचराध्याय (अध्याय १०४) के सूत्र के अनुसार आपकी जन्मराशि (${parsed.panchanga.rasiOfMoon}) से वर्तमान में शुभ भावों में गोचर करने वाले ग्रह: $beneficNames (${beneficTransits.size}/9 ग्रह शुभ गोचर में)।",
                    verdictEnglish = "Per Gochara-Adhyaya (Ch. 104), reckoned from your natal Moon in ${parsed.panchanga.rasiOfMoon}, planets currently transiting auspicious Varahamihira Gochara houses are: $beneficNames (${beneficTransits.size} of 9 planets in Shubha Gochara)."
                )
            }
        }
    }
}
