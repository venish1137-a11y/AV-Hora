package com.example.ui.interpretation

import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.ExperimentalLayoutApi
import androidx.compose.foundation.layout.FlowRow
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.widthIn
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.MenuBook
import androidx.compose.material.icons.automirrored.filled.Send
import androidx.compose.material.icons.filled.AccountBalance
import androidx.compose.material.icons.filled.AutoAwesome
import androidx.compose.material.icons.filled.CloudUpload
import androidx.compose.material.icons.filled.Edit
import androidx.compose.material.icons.filled.Gavel
import androidx.compose.material.icons.filled.ReportProblem
import androidx.compose.material.icons.filled.Translate
import androidx.compose.material.icons.filled.VerifiedUser
import androidx.compose.material3.CircularProgressIndicator
import androidx.compose.material3.FilterChip
import androidx.compose.material3.FilterChipDefaults
import androidx.compose.material3.HorizontalDivider
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.saveable.rememberSaveable
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import com.example.data.interpretation.EvidenceInterpretationReport
import com.example.data.interpretation.EvidencePipelineBuilder
import com.example.data.interpretation.InterpretationResultCategory
import com.example.data.interpretation.InterpretationTopic
import com.example.data.tradition.AstrologyTraditionRegistry
import com.example.ui.designsystem.AvHoraAnalyticalCard
import com.example.ui.designsystem.AvHoraExpandablePanel
import com.example.ui.designsystem.AvHoraPrimaryButton
import com.example.ui.designsystem.AvHoraSecondaryButton
import com.example.ui.designsystem.AvHoraStatusBadge
import com.example.ui.designsystem.AvHoraTheme
import com.example.ui.designsystem.AvHoraTone
import com.example.ui.designsystem.LocalAvHoraViewportClass
import com.example.ui.viewmodel.AiPreferredLanguage
import com.example.ui.viewmodel.AiReadingUiState
import com.example.ui.viewmodel.HoroscopeUiState

/**
 * AV-HORA — PHASE 6: EVIDENCE-BASED ASTROLOGY INTERPRETATION ENGINE WORKSPACE.
 *
 * Strictly executes and visualizes the 12-step interpretation pipeline:
 * - Steps 1–11 run deterministically on verified chart data inside the user's chosen tradition.
 * - Step 12 invokes Firebase AI Logic (`gemini-3.8-flash` structured JSON) strictly grounded
 *   in the Steps 1–11 dossier, producing categorized conclusions with mandatory 8-part
 *   Evidence Panels, 3-axis confidence/uncertainty separation, and post-generation integrity auditing.
 * - Includes an optional collapsible Plain-Language Term Explainer (streaming) for accessibility.
 */
