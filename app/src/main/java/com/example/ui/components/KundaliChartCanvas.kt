package com.example.ui.components

import android.graphics.Paint
import android.graphics.Typeface
import androidx.compose.animation.core.Animatable
import androidx.compose.animation.core.FastOutSlowInEasing
import androidx.compose.animation.core.LinearEasing
import androidx.compose.animation.core.RepeatMode
import androidx.compose.animation.core.animateFloat
import androidx.compose.animation.core.animateFloatAsState
import androidx.compose.animation.core.infiniteRepeatable
import androidx.compose.animation.core.rememberInfiniteTransition
import androidx.compose.animation.core.spring
import androidx.compose.animation.core.tween
import androidx.compose.foundation.Canvas
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.clickable
import androidx.compose.foundation.gestures.detectDragGestures
import androidx.compose.foundation.gestures.detectTapGestures
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.aspectRatio
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.AutoAwesome
import androidx.compose.material.icons.filled.CenterFocusStrong
import androidx.compose.material.icons.filled.Public
import androidx.compose.material.icons.filled.Refresh
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableFloatStateOf
import androidx.compose.runtime.mutableIntStateOf
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.draw.shadow
import androidx.compose.ui.geometry.CornerRadius
import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.geometry.Rect
import androidx.compose.ui.geometry.Size
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.Path
import androidx.compose.ui.graphics.StrokeCap
import androidx.compose.ui.graphics.StrokeJoin
import androidx.compose.ui.graphics.drawscope.DrawScope
import androidx.compose.ui.graphics.drawscope.Stroke
import androidx.compose.ui.graphics.drawscope.clipPath
import androidx.compose.ui.graphics.drawscope.rotate
import androidx.compose.ui.graphics.graphicsLayer
import androidx.compose.ui.graphics.nativeCanvas
import androidx.compose.ui.graphics.toArgb
import androidx.compose.ui.input.pointer.pointerInput
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import com.example.data.model.GrahaPosition
import com.example.data.model.RasiInfo
import com.example.ui.viewmodel.KundaliChartStyle
import kotlinx.coroutines.coroutineScope
import kotlinx.coroutines.launch
import kotlin.math.PI
import kotlin.math.atan2
import kotlin.math.cos
import kotlin.math.min
import kotlin.math.sin

// South Indian 4x4 grid mapping: (row, col) -> Rasi number (1..12)
private val SOUTH_INDIAN_CELLS = listOf(
    Triple(0, 0, 12), // Pisces
    Triple(0, 1, 1),  // Aries
    Triple(0, 2, 2),  // Taurus
    Triple(0, 3, 3),  // Gemini
    Triple(1, 3, 4),  // Cancer
    Triple(2, 3, 5),  // Leo
    Triple(3, 3, 6),  // Virgo
    Triple(3, 2, 7),  // Libra
    Triple(3, 1, 8),  // Scorpio
    Triple(3, 0, 9),  // Sagittarius
    Triple(2, 0, 10), // Capricorn
    Triple(1, 0, 11)  // Aquarius
)

private val ZODIAC_RING_GLYPHS = listOf(
    "♈", "♉", "♊", "♋", "♌", "♍", "♎", "♏", "♐", "♑", "♒", "♓"
)

private data class PlanetOrbPalette(
    val highlight: Color,
    val primary: Color,
    val deepCore: Color,
    val ringColor: Color,
    val textColor: Color
)

private fun resolvePlanetOrbPalette(grahaId: String, shortLabel: String): PlanetOrbPalette {
    return when (grahaId.lowercase()) {
        "sun" -> PlanetOrbPalette(
            highlight = Color(0xFFFFF3B0),
            primary = Color(0xFFFF9F1C),
            deepCore = Color(0xFF9A3412),
            ringColor = Color(0xFFFFD166),
            textColor = Color(0xFFFFFBEB)
        )
        "moon" -> PlanetOrbPalette(
            highlight = Color(0xFFFFFFFF),
            primary = Color(0xFF64DFDF),
            deepCore = Color(0xFF1D3557),
            ringColor = Color(0xFFE0FBFC),
            textColor = Color(0xFFF8FAFC)
        )
        "mars" -> PlanetOrbPalette(
            highlight = Color(0xFFFFCCD5),
            primary = Color(0xFFFF4D6D),
            deepCore = Color(0xFF800F2F),
            ringColor = Color(0xFFFF8FA3),
            textColor = Color(0xFFFFF1F2)
        )
        "mercury" -> PlanetOrbPalette(
            highlight = Color(0xFFD8F3DC),
            primary = Color(0xFF2EC4B6),
            deepCore = Color(0xFF1B4332),
            ringColor = Color(0xFF80ED99),
            textColor = Color(0xFFECFDF5)
        )
        "jupiter" -> PlanetOrbPalette(
            highlight = Color(0xFFFFFAE5),
            primary = Color(0xFFF4A261),
            deepCore = Color(0xFF7C2D12),
            ringColor = Color(0xFFFFE66D),
            textColor = Color(0xFFFFFBEB)
        )
        "venus" -> PlanetOrbPalette(
            highlight = Color(0xFFFFE5EC),
            primary = Color(0xFFF72585),
            deepCore = Color(0xFF590D22),
            ringColor = Color(0xFFFF99C8),
            textColor = Color(0xFFFFF0F6)
        )
        "saturn" -> PlanetOrbPalette(
            highlight = Color(0xFFCAF0F8),
            primary = Color(0xFF4361EE),
            deepCore = Color(0xFF1E1B4B),
            ringColor = Color(0xFF4CC9F0),
            textColor = Color(0xFFEFF6FF)
        )
        "rahu" -> PlanetOrbPalette(
            highlight = Color(0xFFF3E8FF),
            primary = Color(0xFF9D4EDD),
            deepCore = Color(0xFF3B0764),
            ringColor = Color(0xFFC77DFF),
            textColor = Color(0xFFFAF5FF)
        )
        "ketu" -> PlanetOrbPalette(
            highlight = Color(0xFFFEF3C7),
            primary = Color(0xFFE07A5F),
            deepCore = Color(0xFF5F2714),
            ringColor = Color(0xFFF2CC8F),
            textColor = Color(0xFFFFF7ED)
        )
        else -> {
            if (shortLabel in setOf("As", "Lg", "AL", "UL")) {
                PlanetOrbPalette(
                    highlight = Color(0xFFFFF8D6),
                    primary = Color(0xFFD4AF37),
                    deepCore = Color(0xFF6B4E0B),
                    ringColor = Color(0xFFFFE885),
                    textColor = Color(0xFFFFFBEB)
                )
            } else {
                PlanetOrbPalette(
                    highlight = Color(0xFFE0F2FE),
                    primary = Color(0xFF38BDF8),
                    deepCore = Color(0xFF0C4A6E),
                    ringColor = Color(0xFFBAE6FD),
                    textColor = Color(0xFFF0F9FF)
                )
            }
        }
    }
}

@Composable
fun CosmicStarfieldNebulaBackground(
    isDarkTheme: Boolean,
    modifier: Modifier = Modifier
) {
    val goldColor = MaterialTheme.colorScheme.primary
    val tealColor = MaterialTheme.colorScheme.secondary
    val tertiaryColor = MaterialTheme.colorScheme.tertiary

    val infiniteTransition = rememberInfiniteTransition(label = "cosmic_nebula_bg")
    val starPhase by infiniteTransition.animateFloat(
        initialValue = 0f,
        targetValue = 360f,
        animationSpec = infiniteRepeatable(
            animation = tween(durationMillis = 32000, easing = LinearEasing),
            repeatMode = RepeatMode.Restart
        ),
        label = "star_phase"
    )
    val nebulaPulse by infiniteTransition.animateFloat(
        initialValue = 0.78f,
        targetValue = 1.22f,
        animationSpec = infiniteRepeatable(
            animation = tween(durationMillis = 4200, easing = FastOutSlowInEasing),
            repeatMode = RepeatMode.Reverse
        ),
        label = "nebula_pulse"
    )

    val starCoordinates = remember {
        listOf(
            Triple(0.08f, 0.09f, 2.6f),
            Triple(0.22f, 0.05f, 1.8f),
            Triple(0.41f, 0.12f, 3.2f),
            Triple(0.67f, 0.08f, 2.2f),
            Triple(0.88f, 0.14f, 3.0f),
            Triple(0.14f, 0.26f, 2.0f),
            Triple(0.34f, 0.31f, 2.8f),
            Triple(0.58f, 0.24f, 1.9f),
            Triple(0.79f, 0.33f, 3.4f),
            Triple(0.93f, 0.29f, 2.1f),
            Triple(0.06f, 0.48f, 3.1f),
            Triple(0.27f, 0.54f, 2.0f),
            Triple(0.49f, 0.45f, 2.5f),
            Triple(0.73f, 0.52f, 2.9f),
            Triple(0.91f, 0.49f, 1.8f),
            Triple(0.12f, 0.71f, 2.7f),
            Triple(0.36f, 0.68f, 3.3f),
            Triple(0.62f, 0.74f, 2.2f),
            Triple(0.84f, 0.69f, 2.8f),
            Triple(0.18f, 0.89f, 3.0f),
            Triple(0.46f, 0.92f, 2.1f),
            Triple(0.77f, 0.88f, 3.2f)
        )
    }

    Canvas(modifier = modifier.fillMaxSize()) {
        val w = size.width
        val h = size.height

        if (isDarkTheme) {
            drawRect(
                brush = Brush.verticalGradient(
                    colors = listOf(
                        Color(0xFF050716),
                        Color(0xFF0B102C),
                        Color(0xFF141842),
                        Color(0xFF070A1E)
                    )
                ),
                size = size
            )
        } else {
            drawRect(
                brush = Brush.verticalGradient(
                    colors = listOf(
                        Color(0xFFFCF9F2),
                        Color(0xFFF6EFE2),
                        Color(0xFFFCF9F2)
                    )
                ),
                size = size
            )
        }

        val nebulaAlpha = if (isDarkTheme) 0.16f else 0.08f
        drawCircle(
            brush = Brush.radialGradient(
                colors = listOf(
                    goldColor.copy(alpha = nebulaAlpha * nebulaPulse),
                    Color(0xFF4F46E5).copy(alpha = nebulaAlpha * 0.75f),
                    Color.Transparent
                ),
                center = Offset(w * 0.82f, h * 0.18f),
                radius = w * 0.72f
            ),
            radius = w * 0.72f,
            center = Offset(w * 0.82f, h * 0.18f)
        )

        drawCircle(
            brush = Brush.radialGradient(
                colors = listOf(
                    tealColor.copy(alpha = (nebulaAlpha * 0.75f) * nebulaPulse),
                    Color(0xFF7C3AED).copy(alpha = nebulaAlpha * 0.55f),
                    Color.Transparent
                ),
                center = Offset(w * 0.18f, h * 0.78f),
                radius = w * 0.78f
            ),
            radius = w * 0.78f,
            center = Offset(w * 0.18f, h * 0.78f)
        )

        val radPhase = Math.toRadians(starPhase.toDouble())
        starCoordinates.forEachIndexed { idx, (nx, ny, baseRadius) ->
            val twinkle = (0.35f + 0.65f * ((sin(radPhase * (1 + (idx % 3)) + idx) + 1.0) / 2.0)).toFloat()
            val driftY = (sin(radPhase + idx * 0.9) * 6.0).toFloat()
            val starColor = when (idx % 4) {
                0 -> goldColor
                1 -> Color.White
                2 -> tealColor
                else -> tertiaryColor
            }
            val alphaMultiplier = if (isDarkTheme) 0.75f else 0.30f
            drawCircle(
                color = starColor.copy(alpha = (twinkle * alphaMultiplier).coerceIn(0.08f, 0.9f)),
                radius = baseRadius * (0.85f + 0.3f * twinkle),
                center = Offset(w * nx, (h * ny) + driftY)
            )
        }
    }
}

