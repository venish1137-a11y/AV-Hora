package com.example.ui.components.astrodata

import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.ExperimentalLayoutApi
import androidx.compose.foundation.layout.FlowRow
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.OpenInNew
import androidx.compose.material.icons.filled.CompareArrows
import androidx.compose.material.icons.filled.Info
import androidx.compose.material.icons.filled.LocationOn
import androidx.compose.material.icons.filled.Public
import androidx.compose.material.icons.filled.ReportProblem
import androidx.compose.material.icons.filled.Stars
import androidx.compose.material.icons.filled.SyncProblem
import androidx.compose.material.icons.filled.Verified
import androidx.compose.material.icons.filled.WorkspacePremium
import androidx.compose.material3.HorizontalDivider
import androidx.compose.material3.Icon
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import com.example.data.model.RasiInfo
import com.example.data.registry.AstrologyDataSnapshot
import com.example.data.registry.RegistryValidationStatus
import com.example.ui.designsystem.AvHoraAnalyticalCard
import com.example.ui.designsystem.AvHoraDataTable
import com.example.ui.designsystem.AvHoraGhostButton
import com.example.ui.designsystem.AvHoraMetricTile
import com.example.ui.designsystem.AvHoraResponsiveGrid
import com.example.ui.designsystem.AvHoraStatusBadge
import com.example.ui.designsystem.AvHoraTableColumn
import com.example.ui.designsystem.AvHoraTheme
import com.example.ui.designsystem.AvHoraTone
import java.util.Locale

fun RegistryValidationStatus.toAvHoraTone(): AvHoraTone = when (this) {
    RegistryValidationStatus.AVAILABLE_VERIFIED -> AvHoraTone.POSITIVE
    RegistryValidationStatus.AVAILABLE_UNVERIFIED -> AvHoraTone.CAUTION
    RegistryValidationStatus.MISSING_DATA -> AvHoraTone.WARNING
    RegistryValidationStatus.UNSUPPORTED_CALCULATION -> AvHoraTone.NEUTRAL
    RegistryValidationStatus.CONFLICTING_SOURCES -> AvHoraTone.WARNING
}

@Composable
fun AstroUnavailableDataNotice(
    title: String,
    reason: String,
    status: RegistryValidationStatus,
    modifier: Modifier = Modifier
) {
    val c = AvHoraTheme.colors
    val borderColor = when (status) {
        RegistryValidationStatus.UNSUPPORTED_CALCULATION -> c.borderAccent
        RegistryValidationStatus.CONFLICTING_SOURCES, RegistryValidationStatus.MISSING_DATA -> c.warning.copy(alpha = 0.45f)
        else -> c.caution.copy(alpha = 0.45f)
    }
    Surface(
        color = c.surfaceSubtle,
        shape = AvHoraTheme.radius.cardShape,
        border = BorderStroke(AvHoraTheme.borders.standard, borderColor),
        modifier = modifier.fillMaxWidth()
    ) {
        Row(
            modifier = Modifier.padding(14.dp),
            horizontalArrangement = Arrangement.spacedBy(12.dp),
            verticalAlignment = Alignment.Top
        ) {
            Icon(
                imageVector = if (status == RegistryValidationStatus.CONFLICTING_SOURCES) Icons.Default.SyncProblem else Icons.Default.ReportProblem,
                contentDescription = status.label,
                tint = if (status == RegistryValidationStatus.UNSUPPORTED_CALCULATION) c.bronze else c.warning,
                modifier = Modifier.size(20.dp)
            )
            Column(verticalArrangement = Arrangement.spacedBy(4.dp)) {
                Row(
                    horizontalArrangement = Arrangement.spacedBy(8.dp),
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    Text(
                        text = title,
                        style = AvHoraTheme.typography.cardTitle,
                        color = c.inkPrimary,
                        fontWeight = FontWeight.SemiBold,
                        modifier = Modifier.weight(1f, fill = false)
                    )
                    AvHoraStatusBadge(text = status.shortLabel, tone = status.toAvHoraTone())
                }
                Text(
                    text = reason,
                    style = AvHoraTheme.typography.bodyCompact,
                    color = c.inkSecondary
                )
            }
        }
    }
}

