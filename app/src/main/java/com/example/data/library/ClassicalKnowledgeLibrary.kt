package com.example.data.library

import com.example.data.interpretation.InterpretationTopic
import com.example.data.model.BphsCanonicalCorpus
import com.example.data.model.JatakaParijataCanonicalCorpus
import com.example.data.model.ParsedHoroscope
import com.example.data.model.PhaladeepikaCanonicalCorpus
import com.example.data.model.RasiInfo
import com.example.data.model.SaravaliCanonicalCorpus
import com.example.data.model.ShastraChartMatchEvaluator
import com.example.data.model.ShastraRuleAndPredictionEngine
import com.example.data.model.UttaraKalamritaCanonicalCorpus
import com.example.data.model.VedicShastraEngine
import com.example.data.registry.AstrologyDataRegistry
import java.util.Locale

/**
 * AV-HORA — PHASE 7: CLASSICAL ASTROLOGY KNOWLEDGE LIBRARY & CITATION SYSTEM.
 *
 * Indexes the 6 prioritized classical works honestly from actual bundled corpora:
 * 1. Phaladeepika (Mantreshwara)
 * 2. Brihat Parashara Hora Shastra (Parashara)
 * 3. Brihat Jataka (Varahamihira) — explicitly declared NO VERIFIED SOURCE LOADED (zero invented verses!)
 * 4. Saravali (Kalyanavarma)
 * 5. Jataka Parijata (Vaidyanatha Dikshita)
 * 6. Uttara Kalamrita (Kalidasa)
 *
 * Strictly enforces:
 * - Never invents a verse, translation, edition, translator, or page number.
 * - Explicitly distinguishes traditional textual extracts from modern commentary.
 * - Evaluates verses against live birth charts using the 6-step classical application protocol.
 */
object ClassicalKnowledgeLibrary {

    private val allRecordsCache: List<ClassicalVerseRecord> by lazy {
        buildUnifiedCatalog()
    }

    private val recordsByCitationId: Map<String, ClassicalVerseRecord> by lazy {
        allRecordsCache.associateBy { it.citationId }
    }

    fun allRecords(): List<ClassicalVerseRecord> = allRecordsCache

    fun getByCitationId(citationId: String): ClassicalVerseRecord? = recordsByCitationId[citationId]

    fun getBookSummaries(): List<ClassicalBookCatalogSummary> {
        return ClassicalBookId.entries
            .sortedBy { it.priorityRank }
            .map { bookId ->
                val records = allRecordsCache.filter { it.bookId == bookId }
                if (records.isEmpty()) {
                    ClassicalBookCatalogSummary(
                        bookId = bookId,
                        recordCount = 0,
                        verifiedEditionCount = 0,
                        hasPrimarySourceLoaded = false,
                        provenanceSummary = "No verified primary Sanskrit text or critical translation is currently loaded in the repository.",
                        unavailabilityNotice = "Brihat Jataka (Acharya Varahamihira) does not yet have a verified primary Sanskrit manuscript or critical edition bundled in AV-HORA. To preserve strict textual integrity, no Brihat Jataka verses, translations, or page numbers have been fabricated, and Varahamihira's separate abridged work (Laghu Jataka) is never substituted in its place."
                    )
                } else {
                    val verifiedCount = records.count { it.authorityType == TextualAuthorityType.VERIFIED_CRITICAL_EDITION }
                    ClassicalBookCatalogSummary(
                        bookId = bookId,
                        recordCount = records.size,
                        verifiedEditionCount = verifiedCount,
                        hasPrimarySourceLoaded = true,
                        provenanceSummary = "${records.size} chapter/verse study extract(s) indexed from local bundled corpus. Critical print edition, translator attribution, and page numbers are not yet attached ($verifiedCount verified critical edition entries).",
                        unavailabilityNotice = null
                    )
                }
            }
    }

