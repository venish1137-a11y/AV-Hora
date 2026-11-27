package com.example.ui.components

import android.content.ClipData
import android.content.ClipboardManager
import android.content.Context
import android.content.Intent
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
import androidx.compose.foundation.layout.heightIn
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
import androidx.compose.material.icons.filled.CalendarMonth
import androidx.compose.material.icons.filled.ContentCopy
import androidx.compose.material.icons.filled.Favorite
import androidx.compose.material.icons.filled.PictureAsPdf
import androidx.compose.material.icons.filled.Public
import androidx.compose.material.icons.filled.Share
import androidx.compose.material.icons.filled.TableChart
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.CircularProgressIndicator
import androidx.compose.material3.FilterChip
import androidx.compose.material3.FilterChipDefaults
import androidx.compose.material3.HorizontalDivider
import androidx.compose.material3.Icon
import androidx.compose.material3.LinearProgressIndicator
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedButton
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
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
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.unit.dp
import com.example.data.local.SavedHoroscopeEntity
import com.example.data.model.DEFAULT_CITY_PRESETS
import com.example.data.model.GlobalAstrologySuiteEngine
import com.example.data.model.LocalTerminologyMode
import com.example.data.model.PartnerKundliProfile
import com.example.data.model.ParsedHoroscope
import com.example.data.model.RasiInfo
import com.example.data.model.VedicShastraEngine
import com.example.data.model.displayTitle
import com.example.data.repository.CloudHoroscopeRecord
import com.example.ui.theme.JetBrainsMonoFontFamily
import com.example.ui.viewmodel.PartnerSynastryUiState
import com.example.util.CompleteAstrologyGuidePdfExporter
import com.example.util.HoroscopePdfExporter
import java.time.LocalDate
import java.util.Locale
import kotlin.math.floor

/**
 * 1. Live Gochara (Real-Time Planetary Transits), Vedha, Moorthi Nirnaya & Shani Sade Sati Card
 */
@OptIn(ExperimentalLayoutApi::class)
@Composable
fun LiveGocharaAndSadeSatiCard(
    parsed: ParsedHoroscope,
    modifier: Modifier = Modifier
) {
    val gochara = remember(parsed) { GlobalAstrologySuiteEngine.computeLiveGochara(parsed) }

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
                        MaterialTheme.colorScheme.primary.copy(alpha = 0.75f),
                        MaterialTheme.colorScheme.secondary.copy(alpha = 0.5f),
                        MaterialTheme.colorScheme.primary.copy(alpha = 0.75f)
                    )
                ),
                shape = RoundedCornerShape(22.dp)
            )
            .testTag("live_gochara_card"),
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
                Row(verticalAlignment = Alignment.CenterVertically) {
                    Icon(
                        imageVector = Icons.Default.Public,
                        contentDescription = null,
                        tint = MaterialTheme.colorScheme.primary
                    )
                    Spacer(modifier = Modifier.width(8.dp))
                    Column {
                        Text(
                            text = "Live Gochara Transits & Sade Sati",
                            style = MaterialTheme.typography.titleLarge,
                            color = MaterialTheme.colorScheme.primary
                        )
                        Text(
                            text = "Sidereal Ephemeris (${gochara.referenceDate}) • Ayanamsa ${gochara.ayanamsaFormatted}",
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
                        text = "${gochara.auspiciousTransitCount}/9 Shubha",
                        style = MaterialTheme.typography.labelSmall,
                        fontWeight = FontWeight.Bold,
                        color = MaterialTheme.colorScheme.onSecondaryContainer,
                        modifier = Modifier.padding(horizontal = 10.dp, vertical = 4.dp)
                    )
                }
            }

            // Shani Sade Sati & Dhaiya Status Banner
            Surface(
                color = if (gochara.isSadeSatiOrDhaiyaActive) {
                    MaterialTheme.colorScheme.tertiaryContainer.copy(alpha = 0.55f)
                } else {
                    MaterialTheme.colorScheme.secondaryContainer.copy(alpha = 0.45f)
                },
                shape = RoundedCornerShape(14.dp),
                modifier = Modifier
                    .fillMaxWidth()
                    .border(
                        1.dp,
                        if (gochara.isSadeSatiOrDhaiyaActive) MaterialTheme.colorScheme.tertiary
                        else MaterialTheme.colorScheme.secondary.copy(alpha = 0.6f),
                        RoundedCornerShape(14.dp)
                    )
            ) {
                Column(
                    modifier = Modifier.padding(12.dp),
                    verticalArrangement = Arrangement.spacedBy(4.dp)
                ) {
                    Text(
                        text = "♄ ${gochara.sadeSatiStatus}",
                        style = MaterialTheme.typography.titleSmall,
                        fontWeight = FontWeight.Bold,
                        color = if (gochara.isSadeSatiOrDhaiyaActive) {
                            MaterialTheme.colorScheme.tertiary
                        } else {
                            MaterialTheme.colorScheme.secondary
                        }
                    )
                    Text(
                        text = gochara.sadeSatiPhaseDetail,
                        style = MaterialTheme.typography.bodySmall,
                        color = MaterialTheme.colorScheme.onSurface
                    )
                    Text(
                        text = "✦ ${gochara.jupiterTransitSummary} • ${gochara.rahuKetuAxisSummary}",
                        style = MaterialTheme.typography.labelSmall,
                        color = MaterialTheme.colorScheme.primary
                    )
                }
            }

            // 9 Transiting Planets Breakdown
            Column(verticalArrangement = Arrangement.spacedBy(8.dp)) {
                gochara.planets.forEach { item ->
                    Surface(
                        color = MaterialTheme.colorScheme.surface.copy(alpha = 0.85f),
                        shape = RoundedCornerShape(12.dp),
                        modifier = Modifier
                            .fillMaxWidth()
                            .border(
                                1.dp,
                                if (item.isBeneficFromMoon) MaterialTheme.colorScheme.secondary.copy(alpha = 0.45f)
                                else MaterialTheme.colorScheme.outline.copy(alpha = 0.25f),
                                RoundedCornerShape(12.dp)
                            )
                    ) {
                        Column(
                            modifier = Modifier.padding(horizontal = 12.dp, vertical = 9.dp),
                            verticalArrangement = Arrangement.spacedBy(4.dp)
                        ) {
                            Row(
                                modifier = Modifier.fillMaxWidth(),
                                horizontalArrangement = Arrangement.SpaceBetween,
                                verticalAlignment = Alignment.CenterVertically
                            ) {
                                Row(verticalAlignment = Alignment.CenterVertically) {
                                    Text(
                                        text = "${item.symbol} ${item.grahaName}",
                                        style = MaterialTheme.typography.titleSmall,
                                        fontWeight = FontWeight.Bold,
                                        color = MaterialTheme.colorScheme.onSurface
                                    )
                                    Spacer(modifier = Modifier.width(8.dp))
                                    Text(
                                        text = "${item.transitRasi.symbol} ${item.transitRasi.sanskritName} (${item.transitDegreeFormatted})",
                                        fontFamily = JetBrainsMonoFontFamily,
                                        style = MaterialTheme.typography.labelSmall,
                                        color = MaterialTheme.colorScheme.primary
                                    )
                                }

                                Surface(
                                    color = when {
                                        item.isBeneficFromMoon -> MaterialTheme.colorScheme.secondaryContainer
                                        item.isVedhaObstructed -> MaterialTheme.colorScheme.errorContainer
                                        else -> MaterialTheme.colorScheme.surfaceVariant
                                    },
                                    shape = RoundedCornerShape(50)
                                ) {
                                    Text(
                                        text = when {
                                            item.isBeneficFromMoon -> "Shubha (${item.houseFromMoon}th)"
                                            item.isVedhaObstructed -> "Vedha (${item.vedhaByPlanet})"
                                            else -> "H${item.houseFromMoon} from Moon"
                                        },
                                        style = MaterialTheme.typography.labelSmall,
                                        color = when {
                                            item.isBeneficFromMoon -> MaterialTheme.colorScheme.onSecondaryContainer
                                            item.isVedhaObstructed -> MaterialTheme.colorScheme.onErrorContainer
                                            else -> MaterialTheme.colorScheme.onSurfaceVariant
                                        },
                                        modifier = Modifier.padding(horizontal = 8.dp, vertical = 2.dp)
                                    )
                                }
                            }

                            Text(
                                text = "Star: ${item.transitNakshatra} • Moorthi: ${item.moorthiType} • SAV: ${item.savBindusInSign} Bindus • H${item.houseFromLagna} from Lagna",
                                style = MaterialTheme.typography.labelSmall,
                                color = MaterialTheme.colorScheme.onSurfaceVariant
                            )
                            Text(
                                text = item.effectNote,
                                style = MaterialTheme.typography.bodySmall,
                                color = MaterialTheme.colorScheme.onSurface
                            )
                        }
                    }
                }
            }
        }
    }
}