@Composable
fun CelestialBannerCanvas(
    modifier: Modifier = Modifier
) {
    val goldColor = MaterialTheme.colorScheme.primary
    val tealColor = MaterialTheme.colorScheme.secondary
    val tertiaryColor = MaterialTheme.colorScheme.tertiary

    val infiniteTransition = rememberInfiniteTransition(label = "header_3d_orrery")
    val orbitAngle by infiniteTransition.animateFloat(
        initialValue = 0f,
        targetValue = 360f,
        animationSpec = infiniteRepeatable(
            animation = tween(durationMillis = 36000, easing = LinearEasing),
            repeatMode = RepeatMode.Restart
        ),
        label = "header_orbit_angle"
    )
    val pulseGlow by infiniteTransition.animateFloat(
        initialValue = 0.7f,
        targetValue = 1.15f,
        animationSpec = infiniteRepeatable(
            animation = tween(durationMillis = 2800, easing = FastOutSlowInEasing),
            repeatMode = RepeatMode.Reverse
        ),
        label = "header_pulse_glow"
    )

    Canvas(modifier = modifier) {
        val w = size.width
        val h = size.height
        val cx = w * 0.80f
        val cy = h * 0.5f
        val maxRadius = min(w, h) * 0.82f

        drawCircle(
            brush = Brush.radialGradient(
                colors = listOf(
                    goldColor.copy(alpha = 0.18f * pulseGlow),
                    tealColor.copy(alpha = 0.08f),
                    Color.Transparent
                ),
                center = Offset(cx, cy),
                radius = maxRadius * 1.4f
            ),
            radius = maxRadius * 1.4f,
            center = Offset(cx, cy)
        )

        for (i in 1..4) {
            val r = maxRadius * (i / 4f)
            rotate(degrees = orbitAngle * (if (i % 2 == 0) 0.5f else -0.35f), pivot = Offset(cx, cy)) {
                drawOval(
                    color = goldColor.copy(alpha = 0.12f + (0.04f * (4 - i))),
                    topLeft = Offset(cx - r * 1.25f, cy - r * 0.65f),
                    size = Size(r * 2.5f, r * 1.3f),
                    style = Stroke(width = 1.6f)
                )
            }
        }

        rotate(degrees = orbitAngle * 0.25f, pivot = Offset(cx, cy)) {
            for (deg in 0 until 360 step 30) {
                val rad = Math.toRadians(deg.toDouble())
                val startR = maxRadius * 0.22f
                val endR = maxRadius * 1.05f
                drawLine(
                    color = goldColor.copy(alpha = 0.14f),
                    start = Offset(
                        cx + (startR * cos(rad)).toFloat(),
                        cy + (startR * sin(rad)).toFloat()
                    ),
                    end = Offset(
                        cx + (endR * cos(rad)).toFloat(),
                        cy + (endR * sin(rad)).toFloat()
                    ),
                    strokeWidth = 1.2f
                )
            }
        }

        val miniPlanets = listOf(
            Triple(0.55f, 1.0f, goldColor),
            Triple(0.82f, -1.4f, tealColor),
            Triple(1.05f, 0.7f, tertiaryColor)
        )
        miniPlanets.forEach { (radiusFactor, speed, color) ->
            val rad = Math.toRadians((orbitAngle * speed).toDouble())
            val px = cx + (maxRadius * radiusFactor * 1.15f * cos(rad)).toFloat()
            val py = cy + (maxRadius * radiusFactor * 0.6f * sin(rad)).toFloat()
            drawCircle(
                color = color.copy(alpha = 0.35f),
                radius = 7f * pulseGlow,
                center = Offset(px, py)
            )
            drawCircle(
                color = color,
                radius = 3.2f,
                center = Offset(px, py)
            )
        }

        val starPositions = listOf(
            Offset(w * 0.08f, h * 0.22f),
            Offset(w * 0.19f, h * 0.68f),
            Offset(w * 0.31f, h * 0.28f),
            Offset(w * 0.46f, h * 0.74f),
            Offset(w * 0.58f, h * 0.20f),
            Offset(w * 0.69f, h * 0.72f),
            Offset(w * 0.92f, h * 0.30f)
        )
        starPositions.forEachIndexed { idx, pos ->
            val starAlpha = (0.25f + (idx % 3) * 0.12f) * pulseGlow
            drawCircle(
                color = if (idx % 2 == 0) goldColor.copy(alpha = starAlpha.coerceIn(0f, 1f))
                else tealColor.copy(alpha = starAlpha.coerceIn(0f, 1f)),
                radius = if (idx % 3 == 0) 3.6f else 2.2f,
                center = pos
            )
        }
    }
}

@Composable
fun KundaliChartView(
    chartTitle: String,
    placeSubtitle: String,
    dateTimeSubtitle: String,
    lagnaRasi: RasiInfo,
    houseMap: Map<Int, List<GrahaPosition>>,
    chartStyle: KundaliChartStyle,
    selectedRasiNumber: Int?,
    onSelectRasi: (Int) -> Unit,
    modifier: Modifier = Modifier,
    isCompact: Boolean = false
) {
    val primaryGold = Color(0xFFD4AF37)
    val brightGold = Color(0xFFFFF3B0)
    val secondaryTeal = MaterialTheme.colorScheme.secondary
    val tertiaryAmber = MaterialTheme.colorScheme.tertiary
    val onSurfaceColor = MaterialTheme.colorScheme.onSurface
    val mutedColor = MaterialTheme.colorScheme.onSurfaceVariant
    val borderColor = MaterialTheme.colorScheme.outline

    // Interactive 3D perspective & touch-tilt state (enabled by default for direct touch parallax)
    var is3DPerspectiveEnabled by remember { mutableStateOf(!isCompact) }
    var isInteractiveDragEnabled by remember { mutableStateOf(!isCompact) }
    var manualTiltX by remember { mutableFloatStateOf(0f) }
    var manualTiltY by remember { mutableFloatStateOf(0f) }
    var replayTrigger by remember { mutableIntStateOf(0) }

    // Sequential line-by-line draw animation + staggered planet fade-in animation
    val lineDrawAnim = remember { Animatable(0f) }
    val planetRevealAnim = remember { Animatable(0f) }

    LaunchedEffect(lagnaRasi.number, chartStyle, chartTitle, replayTrigger) {
        lineDrawAnim.snapTo(0f)
        planetRevealAnim.snapTo(0f)
        coroutineScope {
            launch {
                lineDrawAnim.animateTo(
                    targetValue = 1f,
                    animationSpec = tween(durationMillis = 1100, easing = FastOutSlowInEasing)
                )
                planetRevealAnim.animateTo(
                    targetValue = 1f,
                    animationSpec = tween(durationMillis = 950, easing = FastOutSlowInEasing)
                )
            }
        }
    }

    val infiniteTransition = rememberInfiniteTransition(label = "kundali_celestial_motion")
    val zodiacRingAngle by infiniteTransition.animateFloat(
        initialValue = 0f,
        targetValue = 360f,
        animationSpec = infiniteRepeatable(
            animation = tween(durationMillis = 72000, easing = LinearEasing),
            repeatMode = RepeatMode.Restart
        ),
        label = "zodiac_ring_slow_rotation"
    )
    val particlePhase by infiniteTransition.animateFloat(
        initialValue = 0f,
        targetValue = 360f,
        animationSpec = infiniteRepeatable(
            animation = tween(durationMillis = 14000, easing = LinearEasing),
            repeatMode = RepeatMode.Restart
        ),
        label = "lagna_particle_phase"
    )
    val sacredPulse by infiniteTransition.animateFloat(
        initialValue = 0.82f,
        targetValue = 1.18f,
        animationSpec = infiniteRepeatable(
            animation = tween(durationMillis = 2400, easing = FastOutSlowInEasing),
            repeatMode = RepeatMode.Reverse
        ),
        label = "sacred_center_pulse"
    )

    val radAmbient = Math.toRadians((zodiacRingAngle * 2.5f).toDouble())
    val targetRotX = when {
        isCompact -> 0f
        !is3DPerspectiveEnabled -> 0f
        manualTiltX != 0f || manualTiltY != 0f -> manualTiltX.coerceIn(-16f, 16f)
        else -> 3.5f + (sin(radAmbient) * 1.8f).toFloat()
    }
    val targetRotY = when {
        isCompact -> 0f
        !is3DPerspectiveEnabled -> 0f
        manualTiltX != 0f || manualTiltY != 0f -> manualTiltY.coerceIn(-16f, 16f)
        else -> (cos(radAmbient) * 1.8f).toFloat()
    }

    val animatedRotX by animateFloatAsState(
        targetValue = targetRotX,
        animationSpec = spring(dampingRatio = 0.72f, stiffness = 220f),
        label = "rot_x"
    )
    val animatedRotY by animateFloatAsState(
        targetValue = targetRotY,
        animationSpec = spring(dampingRatio = 0.72f, stiffness = 220f),
        label = "rot_y"
    )

    val cornerRadius = if (isCompact) 14.dp else 22.dp

    Column(
        modifier = modifier.fillMaxWidth(),
        horizontalAlignment = Alignment.CenterHorizontally
    ) {
        // 3D & Animation Controls Bar (Only on full-size charts)
        if (!isCompact) {
            Row(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(bottom = 6.dp),
                horizontalArrangement = Arrangement.SpaceBetween,
                verticalAlignment = Alignment.CenterVertically
            ) {
                Row(
                    horizontalArrangement = Arrangement.spacedBy(6.dp),
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    Surface(
                        color = if (is3DPerspectiveEnabled) {
                            primaryGold.copy(alpha = 0.20f)
                        } else {
                            MaterialTheme.colorScheme.surface
                        },
                        shape = RoundedCornerShape(50),
                        modifier = Modifier
                            .border(
                                1.dp,
                                if (is3DPerspectiveEnabled) primaryGold else borderColor.copy(alpha = 0.4f),
                                RoundedCornerShape(50)
                            )
                            .clickable {
                                is3DPerspectiveEnabled = !is3DPerspectiveEnabled
                                if (!is3DPerspectiveEnabled) {
                                    isInteractiveDragEnabled = false
                                    manualTiltX = 0f
                                    manualTiltY = 0f
                                } else {
                                    isInteractiveDragEnabled = true
                                }
                            }
                            .testTag("toggle_3d_depth_button")
                    ) {
                        Row(
                            modifier = Modifier.padding(horizontal = 10.dp, vertical = 5.dp),
                            verticalAlignment = Alignment.CenterVertically,
                            horizontalArrangement = Arrangement.spacedBy(5.dp)
                        ) {
                            Icon(
                                imageVector = Icons.Default.AutoAwesome,
                                contentDescription = "Toggle 3D Depth",
                                tint = if (is3DPerspectiveEnabled) primaryGold else mutedColor,
                                modifier = Modifier.size(14.dp)
                            )
                            Text(
                                text = if (is3DPerspectiveEnabled) "3D Tilt: ON" else "2D Flat",
                                style = MaterialTheme.typography.labelSmall,
                                fontWeight = FontWeight.Bold,
                                color = if (is3DPerspectiveEnabled) primaryGold else mutedColor
                            )
                        }
                    }

                    if (is3DPerspectiveEnabled) {
                        Surface(
                            color = if (isInteractiveDragEnabled) {
                                secondaryTeal.copy(alpha = 0.20f)
                            } else {
                                MaterialTheme.colorScheme.surface
                            },
                            shape = RoundedCornerShape(50),
                            modifier = Modifier
                                .border(
                                    1.dp,
                                    if (isInteractiveDragEnabled) secondaryTeal else borderColor.copy(alpha = 0.4f),
                                    RoundedCornerShape(50)
                                )
                                .clickable {
                                    isInteractiveDragEnabled = !isInteractiveDragEnabled
                                    if (!isInteractiveDragEnabled) {
                                        manualTiltX = 0f
                                        manualTiltY = 0f
                                    }
                                }
                        ) {
                            Row(
                                modifier = Modifier.padding(horizontal = 10.dp, vertical = 5.dp),
                                verticalAlignment = Alignment.CenterVertically,
                                horizontalArrangement = Arrangement.spacedBy(5.dp)
                            ) {
                                Icon(
                                    imageVector = Icons.Default.Public,
                                    contentDescription = "Interactive Touch Parallax",
                                    tint = if (isInteractiveDragEnabled) secondaryTeal else mutedColor,
                                    modifier = Modifier.size(14.dp)
                                )
                                Text(
                                    text = if (isInteractiveDragEnabled) "Touch Parallax" else "Auto-Orbit",
                                    style = MaterialTheme.typography.labelSmall,
                                    fontWeight = FontWeight.SemiBold,
                                    color = if (isInteractiveDragEnabled) secondaryTeal else mutedColor
                                )
                            }
                        }
                    }
                }

                Row(
                    horizontalArrangement = Arrangement.spacedBy(6.dp),
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    if (manualTiltX != 0f || manualTiltY != 0f) {
                        Surface(
                            color = MaterialTheme.colorScheme.surface,
                            shape = RoundedCornerShape(50),
                            modifier = Modifier
                                .border(1.dp, borderColor.copy(alpha = 0.4f), RoundedCornerShape(50))
                                .clickable {
                                    manualTiltX = 0f
                                    manualTiltY = 0f
                                }
                        ) {
                            Row(
                                modifier = Modifier.padding(horizontal = 8.dp, vertical = 4.dp),
                                verticalAlignment = Alignment.CenterVertically,
                                horizontalArrangement = Arrangement.spacedBy(4.dp)
                            ) {
                                Icon(
                                    imageVector = Icons.Default.CenterFocusStrong,
                                    contentDescription = "Reset 3D Angle",
                                    tint = primaryGold,
                                    modifier = Modifier.size(13.dp)
                                )
                                Text(
                                    text = "Center",
                                    style = MaterialTheme.typography.labelSmall,
                                    color = primaryGold
                                )
                            }
                        }
                    }

                    Surface(
                        color = MaterialTheme.colorScheme.surface,
                        shape = RoundedCornerShape(50),
                        modifier = Modifier
                            .border(1.dp, primaryGold.copy(alpha = 0.45f), RoundedCornerShape(50))
                            .clickable { replayTrigger++ }
                    ) {
                        Row(
                            modifier = Modifier.padding(horizontal = 8.dp, vertical = 4.dp),
                            verticalAlignment = Alignment.CenterVertically,
                            horizontalArrangement = Arrangement.spacedBy(4.dp)
                        ) {
                            Icon(
                                imageVector = Icons.Default.Refresh,
                                contentDescription = "Replay Chart Animation",
                                tint = primaryGold,
                                modifier = Modifier.size(13.dp)
                            )
                            Text(
                                text = "Animate",
                                style = MaterialTheme.typography.labelSmall,
                                color = primaryGold
                            )
                        }
                    }
                }
            }
        }

        // Larger, High-Resolution 3D Perspective Birth Chart Stage
        Box(
            modifier = Modifier
                .fillMaxWidth()
                .aspectRatio(1f)
                .graphicsLayer {
                    rotationX = animatedRotX
                    rotationY = animatedRotY
                    cameraDistance = 16f * density
                    shadowElevation = if (isCompact) 8f else 24f
                }
                .then(
                    if (!isCompact && is3DPerspectiveEnabled && isInteractiveDragEnabled) {
                        Modifier.pointerInput(Unit) {
                            detectDragGestures(
                                onDragEnd = {
                                    manualTiltX *= 0.4f
                                    manualTiltY *= 0.4f
                                }
                            ) { change, dragAmount ->
                                change.consume()
                                manualTiltY = (manualTiltY + dragAmount.x * 0.08f).coerceIn(-16f, 16f)
                                manualTiltX = (manualTiltX - dragAmount.y * 0.08f).coerceIn(-16f, 16f)
                            }
                        }
                    } else {
                        Modifier
                    }
                )
                .shadow(
                    elevation = if (isCompact) 6.dp else 18.dp,
                    shape = RoundedCornerShape(cornerRadius),
                    ambientColor = primaryGold,
                    spotColor = secondaryTeal
                )
                .clip(RoundedCornerShape(cornerRadius))
                .background(
                    Brush.radialGradient(
                        colors = listOf(
                            Color(0xFF131938),
                            Color(0xFF0A0E24),
                            Color(0xFF050714)
                        )
                    )
                )
                .border(
                    width = if (isCompact) 1.5.dp else 2.2.dp,
                    brush = Brush.linearGradient(
                        colors = listOf(
                            brightGold.copy(alpha = 0.95f),
                            primaryGold.copy(alpha = 0.85f),
                            Color(0xFF9A7B2C).copy(alpha = 0.70f),
                            brightGold.copy(alpha = 0.95f)
                        )
                    ),
                    shape = RoundedCornerShape(cornerRadius)
                )
                .padding(if (isCompact) 2.dp else 4.dp)
                .testTag("kundali_chart_canvas")
        ) {
            val parallaxOffset = Offset(
                x = animatedRotY * 1.4f,
                y = -animatedRotX * 1.4f
            )

            when (chartStyle) {
                KundaliChartStyle.NORTH_INDIAN -> {
                    NorthIndianChartCanvas(
                        chartTitle = chartTitle,
                        lagnaRasi = lagnaRasi,
                        houseMap = houseMap,
                        selectedRasiNumber = selectedRasiNumber,
                        primaryGold = primaryGold,
                        brightGold = brightGold,
                        secondaryTeal = secondaryTeal,
                        zodiacRingAngle = zodiacRingAngle,
                        particlePhase = particlePhase,
                        sacredPulse = sacredPulse,
                        lineDrawProgress = lineDrawAnim.value,
                        planetRevealProgress = planetRevealAnim.value,
                        parallaxOffset = parallaxOffset,
                        isCompact = isCompact,
                        onSelectRasi = onSelectRasi
                    )
                }

                KundaliChartStyle.SOUTH_INDIAN -> {
                    SouthIndianChartCanvas(
                        chartTitle = chartTitle,
                        placeSubtitle = placeSubtitle,
                        dateTimeSubtitle = dateTimeSubtitle,
                        lagnaRasi = lagnaRasi,
                        houseMap = houseMap,
                        selectedRasiNumber = selectedRasiNumber,
                        primaryGold = primaryGold,
                        brightGold = brightGold,
                        secondaryTeal = secondaryTeal,
                        tertiaryAmber = tertiaryAmber,
                        onSurfaceColor = onSurfaceColor,
                        mutedColor = mutedColor,
                        zodiacRingAngle = zodiacRingAngle,
                        particlePhase = particlePhase,
                        sacredPulse = sacredPulse,
                        lineDrawProgress = lineDrawAnim.value,
                        planetRevealProgress = planetRevealAnim.value,
                        parallaxOffset = parallaxOffset,
                        isCompact = isCompact,
                        onSelectRasi = onSelectRasi
                    )
                }

                KundaliChartStyle.EAST_INDIAN -> {
                    EastIndianChartCanvas(
                        chartTitle = chartTitle,
                        placeSubtitle = placeSubtitle,
                        dateTimeSubtitle = dateTimeSubtitle,
                        lagnaRasi = lagnaRasi,
                        houseMap = houseMap,
                        selectedRasiNumber = selectedRasiNumber,
                        primaryGold = primaryGold,
                        brightGold = brightGold,
                        secondaryTeal = secondaryTeal,
                        onSurfaceColor = onSurfaceColor,
                        mutedColor = mutedColor,
                        zodiacRingAngle = zodiacRingAngle,
                        particlePhase = particlePhase,
                        sacredPulse = sacredPulse,
                        lineDrawProgress = lineDrawAnim.value,
                        planetRevealProgress = planetRevealAnim.value,
                        parallaxOffset = parallaxOffset,
                        isCompact = isCompact,
                        onSelectRasi = onSelectRasi
                    )
                }

                KundaliChartStyle.CELESTIAL_3D_ORRERY -> {
                    Celestial3DOrreryChartCanvas(
                        chartTitle = chartTitle,
                        placeSubtitle = placeSubtitle,
                        lagnaRasi = lagnaRasi,
                        houseMap = houseMap,
                        selectedRasiNumber = selectedRasiNumber,
                        primaryGold = primaryGold,
                        brightGold = brightGold,
                        secondaryTeal = secondaryTeal,
                        tertiaryAmber = tertiaryAmber,
                        onSurfaceColor = onSurfaceColor,
                        zodiacRingAngle = zodiacRingAngle,
                        particlePhase = particlePhase,
                        sacredPulse = sacredPulse,
                        lineDrawProgress = lineDrawAnim.value,
                        planetRevealProgress = planetRevealAnim.value,
                        parallaxOffset = parallaxOffset,
                        isCompact = isCompact,
                        onSelectRasi = onSelectRasi
                    )
                }
            }

            // Dynamic 3D Specular Light Sheen Overlay reacting to touch tilt
            if (is3DPerspectiveEnabled) {
                Canvas(modifier = Modifier.fillMaxSize()) {
                    val sheenX = size.width * (0.5f + (animatedRotY / 36f))
                    val sheenY = size.height * (0.38f - (animatedRotX / 36f))
                    drawCircle(
                        brush = Brush.radialGradient(
                            colors = listOf(
                                Color.White.copy(alpha = if (isCompact) 0.03f else 0.065f),
                                primaryGold.copy(alpha = 0.025f),
                                Color.Transparent
                            ),
                            center = Offset(sheenX, sheenY),
                            radius = size.width * 0.62f
                        ),
                        radius = size.width * 0.62f,
                        center = Offset(sheenX, sheenY)
                    )
                }
            }
        }
    }
}

