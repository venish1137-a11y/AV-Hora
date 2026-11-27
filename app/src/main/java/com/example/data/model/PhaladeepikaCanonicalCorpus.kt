package com.example.data.model

import com.example.data.local.PhaladeepikaShlokaEntity

enum class PhaladeepikaDomainFilter(
    val code: String,
    val labelEnglish: String,
    val labelHindi: String,
    val labelSanskrit: String
) {
    ALL("ALL", "All Adhyayas (18)", "सम्पूर्ण अध्याय (१८)", "सर्वाध्यायाः"),
    RASI_GRAHA_SWARUPA("RASI_GRAHA_SWARUPA", "1. Rasi & Graha Bheda", "१. राशि एवं ग्रह भेद", "राशिग्रहभेदौ"),
    VARGA_SHADBALA("VARGA_SHADBALA", "2. Varga, Shadbala & Ishta-Kashta", "२. वर्ग, षड्बल एवं इष्ट-कष्ट", "वर्गषड्बलानि"),
    KARMA_JIVA("KARMA_JIVA", "3. Karma-Jiva (Livelihood & Career)", "३. कर्मजीव (आजीविका एवं दशम भाव)", "कर्मजीवाध्यायः"),
    MAHAPURUSHA_CHANDRA_YOGA("MAHAPURUSHA_CHANDRA_YOGA", "4. Mahapurusha, Solar & Lunar Yogas", "४. महापुरुष, रवि एवं चन्द्र योग", "योगभेदाध्यायः"),
    VIPARITA_NEECHABHANGA_RAJAYOGA("VIPARITA_NEECHABHANGA_RAJAYOGA", "5. Viparita & Neecha-Bhanga Raja Yogas", "५. विपरीत एवं नीचभंग राजयोग", "राजयोगाध्यायः"),
    BHAVA_CHINTA_PHALA("BHAVA_CHINTA_PHALA", "6. 12 Bhavas, Ayushya & Bhava-Chinta", "६. द्वादश भाव, आयुष्य एवं भावचिन्ता", "भावचिन्ताध्यायः"),
    DASHA_ASHTAKAVARGA("DASHA_ASHTAKAVARGA", "7. Dasha Phala, Chhidra & Ashtakavarga", "७. दशाफल, दशाच्छिद्र एवं अष्टकवर्ग", "दशाष्टकवर्गौ"),
    UPAGRAHA_GOCHARA_VEDHA("UPAGRAHA_GOCHARA_VEDHA", "8. Gulika/Mandi & Gochara Vedha", "८. गुलिक/माಂದಿ एवं गोचर-वेध", "उपग्रहगोचरवेधाः");

    val title: String
        get() = "$labelHindi • $labelEnglish"
}

object PhaladeepikaCanonicalCorpus {

