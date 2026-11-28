package com.example.data.interpretation

import com.example.data.library.ClassicalKnowledgeLibrary
import com.example.data.model.GlobalAstrologySuiteEngine
import com.example.data.model.ParsedHoroscope
import com.example.data.model.RasiInfo
import com.example.data.model.ShastraRuleAndPredictionEngine
import com.example.data.model.VedicShastraEngine
import com.example.data.registry.AstrologyDataRegistry
import com.example.data.registry.RegistryValidationStatus
import com.example.data.tradition.AstrologyTraditionAdapter
import com.example.data.tradition.AstrologyTraditionRegistry
import com.example.data.tradition.TraditionCalculationStatus
import com.example.data.tradition.VedicJyotishAdapter
import java.time.Instant
import java.util.Locale

/**
 * Deterministic Steps 1–11 Evidence Dossier Builder.
 *
 * Strictly enforces:
 * - Zero fabricated planetary placements or guessed astronomical numbers.
 * - Strict tradition isolation (uses the selected [AstrologyTraditionAdapter] snapshot).
 * - Explicit surfacing of supporting factors, opposing factors, contradictions,
 *   and missing/unsupported calculations.
 * - Grounded classical/tradition rule list & allowed source references so the AI
 *   layer never invents Sanskrit verses or chapter numbers.
 */
object EvidencePipelineBuilder {

