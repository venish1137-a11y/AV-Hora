package com.example.ui.interpretation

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
import androidx.compose.material.icons.filled.Info
import androidx.compose.material.icons.filled.ReportProblem
import androidx.compose.material.icons.filled.Shield
import androidx.compose.material.icons.filled.Timeline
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
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import com.example.data.interpretation.ConclusionEvidencePanel
import com.example.data.interpretation.ConfidenceLevel
import com.example.data.interpretation.ConfidenceUncertaintyProfile
import com.example.data.interpretation.EvidenceBasedConclusion
import com.example.data.interpretation.InterpretationResultCategory
import com.example.data.interpretation.PipelineStepTrace
import com.example.ui.designsystem.AvHoraAnalyticalCard
import com.example.ui.designsystem.AvHoraExpandablePanel
import com.example.ui.designsystem.AvHoraMetricTile
import com.example.ui.designsystem.AvHoraSecondaryButton
import com.example.ui.designsystem.AvHoraStatusBadge
import com.example.ui.designsystem.AvHoraTheme
import com.example.ui.designsystem.AvHoraTone

private val CITATION_ID_REGEX = Regex("""CIT-[A-Z]+-\d+""")

private fun extractCitationIds(lines: List<String>): List<String> =
    lines.flatMap { line -> CITATION_ID_REGEX.findAll(line).map { it.value }.toList() }
        .distinct()

fun InterpretationResultCategory.toAvHoraTone(): AvHoraTone = when (this) {
    InterpretationResultCategory.VERIFIED_FACT -> AvHoraTone.POSITIVE
    InterpretationResultCategory.CLASSICAL_RULE -> AvHoraTone.GOLD
    InterpretationResultCategory.SUPPORTING_INDICATION -> AvHoraTone.POSITIVE
    InterpretationResultCategory.OPPOSING_INDICATION -> AvHoraTone.WARNING
    InterpretationResultCategory.MIXED_INDICATION -> AvHoraTone.CAUTION
    InterpretationResultCategory.INTERPRETATIVE_CONCLUSION -> AvHoraTone.GOLD
    InterpretationResultCategory.INSUFFICIENT_DATA -> AvHoraTone.WARNING
    InterpretationResultCategory.UNVERIFIED -> AvHoraTone.CAUTION
}

fun ConfidenceLevel.toConfidenceTone(invertForUncertainty: Boolean = false): AvHoraTone =
    if (!invertForUncertainty) {
        when (this) {
            ConfidenceLevel.HIGH -> AvHoraTone.POSITIVE
            ConfidenceLevel.MODERATE -> AvHoraTone.GOLD
            ConfidenceLevel.LIMITED -> AvHoraTone.CAUTION
            ConfidenceLevel.LOW -> AvHoraTone.WARNING
        }
    } else {
        // For Predictive Uncertainty, High uncertainty is highlighted clearly as caution/warning
        when (this) {
            ConfidenceLevel.HIGH -> AvHoraTone.WARNING
            ConfidenceLevel.MODERATE -> AvHoraTone.CAUTION
            ConfidenceLevel.LIMITED -> AvHoraTone.GOLD
            ConfidenceLevel.LOW -> AvHoraTone.NEUTRAL
        }
    }

@Composable
fun ResultCategoryBadge(
    category: InterpretationResultCategory,
    modifier: Modifier = Modifier
) {
    AvHoraStatusBadge(
        text = category.displayLabel,
        tone = category.toAvHoraTone(),
        modifier = modifier
    )
}

/**
 * Displays the 3 separated certainty dimensions so calculation precision is never
 * conflated with interpretative confidence or future predictive certainty.
 */
