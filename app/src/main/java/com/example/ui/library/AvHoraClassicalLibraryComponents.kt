package com.example.ui.library

import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.ExperimentalLayoutApi
import androidx.compose.foundation.layout.FlowRow
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.FactCheck
import androidx.compose.material.icons.automirrored.filled.MenuBook
import androidx.compose.material.icons.filled.Balance
import androidx.compose.material.icons.filled.CheckCircle
import androidx.compose.material.icons.filled.Gavel
import androidx.compose.material.icons.filled.Info
import androidx.compose.material.icons.filled.ReportProblem
import androidx.compose.material3.HorizontalDivider
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.saveable.rememberSaveable
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.text.font.FontStyle
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import com.example.data.library.ChartVerseApplicationReport
import com.example.data.library.ClassicalBookCatalogSummary
import com.example.data.library.ClassicalVerseRecord
import com.example.data.library.RuleConditionStatus
import com.example.data.library.TextualAuthorityType
import com.example.ui.designsystem.AvHoraAnalyticalCard
import com.example.ui.designsystem.AvHoraExpandablePanel
import com.example.ui.designsystem.AvHoraStatusBadge
import com.example.ui.designsystem.AvHoraTheme
import com.example.ui.designsystem.AvHoraTone

fun TextualAuthorityType.toBadgeTone(): AvHoraTone = when (this) {
    TextualAuthorityType.VERIFIED_CRITICAL_EDITION -> AvHoraTone.POSITIVE
    TextualAuthorityType.TRADITIONAL_TEXTUAL_EXTRACT -> AvHoraTone.GOLD
    TextualAuthorityType.MODERN_COMMENTARY -> AvHoraTone.CAUTION
    TextualAuthorityType.NO_VERIFIED_SOURCE -> AvHoraTone.WARNING
}

fun RuleConditionStatus.toStatusTone(): AvHoraTone = when (this) {
    RuleConditionStatus.COMPLETE_SATISFIED -> AvHoraTone.POSITIVE
    RuleConditionStatus.PARTIALLY_SATISFIED -> AvHoraTone.CAUTION
    RuleConditionStatus.NOT_SATISFIED -> AvHoraTone.NEUTRAL
    RuleConditionStatus.INSUFFICIENT_DATA -> AvHoraTone.WARNING
    RuleConditionStatus.NO_VERIFIED_SOURCE -> AvHoraTone.WARNING
}

/**
 * Displays coverage & honest provenance across all 6 prioritized classical works,
 * including explicit unavailability notice for Brihat Jataka.
 */
@OptIn(ExperimentalLayoutApi::class)
@Composable
fun ClassicalBookShelfCard(
    summaries: List<ClassicalBookCatalogSummary>,
    selectedBookCode: String?,
    onSelectBook: (ClassicalBookCatalogSummary) -> Unit,
    modifier: Modifier = Modifier
) {
    val c = AvHoraTheme.colors
    AvHoraAnalyticalCard(
        overline = "PRIORITIZED CLASSICAL CORPUS (6 CORE TREATISES)",
        title = "Primary Text Coverage & Provenance",
        subtitle = "Texts are ordered by classical research priority. Unavailable primary manuscripts are declared explicitly and never fabricated.",
        leadingIcon = Icons.AutoMirrored.Filled.MenuBook,
        testTag = "classical_book_shelf_card",
        modifier = modifier
    ) {
        Column(verticalArrangement = Arrangement.spacedBy(8.dp)) {
            summaries.forEach { summary ->
                val isSelected = selectedBookCode == summary.bookId.shortCode
                Surface(
                    onClick = { onSelectBook(summary) },
                    shape = AvHoraTheme.radius.panelShape,
                    color = if (isSelected) c.goldContainer else c.surfaceSubtle,
                    border = BorderStroke(
                        width = if (isSelected) AvHoraTheme.borders.emphasis else AvHoraTheme.borders.hairline,
                        color = if (isSelected) c.borderAccent else c.border
                    ),
                    modifier = Modifier
                        .fillMaxWidth()
                        .testTag("library_book_card_${summary.bookId.shortCode}")
                ) {
                    Column(
                        modifier = Modifier
                            .fillMaxWidth()
                            .padding(12.dp),
                        verticalArrangement = Arrangement.spacedBy(4.dp)
                    ) {
                        Row(
                            modifier = Modifier.fillMaxWidth(),
                            horizontalArrangement = Arrangement.SpaceBetween,
                            verticalAlignment = Alignment.CenterVertically
                        ) {
                            Column(modifier = Modifier.weight(1f)) {
                                Text(
                                    text = "${summary.bookId.priorityRank}. ${summary.bookId.titleEnglish} (${summary.bookId.titleSanskrit})",
                                    style = AvHoraTheme.typography.cardTitle,
                                    color = c.inkPrimary
                                )
                                Text(
                                    text = summary.bookId.authorTraditional,
                                    style = AvHoraTheme.typography.caption,
                                    color = c.bronze
                                )
                            }
                            AvHoraStatusBadge(
                                text = if (summary.hasPrimarySourceLoaded) {
                                    "${summary.recordCount} Extracts · Edition Unverified"
                                } else {
                                    "No Verified Source"
                                },
                                tone = if (summary.hasPrimarySourceLoaded) AvHoraTone.GOLD else AvHoraTone.WARNING
                            )
                        }
                        Text(
                            text = summary.provenanceSummary,
                            style = AvHoraTheme.typography.bodyCompact,
                            color = c.inkSecondary
                        )
                    }
                }
            }
        }
    }
}

