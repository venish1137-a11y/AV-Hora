package com.example.ui.screens

import android.graphics.Paint
import android.graphics.Typeface
import androidx.compose.animation.core.FastOutSlowInEasing
import androidx.compose.animation.core.LinearEasing
import androidx.compose.animation.core.RepeatMode
import androidx.compose.animation.core.animateFloat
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
import androidx.compose.foundation.layout.aspectRatio
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.layout.widthIn
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.HorizontalDivider
import androidx.compose.material3.LinearProgressIndicator
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.draw.shadow
import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.geometry.Size
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.drawscope.Stroke
import androidx.compose.ui.graphics.drawscope.rotate
import androidx.compose.ui.graphics.graphicsLayer
import androidx.compose.ui.graphics.nativeCanvas
import androidx.compose.ui.graphics.toArgb
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import com.example.data.model.DashaPeriod
import com.example.data.model.GrahaPosition
import com.example.data.model.LocalTerminologyMode
import com.example.data.model.PlanetProfessionalMetrics
import com.example.data.model.VedicShastraEngine
import com.example.data.model.displayTitle
import com.example.data.model.houseLabel
import com.example.ui.components.HorizontalDashaTimelineCard
import com.example.ui.components.JaiminiKarakasAndSpecialLagnasCard
import com.example.ui.components.KpCuspalAndSignificatorCard
import com.example.ui.components.LiveGocharaAndSadeSatiCard
import com.example.ui.components.ShadbalaAndAshtakavargaCard
import com.example.ui.components.navagrahaAccentColor
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Public
import androidx.compose.ui.text.style.TextAlign
import com.example.ui.designsystem.AvHoraAnalyticalCard
import com.example.ui.designsystem.AvHoraDataTable
import com.example.ui.designsystem.AvHoraEvidencePanel
import com.example.ui.designsystem.AvHoraMetricTile
import com.example.ui.designsystem.AvHoraResponsiveGrid
import com.example.ui.designsystem.AvHoraTableColumn
import com.example.ui.designsystem.AvHoraTheme
import com.example.ui.designsystem.AvHoraTone
import com.example.ui.designsystem.LocalAvHoraViewportClass
import com.example.data.registry.AstrologyDataRegistry
import com.example.ui.components.astrodata.AspectsComponent
import com.example.ui.components.astrodata.BhavabalaComponent
import com.example.ui.components.astrodata.ConjunctionsComponent
import com.example.ui.components.astrodata.RetrogradeAndCombustionComponent
import com.example.ui.theme.JetBrainsMonoFontFamily
import com.example.ui.viewmodel.HoroscopeUiState
import java.util.Locale
import kotlin.math.cos
import kotlin.math.min
import kotlin.math.sin

