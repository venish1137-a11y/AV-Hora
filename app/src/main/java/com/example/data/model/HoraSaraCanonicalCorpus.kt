package com.example.data.model

import com.example.data.local.HoraSaraShlokaEntity

enum class HoraSaraDomainFilter(
    val code: String,
    val labelSanskrit: String,
    val labelHindi: String,
    val labelEnglish: String
) {
    ALL("ALL", "सर्वे अध्यायाः (३२)", "सभी ३२ अध्याय", "All 32 Adhyayas"),
    RASI_SUTIKA_AYUS(
        "RASI_SUTIKA_AYUS",
        "राशि-सूतिका-आयुर्दायः",
        "राशि, सूतिका एवं आयुर्दाय",
        "Rasis, Birth & Longevity (Adh. 1–5)"
    ),
    GRAHA_12_BHAVA(
        "GRAHA_12_BHAVA",
        "सप्तग्रह-द्वादशभावफलम्",
        "सप्तग्रह द्वादश-भाव फल",
        "7 Planets in 12 Houses (Adh. 6–12)"
    ),
    KENDRA_BHAVESHA_YUTI(
        "KENDRA_BHAVESHA_YUTI",
        "केन्द्र-भावेश-दृष्टियुतिः",
        "केन्द्र, भावेश एवं युति",
        "Kendras, Lords & Yutis (Adh. 13–18)"
    ),
    CHANDRA_SURYA_RAJAYOGA(
        "CHANDRA_SURYA_RAJAYOGA",
        "चन्द्र-सूर्य-राजयोगाः",
        "चन्द्र, सूर्य एवं राजयोग",
        "Lunar, Solar & Raja Yogas (Adh. 19–22)"
    ),
    DHANA_PRAVRAJYA_NAKSHATRA(
        "DHANA_PRAVRAJYA_NAKSHATRA",
        "धन-प्रव्रज्या-नक्षत्रफलम्",
        "धन, प्रव्रज्या एवं २७ नक्षत्र",
        "Wealth, Ascetic & 27 Stars (Adh. 23–26)"
    ),
    DASHA_KARMA_STRI(
        "DASHA_KARMA_STRI",
        "दशा-कर्मजीव-स्त्रीजातकम्",
        "दशा, आजीविका एवं स्त्रीजातक",
        "Dashas, Livelihood & Stri-Jataka (Adh. 27–32)"
    )
}

/**
 * Canonical Trilingual Corpus of Acharya Prithuyashas's (Son of Varahamihira)
 * Hora Sara (होरासारः — A Book on Birth Astrology Attributed to Prithuyashas, 32 Adhyayas)
 * in Sanskrit (Devanagari + IAST), Hindi (भावार्थ एवं व्याख्या), and English (Translation & Notes),
 * paired with a deterministic live birth-chart evaluator.
 */
object HoraSaraCanonicalCorpus {