/**
 * Full scholarly record card displaying all 10 mandated bibliographic/textual fields
 * and clearly separating traditional textual extract from modern commentary.
 */
@OptIn(ExperimentalLayoutApi::class)
@Composable
fun ClassicalVerseBibliographicCard(
    record: ClassicalVerseRecord,
    applicationReport: ChartVerseApplicationReport?,
    initiallyExpanded: Boolean = false,
    modifier: Modifier = Modifier
) {
    val c = AvHoraTheme.colors
    var expanded by rememberSaveable(record.citationId, initiallyExpanded) {
        mutableStateOf(initiallyExpanded)
    }

    AvHoraAnalyticalCard(
        overline = "${record.citationId} · ${record.bookTitle.uppercase()} · ${record.chapter.uppercase()}",
        title = record.titleEnglish,
        subtitle = "${record.authorTraditional} · ${record.verse}",
        badgeText = record.authorityType.displayLabel,
        badgeTone = record.authorityType.toBadgeTone(),
        leadingIcon = Icons.AutoMirrored.Filled.MenuBook,
        highlighted = initiallyExpanded,
        sourceFooter = record.sourceProvenance,
        testTag = "library_verse_card_${record.citationId}",
        modifier = modifier
    ) {
        // Quick status badges: Linked Topics + Active Chart Match status
        FlowRow(
            horizontalArrangement = Arrangement.spacedBy(6.dp),
            verticalArrangement = Arrangement.spacedBy(6.dp)
        ) {
            if (applicationReport != null) {
                AvHoraStatusBadge(
                    text = "Chart Check: ${applicationReport.step5ConditionStatus.shortLabel}",
                    tone = applicationReport.step5ConditionStatus.toStatusTone()
                )
            }
            record.linkedTopics.forEach { topic ->
                AvHoraStatusBadge(text = topic.title, tone = AvHoraTone.NEUTRAL)
            }
        }

        // Original Sanskrit (Devanagari) & Transliteration (IAST)
        if (!record.originalSanskrit.isNullOrBlank()) {
            Surface(
                shape = AvHoraTheme.radius.panelShape,
                color = c.surfaceSubtle,
                border = BorderStroke(AvHoraTheme.borders.hairline, c.borderAccent),
                modifier = Modifier.fillMaxWidth()
            ) {
                Column(
                    modifier = Modifier.padding(12.dp),
                    verticalArrangement = Arrangement.spacedBy(6.dp)
                ) {
                    Text(
                        text = "ORIGINAL SANSKRIT EXTRACT (TRADITIONAL TEXT)",
                        style = AvHoraTheme.typography.inscriptionOverline,
                        color = c.bronze
                    )
                    Text(
                        text = record.originalSanskrit,
                        style = AvHoraTheme.typography.devanagariVerse,
                        color = c.inkPrimary
                    )
                    if (!record.transliteration.isNullOrBlank()) {
                        HorizontalDivider(color = c.borderSubtle, thickness = AvHoraTheme.borders.hairline)
                        Text(
                            text = "IAST TRANSLITERATION",
                            style = AvHoraTheme.typography.inscriptionOverline,
                            color = c.inkMuted
                        )
                        Text(
                            text = record.transliteration,
                            style = AvHoraTheme.typography.bodyCompact,
                            fontStyle = FontStyle.Italic,
                            color = c.inkSecondary
                        )
                    }
                }
            }
        } else {
            Text(
                text = "Original Sanskrit verse text: Unavailable in verified local corpus.",
                style = AvHoraTheme.typography.bodyCompact,
                color = c.warning
            )
        }

        // Expandable Full Bibliographic Record + 6-Step Chart Application
        AvHoraExpandablePanel(
            title = if (applicationReport != null) {
                "Inspect Bibliographic Metadata & 6-Step Chart Application"
            } else {
                "Inspect Bibliographic Metadata, Translation & Commentary"
            },
            subtitle = "Edition · Translator · Page · Literal Meaning vs Modern Commentary" +
                if (applicationReport != null) " · Live 6-Step Birth Chart Application" else "",
            badgeText = if (expanded) "Open" else "Expand",
            badgeTone = AvHoraTone.GOLD,
            expanded = expanded,
            onToggle = { expanded = !expanded },
            testTag = "library_verse_expand_${record.citationId}"
        ) {
            Column(verticalArrangement = Arrangement.spacedBy(12.dp)) {
                // 10-Field Bibliographic Metadata Grid (strictly honest — never invents missing edition/translator/page)
                BibliographicMetadataBlock(record = record)

                // Distinguished Traditional Translation vs Modern Commentary
                HorizontalDivider(color = c.borderSubtle, thickness = AvHoraTheme.borders.hairline)
                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.SpaceBetween,
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    Text(
                        text = "TRADITIONAL TEXTUAL TRANSLATION",
                        style = AvHoraTheme.typography.inscriptionOverline,
                        color = c.bronze
                    )
                    AvHoraStatusBadge(
                        text = record.authorityType.shortLabel,
                        tone = record.authorityType.toBadgeTone()
                    )
                }
                Text(
                    text = record.translation ?: "No verified English translation available.",
                    style = AvHoraTheme.typography.body,
                    color = c.inkPrimary
                )

                if (!record.modernCommentary.isNullOrBlank()) {
                    Surface(
                        shape = AvHoraTheme.radius.buttonShape,
                        color = c.cautionContainer,
                        border = BorderStroke(AvHoraTheme.borders.hairline, c.caution),
                        modifier = Modifier.fillMaxWidth()
                    ) {
                        Column(
                            modifier = Modifier.padding(10.dp),
                            verticalArrangement = Arrangement.spacedBy(4.dp)
                        ) {
                            Row(
                                modifier = Modifier.fillMaxWidth(),
                                horizontalArrangement = Arrangement.SpaceBetween,
                                verticalAlignment = Alignment.CenterVertically
                            ) {
                                Text(
                                    text = "MODERN COMMENTARY & EXPOSITION",
                                    style = AvHoraTheme.typography.inscriptionOverline,
                                    color = c.caution
                                )
                                AvHoraStatusBadge(
                                    text = TextualAuthorityType.MODERN_COMMENTARY.shortLabel,
                                    tone = AvHoraTone.CAUTION
                                )
                            }
                            Text(
                                text = record.modernCommentary,
                                style = AvHoraTheme.typography.bodyCompact,
                                color = c.inkPrimary
                            )
                        }
                    }
                }

                // 6-Step Birth Chart Application when a chart is loaded
                if (applicationReport != null) {
                    HorizontalDivider(color = c.borderSubtle, thickness = AvHoraTheme.borders.hairline)
                    SixStepChartApplicationPanel(report = applicationReport)
                }
            }
        }
    }
}