    fun buildDossier(
        parsed: ParsedHoroscope,
        traditionId: String,
        topic: InterpretationTopic,
        customQuestion: String? = null,
        evaluatedAtIso: String = Instant.now().toString()
    ): DeterministicEvidenceDossier {
        val adapter: AstrologyTraditionAdapter =
            AstrologyTraditionRegistry.getById(traditionId) ?: VedicJyotishAdapter
        val snapshot = adapter.evaluate(parsed)
        val registrySnapshot = AstrologyDataRegistry.buildSnapshot(parsed, evaluatedAtIso)
        val isVedicFamily = adapter.spec.zodiacSettings.zodiacType.startsWith("Sidereal") &&
            adapter.id != "western_sidereal"

        // STEP 1: Identify user's selected astrology tradition
        val step1Items = listOf(
            "Selected Tradition: ${adapter.spec.displayName} (${adapter.spec.nativeOrClassicalTitle})",
            "Zodiac Frame: ${adapter.spec.zodiacSettings.zodiacType} · ${adapter.spec.zodiacSettings.ayanamsaName}",
            "House System: ${adapter.spec.houseSystem.systemName} [${adapter.spec.houseSystem.status.shortLabel}]",
            "Aspect Paradigm: ${adapter.spec.aspectRules.paradigmName}",
            "Non-Conflation Guardrail: ${adapter.spec.interpretativeRules.synthesisGuardrail}"
        )

        // STEP 2: Retrieve verified chart data
        val verifiedPlanets = snapshot.planetaryPlacements.filter {
            it.status == TraditionCalculationStatus.VERIFIED
        }
        val missingPlanets = snapshot.planetaryPlacements.filter {
            it.status == TraditionCalculationStatus.MISSING_DATA || it.longitude360 == null
        }
        val verifiedRegistryCount = registrySnapshot.registryRecords.count {
            it.validationStatus == RegistryValidationStatus.AVAILABLE_VERIFIED
        }
        val approxRegistryCount = registrySnapshot.registryRecords.count {
            it.validationStatus == RegistryValidationStatus.AVAILABLE_UNVERIFIED
        }
        val missingOrUnsupportedRegistryCount = registrySnapshot.registryRecords.count {
            it.validationStatus == RegistryValidationStatus.MISSING_DATA ||
                it.validationStatus == RegistryValidationStatus.UNSUPPORTED_CALCULATION
        }
        val conflictRecords = registrySnapshot.registryRecords.filter {
            it.validationStatus == RegistryValidationStatus.CONFLICTING_SOURCES
        }

        val step2Items = buildList {
            add("Birth Input: ${parsed.request.date} ${parsed.request.time} · ${parsed.request.place} (${parsed.request.latitude}°, ${parsed.request.longitude}°, UTC${if (parsed.request.timezone >= 0) "+" else ""}${parsed.request.timezone})")
            add("Ascendant (${adapter.spec.displayName}): ${snapshot.ascendantSignName} ${snapshot.ascendantDegreeFormatted}")
            add("Verified Planetary Placements: ${verifiedPlanets.size}/${snapshot.planetaryPlacements.size} bodies")
            if (missingPlanets.isNotEmpty()) {
                add("Missing Numeric Longitudes: ${missingPlanets.joinToString(", ") { it.traditionPlanetName }} (treated as INSUFFICIENT DATA, never zero)")
            }
            add("Data Registry Coverage: $verifiedRegistryCount Verified · $approxRegistryCount Local Approx/Unverified · $missingOrUnsupportedRegistryCount Missing/Unsupported · ${conflictRecords.size} Source Conflict(s)")
        }

        // STEP 3: Identify relevant houses, lords, and planets
        val relevantHouseNumbers = if (isVedicFamily) topic.vedicHouses else topic.westernHouses
        val relevantCusps = snapshot.houseCusps.filter { it.houseNumber in relevantHouseNumbers }
        val relevantHousesAndLords = relevantCusps.map { cusp ->
            val occupants = snapshot.planetaryPlacements
                .filter { it.houseNumber == cusp.houseNumber }
                .joinToString(", ") { "${it.traditionPlanetName} (${it.formattedDegreeInSign})" }
                .ifBlank { "No occupying planets" }
            "House ${cusp.houseNumber}: ${cusp.signName ?: "Unavailable"} · Ruler/Lord: ${cusp.lordOrSignificator ?: "Unavailable"} · Occupants: $occupants [${cusp.status.shortLabel}]"
        }

        val relevantLordNames = relevantCusps.mapNotNull { it.lordOrSignificator }
            .flatMap { it.split("/") }
            .map { it.trim().lowercase() }
            .toSet()

        val relevantPlanetObjs = snapshot.planetaryPlacements.filter { p ->
            p.houseNumber in relevantHouseNumbers ||
                p.planetId in topic.naturalSignificators ||
                relevantLordNames.any { lord ->
                    p.planetId.equals(lord, ignoreCase = true) ||
                        p.traditionPlanetName.contains(lord, ignoreCase = true)
                }
        }.ifEmpty { snapshot.planetaryPlacements.take(5) }

        val relevantPlacements = relevantPlanetObjs.map { p ->
            val houseStr = p.houseNumber?.let { "H$it (${p.houseSystemLabel})" } ?: "House Unavailable"
            "${p.traditionPlanetName}: ${p.signName} ${p.formattedDegreeInSign} · $houseStr · ${p.motionOrDignityNote} [${p.status.shortLabel}]"
        }

        val step3Items = relevantHousesAndLords + relevantPlacements

        // STEP 4: Identify applicable dignity and strength conditions
        val vedicProfile = if (isVedicFamily) VedicShastraEngine.analyzeHoroscope(parsed) else null
        val dignityAndStrengthNotes = mutableListOf<String>()
        val supportingIndications = mutableListOf<String>()
        val opposingIndications = mutableListOf<String>()
        val contradictions = mutableListOf<String>()
        val missingOrUnsupportedFactors = mutableListOf<String>()

        if (isVedicFamily && vedicProfile != null) {
            relevantPlanetObjs.forEach { p ->
                val graha = parsed.grahas.firstOrNull { it.id.equals(p.planetId, ignoreCase = true) }
                val metric = vedicProfile.planetMetrics[p.planetId]
                if (graha != null) {
                    val dignityLabel = graha.dignity.ifBlank { "Neutral/Unclassified" }
                    val approxStrength = metric?.let {
                        "Local Heuristic Strength: ${it.shadbalaPercent}% (APPROXIMATE — classical 6-fold Parashari Shadbala is UNSUPPORTED)"
                    } ?: "Strength metric unavailable"
                    val flags = buildList {
                        if (graha.isRetrograde) add("Retrograde (Vakri)")
                        if (graha.isCombust) add("Combust (Asta)")
                        if (metric?.isVargottama == true) add("Vargottama (same sign D-1 & D-9)")
                        if (metric?.hasDigbala == true) add("Digbala (Directional Strength)")
                    }.joinToString(", ").ifBlank { "No special motion/combustion flag" }

                    dignityAndStrengthNotes.add("${p.traditionPlanetName}: Dignity=$dignityLabel · $flags · $approxStrength")

                    when {
                        dignityLabel.contains("Exalt", true) ||
                            dignityLabel.contains("Own", true) ||
                            dignityLabel.contains("Moola", true) -> {
                            supportingIndications.add("${p.traditionPlanetName} holds strong sign dignity ($dignityLabel) in ${p.signName} (H${p.houseNumber ?: "?"}).")
                        }
                        dignityLabel.contains("Debil", true) -> {
                            opposingIndications.add("${p.traditionPlanetName} is debilitated ($dignityLabel) in ${p.signName} (H${p.houseNumber ?: "?"}), reducing baseline ease of expression.")
                        }
                    }

                    if (graha.isCombust) {
                        opposingIndications.add("${p.traditionPlanetName} is flagged Combust (Asta) near the Sun, which traditionally strains outward clarity for its significations.")
                    }
                    if (metric?.isVargottama == true) {
                        supportingIndications.add("${p.traditionPlanetName} is Vargottama (${graha.rasi.sanskritName} in both D-1 and D-9), supporting continuity between outer placement and inner strength.")
                    }
                    if (metric?.hasDigbala == true) {
                        supportingIndications.add("${p.traditionPlanetName} attains directional strength (Digbala) in House ${graha.house}.")
                    }
                    if (p.houseNumber in listOf(6, 8, 12) && topic != InterpretationTopic.VITALITY_HEALTH) {
                        opposingIndications.add("${p.traditionPlanetName} occupies a Dusthana house (H${p.houseNumber}), indicating effort, friction, or indirect pathways.")
                    }
                }
            }
            missingOrUnsupportedFactors.add("Classical 6-fold Parashari Shadbala (Sthana, Dig, Kala, Cheshta, Naisargika, Drik Bala) is UNSUPPORTED; only a local heuristic index is available.")
            missingOrUnsupportedFactors.add("Classical Bhavabala (house strength) is UNSUPPORTED in the current calculation engine.")
        } else {
            // Western Tropical or Western Sidereal
            relevantPlanetObjs.forEach { p ->
                val angularity = when (p.houseNumber) {
                    1, 4, 7, 10 -> "Angular House (prominent expression)"
                    2, 5, 8, 11 -> "Succedent House (stabilizing)"
                    3, 6, 9, 12 -> "Cadent House (adaptive / less angular prominence)"
                    else -> "House placement unavailable"
                }
                dignityAndStrengthNotes.add("${p.traditionPlanetName} in ${p.signName}: ${p.motionOrDignityNote} · $angularity")
                if (p.houseNumber in listOf(1, 4, 7, 10)) {
                    supportingIndications.add("${p.traditionPlanetName} is angular in House ${p.houseNumber} (${p.houseSystemLabel}), increasing visibility for ${topic.title.lowercase()}.")
                }
                if (p.motionOrDignityNote.contains("Out-of-Sect", true) || p.motionOrDignityNote.contains("Retrograde", true)) {
                    opposingIndications.add("${p.traditionPlanetName} carries ${p.motionOrDignityNote}, indicating internalized expression or friction.")
                }
            }
        }

        // Check Phase 4 combustion source conflicts
        val combustionConflicts = registrySnapshot.retrogradeCombustionAudit.filter { it.hasCombustionConflict }
        combustionConflicts.forEach { audit ->
            contradictions.add(
                "Source Conflict (${audit.graha.name}): API combustion flag is ${audit.apiCombustFlag}, whereas ecliptic separation from Sun (${audit.angularDistanceFromSunDeg?.let { String.format(Locale.US, "%.2f°", it) } ?: "N/A"}) indicates longitude-derived combustion=${audit.longitudeDerivedCombust}. Raw API value was preserved without overwriting."
            )
        }

        // STEP 5: Identify relevant divisional chart evidence
        val divisionalEvidence = mutableListOf<String>()
        if (isVedicFamily) {
            // D-9 Navamsa is directly present on GrahaPosition
            val d9Notes = relevantPlanetObjs.mapNotNull { p ->
                val g = parsed.grahas.firstOrNull { it.id.equals(p.planetId, ignoreCase = true) }
                g?.let {
                    val d9Sign = it.navamsaRasi
                    val isDebilInD9 = isSimpleVedicDebilitated(it.id, d9Sign)
                    val isExaltInD9 = isSimpleVedicExalted(it.id, d9Sign)
                    val d1Strong = it.dignity.contains("Exalt", true) || it.dignity.contains("Own", true)
                    if (d1Strong && isDebilInD9) {
                        contradictions.add(
                            "D-1 vs D-9 Contradiction (${it.name}): Strong in D-1 (${it.dignity} in ${it.rasi.sanskritName}) but debilitated in D-9 Navamsa (${d9Sign.sanskritName}). Outer promise and inner/long-term consolidation point in opposite directions."
                        )
                    } else if (it.dignity.contains("Debil", true) && isExaltInD9) {
                        contradictions.add(
                            "D-1 vs D-9 Contradiction (${it.name}): Debilitated in D-1 (${it.rasi.sanskritName}) yet exalted in D-9 Navamsa (${d9Sign.sanskritName}), indicating mixed testimony (initial difficulty with potential later improvement)."
                        )
                    }
                    if (isExaltInD9) {
                        supportingIndications.add("${it.name} attains exaltation sign (${d9Sign.sanskritName}) in D-9 Navamsa.")
                    } else if (isDebilInD9) {
                        opposingIndications.add("${it.name} falls into its debilitation sign (${d9Sign.sanskritName}) in D-9 Navamsa.")
                    }
                    "D-9 Navamsa · ${it.name}: ${d9Sign.sanskritName} (${d9Sign.englishName})"
                }
            }
            divisionalEvidence.add("D-9 Navamsa Lagna: ${parsed.navamsaLagnaRasi.sanskritName} (${parsed.navamsaLagnaRasi.englishName}) [VERIFIED FACT]")
            divisionalEvidence.addAll(d9Notes)

            // Check additional requested Vargas (e.g., D-10, D-2, D-4, D-6) from API payload
            topic.keyVargaCodes.filter { it != "D-1" && it != "D-9" }.forEach { code ->
                val normalizedCode = code.replace("-", "").lowercase()
                val found = parsed.divisionalCharts.firstOrNull { chart ->
                    chart.code.replace("-", "").lowercase() == normalizedCode ||
                        chart.title.replace("-", "").replace(" ", "").lowercase().contains(normalizedCode)
                }
                if (found != null && found.grahas.isNotEmpty()) {
                    val sample = found.grahas.take(5).joinToString(", ") { g ->
                        "${g.name}=${g.rasi.sanskritName}"
                    }
                    divisionalEvidence.add("$code (${found.title} · Lagna ${found.lagnaRasi.sanskritName}): $sample [VERIFIED FACT]")
                } else {
                    divisionalEvidence.add("$code: Not returned in current API divisional payload [INSUFFICIENT DATA]")
                    missingOrUnsupportedFactors.add("Divisional chart $code is absent from the current API payload and is not guessed.")
                }
            }
        } else {
            divisionalEvidence.add("Vedic divisional charts (D-9, D-10, etc.) are intentionally excluded from ${adapter.spec.displayName} to preserve tradition isolation.")
            if (snapshot.interpretativeFindings.isNotEmpty()) {
                snapshot.interpretativeFindings.forEach { f ->
                    divisionalEvidence.add("${f.category}: ${f.title} — ${f.interpretativeStatement}")
                }
            }
        }

        // STEP 6: Evaluate applicable yogas / structural configurations
        val yogaOrConfigurationEvidence = mutableListOf<String>()
        if (isVedicFamily && vedicProfile != null) {
            val activeYogas = vedicProfile.classicalYogas.filter { !it.isDosha }
            val activeDoshas = vedicProfile.classicalYogas.filter { it.isDosha }
            if (activeYogas.isEmpty() && activeDoshas.isEmpty()) {
                yogaOrConfigurationEvidence.add("No major named Parashari yogas or doshas triggered by the deterministic yoga evaluator.")
            } else {
                activeYogas.take(6).forEach { y ->
                    yogaOrConfigurationEvidence.add("[SUPPORTING] ${y.name} (${y.sanskritCategory}): ${y.planetsInvolved} — ${y.effectSummary}")
                    supportingIndications.add("Active Yoga: ${y.name} (${y.planetsInvolved}) — ${y.effectSummary}")
                }
                activeDoshas.take(4).forEach { d ->
                    yogaOrConfigurationEvidence.add("[OPPOSING / CAUTION] ${d.name} (${d.sanskritCategory}): ${d.planetsInvolved} — ${d.effectSummary}")
                    opposingIndications.add("Active Caution/Dosha Check: ${d.name} (${d.planetsInvolved}) — ${d.effectSummary}")
                }
                if (activeYogas.isNotEmpty() && activeDoshas.isNotEmpty()) {
                    contradictions.add(
                        "Coexisting Constructive Yoga & Dosha Indications: ${activeYogas.first().name} operates alongside ${activeDoshas.first().name}; results are mixed rather than uniformly favorable or adverse."
                    )
                }
            }
        } else {
            val aspects = snapshot.evaluatedAspects
            if (aspects.isEmpty()) {
                yogaOrConfigurationEvidence.add("No tight Ptolemaic aspects found within configured orbs for the available bodies.")
            } else {
                aspects.take(8).forEach { asp ->
                    val isHard = asp.aspectName.contains("Square", true) || asp.aspectName.contains("Opposition", true)
                    val isHarmonic = asp.aspectName.contains("Trine", true) || asp.aspectName.contains("Sextile", true)
                    yogaOrConfigurationEvidence.add("${asp.fromPlanet} ${asp.aspectName} ${asp.toPlanet} (${asp.strengthOrOrbLabel}) [${asp.paradigm}]")
                    if (isHarmonic) {
                        supportingIndications.add("Harmonic aspect: ${asp.fromPlanet} ${asp.aspectName} ${asp.toPlanet} (${asp.strengthOrOrbLabel}).")
                    } else if (isHard) {
                        opposingIndications.add("Dynamic/challenging aspect: ${asp.fromPlanet} ${asp.aspectName} ${asp.toPlanet} (${asp.strengthOrOrbLabel}).")
                    }
                }
            }
        }

        // STEP 7: Evaluate Dasha and transit conditions where relevant (strictly tradition-scoped)
        val timingAndTransitEvidence = snapshot.evaluatedTimings.map { t ->
            if (t.activePeriodLabel != null) {
                "${t.techniqueName} [${t.status.label}]: ${t.activePeriodLabel}${t.dateRangeLabel?.let { " ($it)" } ?: ""} — ${t.note}"
            } else {
                "${t.techniqueName} [${t.status.label}]: Unavailable — ${t.note}"
            }
        }
        snapshot.unavailableCalculations.forEach { u ->
            missingOrUnsupportedFactors.add("${u.featureName} [${u.status.shortLabel}]: ${u.reason}")
        }

        if (isVedicFamily) {
            val activeMaha = parsed.dashas.firstOrNull { it.isCurrent } ?: parsed.dashas.firstOrNull()
            val lp = ShastraRuleAndPredictionEngine.computeLaghuParashariRules(parsed.lagnaRasi)
            if (activeMaha != null) {
                val lord = activeMaha.lord
                val isBenefic = lp.functionalBenefics.any { it.equals(lord, true) }
                val isMalefic = lp.functionalMalefics.any { it.equals(lord, true) }
                if (isBenefic) {
                    supportingIndications.add("Active Vimshottari Mahadasha lord ($lord) is classified as a functional benefic for ${parsed.lagnaRasi.sanskritName} Lagna (Laghu Parashari).")
                } else if (isMalefic) {
                    opposingIndications.add("Active Vimshottari Mahadasha lord ($lord) carries functional malefic lordship for ${parsed.lagnaRasi.sanskritName} Lagna (Laghu Parashari), requiring disciplined navigation.")
                }
                val gochara = GlobalAstrologySuiteEngine.computeLiveGochara(parsed)
                if (gochara.sadeSatiStatus.contains("Active", true) || gochara.sadeSatiStatus.contains("Peak", true)) {
                    opposingIndications.add("Approximate Gochara transit indicates ${gochara.sadeSatiStatus} (LOCAL APPROXIMATION, not Swiss Ephemeris).")
                }
            } else {
                missingOrUnsupportedFactors.add("Active Vimshottari Mahadasha period is missing in the parsed payload.")
            }
        }

        // STEP 8, 9, 10: Ensure contradictions are explicitly flagged when supporting & opposing both exist
        if (supportingIndications.isNotEmpty() && opposingIndications.isNotEmpty() && contradictions.isEmpty()) {
            contradictions.add(
                "Mixed Chart Testimony: ${supportingIndications.size} supporting indication(s) coexist with ${opposingIndications.size} opposing indication(s) for ${topic.title}; neither side cancels the other out."
            )
        }

        // STEP 11: Applicable classical or tradition-specific rules & allowed source references (anti-hallucination allowlist)
        val matchedClassicalCitations = if (isVedicFamily) {
            ClassicalKnowledgeLibrary.findCitationsForTopic(topic = topic, parsed = parsed, limit = 6)
        } else {
            emptyList()
        }

        val applicableClassicalRules = buildList {
            add("Primary Framework: ${adapter.spec.interpretativeRules.primaryFramework}")
            add("Dignity Model: ${adapter.spec.interpretativeRules.dignityModel}")
            add("House Signification Rule: ${adapter.spec.interpretativeRules.houseSignificationMethod}")
            if (isVedicFamily) {
                val lp = ShastraRuleAndPredictionEngine.computeLaghuParashariRules(parsed.lagnaRasi)
                add("Laghu Parashari (${parsed.lagnaRasi.sanskritName} Lagna): Functional Benefics = ${lp.functionalBenefics.joinToString(", ")}; Malefics = ${lp.functionalMalefics.joinToString(", ")}; Yogakaraka = ${lp.yogakarakaPlanet}.")
                vedicProfile?.classicalYogas?.take(5)?.forEach { y ->
                    add("Yoga Rule (${y.name} · ${y.sanskritCategory}): ${y.planetsInvolved} — ${y.effectSummary}")
                }
                matchedClassicalCitations.forEach { cit ->
                    add("Classical Library Citation ${cit.compactCitationLabel}: ${cit.titleEnglish} [${cit.authorityType.shortLabel}]")
                }
            } else {
                snapshot.interpretativeFindings.forEach { f ->
                    add("${f.category} (${f.title}): ${f.interpretativeStatement}")
                }
            }
        }

        val allowedSourceReferences = buildSet {
            addAll(adapter.spec.sourceReferences)
            if (isVedicFamily) {
                matchedClassicalCitations.forEach { cit ->
                    add(cit.compactCitationLabel)
                }
                vedicProfile?.classicalYogas?.forEach { y ->
                    if (y.sanskritCategory.isNotBlank()) add("${y.name} (${y.sanskritCategory})")
                }
            }
        }.toList()

        // 3-Axis Confidence & Uncertainty Baseline
        val calcConfidence = when {
            missingPlanets.isNotEmpty() || verifiedPlanets.isEmpty() -> ConfidenceLevel.LIMITED
            conflictRecords.isNotEmpty() -> ConfidenceLevel.MODERATE
            else -> ConfidenceLevel.HIGH
        }
        val calcRationale = when (calcConfidence) {
            ConfidenceLevel.HIGH ->
                "Primary planetary longitudes (${verifiedPlanets.size}/${snapshot.planetaryPlacements.size}) and Ascendant are verified from the ephemeris payload; ${missingOrUnsupportedFactors.size} secondary calculation(s) are explicitly marked unsupported or approximate."
            ConfidenceLevel.MODERATE ->
                "Primary longitudes are verified, but ${conflictRecords.size} source discrepancy/conflict(s) were detected and preserved transparently."
            else ->
                "One or more required planetary longitudes or chart factors are missing from the source payload (${missingPlanets.size} missing bodies)."
        }

        val interpConfidence = when {
            contradictions.size >= 2 -> ConfidenceLevel.LIMITED
            contradictions.isNotEmpty() || missingOrUnsupportedFactors.size >= 3 -> ConfidenceLevel.MODERATE
            else -> ConfidenceLevel.HIGH
        }
        val interpRationale = when (interpConfidence) {
            ConfidenceLevel.HIGH ->
                "Supporting indications align consistently within ${adapter.spec.displayName} rules with minimal internal contradiction."
            ConfidenceLevel.MODERATE ->
                "Chart contains mixed testimony (${supportingIndications.size} supporting vs ${opposingIndications.size} opposing factors) and/or relies on partial secondary metrics (e.g., unsupported classical Shadbala/Bhavabala)."
            else ->
                "Substantial conflicting chart indications (${contradictions.size} contradiction(s)) limit single-direction interpretative certainty; both sides must be weighed."
        }

        // Predictive uncertainty is ALWAYS at least Moderate/High in honest research astrology — never "Low/Certain"
        val hasVerifiedTiming = snapshot.evaluatedTimings.any { it.status == TraditionCalculationStatus.VERIFIED }
        val predUncertainty = if (hasVerifiedTiming && contradictions.isEmpty()) {
            ConfidenceLevel.MODERATE
        } else {
            ConfidenceLevel.HIGH
        }
        val predRationale = buildString {
            append("Astrological timing indicates thematic tendencies rather than guaranteed future events. ")
            if (!hasVerifiedTiming) {
                append("Key timing engines for ${adapter.spec.displayName} are currently unsupported in this build. ")
            }
            append("Exact outcomes also depend on birth-time accuracy (even a few minutes can shift divisional charts or cusps), personal decisions, and external real-world context.")
        }

        val baselineConfidence = ConfidenceUncertaintyProfile(
            calculationConfidence = calcConfidence,
            calculationConfidenceRationale = calcRationale,
            interpretativeConfidence = interpConfidence,
            interpretativeConfidenceRationale = interpRationale,
            predictiveUncertainty = predUncertainty,
            predictiveUncertaintyRationale = predRationale
        )

        val steps1To11 = listOf(
            PipelineStepTrace(
                stepNumber = 1,
                title = "Identify Selected Astrology Tradition",
                category = InterpretationResultCategory.VERIFIED_FACT,
                summary = "${adapter.spec.displayName} · ${adapter.spec.zodiacSettings.zodiacType} · ${adapter.spec.houseSystem.systemName}",
                items = step1Items
            ),
            PipelineStepTrace(
                stepNumber = 2,
                title = "Retrieve Verified Chart Data",
                category = if (missingPlanets.isEmpty()) InterpretationResultCategory.VERIFIED_FACT else InterpretationResultCategory.INSUFFICIENT_DATA,
                summary = "Ascendant ${snapshot.ascendantSignName} ${snapshot.ascendantDegreeFormatted} · ${verifiedPlanets.size}/${snapshot.planetaryPlacements.size} bodies verified",
                items = step2Items
            ),
            PipelineStepTrace(
                stepNumber = 3,
                title = "Identify Relevant Houses, Lords & Planets",
                category = InterpretationResultCategory.VERIFIED_FACT,
                summary = "Houses ${relevantHouseNumbers.joinToString(", ") { "H$it" }} · ${relevantPlanetObjs.size} relevant planet(s) selected for ${topic.title}",
                items = step3Items
            ),
            PipelineStepTrace(
                stepNumber = 4,
                title = "Identify Dignity & Strength Conditions",
                category = if (isVedicFamily) InterpretationResultCategory.UNVERIFIED else InterpretationResultCategory.VERIFIED_FACT,
                summary = if (isVedicFamily) {
                    "Verified sign dignity & motion flags; local strength index marked approximate (6-fold Shadbala unsupported)"
                } else {
                    "Evaluated angularity, sect, and motion status for ${relevantPlanetObjs.size} bodies"
                },
                items = dignityAndStrengthNotes.ifEmpty { listOf("No dignity records available.") }
            ),
            PipelineStepTrace(
                stepNumber = 5,
                title = "Identify Relevant Divisional / Structural Evidence",
                category = if (divisionalEvidence.any { it.contains("INSUFFICIENT DATA") }) {
                    InterpretationResultCategory.INSUFFICIENT_DATA
                } else {
                    InterpretationResultCategory.VERIFIED_FACT
                },
                summary = if (isVedicFamily) {
                    "Checked D-9 Navamsa and topic Vargas (${topic.keyVargaCodes.joinToString(", ")})"
                } else {
                    "Evaluated tradition-specific structural factors (Vedic Vargas excluded)"
                },
                items = divisionalEvidence
            ),
            PipelineStepTrace(
                stepNumber = 6,
                title = "Evaluate Applicable Yogas / Aspect Configurations",
                category = InterpretationResultCategory.CLASSICAL_RULE,
                summary = "${yogaOrConfigurationEvidence.size} evaluated structural rule / aspect factor(s)",
                items = yogaOrConfigurationEvidence
            ),
            PipelineStepTrace(
                stepNumber = 7,
                title = "Evaluate Dasha / Timing & Transit Conditions",
                category = if (hasVerifiedTiming) InterpretationResultCategory.VERIFIED_FACT else InterpretationResultCategory.INSUFFICIENT_DATA,
                summary = "${snapshot.evaluatedTimings.count { it.status == TraditionCalculationStatus.VERIFIED }} verified · ${snapshot.evaluatedTimings.count { it.status == TraditionCalculationStatus.UNSUPPORTED }} unsupported timing layer(s)",
                items = timingAndTransitEvidence
            ),
            PipelineStepTrace(
                stepNumber = 8,
                title = "Identify Supporting Indications",
                category = if (supportingIndications.isNotEmpty()) InterpretationResultCategory.SUPPORTING_INDICATION else InterpretationResultCategory.INSUFFICIENT_DATA,
                summary = "${supportingIndications.size} verified supporting indication(s) found",
                items = supportingIndications.ifEmpty { listOf("No clearly dominant supporting indications detected for the selected focus.") }
            ),
            PipelineStepTrace(
                stepNumber = 9,
                title = "Identify Opposing Indications",
                category = if (opposingIndications.isNotEmpty()) InterpretationResultCategory.OPPOSING_INDICATION else InterpretationResultCategory.VERIFIED_FACT,
                summary = "${opposingIndications.size} verified opposing or constraining indication(s) found",
                items = opposingIndications.ifEmpty { listOf("No acute opposing or affliction flags detected among the primary topic indicators.") }
            ),
            PipelineStepTrace(
                stepNumber = 10,
                title = "Identify Contradictions",
                category = if (contradictions.isNotEmpty()) InterpretationResultCategory.MIXED_INDICATION else InterpretationResultCategory.VERIFIED_FACT,
                summary = if (contradictions.isNotEmpty()) {
                    "${contradictions.size} contradiction / mixed-testimony tension(s) surfaced explicitly"
                } else {
                    "No major internal contradictions detected among available factors"
                },
                items = contradictions.ifEmpty { listOf("Available supporting and opposing signals do not exhibit a sharp structural contradiction.") }
            ),
            PipelineStepTrace(
                stepNumber = 11,
                title = "Apply Tradition-Specific & Classical Rules",
                category = InterpretationResultCategory.CLASSICAL_RULE,
                summary = "${applicableClassicalRules.size} rule(s) anchored to ${allowedSourceReferences.size} grounded source reference(s)",
                items = applicableClassicalRules + listOf("Allowed Source References: ${allowedSourceReferences.joinToString("; ")}")
            )
        )

        return DeterministicEvidenceDossier(
            traditionId = adapter.id,
            traditionName = adapter.spec.displayName,
            traditionSnapshot = snapshot,
            topic = topic,
            customQuestion = customQuestion?.takeIf { it.isNotBlank() },
            evaluatedAtIso = evaluatedAtIso,
            steps1To11 = steps1To11,
            relevantPlacements = relevantPlacements,
            relevantHousesAndLords = relevantHousesAndLords,
            dignityAndStrengthNotes = dignityAndStrengthNotes,
            divisionalEvidence = divisionalEvidence,
            yogaOrConfigurationEvidence = yogaOrConfigurationEvidence,
            timingAndTransitEvidence = timingAndTransitEvidence,
            supportingIndications = supportingIndications,
            opposingIndications = opposingIndications,
            contradictions = contradictions,
            applicableClassicalRules = applicableClassicalRules,
            allowedSourceReferences = allowedSourceReferences,
            missingOrUnsupportedFactors = missingOrUnsupportedFactors.distinct(),
            baselineConfidence = baselineConfidence,
            verifiedMetricCount = verifiedRegistryCount,
            approximateMetricCount = approxRegistryCount,
            missingOrUnsupportedCount = missingOrUnsupportedRegistryCount
        )
    }