@OptIn(ExperimentalLayoutApi::class)
@Composable
fun AstroDataModuleShell(
    moduleIndex: Int,
    title: String,
    subtitle: String,
    tradition: String,
    source: String,
    settings: String,
    unit: String,
    status: RegistryValidationStatus,
    icon: ImageVector,
    destinationLabel: String? = null,
    onOpenDestination: (() -> Unit)? = null,
    testTag: String,
    modifier: Modifier = Modifier,
    content: @Composable () -> Unit
) {
    val c = AvHoraTheme.colors
    AvHoraAnalyticalCard(
        overline = "MODULE $moduleIndex · ${tradition.uppercase(Locale.US)}",
        title = title,
        subtitle = subtitle,
        leadingIcon = icon,
        badgeText = status.shortLabel,
        badgeTone = status.toAvHoraTone(),
        testTag = testTag,
        modifier = modifier
    ) {
        FlowRow(
            horizontalArrangement = Arrangement.spacedBy(6.dp),
            verticalArrangement = Arrangement.spacedBy(6.dp)
        ) {
            AvHoraStatusBadge(text = "Source: $source", tone = AvHoraTone.NEUTRAL)
            AvHoraStatusBadge(text = "Unit: $unit", tone = AvHoraTone.BRONZE)
        }
        Text(
            text = "Settings: $settings",
            style = AvHoraTheme.typography.caption,
            color = c.inkMuted
        )
        HorizontalDivider(color = c.borderSubtle)
        content()
        if (destinationLabel != null && onOpenDestination != null) {
            HorizontalDivider(color = c.borderSubtle)
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.End
            ) {
                AvHoraGhostButton(
                    text = "Open $destinationLabel",
                    onClick = onOpenDestination,
                    leadingIcon = Icons.AutoMirrored.Filled.OpenInNew,
                    testTag = "${testTag}_open_dest"
                )
            }
        }
    }
}

@Composable
fun AstroSourceInterpretationSplit(
    sourceLabel: String,
    sourceFacts: String,
    interpretationLabel: String,
    interpretationText: String,
    modifier: Modifier = Modifier
) {
    val c = AvHoraTheme.colors
    AvHoraResponsiveGrid(
        items = listOf(
            Triple(sourceLabel, sourceFacts, AvHoraTone.INFO),
            Triple(interpretationLabel, interpretationText, AvHoraTone.BRONZE)
        ),
        mobileColumns = 1,
        tabletColumns = 2,
        desktopColumns = 2,
        modifier = modifier
    ) { (heading, body, tone) ->
        Surface(
            color = c.surfaceSubtle,
            shape = AvHoraTheme.radius.cardShape,
            border = BorderStroke(AvHoraTheme.borders.hairline, c.border),
            modifier = Modifier.fillMaxWidth()
        ) {
            Column(
                modifier = Modifier.padding(12.dp),
                verticalArrangement = Arrangement.spacedBy(6.dp)
            ) {
                AvHoraStatusBadge(text = heading, tone = tone)
                Text(
                    text = body,
                    style = AvHoraTheme.typography.bodyCompact,
                    color = c.inkPrimary
                )
            }
        }
    }
}

// =============================================================================
// 1. BIRTH DATA COMPONENT
// =============================================================================

@Composable
fun BirthDataComponent(
    snapshot: AstrologyDataSnapshot,
    onOpenDestination: (() -> Unit)? = null,
    modifier: Modifier = Modifier
) {
    val req = snapshot.parsed.request
    val p = snapshot.parsed.panchanga
    val hasCoords = req.date.isNotBlank() && req.time.isNotBlank()
    val ayanamsa = p.ayanamsa.takeIf { it.isNotBlank() && it != "—" }
    val sunrise = p.sunrise.takeIf { it.isNotBlank() && it != "—" }
    val sunset = p.sunset.takeIf { it.isNotBlank() && it != "—" }

    AstroDataModuleShell(
        moduleIndex = 1,
        title = "Birth Data & Astronomical Frame",
        subtitle = "Primary natal epoch, geographic observer coordinates, timezone offset, and Ayanamsa reference.",
        tradition = "Multi-Tradition Core",
        source = "HoroscopeRequest & API Panchanga",
        settings = "Sidereal ${ayanamsa ?: "Lahiri (Default)"} · Whole-Sign",
        unit = "ISO Date · HH:MM:SS · °N/°E · UTC",
        status = if (hasCoords) RegistryValidationStatus.AVAILABLE_VERIFIED else RegistryValidationStatus.MISSING_DATA,
        icon = Icons.Default.LocationOn,
        destinationLabel = "Birth Form",
        onOpenDestination = onOpenDestination,
        testTag = "astro_component_birth_data",
        modifier = modifier
    ) {
        if (!hasCoords) {
            AstroUnavailableDataNotice(
                title = "Birth Coordinates Missing",
                reason = "Birth date or time is empty. Unavailable coordinates are never defaulted to zero.",
                status = RegistryValidationStatus.MISSING_DATA
            )
        } else {
            AvHoraResponsiveGrid(
                items = listOf(
                    Triple("Birth Date & Time", "${req.date} · ${req.time}", "Local Wall Clock"),
                    Triple("Observer Place", req.place.ifBlank { "Unavailable" }, String.format(Locale.US, "UTC%+.2f", req.timezone)),
                    Triple("Latitude / Longitude", String.format(Locale.US, "%.4f°N, %.4f°E", req.latitude, req.longitude), "WGS-84 Observer"),
                    Triple("Ayanamsa", ayanamsa ?: "Unavailable", "Sidereal Reference"),
                    Triple("Sunrise / Sunset", if (sunrise != null && sunset != null) "$sunrise / $sunset" else "Unavailable", "Local Horizon"),
                    Triple("Natal Panchanga", "${p.tithi} · ${p.vara}", "Yoga: ${p.yoga}")
                ),
                mobileColumns = 2,
                tabletColumns = 3,
                desktopColumns = 3
            ) { (label, value, sub) ->
                AvHoraMetricTile(
                    label = label,
                    value = value,
                    supportingText = sub,
                    tone = if (value.contains("Unavailable")) AvHoraTone.WARNING else AvHoraTone.GOLD
                )
            }
        }
    }
}