@Composable
private fun BibliographicMetadataBlock(record: ClassicalVerseRecord) {
    val c = AvHoraTheme.colors
    Surface(
        shape = AvHoraTheme.radius.buttonShape,
        color = c.surface,
        border = BorderStroke(AvHoraTheme.borders.hairline, c.border),
        modifier = Modifier.fillMaxWidth()
    ) {
        Column(
            modifier = Modifier.padding(12.dp),
            verticalArrangement = Arrangement.spacedBy(4.dp)
        ) {
            Text(
                text = "BIBLIOGRAPHIC & PROVENANCE RECORD",
                style = AvHoraTheme.typography.inscriptionOverline,
                color = c.bronze
            )
            BibLine("Citation ID", record.citationId)
            BibLine("Book Title", "${record.bookTitle} (${record.bookId.titleSanskrit})")
            BibLine("Traditional Author", record.authorTraditional)
            BibLine("Chapter", record.chapter)
            BibLine("Verse Reference", record.verse)
            BibLine("Critical Edition", record.edition ?: "Unavailable (critical print edition not yet verified)")
            BibLine("Translator", record.translator ?: "Unavailable (translator attribution not yet verified)")
            BibLine("Page Number", record.pageNumber ?: "Unavailable")
            BibLine("Authority Tier", record.authorityType.displayLabel)
            BibLine("Source Provenance", record.sourceProvenance)
        }
    }
}