    /**
     * Full-text search across Citation ID, Sanskrit, IAST transliteration, English translation,
     * modern commentary, book title, chapter, verse, and domain category.
     */
    fun search(
        query: String = "",
        bookFilter: ClassicalBookId? = null,
        topicFilter: InterpretationTopic? = null,
        onlyChartMatched: Boolean = false,
        parsed: ParsedHoroscope? = null
    ): List<ClassicalVerseRecord> {
        val q = query.trim().lowercase(Locale.US)
        return allRecordsCache.filter { rec ->
            if (bookFilter != null && rec.bookId != bookFilter) return@filter false
            if (topicFilter != null && topicFilter !in rec.linkedTopics) return@filter false
            if (q.isNotEmpty()) {
                val haystack = listOfNotNull(
                    rec.citationId,
                    rec.bookTitle,
                    rec.authorTraditional,
                    rec.chapter,
                    rec.verse,
                    rec.titleEnglish,
                    rec.titleSanskrit,
                    rec.originalSanskrit,
                    rec.transliteration,
                    rec.translation,
                    rec.modernCommentary,
                    rec.domainCategory
                ).joinToString(" ").lowercase(Locale.US)
                if (!haystack.contains(q)) return@filter false
            }
            if (onlyChartMatched && parsed != null) {
                val eval = ShastraChartMatchEvaluator.evaluate(
                    chartRuleKey = rec.chartRuleKey,
                    verseRef = "${rec.chapter} ${rec.verse}",
                    titleEnglish = rec.titleEnglish,
                    parsed = parsed
                )
                if (!eval.isMatched) return@filter false
            }
            true
        }
    }

    /**
     * Citation Bridge for Phase 6 (Evidence-Based AI Interpretation Engine):
     * Returns prioritized classical records relevant to [topic], prioritizing entries
     * whose rule conditions genuinely trigger in [parsed] when available.
     */
    fun findCitationsForTopic(
        topic: InterpretationTopic,
        parsed: ParsedHoroscope? = null,
        limit: Int = 6
    ): List<ClassicalVerseRecord> {
        val topicCandidates = allRecordsCache.filter { topic in it.linkedTopics }
            .ifEmpty { allRecordsCache.take(12) }

        if (parsed == null) {
            return topicCandidates.take(limit)
        }

        val matched = mutableListOf<ClassicalVerseRecord>()
        val fallback = mutableListOf<ClassicalVerseRecord>()
        topicCandidates.forEach { rec ->
            val ev = ShastraChartMatchEvaluator.evaluate(
                chartRuleKey = rec.chartRuleKey,
                verseRef = "${rec.chapter} ${rec.verse}",
                titleEnglish = rec.titleEnglish,
                parsed = parsed
            )
            if (ev.isMatched) matched.add(rec) else fallback.add(rec)
        }

        // Ensure balanced representation across the prioritized classical texts (Phaladeepika, BPHS, Saravali, JP, UK)
        val prioritized = (matched + fallback).distinctBy { it.citationId }
        val onePerBook = ClassicalBookId.entries
            .mapNotNull { b -> prioritized.firstOrNull { it.bookId == b } }
        val remainder = prioritized.filter { r -> onePerBook.none { it.citationId == r.citationId } }
        return (onePerBook + remainder).take(limit)
    }

