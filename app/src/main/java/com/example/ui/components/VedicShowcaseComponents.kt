package com.example.ui.components

import androidx.compose.animation.AnimatedContent
import androidx.compose.animation.core.FastOutSlowInEasing
import androidx.compose.animation.core.LinearEasing
import androidx.compose.animation.core.RepeatMode
import androidx.compose.animation.core.animateFloat
import androidx.compose.animation.core.animateFloatAsState
import androidx.compose.animation.core.infiniteRepeatable
import androidx.compose.animation.core.rememberInfiniteTransition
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
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.offset
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.lazy.LazyRow
import androidx.compose.foundation.lazy.itemsIndexed
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.AccountBalanceWallet
import androidx.compose.material.icons.filled.AutoAwesome
import androidx.compose.material.icons.filled.Favorite
import androidx.compose.material.icons.filled.HealthAndSafety
import androidx.compose.material.icons.filled.NightsStay
import androidx.compose.material.icons.filled.SelfImprovement
import androidx.compose.material.icons.filled.Work
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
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
import androidx.compose.ui.draw.shadow
import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.geometry.Size
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.Path
import androidx.compose.ui.graphics.StrokeCap
import androidx.compose.ui.graphics.drawscope.Stroke
import androidx.compose.ui.graphics.drawscope.rotate
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.unit.dp
import com.example.data.model.DashaPeriod
import com.example.data.model.GrahaPosition
import com.example.data.model.LocalTerminologyMode
import com.example.data.model.ParsedHoroscope
import com.example.data.model.RasiInfo
import com.example.data.model.TerminologyMode
import com.example.data.model.displayTitle
import com.example.data.model.houseLabel
import com.example.ui.theme.JetBrainsMonoFontFamily
import kotlin.math.cos
import kotlin.math.min
import kotlin.math.sin

/**
 * Distinct Navagraha color palette for colored planet icons & badges.
 */
fun navagrahaAccentColor(planetIdOrLord: String): Color {
    return when (planetIdOrLord.trim().lowercase()) {
        "sun", "surya" -> Color(0xFFF59E0B)       // Radiant Solar Amber-Gold
        "moon", "chandra" -> Color(0xFF38BDF8)    // Lunar Pearl Cyan
        "mars", "mangala", "kuja" -> Color(0xFFEF4444) // Crimson Coral
        "mercury", "budha" -> Color(0xFF10B981)   // Emerald Green
        "jupiter", "guru", "brihaspati" -> Color(0xFFD4AF37) // Royal Guru Gold
        "venus", "shukra" -> Color(0xFFF472B6)    // Shukra Rose-Diamond
        "saturn", "shani" -> Color(0xFF818CF8)    // Sapphire Indigo
        "rahu" -> Color(0xFFA855F7)               // Mystic Amethyst
        "ketu" -> Color(0xFFFB923C)               // Sacred Terracotta Flame
        else -> Color(0xFFD4AF37)
    }
}

fun navagrahaSymbolForLord(lord: String): String {
    return when (lord.trim().lowercase()) {
        "sun", "surya" -> "☉"
        "moon", "chandra" -> "☽"
        "mars", "mangala" -> "♂"
        "mercury", "budha" -> "☿"
        "jupiter", "guru" -> "♃"
        "venus", "shukra" -> "♀"
        "saturn", "shani" -> "♄"
        "rahu" -> "☊"
        "ketu" -> "☋"
        else -> "✦"
    }
}

/**
 * SCREEN 3: Clean glassmorphic Planet Table cards with colored planet icons,
 * gentle floating planet animation, Sign, House, Nakshatra, and Degree.
 */
@Composable
fun GlassPlanetTableSection(
    grahas: List<GrahaPosition>,
    onSelectRasi: (Int) -> Unit = {},
    modifier: Modifier = Modifier
) {
    val terminologyMode = LocalTerminologyMode.current
    val infiniteTransition = rememberInfiniteTransition(label = "floating_planets")
    val floatPhase by infiniteTransition.animateFloat(
        initialValue = 0f,
        targetValue = 360f,
        animationSpec = infiniteRepeatable(
            animation = tween(durationMillis = 6000, easing = LinearEasing),
            repeatMode = RepeatMode.Restart
        ),
        label = "planet_float_phase"
    )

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
                        MaterialTheme.colorScheme.primary.copy(alpha = 0.72f),
                        MaterialTheme.colorScheme.primary.copy(alpha = 0.22f),
                        MaterialTheme.colorScheme.secondary.copy(alpha = 0.45f)
                    )
                ),
                shape = RoundedCornerShape(22.dp)
            )
            .testTag("planet_table_section"),
        shape = RoundedCornerShape(22.dp),
        colors = CardDefaults.cardColors(
            containerColor = MaterialTheme.colorScheme.surfaceVariant.copy(alpha = 0.88f)
        )
    ) {
        Column(
            modifier = Modifier
                .fillMaxWidth()
                .padding(16.dp),
            verticalArrangement = Arrangement.spacedBy(10.dp)
        ) {
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.SpaceBetween,
                verticalAlignment = Alignment.CenterVertically
            ) {
                Column {
                    Text(
                        text = when (terminologyMode) {
                            TerminologyMode.VEDIC_SANSKRIT -> "Navagraha Sphuta & Bhava Chakra"
                            TerminologyMode.GLOBAL_ENGLISH -> "Planetary Positions & Houses"
                            TerminologyMode.BILINGUAL -> "Navagraha Planetary Table"
                        },
                        style = MaterialTheme.typography.titleLarge,
                        color = MaterialTheme.colorScheme.primary
                    )
                    Text(
                        text = "Planet • Sign (Rasi) • House (Bhava) • Nakshatra • Sidereal Degree",
                        style = MaterialTheme.typography.bodySmall,
                        color = MaterialTheme.colorScheme.onSurfaceVariant
                    )
                }
                Surface(
                    color = MaterialTheme.colorScheme.primary.copy(alpha = 0.16f),
                    shape = RoundedCornerShape(50),
                    modifier = Modifier.border(
                        1.dp,
                        MaterialTheme.colorScheme.primary.copy(alpha = 0.5f),
                        RoundedCornerShape(50)
                    )
                ) {
                    Text(
                        text = "${grahas.size} Grahas",
                        style = MaterialTheme.typography.labelSmall,
                        color = MaterialTheme.colorScheme.primary,
                        modifier = Modifier.padding(horizontal = 10.dp, vertical = 4.dp)
                    )
                }
            }

            HorizontalDivider(color = MaterialTheme.colorScheme.primary.copy(alpha = 0.25f))

            val radBase = Math.toRadians(floatPhase.toDouble())
            grahas.forEachIndexed { index, graha ->
                val pColor = navagrahaAccentColor(graha.id)
                val floatOffsetY = (sin(radBase + index * 0.7) * 2.5).toFloat()

                Surface(
                    color = MaterialTheme.colorScheme.surface.copy(alpha = 0.78f),
                    shape = RoundedCornerShape(16.dp),
                    modifier = Modifier
                        .fillMaxWidth()
                        .border(
                            width = 1.dp,
                            brush = Brush.horizontalGradient(
                                colors = listOf(
                                    pColor.copy(alpha = 0.55f),
                                    MaterialTheme.colorScheme.primary.copy(alpha = 0.22f)
                                )
                            ),
                            shape = RoundedCornerShape(16.dp)
                        )
                        .clickable { onSelectRasi(graha.rasi.number) }
                ) {
                    Column(
                        modifier = Modifier
                            .fillMaxWidth()
                            .padding(horizontal = 12.dp, vertical = 10.dp),
                        verticalArrangement = Arrangement.spacedBy(6.dp)
                    ) {
                        Row(
                            modifier = Modifier.fillMaxWidth(),
                            horizontalArrangement = Arrangement.SpaceBetween,
                            verticalAlignment = Alignment.CenterVertically
                        ) {
                            // Colored Floating Planet Icon + Name
                            Row(
                                verticalAlignment = Alignment.CenterVertically,
                                modifier = Modifier.weight(1.15f)
                            ) {
                                Box(
                                    modifier = Modifier
                                        .offset(y = floatOffsetY.dp)
                                        .size(40.dp)
                                        .shadow(6.dp, CircleShape, ambientColor = pColor, spotColor = pColor)
                                        .clip(CircleShape)
                                        .background(
                                            Brush.radialGradient(
                                                colors = listOf(
                                                    pColor.copy(alpha = 0.35f),
                                                    pColor.copy(alpha = 0.12f)
                                                )
                                            )
                                        )
                                        .border(1.2.dp, pColor.copy(alpha = 0.85f), CircleShape),
                                    contentAlignment = Alignment.Center
                                ) {
                                    Text(
                                        text = graha.symbol,
                                        style = MaterialTheme.typography.titleMedium,
                                        fontWeight = FontWeight.Bold,
                                        color = pColor
                                    )
                                }
                                Spacer(modifier = Modifier.width(10.dp))
                                Column {
                                    val retroTag = if (graha.isRetrograde && graha.id !in setOf("rahu", "ketu")) " (R)" else ""
                                    val karakaTag = if (graha.karaka.isNotBlank()) " [${graha.karaka}]" else ""
                                    Text(
                                        text = "${graha.displayTitle(terminologyMode)}$retroTag$karakaTag",
                                        style = MaterialTheme.typography.titleSmall,
                                        fontWeight = FontWeight.Bold,
                                        color = MaterialTheme.colorScheme.onSurface,
                                        maxLines = 1,
                                        overflow = TextOverflow.Ellipsis
                                    )
                                    Text(
                                        text = graha.houseLabel(terminologyMode),
                                        style = MaterialTheme.typography.labelSmall,
                                        color = pColor
                                    )
                                }
                            }

                            // Sign & Nakshatra Column
                            Column(
                                horizontalAlignment = Alignment.CenterHorizontally,
                                modifier = Modifier.weight(1.1f)
                            ) {
                                Text(
                                    text = "${graha.rasi.symbol} ${graha.rasi.displayTitle(terminologyMode)}",
                                    style = MaterialTheme.typography.bodyMedium,
                                    fontWeight = FontWeight.SemiBold,
                                    color = MaterialTheme.colorScheme.onSurface,
                                    maxLines = 1,
                                    overflow = TextOverflow.Ellipsis
                                )
                                Text(
                                    text = if (graha.nakshatra != "—") {
                                        "${graha.nakshatra}${graha.pada?.let { " P$it" } ?: ""}"
                                    } else {
                                        graha.rasi.sanskritName
                                    },
                                    style = MaterialTheme.typography.labelSmall,
                                    color = MaterialTheme.colorScheme.onSurfaceVariant,
                                    maxLines = 1,
                                    overflow = TextOverflow.Ellipsis
                                )
                            }

                            // Degree Badge
                            Surface(
                                color = MaterialTheme.colorScheme.primary.copy(alpha = 0.14f),
                                shape = RoundedCornerShape(10.dp),
                                modifier = Modifier.border(
                                    1.dp,
                                    MaterialTheme.colorScheme.primary.copy(alpha = 0.38f),
                                    RoundedCornerShape(10.dp)
                                )
                            ) {
                                Text(
                                    text = graha.formattedDegree,
                                    fontFamily = JetBrainsMonoFontFamily,
                                    style = MaterialTheme.typography.labelMedium,
                                    fontWeight = FontWeight.Bold,
                                    color = MaterialTheme.colorScheme.primary,
                                    modifier = Modifier.padding(horizontal = 8.dp, vertical = 5.dp)
                                )
                            }
                        }

                        // Professional Sub-Row: Navamsa (D-9), Star Lord, Rasi Lord, Vargottama & Dignity
                        Row(
                            modifier = Modifier.fillMaxWidth(),
                            horizontalArrangement = Arrangement.SpaceBetween,
                            verticalAlignment = Alignment.CenterVertically
                        ) {
                            val isVargottama = graha.rasi == graha.navamsaRasi
                            Text(
                                text = "D-9: ${graha.navamsaRasi.symbol} ${graha.navamsaRasi.displayTitle(terminologyMode)}" +
                                    if (isVargottama) " (Vargottama)" else "",
                                style = MaterialTheme.typography.labelSmall,
                                fontWeight = if (isVargottama) FontWeight.Bold else FontWeight.Normal,
                                color = if (isVargottama) MaterialTheme.colorScheme.secondary else MaterialTheme.colorScheme.onSurfaceVariant
                            )

                            val rightMeta = buildString {
                                if (graha.nakshatraLord != "—" && graha.nakshatraLord.isNotBlank()) {
                                    append("Star Lord: ${graha.nakshatraLord}")
                                } else {
                                    append("Lord: ${graha.rasi.lord}")
                                }
                                if (graha.dignity.isNotBlank()) {
                                    append(" • ${graha.dignity}")
                                } else if (graha.isCombust) {
                                    append(" • Combust")
                                }
                            }
                            Text(
                                text = rightMeta,
                                style = MaterialTheme.typography.labelSmall,
                                color = MaterialTheme.colorScheme.primary.copy(alpha = 0.9f),
                                maxLines = 1,
                                overflow = TextOverflow.Ellipsis
                            )
                        }
                    }
                }
            }
        }
    }
}