// =============================================================================
// 2. PLANETARY LONGITUDE COMPONENT
// =============================================================================

@Composable
fun PlanetaryLongitudeComponent(
    snapshot: AstrologyDataSnapshot,
    onOpenDestination: (() -> Unit)? = null,
    modifier: Modifier = Modifier
) {
    val grahas = snapshot.parsed.grahas
    val missingCount = grahas.count { it.fullLongitude == null && it.degreeInSign == null }
    val status = when {
        grahas.isEmpty() || missingCount > 0 -> RegistryValidationStatus.MISSING_DATA
        else -> RegistryValidationStatus.AVAILABLE_VERIFIED
    }
    val tropicalMap = snapshot.westernTajika.planetComparisons.associateBy { it.grahaName.lowercase() }

    AstroDataModuleShell(
        moduleIndex = 2,
        title = "Planetary Longitudes (Sidereal & Tropical)",
        subtitle = "Exact ecliptic longitude (0°–360°) and sign DMS from backend ephemeris, alongside non-destructive tropical conversion.",
        tradition = "Parashari & Western",
        source = "Jagannatha Hora API (/horoscope)",
        settings = "Sidereal Lahiri + Tropical offset (${snapshot.westernTajika.ayanamsaFormatted})",
        unit = "Degrees (° ' \")",
        status = status,
        icon = Icons.Default.Public,
        destinationLabel = "Planets Table",
        onOpenDestination = onOpenDestination,
        testTag = "astro_component_planetary_longitude",
        modifier = modifier
    ) {
        if (grahas.isEmpty()) {
            AstroUnavailableDataNotice(
                title = "No Planetary Longitudes Returned",
                reason = "The backend returned zero planetary bodies. Missing placements are never fabricated or zero-filled.",
                status = RegistryValidationStatus.MISSING_DATA
            )
        } else {
            if (missingCount > 0) {
                AstroUnavailableDataNotice(
                    title = "$missingCount Planet(s) Missing Numeric Longitude",
                    reason = "Bodies lacking numeric degree values display 'Unavailable' rather than 0.00°.",
                    status = RegistryValidationStatus.MISSING_DATA
                )
            }
            AvHoraDataTable(
                rows = grahas,
                columns = listOf(
                    AvHoraTableColumn(
                        id = "body",
                        title = "Body",
                        width = 104.dp,
                        sortKey = { it.name },
                        valueProvider = { "${it.symbol} ${it.name}" }
                    ),
                    AvHoraTableColumn(
                        id = "sidereal_360",
                        title = "Sidereal 360°",
                        width = 104.dp,
                        alignment = TextAlign.End,
                        isMonospace = true,
                        sortKey = { it.fullLongitude ?: Double.MAX_VALUE },
                        valueProvider = { g ->
                            val lon = g.fullLongitude ?: g.degreeInSign?.let { (g.rasi.number - 1) * 30.0 + it }
                            lon?.let { String.format(Locale.US, "%.2f°", it) } ?: "Unavailable"
                        }
                    ),
                    AvHoraTableColumn(
                        id = "sign_dms",
                        title = "Sign DMS",
                        width = 122.dp,
                        isMonospace = true,
                        valueProvider = { "${it.rasi.shortCode} ${it.formattedDegree.ifBlank { "Unavailable" }}" }
                    ),
                    AvHoraTableColumn(
                        id = "tropical_ref",
                        title = "Tropical Ref",
                        width = 122.dp,
                        isMonospace = true,
                        valueProvider = { g ->
                            tropicalMap[g.name.lowercase()]?.let { "${it.tropicalSign.shortCode} ${it.tropicalDegFormatted}" } ?: "Unavailable"
                        }
                    )
                ),
                testTag = "astro_table_planetary_longitude"
            )
        }
    }
}

