package com.example.ui.traditions

import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.ExperimentalLayoutApi
import androidx.compose.foundation.layout.FlowRow
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.AccountBalance
import androidx.compose.material.icons.filled.AutoAwesome
import androidx.compose.material.icons.filled.CompareArrows
import androidx.compose.material.icons.filled.Public
import androidx.compose.material.icons.filled.ReportProblem
import androidx.compose.material.icons.filled.Schedule
import androidx.compose.material.icons.filled.Tune
import androidx.compose.material3.HorizontalDivider
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.material3.minimumInteractiveComponentSize
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.saveable.rememberSaveable
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import com.example.data.tradition.AstrologyTraditionAdapter
import com.example.data.tradition.TraditionCalculationStatus
import com.example.data.tradition.TraditionChartSnapshot
import com.example.data.tradition.TraditionTier
import com.example.ui.designsystem.AvHoraAnalyticalCard
import com.example.ui.designsystem.AvHoraDataTable
import com.example.ui.designsystem.AvHoraExpandablePanel
import com.example.ui.designsystem.AvHoraMetricTile
import com.example.ui.designsystem.AvHoraResponsiveGrid
import com.example.ui.designsystem.AvHoraStatusBadge
import com.example.ui.designsystem.AvHoraTableColumn
import com.example.ui.designsystem.AvHoraTheme
import com.example.ui.designsystem.AvHoraTone
import java.util.Locale

fun TraditionCalculationStatus.toAvHoraTone(): AvHoraTone = when (this) {
    TraditionCalculationStatus.VERIFIED -> AvHoraTone.POSITIVE
    TraditionCalculationStatus.LOCAL_APPROXIMATION -> AvHoraTone.CAUTION
    TraditionCalculationStatus.MISSING_DATA -> AvHoraTone.WARNING
    TraditionCalculationStatus.UNSUPPORTED -> AvHoraTone.NEUTRAL
}

@Composable
fun TraditionSelectorCard(
    adapters: List<AstrologyTraditionAdapter>,
    selectedTraditionId: String,
    onSelectTradition: (String) -> Unit,
    modifier: Modifier = Modifier
) {
    val c = AvHoraTheme.colors
    val core = adapters.filter { it.spec.tier == TraditionTier.CORE_MODULE }
    val extensions = adapters.filter { it.spec.tier == TraditionTier.EXTENSION_ADAPTER }

    AvHoraAnalyticalCard(
        overline = "INDEPENDENT TRADITION ADAPTERS",
        title = "Select Astrology Tradition",
        subtitle = "Each tradition operates with its own isolated zodiac, house system, aspect rules, timing methods, and validation rules.",
        leadingIcon = Icons.Default.AccountBalance,
        badgeText = "${adapters.size} Registered",
        badgeTone = AvHoraTone.GOLD,
        testTag = "tradition_selector_card",
        modifier = modifier
    ) {
        Text(
            text = "CORE TRADITION MODULES (3)",
            style = AvHoraTheme.typography.inscriptionOverline,
            color = c.gold
        )
        AvHoraResponsiveGrid(
            items = core,
            mobileColumns = 1,
            tabletColumns = 3,
            desktopColumns = 3
        ) { adapter ->
            TraditionOptionTile(
                adapter = adapter,
                selected = adapter.id == selectedTraditionId,
                onClick = { onSelectTradition(adapter.id) }
            )
        }

        if (extensions.isNotEmpty()) {
            HorizontalDivider(color = c.borderSubtle)
            Text(
                text = "INDEPENDENT EXTENSION ADAPTERS (${extensions.size})",
                style = AvHoraTheme.typography.inscriptionOverline,
                color = c.bronze
            )
            AvHoraResponsiveGrid(
                items = extensions,
                mobileColumns = 1,
                tabletColumns = 3,
                desktopColumns = 3
            ) { adapter ->
                TraditionOptionTile(
                    adapter = adapter,
                    selected = adapter.id == selectedTraditionId,
                    onClick = { onSelectTradition(adapter.id) }
                )
            }
        }
    }
}

