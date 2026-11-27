package com.example.data.model

import com.example.data.local.JatakaTattvaShlokaEntity
import kotlin.math.abs

enum class JatakaTattvaDomainFilter(val code: String, val title: String) {
    ALL("ALL", "All 16 Sutra Clusters"),
    SANJNA_SUTIKA_AYUS("SANJNA_SUTIKA_AYUS", "Sanjna, Sutika, Balarishta & Ayurdaya Sutras"),
    DHANA_SAHAJA_SUKHA("DHANA_SAHAJA_SUKHA", "Dhana (Koti-Pati), Sahaja & Sukha/Vahana Sutras"),
    PUTRA_ROGA_KALATRA("PUTRA_ROGA_KALATRA", "Putra-Buddhi, Roga-Nidana (Medical) & Vivaha Sutras"),
    BHAGYA_KARMA_VYAYA("BHAGYA_KARMA_VYAYA", "Bhagya, Karma-Jiva (Livelihood), Labha & Moksha Sutras"),
    RAJAYOGA_BHANGA_SUTRAS("RAJAYOGA_BHANGA_SUTRAS", "Raja-Yoga & Raja-Yoga-Bhanga Sutras"),
    STRI_JATAKA_DASHA_SUTRAS("STRI_JATAKA_DASHA_SUTRAS", "Stri-Jataka (Female Charts) & Dasha-Tattva Sutras")
}

/**
 * Canonical Trilingual (Sanskrit • Hindi • English) Corpus of Pandit Mahadeva Pathaka's
 * **Jataka Tattva (जातकतत्त्वम् — A Book on Birth Charts in Short Sutras by Mahadeva)**.
 *
 * Composed in 1872 CE (Vikrama Samvat 1929) in Ratlam by Acharya Mahadeva Pathaka (son of Srikantha),
 * *Jataka Tattva* is celebrated across all schools of Indian astrology for distilling vast Parashari
 * and Tajika horoscopic rules into crisp, crystalline **aphoristic Sanskrit Sutras (अल्पाक्षर-सूत्रशैली)**
 * organized across **Five Canonical Tattvas (पञ्च-तत्त्वानि)**:
 * 1. **प्रथमः संज्ञातत्त्वः (*Sanjna Tattva*)** — Astronomical & Astrological Definitions, Dignities, Friendships & Strengths
 * 2. **द्वितीयः सूतिकातत्त्वः (*Sutika Tattva*)** — Conception, Delivery Chamber, Twin Births & Balarishta Cancellation Sutras
 * 3. **तृतीयः प्रकीर्णतत्त्वः (*Prakirna Tattva*)** — Exhaustive 12-Bhava Sutras (A to L Vivekas), Medical Diagnostics, Livelihood & Raja-Yoga / Raja-Yoga-Bhanga Sutras
 * 4. **चतुर्थः स्त्रीजातकतत्त्वः (*Stri-Jataka Tattva*)** — Female Horoscopy, Trimshamsa (D-30) & Queenly Yogas in Short Sutras
 * 5. **पञ्चमः दशातत्त्वः (*Dasha Tattva*)** — Aphoristic Laws of Planetary Periods (Mahadasha & Antardasha) & Gochara Timing
 */
object JatakaTattvaCanonicalCorpus {

