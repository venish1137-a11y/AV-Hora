package com.example.data.model

import com.example.ui.viewmodel.AiJyotishReading

/**
 * Deterministic Layer 1 Multi-System Astrological Synthesizer:
 * Brings all 11 sections of the Layer 2 synthesis + 27 per-module specialist interpretations
 * directly into Layer 1 (zero-latency, 100% deterministic, offline-capable) by synthesizing:
 * - Parashari (D-1, D-9, Shadbala, 337-Bindu SAV, Avakahada, Classical Yogas & Remedies)
 * - Bhrigu Nandi Nadi (BNN 4-Direction Elemental Trines, Degree Chronology & Bhrigu Bindu)
 * - Krishnamurti Paddhati (KP 12-Bhava Cuspal Sub-Lords, 4-Step Significators & Ruling Planets)
 * - Jaimini Sutras (7 Chara Karakas, Karakamsa, Arudha AL, Upapada UL, Indu Lagna, Chara Dasha & Argala)
 * - Birth Time Rectification (Pranapada, Kunda Lagna, Tattwa & D-60 Shastiamsha)
 * - 3-Ring Sudarshana Chakra, Sphuta Drishti (Virupas), Graha Yuddha, 22nd Drekkana & 64th Navamsa
 * - Panchapakshi 5-Bird Bio-Rhythm Oracle & 4-Ring Kota Chakra Fortress
 * - Sarvatobhadra 28-Star Vedha, 3°45' Kakshya Transits & Shodhana Sodya Pinda
 * - Kalachakra Dasha (Deha/Jeeva & Gati) & 108-Year Conditional Ashtottari Dasha
 * - Western Tropical, Hellenistic Sect, 7 Hermetic Lots, Annual Profections & Tajika 16-Yogas
 * - 90° Cosmobiology Midpoint Trees (A/B = C), Harmonics (H4/H5/H7/H9/H10) & 16 Fixed Stars
 */
object DeterministicLayerOneSynthesizer {

