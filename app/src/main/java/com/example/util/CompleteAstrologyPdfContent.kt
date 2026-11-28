package com.example.util

import com.example.data.model.BphsCanonicalCorpus
import com.example.data.model.BrihatSamhitaCanonicalCorpus
import com.example.data.model.CanonicalGranthaSpec
import com.example.data.model.DecaGranthasCanonicalCorpus
import com.example.data.model.HoraSaraCanonicalCorpus
import com.example.data.model.JatakaParijataCanonicalCorpus
import com.example.data.model.JatakaTattvaCanonicalCorpus
import com.example.data.model.LaghuParashariLagnaRule
import com.example.data.model.ParsedHoroscope
import com.example.data.model.PhaladeepikaCanonicalCorpus
import com.example.data.model.ProfessionalShastraProfile
import com.example.data.model.RasiInfo
import com.example.data.model.SaravaliCanonicalCorpus
import com.example.data.model.SarvarthaChintamaniCanonicalCorpus
import com.example.data.model.ShastraChartMatchEvaluator
import com.example.data.model.UttaraKalamritaCanonicalCorpus
import com.example.data.model.VedicShastraEngine

/**
 * A single classical verse that genuinely triggered for the active birth chart.
 */
data class MatchedPdfVerse(
    val verseReference: String,
    val titleEnglish: String,
    val matchReason: String,
    val meaningEnglish: String
)

/**
 * Grouped chart-matched verses for a Canonical Shastra Grantha (#30..#64).
 */
data class MatchedPdfGranthaGroup(
    val moduleNumber: Int,
    val granthaName: String,
    val authorName: String,
    val simpleDomain: String,
    val verses: List<MatchedPdfVerse>
)

/**
 * Plain-English explanation of a core interpretation rule and its classical source.
 */
data class AstrologyRuleGuide(
    val ruleNumber: Int,
    val title: String,
    val simpleExplanation: String,
    val howItAppliesToYou: String,
    val sourceCitation: String
)

/**
 * Master reference entry for the complete bibliography of all 35 Shastra Granthas & Engines.
 */
data class MasterSourceEntry(
    val code: String,
    val title: String,
    val sageOrAuthor: String,
    val simplePurpose: String
)

/**
 * Plain-English astrology knowledge base, interpretation rulebook, and strict chart-matched
 * 35-Grantha Shastra source collector powering [CompleteAstrologyGuidePdfExporter].
 */
object CompleteAstrologyPdfContent {

    fun simplePlanetRole(grahaId: String): String = when (grahaId.lowercase()) {
        "sun" -> "Soul, confidence, vitality, leadership, authority & father"
        "moon" -> "Mind, emotions, peace, intuition, comfort & mother"
        "mars" -> "Energy, courage, action, drive, property & technical skill"
        "mercury" -> "Intellect, speech, communication, business, learning & wit"
        "jupiter" -> "Wisdom, expansion, luck, wealth, mentors, teaching & children"
        "venus" -> "Love, marriage, beauty, creativity, harmony & luxury"
        "saturn" -> "Discipline, patience, long-term career, structure & karmic lessons"
        "rahu" -> "Ambition, innovation, foreign links, breakthroughs & worldly desires"
        "ketu" -> "Intuition, spiritual insight, past-life mastery & detachment"
        else -> "Core karmic indicator in your birth chart"
    }

    fun simpleHouseName(houseNumber: Int): String = when (houseNumber) {
        1 -> "1st House (Self, Body, Personality & Overall Path)"
        2 -> "2nd House (Savings, Family, Speech & Food)"
        3 -> "3rd House (Courage, Skills, Siblings & Short Trips)"
        4 -> "4th House (Home, Peace of Mind, Mother & Vehicles)"
        5 -> "5th House (Creativity, Intelligence, Romance & Children)"
        6 -> "6th House (Daily Routine, Health, Service & Overcoming Obstacles)"
        7 -> "7th House (Marriage, Life Partner & Business Partnerships)"
        8 -> "8th House (Deep Transformation, Longevity, Research & Shared Assets)"
        9 -> "9th House (Luck, Higher Wisdom, Purpose, Father & Long Travel)"
        10 -> "10th House (Career, Reputation, Public Achievements & Karma)"
        11 -> "11th House (Income, Gains, Friendships & Big Wishes)"
        12 -> "12th House (Rest, Spiritual Growth, Foreign Lands & Expenses)"
        else -> "House $houseNumber"
    }

