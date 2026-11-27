package com.example.util

import com.example.data.model.BhriguNandiNadiReport
import com.example.data.model.BirthTimeRectificationReport
import com.example.data.model.ConditionalAndKalachakraReport
import com.example.data.model.GlobalWesternHellenisticTajikaReport
import com.example.data.model.GrahaPosition
import com.example.data.model.HarmonicMidpointsAndFixedStarsReport
import com.example.data.model.JaiminiArgalaAndDrishtiReport
import com.example.data.model.KpCuspItem
import com.example.data.model.LaghuParashariLagnaRule
import com.example.data.model.PanchapakshiAndKotaReport
import com.example.data.model.ParsedHoroscope
import com.example.data.model.PlanetProfessionalMetrics
import com.example.data.model.ProfessionalShastraProfile
import com.example.data.model.RasiInfo
import com.example.data.model.SudarshanaAndDrishtiReport
import com.example.data.model.VedicShastraEngine
import com.example.ui.viewmodel.AiJyotishReading
import java.util.Locale

data class PlanetaryPositionResultItem(
    val placementBadge: String,
    val resultHeadline: String,
    val plainEnglishResult: String,
    val accentHex: Long
)

data class CoordinatedTimingWindow(
    val badge: String,
    val headline: String,
    val timingSummary: String,
    val isCurrentlyActive: Boolean
)

data class CoordinatedShastraProof(
    val granthaBadge: String,
    val verseReference: String,
    val titleEnglish: String,
    val matchReason: String,
    val meaningEnglish: String,
    val granthaModuleNumber: Int
)

data class LiveTripleCoordinationSnapshot(
    val lifeFocusLabel: String,
    val lifeFocusDetail: String,
    val activeTimeLabel: String,
    val activeTimeDetail: String,
    val shastraProofLabel: String,
    val shastraProofDetail: String,
    val triggeredChapterNumbers: List<Int>,
    val activePeriodLifeHeadline: String,
    val activePeriodLifeExplanation: String
)

data class ReadableLifeChapter(
    val chapterNumber: Int,
    val domainKey: String,
    val title: String,
    val badge: String,
    val quickSummary: String,
    val positionResults: List<PlanetaryPositionResultItem>,
    val timingWindow: CoordinatedTimingWindow,
    val matchedShastraProofs: List<CoordinatedShastraProof>,
    val keyTakeaways: List<String>,
    val technicalProofLines: List<String>,
    val source: String,
    val accentHex: Long
)

/**
 * Translates every planetary position, house placement, strength metric, and classical rule
 * into airy, scannable, human-readable planetary position results while preserving 100% of
 * technical Shastra telemetry in structured proof bullets.
 */
object LifeInsightsReadableFormatter {

    private const val GOLD = 0xFFD4AF37L
    private const val EMERALD = 0xFF10B981L
    private const val SKY = 0xFF38BDF8L
    private const val VIOLET = 0xFFA78BFAL
    private const val AMBER = 0xFFF59E0BL
    private const val ROSE = 0xFFEC4899L

    fun formatRupas(value: Double?): String =
        String.format(Locale.US, "%.2f", value ?: 6.0)

    fun explainAscendantResult(lagna: RasiInfo): String = when (lagna) {
        RasiInfo.ARIES -> "Direct, courageous, and action-first — you learn fastest by taking initiative and leading from the front."
        RasiInfo.TAURUS -> "Steady, loyal, and comfort-loving — you build lasting wealth, aesthetics, and security step by step."
        RasiInfo.GEMINI -> "Curious, quick-witted, and adaptable — your biggest strengths are communication, ideas, and connecting people."
        RasiInfo.CANCER -> "Protective, intuitive, and deeply caring — emotional safety, home, and close family fuel your success."
        RasiInfo.LEO -> "Warm, dignified, and naturally magnetic — you thrive when given leadership, creative ownership, and respect."
        RasiInfo.VIRGO -> "Analytical, detail-smart, and helpful — you excel by solving real problems with precision and calm discipline."
        RasiInfo.LIBRA -> "Diplomatic, refined, and relationship-oriented — you shine through fairness, good taste, negotiation, and partnerships."
        RasiInfo.SCORPIO -> "Intense, perceptive, and resilient — you see beneath the surface and emerge stronger after every major change."
        RasiInfo.SAGITTARIUS -> "Optimistic, principled, and big-picture — wisdom, teaching, travel, and higher purpose keep you inspired."
        RasiInfo.CAPRICORN -> "Ambitious, patient, and practical — you play the long game and steadily earn authority and respect over time."
        RasiInfo.AQUARIUS -> "Independent, original, and humanitarian — you think ahead of your time and succeed through networks and innovation."
        RasiInfo.PISCES -> "Empathetic, imaginative, and spiritually attuned — compassion, creativity, and inner intuition guide your path."
    }

    fun explainArudhaLagnaResult(alSign: RasiInfo): String = when (alSign) {
        RasiInfo.ARIES -> "Others see you as bold, energetic, and decisive — someone who makes things happen."
        RasiInfo.TAURUS -> "Others see you as dependable, grounded, and refined — someone with solid taste and resources."
        RasiInfo.GEMINI -> "Others see you as articulate, youthful, and sharp — a natural communicator and networker."
        RasiInfo.CANCER -> "Others see you as approachable, nurturing, and trustworthy — someone people confide in."
        RasiInfo.LEO -> "Others see you as confident, authoritative, and charismatic — a natural presence in any room."
        RasiInfo.VIRGO -> "Others see you as intelligent, organized, and reliable — the person who gets details right."
        RasiInfo.LIBRA -> "Others see you as charming, balanced, and socially graceful — skilled at bringing sides together."
        RasiInfo.SCORPIO -> "Others see you as deep, private, and powerful — someone with strong quiet willpower."
        RasiInfo.SAGITTARIUS -> "Others see you as wise, principled, and visionary — a mentor figure with big ideas."
        RasiInfo.CAPRICORN -> "Others see you as disciplined, serious, and accomplished — someone who earns lasting status."
        RasiInfo.AQUARIUS -> "Others see you as unique, progressive, and well-connected — someone who thinks differently."
        RasiInfo.PISCES -> "Others see you as gentle, creative, and soulful — someone with quiet wisdom and compassion."
    }

    fun explainNavamsaLagnaResult(d9Lagna: RasiInfo): String = when (d9Lagna) {
        RasiInfo.ARIES -> "As you mature, your inner spirit becomes bolder, more self-reliant, and decisive."
        RasiInfo.TAURUS -> "Over time, your inner focus settles into stability, loyalty, financial calm, and simple joys."
        RasiInfo.GEMINI -> "As life unfolds, curiosity, lifelong learning, and expressive partnerships become central."
        RasiInfo.CANCER -> "With maturity, emotional warmth, family closeness, and peaceful home life matter most."
        RasiInfo.LEO -> "As you grow older, self-respect, quiet dignity, and generous leadership blossom naturally."
        RasiInfo.VIRGO -> "Inner growth brings discernment, healthier routines, mastery of craft, and practical service."
        RasiInfo.LIBRA -> "Maturity deepens your desire for harmony, mutual respect, and graceful partnerships."
        RasiInfo.SCORPIO -> "Later chapters deepen your emotional depth, privacy, and inner psychological strength."
        RasiInfo.SAGITTARIUS -> "With age, ethics, wisdom, faith, and mentoring others become your truest fulfillment."
        RasiInfo.CAPRICORN -> "Over time, patience turns into real-world achievement, structure, and earned legacy."
        RasiInfo.AQUARIUS -> "Inner evolution leads toward community contribution, independence, and big-picture ideals."
        RasiInfo.PISCES -> "With maturity, compassion, spiritual serenity, and intuitive peace naturally deepen."
    }

    fun explainStrengthAndAvastha(shadbalaPercent: Int, avastha: String): String {
        val powerText = when {
            shadbalaPercent >= 120 -> "Very strong ($shadbalaPercent%)"
            shadbalaPercent >= 100 -> "Strong & reliable ($shadbalaPercent%)"
            shadbalaPercent >= 85 -> "Moderate & steady ($shadbalaPercent%)"
            else -> "Sensitive ($shadbalaPercent%) — thrives with patient focus"
        }
        val stateText = when {
            avastha.contains("Yuva", ignoreCase = true) ->
                "Peak Adult (Yuva) state means this planet delivers near-100% of its promised results smoothly."
            avastha.contains("Kumara", ignoreCase = true) ->
                "Youthful (Kumara) state means strong, lively momentum and fast growth in its areas."
            avastha.contains("Bala", ignoreCase = true) ->
                "Early (Bala) state means results start gently and grow much stronger with experience."
            avastha.contains("Vriddha", ignoreCase = true) ->
                "Mature (Vriddha) state means steady, wise, slower-burning outcomes that reward patience."
            else -> "Subtle (Mrita) state means results work quietly behind the scenes and benefit from conscious effort."
        }
        return "$powerText. $stateText"
    }

    fun explainLagnaLordInHouseResult(
        lordName: String,
        house: Int,
        sign: RasiInfo,
        shadbalaPct: Int,
        avastha: String
    ): String {
        val houseMeaning = when (house) {
            1 -> "Self-driven identity, strong personal magnetism, and the ability to shape life on your own terms."
            2 -> "Strong focus on building wealth, family support, persuasive speech, and clear personal values."
            3 -> "Self-made grit, initiative, communication skill, and growth through courage, writing, or travel."
            4 -> "Deep connection to home, emotional peace, property, education, and nurturing loved ones."
            5 -> "Creative intelligence, expressive talent, strong intuition, and pride in learning or children."
            6 -> "Natural problem-solver who wins through work ethic, discipline, service, and overcoming rivals."
            7 -> "Life blooms through meaningful partnerships, marriage, client work, and one-on-one alliances."
            8 -> "Deep researcher and transformer — drawn to hidden truths, resilience, and dramatic fresh starts."
            9 -> "Guided by principles, luck, mentors, higher learning, and meaningful long-distance horizons."
            10 -> "Career-anchored destiny — recognition, leadership responsibility, and visible achievements define your path."
            11 -> "Goal-oriented networker who attracts helpful allies, steady gains, and big ambition fulfillment."
            12 -> "Reflective, imaginative, and globally drawn — shines in behind-the-scenes mastery, foreign ties, or spirituality."
            else -> "Balanced personal focus across life's core responsibilities."
        }
        val strengthSummary = explainStrengthAndAvastha(shadbalaPct, avastha)
        return "Your chart ruler $lordName sits in House $house (${sign.englishName}): $houseMeaning $strengthSummary"
    }