/**
 * Draws a faint sacred-geometry Sri Yantra & 16-petal lotus mandala behind the chart
 * with subtle 3D parallax displacement.
 */
private fun DrawScope.drawSacredGeometryMandala(
    center: Offset,
    maxRadius: Float,
    primaryGold: Color,
    secondaryTeal: Color,
    rotationDeg: Float,
    sacredPulse: Float
) {
    // Soft ambient cosmic gold core glow
    drawCircle(
        brush = Brush.radialGradient(
            colors = listOf(
                primaryGold.copy(alpha = 0.14f * sacredPulse),
                secondaryTeal.copy(alpha = 0.05f),
                Color.Transparent
            ),
            center = center,
            radius = maxRadius * 0.92f
        ),
        radius = maxRadius * 0.92f,
        center = center
    )

    // Concentric sacred geometry circles
    val ringFractions = listOf(0.22f, 0.36f, 0.52f, 0.68f, 0.84f)
    ringFractions.forEachIndexed { idx, frac ->
        drawCircle(
            color = primaryGold.copy(alpha = if (idx % 2 == 0) 0.09f else 0.06f),
            radius = maxRadius * frac,
            center = center,
            style = Stroke(width = 1.1f)
        )
    }

    // 16-Fold Sacred Lotus Petal Mandala
    rotate(degrees = rotationDeg * 0.25f, pivot = center) {
        val lotusPath = Path()
        val petalCount = 16
        val innerR = maxRadius * 0.22f
        val outerR = maxRadius * 0.66f
        val ctrlR = maxRadius * 0.52f
        for (i in 0 until petalCount) {
            val a1 = (i * 2.0 * PI) / petalCount
            val aMid = ((i + 0.5) * 2.0 * PI) / petalCount
            val a2 = ((i + 1.0) * 2.0 * PI) / petalCount
            val aCtrl1 = ((i + 0.22) * 2.0 * PI) / petalCount
            val aCtrl2 = ((i + 0.78) * 2.0 * PI) / petalCount

            val sx = center.x + (innerR * cos(a1)).toFloat()
            val sy = center.y + (innerR * sin(a1)).toFloat()
            val tx = center.x + (outerR * cos(aMid)).toFloat()
            val ty = center.y + (outerR * sin(aMid)).toFloat()
            val ex = center.x + (innerR * cos(a2)).toFloat()
            val ey = center.y + (innerR * sin(a2)).toFloat()

            lotusPath.moveTo(sx, sy)
            lotusPath.quadraticTo(
                center.x + (ctrlR * cos(aCtrl1)).toFloat(),
                center.y + (ctrlR * sin(aCtrl1)).toFloat(),
                tx,
                ty
            )
            lotusPath.quadraticTo(
                center.x + (ctrlR * cos(aCtrl2)).toFloat(),
                center.y + (ctrlR * sin(aCtrl2)).toFloat(),
                ex,
                ey
            )
        }
        drawPath(
            path = lotusPath,
            color = primaryGold.copy(alpha = 0.085f),
            style = Stroke(width = 1.2f)
        )
    }

    // Interlocking Sri Yantra Sacred Star Triangles (Shiva-Shakti Shatkona)
    rotate(degrees = -rotationDeg * 0.18f, pivot = center) {
        val triR = maxRadius * 0.52f
        for (offsetDeg in listOf(0f, 60f, 30f, 90f)) {
            val triPath = Path()
            for (k in 0..2) {
                val rad = Math.toRadians((offsetDeg + k * 120f).toDouble())
                val px = center.x + (triR * cos(rad)).toFloat()
                val py = center.y + (triR * sin(rad)).toFloat()
                if (k == 0) triPath.moveTo(px, py) else triPath.lineTo(px, py)
            }
            triPath.close()
            drawPath(
                path = triPath,
                color = primaryGold.copy(alpha = 0.075f),
                style = Stroke(width = 1.1f)
            )
        }
    }
}

/**
 * Draws the slowly rotating decorative outer zodiac ring with 12 zodiac symbols
 * and fine degree tick marks.
 */
private fun DrawScope.drawRotatingOuterZodiacRing(
    center: Offset,
    outerRadius: Float,
    innerRadius: Float,
    rotationDeg: Float,
    primaryGold: Color,
    brightGold: Color,
    isCompact: Boolean
) {
    // Outer ring background band
    drawCircle(
        color = primaryGold.copy(alpha = 0.35f),
        radius = outerRadius,
        center = center,
        style = Stroke(width = if (isCompact) 1.2f else 1.8f)
    )
    drawCircle(
        color = primaryGold.copy(alpha = 0.25f),
        radius = innerRadius,
        center = center,
        style = Stroke(width = 1.1f)
    )

    rotate(degrees = rotationDeg, pivot = center) {
        // 120 fine tick marks (every 3 degrees)
        for (deg in 0 until 360 step 3) {
            val rad = Math.toRadians(deg.toDouble())
            val isMajor = deg % 30 == 0
            val isMedium = deg % 15 == 0
            val tickStart = when {
                isMajor -> innerRadius
                isMedium -> innerRadius + (outerRadius - innerRadius) * 0.35f
                else -> outerRadius - (outerRadius - innerRadius) * 0.28f
            }
            val tickAlpha = when {
                isMajor -> 0.72f
                isMedium -> 0.45f
                else -> 0.26f
            }
            drawLine(
                color = primaryGold.copy(alpha = tickAlpha),
                start = Offset(
                    center.x + (tickStart * cos(rad)).toFloat(),
                    center.y + (tickStart * sin(rad)).toFloat()
                ),
                end = Offset(
                    center.x + (outerRadius * cos(rad)).toFloat(),
                    center.y + (outerRadius * sin(rad)).toFloat()
                ),
                strokeWidth = if (isMajor) 1.8f else 1.0f
            )
        }
    }

    // Draw 12 Zodiac Symbols upright along the rotating ring
    val midRadius = (outerRadius + innerRadius) * 0.5f
    val glyphPaint = Paint(Paint.ANTI_ALIAS_FLAG).apply {
        color = brightGold.toArgb()
        textSize = (outerRadius - innerRadius) * (if (isCompact) 0.70f else 0.66f)
        textAlign = Paint.Align.CENTER
        typeface = Typeface.create(Typeface.SERIF, Typeface.BOLD)
    }

    ZODIAC_RING_GLYPHS.forEachIndexed { idx, glyph ->
        val angleDeg = rotationDeg + idx * 30f + 15f
        val rad = Math.toRadians(angleDeg.toDouble())
        val gx = center.x + (midRadius * cos(rad)).toFloat()
        val gy = center.y + (midRadius * sin(rad)).toFloat()

        val badgeR = (outerRadius - innerRadius) * 0.44f
        drawCircle(
            color = Color(0xFF0B102B).copy(alpha = 0.88f),
            radius = badgeR,
            center = Offset(gx, gy)
        )
        drawCircle(
            color = primaryGold.copy(alpha = 0.55f),
            radius = badgeR,
            center = Offset(gx, gy),
            style = Stroke(width = 1.0f)
        )

        val fontMetrics = glyphPaint.fontMetrics
        val textOffsetY = -(fontMetrics.ascent + fontMetrics.descent) / 2f
        drawContext.canvas.nativeCanvas.drawText(
            glyph,
            gx,
            gy + textOffsetY,
            glyphPaint
        )
    }
}

