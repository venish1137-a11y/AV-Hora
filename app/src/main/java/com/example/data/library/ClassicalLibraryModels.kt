package com.example.data.library

import com.example.data.interpretation.InterpretationTopic

/**
 * The 6 prioritized classical Jyotish treatises for the AV-HORA Phase 7
 * Classical Astrology Knowledge Library, ordered by priority.
 */
enum class ClassicalBookId(
    val priorityRank: Int,
    val titleEnglish: String,
    val titleSanskrit: String,
    val authorTraditional: String,
    val shortCode: String,
    val historicalScopeNote: String
) {
    PHALADEEPIKA(
        priorityRank = 1,
        titleEnglish = "Phaladeepika",
        titleSanskrit = "फलदीपिका",
        authorTraditional = "Acharya Mantreshwara",
        shortCode = "PD",
        historicalScopeNote = "Classical South Indian natal horoscopy manual covering Rasi/Graha nature, Karma-Jiva, Mahapurusha/Viparita Yogas, Bhava-Chinta, Dasha, Ashtakavarga & Gochara Vedha."
    ),
    BRIHAT_PARASHARA_HORA_SHASTRA(
        priorityRank = 2,
        titleEnglish = "Brihat Parashara Hora Shastra",
        titleSanskrit = "बृहत्पाराशरहोराशास्त्रम्",
        authorTraditional = "Maharshi Parashara",
        shortCode = "BPHS",
        historicalScopeNote = "Foundational Parashari compendium covering Grahas, Bhavas, Shodashavarga, Drishti, Karakas, Shadbala, Ashtakavarga, Yogas, and Vimshottari/Kalachakra Dashas."
    ),
    BRIHAT_JATAKA(
        priorityRank = 3,
        titleEnglish = "Brihat Jataka",
        titleSanskrit = "बृहज्जातकम्",
        authorTraditional = "Acharya Varahamihira",
        shortCode = "BJ",
        historicalScopeNote = "Varahamihira's terse classical standard on natal horoscopy (28 Adhyayas, traditionally studied with Bhattotpala's commentary)."
    ),
    SARAVALI(
        priorityRank = 4,
        titleEnglish = "Saravali",
        titleSanskrit = "सारावली",
        authorTraditional = "King Kalyanavarma",
        shortCode = "SV",
        historicalScopeNote = "Encyclopedic synthesis of ancient Hora traditions renowned for planetary conjunctions (2–6 planet stelliums), signs, aspects, Nabhasa yogas, and divisional results."
    ),
    JATAKA_PARIJATA(
        priorityRank = 5,
        titleEnglish = "Jataka Parijata",
        titleSanskrit = "जातकपारिजातम्",
        authorTraditional = "Acharya Vaidyanatha Dikshita",
        shortCode = "JP",
        historicalScopeNote = "Authoritative 18-chapter treatise synthesizing Parashara, Varahamihira, and Saravali across Ayurdaya, Raja Yogas, Neecha-Bhanga, Bhavas, Ashtakavarga, and Kalachakra Dasha."
    ),
    UTTARA_KALAMRITA(
        priorityRank = 6,
        titleEnglish = "Uttara Kalamrita",
        titleSanskrit = "उत्तरकालामृतम्",
        authorTraditional = "Mahakavi Kalidasa",
        shortCode = "UK",
        historicalScopeNote = "Renowned treatise on special Lagnas, Arudha/Upapada, retrograde/exaltation paradoxes, exhaustive Bhava/Graha karakatvas, and Dasha-Bhukti timing."
    )
}

/**
 * Strictly distinguishes verified critical editions, unverified bundled textual extracts,
 * modern commentary, and unavailable primary sources.
 */