// =============================================================================
// 3. SIGN AND HOUSE PLACEMENTS COMPONENT
// =============================================================================

@Composable
fun SignAndHousePlacementsComponent(
    snapshot: AstrologyDataSnapshot,
    onOpenDestination: (() -> Unit)? = null,
    modifier: Modifier = Modifier
) {
    val parsed = snapshot.parsed
    val hasDiffs = snapshot.kpVsWholeSignHouseDiffs.isNotEmpty()
    val status = when {
        parsed.grahas.isEmpty() -> RegistryValidationStatus.MISSING_DATA
        hasDiffs -> RegistryValidationStatus.CONFLICTING_SOURCES
        else -> RegistryValidationStatus.AVAILABLE_VERIFIED
    }

    AstroDataModuleShell(
        moduleIndex = 3,
        title = "Sign & House Placements (Whole-Sign vs KP)",
        subtitle = "12-Bhava whole-sign occupancy from Sidereal Lagna (${parsed.lagnaRasi.sanskritName}) with cross-system KP Placidus house comparison.",
        tradition = "Parashari & KP System",
        source = "API D-1 Rasi + GlobalAstrologySuiteEngine",
        settings = "Whole-Sign Bhava (Lagna = H1) vs Local Placidus Approximation",
        unit = "Rasi (1–12) · Bhava (1–12)",
        status = status,
        icon = Icons.Default.Verified,
        destinationLabel = "Kundali Workspace",
        onOpenDestination = onOpenDestination,
        testTag = "astro_component_sign_house",
        modifier = modifier
    ) {
        if (hasDiffs) {
            AstroUnavailableDataNotice(
                title = "Cross-System House Divergence (${snapshot.kpVsWholeSignHouseDiffs.size} bodies)",
                reason = "Parashari Whole-Sign and KP Placidus place some bodies in adjacent houses: ${snapshot.kpVsWholeSignHouseDiffs.joinToString(" · ")}. Both source frames are preserved without overwriting.",
                status = RegistryValidationStatus.CONFLICTING_SOURCES
            )
        }
        val houseRows = (1..12).map { houseNum ->
            val rasiNum = ((parsed.lagnaRasi.number - 1 + (houseNum - 1)).mod(12)) + 1
            val rasi = RasiInfo.fromNumber(rasiNum)
            val occupants = parsed.rasiHouseMap[rasiNum].orEmpty()
            Triple(houseNum, rasi, occupants)
        }
        AvHoraDataTable(
            rows = houseRows,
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
                    id = "rasi",
                    title = "Rasi Sign",
                    width = 128.dp,
                    sortKey = { it.second.number },
                    valueProvider = { "${it.second.sanskritName} (${it.second.shortCode})" }
                ),
                AvHoraTableColumn(
                    id = "lord",
                    title = "Lord",
                    width = 86.dp,
                    valueProvider = { it.second.lord }
                ),
                AvHoraTableColumn(
                    id = "occupants",
                    title = "Occupants (D-1)",
                    width = 160.dp,
                    valueProvider = { (_, _, occ) ->
                        if (occ.isEmpty()) "Unoccupied" else occ.joinToString(", ") { "${it.shortLabel}${if (it.isRetrograde) "(R)" else ""}" }
                    }
                )
            ),
            testTag = "astro_table_sign_house"
        )
    }
}

// =============================================================================
// 4. NAKSHATRA AND PADA COMPONENT
// =============================================================================

