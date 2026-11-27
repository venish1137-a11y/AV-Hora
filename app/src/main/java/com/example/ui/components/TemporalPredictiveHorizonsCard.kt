package com.example.ui.components

import androidx.compose.animation.AnimatedVisibility
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.ExperimentalLayoutApi
import androidx.compose.foundation.layout.FlowRow
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.lazy.LazyRow
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.AutoAwesome
import androidx.compose.material.icons.filled.CalendarMonth
import androidx.compose.material.icons.filled.CheckCircle
import androidx.compose.material.icons.filled.ExpandLess
import androidx.compose.material.icons.filled.ExpandMore
import androidx.compose.material.icons.filled.History
import androidx.compose.material.icons.filled.Schedule
import androidx.compose.material.icons.filled.Update
import androidx.compose.material.icons.filled.Warning
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.FilterChip
import androidx.compose.material3.FilterChipDefaults
import androidx.compose.material3.HorizontalDivider
import androidx.compose.material3.Icon
import androidx.compose.material3.LinearProgressIndicator
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedButton
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableIntStateOf
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.saveable.rememberSaveable
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.unit.dp
import com.example.data.model.LocalTerminologyMode
import com.example.data.model.ParsedHoroscope
import com.example.data.model.PredictiveHorizonPart
import com.example.data.model.SystemLayerIndicator
import com.example.data.model.TemporalDomainBreakdown
import com.example.data.model.TemporalEra
import com.example.data.model.TemporalNodePrediction
import com.example.data.model.TemporalPredictiveAstrologyEngine
import com.example.ui.theme.JetBrainsMonoFontFamily