@OptIn(ExperimentalLayoutApi::class)
@Composable
fun GrahasScreen(
    uiState: HoroscopeUiState,
    onOpenDataCoverage: () -> Unit = {},
    modifier: Modifier = Modifier
) {
    var selectedGrahaId by remember { mutableStateOf<String?>(null) }

    when (uiState) {
        is HoroscopeUiState.AwaitingBirthInput -> {
            Box(modifier = modifier.fillMaxSize(), contentAlignment = Alignment.Center) {
                Text(
                    text = "Calculate your birth chart first to inspect Graha Sphuta.",
                    style = MaterialTheme.typography.titleMedium
                )
            }
        }
        is HoroscopeUiState.Loading -> {
            Box(modifier = modifier.fillMaxSize(), contentAlignment = Alignment.Center) {
                Text(
                    text = "Loading Planetary Positions…",
                    style = MaterialTheme.typography.titleMedium
                )
            }
        }
        is HoroscopeUiState.Error -> {
            Box(
                modifier = modifier
                    .fillMaxSize()
                    .padding(24.dp),
                contentAlignment = Alignment.Center
            ) {
                Text(
                    text = "Unable to display Graha Sphuta: ${uiState.message}",
                    style = MaterialTheme.typography.bodyLarge,
                    color = MaterialTheme.colorScheme.error
                )
            }
        }
        is HoroscopeUiState.Success -> {
            val parsed = uiState.data
            val shastraProfile = remember(parsed) { VedicShastraEngine.analyzeHoroscope(parsed) }
            val metricsById = shastraProfile.planetMetrics
            val viewport = LocalAvHoraViewportClass.current
            val maxContentW = viewport.maxContentWidth

            val strongestPlanet = remember(parsed, metricsById) {
                parsed.grahas
                    .filter { it.id != "lagna" }
                    .maxByOrNull { metricsById[it.id]?.shadbalaPercent ?: 0 }
            }
            val retrogradeCount = remember(parsed) {
                parsed.grahas.count { it.isRetrograde && it.id !in setOf("rahu", "ketu", "lagna") }
            }
            val combustCount = remember(parsed) {
                parsed.grahas.count { it.isCombust }
            }
            val moonGraha = remember(parsed) { parsed.grahas.firstOrNull { it.id == "moon" } }

            val grahaTableColumns = remember(metricsById) {
                listOf(
                    AvHoraTableColumn<GrahaPosition>(
                        id = "graha",
                        title = "Graha",
                        width = 112.dp,
                        sortKey = { it.name },
                        valueProvider = { "${it.name}${if (it.isRetrograde) " (R)" else ""}" }
                    ),
                    AvHoraTableColumn(
                        id = "rasi",
                        title = "Rasi (D-1)",
                        width = 118.dp,
                        sortKey = { it.rasi.number },
                        valueProvider = { "${it.rasi.sanskritName} (${it.rasi.englishName})" }
                    ),
                    AvHoraTableColumn(
                        id = "degree",
                        title = "Longitude",
                        width = 96.dp,
                        alignment = TextAlign.End,
                        isMonospace = true,
                        sortKey = { it.degreeInSign ?: -1.0 },
                        valueProvider = { it.formattedDegree }
                    ),
                    AvHoraTableColumn(
                        id = "house",
                        title = "Bhava",
                        width = 66.dp,
                        alignment = TextAlign.Center,
                        isMonospace = true,
                        sortKey = { it.house },
                        valueProvider = { "H${it.house}" }
                    ),
                    AvHoraTableColumn(
                        id = "nakshatra",
                        title = "Nakshatra",
                        width = 126.dp,
                        sortKey = { it.nakshatra },
                        valueProvider = {
                            if (it.pada != null) "${it.nakshatra} P${it.pada}" else it.nakshatra
                        }
                    ),
                    AvHoraTableColumn(
                        id = "d9",
                        title = "Navamsa",
                        width = 94.dp,
                        sortKey = { it.navamsaRasi.number },
                        valueProvider = { it.navamsaRasi.sanskritName }
                    ),
                    AvHoraTableColumn(
                        id = "strength",
                        title = "Strength",
                        width = 92.dp,
                        alignment = TextAlign.End,
                        isMonospace = true,
                        sortKey = { metricsById[it.id]?.shadbalaPercent ?: 0 },
                        valueProvider = {
                            val m = metricsById[it.id]
                            if (m != null) "${m.shadbalaPercent}%" else "—"
                        },
                        toneProvider = { g ->
                            val pct = metricsById[g.id]?.shadbalaPercent ?: 0
                            when {
                                g.isCombust -> AvHoraTone.WARNING
                                pct >= 120 -> AvHoraTone.POSITIVE
                                pct in 1..85 -> AvHoraTone.CAUTION
                                else -> AvHoraTone.GOLD
                            }
                        }
                    )
                )
            }

            LazyColumn(
                modifier = modifier
                    .fillMaxSize()
                    .testTag("grahas_list"),
                contentPadding = PaddingValues(viewport.horizontalScreenPadding),
                verticalArrangement = Arrangement.spacedBy(AvHoraTheme.spacing.md),
                horizontalAlignment = Alignment.CenterHorizontally
            ) {
                item {
                    AvHoraAnalyticalCard(
                        overline = "ASTRONOMICAL EPHEMERIS · SIDEREAL LAHIRI",
                        title = "Graha Sphuta & Planetary Strength",
                        subtitle = "${parsed.request.place} · ${parsed.request.date} ${parsed.request.time} · Chitrapaksha Ayanamsa",
                        badgeText = "${parsed.grahas.size} Celestial Points",
                        badgeTone = AvHoraTone.GOLD,
                        leadingIcon = Icons.Default.Public,
                        tooltipTitle = "Graha Sphuta",
                        tooltipDevanagari = "ग्रह स्फुट",
                        tooltipBody = "Exact sidereal longitudes, house placements, Nakshatra padas, D-9 Navamsa positions, and planetary dignity derived from the calculated birth ephemeris.",
                        sourceFooter = "Data Source: Live Ephemeris Calculation · Parashari Dignity & KP Sub-Lord Matrix",
                        modifier = Modifier
                            .fillMaxWidth()
                            .widthIn(max = maxContentW)
                    ) {
                        val metrics = listOf(
                            Triple("Lagna (Ascendant)", parsed.lagnaRasi.sanskritName, "D-9: ${parsed.navamsaLagnaRasi.sanskritName}"),
                            Triple("Janma Nakshatra", moonGraha?.nakshatra ?: "—", "Pada ${moonGraha?.pada ?: "—"} · ${moonGraha?.rasi?.sanskritName ?: ""}"),
                            Triple(
                                "Peak Strength",
                                strongestPlanet?.name ?: "—",
                                strongestPlanet?.let {
                                    val m = metricsById[it.id]
                                    if (m != null) "${m.shadbalaPercent}% · ${String.format(Locale.US, "%.2f", m.shadbalaRupas)} Rupas" else it.dignity
                                } ?: "Calculated"
                            ),
                            Triple(
                                "Motion & State",
                                "$retrogradeCount R · $combustCount Combust",
                                if (combustCount > 0) "Controlled combustion observed" else "No combust grahas"
                            )
                        )
                        AvHoraResponsiveGrid(
                            items = metrics,
                            mobileColumns = 2,
                            tabletColumns = 2,
                            desktopColumns = 4
                        ) { (lbl, value, support) ->
                            AvHoraMetricTile(
                                label = lbl,
                                value = value,
                                supportingText = support,
                                tone = if (lbl == "Motion & State" && combustCount > 0) AvHoraTone.CAUTION else AvHoraTone.GOLD
                            )
                        }
                    }
                }

                // Sortable Analytical Data Table powered by real ParsedHoroscope.grahas
                item {
                    AvHoraDataTable(
                        columns = grahaTableColumns,
                        rows = parsed.grahas,
                        caption = "Sidereal Navagraha Ephemeris Table (Tap column header to sort, tap row to inspect)",
                        selectedRowKey = selectedGrahaId,
                        rowKeyProvider = { it.id },
                        onRowClick = { g ->
                            selectedGrahaId = if (selectedGrahaId == g.id) null else g.id
                        },
                        testTag = "grahas_ephemeris_data_table",
                        modifier = Modifier
                            .fillMaxWidth()
                            .widthIn(max = maxContentW)
                    )
                }

                // Primary Astronomical Evidence Panel for the selected (or strongest) planet
                item {
                    val focusGraha = parsed.grahas.firstOrNull { it.id == selectedGrahaId } ?: strongestPlanet
                    if (focusGraha != null) {
                        val m = metricsById[focusGraha.id]
                        AvHoraEvidencePanel(
                            sourceName = "Brihat Parashara Hora Shastra",
                            citationRef = "Graha Sthiti · ${focusGraha.name} (${focusGraha.sanskritName})",
                            devanagariExcerpt = "लग्नं ${parsed.lagnaRasi.sanskritName} · ${focusGraha.sanskritName} ${focusGraha.rasi.sanskritName} (भाव ${focusGraha.house})",
                            summary = buildString {
                                append("${focusGraha.name} occupies House ${focusGraha.house} in ${focusGraha.rasi.sanskritName} (${focusGraha.rasi.englishName}) at ${focusGraha.formattedDegree}")
                                if (focusGraha.nakshatra != "—") {
                                    append(", positioned in ${focusGraha.nakshatra} Nakshatra (Pada ${focusGraha.pada ?: 1}, Lord ${focusGraha.nakshatraLord})")
                                }
                                append(", moving into ${focusGraha.navamsaRasi.sanskritName} in the D-9 Navamsa chart.")
                            },
                            astronomicalBasis = buildString {
                                append("Dignity: ${focusGraha.dignity.ifBlank { "Balanced" }}")
                                if (m != null) {
                                    append("  |  Strength: ${m.shadbalaPercent}% (${String.format(Locale.US, "%.2f", m.shadbalaRupas)} Rupas)")
                                    append("  |  KP Sub-Lord: ${m.kpSubLord}")
                                    append("  |  Avastha: ${m.baladiAvastha}")
                                }
                            },
                            verificationStatus = when {
                                focusGraha.isCombust -> "Combust Caution"
                                m?.isVargottama == true -> "Vargottama"
                                focusGraha.isRetrograde -> "Vakri (Retrograde)"
                                else -> "Ephemeris Verified"
                            },
                            statusTone = when {
                                focusGraha.isCombust -> AvHoraTone.WARNING
                                m?.isVargottama == true -> AvHoraTone.POSITIVE
                                focusGraha.isRetrograde -> AvHoraTone.CAUTION
                                else -> AvHoraTone.INFO
                            },
                            modifier = Modifier
                                .fillMaxWidth()
                                .widthIn(max = maxContentW)
                        )
                    }
                }

                // 3D Cosmic Planetary Orrery & Pancha-Tattva Elemental Distribution Card
                item {
                    Planetary3DOrreryCard(
                        grahas = parsed.grahas,
                        selectedGrahaId = selectedGrahaId,
                        onSelectGraha = { id ->
                            selectedGrahaId = if (selectedGrahaId == id) null else id
                        },
                        modifier = Modifier
                            .fillMaxWidth()
                            .widthIn(max = maxContentW)
                    )
                }

                items(parsed.grahas, key = { it.id }) { graha ->
                    GrahaDetailCard(
                        graha = graha,
                        metrics = metricsById[graha.id],
                        isHighlighted = selectedGrahaId == graha.id,
                        onClick = {
                            selectedGrahaId = if (selectedGrahaId == graha.id) null else graha.id
                        },
                        modifier = Modifier
                            .fillMaxWidth()
                            .widthIn(max = 680.dp)
                    )
                }

                item {
                    ShadbalaAndAshtakavargaCard(
                        parsed = parsed,
                        modifier = Modifier
                            .fillMaxWidth()
                            .widthIn(max = 680.dp)
                    )
                }

                item {
                    JaiminiKarakasAndSpecialLagnasCard(
                        parsed = parsed,
                        modifier = Modifier
                            .fillMaxWidth()
                            .widthIn(max = 680.dp)
                    )
                }

                item {
                    KpCuspalAndSignificatorCard(
                        parsed = parsed,
                        modifier = Modifier
                            .fillMaxWidth()
                            .widthIn(max = 680.dp)
                    )
                }

                item {
                    LiveGocharaAndSadeSatiCard(
                        parsed = parsed,
                        modifier = Modifier
                            .fillMaxWidth()
                            .widthIn(max = 680.dp)
                    )
                }

                // Phase 4 Reusable Verified Data Modules connected directly to the Planets & Ephemeris interface
                item(key = "grahas_phase4_modules") {
                    val registrySnapshot = remember(parsed) { AstrologyDataRegistry.buildSnapshot(parsed) }
                    Column(
                        modifier = Modifier
                            .fillMaxWidth()
                            .widthIn(max = 680.dp),
                        verticalArrangement = Arrangement.spacedBy(12.dp)
                    ) {
                        ConjunctionsComponent(snapshot = registrySnapshot)
                        RetrogradeAndCombustionComponent(snapshot = registrySnapshot)
                        AspectsComponent(snapshot = registrySnapshot)
                        BhavabalaComponent(
                            snapshot = registrySnapshot,
                            onOpenDestination = onOpenDataCoverage
                        )
                    }
                }

                if (parsed.dashas.isNotEmpty()) {
                    item {
                        Spacer(modifier = Modifier.height(8.dp))
                        HorizontalDashaTimelineCard(
                            dashas = parsed.dashas,
                            parsed = parsed,
                            modifier = Modifier
                                .fillMaxWidth()
                                .widthIn(max = 680.dp)
                        )
                    }

                    items(parsed.dashas) { dasha ->
                        DashaPeriodCard(
                            dasha = dasha,
                            modifier = Modifier
                                .fillMaxWidth()
                                .widthIn(max = 680.dp)
                        )
                    }
                }
            }
        }
    }
}