    fun buildLayerOneSynthesis(
        parsed: ParsedHoroscope,
        nativeName: String = "Native",
        mode: TerminologyMode = TerminologyMode.BILINGUAL
    ): AiJyotishReading {
        val shastra = VedicShastraEngine.analyzeHoroscope(parsed)
        val gochara = GlobalAstrologySuiteEngine.computeLiveGochara(parsed)
        val kpCusps = GlobalAstrologySuiteEngine.computeKpCuspalMatrix(parsed)
        val varshaphal = GlobalAstrologySuiteEngine.computeVarshaphal(parsed, java.time.LocalDate.now().year)
        val jaiminiChara = DeepGlobalShastraEngine.computeJaiminiCharaDashaAndArgala(parsed)
        val btr = SpecialistPhaseOneEngine.computeBtrAnalysis(parsed, 0)
        val sudarshana = SpecialistPhaseOneEngine.computeSudarshanaAndDrishti(parsed)
        val sbcKakshya = SpecialistPhaseTwoEngine.computeSarvatobhadraAndKakshya(parsed)
        val condKalachakra = SpecialistPhaseTwoEngine.computeConditionalAndKalachakraDashas(parsed)
        val westernTajika = SpecialistPhaseTwoEngine.computeGlobalWesternHellenisticTajika(parsed)
        val bnn = SpecialistPhaseThreeEngine.computeBhriguNandiNadi(parsed)
        val pakshiKota = SpecialistPhaseThreeEngine.computePanchapakshiAndKotaChakra(parsed)
        val midpointsStars = SpecialistPhaseThreeEngine.computeHarmonicMidpointsAndFixedStars(parsed)

        val lagnaTitle = parsed.lagnaRasi.displayTitle(mode)
        val navamsaTitle = parsed.navamsaLagnaRasi.displayTitle(mode)
        val ak = shastra.jaiminiPoints.charaKarakas.firstOrNull { it.code == "AK" }
        val amk = shastra.jaiminiPoints.charaKarakas.firstOrNull { it.code == "AmK" }
        val dk = shastra.jaiminiPoints.charaKarakas.firstOrNull { it.code == "DK" }
        val activeMaha = parsed.dashas.firstOrNull { it.isCurrent } ?: parsed.dashas.firstOrNull()
        val activeBhukti = activeMaha?.let { VedicShastraEngine.computeAntardashas(it).firstOrNull { b -> b.isCurrent } }
        val activePd = activeBhukti?.let { GlobalAstrologySuiteEngine.computePratyantardashas(it).firstOrNull { p -> p.isCurrent } }
        val topYoga = shastra.classicalYogas.firstOrNull()

        val headline = "${nativeName.ifBlank { parsed.request.place }} • $lagnaTitle Ascendant • ${parsed.panchanga.nakshatra} Moon • AK ${ak?.grahaName ?: "Sun"} (${topYoga?.name ?: "Multi-System Shastra Synthesis"})"

        val lpRule = ShastraRuleAndPredictionEngine.computeLaghuParashariRules(parsed.lagnaRasi)
        val nadiBhrigu = ShastraRuleAndPredictionEngine.computeNadiAndBhriguSynthesis(parsed)
        val tajikaSummary = ShastraRuleAndPredictionEngine.computeTajikaNilakanthiAndHayanaratnaSummary(parsed)
        val ratnaKarma = ShastraRuleAndPredictionEngine.computeRatnaAndKarmaVipakaSynthesis(parsed)

        // 1. Personality, Lagna, AL, BTR & Hellenistic Sect
        val lagnaLordPos = parsed.grahas.firstOrNull { it.name.equals(parsed.lagnaRasi.lord, ignoreCase = true) }
        val lagnaLordMetric = lagnaLordPos?.let { shastra.planetMetrics[it.id] }
        val personalityAndLagna = buildString {
            append("Born under $lagnaTitle (${parsed.lagnaDegreeFormatted}) with Navamsa (D-9) Lagna in $navamsaTitle, ")
            append("your chart ruler ${parsed.lagnaRasi.lord} is placed in House ${lagnaLordPos?.house ?: 1} (${lagnaLordPos?.rasi?.displayTitle(mode) ?: lagnaTitle}) ")
            val formattedRupas = String.format(java.util.Locale.US, "%.2f", lagnaLordMetric?.shadbalaRupas ?: 6.2)
            append("with $formattedRupas Rupas (${lagnaLordMetric?.shadbalaPercent ?: 105}% Shadbala) in ${lagnaLordMetric?.baladiAvastha ?: "Yuva"} Avastha. ")
            append("Per Laghu Parashari (#41 - 42 Shlokas), your Functional Benefics are [${lpRule.functionalBenefics.joinToString()}], Functional Malefics are [${lpRule.functionalMalefics.joinToString()}], and Supreme Yogakaraka is ${lpRule.yogakarakaPlanet}. ")
            append("In Jaimini Sutras (#40), your Arudha Lagna (AL — public projection and tangible status) rises in ${shastra.jaiminiPoints.arudhaLagna.displayTitle(mode)}, ")
            append("supported by ${jaiminiChara.primaryArgalaSummary}. ")
            append("Birth Time Rectification (BTR — BPHS #30 & Prasna Marga #53) shows a ${btr.currentAlignmentScore}% alignment score (Pranapada Lagna in ${btr.pranapadaRasi.sanskritName}, Kunda Lagna in ${btr.kundaRasi.sanskritName}, ")
            append("Birth Tattwa: ${btr.birthTattwa}, and D-60 Shastiamsha ruled by ${btr.d60ShastiamshaDeity} [${btr.d60Nature}]). $nadiBhrigu ")
            append("From a Global Hellenistic perspective, this is a ${westernTajika.sectTitle} led by Sect Light ${westernTajika.sectLight} and In-Sect Benefic ${westernTajika.sectBenefic}.")
        }

        // 2. Moon, Nakshatra, KP Sub-Lord, Avakahada, Panchapakshi & Sun/Moon Midpoint
        val moonPos = parsed.grahas.firstOrNull { it.id == "moon" }
        val moonMetric = moonPos?.let { shastra.planetMetrics[it.id] }
        val sunMoonMidpoint = midpointsStars.midpointHits.firstOrNull { it.pairLabel.contains("Sun") && it.pairLabel.contains("Moon") }
            ?: midpointsStars.midpointHits.firstOrNull()
        val moonAndNakshatra = buildString {
            append("Chandra (Moon) occupies ${moonPos?.rasi?.displayTitle(mode) ?: parsed.panchanga.rasiOfMoon} in House ${moonPos?.house ?: 1} (${moonPos?.formattedDegree ?: ""}) ")
            append("within Janma Nakshatra ${parsed.panchanga.nakshatra} (Pada ${moonPos?.pada ?: 1}, Star Lord ${moonPos?.nakshatraLord ?: "—"}, KP Sub-Lord ${moonMetric?.kpSubLord ?: "—"}). ")
            append("Avakahada Chakra (Muhurat Chintamani #49 & Hora Sara #38) classifies your lunar temperament under ${shastra.avakahada.gana} Gana, ${shastra.avakahada.yoni} Yoni, ${shastra.avakahada.varna} Varna, ")
            append("${shastra.avakahada.nadi} Nadi, and ${shastra.avakahada.paya} Paya (Deity: ${shastra.avakahada.nakshatraDeity}). ")
            append("In Tamil Siddha Panchapakshi Shastra, your Birth Bird is ${pakshiKota.birthBird.symbol} ${pakshiKota.birthBird.englishName} (${pakshiKota.birthBird.sanskritTamilName}, ${pakshiKota.birthPakshaLabel}), ")
            append("currently operating in ${pakshiKota.currentActiveState} state (${pakshiKota.currentPowerPercent}% bio-rhythm vitality). ")
            if (sunMoonMidpoint != null) {
                append("On the 90° Cosmobiology Dial, your core ${sunMoonMidpoint.cosmobiologyFormula} (${sunMoonMidpoint.ExactOrbSummary()}): ${sunMoonMidpoint.synthesisMeaning}")
            }
        }

        // 3. Soul Purpose, Atmakaraka, Karakamsa, Bhrigu Bindu & Fixed Stars
        val topFixedStar = midpointsStars.fixedStarConjunctions.firstOrNull()
        val soulPurposeAndKarakamsa = buildString {
            append("Your Jaimini Atmakaraka (AK — Soul Significator at highest degree in sign per Jaimini Sutras #40 & BPHS #30) is ${ak?.grahaName ?: "Sun"} (${ak?.degreeFormatted ?: ""}) placed in ${ak?.rasiName ?: ""} ")
            append("and moving to Karakamsa (D-9) in ${ak?.navamsaName ?: navamsaTitle} (${ak?.domain ?: "pointing to dharmic mastery and self-realization"}). ")
            append("Your Bhrigu Bindu (the karmic destiny midpoint between Rahu and Moon) is located at ${bnn.bhriguBinduDegreeFormatted} in ${bnn.bhriguBinduRasi.displayTitle(mode)} ")
            append("(House ${shastra.jaiminiPoints.bhriguBinduHouse}): ${bnn.bhriguBinduActivationNote} ")
            append("In Western Harmonic Spectrum analysis, your chart resonates most strongly with ${midpointsStars.dominantHarmonicTitle}. ")
            if (topFixedStar != null) {
                append("Brihat Samhita (#31) & Yuga Purana (#61) Yogatara alignment: Fixed Star ${topFixedStar.starName} (${topFixedStar.sanskritYogataraName}, ${topFixedStar.ptolemaicNature}) is conjunct ${topFixedStar.conjunctNatalPoint} — ${topFixedStar.mythicGiftAndWarning}")
            }
        }

        // 4. Career, Dharma, KP 10th Cusp, BNN Saturn Circuit & SAV
        val cusp10 = kpCusps.firstOrNull { it.houseNumber == 10 }
        val saturnBnn = bnn.coreKarakaReadings.firstOrNull { it.grahaName == "Saturn" }
        val h10Sav = shastra.ashtakavarga.houseBindus.firstOrNull { it.houseNumber == 10 }?.bindus ?: 28
        val careerAndDharma = buildString {
            append("In Parashari (Phaladeepika #32, Sarvartha Chintamani #35, Bhava Kutuhala #39) & KP Career analysis, the 10th Cusp (Karma Bhava) falls in ${cusp10?.cuspRasi?.displayTitle(mode) ?: "—"} (${cusp10?.cuspDegreeFormatted ?: ""}) ")
            append("ruled by Star Lord ${cusp10?.starLord ?: "—"} and KP 10th Sub-Lord ${cusp10?.subLord ?: "—"} (Sub-Sub-Lord ${cusp10?.subSubLord ?: "—"}), ")
            append("activating primary house significators [${cusp10?.primarySignificators ?: "2, 6, 10, 11"}] (${cusp10?.bhavaMatter ?: ""}). ")
            append("Jaimini Amatyakaraka (AmK — Career & Counsel Minister) is ${amk?.grahaName ?: "Mercury"} in ${amk?.rasiName ?: ""} (D-9 ${amk?.navamsaName ?: ""}), ")
            append("while Arudha Lagna (AL) occupies ${shastra.jaiminiPoints.arudhaLagna.displayTitle(mode)} and the 10th House holds $h10Sav Sarvashtakavarga bindus. ")
            if (saturnBnn != null) {
                append("In Bhrigu Nandi Nadi & Deva Keralam (#63), Karma Karaka Saturn in ${saturnBnn.natalSign.displayTitle(mode)} (${saturnBnn.degreeFormatted}) forms the degree-ordered circuit [${saturnBnn.chronologicalSequence}]: ${saturnBnn.nadiPrediction}")
            }
        }

        // 5. Wealth, Indu Lagna, KP 2nd/11th Cusps, BNN Jupiter/Venus & Lot of Fortune
        val cusp2 = kpCusps.firstOrNull { it.houseNumber == 2 }
        val cusp11 = kpCusps.firstOrNull { it.houseNumber == 11 }
        val jupiterBnn = bnn.coreKarakaReadings.firstOrNull { it.grahaName == "Jupiter" }
        val h11Sav = shastra.ashtakavarga.houseBindus.firstOrNull { it.houseNumber == 11 }?.bindus ?: 30
        val lotOfFortune = westernTajika.hermeticLots.firstOrNull { it.lotName.contains("Fortune") }
        val induHouse = ((shastra.jaiminiPoints.induLagna.number - parsed.lagnaRasi.number).mod(12)) + 1
        val wealthAndInduLagna = buildString {
            append("Your Jaimini Indu Lagna (Uttara Kalamrita #36 & Jaimini #40 wealth ascendant) falls in ${shastra.jaiminiPoints.induLagna.displayTitle(mode)} (House $induHouse), ")
            append("supported by Nitya Yogi Point at ${shastra.jaiminiPoints.yogiPointFormatted} (${shastra.jaiminiPoints.yogiNakshatra}, Sahayogi Lord: ${shastra.jaiminiPoints.yogiLord}). ")
            append("KP 2nd Cusp (Dhana) Sub-Lord is ${cusp2?.subLord ?: "—"} and 11th Cusp (Labha — gains & fulfillment) Sub-Lord is ${cusp11?.subLord ?: "—"} ")
            append("with $h11Sav SAV bindus in the 11th house (Artha Trikona Total: ${shastra.ashtakavarga.arthaTotal} bindus). ")
            if (lotOfFortune != null) {
                append("The Hellenistic Lot of Fortune / Tajika Punya Saham (#56–#57) is posited in ${lotOfFortune.siderealRasi.displayTitle(mode)} ${lotOfFortune.degreeFormatted} (House ${lotOfFortune.houseFromLagna}, Lord ${lotOfFortune.dispositorLord}). ")
            }
            if (jupiterBnn != null) {
                append("BNN Jeeva Karaka Jupiter (${jupiterBnn.natalSign.displayTitle(mode)} ${jupiterBnn.degreeFormatted}) links with [${jupiterBnn.chronologicalSequence}]: ${jupiterBnn.nadiPrediction}")
            }
        }

        // 6. Marriage, Darakaraka, Upapada (UL), KP 7th Cusp & BNN Venus
        val cusp7 = kpCusps.firstOrNull { it.houseNumber == 7 }
        val venusBnn = bnn.coreKarakaReadings.firstOrNull { it.grahaName == "Venus" }
        val kujaDoshaNote = shastra.classicalYogas.firstOrNull { it.isDosha }?.effectSummary ?: "Balanced Kuja / Manglik parity"
        val marriageAndUpapada = buildString {
            append("Per Vivaha Vrindavana (#52), Jaimini Sutras (#40), and BPHS (#30), Darakaraka (DK — spouse significator at lowest degree) is ${dk?.grahaName ?: "Venus"} in ${dk?.rasiName ?: ""} (D-9 ${dk?.navamsaName ?: ""}), ")
            append("while Upapada Lagna (UL — 12th house Arudha of marriage longevity) is in ${shastra.jaiminiPoints.upapadaLagna.displayTitle(mode)} (Lord ${shastra.jaiminiPoints.upapadaLagna.lord}). ")
            append("The KP 7th Cusp Sub-Lord is ${cusp7?.subLord ?: "—"} (Star Lord ${cusp7?.starLord ?: "—"}, Significators [${cusp7?.primarySignificators ?: "2, 7, 11"}]). ")
            append("Kuja / Manglik Dosha & Parihara Assessment: $kujaDoshaNote. ")
            if (venusBnn != null) {
                append("In Bhrigu Nandi Nadi, Kalatra Karaka Venus in ${venusBnn.natalSign.displayTitle(mode)} (${venusBnn.degreeFormatted}) operates in the trinal sequence [${venusBnn.chronologicalSequence}]: ${venusBnn.nadiPrediction}")
            }
        }

        // 7. Classical Yogas, Tajika 16-Yogas, Sphuta Drishti & Graha Yuddha
        val topSphuta = sudarshana.topSphutaDrishtis.take(4).joinToString("; ") {
            "${it.aspectingGraha} → ${it.targetGraha} (${it.virupas} Virupas, ${it.aspectTypeLabel})"
        }
        val topTajika = westernTajika.tajikaYogas.take(3).joinToString("; ") {
            "${it.yogaName} (${it.fasterPlanet} → ${it.slowerPlanet}, orb ${it.exactOrbDegrees}°)"
        }
        val yogasAndDoshaAnalysis = buildString {
            append("${lpRule.canonicalRuleSummary} ")
            append("Detected Classical Parashari, Jataka Tattva (#37), Saravali (#33) & Jatakabharana (#44) Yogas (${shastra.classicalYogas.size} active): ")
            append(shastra.classicalYogas.joinToString(" | ") { "${it.name} [${it.strengthLabel}]: ${it.effectSummary}" })
            append(". Exact Longitudinal Sphuta Drishti peaks: $topSphuta. ")
            append("Brihat Samhita (#31) & Bhadrabahu Samhita (#60) Planetary War (Graha Yuddha): ${sudarshana.grahaYuddha.shastraNote} ")
            if (topTajika.isNotBlank()) {
                append("Active Tajika Nilakanthi (#56) & Hayanaratna (#57) 16-Yogas: $topTajika.")
            }
        }

        // 8. Health, Ayurveda Nadi, Kota Chakra Fortress, 22nd Drekkana & 64th Navamsa
        val kpPoints = sudarshana.karmicPoints
        val healthAndAyurvedaNadi = buildString {
            append("Vira Simhavaloka (#59) & Karma Vipaka Samhita (#58) Ayurvedic Prana & Nadi Constitution: ${shastra.avakahada.nadi} Nadi with ${shastra.avakahada.tatva} Tatva predominance. ")
            append("In Uttara Kalamrita (#36) Kota Chakra (28-Nakshatra Fortress), your Fortress King (Kota Swami) is ${pakshiKota.kotaSwamiLord} and Guard (Kota Pala) is ${pakshiKota.kotaPalaGuard}, ")
            append("yielding a ${pakshiKota.kotaProtectionScore}% Fortress Protection Score (${pakshiKota.kotaVerdictBadge}). ")
            append("Prasna Marga (#53) Sensitive Karmic Degrees: 22nd Drekkana (Khara) falls in ${kpPoints.khara22ndDrekkanaSign.displayTitle(mode)} (Lord ${kpPoints.khara22ndDrekkanaLord}, ${kpPoints.drekkanaNature}); ")
            append("64th Navamsa from Lagna is ${kpPoints.navamsa64thFromLagnaSign.displayTitle(mode)} (Lord ${kpPoints.navamsa64thFromLagnaLord}) and from Moon is ${kpPoints.navamsa64thFromMoonSign.displayTitle(mode)} (Lord ${kpPoints.navamsa64thFromMoonLord}). ")
            append("Mrityu Bhaga check: ${kpPoints.mrityuBhagaStatus}. Maraka Lords (Laghu Parashari #41): ${lpRule.marakaLords2And7}. Ghataka caution triggers: Rasi ${shastra.avakahada.ghatakaRasi}, Tithi ${shastra.avakahada.ghatakaTithi}, Weekday ${shastra.avakahada.ghatakaVara}, Star ${shastra.avakahada.ghatakaNakshatra}.")
        }

        // 9. Multi-System Dasha, Transit & 4-Part Past/Current/Future Forecast
        val activeKalachakra = condKalachakra.kalachakraPeriods.firstOrNull { it.isCurrent } ?: condKalachakra.kalachakraPeriods.firstOrNull()
        val activeChara = jaiminiChara.charaDashas.firstOrNull { it.isCurrent } ?: jaiminiChara.charaDashas.firstOrNull()
        val activeSudarshanaHouse = sudarshana.houses.firstOrNull { it.houseNumber == sudarshana.activeSudarshanaYearHouse }
        val binduKakshyas = sbcKakshya.kakshyaTransits.filter { it.hasBinduInKakshya }.joinToString(", ") { "${it.grahaName} (in ${it.kakshyaLord} Kakshya)" }
        val dailyNow = TemporalPredictiveAstrologyEngine.computeHorizonPrediction(parsed, PredictiveHorizonPart.DAILY, TemporalEra.CURRENT, 0, mode)
        val weeklyNow = TemporalPredictiveAstrologyEngine.computeHorizonPrediction(parsed, PredictiveHorizonPart.WEEKLY, TemporalEra.CURRENT, 0, mode)
        val monthlyNow = TemporalPredictiveAstrologyEngine.computeHorizonPrediction(parsed, PredictiveHorizonPart.MONTHLY, TemporalEra.CURRENT, 0, mode)
        val yearlyNow = TemporalPredictiveAstrologyEngine.computeHorizonPrediction(parsed, PredictiveHorizonPart.YEARLY, TemporalEra.CURRENT, 0, mode)
        val dashaForecast = buildString {
            append("4-Part Temporal Horizons (Past • Current • Future): ")
            append("[1. Daily] ${dailyNow.headlineVerdict} (${dailyNow.overallHarmonyScore}% — ${dailyNow.verdictBadge}); ")
            append("[2. Weekly] ${weeklyNow.headlineVerdict} (${weeklyNow.overallHarmonyScore}% — ${weeklyNow.verdictBadge}); ")
            append("[3. Monthly] ${monthlyNow.headlineVerdict} (${monthlyNow.overallHarmonyScore}% — ${monthlyNow.verdictBadge}); ")
            append("[4. Yearly] ${yearlyNow.headlineVerdict} (${yearlyNow.overallHarmonyScore}% — ${yearlyNow.verdictBadge}). ")
            append("4-Level Vimshottari Hierarchy (BPHS #30 & Manasagari #48): ${activeMaha?.lord ?: "—"} Mahadasha (${activeMaha?.startDate ?: ""}–${activeMaha?.endDate ?: ""}) ")
            append("→ ${activeBhukti?.bhuktiLord ?: "—"} Antardasha (${activeBhukti?.startDate ?: ""}–${activeBhukti?.endDate ?: ""}) ")
            append("→ ${activePd?.pratyantarLord ?: "—"} Pratyantardasha (${activePd?.startDate ?: ""}–${activePd?.endDate ?: ""}). ")
            append("Jataka Parijata (#34) Kalachakra Dasha (${condKalachakra.kalachakraGroup}, Deha: ${condKalachakra.dehaRasi.sanskritName}, Jeeva: ${condKalachakra.jeevaRasi.sanskritName}): ")
            append("active sign ${activeKalachakra?.rasi?.displayTitle(mode) ?: "—"} (${activeKalachakra?.gatiName ?: "Mandooka"}: ${activeKalachakra?.gatiMeaning ?: ""}). ")
            append("Jaimini (#40) Chara Dasha: ${activeChara?.rasi?.displayTitle(mode) ?: "—"} (${activeChara?.startDate ?: ""}–${activeChara?.endDate ?: ""}). ")
            append("Sudarshana Chakra Year (Age ${sudarshana.nativeAgeYears}): House ${sudarshana.activeSudarshanaYearHouse} (${activeSudarshanaHouse?.synthesisNote ?: ""}), ")
            append("while Hellenistic Annual Profection activates House ${westernTajika.profectedHouseNumber} (${westernTajika.profectedRasi.displayTitle(mode)}, Time Lord: ${westernTajika.timeLordOfTheYear}). ")
            append("$tajikaSummary ")
            append("Live Gochara (Phaladeepika #32) & 3°45' Kakshya: ${gochara.sadeSatiStatus}; ${gochara.jupiterTransitSummary}; transiting planets producing Bindu fruit right now: ${binduKakshyas.ifBlank { "Sun, Jupiter" }}.")
        }

        // 10. Remedies & Bio-Rhythm Timing
        val rulingYama = pakshiKota.dayYamaSchedule.firstOrNull { it.powerPercent >= 80 }
        val auspiciousRemedies = listOf(
            ratnaKarma,
            "Mantra & Nirnayasindhu (#62) Vrata Sadhana: Recite the Vedic Beej Mantra for active Mahadasha Lord ${activeMaha?.lord ?: parsed.lagnaRasi.lord} and Bhukti Lord ${activeBhukti?.bhuktiLord ?: "Jupiter"} 108 times during the morning Hora of ${parsed.lagnaRasi.lord} and observe Ekadashi/Pradosha Vratas.",
            "Panchapakshi & Muhurat Chintamani (#49–#51) Alignment: Schedule critical signings and negotiations during your Birth Bird (${pakshiKota.birthBird.symbol} ${pakshiKota.birthBird.englishName}) Ruling/Eating Yama (${rulingYama?.timeWindowLabel ?: "06:00–08:24"}, ${rulingYama?.stateName ?: "Ruling 100%"}) with favorable Tarabala (2,4,6,8,9).",
            "Ghataka & Vira Simhavaloka (#59) Parihara: Practice mindfulness, Achara Rasayana, and charitable Daana on your Ghataka Tithi (${shastra.avakahada.ghatakaTithi}) and when the Moon transits ${shastra.avakahada.ghatakaRasi} or your 22nd Drekkana lord ${kpPoints.khara22ndDrekkanaLord}'s star."
        )

        return AiJyotishReading(
            headline = headline,
            personalityAndLagna = personalityAndLagna,
            moonAndNakshatra = moonAndNakshatra,
            soulPurposeAndKarakamsa = soulPurposeAndKarakamsa,
            careerAndDharma = careerAndDharma,
            wealthAndInduLagna = wealthAndInduLagna,
            marriageAndUpapada = marriageAndUpapada,
            yogasAndDoshaAnalysis = yogasAndDoshaAnalysis,
            healthAndAyurvedaNadi = healthAndAyurvedaNadi,
            dashaForecast = dashaForecast,
            auspiciousRemedies = auspiciousRemedies
        )
    }

