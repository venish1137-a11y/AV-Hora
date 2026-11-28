package com.example.ui.dashboard

import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.ColumnScope
import androidx.compose.foundation.layout.ExperimentalLayoutApi
import androidx.compose.foundation.layout.FlowRow
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.defaultMinSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.ArrowForward
import androidx.compose.material.icons.filled.AccountCircle
import androidx.compose.material.icons.filled.BookmarkAdd
import androidx.compose.material.icons.filled.Edit
import androidx.compose.material.icons.filled.GridView
import androidx.compose.material.icons.filled.Public
import androidx.compose.material.icons.filled.Settings
import androidx.compose.material.icons.filled.Star
import androidx.compose.material.icons.filled.Tune
import androidx.compose.material3.HorizontalDivider
import androidx.compose.material3.Icon
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.remember
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.semantics.Role
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.unit.dp
import com.example.data.local.BirthChartProfileEntity
import com.example.data.model.GrahaPosition
import com.example.data.model.RasiInfo
import com.example.data.model.TerminologyMode
import com.example.ui.components.KundaliChartView
import com.example.ui.designsystem.AvHoraAnalyticalCard
import com.example.ui.designsystem.AvHoraChartFrame
import com.example.ui.designsystem.AvHoraDataTable
import com.example.ui.designsystem.AvHoraGhostButton
import com.example.ui.designsystem.AvHoraMetricTile
import com.example.ui.designsystem.AvHoraResponsiveGrid
import com.example.ui.designsystem.AvHoraSecondaryButton
import com.example.ui.designsystem.AvHoraStatusBadge
import com.example.ui.designsystem.AvHoraTableColumn
import com.example.ui.designsystem.AvHoraTheme
import com.example.ui.designsystem.AvHoraTone
import com.example.ui.viewmodel.FormInputState
import com.example.ui.viewmodel.KundaliChartStyle
import java.util.Locale

/**
 * Standard AV-HORA research widget wrapper enforcing all Phase 3 contracts:
 * - Explicit calculation vs. interpretation provenance badge.
 * - Clear "What this measures" definition.
 * - Direct link button to the corresponding detailed view.
 */
@OptIn(ExperimentalLayoutApi::class)
@Composable
fun DashboardResearchCard(
    overline: String,
    title: String,
    whatItMeasures: String,
    provenance: DataProvenanceTag,
    detailActionLabel: String,
    onOpenDetail: () -> Unit,
    modifier: Modifier = Modifier,
    secondaryProvenance: DataProvenanceTag? = null,
    icon: ImageVector? = null,
    sourceFooter: String? = null,
    testTag: String? = null,
    content: @Composable ColumnScope.() -> Unit
) {
    val c = AvHoraTheme.colors

    AvHoraAnalyticalCard(
        overline = overline,
        title = title,
        leadingIcon = icon,
        sourceFooter = sourceFooter,
        testTag = testTag,
        modifier = modifier
    ) {
        FlowRow(
            horizontalArrangement = Arrangement.spacedBy(8.dp),
            verticalArrangement = Arrangement.spacedBy(6.dp)
        ) {
            AvHoraStatusBadge(text = provenance.label, tone = provenance.tone)
            if (secondaryProvenance != null) {
                AvHoraStatusBadge(text = secondaryProvenance.label, tone = secondaryProvenance.tone)
            }
        }

        Surface(
            color = c.surfaceSubtle,
            shape = AvHoraTheme.radius.buttonShape,
            border = BorderStroke(AvHoraTheme.borders.hairline, c.borderSubtle),
            modifier = Modifier.fillMaxWidth()
        ) {
            Text(
                text = "What this measures: $whatItMeasures",
                style = AvHoraTheme.typography.bodyCompact,
                color = c.inkSecondary,
                modifier = Modifier.padding(horizontal = 12.dp, vertical = 8.dp)
            )
        }

        content()

        HorizontalDivider(color = c.borderSubtle, thickness = AvHoraTheme.borders.hairline)

        Row(
            modifier = Modifier.fillMaxWidth(),
            horizontalArrangement = Arrangement.End,
            verticalAlignment = Alignment.CenterVertically
        ) {
            AvHoraGhostButton(
                text = detailActionLabel,
                onClick = onOpenDetail,
                leadingIcon = Icons.AutoMirrored.Filled.ArrowForward,
                tone = AvHoraTone.GOLD
            )
        }
    }
}