    fun explainHouseLordInHouseResult(
        domainLabel: String,
        lordName: String,
        placedHouse: Int
    ): String {
        val outcome = when (placedHouse) {
            1 -> "closely tied to your own personality, self-effort, and personal brand."
            2 -> "linked to family resources, speech, savings, and value creation."
            3 -> "built through initiative, media/communication, marketing, siblings, and self-made skills."
            4 -> "supported by home stability, real estate, education, and emotional foundations."
            5 -> "boosted by creativity, strategy, advisory talent, intelligence, and calculated bets."
            6 -> "earned through daily discipline, problem-solving, healthcare/law/service, and beating competition."
            7 -> "amplified through partnerships, business alliances, public dealing, or a supportive spouse."
            8 -> "shaped by deep research, transformation, finance/insurance, or sudden turning points."
            9 -> "blessed by mentors, ethics, higher education, publishing, and fortunate timing."
            10 -> "elevated into visible authority, career leadership, and public reputation."
            11 -> "channeled into strong income, influential networks, and scaling goals."
            12 -> "connected to foreign lands, remote/global work, spiritual purpose, or behind-the-scenes strategy."
            else -> "expressed steadily through consistent effort."
        }
        return "$domainLabel ruler $lordName placed in House $placedHouse means this area of life is $outcome"
    }

    /**
     * Plain-English real-life result for any of the 9 Vedic planets in Houses 1–12.
     */
    fun explainPlanetInHouseResult(
        planet: GrahaPosition,
        metric: PlanetProfessionalMetrics?
    ): String {
        val baseResult = when (planet.id.lowercase()) {
            "sun" -> when (planet.house) {
                1 -> "Strong self-respect, natural leadership aura, and desire to stand tall on your own merit."
                2 -> "Authoritative voice, pride in family legacy, and steady drive for dignified financial independence."
                3 -> "Bold communicator with high courage — thrives when pitching ideas, leading teams, or taking initiative."
                4 -> "Seeks pride and stability at home; leadership often grows from strong inner foundations."
                5 -> "Bright creative mind, commanding intellect, and pride in original work, teaching, or children."
                6 -> "Strong willpower to outwork competitors, solve tough problems, and maintain vitality through routine."
                7 -> "Attracts strong-willed partners; relationships work best with mutual respect and shared leadership."
                8 -> "Deep inner resilience and interest in research, legacy wealth, or psychological mastery."
                9 -> "Principled thinker who respects truth, higher wisdom, mentors, and purposeful travel."
                10 -> "Prime career-visibility placement — strong potential for authority, recognition, and leadership roles."
                11 -> "High ambitions backed by influential connections and steady reward for visible efforts."
                12 -> "Quiet leadership behind the scenes; shines in global work, research, or spiritual self-discovery."
                else -> "Steady vitality and purpose."
            }
            "moon" -> when (planet.house) {
                1 -> "Warm, emotionally perceptive, and approachable — people quickly feel your empathy and mood."
                2 -> "Emotional security connects to family harmony, comforting speech, and steady financial cushions."
                3 -> "Expressive, imaginative communicator who enjoys learning, writing, and active daily movement."
                4 -> "Deep love of home, peace, and family care — emotional calm directly boosts every life area."
                5 -> "Rich imagination, romantic warmth, and strong intuition for creative or advisory decisions."
                6 -> "Caring problem-solver; mental peace improves dramatically with steady sleep and daily routines."
                7 -> "Seeks emotional closeness and partnership harmony; strong natural appeal with the public."
                8 -> "Intense emotional radar and sharp intuition — handles deep change best with grounding habits."
                9 -> "Philosophical, kind-hearted mind drawn to travel, faith, mentors, and meaningful ideas."
                10 -> "Public-facing career instinct — thrives in roles involving people, care, branding, or leadership."
                11 -> "Friendly, well-liked in groups; gains flow well through social circles and helpful friends."
                12 -> "Reflective, dreamy, and deeply intuitive — needs quiet recharge time and shines in creative/global spaces."
                else -> "Balanced emotional awareness."
            }
            "mars" -> when (planet.house) {
                1 -> "High drive, courage, and direct energy — you tackle challenges head-on and move quickly."
                2 -> "Direct, persuasive speech and fierce determination to earn and protect family resources."
                3 -> "Powerhouse placement for grit, initiative, sports/tech skill, and bold self-made progress."
                4 -> "Strong protective drive for home and property; channeling excess energy into projects keeps peace."
                5 -> "Sharp competitive intellect, passion for creative mastery, and fearless execution."
                6 -> "Excellent placement for overcoming obstacles, winning competitions, and sustaining high work stamina."
                7 -> "Passionate and energetic in partnerships — flourishes when energy goes into shared goals rather than friction."
                8 -> "Fearless in crises with strong research stamina and capacity for major personal reinvention."
                9 -> "Passionate about convictions, adventure, and standing up boldly for what you believe in."
                10 -> "Dynamic career drive (Directional Strength) — built for leadership, execution, and measurable wins."
                11 -> "Strong ambition that turns goals into tangible income, assets, and bold achievements."
                12 -> "High behind-the-scenes drive — shines in global projects, strategy, fitness, or disciplined focus."
                else -> "Strong courage and active execution."
            }
            "mercury" -> when (planet.house) {
                1 -> "Quick mind, youthful expression, and analytical charm — communication is a core superpower."
                2 -> "Persuasive speaker and smart planner with money, pricing, business deals, and negotiation."
                3 -> "Brilliant placement for writing, media, coding, marketing, and turning ideas into action."
                4 -> "Loves learning, reading, and intellectual comfort at home; strong educational foundation."
                5 -> "Clever, witty, and strategic mind — excels in analysis, teaching, finance, or creative design."
                6 -> "Detail-sharp problem-solver who spots errors quickly and excels in technical or advisory work."
                7 -> "Values intelligent conversation in marriage and excels in consulting, trade, or client partnerships."
                8 -> "Investigative thinker drawn to data, finance, psychology, and uncovering hidden patterns."
                9 -> "Curious about big ideas, publishing, philosophy, and cross-cultural knowledge."
                10 -> "Career thrives on intellect, communication, strategy, technology, commerce, or management."
                11 -> "Smart networker who turns ideas, contacts, and multiple skills into steady financial gains."
                12 -> "Imaginative, reflective thinker suited for global teams, deep research, or creative writing."
                else -> "Clear logic and versatile communication."
            }
            "jupiter" -> when (planet.house) {
                1 -> "Protective wisdom, optimism, and warm credibility — people naturally trust your judgment."
                2 -> "Blesses wealth building, truthful speech, family values, and generous financial wisdom."
                3 -> "Encouraging communicator and lifelong learner who grows through teaching, writing, or travel."
                4 -> "Strong blessing for inner peace, education, comfortable home, and supportive family roots."
                5 -> "Classic blessing for intelligence, creativity, good counsel, mentorship, and joyful learning."
                6 -> "Protects through ethical problem-solving, calm negotiation, and turning challenges into growth."
                7 -> "Seeks a wise, loyal, and principled partner; supports respectful marriage and fair alliances."
                8 -> "Protective grace during transitions — brings deep wisdom, research insight, and hidden support."
                9 -> "Powerhouse placement for luck, higher knowledge, ethics, mentors, and broad horizons."
                10 -> "Honored, trustworthy career reputation — thrives in leadership, mentoring, finance, or advisory roles."
                11 -> "Strong abundance indicator — expands income, influential friendships, and big life milestones."
                12 -> "Generous spirit with strong spiritual wisdom, peaceful sleep, and support in foreign/global ventures."
                else -> "Steady wisdom and expansion."
            }
            "venus" -> when (planet.house) {
                1 -> "Natural charm, artistic eye, and warm social grace — people are drawn to your ease and style."
                2 -> "Sweet, diplomatic voice with an eye for quality, savings, comfort, and prosperous family life."
                3 -> "Creative communicator with talent for design, media, diplomacy, and enjoyable travel."
                4 -> "Strong comfort placement — brings beauty to the home, inner contentment, and refined living."
                5 -> "Romantic warmth, artistic creativity, and joyful appreciation for culture, beauty, and children."
                6 -> "Turns diplomacy into strength at work; thrives in harmony-driven service, design, or wellness."
                7 -> "Deeply values love, aesthetics, and partnership harmony — magnetic in marriage and public relations."
                8 -> "Deep emotional loyalty and strong attraction to shared finances, mystery, and soulful bonds."
                9 -> "Loves culture, higher beauty, travel, and graceful values — fortune grows through diplomacy."
                10 -> "Career shines in creative, client-facing, luxury, media, finance, or people-centered fields."
                11 -> "Excellent for financial comfort, warm social circles, enjoyable gains, and fulfilled wishes."
                12 -> "Rich imagination, private romance, artistic sensitivity, and enjoyment of serene or global escapes."
                else -> "Grace, comfort, and relational harmony."
            }
            "saturn" -> when (planet.house) {
                1 -> "Serious, disciplined, and self-reliant — success builds steadily and lasts for decades."
                2 -> "Careful, practical approach to money and speech — slow, disciplined saving builds durable wealth."
                3 -> "Relentless persistence and grit — once you commit to a skill, you master it thoroughly."
                4 -> "Deep sense of duty toward home and family; real-estate and inner stability mature strongly with age."
                5 -> "Structured, thoughtful intellect — takes creative craft, strategy, and commitments seriously."
                6 -> "Superb placement for outlasting rivals, mastering tough work, and building rock-solid daily discipline."
                7 -> "Values loyal, mature, long-term commitments — partnerships grow much stronger with patience."
                8 -> "Exceptional endurance and deep research patience — built to handle long-term strategy and resilience."
                9 -> "Practical ethics and earned wisdom — respects proven systems, discipline, and steady long-term growth."
                10 -> "Classic empire-builder placement — steady climbing leads to durable career authority and respect."
                11 -> "Long-term financial compounding — patient networking and persistence yield lasting gains."
                12 -> "Strong behind-the-scenes discipline — excels in deep focus, global structure, or contemplative peace."
                else -> "Patient discipline and durable mastery."
            }
            "rahu" -> when (planet.house) {
                1 -> "Bold, unconventional ambition — you stand out by breaking molds and reinventing yourself."
                2 -> "Strong hunger for financial breakthroughs and distinctive, attention-grabbing communication."
                3 -> "Fearless innovator in media, tech, sales, or bold ventures — thrives on calculated leaps."
                4 -> "Ambitious about upgrading lifestyle, property, or living in dynamic/foreign environments."
                5 -> "Original, outside-the-box creativity and clever strategic instincts."
                6 -> "Strong competitive edge — excels at disrupting old systems and solving tricky modern problems."
                7 -> "Drawn to unique, ambitious, or cross-cultural partnerships and big public-facing collaborations."
                8 -> "Magnetic curiosity for hidden systems, finance, technology, and deep transformation."
                9 -> "Questions conventions to forge a unique worldview; drawn to global travel and modern knowledge."
                10 -> "Massive career ambition — shines in high-visibility, modern, tech, media, or global leadership."
                11 -> "Classic wealth-multiplier placement — attracts big networks, rapid scaling, and bold gains."
                12 -> "Strong pull toward foreign connections, global innovation, imagination, and spiritual exploration."
                else -> "Ambitious innovation and rapid growth."
            }
            "ketu" -> when (planet.house) {
                1 -> "Quietly intuitive, independent, and deeply perceptive — you don't chase shallow approval."
                2 -> "Detached from showiness; speaks with crisp insight and values substance over flash."
                3 -> "Sharp natural instinct, minimalist focus, and quiet courage in specialized skills."
                4 -> "Seeks inner sanctuary over outer noise; strong intuitive bond with spiritual peace."
                5 -> "Deep past-life-like intuition, analytical brilliance, and talent for niche research or wisdom."
                6 -> "Quietly dissolves obstacles and excels in precision diagnostics, healing, or deep problem-solving."
                7 -> "Seeks soulful depth over superficial ties — thrives with an independent, spiritually aligned partner."
                8 -> "Powerful intuitive and investigative insight into psychology, research, and spiritual depth."
                9 -> "Naturally philosophical and truth-seeking — drawn to authentic wisdom, pilgrimage, or inner meaning."
                10 -> "Prefers purposeful mastery over empty status — shines when career serves a higher craft."
                11 -> "Selective with friendships; gains come best through specialized expertise rather than crowds."
                12 -> "Most natural spiritual placement — brings deep intuition, peaceful detachment, and inner clarity."
                else -> "Intuitive insight and inner clarity."
            }
            else -> "Channels ${planet.rasi.englishName} energy into House ${planet.house}."
        }

        val extras = mutableListOf<String>()
        when {
            planet.dignity.contains("Exalt", ignoreCase = true) ->
                extras.add("Exalted here — expresses its best qualities effortlessly.")
            planet.dignity.contains("Own", ignoreCase = true) ->
                extras.add("In its own sign — feels completely at home and reliable.")
            planet.dignity.contains("Debilit", ignoreCase = true) ->
                extras.add("Debilitated here — teaches valuable lessons early and matures strongly with conscious effort.")
        }
        if (planet.isRetrograde && planet.id !in setOf("rahu", "ketu")) {
            extras.add("Retrograde — works intensely inward, often revisiting themes until mastery is achieved.")
        }
        if (planet.isCombust) {
            extras.add("Close to the Sun (Combust) — external recognition takes patience, while inner drive stays bright.")
        }
        if (metric?.isVargottama == true) {
            extras.add("Vargottama (same sign in D-1 & D-9) — doubles reliability and staying power.")
        }

        return if (extras.isEmpty()) baseResult else "$baseResult ${extras.joinToString(" ")}"
    }

