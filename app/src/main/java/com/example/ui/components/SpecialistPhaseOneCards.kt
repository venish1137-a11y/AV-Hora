package com.example.ui.components

import android.graphics.Paint
import android.graphics.Typeface
import androidx.compose.foundation.Canvas
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.clickable
import androidx.compose.foundation.gestures.detectTapGestures
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.ExperimentalLayoutApi
import androidx.compose.foundation.layout.FlowRow
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.aspectRatio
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
import androidx.compose.material.icons.filled.AccessTime
import androidx.compose.material.icons.filled.AutoAwesome
import androidx.compose.material.icons.filled.CheckCircle
import androidx.compose.material.icons.filled.EventAvailable
import androidx.compose.material.icons.filled.Radar
import androidx.compose.material.icons.filled.Tune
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
import androidx.compose.material3.Slider
import androidx.compose.material3.SliderDefaults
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
import androidx.compose.ui.draw.shadow
import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.drawscope.Stroke
import androidx.compose.ui.graphics.nativeCanvas
import androidx.compose.ui.graphics.toArgb
import androidx.compose.ui.input.pointer.pointerInput
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.unit.dp
import com.example.data.model.ElectionalActivity
import com.example.data.model.LocalTerminologyMode
import com.example.data.model.ParsedHoroscope
import com.example.data.model.SpecialistPhaseOneEngine
import com.example.data.model.displayTitle
import com.example.ui.theme.JetBrainsMonoFontFamily
import java.util.Locale
import kotlin.math.atan2
import kotlin.math.cos
import kotlin.math.min
import kotlin.math.roundToInt
import kotlin.math.sin

/**
 * 1. Birth Time Rectification (BTR) & Divisional Cuspal Sensitivity Card
 */