// =============================================================================
// WIDGET 1: BIRTH INFORMATION & CALCULATION SETTINGS
// =============================================================================

@Composable
fun BirthAndSettingsWidget(
    snapshot: AvHoraDashboardSnapshot,
    formState: FormInputState,
    chartStyle: KundaliChartStyle,
    terminologyMode: TerminologyMode,
    onEditBirthDetails: () -> Unit,
    modifier: Modifier = Modifier
) {
    val req = snapshot.parsed.request
    val ayanamsaText = snapshot.parsed.panchanga.ayanamsa.takeIf { it.isNotBlank() && it != "—" }
        ?: "Chitrapaksha (Lahiri)"

    DashboardResearchCard(
        overline = "01 · INPUT PARAMETERS & EPHEMERIS CONFIG",
        title = "Birth Information & Calculation Settings",
        whatItMeasures = "Exact nativity coordinates, civil timestamp, UTC offset, and sidereal reference frame passed to the astronomical calculation engine.",
        provenance = DataProvenanceTag.DIRECT_CALCULATION,
        detailActionLabel = "Edit Birth Data & Settings",
        onOpenDetail = onEditBirthDetails,
        icon = Icons.Default.Settings,
        sourceFooter = "Request: ${req.place} (${req.date} ${req.time}, UTC${if (req.timezone >= 0) "+" else ""}${req.timezone})",
        testTag = "dashboard_widget_birth_settings",
        modifier = modifier
    ) {
        val items = listOf(
            Triple("Birth Date & Time", "${req.date} · ${req.time}", "Local civil time"),
            Triple("Location", req.place.ifBlank { "Unavailable" }, String.format(Locale.US, "%.4f°N, %.4f°E", req.latitude, req.longitude)),
            Triple("UTC Timezone", String.format(Locale.US, "UTC %+.2f", req.timezone), "Solar offset reference"),
            Triple("Ayanamsa & Style", ayanamsaText, "${chartStyle.name.replace('_', ' ')} · ${terminologyMode.shortChipLabel}")
        )
        AvHoraResponsiveGrid(
            items = items,
            mobileColumns = 2,
            tabletColumns = 2,
            desktopColumns = 2
        ) { (label, value, sub) ->
            AvHoraMetricTile(
                label = label,
                value = value,
                supportingText = sub,
                tone = AvHoraTone.GOLD
            )
        }
    }
}

// =============================================================================
// WIDGET 2: ASTROLOGY TRADITION SELECTOR
// =============================================================================