@Composable
fun ThreeAxisConfidenceCard(
    profile: ConfidenceUncertaintyProfile,
    modifier: Modifier = Modifier,
    compact: Boolean = false
) {
    val c = AvHoraTheme.colors
    Surface(
        shape = AvHoraTheme.radius.panelShape,
        color = c.surfaceSubtle,
        border = BorderStroke(AvHoraTheme.borders.standard, c.borderAccent),
        modifier = modifier.fillMaxWidth()
    ) {
        Column(
            modifier = Modifier
                .fillMaxWidth()
                .padding(14.dp),
            verticalArrangement = Arrangement.spacedBy(10.dp)
        ) {
            Text(
                text = "CONFIDENCE & UNCERTAINTY SEPARATION",
                style = AvHoraTheme.typography.inscriptionOverline,
                color = c.bronze
            )

            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.spacedBy(8.dp)
            ) {
                AvHoraMetricTile(
                    label = "Calculation Conf.",
                    value = profile.calculationConfidence.label,
                    statusText = "Ephemeris Fidelity",
                    tone = profile.calculationConfidence.toConfidenceTone(false),
                    modifier = Modifier.weight(1f)
                )
                AvHoraMetricTile(
                    label = "Interpretative Conf.",
                    value = profile.interpretativeConfidence.label,
                    statusText = "Rule Consensus",
                    tone = profile.interpretativeConfidence.toConfidenceTone(false),
                    modifier = Modifier.weight(1f)
                )
                AvHoraMetricTile(
                    label = "Predictive Uncertainty",
                    value = profile.predictiveUncertainty.label,
                    statusText = "Future Variability",
                    tone = profile.predictiveUncertainty.toConfidenceTone(true),
                    modifier = Modifier.weight(1f)
                )
            }

            if (!compact) {
                HorizontalDivider(color = c.borderSubtle, thickness = AvHoraTheme.borders.hairline)
                ConfidenceRationaleLine(
                    label = "Calculation Confidence (${profile.calculationConfidence.label})",
                    rationale = profile.calculationConfidenceRationale
                )
                ConfidenceRationaleLine(
                    label = "Interpretative Confidence (${profile.interpretativeConfidence.label})",
                    rationale = profile.interpretativeConfidenceRationale
                )
                ConfidenceRationaleLine(
                    label = "Predictive Uncertainty (${profile.predictiveUncertainty.label})",
                    rationale = profile.predictiveUncertaintyRationale
                )
            }
        }
    }
}

@Composable
private fun ConfidenceRationaleLine(label: String, rationale: String) {
    val c = AvHoraTheme.colors
    Column(verticalArrangement = Arrangement.spacedBy(2.dp)) {
        Text(
            text = label,
            style = AvHoraTheme.typography.caption,
            fontWeight = FontWeight.SemiBold,
            color = c.inkPrimary
        )
        Text(
            text = rationale,
            style = AvHoraTheme.typography.bodyCompact,
            color = c.inkSecondary
        )
    }
}

/**
 * Expandable 12-step structured interpretation pipeline audit trail.
 */
@OptIn(ExperimentalLayoutApi::class)
@Composable
fun TwelveStepPipelineAccordion(
    steps: List<PipelineStepTrace>,
    modifier: Modifier = Modifier,
    onOpenCitation: ((String) -> Unit)? = null
) {
    val c = AvHoraTheme.colors
    AvHoraAnalyticalCard(
        overline = "STRUCTURED 12-STEP INTERPRETATION PIPELINE",
        title = "Audit Trail (${steps.size}/12 Steps Executed)",
        subtitle = "Every astronomical fact, rule, supporting/opposing signal, and contradiction is traced in strict order before synthesis.",
        leadingIcon = Icons.Default.Timeline,
        testTag = "interpretation_pipeline_accordion",
        modifier = modifier
    ) {
        Column(verticalArrangement = Arrangement.spacedBy(8.dp)) {
            steps.forEach { step ->
                var expanded by rememberSaveable(step.stepNumber) {
                    mutableStateOf(step.stepNumber == 10 || step.stepNumber == 12)
                }
                val stepCitationIds = extractCitationIds(step.items)
                AvHoraExpandablePanel(
                    title = "Step ${step.stepNumber}: ${step.title}",
                    subtitle = step.summary,
                    badgeText = step.category.displayLabel,
                    badgeTone = step.category.toAvHoraTone(),
                    expanded = expanded,
                    onToggle = { expanded = !expanded },
                    testTag = "pipeline_step_${step.stepNumber}"
                ) {
                    Column(verticalArrangement = Arrangement.spacedBy(6.dp)) {
                        step.items.forEach { line ->
                            Text(
                                text = "• $line",
                                style = AvHoraTheme.typography.bodyCompact,
                                color = c.inkPrimary
                            )
                        }
                        if (onOpenCitation != null && stepCitationIds.isNotEmpty()) {
                            FlowRow(
                                horizontalArrangement = Arrangement.spacedBy(6.dp),
                                verticalArrangement = Arrangement.spacedBy(6.dp),
                                modifier = Modifier.padding(top = 4.dp)
                            ) {
                                stepCitationIds.forEach { citId ->
                                    AvHoraSecondaryButton(
                                        text = "Inspect $citId",
                                        onClick = { onOpenCitation(citId) },
                                        leadingIcon = Icons.AutoMirrored.Filled.MenuBook,
                                        testTag = "pipeline_open_citation_$citId"
                                    )
                                }
                            }
                        }
                    }
                }
            }
        }
    }
}