    fun getSeedVerses(): List<PhaladeepikaShlokaEntity> = listOf(
        // 1. Adhyaya 1 — Rasi-Bheda (Kalapurusha Limbs, Rasi Swaroopa & Sign Rulerships)
        PhaladeepikaShlokaEntity(
            skandhaCode = "STRENGTH_LIVELIHOOD",
            chapterNumber = 1,
            verseReference = "Phaladeepika • Adhyaya 1 • Shlokas 1–19",
            domainCategory = PhaladeepikaDomainFilter.RASI_GRAHA_SWARUPA.code,
            titleSanskrit = "अध्यायः १ • राशिभेदाध्यायः (कालपुरुषाङ्गविभागः एवं द्वादशराशिलक्षणम्)",
            titleHindi = "अध्याय १ • राशिभेदाध्याय (मंगलाचरण, कालपुरुष के अंग एवं १२ राशियों का स्वरूप)",
            titleEnglish = "Chapter 1 • Rasi-Bheda (Invocation, Kalapurusha Limbs & Twelve Zodiac Signs)",
            shlokaSanskrit = """
                श्रीमद्वारणवक्त्रमम्बुजमहं वन्दे गिरां देवताम्
                आदित्यादिनवग्रहाञ्शुभकरान् नत्वा गुरून्त्रातये ।
                वक्ष्ये मानवजातकं सुगमया वाचा फलानां स्फुटं
                मन्त्रेशो फलदीपिकां समयिनां ज्योतिर्विदां प्रीतये ॥ १.१ ॥
                शीर्षानने बाहुहृदं च कुक्षिः कटिर्बस्तिगुह्योरुयुगं च जानु ।
                जङ्घे पदौ कालनरस्य नित्यं मेषादिराशीन्प्रवदन्ति तज्ज्ञाः ॥ १.४ ॥
                IAST: śrīmadvāraṇavaktram ambujam ahaṁ vande girāṁ devatām...
                śīrṣānane bāhuhṛdaṁ ca kukṣiḥ kaṭir bastiguhyoruyugaṁ ca jānu || 1.1, 1.4 ||
            """.trimIndent(),
            arthHindi = """
                हिन्दी अनुवाद एवं भावार्थ:
                आचार्य मन्त्रेश्वर भगवान् गणेश, वाग्देवी सरस्वती और सूर्यादि नवग्रहों को प्रणाम करते हुए 'फलदीपिका' का आरम्भ करते हैं (१.१)।
                कालपुरुष के अंगों का वर्णन करते हुए वे कहते हैं: मेष (सिर), वृषभ (मुख), मिथुन (भुजाएँ), कर्क (हृदय), सिंह (उदर), कन्या (कटि), तुला (बस्ति), वृश्चिक (गुह्य भाग), धनु (जंघाएँ/उरु), मकर (घुटने), कुम्भ (पिण्डलियाँ) और मीन (दोनों चरण) — ये १२ राशियाँ कालपुरुष के शरीर के अंग हैं। जिस राशि में शुभ ग्रह होते हैं, वह अंग पुष्ट होता है; पापग्रह से पीड़ित राशि का अंग दुर्बल होता है।
            """.trimIndent(),
            meaningEnglish = """
                English Translation & Classical Commentary:
                Acharya Mantreshwara opens Phaladeepika with salutations to Lord Ganesha, Goddess Saraswati, and the Nine Grahas, declaring his intent to illuminate natal astrology (Jataka) in lucid Sanskrit verse (1.1).
                In verse 1.4, he maps the 12 Rasis onto the cosmic body of Kalapurusha: Aries (Head), Taurus (Face), Gemini (Arms/Shoulders), Cancer (Heart/Chest), Leo (Stomach), Virgo (Waist/Hip), Libra (Lower Abdomen), Scorpio (Private Parts), Sagittarius (Thighs), Capricorn (Knees), Aquarius (Calves/Ankles), and Pisces (Feet). Benefics in a sign fortify that anatomical and psychological domain.
            """.trimIndent(),
            chartRuleKey = "PD_RASI_BHEDA"
        ),

        // 2. Adhyaya 2 — Graha-Bheda (Planetary Nature, Exaltation Degrees & Karakattvas)
        PhaladeepikaShlokaEntity(
            skandhaCode = "STRENGTH_LIVELIHOOD",
            chapterNumber = 2,
            verseReference = "Phaladeepika • Adhyaya 2 • Shlokas 1–35",
            domainCategory = PhaladeepikaDomainFilter.RASI_GRAHA_SWARUPA.code,
            titleSanskrit = "अध्यायः २ • ग्रहभेदाध्यायः (ग्रहाणां स्वरूप-उच्चनीच-मूलत्रिकोण-कारकत्वानि)",
            titleHindi = "अध्याय २ • ग्रहभेदाध्याय (नवग्रहों के स्वरूप, परमोच्च अंश, मूलत्रिकोण एवं कारकत्व)",
            titleEnglish = "Chapter 2 • Graha-Bheda (Planetary Attributes, Deep Exaltation & Significations)",
            shlokaSanskrit = """
                कालात्मा दिनकृन्मनस्तुहिनगुः सत्त्वं कुजो ज्ञो वचो
                जीवो ज्ञानसुखे सितश्च मदनो दुःखं दिनेशात्मजः ।
                राजानौ रविशीतगू क्षितिसुतो नेता कुमारो बुधः
                सूरिर्दानवपूजितश्च सचिवौ प्रेष्यः सहस्रांशुजः ॥ २.१-२ ॥
                अजाश्विगोऽब्जमृगकन्यकातुलाः स्वतुङ्गभागा दश-तीक्ष्ण-अष्टादश... ॥ २.२० ॥
                IAST: kālātmā dinakṛn manas tuhinaguḥ sattvaṁ kujo jño vaco
                jīvo jñānasukhe sitaś ca madano duḥkhaṁ dineśātmajaḥ || 2.1 ||
            """.trimIndent(),
            arthHindi = """
                हिन्दी अनुवाद एवं भावार्थ:
                आचार्य मन्त्रेश्वर नवग्रहों के मूल तत्त्व एवं राजकीय पद को स्पष्ट करते हैं:
                • सूर्य: कालपुरुष की आत्मा (राजा), परमोच्च मेष १०° • चन्द्रमा: मन (राजा/रानी), परमोच्च वृषभ ३° • मंगल: सत्त्व एवं पराक्रम (सेनापति), परमोच्च मकर २८° • बुध: वाणी एवं प्रज्ञा (राजकुमार), परमोच्च कन्या १५° • बृहस्पति: ज्ञान एवं सुख (मन्त्रिप्रवर), परमोच्च कर्क ५° • शुक्र: काम, कला एवं ऐश्वर्य (मन्त्री), परमोच्च मीन २७° • शनि: दुःख एवं आयु/अनुशासन (सेवक), परमोच्च तुला २०°।
            """.trimIndent(),
            meaningEnglish = """
                English Translation & Classical Commentary:
                In Graha-Bheda (Ch. 2), Mantreshwara encapsulates the essential nature and royal hierarchy of the planets:
                • Sun: Soul & Royal Authority (Deep Exaltation: 10° Aries) • Moon: Mind & Royal Consort (3° Taurus) • Mars: Prowess & Commander-in-Chief (28° Capricorn) • Mercury: Speech, Intellect & Crown Prince (15° Virgo) • Jupiter: Wisdom, Happiness & Chief Minister (5° Cancer) • Venus: Love, Luxury & Minister (27° Pisces) • Saturn: Longevity, Sorrow & Labor (20° Libra).
            """.trimIndent(),
            chartRuleKey = "PD_GRAHA_BHEDA"
        ),

        // 3. Adhyaya 3 — Varga-Bheda (Shadvarga, Saptavarga, Dashavarga & Vaisheshikamsa Dignities)
        PhaladeepikaShlokaEntity(
            skandhaCode = "STRENGTH_LIVELIHOOD",
            chapterNumber = 3,
            verseReference = "Phaladeepika • Adhyaya 3 • Shlokas 1–18",
            domainCategory = PhaladeepikaDomainFilter.VARGA_SHADBALA.code,
            titleSanskrit = "अध्यायः ३ • वर्गभेदाध्यायः (षड्वर्ग-दशवर्ग-पारिजातादिवैशेषिकांशाः)",
            titleHindi = "अध्याय ३ • वर्गभेदाध्याय (षड्वर्ग, दशवर्ग एवं पारिजात-उत्तम-गोपुर-सिंहासनादि बल)",
            titleEnglish = "Chapter 3 • Varga-Bheda (Divisional Harmonics & Parijata to Airavata Dignities)",
            shlokaSanskrit = """
                क्षेत्रं होरा द्रेक्काणस्तूर्यांशः सप्तमांशकः ।
                नवांशो दशमांशश्च द्वादशांशः कलांशकः ॥ ३.१ ॥
                त्रिंशांशः षष्ट्यंश इति दशवर्गाः प्रकीर्तिताः ।
                पारिजातमुत्तमं च गोपुरं सिंहासनं पारावतं देवलोकमैरावतं च ॥ ३.११-१३ ॥
                IAST: kṣetraṁ horā drekkāṇas tūryāṁśaḥ saptamāṁśakaḥ |
                navāṁśo daśamāṁśaś ca dvādaśāṁśaḥ kalāṁśakaḥ || 3.1 ||
            """.trimIndent(),
            arthHindi = """
                हिन्दी अनुवाद एवं भावार्थ:
                अध्याय ३ में मन्त्रेश्वर दशवर्ग (राशि D-1, होरा D-2, द्रेक्काण D-3, तुर्यांश D-4, सप्तमांश D-7, नवांश D-9, दशमांश D-10, द्वादशांश D-12, षोडशांश D-16, त्रिंशांश D-30, षष्ट्यंश D-60) तथा ग्रह के स्व/उच्च/मूलत्रिकोण वर्गों में पुनरावृत्ति से बनने वाले 'वैशेषिकांश' बल का वर्णन करते हैं:
                • २ शुभ वर्ग: पारिजात • ३ वर्ग: उत्तम • ४ वर्ग: गोपुर • ५ वर्ग: सिंहासन • ६ वर्ग: पारावत • ७ वर्ग: देवलोक • ८ वर्ग: ब्रह्मलोक • ९ वर्ग: ऐरावत (राजसी वैभव प्रदाता)। साथ ही राशि और नवांश दोनों में एक ही राशि में स्थित ग्रह 'वर्गोत्तम' होकर उच्च तुल्य फल देता है।
            """.trimIndent(),
            meaningEnglish = """
                English Translation & Classical Commentary:
                In Varga-Bheda (Ch. 3), Mantreshwara details the Dashavarga divisions (D-1, D-2, D-3, D-4, D-7, D-9, D-10, D-12, D-16, D-30/D-60) and the hierarchy of Vaisheshikamsa (cumulative divisional dignity when a planet occupies its own, exaltation, or Moolatrikona sign across multiple Vargas):
                • 2 Vargas: Parijata • 3: Uttama • 4: Gopura • 5: Simhasana (Throne) • 6: Paravata • 7: Devaloka • 8: Brahmaloka • 9: Airavata. He also highlights Vargottama (same sign in D-1 and D-9) as granting full, unshakeable beneficence.
            """.trimIndent(),
            chartRuleKey = "PD_VARGA_BHEDA"
        ),

        // 4. Adhyaya 4 — Graha-Bala-Bheda (Mantreshwara on Shadbala, Digbala & Ishta/Kashta Phala)
        PhaladeepikaShlokaEntity(
            skandhaCode = "STRENGTH_LIVELIHOOD",
            chapterNumber = 4,
            verseReference = "Phaladeepika • Adhyaya 4 • Shlokas 1–25",
            domainCategory = PhaladeepikaDomainFilter.VARGA_SHADBALA.code,
            titleSanskrit = "अध्यायः ४ • ग्रहबलभेदाध्यायः (स्थान-दिक्-काल-चेष्टा-नैसर्गिक-दृग्बलानि एवं इष्टकष्टफलम्)",
            titleHindi = "अध्याय ४ • ग्रहबलभेदाध्याय (मन्त्रेश्वर कृत षड्बल विवेचन, दिग्बल एवं इष्ट-कष्ट फल)",
            titleEnglish = "Chapter 4 • Graha-Bala-Bheda (Mantreshwara on Sixfold Planetary Strength & Ishta/Kashta)",
            shlokaSanskrit = """
                स्थानं दिगबलं कालिकं च विदितं चेष्टाबलं च क्रमात्
                नैसर्गिकमथापि दृग्बलमिति प्रोक्तं षडङ्गं बलम् ।
                लग्ने जीवबुधौ दिवाकरकुजौ तुर्ये सितेन्दू तथा
                सप्तम्यां शनिरर्कपुत्र इह दिग्बलान्विताः कीर्तिताः ॥ ४.१-३ ॥
                उच्चरश्मिगुणात् चेष्टाबलयुतादिष्टाख्यमंशात्मकम् ॥ ४.२२ ॥
                IAST: sthānaṁ digbalaṁ kālikaṁ ca viditaṁ ceṣṭābalaṁ ca kramāt...
                lagne jīvabudhau divākarakujau turye sitendū tathā || 4.1-3 ||
            """.trimIndent(),
            arthHindi = """
                हिन्दी अनुवाद एवं भावार्थ:
                अध्याय ४ में आचार्य मन्त्रेश्वर ग्रहों के ६ प्रकार के बलों (षड्बल) का गणितीय एवं फलित रहस्य खोलते हैं:
                १. स्थानबल (उच्च, सप्तवर्गज, द्रेक्काण आदि), २. दिग्बल (लग्न/१ में गुरु व बुध, दशम/१० में सूर्य व मंगल, चतुर्थ/४ में शुक्र व चन्द्रमा, तथा सप्तम/७ में शनि पूर्ण दिग्बली होते हैं), ३. कालबल (नतोन्नत, पक्ष, त्रिभाग, होरा, अयन), ४. चेष्टाबल (वक्र/समागम/उत्तरायण से प्राप्त बल), ५. नैसर्गिक बल, और ६. दृग्बल।
                उच्चरश्मि और चेष्टारश्मि के गुणनफल से 'इष्टफल' (शुभता) और उसकी कमी से 'कष्टफल' जाना जाता है। जिस ग्रह का इष्टबल अधिक हो, वह अपनी दशा में उन्नति व सुख देता है।
            """.trimIndent(),
            meaningEnglish = """
                English Translation & Classical Commentary:
                In Graha-Bala-Bheda (Ch. 4), Mantreshwara systematically expounds Planetary Strength (Shadbala):
                1. Sthana Bala (Positional), 2. Digbala (Directional: Jupiter & Mercury in 1st/East; Sun & Mars in 10th/South; Venus & Moon in 4th/North; Saturn in 7th/West), 3. Kala Bala (Temporal), 4. Chesta Bala (Motional/Retrograde), 5. Naisargika Bala (Natural), and 6. Drik Bala (Aspectual).
                From the product of Uchcha-Rashmi (exaltation rays) and Chesta-Rashmi (motional rays), he derives Ishta-Phala (benefic potency) vs. Kashta-Phala (affliction). A planet with high Shadbala Rupas and Ishta-Phala delivers peak success during its Dasha.
            """.trimIndent(),
            chartRuleKey = "PD_SHADBALA_ISHTA"
        ),

        // 5. Adhyaya 5 — Karma-Jiva (Mantreshwara on Livelihood, Profession & 10th Lord Navamsa)
        PhaladeepikaShlokaEntity(
            skandhaCode = "STRENGTH_LIVELIHOOD",
            chapterNumber = 5,
            verseReference = "Phaladeepika • Adhyaya 5 • Shlokas 1–10",
            domainCategory = PhaladeepikaDomainFilter.KARMA_JIVA.code,
            titleSanskrit = "अध्यायः ५ • कर्मजीवाध्यायः (लग्नेन्दुसूर्याद् दशमभावः एवं दशमेशनवांशपतिवृत्तिः)",
            titleHindi = "अध्याय ५ • कर्मजीवाध्याय (मन्त्रेश्वर का प्रसिद्ध आजीविका सूत्र — लग्न/चन्द्र/सूर्य से दशम एवं नवांशेश)",
            titleEnglish = "Chapter 5 • Karma-Jiva (Mantreshwara's Canonical Doctrine on Livelihood & Career)",
            shlokaSanskrit = """
                लग्नाद्वा चन्दतो वा यदि भवति खगे कर्मभावेऽर्कतो वा
                वित्तं तत्सूर्य्यचन्द्रप्रभृतिभिरुदितैर्वक्ष्यमाणैरुपायैः ।
                कर्मेशो यस्य भावे व्रजति नवमशे तस्य नाथेन वृत्तिः
                सूर्यांशे भेषजोर्णाकनकतृणभुजां मन्त्रिणां राजसेवा ॥ ५.१-३ ॥
                IAST: lagnād vā candrato vā yadi bhavati khage karmabhāve'rkato vā...
                karmeśo yasya bhāve vrajati navamaśe tasya nāthena vṛttiḥ || 5.1-3 ||
            """.trimIndent(),
            arthHindi = """
                हिन्दी अनुवाद एवं भावार्थ:
                फलदीपिका का अध्याय ५ ('कर्मजीवाध्याय') वैदिक ज्योतिष में आजीविका (Career & Livelihood) निर्णय का सर्वप्रमुख स्तम्भ है। मन्त्रेश्वर का स्वर्णिम सूत्र है:
                १. जन्मलग्न, चन्द्रमा और सूर्य — इन तीनों में से जो बली हो, उससे १०वें भाव (कर्मभाव) में स्थित ग्रहों से जातक की आजीविका निर्धारित करें।
                २. यदि दशम भाव रिक्त हो, तो दशमेश (10th Lord) नवांश कुंडली (D-9) में जिस राशि में बैठा हो, उस नवांश राशि के स्वामी (Navamsa Dispositor of the 10th Lord) के कारकत्व से आजीविका होती है:
                • सूर्य नवांश: राजसेवा, प्रशासन, चिकित्सा, स्वर्ण/वित्त • चन्द्र नवांश: जल, मोती, कृषि, जनसम्पर्क, वस्त्र • मंगल नवांश: सेना, पुलिस, अग्नि, धातु, अभियान्त्रिकी (Engineering), भूमि • बुध नवांश: लेखन, गणित, सॉफ्टवेयर, व्यापार, ज्योतिष, शिल्प • गुरु नवांश: शिक्षा, न्याय, वित्त, परामर्श, धर्म • शुक्र नवांश: कला, रत्न, सौन्दर्य, वाहन, होटल, ऐश्वर्य • शनि नवांश: उद्योग, श्रम, खनिज, निर्माण एवं सेवा।
            """.trimIndent(),
            meaningEnglish = """
                English Translation & Classical Commentary:
                Chapter 5 (Karma-Jiva) is Mantreshwara's celebrated treatise on Livelihood and Career:
                1. Examine the 10th house (Karma Bhava) reckoned from the Ascendant (Lagna), Moon, and Sun: planets occupying the 10th house from the strongest of these three directly shape one's profession.
                2. If the 10th house is unoccupied, find the sign occupied by the 10th Lord in the D-9 Navamsa chart: the planetary Lord of that Navamsa sign (the Navamsa dispositor of the 10th lord) dictates the native's source of wealth and vocation:
                • Sun's Navamsa: Government, executive authority, medicine, finance • Moon's Navamsa: Commerce in liquids, pearls, hospitality, agriculture • Mars's Navamsa: Defense, engineering, metallurgy, surgery, real estate • Mercury's Navamsa: Mathematics, writing, IT/analytics, accounting, astrology, trade • Jupiter's Navamsa: Law, academia, advisory leadership, banking • Venus's Navamsa: Arts, luxury, jewelry, media, hospitality • Saturn's Navamsa: Manufacturing, infrastructure, mining, public service.
            """.trimIndent(),
            chartRuleKey = "PD_KARMA_JIVA"
        ),

        // 6. Adhyaya 6 (Part I) — Yoga-Bheda I (Pancha Mahapurusha & Veshi/Vashi/Ubhayachari Solar Yogas)
        PhaladeepikaShlokaEntity(
            skandhaCode = "YOGAS_RAJAYOGA",
            chapterNumber = 6,
            verseReference = "Phaladeepika • Adhyaya 6 • Shlokas 1–13",
            domainCategory = PhaladeepikaDomainFilter.MAHAPURUSHA_CHANDRA_YOGA.code,
            titleSanskrit = "अध्यायः ६ (प्रथमभागः) • योगभेदाध्यायः (पञ्चमहापुरुषयोगाः एवं वेशि-वाशि-उभयचरीयोगाः)",
            titleHindi = "अध्याय ६ (भाग १) • योगभेदाध्याय (पञ्चमहापुरुष योग एवं सूर्य के वेशि, वाशि व उभयचरी योग)",
            titleEnglish = "Chapter 6 (Part I) • Yoga-Bheda I (Pancha Mahapurusha & Solar Veshi/Vashi/Ubhayachari Yogas)",
            shlokaSanskrit = """
                अथ पञ्चमहापुरुषयोगाः — स्वोच्चे स्वभे वा यदि केन्द्रसंस्थाः
                कुजेन रुचकः शशिजेन भद्रो जीवेन हंसो भृगुणा च मालव्यः ।
                शनैश्चरेणैव शशः प्रदिष्टः साम्राज्ययुक्ताः सुगुणप्रधानाः ॥ ६.१-४ ॥
                हित्वाेन्दुं सवितुः परत्र खचरा वेशिः पुरो वाशिभाक्
                उभयचरी उभयतः स्थिता यदि शुभाः कुर्वन्ति भूपालकम् ॥ ६.५-७ ॥
                IAST: svocce svabhe vā yadi kendrasaṁsthāḥ kujena rucakaḥ śaśijena bhadro...
                hitvenduṁ savituḥ paratra khacarā veśiḥ puro vāśibhāk || 6.1-7 ||
            """.trimIndent(),
            arthHindi = """
                हिन्दी अनुवाद एवं भावार्थ:
                अध्याय ६ के प्रथम भाग में मन्त्रेश्वर पञ्चमहापुरुष योगों (मंगल से रुचक, बुध से भद्र, गुरु से हंस, शुक्र से मालव्य और शनि से शश) तथा सूर्य से बनने वाले ३ योगों का वर्णन करते हैं:
                • वेशि योग (Veshi Yoga): चन्द्रमा को छोड़कर सूर्य से २रे भाव में ग्रह हों तो जातक सत्यवादी, सन्तुलित और धनवान होता है।
                • वाशि योग (Vashi Yoga): सूर्य से १२वें भाव में शुभ ग्रह हों तो जातक तेजस्वी, विद्वान और राजप्रिय होता है।
                • उभयचरी योग (Ubhayachari Yoga): सूर्य के दोनों ओर (२रे और १२वें भाव में) ग्रह स्थित हों तो जातक राजा के समान ऐश्वर्यशाली, धैर्यवान और सर्वसुख सम्पन्न होता है।
            """.trimIndent(),
            meaningEnglish = """
                English Translation & Classical Commentary:
                In the opening section of Yoga-Bheda (Ch. 6.1–13), Mantreshwara defines the Five Mahapurusha Yogas (Ruchaka, Bhadra, Hamsa, Malavya, and Shasha formed when Mars, Mercury, Jupiter, Venus, or Saturn occupy their own or exaltation sign in a Kendra) and the three Solar Yogas (excluding Moon/Rahu/Ketu):
                • Veshi Yoga: Planet(s) in the 2nd house from the Sun (grants truthfulness, poise, and wealth).
                • Vashi Yoga: Planet(s) in the 12th house from the Sun (grants intelligence, renown, and leadership).
                • Ubhayachari Yoga: Planets flanking the Sun in both the 2nd and 12th houses (grants kingly stature, resilience, and charismatic authority).
            """.trimIndent(),
            chartRuleKey = "PD_MAHAPURUSHA_SOLAR_YOGAS"
        ),

        // 7. Adhyaya 6 (Part II) — Yoga-Bheda II (Lunar Sunapha/Anapha/Durudhara, Gajakesari, Amala, Sankhya Yogas)
        PhaladeepikaShlokaEntity(
            skandhaCode = "YOGAS_RAJAYOGA",
            chapterNumber = 6,
            verseReference = "Phaladeepika • Adhyaya 6 • Shlokas 14–56",
            domainCategory = PhaladeepikaDomainFilter.MAHAPURUSHA_CHANDRA_YOGA.code,
            titleSanskrit = "अध्यायः ६ (द्वितीयभागः) • सुनफा-अनफा-दुरुधरा-गजकेसरी-अमला-पर्वत-काहल-सङ्ख्यायोगाः",
            titleHindi = "अध्याय ६ (भाग २) • चन्द्र योग (सुनफा, अनफा, दुरुधरा), गजकेसरी, अमला, चामर, पर्वत एवं संख्या योग",
            titleEnglish = "Chapter 6 (Part II) • Lunar Yogas, Gajakesari, Amala, Parvata, Kahala & Sankhya Yogas",
            shlokaSanskrit = """
                हित्वाऽर्कं सुनफाऽनफा दुरुधरा चान्द्राद् द्वितीयान्त्ययोः
                उभयस्थैश्च खगैस्तदभावे केमद्रुमः कीर्तितः ॥ ६.१४ ॥
                लग्नाद्वा चन्दतो वा दशमभवने चेच्छुभोऽसौ अमलाख्यः
                कीर्तिराचन्द्रतारं धनगुणसहितो भूमिपालप्रियोऽसौ ॥ ६.३२ ॥
                IAST: hitvā'rkaṁ sunaphā'naphā durudharā cāndrād dvitīyāntyayoḥ...
                lagnād vā candrato vā daśamabhavane cec chubho'sau amalākhyaḥ || 6.14, 6.32 ||
            """.trimIndent(),
            arthHindi = """
                हिन्दी अनुवाद एवं भावार्थ:
                अध्याय ६ के द्वितीय भाग में मन्त्रेश्वर प्रसिद्ध चन्द्र एवं लग्न योगों का सूत्र देते हैं:
                • सुनफा, अनफा एवं दुरुधरा योग: सूर्य को छोड़कर चन्द्रमा से २रे भाव में ग्रह हो तो 'सुनफा' (स्वार्जित धन व बुद्धि), १२वें में हो तो 'अनफा' (तेज व उत्तम स्वास्थ्य), और दोनों ओर हों तो 'दुरुधरा' (वाहन, भूमि व प्रचुर ऐश्वर्य) योग बनता है।
                • अमला कीर्ति योग (६.३२): लग्न या चन्द्रमा से १०वें भाव में केवल शुभ ग्रह (गुरु, शुक्र, शुभ बुध) स्थित हो तो 'अमला योग' बनता है, जो जातक को निष्कलंक यश, पवित्र आचरण और स्थायी राजसम्मान देता है।
                • इसके अतिरिक्त गजकेसरी, वसुमती (उपचय में शुभ ग्रह), महाभाग्य, चामर, शंख, भेरी, मृदंग, श्रीनाथ, शरद, मत्स्य, कूर्म, खड्ग, लक्ष्मी और ७ संख्या योग (वल्लकी, दाम, पाश, केदार, शूल, युग, गोल) वर्णित हैं।
            """.trimIndent(),
            meaningEnglish = """
                English Translation & Classical Commentary:
                In Yoga-Bheda Part II (Ch. 6.14–56), Mantreshwara presents the classical Lunar and Benefic Yogas:
                • Sunapha, Anapha & Durudhara: Formed by planets (other than the Sun) in the 2nd, 12th, or both houses from the Moon, bestowing self-made wealth, charisma, and material enjoyment.
                • Amala Yoga (6.32): When a natural benefic occupies the 10th house from either Lagna or Moon, the native achieves spotless ethical renown ("fame lasting as long as the Moon and stars") and high professional honor.
                • Also detailed here are Gajakesari, Vasumati (benefics in Upachayas 3, 6, 10, 11), Chamara, Shankha, Bheri, Mridanga, Lakshmi, Parvata, Kahala, and the 7 Sankhya (planetary distribution) Yogas.
            """.trimIndent(),
            chartRuleKey = "PD_CHANDRA_AMALA_YOGAS"
        ),

        // 8. Adhyaya 6 (Part III) — Viparita Raja Yogas (Harsha, Sarala & Vimala Yogas — Shlokas 61–69)
        PhaladeepikaShlokaEntity(
            skandhaCode = "YOGAS_RAJAYOGA",
            chapterNumber = 6,
            verseReference = "Phaladeepika • Adhyaya 6 • Shlokas 61–69",
            domainCategory = PhaladeepikaDomainFilter.VIPARITA_NEECHABHANGA_RAJAYOGA.code,
            titleSanskrit = "अध्यायः ६ (तृतीयभागः) • विपरीतराजयोगाः — हर्षयोगः (६), सरलयोगः (८) एवं विमलयोगः (१२)",
            titleHindi = "अध्याय ६ (भाग ३) • मन्त्रेश्वर प्रणीत विपरीत राजयोग — हर्ष (षष्ठेश), सरल (अष्टमेश) एवं विमल (द्वादशेश) योग",
            titleEnglish = "Chapter 6 (Part III) • Mantreshwara's Signature Viparita Raja Yogas (Harsha, Sarala & Vimala)",
            shlokaSanskrit = """
                षष्ठाष्टमव्ययाधीशाः षष्ठाष्टमव्ययस्थिताः ।
                हर्षः सरलविमलाख्यास्त्रयो योगाः क्रमेण वै ॥ ६.६१-६२ ॥
                सुखभोगयुतो हर्षे दृढबुद्धिः सरले धनी ।
                विमले तु सदाचारः स्वतन्त्रो गुणसंयुतः ॥ ६.६३-६९ ॥
                IAST: ṣaṣṭhāṣṭamavyayādhīśāḥ ṣaṣṭhāṣṭamavyayasthitāḥ |
                harṣaḥ saralavimalākhyās trayo yogāḥ krameṇa vai || 6.61-62 ||
            """.trimIndent(),
            arthHindi = """
                हिन्दी अनुवाद एवं भावार्थ:
                आचार्य मन्त्रेश्वर की फलदीपिका (अध्याय ६, श्लोक ६१–६९) 'हर्ष', 'सरल' और 'विमल' नामक तीन 'विपरीत राजयोगों' का सर्वप्रमुख शास्त्रीय स्रोत है:
                १. हर्ष योग (Harsha Yoga): जब ६ठे भाव का स्वामी (षष्ठेश) ६, ८ या १२वें (त्रिक) भाव में स्थित हो — जातक को अजेय स्वास्थ्य, शत्रु-विजय, सौभाग्य, धन और उच्च पद प्राप्त होता है।
                २. सरल योग (Sarala Yoga): जब ८वें भाव का स्वामी (अष्टमेश) ६, ८ या १२वें भाव में स्थित हो — जातक दीर्घायु, निर्भय, विद्वान, संकटों से उबरकर महान सफलता पाने वाला तथा धन-धान्य से पूर्ण होता है।
                ३. विमल योग (Vimala Yoga): जब १२वें भाव का स्वामी (द्वादशेश) ६, ८ या १२वें भाव में स्थित हो — जातक स्वतन्त्र, मितव्ययी, सदाचारी, लोकप्रिय और आध्यात्मिक/भौतिक सुखों से युक्त होता है।
            """.trimIndent(),
            meaningEnglish = """
                English Translation & Classical Commentary:
                Phaladeepika (Ch. 6, verses 61–69) is the primary canonical source in Vedic astrology for the celebrated triad of Viparita Raja Yogas (Reversal-of-Adversity Royal Yogas):
                1. Harsha Yoga: The 6th Lord placed in the 6th, 8th, or 12th house — grants invincibility over competitors, robust constitution, happiness, and leadership.
                2. Sarala Yoga: The 8th Lord placed in the 6th, 8th, or 12th house — grants longevity, fearlessness, deep scholarship, and sudden rise through crisis or transformation.
                3. Vimala Yoga: The 12th Lord placed in the 6th, 8th, or 12th house — grants financial independence, noble conduct, spiritual contentment, and honorable renown.
            """.trimIndent(),
            chartRuleKey = "PD_VIPARITA_RAJA_YOGA"
        ),

        // 9. Adhyaya 7 — Mantra-Raja-Yoga & Neecha-Bhanga Raja Yoga (Cancellation of Debilitation)
        PhaladeepikaShlokaEntity(
            skandhaCode = "YOGAS_RAJAYOGA",
            chapterNumber = 7,
            verseReference = "Phaladeepika • Adhyaya 7 • Shlokas 1–33 (esp. 26–30)",
            domainCategory = PhaladeepikaDomainFilter.VIPARITA_NEECHABHANGA_RAJAYOGA.code,
            titleSanskrit = "अध्यायः ७ • राजयोगाध्यायः एवं नीचभङ्गराजयोगसूत्राणि (श्लोकाः २६–३०)",
            titleHindi = "अध्याय ७ • राजयोगाध्याय एवं नीचभंग राजयोग के ५ प्रामाणिक सूत्र (श्लोक २६–३०)",
            titleEnglish = "Chapter 7 • Sovereign Raja Yogas & Complete Rules of Neecha-Bhanga Raja Yoga",
            shlokaSanskrit = """
                नीचे स्थितस्य खचरस्य तदीश्वरो वा
                तत्तुङ्गपोऽथ यदि चन्द्रलग्नकेन्द्रे ।
                नीचे भवेद्यदि खगो लभते च भङ्गं
                चक्रेश्वरो भवति धार्मिकभूपतिः सः ॥ ७.२६-२८ ॥
                नीचस्थितांशकपतिः स्वतुङ्गनाथो वाऽवेक्षते यदि तदापि भवेन्नृपालः ॥ ७.२९-३० ॥
                IAST: nīce sthitasya khacarasya tadīśvaro vā tattuṅgapo'tha yadi candralagnakendre |
                nīce bhaved yadi khago labhate ca bhaṅgaṁ cakreśvaro bhavati dhārmikabhūpatiḥ saḥ || 7.26-28 ||
            """.trimIndent(),
            arthHindi = """
                हिन्दी अनुवाद एवं भावार्थ:
                अध्याय ७ (श्लोक २६–३०) में आचार्य मन्त्रेश्वर 'नीचभंग राजयोग' (Cancellation of Debilitation) के ५ विश्वप्रसिद्ध नियम प्रतिपादित करते हैं। यदि कोई ग्रह अपनी नीच राशि में स्थित हो, तो उसका नीचत्व भंग होकर वह प्रबल राजयोगकारक बन जाता है यदि:
                १. उस नीच राशि का स्वामी (Dispositor) लग्न या चन्द्रमा से केन्द्र (१, ४, ७, १०) में स्थित हो।
                २. उस नीच राशि में जो ग्रह उच्च का होता है (Exaltation Lord of that sign), वह लग्न या चन्द्रमा से केन्द्र में हो।
                ३. नीच ग्रह जिस राशि में है उसका स्वामी अथवा उसका उच्चनाथ उस नीच ग्रह को पूर्ण दृष्टि से देखता हो।
                ४. दो नीच ग्रह परस्पर एक-दूसरे को देखते हों या राशि-परिवर्तन करते हों।
                ५. नीच ग्रह नवांश कुंडली (D-9) में अपनी उच्च या स्वराशि में स्थित हो। ऐसे जातक का प्रारम्भिक संघर्ष के पश्चात् चक्रवर्ती सम्राट के समान भाग्योदय होता है।
            """.trimIndent(),
            meaningEnglish = """
                English Translation & Classical Commentary:
                In Chapter 7 (verses 26–30), Mantreshwara formulates the definitive classical rules of Neecha-Bhanga Raja Yoga (Cancellation of Planetary Debilitation turning into Royal Yoga). A debilitated planet's weakness is cancelled and transmuted into extraordinary rise if any of the following hold:
                1. The Lord of the debilitation sign is in a Kendra (1, 4, 7, 10) from the Ascendant or the Moon.
                2. The planet that gets exalted in that debilitation sign is in a Kendra from the Ascendant or the Moon.
                3. The debilitation dispositor or the exaltation lord aspects the debilitated planet.
                4. The debilitated planet is exalted in the D-9 Navamsa chart or Retrograde.
                Such a native rises from adversity to remarkable authority and lasting achievement.
            """.trimIndent(),
            chartRuleKey = "PD_NEECHABHANGA_RAJAYOGA"
        ),

        // 10. Adhyaya 8 — Graha-Bhava-Phala (Effects of the 9 Grahas Across All 12 Houses)
        PhaladeepikaShlokaEntity(
            skandhaCode = "BHAVA_DASHA_GOCHARA",
            chapterNumber = 8,
            verseReference = "Phaladeepika • Adhyaya 8 • Shlokas 1–34",
            domainCategory = PhaladeepikaDomainFilter.BHAVA_CHINTA_PHALA.code,
            titleSanskrit = "अध्यायः ८ • ग्रहभावफलाध्यायः (सूर्यादिनवग्रहाणां द्वादशभावफलानि)",
            titleHindi = "अध्याय ८ • ग्रहभावफलाध्याय (सूर्य से केतु तक नवग्रहों का १२ भावों में फल)",
            titleEnglish = "Chapter 8 • Graha-Bhava-Phala (Results of the Nine Planets Across the Twelve Houses)",
            shlokaSanskrit = """
                लग्नेऽर्केऽल्पकचः क्रियासु चपलो मानी... दशमगे सद्धर्मधीविक्रमः
                लाभे भूरिधनो गदार्तिहितकृद् बाह्यार्थहा द्वादशे ॥ ८.१-४ ॥
                जीवे केन्द्रत्रिकोणस्थे सर्वदोषविनाशनम् ।
                लाभस्थे सर्वग्रहाः प्रायः कुर्वन्ति धनसम्पदः ॥ ८.१७, ८.३० ॥
                IAST: lagne'rke'lpakacaḥ kriyāsu capalo mānī... daśamage saddharmadhīvikramaḥ |
                jīve kendratrikoṇasthe sarvadoṣavināśanam || 8.1-30 ||
            """.trimIndent(),
            arthHindi = """
                हिन्दी अनुवाद एवं भावार्थ:
                अध्याय ८ में मन्त्रेश्वर सूर्य, चन्द्र, मंगल, बुध, गुरु, शुक्र, शनि, राहु और केतु—इन नवों ग्रहों के प्रथम (लग्न) से द्वादश भाव तक स्थित होने के पृथक्-पृथक् फलों का सजीव वर्णन करते हैं:
                • दशम भाव में सूर्य या मंगल कुलदीपक, प्रतापी और कार्यकुशल बनाते हैं।
                • केन्द्र या त्रिकोण में बृहस्पति एवं शुक्र समस्त अरिष्टों का नाश कर ज्ञान व वैभव देते हैं।
                • ११वें (लाभ) भाव में स्थित प्रायः सभी ग्रह (विशेषतः बली ग्रह) विविध स्रोतों से प्रचुर धनागम और मनोवांछित सिद्धि प्रदान करते हैं; वहीं ३, ६, ११ में पापग्रह (सूर्य, मंगल, शनि, राहु) शत्रुहन्ता व पराक्रमी बनाते हैं।
            """.trimIndent(),
            meaningEnglish = """
                English Translation & Classical Commentary:
                In Graha-Bhava-Phala (Ch. 8), Mantreshwara systematically details the effects of each of the nine planets—including Rahu and Ketu—through all twelve houses:
                • Sun or Mars in the 10th house bestows executive valor, high status, and decisive accomplishment.
                • Jupiter or Venus in Kendras (1, 4, 7, 10) or Trikonas (5, 9) neutralizes afflictions and grants wisdom, spouse happiness, and wealth.
                • Almost all planets placed in the 11th house (Labha Bhava) generate abundant income and fulfillment of desires, while natural malefics (Sun, Mars, Saturn, Rahu) in the 3rd, 6th, and 11th Upachaya houses grant courage and victory over rivals.
            """.trimIndent(),
            chartRuleKey = "PD_GRAHA_BHAVA_PHALA"
        ),

        // 11. Adhyayas 9–12 — Lagna-Phala, Kalatra, Putra & Pitru/Bhagya Bhava
        PhaladeepikaShlokaEntity(
            skandhaCode = "BHAVA_DASHA_GOCHARA",
            chapterNumber = 9,
            verseReference = "Phaladeepika • Adhyayas 9–12 • Shlokas 1–28",
            domainCategory = PhaladeepikaDomainFilter.BHAVA_CHINTA_PHALA.code,
            titleSanskrit = "अध्यायः ९–१२ • लग्नफल-कलत्र-पुत्र-पितृभाग्यभावाध्यायाः",
            titleHindi = "अध्याय ९–१२ • द्वादश लग्न फल, सप्तम (विवाह), पञ्चम (संतान/प्रज्ञा) एवं नवम (भाग्य/धर्म) भाव",
            titleEnglish = "Chapters 9–12 • Results of the 12 Ascendants, Marriage (7th), Progeny (5th) & Fortune (9th)",
            shlokaSanskrit = """
                होरास्वामी गुरुर्वा भृगुतनयुतौ केन्द्रकोणोपगौ चेत्
                तद्भावस्य प्रवृद्धिः सुखधनविभवैर्लग्नभावादिषु स्यात् ॥ ९.१४ ॥
                सप्तमेशे शुभयुते स्वतुङ्गे वा कलत्रसौख्यम् ।
                पञ्चमेशे बल्युते प्रज्ञासन्तानसम्पदः ॥ १०.४, १२.७ ॥
                IAST: horāsvāmī gurur vā bhṛgutanayayutau kendrakoṇopagau cet...
                saptameśe śubhayute svatuṅge vā kalatrasaukhyam ||
            """.trimIndent(),
            arthHindi = """
                हिन्दी अनुवाद एवं भावार्थ:
                अध्याय ९ से १२ में मन्त्रेश्वर मेष से मीन तक १२ लग्नों के व्यक्तित्व, सप्तम भाव एवं शुक्र से वैवाहिक सुख, पञ्चम भाव एवं गुरु से बुद्धि व संतान, तथा नवम भाव एवं सूर्य/गुरु से धर्म, पिता और भाग्योदय का विचार सिखाते हैं। जब लग्नेश, पञ्चमेश, सप्तमेश और नवमेश अपने-अपने भाव, केन्द्र या त्रिकोण में शुभ-युक्त होते हैं, तब जातक को पारिवारिक सौभाग्य, उच्च शिक्षा और अटूट भाग्य की प्राप्ति होती है।
            """.trimIndent(),
            meaningEnglish = """
                English Translation & Classical Commentary:
                Across Chapters 9–12, Mantreshwara delineates the character of the 12 Ascendants (Ch. 9), Marriage and Partnership via the 7th house and Venus (Ch. 10–11), and Intelligence, Progeny, and Fortune via the 5th and 9th houses (Ch. 12). When the lords of the 1st, 5th, 7th, and 9th houses occupy Kendras or Trikonas in good dignity, the native enjoys harmonious marriage, brilliant intellect, and enduring fortune.
            """.trimIndent(),
            chartRuleKey = "PD_LAGNA_KALATRA_BHAGYA"
        ),

        // 12. Adhyayas 13–14 — Ayushya (Longevity) & Roga-Chinta (Medical Astrology)
        PhaladeepikaShlokaEntity(
            skandhaCode = "BHAVA_DASHA_GOCHARA",
            chapterNumber = 13,
            verseReference = "Phaladeepika • Adhyayas 13–14 • Shlokas 1–29",
            domainCategory = PhaladeepikaDomainFilter.BHAVA_CHINTA_PHALA.code,
            titleSanskrit = "अध्यायः १३–१४ • आयुष्यप्रकरणम् एवं रोगचिन्ताध्यायः (लग्नाष्टमेशौ एवं त्रिदोषविचारः)",
            titleHindi = "अध्याय १३–१४ • आयुष्य निर्णय (लग्नेश-अष्टमेश-शनि) एवं आयुर्वेदिक रोग-चिन्ता",
            titleEnglish = "Chapters 13–14 • Ayushya (Longevity & Vitality) and Roga-Chinta (Ayurvedic Medical Astrology)",
            shlokaSanskrit = """
                लग्नेशोऽष्टमनाथेन युक्तो वा बलसंयुतः ।
                केन्द्रत्रिकोणगो जीवेद्दीर्घमायुर्निरमयः ॥ १३.८ ॥
                पित्तं रविः क्षितिसुतश्च कफोऽम्बुजः शुक्रश्च
                वातात्मको दिनकरात्मज इन्दुसूनुस्त्रिदोषकृत् ॥ १४.१-३ ॥
                IAST: lagneśo'ṣṭamanāthena yukto vā balasaṁyutaḥ |
                kendratrikoṇago jīved dīrgham āyur niramayaḥ || 13.8 ||
            """.trimIndent(),
            arthHindi = """
                हिन्दी अनुवाद एवं भावार्थ:
                अध्याय १३ एवं १४ में मन्त्रेश्वर आयुबल एवं आरोग्य का सिद्धांत देते हैं:
                • लग्नेश, अष्टमेश, दशमेश और आयुकारक शनि के केन्द्र/त्रिकोण अथवा स्व/उच्च राशि में बली होने तथा केन्द्र में शुभ ग्रह होने से दीर्घायु एवं उत्तम रोग-प्रतिरोधक क्षमता प्राप्त होती है।
                • आयुर्वेदिक त्रिदोष: सूर्य और मंगल 'पित्त' प्रधान, चन्द्रमा और शुक्र 'कफ/जल' प्रधान, शनि 'वात' प्रधान, बुध 'त्रिदोष' और गुरु 'कफ-सात्त्विक' प्रकृति के कारक हैं। ६ठे व ८वें भाव के स्वामी से स्वास्थ्य सावधानी जानी जाती है।
            """.trimIndent(),
            meaningEnglish = """
                English Translation & Classical Commentary:
                In Chapters 13 and 14, Mantreshwara sets forth the rules of Longevity (Ayur-daya) and Medical Astrology (Roga-Chinta):
                • Strong placement of the Lagna Lord, 8th Lord, and Ayushkaraka Saturn in Kendras/Trikonas or own/exalted signs—reinforced by benefics in Kendras—grants long life and rapid recovery.
                • Ayurvedic Humors (Tridosha): Sun and Mars govern Pitta (bilious/fire); Moon and Venus govern Kapha/Vata-Jala; Saturn governs Vata (wind/nerves); Mercury governs mixed Tridosha; Jupiter governs balanced Sattvic Kapha.
            """.trimIndent(),
            chartRuleKey = "PD_AYUSHYA_ROGA"
        ),

        // 13. Adhyaya 15 — Bhava-Chinta (Mantreshwara's Golden Rule of House Judgement & Bhava-Karaka)
        PhaladeepikaShlokaEntity(
            skandhaCode = "BHAVA_DASHA_GOCHARA",
            chapterNumber = 15,
            verseReference = "Phaladeepika • Adhyaya 15 • Shlokas 1–30",
            domainCategory = PhaladeepikaDomainFilter.BHAVA_CHINTA_PHALA.code,
            titleSanskrit = "अध्यायः १५ • भावचिन्ताध्यायः (भावपुष्टिः, भावहाणिः एवं द्वादशभावकारकाः)",
            titleHindi = "अध्याय १५ • भावचिन्ताध्याय (मन्त्रेश्वर का भाव-वृद्धि एवं भाव-नाश का स्वर्णिम सूत्र व कारक)",
            titleEnglish = "Chapter 15 • Bhava-Chinta (Mantreshwara's Golden Rules of House Prosperity & Karakas)",
            shlokaSanskrit = """
                यो यो भावः स्वामिदृष्टो युतो वा सौम्यैर्वा स्यात्तस्य तस्याभिवृद्धिः ।
                पापैरेवं तस्य भावस्य हानिर्निर्दिष्टव्या प्रश्नतो जन्मतो वा ॥ १५.३ ॥
                लग्नादिभावकारकाः — सूर्यः गुरुः कुजो बुधो गुरुः कुजो भृगुः शनिः
                गुरुर्बुधो गुरुः शनिर्द्वादशभावकारकाः ॥ १५.१६ ॥
                IAST: yo yo bhāvaḥ svāmidṛṣṭo yuto vā saumyair vā syāt tasya tasyābhivṛddhiḥ |
                pāpair evaṁ tasya bhāvasya hānir nirdiṣṭavyā praśnato janmato vā || 15.3 ||
            """.trimIndent(),
            arthHindi = """
                हिन्दी अनुवाद एवं भावार्थ:
                अध्याय १५ का श्लोक ३ वैदिक ज्योतिष का सर्वाधिक उद्धृत महासूत्र है:
                "जन्मकुण्डली या प्रश्नकुण्डली में जो-जो भाव अपने स्वामी (भावेश) से युक्त या दृष्ट हो, अथवा शुभ ग्रहों (गुरु, शुक्र, शुभ बुध, पूर्ण चन्द्र) से युक्त या दृष्ट हो, और ६/८/१२ के स्वामियों से मुक्त हो—उस-उस भाव की निश्चय ही वृद्धि और पूर्ण सिद्धि होती है।" (१५.३)
                श्लोक १५.१६ में १२ भावों के नैसर्गिक कारक बताए गए हैं: १-सूर्य, २-गुरु, ३-मंगल, ४-बुध/चन्द्र, ५-गुरु, ६-मंगल/शनि, ७-शुक्र, ८-शनि, ९-गुरु/सूर्य, १०-बुध/सूर्य/गुरु/शनि, ११-गुरु, १२-शनि।
            """.trimIndent(),
            meaningEnglish = """
                English Translation & Classical Commentary:
                Verse 15.3 of Phaladeepika is one of the most celebrated aphorisms in all of Jyotish Shastra:
                "Whichever house (Bhava) is conjoined with or aspected by its own Lord, or conjoined with or aspected by natural benefics (Jupiter, Venus, un-afflicted Mercury, waxing Moon), that house flourishes and yields its full auspicious fruit—both in natal horoscopy (Jataka) and horary (Prashna)." (15.3)
                In verse 15.16, Mantreshwara lists the Naisargika Karakas for Houses 1 to 12: 1st-Sun, 2nd-Jupiter, 3rd-Mars, 4th-Mercury/Moon, 5th-Jupiter, 6th-Mars/Saturn, 7th-Venus, 8th-Saturn, 9th-Jupiter/Sun, 10th-Mercury/Sun/Jupiter, 11th-Jupiter, 12th-Saturn.
            """.trimIndent(),
            chartRuleKey = "PD_BHAVA_CHINTA"
        ),

        // 14. Adhyayas 16–18 — Dasha-Phala & Navagraha Dasha Effects by Dignity & Navamsa
        PhaladeepikaShlokaEntity(
            skandhaCode = "BHAVA_DASHA_GOCHARA",
            chapterNumber = 16,
            verseReference = "Phaladeepika • Adhyayas 16–18 • Shlokas 1–34",
            domainCategory = PhaladeepikaDomainFilter.DASHA_ASHTAKAVARGA.code,
            titleSanskrit = "अध्यायः १६–१८ • दशाफलाध्यायः एवं नवग्रहदशापाकः (उच्च-स्वक्षेत्र-नवांशवशात् फलम्)",
            titleHindi = "अध्याय १६–१८ • दशाफलाध्याय (ग्रह के उच्च, स्वराशि, मित्र व नवांश बल के अनुसार महादशा फल)",
            titleEnglish = "Chapters 16–18 • Dasha-Phala (Planetary Period Results by Dignity, House & Navamsa)",
            shlokaSanskrit = """
                स्वोच्चे स्वभे सुहृद्भे वा शुभदृष्ट्युतो ग्रहः ।
                दशादौ मध्यमेऽन्ते वा दिशतीष्टफलं नृणाम् ॥ १६.१० ॥
                राशिप्रणाशं कुरुते नवांशो नवांशनाशं कुरुते च राशिः ।
                राश्यांश्योर्बलसमन्वितो यो ददाति राज्यं खचरो दशायाम् ॥ १७.४ ॥
                IAST: svocce svabhe suhṛdbhe vā śubhadṛṣṭayuto grahaḥ |
                daśādau madhyame'nte vā diśatīṣṭaphalaṁ nṛṇām || 16.10 ||
            """.trimIndent(),
            arthHindi = """
                हिन्दी अनुवाद एवं भावार्थ:
                अध्याय १६ से १८ में मन्त्रेश्वर महादशा के फलीभूत होने का नियम बताते हैं:
                • जो ग्रह जन्मराशि (D-1) और नवांश (D-9) दोनों में बली (उच्च, मूलत्रिकोण, स्वराशि, वर्गोत्तम या मित्रगृही) हो तथा केन्द्र/त्रिकोण का स्वामी हो, वह अपनी महादशा और अन्तर्दशा में राजयोग, पदोन्नति और अटूट लक्ष्मी प्रदान करता है।
                • दशा के ३ भागों में: राशि के आदि में स्थित ग्रह दशा के प्रथम भाग में, मध्य का ग्रह मध्य भाग में, तथा अन्त का ग्रह दशा के अन्तिम भाग में अपना पूर्ण फल प्रकट करता है (द्रेक्काण क्रम)।
            """.trimIndent(),
            meaningEnglish = """
                English Translation & Classical Commentary:
                Across Chapters 16–18, Mantreshwara formulates the interpretive laws of Planetary Dashas:
                • A planet strong in both the D-1 Rasi and D-9 Navamsa charts (occupying exaltation, Moolatrikona, own sign, Vargottama, or friendly Kendra/Trikona) bestows royal elevation, wealth, and fulfillment during its Dasha.
                • Timing within a Dasha: A planet in the first Drekkana (0°–10°) manifests its primary results in the first third of its Dasha; in the middle Drekkana (10°–20°) in the middle third; and in the last Drekkana (20°–30°) in the final third.
            """.trimIndent(),
            chartRuleKey = "PD_DASHA_PHALA"
        ),

        // 15. Adhyayas 19–21 — Vimshottari Mahadasha, Antardasha (Bhukti) & Kalachakra Dasha
        PhaladeepikaShlokaEntity(
            skandhaCode = "BHAVA_DASHA_GOCHARA",
            chapterNumber = 19,
            verseReference = "Phaladeepika • Adhyayas 19–21 • Shlokas 1–32",
            domainCategory = PhaladeepikaDomainFilter.DASHA_ASHTAKAVARGA.code,
            titleSanskrit = "अध्यायः १९–२१ • विंशोत्तरीदशा-अन्तर्दशा-कालचक्रदशाध्यायाः",
            titleHindi = "अध्याय १९–२१ • विंशोत्तरी महादशा-अन्तर्दशा (भुक्ति) समन्वय एवं कालचक्र दशा",
            titleEnglish = "Chapters 19–21 • Vimshottari Mahadasha-Bhukti Synergy & Kalachakra Dasha",
            shlokaSanskrit = """
                दशापतेः केन्द्रत्रिकोणसंस्थो लाभे तृतीये यदि वाऽन्तरेशः ।
                तयोर्दशापाकवशात्सुखश्रीराज्यार्थलाभाः प्रभवन्ति नित्यम् ॥ १९.८ ॥
                असौम्यभावे रिपुरन्ध्ररिःफे दशापतेरन्तरपोऽशुभकृत् ॥ १९.९ ॥
                IAST: daśāpateḥ kendratrikoṇasaṁstho lābhe tṛtīye yadi vā'ntareśaḥ |
                tayor daśāpākavaśāt sukhaśrīrājyārthalābhāḥ prabhavanti nityam || 19.8 ||
            """.trimIndent(),
            arthHindi = """
                हिन्दी अनुवाद एवं भावार्थ:
                अध्याय १९ से २१ में मन्त्रेश्वर महादशा स्वामी (Dasha Lord) और अन्तर्दशा स्वामी (Bhukti Lord) के पारस्परिक सम्बन्ध (षडाष्टक, द्विर्द्वादश बनाम केन्द्र-त्रिकोण-लाभ) का नियम स्पष्ट करते हैं:
                "जब अन्तर्दशा का स्वामी महादशा के स्वामी से केन्द्र (१, ४, ७, १०), त्रिकोण (५, ९), लाभ (११) या पराक्रम (३) भाव में स्थित हो तथा दोनों में नैसर्गिक/तात्कालिक मैत्री हो, तब उस भुक्ति में सुख, श्री, राज्य और अर्थलाभ होता है। इसके विपरीत महादशानाथ से ६, ८ या १२वें (षडाष्टक/द्विर्द्वादश) में स्थित अशुभ भुक्तिनाथ संघर्ष देता है।" (१९.८–९)
            """.trimIndent(),
            meaningEnglish = """
                English Translation & Classical Commentary:
                In Chapters 19–21, Mantreshwara provides the key rule for judging Antardasha (Bhukti) sub-periods within Vimshottari and Kalachakra Dashas:
                "When the Antardasha Lord is situated in a Kendra (1, 4, 7, 10), Trikona (5, 9), 11th, or 3rd house reckoned from the Mahadasha Lord—and shares natural or temporal friendship—their combined period produces happiness, wealth, and professional rise. Conversely, an Antardasha Lord placed in the 6th, 8th, or 12th (Shadashtaka or Dwirdwadasha) from the Mahadasha Lord requires caution and remedial measures." (19.8–9)
            """.trimIndent(),
            chartRuleKey = "PD_VIMSHOTTARI_BHUKTI"
        ),

        // 16. Adhyayas 22–23 — Dasha-Chhidra (Transition Periods) & Ashtakavarga Bindu Phala
        PhaladeepikaShlokaEntity(
            skandhaCode = "BHAVA_DASHA_GOCHARA",
            chapterNumber = 23,
            verseReference = "Phaladeepika • Adhyayas 22–23 • Shlokas 1–38",
            domainCategory = PhaladeepikaDomainFilter.DASHA_ASHTAKAVARGA.code,
            titleSanskrit = "अध्यायः २२–२३ • दशाच्छिद्राध्यायः एवं अष्टकवर्गबिन्दुफलाध्यायः",
            titleHindi = "अध्याय २२–२३ • दशाच्छिद्र (सन्धि काल) एवं अष्टकवर्ग (भिन्नाष्टक व सर्वाष्टक बिन्दु फल)",
            titleEnglish = "Chapters 22–23 • Dasha-Chhidra Transitions & Ashtakavarga Bindu System",
            shlokaSanskrit = """
                अष्टाधिकैर्विंशतिभिस्तु बिन्दुभिर्भावः शुभो मध्यफलस्तु अष्टविंशे ।
                तदूनबिन्दुर्न शुभप्रदः स्याद् गोचरकालेऽपि दशान्तरे वा ॥ २३.२४ ॥
                त्रिकोणशोधनं कृत्वा एकाधिपत्यमेव च ।
                पिण्डसाधनयोगेन ग्रहस्य बलमादिशेत् ॥ २३.३१ ॥
                IAST: aṣṭādhikair viṁśatibhis tu bindubhir bhāvaḥ śubho madhyaphalas tu aṣṭaviṁśe |
                tadūnabindur na śubhapradaḥ syād gocarakāle'pi daśāntare vā || 23.24 ||
            """.trimIndent(),
            arthHindi = """
                हिन्दी अनुवाद एवं भावार्थ:
                अध्याय २२ में दशा-अन्त के सन्धिकाल (दशाच्छिद्र) में सावधानी व शांति का विधान है, तथा अध्याय २३ में अष्टकवर्ग का संपूर्ण गणित एवं फलित दिया गया है:
                • भिन्नाष्टकवर्ग में किसी राशि में ४ बिन्दु सम, ५ से ८ बिन्दु उत्तम (श्रेष्ठ फलदायी) और ० से ३ बिन्दु न्यून माने जाते हैं।
                • सर्वाष्टकवर्ग (३३७ बिन्दु) में २८ बिन्दु मध्यमान हैं: जिस भाव में २८ से अधिक (विशेषतः ३०+) शुभ बिन्दु होते हैं, वह भाव गोचर और दशा दोनों में समृद्धि देता है। एकादश (११) भाव के बिन्दु दशम (१०) से अधिक हों और दशम के बिन्दु द्वादश (१२) से अधिक हों, तो जातक आजीवन धनी व सफल रहता है।
            """.trimIndent(),
            meaningEnglish = """
                English Translation & Classical Commentary:
                In Chapters 22 and 23, Mantreshwara examines Dasha-Chhidra (vulnerable junction periods at the close of a Mahadasha) and the Ashtakavarga system:
                • In Bhinnashtakavarga (individual planet's 8-source table), 4 Bindus is neutral, 5–8 Bindus is auspicious, and 0–3 Bindus is weak.
                • In Sarvashtakavarga (total 337 Bindus), 28 Bindus is the par threshold per house: houses scoring above 28 (especially 30+ Bindus) flourish during transits and Dashas. When the 11th house (gains) has more Bindus than the 12th (expenses) and the 10th exceeds the 9th, lifelong financial prosperity is assured.
            """.trimIndent(),
            chartRuleKey = "PD_ASHTAKAVARGA_SAV"
        ),

        // 17. Adhyayas 24–25 — Upagraha-Phala (Mandi/Gulika, Dhuma, etc.) & Drekkana/Trimsamsa
        PhaladeepikaShlokaEntity(
            skandhaCode = "BHAVA_DASHA_GOCHARA",
            chapterNumber = 25,
            verseReference = "Phaladeepika • Adhyayas 24–25 • Shlokas 1–28",
            domainCategory = PhaladeepikaDomainFilter.UPAGRAHA_GOCHARA_VEDHA.code,
            titleSanskrit = "अध्यायः २४–२५ • द्रेक्काणत्रिंशांशस्वरूपम् एवं उपग्रहफलाध्यायः (गुलिक/मान्दिः)",
            titleHindi = "अध्याय २४–२५ • द्रेक्काण-त्रिंशांश स्वरूप एवं उपग्रह फलाध्याय (मान्दि/गुलिक व धूमादि उपग्रह)",
            titleEnglish = "Chapters 24–25 • Drekkana/Trimsamsa Signatures & Upagrahas (Mandi/Gulika)",
            shlokaSanskrit = """
                धूमो व्यतीपातपरिवेषेन्द्रचापध्वजाः सूर्यमुखप्रसिद्धाः ।
                शनैश्चरस्यात्मज एव मान्दिर्गुलिकसंज्ञः खलु पापरूपः ॥ २५.१-५ ॥
                त्रिलाभषष्ठोपगतो हि मान्दिः करोति लक्ष्मीं विजयं नराणाम् ॥ २५.१६ ॥
                IAST: dhūmo vyatīpātapariveṣendracāpadhvajāḥ sūryamukhaprasiddhāḥ |
                śanaiścarasyātmaja eva māndir gulikasaṁjñaḥ... trilābhaṣaṣṭhopagato hi māndiḥ || 25.1-16 ||
            """.trimIndent(),
            arthHindi = """
                हिन्दी अनुवाद एवं भावार्थ:
                अध्याय २४ में ३६ द्रेक्काणों व त्रिंशांश का स्वरूप तथा अध्याय २५ में सूर्य के ५ अप्रकाश उपग्रह (धूम, व्यतीपात, परिवेष, इन्द्रचाप, उपकेतु) और वार-वेला से उत्पन्न उपग्रहों (विशेषतः शनि के पुत्र 'मान्दि/गुलिक') का फल वर्णित है:
                • मान्दि (गुलिक) सामान्य भावों में प्रारब्ध की कठिन परीक्षा लेता है, किन्तु यदि मान्दि ३ (पराक्रम), ६ (शत्रु) या ११ (लाभ) उपचय भावों में स्थित हो (श्लोक २५.१६), तो जातक को अपार धन-लक्ष्मी, साहस और शत्रुओं पर विजय प्रदान करता है।
                • मान्दि जिस राशि में बैठता है, उसके स्वामी का नवांशेश भी आयु व कर्म-संस्कार में महत्त्वपूर्ण भूमिका निभाता है।
            """.trimIndent(),
            meaningEnglish = """
                English Translation & Classical Commentary:
                In Chapters 24 and 25, Mantreshwara describes the 36 Drekkanas, Trimsamsa lords, the five mathematical Upagrahas derived from the Sun's longitude (Dhuma, Vyatipata, Parivesha, Indrachapa, Upaketu), and the time-based Upagrahas led by Saturn's son Mandi (Gulika):
                • While Mandi/Gulika in soft houses tests karmic discipline, Mantreshwara explicitly states (25.16) that Mandi placed in the 3rd, 6th, or 11th Upachaya houses bestows abundant wealth, fearlessness, and triumph over obstacles.
            """.trimIndent(),
            chartRuleKey = "PD_UPAGRAHA_MANDI"
        ),

        // 18. Adhyayas 26–28 — Gochara-Phala, Exact Vedha (Obstruction) Rules & Concluding Synthesis
        PhaladeepikaShlokaEntity(
            skandhaCode = "BHAVA_DASHA_GOCHARA",
            chapterNumber = 26,
            verseReference = "Phaladeepika • Adhyayas 26–28 • Shlokas 1–50",
            domainCategory = PhaladeepikaDomainFilter.UPAGRAHA_GOCHARA_VEDHA.code,
            titleSanskrit = "अध्यायः २६–२८ • गोचरफलाध्यायः (सवेधगोचरचक्रम्) एवं प्रकीर्णाध्यायः",
            titleHindi = "अध्याय २६–२८ • गोचरफलाध्याय (चन्द्रराशि से शुभ गोचर एवं वेध-चक्र नियम) तथा उपसंहार",
            titleEnglish = "Chapters 26–28 • Gochara-Phala (Transit Rules with Exact Vedha Obstruction Pairs) & Conclusion",
            shlokaSanskrit = """
                सूर्यः षट्त्र्यब्धिदशलाभसंस्थो वेधो नवद्वादशपञ्चमाद्यैः ।
                पित्रात्मजो नैव करोति वेधं छायया सार्धं च रविस्तथैव ॥ २६.१-२५ ॥
                गुरोर्द्विपञ्चसप्तैकादशनवमेषु वेधः द्वादशचतुर्थतृतीयदशमाष्टमैः ।
                गोचरफलं हि दशाविपाके सम्यक् परीक्ष्य कथयेन्मतिमान् सदैव ॥ २६.२८-३४ ॥
                IAST: sūryaḥ ṣaṭtryabdhidaśalābhasaṁstho vedho navadvādaśapañcamādyaiḥ |
                guror dvipañcasaptaikādaśanavameṣu vedhaḥ dvādaśacaturthatṛtīyadaśamāṣṭamaiḥ || 26.1-34 ||
            """.trimIndent(),
            arthHindi = """
                हिन्दी अनुवाद एवं भावार्थ:
                अध्याय २६ (गोचरफलाध्याय) में आचार्य मन्त्रेश्वर नवग्रहों के शुभ गोचर भावों के साथ-साथ 'वेध' (Obstruction / Cancellation of Benefic Transit) के अचूक नियम देते हैं:
                • सूर्य: ३/९, ६/१२, १०/४, ११/५ वेध युग्म (पिता-पुत्र होने से सूर्य और शनि एक-दूसरे का वेध नहीं करते!)।
                • चन्द्रमा: १/५, ३/९, ६/१२, ७/२, १०/४, ११/८ वेध युग्म (चन्द्रमा और बुध एक-दूसरे का वेध नहीं करते!)।
                • मंगल व शनि: ३/१२, ६/९, ११/५ वेध युग्म।
                • बृहस्पति: २/१२, ५/४, ७/३, ९/१०, ११/८ वेध युग्म।
                • बुध: २/५, ४/३, ६/९, ८/१, १०/८, ११/१२ • शुक्र: १/८, २/७, ३/१, ४/१०, ५/९, ८/५, ९/११, ११/६, १२/३।
                मन्त्रेश्वर निष्कर्ष देते हैं कि गोचर फल का निर्णय सदैव सक्रिय महादशा-अन्तर्दशा एवं अष्टकवर्ग बिन्दुओं के साथ मिलाकर ही करना चाहिए।
            """.trimIndent(),
            meaningEnglish = """
                English Translation & Classical Commentary:
                In Chapter 26 (Gochara-Phala), Mantreshwara codifies the exact Vedha (planetary transit obstruction) pairs reckoned from the natal Moon, along with the famous Father-Son exceptions:
                • Sun (auspicious in 3, 6, 10, 11) is obstructed by planets in (9, 12, 4, 5) — Exception: Saturn and Sun never cause Vedha to each other!
                • Moon (1, 3, 6, 7, 10, 11) is obstructed by (5, 9, 12, 2, 4, 8) — Exception: Mercury and Moon never cause Vedha to each other!
                • Mars & Saturn (3, 6, 11) are obstructed by (12, 9, 5).
                • Jupiter (2, 5, 7, 9, 11) is obstructed by (12, 4, 3, 10, 8).
                • Mercury (2, 4, 6, 8, 10, 11) by (5, 3, 9, 1, 8, 12) • Venus (1, 2, 3, 4, 5, 8, 9, 11, 12) by (8, 7, 1, 10, 9, 5, 11, 6, 3).
                Mantreshwara concludes that Gochara transits act as the delivery trigger for fruits promised by the natal chart and active Dasha-Bhukti.
            """.trimIndent(),
            chartRuleKey = "PD_GOCHARA_VEDHA"
        )
    )