/**
 * Draws a glowing SVG-style gold line segment with animated progress (0f..1f),
 * featuring a soft outer golden halo, warm gold mid-stroke, and razor-sharp bright gold core.
 */
private fun DrawScope.drawGlowingGoldSegment(
    start: Offset,
    end: Offset,
    progress: Float,
    primaryGold: Color,
    brightGold: Color,
    coreWidth: Float,
    glowScale: Float = 1f
) {
    val clamped = progress.coerceIn(0f, 1f)
    if (clamped <= 0.001f) return
    val currentEnd = Offset(
        start.x + (end.x - start.x) * clamped,
        start.y + (end.y - start.y) * clamped
    )

    // 1. Soft wide outer golden glow
    drawLine(
        color = primaryGold.copy(alpha = 0.15f * glowScale),
        start = start,
        end = currentEnd,
        strokeWidth = coreWidth * 4.2f,
        cap = StrokeCap.Round
    )
    // 2. Warm metallic gold mid glow
    drawLine(
        color = primaryGold.copy(alpha = 0.38f * glowScale),
        start = start,
        end = currentEnd,
        strokeWidth = coreWidth * 2.1f,
        cap = StrokeCap.Round
    )
    // 3. Crisp bright gold SVG core line
    drawLine(
        brush = Brush.linearGradient(
            colors = listOf(primaryGold, brightGold, primaryGold),
            start = start,
            end = currentEnd
        ),
        start = start,
        end = currentEnd,
        strokeWidth = coreWidth,
        cap = StrokeCap.Round
    )
}

/**
 * Draws soft floating golden particles around the Lagna house and a gentle pulse at the center.
 */
private fun DrawScope.drawLagnaParticlesAndCenterPulse(
    lagnaCenter: Offset,
    lagnaSpreadRadius: Float,
    chartCenter: Offset,
    particlePhaseDeg: Float,
    sacredPulse: Float,
    primaryGold: Color,
    brightGold: Color,
    isCompact: Boolean
) {
    // 1. Gentle breathing pulse at the sacred center (Brahmasthana)
    val pulseRadius = lagnaSpreadRadius * 0.42f * sacredPulse
    drawCircle(
        brush = Brush.radialGradient(
            colors = listOf(
                brightGold.copy(alpha = 0.34f * sacredPulse),
                primaryGold.copy(alpha = 0.14f),
                Color.Transparent
            ),
            center = chartCenter,
            radius = pulseRadius
        ),
        radius = pulseRadius,
        center = chartCenter
    )
    drawCircle(
        color = brightGold.copy(alpha = 0.85f),
        radius = if (isCompact) 2.5f else 3.8f,
        center = chartCenter
    )
    drawCircle(
        color = primaryGold.copy(alpha = 0.55f),
        radius = (if (isCompact) 5.5f else 8.5f) * sacredPulse,
        center = chartCenter,
        style = Stroke(width = 1.2f)
    )

    // 2. Soft golden particles floating & twinkling around the Lagna house
    val particleCount = if (isCompact) 8 else 14
    val basePhaseRad = Math.toRadians(particlePhaseDeg.toDouble())
    for (i in 0 until particleCount) {
        val seedAngle = (i * (360.0 / particleCount)) + (sin(basePhaseRad + i) * 18.0)
        val angleRad = Math.toRadians(seedAngle)
        val radialWave = 0.32f + 0.62f * ((sin(basePhaseRad * 1.4 + i * 1.7) + 1.0) / 2.0).toFloat()
        val dist = lagnaSpreadRadius * radialWave
        val px = lagnaCenter.x + (dist * cos(angleRad)).toFloat()
        val py = lagnaCenter.y + (dist * 0.72f * sin(angleRad)).toFloat()

        val twinkle = (0.35f + 0.65f * ((cos(basePhaseRad * 2.0 + i * 1.3) + 1.0) / 2.0)).toFloat()
        val pRadius = (if (isCompact) 1.8f else 2.8f) * (0.7f + 0.5f * twinkle)

        // Soft golden particle halo
        drawCircle(
            brush = Brush.radialGradient(
                colors = listOf(
                    brightGold.copy(alpha = 0.55f * twinkle),
                    primaryGold.copy(alpha = 0.18f * twinkle),
                    Color.Transparent
                ),
                center = Offset(px, py),
                radius = pRadius * 3.0f
            ),
            radius = pRadius * 3.0f,
            center = Offset(px, py)
        )
        // Bright golden core
        drawCircle(
            color = brightGold.copy(alpha = (0.65f + 0.35f * twinkle).coerceIn(0f, 1f)),
            radius = pRadius,
            center = Offset(px, py)
        )
    }
}

/**
 * Draws atiny sign number badge in a house corner with a crisp circular golden ring.
 */
private fun DrawScope.drawCornerSignNumberBadge(
    signNumber: Int,
    position: Offset,
    badgeRadius: Float,
    isLagna: Boolean,
    isSelected: Boolean,
    primaryGold: Color,
    brightGold: Color
) {
    drawCircle(
        color = if (isLagna || isSelected) Color(0xFF231C0D) else Color(0xFF0A0F26).copy(alpha = 0.90f),
        radius = badgeRadius,
        center = position
    )
    drawCircle(
        color = if (isLagna || isSelected) brightGold else primaryGold.copy(alpha = 0.65f),
        radius = badgeRadius,
        center = position,
        style = Stroke(width = if (isLagna || isSelected) 1.6f else 1.1f)
    )

    val numPaint = Paint(Paint.ANTI_ALIAS_FLAG).apply {
        color = (if (isLagna || isSelected) brightGold else primaryGold).toArgb()
        textSize = badgeRadius * 1.18f
        textAlign = Paint.Align.CENTER
        typeface = Typeface.create(Typeface.MONOSPACE, Typeface.BOLD)
    }
    val fm = numPaint.fontMetrics
    val textY = position.y - (fm.ascent + fm.descent) / 2f
    drawContext.canvas.nativeCanvas.drawText(
        signNumber.toString(),
        position.x,
        textY,
        numPaint
    )
}

/**
 * Draws a polished circular planet badge:
 * - Soft colored outer glow
 * - 3D radial gradient orb in its own planetary color
 * - Thin metallic ring border
 * - Crisp planet code inside the orb
 * - "R" badge on the top-right rim when retrograde
 * - Small degree label directly under the planet badge
 */
private fun DrawScope.drawPolishedPlanetBadge(
    graha: GrahaPosition,
    center: Offset,
    orbRadius: Float,
    revealAlpha: Float,
    revealScale: Float,
    primaryGold: Color,
    brightGold: Color,
    isCompact: Boolean,
    showDegree: Boolean = true
) {
    if (revealAlpha <= 0.01f) return
    val r = orbRadius * revealScale.coerceIn(0.2f, 1.15f)
    val alpha = revealAlpha.coerceIn(0f, 1f)
    val palette = resolvePlanetOrbPalette(graha.id, graha.shortLabel)

    // 1. Soft colored outer glow around the planet orb
    drawCircle(
        brush = Brush.radialGradient(
            colors = listOf(
                palette.primary.copy(alpha = 0.45f * alpha),
                palette.ringColor.copy(alpha = 0.16f * alpha),
                Color.Transparent
            ),
            center = center,
            radius = r * 1.85f
        ),
        radius = r * 1.85f,
        center = center
    )

    // 2. Subtle drop shadow for 3D elevation
    drawCircle(
        color = Color.Black.copy(alpha = 0.50f * alpha),
        radius = r,
        center = Offset(center.x + r * 0.10f, center.y + r * 0.14f)
    )

    // 3. 3D Gradient Orb Body (lit from top-left)
    drawCircle(
        brush = Brush.radialGradient(
            colors = listOf(
                palette.highlight.copy(alpha = alpha),
                palette.primary.copy(alpha = alpha),
                palette.deepCore.copy(alpha = alpha)
            ),
            center = Offset(center.x - r * 0.30f, center.y - r * 0.32f),
            radius = r * 1.38f
        ),
        radius = r,
        center = center
    )

    // 4. Thin polished outer ring around the planet badge
    drawCircle(
        brush = Brush.linearGradient(
            colors = listOf(
                brightGold.copy(alpha = 0.95f * alpha),
                palette.ringColor.copy(alpha = 0.85f * alpha),
                primaryGold.copy(alpha = 0.90f * alpha)
            ),
            start = Offset(center.x - r, center.y - r),
            end = Offset(center.x + r, center.y + r)
        ),
        radius = r,
        center = center,
        style = Stroke(width = (r * 0.13f).coerceIn(1.2f, 2.4f))
    )

    // 5. Crisp Planet Label inside the orb
    val labelPaint = Paint(Paint.ANTI_ALIAS_FLAG).apply {
        color = palette.textColor.copy(alpha = alpha).toArgb()
        textSize = r * 0.92f
        textAlign = Paint.Align.CENTER
        typeface = Typeface.create(Typeface.DEFAULT, Typeface.BOLD)
        setShadowLayer(2.5f, 0f, 1.2f, android.graphics.Color.argb((180 * alpha).toInt(), 0, 0, 0))
    }
    val lfm = labelPaint.fontMetrics
    val labelY = center.y - (lfm.ascent + lfm.descent) / 2f
    drawContext.canvas.nativeCanvas.drawText(
        graha.shortLabel,
        center.x,
        labelY,
        labelPaint
    )

    // 6. Retrograde "R" micro-badge on top-right of the planet orb
    val isRetro = graha.isRetrograde && graha.id.lowercase() !in setOf("sun", "moon", "lagna")
    if (isRetro) {
        val retroR = (r * 0.42f).coerceAtLeast(5.5f)
        val retroCenter = Offset(center.x + r * 0.74f, center.y - r * 0.72f)
        drawCircle(
            color = Color(0xFF7F1D1D).copy(alpha = alpha),
            radius = retroR,
            center = retroCenter
        )
        drawCircle(
            color = brightGold.copy(alpha = alpha),
            radius = retroR,
            center = retroCenter,
            style = Stroke(width = 1.1f)
        )
        val retroPaint = Paint(Paint.ANTI_ALIAS_FLAG).apply {
            color = brightGold.copy(alpha = alpha).toArgb()
            textSize = retroR * 1.32f
            textAlign = Paint.Align.CENTER
            typeface = Typeface.create(Typeface.DEFAULT, Typeface.BOLD)
        }
        val rfm = retroPaint.fontMetrics
        drawContext.canvas.nativeCanvas.drawText(
            "R",
            retroCenter.x,
            retroCenter.y - (rfm.ascent + rfm.descent) / 2f,
            retroPaint
        )
    }

    // 7. Small degree label directly under each planet badge
    if (showDegree && !isCompact && graha.degreeInSign != null) {
        val degText = String.format(java.util.Locale.US, "%.1f°", graha.degreeInSign)

        val pillW = r * 2.15f
        val pillH = r * 0.72f
        val pillTop = center.y + r * 1.06f
        drawRoundRect(
            color = Color(0xFF070B1E).copy(alpha = 0.86f * alpha),
            topLeft = Offset(center.x - pillW / 2f, pillTop),
            size = Size(pillW, pillH),
            cornerRadius = CornerRadius(pillH / 2f, pillH / 2f)
        )
        drawRoundRect(
            color = palette.ringColor.copy(alpha = 0.45f * alpha),
            topLeft = Offset(center.x - pillW / 2f, pillTop),
            size = Size(pillW, pillH),
            cornerRadius = CornerRadius(pillH / 2f, pillH / 2f),
            style = Stroke(width = 0.9f)
        )

        val degPaint = Paint(Paint.ANTI_ALIAS_FLAG).apply {
            color = brightGold.copy(alpha = 0.95f * alpha).toArgb()
            textSize = r * 0.54f
            textAlign = Paint.Align.CENTER
            typeface = Typeface.create(Typeface.MONOSPACE, Typeface.BOLD)
        }
        val dfm = degPaint.fontMetrics
        val degBaseline = pillTop + pillH / 2f - (dfm.ascent + dfm.descent) / 2f
        drawContext.canvas.nativeCanvas.drawText(
            degText,
            center.x,
            degBaseline,
            degPaint
        )
    }
}

