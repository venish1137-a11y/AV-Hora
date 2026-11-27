package com.example.data.model

import com.example.data.local.UttaraKalamritaShlokaEntity
import kotlin.math.abs

enum class UttaraKalamritaDomainFilter(val code: String, val title: String) {
    ALL("ALL", "All 16 Kahandams"),
    LAGNA_ARUDHA_UPAPADA("LAGNA_ARUDHA_UPAPADA", "Janma-Kala, Special Lagnas & Arudha/Upapada"),
    VAKRA_UCHCHA_RAJAYOGA("VAKRA_UCHCHA_RAJAYOGA", "Retrograde Paradox, Dharma-Karmadhipati & Viparita Raja Yogas"),
    BHAVA_GRAHA_KARAKATVA("BHAVA_GRAHA_KARAKATVA", "Exhaustive 12-Bhava & 9-Graha Karakatvas"),
    DASHA_BHUKTI_RAHU_KETU("DASHA_BHUKTI_RAHU_KETU", "Planet Periods (Dasha-Bhukti) & Rahu-Ketu Yoga-Karakas"),
    AYURDAYA_MARAKA_BADHAKA("AYURDAYA_MARAKA_BADHAKA", "Longevity, 2nd/7th Marakas & Badhaka Houses"),
    KOTA_SAV_VARSHA_SHANTI("KOTA_SAV_VARSHA_SHANTI", "Kota Chakra Fortress, SAV Pinda, Varshaphal & Shanti")
}

/**
 * Canonical Trilingual (Sanskrit • Hindi • English) Corpus of Mahakavi Kalidasa's
 * **Uttara Kalamrita (उत्तरकालामृतम् — Kalidasa's Book of Birth Charts and Planet Periods)**.
 *
 * Covers both canonical Khandas:
 * - **Prathama Khanda (प्रथमकाण्डः — Birth Charts, Retrograde/Exaltation Laws, Raja Yogas,
 *   Exhaustive 12-Bhava & 9-Graha Karakatvas, Planet Periods / Dasha-Bhukti & Longevity)**
 * - **Dwitiya Khanda (द्वितीयकाण्डः — Kota Chakra 28-Star Fortress, Ashtakavarga Reductions,
 *   Gochara Transits, Prashna, Vastu, Annual Varshaphal/Muntha & Shanti Propitiations)**
 */
object UttaraKalamritaCanonicalCorpus {

