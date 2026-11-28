package com.example.ui.traditions

import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.ExperimentalLayoutApi
import androidx.compose.foundation.layout.FlowRow
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.widthIn
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.AccountBalance
import androidx.compose.material.icons.filled.Balance
import androidx.compose.material.icons.filled.CheckCircle
import androidx.compose.material.icons.filled.CompareArrows
import androidx.compose.material.icons.filled.Edit
import androidx.compose.material.icons.filled.HomeWork
import androidx.compose.material.icons.filled.Public
import androidx.compose.material.icons.filled.ReportProblem
import androidx.compose.material.icons.filled.Rule
import androidx.compose.material.icons.filled.SyncProblem
import androidx.compose.material3.CircularProgressIndicator
import androidx.compose.material3.HorizontalDivider
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.material3.minimumInteractiveComponentSize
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
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import com.example.data.tradition.AstrologyTraditionRegistry
import com.example.data.tradition.JaiminiSutrasAdapter
import com.example.data.tradition.KpSystemAdapter
import com.example.data.tradition.TraditionComparisonEngine
import com.example.data.tradition.TraditionComparisonReport
import com.example.data.tradition.VedicJyotishAdapter
import com.example.data.tradition.WesternSiderealAdapter
import com.example.data.tradition.WesternTropicalAdapter
import com.example.ui.designsystem.AvHoraAnalyticalCard
import com.example.ui.designsystem.AvHoraDataTable
import com.example.ui.designsystem.AvHoraMetricTile
import com.example.ui.designsystem.AvHoraPrimaryButton
import com.example.ui.designsystem.AvHoraResponsiveGrid
import com.example.ui.designsystem.AvHoraSecondaryButton
import com.example.ui.designsystem.AvHoraStatusBadge
import com.example.ui.designsystem.AvHoraTableColumn
import com.example.ui.designsystem.AvHoraTheme
import com.example.ui.designsystem.AvHoraTone
import com.example.ui.designsystem.LocalAvHoraViewportClass
import com.example.ui.viewmodel.HoroscopeUiState
import java.util.Locale

private enum class TraditionWorkspaceMode(val label: String) {
    COMPARE_TRADITIONS("Compare Two Traditions"),
    EXPLORE_SINGLE("Explore Single Tradition")
}

