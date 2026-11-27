package com.example.util

import android.content.Context
import android.content.Intent
import android.graphics.Color
import android.graphics.Paint
import android.graphics.RectF
import android.graphics.Typeface
import android.graphics.pdf.PdfDocument
import android.widget.Toast
import androidx.core.content.FileProvider
import com.example.data.model.DeepGlobalShastraEngine
import com.example.data.model.DeterministicLayerOneSynthesizer
import com.example.data.model.GlobalAstrologySuiteEngine
import com.example.data.model.ParsedHoroscope
import com.example.data.model.PredictiveHorizonPart
import com.example.data.model.ShastraRuleAndPredictionEngine
import com.example.data.model.SpecialistPhaseOneEngine
import com.example.data.model.SpecialistPhaseThreeEngine
import com.example.data.model.SpecialistPhaseTwoEngine
import com.example.data.model.TemporalPredictiveAstrologyEngine
import com.example.data.model.TerminologyMode
import com.example.data.model.VedicShastraEngine
import java.io.File
import java.io.FileOutputStream
import java.time.LocalDate
import java.util.Locale

/**
 * Generates a creative, auto-paginating, plain-English **Complete Astrology Guide PDF**
 * covering EVERY interpretation rule, planetary calculation, life chapter, yoga/dosha
 * with activation timing, Dasha/transit timeline, specialist system, and ALL chart-matched
 * Classical Shastra sources & verses (#30–#64) without cutting off or omitting information.
 */
object CompleteAstrologyGuidePdfExporter {

    fun exportAndShareCompleteGuidePdf(
        context: Context,
        nativeName: String,
        parsed: ParsedHoroscope,
        aiSummary: String? = null
    ) {
        runCatching {
            val pdfFile = generateCompleteGuidePdfFile(context, nativeName, parsed, aiSummary)
            val authority = "${context.packageName}.fileprovider"
            val uri = FileProvider.getUriForFile(context, authority, pdfFile)

            val displayName = nativeName.ifBlank { parsed.request.place.ifBlank { "My Birth Chart" } }
            val shareIntent = Intent(Intent.ACTION_SEND).apply {
                type = "application/pdf"
                putExtra(Intent.EXTRA_STREAM, uri)
                putExtra(
                    Intent.EXTRA_SUBJECT,
                    "Complete Astrology Guide (Rules, Meanings & Shastra Sources) - $displayName"
                )
                putExtra(
                    Intent.EXTRA_TEXT,
                    "Attached is your Complete Creative Astrology Guide PDF for $displayName (${parsed.request.date} ${parsed.request.time}, ${parsed.request.place}). Includes plain-English interpretation rules, D-1 & D-9 charts, Purushartha & SAV graphs, all 9 planets, full 11-part life chapters, Laghu Parashari rulebook, active yogas & timings, Dasha/transit forecasts, specialist systems, and every chart-matched Classical Shastra source (#30–#64)."
                )
                addFlags(Intent.FLAG_GRANT_READ_URI_PERMISSION)
            }
            context.startActivity(
                Intent.createChooser(shareIntent, "Share Complete Astrology Guide PDF")
            )
        }.onFailure { err ->
            Toast.makeText(
                context,
                "Complete Guide PDF export failed: ${err.localizedMessage ?: "Unknown error"}",
                Toast.LENGTH_LONG
            ).show()
        }
    }

    fun generateCompleteGuidePdfFile(
        context: Context,
        nativeName: String,
        parsed: ParsedHoroscope,
        aiSummary: String? = null
    ): File {
        val displayName = nativeName.ifBlank { parsed.request.place.ifBlank { "My Birth Chart" } }
        val safeName = displayName.replace(Regex("[^A-Za-z0-9_\\-]"), "_").take(28)
        val reportsDir = File(context.cacheDir, "reports").apply { mkdirs() }
        val outFile = File(reportsDir, "Complete_Astrology_Guide_${safeName}_${parsed.request.date}.pdf")

        val document = PdfDocument()
        try {
            renderCompleteGuideToSink(
                sink = AndroidPdfDocumentSink(document),
                nativeName = displayName,
                parsed = parsed,
                aiSummary = aiSummary
            )
            FileOutputStream(outFile).use { fos ->
                document.writeTo(fos)
            }
        } finally {
            document.close()
        }

        return outFile
    }