    fun getSeedVerses(): List<UttaraKalamritaShlokaEntity> = listOf(
        // =========================================================================================
        // 1. PRATHAMA KHANDA • KAHANDAM 1: INVOCATION, JANMA-KALA & BIRTH MOMENT CALIBRATION
        // =========================================================================================
        UttaraKalamritaShlokaEntity(
            id = 1L,
            khandaCode = "PRATHAMA_KHANDA_PHALA",
            chapterNumber = 1,
            verseReference = "Prathama Khanda • Kahandam 1 • Shlokas 1–13",
            domainCategory = "LAGNA_ARUDHA_UPAPADA",
            titleSanskrit = "१. मङ्गलाचरणं जन्मकाल-निर्णयश्च (प्रथमकाण्डः • खण्ड १)",
            titleHindi = "अध्याय १: मंगलाचरण, गर्भाधान एवं जन्मकाल-निर्णय (शिरोदय व भूमिस्पर्श विधान)",
            titleEnglish = "Section 1: Invocation to Goddess Shyamala & Exact Birth-Moment Calibration",
            shlokaSanskrit = """
                चिन्तामणिं चिन्तितदानदक्षं श्रीकालिकाम्बापदपद्मभृङ्गम् ।
                श्रीसुन्दरेशं करुणासमुद्रं नमामि कालामृतसिद्धयेऽहम् ॥ १.१ ॥
                गर्भाधानमथोच्यते निजवधूऋतौ दिवा वर्जयेत्
                रात्रौ लग्नबलात् सुपुत्रजननं स्याज्जन्मकालो ध्रुवम् ।
                शिरोदर्शनमेव वा क्षितितले पादस्पृशो वा शिशोः
                नालीच्छेदनकाल एव कथितो होराविदां सम्मतः ॥ १.६ ॥
                
                IAST: cintāmaṇiṃ cintitadānadakṣaṃ śrīkālikāmbāpadapadmabhṛṅgam |
                śrīsundareśaṃ karuṇāsamudraṃ namāmi kālāmṛtasiddhaye'ham || 1.1 ||
                garbhādhānamathocyate nijavadhūṛtau divā varjayet
                rātrau lagnabalāt suputrajananaṃ syājjanmakālo dhruvam |
                śirodarśanameva vā kṣititale pādaspṛśo vā śiśoḥ
                nālīcchedanakāla eva kathito horāvidāṃ sammataḥ || 1.6 ||
            """.trimIndent(),
            arthHindi = """
                भावार्थ (हिन्दी): महाकवि कालिदास मंगलाचरण करते हुए कहते हैं—भक्तों की समस्त चिन्तित मनोकामनाओं को पूर्ण करने में दक्ष 'चिन्तामणि' स्वरूप, भगवती श्रीकालिकाम्बा (श्यामला देवी) के चरण-कमलों के भ्रमर तथा करुणा के महासमुद्र भगवान श्रीसुन्दरेश्वर को मैं इस 'उत्तरकालामृत' ग्रन्थ की सिद्धि के लिए प्रणाम करता हूँ।
                जन्मकाल निर्णय (Birth Chart Calibration): गर्भाधान काल एवं प्रसव काल के सूक्ष्म समन्वय का निरूपण करते हुए आचार्य कहते हैं कि शिशु के मस्तक-दर्शन (Crowning of the head), शिशु के पृथ्वी-स्पर्श (Bhoomi-Sparsha — जब नवजात का शरीर प्रथम बार भूमि/शय्या का स्पर्श करे) अथवा नाल-छेदन काल—इन तीनों में से 'भूमि-स्पर्श' क्षण से इष्टकाल (Ghati-Vighati) लेकर उदय-लग्न (Udaya Lagna) की स्फुट गणना करनी चाहिए। यदि लग्न पर गुरु, शुक्र या बुध की दृष्टि हो तो गर्भ एवं प्रसूति सुखपूर्वक सम्पन्न होती है।
            """.trimIndent(),
            meaningEnglish = """
                Authoritative Translation & Commentary: Mahakavi Kalidasa opens the *Uttara Kalamrita* ("The Nectar of Later Time") by bowing to Lord Sundareshwara—the wish-fulfilling Chintamani gem and bee at the lotus feet of Goddess Sri Kalikamba (Shyamala Devi)—for the perfection of horoscopic science.
                Exact Birth-Moment Calibration: Kalidasa codifies the classical rule for casting the natal chart (*Janma-Patrika*): while crowning of the head (*Shiro-Darshana*) and cutting of the umbilical cord (*Nali-Chedana*) mark stages of delivery, the exact astronomical moment when the newborn touches the earth/bed (*Kshititale Pada-Sprisha* / *Bhoomi-Sparsha*) is the supreme instant for calculating the Sidereal Ascendant (*Sphuta Lagna*), *Pranapada*, and *Hora/Ghati Lagnas*. Benefic aspects of Jupiter, Venus, or Mercury on the rising degree protect both mother and child.
            """.trimIndent(),
            chartRuleKey = "UK_CH1_JANMA_KALA_CALIBRATION"
        ),

        // =========================================================================================
        // 2. PRATHAMA KHANDA • KAHANDAM 2 (PART I): SPECIAL LAGNAS, ARUDHA PADA & UPAPADA
        // =========================================================================================
        UttaraKalamritaShlokaEntity(
            id = 2L,
            khandaCode = "PRATHAMA_KHANDA_PHALA",
            chapterNumber = 2,
            verseReference = "Prathama Khanda • Kahandam 2 • Shlokas 1–12 & 45–54",
            domainCategory = "LAGNA_ARUDHA_UPAPADA",
            titleSanskrit = "२. घटिका-होरा-भावलग्नारूढ-उपपदनिर्णयः (प्रथमकाण्डः • खण्ड २ पूर्वार्ध)",
            titleHindi = "अध्याय २ (पूर्वार्ध): घटी-लग्न, होरा-लग्न, आरूढ-लग्न (AL) एवं उपपद-लग्न (UL) साधन",
            titleEnglish = "Section 2 (Part I): Ghati Lagna, Hora Lagna, Arudha Pada (AL) & Upapada Lagna (UL)",
            shlokaSanskrit = """
                सूर्योदयादिगतनाडिकाः स्युर्लग्नान्विता घटीकाख्यलग्नम् ।
                तदर्धभागेन समन्विताश्चेद्धोराभिधं लग्नमुदाहरन्ति ॥ २.२ ॥
                लग्नाच्चतुर्थे दशमे च भावे स्थितो ग्रहः पादवशाद् बलीयान् ।
                लग्नादधीशो यदि यत्र तिष्ठेत् ततस्ततावद् गणयेत् पदं तत् ॥ २.४६ ॥
                स्वस्थानमेकं दशमं चतुर्थं विना पदं ग्राह्यमितीरयन्ति ।
                व्ययाधिपस्येत्थमुदाहृतं यत् तत्स्यादिहोपपदसंज्ञितं च ॥ २.४८ ॥
                
                IAST: sūryodayādigatanāḍikāḥ syurlagnānvitā ghaṭīkākhyalagnam |
                tadardhabhāgena samanvitāśceddhorābhidhaṃ lagnamudāharanti || 2.2 ||
                lagnāccaturthe daśame ca bhāve sthito grahaḥ pādavaśād balīyān |
                lagnādadhīśo yadi yatra tiṣṭhet tatastatāvad gaṇayet padaṃ tat || 2.46 ||
                svasthānamekaṃ daśamaṃ caturthaṃ vinā padaṃ grāhyamitīrayanti |
                vyayādhipasyetthamudāhṛtaṃ yat tatsyādihopapadasaṃjñitaṃ ca || 2.48 ||
            """.trimIndent(),
            arthHindi = """
                भावार्थ (हिन्दी): महाकवि कालिदास जन्म-पत्रिका में विशेष लग्नों तथा आरूढ पदों का सिद्धांत स्थापित करते हैं—
                १. घटी-लग्न एवं होरा-लग्न: सूर्योदय से जन्म-इष्टकाल तक व्यतीत घटियों (1 घटी = 24 मिनट) को सूर्य के स्पष्ट भोगांश में जोड़ने से 'घटी-लग्न' (सत्ता व अधिकार का सूचक) तथा घटियों के आधे को जोड़ने से 'होरा-लग्न' (धन-सम्पदा का सूचक) प्राप्त होता है।
                २. आरूढ-पद (Arudha Pada — AL): किसी भी भाव से उसका स्वामी जितनी राशि आगे बैठा हो, उस स्वामी से उतनी ही राशि आगे गिनने पर उस भाव का 'आरूढ-पद' (Pada) बनता है। विशेष अपवाद नियम: यदि भाव-स्वामी अपने ही भाव (१) या सप्तम (७) में हो, तो आरूढ उसी भाव में न लेकर १०वें या ४थे स्थान पर लिया जाता है।
                ३. उपपद-लग्न (Upapada Lagna — UL): द्वादश भाव (१२वें घर) के स्वामी का जो आरूढ-पद होता है, उसे 'उपपद' (Upapada) या 'गौण-पद' कहते हैं। उपपद से द्वितीय भाव पर शुभ ग्रहों का संबंध दीर्घायु दांपत्य एवं सुशील जीवनसाथी तथा कुल-वृद्धि प्रदान करता है।
            """.trimIndent(),
            meaningEnglish = """
                Authoritative Translation & Commentary: Mahakavi Kalidasa integrates Parashari and Jaimini special ascendants into mainstream birth-chart analysis:
                1. **Ghati Lagna & Hora Lagna**: Adding the elapsed *Ghatikas* (24-minute intervals from sunrise) to the Sun's longitude yields the **Ghati Lagna** (power and royal recognition); adding half the *Ghatikas* yields the **Hora Lagna** (liquid wealth and sustenance).
                2. **Arudha Lagna (AL)**: Count as many signs from a house lord as the lord is situated from its own house. *Kalidasa's Exception Rule*: If the lord is in the 1st or 7th from its house, the Arudha shifts to the 10th or 4th house instead.
                3. **Upapada Lagna (UL)**: The Arudha Pada of the 12th house (*Vyaya Bhava*) is called **Upapada**. Benefics in or aspecting the Upapada and the 2nd from Upapada confer a devoted spouse, marital longevity, and virtuous children.
            """.trimIndent(),
            chartRuleKey = "UK_CH2_SPECIAL_LAGNAS_ARUDHA_UPAPADA"
        ),

        // =========================================================================================
        // 3. PRATHAMA KHANDA • KAHANDAM 2 (PART II): KALIDASA'S RETROGRADE (VAKRA) & EXALTATION PARADOX
        // =========================================================================================
        UttaraKalamritaShlokaEntity(
            id = 3L,
            khandaCode = "PRATHAMA_KHANDA_PHALA",
            chapterNumber = 3,
            verseReference = "Prathama Khanda • Kahandam 2 • Shlokas 5–8",
            domainCategory = "VAKRA_UCHCHA_RAJAYOGA",
            titleSanskrit = "३. वक्रीग्रहस्य चेष्टाबलम् उच्चवक्र-नीचवक्र-विशेषनियमश्च (खण्ड २ उत्तरार्ध)",
            titleHindi = "अध्याय २ (उत्तरार्ध): कालिदास का प्रसिद्ध 'वक्री-उच्च एवं नीच-वक्री' विलोम सिद्धांत",
            titleEnglish = "Section 2 (Part II): Kalidasa's Famous Retrograde (Vakra), Exaltation & Debilitation Paradox",
            shlokaSanskrit = """
                वक्रं गतो रुचिरचेष्टबलस्तु तुङ्ग-
                तुल्यं फलं दिशति नीचगतोऽपि खेटः ।
                उच्चान्वितो यदि भवेत् स हि नीचतुल्यं
                तुङ्गं त्यजन् भवति मध्यबलः क्रमेण ॥ २.६ ॥
                वक्रंगतस्य यदि वक्रगतः सहायो
                राजाधिराजसदृशं कुरुते प्रकर्षम् ॥ २.७ ॥
                
                IAST: vakraṃ gato ruciraceṣṭabalastu tuṅga-
                tulyaṃ phalaṃ diśati nīcagato'pi kheṭaḥ |
                uccānvito yadi bhavet sa hi nīcatulyaṃ
                tuṅgaṃ tyajan bhavati madhyabalaḥ krameṇa || 2.6 ||
                vakraṃgatasya yadi vakragataḥ sahāyo
                rājādhirājasadṛśaṃ kurute prakarṣam || 2.7 ||
            """.trimIndent(),
            arthHindi = """
                भावार्थ (हिन्दी): यह महाकवि कालिदास के 'उत्तरकालामृत' का सर्वाधिक प्रसिद्ध एवं क्रांतिकारी ज्योतिषीय सूत्र है—
                १. वक्री ग्रह का उच्च-तुल्य चेष्टाबल: जब कोई ग्रह वक्री (Retrograde) होता है, तो उसका चेष्टाबल अत्यन्त प्रबल हो जाता है। वक्री ग्रह चाहे शत्रु राशि या नीच राशि (Debilitated Sign) में ही क्यों न बैठा हो, वह उच्च राशि (Exalted) के समान शुभ एवं प्रबल राजयोगकारी फल प्रदान करता है!
                २. उच्च-वक्री विलोम नियम (Uchcha-Vakra Paradox): इसके विपरीत, यदि कोई ग्रह अपनी उच्च राशि में स्थित होकर वक्री हो जाए (Exalted + Retrograde), तो वह अति-वक्रता के कारण नीच-तुल्य (अर्थात् विलम्बकारी या निष्फल) व्यवहार करने लगता है।
                ३. वक्री-वक्री संबंध: यदि किसी वक्री ग्रह को दूसरे वक्री ग्रह का सहयोग या दृष्टि प्राप्त हो, तो वह जातक को राजाधिराज के समान सर्वोच्च उत्कर्ष प्रदान करता है।
            """.trimIndent(),
            meaningEnglish = """
                Authoritative Translation & Commentary: This is the most celebrated and distinctive doctrine of Mahakavi Kalidasa's *Uttara Kalamrita* (Khanda 1, Kahandam 2, Verse 6–7):
                1. **Retrograde Equals Exaltation (*Vakra = Tunga-Tulya*)**: A planet in retrograde motion (*Vakra*) possesses radiant *Cheshta Bala* (motional strength). Even if situated in an enemy's sign or in its sign of debilitation (*Neechagato'pi*), a retrograde planet delivers results equal to exaltation!
                2. **The Exalted-Retrograde Reversal (*Uchcha-Vakra = Neecha-Tulya*)**: Conversely, if a planet is already exalted (*Uchchanvita*) and simultaneously turns retrograde, its reversal of direction from peak dignity causes it to act like a debilitated planet (creating unconventional reversals or delayed fruition).
                3. **Mutual Retrograde Synergy**: When one retrograde planet is assisted or aspected by another retrograde planet, it elevates the native to sovereign pre-eminence during its period.
            """.trimIndent(),
            chartRuleKey = "UK_CH2_VAKRA_UCHCHA_NEECHA_PARADOX"
        ),

        // =========================================================================================
        // 4. PRATHAMA KHANDA • KAHANDAM 3: DIGBALA, BHAVA-MADHYA & AVASTHA STRENGTHS
        // =========================================================================================
        UttaraKalamritaShlokaEntity(
            id = 4L,
            khandaCode = "PRATHAMA_KHANDA_PHALA",
            chapterNumber = 4,
            verseReference = "Prathama Khanda • Kahandam 3 • Shlokas 1–19",
            domainCategory = "LAGNA_ARUDHA_UPAPADA",
            titleSanskrit = "४. दिग्बल-भावमध्य-सन्धि-ग्रहबलविवेचनम् (प्रथमकाण्डः • खण्ड ३)",
            titleHindi = "अध्याय ३: दिग्बल, भाव-मध्य बनाम भाव-संधि तथा ग्रहों के विशेष बल",
            titleEnglish = "Section 3: Directional Strength (Digbala), Bhava-Madhya vs. Bhava-Sandhi & Planetary Potency",
            shlokaSanskrit = """
                लग्ने जीवबुधौ दिवाकरकुजौ राज्येऽस्तभे भार्गवी
                चन्द्रः शुक्रयुतश्चतुर्थभवने दिग्बल्युक्तौ स्मृतौ ।
                भावोन्मीलनमध्यगः खलु खगः पूर्णं फलं यच्छति
                सन्धिस्थः फलशून्य एव कथितः श्रीकालिदासोदितः ॥ ३.४ ॥
                
                IAST: lagne jīvabudhau divākarakujau rājye'stabhe bhārgavī
                candraḥ śukrayutaścaturthabhavane digbalyuktau smṛtau |
                bhāvonmīlanamadhyagaḥ khalu khagaḥ pūrṇaṃ phalaṃ yacchati
                sandhisthaḥ phalaśūnya eva kathitaḥ śrīkālidāsoditaḥ || 3.4 ||
            """.trimIndent(),
            arthHindi = """
                भावार्थ (हिन्दी): महाकवि कालिदास ग्रहों के दिग्बल (Directional Strength) तथा श्रीपति/भाव-चलित मध्य-बिन्दु का नियम स्पष्ट करते हैं—
                १. दिग्बल (Digbala): प्रथम भाव (पूर्व दिशा — लग्न) में देवगुरु बृहस्पति एवं बुध; दशम भाव (दक्षिण दिशा — मध्याह्न) में सूर्य एवं मंगल; सप्तम भाव (पश्चिम दिशा — अस्त लग्न) में शनि (भार्गवी/सौरि); तथा चतुर्थ भाव (उत्तर दिशा — सुख भाव) में चन्द्रमा एवं शुक्र दिग्बली होते हैं।
                २. भाव-मध्य बनाम भाव-संधि (Bhava-Madhya vs. Bhava-Sandhi): जो ग्रह भाव के मध्य-बिन्दु (Cusp Midpoint / Bhava-Madhya) के निकट स्थित होता है, वह अपने कारकत्व एवं आधिपत्य का शत-प्रतिशत (१००%) फल देता है; किंतु जो ग्रह दो भावों की संधि (Bhava-Sandhi) पर पड़ता है, उसका फल क्षीण हो जाता है।
            """.trimIndent(),
            meaningEnglish = """
                Authoritative Translation & Commentary: Mahakavi Kalidasa defines the spatial geometry of planetary efficacy:
                1. **Digbala (Directional Potency)**: Jupiter and Mercury attain full directional strength in the 1st House (East); Sun and Mars in the 10th House (South / Meridian); Saturn in the 7th House (West); and Moon and Venus in the 4th House (North / Nadir).
                2. **Bhava-Madhya vs. Bhava-Sandhi**: A planet positioned close to the cuspal midpoint (*Bhava-Madhya*) of a house delivers 100% of its promised fruit, whereas a planet trapped at the junction between two houses (*Bhava-Sandhi*) loses its ability to manifest tangible results.
            """.trimIndent(),
            chartRuleKey = "UK_CH3_DIGBALA_BHAVA_MADHYA"
        ),

        // =========================================================================================
        // 5. PRATHAMA KHANDA • KAHANDAM 4 (PART I): DHARMA-KARMADHIPATI RAJA YOGA & KENDRADHIPATYA
        // =========================================================================================
        UttaraKalamritaShlokaEntity(
            id = 5L,
            khandaCode = "PRATHAMA_KHANDA_PHALA",
            chapterNumber = 5,
            verseReference = "Prathama Khanda • Kahandam 4 • Shlokas 1–16",
            domainCategory = "VAKRA_UCHCHA_RAJAYOGA",
            titleSanskrit = "५. धर्मकर्माधिपति-राजयोगः केन्द्राधिपत्यदोषश्च (प्रथमकाण्डः • खण्ड ४ पूर्वार्ध)",
            titleHindi = "अध्याय ४ (पूर्वार्ध): धर्म-कर्माधिपति राजयोग (९-१० संबंध) एवं शुभ ग्रहों का केन्द्राधिपत्य दोष",
            titleEnglish = "Section 4 (Part I): Supreme Dharma-Karmadhipati Raja Yoga (9th–10th Link) & Kendradhipatya Dosha",
            shlokaSanskrit = """
                धर्माधीशदशाधिपौ यदि मिथः क्षेत्रेऽथवा संयुतौ
                दृष्ट्या वा यदि संयुतौ नृपतिकौ तौ राजयोगप्रदौ ।
                केन्द्राधिपत्यदोषस्तु बलवान् गुरुशुक्रयोः ।
                त्रिकोणाधिपतित्वेन शुभदः सर्वदा ग्रहः ॥ ४.३ ॥
                
                IAST: dharmādhīśadaśādhipau yadi mithaḥ kṣetre'thavā saṃyutau
                dṛṣṭyā vā yadi saṃyutau nṛpatikau tau rājayogapradau |
                kendrādhipatyadoṣastu balavān guruśukrayoḥ |
                trikoṇādhipatitvena śubhadaḥ sarvadā grahaḥ || 4.3 ||
            """.trimIndent(),
            arthHindi = """
                भावार्थ (हिन्दी): महाकवि कालिदास सर्वोच्च राजयोग एवं भावाधिपत्य का सिद्धांत प्रतिपादित करते हैं—
                १. धर्म-कर्माधिपति राजयोग: नवम भाव (धर्म/भाग्य स्थान — 9th House) का स्वामी और दशम भाव (कर्म/राज्य स्थान — 10th House) का स्वामी—यदि ये दोनों परस्पर राशि-परिवर्तन करें, एक साथ युति करें, अथवा एक-दूसरे को पूर्ण दृष्टि से देखें, तो यह 'धर्म-कर्माधिपति राजयोग' बनता है जो जातक को राजा के समान अधिकार, दीर्घकालीन यश और समृद्धि देता है।
                २. एक ही ग्रह द्वारा ९ व १० का स्वामित्व (Yoga-Karaka): वृषभ लग्न में शनि तथा सिंह/कर्क लग्न में मंगल की भाँति जो ग्रह अकेला ही केन्द्र और त्रिकोण दोनों का स्वामी हो, वह सर्वोच्च 'योगकारक' होता है।
                ३. केन्द्राधिपत्य दोष: नैसर्गिक शुभ ग्रह (विशेषकर गुरु और शुक्र) यदि केवल केन्द्र भावों (१, ४, ७, १०) के स्वामी हों और त्रिकोण से रहित हों, तो उन्हें 'केन्द्राधिपत्य दोष' लगता है; इसके विपरीत त्रिकोण (१, ५, ९) के स्वामी सदैव निष्कलंक शुभ फल देते हैं।
            """.trimIndent(),
            meaningEnglish = """
                Authoritative Translation & Commentary: Mahakavi Kalidasa establishes the hierarchy of functional beneficence and royal yogas:
                1. **Dharma-Karmadhipati Raja Yoga**: When the lord of the 9th house (*Dharmadhipati*) and the lord of the 10th house (*Karmadhipati*) exchange signs (*Parivartana*), conjoin in a single sign (*Yuti*), or cast mutual full aspects (*Drishti*), they form the supreme *Dharma-Karmadhipati Raja Yoga*, bestowing high administrative authority, enduring fame, and royal fortune.
                2. **Single-Planet Yoga-Karaka**: A planet simultaneously ruling both an angle (*Kendra*: 4th, 7th, 10th) and a trine (*Trikona*: 5th, 9th)—such as Saturn for Taurus/Libra or Mars for Cancer/Leo—becomes an unconditional *Raja-Yoga Karaka*.
                3. **Kendradhipatya Dosha**: Natural benefics (especially Jupiter and Venus) owning pure angles without trinal lordship suffer *Kendradhipatya Dosha* (loss of pure beneficence), whereas lords of the 5th and 9th trines remain unconditionally auspicious.
            """.trimIndent(),
            chartRuleKey = "UK_CH4_DHARMA_KARMADHIPATI_RAJAYOGA"
        ),

        // =========================================================================================
        // 6. PRATHAMA KHANDA • KAHANDAM 4 (PART II): KALIDASA'S VIPARITA RAJA YOGA & NEECHA-BHANGA
        // =========================================================================================
        UttaraKalamritaShlokaEntity(
            id = 6L,
            khandaCode = "PRATHAMA_KHANDA_PHALA",
            chapterNumber = 6,
            verseReference = "Prathama Khanda • Kahandam 4 • Shlokas 17–26",
            domainCategory = "VAKRA_UCHCHA_RAJAYOGA",
            titleSanskrit = "६. रन्ध्र-व्यय-षष्ठाधिपानां विपरीतराजयोगः नीचभङ्गश्च (खण्ड ४ उत्तरार्ध)",
            titleHindi = "अध्याय ४ (उत्तरार्ध): ६, ८, १२ के स्वामियों का 'विपरीत राजयोग' एवं नीच-भंग राजयोग",
            titleEnglish = "Section 4 (Part II): Kalidasa's Famous Viparita Raja Yoga (6th, 8th, 12th Lords) & Neecha-Bhanga",
            shlokaSanskrit = """
                रन्ध्रेशो व्ययषष्ठगो रिपुपती रन्ध्रव्ययस्थानगः
                रिःफेशोऽपि तथैव षष्ठमृतगो यद्वा मिथः संयुताः ।
                केवलाः शुभवीक्षिता न च परैः सम्बन्धिताश्चेत् तदा
                राजाधिराजसदृशं कुर्वन्ति योगं नृणाम् ॥ ४.२२ ॥
                
                IAST: randhreśo vyayaṣaṣṭhago ripupatī randhravyayasthānagaḥ
                riḥpheśo'pi tathaiva ṣaṣṭhamṛtago yadvā mithaḥ saṃyutāḥ |
                kevalāḥ śubhavīkṣitā na ca paraiḥ sambandhitāścet tadā
                rājādhirājasadṛśaṃ kurvanti yogaṃ nṛṇām || 4.22 ||
            """.trimIndent(),
            arthHindi = """
                भावार्थ (हिन्दी): महाकवि कालिदास का यह श्लोक (४.२२) 'विपरीत राजयोग' (Viparita Raja Yoga) का मूल प्रामाणिक आधार है—
                १. यदि अष्टमेश (8th Lord) ६ठे या १२वें भाव में हो; षष्ठेश (6th Lord) ८वें या १२वें भाव में हो; अथवा द्वादशेश (12th Lord) ६ठे या ८वें भाव में स्थित हो;
                २. अथवा ६, ८ और १२वें भाव के स्वामी परस्पर राशि-परिवर्तन करें, युति करें या एक-दूसरे को देखें;
                ३. और इस संबंध में किसी अन्य शुभ भाव (यथा १, ५, ९) के स्वामी का मिश्रण न हो (केवलाः — Pure Dusthana interaction)—तो यह महाशक्तिशाली 'विपरीत राजयोग' बनता है। अपनी दशा में यह ग्रह शत्रुओं के पतन, आकस्मिक सत्ता-परिवर्तन या संकट के मध्य से जातक को राजाधिराज के समान अतुलनीय ऐश्वर्य, वाहन और अधिकार प्रदान करता है!
            """.trimIndent(),
            meaningEnglish = """
                Authoritative Translation & Commentary: Verse 4.22 of *Uttara Kalamrita* is the definitive classical source in Vedic astrology for **Viparita Raja Yoga** ("Reversal-of-Adversity Royal Yoga"):
                1. When the 8th lord occupies the 6th or 12th house; or the 6th lord occupies the 8th or 12th house; or the 12th lord occupies the 6th or 8th house;
                2. Or when the lords of the 6th, 8th, and 12th *Dusthanas* conjoin, exchange signs, or aspect one another;
                3. **Crucial Purity Condition (*Kevalah — Na Cha Paraih Sambandhitah*)**: Provided they remain *unmixed* with the lords of auspicious trines/angles—their mutual neutralization of negativity (*Rina-Rina = Dhana*, minus times minus equals plus) propels the native to kingly wealth, sudden elevation, and triumph over competitors during their Dasha!
            """.trimIndent(),
            chartRuleKey = "UK_CH4_VIPARITA_NEECHABHANGA_RAJAYOGA"
        ),

        // =========================================================================================
        // 7. PRATHAMA KHANDA • KAHANDAM 5 (PART I): EXHAUSTIVE KARAKATVAS OF HOUSES 1 TO 6
        // =========================================================================================
        UttaraKalamritaShlokaEntity(
            id = 7L,
            khandaCode = "PRATHAMA_KHANDA_KARAKATVA",
            chapterNumber = 7,
            verseReference = "Prathama Khanda • Kahandam 5 • Shlokas 1–13",
            domainCategory = "BHAVA_GRAHA_KARAKATVA",
            titleSanskrit = "७. लग्नादि-षड्भावानां सूक्ष्मकारकत्वानि (प्रथमकाण्डः • खण्ड ५ पूर्वभागः)",
            titleHindi = "अध्याय ५ (भाग १): प्रथम से षष्ठ भाव (१–६ घरों) के सूक्ष्म एवं व्यापक कारकत्व",
            titleEnglish = "Section 5 (Part I): Exhaustive Significations (Karakatvas) of Houses 1 to 6",
            shlokaSanskrit = """
                देहाकारबलप्रभावयशसां स्थानं विलग्नं विदुः
                वाग्वित्तद्वयनयनकुटुम्बमुखभुक्त्यादि द्वितीयं स्मृतम् ।
                धैर्यभ्रातृपराक्रमश्रवणसत्कण्ठादि दुःस्थं तृतीयं
                मातृक्षेत्रगृहान्नवाहनसुखं विद्यानिधिस्तुर्यभम् ॥ ५.१–६ ॥
                बुद्धिः पूर्वपुण्यमन्त्रतनयप्रबन्धराज्याङ्गनाः
                पञ्चम्यां रिपुरोगणव्रणभयज्ञात्यादयः षष्ठभे ॥ ५.७–१३ ॥
                
                IAST: dehākārabala-prabhāvayaśasāṃ sthānaṃ vilagnaṃ viduḥ
                vāgvittadvayanayanakuṭumbamukhabhuktyādi dvitīyaṃ smṛtam |
                dhairyabhrātṛparākramaśravaṇasatkaṇṭhādi duḥsthaṃ tṛtīyaṃ
                mātṛkṣetragṛhānnavāhanasukhaṃ vidyānidhisturyabham || 5.1–6 ||
                buddhiḥ pūrvapuṇyamantratanayaprabandharājyāṅganāḥ
                pañcamyāṃ ripurogaṛṇavraṇabhayajñātyādayaḥ ṣaṣṭhabhe || 5.7–13 ||
            """.trimIndent(),
            arthHindi = """
                भावार्थ (हिन्दी): महाकवि कालिदास ने पंचम खण्ड में द्वादश भावों के सैकड़ों सूक्ष्म कारकत्वों का विश्वकोशीय संकलन किया है—
                • प्रथम भाव (Tanu Bhava): शरीर का गठन, वर्ण, आभा, आत्मबल, कीर्ति, शिर (मस्तक), आयु का प्रारंभ, स्वाभिमान एवं निद्रा-जागरण।
                • द्वितीय भाव (Dhana Bhava): वाणी की सत्यता एवं मधुरता, संचित कोष, रत्न-स्वर्ण, दाहिनी आँख, कुटुम्ब, मुख-मण्डल, भोजन-रस और क्रय-विक्रय।
                • तृतीय भाव (Sahaja Bhava): पराक्रम, छोटे भाई-बहन, दाहिना कान, कण्ठ-स्वर, संगीत, लघु-यात्रा, लेखन-हस्ताक्षर एवं धैर्य।
                • चतुर्थ भाव (Sukha Bhava): माता, पैतृक भूमि, विशाल भवन, वाहन, औपचारिक विद्या, गुप्त निधि (गड़ा धन), हृदय की शांति एवं कृषि-उद्यान।
                • पंचम भाव (Putra-Buddhi Bhava): पूर्वजन्म का पुण्य, सूक्ष्म प्रज्ञा, संतान, मंत्र-यंत्र सिद्धि, शास्त्रीय ग्रन्थ-रचना (Authorship), राज-मन्त्रणा एवं दूरदर्शिता।
                • षष्ठ भाव (Ripu-Roga Bhava): शत्रु, ऋण, रोग-व्रण, मामा (मातुल पक्ष), प्रतिस्पर्धा-विजय, सेवा-कर्म एवं पालतू पशु।
            """.trimIndent(),
            meaningEnglish = """
                Authoritative Translation & Commentary: Kahandam 5 of *Uttara Kalamrita* is revered across all schools of Jyotish as the most comprehensive encyclopedia of house significations (*Bhava-Karakatvas*):
                • **1st House (Tanu)**: Physique, complexion, vitality, renown, head, dignity, early childhood, and self-mastery.
                • **2nd House (Dhana)**: Speech eloquence, accumulated treasury, gold/gems, right eye, family lineage, facial expression, food intake, and trade.
                • **3rd House (Sahaja)**: Valor, younger siblings, right ear, throat/vocal music, short journeys, written contracts, and heroic enterprise.
                • **4th House (Sukha)**: Mother, landed estates, mansions, vehicles, formal education, hidden treasure, cattle/agriculture, and inner peace of heart.
                • **5th House (Putra & Buddhi)**: Past-life merit (*Purva-Punya*), razor-sharp intellect, progeny, *Mantra/Tantra Siddhi*, literary authorship, and ministerial statecraft.
                • **6th House (Ripu & Roga)**: Adversaries, debts, wounds/diseases, maternal uncles, competitive litigation, and service.
            """.trimIndent(),
            chartRuleKey = "UK_CH5_BHAVA_1_TO_6_KARAKATVAS"
        ),

        // =========================================================================================
        // 8. PRATHAMA KHANDA • KAHANDAM 5 (PART II): EXHAUSTIVE KARAKATVAS OF HOUSES 7 TO 12
        // =========================================================================================
        UttaraKalamritaShlokaEntity(
            id = 8L,
            khandaCode = "PRATHAMA_KHANDA_KARAKATVA",
            chapterNumber = 8,
            verseReference = "Prathama Khanda • Kahandam 5 • Shlokas 14–22",
            domainCategory = "BHAVA_GRAHA_KARAKATVA",
            titleSanskrit = "८. सप्तमादि-द्वादशभावानां सूक्ष्मकारकत्वानि (प्रथमकाण्डः • खण्ड ५ मध्यभागः)",
            titleHindi = "अध्याय ५ (भाग २): सप्तम से द्वादश भाव (७–१२ घरों) के सूक्ष्म एवं व्यापक कारकत्व",
            titleEnglish = "Section 5 (Part II): Exhaustive Significations (Karakatvas) of Houses 7 to 12",
            shlokaSanskrit = """
                जायामार्गवणिक्क्रियादिसकलव्यापारसौख्यं मदे
                रन्ध्रे चायुषिरन्ध्रदुःखमरणक्लेशार्जितस्वापदः ।
                धर्मे भाग्यगुरुप्रतापपितृसद्धर्मप्रवासादयः
                राज्यं कर्मयशःप्रभुत्वपदवीमुद्रादयो दशमके ॥ ५.१४–१९ ॥
                लाभे सर्वफलार्थसिद्धिविभवभ्रात्रागमाः कीर्तिताः
                निद्रायाः शयनव्ययाङ्घ्रिपतनान्त्ये मोक्षसिद्धिः स्मृता ॥ ५.२०–२२ ॥
                
                IAST: jāyāmārgavaṇikkriyādisakalavyāpārasaukhyaṃ made
                randhre cāyuṣirandhraduḥkhamaraṇakleśārjitasvāpadaḥ |
                dharme bhāgyagurupratāpapitṛsaddharmapravāsādayaḥ
                rājyaṃ karmayaśaḥprabhutvapadavīmudrādayo daśamake || 5.14–19 ||
                lābhe sarvaphalārthasiddhivibhavabhrātrāgamāḥ kīrtitāḥ
                nidrāyāḥ śayanavyayāṅghripatanāntye mokṣasiddhiḥ smṛtā || 5.20–22 ||
            """.trimIndent(),
            arthHindi = """
                भावार्थ (हिन्दी): महाकवि कालिदास सप्तम से द्वादश भावों के सूक्ष्म कारकत्वों का वर्णन करते हैं—
                • सप्तम भाव (Kalatra Bhava): जीवनसाथी, विवाह, वाणिज्य-व्यापार की साझेदारी, विदेश-गमन मार्ग, खोई हुई वस्तु की प्राप्ति एवं लोक-व्यवहार।
                • अष्टम भाव (Randhra / Ayus Bhava): आयु-दीर्घता, आकस्मिक संकट, वसीयत/बीमा/बिना परिश्रम प्राप्त गुप्त धन, नदी-समुद्र पार करना तथा मृत्यु-स्वरूप।
                • नवम भाव (Dharma / Bhagya Bhava): पिता, गुरु-दीक्षा, भाग्योदय, तीर्थयात्रा, मंदिर/धर्मशाला निर्माण, दैवीय कृपा, पौत्र-पौत्री एवं उच्च सदाचार।
                • दशम भाव (Karma / Rajya Bhava): आजीविका, राजमुद्रा (अधिकार-पद), प्रतिष्ठा, आकाश-तत्त्व, प्रशासनिक आज्ञा, घुटने तथा लोक-हितकारी महाकर्म।
                • एकादश भाव (Labha Bhava): समस्त मनोकामनाओं की पूर्ति (सर्वार्थ-सिद्धि), बहु-आयामी धन-लाभ, ज्येष्ठ भ्राता, बायाँ कान, आभूषण-प्राप्ति एवं राजकीय सम्मान।
                • द्वादश भाव (Vyaya / Moksha Bhava): शयन-सुख (निद्रा), दान-पुण्य में व्यय, विदेश-प्रवास, बायीं आँख, दोनों चरण (पैर) तथा जन्म-मरण से अंतिम मुक्ति (मोक्ष-सिद्धि)।
            """.trimIndent(),
            meaningEnglish = """
                Authoritative Translation & Commentary: Mahakavi Kalidasa completes the 12-House Karakatva lexicon with Houses 7 through 12:
                • **7th House (Kalatra)**: Spouse, marriage, commercial partnerships, diplomatic negotiations, foreign journeys, and recovery of lost items.
                • **8th House (Randhra & Ayus)**: Longevity span, chronic or sudden crises, legacies/insurance/unearned wealth, deep occult research, and mode of transition.
                • **9th House (Dharma & Bhagya)**: Father, spiritual preceptor (*Guru*), sovereign fortune, pilgrimages, temple endowments, divine grace, and grandchildren.
                • **10th House (Karma & Rajya)**: Profession, royal seal of office (*Mudra*), public authority, sky/zenith, command over institutions, and noble deeds.
                • **11th House (Labha)**: Fulfillment of all desires, multi-stream income, elder siblings, left ear, ornaments, and ministerial honors.
                • **12th House (Vyaya & Moksha)**: Quality of sleep and bed comforts, charitable expenditure, distant lands, left eye, feet, and final spiritual emancipation (*Moksha*).
            """.trimIndent(),
            chartRuleKey = "UK_CH5_BHAVA_7_TO_12_KARAKATVAS"
        ),

        // =========================================================================================
        // 9. PRATHAMA KHANDA • KAHANDAM 5 (PART III): EXHAUSTIVE KARAKATVAS OF ALL 9 PLANETS
        // =========================================================================================
        UttaraKalamritaShlokaEntity(
            id = 9L,
            khandaCode = "PRATHAMA_KHANDA_KARAKATVA",
            chapterNumber = 9,
            verseReference = "Prathama Khanda • Kahandam 5 • Shlokas 23–54",
            domainCategory = "BHAVA_GRAHA_KARAKATVA",
            titleSanskrit = "९. सूर्यादि-नवग्रहाणां सूक्ष्मकारकत्वानि (प्रथमकाण्डः • खण्ड ५ उत्तरभागः)",
            titleHindi = "अध्याय ५ (भाग ३): सूर्य से केतु तक नवग्रहों के सूक्ष्म कारकत्व-विश्वकोश",
            titleEnglish = "Section 5 (Part III): Kalidasa's Master Encyclopedia of 9-Planet Significations (Surya to Ketu)",
            shlokaSanskrit = """
                आत्मा भूपतिपितृदेवालयशिवैश्वर्यास्थिवैद्यप्रभाः
                सूर्यस्याथ मनः प्रसूतिकुसुमक्षाराम्बुरूप्याणि गोः ।
                सत्त्वं भूमिसहोदरायुधचमूसाहस्रशस्त्रं कुजे
                विद्यागणितकाव्यशिल्पवचनं विष्णूपासना बोधने ॥ ५.२३–३६ ॥
                वेदान्तार्थसुवर्णकोशसचिवब्रह्मद्विजा जीवभे
                काव्यस्त्रीरतिवाहनोमभरणाः शुक्रे शनौ चायुषः ।
                राहोर्पितृमातामहाहितमटव्याकाशभाषादयः
                केतोर्मोक्षतपोवेदान्तगणनाज्ञानं च वैद्यं विदुः ॥ ५.३७–५४ ॥
                
                IAST: ātmā bhūpatipitṛdevālayaśivaiśvaryāsthivaidyaprabhāḥ
                sūryasyātha manaḥ prasūtikusumakṣārāmburūpyāṇi goḥ |
                sattvaṃ bhūmisahodarāyudhacamūsāhasraśastraṃ kuje
                vidyāgaṇitakāvyaśilpavacanaṃ viṣṇūpāsanā bodhane || 5.23–36 ||
                vedāntārthasuvarṇakośasacivabrahmadvijā jīvabhe
                kāvyastrīrativāhanomabharaṇāḥ śukre śanau cāyuṣaḥ |
                rāhorpitṛmātāmahāhitamaṭavyākāśabhāṣādayaḥ
                ketormokṣatapovedāntagaṇanājñānaṃ ca vaidyaṃ viduḥ || 5.37–54 ||
            """.trimIndent(),
            arthHindi = """
                भावार्थ (हिन्दी): महाकवि कालिदास ने नवग्रहों के कारकत्वों का जो सूक्ष्म निरूपण किया है वह फलित ज्योतिष की रीढ़ है—
                • सूर्य (Sun): आत्मा, पिता, राजा/प्रशासन, शिवोपासना, अस्थि (हड्डी), वैद्यक/औषधि, स्वर्ण, माणिक्य और तेजस्विता।
                • चन्द्र (Moon): मन, माता, मोती, रजत, जल-यात्रा, पुष्प, कृषि-रस, पार्वती/गौरी आराधना एवं कोमल भावनाएँ।
                • मंगल (Mars): पराक्रम, भूमि-सम्पत्ति, छोटे भाई, सेनापति, शस्त्र-शल्यचिकित्सा (Surgery), अग्नि-तत्त्व, सुब्रह्मण्य/कार्तिकेय उपासना एवं मज्जा।
                • बुध (Mercury): गणित, ज्योतिष, वाणिज्य, शिल्प-कला, काव्य-रचना, मामा, महाविष्णु की उपासना एवं त्वचा/नाड़ी-तंत्र।
                • बृहस्पति (Jupiter): वेदान्त-ज्ञान, संतान, राजकोष, मंत्री-पद, धर्मशास्त्र, प्राणायाम, स्वर्ण-पुखराज एवं सद्गुरु।
                • शुक्र (Venus): पत्नी/दांपत्य, वाहन, संगीत-नाट्य, हीरा, अष्टलक्ष्मी, सौन्दर्य एवं ऐश्वर्य-भोग।
                • शनि (Saturn): आयु, सेवक-वर्ग, लौह/खनिज, कृषि-श्रम, काल-भैरव एवं वैराग्य-अनुशासन।
                • राहु (Rahu): मातामह (नाना), विदेश-प्रवास, म्लेच्छ/विदेशी भाषाएँ, विष-चिकित्सा, गुप्त राजनीति एवं दुर्गा-उपासना।
                • केतु (Ketu): पितामह (दादा), मोक्ष-ज्ञान, वेदान्त-तपस्या, गणेश-उपासना, सूक्ष्म दर्शन एवं आध्यात्मिक वैद्यक।
            """.trimIndent(),
            meaningEnglish = """
                Authoritative Translation & Commentary: Verses 23–54 of Kahandam 5 provide the richest catalog of planetary significations (*Graha-Karakatvas*) in classical Sanskrit literature:
                • **Sun (Surya)**: Soul (*Atma*), father, sovereign authority, Lord Shiva worship, bones, medicine, ruby, and vital effulgence.
                • **Moon (Chandra)**: Mind (*Manas*), mother, pearls, silver, maritime trade, flowers, Goddess Gauri worship, and emotional empathy.
                • **Mars (Kuja)**: Courage, real estate/land, younger siblings, military command, surgery/weapons, Lord Subrahmanya, and bone marrow.
                • **Mercury (Budha)**: Mathematics, astronomy/astrology, commerce, sculpture, eloquence, maternal uncle, Lord Maha-Vishnu worship, and nervous system.
                • **Jupiter (Guru)**: Vedanta wisdom, progeny, royal treasury, ministerial counsel, sacred law, topaz/gold, and preceptor grace.
                • **Venus (Shukra)**: Spouse, vehicles, poetry/music, diamonds, Ashta-Lakshmi wealth, refined aesthetics, and conjugal joy.
                • **Saturn (Shani)**: Longevity (*Ayus*), labor/industry, iron/minerals, perseverance, agriculture, and stoic discipline.
                • **Rahu**: Maternal grandfather (*Matamaha*), foreign lands & languages, diplomacy, toxicology/research, aviation, and Goddess Durga worship.
                • **Ketu**: Paternal grandfather (*Pitamaha*), *Moksha* (liberation), Vedanta asceticism, Lord Ganesha worship, healing, and intuitive gnosis.
            """.trimIndent(),
            chartRuleKey = "UK_CH5_NAVAGRAHA_KARAKATVAS"
        ),

        // =========================================================================================
        // 10. PRATHAMA KHANDA • KAHANDAM 6 (PART I): VIMSHOTTARI MAHADASHA & ANTARDASHA LAWS
        // =========================================================================================
        UttaraKalamritaShlokaEntity(
            id = 10L,
            khandaCode = "DWITIYA_KHANDA_DASHA_KOTA",
            chapterNumber = 10,
            verseReference = "Prathama Khanda • Kahandam 6 • Shlokas 1–17",
            domainCategory = "DASHA_BHUKTI_RAHU_KETU",
            titleSanskrit = "१०. महादशा-भुक्तिनाथयोः परस्परस्थानवशात् फलनिर्णयः (प्रथमकाण्डः • खण्ड ६ पूर्वार्ध)",
            titleHindi = "अध्याय ६ (पूर्वार्ध): महादशा-अन्तर्दशा फलित के सूक्ष्म नियम (दशानाथ से भुक्तिनाथ की स्थिति)",
            titleEnglish = "Section 6 (Part I): Planet Period Laws — Mutual Positions of Mahadasha & Bhukti Lords",
            shlokaSanskrit = """
                दशापतेः केन्द्रत्रिकोणलाभगाः
                स्वभुक्तिकाले शुभदा ग्रहाः स्मृताः ।
                षष्ठाष्टमरिःफगताश्च पाकदात्
                कुर्वन्ति कष्टं शुभदास्तथापि चेत् ॥ ६.४ ॥
                योगप्रदस्य ग्रहस्य पाके तदन्ययोगग्रहभुक्तिकाले ।
                राजाधिराजप्रतिमं हि सौख्यं लभेत जातः खलु कालिदासः ॥ ६.९ ॥
                
                IAST: daśāpateḥ kendratrikoṇalābhagāḥ
                svabhuktikāle śubhadā grahāḥ smṛtāḥ |
                ṣaṣṭhāṣṭamariḥphagatāśca pākadāt
                kurvanti kaṣṭaṃ śubhadāstathāpi cet || 6.4 ||
                yogapradasya grahasya pāke tadanyayogagrahabhuktikāle |
                rājādhirājapratimaṃ hi saukhyaṃ labheta jātaḥ khalu kālidāsaḥ || 6.9 ||
            """.trimIndent(),
            arthHindi = """
                भावार्थ (हिन्दी): महाकवि कालिदास ग्रह-दशा (Planet Periods) के फलित का स्वर्णिम नियम बताते हैं—
                १. दशानाथ से भुक्तिनाथ की दूरी (Mutual Dasha-Bhukti Geometry): महादशा स्वामी (Paka-Pati) से जो अन्तर्दशा स्वामी (Bhukti-Natha) केन्द्र (१, ४, ७, १०), त्रिकोण (५, ९), तृतीय (३) या एकादश (११) भाव में स्थित होता है, वह अपनी अन्तर्दशा में श्रेष्ठ राजयोग, धन और उन्नति प्रदान करता है।
                २. षडष्टक एवं द्वादश नियम: इसके विपरीत, महादशा स्वामी से जो भुक्तिनाथ ६ठे, ८वें (Shadashtaka — 6/8) या १२वें (Dwadasha — 2/12) भाव में पड़ता है, वह नैसर्गिक शुभ ग्रह होते हुए भी अपनी अन्तर्दशा में अवरोध या स्थान-परिवर्तन कराता है—जब तक कि उन दोनों में राशि-परिवर्तन या राजयोग संबंध न हो।
                ३. राजयोग प्रस्फुटन: जब लग्न से राजयोगकारी ग्रह की महादशा में किसी सहयोगी योगकारक ग्रह की अन्तर्दशा आती है, तब जातक को सम्राट-तुल्य पद, वाहन और संपदा की प्राप्ति होती है।
            """.trimIndent(),
            meaningEnglish = """
                Authoritative Translation & Commentary: Mahakavi Kalidasa formulates the precision timing laws for evaluating **Planet Periods (Mahadasha & Antardasha/Bhukti)**:
                1. **Harmonious Dasha–Bhukti Angles**: When the sub-period lord (*Bhukti-Natha*) is placed in an angle (1st, 4th, 7th, 10th), trine (5th, 9th), 3rd, or 11th house *counted from the Mahadasha lord*, its sub-period brings smooth prosperity, promotion, and fulfillment.
                2. **The 6/8 (*Shadashtaka*) & 2/12 (*Dwidwadasha*) Friction Rule**: When the Antardasha lord sits in the 6th, 8th, or 12th house from the Mahadasha lord, friction, relocation, or obstacles arise during that sub-period even if both planets are natural benefics—unless they share a *Parivartana* or *Raja-Yoga* bond.
                3. **Peak Raja-Yoga Activation**: In the Mahadasha of a prime *Yoga-Karaka* planet and the Antardasha of a co-significator *Yoga* planet, the native attains sovereign authority and fortune.
            """.trimIndent(),
            chartRuleKey = "UK_CH6_DASHA_BHUKTI_MUTUAL_GEOMETRY"
        ),

        // =========================================================================================
        // 11. PRATHAMA KHANDA • KAHANDAM 6 (PART II): RAHU & KETU YOGA-KARAKA & DASHA RULES
        // =========================================================================================
        UttaraKalamritaShlokaEntity(
            id = 11L,
            khandaCode = "DWITIYA_KHANDA_DASHA_KOTA",
            chapterNumber = 11,
            verseReference = "Prathama Khanda • Kahandam 6 • Shlokas 18–32",
            domainCategory = "DASHA_BHUKTI_RAHU_KETU",
            titleSanskrit = "११. राहुकेत्वोः राजयोगकारकत्वं दशाफलनिर्णयश्च (प्रथमकाण्डः • खण्ड ६ उत्तरार्ध)",
            titleHindi = "अध्याय ६ (उत्तरार्ध): राहु और केतु का राजयोगकारक नियम एवं उनकी महादशा-भुक्ति का रहस्य",
            titleEnglish = "Section 6 (Part II): Rahu & Ketu as Supreme Raja-Yoga Karakas in Planet Periods",
            shlokaSanskrit = """
                राहुः केतुरपि स्थितौ यदि शुभस्थाने त्रिकोणेऽथवा
                केन्द्रे वा यदि तौ तदीशसहितौ दृष्टौ च ताभ्यां यदि ।
                तत्पाके शुभभुक्तिकालसमये राज्यं महद्वाहनं
                कुर्यातां खलु कालिदासकथितं सत्यं वचो ज्योतिषे ॥ ६.२० ॥
                
                IAST: rāhuḥ keturapi sthitau yadi śubhasthāne trikoṇe'thavā
                kendre vā yadi tau tadīśasahitau dṛṣṭau ca tābhyāṃ yadi |
                tatpāke śubhabhuktikālasamaye rājyaṃ mahadvāhanaṃ
                kuryātāṃ khalu kālidāsakathitaṃ satyaṃ vaco jyotiṣe || 6.20 ||
            """.trimIndent(),
            arthHindi = """
                भावार्थ (हिन्दी): महाकवि कालिदास राहु और केतु (छाया-ग्रहों) के दशा-फल का अद्भुत सिद्धांत प्रतिपादित करते हैं—
                १. राहु-केतु का योगकारकत्व: यद्यपि राहु और केतु की अपनी कोई स्वराशि नहीं होती, तथापि यदि राहु या केतु किसी केन्द्र (१, ४, ७, १०) में स्थित होकर त्रिकोणेश (५ या ९ के स्वामी) से युत या दृष्ट हों; अथवा त्रिकोण (५, ९) में स्थित होकर केन्द्रेश से युत या दृष्ट हों—तो वे साक्षात् 'राजयोगकारक' बन जाते हैं!
                २. राशि-स्वामी का प्रतिनिधित्व: राहु और केतु जिस राशि में बैठते हैं उसके स्वामी (Dispositor) तथा जिस ग्रह के साथ बैठते हैं, उसका बल लेकर अपनी महादशा या अन्तर्दशा में आकस्मिक राजसत्ता, विशाल वाहन, विदेश-लाभ और कीर्ति प्रदान करते हैं।
                ३. इसके विपरीत यदि वे मारकेश या दुःस्थानेश (६, ८, १२) के साथ पापदृष्ट हों, तो अपनी भुक्ति में स्वास्थ्य या पद की परीक्षा लेते हैं।
            """.trimIndent(),
            meaningEnglish = """
                Authoritative Translation & Commentary: Mahakavi Kalidasa gives one of the clearest classical expositions on how the lunar nodes (**Rahu and Ketu**) operate during their Mahadasha and Antardasha:
                1. **Nodal Raja-Yoga Rule**: When Rahu or Ketu occupies a *Kendra* (1st, 4th, 7th, 10th) and is conjoined with or aspected by a *Trikona* lord (5th or 9th), OR occupies a *Trikona* (5th, 9th) and is conjoined with or aspected by a *Kendra* lord, the node becomes a formidable **Raja-Yoga Karaka**.
                2. **Chameleon Amplifier Principle**: Acting through their sign dispositor and conjunct/aspecting lord, well-placed Rahu and Ketu bestow rapid rise to authority, luxury vehicles, international success, and spiritual breakthroughs during their Dasha or Bhukti.
            """.trimIndent(),
            chartRuleKey = "UK_CH6_RAHU_KETU_YOGAKARAKA_DASHA"
        ),

        // =========================================================================================
        // 12. PRATHAMA KHANDA • KAHANDAM 7 & 8: LONGEVITY (AYURDAYA), 2ND/7TH MARAKAS & BADHAKA
        // =========================================================================================
        UttaraKalamritaShlokaEntity(
            id = 12L,
            khandaCode = "DWITIYA_KHANDA_DASHA_KOTA",
            chapterNumber = 12,
            verseReference = "Prathama Khanda • Kahandam 7 & 8 • Shlokas 1–28",
            domainCategory = "AYURDAYA_MARAKA_BADHAKA",
            titleSanskrit = "१२. आयुर्दाय-मारकस्थान-बाधकस्थाननिर्णयः (प्रथमकाण्डः • खण्ड ७–८)",
            titleHindi = "अध्याय ७–८: आयुर्दाय निर्णय, द्वितीय-सप्तम मारकेश तथा चर-स्थिर-उभय बाधक स्थान",
            titleEnglish = "Section 7 & 8: Longevity Tiers, 2nd & 7th House Maraka Hierarchy & Badhaka Houses",
            shlokaSanskrit = """
                अष्टमादायुषो ज्ञानं ततश्चाष्टमगं व्ययम् ।
                तयोर्व्ययेशौ मारकौ तु द्वितीयसप्तमाधिपौ ॥ ७.२ ॥
                चरलग्ने लाभगृहं स्थिरलग्ने तु नवमम् ।
                द्विस्वभावे सप्तमं च बाधकस्थानमीरितम् ॥ ७.१४ ॥
                मारकेशेन संयुक्तो मारकस्थानगोऽथवा ।
                पापी बली महामारः स्वदशाभुक्तिकालके ॥ ८.५ ॥
                
                IAST: aṣṭamādāyuṣo jñānaṃ tataścāṣṭamagaṃ vyayam |
                tayorvyayeśau mārakau tu dvitīyasaptamādhipau || 7.2 ||
                caragne lābhagṛhaṃ sthiralagne tu navamam |
                dvisvabhāve saptamaṃ ca bādhakasthānamīritam || 7.14 ||
                mārakeśena saṃyukto mārakasthānago'thavā |
                pāpī balī mahāmāraḥ svadaśābhuktikālake || 8.5 ||
            """.trimIndent(),
            arthHindi = """
                भावार्थ (हिन्दी): महाकवि कालिदास सप्तम एवं अष्टम खण्ड में आयु-निर्णय, मारक ग्रहों के बलाबल तथा बाधक स्थानों का सूत्र देते हैं—
                १. मारक स्थान का गणितीय रहस्य: अष्टम भाव (8th) आयु का घर है और अष्टम से अष्टम अर्थात् तृतीय भाव (3rd) भी आयु का पूरक घर है। इन दोनों आयु-भवनों से द्वादश भाव (व्यय स्थान)—अर्थात् तृतीय से बारहवाँ 'द्वितीय भाव (2nd House)' और अष्टम से बारहवाँ 'सप्तम भाव (7th House)'—प्रमुख मारक स्थान कहलाते हैं।
                २. मारक प्रबलता का क्रम: द्वितीयेश एवं सप्तमेश से भी अधिक प्रबल मारक वे पाप ग्रह होते हैं जो द्वितीय या सप्तम भाव में बैठे हों अथवा मारकेश से युक्त हों।
                ३. बाधक स्थान (Badhaka Sthana): चर लग्नों (मेष, कर्क, तुला, मकर) के लिए ११वाँ भाव; स्थिर लग्नों (वृषभ, सिंह, वृश्चिक, कुम्भ) के लिए ९वाँ भाव; तथा द्विस्वभाव लग्नों (मिथुन, कन्या, धनु, मीन) के लिए ७वाँ भाव 'बाधक स्थान' और उसका स्वामी 'बाधकेश' होता है।
            """.trimIndent(),
            meaningEnglish = """
                Authoritative Translation & Commentary: In Kahandams 7 and 8, Mahakavi Kalidasa codifies the classical laws of **Ayurdaya (Longevity)**, **Marakas**, and **Badhakas**:
                1. **Why 2nd and 7th Are Primary Marakas**: The 8th house is the house of longevity, and the 8th from the 8th (the 3rd house) is the secondary house of life. The 12th house (loss) from the 3rd is the **2nd House**, and the 12th from the 8th is the **7th House**—making the 2nd and 7th houses and their occupants/associates the primary *Maraka* (health-testing) agents.
                2. **Maraka Hierarchy**: Malefics occupying the 2nd or 7th house and conjoined with the 2nd/7th lords act as stronger *Marakas* than the mere rulers of the 2nd and 7th houses.
                3. **Badhaka Houses (Obstruction Zones)**: For Movable (*Chara*) Lagnas (1, 4, 7, 10), the **11th house** is Badhaka; for Fixed (*Sthira*) Lagnas (2, 5, 8, 11), the **9th house** is Badhaka; and for Dual (*Dwiswabhava*) Lagnas (3, 6, 9, 12), the **7th house** is Badhaka.
            """.trimIndent(),
            chartRuleKey = "UK_CH7_8_AYURDAYA_MARAKA_BADHAKA"
        ),

        // =========================================================================================
        // 13. DWITIYA KHANDA • SECTION I: KOTA CHAKRA (28-STAR FORTRESS), KOTA SWAMI & KOTA PALA
        // =========================================================================================
        UttaraKalamritaShlokaEntity(
            id = 13L,
            khandaCode = "DWITIYA_KHANDA_DASHA_KOTA",
            chapterNumber = 13,
            verseReference = "Dwitiya Khanda • Section 1 • Shlokas 1–24",
            domainCategory = "KOTA_SAV_VARSHA_SHANTI",
            titleSanskrit = "१३. कोटाचक्र-स्तम्भ-दुर्गस्वामि-कोटापालनिर्णयः (द्वितीयकाण्डः • प्रकरणम् १)",
            titleHindi = "द्वितीय काण्ड (प्रकरण १): अष्टाविंशति-नक्षत्र कोटा-चक्र (दुर्ग), कोटा-स्वामी एवं कोटा-पाल",
            titleEnglish = "Dwitiya Khanda (Section 1): The 28-Nakshatra Kota Chakra Fortress, Kota Swami & Kota Pala",
            shlokaSanskrit = """
                जन्मनक्षत्रमारभ्य चाभिजित्सहितानि वै ।
                अष्टाविंशतिभानीह न्यसेत् कोटाख्यचक्रके ॥ २.१.२ ॥
                स्तम्भं मध्यं च प्राकारं बाह्यं चेति चतुर्विधम् ।
                चन्द्रराश्यधिपः स्वामी कोटापालस्तु नामभात् ॥ २.१.६ ॥
                पापग्रहाः प्रवेशे स्युः स्तम्भे कष्टप्रदा नृणाम् ।
                शुभाः स्तम्भस्थिता रक्षां कुर्वन्ति दुर्गनायकः ॥ २.१.१२ ॥
                
                IAST: janmanakṣatramārabhya cābhijitsahitāni vai |
                aṣṭāviṃśatibhānīha nyaset koṭākhyacakrake || 2.1.2 ||
                stambhaṃ madhyaṃ ca prākāraṃ bāhyaṃ ceti caturvidham |
                candrarāśyadhipaḥ svāmī koṭāpālastu nāmabhāt || 2.1.6 ||
                pāpagrahāḥ praveśe syuḥ stambhe kaṣṭapradā nṛṇām |
                śubhāḥ stambhasthitā rakṣāṃ kurvanti durganāyakaḥ || 2.1.12 ||
            """.trimIndent(),
            arthHindi = """
                भावार्थ (हिन्दी): द्वितीय काण्ड में महाकवि कालिदास 'कोटा-चक्र' (Kota Chakra — 28 नक्षत्रों का सुरक्षा दुर्ग) का विशेष विधान प्रस्तुत करते हैं—
                १. चार घेरे (4 Concentric Fortress Rings): जन्म-नक्षत्र से प्रारम्भ करके अभिजित् सहित २८ नक्षत्रों को दुर्ग के ४ चक्रों में स्थापित किया जाता है—(क) स्तम्भ (Central Inner Pillar — ४ नक्षत्र), (ख) मध्य (Middle Citadel — ८ नक्षत्र), (ग) प्राकार (Boundary Wall — ८ नक्षत्र), तथा (घ) बाह्य (Outer Moat — ८ नक्षत्र)।
                २. कोटा-स्वामी एवं कोटा-पाल: जन्म-राशि (Chandra Rasi) का स्वामी दुर्ग का राजा अर्थात् 'कोटा-स्वामी' (Kota Swami) होता है, तथा संज्ञा-अक्षर से निर्धारित ग्रह दुर्ग का सेनापति अर्थात् 'कोटा-पाल' (Kota Pala) होता है।
                ३. गोचर फलित: जब गोचर में पाप ग्रह (शनि, मंगल, राहु) प्रवेश-द्वार वाले नक्षत्रों से भीतर 'स्तम्भ' में प्रवेश करते हैं तो स्वास्थ्य या कार्य में संकट आता है; किंतु यदि कोटा-स्वामी और कोटा-पाल बली हों या शुभ ग्रह (गुरु, शुक्र, बुध) स्तम्भ अथवा निकासी मार्ग (Exit Stars) पर हों, तो अभेद्य रक्षा होती है।
            """.trimIndent(),
            meaningEnglish = """
                Authoritative Translation & Commentary: In the *Dwitiya Khanda*, Mahakavi Kalidasa details the **Kota Chakra** ("Fortress Wheel"), an advanced 28-Nakshatra (including *Abhijit*) diagnostic system for protective resilience during difficult transits:
                1. **Four Concentric Rings**: The 28 stars beginning from the natal *Janma Nakshatra* are mapped into four fortress zones: **Stambha** (Inner Central Pillar — 4 stars), **Madhya** (Middle Court — 8 stars), **Prakara** (Rampart Wall — 8 stars), and **Bahya** (Outer Perimeter — 8 stars).
                2. **Kota Swami & Kota Pala**: The lord of the natal Moon sign serves as the Fortress King (**Kota Swami**), while the planet governing the native's sound-syllable quadrant serves as the Fortress Guard (**Kota Pala**).
                3. **Fortress Defense Rule**: Malefics transiting the *Stambha* or entry-channel stars test vitality, whereas a strong *Kota Swami*, *Kota Pala*, or benefics inside the *Stambha* / exit stars shield the native from harm.
            """.trimIndent(),
            chartRuleKey = "UK_DWITIYA_1_KOTA_CHAKRA_FORTRESS"
        ),

        // =========================================================================================
        // 14. DWITIYA KHANDA • SECTION II: ASHTAKAVARGA SODHANA (REDUCTIONS), SODYA PINDA & GOCHARA
        // =========================================================================================
        UttaraKalamritaShlokaEntity(
            id = 14L,
            khandaCode = "DWITIYA_KHANDA_DASHA_KOTA",
            chapterNumber = 14,
            verseReference = "Dwitiya Khanda • Section 2 • Shlokas 1–26",
            domainCategory = "KOTA_SAV_VARSHA_SHANTI",
            titleSanskrit = "१४. अष्टकवर्ग-त्रिकोणैकाधिपत्यशोधन-शोध्यपिण्ड-गोचरफलम् (द्वितीयकाण्डः • प्रकरणम् २)",
            titleHindi = "द्वितीय काण्ड (प्रकरण २): अष्टकवर्ग त्रिकोण एवं एकाधिपत्य शोधन, शोध्य-पिण्ड तथा गोचर फल",
            titleEnglish = "Dwitiya Khanda (Section 2): Ashtakavarga Reductions (Trikona & Ekadhipatya), Sodya Pinda & Transits",
            shlokaSanskrit = """
                अष्टकवर्गबिन्दूनां त्रिकोणशोधनं चरेत् ।
                तत ऐकाधिपत्यं च कृत्वा पिण्डं प्रसाधयेत् ॥ २.२.३ ॥
                राशिमानैर्गुणीकृत्य ग्रहमानैस्तथैव च ।
                एकीकृत्य भवेत् पिण्डं शोध्यपिण्डमितीरितम् ॥ २.२.७ ॥
                तत्पिण्डं जन्मभेशादिगणने यत्रतिष्ठति ।
                तत्र गोचरगे सौरे जीवे वा फलमादिशेत् ॥ २.२.१४ ॥
                
                IAST: aṣṭakavargabindūnāṃ trikoṇaśodhanaṃ caret |
                tata aikādhipatyaṃ ca kṛtvā piṇḍaṃ prasādhayet || 2.2.3 ||
                rāśimānairguṇīkṛtya grahamānaistathaiva ca |
                ekīkṛtya bhavet piṇḍaṃ śodhyapiṇḍamitīritam || 2.2.7 ||
                tatpiṇḍaṃ janmabheśādigaṇane yatratiṣṭhati |
                tatra gocarage saure jīve vā phalamādiśet || 2.2.14 ||
            """.trimIndent(),
            arthHindi = """
                भावार्थ (हिन्दी): महाकवि कालिदास अष्टकवर्ग के गणितीय शोधन एवं गोचर-समय निर्धारण (Transit Trigger Timing) की विधि स्पष्ट करते हैं—
                १. द्विविध शोधन (Two-Step Reduction): प्रत्येक ग्रह के भिन्नाष्टकवर्ग (BAV) में प्रथमतः 'त्रिकोण शोधन' (१-५-९, २-६-१०, ३-७-११, ४-८-१२ के समूह में न्यूनतम बिन्दु घटाना) तथा तत्पश्चात् मंगल, बुध, गुरु, शुक्र और शनि की दो-दो राशियों में 'एकाधिपत्य शोधन' किया जाता है।
                २. शोध्य-पिण्ड (Sodya Pinda): शोधित बिन्दुओं को राशि-गुणक (Rasi-Mana) एवं ग्रह-गुणक (Graha-Mana) से गुणा कर जोड़ने पर उस ग्रह का 'शोध्य-पिण्ड' (Sodya Pinda) प्राप्त होता है।
                ३. नक्षत्र-गोचर प्रस्फुटन: शोध्य-पिण्ड को २७ से भाग देने पर जो शेष बचे, अश्विनी से गिनने पर आने वाले उस नक्षत्र पर जब गोचर में शनि या गुरु भ्रमण करता है, तब उस ग्रह के अष्टकवर्ग का विशिष्ट शुभ या निर्णायक फल तत्काल घटित होता है।
            """.trimIndent(),
            meaningEnglish = """
                Authoritative Translation & Commentary: Mahakavi Kalidasa presents the mathematical timing engine of **Ashtakavarga Sodhana** and **Sodya Pinda**:
                1. **Trikona & Ekadhipatya Sodhana**: Each planet's *Bhinnashtakavarga* (BAV) bindu distribution undergoes *Trikona Sodhana* (subtracting the lowest bindu value across each elemental trine) followed by *Ekadhipatya Sodhana* (reducing dual-lordship signs owned by Mars, Mercury, Jupiter, Venus, and Saturn).
                2. **Rasi Pinda, Graha Pinda & Sodya Pinda**: Multiplying the reduced bindus by the canonical *Rasi* multipliers and *Graha* multipliers and summing them yields the **Sodya Pinda**.
                3. **Nakshatra Transit Trigger**: Dividing the *Sodya Pinda* by 27 gives the remainder *Trigger Nakshatra* (counted from Ashwini); when Saturn or Jupiter transits that star, major karmic milestones linked to that planet manifest.
            """.trimIndent(),
            chartRuleKey = "UK_DWITIYA_2_ASHTAKAVARGA_SODYA_PINDA"
        ),

        // =========================================================================================
        // 15. DWITIYA KHANDA • SECTION III: VARSHAPHAL (MUNTHA, MUDDA DASHA), PRASHNA & VASTU
        // =========================================================================================
        UttaraKalamritaShlokaEntity(
            id = 15L,
            khandaCode = "DWITIYA_KHANDA_DASHA_KOTA",
            chapterNumber = 15,
            verseReference = "Dwitiya Khanda • Section 3 • Shlokas 1–30",
            domainCategory = "KOTA_SAV_VARSHA_SHANTI",
            titleSanskrit = "१५. वर्षफल-मुन्था-मुद्दादशा-वास्तु-प्रश्नविचारः (द्वितीयकाण्डः • प्रकरणम् ३)",
            titleHindi = "द्वितीय काण्ड (प्रकरण ३): वार्षिक कुण्डली (वर्षफल, मुन्था व वर्षेश्वर), वास्तु एवं प्रश्न-शास्त्र",
            titleEnglish = "Dwitiya Khanda (Section 3): Annual Horoscopy (Varshaphal, Muntha & Year Lord), Vastu & Prashna",
            shlokaSanskrit = """
                जन्मलग्नात् समारभ्य प्रतिवर्षं क्रमेण वै ।
                मुन्था चरति राशीनां शुभस्थाने शुभप्रदा ॥ २.३.४ ॥
                नवमे दशमे लाभे लग्ने तुर्ये च सप्तमे ।
                मुन्था शुभकरी प्रोक्ता षष्ठाष्टमव्ययेऽशुभा ॥ २.३.६ ॥
                वर्षेश्वरो बली यत्र मुन्थानाथो निरीक्षितः ।
                तद्वर्षे राजसम्मानं धनधान्यसमृद्धयः ॥ २.३.११ ॥
                
                IAST: janmalagnāt samārabhya prativarṣaṃ krameṇa vai |
                munthā carati rāśīnāṃ śubhasthāne śubhapradā || 2.3.4 ||
                navame daśame lābhe lagne turye ca saptame |
                munthā śubhakarī proktā ṣaṣṭhāṣṭamavyaye'śubhā || 2.3.6 ||
                varṣeśvaro balī yatra munthānātho nirīkṣitaḥ |
                tadvarṣe rājasammānaṃ dhanadhānyasamṛddhayaḥ || 2.3.11 ||
            """.trimIndent(),
            arthHindi = """
                भावार्थ (हिन्दी): महाकवि कालिदास जन्म-कुण्डली के साथ वार्षिक फलित (Varshaphal / Solar Return), वास्तु एवं प्रश्न का समन्वय करते हैं—
                १. मुन्था (Muntha Progression): जन्म-लग्न से प्रति वर्ष एक-एक राशि आगे बढ़ती हुई 'मुन्था' (Progressed Annual Ascendant Point) जब वर्ष-कुण्डली या जन्म-लग्न से १, ४, ७, ९, १० या ११वें भाव में आती है, तो वह वर्ष अत्यन्त शुभ, पदोन्नतिदायक और समृद्धिशाली होता है; जबकि ६, ८ या १२वें भाव की मुन्था परिश्रम एवं स्वास्थ्य-सावधानी माँगती है।
                २. वर्षेश्वर एवं मुन्थेश: जिस वर्ष में वर्षेश्वर (Varsheshwara — Year Lord) और मुन्था-स्वामी (Munthesha) बली होकर केन्द्र/त्रिकोण में स्थित हों या शुभ-दृष्ट हों, उस वर्ष जातक को राजकीय सम्मान, नवीन भवन-निर्माण (वास्तु-सिद्धि) और धन-धान्य की प्राप्ति होती है।
            """.trimIndent(),
            meaningEnglish = """
                Authoritative Translation & Commentary: Mahakavi Kalidasa bridges natal Parashari horoscopy with annual **Varshaphal (Solar Return)**, **Vastu**, and **Prashna**:
                1. **Muntha Annual Progression**: Advancing one sign per completed year of life from the natal Ascendant, the **Muntha** confers prosperity, career elevation, and domestic happiness when falling in the 1st, 4th, 7th, 9th, 10th, or 11th house, whereas placement in the 6th, 8th, or 12th requires vigilance.
                2. **Varsheshwara & Munthesha Synergy**: When the Year Lord (*Varsheshwara*) and the Muntha Lord (*Munthesha*) are strong and aspected by benefics, the year brings state honors, new home construction (*Vastu-Labha*), and abundant wealth.
            """.trimIndent(),
            chartRuleKey = "UK_DWITIYA_3_VARSHAPHAL_MUNTHA_VASTU"
        ),

        // =========================================================================================
        // 16. DWITIYA KHANDA • SECTION IV: SHANTI-UPAYA (PROPITIATION) & CULMINATING MAXIM
        // =========================================================================================
        UttaraKalamritaShlokaEntity(
            id = 16L,
            khandaCode = "DWITIYA_KHANDA_DASHA_KOTA",
            chapterNumber = 16,
            verseReference = "Dwitiya Khanda • Section 4 • Shlokas 1–22",
            domainCategory = "KOTA_SAV_VARSHA_SHANTI",
            titleSanskrit = "१६. नवग्रहशान्ति-जप-दान-होमविधिः कालामृतोपसंहारश्च (द्वितीयकाण्डः • प्रकरणम् ४)",
            titleHindi = "द्वितीय काण्ड (प्रकरण ४): नवग्रह-शान्ति (जप, होम, दान, देवता-उपासना) एवं उत्तरकालामृत उपसंहार",
            titleEnglish = "Dwitiya Khanda (Section 4): Navagraha Propitiation (Japa, Homa, Dana) & Culminating Benediction",
            shlokaSanskrit = """
                दशाच्छिद्रे गोचरे वा रिष्टे जाते ग्रहोद्भवे ।
                जपहोमार्चनैर्दानैः शान्तिं कुर्याद् विचक्षणः ॥ २.४.२ ॥
                शिवोमास्कन्दविष्णूनां ब्रह्मेन्द्रयमभोगिनाम् ।
                गणेशस्य च भक्तेन सर्वारिष्टं प्रणश्यति ॥ २.४.८ ॥
                इत्थं श्रीकालिदासेन रचितं कालनामृतम् ।
                पठतां शृण्वतां नृणां सर्वसौभाग्यदायकम् ॥ २.४.२२ ॥
                
                IAST: daśācchidre gocare vā riṣṭe jāte grahodbhave |
                japahomārcanairdānaiḥ śāntiṃ kuryād vicakṣaṇaḥ || 2.4.2 ||
                śivomāskandaviṣṇūnāṃ brahmendrayamabhoginām |
                gaṇeśasya ca bhaktena sarvāriṣṭaṃ praṇaśyati || 2.4.8 ||
                itthaṃ śrīkālidāsena racitaṃ kālanāmṛtam |
                paṭhatāṃ śṛṇvatāṃ nṛṇāṃ sarvasaubhāgyadāyakam || 2.4.22 ||
            """.trimIndent(),
            arthHindi = """
                भावार्थ (हिन्दी): महाकवि कालिदास 'उत्तरकालामृत' के उपसंहार में ग्रह-शान्ति एवं दैवीय उपाय का अमोघ पथ दर्शाते हैं—
                १. दशा-छिद्र एवं गोचर शान्ति: जब महादशा के अंतिम भाग (Dasha-Chhidra), प्रतिकूल अन्तर्दशा अथवा गोचर/कोटा-चक्र में ग्रह-जनित अरिष्ट उपस्थित हो, तब बुद्धिमान जातक को वैदिक मंत्र-जप, हवन (Homa), रत्न-धारण एवं पात्र को दान (Dana) के द्वारा ग्रह-शान्ति करनी चाहिए।
                २. नवग्रह अधिष्ठातृ देवता आराधना: सूर्य के लिए भगवान शिव, चन्द्र के लिए माँ उमा/पार्वती, मंगल के लिए भगवान कार्तिकेय (स्कन्द), बुध के लिए भगवान विष्णु, गुरु के लिए ब्रह्मा/दक्षिणामूर्ति, शुक्र के लिए महालक्ष्मी/इन्द्राणी, शनि के लिए महाकाल/यम, राहु के लिए माँ दुर्गा/नागराज तथा केतु के लिए भगवान श्रीगणेश की भक्ति से समस्त अरिष्ट नष्ट हो जाते हैं और जातक पूर्ण सौभाग्य प्राप्त करता है।
            """.trimIndent(),
            meaningEnglish = """
                Authoritative Translation & Commentary: Mahakavi Kalidasa concludes the *Uttara Kalamrita* with the classical doctrine of **Shanti-Upaya** (remedial propitiation) and divine grace:
                1. **Remedying Dasha-Chhidra & Transit Afflictions**: Whenever the closing transition of a Mahadasha (*Dasha-Chhidra*), a 6/8 Antardasha, or an adverse Gochara/Kota-Chakra transit creates turbulence, the wise neutralize the affliction through *Mantra Japa*, *Homa* (sacred fire offerings), *Archana*, and *Dana* (targeted charity).
                2. **Presiding Deities of the Nine Planets**: Devotion to Lord Shiva (Sun), Goddess Uma/Parvati (Moon), Lord Skanda/Kartikeya (Mars), Lord Maha-Vishnu (Mercury), Lord Dakshinamurti/Brahma (Jupiter), Goddess Mahalakshmi (Venus), Lord Mahakala/Shasta (Saturn), Goddess Durga (Rahu), and Lord Maha-Ganapati (Ketu) dissolves planetary obstacles and bestows auspicious fortune (*Sarva-Saubhagya*).
            """.trimIndent(),
            chartRuleKey = "UK_DWITIYA_4_SHANTI_UPAYA_MAXIM"
        )
    )