    fun simpleHouseShort(houseNumber: Int): String = when (houseNumber) {
        1 -> "Self & Path"
        2 -> "Wealth & Speech"
        3 -> "Skills & Drive"
        4 -> "Home & Peace"
        5 -> "Mind & Joy"
        6 -> "Work & Health"
        7 -> "Marriage & Ties"
        8 -> "Change & Depth"
        9 -> "Luck & Dharma"
        10 -> "Career & Status"
        11 -> "Gains & Goals"
        12 -> "Rest & Foreign"
        else -> "House $houseNumber"
    }

    fun simpleSignStyle(rasi: RasiInfo): String = when (rasi) {
        RasiInfo.ARIES -> "Bold, pioneering, energetic fire sign ruled by Mars"
        RasiInfo.TAURUS -> "Steady, loyal, comfort-loving earth sign ruled by Venus"
        RasiInfo.GEMINI -> "Curious, expressive, adaptable air sign ruled by Mercury"
        RasiInfo.CANCER -> "Caring, intuitive, protective water sign ruled by Moon"
        RasiInfo.LEO -> "Warm, dignified, natural leader fire sign ruled by Sun"
        RasiInfo.VIRGO -> "Analytical, helpful, detail-minded earth sign ruled by Mercury"
        RasiInfo.LIBRA -> "Balanced, diplomatic, beauty-loving air sign ruled by Venus"
        RasiInfo.SCORPIO -> "Deep, determined, transformative water sign ruled by Mars"
        RasiInfo.SAGITTARIUS -> "Optimistic, wise, truth-seeking fire sign ruled by Jupiter"
        RasiInfo.CAPRICORN -> "Practical, ambitious, disciplined earth sign ruled by Saturn"
        RasiInfo.AQUARIUS -> "Visionary, independent, humanitarian air sign ruled by Saturn"
        RasiInfo.PISCES -> "Compassionate, imaginative, spiritual water sign ruled by Jupiter"
    }

    fun explainShadbalaScore(percent: Int): String = when {
        percent >= 120 -> "Very Strong (naturally delivers big results with ease)"
        percent >= 100 -> "Strong & Healthy (reliably supports its life areas)"
        percent >= 85 -> "Balanced (gives steady results with focused effort)"
        else -> "Gentle / Needs Support (benefits from conscious habits & remedies)"
    }

    fun explainSavBindus(bindus: Int): String = when {
        bindus >= 32 -> "Peak Powerhouse (strong natural support & smooth flow)"
        bindus >= 28 -> "Above Average (reliable growth & favorable outcomes)"
        bindus >= 25 -> "Balanced (steady progress through consistent effort)"
        else -> "Growth Zone (asks for extra patience, planning & care)"
    }

