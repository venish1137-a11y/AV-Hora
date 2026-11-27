package com.example.ui.components

import androidx.compose.animation.AnimatedVisibility
import androidx.compose.animation.expandVertically
import androidx.compose.animation.fadeIn
import androidx.compose.animation.fadeOut
import androidx.compose.animation.shrinkVertically
import androidx.compose.foundation.Canvas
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
import androidx.compose.material.icons.automirrored.filled.MenuBook
import androidx.compose.material.icons.filled.AutoAwesome
import androidx.compose.material.icons.filled.Bookmark
import androidx.compose.material.icons.filled.BookmarkRemove
import androidx.compose.material.icons.filled.Description
import androidx.compose.material.icons.filled.ExpandLess
import androidx.compose.material.icons.filled.ExpandMore
import androidx.compose.material.icons.filled.Explore
import androidx.compose.material.icons.filled.Schedule
import androidx.compose.material.icons.filled.Search
import androidx.compose.material.icons.filled.WbSunny
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.FilterChip
import androidx.compose.material3.FilterChipDefaults
import androidx.compose.material3.HorizontalDivider
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.LinearProgressIndicator
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedButton
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.material3.minimumInteractiveComponentSize
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateMapOf
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.saveable.rememberSaveable
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.draw.shadow
import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.Path
import androidx.compose.ui.graphics.StrokeCap
import androidx.compose.ui.graphics.drawscope.Stroke
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.data.local.BphsShlokaEntity
import com.example.data.local.BrihatSamhitaShlokaEntity
import com.example.data.local.CanonicalShastraVerseEntity
import com.example.data.local.HoraSaraShlokaEntity
import com.example.data.local.JatakaParijataShlokaEntity
import com.example.data.local.JatakaTattvaShlokaEntity
import com.example.data.local.PhaladeepikaShlokaEntity
import com.example.data.local.SaravaliShlokaEntity
import com.example.data.local.SarvarthaChintamaniShlokaEntity
import com.example.data.local.UttaraKalamritaShlokaEntity
import com.example.data.model.CanonicalGranthaSpec
import com.example.data.model.GlobalAstrologySuiteEngine
import com.example.data.model.LocalTerminologyMode
import com.example.data.model.ParsedHoroscope
import com.example.data.model.PredictiveHorizonPart
import com.example.data.model.TemporalEra
import com.example.data.model.TemporalPredictiveAstrologyEngine
import com.example.data.model.VedicShastraEngine
import com.example.ui.theme.JetBrainsMonoFontFamily
import com.example.ui.theme.SpaceGroteskFontFamily
import java.time.LocalTime

// =================================================================================================
// FEATURE 6: TODAY'S PERSONAL TRANSIT BRIEF (Powered by TemporalPredictiveAstrologyEngine + Muhurta)
// =================================================================================================