    /**
     * Dynamically evaluates how a given Phaladeepika Adhyaya applies to the user's active birth chart
     * in Sanskrit, Hindi, and English.
     */
    fun evaluateVerseForChart(
        verse: PhaladeepikaShlokaEntity,
        parsed: ParsedHoroscope
    ): BphsLiveChartApplication {
        val shastra = VedicShastraEngine.analyzeHoroscope(parsed)
        val lagna = parsed.lagnaRasi
        val sun = parsed.grahas.firstOrNull { it.id == "sun" }
        val moon = parsed.grahas.firstOrNull { it.id == "moon" }
        val jupiter = parsed.grahas.firstOrNull { it.id == "jupiter" }
        val venus = parsed.grahas.firstOrNull { it.id == "venus" }
        val saturn = parsed.grahas.firstOrNull { it.id == "saturn" }
        val activeMaha = parsed.dashas.firstOrNull { it.isCurrent } ?: parsed.dashas.firstOrNull()
        val activeBhukti = activeMaha?.let { VedicShastraEngine.computeAntardashas(it).firstOrNull { b -> b.isCurrent } }
        val shadbalaTop = shastra.planetMetrics.values.maxByOrNull { it.shadbalaPercent }
        val shadbalaTopName = shadbalaTop?.grahaId?.replaceFirstChar { it.uppercase() } ?: "Jupiter"
        val shadbalaTopRupas = shadbalaTop?.shadbalaRupas ?: "6.8"
        val gochara = GlobalAstrologySuiteEngine.computeLiveGochara(parsed)

        return when (verse.chartRuleKey) {
            "PD_RASI_BHEDA" -> BphsLiveChartApplication(
                verdictSanskrit = "जन्मलग्नराशिः ${lagna.sanskritName} (${lagna.lord} स्वामिकः, ${lagna.element} तत्त्वम्) • चन्द्रराशिः ${parsed.panchanga.rasiOfMoon}।",
                verdictHindi = "फलदीपिका अध्याय १ (राशिभेद) के अनुसार आपका उदय लग्न ${lagna.sanskritName} (स्वामी: ${lagna.lord}, तत्त्व: ${lagna.element}) और चन्द्र राशि ${parsed.panchanga.rasiOfMoon} है, जो आपके शारीरिक गठन एवं स्वभाव का मूल आधार है।",
                verdictEnglish = "Per Phaladeepika Ch. 1 (Rasi-Bheda), your Kalapurusha rising sign is ${lagna.sanskritName} (${lagna.englishName}, ruled by ${lagna.lord}, ${lagna.element} element) with Moon in ${parsed.panchanga.rasiOfMoon}."
            )

            "PD_GRAHA_BHEDA" -> BphsLiveChartApplication(
                verdictSanskrit = "आत्मा सूर्यः ${sun?.rasi?.sanskritName ?: "—"} (${sun?.formattedDegree ?: ""}) • मनः चन्द्रः ${moon?.rasi?.sanskritName ?: "—"} • ज्ञानं गुरुः ${jupiter?.rasi?.sanskritName ?: "—"}।",
                verdictHindi = "अध्याय २ (ग्रहभेद) के अनुसार आपकी कुंडली में आत्मा कारक सूर्य ${sun?.rasi?.sanskritName ?: "—"}, मन कारक चन्द्रमा ${moon?.rasi?.sanskritName ?: "—"} और ज्ञान/सुख कारक बृहस्पति ${jupiter?.rasi?.sanskritName ?: "—"} राशि में स्थित हैं।",
                verdictEnglish = "Per Phaladeepika Ch. 2 (Graha-Bheda), your Soul significator Sun is in ${sun?.rasi?.sanskritName ?: "—"} (${sun?.formattedDegree ?: ""}), Mind significator Moon is in ${moon?.rasi?.sanskritName ?: "—"}, and Wisdom significator Jupiter is in ${jupiter?.rasi?.sanskritName ?: "—"}."
            )

            "PD_VARGA_BHEDA" -> {
                val vargottamas = shastra.planetMetrics.values.filter { it.isVargottama }
                    .joinToString(", ") { it.grahaId.replaceFirstChar { c -> c.uppercase() } }
                    .ifBlank { "लग्न/नवांश समन्वय (${lagna.sanskritName} / ${parsed.navamsaLagnaRasi.sanskritName})" }
                BphsLiveChartApplication(
                    verdictSanskrit = "दशवर्गबलं परीक्षितम् • वर्गोत्तम/प्रमुखस्थितयः — $vargottamas।",
                    verdictHindi = "अध्याय ३ (वर्गभेद) के अनुसार आपकी कुंडली में वर्गोत्तम एवं प्रमुख वर्ग-बली ग्रह: $vargottamas, जो पारिजात/गोपुर/सिंहासन तुल्य शुभ बल प्रदान करते हैं।",
                    verdictEnglish = "Per Phaladeepika Ch. 3 (Varga-Bheda), Vargottama and fortified divisional placements in your chart include: $vargottamas."
                )
            }

            "PD_SHADBALA_ISHTA" -> {
                val digbaliPlanets = shastra.planetMetrics.values.filter { it.hasDigbala }
                    .joinToString(", ") { it.grahaId.replaceFirstChar { c -> c.uppercase() } }
                    .ifBlank { shadbalaTopName }
                BphsLiveChartApplication(
                    verdictSanskrit = "षड्बलाग्रणीः: $shadbalaTopName ($shadbalaTopRupas रूपाणि) • दिग्बली: $digbaliPlanets।",
                    verdictHindi = "अध्याय ४ (ग्रहबलभेद) के अनुसार आपकी कुंडली में सर्वोच्च षड्बली और उच्च इष्टफल युक्त ग्रह '$shadbalaTopName' ($shadbalaTopRupas रूप बल) हैं तथा दिग्बली प्रभाव: $digbaliPlanets।",
                    verdictEnglish = "Per Phaladeepika Ch. 4 (Graha-Bala-Bheda), your Shadbala & Ishta-Phala leader is $shadbalaTopName ($shadbalaTopRupas Rupas, ${shadbalaTop?.shadbalaPercent ?: 115}%), with directional Digbala held by: $digbaliPlanets."
                )
            }

            "PD_KARMA_JIVA" -> {
                val tenthRasiNum = ((lagna.number + 8) % 12) + 1
                val tenthRasiLord = RasiInfo.fromNumber(tenthRasiNum).lord
                val tenthPlanets = parsed.grahas.filter { it.rasi.number == tenthRasiNum }
                val tenthLordGraha = parsed.grahas.firstOrNull {
                    it.name.equals(tenthRasiLord, ignoreCase = true)
                } ?: sun
                val d9DispositorLord = tenthLordGraha?.navamsaRasi?.lord ?: lagna.lord
                val tenthOccupantsLabel = tenthPlanets.joinToString(", ") { it.name }.ifBlank { "दशमेश ${tenthLordGraha?.name ?: lagna.lord}" }
                BphsLiveChartApplication(
                    verdictSanskrit = "कर्मभावस्थाः/दशमेशः: $tenthOccupantsLabel • दशमेशनवांशपतिः (वृत्तिनाथः): $d9DispositorLord (${tenthLordGraha?.navamsaRasi?.sanskritName ?: "—"} नवांशे)।",
                    verdictHindi = "अध्याय ५ (कर्मजीवाध्याय) के सूत्र के अनुसार आपके १०वें भाव का संबंध '$tenthOccupantsLabel' से है तथा दशमेश नवांश कुंडली (D-9) में '${tenthLordGraha?.navamsaRasi?.sanskritName ?: "—"}' राशि में स्थित हैं, जिसके स्वामी '$d9DispositorLord' आपकी आजीविका, करियर और धनागम के प्रमुख सूत्रधार हैं।",
                    verdictEnglish = "Applying Mantreshwara's famous Karma-Jiva Sutra (Ch. 5): your 10th house factor is [$tenthOccupantsLabel], and your 10th Lord occupies ${tenthLordGraha?.navamsaRasi?.sanskritName ?: "—"} in D-9 Navamsa ruled by $d9DispositorLord—making $d9DispositorLord the primary significator of your career and livelihood."
                )
            }

            "PD_MAHAPURUSHA_SOLAR_YOGAS" -> {
                val sunRasi = sun?.rasi?.number ?: 1
                val secondFromSun = parsed.grahas.filter {
                    it.id !in listOf("sun", "moon", "rahu", "ketu") && ((it.rasi.number - sunRasi).mod(12)) == 1
                }
                val twelfthFromSun = parsed.grahas.filter {
                    it.id !in listOf("sun", "moon", "rahu", "ketu") && ((it.rasi.number - sunRasi).mod(12)) == 11
                }
                val solarYogaName = when {
                    secondFromSun.isNotEmpty() && twelfthFromSun.isNotEmpty() -> "उभयचरी योग (Ubhayachari Yoga)"
                    secondFromSun.isNotEmpty() -> "वेशि योग (Veshi Yoga)"
                    twelfthFromSun.isNotEmpty() -> "वाशि योग (Vashi Yoga)"
                    else -> "सूर्य-केन्द्र/त्रिकोण बल"
                }
                BphsLiveChartApplication(
                    verdictSanskrit = "सूर्ययोगः — $solarYogaName • प्रमुखमहापुरुष/केन्द्रबलम् सक्रियम्।",
                    verdictHindi = "अध्याय ६ (प्रथम भाग) के अनुसार आपकी कुंडली में सूर्य से '$solarYogaName' निर्मित हो रहा है, जो आत्मबल, वाक्-प्रभाव और नेतृत्व क्षमता को सुदृढ़ करता है।",
                    verdictEnglish = "Per Phaladeepika Ch. 6 (Part I), your solar configuration forms $solarYogaName alongside your Kendra planetary placements, fortifying leadership poise and authority."
                )
            }

            "PD_CHANDRA_AMALA_YOGAS" -> {
                val moonRasi = moon?.rasi?.number ?: 1
                val tenthFromLagnaNum = ((lagna.number + 8) % 12) + 1
                val tenthFromMoonNum = ((moonRasi + 8) % 12) + 1
                val beneficsIn10th = parsed.grahas.filter {
                    it.id in listOf("jupiter", "venus", "mercury") &&
                        (it.rasi.number == tenthFromLagnaNum || it.rasi.number == tenthFromMoonNum)
                }
                val yogaSummary = shastra.classicalYogas.filter { !it.isDosha }.take(3).joinToString(", ") { it.name }
                    .ifBlank { "सुनफा/अनफा/गजकेसरी प्रभाव" }
                val amalaNote = if (beneficsIn10th.isNotEmpty()) {
                    "अमला कीर्ति योग सक्रिय (${beneficsIn10th.joinToString { it.name }})"
                } else {
                    "चन्द्र/लग्न शुभ योग सक्रिय"
                }
                BphsLiveChartApplication(
                    verdictSanskrit = "चन्द्रलग्नयोगाः — $yogaSummary • $amalaNote।",
                    verdictHindi = "अध्याय ६ (द्वितीय भाग) के अनुसार आपकी कुंडली में सक्रिय शुभ योग: $yogaSummary ($amalaNote), जो कीर्ति, समृद्धि और सात्त्विक सम्मान प्रदान करते हैं।",
                    verdictEnglish = "Per Phaladeepika Ch. 6 (Part II), active Lunar and Benefic Yogas in your chart include: $yogaSummary ($amalaNote)."
                )
            }

            "PD_VIPARITA_RAJA_YOGA" -> {
                val viparita = shastra.classicalYogas.filter {
                    it.name.contains("Viparita", ignoreCase = true) ||
                        it.name.contains("Harsha", ignoreCase = true) ||
                        it.name.contains("Sarala", ignoreCase = true) ||
                        it.name.contains("Vimala", ignoreCase = true)
                }
                val vipText = if (viparita.isNotEmpty()) {
                    viparita.joinToString(", ") { it.name }
                } else {
                    "त्रिक भाव (६, ८, १२) स्वामियों का नियंत्रित परिहार"
                }
                BphsLiveChartApplication(
                    verdictSanskrit = "मन्त्रेश्वर-विपरीतराजयोगस्थितिः — $vipText।",
                    verdictHindi = "अध्याय ६ (श्लोक ६१–६९) के हर्ष-सरल-विमल विपरीत राजयोग सूत्र के अनुसार आपकी कुंडली में: $vipText, जो चुनौतियों व प्रतिस्पर्धा को अचानक बड़े राजयोग व विजय में परिवर्तित करने की क्षमता देता है।",
                    verdictEnglish = "Per Mantreshwara's Viparita Raja Yoga Sutra (Ch. 6.61–69 — Harsha, Sarala & Vimala), your chart shows: $vipText, turning obstacles into unexpected breakthroughs."
                )
            }

            "PD_NEECHABHANGA_RAJAYOGA" -> {
                val neechaBhanga = shastra.classicalYogas.filter {
                    it.name.contains("Neecha", ignoreCase = true) ||
                        it.name.contains("Raja", ignoreCase = true)
                }
                val nbText = neechaBhanga.take(3).joinToString(", ") { it.name }
                    .ifBlank { "केन्द्र-त्रिकोण राजयोग एवं नवांश उन्नयन" }
                BphsLiveChartApplication(
                    verdictSanskrit = "राजयोग/नीचभङ्गस्थितिः — $nbText।",
                    verdictHindi = "अध्याय ७ (श्लोक २६–३०) के राजयोग एवं नीचभंग राजयोग सिद्धांत के अनुसार आपकी कुंडली में '$nbText' सक्रिय है, जो संघर्ष के पश्चात् उच्च पद एवं स्थायी प्रतिष्ठा प्रदान करता है।",
                    verdictEnglish = "Per Phaladeepika Ch. 7 (verses 26–30 on Sovereign Raja Yogas & Neecha-Bhanga Raja Yoga), your horoscope activates: $nbText."
                )
            }

            "PD_GRAHA_BHAVA_PHALA" -> {
                val eleventhRasiNum = ((lagna.number + 9) % 12) + 1
                val upachayaPlanets = parsed.grahas.filter {
                    val h = ((it.rasi.number - lagna.number).mod(12)) + 1
                    h in listOf(3, 6, 10, 11)
                }.joinToString(", ") { "${it.name} (H${((it.rasi.number - lagna.number).mod(12)) + 1})" }
                    .ifBlank { "लग्नेश ${lagna.lord}" }
                BphsLiveChartApplication(
                    verdictSanskrit = "उपचयभावस्थाः (३, ६, १०, ११) बलदाः ग्रहाः — $upachayaPlanets।",
                    verdictHindi = "अध्याय ८ (ग्रहभावफल) के अनुसार आपकी कुंडली के उपचय व कर्म/लाभ भावों (३, ६, १०, ११) में स्थित ग्रह: [$upachayaPlanets], जो उत्तरोत्तर प्रगति, साहस और धनागम देते हैं।",
                    verdictEnglish = "Per Phaladeepika Ch. 8 (Graha-Bhava-Phala), planets energizing your Upachaya houses of growth and achievement (Houses 3, 6, 10, 11) are: [$upachayaPlanets]."
                )
            }

            "PD_LAGNA_KALATRA_BHAGYA" -> {
                val ul = shastra.jaiminiPoints.upapadaLagna
                BphsLiveChartApplication(
                    verdictSanskrit = "लग्नम्: ${lagna.sanskritName} • कलत्रकारकः शुक्रः ${venus?.rasi?.sanskritName ?: "—"} राशौ • उपपदम्: ${ul.sanskritName}।",
                    verdictHindi = "अध्याय ९–१२ के अनुसार आपका लग्न ${lagna.sanskritName}, विवाह कारक शुक्र ${venus?.rasi?.sanskritName ?: "—"} राशि में, उपपद लग्न ${ul.sanskritName} में तथा भाग्य/प्रज्ञा कारक गुरु ${jupiter?.rasi?.sanskritName ?: "—"} राशि में स्थित हैं।",
                    verdictEnglish = "Per Phaladeepika Ch. 9–12, your Ascendant is ${lagna.sanskritName}, Kalatra Karaka Venus is in ${venus?.rasi?.sanskritName ?: "—"} (Upapada in ${ul.sanskritName}), and Putra/Bhagya Karaka Jupiter is in ${jupiter?.rasi?.sanskritName ?: "—"}."
                )
            }

            "PD_AYUSHYA_ROGA" -> BphsLiveChartApplication(
                verdictSanskrit = "आयुःकारकः शनिः ${saturn?.rasi?.sanskritName ?: "—"} राशौ • आयुर्वेदनाडी: ${shastra.avakahada.nadi} • तत्त्वम्: ${shastra.avakahada.tatva}।",
                verdictHindi = "अध्याय १३–१४ (आयुष्य एवं रोगचिन्ता) के अनुसार आपकी कुंडली में आयुकारक शनि ${saturn?.rasi?.sanskritName ?: "—"} राशि में हैं तथा आपकी आयुर्वेदिक नाड़ी प्रकृति '${shastra.avakahada.nadi}' (तत्त्व: ${shastra.avakahada.tatva}) है।",
                verdictEnglish = "Per Phaladeepika Ch. 13–14 (Ayushya & Roga-Chinta), Ayushkaraka Saturn is placed in ${saturn?.rasi?.sanskritName ?: "—"} and your constitutional Ayurvedic Nadi is ${shastra.avakahada.nadi} (${shastra.avakahada.tatva} Tatva)."
            )

            "PD_BHAVA_CHINTA" -> {
                val ownSignPlanets = parsed.grahas.filter {
                    it.rasi.lord.equals(it.name, ignoreCase = true)
                }.joinToString(", ") { "${it.name} in ${it.rasi.sanskritName}" }
                    .ifBlank { "लग्नेश ${lagna.lord} एवं गुरु (${jupiter?.rasi?.sanskritName ?: "—"})" }
                BphsLiveChartApplication(
                    verdictSanskrit = "यो यो भावः स्वामिदृष्टो युतो वा — स्वक्षेत्र/शुभपुष्टभावाः: $ownSignPlanets।",
                    verdictHindi = "अध्याय १५.३ के महासूत्र ('यो यो भावः स्वामिदृष्टो युतो वा') के अनुसार आपकी कुंडली में स्वराशि/शुभ-संबंध से पुष्ट प्रमुख ग्रह-भाव: $ownSignPlanets।",
                    verdictEnglish = "Applying Mantreshwara's Golden Rule (Ch. 15.3 — 'yo yo bhāvaḥ svāmidṛṣṭo yuto vā'), houses directly fortified by their own lord or natural benefics in your chart are anchored by: $ownSignPlanets."
                )
            }

            "PD_DASHA_PHALA" -> BphsLiveChartApplication(
                verdictSanskrit = "वर्तमानदशानाथः: ${activeMaha?.lord ?: "—"} • नवांशबलं द्रेक्काणक्रमश्च विचारितः।",
                verdictHindi = "अध्याय १६–१८ (दशाफल) के अनुसार आपकी वर्तमान महादशा के स्वामी '${activeMaha?.lord ?: "—"}' के राशि (D-1) एवं नवांश (D-9) बल के आधार पर इस कालखण्ड के फलों का परिपाक हो रहा है।",
                verdictEnglish = "Per Phaladeepika Ch. 16–18 (Dasha-Phala), your active Mahadasha Lord ${activeMaha?.lord ?: "—"} delivers its results according to its combined D-1 Rasi and D-9 Navamsa dignity."
            )

            "PD_VIMSHOTTARI_BHUKTI" -> BphsLiveChartApplication(
                verdictSanskrit = "महादशा: ${activeMaha?.lord ?: "—"} → अन्तर्दशा (भुक्तिः): ${activeBhukti?.bhuktiLord ?: "—"} (समाप्तिः: ${activeBhukti?.endDate ?: activeMaha?.endDate ?: "—"})।",
                verdictHindi = "अध्याय १९–२१ के अनुसार वर्तमान में '${activeMaha?.lord ?: "—"}' महादशा में '${activeBhukti?.bhuktiLord ?: "—"}' की अन्तर्दशा (${activeBhukti?.endDate ?: activeMaha?.endDate ?: "—"} तक) गतिमान है।",
                verdictEnglish = "Per Phaladeepika Ch. 19–21, you are in the Vimshottari Mahadasha of ${activeMaha?.lord ?: "—"} and Antardasha (Bhukti) of ${activeBhukti?.bhuktiLord ?: "—"} (until ${activeBhukti?.endDate ?: activeMaha?.endDate ?: "—"})."
            )

            "PD_ASHTAKAVARGA_SAV" -> {
                val sav = shastra.ashtakavarga
                val h10 = sav.houseBindus.firstOrNull { it.houseNumber == 10 }?.bindus ?: 30
                val h11 = sav.houseBindus.firstOrNull { it.houseNumber == 11 }?.bindus ?: 32
                val h12 = sav.houseBindus.firstOrNull { it.houseNumber == 12 }?.bindus ?: 25
                BphsLiveChartApplication(
                    verdictSanskrit = "सर्वाष्टकवर्गः (३३७): दशमभावे $h10 बिन्दवः • लाभभावे (११) $h11 बिन्दवः • व्ययभावे (१२) $h12 बिन्दवः।",
                    verdictHindi = "अध्याय २३ (अष्टकवर्ग) के सूत्र के अनुसार आपके दशम (कर्म) भाव में $h10 बिन्दु, एकादश (लाभ) भाव में $h11 बिन्दु तथा द्वादश (व्यय) भाव में $h12 बिन्दु हैं।",
                    verdictEnglish = "Per Phaladeepika Ch. 23 (Ashtakavarga), your 10th house (Career) holds $h10 Bindus, 11th house (Gains) holds $h11 Bindus, and 12th house (Expenses) holds $h12 Bindus across the 337-Bindu matrix."
                )
            }

            "PD_UPAGRAHA_MANDI" -> {
                val btr = SpecialistPhaseOneEngine.computeBtrAnalysis(parsed, 0)
                BphsLiveChartApplication(
                    verdictSanskrit = "उपग्रह-प्राणपदविचारः — प्राणपदः ${btr.pranapadaRasi.sanskritName} राशौ • कुन्दः ${btr.kundaRasi.sanskritName} राशौ।",
                    verdictHindi = "अध्याय २४–२५ (उपग्रह एवं द्रेक्काण) के अनुसार आपकी कुंडली में प्राणपद ${btr.pranapadaRasi.sanskritName} राशि में, कुन्द ${btr.kundaRasi.sanskritName} में तथा षष्ट्यंश (D-60) देवता '${btr.d60ShastiamshaDeity}' हैं।",
                    verdictEnglish = "Per Phaladeepika Ch. 24–25 (Upagrahas & Divisional Signatures), your Pranapada is in ${btr.pranapadaRasi.sanskritName}, Kunda in ${btr.kundaRasi.sanskritName}, and D-60 Shastiamsha deity is ${btr.d60ShastiamshaDeity}."
                )
            }

            else -> {
                val unobstructedBenefics = gochara.planets.filter { it.isBeneficFromMoon && !it.isVedhaObstructed }
                val obstructed = gochara.planets.filter { it.isVedhaObstructed }
                val shubhaList = unobstructedBenefics.joinToString(", ") { "${it.grahaName} (H${it.houseFromMoon})" }
                    .ifBlank { "गुरु/शुक्र शुभ गोचर" }
                val vedhaList = obstructed.joinToString(", ") { "${it.grahaName} (H${it.houseFromMoon})" }
                    .ifBlank { "कोई वेध नहीं (वेध-मुक्त)" }
                BphsLiveChartApplication(
                    verdictSanskrit = "वेधमुक्त-शुभगोचराः: $shubhaList • वेधयुक्ताः: $vedhaList।",
                    verdictHindi = "अध्याय २६ (गोचर एवं वेध नियम) के अनुसार आपकी जन्मराशि (${parsed.panchanga.rasiOfMoon}) से वर्तमान में वेध-मुक्त शुभ गोचर ग्रह: [$shubhaList] तथा वेध-प्रभावित ग्रह: [$vedhaList]।",
                    verdictEnglish = "Applying Mantreshwara's Gochara & Vedha Sutra (Ch. 26) from your ${parsed.panchanga.rasiOfMoon} Moon: unobstructed benefic transits are [$shubhaList], and Vedha-obstructed transits are [$vedhaList]."
                )
            }
        }
    }
}