@OptIn(ExperimentalLayoutApi::class)
@Composable
fun TemporalPredictiveHorizonsCard(
    parsed: ParsedHoroscope,
    onAskGoogleAi: ((moduleTitle: String, prompt: String) -> Unit)? = null,
    modifier: Modifier = Modifier
) {
    val mode = LocalTerminologyMode.current
    var selectedHorizon by rememberSaveable { mutableStateOf(PredictiveHorizonPart.DAILY) }
    var selectedStepOffset by rememberSaveable { mutableIntStateOf(0) }
    var isCompareTrilogyMode by rememberSaveable { mutableStateOf(false) }

    val activeNode = remember(parsed, selectedHorizon, selectedStepOffset, mode) {
        val era = when {
            selectedStepOffset < 0 -> TemporalEra.PAST
            selectedStepOffset > 0 -> TemporalEra.FUTURE
            else -> TemporalEra.CURRENT
        }
        TemporalPredictiveAstrologyEngine.computeHorizonPrediction(
            parsed = parsed,
            horizon = selectedHorizon,
            era = era,
            stepOffset = selectedStepOffset,
            mode = mode
        )
    }

    val trilogyNodes = remember(parsed, selectedHorizon, mode) {
        Triple(
            TemporalPredictiveAstrologyEngine.computeHorizonPrediction(parsed, selectedHorizon, TemporalEra.PAST, -1, mode),
            TemporalPredictiveAstrologyEngine.computeHorizonPrediction(parsed, selectedHorizon, TemporalEra.CURRENT, 0, mode),
            TemporalPredictiveAstrologyEngine.computeHorizonPrediction(parsed, selectedHorizon, TemporalEra.FUTURE, 1, mode)
        )
    }

    Card(
        modifier = modifier
            .border(
                width = 1.2.dp,
                brush = Brush.horizontalGradient(
                    colors = listOf(
                        MaterialTheme.colorScheme.primary.copy(alpha = 0.85f),
                        MaterialTheme.colorScheme.secondary.copy(alpha = 0.65f)
                    )
                ),
                shape = RoundedCornerShape(20.dp)
            )
            .testTag("temporal_predictive_horizons_card"),
        shape = RoundedCornerShape(20.dp),
        colors = CardDefaults.cardColors(
            containerColor = MaterialTheme.colorScheme.surfaceVariant.copy(alpha = 0.92f)
        )
    ) {
        Column(
            modifier = Modifier
                .fillMaxWidth()
                .padding(16.dp),
            verticalArrangement = Arrangement.spacedBy(14.dp)
        ) {
            // 1. Header Banner
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.SpaceBetween,
                verticalAlignment = Alignment.CenterVertically
            ) {
                Column(modifier = Modifier.weight(1f)) {
                    Row(
                        verticalAlignment = Alignment.CenterVertically,
                        horizontalArrangement = Arrangement.spacedBy(8.dp)
                    ) {
                        Surface(
                            color = MaterialTheme.colorScheme.primaryContainer,
                            shape = RoundedCornerShape(8.dp)
                        ) {
                            Text(
                                text = "PAST • CURRENT • FUTURE",
                                style = MaterialTheme.typography.labelSmall,
                                fontFamily = JetBrainsMonoFontFamily,
                                fontWeight = FontWeight.Bold,
                                color = MaterialTheme.colorScheme.primary,
                                modifier = Modifier.padding(horizontal = 8.dp, vertical = 3.dp)
                            )
                        }
                        Text(
                            text = "4 HORIZONS • 10 ENGINES",
                            style = MaterialTheme.typography.labelSmall,
                            fontFamily = JetBrainsMonoFontFamily,
                            color = MaterialTheme.colorScheme.secondary
                        )
                    }
                    Spacer(modifier = Modifier.height(4.dp))
                    Text(
                        text = "Predictive Astrology Time-Machine (Daily • Weekly • Monthly • Yearly)",
                        style = MaterialTheme.typography.titleMedium,
                        fontWeight = FontWeight.Bold,
                        color = MaterialTheme.colorScheme.primary
                    )
                    Text(
                        text = "Synthesizes Vimshottari (to Sookshma), Jaimini Chara, Kalachakra, BNN Nadi, KP Sub-Lords, Sudarshana, Tajika Varshaphal, Profection, Panchapakshi, Kota Chakra, SBC Vedha & 3°45' Kakshya",
                        style = MaterialTheme.typography.labelSmall,
                        color = MaterialTheme.colorScheme.onSurfaceVariant
                    )
                }
            }

            // 2. 4-Part Horizon Selector Tabs (1. Daily | 2. Weekly | 3. Monthly | 4. Yearly)
            Column(verticalArrangement = Arrangement.spacedBy(6.dp)) {
                Text(
                    text = "SELECT PREDICTIVE HORIZON (4 PARTS):",
                    style = MaterialTheme.typography.labelSmall,
                    fontFamily = JetBrainsMonoFontFamily,
                    fontWeight = FontWeight.Bold,
                    color = MaterialTheme.colorScheme.primary
                )
                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.spacedBy(6.dp)
                ) {
                    PredictiveHorizonPart.entries.forEach { part ->
                        val isSelected = selectedHorizon == part
                        Surface(
                            color = if (isSelected) MaterialTheme.colorScheme.primary else MaterialTheme.colorScheme.surface,
                            shape = RoundedCornerShape(12.dp),
                            modifier = Modifier
                                .weight(1f)
                                .border(
                                    1.dp,
                                    if (isSelected) MaterialTheme.colorScheme.primary
                                    else MaterialTheme.colorScheme.outline.copy(alpha = 0.35f),
                                    RoundedCornerShape(12.dp)
                                )
                                .clickable {
                                    selectedHorizon = part
                                }
                                .testTag("horizon_tab_${part.name.lowercase()}")
                        ) {
                            Column(
                                horizontalAlignment = Alignment.CenterHorizontally,
                                modifier = Modifier.padding(vertical = 8.dp, horizontal = 4.dp)
                            ) {
                                Text(
                                    text = part.shortTabTitle,
                                    style = MaterialTheme.typography.labelMedium,
                                    fontWeight = FontWeight.Bold,
                                    color = if (isSelected) MaterialTheme.colorScheme.onPrimary else MaterialTheme.colorScheme.onSurface,
                                    maxLines = 1
                                )
                                Text(
                                    text = when (part) {
                                        PredictiveHorizonPart.DAILY -> "Dina Phala"
                                        PredictiveHorizonPart.WEEKLY -> "Saptahika"
                                        PredictiveHorizonPart.MONTHLY -> "Masa Phala"
                                        PredictiveHorizonPart.YEARLY -> "Varsha Phala"
                                    },
                                    style = MaterialTheme.typography.labelSmall,
                                    color = if (isSelected) MaterialTheme.colorScheme.onPrimary.copy(alpha = 0.85f)
                                    else MaterialTheme.colorScheme.onSurfaceVariant,
                                    maxLines = 1
                                )
                            }
                        }
                    }
                }

                // Active Horizon Description Strip
                Surface(
                    color = MaterialTheme.colorScheme.surface.copy(alpha = 0.75f),
                    shape = RoundedCornerShape(10.dp),
                    modifier = Modifier.fillMaxWidth()
                ) {
                    Column(
                        modifier = Modifier.padding(10.dp),
                        verticalArrangement = Arrangement.spacedBy(2.dp)
                    ) {
                        Text(
                            text = "${selectedHorizon.title} — ${selectedHorizon.sanskritSubtitle}",
                            style = MaterialTheme.typography.labelMedium,
                            fontWeight = FontWeight.Bold,
                            color = MaterialTheme.colorScheme.secondary
                        )
                        Text(
                            text = selectedHorizon.primarySystemsSummary,
                            style = MaterialTheme.typography.bodySmall,
                            color = MaterialTheme.colorScheme.onSurfaceVariant
                        )
                    }
                }
            }

            // 3. Past / Current / Future Era Selector + Interactive -3..+3 Stepper + Trilogy Toggle
            Column(verticalArrangement = Arrangement.spacedBy(8.dp)) {
                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.SpaceBetween,
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    Text(
                        text = "SELECT TEMPORAL ERA (PAST • CURRENT • FUTURE):",
                        style = MaterialTheme.typography.labelSmall,
                        fontFamily = JetBrainsMonoFontFamily,
                        fontWeight = FontWeight.Bold,
                        color = MaterialTheme.colorScheme.primary
                    )
                    Surface(
                        color = if (isCompareTrilogyMode) MaterialTheme.colorScheme.secondaryContainer else MaterialTheme.colorScheme.surface,
                        shape = RoundedCornerShape(50),
                        modifier = Modifier
                            .border(
                                1.dp,
                                MaterialTheme.colorScheme.secondary.copy(alpha = 0.5f),
                                RoundedCornerShape(50)
                            )
                            .clickable { isCompareTrilogyMode = !isCompareTrilogyMode }
                            .testTag("toggle_trilogy_compare_mode")
                    ) {
                        Text(
                            text = if (isCompareTrilogyMode) "✓ Comparing Past → Current → Future" else "☷ Compare All 3 Eras",
                            style = MaterialTheme.typography.labelSmall,
                            fontWeight = FontWeight.SemiBold,
                            color = if (isCompareTrilogyMode) MaterialTheme.colorScheme.onSecondaryContainer else MaterialTheme.colorScheme.secondary,
                            modifier = Modifier.padding(horizontal = 10.dp, vertical = 4.dp)
                        )
                    }
                }

                // Primary 3 Era Buttons (Past | Current | Future)
                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.spacedBy(8.dp)
                ) {
                    val unitSingular = when (selectedHorizon) {
                        PredictiveHorizonPart.DAILY -> "Day"
                        PredictiveHorizonPart.WEEKLY -> "Week"
                        PredictiveHorizonPart.MONTHLY -> "Month"
                        PredictiveHorizonPart.YEARLY -> "Year"
                    }

                    EraSelectionButton(
                        title = "⏪ Past $unitSingular",
                        subtitle = "Karmic Validation",
                        isSelected = !isCompareTrilogyMode && selectedStepOffset < 0,
                        onClick = {
                            isCompareTrilogyMode = false
                            selectedStepOffset = -1
                        },
                        modifier = Modifier
                            .weight(1f)
                            .testTag("era_button_past")
                    )
                    EraSelectionButton(
                        title = "◉ Current $unitSingular",
                        subtitle = "Live Manifestation",
                        isSelected = !isCompareTrilogyMode && selectedStepOffset == 0,
                        onClick = {
                            isCompareTrilogyMode = false
                            selectedStepOffset = 0
                        },
                        modifier = Modifier
                            .weight(1f)
                            .testTag("era_button_current")
                    )
                    EraSelectionButton(
                        title = "⏩ Future $unitSingular",
                        subtitle = "Upcoming Forecast",
                        isSelected = !isCompareTrilogyMode && selectedStepOffset > 0,
                        onClick = {
                            isCompareTrilogyMode = false
                            selectedStepOffset = 1
                        },
                        modifier = Modifier
                            .weight(1f)
                            .testTag("era_button_future")
                    )
                }

                // Fine-Grained Time-Machine Stepper (-3 to +3 Days/Weeks/Months/Years)
                if (!isCompareTrilogyMode) {
                    val unitCode = when (selectedHorizon) {
                        PredictiveHorizonPart.DAILY -> "d"
                        PredictiveHorizonPart.WEEKLY -> "w"
                        PredictiveHorizonPart.MONTHLY -> "m"
                        PredictiveHorizonPart.YEARLY -> "y"
                    }
                    LazyRow(
                        horizontalArrangement = Arrangement.spacedBy(6.dp),
                        modifier = Modifier.fillMaxWidth()
                    ) {
                        items((-3..3).toList()) { offset ->
                            val isStepSelected = selectedStepOffset == offset
                            val chipLabel = when (offset) {
                                -1 -> when (selectedHorizon) {
                                    PredictiveHorizonPart.DAILY -> "-1d (Yesterday)"
                                    PredictiveHorizonPart.WEEKLY -> "-1w (Past Wk)"
                                    PredictiveHorizonPart.MONTHLY -> "-1m (Past Mo)"
                                    PredictiveHorizonPart.YEARLY -> "-1y (Past Yr)"
                                }
                                0 -> when (selectedHorizon) {
                                    PredictiveHorizonPart.DAILY -> "0d (Today)"
                                    PredictiveHorizonPart.WEEKLY -> "0w (This Wk)"
                                    PredictiveHorizonPart.MONTHLY -> "0m (This Mo)"
                                    PredictiveHorizonPart.YEARLY -> "0y (This Yr)"
                                }
                                1 -> when (selectedHorizon) {
                                    PredictiveHorizonPart.DAILY -> "+1d (Tomorrow)"
                                    PredictiveHorizonPart.WEEKLY -> "+1w (Next Wk)"
                                    PredictiveHorizonPart.MONTHLY -> "+1m (Next Mo)"
                                    PredictiveHorizonPart.YEARLY -> "+1y (Next Yr)"
                                }
                                else -> if (offset > 0) "+$offset$unitCode (Future)" else "$offset$unitCode (Past)"
                            }
                            FilterChip(
                                selected = isStepSelected,
                                onClick = { selectedStepOffset = offset },
                                label = {
                                    Text(
                                        text = chipLabel,
                                        style = MaterialTheme.typography.labelSmall,
                                        fontFamily = JetBrainsMonoFontFamily
                                    )
                                },
                                colors = FilterChipDefaults.filterChipColors(
                                    selectedContainerColor = MaterialTheme.colorScheme.primaryContainer,
                                    selectedLabelColor = MaterialTheme.colorScheme.onPrimaryContainer
                                )
                            )
                        }
                    }
                }
            }

            HorizontalDivider(color = MaterialTheme.colorScheme.outline.copy(alpha = 0.25f))

            // 4. Content Area: Either Side-by-Side Trilogy View (Past -> Current -> Future) or Deep Single-Era View
            if (isCompareTrilogyMode) {
                TemporalTrilogyComparisonSection(
                    pastNode = trilogyNodes.first,
                    currentNode = trilogyNodes.second,
                    futureNode = trilogyNodes.third,
                    onInspectSingleEra = { offset ->
                        selectedStepOffset = offset
                        isCompareTrilogyMode = false
                    },
                    onAskGoogleAi = onAskGoogleAi
                )
            } else {
                SingleTemporalNodeDeepView(
                    node = activeNode,
                    onAskGoogleAi = onAskGoogleAi
                )
            }
        }
    }
}