@OptIn(ExperimentalLayoutApi::class)
@Composable
fun AvHoraInterpretationWorkspaceScreen(
    horoscopeUiState: HoroscopeUiState,
    selectedTraditionId: String,
    onSelectTraditionId: (String) -> Unit,
    selectedTopic: InterpretationTopic,
    onSelectTopic: (InterpretationTopic) -> Unit,
    selectedLanguage: AiPreferredLanguage,
    onSelectLanguage: (AiPreferredLanguage) -> Unit,
    evidenceReportState: AiReadingUiState<EvidenceInterpretationReport>,
    onRunEvidenceInterpretation: (traditionId: String, topic: InterpretationTopic, customQuestion: String?) -> Unit,
    streamConsultationState: AiReadingUiState<String>,
    onAskCustomQuestion: (String) -> Unit,
    onSaveChartWithAiToCloud: () -> Unit,
    onOpenBirthForm: () -> Unit,
    onOpenCitationInLibrary: (String) -> Unit = {},
    onOpenClassicalLibrary: () -> Unit = {},
    isAuthenticated: Boolean = false,
    modifier: Modifier = Modifier
) {
    val viewport = LocalAvHoraViewportClass.current
    val c = AvHoraTheme.colors
    val allTraditions = remember { AstrologyTraditionRegistry.allAdapters() }
    var customQuestion by rememberSaveable { mutableStateOf("") }
    var termQuestion by rememberSaveable { mutableStateOf("") }
    var showTermExplainer by rememberSaveable { mutableStateOf(false) }

    if (horoscopeUiState !is HoroscopeUiState.Success) {
        Box(
            modifier = modifier
                .fillMaxSize()
                .padding(viewport.horizontalScreenPadding),
            contentAlignment = Alignment.Center
        ) {
            AvHoraAnalyticalCard(
                overline = "EVIDENCE-BASED INTERPRETATION ENGINE",
                title = "Verified Chart Data Required",
                subtitle = "The AI interpretation engine never fabricates planetary placements. Calculate or load a birth chart first to initialize Steps 1–12.",
                badgeText = InterpretationResultCategory.INSUFFICIENT_DATA.displayLabel,
                badgeTone = AvHoraTone.WARNING,
                modifier = Modifier.widthIn(max = 560.dp)
            ) {
                AvHoraPrimaryButton(
                    text = "Enter Birth Details",
                    onClick = onOpenBirthForm,
                    leadingIcon = Icons.Default.Edit,
                    testTag = "interpretation_empty_enter_birth"
                )
            }
        }
        return
    }

    val parsed = horoscopeUiState.data
    val liveDossier = remember(parsed, selectedTraditionId, selectedTopic, customQuestion) {
        EvidencePipelineBuilder.buildDossier(
            parsed = parsed,
            traditionId = selectedTraditionId,
            topic = selectedTopic,
            customQuestion = customQuestion.takeIf { selectedTopic == InterpretationTopic.CUSTOM_INQUIRY }
        )
    }

    LazyColumn(
        modifier = modifier
            .fillMaxSize()
            .testTag("av_hora_interpretation_workspace"),
        contentPadding = PaddingValues(viewport.horizontalScreenPadding),
        verticalArrangement = Arrangement.spacedBy(AvHoraTheme.spacing.md)
    ) {
        // 1. Editorial Workspace Header
        item(key = "interp_header") {
            Surface(
                color = c.surface,
                shape = AvHoraTheme.radius.cardShape,
                border = BorderStroke(AvHoraTheme.borders.standard, c.borderAccent),
                shadowElevation = AvHoraTheme.shadows.cardElevation,
                modifier = Modifier.fillMaxWidth()
            ) {
                Column(
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(18.dp),
                    verticalArrangement = Arrangement.spacedBy(8.dp)
                ) {
                    Text(
                        text = "AV-HORA · PHASE 6 EVIDENCE-BASED AI INTERPRETATION ENGINE",
                        style = AvHoraTheme.typography.inscriptionOverline,
                        color = c.gold
                    )
                    Text(
                        text = "Structured 12-Step Research Synthesis",
                        style = AvHoraTheme.typography.editorialDisplay,
                        color = c.inkPrimary
                    )
                    Text(
                        text = "Grounded strictly in verified chart calculations for ${parsed.request.place} (${parsed.request.date} ${parsed.request.time}). Zero guessed longitudes, zero invented Sanskrit citations, zero promised future events.",
                        style = AvHoraTheme.typography.bodyCompact,
                        color = c.inkSecondary
                    )
                    FlowRow(
                        horizontalArrangement = Arrangement.spacedBy(6.dp),
                        verticalArrangement = Arrangement.spacedBy(6.dp)
                    ) {
                        AvHoraStatusBadge(text = liveDossier.traditionName, tone = AvHoraTone.GOLD)
                        AvHoraStatusBadge(
                            text = "${liveDossier.verifiedMetricCount} Verified Fields",
                            tone = AvHoraTone.POSITIVE
                        )
                        if (liveDossier.contradictions.isNotEmpty()) {
                            AvHoraStatusBadge(
                                text = "${liveDossier.contradictions.size} Contradiction(s) Flagged",
                                tone = AvHoraTone.CAUTION
                            )
                        }
                        if (liveDossier.missingOrUnsupportedFactors.isNotEmpty()) {
                            AvHoraStatusBadge(
                                text = "${liveDossier.missingOrUnsupportedFactors.size} Unsupported/Missing",
                                tone = AvHoraTone.WARNING
                            )
                        }
                    }
                    AvHoraSecondaryButton(
                        text = "Open Classical Knowledge Library",
                        onClick = onOpenClassicalLibrary,
                        leadingIcon = Icons.AutoMirrored.Filled.MenuBook,
                        testTag = "interpretation_open_classical_library"
                    )
                }
            }
        }

        // 2. Configuration Card: Tradition + Focus Topic + Output Language + Execute CTA
        item(key = "interp_config_card") {
            AvHoraAnalyticalCard(
                overline = "STEP 1 · INTERPRETATION SCOPE & TRADITION",
                title = "Configure Evidence Pipeline",
                subtitle = "Select an independent astrology tradition, analytical topic, and output language before running Step 12 AI synthesis.",
                leadingIcon = Icons.Default.AccountBalance,
                testTag = "interpretation_config_card"
            ) {
                Text(
                    text = "ASTROLOGY TRADITION (STRICTLY ISOLATED)",
                    style = AvHoraTheme.typography.inscriptionOverline,
                    color = c.bronze
                )
                FlowRow(
                    horizontalArrangement = Arrangement.spacedBy(6.dp),
                    verticalArrangement = Arrangement.spacedBy(6.dp)
                ) {
                    allTraditions.forEach { adapter ->
                        val selected = adapter.id == selectedTraditionId
                        FilterChip(
                            selected = selected,
                            onClick = { onSelectTraditionId(adapter.id) },
                            label = {
                                Text(
                                    text = adapter.spec.displayName,
                                    style = AvHoraTheme.typography.caption,
                                    fontWeight = if (selected) FontWeight.Bold else FontWeight.Medium
                                )
                            },
                            colors = FilterChipDefaults.filterChipColors(
                                selectedContainerColor = c.goldContainer,
                                selectedLabelColor = c.inkPrimary
                            ),
                            modifier = Modifier.testTag("interp_tradition_${adapter.id}")
                        )
                    }
                }

                HorizontalDivider(color = c.borderSubtle, thickness = AvHoraTheme.borders.hairline)

                Text(
                    text = "RESEARCH FOCUS TOPIC",
                    style = AvHoraTheme.typography.inscriptionOverline,
                    color = c.bronze
                )
                FlowRow(
                    horizontalArrangement = Arrangement.spacedBy(6.dp),
                    verticalArrangement = Arrangement.spacedBy(6.dp)
                ) {
                    InterpretationTopic.entries.forEach { topic ->
                        val selected = topic == selectedTopic
                        FilterChip(
                            selected = selected,
                            onClick = { onSelectTopic(topic) },
                            label = {
                                Text(
                                    text = topic.title,
                                    style = AvHoraTheme.typography.caption,
                                    fontWeight = if (selected) FontWeight.Bold else FontWeight.Medium
                                )
                            },
                            colors = FilterChipDefaults.filterChipColors(
                                selectedContainerColor = c.goldContainer,
                                selectedLabelColor = c.inkPrimary
                            ),
                            modifier = Modifier.testTag("interp_topic_${topic.id}")
                        )
                    }
                }

                if (selectedTopic == InterpretationTopic.CUSTOM_INQUIRY) {
                    OutlinedTextField(
                        value = customQuestion,
                        onValueChange = { customQuestion = it },
                        label = { Text("Enter your specific chart research question…") },
                        supportingText = {
                            Text("Evaluated strictly against verified data for ${liveDossier.traditionName}.")
                        },
                        modifier = Modifier
                            .fillMaxWidth()
                            .testTag("interp_custom_question_input")
                    )
                }

                HorizontalDivider(color = c.borderSubtle, thickness = AvHoraTheme.borders.hairline)

                Text(
                    text = "OUTPUT LANGUAGE (${selectedLanguage.displayLabel})",
                    style = AvHoraTheme.typography.inscriptionOverline,
                    color = c.bronze
                )
                FlowRow(
                    horizontalArrangement = Arrangement.spacedBy(6.dp),
                    verticalArrangement = Arrangement.spacedBy(6.dp)
                ) {
                    AiPreferredLanguage.entries.forEach { lang ->
                        val selected = lang == selectedLanguage
                        FilterChip(
                            selected = selected,
                            onClick = { onSelectLanguage(lang) },
                            label = {
                                Text(
                                    text = if (lang == AiPreferredLanguage.SIMPLE_ENGLISH) {
                                        lang.displayLabel
                                    } else {
                                        "${lang.displayLabel} · ${lang.nativeScriptLabel}"
                                    },
                                    style = AvHoraTheme.typography.caption
                                )
                            },
                            colors = FilterChipDefaults.filterChipColors(
                                selectedContainerColor = c.goldContainer,
                                selectedLabelColor = c.inkPrimary
                            ),
                            modifier = Modifier.testTag("ai_lang_chip_${lang.code}")
                        )
                    }
                }

                HorizontalDivider(color = c.borderSubtle, thickness = AvHoraTheme.borders.hairline)

                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.spacedBy(8.dp),
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    val isBusy = evidenceReportState is AiReadingUiState.Loading
                    val canRun = !isBusy && (
                        selectedTopic != InterpretationTopic.CUSTOM_INQUIRY || customQuestion.isNotBlank()
                        )
                    AvHoraPrimaryButton(
                        text = if (isBusy) "Running 12-Step Synthesis…" else "Run 12-Step Evidence Interpretation",
                        onClick = {
                            onRunEvidenceInterpretation(
                                selectedTraditionId,
                                selectedTopic,
                                customQuestion.takeIf { selectedTopic == InterpretationTopic.CUSTOM_INQUIRY }
                            )
                        },
                        enabled = canRun,
                        leadingIcon = Icons.Default.AutoAwesome,
                        modifier = Modifier.weight(1f),
                        testTag = "run_evidence_interpretation_button"
                    )
                    AvHoraSecondaryButton(
                        text = "Sync",
                        onClick = onSaveChartWithAiToCloud,
                        leadingIcon = Icons.Default.CloudUpload,
                        testTag = "save_ai_to_cloud_button"
                    )
                }

                if (!isAuthenticated) {
                    Text(
                        text = "Deterministic Steps 1–11 evidence below is fully accessible in Guest mode. Running Step 12 AI synthesis or Cloud Sync will prompt optional Google Sign-In and resume automatically.",
                        style = AvHoraTheme.typography.caption,
                        color = c.bronze,
                        modifier = Modifier.testTag("interpretation_guest_ai_note")
                    )
                }
            }
        }

        // 3. Taxonomy Legend (All 8 Official Result Categories)
        item(key = "interp_legend") {
            ResultCategoryLegendCard()
        }

        // 4. Step 12 AI Output Section (Loading / Error / Complete Report)
        when (evidenceReportState) {
            is AiReadingUiState.Idle -> {
                item(key = "interp_pre_ai_confidence") {
                    ThreeAxisConfidenceCard(profile = liveDossier.baselineConfidence)
                }
                item(key = "interp_pre_ai_steps") {
                    TwelveStepPipelineAccordion(
                        steps = liveDossier.steps1To11,
                        onOpenCitation = onOpenCitationInLibrary
                    )
                }
            }

            is AiReadingUiState.Loading -> {
                item(key = "interp_loading") {
                    AvHoraAnalyticalCard(
                        overline = "STEP 12 IN PROGRESS",
                        title = "Synthesizing Reasoned Conclusions",
                        subtitle = "Submitting verified Steps 1–11 dossier (${liveDossier.traditionName}) to Firebase AI Logic with strict anti-hallucination schema.",
                        badgeText = "Processing",
                        badgeTone = AvHoraTone.GOLD
                    ) {
                        Row(
                            verticalAlignment = Alignment.CenterVertically,
                            horizontalArrangement = Arrangement.spacedBy(12.dp)
                        ) {
                            CircularProgressIndicator(
                                color = c.gold,
                                modifier = Modifier.size(24.dp),
                                strokeWidth = 2.5.dp
                            )
                            Text(
                                text = "Generating categorized conclusions, 8-part evidence panels, and 3-axis confidence audit…",
                                style = AvHoraTheme.typography.bodyCompact,
                                color = c.inkSecondary
                            )
                        }
                    }
                }
                item(key = "interp_loading_dossier") {
                    TwelveStepPipelineAccordion(
                        steps = liveDossier.steps1To11,
                        onOpenCitation = onOpenCitationInLibrary
                    )
                }
            }

            is AiReadingUiState.Error -> {
                item(key = "interp_error") {
                    AvHoraAnalyticalCard(
                        overline = "INTERPRETATION ENGINE ERROR",
                        title = "Step 12 AI Synthesis Failed",
                        subtitle = evidenceReportState.message,
                        badgeText = InterpretationResultCategory.UNVERIFIED.displayLabel,
                        badgeTone = AvHoraTone.WARNING,
                        leadingIcon = Icons.Default.ReportProblem
                    ) {
                        Text(
                            text = "Deterministic Steps 1–11 below remain verified and unaffected. No fallback or fabricated prediction was substituted.",
                            style = AvHoraTheme.typography.bodyCompact,
                            color = c.inkSecondary
                        )
                    }
                }
                item(key = "interp_error_dossier") {
                    TwelveStepPipelineAccordion(
                        steps = liveDossier.steps1To11,
                        onOpenCitation = onOpenCitationInLibrary
                    )
                }
            }

            is AiReadingUiState.Streaming -> {
                // Structured JSON mode uses Loading -> Success/Error
            }

            is AiReadingUiState.Success -> {
                val report = evidenceReportState.data

                // Executive Summary & Contradiction Banner
                item(key = "interp_exec_summary") {
                    AvHoraAnalyticalCard(
                        overline = "STEP 12 · EXECUTIVE INTERPRETATION (${report.dossier.traditionName.uppercase()})",
                        title = "${report.dossier.topic.title} — Reasoned Overview",
                        badgeText = report.overallCategory.displayLabel,
                        badgeTone = report.overallCategory.toAvHoraTone(),
                        leadingIcon = Icons.Default.Gavel,
                        highlighted = report.contradictionNotice != null,
                        sourceFooter = "Language: ${report.languageLabel} · Evaluated: ${report.dossier.evaluatedAtIso}",
                        testTag = "interpretation_executive_summary_card"
                    ) {
                        Text(
                            text = report.executiveSummary,
                            style = AvHoraTheme.typography.body,
                            color = c.inkPrimary
                        )

                        if (!report.contradictionNotice.isNullOrBlank()) {
                            Surface(
                                shape = AvHoraTheme.radius.buttonShape,
                                color = c.cautionContainer,
                                border = BorderStroke(AvHoraTheme.borders.standard, c.caution),
                                modifier = Modifier.fillMaxWidth()
                            ) {
                                Column(
                                    modifier = Modifier.padding(12.dp),
                                    verticalArrangement = Arrangement.spacedBy(4.dp)
                                ) {
                                    Text(
                                        text = "CONTRADICTORY EVIDENCE STATEMENT",
                                        style = AvHoraTheme.typography.inscriptionOverline,
                                        color = c.caution
                                    )
                                    Text(
                                        text = report.contradictionNotice,
                                        style = AvHoraTheme.typography.bodyCompact,
                                        color = c.inkPrimary
                                    )
                                }
                            }
                        }

                        ThreeAxisConfidenceCard(profile = report.confidenceProfile)
                    }
                }

                // Every Important Conclusion with its Mandatory 8-Part Evidence Panel
                items(
                    count = report.conclusions.size,
                    key = { idx -> "conclusion_${report.conclusions[idx].id}" }
                ) { idx ->
                    StructuredConclusionEvidenceCard(
                        conclusion = report.conclusions[idx],
                        onOpenCitation = onOpenCitationInLibrary
                    )
                }

                // Complete 12-Step Pipeline Trace
                item(key = "interp_full_12_steps") {
                    TwelveStepPipelineAccordion(
                        steps = report.allTwelveSteps,
                        onOpenCitation = onOpenCitationInLibrary
                    )
                }

                // Methodological Limitations & Post-Generation Integrity Audit
                item(key = "interp_integrity_audit") {
                    AvHoraAnalyticalCard(
                        overline = "ANTI-HALLUCINATION & LIMITATIONS LEDGER",
                        title = "Methodological Boundaries & Integrity Audit",
                        leadingIcon = Icons.Default.VerifiedUser,
                        badgeText = "${report.integrityAuditNotes.size} Audit Check(s)",
                        badgeTone = AvHoraTone.POSITIVE,
                        testTag = "interpretation_integrity_audit_card"
                    ) {
                        Text(
                            text = "INTEGRITY AUDIT",
                            style = AvHoraTheme.typography.inscriptionOverline,
                            color = c.bronze
                        )
                        report.integrityAuditNotes.forEach { note ->
                            Text(
                                text = "• $note",
                                style = AvHoraTheme.typography.bodyCompact,
                                color = c.inkPrimary
                            )
                        }

                        if (report.methodologicalLimitations.isNotEmpty()) {
                            HorizontalDivider(color = c.borderSubtle, thickness = AvHoraTheme.borders.hairline)
                            Text(
                                text = "METHODOLOGICAL LIMITATIONS & MISSING DATA",
                                style = AvHoraTheme.typography.inscriptionOverline,
                                color = c.bronze
                            )
                            report.methodologicalLimitations.forEach { lim ->
                                Text(
                                    text = "• $lim",
                                    style = AvHoraTheme.typography.bodyCompact,
                                    color = c.inkSecondary
                                )
                            }
                        }
                    }
                }
            }
        }

        // 5. Optional Collapsible Plain-Language Term & Concept Explainer (Preserves Streaming Q&A)
        item(key = "interp_term_explainer") {
            AvHoraExpandablePanel(
                title = "Plain-Language Term & Concept Explainer (${selectedLanguage.displayLabel})",
                subtitle = "Ask for a direct explanation of any technical astrological term or chart placement in ${selectedLanguage.displayLabel}.",
                leadingIcon = Icons.Default.Translate,
                badgeText = "Optional Utility",
                badgeTone = AvHoraTone.NEUTRAL,
                expanded = showTermExplainer,
                onToggle = { showTermExplainer = !showTermExplainer },
                testTag = "term_explainer_toggle"
            ) {
                Column(verticalArrangement = Arrangement.spacedBy(10.dp)) {
                    Row(
                        modifier = Modifier.fillMaxWidth(),
                        horizontalArrangement = Arrangement.spacedBy(8.dp),
                        verticalAlignment = Alignment.CenterVertically
                    ) {
                        OutlinedTextField(
                            value = termQuestion,
                            onValueChange = { termQuestion = it },
                            label = { Text("Ask about any term or placement…") },
                            modifier = Modifier
                                .weight(1f)
                                .testTag("ai_question_input")
                        )
                        AvHoraPrimaryButton(
                            text = "Explain",
                            onClick = {
                                if (termQuestion.isNotBlank()) onAskCustomQuestion(termQuestion)
                            },
                            enabled = termQuestion.isNotBlank() && streamConsultationState !is AiReadingUiState.Loading,
                            leadingIcon = Icons.AutoMirrored.Filled.Send,
                            testTag = "send_ai_question_button"
                        )
                    }

                    when (streamConsultationState) {
                        is AiReadingUiState.Idle -> {}
                        is AiReadingUiState.Loading -> {
                            Row(
                                verticalAlignment = Alignment.CenterVertically,
                                horizontalArrangement = Arrangement.spacedBy(10.dp)
                            ) {
                                CircularProgressIndicator(
                                    color = c.gold,
                                    modifier = Modifier.size(18.dp),
                                    strokeWidth = 2.dp
                                )
                                Text(
                                    text = "Explaining in ${selectedLanguage.displayLabel}…",
                                    style = AvHoraTheme.typography.bodyCompact,
                                    color = c.inkSecondary
                                )
                            }
                        }
                        is AiReadingUiState.Streaming -> {
                            Surface(
                                color = c.surface,
                                shape = AvHoraTheme.radius.panelShape,
                                border = BorderStroke(AvHoraTheme.borders.hairline, c.border),
                                modifier = Modifier.fillMaxWidth()
                            ) {
                                Text(
                                    text = streamConsultationState.partialText,
                                    style = AvHoraTheme.typography.bodyCompact,
                                    color = c.inkPrimary,
                                    modifier = Modifier.padding(12.dp)
                                )
                            }
                        }
                        is AiReadingUiState.Success -> {
                            Surface(
                                color = c.surface,
                                shape = AvHoraTheme.radius.panelShape,
                                border = BorderStroke(AvHoraTheme.borders.hairline, c.border),
                                modifier = Modifier.fillMaxWidth()
                            ) {
                                Text(
                                    text = streamConsultationState.data,
                                    style = AvHoraTheme.typography.bodyCompact,
                                    color = c.inkPrimary,
                                    modifier = Modifier.padding(12.dp)
                                )
                            }
                        }
                        is AiReadingUiState.Error -> {
                            Text(
                                text = streamConsultationState.message,
                                style = AvHoraTheme.typography.bodyCompact,
                                color = c.warning
                            )
                        }
                    }
                }
            }
        }

        item(key = "interp_bottom_spacer") {
            Spacer(modifier = Modifier.height(16.dp))
        }
    }
}