enum class SynastryPartnerInputMode(val label: String) {
    CUSTOM_DUAL_CHART("Dual-Chart Input"),
    SAVED_CHARTS("Saved Charts"),
    GLOBAL_PRESETS("Quick Presets")
}

private data class SavedPartnerOption(
    val idKey: String,
    val label: String,
    val sourceBadge: String,
    val date: String,
    val time: String,
    val place: String,
    val profile: PartnerKundliProfile
)

/**
 * Computes a deterministic sidereal Moon Rasi, Janma Nakshatra (0..26), Pada (1..4),
 * and Mars House (1..12) from a partner's birth date (YYYY-MM-DD), time (HH:MM[:SS]), and place.
 */
private fun computePartnerProfileFromBirthDetails(
    partnerName: String,
    date: String,
    time: String,
    place: String,
    moonRasiHint: String? = null,
    nakshatraHint: String? = null
): PartnerKundliProfile {
    val dateParts = date.trim().split("-")
    var yr = dateParts.getOrNull(0)?.toIntOrNull() ?: 1992
    var mo = dateParts.getOrNull(1)?.toIntOrNull() ?: 5
    val dy = dateParts.getOrNull(2)?.toIntOrNull() ?: 14
    val timeParts = time.trim().split(":")
    val hr = timeParts.getOrNull(0)?.toDoubleOrNull() ?: 10.0
    val mn = timeParts.getOrNull(1)?.toDoubleOrNull() ?: 15.0
    val sc = timeParts.getOrNull(2)?.toDoubleOrNull() ?: 0.0
    val utHours = (hr + mn / 60.0 + sc / 3600.0) - 5.5
    if (mo <= 2) {
        yr -= 1
        mo += 12
    }
    val a = yr / 100
    val b = 2 - a + (a / 4)
    val jd = floor(365.25 * (yr + 4716)) + floor(30.6001 * (mo + 1)) + dy + (utHours / 24.0) + b - 1524.5

    val d = jd - 2451545.0 // Days since J2000.0
    val ayanamsa = 23.853 + (d / 365.25) * (50.29 / 3600.0)

    // Mean sidereal Moon & Mars longitude approximation from Julian Day
    val moonTropical = (218.316 + 13.176396 * d).mod(360.0)
    val moonAnomaly = Math.toRadians((134.963 + 13.064993 * d).mod(360.0))
    val moonSidereal = (moonTropical + 6.289 * kotlin.math.sin(moonAnomaly) - ayanamsa).mod(360.0)

    val marsTropical = (355.433 + 0.5240207 * d).mod(360.0)
    val marsSidereal = (marsTropical - ayanamsa).mod(360.0)

    // Ascendant approximation from time of day
    val hourVal = hr + (mn / 60.0)
    val sunSidereal = ((280.460 + 0.9856474 * d) - ayanamsa).mod(360.0)
    val lagnaLon = (sunSidereal + (hourVal - 6.0) * 15.0).mod(360.0)
    val lagnaRasiNum = (floor(lagnaLon / 30.0).toInt().coerceIn(0, 11)) + 1
    val marsRasiNum = (floor(marsSidereal / 30.0).toInt().coerceIn(0, 11)) + 1
    val marsHouse = ((marsRasiNum - lagnaRasiNum).mod(12)) + 1

    val hintedRasi = RasiInfo.fromNameOrNull(moonRasiHint)
    val hintedNakIdx = nakshatraHint?.let { hint ->
        val cleaned = hint.trim().lowercase()
        GlobalAstrologySuiteEngine.NAKSHATRA_NAMES.indexOfFirst {
            cleaned.contains(it.lowercase().take(5)) || it.lowercase().contains(cleaned.take(5))
        }.takeIf { it >= 0 }
    }

    val nakSpan = 360.0 / 27.0
    val finalNakIdx = hintedNakIdx ?: floor(moonSidereal / nakSpan).toInt().coerceIn(0, 26)
    val pada = (floor((moonSidereal % nakSpan) / (nakSpan / 4.0)).toInt().coerceIn(0, 3)) + 1
    val computedRasiNum = ((finalNakIdx * 4 + (pada - 1)) / 9).coerceIn(0, 11) + 1
    val finalMoonRasi = hintedRasi ?: RasiInfo.fromNumber(computedRasiNum)
    val starName = GlobalAstrologySuiteEngine.NAKSHATRA_NAMES[finalNakIdx]
    val cleanName = partnerName.ifBlank { "Partner" }

    return PartnerKundliProfile(
        id = "derived_${cleanName.lowercase().replace(" ", "_")}",
        name = "$cleanName ($starName • ${finalMoonRasi.sanskritName} • ${place.ifBlank { "Global" }})",
        moonRasi = finalMoonRasi,
        nakshatraIndex = finalNakIdx,
        pada = pada,
        marsHouse = marsHouse
    )
}

/**
 * 2. Classical 36-Point Ashtakoota Guna Milan (Kundli Matching / Global Synastry) Card
 * Upgraded with:
 * - Full Dual-Chart Partner Input (Name, Date, Time, Place, Auto-Ephemeris Calculation + Manual Moon Rasi, Star, Pada & Mars House)
 * - Match with Saved Chart (Local Room & Cloud Firestore Horoscopes)
 * - Quick Global Partner Presets
 */