@Composable
private fun EraSelectionButton(
    title: String,
    subtitle: String,
    isSelected: Boolean,
    onClick: () -> Unit,
    modifier: Modifier = Modifier
) {
    Surface(
        color = if (isSelected) MaterialTheme.colorScheme.primaryContainer else MaterialTheme.colorScheme.surface,
        shape = RoundedCornerShape(12.dp),
        modifier = modifier
            .border(
                width = if (isSelected) 1.5.dp else 1.dp,
                color = if (isSelected) MaterialTheme.colorScheme.primary else MaterialTheme.colorScheme.outline.copy(alpha = 0.3f),
                shape = RoundedCornerShape(12.dp)
            )
            .clickable(onClick = onClick)
    ) {
        Column(
            horizontalAlignment = Alignment.CenterHorizontally,
            modifier = Modifier.padding(vertical = 8.dp, horizontal = 6.dp)
        ) {
            Text(
                text = title,
                style = MaterialTheme.typography.labelMedium,
                fontWeight = FontWeight.Bold,
                color = if (isSelected) MaterialTheme.colorScheme.primary else MaterialTheme.colorScheme.onSurface,
                maxLines = 1,
                overflow = TextOverflow.Ellipsis
            )
            Text(
                text = subtitle,
                style = MaterialTheme.typography.labelSmall,
                color = MaterialTheme.colorScheme.onSurfaceVariant,
                maxLines = 1,
                overflow = TextOverflow.Ellipsis
            )
        }
    }
}