    internal fun renderCompleteGuideToSink(
        sink: PdfPageSink,
        nativeName: String,
        parsed: ParsedHoroscope,
        aiSummary: String? = null
    ): Int {
        val displayName = nativeName.ifBlank { parsed.request.place.ifBlank { "My Birth Chart" } }

        // Compute every single backend engine deterministically
        val shastra = VedicShastraEngine.analyzeHoroscope(parsed)
        val lpRule = ShastraRuleAndPredictionEngine.computeLaghuParashariRules(parsed.lagnaRasi)
        val layerOne = DeterministicLayerOneSynthesizer.buildLayerOneSynthesis(parsed, displayName, TerminologyMode.BILINGUAL)
        val kpCusps = GlobalAstrologySuiteEngine.computeKpCuspalMatrix(parsed)
        val gochara = GlobalAstrologySuiteEngine.computeLiveGochara(parsed)
        val varshaphal = GlobalAstrologySuiteEngine.computeVarshaphal(parsed, LocalDate.now().year)
        val temporalSuite = TemporalPredictiveAstrologyEngine.computeFullSuite(parsed)
        val jaiminiChara = DeepGlobalShastraEngine.computeJaiminiCharaDashaAndArgala(parsed)
        val btr = SpecialistPhaseOneEngine.computeBtrAnalysis(parsed, 0)
        val sudarshana = SpecialistPhaseOneEngine.computeSudarshanaAndDrishti(parsed)
        val sbcKakshya = SpecialistPhaseTwoEngine.computeSarvatobhadraAndKakshya(parsed)
        val condKalachakra = SpecialistPhaseTwoEngine.computeConditionalAndKalachakraDashas(parsed)
        val westernTajika = SpecialistPhaseTwoEngine.computeGlobalWesternHellenisticTajika(parsed)
        val bnn = SpecialistPhaseThreeEngine.computeBhriguNandiNadi(parsed)
        val pakshiKota = SpecialistPhaseThreeEngine.computePanchapakshiAndKotaChakra(parsed)
        val midpointsStars = SpecialistPhaseThreeEngine.computeHarmonicMidpointsAndFixedStars(parsed)
        val matchedShastraGroups = CompleteAstrologyPdfContent.collectChartMatchedShastraGroups(parsed)
        val totalMatchedVerses = matchedShastraGroups.sumOf { it.verses.size }

        val activeMaha = parsed.dashas.firstOrNull { it.isCurrent } ?: parsed.dashas.firstOrNull()
        val antardashas = activeMaha?.let { VedicShastraEngine.computeAntardashas(it) }.orEmpty()
        val activeBhukti = antardashas.firstOrNull { it.isCurrent } ?: antardashas.firstOrNull()
        val pratyantars = activeBhukti?.let { GlobalAstrologySuiteEngine.computePratyantardashas(it) }.orEmpty()
        val activePd = pratyantars.firstOrNull { it.isCurrent } ?: pratyantars.firstOrNull()
        val ak = shastra.jaiminiPoints.charaKarakas.firstOrNull { it.code == "AK" }

        val writer = EditorialPdfWriter(
            sink = sink,
            nativeName = displayName,
            subtitleStamp = "${parsed.request.place} • ${parsed.request.date} ${parsed.request.time} • ${parsed.lagnaRasi.englishName} Lagna • $totalMatchedVerses Matched Shastra Verses"
        )
            // ==================== PAGE 1: ILLUSTRATED COVER & QUICK-START GUIDE ====================
            drawCoverPage(
                writer = writer,
                displayName = displayName,
                parsed = parsed,
                akName = ak?.grahaName ?: "Sun",
                activeMahaLabel = "${activeMaha?.lord ?: "—"} / ${activeBhukti?.bhuktiLord ?: "—"}",
                matchedGranthaCount = matchedShastraGroups.size,
                totalMatchedVerses = totalMatchedVerses,
                yogaCount = shastra.classicalYogas.size
            )

            // ==================== PAGE 2: VISUAL BLUEPRINT — D-1 & D-9 CHARTS + PURUSHARTHA + SAV ====================
            writer.startNewPage(isCover = false)
            writer.drawChapterBanner(
                chapterTag = "Visual Blueprint",
                title = "Your Birth Charts & Life-Energy Maps",
                simpleSubtitle = "Your side-by-side Birth Chart (D-1), Soul & Marriage Chart (D-9), 4-Pillar Life Balance, and 12-House Strength Bar Graph."
            )

            // Side-by-side North Indian D-1 & D-9 Charts
            val chartSize = 242f
            val chartTop = writer.cursorY
            writer.drawNorthIndianChart(
                left = EditorialPdfWriter.MARGIN,
                top = chartTop,
                boxSize = chartSize,
                title = "D-1 Rasi (Main Birth Chart)",
                subtitle = "${parsed.lagnaRasi.englishName} (${parsed.lagnaRasi.sanskritName}) • ${parsed.lagnaDegreeFormatted}",
                lagnaRasi = parsed.lagnaRasi,
                houseMap = parsed.rasiHouseMap
            )
            writer.drawNorthIndianChart(
                left = EditorialPdfWriter.PAGE_WIDTH - EditorialPdfWriter.MARGIN - chartSize,
                top = chartTop,
                boxSize = chartSize,
                title = "D-9 Navamsa (Soul & Marriage Chart)",
                subtitle = "${parsed.navamsaLagnaRasi.englishName} (${parsed.navamsaLagnaRasi.sanskritName}) • Deep Planet Strength",
                lagnaRasi = parsed.navamsaLagnaRasi,
                houseMap = parsed.navamsaHouseMap
            )
            writer.advanceY(chartSize + 36f)

            // Simple Chart Legend Strip
            writer.drawInfoCard(
                title = "Quick Key to Reading Your Charts Above",
                bodyParagraphs = listOf(
                    "Each diamond/triangle is one of the 12 Life Houses starting from Top-Center (House 1 = Self & Path) moving counter-clockwise. The green number is the Zodiac Sign (1=Aries ... 12=Pisces), and 'As' marks your Rising Sign (Lagna). Planet codes: Su=Sun, Mo=Moon, Ma=Mars, Me=Mercury, Ju=Jupiter, Ve=Venus, Sa=Saturn, Ra=Rahu, Ke=Ketu, and 'R' = Retrograde (deep inward focus).",
                    "Birth Panchanga Snapshot: Tithi ${parsed.panchanga.tithi} • Birth Star (Nakshatra) ${parsed.panchanga.nakshatra} • Weekday ${parsed.panchanga.vara} • Yoga ${parsed.panchanga.yoga} • Karana ${parsed.panchanga.karana} • Ayanamsa ${parsed.panchanga.ayanamsa}."
                ),
                accentColor = EditorialPdfWriter.COLOR_GOLD,
                bgColor = EditorialPdfWriter.COLOR_CARD_BG
            )

            // 4-Pillar Purushartha Visual Bar Card
            writer.drawPurusharthaVisualCard(
                dharma = shastra.ashtakavarga.dharmaTotal,
                artha = shastra.ashtakavarga.arthaTotal,
                kama = shastra.ashtakavarga.kamaTotal,
                moksha = shastra.ashtakavarga.mokshaTotal,
                totalBindus = shastra.ashtakavarga.totalBindus
            )

            // 12-House SAV Bar Chart
            writer.drawSavTwelveHouseChart(
                houseBindus = shastra.ashtakavarga.houseBindus.map { it.houseNumber to it.bindus }
            )

            // ==================== CHAPTER 1: EVERY INTERPRETATION RULE EXPLAINED SIMPLY ====================
            writer.drawChapterBanner(
                chapterTag = "Chapter 1 • Plain-English Rulebook",
                title = "All 12 Astrological Interpretation Rules Explained Simply",
                simpleSubtitle = "Before reading your results, here is how every calculation and classical rule works in simple, everyday language — with exact sources."
            )
            val rules = CompleteAstrologyPdfContent.buildMasterInterpretationRules(parsed, shastra, lpRule)
            rules.forEach { rule ->
                writer.drawInfoCard(
                    title = "Rule ${rule.ruleNumber}: ${rule.title}",
                    badge = "SIMPLE RULE",
                    highlightLine = "In Your Chart: ${rule.howItAppliesToYou}",
                    bodyParagraphs = listOf(rule.simpleExplanation),
                    sourceLine = "Classical Source: ${rule.sourceCitation}",
                    accentColor = EditorialPdfWriter.COLOR_INDIGO,
                    bgColor = EditorialPdfWriter.COLOR_CARD_WHITE
                )
            }

            // ==================== CHAPTER 2: YOUR 9 PLANETS — STRENGTH & SIMPLE MEANING ====================
            writer.drawChapterBanner(
                chapterTag = "Chapter 2 • Your 9 Planetary Guides",
                title = "Every Planet in Your Birth Chart (Strengths & Simple Meaning)",
                simpleSubtitle = "Each planet acts like a department of your life. Below are all 9 planets with their exact house, sign, star, Shadbala strength bar, and plain-English takeaway."
            )
            parsed.grahas.forEach { g ->
                val m = shastra.planetMetrics[g.id]
                val pct = m?.shadbalaPercent ?: 100
                val rupas = String.format(Locale.US, "%.2f", m?.shadbalaRupas ?: 6.0)
                val flags = buildList {
                    if (g.isRetrograde && g.id !in setOf("rahu", "ketu")) add("Retrograde (inward mastery)")
                    if (m?.isVargottama == true) add("Vargottama (extra rooted)")
                    if (m?.isPushkaraNavamsa == true) add("Pushkara Navamsa (blessed degree)")
                    if (m?.hasDigbala == true) add("Digbala (directional strength)")
                }
                val natureText = m?.functionalNature ?: "Balanced"
                val ruledText = m?.ruledHouses?.takeIf { it.isNotBlank() }?.let { "Rules $it" } ?: "Karmic Axis"
                val avasthaText = m?.baladiAvastha ?: "Yuva"
                val kpText = "Star Lord: ${g.nakshatraLord} • KP Sub-Lord: ${m?.kpSubLord ?: "—"}"
                val houseSimple = CompleteAstrologyPdfContent.simpleHouseName(g.house)
                val signSimple = CompleteAstrologyPdfContent.simpleSignStyle(g.rasi)
                val strengthSimple = CompleteAstrologyPdfContent.explainShadbalaScore(pct)

                writer.drawPlanetStrengthCard(
                    planetName = "${g.name} (${g.sanskritName})",
                    simpleRole = CompleteAstrologyPdfContent.simplePlanetRole(g.id),
                    placementLine = "Sign: ${g.rasi.englishName} (${g.formattedDegree}) • $houseSimple • D-9: ${g.navamsaRasi.englishName}",
                    badges = "Nakshatra: ${g.nakshatra} (Pada ${g.pada}) • $kpText • Role: $natureText ($ruledText) • Readiness: $avasthaText" +
                        if (flags.isNotEmpty()) " • Special: ${flags.joinToString(", ")}" else "",
                    detailLine = "Plain-English Meaning: ${g.name} operates through $signSimple and focuses its energy into your ${CompleteAstrologyPdfContent.simpleHouseShort(g.house).lowercase()}. Strength verdict: $strengthSimple.",
                    shadbalaPercent = pct,
                    shadbalaRupas = rupas
                )
            }

            // ==================== CHAPTER 3: COMPLETE 11-PART LIFE INTERPRETATION (+ FULL AI READING) ====================
            writer.drawChapterBanner(
                chapterTag = "Chapter 3 • Your Complete Life Story",
                title = "All 11 Life Chapters (Complete Unabridged Reading)",
                simpleSubtitle = "Every single area of your life — personality, emotions, purpose, career, wealth, love, yogas, health, timeline, and practical remedies — printed in full with zero omissions."
            )
            val lifeChapters = listOf(
                Triple("1. Personality, Rising Sign & Public Presence", layerOne.personalityAndLagna, "Sources: BPHS (#30) • Laghu Parashari (#41) • Jaimini (#40) • BTR & Hellenistic Sect"),
                Triple("2. Mind, Emotions, Birth Star & Bio-Rhythm", layerOne.moonAndNakshatra, "Sources: Hora Sara (#38) • Muhurat Chintamani (#49) • Panchapakshi • 90° Midpoints"),
                Triple("3. Soul Purpose, Atmakaraka, Bhrigu Bindu & Fixed Stars", layerOne.soulPurposeAndKarakamsa, "Sources: Jaimini Sutras (#40) • Bhrigu Sutram (#47) • Brihat Samhita (#31) • Yuga Purana (#61)"),
                Triple("4. Career, Calling, Reputation & Karma Path", layerOne.careerAndDharma, "Sources: Phaladeepika (#32) • Sarvartha Chintamani (#35) • KP 10th Cusp • BNN Saturn"),
                Triple("5. Wealth, Savings, Indu Lagna & Abundance Flow", layerOne.wealthAndInduLagna, "Sources: Uttara Kalamrita (#36) • Jaimini (#40) • Tajika Punya Saham (#56–#57) • KP 2nd/11th"),
                Triple("6. Marriage, Love, Partner & Relationship Harmony", layerOne.marriageAndUpapada, "Sources: Vivaha Vrindavana (#52) • Jaimini Upapada (#40) • BPHS (#30) • KP 7th Cusp"),
                Triple("7. Special Blessings (Yogas), Planetary Aspects & Strength", layerOne.yogasAndDoshaAnalysis, "Sources: Saravali (#33) • Jataka Tattva (#37) • Jatakabharana (#44) • Tajika 16-Yogas"),
                Triple("8. Health, Vitality, Ayurveda Constitution & Fortress", layerOne.healthAndAyurvedaNadi, "Sources: Vira Simhavaloka (#59) • Karma Vipaka (#58) • Uttara Kalamrita Kota Chakra (#36)"),
                Triple("9. Multi-System Timing Forecast (Dashas & Transits)", layerOne.dashaForecast, "Sources: BPHS (#30) • Jataka Parijata (#34) • Manasagari (#48) • Phaladeepika (#32)"),
                Triple(
                    "10. Practical Remedies, Daily Harmony & Gemstone Rules",
                    layerOne.auspiciousRemedies.mapIndexed { i, r -> "${i + 1}. $r" }.joinToString("\n"),
                    "Sources: Ratna Jyotisha (#64) • Nirnayasindhu (#62) • Muhurat Chintamani (#49) • Vira Simhavaloka (#59)"
                )
            )
            lifeChapters.forEach { (title, content, src) ->
                writer.drawInfoCard(
                    title = title,
                    bodyParagraphs = listOf(content),
                    sourceLine = src,
                    accentColor = EditorialPdfWriter.COLOR_NAVY_SOFT,
                    bgColor = EditorialPdfWriter.COLOR_CARD_WHITE
                )
            }

            if (!aiSummary.isNullOrBlank()) {
                writer.drawInfoCard(
                    title = "11. Personalized AI Jyotish Consultation Summary",
                    badge = "FULL READING",
                    bodyParagraphs = listOf(aiSummary.trim()),
                    sourceLine = "Synthesized directly from your active birth chart and all 35 Canonical Shastra rules.",
                    accentColor = EditorialPdfWriter.COLOR_EMERALD,
                    bgColor = EditorialPdfWriter.COLOR_EMERALD_BG
                )
            }

            // ==================== CHAPTER 4: LAGHU PARASHARI RULEBOOK & ALL ACTIVE YOGAS / DOSHAS ====================
            writer.drawChapterBanner(
                chapterTag = "Chapter 4 • Personal Planet Rulebook & Yogas",
                title = "Your Laghu Parashari Planet Rules & Every Active Yoga / Dosha",
                simpleSubtitle = "Know which planets act as your strongest helpers, which require patience, and every active Yoga/Dosha in your chart with exact timing."
            )
            writer.drawInfoCard(
                title = "Laghu Parashari Functional Lordship Table for ${parsed.lagnaRasi.englishName} (${parsed.lagnaRasi.sanskritName}) Lagna",
                badge = "42-SHLOKA RULE",
                highlightLine = "Supreme Superstar (Yogakaraka): ${lpRule.yogakarakaPlanet}",
                bodyParagraphs = listOf(
                    "Your Helpful Planets (Functional Benefics): ${lpRule.functionalBenefics.joinToString(", ")}.",
                    "Planets Requiring Extra Effort/Care (Functional Malefics): ${lpRule.functionalMalefics.joinToString(", ")}.",
                    "Lucky Trine Rulers (1st, 5th, 9th Houses): ${lpRule.trines159Lords}. Pillar Rulers (1st, 4th, 7th, 10th): ${lpRule.kendras14710Lords}.",
                    "Kendradhipatya Note: ${lpRule.kendradhipatyaDoshaLords} • Maraka Rulers (2nd & 7th Life-Shift Houses): ${lpRule.marakaLords2And7} • Badhaka (Obstacle-Clearing Point): ${lpRule.badhakaSignAndLord}.",
                    "Classical Rule Verdict: ${lpRule.canonicalRuleSummary}"
                ),
                sourceLine = "Sources: Laghu Parashari / Ududaya Pradeep (#41) • Prasna Marga (#53)",
                accentColor = EditorialPdfWriter.COLOR_GOLD,
                bgColor = EditorialPdfWriter.COLOR_CARD_BG
            )

            writer.drawSubHeader("Every Active Classical Yoga & Dosha in Your Chart", "${shastra.classicalYogas.size} Active")
            if (shastra.classicalYogas.isEmpty()) {
                writer.drawInfoCard(
                    title = "Balanced Chart Without Extreme Dosha Triggers",
                    bodyParagraphs = listOf("Your planets work steadily through their individual house placements and strengths without extreme imbalance."),
                    accentColor = EditorialPdfWriter.COLOR_EMERALD
                )
            } else {
                shastra.classicalYogas.forEachIndexed { idx, yoga ->
                    val timing = CompleteAstrologyPdfContent.computeYogaActivationWindow(yoga.planetsInvolved, parsed)
                    writer.drawInfoCard(
                        title = "${idx + 1}. ${yoga.name} (${yoga.sanskritCategory})",
                        badge = if (yoga.isDosha) "WATCH-OUT • ${yoga.strengthLabel}" else "BLESSING • ${yoga.strengthLabel}",
                        highlightLine = "When It Activates: $timing",
                        bodyParagraphs = listOf(
                            "Planets Involved: ${yoga.planetsInvolved}",
                            "What This Means Simply: ${yoga.effectSummary}"
                        ),
                        sourceLine = "Sources: BPHS (#30) • Phaladeepika (#32) • Saravali (#33) • Jataka Tattva (#37)",
                        accentColor = if (yoga.isDosha) EditorialPdfWriter.COLOR_AMBER else EditorialPdfWriter.COLOR_EMERALD,
                        bgColor = if (yoga.isDosha) EditorialPdfWriter.COLOR_AMBER_BG else EditorialPdfWriter.COLOR_EMERALD_BG
                    )
                }
            }

            // ==================== CHAPTER 5: COMPLETE LIFE TIMELINE, TRANSITS & 4 HORIZONS ====================
            writer.drawChapterBanner(
                chapterTag = "Chapter 5 • Your Timing & Forecasts",
                title = "120-Year Life Chapters, Live Sky Transits & Past/Present/Future",
                simpleSubtitle = "All 9 Vimshottari Mahadashas, your active 9 Antardashas, all 9 live planetary transits, Sade Sati, Yearly Varshaphal, and Daily/Weekly/Monthly/Yearly horizons."
            )

            // Full 9 Mahadashas
            val mahaLines = parsed.dashas.mapIndexed { idx, md ->
                val marker = if (md.isCurrent) "★ ACTIVE NOW" else "Chapter ${idx + 1}"
                val role = CompleteAstrologyPdfContent.simplePlanetRole(md.lord)
                "$marker — ${md.lord} Mahadasha (${md.startDate} to ${md.endDate}): Focuses on $role."
            }
            writer.drawInfoCard(
                title = "Complete 120-Year Vimshottari Mahadasha Timeline",
                badge = "CURRENT: ${activeMaha?.lord ?: "—"}",
                highlightLine = "Right Now: ${activeMaha?.lord ?: "—"} Mahadasha -> ${activeBhukti?.bhuktiLord ?: "—"} Antardasha -> ${activePd?.pratyantarLord ?: "—"} Pratyantardasha",
                bodyParagraphs = mahaLines,
                sourceLine = "Sources: Brihat Parashara Hora Shastra (#30, Ch. 46) • Manasagari (#48)",
                accentColor = EditorialPdfWriter.COLOR_INDIGO,
                bgColor = EditorialPdfWriter.COLOR_CARD_WHITE
            )

            // All 9 Antardashas inside active Mahadasha
            if (antardashas.isNotEmpty()) {
                val antarLines = antardashas.map { ad ->
                    val tag = if (ad.isCurrent) "★ CURRENT SUB-CHAPTER" else "•"
                    "$tag ${activeMaha?.lord}/${ad.bhuktiLord} Antardasha: ${ad.startDate} to ${ad.endDate} (Theme: ${CompleteAstrologyPdfContent.simplePlanetRole(ad.bhuktiLord)})"
                }
                writer.drawInfoCard(
                    title = "All 9 Sub-Chapters (Antardashas) Inside Your Current ${activeMaha?.lord ?: ""} Mahadasha",
                    badge = "9 SUB-PERIODS",
                    bodyParagraphs = antarLines,
                    sourceLine = "Source: BPHS (#30) Proportional Vimshottari Sub-Period Formula",
                    accentColor = EditorialPdfWriter.COLOR_GOLD,
                    bgColor = EditorialPdfWriter.COLOR_CARD_BG
                )
            }

            // Live Gochara Transits, Sade Sati & Varshaphal
            val gocharaLines = buildList {
                add("Sade Sati & Saturn Cycle: ${gochara.sadeSatiStatus} — ${gochara.sadeSatiPhaseDetail}")
                add("Jupiter Blessing Transit: ${gochara.jupiterTransitSummary}")
                gochara.planets.forEach { gp ->
                    val mood = if (gp.isBeneficFromMoon) "Supportive" else "Mindful/Growth"
                    val vedha = if (gp.isVedhaObstructed) " [Vedha pause by ${gp.vedhaByPlanet ?: "planet"}]" else ""
                    add("• ${gp.grahaName} in ${gp.transitRasi.englishName} (${gp.transitDegreeFormatted}, House ${gp.houseFromMoon} from Moon / House ${gp.houseFromLagna} from Lagna • ${gp.moorthiType} • ${gp.savBindusInSign} SAV • $mood$vedha): ${gp.effectNote}")
                }
            }
            writer.drawInfoCard(
                title = "Live Sky Transits (Gochara on ${gochara.referenceDate}) & Sade Sati Check",
                badge = "9 PLANETS LIVE",
                bodyParagraphs = gocharaLines,
                sourceLine = "Sources: Phaladeepika (#32, Ch. 26) • Brihat Samhita (#31) • Ashtakavarga Kakshya Rule",
                accentColor = EditorialPdfWriter.COLOR_EMERALD,
                bgColor = EditorialPdfWriter.COLOR_CARD_WHITE
            )

            writer.drawInfoCard(
                title = "Annual Solar Return — Tajika Varshaphal (${varshaphal.targetYear}, Age ${varshaphal.nativeAge})",
                badge = "YEARLY THEME",
                highlightLine = "Year Ascendant: ${varshaphal.varshaLagna.englishName} • Muntha (Year Focus): ${varshaphal.munthaRasi.englishName} (House ${varshaphal.munthaHouseFromNatalLagna}) • Year Ruler: ${varshaphal.varsheshwaraLord}",
                bodyParagraphs = listOf(
                    varshaphal.yearThemeSummary,
                    ShastraRuleAndPredictionEngine.computeTajikaNilakanthiAndHayanaratnaSummary(parsed)
                ),
                sourceLine = "Sources: Tajika Nilakanthi (#56) • Hayanaratna (#57)",
                accentColor = EditorialPdfWriter.COLOR_GOLD,
                bgColor = EditorialPdfWriter.COLOR_CARD_BG
            )

            // 4-Part Past • Current • Future Predictive Horizons (Daily, Weekly, Monthly, Yearly — FULL!)
            writer.drawSubHeader("4-Part Past • Present • Future Predictive Horizons", "Full Unabridged")
            PredictiveHorizonPart.entries.forEach { part ->
                val (pastWin, currWin, futWin) = temporalSuite.nodesForHorizon(part)
                writer.drawInfoCard(
                    title = "${part.shortTabTitle} Horizon — Present Score: ${currWin.overallHarmonyScore}% (${currWin.verdictBadge})",
                    badge = currWin.periodDateRangeLabel,
                    highlightLine = "Present Focus: ${currWin.headlineVerdict}",
                    bodyParagraphs = listOf(
                        "PAST (${pastWin.periodDateRangeLabel} • ${pastWin.overallHarmonyScore}%): ${pastWin.executiveSynthesis}",
                        "PRESENT (${currWin.periodDateRangeLabel} • ${currWin.overallHarmonyScore}%): ${currWin.executiveSynthesis} Action Tip: ${currWin.actionableRemedyAndDirective}",
                        "FUTURE (${futWin.periodDateRangeLabel} • ${futWin.overallHarmonyScore}%): ${futWin.executiveSynthesis}"
                    ),
                    sourceLine = "Sources: Vimshottari + Gochara + Panchapakshi + Varshaphal Multi-System Fusion",
                    accentColor = EditorialPdfWriter.COLOR_INDIGO,
                    bgColor = EditorialPdfWriter.COLOR_CARD_WHITE
                )
            }

            // ==================== CHAPTER 6: SPECIALIST ASTROLOGICAL SYSTEMS MADE SIMPLE ====================
            writer.drawChapterBanner(
                chapterTag = "Chapter 6 • Deep Specialist Systems",
                title = "KP Sub-Lords, Jaimini, BNN Nadi, BTR, Panchapakshi & Global Systems",
                simpleSubtitle = "All specialist engines decoded into simple takeaways so nothing computed in the backend is left out."
            )

            // 6.1 KP 12-House Cusps
            val kpLines = kpCusps.map { c ->
                val simpleH = CompleteAstrologyPdfContent.simpleHouseShort(c.houseNumber)
                "H${c.houseNumber} ($simpleH) • ${c.cuspRasi.englishName} ${c.cuspDegreeFormatted} | Sign: ${c.signLord}, Star: ${c.starLord}, Sub-Lord: ${c.subLord} -> Houses [${c.primarySignificators}] (${c.bhavaMatter})"
            }
            writer.drawInfoCard(
                title = "6.1 Krishnamurti Paddhati (KP) — All 12 House Sub-Lords & Significators",
                badge = "12 CUSPS",
                highlightLine = "Rule: The Sub-Lord of each house makes the final YES/NO promise based on the houses it signifies.",
                bodyParagraphs = kpLines,
                sourceLine = "Source: KP Stellar System (Placidus Cusps & Vimshottari Sub-Lord Table)",
                accentColor = EditorialPdfWriter.COLOR_INDIGO
            )

            // 6.2 Jaimini Sutras
            val jaiminiLines = buildList {
                shastra.jaiminiPoints.charaKarakas.forEach { ck ->
                    add("• ${ck.code} (${ck.sanskritTitle}): ${ck.grahaName} at ${ck.degreeFormatted} in ${ck.rasiName} (D-9 ${ck.navamsaName}) — ${ck.domain}")
                }
                add("Special Points: Arudha Lagna (Public Image) = ${shastra.jaiminiPoints.arudhaLagna.englishName} • Upapada (Marriage) = ${shastra.jaiminiPoints.upapadaLagna.englishName} • Indu Lagna (Wealth) = ${shastra.jaiminiPoints.induLagna.englishName} • Yogi Point = ${shastra.jaiminiPoints.yogiPointFormatted} (${shastra.jaiminiPoints.yogiNakshatra}, Lord ${shastra.jaiminiPoints.yogiLord}).")
                add("Argala Support: ${jaiminiChara.primaryArgalaSummary}")
                val activeChara = jaiminiChara.charaDashas.firstOrNull { it.isCurrent } ?: jaiminiChara.charaDashas.firstOrNull()
                if (activeChara != null) {
                    add("Active Jaimini Chara Dasha Sign: ${activeChara.rasi.englishName} (${activeChara.startDate} to ${activeChara.endDate}).")
                }
            }
            writer.drawInfoCard(
                title = "6.2 Jaimini Sutras — 7 Soul Karakas, Special Lagnas & Chara Dasha",
                badge = "JAIMINI #40",
                bodyParagraphs = jaiminiLines,
                sourceLine = "Sources: Jaimini Upadesa Sutras (#40) • Uttara Kalamrita (#36)",
                accentColor = EditorialPdfWriter.COLOR_GOLD,
                bgColor = EditorialPdfWriter.COLOR_CARD_BG
            )

            // 6.3 Bhrigu Nandi Nadi & BTR / D-60
            val bnnAndBtrLines = buildList {
                add("Bhrigu Bindu (Destiny Trigger Midpoint): ${bnn.bhriguBinduDegreeFormatted} in ${bnn.bhriguBinduRasi.englishName} (House ${shastra.jaiminiPoints.bhriguBinduHouse}) — ${bnn.bhriguBinduActivationNote}")
                bnn.coreKarakaReadings.forEach { kr ->
                    add("• Nadi ${kr.grahaName} (${kr.natalSign.englishName} ${kr.degreeFormatted}) Sequence [${kr.chronologicalSequence}]: ${kr.nadiPrediction}")
                }
                add("Birth Time Verification (BTR): ${btr.currentAlignmentScore}% alignment • Pranapada Lagna: ${btr.pranapadaRasi.englishName} • Kunda Lagna: ${btr.kundaRasi.englishName} • Birth Element (Tattwa): ${btr.birthTattwa} • D-60 Past-Life Deity: ${btr.d60ShastiamshaDeity} (${btr.d60Nature}).")
                add(ShastraRuleAndPredictionEngine.computeNadiAndBhriguSynthesis(parsed))
            }
            writer.drawInfoCard(
                title = "6.3 Bhrigu Nandi Nadi Circuits & Birth Time Rectification (D-60)",
                badge = "BTR ${btr.currentAlignmentScore}%",
                bodyParagraphs = bnnAndBtrLines,
                sourceLine = "Sources: Bhrigu Sutram (#47) • Deva Keralam (#63) • BPHS (#30) • Prasna Marga (#53)",
                accentColor = EditorialPdfWriter.COLOR_EMERALD
            )

            // 6.4 Panchapakshi, Kota Chakra, Sensitive Points & Avakahada/Ghataka
            val kpPts = sudarshana.karmicPoints
            val bioLines = listOf(
                "Tamil Panchapakshi Birth Bird: ${pakshiKota.birthBird.englishName} (${pakshiKota.birthBird.sanskritTamilName}, ${pakshiKota.birthPakshaLabel}) • Current State: ${pakshiKota.currentActiveState} (${pakshiKota.currentPowerPercent}% energy).",
                "Kota Chakra Inner Fortress: Protection Score ${pakshiKota.kotaProtectionScore}% (${pakshiKota.kotaVerdictBadge}) • Fortress King: ${pakshiKota.kotaSwamiLord} • Guard: ${pakshiKota.kotaPalaGuard}.",
                "Avakahada Birth Profile: Varna ${shastra.avakahada.varna} • Vashya ${shastra.avakahada.vashya} • Yoni ${shastra.avakahada.yoni} • Gana ${shastra.avakahada.gana} • Nadi ${shastra.avakahada.nadi} • Tatva ${shastra.avakahada.tatva} • Paya ${shastra.avakahada.paya} • Deity ${shastra.avakahada.nakshatraDeity}.",
                "Ghataka & Sensitive Caution Points (simply avoid major risks on these triggers): Ghataka Sign ${shastra.avakahada.ghatakaRasi}, Tithi ${shastra.avakahada.ghatakaTithi}, Weekday ${shastra.avakahada.ghatakaVara}, Star ${shastra.avakahada.ghatakaNakshatra} • 22nd Drekkana: ${kpPts.khara22ndDrekkanaSign.englishName} (Lord ${kpPts.khara22ndDrekkanaLord}) • 64th Navamsa (Lagna): ${kpPts.navamsa64thFromLagnaSign.englishName} (Lord ${kpPts.navamsa64thFromLagnaLord}) • Mrityu Bhaga: ${kpPts.mrityuBhagaStatus}."
            )
            writer.drawInfoCard(
                title = "6.4 Panchapakshi Bio-Rhythm, Kota Fortress, Avakahada & Sensitive Points",
                badge = "KOTA ${pakshiKota.kotaProtectionScore}%",
                bodyParagraphs = bioLines,
                sourceLine = "Sources: Uttara Kalamrita (#36) • Muhurat Chintamani (#49) • Prasna Marga (#53) • Vira Simhavaloka (#59)",
                accentColor = EditorialPdfWriter.COLOR_AMBER,
                bgColor = EditorialPdfWriter.COLOR_AMBER_BG
            )

            // 6.5 Global Western, Hellenistic, Tajika, Kalachakra, Kakshya & Cosmobiology
            val activeKala = condKalachakra.kalachakraPeriods.firstOrNull { it.isCurrent } ?: condKalachakra.kalachakraPeriods.firstOrNull()
            val kakshyaHits = sbcKakshya.kakshyaTransits.filter { it.hasBinduInKakshya }.joinToString(", ") { "${it.grahaName} (${it.kakshyaLord} Kakshya)" }
            val topStars = midpointsStars.fixedStarConjunctions.take(3).joinToString(" | ") { "${it.starName} (${it.sanskritYogataraName}) conjunct ${it.conjunctNatalPoint}: ${it.mythicGiftAndWarning}" }
            val topMidpoints = midpointsStars.midpointHits.take(3).joinToString(" | ") { "${it.cosmobiologyFormula}: ${it.synthesisMeaning}" }
            val globalLines = listOf(
                "Hellenistic Sect & Annual Profection: ${westernTajika.sectTitle} (Sect Light: ${westernTajika.sectLight}, Best Benefic: ${westernTajika.sectBenefic}) • Active Year House: House ${westernTajika.profectedHouseNumber} (${westernTajika.profectedRasi.englishName}, Year Ruler: ${westernTajika.timeLordOfTheYear}).",
                "Kalachakra Dasha (${condKalachakra.kalachakraGroup}): Deha Sign ${condKalachakra.dehaRasi.englishName}, Jeeva Sign ${condKalachakra.jeevaRasi.englishName}, Active Period ${activeKala?.rasi?.englishName ?: "—"} (${activeKala?.gatiName ?: "—"}: ${activeKala?.gatiMeaning ?: ""}).",
                "3°45' Kakshya Transits Delivering Bindu Fruit Right Now: ${kakshyaHits.ifBlank { "Sun & Jupiter active windows" }}.",
                "Dominant Western Harmonic & 90° Cosmobiology Midpoints: ${midpointsStars.dominantHarmonicTitle}. ${topMidpoints.ifBlank { "Balanced midpoint geometry." }}",
                "Fixed Stars (Yogataras): ${topStars.ifBlank { "No tight natal fixed-star conjunction within 2° orb." }}",
                "Classical Prashna & Remedies Synthesis: ${ShastraRuleAndPredictionEngine.computeClassicalPrashnaTrisphutaSummary(parsed)} | ${ShastraRuleAndPredictionEngine.computeRatnaAndKarmaVipakaSynthesis(parsed)}"
            )
            writer.drawInfoCard(
                title = "6.5 Global Hellenistic, Tajika, Kalachakra, Kakshya, Harmonics & Fixed Stars",
                badge = "GLOBAL FUSION",
                bodyParagraphs = globalLines,
                sourceLine = "Sources: Jataka Parijata (#34) • Brihat Samhita (#31) • Vriddha Yavana (#43) • Tajika (#56–#57) • Cosmobiology",
                accentColor = EditorialPdfWriter.COLOR_NAVY_SOFT
            )

            // 6.6 Complete 12-House SAV Breakdown
            val savHouseDescriptions = shastra.ashtakavarga.houseBindus.map { hb ->
                "• ${CompleteAstrologyPdfContent.simpleHouseName(hb.houseNumber)} [${hb.rasi.englishName}]: ${hb.bindus} bindus — ${CompleteAstrologyPdfContent.explainSavBindus(hb.bindus)}"
            }
            writer.drawInfoCard(
                title = "6.6 Complete 12-House Strength Reference (${shastra.ashtakavarga.totalBindus} Total SAV Bindus)",
                badge = "ALL 12 HOUSES",
                bodyParagraphs = savHouseDescriptions,
                sourceLine = "Sources: Brihat Parashara Hora Shastra (#30, Ch. 66–72) • Phaladeepika (#32)",
                accentColor = EditorialPdfWriter.COLOR_EMERALD
            )

            // ==================== CHAPTER 7: ALL CHART-MATCHED CLASSICAL SHASTRA SOURCES (#30–#64) ====================
            writer.drawChapterBanner(
                chapterTag = "Chapter 7 • Your Verified Shastra Sources",
                title = "All Chart-Matched Classical Shastra Verses ($totalMatchedVerses Matched Across ${matchedShastraGroups.size} Texts)",
                simpleSubtitle = "STRICT CHART-MATCH GUARANTEE: Only verses whose exact classical rules trigger in YOUR birth chart appear below, with proof of WHY each rule matched and its simple English meaning."
            )

            matchedShastraGroups.forEach { group ->
                writer.drawSubHeader(
                    title = "#${group.moduleNumber} ${group.granthaName} — by ${group.authorName}",
                    badge = "${group.verses.size} Matched"
                )
                group.verses.forEach { verse ->
                    writer.drawInfoCard(
                        title = "${verse.verseReference}: ${verse.titleEnglish}",
                        badge = "MATCHED",
                        highlightLine = "Why This Matches Your Chart: ${verse.matchReason}",
                        bodyParagraphs = listOf(verse.meaningEnglish),
                        sourceLine = "Source: #${group.moduleNumber} ${group.granthaName} (${group.authorName}) • ${verse.verseReference}",
                        accentColor = EditorialPdfWriter.COLOR_GOLD,
                        bgColor = EditorialPdfWriter.COLOR_CARD_WHITE
                    )
                }
            }

            // ==================== MASTER BIBLIOGRAPHY INDEX OF ALL 35 TEXTS & ENGINES ====================
            writer.drawChapterBanner(
                chapterTag = "Appendix • Complete Master Source Directory",
                title = "All 35 Canonical Shastra Texts (#30–#64) & Astronomical Engines",
                simpleSubtitle = "The complete reference index of every classical Sanskrit treatise and astronomical system used to verify and interpret your birth chart."
            )
            val bibliography = CompleteAstrologyPdfContent.buildMasterBibliography()
            bibliography.chunked(8).forEachIndexed { chunkIdx, chunk ->
                val lines = chunk.map { entry ->
                    "• [${entry.code}] ${entry.title} (${entry.sageOrAuthor}): ${entry.simplePurpose}"
                }
                writer.drawInfoCard(
                    title = "Master Reference Directory — Part ${chunkIdx + 1}",
                    badge = "${chunk.first().code} – ${chunk.last().code}",
                    bodyParagraphs = lines,
                    sourceLine = "Note: Astrology is offered for insight, self-reflection, and traditional wisdom — not a substitute for medical, legal, or financial advice.",
                    accentColor = EditorialPdfWriter.COLOR_NAVY,
                    bgColor = EditorialPdfWriter.COLOR_CARD_BG
                )
            }

            writer.finishCurrentPage()
            return writer.pageNumber
    }