@Composable
fun NakshatraAndPadaComponent(
    snapshot: AstrologyDataSnapshot,
    onOpenDestination: (() -> Unit)? = null,
    modifier: Modifier = Modifier
) {
    val grahas = snapshot.parsed.grahas
    val metrics = snapshot.shastra.planetMetrics
    val missingPadas = grahas.count { it.pada == null || it.nakshatra.isBlank() || it.nakshatra == "—" }

    AstroDataModuleShell(
        moduleIndex = 4,
        title = "Nakshatra, Pada & KP Sub-Lord",
        subtitle = "27-Lunar Mansion placement, quarter (Pada 1–4), star ruler, and Vimshottari proportional KP Sub-Lord.",
        tradition = "Parashari & KP System",
        source = "API Nakshatra + VedicShastraEngine",
        settings = "27 Nakshatras (13°20' span) · 4 Padas (3°20')",
        unit = "Star · Pada (1–4) · Sub-Lord",
        status = if (grahas.isEmpty() || missingPadas > 0) RegistryValidationStatus.MISSING_DATA else RegistryValidationStatus.AVAILABLE_VERIFIED,
        icon = Icons.Default.Stars,
        destinationLabel = "Planets Table",
        onOpenDestination = onOpenDestination,
        testTag = "astro_component_nakshatra_pada",
        modifier = modifier
    ) {
        if (grahas.isEmpty()) {
            AstroUnavailableDataNotice(
                title = "Nakshatra Data Missing",
                reason = "No planetary nakshatra records available for this chart.",
                status = RegistryValidationStatus.MISSING_DATA
            )
        } else {
            AvHoraDataTable(
                rows = grahas,
                columns = listOf(
                    AvHoraTableColumn(
                        id = "body",
                        title = "Body",
                        width = 96.dp,
                        sortKey = { it.name },
                        valueProvider = { "${it.symbol} ${it.name}" }
                    ),
                    AvHoraTableColumn(
                        id = "nakshatra",
                        title = "Nakshatra",
                        width = 136.dp,
                        sortKey = { it.nakshatra },
                        valueProvider = { it.nakshatra.ifBlank { "Unavailable" } }
                    ),
                    AvHoraTableColumn(
                        id = "pada",
                        title = "Pada",
                        width = 62.dp,
                        alignment = TextAlign.Center,
                        isMonospace = true,
                        sortKey = { it.pada ?: 99 },
                        valueProvider = { it.pada?.toString() ?: "N/A" }
                    ),
                    AvHoraTableColumn(
                        id = "star_lord",
                        title = "Star Lord",
                        width = 92.dp,
                        valueProvider = { it.nakshatraLord.ifBlank { "N/A" } }
                    ),
                    AvHoraTableColumn(
                        id = "kp_sub",
                        title = "KP Sub",
                        width = 92.dp,
                        valueProvider = { metrics[it.id]?.kpSubLord ?: "Unavailable" }
                    )
                ),
                testTag = "astro_table_nakshatra_pada"
            )
        }
    }
}

// =============================================================================
// 5. PLANETARY DIGNITY COMPONENT
// =============================================================================

@Composable
fun PlanetaryDignityComponent(
    snapshot: AstrologyDataSnapshot,
    onOpenDestination: (() -> Unit)? = null,
    modifier: Modifier = Modifier
) {
    val grahas = snapshot.parsed.grahas
    val metrics = snapshot.shastra.planetMetrics
    val lp = snapshot.laghuParashari

    AstroDataModuleShell(
        moduleIndex = 5,
        title = "Planetary Dignity, Avastha & Special States",
        subtitle = "Essential sign dignity, Baladi/Jagradadi Avasthas, Vargottama (D-1=D-9), Pushkara Navamsa, and Digbala.",
        tradition = "Parashari Vedic",
        source = "API Dignity + VedicShastraEngine",
        settings = "Classical BPHS Dignity & Laghu Parashari Functional Rulership",
        unit = "State Classification & Flags",
        status = if (grahas.isEmpty()) RegistryValidationStatus.MISSING_DATA else RegistryValidationStatus.AVAILABLE_VERIFIED,
        icon = Icons.Default.WorkspacePremium,
        destinationLabel = "Life Insights · Planets",
        onOpenDestination = onOpenDestination,
        testTag = "astro_component_dignity",
        modifier = modifier
    ) {
        AvHoraDataTable(
            rows = grahas,
            columns = listOf(
                AvHoraTableColumn(
                    id = "body",
                    title = "Body",
                    width = 96.dp,
                    sortKey = { it.name },
                    valueProvider = { "${it.symbol} ${it.name}" }
                ),
                AvHoraTableColumn(
                    id = "dignity",
                    title = "Essential Dignity",
                    width = 122.dp,
                    sortKey = { it.dignity },
                    valueProvider = { it.dignity.ifBlank { "Unavailable" } }
                ),
                AvHoraTableColumn(
                    id = "avastha",
                    title = "Baladi Avastha",
                    width = 112.dp,
                    valueProvider = { metrics[it.id]?.baladiAvastha?.substringBefore(" (") ?: "N/A" }
                ),
                AvHoraTableColumn(
                    id = "flags",
                    title = "Special Flags",
                    width = 140.dp,
                    valueProvider = { g ->
                        val m = metrics[g.id]
                        val flags = buildList {
                            if (m?.isVargottama == true) add("Vargottama")
                            if (m?.isPushkaraNavamsa == true) add("Pushkara")
                            if (m?.hasDigbala == true) add("Digbala")
                        }
                        if (flags.isEmpty()) "None" else flags.joinToString(", ")
                    }
                )
            ),
            testTag = "astro_table_dignity"
        )
        AstroSourceInterpretationSplit(
            sourceLabel = "Direct Placement Basis",
            sourceFacts = "Lagna ${snapshot.parsed.lagnaRasi.sanskritName} · Vargottama count: ${grahas.count { metrics[it.id]?.isVargottama == true }} · Digbala count: ${grahas.count { metrics[it.id]?.hasDigbala == true }}.",
            interpretationLabel = "Laghu Parashari Functional Classification",
            interpretationText = "Benefics: ${lp.functionalBenefics.joinToString(", ")} · Malefics: ${lp.functionalMalefics.joinToString(", ")} · Yogakaraka: ${lp.yogakarakaPlanet}."
        )
    }
}