@Composable
private fun NorthIndianChartCanvas(
    chartTitle: String,
    lagnaRasi: RasiInfo,
    houseMap: Map<Int, List<GrahaPosition>>,
    selectedRasiNumber: Int?,
    primaryGold: Color,
    brightGold: Color,
    secondaryTeal: Color,
    zodiacRingAngle: Float,
    particlePhase: Float,
    sacredPulse: Float,
    lineDrawProgress: Float,
    planetRevealProgress: Float,
    parallaxOffset: Offset,
    isCompact: Boolean,
    onSelectRasi: (Int) -> Unit
) {
    // Normalized centroids inside the inner chart square [0..1, 0..1]
    val houseCentroids = remember {
        listOf(
            Offset(0.50f, 0.23f), // House 1 (Top center diamond - Lagna)
            Offset(0.25f, 0.10f), // House 2 (Top-left upper triangle)
            Offset(0.10f, 0.25f), // House 3 (Top-left lower triangle)
            Offset(0.23f, 0.50f), // House 4 (Left center diamond)
            Offset(0.10f, 0.75f), // House 5 (Bottom-left upper triangle)
            Offset(0.25f, 0.90f), // House 6 (Bottom-left lower triangle)
            Offset(0.50f, 0.77f), // House 7 (Bottom center diamond)
            Offset(0.75f, 0.90f), // House 8 (Bottom-right lower triangle)
            Offset(0.90f, 0.75f), // House 9 (Bottom-right upper triangle)
            Offset(0.77f, 0.50f), // House 10 (Right center diamond)
            Offset(0.90f, 0.25f), // House 11 (Top-right lower triangle)
            Offset(0.75f, 0.10f)  // House 12 (Top-right upper triangle)
        )
    }

    // Tiny sign number positions tucked neatly into each house's inner corner apex
    val cornerSignOffsets = remember {
        listOf(
            Offset(0.50f, 0.435f), // H1 bottom apex
            Offset(0.25f, 0.205f), // H2 bottom apex
            Offset(0.205f, 0.25f), // H3 right apex
            Offset(0.435f, 0.50f), // H4 right apex
            Offset(0.205f, 0.75f), // H5 right apex
            Offset(0.25f, 0.795f), // H6 top apex
            Offset(0.50f, 0.565f), // H7 top apex
            Offset(0.75f, 0.795f), // H8 top apex
            Offset(0.795f, 0.75f), // H9 left apex
            Offset(0.565f, 0.50f), // H10 left apex
            Offset(0.795f, 0.25f), // H11 left apex
            Offset(0.75f, 0.205f)  // H12 bottom apex
        )
    }

    // Normalized vertices for all 12 North Indian houses
    val housePolygons = remember {
        listOf(
            // H1: Top diamond
            listOf(Offset(0.5f, 0f), Offset(0.75f, 0.25f), Offset(0.5f, 0.5f), Offset(0.25f, 0.25f)),
            // H2: Top-left upper triangle
            listOf(Offset(0f, 0f), Offset(0.5f, 0f), Offset(0.25f, 0.25f)),
            // H3: Top-left lower triangle
            listOf(Offset(0f, 0f), Offset(0.25f, 0.25f), Offset(0f, 0.5f)),
            // H4: Left diamond
            listOf(Offset(0f, 0.5f), Offset(0.25f, 0.25f), Offset(0.5f, 0.5f), Offset(0.25f, 0.75f)),
            // H5: Bottom-left upper triangle
            listOf(Offset(0f, 0.5f), Offset(0.25f, 0.75f), Offset(0f, 1f)),
            // H6: Bottom-left lower triangle
            listOf(Offset(0f, 1f), Offset(0.25f, 0.75f), Offset(0.5f, 1f)),
            // H7: Bottom diamond
            listOf(Offset(0.5f, 0.5f), Offset(0.75f, 0.75f), Offset(0.5f, 1f), Offset(0.25f, 0.75f)),
            // H8: Bottom-right lower triangle
            listOf(Offset(0.5f, 1f), Offset(0.75f, 0.75f), Offset(1f, 1f)),
            // H9: Bottom-right upper triangle
            listOf(Offset(1f, 1f), Offset(0.75f, 0.75f), Offset(1f, 0.5f)),
            // H10: Right diamond
            listOf(Offset(0.5f, 0.5f), Offset(0.75f, 0.25f), Offset(1f, 0.5f), Offset(0.75f, 0.75f)),
            // H11: Top-right lower triangle
            listOf(Offset(1f, 0.5f), Offset(0.75f, 0.25f), Offset(1f, 0f)),
            // H12: Top-right upper triangle
            listOf(Offset(0.5f, 0f), Offset(1f, 0f), Offset(0.75f, 0.25f))
        )
    }

    Canvas(
        modifier = Modifier
            .fillMaxSize()
            .pointerInput(lagnaRasi) {
                detectTapGestures { tap ->
                    val margin = size.width * 0.068f
                    val chartSize = size.width - margin * 2f
                    val normX = ((tap.x - margin) / chartSize).coerceIn(0f, 1f)
                    val normY = ((tap.y - margin) / chartSize).coerceIn(0f, 1f)
                    val nearestHouseIdx = houseCentroids.indices.minByOrNull { idx ->
                        val c = houseCentroids[idx]
                        val dx = normX - c.x
                        val dy = normY - c.y
                        dx * dx + dy * dy
                    } ?: 0
                    val rasiNum = ((lagnaRasi.number - 1 + nearestHouseIdx).mod(12)) + 1
                    onSelectRasi(rasiNum)
                }
            }
    ) {
        val w = size.width
        val h = size.height
        val center = Offset(w / 2f, h / 2f)
        val maxR = min(w, h) * 0.492f

        // 1. Decorative slowly rotating outer zodiac ring with 12 zodiac symbols & fine ticks
        drawRotatingOuterZodiacRing(
            center = Offset(center.x + parallaxOffset.x * 0.35f, center.y + parallaxOffset.y * 0.35f),
            outerRadius = maxR,
            innerRadius = maxR * 0.905f,
            rotationDeg = zodiacRingAngle,
            primaryGold = primaryGold,
            brightGold = brightGold,
            isCompact = isCompact
        )

        // Chart square bounds (large and crisp on phone screens, framed inside the corner arcs of the zodiac ring)
        val inset = w * (if (isCompact) 0.062f else 0.068f)
        val left = inset
        val top = inset
        val right = w - inset
        val bottom = h - inset
        val cw = right - left
        val ch = bottom - top

        // Rich cosmic backdrop inside the chart square so the diamond houses pop
        drawRect(
            brush = Brush.radialGradient(
                colors = listOf(
                    Color(0xFF141B3D).copy(alpha = 0.94f),
                    Color(0xFF0A0F26).copy(alpha = 0.97f),
                    Color(0xFF060919).copy(alpha = 0.99f)
                ),
                center = center,
                radius = cw * 0.72f
            ),
            topLeft = Offset(left, top),
            size = Size(cw, ch)
        )

        // 2. Faint Sacred-Geometry Lotus & Sri Yantra Mandala behind the chart
        drawSacredGeometryMandala(
            center = Offset(center.x + parallaxOffset.x * 0.6f, center.y + parallaxOffset.y * 0.6f),
            maxRadius = cw * 0.48f,
            primaryGold = primaryGold,
            secondaryTeal = secondaryTeal,
            rotationDeg = zodiacRingAngle,
            sacredPulse = sacredPulse
        )

        // 3. Subtle gradient fill and inner shadow for each of the 12 houses, with Lagna glowing brighter
        housePolygons.forEachIndexed { houseIdx, normVerts ->
            val rasiNum = ((lagnaRasi.number - 1 + houseIdx).mod(12)) + 1
            val isLagna = houseIdx == 0
            val isSelected = rasiNum == selectedRasiNumber
            val isKendra = houseIdx in listOf(0, 3, 6, 9)
            val centroid = houseCentroids[houseIdx]
            val cx = left + centroid.x * cw
            val cy = top + centroid.y * ch

            val polyPath = Path().apply {
                normVerts.forEachIndexed { idx, pt ->
                    val px = left + pt.x * cw
                    val py = top + pt.y * ch
                    if (idx == 0) moveTo(px, py) else lineTo(px, py)
                }
                close()
            }

            // House gradient fill
            val houseBrush = when {
                isLagna -> Brush.radialGradient(
                    colors = listOf(
                        brightGold.copy(alpha = 0.30f * sacredPulse * lineDrawProgress),
                        primaryGold.copy(alpha = 0.18f * lineDrawProgress),
                        Color(0xFF1E1B3A).copy(alpha = 0.35f * lineDrawProgress)
                    ),
                    center = Offset(cx, cy),
                    radius = cw * 0.28f
                )
                isSelected -> Brush.radialGradient(
                    colors = listOf(
                        primaryGold.copy(alpha = 0.28f * sacredPulse),
                        secondaryTeal.copy(alpha = 0.14f),
                        Color(0xFF141B38).copy(alpha = 0.30f)
                    ),
                    center = Offset(cx, cy),
                    radius = cw * 0.25f
                )
                isKendra -> Brush.radialGradient(
                    colors = listOf(
                        primaryGold.copy(alpha = 0.08f * lineDrawProgress),
                        Color(0xFF121836).copy(alpha = 0.24f * lineDrawProgress),
                        Color(0xFF070B1E).copy(alpha = 0.42f * lineDrawProgress)
                    ),
                    center = Offset(cx, cy),
                    radius = cw * 0.26f
                )
                else -> Brush.linearGradient(
                    colors = listOf(
                        Color(0xFF161E42).copy(alpha = 0.22f * lineDrawProgress),
                        Color(0xFF060918).copy(alpha = 0.48f * lineDrawProgress)
                    ),
                    start = Offset(cx - cw * 0.12f, cy - ch * 0.12f),
                    end = Offset(cx + cw * 0.12f, cy + ch * 0.12f)
                )
            }
            drawPath(path = polyPath, brush = houseBrush)

            // Inner shadow & subtle inner bevel inside each house polygon
            clipPath(polyPath) {
                drawPath(
                    path = polyPath,
                    color = Color.Black.copy(alpha = 0.45f * lineDrawProgress),
                    style = Stroke(width = if (isCompact) 6f else 10f, join = StrokeJoin.Round)
                )
                drawPath(
                    path = polyPath,
                    color = if (isLagna || isSelected) {
                        brightGold.copy(alpha = 0.42f * lineDrawProgress)
                    } else {
                        primaryGold.copy(alpha = 0.14f * lineDrawProgress)
                    },
                    style = Stroke(width = if (isLagna) 3.2f else 1.8f, join = StrokeJoin.Round)
                )
            }
        }

        // 4. Soft golden particles around the Lagna (House 1) and gentle pulse on the center
        val lagnaCenter = Offset(left + 0.50f * cw, top + 0.23f * ch)
        drawLagnaParticlesAndCenterPulse(
            lagnaCenter = lagnaCenter,
            lagnaSpreadRadius = cw * 0.16f,
            chartCenter = center,
            particlePhaseDeg = particlePhase,
            sacredPulse = sacredPulse,
            primaryGold = primaryGold,
            brightGold = brightGold,
            isCompact = isCompact
        )

        // 5. Animate the chart drawing itself line by line in crisp glowing gold
        // Stage A (0.00 -> 0.35): Double-line outer border
        val borderProgress = (lineDrawProgress / 0.35f).coerceIn(0f, 1f)
        // Stage B (0.30 -> 0.65): Main diagonal lines
        val diagProgress = ((lineDrawProgress - 0.30f) / 0.35f).coerceIn(0f, 1f)
        // Stage C (0.60 -> 1.00): Inscribed central diamond lines
        val diamondProgress = ((lineDrawProgress - 0.60f) / 0.40f).coerceIn(0f, 1f)

        val mainStroke = if (isCompact) 1.7f else 2.3f
        val outerBorderGap = if (isCompact) 4.5f else 6.5f

        // Outer Double-Line Border: Outer frame
        val outerTopLeft = Offset(left - outerBorderGap, top - outerBorderGap)
        val outerTopRight = Offset(right + outerBorderGap, top - outerBorderGap)
        val outerBottomRight = Offset(right + outerBorderGap, bottom + outerBorderGap)
        val outerBottomLeft = Offset(left - outerBorderGap, bottom + outerBorderGap)

        drawGlowingGoldSegment(outerTopLeft, outerTopRight, borderProgress, primaryGold, brightGold, mainStroke * 0.78f, 0.75f)
        drawGlowingGoldSegment(outerTopRight, outerBottomRight, borderProgress, primaryGold, brightGold, mainStroke * 0.78f, 0.75f)
        drawGlowingGoldSegment(outerBottomRight, outerBottomLeft, borderProgress, primaryGold, brightGold, mainStroke * 0.78f, 0.75f)
        drawGlowingGoldSegment(outerBottomLeft, outerTopLeft, borderProgress, primaryGold, brightGold, mainStroke * 0.78f, 0.75f)

        // Outer Double-Line Border: Inner frame
        val pTL = Offset(left, top)
        val pTR = Offset(right, top)
        val pBR = Offset(right, bottom)
        val pBL = Offset(left, bottom)

        drawGlowingGoldSegment(pTL, pTR, borderProgress, primaryGold, brightGold, mainStroke)
        drawGlowingGoldSegment(pTR, pBR, borderProgress, primaryGold, brightGold, mainStroke)
        drawGlowingGoldSegment(pBR, pBL, borderProgress, primaryGold, brightGold, mainStroke)
        drawGlowingGoldSegment(pBL, pTL, borderProgress, primaryGold, brightGold, mainStroke)

        // Ornate corner diamond jewels on the double-line border
        if (borderProgress > 0.8f) {
            listOf(pTL, pTR, pBR, pBL).forEach { corner ->
                drawCircle(
                    color = brightGold.copy(alpha = 0.9f),
                    radius = if (isCompact) 2.2f else 3.2f,
                    center = corner
                )
            }
        }

        // Two main diagonals with soft outer glow
        drawGlowingGoldSegment(pTL, pBR, diagProgress, primaryGold, brightGold, mainStroke * 0.88f)
        drawGlowingGoldSegment(pTR, pBL, diagProgress, primaryGold, brightGold, mainStroke * 0.88f)

        // Inscribed central diamond (connecting midpoints of the 4 sides)
        val midTop = Offset(left + cw * 0.5f, top)
        val midRight = Offset(right, top + ch * 0.5f)
        val midBottom = Offset(left + cw * 0.5f, bottom)
        val midLeft = Offset(left, top + ch * 0.5f)

        drawGlowingGoldSegment(midTop, midRight, diamondProgress, primaryGold, brightGold, mainStroke * 1.05f, 1.15f)
        drawGlowingGoldSegment(midRight, midBottom, diamondProgress, primaryGold, brightGold, mainStroke * 1.05f, 1.15f)
        drawGlowingGoldSegment(midBottom, midLeft, diamondProgress, primaryGold, brightGold, mainStroke * 1.05f, 1.15f)
        drawGlowingGoldSegment(midLeft, midTop, diamondProgress, primaryGold, brightGold, mainStroke * 1.05f, 1.15f)

        // Extra luminous gold highlight along the Lagna (House 1) diamond border
        if (diamondProgress > 0.5f) {
            val lagnaGlowAlpha = ((diamondProgress - 0.5f) * 2f).coerceIn(0f, 1f)
            val qTR = Offset(left + cw * 0.75f, top + ch * 0.25f)
            val qBL = Offset(left + cw * 0.25f, top + ch * 0.25f)
            drawGlowingGoldSegment(midTop, qTR, lagnaGlowAlpha, primaryGold, brightGold, mainStroke * 1.15f, 1.35f)
            drawGlowingGoldSegment(qTR, center, lagnaGlowAlpha, primaryGold, brightGold, mainStroke * 1.15f, 1.35f)
            drawGlowingGoldSegment(center, qBL, lagnaGlowAlpha, primaryGold, brightGold, mainStroke * 1.15f, 1.35f)
            drawGlowingGoldSegment(qBL, midTop, lagnaGlowAlpha, primaryGold, brightGold, mainStroke * 1.15f, 1.35f)
        }

        // Crown "LAGNA" header inside House 1 top apex
        if (lineDrawProgress > 0.7f) {
            val lagnaHeaderPaint = Paint(Paint.ANTI_ALIAS_FLAG).apply {
                color = brightGold.toArgb()
                textSize = cw * (if (isCompact) 0.028f else 0.026f)
                textAlign = Paint.Align.CENTER
                typeface = Typeface.create(Typeface.SERIF, Typeface.BOLD)
            }
            drawContext.canvas.nativeCanvas.drawText(
                if (isCompact) "LAGNA" else "✦ LAGNA (${lagnaRasi.symbol}) ✦",
                left + cw * 0.50f,
                top + ch * 0.078f,
                lagnaHeaderPaint
            )
        }

        // 6. Tiny Sign Numbers in Each House Corner + Staggered Polished Circular Planet Badges
        // Count total planets to stagger their fade-in one by one
        val allHousePlanets = (0 until 12).map { houseIdx ->
            val rasiNum = ((lagnaRasi.number - 1 + houseIdx).mod(12)) + 1
            houseMap[rasiNum].orEmpty().filter { it.id != "lagna" }
        }
        val totalPlanetCount = allHousePlanets.sumOf { it.size }.coerceAtLeast(1)
        var globalPlanetCounter = 0

        val floatRad = Math.toRadians((particlePhase * 2f).toDouble())

        for (houseIdx in 0 until 12) {
            val rasiNum = ((lagnaRasi.number - 1 + houseIdx).mod(12)) + 1
            val isLagna = houseIdx == 0
            val isSelected = rasiNum == selectedRasiNumber
            val isKendra = houseIdx in listOf(0, 3, 6, 9)

            // Draw tiny sign number badge in each house's designated inner corner
            if (lineDrawProgress > 0.65f) {
                val cornerOffset = cornerSignOffsets[houseIdx]
                val signBadgeR = cw * (if (isCompact) 0.022f else 0.020f)
                drawCornerSignNumberBadge(
                    signNumber = rasiNum,
                    position = Offset(left + cornerOffset.x * cw, top + cornerOffset.y * ch),
                    badgeRadius = signBadgeR,
                    isLagna = isLagna,
                    isSelected = isSelected,
                    primaryGold = primaryGold,
                    brightGold = brightGold
                )
            }

            // Draw polished circular planet badges in this house
            val occupants = allHousePlanets[houseIdx]
            if (occupants.isNotEmpty()) {
                val centroid = houseCentroids[houseIdx]
                val maxPerRow = when {
                    occupants.size == 1 -> 1
                    isKendra && occupants.size >= 3 -> 3
                    else -> 2
                }
                val rows = occupants.chunked(maxPerRow)

                val baseOrbRadius = when {
                    occupants.size == 1 -> cw * (if (isCompact) 0.036f else 0.034f)
                    occupants.size == 2 -> cw * (if (isCompact) 0.031f else 0.029f)
                    occupants.size <= 4 -> cw * (if (isCompact) 0.026f else 0.025f)
                    else -> cw * 0.021f
                }

                val colSpacing = baseOrbRadius * (if (occupants.size == 1) 2.2f else 2.45f)
                val rowSpacing = baseOrbRadius * (if (isCompact) 2.35f else 2.85f)
                val verticalShift = if (isLagna) ch * 0.015f else 0f
                val startY = top + centroid.y * ch + verticalShift - ((rows.size - 1) * rowSpacing / 2f)

                rows.forEachIndexed { rIdx, rowPlanets ->
                    val rowY = startY + rIdx * rowSpacing
                    val startX = left + centroid.x * cw - ((rowPlanets.size - 1) * colSpacing / 2f)

                    rowPlanets.forEachIndexed { cIdx, graha ->
                        val pOrder = globalPlanetCounter++
                        val staggerStart = (pOrder.toFloat() / (totalPlanetCount + 2f)) * 0.65f
                        val individualProgress = ((planetRevealProgress - staggerStart) / 0.35f).coerceIn(0f, 1f)

                        val gentleBobY = (sin(floatRad + pOrder * 1.1) * (if (isCompact) 1.0f else 2.0f)).toFloat()
                        val badgeCenter = Offset(
                            x = startX + cIdx * colSpacing,
                            y = rowY + gentleBobY
                        )

                        drawPolishedPlanetBadge(
                            graha = graha,
                            center = badgeCenter,
                            orbRadius = baseOrbRadius,
                            revealAlpha = individualProgress,
                            revealScale = 0.55f + 0.45f * individualProgress,
                            primaryGold = primaryGold,
                            brightGold = brightGold,
                            isCompact = isCompact,
                            showDegree = occupants.size <= 5
                        )
                    }
                }
            }
        }
    }
}