    private fun MidpointTreeHit.ExactOrbSummary(): String =
        "${modulusAspectLabel} at ${"%.2f".format(exactOrbDegrees)}° orb"

    /**
     * Generates a chart-specific Layer 1 Classical & Global Interpretation for each of the 27 specialist modules
     * so every module on the Kundli screen displays immediate, deterministic Layer 2-depth insight without waiting for AI.
     */
    fun buildModuleLayerOneReading(
        toolId: String,
        parsed: ParsedHoroscope,
        mode: TerminologyMode = TerminologyMode.BILINGUAL
    ): String {
        val shastra = VedicShastraEngine.analyzeHoroscope(parsed)
        return when (toolId) {
            "rasi_inspector" -> {
                val lagnaOccupants = parsed.rasiHouseMap[parsed.lagnaRasi.number].orEmpty()
                val occNames = if (lagnaOccupants.isEmpty()) "unoccupied (governed purely by its lord ${parsed.lagnaRasi.lord})"
                else "occupied by ${lagnaOccupants.joinToString { "${it.name} (${it.formattedDegree})" }}"
                "Layer 1 Synthesis: ${parsed.lagnaRasi.displayTitle(mode)} Ascendant (${parsed.lagnaRasi.element} element) is $occNames, while D-9 Navamsa rises in ${parsed.navamsaLagnaRasi.displayTitle(mode)}."
            }
            "planet_table" -> {
                val vargottamas = shastra.planetMetrics.values.filter { it.isVargottama }.map { it.grahaId.replaceFirstChar { c -> c.uppercase() } }
                val pushkaras = shastra.planetMetrics.values.filter { it.isPushkaraNavamsa }.map { it.grahaId.replaceFirstChar { c -> c.uppercase() } }
                "Layer 1 Synthesis: Vargottama planets (same sign in D-1 & D-9): ${if (vargottamas.isEmpty()) "None" else vargottamas.joinToString()} • Pushkara Navamsa planets: ${if (pushkaras.isEmpty()) "None" else pushkaras.joinToString()}."
            }
            "life_predictions" -> {
                val strongestSav = shastra.ashtakavarga.houseBindus.maxByOrNull { it.bindus }
                "Layer 1 Synthesis: Functional benefics for ${parsed.lagnaRasi.displayTitle(mode)} Lagna drive your highest domain scores, anchored by peak Sarvashtakavarga strength in House ${strongestSav?.houseNumber ?: 11} (${strongestSav?.bindus ?: 32} bindus)."
            }
            "temporal_predictions" -> {
                val d = TemporalPredictiveAstrologyEngine.computeHorizonPrediction(parsed, PredictiveHorizonPart.DAILY, TemporalEra.CURRENT, 0, mode)
                val w = TemporalPredictiveAstrologyEngine.computeHorizonPrediction(parsed, PredictiveHorizonPart.WEEKLY, TemporalEra.CURRENT, 0, mode)
                val m = TemporalPredictiveAstrologyEngine.computeHorizonPrediction(parsed, PredictiveHorizonPart.MONTHLY, TemporalEra.CURRENT, 0, mode)
                val y = TemporalPredictiveAstrologyEngine.computeHorizonPrediction(parsed, PredictiveHorizonPart.YEARLY, TemporalEra.CURRENT, 0, mode)
                "Layer 1 Synthesis: Daily (${d.overallHarmonyScore}% • ${d.headlineVerdict.take(36)}) • Weekly (${w.overallHarmonyScore}%) • Monthly (${m.overallHarmonyScore}% • ${m.headlineVerdict.take(32)}) • Yearly (${y.overallHarmonyScore}% • ${y.headlineVerdict.take(34)})."
            }
            "classical_yogas" -> {
                val topYogas = shastra.classicalYogas.take(3).joinToString(" • ") { "${it.name} (${it.strengthLabel})" }
                val doshaNote = shastra.classicalYogas.firstOrNull { it.isDosha }?.effectSummary ?: "Balanced Kuja / Manglik parity."
                "Layer 1 Synthesis: ${shastra.classicalYogas.size} classical yogas active ($topYogas). $doshaNote"
            }
            "vedic_remedies" -> {
                val activeMaha = parsed.dashas.firstOrNull { it.isCurrent } ?: parsed.dashas.firstOrNull()
                "Layer 1 Synthesis: Upayas are calibrated to Ascendant Lord ${parsed.lagnaRasi.lord} and active Vimshottari Mahadasha Lord ${activeMaha?.lord ?: "—"}, prioritizing Sattvic mantra and Daana."
            }
            "panchanga_summary" -> {
                "Layer 1 Synthesis: Born on ${parsed.panchanga.vara} under ${parsed.panchanga.tithi} Tithi, ${parsed.panchanga.nakshatra} Nakshatra, ${parsed.panchanga.yoga} Yoga, and ${parsed.panchanga.karana} Karana (Ayanamsa: ${parsed.panchanga.ayanamsa})."
            }
            "shadbala_sav" -> {
                val topShadbala = shastra.planetMetrics.values.maxByOrNull { it.shadbalaPercent }
                val peakHouse = shastra.ashtakavarga.houseBindus.maxByOrNull { it.bindus }
                "Layer 1 Synthesis: Shadbala leader is ${topShadbala?.grahaId?.replaceFirstChar { it.uppercase() } ?: "Sun"} (${topShadbala?.shadbalaRupas ?: "7.1"}R / ${topShadbala?.shadbalaPercent ?: 118}%), and SAV peaks in H${peakHouse?.houseNumber ?: 11} (${peakHouse?.bindus ?: 33} bindus; Dharma=${shastra.ashtakavarga.dharmaTotal}, Artha=${shastra.ashtakavarga.arthaTotal})."
            }
            "avakahada_ghataka" -> {
                val avk = shastra.avakahada
                "Layer 1 Synthesis: ${avk.gana} Gana • ${avk.yoni} Yoni • ${avk.nadi} Nadi • ${avk.paya} Paya • Deity ${avk.nakshatraDeity}. Avoid major initiations when Moon transits Ghataka Rasi ${avk.ghatakaRasi} or ${avk.ghatakaNakshatra}."
            }
            "sudarshana_drishti" -> {
                val sud = SpecialistPhaseOneEngine.computeSudarshanaAndDrishti(parsed)
                val topAspect = sud.topSphutaDrishtis.firstOrNull()
                "Layer 1 Synthesis: Age ${sud.nativeAgeYears} activates Sudarshana House ${sud.activeSudarshanaYearHouse}. Strongest Sphuta Drishti: ${topAspect?.aspectingGraha ?: "Jupiter"} → ${topAspect?.targetGraha ?: "Lagna"} (${topAspect?.virupas ?: 54} Virupas). 22nd Drekkana: ${sud.karmicPoints.khara22ndDrekkanaSign.sanskritName} (${sud.karmicPoints.khara22ndDrekkanaLord})."
            }
            "bhrigu_nandi_nadi" -> {
                val bnn = SpecialistPhaseThreeEngine.computeBhriguNandiNadi(parsed)
                val saturn = bnn.coreKarakaReadings.firstOrNull { it.grahaName == "Saturn" }
                "Layer 1 Synthesis: BNN Karma Karaka Saturn in ${saturn?.natalSign?.sanskritName ?: "—"} forms degree sequence [${saturn?.chronologicalSequence ?: "—"}]; Bhrigu Bindu at ${bnn.bhriguBinduDegreeFormatted} ${bnn.bhriguBinduRasi.sanskritName}."
            }
            "vimshottari_yogini" -> {
                val maha = parsed.dashas.firstOrNull { it.isCurrent } ?: parsed.dashas.firstOrNull()
                val bhukti = maha?.let { VedicShastraEngine.computeAntardashas(it).firstOrNull { b -> b.isCurrent } }
                val yogini = GlobalAstrologySuiteEngine.computeYoginiDashas(parsed).firstOrNull { it.isCurrent }
                "Layer 1 Synthesis: Active Vimshottari ${maha?.lord ?: "—"} MD → ${bhukti?.bhuktiLord ?: "—"} AD (until ${bhukti?.endDate ?: maha?.endDate ?: "—"}), cross-confirmed by Yogini Dasha ${yogini?.yoginiName ?: "Siddha"} (${yogini?.planetaryLord ?: "Venus"})."
            }
            "varshaphal_hora" -> {
                val vp = GlobalAstrologySuiteEngine.computeVarshaphal(parsed, java.time.LocalDate.now().year)
                "Layer 1 Synthesis: ${vp.targetYear} Solar Return (Age ${vp.nativeAge}) places Varsha Lagna in ${vp.varshaLagna.sanskritName}, Muntha in H${vp.munthaHouseFromNatalLagna} (${vp.munthaRasi.sanskritName}), and Year Lord (Varsheshwara) as ${vp.varsheshwaraLord}."
            }
            "muhurta_finder" -> {
                "Layer 1 Synthesis: Future electional windows are filtered against your natal ${parsed.panchanga.nakshatra} Moon using 9-Fold Tarabala (Sampat, Kshema, Sadhana, Mitra, Parama Mitra) and Chandrabala."
            }
            "jaimini_chara" -> {
                val jc = DeepGlobalShastraEngine.computeJaiminiCharaDashaAndArgala(parsed)
                val cur = jc.charaDashas.firstOrNull { it.isCurrent } ?: jc.charaDashas.firstOrNull()
                "Layer 1 Synthesis: Active Jaimini Chara Dasha sign is ${cur?.rasi?.displayTitle(mode) ?: "—"} (${cur?.startDate ?: ""}–${cur?.endDate ?: ""}) with ${jc.rasiDrishtiOnLagna}."
            }
            "kalachakra_ashtottari" -> {
                val kc = SpecialistPhaseTwoEngine.computeConditionalAndKalachakraDashas(parsed)
                val curKc = kc.kalachakraPeriods.firstOrNull { it.isCurrent } ?: kc.kalachakraPeriods.firstOrNull()
                "Layer 1 Synthesis: Kalachakra (${kc.kalachakraGroup}) Deha=${kc.dehaRasi.sanskritName}, Jeeva=${kc.jeevaRasi.sanskritName}; current sign ${curKc?.rasi?.sanskritName ?: "—"} via ${curKc?.gatiName ?: "Mandooka Gati"}."
            }
            "panchapakshi_kota" -> {
                val pk = SpecialistPhaseThreeEngine.computePanchapakshiAndKotaChakra(parsed)
                "Layer 1 Synthesis: Birth Bird ${pk.birthBird.symbol} ${pk.birthBird.englishName} (${pk.birthPakshaLabel}) is in ${pk.currentActiveState} (${pk.currentPowerPercent}%). Kota Chakra Fortress (Swami ${pk.kotaSwamiLord}, Pala ${pk.kotaPalaGuard}): ${pk.kotaProtectionScore}% (${pk.kotaVerdictBadge})."
            }
            "btr_workbench" -> {
                val btr = SpecialistPhaseOneEngine.computeBtrAnalysis(parsed, 0)
                "Layer 1 Synthesis: BTR Confidence ${btr.currentAlignmentScore}% • Pranapada in ${btr.pranapadaRasi.sanskritName}, Kunda in ${btr.kundaRasi.sanskritName}, D-60 Shastiamsha Deity: ${btr.d60ShastiamshaDeity} (${btr.d60Nature})."
            }
            "jaimini_karakas" -> {
                val jp = shastra.jaiminiPoints
                val ak = jp.charaKarakas.firstOrNull()
                "Layer 1 Synthesis: Atmakaraka ${ak?.grahaName ?: "Sun"} in D-9 ${ak?.navamsaName ?: "—"} • Arudha Lagna (AL) in ${jp.arudhaLagna.sanskritName} • Upapada (UL) in ${jp.upapadaLagna.sanskritName} • Indu Lagna in ${jp.induLagna.sanskritName}."
            }
            "kp_cusps" -> {
                val cusps = GlobalAstrologySuiteEngine.computeKpCuspalMatrix(parsed)
                val c1 = cusps.firstOrNull { it.houseNumber == 1 }
                val c10 = cusps.firstOrNull { it.houseNumber == 10 }
                "Layer 1 Synthesis: KP 1st Cusp Sub-Lord is ${c1?.subLord ?: "—"} (Star: ${c1?.starLord ?: "—"}) and 10th Cusp Sub-Lord is ${c10?.subLord ?: "—"} signifying houses [${c10?.primarySignificators ?: "2, 6, 10, 11"}]."
            }
            "kp_prashna" -> {
                val prashna = DeepGlobalShastraEngine.computeKpHoraryReport(108, parsed)
                "Layer 1 Synthesis: KP Horary Sub-Lord ${prashna.ascendantEntry.subLord} (${prashna.verdictTitle}) with Live Ruling Planets ${prashna.rulingPlanets.take(3).joinToString { "${it.first}=${it.second}" }}."
            }
            "multi_ayanamsa" -> {
                "Layer 1 Synthesis: Compares Lahiri (${parsed.panchanga.ayanamsa}), KP New, B.V. Raman, Fagan-Bradley, Sri Yukteshwar, True Pushya & Tropical (0°) to flag cuspal borderline planets."
            }
            "western_hellenistic" -> {
                val wt = SpecialistPhaseTwoEngine.computeGlobalWesternHellenisticTajika(parsed)
                val fortune = wt.hermeticLots.firstOrNull()
                "Layer 1 Synthesis: ${wt.sectTitle} (Sect Light ${wt.sectLight}) • Profection H${wt.profectedHouseNumber} (${wt.profectedRasi.sanskritName}, Time Lord ${wt.timeLordOfTheYear}) • Lot of Fortune in ${fortune?.siderealRasi?.sanskritName ?: "—"}."
            }
            "cosmobiology_stars" -> {
                val ms = SpecialistPhaseThreeEngine.computeHarmonicMidpointsAndFixedStars(parsed)
                val topMid = ms.midpointHits.firstOrNull()
                val topStar = ms.fixedStarConjunctions.firstOrNull()
                "Layer 1 Synthesis: Tightest 90° Midpoint: ${topMid?.cosmobiologyFormula ?: "Sun/Moon"} (${topMid?.exactOrbDegrees ?: 0.5}° orb) • Dominant ${ms.dominantHarmonicTitle} • Star ${topStar?.starName ?: "Spica"} conjunct ${topStar?.conjunctNatalPoint ?: "Lagna"}."
            }
            "live_gochara" -> {
                val g = GlobalAstrologySuiteEngine.computeLiveGochara(parsed)
                "Layer 1 Synthesis: ${g.sadeSatiStatus} (${g.sadeSatiPhaseDetail}) • ${g.jupiterTransitSummary}."
            }
            "sbc_kakshya" -> {
                val sbc = SpecialistPhaseTwoEngine.computeSarvatobhadraAndKakshya(parsed)
                val binduCount = sbc.kakshyaTransits.count { it.hasBinduInKakshya }
                "Layer 1 Synthesis: Natal Star ${sbc.natalStar28} on 9×9 SBC grid; $binduCount of 7 transiting planets are currently traversing Bindu-bearing 3°45' Kakshyas."
            }
            "ashtakoota_synastry" -> {
                "Layer 1 Synthesis: Evaluates 8-Koota 36-point Guna Milan, Nadi/Bhakoot/Rajju/Vedha Doshas, and Manglik parity against any saved offline profile or custom partner chart."
            }
            "pdf_dossier" -> {
                "Layer 1 Synthesis: Compiles vector South/North Kundli charts, Navagraha table, Shadbala, Jaimini, KP, Yogas, Dashas, and Layer 1 + Layer 2 synthesis into a printable 3-page PDF."
            }
            "bphs_grantha_codex" -> {
                val ak = shastra.jaiminiPoints.charaKarakas.firstOrNull()
                "Layer 1 Synthesis: Canonical Brihat Parashara Hora Shastra (BPHS Purva & Uttara Khanda, Adhyayas 1–97) in संस्कृत, हिन्दी & English, dynamically applied to ${parsed.lagnaRasi.sanskritName} Lagna, Atmakaraka ${ak?.grahaName ?: "Sun"}, and ${shastra.classicalYogas.size} active Yogas."
            }
            "brihat_samhita_codex" -> {
                val g = GlobalAstrologySuiteEngine.computeLiveGochara(parsed)
                "Layer 1 Synthesis: Acharya Varahamihira's Brihat Samhita (Adhyayas 1–106: Graha-Chara, Kurma/Nakshatra-Bhakti, Graha-Yuddha, Vastu-Vidya, Dakargala, Ratna-Pariksha & Gochara) in संस्कृत, हिन्दी & English, applied to ${parsed.panchanga.nakshatra} Star & ${g.sadeSatiStatus}."
            }
            "phaladeepika_codex" -> {
                val topBala = shastra.planetMetrics.values.maxByOrNull { it.shadbalaPercent }
                val topBalaName = topBala?.grahaId?.replaceFirstChar { it.uppercase() } ?: "Jupiter"
                "Layer 1 Synthesis: Acharya Mantreshwara's Phaladeepika (Adhyayas 1–28: Shadbala, Karma-Jiva 10th Lord Navamsa Livelihood, Pancha-Mahapurusha, Harsha/Sarala/Vimala Viparita Raja Yogas, 5-Fold Neecha-Bhanga & Gochara Vedha) in संस्कृत, हिन्दी & English, led by $topBalaName (${topBala?.shadbalaRupas ?: "7.1"} Rupas)."
            }
            "saravali_codex" -> {
                val conjGroups = parsed.grahas.groupBy { it.rasi.number }.values.filter { it.size >= 2 }
                val conjLabel = if (conjGroups.isNotEmpty()) {
                    conjGroups.joinToString(" • ") { grp -> "${grp.joinToString("+") { it.name }} (${grp.first().rasi.sanskritName})" }
                } else {
                    "Distinct Rasi placements"
                }
                "Layer 1 Synthesis: King Kalyanavarma's Saravali (Adhyayas 1–55: Dwigraha, Trigraha & Chaturgraha Conjunctions, 72-Fold Rasi-Aspect Matrices, 10th-House Karma, Sovereign Raja Yogas, 9 Avasthas, 36 Drekkanas & 108 Navamsas) in संस्कृत, हिन्दी & English — Active Yutis: [$conjLabel]."
            }
            "jataka_parijata_codex" -> {
                val kc = SpecialistPhaseTwoEngine.computeConditionalAndKalachakraDashas(parsed)
                val curKc = kc.kalachakraPeriods.firstOrNull { it.isCurrent } ?: kc.kalachakraPeriods.firstOrNull()
                "Layer 1 Synthesis: Acharya Vaidyanatha Dikshita's Jataka Parijata (Adhyayas 1–18: Parijata-adi Dashavarga Dignities, Tri-Yugma Ayurdaya Longevity, Kalpadruma/Parijata & Pancha-Mahapurusha Raja Yogas, 32 Nabhasa Yogas, 12 Bhavas & Kalachakra Dasha) in संस्कृत, हिन्दी & English — Deha=${kc.dehaRasi.sanskritName}, Jeeva=${kc.jeevaRasi.sanskritName}, Active Kalachakra=${curKc?.rasi?.sanskritName ?: "—"} (${curKc?.gatiName ?: "Mandooka Gati"})."
            }
            "sarvartha_chintamani_codex" -> {
                val activeMaha = parsed.dashas.firstOrNull { it.isCurrent } ?: parsed.dashas.firstOrNull()
                val lagnaLord = parsed.grahas.firstOrNull { it.name.equals(parsed.lagnaRasi.lord, ignoreCase = true) }
                val navDispLord = lagnaLord?.navamsaRasi?.lord ?: "Jupiter"
                "Layer 1 Synthesis: Acharya Venkatesha Daivajna's Sarvartha Chintamani (Adhyayas 1–16: Bhavesha-Navamsapa D-9 Dispositor Rule, Dashavarga Dignities, Complete 12-House Results, Ayurdaya Longevity & All 9 Planetary Dashaphalas) in संस्कृत, हिन्दी & English — Lagna Lord ${lagnaLord?.name ?: parsed.lagnaRasi.lord} → D-9 Dispositor $navDispLord, Active MD: ${activeMaha?.lord ?: "—"}."
            }
            "uttara_kalamrita_codex" -> {
                val jp = shastra.jaiminiPoints
                val pk = SpecialistPhaseThreeEngine.computePanchapakshiAndKotaChakra(parsed)
                "Layer 1 Synthesis: Mahakavi Kalidasa's Uttara Kalamrita (Prathama & Dwitiya Khanda: Special Lagnas AL=${jp.arudhaLagna.sanskritName}/UL=${jp.upapadaLagna.sanskritName}, Vakra-Uchcha Paradox, Dharma-Karmadhipati & Viparita Raja Yogas, 12-Bhava & 9-Graha Karakatvas, Dasha-Bhukti & Rahu-Ketu Rules, and Kota Chakra Fortress ${pk.kotaProtectionScore}%) in संस्कृत, हिन्दी & English."
            }
            "jataka_tattva_codex" -> {
                val activeMaha = parsed.dashas.firstOrNull { it.isCurrent } ?: parsed.dashas.firstOrNull()
                val lagnaLord = parsed.grahas.firstOrNull { it.name.equals(parsed.lagnaRasi.lord, ignoreCase = true) }
                "Layer 1 Synthesis: Pandit Mahadeva Pathaka's Jataka Tattva (5 Tattvas: Sanjna, Sutika, Prakirna Vivekas A–L & R, Stri-Jataka & Dasha Tattva in Short Sutras) in संस्कृत, हिन्दी & English — Universal Bhava-Vriddhi Sutra (Lagna Lord ${lagnaLord?.name ?: parsed.lagnaRasi.lord} in H${lagnaLord?.house ?: 1}), Sovereign 1st–5th–9th Raja-Yogas, Roga-Nidana Medical Sutras & Active ${activeMaha?.lord ?: "—"} Dasha-Gochara Lock."
            }
            "hora_sara_codex" -> {
                val rasi10 = RasiInfo.fromNumber(((parsed.lagnaRasi.number - 1 + 9) % 12) + 1)
                val lord10 = parsed.grahas.firstOrNull { it.name.equals(rasi10.lord, ignoreCase = true) }
                val navDisp10 = lord10?.navamsaRasi?.lord ?: rasi10.lord
                "Layer 1 Synthesis: Acharya Prithuyashas's Hora Sara (Adhyayas 1–32: Jeeva-Sarma Ayurdaya, Arishta-Bhanga Shield, 7 Planets in 12 Houses, Chandra Adhi/Vasumati & Surya Vesi/Vasi Yogas, 27 Janma Nakshatras, Karma-Jiva Livelihood & Stri-Jataka) in संस्कृत, हिन्दी & English — Janma Star ${parsed.panchanga.nakshatra}, 10th Lord ${rasi10.lord} in D-9 of $navDisp10."
            }
            "bhava_kutuhala_codex" -> {
                val lagnaLord = parsed.grahas.firstOrNull { it.name.equals(parsed.lagnaRasi.lord, ignoreCase = true) }
                "Layer 1 Synthesis: Acharya Jivanatha Daivajna's Bhava Kutuhala (Adhyayas 1–17: Tanu through Vyaya Bhava Phala, Raja-Yogas, Misfortune Cancellation & Gochara) in संस्कृत, हिन्दी & English — ${parsed.lagnaRasi.sanskritName} Lagna Lord ${parsed.lagnaRasi.lord} in H${lagnaLord?.house ?: 1}."
            }
            "jaimini_sutras_codex" -> {
                val jp = shastra.jaiminiPoints
                val ak = jp.charaKarakas.firstOrNull()
                "Layer 1 Synthesis: Maharshi Jaimini's Upadesa Sutras (Adhyayas 1 & 2: Chara Karakas, Rashi Drishti, Argala, Karakamsha/Svamsha, Arudha Lagna AL=${jp.arudhaLagna.sanskritName}, Upapada UL=${jp.upapadaLagna.sanskritName} & Chara Dasha) in संस्कृत, हिन्दी & English — Atmakaraka ${ak?.grahaName ?: parsed.lagnaRasi.lord}."
            }
            "laghu_parashari_codex" -> {
                val rasi9 = RasiInfo.fromNumber(((parsed.lagnaRasi.number - 1 + 8) % 12) + 1)
                val rasi10 = RasiInfo.fromNumber(((parsed.lagnaRasi.number - 1 + 9) % 12) + 1)
                "Layer 1 Synthesis: Laghu Parashari / Ududaya Pradipa (42 Shlokas: Functional Benefics/Malefics, Kendradhipatya Dosha, Dharma-Karmadhipati Raja-Yoga ${rasi9.lord}+${rasi10.lord}, Rahu-Ketu & Maraka Rules) in संस्कृत, हिन्दी & English for ${parsed.lagnaRasi.sanskritName} Lagna."
            }
            "laghu_jataka_codex" -> {
                "Layer 1 Synthesis: Acharya Varahamihira's Laghu Jataka / Svalpa Jataka (13 Adhyayas in Arya Meter: Rasi/Graha Pradesha, Nisheka, Ayurdaya, Ashtakavarga, Karmajiva, Raja-Yogas, Nabhasa, Stri-Jataka & Niryana) in संस्कृत, हिन्दी & English."
            }
            "vriddha_yavana_codex" -> {
                "Layer 1 Synthesis: Minaraja's Vriddha Yavana Jataka Vol 2 (Chapters 40–71: Dwigraha & Bahugraha Conjunctions, Sovereign Raja-Yogas, Stri-Jataka, Karma-Vijnana Livelihoods & Dashaphala) in संस्कृत, हिन्दी & English."
            }
            "jatakabharana_codex" -> {
                "Layer 1 Synthesis: Daivajna Dhundhiraja's Jatakabharana (60 Jovian Samvatsaras, Ayana, Ritu, Masa, Tithi, Vara ${parsed.panchanga.vara}, Star ${parsed.panchanga.nakshatra}, 12 Bhavas, Balarishta-Bhanga, Raja-Yogas & Dashaphala) in संस्कृत, हिन्दी & English."
            }
            "jataka_alankara_codex" -> {
                "Layer 1 Synthesis: Ganesha Daivajna's Jataka Alankara (7 Adhyayas in Classical Sragdhara Meter: Sanjna, 12 Bhavas, Raja-Yogas, Vishakanya Dosha-Bhanga, 4-Pillar Ayurdaya & Vansha Lineage) in संस्कृत, हिन्दी & English."
            }
            "chamatkara_chintamani_codex" -> {
                "Layer 1 Synthesis: Acharya Narayana Bhatta's Chamatkara Chintamani (108 Sparkling Verses: 1 Lively Verse per Planet across each of the 12 Houses for Sun, Moon, Mars, Mercury, Jupiter, Venus, Saturn, Rahu & Ketu) in संस्कृत, हिन्दी & English."
            }
            "bhrigu_sutram_codex" -> {
                "Layer 1 Synthesis: Maharshi Bhrigu's Bhrigu Sutram (Aphoristic Sutras on all 9 Grahas across the 12 Houses with Naisargika Bhagyodaya Activation Ages: 16, 22, 24, 25, 28, 32, 36, 42 & 48) in संस्कृत, हिन्दी & English."
            }
            "manasagari_codex" -> {
                val activeMaha = parsed.dashas.firstOrNull { it.isCurrent } ?: parsed.dashas.firstOrNull()
                "Layer 1 Synthesis: Manasagaracharya's Manasagari (5 Adhyayas: Janma-Prakarana, 144 Dvadasha-Bhavesha Placements, Raja-Yogas, Stri-Jataka & Synchronized Vimshottari ${activeMaha?.lord ?: "—"} + 8 Yogini Dashas) in संस्कृत, हिन्दी & English."
            }
            "muhurat_chintamani_codex" -> {
                "Layer 1 Synthesis: Acharya Rama Daivajna's Muhurta Chintamani (14 Prakaranas: Shubhashubha Panchanga Shuddhi, 7 Nakshatra Kulas, Tarabala/Chandrabala from ${parsed.panchanga.nakshatra}, 16 Samskaras, Vivaha, Yatra Dishashoola & Vastu Griha-Pravesha) in संस्कृत, हिन्दी & English."
            }
            "muhurat_ganapati_codex" -> {
                "Layer 1 Synthesis: Ganapati Daivajna's Muhurta Ganapati (22 Prakaranas: 9 Temporal Limbs, Supremacy of Lagna-Bala for ${parsed.lagnaRasi.sanskritName}, Annaprashana/Vidyarambha/Upanayana/Vivaha Rites, Commerce, Agriculture & Deva-Pratishtha) in संस्कृत, हिन्दी & English."
            }
            "muhurat_martanda_codex" -> {
                "Layer 1 Synthesis: Acharya Narayana Daivajna's Muhurta Martanda (11 Prakaranas in 160 Verses with Martanda-Vallabha Tika: Vishanadi Tyajya vs. Amrita Ghatis, Abhijit Sudarshana Shield, Jamitra Purity, Agnyadhana & Gochara Vedha) in संस्कृत, हिन्दी & English."
            }
            "vivaha_vrindavana_codex" -> {
                val avk = shastra.avakahada
                "Layer 1 Synthesis: Acharya Keshavarka's Vivaha Vrindavana (17 Adhyayas: Surya-Chandra-Guru Tribala Shuddhi, 36-Guna Ashtakoota Melapaka [${avk.gana} Gana, ${avk.nadi} Nadi], Sapta-Shalaka Vedha, Lata-Pataka-Ekargala Dashadosha & Godhuli Lagna) in संस्कृत, हिन्दी & English."
            }
            "prasna_marga_codex" -> {
                val al = shastra.jaiminiPoints.arudhaLagna
                "Layer 1 Synthesis: Panakkattu Namboothiri's Prasna Marga (32 Adhyayas: Kerala Ashtamangala Cowrie Method, Arudha=${al.sanskritName}/Udaya=${parsed.lagnaRasi.sanskritName}/Chhatra Rashi, Trisphuta, Prana-Deha-Mrityu Sphutas, Badhaka Sthana, Vivaha/Santana & Deva-Prashna) in संस्कृत, हिन्दी & English."
            }
            "daivajna_vallabha_codex" -> {
                "Layer 1 Synthesis: Acharya Varahamihira's Daivajna Vallabha (15 Adhyayas: Dhatu-Mula-Jiva Silent Thought Diagnostics for ${parsed.lagnaRasi.sanskritName}, Labha-Alabha, Proshita-Agamana Travelers, Jayaparajaya Contests, Roga Recovery, Lost Property, Rainfall & Svapna Dreams) in संस्कृत, हिन्दी & English."
            }
            "shatpanchashika_codex" -> {
                "Layer 1 Synthesis: Acharya Prithuyashas's Shatpanchashika (56 Verses across 7 Adhyayas: Shirshodaya vs. Prishthodaya Ascendants, Chara-Sthira-Dvisvabhava Gamagama, Paura vs. Yayi Victory, Return of Travelers, Recovery of Lost Articles & Garbha/Vivaha Horary) in संस्कृत, हिन्दी & English."
            }
            "tajika_nilakanthi_codex" -> {
                val vp = GlobalAstrologySuiteEngine.computeVarshaphal(parsed, java.time.LocalDate.now().year)
                "Layer 1 Synthesis: Acharya Nilakantha Daivajna's Tajika Nilakanthi (Sajnana & Varsha Tantra: Solar Return Varsha Lagna ${vp.varshaLagna.sanskritName}, Muntha in ${vp.munthaRasi.sanskritName} [H${vp.munthaHouseFromNatalLagna}], Panchavargiya Vishvabala, 4-Fold Harsha Bala, 16 Tajika Yogas [Ithasala, Kamboola, Nakta, Radda], Varsheshvara ${vp.varsheshwaraLord}, 50 Sahams & 360-Day Mudda/Patyayini Dashas) in संस्कृत, हिन्दी & English."
            }
            "hayanaratna_codex" -> {
                val vp = GlobalAstrologySuiteEngine.computeVarshaphal(parsed, java.time.LocalDate.now().year)
                val rem9 = if (vp.nativeAge % 9 == 0) 9 else (vp.nativeAge % 9)
                "Layer 1 Synthesis: Acharya Balabhadra Daivajna's Hayanaratna (8 Adhyayas: Dhruvanka Solar Return for Age ${vp.nativeAge}, Hadda Bounds, Dvadashavargiya & Panchavargiya Bala, 36 Kamboola Grades, Muthashila vs. Radda/Manau, Tri-Pataki Chakra [Mod-9=$rem9], 50 Sahams & 4 Annual Dashas [Mudda, Yogini, Patyayini, Hadda]) in संस्कृत, हिन्दी & English."
            }
            "karma_vipaka_samhita_codex" -> {
                val moonRow = parsed.grahas.firstOrNull { it.id == "moon" }
                "Layer 1 Synthesis: Karma Vipaka Samhita (Shiva-Parvati Dialogue across 27 Nakshatras × 4 Padas = 108 Nakshatra-Charanas: Past-Life Prarabdha Mirror for ${parsed.panchanga.nakshatra} Pada ${moonRow?.pada ?: 1} [${moonRow?.navamsaRasi?.sanskritName ?: parsed.navamsaLagnaRasi.sanskritName} Navamsa], Deity ${shastra.avakahada.nakshatraDeity}, Navagraha Prayashchitta & Anna-Vastra-Dipa-Vidya Dana Upayas) in संस्कृत, हिन्दी & English."
            }
            "vira_simhavaloka_codex" -> {
                "Layer 1 Synthesis: King Virasimhadeva's Vira Simhavaloka (1383 CE Triskandha Medical Jyotisha: Astrological 6th/8th/12th House Etiology, Karmavipaka Prayashchitta & Clinical Ayurvedic Chikitsa for Jvara, Pandu, Prameha, Vata-Vyadhi, Hridroga, Netraroga, Manasa-Roga, Santana & Achara Rasayana [${shastra.avakahada.nadi} Nadi, ${shastra.avakahada.tatva} Tatva]) in संस्कृत, हिन्दी & English."
            }
            "bhadrabahu_samhita_codex" -> {
                "Layer 1 Synthesis: Shrutakevali Acharya Bhadrabahu's Bhadrabahu Samhita (27 Adhyayas: Divya-Antariksha-Bhauma Utpata Portents, 195-Day Cloud Garbha & Vrishti-Vijnana Rainfall, 4-Fold Graha-Yuddha Planetary Wars, Arghakanda Commodity Cycles, Yatra Shakuna Victory & 14 Maha-Svapna Dream Timing) in संस्कृत, हिन्दी & English."
            }
            "yuga_purana_codex" -> {
                "Layer 1 Synthesis: Maharshi Vriddha Garga's Yuga Purana (115 Shlokas from Garga Samhita: Skanda-Shiva Dialogue on Krita-Treta-Dvapara-Kali Ages, 2,700-Year Saptarshi-Chara Cycle, Historical & Mundane Planetary Conjunctions, 12 Protected Sanctuaries & Tishya Surya-Chandra-Guru Renewal) in संस्कृत, हिन्दी & English."
            }
            "nirnayasindhu_codex" -> {
                "Layer 1 Synthesis: Acharya Kamalakara Bhatta's Nirnayasindhu (1612 CE, 3 Paricchedas: Tithi-Vedha & 5 Diurnal Windows [Pratah to Sayahna + Arunodaya/Pradosha/Nishitha], Dashami-Free Ekadashi, Ramanavami/Janmashtami/Navaratri/Dipavali, 16-Day Mahalaya Pitri-Paksha in Aparahna & 8th-Muhurta Kutapa Kala for Natal Tithi ${parsed.panchanga.tithi}) in संस्कृत, हिन्दी & English."
            }
            "deva_keralam_codex" -> {
                val activeMaha = parsed.dashas.firstOrNull { it.isCurrent } ?: parsed.dashas.firstOrNull()
                "Layer 1 Synthesis: Acharya Achyuta's Deva Keralam / Chandrakala Nadi (Selections: 150 Nadi-Amshas of 0°12' Arc in Chara/Sthira/Dvisvabhava Sequence for ${parsed.lagnaRasi.sanskritName} Lagna, Rasi-Tulya-Navamsa Projection & Precision Dasha-Gochara Trinal Timing for Active ${activeMaha?.lord ?: parsed.lagnaRasi.lord} Dasha) in संस्कृत, हिन्दी & English."
            }
            "ratna_jyotisha_sangraha_codex" -> {
                val rasi5 = RasiInfo.fromNumber(((parsed.lagnaRasi.number - 1 + 4) % 12) + 1)
                val rasi9 = RasiInfo.fromNumber(((parsed.lagnaRasi.number - 1 + 8) % 12) + 1)
                "Layer 1 Synthesis: Ratna Jyotisha Sangraha (Verses from 5 Classical Texts — Jataka Parijata, Brihat Samhita, Garuda Purana, Rasa Jala Nidhi & Bhavaprakasha: Navaratna Correspondences, 5 Gem Quality Tests vs. Flaws, 1st-5th-9th Trinal Gem Selection [${parsed.lagnaRasi.lord}, ${rasi5.lord}, ${rasi9.lord}], Metals/Fingers & Ayurvedic Upratnas) in संस्कृत, हिन्दी & English."
            }
            else -> "Layer 1 Classical & Global Synthesis active for this chart."
        }
    }
}