    /**
     * Executes the mandatory 6-step protocol when applying a classical verse to a live birth chart:
     * 1. Display original verse when available
     * 2. Explain literal meaning (distinguished from modern commentary)
     * 3. Explain the astrological principle
     * 4. Identify relevant birth-chart factors
     * 5. Explain whether complete conditions are satisfied
     * 6. Explain exceptions and contradictory conditions
     */
    fun applyVerseToChart(
        record: ClassicalVerseRecord,
        parsed: ParsedHoroscope
    ): ChartVerseApplicationReport {
        val eval = ShastraChartMatchEvaluator.evaluate(
            chartRuleKey = record.chartRuleKey,
            verseRef = "${record.chapter} ${record.verse}",
            titleEnglish = record.titleEnglish,
            parsed = parsed
        )
        val profile = VedicShastraEngine.analyzeHoroscope(parsed)
        val lp = ShastraRuleAndPredictionEngine.computeLaghuParashariRules(parsed.lagnaRasi)
        val registry = AstrologyDataRegistry.buildSnapshot(parsed)

        // Step 1: Original Verse Availability
        val step1Notice = when {
            record.authorityType == TextualAuthorityType.NO_VERIFIED_SOURCE ->
                "No verified primary Sanskrit text is available for this treatise in the local library."
            !record.originalSanskrit.isNullOrBlank() && !record.transliteration.isNullOrBlank() ->
                "Original Sanskrit extract and IAST transliteration loaded from local bundled corpus (critical print edition pagination not yet verified)."
            !record.originalSanskrit.isNullOrBlank() ->
                "Original Sanskrit extract loaded from local bundled corpus; IAST transliteration unavailable."
            else ->
                "Original Sanskrit verse text is unavailable in the local library."
        }

        // Step 2: Literal Meaning vs Modern Commentary
        val literalMeaning = record.translation?.takeIf { it.isNotBlank() }
            ?: "No verified literal translation is available for this record."
        val modernCommentaryNote = record.modernCommentary?.takeIf { it.isNotBlank() }
            ?: "Modern software commentary: Evaluated deterministically via rule key '${record.chartRuleKey}' against verified sidereal Lahiri chart coordinates. Modern computational mappings are explicitly distinct from traditional Sanskrit textual authority."

        // Step 3: Astrological Principle
        val astrologicalPrinciple = buildAstrologicalPrinciple(record)

        // Step 4: Relevant Birth-Chart Factors (strictly from verified parsed data)
        val relevantFactors = collectRelevantChartFactors(record, parsed, lp.yogakarakaPlanet, eval.matchReason)

        // Step 5: Complete Conditions Evaluation
        val missingLongitudes = parsed.grahas.filter { it.fullLongitude == null && it.degreeInSign == null }
        val unsupportedDeps = record.requiresUnsupportedMetrics
        val (conditionStatus, conditionExplanation) = when {
            record.authorityType == TextualAuthorityType.NO_VERIFIED_SOURCE -> {
                RuleConditionStatus.NO_VERIFIED_SOURCE to
                    "Cannot evaluate conditions because no verified primary text is loaded for ${record.bookTitle}."
            }
            missingLongitudes.size == parsed.grahas.size -> {
                RuleConditionStatus.INSUFFICIENT_DATA to
                    "Numeric sidereal longitudes are missing for all planets in the active chart payload; conditions cannot be reliably verified."
            }
            eval.isMatched && unsupportedDeps.isNotEmpty() -> {
                RuleConditionStatus.PARTIALLY_SATISFIED to
                    "Primary sign/house/yoga condition triggered (${eval.matchReason}), HOWEVER complete classical verification requires ${unsupportedDeps.joinToString(", ")}, which are currently unsupported or only locally approximated in AV-HORA."
            }
            eval.isMatched -> {
                RuleConditionStatus.COMPLETE_SATISFIED to
                    "Primary classical rule conditions are satisfied in the active birth chart: ${eval.matchReason}. Review Step 6 exceptions before drawing a one-sided conclusion."
            }
            unsupportedDeps.isNotEmpty() -> {
                RuleConditionStatus.INSUFFICIENT_DATA to
                    "Rule did not trigger on verified D-1 placements (${eval.matchReason}), and full verification also depends on unsupported metrics: ${unsupportedDeps.joinToString(", ")}."
            }
            else -> {
                RuleConditionStatus.NOT_SATISFIED to
                    "Required planetary/house conditions for this classical rule are NOT satisfied in the active chart (${eval.matchReason})."
            }
        }

        // Step 6: Exceptions & Contradictory Conditions (checked empirically against active chart!)
        val exceptions = buildList {
            // Check combustion & combustion source conflicts
            val combustPlanets = parsed.grahas.filter { it.isCombust }
            if (combustPlanets.isNotEmpty()) {
                add("Combustion (Asta) Exception: ${combustPlanets.joinToString(", ") { "${it.name} (${it.rasi.sanskritName})" }} flagged combust — classical texts generally diminish or strain the outward results of combust yoga/house lords.")
            }
            val combustionConflicts = registry.retrogradeCombustionAudit.filter { it.hasCombustionConflict }
            combustionConflicts.forEach { conflict ->
                add("Source Data Conflict (${conflict.graha.name}): API combustion flag (${conflict.apiCombustFlag}) conflicts with ecliptic solar distance (${conflict.angularDistanceFromSunDeg?.let { String.format(Locale.US, "%.2f°", it) } ?: "N/A"}). Raw API value was preserved; interpret with caution.")
            }

            // Check D-1 vs D-9 Navamsa contradiction (strength vs debilitation)
            parsed.grahas.forEach { g ->
                val d1Strong = g.dignity.contains("Exalt", true) || g.dignity.contains("Own", true) || g.dignity.contains("Moola", true)
                val d9Debil = isVedicDebilitated(g.id, g.navamsaRasi)
                if (d1Strong && d9Debil) {
                    add("Navamsa (D-9) Contradiction: ${g.name} is dignified in D-1 (${g.dignity} in ${g.rasi.sanskritName}) yet debilitated in D-9 Navamsa (${g.navamsaRasi.sanskritName}), a classic Phaladeepika/BPHS exception that tempers D-1 promise.")
                }
            }

            // Check retrograde & debilitated bodies
            val debilPlanets = parsed.grahas.filter { it.dignity.contains("Debil", true) }
            if (debilPlanets.isNotEmpty()) {
                add("Debilitation (Neecha) Condition: ${debilPlanets.joinToString(", ") { "${it.name} in ${it.rasi.sanskritName} (H${it.house})" }} — evaluate for Neecha-Bhanga cancellation conditions before assuming either full cancellation or pure weakness.")
            }

            val retroPlanets = parsed.grahas.filter { it.isRetrograde }
            if (retroPlanets.isNotEmpty()) {
                add("Retrograde (Vakri) Nuance: ${retroPlanets.joinToString(", ") { it.name }} retrograde — classical commentators (including Uttara Kalamrita vs Saravali) hold differing views on retrograde exaltation/debilitation behavior.")
            }

            // Check active functional malefics & missing classical metrics
            val activeMaha = parsed.dashas.firstOrNull { it.isCurrent } ?: parsed.dashas.firstOrNull()
            if (activeMaha != null && lp.functionalMalefics.any { it.equals(activeMaha.lord, true) }) {
                add("Timing Activation Exception: Current Vimshottari Mahadasha lord (${activeMaha.lord}) is a functional malefic for ${parsed.lagnaRasi.sanskritName} Lagna (Laghu Parashari); auspicious natal yogas may manifest unevenly or only during supportive sub-periods.")
            }

            if (unsupportedDeps.isNotEmpty()) {
                add("Calculation Boundary Exception: Full traditional verification requires ${unsupportedDeps.joinToString(", ")}, which are not computed in this engine and must never be assumed.")
            }

            val activeDoshas = profile.classicalYogas.filter { it.isDosha }
            if (activeDoshas.isNotEmpty()) {
                add("Coexisting Affliction Check: ${activeDoshas.take(2).joinToString(", ") { it.name }} present in the same chart — classical texts require weighing opposing indications rather than reading a single verse in isolation.")
            }

            if (isEmpty()) {
                add("Standard Classical Qualification: No acute combustion, debilitation, or source conflict exception was detected among primary D-1 factors, though full fruition still depends on Dasha activation, birth-time accuracy, and uncomputed classical strength matrices.")
            }
        }

        return ChartVerseApplicationReport(
            record = record,
            step1OriginalVerse = record.originalSanskrit,
            step1Transliteration = record.transliteration,
            step1AvailabilityNotice = step1Notice,
            step2LiteralMeaning = literalMeaning,
            step2ModernCommentaryNote = modernCommentaryNote,
            step3AstrologicalPrinciple = astrologicalPrinciple,
            step4RelevantBirthChartFactors = relevantFactors,
            step5ConditionStatus = conditionStatus,
            step5CompleteConditionsExplanation = conditionExplanation,
            step6ExceptionsAndContradictions = exceptions
        )
    }

