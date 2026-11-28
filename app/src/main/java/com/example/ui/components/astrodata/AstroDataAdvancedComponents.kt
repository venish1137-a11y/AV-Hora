package com.example.ui.components.astrodata

import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.AccountTree
import androidx.compose.material.icons.filled.AutoAwesome
import androidx.compose.material.icons.filled.BarChart
import androidx.compose.material.icons.filled.Grid4x4
import androidx.compose.material.icons.filled.GridOn
import androidx.compose.material.icons.filled.HomeWork
import androidx.compose.material.icons.filled.Radar
import androidx.compose.material.icons.filled.Schedule
import androidx.compose.material3.HorizontalDivider
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import com.example.data.model.RasiInfo
import com.example.data.registry.AstrologyDataSnapshot
import com.example.data.registry.RegistryValidationStatus
import com.example.ui.designsystem.AvHoraDataTable
import com.example.ui.designsystem.AvHoraMetricTile
import com.example.ui.designsystem.AvHoraResponsiveGrid
import com.example.ui.designsystem.AvHoraStatusBadge
import com.example.ui.designsystem.AvHoraTableColumn
import com.example.ui.designsystem.AvHoraTheme
import com.example.ui.designsystem.AvHoraTone
import java.util.Locale

// =============================================================================
// 9. DIVISIONAL CHARTS COMPONENT
// =============================================================================

@Composable
fun DivisionalChartsComponent(
    snapshot: AstrologyDataSnapshot,
    onOpenDestination: (() -> Unit)? = null,
    modifier: Modifier = Modifier
) {
    val charts = snapshot.parsed.divisionalCharts
    val expectedCodes = listOf("D-1", "D-2", "D-3", "D-4", "D-7", "D-9", "D-10", "D-12", "D-16", "D-20", "D-24", "D-27", "D-30", "D-40", "D-45", "D-60")
    val returnedCodes = charts.map { it.code.uppercase() }.toSet()
    val missingCodes = expectedCodes.filter { it !in returnedCodes }
    val status = when {
        charts.isEmpty() -> RegistryValidationStatus.MISSING_DATA
        snapshot.navamsaLongitudeConflicts.isNotEmpty() -> RegistryValidationStatus.CONFLICTING_SOURCES
        else -> RegistryValidationStatus.AVAILABLE_VERIFIED
    }

    AstroDataModuleShell(
        moduleIndex = 9,
        title = "Divisional Charts (Shodashavarga)",
        subtitle = "Harmonic Varga charts returned by the backend ephemeris, clearly separating available vs unreturned divisions.",
        tradition = "Parashari Vedic",
        source = "Jagannatha Hora API (/horoscope)",
        settings = "Parashari Shodashavarga (D-1 through D-60)",
        unit = "Lagna & Planet Signs (1–12)",
        status = status,
        icon = Icons.Default.GridOn,
        destinationLabel = "Divisional Atlas",
        onOpenDestination = onOpenDestination,
        testTag = "astro_component_divisional",
        modifier = modifier
    ) {
        if (snapshot.navamsaLongitudeConflicts.isNotEmpty()) {
            AstroUnavailableDataNotice(
                title = "D-9 Boundary Divergence (${snapshot.navamsaLongitudeConflicts.size} body)",
                reason = snapshot.navamsaLongitudeConflicts.joinToString(" · ") + ". API D-9 signs are preserved verbatim.",
                status = RegistryValidationStatus.CONFLICTING_SOURCES
            )
        }
        if (charts.isEmpty()) {
            AstroUnavailableDataNotice(
                title = "Divisional Charts Absent from Response",
                reason = "No divisional chart objects were parsed from the API payload. Missing Vargas are never invented.",
                status = RegistryValidationStatus.MISSING_DATA
            )
        } else {
            AvHoraDataTable(
                rows = charts.take(12),
                columns = listOf(
                    AvHoraTableColumn(
                        id = "varga",
                        title = "Varga",
                        width = 72.dp,
                        isMonospace = true,
                        sortKey = { it.code },
                        valueProvider = { it.code }
                    ),
                    AvHoraTableColumn(
                        id = "title",
                        title = "Chart Title",
                        width = 148.dp,
                        valueProvider = { it.title }
                    ),
                    AvHoraTableColumn(
                        id = "lagna",
                        title = "Varga Lagna",
                        width = 112.dp,
                        valueProvider = { it.lagnaRasi.sanskritName }
                    ),
                    AvHoraTableColumn(
                        id = "bodies",
                        title = "Bodies",
                        width = 74.dp,
                        alignment = TextAlign.End,
                        isMonospace = true,
                        sortKey = { it.grahas.size },
                        valueProvider = { "${it.grahas.size}" }
                    )
                ),
                testTag = "astro_table_divisional"
            )
            if (missingCodes.isNotEmpty()) {
                val c = AvHoraTheme.colors
                Text(
                    text = "Not returned in active API payload: ${missingCodes.joinToString(", ")}",
                    style = AvHoraTheme.typography.caption,
                    color = c.inkMuted
                )
            }
        }
    }
}