    /**
     * Explains every interpretation rule used across all 64 modules in crystal-clear,
     * beginner-friendly language alongside the personalized chart application and classical source.
     */
    fun buildMasterInterpretationRules(
        parsed: ParsedHoroscope,
        shastra: ProfessionalShastraProfile,
        lpRule: LaghuParashariLagnaRule
    ): List<AstrologyRuleGuide> {
        val activeMaha = parsed.dashas.firstOrNull { it.isCurrent } ?: parsed.dashas.firstOrNull()
        val ak = shastra.jaiminiPoints.charaKarakas.firstOrNull { it.code == "AK" }
        val peakHouse = shastra.ashtakavarga.houseBindus.maxByOrNull { it.bindus }
        val softHouse = shastra.ashtakavarga.houseBindus.minByOrNull { it.bindus }

        return listOf(
            AstrologyRuleGuide(
                ruleNumber = 1,
                title = "Birth Chart (D-1 Rasi) vs. Soul & Marriage Chart (D-9 Navamsa)",
                simpleExplanation = "Think of D-1 (Rasi) as the 'tree' showing your visible life, personality, and circumstances, while D-9 (Navamsa) is the 'fruit' showing the deeper strength of planets, spiritual maturity, and marriage harmony. If a planet sits in the same sign in both D-1 and D-9, it is called Vargottama — like being rooted in fertile soil.",
                howItAppliesToYou = "Your Rising Sign (Lagna) is ${parsed.lagnaRasi.englishName} (${parsed.lagnaRasi.sanskritName} ${parsed.lagnaDegreeFormatted}), ruled by ${parsed.lagnaRasi.lord}. Your D-9 Navamsa rises in ${parsed.navamsaLagnaRasi.englishName} (${parsed.navamsaLagnaRasi.sanskritName}).",
                sourceCitation = "Brihat Parashara Hora Shastra (#30, Ch. 6–7) • Hora Sara (#38) • Phaladeepika (#32)"
            ),
            AstrologyRuleGuide(
                ruleNumber = 2,
                title = "Laghu Parashari Rule — Which Planets Are Truly Helpful for YOU",
                simpleExplanation = "In Vedic astrology, no planet is universally 'good' or 'bad' for everyone. Your Rising Sign (Lagna) decides each planet's job! Planets ruling the lucky Trine houses (1st, 5th, 9th) act as your helpers (Functional Benefics). A planet that rules BOTH a Pillar house (1, 4, 7, 10) and a Lucky Trine (5 or 9) becomes your superstar 'Yogakaraka'. Planets ruling the 2nd & 7th can signal big life transitions (Maraka), and Badhaka marks where extra patience removes delays.",
                howItAppliesToYou = "For ${parsed.lagnaRasi.sanskritName} Lagna: Helpers = ${lpRule.functionalBenefics.joinToString(", ")}; Superstar Yogakaraka = ${lpRule.yogakarakaPlanet}; Caution/Challenge Planets = ${lpRule.functionalMalefics.joinToString(", ")}.",
                sourceCitation = "Laghu Parashari / Ududaya Pradeep (#41, 42 Shlokas) • Prasna Marga (#53)"
            ),
            AstrologyRuleGuide(
                ruleNumber = 3,
                title = "Planetary Strength (Approx. Shadbala Index), Dignities & Age States (Avastha)",
                simpleExplanation = "Classical Shadbala measures a planet's total power across 6 tests (position, direction, time, motion, natural brightness, and aspects). Note: this report displays an approximate heuristic strength index derived from dignity, house placement, retrograde status, and Vargottama alignment until full 6-fold classical Shadbala is added.",
                howItAppliesToYou = "Every planet's approximate strength index %, dignity, and readiness state is charted visually in Chapter 2 with a simple meaning for your daily life.",
                sourceCitation = "Brihat Parashara Hora Shastra (#30, Ch. 27 & 45) • Saravali (#33) • Phaladeepika (#32)"
            ),
            AstrologyRuleGuide(
                ruleNumber = 4,
                title = "337-Point Sarvashtakavarga (SAV) & 4 Pillars of Life (Purushartha)",
                simpleExplanation = "Every birth chart receives exactly 337 total strength points ('Bindus') distributed across all 12 houses. 28 is the neutral benchmark: 30+ bindus makes that house naturally abundant and smoother; under 25 means that area grows best with patience and deliberate care. Grouping houses shows your 4 Life Pillars: Dharma (1-5-9 Purpose), Artha (2-6-10 Career & Money), Kama (3-7-11 Relationships & Desires), and Moksha (4-8-12 Inner Peace & Wisdom).",
                howItAppliesToYou = if (shastra.ashtakavarga.isVerifiedFromApi && peakHouse != null && softHouse != null) {
                    "Your strongest house is House ${peakHouse.houseNumber} (${peakHouse.bindus} bindus — ${simpleHouseShort(peakHouse.houseNumber)}), while House ${softHouse.houseNumber} (${softHouse.bindus} bindus) asks for mindful steadiness. Pillar Totals: Dharma ${shastra.ashtakavarga.dharmaTotal}, Artha ${shastra.ashtakavarga.arthaTotal}, Kama ${shastra.ashtakavarga.kamaTotal}, Moksha ${shastra.ashtakavarga.mokshaTotal}."
                } else {
                    "Sarvashtakavarga (SAV) house bindus were not returned in the current API payload and are intentionally left unavailable rather than estimated."
                },
                sourceCitation = "Brihat Parashara Hora Shastra (#30, Ch. 66–72) • Phaladeepika (#32, Ch. 23) • Jataka Parijata (#34)"
            ),
            AstrologyRuleGuide(
                ruleNumber = 5,
                title = "Classical Yogas (Blessing Combinations) & Doshas (Watch-Outs + Cancellations)",
                simpleExplanation = "A 'Yoga' is a team-up between two or more planets that creates a special talent, rise in status (Raja Yoga), or financial flow (Dhana Yoga). A 'Dosha' (like Kuja/Manglik Dosha) highlights friction that asks for awareness — and classical texts always check for 'Parihara' (cancellation/balancing rules) such as Jupiter's aspect or own-sign dignity before judging severity.",
                howItAppliesToYou = "Your chart activates ${shastra.classicalYogas.size} verified classical combinations, each printed in Chapter 4 with its exact plain-English meaning and Dasha activation years.",
                sourceCitation = "BPHS (#30) • Saravali (#33) • Phaladeepika (#32) • Jataka Tattva (#37) • Sarvartha Chintamani (#35)"
            ),
            AstrologyRuleGuide(
                ruleNumber = 6,
                title = "Timing Events — 120-Year Vimshottari Dasha (Chapter -> Scene -> Moment)",
                simpleExplanation = "Even the best promise in a birth chart waits for the right time to unfold! Vimshottari Dasha divides life into planetary chapters starting from your birth Moon's star (Nakshatra). Mahadasha is the big life chapter (6–20 years), Antardasha (Bhukti) is the sub-chapter (months to ~3 years), and Pratyantardasha is the short focus window (weeks to months).",
                howItAppliesToYou = "You are currently in ${activeMaha?.lord ?: "—"} Mahadasha (${activeMaha?.startDate ?: ""} to ${activeMaha?.endDate ?: ""}). Chapter 5 shows your entire 120-year timeline plus all 9 current Antardashas.",
                sourceCitation = "Brihat Parashara Hora Shastra (#30, Ch. 46) • Manasagari (#48) • Jataka Parijata (#34)"
            ),
            AstrologyRuleGuide(
                ruleNumber = 7,
                title = "Live Transits (Gochara), Moorthi Rule, Sade Sati & Double Transit",
                simpleExplanation = "While Dasha is your internal clock, Gochara tracks where planets are moving in the sky today relative to your natal Moon sign. Jupiter & Saturn moving together to bless a house creates the famous 'Double Transit' trigger for major milestones. Sade Sati is Saturn's 7.5-year maturity cycle near your Moon (12th, 1st, 2nd from Moon) that builds resilience. Moorthi (Gold/Silver/Copper/Iron) measures how smoothly each transit delivers results.",
                howItAppliesToYou = "Chapter 5 lists all 9 live planetary transits, your exact Sade Sati status, your yearly Varshaphal solar return, and 4 Past/Present/Future forecast horizons.",
                sourceCitation = "Phaladeepika (#32, Ch. 26) • Brihat Samhita (#31) • Tajika Nilakanthi (#56)"
            ),
            AstrologyRuleGuide(
                ruleNumber = 8,
                title = "Krishnamurti Paddhati (KP) — Why the 'Sub-Lord' Makes the Final Call",
                simpleExplanation = "KP Astrology zooms into every house edge (cusp) with microscopic precision: Sign Lord gives the backdrop, Star (Nakshatra) Lord shows the general area, and the Sub-Lord gives the final YES / NO / HOW verdict based on the exact houses it signifies (4-Step Significators).",
                howItAppliesToYou = "Chapter 6 prints your complete 12-House KP Cuspal Sub-Lord table translated into simple everyday house topics (Career, Money, Marriage, Health, Travel).",
                sourceCitation = "Krishnamurti Paddhati Stellar System (Placidus Cusps & Vimshottari Sub-Divisions)"
            ),
            AstrologyRuleGuide(
                ruleNumber = 9,
                title = "Jaimini Sutras — Your Soul Planet (Atmakaraka) & Public Image (Arudha)",
                simpleExplanation = "Instead of fixed planet meanings, Sage Jaimini ranks planets by their degree inside a sign. The highest-degree planet becomes your Atmakaraka (AK — Soul's deepest lesson), 2nd highest is Amatyakaraka (AmK — Career helper), and lowest is Darakaraka (DK — Spouse/partner style). Arudha Lagna (AL) shows how the world perceives you, Upapada (UL) tracks marriage stability, and Indu Lagna points to wealth accumulation.",
                howItAppliesToYou = "Your Soul Planet (AK) is ${ak?.grahaName ?: "Sun"} (${ak?.degreeFormatted ?: ""}), Public Image (AL) is ${shastra.jaiminiPoints.arudhaLagna.englishName}, Marriage Anchor (UL) is ${shastra.jaiminiPoints.upapadaLagna.englishName}, and Wealth Point (Indu) is ${shastra.jaiminiPoints.induLagna.englishName}.",
                sourceCitation = "Jaimini Upadesa Sutras (#40, Adhyayas 1 & 2) • Uttara Kalamrita (#36)"
            ),
            AstrologyRuleGuide(
                ruleNumber = 10,
                title = "Bhrigu Nandi Nadi (Elemental Flows) & Birth Time Check (BTR / D-60)",
                simpleExplanation = "Bhrigu Nandi Nadi reads planets grouped by matching elements (Fire, Earth, Air, Water — 1st, 5th, 9th signs) in degree order, treating Jupiter as your life-force, Saturn as your career, Venus as wealth/partner, and Bhrigu Bindu (Moon–Rahu midpoint) as a destiny trigger point. Birth Time Rectification (BTR) cross-checks Pranapada, Kunda Lagna, Tattwa, and the ultra-fine D-60 (Shastiamsha) karmic division.",
                howItAppliesToYou = "Both your Nadi degree chains and BTR/D-60 karmic alignment are summarized in plain language in Chapter 6.",
                sourceCitation = "Bhrigu Sutram (#47) • Deva Keralam / Chandra Kala Nadi (#63) • BPHS (#30)"
            ),
            AstrologyRuleGuide(
                ruleNumber = 11,
                title = "Bio-Rhythm (Panchapakshi), Fortress (Kota), Sensitive Points & Global Systems",
                simpleExplanation = "Tamil Panchapakshi assigns you one of 5 sacred birds (Vulture, Owl, Crow, Cock, Peacock) based on your birth star and lunar fortnight to show your peak energy hours each day. Kota Chakra checks how well your inner 'fortress' protects health and stability. Global modules also cross-verify your chart with Hellenistic Sect, Annual Profections, Hermetic Lots, Tajika 16-Yogas, Harmonics, 90° Midpoints, and Fixed Stars.",
                howItAppliesToYou = "Every specialist finding is distilled into clear action takeaways without jargon in Chapters 3 and 6.",
                sourceCitation = "Uttara Kalamrita (#36) • Tajika Nilakanthi (#56) • Hayanaratna (#57) • Vriddha Yavana (#43) • Brihat Samhita (#31)"
            ),
            AstrologyRuleGuide(
                ruleNumber = 12,
                title = "Strict Chart-Matching Rule — Zero Irrelevant Shlokas",
                simpleExplanation = "Classical Sanskrit treatises contain hundreds of rules meant for many different birth charts. To keep this guide 100% personal and honest, every single verse across all 35 Canonical Shastra Granthas (#30–#64) is mathematically tested against YOUR exact planets, houses, dignities, Nakshatra, Dasha, and Yogas. Only rules that genuinely match your chart are included in Chapter 7, along with exact proof of WHY each verse matched.",
                howItAppliesToYou = "Every Shastra verse printed in Chapter 7 includes a 'Why This Matches Your Chart' proof line directly above its plain-English meaning.",
                sourceCitation = "All 35 Canonical Shastra Granthas (#30–#64) Verified via Deterministic Rule Evaluator"
            )
        )
    }