    fun getSeedVerses(): List<HoraSaraShlokaEntity> = listOf(
        // 1. Adhyayas 1 & 2: Rasi-Guna-Bheda & Graha-Guna-Swarupa
        HoraSaraShlokaEntity(
            id = 1L,
            skandhaCode = "RASI_AYURDAYA_ARISTHA",
            chapterNumber = 1,
            verseReference = "Adhyayas 1–2 • Shlokas 1.1–1.46 & 2.1–2.41",
            domainCategory = HoraSaraDomainFilter.RASI_SUTIKA_AYUS.code,
            titleSanskrit = "अध्यायः १–२ • राशिगुणभेदाध्यायः ग्रहगुणस्वरूपाध्यायश्च",
            titleHindi = "अध्याय १–२ • राशि-गुण-भेद एवं ग्रह-गुण-स्वरूप (पृथुयशस् कृत होरासार)",
            titleEnglish = "Adhyayas 1–2 • Rasi Qualities, Planetary Nature & Six-Fold Strength (Shadbala)",
            shlokaSanskrit = """
                अनेकहोरातत्त्वज्ञो वराहमिहिरात्मजः ।
                पृथुयशाः प्रवक्ष्यामि होरासारं समासतः ॥ १.१ ॥
                मेषादयोऽश्विनीपूर्वा नवपादाः क्रमेण तु ।
                चरस्थिरद्विस्वभावाः क्रूरसौम्याः प्रकीर्तिताः ॥ १.८ ॥
                स्थानदिग्बलचेष्टाभिः कालदृक्प्रकृतिस्तथा ।
                षड्बलं ग्रहवीर्यं हि फलं ब्रूयाद्बलाबलैः ॥ २.२४ ॥
                IAST: anekahorātattvajño varāhamihirātmajaḥ |
                pṛthuyaśāḥ pravakṣyāmi horāsāraṃ samāsataḥ || 1.1 ||
                sthānadigbalaceṣṭābhiḥ kāladṛkprakṛtistathā |
                ṣaḍbalaṃ grahavīryaṃ hi phalaṃ brūyādbalābalaiḥ || 2.24 ||
            """.trimIndent(),
            arthHindi = """
                भावार्थ (अध्याय १–२): आचार्य वराहमिहिर के सुपुत्र एवं अनेक होरा-शास्त्रों के तत्त्वज्ञ आचार्य पृथुयशस् मंगलाचरण करते हुए कहते हैं कि मैं ज्योतिष के सारभूत ग्रन्थ 'होरासार' का संक्षेप में किन्तु पूर्ण प्रामाणिकता के साथ प्रतिपादन करता हूँ।
                १. राशि-गुण-भेद (अध्याय १): मेष आदि १२ राशियाँ अश्विनी आदि नक्षत्रों के ९-९ चरणों (पादों) से निर्मित हैं। ये क्रमशः चर (Movable), स्थिर (Fixed) और द्विस्वभाव (Dual) तथा क्रूर (विषम) व सौम्य (सम) संज्ञक होती हैं। लग्न जिस प्रकार की राशि में उदित होता है, जातक के स्वभाव, यात्रा और निर्णय-क्षमता पर उसी तत्त्व की छाप पड़ती है।
                २. ग्रह-गुण एवं षड्बल (अध्याय २): सूर्य (आत्मा), चन्द्र (मन), मंगल (सत्त्व/पराक्रम), बुध (वाणी), गुरु (ज्ञान/प्रज्ञा), शुक्र (काम/सुख) और शनि (दुःख/आयु)—इन सप्तग्रहों का फल उनके षड्बल (स्थानबल, दिग्बल, चेष्टाबल, कालबल, दृग्बल और नैसर्गिक बल) तथा मूलत्रिकोण व उच्चादि अवस्थाओं के सूक्ष्म परीक्षण से ही कहना चाहिए।
            """.trimIndent(),
            meaningEnglish = """
                Translation & Commentary (Adhyayas 1–2): Offering salutations to the Sun God, Acharya Prithuyashas—son of the illustrious Varahamihira and master of numerous Hora traditions—declares the composition of 'Hora Sara' (The Quintessence of Natal Astrology).
                1. Rasi-Guna-Bheda (Adhyaya 1): Each of the 12 Rasis from Mesha (Aries) comprises 9 Nakshatra Padas (quarters) and alternates through Chara (Movable), Sthira (Fixed), and Dwiswabhava (Dual) modalities as well as Oja (odd/assertive) and Yugma (even/receptive) polarities. The rising Rasi stamps the native's physical constitution, enterprise, and adaptability.
                2. Graha-Guna & Shadbala (Adhyaya 2): Before pronouncing any natal verdict, the astrologer must weigh the 6-fold planetary strength (Shadbala: Sthana, Dik, Cheshta, Kala, Drik, and Naisargika Bala) alongside exaltation, Moolatrikona, and own-sign dignities.
            """.trimIndent(),
            chartRuleKey = "HS_RASI_GRAHA_SHADBALA"
        ),

        // 2. Adhyaya 3: Sutikagriha-Janma-Lakshana
        HoraSaraShlokaEntity(
            id = 2L,
            skandhaCode = "RASI_AYURDAYA_ARISTHA",
            chapterNumber = 3,
            verseReference = "Adhyaya 3 • Shlokas 3.1–3.36",
            domainCategory = HoraSaraDomainFilter.RASI_SUTIKA_AYUS.code,
            titleSanskrit = "अध्यायः ३ • सूतिकागृहजन्मलक्षणाध्यायः (प्रसूतिगृह-तिलकादि-निर्णयः)",
            titleHindi = "अध्याय ३ • सूतिकागृह एवं जन्म-लक्षण अध्याय (प्रसूति कक्ष, दीपक एवं देह-चिह्न)",
            titleEnglish = "Adhyaya 3 • Sutikagriha & Birth Diagnostics (Delivery Chamber, Lamp, Parents & Birthmarks)",
            shlokaSanskrit = """
                लग्नेन्दुभ्यां गृहं विद्याद् दिशं लग्नाधिपेन च ।
                सूर्येण दीपकं प्रोक्तं वर्तिश्चन्द्रमसा स्मृता ॥ ३.४ ॥
                राहुकेतुयुते लग्ने पापक्षेत्रे च जन्मनि ।
                तिलकादिलक्षणं देहे लग्नराश्यवयवे वदेत् ॥ ३.२८ ॥
                IAST: lagnendubhyāṃ gṛhaṃ vidyād diśaṃ lagnādhipena ca |
                sūryeṇa dīpakaṃ proktaṃ vartiścandramasā smṛtā || 3.4 ||
                rāhu-ketu-yute lagne pāpakṣetre ca janmani |
                tilakādilakṣaṇaṃ dehe lagnarāśyavayave vadet || 3.28 ||
            """.trimIndent(),
            arthHindi = """
                भावार्थ (अध्याय ३): आचार्य पृथुयशस् जन्म के समय सूतिकागृह (प्रसूति कक्ष), प्रकाश एवं देह के जन्म-चिह्नों (Birthmarks) का अद्भुत सूत्र देते हैं:
                १. सूतिकागृह एवं दीपक: लग्न और चन्द्रमा के बलाबल से प्रसूति भवन की स्थिति तथा लग्नेश से प्रसूति कक्ष के द्वार की दिशा जाननी चाहिए। सूर्य से दीपक (प्रकाश), चन्द्रमा से बाती एवं स्नेह (तेल), तथा लग्नस्थ ग्रह से प्रसूति के समय उपस्थित परिचारिकाओं की संख्या ज्ञात होती है।
                २. परोक्ष-पितृ योग: यदि जन्म के समय चन्द्रमा लग्न से अदृश्य अर्धगोल में हो या सूर्य चर राशि में लग्न से दूरस्थ पाप-दृष्ट हो, तो पिता जन्म के समय परदेश में होता है।
                ३. देह पर तिल एवं जन्म-चिह्न (Tilaka/Moles): लग्न या जिस भाव में राहु, केतु, शनि अथवा मंगल स्थित हों, कालपुरुष के उस राशि-अवयव पर जन्मजात तिल, मस्सा या चिह्न (Birthmark) अवश्य होता है।
            """.trimIndent(),
            meaningEnglish = """
                Translation & Commentary (Adhyaya 3): Prithuyashas sets forth empirical birth-verification diagnostics (Sutikagriha Lakshana) that also serve to validate birth-time accuracy:
                1. Delivery Chamber & Illumination: The condition and orientation of the maternity room are read from the Lagna, Moon, and Lagna Lord; the Sun represents the lamp/light source, the Moon the wick and oil, and planets in Kendra indicate the attendants present.
                2. Father's Presence at Birth: When the Sun occupies a movable sign away from the visible hemisphere or is aspected by Saturn/Mars without benefic relief, the father may be traveling or absent from the chamber at the exact moment of delivery.
                3. Anatomical Birthmarks (Tilaka-Lakshana): Houses and signs occupied by Rahu, Ketu, Saturn, or Mars imprint distinct moles, scars, or birthmarks on the corresponding anatomical limb of the Kalapurusha.
            """.trimIndent(),
            chartRuleKey = "HS_SUTIKA_BIRTHMARK"
        ),

        // 3. Adhyayas 4 & 5: Ayurdaya (Jeeva-Sarma & Amsayurdaya) & Balarishta-Bhanga
        HoraSaraShlokaEntity(
            id = 3L,
            skandhaCode = "RASI_AYURDAYA_ARISTHA",
            chapterNumber = 4,
            verseReference = "Adhyayas 4–5 • Shlokas 4.1–4.52 & 5.1–5.41",
            domainCategory = HoraSaraDomainFilter.RASI_SUTIKA_AYUS.code,
            titleSanskrit = "अध्यायः ४–५ • आयुर्दायाध्यायः (जीवशर्ममतादि) बालारिष्टभङ्गाध्यायश्च",
            titleHindi = "अध्याय ४–५ • आयुर्दाय निर्णय (अंशायु, पिण्डायु व जीवशर्म मत) एवं बालारिष्ट-भंग",
            titleEnglish = "Adhyayas 4–5 • Mathematical Longevity (Amsayurdaya & Jeeva-Sarma) & Balarishta Cancellation",
            shlokaSanskrit = """
                स्वमतेन प्रवक्ष्यामि ह्यायुर्दायं यथाक्रमम् ।
                जीवादीनां ग्रहाणां तु सर्वैरेकसमानता ॥ ४.२ ॥
                केन्द्रे जीवः सितो वापि लग्नपो वा बली यदि ।
                निहन्ति सर्वारिष्टानि तमः सूर्योदये यथा ॥ ५.३१ ॥
                IAST: svamatena pravakṣyāmi hyāyurdāyaṃ yathākramam |
                jīvādīnāṃ grahāṇāṃ tu sarvairekasamānatā || 4.2 ||
                kendre jīvaḥ sito vāpi lagnapo vā balī yadi |
                nihanti sarvāriṣṭāni tamaḥ sūryodaye yathā || 5.31 ||
            """.trimIndent(),
            arthHindi = """
                भावार्थ (अध्याय ४–५): होरासार के चतुर्थ और पंचम अध्याय में आचार्य पृथुयशस् आयुर्दाय की गणितीय विधियों (अंशायुर्दाय, पिण्डायुर्दाय तथा आचार्य जीवशर्म का १७ वर्ष १ मास ५ दिन प्रति ग्रह का समान परमायु सिद्धांत) और अरिष्ट-भंग का विश्लेषण करते हैं:
                १. दीर्घायु एवं शतायु योग: यदि लग्नेश, अष्टमेश और चन्द्रमा बलवान हों तथा शुभ ग्रह केन्द्र और त्रिकोण में स्थित हों और अष्टम भाव पापग्रह-रहित हो, तो जातक पूर्णायु (दीर्घायु) प्राप्त करता है।
                २. बालारिष्ट-भंग का वज्र-कवच (श्लोक ५.३१): यदि देवगुरु बृहस्पति, शुक्र अथवा बलवान लग्नेश केन्द्र (१, ४, ७, १०) में स्थित हो और शुभ ग्रहों से दृष्ट हो, तो जैसे सूर्योदय होने पर घोर अन्धकार तत्काल नष्ट हो जाता है, वैसे ही जन्मकुण्डली के समस्त बालारिष्ट और स्वास्थ्य-दोष नष्ट हो जाते हैं।
            """.trimIndent(),
            meaningEnglish = """
                Translation & Commentary (Adhyayas 4–5): Prithuyashas presents a celebrated comparative study of mathematical longevity (Amsayurdaya, Pindayurdaya, and Jeeva-Sarma's uniform 17y-1m-5d planetary contribution model) followed by infant vitality shields (Arishta-Bhanga):
                1. Purnayu (Full Longevity): When the Lagna Lord, 8th Lord, and Moon possess high Shadbala, natural benefics occupy Kendras/Trikonas, and the 8th house is free from malefic affliction, the native enjoys robust, long life.
                2. Supreme Arishta-Bhanga Shield (5.31): If a strong Jupiter, Venus, or Ascendant Lord occupies a Kendra (1st, 4th, 7th, or 10th house), it destroys all natal afflictions just as the rising Sun instantaneously dispels darkness.
            """.trimIndent(),
            chartRuleKey = "HS_AYURDAYA_ARISHTA_BHANGA"
        ),

        // 4. Adhyayas 6, 7 & 8: Sun, Moon & Mars across the 12 Houses
        HoraSaraShlokaEntity(
            id = 4L,
            skandhaCode = "GRAHA_BHAVA_PHALA",
            chapterNumber = 6,
            verseReference = "Adhyayas 6–8 • Shlokas 6.1–6.26, 7.1–7.28 & 8.1–8.26",
            domainCategory = HoraSaraDomainFilter.GRAHA_12_BHAVA.code,
            titleSanskrit = "अध्यायः ६–८ • सूर्य-चन्द्र-भौमचारद्वादशभावफलाध्यायः",
            titleHindi = "अध्याय ६–८ • सूर्य, चन्द्र एवं मंगल का द्वादश-भाव फल (प्रताप, मन एवं पराक्रम)",
            titleEnglish = "Adhyayas 6–8 • Sun, Moon & Mars Across the 12 Houses (Authority, Mind & Valor)",
            shlokaSanskrit = """
                दशमे दिनकृद् राजमान्यो बन्धुसुखान्वितः ।
                लाभे बहुधनो नित्यं रिपुघ्नः षष्ठगो रविः ॥ ६.१५ ॥
                चन्द्रे लग्नगते सौम्ये रूपवान् सुभगो धनी ।
                भौमे तृतीयषष्ठाये विक्रमी शत्रुसूदनः ॥ ७.२, ८.११ ॥
                IAST: daśame dinakṛd rājamānyo bandhusukhānvitaḥ |
                lābhe bahudhano nityaṃ ripughnaḥ ṣaṣṭhago raviḥ || 6.15 ||
                candre lagnagate saumye rūpavān subhago dhanī |
                bhaume tṛtīyaṣaṣṭhāye vikramī śatrusūdanaḥ || 7.2, 8.11 ||
            """.trimIndent(),
            arthHindi = """
                भावार्थ (अध्याय ६–८): आचार्य पृथुयशस् सप्तग्रहों के १२ भावों में फल का प्रारम्भ सूर्य, चन्द्र और मंगल से करते हैं:
                १. सूर्य का १२ भावों में फल (अध्याय ६): दशम भाव में सूर्य दिग्बली होकर राजसम्मान, उच्च पद और पैतृक यश देता है; एकादश भाव में प्रचुर धन और दीर्घकालीन लाभ देता है; तथा तृतीय व षष्ठ भाव में शत्रुओं और बाधाओं का नाश कर तेजस्वी बनाता है।
                २. चन्द्रमा का १२ भावों में फल (अध्याय ७): पूर्ण या शुभ-युत चन्द्रमा लग्न, चतुर्थ, सप्तम, नवम, दशम या एकादश भाव में हो तो जातक कान्तिमान, लोकप्रिय, मातृ-सुखयुक्त और समृद्ध होता है।
                ३. मंगल का १२ भावों में फल (अध्याय ८): तृतीय, षष्ठ, दशम या एकादश भाव में स्थित मंगल जातक को अजेय साहस, प्रशासनिक क्षमता, भूमि-सम्पदा और प्रतिस्पर्धा में विजय प्रदान करता है।
            """.trimIndent(),
            meaningEnglish = """
                Translation & Commentary (Adhyayas 6–8): Prithuyashas details the house-by-house results of the three fiery/luminaries-and-martial planets:
                1. Sun in the 12 Houses (Adhyaya 6): In the 10th house (Digbala), the Sun confers royal/governmental authority, executive distinction, and lasting renown; in the 11th, abundant wealth; in the 3rd and 6th, victory over rivals and robust immunity.
                2. Moon in the 12 Houses (Adhyaya 7): A bright or benefic-aspected Moon in the 1st, 4th, 7th, 9th, 10th, or 11th house bestows magnetism, emotional poise, public favor, and material affluence.
                3. Mars in the 12 Houses (Adhyaya 8): Posited in the Upachaya houses (3rd, 6th, 10th, 11th), Mars grants fearless enterprise, landed estates, technical/command authority, and triumph over competitors.
            """.trimIndent(),
            chartRuleKey = "HS_SURYA_CHANDRA_BHAUMA_BHAVA"
        ),

        // 5. Adhyayas 9, 10, 11 & 12: Mercury, Jupiter, Venus & Saturn across the 12 Houses
        HoraSaraShlokaEntity(
            id = 5L,
            skandhaCode = "GRAHA_BHAVA_PHALA",
            chapterNumber = 9,
            verseReference = "Adhyayas 9–12 • Shlokas 9.1–12.28",
            domainCategory = HoraSaraDomainFilter.GRAHA_12_BHAVA.code,
            titleSanskrit = "अध्यायः ९–१२ • बुध-गुरु-शुक्र-शनिद्वादशभावफलाध्यायः",
            titleHindi = "अध्याय ९–१२ • बुध, गुरु, शुक्र एवं शनि का द्वादश-भाव फल (विद्या, प्रज्ञा, वैभव एवं कर्म)",
            titleEnglish = "Adhyayas 9–12 • Mercury, Jupiter, Venus & Saturn Across the 12 Houses",
            shlokaSanskrit = """
                लग्ने बुधो विनीतश्च पण्डितो गणितप्रियः ।
                चतुर्थे दशमे जीवो राजपूज्यो महाधनी ॥ ९.२, १०.१४ ॥
                भृगुः सुखे यानगृहैर्युतश्च भाग्ये तु धर्मार्थसुखैरुपेतः ।
                शनिस्त्रिषडायगतो नराणां करोति लक्ष्मीं रिपुनाशनं च ॥ ११.८, १२.१६ ॥
                IAST: lagne budho vinītaśca paṇḍito gaṇitapriyaḥ |
                caturthe daśame jīvo rājapūjyo mahādhanī || 9.2, 10.14 ||
                bhṛguḥ sukhe yānagṛhairyutaśca bhāgye tu dharmārthasukhairupetaḥ |
                śanistriṣaḍāyagato narāṇāṃ karoti lakṣmīṃ ripunāśanaṃ ca || 11.8, 12.16 ||
            """.trimIndent(),
            arthHindi = """
                भावार्थ (अध्याय ९–१२): आचार्य पृथुयशस् बुध, गुरु, शुक्र और शनि के द्वादश-भाव फलों का वर्णन करते हैं:
                १. बुध (अध्याय ९): लग्न (दिग्बली), द्वितीय, चतुर्थ, पंचम, नवम, दशम या एकादश में बुध जातक को गणितज्ञ, वाग्मी, शास्त्रज्ञ, लेखक और वाणिज्य में कुशल बनाता है।
                २. बृहस्पति (अध्याय १०): लग्न, चतुर्थ, पंचम, सप्तम, नवम, दशम या एकादश में गुरु जातक को राजमान्य, धर्मनिष्ठ, उच्च कोटि का परामर्शदाता और महाधनी बनाता है।
                ३. शुक्र (अध्याय ११): चतुर्थ भाव (दिग्बली), लग्न, पंचम, सप्तम, नवम या एकादश में शुक्र उत्तम वाहन, प्रासाद-तुल्य भवन, कला-सौन्दर्य और दाम्पत्य सुख देता है।
                ४. शनि (अध्याय १२): तृतीय, षष्ठ, एकादश तथा सप्तम (दिग्बली) या स्वोच्च राशि में शनि स्थायी लक्ष्मी, जन-नेतृत्व, दीर्घायु और शत्रुओं पर पूर्ण विजय देता है।
            """.trimIndent(),
            meaningEnglish = """
                Translation & Commentary (Adhyayas 9–12): Prithuyashas completes the 7-planet Bhava matrix with Mercury, Jupiter, Venus, and Saturn:
                1. Mercury (Adhyaya 9): In the 1st (Digbala), 2nd, 4th, 5th, 9th, 10th, or 11th house, Mercury produces a learned scholar, mathematician, eloquent speaker, author, and commercial strategist.
                2. Jupiter (Adhyaya 10): In the 1st (Digbala), 4th, 5th, 7th, 9th, 10th, or 11th house, Jupiter grants dharmic wisdom, state honors, noble progeny, and enduring wealth.
                3. Venus (Adhyaya 11): In the 4th (Digbala), 1st, 5th, 7th, 9th, or 11th house, Venus confers palatial residences, luxury conveyances, artistic refinement, and conjugal felicity.
                4. Saturn (Adhyaya 12): In the 3rd, 6th, 11th, or 7th (Digbala) / own-exalted sign, Saturn bestows institutional authority, industrial wealth, perseverance, and victory over adversaries.
            """.trimIndent(),
            chartRuleKey = "HS_BUDHA_GURU_SHUKRA_SHANI_BHAVA"
        ),

        // 6. Adhyayas 13, 14 & 15: Kendra-Phala, Pitri-Matri-Bhratri & Putra-Kalatra Bhava
        HoraSaraShlokaEntity(
            id = 6L,
            skandhaCode = "GRAHA_BHAVA_PHALA",
            chapterNumber = 13,
            verseReference = "Adhyayas 13–15 • Shlokas 13.1–15.40",
            domainCategory = HoraSaraDomainFilter.KENDRA_BHAVESHA_YUTI.code,
            titleSanskrit = "अध्यायः १३–१५ • केन्द्रफलाध्यायः पितृमातृभ्रातृ-पुत्रकलत्रभावफलाध्यायश्च",
            titleHindi = "अध्याय १३–१५ • केन्द्र-फल तथा माता-पिता, भ्रातृ, सन्तान एवं कलत्र भाव विचार",
            titleEnglish = "Adhyayas 13–15 • Planets in Kendras, Parents, Siblings, Progeny & Spouse",
            shlokaSanskrit = """
                केन्द्रस्थाः शुभदाः सौम्याः क्रूराः पापाश्च कीर्तिताः ।
                स्वोच्चस्वक्षेत्रमित्रेषु केन्द्रगाः पृथिवीश्वराः ॥ १३.३ ॥
                पञ्चमेशे बलैर्युक्ते गुरुणा वीक्षिते युते ।
                पुत्रवान् बुद्धिमान् धीरो सप्तमेशे शुभे सुखम् ॥ १५.७ ॥
                IAST: kendrasthāḥ śubhadāḥ saumyāḥ krūrāḥ pāpāśca kīrtitāḥ |
                svoccasvakṣetramitreṣu kendragāḥ pṛthivīśvarāḥ || 13.3 ||
                pañcameśe balairyukte guruṇā vīkṣite yute |
                putravān buddhimān dhīro saptameśe śubhe sukham || 15.7 ||
            """.trimIndent(),
            arthHindi = """
                भावार्थ (अध्याय १३–१५): आचार्य पृथुयशस् केन्द्र (१, ४, ७, १०) में स्थित ग्रहों तथा प्रथम से सप्तम भाव तक के पारिवारिक कारकत्त्वों का सूक्ष्म विवेचन करते हैं:
                १. केन्द्र-फल (अध्याय १३): केन्द्र स्थान कुण्डली के चार स्तम्भ हैं। यदि शुभ ग्रह (गुरु, शुक्र, शुभ बुध, पूर्ण चन्द्र) या स्वोच्च/स्वराशि के ग्रह केन्द्र में हों, तो जातक राजा के समान प्रभावशाली और प्रतिष्ठित होता है।
                २. माता-पिता एवं भ्रातृ विचार (अध्याय १४): सूर्य व नवम/दशम से पिता का उत्कर्ष, चन्द्रमा व चतुर्थ से माता का सुख एवं तृतीयेश व मंगल से सहोदर भाई-बहनों और पराक्रम का विचार करना चाहिए।
                ३. सन्तान, प्रज्ञा एवं कलत्र सुख (अध्याय १५): पंचमेश और गुरु के बलवान होने पर मेधावी सन्तान एवं उच्च प्रज्ञा प्राप्त होती है; तथा सप्तमेश और शुक्र के शुभ-स्थित होने पर गुणवान जीवनसाथी और अखण्ड दाम्पत्य सुख मिलता है।
            """.trimIndent(),
            meaningEnglish = """
                Translation & Commentary (Adhyayas 13–15): Prithuyashas examines the structural pillars of the horoscope (Kendras) and the domestic houses (1st through 7th):
                1. Kendra-Phala (Adhyaya 13): The four Kendras (1st, 4th, 7th, 10th) are the foundational pillars of the nativity. Benefics or planets in exaltation, Moolatrikona, or own sign in Kendras elevate the native to sovereign stature and public leadership.
                2. Parents, Siblings & Estate (Adhyaya 14): Paternal prosperity is judged from the Sun and 9th/10th houses; maternal happiness and landed property from the Moon and 4th house; siblings and courage from Mars and the 3rd house.
                3. Progeny, Intellect & Marriage (Adhyaya 15): A strong 5th Lord and Jupiter confer brilliant intellect and worthy children, while a well-dignified 7th Lord and Venus ensure a devoted, prosperous spouse.
            """.trimIndent(),
            chartRuleKey = "HS_KENDRA_PUTRA_KALATRA"
        ),

        // 7. Adhyayas 16 & 17: 8th to 12th Houses & Doctrine of Bhava Lords (Bhavadhipati Phala)
        HoraSaraShlokaEntity(
            id = 7L,
            skandhaCode = "GRAHA_BHAVA_PHALA",
            chapterNumber = 16,
            verseReference = "Adhyayas 16–17 • Shlokas 16.1–16.38 & 17.1–17.64",
            domainCategory = HoraSaraDomainFilter.KENDRA_BHAVESHA_YUTI.code,
            titleSanskrit = "अध्यायः १६–१७ • रन्ध्रधर्मकर्मलाभव्ययभावफलं भावेशफलाध्यायश्च",
            titleHindi = "अध्याय १६–१७ • अष्टम से द्वादश भाव तथा द्वादश भावेशों (भावाधिपति) का विशेष फल",
            titleEnglish = "Adhyayas 16–17 • 8th–12th Houses & Prithuyashas's Doctrine of the 12 Bhava Lords",
            shlokaSanskrit = """
                यस्य भावस्य कोऽधीशो बलवान् केन्द्रकोणगः ।
                तस्य भावस्य पुष्टिः स्याद् दुःस्थाने तद्विपर्ययः ॥ १७.३ ॥
                अष्टमेशो व्यये षष्ठे रिपुनाशं करोति हि ।
                नवमेशो दशमगो राजयोगकरः परः ॥ १६.२१, १७.४२ ॥
                IAST: yasya bhāvasya ko'dhīśo balavān kendrakoṇagaḥ |
                tasya bhāvasya puṣṭiḥ syād duḥsthāne tadviparyayaḥ || 17.3 ||
                aṣṭameśo vyaye ṣaṣṭhe ripunāśaṃ karoti hi |
                navameśo daśamago rājayogakaraḥ paraḥ || 16.21, 17.42 ||
            """.trimIndent(),
            arthHindi = """
                भावार्थ (अध्याय १६–१७): आचार्य पृथुयशस् अष्टम से द्वादश भाव के फलों तथा १२ भावेशों (House Lords) के स्थानापन्न नियमों का प्रतिपादन करते हैं:
                १. भावेश-सिद्धांत (अध्याय १७): जिस भाव का स्वामी बलवान होकर केन्द्र (१, ४, ७, १०) या त्रिकोण (५, ९) अथवा एकादश भाव में स्थित होता है, वह अपने भाव के समस्त शुभ फलों की पूर्ण वृद्धि करता है।
                २. धर्म-कर्म एवं लाभ उत्कर्ष: नवमेश (भाग्येश) और दशमेश (कर्मेश) का परस्पर सम्बन्ध या केन्द्र-त्रिकोण में होना सर्वोच्च राजयोग और स्थायी कीर्ति देता है; तथा एकादशेश का केन्द्र/त्रिकोण/धनेश से सम्बन्ध अथाह धन देता है।
                ३. दुःस्थान स्वामियों का विपरीत शुभ फल: षष्ठेश, अष्टमेश या द्वादशेश यदि एक-दूसरे के भाव (६, ८, १२) में ही सीमित रहें और लग्नेश बलवान हो, तो वे शत्रुओं, ऋण और संकटों का स्वतः नाश कर विपरीत राजयोग देते हैं।
            """.trimIndent(),
            meaningEnglish = """
                Translation & Commentary (Adhyayas 16–17): Prithuyashas formulates the authoritative laws governing the 8th through 12th houses and the 12 Bhava Lords (Bhavadhipati):
                1. Core Bhavesha Principle (17.3): Whichever house lord is strong in Shadbala and posited in a Kendra (1, 4, 7, 10), Trikona (5, 9), or 11th house causes the significations of its house to flourish abundantly.
                2. Dharma-Karma & Labha Synergy: The 9th Lord (Fortune) and 10th Lord (Action) placed in Kendras/Trikonas or in mutual exchange generate sovereign Dharma-Karmadhipati Raja Yoga, while the 11th Lord linked with the 1st/2nd/9th/10th produces continuous financial gains.
                3. Dusthana Reversal: When the 6th, 8th, or 12th lords occupy another Dusthana (6/8/12) while the Ascendant Lord is strong, they neutralize enemies, debts, and crises (Viparita Raja Yoga).
            """.trimIndent(),
            chartRuleKey = "HS_BHAVESHA_8_TO_12"
        ),

        // 8. Adhyaya 18: Graha-Drishti & Dwigraha-Trigraha Yuti Phala
        HoraSaraShlokaEntity(
            id = 8L,
            skandhaCode = "GRAHA_BHAVA_PHALA",
            chapterNumber = 18,
            verseReference = "Adhyaya 18 • Shlokas 18.1–18.54",
            domainCategory = HoraSaraDomainFilter.KENDRA_BHAVESHA_YUTI.code,
            titleSanskrit = "अध्यायः १८ • एकद्वित्र्यादिग्रहयोगफलाध्यायः (ग्रहसंयोगदृष्टिफलम्)",
            titleHindi = "अध्याय १८ • द्विग्रह, त्रिग्रह एवं बहुग्रह संयोग (युति) तथा दृष्टि-फल अध्याय",
            titleEnglish = "Adhyaya 18 • Planetary Conjunctions (Dwigraha & Trigraha Yutis) & Aspect Synthesis",
            shlokaSanskrit = """
                सूर्येन्दुजौ पाण्डित्यं च धनं कीर्तिं प्रयच्छतः ।
                गुरुचन्द्रौ महायोगं शुक्रज्ञौ राजवल्लभम् ॥ १८.१२ ॥
                त्रयो वा चत्वारो यत्र समवेताः शुभग्रहाः ।
                तद्भावफलसम्पत्तिं कुर्वन्ति विपुलं नृणाम् ॥ १८.४५ ॥
                IAST: sūryendujau pāṇḍityaṃ ca dhanaṃ kīrtiṃ prayacchataḥ |
                gurucandrau mahāyogaṃ śukrajñau rājavallabham || 18.12 ||
                trayo vā catvāro yatra samavetāḥ śubhagrahāḥ |
                tadbhāvaphalasampattiṃ kurvanti vipulaṃ nṛṇām || 18.45 ||
            """.trimIndent(),
            arthHindi = """
                भावार्थ (अध्याय १८): आचार्य पृथुयशस् दो, तीन या अधिक ग्रहों के एक ही राशि/भाव में संयोग (युति) और परस्पर दृष्टि का फल स्पष्ट करते हैं:
                १. प्रमुख शुभ द्विग्रह योग: सूर्य-बुध की युति (बुधादित्य) पाण्डित्य, गणित-कौशल और यश देती है; गुरु-चन्द्र की युति (गजकेसरी) अक्षय कीर्ति और नेतृत्व देती है; बुध-शुक्र की युति (लक्ष्मी-सरस्वती) कला, वाणिज्य और राजसम्मान देती है; तथा गुरु-शुक्र या गुरु-बुध की युति उच्च शास्त्र-ज्ञान और ऐश्वर्य देती है।
                २. त्रिग्रह एवं चतुर्ग्रह संयोग: जिस भाव में तीन या चार ग्रह (विशेषतः शुभ या मित्र ग्रह) एकत्र होते हैं, उस भाव के कारकत्त्व जातक के जीवन के केंद्रीय धुरी बन जाते हैं और उसे असाधारण प्रसिद्धि दिलाते हैं।
            """.trimIndent(),
            meaningEnglish = """
                Translation & Commentary (Adhyaya 18): Prithuyashas analyzes the alchemy of 2-planet, 3-planet, and multi-planet conjunctions (Yutis) and mutual aspects:
                1. Signature Dwigraha Conjunctions: Sun + Mercury (Budhaditya) bestows scholarship, analytical brilliance, and fame; Moon + Jupiter (Gajakesari) confers noble leadership and enduring prosperity; Mercury + Venus grants diplomacy, artistic elegance, and commercial wealth; Mars + Jupiter (Guru-Mangala) yields principled executive command.
                2. Three- and Four-Planet Clusters: Whenever three or more planets conjoin in a single Rasi, that house becomes the gravitational center of the native's destiny, amplifying its significations when supported by benefic aspect or dignity.
            """.trimIndent(),
            chartRuleKey = "HS_GRAHA_YUTI_DRISHTI"
        ),

        // 9. Adhyaya 19: Chandra-Yogas (Sunapha, Anapha, Durudhara, Kemadruma, Adhi-Yoga & Vasumati)
        HoraSaraShlokaEntity(
            id = 9L,
            skandhaCode = "CHANDRA_RAJAYOGA_NAKSHATRA_STRI",
            chapterNumber = 19,
            verseReference = "Adhyaya 19 • Shlokas 19.1–19.38",
            domainCategory = HoraSaraDomainFilter.CHANDRA_SURYA_RAJAYOGA.code,
            titleSanskrit = "अध्यायः १९ • चन्द्रयोगाध्यायः (सुनफा-अनफा-दुरुधरा-अधियोग-वसुमत्यादयः)",
            titleHindi = "अध्याय १९ • चन्द्र-योग अध्याय (सुनफा, अनफा, दुरुधरा, केमद्रुम-भंग, अधियोग एवं वसुमती)",
            titleEnglish = "Adhyaya 19 • Chandra Yogas: Sunapha, Anapha, Durudhara, Adhi-Yoga & Vasumati Wealth",
            shlokaSanskrit = """
                शशिनो मेषगे वापि कुत्रापि शुभसंयुते ।
                षट्सप्ताष्टमगाः सौम्या अधियोगो नृपादिकृत् ॥ १९.१८ ॥
                उपचयसंस्थाः सर्वे सौम्या लग्नाच्छशाङ्कतो वापि ।
                वसुमतियोगो नित्यं बहुधनसम्पत्तिदः प्रोक्तः ॥ १९.२६ ॥
                IAST: śaśino meṣage vāpi kutrāpi śubhasaṃyute |
                ṣaṭsaptāṣṭamagāḥ saumyā adhiyogo nṛpādikṛt || 19.18 ||
                upacayasaṃsthāḥ sarve saumyā lagnācchaśāṅkato vāpi |
                vasumatiyogo nityaṃ bahudhanasampattidaḥ proktaḥ || 19.26 ||
            """.trimIndent(),
            arthHindi = """
                भावार्थ (अध्याय १९): होरासार का उन्नीसवाँ अध्याय चन्द्र-योगों के लिए अत्यंत प्रसिद्ध है। आचार्य पृथुयशस् कहते हैं:
                १. सुनफा, अनफा एवं दुरुधरा: चन्द्रमा से द्वितीय भाव में ग्रह (सूर्य के अतिरिक्त) होने पर 'सुनफा' (स्वोपार्जित धन व बुद्धि), द्वादश में होने पर 'अनफा' (कीर्ति, स्वास्थ्य व उदारता), तथा दोनों ओर ग्रह होने पर 'दुरुधरा योग' (वाहन, सम्पत्ति व अटूट सुख) बनता है। चन्द्र या लग्न से केन्द्र में कोई भी ग्रह होने पर केमद्रुम भंग होकर 'केमद्रुम-भंग राजयोग' बनता है।
                २. चन्द्र-अधियोग (श्लोक १९.१८): चन्द्रमा से ६, ७ और ८वें भाव में शुभ ग्रह (बुध, गुरु, शुक्र) स्थित हों, तो 'अधियोग' बनता है जो जातक को राजा, मंत्री या सेनापति के समान अधिकार, दीर्घायु और निष्कंटक ऐश्वर्य देता है।
                ३. वसुमती योग (श्लोक १९.२६): लग्न या चन्द्रमा से उपचय भावों (३, ६, १०, ११) में शुभ ग्रह स्थित हों तो 'वसुमती योग' बनता है, जिससे जातक के पास सदैव प्रचुर कोष और स्वतन्त्र ऐश्वर्य रहता है।
            """.trimIndent(),
            meaningEnglish = """
                Translation & Commentary (Adhyaya 19): Adhyaya 19 of Hora Sara is one of the most authoritative classical treatises on Lunar Yogas:
                1. Sunapha, Anapha & Durudhara: Planets (other than the Sun) in the 2nd from the Moon form Sunapha Yoga (self-earned wealth and intelligence); in the 12th from the Moon, Anapha Yoga (dignity, health, and renown); in both 2nd and 12th, Durudhara Yoga (abundance of vehicles, estates, and retainers). Planets in Kendra from Lagna or Moon cancel Kemadruma completely.
                2. Chandra Adhi-Yoga (19.18): Natural benefics (Mercury, Jupiter, Venus) occupying the 6th, 7th, and 8th houses from the Moon produce Adhi-Yoga, elevating the native to a sovereign, minister, or chief executive free from fear and disease.
                3. Vasumati Yoga (19.26): Benefics occupying the Upachaya houses (3rd, 6th, 10th, 11th) from either the Lagna or the Moon generate Vasumati Yoga, bestowing overflowing treasury and lifelong financial independence.
            """.trimIndent(),
            chartRuleKey = "HS_CHANDRA_ADHI_VASUMATI"
        ),

        // 10. Adhyaya 20: Surya-Yogas (Vesi, Vasi, Ubhayachari) & Ravi-Prabhava
        HoraSaraShlokaEntity(
            id = 10L,
            skandhaCode = "CHANDRA_RAJAYOGA_NAKSHATRA_STRI",
            chapterNumber = 20,
            verseReference = "Adhyaya 20 • Shlokas 20.1–20.28",
            domainCategory = HoraSaraDomainFilter.CHANDRA_SURYA_RAJAYOGA.code,
            titleSanskrit = "अध्यायः २० • सूर्ययोगाध्यायः (वेशि-वाशि-उभयचारीयोगाः)",
            titleHindi = "अध्याय २० • सूर्य-योग अध्याय (वेशि, वाशि एवं उभयचारी योग)",
            titleEnglish = "Adhyaya 20 • Surya Yogas: Vesi, Vasi & Ubhayachari Solar Flank Yogas",
            shlokaSanskrit = """
                सूर्याद् द्वितीये वेशिः स्याद् द्वादशे वाशिरुच्यते ।
                उभयस्थैरुभयचारी चन्द्रादन्यैर्ग्रहैः स्मृतः ॥ २०.२ ॥
                सौम्यैर्वेश्यादियोगाः स्युर्धनविद्यायशःप्रदाः ।
                उभयचारी नृपतुल्यः सर्वसम्पत्समन्वितः ॥ २०.६ ॥
                IAST: sūryād dvitīye veśiḥ syād dvādaśe vāśirucyate |
                ubhayasthairubhayacārī candrādanyairgrahaiḥ smṛtaḥ || 20.2 ||
                saumyairveśyādiyogāḥ syurdhanavidyāyaśaḥpradāḥ |
                ubhayacārī nṛpatulyaḥ sarvasampatsamanvitaḥ || 20.6 ||
            """.trimIndent(),
            arthHindi = """
                भावार्थ (अध्याय २०): आचार्य पृथुयशस् चन्द्र-योगों के अनन्तर सूर्य से बनने वाले तीन प्रमुख सौर-योगों का निरूपण करते हैं:
                १. वेशि योग (Vesi Yoga): चन्द्रमा के अतिरिक्त कोई ग्रह सूर्य से द्वितीय भाव में स्थित हो तो 'वेशि योग' होता है। शुभ ग्रहों से बनने वाला वेशि योग जातक को सत्यवादी, सन्तुलित, विद्वान् और धनी बनाता है।
                २. वाशि योग (Vasi Yoga): सूर्य से द्वादश भाव में ग्रह होने पर 'वाशि योग' बनता है, जो जातक को राज-कृपा, स्मृति-मेधा और उच्च प्रशासनिक कौशल प्रदान करता है।
                ३. उभयचारी योग (Ubhayachari Yoga): जब सूर्य के दोनों ओर (द्वितीय और द्वादश भाव में) ग्रह स्थित हों, तो 'उभयचारी योग' बनता है। ऐसे जातक का व्यक्तित्व राजा के समान तेजस्वी, धैर्यशाली और समस्त सुख-साधनों से सम्पन्न होता है।
            """.trimIndent(),
            meaningEnglish = """
                Translation & Commentary (Adhyaya 20): Prithuyashas expounds the three classical Solar Yogas formed around the natal Sun (excluding the Moon):
                1. Vesi Yoga: Formed when planets occupy the 2nd house from the Sun, granting truthfulness, financial stability, eloquence, and balanced judgment.
                2. Vasi Yoga: Formed when planets occupy the 12th house from the Sun, conferring royal/institutional patronage, sharp memory, and philosophical depth.
                3. Ubhayachari Yoga: Formed when planets flank the Sun on both sides (2nd and 12th from the Sun), creating a royal shield around the soul-significator and endowing the native with kingly composure, broad shoulders, and multi-faceted prosperity.
            """.trimIndent(),
            chartRuleKey = "HS_SURYA_VESI_VASI_UBHAYACHARI"
        ),

        // 11. Adhyayas 21 & 22: Raja-Yoga-Adhyaya & Nabhasa-Yoga-Bheda
        HoraSaraShlokaEntity(
            id = 11L,
            skandhaCode = "CHANDRA_RAJAYOGA_NAKSHATRA_STRI",
            chapterNumber = 21,
            verseReference = "Adhyayas 21–22 • Shlokas 21.1–21.52 & 22.1–22.38",
            domainCategory = HoraSaraDomainFilter.CHANDRA_SURYA_RAJAYOGA.code,
            titleSanskrit = "अध्यायः २१–२२ • राजयोगाध्यायः नाभसयोगभेदाध्यायश्च",
            titleHindi = "अध्याय २१–२२ • सार्वभौम राजयोग एवं नाभस-योग भेद अध्याय",
            titleEnglish = "Adhyayas 21–22 • Sovereign Raja Yogas & Classical Nabhasa Patterns",
            shlokaSanskrit = """
                त्रयस्त्रयश्चत्वारो वा स्वोच्चस्वक्षेत्रमाश्रिताः ।
                केन्द्रस्था जनयन्त्याशु राजानं पृथिवीपतिम् ॥ २१.४ ॥
                लग्नपञ्चमभाग्येशाः परस्परसमन्विताः ।
                दीर्घायुषं च राजानं कुर्वन्ति श्रीसमन्वितम् ॥ २१.१९ ॥
                IAST: trayastrayaścatvāro vā svoccasvakṣetramāśritāḥ |
                kendrasthā janayantyāśu rājānaṃ pṛthivīpatim || 21.4 ||
                lagnapañcamabhāgyeśāḥ parasparasamanvitāḥ |
                dīrghāyuṣaṃ ca rājānaṃ kurvanti śrīsamanvitam || 21.19 ||
            """.trimIndent(),
            arthHindi = """
                भावार्थ (अध्याय २१–२२): आचार्य पृथुयशस् राजयोगों और नाभस योगों का भव्य विवेचन करते हैं:
                १. उच्च/स्वक्षेत्री राजयोग (श्लोक २१.४): यदि जन्मकुण्डली में तीन या चार ग्रह अपनी उच्च राशि, मूलत्रिकोण या स्वराशि में होकर केन्द्र या त्रिकोण में स्थित हों, तो जातक सामान्य कुल में जन्म लेकर भी राजा या सर्वोच्च राष्ट्राध्यक्ष/उद्योगपति बनता है।
                २. लग्न-पंचम-नवम व दशम राजयोग (श्लोक २१.१९): लग्नेश, पंचमेश, नवमेश और दशमेश का परस्पर संयोग, दृष्टि या स्थान-परिवर्तन जातक को दीर्घायु, श्री-सम्पन्न और निष्कंटक प्रभुत्व प्रदान करता है।
                ३. नाभस योग (अध्याय २२): ग्रहों के आश्रय (रज्जु, मुसल, नल), दल (माला, सर्प) और आकृति (गदा, शकट, विहग, शृंगाटक, हल, वज्र, पद्म, छत्र, नौका, कूट, वीणा, दामिनी, पाश, केदार, शूल, युग, गोल) से बनने वाले ३२ नाभस योग जीवन भर अपनी विशिष्ट छाप रखते हैं।
            """.trimIndent(),
            meaningEnglish = """
                Translation & Commentary (Adhyayas 21–22): Prithuyashas sets forth the royal combinations (Raja Yogas) and the 32 structural sky-patterns (Nabhasa Yogas):
                1. Multi-Planet Exaltation/Swakshetra Raja Yoga (21.4): When three or more planets occupy their exaltation, Moolatrikona, or own signs in Kendras/Trikonas, even a native of modest birth ascends to sovereign leadership and eminence.
                2. Trikona-Kendra Sovereign Alliance (21.19): Mutual conjunction, aspect, or exchange among the 1st, 5th, 9th, and 10th lords bestows long life, Sri-Lakshmi fortune, and commanding authority.
                3. Nabhasa Yogas (Adhyaya 22): The Ashraya (Rajju, Musala, Nala), Dala (Mala, Sarpa), and Sankhya/Akriti Yogas (Vina, Damini, Pasha, Kedara, Shula, Yuga, Gola, Padma, Chatra) operate subtly across every Mahadasha throughout life.
            """.trimIndent(),
            chartRuleKey = "HS_RAJAYOGA_NABHASA"
        ),

        // 12. Adhyayas 23, 24 & 25: Dhana-Yogas, Pravrajya (Asceticism) & Avayoga-Parihara
        HoraSaraShlokaEntity(
            id = 12L,
            skandhaCode = "CHANDRA_RAJAYOGA_NAKSHATRA_STRI",
            chapterNumber = 23,
            verseReference = "Adhyayas 23–25 • Shlokas 23.1–25.36",
            domainCategory = HoraSaraDomainFilter.DHANA_PRAVRAJYA_NAKSHATRA.code,
            titleSanskrit = "अध्यायः २३–२५ • धनदारिद्र्ययोगाध्यायः प्रव्रज्यायोगाध्यायोऽवयोगाध्यायश्च",
            titleHindi = "अध्याय २३–२५ • महाधन योग, प्रव्रज्या (संन्यास/अध्यात्म) योग एवं अवयोग-परिहार",
            titleEnglish = "Adhyayas 23–25 • Millionaire Dhana Yogas, Pravrajya (Spiritual Renunciation) & Yoga Cancellation",
            shlokaSanskrit = """
                धनेशो लाभराशिस्थो लाभेशो वा धनस्थितः ।
                लग्नेशेन युतो दृष्टो महाधनपतिर्भवेत् ॥ २३.५ ॥
                चत्वारो वा त्रयो वापि बलिनो ह्येकराशिगाः ।
                प्रव्रज्यां जनयन्त्येते दशमेशेन संयुताः ॥ २४.३ ॥
                IAST: dhaneśo lābharāśistho lābheśo vā dhanasthitaḥ |
                lagneśena yuto dṛṣṭo mahādhanapatirbhavet || 23.5 ||
                catvāro vā trayo vāpi balino hyekarāśigāḥ |
                pravrajyāṃ janayantyetedaśameśena saṃyutāḥ || 24.3 ||
            """.trimIndent(),
            arthHindi = """
                भावार्थ (अध्याय २३–२५): आचार्य पृथुयशस् धन-सम्पत्ति, आध्यात्मिक संन्यास (प्रव्रज्या) तथा योग-भंग (अवयोग) के नियमों का निरूपण करते हैं:
                १. महाधन योग (अध्याय २३): धनेश (द्वितीयेश) एकादश भाव में और लाभेश (एकादशेश) द्वितीय भाव में हो, अथवा ये दोनों लग्नेश, पंचमेश या नवमेश से युत/दृष्ट होकर केन्द्र में हों, तो जातक कोटिपती (महाधनी) होता है।
                २. प्रव्रज्या एवं ब्रह्मज्ञान योग (अध्याय २४): एक ही भाव में चार या अधिक बलवान ग्रह दशमेश या नवमेश के साथ एकत्र हों, अथवा चन्द्रमा द्रेष्काणेश/नवांशेश से शनि या गुरु द्वारा दृष्ट हो, तो जातक उच्च कोटि का तत्त्वज्ञानी, योगी या आध्यात्मिक मार्गदर्शक बनता है।
                ३. अवयोग-परिहार (अध्याय २५): यदि धनेश व लाभेश अस्त हों या ६/८/१२ में पाप-पीड़ित हों तो धन में बाधा आती है, किन्तु गुरु या शुक्र की शुभ दृष्टि से उस अवयोग का पूर्ण परिहार हो जाता है।
            """.trimIndent(),
            meaningEnglish = """
                Translation & Commentary (Adhyayas 23–25): Prithuyashas contrasts material abundance (Dhana Yogas), spiritual renunciation (Pravrajya), and obstruction-cancellation (Avayoga-Parihara):
                1. Maha-Dhana Yogas (Adhyaya 23): Exchange, conjunction, or mutual aspect between the 2nd Lord (Dhana) and 11th Lord (Labha), reinforced by the 1st, 5th, or 9th Lord in a Kendra/Trikona, creates a multi-millionaire treasury.
                2. Pravrajya & Spiritual Mastery (Adhyaya 24): When four or more strong planets assemble in one sign with the 10th or 9th Lord, or when the Moon's dispositor is aspected solely by Saturn/Jupiter, the native is drawn to profound philosophical wisdom, detachment, or spiritual leadership.
                3. Avayoga Cancellation (Adhyaya 25): Combustion or Dusthana affliction to wealth lords is neutralized when Jupiter, Venus, or a strong Ascendant Lord aspects the key Artha houses.
            """.trimIndent(),
            chartRuleKey = "HS_DHANA_PRAVRAJYA_AVAYOGA"
        ),

        // 13. Adhyaya 26: Nakshatra-Jataka-Phala (27 Lunar Mansions from Ashwini to Revati)
        HoraSaraShlokaEntity(
            id = 13L,
            skandhaCode = "CHANDRA_RAJAYOGA_NAKSHATRA_STRI",
            chapterNumber = 26,
            verseReference = "Adhyaya 26 • Shlokas 26.1–26.58",
            domainCategory = HoraSaraDomainFilter.DHANA_PRAVRAJYA_NAKSHATRA.code,
            titleSanskrit = "अध्यायः २६ • नक्षत्रजातकफलाध्यायः (अश्विन्यादिसप्तविंशतिनक्षत्रफलम्)",
            titleHindi = "अध्याय २६ • सत्ताईस नक्षत्र जातक-फल अध्याय (अश्विनी से रेवती पर्यन्त जन्म-नक्षत्र फल)",
            titleEnglish = "Adhyaya 26 • 27 Janma Nakshatra Natal Portraits (Ashwini through Revati)",
            shlokaSanskrit = """
                अश्विन्यां प्रियभूषणः सुभगवाग् दक्षो महात्मा धनी ।
                रोहिण्यां सत्यशुचिः प्रियंवदमतिः स्थिराशयः सुन्दरी ॥ २६.२, २६.५ ॥
                पुष्ये शान्तमनाः सुशीलधनवान् शास्त्रप्रियो धार्मिकः ।
                रेवत्यां परिपूर्णदेहसुभगः शूरो धनी पण्डितः ॥ २६.९, २६.२८ ॥
                IAST: aśvinyāṃ priyabhūṣaṇaḥ subhagavāg dakṣo mahātmā dhanī |
                rohiṇyāṃ satyaśuciḥ priyaṃvadamatiḥ sthirāśayaḥ sundarī || 26.2, 26.5 ||
                puṣye śāntamanāḥ suśīladhanavān śāstrapriyo dhārmikaḥ |
                revatyāṃ paripūrṇadehasubhagaḥ śūro dhanī paṇḍitaḥ || 26.9, 26.2८ ||
            """.trimIndent(),
            arthHindi = """
                भावार्थ (अध्याय २६): होरासार का छब्बीसवाँ अध्याय जन्म-नक्षत्र (चन्द्र-नक्षत्र) के आधार पर जातक के मनोविज्ञान, भाग्य और जीवन-चक्र का अत्यन्त सजीव चित्रण करता है:
                १. देव, मनुष्य एवं राक्षस गण नक्षत्रों का वैशिष्ट्य: अश्विनी, मृगशिरा, पुनर्वसु, पुष्य, हस्त, स्वाती, अनुराधा, श्रवण और रेवती (देव-गण) में जन्मा जातक सात्त्विक, विद्या-प्रेमी, मधुरभाषी और प्रतिष्ठित होता है; रोहिणी, आर्द्रा, पूर्वा/उत्तरात्रय एवं भरणी (मनुष्य-गण) में जन्मा जातक कर्मठ, व्यवहार-कुशल और लोक-संग्रही होता है; तथा कृत्तिका, आश्लेषा, मघा, चित्रा, विशाखा, ज्येष्ठा, मूल, धनिष्ठा और शतभिषा में जन्मा जातक तेजस्वी, निर्भीक और सूक्ष्म-दर्शी होता है।
                २. नक्षत्रेश एवं चरण (पाद) का प्रभाव: जन्म-नक्षत्र का स्वामी यदि स्वोच्च/मित्र राशि या केन्द्र-त्रिकोण में हो और जन्म-नक्षत्र का पाद (नवांश) पुष्कर या वर्गोत्तम हो, तो नक्षत्र के समस्त उत्तम गुण सौ गुना फलित होते हैं।
            """.trimIndent(),
            meaningEnglish = """
                Translation & Commentary (Adhyaya 26): Adhyaya 26 of Hora Sara is famous for its vivid psychological and destiny portraits across all 27 Janma Nakshatras from Ashwini to Revati:
                1. Nakshatra Temperament & Destiny: Each lunar mansion imprints a specific cognitive signature—e.g., Ashwini grants swift healing and enterprise; Rohini confers artistic magnetism and steadfastness; Pushya bestows dharmic scholarship and nourishment; Magha grants royal ancestry and authority; Hasta confers manual/intellectual dexterity; Shravana grants erudition and wide renown; Revati confers grace, scholarship, and wealth.
                2. Nakshatra Lord & Pada Amplification: When the ruler of the Janma Nakshatra is strong in a Kendra/Trikona and the Moon's Pada (Navamsa) is well-dignified, the highest auspicious promise of the birth star manifests effortlessly.
            """.trimIndent(),
            chartRuleKey = "HS_27_NAKSHATRA_PHALA"
        ),

        // 14. Adhyayas 27 & 28: Maha-Dasha & Antardasha Phala (Shadbala-Weighted Periods)
        HoraSaraShlokaEntity(
            id = 14L,
            skandhaCode = "CHANDRA_RAJAYOGA_NAKSHATRA_STRI",
            chapterNumber = 27,
            verseReference = "Adhyayas 27–28 • Shlokas 27.1–27.58 & 28.1–28.62",
            domainCategory = HoraSaraDomainFilter.DASHA_KARMA_STRI.code,
            titleSanskrit = "अध्यायः २७–२८ • महादशाफलाध्यायोऽन्तर्दशाफलाध्यायश्च (बलानुरूपदशाफलम्)",
            titleHindi = "अध्याय २७–२८ • महादशा एवं अन्तर्दशा फल अध्याय (षड्बल, उच्च व नवांश आधारित दशा-फल)",
            titleEnglish = "Adhyayas 27–28 • Mahadasha & Antardasha Results by Planetary Strength, Dignity & Navamsa",
            shlokaSanskrit = """
                यस्य ग्रहस्य याम्यादिबलं पूर्णं प्रजायते ।
                तस्य दशागमे नित्यं राज्यलाभो महोदयः ॥ २७.३ ॥
                दशानाथस्य मित्रं यो केन्द्रकोणगतो ग्रहः ।
                तस्यान्तर्दशाकाले तु सर्वसिद्धिः प्रजायते ॥ २८.९ ॥
                IAST: yasya grahasya yāmyādibalaṃ pūrṇaṃ prajāyate |
                tasya daśāgame nityaṃ rājyalābho mahodayaḥ || 27.3 ||
                daśānāthasya mitraṃ yo kendrakoṇagato grahaḥ |
                tasyāntardaśākāle tu sarvasiddhiḥ prajāyate || 28.9 ||
            """.trimIndent(),
            arthHindi = """
                भावार्थ (अध्याय २७–२८): आचार्य पृथुयशस् महादशा और अन्तर्दशा (भुक्ति) के फलों का सूक्ष्म नियम प्रतिपादित करते हैं:
                १. महादशा फल का मूल मानदण्ड (अध्याय २७): जो ग्रह जन्मकुण्डली में षड्बल से पूर्ण हो, उच्च, मूलत्रिकोण, स्वराशि या वर्गोत्तम नवांश में हो, उसकी महादशा आने पर राज्य-लाभ, पदोन्नति, भूमि-वाहन और महान् अभ्युदय होता है।
                २. अन्तर्दशा (भुक्ति) सामंजस्य नियम (अध्याय २८): महादशानाथ से जो अन्तर्दशानाथ केन्द्र (१, ४, ७, १०) या त्रिकोण (५, ९) अथवा लाभ (११) में हो तथा पञ्चधा मैत्री में मित्र हो, उसकी भुक्ति में समस्त कार्यों की सिद्धि और राजयोग का पूर्ण फल प्राप्त होता है। इसके विपरीत ६/८ (षडष्टक) में स्थित शत्रु ग्रह की भुक्ति में सावधानी एवं जप-दान आवश्यक होता है।
            """.trimIndent(),
            meaningEnglish = """
                Translation & Commentary (Adhyayas 27–28): Prithuyashas establishes the classical rules for evaluating planetary Mahadashas and Antardashas (Bhuktis):
                1. Mahadasha Quality by Dignity & Shadbala (Adhyaya 27): A planet endowed with high Shadbala, occupying its exaltation, Moolatrikona, own sign, or Vargottama/Pushkara Navamsa, delivers elevation to leadership, wealth acquisition, and family celebration during its Mahadasha.
                2. Antardasha Relational Geometry (Adhyaya 28): An Antardasha (Bhukti) lord that is friendly to the Mahadasha lord and placed in a Kendra (1, 4, 7, 10), Trikona (5, 9), or 11th from it unlocks the full fruition of natal Raja and Dhana Yogas.
            """.trimIndent(),
            chartRuleKey = "HS_MAHADASA_ANTARDASA"
        ),

        // 15. Adhyayas 29 & 30: Karma-Jiva-Adhyaya (Livelihood by 10th House & Navamsa) & Niryana
        HoraSaraShlokaEntity(
            id = 15L,
            skandhaCode = "CHANDRA_RAJAYOGA_NAKSHATRA_STRI",
            chapterNumber = 29,
            verseReference = "Adhyayas 29–30 • Shlokas 29.1–29.42 & 30.1–30.28",
            domainCategory = HoraSaraDomainFilter.DASHA_KARMA_STRI.code,
            titleSanskrit = "अध्यायः २९–३० • कर्मजीवाध्यायः (दशमभाव-नवांशेशजीविकानिर्णयः) निर्याणफलाध्यायश्च",
            titleHindi = "अध्याय २९–३० • कर्मजीव अध्याय (दशम भाव एवं दशमेश के नवांशेश से आजीविका निर्णय) व निर्याण विचार",
            titleEnglish = "Adhyayas 29–30 • Karma-Jiva (Livelihood via 10th House & Navamsa Dispositor) & Final Culmination",
            shlokaSanskrit = """
                लग्नाद्वा चन्द्रतो वापि दशमे यो ग्रहो बली ।
                तत्स्वामी यत्र नवांशे तदीशाद्वृत्तिमादिशेत् ॥ २९.२ ॥
                अर्कांशे नृपसेवादिश् चन्द्रे जलमणिप्रभुः ।
                भौमे सेनाग्निकर्माणि सौम्ये लेखनवाणिजम् ॥ २९.६ ॥
                गुरौ देवद्विजज्ञानं भृगौ रत्नगजादिकम् ।
                शन्यंशे शिल्पकर्माणि बहुभृत्यसमाश्रयः ॥ २९.८ ॥
                IAST: lagnādvā candrato vāpi daśame yo graho balī |
                tatsvāmī yatra navāṃśe tadīśādvṛttimādiśet || 29.2 ||
                guraudevadvijajñānaṃ bhṛgau ratnagajādikam |
                śanyaṃśe śilpakarmāṇi bahubhṛtyasamāśrayaḥ || 29.8 ||
            """.trimIndent(),
            arthHindi = """
                भावार्थ (अध्याय २९–३०): वराहमिहिर की परम्परा को आगे बढ़ाते हुए आचार्य पृथुयशस् 'कर्मजीव अध्याय' (अध्याय २९) में आजीविका (Profession) का अचूक सूत्र देते हैं:
                १. दशम भाव एवं नवांशेश सूत्र (श्लोक २९.२): लग्न, चन्द्रमा और सूर्य—इन तीनों में जो सर्वाधिक बलवान हो, उससे दशम भाव में स्थित ग्रह से आजीविका जानें। यदि दशम भाव रिक्त हो, तो दशमेश जिस नवांश (D-9) में स्थित हो, उस नवांश के स्वामी (Navamsa Dispositor) से जातक का मुख्य व्यवसाय निश्चित होता है।
                २. सप्तग्रह नवांश-आजीविका:
                • सूर्य नवांश: राजसेवा, प्रशासन, चिकित्सा, औषधि एवं नेतृत्व।
                • चन्द्र नवांश: जल-व्यापार, मोती/रत्न, कृषि, जन-सम्पर्क एवं यात्रा।
                • मंगल नवांश: सेना, रक्षा, इंजीनियरिंग, धातु/अग्नि कर्म एवं साहस।
                • बुध नवांश: लेखन, सॉफ्टवेयर/गणित, लेखा, वाणिज्य, प्रकाशन एवं राजदूत।
                • गुरु नवांश: शिक्षा, न्याय, वित्त/बैंकिंग, धर्म-दर्शन एवं उच्च परामर्श।
                • शुक्र नवांश: कला, आभूषण/रत्न, वाहन, सौन्दर्य, होटल एवं वैभव-उद्योग।
                • शनि नवांश: उद्योग, निर्माण, खनिज, शिल्प-कर्म एवं विशाल जन-संगठन।
            """.trimIndent(),
            meaningEnglish = """
                Translation & Commentary (Adhyayas 29–30): In Adhyaya 29 (Karma-Jiva), Prithuyashas elaborates the celebrated Varahamihira-school algorithm for determining career and source of wealth:
                1. The 10th-House & Navamsa Dispositor Rule (29.2): Examine the 10th house from the strongest of the Lagna, Moon, or Sun. Planets occupying that 10th house directly shape the profession; if unoccupied (or in synthesis with occupants), trace the sign lord of the Navamsa (D-9) occupied by the 10th Lord:
                • Sun's Navamsa: State administration, executive leadership, medicine, and public authority.
                • Moon's Navamsa: Maritime/liquid commerce, hospitality, pearls, agriculture, and public dealings.
                • Mars's Navamsa: Defense, engineering, metallurgy, surgery, real estate, and strategic command.
                • Mercury's Navamsa: Computing/mathematics, writing, accounting, trade, law, and diplomacy.
                • Jupiter's Navamsa: Law, academia, treasury/banking, advisory boards, and dharmic institutions.
                • Venus's Navamsa: Fine arts, luxury goods, gems, media, vehicles, and hospitality.
                • Saturn's Navamsa: Heavy industry, architecture/infrastructure, manufacturing, and large-scale labor management.
            """.trimIndent(),
            chartRuleKey = "HS_KARMA_JIVA_NAVAMSA"
        ),

        // 16. Adhyayas 31 & 32: Stri-Jataka (Female Horoscopy & Trimshamsa) & Upasamhara
        HoraSaraShlokaEntity(
            id = 16L,
            skandhaCode = "CHANDRA_RAJAYOGA_NAKSHATRA_STRI",
            chapterNumber = 31,
            verseReference = "Adhyayas 31–32 • Shlokas 31.1–31.48 & 32.1–32.22",
            domainCategory = HoraSaraDomainFilter.DASHA_KARMA_STRI.code,
            titleSanskrit = "अध्यायः ३१–३२ • स्त्रीजातकाध्यायः (माङ्गल्य-त्रिंशांशविचारः) ग्रन्थोपसंहाराध्यायश्च",
            titleHindi = "अध्याय ३१–३२ • स्त्री-जातक अध्याय (सौभाग्य, सप्तम/अष्टम एवं त्रिंशांश विचार) व उपसंहार",
            titleEnglish = "Adhyayas 31–32 • Stri-Jataka (Female Horoscopy, Mangalya & Trimshamsa D-30) & Epilogue",
            shlokaSanskrit = """
                लग्नेन्दुसमराशिस्थौ सुभगां कुरुतः स्त्रियम् ।
                सप्तमे शुभसंयुक्ते पत्या सौख्यं निरन्तरम् ॥ ३१.३ ॥
                अष्टमे शुभदृष्टे तु दीर्घमाङ्गल्यशालिनी ।
                त्रिंशांशेशगुणाज्ज्ञेयं शीलं रूपं च योषिताम् ॥ ३१.१८ ॥
                IAST: lagnendusamaraśisthau subhagāṃ kurutaḥ striyam |
                saptame śubhasaṃyukte patyā saukhyaṃ nirantaram || 31.3 ||
                aṣṭame śubhadṛṣṭe tu dīrghamāṅgalyaśālinī |
                triṃśāṃśeśaguṇājjñeyaṃ śīlaṃ rūpaṃ ca yoṣitām || 31.18 ||
            """.trimIndent(),
            arthHindi = """
                भावार्थ (अध्याय ३१–३२): होरासार के अंतिम दो अध्यायों में आचार्य पृथुयशस् स्त्री-जातक, त्रिंशांश (D-30) और ग्रन्थ के उपसंहार का वर्णन करते हैं:
                १. सौभाग्य एवं दाम्पत्य विचार (अध्याय ३१): लग्न और चन्द्रमा सम (सौम्य) राशियों में शुभ ग्रहों से दृष्ट हों, तो स्त्री सुशीला, रूपवती और राजलक्ष्मी-सम्पन्न होती है। सप्तम भाव से पति का स्वभाव व सुख तथा अष्टम भाव (मांगल्य स्थान) से अखण्ड सौभाग्य और दीर्घायु का विचार किया जाता है।
                २. त्रिंशांश (D-30) का महत्त्व (श्लोक ३१.१८): लग्न या चन्द्रमा जिस ग्रह के त्रिंशांश (मंगल, शनि, गुरु, बुध या शुक्र) में पड़ता है, उसके अनुसार जातक के शील, तेज, बुद्धिमत्ता और सात्त्विकता का निर्धारण होता है—गुरु, बुध और शुक्र के त्रिंशांश में जन्म अत्यंत श्रेष्ठ, विद्वत्तापूर्ण और सम्मानजनक माना गया है।
                ३. उपसंहार (अध्याय ३२): वराहमिहिर के पुत्र पृथुयशस् द्वारा रचित इस बत्तीस-अध्यायी 'होरासार' का स्वाध्याय करने वाला ज्योतिषी कालचक्र और जन्म-प्रारब्ध के गूढ़ रहस्यों को प्रत्यक्ष देखता है।
            """.trimIndent(),
            meaningEnglish = """
                Translation & Commentary (Adhyayas 31–32): In the concluding chapters of Hora Sara, Prithuyashas expounds Stri-Jataka (female horoscopy and partner harmony), Trimshamsa (D-30) diagnostics, and the treatise's benediction:
                1. Subhaga & Mangalya-Sthana (Adhyaya 31): When the Lagna and Moon occupy even/harmonious signs aspected by benefics, they confer grace, dignity, and prosperity; the 7th house governs conjugal happiness and partner character, while the 8th house (Mangalya-Sthana) governs marital longevity and shared vitality.
                2. Trimshamsa (D-30) Ruler Diagnostics (31.18): The ruler of the Trimshamsa (Mars, Saturn, Jupiter, Mercury, or Venus) occupied by the Ascendant or Moon reveals ethical character and inner resilience—Jupiter, Mercury, and Venus Trimshamsas bestow exceptional nobility, scholarship, and auspiciousness.
                3. Concluding Benediction (Adhyaya 32): Thus concludes the 32-Adhyaya Hora Sara composed by Prithuyashas, son of Varahamihira, illuminating the complete science of natal horoscopy.
            """.trimIndent(),
            chartRuleKey = "HS_STRI_TRIMSHAMSA_UPASAMHARA"
        )
    )

