package com.example.ui.components

import androidx.compose.animation.AnimatedVisibility
import androidx.compose.animation.core.FastOutSlowInEasing
import androidx.compose.animation.core.animateFloatAsState
import androidx.compose.animation.core.tween
import androidx.compose.foundation.Canvas
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.ExperimentalLayoutApi
import androidx.compose.foundation.layout.FlowRow
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.heightIn
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.AutoAwesome
import androidx.compose.material.icons.filled.ExpandLess
import androidx.compose.material.icons.filled.ExpandMore
import androidx.compose.material.icons.filled.Shield
import androidx.compose.material.icons.filled.Star
import androidx.compose.material.icons.filled.TrendingUp
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.HorizontalDivider
import androidx.compose.material3.Icon
import androidx.compose.material3.LinearProgressIndicator
import androidx.compose.material3.MaterialTheme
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
import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.geometry.Size
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.StrokeCap
import androidx.compose.ui.graphics.drawscope.Stroke
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.data.model.KpCuspItem
import com.example.data.model.LaghuParashariLagnaRule
import com.example.data.model.ParsedHoroscope
import com.example.data.model.ProfessionalShastraProfile
import com.example.util.CompleteAstrologyPdfContent
import com.example.util.LifeInsightsReadableFormatter
import java.util.Locale

private val GoldAccent = Color(0xFFD4AF37)
private val EmeraldAccent = Color(0xFF10B981)
private val SkyAccent = Color(0xFF38BDF8)
private val VioletAccent = Color(0xFFA78BFA)
private val AmberAccent = Color(0xFFF59E0B)

/**
 * Interactive Cosmic Harmony Arc Gauge + 4-Pillar Purushartha Life-Balance Ring Dashboard.
 */