@OptIn(ExperimentalLayoutApi::class)
@Composable
fun AshtakootaKundliMatchingCard(
    parsed: ParsedHoroscope,
    savedHoroscopes: List<SavedHoroscopeEntity> = emptyList(),
    cloudCharts: List<CloudHoroscopeRecord> = emptyList(),
    partnerSynastryState: PartnerSynastryUiState = PartnerSynastryUiState.Idle,
    onCalculatePartnerApi: ((name: String, date: String, time: String, place: String) -> Unit)? = null,
    modifier: Modifier = Modifier
) {
    val terminologyMode = LocalTerminologyMode.current
    var inputMode by rememberSaveable { mutableStateOf(SynastryPartnerInputMode.CUSTOM_DUAL_CHART) }

    // 1. Preset Mode State
    var selectedPresetIdx by rememberSaveable { mutableIntStateOf(0) }
    var customNakOffset by rememberSaveable { mutableIntStateOf(0) }

    // 2. Saved Charts Mode State
    val savedPartnerOptions = remember(savedHoroscopes, cloudCharts) {
        val localItems = savedHoroscopes.map { entity ->
            val displayTitle = entity.title.ifBlank { "${entity.place} (${entity.date})" }
            SavedPartnerOption(
                idKey = "local_${entity.id}",
                label = displayTitle,
                sourceBadge = "Local",
                date = entity.date,
                time = entity.time,
                place = entity.place,
                profile = computePartnerProfileFromBirthDetails(
                    partnerName = displayTitle,
                    date = entity.date,
                    time = entity.time,
                    place = entity.place,
                    moonRasiHint = entity.moonRasiName,
                    nakshatraHint = entity.nakshatraName
                )
            )
        }
        val cloudItems = cloudCharts.map { rec ->
            val displayTitle = rec.title.ifBlank { "${rec.place} (${rec.date})" }
            SavedPartnerOption(
                idKey = "cloud_${rec.id}",
                label = displayTitle,
                sourceBadge = "Cloud",
                date = rec.date,
                time = rec.time,
                place = rec.place,
                profile = computePartnerProfileFromBirthDetails(
                    partnerName = displayTitle,
                    date = rec.date,
                    time = rec.time,
                    place = rec.place,
                    moonRasiHint = rec.moonRasiName,
                    nakshatraHint = rec.nakshatraName
                )
            )
        }
        localItems + cloudItems
    }
    var selectedSavedPartnerIdx by rememberSaveable { mutableIntStateOf(0) }

    // 3. Full Dual-Chart Custom Partner Input State
    var partnerName by rememberSaveable { mutableStateOf("") }
    var partnerDate by rememberSaveable { mutableStateOf("") }
    var partnerTime by rememberSaveable { mutableStateOf("") }
    var partnerPlace by rememberSaveable { mutableStateOf("") }
    var customNakIdx by rememberSaveable { mutableIntStateOf(3) } // Rohini
    var customPada by rememberSaveable { mutableIntStateOf(2) }
    var customMoonRasiNum by rememberSaveable { mutableIntStateOf(2) } // Taurus / Vrishabha
    var customMarsHouse by rememberSaveable { mutableIntStateOf(4) } // H4

    LaunchedEffect(partnerSynastryState) {
        if (partnerSynastryState is PartnerSynastryUiState.Success) {
            customNakIdx = partnerSynastryState.nakshatraIndex
            customPada = partnerSynastryState.pada
            customMoonRasiNum = partnerSynastryState.moonRasiNum
            customMarsHouse = partnerSynastryState.marsHouse
        }
    }

    val activePartner = remember(
        inputMode,
        selectedPresetIdx,
        customNakOffset,
        savedPartnerOptions,
        selectedSavedPartnerIdx,
        partnerName,
        partnerPlace,
        customNakIdx,
        customPada,
        customMoonRasiNum,
        customMarsHouse
    ) {
        when (inputMode) {
            SynastryPartnerInputMode.GLOBAL_PRESETS -> {
                val basePartner = GlobalAstrologySuiteEngine.PARTNER_PRESETS[
                    selectedPresetIdx.coerceIn(0, GlobalAstrologySuiteEngine.PARTNER_PRESETS.lastIndex)
                ]
                if (customNakOffset == 0) {
                    basePartner
                } else {
                    val adjNak = (basePartner.nakshatraIndex + customNakOffset).mod(27)
                    val adjRasiNum = ((adjNak * 4 + (basePartner.pada - 1)) / 9).coerceIn(0, 11) + 1
                    val adjRasi = RasiInfo.fromNumber(adjRasiNum)
                    basePartner.copy(
                        name = "${basePartner.name.substringBefore(" (")} (${GlobalAstrologySuiteEngine.NAKSHATRA_NAMES[adjNak]} • ${adjRasi.sanskritName})",
                        moonRasi = adjRasi,
                        nakshatraIndex = adjNak
                    )
                }
            }
            SynastryPartnerInputMode.SAVED_CHARTS -> {
                if (savedPartnerOptions.isNotEmpty()) {
                    savedPartnerOptions[
                        selectedSavedPartnerIdx.coerceIn(0, savedPartnerOptions.lastIndex)
                    ].profile
                } else {
                    GlobalAstrologySuiteEngine.PARTNER_PRESETS.first()
                }
            }
            SynastryPartnerInputMode.CUSTOM_DUAL_CHART -> {
                val rasi = RasiInfo.fromNumber(customMoonRasiNum)
                val starName = GlobalAstrologySuiteEngine.NAKSHATRA_NAMES[customNakIdx.coerceIn(0, 26)]
                PartnerKundliProfile(
                    id = "custom_dual_partner",
                    name = "${partnerName.ifBlank { "Partner" }} ($starName P$customPada • ${rasi.sanskritName} • ${partnerPlace.ifBlank { "Custom" }})",
                    moonRasi = rasi,
                    nakshatraIndex = customNakIdx.coerceIn(0, 26),
                    pada = customPada.coerceIn(1, 4),
                    marsHouse = customMarsHouse.coerceIn(1, 12)
                )
            }
        }
    }

    val matchReport = remember(parsed, activePartner) {
        GlobalAstrologySuiteEngine.computeAshtakootaMatch(parsed, activePartner)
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
                        MaterialTheme.colorScheme.primary.copy(alpha = 0.75f),
                        MaterialTheme.colorScheme.tertiary.copy(alpha = 0.55f),
                        MaterialTheme.colorScheme.primary.copy(alpha = 0.75f)
                    )
                ),
                shape = RoundedCornerShape(22.dp)
            )
            .testTag("ashtakoota_matching_card"),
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
                Row(verticalAlignment = Alignment.CenterVertically) {
                    Icon(
                        imageVector = Icons.Default.Favorite,
                        contentDescription = null,
                        tint = MaterialTheme.colorScheme.primary
                    )
                    Spacer(modifier = Modifier.width(8.dp))
                    Column {
                        Text(
                            text = "Ashtakoota Guna Milan (36-Point Synastry)",
                            style = MaterialTheme.typography.titleLarge,
                            color = MaterialTheme.colorScheme.primary
                        )
                        Text(
                            text = "Dual-Chart Kundli Matching • Saved Chart Match • 8-Koota & Kuja Dosha",
                            style = MaterialTheme.typography.bodySmall,
                            color = MaterialTheme.colorScheme.onSurfaceVariant
                        )
                    }
                }
            }

            // Mode Switcher Row: Dual-Chart Input | Saved Charts | Quick Presets
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.spacedBy(8.dp)
            ) {
                SynastryPartnerInputMode.entries.forEach { mode ->
                    val labelText = if (mode == SynastryPartnerInputMode.SAVED_CHARTS && savedPartnerOptions.isNotEmpty()) {
                        "${mode.label} (${savedPartnerOptions.size})"
                    } else {
                        mode.label
                    }
                    FilterChip(
                        selected = inputMode == mode,
                        onClick = { inputMode = mode },
                        label = {
                            Text(
                                text = labelText,
                                maxLines = 1,
                                overflow = TextOverflow.Ellipsis
                            )
                        },
                        colors = FilterChipDefaults.filterChipColors(
                            selectedContainerColor = MaterialTheme.colorScheme.primary,
                            selectedLabelColor = MaterialTheme.colorScheme.onPrimary
                        ),
                        modifier = Modifier
                            .weight(1f)
                            .testTag("synastry_mode_${mode.name.lowercase()}")
                    )
                }
            }

            when (inputMode) {
                SynastryPartnerInputMode.CUSTOM_DUAL_CHART -> {
                    Surface(
                        color = MaterialTheme.colorScheme.surface.copy(alpha = 0.88f),
                        shape = RoundedCornerShape(14.dp),
                        modifier = Modifier
                            .fillMaxWidth()
                            .border(
                                1.dp,
                                MaterialTheme.colorScheme.primary.copy(alpha = 0.4f),
                                RoundedCornerShape(14.dp)
                            )
                    ) {
                        Column(
                            modifier = Modifier.padding(12.dp),
                            verticalArrangement = Arrangement.spacedBy(8.dp)
                        ) {
                            Text(
                                text = "Partner Chart Birth Details & Astral Coordinates",
                                style = MaterialTheme.typography.titleSmall,
                                fontWeight = FontWeight.Bold,
                                color = MaterialTheme.colorScheme.primary
                            )
                            Row(
                                modifier = Modifier.fillMaxWidth(),
                                horizontalArrangement = Arrangement.spacedBy(8.dp)
                            ) {
                                OutlinedTextField(
                                    value = partnerName,
                                    onValueChange = { partnerName = it },
                                    label = { Text("Partner Name") },
                                    singleLine = true,
                                    modifier = Modifier
                                        .weight(1f)
                                        .testTag("partner_name_input")
                                )
                                OutlinedTextField(
                                    value = partnerPlace,
                                    onValueChange = { partnerPlace = it },
                                    label = { Text("Partner Place") },
                                    singleLine = true,
                                    modifier = Modifier
                                        .weight(1f)
                                        .testTag("partner_place_input")
                                )
                            }
                            Row(
                                modifier = Modifier.fillMaxWidth(),
                                horizontalArrangement = Arrangement.spacedBy(8.dp),
                                verticalAlignment = Alignment.CenterVertically
                            ) {
                                OutlinedTextField(
                                    value = partnerDate,
                                    onValueChange = { partnerDate = it },
                                    label = { Text("Birth Date (YYYY-MM-DD)") },
                                    singleLine = true,
                                    modifier = Modifier
                                        .weight(1f)
                                        .testTag("partner_date_input")
                                )
                                OutlinedTextField(
                                    value = partnerTime,
                                    onValueChange = { partnerTime = it },
                                    label = { Text("Time (HH:MM:SS)") },
                                    singleLine = true,
                                    modifier = Modifier
                                        .weight(1f)
                                        .testTag("partner_time_input")
                                )
                            }
                            // Partner Quick City Presets
                            LazyRow(horizontalArrangement = Arrangement.spacedBy(6.dp)) {
                                items(DEFAULT_CITY_PRESETS.take(12)) { city ->
                                    FilterChip(
                                        selected = partnerPlace.equals(city.name, ignoreCase = true),
                                        onClick = { partnerPlace = city.name },
                                        label = { Text(city.name, style = MaterialTheme.typography.labelSmall) }
                                    )
                                }
                            }

                            val isPartnerLoading = partnerSynastryState is PartnerSynastryUiState.Loading
                            Button(
                                onClick = {
                                    if (onCalculatePartnerApi != null) {
                                        onCalculatePartnerApi(partnerName, partnerDate, partnerTime, partnerPlace)
                                    } else {
                                        val derived = computePartnerProfileFromBirthDetails(
                                            partnerName = partnerName,
                                            date = partnerDate,
                                            time = partnerTime,
                                            place = partnerPlace
                                        )
                                        customNakIdx = derived.nakshatraIndex
                                        customPada = derived.pada
                                        customMoonRasiNum = derived.moonRasi.number
                                        customMarsHouse = derived.marsHouse
                                    }
                                },
                                enabled = !isPartnerLoading,
                                modifier = Modifier
                                    .fillMaxWidth()
                                    .testTag("compute_partner_ephemeris_button"),
                                colors = ButtonDefaults.buttonColors(
                                    containerColor = MaterialTheme.colorScheme.primary,
                                    contentColor = MaterialTheme.colorScheme.onPrimary
                                )
                            ) {
                                if (isPartnerLoading) {
                                    CircularProgressIndicator(
                                        modifier = Modifier.size(16.dp),
                                        strokeWidth = 2.dp,
                                        color = MaterialTheme.colorScheme.onPrimary
                                    )
                                    Spacer(modifier = Modifier.width(8.dp))
                                    Text("Calculating Partner Ephemeris via Live API…")
                                } else {
                                    Icon(
                                        imageVector = Icons.Default.AutoAwesome,
                                        contentDescription = null,
                                        modifier = Modifier.size(16.dp)
                                    )
                                    Spacer(modifier = Modifier.width(6.dp))
                                    Text("Calculate Live Partner Chart (Ephemeris API)")
                                }
                            }

                            when (partnerSynastryState) {
                                is PartnerSynastryUiState.Success -> {
                                    val pChart = partnerSynastryState.parsed
                                    val pMoon = pChart.grahas.firstOrNull { it.id == "moon" }
                                    Surface(
                                        color = Color(0xFF10B981).copy(alpha = 0.14f),
                                        shape = RoundedCornerShape(10.dp),
                                        modifier = Modifier
                                            .fillMaxWidth()
                                            .testTag("partner_live_ephemeris_badge")
                                    ) {
                                        Text(
                                            text = "✓ Live Sidereal Ephemeris Verified (${partnerSynastryState.partnerName} • ${partnerSynastryState.partnerPlace}): " +
                                                "Lagna ${pChart.lagnaRasi.sanskritName}, Moon ${pMoon?.rasi?.sanskritName ?: "—"} " +
                                                "(${GlobalAstrologySuiteEngine.NAKSHATRA_NAMES[partnerSynastryState.nakshatraIndex]} P${partnerSynastryState.pada}), " +
                                                "Navamsa ${pChart.navamsaLagnaRasi.sanskritName}, Mars H${partnerSynastryState.marsHouse}",
                                            style = MaterialTheme.typography.labelSmall,
                                            fontWeight = FontWeight.SemiBold,
                                            color = Color(0xFF10B981),
                                            modifier = Modifier.padding(10.dp)
                                        )
                                    }
                                }
                                is PartnerSynastryUiState.Error -> {
                                    Surface(
                                        color = MaterialTheme.colorScheme.errorContainer,
                                        shape = RoundedCornerShape(10.dp),
                                        modifier = Modifier.fillMaxWidth()
                                    ) {
                                        Text(
                                            text = partnerSynastryState.message,
                                            style = MaterialTheme.typography.labelSmall,
                                            color = MaterialTheme.colorScheme.onErrorContainer,
                                            modifier = Modifier.padding(10.dp)
                                        )
                                    }
                                }
                                else -> Unit
                            }

                            // Manual Fine-Tuning Selectors for Partner Moon Sign, Janma Nakshatra, Pada & Mars House
                            Text(
                                text = "Partner Janma Nakshatra (Star 1–27) & Pada:",
                                style = MaterialTheme.typography.labelSmall,
                                color = MaterialTheme.colorScheme.onSurfaceVariant
                            )
                            LazyRow(horizontalArrangement = Arrangement.spacedBy(6.dp)) {
                                items(GlobalAstrologySuiteEngine.NAKSHATRA_NAMES.size) { nIdx ->
                                    val starName = GlobalAstrologySuiteEngine.NAKSHATRA_NAMES[nIdx]
                                    FilterChip(
                                        selected = customNakIdx == nIdx,
                                        onClick = {
                                            customNakIdx = nIdx
                                            customMoonRasiNum = ((nIdx * 4 + (customPada - 1)) / 9).coerceIn(0, 11) + 1
                                        },
                                        label = { Text("${nIdx + 1}. $starName") },
                                        colors = FilterChipDefaults.filterChipColors(
                                            selectedContainerColor = MaterialTheme.colorScheme.primaryContainer,
                                            selectedLabelColor = MaterialTheme.colorScheme.onPrimaryContainer
                                        )
                                    )
                                }
                            }

                            Row(
                                modifier = Modifier.fillMaxWidth(),
                                horizontalArrangement = Arrangement.SpaceBetween,
                                verticalAlignment = Alignment.CenterVertically
                            ) {
                                Row(
                                    horizontalArrangement = Arrangement.spacedBy(4.dp),
                                    verticalAlignment = Alignment.CenterVertically
                                ) {
                                    Text(
                                        text = "Pada:",
                                        style = MaterialTheme.typography.labelSmall,
                                        color = MaterialTheme.colorScheme.onSurfaceVariant
                                    )
                                    (1..4).forEach { p ->
                                        FilterChip(
                                            selected = customPada == p,
                                            onClick = {
                                                customPada = p
                                                customMoonRasiNum = ((customNakIdx * 4 + (p - 1)) / 9).coerceIn(0, 11) + 1
                                            },
                                            label = { Text("P$p") }
                                        )
                                    }
                                }

                                Row(
                                    horizontalArrangement = Arrangement.spacedBy(4.dp),
                                    verticalAlignment = Alignment.CenterVertically
                                ) {
                                    Text(
                                        text = "Mars H#:",
                                        style = MaterialTheme.typography.labelSmall,
                                        color = MaterialTheme.colorScheme.onSurfaceVariant
                                    )
                                    Surface(
                                        color = MaterialTheme.colorScheme.surfaceVariant,
                                        shape = RoundedCornerShape(8.dp),
                                        modifier = Modifier.clickable {
                                            customMarsHouse = ((customMarsHouse - 2).mod(12)) + 1
                                        }
                                    ) {
                                        Text(
                                            text = "◀",
                                            style = MaterialTheme.typography.labelSmall,
                                            modifier = Modifier.padding(horizontal = 8.dp, vertical = 4.dp)
                                        )
                                    }
                                    Text(
                                        text = "H$customMarsHouse",
                                        fontFamily = JetBrainsMonoFontFamily,
                                        style = MaterialTheme.typography.labelMedium,
                                        fontWeight = FontWeight.Bold,
                                        color = MaterialTheme.colorScheme.primary
                                    )
                                    Surface(
                                        color = MaterialTheme.colorScheme.surfaceVariant,
                                        shape = RoundedCornerShape(8.dp),
                                        modifier = Modifier.clickable {
                                            customMarsHouse = (customMarsHouse % 12) + 1
                                        }
                                    ) {
                                        Text(
                                            text = "▶",
                                            style = MaterialTheme.typography.labelSmall,
                                            modifier = Modifier.padding(horizontal = 8.dp, vertical = 4.dp)
                                        )
                                    }
                                }
                            }

                            Text(
                                text = "Partner Moon Rasi (${RasiInfo.fromNumber(customMoonRasiNum).displayTitle(terminologyMode)}):",
                                style = MaterialTheme.typography.labelSmall,
                                color = MaterialTheme.colorScheme.onSurfaceVariant
                            )
                            LazyRow(horizontalArrangement = Arrangement.spacedBy(6.dp)) {
                                items(RasiInfo.entries) { rasiOption ->
                                    FilterChip(
                                        selected = customMoonRasiNum == rasiOption.number,
                                        onClick = { customMoonRasiNum = rasiOption.number },
                                        label = {
                                            Text("${rasiOption.symbol} ${rasiOption.displayTitle(terminologyMode)}")
                                        }
                                    )
                                }
                            }
                        }
                    }
                }

                SynastryPartnerInputMode.SAVED_CHARTS -> {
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
                            verticalArrangement = Arrangement.spacedBy(8.dp)
                        ) {
                            if (savedPartnerOptions.isEmpty()) {
                                Text(
                                    text = "No Saved Charts Yet — Tap 'Save Chart' at the top of the Kundli screen to save any native's horoscope, then select it here for instant Dual-Chart Synastry!",
                                    style = MaterialTheme.typography.bodySmall,
                                    color = MaterialTheme.colorScheme.onSurfaceVariant
                                )
                            } else {
                                Text(
                                    text = "Select a Saved Horoscope (Local Room or Cloud Firestore) as Partner:",
                                    style = MaterialTheme.typography.labelMedium,
                                    fontWeight = FontWeight.Bold,
                                    color = MaterialTheme.colorScheme.secondary
                                )
                                LazyRow(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                                    items(savedPartnerOptions.size) { idx ->
                                        val opt = savedPartnerOptions[idx]
                                        FilterChip(
                                            selected = selectedSavedPartnerIdx == idx,
                                            onClick = { selectedSavedPartnerIdx = idx },
                                            label = {
                                                Text("[${opt.sourceBadge}] ${opt.label}")
                                            },
                                            colors = FilterChipDefaults.filterChipColors(
                                                selectedContainerColor = MaterialTheme.colorScheme.secondaryContainer,
                                                selectedLabelColor = MaterialTheme.colorScheme.onSecondaryContainer
                                            )
                                        )
                                    }
                                }
                                val chosen = savedPartnerOptions[
                                    selectedSavedPartnerIdx.coerceIn(0, savedPartnerOptions.lastIndex)
                                ]
                                Text(
                                    text = "Matched Chart: ${chosen.label} • ${chosen.place} (${chosen.date} ${chosen.time}) • Moon: ${chosen.profile.moonRasi.displayTitle(terminologyMode)} • Mars: H${chosen.profile.marsHouse}",
                                    style = MaterialTheme.typography.labelSmall,
                                    color = MaterialTheme.colorScheme.primary
                                )
                            }
                        }
                    }
                }

                SynastryPartnerInputMode.GLOBAL_PRESETS -> {
                    Text(
                        text = "Select Partner Profile or Shift Partner Janma Nakshatra:",
                        style = MaterialTheme.typography.labelMedium,
                        color = MaterialTheme.colorScheme.onSurfaceVariant
                    )
                    LazyRow(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                        items(GlobalAstrologySuiteEngine.PARTNER_PRESETS.size) { idx ->
                            val preset = GlobalAstrologySuiteEngine.PARTNER_PRESETS[idx]
                            FilterChip(
                                selected = selectedPresetIdx == idx,
                                onClick = {
                                    selectedPresetIdx = idx
                                    customNakOffset = 0
                                },
                                label = { Text(preset.name) },
                                colors = FilterChipDefaults.filterChipColors(
                                    selectedContainerColor = MaterialTheme.colorScheme.primaryContainer,
                                    selectedLabelColor = MaterialTheme.colorScheme.onPrimaryContainer
                                )
                            )
                        }
                    }

                    Row(
                        modifier = Modifier.fillMaxWidth(),
                        horizontalArrangement = Arrangement.SpaceBetween,
                        verticalAlignment = Alignment.CenterVertically
                    ) {
                        Text(
                            text = "Partner Moon: ${activePartner.moonRasi.symbol} ${activePartner.moonRasi.displayTitle(terminologyMode)} • ${matchReport.partnerNakshatra}",
                            style = MaterialTheme.typography.labelMedium,
                            color = MaterialTheme.colorScheme.secondary
                        )
                        Row(horizontalArrangement = Arrangement.spacedBy(6.dp)) {
                            Surface(
                                color = MaterialTheme.colorScheme.surface,
                                shape = RoundedCornerShape(8.dp),
                                modifier = Modifier
                                    .border(1.dp, MaterialTheme.colorScheme.outline.copy(alpha = 0.4f), RoundedCornerShape(8.dp))
                                    .clickable { customNakOffset = (customNakOffset - 1).mod(27) }
                            ) {
                                Text(
                                    text = "◀ Prev Star",
                                    style = MaterialTheme.typography.labelSmall,
                                    modifier = Modifier.padding(horizontal = 8.dp, vertical = 4.dp)
                                )
                            }
                            Surface(
                                color = MaterialTheme.colorScheme.surface,
                                shape = RoundedCornerShape(8.dp),
                                modifier = Modifier
                                    .border(1.dp, MaterialTheme.colorScheme.outline.copy(alpha = 0.4f), RoundedCornerShape(8.dp))
                                    .clickable { customNakOffset = (customNakOffset + 1).mod(27) }
                            ) {
                                Text(
                                    text = "Next Star ▶",
                                    style = MaterialTheme.typography.labelSmall,
                                    modifier = Modifier.padding(horizontal = 8.dp, vertical = 4.dp)
                                )
                            }
                        }
                    }
                }
            }

            // Total Score Verdict Banner
            Surface(
                color = MaterialTheme.colorScheme.surface,
                shape = RoundedCornerShape(16.dp),
                modifier = Modifier
                    .fillMaxWidth()
                    .border(
                        1.dp,
                        MaterialTheme.colorScheme.primary.copy(alpha = 0.6f),
                        RoundedCornerShape(16.dp)
                    )
            ) {
                Column(
                    modifier = Modifier.padding(14.dp),
                    verticalArrangement = Arrangement.spacedBy(6.dp)
                ) {
                    Row(
                        modifier = Modifier.fillMaxWidth(),
                        horizontalArrangement = Arrangement.SpaceBetween,
                        verticalAlignment = Alignment.CenterVertically
                    ) {
                        Column(modifier = Modifier.weight(1f)) {
                            Text(
                                text = matchReport.compatibilityVerdict,
                                style = MaterialTheme.typography.titleSmall,
                                fontWeight = FontWeight.Bold,
                                color = MaterialTheme.colorScheme.primary
                            )
                            Text(
                                text = matchReport.manglikCompatibilityNote,
                                style = MaterialTheme.typography.bodySmall,
                                color = MaterialTheme.colorScheme.onSurfaceVariant
                            )
                        }
                        Surface(
                            color = MaterialTheme.colorScheme.primaryContainer,
                            shape = CircleShape
                        ) {
                            Text(
                                text = String.format(Locale.US, "%.1f / 36", matchReport.totalPoints),
                                fontFamily = JetBrainsMonoFontFamily,
                                style = MaterialTheme.typography.titleMedium,
                                fontWeight = FontWeight.Bold,
                                color = MaterialTheme.colorScheme.onPrimaryContainer,
                                modifier = Modifier.padding(horizontal = 14.dp, vertical = 8.dp)
                            )
                        }
                    }
                    LinearProgressIndicator(
                        progress = { (matchReport.totalPoints / 36.0).toFloat().coerceIn(0.05f, 1f) },
                        modifier = Modifier
                            .fillMaxWidth()
                            .height(6.dp)
                            .clip(RoundedCornerShape(50)),
                        color = MaterialTheme.colorScheme.primary,
                        trackColor = MaterialTheme.colorScheme.outline.copy(alpha = 0.25f)
                    )
                }
            }

            // 8 Kootas Detailed Breakdown
            Column(verticalArrangement = Arrangement.spacedBy(6.dp)) {
                matchReport.kootas.forEach { koota ->
                    Surface(
                        color = MaterialTheme.colorScheme.surface.copy(alpha = 0.8f),
                        shape = RoundedCornerShape(10.dp),
                        modifier = Modifier.fillMaxWidth()
                    ) {
                        Column(
                            modifier = Modifier.padding(horizontal = 12.dp, vertical = 8.dp),
                            verticalArrangement = Arrangement.spacedBy(2.dp)
                        ) {
                            Row(
                                modifier = Modifier.fillMaxWidth(),
                                horizontalArrangement = Arrangement.SpaceBetween,
                                verticalAlignment = Alignment.CenterVertically
                            ) {
                                Text(
                                    text = "${koota.kootaName} • ${koota.domain}",
                                    style = MaterialTheme.typography.labelLarge,
                                    fontWeight = FontWeight.SemiBold,
                                    color = MaterialTheme.colorScheme.onSurface
                                )
                                Text(
                                    text = "${koota.obtainedPoints} / ${koota.maxPoints.toInt()}",
                                    fontFamily = JetBrainsMonoFontFamily,
                                    style = MaterialTheme.typography.labelMedium,
                                    fontWeight = FontWeight.Bold,
                                    color = if (koota.obtainedPoints >= koota.maxPoints * 0.6) {
                                        MaterialTheme.colorScheme.secondary
                                    } else {
                                        MaterialTheme.colorScheme.primary
                                    }
                                )
                            }
                            Text(
                                text = "Native: ${koota.groomAttribute}  ⇄  Partner: ${koota.brideAttribute}",
                                style = MaterialTheme.typography.labelSmall,
                                color = MaterialTheme.colorScheme.primary
                            )
                            Text(
                                text = koota.pariharaOrNote,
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

/**
 * 3. Full KP (Krishnamurti Paddhati) 12-Bhava Cuspal Sub-Lord & Significator Matrix Card
 */
@Composable
fun KpCuspalAndSignificatorCard(
    parsed: ParsedHoroscope,
    modifier: Modifier = Modifier
) {
    val cusps = remember(parsed) { GlobalAstrologySuiteEngine.computeKpCuspalMatrix(parsed) }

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
                        MaterialTheme.colorScheme.primary.copy(alpha = 0.75f),
                        MaterialTheme.colorScheme.secondary.copy(alpha = 0.45f),
                        MaterialTheme.colorScheme.primary.copy(alpha = 0.75f)
                    )
                ),
                shape = RoundedCornerShape(22.dp)
            )
            .testTag("kp_cuspal_matrix_card"),
        shape = RoundedCornerShape(22.dp),
        colors = CardDefaults.cardColors(
            containerColor = MaterialTheme.colorScheme.surfaceVariant.copy(alpha = 0.90f)
        )
    ) {
        Column(
            modifier = Modifier
                .fillMaxWidth()
                .padding(16.dp),
            verticalArrangement = Arrangement.spacedBy(10.dp)
        ) {
            Row(verticalAlignment = Alignment.CenterVertically) {
                Icon(
                    imageVector = Icons.Default.TableChart,
                    contentDescription = null,
                    tint = MaterialTheme.colorScheme.primary
                )
                Spacer(modifier = Modifier.width(8.dp))
                Column {
                    Text(
                        text = "KP 12-Bhava Cuspal Sub-Lords & Significators",
                        style = MaterialTheme.typography.titleLarge,
                        color = MaterialTheme.colorScheme.primary
                    )
                    Text(
                        text = "Krishnamurti Paddhati (249-Sub System) • Sign, Star, Sub, SSL & 4-Step Significators",
                        style = MaterialTheme.typography.bodySmall,
                        color = MaterialTheme.colorScheme.onSurfaceVariant
                    )
                }
            }

            Column(verticalArrangement = Arrangement.spacedBy(6.dp)) {
                cusps.forEach { cusp ->
                    Surface(
                        color = MaterialTheme.colorScheme.surface.copy(alpha = 0.85f),
                        shape = RoundedCornerShape(10.dp),
                        modifier = Modifier
                            .fillMaxWidth()
                            .border(
                                1.dp,
                                if (cusp.houseNumber in setOf(1, 7, 10)) {
                                    MaterialTheme.colorScheme.primary.copy(alpha = 0.45f)
                                } else {
                                    MaterialTheme.colorScheme.outline.copy(alpha = 0.22f)
                                },
                                RoundedCornerShape(10.dp)
                            )
                    ) {
                        Column(
                            modifier = Modifier.padding(horizontal = 12.dp, vertical = 8.dp),
                            verticalArrangement = Arrangement.spacedBy(3.dp)
                        ) {
                            Row(
                                modifier = Modifier.fillMaxWidth(),
                                horizontalArrangement = Arrangement.SpaceBetween,
                                verticalAlignment = Alignment.CenterVertically
                            ) {
                                Text(
                                    text = "Bhava ${cusp.houseNumber} • ${cusp.cuspRasi.symbol} ${cusp.cuspRasi.sanskritName} (${cusp.cuspDegreeFormatted})",
                                    style = MaterialTheme.typography.labelLarge,
                                    fontWeight = FontWeight.Bold,
                                    color = MaterialTheme.colorScheme.onSurface
                                )
                                Surface(
                                    color = MaterialTheme.colorScheme.primaryContainer,
                                    shape = RoundedCornerShape(50)
                                ) {
                                    Text(
                                        text = "Sub: ${cusp.subLord} • SSL: ${cusp.subSubLord}",
                                        fontFamily = JetBrainsMonoFontFamily,
                                        style = MaterialTheme.typography.labelSmall,
                                        fontWeight = FontWeight.Bold,
                                        color = MaterialTheme.colorScheme.onPrimaryContainer,
                                        modifier = Modifier.padding(horizontal = 8.dp, vertical = 2.dp)
                                    )
                                }
                            }
                            Text(
                                text = "Sign Lord: ${cusp.signLord} • Star Lord: ${cusp.starLord} • Significators: [${cusp.primarySignificators}]",
                                style = MaterialTheme.typography.labelSmall,
                                color = MaterialTheme.colorScheme.secondary
                            )
                            Text(
                                text = cusp.bhavaMatter,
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

/**
 * 4. Varshaphal (Tajika Annual Solar Return) & Daily Muhurta / Hora / Choghadiya Card
 */
@OptIn(ExperimentalLayoutApi::class)
@Composable
fun VarshaphalAndDailyMuhurtaCard(
    parsed: ParsedHoroscope,
    modifier: Modifier = Modifier
) {
    val currentYear = remember { LocalDate.now().year }
    var selectedYear by rememberSaveable { mutableIntStateOf(currentYear) }
    val years = remember(currentYear) { ((currentYear - 1)..(currentYear + 5)).toList() }

    val varshaphal = remember(parsed, selectedYear) {
        GlobalAstrologySuiteEngine.computeVarshaphal(parsed, selectedYear)
    }
    val muhurta = remember(parsed) {
        GlobalAstrologySuiteEngine.computeDailyMuhurtaAndHora(parsed)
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
                        MaterialTheme.colorScheme.primary.copy(alpha = 0.75f),
                        MaterialTheme.colorScheme.secondary.copy(alpha = 0.45f),
                        MaterialTheme.colorScheme.primary.copy(alpha = 0.75f)
                    )
                ),
                shape = RoundedCornerShape(22.dp)
            )
            .testTag("varshaphal_muhurta_card"),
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
                    imageVector = Icons.Default.CalendarMonth,
                    contentDescription = null,
                    tint = MaterialTheme.colorScheme.primary
                )
                Spacer(modifier = Modifier.width(8.dp))
                Column {
                    Text(
                        text = "Tajika Varshaphal & Daily Muhurta Almanac",
                        style = MaterialTheme.typography.titleLarge,
                        color = MaterialTheme.colorScheme.primary
                    )
                    Text(
                        text = "Annual Solar Return (Muntha, Varshesh, Mudda Dasha) & Choghadiya / Rahu Kaal",
                        style = MaterialTheme.typography.bodySmall,
                        color = MaterialTheme.colorScheme.onSurfaceVariant
                    )
                }
            }

            // Year Selector Row
            LazyRow(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                items(years) { yr ->
                    FilterChip(
                        selected = selectedYear == yr,
                        onClick = { selectedYear = yr },
                        label = { Text("Varsha $yr") },
                        colors = FilterChipDefaults.filterChipColors(
                            selectedContainerColor = MaterialTheme.colorScheme.primaryContainer,
                            selectedLabelColor = MaterialTheme.colorScheme.onPrimaryContainer
                        )
                    )
                }
            }

            // Varshaphal Summary Box
            Surface(
                color = MaterialTheme.colorScheme.surface,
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
                    Text(
                        text = "Varshaphal ${varshaphal.targetYear} (Age ${varshaphal.nativeAge} • Solar Return ${varshaphal.solarReturnDate})",
                        style = MaterialTheme.typography.titleSmall,
                        fontWeight = FontWeight.Bold,
                        color = MaterialTheme.colorScheme.primary
                    )
                    Text(
                        text = "Varsha Lagna: ${varshaphal.varshaLagna.symbol} ${varshaphal.varshaLagna.sanskritName} • Muntha: ${varshaphal.munthaRasi.sanskritName} (H${varshaphal.munthaHouseFromNatalLagna}) • Varsheshwara (Year Lord): ${varshaphal.varsheshwaraLord}",
                        style = MaterialTheme.typography.labelMedium,
                        color = MaterialTheme.colorScheme.secondary
                    )
                    Text(
                        text = varshaphal.yearThemeSummary,
                        style = MaterialTheme.typography.bodySmall,
                        color = MaterialTheme.colorScheme.onSurface
                    )

                    HorizontalDivider(color = MaterialTheme.colorScheme.outline.copy(alpha = 0.25f))
                    Text(
                        text = "Tajika 1-Year Mudda Dasha Sequence (${varshaphal.targetYear}):",
                        style = MaterialTheme.typography.labelSmall,
                        fontWeight = FontWeight.Bold,
                        color = MaterialTheme.colorScheme.primary
                    )
                    FlowRow(
                        horizontalArrangement = Arrangement.spacedBy(6.dp),
                        verticalArrangement = Arrangement.spacedBy(6.dp)
                    ) {
                        varshaphal.muddaDashas.forEach { md ->
                            Surface(
                                color = MaterialTheme.colorScheme.surfaceVariant,
                                shape = RoundedCornerShape(8.dp)
                            ) {
                                Text(
                                    text = "${md.lord} (${md.durationDays}d: ${md.startDate.substring(5)})",
                                    fontFamily = JetBrainsMonoFontFamily,
                                    style = MaterialTheme.typography.labelSmall,
                                    modifier = Modifier.padding(horizontal = 8.dp, vertical = 4.dp)
                                )
                            }
                        }
                    }
                }
            }

            // Daily Muhurta, Rahu Kaal & Choghadiya Section
            Surface(
                color = MaterialTheme.colorScheme.surface.copy(alpha = 0.85f),
                shape = RoundedCornerShape(14.dp),
                modifier = Modifier.fillMaxWidth()
            ) {
                Column(
                    modifier = Modifier.padding(12.dp),
                    verticalArrangement = Arrangement.spacedBy(6.dp)
                ) {
                    Row(verticalAlignment = Alignment.CenterVertically) {
                        Icon(
                            imageVector = Icons.Default.AccessTime,
                            contentDescription = null,
                            tint = MaterialTheme.colorScheme.secondary,
                            modifier = Modifier.size(18.dp)
                        )
                        Spacer(modifier = Modifier.width(6.dp))
                        Text(
                            text = "Muhurta, Hora & Choghadiya (${muhurta.varaName} • Lord: ${muhurta.varaLord})",
                            style = MaterialTheme.typography.titleSmall,
                            fontWeight = FontWeight.Bold,
                            color = MaterialTheme.colorScheme.secondary
                        )
                    }
                    Text(
                        text = "✦ Abhijit: ${muhurta.abhijitMuhurta}  •  Brahma: ${muhurta.brahmaMuhurta}",
                        style = MaterialTheme.typography.labelSmall,
                        color = MaterialTheme.colorScheme.primary
                    )
                    Text(
                        text = "⚠ Rahu Kaal: ${muhurta.rahuKaal}  •  Yamaganda: ${muhurta.yamagandaKaal}  •  Gulika: ${muhurta.gulikaKaal}",
                        style = MaterialTheme.typography.labelSmall,
                        color = MaterialTheme.colorScheme.onSurfaceVariant
                    )
                    Text(
                        text = "🕰 Active Natal Hora: ${muhurta.activeHoraLord}",
                        style = MaterialTheme.typography.labelSmall,
                        fontWeight = FontWeight.SemiBold,
                        color = MaterialTheme.colorScheme.onSurface
                    )

                    FlowRow(
                        modifier = Modifier.fillMaxWidth(),
                        maxItemsInEachRow = 2,
                        horizontalArrangement = Arrangement.spacedBy(8.dp),
                        verticalArrangement = Arrangement.spacedBy(6.dp)
                    ) {
                        muhurta.dayChoghadiyas.forEach { slot ->
                            Surface(
                                modifier = Modifier.weight(1f),
                                color = if (slot.isAuspicious) {
                                    MaterialTheme.colorScheme.secondaryContainer.copy(alpha = 0.4f)
                                } else {
                                    MaterialTheme.colorScheme.surfaceVariant.copy(alpha = 0.6f)
                                },
                                shape = RoundedCornerShape(8.dp)
                            ) {
                                Column(modifier = Modifier.padding(horizontal = 8.dp, vertical = 5.dp)) {
                                    Text(
                                        text = "${slot.name} (${slot.ruler}) • ${slot.timeWindow}",
                                        style = MaterialTheme.typography.labelSmall,
                                        fontWeight = FontWeight.Bold,
                                        color = if (slot.isAuspicious) MaterialTheme.colorScheme.secondary else MaterialTheme.colorScheme.onSurfaceVariant,
                                        maxLines = 1,
                                        overflow = TextOverflow.Ellipsis
                                    )
                                    Text(
                                        text = slot.quality,
                                        style = MaterialTheme.typography.labelSmall,
                                        color = MaterialTheme.colorScheme.onSurface,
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
    }
}

/**
 * 5. Global Horoscope Dossier & Printable PDF Export Card
 */
@OptIn(ExperimentalLayoutApi::class)
@Composable
fun GlobalReportExportCard(
    nativeName: String,
    parsed: ParsedHoroscope,
    aiSummary: String? = null,
    modifier: Modifier = Modifier
) {
    val context = LocalContext.current
    var copiedBanner by remember { mutableStateOf(false) }

    Card(
        modifier = modifier
            .border(
                1.dp,
                MaterialTheme.colorScheme.primary.copy(alpha = 0.6f),
                RoundedCornerShape(18.dp)
            )
            .testTag("global_report_export_card"),
        shape = RoundedCornerShape(18.dp),
        colors = CardDefaults.cardColors(
            containerColor = MaterialTheme.colorScheme.surfaceVariant.copy(alpha = 0.9f)
        )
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
                Icon(
                    imageVector = Icons.Default.AutoAwesome,
                    contentDescription = null,
                    tint = MaterialTheme.colorScheme.primary,
                    modifier = Modifier.size(20.dp)
                )
                Text(
                    text = "Creative Complete Astrology Guide PDF (Rules, Meanings & Sources)",
                    style = MaterialTheme.typography.titleSmall,
                    fontWeight = FontWeight.Bold,
                    color = MaterialTheme.colorScheme.primary
                )
            }
            Text(
                text = "Auto-paginating, illustrated Royal Ivory & Navy handbook in simple, easy-to-understand English with zero truncated text: Cover & 3-Step Guide, D-1 & D-9 vector charts, 4-Pillar Purushartha & 12-House SAV graphs, all 12 interpretation rules explained simply, all 9 planets with Shadbala bars, full 11-part life chapters, Laghu Parashari rulebook, every active Yoga/Dosha & timing, 120-year Dasha + Gochara + Varshaphal + 4 Horizons, all specialist systems (KP, Jaimini, Nadi, BTR, Panchapakshi), and every chart-matched Classical Shastra source (#30–#64).",
                style = MaterialTheme.typography.bodySmall,
                color = MaterialTheme.colorScheme.onSurfaceVariant
            )

            FlowRow(
                horizontalArrangement = Arrangement.spacedBy(6.dp),
                verticalArrangement = Arrangement.spacedBy(6.dp)
            ) {
                listOf(
                    "Simple Language",
                    "All 12 Rules",
                    "Visual Charts & Bars",
                    "All 35 Shastra Sources",
                    "Zero Missing Info"
                ).forEach { badge ->
                    Surface(
                        color = MaterialTheme.colorScheme.primary.copy(alpha = 0.12f),
                        shape = RoundedCornerShape(999.dp)
                    ) {
                        Text(
                            text = badge,
                            style = MaterialTheme.typography.labelSmall,
                            fontWeight = FontWeight.SemiBold,
                            color = MaterialTheme.colorScheme.primary,
                            modifier = Modifier.padding(horizontal = 9.dp, vertical = 4.dp)
                        )
                    }
                }
            }

            // Primary Action: Export & Share Complete Creative Guide PDF (.pdf)
            Button(
                onClick = {
                    CompleteAstrologyGuidePdfExporter.exportAndShareCompleteGuidePdf(
                        context = context,
                        nativeName = nativeName,
                        parsed = parsed,
                        aiSummary = aiSummary
                    )
                },
                modifier = Modifier
                    .fillMaxWidth()
                    .heightIn(min = 48.dp)
                    .testTag("export_complete_guide_pdf_button"),
                colors = ButtonDefaults.buttonColors(
                    containerColor = MaterialTheme.colorScheme.primary,
                    contentColor = MaterialTheme.colorScheme.onPrimary
                )
            ) {
                Icon(
                    imageVector = Icons.Default.PictureAsPdf,
                    contentDescription = "Export Complete Guide PDF",
                    modifier = Modifier.size(18.dp)
                )
                Spacer(modifier = Modifier.width(8.dp))
                Text(
                    text = "Export Complete Rules & Sources Guide PDF",
                    fontWeight = FontWeight.Bold
                )
            }

            // Secondary Action: Quick 3-Page Compact Summary PDF
            OutlinedButton(
                onClick = {
                    HoroscopePdfExporter.exportAndSharePdf(
                        context = context,
                        nativeName = nativeName,
                        parsed = parsed,
                        aiSummary = aiSummary
                    )
                },
                modifier = Modifier
                    .fillMaxWidth()
                    .heightIn(min = 48.dp)
                    .testTag("export_pdf_horoscope_button")
            ) {
                Icon(
                    imageVector = Icons.Default.PictureAsPdf,
                    contentDescription = "Export Quick 3-Page PDF",
                    modifier = Modifier.size(16.dp)
                )
                Spacer(modifier = Modifier.width(8.dp))
                Text(
                    text = "Quick 3-Page Compact Summary PDF",
                    fontWeight = FontWeight.SemiBold
                )
            }

            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.spacedBy(10.dp)
            ) {
                OutlinedButton(
                    onClick = {
                        val reportText = GlobalAstrologySuiteEngine.buildGlobalHoroscopeReportText(
                            nativeName = nativeName,
                            parsed = parsed,
                            aiSummary = aiSummary
                        )
                        val sendIntent = Intent(Intent.ACTION_SEND).apply {
                            type = "text/plain"
                            putExtra(Intent.EXTRA_SUBJECT, "Vedic & KP Horoscope Dossier - $nativeName")
                            putExtra(Intent.EXTRA_TEXT, reportText)
                        }
                        context.startActivity(Intent.createChooser(sendIntent, "Share Global Horoscope Report"))
                    },
                    modifier = Modifier
                        .weight(1f)
                        .heightIn(min = 48.dp)
                        .testTag("share_global_report_button")
                ) {
                    Icon(
                        imageVector = Icons.Default.Share,
                        contentDescription = null,
                        modifier = Modifier.size(16.dp)
                    )
                    Spacer(modifier = Modifier.width(6.dp))
                    Text("Share Text")
                }

                OutlinedButton(
                    onClick = {
                        val reportText = GlobalAstrologySuiteEngine.buildGlobalHoroscopeReportText(
                            nativeName = nativeName,
                            parsed = parsed,
                            aiSummary = aiSummary
                        )
                        val clipboard = context.getSystemService(Context.CLIPBOARD_SERVICE) as? ClipboardManager
                        clipboard?.setPrimaryClip(ClipData.newPlainText("Vedic Horoscope Dossier", reportText))
                        copiedBanner = true
                    },
                    modifier = Modifier
                        .heightIn(min = 48.dp)
                        .testTag("copy_global_report_button")
                ) {
                    Icon(
                        imageVector = Icons.Default.ContentCopy,
                        contentDescription = null,
                        modifier = Modifier.size(16.dp)
                    )
                    Spacer(modifier = Modifier.width(6.dp))
                    Text(if (copiedBanner) "Copied!" else "Copy Text")
                }
            }
        }
    }
}