@OptIn(ExperimentalLayoutApi::class)
@Composable
fun TodaysPersonalTransitBriefCard(
    parsed: ParsedHoroscope,
    nativeName: String,
    onOpenTimeMachine: () -> Unit,
    onOpenReports: () -> Unit,
    onAskGoogleAi: ((String) -> Unit)? = null,
    modifier: Modifier = Modifier
) {
    val terminologyMode = LocalTerminologyMode.current
    var expanded by rememberSaveable { mutableStateOf(false) }

    val greeting = remember {
        val hour = LocalTime.now().hour
        when {
            hour < 12 -> "Good Morning"
            hour < 17 -> "Good Afternoon"
            else -> "Good Evening"
        }
    }
    val todayNode = remember(parsed, terminologyMode) {
        TemporalPredictiveAstrologyEngine.computeHorizonPrediction(
            parsed = parsed,
            horizon = PredictiveHorizonPart.DAILY,
            era = TemporalEra.CURRENT,
            stepOffset = 0,
            mode = terminologyMode
        )
    }
    val muhurta = remember(parsed) {
        GlobalAstrologySuiteEngine.computeDailyMuhurtaAndHora(parsed)
    }
    val score = todayNode.overallHarmonyScore.coerceIn(0, 100)
    val scoreColor = when {
        score >= 75 -> Color(0xFF10B981)
        score >= 55 -> MaterialTheme.colorScheme.primary
        else -> Color(0xFFF59E0B)
    }
    val ringTrackColor = MaterialTheme.colorScheme.outline.copy(alpha = 0.25f)

    Card(
        modifier = modifier
            .shadow(elevation = 8.dp, shape = RoundedCornerShape(22.dp))
            .border(
                width = 1.dp,
                brush = Brush.linearGradient(
                    colors = listOf(
                        MaterialTheme.colorScheme.primary.copy(alpha = 0.7f),
                        MaterialTheme.colorScheme.tertiary.copy(alpha = 0.5f)
                    )
                ),
                shape = RoundedCornerShape(22.dp)
            )
            .testTag("todays_personal_transit_brief_card"),
        shape = RoundedCornerShape(22.dp),
        colors = CardDefaults.cardColors(
            containerColor = MaterialTheme.colorScheme.surface.copy(alpha = 0.94f)
        )
    ) {
        Column(modifier = Modifier.fillMaxWidth()) {
            // Headings-first interactive header row
            Row(
                modifier = Modifier
                    .fillMaxWidth()
                    .clickable { expanded = !expanded }
                    .padding(16.dp)
                    .testTag("todays_transit_brief_header"),
                verticalAlignment = Alignment.CenterVertically,
                horizontalArrangement = Arrangement.spacedBy(14.dp)
            ) {
                // Cosmic Harmony Score Ring
                Box(
                    contentAlignment = Alignment.Center,
                    modifier = Modifier.size(56.dp)
                ) {
                    Canvas(modifier = Modifier.size(56.dp)) {
                        val strokePx = 5.dp.toPx()
                        drawArc(
                            color = ringTrackColor,
                            startAngle = 0f,
                            sweepAngle = 360f,
                            useCenter = false,
                            style = Stroke(width = strokePx, cap = StrokeCap.Round)
                        )
                        drawArc(
                            color = scoreColor,
                            startAngle = -90f,
                            sweepAngle = (score / 100f) * 360f,
                            useCenter = false,
                            style = Stroke(width = strokePx, cap = StrokeCap.Round)
                        )
                    }
                    Column(horizontalAlignment = Alignment.CenterHorizontally) {
                        Text(
                            text = "$score%",
                            fontFamily = SpaceGroteskFontFamily,
                            fontSize = 13.sp,
                            fontWeight = FontWeight.Bold,
                            color = scoreColor
                        )
                        Text(
                            text = "TODAY",
                            fontSize = 8.sp,
                            fontWeight = FontWeight.Bold,
                            color = MaterialTheme.colorScheme.onSurfaceVariant
                        )
                    }
                }

                Column(
                    modifier = Modifier.weight(1f),
                    verticalArrangement = Arrangement.spacedBy(3.dp)
                ) {
                    Row(
                        verticalAlignment = Alignment.CenterVertically,
                        horizontalArrangement = Arrangement.spacedBy(6.dp)
                    ) {
                        Icon(
                            imageVector = Icons.Default.WbSunny,
                            contentDescription = null,
                            tint = MaterialTheme.colorScheme.primary,
                            modifier = Modifier.size(14.dp)
                        )
                        Text(
                            text = "$greeting, ${nativeName.ifBlank { parsed.request.place }} • Today's Transit Brief",
                            style = MaterialTheme.typography.labelSmall,
                            fontWeight = FontWeight.Bold,
                            color = MaterialTheme.colorScheme.primary,
                            maxLines = 1,
                            overflow = TextOverflow.Ellipsis
                        )
                    }
                    Text(
                        text = todayNode.headlineVerdict,
                        style = MaterialTheme.typography.titleSmall,
                        fontWeight = FontWeight.Bold,
                        color = MaterialTheme.colorScheme.onSurface,
                        maxLines = if (expanded) 3 else 1,
                        overflow = TextOverflow.Ellipsis
                    )
                    Text(
                        text = "Hora: ${muhurta.activeHoraLord} • Abhijit: ${muhurta.abhijitMuhurta} • ${todayNode.verdictBadge}",
                        style = MaterialTheme.typography.labelSmall,
                        color = MaterialTheme.colorScheme.onSurfaceVariant,
                        maxLines = 1,
                        overflow = TextOverflow.Ellipsis
                    )
                }

                Icon(
                    imageVector = if (expanded) Icons.Default.ExpandLess else Icons.Default.ExpandMore,
                    contentDescription = if (expanded) "Collapse Daily Brief" else "Expand Daily Brief",
                    tint = MaterialTheme.colorScheme.primary
                )
            }

            AnimatedVisibility(
                visible = expanded,
                enter = expandVertically() + fadeIn(),
                exit = shrinkVertically() + fadeOut()
            ) {
                Column(
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(start = 16.dp, end = 16.dp, bottom = 16.dp),
                    verticalArrangement = Arrangement.spacedBy(10.dp)
                ) {
                    HorizontalDivider(color = MaterialTheme.colorScheme.outline.copy(alpha = 0.25f))

                    Text(
                        text = todayNode.executiveSynthesis,
                        style = MaterialTheme.typography.bodySmall,
                        color = MaterialTheme.colorScheme.onSurface
                    )

                    FlowRow(
                        horizontalArrangement = Arrangement.spacedBy(8.dp),
                        verticalArrangement = Arrangement.spacedBy(6.dp)
                    ) {
                        Surface(
                            color = Color(0xFF10B981).copy(alpha = 0.14f),
                            shape = RoundedCornerShape(10.dp)
                        ) {
                            Text(
                                text = "✦ Peak: ${todayNode.peakAuspiciousWindow}",
                                style = MaterialTheme.typography.labelSmall,
                                color = Color(0xFF10B981),
                                fontWeight = FontWeight.SemiBold,
                                modifier = Modifier.padding(horizontal = 10.dp, vertical = 6.dp)
                            )
                        }
                        Surface(
                            color = Color(0xFFF59E0B).copy(alpha = 0.14f),
                            shape = RoundedCornerShape(10.dp)
                        ) {
                            Text(
                                text = "⚠ Caution: ${todayNode.cautionAndObstructedWindow}",
                                style = MaterialTheme.typography.labelSmall,
                                color = Color(0xFFF59E0B),
                                fontWeight = FontWeight.SemiBold,
                                modifier = Modifier.padding(horizontal = 10.dp, vertical = 6.dp)
                            )
                        }
                    }

                    Surface(
                        color = MaterialTheme.colorScheme.surfaceVariant.copy(alpha = 0.7f),
                        shape = RoundedCornerShape(12.dp),
                        modifier = Modifier.fillMaxWidth()
                    ) {
                        Column(
                            modifier = Modifier.padding(10.dp),
                            verticalArrangement = Arrangement.spacedBy(4.dp)
                        ) {
                            Text(
                                text = "Active Dasha Lock: ${todayNode.activeDashaHierarchy}",
                                style = MaterialTheme.typography.labelSmall,
                                fontWeight = FontWeight.Bold,
                                color = MaterialTheme.colorScheme.primary
                            )
                            Text(
                                text = "Daily Directive: ${todayNode.actionableRemedyAndDirective}",
                                style = MaterialTheme.typography.bodySmall,
                                color = MaterialTheme.colorScheme.onSurfaceVariant
                            )
                        }
                    }

                    Row(
                        modifier = Modifier.fillMaxWidth(),
                        horizontalArrangement = Arrangement.spacedBy(8.dp)
                    ) {
                        OutlinedButton(
                            onClick = onOpenTimeMachine,
                            shape = RoundedCornerShape(12.dp),
                            contentPadding = PaddingValues(horizontal = 10.dp, vertical = 6.dp),
                            modifier = Modifier
                                .weight(1f)
                                .minimumInteractiveComponentSize()
                                .testTag("daily_brief_open_time_machine")
                        ) {
                            Icon(Icons.Default.Schedule, contentDescription = null, modifier = Modifier.size(15.dp))
                            Spacer(modifier = Modifier.width(4.dp))
                            Text("Time Machine", maxLines = 1, style = MaterialTheme.typography.labelSmall)
                        }
                        OutlinedButton(
                            onClick = onOpenReports,
                            shape = RoundedCornerShape(12.dp),
                            contentPadding = PaddingValues(horizontal = 10.dp, vertical = 6.dp),
                            modifier = Modifier
                                .weight(1f)
                                .minimumInteractiveComponentSize()
                                .testTag("daily_brief_open_reports")
                        ) {
                            Icon(Icons.Default.Description, contentDescription = null, modifier = Modifier.size(15.dp))
                            Spacer(modifier = Modifier.width(4.dp))
                            Text("11-Part Report", maxLines = 1, style = MaterialTheme.typography.labelSmall)
                        }
                        if (onAskGoogleAi != null) {
                            Button(
                                onClick = { onAskGoogleAi(todayNode.geminiFollowUpPrompt) },
                                shape = RoundedCornerShape(12.dp),
                                contentPadding = PaddingValues(horizontal = 10.dp, vertical = 6.dp),
                                modifier = Modifier
                                    .weight(1f)
                                    .minimumInteractiveComponentSize()
                                    .testTag("daily_brief_ask_ai")
                            ) {
                                Icon(Icons.Default.AutoAwesome, contentDescription = null, modifier = Modifier.size(15.dp))
                                Spacer(modifier = Modifier.width(4.dp))
                                Text("Ask AI", maxLines = 1, style = MaterialTheme.typography.labelSmall)
                            }
                        }
                    }
                }
            }
        }
    }
}