    fun getSeedVerses(): List<JatakaTattvaShlokaEntity> = listOf(
        // =========================================================================================
        // 1. TATTVA I • SANJNA TATTVA (PART I): INVOCATION, RASI-GRAHA SWABHAVA & DIGNITY SUTRAS
        // =========================================================================================
        JatakaTattvaShlokaEntity(
            id = 1L,
            tattvaCode = "SANJNA_SUTIKA_TATTVA",
            chapterNumber = 1,
            verseReference = "Tattva I (Sanjna Tattva) • Sutras 1–38",
            domainCategory = "SANJNA_SUTIKA_AYUS",
            titleSanskrit = "१. संज्ञातत्त्वः (पूर्वभागः) — मङ्गलाचरणं राशि-ग्रहस्वभाव-उच्चमूलत्रिकोणसूत्राणि च",
            titleHindi = "तत्त्व १ (संज्ञा-तत्त्व • पूर्वार्ध): मंगलाचरण, राशि-ग्रह स्वभाव, उच्च-नीच एवं पंचधा मैत्री सूत्र",
            titleEnglish = "Tattva I (Sanjna Tattva • Part I): Invocation, Rasi-Graha Natures, Exaltation & 5-Fold Friendship Sutras",
            shlokaSanskrit = """
                श्रीगणेशं नमस्कृत्य भास्करं च गुरुं तथा ।
                महादेवेन विदुषा क्रियते जातकतत्त्वकम् ॥ १.१ ॥
                सूत्रम् १: कालात्मा दिनकृन्मनस्तुहिनगुः सत्त्वं कुजो ज्ञो वचो
                जीवो ज्ञानसुखे सितश्च मदनो दुःखं दिनेशात्मजः ।
                सूत्रम् २: अजे रविः १०, वृषे चन्द्रः ३, मकरे कुजः २८, कन्यायां बुधः १५,
                कर्के गुरुः ५, मीने शुक्रः २७, तुलायां शनिः २० परमोच्चाः ॥
                सूत्रम् ३: द्वादशचतुर्थराश्योः कुजः, सप्तमे शनिः, दशमे गुरुः,
                तृतीयैकादशयोः सर्वेऽपि पूर्णदृष्ट्या पश्यन्ति ॥
                
                IAST: śrīgaṇeśaṃ namaskṛtya bhāskaraṃ ca guruṃ tathā |
                mahādevena viduṣā kriyate jātakattvakam || 1.1 ||
                Sūtra 1: kālātmā dinakṛnmanastuhinaguḥ sattvaṃ kujo jño vaco
                jīvo jñānasukhe sitaśca madano duḥkhaṃ dineśātmajaḥ |
                Sūtra 2: aje raviḥ 10, vṛṣe candraḥ 3, makare kujaḥ 28, kanyāyāṃ budhaḥ 15,
                karke guruḥ 5, mīne śukraḥ 27, tulāyāṃ śaniḥ 20 paramoccāḥ ||
            """.trimIndent(),
            arthHindi = """
                भावार्थ (हिन्दी): आचार्य महादेव पाठक श्रीगणेश, भगवान सूर्य और गुरु को प्रणाम कर 'अल्पाक्षर-सूत्रशैली' में 'जातकतत्त्व' का प्रणयन करते हैं—
                • सूत्र १ (कालपुरुष के अंग व ग्रह-स्वरूप): कालपुरुष की आत्मा सूर्य है, मन चन्द्रमा है, पराक्रम/सत्त्व मंगल है, वाणी बुध है, ज्ञान और सुख बृहस्पति हैं, काम/सौन्दर्य शुक्र है तथा दुःख एवं आयु-अनुशासन शनि है।
                • सूत्र २ (परमोच्च अंश): मेष के १०° पर सूर्य, वृषभ के ३° पर चन्द्रमा, मकर के २८° पर मंगल, कन्या के १५° पर बुध, कर्क के ५° पर गुरु, मीन के २७° पर शुक्र तथा तुला के २०° पर शनि परमोच्च (Deep Exaltation) होते हैं; इससे ठीक सप्तम राशि में उन्हीं अंशों पर परमनीच होते हैं।
                • सूत्र ३ (तात्कालिक व पंचधा मैत्री): जिस ग्रह से कोई ग्रह २, ३, ४, १०, ११ या १२वें स्थान पर हो वह तात्कालिक मित्र होता है; नैसर्गिक व तात्कालिक मैत्री के योग से अधिमित्र, मित्र, सम, शत्रु और अधिशत्रु—यह पंचधा मैत्री सिद्ध होती है।
            """.trimIndent(),
            meaningEnglish = """
                Authoritative Translation & Commentary: Pandit Mahadeva Pathaka opens *Jataka Tattva* by bowing to Lord Ganesha, Surya, and the Preceptor, establishing his signature short-Sutra style:
                • **Sutra 1 (Planetary Archetypes)**: The Sun is the Soul of *Kalapurusha*, the Moon is the Mind, Mars is Martial Vigor (*Sattva*), Mercury is Speech, Jupiter is Wisdom and Happiness, Venus is Desire/Grace, and Saturn is Sorrow and Stoic Endurance.
                • **Sutra 2 (Exact Deep Exaltation Degrees)**: Sun at 10° Aries, Moon at 3° Taurus, Mars at 28° Capricorn, Mercury at 15° Virgo, Jupiter at 5° Cancer, Venus at 27° Pisces, and Saturn at 20° Libra attain *Paramochcha* (deepest exaltation); 180° opposite lies *Paramaneecha* (deepest debilitation).
                • **Sutra 3 (Panchadha Maitri)**: Combining natural (*Naisargika*) friendship with temporary (*Tatkalika*) friendship (planets in houses 2, 3, 4, 10, 11, 12 from each other) yields the 5-fold compound relationship matrix.
            """.trimIndent(),
            chartRuleKey = "JT_TATTVA1_SANJNA_DIGNITIES"
        ),

        // =========================================================================================
        // 2. TATTVA I • SANJNA TATTVA (PART II): SHADBALA, BHAVA-SANDHI & HOUSE SIGNIFICATION SUTRAS
        // =========================================================================================
        JatakaTattvaShlokaEntity(
            id = 2L,
            tattvaCode = "SANJNA_SUTIKA_TATTVA",
            chapterNumber = 2,
            verseReference = "Tattva I (Sanjna Tattva) • Sutras 39–76",
            domainCategory = "SANJNA_SUTIKA_AYUS",
            titleSanskrit = "२. संज्ञातत्त्वः (उत्तरभागः) — षड्बल-भावसन्धि-द्वादशभावकारकत्वसूत्राणि",
            titleHindi = "तत्त्व १ (संज्ञा-तत्त्व • उत्तरार्ध): षड्बल, भाव-संधि निषेध एवं द्वादश भाव कारकत्व सूत्र",
            titleEnglish = "Tattva I (Sanjna Tattva • Part II): Shadbala, Bhava-Sandhi & Twelve-House Signification Sutras",
            shlokaSanskrit = """
                सूत्रम् ४०: स्थानदिग्कालचेष्टादृग्निसर्गैर्बलं षड्विधम् ।
                सूत्रम् ४४: भावमध्यादतिक्रान्तः सन्धिस्थो निष्फलो ग्रहः ।
                सूत्रम् ५०: तनु-धन-सहज-सुख-सुत-रिपु-जाया-मृत्यु-धर्म-कर्म-लाभ-व्ययाः क्रमाद् भावाः ।
                सूत्रम् ५५: यो यो भावः स्वामिदृष्टो युतो वा सौम्यैर्वा स्यात् तस्य तस्य प्रवृद्धिः ।
                पापैरेवं तस्य भावस्य हानिर्निर्दिष्टव्या सूत्रतः पण्डितेन ॥
                
                IAST: Sūtra 40: sthānadigkālaceṣṭādṛgnisargairbalaṃ ṣaḍvidham |
                Sūtra 44: bhāvamadhyādatikrāntaḥ sandhistho niṣphalo grahaḥ |
                Sūtra 50: tanu-dhana-sahaja-sukha-suta-ripu-jāyā-mṛtyu-dharma-karma-lābha-vyayāḥ kramād bhāvāḥ |
                Sūtra 55: yo yo bhāvaḥ svāmidṛṣṭo yuto vā saumyairvā syāt tasya tasya pravṛddhiḥ |
                pāpairevaṃ tasya bhāvasya hānirnirdiṣṭavyā sūtrataḥ paṇḍitena ||
            """.trimIndent(),
            arthHindi = """
                भावार्थ (हिन्दी): संज्ञा-तत्त्व के उत्तरार्ध में महादेव पाठक ग्रह-बल और भाव-विचार के मूलभूत सूत्र देते हैं—
                • सूत्र ४० (षड्बल): स्थानबल, दिग्बल, कालबल, चेष्टाबल, दृग्बल और नैसर्गिक बल—इन छह अंगों से युक्त ग्रह 'षड्बली' कहलाता है।
                • सूत्र ४४ (भाव-मध्य बनाम भाव-संधि): भाव के मध्य बिन्दु (Bhava-Madhya) पर स्थित ग्रह पूर्ण फल देता है, किंतु भाव-संधि (Bhava-Sandhi) में पड़ा हुआ ग्रह उच्च या स्वगृही होने पर भी निष्फल हो जाता है।
                • सूत्र ५५ (भाव-वृद्धि का सार्वभौम सूत्र): जो-जो भाव अपने स्वामी से युक्त या दृष्ट हो, अथवा शुभ ग्रहों (गुरु, शुक्र, शुभ बुध, पूर्ण चन्द्र) से युक्त या दृष्ट हो, उस-उस भाव की निश्चित वृद्धि होती है; इसके विपरीत पाप ग्रहों से पीड़ित व स्वामिरहित भाव की हानि होती है।
            """.trimIndent(),
            meaningEnglish = """
                Authoritative Translation & Commentary: Mahadeva Pathaka condenses the entire mechanics of house evaluation into four foundational Sutras:
                • **Sutra 40 (Six-Fold Strength)**: Positional (*Sthana*), Directional (*Dig*), Temporal (*Kala*), Motional (*Cheshta*), Aspectual (*Drig*), and Natural (*Naisargika*) strengths constitute *Shadbala*.
                • **Sutra 44 (The Bhava-Sandhi Axiom)**: A planet at the cuspal midpoint (*Bhava-Madhya*) yields full fruit; a planet at the house junction (*Bhava-Sandhi*) becomes fruitless even if exalted.
                • **Sutra 55 (Universal Law of Bhava Prosperity)**: Whichever house is conjoined with or aspected by its own lord or by natural benefics flourishes; whichever house is afflicted by malefics and devoid of its lord's glance suffers depletion.
            """.trimIndent(),
            chartRuleKey = "JT_TATTVA1_SHADBALA_BHAVA_VRIDDHI"
        ),

        // =========================================================================================
        // 3. TATTVA II • SUTIKA TATTVA (PART I): BIRTH CHAMBER, CORD COILING & FATHER AT BIRTH
        // =========================================================================================
        JatakaTattvaShlokaEntity(
            id = 3L,
            tattvaCode = "SANJNA_SUTIKA_TATTVA",
            chapterNumber = 3,
            verseReference = "Tattva II (Sutika Tattva) • Sutras 1–42",
            domainCategory = "SANJNA_SUTIKA_AYUS",
            titleSanskrit = "३. सूतिकातत्त्वः (पूर्वभागः) — प्रसवगृह-नालवेष्टन-परोक्षपितृजन्मसूत्राणि",
            titleHindi = "तत्त्व २ (सूतिका-तत्त्व • पूर्वार्ध): प्रसूति-कक्ष, नाल-वेष्टन, यमल-जन्म एवं परोक्ष-पितृ सूत्र",
            titleEnglish = "Tattva II (Sutika Tattva • Part I): Birth Chamber, Umbilical Cord, Twin Birth & Absent-Father Sutras",
            shlokaSanskrit = """
                सूत्रम् १: लग्नेन्द्वोरन्तरगतैर्ग्रहैः सूतिकागृहे परिचारिकाः ।
                सूत्रम् ८: राहुयुते लग्ने त्रिभागगे वा नालवेष्टितो जातः ।
                सूत्रम् १४: लग्नमपश्यति चन्द्रे चरगते वा परोक्षपितृको जातः ।
                सूत्रम् १९: रविस्तैलम्, इन्दुः पात्रम्, लग्नं वर्तिः, चरगते चन्द्रे चलद्दीपः ।
                सूत्रम् २५: द्विदेहगैर्द्व्यादिग्रहैर्द्विदेहलग्ने यमलजन्म ॥
                
                IAST: Sūtra 1: lagnendvorantaragatairgrahaiḥ sūtikāgṛhe paricārikāḥ |
                Sūtra 8: rāhuyute lagne tribhāgage vā nālaveṣṭito jātaḥ |
                Sūtra 14: lagnamapaśyati candre caragate vā parokṣapitṛko jātaḥ |
                Sūtra 19: ravistailam, induḥ pātram, lagnaṃ vartiḥ, caragate candre caladdīpaḥ |
                Sūtra 25: dvidehagairdvyādigrahairdvidehalagne yamalajanma ||
            """.trimIndent(),
            arthHindi = """
                भावार्थ (हिन्दी): द्वितीय 'सूतिका-तत्त्व' में आचार्य महादेव जन्म-कक्ष एवं नवजात शिशु के अद्भुत परीक्षणात्मक सूत्र प्रस्तुत करते हैं—
                • सूत्र १: लग्न और चन्द्रमा के मध्य जितने ग्रह स्थित हों, प्रसव के समय सूतिका-गृह में उतनी ही परिचारिकाएँ (दाई/सहायिकाएँ) उपस्थित होती हैं।
                • सूत्र ८ (नाल-वेष्टन सूत्र): यदि लग्न में राहु हो अथवा लग्न अलिगोचर/द्रेष्काण-विशेष (सर्प द्रेष्काण) में पापयुक्त हो, तो जन्म के समय शिशु के कण्ठ या अंग पर गर्भ-नाल लिपटी (Umbilical Cord Coiling) होती है।
                • सूत्र १४ (परोक्ष-पितृ जन्म): यदि चन्द्रमा लग्न को न देखता हो और सूर्य चर राशि में या १०/९ से दूरस्थ हो, तो शिशु का जन्म पिता की अनुपस्थिति (प्रवास) में होता है।
                • सूत्र १९ (प्रसव-दीपक सूत्र): सूर्य दीपक का तेल है, चन्द्रमा पात्र (दिया) है और लग्न बत्ती (वर्ति) है—इनकी अंश-मात्रा से प्रसव-कक्ष के दीपक की स्थिति जानी जाती है।
            """.trimIndent(),
            meaningEnglish = """
                Authoritative Translation & Commentary: In the *Sutika Tattva*, Mahadeva Pathaka provides empirical verification Sutras used by traditional jyotishis to verify the accuracy of the recorded birth time:
                • **Sutra 1 (Attendants at Birth)**: The number of planets situated between the Ascendant and the Moon indicates the number of midwives/attendants inside the delivery room.
                • **Sutra 8 (Nala-Veshtana — Umbilical Cord Coiling)**: Rahu in the Ascendant or malefics in a *Sarpa Drekkana* indicate that the newborn was born with the umbilical cord wrapped around the neck or torso.
                • **Sutra 14 (Father Away at Birth)**: When the Moon does not aspect the Ascendant and the Sun occupies a movable sign away from the 10th/4th axis, the child is born while the father is away from home.
                • **Sutra 19 (The Delivery Lamp)**: The Sun signifies the oil, the Moon the lamp vessel, and the Ascendant the wick.
            """.trimIndent(),
            chartRuleKey = "JT_TATTVA2_SUTIKA_BIRTH_CHAMBER"
        ),

        // =========================================================================================
        // 4. TATTVA II • SUTIKA TATTVA (PART II): BALARISHTA & SADYO-RAKSHA (VITALITY SHIELD) SUTRAS
        // =========================================================================================
        JatakaTattvaShlokaEntity(
            id = 4L,
            tattvaCode = "SANJNA_SUTIKA_TATTVA",
            chapterNumber = 4,
            verseReference = "Tattva II (Sutika Tattva) • Sutras 43–95",
            domainCategory = "SANJNA_SUTIKA_AYUS",
            titleSanskrit = "४. सूतिकातत्त्वः (उत्तरभागः) — बालारिष्ट-तद्भङ्ग-सद्योरक्षासूत्राणि",
            titleHindi = "तत्त्व २ (सूतिका-तत्त्व • उत्तरार्ध): बालारिष्ट एवं अरिष्ट-भंग (सद्यो-रक्षा कवच) के सूत्र",
            titleEnglish = "Tattva II (Sutika Tattva • Part II): Balarishta & Instantaneous Vitality Shield (Arishta-Bhanga) Sutras",
            shlokaSanskrit = """
                सूत्रम् ४५: षष्ठाष्टमरिःफगश्चन्द्रः पापदृष्टो बालारिष्टकृत् ।
                सूत्रम् ६२: बली लग्नपतिः केन्द्रे शुभैर्दृष्टो ध्रुवं रक्षेत् ।
                सूत्रम् ६५: जीवो वा भार्गवो वापि केन्द्रे कोणेऽथवा स्थितः ।
                ध्वान्तं भानुरिवोग्रं हि बालारिष्टं विनाशयेत् ॥
                सूत्रम् ७०: पूर्णचन्द्रः सुहृद्भागे सर्वारिष्टविनाशनः ॥
                
                IAST: Sūtra 45: ṣaṣṭhāṣṭamariḥphagaścandraḥ pāpadṛṣṭo bālāriṣṭakṛt |
                Sūtra 62: balī lagnapatiḥ kendre śubhairdṛṣṭo dhruvaṃ rakṣet |
                Sūtra 65: jīvo vā bhārgavo vāpi kendre koṇe'thavā sthitaḥ |
                dhvāntaṃ bhānurivograṃ hi bālāriṣṭaṃ vināśayet ||
                Sūtra 70: pūrṇacandraḥ suhṛdbhāge sarvāriṣṭavināśanaḥ ||
            """.trimIndent(),
            arthHindi = """
                भावार्थ (हिन्दी): आचार्य महादेव बालारिष्ट एवं उसके तात्कालिक निवारण (अरिष्ट-भंग) के अमोघ सूत्र देते हैं—
                • सूत्र ४५: ६, ८ या १२वें भाव में क्षीण चन्द्रमा यदि पाप ग्रहों से दृष्ट हो और शुभ दृष्टि से रहित हो, तो प्रारंभिक बाल्यकाल में स्वास्थ्य-संकट (बालारिष्ट) उत्पन्न करता है।
                • सूत्र ६२ (लग्नेश कवच): यदि लग्नेश बलवान होकर केन्द्र (१, ४, ७, १०) में स्थित हो और शुभ ग्रहों से दृष्ट हो, तो वह निश्चय ही शिशु की रक्षा करता है।
                • सूत्र ६५ (गुरु-शुक्र महाकवच): देवगुरु बृहस्पति अथवा शुक्र यदि बलवान होकर किसी भी केन्द्र या त्रिकोण में बैठें, तो वे जैसे सूर्य घोर अंधकार को नष्ट कर देता है, वैसे ही समस्त अरिष्टों को भस्म कर दीर्घायु प्रदान करते हैं।
                • सूत्र ७०: शुक्ल पक्ष का बली चन्द्रमा मित्र के वर्ग में स्थित होकर समस्त अरिष्टों का नाश करता है।
            """.trimIndent(),
            meaningEnglish = """
                Authoritative Translation & Commentary: Mahadeva Pathaka pairs every vulnerability Sutra with its overriding **Arishta-Bhanga** (vitality cancellation) Sutra:
                • **Sutra 45**: A waning Moon in the 6th, 8th, or 12th house aspected only by malefics tests early-childhood health.
                • **Sutra 62 (Lagna-Pati Shield)**: A strong Ascendant Lord positioned in a Kendra (1st, 4th, 7th, 10th) and aspected by benefics guarantees protection.
                • **Sutra 65 (Jupiter/Venus Sun-Like Cancellation)**: Just as the rising Sun dispels pitch darkness, a strong Jupiter or Venus in an angle or trine single-handedly destroys all *Balarishta* afflictions.
                • **Sutra 70**: A waxing Moon in a friendly division neutralizes all early health obstacles.
            """.trimIndent(),
            chartRuleKey = "JT_TATTVA2_BALARISHTA_BHANGA"
        ),

        // =========================================================================================
        // 5. TATTVA III • PRAKIRNA TATTVA (VIVEKA A): TANU & AYURDAYA SUTRAS (1ST & 8TH HOUSES)
        // =========================================================================================
        JatakaTattvaShlokaEntity(
            id = 5L,
            tattvaCode = "PRAKIRNA_BHAVA_TATTVA",
            chapterNumber = 5,
            verseReference = "Tattva III (Prakirna Tattva) • Viveka 1 (A) • Sutras A.1–A.86",
            domainCategory = "SANJNA_SUTIKA_AYUS",
            titleSanskrit = "५. प्रकीर्णतत्त्वः (तनु-आयुर्दायविवेकः) — देहसौख्य-कीर्ति-शतायुःसूत्राणि",
            titleHindi = "तत्त्व ३ (प्रकीर्ण-तत्त्व • विवेक १): तनु भाव, आरोग्य, यश एवं पूर्णायु-शतायु सूत्र",
            titleEnglish = "Tattva III (Prakirna • Viveka 1): First House, Bodily Vigor, Fame & Centenarian Longevity Sutras",
            shlokaSanskrit = """
                सूत्रम् A.१: लग्नेशे बलिनि केन्द्रे कोणे वा देहसौख्यं कीर्तिश्च ।
                सूत्रम् A.१२: लग्ने गुरौ शुक्रे वा तेजस्वी कान्तिमान् बहुमान्यः ।
                सूत्रम् A.३५: अष्टमेशे स्वोच्चमित्रभे केन्द्रे वा दीर्घायुः ।
                सूत्रम् A.४२: लग्नाष्टमपयोर्मैत्रे केन्द्रे सौम्येषु पूर्णमायुः ।
                सूत्रम् A.५०: केन्द्रे बृहस्पतौ लग्नेशे बलिनि शतायुर्भवति ॥
                
                IAST: Sūtra A.1: lagneśe balini kendre koṇe vā dehasaukhyaṃ kīrtiśca |
                Sūtra A.12: lagne gurau śukre vā tejasvī kāntimān bahumānyaḥ |
                Sūtra A.35: aṣṭameśe svoccamitrabhe kendre vā dīrghāyuḥ |
                Sūtra A.42: lagnāṣṭamapayormaitre kendre saumyeṣu pūrṇamāyuḥ |
                Sūtra A.50: kendre bṛhaspatau lagneśe balini śatāyurbhavati ||
            """.trimIndent(),
            arthHindi = """
                भावार्थ (हिन्दी): तृतीय 'प्रकीर्ण-तत्त्व' के प्रथम विवेक (तनु-विवेक) में महादेव पाठक संक्षिप्त सूत्रों में व्यक्तित्व एवं आयु का निर्णय करते हैं—
                • सूत्र A.१: लग्नेश बलवान होकर केन्द्र (१, ४, ७, १०) या त्रिकोण (५, ९) में हो, तो जातक को उत्तम शारीरिक आरोग्य, ओज और समाज में स्थायी यश प्राप्त होता है।
                • सूत्र A.१२: लग्न में गुरु या शुक्र स्थित हो, तो जातक तेजस्वी, आकर्षक कान्ति से युक्त और राज-समाज में बहुमान्य होता है।
                • सूत्र A.३५ एवं A.४२ (दीर्घायु व पूर्णायु सूत्र): अष्टमेश स्वराशि, उच्च या मित्र राशि में हो तथा लग्नेश और अष्टमेश में परस्पर मैत्री हो और केन्द्र में शुभ ग्रह हों, तो जातक पूर्णायु (७५–१०० वर्ष) भोगता है।
                • सूत्र A.५० (शतायु सूत्र): केन्द्र में बृहस्पति हो और लग्नेश पूर्ण बली हो, तो जातक शतायु (१०० वर्ष की दीर्घायु वाला) होता है।
            """.trimIndent(),
            meaningEnglish = """
                Authoritative Translation & Commentary: Opening the *Prakirna Tattva*, Mahadeva Pathaka lays down crisp Sutras on the 1st and 8th houses:
                • **Sutra A.1**: When the Ascendant Lord is strong in a Kendra or Trikona, the native enjoys robust physical health, charisma, and wide renown.
                • **Sutra A.12**: Jupiter or Venus in the Ascendant makes the native radiant, magnetic, and honored by leaders.
                • **Sutras A.35 & A.42 (Purnayu Longevity)**: When the 8th lord occupies its own, exaltation, or friendly sign, and the 1st and 8th lords are friendly while benefics occupy the angles, full longevity (*Purnayu*) is assured.
                • **Sutra A.50 (Shatayu Centenarian Sutra)**: Jupiter in a Kendra combined with a powerful Lagna Lord confers a centenarian life span.
            """.trimIndent(),
            chartRuleKey = "JT_TATTVA3_TANU_AYURDAYA_SUTRAS"
        ),

        // =========================================================================================
        // 6. TATTVA III • PRAKIRNA TATTVA (VIVEKA B): DHANA, KOTI-PATI & VAK-SIDDHI SUTRAS (2ND HOUSE)
        // =========================================================================================
        JatakaTattvaShlokaEntity(
            id = 6L,
            tattvaCode = "PRAKIRNA_BHAVA_TATTVA",
            chapterNumber = 6,
            verseReference = "Tattva III (Prakirna Tattva) • Viveka 2 (B) • Sutras B.1–B.92",
            domainCategory = "DHANA_SAHAJA_SUKHA",
            titleSanskrit = "६. प्रकीर्णतत्त्वः (धन-वाक्-विवेकः) — कोटिपति-अनायासधन-वाक्सिद्धिसूत्राणि",
            titleHindi = "तत्त्व ३ (प्रकीर्ण-तत्त्व • विवेक २): कोटिपति धन-योग, अनायास लक्ष्मी एवं वाक्-सिद्धि सूत्र",
            titleEnglish = "Tattva III (Prakirna • Viveka 2): Multi-Millionaire (Koti-Pati) Wealth, Effortless Gains & Eloquence Sutras",
            shlokaSanskrit = """
                सूत्रम् B.१: धनेशे लाभगे लाभेशे धनगे तौ वा केन्द्रे कोणे महद्धनम् ।
                सूत्रम् B.१४: लग्नधनेशलाभेशाः स्वोच्चमित्रभे कोटिपयो भवन्ति ।
                सूत्रम् B.२२: पञ्चमस्थे धनेशे लाभस्थे गुरौ चन्द्रे वा अनायासधनागमः ।
                सूत्रम् B.३८: वाक्पतौ बुधे गुरौ वा बलिनी वाग्मी सभाजेता पण्डितः ।
                सूत्रम् B.५१: धनस्थे शुक्रे सौम्ययुते रत्नसुवर्णकोशवान् ॥
                
                IAST: Sūtra B.1: dhaneśe lābhage lābheśe dhanage tau vā kendre koṇe mahaddhanam |
                Sūtra B.14: lagnadhaneśalābheśāḥ svoccamitrabhe koṭīśvaro bhavati |
                Sūtra B.22: pañcamasthe dhaneśe lābhasthe gurau candre vā anāyāsadhanāgamaḥ |
                Sūtra B.38: vākpatau budhe gurau vā balinī vāgmī sabhājetā paṇḍitaḥ |
                Sūtra B.51: dhanasthe śukre saumyayute ratnasuvarṇakośavān ||
            """.trimIndent(),
            arthHindi = """
                भावार्थ (हिन्दी): द्वितीय 'धन-विवेक' में आचार्य महादेव कोष-वृद्धि और वाणी के अत्यंत सटीक सूत्र देते हैं—
                • सूत्र B.१ (धन-लाभ परिवर्तन सूत्र): धनेश (2nd Lord) ११वें भाव में और लाभेश (11th Lord) २रे भाव में हो, अथवा दोनों केन्द्र या त्रिकोण में युक्त हों, तो महाधन की प्राप्ति होती है।
                • सूत्र B.१४ (कोटिपति सूत्र): लग्नेश (1L), धनेश (2L) और लाभेश (11L)—ये तीनों यदि स्वराशि, उच्च राशि या मित्र क्षेत्र में बलवान हों, तो जातक 'कोटिपति' (अत्यन्त धनाढ्य उद्योगपति/कोषाध्यक्ष) होता है।
                • सूत्र B.२२ (अनायास धन सूत्र): धनेश पंचम भाव में हो और एकादश भाव में गुरु या चन्द्रमा हो, तो जातक को अल्प प्रयास से ही प्रभूत धन की प्राप्ति होती है।
                • सूत्र B.३८ (वाग्मी-पण्डित सूत्र): द्वितीयेश बुध या गुरु होकर बली हो, तो जातक विद्वत्-सभाओं को जीतने वाला प्रभावशाली वक्ता (Orator) और शास्त्रज्ञ होता है।
            """.trimIndent(),
            meaningEnglish = """
                Authoritative Translation & Commentary: Viveka B of *Prakirna Tattva* contains Mahadeva Pathaka's celebrated aphorisms on wealth accumulation (*Dhana*) and eloquence (*Vak*):
                • **Sutra B.1 (2nd–11th Exchange)**: When the 2nd lord occupies the 11th and the 11th lord occupies the 2nd, or both conjoin in an angle or trine, immense wealth is generated.
                • **Sutra B.14 (Koti-Pati Millionaire Sutra)**: When the lords of the 1st, 2nd, and 11th houses simultaneously occupy their own, exaltation, or friendly signs, the native becomes a *Koti-Pati* (lord of tens of millions).
                • **Sutra B.22 (Effortless Wealth)**: The 2nd lord in the 5th house while Jupiter or the Moon occupies the 11th brings effortless, compounding streams of wealth.
                • **Sutra B.38 (Master Orator Sutra)**: When the 2nd lord is Mercury or Jupiter in strength, the native becomes an eloquent scholar who commands assemblies.
            """.trimIndent(),
            chartRuleKey = "JT_TATTVA3_DHANA_KOTIPATI_SUTRAS"
        ),

        // =========================================================================================
        // 7. TATTVA III • PRAKIRNA TATTVA (VIVEKA C): SAHAJA, VIKRAMA & SIBLINGS SUTRAS (3RD HOUSE)
        // =========================================================================================
        JatakaTattvaShlokaEntity(
            id = 7L,
            tattvaCode = "PRAKIRNA_BHAVA_TATTVA",
            chapterNumber = 7,
            verseReference = "Tattva III (Prakirna Tattva) • Viveka 3 (C) • Sutras C.1–C.46",
            domainCategory = "DHANA_SAHAJA_SUKHA",
            titleSanskrit = "७. प्रकीर्णतत्त्वः (भ्रातृ-पराक्रमविवेकः) — सहोदरसङ्ख्या-शौर्य-कण्ठसूत्राणि",
            titleHindi = "तत्त्व ३ (प्रकीर्ण-तत्त्व • विवेक ३): तृतीय भाव, भ्रातृ-सुख, शौर्य एवं स्वोपार्जित उत्कर्ष सूत्र",
            titleEnglish = "Tattva III (Prakirna • Viveka 3): Third House, Siblings, Heroic Valor & Self-Made Enterprise Sutras",
            shlokaSanskrit = """
                सूत्रम् C.१: तृतीयेशे कुजे च बलिनि भ्रातृमान् शूरश्च ।
                सूत्रम् C.१०: तृतीये पापाः पराक्रमवृद्धिकराः, सौम्याः सहोदरसुखदाः ।
                सूत्रम् C.१८: तृतीयेशे केन्द्रे लाभे वा स्वभुजार्जितैश्वर्यः ।
                सूत्रम् C.२९: तृतीये शुक्रे बुधे वा सङ्गीतकाव्यकलाकुशलः सुकण्ठः ॥
                
                IAST: Sūtra C.1: tṛtīyeśe kuje ca balini bhrātṛmān śūraśca |
                Sūtra C.10: tṛtīye pāpāḥ parākramavṛddhikarāḥ, saumyāḥ sahodarasukhadāḥ |
                Sūtra C.18: tṛtīyeśe kendre lābhe vā svabhujārjitaiśvaryaḥ |
                Sūtra C.29: tṛtīye śukre budhe vā saṅgītakāvyakalākuśalaḥ sukaṇṭhaḥ ||
            """.trimIndent(),
            arthHindi = """
                भावार्थ (हिन्दी): तृतीय 'भ्रातृ-विवेक' में महादेव पाठक पराक्रम, सहोदर और कौशल के सूत्र देते हैं—
                • सूत्र C.१: तृतीयेश (3rd Lord) और कारक मंगल दोनों बलवान हों, तो जातक भ्रातृ-सुख से संपन्न और अदम्य साहसी होता है।
                • सूत्र C.१० (उपचय बनाम भ्रातृ-सौख्य भेद): तृतीय भाव में पाप ग्रह (सूर्य, मंगल, शनि, राहु) जातक के व्यक्तिगत पराक्रम और विजय को बढ़ाते हैं, जबकि शुभ ग्रह (गुरु, शुक्र, बुध, चन्द्र) भाई-बहनों के साथ मधुर संबंध व दीर्घायु देते हैं।
                • सूत्र C.१८ (स्वभुजार्जित ऐश्वर्य): तृतीयेश यदि केन्द्र या ११वें (लाभ) भाव में हो, तो जातक अपने बाहुबल एवं उद्यम से विशाल साम्राज्य खड़ा करता है।
                • सूत्र C.२९: तृतीय भाव में शुक्र या बुध हो, तो जातक मधुर कण्ठ वाला, संगीतज्ञ, लेखक या संवाद-कला में निपुण होता है।
            """.trimIndent(),
            meaningEnglish = """
                Authoritative Translation & Commentary: Viveka C of *Prakirna Tattva* distinguishes between martial courage and fraternal harmony in the 3rd house:
                • **Sutra C.1**: When both the 3rd lord and Karaka Mars are strong, the native is blessed with thriving siblings and fearless courage.
                • **Sutra C.10 (Malefics vs. Benefics in 3rd)**: Natural malefics in the 3rd house (*Upachaya*) maximize personal valor and competitive triumph, whereas natural benefics in the 3rd foster harmonious, prosperous siblings.
                • **Sutra C.18 (Self-Made Fortune)**: The 3rd lord in a Kendra or the 11th house produces a self-made leader (*Svabhujarjitaisvarya*).
                • **Sutra C.29**: Venus or Mercury in the 3rd house grants a melodious voice and mastery in music, literature, or media.
            """.trimIndent(),
            chartRuleKey = "JT_TATTVA3_SAHAJA_VIKRAMA_SUTRAS"
        ),

        // =========================================================================================
        // 8. TATTVA III • PRAKIRNA TATTVA (VIVEKA D): SUKHA, MATRI, GRIHA, VAHANA & VIDYA SUTRAS (4TH HOUSE)
        // =========================================================================================
        JatakaTattvaShlokaEntity(
            id = 8L,
            tattvaCode = "PRAKIRNA_BHAVA_TATTVA",
            chapterNumber = 8,
            verseReference = "Tattva III (Prakirna Tattva) • Viveka 4 (D) • Sutras D.1–D.98",
            domainCategory = "DHANA_SAHAJA_SUKHA",
            titleSanskrit = "८. प्रकीर्णतत्त्वः (सुख-मातृ-गृह-वाहनविवेकः) — प्रासाद-वाहन-निधि-विद्यासूत्राणि",
            titleHindi = "तत्त्व ३ (प्रकीर्ण-तत्त्व • विवेक ४): चतुर्थ भाव, मातृ-सुख, प्रासाद (भवन), वाहन एवं निधि-लाभ सूत्र",
            titleEnglish = "Tattva III (Prakirna • Viveka 4): Fourth House, Mother, Palatial Homes, Vehicles & Hidden Treasure Sutras",
            shlokaSanskrit = """
                सूत्रम् D.१: चतुर्थेशे चन्द्रे च सौम्ययुते मातृदीर्घायुः सुखं च ।
                सूत्रम् D.१६: चतुर्थेशे स्वोच्चे केन्द्रे शुक्रेण युते अनेकवाहनवान् ।
                सूत्रम् D.२८: चतुर्थे गुरौ बुधे वा प्रासादतुल्यगृहवान् बहुभूमिपतिः ।
                सूत्रम् D.४१: चतुर्थे राहुणा युते स्वोच्चे धनेशे भूनिधिलाभः ।
                सूत्रम् D.५६: चतुर्थपञ्चमेशयोः सम्बन्धे सर्वविद्यापारङ्गतः ॥
                
                IAST: Sūtra D.1: caturtheśe candre ca saumyayute mātṛdīrghāyuḥ sukhaṃ ca |
                Sūtra D.16: caturtheśe svocce kendre śukreṇa yute anekavāhanavān |
                Sūtra D.28: caturthe gurau budhe vā prāsādatulyagṛhavān bahubhūmipatiḥ |
                Sūtra D.41: caturthe rāhuṇā yute svocce dhaneśe bhūnidhilābhaḥ |
                Sūtra D.56: caturthapañcameśayoḥ sambandhe sarvavidyāpāraṅgataḥ ||
            """.trimIndent(),
            arthHindi = """
                भावार्थ (हिन्दी): चतुर्थ 'सुख-विवेक' में आचार्य महादेव माता, भूमि, भवन, वाहन और विद्या के सूत्र प्रस्तुत करते हैं—
                • सूत्र D.१: चतुर्थेश और मातृकारक चन्द्रमा शुभ ग्रहों से युक्त या दृष्ट हों, तो माता दीर्घायु होती हैं और जातक को पूर्ण गृह-सुख मिलता है।
                • सूत्र D.१६ (अनेक-वाहन सूत्र): चतुर्थेश स्वराशि या उच्च का होकर केन्द्र में वाहन-कारक शुक्र के साथ हो, तो जातक के पास अनेक श्रेष्ठ वाहन होते हैं।
                • सूत्र D.२८ (प्रासाद-भवन सूत्र): चतुर्थ भाव में गुरु या बुध बली हो अथवा चतुर्थेश दशम/लग्न से संबद्ध हो, तो जातक महल के समान भव्य भवनों और विस्तृत भूमि का स्वामी होता है।
                • सूत्र D.५६ (सर्वविद्या-पारंगत सूत्र): चतुर्थेश (औपचारिक शिक्षा) और पंचमेश (प्रज्ञा/मेधा) का परस्पर संबंध जातक को समस्त शास्त्रों और उच्च विद्याओं में पारंगत बनाता है।
            """.trimIndent(),
            meaningEnglish = """
                Authoritative Translation & Commentary: Viveka D of *Prakirna Tattva* codifies the 4th house Sutras on real estate, conveyances, and academic excellence:
                • **Sutra D.1**: When the 4th lord and Karaka Moon are aspected by or conjoined with benefics, the mother enjoys long life and the native possesses deep inner contentment.
                • **Sutra D.16 (Multi-Vehicle Vahana Yoga)**: The 4th lord exalted or in its own sign in a Kendra conjoined with Venus bestows fleet-level luxury conveyances.
                • **Sutra D.28 (Palatial Mansion Sutra)**: Jupiter or Mercury strong in the 4th house confers palatial residences and extensive landed estates.
                • **Sutra D.56 (Supreme Scholarship Sutra)**: Mutual connection between the 4th lord (formal learning) and the 5th lord (creative intellect) produces a master of multiple disciplines.
            """.trimIndent(),
            chartRuleKey = "JT_TATTVA3_SUKHA_VAHANA_VIDYA_SUTRAS"
        ),

        // =========================================================================================
        // 9. TATTVA III • PRAKIRNA TATTVA (VIVEKA E): PUTRA, BUDDHI & MANTRA SUTRAS (5TH HOUSE)
        // =========================================================================================
        JatakaTattvaShlokaEntity(
            id = 9L,
            tattvaCode = "PRAKIRNA_BHAVA_TATTVA",
            chapterNumber = 9,
            verseReference = "Tattva III (Prakirna Tattva) • Viveka 5 (E) • Sutras E.1–E.105",
            domainCategory = "PUTRA_ROGA_KALATRA",
            titleSanskrit = "९. प्रकीर्णतत्त्वः (सुत-बुद्धि-मन्त्रविवेकः) — कुशाग्रबुद्धि-मन्त्रसिद्धि-कुलदीपकसूत्राणि",
            titleHindi = "तत्त्व ३ (प्रकीर्ण-तत्त्व • विवेक ५): पंचम भाव, कुशाग्र प्रज्ञा, इष्ट-मंत्र सिद्धि एवं कुलदीपक संतान सूत्र",
            titleEnglish = "Tattva III (Prakirna • Viveka 5): Fifth House, Genius Intellect, Mantra Siddhi & Illustrious Progeny Sutras",
            shlokaSanskrit = """
                सूत्रम् E.१: पञ्चमेशे गुरौ च केन्द्रे कोणे सुपुत्रवान् प्राज्ञश्च ।
                सूत्रम् E.१५: पञ्चमे बुधे गुरौ वा कुशाग्रबुद्धिः ग्रन्थकर्ता मन्त्री वा ।
                सूत्रम् E.३०: पञ्चमस्थग्रहानुसारेण इष्टदेवता मन्त्रसिद्धिश्च ।
                सूत्रम् E.४४: पञ्चमेशे लग्नगे नवमेशेनान्विते कुलदीपको जातः ॥
                
                IAST: Sūtra E.1: pañcameśe gurau ca kendre koṇe suputravān prājñaśca |
                Sūtra E.15: pañcame budhe gurau vā kuśāgrabuddhiḥ granthakartā mantrī vā |
                Sūtra E.30: pañcamasthagrahānusāreṇa iṣṭadevatā mantrasiddhiśca |
                Sūtra E.44: pañcameśe lagnage navameśenānvite kuladīpako jātaḥ ||
            """.trimIndent(),
            arthHindi = """
                भावार्थ (हिन्दी): पंचम 'सुत-बुद्धि विवेक' में आचार्य महादेव प्रज्ञा, मंत्र-साधना एवं संतान के सूत्र देते हैं—
                • सूत्र E.१: पंचमेश और संतान-कारक बृहस्पति दोनों केन्द्र या त्रिकोण में बली हों, तो जातक सुयोग्य संतान से युक्त और उच्च कोटि का प्रज्ञावान होता है।
                • सूत्र E.१५ (ग्रन्थकर्ता व राजमंत्री सूत्र): पंचम भाव में बुध या गुरु बलवान हो, तो जातक कुशाग्र-बुद्धि, मौलिक ग्रन्थों का रचयिता (Author) और राजा/शासन का मुख्य परामर्शदाता (Minister) होता है।
                • सूत्र E.३० (इष्टदेवता व मंत्र-सिद्धि): पंचम भाव में स्थित ग्रह या पंचमेश के अनुसार जातक की इष्ट-उपासना (सूर्य=शिव/गायत्री, चन्द्र=गौरी, मंगल=स्कन्द, बुध=विष्णु, गुरु=दक्षिणामूर्ति, शुक्र=लक्ष्मी, शनि/केतु=भैरव/गणेश) शीघ्र फलवती होती है।
                • सूत्र E.४४: पंचमेश लग्न में हो और नवमेश से दृष्ट या युक्त हो, तो जातक कुल का नाम रोशन करने वाला 'कुलदीपक' होता है।
            """.trimIndent(),
            meaningEnglish = """
                Authoritative Translation & Commentary: Viveka E of *Prakirna Tattva* distills the 5th house of *Purva-Punya*, intelligence, and progeny:
                • **Sutra E.1**: When the 5th lord and Karaka Jupiter occupy angles or trines in strength, the native is blessed with virtuous progeny and far-sighted wisdom.
                • **Sutra E.15 (Authorship & Statecraft Sutra)**: Mercury or Jupiter strong in the 5th house produces a razor-sharp intellect (*Kushagra-Buddhi*), original author (*Granthakarta*), or chief counselor (*Mantri*).
                • **Sutra E.30 (Ista-Devata & Mantra Siddhi)**: The planet occupying or ruling the 5th house reveals the deity whose *Mantra* comes alive effortlessly for the native.
                • **Sutra E.44**: The 5th lord in the Ascendant linked with the 9th lord creates a *Kuladipaka*—an illuminator of the entire lineage.
            """.trimIndent(),
            chartRuleKey = "JT_TATTVA3_PUTRA_BUDDHI_MANTRA_SUTRAS"
        ),

        // =========================================================================================
        // 10. TATTVA III • PRAKIRNA TATTVA (VIVEKA F): RIPU, ROGA-NIDANA (MEDICAL) & HARSHA SUTRAS (6TH HOUSE)
        // =========================================================================================
        JatakaTattvaShlokaEntity(
            id = 10L,
            tattvaCode = "PRAKIRNA_BHAVA_TATTVA",
            chapterNumber = 10,
            verseReference = "Tattva III (Prakirna Tattva) • Viveka 6 (F) • Sutras F.1–F.142",
            domainCategory = "PUTRA_ROGA_KALATRA",
            titleSanskrit = "१०. प्रकीर्णतत्त्वः (रिपु-रोगनिदानविवेकः) — शत्रुजय-आयुर्वेदनिदान-हर्षयोगसूत्राणि",
            titleHindi = "तत्त्व ३ (प्रकीर्ण-तत्त्व • विवेक ६): षष्ठ भाव, शत्रु-विजय, आयुर्वेदिक रोग-निदान एवं हर्ष राजयोग सूत्र",
            titleEnglish = "Tattva III (Prakirna • Viveka 6): Sixth House, Triumph Over Rivals, Medical Diagnostics & Harsha Sutras",
            shlokaSanskrit = """
                सूत्रम् F.१: षष्ठे पापाः शत्रुघ्नाः आरोग्यदाश्च ।
                सूत्रम् F.१२: षष्ठेशे व्ययाष्टमगे रिपुनाशो हर्षयोगश्च ।
                सूत्रम् F.२५: रवौ पित्तज्वरोऽस्थिरुक्, चन्द्रे कफजलरोगाः, कुजे रक्तपित्तव्रणशस्त्राभिघाताः ।
                सूत्रम् F.२८: बुधे वातत्वग्दोषौ, गुरौ मेदोगुल्मयकद्विकाराः, शुक्रे प्रमेहनेत्ररुजः, शनौ वातस्नायुरोगाः ।
                सूत्रम् F.६०: लग्नेशे बलिनि केन्द्रे गुरौ वा सर्वरोगनाशः ॥
                
                IAST: Sūtra F.1: ṣaṣṭhe pāpāḥ śatrughnāḥ ārogyadāśca |
                Sūtra F.12: ṣaṣṭheśe vyayāṣṭamage ripunāśo harṣayogaśca |
                Sūtra F.25: ravau pittajvaro'sthiruk, candre kaphajalarogāḥ, kuje raktapittavraṇaśastrābhighātāḥ |
                Sūtra F.28: budhe vātatvagdoṣau, gurau medogulmayakṛdvikārāḥ, śukre pramehanetrarujaḥ, śanau vātasnāyurogāḥ |
                Sūtra F.60: lagneśe balini kendre gurau vā sarvaroganāśaḥ ||
            """.trimIndent(),
            arthHindi = """
                भावार्थ (हिन्दी): षष्ठ 'रिपु-रोग विवेक' जातकतत्त्व का सर्वाधिक प्रसिद्ध आयुर्वेदिक ज्योतिष (Medical Astrology) अध्याय है—
                • सूत्र F.१: षष्ठ भाव (६ठे घर) में स्थित पाप ग्रह (सूर्य, मंगल, शनि, राहु) शत्रुओं का नाश करते हैं और रोग-प्रतिरोधक क्षमता बढ़ाते हैं।
                • सूत्र F.१२ (हर्ष विपरीत राजयोग): षष्ठेश यदि ८वें या १२वें भाव में हो, तो शत्रुओं का स्वतः पतन होता है और जातक को 'हर्ष योग' से यश व धन मिलता है।
                • सूत्र F.२५–२८ (नवग्रह रोग-निदान सूत्र): ६/८ से संबद्ध ग्रह के अनुसार दोष—सूर्य से पित्त-ज्वर व अस्थि-रोग; चन्द्र से कफ व जल-विकार; मंगल से रक्त-विकार, व्रण व शस्त्र/चोट; बुध से त्रिदोष, त्वचा व वाणी/नाड़ी दोष; गुरु से यकृत (Liver) व मेद; शुक्र से प्रमेह/ओज व नेत्र; तथा शनि से दीर्घकालीन वात एवं स्नायु (Nerve/Joint) विकार जाने जाते हैं।
                • सूत्र F.६० (आरोग्य कवच): लग्नेश बली हो और गुरु केन्द्र में हो, तो समस्त रोगों का निवारण होकर दीर्घ आरोग्य रहता है।
            """.trimIndent(),
            meaningEnglish = """
                Authoritative Translation & Commentary: Viveka F of *Prakirna Tattva* is famous across India for its clinical medical astrology (*Roga-Nidana*) in short Sutras:
                • **Sutra F.1**: Malefics in the 6th house crush competitors and fortify physical immunity.
                • **Sutra F.12 (Harsha Yoga)**: When the 6th lord occupies the 8th or 12th house, adversaries are neutralized and the native rises through *Harsha Viparita Raja Yoga*.
                • **Sutras F.25–28 (Planetary Humors & Pathology)**: Sun governs bilious (*Pitta*) fevers and bones; Moon governs phlegmatic (*Kapha*) and fluid imbalances; Mars governs blood heat, inflammation, and surgeries; Mercury governs skin and neural pathways; Jupiter governs liver and lipid metabolism; Venus governs reproductive/urinary vitality and vision; Saturn governs chronic *Vata* and joints.
                • **Sutra F.60**: A strong Lagna Lord or Jupiter in an angle acts as a master restorative shield.
            """.trimIndent(),
            chartRuleKey = "JT_TATTVA3_RIPU_ROGA_MEDICAL_SUTRAS"
        ),

        // =========================================================================================
        // 11. TATTVA III • PRAKIRNA TATTVA (VIVEKA G): KALATRA, VIVAHA & POST-MARRIAGE FORTUNE SUTRAS (7TH HOUSE)
        // =========================================================================================
        JatakaTattvaShlokaEntity(
            id = 11L,
            tattvaCode = "PRAKIRNA_BHAVA_TATTVA",
            chapterNumber = 11,
            verseReference = "Tattva III (Prakirna Tattva) • Viveka 7 (G) • Sutras G.1–G.118",
            domainCategory = "PUTRA_ROGA_KALATRA",
            titleSanskrit = "११. प्रकीर्णतत्त्वः (कलत्र-विवाहविवेकः) — दारसौख्य-विवाहोत्तरभाग्योदयसूत्राणि",
            titleHindi = "तत्त्व ३ (प्रकीर्ण-तत्त्व • विवेक ७): सप्तम भाव, उत्तम जीवनसाथी एवं विवाहोपरांत भाग्योदय सूत्र",
            titleEnglish = "Tattva III (Prakirna • Viveka 7): Seventh House, Spouse Harmony & Post-Marriage Fortune Surge Sutras",
            shlokaSanskrit = """
                सूत्रम् G.१: सप्तमेशे शुक्रे च सौम्ययुते रूपशीलावती पतिव्रता भार्या ।
                सूत्रम् G.१४: सप्तमेशे भाग्यायगे शुक्रे केन्द्रे विवाहात् परं महद्भाग्योदयः ।
                सूत्रम् G.२६: लग्नसप्तमपयोर्मैत्रे परस्परदृष्टौ वा दम्पत्योः प्रीतिरुत्तमा ।
                सूत्रम् G.४०: सप्तमेशस्थितराशिदिशि अथवा तन्नवांशदिशि विवाहप्राप्तिः ॥
                
                IAST: Sūtra G.1: saptameśe śukre ca saumyayute rūpaśīlāvatī pativratā bhāryā |
                Sūtra G.14: saptameśe bhāgyāyage śukre kendre vivāhāt paraṃ mahadbhāgyodayaḥ |
                Sūtra G.26: lagnasaptamapayormaitre parasparadṛṣṭau vā dampatyoḥ prītiruttamā |
                Sūtra G.40: saptameśasthitarāśidiśi athavā tannavāṃśadiśi vivāhapīṭham ||
            """.trimIndent(),
            arthHindi = """
                भावार्थ (हिन्दी): सप्तम 'कलत्र-विवेक' में आचार्य महादेव विवाह, जीवनसाथी और दाम्पत्य-समृद्धि के सूत्र देते हैं—
                • सूत्र G.१: सप्तमेश और कलत्रकारक शुक्र दोनों शुभ ग्रहों से युक्त या दृष्ट हों, तो जीवनसाथी रूपवान, सुशील और समर्पित होता है।
                • सूत्र G.१४ (विवाहोपरांत भाग्योदय सूत्र): सप्तमेश ९वें (भाग्य) या ११वें (लाभ) भाव में हो और शुक्र केन्द्र में बली हो, तो विवाह के पश्चात् जातक का असाधारण भाग्योदय एवं धन-उत्कर्ष होता है।
                • सूत्र G.२६ (दाम्पत्य-प्रीति सूत्र): लग्नेश और सप्तमेश में परस्पर मित्रता हो अथवा दोनों में दृष्टि/राशि-परिवर्तन संबंध हो, तो पति-पत्नी में आजीवन प्रगाढ़ प्रेम रहता है।
                • सूत्र G.४०: सप्तमेश जिस राशि या नवांश में स्थित हो, उस राशि की दिशा में विवाह या जीवनसाथी के कुल की प्राप्ति होती है।
            """.trimIndent(),
            meaningEnglish = """
                Authoritative Translation & Commentary: Viveka G of *Prakirna Tattva* formulates crisp aphorisms on marriage, partnerships, and conjugal prosperity:
                • **Sutra G.1**: When both the 7th lord and Karaka Venus are aspected by or conjoined with benefics, the spouse is graceful, virtuous, and devoted.
                • **Sutra G.14 (Post-Marriage Fortune Surge)**: When the 7th lord occupies the 9th or 11th house and Venus is strong in an angle, marriage acts as the catalyst for a major surge in fortune and status.
                • **Sutra G.26 (Conjugal Harmony Sutra)**: Friendship or mutual aspect/exchange between the 1st lord and the 7th lord creates lifelong affection between partners.
                • **Sutra G.40**: The direction signified by the sign and Navamsa of the 7th lord indicates the geographical direction of the spouse's origin.
            """.trimIndent(),
            chartRuleKey = "JT_TATTVA3_KALATRA_VIVAHA_SUTRAS"
        ),

        // =========================================================================================
        // 12. TATTVA III • PRAKIRNA TATTVA (VIVEKAS I & J): BHAGYA, DHARMA & KARMA-JIVA SUTRAS (9TH & 10TH HOUSES)
        // =========================================================================================
        JatakaTattvaShlokaEntity(
            id = 12L,
            tattvaCode = "PRAKIRNA_BHAVA_TATTVA",
            chapterNumber = 12,
            verseReference = "Tattva III (Prakirna Tattva) • Vivekas 9 & 10 (I–J) • Sutras I.1–J.88",
            domainCategory = "BHAGYA_KARMA_VYAYA",
            titleSanskrit = "१२. प्रकीर्णतत्त्वः (भाग्य-कर्मजीवविवेकौ) — भाग्योदय-पितृसौख्य-आजीविकासूत्राणि",
            titleHindi = "तत्त्व ३ (प्रकीर्ण-तत्त्व • विवेक ९–१०): भाग्य-धर्म, पितृ-सौख्य एवं दशम भाव आजीविका सूत्र",
            titleEnglish = "Tattva III (Prakirna • Vivekas 9–10): Ninth & Tenth Houses — Fortune, Father & Precision Career Sutras",
            shlokaSanskrit = """
                सूत्रम् I.१: भाग्येशे स्वोच्चे केन्द्रे गुरौ च पूर्णभाग्यवान् धर्मात्मा ।
                सूत्रम् I.१४: लग्नाद् भाग्येशे दशमेशयुते लक्ष्मीवान् कीर्तिमान् ।
                सूत्रम् J.१: दशमेशे बलिनि केन्द्रे कोणे सत्कर्मशीलः प्रतापी राजमान्यः ।
                सूत्रम् J.१८: दशमे रवौ कुजे वा राजसेवायां सेनायां च प्रभुत्वम् ।
                सूत्रम् J.२२: दशमे बुधे गुरौ शुक्रे वा विद्यावाणिज्यन्यायकोशाधिकारः ॥
                
                IAST: Sūtra I.1: bhāgyeśe svocce kendre gurau ca pūrṇabhāgyavān dharmātmā |
                Sūtra I.14: lagnād bhāgyeśe daśameśayute lakṣmīvān kīrtimān |
                Sūtra J.1: daśameśe balini kendre koṇe satkarmaśīlaḥ pratāpī rājamānyaḥ |
                Sūtra J.18: daśame ravau kuje vā rājasevāyāṃ senāyāṃ ca prabhutvam |
                Sūtra J.22: daśame budhe gurau śukre vā vidyāvāṇijyanyāyakośādhikāraḥ ||
            """.trimIndent(),
            arthHindi = """
                भावार्थ (हिन्दी): नवम 'भाग्य-विवेक' तथा दशम 'कर्म-विवेक' में महादेव पाठक भाग्योदय और आजीविका (Career) के सूत्र देते हैं—
                • सूत्र I.१: नवमेश स्वराशि या उच्च का होकर केन्द्र में हो और गुरु बली हो, तो जातक पूर्ण भाग्यशाली, धर्मात्मा और पिता के सुख से युक्त होता है।
                • सूत्र I.१४: भाग्येश (9L) और दशमेश (10L) की युति या दृष्टि जातक को लक्ष्मीवान और दिगन्त-कीर्तिमान बनाती है।
                • सूत्र J.१: दशमेश बली होकर केन्द्र या त्रिकोण में हो, तो जातक महान लोक-कल्याणकारी कर्म करने वाला, प्रतापी और शासन से सम्मानित होता है।
                • सूत्र J.१८ एवं J.२२ (दशमस्थ ग्रह से आजीविका निर्णय): दशम भाव में सूर्य या मंगल (दिग्बली) हो तो शासन, प्रशासन, रक्षा या अभियांत्रिकी में सर्वोच्च अधिकार मिलता है; जबकि दशम में बुध, गुरु या शुक्र हो तो शिक्षा, न्याय, वित्त-कोष, वाणिज्य या कला-प्रबंधन में ख्याति मिलती है।
            """.trimIndent(),
            meaningEnglish = """
                Authoritative Translation & Commentary: Vivekas I and J of *Prakirna Tattva* set forth Mahadeva Pathaka's Sutras on the 9th (Bhagya) and 10th (Karma) houses:
                • **Sutra I.1**: When the 9th lord is exalted or in its own sign in a Kendra and Jupiter is strong, the native enjoys abundant fortune and noble dharma.
                • **Sutra I.14**: Conjunction or mutual aspect of the 9th and 10th lords bestows enduring wealth and fame.
                • **Sutra J.1**: A strong 10th lord in an angle or trine produces an ethical, commanding achiever honored by the state.
                • **Sutras J.18 & J.22 (Vocation by 10th-House Planets)**: Sun or Mars in the 10th (*Digbala*) confers executive authority in governance, engineering, or defense; Mercury, Jupiter, or Venus in the 10th confers leadership in law, finance, academia, commerce, or creative arts.
            """.trimIndent(),
            chartRuleKey = "JT_TATTVA3_BHAGYA_KARMA_SUTRAS"
        ),

        // =========================================================================================
        // 13. TATTVA III • PRAKIRNA TATTVA (RAJA-YOGA VIVEKA): SOVEREIGN RAJA-YOGA & BHANGA SUTRAS
        // =========================================================================================
        JatakaTattvaShlokaEntity(
            id = 13L,
            tattvaCode = "RAJAYOGA_STRI_DASHA_TATTVA",
            chapterNumber = 13,
            verseReference = "Tattva III (Prakirna Tattva) • Raja-Yoga Viveka • Sutras R.1–R.136",
            domainCategory = "RAJAYOGA_BHANGA_SUTRAS",
            titleSanskrit = "१३. प्रकीर्णतत्त्वः (राजयोग-तद्भङ्गविवेकः) — सार्वभौमराजयोग-भङ्गसूत्राणि",
            titleHindi = "तत्त्व ३ (राजयोग विवेक): प्रमुख राजयोग सूत्र एवं राजयोग-भंग के सूक्ष्म नियम",
            titleEnglish = "Tattva III (Raja-Yoga Viveka): Sovereign Raja-Yoga Sutras & Raja-Yoga-Bhanga Cancellations",
            shlokaSanskrit = """
                सूत्रम् R.१: केन्द्रत्रिकोणपतयः सम्बद्धाः राजयोगकृतः ।
                सूत्रम् R.१२: त्रयस्तुङ्गादयो ग्रहाः केन्द्रे राजा भवति ।
                सूत्रम् R.२५: लग्नपञ्चमनवमपाः परस्परं केन्द्रगाः महाराजयोगः ।
                सूत्रम् R.४०: नीचस्थो वक्री ग्रहः स्वोच्चमित्रदृष्टो वा राजयोगदः ।
                सूत्रम् R.८५: सूर्यकिरणमुषितो नीचांशगतो वा योगकारकोऽपि निष्फलः ॥
                
                IAST: Sūtra R.1: kendratrikoṇapatayaḥ sambaddhāḥ rājayogakṛtaḥ |
                Sūtra R.12: trayastuṅgādayo grahāḥ kendre rājā bhavati |
                Sūtra R.25: lagnapañcamanavamapāḥ parasparaṃ kendragāḥ mahārājayogaḥ |
                Sūtra R.40: nīcastho vakrī grahaḥ svoccamitradṛṣṭo vā rājayogadaḥ |
                Sūtra R.85: sūryakiraṇamuṣito nīcāṃśagato vā yogakārako'pi niṣphalaḥ ||
            """.trimIndent(),
            arthHindi = """
                भावार्थ (हिन्दी): प्रकीर्ण-तत्त्व का 'राजयोग-विवेक' जातकतत्त्व का मुकुटमणि है जिसमें १३० से अधिक राजयोग सूत्र संकलित हैं—
                • सूत्र R.१: केन्द्र (१, ४, ७, १०) और त्रिकोण (१, ५, ९) के स्वामियों का परस्पर संबंध (युति, दृष्टि या परिवर्तन) निश्चित राजयोग बनाता है।
                • सूत्र R.१२: तीन या अधिक ग्रह उच्च, मूलत्रिकोण या स्वराशि के होकर केन्द्र में बैठें, तो जातक राजा-तुल्य प्रभुत्व प्राप्त करता है।
                • सूत्र R.२५ (त्रिकोण-त्रय महाराजयोग): लग्नेश (1L), पंचमेश (5L) और नवमेश (9L) यदि परस्पर केन्द्र स्थानों में स्थित हों, तो सर्वोच्च 'महाराजयोग' बनता है।
                • सूत्र R.४०: नीच राशि में स्थित ग्रह यदि वक्री हो या अपने उच्चनाथ/राशिनाथ से दृष्ट हो, तो नीच-भंग राजयोग देता है।
                • सूत्र R.८५ (राजयोग-भंग सूत्र): यदि योगकारक ग्रह पूर्ण अस्त (Combust in deep orb) हो अथवा नवांश (D-9) में नीच का होकर पाप-पीड़ित हो, तो राजयोग का फल खण्डित हो जाता है।
            """.trimIndent(),
            meaningEnglish = """
                Authoritative Translation & Commentary: The *Raja-Yoga Viveka* of *Jataka Tattva* is famous for crystallizing over a hundred classical royal combinations into memorable one-line Sutras:
                • **Sutra R.1**: Any linkage (conjunction, mutual aspect, or exchange) between lords of Kendras and Trikonas generates *Raja Yoga*.
                • **Sutra R.12**: Three or more planets in exaltation, Moolatrikona, or own sign in the Kendras confer sovereign status.
                • **Sutra R.25 (Trinal Maharaja Yoga)**: When the 1st, 5th, and 9th lords occupy mutual Kendras, a supreme *Maharaja Yoga* is formed.
                • **Sutra R.40**: A debilitated planet that is retrograde or aspected by its sign/exaltation lord confers *Neecha-Bhanga Raja Yoga*.
                • **Sutra R.85 (Raja-Yoga-Bhanga Filter)**: Even a primary *Yoga-Karaka* planet loses its royal efficacy if deeply combust or debilitated in the D-9 Navamsa without cancellation.
            """.trimIndent(),
            chartRuleKey = "JT_TATTVA3_RAJAYOGA_BHANGA_SUTRAS"
        ),

        // =========================================================================================
        // 14. TATTVA III • PRAKIRNA TATTVA (VIVEKAS K & L): LABHA, VYAYA & MOKSHA SUTRAS (11TH & 12TH HOUSES)
        // =========================================================================================
        JatakaTattvaShlokaEntity(
            id = 14L,
            tattvaCode = "RAJAYOGA_STRI_DASHA_TATTVA",
            chapterNumber = 14,
            verseReference = "Tattva III (Prakirna Tattva) • Vivekas 11 & 12 (K–L) • Sutras K.1–L.64",
            domainCategory = "BHAGYA_KARMA_VYAYA",
            titleSanskrit = "१४. प्रकीर्णतत्त्वः (लाभ-व्यय-मोक्षविवेकौ) — सर्वलाभ-सद्व्यय-विमलयोग-मोक्षसूत्राणि",
            titleHindi = "तत्त्व ३ (प्रकीर्ण-तत्त्व • विवेक ११–१२): एकादश लाभ, द्वादश सद्व्यय, विमल योग एवं मोक्ष सूत्र",
            titleEnglish = "Tattva III (Prakirna • Vivekas 11–12): Eleventh & Twelfth Houses — Gains, Vimala Yoga & Moksha Sutras",
            shlokaSanskrit = """
                सूत्रम् K.१: लाभे सर्वे ग्रहाः लाभदाः, विशेषतः सौम्याः ।
                सूत्रम् K.१०: लाभेशे केन्द्रे त्रिकोणे धने वा सहस्रशः सुवर्णलाभः ।
                सूत्रम् L.१: व्ययेशे षष्ठाष्टमगे विमलयोगः पुण्यव्ययश्च ।
                सूत्रम् L.१८: व्यये शुक्रे सौम्ययुते शयनसुखं भोगाश्च ।
                सूत्रम् L.३२: द्वादशे गुरौ केतौ वा शुभदृष्टे परमपदं मोक्षः ॥
                
                IAST: Sūtra K.1: lābhe sarve grahāḥ lābhadāḥ, viśeṣataḥ saumyāḥ |
                Sūtra K.10: lābheśe kendre trikoṇe dhane vā sahasraśaḥ suvarṇalābhaḥ |
                Sūtra L.1: vyayeśe ṣaṣṭhāṣṭamage vimalayogaḥ puṇyavyayaśca |
                Sūtra L.18: vyaye śukre saumyayute śayanasukhaṃ bhogāśca |
                Sūtra L.32: dvādaśe gurau ketau vā śubhadṛṣṭe paramapadaṃ mokṣaḥ ||
            """.trimIndent(),
            arthHindi = """
                भावार्थ (हिन्दी): एकादश 'लाभ-विवेक' और द्वादश 'व्यय-विवेक' में महादेव पाठक आय, व्यय और मुक्ति के सूत्र देते हैं—
                • सूत्र K.१ (एकादश सर्वग्रह-शुभत्व सूत्र): एकादश भाव (11th House) में सभी नौ ग्रह विविध स्रोतों से आय और उपलब्धि देते हैं, विशेषतः शुभ ग्रह धर्मसम्मत महा-लाभ कराते हैं।
                • सूत्र K.१०: लाभेश केन्द्र, त्रिकोण या द्वितीय (धन) भाव में हो, तो सहस्रों स्वर्ण-मुद्राओं के तुल्य विपुल धन-लाभ होता है।
                • सूत्र L.१ (विमल राजयोग सूत्र): व्ययेश (12th Lord) यदि ६ठे या ८वें भाव में हो अथवा १२वें में ही स्वगृही हो, तो अनावश्यक व्यय रुकता है और 'विमल योग' से जातक स्वतंत्र, सदाचारी व सम्मानित होता है।
                • सूत्र L.३२ (परमपद मोक्ष सूत्र): द्वादश भाव या मीन/कर्क में बृहस्पति अथवा केतु शुभ-दृष्ट हो, तो जातक को आत्मज्ञान एवं अंतिम मुक्ति (मोक्ष) प्राप्त होती है।
            """.trimIndent(),
            meaningEnglish = """
                Authoritative Translation & Commentary: Vivekas K and L complete the *Prakirna Tattva* with the 11th and 12th houses:
                • **Sutra K.1 (Universal 11th-House Beneficence)**: All planets positioned in the 11th house (*Labha*) confer gains and fulfillment of ambitions; natural benefics there bring ethical, enduring prosperity.
                • **Sutra K.10**: The 11th lord in an angle, trine, or the 2nd house generates abundant treasury wealth.
                • **Sutra L.1 (Vimala Yoga)**: When the 12th lord occupies the 6th, 8th, or 12th house, wasteful losses are curbed and *Vimala Viparita Raja Yoga* confers independence and noble charity.
                • **Sutra L.32 (Paramapada Moksha Sutra)**: Jupiter or Ketu in the 12th house aspected by benefics grants spiritual realization and final liberation (*Moksha*).
            """.trimIndent(),
            chartRuleKey = "JT_TATTVA3_LABHA_VYAYA_MOKSHA_SUTRAS"
        ),

        // =========================================================================================
        // 15. TATTVA IV • STRI-JATAKA TATTVA: FEMALE HOROSCOPY, TRIMSHAMSA (D-30) & SAUBHAGYA SUTRAS
        // =========================================================================================
        JatakaTattvaShlokaEntity(
            id = 15L,
            tattvaCode = "RAJAYOGA_STRI_DASHA_TATTVA",
            chapterNumber = 15,
            verseReference = "Tattva IV (Stri-Jataka Tattva) • Sutras S.1–S.94",
            domainCategory = "STRI_JATAKA_DASHA_SUTRAS",
            titleSanskrit = "१५. चतुर्थः स्त्रीजातकतत्त्वः — सौभाग्य-राजपत्नीयोग-त्रिंशांशसूत्राणि",
            titleHindi = "तत्त्व ४ (स्त्री-जातक तत्त्व): अखण्ड सौभाग्य, राज्ञी (महारानी) योग एवं त्रिंशांश (D-30) सूत्र",
            titleEnglish = "Tattva IV (Stri-Jataka Tattva): Female Horoscopy, Queenly Raja-Yogas & Trimshamsa (D-30) Sutras",
            shlokaSanskrit = """
                सूत्रम् S.१: लग्नेन्दुसप्तमाष्टमभावैरायुःसौभाग्यपत्यादीनां विचारः ।
                सूत्रम् S.१२: लग्नेन्द्वोः समराशिस्थयोः सौम्यदृष्टयोः सुशीला रूपवती सौभाग्यवती ।
                सूत्रम् S.२४: सप्तमेऽष्टमे च शुभग्रहे अखण्डसौभाग्यवती राजपत्नी वा ।
                सूत्रम् S.३८: केन्द्रे गुरौ शुक्रे बुधे च विदुषी धनधान्यसम्पन्ना कुलपूज्या ॥
                
                IAST: Sūtra S.1: lagnendusaptamāṣṭamabhāvairāyuḥsaubhāgyapatyādīnāṃ vicāraḥ |
                Sūtra S.12: lagnendvoḥ samarāśisthayoḥ saumyadṛṣṭayoḥ suśīlā rūpavatī saubhāgyavatī |
                Sūtra S.24: saptame'ṣṭame ca śubhagrahe akhaṇḍasaubhāgyavatī rājapatnī vā |
                Sūtra S.38: kendre gurau śukre budhe ca viduṣī dhanadhānyasampannā kulapūjyā ||
            """.trimIndent(),
            arthHindi = """
                भावार्थ (हिन्दी): चतुर्थ 'स्त्री-जातक तत्त्व' में आचार्य महादेव स्त्री-कुण्डली के विशिष्ट मूल्यांकन सूत्र प्रस्तुत करते हैं—
                • सूत्र S.१: लग्न और चन्द्रमा से शारीरिक आभा एवं शील, सप्तम भाव से जीवनसाथी का उत्कर्ष तथा अष्टम भाव (मांगल्य स्थान) से अखण्ड सौभाग्य व दीर्घायु का विचार करना चाहिए।
                • सूत्र S.१२: लग्न और चन्द्रमा दोनों सम राशियों में होकर शुभ ग्रहों से दृष्ट हों, तो जातिका अत्यन्त गुणवती, तेजस्विनी और सौभाग्यशालिनी होती है।
                • सूत्र S.२४ (अखण्ड सौभाग्य व राज्ञी योग): सप्तम और अष्टम/नवम भाव में शुभ ग्रह हों, तो जातिका अखण्ड सौभाग्यवती और राज-तुल्य ऐश्वर्य भोगने वाली होती है।
                • सूत्र S.३८: केन्द्र में गुरु, शुक्र या बुध बली हों, तो जातिका उच्च विदुषी, धन-धान्य से संपन्न और संपूर्ण कुल में पूजनीय नेत्री होती है।
            """.trimIndent(),
            meaningEnglish = """
                Authoritative Translation & Commentary: Tattva IV (*Stri-Jataka Tattva*) dedicates nearly a hundred Sutras to dignity, scholarship, leadership, and marital felicity in women's charts (equally applicable to Venus/Moon/7th/8th harmony in all charts):
                • **Sutra S.1**: The 1st and Moon govern vitality and character, the 7th governs partner stature, and the 8th (*Mangalya Sthana*) governs marital longevity and shared prosperity.
                • **Sutra S.12**: When the Ascendant and Moon occupy even signs aspected by benefics, the native possesses grace, dignity, and enduring fortune.
                • **Sutra S.24**: Benefics in the 7th, 8th, or 9th house confer unbroken *Saubhagya* and royal status.
                • **Sutra S.38**: Jupiter, Venus, or Mercury strong in the Kendras produces a learned scholar (*Vidushi*) revered across her community.
            """.trimIndent(),
            chartRuleKey = "JT_TATTVA4_STRI_JATAKA_SUTRAS"
        ),

        // =========================================================================================
        // 16. TATTVA V • DASHA TATTVA: VIMSHOTTARI MAHADASHA-BHUKTI & GOCHARA TIMING SUTRAS
        // =========================================================================================
        JatakaTattvaShlokaEntity(
            id = 16L,
            tattvaCode = "RAJAYOGA_STRI_DASHA_TATTVA",
            chapterNumber = 16,
            verseReference = "Tattva V (Dasha Tattva) • Sutras D.1–D.120",
            domainCategory = "STRI_JATAKA_DASHA_SUTRAS",
            titleSanskrit = "१६. पञ्चमः दशातत्त्वः — विंशोत्तरीदशा-अन्तर्दशा-गोचरसमन्वयसूत्राणि",
            titleHindi = "तत्त्व ५ (दशा-तत्त्व): महादशा-अन्तर्दशा फलित सूत्र, दशा-छिद्र एवं गोचर समन्वय",
            titleEnglish = "Tattva V (Dasha Tattva): Aphoristic Laws of Planetary Periods (Mahadasha-Bhukti) & Transit Synthesis",
            shlokaSanskrit = """
                सूत्रम् ५.१: स्वोच्चस्वमित्रवर्गस्थस्य ग्रहस्य दशायां राज्यधनसुखलाभः ।
                सूत्रम् ५.१०: दशापतेः केन्द्रत्रिकोणलाभगानां भुक्तौ शुभफलम्, रिपुरन्ध्रव्ययगानां कष्टम् ।
                सूत्रम् ५.२४: योगकारकग्रहदशायां तत्सम्बन्धिशुभभुक्तौ राजयोगप्राप्तिः ।
                सूत्रम् ५.४२: दशानाथो यदा गोचरे स्वोच्चं मित्रभं वा प्रयाति तदा दशाफलं पूर्णं प्रस्फुटति ॥
                इति श्रीमहादेवपाठकविरचिते जातकतत्त्वे पञ्चतत्त्वानि सम्पूर्णानि ॥
                
                IAST: Sūtra 5.1: svoccasvamitravargasthasya grahasya daśāyāṃ rājyadhanasukhalābhaḥ |
                Sūtra 5.10: daśāpateḥ kendratrikoṇalābhagānāṃ bhuktau śubhaphalam, ripurandhravyayagānāṃ kaṣṭam |
                Sūtra 5.24: yogakārakagrahadaśāyāṃ tatsambandhiśubhabhuktau rājayogaprāptiḥ |
                Sūtra 5.42: daśānātho yadā gocare svoccaṃ mitrabhaṃ vā prayāti tadā daśāphalaṃ pūrṇaṃ prasphuṭati ||
            """.trimIndent(),
            arthHindi = """
                भावार्थ (हिन्दी): पंचम 'दशा-तत्त्व' में आचार्य महादेव पाठक संपूर्ण ग्रह-दशाओं के फलित को चार अचूक सूत्रों में पिरोते हैं—
                • सूत्र ५.१: उच्च, स्वराशि, मूलत्रिकोण या मित्र के नवांश में स्थित ग्रह की महादशा में जातक को राज्य-पद, धन और पारिवारिक सुख की प्राप्ति होती है।
                • सूत्र ५.१० (महादशा-भुक्ति अंतराल सूत्र): महादशा स्वामी से जो ग्रह केन्द्र (१, ४, ७, १०), त्रिकोण (५, ९) या लाभ (११) में बैठा हो उसकी अन्तर्दशा (भुक्ति) में पूर्ण शुभ फल मिलता है; जबकि दशानाथ से ६, ८ या १२वें पड़े ग्रह की भुक्ति में सावधानी रखनी चाहिए।
                • सूत्र ५.२४ (राजयोग प्रस्फुटन काल): योगकारक ग्रह की महादशा में उससे संबद्ध सहयोगी योगकारक ग्रह की अन्तर्दशा आने पर कुण्डली का राजयोग पूर्ण रूप से फलीभूत होता है।
                • सूत्र ५.४२ (दशा-गोचर संधि सूत्र): जब महादशा स्वामी गोचर (Transit) में अपनी उच्च राशि, स्वराशि या जन्म-चन्द्र से शुभ उपचय स्थान में पहुँचता है, ठीक उसी समय दशा का सर्वोच्च फल प्रकट होता है।
            """.trimIndent(),
            meaningEnglish = """
                Authoritative Translation & Commentary: In the fifth and final Tattva (*Dasha Tattva*), Mahadeva Pathaka crystallizes the rules of planetary period timing:
                • **Sutra 5.1**: The Mahadasha of a planet occupying its exaltation, own sign, or friendly Navamsa brings authority, wealth, and domestic felicity.
                • **Sutra 5.10 (Dasha–Bhukti Relational Sutra)**: Sub-periods (*Bhuktis*) of planets situated in Kendras (1, 4, 7, 10), Trikonas (5, 9), or the 11th house from the Mahadasha lord yield auspicious fruit; those in the 6th, 8th, or 12th from the Mahadasha lord require remedial care.
                • **Sutra 5.24 (Exact Raja-Yoga Activation)**: A natal *Raja Yoga* manifests its peak potential during the Mahadasha of one participating *Yoga-Karaka* planet and the Antardasha of its partner.
                • **Sutra 5.42 (The Dasha–Gochara Lock)**: The promised fruit of a Mahadasha blossoms immediately when the Dasha lord transits its own/exaltation sign or an auspicious house from the natal Moon.
            """.trimIndent(),
            chartRuleKey = "JT_TATTVA5_DASHA_GOCHARA_SUTRAS"
        )
    )