/**
 * SCREEN 4: Horizontal Scrollable Vimshottari Dasha Timeline with the current period glowing
 * + 9 Antardasha (Bhukti) Sub-Period breakdown grid.
 */
@OptIn(ExperimentalLayoutApi::class)
@Composable
fun HorizontalDashaTimelineCard(
    dashas: List<DashaPeriod>,
    parsed: ParsedHoroscope? = null,
    modifier: Modifier = Modifier
) {
    val activeIdx = remember(dashas) {
        dashas.indexOfFirst { it.isCurrent }.takeIf { it >= 0 } ?: 0
    }
    var selectedIdx by rememberSaveable(dashas) { mutableIntStateOf(activeIdx) }
    var selectedBhuktiIdx by rememberSaveable(selectedIdx) { mutableIntStateOf(0) }
    var selectedPdIdx by rememberSaveable(selectedIdx, selectedBhuktiIdx) { mutableIntStateOf(0) }
    var showYoginiCycle by rememberSaveable { mutableStateOf(false) }

    val infiniteTransition = rememberInfiniteTransition(label = "dasha_glow")
    val glowPulse by infiniteTransition.animateFloat(
        initialValue = 0.65f,
        targetValue = 1.0f,
        animationSpec = infiniteRepeatable(
            animation = tween(durationMillis = 1800, easing = FastOutSlowInEasing),
            repeatMode = RepeatMode.Reverse
        ),
        label = "current_dasha_pulse"
    )

    Card(
        modifier = modifier
            .shadow(
                elevation = 14.dp,
                shape = RoundedCornerShape(22.dp),
                ambientColor = MaterialTheme.colorScheme.primary
            )
            .border(
                width = 1.dp,
                brush = Brush.linearGradient(
                    colors = listOf(
                        MaterialTheme.colorScheme.primary.copy(alpha = 0.78f),
                        MaterialTheme.colorScheme.secondary.copy(alpha = 0.42f),
                        MaterialTheme.colorScheme.primary.copy(alpha = 0.78f)
                    )
                ),
                shape = RoundedCornerShape(22.dp)
            )
            .testTag("horizontal_dasha_timeline"),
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
                Column(modifier = Modifier.weight(1f)) {
                    Text(
                        text = "Vimshottari (MD • AD • PD) & Yogini Dasha",
                        style = MaterialTheme.typography.titleLarge,
                        color = MaterialTheme.colorScheme.primary
                    )
                    Text(
                        text = "Tap any Mahadasha → Antardasha (Bhukti) → Pratyantardasha (Level-3 PD)",
                        style = MaterialTheme.typography.bodySmall,
                        color = MaterialTheme.colorScheme.onSurfaceVariant
                    )
                }
                if (parsed != null) {
                    Surface(
                        color = if (showYoginiCycle) MaterialTheme.colorScheme.primary else MaterialTheme.colorScheme.primary.copy(alpha = 0.18f),
                        shape = RoundedCornerShape(50),
                        modifier = Modifier
                            .border(1.dp, MaterialTheme.colorScheme.primary, RoundedCornerShape(50))
                            .clickable { showYoginiCycle = !showYoginiCycle }
                    ) {
                        Text(
                            text = if (showYoginiCycle) "Yogini (36-Yr)" else "120-Yr + Yogini",
                            style = MaterialTheme.typography.labelSmall,
                            fontWeight = FontWeight.Bold,
                            color = if (showYoginiCycle) MaterialTheme.colorScheme.onPrimary else MaterialTheme.colorScheme.primary,
                            modifier = Modifier.padding(horizontal = 10.dp, vertical = 4.dp)
                        )
                    }
                } else {
                    Surface(
                        color = MaterialTheme.colorScheme.primary.copy(alpha = 0.18f),
                        shape = RoundedCornerShape(50),
                        modifier = Modifier.border(
                            1.dp,
                            MaterialTheme.colorScheme.primary,
                            RoundedCornerShape(50)
                        )
                    ) {
                        Text(
                            text = "120-Yr Cycle",
                            style = MaterialTheme.typography.labelSmall,
                            fontWeight = FontWeight.Bold,
                            color = MaterialTheme.colorScheme.primary,
                            modifier = Modifier.padding(horizontal = 10.dp, vertical = 4.dp)
                        )
                    }
                }
            }

            LazyRow(
                horizontalArrangement = Arrangement.spacedBy(12.dp),
                contentPadding = PaddingValues(horizontal = 2.dp, vertical = 4.dp),
                modifier = Modifier.fillMaxWidth()
            ) {
                itemsIndexed(dashas) { index, dasha ->
                    val isCurrent = dasha.isCurrent
                    val isSelected = index == selectedIdx
                    val lordColor = navagrahaAccentColor(dasha.lord)
                    val symbol = navagrahaSymbolForLord(dasha.lord)

                    Surface(
                        color = when {
                            isCurrent -> MaterialTheme.colorScheme.primaryContainer.copy(alpha = 0.75f)
                            isSelected -> MaterialTheme.colorScheme.surface.copy(alpha = 0.95f)
                            else -> MaterialTheme.colorScheme.surface.copy(alpha = 0.72f)
                        },
                        shape = RoundedCornerShape(18.dp),
                        modifier = Modifier
                            .width(182.dp)
                            .shadow(
                                elevation = if (isCurrent) 14.dp else if (isSelected) 8.dp else 3.dp,
                                shape = RoundedCornerShape(18.dp),
                                ambientColor = if (isCurrent) MaterialTheme.colorScheme.primary else lordColor,
                                spotColor = if (isCurrent) MaterialTheme.colorScheme.primary else lordColor
                            )
                            .border(
                                width = if (isCurrent) 2.dp else if (isSelected) 1.5.dp else 1.dp,
                                brush = if (isCurrent) {
                                    Brush.linearGradient(
                                        colors = listOf(
                                            MaterialTheme.colorScheme.primary.copy(alpha = glowPulse),
                                            Color(0xFFFFF3B0).copy(alpha = glowPulse),
                                            MaterialTheme.colorScheme.primary.copy(alpha = glowPulse)
                                        )
                                    )
                                } else {
                                    Brush.linearGradient(
                                        colors = listOf(
                                            lordColor.copy(alpha = if (isSelected) 0.75f else 0.35f),
                                            MaterialTheme.colorScheme.outline.copy(alpha = 0.25f)
                                        )
                                    )
                                },
                                shape = RoundedCornerShape(18.dp)
                            )
                            .clickable { selectedIdx = index }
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
                                Box(
                                    modifier = Modifier
                                        .size(36.dp)
                                        .clip(CircleShape)
                                        .background(lordColor.copy(alpha = 0.22f))
                                        .border(1.dp, lordColor, CircleShape),
                                    contentAlignment = Alignment.Center
                                ) {
                                    Text(
                                        text = symbol,
                                        style = MaterialTheme.typography.titleMedium,
                                        fontWeight = FontWeight.Bold,
                                        color = lordColor
                                    )
                                }

                                if (isCurrent) {
                                    Surface(
                                        color = MaterialTheme.colorScheme.primary,
                                        shape = RoundedCornerShape(50)
                                    ) {
                                        Text(
                                            text = "✦ ACTIVE",
                                            style = MaterialTheme.typography.labelSmall,
                                            fontWeight = FontWeight.Bold,
                                            color = MaterialTheme.colorScheme.onPrimary,
                                            modifier = Modifier.padding(horizontal = 8.dp, vertical = 2.dp)
                                        )
                                    }
                                } else if (dasha.durationYears.isNotBlank()) {
                                    Text(
                                        text = dasha.durationYears,
                                        style = MaterialTheme.typography.labelSmall,
                                        color = MaterialTheme.colorScheme.onSurfaceVariant
                                    )
                                }
                            }

                            Text(
                                text = "${dasha.lord} Dasha",
                                style = MaterialTheme.typography.titleMedium,
                                fontWeight = FontWeight.Bold,
                                color = if (isCurrent) MaterialTheme.colorScheme.primary else MaterialTheme.colorScheme.onSurface
                            )

                            Text(
                                text = if (dasha.endDate.isNotBlank()) "${dasha.startDate} → ${dasha.endDate}" else dasha.startDate,
                                fontFamily = JetBrainsMonoFontFamily,
                                style = MaterialTheme.typography.labelSmall,
                                color = MaterialTheme.colorScheme.onSurfaceVariant,
                                maxLines = 1,
                                overflow = TextOverflow.Ellipsis
                            )

                            LinearProgressIndicator(
                                progress = { if (isCurrent) 0.64f else if (index < activeIdx) 1f else 0.15f },
                                modifier = Modifier
                                    .fillMaxWidth()
                                    .height(5.dp)
                                    .clip(RoundedCornerShape(50)),
                                color = if (isCurrent) MaterialTheme.colorScheme.primary else lordColor,
                                trackColor = MaterialTheme.colorScheme.outline.copy(alpha = 0.25f)
                            )
                        }
                    }
                }
            }

            // Selected Dasha Insight + 9 Antardasha (Bhukti) + 9 Pratyantardasha (PD) Sub-Periods Breakdown
            dashas.getOrNull(selectedIdx.coerceIn(0, (dashas.size - 1).coerceAtLeast(0)))?.let { selDasha ->
                val antardashas = remember(selDasha) {
                    com.example.data.model.VedicShastraEngine.computeAntardashas(selDasha)
                }
                val activeBhukti = antardashas.getOrNull(
                    selectedBhuktiIdx.coerceIn(0, (antardashas.size - 1).coerceAtLeast(0))
                )
                val pratyantardashas = remember(activeBhukti) {
                    if (activeBhukti != null) {
                        com.example.data.model.GlobalAstrologySuiteEngine.computePratyantardashas(activeBhukti)
                    } else emptyList()
                }

                Surface(
                    color = MaterialTheme.colorScheme.surface.copy(alpha = 0.85f),
                    shape = RoundedCornerShape(16.dp),
                    modifier = Modifier
                        .fillMaxWidth()
                        .border(
                            1.dp,
                            MaterialTheme.colorScheme.primary.copy(alpha = 0.38f),
                            RoundedCornerShape(16.dp)
                        )
                ) {
                    Column(
                        modifier = Modifier.padding(12.dp),
                        verticalArrangement = Arrangement.spacedBy(10.dp)
                    ) {
                        Row(
                            verticalAlignment = Alignment.CenterVertically,
                            horizontalArrangement = Arrangement.spacedBy(10.dp)
                        ) {
                            Icon(
                                imageVector = Icons.Default.AutoAwesome,
                                contentDescription = null,
                                tint = MaterialTheme.colorScheme.primary,
                                modifier = Modifier.size(20.dp)
                            )
                            Column(modifier = Modifier.weight(1f)) {
                                Text(
                                    text = "${selDasha.lord} Mahadasha (${selDasha.startDate} – ${selDasha.endDate})" +
                                        if (selDasha.isCurrent) " • Currently Active Period" else "",
                                    style = MaterialTheme.typography.titleSmall,
                                    fontWeight = FontWeight.Bold,
                                    color = MaterialTheme.colorScheme.primary
                                )
                                Text(
                                    text = dashaThemeDescription(selDasha.lord),
                                    style = MaterialTheme.typography.bodySmall,
                                    color = MaterialTheme.colorScheme.onSurface
                                )
                            }
                        }

                        HorizontalDivider(color = MaterialTheme.colorScheme.outline.copy(alpha = 0.25f))

                        Text(
                            text = "Level 2: Antardasha (Bhukti) in ${selDasha.lord} Mahadasha (Tap any Bhukti for Level-3 PD)",
                            style = MaterialTheme.typography.labelMedium,
                            fontWeight = FontWeight.Bold,
                            color = MaterialTheme.colorScheme.secondary
                        )

                        FlowRow(
                            modifier = Modifier.fillMaxWidth(),
                            maxItemsInEachRow = 3,
                            horizontalArrangement = Arrangement.spacedBy(8.dp),
                            verticalArrangement = Arrangement.spacedBy(8.dp)
                        ) {
                            antardashas.forEachIndexed { bIdx, bhukti ->
                                val bColor = navagrahaAccentColor(bhukti.bhuktiLord)
                                val isBhuktiSel = bIdx == selectedBhuktiIdx
                                Surface(
                                    modifier = Modifier
                                        .weight(1f)
                                        .border(
                                            width = if (isBhuktiSel || bhukti.isCurrent) 1.5.dp else 0.8.dp,
                                            color = when {
                                                isBhuktiSel -> MaterialTheme.colorScheme.secondary
                                                bhukti.isCurrent -> MaterialTheme.colorScheme.primary
                                                else -> bColor.copy(alpha = 0.35f)
                                            },
                                            shape = RoundedCornerShape(10.dp)
                                        )
                                        .clickable { selectedBhuktiIdx = bIdx },
                                    color = when {
                                        isBhuktiSel -> MaterialTheme.colorScheme.secondaryContainer.copy(alpha = 0.55f)
                                        bhukti.isCurrent -> MaterialTheme.colorScheme.primaryContainer.copy(alpha = 0.55f)
                                        else -> MaterialTheme.colorScheme.surfaceVariant.copy(alpha = 0.65f)
                                    },
                                    shape = RoundedCornerShape(10.dp)
                                ) {
                                    Column(
                                        modifier = Modifier.padding(horizontal = 8.dp, vertical = 6.dp),
                                        verticalArrangement = Arrangement.spacedBy(2.dp)
                                    ) {
                                        Row(
                                            modifier = Modifier.fillMaxWidth(),
                                            horizontalArrangement = Arrangement.SpaceBetween,
                                            verticalAlignment = Alignment.CenterVertically
                                        ) {
                                            Text(
                                                text = "${selDasha.lord.take(2)}-${bhukti.bhuktiLord.take(2)}",
                                                style = MaterialTheme.typography.labelSmall,
                                                fontWeight = FontWeight.Bold,
                                                color = if (bhukti.isCurrent) MaterialTheme.colorScheme.primary else bColor
                                            )
                                            Text(
                                                text = bhukti.durationMonths,
                                                fontFamily = JetBrainsMonoFontFamily,
                                                style = MaterialTheme.typography.labelSmall,
                                                color = MaterialTheme.colorScheme.onSurfaceVariant
                                            )
                                        }
                                        Text(
                                            text = if (bhukti.endDate.isNotBlank()) "→ ${bhukti.endDate}" else bhukti.startDate,
                                            fontFamily = JetBrainsMonoFontFamily,
                                            style = MaterialTheme.typography.labelSmall,
                                            color = MaterialTheme.colorScheme.onSurface,
                                            maxLines = 1,
                                            overflow = TextOverflow.Ellipsis
                                        )
                                    }
                                }
                            }
                        }

                        // Level 3: Pratyantardasha (PD) Sub-Periods + Level 4: Sookshma Dasha (SD)
                        if (activeBhukti != null && pratyantardashas.isNotEmpty()) {
                            val activePd = pratyantardashas.getOrNull(
                                selectedPdIdx.coerceIn(0, (pratyantardashas.size - 1).coerceAtLeast(0))
                            )
                            val sookshmaDashas = remember(activePd) {
                                if (activePd != null) {
                                    com.example.data.model.DeepGlobalShastraEngine.computeSookshmaDashas(activePd)
                                } else emptyList()
                            }

                            HorizontalDivider(color = MaterialTheme.colorScheme.outline.copy(alpha = 0.25f))
                            Text(
                                text = "Level 3: Pratyantardasha (PD) in ${activeBhukti.mahaLord}–${activeBhukti.bhuktiLord} (Tap for Level-4 Sookshma)",
                                style = MaterialTheme.typography.labelMedium,
                                fontWeight = FontWeight.Bold,
                                color = MaterialTheme.colorScheme.primary
                            )
                            FlowRow(
                                modifier = Modifier.fillMaxWidth(),
                                maxItemsInEachRow = 3,
                                horizontalArrangement = Arrangement.spacedBy(6.dp),
                                verticalArrangement = Arrangement.spacedBy(6.dp)
                            ) {
                                pratyantardashas.forEachIndexed { pdIdx, pd ->
                                    val isPdSel = pdIdx == selectedPdIdx
                                    Surface(
                                        modifier = Modifier
                                            .weight(1f)
                                            .border(
                                                width = if (isPdSel || pd.isCurrent) 1.2.dp else 0.6.dp,
                                                color = if (isPdSel) MaterialTheme.colorScheme.secondary else MaterialTheme.colorScheme.outline.copy(alpha = 0.25f),
                                                shape = RoundedCornerShape(8.dp)
                                            )
                                            .clickable { selectedPdIdx = pdIdx },
                                        color = when {
                                            isPdSel -> MaterialTheme.colorScheme.secondaryContainer.copy(alpha = 0.55f)
                                            pd.isCurrent -> MaterialTheme.colorScheme.primaryContainer.copy(alpha = 0.6f)
                                            else -> MaterialTheme.colorScheme.surface.copy(alpha = 0.8f)
                                        },
                                        shape = RoundedCornerShape(8.dp)
                                    ) {
                                        Column(
                                            modifier = Modifier.padding(horizontal = 6.dp, vertical = 4.dp)
                                        ) {
                                            Text(
                                                text = "${pd.mahaLord.take(2)}-${pd.bhuktiLord.take(2)}-${pd.pratyantarLord.take(2)} (${pd.durationDays})",
                                                style = MaterialTheme.typography.labelSmall,
                                                fontWeight = FontWeight.Bold,
                                                color = MaterialTheme.colorScheme.primary,
                                                maxLines = 1,
                                                overflow = TextOverflow.Ellipsis
                                            )
                                            Text(
                                                text = "→ ${pd.endDate}",
                                                fontFamily = JetBrainsMonoFontFamily,
                                                style = MaterialTheme.typography.labelSmall,
                                                color = MaterialTheme.colorScheme.onSurfaceVariant,
                                                maxLines = 1,
                                                overflow = TextOverflow.Ellipsis
                                            )
                                        }
                                    }
                                }
                            }

                            if (activePd != null && sookshmaDashas.isNotEmpty()) {
                                Text(
                                    text = "Level 4: Sookshma Dasha (SD) in ${activePd.mahaLord.take(2)}-${activePd.bhuktiLord.take(2)}-${activePd.pratyantarLord.take(2)}:",
                                    style = MaterialTheme.typography.labelSmall,
                                    fontWeight = FontWeight.Bold,
                                    color = MaterialTheme.colorScheme.secondary
                                )
                                FlowRow(
                                    modifier = Modifier.fillMaxWidth(),
                                    maxItemsInEachRow = 3,
                                    horizontalArrangement = Arrangement.spacedBy(6.dp),
                                    verticalArrangement = Arrangement.spacedBy(4.dp)
                                ) {
                                    sookshmaDashas.forEach { sd ->
                                        Surface(
                                            modifier = Modifier.weight(1f),
                                            color = MaterialTheme.colorScheme.surfaceVariant.copy(alpha = 0.55f),
                                            shape = RoundedCornerShape(6.dp)
                                        ) {
                                            Text(
                                                text = "${sd.sookshmaLord.take(2)} (${sd.durationHoursOrDays}) → ${sd.endDate.takeLast(5)}",
                                                fontFamily = JetBrainsMonoFontFamily,
                                                style = MaterialTheme.typography.labelSmall,
                                                color = MaterialTheme.colorScheme.onSurface,
                                                maxLines = 1,
                                                overflow = TextOverflow.Ellipsis,
                                                modifier = Modifier.padding(horizontal = 6.dp, vertical = 3.dp)
                                            )
                                        }
                                    }
                                }
                            }
                        }

                        // Optional 36-Year Yogini Dasha Cycle
                        if (parsed != null && showYoginiCycle) {
                            val yoginiList = remember(parsed) {
                                com.example.data.model.GlobalAstrologySuiteEngine.computeYoginiDashas(parsed)
                            }
                            HorizontalDivider(color = MaterialTheme.colorScheme.outline.copy(alpha = 0.25f))
                            Text(
                                text = "Classical 36-Year Yogini Dasha Cycle (from Janma Nakshatra)",
                                style = MaterialTheme.typography.labelMedium,
                                fontWeight = FontWeight.Bold,
                                color = MaterialTheme.colorScheme.secondary
                            )
                            FlowRow(
                                modifier = Modifier.fillMaxWidth(),
                                maxItemsInEachRow = 2,
                                horizontalArrangement = Arrangement.spacedBy(8.dp),
                                verticalArrangement = Arrangement.spacedBy(6.dp)
                            ) {
                                yoginiList.take(8).forEach { yogini ->
                                    Surface(
                                        modifier = Modifier.weight(1f),
                                        color = if (yogini.isCurrent) {
                                            MaterialTheme.colorScheme.primaryContainer.copy(alpha = 0.65f)
                                        } else {
                                            MaterialTheme.colorScheme.surfaceVariant.copy(alpha = 0.6f)
                                        },
                                        shape = RoundedCornerShape(8.dp)
                                    ) {
                                        Column(modifier = Modifier.padding(horizontal = 8.dp, vertical = 6.dp)) {
                                            Text(
                                                text = "${yogini.yoginiName} (${yogini.planetaryLord} • ${yogini.durationYears}y)",
                                                style = MaterialTheme.typography.labelSmall,
                                                fontWeight = FontWeight.Bold,
                                                color = if (yogini.isCurrent) MaterialTheme.colorScheme.primary else MaterialTheme.colorScheme.onSurface
                                            )
                                            Text(
                                                text = "${yogini.startDate} → ${yogini.endDate}",
                                                fontFamily = JetBrainsMonoFontFamily,
                                                style = MaterialTheme.typography.labelSmall,
                                                color = MaterialTheme.colorScheme.onSurfaceVariant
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
    }
}

private fun dashaThemeDescription(lord: String): String {
    return when (lord.trim().lowercase()) {
        "sun", "surya" -> "Elevates leadership, authority, soul purpose (Atmakaraka), and career recognition."
        "moon", "chandra" -> "Heightens emotional intuition, public connection, travel, and domestic peace."
        "mars", "mangala" -> "Energizes courage, property acquisition, technical mastery, and decisive action."
        "mercury", "budha" -> "Expands intellect, business acumen, communication, and analytical clarity."
        "jupiter", "guru" -> "Brings dharmic wisdom, wealth expansion, mentorship, and auspicious spiritual grace."
        "venus", "shukra" -> "Enhances love, artistic refinement, material prosperity, and harmonious relationships."
        "saturn", "shani" -> "Rewards disciplined perseverance, long-term foundations, karma yoga, and endurance."
        "rahu" -> "Catalyzes ambitious breakthroughs, global opportunities, innovation, and rapid growth."
        "ketu" -> "Deepens spiritual liberation (Moksha), intuitive insight, detachment, and occult mastery."
        else -> "Unfolds karmic planetary maturation across the natal Bhavas and Nakshatra lordship."
    }
}

/**
 * SCREEN 5: Predictions Section with Tabs for Career, Love, Health, Finance,
 * each with an icon, short insight, planetary yoga badges, and an animated Score Ring.
 */
private enum class PredictionCategory(
    val id: String,
    val title: String,
    val sanskritSubtitle: String,
    val icon: ImageVector,
    val accentColor: Color
) {
    CAREER(
        id = "career",
        title = "Career",
        sanskritSubtitle = "Karma & 10th Bhava",
        icon = Icons.Default.Work,
        accentColor = Color(0xFFD4AF37)
    ),
    LOVE(
        id = "love",
        title = "Love",
        sanskritSubtitle = "Kalatra & 7th Bhava",
        icon = Icons.Default.Favorite,
        accentColor = Color(0xFFF472B6)
    ),
    HEALTH(
        id = "health",
        title = "Health",
        sanskritSubtitle = "Arogya & Lagna",
        icon = Icons.Default.HealthAndSafety,
        accentColor = Color(0xFF2DD4BF)
    ),
    FINANCE(
        id = "finance",
        title = "Finance",
        sanskritSubtitle = "Dhana & 2nd/11th Bhava",
        icon = Icons.Default.AccountBalanceWallet,
        accentColor = Color(0xFFF59E0B)
    )
}

private data class PredictionDetail(
    val score: Int,
    val headline: String,
    val insight: String,
    val keyFactors: List<String>,
    val auspiciousWindow: String
)

@OptIn(ExperimentalLayoutApi::class)
@Composable
fun VedicPredictionsSectionCard(
    parsed: ParsedHoroscope,
    modifier: Modifier = Modifier
) {
    var selectedTab by rememberSaveable { mutableIntStateOf(0) }
    val categories = PredictionCategory.entries
    val activeCategory = categories[selectedTab.coerceIn(0, categories.lastIndex)]

    val predictionMap = remember(parsed) {
        buildPredictionsForHoroscope(parsed)
    }
    val detail = predictionMap[activeCategory] ?: PredictionDetail(
        score = 88,
        headline = "Strong Dharmic Alignment",
        insight = "Benefic planetary aspects fortify this domain with steady growth and clarity.",
        keyFactors = listOf("Lagna: ${parsed.lagnaRasi.sanskritName}", "Nakshatra: ${parsed.panchanga.nakshatra}"),
        auspiciousWindow = "Jupiter-Venus Transit Window"
    )

    Card(
        modifier = modifier
            .shadow(
                elevation = 14.dp,
                shape = RoundedCornerShape(22.dp),
                ambientColor = MaterialTheme.colorScheme.primary
            )
            .border(
                width = 1.dp,
                brush = Brush.linearGradient(
                    colors = listOf(
                        MaterialTheme.colorScheme.primary.copy(alpha = 0.78f),
                        activeCategory.accentColor.copy(alpha = 0.55f),
                        MaterialTheme.colorScheme.primary.copy(alpha = 0.78f)
                    )
                ),
                shape = RoundedCornerShape(22.dp)
            )
            .testTag("predictions_section_card"),
        shape = RoundedCornerShape(22.dp),
        colors = CardDefaults.cardColors(
            containerColor = MaterialTheme.colorScheme.surfaceVariant.copy(alpha = 0.90f)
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
                horizontalArrangement = Arrangement.SpaceBetween,
                verticalAlignment = Alignment.CenterVertically
            ) {
                Column {
                    Text(
                        text = "Vedic Life Predictions",
                        style = MaterialTheme.typography.titleLarge,
                        color = MaterialTheme.colorScheme.primary
                    )
                    Text(
                        text = "Bhava & Graha strength scores for ${parsed.request.place}",
                        style = MaterialTheme.typography.bodySmall,
                        color = MaterialTheme.colorScheme.onSurfaceVariant
                    )
                }
            }

            // 4 Interactive Tabs: Career, Love, Health, Finance
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.spacedBy(8.dp)
            ) {
                categories.forEachIndexed { idx, cat ->
                    val isSelected = idx == selectedTab
                    Surface(
                        color = if (isSelected) {
                            MaterialTheme.colorScheme.primary
                        } else {
                            MaterialTheme.colorScheme.surface.copy(alpha = 0.80f)
                        },
                        shape = RoundedCornerShape(14.dp),
                        modifier = Modifier
                            .weight(1f)
                            .border(
                                width = 1.dp,
                                color = if (isSelected) MaterialTheme.colorScheme.primary
                                else MaterialTheme.colorScheme.outline.copy(alpha = 0.4f),
                                shape = RoundedCornerShape(14.dp)
                            )
                            .clickable { selectedTab = idx }
                            .testTag("prediction_tab_${cat.id}")
                    ) {
                        Column(
                            modifier = Modifier.padding(vertical = 10.dp, horizontal = 4.dp),
                            horizontalAlignment = Alignment.CenterHorizontally,
                            verticalArrangement = Arrangement.spacedBy(4.dp)
                        ) {
                            Icon(
                                imageVector = cat.icon,
                                contentDescription = cat.title,
                                tint = if (isSelected) MaterialTheme.colorScheme.onPrimary else cat.accentColor,
                                modifier = Modifier.size(18.dp)
                            )
                            Text(
                                text = cat.title,
                                style = MaterialTheme.typography.labelMedium,
                                fontWeight = FontWeight.Bold,
                                color = if (isSelected) MaterialTheme.colorScheme.onPrimary else MaterialTheme.colorScheme.onSurface,
                                maxLines = 1
                            )
                        }
                    }
                }
            }

            // Animated Content for Selected Prediction Tab with Score Ring
            AnimatedContent(
                targetState = Pair(activeCategory, detail),
                label = "prediction_tab_transition"
            ) { (cat, info) ->
                Surface(
                    color = MaterialTheme.colorScheme.surface.copy(alpha = 0.85f),
                    shape = RoundedCornerShape(18.dp),
                    modifier = Modifier
                        .fillMaxWidth()
                        .border(
                            1.dp,
                            cat.accentColor.copy(alpha = 0.45f),
                            RoundedCornerShape(18.dp)
                        )
                ) {
                    Column(
                        modifier = Modifier.padding(16.dp),
                        verticalArrangement = Arrangement.spacedBy(12.dp)
                    ) {
                        Row(
                            modifier = Modifier.fillMaxWidth(),
                            verticalAlignment = Alignment.CenterVertically,
                            horizontalArrangement = Arrangement.spacedBy(16.dp)
                        ) {
                            // Animated Circular Score Ring
                            AnimatedScoreRing(
                                score = info.score,
                                accentColor = cat.accentColor,
                                modifier = Modifier.size(92.dp)
                            )

                            Column(
                                modifier = Modifier.weight(1f),
                                verticalArrangement = Arrangement.spacedBy(6.dp)
                            ) {
                                Row(
                                    verticalAlignment = Alignment.CenterVertically,
                                    horizontalArrangement = Arrangement.spacedBy(6.dp)
                                ) {
                                    Icon(
                                        imageVector = cat.icon,
                                        contentDescription = null,
                                        tint = cat.accentColor,
                                        modifier = Modifier.size(18.dp)
                                    )
                                    Text(
                                        text = "${cat.title} • ${cat.sanskritSubtitle}",
                                        style = MaterialTheme.typography.labelMedium,
                                        fontWeight = FontWeight.Bold,
                                        color = cat.accentColor
                                    )
                                }

                                Text(
                                    text = info.headline,
                                    style = MaterialTheme.typography.titleMedium,
                                    fontWeight = FontWeight.Bold,
                                    color = MaterialTheme.colorScheme.onSurface
                                )

                                Text(
                                    text = info.insight,
                                    style = MaterialTheme.typography.bodyMedium,
                                    color = MaterialTheme.colorScheme.onSurfaceVariant
                                )
                            }
                        }

                        HorizontalDivider(color = MaterialTheme.colorScheme.outline.copy(alpha = 0.28f))

                        FlowRow(
                            horizontalArrangement = Arrangement.spacedBy(8.dp),
                            verticalArrangement = Arrangement.spacedBy(6.dp)
                        ) {
                            info.keyFactors.forEach { factor ->
                                Surface(
                                    color = cat.accentColor.copy(alpha = 0.14f),
                                    shape = RoundedCornerShape(50),
                                    modifier = Modifier.border(
                                        1.dp,
                                        cat.accentColor.copy(alpha = 0.4f),
                                        RoundedCornerShape(50)
                                    )
                                ) {
                                    Text(
                                        text = "✦ $factor",
                                        style = MaterialTheme.typography.labelSmall,
                                        color = MaterialTheme.colorScheme.onSurface,
                                        modifier = Modifier.padding(horizontal = 10.dp, vertical = 4.dp)
                                    )
                                }
                            }
                            Surface(
                                color = MaterialTheme.colorScheme.primary.copy(alpha = 0.16f),
                                shape = RoundedCornerShape(50)
                            ) {
                                Text(
                                    text = "Peak Window: ${info.auspiciousWindow}",
                                    style = MaterialTheme.typography.labelSmall,
                                    fontWeight = FontWeight.SemiBold,
                                    color = MaterialTheme.colorScheme.primary,
                                    modifier = Modifier.padding(horizontal = 10.dp, vertical = 4.dp)
                                )
                            }
                        }
                    }
                }
            }
        }
    }
}

@Composable
private fun AnimatedScoreRing(
    score: Int,
    accentColor: Color,
    modifier: Modifier = Modifier
) {
    val goldColor = MaterialTheme.colorScheme.primary
    val animatedProgress by animateFloatAsState(
        targetValue = (score.coerceIn(0, 100) / 100f),
        animationSpec = tween(durationMillis = 900, easing = FastOutSlowInEasing),
        label = "score_ring_progress"
    )

    Box(
        modifier = modifier,
        contentAlignment = Alignment.Center
    ) {
        Canvas(modifier = Modifier.fillMaxSize()) {
            val strokeW = size.width * 0.11f
            val diameter = min(size.width, size.height) - strokeW
            val topLeft = Offset((size.width - diameter) / 2f, (size.height - diameter) / 2f)

            // Subtle outer glow
            drawCircle(
                brush = Brush.radialGradient(
                    colors = listOf(
                        accentColor.copy(alpha = 0.22f),
                        Color.Transparent
                    )
                ),
                radius = size.width * 0.48f
            )

            // Background track ring
            drawArc(
                color = accentColor.copy(alpha = 0.18f),
                startAngle = 0f,
                sweepAngle = 360f,
                useCenter = false,
                topLeft = topLeft,
                size = Size(diameter, diameter),
                style = Stroke(width = strokeW, cap = StrokeCap.Round)
            )

            // Foreground progress arc
            drawArc(
                brush = Brush.sweepGradient(
                    colors = listOf(
                        goldColor,
                        accentColor,
                        goldColor
                    )
                ),
                startAngle = -90f,
                sweepAngle = 360f * animatedProgress,
                useCenter = false,
                topLeft = topLeft,
                size = Size(diameter, diameter),
                style = Stroke(width = strokeW, cap = StrokeCap.Round)
            )
        }

        Column(horizontalAlignment = Alignment.CenterHorizontally) {
            Text(
                text = "$score%",
                style = MaterialTheme.typography.titleLarge,
                fontWeight = FontWeight.Bold,
                color = MaterialTheme.colorScheme.primary
            )
            Text(
                text = "SHADBALA",
                style = MaterialTheme.typography.labelSmall,
                color = MaterialTheme.colorScheme.onSurfaceVariant
            )
        }
    }
}

private fun buildPredictionsForHoroscope(parsed: ParsedHoroscope): Map<PredictionCategory, PredictionDetail> {
    val lagna = parsed.lagnaRasi
    val tenthRasi = RasiInfo.fromNumber(((lagna.number - 1 + 9).mod(12)) + 1)
    val seventhRasi = RasiInfo.fromNumber(((lagna.number - 1 + 6).mod(12)) + 1)
    val sixthRasi = RasiInfo.fromNumber(((lagna.number - 1 + 5).mod(12)) + 1)
    val secondRasi = RasiInfo.fromNumber(((lagna.number - 1 + 1).mod(12)) + 1)
    val eleventhRasi = RasiInfo.fromNumber(((lagna.number - 1 + 10).mod(12)) + 1)

    val sun = parsed.grahas.firstOrNull { it.id == "sun" }
    val venus = parsed.grahas.firstOrNull { it.id == "venus" }
    val jupiter = parsed.grahas.firstOrNull { it.id == "jupiter" }
    val moon = parsed.grahas.firstOrNull { it.id == "moon" }
    val currentDasha = parsed.dashas.firstOrNull { it.isCurrent }?.lord ?: "Jupiter"

    return mapOf(
        PredictionCategory.CAREER to PredictionDetail(
            score = 91,
            headline = "Rajayoga Authority in ${tenthRasi.sanskritName} (10th House)",
            insight = "With ${tenthRasi.lord} governing your 10th Karma Bhava and Sun positioned in ${sun?.rasi?.sanskritName ?: lagna.sanskritName} (House ${sun?.house ?: 1}), executive leadership, strategic innovation, and high-visibility recognition are strongly favored.",
            keyFactors = listOf(
                "10th Lord: ${tenthRasi.lord}",
                "Sun in ${sun?.rasi?.shortCode ?: "Sg"} (H${sun?.house ?: 1})",
                "Active Dasha: $currentDasha"
            ),
            auspiciousWindow = "Q2 – Q4 Solar-Jupiter Transit"
        ),
        PredictionCategory.LOVE to PredictionDetail(
            score = 86,
            headline = "Harmonious Kalatra Yoga in ${seventhRasi.sanskritName}",
            insight = "Your 7th House of partnership is ruled by ${seventhRasi.lord}, complemented by Venus in ${venus?.rasi?.sanskritName ?: "Makara"} and Navamsa (D-9) Lagna in ${parsed.navamsaLagnaRasi.sanskritName}. Deep emotional devotion, mutual respect, and lasting soul bond flourish.",
            keyFactors = listOf(
                "7th Lord: ${seventhRasi.lord}",
                "Venus in ${venus?.rasi?.shortCode ?: "Cp"}",
                "D-9 Lagna: ${parsed.navamsaLagnaRasi.sanskritName}"
            ),
            auspiciousWindow = "Shukra-Chandra Harmony"
        ),
        PredictionCategory.HEALTH to PredictionDetail(
            score = 84,
            headline = "Vital Prana & Sattvic Resilience (${lagna.sanskritName} Lagna)",
            insight = "Ascendant Lord ${lagna.lord} and Moon in ${moon?.nakshatra ?: parsed.panchanga.nakshatra} bestow strong constitutional recovery and mental poise. Balancing ${lagna.element} element energy through pranayama and morning sunlight keeps vitality high.",
            keyFactors = listOf(
                "Lagna Lord: ${lagna.lord}",
                "6th House: ${sixthRasi.sanskritName}",
                "Element: ${lagna.element}"
            ),
            auspiciousWindow = "Uttarayan Prana Cycle"
        ),
        PredictionCategory.FINANCE to PredictionDetail(
            score = 93,
            headline = "Dhana & Labha Abundance (${secondRasi.sanskritName} / ${eleventhRasi.sanskritName})",
            insight = "The interplay between 2nd Treasury Lord ${secondRasi.lord}, 11th Gains Lord ${eleventhRasi.lord}, and Jupiter in ${jupiter?.rasi?.sanskritName ?: "Mithuna"} activates strong wealth accumulation, asset appreciation, and long-term financial security.",
            keyFactors = listOf(
                "2nd Lord: ${secondRasi.lord}",
                "11th Lord: ${eleventhRasi.lord}",
                "Guru in ${jupiter?.rasi?.shortCode ?: "Ge"}"
            ),
            auspiciousWindow = "Guru-Pushya Nakshatra Yoga"
        )
    )
}

/**
 * SCREEN 6: Remedies Section — Gemstone, Mantra, and Fasting cards with elegant custom illustrations.
 */
@Composable
fun VedicRemediesSectionCard(
    parsed: ParsedHoroscope,
    modifier: Modifier = Modifier
) {
    var japaCount by rememberSaveable { mutableIntStateOf(27) }
    val lagna = parsed.lagnaRasi

    val gemstoneInfo = remember(lagna) {
        when (lagna.lord.lowercase()) {
            "jupiter" -> Triple("Yellow Sapphire (Pukhraj)", "5.25 Ratti • Set in 22K Gold on Right Index Finger", "Thursday morning during Shukla Paksha (Hora of Guru)")
            "sun" -> Triple("Natural Burmese Ruby (Manikya)", "4.50 Ratti • Set in Gold on Right Ring Finger", "Sunday sunrise during Shukla Paksha (Hora of Surya)")
            "moon" -> Triple("South Sea Natural Pearl (Moti)", "5.50 Ratti • Set in Silver on Right Little Finger", "Monday evening during waxing Moon (Hora of Chandra)")
            "mars" -> Triple("Red Mediterranean Coral (Moonga)", "6.25 Ratti • Set in Gold/Copper on Ring Finger", "Tuesday morning 1 hour after sunrise (Hora of Mangala)")
            "mercury" -> Triple("Zambian Emerald (Panna)", "4.75 Ratti • Set in Gold on Little Finger", "Wednesday morning during Shukla Paksha (Hora of Budha)")
            "venus" -> Triple("White Sapphire / Diamond (Heera)", "3.50 Ratti • Set in Platinum/Silver on Middle Finger", "Friday sunrise during Shukla Paksha (Hora of Shukra)")
            else -> Triple("Blue Ceylon Sapphire (Neelam) / Amethyst", "5.00 Ratti • Set in Panchdhatu on Middle Finger", "Saturday evening during Shukla Paksha (Hora of Shani)")
        }
    }

    val mantraInfo = remember(lagna) {
        when (lagna.lord.lowercase()) {
            "sun" -> Triple("ॐ ह्रां ह्रीं ह्रौं सः सूर्याय नमः", "“Om Hram Hreem Hroum Sah Suryaya Namah”", "Sunday sunrise Surya Arghya")
            "moon" -> Triple("ॐ श्रां श्रीं श्रौं सः चन्द्राय नमः", "“Om Shram Shreem Shroum Sah Chandraya Namah”", "Monday dusk Chandra Darshana")
            "mars" -> Triple("ॐ क्रां क्रीं क्रौं सः भौमाय नमः", "“Om Kram Kreem Kroum Sah Bhaumaya Namah”", "Tuesday morning facing East")
            "mercury" -> Triple("ॐ ब्रां ब्रीं ब्रौं सः बुधाय नमः", "“Om Bram Breem Broum Sah Budhaya Namah”", "Wednesday morning Pranaayama & Japa")
            "jupiter" -> Triple("ॐ ग्रां ग्रीं ग्रौं सः गुरवे नमः", "“Om Gram Greem Groum Sah Gurave Namah”", "Thursday Brahma Muhurta facing East")
            "venus" -> Triple("ॐ द्रां द्रीं द्रौं सः शुक्राय नमः", "“Om Dram Dreem Droum Sah Shukraya Namah”", "Friday dawn facing East")
            else -> Triple("ॐ प्रां प्रीं प्रौं सः शनैश्चराय नमः", "“Om Pram Preem Proum Sah Shanaischaraya Namah”", "Saturday dusk sesame oil lamp")
        }
    }

    val vrataInfo = remember(lagna) {
        when (lagna.lord.lowercase()) {
            "sun" -> Triple("Ravivar Aditya Hridaya Vrata", "Observe salt-free sattvic diet on Sundays; recite Aditya Hridaya Stotra at dawn.", "Dana: Offer wheat, jaggery, or copper to temples & elders.")
            "moon" -> Triple("Somavar & Purnima Vrata", "Keep calm milk-and-fruit fast on Mondays; meditate under the waxing Moon.", "Dana: Offer rice, white sandalwood, or milk to needy families.")
            "mars" -> Triple("Mangalvar Hanuman Chalisa Vrata", "Fast lightly on Tuesdays; recite Hanuman Chalisa or Subramanya Stotra.", "Dana: Offer red lentils (masoor dal) & jaggery on Tuesdays.")
            "mercury" -> Triple("Budhavar Vishnu Sahasranama Vrata", "Fast till midday on Wednesdays; recite Vishnu Sahasranama for clarity.", "Dana: Offer green moong dal, books, or support students.")
            "jupiter" -> Triple("Guruvar & Shukla Ekadashi Vrata", "Observe a sattvic fruit & milk fast on Thursdays; light a ghee Deepam at dusk.", "Dana: Offer turmeric, saffron, or yellow lentils to scholars & temples.")
            "venus" -> Triple("Shukravar Sri Suktam Vrata", "Maintain purity & gratitude fast on Fridays; chant Sri Suktam at twilight.", "Dana: Offer white rice, curd, or clean white garments.")
            else -> Triple("Shanivar Tailabhisheka & Seva Vrata", "Observe simple evening meal on Saturdays; serve elders & differently-abled.", "Dana: Offer black sesame, mustard oil, or iron lamps on Saturdays.")
        }
    }

    Card(
        modifier = modifier
            .shadow(
                elevation = 14.dp,
                shape = RoundedCornerShape(22.dp),
                ambientColor = MaterialTheme.colorScheme.primary
            )
            .border(
                width = 1.dp,
                brush = Brush.linearGradient(
                    colors = listOf(
                        MaterialTheme.colorScheme.primary.copy(alpha = 0.78f),
                        MaterialTheme.colorScheme.tertiary.copy(alpha = 0.45f),
                        MaterialTheme.colorScheme.primary.copy(alpha = 0.78f)
                    )
                ),
                shape = RoundedCornerShape(22.dp)
            )
            .testTag("remedies_section_card"),
        shape = RoundedCornerShape(22.dp),
        colors = CardDefaults.cardColors(
            containerColor = MaterialTheme.colorScheme.surfaceVariant.copy(alpha = 0.90f)
        )
    ) {
        Column(
            modifier = Modifier
                .fillMaxWidth()
                .padding(16.dp),
            verticalArrangement = Arrangement.spacedBy(14.dp)
        ) {
            Column {
                Text(
                    text = "Sacred Vedic Remedies (Upayas)",
                    style = MaterialTheme.typography.titleLarge,
                    color = MaterialTheme.colorScheme.primary
                )
                Text(
                    text = "Ratna (Gemstone), Beej Mantra Japa & Vrata (Fasting) tailored to ${lagna.sanskritName} Lagna (Lord ${lagna.lord})",
                    style = MaterialTheme.typography.bodySmall,
                    color = MaterialTheme.colorScheme.onSurfaceVariant
                )
            }

            // 1. Gemstone (Ratna) Card with Faceted 3D Gem Illustration
            Surface(
                color = MaterialTheme.colorScheme.surface.copy(alpha = 0.85f),
                shape = RoundedCornerShape(18.dp),
                modifier = Modifier
                    .fillMaxWidth()
                    .border(
                        1.dp,
                        MaterialTheme.colorScheme.primary.copy(alpha = 0.50f),
                        RoundedCornerShape(18.dp)
                    )
            ) {
                Row(
                    modifier = Modifier.padding(14.dp),
                    verticalAlignment = Alignment.CenterVertically,
                    horizontalArrangement = Arrangement.spacedBy(14.dp)
                ) {
                    GemstoneSacredIllustration(
                        modifier = Modifier.size(74.dp)
                    )
                    Column(
                        modifier = Modifier.weight(1f),
                        verticalArrangement = Arrangement.spacedBy(4.dp)
                    ) {
                        Text(
                            text = "RATNA SHASTRA • LIFE GEMSTONE",
                            style = MaterialTheme.typography.labelSmall,
                            fontWeight = FontWeight.Bold,
                            color = MaterialTheme.colorScheme.primary
                        )
                        Text(
                            text = gemstoneInfo.first,
                            style = MaterialTheme.typography.titleMedium,
                            fontWeight = FontWeight.Bold,
                            color = MaterialTheme.colorScheme.onSurface
                        )
                        Text(
                            text = gemstoneInfo.second,
                            style = MaterialTheme.typography.bodySmall,
                            color = MaterialTheme.colorScheme.secondary
                        )
                        Text(
                            text = "Vidhi: Energize in raw milk & Gangajal on ${gemstoneInfo.third}.",
                            style = MaterialTheme.typography.bodySmall,
                            color = MaterialTheme.colorScheme.onSurfaceVariant
                        )
                    }
                }
            }

            // 2. Mantra Card with Sacred Sri Yantra / Sound Mandala Illustration & Interactive 108 Japa Counter
            Surface(
                color = MaterialTheme.colorScheme.surface.copy(alpha = 0.85f),
                shape = RoundedCornerShape(18.dp),
                modifier = Modifier
                    .fillMaxWidth()
                    .border(
                        1.dp,
                        MaterialTheme.colorScheme.secondary.copy(alpha = 0.50f),
                        RoundedCornerShape(18.dp)
                    )
            ) {
                Column(
                    modifier = Modifier.padding(14.dp),
                    verticalArrangement = Arrangement.spacedBy(10.dp)
                ) {
                    Row(
                        verticalAlignment = Alignment.CenterVertically,
                        horizontalArrangement = Arrangement.spacedBy(14.dp)
                    ) {
                        MantraYantraIllustration(
                            modifier = Modifier.size(74.dp)
                        )
                        Column(
                            modifier = Modifier.weight(1f),
                            verticalArrangement = Arrangement.spacedBy(4.dp)
                        ) {
                            Row(
                                verticalAlignment = Alignment.CenterVertically,
                                horizontalArrangement = Arrangement.spacedBy(6.dp)
                            ) {
                                Icon(
                                    imageVector = Icons.Default.SelfImprovement,
                                    contentDescription = null,
                                    tint = MaterialTheme.colorScheme.secondary,
                                    modifier = Modifier.size(16.dp)
                                )
                                Text(
                                    text = "VEDIC BEEJ MANTRA • 108 MALA JAPA",
                                    style = MaterialTheme.typography.labelSmall,
                                    fontWeight = FontWeight.Bold,
                                    color = MaterialTheme.colorScheme.secondary
                                )
                            }
                            Text(
                                text = mantraInfo.first,
                                style = MaterialTheme.typography.titleMedium,
                                fontWeight = FontWeight.Bold,
                                color = MaterialTheme.colorScheme.primary
                            )
                            Text(
                                text = mantraInfo.second,
                                style = MaterialTheme.typography.bodySmall,
                                fontWeight = FontWeight.SemiBold,
                                color = MaterialTheme.colorScheme.onSurface
                            )
                            Text(
                                text = "Chant 108 repetitions during ${mantraInfo.third} to amplify Lagna Lord ${lagna.lord} & ${parsed.panchanga.nakshatra} grace.",
                                style = MaterialTheme.typography.bodySmall,
                                color = MaterialTheme.colorScheme.onSurfaceVariant
                            )
                        }
                    }

                    Row(
                        modifier = Modifier.fillMaxWidth(),
                        horizontalArrangement = Arrangement.SpaceBetween,
                        verticalAlignment = Alignment.CenterVertically
                    ) {
                        Column(modifier = Modifier.weight(1f)) {
                            Text(
                                text = "Sacred Mala Progress: $japaCount / 108 Beads",
                                style = MaterialTheme.typography.labelSmall,
                                color = MaterialTheme.colorScheme.primary
                            )
                            Spacer(modifier = Modifier.height(4.dp))
                            LinearProgressIndicator(
                                progress = { (japaCount.coerceAtMost(108) / 108f) },
                                modifier = Modifier
                                    .fillMaxWidth()
                                    .height(6.dp)
                                    .clip(RoundedCornerShape(50)),
                                color = MaterialTheme.colorScheme.primary,
                                trackColor = MaterialTheme.colorScheme.outline.copy(alpha = 0.25f)
                            )
                        }
                        Spacer(modifier = Modifier.width(12.dp))
                        Button(
                            onClick = { japaCount = if (japaCount >= 108) 1 else japaCount + 1 },
                            colors = ButtonDefaults.buttonColors(
                                containerColor = MaterialTheme.colorScheme.primary,
                                contentColor = MaterialTheme.colorScheme.onPrimary
                            ),
                            shape = RoundedCornerShape(50),
                            contentPadding = PaddingValues(horizontal = 14.dp, vertical = 6.dp),
                            modifier = Modifier.testTag("chant_mantra_button")
                        ) {
                            Text(
                                text = if (japaCount >= 108) "Reset 108" else "✦ Chant +1",
                                style = MaterialTheme.typography.labelMedium,
                                fontWeight = FontWeight.Bold
                            )
                        }
                    }
                }
            }

            // 3. Fasting (Vrata & Dana) Card with Sacred Crescent Moon & Lotus Lamp Illustration
            Surface(
                color = MaterialTheme.colorScheme.surface.copy(alpha = 0.85f),
                shape = RoundedCornerShape(18.dp),
                modifier = Modifier
                    .fillMaxWidth()
                    .border(
                        1.dp,
                        MaterialTheme.colorScheme.tertiary.copy(alpha = 0.50f),
                        RoundedCornerShape(18.dp)
                    )
            ) {
                Row(
                    modifier = Modifier.padding(14.dp),
                    verticalAlignment = Alignment.CenterVertically,
                    horizontalArrangement = Arrangement.spacedBy(14.dp)
                ) {
                    FastingLampIllustration(
                        modifier = Modifier.size(74.dp)
                    )
                    Column(
                        modifier = Modifier.weight(1f),
                        verticalArrangement = Arrangement.spacedBy(4.dp)
                    ) {
                        Row(
                            verticalAlignment = Alignment.CenterVertically,
                            horizontalArrangement = Arrangement.spacedBy(6.dp)
                        ) {
                            Icon(
                                imageVector = Icons.Default.NightsStay,
                                contentDescription = null,
                                tint = MaterialTheme.colorScheme.tertiary,
                                modifier = Modifier.size(16.dp)
                            )
                            Text(
                                text = "VRATA & DANA • SACRED FASTING",
                                style = MaterialTheme.typography.labelSmall,
                                fontWeight = FontWeight.Bold,
                                color = MaterialTheme.colorScheme.tertiary
                            )
                        }
                        Text(
                            text = vrataInfo.first,
                            style = MaterialTheme.typography.titleMedium,
                            fontWeight = FontWeight.Bold,
                            color = MaterialTheme.colorScheme.onSurface
                        )
                        Text(
                            text = vrataInfo.second,
                            style = MaterialTheme.typography.bodySmall,
                            color = MaterialTheme.colorScheme.onSurfaceVariant
                        )
                        Text(
                            text = vrataInfo.third,
                            style = MaterialTheme.typography.bodySmall,
                            color = MaterialTheme.colorScheme.primary
                        )
                    }
                }
            }
        }
    }
}

@Composable
private fun GemstoneSacredIllustration(modifier: Modifier = Modifier) {
    val gold = MaterialTheme.colorScheme.primary
    val teal = MaterialTheme.colorScheme.secondary
    Canvas(modifier = modifier) {
        val w = size.width
        val h = size.height
        val cx = w / 2f
        val cy = h / 2f

        // Radiant aura behind gem
        drawCircle(
            brush = Brush.radialGradient(
                colors = listOf(
                    gold.copy(alpha = 0.38f),
                    teal.copy(alpha = 0.14f),
                    Color.Transparent
                )
            ),
            radius = w * 0.48f,
            center = Offset(cx, cy)
        )

        // Outer sacred octagonal bezel
        drawCircle(
            color = gold.copy(alpha = 0.75f),
            radius = w * 0.42f,
            center = Offset(cx, cy),
            style = Stroke(width = 2f)
        )

        // Faceted Octagonal Gemstone Path
        val gemPath = Path().apply {
            moveTo(cx, cy - h * 0.32f)
            lineTo(cx + w * 0.26f, cy - h * 0.14f)
            lineTo(cx + w * 0.26f, cy + h * 0.14f)
            lineTo(cx, cy + h * 0.32f)
            lineTo(cx - w * 0.26f, cy + h * 0.14f)
            lineTo(cx - w * 0.26f, cy - h * 0.14f)
            close()
        }
        drawPath(
            path = gemPath,
            brush = Brush.linearGradient(
                colors = listOf(
                    Color(0xFFFFF6B7),
                    gold,
                    Color(0xFFB3861B)
                )
            )
        )
        drawPath(
            path = gemPath,
            color = Color.White.copy(alpha = 0.85f),
            style = Stroke(width = 2f)
        )

        // Inner crown facet lines
        val innerFacet = Path().apply {
            moveTo(cx, cy - h * 0.18f)
            lineTo(cx + w * 0.14f, cy)
            lineTo(cx, cy + h * 0.18f)
            lineTo(cx - w * 0.14f, cy)
            close()
        }
        drawPath(
            path = innerFacet,
            color = Color.White.copy(alpha = 0.75f),
            style = Stroke(width = 1.5f)
        )
    }
}

@Composable
private fun MantraYantraIllustration(modifier: Modifier = Modifier) {
    val gold = MaterialTheme.colorScheme.primary
    val teal = MaterialTheme.colorScheme.secondary
    val infiniteTransition = rememberInfiniteTransition(label = "yantra_spin")
    val angle by infiniteTransition.animateFloat(
        initialValue = 0f,
        targetValue = 360f,
        animationSpec = infiniteRepeatable(
            animation = tween(durationMillis = 22000, easing = LinearEasing),
            repeatMode = RepeatMode.Restart
        ),
        label = "yantra_angle"
    )

    Canvas(modifier = modifier) {
        val w = size.width
        val h = size.height
        val cx = w / 2f
        val cy = h / 2f
        val r = min(w, h) * 0.42f

        drawCircle(
            brush = Brush.radialGradient(
                colors = listOf(
                    teal.copy(alpha = 0.30f),
                    gold.copy(alpha = 0.14f),
                    Color.Transparent
                )
            ),
            radius = r * 1.15f,
            center = Offset(cx, cy)
        )

        rotate(degrees = angle, pivot = Offset(cx, cy)) {
            // Upward Shiva Triangle
            val triUp = Path().apply {
                moveTo(cx, cy - r * 0.82f)
                lineTo(cx + r * 0.72f, cy + r * 0.48f)
                lineTo(cx - r * 0.72f, cy + r * 0.48f)
                close()
            }
            drawPath(triUp, color = gold, style = Stroke(width = 2f))

            // Downward Shakti Triangle
            val triDown = Path().apply {
                moveTo(cx, cy + r * 0.82f)
                lineTo(cx + r * 0.72f, cy - r * 0.48f)
                lineTo(cx - r * 0.72f, cy - r * 0.48f)
                close()
            }
            drawPath(triDown, color = teal, style = Stroke(width = 2f))
        }

        drawCircle(
            color = gold.copy(alpha = 0.85f),
            radius = r,
            center = Offset(cx, cy),
            style = Stroke(width = 1.8f)
        )
        // Central Bindu
        drawCircle(
            color = gold,
            radius = 4.5f,
            center = Offset(cx, cy)
        )
    }
}

@Composable
private fun FastingLampIllustration(modifier: Modifier = Modifier) {
    val gold = MaterialTheme.colorScheme.primary
    val amber = MaterialTheme.colorScheme.tertiary

    Canvas(modifier = modifier) {
        val w = size.width
        val h = size.height
        val cx = w / 2f
        val cy = h / 2f

        // Warm Deepam Flame Halo
        drawCircle(
            brush = Brush.radialGradient(
                colors = listOf(
                    amber.copy(alpha = 0.36f),
                    gold.copy(alpha = 0.16f),
                    Color.Transparent
                )
            ),
            radius = w * 0.46f,
            center = Offset(cx, cy - h * 0.06f)
        )

        // Outer ring
        drawCircle(
            color = gold.copy(alpha = 0.65f),
            radius = w * 0.42f,
            center = Offset(cx, cy),
            style = Stroke(width = 1.8f)
        )

        // Sacred Flame (Jyoti)
        val flamePath = Path().apply {
            moveTo(cx, cy - h * 0.28f)
            quadraticTo(cx + w * 0.14f, cy - h * 0.06f, cx, cy + h * 0.04f)
            quadraticTo(cx - w * 0.14f, cy - h * 0.06f, cx, cy - h * 0.28f)
            close()
        }
        drawPath(
            path = flamePath,
            brush = Brush.verticalGradient(
                colors = listOf(
                    Color(0xFFFFF9C4),
                    gold,
                    amber
                )
            )
        )

        // Golden Diya Bowl Base
        val bowlPath = Path().apply {
            moveTo(cx - w * 0.26f, cy + h * 0.08f)
            lineTo(cx + w * 0.26f, cy + h * 0.08f)
            quadraticTo(cx + w * 0.18f, cy + h * 0.26f, cx, cy + h * 0.26f)
            quadraticTo(cx - w * 0.18f, cy + h * 0.26f, cx - w * 0.26f, cy + h * 0.08f)
            close()
        }
        drawPath(
            path = bowlPath,
            color = gold
        )
    }
}