    /**
     * Constructs the strictly grounded prompt for Firebase AI Logic (`gemini-3.8-flash`).
     */
    fun buildGroundedAiPrompt(
        dossier: DeterministicEvidenceDossier,
        languageInstruction: String,
        languageDisplayLabel: String
    ): String {
        val sb = StringBuilder()
        sb.appendLine("You are the AV-HORA Phase 6 Evidence-Based Astrology Interpretation Engine.")
        sb.appendLine("LANGUAGE INSTRUCTION: $languageInstruction (Output language: $languageDisplayLabel)")
        sb.appendLine()
        sb.appendLine("CRITICAL INTEGRITY & SCHOLARLY RULES (NON-NEGOTIABLE):")
        sb.appendLine("1. NEVER invent, guess, or calculate missing planetary longitudes, signs, houses, divisional placements, or timing periods.")
        sb.appendLine("2. ONLY use the verified chart facts, rules, and timing periods supplied in the Grounded Dossier below.")
        sb.appendLine("3. NEVER invent classical Sanskrit verses, Devanagari shlokas, or chapter/verse numbers (e.g., do NOT write 'BPHS Ch. 24 v. 12' unless that exact reference appears in ALLOWED SOURCE REFERENCES).")
        sb.appendLine("4. NEVER promise guaranteed future events, fixed dates of fate, or deterministic outcomes.")
        sb.appendLine("5. Use direct, calm, honest analytical language. Do NOT exaggerate positive results and do NOT exaggerate negative results.")
        sb.appendLine("6. If the evidence is contradictory or mixed, explicitly state that it is contradictory and assign category 'MIXED INDICATION'.")
        sb.appendLine("7. If a required calculation is missing or unsupported, explicitly state 'INSUFFICIENT DATA' and explain the limitation.")
        sb.appendLine("8. Strictly separate Calculation Confidence, Interpretative Confidence, and Predictive Uncertainty.")
        sb.appendLine("9. Stay strictly inside the selected tradition (${dossier.traditionName}). NEVER apply Vedic Dasha to Western traditions or Western Progressions to Vedic traditions.")
        sb.appendLine("10. Use ONLY these 8 exact result categories: VERIFIED FACT, CLASSICAL RULE, SUPPORTING INDICATION, OPPOSING INDICATION, MIXED INDICATION, INTERPRETATIVE CONCLUSION, INSUFFICIENT DATA, UNVERIFIED.")
        sb.appendLine()
        sb.appendLine("=== RESEARCH INQUIRY ===")
        sb.appendLine("Tradition: ${dossier.traditionName} (${dossier.traditionId})")
        sb.appendLine("Focus Topic: ${dossier.topic.title} — ${dossier.topic.subtitle}")
        dossier.customQuestion?.let { sb.appendLine("User Specific Question: $it") }
        sb.appendLine()
        sb.appendLine("=== DETERMINISTIC PIPELINE STEPS 1–11 (SOLE GROUND TRUTH) ===")
        dossier.steps1To11.forEach { step ->
            sb.appendLine("STEP ${step.stepNumber}: ${step.title} [${step.category.displayLabel}]")
            sb.appendLine("Summary: ${step.summary}")
            step.items.forEach { item -> sb.appendLine("  - $item") }
        }
        sb.appendLine()
        sb.appendLine("=== ALLOWED SOURCE REFERENCES (CITE ONLY FROM THIS LIST) ===")
        dossier.allowedSourceReferences.forEach { ref -> sb.appendLine("  - $ref") }
        sb.appendLine()
        sb.appendLine("=== MISSING OR UNSUPPORTED CALCULATIONS (MUST NOT BE FABRICATED) ===")
        if (dossier.missingOrUnsupportedFactors.isEmpty()) {
            sb.appendLine("  - None reported for primary indicators.")
        } else {
            dossier.missingOrUnsupportedFactors.forEach { m -> sb.appendLine("  - $m") }
        }
        sb.appendLine()
        sb.appendLine("=== BASELINE 3-AXIS CONFIDENCE & UNCERTAINTY ===")
        sb.appendLine("- Calculation Confidence: ${dossier.baselineConfidence.calculationConfidence.label} — ${dossier.baselineConfidence.calculationConfidenceRationale}")
        sb.appendLine("- Interpretative Confidence: ${dossier.baselineConfidence.interpretativeConfidence.label} — ${dossier.baselineConfidence.interpretativeConfidenceRationale}")
        sb.appendLine("- Predictive Uncertainty: ${dossier.baselineConfidence.predictiveUncertainty.label} — ${dossier.baselineConfidence.predictiveUncertaintyRationale}")
        sb.appendLine()
        sb.appendLine("TASK: Execute STEP 12 (Generate Reasoned Conclusions). Produce 3 to 5 distinct, rigorous conclusions directly answering the Focus Topic (and User Specific Question if provided). Every single conclusion MUST include its complete 8-part evidence panel grounded strictly in the dossier above.")
        return sb.toString()
    }

    private fun isSimpleVedicExalted(planetId: String, rasi: RasiInfo): Boolean = when (planetId.lowercase()) {
        "sun" -> rasi == RasiInfo.ARIES
        "moon" -> rasi == RasiInfo.TAURUS
        "mars" -> rasi == RasiInfo.CAPRICORN
        "mercury" -> rasi == RasiInfo.VIRGO
        "jupiter" -> rasi == RasiInfo.CANCER
        "venus" -> rasi == RasiInfo.PISCES
        "saturn" -> rasi == RasiInfo.LIBRA
        else -> false
    }

    private fun isSimpleVedicDebilitated(planetId: String, rasi: RasiInfo): Boolean = when (planetId.lowercase()) {
        "sun" -> rasi == RasiInfo.LIBRA
        "moon" -> rasi == RasiInfo.SCORPIO
        "mars" -> rasi == RasiInfo.CANCER
        "mercury" -> rasi == RasiInfo.PISCES
        "jupiter" -> rasi == RasiInfo.CAPRICORN
        "venus" -> rasi == RasiInfo.VIRGO
        "saturn" -> rasi == RasiInfo.ARIES
        else -> false
    }
}