@Composable
private fun SouthIndianChartCanvas(
    chartTitle: String,
    placeSubtitle: String,
    dateTimeSubtitle: String,
    lagnaRasi: RasiInfo,
    houseMap: Map<Int, List<GrahaPosition>>,
    selectedRasiNumber: Int?,
    primaryGold: Color,
    brightGold: Color,
    secondaryTeal: Color,
    tertiaryAmber: Color,
    onSurfaceColor: Color,
    mutedColor: Color,
    zodiacRingAngle: Float,
    particlePhase: Float,
    sacredPulse: Float,
    lineDrawProgress: Float,
    planetRevealProgress: Float,
    parallaxOffset: Offset,
    isCompact: Boolean,
    onSelectRasi: (Int) -> Unit
) {
    Canvas(
        modifier = Modifier
            .fillMaxSize()
            .pointerInput(lagnaRasi) {
                detectTapGestures { offset ->
                    val inset = size.width * 0.06f
                    val gridW = size.width - inset * 2f
                    val gridH = size.height - inset * 2f
                    val cellW = gridW / 4f
                    val cellH = gridH / 4f
                    val col = ((offset.x - inset) / cellW).toInt().coerceIn(0, 3)
                    val row = ((offset.y - inset) / cellH).toInt().coerceIn(0, 3)
                    val match = SOUTH_INDIAN_CELLS.firstOrNull { it.first == row && it.second == col }
                    if (match != null) {
                        onSelectRasi(match.third)
                    }
                }
            }
    ) {
        val w = size.width
        val h = size.height
        val center = Offset(w / 2f, h / 2f)
        val maxR = min(w, h) * 0.492f

        // 1. Slowly rotating outer zodiac ring
        drawRotatingOuterZodiacRing(
            center = Offset(center.x + parallaxOffset.x * 0.35f, center.y + parallaxOffset.y * 0.35f),
            outerRadius = maxR,
            innerRadius = maxR * 0.905f,
            rotationDeg = zodiacRingAngle,
            primaryGold = primaryGold,
            brightGold = brightGold,
            isCompact = isCompact
        )

        val inset = w * (if (isCompact) 0.058f else 0.065f)
        val gridW = w - inset * 2f
        val gridH = h - inset * 2f
        val cellW = gridW / 4f
        val cellH = gridH / 4f

        // Rich dark backdrop inside the 4x4 grid
        drawRect(
            brush = Brush.radialGradient(
                colors = listOf(
                    Color(0xFF141B3D).copy(alpha = 0.95f),
                    Color(0xFF070A1C).copy(alpha = 0.99f)
                ),
                center = center,
                radius = gridW * 0.7f
            ),
            topLeft = Offset(inset, inset),
            size = Size(gridW, gridH)
        )

        // 2. Sacred geometry mandala in the center Brahmasthana
        drawSacredGeometryMandala(
            center = Offset(center.x + parallaxOffset.x * 0.6f, center.y + parallaxOffset.y * 0.6f),
            maxRadius = cellW * 0.96f,
            primaryGold = primaryGold,
            secondaryTeal = secondaryTeal,
            rotationDeg = zodiacRingAngle,
            sacredPulse = sacredPulse
        )

        val allCellPlanets = SOUTH_INDIAN_CELLS.map { (_, _, rasiNum) ->
            houseMap[rasiNum].orEmpty().filter { it.id != "lagna" }
        }
        val totalPlanets = allCellPlanets.sumOf { it.size }.coerceAtLeast(1)
        var planetCounter = 0

        for ((cellIdx, cellTriple) in SOUTH_INDIAN_CELLS.withIndex()) {
            val (row, col, rasiNum) = cellTriple
            val left = inset + col * cellW
            val top = inset + row * cellH
            val isLagna = rasiNum == lagnaRasi.number
            val isSelected = rasiNum == selectedRasiNumber
            val occupants = allCellPlanets[cellIdx]

            // Cell subtle gradient fill
            drawRect(
                brush = when {
                    isLagna -> Brush.radialGradient(
                        colors = listOf(
                            brightGold.copy(alpha = 0.28f * sacredPulse * lineDrawProgress),
                            primaryGold.copy(alpha = 0.14f * lineDrawProgress),
                            Color(0xFF0A0F24).copy(alpha = 0.65f)
                        ),
                        center = Offset(left + cellW / 2f, top + cellH / 2f),
                        radius = cellW * 0.78f
                    )
                    isSelected -> Brush.radialGradient(
                        colors = listOf(
                            primaryGold.copy(alpha = 0.26f * sacredPulse),
                            secondaryTeal.copy(alpha = 0.12f),
                            Color(0xFF0A0F24).copy(alpha = 0.65f)
                        ),
                        center = Offset(left + cellW / 2f, top + cellH / 2f),
                        radius = cellW * 0.78f
                    )
                    else -> Brush.linearGradient(
                        colors = listOf(
                            Color(0xFF151C3D).copy(alpha = 0.35f * lineDrawProgress),
                            Color(0xFF070A1B).copy(alpha = 0.65f * lineDrawProgress)
                        ),
                        start = Offset(left, top),
                        end = Offset(left + cellW, top + cellH)
                    )
                },
                topLeft = Offset(left, top),
                size = Size(cellW, cellH)
            )

            // Inner shadow & glowing cell border
            drawRect(
                color = Color.Black.copy(alpha = 0.38f),
                topLeft = Offset(left + 2f, top + 2f),
                size = Size(cellW - 4f, cellH - 4f),
                style = Stroke(width = 3f)
            )
            drawRect(
                color = if (isLagna || isSelected) brightGold else primaryGold.copy(alpha = 0.62f * lineDrawProgress),
                topLeft = Offset(left, top),
                size = Size(cellW, cellH),
                style = Stroke(width = if (isLagna || isSelected) 2.4f else 1.4f)
            )

            if (isLagna) {
                val diag1 = cellW * 0.22f
                val diag2 = cellW * 0.29f
                drawGlowingGoldSegment(
                    start = Offset(left, top + diag1),
                    end = Offset(left + diag1, top),
                    progress = lineDrawProgress,
                    primaryGold = primaryGold,
                    brightGold = brightGold,
                    coreWidth = 2.0f
                )
                drawGlowingGoldSegment(
                    start = Offset(left, top + diag2),
                    end = Offset(left + diag2, top),
                    progress = lineDrawProgress,
                    primaryGold = primaryGold,
                    brightGold = brightGold,
                    coreWidth = 1.6f
                )

                drawLagnaParticlesAndCenterPulse(
                    lagnaCenter = Offset(left + cellW * 0.5f, top + cellH * 0.5f),
                    lagnaSpreadRadius = cellW * 0.42f,
                    chartCenter = center,
                    particlePhaseDeg = particlePhase,
                    sacredPulse = sacredPulse,
                    primaryGold = primaryGold,
                    brightGold = brightGold,
                    isCompact = isCompact
                )
            }

            // Tiny sign number in top-right corner of cell
            if (lineDrawProgress > 0.65f) {
                drawCornerSignNumberBadge(
                    signNumber = rasiNum,
                    position = Offset(left + cellW * 0.84f, top + cellH * 0.16f),
                    badgeRadius = cellW * 0.088f,
                    isLagna = isLagna,
                    isSelected = isSelected,
                    primaryGold = primaryGold,
                    brightGold = brightGold
                )
            }

            if (occupants.isNotEmpty()) {
                val cols = if (occupants.size == 1) 1 else 2
                val rows = (occupants.size + cols - 1) / cols
                val usableTop = top + cellH * 0.26f
                val usableH = cellH * 0.68f
                val rowH = usableH / rows.coerceAtLeast(1)
                val colW = cellW / cols
                val orbR = cellW * (if (occupants.size == 1) 0.16f else if (occupants.size <= 2) 0.135f else 0.11f)

                occupants.forEachIndexed { idx, graha ->
                    val rIdx = idx / cols
                    val cIdx = idx % cols
                    val px = left + (cIdx + 0.5f) * colW
                    val py = usableTop + (rIdx + 0.45f) * rowH

                    val pOrder = planetCounter++
                    val staggerStart = (pOrder.toFloat() / (totalPlanets + 2f)) * 0.65f
                    val individualProgress = ((planetRevealProgress - staggerStart) / 0.35f).coerceIn(0f, 1f)

                    drawPolishedPlanetBadge(
                        graha = graha,
                        center = Offset(px, py),
                        orbRadius = orbR,
                        revealAlpha = individualProgress,
                        revealScale = 0.55f + 0.45f * individualProgress,
                        primaryGold = primaryGold,
                        brightGold = brightGold,
                        isCompact = isCompact,
                        showDegree = occupants.size <= 4
                    )
                }
            }
        }

        // Double-line outer gold border around the 4x4 grid
        val gap = if (isCompact) 4f else 6f
        drawRect(
            color = primaryGold.copy(alpha = 0.65f * lineDrawProgress),
            topLeft = Offset(inset - gap, inset - gap),
            size = Size(gridW + gap * 2f, gridH + gap * 2f),
            style = Stroke(width = 1.5f)
        )
        drawRect(
            color = brightGold.copy(alpha = 0.92f * lineDrawProgress),
            topLeft = Offset(inset, inset),
            size = Size(gridW, gridH),
            style = Stroke(width = 2.4f)
        )

        // Center 2x2 Brahmasthana border & titles
        val cLeft = inset + cellW
        val cTop = inset + cellH
        val cW = cellW * 2f
        val cH = cellH * 2f
        drawRect(
            color = brightGold.copy(alpha = 0.85f * lineDrawProgress),
            topLeft = Offset(cLeft, cTop),
            size = Size(cW, cH),
            style = Stroke(width = 2.2f)
        )

        drawContext.canvas.nativeCanvas.apply {
            val titlePaint = Paint(Paint.ANTI_ALIAS_FLAG).apply {
                color = brightGold.toArgb()
                textSize = cellW * (if (isCompact) 0.19f else 0.165f)
                textAlign = Paint.Align.CENTER
                typeface = Typeface.create(Typeface.SERIF, Typeface.BOLD)
            }
            val subPaint = Paint(Paint.ANTI_ALIAS_FLAG).apply {
                color = onSurfaceColor.toArgb()
                textSize = cellW * (if (isCompact) 0.145f else 0.13f)
                textAlign = Paint.Align.CENTER
                typeface = Typeface.create(Typeface.DEFAULT, Typeface.BOLD)
            }
            val metaPaint = Paint(Paint.ANTI_ALIAS_FLAG).apply {
                color = mutedColor.toArgb()
                textSize = cellW * 0.105f
                textAlign = Paint.Align.CENTER
                typeface = Typeface.create(Typeface.DEFAULT, Typeface.NORMAL)
            }

            if (isCompact) {
                val cleanTitle = if (chartTitle.length > 14) chartTitle.take(14) + "…" else chartTitle
                drawText(cleanTitle, center.x, center.y - cH * 0.06f, titlePaint)
                drawText("${lagnaRasi.symbol} ${lagnaRasi.sanskritName}", center.x, center.y + cH * 0.15f, subPaint)
            } else {
                val cleanTitle = if (chartTitle.length > 22) chartTitle.take(21) + "…" else chartTitle
                val cleanPlace = placeSubtitle.substringBefore(" (").let {
                    if (it.length > 26) it.take(25) + "…" else it
                }
                val cleanDate = if (dateTimeSubtitle.length > 26) dateTimeSubtitle.take(25) + "…" else dateTimeSubtitle

                drawText(cleanTitle, center.x, center.y - cH * 0.20f, titlePaint)
                drawText("Lagna: ${lagnaRasi.symbol} ${lagnaRasi.sanskritName}", center.x, center.y - cH * 0.04f, subPaint)
                if (cleanPlace.isNotBlank()) {
                    drawText(cleanPlace, center.x, center.y + cH * 0.15f, metaPaint)
                }
                if (cleanDate.isNotBlank()) {
                    drawText(cleanDate, center.x, center.y + cH * 0.26f, metaPaint)
                }
            }
        }
    }
}

