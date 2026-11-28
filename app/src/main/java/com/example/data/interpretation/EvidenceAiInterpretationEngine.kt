package com.example.data.interpretation

import com.google.firebase.ai.type.Schema
import com.squareup.moshi.Moshi
import com.squareup.moshi.Types

/**
 * Firebase AI Logic Structured JSON Schema & Post-Generation Integrity Validator
 * for AV-HORA Phase 6 (Step 12: Reasoned Conclusions & 8-Part Evidence Panels).
 *
 * Uses `Schema.obj(...)` (strictly Kotlin SDK compliant) with `responseMimeType = "application/json"`,
 * parses raw JSON directly via Moshi without regex/fence stripping, and validates every conclusion
 * against the deterministic Steps 1–11 dossier.
 */
object EvidenceAiInterpretationEngine {

    private val ALLOWED_CATEGORIES = InterpretationResultCategory.entries.map { it.displayLabel }
    private val CONFIDENCE_LEVELS = ConfidenceLevel.entries.map { it.label }

    private val mapAdapter by lazy {
        val moshi = Moshi.Builder().build()
        val type = Types.newParameterizedType(Map::class.java, String::class.java, Any::class.java)
        moshi.adapter<Map<String, Any?>>(type)
    }

    /**
     * Strict structured JSON schema for Firebase AI Logic (`gemini-3.8-flash`).
     */
    fun buildResponseSchema(): Schema {
        val evidencePanelSchema = Schema.obj(
            properties = mapOf(
                "relevantPlanetaryPlacements" to Schema.array(
                    items = Schema.string(),
                    description = "Exact planetary placements copied from the verified dossier (never invented)."
                ),
                "relevantHousesAndLords" to Schema.array(
                    items = Schema.string(),
                    description = "Relevant houses, rulers/lords, and occupants from the dossier."
                ),
                "supportingFactors" to Schema.array(
                    items = Schema.string(),
                    description = "Verified factors supporting this conclusion."
                ),
                "opposingFactors" to Schema.array(
                    items = Schema.string(),
                    description = "Verified factors opposing, delaying, or complicating this conclusion."
                ),
                "applicableClassicalRules" to Schema.array(
                    items = Schema.string(),
                    description = "Classical or tradition-specific rules from the dossier applied to reach this conclusion."
                ),
                "sourceReferences" to Schema.array(
                    items = Schema.string(),
                    description = "References copied ONLY from ALLOWED SOURCE REFERENCES. Never invent Sanskrit verses or chapter/shloka numbers."
                ),
                "interpretativeLimitations" to Schema.array(
                    items = Schema.string(),
                    description = "Missing data, unsupported calculations, approximate metrics, or birth-time sensitivities affecting this conclusion."
                ),
                "calculationConfidence" to Schema.enumeration(
                    values = CONFIDENCE_LEVELS,
                    description = "Confidence in the astronomical/ephemeris numbers only."
                ),
                "calculationConfidenceRationale" to Schema.string(
                    description = "Why calculation confidence has this rating."
                ),
                "interpretativeConfidence" to Schema.enumeration(
                    values = CONFIDENCE_LEVELS,
                    description = "Confidence in the astrological rule synthesis (lower when signals are contradictory)."
                ),
                "interpretativeConfidenceRationale" to Schema.string(
                    description = "Why interpretative confidence has this rating."
                ),
                "predictiveUncertainty" to Schema.enumeration(
                    values = CONFIDENCE_LEVELS,
                    description = "Uncertainty about real-world future outcomes (never guarantee future events)."
                ),
                "predictiveUncertaintyRationale" to Schema.string(
                    description = "Honest explanation of predictive uncertainty and non-deterministic limits."
                )
            )
        )

        val conclusionSchema = Schema.obj(
            properties = mapOf(
                "category" to Schema.enumeration(
                    values = ALLOWED_CATEGORIES,
                    description = "Exact result category for this finding."
                ),
                "title" to Schema.string(
                    description = "Direct, non-exaggerated analytical title."
                ),
                "statement" to Schema.string(
                    description = "Direct, honest reasoned conclusion grounded in the dossier. Never promise future events; state contradictions plainly."
                ),
                "hasExplicitContradiction" to Schema.boolean(
                    description = "True when supporting and opposing testimony genuinely conflict."
                ),
                "evidencePanel" to evidencePanelSchema
            )
        )

        return Schema.obj(
            properties = mapOf(
                "executiveSummary" to Schema.string(
                    description = "Concise, balanced, direct summary of the evidence-based interpretation without hype or guaranteed predictions."
                ),
                "overallCategory" to Schema.enumeration(
                    values = ALLOWED_CATEGORIES,
                    description = "Overall classification (use MIXED INDICATION if evidence is contradictory, or INSUFFICIENT DATA if core inputs are missing)."
                ),
                "contradictionNotice" to Schema.string(
                    description = "Explicit plain-language statement if the chart evidence is contradictory; empty string if no major contradiction exists."
                ),
                "step12Summary" to Schema.string(
                    description = "One-sentence summary of Step 12 reasoned synthesis."
                ),
                "methodologicalLimitations" to Schema.array(
                    items = Schema.string(),
                    description = "Overall calculation gaps, unsupported systems, and predictive boundaries."
                ),
                "conclusions" to Schema.array(
                    items = conclusionSchema,
                    description = "3 to 5 evidence-backed conclusions, each with its full 8-part evidence panel."
                )
            )
        )
    }