@Composable
fun CosmicHarmonyAndPillarsDashboard(
    harmonyScore: Int,
    shastra: ProfessionalShastraProfile,
    modifier: Modifier = Modifier
) {
    var selectedPillarIdx by rememberSaveable { mutableIntStateOf(0) }
    val sav = shastra.ashtakavarga
    val total = sav.totalBindus.coerceAtLeast(1)

    val pillars = listOf(
        PillarVisualData(
            title = "Dharma",
            subtitle = "Purpose & Luck",
            houses = "Houses 1, 5, 9",
            score = sav.dharmaTotal,
            percent = (sav.dharmaTotal * 100f / total).toInt(),
            color = VioletAccent,
            guidance = "Governs your life purpose, confidence, creativity, mentors, and good fortune. Higher points bring strong clarity of direction."
        ),
        PillarVisualData(
            title = "Artha",
            subtitle = "Career & Money",
            houses = "Houses 2, 6, 10",
            score = sav.arthaTotal,
            percent = (sav.arthaTotal * 100f / total).toInt(),
            color = EmeraldAccent,
            guidance = "Governs your professional rise, savings, daily discipline, and material stability. Focus here turns talent into lasting prosperity."
        ),
        PillarVisualData(
            title = "Kama",
            subtitle = "Love & Goals",
            houses = "Houses 3, 7, 11",
            score = sav.kamaTotal,
            percent = (sav.kamaTotal * 100f / total).toInt(),
            color = GoldAccent,
            guidance = "Governs relationships, marriage harmony, social network, courage, and realizing big personal ambitions."
        ),
        PillarVisualData(
            title = "Moksha",
            subtitle = "Peace & Wisdom",
            houses = "Houses 4, 8, 12",
            score = sav.mokshaTotal,
            percent = (sav.mokshaTotal * 100f / total).toInt(),
            color = SkyAccent,
            guidance = "Governs inner peace, home comfort, deep emotional intuition, foreign horizons, and spiritual resilience."
        )
    )

    val animatedHarmony by animateFloatAsState(
        targetValue = (harmonyScore.coerceIn(0, 100) / 100f),
        animationSpec = tween(durationMillis = 900, easing = FastOutSlowInEasing),
        label = "harmony_arc"
    )

    Card(
        modifier = modifier
            .border(1.dp, GoldAccent.copy(alpha = 0.45f), RoundedCornerShape(22.dp))
            .testTag("life_insights_harmony_dashboard"),
        shape = RoundedCornerShape(22.dp),
        colors = CardDefaults.cardColors(
            containerColor = MaterialTheme.colorScheme.surface.copy(alpha = 0.94f)
        )
    ) {
        Column(
            modifier = Modifier
                .fillMaxWidth()
                .padding(16.dp),
            verticalArrangement = Arrangement.spacedBy(14.dp)
        ) {
            Row(
                modifier = Modifier.fillMaxWidth(),
                verticalAlignment = Alignment.CenterVertically,
                horizontalArrangement = Arrangement.spacedBy(14.dp)
            ) {
                // Radial Harmony Arc Gauge
                Box(
                    contentAlignment = Alignment.Center,
                    modifier = Modifier.size(98.dp)
                ) {
                    Canvas(modifier = Modifier.size(94.dp)) {
                        val stroke = Stroke(width = 10.dp.toPx(), cap = StrokeCap.Round)
                        val pad = 8.dp.toPx()
                        val arcSize = Size(size.width - pad * 2, size.height - pad * 2)
                        drawArc(
                            color = Color.Gray.copy(alpha = 0.22f),
                            startAngle = 135f,
                            sweepAngle = 270f,
                            useCenter = false,
                            topLeft = Offset(pad, pad),
                            size = arcSize,
                            style = stroke
                        )
                        drawArc(
                            brush = Brush.sweepGradient(
                                listOf(VioletAccent, SkyAccent, EmeraldAccent, GoldAccent)
                            ),
                            startAngle = 135f,
                            sweepAngle = 270f * animatedHarmony,
                            useCenter = false,
                            topLeft = Offset(pad, pad),
                            size = arcSize,
                            style = stroke
                        )
                    }
                    Column(horizontalAlignment = Alignment.CenterHorizontally) {
                        Text(
                            text = "$harmonyScore%",
                            style = MaterialTheme.typography.titleLarge,
                            fontWeight = FontWeight.ExtraBold,
                            color = GoldAccent
                        )
                        Text(
                            text = "Harmony",
                            style = MaterialTheme.typography.labelSmall,
                            color = MaterialTheme.colorScheme.onSurfaceVariant
                        )
                    }
                }

                Column(
                    modifier = Modifier.weight(1f),
                    verticalArrangement = Arrangement.spacedBy(4.dp)
                ) {
                    Text(
                        text = "Your 4 Pillars of Life Energy",
                        style = MaterialTheme.typography.titleMedium,
                        fontWeight = FontWeight.Bold,
                        color = MaterialTheme.colorScheme.onSurface
                    )
                    Text(
                        text = "Tap any pillar below to see how your $total SAV points flow across Purpose, Wealth, Love, and Inner Peace.",
                        style = MaterialTheme.typography.bodySmall,
                        color = MaterialTheme.colorScheme.onSurfaceVariant
                    )
                }
            }

            // 4 Interactive Pillar Rings Row
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.spacedBy(8.dp)
            ) {
                pillars.forEachIndexed { idx, pillar ->
                    val isSelected = selectedPillarIdx == idx
                    val animatedSweep by animateFloatAsState(
                        targetValue = (pillar.score / 115f).coerceIn(0.1f, 1f),
                        animationSpec = tween(durationMillis = 750, easing = FastOutSlowInEasing),
                        label = "pillar_ring_$idx"
                    )
                    Surface(
                        color = if (isSelected) pillar.color.copy(alpha = 0.16f) else MaterialTheme.colorScheme.surfaceVariant.copy(alpha = 0.6f),
                        shape = RoundedCornerShape(16.dp),
                        modifier = Modifier
                            .weight(1f)
                            .border(
                                width = if (isSelected) 1.5.dp else 0.8.dp,
                                color = if (isSelected) pillar.color else MaterialTheme.colorScheme.outline.copy(alpha = 0.35f),
                                shape = RoundedCornerShape(16.dp)
                            )
                            .clickable { selectedPillarIdx = idx }
                            .testTag("life_pillar_tile_${pillar.title.lowercase()}")
                    ) {
                        Column(
                            modifier = Modifier.padding(vertical = 10.dp, horizontal = 4.dp),
                            horizontalAlignment = Alignment.CenterHorizontally,
                            verticalArrangement = Arrangement.spacedBy(4.dp)
                        ) {
                            Box(
                                contentAlignment = Alignment.Center,
                                modifier = Modifier.size(48.dp)
                            ) {
                                Canvas(modifier = Modifier.size(44.dp)) {
                                    val stroke = Stroke(width = 5.dp.toPx(), cap = StrokeCap.Round)
                                    val pad = 4.dp.toPx()
                                    val s = Size(size.width - pad * 2, size.height - pad * 2)
                                    drawArc(
                                        color = pillar.color.copy(alpha = 0.18f),
                                        startAngle = 0f,
                                        sweepAngle = 360f,
                                        useCenter = false,
                                        topLeft = Offset(pad, pad),
                                        size = s,
                                        style = stroke
                                    )
                                    drawArc(
                                        color = pillar.color,
                                        startAngle = -90f,
                                        sweepAngle = 360f * animatedSweep,
                                        useCenter = false,
                                        topLeft = Offset(pad, pad),
                                        size = s,
                                        style = stroke
                                    )
                                }
                                Text(
                                    text = "${pillar.score}",
                                    style = MaterialTheme.typography.labelMedium,
                                    fontWeight = FontWeight.ExtraBold,
                                    color = pillar.color
                                )
                            }
                            Text(
                                text = pillar.title,
                                style = MaterialTheme.typography.labelMedium,
                                fontWeight = FontWeight.Bold,
                                maxLines = 1,
                                overflow = TextOverflow.Ellipsis
                            )
                            Text(
                                text = "${pillar.percent}%",
                                style = MaterialTheme.typography.labelSmall,
                                color = MaterialTheme.colorScheme.onSurfaceVariant
                            )
                        }
                    }
                }
            }

            // Selected Pillar Plain-English Insight Box
            val activePillar = pillars[selectedPillarIdx.coerceIn(0, pillars.lastIndex)]
            Surface(
                color = activePillar.color.copy(alpha = 0.11f),
                shape = RoundedCornerShape(14.dp),
                modifier = Modifier.fillMaxWidth()
            ) {
                Column(
                    modifier = Modifier.padding(12.dp),
                    verticalArrangement = Arrangement.spacedBy(3.dp)
                ) {
                    Text(
                        text = "${activePillar.title} — ${activePillar.subtitle} (${activePillar.houses} • ${activePillar.score} pts)",
                        style = MaterialTheme.typography.labelLarge,
                        fontWeight = FontWeight.Bold,
                        color = activePillar.color
                    )
                    Text(
                        text = activePillar.guidance,
                        style = MaterialTheme.typography.bodySmall,
                        color = MaterialTheme.colorScheme.onSurface
                    )
                }
            }
        }
    }
}