// =============================================================================
// 10. SHADBALA COMPONENT
// =============================================================================

@Composable
fun ShadbalaComponent(
    snapshot: AstrologyDataSnapshot,
    onOpenDestination: (() -> Unit)? = null,
    modifier: Modifier = Modifier
) {
    val metrics = snapshot.shastra.planetMetrics
    val rows = snapshot.parsed.grahas.mapNotNull { g -> metrics[g.id]?.let { g to it } }

    AstroDataModuleShell(
        moduleIndex = 10,
        title = "Shadbala Planetary Strength",
        subtitle = "Displays the local heuristic strength composite while explicitly reporting that classical 6-fold Parashari Shadbala sub-balas are unsupported.",
        tradition = "Parashari Vedic (BPHS Ch. 27)",
        source = "VedicShastraEngine (Local Heuristic) · 6-Fold Unsupported",
        settings = "Heuristic dignity/Digbala/retrograde/Vargottama model (68–165%)",
        unit = "Approx. Rupas & %",
        status = if (rows.isEmpty()) RegistryValidationStatus.MISSING_DATA else RegistryValidationStatus.AVAILABLE_UNVERIFIED,
        icon = Icons.Default.BarChart,
        destinationLabel = "Planets Strength",
        onOpenDestination = onOpenDestination,
        testTag = "astro_component_shadbala",
        modifier = modifier
    ) {
        AstroUnavailableDataNotice(
            title = "Classical 6-Fold Shadbala Sub-Balas Not Implemented",
            reason = "Sthana, Dig, Kala, Cheshta, Naisargika, and Drik Bala are not individually computed in the current engine. The table below is a local heuristic composite only — missing sub-balas are NOT filled with zeros.",
            status = RegistryValidationStatus.AVAILABLE_UNVERIFIED
        )
        if (rows.isNotEmpty()) {
            AvHoraDataTable(
                rows = rows,
                columns = listOf(
                    AvHoraTableColumn(
                        id = "body",
                        title = "Body",
                        width = 104.dp,
                        sortKey = { it.first.name },
                        valueProvider = { "${it.first.symbol} ${it.first.name}" }
                    ),
                    AvHoraTableColumn(
                        id = "rupas",
                        title = "Approx Rupas",
                        width = 108.dp,
                        alignment = TextAlign.End,
                        isMonospace = true,
                        sortKey = { it.second.shadbalaRupas },
                        valueProvider = { String.format(Locale.US, "%.2f", it.second.shadbalaRupas) }
                    ),
                    AvHoraTableColumn(
                        id = "pct",
                        title = "Index %",
                        width = 82.dp,
                        alignment = TextAlign.End,
                        isMonospace = true,
                        sortKey = { it.second.shadbalaPercent },
                        valueProvider = { "${it.second.shadbalaPercent}%" }
                    ),
                    AvHoraTableColumn(
                        id = "status",
                        title = "6-Fold Status",
                        width = 124.dp,
                        valueProvider = { "Heuristic Only" }
                    )
                ),
                testTag = "astro_table_shadbala"
            )
        }
    }
}

// =============================================================================
// 11. BHAVABALA COMPONENT (EXPLICITLY UNSUPPORTED — ZERO FABRICATED VALUES)
// =============================================================================