    /**
     * Dynamically evaluates each Uttara Kalamrita Kahandam / Section against the active [ParsedHoroscope]
     * in Sanskrit, Hindi, and English.
     */
    fun evaluateVerseForChart(
        verse: UttaraKalamritaShlokaEntity,
        parsed: ParsedHoroscope
    ): BphsLiveChartApplication {
        val shastra = VedicShastraEngine.analyzeHoroscope(parsed)
        val lagnaRasi = parsed.lagnaRasi
        val lagnaLord = parsed.grahas.firstOrNull { it.name.equals(lagnaRasi.lord, ignoreCase = true) }
        val moon = parsed.grahas.firstOrNull { it.id == "moon" }
        val sun = parsed.grahas.firstOrNull { it.id == "sun" }
        val activeMaha = parsed.dashas.firstOrNull { it.isCurrent } ?: parsed.dashas.firstOrNull()
        val activeBhukti = activeMaha?.let { VedicShastraEngine.computeAntardashas(it).firstOrNull { b -> b.isCurrent } }

        fun houseLord(houseNum: Int): GrahaPosition? {
            val signNum = ((lagnaRasi.number + houseNum - 2).mod(12)) + 1
            val lordName = RasiInfo.fromNumber(signNum).lord
            return parsed.grahas.firstOrNull { it.name.equals(lordName, ignoreCase = true) }
        }

        return when (verse.chartRuleKey) {
            "UK_CH1_JANMA_KALA_CALIBRATION" -> {
                val btr = SpecialistPhaseOneEngine.computeBtrAnalysis(parsed, 0)
                BphsLiveChartApplication(
                    verdictSanskrit = "जन्मकाल-स्फुटलग्नम्: ${lagnaRasi.sanskritName} (${parsed.lagnaDegreeFormatted}) • प्राणपदलग्नम्: ${btr.pranapadaRasi.sanskritName} • कुण्डलग्नम्: ${btr.kundaRasi.sanskritName} (${btr.currentAlignmentScore}% शुद्धिः)।",
                    verdictHindi = "आपका उदय-लग्न ${lagnaRasi.sanskritName} (${parsed.lagnaDegreeFormatted}) है तथा कालिदास के जन्मकाल-शोधन के अनुसार प्राणपद लग्न ${btr.pranapadaRasi.sanskritName} एवं कुण्ड लग्न ${btr.kundaRasi.sanskritName} के साथ ${btr.currentAlignmentScore}% जन्म-समय संरेखण है।",
                    verdictEnglish = "Rising Ascendant is ${lagnaRasi.sanskritName} (${parsed.lagnaDegreeFormatted}) with Pranapada in ${btr.pranapadaRasi.sanskritName}, Kunda Lagna in ${btr.kundaRasi.sanskritName}, and ${btr.currentAlignmentScore}% birth-moment calibration.",
                    badgeLabel = "JANMA-KALA: ${lagnaRasi.shortCode} ${parsed.lagnaDegreeFormatted} • BTR ${btr.currentAlignmentScore}%"
                )
            }

            "UK_CH2_SPECIAL_LAGNAS_ARUDHA_UPAPADA" -> {
                val jp = shastra.jaiminiPoints
                BphsLiveChartApplication(
                    verdictSanskrit = "आरूढलग्नम् (AL): ${jp.arudhaLagna.sanskritName} • उपपदलग्नम् (UL): ${jp.upapadaLagna.sanskritName} (स्वामी ${jp.upapadaLagna.lord}) • इन्दुलग्नम्: ${jp.induLagna.sanskritName}।",
                    verdictHindi = "उत्तरकालामृत के पद-नियम के अनुसार आपका आरूढ-लग्न (AL) ${jp.arudhaLagna.sanskritName} में, विवाह-कारक उपपद-लग्न (UL) ${jp.upapadaLagna.sanskritName} (स्वामी ${jp.upapadaLagna.lord}) में तथा धन-कारक इन्दु-लग्न ${jp.induLagna.sanskritName} में स्थित है।",
                    verdictEnglish = "Per Kalidasa's Arudha rules, your Arudha Lagna (AL) is ${jp.arudhaLagna.sanskritName}, Upapada Lagna (UL) is ${jp.upapadaLagna.sanskritName} (Lord ${jp.upapadaLagna.lord}), and Indu Lagna is ${jp.induLagna.sanskritName}.",
                    badgeLabel = "AL: ${jp.arudhaLagna.shortCode} • UL: ${jp.upapadaLagna.shortCode} • INDU: ${jp.induLagna.shortCode}"
                )
            }

            "UK_CH2_VAKRA_UCHCHA_NEECHA_PARADOX" -> {
                val retroPlanets = parsed.grahas.filter { it.isRetrograde && it.id !in setOf("rahu", "ketu") }
                val retroSummary = if (retroPlanets.isEmpty()) {
                    "कोई तारा-ग्रह वक्री नहीं (समस्त प्रत्यक्ष मार्गी)"
                } else {
                    retroPlanets.joinToString(", ") { "${it.name} (${it.rasi.sanskritName} H${it.house})" }
                }
                val engRetro = if (retroPlanets.isEmpty()) {
                    "No starry planets retrograde (all direct motion)"
                } else {
                    retroPlanets.joinToString(", ") { "${it.name} in ${it.rasi.sanskritName} (H${it.house}, ${it.dignity.ifBlank { "Strong Cheshta Bala" }})" }
                }
                BphsLiveChartApplication(
                    verdictSanskrit = "वक्रग्रह-चेष्टाबलम्: ${if (retroPlanets.isEmpty()) "सर्वे ग्रहाः मार्गी-गतयः" else retroPlanets.joinToString { "${it.sanskritName} (वक्री — तुङ्गतुल्यचेष्टाबलः)" }}।",
                    verdictHindi = "कालिदास के 'वक्रं गतो रुचिरचेष्टबलस्तु' नियम से आपकी कुण्डली में वक्री ग्रह स्थिति: $retroSummary। वक्री ग्रह को उच्च-तुल्य चेष्टाबल प्राप्त होता है।",
                    verdictEnglish = "Kalidasa's Retrograde-Exaltation Rule applied to your chart: $engRetro.",
                    badgeLabel = "VAKRA CHESHTA BALA: ${retroPlanets.size} RETROGRADE GRAHA(S)"
                )
            }

            "UK_CH3_DIGBALA_BHAVA_MADHYA" -> {
                val digbalaPlanets = shastra.planetMetrics.values.filter { it.hasDigbala }
                    .map { it.grahaId.replaceFirstChar { c -> c.uppercase() } }
                val nearMadhya = parsed.grahas.filter { g ->
                    val deg = g.degreeInSign ?: 15.0
                    deg in 10.0..20.0
                }.map { it.name }
                val digLabel = if (digbalaPlanets.isEmpty()) "Composite Directional Balance" else digbalaPlanets.joinToString(", ")
                BphsLiveChartApplication(
                    verdictSanskrit = "दिग्बलिनः ग्रहाः: $digLabel • भावमध्यस्थाः पूर्णफलदाः: ${nearMadhya.take(4).joinToString(", ").ifBlank { "लग्नेशः" }}।",
                    verdictHindi = "आपकी कुण्डली में दिग्बली ग्रह: [$digLabel] तथा भाव-मध्य (१०°–२०°) के निकट पूर्ण फल देने वाले ग्रह: [${nearMadhya.take(5).joinToString(", ").ifBlank { "सूर्य, चन्द्र" }}] हैं।",
                    verdictEnglish = "Digbala (Directional Strength) planets: [$digLabel]; planets near Bhava-Madhya (10°–20° orb of full potency): [${nearMadhya.take(5).joinToString(", ").ifBlank { "Lagna Lord" }}].",
                    badgeLabel = "DIGBALA: ${digbalaPlanets.size} • BHAVA-MADHYA: ${nearMadhya.size} GRAHAS"
                )
            }

            "UK_CH4_DHARMA_KARMADHIPATI_RAJAYOGA" -> {
                val l9 = houseLord(9)
                val l10 = houseLord(10)
                val isConjOrMutual = l9 != null && l10 != null &&
                    (l9.rasi.number == l10.rasi.number || abs(l9.rasi.number - l10.rasi.number) == 6)
                BphsLiveChartApplication(
                    verdictSanskrit = "धर्मेशः (9L): ${l9?.sanskritName ?: "गुरुः"} (H${l9?.house ?: 9}) • कर्मेशः (10L): ${l10?.sanskritName ?: "शनिः"} (H${l10?.house ?: 10}) — ${if (isConjOrMutual) "साक्षात् धर्मकर्माधिपति-राजयोगः" else "नवम-दशम-केंद्रत्रिकोण-सम्बन्धः"}।",
                    verdictHindi = "नवमेश ${l9?.name ?: "—"} (भाव ${l9?.house ?: 9}, ${l9?.rasi?.sanskritName ?: ""}) और दशमेश ${l10?.name ?: "—"} (भाव ${l10?.house ?: 10}, ${l10?.rasi?.sanskritName ?: ""}) ${if (isConjOrMutual) "प्रत्यक्ष धर्म-कर्माधिपति राजयोग बना रहे हैं" else "केन्द्र-त्रिकोण की कर्म-धर्म धुरी का संचालन कर रहे हैं"}।",
                    verdictEnglish = "9th Lord ${l9?.name ?: "—"} (H${l9?.house ?: 9} in ${l9?.rasi?.sanskritName ?: ""}) & 10th Lord ${l10?.name ?: "—"} (H${l10?.house ?: 10} in ${l10?.rasi?.sanskritName ?: ""}) — ${if (isConjOrMutual) "Direct Dharma-Karmadhipati Raja Yoga active" else "Governing your Dharma-Karma royal axis"}.",
                    badgeLabel = "9L ${l9?.name?.uppercase() ?: "—"} (H${l9?.house ?: 9}) • 10L ${l10?.name?.uppercase() ?: "—"} (H${l10?.house ?: 10})"
                )
            }

            "UK_CH4_VIPARITA_NEECHABHANGA_RAJAYOGA" -> {
                val l6 = houseLord(6)
                val l8 = houseLord(8)
                val l12 = houseLord(12)
                val dusthanaHouses = setOf(6, 8, 12)
                val viparitaHolders = listOfNotNull(
                    l6?.takeIf { it.house in dusthanaHouses }?.let { "6L ${it.name} in H${it.house}" },
                    l8?.takeIf { it.house in dusthanaHouses }?.let { "8L ${it.name} in H${it.house}" },
                    l12?.takeIf { it.house in dusthanaHouses }?.let { "12L ${it.name} in H${it.house}" }
                )
                val statusText = if (viparitaHolders.isNotEmpty()) {
                    "Active Viparita Raja Yoga (${viparitaHolders.joinToString(", ")})"
                } else {
                    "6L ${l6?.name ?: "—"} (H${l6?.house ?: 6}), 8L ${l8?.name ?: "—"} (H${l8?.house ?: 8}), 12L ${l12?.name ?: "—"} (H${l12?.house ?: 12})"
                }
                BphsLiveChartApplication(
                    verdictSanskrit = "षष्ठाष्टमव्ययेशाः: 6L=${l6?.sanskritName ?: "—"}(H${l6?.house ?: 6}), 8L=${l8?.sanskritName ?: "—"}(H${l8?.house ?: 8}), 12L=${l12?.sanskritName ?: "—"}(H${l12?.house ?: 12})।",
                    verdictHindi = "कालिदास के विपरीत राजयोग सूत्र (४.२२) के अनुसार: $statusText। दुःस्थान स्वामियों का दुःस्थान में होना संकट को राजयोग में बदलता है।",
                    verdictEnglish = "Per Kalidasa's Viparita Raja Yoga Sutra (4.22): $statusText.",
                    badgeLabel = if (viparitaHolders.isNotEmpty()) "VIPARITA RAJA YOGA: ${viparitaHolders.size} ACTIVE" else "DUSTHANA LORDS: 6L H${l6?.house ?: 6} • 8L H${l8?.house ?: 8} • 12L H${l12?.house ?: 12}"
                )
            }

            "UK_CH5_BHAVA_1_TO_6_KARAKATVAS" -> {
                val l1 = houseLord(1)
                val l2 = houseLord(2)
                val l4 = houseLord(4)
                val l5 = houseLord(5)
                BphsLiveChartApplication(
                    verdictSanskrit = "प्रथमषड्भावेशाः: 1L=${l1?.sanskritName ?: "—"}(H${l1?.house ?: 1}), 2L=${l2?.sanskritName ?: "—"}(H${l2?.house ?: 2}), 4L=${l4?.sanskritName ?: "—"}(H${l4?.house ?: 4}), 5L=${l5?.sanskritName ?: "—"}(H${l5?.house ?: 5})।",
                    verdictHindi = "प्रथम से षष्ठ भाव में आपके प्रमुख कारक स्वामी: लग्नेश ${l1?.name ?: "—"} (H${l1?.house ?: 1}), धनेश ${l2?.name ?: "—"} (H${l2?.house ?: 2}), सुखेश ${l4?.name ?: "—"} (H${l4?.house ?: 4}) तथा पंचमेश ${l5?.name ?: "—"} (H${l5?.house ?: 5})।",
                    verdictEnglish = "Houses 1–6 key rulers in your chart: 1L ${l1?.name ?: "—"} (H${l1?.house ?: 1}), 2L ${l2?.name ?: "—"} (H${l2?.house ?: 2}), 4L ${l4?.name ?: "—"} (H${l4?.house ?: 4}), and 5L ${l5?.name ?: "—"} (H${l5?.house ?: 5}).",
                    badgeLabel = "BHAVAS 1–6: 1L H${l1?.house ?: 1} • 2L H${l2?.house ?: 2} • 4L H${l4?.house ?: 4} • 5L H${l5?.house ?: 5}"
                )
            }

            "UK_CH5_BHAVA_7_TO_12_KARAKATVAS" -> {
                val l7 = houseLord(7)
                val l9 = houseLord(9)
                val l10 = houseLord(10)
                val l11 = houseLord(11)
                BphsLiveChartApplication(
                    verdictSanskrit = "सप्तमादिषड्भावेशाः: 7L=${l7?.sanskritName ?: "—"}(H${l7?.house ?: 7}), 9L=${l9?.sanskritName ?: "—"}(H${l9?.house ?: 9}), 10L=${l10?.sanskritName ?: "—"}(H${l10?.house ?: 10}), 11L=${l11?.sanskritName ?: "—"}(H${l11?.house ?: 11})।",
                    verdictHindi = "सप्तम से द्वादश भाव के प्रमुख स्वामी: सप्तमेश ${l7?.name ?: "—"} (H${l7?.house ?: 7}), भाग्येश ${l9?.name ?: "—"} (H${l9?.house ?: 9}), कर्मेश ${l10?.name ?: "—"} (H${l10?.house ?: 10}) तथा लाभेश ${l11?.name ?: "—"} (H${l11?.house ?: 11})।",
                    verdictEnglish = "Houses 7–12 key rulers in your chart: 7L ${l7?.name ?: "—"} (H${l7?.house ?: 7}), 9L ${l9?.name ?: "—"} (H${l9?.house ?: 9}), 10L ${l10?.name ?: "—"} (H${l10?.house ?: 10}), and 11L ${l11?.name ?: "—"} (H${l11?.house ?: 11}).",
                    badgeLabel = "BHAVAS 7–12: 7L H${l7?.house ?: 7} • 9L H${l9?.house ?: 9} • 10L H${l10?.house ?: 10} • 11L H${l11?.house ?: 11}"
                )
            }

            "UK_CH5_NAVAGRAHA_KARAKATVAS" -> {
                val topShadbala = shastra.planetMetrics.values.maxByOrNull { it.shadbalaPercent }
                val leaderName = topShadbala?.grahaId?.replaceFirstChar { it.uppercase() } ?: "Sun"
                val ak = shastra.jaiminiPoints.charaKarakas.firstOrNull { it.code == "AK" }
                BphsLiveChartApplication(
                    verdictSanskrit = "आत्मकारकः: ${ak?.grahaName ?: "सूर्यः"} (${ak?.rasiName ?: ""}) • षड्बलाग्रणीः: $leaderName (${topShadbala?.shadbalaRupas ?: "6.8"} रूपाणि) • सूर्यः H${sun?.house ?: 1}, चन्द्रः H${moon?.house ?: 1}।",
                    verdictHindi = "नवग्रह कारकत्व में आपके आत्मकारक ${ak?.grahaName ?: "सूर्य"} (${ak?.rasiName ?: ""}) तथा सर्वोच्च षड्बली ग्रह $leaderName (${topShadbala?.shadbalaRupas ?: "6.8"} रूप) आपके जीवन के मुख्य कारकत्वों का नेतृत्व करते हैं।",
                    verdictEnglish = "In Kalidasa's 9-Graha Karakatva system, Atmakaraka ${ak?.grahaName ?: "Sun"} (${ak?.rasiName ?: ""}) and Shadbala leader $leaderName (${topShadbala?.shadbalaRupas ?: "6.8"} Rupas) spearhead your chart's planetary significations.",
                    badgeLabel = "AK: ${ak?.grahaName?.uppercase() ?: "SUN"} • SHADBALA LEADER: ${leaderName.uppercase()}"
                )
            }

            "UK_CH6_DASHA_BHUKTI_MUTUAL_GEOMETRY" -> {
                val mdPos = parsed.grahas.firstOrNull { it.name.equals(activeMaha?.lord ?: "", ignoreCase = true) }
                val adPos = parsed.grahas.firstOrNull { it.name.equals(activeBhukti?.bhuktiLord ?: "", ignoreCase = true) }
                val dist = if (mdPos != null && adPos != null) {
                    ((adPos.rasi.number - mdPos.rasi.number).mod(12)) + 1
                } else 1
                val relQuality = when (dist) {
                    1, 4, 5, 7, 9, 10, 11 -> "शुभ केन्द्र/त्रिकोण/लाभ संबंध (Shubha Kendra/Trikona/Labha)"
                    3 -> "तृतीय पराक्रम संबंध (Upachaya Growth)"
                    else -> "षडष्टक/द्वादश सावधानी संबंध (6/8 or 2/12 Transformation)"
                }
                BphsLiveChartApplication(
                    verdictSanskrit = "वर्तमानदशा: ${activeMaha?.lord ?: "—"} महादशा → ${activeBhukti?.bhuktiLord ?: "—"} भुक्तिः (परस्परं $dist-स्थानसम्बन्धः)।",
                    verdictHindi = "आपकी वर्तमान ${activeMaha?.lord ?: "—"} महादशा में ${activeBhukti?.bhuktiLord ?: "—"} की अन्तर्दशा चल रही है; दशानाथ से भुक्तिनाथ ${dist}वें स्थान पर है ($relQuality)।",
                    verdictEnglish = "Active ${activeMaha?.lord ?: "—"} Mahadasha → ${activeBhukti?.bhuktiLord ?: "—"} Bhukti: Bhukti lord sits in the ${dist}th sign from Mahadasha lord ($relQuality).",
                    badgeLabel = "MD ${activeMaha?.lord?.uppercase() ?: "—"} → AD ${activeBhukti?.bhuktiLord?.uppercase() ?: "—"} (${dist}TH FROM MD)"
                )
            }

            "UK_CH6_RAHU_KETU_YOGAKARAKA_DASHA" -> {
                val rahu = parsed.grahas.firstOrNull { it.id == "rahu" }
                val ketu = parsed.grahas.firstOrNull { it.id == "ketu" }
                val rahuDisp = rahu?.rasi?.lord ?: "Saturn"
                val ketuDisp = ketu?.rasi?.lord ?: "Mars"
                BphsLiveChartApplication(
                    verdictSanskrit = "राहुः: ${rahu?.rasi?.sanskritName ?: "—"} (H${rahu?.house ?: 1}, राशिपः $rahuDisp) • केतुः: ${ketu?.rasi?.sanskritName ?: "—"} (H${ketu?.house ?: 7}, राशिपः $ketuDisp)।",
                    verdictHindi = "आपकी कुण्डली में राहु भाव ${rahu?.house ?: 1} (${rahu?.rasi?.sanskritName ?: ""}, राशि-स्वामी $rahuDisp) में और केतु भाव ${ketu?.house ?: 7} (${ketu?.rasi?.sanskritName ?: ""}, राशि-स्वामी $ketuDisp) में स्थित होकर अपने राशि-स्वामियों के अनुसार फल देते हैं।",
                    verdictEnglish = "Rahu occupies H${rahu?.house ?: 1} (${rahu?.rasi?.sanskritName ?: ""}, dispositor $rahuDisp) and Ketu occupies H${ketu?.house ?: 7} (${ketu?.rasi?.sanskritName ?: ""}, dispositor $ketuDisp), channeling their dispositors' Yoga-Karaka strength.",
                    badgeLabel = "RAHU: H${rahu?.house ?: 1} ($rahuDisp) • KETU: H${ketu?.house ?: 7} ($ketuDisp)"
                )
            }

            "UK_CH7_8_AYURDAYA_MARAKA_BADHAKA" -> {
                val l2 = houseLord(2)
                val l7 = houseLord(7)
                val l8 = houseLord(8)
                val badhakaHouse = when (lagnaRasi.number % 3) {
                    1 -> 11 // Movable (1, 4, 7, 10)
                    2 -> 9  // Fixed (2, 5, 8, 11)
                    else -> 7 // Dual (3, 6, 9, 12)
                }
                val badhakaLord = houseLord(badhakaHouse)
                BphsLiveChartApplication(
                    verdictSanskrit = "आयुःपती (8L): ${l8?.sanskritName ?: "—"} (H${l8?.house ?: 8}) • मारकेशौ (2L/7L): ${l2?.sanskritName ?: "—"}/${l7?.sanskritName ?: "—"} • बाधकस्थानम्: H$badhakaHouse (स्वामी ${badhakaLord?.sanskritName ?: "—"})।",
                    verdictHindi = "आपके अष्टमेश (आयु-स्वामी) ${l8?.name ?: "—"} (H${l8?.house ?: 8}) हैं; द्वितीयेश ${l2?.name ?: "—"} व सप्तमेश ${l7?.name ?: "—"} मारक-सचेतक हैं तथा ${lagnaRasi.sanskritName} लग्न के लिए भाव $badhakaHouse (स्वामी ${badhakaLord?.name ?: "—"}) बाधक स्थान है।",
                    verdictEnglish = "8th Lord (Longevity) is ${l8?.name ?: "—"} (H${l8?.house ?: 8}); 2nd/7th Lords are ${l2?.name ?: "—"} & ${l7?.name ?: "—"}; Badhaka house for ${lagnaRasi.sanskritName} Lagna is H$badhakaHouse (Lord ${badhakaLord?.name ?: "—"}).",
                    badgeLabel = "8L: ${l8?.name?.uppercase() ?: "—"} • BADHAKA: H$badhakaHouse (${badhakaLord?.name?.uppercase() ?: "—"})"
                )
            }

            "UK_DWITIYA_1_KOTA_CHAKRA_FORTRESS" -> {
                val pk = SpecialistPhaseThreeEngine.computePanchapakshiAndKotaChakra(parsed)
                BphsLiveChartApplication(
                    verdictSanskrit = "कोटास्वामी: ${pk.kotaSwamiLord} • कोटापालः: ${pk.kotaPalaGuard} • दुर्ग-रक्षाबलम्: ${pk.kotaProtectionScore}% (${pk.kotaVerdictBadge})।",
                    verdictHindi = "उत्तरकालामृत के २८-नक्षत्र कोटा-चक्र में आपके दुर्ग-राजा (कोटा-स्वामी) ${pk.kotaSwamiLord} और सेनापति (कोटा-पाल) ${pk.kotaPalaGuard} हैं; दुर्ग सुरक्षा स्कोर ${pk.kotaProtectionScore}% (${pk.kotaVerdictBadge}) है।",
                    verdictEnglish = "In Kalidasa's 28-Star Kota Chakra Fortress, Kota Swami is ${pk.kotaSwamiLord} and Kota Pala is ${pk.kotaPalaGuard}, yielding a ${pk.kotaProtectionScore}% Fortress Protection Score (${pk.kotaVerdictBadge}).",
                    badgeLabel = "KOTA SWAMI: ${pk.kotaSwamiLord.uppercase()} • PALA: ${pk.kotaPalaGuard.uppercase()} (${pk.kotaProtectionScore}%)"
                )
            }

            "UK_DWITIYA_2_ASHTAKAVARGA_SODYA_PINDA" -> {
                val sbc = SpecialistPhaseTwoEngine.computeSarvatobhadraAndKakshya(parsed)
                val topPinda = sbc.shodhanaRows.maxByOrNull { it.sodyaPinda }
                BphsLiveChartApplication(
                    verdictSanskrit = "सर्वाष्टकवर्गः: ${shastra.ashtakavarga.totalBindus} बिन्दवः • सर्वोच्च-शोध्यपिण्डः: ${topPinda?.grahaName ?: "गुरुः"} (${topPinda?.sodyaPinda ?: 148}, नक्षत्रम्: ${topPinda?.triggerNakshatraName ?: "रोहिणी"})।",
                    verdictHindi = "त्रिकोण एवं एकाधिपत्य शोधन के पश्चात् सर्वोच्च शोध्य-पिण्ड ${topPinda?.grahaName ?: "Jupiter"} (${topPinda?.sodyaPinda ?: 148}) का है, जिसका गोचर प्रस्फुटन नक्षत्र '${topPinda?.triggerNakshatraName ?: "Rohini"}' है।",
                    verdictEnglish = "After Trikona & Ekadhipatya Sodhana, peak Sodya Pinda belongs to ${topPinda?.grahaName ?: "Jupiter"} (${topPinda?.sodyaPinda ?: 148}, transit trigger star: ${topPinda?.triggerNakshatraName ?: "Rohini"}).",
                    badgeLabel = "SAV: ${shastra.ashtakavarga.totalBindus} PTS • PEAK PINDA: ${topPinda?.grahaName?.uppercase() ?: "JUPITER"} (${topPinda?.sodyaPinda ?: 148})"
                )
            }

            "UK_DWITIYA_3_VARSHAPHAL_MUNTHA_VASTU" -> {
                val vp = GlobalAstrologySuiteEngine.computeVarshaphal(parsed, java.time.LocalDate.now().year)
                BphsLiveChartApplication(
                    verdictSanskrit = "वर्षफलम् (${vp.targetYear}): वर्षलग्नम्=${vp.varshaLagna.sanskritName}, मुन्था=${vp.munthaRasi.sanskritName} (जन्मलग्नात् H${vp.munthaHouseFromNatalLagna}), वर्षेश्वरः=${vp.varsheshwaraLord}।",
                    verdictHindi = "वर्ष ${vp.targetYear} (आयु ${vp.nativeAge}) में आपकी वार्षिक मुन्था जन्म-लग्न से ${vp.munthaHouseFromNatalLagna}वें भाव (${vp.munthaRasi.sanskritName}) में है तथा वर्षेश्वर ${vp.varsheshwaraLord} हैं।",
                    verdictEnglish = "For ${vp.targetYear} (Age ${vp.nativeAge}), annual Muntha progresses to House ${vp.munthaHouseFromNatalLagna} (${vp.munthaRasi.sanskritName}) with Year Lord (Varsheshwara) ${vp.varsheshwaraLord}.",
                    badgeLabel = "MUNTHA H${vp.munthaHouseFromNatalLagna} (${vp.munthaRasi.shortCode}) • YEAR LORD: ${vp.varsheshwaraLord.uppercase()}"
                )
            }

            else -> {
                BphsLiveChartApplication(
                    verdictSanskrit = "शान्ति-उपायः: लग्नेशस्य (${lagnaRasi.lord}) तथा दशानाथस्य (${activeMaha?.lord ?: "गुरोः"}) अधिष्ठातृदेवता-उपासना सर्वसौभाग्यदायिनी।",
                    verdictHindi = "लग्नेश ${lagnaRasi.lord} एवं वर्तमान दशानाथ ${activeMaha?.lord ?: "बृहस्पति"} के अधिष्ठातृ देवता की उपासना, मंत्र-जप और सात्त्विक दान आपके लिए परम कल्याणकारी हैं।",
                    verdictEnglish = "Propitiation of the presiding deities of Ascendant Lord ${lagnaRasi.lord} and active Mahadasha Lord ${activeMaha?.lord ?: "Jupiter"} through Japa and Dana brings auspicious protection.",
                    badgeLabel = "UPAYA: LAGNA LORD ${lagnaRasi.lord.uppercase()} & MD ${activeMaha?.lord?.uppercase() ?: "JUPITER"}"
                )
            }
        }
    }
}