@OptIn(ExperimentalLayoutApi::class)
@Composable
fun BirthTimeRectificationCard(
    parsed: ParsedHoroscope,
    onApplyRectifiedTime: (String) -> Unit = {},
    modifier: Modifier = Modifier
) {
    val terminologyMode = LocalTerminologyMode.current
    var offsetSeconds by rememberSaveable { mutableIntStateOf(0) }
    val btr = remember(parsed, offsetSeconds) {
        SpecialistPhaseOneEngine.computeBtrAnalysis(parsed, offsetSeconds)
    }

    Card(
        modifier = modifier
            .shadow(
                elevation = 12.dp,
                shape = RoundedCornerShape(22.dp),
                ambientColor = MaterialTheme.colorScheme.primary
            )
            .border(
                width = 1.dp,
                brush = Brush.linearGradient(
                    colors = listOf(
                        MaterialTheme.colorScheme.primary.copy(alpha = 0.8f),
                        MaterialTheme.colorScheme.secondary.copy(alpha = 0.55f),
                        MaterialTheme.colorScheme.primary.copy(alpha = 0.8f)
                    )
                ),
                shape = RoundedCornerShape(22.dp)
            )
            .testTag("birth_time_rectification_card"),
        shape = RoundedCornerShape(22.dp),
        colors = CardDefaults.cardColors(
            containerColor = MaterialTheme.colorScheme.surfaceVariant.copy(alpha = 0.90f)
        )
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
                Row(verticalAlignment = Alignment.CenterVertically, modifier = Modifier.weight(1f)) {
                    Icon(
                        imageVector = Icons.Default.Tune,
                        contentDescription = null,
                        tint = MaterialTheme.colorScheme.primary
                    )
                    Spacer(modifier = Modifier.width(8.dp))
                    Column {
                        Text(
                            text = "Birth Time Rectification (BTR) & Cusp Sensitivity",
                            style = MaterialTheme.typography.titleLarge,
                            color = MaterialTheme.colorScheme.primary
                        )
                        Text(
                            text = "Pranapada • Kunda (×81) • Tattwa • D-9 / D-10 / D-60 / KP Sub-Lord Margins",
                            style = MaterialTheme.typography.bodySmall,
                            color = MaterialTheme.colorScheme.onSurfaceVariant
                        )
                    }
                }
                Surface(
                    color = MaterialTheme.colorScheme.primaryContainer,
                    shape = RoundedCornerShape(50)
                ) {
                    Text(
                        text = "${btr.currentAlignmentScore}% Match",
                        fontFamily = JetBrainsMonoFontFamily,
                        style = MaterialTheme.typography.labelSmall,
                        fontWeight = FontWeight.Bold,
                        color = MaterialTheme.colorScheme.onPrimaryContainer,
                        modifier = Modifier.padding(horizontal = 10.dp, vertical = 5.dp)
                    )
                }
            }

            // Interactive Time Shift Controls (-15m to +15m)
            Surface(
                color = MaterialTheme.colorScheme.surface.copy(alpha = 0.88f),
                shape = RoundedCornerShape(14.dp),
                modifier = Modifier
                    .fillMaxWidth()
                    .border(
                        1.dp,
                        MaterialTheme.colorScheme.primary.copy(alpha = 0.45f),
                        RoundedCornerShape(14.dp)
                    )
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
                        Column {
                            Text(
                                text = "Candidate Time: ${btr.shiftedTime} (${formatOffsetLabel(offsetSeconds)})",
                                fontFamily = JetBrainsMonoFontFamily,
                                style = MaterialTheme.typography.titleSmall,
                                fontWeight = FontWeight.Bold,
                                color = MaterialTheme.colorScheme.primary
                            )
                            Text(
                                text = "Shifted Lagna: ${btr.shiftedLagnaFormatted} • Tattwa: ${btr.birthTattwa}",
                                style = MaterialTheme.typography.labelSmall,
                                color = MaterialTheme.colorScheme.onSurfaceVariant
                            )
                        }
                    }

                    Slider(
                        value = offsetSeconds.toFloat(),
                        onValueChange = { offsetSeconds = ((it / 15f).roundToInt() * 15).coerceIn(-900, 900) },
                        valueRange = -900f..900f,
                        colors = SliderDefaults.colors(
                            thumbColor = MaterialTheme.colorScheme.primary,
                            activeTrackColor = MaterialTheme.colorScheme.primary
                        ),
                        modifier = Modifier.testTag("btr_time_slider")
                    )

                    Row(
                        modifier = Modifier.fillMaxWidth(),
                        horizontalArrangement = Arrangement.SpaceBetween,
                        verticalAlignment = Alignment.CenterVertically
                    ) {
                        Row(horizontalArrangement = Arrangement.spacedBy(6.dp)) {
                            listOf(-60 to "-1m", -15 to "-15s", 0 to "0s", 15 to "+15s", 60 to "+1m").forEach { (delta, lbl) ->
                                Surface(
                                    color = if (delta == 0 && offsetSeconds == 0) {
                                        MaterialTheme.colorScheme.primaryContainer
                                    } else {
                                        MaterialTheme.colorScheme.surfaceVariant
                                    },
                                    shape = RoundedCornerShape(8.dp),
                                    modifier = Modifier
                                        .clickable {
                                            offsetSeconds = if (delta == 0) 0 else (offsetSeconds + delta).coerceIn(-900, 900)
                                        }
                                ) {
                                    Text(
                                        text = lbl,
                                        fontFamily = JetBrainsMonoFontFamily,
                                        style = MaterialTheme.typography.labelSmall,
                                        fontWeight = FontWeight.Bold,
                                        modifier = Modifier.padding(horizontal = 8.dp, vertical = 4.dp)
                                    )
                                }
                            }
                        }

                        if (offsetSeconds != 0) {
                            Button(
                                onClick = { onApplyRectifiedTime(btr.shiftedTime) },
                                colors = ButtonDefaults.buttonColors(
                                    containerColor = MaterialTheme.colorScheme.primary,
                                    contentColor = MaterialTheme.colorScheme.onPrimary
                                ),
                                modifier = Modifier.testTag("apply_rectified_time_button")
                            ) {
                                Icon(
                                    imageVector = Icons.Default.CheckCircle,
                                    contentDescription = null,
                                    modifier = Modifier.size(15.dp)
                                )
                                Spacer(modifier = Modifier.width(6.dp))
                                Text("Apply ${btr.shiftedTime}", style = MaterialTheme.typography.labelSmall)
                            }
                        }
                    }
                }
            }

            // Pranapada, Kunda & D-60 Shastiamsha Verification Row
            Surface(
                color = MaterialTheme.colorScheme.surface.copy(alpha = 0.82f),
                shape = RoundedCornerShape(12.dp),
                modifier = Modifier.fillMaxWidth()
            ) {
                Column(
                    modifier = Modifier.padding(12.dp),
                    verticalArrangement = Arrangement.spacedBy(4.dp)
                ) {
                    Text(
                        text = "Classical BPHS Rectification Verification Points:",
                        style = MaterialTheme.typography.labelMedium,
                        fontWeight = FontWeight.Bold,
                        color = MaterialTheme.colorScheme.secondary
                    )
                    Text(
                        text = "• Pranapada Lagna: ${btr.pranapadaRasi.symbol} ${btr.pranapadaRasi.displayTitle(terminologyMode)} (${btr.pranapadaDegreeFormatted}) — ${if (btr.isPranapadaAligned) "✓ Aligned with Chandra" else "Adjust ±1–3m to align"}",
                        style = MaterialTheme.typography.bodySmall,
                        color = MaterialTheme.colorScheme.onSurface
                    )
                    Text(
                        text = "• Kunda Lagna (×81): ${btr.kundaRasi.symbol} ${btr.kundaRasi.displayTitle(terminologyMode)} — ${if (btr.isKundaAligned) "✓ Trines Janma Nakshatra" else "Shift seconds to trine Janma Star"}",
                        style = MaterialTheme.typography.bodySmall,
                        color = MaterialTheme.colorScheme.onSurface
                    )
                    Text(
                        text = "• Shastiamsha (D-60) Deity: ${btr.d60ShastiamshaDeity} (${btr.d60Nature})",
                        style = MaterialTheme.typography.bodySmall,
                        color = MaterialTheme.colorScheme.primary
                    )
                }
            }

            // Divisional Cuspal Boundary Margins Table
            Text(
                text = "Divisional Cuspal Boundary Sensitivity (Time until Sign/Lord Changes):",
                style = MaterialTheme.typography.labelMedium,
                fontWeight = FontWeight.Bold,
                color = MaterialTheme.colorScheme.onSurface
            )
            Column(verticalArrangement = Arrangement.spacedBy(6.dp)) {
                btr.boundaryMargins.forEach { m ->
                    Surface(
                        color = MaterialTheme.colorScheme.surface.copy(alpha = 0.85f),
                        shape = RoundedCornerShape(10.dp),
                        modifier = Modifier
                            .fillMaxWidth()
                            .border(
                                1.dp,
                                if (m.isHighlyTimeSensitive) MaterialTheme.colorScheme.tertiary.copy(alpha = 0.65f)
                                else MaterialTheme.colorScheme.outline.copy(alpha = 0.25f),
                                RoundedCornerShape(10.dp)
                            )
                    ) {
                        Row(
                            modifier = Modifier
                                .fillMaxWidth()
                                .padding(horizontal = 12.dp, vertical = 8.dp),
                            horizontalArrangement = Arrangement.SpaceBetween,
                            verticalAlignment = Alignment.CenterVertically
                        ) {
                            Column(modifier = Modifier.weight(1f)) {
                                Text(
                                    text = "${m.vargaCode} • ${m.vargaTitle}",
                                    style = MaterialTheme.typography.labelLarge,
                                    fontWeight = FontWeight.Bold,
                                    color = MaterialTheme.colorScheme.onSurface
                                )
                                Text(
                                    text = "${m.activeSign.symbol} ${m.activeSign.displayTitle(terminologyMode)} • ${m.activeSubLabel}",
                                    style = MaterialTheme.typography.labelSmall,
                                    color = MaterialTheme.colorScheme.primary
                                )
                            }
                            Column(horizontalAlignment = Alignment.End) {
                                Text(
                                    text = "◀ -${formatSecondsDuration(m.secondsToPreviousCusp)} | +${formatSecondsDuration(m.secondsToNextCusp)} ▶",
                                    fontFamily = JetBrainsMonoFontFamily,
                                    style = MaterialTheme.typography.labelSmall,
                                    fontWeight = FontWeight.Bold,
                                    color = if (m.isHighlyTimeSensitive) MaterialTheme.colorScheme.tertiary else MaterialTheme.colorScheme.secondary
                                )
                                if (m.isHighlyTimeSensitive) {
                                    Text(
                                        text = "⚠ Cusp Boundary < 2m",
                                        style = MaterialTheme.typography.labelSmall,
                                        color = MaterialTheme.colorScheme.tertiary
                                    )
                                }
                            }
                        }
                    }
                }
            }

            // Top Recommended BTR Candidate Timestamps
            Text(
                text = "Highest-Scoring Rectified Timestamps in ±15m Window (Tap to Preview):",
                style = MaterialTheme.typography.labelMedium,
                fontWeight = FontWeight.Bold,
                color = MaterialTheme.colorScheme.primary
            )
            LazyRow(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                items(btr.topCandidates) { cand ->
                    FilterChip(
                        selected = offsetSeconds == cand.offsetSeconds,
                        onClick = { offsetSeconds = cand.offsetSeconds },
                        label = {
                            Text("${cand.formattedTime} (${formatOffsetLabel(cand.offsetSeconds)} • ${cand.alignmentScore}%)")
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
}

private fun formatOffsetLabel(sec: Int): String {
    if (sec == 0) return "Recorded Birth Time"
    val sign = if (sec > 0) "+" else "-"
    val absSec = kotlin.math.abs(sec)
    val m = absSec / 60
    val s = absSec % 60
    return if (m > 0 && s > 0) "${sign}${m}m ${s}s" else if (m > 0) "${sign}${m}m" else "${sign}${s}s"
}

private fun formatSecondsDuration(sec: Int): String {
    val m = sec / 60
    val s = sec % 60
    return if (m > 0) "${m}m ${s}s" else "${s}s"
}

/**
 * 2. 3-Ring Concentric Sudarshana Chakra (Lagna / Chandra / Surya Wheel),
 * Exact Longitudinal Sphuta Drishti (Virupas) & Graha Yuddha / 64th Navamsa Card
 */
@OptIn(ExperimentalLayoutApi::class)
@Composable
fun SudarshanaAndSphutaDrishtiCard(
    parsed: ParsedHoroscope,
    modifier: Modifier = Modifier
) {
    val terminologyMode = LocalTerminologyMode.current
    val report = remember(parsed) { SpecialistPhaseOneEngine.computeSudarshanaAndDrishti(parsed) }
    var selectedHouseNum by rememberSaveable { mutableIntStateOf(report.activeSudarshanaYearHouse) }

    val selectedHouse = report.houses.firstOrNull { it.houseNumber == selectedHouseNum }
        ?: report.houses.first()

    val primaryGold = MaterialTheme.colorScheme.primary
    val secondaryTeal = MaterialTheme.colorScheme.secondary
    val tertiaryAmber = MaterialTheme.colorScheme.tertiary
    val surfaceColor = MaterialTheme.colorScheme.surface
    val onSurfaceColor = MaterialTheme.colorScheme.onSurface

    Card(
        modifier = modifier
            .shadow(
                elevation = 12.dp,
                shape = RoundedCornerShape(22.dp),
                ambientColor = MaterialTheme.colorScheme.primary
            )
            .border(
                width = 1.dp,
                brush = Brush.linearGradient(
                    colors = listOf(
                        MaterialTheme.colorScheme.primary.copy(alpha = 0.8f),
                        MaterialTheme.colorScheme.secondary.copy(alpha = 0.55f),
                        MaterialTheme.colorScheme.primary.copy(alpha = 0.8f)
                    )
                ),
                shape = RoundedCornerShape(22.dp)
            )
            .testTag("sudarshana_drishti_card"),
        shape = RoundedCornerShape(22.dp),
        colors = CardDefaults.cardColors(
            containerColor = MaterialTheme.colorScheme.surfaceVariant.copy(alpha = 0.90f)
        )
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
                Row(verticalAlignment = Alignment.CenterVertically, modifier = Modifier.weight(1f)) {
                    Icon(
                        imageVector = Icons.Default.Radar,
                        contentDescription = null,
                        tint = MaterialTheme.colorScheme.primary
                    )
                    Spacer(modifier = Modifier.width(8.dp))
                    Column {
                        Text(
                            text = "Sudarshana Chakra & Sphuta Drishti Matrix",
                            style = MaterialTheme.typography.titleLarge,
                            color = MaterialTheme.colorScheme.primary
                        )
                        Text(
                            text = "3-Ring Concentric Wheel (Lagna • Chandra • Surya) + Virupa Orbs & 64th Navamsa",
                            style = MaterialTheme.typography.bodySmall,
                            color = MaterialTheme.colorScheme.onSurfaceVariant
                        )
                    }
                }
                Surface(
                    color = MaterialTheme.colorScheme.secondaryContainer,
                    shape = RoundedCornerShape(50)
                ) {
                    Text(
                        text = "Age ${report.nativeAgeYears} • Year H${report.activeSudarshanaYearHouse}",
                        style = MaterialTheme.typography.labelSmall,
                        fontWeight = FontWeight.Bold,
                        color = MaterialTheme.colorScheme.onSecondaryContainer,
                        modifier = Modifier.padding(horizontal = 10.dp, vertical = 4.dp)
                    )
                }
            }

            // 3-Ring Concentric Sudarshana Chakra Interactive Canvas
            Box(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(horizontal = 12.dp),
                contentAlignment = Alignment.Center
            ) {
                Canvas(
                    modifier = Modifier
                        .fillMaxWidth(0.92f)
                        .aspectRatio(1f)
                        .pointerInput(Unit) {
                            detectTapGestures { offset ->
                                val cx = size.width / 2f
                                val cy = size.height / 2f
                                val dx = offset.x - cx
                                val dy = offset.y - cy
                                // Top is -90 deg (House 1 centered at top, anti-clockwise 30 deg sectors)
                                val angleDeg = (Math.toDegrees(atan2(dy.toDouble(), dx.toDouble())) + 90.0 + 15.0).mod(360.0)
                                val sector = ((360.0 - angleDeg).mod(360.0) / 30.0).toInt().coerceIn(0, 11)
                                selectedHouseNum = sector + 1
                            }
                        }
                        .testTag("sudarshana_concentric_canvas")
                ) {
                    val cx = size.width / 2f
                    val cy = size.height / 2f
                    val maxR = min(cx, cy) * 0.95f
                    val rOuter = maxR
                    val rMid = maxR * 0.72f
                    val rInner = maxR * 0.46f
                    val rCore = maxR * 0.20f

                    // Background disc
                    drawCircle(
                        color = surfaceColor,
                        radius = rOuter,
                        center = Offset(cx, cy)
                    )

                    // Highlight selected House sector
                    val selIdx = (selectedHouseNum - 1).coerceIn(0, 11)
                    val startAngleDeg = -90f - 15f - selIdx * 30f
                    drawArc(
                        color = primaryGold.copy(alpha = 0.20f),
                        startAngle = startAngleDeg,
                        sweepAngle = 30f,
                        useCenter = true,
                        topLeft = Offset(cx - rOuter, cy - rOuter),
                        size = androidx.compose.ui.geometry.Size(rOuter * 2f, rOuter * 2f)
                    )

                    // Concentric Rings
                    drawCircle(color = tertiaryAmber.copy(alpha = 0.7f), radius = rOuter, center = Offset(cx, cy), style = Stroke(width = 2.2f))
                    drawCircle(color = secondaryTeal.copy(alpha = 0.75f), radius = rMid, center = Offset(cx, cy), style = Stroke(width = 2f))
                    drawCircle(color = primaryGold.copy(alpha = 0.85f), radius = rInner, center = Offset(cx, cy), style = Stroke(width = 2.2f))
                    drawCircle(color = primaryGold.copy(alpha = 0.6f), radius = rCore, center = Offset(cx, cy), style = Stroke(width = 1.5f))

                    // 12 Radial Spokes & Ring Labels
                    val labelPaint = Paint(Paint.ANTI_ALIAS_FLAG).apply {
                        color = onSurfaceColor.toArgb()
                        textSize = maxR * 0.062f
                        typeface = Typeface.create(Typeface.MONOSPACE, Typeface.BOLD)
                        textAlign = Paint.Align.CENTER
                    }
                    val housePaint = Paint(Paint.ANTI_ALIAS_FLAG).apply {
                        color = primaryGold.toArgb()
                        textSize = maxR * 0.055f
                        typeface = Typeface.create(Typeface.SANS_SERIF, Typeface.BOLD)
                        textAlign = Paint.Align.CENTER
                    }

                    report.houses.forEach { hItem ->
                        val idx = hItem.houseNumber - 1
                        val spokeAngleRad = Math.toRadians((-90.0 - 15.0 - idx * 30.0))
                        val sx = cx + rCore * cos(spokeAngleRad).toFloat()
                        val sy = cy + rCore * sin(spokeAngleRad).toFloat()
                        val ex = cx + rOuter * cos(spokeAngleRad).toFloat()
                        val ey = cy + rOuter * sin(spokeAngleRad).toFloat()
                        drawLine(
                            color = primaryGold.copy(alpha = 0.35f),
                            start = Offset(sx, sy),
                            end = Offset(ex, ey),
                            strokeWidth = 1.2f
                        )

                        // Center angle of this house sector
                        val centerRad = Math.toRadians((-90.0 - idx * 30.0))
                        val r1 = (rCore + rInner) / 2f
                        val r2 = (rInner + rMid) / 2f
                        val r3 = (rMid + rOuter) / 2f

                        val x1 = cx + r1 * cos(centerRad).toFloat()
                        val y1 = cy + r1 * sin(centerRad).toFloat() + 4f
                        val x2 = cx + r2 * cos(centerRad).toFloat()
                        val y2 = cy + r2 * sin(centerRad).toFloat() + 4f
                        val x3 = cx + r3 * cos(centerRad).toFloat()
                        val y3 = cy + r3 * sin(centerRad).toFloat() + 4f

                        drawContext.canvas.nativeCanvas.apply {
                            val lTxt = "${hItem.lagnaRasi.number}${if (hItem.lagnaOccupants.isNotEmpty()) "•${hItem.lagnaOccupants.first()}" else ""}"
                            val cTxt = "${hItem.chandraRasi.number}${if (hItem.chandraOccupants.isNotEmpty()) "•${hItem.chandraOccupants.first()}" else ""}"
                            val sTxt = "H${hItem.houseNumber}:${hItem.suryaRasi.shortCode}"
                            drawText(lTxt, x1, y1, labelPaint)
                            drawText(cTxt, x2, y2, labelPaint)
                            drawText(sTxt, x3, y3, housePaint)
                        }
                    }

                    drawContext.canvas.nativeCanvas.drawText(
                        "☉☽Asc",
                        cx,
                        cy + 5f,
                        housePaint
                    )
                }
            }

            Text(
                text = "Inner Ring: Udaya Lagna  •  Middle Ring: Chandra (Moon)  •  Outer Ring: Surya (Sun) — Tap any sector or H1–H12 chip:",
                style = MaterialTheme.typography.labelSmall,
                color = MaterialTheme.colorScheme.onSurfaceVariant
            )

            LazyRow(horizontalArrangement = Arrangement.spacedBy(6.dp)) {
                items(report.houses) { hItem ->
                    FilterChip(
                        selected = selectedHouseNum == hItem.houseNumber,
                        onClick = { selectedHouseNum = hItem.houseNumber },
                        label = {
                            Text("H${hItem.houseNumber} (${hItem.compositeStrengthPercent}%)")
                        },
                        colors = FilterChipDefaults.filterChipColors(
                            selectedContainerColor = MaterialTheme.colorScheme.primaryContainer,
                            selectedLabelColor = MaterialTheme.colorScheme.onPrimaryContainer
                        )
                    )
                }
            }

            // Selected House Triple-Lagna Synthesis Box
            Surface(
                color = MaterialTheme.colorScheme.surface.copy(alpha = 0.88f),
                shape = RoundedCornerShape(14.dp),
                modifier = Modifier
                    .fillMaxWidth()
                    .border(
                        1.dp,
                        MaterialTheme.colorScheme.primary.copy(alpha = 0.5f),
                        RoundedCornerShape(14.dp)
                    )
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
                            text = "Bhava H${selectedHouse.houseNumber} Triple-Lagna Synthesis",
                            style = MaterialTheme.typography.titleSmall,
                            fontWeight = FontWeight.Bold,
                            color = MaterialTheme.colorScheme.primary
                        )
                        Text(
                            text = "Composite: ${selectedHouse.compositeStrengthPercent}%",
                            fontFamily = JetBrainsMonoFontFamily,
                            style = MaterialTheme.typography.labelMedium,
                            fontWeight = FontWeight.Bold,
                            color = MaterialTheme.colorScheme.secondary
                        )
                    }
                    Text(
                        text = selectedHouse.synthesisNote,
                        style = MaterialTheme.typography.bodySmall,
                        color = MaterialTheme.colorScheme.onSurface
                    )
                    LinearProgressIndicator(
                        progress = { (selectedHouse.compositeStrengthPercent / 100f).coerceIn(0.1f, 1f) },
                        modifier = Modifier
                            .fillMaxWidth()
                            .height(5.dp)
                            .clip(RoundedCornerShape(50)),
                        color = MaterialTheme.colorScheme.primary,
                        trackColor = MaterialTheme.colorScheme.outline.copy(alpha = 0.25f)
                    )
                }
            }

            HorizontalDivider(color = MaterialTheme.colorScheme.outline.copy(alpha = 0.3f))

            // Exact Longitudinal Sphuta Drishti (Virupas 0..60)
            Text(
                text = "Sphuta Drishti (Exact Longitudinal Aspect Orbs in Virupas • Max 60v):",
                style = MaterialTheme.typography.titleSmall,
                fontWeight = FontWeight.Bold,
                color = MaterialTheme.colorScheme.primary
            )
            Column(verticalArrangement = Arrangement.spacedBy(6.dp)) {
                report.topSphutaDrishtis.forEach { d ->
                    Surface(
                        color = MaterialTheme.colorScheme.surface.copy(alpha = 0.85f),
                        shape = RoundedCornerShape(10.dp),
                        modifier = Modifier.fillMaxWidth()
                    ) {
                        Row(
                            modifier = Modifier
                                .fillMaxWidth()
                                .padding(horizontal = 12.dp, vertical = 8.dp),
                            horizontalArrangement = Arrangement.SpaceBetween,
                            verticalAlignment = Alignment.CenterVertically
                        ) {
                            Column(modifier = Modifier.weight(1f)) {
                                Text(
                                    text = "${d.aspectingSymbol} ${d.aspectingGraha} ➔ ${d.targetSymbol} ${d.targetGraha} (${d.aspectTypeLabel})",
                                    style = MaterialTheme.typography.labelLarge,
                                    fontWeight = FontWeight.Bold,
                                    color = MaterialTheme.colorScheme.onSurface
                                )
                                Text(
                                    text = "Separation: ${String.format(Locale.US, "%.1f°", d.angularSeparationDeg)} • ${d.effectQuality}",
                                    style = MaterialTheme.typography.labelSmall,
                                    color = MaterialTheme.colorScheme.onSurfaceVariant
                                )
                            }
                            Surface(
                                color = MaterialTheme.colorScheme.primaryContainer,
                                shape = RoundedCornerShape(50)
                            ) {
                                Text(
                                    text = String.format(Locale.US, "%.1f / 60v", d.virupas),
                                    fontFamily = JetBrainsMonoFontFamily,
                                    style = MaterialTheme.typography.labelSmall,
                                    fontWeight = FontWeight.Bold,
                                    color = MaterialTheme.colorScheme.onPrimaryContainer,
                                    modifier = Modifier.padding(horizontal = 8.dp, vertical = 3.dp)
                                )
                            }
                        }
                    }
                }
            }

            // Graha Yuddha & 64th Navamsa / 22nd Drekkana Diagnostics Box
            Surface(
                color = MaterialTheme.colorScheme.surface.copy(alpha = 0.88f),
                shape = RoundedCornerShape(14.dp),
                modifier = Modifier
                    .fillMaxWidth()
                    .border(
                        1.dp,
                        MaterialTheme.colorScheme.secondary.copy(alpha = 0.45f),
                        RoundedCornerShape(14.dp)
                    )
            ) {
                Column(
                    modifier = Modifier.padding(12.dp),
                    verticalArrangement = Arrangement.spacedBy(5.dp)
                ) {
                    Text(
                        text = "Graha Yuddha (Planetary War) & 64th Navamsa / 22nd Drekkana:",
                        style = MaterialTheme.typography.titleSmall,
                        fontWeight = FontWeight.Bold,
                        color = MaterialTheme.colorScheme.secondary
                    )
                    Text(
                        text = "⚔ ${report.grahaYuddha.shastraNote}",
                        style = MaterialTheme.typography.bodySmall,
                        color = MaterialTheme.colorScheme.onSurface
                    )
                    Text(
                        text = "• 22nd Drekkana (Khara): ${report.karmicPoints.khara22ndDrekkanaSign.displayTitle(terminologyMode)} (Lord: ${report.karmicPoints.khara22ndDrekkanaLord}) — ${report.karmicPoints.drekkanaNature}",
                        style = MaterialTheme.typography.bodySmall,
                        color = MaterialTheme.colorScheme.onSurface
                    )
                    Text(
                        text = "• 64th Navamsa from Lagna: ${report.karmicPoints.navamsa64thFromLagnaSign.displayTitle(terminologyMode)} (${report.karmicPoints.navamsa64thFromLagnaLord})  |  From Moon: ${report.karmicPoints.navamsa64thFromMoonSign.displayTitle(terminologyMode)} (${report.karmicPoints.navamsa64thFromMoonLord})",
                        style = MaterialTheme.typography.bodySmall,
                        color = MaterialTheme.colorScheme.primary
                    )
                    Text(
                        text = "• Mrityu Bhaga Check: ${report.karmicPoints.mrityuBhagaStatus}",
                        style = MaterialTheme.typography.labelSmall,
                        color = MaterialTheme.colorScheme.onSurfaceVariant
                    )
                }
            }
        }
    }
}