@OptIn(ExperimentalLayoutApi::class)
@Composable
fun TraditionSelectorWidget(
    snapshot: AvHoraDashboardSnapshot,
    selectedTradition: AstrologyTraditionLens,
    onSelectTradition: (AstrologyTraditionLens) -> Unit,
    onOpenTraditionWorkspace: () -> Unit,
    modifier: Modifier = Modifier
) {
    val c = AvHoraTheme.colors

    val traditionPreview = remember(snapshot, selectedTradition) {
        when (selectedTradition) {
            AstrologyTraditionLens.PARASHARI -> {
                val yogakaraka = snapshot.laghuParashari.yogakarakaPlanet
                "Lagna: ${snapshot.parsed.lagnaRasi.sanskritName} · Functional Yogakaraka: $yogakaraka · Active Yogas detected: ${snapshot.shastra.classicalYogas.size}."
            }
            AstrologyTraditionLens.KP -> {
                val cusp1 = snapshot.kpCusps.firstOrNull { it.houseNumber == 1 }
                val cusp10 = snapshot.kpCusps.firstOrNull { it.houseNumber == 10 }
                if (cusp1 != null && cusp10 != null) {
                    "1st Cusp Sub-Lord: ${cusp1.subLord} (${cusp1.cuspRasi.sanskritName} ${cusp1.cuspDegreeFormatted}) · 10th Cusp Sub-Lord: ${cusp10.subLord} (Cuspal Placidus uses local approximation)."
                } else {
                    "KP cuspal data unavailable for this chart."
                }
            }
            AstrologyTraditionLens.JAIMINI -> {
                val ak = snapshot.parsed.grahas.firstOrNull { it.karaka.equals("AK", ignoreCase = true) }
                val activeChara = snapshot.jaiminiChara.charaDashas.firstOrNull { it.isCurrent }
                "Atmakaraka (AK): ${ak?.name ?: "Unavailable"} · Arudha Lagna (AL): ${snapshot.shastra.jaiminiPoints.arudhaLagna.sanskritName} · Active Chara Dasha: ${activeChara?.rasi?.sanskritName ?: "Unavailable"}."
            }
            AstrologyTraditionLens.BNN_NADI -> {
                "Bhrigu Bindu: ${snapshot.bnnReport.bhriguBinduRasi.sanskritName} (${snapshot.bnnReport.bhriguBinduDegreeFormatted}) · Directional Trines computed: ${snapshot.bnnReport.directionalTrines.size}."
            }
            AstrologyTraditionLens.TAJIKA -> {
                val topYoga = snapshot.westernTajika.tajikaYogas.firstOrNull()
                if (topYoga != null) {
                    "Active Tajika Aspect: ${topYoga.yogaName} (${topYoga.fasterPlanet} → ${topYoga.slowerPlanet}, orb ${String.format(Locale.US, "%.2f", topYoga.exactOrbDegrees)}°) · Total Tajika yogas: ${snapshot.westernTajika.tajikaYogas.size}."
                } else {
                    "No tight-orb Tajika yogas detected within Deeptamsa limits."
                }
            }
            AstrologyTraditionLens.WESTERN_HELLENISTIC -> {
                val wt = snapshot.westernTajika
                "Sect: ${wt.sectTitle} · Sect Light: ${wt.sectLight} · Annual Profection Year ${wt.profectedAge}: House ${wt.profectedHouseNumber} (${wt.profectedRasi.englishName}), Time-Lord ${wt.timeLordOfTheYear}."
            }
        }
    }

    DashboardResearchCard(
        overline = "02 · ANALYTICAL LENS & METHODOLOGY",
        title = "Astrology Tradition Selector",
        whatItMeasures = "Switches the analytical framing across supported Vedic, KP, Jaimini, Nadi, Tajika, and Hellenistic calculations available in the app.",
        provenance = DataProvenanceTag.DERIVED_CALCULATION,
        detailActionLabel = "Open Precision & Tradition Lab",
        onOpenDetail = onOpenTraditionWorkspace,
        icon = Icons.Default.Tune,
        testTag = "dashboard_widget_tradition_selector",
        modifier = modifier
    ) {
        FlowRow(
            horizontalArrangement = Arrangement.spacedBy(8.dp),
            verticalArrangement = Arrangement.spacedBy(8.dp)
        ) {
            AstrologyTraditionLens.entries.forEach { lens ->
                val selected = lens == selectedTradition
                Surface(
                    color = if (selected) c.goldContainer else c.surfaceSubtle,
                    shape = AvHoraTheme.radius.pillShape,
                    border = BorderStroke(
                        width = if (selected) AvHoraTheme.borders.emphasis else AvHoraTheme.borders.hairline,
                        color = if (selected) c.gold else c.border
                    ),
                    modifier = Modifier
                        .defaultMinSize(minHeight = 40.dp)
                        .clickable(role = Role.RadioButton) { onSelectTradition(lens) }
                        .testTag("dashboard_tradition_${lens.id.lowercase()}")
                ) {
                    Row(
                        modifier = Modifier.padding(horizontal = 12.dp, vertical = 8.dp),
                        verticalAlignment = Alignment.CenterVertically
                    ) {
                        Text(
                            text = lens.title,
                            style = AvHoraTheme.typography.caption,
                            fontWeight = if (selected) FontWeight.Bold else FontWeight.Medium,
                            color = if (selected) c.gold else c.inkSecondary
                        )
                    }
                }
            }
        }

        Surface(
            color = c.surfaceSubtle,
            shape = AvHoraTheme.radius.cardShape,
            border = BorderStroke(AvHoraTheme.borders.hairline, c.borderAccent),
            modifier = Modifier.fillMaxWidth()
        ) {
            Column(
                modifier = Modifier.padding(12.dp),
                verticalArrangement = Arrangement.spacedBy(6.dp)
            ) {
                Row(
                    horizontalArrangement = Arrangement.spacedBy(8.dp),
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    Text(
                        text = selectedTradition.title,
                        style = AvHoraTheme.typography.cardTitle,
                        color = c.inkPrimary
                    )
                    AvHoraStatusBadge(
                        text = selectedTradition.scriptLabel,
                        tone = AvHoraTone.BRONZE,
                        isDevanagari = selectedTradition != AstrologyTraditionLens.WESTERN_HELLENISTIC
                    )
                }
                Text(
                    text = selectedTradition.methodologySummary,
                    style = AvHoraTheme.typography.bodyCompact,
                    color = c.inkSecondary
                )
                HorizontalDivider(color = c.borderSubtle, thickness = AvHoraTheme.borders.hairline)
                Text(
                    text = traditionPreview,
                    style = AvHoraTheme.typography.bodyCompact,
                    fontWeight = FontWeight.Medium,
                    color = c.inkPrimary
                )
            }
        }
    }
}