@OptIn(ExperimentalLayoutApi::class)
@Composable
fun AvHoraTraditionWorkspaceScreen(
    uiState: HoroscopeUiState,
    onOpenBirthForm: () -> Unit,
    modifier: Modifier = Modifier
) {
    val viewport = LocalAvHoraViewportClass.current
    val c = AvHoraTheme.colors
    val adapters = remember { AstrologyTraditionRegistry.allAdapters() }

    var workspaceMode by rememberSaveable { mutableStateOf(TraditionWorkspaceMode.COMPARE_TRADITIONS) }
    var singleSelectedId by rememberSaveable { mutableStateOf(VedicJyotishAdapter.id) }
    var compareAId by rememberSaveable { mutableStateOf(VedicJyotishAdapter.id) }
    var compareBId by rememberSaveable { mutableStateOf(WesternTropicalAdapter.id) }

    when (uiState) {
        is HoroscopeUiState.AwaitingBirthInput -> {
            Box(
                modifier = modifier
                    .fillMaxSize()
                    .padding(viewport.horizontalScreenPadding),
                contentAlignment = Alignment.Center
            ) {
                AvHoraAnalyticalCard(
                    overline = "MULTI-TRADITION ASTROLOGY ARCHITECTURE",
                    title = "No Active Birth Chart Loaded",
                    subtitle = "Calculate a birth chart to explore Vedic Jyotish, Western Tropical, Western Sidereal, and independent tradition adapters side-by-side.",
                    leadingIcon = Icons.Default.AccountBalance,
                    modifier = Modifier.widthIn(max = 580.dp)
                ) {
                    AvHoraPrimaryButton(
                        text = "Enter Birth Details",
                        onClick = onOpenBirthForm,
                        leadingIcon = Icons.Default.Edit,
                        testTag = "traditions_empty_enter_birth"
                    )
                }
            }
            return
        }

        is HoroscopeUiState.Loading -> {
            Box(modifier = modifier.fillMaxSize(), contentAlignment = Alignment.Center) {
                Column(
                    horizontalAlignment = Alignment.CenterHorizontally,
                    verticalArrangement = Arrangement.spacedBy(12.dp)
                ) {
                    CircularProgressIndicator(color = c.gold)
                    Text(
                        text = "Evaluating independent astrology tradition adapters…",
                        style = AvHoraTheme.typography.bodyCompact,
                        color = c.inkSecondary
                    )
                }
            }
            return
        }

        is HoroscopeUiState.Error -> {
            Box(
                modifier = modifier
                    .fillMaxSize()
                    .padding(viewport.horizontalScreenPadding),
                contentAlignment = Alignment.Center
            ) {
                AvHoraAnalyticalCard(
                    overline = "TRADITION WORKSPACE UNAVAILABLE",
                    title = "Calculation Source Error",
                    subtitle = uiState.message,
                    badgeText = "Error",
                    badgeTone = AvHoraTone.WARNING,
                    modifier = Modifier.widthIn(max = 560.dp)
                ) {
                    AvHoraPrimaryButton(
                        text = "Open Birth Calculator",
                        onClick = onOpenBirthForm,
                        testTag = "traditions_error_retry"
                    )
                }
            }
            return
        }

        is HoroscopeUiState.Success -> {
            val parsed = uiState.data

            val evaluatedSnapshots = remember(parsed, adapters) {
                adapters.associate { adapter -> adapter.id to adapter.evaluate(parsed) }
            }

            val singleSnapshot = evaluatedSnapshots[singleSelectedId] ?: evaluatedSnapshots.values.first()
            val snapshotA = evaluatedSnapshots[compareAId] ?: evaluatedSnapshots.values.first()
            val snapshotB = evaluatedSnapshots[compareBId] ?: evaluatedSnapshots.values.last()
            val comparison = remember(snapshotA, snapshotB) {
                TraditionComparisonEngine.compare(snapshotA, snapshotB)
            }

            LazyColumn(
                modifier = modifier
                    .fillMaxSize()
                    .testTag("av_hora_traditions_workspace"),
                contentPadding = PaddingValues(
                    horizontal = viewport.horizontalScreenPadding,
                    vertical = AvHoraTheme.spacing.sectionGap
                ),
                verticalArrangement = Arrangement.spacedBy(AvHoraTheme.spacing.md)
            ) {
                // Header & Workspace Mode Switcher
                item(key = "traditions_header") {
                    AvHoraAnalyticalCard(
                        overline = "AV-HORA · MULTI-TRADITION ARCHITECTURE",
                        title = "Tradition Selector & Comparison Workspace",
                        subtitle = "Active chart: ${parsed.request.place} (${parsed.request.date} ${parsed.request.time}) · ${adapters.size} independent adapters registered.",
                        leadingIcon = Icons.Default.AccountBalance,
                        badgeText = "Strict Isolation",
                        badgeTone = AvHoraTone.GOLD,
                        testTag = "traditions_header_card"
                    ) {
                        Surface(
                            color = c.surfaceSubtle,
                            shape = AvHoraTheme.radius.cardShape,
                            border = BorderStroke(AvHoraTheme.borders.hairline, c.border),
                            modifier = Modifier.fillMaxWidth()
                        ) {
                            Text(
                                text = "Non-Conflation Architecture: Vedic Sidereal, Western Tropical, Western Sidereal, and independent adapters maintain separate zodiac frames, house systems, aspect rules, and timing systems. Contradictory results are compared side-by-side and never merged into one artificial prediction.",
                                style = AvHoraTheme.typography.caption,
                                color = c.inkSecondary,
                                modifier = Modifier.padding(12.dp)
                            )
                        }

                        FlowRow(
                            horizontalArrangement = Arrangement.spacedBy(10.dp),
                            verticalArrangement = Arrangement.spacedBy(8.dp)
                        ) {
                            TraditionWorkspaceMode.entries.forEach { mode ->
                                val selected = workspaceMode == mode
                                if (selected) {
                                    AvHoraPrimaryButton(
                                        text = mode.label,
                                        onClick = { workspaceMode = mode },
                                        leadingIcon = if (mode == TraditionWorkspaceMode.COMPARE_TRADITIONS) Icons.Default.CompareArrows else Icons.Default.AccountBalance,
                                        testTag = "traditions_mode_${mode.name.lowercase()}"
                                    )
                                } else {
                                    AvHoraSecondaryButton(
                                        text = mode.label,
                                        onClick = { workspaceMode = mode },
                                        leadingIcon = if (mode == TraditionWorkspaceMode.COMPARE_TRADITIONS) Icons.Default.CompareArrows else Icons.Default.AccountBalance,
                                        testTag = "traditions_mode_${mode.name.lowercase()}"
                                    )
                                }
                            }
                        }
                    }
                }

                if (workspaceMode == TraditionWorkspaceMode.EXPLORE_SINGLE) {
                    item(key = "single_tradition_selector") {
                        TraditionSelectorCard(
                            adapters = adapters,
                            selectedTraditionId = singleSelectedId,
                            onSelectTradition = { singleSelectedId = it }
                        )
                    }
                    item(key = "single_tradition_spec") {
                        TraditionTenPillarSpecCard(snapshot = singleSnapshot)
                    }
                    item(key = "single_tradition_live") {
                        TraditionLiveEvaluationPanels(snapshot = singleSnapshot)
                    }
                } else {
                    // Comparison Pair Selector + Quick Presets
                    item(key = "compare_pair_selector") {
                        AvHoraAnalyticalCard(
                            overline = "SIDE-BY-SIDE COMPARISON SETUP",
                            title = "${snapshotA.spec.displayName}  vs  ${snapshotB.spec.displayName}",
                            subtitle = "Select any two independent traditions to inspect exact coordinate shifts, house divergences, interpretative differences, agreements, disagreements, and unavailable calculations.",
                            leadingIcon = Icons.Default.CompareArrows,
                            testTag = "traditions_compare_selector"
                        ) {
                            Text(
                                text = "Quick Presets",
                                style = AvHoraTheme.typography.caption,
                                fontWeight = FontWeight.SemiBold,
                                color = c.inkMuted
                            )
                            FlowRow(
                                horizontalArrangement = Arrangement.spacedBy(8.dp),
                                verticalArrangement = Arrangement.spacedBy(8.dp)
                            ) {
                                val presets = listOf(
                                    Triple("Vedic vs Western Tropical", VedicJyotishAdapter.id, WesternTropicalAdapter.id),
                                    Triple("Vedic vs Western Sidereal", VedicJyotishAdapter.id, WesternSiderealAdapter.id),
                                    Triple("Tropical vs Western Sidereal", WesternTropicalAdapter.id, WesternSiderealAdapter.id),
                                    Triple("Vedic vs KP System", VedicJyotishAdapter.id, KpSystemAdapter.id),
                                    Triple("Vedic vs Jaimini", VedicJyotishAdapter.id, JaiminiSutrasAdapter.id)
                                )
                                presets.forEach { (label, idA, idB) ->
                                    val active = compareAId == idA && compareBId == idB
                                    TraditionChip(
                                        label = label,
                                        selected = active,
                                        onClick = {
                                            compareAId = idA
                                            compareBId = idB
                                        },
                                        testTag = "compare_preset_${idA}_vs_${idB}"
                                    )
                                }
                            }

                            HorizontalDivider(color = c.borderSubtle)

                            AvHoraResponsiveGrid(
                                items = listOf(
                                    Triple("Tradition A", compareAId, true),
                                    Triple("Tradition B", compareBId, false)
                                ),
                                mobileColumns = 1,
                                tabletColumns = 2,
                                desktopColumns = 2
                            ) { (title, activeId, isA) ->
                                Column(verticalArrangement = Arrangement.spacedBy(6.dp)) {
                                    Text(
                                        text = title.uppercase(Locale.US),
                                        style = AvHoraTheme.typography.inscriptionOverline,
                                        color = if (isA) c.gold else c.bronze
                                    )
                                    FlowRow(
                                        horizontalArrangement = Arrangement.spacedBy(6.dp),
                                        verticalArrangement = Arrangement.spacedBy(6.dp)
                                    ) {
                                        adapters.forEach { ad ->
                                            TraditionChip(
                                                label = ad.spec.displayName.substringBefore(" ("),
                                                selected = activeId == ad.id,
                                                onClick = {
                                                    if (isA) compareAId = ad.id else compareBId = ad.id
                                                },
                                                testTag = "compare_${if (isA) "a" else "b"}_${ad.id}"
                                            )
                                        }
                                    }
                                }
                            }
                        }
                    }

                    // Render all 6 required comparison sections
                    item(key = "comparison_workspace_body") {
                        ComparisonReportBody(report = comparison)
                    }
                }
            }
        }
    }
}