@Composable
fun BhavabalaComponent(
    snapshot: AstrologyDataSnapshot,
    onOpenDestination: (() -> Unit)? = null,
    modifier: Modifier = Modifier
) {
    val savByHouse = snapshot.shastra.ashtakavarga.houseBindus.associateBy { it.houseNumber }
    val referenceHouses = (1..12).map { h ->
        val rasiNum = ((snapshot.parsed.lagnaRasi.number - 1 + (h - 1)).mod(12)) + 1
        val rasi = RasiInfo.fromNumber(rasiNum)
        Triple(h, rasi, savByHouse[h]?.bindus)
    }

    AstroDataModuleShell(
        moduleIndex = 11,
        title = "Bhavabala (House Strength Matrix)",
        subtitle = "Classical BPHS Bhavadhipati, Bhavadigbala, and Bhavadrishti Bala for Houses 1–12.",
        tradition = "Parashari Vedic (BPHS Ch. 27)",
        source = "Unimplemented in Current Engine",
        settings = "Requires full 6-fold Shadbala of house lords + Bhava Sandhi + Drishti Virupas",
        unit = "Rupas / Virupas (Unsupported)",
        status = RegistryValidationStatus.UNSUPPORTED_CALCULATION,
        icon = Icons.Default.HomeWork,
        destinationLabel = "Data Coverage Audit",
        onOpenDestination = onOpenDestination,
        testTag = "astro_component_bhavabala",
        modifier = modifier
    ) {
        AstroUnavailableDataNotice(
            title = "Bhavabala Calculation Unsupported",
            reason = "No engine currently calculates Bhavadhipati Bala, Bhavadigbala, or Bhavadrishti Bala. Values are strictly marked 'Unsupported' and never represented as 0.0 Rupas or synthesized by AI.",
            status = RegistryValidationStatus.UNSUPPORTED_CALCULATION
        )
        AvHoraDataTable(
            rows = referenceHouses,
            columns = listOf(
                AvHoraTableColumn(
                    id = "house",
                    title = "House",
                    width = 64.dp,
                    isMonospace = true,
                    sortKey = { it.first },
                    valueProvider = { "H${it.first}" }
                ),
                AvHoraTableColumn(
                    id = "rasi_lord",
                    title = "Rasi & Lord",
                    width = 144.dp,
                    valueProvider = { "${it.second.sanskritName} (${it.second.lord})" }
                ),
                AvHoraTableColumn(
                    id = "bhavabala",
                    title = "Bhavabala",
                    width = 104.dp,
                    isMonospace = true,
                    valueProvider = { "Unsupported" }
                ),
                AvHoraTableColumn(
                    id = "sav_ref",
                    title = "SAV Ref",
                    width = 96.dp,
                    alignment = TextAlign.End,
                    isMonospace = true,
                    sortKey = { it.third ?: -1 },
                    valueProvider = { item -> item.third?.let { "$it bindus" } ?: "Unavailable" }
                )
            ),
            testTag = "astro_table_bhavabala"
        )
    }
}

// =============================================================================
// 12. ASHTAKAVARGA COMPONENT
// =============================================================================

