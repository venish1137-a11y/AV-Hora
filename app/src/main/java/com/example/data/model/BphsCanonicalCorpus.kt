package com.example.data.model

import com.example.data.local.BphsShlokaEntity

enum class BphsLanguageFilter(
    val id: String,
    val chipLabel: String,
    val subtitle: String
) {
    ALL_TRILINGUAL(
        id = "all",
        chipLabel = "संस्कृत • हिन्दी • English (All 3)",
        subtitle = "Side-by-side Sanskrit Shloka, Hindi Bhavarth & English Exposition"
    ),
    SANSKRIT(
        id = "sa",
        chipLabel = "संस्कृतम् (Sanskrit)",
        subtitle = "Devanagari Moola Shlokas & IAST Transliteration"
    ),
    HINDI(
        id = "hi",
        chipLabel = "हिन्दी (Hindi)",
        subtitle = "सरल हिन्दी अनुवाद, भावार्थ एवं कुंडली सूत्र"
    ),
    ENGLISH(
        id = "en",
        chipLabel = "English",
        subtitle = "Authoritative English Translation & Technical Commentary"
    )
}

enum class BphsDomainFilter(
    val code: String,
    val labelEnglish: String,
    val labelHindi: String,
    val labelSanskrit: String
) {
    ALL("ALL", "All Adhyayas (18)", "सम्पूर्ण अध्याय (१८)", "सर्वाध्यायाः"),
    GRAHA_SWARUPA("GRAHA_SWARUPA", "1. Graha & Avataras", "१. ग्रह एवं अवतार", "ग्रहस्वरूपम्"),
    RASI_BHAVA("RASI_BHAVA", "2. Rasis, Bhavas & Lagnas", "२. राशि, भाव एवं लग्न", "राशिभावलग्नानि"),
    SHODASHAVARGA("SHODASHAVARGA", "3. 16 Divisional Vargas", "३. षोडशवर्ग विवेचन", "षोडशवर्गाः"),
    DRISHTI_ARGALA("DRISHTI_ARGALA", "4. Drishti, Karakas & Padas", "४. दृष्टि, कारक एवं आरूढ़", "दृष्टिकारकपदानि"),
    SHADBALA_AVASTHA("SHADBALA_AVASTHA", "5. Shadbala, SAV & Avasthas", "५. षड्बल, अष्टकवर्ग एवं अवस्था", "षड्बलाष्टकवर्गौ"),
    RAJA_DHANA_YOGA("RAJA_DHANA_YOGA", "6. Raja, Dhana & Nabhasa Yogas", "६. राजयोग एवं धनयोग", "राजधनयोगाः"),
    DASHA_KALACHAKRA("DASHA_KALACHAKRA", "7. Vimshottari & Kalachakra Dasha", "७. विंशोत्तरी एवं कालचक्र दशा", "दशाफलानि"),
    UPAYA_PARIHARA("UPAYA_PARIHARA", "8. Dosha Parihara & Upayas", "८. दोष परिहार एवं शांति उपाय", "दोषशान्तिः");

    val title: String
        get() = "$labelHindi • $labelEnglish"
}

data class BphsLiveChartApplication(
    val verdictSanskrit: String,
    val verdictHindi: String,
    val verdictEnglish: String,
    val badgeLabel: String = verdictSanskrit
) {
    val sanskritApplication: String get() = verdictSanskrit
    val hindiApplication: String get() = verdictHindi
    val englishApplication: String get() = verdictEnglish
}

object BphsCanonicalCorpus {