@OptIn(ExperimentalLayoutApi::class)
@Composable
private fun Planetary3DOrreryCard(
    grahas: List<GrahaPosition>,
    selectedGrahaId: String?,
    onSelectGraha: (String) -> Unit,
    modifier: Modifier = Modifier
) {
    val primaryGold = MaterialTheme.colorScheme.primary
    val secondaryTeal = MaterialTheme.colorScheme.secondary
    val tertiaryAmber = MaterialTheme.colorScheme.tertiary
    val onSurfaceColor = MaterialTheme.colorScheme.onSurface
    val mutedColor = MaterialTheme.colorScheme.onSurfaceVariant

    val infiniteTransition = rememberInfiniteTransition(label = "orrery_3d_spin")
    val ambientAngle by infiniteTransition.animateFloat(
        initialValue = 0f,
        targetValue = 360f,
        animationSpec = infiniteRepeatable(
            animation = tween(durationMillis = 28000, easing = LinearEasing),
            repeatMode = RepeatMode.Restart
        ),
        label = "orrery_angle"
    )
    val glowPulse by infiniteTransition.animateFloat(
        initialValue = 0.85f,
        targetValue = 1.15f,
        animationSpec = infiniteRepeatable(
            animation = tween(durationMillis = 2400, easing = FastOutSlowInEasing),
            repeatMode = RepeatMode.Reverse
        ),
        label = "orrery_glow"
    )

    // Elemental count (Fire, Earth, Air, Water)
    val elementCounts = remember(grahas) {
        val list = grahas.filter { it.id != "lagna" }
        mapOf(
            "🔥 Agni (Fire)" to list.count { it.rasi.element == "Fire" },
            "🌍 Prithvi (Earth)" to list.count { it.rasi.element == "Earth" },
            "🌬️ Vayu (Air)" to list.count { it.rasi.element == "Air" },
            "💧 Jala (Water)" to list.count { it.rasi.element == "Water" }
        )
    }

    Card(
        modifier = modifier
            .shadow(
                elevation = 14.dp,
                shape = RoundedCornerShape(22.dp),
                ambientColor = primaryGold,
                spotColor = secondaryTeal
            )
            .border(
                width = 1.5.dp,
                brush = Brush.linearGradient(
                    colors = listOf(
                        primaryGold.copy(alpha = 0.85f),
                        secondaryTeal.copy(alpha = 0.55f),
                        primaryGold.copy(alpha = 0.85f)
                    )
                ),
                shape = RoundedCornerShape(22.dp)
            ),
        shape = RoundedCornerShape(22.dp),
        colors = CardDefaults.cardColors(
            containerColor = MaterialTheme.colorScheme.surfaceVariant
        )
    ) {
        Column(
            modifier = Modifier
                .fillMaxWidth()
                .background(
                    Brush.radialGradient(
                        colors = listOf(
                            MaterialTheme.colorScheme.surface,
                            MaterialTheme.colorScheme.surfaceVariant,
                            MaterialTheme.colorScheme.background
                        )
                    )
                )
                .padding(16.dp),
            verticalArrangement = Arrangement.spacedBy(12.dp),
            horizontalAlignment = Alignment.CenterHorizontally
        ) {
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.SpaceBetween,
                verticalAlignment = Alignment.CenterVertically
            ) {
                Column {
                    Text(
                        text = "3D Navagraha Ecliptic Orrery (360° Sidereal)",
                        style = MaterialTheme.typography.titleMedium,
                        fontWeight = FontWeight.Bold,
                        color = primaryGold
                    )
                    Text(
                        text = "True planetary longitudes & Pancha-Tattva elemental harmony",
                        style = MaterialTheme.typography.labelSmall,
                        color = mutedColor
                    )
                }
            }

            // 3D Tilted Planetary Orbit Canvas
            Box(
                modifier = Modifier
                    .fillMaxWidth()
                    .height(230.dp)
                    .graphicsLayer {
                        rotationX = 16f
                        cameraDistance = 14f * density
                    }
            ) {
                Canvas(modifier = Modifier.fillMaxSize()) {
                    val w = size.width
                    val h = size.height
                    val cx = w / 2f
                    val cy = h / 2f
                    val rx = w * 0.43f
                    val ry = h * 0.42f

                    // Central 3D Golden Sun/Cosmic Axis Glow
                    drawCircle(
                        brush = Brush.radialGradient(
                            colors = listOf(
                                primaryGold.copy(alpha = 0.42f * glowPulse),
                                tertiaryAmber.copy(alpha = 0.14f),
                                Color.Transparent
                            ),
                            center = Offset(cx, cy),
                            radius = min(rx, ry) * 0.55f
                        ),
                        radius = min(rx, ry) * 0.55f,
                        center = Offset(cx, cy)
                    )

                    // 3D Elliptical Orbital Tracks
                    val tracks = listOf(1.0f, 0.78f, 0.56f, 0.34f)
                    tracks.forEachIndexed { idx, factor ->
                        drawOval(
                            color = if (idx == 0) primaryGold.copy(alpha = 0.55f)
                            else secondaryTeal.copy(alpha = 0.25f),
                            topLeft = Offset(cx - rx * factor, cy - ry * factor),
                            size = Size(rx * 2f * factor, ry * 2f * factor),
                            style = Stroke(width = if (idx == 0) 2.2f else 1.2f)
                        )
                    }

                    // 12 Rasi Ecliptic Sector Spokes
                    for (rasiIdx in 0 until 12) {
                        val deg = -90f + rasiIdx * 30f
                        val rad = Math.toRadians(deg.toDouble())
                        drawLine(
                            color = primaryGold.copy(alpha = 0.18f),
                            start = Offset(
                                cx + (rx * 0.25f * cos(rad)).toFloat(),
                                cy + (ry * 0.25f * sin(rad)).toFloat()
                            ),
                            end = Offset(
                                cx + (rx * 1.03f * cos(rad)).toFloat(),
                                cy + (ry * 1.03f * sin(rad)).toFloat()
                            ),
                            strokeWidth = 1f
                        )
                    }

                    val labelPaint = Paint(Paint.ANTI_ALIAS_FLAG).apply {
                        textSize = min(w, h) * 0.055f
                        textAlign = Paint.Align.CENTER
                        typeface = Typeface.create(Typeface.DEFAULT, Typeface.BOLD)
                    }

                    // Plot each Graha at its exact 0..360 sidereal longitude on the 3D ellipse
                    grahas.forEachIndexed { idx, g ->
                        val absLongitude = ((g.rasi.number - 1) * 30.0) + (g.degreeInSign ?: 15.0)
                        val angleDeg = -90.0 + absLongitude
                        val rad = Math.toRadians(angleDeg)
                        val trackFactor = 0.52f + ((idx % 3) * 0.21f)
                        val px = cx + (rx * trackFactor * cos(rad)).toFloat()
                        val py = cy + (ry * trackFactor * sin(rad)).toFloat()

                        val isSel = selectedGrahaId == g.id
                        val orbColor = when {
                            g.id == "lagna" -> primaryGold
                            g.id in setOf("sun", "mars") -> tertiaryAmber
                            g.id in setOf("moon", "jupiter", "venus") -> secondaryTeal
                            else -> onSurfaceColor
                        }
                        val orbR = min(w, h) * (if (isSel) 0.072f else 0.054f)

                        // Ray from center to planet
                        drawLine(
                            color = orbColor.copy(alpha = if (isSel) 0.55f else 0.18f),
                            start = Offset(cx, cy),
                            end = Offset(px, py),
                            strokeWidth = if (isSel) 2.2f else 1.0f
                        )

                        // 3D Drop Shadow
                        drawCircle(
                            color = Color.Black.copy(alpha = 0.45f),
                            radius = orbR,
                            center = Offset(px + 3f, py + 5f)
                        )

                        // 3D Shaded Planet Sphere
                        drawCircle(
                            brush = Brush.radialGradient(
                                colors = listOf(
                                    Color.White.copy(alpha = 0.92f),
                                    orbColor,
                                    orbColor.copy(alpha = 0.4f)
                                ),
                                center = Offset(px - orbR * 0.3f, py - orbR * 0.3f),
                                radius = orbR * 1.35f
                            ),
                            radius = orbR,
                            center = Offset(px, py)
                        )

                        drawContext.canvas.nativeCanvas.apply {
                            labelPaint.color = Color.Black.toArgb()
                            drawText(g.shortLabel, px, py + orbR * 0.36f, labelPaint)
                        }
                    }

                    // Rotating central Dhruva / Surya Emblem
                    rotate(degrees = ambientAngle, pivot = Offset(cx, cy)) {
                        drawCircle(
                            color = primaryGold,
                            radius = min(w, h) * 0.045f,
                            center = Offset(cx, cy)
                        )
                    }
                }
            }

            // Interactive Planet Quick-Highlight Pills
            FlowRow(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.spacedBy(6.dp),
                verticalArrangement = Arrangement.spacedBy(6.dp)
            ) {
                grahas.forEach { g ->
                    val isSel = selectedGrahaId == g.id
                    Surface(
                        color = if (isSel) primaryGold else MaterialTheme.colorScheme.surface,
                        shape = RoundedCornerShape(50),
                        modifier = Modifier
                            .border(
                                1.dp,
                                if (isSel) primaryGold else MaterialTheme.colorScheme.outline.copy(alpha = 0.35f),
                                RoundedCornerShape(50)
                            )
                            .clickable { onSelectGraha(g.id) }
                    ) {
                        Text(
                            text = "${g.symbol} ${g.shortLabel} • ${g.rasi.shortCode}",
                            style = MaterialTheme.typography.labelSmall,
                            fontWeight = FontWeight.SemiBold,
                            color = if (isSel) MaterialTheme.colorScheme.onPrimary else onSurfaceColor,
                            modifier = Modifier.padding(horizontal = 8.dp, vertical = 4.dp)
                        )
                    }
                }
            }

            HorizontalDivider(color = MaterialTheme.colorScheme.outline.copy(alpha = 0.25f))

            // Elemental Balance Strip
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.spacedBy(8.dp)
            ) {
                elementCounts.forEach { (elementLabel, count) ->
                    Surface(
                        modifier = Modifier.weight(1f),
                        color = MaterialTheme.colorScheme.surface.copy(alpha = 0.8f),
                        shape = RoundedCornerShape(10.dp)
                    ) {
                        Column(
                            modifier = Modifier.padding(horizontal = 8.dp, vertical = 6.dp),
                            horizontalAlignment = Alignment.CenterHorizontally
                        ) {
                            Text(
                                text = elementLabel,
                                style = MaterialTheme.typography.labelSmall,
                                color = mutedColor,
                                maxLines = 1
                            )
                            Text(
                                text = "$count Grahas",
                                style = MaterialTheme.typography.labelMedium,
                                fontWeight = FontWeight.Bold,
                                color = primaryGold
                            )
                        }
                    }
                }
            }
        }
    }
}