    // =========================================================================
    // INTERNAL CATALOG ASSEMBLY (STRICTLY FROM REAL BUNDLED CORPORA — ZERO FABRICATION)
    // =========================================================================

    private fun buildUnifiedCatalog(): List<ClassicalVerseRecord> {
        val records = mutableListOf<ClassicalVerseRecord>()

        // 1. Phaladeepika (Priority 1)
        PhaladeepikaCanonicalCorpus.getSeedVerses().forEachIndexed { idx, e ->
            val (devanagari, iast) = extractDevanagariAndIast(e.shlokaSanskrit)
            val (literal, commentary) = splitTextualMeaningAndCommentary(e.meaningEnglish)
            records.add(
                ClassicalVerseRecord(
                    citationId = "CIT-PD-${String.format(Locale.US, "%02d", idx + 1)}",
                    bookId = ClassicalBookId.PHALADEEPIKA,
                    bookTitle = ClassicalBookId.PHALADEEPIKA.titleEnglish,
                    authorTraditional = ClassicalBookId.PHALADEEPIKA.authorTraditional,
                    chapterNumber = e.chapterNumber,
                    chapter = "Adhyaya ${e.chapterNumber}",
                    verse = extractVerseRange(e.verseReference),
                    originalSanskrit = devanagari,
                    transliteration = iast,
                    translation = literal,
                    modernCommentary = commentary,
                    hindiTranslation = e.arthHindi.takeIf { it.isNotBlank() },
                    edition = null, // Never fabricated — bundled extract lacks verified print edition metadata
                    translator = null, // Never fabricated
                    pageNumber = null, // Never fabricated
                    sourceProvenance = "Bundled AV-HORA local corpus (PhaladeepikaCanonicalCorpus · ${e.verseReference}). Textual extract only; critical printed edition, translator, and page numbers are not yet attached.",
                    authorityType = TextualAuthorityType.TRADITIONAL_TEXTUAL_EXTRACT,
                    titleEnglish = e.titleEnglish,
                    titleSanskrit = e.titleSanskrit,
                    domainCategory = e.domainCategory,
                    chartRuleKey = e.chartRuleKey,
                    linkedTopics = inferLinkedTopics(e.domainCategory, e.titleEnglish, e.chartRuleKey),
                    requiresUnsupportedMetrics = inferUnsupportedDependencies(e.domainCategory, e.titleEnglish, e.meaningEnglish)
                )
            )
        }

        // 2. Brihat Parashara Hora Shastra (Priority 2)
        BphsCanonicalCorpus.getSeedVerses().forEachIndexed { idx, e ->
            val (devanagari, iast) = extractDevanagariAndIast(e.shlokaSanskrit)
            val (literal, commentary) = splitTextualMeaningAndCommentary(e.meaningEnglish)
            records.add(
                ClassicalVerseRecord(
                    citationId = "CIT-BPHS-${String.format(Locale.US, "%02d", idx + 1)}",
                    bookId = ClassicalBookId.BRIHAT_PARASHARA_HORA_SHASTRA,
                    bookTitle = ClassicalBookId.BRIHAT_PARASHARA_HORA_SHASTRA.titleEnglish,
                    authorTraditional = ClassicalBookId.BRIHAT_PARASHARA_HORA_SHASTRA.authorTraditional,
                    chapterNumber = e.chapterNumber,
                    chapter = "Adhyaya ${e.chapterNumber}",
                    verse = extractVerseRange(e.verseReference),
                    originalSanskrit = devanagari,
                    transliteration = iast,
                    translation = literal,
                    modernCommentary = commentary,
                    hindiTranslation = e.arthHindi.takeIf { it.isNotBlank() },
                    edition = null,
                    translator = null,
                    pageNumber = null,
                    sourceProvenance = "Bundled AV-HORA local corpus (BphsCanonicalCorpus · ${e.verseReference}). Textual extract only; critical printed edition (e.g., Santhanam / Sharma recension), translator, and page numbers are not yet attached.",
                    authorityType = TextualAuthorityType.TRADITIONAL_TEXTUAL_EXTRACT,
                    titleEnglish = e.titleEnglish,
                    titleSanskrit = e.titleSanskrit,
                    domainCategory = e.domainCategory,
                    chartRuleKey = e.chartRuleKey,
                    linkedTopics = inferLinkedTopics(e.domainCategory, e.titleEnglish, e.chartRuleKey),
                    requiresUnsupportedMetrics = inferUnsupportedDependencies(e.domainCategory, e.titleEnglish, e.meaningEnglish)
                )
            )
        }

        // 3. Brihat Jataka (Priority 3) — INTENTIONALLY ZERO FABRICATED VERSES!
        // Reported honestly as No Verified Source Loaded in getBookSummaries().

        // 4. Saravali (Priority 4)
        SaravaliCanonicalCorpus.getSeedVerses().forEachIndexed { idx, e ->
            val (devanagari, iast) = extractDevanagariAndIast(e.shlokaSanskrit)
            val (literal, commentary) = splitTextualMeaningAndCommentary(e.meaningEnglish)
            records.add(
                ClassicalVerseRecord(
                    citationId = "CIT-SV-${String.format(Locale.US, "%02d", idx + 1)}",
                    bookId = ClassicalBookId.SARAVALI,
                    bookTitle = ClassicalBookId.SARAVALI.titleEnglish,
                    authorTraditional = ClassicalBookId.SARAVALI.authorTraditional,
                    chapterNumber = e.chapterNumber,
                    chapter = "Adhyaya ${e.chapterNumber}",
                    verse = extractVerseRange(e.verseReference),
                    originalSanskrit = devanagari,
                    transliteration = iast,
                    translation = literal,
                    modernCommentary = commentary,
                    hindiTranslation = e.arthHindi.takeIf { it.isNotBlank() },
                    edition = null,
                    translator = null,
                    pageNumber = null,
                    sourceProvenance = "Bundled AV-HORA local corpus (SaravaliCanonicalCorpus · ${e.verseReference}). Textual extract only; critical print edition, translator, and page numbers are not yet attached.",
                    authorityType = TextualAuthorityType.TRADITIONAL_TEXTUAL_EXTRACT,
                    titleEnglish = e.titleEnglish,
                    titleSanskrit = e.titleSanskrit,
                    domainCategory = e.domainCategory,
                    chartRuleKey = e.chartRuleKey,
                    linkedTopics = inferLinkedTopics(e.domainCategory, e.titleEnglish, e.chartRuleKey),
                    requiresUnsupportedMetrics = inferUnsupportedDependencies(e.domainCategory, e.titleEnglish, e.meaningEnglish)
                )
            )
        }

        // 5. Jataka Parijata (Priority 5)
        JatakaParijataCanonicalCorpus.getSeedVerses().forEachIndexed { idx, e ->
            val (devanagari, iast) = extractDevanagariAndIast(e.shlokaSanskrit)
            val (literal, commentary) = splitTextualMeaningAndCommentary(e.meaningEnglish)
            records.add(
                ClassicalVerseRecord(
                    citationId = "CIT-JP-${String.format(Locale.US, "%02d", idx + 1)}",
                    bookId = ClassicalBookId.JATAKA_PARIJATA,
                    bookTitle = ClassicalBookId.JATAKA_PARIJATA.titleEnglish,
                    authorTraditional = ClassicalBookId.JATAKA_PARIJATA.authorTraditional,
                    chapterNumber = e.chapterNumber,
                    chapter = "Adhyaya ${e.chapterNumber}",
                    verse = extractVerseRange(e.verseReference),
                    originalSanskrit = devanagari,
                    transliteration = iast,
                    translation = literal,
                    modernCommentary = commentary,
                    hindiTranslation = e.arthHindi.takeIf { it.isNotBlank() },
                    edition = null,
                    translator = null,
                    pageNumber = null,
                    sourceProvenance = "Bundled AV-HORA local corpus (JatakaParijataCanonicalCorpus · ${e.verseReference}). Textual extract only; critical print edition, translator, and page numbers are not yet attached.",
                    authorityType = TextualAuthorityType.TRADITIONAL_TEXTUAL_EXTRACT,
                    titleEnglish = e.titleEnglish,
                    titleSanskrit = e.titleSanskrit,
                    domainCategory = e.domainCategory,
                    chartRuleKey = e.chartRuleKey,
                    linkedTopics = inferLinkedTopics(e.domainCategory, e.titleEnglish, e.chartRuleKey),
                    requiresUnsupportedMetrics = inferUnsupportedDependencies(e.domainCategory, e.titleEnglish, e.meaningEnglish)
                )
            )
        }

        // 6. Uttara Kalamrita (Priority 6)
        UttaraKalamritaCanonicalCorpus.getSeedVerses().forEachIndexed { idx, e ->
            val (devanagari, iast) = extractDevanagariAndIast(e.shlokaSanskrit)
            val (literal, commentary) = splitTextualMeaningAndCommentary(e.meaningEnglish)
            records.add(
                ClassicalVerseRecord(
                    citationId = "CIT-UK-${String.format(Locale.US, "%02d", idx + 1)}",
                    bookId = ClassicalBookId.UTTARA_KALAMRITA,
                    bookTitle = ClassicalBookId.UTTARA_KALAMRITA.titleEnglish,
                    authorTraditional = ClassicalBookId.UTTARA_KALAMRITA.authorTraditional,
                    chapterNumber = e.chapterNumber,
                    chapter = "Kahandam ${e.chapterNumber}",
                    verse = extractVerseRange(e.verseReference),
                    originalSanskrit = devanagari,
                    transliteration = iast,
                    translation = literal,
                    modernCommentary = commentary,
                    hindiTranslation = e.arthHindi.takeIf { it.isNotBlank() },
                    edition = null,
                    translator = null,
                    pageNumber = null,
                    sourceProvenance = "Bundled AV-HORA local corpus (UttaraKalamritaCanonicalCorpus · ${e.verseReference}). Textual extract only; critical print edition, translator, and page numbers are not yet attached.",
                    authorityType = TextualAuthorityType.TRADITIONAL_TEXTUAL_EXTRACT,
                    titleEnglish = e.titleEnglish,
                    titleSanskrit = e.titleSanskrit,
                    domainCategory = e.domainCategory,
                    chartRuleKey = e.chartRuleKey,
                    linkedTopics = inferLinkedTopics(e.domainCategory, e.titleEnglish, e.chartRuleKey),
                    requiresUnsupportedMetrics = inferUnsupportedDependencies(e.domainCategory, e.titleEnglish, e.meaningEnglish)
                )
            )
        }

        return records
    }