// =============================================================================
// 6. ASPECTS COMPONENT
// =============================================================================

@Composable
fun AspectsComponent(
    snapshot: AstrologyDataSnapshot,
    onOpenDestination: (() -> Unit)? = null,
    modifier: Modifier = Modifier
) {
    val drishtis = snapshot.sudarshanaDrishti.topSphutaDrishtis
    val tajikaYogas = snapshot.westernTajika.tajikaYogas

    AstroDataModuleShell(
        moduleIndex = 6,
        title = "Planetary & Sign Aspects (Sphuta, Rasi, Tajika)",
        subtitle = "BPHS continuous Sphuta Drishti measured in Virupas (0–60), Jaimini Rasi Drishti, and Tajika orb aspects.",
        tradition = "Parashari, Jaimini & Tajika",
        source = "SpecialistPhaseOneEngine + DeepGlobalShastraEngine + SpecialistPhaseTwoEngine",
        settings = "Continuous BPHS Virupa curve (0–60) · Deeptamsa Orbs",
        unit = "Virupas (0–60) & Orb (°)",
        status = if (drishtis.isEmpty()) RegistryValidationStatus.MISSING_DATA else RegistryValidationStatus.AVAILABLE_VERIFIED,
        icon = Icons.Default.CompareArrows,
        destinationLabel = "Chakra Precision Lab",
        onOpenDestination = onOpenDestination,
        testTag = "astro_component_aspects",
        modifier = modifier
    ) {
        if (drishtis.isEmpty()) {
            AstroUnavailableDataNotice(
                title = "Sphuta Drishti Unavailable",
                reason = "Numeric planetary longitudes are required to compute continuous Virupa aspects.",
                status = RegistryValidationStatus.MISSING_DATA
            )
        } else {
            AvHoraDataTable(
                rows = drishtis.take(10),
                columns = listOf(
                    AvHoraTableColumn(
                        id = "pair",
                        title = "From -> To",
                        width = 152.dp,
                        valueProvider = { "${it.aspectingSymbol} ${it.aspectingGraha} -> ${it.targetSymbol} ${it.targetGraha}" }
                    ),
                    AvHoraTableColumn(
                        id = "angle",
                        title = "Angle",
                        width = 76.dp,
                        alignment = TextAlign.End,
                        isMonospace = true,
                        sortKey = { it.angularSeparationDeg },
                        valueProvider = { String.format(Locale.US, "%.1f°", it.angularSeparationDeg) }
                    ),
                    AvHoraTableColumn(
                        id = "virupas",
                        title = "Virupas",
                        width = 86.dp,
                        alignment = TextAlign.End,
                        isMonospace = true,
                        sortKey = { it.virupas },
                        valueProvider = { String.format(Locale.US, "%.1f/60", it.virupas) }
                    ),
                    AvHoraTableColumn(
                        id = "type",
                        title = "Type",
                        width = 128.dp,
                        valueProvider = { it.aspectTypeLabel }
                    )
                ),
                testTag = "astro_table_aspects"
            )
            AstroSourceInterpretationSplit(
                sourceLabel = "Jaimini Rasi Drishti (Sign Aspects)",
                sourceFacts = "On Lagna: ${snapshot.jaiminiChara.rasiDrishtiOnLagna} · On AK: ${snapshot.jaiminiChara.rasiDrishtiOnAtmakaraka}",
                interpretationLabel = "Tajika Orb Aspect Configurations (${tajikaYogas.size})",
                interpretationText = if (tajikaYogas.isEmpty()) {
                    "No planets within active Deeptamsa Tajika orb in natal configuration."
                } else {
                    tajikaYogas.take(3).joinToString(" · ") {
                        "${it.yogaName} (${it.fasterPlanet}–${it.slowerPlanet}, ${it.aspectAngleType}, Δ${String.format(Locale.US, "%.1f°", it.exactOrbDegrees)})"
                    }
                }
            )
        }
    }
}