@OptIn(ExperimentalLayoutApi::class)
@Composable
private fun GrahaDetailCard(
    graha: GrahaPosition,
    metrics: PlanetProfessionalMetrics? = null,
    isHighlighted: Boolean = false,
    onClick: () -> Unit = {},
    modifier: Modifier = Modifier
) {
    val degProgress = ((graha.degreeInSign ?: 15.0).toFloat() / 30f).coerceIn(0.04f, 1f)

    Card(
        modifier = modifier
            .shadow(
                elevation = if (isHighlighted || graha.id == "lagna") 12.dp else 5.dp,
                shape = RoundedCornerShape(18.dp),
                ambientColor = MaterialTheme.colorScheme.primary,
                spotColor = MaterialTheme.colorScheme.secondary
            )
            .border(
                width = if (isHighlighted || graha.id == "lagna") 1.8.dp else 1.dp,
                brush = Brush.linearGradient(
                    colors = if (isHighlighted || graha.id == "lagna") {
                        listOf(
                            MaterialTheme.colorScheme.primary,
                            MaterialTheme.colorScheme.secondary
                        )
                    } else {
                        listOf(
                            MaterialTheme.colorScheme.outline.copy(alpha = 0.5f),
                            MaterialTheme.colorScheme.outline.copy(alpha = 0.25f)
                        )
                    }
                ),
                shape = RoundedCornerShape(18.dp)
            )
            .clickable(onClick = onClick),
        shape = RoundedCornerShape(18.dp),
        colors = CardDefaults.cardColors(
            containerColor = MaterialTheme.colorScheme.surfaceVariant
        )
    ) {
        Column(
            modifier = Modifier
                .fillMaxWidth()
                .background(
                    Brush.horizontalGradient(
                        colors = listOf(
                            MaterialTheme.colorScheme.surfaceVariant,
                            MaterialTheme.colorScheme.surface.copy(alpha = 0.85f)
                        )
                    )
                )
                .padding(14.dp),
            verticalArrangement = Arrangement.spacedBy(8.dp)
        ) {
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.SpaceBetween,
                verticalAlignment = Alignment.CenterVertically
            ) {
                Row(verticalAlignment = Alignment.CenterVertically, modifier = Modifier.weight(1f)) {
                    val pColor = navagrahaAccentColor(graha.id)
                    Box(
                        modifier = Modifier
                            .size(44.dp)
                            .shadow(6.dp, CircleShape, ambientColor = pColor, spotColor = pColor)
                            .clip(CircleShape)
                            .background(
                                Brush.radialGradient(
                                    colors = listOf(
                                        pColor.copy(alpha = 0.36f),
                                        pColor.copy(alpha = 0.14f)
                                    )
                                )
                            )
                            .border(1.4.dp, pColor.copy(alpha = 0.85f), CircleShape),
                        contentAlignment = Alignment.Center
                    ) {
                        Text(
                            text = graha.symbol,
                            style = MaterialTheme.typography.titleMedium,
                            fontWeight = FontWeight.Bold,
                            color = pColor
                        )
                    }
                    Spacer(modifier = Modifier.width(12.dp))
                    val terminologyMode = LocalTerminologyMode.current
                    Column {
                        FlowRow(
                            horizontalArrangement = Arrangement.spacedBy(6.dp),
                            verticalArrangement = Arrangement.spacedBy(4.dp)
                        ) {
                            Text(
                                text = graha.displayTitle(terminologyMode),
                                style = MaterialTheme.typography.titleMedium,
                                color = MaterialTheme.colorScheme.onSurface
                            )
                            if (graha.isRetrograde && graha.id !in setOf("rahu", "ketu")) {
                                BadgePill(
                                    text = "Retrograde",
                                    containerColor = MaterialTheme.colorScheme.tertiaryContainer,
                                    contentColor = MaterialTheme.colorScheme.onTertiaryContainer
                                )
                            }
                            if (graha.isCombust) {
                                BadgePill(
                                    text = "Combust",
                                    containerColor = MaterialTheme.colorScheme.errorContainer,
                                    contentColor = MaterialTheme.colorScheme.onErrorContainer
                                )
                            }
                            if (graha.karaka.isNotBlank()) {
                                BadgePill(
                                    text = graha.karaka,
                                    containerColor = MaterialTheme.colorScheme.secondaryContainer,
                                    contentColor = MaterialTheme.colorScheme.onSecondaryContainer
                                )
                            }
                            if (metrics?.isVargottama == true) {
                                BadgePill(
                                    text = "★ Vargottama",
                                    containerColor = MaterialTheme.colorScheme.primaryContainer,
                                    contentColor = MaterialTheme.colorScheme.primary
                                )
                            }
                            if (metrics?.isPushkaraNavamsa == true) {
                                BadgePill(
                                    text = "Pushkara D-9",
                                    containerColor = MaterialTheme.colorScheme.secondaryContainer,
                                    contentColor = MaterialTheme.colorScheme.secondary
                                )
                            }
                            if (metrics?.hasDigbala == true) {
                                BadgePill(
                                    text = "Digbala",
                                    containerColor = MaterialTheme.colorScheme.primary.copy(alpha = 0.2f),
                                    contentColor = MaterialTheme.colorScheme.primary
                                )
                            }
                        }
                        Text(
                            text = "Sign: ${graha.rasi.symbol} ${graha.rasi.displayTitle(terminologyMode)} • ${graha.houseLabel(terminologyMode)}",
                            style = MaterialTheme.typography.bodySmall,
                            color = MaterialTheme.colorScheme.onSurfaceVariant
                        )
                    }
                }

                Column(horizontalAlignment = Alignment.End) {
                    Text(
                        text = graha.formattedDegree,
                        fontFamily = JetBrainsMonoFontFamily,
                        style = MaterialTheme.typography.labelLarge,
                        color = MaterialTheme.colorScheme.primary
                    )
                    Text(
                        text = "D-9: ${graha.navamsaRasi.shortCode}",
                        fontFamily = JetBrainsMonoFontFamily,
                        style = MaterialTheme.typography.labelSmall,
                        color = MaterialTheme.colorScheme.secondary
                    )
                    if (metrics != null && graha.id != "lagna") {
                        Text(
                            text = "${String.format(Locale.US, "%.2f", metrics.shadbalaRupas)} R (${metrics.shadbalaPercent}%)",
                            fontFamily = JetBrainsMonoFontFamily,
                            style = MaterialTheme.typography.labelSmall,
                            fontWeight = FontWeight.Bold,
                            color = MaterialTheme.colorScheme.primary
                        )
                    }
                }
            }

            // 30-Degree Rasi Longitude Visual Gauge
            if (graha.degreeInSign != null) {
                LinearProgressIndicator(
                    progress = { degProgress },
                    modifier = Modifier
                        .fillMaxWidth()
                        .height(5.dp)
                        .clip(RoundedCornerShape(50)),
                    color = MaterialTheme.colorScheme.primary,
                    trackColor = MaterialTheme.colorScheme.outline.copy(alpha = 0.22f)
                )
            }

            HorizontalDivider(color = MaterialTheme.colorScheme.outline.copy(alpha = 0.25f))

            FlowRow(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.spacedBy(16.dp),
                verticalArrangement = Arrangement.spacedBy(4.dp)
            ) {
                if (graha.nakshatra != "—") {
                    Text(
                        text = "Nakshatra: ${graha.nakshatra}${graha.pada?.let { " (Pada $it)" } ?: ""}",
                        style = MaterialTheme.typography.bodySmall,
                        color = MaterialTheme.colorScheme.onSurface
                    )
                }
                if (graha.nakshatraLord != "—") {
                    Text(
                        text = "Star Lord: ${graha.nakshatraLord}",
                        style = MaterialTheme.typography.bodySmall,
                        color = MaterialTheme.colorScheme.onSurfaceVariant
                    )
                }
                if (metrics != null) {
                    Text(
                        text = "KP Sub-Lord: ${metrics.kpSubLord}",
                        style = MaterialTheme.typography.bodySmall,
                        fontWeight = FontWeight.SemiBold,
                        color = MaterialTheme.colorScheme.primary
                    )
                }
                Text(
                    text = "Rasi Lord: ${graha.rasi.lord}",
                    style = MaterialTheme.typography.bodySmall,
                    color = MaterialTheme.colorScheme.onSurfaceVariant
                )
                if (metrics != null && graha.id != "lagna") {
                    Text(
                        text = "Avastha: ${metrics.baladiAvastha} • ${metrics.jagradadiAvastha}",
                        style = MaterialTheme.typography.bodySmall,
                        color = MaterialTheme.colorScheme.onSurfaceVariant
                    )
                    Text(
                        text = "Lordships: ${metrics.ruledHouses} (${metrics.functionalNature})",
                        style = MaterialTheme.typography.bodySmall,
                        color = MaterialTheme.colorScheme.secondary
                    )
                }
                if (graha.dignity.isNotBlank()) {
                    Text(
                        text = graha.dignity,
                        style = MaterialTheme.typography.bodySmall,
                        fontWeight = FontWeight.SemiBold,
                        color = MaterialTheme.colorScheme.secondary
                    )
                }
                graha.extraAttributes.forEach { (k, v) ->
                    Text(
                        text = "$k: $v",
                        style = MaterialTheme.typography.bodySmall,
                        color = MaterialTheme.colorScheme.onSurfaceVariant
                    )
                }
            }
        }
    }
}