    /**
     * Separates Devanagari moola shloka lines from IAST transliteration lines cleanly
     * without altering or inventing a single character.
     */
    internal fun extractDevanagariAndIast(raw: String): Pair<String?, String?> {
        if (raw.isBlank()) return null to null
        val devLines = mutableListOf<String>()
        val iastLines = mutableListOf<String>()
        var inIastBlock = false

        raw.lines().forEach { line ->
            val trimmed = line.trim()
            if (trimmed.isEmpty()) return@forEach
            val hasDevanagari = trimmed.any { ch -> ch in '\u0900'..'\u097F' }
            when {
                trimmed.startsWith("IAST:", ignoreCase = true) -> {
                    inIastBlock = true
                    val cleaned = trimmed.removePrefix("IAST:").removePrefix("iast:").trim()
                    if (cleaned.isNotEmpty()) iastLines.add(cleaned)
                }
                hasDevanagari -> {
                    inIastBlock = false
                    devLines.add(trimmed)
                }
                inIastBlock || trimmed.startsWith("(") || trimmed.any { it in "āīūṛṝḷēōṃḥṅñṭḍṇśṣ" } -> {
                    iastLines.add(trimmed.trim('(', ')'))
                }
            }
        }
        return devLines.joinToString("\n").takeIf { it.isNotBlank() } to
            iastLines.joinToString("\n").takeIf { it.isNotBlank() }
    }