@Composable
private fun BibLine(label: String, value: String) {
    val c = AvHoraTheme.colors
    Row(
        modifier = Modifier.fillMaxWidth(),
        horizontalArrangement = Arrangement.spacedBy(8.dp),
        verticalAlignment = Alignment.Top
    ) {
        Text(
            text = "$label:",
            style = AvHoraTheme.typography.caption,
            fontWeight = FontWeight.SemiBold,
            color = c.inkMuted
        )
        Text(
            text = value,
            style = AvHoraTheme.typography.caption,
            color = c.inkPrimary,
            modifier = Modifier.weight(1f)
        )
    }
}

/**
 * Renders the mandatory 6-step birth-chart application report for a classical verse.
 */
@Composable
fun SixStepChartApplicationPanel(
    report: ChartVerseApplicationReport,
    modifier: Modifier = Modifier
) {
    val c = AvHoraTheme.colors
    Surface(
        shape = AvHoraTheme.radius.panelShape,
        color = c.surfaceSubtle,
        border = BorderStroke(AvHoraTheme.borders.standard, c.borderAccent),
        modifier = modifier
            .fillMaxWidth()
            .testTag("six_step_application_${report.record.citationId}")
    ) {
        Column(
            modifier = Modifier.padding(14.dp),
            verticalArrangement = Arrangement.spacedBy(10.dp)
        ) {
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.SpaceBetween,
                verticalAlignment = Alignment.CenterVertically
            ) {
                Text(
                    text = "6-STEP BIRTH-CHART VERSE APPLICATION",
                    style = AvHoraTheme.typography.inscriptionOverline,
                    color = c.gold,
                    modifier = Modifier.weight(1f)
                )
                AvHoraStatusBadge(
                    text = report.step5ConditionStatus.displayLabel,
                    tone = report.step5ConditionStatus.toStatusTone()
                )
            }

            // Step 1: Original Verse when available
            ApplicationStepBlock(
                stepLabel = "1. ORIGINAL VERSE AVAILABILITY",
                body = buildString {
                    append(report.step1AvailabilityNotice)
                    if (!report.step1OriginalVerse.isNullOrBlank()) {
                        append("\n\n")
                        append(report.step1OriginalVerse)
                    }
                    if (!report.step1Transliteration.isNullOrBlank()) {
                        append("\nIAST: ")
                        append(report.step1Transliteration)
                    }
                }
            )

            // Step 2: Literal Meaning (distinguished from Modern Commentary)
            ApplicationStepBlock(
                stepLabel = "2. LITERAL MEANING (DISTINGUISHED FROM MODERN COMMENTARY)",
                body = "${report.step2LiteralMeaning}\n\n[Modern Commentary Boundary]: ${report.step2ModernCommentaryNote}"
            )

            // Step 3: Astrological Principle
            ApplicationStepBlock(
                stepLabel = "3. ASTROLOGICAL PRINCIPLE",
                body = report.step3AstrologicalPrinciple
            )

            // Step 4: Relevant Birth-Chart Factors
            Column(verticalArrangement = Arrangement.spacedBy(4.dp)) {
                Text(
                    text = "4. RELEVANT BIRTH-CHART FACTORS (VERIFIED)",
                    style = AvHoraTheme.typography.inscriptionOverline,
                    color = c.bronze
                )
                report.step4RelevantBirthChartFactors.forEach { factor ->
                    Text(
                        text = "• $factor",
                        style = AvHoraTheme.typography.bodyCompact,
                        color = c.inkPrimary
                    )
                }
            }

            // Step 5: Complete Conditions Satisfied?
            ApplicationStepBlock(
                stepLabel = "5. COMPLETE CONDITIONS EVALUATION (${report.step5ConditionStatus.displayLabel.uppercase()})",
                body = report.step5CompleteConditionsExplanation
            )

            // Step 6: Exceptions & Contradictory Conditions
            Column(verticalArrangement = Arrangement.spacedBy(4.dp)) {
                Text(
                    text = "6. EXCEPTIONS & CONTRADICTORY CONDITIONS",
                    style = AvHoraTheme.typography.inscriptionOverline,
                    color = c.warning
                )
                report.step6ExceptionsAndContradictions.forEach { ex ->
                    Text(
                        text = "• $ex",
                        style = AvHoraTheme.typography.bodyCompact,
                        color = c.inkPrimary
                    )
                }
            }
        }
    }
}

@Composable
private fun ApplicationStepBlock(stepLabel: String, body: String) {
    val c = AvHoraTheme.colors
    Column(verticalArrangement = Arrangement.spacedBy(3.dp)) {
        Text(
            text = stepLabel,
            style = AvHoraTheme.typography.inscriptionOverline,
            color = c.bronze
        )
        Text(
            text = body,
            style = AvHoraTheme.typography.bodyCompact,
            color = c.inkPrimary
        )
    }
}