private data class PillarVisualData(
    val title: String,
    val subtitle: String,
    val houses: String,
    val score: Int,
    val percent: Int,
    val color: Color,
    val guidance: String
)

/**
 * Interactive 12-House Strength Bar Chart (337 SAV) — tap any house to reveal its full
 * plain-English meaning, planets inside, sign ruler, and KP Sub-Lord.
 */
@Composable
fun InteractiveTwelveHouseSavGraph(
    parsed: ParsedHoroscope,
    shastra: ProfessionalShastraProfile,
    kpCusps: List<KpCuspItem>,
    modifier: Modifier = Modifier
) {
    val peakHouse = remember(shastra) {
        shastra.ashtakavarga.houseBindus.maxByOrNull { it.bindus }?.houseNumber ?: 1
    }
    var selectedHouse by rememberSaveable(parsed.request.date, parsed.request.time) {
        mutableIntStateOf(peakHouse)
    }

    Card(
        modifier = modifier
            .border(1.dp, EmeraldAccent.copy(alpha = 0.4f), RoundedCornerShape(20.dp))
            .testTag("interactive_12_house_sav_graph"),
        shape = RoundedCornerShape(20.dp),
        colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surface.copy(alpha = 0.94f))
    ) {
        Column(
            modifier = Modifier
                .fillMaxWidth()
                .padding(16.dp),
            verticalArrangement = Arrangement.spacedBy(12.dp)
        ) {
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.SpaceBetween,
                verticalAlignment = Alignment.CenterVertically
            ) {
                Column(modifier = Modifier.weight(1f)) {
                    Text(
                        text = "Interactive 12-House Life Power Map",
                        style = MaterialTheme.typography.titleMedium,
                        fontWeight = FontWeight.Bold
                    )
                    Text(
                        text = "Tap any house bar (H1–H12) to inspect its meaning, planets & KP Sub-Lord",
                        style = MaterialTheme.typography.bodySmall,
                        color = MaterialTheme.colorScheme.onSurfaceVariant
                    )
                }
                Surface(
                    color = EmeraldAccent.copy(alpha = 0.14f),
                    shape = RoundedCornerShape(999.dp)
                ) {
                    Text(
                        text = "${shastra.ashtakavarga.totalBindus} SAV",
                        style = MaterialTheme.typography.labelSmall,
                        fontWeight = FontWeight.Bold,
                        color = EmeraldAccent,
                        modifier = Modifier.padding(horizontal = 10.dp, vertical = 4.dp)
                    )
                }
            }

            // 12 Interactive Vertical Bars
            Row(
                modifier = Modifier
                    .fillMaxWidth()
                    .height(142.dp),
                horizontalArrangement = Arrangement.spacedBy(4.dp),
                verticalAlignment = Alignment.Bottom
            ) {
                shastra.ashtakavarga.houseBindus.forEach { hb ->
                    val isSelected = selectedHouse == hb.houseNumber
                    val barColor = when {
                        hb.bindus >= 30 -> EmeraldAccent
                        hb.bindus >= 25 -> GoldAccent
                        else -> AmberAccent
                    }
                    val fraction = (hb.bindus / 44f).coerceIn(0.18f, 1f)
                    Column(
                        modifier = Modifier
                            .weight(1f)
                            .clip(RoundedCornerShape(8.dp))
                            .background(if (isSelected) barColor.copy(alpha = 0.16f) else Color.Transparent)
                            .clickable { selectedHouse = hb.houseNumber }
                            .padding(vertical = 4.dp)
                            .testTag("sav_bar_h${hb.houseNumber}"),
                        horizontalAlignment = Alignment.CenterHorizontally,
                        verticalArrangement = Arrangement.Bottom
                    ) {
                        Text(
                            text = "${hb.bindus}",
                            fontSize = 9.sp,
                            fontWeight = if (isSelected) FontWeight.ExtraBold else FontWeight.SemiBold,
                            color = barColor
                        )
                        Spacer(modifier = Modifier.height(3.dp))
                        Box(
                            modifier = Modifier
                                .fillMaxWidth(0.72f)
                                .height((86f * fraction).dp)
                                .clip(RoundedCornerShape(topStart = 6.dp, topEnd = 6.dp))
                                .background(
                                    if (isSelected) {
                                        Brush.verticalGradient(listOf(barColor, barColor.copy(alpha = 0.65f)))
                                    } else {
                                        Brush.verticalGradient(listOf(barColor.copy(alpha = 0.78f), barColor.copy(alpha = 0.35f)))
                                    }
                                )
                                .border(
                                    width = if (isSelected) 1.5.dp else 0.dp,
                                    color = if (isSelected) Color.White else Color.Transparent,
                                    shape = RoundedCornerShape(topStart = 6.dp, topEnd = 6.dp)
                                )
                        )
                        Spacer(modifier = Modifier.height(4.dp))
                        Text(
                            text = "H${hb.houseNumber}",
                            fontSize = 9.5.sp,
                            fontWeight = if (isSelected) FontWeight.ExtraBold else FontWeight.Medium,
                            color = if (isSelected) MaterialTheme.colorScheme.onSurface else MaterialTheme.colorScheme.onSurfaceVariant
                        )
                    }
                }
            }

            // Legend Row
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.spacedBy(12.dp)
            ) {
                LegendDot("Peak (30+)", EmeraldAccent)
                LegendDot("Balanced (25–29)", GoldAccent)
                LegendDot("Care (<25)", AmberAccent)
            }

            // Selected House Spotlight Card
            val activeHb = shastra.ashtakavarga.houseBindus.firstOrNull { it.houseNumber == selectedHouse }
            val activeKp = kpCusps.firstOrNull { it.houseNumber == selectedHouse }
            if (activeHb != null) {
                val planetsHere = parsed.grahas.filter { it.house == selectedHouse }
                val planetNames = if (planetsHere.isEmpty()) "No planets seated here (governed by lord ${activeHb.rasi.lord})"
                else planetsHere.joinToString(", ") { "${it.name} (${it.formattedDegree})" }

                Surface(
                    color = MaterialTheme.colorScheme.surfaceVariant.copy(alpha = 0.85f),
                    shape = RoundedCornerShape(14.dp),
                    modifier = Modifier.fillMaxWidth()
                ) {
                    Column(
                        modifier = Modifier.padding(12.dp),
                        verticalArrangement = Arrangement.spacedBy(5.dp)
                    ) {
                        Text(
                            text = CompleteAstrologyPdfContent.simpleHouseName(activeHb.houseNumber),
                            style = MaterialTheme.typography.titleSmall,
                            fontWeight = FontWeight.Bold,
                            color = MaterialTheme.colorScheme.primary
                        )
                        Text(
                            text = "Sign: ${activeHb.rasi.englishName} (${activeHb.rasi.sanskritName}) • Lord: ${activeHb.rasi.lord} • Score: ${activeHb.bindus} bindus",
                            style = MaterialTheme.typography.labelMedium,
                            fontWeight = FontWeight.SemiBold,
                            color = MaterialTheme.colorScheme.onSurface
                        )
                        Text(
                            text = "Verdict: ${CompleteAstrologyPdfContent.explainSavBindus(activeHb.bindus)}",
                            style = MaterialTheme.typography.bodySmall,
                            color = EmeraldAccent,
                            fontWeight = FontWeight.Medium
                        )
                        Text(
                            text = "Planets Inside: $planetNames",
                            style = MaterialTheme.typography.bodySmall,
                            color = MaterialTheme.colorScheme.onSurfaceVariant
                        )
                        if (activeKp != null) {
                            Text(
                                text = "KP Sub-Lord Verdict: ${activeKp.subLord} (Star Lord ${activeKp.starLord}) -> Activates Houses [${activeKp.primarySignificators}]",
                                style = MaterialTheme.typography.labelSmall,
                                color = SkyAccent
                            )
                        }
                    }
                }
            }
        }
    }
}