    /**
     * Separates the literal textual exposition from modern/editorial commentary framing.
     */
    private fun splitTextualMeaningAndCommentary(raw: String): Pair<String?, String?> {
        val cleaned = raw.trim()
            .replace(Regex("""^(English Translation\s*&\s*Classical Commentary[^:]*:|Authoritative Translation\s*&\s*Commentary:|Translation\s*&\s*Commentary[^:]*:)\s*"""), "")
            .trim()
        if (cleaned.isBlank()) return null to null

        val paragraphs = cleaned.split("\n").map { it.trim() }.filter { it.isNotBlank() }
        return if (paragraphs.size <= 1) {
            cleaned to "Study note: Bundled summary combines literal verse sense with traditional/editorial commentary; verify exact word-by-word literal translation against a critical print edition."
        } else {
            paragraphs.first() to
                "Editorial / Modern Exposition (separated from primary verse text):\n" +
                paragraphs.drop(1).joinToString("\n")
        }
    }

    private fun extractVerseRange(verseReference: String): String {
        val match = Regex("""Shlokas?\s+[^•)]+|Verses?\s+[^•)]+""", RegexOption.IGNORE_CASE).find(verseReference)
        return match?.value?.trim() ?: verseReference.trim()
    }

    private fun inferLinkedTopics(
        domainCategory: String,
        titleEnglish: String,
        chartRuleKey: String
    ): List<InterpretationTopic> {
        val combined = "$domainCategory $titleEnglish $chartRuleKey".lowercase(Locale.US)
        val topics = mutableSetOf<InterpretationTopic>()
        if (combined.contains("karma") || combined.contains("career") || combined.contains("livelihood") ||
            combined.contains("10th") || combined.contains("raja") || combined.contains("dasamsa")
        ) {
            topics.add(InterpretationTopic.CAREER_VOCATION)
        }
        if (combined.contains("kalatra") || combined.contains("marriage") || combined.contains("7th") ||
            combined.contains("upapada") || combined.contains("stri") || combined.contains("navamsa")
        ) {
            topics.add(InterpretationTopic.RELATIONSHIPS_PARTNERSHIP)
        }
        if (combined.contains("dhana") || combined.contains("wealth") || combined.contains("2nd") ||
            combined.contains("11th") || combined.contains("ashtakavarga") || combined.contains("vasumati")
        ) {
            topics.add(InterpretationTopic.FINANCE_RESOURCES)
        }
        if (combined.contains("chandra") || combined.contains("moon") || combined.contains("mind") ||
            combined.contains("4th") || combined.contains("5th") || combined.contains("budha")
        ) {
            topics.add(InterpretationTopic.MIND_PSYCHOLOGY)
        }
        if (combined.contains("ayur") || combined.contains("arishta") || combined.contains("maraka") ||
            combined.contains("6th") || combined.contains("8th") || combined.contains("health") ||
            combined.contains("longevity")
        ) {
            topics.add(InterpretationTopic.VITALITY_HEALTH)
        }
        if (combined.contains("dasha") || combined.contains("bhukti") || combined.contains("gochara") ||
            combined.contains("kalachakra") || combined.contains("transit") || combined.contains("varsha")
        ) {
            topics.add(InterpretationTopic.TIMING_WINDOW)
        }
        if (topics.isEmpty() || combined.contains("lagna") || combined.contains("rasi") ||
            combined.contains("graha") || combined.contains("yoga") || combined.contains("varga")
        ) {
            topics.add(InterpretationTopic.GENERAL_NATIVITY)
        }
        return topics.toList()
    }