    fun getSeedVerses(): List<BphsShlokaEntity> = listOf(
        // 1. Adhyaya 1 — Srishti Krama & Descent of Hora Shastra
        BphsShlokaEntity(
            khandaCode = "PURVA_KHANDA",
            chapterNumber = 1,
            verseReference = "Purva Khanda • Adhyaya 1, Shlokas 1–4",
            domainCategory = BphsDomainFilter.GRAHA_SWARUPA.code,
            titleSanskrit = "अथ सृष्टिक्रमवर्णनाध्यायः (अध्याय १)",
            titleHindi = "सृष्टि-क्रम एवं होरा-शास्त्र का अवतरण (अध्याय १)",
            titleEnglish = "Chapter 1: Cosmic Creation & The Descent of Hora Shastra",
            shlokaSanskrit = "ब्रह्माणं शङ्करं सूर्यमभिवाद्येति सादरम् ।\n" +
                "मैत्रेयः परिपप्रच्छ पराशरं मुनीश्वरम् ॥ १ ॥\n" +
                "भगवन् परमेशान होराशास्त्रमनुत्तमम् ।\n" +
                "ब्रूहि मे कृपया विप्र यथा दृष्टं स्वयंभुवा ॥ २ ॥\n" +
                "(Brahmāṇaṃ śaṅkaraṃ sūryam abhivādyeti sādaram |\n" +
                "Maitreyaḥ paripapraccha Parāśaraṃ munīśvaram ||)",
            arthHindi = "महर्षि मैत्रेय ने ब्रह्मा, भगवान शंकर और भगवान सूर्य को सादर प्रणाम करके मुनीश्वर पाराशर से पूछा— हे भगवन्! जिस प्रकार स्वयंभू ब्रह्मा जी ने दिव्य ज्योतिष (होरा शास्त्र) का साक्षात्कार किया है, कृपया मुझ पर अनुग्रह करके उस सर्वोत्तम होरा-शास्त्र का उपदेश कीजिए। महर्षि पाराशर कहते हैं कि यह ज्योतिष वेद का नेत्र (चक्षु) है और भूत, वर्तमान तथा भविष्य के कर्मफल को प्रकाशित करता है।",
            meaningEnglish = "Bowing with reverence to Lord Brahma, Lord Shankara, and Surya (the Sun God), Sage Maitreya humbly inquired of Maharshi Parashara: 'O Venerable Sage, graciously reveal to me the supreme science of Hora Shastra (Vedic Astrology) exactly as it was originally envisioned by Svayambhu Brahma.' Parashara replies that Jyotisha is the supreme eye of the Vedas (Veda-Chakshu), illuminating past, present, and future karmic fruition.",
            chartRuleKey = "LAGNA_SOUL_OVERVIEW"
        ),

        // 2. Adhyaya 2 — Mahavishnu Avataras & the Nine Grahas
        BphsShlokaEntity(
            khandaCode = "PURVA_KHANDA",
            chapterNumber = 2,
            verseReference = "Purva Khanda • Adhyaya 2, Shlokas 3–7",
            domainCategory = BphsDomainFilter.GRAHA_SWARUPA.code,
            titleSanskrit = "अथ महाविष्णोरवतारवर्णनाध्यायः (अध्याय २)",
            titleHindi = "नवग्रह एवं भगवान विष्णु के दशावतार (अध्याय २)",
            titleEnglish = "Chapter 2: Divine Incarnations (Avataras) of the Nine Grahas",
            shlokaSanskrit = "रामः सूर्यो भवेद्विप्र चन्द्रः कृष्णः प्रकीर्तितः ।\n" +
                "नृसिंहो भूमिपुत्रस्तु बुद्धो भूमिसुतः स्मृतः ॥ ५ ॥\n" +
                "वामनो विबुधेड्यस्तु भार्गवो भार्गवः स्मृतः ।\n" +
                "कूर्मो भास्करपुत्रस्तु सैंहिकेयो वराहकः ॥ ६ ॥\n" +
                "केतुर्मीनावतारश्च ये चान्ये तेऽपि खेचराः ।\n" +
                "जीवांशमधिको यत्र स जीवात्मा प्रकीर्तितः ॥ ७ ॥\n" +
                "(Rāmaḥ sūryo bhavedvipra candraḥ kṛṣṇaḥ prakīrtitaḥ |\n" +
                "Nṛsiṃho bhūmiputrastu buddho bhūmisutaḥ smṛtaḥ ||)",
            arthHindi = "हे विप्र (मैत्रेय)! भगवान श्रीराम सूर्य के अवतार हैं, श्रीकृष्ण चन्द्रमा के, भगवान नृसिंह मंगल के, भगवान बुद्ध बुध के, भगवान वामन देवगुरु बृहस्पति के, भगवान परशुराम शुक्र के, कूर्म अवतार शनि के, वराह अवतार राहु के और मत्स्य अवतार केतु के स्वरूप हैं। जिन ग्रहों में परमात्मांश अधिक होता है वे पूर्ण अवतार और जिनमें जीवांश अधिक होता है वे जीवात्मा कहलाते हैं।",
            meaningEnglish = "O Maitreya! From the Nine Grahas incarnated the divine Avataras of Lord Vishnu to establish Dharma: Sri Rama from Surya (Sun), Sri Krishna from Chandra (Moon), Lord Narasimha from Mangala (Mars), Buddha from Budha (Mercury), Vamana from Brihaspati (Jupiter), Parashurama from Shukra (Venus), Kurma from Shani (Saturn), Varaha from Rahu, and Matsya from Ketu. Worshipping the Avatar corresponding to one's Lagna Lord or Atmakaraka elevates the soul.",
            chartRuleKey = "AVATARA_ATMAKARAKA"
        ),

        // 3. Adhyaya 3 — Graha Swarupa, Uchcha-Neecha, Moolatrikona & Maitri
        BphsShlokaEntity(
            khandaCode = "PURVA_KHANDA",
            chapterNumber = 3,
            verseReference = "Purva Khanda • Adhyaya 3, Shlokas 14–55",
            domainCategory = BphsDomainFilter.GRAHA_SWARUPA.code,
            titleSanskrit = "अथ ग्रहस्वरूपवर्णनाध्यायः (अध्याय ३)",
            titleHindi = "नवग्रह स्वरूप, उच्च-नीच, मूलत्रिकोण एवं मैत्री (अध्याय ३)",
            titleEnglish = "Chapter 3: Planetary Natures, Exaltation, Moolatrikona & Relationships",
            shlokaSanskrit = "कालात्मा दिनकृन्मनस्तुहिनगुः सत्त्वं कुजो ज्ञो वचो\n" +
                "जीवो ज्ञानसुखे सितश्च मदनो दुःखं दिनेशात्मजः ।\n" +
                "राजानौ रविशीतगू क्षितिसुतो नेता कुमारो बुधः\n" +
                "सूरिर्दानवपूजितश्च सचिवौ प्रेष्यः सहस्रांशुजः ॥ १४ ॥\n" +
                "अजो वृषभगातौ च कर्कटो मीनाकन्यके ।\n" +
                "तुला मकरकुम्भौ च क्रमेणोच्चाः प्रकीर्तिताः ॥ ४९ ॥",
            arthHindi = "कालपुरुष की आत्मा सूर्य हैं, मन चन्द्रमा हैं, बल/पराक्रम मंगल हैं, वाणी बुध हैं, ज्ञान और सुख बृहस्पति हैं, काम/तेज शुक्र हैं तथा दुःख/वैराग्य शनि हैं। सूर्य और चन्द्रमा राजा हैं, मंगल सेनापति, बुध राजकुमार, गुरु और शुक्र मंत्री तथा शनि सेवक हैं। सूर्य से शनि तक सातों ग्रहों की उच्च राशियाँ क्रमशः मेष, वृषभ, मकर, कन्या, कर्क, मीन और तुला हैं; तथा इससे सप्तम राशियाँ उनकी नीच राशियाँ होती हैं।",
            meaningEnglish = "In the Cosmic Being (Kalapurusha): Sun is the Soul (Atma), Moon is the Mind (Manas), Mars is Courage/Strength (Sattva), Mercury is Speech (Vak), Jupiter is Wisdom & Happiness (Jnana-Sukha), Venus is Desire/Vitality (Madana), and Saturn is Sorrow/Discipline (Dukkha). Sun and Moon are Royalty; Mars is Commander-in-Chief; Mercury is Crown Prince; Jupiter and Venus are Ministers; Saturn is the Servant. Their signs of Exaltation (Uchcha) from Sun to Saturn are Aries (10°), Taurus (3°), Capricorn (28°), Virgo (15°), Cancer (5°), Pisces (27°), and Libra (20°); the 7th sign from each is Debilitation (Neecha).",
            chartRuleKey = "GRAHA_DIGNITY_SUMMARY"
        ),

        // 4. Adhyaya 4 — Rasi Swarupa (The Twelve Zodiac Signs)
        BphsShlokaEntity(
            khandaCode = "PURVA_KHANDA",
            chapterNumber = 4,
            verseReference = "Purva Khanda • Adhyaya 4, Shlokas 3–18",
            domainCategory = BphsDomainFilter.RASI_BHAVA.code,
            titleSanskrit = "अथ राशिस्वरूपवर्णनाध्यायः (अध्याय ४)",
            titleHindi = "द्वादश राशि स्वरूप, चर-स्थिर-द्विस्वभाव एवं तत्त्व (अध्याय ४)",
            titleEnglish = "Chapter 4: Nature of the Twelve Rasis, Modalities & Elements",
            shlokaSanskrit = "मेषो वृषोथ मिथुनः कर्कटः सिंहकन्यके ।\n" +
                "तुलाश्च वृश्चिको धन्वी मकरः कुम्भमीनकौ ॥ ४ ॥\n" +
                "चरः स्थिरो द्विदेहश्च मेषाद्याः क्रमशो मताः ।\n" +
                "क्रूरः सौम्यश्च पुरुषो वनिता च क्रमेण वै ॥ ५ ॥\n" +
                "पित्तं वातस्त्रिधातुश्च श्लेष्मा प्रकृतयः स्मृताः ।\n" +
                "भौमः शुक्रो बुधश्चन्द्रः सूर्यो ज्ञः सितभूमिजौ ।\n" +
                "गुरुः सौरिस्तथा सौरिर्गुरुश्च राशినायकाः ॥ ६ ॥",
            arthHindi = "मेष, वृषभ, मिथुन, कर्क, सिंह, कन्या, तुला, वृश्चिक, धनु, मकर, कुम्भ और मीन— ये बारह राशियाँ हैं। मेष आदि क्रम से चर (Movable), स्थिर (Fixed) और द्विस्वभाव (Dual) होती हैं; तथा क्रम से क्रूर/सौम्य (विषम/सम) और पुरुष/स्त्री संज्ञक होती हैं। इनके स्वामी क्रमशः मंगल, शुक्र, बुध, चन्द्र, सूर्य, बुध, शुक्र, मंगल, गुरु, शनि, शनि और गुरु हैं।",
            meaningEnglish = "The twelve Rasis are Mesha (Aries) through Meena (Pisces). In repeating triads from Aries, they are Chara (Movable: 1,4,7,10), Sthira (Fixed: 2,5,8,11), and Dwiswabhava (Dual: 3,6,9,12). Odd signs are masculine/dynamic (Krura/Oja); even signs are feminine/receptive (Saumya/Yugma). Their planetary rulers in sequence are Mars, Venus, Mercury, Moon, Sun, Mercury, Venus, Mars, Jupiter, Saturn, Saturn, and Jupiter.",
            chartRuleKey = "RASI_MODALITY_LORDS"
        ),

        // 5. Adhyaya 5 — Special Lagnas (Bhava, Hora, Ghati, Varnada & Pranapada)
        BphsShlokaEntity(
            khandaCode = "PURVA_KHANDA",
            chapterNumber = 5,
            verseReference = "Purva Khanda • Adhyaya 5, Shlokas 1–28",
            domainCategory = BphsDomainFilter.RASI_BHAVA.code,
            titleSanskrit = "अथ विशेषलग्नाध्यायो नाम पञ्चमोऽध्यायः (अध्याय ५)",
            titleHindi = "विशेष लग्न साधन: होरा लग्न, घटी लग्न एवं प्राणपद लग्न (अध्याय ५)",
            titleEnglish = "Chapter 5: Special Ascendants — Hora Lagna, Ghati Lagna & Pranapada",
            shlokaSanskrit = "सूर्योदयादिजन्मन्तं कालं कृत्वा पलात्मकम् ।\n" +
                "तष्टं चतुर्दशाप्तं च प्राणपदं स्फुटं भवेत् ॥ १८ ॥\n" +
                "प्राणपदात् त्रिकोणे वा केन्द्रे तिष्ठति चेद्ग्रहः ।\n" +
                "जन्मकालो विशुद्धः स्यान्मानुषो जायते ध्रुवम् ॥ २२ ॥",
            arthHindi = "सूर्योदय से जन्म-समय तक के इष्टकाल से होरा लग्न (सम्पदा हेतु), घटी लग्न (सत्ता व पद हेतु) तथा प्राणपद लग्न (जन्म-समय शुद्धि एवं प्राण-तत्त्व हेतु) की गणना की जाती है। जब जन्म लग्न या चन्द्रमा प्राणपद लग्न से त्रिकोण या सम्बन्ध में होते हैं, तब जन्म-समय पूर्णतः शुद्ध एवं मानव-जन्म सिद्ध होता है।",
            meaningEnglish = "From Sunrise to the exact moment of birth (Ishta-Kala), Maharshi Parashara prescribes computing Hora Lagna (for wealth/sustenance), Ghati Lagna (for power/authority), and Pranapada Lagna (for birth time rectification and vital breath alignment). When the natal Ascendant or Moon aligns in trine or direct relationship with Pranapada Lagna, the recorded birth time is verified as pure and accurate.",
            chartRuleKey = "SPECIAL_LAGNAS_BTR"
        ),

        // 6. Adhyaya 6 & 7 — Shodashavarga (The 16 Divisional Charts & Vimsopaka Bala)
        BphsShlokaEntity(
            khandaCode = "PURVA_KHANDA",
            chapterNumber = 6,
            verseReference = "Purva Khanda • Adhyayas 6–7, Shlokas 1–42",
            domainCategory = BphsDomainFilter.SHODASHAVARGA.code,
            titleSanskrit = "अथ षोडशवर्गसाधनं वर्गविवेचनाध्यायश्च (अध्याय ६–७)",
            titleHindi = "षोडशवर्ग साधन एवं वर्ग-विवेचन (D-1 से D-60 तक १६ वर्ग)",
            titleEnglish = "Chapters 6–7: The 16 Divisional Charts (Shodashavarga) & Their Domains",
            shlokaSanskrit = "क्षेत्रं होरा च द्रेष्काणस्तुर्यांशः सप्तमांशकः ।\n" +
                "नवांशो दशमांशश्च द्वादशांशः कलांशकः ॥ २ ॥\n" +
                "विंशांशः सिद्धभांशौ च त्रिंशांशः खवेदांशकः ।\n" +
                "अक्षवेदांशकश्चैव षष्ट्यंशश्च ततः परम् ॥ ३ ॥\n" +
                "मूर्तिं क्षेत्रे धने होरां द्रेष्काणे भ्रातृजं सुखम् ।\n" +
                "नवांशे कलत्रं ज्ञेयं दशमांशे महत्फलम् ।\n" +
                "षष्ट्यंशेऽखिलमीक्षेत इति पराशरोऽब्रवीत् ॥",
            arthHindi = "महर्षि पाराशर सोलह वर्गों (षोडशवर्ग) का विधान करते हैं— १. राशि (D-1: देह/समग्र जीवन), २. होरा (D-2: धन-सम्पदा), ३. द्रेष्काण (D-3: भाई-बहन व पराक्रम), ४. चतुर्थांश (D-4: भाग्य व भूमि), ५. सप्तमांश (D-7: संतान), ६. नवांश (D-9: जीवनसाथी, धर्म व ग्रहों का वास्तविक बल), ७. दशमांश (D-10: कर्म, राज्य व यश), ८. द्वादशांश (D-12: माता-पिता), ९. षोडशांश (D-16: वाहन व सुख), १०. विंशांश (D-20: उपासना व भक्ति), ११. चतुर्विंशांश (D-24: विद्या व ज्ञान), १२. भांश (D-27: बलाबल), १३. त्रिंशांश (D-30: अरिष्ट व दोष), १४. खवेदांश (D-40: शुभ-अशुभ), १५. अक्षवेदांश (D-45: चरित्र) तथा १६. षष्ट्यंश (D-60: पूर्वजन्म कर्म व सूक्ष्म फल)।",
            meaningEnglish = "Maharshi Parashara establishes the 16 Divisional Charts (Shodashavarga): D-1 Rasi (Physical body & root chart), D-2 Hora (Wealth), D-3 Drekkana (Siblings & courage), D-4 Chaturthamsa (Fortune & property), D-7 Saptamsa (Progeny), D-9 Navamsa (Spouse, Dharma & inner fruit of planets), D-10 Dasamsa (Career, status & great achievements), D-12 Dwadasamsa (Parents/Lineage), D-16 Shodasamsa (Conveyances & comforts), D-20 Vimsamsa (Spiritual sadhana), D-24 Chaturvimsamsa (Higher learning), D-27 Bhamsa (Inherent strength), D-30 Trimsamsa (Evils/afflictions), D-40 Khavedamsa, D-45 Akshavedamsa, and D-60 Shastiamsha (Past-life karma & ultimate root synthesis).",
            chartRuleKey = "SHODASHAVARGA_D9_D10"
        ),

        // 7. Adhyaya 8 & 9 — Graha & Rasi Drishti (Planetary & Sign Aspects)
        BphsShlokaEntity(
            khandaCode = "PURVA_KHANDA",
            chapterNumber = 8,
            verseReference = "Purva Khanda • Adhyayas 8–9, Shlokas 1–16",
            domainCategory = BphsDomainFilter.DRISHTI_ARGALA.code,
            titleSanskrit = "अथ दृष्टिप्रकरणाध्यायः (राशिदृष्टिः ग्रहदृष्टिश्च • अध्याय ८–९)",
            titleHindi = "राशि-दृष्टि एवं ग्रह-दृष्टि (विशेष दृष्टियाँ: शनि, गुरु, मंगल)",
            titleEnglish = "Chapters 8–9: Sign Aspects (Rasi Drishti) & Planetary Aspects (Graha Drishti)",
            shlokaSanskrit = "चरराशिः स्थिरान् सर्वान् पश्यति पार्श्ववर्जितान् ।\n" +
                "स्थिरराशिः चरांश्चैव द्वंद्वं द्वंद्वं प्रपश्यति ॥ २ ॥\n" +
                "त्रिदशत्रिकोणचतुरस्रसप्तमानि विशेषतः ।\n" +
                "पश्यन्ति क्रमशः सौरिजीवभौमाः परे तथा ॥ ५ ॥",
            arthHindi = "राशि-दृष्टि नियम: सभी चर राशियाँ अपने समीपस्थ (पार्श्व) स्थिर राशि को छोड़कर शेष तीनों स्थिर राशियों को देखती हैं; स्थिर राशियाँ समीपस्थ चर राशि को छोड़कर शेष चर राशियों को देखती हैं; और द्विस्वभाव राशियाँ परस्पर एक-दूसरे को देखती हैं। ग्रह-दृष्टि नियम: सभी ग्रह अपने स्थान से सप्तम भाव को पूर्ण दृष्टि से देखते हैं; किन्तु शनि ३ और १० भाव को, बृहस्पति ५ और ९ भाव को, तथा मंगल ४ और ८ भाव को विशेष पूर्ण दृष्टि से देखते हैं।",
            meaningEnglish = "Rasi Drishti (Sign Aspects): Every Movable (Chara) sign aspects all Fixed (Sthira) signs except the adjacent one; every Fixed sign aspects all Movable signs except the adjacent one; and all Dual (Dwiswabhava) signs aspect each other. Graha Drishti (Planetary Aspects): All planets cast a full aspect on the 7th house from themselves, while Saturn has special full aspects on the 3rd and 10th houses, Jupiter on the 5th and 9th houses, and Mars on the 4th and 8th houses.",
            chartRuleKey = "DRISHTI_SPECIAL_ASPECTS"
        ),

        // 8. Adhyaya 11–23 — Dwadasha Bhava Phala (The Twelve Houses & Their Significations)
        BphsShlokaEntity(
            khandaCode = "PURVA_KHANDA",
            chapterNumber = 11,
            verseReference = "Purva Khanda • Adhyayas 11–23 (Bhava विचार)",
            domainCategory = BphsDomainFilter.RASI_BHAVA.code,
            titleSanskrit = "अथ द्वादशभावविचाराध्यायः (तनु-धन-सहज-सुख-पुत्र-रिपु-जाया-मृत्यु-धर्म-कर्म-लाभ-व्ययाः)",
            titleHindi = "द्वादश भाव विचार एवं भाव-फल (१ से १२ भावों का सम्पूर्ण सिद्धान्त)",
            titleEnglish = "Chapters 11–23: Judgment of the Twelve Bhavas (Houses 1 to 12)",
            shlokaSanskrit = "तनुर्धनं च सहजं सुहृत्पुत्रश्च शत्रवः ।\n" +
                "कलत्रं मरणं धर्मः कर्म चायो व्ययस्तथा ॥ १ ॥\n" +
                "यद्भावेशो बली नित्यं केन्द्रकोणगतो भवेत् ।\n" +
                "शुभैर्दृष्टो युतो वापि तद्भावशुभमादिशेत् ॥ ५ ॥",
            arthHindi = "प्रथम से द्वादश भावों के नाम क्रमशः तनु (१-शरीर/व्यक्तित्व), धन (२-कुटुम्ब/कोष/वाणी), सहज (३-पराक्रम/अनुज), सुख (४-माता/भूमि/वाहन), सुत (५-बुद्धि/संतान/पूर्वपुण्य), रिपु (६-रोग/ऋण/शत्रु), जाया (७-विवाह/साझेदारी), मृत्यु (८-आयु/गुप्तज्ञान/रन्ध्र), धर्म (९-भाग्य/गुरु/तप), कर्म (१०-राज्य/आजीविका/यश), आय (११-लाभ/ऐश्वर्य) और व्यय (१२-मोक्ष/व्यय/विदेश) हैं। जिस भाव का स्वामी बलवान होकर केन्द्र (१,४,७,१०) या त्रिकोण (१,५,९) में शुभ ग्रहों से युक्त या दृष्ट हो, उस भाव की पूर्ण वृद्धि होती है।",
            meaningEnglish = "The 12 Bhavas from Lagna are: 1st Tanu (Self/vitality), 2nd Dhana (Wealth/family/speech), 3rd Sahaja (Courage/siblings), 4th Sukha (Mother/home/happiness), 5th Putra (Intellect/progeny/Poorvapunya), 6th Ari (Health/debts/service), 7th Yuvati (Spouse/partnerships), 8th Randhra (Longevity/occult/transformation), 9th Dharma (Fortune/preceptor/grace), 10th Karma (Career/authority/fame), 11th Labha (Gains/fulfillment), and 12th Vyaya (Expenditure/foreign lands/Moksha). Whenever a Bhava and its Lord are placed in Kendra (1,4,7,10) or Trikona (1,5,9) with benefic aspect or conjunction, that life domain flourishes.",
            chartRuleKey = "DWADASHA_BHAVA_KENDRA_TRIKONA"
        ),

        // 9. Adhyaya 27 — Shadbala (Six-Fold Planetary Strength) & Bhava Bala
        BphsShlokaEntity(
            khandaCode = "PURVA_KHANDA",
            chapterNumber = 27,
            verseReference = "Purva Khanda • Adhyaya 27, Shlokas 1–36",
            domainCategory = BphsDomainFilter.SHADBALA_AVASTHA.code,
            titleSanskrit = "अथ षड्बलाध्यायो नाम सप्तविंशोऽध्यायः (अध्याय २७)",
            titleHindi = "षड्बल एवं भावबल निरूपण (स्थान, दिग्, काल, चेष्टा, नैसर्गिक व दृग्बल)",
            titleEnglish = "Chapter 27: Shadbala (Six-Fold Planetary Strength) & Ishta/Kashta Phala",
            shlokaSanskrit = "स्थानं दिग्वलनं कालं चेष्टा नैसर्गिकं तथा ।\n" +
                "दृग्बलं चेति षड्भेदा बलस्य परिकीर्तिताः ॥ १ ॥\n" +
                "लग्ने ज्ञजीवौ बलिनौ कुर्यातां दशमे रविः ।\n" +
                "सौरिः सप्तमराशिस्थः सितांशी तु चतुर्थके ॥ ११ ॥",
            arthHindi = "ग्रहों के बल के छह भेद कहे गए हैं— १. स्थानबल (उच्च, स्वग्रही, सप्तवर्गज आदि), २. दिग्बल (दिशा बल), ३. कालबल (नतोन्नत, पक्ष, त्रिभाग, होरा आदि), ४. चेष्टाबल (वक्री/रश्मि गति), ५. नैसर्गिक बल और ६. दृग्बल (शुभ दृष्टि)। दिग्बल का नियम: बुध और बृहस्पति प्रथम भाव (पूर्व) में, सूर्य और मंगल दशम भाव (दक्षिण) में, शनि सप्तम भाव (पश्चिम) में, तथा चन्द्रमा और शुक्र चतुर्थ भाव (उत्तर) में पूर्ण दिग्बली होते हैं।",
            meaningEnglish = "Planetary strength consists of six sources (Shadbala): 1. Sthana Bala (Positional strength including Uchcha & Sapta-Vargaja), 2. Dig Bala (Directional strength), 3. Kala Bala (Temporal strength), 4. Cheshta Bala (Motional/Retrograde strength), 5. Naisargika Bala (Natural luminosity), and 6. Drik Bala (Aspectual strength). For Dig Bala: Mercury and Jupiter gain maximum directional power in the 1st House (East), Sun and Mars in the 10th House (South), Saturn in the 7th House (West), and Moon and Venus in the 4th House (North).",
            chartRuleKey = "SHADBALA_DIGBALA_LEADER"
        ),

        // 10. Adhyaya 29 & 30 — Bhava Padas (Arudha Lagna & Upapada Lagna)
        BphsShlokaEntity(
            khandaCode = "PURVA_KHANDA",
            chapterNumber = 29,
            verseReference = "Purva Khanda • Adhyayas 29–30, Shlokas 1–35",
            domainCategory = BphsDomainFilter.DRISHTI_ARGALA.code,
            titleSanskrit = "अथ भावपदाध्यायोपपदाध्यायौ (आरूढलग्नम् उपपदं च • अध्याय २९–३०)",
            titleHindi = "आरूढ़ लग्न (पद्) एवं उपपद लग्न साधन तथा फल (अध्याय २९–३०)",
            titleEnglish = "Chapters 29–30: Arudha Padas (AL) & Upapada Lagna (UL) for Status & Marriage",
            shlokaSanskrit = "लग्नाद् यावतिथे राशौ तिष्ठेल्लग्नपतिर्द्विज ।\n" +
                "तस्मात्तावतिथे राशौ लग्नस्य पदमुच्यते ॥ १ ॥\n" +
                "स्वस्थानं सप्तमं नैव पदं भवति कर्हिचित् ।\n" +
                "तदा तुर्यं दशमं वा पदं ग्राह्यं विचक्षणैः ॥ २ ॥\n" +
                "व्ययपदादुपपदं चिन्त्यं दारादिसौख्यदम् ॥",
            arthHindi = "हे द्विज! लग्न से जितनी दूर लग्नेश स्थित हो, लग्नेश से उतनी ही आगे की राशि को 'आरूढ़ लग्न' (लग्नपद - AL) कहते हैं। अपवाद (स्वस्थे दारगते वा): यदि लग्नेश लग्न में या सप्तम में हो, तो उससे दशम (या चतुर्थ) राशि आरूढ़ पद बनती है। इसी प्रकार द्वादश भाव के आरूढ़ को 'उपपद लग्न' (UL) कहते हैं, जिससे जीवनसाथी, विवाह की स्थिरता और पारिवारिक सुख का सूक्ष्म विचार किया जाता है।",
            meaningEnglish = "Count as many signs from the Bhava Lord as the Bhava Lord is situated from its Bhava; the resulting sign is the Arudha Pada (Maya/manifested perception). Exception (Swasthe Daragate): If the Lord is in the 1st or 7th from the house, the 10th sign from that position becomes the Pada. Arudha Lagna (AL) reveals worldly image, wealth, and status; Upapada Lagna (UL, the Arudha of the 12th house) reveals the spouse's lineage, marriage longevity, and conjugal harmony.",
            chartRuleKey = "ARUDHA_UPAPADA_ANALYSIS"
        ),

        // 11. Adhyaya 31 — Argala & Virodhargala (Planetary Intervention)
        BphsShlokaEntity(
            khandaCode = "PURVA_KHANDA",
            chapterNumber = 31,
            verseReference = "Purva Khanda • Adhyaya 31, Shlokas 1–16",
            domainCategory = BphsDomainFilter.DRISHTI_ARGALA.code,
            titleSanskrit = "अथार्गलाध्यायो नामैकत्रिंशोऽध्यायः (अध्याय ३१)",
            titleHindi = "अर्गला एवं विरोधार्गला विचार (भाव-हस्तक्षेप सिद्धान्त • अध्याय ३१)",
            titleEnglish = "Chapter 31: Argala (Planetary Intervention) & Virodhargala (Obstruction)",
            shlokaSanskrit = "चतुर्थे च द्वितीये च लाभे चार्गलसंज्ञिताः ।\n" +
                "तद्विरोधार्गला ज्ञेया दशमद्वादशत्रिगाः ॥ २ ॥\n" +
                "पञ्चमस्थो भवेत्केण्टको नवमस्थो निवारकः ॥ ४ ॥",
            arthHindi = "किसी भी भाव या ग्रह से द्वितीय (२), चतुर्थ (४) और एकादश (११) स्थान में स्थित ग्रह 'प्रधान अर्गला' (निर्णायक हस्तक्षेप) उत्पन्न करते हैं, तथा पंचम (५) स्थान में स्थित ग्रह 'शुभ उप-अर्गला' बनाते हैं। इनके क्रमशः द्वादश (१२), दशम (१०), तृतीय (३) और नवम (९) भाव में स्थित ग्रह 'विरोधार्गला' (बाधा निवारण) करते हैं। शुभ ग्रहों की निर्बाध अर्गला भाव को अत्यंत बलवान बनाती है।",
            meaningEnglish = "From any house or planet, planets in the 2nd, 4th, and 11th houses cause Primary Argala (decisive intervention), while planets in the 5th house cause Secondary Argala. Planets in the 12th, 10th, 3rd, and 9th houses respectively cause Virodhargala (obstruction to the Argala). Unobstructed Shubha Argala (by benefics) on the Lagna or Arudha Lagna guarantees rise and protection.",
            chartRuleKey = "ARGALA_INTERVENTION"
        ),

        // 12. Adhyaya 32 & 33 — Jaimini Chara Karakas & Karakamsa Phala
        BphsShlokaEntity(
            khandaCode = "PURVA_KHANDA",
            chapterNumber = 32,
            verseReference = "Purva Khanda • Adhyayas 32–33, Shlokas 1–30",
            domainCategory = BphsDomainFilter.DRISHTI_ARGALA.code,
            titleSanskrit = "अथ कारकाध्यायो कारकांशाध्यायश्च (आत्मकारकादि सप्तकारकाः • अध्याय ३२–३३)",
            titleHindi = "आत्मकारकादि सप्त चर-कारक एवं कारकांश लग्न फल (अध्याय ३२–३३)",
            titleEnglish = "Chapters 32–33: The Seven Chara Karakas (Atmakaraka to Darakaraka) & Karakamsa",
            shlokaSanskrit = "सूर्यादिमन्दपर्यन्तं भुक्तभाग्याधिको ग्रहः ।\n" +
                "आत्मकारकसंज्ञोऽसौ सर्वेषां प्रवरो मतः ॥ १ ॥\n" +
                "आत्माख्यो बाधते नित्यं बन्धमोक्षस्य कारणम् ।\n" +
                "नवांशे यत्र तिष्ठेत् स कारकांशः प्रकीर्तितः ॥ १२ ॥",
            arthHindi = "सूर्य से शनि तक सात ग्रहों (अथवा राहु सहित अष्ट कारकों) में जिस ग्रह के राशि-गत अंश (डिग्री) सर्वाधिक होते हैं, वह 'आत्मकारक' (AK) कहलाता है और कुंडली का सर्वोच्च सम्राट होता है। आत्मकारक ही आत्मा के बन्धन और मोक्ष का कारण है। घटते अंशों के क्रम में अमात्यकारक (AmK - कर्म/मंत्री), भ्रातृकारक (BK), मातृकारक (MK), पुत्रकारक (PK), ज्ञातिकारक (GK) और सबसे कम अंश वाला ग्रह दाराकारक (DK - जीवनसाथी) होता है। नवांश कुंडली (D-9) में आत्मकारक जिस राशि में बैठता है उसे 'कारकांश लग्न' कहते हैं।",
            meaningEnglish = "Among the planets from Sun to Saturn, the planet holding the highest degree within its sign is the Atmakaraka (AK — Significator of the Soul), the supreme king of the horoscope and the indicator of spiritual bondage and liberation (Moksha). In descending degree order follow Amatyakaraka (AmK — Career), Bhratrukaraka (BK), Matrukaraka (MK), Putrakaraka (PK), Gnatikaraka (GK), and Darakaraka (DK — Spouse). The sign occupied by the Atmakaraka in the D-9 Navamsa is called Karakamsa.",
            chartRuleKey = "CHARA_KARAKAS_KARAKAMSA"
        ),

        // 13. Adhyaya 34–36 — Yoga Karakas, Pancha Mahapurusha & Nabhasa Yogas
        BphsShlokaEntity(
            khandaCode = "PURVA_KHANDA",
            chapterNumber = 34,
            verseReference = "Purva Khanda • Adhyayas 34–36 & 75",
            domainCategory = BphsDomainFilter.RAJA_DHANA_YOGA.code,
            titleSanskrit = "अथ राजयोगकारकाध्यायः पञ्चमहापुरुषयोगाश्च (अध्याय ३४–३६)",
            titleHindi = "लग्नानुसार योगकारक ग्रह एवं पंचमहापुरुष राजयोग (रुचक, भद्र, हंस, मालव्य, शश)",
            titleEnglish = "Chapters 34–36: Lagna Yogakarakas & The Five Mahapurusha Yogas",
            shlokaSanskrit = "सर्वे त्रिकोणनेतारो ग्रहाः शुभफलप्रदाः ।\n" +
                "केन्द्रत्रिकोणपतयः संबन्धाद् राजयोगदाः ॥ १२ ॥\n" +
                "स्वोच्चस्वक्षेत्रगे भौमे केन्द्रे रुचक उच्यते ।\n" +
                "भद्रो बुधे गुरौ हंसो मालव्यो भार्गवे तथा ।\n" +
                "शनौ शश इति प्रोक्ताः पञ्चैते नृपवन्दिताः ॥",
            arthHindi = "महर्षि पाराशर का सर्वोच्च राजयोग सूत्र: त्रिकोण (१, ५, ९ — लक्ष्मी स्थान) के स्वामी सदा शुभ फल देते हैं। जब केन्द्र (१, ४, ७, १० — विष्णु स्थान) और त्रिकोण (५, ९) के स्वामियों में युति, दृष्टि या राशि-परिवर्तन सम्बन्ध बनता है, अथवा एक ही ग्रह केन्द्र और त्रिकोण दोनों का स्वामी हो (योगकारक), तो 'धर्म-कर्माधिपति राजयोग' बनता है। साथ ही मंगल, बुध, गुरु, शुक्र और शनि जब अपनी उच्च या मूलत्रिकोण/स्वराशि में होकर लग्न से केन्द्र में बैठते हैं, तो क्रमशः रुचक, भद्र, हंस, मालव्य और शश नामक 'पंचमहापुरुष योग' बनाते हैं।",
            meaningEnglish = "Parashara's Supreme Raja Yoga Sutra: Lords of the Trikonas (1, 5, 9 — Houses of Lakshmi/Grace) are universally auspicious. When Lords of Kendras (1, 4, 7, 10 — Houses of Vishnu) and Trikonas conjoin, aspect, or exchange signs (Parivartana), or when a single planet rules both a Kendra and a Trikona (Yogakaraka), powerful Raja Yogas arise. Furthermore, Mars, Mercury, Jupiter, Venus, and Saturn in their own or exaltation sign in a Kendra form Ruchaka, Bhadra, Hamsa, Malavya, and Shasha Mahapurusha Yogas.",
            chartRuleKey = "RAJA_MAHAPURUSHA_YOGAS"
        ),

        // 14. Adhyaya 41 — Dhana Yogas (Combinations for Wealth & Prosperity)
        BphsShlokaEntity(
            khandaCode = "PURVA_KHANDA",
            chapterNumber = 41,
            verseReference = "Purva Khanda • Adhyaya 41, Shlokas 1–28",
            domainCategory = BphsDomainFilter.RAJA_DHANA_YOGA.code,
            titleSanskrit = "अथ धनयोगाध्यायो नामैकचत्वारिंशोऽध्यायः (अध्याय ४१)",
            titleHindi = "धनयोग एवं लक्ष्मी-प्राप्ति के शास्त्रीय योग (अध्याय ४१)",
            titleEnglish = "Chapter 41: Dhana Yogas — Classical Combinations for Wealth & Abundance",
            shlokaSanskrit = "पञ्चमे भवनं लक्ष्म्यास्तत्पतिर्धननायकः ।\n" +
                "लाभेशेन युतो दृष्टो धनेशश्च महाधनी ॥ २ ॥\n" +
                "लग्नेशश्च धनेशश्च लाभेशः पञ्चमेश्वरः ।\n" +
                "नवमेशश्च संबद्धाः कुर्वन्ति धनिनं नरम् ॥ ५ ॥",
            arthHindi = "पंचम और नवम भाव लक्ष्मी के स्थान हैं तथा द्वितीय (धन) और एकादश (लाभ) भाव कोष व आय के स्थान हैं। जब लग्नेश (१), धनेश (२), पंचमेश (५), भाग्येश (९) और लाभेश (११) में परस्पर युति, दृष्टि या परिवर्तन सम्बन्ध होता है, अथवा इंदु लग्न में शुभ ग्रह स्थित होते हैं, तो जातक विपुल लक्ष्मी व ऐश्वर्य से सम्पन्न महाधनी होता है।",
            meaningEnglish = "The 5th and 9th houses are the seats of Goddess Lakshmi, while the 2nd (accumulated treasury) and 11th (gains and income) govern material abundance. When the Lords of the 1st, 2nd, 5th, 9th, and 11th houses form mutual conjunctions, aspects, or exchanges, or when benefics fortify the Indu Lagna, the native attains exceptional wealth and financial sovereignty.",
            chartRuleKey = "DHANA_INDU_YOGAS"
        ),

        // 15. Adhyaya 45 — Graha Avasthas (Planetary States of Consciousness & Activity)
        BphsShlokaEntity(
            khandaCode = "PURVA_KHANDA",
            chapterNumber = 45,
            verseReference = "Purva Khanda • Adhyaya 45, Shlokas 1–40",
            domainCategory = BphsDomainFilter.SHADBALA_AVASTHA.code,
            titleSanskrit = "अथ ग्रहावस्थाध्यायो नाम पञ्चचत्वारिंशोऽध्यायः (अध्याय ४५)",
            titleHindi = "ग्रहावस्था निरूपण: बाल-कुमार-युवा-वृद्ध-मृत एवं दीप्तादि अवस्थाएँ (अध्याय ४५)",
            titleEnglish = "Chapter 45: Graha Avasthas — Baladi, Jagradadi & Deeptadi States",
            shlokaSanskrit = "बालः कुमारो युवती वृद्धो मृत इति क्रमात् ।\n" +
                "विषमेषु ग्रहा ज्ञेयाः समराशिषु वैपरीत्यतः ॥ २ ॥\n" +
                "दीप्तः स्वस्थः प्रमुदितः शान्तो दीनो विकलस्तथा ।\n" +
                "लज्जाभियादिभेदेन ग्रहावस्था अनेकधा ॥ १० ॥",
            arthHindi = "प्रत्येक राशि के ३० अंशों को ६-६ अंशों के पाँच भागों में बाँटने पर विषम राशियों में क्रमशः बाल (०°-६°), कुमार (६°-१२°), युवा (१२°-१८°), वृद्ध (१८°-२४°) और मृत (२४°-३०°) अवस्था होती है; तथा सम राशियों में इसका उल्टा क्रम होता है। युवा अवस्था में ग्रह पूर्ण फल देता है। इसी प्रकार उच्च राशि में ग्रह 'दीप्त', स्वराशि में 'स्वस्थ', मित्र राशि में 'प्रमुदित' और शुभ वर्गों में 'जाग्रत' अवस्था में होकर श्रेष्ठ फल देता है।",
            meaningEnglish = "Dividing the 30° of a sign into five 6° segments produces the Baladi Avasthas: in odd signs, 0°–6° is Bala (Infant), 6°–12° Kumara (Adolescent), 12°–18° Yuva (Prime/Full 100% power), 18°–24° Vriddha (Old), and 24°–30° Mrita (Dormant); in even signs the order reverses. Furthermore, an exalted planet is Deepta (Blazing), in own sign Swastha (Confident), and in a friend's sign Pramudita (Delighted).",
            chartRuleKey = "GRAHA_AVASTHAS_YUVA"
        ),

        // 16. Adhyaya 46–64 — Dashas: Vimshottari, Ashtottari & Kalachakra Dasha
        BphsShlokaEntity(
            khandaCode = "UTTARA_KHANDA",
            chapterNumber = 46,
            verseReference = "Uttara Khanda • Adhyayas 46–64 (दशाफलानि)",
            domainCategory = BphsDomainFilter.DASHA_KALACHAKRA.code,
            titleSanskrit = "अथ दशाध्यायाः (विंशोत्तरी-अष्टोत्तरी-कालचक्रदशाफलानि • अध्याय ४६–६४)",
            titleHindi = "महादशा-अन्तर्दशा-प्रत्यन्तर्दशा-सूक्ष्म दशा एवं कालचक्र दशा (अध्याय ४६–६४)",
            titleEnglish = "Chapters 46–64: Vimshottari (120-Yr), Ashtottari & Kalachakra Dashas",
            shlokaSanskrit = "कलौ विंशोत्तरी योज्या मुख्यया परया द्विजाः ।\n" +
                "कृतिकादिषु नक्षत्रे सूर्यादीनां दशाः क्रमात् ॥ १२ ॥\n" +
                "कालचक्रदशां वक्ष्ये साक्षादीश्वरभाषिताम् ।\n" +
                "देहो जीव इति द्वौ स्तः सव्यापसव्यभेदतः ॥ ४५ ॥",
            arthHindi = "महर्षि पाराशर कहते हैं कि कलियुग में मनुष्यों की परम आयु १२० वर्ष मानकर 'विंशोत्तरी दशा' को ही सर्वश्रेष्ठ एवं सार्वभौम दशा माना गया है। जन्म के समय चन्द्रमा जिस नक्षत्र में होता है, उसके स्वामी से महादशा आरम्भ होती है और उसके भीतर अन्तर्दशा (भुक्ति), प्रत्यन्तर्दशा, सूक्ष्म दशा एवं प्राण दशा घटित होती है। इसके अतिरिक्त चंद्र नवांश पाद पर आधारित 'कालचक्र दशा' (देह व जीव राशि तथा मण्डूकादि गति) को साक्षात् ईश्वर-भाषित परमोत्कृष्ट दशा कहा गया है।",
            meaningEnglish = "Maharshi Parashara declares that in Kali Yuga, the 120-year Vimshottari Dasha is the supreme universal timing system for all horoscopes. Initiated from the ruler of the Moon's birth Nakshatra, it unfolds across 5 nested tiers: Mahadasha, Antardasha (Bhukti), Pratyantardasha, Sookshma, and Prana Dasha. Alongside it, Parashara extols the Savya/Apasavya Kalachakra Dasha (with Deha and Jeeva Rasis and Gati jumps) as the direct revelation of the Supreme Lord.",
            chartRuleKey = "VIMSHOTTARI_KALACHAKRA_DASHA"
        ),

        // 17. Adhyaya 66–72 — Ashtakavarga & Sarvashtakavarga (337 Bindus & Kakshya)
        BphsShlokaEntity(
            khandaCode = "UTTARA_KHANDA",
            chapterNumber = 66,
            verseReference = "Uttara Khanda • Adhyayas 66–72 (अष्टकवर्गाध्यायः)",
            domainCategory = BphsDomainFilter.SHADBALA_AVASTHA.code,
            titleSanskrit = "अथाष्टकवर्गाध्यायो नाम षट्षष्टितमोऽध्यायः (अध्याय ६६–७२)",
            titleHindi = "अष्टकवर्ग, सर्वाष्टकवर्ग (३३७ बिन्दु), त्रिकोण/एकाधिपत्य शोधन एवं कक्ष्या गोचर",
            titleEnglish = "Chapters 66–72: Ashtakavarga, 337-Bindu SAV, Shodhana & 3°45' Kakshyas",
            shlokaSanskrit = "ग्रहाणां चारवशात् शुभमशुभं विनिर्णयेत् ।\n" +
                "अष्टाविंशतिभिर्बिन्दुभिः मध्यं फलं स्मृतम् ॥ ८ ॥\n" +
                "त्रिंशदूर्ध्वं शुभं विद्यात् हीनं त्वशुभदायकम् ।\n" +
                "शन्यादिप्रस्तरेणैव कक्ष्याफलं विचारयेत् ॥ २२ ॥",
            arthHindi = "गोचर (ग्रह-भ्रमण) के शुभ-अशुभ फल के सूक्ष्म निर्णय हेतु महर्षि पाराशर ने अष्टकवर्ग पद्धति का उपदेश दिया है। सातों ग्रहों और लग्न के सापेक्ष कुल ३३७ शुभ बिन्दु (रेखाएँ) द्वादश भावों में वितरित होते हैं। सर्वाष्टकवर्ग (SAV) में जिस भाव में २८ बिन्दु हों वह मध्यम, तथा ३० या अधिक बिन्दु हों वह अत्यंत शुभ एवं समृद्ध फल देता है। प्रत्येक राशि को ३°४५' की ८ कक्ष्याओं (शनि से लग्न तक) में बाँटकर गोचर फल का सटीक समय निकाला जाता है।",
            meaningEnglish = "To judge the exact fruits of planetary transits (Gochara) and house vitality, Parashara reveals the Ashtakavarga system totaling 337 benefic Bindus across the 12 signs. In the Sarvashtakavarga (SAV), 28 Bindus is the average baseline; houses with 30 or more Bindus yield exceptional prosperity, while houses below 25 require effort. Dividing each 30° sign into eight 3°45' Kakshyas (ruled from Saturn to Lagna) pinpoints daily and weekly transit triggers.",
            chartRuleKey = "ASHTAKAVARGA_SAV_PEAK"
        ),

        // 18. Adhyaya 84–97 — Graha Shanti, Dosha Parihara & Vedic Upayas
        BphsShlokaEntity(
            khandaCode = "UTTARA_KHANDA",
            chapterNumber = 84,
            verseReference = "Uttara Khanda • Adhyayas 84–97 (ग्रहशान्तिः)",
            domainCategory = BphsDomainFilter.UPAYA_PARIHARA.code,
            titleSanskrit = "अथ ग्रहशान्त्याध्यायो दोषपरिहारश्च (अध्याय ८४–९७)",
            titleHindi = "दोष परिहार, अरिष्ट भंग एवं वैदिक ग्रह-शांति उपाय (मन्त्र, रत्न, दान व व्रत)",
            titleEnglish = "Chapters 84–97: Dosha Cancellation (Parihara) & Propitiatory Remedies (Upayas)",
            shlokaSanskrit = "लग्ने वा केन्द्रगः सौम्यो जीवेन वीक्षितो यदि ।\n" +
                "सर्वारिष्टं निहन्त्याशु तमः सूर्योदये यथा ॥ ५ ॥\n" +
                "जपदानैस्तथा होमैः रत्नधारणपूर्वकम् ।\n" +
                "ग्रहशान्तिं प्रकुर्वीत यथाशास्त्रं विचक्षणः ॥ १८ ॥",
            arthHindi = "महर्षि पाराशर संपूर्ण ग्रन्थ के उपसंहार में मैत्रेय को आश्वस्त करते हैं: जिस प्रकार सूर्योदय होने पर घोर अंधकार नष्ट हो जाता है, उसी प्रकार लग्न या केन्द्र में स्थित बली बृहस्पति (अथवा शुभ ग्रह) की दृष्टि कोटि-कोटि अरिष्टों व दोषों का नाश कर देती है। प्रतिकूल दशा या गोचर की शांति के लिए जातक को लग्नेश एवं त्रिकोणेश के रत्न धारण, वैदिक/बीज मंत्र जप, हवन, व्रत तथा पात्र को दान द्वारा ग्रह-शांति करनी चाहिए।",
            meaningEnglish = "In the culminating chapters of Brihat Parashara Hora Shastra, Sage Parashara assures Maitreya: Just as the rising Sun instantly dispels darkness, a strong Jupiter or natural benefic in the Ascendant or Kendra cancels a multitude of Doshas and Arishtas. To harmonize challenging Dashas or Gochara transits, the wise should practice Mantra Japa, Daan (charity), Vrata (fasting), and wear gemstones only of functional benefic (Lagna/Trikona) lords.",
            chartRuleKey = "DOSHA_PARIHARA_UPAYA"
        )
    )