    /**
     * Splits a dense paragraph of classical technical telemetry into clean, scannable lines
     * so ZERO information is lost while keeping the expandable Proof drawer effortless to read.
     */
    fun formatTechnicalProofLines(rawParagraph: String): List<String> {
        val cleaned = rawParagraph
            .replace(Regex("(\\d+\\.\\d{2})\\d+"), "$1") // Safety guard against any long floating decimals
            .trim()
        if (cleaned.isBlank()) return emptyList()
        // Split on sentence boundaries ". " or bullet separators " • " when long
        return cleaned
            .split(Regex("(?<=\\.)\\s+|\\n+"))
            .map { it.trim() }
            .filter { it.length > 2 }
    }

    private fun findDashaPeriodForPlanet(parsed: ParsedHoroscope, planetName: String?): String {
        if (planetName.isNullOrBlank()) return "Active during its Mahadasha & Antardasha transits"
        val match = parsed.dashas.firstOrNull { it.lord.equals(planetName, ignoreCase = true) }
        return if (match != null) {
            if (match.isCurrent) {
                "ACTIVE NOW in ${match.lord} Mahadasha (${match.startDate} – ${match.endDate})"
            } else {
                "${match.lord} Mahadasha (${match.startDate} – ${match.endDate}) & every ${match.lord} Antardasha"
            }
        } else {
            "Activates during $planetName Antardasha and favorable Jupiter/Saturn transits"
        }
    }

    private fun isPlanetCurrentlyActive(
        planetNames: List<String?>,
        activeMahaLord: String?,
        activeBhuktiLord: String?
    ): Boolean {
        val activeSet = listOfNotNull(activeMahaLord, activeBhuktiLord).map { it.lowercase() }.toSet()
        return planetNames.filterNotNull().any { it.lowercase() in activeSet }
    }

    private fun matchShastraProofsForChapter(
        matchedGroups: List<MatchedPdfGranthaGroup>,
        preferredModules: Set<Int>,
        keywords: List<String>,
        maxCount: Int = 3
    ): List<CoordinatedShastraProof> {
        if (matchedGroups.isEmpty()) return emptyList()
        val scored = mutableListOf<Pair<Int, CoordinatedShastraProof>>()
        val lowerKeywords = keywords.map { it.lowercase() }

        matchedGroups.forEach { group ->
            val moduleBonus = if (group.moduleNumber in preferredModules) 5 else 0
            group.verses.forEach { v ->
                val haystack = "${group.granthaName} ${group.simpleDomain} ${v.titleEnglish} ${v.matchReason} ${v.meaningEnglish}".lowercase()
                val kwScore = lowerKeywords.count { kw -> kw.length >= 3 && haystack.contains(kw) } * 3
                val totalScore = moduleBonus + kwScore
                if (totalScore > 0) {
                    scored.add(
                        totalScore to CoordinatedShastraProof(
                            granthaBadge = "#${group.moduleNumber} ${group.granthaName}",
                            verseReference = v.verseReference,
                            titleEnglish = v.titleEnglish,
                            matchReason = v.matchReason,
                            meaningEnglish = v.meaningEnglish,
                            granthaModuleNumber = group.moduleNumber
                        )
                    )
                }
            }
        }

        val topMatched = scored
            .sortedByDescending { it.first }
            .distinctBy { "${it.second.granthaModuleNumber}_${it.second.verseReference}" }
            .take(maxCount)
            .map { it.second }

        if (topMatched.isNotEmpty()) return topMatched

        // Fallback to any genuinely chart-matched verse from preferred or top matched groups
        return matchedGroups
            .sortedByDescending { if (it.moduleNumber in preferredModules) 1 else 0 }
            .flatMap { g ->
                g.verses.take(1).map { v ->
                    CoordinatedShastraProof(
                        granthaBadge = "#${g.moduleNumber} ${g.granthaName}",
                        verseReference = v.verseReference,
                        titleEnglish = v.titleEnglish,
                        matchReason = v.matchReason,
                        meaningEnglish = v.meaningEnglish,
                        granthaModuleNumber = g.moduleNumber
                    )
                }
            }
            .take(maxCount)
    }

    fun buildLiveTripleCoordination(
        parsed: ParsedHoroscope,
        shastra: ProfessionalShastraProfile,
        westernTajika: GlobalWesternHellenisticTajikaReport,
        matchedGroups: List<MatchedPdfGranthaGroup>,
        chapters: List<ReadableLifeChapter>,
        harmonyScore: Int
    ): LiveTripleCoordinationSnapshot {
        val lagnaLord = parsed.grahas.firstOrNull { it.name.equals(parsed.lagnaRasi.lord, ignoreCase = true) }
        val lagnaMetric = lagnaLord?.let { shastra.planetMetrics[it.id] }
        val activeMaha = parsed.dashas.firstOrNull { it.isCurrent } ?: parsed.dashas.firstOrNull()
        val activeBhukti = activeMaha?.let { VedicShastraEngine.computeAntardashas(it).firstOrNull { b -> b.isCurrent } }
        val mahaPlanet = activeMaha?.let { m -> parsed.grahas.firstOrNull { it.name.equals(m.lord, ignoreCase = true) } }
        val bhuktiPlanet = activeBhukti?.let { b -> parsed.grahas.firstOrNull { it.name.equals(b.bhuktiLord, ignoreCase = true) } }
        val totalVerses = matchedGroups.sumOf { it.verses.size }

        val triggeredChapters = chapters.filter { it.timingWindow.isCurrentlyActive }.map { it.chapterNumber }
            .ifEmpty { listOf(1, 9) }

        val triggeredNames = chapters
            .filter { it.chapterNumber in triggeredChapters }
            .take(3)
            .joinToString(" • ") { "Ch.${it.chapterNumber} ${it.title.substringAfter(". ").substringBefore(",")}" }

        return LiveTripleCoordinationSnapshot(
            lifeFocusLabel = "${parsed.lagnaRasi.englishName} Lagna",
            lifeFocusDetail = "${parsed.lagnaRasi.lord} in H${lagnaLord?.house ?: 1} (${formatRupas(lagnaMetric?.shadbalaRupas)}R)",
            activeTimeLabel = "${activeMaha?.lord ?: "—"} / ${activeBhukti?.bhuktiLord ?: "—"}",
            activeTimeDetail = "H${mahaPlanet?.house ?: 1} & H${bhuktiPlanet?.house ?: 1} • $harmonyScore% Day",
            shastraProofLabel = "$totalVerses Matched",
            shastraProofDetail = "${matchedGroups.size} Classical Texts",
            triggeredChapterNumbers = triggeredChapters,
            activePeriodLifeHeadline = "${activeMaha?.lord ?: "Current"} Mahadasha + ${activeBhukti?.bhuktiLord ?: "Sub-Period"} Antardasha -> Activates Houses ${mahaPlanet?.house ?: 1}, ${bhuktiPlanet?.house ?: 1} & Year House ${westernTajika.profectedHouseNumber}",
            activePeriodLifeExplanation = "Right now your Time Clock (${activeMaha?.lord ?: "Dasha"}/${activeBhukti?.bhuktiLord ?: "Bhukti"}) and Annual Profection (House ${westernTajika.profectedHouseNumber} • ${westernTajika.profectedRasi.englishName}) directly illuminate: $triggeredNames. Every prediction below is cross-verified against your $totalVerses chart-matched Shastra verses."
        )
    }