// =================================================================================================
// FEATURE 5: PURUSHARTHA LIFE-BALANCE VISUAL METER (Dharma • Artha • Kama • Moksha from 337-SAV)
// =================================================================================================

private data class PurusharthaPillarData(
    val name: String,
    val subtitle: String,
    val houses: String,
    val bindus: Int,
    val color: Color,
    val interpretation: String
)

@Composable
fun PurusharthaBalanceCard(
    parsed: ParsedHoroscope,
    onAskGoogleAi: ((String) -> Unit)? = null,
    modifier: Modifier = Modifier
) {
    var expanded by rememberSaveable { mutableStateOf(false) }
    val shastra = remember(parsed) { VedicShastraEngine.analyzeHoroscope(parsed) }
    val sav = shastra.ashtakavarga
    val total = sav.totalBindus.coerceAtLeast(1)

    val pillars = remember(sav) {
        listOf(
            PurusharthaPillarData(
                name = "Dharma",
                subtitle = "Purpose, Ethics & Fortune",
                houses = "Houses 1 • 5 • 9",
                bindus = sav.dharmaTotal,
                color = Color(0xFFF59E0B),
                interpretation = "Measures righteous path, creative intelligence, leadership & dharmic luck."
            ),
            PurusharthaPillarData(
                name = "Artha",
                subtitle = "Wealth, Career & Resources",
                houses = "Houses 2 • 6 • 10",
                bindus = sav.arthaTotal,
                color = Color(0xFF10B981),
                interpretation = "Measures material growth, career authority, earnings & competitive victory."
            ),
            PurusharthaPillarData(
                name = "Kama",
                subtitle = "Relationships, Drive & Gains",
                houses = "Houses 3 • 7 • 11",
                bindus = sav.kamaTotal,
                color = Color(0xFFEC4899),
                interpretation = "Measures partnerships, ambition, social network & fulfillment of desires."
            ),
            PurusharthaPillarData(
                name = "Moksha",
                subtitle = "Peace, Depth & Liberation",
                houses = "Houses 4 • 8 • 12",
                bindus = sav.mokshaTotal,
                color = Color(0xFF8B5CF6),
                interpretation = "Measures inner tranquility, occult depth, spiritual wisdom & detachment."
            )
        )
    }
    val dominant = remember(pillars) { pillars.maxByOrNull { it.bindus } ?: pillars.first() }
    val radarGridColor = MaterialTheme.colorScheme.outline.copy(alpha = 0.35f)
    val radarFillColor = dominant.color.copy(alpha = 0.24f)
    val radarStrokeColor = dominant.color

    Card(
        modifier = modifier
            .shadow(elevation = 6.dp, shape = RoundedCornerShape(20.dp))
            .border(
                width = 1.dp,
                color = dominant.color.copy(alpha = 0.45f),
                shape = RoundedCornerShape(20.dp)
            )
            .testTag("purushartha_balance_card"),
        shape = RoundedCornerShape(20.dp),
        colors = CardDefaults.cardColors(
            containerColor = MaterialTheme.colorScheme.surface.copy(alpha = 0.94f)
        )
    ) {
        Column(modifier = Modifier.fillMaxWidth()) {
            // Heading-First Row
            Row(
                modifier = Modifier
                    .fillMaxWidth()
                    .clickable { expanded = !expanded }
                    .padding(16.dp)
                    .testTag("purushartha_balance_header"),
                verticalAlignment = Alignment.CenterVertically,
                horizontalArrangement = Arrangement.spacedBy(12.dp)
            ) {
                Surface(
                    color = dominant.color.copy(alpha = 0.16f),
                    shape = RoundedCornerShape(14.dp),
                    modifier = Modifier.size(44.dp)
                ) {
                    Box(contentAlignment = Alignment.Center) {
                        Icon(
                            imageVector = Icons.Default.Explore,
                            contentDescription = null,
                            tint = dominant.color,
                            modifier = Modifier.size(22.dp)
                        )
                    }
                }
                Column(modifier = Modifier.weight(1f)) {
                    Text(
                        text = "Purushartha Life-Balance Meter (337-Bindu SAV)",
                        style = MaterialTheme.typography.titleSmall,
                        fontWeight = FontWeight.Bold,
                        color = MaterialTheme.colorScheme.onSurface
                    )
                    Text(
                        text = "Dominant Pillar: ${dominant.name} (${dominant.bindus} bindus • ${(dominant.bindus * 100 / total)}%) • Tap to view 4-axis chart",
                        style = MaterialTheme.typography.labelSmall,
                        color = dominant.color,
                        fontWeight = FontWeight.SemiBold
                    )
                }
                Icon(
                    imageVector = if (expanded) Icons.Default.ExpandLess else Icons.Default.ExpandMore,
                    contentDescription = if (expanded) "Collapse Purushartha Meter" else "Expand Purushartha Meter",
                    tint = MaterialTheme.colorScheme.primary
                )
            }

            AnimatedVisibility(
                visible = expanded,
                enter = expandVertically() + fadeIn(),
                exit = shrinkVertically() + fadeOut()
            ) {
                Column(
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(start = 16.dp, end = 16.dp, bottom = 16.dp),
                    verticalArrangement = Arrangement.spacedBy(14.dp)
                ) {
                    HorizontalDivider(color = MaterialTheme.colorScheme.outline.copy(alpha = 0.25f))

                    // 4-Axis Diamond Radar Canvas + Quick Summary Side-by-Side
                    Row(
                        modifier = Modifier.fillMaxWidth(),
                        verticalAlignment = Alignment.CenterVertically,
                        horizontalArrangement = Arrangement.spacedBy(16.dp)
                    ) {
                        Box(
                            contentAlignment = Alignment.Center,
                            modifier = Modifier.size(132.dp)
                        ) {
                            Canvas(modifier = Modifier.size(124.dp)) {
                                val cx = size.width / 2f
                                val cy = size.height / 2f
                                val maxR = (size.minDimension / 2f) - 10.dp.toPx()

                                // Concentric reference diamonds (33%, 66%, 100%)
                                listOf(0.35f, 0.68f, 1.0f).forEach { frac ->
                                    val r = maxR * frac
                                    val gridPath = Path().apply {
                                        moveTo(cx, cy - r)
                                        lineTo(cx + r, cy)
                                        lineTo(cx, cy + r)
                                        lineTo(cx - r, cy)
                                        close()
                                    }
                                    drawPath(gridPath, color = radarGridColor, style = Stroke(width = 1.dp.toPx()))
                                }
                                // Cross axes
                                drawLine(radarGridColor, Offset(cx, cy - maxR), Offset(cx, cy + maxR), strokeWidth = 1.dp.toPx())
                                drawLine(radarGridColor, Offset(cx - maxR, cy), Offset(cx + maxR, cy), strokeWidth = 1.dp.toPx())

                                // Plot actual Purushartha values (scaled around 50..120 bindus for clear visual contrast)
                                fun normRadius(bindus: Int): Float =
                                    (((bindus - 40f) / 80f).coerceIn(0.22f, 1.0f)) * maxR

                                val topPt = Offset(cx, cy - normRadius(sav.dharmaTotal))     // Dharma (Top)
                                val rightPt = Offset(cx + normRadius(sav.arthaTotal), cy)    // Artha (Right)
                                val bottomPt = Offset(cx, cy + normRadius(sav.kamaTotal))    // Kama (Bottom)
                                val leftPt = Offset(cx - normRadius(sav.mokshaTotal), cy)    // Moksha (Left)

                                val valuePath = Path().apply {
                                    moveTo(topPt.x, topPt.y)
                                    lineTo(rightPt.x, rightPt.y)
                                    lineTo(bottomPt.x, bottomPt.y)
                                    lineTo(leftPt.x, leftPt.y)
                                    close()
                                }
                                drawPath(valuePath, color = radarFillColor)
                                drawPath(valuePath, color = radarStrokeColor, style = Stroke(width = 2.2.dp.toPx()))

                                listOf(
                                    topPt to pillars[0].color,
                                    rightPt to pillars[1].color,
                                    bottomPt to pillars[2].color,
                                    leftPt to pillars[3].color
                                ).forEach { (pt, clr) ->
                                    drawCircle(color = clr, radius = 4.dp.toPx(), center = pt)
                                }
                            }
                            Text(
                                text = "D",
                                fontSize = 10.sp,
                                fontWeight = FontWeight.Bold,
                                color = pillars[0].color,
                                modifier = Modifier.align(Alignment.TopCenter)
                            )
                            Text(
                                text = "A",
                                fontSize = 10.sp,
                                fontWeight = FontWeight.Bold,
                                color = pillars[1].color,
                                modifier = Modifier.align(Alignment.CenterEnd)
                            )
                            Text(
                                text = "K",
                                fontSize = 10.sp,
                                fontWeight = FontWeight.Bold,
                                color = pillars[2].color,
                                modifier = Modifier.align(Alignment.BottomCenter)
                            )
                            Text(
                                text = "M",
                                fontSize = 10.sp,
                                fontWeight = FontWeight.Bold,
                                color = pillars[3].color,
                                modifier = Modifier.align(Alignment.CenterStart)
                            )
                        }

                        Column(
                            modifier = Modifier.weight(1f),
                            verticalArrangement = Arrangement.spacedBy(6.dp)
                        ) {
                            Text(
                                text = "${dominant.name}-Dominant Chart",
                                style = MaterialTheme.typography.titleSmall,
                                fontWeight = FontWeight.Bold,
                                color = dominant.color
                            )
                            Text(
                                text = dominant.interpretation,
                                style = MaterialTheme.typography.bodySmall,
                                color = MaterialTheme.colorScheme.onSurfaceVariant
                            )
                            Text(
                                text = "Total SAV: $total Bindus (Avg ~84 / pillar)",
                                fontFamily = JetBrainsMonoFontFamily,
                                fontSize = 11.sp,
                                color = MaterialTheme.colorScheme.primary
                            )
                        }
                    }

                    // 4 Progress Bars
                    pillars.forEach { pillar ->
                        val pct = (pillar.bindus * 100f / total).toInt()
                        val progress = (pillar.bindus / 115f).coerceIn(0.08f, 1f)
                        Column(verticalArrangement = Arrangement.spacedBy(4.dp)) {
                            Row(
                                modifier = Modifier.fillMaxWidth(),
                                horizontalArrangement = Arrangement.SpaceBetween,
                                verticalAlignment = Alignment.CenterVertically
                            ) {
                                Text(
                                    text = "${pillar.name} • ${pillar.subtitle} (${pillar.houses})",
                                    style = MaterialTheme.typography.labelSmall,
                                    fontWeight = FontWeight.SemiBold,
                                    color = MaterialTheme.colorScheme.onSurface,
                                    modifier = Modifier.weight(1f)
                                )
                                Text(
                                    text = "${pillar.bindus}b ($pct%)",
                                    fontFamily = JetBrainsMonoFontFamily,
                                    fontSize = 11.sp,
                                    fontWeight = FontWeight.Bold,
                                    color = pillar.color
                                )
                            }
                            LinearProgressIndicator(
                                progress = { progress },
                                modifier = Modifier
                                    .fillMaxWidth()
                                    .height(7.dp)
                                    .clip(RoundedCornerShape(4.dp)),
                                color = pillar.color,
                                trackColor = MaterialTheme.colorScheme.surfaceVariant
                            )
                        }
                    }

                    if (onAskGoogleAi != null) {
                        OutlinedButton(
                            onClick = {
                                onAskGoogleAi(
                                    "Analyze my 4-Pillar Purushartha Sarvashtakavarga balance (Total $total bindus): " +
                                        "Dharma=${sav.dharmaTotal} (H1/5/9), Artha=${sav.arthaTotal} (H2/6/10), " +
                                        "Kama=${sav.kamaTotal} (H3/7/11), Moksha=${sav.mokshaTotal} (H4/8/12). " +
                                        "Explain why ${dominant.name} dominates my chart and give practical guidance to harmonize the weakest pillar."
                                )
                            },
                            shape = RoundedCornerShape(12.dp),
                            modifier = Modifier
                                .fillMaxWidth()
                                .minimumInteractiveComponentSize()
                                .testTag("purushartha_ask_ai_button")
                        ) {
                            Icon(Icons.Default.AutoAwesome, contentDescription = null, modifier = Modifier.size(16.dp))
                            Spacer(modifier = Modifier.width(6.dp))
                            Text("Ask Gemini About My ${dominant.name} Life Balance")
                        }
                    }
                }
            }
        }
    }
}