    /**
     * Parses raw structured JSON directly via Moshi (no markdown fence stripping)
     * and runs post-generation integrity auditing against the deterministic dossier.
     */
    fun parseAndValidateJsonResponse(
        dossier: DeterministicEvidenceDossier,
        rawJson: String,
        languageLabel: String
    ): EvidenceInterpretationReport {
        val root = mapAdapter.fromJson(rawJson)
            ?: throw IllegalStateException("Structured interpretation JSON decoded to null.")
        val auditNotes = mutableListOf<String>()

        val executiveSummary = readString(root, "executiveSummary")
            .ifBlank { "Evidence-based synthesis completed for ${dossier.topic.title} under ${dossier.traditionName}." }
        val overallCategory = InterpretationResultCategory.fromWireLabel(readString(root, "overallCategory"))
        val contradictionNoticeRaw = readString(root, "contradictionNotice")
        val contradictionNotice = when {
            contradictionNoticeRaw.isNotBlank() -> contradictionNoticeRaw
            dossier.contradictions.isNotEmpty() ->
                "Contradictory chart testimony detected: ${dossier.contradictions.first()}"
            else -> null
        }

        val step12Summary = readString(root, "step12Summary")
            .ifBlank { "Synthesized ${dossier.traditionName} evidence into categorized conclusions without guaranteeing future outcomes." }

        val methodologicalLimitations = buildList {
            addAll(readStringList(root["methodologicalLimitations"]))
            dossier.missingOrUnsupportedFactors.forEach { missing ->
                if (none { it.equals(missing, ignoreCase = true) }) add(missing)
            }
        }

        val rawConclusions = (root["conclusions"] as? List<*>).orEmpty()
        val parsedConclusions = mutableListOf<EvidenceBasedConclusion>()

        rawConclusions.forEachIndexed { i, rawItem ->
            val obj = readObjectMap(rawItem) ?: return@forEachIndexed
            val rawCategory = InterpretationResultCategory.fromWireLabel(readString(obj, "category"))
            val title = readString(obj, "title").ifBlank { "Analytical Conclusion ${i + 1}" }
            val statement = readString(obj, "statement")
            val hasContradiction = readBoolean(obj, "hasExplicitContradiction") ||
                rawCategory == InterpretationResultCategory.MIXED_INDICATION

            // Integrity check 1: Detect deterministic future promises
            if (containsGuaranteedFuturePromise(statement)) {
                auditNotes.add("Guardrail Audit: Conclusion '$title' contained deterministic phrasing; interpret strictly as probabilistic tendency, never a guaranteed event.")
            }

            // Integrity check 2: Detect fabricated verse/shloka citations not present in allowlist
            val panelObj = readObjectMap(obj["evidencePanel"]).orEmpty()
            val rawSources = readStringList(panelObj["sourceReferences"])
            val validatedSources = validateSourceReferences(
                rawSources = rawSources,
                allowedSources = dossier.allowedSourceReferences,
                conclusionTitle = title,
                auditNotes = auditNotes
            )

            val placements = readStringList(panelObj["relevantPlanetaryPlacements"])
                .ifEmpty { dossier.relevantPlacements.take(4) }
            val housesAndLords = readStringList(panelObj["relevantHousesAndLords"])
                .ifEmpty { dossier.relevantHousesAndLords.take(4) }
            val supporting = readStringList(panelObj["supportingFactors"])
                .ifEmpty { dossier.supportingIndications.take(3).ifEmpty { listOf("No dominant supporting factor recorded.") } }
            val opposing = readStringList(panelObj["opposingFactors"])
                .ifEmpty { dossier.opposingIndications.take(3).ifEmpty { listOf("No acute opposing factor recorded.") } }
            val rules = readStringList(panelObj["applicableClassicalRules"])
                .ifEmpty { dossier.applicableClassicalRules.take(3) }
            val limitations = readStringList(panelObj["interpretativeLimitations"])
                .ifEmpty { dossier.missingOrUnsupportedFactors.take(3).ifEmpty { listOf("Birth-time accuracy and non-astrological life factors limit predictive precision.") } }

            val calcConf = parseConfidenceLevel(
                readString(panelObj, "calculationConfidence"),
                fallback = dossier.baselineConfidence.calculationConfidence
            )
            val interpConf = parseConfidenceLevel(
                readString(panelObj, "interpretativeConfidence"),
                fallback = dossier.baselineConfidence.interpretativeConfidence
            )
            // Predictive uncertainty is never allowed to be "Low" (guaranteed certainty)
            val rawPredUnc = parseConfidenceLevel(
                readString(panelObj, "predictiveUncertainty"),
                fallback = dossier.baselineConfidence.predictiveUncertainty
            )
            val clampedPredUnc = if (rawPredUnc == ConfidenceLevel.LOW) {
                auditNotes.add("Guardrail Audit: Predictive uncertainty for '$title' elevated from Low to Moderate to preserve non-deterministic honesty.")
                ConfidenceLevel.MODERATE
            } else {
                rawPredUnc
            }

            val confidenceProfile = ConfidenceUncertaintyProfile(
                calculationConfidence = calcConf,
                calculationConfidenceRationale = readString(panelObj, "calculationConfidenceRationale")
                    .ifBlank { dossier.baselineConfidence.calculationConfidenceRationale },
                interpretativeConfidence = interpConf,
                interpretativeConfidenceRationale = readString(panelObj, "interpretativeConfidenceRationale")
                    .ifBlank { dossier.baselineConfidence.interpretativeConfidenceRationale },
                predictiveUncertainty = clampedPredUnc,
                predictiveUncertaintyRationale = readString(panelObj, "predictiveUncertaintyRationale")
                    .ifBlank { dossier.baselineConfidence.predictiveUncertaintyRationale }
            )

            parsedConclusions.add(
                EvidenceBasedConclusion(
                    id = "conclusion_${i + 1}",
                    category = rawCategory,
                    title = title,
                    statement = statement.ifBlank { "Insufficient grounded evidence to state a definitive conclusion." },
                    hasExplicitContradiction = hasContradiction,
                    evidencePanel = ConclusionEvidencePanel(
                        relevantPlanetaryPlacements = placements,
                        relevantHousesAndLords = housesAndLords,
                        supportingFactors = supporting,
                        opposingFactors = opposing,
                        applicableClassicalRules = rules,
                        sourceReferences = validatedSources,
                        interpretativeLimitations = limitations,
                        confidenceAndUncertainty = confidenceProfile
                    )
                )
            )
        }

        if (auditNotes.isEmpty()) {
            auditNotes.add("Integrity Check Passed: All ${parsedConclusions.size} conclusions passed source-reference allowlist and non-promissory uncertainty validation.")
        }

        val step12Trace = PipelineStepTrace(
            stepNumber = 12,
            title = "Generate Reasoned Conclusion (AI Synthesis)",
            category = overallCategory,
            summary = step12Summary,
            items = parsedConclusions.map { "[${it.category.displayLabel}] ${it.title}" }
        )

        return EvidenceInterpretationReport(
            dossier = dossier,
            languageLabel = languageLabel,
            executiveSummary = executiveSummary,
            overallCategory = overallCategory,
            contradictionNotice = contradictionNotice,
            allTwelveSteps = dossier.steps1To11 + step12Trace,
            conclusions = parsedConclusions,
            confidenceProfile = dossier.baselineConfidence,
            methodologicalLimitations = methodologicalLimitations,
            integrityAuditNotes = auditNotes
        )
    }

