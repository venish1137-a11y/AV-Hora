package com.example.data.model

import com.example.data.local.CanonicalShastraVerseEntity

/**
 * Canonical Sanskrit, Hindi, and English Shastra Corpus for the 2 Classical Tajika / Varshaphala
 * (Annual Solar Return / Year Chart) Granthas (#56..#57):
 * 18. Tajika Nilakanthi (ताजिकनीलकण्ठी — नीलकण्ठ दैवज्ञ / Nilakantha Daivajna, 1587 CE)
 * 19. Hayanaratna (हायनरत्नम् — बलभद्र दैवज्ञ / Balabhadra Daivajna, 1649 CE)
 */
object TajikaGranthasCorpus {

    fun getTajikaVerses(): List<CanonicalShastraVerseEntity> = listOf(
        // =====================================================================
        // 18. TAJIKA NILAKANTHI (ताजिकनीलकण्ठी — नीलकण्ठ दैवज्ञ)
        // =====================================================================
        CanonicalShastraVerseEntity(
            id = 1801L,
            granthaCode = "TAJIKA_NILAKANTHI",
            granthaOrder = 18,
            skandhaCode = "SAJNANA_TANTRA",
            chapterNumber = 1,
            verseReference = "Sajnana Tantra (I) • Prakaranas 1–4 • Shlokas 1–38",
            domainCategory = "VARSHAPRAVESHA_MUNTHA_BALA",
            titleSanskrit = "संज्ञातन्त्रम् — वर्षप्रवेशः, मुन्थागतिः, पञ्चवर्गीबलं हर्षबलं च",
            titleHindi = "संज्ञा-तन्त्र — वर्षप्रवेश, मुन्था विचार, पञ्चवर्गी बल एवं चतुर्विध हर्षबल",
            titleEnglish = "Sajnana Tantra I: Solar Return (Varsha Pravesha), Muntha Progression, Panchavargiya & Harsha Bala",
            shlokaSanskrit = """
                जन्मकालिकसूर्यांशकलादिसममागतः ।
                सूर्यो यदा तदा वर्षप्रवेशः कथ्यते बुधैः ॥ १ ॥
                जन्मलग्नाद्गताब्दाढ्याद्राशिर्मुन्था प्रकीर्तिता ।
                नवदशैकादशगा लग्नद्वित्रिपञ्चमगा शुभदा ॥ २ ॥
                चतुःषट्सप्तमाष्टमद्वादशस्था तु कष्टदा ।
                क्षेत्रोच्चहद्दद्रेक्काणनवांशैश्चात्र पञ्चधा ।
                बलं विश्वबलं प्रोक्तं विंशत्यंशैर्विभाजितम् ॥ ३ ॥
                स्वस्थानं स्वगृहं चोच्चं स्त्रीपुंरात्रिदिवाबलम् ।
                चतुर्धा हर्षबलकं पञ्चाधिक्येन कीर्तितम् ॥ ४ ॥
                
                [IAST: janmakālikasūryāṃśakalādisamamāgataḥ |
                sūryo yadā tadā varṣapraveśaḥ kathyate budhaiḥ || 1 ||
                janmalagnādgatābdāḍhyādrāśirmunthā prakīrtitā |
                navadaśaikādaśagā lagnadvitripañcamagā śubhadā || 2 ||
                catuḥṣaṭsaptamāṣṭamadvādaśasthā tu kaṣṭadā |
                kṣetroccahaddadrekkāṇanavāṃśaiścātra pañcadhā |
                balaṃ viśvabalaṃ proktaṃ viṃśatyaṃśairvibhājitam || 3 ||
                svasthānaṃ svagṛhaṃ coccaṃ strīpuṃrātridivābalam |
                caturdhā harṣabalakaṃ pañcādhikyena kīrtitam || 4 ||]
            """.trimIndent(),
            arthHindi = """
                नीलकण्ठ दैवज्ञ प्रणीत 'ताजिकनीलकण्ठी' (१५८७ ई०) के प्रथम भाग 'संज्ञातन्त्र' में वार्षिक कुण्डली (वर्षप्रवेश) के आधारभूत गणित एवं बल-निरूपण का विधान है:
                १. वर्षप्रवेश (Varsha Pravesha): जन्म समय पर सूर्य जिस राशि, अंश, कला और विकला पर स्थित था, प्रत्येक वर्ष जब गोचरवश सूर्य पुनः ठीक उसी स्पष्टांश (Exact Natal Solar Longitude) पर पहुँचता है, उस क्षण की कुण्डली को 'वर्षप्रवेश कुण्डली' कहते हैं।
                २. मुन्था (Muntha Progression): जन्मलग्न की राशि संख्या में गत (पूर्ण हुए) वर्षों की संख्या जोड़कर १२ से भाग देने पर जो शेष बचे, वह उस वर्ष की 'मुन्था' राशि होती है (मुन्था प्रतिवर्ष १ राशि या प्रतिमाह २°३०' आगे बढ़ती है)। वर्षलग्न से ९, १०, ११ तथा १, २, ३, ५ भावों में स्थित मुन्था राजसम्मान, धनलाभ और आरोग्य देती है; किन्तु ४, ६, ७, ८, १२ भावों में मुन्था रोग, व्यय एवं विघ्न देती है (यदि शुभग्रह से युक्त/दृष्ट न हो)।
                ३. पञ्चवर्गी बल (Panchavargiya / Vishvabala): ताजिक शास्त्र में ग्रहों के ५ वर्गों—(क) क्षेत्र/राशि (३० अंक), (ख) उच्च (२० अंक), (ग) हद्द/Hadda (१५ अंक), (घ) द्रेक्काण (१० अंक) और (ङ) नवांश (५ अंक)—के कुल ८० अंकों को ४ से भाग देकर २० विश्वबल (Vishvabala) में मापा जाता है। १५ से अधिक विश्वबल श्रेष्ठ, १०–१५ मध्यम तथा १० से कम निर्बल माना जाता है।
                ४. हर्षबल (Four-fold Harsha Bala): प्रत्येक ग्रह को ४ स्थितियों में ५-५ अंक (कुल २० अंक) का हर्षबल मिलता है—(१) स्वस्थान (सूर्य ९वें, चन्द्र ३रे, मंगल ६ठे, बुध १ले, गुरु ११वें, शुक्र ५वें, शनि १२वें भाव में), (२) स्वराशि या उच्च राशि में, (३) स्त्री-पुरुष भाव के अनुकूल होने पर (स्त्री ग्रह १,२,३,७,८,९ भावों में; पुरुष ग्रह ४,५,६,१०,११,१२ भावों में), तथा (४) दिन में पुरुष ग्रह एवं रात्रि में स्त्री ग्रह होने पर।
            """.trimIndent(),
            meaningEnglish = """
                In the Sajnana Tantra of Acharya Nilakantha Daivajna's Tajika Nilakanthi (composed 1587 CE), the mathematical foundations of the yearly chart (Varshaphala) are established:
                1. Varsha Pravesha (Solar Return): The exact moment each year when the transiting Sun returns to the precise degree, minute, and second of its natal sidereal longitude is the Varsha Pravesha, for which the annual chart is cast.
                2. Muntha (Annual Progressed Ascendant): Adding the number of completed years of age to the natal Ascendant sign number (modulo 12) yields the Muntha sign for the year. Muntha placed in the 9th, 10th, 11th, 1st, 2nd, 3rd, or 5th house from the Varsha Lagna confers prosperity, authority, and vitality; in the 4th, 6th, 7th, 8th, or 12th house, it brings obstacles or health strain unless aspected by benefics.
                3. Panchavargiya Bala (Five-fold Dignity / Vishvabala): Planetary strength in Tajika is measured across five divisions—Kshetra/Rasi (max 30), Uchcha/Exaltation (max 20), Hadda/Terms (max 15), Drekkana (max 10), and Navamsa (max 5)—divided by 4 to yield a 20-point scale called Vishvabala.
                4. Harsha Bala (Four-fold Joy): A planet gains 5 points each (up to 20) for: (a) occupying its joyful house (Sun H9, Moon H3, Mars H6, Mercury H1, Jupiter H11, Venus H5, Saturn H12), (b) occupying its own or exaltation sign, (c) matching feminine/masculine house polarity, and (d) diurnal/nocturnal sect alignment.
            """.trimIndent(),
            chartRuleKey = "TN_SAJNANA_MUNTHA_BALA"
        ),
        CanonicalShastraVerseEntity(
            id = 1802L,
            granthaCode = "TAJIKA_NILAKANTHI",
            granthaOrder = 18,
            skandhaCode = "SAJNANA_TANTRA",
            chapterNumber = 2,
            verseReference = "Sajnana Tantra (I) • Prakaranas 5–6 • Shlokas 1–64",
            domainCategory = "SHODASHA_TAJIKA_YOGAS",
            titleSanskrit = "ताजिकदृष्टिर्दीप्तांशाः षोडशताजिकयोगाश्च (इक्कबाल-इत्थशालादयः)",
            titleHindi = "ताजिक मित्र-शत्रु दृष्टियाँ, दीप्तांश एवं १६ ताजिक योग (इक्कबाल, इत्थशाल, कम्बूल, नक्त, यमया आदि)",
            titleEnglish = "Sajnana Tantra II: Tajika Aspects, Deeptamsha Orbs & the 16 Canonical Tajika Yogas",
            shlokaSanskrit = """
                पञ्चमनवमत्र्येकादशस्था मित्रदृष्टयः ।
                चतुर्थदशमसप्तैकस्थाः स्युः शत्रुदृष्टयः ॥ १ ॥
                रवेः पञ्चदशांशाः स्युश्चन्द्रस्य द्वादश स्मृताः ।
                भौमस्याष्टौ बुधस्याद्रिर्गुरोर्नव भृगोर्मुनिः ।
                शनेर्नवांशा दीप्तांशा योज्या योगविवेचने ॥ २ ॥
                इक्कबालोन्दुवारश्च इत्थशालस्तथेश्रफः ।
                नक्तं च यमया चैव मणऊः कम्बूल एव च ॥ ३ ॥
                गैरिकम्बूलखल्लासररद्दा दुफालिकुत्थकः ।
                दुत्थोत्थदविरस्तम्बिरकुत्थौ दुरफः क्रमात् ॥ ४ ॥
                शीघ्रगोऽल्पलवः पश्चान्मन्दगोऽधिकभागतः ।
                दीप्तांशान्तर्गते योग इत्थशालः समृद्धिकृत् ॥ ५ ॥
                
                [IAST: pañcamanavamatryekādaśasthā mitradṛṣṭayaḥ |
                caturthadaśamasaptaikasthāḥ syuḥ śatrudṛṣṭayaḥ || 1 ||
                raveḥ pañcadaśāṃśāḥ syuścandrasya dvādaśa smṛtāḥ |
                bhaumasyāṣṭau budhasyādrirgurornava bhṛgormuniḥ |
                śanernavāṃśā dīptāṃśā yojyā yogavivecane || 2 ||
                ikkabālonduvāraśca itthaśālastatheśraphaḥ |
                naktaṃ ca yamayā caiva maṇaūḥ kambūla eva ca || 3 ||
                gairikambūlakhallāsararaddā duphālikutthakaḥ |
                dutthotthadavirastambirakutthau duraphaḥ kramāt || 4 ||
                śīghrago'lpalavaḥ paścānmandago'dhikabhāgataḥ |
                dīptāṃśāntargate yoga itthaśālaḥ samṛddhikṛt || 5 ||]
            """.trimIndent(),
            arthHindi = """
                संज्ञातन्त्र के इस प्रकरण में ताजिक दृष्टियों, ग्रहों के दीप्तांश (Orbs of Influence) और प्रसिद्ध १६ ताजिक योगों का निरूपण है:
                १. ताजिक दृष्टियाँ (Tajika Aspects): ताजिक में दृष्टियाँ मित्रता व शत्रुता पर आधारित हैं—(क) ५/९ (त्रिकोण) और ३/११ भावों की दृष्टि 'मित्र दृष्टि' (Friendly / Sneha Drishti) है जो सुखपूर्वक कार्य सिद्ध करती है; (ख) १/७ (सप्तम/युति) और ४/१० (केन्द्र) की दृष्टि 'शत्रु दृष्टि' (Hostile / Virodha Drishti) है जो संघर्ष देती है; (ग) २/१२ और ६/८ में दृष्टि नहीं होती (सम/उदासीन)।
                २. दीप्तांश (Deeptamsha Orbs): सूर्य १५°, चन्द्र १२°, मंगल ८°, बुध ७°, गुरु ९°, शुक्र ७° और शनि ९°—दो ग्रहों के दीप्तांशों के योग के आधे (Mean Orb) के भीतर होने पर ही ताजिक योग घटित होता है।
                ३. १६ ताजिक योग (16 Tajika Yogas):
                   (१) इक्कबाल (Ikabala): सभी ग्रह केन्द्र (१,४,७,१०) व पणफर (२,५,८,११) में हों—राजयोग व ऐश्वर्य।
                   (२) इन्दुवार (Induvara): सभी ग्रह आपोक्लिम (३,६,९,१२) में हों—निष्फलता।
                   (३) इत्थशाल (Ithasala): तीव्रगति ग्रह कम अंशों पर और मन्दगति ग्रह अधिक अंशों पर दीप्तांश के भीतर दृष्टि सम्बन्ध बनाए—कार्यसिद्धि का सर्वोच्च योग (वर्तमान, भविष्यत् व पूर्ण इत्थशाल)।
                   (४) ईश्रफ/मुसरिफ (Ishrafa): तीव्रगति ग्रह १ अंश भी आगे निकल जाए—अवसर निकल जाना।
                   (५) नक्त (Nakta): दो ग्रहों में दृष्टि न हो पर मध्य में तीव्रगति ग्रह दोनों से दृष्टि कर प्रकाश का स्थानान्तरण करे—मध्यस्थ द्वारा सिद्धि।
                   (६) यमया (Yamaya): दो तीव्रगति ग्रह एक मन्दगति ग्रह से इत्थशाल करें—सहयोगियों से कार्यसिद्धि।
                   (७) मणऊ (Manau): इत्थशाल के मध्य शनि/मंगल की शत्रु दृष्टि से विघ्न।
                   (८) कम्बूल (Kamboola): लग्नेश-कार्येश में इत्थशाल हो और चन्द्रमा भी उनमें से किसी से इत्थशाल करे—सर्वोच्च सफलता।
                   (९–१६) गैरिकम्बूल, खल्लासर (चन्द्र का शून्य गमन), रद्द (वक्री/अस्त/६-८-१२ से योगभंग), दुफालिकुत्थ, दुत्थोत्थदविर, तम्बिर, कुत्थ और दुरफ।
            """.trimIndent(),
            meaningEnglish = """
                Sajnana Tantra Chapters 5–6 define Tajika aspect theory, planetary orbs (Deeptamsha), and the 16 Tajika Yogas:
                1. Tajika Aspects (Drishti): Aspects are geometric: 5th/9th (Trine) and 3rd/11th (Sextile) are Friendly Aspects (Mitra Drishti) bringing effortless help; 1st/7th (Conjunction/Opposition) and 4th/10th (Square) are Hostile Aspects (Shatru Drishti) requiring struggle; 2nd/12th and 6th/8th have no aspect.
                2. Deeptamsha (Orbs of Light): Sun 15°, Moon 12°, Mars 8°, Mercury 7°, Jupiter 9°, Venus 7°, Saturn 9°. Two planets enter yoga when their longitudinal separation is within the average of their respective Deeptamshas.
                3. The 16 Tajika Yogas:
                   - Ikabala (1): Planets in Kendras/Panapharas (fortune and rise) vs. Induvara (2): planets in Apoklimas.
                   - Ithasala (3): Applying aspect where the faster planet at a lower degree approaches a slower planet at a higher degree within orb—transfers power and guarantees fulfillment of the signified house.
                   - Ishrafa (4): Separating aspect where the faster planet has passed the slower planet.
                   - Nakta (5, Translation of Light) & Yamaya (6, Collection of Light): Third-party mediation yogas.
                   - Manau (7, Frustration by Mars/Saturn), Kamboola (8, Ithasala reinforced by Moon's applying aspect), Gairi-Kamboola (9), Khallasara (10, Void of Course), Radda (11, Cancellation via retrograde/combustion/cadent placement), Duhphali-Kuttha (12), Dutthottha-Davira (13), Tambira (14), Kuttha (15), and Durapha (16).
            """.trimIndent(),
            chartRuleKey = "TN_SHODASHA_TAJIKA_YOGAS"
        ),
        CanonicalShastraVerseEntity(
            id = 1803L,
            granthaCode = "TAJIKA_NILAKANTHI",
            granthaOrder = 18,
            skandhaCode = "VARSHA_TANTRA",
            chapterNumber = 3,
            verseReference = "Varsha Tantra (II) • Prakaranas 1–7 • Shlokas 1–76",
            domainCategory = "VARSHESHVARA_BHAVA_PHALA",
            titleSanskrit = "वर्षतन्त्रम् — पञ्चाधिकारिणो वर्षेश्वरनिर्णयो द्वादशभावफलं च",
            titleHindi = "वर्ष-तन्त्र — पञ्चाधिकारी, वर्षेश्वर निर्णय एवं द्वादश भावों का वार्षिक फल",
            titleEnglish = "Varsha Tantra I: The Five Office-Bearers (Pancha-Adhikaris), Varsheshvara Selection & 12 Annual Houses",
            shlokaSanskrit = """
                जन्मेशोब्दपतिर्मुन्थानाथो दिननिशाधिपः ।
                त्रिराशिपतिरित्येते पञ्चाधिकारिणः स्मृताः ॥ १ ॥
                एषां मध्ये बली यस्तु लग्नं पश्यति खेचरः ।
                स वर्षपः समाख्यातो वर्षे शुभफलप्रदः ॥ २ ॥
                यदि न कोऽपि वीक्षेत तदा मुन्थापतिर्भवेत् ।
                चन्द्रो वा लग्नवीक्षी चेद्वर्षनाथः प्रकीर्तितः ॥ ३ ॥
                वर्षेशो बलवान् सौम्यः केन्द्रत्रिकोणसंस्थितः ।
                इत्थशालयुतो वर्षे राज्यलक्ष्मीसुखप्रदः ॥ ४ ॥
                
                [IAST: janmeśobdapatirmunthānātho dinaniśādhipaḥ |
                trirāśipatirityete pañcādhikāriṇaḥ smṛtāḥ || 1 ||
                eṣāṃ madhye balī yastu lagnaṃ paśyati khecaraḥ |
                sa varṣapaḥ samākhyāto varṣe śubhaphalapradaḥ || 2 ||
                yadi na ko'pi vīkṣeta tadā munthāpatirbhavet |
                candro vā lagnavīkṣī cedvarṣanāthaḥ prakīrtitaḥ || 3 ||
                varṣeśo balavān saumyaḥ kendratrikoṇasaṃsthitaḥ |
                itthaśālayuto varṣe rājyalakṣmīsukhapradaḥ || 4 ||]
            """.trimIndent(),
            arthHindi = """
                'ताजिकनीलकण्ठी' के द्वितीय भाग 'वर्षतन्त्र' में वर्षेश्वर (Lord of the Year / Varsheshvara) के चयन एवं बारह भावों के वार्षिक फल का विधान है:
                १. पञ्चाधिकारी (Five Office-Bearers): वर्ष कुण्डली में ५ मुख्य पदाधिकारी होते हैं—(१) जन्मलग्नेश (Natal Ascendant Lord), (२) वर्षलग्नेश (Solar Return Ascendant Lord), (३) मुन्थेश (Lord of the Muntha Sign), (४) दिन-रात्रि पति (दिन के वर्षप्रवेश में सूर्यराशि का स्वामी; रात्रि में चन्द्रराशि का स्वामी), तथा (५) त्रिराशिपति (Tri-Rashi Lord of the Varsha Lagna)।
                २. वर्षेश्वर चयन का नियम (Varsheshvara Selection): इन पाँच अधिकारियों में से जो ग्रह सर्वाधिक पञ्चवर्गी बल (विश्वबल) से युक्त हो और वर्षलग्न को देखता हो (ताजिक दृष्टि रखता हो), वही उस वर्ष का 'वर्षेश्वर' (Varsheshvara) बनता है। यदि कोई भी वर्षलग्न को न देखे, तो मुन्थेश या लग्न को देखने वाला चन्द्रमा वर्षेश्वर होता है।
                ३. वर्षेश्वर फल: यदि वर्षेश्वर उच्च/स्वराशि का होकर केन्द्र-त्रिकोण में हो तथा शुभ ग्रहों से इत्थशाल या कम्बूल योग बनाए, तो संपूर्ण वर्ष आरोग्य, पदोन्नति, धनलाभ और पारिवारिक उत्सव से परिपूर्ण रहता है। यदि वर्षेश्वर ६, ८, १२ में अस्त या वक्री होकर पापग्रहों से पीड़ित हो, तो संघर्ष एवं स्वास्थ्य-बाधा होती है।
                ४. द्वादश भाव विचार: वर्षलग्नेश एवं प्रत्येक भाव के स्वामी का इत्थशाल योग उस-उस भाव के वार्षिक फलों (जैसे सप्तमेश से विवाह, दशमेश से राज्यलाभ, एकादशेश से अर्थलाभ) को त्वरित फलित करता है।
            """.trimIndent(),
            meaningEnglish = """
                In the Varsha Tantra of Tajika Nilakanthi, Acharya Nilakantha formulates the selection of the Varsheshvara (Year Lord) and annual house judgements:
                1. The Five Office-Bearers (Pancha-Adhikaris): Five rulers compete for sovereignty of the year: (a) Natal Ascendant Lord (Janmesha), (b) Solar Return Ascendant Lord (Abdapati), (c) Muntha Lord (Munthanatha), (d) Day/Night Ruler (Sun's sign lord for a daytime return; Moon's sign lord for a nighttime return), and (e) Tri-Rashi-Pati (Triplicity lord of the Varsha Lagna).
                2. Varsheshvara Selection Rule: Among these five office-bearers, the planet possessing the highest Panchavargiya Vishvabala that also casts a Tajika aspect upon the Varsha Lagna is crowned Varsheshvara (Lord of the Year). If none aspects the Ascendant, the Muntha Lord or an aspecting Moon assumes the office.
                3. Annual Judgement: A strong Varsheshvara placed in a Kendra or Trikona forming Ithasala or Kamboola Yoga bestows health, career elevation, and prosperity throughout the year; if afflicted in the 6th, 8th, or 12th house, it warns of obstacles.
                4. Twelve House Synthesis: Each house in the yearly chart is judged by whether its lord forms an applying Ithasala with the Ascendant lord, Muntha lord, or Varsheshvara.
            """.trimIndent(),
            chartRuleKey = "TN_VARSHESHVARA_BHAVA"
        ),
        CanonicalShastraVerseEntity(
            id = 1804L,
            granthaCode = "TAJIKA_NILAKANTHI",
            granthaOrder = 18,
            skandhaCode = "VARSHA_TANTRA",
            chapterNumber = 4,
            verseReference = "Varsha Tantra (II) • Prakaranas 8–12 • Shlokas 1–52",
            domainCategory = "SAHAMS_MUDDA_PATYAYINI_DASHA",
            titleSanskrit = "पञ्चाशत्सहमस्फुटाः पुण्यराजविवाहसहमानि मुद्दा-पात्यायिनीदशे च",
            titleHindi = "५० सहम स्फुट (पुण्य, राज, यश, विवाह, कर्म सहम) तथा वार्षिक मुद्दा एवं पात्यायिनी दशा",
            titleEnglish = "Varsha Tantra II: The 50 Sahams (Sensitive Lots) & Annual Mudda and Patyayini Dashas",
            shlokaSanskrit = """
                चन्द्राद्यूनाद्दिवा भानुं रात्रौ चन्द्राद्रविं त्यजेत् ।
                लग्नं युञ्ज्यात्पुण्यसहमं सर्वसम्पत्तिकारकम् ॥ १ ॥
                रवेः पुण्यं दिवा शोध्यं रात्रौ पुण्याद्दिवाकरम् ।
                लग्नयुक्तं भवेद्वापि राज्यसहममुत्तमम् ॥ २ ॥
                शुक्राच्छनिं त्यजेल्लग्नं युञ्ज्याद्विवाहसहमम् ।
                सहमेश इत्थशालस्थो निजकालफलप्रदः ॥ ३ ॥
                जन्मभुक्त्यनुसारेण दिवसा मुद्दिका दशा ।
                स्पष्टांशक्रमतो ज्ञेया पात्यायिनी दशा बुधैः ॥ ४ ॥
                
                [IAST: candrādyūnāddivā bhānuṃ rātrau candrādraviṃ tyajet |
                lagnaṃ yuñjyātpuṇyasahamaṃ sarvasampattikārakam || 1 ||
                raveḥ puṇyaṃ divā śodhyaṃ rātrau puṇyāddivākaram |
                lagnayuktaṃ bhavedvāpi rājyasahamamuttamam || 2 ||
                śukrācchaniṃ tyajellagnaṃ yuñjyādvivāhasahamam |
                sahameśa itthaśālastho nijakālaphalapradaḥ || 3 ||
                janmabhuktyanusāreṇa divasā muddikā daśā |
                spaṣṭāṃśakramato jñeyā pātyāyinī daśā budhaiḥ || 4 ||]
            """.trimIndent(),
            arthHindi = """
                वर्षतन्त्र के उत्तरार्ध में नीलकण्ठ दैवज्ञ ५० सहमों (Sensitive Mathematical Lots) के साधन तथा वार्षिक दशाओं (मुद्दा और पात्यायिनी) का निरूपण करते हैं:
                १. सहम साधन (50 Sahams): दो ग्रहों के स्पष्टांश के अन्तर में वर्षलग्न जोड़ने से 'सहम' प्राप्त होता है (रात्रि के वर्षप्रवेश में प्रायः क्रम उलट जाता है, तथा यदि घटाने से लग्न उस अन्तर के बीच न पड़े तो १ राशि/३०° जोड़ा जाता है):
                   - पुण्य सहम (Punya Sahama / Lot of Fortune): दिन में `चन्द्र − सूर्य + लग्न`; रात्रि में `सूर्य − चन्द्र + लग्न`। यह समस्त सौभाग्य एवं धर्म-सम्पदा का मूल सहम है।
                   - राज सहम (Raja Sahama): दिन में `पुण्य सहम − सूर्य + लग्न` (या शनि-चन्द्र से); यह पदोन्नति और राजसम्मान दर्शाता है।
                   - विवाह सहम (Vivaha Sahama): `शुक्र − शनि + लग्न`।
                   - अन्य प्रमुख सहम: विद्या, यश, मित्र, माहात्म्य, भ्रातृ, पितृ, मातृ, पुत्र (`गुरु − चन्द्र + लग्न`), कर्म (`मंगल − बुध + लग्न`), धन, रोग, मृत्यु और परदेश सहम।
                   - सहम फल नियम: जब सहम का स्वामी (Sahamesha) अपने सहम को देखता हो अथवा लग्नेश/वर्षेश्वर से इत्थशाल करे, तब वह सहम निश्चित रूप से फल देता है।
                २. मुद्दा दशा (Mudda / Vimshottari Annual Dasha): जन्म नक्षत्र और गत वर्षों के योग (`(जन्म नक्षत्र + गत वर्ष − २) mod ९`) से ३६० दिनों में विंशोत्तरी क्रम से (सूर्य १८ दिन, चन्द्र ३०, मंगल २१, राहु ५४, गुरु ४८, शनि ५७, बुध ५१, केतु २१, शुक्र ६० दिन) मुद्दा दशा चलती है।
                ३. पात्यायिनी दशा (Patyayini Dasha): वर्ष कुण्डली में सातों ग्रहों और लग्न को उनके स्पष्ट अंश-कला (0°–30°) के आरोही क्रम में रखकर 'कृषियन' (Spotted Degrees) के अनुपात से वर्ष के दिनों का विभाजन पात्यायिनी दशा कहलाता है।
            """.trimIndent(),
            meaningEnglish = """
                In the concluding chapters of Varsha Tantra, Nilakantha details the 50 Sahams (Sensitive Lots) and the annual Dasha timing systems:
                1. The 50 Sahams (Mathematical Lots): Calculated by taking the longitudinal arc from Significator A to Significator B and projecting it from the Varsha Lagna (reversing A and B at night, and adding 30° if the Ascendant does not lie along the arc):
                   - Punya Sahama (Lot of Fortune): Day = `Moon − Sun + Lagna`; Night = `Sun − Moon + Lagna`. Governs overall fortune, virtue, and wealth.
                   - Raja Sahama (Lot of Authority): Governs royal favor, promotion, and high office.
                   - Vivaha Sahama (Lot of Marriage): `Venus − Saturn + Lagna`.
                   - Putra Sahama (`Jupiter − Moon + Lagna`), Karma Sahama (`Mars − Mercury + Lagna`), Vidya, Yashas, Mitra, Dhana, Paradesha, Roga, and Mrityu Sahams.
                   - Activation Rule: A Sahama bears fruit when its sign lord (Sahamesha) aspects the Sahama degree or forms an Ithasala with the Ascendant lord or Varsheshvara.
                2. Mudda Dasha (Annual 360-Day Dasha): Scales the 120-year Vimshottari Dasha down to 360 solar days (Sun 18d, Moon 30d, Mars 21d, Rahu 54d, Jupiter 48d, Saturn 57d, Mercury 51d, Ketu 21d, Venus 60d), starting from `(Natal Nakshatra + Completed Years − 2) mod 9`.
                3. Patyayini Dasha: Sorts the 7 planets and Ascendant in ascending order of their degrees within signs (Krishiyana) and allocates annual days proportionally to the degree differences between consecutive planets.
            """.trimIndent(),
            chartRuleKey = "TN_SAHAMS_MUDDA_DASHA"
        ),

        // =====================================================================
        // 19. HAYANARATNA (हायनरत्नम् — बलभद्र दैवज्ञ)
        // =====================================================================
        CanonicalShastraVerseEntity(
            id = 1901L,
            granthaCode = "HAYANARATNA",
            granthaOrder = 19,
            skandhaCode = "PURVA_ARDHA_SIDDHANTA",
            chapterNumber = 1,
            verseReference = "Adhyayas 1–2 • ताजिकसिद्धान्त-बलविवेकः • Shlokas 1–88",
            domainCategory = "DHRUVANKA_HADDA_DVADASHAVARGA",
            titleSanskrit = "हायनरत्नम् (अ० १–२) — ध्रुवाङ्कसाधनं हद्दत्रिराशिपतयो द्वादशवर्गीबलं च",
            titleHindi = "हायनरत्न (अध्याय १–२) — ध्रुवाङ्क वर्षप्रवेश, हद्द, त्रिराशिपति एवं पञ्चवर्गी/द्वादशवर्गी बल",
            titleEnglish = "Hayanaratna (Adhyayas 1–2): Dhruvanka Solar Return, Hadda Bounds, Tri-Rashi Lords & 12-Fold Strength",
            shlokaSanskrit = """
                समरसिंहतेजःसिंहनीलकण्ठादिसम्मतान् ।
                सङ्गृह्य ताजिकग्रन्थान् क्रियते हायनरत्नकम् ॥ १ ॥
                गताब्दैर्गुणितो ध्रुवो जन्मवारयुतो भवेत् ।
                सप्ततष्टो वर्षवारो घटिकादिसमन्वितः ॥ २ ॥
                क्षेत्रं होरा च द्रेक्काणस्तुर्यांशः सप्तमांशकः ।
                नवांशो दशमांशश्च द्वादशांशः षोडशांशकः ।
                विंशांशो भांशकस्त्रिंशांशश्चेति द्वादशवर्गकम् ॥ ३ ॥
                रात्रौ दिवा च विज्ञेयास्त्रिराशिपतयः क्रमात् ।
                हद्दबलं च विज्ञेयं ताजिकोक्तक्रमेण वै ॥ ४ ॥
                
                [IAST: samarasiṃhatejaḥsiṃhanīlakaṇṭhādisammatān |
                saṅgṛhya tājikagranthān kriyate hāyanaratnakam || 1 ||
                gatābdairguṇito dhruvo janmavārayuto bhavet |
                saptataṣṭo varṣavāro ghaṭikādisamanvitaḥ || 2 ||
                kṣetraṃ horā ca drekkāṇasturyāṃśaḥ saptamāṃśakaḥ |
                navāṃśo daśamāṃśaśca dvādaśāṃśaḥ ṣoḍaśāṃśakaḥ |
                viṃśāṃśo bhāṃśakastriṃśāṃśaśceti dvādaśavargakam || 3 ||
                rātrau divā ca vijñeyāstrirāśipatayaḥ kramāt |
                haddabalaṃ ca vijñeyaṃ tājikoktakrameṇa vai || 4 ||]
            """.trimIndent(),
            arthHindi = """
                आचार्य बलभद्र दैवज्ञ विरचित 'हायनरत्नम्' (१६४९ ई०) ताजिक शास्त्र का सर्वाधिक प्रामाणिक एवं बृहत् विश्वकोश है, जिसमें समरसिंह, तेजःसिंह, नीलकण्ठ और यवनाचार्यों के मतों का समन्वय है:
                १. ध्रुवाङ्क एवं वर्षप्रवेश साधन (Dhruvanka & Solar Return): १ सौर वर्ष में ३६५ दिन, १५ घटी, ३१ पल, ३० विपल (अर्थात् ७ से भाग देने पर १ दिन १५ घटी ३१ पल ३० विपल का वार्षिक ध्रुवाङ्क) होता है। गत वर्षों को इस ध्रुवाङ्क से गुणा कर जन्मवार व जन्मघटी में जोड़ने पर वर्षप्रवेश का स्पष्ट वार व समय प्राप्त होता है।
                २. हद्द एवं त्रिराशिपति (Hadda Bounds & Tri-Rashi Lords): बलभद्र प्रत्येक राशि के ३० अंशों में सूर्य-चन्द्र को छोड़कर ५ ताराग्रहों (गुरु, शुक्र, बुध, मंगल, शनि) की असमान 'हद्द' (Egyptian/Tajika Bounds) तथा १२ राशियों के दिन-रात्रि भेद से त्रिराशिपतियों का सूक्ष्म नियम स्पष्ट करते हैं।
                ३. द्वादशवर्गी एवं पञ्चवर्गी बल (Dvadashavargiya & Panchavargiya Bala): हायनरत्न में पञ्चवर्गी बल (क्षेत्र, उच्च, हद्द, द्रेक्काण, नवांश) के साथ-साथ द्वादशवर्ग (राशि, होरा, द्रेक्काण, चतुर्थांश, सप्तमांश, नवांश, दशमांश, द्वादशांश, षोडशांश, विंशांश, सप्तविंशांश और त्रिंशांश) में शुभ/मित्र वर्गों की गणना से ग्रहों के वास्तविक बलाबल का निर्णय किया गया है।
            """.trimIndent(),
            meaningEnglish = """
                Composed in 1649 CE by court astronomer Balabhadra Daivajna, Hayanaratna ("The Jewel of the Year") is the supreme encyclopedic treatise on Tajika Varshaphala, synthesizing Samarasimha, Tejahsimha, and Nilakantha:
                1. Dhruvanka & Exact Solar Return: Each sidereal solar year exceeds 52 weeks by 1 day, 15 ghatis, 31 palas, and 30 vipalas (the annual Dhruvanka). Multiplying completed years by this constant and adding the natal weekday and time yields the exact Varsha Pravesha epoch.
                2. Hadda (Planetary Bounds) & Tri-Rashi-Patis: Balabhadra codifies the unequal degree bounds (Hadda) of the five non-luminary planets (Jupiter, Venus, Mercury, Mars, Saturn) across all 12 signs, alongside the diurnal and nocturnal Tri-Rashi-Patis (Triplicity rulers).
                3. Dvadashavargiya & Panchavargiya Bala: Alongside the 20-unit Panchavargiya Vishvabala, Balabhadra evaluates the 12-fold divisional dignity (Dvadashavarga: D-1, D-2, D-3, D-4, D-7, D-9, D-10, D-12, D-16, D-20, D-27, and D-30) to distinguish lasting royal fortune from superficial strength.
            """.trimIndent(),
            chartRuleKey = "HR_DHRUVANKA_DVADASHAVARGA"
        ),
        CanonicalShastraVerseEntity(
            id = 1902L,
            granthaCode = "HAYANARATNA",
            granthaOrder = 19,
            skandhaCode = "PURVA_ARDHA_SIDDHANTA",
            chapterNumber = 3,
            verseReference = "Adhyayas 3–4 • दृष्टि-षोडशयोगनिर्णयः • Shlokas 1–112",
            domainCategory = "MUTTHASHILA_KAMBOOLA_RADDA",
            titleSanskrit = "हायनरत्नम् (अ० ३–४) — स्फुटदृष्टिकला मुत्थशिलकम्बूलरद्दयोगानां सूक्ष्मविवेकः",
            titleHindi = "हायनरत्न (अध्याय ३–४) — स्फुट ताजिक दृष्टि, मुत्थशिल (इत्थशाल), कम्बूल के ३६ भेद एवं रद्द-मणऊ विवेक",
            titleEnglish = "Hayanaratna (Adhyayas 3–4): Exact Aspectual Orbs, Muthashila/Ithasala, 36 Kamboola Grades & Radda/Manau",
            shlokaSanskrit = """
                प्रत्यक्षस्नेहदृष्टिश्च गुप्तवैरदृगेव च ।
                षष्टिभागक्रमेणात्र दृष्टिबलं प्रकल्पयेत् ॥ १ ॥
                लग्नेशकार्यनाथाभ्यां मुत्थशिलो यदा भवेत् ।
                इन्दुना सहितो दृष्टः कम्बूलः स उदाहृतः ॥ २ ॥
                उत्तमो मध्यमो हीनः कम्बूलो बलभेदतः ।
                षट्त्रिंशद्भेदतो ज्ञेयः सर्वकार्यसमृद्धिकृत् ॥ ३ ॥
                वक्रास्तनीचगैर्योगो रद्दसंज्ञो विनिष्फलः ।
                कुजमन्दांतराघातान्मनऊः कार्यनाशकृत् ॥ ४ ॥
                
                [IAST: pratyakṣasnehadṛṣṭiśca guptavairadṛgeva ca |
                ṣaṣṭibhāgakrameṇātra dṛṣṭibalaṃ prakalpayet || 1 ||
                lagneśakāryanāthābhyāṃ mutthaśilo yadā bhavet |
                indunā sahito dṛṣṭaḥ kambūlaḥ sa udāhṛtaḥ || 2 ||
                uttamo madhyamo hīnaḥ kambūlo balabhedataḥ |
                ṣaṭtriṃśadbhedato jñeyaḥ sarvakāryasamṛddhikṛt || 3 ||
                vakrāstanīcagairyogo raddasaṃjño viniṣphalaḥ |
                kujamandāṃtarāghātānmanaūḥ kāryanāśakṛt || 4 ||]
            """.trimIndent(),
            arthHindi = """
                'हायनरत्नम्' के तृतीय एवं चतुर्थ अध्याय में बलभद्र दैवज्ञ ने ताजिक दृष्टियों और १६ योगों के सूक्ष्म गणितीय रहस्यों का प्रतिपादन किया है:
                १. प्रत्यक्ष स्नेह एवं गुप्त वैर दृष्टि: ५/९ में प्रत्यक्ष मित्रता (४५ कला), ३/११ में गुप्त मित्रता (१५ या ३० कला), ४/१० में प्रत्यक्ष शत्रुता (४५ कला) और १/७ में गुप्त शत्रुता (६० कला) होती है।
                २. मुत्थशिल (इत्थशाल) के ३ भेद: (क) वर्तमान मुत्थशिल—जब दोनों ग्रह एक साथ अपने-अपने दीप्तांश की परिधि में हों; (ख) पूर्ण मुत्थशिल—जब दोनों ग्रहों के स्पष्ट अंश १ कला के भीतर समान हों; (ग) भविष्यत् (मुस्तकबिल) मुत्थशिल—जब एक ग्रह राशि के अन्त में हो और दूसरी राशि में प्रवेश करते ही मन्द ग्रह से इत्थशाल करे (वर्ष के उत्तरार्ध में सिद्धि)।
                ३. कम्बूल योग के ३६ भेद: जब लग्नेश और कार्येश में मुत्थशिल हो और चन्द्रमा भी उनमें से एक या दोनों से मुत्थशिल करे, तब 'कम्बूल योग' बनता है। तीनों ग्रहों के उच्च/स्वगृही (उत्तम), सामान्य (मध्यम) या नीच/शत्रुगृही (अधम) होने से कम्बूल के ३६ सूक्ष्म भेद होते हैं।
                ४. रद्द एवं मणऊ योग: यदि मुत्थशिल करने वाला ग्रह वक्री, अस्त, ६/८/१२ भावस्थ या अपनी राशि के अन्तिम अंश में पापाक्रान्त हो, तो 'रद्द योग' से बना हुआ काम भी बिगड़ जाता है; और यदि मंगल या शनि अपनी शत्रु दृष्टि से मुत्थशिल को खण्डित करें तो 'मणऊ योग' होता है।
            """.trimIndent(),
            meaningEnglish = """
                In Adhyayas 3 and 4 of Hayanaratna, Balabhadra refines the mechanics of Tajika aspects and the 16 Yogas:
                1. Aspectual Kalas & Quality: 5th/9th trines carry open amity (Pratyaksha Sneha), 3rd/11th sextiles carry secret helpfulness (Gupta Sneha), 4th/10th squares carry open conflict (Pratyaksha Vaira), and 1st/7th oppositions carry intense tension (Gupta Vaira).
                2. Three Grades of Muthashila (Ithasala): (a) Vartamana (present applying aspect within mean Deeptamsha), (b) Purna (partile perfection within 1°), and (c) Bhavishyat / Mustakabila (out-of-sign applying aspect perfected immediately upon ingress into the next sign, yielding results later in the year).
                3. The 36 Varieties of Kamboola Yoga: When the Ascendant lord and significator (Karyesha) are in Muthashila and the Moon also joins via Muthashila, Kamboola arises. Depending on whether the involved planets are exalted/domicile (Uttama), neutral (Madhyama), or debilitated/peregrine (Adhama), Balabhadra classifies 36 gradations of Kamboola.
                4. Radda (Nullification) & Manau (Frustration): Even a strong Muthashila is nullified into Radda Yoga if the primary significator is retrograde, combust, or cadent (6/8/12), or frustrated into Manau Yoga by hostile intervention from Mars or Saturn.
            """.trimIndent(),
            chartRuleKey = "HR_MUTTHASHILA_KAMBOOLA"
        ),
        CanonicalShastraVerseEntity(
            id = 1903L,
            granthaCode = "HAYANARATNA",
            granthaOrder = 19,
            skandhaCode = "UTTARA_ARDHA_PHALA",
            chapterNumber = 5,
            verseReference = "Adhyayas 5–6 • त्रिपताकीचक्रं द्वादशभावहायनफलं च • Shlokas 1–96",
            domainCategory = "TRIPATAKI_CHAKRA_BHAVA_PHALA",
            titleSanskrit = "हायनरत्नम् (अ० ५–६) — त्रिपताकीचक्रवेधो मुन्थाद्वादशभावहायनफलं च",
            titleHindi = "हायनरत्न (अध्याय ५–६) — त्रिपताकी चक्र (नव-चतुः-षड् भाग), चन्द्र-वेध एवं द्वादश भाव हायनफल",
            titleEnglish = "Hayanaratna (Adhyayas 5–6): Tri-Pataki Chakra (Three-Bannered Progression), Vedha & 12 Annual Houses",
            shlokaSanskrit = """
                गताब्दान्नवभिर्भक्ताञ्छेषाङ्केन प्रचालयेत् ।
                चन्द्रसूर्यौ कुजं जीवमर्कपुत्रं च सव्यतः ॥ १ ॥
                बुधं चतुर्भिरब्दाङ्कैः शुक्रं राहुं च षड्भिरित्य् ।
                अपसव्यक्रमेणैव स्थापयेत्त्रिपताकिके ॥ २ ॥
                चन्द्रस्थरेखया विद्धः पापग्रहः करोति हि ।
                तद्वर्षे देहसन्तापं सौम्यविद्धस्तु मङ्गलम् ॥ ३ ॥
                दशमेशो बली लग्ननाथयुक्तो नृपादरम् ।
                सप्तमेशे सुतस्थाने पुत्रावाप्तिं विनिर्दिशेत् ॥ ४ ॥
                
                [IAST: gatābdānnavabhirbhaktāñcheṣāṅkena pracālayet |
                candrasūryau kujaṃ jīvamarkaputraṃ ca savyataḥ || 1 ||
                budhaṃ caturbhirabdāṅkaiḥ śukraṃ rāhuṃ ca ṣaḍbhirity |
                apasavyakrameṇaiva sthāpayettripatākike || 2 ||
                candrastharekhayā viddhaḥ pāpagrahaḥ karoti hi |
                tadvarṣe dehasantāpaṃ saumyaviddhastu maṅgalam || 3 ||
                daśameśo balī lagnanāthayukto nṛpādaram |
                saptameśe sutasthāne putrāvāptiṃ vinirdiśet || 4 ||]
            """.trimIndent(),
            arthHindi = """
                'हायनरत्नम्' के पञ्चम एवं षष्ठ अध्याय में प्रसिद्ध 'त्रिपताकी चक्र' (Tri-Pataki Chakra) और द्वादश भावों के वार्षिक फल का निरूपण है:
                १. त्रिपताकी चक्र की रचना एवं ग्रह-चालन (Tri-Pataki Progression Rules):
                   - गत (पूर्ण हुए) वर्षों की संख्या में ९ का भाग देने पर जो शेष बचे (यदि ० बचे तो ९), उतनी राशियाँ जन्मराशि से आगे (सीधे/Savya क्रम में) सूर्य, चन्द्र, मंगल, गुरु और शनि को बढ़ाया जाता है।
                   - बुध के लिए गत वर्षों में ४ का भाग देकर शेष संख्या के बराबर जन्मराशि से उल्टे (Apasavya क्रम में) गिना जाता है।
                   - शुक्र और राहु के लिए गत वर्षों में ६ का भाग देकर शेष संख्या के बराबर उल्टे (Apasavya क्रम में) गिना जाता है।
                २. त्रिपताकी वेध विचार: त्रिपताकी चक्र की ३ पताकाओं की रेखाओं से जो ग्रह चन्द्रमा या वर्षलग्न पर 'वेध' (Vedha) करते हैं, वे उस वर्ष का मुख्य फल देते हैं—यदि शुभ ग्रह (गुरु, शुक्र, बुध) चन्द्रमा का वेध करें तो राज्य-लाभ, स्वास्थ्य एवं समृद्धि मिलती है; यदि पापग्रह (शनि, मंगल, राहु, सूर्य) चन्द्रमा का वेध करें तो ज्वर, शोक या धनहानि होती है।
                ३. द्वादश भाव हायनफल: वर्ष कुण्डली में दशमेश और लग्नेश का इत्थशाल उच्च राजपद एवं प्रतिष्ठा दिलाता है; पञ्चमेश और लग्नेश/गुरु का इत्थशाल सन्तान-सुख एवं विद्या-सिद्धि देता है; तथा सप्तमेश और शुक्र का इत्थशाल विवाह एवं दाम्पत्य सौख्य प्रदान करता है।
            """.trimIndent(),
            meaningEnglish = """
                In Adhyayas 5 and 6 of Hayanaratna, Balabhadra presents the Tri-Pataki Chakra (Three-Bannered Annual Progression Chart) and comprehensive 12-house Varshaphala judgements:
                1. Tri-Pataki Planetary Progression Formulas:
                   - Divide completed years of age by 9 (taking 9 if remainder is 0): advance natal Sun, Moon, Mars, Jupiter, and Saturn forward (zodiacally) by that remainder of signs.
                   - Divide completed years by 4 (taking 4 if remainder is 0): move natal Mercury backward (anti-zodiacally) by that remainder.
                   - Divide completed years by 6 (taking 6 if remainder is 0): move natal Venus and Rahu backward by that remainder.
                2. Tri-Pataki Vedha (Line-of-Sight Obstruction/Blessing): In the three-bannered diagram, planets standing on the intersecting rays (Rekhas) piercing the progressed Moon or Varsha Lagna dominate the year's events: benefic Vedha brings wealth, honors, and joy, whereas malefic Vedha warns of illness or strife.
                3. Annual House Results: Ithasala between the 10th lord and Ascendant lord confers state honors and career rise; between the 5th lord and Jupiter/Ascendant lord, progeny and intellectual triumph; between the 7th lord and Venus, marriage and partnership harmony.
            """.trimIndent(),
            chartRuleKey = "HR_TRIPATAKI_CHAKRA"
        ),
        CanonicalShastraVerseEntity(
            id = 1904L,
            granthaCode = "HAYANARATNA",
            granthaOrder = 19,
            skandhaCode = "UTTARA_ARDHA_PHALA",
            chapterNumber = 7,
            verseReference = "Adhyayas 7–8 • सहमदशामासप्रवेशविवेकः • Shlokas 1–104",
            domainCategory = "SAHAMA_DASHAS_MASAPRAVESHA",
            titleSanskrit = "हायनरत्नम् (अ० ७–८) — सहमविवेकः, चतुर्विधहायनदशा मासदिनप्रवेशौ च",
            titleHindi = "हायनरत्न (अध्याय ७–८) — सहम-विवेक, ४ वार्षिक दशाएँ (मुद्दा, योगिनी, पात्यायिनी, हुद्दा) एवं मासप्रवेश",
            titleEnglish = "Hayanaratna (Adhyayas 7–8): Sahama Synthesis, Four Annual Dashas & Masa/Dina Pravesha Charts",
            shlokaSanskrit = """
                पुण्यं विद्या यशो मित्रं माहात्म्यमाशा समर्थकम् ।
                भ्रातृगौरवपितृमातृपुत्रजीवोथ कर्मकम् ॥ १ ॥
                राजसहमं विवाहश्च परदेशधनं तथा ।
                सहमानां पतिर्दृष्टो मुत्थशिलान्वितः शुभः ॥ २ ॥
                मुद्दा च योगिनी चैव पात्यायिनी तथैव च ।
                हद्ददशेति चतस्रो वर्षे ज्ञेया दशा बुधैः ॥ ३ ॥
                सूर्ये जन्मकलां प्राप्ते प्रतिराशौ तु मासिकः ।
                प्रवेशो दिनप्रवेशश्च तत्काले फलनिर्णयः ॥ ४ ॥
                
                [IAST: puṇyaṃ vidyā yaśo mitraṃ māhātmyamāśā samarthakam |
                bhrātṛgauravapitṛmātṛputrajīvotha karmakam || 1 ||
                rājasahamaṃ vivāhaśca paradeśadhanaṃ tathā |
                sahamānāṃ patirdṛṣṭo mutthaśilānvitaḥ śubhaḥ || 2 ||
                muddā ca yoginī caiva pātyāyinī tathaiva ca |
                haddadaśeti catasro varṣe jñeyā daśā budhaiḥ || 3 ||
                sūrye janmakalāṃ prāpte pratirāśau tu māsikaḥ |
                praveśo dinapraveśaśca tatkāle phalanirṇayaḥ || 4 ||]
            """.trimIndent(),
            arthHindi = """
                'हायनरत्नम्' के सप्तम एवं अष्टम अध्याय में बलभद्र दैवज्ञ ने सहमों के समन्वित सूत्र, ४ वार्षिक दशाओं तथा मासप्रवेश व दिनप्रवेश का सिद्धांत स्थापित किया है:
                १. सहम-विवेक एवं टाइमिंग (Sahama Timing): पुण्य, विद्या, यश, मित्र, माहात्म्य, आशा, समर्थ, भ्रातृ, गौरव, पितृ, मातृ, पुत्र, जीव, कर्म, राज, विवाह, परदेश और अर्थ-सहमों का फल ठीक उस समय प्रस्फुटित होता है जब सहमेश (Sahama Lord) की वार्षिक दशा/अन्तर्दशा चल रही हो अथवा गोचर में सूर्य या वर्षेश्वर उस सहम के अंशों से गुजर रहा हो।
                २. चार वार्षिक दशाएँ (Four Annual Dasha Systems):
                   (क) मुद्दा दशा (Mudda Dasha): ३६० सौर दिनों में विंशोत्तरी क्रम की मुख्य वार्षिक दशा।
                   (ख) वार्षिक योगिनी दशा (Annual Yogini Dasha): मंगला से संकटा तक ८ योगिनियों का ३६० दिनों में विभाजन।
                   (ग) पात्यायिनी दशा (Patyayini Dasha): वर्ष कुण्डली में ग्रहों के स्पष्ट अंशों (Krishiyana) के अनुपात से चलने वाली दशा।
                   (घ) हद्द/हुद्दा दशा (Hadda Dasha): वर्षलग्न की हद्दों के स्वामियों के क्रम से चलने वाली दशा।
                ३. मासप्रवेश एवं दिनप्रवेश (Masa-Pravesha & Dina-Pravesha): जब सूर्य प्रत्येक राशि में जन्मकालिक अंश-कला-विकला पर पहुँचता है, तब की कुण्डली 'मासप्रवेश' (Monthly Solar Return) कहलाती है; और प्रतिदिन सूर्य जब जन्म-कला के तुल्य अंश पर होता है, तब 'दिनप्रवेश' कुण्डली से दैनिक फल का सूक्ष्म निर्णय किया जाता है।
            """.trimIndent(),
            meaningEnglish = """
                In the final Adhyayas (7–8) of Hayanaratna, Balabhadra synthesizes Sahama timing, the four annual Dasha systems, and monthly/daily sub-returns:
                1. Sahama Timing & Activation: The 50 Sahams (headed by Punya, Vidya, Yashas, Mitra, Mahatmya, Karma, Raja, Vivaha, Putra, Paradesha, and Dhana) manifest their promised events during the annual Dasha/Antardasha of the Sahama lord (Sahamesha) or when the transiting Sun or Varsheshvara crosses the Sahama degree.
                2. The Four Annual Dasha Systems:
                   - Mudda Dasha: 360-day scaled Vimshottari progression seeded by birth Nakshatra and completed age.
                   - Annual Yogini Dasha: 360-day cycle of the 8 Yoginis (Mangala through Sankata).
                   - Patyayini Dasha: Degree-sorted (Krishiyana) proportional planetary periods of the yearly chart.
                   - Hadda Dasha: Progression through the Egyptian/Tajika bounds rising from the Varsha Lagna.
                3. Masa-Pravesha (Monthly) & Dina-Pravesha (Daily) Charts: Cast each month when the Sun reaches its exact natal degree-minute-second within the subsequent sign, and each day for micro-timing of annual promises.
            """.trimIndent(),
            chartRuleKey = "HR_SAHAMA_DASHAS_MASA"
        )
    )
}