// =================================================================================================
// FEATURE 2: MY BOOKMARKED SHLOKAS STUDY VAULT (Aggregates all 10 Room tables / 35 Shastra Granthas)
// =================================================================================================

data class BookmarkedShlokaItem(
    val uniqueKey: String,
    val granthaCode: String,
    val granthaTitle: String,
    val verseReference: String,
    val titleEnglish: String,
    val sanskritDevanagari: String,
    val hindiTranslation: String,
    val englishTranslation: String,
    val onRemoveBookmark: () -> Unit
)

fun collectAllBookmarkedShlokas(
    bphsVerses: List<BphsShlokaEntity>,
    onToggleBphsBookmark: (Long, Boolean) -> Unit,
    brihatSamhitaVerses: List<BrihatSamhitaShlokaEntity>,
    onToggleBrihatSamhitaBookmark: (Long, Boolean) -> Unit,
    phaladeepikaVerses: List<PhaladeepikaShlokaEntity>,
    onTogglePhaladeepikaBookmark: (Long, Boolean) -> Unit,
    saravaliVerses: List<SaravaliShlokaEntity>,
    onToggleSaravaliBookmark: (Long, Boolean) -> Unit,
    jatakaParijataVerses: List<JatakaParijataShlokaEntity>,
    onToggleJatakaParijataBookmark: (Long, Boolean) -> Unit,
    sarvarthaChintamaniVerses: List<SarvarthaChintamaniShlokaEntity>,
    onToggleSarvarthaChintamaniBookmark: (Long, Boolean) -> Unit,
    uttaraKalamritaVerses: List<UttaraKalamritaShlokaEntity>,
    onToggleUttaraKalamritaBookmark: (Long, Boolean) -> Unit,
    jatakaTattvaVerses: List<JatakaTattvaShlokaEntity>,
    onToggleJatakaTattvaBookmark: (Long, Boolean) -> Unit,
    horaSaraVerses: List<HoraSaraShlokaEntity>,
    onToggleHoraSaraBookmark: (Long, Boolean) -> Unit,
    decaShastraVerses: List<CanonicalShastraVerseEntity>,
    onToggleDecaShastraBookmark: (Long, Boolean) -> Unit
): List<BookmarkedShlokaItem> = buildList {
    bphsVerses.filter { it.isBookmarked }.forEach { v ->
        add(BookmarkedShlokaItem("BPHS_${v.id}_${v.verseReference}", "BPHS", "Brihat Parashara Hora Shastra", v.verseReference, v.titleEnglish, v.shlokaSanskrit, v.arthHindi, v.meaningEnglish) { onToggleBphsBookmark(v.id, false) })
    }
    brihatSamhitaVerses.filter { it.isBookmarked }.forEach { v ->
        add(BookmarkedShlokaItem("BS_${v.id}_${v.verseReference}", "BS", "Brihat Samhita", v.verseReference, v.titleEnglish, v.shlokaSanskrit, v.arthHindi, v.meaningEnglish) { onToggleBrihatSamhitaBookmark(v.id, false) })
    }
    phaladeepikaVerses.filter { it.isBookmarked }.forEach { v ->
        add(BookmarkedShlokaItem("PD_${v.id}_${v.verseReference}", "PD", "Phaladeepika", v.verseReference, v.titleEnglish, v.shlokaSanskrit, v.arthHindi, v.meaningEnglish) { onTogglePhaladeepikaBookmark(v.id, false) })
    }
    saravaliVerses.filter { it.isBookmarked }.forEach { v ->
        add(BookmarkedShlokaItem("SV_${v.id}_${v.verseReference}", "SV", "Saravali", v.verseReference, v.titleEnglish, v.shlokaSanskrit, v.arthHindi, v.meaningEnglish) { onToggleSaravaliBookmark(v.id, false) })
    }
    jatakaParijataVerses.filter { it.isBookmarked }.forEach { v ->
        add(BookmarkedShlokaItem("JP_${v.id}_${v.verseReference}", "JP", "Jataka Parijata", v.verseReference, v.titleEnglish, v.shlokaSanskrit, v.arthHindi, v.meaningEnglish) { onToggleJatakaParijataBookmark(v.id, false) })
    }
    sarvarthaChintamaniVerses.filter { it.isBookmarked }.forEach { v ->
        add(BookmarkedShlokaItem("SC_${v.id}_${v.verseReference}", "SC", "Sarvartha Chintamani", v.verseReference, v.titleEnglish, v.shlokaSanskrit, v.arthHindi, v.meaningEnglish) { onToggleSarvarthaChintamaniBookmark(v.id, false) })
    }
    uttaraKalamritaVerses.filter { it.isBookmarked }.forEach { v ->
        add(BookmarkedShlokaItem("UK_${v.id}_${v.verseReference}", "UK", "Uttara Kalamrita", v.verseReference, v.titleEnglish, v.shlokaSanskrit, v.arthHindi, v.meaningEnglish) { onToggleUttaraKalamritaBookmark(v.id, false) })
    }
    jatakaTattvaVerses.filter { it.isBookmarked }.forEach { v ->
        add(BookmarkedShlokaItem("JT_${v.id}_${v.verseReference}", "JT", "Jataka Tattva", v.verseReference, v.titleEnglish, v.shlokaSanskrit, v.arthHindi, v.meaningEnglish) { onToggleJatakaTattvaBookmark(v.id, false) })
    }
    horaSaraVerses.filter { it.isBookmarked }.forEach { v ->
        add(BookmarkedShlokaItem("HS_${v.id}_${v.verseReference}", "HS", "Hora Sara", v.verseReference, v.titleEnglish, v.shlokaSanskrit, v.arthHindi, v.meaningEnglish) { onToggleHoraSaraBookmark(v.id, false) })
    }
    val specTitles = CanonicalGranthaSpec.entries.associate { it.granthaCode to it.tabTitle }
    decaShastraVerses.filter { it.isBookmarked }.forEach { v ->
        val granthaName = specTitles[v.granthaCode] ?: v.granthaCode
        add(BookmarkedShlokaItem("DECA_${v.id}_${v.granthaCode}_${v.verseReference}", v.granthaCode, granthaName, v.verseReference, v.titleEnglish, v.shlokaSanskrit, v.arthHindi, v.meaningEnglish) { onToggleDecaShastraBookmark(v.id, false) })
    }
}