/**
 * Renders one reasoned conclusion together with its mandatory 8-part Evidence Panel.
 */
@OptIn(ExperimentalLayoutApi::class)
@Composable
fun StructuredConclusionEvidenceCard(
    conclusion: EvidenceBasedConclusion,
    modifier: Modifier = Modifier,
    onOpenCitation: ((String) -> Unit)? = null
) {
    val c = AvHoraTheme.colors
    var evidenceExpanded by rememberSaveable(conclusion.id) { mutableStateOf(true) }

    AvHoraAnalyticalCard(
        overline = if (conclusion.hasExplicitContradiction) {
            "CONTRADICTORY / MIXED TESTIMONY FLAGGED"
        } else {
            "EVIDENCE-BACKED CONCLUSION"
        },
        title = conclusion.title,
        badgeText = conclusion.category.displayLabel,
        badgeTone = conclusion.category.toAvHoraTone(),
        leadingIcon = when (conclusion.category) {
            InterpretationResultCategory.MIXED_INDICATION -> Icons.Default.Balance
            InterpretationResultCategory.OPPOSING_INDICATION,
            InterpretationResultCategory.INSUFFICIENT_DATA -> Icons.Default.ReportProblem
            InterpretationResultCategory.SUPPORTING_INDICATION,
            InterpretationResultCategory.VERIFIED_FACT -> Icons.Default.CheckCircle
            InterpretationResultCategory.CLASSICAL_RULE -> Icons.AutoMirrored.Filled.MenuBook
            else -> Icons.AutoMirrored.Filled.FactCheck
        },
        highlighted = conclusion.hasExplicitContradiction,
        testTag = "conclusion_card_${conclusion.id}",
        modifier = modifier
    ) {
        Text(
            text = conclusion.statement,
            style = AvHoraTheme.typography.body,
            color = c.inkPrimary
        )

        if (conclusion.hasExplicitContradiction) {
            Surface(
                shape = AvHoraTheme.radius.buttonShape,
                color = c.cautionContainer,
                border = BorderStroke(AvHoraTheme.borders.hairline, c.caution),
                modifier = Modifier.fillMaxWidth()
            ) {
                Row(
                    modifier = Modifier.padding(10.dp),
                    horizontalArrangement = Arrangement.spacedBy(8.dp),
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    Text(
                        text = "Explicit Contradiction Notice: Supporting and opposing chart signals genuinely conflict here. Both sides are preserved below without artificial blending.",
                        style = AvHoraTheme.typography.caption,
                        color = c.inkPrimary
                    )
                }
            }
        }

        AvHoraExpandablePanel(
            title = "Mandatory 8-Part Evidence Panel",
            subtitle = "Placements · Houses/Lords · Supporting · Opposing · Classical Rules · Sources · Limitations · Confidence",
            badgeText = if (evidenceExpanded) "Open" else "Inspect Proof",
            badgeTone = AvHoraTone.GOLD,
            leadingIcon = Icons.Default.Shield,
            expanded = evidenceExpanded,
            onToggle = { evidenceExpanded = !evidenceExpanded },
            testTag = "evidence_panel_toggle_${conclusion.id}"
        ) {
            ConclusionEvidencePanelBody(
                panel = conclusion.evidencePanel,
                onOpenCitation = onOpenCitation
            )
        }
    }
}