    private fun inferUnsupportedDependencies(
        domainCategory: String,
        titleEnglish: String,
        meaningEnglish: String
    ): List<String> {
        val text = "$domainCategory $titleEnglish $meaningEnglish".lowercase(Locale.US)
        val deps = mutableListOf<String>()
        if (text.contains("shadbala") || text.contains("ishta-kashta") || text.contains("sthana bala")) {
            deps.add("Classical 6-fold Parashari Shadbala (only heuristic approximation available)")
        }
        if (text.contains("bhavabala") || text.contains("bhava bala")) {
            deps.add("Classical Bhavabala (unsupported in current engine)")
        }
        if (text.contains("ayurdaya") || text.contains("pindayu") || text.contains("amsayu")) {
            deps.add("Classical Ayurdaya mathematical calculation (unsupported in current engine)")
        }
        if (text.contains("gochara") || text.contains("vedha")) {
            deps.add("Exact Swiss Ephemeris live transits (Gochara currently uses local J2000 approximation)")
        }
        return deps
    }

    private fun buildAstrologicalPrinciple(record: ClassicalVerseRecord): String {
        val topics = record.linkedTopics.joinToString(", ") { it.title }
        return "${record.bookTitle} (${record.chapter}, ${record.verse}) codifies '${record.titleEnglish}' under domain ${record.domainCategory}, governing $topics. Classical application requires testing planetary dignity, house lordship, aspectual support, and timing activation in the sidereal Vedic chart rather than reading isolated statements literally."
    }