    /**
     * Dynamically evaluates each Jataka Tattva Sutra Cluster against the active [ParsedHoroscope]
     * in Sanskrit, Hindi, and English.
     */
    fun evaluateVerseForChart(
        verse: JatakaTattvaShlokaEntity,
        parsed: ParsedHoroscope
    ): BphsLiveChartApplication {
        val shastra = VedicShastraEngine.analyzeHoroscope(parsed)
        val lagnaRasi = parsed.lagnaRasi
        val lagnaLord = parsed.grahas.firstOrNull { it.name.equals(lagnaRasi.lord, ignoreCase = true) }
        val moon = parsed.grahas.firstOrNull { it.id == "moon" }
        val jupiter = parsed.grahas.firstOrNull { it.id == "jupiter" }
        val venus = parsed.grahas.firstOrNull { it.id == "venus" }
        val activeMaha = parsed.dashas.firstOrNull { it.isCurrent } ?: parsed.dashas.firstOrNull()
        val activeBhukti = activeMaha?.let { VedicShastraEngine.computeAntardashas(it).firstOrNull { b -> b.isCurrent } }

        fun houseLord(houseNum: Int): GrahaPosition? {
            val signNum = ((lagnaRasi.number + houseNum - 2).mod(12)) + 1
            val lordName = RasiInfo.fromNumber(signNum).lord
            return parsed.grahas.firstOrNull { it.name.equals(lordName, ignoreCase = true) }
        }

        return when (verse.chartRuleKey) {
            "JT_TATTVA1_SANJNA_DIGNITIES" -> {
                val strongGrahas = parsed.grahas.filter {
                    it.dignity.contains("Exalt", ignoreCase = true) ||
                        it.dignity.contains("Own", ignoreCase = true) ||
                        it.dignity.contains("Moola", ignoreCase = true) ||
                        it.rasi.lord.equals(it.name, ignoreCase = true)
                }
                val strongList = if (strongGrahas.isEmpty()) {
                    "Lagna Lord ${lagnaLord?.name ?: lagnaRasi.lord} (${lagnaLord?.rasi?.sanskritName ?: ""})"
                } else {
                    strongGrahas.joinToString(", ") { "${it.name} (${it.rasi.sanskritName})" }
                }
                BphsLiveChartApplication(
                    verdictSanskrit = "संज्ञातत्त्व-बलम्: लग्नम्=${lagnaRasi.sanskritName}, बलिनः स्वोच्चस्वक्षेत्रगाः=[$strongList]।",
                    verdictHindi = "संज्ञा-तत्त्व के उच्च/स्वक्षेत्र सूत्रों के अनुसार आपकी कुण्डली में प्रमुख बली ग्रह: [$strongList] हैं।",
                    verdictEnglish = "Per Sanjna Tattva dignity Sutras, key dignified planets in your chart: [$strongList].",
                    badgeLabel = "SANJNA TATTVA: ${strongGrahas.size.coerceAtLeast(1)} DIGNIFIED GRAHA(S)"
                )
            }

            "JT_TATTVA1_SHADBALA_BHAVA_VRIDDHI" -> {
                val topShadbala = shastra.planetMetrics.values.maxByOrNull { it.shadbalaPercent }
                val leaderName = topShadbala?.grahaId?.replaceFirstChar { it.uppercase() } ?: "Sun"
                val ownHouseGrahas = parsed.grahas.filter { it.rasi.lord.equals(it.name, ignoreCase = true) }
                val vriddhiNote = if (ownHouseGrahas.isNotEmpty()) {
                    ownHouseGrahas.joinToString(", ") { "H${it.house} (${it.name} Swakshetra)" }
                } else {
                    "H${lagnaLord?.house ?: 1} (Aspected/energized by Lagna Lord ${lagnaRasi.lord})"
                }
                BphsLiveChartApplication(
                    verdictSanskrit = "षड्बलाग्रणीः: $leaderName (${topShadbala?.shadbalaRupas ?: "6.8"}R) • स्वामियुत-भाववृद्धिः: $vriddhiNote।",
                    verdictHindi = "सूत्र ५५ ('यो यो भावः स्वामिदृष्टो युतो वा') के अनुसार विशेष वृद्धि प्राप्त भाव: $vriddhiNote; सर्वोच्च षड्बली ग्रह: $leaderName (${topShadbala?.shadbalaRupas ?: "6.8"} रूप)।",
                    verdictEnglish = "Per Sutra 55 (Bhava-Vriddhi by own lord/benefics), fortified houses: $vriddhiNote; Shadbala leader: $leaderName (${topShadbala?.shadbalaRupas ?: "6.8"} Rupas).",
                    badgeLabel = "SHADBALA LEADER: ${leaderName.uppercase()} (${topShadbala?.shadbalaRupas ?: "6.8"}R)"
                )
            }

            "JT_TATTVA2_SUTIKA_BIRTH_CHAMBER" -> {
                val rahu = parsed.grahas.firstOrNull { it.id == "rahu" }
                val moonHouse = moon?.house ?: 1
                val planetsBetweenLagnaAndMoon = parsed.grahas.count { it.house in 1..moonHouse }
                BphsLiveChartApplication(
                    verdictSanskrit = "सूतिकातत्त्वम्: लग्नचन्द्रमध्यान्तर्गताः ग्रहाः=$planetsBetweenLagnaAndMoon • राहुः H${rahu?.house ?: 1} (${rahu?.rasi?.sanskritName ?: ""})।",
                    verdictHindi = "सूतिका-तत्त्व सूत्र १ के अनुसार लग्न से चन्द्र (H$moonHouse) के मध्य $planetsBetweenLagnaAndMoon ग्रह स्थित हैं तथा राहु भाव ${rahu?.house ?: 1} (${rahu?.rasi?.sanskritName ?: ""}) में है।",
                    verdictEnglish = "Per Sutika Tattva Sutra 1, $planetsBetweenLagnaAndMoon planets lie across the Ascendant-to-Moon arc (Moon in H$moonHouse); Rahu occupies H${rahu?.house ?: 1}.",
                    badgeLabel = "SUTIKA ARC: $planetsBetweenLagnaAndMoon GRAHAS • MOON H$moonHouse"
                )
            }

            "JT_TATTVA2_BALARISHTA_BHANGA" -> {
                val kendraTrikonaHouses = setOf(1, 4, 5, 7, 9, 10)
                val shieldHolders = listOfNotNull(
                    jupiter?.takeIf { it.house in kendraTrikonaHouses }?.let { "Jupiter in H${it.house}" },
                    venus?.takeIf { it.house in kendraTrikonaHouses }?.let { "Venus in H${it.house}" },
                    lagnaLord?.takeIf { it.house in kendraTrikonaHouses }?.let { "Lagna Lord ${it.name} in H${it.house}" }
                )
                val shieldSummary = if (shieldHolders.isNotEmpty()) {
                    shieldHolders.joinToString(", ")
                } else {
                    "Waxing/Friendly Varga Moon (${moon?.rasi?.sanskritName ?: ""}) & Lagna Lord ${lagnaRasi.lord}"
                }
                BphsLiveChartApplication(
                    verdictSanskrit = "सद्योरक्षा-कवचम् (सूत्र ६२–६५): [$shieldSummary] — सर्वारिष्टनाशनम्।",
                    verdictHindi = "सूतिका-तत्त्व के अरिष्ट-भंग सूत्र ६२–६५ के अनुसार आपकी कुण्डली में रक्षा-कवच: [$shieldSummary] सक्रिय है।",
                    verdictEnglish = "Per Sutika Tattva Sutras 62–65, your active Arishta-Bhanga vitality shield is anchored by [$shieldSummary].",
                    badgeLabel = "ARISHTA-BHANGA SHIELD: ${shieldHolders.size.coerceAtLeast(1)} ACTIVE"
                )
            }

            "JT_TATTVA3_TANU_AYURDAYA_SUTRAS" -> {
                val l1 = houseLord(1)
                val l8 = houseLord(8)
                BphsLiveChartApplication(
                    verdictSanskrit = "तनुनाथः (1L): ${l1?.sanskritName ?: "—"} (H${l1?.house ?: 1}, ${l1?.rasi?.sanskritName ?: ""}) • अष्टमेशः (8L): ${l8?.sanskritName ?: "—"} (H${l8?.house ?: 8}, ${l8?.rasi?.sanskritName ?: ""})।",
                    verdictHindi = "प्रकीर्ण-तत्त्व (विवेक १) के अनुसार लग्नेश ${l1?.name ?: "—"} भाव ${l1?.house ?: 1} में तथा आयु-स्वामी अष्टमेश ${l8?.name ?: "—"} भाव ${l8?.house ?: 8} में स्थित होकर देह-बल और दीर्घायु का निर्धारण करते हैं।",
                    verdictEnglish = "Per Prakirna Viveka 1, 1st Lord ${l1?.name ?: "—"} (H${l1?.house ?: 1}) and 8th Lord ${l8?.name ?: "—"} (H${l8?.house ?: 8}) govern your constitutional vitality and longevity tier.",
                    badgeLabel = "1L: ${l1?.name?.uppercase() ?: "—"} (H${l1?.house ?: 1}) • 8L: ${l8?.name?.uppercase() ?: "—"} (H${l8?.house ?: 8})"
                )
            }

            "JT_TATTVA3_DHANA_KOTIPATI_SUTRAS" -> {
                val l1 = houseLord(1)
                val l2 = houseLord(2)
                val l11 = houseLord(11)
                val arthaBindus = shastra.ashtakavarga.arthaTotal
                BphsLiveChartApplication(
                    verdictSanskrit = "कोटिपति-धनत्रयम्: 1L=${l1?.sanskritName ?: "—"}(H${l1?.house ?: 1}), 2L=${l2?.sanskritName ?: "—"}(H${l2?.house ?: 2}), 11L=${l11?.sanskritName ?: "—"}(H${l11?.house ?: 11}) • अर्थत्रिकोणबिन्दवः=$arthaBindus।",
                    verdictHindi = "धन-विवेक सूत्र B.१४ के अनुसार लग्नेश ${l1?.name ?: "—"} (H${l1?.house ?: 1}), धनेश ${l2?.name ?: "—"} (H${l2?.house ?: 2}) और लाभेश ${l11?.name ?: "—"} (H${l11?.house ?: 11}) आपकी कोष-वृद्धि के स्तम्भ हैं (अर्थ-त्रिकोण बिन्दु: $arthaBindus)।",
                    verdictEnglish = "Per Dhana Viveka Sutra B.14, 1L ${l1?.name ?: "—"} (H${l1?.house ?: 1}), 2L ${l2?.name ?: "—"} (H${l2?.house ?: 2}), and 11L ${l11?.name ?: "—"} (H${l11?.house ?: 11}) anchor your wealth triad ($arthaBindus Artha SAV bindus).",
                    badgeLabel = "DHANA TRIAD: 2L H${l2?.house ?: 2} • 11L H${l11?.house ?: 11} ($arthaBindus BINDUS)"
                )
            }

            "JT_TATTVA3_SAHAJA_VIKRAMA_SUTRAS" -> {
                val l3 = houseLord(3)
                val mars = parsed.grahas.firstOrNull { it.id == "mars" }
                val h3Occupants = parsed.grahas.filter { it.house == 3 }.map { it.name }
                val occText = if (h3Occupants.isEmpty()) "Unoccupied (ruled by ${l3?.name ?: "—"})" else h3Occupants.joinToString(", ")
                BphsLiveChartApplication(
                    verdictSanskrit = "तृतीयेशः (3L): ${l3?.sanskritName ?: "—"} (H${l3?.house ?: 3}) • पराक्रमकारकः भौमः: H${mars?.house ?: 1} (${mars?.rasi?.sanskritName ?: ""})।",
                    verdictHindi = "भ्रातृ-विवेक सूत्र C.१–१८ के अनुसार तृतीयेश ${l3?.name ?: "—"} भाव ${l3?.house ?: 3} में एवं मंगल भाव ${mars?.house ?: 1} में है (तृतीय भाव स्थित ग्रह: $occText)।",
                    verdictEnglish = "Per Sahaja Viveka Sutras C.1–18, 3rd Lord ${l3?.name ?: "—"} is in H${l3?.house ?: 3} and Karaka Mars is in H${mars?.house ?: 1} (3rd House occupants: $occText).",
                    badgeLabel = "3L: ${l3?.name?.uppercase() ?: "—"} (H${l3?.house ?: 3}) • MARS: H${mars?.house ?: 1}"
                )
            }

            "JT_TATTVA3_SUKHA_VAHANA_VIDYA_SUTRAS" -> {
                val l4 = houseLord(4)
                val l5 = houseLord(5)
                BphsLiveChartApplication(
                    verdictSanskrit = "चतुर्थेशः (4L): ${l4?.sanskritName ?: "—"} (H${l4?.house ?: 4}) • वाहनकारकः शुक्रः: H${venus?.house ?: 4} • विद्यापः (5L): ${l5?.sanskritName ?: "—"} (H${l5?.house ?: 5})।",
                    verdictHindi = "सुख-विवेक सूत्र D.१६–५६ के अनुसार चतुर्थेश ${l4?.name ?: "—"} (H${l4?.house ?: 4}), शुक्र (H${venus?.house ?: 4}) और पंचमेश ${l5?.name ?: "—"} (H${l5?.house ?: 5}) आपके भवन, वाहन और उच्च विद्या-योग का निर्माण करते हैं।",
                    verdictEnglish = "Per Sukha Viveka Sutras D.16–56, 4th Lord ${l4?.name ?: "—"} (H${l4?.house ?: 4}), Venus (H${venus?.house ?: 4}), and 5th Lord ${l5?.name ?: "—"} (H${l5?.house ?: 5}) govern your estates, vehicles, and scholarship.",
                    badgeLabel = "4L: ${l4?.name?.uppercase() ?: "—"} (H${l4?.house ?: 4}) • VENUS: H${venus?.house ?: 4}"
                )
            }

            "JT_TATTVA3_PUTRA_BUDDHI_MANTRA_SUTRAS" -> {
                val l5 = houseLord(5)
                val ishtaPlanet = parsed.grahas.firstOrNull { it.house == 5 } ?: l5
                BphsLiveChartApplication(
                    verdictSanskrit = "पञ्चमेशः (5L): ${l5?.sanskritName ?: "—"} (H${l5?.house ?: 5}) • मन्त्रसिद्धिग्रहः: ${ishtaPlanet?.sanskritName ?: "गुरुः"} • जीवः: H${jupiter?.house ?: 5}।",
                    verdictHindi = "सुत-बुद्धि विवेक सूत्र E.१–३० के अनुसार पंचमेश ${l5?.name ?: "—"} (H${l5?.house ?: 5}) तथा पंचम-संबद्ध ग्रह ${ishtaPlanet?.name ?: "Jupiter"} आपकी कुशाग्र प्रज्ञा, संतान एवं इष्ट-मंत्र सिद्धि के आधार हैं।",
                    verdictEnglish = "Per Putra Viveka Sutras E.1–30, 5th Lord ${l5?.name ?: "—"} (H${l5?.house ?: 5}) and 5th-linked ${ishtaPlanet?.name ?: "Jupiter"} govern your intuitive intellect and Mantra Siddhi.",
                    badgeLabel = "5L: ${l5?.name?.uppercase() ?: "—"} (H${l5?.house ?: 5}) • MANTRA GRAHA: ${ishtaPlanet?.name?.uppercase() ?: "JUPITER"}"
                )
            }

            "JT_TATTVA3_RIPU_ROGA_MEDICAL_SUTRAS" -> {
                val l6 = houseLord(6)
                val avk = shastra.avakahada
                val isHarsha = l6?.house in setOf(6, 8, 12)
                BphsLiveChartApplication(
                    verdictSanskrit = "षष्ठेशः (6L): ${l6?.sanskritName ?: "—"} (H${l6?.house ?: 6}) • नाडी-प्रकृतिः: ${avk.nadi} (${avk.tatva}) • ${if (isHarsha) "हर्षयोगः सक्रियः" else "लग्नेश-आरोग्यरक्षा"}।",
                    verdictHindi = "रोग-निदान विवेक (F.१–६०) के अनुसार षष्ठेश ${l6?.name ?: "—"} भाव ${l6?.house ?: 6} में है (${if (isHarsha) "हर्ष विपरीत राजयोग सक्रिय" else "शत्रु-विजय एवं आरोग्य संतुलन"}) तथा आपकी आयुर्वेदिक नाड़ी '${avk.nadi}' (${avk.tatva} तत्त्व) है।",
                    verdictEnglish = "Per Medical Viveka F.1–60, 6th Lord ${l6?.name ?: "—"} is in H${l6?.house ?: 6} (${if (isHarsha) "Harsha Viparita Yoga active" else "Immunity & rival resilience"}) with ${avk.nadi} Nadi (${avk.tatva} element).",
                    badgeLabel = "6L: ${l6?.name?.uppercase() ?: "—"} (H${l6?.house ?: 6}) • NADI: ${avk.nadi.uppercase()}"
                )
            }

            "JT_TATTVA3_KALATRA_VIVAHA_SUTRAS" -> {
                val l7 = houseLord(7)
                val dk = shastra.jaiminiPoints.charaKarakas.firstOrNull { it.code == "DK" }
                BphsLiveChartApplication(
                    verdictSanskrit = "सप्तमेशः (7L): ${l7?.sanskritName ?: "—"} (H${l7?.house ?: 7}, नवांशः ${l7?.navamsaRasi?.sanskritName ?: ""}) • दारकारकः: ${dk?.grahaName ?: "शुक्रः"}।",
                    verdictHindi = "कलत्र-विवेक सूत्र G.१–४० के अनुसार सप्तमेश ${l7?.name ?: "—"} भाव ${l7?.house ?: 7} (D-9 ${l7?.navamsaRasi?.sanskritName ?: ""}) में तथा दारकारक ${dk?.grahaName ?: "Venus"} आपके विवाह एवं विवाहोपरांत भाग्योदय के सूचक हैं।",
                    verdictEnglish = "Per Kalatra Viveka Sutras G.1–40, 7th Lord ${l7?.name ?: "—"} in H${l7?.house ?: 7} (D-9 ${l7?.navamsaRasi?.sanskritName ?: ""}) and Darakaraka ${dk?.grahaName ?: "Venus"} govern marital harmony and post-marriage fortune.",
                    badgeLabel = "7L: ${l7?.name?.uppercase() ?: "—"} (H${l7?.house ?: 7}) • D-9: ${l7?.navamsaRasi?.shortCode ?: "—"}"
                )
            }

            "JT_TATTVA3_BHAGYA_KARMA_SUTRAS" -> {
                val l9 = houseLord(9)
                val l10 = houseLord(10)
                val h10Grahas = parsed.grahas.filter { it.house == 10 }.map { it.name }
                val h10Text = if (h10Grahas.isEmpty()) "Governed by 10L ${l10?.name ?: "—"}" else h10Grahas.joinToString(", ")
                BphsLiveChartApplication(
                    verdictSanskrit = "भाग्येशः (9L): ${l9?.sanskritName ?: "—"} (H${l9?.house ?: 9}) • कर्मेशः (10L): ${l10?.sanskritName ?: "—"} (H${l10?.house ?: 10}) • दशमस्थग्रहाः: [$h10Text]।",
                    verdictHindi = "भाग्य एवं कर्म-विवेक (सूत्र I.१–J.२२) के अनुसार भाग्येश ${l9?.name ?: "—"} (H${l9?.house ?: 9}), दशमेश ${l10?.name ?: "—"} (H${l10?.house ?: 10}) और दशम भाव प्रभाव [$h10Text] आपकी आजीविका एवं पद-प्रतिष्ठा के निर्णायक हैं।",
                    verdictEnglish = "Per Bhagya & Karma Vivekas (I.1–J.22), 9th Lord ${l9?.name ?: "—"} (H${l9?.house ?: 9}), 10th Lord ${l10?.name ?: "—"} (H${l10?.house ?: 10}), and 10th-house influence [$h10Text] shape your career authority.",
                    badgeLabel = "9L: ${l9?.name?.uppercase() ?: "—"} (H${l9?.house ?: 9}) • 10L: ${l10?.name?.uppercase() ?: "—"} (H${l10?.house ?: 10})"
                )
            }

            "JT_TATTVA3_RAJAYOGA_BHANGA_SUTRAS" -> {
                val yogaCount = shastra.classicalYogas.size
                val topYoga = shastra.classicalYogas.firstOrNull()?.name ?: "Kendra-Trikona Raja Yoga"
                val combustCount = parsed.grahas.count { it.isCombust }
                BphsLiveChartApplication(
                    verdictSanskrit = "राजयोगविवेकः: $yogaCount शास्त्रीययोगाः सक्रियाः (प्रमुखः: $topYoga) • अस्तग्रह-परीक्षा: $combustCount।",
                    verdictHindi = "जातकतत्त्व के राजयोग-विवेक के अनुसार आपकी कुण्डली में $yogaCount प्रमुख योग सक्रिय हैं (शीर्ष योग: $topYoga) तथा राजयोग-भंग परीक्षण में $combustCount ग्रह अस्त हैं।",
                    verdictEnglish = "Per Jataka Tattva's Raja-Yoga Viveka, $yogaCount classical yogas are active (led by $topYoga), with $combustCount planet(s) flagged under the Sutra R.85 combustion check.",
                    badgeLabel = "RAJA-YOGA VIVEKA: $yogaCount ACTIVE • TOP: ${topYoga.take(18).uppercase()}"
                )
            }

            "JT_TATTVA3_LABHA_VYAYA_MOKSHA_SUTRAS" -> {
                val l11 = houseLord(11)
                val l12 = houseLord(12)
                val h11Grahas = parsed.grahas.filter { it.house == 11 }.map { it.name }
                BphsLiveChartApplication(
                    verdictSanskrit = "लाभेशः (11L): ${l11?.sanskritName ?: "—"} (H${l11?.house ?: 11}) • व्ययेशः (12L): ${l12?.sanskritName ?: "—"} (H${l12?.house ?: 12}) • लाभगताः: ${if (h11Grahas.isEmpty()) "लाभेशदृष्टिः" else h11Grahas.joinToString()}।",
                    verdictHindi = "लाभ-व्यय विवेक (सूत्र K.१–L.३२) के अनुसार लाभेश ${l11?.name ?: "—"} (H${l11?.house ?: 11}) एवं व्ययेश ${l12?.name ?: "—"} (H${l12?.house ?: 12}) आपके बहु-आयामी धन-लाभ, सद्व्यय और आध्यात्मिक उत्कर्ष को दर्शाते हैं।",
                    verdictEnglish = "Per Labha & Vyaya Vivekas (K.1–L.32), 11th Lord ${l11?.name ?: "—"} (H${l11?.house ?: 11}) and 12th Lord ${l12?.name ?: "—"} (H${l12?.house ?: 12}) govern multi-stream gains, noble expenditure, and spiritual liberation.",
                    badgeLabel = "11L: ${l11?.name?.uppercase() ?: "—"} (H${l11?.house ?: 11}) • 12L: ${l12?.name?.uppercase() ?: "—"} (H${l12?.house ?: 12})"
                )
            }

            "JT_TATTVA4_STRI_JATAKA_SUTRAS" -> {
                val l7 = houseLord(7)
                val l8 = houseLord(8)
                val ul = shastra.jaiminiPoints.upapadaLagna
                BphsLiveChartApplication(
                    verdictSanskrit = "सौभाग्य-माङ्गल्यबलम्: सप्तमेशः=${l7?.sanskritName ?: "—"}(H${l7?.house ?: 7}), अष्टमेशः=${l8?.sanskritName ?: "—"}(H${l8?.house ?: 8}), उपपदम्=${ul.sanskritName}।",
                    verdictHindi = "स्त्री-जातक तत्त्व (सूत्र S.१–३८) के अनुसार सप्तमेश ${l7?.name ?: "—"} (H${l7?.house ?: 7}), मांगल्य-अष्टमेश ${l8?.name ?: "—"} (H${l8?.house ?: 8}) और उपपद लग्न ${ul.sanskritName} दाम्पत्य सौभाग्य एवं कुल-प्रतिष्ठा के स्तम्भ हैं।",
                    verdictEnglish = "Per Stri-Jataka Tattva Sutras S.1–38, 7th Lord ${l7?.name ?: "—"} (H${l7?.house ?: 7}), 8th Mangalya Lord ${l8?.name ?: "—"} (H${l8?.house ?: 8}), and Upapada ${ul.sanskritName} anchor conjugal felicity and honor.",
                    badgeLabel = "SAUBHAGYA AXIS: 7L H${l7?.house ?: 7} • 8L H${l8?.house ?: 8} • UL ${ul.shortCode}"
                )
            }

            else -> {
                val mdPos = parsed.grahas.firstOrNull { it.name.equals(activeMaha?.lord ?: "", ignoreCase = true) }
                val adPos = parsed.grahas.firstOrNull { it.name.equals(activeBhukti?.bhuktiLord ?: "", ignoreCase = true) }
                val dist = if (mdPos != null && adPos != null) {
                    ((adPos.rasi.number - mdPos.rasi.number).mod(12)) + 1
                } else 1
                val gochara = GlobalAstrologySuiteEngine.computeLiveGochara(parsed)
                BphsLiveChartApplication(
                    verdictSanskrit = "दशातत्त्व-फलम्: ${activeMaha?.lord ?: "—"} महादशा → ${activeBhukti?.bhuktiLord ?: "—"} भुक्तिः (दशापतेः $dist-स्थाने) • गोचरः: ${gochara.sadeSatiStatus}।",
                    verdictHindi = "पंचम 'दशा-तत्त्व' सूत्र ५.१०–४२ के अनुसार वर्तमान ${activeMaha?.lord ?: "—"} महादशा → ${activeBhukti?.bhuktiLord ?: "—"} अन्तर्दशा (दशानाथ से ${dist}वाँ भाव) एवं गोचर (${gochara.sadeSatiStatus}) सक्रिय है।",
                    verdictEnglish = "Per Dasha Tattva Sutras 5.10–42, active ${activeMaha?.lord ?: "—"} MD → ${activeBhukti?.bhuktiLord ?: "—"} AD (${dist}th sign from MD lord) is synchronized with live Gochara (${gochara.sadeSatiStatus}).",
                    badgeLabel = "DASHA TATTVA: ${activeMaha?.lord?.uppercase() ?: "—"} → ${activeBhukti?.bhuktiLord?.uppercase() ?: "—"} (${dist}TH)"
                )
            }
        }
    }
}