// =============================================================================
// WIDGET 3: ACTIVE CHART PROFILE
// =============================================================================

@Composable
fun ActiveChartProfileWidget(
    snapshot: AvHoraDashboardSnapshot,
    activeProfile: BirthChartProfileEntity?,
    formState: FormInputState,
    savedProfileCount: Int,
    cloudChartCount: Int,
    onSaveChart: () -> Unit,
    onOpenSavedProfiles: () -> Unit,
    modifier: Modifier = Modifier
) {
    val c = AvHoraTheme.colors
    val displayName = activeProfile?.name
        ?: formState.name.takeIf { it.isNotBlank() }
        ?: "Unsaved Active Chart"

    DashboardResearchCard(
        overline = "03 · NATIVITY RECORD & SYNC STATE",
        title = "Active Chart Profile",
        whatItMeasures = "Identifies the currently loaded nativity record, offline Room SQLite profile association, and cloud synchronization inventory.",
        provenance = DataProvenanceTag.DIRECT_CALCULATION,
        detailActionLabel = "Open Profile Vault ($savedProfileCount Local · $cloudChartCount Cloud)",
        onOpenDetail = onOpenSavedProfiles,
        icon = Icons.Default.AccountCircle,
        testTag = "dashboard_widget_active_profile",
        modifier = modifier
    ) {
        Column(verticalArrangement = Arrangement.spacedBy(8.dp)) {
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.SpaceBetween,
                verticalAlignment = Alignment.CenterVertically
            ) {
                Column(modifier = Modifier.weight(1f)) {
                    Text(
                        text = displayName,
                        style = AvHoraTheme.typography.editorialSubheading,
                        color = c.inkPrimary,
                        maxLines = 1,
                        overflow = TextOverflow.Ellipsis
                    )
                    Text(
                        text = "${activeProfile?.relationshipTag ?: "Session"} · ${snapshot.parsed.request.place} (${snapshot.parsed.request.date})",
                        style = AvHoraTheme.typography.bodyCompact,
                        color = c.inkSecondary
                    )
                }
                AvHoraStatusBadge(
                    text = if (activeProfile != null) "Stored Profile" else "Unsaved Session",
                    tone = if (activeProfile != null) AvHoraTone.POSITIVE else AvHoraTone.CAUTION
                )
            }

            if (!activeProfile?.notes.isNullOrBlank()) {
                Text(
                    text = "Profile Notes: ${activeProfile?.notes}",
                    style = AvHoraTheme.typography.bodyCompact,
                    color = c.inkSecondary
                )
            }

            Row(
                horizontalArrangement = Arrangement.spacedBy(8.dp),
                verticalAlignment = Alignment.CenterVertically
            ) {
                AvHoraSecondaryButton(
                    text = "Save Snapshot",
                    onClick = onSaveChart,
                    leadingIcon = Icons.Default.BookmarkAdd,
                    testTag = "dashboard_save_chart_button"
                )
                AvHoraSecondaryButton(
                    text = "Switch Profile",
                    onClick = onOpenSavedProfiles,
                    leadingIcon = Icons.Default.Edit,
                    testTag = "dashboard_switch_profile_button"
                )
            }
        }
    }
}