@Composable
private fun Celestial3DOrreryChartCanvas(
    chartTitle: String,
    placeSubtitle: String,
    lagnaRasi: RasiInfo,
    houseMap: Map<Int, List<GrahaPosition>>,
    selectedRasiNumber: Int?,
    primaryGold: Color,
    brightGold: Color,
    secondaryTeal: Color,
    tertiaryAmber: Color,
    onSurfaceColor: Color,
    zodiacRingAngle: Float,
    particlePhase: Float,
    sacredPulse: Float,
    lineDrawProgress: Float,
    planetRevealProgress: Float,
    parallaxOffset: Offset,
    isCompact: Boolean,
    onSelectRasi: (Int) -> Unit
) {
    Canvas(
        modifier = Modifier
            .fillMaxSize()
            .pointerInput(lagnaRasi) {
                detectTapGestures { tap ->
                    val cx = size.width / 2f
                    val cy = size.height / 2f
                    val dx = tap.x - cx
                    val dy = tap.y - cy
                    val rawAngle = (Math.toDegrees(atan2(dy.toDouble(), dx.toDouble())).toFloat() + 360f) % 360f
                    val shifted = (rawAngle + 105f) % 360f
                    val houseIdx = (shifted / 30f).toInt().coerceIn(0, 11)
                    val rasiNum = ((lagnaRasi.number - 1 + houseIdx).mod(12)) + 1
                    onSelectRasi(rasiNum)
                }
            }
    ) {
        val w = size.width
        val h = size.height
        val center = Offset(w / 2f, h / 2f)
        val maxR = min(w, h) * 0.488f

        // 1. Slowly rotating outer zodiac ring
        drawRotatingOuterZodiacRing(
            center = Offset(center.x + parallaxOffset.x * 0.35f, center.y + parallaxOffset.y * 0.35f),
            outerRadius = maxR,
            innerRadius = maxR * 0.89f,
            rotationDeg = zodiacRingAngle,
            primaryGold = primaryGold,
            brightGold = brightGold,
            isCompact = isCompact
        )

        val wheelR = maxR * 0.86f
        val innerSignR = maxR * 0.70f
        val planetOuterR = maxR * 0.66f
        val planetInnerR = maxR * 0.30f
        val coreR = maxR * 0.22f

        // 2. Sacred geometry mandala behind the wheel
        drawSacredGeometryMandala(
            center = Offset(center.x + parallaxOffset.x * 0.6f, center.y + parallaxOffset.y * 0.6f),
            maxRadius = wheelR,
            primaryGold = primaryGold,
            secondaryTeal = secondaryTeal,
            rotationDeg = zodiacRingAngle,
            sacredPulse = sacredPulse
        )

        val allSectorPlanets = (0 until 12).map { houseIdx ->
            val rasiNum = ((lagnaRasi.number - 1 + houseIdx).mod(12)) + 1
            houseMap[rasiNum].orEmpty().filter { it.id != "lagna" }
        }
        val totalPlanets = allSectorPlanets.sumOf { it.size }.coerceAtLeast(1)
        var planetCounter = 0

        for (houseIdx in 0 until 12) {
            val rasiNum = ((lagnaRasi.number - 1 + houseIdx).mod(12)) + 1
            val isSelected = rasiNum == selectedRasiNumber
            val isLagna = houseIdx == 0

            val startAngle = -105f + houseIdx * 30f
            val midAngle = startAngle + 15f
            val midRad = Math.toRadians(midAngle.toDouble())

            if (isSelected || isLagna) {
                drawArc(
                    brush = Brush.radialGradient(
                        colors = listOf(
                            if (isLagna) brightGold.copy(alpha = 0.30f * sacredPulse * lineDrawProgress)
                            else primaryGold.copy(alpha = 0.28f * sacredPulse),
                            primaryGold.copy(alpha = 0.08f),
                            Color.Transparent
                        ),
                        center = center,
                        radius = wheelR
                    ),
                    startAngle = startAngle,
                    sweepAngle = 30f,
                    useCenter = true,
                    topLeft = Offset(center.x - wheelR, center.y - wheelR),
                    size = Size(wheelR * 2f, wheelR * 2f)
                )
            }

            val spokeRad = Math.toRadians(startAngle.toDouble())
            drawGlowingGoldSegment(
                start = Offset(
                    center.x + (coreR * cos(spokeRad)).toFloat(),
                    center.y + (coreR * sin(spokeRad)).toFloat()
                ),
                end = Offset(
                    center.x + (wheelR * cos(spokeRad)).toFloat(),
                    center.y + (wheelR * sin(spokeRad)).toFloat()
                ),
                progress = lineDrawProgress,
                primaryGold = primaryGold,
                brightGold = brightGold,
                coreWidth = if (isLagna || isSelected) 2.0f else 1.2f,
                glowScale = if (isLagna || isSelected) 1.0f else 0.6f
            )

            // Corner sign number badge in each sector
            val signBadgeDist = (wheelR + innerSignR) * 0.5f
            val sx = center.x + (signBadgeDist * cos(midRad)).toFloat()
            val sy = center.y + (signBadgeDist * sin(midRad)).toFloat()
            if (lineDrawProgress > 0.6f) {
                drawCornerSignNumberBadge(
                    signNumber = rasiNum,
                    position = Offset(sx, sy),
                    badgeRadius = maxR * 0.044f,
                    isLagna = isLagna,
                    isSelected = isSelected,
                    primaryGold = primaryGold,
                    brightGold = brightGold
                )
            }

            val occupants = allSectorPlanets[houseIdx]
            occupants.forEachIndexed { idx, graha ->
                val count = occupants.size
                val angleOffset = if (count == 1) 0f else ((idx - (count - 1) / 2f) * (18f / count.coerceAtLeast(1)))
                val pAngle = midAngle + angleOffset
                val pRad = Math.toRadians(pAngle.toDouble())

                val orbitFraction = when {
                    count <= 1 -> 0.56f
                    count == 2 -> if (idx == 0) 0.36f else 0.74f
                    else -> 0.26f + (idx % 3) * 0.25f
                }
                val pRadius = planetInnerR + (planetOuterR - planetInnerR) * orbitFraction
                val px = center.x + (pRadius * cos(pRad)).toFloat()
                val py = center.y + (pRadius * sin(pRad)).toFloat()

                val pOrder = planetCounter++
                val staggerStart = (pOrder.toFloat() / (totalPlanets + 2f)) * 0.65f
                val individualProgress = ((planetRevealProgress - staggerStart) / 0.35f).coerceIn(0f, 1f)

                drawPolishedPlanetBadge(
                    graha = graha,
                    center = Offset(px, py),
                    orbRadius = maxR * (if (count > 2) 0.052f else 0.062f),
                    revealAlpha = individualProgress,
                    revealScale = 0.55f + 0.45f * individualProgress,
                    primaryGold = primaryGold,
                    brightGold = brightGold,
                    isCompact = isCompact,
                    showDegree = count <= 3
                )
            }
        }

        // Double-line concentric gold rings
        listOf(wheelR, wheelR - 5f, innerSignR, coreR).forEachIndexed { idx, r ->
            drawCircle(
                color = if (idx <= 1) brightGold.copy(alpha = 0.85f * lineDrawProgress)
                else primaryGold.copy(alpha = 0.55f * lineDrawProgress),
                radius = r,
                center = center,
                style = Stroke(width = if (idx == 0) 2.2f else 1.3f)
            )
        }

        // Soft golden particles around the top Lagna sector & center pulse
        drawLagnaParticlesAndCenterPulse(
            lagnaCenter = Offset(center.x, center.y - wheelR * 0.62f),
            lagnaSpreadRadius = maxR * 0.18f,
            chartCenter = center,
            particlePhaseDeg = particlePhase,
            sacredPulse = sacredPulse,
            primaryGold = primaryGold,
            brightGold = brightGold,
            isCompact = isCompact
        )
    }
}

private data class EastIndianPolygonRegion(
    val rasiNumber: Int,
    val vertices: List<Offset>,
    val centroid: Offset,
    val badgePos: Offset
)