    private fun readString(map: Map<String, Any?>, key: String): String =
        (map[key] as? String)?.trim().orEmpty()

    private fun readBoolean(map: Map<String, Any?>, key: String): Boolean =
        when (val v = map[key]) {
            is Boolean -> v
            is String -> v.equals("true", ignoreCase = true)
            else -> false
        }

    private fun readObjectMap(value: Any?): Map<String, Any?>? {
        val raw = value as? Map<*, *> ?: return null
        return buildMap {
            raw.forEach { (k, v) ->
                if (k is String) put(k, v)
            }
        }
    }

    private fun readStringList(value: Any?): List<String> {
        val list = value as? List<*> ?: return emptyList()
        return list.mapNotNull { (it as? String)?.trim()?.takeIf { s -> s.isNotEmpty() } }
    }

    private fun parseConfidenceLevel(raw: String?, fallback: ConfidenceLevel): ConfidenceLevel {
        if (raw.isNullOrBlank()) return fallback
        return ConfidenceLevel.entries.firstOrNull {
            it.label.equals(raw.trim(), ignoreCase = true) || it.name.equals(raw.trim(), ignoreCase = true)
        } ?: fallback
    }

    private val VERSE_CITATION_REGEX = Regex(
        pattern = """(?i)\b(ch(?:apter)?\.?\s*\d+|adhyaya\s*\d+|shloka\s*\d+|verse\s*\d+|v\.\s*\d+|\d+:\d+)\b"""
    )