    /**
     * Evaluates ALL 35 Canonical Shastra Granthas (#30..#64) strictly against the user's birth chart.
     * Returns only Granthas and verses where [ShastraChartMatchEvaluator.evaluate] returns `isMatched == true`.
     */
    fun collectChartMatchedShastraGroups(parsed: ParsedHoroscope): List<MatchedPdfGranthaGroup> {
        val groups = mutableListOf<MatchedPdfGranthaGroup>()

        fun <T> collectCorpus(
            moduleNumber: Int,
            granthaName: String,
            authorName: String,
            simpleDomain: String,
            items: List<T>,
            ruleKey: (T) -> String,
            verseRef: (T) -> String,
            titleEn: (T) -> String,
            meaningEn: (T) -> String
        ) {
            val matched = items.mapNotNull { item ->
                val eval = ShastraChartMatchEvaluator.evaluate(
                    chartRuleKey = ruleKey(item),
                    verseRef = verseRef(item),
                    titleEnglish = titleEn(item),
                    parsed = parsed
                )
                if (eval.isMatched) {
                    MatchedPdfVerse(
                        verseReference = verseRef(item),
                        titleEnglish = titleEn(item),
                        matchReason = eval.matchReason,
                        meaningEnglish = meaningEn(item)
                    )
                } else null
            }
            if (matched.isNotEmpty()) {
                groups.add(
                    MatchedPdfGranthaGroup(
                        moduleNumber = moduleNumber,
                        granthaName = granthaName,
                        authorName = authorName,
                        simpleDomain = simpleDomain,
                        verses = matched
                    )
                )
            }
        }

        // #30 - #38 Core 9 Standalone Canonical Granthas
        collectCorpus(
            30, "Brihat Parashara Hora Shastra (BPHS)", "Maharshi Parashara",
            "Foundational Vedic birth chart rules, 16 divisional charts, Shadbala, Yogas & Vimshottari Dasha",
            BphsCanonicalCorpus.getSeedVerses(),
            { it.chartRuleKey }, { it.verseReference }, { it.titleEnglish }, { it.meaningEnglish }
        )
        collectCorpus(
            31, "Brihat Samhita", "Acharya Varahamihira",
            "Planetary transits, fixed stars (Yogataras), planetary wars (Graha Yuddha) & natural omens",
            BrihatSamhitaCanonicalCorpus.getSeedVerses(),
            { it.chartRuleKey }, { it.verseReference }, { it.titleEnglish }, { it.meaningEnglish }
        )
        collectCorpus(
            32, "Phaladeepika", "Mantreshwara",
            "Practical predictive rules for career, wealth, planetary strengths, yogas & live transits",
            PhaladeepikaCanonicalCorpus.getSeedVerses(),
            { it.chartRuleKey }, { it.verseReference }, { it.titleEnglish }, { it.meaningEnglish }
        )
        collectCorpus(
            33, "Saravali", "Acharya Kalyana Varma",
            "Deep psychological & planetary combination effects across signs, houses & Nakshatras",
            SaravaliCanonicalCorpus.getSeedVerses(),
            { it.chartRuleKey }, { it.verseReference }, { it.titleEnglish }, { it.meaningEnglish }
        )
        collectCorpus(
            34, "Jataka Parijata", "Vaidyanatha Dikshita",
            "Comprehensive birth-chart synthesis, Kalachakra Dasha, longevity & Raja Yogas",
            JatakaParijataCanonicalCorpus.getSeedVerses(),
            { it.chartRuleKey }, { it.verseReference }, { it.titleEnglish }, { it.meaningEnglish }
        )
        collectCorpus(
            35, "Sarvartha Chintamani", "Acharya Venkatesha Daivajna",
            "House-by-house life outcomes for wealth, family, education, status & fortune",
            SarvarthaChintamaniCanonicalCorpus.getSeedVerses(),
            { it.chartRuleKey }, { it.verseReference }, { it.titleEnglish }, { it.meaningEnglish }
        )
        collectCorpus(
            36, "Uttara Kalamrita", "Mahakavi Kalidasa",
            "Special wealth rules (Indu Lagna), Argala, Kota Chakra protection & subtle planetary gifts",
            UttaraKalamritaCanonicalCorpus.getSeedVerses(),
            { it.chartRuleKey }, { it.verseReference }, { it.titleEnglish }, { it.meaningEnglish }
        )
        collectCorpus(
            37, "Jataka Tattva", "Mahadeva Pathaka",
            "Concise aphorisms (Sutras) pinpointing decisive triggers for marriage, career & health",
            JatakaTattvaCanonicalCorpus.getSeedVerses(),
            { it.chartRuleKey }, { it.verseReference }, { it.titleEnglish }, { it.meaningEnglish }
        )
        collectCorpus(
            38, "Hora Sara", "Prithuyashas (Son of Varahamihira)",
            "Lunar Nakshatra traits, planetary dignities, Raja Yogas & clear timing signatures",
            HoraSaraCanonicalCorpus.getSeedVerses(),
            { it.chartRuleKey }, { it.verseReference }, { it.titleEnglish }, { it.meaningEnglish }
        )

        // #39 - #64 All 26 Granthas inside CanonicalGranthaSpec / DecaGranthasCanonicalCorpus
        val allDecaVerses = DecaGranthasCanonicalCorpus.getSeedVerses()
        val versesByCode = allDecaVerses.groupBy { it.granthaCode }
        CanonicalGranthaSpec.entries.forEach { spec ->
            val specVerses = versesByCode[spec.granthaCode].orEmpty()
            val cleanName = spec.headerTitle.substringAfter("•").trim().ifBlank { spec.tabTitle }
            val cleanAuthor = spec.authorSanskrit.substringAfter("(").substringBefore(")").ifBlank { spec.authorSanskrit }
            collectCorpus(
                moduleNumber = spec.moduleNumber,
                granthaName = cleanName,
                authorName = cleanAuthor,
                simpleDomain = spec.subtitle,
                items = specVerses,
                ruleKey = { it.chartRuleKey },
                verseRef = { it.verseReference },
                titleEn = { it.titleEnglish },
                meaningEn = { it.meaningEnglish }
            )
        }

        return groups.sortedBy { it.moduleNumber }
    }