    /**
     * Dynamically evaluates how any BPHS Adhyaya / Shloka applies to the user's active birth chart
     * in Sanskrit, Hindi, and English.
     */
    fun evaluateVerseForChart(
        verse: BphsShlokaEntity,
        parsed: ParsedHoroscope
    ): BphsLiveChartApplication {
        val shastra = VedicShastraEngine.analyzeHoroscope(parsed)
        val lagna = parsed.lagnaRasi
        val moon = parsed.grahas.firstOrNull { it.id == "moon" }
        val sun = parsed.grahas.firstOrNull { it.id == "sun" }
        val ak = shastra.jaiminiPoints.charaKarakas.firstOrNull()
        val amk = shastra.jaiminiPoints.charaKarakas.getOrNull(1)
        val dk = shastra.jaiminiPoints.charaKarakas.lastOrNull()
        val al = shastra.jaiminiPoints.arudhaLagna
        val ul = shastra.jaiminiPoints.upapadaLagna
        val indu = shastra.jaiminiPoints.induLagna
        val activeMaha = parsed.dashas.firstOrNull { it.isCurrent } ?: parsed.dashas.firstOrNull()
        val activeBhukti = activeMaha?.let { VedicShastraEngine.computeAntardashas(it).firstOrNull { b -> b.isCurrent } }
        val savPeak = shastra.ashtakavarga.houseBindus.maxByOrNull { it.bindus }
        val shadbalaTop = shastra.planetMetrics.values.maxByOrNull { it.shadbalaPercent }
        val shadbalaTopName = shadbalaTop?.grahaId?.replaceFirstChar { it.uppercase() } ?: "Jupiter"
        val shadbalaTopRupas = shadbalaTop?.shadbalaRupas ?: "6.8"

        return when (verse.chartRuleKey) {
            "LAGNA_SOUL_OVERVIEW" -> BphsLiveChartApplication(
                verdictSanskrit = "जन्मलग्नं ${lagna.sanskritName} (${lagna.lord} स्वामिकम्) • चन्द्रराशिः ${parsed.panchanga.rasiOfMoon} (${parsed.panchanga.nakshatra}) • अयनं लाहिरी (${parsed.panchanga.ayanamsa})।",
                verdictHindi = "आपकी कुंडली में उदय लग्न ${lagna.sanskritName} (स्वामी: ${lagna.lord}) है तथा चन्द्रमा ${parsed.panchanga.rasiOfMoon} राशि व ${parsed.panchanga.nakshatra} नक्षत्र में स्थित हैं। कालपुरुष की आत्मा सूर्य ${sun?.rasi?.sanskritName ?: "—"} राशि में और मन चन्द्रमा ${moon?.rasi?.sanskritName ?: "—"} में स्थित हैं।",
                verdictEnglish = "In your natal chart: Udaya Lagna is ${lagna.sanskritName} (${lagna.englishName}, ruled by ${lagna.lord}), Chandra Rasi is ${parsed.panchanga.rasiOfMoon} in ${parsed.panchanga.nakshatra} Nakshatra, Soul significator Sun is in ${sun?.rasi?.sanskritName ?: "—"}, and Mind significator Moon is in ${moon?.rasi?.sanskritName ?: "—"}."
            )

            "AVATARA_ATMAKARAKA" -> BphsLiveChartApplication(
                verdictSanskrit = "आत्मकारकग्रहः ${ak?.grahaName ?: lagna.lord} • लग्नेशः ${lagna.lord} • इष्टदेवता-अवतारः अस्माद् विचार्यः।",
                verdictHindi = "बृहत् पाराशर होरा शास्त्र अध्याय २ के अनुसार आपके आत्मकारक ग्रह ${ak?.grahaName ?: lagna.lord} (${ak?.degreeFormatted ?: ""}) और लग्नेश ${lagna.lord} हैं। इनकी अनुकूलता एवं आत्मिक उन्नति हेतु संबंधित विष्णु-अवतार की उपासना परम फलदायी है।",
                verdictEnglish = "Per BPHS Chapter 2, your Atmakaraka (Soul King) is ${ak?.grahaName ?: lagna.lord} (${ak?.degreeFormatted ?: ""}) and your Lagna Lord is ${lagna.lord}. Aligning your spiritual sadhana with the corresponding Vishnu Avatara of ${ak?.grahaName ?: lagna.lord} fortifies both Dharma and inner clarity."
            )

            "GRAHA_DIGNITY_SUMMARY" -> {
                val exaltedOrOwn = parsed.grahas.filter { g ->
                    val d = g.dignity.lowercase()
                    d.contains("exalt") || d.contains("own") || d.contains("moolatrikona") || d.contains("uchcha") || d.contains("swakshetra") || d.contains("friend")
                }
                val names = exaltedOrOwn.joinToString(", ") { "${it.name} (${it.rasi.sanskritName})" }.ifBlank { "लग्नेश ${lagna.lord}" }
                BphsLiveChartApplication(
                    verdictSanskrit = "बलिनः स्वोच्चस्वक्षेत्रगाः ग्रहाः — $names।",
                    verdictHindi = "अध्याय ३ के उच्च-मूलत्रिकोण-स्वराशि नियम के अनुसार आपकी कुंडली में प्रमुख बली ग्रह: $names। ये ग्रह अपने कारकत्व एवं स्वामित्व के भावों को पूर्ण बल प्रदान करते हैं।",
                    verdictEnglish = "Applying BPHS Chapter 3 dignity rules to your chart, key dignified/fortified placements include: $names, strengthening their respective house lordships and natural karakatvas."
                )
            }

            "RASI_MODALITY_LORDS" -> BphsLiveChartApplication(
                verdictSanskrit = "लग्नराशिः ${lagna.sanskritName} (${lagna.element} तत्त्वम्, ${lagna.lord} नाथः) • नवांशेशः ${parsed.navamsaLagnaRasi.sanskritName}।",
                verdictHindi = "आपकी लग्न राशि ${lagna.sanskritName} (${lagna.englishName}) का तत्त्व '${lagna.element}' है तथा इसके स्वामी '${lagna.lord}' हैं। नवांश लग्न ${parsed.navamsaLagnaRasi.sanskritName} होने से बाह्य व्यक्तित्व एवं आंतरिक स्वभाव का समन्वय स्पष्ट होता है।",
                verdictEnglish = "Your Ascendant sign ${lagna.sanskritName} (${lagna.englishName}) belongs to the ${lagna.element} element and is ruled by ${lagna.lord}, while your D-9 Navamsa Ascendant rises in ${parsed.navamsaLagnaRasi.sanskritName} (${parsed.navamsaLagnaRasi.englishName})."
            )

            "SPECIAL_LAGNAS_BTR" -> {
                val btr = SpecialistPhaseOneEngine.computeBtrAnalysis(parsed, 0)
                BphsLiveChartApplication(
                    verdictSanskrit = "प्राणपदलग्नम्: ${btr.pranapadaRasi.sanskritName} • कुन्दलग्नम्: ${btr.kundaRasi.sanskritName} • शुद्धता: ${btr.currentAlignmentScore}%।",
                    verdictHindi = "अध्याय ५ के अनुसार आपकी कुंडली में प्राणपद लग्न ${btr.pranapadaRasi.sanskritName}, कुन्द लग्न ${btr.kundaRasi.sanskritName} तथा जन्म-समय शुद्धि (BTR) स्कोर ${btr.currentAlignmentScore}% है (D-60 षष्ट्यंश देवता: ${btr.d60ShastiamshaDeity})।",
                    verdictEnglish = "Per BPHS Chapter 5, your Pranapada Lagna falls in ${btr.pranapadaRasi.sanskritName}, Kunda Lagna in ${btr.kundaRasi.sanskritName}, and Birth Time Rectification alignment is ${btr.currentAlignmentScore}% (D-60 Shastiamsha: ${btr.d60ShastiamshaDeity})."
                )
            }

            "SHODASHAVARGA_D9_D10" -> BphsLiveChartApplication(
                verdictSanskrit = "राशिलग्नम् (D-1): ${lagna.sanskritName} • नवांशः (D-9): ${parsed.navamsaLagnaRasi.sanskritName} • वर्गोत्तमग्रहाः परीक्षिताः।",
                verdictHindi = "षोडशवर्ग विवेचन (अध्याय ६–७): आपका जन्म लग्न (D-1) ${lagna.sanskritName} है और धर्म/विवाह का नवांश लग्न (D-9) ${parsed.navamsaLagnaRasi.sanskritName} है। आपकी कुंडली के कुल ${parsed.divisionalCharts.size} वर्ग चक्रों की गणना सक्रिय है।",
                verdictEnglish = "Shodashavarga Analysis (BPHS Ch. 6–7): Your root D-1 Rasi Lagna is ${lagna.sanskritName} and D-9 Navamsa Lagna is ${parsed.navamsaLagnaRasi.sanskritName}, with all ${parsed.divisionalCharts.size} divisional Varga charts computed for your birth moment."
            )

            "DRISHTI_SPECIAL_ASPECTS" -> {
                val sud = SpecialistPhaseOneEngine.computeSudarshanaAndDrishti(parsed)
                val topAspect = sud.topSphutaDrishtis.firstOrNull()
                val aspectSummarySa = if (topAspect != null) {
                    "${topAspect.aspectingGraha} → ${topAspect.targetGraha} (${topAspect.virupas} विरूपाः)"
                } else {
                    "सप्तम/विशेष दृष्टयः"
                }
                val aspectSummaryHi = if (topAspect != null) {
                    "${topAspect.aspectingGraha} की ${topAspect.targetGraha} पर (${topAspect.virupas} विरूप बल)"
                } else {
                    "शनि (३,७,१०), गुरु (५,७,९) व मंगल (४,७,८) की विशेष दृष्टियाँ सक्रिय हैं"
                }
                val aspectSummaryEn = if (topAspect != null) {
                    "${topAspect.aspectingGraha} aspecting ${topAspect.targetGraha} (${topAspect.virupas} Virupas)"
                } else {
                    "the special aspects of Jupiter (5,9), Saturn (3,10), and Mars (4,8)"
                }
                BphsLiveChartApplication(
                    verdictSanskrit = "प्रबलतमा स्फुटदृष्टिः — $aspectSummarySa।",
                    verdictHindi = "दृष्टि अध्याय (८–९) के अनुसार आपकी कुंडली में सबसे प्रबल ग्रह-दृष्टि: $aspectSummaryHi।",
                    verdictEnglish = "Per BPHS Chapters 8–9, the strongest exact Sphuta Drishti aspect in your chart is $aspectSummaryEn."
                )
            }

            "DWADASHA_BHAVA_KENDRA_TRIKONA" -> {
                val kendraPlanets = parsed.grahas.filter {
                    val h = ((it.rasi.number - lagna.number).mod(12)) + 1
                    h in listOf(1, 4, 7, 10)
                }.joinToString(", ") { it.name }.ifBlank { "लग्नेश ${lagna.lord}" }
                val trikonaPlanets = parsed.grahas.filter {
                    val h = ((it.rasi.number - lagna.number).mod(12)) + 1
                    h in listOf(1, 5, 9)
                }.joinToString(", ") { it.name }.ifBlank { "भाग्येश" }
                BphsLiveChartApplication(
                    verdictSanskrit = "केन्द्रस्थाः ग्रहाः (१,४,७,१०): $kendraPlanets • त्रिकोणस्थाः ग्रहाः (१,५,९): $trikonaPlanets।",
                    verdictHindi = "द्वादश भाव अध्याय (११–२३) के अनुसार आपकी कुंडली के केन्द्र भावों (१,४,७,१०) में स्थित ग्रह: [$kendraPlanets] तथा लक्ष्मी-त्रिकोण (१,५,९) में स्थित ग्रह: [$trikonaPlanets]।",
                    verdictEnglish = "Per BPHS Chapters 11–23, planets fortifying your Kendra pillars (Houses 1, 4, 7, 10) are [$kendraPlanets], and planets in your Trikona houses of fortune (Houses 1, 5, 9) are [$trikonaPlanets]."
                )
            }

            "SHADBALA_DIGBALA_LEADER" -> BphsLiveChartApplication(
                verdictSanskrit = "षड्बलश्रेष्ठः ग्रहः — $shadbalaTopName ($shadbalaTopRupas रूपाणि)।",
                verdictHindi = "अध्याय २७ (षड्बल) के अनुसार आपकी कुंडली में सर्वाधिक षड्बल प्राप्त ग्रह '$shadbalaTopName' हैं ($shadbalaTopRupas रूप बल), जो अपनी दशा एवं गोचर में सर्वोच्च परिणाम देने में सक्षम हैं।",
                verdictEnglish = "Per BPHS Chapter 27 (Shadbala), your highest-scoring planet in six-fold strength is $shadbalaTopName with $shadbalaTopRupas Rupas."
            )

            "ARUDHA_UPAPADA_ANALYSIS" -> BphsLiveChartApplication(
                verdictSanskrit = "आरूढलग्नम् (AL): ${al.sanskritName} • उपपदलग्नम् (UL): ${ul.sanskritName} • इन्दुलग्नम्: ${indu.sanskritName}।",
                verdictHindi = "अध्याय २९–३० के अनुसार आपका आरूढ़ लग्न (AL - सामाजिक प्रतिष्ठा) '${al.sanskritName}' राशि में है तथा उपपद लग्न (UL - वैवाहिक जीवन) '${ul.sanskritName}' राशि में स्थित है।",
                verdictEnglish = "Per BPHS Chapters 29–30, your Arudha Lagna (AL — worldly status and perception) is in ${al.sanskritName} (${al.englishName}), and your Upapada Lagna (UL — marriage and spouse) is in ${ul.sanskritName} (${ul.englishName})."
            )

            "ARGALA_INTERVENTION" -> BphsLiveChartApplication(
                verdictSanskrit = "लग्नात् द्वितीय-चतुर्थ-लाभस्थाः ग्रहाः प्रधानार्गलाकारकाः भवन्ति।",
                verdictHindi = "अध्याय ३१ (अर्गला) के अनुसार आपके लग्न (${lagna.sanskritName}) तथा आरूढ़ लग्न (${al.sanskritName}) से २, ४, ११ और ५वें भाव में स्थित ग्रह आपके जीवन के निर्णयों को प्रत्यक्ष रूप से संबल (अर्गला) प्रदान कर रहे हैं।",
                verdictEnglish = "Per BPHS Chapter 31, planets occupying the 2nd, 4th, 11th, and 5th houses from your Lagna (${lagna.sanskritName}) and Arudha Lagna (${al.sanskritName}) form active Argala interventions shaping your rise."
            )

            "CHARA_KARAKAS_KARAKAMSA" -> BphsLiveChartApplication(
                verdictSanskrit = "आत्मकारकः (AK): ${ak?.grahaName ?: "—"} (${ak?.navamsaName ?: "—"} कारकांशे) • अमात्यकारकः (AmK): ${amk?.grahaName ?: "—"} • दाराकारकः (DK): ${dk?.grahaName ?: "—"}।",
                verdictHindi = "अध्याय ३२–३३ के अनुसार आपके आत्मकारक (AK) '${ak?.grahaName ?: "—"}' हैं जो नवांश में '${ak?.navamsaName ?: "—"}' (कारकांश लग्न) में स्थित हैं। आपके अमात्यकारक (कर्म) '${amk?.grahaName ?: "—"}' और दाराकारक (जीवनसाथी) '${dk?.grahaName ?: "—"}' हैं।",
                verdictEnglish = "Per BPHS Chapters 32–33, your Atmakaraka (AK) is ${ak?.grahaName ?: "—"} placed in ${ak?.navamsaName ?: "—"} Karakamsa (D-9), your Amatyakaraka (AmK) is ${amk?.grahaName ?: "—"}, and your Darakaraka (DK) is ${dk?.grahaName ?: "—"}."
            )

            "RAJA_MAHAPURUSHA_YOGAS" -> {
                val yogas = shastra.classicalYogas.filter { !it.isDosha }
                val yogaNames = yogas.take(3).joinToString(", ") { it.name }.ifBlank { "केन्द्र-त्रिकोण राजयोग" }
                BphsLiveChartApplication(
                    verdictSanskrit = "कुण्डल्यां जागृताः प्रमुखाः योगाः — $yogaNames (${yogas.size} योगाः)।",
                    verdictHindi = "राजयोग अध्याय (३४–३६) के अनुसार आपकी कुंडली में कुल ${yogas.size} शास्त्रीय योग सक्रिय हैं, जिनमें प्रमुख हैं: $yogaNames। ये योग संबंधित महादशा/अन्तर्दशा में उत्कर्ष प्रदान करते हैं।",
                    verdictEnglish = "Per BPHS Chapters 34–36, ${yogas.size} classical yogas are active in your horoscope, led by: $yogaNames, which manifest strongly during their respective Dasha-Bhukti periods."
                )
            }

            "DHANA_INDU_YOGAS" -> BphsLiveChartApplication(
                verdictSanskrit = "इन्दुलग्नम् (धनलग्नम्): ${indu.sanskritName} (${indu.lord} स्वामिकम्) • योगीग्रहः: ${shastra.jaiminiPoints.yogiLord}।",
                verdictHindi = "धनयोग अध्याय (४१) के अनुसार आपकी कुंडली में धनागम का 'इन्दु लग्न' ${indu.sanskritName} राशि (स्वामी: ${indu.lord}) में है तथा धन-समृद्धि का योगी ग्रह '${shastra.jaiminiPoints.yogiLord}' है।",
                verdictEnglish = "Per BPHS Chapter 41, your wealth-generating Indu Lagna falls in ${indu.sanskritName} (ruled by ${indu.lord}) and your prosperity Yogi planet is ${shastra.jaiminiPoints.yogiLord}."
            )

            "GRAHA_AVASTHAS_YUVA" -> {
                val yuvaGrahas = shastra.planetMetrics.values.filter {
                    it.baladiAvastha.contains("Yuva", ignoreCase = true) ||
                        it.jagradadiAvastha.contains("Jagrat", ignoreCase = true)
                }.joinToString(", ") { it.grahaId.replaceFirstChar { c -> c.uppercase() } }.ifBlank { lagna.lord }
                BphsLiveChartApplication(
                    verdictSanskrit = "युवा-जाग्रतावस्थायां प्रबलाः ग्रहाः — $yuvaGrahas।",
                    verdictHindi = "ग्रहावस्था अध्याय (४५) के अनुसार आपकी कुंडली में पूर्ण जागृत/युवा तुल्य बल वाले प्रमुख ग्रह: $yuvaGrahas, जो अपनी दशा में १००% फल देने में समर्थ हैं।",
                    verdictEnglish = "Per BPHS Chapter 45 (Graha Avasthas), planets operating in prime Yuva/Jagrat potency in your chart include: $yuvaGrahas."
                )
            }

            "VIMSHOTTARI_KALACHAKRA_DASHA" -> BphsLiveChartApplication(
                verdictSanskrit = "वर्तमान-विंशोत्तरी महादशा: ${activeMaha?.lord ?: "—"} • अन्तर्दशा (भुक्तिः): ${activeBhukti?.bhuktiLord ?: "—"} (${activeBhukti?.endDate ?: activeMaha?.endDate ?: ""})।",
                verdictHindi = "दशा अध्याय (४६–६४) के अनुसार वर्तमान में आपकी '${activeMaha?.lord ?: "—"}' की विंशोत्तरी महादशा एवं '${activeBhukti?.bhuktiLord ?: "—"}' की अन्तर्दशा (${activeBhukti?.endDate ?: activeMaha?.endDate ?: ""} तक) गतिमान है।",
                verdictEnglish = "Per BPHS Chapters 46–64, you are currently running the Vimshottari Mahadasha of ${activeMaha?.lord ?: "—"} and Antardasha (Bhukti) of ${activeBhukti?.bhuktiLord ?: "—"} (until ${activeBhukti?.endDate ?: activeMaha?.endDate ?: "—"})."
            )

            "ASHTAKAVARGA_SAV_PEAK" -> BphsLiveChartApplication(
                verdictSanskrit = "सर्वाष्टकवर्गे (३३७ बिन्दवः) सर्वोच्चभावः — भावः ${savPeak?.houseNumber ?: 11} (${savPeak?.bindus ?: 32} शुभबिन्दवः)।",
                verdictHindi = "अष्टकवर्ग अध्याय (६६–७२) के अनुसार आपके सर्वाष्टकवर्ग (३३७ बिन्दु) में सर्वाधिक बलशाली भाव '${savPeak?.houseNumber ?: 11}वाँ भाव' (${savPeak?.rasi?.sanskritName ?: ""}, ${savPeak?.bindus ?: 32} शुभ रेखाएँ) है।",
                verdictEnglish = "Per BPHS Chapters 66–72, across the 337-Bindu Sarvashtakavarga matrix, your strongest house is House ${savPeak?.houseNumber ?: 11} (${savPeak?.rasi?.sanskritName ?: ""}) with ${savPeak?.bindus ?: 32} benefic Bindus."
            )

            else -> BphsLiveChartApplication(
                verdictSanskrit = "लग्नेशः ${lagna.lord} • आत्मकारकः ${ak?.grahaName ?: "—"} • महादशानाथः ${activeMaha?.lord ?: "—"} — एषां जपदानरत्नैः कल्याणं भवति।",
                verdictHindi = "ग्रह-शांति अध्याय (८४–९७) के अनुसार आपके लग्नेश '${lagna.lord}' और वर्तमान महादशा स्वामी '${activeMaha?.lord ?: "—"}' के वैदिक मंत्र जप, दान एवं सात्त्विक उपाय आपके सभी दोषों का परिहार कर सौभाग्य की वृद्धि करते हैं।",
                verdictEnglish = "Per BPHS Chapters 84–97, propitiating your Lagna Lord (${lagna.lord}) and active Mahadasha Lord (${activeMaha?.lord ?: "—"}) through Vedic Mantra Japa, Daan (charity), and Lagna-safe Ratna gemstones harmonizes all planetary challenges."
            )
        }
    }
}