@Composable
fun AshtakavargaComponent(
    snapshot: AstrologyDataSnapshot,
    onOpenDestination: (() -> Unit)? = null,
    modifier: Modifier = Modifier
) {
    val sav = snapshot.shastra.ashtakavarga
    val savStatus = when {
        sav.houseBindus.size < 12 -> RegistryValidationStatus.MISSING_DATA
        snapshot.hasApiSavChakra && sav.totalBindus != 337 -> RegistryValidationStatus.CONFLICTING_SOURCES
        snapshot.hasApiSavChakra -> RegistryValidationStatus.AVAILABLE_VERIFIED
        else -> RegistryValidationStatus.AVAILABLE_UNVERIFIED
    }

    AstroDataModuleShell(
        moduleIndex = 12,
        title = "Ashtakavarga (SAV, Kakshya & Shodhana Pinda)",
        subtitle = "12-house Sarvashtakavarga bindu support matrix, Purushartha totals, and local Shodhana Pinda reductions.",
        tradition = "Parashari Vedic",
        source = if (snapshot.hasApiSavChakra) "API sarvashtakavarga_chakra + SpecialistPhaseTwoEngine" else "VedicShastraEngine (Local Fallback)",
        settings = "Canonical 337-bindu 7-planet SAV · 3°45' Kakshya sub-orbits",
        unit = "Bindus (Rekhas) & Sodya Pinda",
        status = savStatus,
        icon = Icons.Default.Grid4x4,
        destinationLabel = "Chakra Precision Lab",
        onOpenDestination = onOpenDestination,
        testTag = "astro_component_ashtakavarga",
        modifier = modifier
    ) {
        if (!snapshot.hasApiSavChakra) {
            AstroUnavailableDataNotice(
                title = "API SAV Block Absent — Showing Local Approximation",
                reason = "sarvashtakavarga_chakra was not present in the API response; local VedicShastraEngine fallback is displayed and flagged Unverified.",
                status = RegistryValidationStatus.AVAILABLE_UNVERIFIED
            )
        } else if (sav.totalBindus != 337) {
            AstroUnavailableDataNotice(
                title = "SAV Sum Divergence (${sav.totalBindus} vs 337)",
                reason = "Parsed API SAV sum (${sav.totalBindus}) differs from the standard 7-planet 337-bindu invariant; raw values are preserved verbatim.",
                status = RegistryValidationStatus.CONFLICTING_SOURCES
            )
        }
        AvHoraResponsiveGrid(
            items = listOf(
                Triple("Total SAV", "${sav.totalBindus}", "Canonical 337"),
                Triple("Dharma (1/5/9)", "${sav.dharmaTotal}", "Purpose & Grace"),
                Triple("Artha (2/6/10)", "${sav.arthaTotal}", "Wealth & Work"),
                Triple("Kama (3/7/11)", "${sav.kamaTotal}", "Desire & Gains"),
                Triple("Moksha (4/8/12)", "${sav.mokshaTotal}", "Inner & Liberation")
            ),
            mobileColumns = 2,
            tabletColumns = 3,
            desktopColumns = 5
        ) { (label, value, sub) ->
            AvHoraMetricTile(label = label, value = value, supportingText = sub, tone = AvHoraTone.GOLD)
        }
        AvHoraDataTable(
            rows = sav.houseBindus,
            columns = listOf(
                AvHoraTableColumn(
                    id = "house",
                    title = "House",
                    width = 68.dp,
                    isMonospace = true,
                    sortKey = { it.houseNumber },
                    valueProvider = { "H${it.houseNumber}" }
                ),
                AvHoraTableColumn(
                    id = "rasi",
                    title = "Rasi",
                    width = 114.dp,
                    valueProvider = { it.rasi.sanskritName }
                ),
                AvHoraTableColumn(
                    id = "bindus",
                    title = "Bindus",
                    width = 82.dp,
                    alignment = TextAlign.End,
                    isMonospace = true,
                    sortKey = { it.bindus },
                    valueProvider = { "${it.bindus}" }
                ),
                AvHoraTableColumn(
                    id = "tier",
                    title = "Capacity Tier",
                    width = 148.dp,
                    valueProvider = { it.tierLabel }
                )
            ),
            testTag = "astro_table_ashtakavarga"
        )
    }
}

// =============================================================================
// 13. YOGAS COMPONENT
// =============================================================================