    /**
     * Exact Mahadasha / Antardasha activation window for any active Yoga or Dosha.
     */
    fun computeYogaActivationWindow(planetsInvolved: String, parsed: ParsedHoroscope): String {
        val raw = planetsInvolved.lowercase()
        val known = listOf("sun", "moon", "mars", "mercury", "jupiter", "venus", "saturn", "rahu", "ketu")
        val matchedLords = known.filter { raw.contains(it) }.ifEmpty { listOf(parsed.lagnaRasi.lord.lowercase()) }
        val activeMaha = parsed.dashas.firstOrNull { it.isCurrent } ?: parsed.dashas.firstOrNull()
        val activeAntars = activeMaha?.let { VedicShastraEngine.computeAntardashas(it) }.orEmpty()

        val activeHit = activeAntars.firstOrNull { ad ->
            matchedLords.any { lord -> ad.bhuktiLord.equals(lord, ignoreCase = true) }
        }
        val mahaHit = parsed.dashas.firstOrNull { md ->
            matchedLords.any { lord -> md.lord.equals(lord, ignoreCase = true) }
        }
        return buildString {
            if (activeMaha != null && matchedLords.any { activeMaha.lord.equals(it, ignoreCase = true) }) {
                append("ACTIVE RIGHT NOW in ${activeMaha.lord} Mahadasha (${activeMaha.startDate} to ${activeMaha.endDate})")
            } else if (activeHit != null && activeMaha != null) {
                append("Activates during ${activeMaha.lord}/${activeHit.bhuktiLord} Antardasha (${activeHit.startDate} to ${activeHit.endDate})")
            } else if (mahaHit != null) {
                append("Peak chapter: ${mahaHit.lord} Mahadasha (${mahaHit.startDate} to ${mahaHit.endDate})")
            } else {
                append("Activates whenever ${matchedLords.joinToString(" or ") { it.replaceFirstChar { c -> c.uppercase() } }} rules your Dasha or transit")
            }
        }
    }