@Composable
fun BookmarkedShlokasVaultCard(
    bookmarkedItems: List<BookmarkedShlokaItem>,
    onAskGoogleAi: ((String) -> Unit)? = null,
    modifier: Modifier = Modifier
) {
    var expanded by rememberSaveable { mutableStateOf(false) }
    var query by rememberSaveable { mutableStateOf("") }
    var selectedGrantha by rememberSaveable { mutableStateOf("ALL") }
    val expandedVerses = remember { mutableStateMapOf<String, Boolean>() }

    val availableGranthas = remember(bookmarkedItems) {
        bookmarkedItems.map { it.granthaCode to it.granthaTitle }.distinctBy { it.first }
    }
    val filtered = remember(bookmarkedItems, query, selectedGrantha) {
        bookmarkedItems.filter { item ->
            val matchesGrantha = selectedGrantha == "ALL" || item.granthaCode == selectedGrantha
            val matchesQuery = query.isBlank() ||
                item.titleEnglish.contains(query, ignoreCase = true) ||
                item.granthaTitle.contains(query, ignoreCase = true) ||
                item.verseReference.contains(query, ignoreCase = true) ||
                item.englishTranslation.contains(query, ignoreCase = true)
            matchesGrantha && matchesQuery
        }
    }

    Card(
        modifier = modifier
            .shadow(elevation = 6.dp, shape = RoundedCornerShape(20.dp))
            .border(
                width = 1.dp,
                color = MaterialTheme.colorScheme.secondary.copy(alpha = 0.5f),
                shape = RoundedCornerShape(20.dp)
            )
            .testTag("bookmarked_shlokas_vault_card"),
        shape = RoundedCornerShape(20.dp),
        colors = CardDefaults.cardColors(
            containerColor = MaterialTheme.colorScheme.surface.copy(alpha = 0.94f)
        )
    ) {
        Column(modifier = Modifier.fillMaxWidth()) {
            // Heading-First Row
            Row(
                modifier = Modifier
                    .fillMaxWidth()
                    .clickable { expanded = !expanded }
                    .padding(16.dp)
                    .testTag("bookmarked_shlokas_vault_header"),
                verticalAlignment = Alignment.CenterVertically,
                horizontalArrangement = Arrangement.spacedBy(12.dp)
            ) {
                Surface(
                    color = MaterialTheme.colorScheme.secondaryContainer,
                    shape = RoundedCornerShape(14.dp),
                    modifier = Modifier.size(44.dp)
                ) {
                    Box(contentAlignment = Alignment.Center) {
                        Icon(
                            imageVector = Icons.Default.Bookmark,
                            contentDescription = null,
                            tint = MaterialTheme.colorScheme.onSecondaryContainer,
                            modifier = Modifier.size(22.dp)
                        )
                    }
                }
                Column(modifier = Modifier.weight(1f)) {
                    Text(
                        text = "My Bookmarked Shlokas Study Vault",
                        style = MaterialTheme.typography.titleSmall,
                        fontWeight = FontWeight.Bold,
                        color = MaterialTheme.colorScheme.onSurface
                    )
                    Text(
                        text = if (bookmarkedItems.isEmpty()) {
                            "0 saved verses yet • Tap the bookmark icon on any matched Shastra shloka"
                        } else {
                            "${bookmarkedItems.size} saved verses across ${availableGranthas.size} Granthas • Tap to study"
                        },
                        style = MaterialTheme.typography.labelSmall,
                        color = MaterialTheme.colorScheme.secondary
                    )
                }
                Surface(
                    color = MaterialTheme.colorScheme.secondaryContainer,
                    shape = CircleShape
                ) {
                    Text(
                        text = "${bookmarkedItems.size}",
                        style = MaterialTheme.typography.labelSmall,
                        fontWeight = FontWeight.Bold,
                        color = MaterialTheme.colorScheme.onSecondaryContainer,
                        modifier = Modifier.padding(horizontal = 9.dp, vertical = 4.dp)
                    )
                }
                Icon(
                    imageVector = if (expanded) Icons.Default.ExpandLess else Icons.Default.ExpandMore,
                    contentDescription = if (expanded) "Collapse Bookmarked Shlokas" else "Expand Bookmarked Shlokas",
                    tint = MaterialTheme.colorScheme.primary
                )
            }

            AnimatedVisibility(
                visible = expanded,
                enter = expandVertically() + fadeIn(),
                exit = shrinkVertically() + fadeOut()
            ) {
                Column(
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(start = 16.dp, end = 16.dp, bottom = 16.dp),
                    verticalArrangement = Arrangement.spacedBy(10.dp)
                ) {
                    HorizontalDivider(color = MaterialTheme.colorScheme.outline.copy(alpha = 0.25f))

                    if (bookmarkedItems.isEmpty()) {
                        Surface(
                            color = MaterialTheme.colorScheme.surfaceVariant.copy(alpha = 0.65f),
                            shape = RoundedCornerShape(14.dp),
                            modifier = Modifier.fillMaxWidth()
                        ) {
                            Row(
                                modifier = Modifier.padding(14.dp),
                                verticalAlignment = Alignment.CenterVertically,
                                horizontalArrangement = Arrangement.spacedBy(12.dp)
                            ) {
                                Icon(
                                    imageVector = Icons.AutoMirrored.Filled.MenuBook,
                                    contentDescription = null,
                                    tint = MaterialTheme.colorScheme.primary
                                )
                                Text(
                                    text = "Bookmark any chart-matched shloka inside the 35 Shastra Granthas (#30–#64) and it will automatically appear here in your personal trilingual study vault.",
                                    style = MaterialTheme.typography.bodySmall,
                                    color = MaterialTheme.colorScheme.onSurfaceVariant
                                )
                            }
                        }
                    } else {
                        OutlinedTextField(
                            value = query,
                            onValueChange = { query = it },
                            label = { Text("Search bookmarked shlokas…") },
                            leadingIcon = { Icon(Icons.Default.Search, contentDescription = null) },
                            singleLine = true,
                            modifier = Modifier
                                .fillMaxWidth()
                                .testTag("bookmarked_shlokas_search_input")
                        )

                        if (availableGranthas.size > 1) {
                            LazyRow(horizontalArrangement = Arrangement.spacedBy(6.dp)) {
                                item {
                                    FilterChip(
                                        selected = selectedGrantha == "ALL",
                                        onClick = { selectedGrantha = "ALL" },
                                        label = { Text("All (${bookmarkedItems.size})") },
                                        colors = FilterChipDefaults.filterChipColors(
                                            selectedContainerColor = MaterialTheme.colorScheme.secondary,
                                            selectedLabelColor = MaterialTheme.colorScheme.onSecondary
                                        )
                                    )
                                }
                                items(availableGranthas) { (code, title) ->
                                    FilterChip(
                                        selected = selectedGrantha == code,
                                        onClick = { selectedGrantha = code },
                                        label = { Text(title, maxLines = 1) }
                                    )
                                }
                            }
                        }

                        filtered.forEach { item ->
                            val isItemExpanded = expandedVerses[item.uniqueKey] ?: false
                            Surface(
                                color = MaterialTheme.colorScheme.surfaceVariant.copy(alpha = 0.72f),
                                shape = RoundedCornerShape(14.dp),
                                modifier = Modifier
                                    .fillMaxWidth()
                                    .border(
                                        1.dp,
                                        MaterialTheme.colorScheme.outline.copy(alpha = 0.3f),
                                        RoundedCornerShape(14.dp)
                                    )
                            ) {
                                Column(modifier = Modifier.fillMaxWidth()) {
                                    Row(
                                        modifier = Modifier
                                            .fillMaxWidth()
                                            .clickable { expandedVerses[item.uniqueKey] = !isItemExpanded }
                                            .padding(horizontal = 12.dp, vertical = 10.dp),
                                        verticalAlignment = Alignment.CenterVertically,
                                        horizontalArrangement = Arrangement.spacedBy(8.dp)
                                    ) {
                                        Column(modifier = Modifier.weight(1f)) {
                                            Text(
                                                text = "${item.granthaTitle} • ${item.verseReference}",
                                                style = MaterialTheme.typography.labelSmall,
                                                fontWeight = FontWeight.Bold,
                                                color = MaterialTheme.colorScheme.primary
                                            )
                                            Text(
                                                text = item.titleEnglish,
                                                style = MaterialTheme.typography.bodyMedium,
                                                fontWeight = FontWeight.SemiBold,
                                                color = MaterialTheme.colorScheme.onSurface
                                            )
                                        }
                                        IconButton(
                                            onClick = item.onRemoveBookmark,
                                            modifier = Modifier.testTag("remove_bookmark_${item.uniqueKey}")
                                        ) {
                                            Icon(
                                                imageVector = Icons.Default.BookmarkRemove,
                                                contentDescription = "Remove Shloka Bookmark",
                                                tint = MaterialTheme.colorScheme.error
                                            )
                                        }
                                    }

                                    AnimatedVisibility(visible = isItemExpanded) {
                                        Column(
                                            modifier = Modifier
                                                .fillMaxWidth()
                                                .padding(start = 12.dp, end = 12.dp, bottom = 12.dp),
                                            verticalArrangement = Arrangement.spacedBy(6.dp)
                                        ) {
                                            HorizontalDivider(color = MaterialTheme.colorScheme.outline.copy(alpha = 0.2f))
                                            if (item.sanskritDevanagari.isNotBlank()) {
                                                Text(
                                                    text = item.sanskritDevanagari,
                                                    style = MaterialTheme.typography.bodyMedium,
                                                    fontWeight = FontWeight.Medium,
                                                    color = MaterialTheme.colorScheme.primary
                                                )
                                            }
                                            if (item.hindiTranslation.isNotBlank()) {
                                                Text(
                                                    text = "हिन्दी: ${item.hindiTranslation}",
                                                    style = MaterialTheme.typography.bodySmall,
                                                    color = MaterialTheme.colorScheme.onSurface
                                                )
                                            }
                                            Text(
                                                text = "English: ${item.englishTranslation}",
                                                style = MaterialTheme.typography.bodySmall,
                                                color = MaterialTheme.colorScheme.onSurfaceVariant
                                            )
                                        }
                                    }
                                }
                            }
                        }

                        if (onAskGoogleAi != null) {
                            Button(
                                onClick = {
                                    val refs = filtered.take(8).joinToString("; ") {
                                        "${it.granthaTitle} ${it.verseReference} (${it.titleEnglish})"
                                    }
                                    onAskGoogleAi(
                                        "Synthesize my ${filtered.size} bookmarked Shastra shlokas in the context of my birth chart: $refs. " +
                                            "Explain how these verses interact together in my active Mahadasha and offer practical guidance."
                                    )
                                },
                                shape = RoundedCornerShape(12.dp),
                                colors = ButtonDefaults.buttonColors(
                                    containerColor = MaterialTheme.colorScheme.primary,
                                    contentColor = MaterialTheme.colorScheme.onPrimary
                                ),
                                modifier = Modifier
                                    .fillMaxWidth()
                                    .minimumInteractiveComponentSize()
                                    .testTag("bookmarked_shlokas_ask_ai_button")
                            ) {
                                Icon(Icons.Default.AutoAwesome, contentDescription = null, modifier = Modifier.size(16.dp))
                                Spacer(modifier = Modifier.width(6.dp))
                                Text("Ask Gemini About My ${filtered.size} Bookmarked Verses")
                            }
                        }
                    }
                }
            }
        }
    }
}