@Composable
private fun DashaPeriodCard(
    dasha: DashaPeriod,
    modifier: Modifier = Modifier
) {
    val yearsNum = dasha.durationYears.filter { it.isDigit() || it == '.' }.toFloatOrNull() ?: 10f
    val weightFraction = (yearsNum / 20f).coerceIn(0.15f, 1f)

    Surface(
        modifier = modifier
            .shadow(
                elevation = if (dasha.isCurrent) 10.dp else 3.dp,
                shape = RoundedCornerShape(16.dp),
                ambientColor = MaterialTheme.colorScheme.primary
            )
            .border(
                width = if (dasha.isCurrent) 1.8.dp else 1.dp,
                color = if (dasha.isCurrent) MaterialTheme.colorScheme.primary else MaterialTheme.colorScheme.outline.copy(alpha = 0.35f),
                shape = RoundedCornerShape(16.dp)
            ),
        shape = RoundedCornerShape(16.dp),
        color = if (dasha.isCurrent) {
            MaterialTheme.colorScheme.primaryContainer.copy(alpha = 0.48f)
        } else {
            MaterialTheme.colorScheme.surfaceVariant
        }
    ) {
        Column(
            modifier = Modifier
                .fillMaxWidth()
                .padding(horizontal = 16.dp, vertical = 12.dp),
            verticalArrangement = Arrangement.spacedBy(6.dp)
        ) {
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.SpaceBetween,
                verticalAlignment = Alignment.CenterVertically
            ) {
                Column {
                    Row(
                        verticalAlignment = Alignment.CenterVertically,
                        horizontalArrangement = Arrangement.spacedBy(8.dp)
                    ) {
                        Text(
                            text = "${dasha.lord} Mahadasha",
                            style = MaterialTheme.typography.titleSmall,
                            fontWeight = FontWeight.Bold,
                            color = MaterialTheme.colorScheme.onSurface
                        )
                        if (dasha.isCurrent) {
                            BadgePill(
                                text = "Current Period",
                                containerColor = MaterialTheme.colorScheme.primary,
                                contentColor = MaterialTheme.colorScheme.onPrimary
                            )
                        }
                    }
                    if (dasha.durationYears.isNotBlank()) {
                        Text(
                            text = "Duration: ${dasha.durationYears} (of 120-Yr Cycle)",
                            style = MaterialTheme.typography.bodySmall,
                            color = MaterialTheme.colorScheme.onSurfaceVariant
                        )
                    }
                }

                Text(
                    text = if (dasha.endDate.isNotBlank()) "${dasha.startDate} → ${dasha.endDate}" else dasha.startDate,
                    fontFamily = JetBrainsMonoFontFamily,
                    style = MaterialTheme.typography.labelMedium,
                    color = MaterialTheme.colorScheme.primary
                )
            }

            LinearProgressIndicator(
                progress = { weightFraction },
                modifier = Modifier
                    .fillMaxWidth()
                    .height(4.dp)
                    .clip(RoundedCornerShape(50)),
                color = if (dasha.isCurrent) MaterialTheme.colorScheme.primary else MaterialTheme.colorScheme.secondary,
                trackColor = MaterialTheme.colorScheme.outline.copy(alpha = 0.2f)
            )
        }
    }
}

@Composable
private fun BadgePill(
    text: String,
    containerColor: Color,
    contentColor: Color
) {
    Surface(
        color = containerColor,
        shape = RoundedCornerShape(50)
    ) {
        Text(
            text = text,
            style = MaterialTheme.typography.labelSmall,
            color = contentColor,
            modifier = Modifier.padding(horizontal = 8.dp, vertical = 2.dp)
        )
    }
}