@Composable
private fun LegendDot(label: String, color: Color) {
    Row(
        verticalAlignment = Alignment.CenterVertically,
        horizontalArrangement = Arrangement.spacedBy(5.dp)
    ) {
        Box(
            modifier = Modifier
                .size(8.dp)
                .clip(CircleShape)
                .background(color)
        )
        Text(
            text = label,
            style = MaterialTheme.typography.labelSmall,
            color = MaterialTheme.colorScheme.onSurfaceVariant
        )
    }
}

/**
 * Interactive 9-Planet Strength Arena with Shadbala progress bars & tap-to-expand plain-English meaning.
 */
@OptIn(ExperimentalLayoutApi::class)
@Composable
fun InteractiveNinePlanetArena(
    parsed: ParsedHoroscope,
    shastra: ProfessionalShastraProfile,
    modifier: Modifier = Modifier
) {
    var expandedPlanetId by rememberSaveable { mutableStateOf(parsed.grahas.firstOrNull()?.id ?: "sun") }

    Column(
        modifier = modifier,
        verticalArrangement = Arrangement.spacedBy(10.dp)
    ) {
        parsed.grahas.forEach { g ->
            val m = shastra.planetMetrics[g.id]
            val pct = m?.shadbalaPercent ?: 100
            val rupas = String.format(Locale.US, "%.2f", m?.shadbalaRupas ?: 6.0)
            val isExpanded = expandedPlanetId == g.id
            val barColor = when {
                pct >= 115 -> EmeraldAccent
                pct >= 95 -> SkyAccent
                else -> AmberAccent
            }

            Card(
                modifier = Modifier
                    .fillMaxWidth()
                    .border(
                        width = if (isExpanded) 1.3.dp else 0.8.dp,
                        color = if (isExpanded) barColor else MaterialTheme.colorScheme.outline.copy(alpha = 0.35f),
                        shape = RoundedCornerShape(16.dp)
                    )
                    .clickable { expandedPlanetId = if (isExpanded) "" else g.id }
                    .testTag("planet_arena_card_${g.id}"),
                shape = RoundedCornerShape(16.dp),
                colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surface.copy(alpha = 0.94f))
            ) {
                Column(
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(14.dp),
                    verticalArrangement = Arrangement.spacedBy(8.dp)
                ) {
                    Row(
                        modifier = Modifier.fillMaxWidth(),
                        horizontalArrangement = Arrangement.SpaceBetween,
                        verticalAlignment = Alignment.CenterVertically
                    ) {
                        Column(modifier = Modifier.weight(1f)) {
                            Text(
                                text = "${g.name} (${g.sanskritName}) • House ${g.house}",
                                style = MaterialTheme.typography.titleSmall,
                                fontWeight = FontWeight.Bold
                            )
                            Text(
                                text = "${g.rasi.englishName} ${g.formattedDegree} • ${g.nakshatra} (Pada ${g.pada})",
                                style = MaterialTheme.typography.bodySmall,
                                color = MaterialTheme.colorScheme.onSurfaceVariant
                            )
                        }
                        Row(
                            verticalAlignment = Alignment.CenterVertically,
                            horizontalArrangement = Arrangement.spacedBy(6.dp)
                        ) {
                            Surface(
                                color = barColor.copy(alpha = 0.16f),
                                shape = RoundedCornerShape(999.dp)
                            ) {
                                Text(
                                    text = "$pct%",
                                    style = MaterialTheme.typography.labelSmall,
                                    fontWeight = FontWeight.ExtraBold,
                                    color = barColor,
                                    modifier = Modifier.padding(horizontal = 9.dp, vertical = 4.dp)
                                )
                            }
                            Icon(
                                imageVector = if (isExpanded) Icons.Default.ExpandLess else Icons.Default.ExpandMore,
                                contentDescription = "Toggle Planet Details",
                                tint = MaterialTheme.colorScheme.onSurfaceVariant
                            )
                        }
                    }

                    LinearProgressIndicator(
                        progress = { (pct / 150f).coerceIn(0.08f, 1f) },
                        modifier = Modifier
                            .fillMaxWidth()
                            .height(6.dp)
                            .clip(RoundedCornerShape(999.dp)),
                        color = barColor,
                        trackColor = MaterialTheme.colorScheme.surfaceVariant
                    )

                    val positionResult = remember(g, m) {
                        LifeInsightsReadableFormatter.explainPlanetInHouseResult(g, m)
                    }

                    if (!isExpanded) {
                        Text(
                            text = positionResult,
                            style = MaterialTheme.typography.bodySmall,
                            lineHeight = 19.sp,
                            color = MaterialTheme.colorScheme.onSurfaceVariant,
                            maxLines = 2,
                            overflow = TextOverflow.Ellipsis
                        )
                    }

                    AnimatedVisibility(visible = isExpanded) {
                        Column(verticalArrangement = Arrangement.spacedBy(8.dp)) {
                            HorizontalDivider(color = MaterialTheme.colorScheme.outline.copy(alpha = 0.25f))
                            Surface(
                                color = barColor.copy(alpha = 0.10f),
                                shape = RoundedCornerShape(12.dp),
                                modifier = Modifier
                                    .fillMaxWidth()
                                    .border(0.8.dp, barColor.copy(alpha = 0.30f), RoundedCornerShape(12.dp))
                            ) {
                                Column(
                                    modifier = Modifier.padding(10.dp),
                                    verticalArrangement = Arrangement.spacedBy(4.dp)
                                ) {
                                    Text(
                                        text = "${g.name.uppercase()} IN HOUSE ${g.house} (${g.rasi.englishName.uppercase()}) — POSITION RESULT",
                                        style = MaterialTheme.typography.labelSmall,
                                        fontWeight = FontWeight.ExtraBold,
                                        color = barColor
                                    )
                                    Text(
                                        text = positionResult,
                                        style = MaterialTheme.typography.bodyMedium,
                                        lineHeight = 21.sp,
                                        color = MaterialTheme.colorScheme.onSurface
                                    )
                                }
                            }
                            Text(
                                text = "What ${g.name} Governs: ${CompleteAstrologyPdfContent.simplePlanetRole(g.id)}",
                                style = MaterialTheme.typography.bodySmall,
                                fontWeight = FontWeight.SemiBold,
                                color = MaterialTheme.colorScheme.primary
                            )
                            Text(
                                text = "Strength & Maturity: ${LifeInsightsReadableFormatter.explainStrengthAndAvastha(pct, m?.baladiAvastha ?: "Yuva")}",
                                style = MaterialTheme.typography.bodySmall,
                                lineHeight = 19.sp,
                                color = MaterialTheme.colorScheme.onSurfaceVariant
                            )
                            FlowRow(
                                horizontalArrangement = Arrangement.spacedBy(6.dp),
                                verticalArrangement = Arrangement.spacedBy(6.dp)
                            ) {
                                InfoPill("D-9: ${g.navamsaRasi.englishName}", VioletAccent)
                                InfoPill("Shadbala: $rupas Rupas", barColor)
                                InfoPill("KP Sub: ${m?.kpSubLord ?: "—"}", SkyAccent)
                                InfoPill("State: ${m?.baladiAvastha ?: "Yuva"}", GoldAccent)
                                if (!m?.functionalNature.isNullOrBlank()) {
                                    InfoPill(m?.functionalNature.orEmpty(), EmeraldAccent)
                                }
                                if (g.isRetrograde && g.id !in setOf("rahu", "ketu")) {
                                    InfoPill("Retrograde", AmberAccent)
                                }
                                if (m?.isVargottama == true) {
                                    InfoPill("Vargottama", EmeraldAccent)
                                }
                                if (m?.isPushkaraNavamsa == true) {
                                    InfoPill("Pushkara D-9", GoldAccent)
                                }
                            }
                        }
                    }
                }
            }
        }
    }
}