    /**
     * Complete Master Bibliography of ALL 35 Classical Shastra Texts (#30–#64) and Core Calculation Engines.
     */
    fun buildMasterBibliography(): List<MasterSourceEntry> {
        val coreEngines = listOf(
            MasterSourceEntry("ENG-1", "Lahiri (Chitrapaksha) Sidereal Ephemeris", "Indian Astronomical Almanac", "High-precision planetary longitudes, Nakshatras, Panchanga & 16 Shodashavarga charts"),
            MasterSourceEntry("ENG-2", "Krishnamurti Paddhati (KP) Stellar System", "Prof. K.S. Krishnamurti", "Placidus 12-House Cusps, Sign-Star-Sub-SubSub Lords & 4-Step Significators"),
            MasterSourceEntry("ENG-3", "Bhrigu Nandi Nadi & Tamil Panchapakshi", "South Indian Siddha Tradition", "Elemental trine degree chains, Bhrigu Bindu & 5-Bird daily bio-rhythm oracle"),
            MasterSourceEntry("ENG-4", "Global Western, Hellenistic & Cosmobiology", "Dorotheus, Valens & Ebertin", "Tropical zodiac, Hellenistic Sect, Profections, Hermetic Lots, Harmonics & 90° Midpoints")
        )

        val coreNineGranthas = listOf(
            MasterSourceEntry("#30", "Brihat Parashara Hora Shastra (BPHS)", "Maharshi Parashara", "Supreme foundational encyclopedia of Vedic astrology, Vargas, Shadbala, Yogas & Dashas"),
            MasterSourceEntry("#31", "Brihat Samhita", "Acharya Varahamihira", "Transits, Graha Yuddha (planetary war), fixed stars (Yogataras) & worldly omens"),
            MasterSourceEntry("#32", "Phaladeepika", "Mantreshwara", "Clear natal predictive principles, planetary strengths, yogas & live Gochara transits"),
            MasterSourceEntry("#33", "Saravali", "Acharya Kalyana Varma", "Detailed planetary sign, house, and conjunction psychology & life patterns"),
            MasterSourceEntry("#34", "Jataka Parijata", "Vaidyanatha Dikshita", "Comprehensive natal results, Kalachakra Dasha, longevity & classical Raja Yogas"),
            MasterSourceEntry("#35", "Sarvartha Chintamani", "Venkatesha Daivajna", "Practical house-by-house results for career, family, wealth & fortune"),
            MasterSourceEntry("#36", "Uttara Kalamrita", "Mahakavi Kalidasa", "Indu Lagna wealth rules, Argala, Kota Chakra fortress & subtle karaka meanings"),
            MasterSourceEntry("#37", "Jataka Tattva", "Mahadeva Pathaka", "Concise sutra aphorisms for quick, decisive verification of major life events"),
            MasterSourceEntry("#38", "Hora Sara", "Prithuyashas", "Nakshatra psychology, planetary dignities, and refined natal & Dasha outcomes")
        )

        val decaEntries = CanonicalGranthaSpec.entries.map { spec ->
            val cleanTitle = spec.headerTitle.substringAfter("•").trim().ifBlank { spec.tabTitle }
            val cleanAuthor = spec.authorSanskrit.substringAfter("(").substringBefore(")").ifBlank { spec.authorSanskrit }
            MasterSourceEntry(
                code = "#${spec.moduleNumber}",
                title = cleanTitle,
                sageOrAuthor = cleanAuthor,
                simplePurpose = spec.subtitle
            )
        }

        return coreEngines + coreNineGranthas + decaEntries
    }
}