    /**
     * Dynamically evaluates any of the 16 canonical Hora Sara Adhyaya clusters (covering Adhyayas 1..32)
     * against the user's active birth chart in Sanskrit, Hindi, and English.
     */
    fun evaluateVerseForChart(
        verse: HoraSaraShlokaEntity,
        parsed: ParsedHoroscope
    ): BphsLiveChartApplication {
        val shastra = VedicShastraEngine.analyzeHoroscope(parsed)
        val lagnaRasi = parsed.lagnaRasi
        val lagnaLord = parsed.grahas.firstOrNull { it.name.equals(lagnaRasi.lord, ignoreCase = true) }
        val moon = parsed.grahas.firstOrNull { it.id == "moon" }
        val sun = parsed.grahas.firstOrNull { it.id == "sun" }
        val mars = parsed.grahas.firstOrNull { it.id == "mars" }
        val mercury = parsed.grahas.firstOrNull { it.id == "mercury" }
        val jupiter = parsed.grahas.firstOrNull { it.id == "jupiter" }
        val venus = parsed.grahas.firstOrNull { it.id == "venus" }
        val saturn = parsed.grahas.firstOrNull { it.id == "saturn" }
        val rahu = parsed.grahas.firstOrNull { it.id == "rahu" }
        val activeMaha = parsed.dashas.firstOrNull { it.isCurrent } ?: parsed.dashas.firstOrNull()
        val activeBhukti = activeMaha?.let {
            VedicShastraEngine.computeAntardashas(it).firstOrNull { b -> b.isCurrent }
        }
        val topShadbala = shastra.planetMetrics.values.maxByOrNull { it.shadbalaPercent }
        val topShadbalaName = topShadbala?.grahaId?.replaceFirstChar { it.uppercase() } ?: "Jupiter"

        return when (verse.chartRuleKey) {
            "HS_RASI_GRAHA_SHADBALA" -> {
                val modality = when (lagnaRasi.number) {
                    1, 4, 7, 10 -> "Chara (Movable)"
                    2, 5, 8, 11 -> "Sthira (Fixed)"
                    else -> "Dwiswabhava (Dual)"
                }
                BphsLiveChartApplication(
                    verdictSanskrit = "लग्नराशिः ${lagnaRasi.sanskritName} ($modality) • षड्बलप्रमुखः $topShadbalaName (${topShadbala?.shadbalaRupas ?: "7.1"} रूपाणि)",
                    verdictHindi = "आपका उदित लग्न ${lagnaRasi.sanskritName} ($modality) है जिसका स्वामी ${lagnaRasi.lord} भाव ${lagnaLord?.house ?: 1} में है, तथा षड्बल में $topShadbalaName (${topShadbala?.shadbalaRupas ?: "7.1"} रूप / ${topShadbala?.shadbalaPercent ?: 118}%) सर्वोच्च बली है।",
                    verdictEnglish = "Rising Rasi is ${lagnaRasi.sanskritName} (${lagnaRasi.englishName}, $modality) ruled by ${lagnaRasi.lord} in H${lagnaLord?.house ?: 1}; Shadbala leader is $topShadbalaName (${topShadbala?.shadbalaRupas ?: "7.1"} Rupas / ${topShadbala?.shadbalaPercent ?: 118}%).",
                    badgeLabel = "Adh. 1–2 • $modality Lagna"
                )
            }

            "HS_SUTIKA_BIRTHMARK" -> {
                val rahuHouse = rahu?.house ?: 1
                val marsHouse = mars?.house ?: 3
                val rahuSign = rahu?.rasi?.sanskritName ?: lagnaRasi.sanskritName
                BphsLiveChartApplication(
                    verdictSanskrit = "सूतिकागृहदिशा लग्नेशात् (${lagnaRasi.lord}) • राहुः भाव $rahuHouse ($rahuSign) भौमश्च भाव $marsHouse तिलकचिह्नकारकौ",
                    verdictHindi = "सूतिकागृह में सूर्य (भाव ${sun?.house ?: 1}) व चन्द्र (भाव ${moon?.house ?: 1}) प्रकाश-कारक हैं; राहु भाव $rahuHouse ($rahuSign) और मंगल भाव $marsHouse के अनुसार तत्सम्बन्धी देहांग पर जन्म-चिह्न (तिल/लक्षण) का योग है।",
                    verdictEnglish = "Sun (H${sun?.house ?: 1}) & Moon (H${moon?.house ?: 1}) define birth-chamber illumination; Rahu in H$rahuHouse ($rahuSign) and Mars in H$marsHouse indicate natal Tilaka/birthmark signatures on those Kalapurusha zones.",
                    badgeLabel = "Adh. 3 • Sutika & Tilaka"
                )
            }

            "HS_AYURDAYA_ARISHTA_BHANGA" -> {
                val kendraShield = listOfNotNull(jupiter, venus, lagnaLord).filter { it.house in listOf(1, 4, 7, 10) }
                val shieldDesc = if (kendraShield.isNotEmpty()) {
                    kendraShield.distinctBy { it.id }.joinToString { "${it.name} (H${it.house})" }
                } else {
                    "Lagna Lord ${lagnaRasi.lord} (H${lagnaLord?.house ?: 1})"
                }
                BphsLiveChartApplication(
                    verdictSanskrit = "अरिष्टभङ्गकवचम्: [$shieldDesc] • जीवशर्मांशायुर्दीर्घायुर्योगः सक्रियः",
                    verdictHindi = "होरासार ५.३१ के अनुसार [$shieldDesc] की स्थिति सूर्योदय के समान समस्त अरिष्टों का निवारण कर दीर्घायु कवच निर्मित करती है।",
                    verdictEnglish = "Per Hora Sara 5.31, [$shieldDesc] activates the solar Arishta-Bhanga vitality shield, fortifying longevity under Prithuyashas's Ayurdaya rules.",
                    badgeLabel = "Adh. 4–5 • Vitality Shield"
                )
            }

            "HS_SURYA_CHANDRA_BHAUMA_BHAVA" -> {
                val sunH = sun?.house ?: 1
                val moonH = moon?.house ?: 1
                val marsH = mars?.house ?: 1
                BphsLiveChartApplication(
                    verdictSanskrit = "सूर्यः भाव $sunH (${sun?.rasi?.sanskritName ?: "—"}) • चन्द्रः भाव $moonH (${moon?.rasi?.sanskritName ?: "—"}) • भौमः भाव $marsH (${mars?.rasi?.sanskritName ?: "—"})",
                    verdictHindi = "आपकी कुण्डली में सूर्य भाव $sunH में प्रताप/नेतृत्व, चन्द्रमा भाव $moonH (${parsed.panchanga.nakshatra}) में मनोबल, तथा मंगल भाव $marsH में पराक्रम व कार्य-ऊर्जा प्रदान कर रहे हैं।",
                    verdictEnglish = "In your chart, Sun in H$sunH (${sun?.rasi?.sanskritName ?: "—"}), Moon in H$moonH (${moon?.rasi?.sanskritName ?: "—"}), and Mars in H$marsH (${mars?.rasi?.sanskritName ?: "—"}) govern authority, emotional poise, and executive drive.",
                    badgeLabel = "Adh. 6–8 • Sun/Moon/Mars"
                )
            }

            "HS_BUDHA_GURU_SHUKRA_SHANI_BHAVA" -> {
                val merH = mercury?.house ?: 1
                val jupH = jupiter?.house ?: 1
                val venH = venus?.house ?: 1
                val satH = saturn?.house ?: 1
                BphsLiveChartApplication(
                    verdictSanskrit = "बुधः H$merH • गुरुः H$jupH • शुक्रः H$venH • शनिः H$satH द्वादशभावफलम्",
                    verdictHindi = "बुध (भाव $merH: विद्या/वाणिज्य), गुरु (भाव $jupH: प्रज्ञा/धर्म), शुक्र (भाव $venH: वाहन/वैभव) और शनि (भाव $satH: स्थायी कर्म/लक्ष्मी) आपके जीवन के चारों स्तम्भों को पुष्ट करते हैं।",
                    verdictEnglish = "Mercury in H$merH (intellect/commerce), Jupiter in H$jupH (wisdom/fortune), Venus in H$venH (comforts/vehicles), and Saturn in H$satH (enduring karma) shape your 12-house planetary matrix.",
                    badgeLabel = "Adh. 9–12 • Mer/Jup/Ven/Sat"
                )
            }

            "HS_KENDRA_PUTRA_KALATRA" -> {
                val kendraPlanets = parsed.grahas.filter { it.house in listOf(1, 4, 7, 10) }
                val kendraNames = if (kendraPlanets.isNotEmpty()) {
                    kendraPlanets.joinToString { "${it.name}(H${it.house})" }
                } else "governed by Kendra Lords"
                BphsLiveChartApplication(
                    verdictSanskrit = "केन्द्रस्थग्रहाः [$kendraNames] • पञ्चम-सप्तमभावपुष्टियोगः",
                    verdictHindi = "केन्द्र स्थानों (१, ४, ७, १०) में [$kendraNames] स्थित होकर कुण्डली के स्तम्भों को बल दे रहे हैं तथा प्रज्ञा (५म) और दाम्पत्य/साझेदारी (७म) को प्रभावित कर रहे हैं।",
                    verdictEnglish = "Kendra pillars hold [$kendraNames], energizing public stature along with 5th-house intellect/progeny and 7th-house partnership harmony.",
                    badgeLabel = "Adh. 13–15 • Kendra Pillars"
                )
            }

            "HS_BHAVESHA_8_TO_12" -> {
                val rasi9 = RasiInfo.fromNumber(((lagnaRasi.number - 1 + 8) % 12) + 1)
                val rasi10 = RasiInfo.fromNumber(((lagnaRasi.number - 1 + 9) % 12) + 1)
                val lord9 = parsed.grahas.firstOrNull { it.name.equals(rasi9.lord, ignoreCase = true) }
                val lord10 = parsed.grahas.firstOrNull { it.name.equals(rasi10.lord, ignoreCase = true) }
                BphsLiveChartApplication(
                    verdictSanskrit = "भाग्येशः ${rasi9.lord} (भाव ${lord9?.house ?: 9}) • कर्मेशः ${rasi10.lord} (भाव ${lord10?.house ?: 10}) भावाधिपतियोगः",
                    verdictHindi = "होरासार १७.३ के अनुसार आपके नवमेश ${rasi9.lord} (भाव ${lord9?.house ?: 9}) और दशमेश ${rasi10.lord} (भाव ${lord10?.house ?: 10}) की स्थिति धर्म-कर्म उत्कर्ष का निर्धारण करती है।",
                    verdictEnglish = "Per Hora Sara 17.3, 9th Lord ${rasi9.lord} (in H${lord9?.house ?: 9}) and 10th Lord ${rasi10.lord} (in H${lord10?.house ?: 10}) anchor your Dharma-Karma Bhavadhipati trajectory.",
                    badgeLabel = "Adh. 16–17 • Bhavesha Rule"
                )
            }

            "HS_GRAHA_YUTI_DRISHTI" -> {
                val conjGroups = parsed.grahas.groupBy { it.rasi.number }.values.filter { it.size >= 2 }
                val yutiSummary = if (conjGroups.isNotEmpty()) {
                    conjGroups.joinToString(" • ") { grp ->
                        "${grp.joinToString("+") { it.name }} in ${grp.first().rasi.sanskritName} (H${grp.first().house})"
                    }
                } else {
                    "Distinct single-sign placements with mutual Graha Drishti"
                }
                BphsLiveChartApplication(
                    verdictSanskrit = "सक्रियग्रहसंयोगाः: [$yutiSummary]",
                    verdictHindi = "अध्याय १८ के अनुसार आपकी कुण्डली में सक्रिय ग्रह-संयोग (युति): [$yutiSummary]।",
                    verdictEnglish = "Active multi-planet conjunctions (Yutis) evaluated under Hora Sara Adhyaya 18: [$yutiSummary].",
                    badgeLabel = "Adh. 18 • Graha Yutis"
                )
            }

            "HS_CHANDRA_ADHI_VASUMATI" -> {
                val moonRasiNum = moon?.rasi?.number ?: 1
                val adhiHouses = listOf(
                    ((moonRasiNum - 1 + 5) % 12) + 1,
                    ((moonRasiNum - 1 + 6) % 12) + 1,
                    ((moonRasiNum - 1 + 7) % 12) + 1
                )
                val beneficsInAdhi = parsed.grahas.filter {
                    it.id in listOf("mercury", "jupiter", "venus") && it.rasi.number in adhiHouses
                }
                val upachayaBenefics = parsed.grahas.filter {
                    it.id in listOf("mercury", "jupiter", "venus") && it.house in listOf(3, 6, 10, 11)
                }
                val label = when {
                    beneficsInAdhi.size >= 2 -> "Chandra Adhi-Yoga (${beneficsInAdhi.joinToString { it.name }})"
                    upachayaBenefics.size >= 2 -> "Vasumati Dhana Yoga (${upachayaBenefics.joinToString { it.name }})"
                    else -> "Kemadruma-Bhanga & Lunar Kendra Support"
                }
                BphsLiveChartApplication(
                    verdictSanskrit = "चन्द्रराशिः ${moon?.rasi?.sanskritName ?: "—"} • सक्रियचन्द्रयोगः: $label",
                    verdictHindi = "चन्द्रमा (${moon?.rasi?.sanskritName ?: "—"}) से परीक्षण करने पर आपकी कुण्डली में '$label' सक्रिय है जो समृद्धि एवं प्रतिष्ठा देता है।",
                    verdictEnglish = "Evaluated from natal Moon in ${moon?.rasi?.sanskritName ?: "—"}: $label is active, supporting financial resilience and leadership.",
                    badgeLabel = "Adh. 19 • Chandra Yogas"
                )
            }

            "HS_SURYA_VESI_VASI_UBHAYACHARI" -> {
                val sunRasiNum = sun?.rasi?.number ?: 1
                val secondFromSun = ((sunRasiNum % 12) + 1)
                val twelfthFromSun = ((sunRasiNum + 10) % 12) + 1
                val vesiPlanets = parsed.grahas.filter { it.id !in listOf("sun", "moon", "rahu", "ketu") && it.rasi.number == secondFromSun }
                val vasiPlanets = parsed.grahas.filter { it.id !in listOf("sun", "moon", "rahu", "ketu") && it.rasi.number == twelfthFromSun }
                val solarYoga = when {
                    vesiPlanets.isNotEmpty() && vasiPlanets.isNotEmpty() ->
                        "Ubhayachari Yoga (${(vesiPlanets + vasiPlanets).joinToString { it.name }})"
                    vesiPlanets.isNotEmpty() -> "Vesi Yoga (${vesiPlanets.joinToString { it.name }} in 2nd from Sun)"
                    vasiPlanets.isNotEmpty() -> "Vasi Yoga (${vasiPlanets.joinToString { it.name }} in 12th from Sun)"
                    else -> "Surya Kendra/Budhaditya Radiance (Sun in H${sun?.house ?: 1})"
                }
                BphsLiveChartApplication(
                    verdictSanskrit = "सूर्यराशिः ${sun?.rasi?.sanskritName ?: "—"} • सौरयोगः: $solarYoga",
                    verdictHindi = "सूर्य (${sun?.rasi?.sanskritName ?: "—"}, भाव ${sun?.house ?: 1}) के आधार पर आपकी कुण्डली में '$solarYoga' निर्मित हो रहा है।",
                    verdictEnglish = "Around natal Sun in ${sun?.rasi?.sanskritName ?: "—"} (H${sun?.house ?: 1}), your chart forms $solarYoga.",
                    badgeLabel = "Adh. 20 • Surya Yogas"
                )
            }

            "HS_RAJAYOGA_NABHASA" -> {
                val topYogas = shastra.classicalYogas.take(3).joinToString(" • ") { it.name }
                val distinctRasisOccupied = parsed.grahas.filter { it.id !in listOf("rahu", "ketu") }.map { it.rasi.number }.distinct().size
                val sankhyaNabhasa = when (distinctRasisOccupied) {
                    7 -> "Vallaki (Vina) Nabhasa Yoga"
                    6 -> "Damini Nabhasa Yoga"
                    5 -> "Pasha Nabhasa Yoga"
                    4 -> "Kedara Nabhasa Yoga"
                    3 -> "Shula Nabhasa Yoga"
                    2 -> "Yuga Nabhasa Yoga"
                    else -> "Gola Nabhasa Yoga"
                }
                BphsLiveChartApplication(
                    verdictSanskrit = "राजयोगाः [$topYogas] • नाभसयोगः $sankhyaNabhasa ($distinctRasisOccupied राशिस्थितसप्तग्रहाः)",
                    verdictHindi = "आपकी कुण्डली में [$topYogas] राजयोग तथा सप्तग्रहों के $distinctRasisOccupied राशियों में विस्तार से '$sankhyaNabhasa' आजीवन सक्रिय है।",
                    verdictEnglish = "Active Raja Yogas: [$topYogas], paired with lifelong $sankhyaNabhasa (7 planets distributed across $distinctRasisOccupied Rasis).",
                    badgeLabel = "Adh. 21–22 • Raja & Nabhasa"
                )
            }

            "HS_DHANA_PRAVRAJYA_AVAYOGA" -> {
                val rasi2 = RasiInfo.fromNumber((lagnaRasi.number % 12) + 1)
                val rasi11 = RasiInfo.fromNumber(((lagnaRasi.number + 9) % 12) + 1)
                val lord2 = parsed.grahas.firstOrNull { it.name.equals(rasi2.lord, ignoreCase = true) }
                val lord11 = parsed.grahas.firstOrNull { it.name.equals(rasi11.lord, ignoreCase = true) }
                BphsLiveChartApplication(
                    verdictSanskrit = "धनेशः ${rasi2.lord} (भाव ${lord2?.house ?: 2}) • लाभेशः ${rasi11.lord} (भाव ${lord11?.house ?: 11}) महाधनयोगः",
                    verdictHindi = "द्वितीयेश ${rasi2.lord} (भाव ${lord2?.house ?: 2}) एवं एकादशेश ${rasi11.lord} (भाव ${lord11?.house ?: 11}) का लग्नेश ${lagnaRasi.lord} के साथ समन्वय आपकी धन-सम्पदा और आध्यात्मिक विवेक को संचालित करता है।",
                    verdictEnglish = "2nd Lord ${rasi2.lord} (H${lord2?.house ?: 2}) and 11th Lord ${rasi11.lord} (H${lord11?.house ?: 11}) interacting with Lagna Lord ${lagnaRasi.lord} govern your Dhana Yoga treasury.",
                    badgeLabel = "Adh. 23–25 • Dhana & Pravrajya"
                )
            }

            "HS_27_NAKSHATRA_PHALA" -> {
                val nakName = parsed.panchanga.nakshatra
                val moonPada = moon?.pada ?: 1
                val nakLord = moon?.nakshatraLord ?: "Jupiter"
                BphsLiveChartApplication(
                    verdictSanskrit = "जन्मनक्षत्रम् $nakName (चरणः $moonPada, नक्षत्रेशः $nakLord) • गणः ${shastra.avakahada.gana}",
                    verdictHindi = "होरासार अध्याय २६ के अनुसार आपका जन्म '$nakName' नक्षत्र (चरण $moonPada, स्वामी $nakLord, ${shastra.avakahada.gana} गण) में हुआ है, जो प्रखर प्रज्ञा, प्रतिष्ठा और सौभाग्य प्रदान करता है।",
                    verdictEnglish = "Born under Janma Nakshatra $nakName (Pada $moonPada, ruled by $nakLord, ${shastra.avakahada.gana} Gana), conferring the classical Hora Sara Adhyaya 26 destiny signature.",
                    badgeLabel = "Adh. 26 • $nakName Star"
                )
            }

            "HS_MAHADASA_ANTARDASA" -> {
                val mahaLord = activeMaha?.lord ?: "Jupiter"
                val bhuktiLord = activeBhukti?.bhuktiLord ?: "Venus"
                val mahaGraha = parsed.grahas.firstOrNull { it.name.equals(mahaLord, ignoreCase = true) }
                BphsLiveChartApplication(
                    verdictSanskrit = "वर्तमानमहादशा: $mahaLord (भाव ${mahaGraha?.house ?: 1}, D-9 ${mahaGraha?.navamsaRasi?.sanskritName ?: "—"}) → भुक्तिः $bhuktiLord",
                    verdictHindi = "वर्तमान में $mahaLord महादशा (भाव ${mahaGraha?.house ?: 1}, नवांश ${mahaGraha?.navamsaRasi?.sanskritName ?: "—"}) में $bhuktiLord की अन्तर्दशा सक्रिय है।",
                    verdictEnglish = "Currently running $mahaLord Mahadasha (natal H${mahaGraha?.house ?: 1}, D-9 ${mahaGraha?.navamsaRasi?.sanskritName ?: "—"}) → $bhuktiLord Antardasha.",
                    badgeLabel = "Adh. 27–28 • $mahaLord → $bhuktiLord"
                )
            }

            "HS_KARMA_JIVA_NAVAMSA" -> {
                val rasi10 = RasiInfo.fromNumber(((lagnaRasi.number - 1 + 9) % 12) + 1)
                val lord10 = parsed.grahas.firstOrNull { it.name.equals(rasi10.lord, ignoreCase = true) }
                val navamsaDispositorOf10L = lord10?.navamsaRasi?.lord ?: rasi10.lord
                val careerDomain = when (navamsaDispositorOf10L.lowercase()) {
                    "sun" -> "Executive Administration, Public Authority & Medicine"
                    "moon" -> "Commerce, Public Relations, Hospitality & Liquids/Gems"
                    "mars" -> "Engineering, Strategy, Defense, Real Estate & Technology"
                    "mercury" -> "Software/Mathematics, Finance, Writing, Trade & Advisory"
                    "jupiter" -> "Law, Academia, Banking/Treasury, Consulting & Executive Counsel"
                    "venus" -> "Design, Media, Luxury Commerce, Vehicles & Fine Arts"
                    else -> "Large-Scale Industry, Infrastructure, Operations & Institutional Leadership"
                }
                BphsLiveChartApplication(
                    verdictSanskrit = "दशमेशः ${rasi10.lord} नवांशे ${lord10?.navamsaRasi?.sanskritName ?: "—"} • नवांशेशः $navamsaDispositorOf10L",
                    verdictHindi = "होरासार २९.२ के अनुसार दशमेश ${rasi10.lord} नवांश कुण्डली (D-9) में ${lord10?.navamsaRasi?.sanskritName ?: "—"} राशि में है जिसका स्वामी '$navamsaDispositorOf10L' आजीविका क्षेत्र [$careerDomain] को इंगित करता है।",
                    verdictEnglish = "Per Hora Sara 29.2, 10th Lord ${rasi10.lord} occupies ${lord10?.navamsaRasi?.sanskritName ?: "—"} in D-9 Navamsa ruled by $navamsaDispositorOf10L, signifying livelihood through [$careerDomain].",
                    badgeLabel = "Adh. 29–30 • D-9 Lord $navamsaDispositorOf10L"
                )
            }

            else -> {
                val rasi7 = RasiInfo.fromNumber(((lagnaRasi.number - 1 + 6) % 12) + 1)
                val rasi8 = RasiInfo.fromNumber(((lagnaRasi.number - 1 + 7) % 12) + 1)
                BphsLiveChartApplication(
                    verdictSanskrit = "सप्तमभावः ${rasi7.sanskritName} (${rasi7.lord}) • माङ्गल्यस्थानम् (८म) ${rasi8.sanskritName} (${rasi8.lord})",
                    verdictHindi = "स्त्री-जातक एवं दाम्पत्य विचार (अध्याय ३१–३२) के अनुसार सप्तम भाव (${rasi7.sanskritName}, स्वामी ${rasi7.lord}) और अष्टम मांगल्य भाव (${rasi8.sanskritName}, स्वामी ${rasi8.lord}) सौभाग्य व शील को पुष्ट करते हैं।",
                    verdictEnglish = "Under Stri-Jataka & Trimshamsa (Adhyayas 31–32), the 7th house (${rasi7.sanskritName}, Lord ${rasi7.lord}) and 8th Mangalya-Sthana (${rasi8.sanskritName}, Lord ${rasi8.lord}) govern conjugal felicity and character.",
                    badgeLabel = "Adh. 31–32 • Stri-Jataka & D-30"
                )
            }
        }
    }
}