@Composable
private fun TraditionOptionTile(
    adapter: AstrologyTraditionAdapter,
    selected: Boolean,
    onClick: () -> Unit
) {
    val c = AvHoraTheme.colors
    Surface(
        color = if (selected) c.goldContainer else c.surfaceSubtle,
        shape = AvHoraTheme.radius.cardShape,
        border = BorderStroke(
            width = if (selected) AvHoraTheme.borders.emphasis else AvHoraTheme.borders.hairline,
            color = if (selected) c.gold else c.border
        ),
        modifier = Modifier
            .fillMaxWidth()
            .minimumInteractiveComponentSize()
            .clickable(onClick = onClick)
            .testTag("tradition_option_${adapter.id}")
    ) {
        Column(
            modifier = Modifier.padding(12.dp),
            verticalArrangement = Arrangement.spacedBy(5.dp)
        ) {
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.SpaceBetween,
                verticalAlignment = Alignment.CenterVertically
            ) {
                Text(
                    text = adapter.spec.displayName,
                    style = AvHoraTheme.typography.cardTitle,
                    color = if (selected) c.gold else c.inkPrimary,
                    fontWeight = FontWeight.SemiBold,
                    modifier = Modifier.weight(1f)
                )
                AvHoraStatusBadge(
                    text = adapter.spec.zodiacSettings.zodiacType.substringBefore(" "),
                    tone = if (selected) AvHoraTone.GOLD else AvHoraTone.NEUTRAL
                )
            }
            Text(
                text = adapter.spec.nativeOrClassicalTitle,
                style = AvHoraTheme.typography.caption,
                color = c.bronze
            )
            Text(
                text = "${adapter.spec.houseSystem.systemName} · ${adapter.spec.aspectRules.paradigmName}",
                style = AvHoraTheme.typography.caption,
                color = c.inkSecondary
            )
        }
    }
}

@Composable
fun TraditionTenPillarSpecCard(
    snapshot: TraditionChartSnapshot,
    modifier: Modifier = Modifier
) {
    val spec = snapshot.spec
    val c = AvHoraTheme.colors
    var expanded by rememberSaveable(spec.id) { mutableStateOf(false) }

    AvHoraExpandablePanel(
        title = "${spec.displayName} — 10-Pillar Methodology Specification",
        expanded = expanded,
        onToggle = { expanded = !expanded },
        overline = "ISOLATED TRADITION CONTRACT",
        subtitle = spec.summary,
        badgeText = spec.zodiacSettings.zodiacType,
        badgeTone = AvHoraTone.GOLD,
        leadingIcon = Icons.Default.Tune,
        testTag = "tradition_spec_panel_${spec.id}",
        modifier = modifier
    ) {
        val pillars = listOf(
            "1. Calculation Configuration" to "${spec.calculationConfiguration.coordinateFrame} · ${spec.calculationConfiguration.referencePlane} · Engine: ${spec.calculationConfiguration.primaryEngineSource}",
            "2. Zodiac Settings" to "${spec.zodiacSettings.zodiacType} · Ayanamsa: ${spec.zodiacSettings.ayanamsaName} · Signs: ${spec.zodiacSettings.signNomenclature}",
            "3. House System" to "${spec.houseSystem.systemName} [${spec.houseSystem.status.shortLabel}] — ${spec.houseSystem.cuspMethod}. ${spec.houseSystem.notes}",
            "4. Planetary Definitions" to spec.planetaryDefinitions.joinToString(", ") { "${it.symbol} ${it.traditionName}" },
            "5. Aspect Rules" to "${spec.aspectRules.paradigmName} (${spec.aspectRules.signBasedOrDegreeBased}) — ${spec.aspectRules.supportedAspects.joinToString("; ")}",
            "6. Chart Structures" to spec.chartStructures.joinToString(" · ") { "${it.code}: ${it.title} [${it.status.shortLabel}]" },
            "7. Timing Techniques" to spec.timingTechniques.joinToString(" · ") { "${it.name} (${it.category}) [${it.status.shortLabel}]" },
            "8. Interpretative Rules" to "${spec.interpretativeRules.primaryFramework} · Dignity: ${spec.interpretativeRules.dignityModel} · Guardrail: ${spec.interpretativeRules.synthesisGuardrail}",
            "9. Source References" to spec.sourceReferences.joinToString(" · "),
            "10. Validation Requirements" to spec.validationRequirements.joinToString(" · ") { "${it.requirement} [${it.currentStatus.shortLabel}]: ${it.detail}" }
        )

        Column(verticalArrangement = Arrangement.spacedBy(8.dp)) {
            pillars.forEach { (heading, detail) ->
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
                            text = heading,
                            style = AvHoraTheme.typography.caption,
                            fontWeight = FontWeight.SemiBold,
                            color = c.gold
                        )
                        Text(
                            text = detail,
                            style = AvHoraTheme.typography.bodyCompact,
                            color = c.inkPrimary
                        )
                    }
                }
            }
        }
    }
}