@OptIn(ExperimentalLayoutApi::class)
@Composable
private fun SingleTemporalNodeDeepView(
    node: TemporalNodePrediction,
    onAskGoogleAi: ((moduleTitle: String, prompt: String) -> Unit)? = null
) {
    var showAllSystemLayers by rememberSaveable(node.horizon, node.stepOffset) { mutableStateOf(false) }
    var showExecutiveSynthesis by rememberSaveable(node.horizon, node.stepOffset) { mutableStateOf(false) }
    var showTimingDirectives by rememberSaveable(node.horizon, node.stepOffset) { mutableStateOf(false) }

    Column(verticalArrangement = Arrangement.spacedBy(12.dp)) {
        // A. Top Executive Verdict Banner
        Surface(
            color = MaterialTheme.colorScheme.surface,
            shape = RoundedCornerShape(16.dp),
            modifier = Modifier
                .fillMaxWidth()
                .border(
                    1.dp,
                    MaterialTheme.colorScheme.primary.copy(alpha = 0.45f),
                    RoundedCornerShape(16.dp)
                )
        ) {
            Column(
                modifier = Modifier.padding(14.dp),
                verticalArrangement = Arrangement.spacedBy(8.dp)
            ) {
                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.SpaceBetween,
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    Surface(
                        color = when (node.era) {
                            TemporalEra.PAST -> MaterialTheme.colorScheme.secondaryContainer
                            TemporalEra.CURRENT -> MaterialTheme.colorScheme.primaryContainer
                            TemporalEra.FUTURE -> MaterialTheme.colorScheme.tertiaryContainer
                        },
                        shape = RoundedCornerShape(6.dp)
                    ) {
                        Text(
                            text = node.era.badgeText,
                            style = MaterialTheme.typography.labelSmall,
                            fontFamily = JetBrainsMonoFontFamily,
                            fontWeight = FontWeight.Bold,
                            color = MaterialTheme.colorScheme.primary,
                            modifier = Modifier.padding(horizontal = 8.dp, vertical = 3.dp)
                        )
                    }

                    Surface(
                        color = MaterialTheme.colorScheme.primary.copy(alpha = 0.16f),
                        shape = RoundedCornerShape(50)
                    ) {
                        Text(
                            text = "Harmony ${node.overallHarmonyScore}% • ${node.verdictBadge}",
                            style = MaterialTheme.typography.labelSmall,
                            fontFamily = JetBrainsMonoFontFamily,
                            fontWeight = FontWeight.Bold,
                            color = MaterialTheme.colorScheme.primary,
                            modifier = Modifier.padding(horizontal = 10.dp, vertical = 4.dp)
                        )
                    }
                }

                Text(
                    text = node.periodDateRangeLabel,
                    style = MaterialTheme.typography.titleSmall,
                    fontWeight = FontWeight.Bold,
                    color = MaterialTheme.colorScheme.secondary
                )

                Text(
                    text = node.headlineVerdict,
                    style = MaterialTheme.typography.bodyMedium,
                    fontWeight = FontWeight.Bold,
                    color = MaterialTheme.colorScheme.onSurface
                )

                LinearProgressIndicator(
                    progress = { (node.overallHarmonyScore / 100f).coerceIn(0f, 1f) },
                    modifier = Modifier
                        .fillMaxWidth()
                        .height(7.dp)
                        .clip(RoundedCornerShape(50)),
                    color = MaterialTheme.colorScheme.primary,
                    trackColor = MaterialTheme.colorScheme.surfaceVariant
                )

                // Active Dasha & Transit Anchor Strip
                Surface(
                    color = MaterialTheme.colorScheme.surfaceVariant.copy(alpha = 0.65f),
                    shape = RoundedCornerShape(10.dp),
                    modifier = Modifier.fillMaxWidth()
                ) {
                    Column(
                        modifier = Modifier.padding(10.dp),
                        verticalArrangement = Arrangement.spacedBy(4.dp)
                    ) {
                        Text(
                            text = "Dasha Hierarchy: ${node.activeDashaHierarchy}",
                            style = MaterialTheme.typography.labelSmall,
                            fontFamily = JetBrainsMonoFontFamily,
                            fontWeight = FontWeight.SemiBold,
                            color = MaterialTheme.colorScheme.primary
                        )
                        Text(
                            text = "Transit & Progression Anchor: ${node.transitAndProgressionAnchor}",
                            style = MaterialTheme.typography.labelSmall,
                            fontFamily = JetBrainsMonoFontFamily,
                            color = MaterialTheme.colorScheme.onSurfaceVariant
                        )
                    }
                }

                // Collapsible Full Layer 1 Multi-System Executive Synthesis Paragraph (Heading-first)
                Surface(
                    color = MaterialTheme.colorScheme.surfaceVariant.copy(alpha = 0.45f),
                    shape = RoundedCornerShape(10.dp),
                    modifier = Modifier
                        .fillMaxWidth()
                        .clickable { showExecutiveSynthesis = !showExecutiveSynthesis }
                ) {
                    Column(
                        modifier = Modifier.padding(10.dp),
                        verticalArrangement = Arrangement.spacedBy(6.dp)
                    ) {
                        Row(
                            modifier = Modifier.fillMaxWidth(),
                            horizontalArrangement = Arrangement.SpaceBetween,
                            verticalAlignment = Alignment.CenterVertically
                        ) {
                            Text(
                                text = "Executive Forecast Reading (Tap to ${if (showExecutiveSynthesis) "Hide" else "Read"})",
                                style = MaterialTheme.typography.labelSmall,
                                fontWeight = FontWeight.Bold,
                                color = MaterialTheme.colorScheme.primary
                            )
                            Icon(
                                imageVector = if (showExecutiveSynthesis) Icons.Default.ExpandLess else Icons.Default.ExpandMore,
                                contentDescription = "Toggle Forecast Synthesis",
                                tint = MaterialTheme.colorScheme.primary,
                                modifier = Modifier.size(18.dp)
                            )
                        }
                        AnimatedVisibility(visible = showExecutiveSynthesis) {
                            Text(
                                text = node.executiveSynthesis,
                                style = MaterialTheme.typography.bodySmall,
                                color = MaterialTheme.colorScheme.onSurface
                            )
                        }
                    }
                }
            }
        }

        // B. Deepest Specialist Engine Convergence Matrix (Collapsible / Expandable)
        Surface(
            color = MaterialTheme.colorScheme.surface,
            shape = RoundedCornerShape(14.dp),
            modifier = Modifier
                .fillMaxWidth()
                .border(
                    1.dp,
                    MaterialTheme.colorScheme.outline.copy(alpha = 0.3f),
                    RoundedCornerShape(14.dp)
                )
        ) {
            Column(
                modifier = Modifier.padding(12.dp),
                verticalArrangement = Arrangement.spacedBy(8.dp)
            ) {
                Row(
                    modifier = Modifier
                        .fillMaxWidth()
                        .clickable { showAllSystemLayers = !showAllSystemLayers },
                    horizontalArrangement = Arrangement.SpaceBetween,
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    Column(modifier = Modifier.weight(1f)) {
                        Text(
                            text = "DEEPEST MULTI-SYSTEM CONVERGENCE (${node.deepSystemLayers.size} SPECIALIST LAYERS)",
                            style = MaterialTheme.typography.labelSmall,
                            fontFamily = JetBrainsMonoFontFamily,
                            fontWeight = FontWeight.Bold,
                            color = MaterialTheme.colorScheme.primary
                        )
                        Text(
                            text = "Exact mathematical & shastric factors active in this ${node.era.label.lowercase()} ${node.horizon.name.lowercase()} window",
                            style = MaterialTheme.typography.labelSmall,
                            color = MaterialTheme.colorScheme.onSurfaceVariant
                        )
                    }
                    Icon(
                        imageVector = if (showAllSystemLayers) Icons.Default.ExpandLess else Icons.Default.ExpandMore,
                        contentDescription = "Toggle Deep System Layers",
                        tint = MaterialTheme.colorScheme.primary
                    )
                }

                AnimatedVisibility(visible = showAllSystemLayers) {
                    Column(verticalArrangement = Arrangement.spacedBy(8.dp)) {
                        node.deepSystemLayers.forEach { layer ->
                            DeepSystemLayerRow(layer = layer)
                        }
                    }
                }
            }
        }

        // C. 4 Life-Domain Breakdowns (Career, Wealth, Relationships, Health)
        Column(verticalArrangement = Arrangement.spacedBy(8.dp)) {
            Text(
                text = "4-DOMAIN TEMPORAL BREAKDOWN (${node.era.label.uppercase()} ${node.horizon.name}):",
                style = MaterialTheme.typography.labelSmall,
                fontFamily = JetBrainsMonoFontFamily,
                fontWeight = FontWeight.Bold,
                color = MaterialTheme.colorScheme.primary
            )
            node.domainBreakdowns.forEach { domain ->
                TemporalDomainCard(domain = domain)
            }
        }

        // D. Peak Auspicious Window vs. Caution Window + Actionable Vedic Directive (Heading-First)
        Surface(
            color = MaterialTheme.colorScheme.surface,
            shape = RoundedCornerShape(14.dp),
            modifier = Modifier
                .fillMaxWidth()
                .border(
                    1.dp,
                    MaterialTheme.colorScheme.secondary.copy(alpha = 0.4f),
                    RoundedCornerShape(14.dp)
                )
                .clickable { showTimingDirectives = !showTimingDirectives }
        ) {
            Column(
                modifier = Modifier.padding(12.dp),
                verticalArrangement = Arrangement.spacedBy(8.dp)
            ) {
                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.SpaceBetween,
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    Column(modifier = Modifier.weight(1f)) {
                        Text(
                            text = "PEAK MUHURTA, VEDHA CAUTION & REMEDY DIRECTIVE",
                            style = MaterialTheme.typography.labelSmall,
                            fontFamily = JetBrainsMonoFontFamily,
                            fontWeight = FontWeight.Bold,
                            color = MaterialTheme.colorScheme.secondary
                        )
                        if (!showTimingDirectives) {
                            Text(
                                text = "Tap to inspect auspicious windows, cautions & strategic Upaya",
                                style = MaterialTheme.typography.labelSmall,
                                color = MaterialTheme.colorScheme.onSurfaceVariant
                            )
                        }
                    }
                    Icon(
                        imageVector = if (showTimingDirectives) Icons.Default.ExpandLess else Icons.Default.ExpandMore,
                        contentDescription = "Toggle Timing Directives",
                        tint = MaterialTheme.colorScheme.secondary
                    )
                }

                AnimatedVisibility(visible = showTimingDirectives) {
                    Column(verticalArrangement = Arrangement.spacedBy(8.dp)) {
                        Row(
                            verticalAlignment = Alignment.Top,
                            horizontalArrangement = Arrangement.spacedBy(8.dp)
                        ) {
                            Icon(
                                imageVector = Icons.Default.CheckCircle,
                                contentDescription = null,
                                tint = MaterialTheme.colorScheme.primary,
                                modifier = Modifier.size(16.dp)
                            )
                            Column {
                                Text(
                                    text = "Peak Auspicious Execution Window",
                                    style = MaterialTheme.typography.labelSmall,
                                    fontWeight = FontWeight.Bold,
                                    color = MaterialTheme.colorScheme.primary
                                )
                                Text(
                                    text = node.peakAuspiciousWindow,
                                    style = MaterialTheme.typography.bodySmall,
                                    color = MaterialTheme.colorScheme.onSurface
                                )
                            }
                        }

                        HorizontalDivider(color = MaterialTheme.colorScheme.outline.copy(alpha = 0.2f))

                        Row(
                            verticalAlignment = Alignment.Top,
                            horizontalArrangement = Arrangement.spacedBy(8.dp)
                        ) {
                            Icon(
                                imageVector = Icons.Default.Warning,
                                contentDescription = null,
                                tint = MaterialTheme.colorScheme.secondary,
                                modifier = Modifier.size(16.dp)
                            )
                            Column {
                                Text(
                                    text = "Caution / Vedha / Obstructed Window",
                                    style = MaterialTheme.typography.labelSmall,
                                    fontWeight = FontWeight.Bold,
                                    color = MaterialTheme.colorScheme.secondary
                                )
                                Text(
                                    text = node.cautionAndObstructedWindow,
                                    style = MaterialTheme.typography.bodySmall,
                                    color = MaterialTheme.colorScheme.onSurface
                                )
                            }
                        }

                        HorizontalDivider(color = MaterialTheme.colorScheme.outline.copy(alpha = 0.2f))

                        Text(
                            text = "Classical Upaya & Strategic Directive: ${node.actionableRemedyAndDirective}",
                            style = MaterialTheme.typography.bodySmall,
                            fontWeight = FontWeight.Medium,
                            color = MaterialTheme.colorScheme.onSurface
                        )
                    }
                }
            }
        }

        // E. One-Tap AI Deep-Dive Button (only shown when explicitly enabled)
        if (onAskGoogleAi != null) {
            Button(
                onClick = {
                    onAskGoogleAi(
                        "${node.horizon.title} (${node.era.label})",
                        node.geminiFollowUpPrompt
                    )
                },
                colors = ButtonDefaults.buttonColors(
                    containerColor = MaterialTheme.colorScheme.primary,
                    contentColor = MaterialTheme.colorScheme.onPrimary
                ),
                modifier = Modifier
                    .fillMaxWidth()
                    .testTag("ask_ai_temporal_${node.horizon.name.lowercase()}_${node.era.name.lowercase()}")
            ) {
                Icon(
                    imageVector = Icons.Default.AutoAwesome,
                    contentDescription = null,
                    modifier = Modifier.size(16.dp)
                )
                Spacer(modifier = Modifier.width(8.dp))
                Text(
                    text = "✦ Deepen ${node.era.label} ${node.horizon.shortTabTitle.substringAfter(". ")} Prediction with Gemini AI",
                    style = MaterialTheme.typography.labelMedium,
                    fontWeight = FontWeight.Bold
                )
            }
        }
    }
}