@Composable
private fun InfoPill(text: String, accent: Color) {
    Surface(
        color = accent.copy(alpha = 0.14f),
        shape = RoundedCornerShape(999.dp)
    ) {
        Text(
            text = text,
            style = MaterialTheme.typography.labelSmall,
            fontWeight = FontWeight.SemiBold,
            color = accent,
            modifier = Modifier.padding(horizontal = 8.dp, vertical = 3.dp)
        )
    }
}

/**
 * Visual Laghu Parashari Functional Lordship Board for the user's Ascendant.
 */
@Composable
fun LaghuParashariVisualBoard(
    lpRule: LaghuParashariLagnaRule,
    modifier: Modifier = Modifier
) {
    Card(
        modifier = modifier
            .border(1.dp, GoldAccent.copy(alpha = 0.45f), RoundedCornerShape(20.dp))
            .testTag("laghu_parashari_visual_board"),
        shape = RoundedCornerShape(20.dp),
        colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surface.copy(alpha = 0.95f))
    ) {
        Column(
            modifier = Modifier
                .fillMaxWidth()
                .padding(16.dp),
            verticalArrangement = Arrangement.spacedBy(10.dp)
        ) {
            Row(
                verticalAlignment = Alignment.CenterVertically,
                horizontalArrangement = Arrangement.spacedBy(8.dp)
            ) {
                Icon(Icons.Default.Star, contentDescription = null, tint = GoldAccent)
                Column {
                    Text(
                        text = "Personal Planet Rulebook — ${lpRule.lagnaRasi.englishName} (${lpRule.lagnaRasi.sanskritName}) Lagna",
                        style = MaterialTheme.typography.titleSmall,
                        fontWeight = FontWeight.Bold
                    )
                    Text(
                        text = "Laghu Parashari (#41 • 42 Shlokas) + Prasna Marga (#53)",
                        style = MaterialTheme.typography.labelSmall,
                        color = MaterialTheme.colorScheme.onSurfaceVariant
                    )
                }
            }

            Surface(
                color = GoldAccent.copy(alpha = 0.14f),
                shape = RoundedCornerShape(14.dp),
                modifier = Modifier.fillMaxWidth()
            ) {
                Row(
                    modifier = Modifier.padding(12.dp),
                    verticalAlignment = Alignment.CenterVertically,
                    horizontalArrangement = Arrangement.spacedBy(10.dp)
                ) {
                    Icon(Icons.Default.AutoAwesome, contentDescription = null, tint = GoldAccent)
                    Column {
                        Text(
                            text = "SUPERSTAR YOGAKARAKA PLANET",
                            style = MaterialTheme.typography.labelSmall,
                            fontWeight = FontWeight.ExtraBold,
                            color = GoldAccent
                        )
                        Text(
                            text = lpRule.yogakarakaPlanet,
                            style = MaterialTheme.typography.bodyMedium,
                            fontWeight = FontWeight.Bold
                        )
                    }
                }
            }

            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.spacedBy(8.dp)
            ) {
                RoleMiniBox(
                    title = "Your Helpers",
                    body = lpRule.functionalBenefics.joinToString("\n"),
                    accent = EmeraldAccent,
                    modifier = Modifier.weight(1f)
                )
                RoleMiniBox(
                    title = "Needs Patience",
                    body = lpRule.functionalMalefics.joinToString("\n"),
                    accent = AmberAccent,
                    modifier = Modifier.weight(1f)
                )
            }

            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.spacedBy(8.dp)
            ) {
                RoleMiniBox(
                    title = "Maraka (2nd/7th)",
                    body = lpRule.marakaLords2And7,
                    accent = VioletAccent,
                    modifier = Modifier.weight(1f)
                )
                RoleMiniBox(
                    title = "Badhaka Point",
                    body = lpRule.badhakaSignAndLord,
                    accent = SkyAccent,
                    modifier = Modifier.weight(1f)
                )
            }

            Text(
                text = lpRule.canonicalRuleSummary,
                style = MaterialTheme.typography.bodySmall,
                color = MaterialTheme.colorScheme.onSurfaceVariant
            )
        }
    }
}

@Composable
private fun RoleMiniBox(
    title: String,
    body: String,
    accent: Color,
    modifier: Modifier = Modifier
) {
    Surface(
        color = accent.copy(alpha = 0.10f),
        shape = RoundedCornerShape(12.dp),
        modifier = modifier
            .heightIn(min = 78.dp)
            .border(0.8.dp, accent.copy(alpha = 0.35f), RoundedCornerShape(12.dp))
    ) {
        Column(
            modifier = Modifier.padding(10.dp),
            verticalArrangement = Arrangement.spacedBy(4.dp)
        ) {
            Text(
                text = title.uppercase(),
                style = MaterialTheme.typography.labelSmall,
                fontWeight = FontWeight.ExtraBold,
                color = accent
            )
            Text(
                text = body,
                style = MaterialTheme.typography.bodySmall,
                color = MaterialTheme.colorScheme.onSurface
            )
        }
    }
}