@OptIn(ExperimentalLayoutApi::class)
@Composable
private fun ConclusionEvidencePanelBody(
    panel: ConclusionEvidencePanel,
    onOpenCitation: ((String) -> Unit)? = null
) {
    val c = AvHoraTheme.colors
    val linkedCitationIds = extractCitationIds(panel.applicableClassicalRules + panel.sourceReferences)
    Column(verticalArrangement = Arrangement.spacedBy(12.dp)) {
        EvidenceBulletGroup(
            heading = "1. RELEVANT PLANETARY PLACEMENTS",
            badge = InterpretationResultCategory.VERIFIED_FACT,
            items = panel.relevantPlanetaryPlacements
        )
        EvidenceBulletGroup(
            heading = "2. RELEVANT HOUSES & LORDS",
            badge = InterpretationResultCategory.VERIFIED_FACT,
            items = panel.relevantHousesAndLords
        )
        EvidenceBulletGroup(
            heading = "3. SUPPORTING FACTORS",
            badge = InterpretationResultCategory.SUPPORTING_INDICATION,
            items = panel.supportingFactors
        )
        EvidenceBulletGroup(
            heading = "4. OPPOSING FACTORS",
            badge = InterpretationResultCategory.OPPOSING_INDICATION,
            items = panel.opposingFactors
        )
        EvidenceBulletGroup(
            heading = "5. APPLICABLE CLASSICAL / TRADITION RULES",
            badge = InterpretationResultCategory.CLASSICAL_RULE,
            items = panel.applicableClassicalRules
        )
        EvidenceBulletGroup(
            heading = "6. GROUNDED SOURCE REFERENCES",
            badge = InterpretationResultCategory.CLASSICAL_RULE,
            items = panel.sourceReferences
        )
        if (onOpenCitation != null && linkedCitationIds.isNotEmpty()) {
            Column(verticalArrangement = Arrangement.spacedBy(6.dp)) {
                Text(
                    text = "OPEN VERIFIED CITATIONS IN CLASSICAL KNOWLEDGE LIBRARY",
                    style = AvHoraTheme.typography.inscriptionOverline,
                    color = c.gold
                )
                FlowRow(
                    horizontalArrangement = Arrangement.spacedBy(6.dp),
                    verticalArrangement = Arrangement.spacedBy(6.dp)
                ) {
                    linkedCitationIds.forEach { citId ->
                        AvHoraSecondaryButton(
                            text = "Open $citId in Library",
                            onClick = { onOpenCitation(citId) },
                            leadingIcon = Icons.AutoMirrored.Filled.MenuBook,
                            testTag = "evidence_open_citation_$citId"
                        )
                    }
                }
            }
        }
        EvidenceBulletGroup(
            heading = "7. INTERPRETATIVE LIMITATIONS",
            badge = InterpretationResultCategory.INSUFFICIENT_DATA,
            items = panel.interpretativeLimitations
        )

        HorizontalDivider(color = c.borderSubtle, thickness = AvHoraTheme.borders.hairline)

        Text(
            text = "8. CONFIDENCE & UNCERTAINTY EXPLANATION",
            style = AvHoraTheme.typography.inscriptionOverline,
            color = c.bronze
        )
        ThreeAxisConfidenceCard(profile = panel.confidenceAndUncertainty, compact = false)
    }
}

@Composable
private fun EvidenceBulletGroup(
    heading: String,
    badge: InterpretationResultCategory,
    items: List<String>
) {
    val c = AvHoraTheme.colors
    Column(verticalArrangement = Arrangement.spacedBy(4.dp)) {
        Row(
            modifier = Modifier.fillMaxWidth(),
            horizontalArrangement = Arrangement.SpaceBetween,
            verticalAlignment = Alignment.CenterVertically
        ) {
            Text(
                text = heading,
                style = AvHoraTheme.typography.inscriptionOverline,
                color = c.bronze,
                modifier = Modifier.weight(1f)
            )
            ResultCategoryBadge(category = badge)
        }
        items.forEach { line ->
            Text(
                text = "• $line",
                style = AvHoraTheme.typography.bodyCompact,
                color = c.inkPrimary
            )
        }
    }
}

/**
 * Compact legend displaying all 8 official result categories for user reference.
 */
@OptIn(ExperimentalLayoutApi::class)
@Composable
fun ResultCategoryLegendCard(modifier: Modifier = Modifier) {
    var expanded by rememberSaveable { mutableStateOf(false) }
    val c = AvHoraTheme.colors

    AvHoraExpandablePanel(
        title = "Result Category Taxonomy (8 Official Classifications)",
        subtitle = "VERIFIED FACT · CLASSICAL RULE · SUPPORTING · OPPOSING · MIXED · CONCLUSION · INSUFFICIENT DATA · UNVERIFIED",
        leadingIcon = Icons.Default.Info,
        expanded = expanded,
        onToggle = { expanded = !expanded },
        testTag = "result_category_legend_toggle",
        modifier = modifier
    ) {
        Column(verticalArrangement = Arrangement.spacedBy(8.dp)) {
            InterpretationResultCategory.entries.forEach { cat ->
                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.spacedBy(10.dp),
                    verticalAlignment = Alignment.Top
                ) {
                    ResultCategoryBadge(category = cat)
                    Text(
                        text = cat.description,
                        style = AvHoraTheme.typography.bodyCompact,
                        color = c.inkSecondary,
                        modifier = Modifier.weight(1f)
                    )
                }
            }
        }
    }
}