@Composable
private fun DeepSystemLayerRow(layer: SystemLayerIndicator) {
    Surface(
        color = MaterialTheme.colorScheme.surfaceVariant.copy(alpha = 0.55f),
        shape = RoundedCornerShape(10.dp),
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
                    text = layer.systemName,
                    style = MaterialTheme.typography.labelMedium,
                    fontWeight = FontWeight.Bold,
                    color = MaterialTheme.colorScheme.primary,
                    modifier = Modifier.weight(1f)
                )
                Surface(
                    color = if (layer.isFavorable) {
                        MaterialTheme.colorScheme.primary.copy(alpha = 0.16f)
                    } else {
                        MaterialTheme.colorScheme.secondary.copy(alpha = 0.18f)
                    },
                    shape = RoundedCornerShape(6.dp)
                ) {
                    Text(
                        text = layer.statusBadge,
                        style = MaterialTheme.typography.labelSmall,
                        fontFamily = JetBrainsMonoFontFamily,
                        fontWeight = FontWeight.Bold,
                        color = if (layer.isFavorable) MaterialTheme.colorScheme.primary else MaterialTheme.colorScheme.secondary,
                        modifier = Modifier.padding(horizontal = 6.dp, vertical = 2.dp)
                    )
                }
            }
            Text(
                text = layer.activeFactor,
                style = MaterialTheme.typography.bodySmall,
                fontWeight = FontWeight.SemiBold,
                color = MaterialTheme.colorScheme.onSurface
            )
            Text(
                text = layer.technicalDetail,
                style = MaterialTheme.typography.bodySmall,
                color = MaterialTheme.colorScheme.onSurfaceVariant
            )
        }
    }
}