// =============================================================================
// WIDGET 4: INTERACTIVE D-1 CHART (WHERE VEDIC DATA IS AVAILABLE)
// =============================================================================

@Composable
fun InteractiveD1ChartWidget(
    snapshot: AvHoraDashboardSnapshot,
    chartStyle: KundaliChartStyle,
    selectedRasiNumber: Int?,
    onChartStyleChange: (KundaliChartStyle) -> Unit,
    onSelectRasi: (Int?) -> Unit,
    onOpenVargaAtlas: () -> Unit,
    modifier: Modifier = Modifier
) {
    val c = AvHoraTheme.colors
    val parsed = snapshot.parsed

    DashboardResearchCard(
        overline = "04 · NATAL SIDEREAL DIAGRAM (D-1 RASI)",
        title = "Interactive D-1 Rasi Chart",
        whatItMeasures = "Whole-sign sidereal zodiac distribution of all planetary longitudes from the Ascendant (Lagna). Tap any house/sign to inspect occupants.",
        provenance = if (snapshot.hasD1VedicData) DataProvenanceTag.DIRECT_CALCULATION else DataProvenanceTag.UNAVAILABLE,
        detailActionLabel = "Open All Divisional Vargas (D-1 to D-60)",
        onOpenDetail = onOpenVargaAtlas,
        icon = Icons.Default.GridView,
        testTag = "dashboard_widget_d1_chart",
        modifier = modifier
    ) {
        if (!snapshot.hasD1VedicData) {
            Surface(
                color = c.warningContainer,
                shape = AvHoraTheme.radius.cardShape,
                border = BorderStroke(AvHoraTheme.borders.standard, c.warning.copy(alpha = 0.45f)),
                modifier = Modifier.fillMaxWidth()
            ) {
                Text(
                    text = "Vedic D-1 planetary coordinates are unavailable in the current response payload.",
                    style = AvHoraTheme.typography.body,
                    color = c.warning,
                    modifier = Modifier.padding(14.dp)
                )
            }
        } else {
            // Style switcher strip
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.spacedBy(6.dp),
                verticalAlignment = Alignment.CenterVertically
            ) {
                val styles = listOf(
                    KundaliChartStyle.NORTH_INDIAN to "North",
                    KundaliChartStyle.SOUTH_INDIAN to "South",
                    KundaliChartStyle.EAST_INDIAN to "East",
                    KundaliChartStyle.CELESTIAL_3D_ORRERY to "3D Wheel"
                )
                styles.forEach { (style, label) ->
                    val selected = chartStyle == style
                    Surface(
                        color = if (selected) c.goldContainer else c.surfaceSubtle,
                        shape = AvHoraTheme.radius.pillShape,
                        border = BorderStroke(
                            AvHoraTheme.borders.hairline,
                            if (selected) c.gold else c.border
                        ),
                        modifier = Modifier
                            .defaultMinSize(minHeight = 36.dp)
                            .clickable(role = Role.RadioButton) { onChartStyleChange(style) }
                    ) {
                        Text(
                            text = label,
                            style = AvHoraTheme.typography.caption,
                            fontWeight = if (selected) FontWeight.Bold else FontWeight.Medium,
                            color = if (selected) c.gold else c.inkSecondary,
                            modifier = Modifier.padding(horizontal = 12.dp, vertical = 7.dp)
                        )
                    }
                }
            }

            AvHoraChartFrame(
                title = "D-1 Rasi Chakra · ${parsed.lagnaRasi.sanskritName} (${parsed.lagnaRasi.englishName}) Lagna",
                subtitle = "${parsed.request.place} · ${parsed.request.date} ${parsed.request.time}",
                legendItems = listOf(
                    "Lagna ${parsed.lagnaDegreeFormatted}" to AvHoraTone.GOLD,
                    "D-9 Lagna ${parsed.navamsaLagnaRasi.sanskritName}" to AvHoraTone.BRONZE
                )
            ) {
                KundaliChartView(
                    chartTitle = "Rasi (D-1)",
                    placeSubtitle = parsed.request.place,
                    dateTimeSubtitle = "${parsed.request.date} ${parsed.request.time}",
                    lagnaRasi = parsed.lagnaRasi,
                    houseMap = parsed.rasiHouseMap,
                    chartStyle = chartStyle,
                    selectedRasiNumber = selectedRasiNumber,
                    onSelectRasi = { rNum -> onSelectRasi(rNum) },
                    isCompact = false
                )
            }

            // Live tapped sign inspector
            val inspectedRasiNum = selectedRasiNumber ?: parsed.lagnaRasi.number
            val inspectedRasi = RasiInfo.fromNumber(inspectedRasiNum)
            val houseNum = ((inspectedRasiNum - parsed.lagnaRasi.number).mod(12)) + 1
            val occupants = parsed.rasiHouseMap[inspectedRasiNum].orEmpty()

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
                    Text(
                        text = "House $houseNum · ${inspectedRasi.sanskritName} (${inspectedRasi.englishName}) · Ruler: ${inspectedRasi.lord}",
                        style = AvHoraTheme.typography.cardTitle,
                        color = c.inkPrimary
                    )
                    Text(
                        text = if (occupants.isEmpty()) {
                            "No planetary occupants in this Rasi."
                        } else {
                            "Occupants: " + occupants.joinToString(" · ") { g ->
                                "${g.name} (${g.formattedDegree}${if (g.isRetrograde) " R" else ""})"
                            }
                        },
                        style = AvHoraTheme.typography.bodyCompact,
                        color = c.inkSecondary
                    )
                }
            }
        }
    }
}