private fun buildEastIndianRegions(inset: Float, gridW: Float, gridH: Float): List<EastIndianPolygonRegion> {
    val cw = gridW / 3f
    val ch = gridH / 3f
    val x0 = inset
    val x1 = inset + cw
    val x2 = inset + cw * 2f
    val x3 = inset + cw * 3f
    val y0 = inset
    val y1 = inset + ch
    val y2 = inset + ch * 2f
    val y3 = inset + ch * 3f

    return listOf(
        // 1: Aries — Top-Center rectangle (row 0, col 1)
        EastIndianPolygonRegion(
            rasiNumber = 1,
            vertices = listOf(Offset(x1, y0), Offset(x2, y0), Offset(x2, y1), Offset(x1, y1)),
            centroid = Offset((x1 + x2) * 0.5f, y0 + ch * 0.55f),
            badgePos = Offset(x2 - cw * 0.14f, y0 + ch * 0.18f)
        ),
        // 2: Taurus — Top-Left upper-right triangle
        EastIndianPolygonRegion(
            rasiNumber = 2,
            vertices = listOf(Offset(x0, y0), Offset(x1, y0), Offset(x1, y1)),
            centroid = Offset(x0 + cw * 0.68f, y0 + ch * 0.34f),
            badgePos = Offset(x1 - cw * 0.14f, y0 + ch * 0.16f)
        ),
        // 3: Gemini — Top-Left lower-left triangle
        EastIndianPolygonRegion(
            rasiNumber = 3,
            vertices = listOf(Offset(x0, y0), Offset(x1, y1), Offset(x0, y1)),
            centroid = Offset(x0 + cw * 0.32f, y0 + ch * 0.68f),
            badgePos = Offset(x0 + cw * 0.16f, y1 - ch * 0.16f)
        ),
        // 4: Cancer — Middle-Left rectangle (row 1, col 0)
        EastIndianPolygonRegion(
            rasiNumber = 4,
            vertices = listOf(Offset(x0, y1), Offset(x1, y1), Offset(x1, y2), Offset(x0, y2)),
            centroid = Offset(x0 + cw * 0.5f, (y1 + y2) * 0.5f),
            badgePos = Offset(x1 - cw * 0.14f, y1 + ch * 0.18f)
        ),
        // 5: Leo — Bottom-Left upper-left triangle
        EastIndianPolygonRegion(
            rasiNumber = 5,
            vertices = listOf(Offset(x0, y2), Offset(x1, y2), Offset(x0, y3)),
            centroid = Offset(x0 + cw * 0.32f, y2 + ch * 0.34f),
            badgePos = Offset(x0 + cw * 0.16f, y2 + ch * 0.16f)
        ),
        // 6: Virgo — Bottom-Left lower-right triangle
        EastIndianPolygonRegion(
            rasiNumber = 6,
            vertices = listOf(Offset(x1, y2), Offset(x1, y3), Offset(x0, y3)),
            centroid = Offset(x0 + cw * 0.68f, y2 + ch * 0.68f),
            badgePos = Offset(x1 - cw * 0.14f, y3 - ch * 0.16f)
        ),
        // 7: Libra — Bottom-Center rectangle (row 2, col 1)
        EastIndianPolygonRegion(
            rasiNumber = 7,
            vertices = listOf(Offset(x1, y2), Offset(x2, y2), Offset(x2, y3), Offset(x1, y3)),
            centroid = Offset((x1 + x2) * 0.5f, y2 + ch * 0.55f),
            badgePos = Offset(x2 - cw * 0.14f, y2 + ch * 0.18f)
        ),
        // 8: Scorpio — Bottom-Right lower-left triangle
        EastIndianPolygonRegion(
            rasiNumber = 8,
            vertices = listOf(Offset(x2, y2), Offset(x3, y3), Offset(x2, y3)),
            centroid = Offset(x2 + cw * 0.32f, y2 + ch * 0.68f),
            badgePos = Offset(x2 + cw * 0.16f, y3 - ch * 0.16f)
        ),
        // 9: Sagittarius — Bottom-Right upper-right triangle
        EastIndianPolygonRegion(
            rasiNumber = 9,
            vertices = listOf(Offset(x2, y2), Offset(x3, y2), Offset(x3, y3)),
            centroid = Offset(x2 + cw * 0.68f, y2 + ch * 0.34f),
            badgePos = Offset(x3 - cw * 0.16f, y2 + ch * 0.16f)
        ),
        // 10: Capricorn — Middle-Right rectangle (row 1, col 2)
        EastIndianPolygonRegion(
            rasiNumber = 10,
            vertices = listOf(Offset(x2, y1), Offset(x3, y1), Offset(x3, y2), Offset(x2, y2)),
            centroid = Offset(x2 + cw * 0.5f, (y1 + y2) * 0.5f),
            badgePos = Offset(x3 - cw * 0.14f, y1 + ch * 0.18f)
        ),
        // 11: Aquarius — Top-Right lower-right triangle
        EastIndianPolygonRegion(
            rasiNumber = 11,
            vertices = listOf(Offset(x3, y0), Offset(x3, y1), Offset(x2, y1)),
            centroid = Offset(x2 + cw * 0.68f, y0 + ch * 0.68f),
            badgePos = Offset(x3 - cw * 0.16f, y1 - ch * 0.16f)
        ),
        // 12: Pisces — Top-Right upper-left triangle
        EastIndianPolygonRegion(
            rasiNumber = 12,
            vertices = listOf(Offset(x2, y0), Offset(x3, y0), Offset(x2, y1)),
            centroid = Offset(x2 + cw * 0.32f, y0 + ch * 0.34f),
            badgePos = Offset(x2 + cw * 0.16f, y0 + ch * 0.16f)
        )
    )
}

@Composable
private fun EastIndianChartCanvas(
    chartTitle: String,
    placeSubtitle: String,
    dateTimeSubtitle: String,
    lagnaRasi: RasiInfo,
    houseMap: Map<Int, List<GrahaPosition>>,
    selectedRasiNumber: Int?,
    primaryGold: Color,
    brightGold: Color,
    secondaryTeal: Color,
    onSurfaceColor: Color,
    mutedColor: Color,
    zodiacRingAngle: Float,
    particlePhase: Float,
    sacredPulse: Float,
    lineDrawProgress: Float,
    planetRevealProgress: Float,
    parallaxOffset: Offset,
    isCompact: Boolean,
    onSelectRasi: (Int) -> Unit
) {
    Canvas(
        modifier = Modifier
            .fillMaxSize()
            .pointerInput(lagnaRasi) {
                detectTapGestures { offset ->
                    val inset = size.width * (if (isCompact) 0.058f else 0.065f)
                    val gridW = size.width - inset * 2f
                    val gridH = size.height - inset * 2f
                    val regions = buildEastIndianRegions(inset, gridW, gridH)
                    val tapped = regions.minByOrNull { reg ->
                        val dx = offset.x - reg.centroid.x
                        val dy = offset.y - reg.centroid.y
                        dx * dx + dy * dy
                    }
                    if (tapped != null) {
                        onSelectRasi(tapped.rasiNumber)
                    }
                }
            }
    ) {
        val w = size.width
        val h = size.height
        val center = Offset(w / 2f, h / 2f)
        val maxR = min(w, h) * 0.492f

        drawRotatingOuterZodiacRing(
            center = Offset(center.x + parallaxOffset.x * 0.35f, center.y + parallaxOffset.y * 0.35f),
            outerRadius = maxR,
            innerRadius = maxR * 0.905f,
            rotationDeg = zodiacRingAngle,
            primaryGold = primaryGold,
            brightGold = brightGold,
            isCompact = isCompact
        )

        val inset = w * (if (isCompact) 0.058f else 0.065f)
        val gridW = w - inset * 2f
        val gridH = h - inset * 2f
        val cellW = gridW / 3f
        val cellH = gridH / 3f

        drawRect(
            brush = Brush.radialGradient(
                colors = listOf(
                    Color(0xFF141B3D).copy(alpha = 0.95f),
                    Color(0xFF070A1C).copy(alpha = 0.99f)
                ),
                center = center,
                radius = gridW * 0.7f
            ),
            topLeft = Offset(inset, inset),
            size = Size(gridW, gridH)
        )

        drawSacredGeometryMandala(
            center = Offset(center.x + parallaxOffset.x * 0.6f, center.y + parallaxOffset.y * 0.6f),
            maxRadius = cellW * 0.72f,
            primaryGold = primaryGold,
            secondaryTeal = secondaryTeal,
            rotationDeg = zodiacRingAngle,
            sacredPulse = sacredPulse
        )

        val regions = buildEastIndianRegions(inset, gridW, gridH)
        val allPlanets = regions.map { reg ->
            houseMap[reg.rasiNumber].orEmpty().filter { it.id != "lagna" }
        }
        val totalPlanets = allPlanets.sumOf { it.size }.coerceAtLeast(1)
        var planetCounter = 0

        regions.forEachIndexed { idx, reg ->
            val isLagna = reg.rasiNumber == lagnaRasi.number
            val isSelected = reg.rasiNumber == selectedRasiNumber
            val path = Path().apply {
                moveTo(reg.vertices.first().x, reg.vertices.first().y)
                for (i in 1 until reg.vertices.size) {
                    lineTo(reg.vertices[i].x, reg.vertices[i].y)
                }
                close()
            }

            drawPath(
                path = path,
                brush = when {
                    isLagna -> Brush.radialGradient(
                        colors = listOf(
                            brightGold.copy(alpha = 0.28f * sacredPulse * lineDrawProgress),
                            primaryGold.copy(alpha = 0.14f * lineDrawProgress),
                            Color(0xFF0A0F24).copy(alpha = 0.65f)
                        ),
                        center = reg.centroid,
                        radius = cellW * 0.65f
                    )
                    isSelected -> Brush.radialGradient(
                        colors = listOf(
                            primaryGold.copy(alpha = 0.25f * sacredPulse),
                            secondaryTeal.copy(alpha = 0.12f),
                            Color(0xFF0A0F24).copy(alpha = 0.65f)
                        ),
                        center = reg.centroid,
                        radius = cellW * 0.65f
                    )
                    else -> Brush.linearGradient(
                        colors = listOf(
                            Color(0xFF151C3D).copy(alpha = 0.35f * lineDrawProgress),
                            Color(0xFF070A1B).copy(alpha = 0.65f * lineDrawProgress)
                        )
                    )
                }
            )

            drawPath(
                path = path,
                color = if (isLagna || isSelected) brightGold else primaryGold.copy(alpha = 0.68f * lineDrawProgress),
                style = Stroke(width = if (isLagna || isSelected) 2.3f else 1.4f, join = StrokeJoin.Round)
            )

            if (isLagna) {
                drawLagnaParticlesAndCenterPulse(
                    lagnaCenter = reg.centroid,
                    lagnaSpreadRadius = cellW * 0.28f,
                    chartCenter = center,
                    particlePhaseDeg = particlePhase,
                    sacredPulse = sacredPulse,
                    primaryGold = primaryGold,
                    brightGold = brightGold,
                    isCompact = isCompact
                )
            }

            if (lineDrawProgress > 0.6f) {
                drawCornerSignNumberBadge(
                    signNumber = reg.rasiNumber,
                    position = reg.badgePos,
                    badgeRadius = cellW * 0.068f,
                    isLagna = isLagna,
                    isSelected = isSelected,
                    primaryGold = primaryGold,
                    brightGold = brightGold
                )
            }

            val occupants = allPlanets[idx]
            if (occupants.isNotEmpty()) {
                val cols = if (occupants.size == 1) 1 else 2
                val rows = (occupants.size + cols - 1) / cols
                val orbR = cellW * (if (occupants.size == 1) 0.12f else if (occupants.size <= 2) 0.10f else 0.082f)
                val spacingX = orbR * 2.25f
                val spacingY = orbR * 2.25f

                occupants.forEachIndexed { pIdx, graha ->
                    val rIdx = pIdx / cols
                    val cIdx = pIdx % cols
                    val px = reg.centroid.x + (cIdx - (cols - 1) / 2f) * spacingX
                    val py = reg.centroid.y + (rIdx - (rows - 1) / 2f) * spacingY

                    val pOrder = planetCounter++
                    val staggerStart = (pOrder.toFloat() / (totalPlanets + 2f)) * 0.65f
                    val individualProgress = ((planetRevealProgress - staggerStart) / 0.35f).coerceIn(0f, 1f)

                    drawPolishedPlanetBadge(
                        graha = graha,
                        center = Offset(px, py),
                        orbRadius = orbR,
                        revealAlpha = individualProgress,
                        revealScale = 0.55f + 0.45f * individualProgress,
                        primaryGold = primaryGold,
                        brightGold = brightGold,
                        isCompact = isCompact,
                        showDegree = occupants.size <= 3
                    )
                }
            }
        }

        // Outer border & Center Brahmasthana cell (row 1, col 1)
        val cLeft = inset + cellW
        val cTop = inset + cellH
        drawRect(
            color = brightGold.copy(alpha = 0.90f * lineDrawProgress),
            topLeft = Offset(inset, inset),
            size = Size(gridW, gridH),
            style = Stroke(width = 2.4f)
        )
        drawRect(
            color = brightGold.copy(alpha = 0.88f * lineDrawProgress),
            topLeft = Offset(cLeft, cTop),
            size = Size(cellW, cellH),
            style = Stroke(width = 2.2f)
        )

        drawContext.canvas.nativeCanvas.apply {
            val titlePaint = Paint(Paint.ANTI_ALIAS_FLAG).apply {
                color = brightGold.toArgb()
                textSize = cellW * (if (isCompact) 0.14f else 0.125f)
                textAlign = Paint.Align.CENTER
                typeface = Typeface.create(Typeface.SERIF, Typeface.BOLD)
            }
            val subPaint = Paint(Paint.ANTI_ALIAS_FLAG).apply {
                color = onSurfaceColor.toArgb()
                textSize = cellW * (if (isCompact) 0.115f else 0.105f)
                textAlign = Paint.Align.CENTER
                typeface = Typeface.create(Typeface.DEFAULT, Typeface.BOLD)
            }
            val metaPaint = Paint(Paint.ANTI_ALIAS_FLAG).apply {
                color = mutedColor.toArgb()
                textSize = cellW * 0.085f
                textAlign = Paint.Align.CENTER
                typeface = Typeface.create(Typeface.DEFAULT, Typeface.NORMAL)
            }

            val cleanTitle = if (chartTitle.length > 16) chartTitle.take(15) + "…" else chartTitle
            drawText(cleanTitle, center.x, center.y - cellH * 0.14f, titlePaint)
            drawText("${lagnaRasi.symbol} ${lagnaRasi.sanskritName}", center.x, center.y + cellH * 0.04f, subPaint)
            if (!isCompact) {
                drawText("East • Surya-Chakra", center.x, center.y + cellH * 0.22f, metaPaint)
            }
        }
    }
}