@OptIn(ExperimentalLayoutApi::class)
@Composable
fun TraditionLiveEvaluationPanels(
    snapshot: TraditionChartSnapshot,
    modifier: Modifier = Modifier
) {
    val c = AvHoraTheme.colors
    val spec = snapshot.spec

    Column(
        modifier = modifier.fillMaxWidth(),
        verticalArrangement = Arrangement.spacedBy(AvHoraTheme.spacing.md)
    ) {
        // 1. Isolated Planetary Placements & House System
        AvHoraAnalyticalCard(
            overline = "${spec.displayName.uppercase(Locale.US)} · EPHEMERIS & HOUSES",
            title = "Planetary Positions & ${spec.houseSystem.systemName}",
            subtitle = "Ascendant: ${snapshot.ascendantSignName} ${snapshot.ascendantDegreeFormatted} · Zodiac: ${spec.zodiacSettings.ayanamsaName}",
            leadingIcon = Icons.Default.Public,
            badgeText = spec.houseSystem.status.shortLabel,
            badgeTone = spec.houseSystem.status.toAvHoraTone(),
            testTag = "tradition_placements_${spec.id}"
        ) {
            AvHoraDataTable(
                rows = snapshot.planetaryPlacements,
                columns = listOf(
                    AvHoraTableColumn(
                        id = "planet",
                        title = "Body",
                        width = 120.dp,
                        sortKey = { it.traditionPlanetName },
                        valueProvider = { "${it.symbol} ${it.traditionPlanetName}" }
                    ),
                    AvHoraTableColumn(
                        id = "sign",
                        title = "Sign",
                        width = 104.dp,
                        sortKey = { it.signIndex1To12 ?: 99 },
                        valueProvider = { it.signName }
                    ),
                    AvHoraTableColumn(
                        id = "dms",
                        title = "Degree",
                        width = 92.dp,
                        alignment = TextAlign.End,
                        isMonospace = true,
                        sortKey = { it.longitude360 ?: Double.MAX_VALUE },
                        valueProvider = { it.formattedDegreeInSign }
                    ),
                    AvHoraTableColumn(
                        id = "house",
                        title = "House",
                        width = 76.dp,
                        alignment = TextAlign.Center,
                        isMonospace = true,
                        sortKey = { it.houseNumber ?: 99 },
                        valueProvider = { it.houseNumber?.let { h -> "H$h" } ?: "N/A" }
                    ),
                    AvHoraTableColumn(
                        id = "note",
                        title = "Tradition State",
                        width = 148.dp,
                        valueProvider = { it.motionOrDignityNote }
                    )
                ),
                testTag = "tradition_table_planets_${spec.id}"
            )
        }

        // 2. Tradition-Specific Aspects
        AvHoraAnalyticalCard(
            overline = "${spec.displayName.uppercase(Locale.US)} · ASPECT RULES",
            title = spec.aspectRules.paradigmName,
            subtitle = spec.aspectRules.orbPolicy,
            leadingIcon = Icons.Default.CompareArrows,
            badgeText = "${snapshot.evaluatedAspects.size} Active",
            badgeTone = AvHoraTone.INFO,
            testTag = "tradition_aspects_${spec.id}"
        ) {
            if (snapshot.evaluatedAspects.isEmpty()) {
                Text(
                    text = "No aspects matched within this tradition's orb rules for the active chart.",
                    style = AvHoraTheme.typography.bodyCompact,
                    color = c.inkSecondary
                )
            } else {
                AvHoraDataTable(
                    rows = snapshot.evaluatedAspects,
                    columns = listOf(
                        AvHoraTableColumn(
                            id = "pair",
                            title = "Bodies",
                            width = 148.dp,
                            valueProvider = { "${it.fromPlanet} — ${it.toPlanet}" }
                        ),
                        AvHoraTableColumn(
                            id = "aspect",
                            title = "Aspect",
                            width = 132.dp,
                            valueProvider = { it.aspectName }
                        ),
                        AvHoraTableColumn(
                            id = "strength",
                            title = "Strength / Orb",
                            width = 148.dp,
                            isMonospace = true,
                            valueProvider = { it.strengthOrOrbLabel }
                        )
                    ),
                    testTag = "tradition_table_aspects_${spec.id}"
                )
            }
        }

        // 3. Tradition-Specific Timing Techniques (Strictly Isolated)
        AvHoraAnalyticalCard(
            overline = "${spec.displayName.uppercase(Locale.US)} · TIMING TECHNIQUES",
            title = "Tradition-Native Timing Periods",
            subtitle = "Only timing techniques native to ${spec.displayName} are listed here; unsupported techniques are never substituted with another tradition's timing system.",
            leadingIcon = Icons.Default.Schedule,
            badgeText = "${snapshot.evaluatedTimings.size} Methods",
            badgeTone = AvHoraTone.BRONZE,
            testTag = "tradition_timings_${spec.id}"
        ) {
            AvHoraResponsiveGrid(
                items = snapshot.evaluatedTimings,
                mobileColumns = 1,
                tabletColumns = 2,
                desktopColumns = 2
            ) { t ->
                AvHoraMetricTile(
                    label = "${t.techniqueName} (${t.category})",
                    value = t.activePeriodLabel ?: t.status.label,
                    supportingText = listOfNotNull(t.dateRangeLabel, t.note).joinToString(" · "),
                    statusText = t.status.label,
                    tone = t.status.toAvHoraTone()
                )
            }
        }

        // 4. Tradition Interpretative Findings
        AvHoraAnalyticalCard(
            overline = "${spec.displayName.uppercase(Locale.US)} · INTERPRETATIVE FRAMEWORK",
            title = spec.interpretativeRules.primaryFramework,
            subtitle = spec.interpretativeRules.synthesisGuardrail,
            leadingIcon = Icons.Default.AutoAwesome,
            badgeText = "Non-Merged Lens",
            badgeTone = AvHoraTone.BRONZE,
            testTag = "tradition_findings_${spec.id}"
        ) {
            Column(verticalArrangement = Arrangement.spacedBy(10.dp)) {
                snapshot.interpretativeFindings.forEach { f ->
                    Surface(
                        color = c.surfaceSubtle,
                        shape = AvHoraTheme.radius.cardShape,
                        border = BorderStroke(AvHoraTheme.borders.hairline, c.border),
                        modifier = Modifier.fillMaxWidth()
                    ) {
                        Column(
                            modifier = Modifier.padding(12.dp),
                            verticalArrangement = Arrangement.spacedBy(4.dp)
                        ) {
                            AvHoraStatusBadge(text = f.category, tone = AvHoraTone.GOLD)
                            Text(
                                text = f.title,
                                style = AvHoraTheme.typography.cardTitle,
                                color = c.inkPrimary,
                                fontWeight = FontWeight.SemiBold
                            )
                            Text(
                                text = "Calculation Basis: ${f.basisCalculation}",
                                style = AvHoraTheme.typography.caption,
                                color = c.inkMuted
                            )
                            Text(
                                text = f.interpretativeStatement,
                                style = AvHoraTheme.typography.bodyCompact,
                                color = c.inkSecondary
                            )
                        }
                    }
                }
            }
        }

        // 5. Unavailable / Unsupported Calculations in This Tradition
        if (snapshot.unavailableCalculations.isNotEmpty()) {
            AvHoraAnalyticalCard(
                overline = "TRANSPARENCY AUDIT",
                title = "Unavailable or Unsupported in ${spec.displayName}",
                subtitle = "Calculations not implemented for this tradition are disclosed explicitly and never approximated from another tradition.",
                leadingIcon = Icons.Default.ReportProblem,
                badgeText = "${snapshot.unavailableCalculations.size} Items",
                badgeTone = AvHoraTone.WARNING,
                testTag = "tradition_unavailable_${spec.id}"
            ) {
                Column(verticalArrangement = Arrangement.spacedBy(8.dp)) {
                    snapshot.unavailableCalculations.forEach { item ->
                        Row(
                            modifier = Modifier.fillMaxWidth(),
                            horizontalArrangement = Arrangement.SpaceBetween,
                            verticalAlignment = Alignment.Top
                        ) {
                            Column(
                                modifier = Modifier.weight(1f).padding(end = 8.dp),
                                verticalArrangement = Arrangement.spacedBy(2.dp)
                            ) {
                                Text(
                                    text = item.featureName,
                                    style = AvHoraTheme.typography.bodyCompact,
                                    fontWeight = FontWeight.SemiBold,
                                    color = c.inkPrimary
                                )
                                Text(
                                    text = item.reason,
                                    style = AvHoraTheme.typography.caption,
                                    color = c.inkSecondary
                                )
                            }
                            AvHoraStatusBadge(
                                text = item.status.shortLabel,
                                tone = item.status.toAvHoraTone()
                            )
                        }
                    }
                }
            }
        }
    }
}