@Composable
fun YogasComponent(
    snapshot: AstrologyDataSnapshot,
    onOpenDestination: (() -> Unit)? = null,
    modifier: Modifier = Modifier
) {
    val yogas = snapshot.shastra.classicalYogas
    val tajika = snapshot.westernTajika.tajikaYogas
    val c = AvHoraTheme.colors

    AstroDataModuleShell(
        moduleIndex = 13,
        title = "Classical Parashari & Tajika Yogas",
        subtitle = "Rule-matched planetary combinations keeping triggering planets strictly separate from classical interpretive descriptions.",
        tradition = "Parashari & Tajika",
        source = "VedicShastraEngine + SpecialistPhaseTwoEngine",
        settings = "Deterministic house/dignity conditions + Deeptamsa orb checks",
        unit = "Verified Rule Matches",
        status = if (snapshot.parsed.grahas.isEmpty()) RegistryValidationStatus.MISSING_DATA else RegistryValidationStatus.AVAILABLE_VERIFIED,
        icon = Icons.Default.AutoAwesome,
        destinationLabel = "Life Insights · Yogas",
        onOpenDestination = onOpenDestination,
        testTag = "astro_component_yogas",
        modifier = modifier
    ) {
        if (yogas.isEmpty() && tajika.isEmpty()) {
            Text(
                text = "No standard Parashari or Tajika yogas matched the current natal geometry.",
                style = AvHoraTheme.typography.bodyCompact,
                color = c.inkSecondary
            )
        } else {
            Column(verticalArrangement = Arrangement.spacedBy(10.dp)) {
                yogas.take(6).forEach { y ->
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
                            Row(
                                modifier = Modifier.fillMaxWidth(),
                                horizontalArrangement = Arrangement.SpaceBetween,
                                verticalAlignment = Alignment.CenterVertically
                            ) {
                                Text(
                                    text = y.name,
                                    style = AvHoraTheme.typography.cardTitle,
                                    color = c.inkPrimary,
                                    fontWeight = FontWeight.SemiBold,
                                    modifier = Modifier.weight(1f)
                                )
                                AvHoraStatusBadge(
                                    text = if (y.isDosha) "Dosha / Caution" else y.strengthLabel,
                                    tone = if (y.isDosha) AvHoraTone.WARNING else AvHoraTone.POSITIVE
                                )
                            }
                            Text(
                                text = "Trigger (Calculation): ${y.planetsInvolved} · Category: ${y.sanskritCategory}",
                                style = AvHoraTheme.typography.caption,
                                color = c.inkSecondary
                            )
                            Text(
                                text = "Interpretation: ${y.effectSummary}",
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

// =============================================================================
// 14. DASHA PERIODS COMPONENT
// =============================================================================

@Composable
fun DashaPeriodsComponent(
    snapshot: AstrologyDataSnapshot,
    onOpenDestination: (() -> Unit)? = null,
    modifier: Modifier = Modifier
) {
    val currentMaha = snapshot.parsed.dashas.firstOrNull { it.isCurrent } ?: snapshot.parsed.dashas.firstOrNull()
    val currentAntar = snapshot.antardashas.firstOrNull { it.isCurrent } ?: snapshot.antardashas.firstOrNull()
    val currentPratyantar = snapshot.pratyantardashas.firstOrNull { it.isCurrent } ?: snapshot.pratyantardashas.firstOrNull()
    val currentSookshma = snapshot.sookshmadashas.firstOrNull { it.isCurrent } ?: snapshot.sookshmadashas.firstOrNull()
    val currentYogini = snapshot.yoginiDashas.firstOrNull { it.isCurrent } ?: snapshot.yoginiDashas.firstOrNull()
    val currentChara = snapshot.jaiminiChara.charaDashas.firstOrNull { it.isCurrent } ?: snapshot.jaiminiChara.charaDashas.firstOrNull()
    val currentKalachakra = snapshot.conditionalDashas.kalachakraPeriods.firstOrNull { it.isCurrent }

    AstroDataModuleShell(
        moduleIndex = 14,
        title = "Dasha Periods (L1–L4 & Conditional Systems)",
        subtitle = "Vimshottari Mahadasha through Sookshma plus Yogini, Jaimini Chara, Ashtottari, and Kalachakra timelines.",
        tradition = "Parashari & Jaimini",
        source = "API Mahadasha + VedicShastra/Global/Deep/Phase2 Engines",
        settings = "120-yr Vimshottari · 36-yr Yogini · Jaimini Chara · Kalachakra",
        unit = "ISO Date Ranges · Yrs / Mos / Days",
        status = if (currentMaha == null) RegistryValidationStatus.MISSING_DATA else RegistryValidationStatus.AVAILABLE_VERIFIED,
        icon = Icons.Default.Schedule,
        destinationLabel = "Time & Dashas Studio",
        onOpenDestination = onOpenDestination,
        testTag = "astro_component_dashas",
        modifier = modifier
    ) {
        if (currentMaha == null) {
            AstroUnavailableDataNotice(
                title = "Mahadasha Schedule Missing",
                reason = "No Vimshottari Mahadasha periods were returned in the chart payload.",
                status = RegistryValidationStatus.MISSING_DATA
            )
        } else {
            AvHoraResponsiveGrid(
                items = listOf(
                    Triple("L1 Mahadasha", currentMaha.lord, "${currentMaha.startDate} – ${currentMaha.endDate}"),
                    Triple("L2 Antardasha", currentAntar?.bhuktiLord ?: "Unavailable", currentAntar?.let { "${it.startDate} – ${it.endDate}" } ?: "Not computed"),
                    Triple("L3 Pratyantardasha", currentPratyantar?.pratyantarLord ?: "Unavailable", currentPratyantar?.let { "${it.startDate} – ${it.endDate}" } ?: "Not computed"),
                    Triple("L4 Sookshma", currentSookshma?.sookshmaLord ?: "Unavailable", currentSookshma?.let { "${it.startDate} – ${it.endDate}" } ?: "Not computed"),
                    Triple("L5 Prana Dasha", "Unsupported", "Engine does not compute L5"),
                    Triple("Yogini / Chara", "${currentYogini?.yoginiName ?: "—"} · ${currentChara?.rasi?.sanskritName ?: "—"}", "KC: ${currentKalachakra?.rasi?.sanskritName ?: "—"}")
                ),
                mobileColumns = 2,
                tabletColumns = 3,
                desktopColumns = 3
            ) { (label, value, sub) ->
                AvHoraMetricTile(
                    label = label,
                    value = value,
                    supportingText = sub,
                    tone = if (value == "Unsupported" || value == "Unavailable") AvHoraTone.NEUTRAL else AvHoraTone.GOLD
                )
            }
        }
    }
}

// =============================================================================
// 15. TRANSITS COMPONENT
// =============================================================================

@Composable
fun TransitsComponent(
    snapshot: AstrologyDataSnapshot,
    onOpenDestination: (() -> Unit)? = null,
    modifier: Modifier = Modifier
) {
    val gochara = snapshot.gochara
    val sbc = snapshot.sbcKakshya

    AstroDataModuleShell(
        moduleIndex = 15,
        title = "Transits (Gochara, Vedha & SBC 28-Star)",
        subtitle = "Current planetary transit houses from Moon and Lagna, Moorthi, Vedha obstruction, Sade Sati, and SBC rays.",
        tradition = "Parashari Gochara & SBC",
        source = "GlobalAstrologySuiteEngine + SpecialistPhaseTwoEngine (Local Mean-Orbital)",
        settings = "Ref ${gochara.referenceDate} · Analytical mean orbital propagation (Not Swiss Ephemeris)",
        unit = "Sign · House from Moon/Lagna · SAV Bindus",
        status = if (gochara.planets.isEmpty()) RegistryValidationStatus.MISSING_DATA else RegistryValidationStatus.AVAILABLE_UNVERIFIED,
        icon = Icons.Default.Radar,
        destinationLabel = "Time & Transits Studio",
        onOpenDestination = onOpenDestination,
        testTag = "astro_component_transits",
        modifier = modifier
    ) {
        AstroUnavailableDataNotice(
            title = "Local Analytical Transit Model (Not Live Swiss Ephemeris)",
            reason = "Gochara planetary positions are computed via local mean orbital rates from J2000 rather than a live ephemeris endpoint, so this dataset is classified as Unverified / Local Approximation.",
            status = RegistryValidationStatus.AVAILABLE_UNVERIFIED
        )
        AvHoraResponsiveGrid(
            items = listOf(
                Triple("Sade Sati / Dhaiya", gochara.sadeSatiStatus, gochara.sadeSatiPhaseDetail),
                Triple("Jupiter Transit", gochara.jupiterTransitSummary, "From Natal Moon"),
                Triple("SBC Active Rays", "${sbc.sbcVedhaRays.size} Rays", "Natal Star: ${sbc.natalStar28}")
            ),
            mobileColumns = 1,
            tabletColumns = 3,
            desktopColumns = 3
        ) { (label, value, sub) ->
            AvHoraMetricTile(
                label = label,
                value = value,
                supportingText = sub,
                tone = if (label.startsWith("Sade") && gochara.isSadeSatiOrDhaiyaActive) AvHoraTone.CAUTION else AvHoraTone.INFO
            )
        }
        AvHoraDataTable(
            rows = gochara.planets,
            columns = listOf(
                AvHoraTableColumn(
                    id = "transit",
                    title = "Transit",
                    width = 102.dp,
                    valueProvider = { "${it.symbol} ${it.grahaName}" }
                ),
                AvHoraTableColumn(
                    id = "sign",
                    title = "Sign",
                    width = 104.dp,
                    valueProvider = { it.transitRasi.sanskritName }
                ),
                AvHoraTableColumn(
                    id = "h_moon",
                    title = "H/Moon",
                    width = 74.dp,
                    isMonospace = true,
                    sortKey = { it.houseFromMoon },
                    valueProvider = { "H${it.houseFromMoon}" }
                ),
                AvHoraTableColumn(
                    id = "sav",
                    title = "SAV",
                    width = 66.dp,
                    alignment = TextAlign.End,
                    isMonospace = true,
                    sortKey = { it.savBindusInSign },
                    valueProvider = { "${it.savBindusInSign}" }
                ),
                AvHoraTableColumn(
                    id = "vedha",
                    title = "Vedha",
                    width = 108.dp,
                    valueProvider = { if (it.isVedhaObstructed) "By ${it.vedhaByPlanet ?: "Yes"}" else "Clear" }
                )
            ),
            testTag = "astro_table_transits"
        )
    }
}

// =============================================================================
// 16. JAIMINI FACTORS COMPONENT
// =============================================================================

@Composable
fun JaiminiFactorsComponent(
    snapshot: AstrologyDataSnapshot,
    onOpenDestination: (() -> Unit)? = null,
    modifier: Modifier = Modifier
) {
    val jaimini = snapshot.shastra.jaiminiPoints
    val chara = snapshot.jaiminiChara
    val karakas = jaimini.charaKarakas

    AstroDataModuleShell(
        moduleIndex = 16,
        title = "Jaimini Factors (Karakas, Arudhas & Argala)",
        subtitle = "7 Chara Karakas ordered by sign longitude, Arudha Lagna (AL), Upapada (UL), Indu Lagna, Bhrigu Bindu, and Argala.",
        tradition = "Jaimini Sutras",
        source = "VedicShastraEngine + DeepGlobalShastraEngine",
        settings = "7-Karaka scheme (Sun–Saturn) · Jaimini Arudha exception rules",
        unit = "Karaka Rank · Sign DMS · Argala Houses",
        status = if (karakas.size < 7) RegistryValidationStatus.MISSING_DATA else RegistryValidationStatus.AVAILABLE_VERIFIED,
        icon = Icons.Default.AccountTree,
        destinationLabel = "Planets & Jaimini",
        onOpenDestination = onOpenDestination,
        testTag = "astro_component_jaimini",
        modifier = modifier
    ) {
        AvHoraResponsiveGrid(
            items = listOf(
                Triple("Arudha Lagna (AL)", jaimini.arudhaLagna.sanskritName, jaimini.arudhaLagna.englishName),
                Triple("Upapada (UL)", jaimini.upapadaLagna.sanskritName, jaimini.upapadaLagna.englishName),
                Triple("Indu Lagna", jaimini.induLagna.sanskritName, "Dhana Reference"),
                Triple("Bhrigu Bindu", jaimini.bhriguBinduFormatted, "House ${jaimini.bhriguBinduHouse} · Yogi: ${jaimini.yogiLord}")
            ),
            mobileColumns = 2,
            tabletColumns = 4,
            desktopColumns = 4
        ) { (label, value, sub) ->
            AvHoraMetricTile(label = label, value = value, supportingText = sub, tone = AvHoraTone.BRONZE)
        }
        if (karakas.isNotEmpty()) {
            AvHoraDataTable(
                rows = karakas,
                columns = listOf(
                    AvHoraTableColumn(
                        id = "code",
                        title = "Code",
                        width = 60.dp,
                        isMonospace = true,
                        valueProvider = { it.code }
                    ),
                    AvHoraTableColumn(
                        id = "karaka",
                        title = "Karaka",
                        width = 128.dp,
                        valueProvider = { it.sanskritTitle }
                    ),
                    AvHoraTableColumn(
                        id = "graha",
                        title = "Graha",
                        width = 100.dp,
                        valueProvider = { "${it.grahaSymbol} ${it.grahaName}" }
                    ),
                    AvHoraTableColumn(
                        id = "degree",
                        title = "Degree",
                        width = 86.dp,
                        alignment = TextAlign.End,
                        isMonospace = true,
                        valueProvider = { it.degreeFormatted }
                    ),
                    AvHoraTableColumn(
                        id = "signs",
                        title = "D-1 / D-9",
                        width = 124.dp,
                        valueProvider = { "${it.rasiName} / ${it.navamsaName}" }
                    )
                ),
                testTag = "astro_table_jaimini_karakas"
            )
        }
        val c = AvHoraTheme.colors
        HorizontalDivider(color = c.borderSubtle)
        Text(
            text = "Argala: ${chara.primaryArgalaSummary} · Virodhargala: ${chara.virodhargalaSummary}",
            style = AvHoraTheme.typography.bodyCompact,
            color = c.inkSecondary
        )
    }
}