@Composable
private fun TemporalDomainCard(domain: TemporalDomainBreakdown) {
    var isExpanded by rememberSaveable(domain.domainName) { mutableStateOf(false) }

    Surface(
        color = MaterialTheme.colorScheme.surface,
        shape = RoundedCornerShape(12.dp),
        modifier = Modifier
            .fillMaxWidth()
            .border(
                1.dp,
                if (isExpanded) MaterialTheme.colorScheme.primary.copy(alpha = 0.45f)
                else MaterialTheme.colorScheme.outline.copy(alpha = 0.25f),
                RoundedCornerShape(12.dp)
            )
            .clickable { isExpanded = !isExpanded }
    ) {
        Column(
            modifier = Modifier.padding(12.dp),
            verticalArrangement = Arrangement.spacedBy(6.dp)
        ) {
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.SpaceBetween,
                verticalAlignment = Alignment.CenterVertically
            ) {
                Text(
                    text = domain.domainName,
                    style = MaterialTheme.typography.labelLarge,
                    fontWeight = FontWeight.Bold,
                    color = MaterialTheme.colorScheme.primary,
                    modifier = Modifier.weight(1f)
                )
                Row(
                    verticalAlignment = Alignment.CenterVertically,
                    horizontalArrangement = Arrangement.spacedBy(6.dp)
                ) {
                    Text(
                        text = "${domain.scorePercent}%",
                        style = MaterialTheme.typography.labelMedium,
                        fontFamily = JetBrainsMonoFontFamily,
                        fontWeight = FontWeight.Bold,
                        color = MaterialTheme.colorScheme.secondary
                    )
                    Icon(
                        imageVector = if (isExpanded) Icons.Default.ExpandLess else Icons.Default.ExpandMore,
                        contentDescription = if (isExpanded) "Collapse domain" else "Expand domain",
                        tint = MaterialTheme.colorScheme.primary,
                        modifier = Modifier.size(18.dp)
                    )
                }
            }
            LinearProgressIndicator(
                progress = { (domain.scorePercent / 100f).coerceIn(0f, 1f) },
                modifier = Modifier
                    .fillMaxWidth()
                    .height(5.dp)
                    .clip(RoundedCornerShape(50)),
                color = MaterialTheme.colorScheme.primary,
                trackColor = MaterialTheme.colorScheme.surfaceVariant
            )
            if (!isExpanded) {
                Text(
                    text = "Drivers: ${domain.keyAstrologicalDriver} • Tap to read full forecast",
                    style = MaterialTheme.typography.labelSmall,
                    color = MaterialTheme.colorScheme.onSurfaceVariant,
                    maxLines = 1,
                    overflow = TextOverflow.Ellipsis
                )
            }
            AnimatedVisibility(visible = isExpanded) {
                Column(verticalArrangement = Arrangement.spacedBy(4.dp)) {
                    Text(
                        text = "Drivers: ${domain.keyAstrologicalDriver}",
                        style = MaterialTheme.typography.labelSmall,
                        fontFamily = JetBrainsMonoFontFamily,
                        color = MaterialTheme.colorScheme.secondary
                    )
                    Text(
                        text = domain.predictionText,
                        style = MaterialTheme.typography.bodySmall,
                        color = MaterialTheme.colorScheme.onSurface
                    )
                }
            }
        }
    }
}