// =============================================================================
// 7. CONJUNCTIONS COMPONENT
// =============================================================================

@Composable
fun ConjunctionsComponent(
    snapshot: AstrologyDataSnapshot,
    onOpenDestination: (() -> Unit)? = null,
    modifier: Modifier = Modifier
) {
    val conjunctions = snapshot.conjunctions
    val yuddha = snapshot.sudarshanaDrishti.grahaYuddha
    val c = AvHoraTheme.colors

    AstroDataModuleShell(
        moduleIndex = 7,
        title = "Conjunctions (Yuti) & Planetary War",
        subtitle = "Same-sign co-occupancies with exact longitude separation (<=6° close conjunction; <=1° Graha Yuddha among Mars–Saturn).",
        tradition = "Parashari Vedic",
        source = "AstrologyDataRegistry + SpecialistPhaseOneEngine",
        settings = "D-1 Same-Rasi Pairs · Exact Orb where longitudes exist",
        unit = "Angular Separation (°)",
        status = if (snapshot.parsed.grahas.isEmpty()) RegistryValidationStatus.MISSING_DATA else RegistryValidationStatus.AVAILABLE_VERIFIED,
        icon = Icons.Default.Info,
        destinationLabel = "Planets Table",
        onOpenDestination = onOpenDestination,
        testTag = "astro_component_conjunctions",
        modifier = modifier
    ) {
        if (yuddha.isWarActive) {
            Surface(
                color = c.warning.copy(alpha = 0.08f),
                shape = AvHoraTheme.radius.cardShape,
                border = BorderStroke(AvHoraTheme.borders.standard, c.warning.copy(alpha = 0.45f)),
                modifier = Modifier.fillMaxWidth()
            ) {
                Column(modifier = Modifier.padding(12.dp), verticalArrangement = Arrangement.spacedBy(4.dp)) {
                    AvHoraStatusBadge(text = "Graha Yuddha Active", tone = AvHoraTone.WARNING)
                    Text(
                        text = "${yuddha.planetA} vs ${yuddha.planetB} (Δ${String.format(Locale.US, "%.2f°", yuddha.separationDegrees)}) · Victor: ${yuddha.victorPlanet}",
                        style = AvHoraTheme.typography.cardTitle,
                        color = c.inkPrimary
                    )
                    Text(
                        text = yuddha.shastraNote,
                        style = AvHoraTheme.typography.bodyCompact,
                        color = c.inkSecondary
                    )
                }
            }
        }
        if (conjunctions.isEmpty()) {
            Text(
                text = "No same-sign planetary conjunctions occur in this D-1 chart (all occupied signs contain single bodies).",
                style = AvHoraTheme.typography.bodyCompact,
                color = c.inkSecondary
            )
        } else {
            AvHoraDataTable(
                rows = conjunctions,
                columns = listOf(
                    AvHoraTableColumn(
                        id = "pair",
                        title = "Pair",
                        width = 116.dp,
                        valueProvider = { "${it.planetA.shortLabel} + ${it.planetB.shortLabel}" }
                    ),
                    AvHoraTableColumn(
                        id = "sign_h",
                        title = "Sign / H#",
                        width = 126.dp,
                        sortKey = { it.house },
                        valueProvider = { "${it.rasi.sanskritName} (H${it.house})" }
                    ),
                    AvHoraTableColumn(
                        id = "orb",
                        title = "Exact Orb",
                        width = 96.dp,
                        alignment = TextAlign.End,
                        isMonospace = true,
                        sortKey = { it.angularOrbDegrees ?: Double.MAX_VALUE },
                        valueProvider = { item ->
                            item.angularOrbDegrees?.let { String.format(Locale.US, "%.2f°", it) } ?: "Unavailable"
                        }
                    ),
                    AvHoraTableColumn(
                        id = "class",
                        title = "Class",
                        width = 104.dp,
                        valueProvider = { item ->
                            when {
                                item.isPlanetaryWarCandidate -> "War (<=1°)"
                                item.isExactCloseConjunction -> "Close (<=6°)"
                                item.angularOrbDegrees == null -> "Sign Only"
                                else -> "Wide Yuti"
                            }
                        }
                    )
                ),
                testTag = "astro_table_conjunctions"
            )
        }
    }
}