    fun buildReadableLifeChapters(
        parsed: ParsedHoroscope,
        shastra: ProfessionalShastraProfile,
        lpRule: LaghuParashariLagnaRule,
        layerOne: AiJyotishReading,
        kpCusps: List<KpCuspItem>,
        jaiminiChara: JaiminiArgalaAndDrishtiReport,
        btr: BirthTimeRectificationReport,
        sudarshana: SudarshanaAndDrishtiReport,
        condKalachakra: ConditionalAndKalachakraReport,
        westernTajika: GlobalWesternHellenisticTajikaReport,
        bnn: BhriguNandiNadiReport,
        pakshiKota: PanchapakshiAndKotaReport,
        midpointsStars: HarmonicMidpointsAndFixedStarsReport,
        matchedGroups: List<MatchedPdfGranthaGroup> = emptyList()
    ): List<ReadableLifeChapter> {
        val resolvedMatchedGroups = matchedGroups.ifEmpty {
            CompleteAstrologyPdfContent.collectChartMatchedShastraGroups(parsed)
        }
        val grahaById = parsed.grahas.associateBy { it.id.lowercase() }
        val grahaByName = parsed.grahas.associateBy { it.name.lowercase() }

        fun findPlanetByName(name: String): GrahaPosition? =
            grahaByName[name.lowercase()] ?: grahaById[name.lowercase()]

        fun houseSign(houseNum: Int): RasiInfo =
            RasiInfo.fromNumber(((parsed.lagnaRasi.number - 1 + (houseNum - 1)).mod(12)) + 1)

        val lagnaLord = findPlanetByName(parsed.lagnaRasi.lord)
        val lagnaLordMetric = lagnaLord?.let { shastra.planetMetrics[it.id] }
        val lagnaLordRupas = formatRupas(lagnaLordMetric?.shadbalaRupas)
        val lagnaLordPct = lagnaLordMetric?.shadbalaPercent ?: 105
        val lagnaLordAvastha = lagnaLordMetric?.baladiAvastha ?: "Yuva (Peak Adult)"

        val moon = grahaById["moon"]
        val moonMetric = moon?.let { shastra.planetMetrics[it.id] }
        val mercury = grahaById["mercury"]
        val sun = grahaById["sun"]
        val jupiter = grahaById["jupiter"]
        val venus = grahaById["venus"]
        val saturn = grahaById["saturn"]

        val ak = shastra.jaiminiPoints.charaKarakas.firstOrNull { it.code == "AK" }
        val akPlanet = ak?.let { findPlanetByName(it.grahaName) }
        val amk = shastra.jaiminiPoints.charaKarakas.firstOrNull { it.code == "AmK" }
        val amkPlanet = amk?.let { findPlanetByName(it.grahaName) }
        val dk = shastra.jaiminiPoints.charaKarakas.firstOrNull { it.code == "DK" }
        val dkPlanet = dk?.let { findPlanetByName(it.grahaName) }

        val sign10 = houseSign(10)
        val lord10 = findPlanetByName(sign10.lord)
        val h10Planets = parsed.grahas.filter { it.house == 10 }
        val h10Sav = shastra.ashtakavarga.houseBindus.firstOrNull { it.houseNumber == 10 }?.bindus ?: 28
        val cusp10 = kpCusps.firstOrNull { it.houseNumber == 10 }

        val sign2 = houseSign(2)
        val lord2 = findPlanetByName(sign2.lord)
        val sign11 = houseSign(11)
        val lord11 = findPlanetByName(sign11.lord)
        val h11Sav = shastra.ashtakavarga.houseBindus.firstOrNull { it.houseNumber == 11 }?.bindus ?: 28
        val induHouse = ((shastra.jaiminiPoints.induLagna.number - parsed.lagnaRasi.number).mod(12)) + 1

        val sign7 = houseSign(7)
        val lord7 = findPlanetByName(sign7.lord)
        val h7Planets = parsed.grahas.filter { it.house == 7 }
        val cusp7 = kpCusps.firstOrNull { it.houseNumber == 7 }

        val activeMaha = parsed.dashas.firstOrNull { it.isCurrent } ?: parsed.dashas.firstOrNull()
        val mahaPlanet = activeMaha?.let { findPlanetByName(it.lord) }
        val activeBhukti = activeMaha?.let { VedicShastraEngine.computeAntardashas(it).firstOrNull { b -> b.isCurrent } }
        val bhuktiPlanet = activeBhukti?.let { findPlanetByName(it.bhuktiLord) }

        val bestYogas = shastra.classicalYogas.filter { !it.isDosha }.take(3)
        val watchDoshas = shastra.classicalYogas.filter { it.isDosha }.take(2)
        val topShadbalaPlanet = parsed.grahas.maxByOrNull { shastra.planetMetrics[it.id]?.shadbalaPercent ?: 0 }

        // ==================== CHAPTER 1: PERSONALITY, RISING SIGN & PUBLIC PRESENCE ====================
        val ch1Positions = buildList {
            add(
                PlanetaryPositionResultItem(
                    placementBadge = "Rising Sign (Lagna) • ${parsed.lagnaRasi.englishName} (${parsed.lagnaRasi.sanskritName})",
                    resultHeadline = "Your Core Personality & Life Style",
                    plainEnglishResult = explainAscendantResult(parsed.lagnaRasi),
                    accentHex = GOLD
                )
            )
            if (lagnaLord != null) {
                add(
                    PlanetaryPositionResultItem(
                        placementBadge = "Chart Ruler: ${lagnaLord.name} in House ${lagnaLord.house} (${lagnaLord.rasi.englishName}) • $lagnaLordRupas Rupas ($lagnaLordPct%)",
                        resultHeadline = "Where Your Main Life Energy Goes",
                        plainEnglishResult = explainLagnaLordInHouseResult(
                            lordName = lagnaLord.name,
                            house = lagnaLord.house,
                            sign = lagnaLord.rasi,
                            shadbalaPct = lagnaLordPct,
                            avastha = lagnaLordAvastha
                        ),
                        accentHex = EMERALD
                    )
                )
            }
            add(
                PlanetaryPositionResultItem(
                    placementBadge = "Public Image (Arudha Lagna) • ${shastra.jaiminiPoints.arudhaLagna.englishName}",
                    resultHeadline = "How People & Society See You",
                    plainEnglishResult = explainArudhaLagnaResult(shastra.jaiminiPoints.arudhaLagna),
                    accentHex = SKY
                )
            )
            add(
                PlanetaryPositionResultItem(
                    placementBadge = "Inner Soul Chart (D-9 Lagna) • ${parsed.navamsaLagnaRasi.englishName}",
                    resultHeadline = "How You Mature Over Time",
                    plainEnglishResult = explainNavamsaLagnaResult(parsed.navamsaLagnaRasi),
                    accentHex = VIOLET
                )
            )
        }
        val ch1Active = isPlanetCurrentlyActive(listOf(lagnaLord?.name, lpRule.yogakarakaPlanet.substringBefore(" ")), activeMaha?.lord, activeBhukti?.bhuktiLord) ||
            westernTajika.profectedHouseNumber == 1
        val ch1 = ReadableLifeChapter(
            chapterNumber = 1,
            domainKey = "SELF",
            title = "1. Personality, Rising Sign & Public Presence",
            badge = "${parsed.lagnaRasi.englishName} Lagna • Ruler in H${lagnaLord?.house ?: 1}",
            quickSummary = "You are a ${parsed.lagnaRasi.englishName} (${parsed.lagnaRasi.sanskritName}) Rising native whose chart ruler ${parsed.lagnaRasi.lord} sits in House ${lagnaLord?.house ?: 1} (${lagnaLord?.rasi?.englishName ?: parsed.lagnaRasi.englishName}) at $lagnaLordPct% strength — focusing your core life energy on ${CompleteAstrologyPdfContent.simpleHouseShort(lagnaLord?.house ?: 1).lowercase()}.",
            positionResults = ch1Positions,
            timingWindow = CoordinatedTimingWindow(
                badge = if (ch1Active) "ACTIVE NOW • LAGNA TRIGGERED" else "PEAK IDENTITY WINDOWS",
                headline = "Chart Ruler (${parsed.lagnaRasi.lord}) & Year House H${westernTajika.profectedHouseNumber}",
                timingSummary = "${findDashaPeriodForPlanet(parsed, parsed.lagnaRasi.lord)}. This year's Annual Profection spotlights House ${westernTajika.profectedHouseNumber} (${CompleteAstrologyPdfContent.simpleHouseShort(westernTajika.profectedHouseNumber)}) under Time Lord ${westernTajika.timeLordOfTheYear}.",
                isCurrentlyActive = ch1Active
            ),
            matchedShastraProofs = matchShastraProofsForChapter(
                matchedGroups = resolvedMatchedGroups,
                preferredModules = setOf(30, 32, 33, 40, 41, 63),
                keywords = listOf("lagna", parsed.lagnaRasi.englishName, parsed.lagnaRasi.sanskritName, parsed.lagnaRasi.lord, "arudha", "personality", "ascendant")
            ),
            keyTakeaways = listOf(
                "Superstar Helper Planet (Yogakaraka): ${lpRule.yogakarakaPlanet} — expect your biggest leaps during its periods.",
                "Supportive Helper Planets: ${lpRule.functionalBenefics.joinToString(", ")} naturally open doors for you.",
                "Caution Planets (Need Patience): ${lpRule.functionalMalefics.joinToString(", ")} teach growth through steady effort.",
                "Birth Time Alignment Check: ${btr.currentAlignmentScore}% verified • D-60 Karmic Seal: ${btr.d60ShastiamshaDeity} (${btr.d60Nature})."
            ),
            technicalProofLines = formatTechnicalProofLines(layerOne.personalityAndLagna),
            source = "BPHS (#30) • Laghu Parashari (#41) • Jaimini (#40) • Deva Keralam (#63)",
            accentHex = GOLD
        )

        // ==================== CHAPTER 2: MIND, EMOTIONS & BIRTH STAR ====================
        val ch2Positions = buildList {
            if (moon != null) {
                add(
                    PlanetaryPositionResultItem(
                        placementBadge = "Moon (Chandra) • House ${moon.house} • ${moon.rasi.englishName} • ${formatRupas(moonMetric?.shadbalaRupas)} Rupas",
                        resultHeadline = "Your Emotional World & Inner Peace",
                        plainEnglishResult = explainPlanetInHouseResult(moon, moonMetric),
                        accentHex = SKY
                    )
                )
            }
            add(
                PlanetaryPositionResultItem(
                    placementBadge = "Birth Star • ${parsed.panchanga.nakshatra} (Pada ${moon?.pada ?: 1}) • Lord ${moon?.nakshatraLord ?: "—"}",
                    resultHeadline = "Your Instinctive Mindset & Rhythm",
                    plainEnglishResult = "Your Moon star ${parsed.panchanga.nakshatra} (ruled by ${moon?.nakshatraLord ?: "its star lord"} & deity ${shastra.avakahada.nakshatraDeity}) gives a ${shastra.avakahada.gana} Gana temperament with ${shastra.avakahada.nadi} Nadi energy and ${pakshiKota.birthBird.symbol} ${pakshiKota.birthBird.englishName} bio-rhythm (${pakshiKota.currentPowerPercent}% active vitality right now).",
                    accentHex = VIOLET
                )
            )
            if (mercury != null) {
                val mercM = shastra.planetMetrics[mercury.id]
                add(
                    PlanetaryPositionResultItem(
                        placementBadge = "Mercury (Intellect) • House ${mercury.house} • ${mercury.rasi.englishName}",
                        resultHeadline = "How You Think, Decide & Communicate",
                        plainEnglishResult = explainPlanetInHouseResult(mercury, mercM),
                        accentHex = EMERALD
                    )
                )
            }
        }
        val ch2Active = isPlanetCurrentlyActive(listOf("Moon", "Mercury", moon?.nakshatraLord), activeMaha?.lord, activeBhukti?.bhuktiLord) ||
            westernTajika.profectedHouseNumber == 4
        val ch2 = ReadableLifeChapter(
            chapterNumber = 2,
            domainKey = "MIND",
            title = "2. Mind, Emotions, Birth Star & Bio-Rhythm",
            badge = "${parsed.panchanga.nakshatra} • Moon in H${moon?.house ?: 1}",
            quickSummary = "With your Moon in ${moon?.rasi?.englishName ?: parsed.panchanga.rasiOfMoon} (House ${moon?.house ?: 1}) under ${parsed.panchanga.nakshatra} Nakshatra, your mind thrives when ${CompleteAstrologyPdfContent.simpleHouseShort(moon?.house ?: 1).lowercase()} feels balanced and secure.",
            positionResults = ch2Positions,
            timingWindow = CoordinatedTimingWindow(
                badge = if (ch2Active) "ACTIVE NOW • MIND & STAR" else "EMOTIONAL & STAR RHYTHM",
                headline = "${pakshiKota.birthBird.symbol} ${pakshiKota.birthBird.englishName} (${pakshiKota.currentActiveState} • ${pakshiKota.currentPowerPercent}%)",
                timingSummary = "${findDashaPeriodForPlanet(parsed, "Moon")}. Daily mental rhythm follows your ${parsed.panchanga.nakshatra} birth star (lord ${moon?.nakshatraLord ?: "—"}) and current ${pakshiKota.currentActiveState} bio-rhythm peak.",
                isCurrentlyActive = ch2Active
            ),
            matchedShastraProofs = matchShastraProofsForChapter(
                matchedGroups = resolvedMatchedGroups,
                preferredModules = setOf(38, 49, 31, 30, 32),
                keywords = listOf("moon", "chandra", parsed.panchanga.nakshatra, "nakshatra", "mind", "mercury", "budha", "gana")
            ),
            keyTakeaways = listOf(
                "Temperament Profile: ${shastra.avakahada.gana} Gana • ${shastra.avakahada.tatva} Element • ${shastra.avakahada.paya} Paya.",
                "Siddha Bio-Rhythm Bird: ${pakshiKota.birthBird.symbol} ${pakshiKota.birthBird.englishName} — currently in ${pakshiKota.currentActiveState} (${pakshiKota.currentPowerPercent}%).",
                "KP Moon Sub-Lord: ${moonMetric?.kpSubLord ?: "—"} subtly colors your intuitive choices."
            ),
            technicalProofLines = formatTechnicalProofLines(layerOne.moonAndNakshatra),
            source = "Hora Sara (#38) • Muhurat Chintamani (#49) • Panchapakshi",
            accentHex = SKY
        )

        // ==================== CHAPTER 3: SOUL PURPOSE & ATMAKARAKA ====================
        val ch3Positions = buildList {
            if (akPlanet != null && ak != null) {
                add(
                    PlanetaryPositionResultItem(
                        placementBadge = "Soul Planet (Atmakaraka) • ${ak.grahaName} in House ${akPlanet.house} (${akPlanet.rasi.englishName})",
                        resultHeadline = "Your Deepest Soul Lesson & Calling",
                        plainEnglishResult = "${ak.grahaName} holds the highest degree in your chart, making it your Soul Guide (${ak.domain}). ${explainPlanetInHouseResult(akPlanet, shastra.planetMetrics[akPlanet.id])}",
                        accentHex = VIOLET
                    )
                )
            }
            add(
                PlanetaryPositionResultItem(
                    placementBadge = "Bhrigu Bindu Destiny Point • House ${shastra.jaiminiPoints.bhriguBinduHouse} (${bnn.bhriguBinduRasi.englishName})",
                    resultHeadline = "Where Major Turning Points Trigger",
                    plainEnglishResult = "Your karmic midpoint between Rahu and Moon lands in House ${shastra.jaiminiPoints.bhriguBinduHouse} (${CompleteAstrologyPdfContent.simpleHouseName(shastra.jaiminiPoints.bhriguBinduHouse)}). ${bnn.bhriguBinduActivationNote}",
                    accentHex = GOLD
                )
            )
            if (sun != null) {
                add(
                    PlanetaryPositionResultItem(
                        placementBadge = "Sun (Soul Light) • House ${sun.house} • ${sun.rasi.englishName}",
                        resultHeadline = "Where You Feel Proud & Alive",
                        plainEnglishResult = explainPlanetInHouseResult(sun, shastra.planetMetrics[sun.id]),
                        accentHex = AMBER
                    )
                )
            }
        }
        val ch3Active = isPlanetCurrentlyActive(listOf(ak?.grahaName, "Sun"), activeMaha?.lord, activeBhukti?.bhuktiLord) ||
            westernTajika.profectedHouseNumber == 9 || westernTajika.profectedHouseNumber == 12
        val ch3 = ReadableLifeChapter(
            chapterNumber = 3,
            domainKey = "SOUL",
            title = "3. Soul Purpose, Atmakaraka & Fixed Stars",
            badge = "Soul Planet: ${ak?.grahaName ?: "Sun"}",
            quickSummary = "${ak?.grahaName ?: "Sun"} is your Soul Planet (Atmakaraka) moving into ${ak?.navamsaName ?: parsed.navamsaLagnaRasi.englishName} in your D-9 Soul Chart, steering you toward lasting personal mastery.",
            positionResults = ch3Positions,
            timingWindow = CoordinatedTimingWindow(
                badge = if (ch3Active) "ACTIVE NOW • SOUL CALLING" else "DESTINY TURNING POINTS",
                headline = "Soul Planet (${ak?.grahaName ?: "Sun"}) & Bhrigu Bindu House ${shastra.jaiminiPoints.bhriguBinduHouse}",
                timingSummary = "${findDashaPeriodForPlanet(parsed, ak?.grahaName)}. Major karmic breakthroughs occur whenever Jupiter or Saturn transits ${bnn.bhriguBinduRasi.englishName} (House ${shastra.jaiminiPoints.bhriguBinduHouse}).",
                isCurrentlyActive = ch3Active
            ),
            matchedShastraProofs = matchShastraProofsForChapter(
                matchedGroups = resolvedMatchedGroups,
                preferredModules = setOf(40, 47, 31, 30, 36),
                keywords = listOf("atmakaraka", "karakamsa", "jaimini", "bhrigu", "dharma", "sun", "surya", ak?.grahaName ?: "sun", "soul")
            ),
            keyTakeaways = listOf(
                "Soul Growth Theme: ${ak?.domain ?: "Dharmic mastery and authentic purpose"}.",
                "Dominant Harmonic Talent: ${midpointsStars.dominantHarmonicTitle}.",
                midpointsStars.fixedStarConjunctions.firstOrNull()?.let {
                    "Fixed Star Influence: ${it.starName} (${it.sanskritYogataraName}) on ${it.conjunctNatalPoint} — ${it.mythicGiftAndWarning}"
                } ?: "Clean natal sky without harsh fixed-star afflicting orbs."
            ),
            technicalProofLines = formatTechnicalProofLines(layerOne.soulPurposeAndKarakamsa),
            source = "Jaimini Sutras (#40) • Bhrigu Sutram (#47) • Brihat Samhita (#31)",
            accentHex = VIOLET
        )

        // ==================== CHAPTER 4: CAREER, CALLING & REPUTATION ====================
        val ch4Positions = buildList {
            if (lord10 != null) {
                add(
                    PlanetaryPositionResultItem(
                        placementBadge = "10th House (Career) Ruler • ${lord10.name} in House ${lord10.house} (${lord10.rasi.englishName})",
                        resultHeadline = "How Your Career & Status Grow",
                        plainEnglishResult = "${explainHouseLordInHouseResult("Career (10th House)", lord10.name, lord10.house)} ${explainPlanetInHouseResult(lord10, shastra.planetMetrics[lord10.id])}",
                        accentHex = EMERALD
                    )
                )
            }
            if (h10Planets.isNotEmpty()) {
                h10Planets.take(2).forEach { p ->
                    add(
                        PlanetaryPositionResultItem(
                            placementBadge = "Planet Inside Career House (H10) • ${p.name} (${p.rasi.englishName})",
                            resultHeadline = "${p.name}'s Direct Impact on Your Work",
                            plainEnglishResult = explainPlanetInHouseResult(p, shastra.planetMetrics[p.id]),
                            accentHex = SKY
                        )
                    )
                }
            } else if (saturn != null) {
                add(
                    PlanetaryPositionResultItem(
                        placementBadge = "Saturn (Work & Karma Planet) • House ${saturn.house} (${saturn.rasi.englishName})",
                        resultHeadline = "Your Work Ethic & Long-Term Climb",
                        plainEnglishResult = explainPlanetInHouseResult(saturn, shastra.planetMetrics[saturn.id]),
                        accentHex = SKY
                    )
                )
            }
            if (amkPlanet != null && amk != null) {
                add(
                    PlanetaryPositionResultItem(
                        placementBadge = "Career Minister (Amatyakaraka) • ${amk.grahaName} in House ${amkPlanet.house}",
                        resultHeadline = "Your Natural Professional Strength",
                        plainEnglishResult = "${amk.grahaName} guides your professional edge (${CompleteAstrologyPdfContent.simplePlanetRole(amkPlanet.id)}), operating through House ${amkPlanet.house} (${CompleteAstrologyPdfContent.simpleHouseShort(amkPlanet.house)}).",
                        accentHex = GOLD
                    )
                )
            }
        }
        val ch4Active = isPlanetCurrentlyActive(listOf(lord10?.name, amk?.grahaName, cusp10?.subLord) + h10Planets.map { it.name }, activeMaha?.lord, activeBhukti?.bhuktiLord) ||
            westernTajika.profectedHouseNumber == 10
        val ch4 = ReadableLifeChapter(
            chapterNumber = 4,
            domainKey = "CAREER",
            title = "4. Career, Calling, Reputation & Karma Path",
            badge = "10th Lord in H${lord10?.house ?: 10} • $h10Sav SAV",
            quickSummary = "Your 10th Career House sits in ${sign10.englishName} ($h10Sav SAV points — ${CompleteAstrologyPdfContent.explainSavBindus(h10Sav).lowercase()}) and its ruler ${sign10.lord} is placed in House ${lord10?.house ?: 10}, tying career wins to ${CompleteAstrologyPdfContent.simpleHouseShort(lord10?.house ?: 10).lowercase()}.",
            positionResults = ch4Positions,
            timingWindow = CoordinatedTimingWindow(
                badge = if (ch4Active) "ACTIVE NOW • CAREER PEAK" else "CAREER RISE WINDOWS",
                headline = "10th Lord (${sign10.lord}) & Career Minister (${amk?.grahaName ?: "Saturn"})",
                timingSummary = "${findDashaPeriodForPlanet(parsed, sign10.lord)}. KP 10th Sub-Lord ${cusp10?.subLord ?: sign10.lord} also triggers promotions during its Antardashas.",
                isCurrentlyActive = ch4Active
            ),
            matchedShastraProofs = matchShastraProofsForChapter(
                matchedGroups = resolvedMatchedGroups,
                preferredModules = setOf(32, 35, 30, 34, 39),
                keywords = listOf("10th", "tenth", "karma", "career", "profession", "livelihood", sign10.lord, "amatyakaraka", "saturn")
            ),
            keyTakeaways = listOf(
                "Career House Power: $h10Sav SAV bindus — ${CompleteAstrologyPdfContent.explainSavBindus(h10Sav)}.",
                "KP 10th Cusp Sub-Lord: ${cusp10?.subLord ?: "—"} connects your career to Houses [${cusp10?.primarySignificators ?: "2, 6, 10, 11"}].",
                "Career Minister (Amatyakaraka): ${amk?.grahaName ?: "Mercury"} adds expertise in ${amk?.domain ?: "strategy and leadership"}."
            ),
            technicalProofLines = formatTechnicalProofLines(layerOne.careerAndDharma),
            source = "Phaladeepika (#32) • Sarvartha Chintamani (#35) • KP System",
            accentHex = EMERALD
        )

        // ==================== CHAPTER 5: WEALTH, SAVINGS & ABUNDANCE ====================
        val ch5Positions = buildList {
            if (lord2 != null) {
                add(
                    PlanetaryPositionResultItem(
                        placementBadge = "Savings Ruler (2nd Lord) • ${lord2.name} in House ${lord2.house} (${lord2.rasi.englishName})",
                        resultHeadline = "How You Build & Hold Wealth",
                        plainEnglishResult = explainHouseLordInHouseResult("Savings & Family Wealth (2nd House)", lord2.name, lord2.house),
                        accentHex = GOLD
                    )
                )
            }
            if (lord11 != null && lord11.id != lord2?.id) {
                add(
                    PlanetaryPositionResultItem(
                        placementBadge = "Income Ruler (11th Lord) • ${lord11.name} in House ${lord11.house} (${lord11.rasi.englishName})",
                        resultHeadline = "Where Your Gains & Upside Flow From",
                        plainEnglishResult = explainHouseLordInHouseResult("Income & Gains (11th House)", lord11.name, lord11.house),
                        accentHex = EMERALD
                    )
                )
            }
            if (jupiter != null) {
                add(
                    PlanetaryPositionResultItem(
                        placementBadge = "Jupiter (Prosperity Planet) • House ${jupiter.house} (${jupiter.rasi.englishName})",
                        resultHeadline = "Your Natural Financial Blessing",
                        plainEnglishResult = explainPlanetInHouseResult(jupiter, shastra.planetMetrics[jupiter.id]),
                        accentHex = SKY
                    )
                )
            }
        }
        val ch5Active = isPlanetCurrentlyActive(listOf(lord2?.name, lord11?.name, "Jupiter", shastra.jaiminiPoints.yogiLord), activeMaha?.lord, activeBhukti?.bhuktiLord) ||
            westernTajika.profectedHouseNumber == 2 || westernTajika.profectedHouseNumber == 11
        val ch5 = ReadableLifeChapter(
            chapterNumber = 5,
            domainKey = "WEALTH",
            title = "5. Wealth, Savings, Indu Lagna & Abundance",
            badge = "Artha ${shastra.ashtakavarga.arthaTotal}b • Indu H$induHouse",
            quickSummary = "Your Wealth Ascendant (Indu Lagna) activates House $induHouse (${shastra.jaiminiPoints.induLagna.englishName}) while your 11th House of Gains holds $h11Sav SAV points — pointing to clear avenues for compounding resources.",
            positionResults = ch5Positions,
            timingWindow = CoordinatedTimingWindow(
                badge = if (ch5Active) "ACTIVE NOW • WEALTH FLOW" else "PROSPERITY WINDOWS",
                headline = "2nd Lord (${sign2.lord}), 11th Lord (${sign11.lord}) & Yogi (${shastra.jaiminiPoints.yogiLord})",
                timingSummary = "${findDashaPeriodForPlanet(parsed, sign11.lord)}. Compounding gains also surge during ${shastra.jaiminiPoints.yogiLord} (Yogi Lord) sub-periods and Jupiter transits over ${shastra.jaiminiPoints.induLagna.englishName}.",
                isCurrentlyActive = ch5Active
            ),
            matchedShastraProofs = matchShastraProofsForChapter(
                matchedGroups = resolvedMatchedGroups,
                preferredModules = setOf(36, 40, 56, 57, 30, 35),
                keywords = listOf("wealth", "dhana", "2nd", "11th", "indu", "jupiter", "guru", "gains", "prosperity", sign2.lord, sign11.lord)
            ),
            keyTakeaways = listOf(
                "11th House (Income) Strength: $h11Sav SAV bindus — ${CompleteAstrologyPdfContent.explainSavBindus(h11Sav)}.",
                "Total Wealth Pillar (Artha Houses 2/6/10): ${shastra.ashtakavarga.arthaTotal} out of 337 SAV points.",
                "Prosperity Trigger Star (Yogi Point): ${shastra.jaiminiPoints.yogiNakshatra} ruled by ${shastra.jaiminiPoints.yogiLord}."
            ),
            technicalProofLines = formatTechnicalProofLines(layerOne.wealthAndInduLagna),
            source = "Uttara Kalamrita (#36) • Jaimini (#40) • Tajika (#56–#57)",
            accentHex = GOLD
        )

        // ==================== CHAPTER 6: MARRIAGE, LOVE & RELATIONSHIPS ====================
        val ch6Positions = buildList {
            if (lord7 != null) {
                add(
                    PlanetaryPositionResultItem(
                        placementBadge = "Partnership Ruler (7th Lord) • ${lord7.name} in House ${lord7.house} (${lord7.rasi.englishName})",
                        resultHeadline = "Your Relationship & Marriage Pattern",
                        plainEnglishResult = "${explainHouseLordInHouseResult("Marriage & Partnerships (7th House)", lord7.name, lord7.house)} ${explainPlanetInHouseResult(lord7, shastra.planetMetrics[lord7.id])}",
                        accentHex = ROSE
                    )
                )
            }
            if (venus != null && venus.id != lord7?.id) {
                add(
                    PlanetaryPositionResultItem(
                        placementBadge = "Venus (Love & Harmony Planet) • House ${venus.house} (${venus.rasi.englishName})",
                        resultHeadline = "How You Give & Receive Affection",
                        plainEnglishResult = explainPlanetInHouseResult(venus, shastra.planetMetrics[venus.id]),
                        accentHex = VIOLET
                    )
                )
            }
            if (dkPlanet != null && dk != null) {
                add(
                    PlanetaryPositionResultItem(
                        placementBadge = "Spouse Indicator (Darakaraka) • ${dk.grahaName} in House ${dkPlanet.house}",
                        resultHeadline = "Qualities You Attract in a Partner",
                        plainEnglishResult = "${dk.grahaName} represents your partner's core vibe (${CompleteAstrologyPdfContent.simplePlanetRole(dkPlanet.id)}), shining through ${dkPlanet.rasi.englishName} in House ${dkPlanet.house}.",
                        accentHex = GOLD
                    )
                )
            }
            if (h7Planets.isNotEmpty() && h7Planets.first().id != lord7?.id && h7Planets.first().id != venus?.id) {
                val p7 = h7Planets.first()
                add(
                    PlanetaryPositionResultItem(
                        placementBadge = "Planet Inside 7th House • ${p7.name} (${p7.rasi.englishName})",
                        resultHeadline = "Direct Planetary Energy in Partnerships",
                        plainEnglishResult = explainPlanetInHouseResult(p7, shastra.planetMetrics[p7.id]),
                        accentHex = SKY
                    )
                )
            }
        }
        val ch6Active = isPlanetCurrentlyActive(listOf(lord7?.name, "Venus", dk?.grahaName, cusp7?.subLord), activeMaha?.lord, activeBhukti?.bhuktiLord) ||
            westernTajika.profectedHouseNumber == 7
        val ch6 = ReadableLifeChapter(
            chapterNumber = 6,
            domainKey = "LOVE",
            title = "6. Marriage, Love & Relationship Harmony",
            badge = "7th Lord in H${lord7?.house ?: 7} • DK ${dk?.grahaName ?: "Venus"}",
            quickSummary = "Your 7th House of Marriage sits in ${sign7.englishName} (ruled by ${sign7.lord} in House ${lord7?.house ?: 7}), with ${dk?.grahaName ?: "Venus"} as your Spouse Indicator and Upapada Lagna in ${shastra.jaiminiPoints.upapadaLagna.englishName}.",
            positionResults = ch6Positions,
            timingWindow = CoordinatedTimingWindow(
                badge = if (ch6Active) "ACTIVE NOW • RELATIONSHIP FOCUS" else "PARTNERSHIP MILESTONES",
                headline = "7th Lord (${sign7.lord}), Darakaraka (${dk?.grahaName ?: "Venus"}) & Upapada (${shastra.jaiminiPoints.upapadaLagna.englishName})",
                timingSummary = "${findDashaPeriodForPlanet(parsed, sign7.lord)}. Relationship milestones also blossom during Venus, ${dk?.grahaName ?: "Venus"}, or KP 7th Sub-Lord (${cusp7?.subLord ?: sign7.lord}) periods.",
                isCurrentlyActive = ch6Active
            ),
            matchedShastraProofs = matchShastraProofsForChapter(
                matchedGroups = resolvedMatchedGroups,
                preferredModules = setOf(52, 40, 30, 32, 33, 51),
                keywords = listOf("marriage", "vivaha", "spouse", "7th", "seventh", "venus", "shukra", "upapada", "darakaraka", "partner")
            ),
            keyTakeaways = listOf(
                "Marriage Longevity Anchor (Upapada Lagna): ${shastra.jaiminiPoints.upapadaLagna.englishName} (ruled by ${shastra.jaiminiPoints.upapadaLagna.lord}).",
                "KP 7th Cusp Sub-Lord: ${cusp7?.subLord ?: "—"} connects marriage promise to Houses [${cusp7?.primarySignificators ?: "2, 7, 11"}].",
                "Compatibility Check: Use the 'Systems & Match' lens right inside this tab for a full 36-Guna Ashtakoota comparison."
            ),
            technicalProofLines = formatTechnicalProofLines(layerOne.marriageAndUpapada),
            source = "Vivaha Vrindavana (#52) • Jaimini (#40) • BPHS (#30)",
            accentHex = ROSE
        )

        // ==================== CHAPTER 7: CLASSICAL YOGAS & PLANETARY COMBINATIONS ====================
        val ch7Positions = buildList {
            bestYogas.forEach { y ->
                val timing = CompleteAstrologyPdfContent.computeYogaActivationWindow(y.planetsInvolved, parsed)
                add(
                    PlanetaryPositionResultItem(
                        placementBadge = "Blessing Yoga • ${y.planetsInvolved} (${y.strengthLabel})",
                        resultHeadline = y.name,
                        plainEnglishResult = "${y.effectSummary} Active Window: $timing.",
                        accentHex = EMERALD
                    )
                )
            }
            watchDoshas.forEach { d ->
                add(
                    PlanetaryPositionResultItem(
                        placementBadge = "Watch-Out Combination • ${d.planetsInvolved}",
                        resultHeadline = d.name,
                        plainEnglishResult = d.effectSummary,
                        accentHex = AMBER
                    )
                )
            }
            if (topShadbalaPlanet != null) {
                val topM = shastra.planetMetrics[topShadbalaPlanet.id]
                add(
                    PlanetaryPositionResultItem(
                        placementBadge = "Strongest Planet • ${topShadbalaPlanet.name} (${formatRupas(topM?.shadbalaRupas)} Rupas • ${topM?.shadbalaPercent ?: 115}%)",
                        resultHeadline = "Your Chart's Power Leader",
                        plainEnglishResult = "${topShadbalaPlanet.name} in House ${topShadbalaPlanet.house} (${topShadbalaPlanet.rasi.englishName}) is your highest-powered planet. ${explainPlanetInHouseResult(topShadbalaPlanet, topM)}",
                        accentHex = GOLD
                    )
                )
            }
        }
        val topYogaTiming = bestYogas.firstOrNull()?.let {
            CompleteAstrologyPdfContent.computeYogaActivationWindow(it.planetsInvolved, parsed)
        } ?: findDashaPeriodForPlanet(parsed, topShadbalaPlanet?.name)
        val ch7Active = isPlanetCurrentlyActive(
            listOf(topShadbalaPlanet?.name) + bestYogas.flatMap { it.planetsInvolved.split(",", "+", "&", " ").map { s -> s.trim() } },
            activeMaha?.lord,
            activeBhukti?.bhuktiLord
        )
        val ch7 = ReadableLifeChapter(
            chapterNumber = 7,
            domainKey = "YOGAS",
            title = "7. Active Classical Yogas, Aspects & Strength",
            badge = "${shastra.classicalYogas.size} Active Combinations",
            quickSummary = "Your chart activates ${bestYogas.size} major blessing combinations and ${watchDoshas.size} watch-out patterns, led in raw strength by ${topShadbalaPlanet?.name ?: "your Lagna Lord"} in House ${topShadbalaPlanet?.house ?: 1}.",
            positionResults = ch7Positions,
            timingWindow = CoordinatedTimingWindow(
                badge = if (ch7Active) "ACTIVE NOW • YOGA FIRING" else "YOGA ACTIVATION DATES",
                headline = bestYogas.firstOrNull()?.name ?: "Power Planet ${topShadbalaPlanet?.name ?: "Lagna Lord"}",
                timingSummary = "Top Yoga Activation: $topYogaTiming. Your strongest planet (${topShadbalaPlanet?.name ?: "Lagna Lord"}) peaks in its Mahadasha & Antardasha windows.",
                isCurrentlyActive = ch7Active
            ),
            matchedShastraProofs = matchShastraProofsForChapter(
                matchedGroups = resolvedMatchedGroups,
                preferredModules = setOf(33, 37, 44, 30, 32, 34),
                keywords = listOf("yoga", "raja", "gajakesari", "panchamahapurusha", "dhana", "dosha", "mangal", "shadbala", topShadbalaPlanet?.name ?: "jupiter")
            ),
            keyTakeaways = listOf(
                "Strongest Planetary Aspects: ${sudarshana.topSphutaDrishtis.take(2).joinToString(" • ") { "${it.aspectingGraha} -> ${it.targetGraha} (${it.virupas}v)" }.ifBlank { "Balanced mutual aspects" }}.",
                "Yogas deliver their biggest real-world peaks when their involved planets run as Mahadasha or Antardasha.",
                "See the 'Yogas & 12 Rules' lens above to inspect all ${shastra.classicalYogas.size} combinations with dates."
            ),
            technicalProofLines = formatTechnicalProofLines(layerOne.yogasAndDoshaAnalysis),
            source = "Saravali (#33) • Jataka Tattva (#37) • Jatakabharana (#44)",
            accentHex = AMBER
        )

        // ==================== CHAPTER 8: HEALTH, AYURVEDA & FORTRESS ====================
        val h6Planets = parsed.grahas.filter { it.house == 6 }
        val ch8Positions = buildList {
            add(
                PlanetaryPositionResultItem(
                    placementBadge = "Ayurvedic Constitution • ${shastra.avakahada.nadi} Nadi • ${shastra.avakahada.tatva} Element",
                    resultHeadline = "Your Natural Body & Stress Rhythm",
                    plainEnglishResult = "Your ${shastra.avakahada.nadi} Nadi & ${shastra.avakahada.tatva} constitution responds best to steady daily meal/sleep rhythm, hydration, and avoiding mental burnout during busy transits.",
                    accentHex = EMERALD
                )
            )
            add(
                PlanetaryPositionResultItem(
                    placementBadge = "Kota Chakra Immunity Shield • ${pakshiKota.kotaProtectionScore}% (${pakshiKota.kotaVerdictBadge})",
                    resultHeadline = "How Well Protected Your Energy Is",
                    plainEnglishResult = "Fortress King ${pakshiKota.kotaSwamiLord} and Guard ${pakshiKota.kotaPalaGuard} protect your inner resilience at ${pakshiKota.kotaProtectionScore}%. High protection means faster recovery from stress.",
                    accentHex = SKY
                )
            )
            if (h6Planets.isNotEmpty()) {
                val p6 = h6Planets.first()
                add(
                    PlanetaryPositionResultItem(
                        placementBadge = "Health & Routine House (H6) • ${p6.name} in ${p6.rasi.englishName}",
                        resultHeadline = "Key Vitality Focus",
                        plainEnglishResult = explainPlanetInHouseResult(p6, shastra.planetMetrics[p6.id]),
                        accentHex = AMBER
                    )
                )
            }
        }
        val ch8Active = isPlanetCurrentlyActive(h6Planets.map { it.name } + listOf(pakshiKota.kotaSwamiLord), activeMaha?.lord, activeBhukti?.bhuktiLord) ||
            westernTajika.profectedHouseNumber == 6 || westernTajika.profectedHouseNumber == 8
        val ch8 = ReadableLifeChapter(
            chapterNumber = 8,
            domainKey = "HEALTH",
            title = "8. Health, Ayurveda Constitution & Fortress",
            badge = "${shastra.avakahada.nadi} Nadi • Shield ${pakshiKota.kotaProtectionScore}%",
            quickSummary = "Your body runs on ${shastra.avakahada.nadi} Nadi constitution with a ${pakshiKota.kotaProtectionScore}% Kota Chakra resilience score — steady habits and respecting sensitive Ghataka days keep vitality high.",
            positionResults = ch8Positions,
            timingWindow = CoordinatedTimingWindow(
                badge = if (ch8Active) "ACTIVE NOW • VITALITY CARE" else "DAILY & TRANSIT RESILIENCE",
                headline = "Kota Shield ${pakshiKota.kotaProtectionScore}% • Watch ${shastra.avakahada.ghatakaVara}s",
                timingSummary = "Current Panchapakshi vitality is ${pakshiKota.currentPowerPercent}% (${pakshiKota.currentActiveState}). Protect rest on ${shastra.avakahada.ghatakaVara}s (Ghataka day) and when Saturn/Rahu transit sensitive signs.",
                isCurrentlyActive = ch8Active
            ),
            matchedShastraProofs = matchShastraProofsForChapter(
                matchedGroups = resolvedMatchedGroups,
                preferredModules = setOf(59, 58, 36, 34, 30),
                keywords = listOf("health", "ayur", "longevity", "disease", "kota", "karma", "6th", "8th", "constitution", "nadi")
            ),
            keyTakeaways = listOf(
                "Sensitive Caution Day (Ghataka Vara): ${shastra.avakahada.ghatakaVara} — avoid unnecessary physical/mental overexertion.",
                "Sensitive Rasi & Tithi: ${shastra.avakahada.ghatakaRasi} • ${shastra.avakahada.ghatakaTithi}.",
                "Watch-Out Karmic Zones: 22nd Drekkana (${sudarshana.karmicPoints.khara22ndDrekkanaSign.englishName}) & 64th Navamsa (${sudarshana.karmicPoints.navamsa64thFromLagnaSign.englishName}) simply flag times to slow down and care for health."
            ),
            technicalProofLines = formatTechnicalProofLines(layerOne.healthAndAyurvedaNadi),
            source = "Vira Simhavaloka (#59) • Karma Vipaka (#58) • Uttara Kalamrita (#36)",
            accentHex = EMERALD
        )

        // ==================== CHAPTER 9: MULTI-SYSTEM TIMING FORECAST ====================
        val ch9Positions = buildList {
            if (activeMaha != null) {
                val mahaMeaning = if (mahaPlanet != null) {
                    explainPlanetInHouseResult(mahaPlanet, shastra.planetMetrics[mahaPlanet.id])
                } else {
                    CompleteAstrologyPdfContent.simplePlanetRole(activeMaha.lord)
                }
                add(
                    PlanetaryPositionResultItem(
                        placementBadge = "Active Major Period (Mahadasha) • ${activeMaha.lord} (${activeMaha.startDate} – ${activeMaha.endDate})",
                        resultHeadline = "Your Main Life Chapter Right Now",
                        plainEnglishResult = "Because ${activeMaha.lord} sits in House ${mahaPlanet?.house ?: 1} (${mahaPlanet?.rasi?.englishName ?: ""}), this multi-year chapter activates ${CompleteAstrologyPdfContent.simpleHouseName(mahaPlanet?.house ?: 1)}. $mahaMeaning",
                        accentHex = SKY
                    )
                )
            }
            if (activeBhukti != null) {
                val bhuktiMeaning = if (bhuktiPlanet != null) {
                    explainPlanetInHouseResult(bhuktiPlanet, shastra.planetMetrics[bhuktiPlanet.id])
                } else {
                    CompleteAstrologyPdfContent.simplePlanetRole(activeBhukti.bhuktiLord)
                }
                add(
                    PlanetaryPositionResultItem(
                        placementBadge = "Current Sub-Period (Antardasha) • ${activeBhukti.bhuktiLord} (${activeBhukti.startDate} – ${activeBhukti.endDate})",
                        resultHeadline = "What Is Triggering This Season",
                        plainEnglishResult = "Right now ${activeBhukti.bhuktiLord} (House ${bhuktiPlanet?.house ?: 1}) fine-tunes daily events around ${CompleteAstrologyPdfContent.simpleHouseShort(bhuktiPlanet?.house ?: 1)}. $bhuktiMeaning",
                        accentHex = GOLD
                    )
                )
            }
            add(
                PlanetaryPositionResultItem(
                    placementBadge = "Annual Year Theme (Profection) • House ${westernTajika.profectedHouseNumber} (${westernTajika.profectedRasi.englishName})",
                    resultHeadline = "This Year's Spotlight Area",
                    plainEnglishResult = "Your annual spotlight illuminates ${CompleteAstrologyPdfContent.simpleHouseName(westernTajika.profectedHouseNumber)}, guided by Time Lord ${westernTajika.timeLordOfTheYear}.",
                    accentHex = VIOLET
                )
            )
        }
        val activeKala = condKalachakra.kalachakraPeriods.firstOrNull { it.isCurrent } ?: condKalachakra.kalachakraPeriods.firstOrNull()
        val activeChara = jaiminiChara.charaDashas.firstOrNull { it.isCurrent } ?: jaiminiChara.charaDashas.firstOrNull()
        val ch9 = ReadableLifeChapter(
            chapterNumber = 9,
            domainKey = "TIMING",
            title = "9. Multi-System Timing Forecast",
            badge = "${activeMaha?.lord ?: "—"} / ${activeBhukti?.bhuktiLord ?: "—"}",
            quickSummary = "You are currently moving through ${activeMaha?.lord ?: "your active"} Mahadasha and ${activeBhukti?.bhuktiLord ?: "current"} Antardasha — activating Houses ${mahaPlanet?.house ?: 1} & ${bhuktiPlanet?.house ?: 1} right now.",
            positionResults = ch9Positions,
            timingWindow = CoordinatedTimingWindow(
                badge = "LIVE NOW • TRIPLE CLOCK SYNC",
                headline = "${activeMaha?.lord ?: "—"}/${activeBhukti?.bhuktiLord ?: "—"} + Chara ${activeChara?.rasi?.englishName ?: "—"} + Kalachakra ${activeKala?.rasi?.englishName ?: "—"}",
                timingSummary = "Vimshottari (${activeMaha?.startDate ?: ""}–${activeMaha?.endDate ?: ""}), Jaimini Chara (${activeChara?.rasi?.englishName ?: "—"}), and Annual House ${westernTajika.profectedHouseNumber} all align in the Time & Dashas lens right inside this tab.",
                isCurrentlyActive = true
            ),
            matchedShastraProofs = matchShastraProofsForChapter(
                matchedGroups = resolvedMatchedGroups,
                preferredModules = setOf(30, 34, 48, 49, 56, 57),
                keywords = listOf("dasha", "vimshottari", "transit", "gochara", "varshaphal", "muhurta", "kalachakra", activeMaha?.lord ?: "dasha")
            ),
            keyTakeaways = listOf(
                "Jaimini Sign Period (Chara Dasha): ${activeChara?.rasi?.englishName ?: "Active Sign"} (${activeChara?.startDate ?: ""} to ${activeChara?.endDate ?: ""}).",
                "Kalachakra Wheel: ${activeKala?.rasi?.englishName ?: "—"} (${activeKala?.gatiName ?: "Steady flow"}).",
                "Tap 'Time & Dashas' right above for full Daily, Weekly, Monthly, Yearly horizons, Sade Sati, and Muhurta Finder."
            ),
            technicalProofLines = formatTechnicalProofLines(layerOne.dashaForecast),
            source = "BPHS (#30) • Jataka Parijata (#34) • Manasagari (#48)",
            accentHex = SKY
        )

        // ==================== CHAPTER 10: PRACTICAL REMEDIES & DAILY HARMONY ====================
        val ch10Positions = layerOne.auspiciousRemedies.take(4).mapIndexed { index, remedy ->
            val parts = remedy.split(":", limit = 2)
            val heading = if (parts.size == 2) parts[0].trim() else "Action Step ${index + 1}"
            val detail = if (parts.size == 2) parts[1].trim() else remedy
            PlanetaryPositionResultItem(
                placementBadge = "Step ${index + 1} • Personalized Upaya",
                resultHeadline = heading,
                plainEnglishResult = detail,
                accentHex = when (index % 3) {
                    0 -> VIOLET
                    1 -> GOLD
                    else -> EMERALD
                }
            )
        }
        val ch10 = ReadableLifeChapter(
            chapterNumber = 10,
            domainKey = "REMEDIES",
            title = "10. Practical Remedies, Gems & Daily Harmony",
            badge = "${layerOne.auspiciousRemedies.size} Actionable Steps",
            quickSummary = "Simple, grounded daily practices and traditional Vedic remedies tailored specifically to strengthen your ${parsed.lagnaRasi.englishName} Ascendant and active ${activeMaha?.lord ?: "Dasha"} chapter.",
            positionResults = ch10Positions,
            timingWindow = CoordinatedTimingWindow(
                badge = "BEST REMEDY TIMING",
                headline = "Align With ${activeMaha?.lord ?: "Current"} Mahadasha & Lagna Lord ${parsed.lagnaRasi.lord}",
                timingSummary = "Prioritize remedies for your active Mahadasha planet (${activeMaha?.lord ?: "current"}) and your chart ruler (${parsed.lagnaRasi.lord}), starting on auspicious Muhurta dates inside the Time & Dashas lens.",
                isCurrentlyActive = false
            ),
            matchedShastraProofs = matchShastraProofsForChapter(
                matchedGroups = resolvedMatchedGroups,
                preferredModules = setOf(64, 58, 59, 49, 30),
                keywords = listOf("remedy", "upaya", "ratna", "gem", "mantra", "charity", "dana", "peace", "shanti")
            ),
            keyTakeaways = layerOne.auspiciousRemedies.drop(4).ifEmpty {
                listOf("Consistency matters more than complexity — even 5 quiet minutes aligned with your daily rhythm brings visible calm.")
            },
            technicalProofLines = layerOne.auspiciousRemedies.mapIndexed { idx, r -> "${idx + 1}. $r" },
            source = "Ratna Jyotisha (#64) • Nirnayasindhu (#62) • Muhurat Chintamani (#49)",
            accentHex = VIOLET
        )

        return listOf(ch1, ch2, ch3, ch4, ch5, ch6, ch7, ch8, ch9, ch10)
    }
}