/**
 * 3. Personalized Future-Date Muhurta Chintamani Electional Finder Card
 */
@OptIn(ExperimentalLayoutApi::class)
@Composable
fun PersonalizedMuhurtaFinderCard(
    parsed: ParsedHoroscope,
    modifier: Modifier = Modifier
) {
    val terminologyMode = LocalTerminologyMode.current
    var selectedActivity by rememberSaveable { mutableStateOf(ElectionalActivity.VYAPAR_BUSINESS) }
    var startOffsetDays by rememberSaveable { mutableIntStateOf(0) }

    val daysList = remember(parsed, selectedActivity, startOffsetDays) {
        SpecialistPhaseOneEngine.computePersonalizedMuhurtaScan(
            parsed = parsed,
            activity = selectedActivity,
            startOffsetDays = startOffsetDays
        )
    }

    Card(
        modifier = modifier
            .shadow(
                elevation = 12.dp,
                shape = RoundedCornerShape(22.dp),
                ambientColor = MaterialTheme.colorScheme.primary
            )
            .border(
                width = 1.dp,
                brush = Brush.linearGradient(
                    colors = listOf(
                        MaterialTheme.colorScheme.primary.copy(alpha = 0.8f),
                        MaterialTheme.colorScheme.secondary.copy(alpha = 0.55f),
                        MaterialTheme.colorScheme.primary.copy(alpha = 0.8f)
                    )
                ),
                shape = RoundedCornerShape(22.dp)
            )
            .testTag("personalized_muhurta_finder_card"),
        shape = RoundedCornerShape(22.dp),
        colors = CardDefaults.cardColors(
            containerColor = MaterialTheme.colorScheme.surfaceVariant.copy(alpha = 0.90f)
        )
    ) {
        Column(
            modifier = Modifier
                .fillMaxWidth()
                .padding(16.dp),
            verticalArrangement = Arrangement.spacedBy(12.dp)
        ) {
            Row(verticalAlignment = Alignment.CenterVertically) {
                Icon(
                    imageVector = Icons.Default.EventAvailable,
                    contentDescription = null,
                    tint = MaterialTheme.colorScheme.primary
                )
                Spacer(modifier = Modifier.width(8.dp))
                Column {
                    Text(
                        text = "Personalized Muhurta Chintamani (Electional Finder)",
                        style = MaterialTheme.typography.titleLarge,
                        color = MaterialTheme.colorScheme.primary
                    )
                    Text(
                        text = "Future-Date Scanner • Personal Tarabala (1–9), Chandrabala & Panchaka Rahita",
                        style = MaterialTheme.typography.bodySmall,
                        color = MaterialTheme.colorScheme.onSurfaceVariant
                    )
                }
            }

            // Activity Selector Chips
            LazyRow(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                items(ElectionalActivity.entries) { act ->
                    FilterChip(
                        selected = selectedActivity == act,
                        onClick = { selectedActivity = act },
                        label = { Text("${act.title} (${act.sanskritTitle})") },
                        colors = FilterChipDefaults.filterChipColors(
                            selectedContainerColor = MaterialTheme.colorScheme.primary,
                            selectedLabelColor = MaterialTheme.colorScheme.onPrimary
                        ),
                        modifier = Modifier.testTag("muhurta_activity_${act.name.lowercase()}")
                    )
                }
            }

            // Future Date Window Selector
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.spacedBy(8.dp)
            ) {
                listOf(
                    0 to "Next 7 Days",
                    7 to "+1 Week",
                    14 to "+2 Weeks",
                    30 to "+1 Month"
                ).forEach { (offset, label) ->
                    FilterChip(
                        selected = startOffsetDays == offset,
                        onClick = { startOffsetDays = offset },
                        label = {
                            Text(
                                text = label,
                                maxLines = 1,
                                overflow = TextOverflow.Ellipsis
                            )
                        },
                        modifier = Modifier.weight(1f)
                    )
                }
            }

            // Ranked 7-Day Electional List
            Column(verticalArrangement = Arrangement.spacedBy(8.dp)) {
                daysList.forEach { day ->
                    val isTop = day.totalMuhurtaScore >= 75
                    Surface(
                        color = MaterialTheme.colorScheme.surface.copy(alpha = 0.88f),
                        shape = RoundedCornerShape(14.dp),
                        modifier = Modifier
                            .fillMaxWidth()
                            .border(
                                1.dp,
                                if (isTop) MaterialTheme.colorScheme.secondary.copy(alpha = 0.65f)
                                else MaterialTheme.colorScheme.outline.copy(alpha = 0.25f),
                                RoundedCornerShape(14.dp)
                            )
                    ) {
                        Column(
                            modifier = Modifier.padding(12.dp),
                            verticalArrangement = Arrangement.spacedBy(4.dp)
                        ) {
                            Row(
                                modifier = Modifier.fillMaxWidth(),
                                horizontalArrangement = Arrangement.SpaceBetween,
                                verticalAlignment = Alignment.CenterVertically
                            ) {
                                Column(modifier = Modifier.weight(1f)) {
                                    Text(
                                        text = "${day.dateIso} (${day.weekdayName}) • ${day.verdictBadge}",
                                        style = MaterialTheme.typography.titleSmall,
                                        fontWeight = FontWeight.Bold,
                                        color = if (isTop) MaterialTheme.colorScheme.secondary else MaterialTheme.colorScheme.primary
                                    )
                                    Text(
                                        text = "Moon: ${day.transitMoonRasi.symbol} ${day.transitMoonRasi.displayTitle(terminologyMode)} • Star: ${day.transitNakshatra} • ${day.tithiName}",
                                        style = MaterialTheme.typography.labelSmall,
                                        color = MaterialTheme.colorScheme.onSurface
                                    )
                                }
                                Surface(
                                    color = if (isTop) MaterialTheme.colorScheme.secondaryContainer else MaterialTheme.colorScheme.primaryContainer,
                                    shape = RoundedCornerShape(50)
                                ) {
                                    Text(
                                        text = "${day.totalMuhurtaScore}/100",
                                        fontFamily = JetBrainsMonoFontFamily,
                                        style = MaterialTheme.typography.labelMedium,
                                        fontWeight = FontWeight.Bold,
                                        color = if (isTop) MaterialTheme.colorScheme.onSecondaryContainer else MaterialTheme.colorScheme.onPrimaryContainer,
                                        modifier = Modifier.padding(horizontal = 10.dp, vertical = 4.dp)
                                    )
                                }
                            }

                            Row(
                                modifier = Modifier.fillMaxWidth(),
                                horizontalArrangement = Arrangement.spacedBy(8.dp)
                            ) {
                                Text(
                                    text = "${if (day.isTarabalaAuspicious) "✓" else "⚠"} Tara ${day.taraNumber}: ${day.taraName}",
                                    style = MaterialTheme.typography.labelSmall,
                                    color = if (day.isTarabalaAuspicious) MaterialTheme.colorScheme.secondary else MaterialTheme.colorScheme.tertiary
                                )
                            }
                            Text(
                                text = "${if (day.isChandrabalaAuspicious) "✓" else "⚠"} Chandrabala: H${day.chandraHouseFromNatalMoon} from Natal Moon  •  ${day.panchakaStatus}",
                                style = MaterialTheme.typography.labelSmall,
                                color = MaterialTheme.colorScheme.onSurfaceVariant
                            )
                            Text(
                                text = "🕰 Best Window: ${day.goldenWindowHours}",
                                style = MaterialTheme.typography.labelSmall,
                                fontWeight = FontWeight.SemiBold,
                                color = MaterialTheme.colorScheme.primary
                            )
                            Text(
                                text = day.activitySuitabilityNote,
                                style = MaterialTheme.typography.bodySmall,
                                color = MaterialTheme.colorScheme.onSurfaceVariant
                            )
                        }
                    }
                }
            }
        }
    }
}