    private fun drawCoverPage(
        writer: EditorialPdfWriter,
        displayName: String,
        parsed: ParsedHoroscope,
        akName: String,
        activeMahaLabel: String,
        matchedGranthaCount: Int,
        totalMatchedVerses: Int,
        yogaCount: Int
    ) {
        writer.startNewPage(isCover = true)
        val c = writer.canvas
        val w = EditorialPdfWriter.PAGE_WIDTH.toFloat()
        val h = EditorialPdfWriter.PAGE_HEIGHT.toFloat()

        // Ornamental Outer Double Frame
        val outerBorder = Paint(Paint.ANTI_ALIAS_FLAG).apply {
            style = Paint.Style.STROKE
            color = EditorialPdfWriter.COLOR_GOLD
            strokeWidth = 2f
        }
        val innerBorder = Paint(Paint.ANTI_ALIAS_FLAG).apply {
            style = Paint.Style.STROKE
            color = EditorialPdfWriter.COLOR_GOLD_LIGHT
            strokeWidth = 0.8f
        }
        c.drawRect(18f, 18f, w - 18f, h - 18f, outerBorder)
        c.drawRect(23f, 23f, w - 23f, h - 23f, innerBorder)

        // Celestial Navy Hero Banner
        val heroRect = RectF(28f, 28f, w - 28f, 295f)
        c.drawRoundRect(heroRect, 14f, 14f, Paint(Paint.ANTI_ALIAS_FLAG).apply { color = EditorialPdfWriter.COLOR_NAVY })

        // Sacred Solar Mandala Crest
        writer.drawMandalaCrest(cx = w / 2f, cy = 96f, radius = 44f)

        val badgeP = Paint(Paint.ANTI_ALIAS_FLAG).apply {
            color = EditorialPdfWriter.COLOR_GOLD_LIGHT
            textSize = 9.0f
            typeface = Typeface.create(Typeface.SANS_SERIF, Typeface.BOLD)
            textAlign = Paint.Align.CENTER
            letterSpacing = 0.14f
        }
        val titleP = Paint(Paint.ANTI_ALIAS_FLAG).apply {
            color = Color.WHITE
            textSize = 22f
            typeface = Typeface.create(Typeface.SERIF, Typeface.BOLD)
            textAlign = Paint.Align.CENTER
        }
        val subTitleP = Paint(Paint.ANTI_ALIAS_FLAG).apply {
            color = Color.parseColor("#D8E0F0")
            textSize = 10.2f
            textAlign = Paint.Align.CENTER
        }
        val nameP = Paint(Paint.ANTI_ALIAS_FLAG).apply {
            color = EditorialPdfWriter.COLOR_GOLD_LIGHT
            textSize = 16.5f
            typeface = Typeface.create(Typeface.SERIF, Typeface.BOLD)
            textAlign = Paint.Align.CENTER
        }

        c.drawText("ILLUMINATED PERSONAL EDITION • 64 MODULES & 35 SHASTRA SOURCES", w / 2f, 162f, badgeP)
        c.drawText("Complete Astrology Guide", w / 2f, 192f, titleP)
        c.drawText("Every Interpretation Rule, Simple Meaning & Classical Source — Nothing Missed", w / 2f, 212f, subTitleP)
        c.drawLine(w * 0.28f, 226f, w * 0.72f, 226f, innerBorder)
        c.drawText(displayName.take(38), w / 2f, 250f, nameP)
        c.drawText(
            "Born ${parsed.request.date} at ${parsed.request.time}  •  ${parsed.request.place}",
            w / 2f,
            272f,
            subTitleP
        )

        // 6 Cosmic Blueprint Tiles (2 rows x 3 cols)
        val tiles = listOf(
            "Rising Sign (Lagna)" to "${parsed.lagnaRasi.englishName} (${parsed.lagnaRasi.sanskritName})",
            "Moon & Birth Star" to "${parsed.panchanga.rasiOfMoon} • ${parsed.panchanga.nakshatra}",
            "Soul Planet (AK)" to "$akName (Jaimini Atmakaraka)",
            "Active Life Chapter" to "$activeMahaLabel Dasha",
            "Active Classical Yogas" to "$yogaCount Verified Combinations",
            "Matched Shastra Proof" to "$totalMatchedVerses Verses / $matchedGranthaCount Texts"
        )
        val gridLeft = 36f
        val gap = 10f
        val tileW = (w - 72f - gap * 2f) / 3f
        val tileH = 54f
        var gridY = 314f

        tiles.forEachIndexed { idx, (label, value) ->
            val col = idx % 3
            val row = idx / 3
            val left = gridLeft + col * (tileW + gap)
            val top = gridY + row * (tileH + gap)
            val r = RectF(left, top, left + tileW, top + tileH)
            c.drawRoundRect(r, 9f, 9f, Paint(Paint.ANTI_ALIAS_FLAG).apply { color = EditorialPdfWriter.COLOR_CARD_WHITE })
            c.drawRoundRect(r, 9f, 9f, Paint(Paint.ANTI_ALIAS_FLAG).apply {
                style = Paint.Style.STROKE
                color = EditorialPdfWriter.COLOR_BORDER
                strokeWidth = 1f
            })
            c.drawText(
                label.uppercase(),
                left + 10f,
                top + 17f,
                Paint(Paint.ANTI_ALIAS_FLAG).apply {
                    color = EditorialPdfWriter.COLOR_GOLD
                    textSize = 7.2f
                    typeface = Typeface.create(Typeface.SANS_SERIF, Typeface.BOLD)
                }
            )
            val valLines = writer.wrapText(value, writer.bodyBoldPaint, tileW - 18f)
            valLines.take(2).forEachIndexed { lIdx, ln ->
                c.drawText(ln, left + 10f, top + 31f + lIdx * 11f, writer.bodyBoldPaint)
            }
        }

        // "How to Read This Guide in 3 Simple Steps" Card
        val stepTop = 446f
        val stepRect = RectF(36f, stepTop, w - 36f, 594f)
        c.drawRoundRect(stepRect, 10f, 10f, Paint(Paint.ANTI_ALIAS_FLAG).apply { color = EditorialPdfWriter.COLOR_CARD_BG })
        c.drawRoundRect(stepRect, 10f, 10f, Paint(Paint.ANTI_ALIAS_FLAG).apply {
            style = Paint.Style.STROKE
            color = EditorialPdfWriter.COLOR_GOLD_LIGHT
            strokeWidth = 1.2f
        })
        var sy = stepTop + 20f
        c.drawText("HOW TO READ THIS GUIDE IN 3 SIMPLE STEPS", 50f, sy, writer.serifBoldPaint)
        sy += 18f
        val steps = listOf(
            "Step 1 — Start With Your Visual Maps (Page 2) & Chapter 1 Rules: See your D-1/D-9 charts, 4 Life Pillars, and 12 simple rules that explain every calculation in plain English.",
            "Step 2 — Read Your Planets, 11 Life Chapters & Active Yogas (Chapters 2–4): Discover how each planet works for you, your Laghu Parashari helper planets, and every active Yoga with exact activation years.",
            "Step 3 — Check Your Timing & Verified Shastra Proof (Chapters 5–7): Track your Dasha chapters, live transits, specialist systems (KP, Jaimini, Nadi, Panchapakshi), and every chart-matched classical Shastra verse."
        )
        steps.forEach { st ->
            val lines = writer.wrapText(st, writer.bodyPaint, w - 102f)
            lines.forEach { ln ->
                c.drawText(ln, 50f, sy, writer.bodyPaint)
                sy += 12f
            }
            sy += 6f
        }

        // Table of Contents Box
        val tocTop = 610f
        val tocRect = RectF(36f, tocTop, w - 36f, 788f)
        c.drawRoundRect(tocRect, 10f, 10f, Paint(Paint.ANTI_ALIAS_FLAG).apply { color = EditorialPdfWriter.COLOR_CARD_WHITE })
        c.drawRoundRect(tocRect, 10f, 10f, Paint(Paint.ANTI_ALIAS_FLAG).apply {
            style = Paint.Style.STROKE
            color = EditorialPdfWriter.COLOR_BORDER
            strokeWidth = 1f
        })
        var ty = tocTop + 20f
        c.drawText("WHAT IS INSIDE THIS COMPLETE GUIDE (ZERO TRUNCATION)", 50f, ty, writer.headingPaint)
        ty += 16f
        val tocItems = listOf(
            "Visual Blueprint  —  North Indian D-1 & D-9 Charts, 4-Pillar Purushartha & 12-House SAV Bar Graph",
            "Chapter 1  —  All 12 Interpretation Rules Explained in Plain English (with Classical Sources)",
            "Chapter 2  —  All 9 Planets: Exact Degrees, Shadbala Strength Bars, Dignities & Everyday Meaning",
            "Chapter 3  —  Complete 11-Part Life Interpretation (Career, Wealth, Love, Health, Remedies & AI Reading)",
            "Chapter 4  —  Laghu Parashari Personal Planet Rulebook + Every Active Classical Yoga & Dosha + Timings",
            "Chapter 5  —  120-Year Vimshottari Mahadasha, 9 Antardashas, Live Gochara, Sade Sati, Varshaphal & 4 Horizons",
            "Chapter 6  —  Specialist Systems: KP 12 Cusps, Jaimini, BNN Nadi, BTR/D-60, Panchapakshi, Kota & Global Fusion",
            "Chapter 7 & Appendix  —  All $totalMatchedVerses Chart-Matched Classical Shastra Verses (#30–#64) + 35-Text Bibliography"
        )
        tocItems.forEach { item ->
            c.drawText("✦  $item", 50f, ty, writer.bodyPaint)
            ty += 16.5f
        }

        val footP = Paint(Paint.ANTI_ALIAS_FLAG).apply {
            color = EditorialPdfWriter.COLOR_MUTED
            textSize = 7.8f
            textAlign = Paint.Align.CENTER
        }
        c.drawText(
            "Generated on ${LocalDate.now()}  •  Auto-Paginating Full Edition  •  Strictly Filtered to Your Birth Chart",
            w / 2f,
            h - 32f,
            footP
        )
    }
}