// =============================================================================
// WIDGET 5: PLANETARY POSITION OVERVIEW
// =============================================================================

@Composable
fun PlanetaryPositionOverviewWidget(
    snapshot: AvHoraDashboardSnapshot,
    onOpenGrahasDetail: () -> Unit,
    modifier: Modifier = Modifier
) {
    val grahas = snapshot.parsed.grahas

    val columns = remember {
        listOf(
            AvHoraTableColumn<GrahaPosition>(
                id = "planet",
                title = "Graha",
                width = 104.dp,
                sortKey = { it.name },
                valueProvider = { "${it.name}${if (it.isRetrograde) " (R)" else ""}" }
            ),
            AvHoraTableColumn(
                id = "rasi",
                title = "Rasi (D-1)",
                width = 112.dp,
                sortKey = { it.rasi.number },
                valueProvider = { "${it.rasi.sanskritName} (${it.rasi.shortCode})" }
            ),
            AvHoraTableColumn(
                id = "lon",
                title = "Degree",
                width = 92.dp,
                alignment = TextAlign.End,
                isMonospace = true,
                sortKey = { it.degreeInSign ?: -1.0 },
                valueProvider = { it.formattedDegree }
            ),
            AvHoraTableColumn(
                id = "bhava",
                title = "House",
                width = 62.dp,
                alignment = TextAlign.Center,
                isMonospace = true,
                sortKey = { it.house },
                valueProvider = { "H${it.house}" }
            ),
            AvHoraTableColumn(
                id = "nakshatra",
                title = "Nakshatra",
                width = 122.dp,
                sortKey = { it.nakshatra },
                valueProvider = { if (it.pada != null) "${it.nakshatra} P${it.pada}" else it.nakshatra }
            ),
            AvHoraTableColumn(
                id = "navamsa",
                title = "D-9",
                width = 86.dp,
                sortKey = { it.navamsaRasi.number },
                valueProvider = { it.navamsaRasi.sanskritName }
            ),
            AvHoraTableColumn(
                id = "state",
                title = "Dignity / State",
                width = 116.dp,
                valueProvider = {
                    when {
                        it.isCombust -> "Combust"
                        it.dignity.isNotBlank() -> it.dignity
                        else -> "Neutral"
                    }
                },
                toneProvider = {
                    when {
                        it.isCombust -> AvHoraTone.WARNING
                        it.dignity.contains("Exalt", true) || it.dignity.contains("Own", true) -> AvHoraTone.POSITIVE
                        it.dignity.contains("Debil", true) -> AvHoraTone.CAUTION
                        else -> null
                    }
                }
            )
        )
    }

    DashboardResearchCard(
        overline = "05 · SIDEREAL EPHEMERIS LONGITUDES",
        title = "Planetary Position Overview",
        whatItMeasures = "Sidereal sign, degree within sign, whole-sign house, lunar mansion (Nakshatra & Pada), Navamsa (D-9) sign, and dignity/combustion states.",
        provenance = if (grahas.isNotEmpty()) DataProvenanceTag.DIRECT_CALCULATION else DataProvenanceTag.UNAVAILABLE,
        detailActionLabel = "Open Complete Planetary Table",
        onOpenDetail = onOpenGrahasDetail,
        icon = Icons.Default.Public,
        testTag = "dashboard_widget_planetary_overview",
        modifier = modifier
    ) {
        AvHoraDataTable(
            columns = columns,
            rows = grahas,
            caption = "Tap any column header to sort",
            emptyMessage = "Planetary ephemeris positions are unavailable.",
            testTag = "dashboard_planetary_table"
        )
    }
}