// =============================================================================
// 8. RETROGRADE AND COMBUSTION COMPONENT
// =============================================================================

@Composable
fun RetrogradeAndCombustionComponent(
    snapshot: AstrologyDataSnapshot,
    onOpenDestination: (() -> Unit)? = null,
    modifier: Modifier = Modifier
) {
    val audit = snapshot.retrogradeCombustionAudit
    val conflicts = audit.filter { it.hasCombustionConflict }
    val status = when {
        audit.isEmpty() -> RegistryValidationStatus.MISSING_DATA
        conflicts.isNotEmpty() -> RegistryValidationStatus.CONFLICTING_SOURCES
        else -> RegistryValidationStatus.AVAILABLE_VERIFIED
    }

    AstroDataModuleShell(
        moduleIndex = 8,
        title = "Retrograde (Vakri) & Combustion (Asta)",
        subtitle = "API retrograde/combustion flags audited side-by-side against Surya Siddhanta solar separation orbs.",
        tradition = "Parashari Vedic",
        source = "API Flags vs Solar-Separation Cross-Check",
        settings = "Orbs: Moon 12°, Mars 17°, Merc 14°/12°(R), Jup 11°, Ven 10°/8°(R), Sat 15°",
        unit = "Boolean Flag · Solar Separation (°)",
        status = status,
        icon = Icons.Default.SyncProblem,
        destinationLabel = "Planets Table",
        onOpenDestination = onOpenDestination,
        testTag = "astro_component_retro_combust",
        modifier = modifier
    ) {
        if (conflicts.isNotEmpty()) {
            AstroUnavailableDataNotice(
                title = "Combustion Flag Conflict on ${conflicts.size} Body(ies)",
                reason = conflicts.joinToString(" · ") { it.statusNote } + ". Raw API flags are NOT overwritten.",
                status = RegistryValidationStatus.CONFLICTING_SOURCES
            )
        }
        AvHoraDataTable(
            rows = audit,
            columns = listOf(
                AvHoraTableColumn(
                    id = "body",
                    title = "Body",
                    width = 96.dp,
                    sortKey = { it.graha.name },
                    valueProvider = { "${it.graha.symbol} ${it.graha.name}" }
                ),
                AvHoraTableColumn(
                    id = "motion",
                    title = "Motion",
                    width = 90.dp,
                    valueProvider = { if (it.apiRetrogradeFlag) "Retrograde" else "Direct" }
                ),
                AvHoraTableColumn(
                    id = "api_combust",
                    title = "API Combust",
                    width = 96.dp,
                    valueProvider = { if (it.apiCombustFlag) "Combust" else "No" }
                ),
                AvHoraTableColumn(
                    id = "sun_delta",
                    title = "Sun Δ°",
                    width = 76.dp,
                    alignment = TextAlign.End,
                    isMonospace = true,
                    sortKey = { it.angularDistanceFromSunDeg ?: 999.0 },
                    valueProvider = { item ->
                        when {
                            item.graha.id.equals("sun", true) -> "—"
                            item.angularDistanceFromSunDeg != null -> String.format(Locale.US, "%.1f°", item.angularDistanceFromSunDeg)
                            else -> "N/A"
                        }
                    }
                ),
                AvHoraTableColumn(
                    id = "audit",
                    title = "Audit",
                    width = 96.dp,
                    valueProvider = { item ->
                        when {
                            item.hasCombustionConflict -> "Conflict"
                            item.longitudeDerivedCombust == true -> "Asta"
                            item.classicalCombustionOrbDeg == null -> "N/A"
                            item.angularDistanceFromSunDeg == null -> "Missing Lon"
                            else -> "Verified"
                        }
                    }
                )
            ),
            testTag = "astro_table_retro_combust"
        )
    }
}