@Composable
private fun TemporalTrilogyComparisonSection(
    pastNode: TemporalNodePrediction,
    currentNode: TemporalNodePrediction,
    futureNode: TemporalNodePrediction,
    onInspectSingleEra: (Int) -> Unit,
    onAskGoogleAi: ((moduleTitle: String, prompt: String) -> Unit)? = null
) {
    Column(verticalArrangement = Arrangement.spacedBy(10.dp)) {
        Text(
            text = "PAST → CURRENT → FUTURE CONTINUITY ARC (${currentNode.horizon.title.uppercase()}):",
            style = MaterialTheme.typography.labelSmall,
            fontFamily = JetBrainsMonoFontFamily,
            fontWeight = FontWeight.Bold,
            color = MaterialTheme.colorScheme.primary
        )

        listOf(
            pastNode to -1,
            currentNode to 0,
            futureNode to 1
        ).forEach { (node, offset) ->
            Surface(
                color = MaterialTheme.colorScheme.surface,
                shape = RoundedCornerShape(14.dp),
                modifier = Modifier
                    .fillMaxWidth()
                    .border(
                        width = if (offset == 0) 1.5.dp else 1.dp,
                        color = if (offset == 0) MaterialTheme.colorScheme.primary else MaterialTheme.colorScheme.outline.copy(alpha = 0.3f),
                        shape = RoundedCornerShape(14.dp)
                    )
                    .clickable { onInspectSingleEra(offset) }
            ) {
                Column(
                    modifier = Modifier.padding(12.dp),
                    verticalArrangement = Arrangement.spacedBy(6.dp)
                ) {
                    Row(
                        modifier = Modifier.fillMaxWidth(),
                        horizontalArrangement = Arrangement.SpaceBetween,
                        verticalAlignment = Alignment.CenterVertically
                    ) {
                        Text(
                            text = "${node.era.label.uppercase()} • ${node.periodDateRangeLabel}",
                            style = MaterialTheme.typography.labelMedium,
                            fontWeight = FontWeight.Bold,
                            color = if (offset == 0) MaterialTheme.colorScheme.primary else MaterialTheme.colorScheme.secondary
                        )
                        Text(
                            text = "${node.overallHarmonyScore}% • ${node.verdictBadge}",
                            style = MaterialTheme.typography.labelSmall,
                            fontFamily = JetBrainsMonoFontFamily,
                            fontWeight = FontWeight.Bold,
                            color = MaterialTheme.colorScheme.primary
                        )
                    }
                    Text(
                        text = node.headlineVerdict,
                        style = MaterialTheme.typography.bodySmall,
                        fontWeight = FontWeight.SemiBold,
                        color = MaterialTheme.colorScheme.onSurface
                    )
                    Row(
                        modifier = Modifier.fillMaxWidth(),
                        horizontalArrangement = Arrangement.SpaceBetween,
                        verticalAlignment = Alignment.CenterVertically
                    ) {
                        Text(
                            text = "Peak: ${node.peakAuspiciousWindow.take(58)}…",
                            style = MaterialTheme.typography.labelSmall,
                            color = MaterialTheme.colorScheme.primary
                        )
                        Text(
                            text = "Tap for full layers →",
                            style = MaterialTheme.typography.labelSmall,
                            fontWeight = FontWeight.Bold,
                            color = MaterialTheme.colorScheme.secondary
                        )
                    }
                }
            }
        }

        if (onAskGoogleAi != null) {
            OutlinedButton(
                onClick = {
                    val combinedPrompt = buildString {
                        append("Synthesize the Past, Current, and Future arc for my ${currentNode.horizon.title}: ")
                        append("PAST (${pastNode.periodDateRangeLabel}): ${pastNode.headlineVerdict}. ")
                        append("CURRENT (${currentNode.periodDateRangeLabel}): ${currentNode.headlineVerdict}. ")
                        append("FUTURE (${futureNode.periodDateRangeLabel}): ${futureNode.headlineVerdict}. ")
                        append("Explain how my past karma connects to my present decisions and future outcomes across Career, Wealth, Marriage, and Health.")
                    }
                    onAskGoogleAi(
                        "${currentNode.horizon.title} (Past → Current → Future Arc)",
                        combinedPrompt
                    )
                },
                modifier = Modifier.fillMaxWidth()
            ) {
                Icon(
                    imageVector = Icons.Default.AutoAwesome,
                    contentDescription = null,
                    tint = MaterialTheme.colorScheme.primary,
                    modifier = Modifier.size(16.dp)
                )
                Spacer(modifier = Modifier.width(8.dp))
                Text(
                    text = "✦ Synthesize Full Past → Current → Future Arc with Gemini AI",
                    style = MaterialTheme.typography.labelMedium,
                    fontWeight = FontWeight.Bold
                )
            }
        }
    }
}