    private val PROMISE_PHRASE_REGEX = Regex(
        pattern = """(?i)\b(will definitely happen|guaranteed to happen|100% certain|inevitably will|destined without fail)\b"""
    )

    private fun containsGuaranteedFuturePromise(text: String): Boolean =
        PROMISE_PHRASE_REGEX.containsMatchIn(text)

    /**
     * Prevents hallucinated Sanskrit verse or chapter references.
     * Any reference not grounded in [allowedSources] that looks like a specific verse/chapter
     * citation is stripped and logged in [auditNotes].
     */
    private fun validateSourceReferences(
        rawSources: List<String>,
        allowedSources: List<String>,
        conclusionTitle: String,
        auditNotes: MutableList<String>
    ): List<String> {
        if (rawSources.isEmpty()) {
            return allowedSources.take(2).ifEmpty { listOf("No external classical citation available.") }
        }
        val validated = mutableListOf<String>()
        rawSources.forEach { ref ->
            val matchesAllowlist = allowedSources.any { allowed ->
                allowed.equals(ref, ignoreCase = true) ||
                    allowed.contains(ref, ignoreCase = true) ||
                    ref.contains(allowed, ignoreCase = true)
            }
            when {
                matchesAllowlist -> validated.add(ref)
                VERSE_CITATION_REGEX.containsMatchIn(ref) -> {
                    auditNotes.add(
                        "Anti-Hallucination Guard: Removed unverified verse/chapter reference '$ref' from '$conclusionTitle' because it was not in the verified dossier."
                    )
                }
                else -> {
                    validated.add("$ref [UNVERIFIED — outside primary tradition allowlist]")
                }
            }
        }
        return validated.ifEmpty { allowedSources.take(2) }
    }
}