    private fun collectRelevantChartFactors(
        record: ClassicalVerseRecord,
        parsed: ParsedHoroscope,
        yogakaraka: String,
        matchReason: String
    ): List<String> {
        val activeMaha = parsed.dashas.firstOrNull { it.isCurrent } ?: parsed.dashas.firstOrNull()
        val topicHouses = record.linkedTopics.flatMap { it.vedicHouses }.distinct().take(4)
        val houseFactors = topicHouses.map { h ->
            val rasiNum = ((parsed.lagnaRasi.number - 1 + (h - 1)).mod(12)) + 1
            val rasi = RasiInfo.fromNumber(rasiNum)
            val occ = parsed.grahas.filter { it.house == h }.joinToString(", ") { "${it.name} (${it.formattedDegree.ifBlank { "deg N/A" }})" }
                .ifBlank { "Unoccupied" }
            "House $h (${rasi.sanskritName}, Lord ${rasi.lord}): $occ"
        }
        return buildList {
            add("Sidereal Lagna: ${parsed.lagnaRasi.sanskritName} (${parsed.lagnaRasi.englishName}) ${parsed.lagnaDegreeFormatted.ifBlank { "degree unavailable" }} · Lord ${parsed.lagnaRasi.lord} · Yogakaraka: $yogakaraka")
            add("Navamsa (D-9) Lagna: ${parsed.navamsaLagnaRasi.sanskritName} (${parsed.navamsaLagnaRasi.englishName})")
            add("Deterministic Rule Evaluator Check: $matchReason")
            addAll(houseFactors)
            if (activeMaha != null) {
                add("Active Vimshottari Mahadasha: ${activeMaha.lord} (${activeMaha.startDate} – ${activeMaha.endDate})")
            }
        }
    }

    private fun isVedicDebilitated(planetId: String, rasi: RasiInfo): Boolean = when (planetId.lowercase()) {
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