@Composable
private fun TraditionChip(
    label: String,
    selected: Boolean,
    onClick: () -> Unit,
    testTag: String
) {
    val c = AvHoraTheme.colors
    Surface(
        color = if (selected) c.goldContainer else c.surfaceSubtle,
        shape = AvHoraTheme.radius.pillShape,
        border = BorderStroke(
            width = if (selected) AvHoraTheme.borders.emphasis else AvHoraTheme.borders.hairline,
            color = if (selected) c.gold else c.border
        ),
        modifier = Modifier
            .minimumInteractiveComponentSize()
            .clickable(onClick = onClick)
            .testTag(testTag)
    ) {
        Text(
            text = label,
            style = AvHoraTheme.typography.caption,
            color = if (selected) c.gold else c.inkSecondary,
            fontWeight = if (selected) FontWeight.SemiBold else FontWeight.Medium,
            modifier = Modifier.padding(horizontal = 12.dp, vertical = 8.dp)
        )
    }
}

@Composable
private fun ComparisonReportBody(
    report: TraditionComparisonReport
) {
    val c = AvHoraTheme.colors
    val nameA = report.snapshotA.spec.displayName.substringBefore(" (")
    val nameB = report.snapshotB.spec.displayName.substringBefore(" (")
    val signShiftCount = report.planetaryPositionDiffs.count { it.isSignDifferent && !it.isOnlyInOneTradition }
    val houseShiftCount = report.houseAssignmentDiffs.count { it.isHouseDifferent && it.houseA.startsWith("H") && it.houseB.startsWith("H") }

    Column(
        modifier = Modifier.fillMaxWidth(),
        verticalArrangement = Arrangement.spacedBy(AvHoraTheme.spacing.md)
    ) {
        // Non-Synthesis Guardrail + Executive Metric Tiles
        AvHoraAnalyticalCard(
            overline = "COMPARISON SUMMARY · NO ARTIFICIAL MERGING",
            title = "Factual Divergence Ledger",
            subtitle = report.nonSynthesisGuardrail,
            leadingIcon = Icons.Default.Balance,
            testTag = "comparison_guardrail_summary"
        ) {
            AvHoraResponsiveGrid(
                items = listOf(
                    Triple("Sign Shifts", "$signShiftCount", "Across shared bodies"),
                    Triple("House Shifts", "$houseShiftCount", "Across house systems"),
                    Triple("Agreements", "${report.areasOfAgreement.size}", "Empirical overlaps"),
                    Triple("Disagreements", "${report.areasOfDisagreement.size}", "Preserved unmerged"),
                    Triple("Unavailable", "${report.unavailableCalculations.size}", "Across both systems")
                ),
                mobileColumns = 2,
                tabletColumns = 3,
                desktopColumns = 5
            ) { (label, valStr, sub) ->
                AvHoraMetricTile(
                    label = label,
                    value = valStr,
                    supportingText = sub,
                    tone = when (label) {
                        "Agreements" -> AvHoraTone.POSITIVE
                        "Disagreements", "Sign Shifts", "House Shifts" -> AvHoraTone.CAUTION
                        else -> AvHoraTone.NEUTRAL
                    }
                )
            }
        }

        // 1. Differences in Planetary Positions
        AvHoraAnalyticalCard(
            overline = "1 · PLANETARY POSITION DIFFERENCES",
            title = "Coordinate & Sign Comparison",
            subtitle = "Ascendant: $nameA = ${report.snapshotA.ascendantSignName} (${report.snapshotA.ascendantDegreeFormatted}) vs $nameB = ${report.snapshotB.ascendantSignName} (${report.snapshotB.ascendantDegreeFormatted})",
            leadingIcon = Icons.Default.Public,
            badgeText = "$signShiftCount Sign Shifts",
            badgeTone = if (signShiftCount > 0) AvHoraTone.CAUTION else AvHoraTone.POSITIVE,
            testTag = "comparison_section_positions"
        ) {
            AvHoraDataTable(
                rows = report.planetaryPositionDiffs,
                columns = listOf(
                    AvHoraTableColumn(
                        id = "body",
                        title = "Body",
                        width = 114.dp,
                        sortKey = { it.displayName },
                        valueProvider = { it.displayName }
                    ),
                    AvHoraTableColumn(
                        id = "pos_a",
                        title = nameA,
                        width = 132.dp,
                        isMonospace = true,
                        valueProvider = { "${it.traditionASign} ${it.traditionADegree}" }
                    ),
                    AvHoraTableColumn(
                        id = "pos_b",
                        title = nameB,
                        width = 132.dp,
                        isMonospace = true,
                        valueProvider = { "${it.traditionBSign} ${it.traditionBDegree}" }
                    ),
                    AvHoraTableColumn(
                        id = "delta",
                        title = "Δ Lon",
                        width = 78.dp,
                        alignment = TextAlign.End,
                        isMonospace = true,
                        sortKey = { it.angularDeltaDeg ?: Double.MAX_VALUE },
                        valueProvider = { row -> row.angularDeltaDeg?.let { String.format(Locale.US, "%.2f°", it) } ?: "N/A" }
                    ),
                    AvHoraTableColumn(
                        id = "sign_status",
                        title = "Sign Match",
                        width = 96.dp,
                        valueProvider = { row ->
                            when {
                                row.isOnlyInOneTradition -> "1 System Only"
                                row.isSignDifferent -> "Shifted"
                                else -> "Same Sign"
                            }
                        }
                    )
                ),
                testTag = "comparison_table_positions"
            )
        }

        // 2. Differences in House Assignments
        AvHoraAnalyticalCard(
            overline = "2 · HOUSE ASSIGNMENT DIFFERENCES",
            title = "${report.snapshotA.spec.houseSystem.systemName}  vs  ${report.snapshotB.spec.houseSystem.systemName}",
            subtitle = "Each house assignment is computed strictly inside its own house system and never silently shared across traditions.",
            leadingIcon = Icons.Default.HomeWork,
            badgeText = "$houseShiftCount House Shifts",
            badgeTone = if (houseShiftCount > 0) AvHoraTone.CAUTION else AvHoraTone.POSITIVE,
            testTag = "comparison_section_houses"
        ) {
            AvHoraDataTable(
                rows = report.houseAssignmentDiffs,
                columns = listOf(
                    AvHoraTableColumn(
                        id = "body",
                        title = "Body",
                        width = 124.dp,
                        sortKey = { it.displayName },
                        valueProvider = { it.displayName }
                    ),
                    AvHoraTableColumn(
                        id = "house_a",
                        title = "$nameA House",
                        width = 104.dp,
                        alignment = TextAlign.Center,
                        isMonospace = true,
                        valueProvider = { it.houseA }
                    ),
                    AvHoraTableColumn(
                        id = "house_b",
                        title = "$nameB House",
                        width = 104.dp,
                        alignment = TextAlign.Center,
                        isMonospace = true,
                        valueProvider = { it.houseB }
                    ),
                    AvHoraTableColumn(
                        id = "status",
                        title = "Comparison",
                        width = 108.dp,
                        valueProvider = { if (it.isHouseDifferent) "Different" else "Aligned" }
                    )
                ),
                testTag = "comparison_table_houses"
            )
        }

        // 3. Different Interpretative Approaches
        AvHoraAnalyticalCard(
            overline = "3 · INTERPRETATIVE & METHODOLOGICAL APPROACHES",
            title = "Framework Comparison Matrix",
            subtitle = "Compares zodiac, house system, aspects, timing paradigms, dignity rules, and canonical sources side-by-side.",
            leadingIcon = Icons.Default.Rule,
            testTag = "comparison_section_approaches"
        ) {
            Column(verticalArrangement = Arrangement.spacedBy(10.dp)) {
                report.interpretativeApproachDiffs.forEach { row ->
                    Surface(
                        color = c.surfaceSubtle,
                        shape = AvHoraTheme.radius.cardShape,
                        border = BorderStroke(AvHoraTheme.borders.hairline, c.border),
                        modifier = Modifier.fillMaxWidth()
                    ) {
                        Column(
                            modifier = Modifier.padding(12.dp),
                            verticalArrangement = Arrangement.spacedBy(6.dp)
                        ) {
                            Text(
                                text = row.dimension.uppercase(Locale.US),
                                style = AvHoraTheme.typography.inscriptionOverline,
                                color = c.gold
                            )
                            AvHoraResponsiveGrid(
                                items = listOf(
                                    nameA to row.traditionAValue,
                                    nameB to row.traditionBValue
                                ),
                                mobileColumns = 1,
                                tabletColumns = 2,
                                desktopColumns = 2
                            ) { (label, txt) ->
                                Column(verticalArrangement = Arrangement.spacedBy(2.dp)) {
                                    Text(
                                        text = label,
                                        style = AvHoraTheme.typography.caption,
                                        fontWeight = FontWeight.SemiBold,
                                        color = c.inkMuted
                                    )
                                    Text(
                                        text = txt,
                                        style = AvHoraTheme.typography.bodyCompact,
                                        color = c.inkPrimary
                                    )
                                }
                            }
                        }
                    }
                }
            }
        }

        // 4 & 5. Areas of Agreement and Disagreement (Side-by-Side)
        AvHoraResponsiveGrid(
            items = listOf(
                Triple("4 · AREAS OF AGREEMENT", report.areasOfAgreement, AvHoraTone.POSITIVE),
                Triple("5 · AREAS OF DISAGREEMENT (UNMERGED)", report.areasOfDisagreement, AvHoraTone.WARNING)
            ),
            mobileColumns = 1,
            tabletColumns = 2,
            desktopColumns = 2
        ) { (heading, points, tone) ->
            AvHoraAnalyticalCard(
                overline = heading,
                title = if (tone == AvHoraTone.POSITIVE) "Empirical Overlaps (${points.size})" else "Methodological & Coordinate Divergences (${points.size})",
                leadingIcon = if (tone == AvHoraTone.POSITIVE) Icons.Default.CheckCircle else Icons.Default.SyncProblem,
                badgeText = "${points.size} Points",
                badgeTone = tone,
                testTag = if (tone == AvHoraTone.POSITIVE) "comparison_section_agreements" else "comparison_section_disagreements"
            ) {
                if (points.isEmpty()) {
                    Text(
                        text = "No points recorded in this category for the selected pair.",
                        style = AvHoraTheme.typography.bodyCompact,
                        color = c.inkMuted
                    )
                } else {
                    Column(verticalArrangement = Arrangement.spacedBy(8.dp)) {
                        points.forEach { pt ->
                            Surface(
                                color = c.surfaceSubtle,
                                shape = AvHoraTheme.radius.cardShape,
                                border = BorderStroke(AvHoraTheme.borders.hairline, c.border),
                                modifier = Modifier.fillMaxWidth()
                            ) {
                                Column(
                                    modifier = Modifier.padding(10.dp),
                                    verticalArrangement = Arrangement.spacedBy(3.dp)
                                ) {
                                    Text(
                                        text = pt.title,
                                        style = AvHoraTheme.typography.cardTitle,
                                        color = c.inkPrimary,
                                        fontWeight = FontWeight.SemiBold
                                    )
                                    Text(
                                        text = pt.detail,
                                        style = AvHoraTheme.typography.bodyCompact,
                                        color = c.inkSecondary
                                    )
                                }
                            }
                        }
                    }
                }
            }
        }

        // 6. Unavailable Calculations Across Both Traditions
        AvHoraAnalyticalCard(
            overline = "6 · UNAVAILABLE & UNSUPPORTED CALCULATIONS",
            title = "Transparency Ledger (${report.unavailableCalculations.size} items)",
            subtitle = "Every unimplemented or missing calculation in either tradition is disclosed openly without substituting foreign techniques or zeros.",
            leadingIcon = Icons.Default.ReportProblem,
            badgeText = "${report.unavailableCalculations.size} Disclosed",
            badgeTone = AvHoraTone.NEUTRAL,
            testTag = "comparison_section_unavailable"
        ) {
            if (report.unavailableCalculations.isEmpty()) {
                Text(
                    text = "All calculations required by both traditions are available.",
                    style = AvHoraTheme.typography.bodyCompact,
                    color = c.inkSecondary
                )
            } else {
                Column(verticalArrangement = Arrangement.spacedBy(8.dp)) {
                    report.unavailableCalculations.forEach { u ->
                        Surface(
                            color = c.surfaceSubtle,
                            shape = AvHoraTheme.radius.cardShape,
                            border = BorderStroke(AvHoraTheme.borders.hairline, c.border),
                            modifier = Modifier.fillMaxWidth()
                        ) {
                            Row(
                                modifier = Modifier
                                    .fillMaxWidth()
                                    .padding(10.dp),
                                horizontalArrangement = Arrangement.SpaceBetween,
                                verticalAlignment = Alignment.Top
                            ) {
                                Column(
                                    modifier = Modifier.weight(1f).padding(end = 8.dp),
                                    verticalArrangement = Arrangement.spacedBy(2.dp)
                                ) {
                                    Text(
                                        text = "${u.traditionName} · ${u.featureName}",
                                        style = AvHoraTheme.typography.bodyCompact,
                                        fontWeight = FontWeight.SemiBold,
                                        color = c.inkPrimary
                                    )
                                    Text(
                                        text = u.reason,
                                        style = AvHoraTheme.typography.caption,
                                        color = c.inkSecondary
                                    )
                                }
                                AvHoraStatusBadge(
                                    text = u.status.shortLabel,
                                    tone = u.status.toAvHoraTone()
                                )
                            }
                        }
                    }
                }
            }
        }
    }
}