enum class TextualAuthorityType(
    val displayLabel: String,
    val shortLabel: String,
    val explanation: String
) {
    VERIFIED_CRITICAL_EDITION(
        displayLabel = "VERIFIED CRITICAL EDITION",
        shortLabel = "Critical Edition",
        explanation = "Cross-checked against a named printed critical Sanskrit edition with verified translator and pagination."
    ),
    TRADITIONAL_TEXTUAL_EXTRACT(
        displayLabel = "TRADITIONAL TEXTUAL EXTRACT (EDITION UNVERIFIED)",
        shortLabel = "Bundled Extract",
        explanation = "Contains classical Sanskrit shloka extract and study translation from the local bundled corpus; critical print edition, translator, and page numbers are not yet attached."
    ),
    MODERN_COMMENTARY(
        displayLabel = "MODERN COMMENTARY / APP SYNTHESIS",
        shortLabel = "Modern Commentary",
        explanation = "Modern analytical explanation or software rule mapping — explicitly separated from traditional primary verse authority."
    ),
    NO_VERIFIED_SOURCE(
        displayLabel = "NO VERIFIED SOURCE AVAILABLE",
        shortLabel = "No Verified Source",
        explanation = "No verified primary Sanskrit text or critical translation for this work is currently loaded in the local library."
    )
}

/**
 * Complete bibliographic and textual record for a classical astrology rule/verse.
 * Never fabricates missing metadata: edition, translator, and pageNumber remain null
 * whenever not verified from an authentic bibliographic source.
 */
data class ClassicalVerseRecord(
    val citationId: String,
    val bookId: ClassicalBookId,
    val bookTitle: String,
    val authorTraditional: String,
    val chapterNumber: Int,
    val chapter: String,
    val verse: String,
    val originalSanskrit: String?, // Devanagari moola shloka; null if unavailable
    val transliteration: String?, // IAST transliteration; null if unavailable
    val translation: String?, // Traditional textual English rendering; null if unavailable
    val modernCommentary: String?, // Explicitly separated modern / analytical commentary
    val hindiTranslation: String?,
    val edition: String?, // Null unless verified print edition is known — NEVER invented
    val translator: String?, // Null unless verified translator is known — NEVER invented
    val pageNumber: String?, // Null unless verified page number is known — NEVER invented
    val sourceProvenance: String,
    val authorityType: TextualAuthorityType,
    val titleEnglish: String,
    val titleSanskrit: String,
    val domainCategory: String,
    val chartRuleKey: String,
    val linkedTopics: List<InterpretationTopic>,
    val requiresUnsupportedMetrics: List<String> = emptyList()
) {
    /** Compact scholarly citation key used by Phase 6 Evidence Panels. */
    val compactCitationLabel: String
        get() = "[$citationId] $bookTitle · $chapter ($verse)"
}

/**
 * Book-level coverage & provenance summary for the 6 prioritized texts.
 */
data class ClassicalBookCatalogSummary(
    val bookId: ClassicalBookId,
    val recordCount: Int,
    val verifiedEditionCount: Int,
    val hasPrimarySourceLoaded: Boolean,
    val provenanceSummary: String,
    val unavailabilityNotice: String?
)

/**
 * Outcome of testing whether a classical verse's full conditions are satisfied in a birth chart.
 */
enum class RuleConditionStatus(
    val displayLabel: String,
    val shortLabel: String
) {
    COMPLETE_SATISFIED("Complete Conditions Satisfied", "Satisfied"),
    PARTIALLY_SATISFIED("Partially Satisfied / Caveated", "Partial"),
    NOT_SATISFIED("Conditions Not Satisfied in Chart", "Not Satisfied"),
    INSUFFICIENT_DATA("Insufficient Data / Unsupported Metric", "Insufficient Data"),
    NO_VERIFIED_SOURCE("No Verified Source Available", "No Source")
}

/**
 * Mandatory 6-step application report when applying a classical verse to a live birth chart:
 * 1. Original verse when available
 * 2. Literal meaning (distinguished from modern commentary)
 * 3. Astrological principle
 * 4. Relevant birth-chart factors
 * 5. Complete conditions evaluation
 * 6. Exceptions and contradictory conditions
 */
data class ChartVerseApplicationReport(
    val record: ClassicalVerseRecord,
    val step1OriginalVerse: String?,
    val step1Transliteration: String?,
    val step1AvailabilityNotice: String,
    val step2LiteralMeaning: String,
    val step2ModernCommentaryNote: String,
    val step3AstrologicalPrinciple: String,
    val step4RelevantBirthChartFactors: List<String>,
    val step5ConditionStatus: RuleConditionStatus,
    val step5CompleteConditionsExplanation: String,
    val step6ExceptionsAndContradictions: List<String>
)