// =============================================================================
// WIDGET 6: LAGNA, MOON SIGN & NAKSHATRA
// =============================================================================

@Composable
fun LagnaMoonNakshatraWidget(
    snapshot: AvHoraDashboardSnapshot,
    onOpenCoreDetail: () -> Unit,
    modifier: Modifier = Modifier
) {
    val parsed = snapshot.parsed
    val moon = parsed.grahas.firstOrNull { it.id == "moon" }
    val p = parsed.panchanga

    DashboardResearchCard(
        overline = "06 · PRIMARY ANCHORS & PANCHANGA",
        title = "Lagna, Moon Sign & Nakshatra",
        whatItMeasures = "The three foundational Vedic chart anchors—Ascendant (physical/life axis), Moon Rasi (mental/transit axis), and Janma Nakshatra (Dasha seed)—plus natal Panchanga.",
        provenance = DataProvenanceTag.DIRECT_CALCULATION,
        detailActionLabel = "Open Core Natal & Panchanga",
        onOpenDetail = onOpenCoreDetail,
        icon = Icons.Default.Star,
        testTag = "dashboard_widget_lagna_moon_nakshatra",
        modifier = modifier
    ) {
        val anchors = listOf(
            Triple(
                "Lagna (Ascendant)",
                "${parsed.lagnaRasi.sanskritName} (${parsed.lagnaRasi.englishName})",
                "Deg ${parsed.lagnaDegreeFormatted} · Lord ${parsed.lagnaRasi.lord} · D-9 ${parsed.navamsaLagnaRasi.sanskritName}"
            ),
            Triple(
                "Chandra Rasi (Moon)",
                moon?.let { "${it.rasi.sanskritName} (${it.rasi.englishName})" } ?: "Unavailable",
                moon?.let { "House ${it.house} · ${it.formattedDegree} · Lord ${it.rasi.lord}" } ?: "Moon longitude missing"
            ),
            Triple(
                "Janma Nakshatra",
                moon?.nakshatra?.takeIf { it != "—" } ?: p.nakshatra.ifBlank { "Unavailable" },
                moon?.let { "Pada ${it.pada ?: "—"} · Star Lord ${it.nakshatraLord}" } ?: "Nakshatra detail unavailable"
            ),
            Triple(
                "Natal Panchanga",
                p.tithi.ifBlank { "Unavailable" },
                "Vara: ${p.vara} · Yoga: ${p.yoga} · Karana: ${p.karana}"
            )
        )
        AvHoraResponsiveGrid(
            items = anchors,
            mobileColumns = 1,
            tabletColumns = 2,
            desktopColumns = 2
        ) { (label, value, support) ->
            AvHoraMetricTile(
                label = label,
                value = value,
                supportingText = support,
                tone = AvHoraTone.GOLD
            )
        }
    }
}
