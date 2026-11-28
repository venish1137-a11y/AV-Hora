package com.example.ui.coverage

import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.ExperimentalLayoutApi
import androidx.compose.foundation.layout.FlowRow
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.widthIn
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.OpenInNew
import androidx.compose.material.icons.filled.Dataset
import androidx.compose.material.icons.filled.Edit
import androidx.compose.material.icons.filled.FactCheck
import androidx.compose.material.icons.filled.SyncProblem
import androidx.compose.material.icons.filled.ViewModule
import androidx.compose.material3.CircularProgressIndicator
import androidx.compose.material3.HorizontalDivider
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.material3.minimumInteractiveComponentSize
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.saveable.rememberSaveable
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import com.example.data.registry.AstrologyDataDomain
import com.example.data.registry.AstrologyDataFieldRecord
import com.example.data.registry.AstrologyDataRegistry
import com.example.data.registry.AstrologyDataSnapshot
import com.example.data.registry.RegistryDestinationTarget
import com.example.data.registry.RegistryValidationStatus
import com.example.ui.components.astrodata.AshtakavargaComponent
import com.example.ui.components.astrodata.AspectsComponent
import com.example.ui.components.astrodata.BhavabalaComponent
import com.example.ui.components.astrodata.BirthDataComponent
import com.example.ui.components.astrodata.ConjunctionsComponent
import com.example.ui.components.astrodata.DashaPeriodsComponent
import com.example.ui.components.astrodata.DivisionalChartsComponent
import com.example.ui.components.astrodata.JaiminiFactorsComponent
import com.example.ui.components.astrodata.NakshatraAndPadaComponent
import com.example.ui.components.astrodata.PlanetaryDignityComponent
import com.example.ui.components.astrodata.PlanetaryLongitudeComponent
import com.example.ui.components.astrodata.RetrogradeAndCombustionComponent
import com.example.ui.components.astrodata.ShadbalaComponent
import com.example.ui.components.astrodata.SignAndHousePlacementsComponent
import com.example.ui.components.astrodata.TransitsComponent
import com.example.ui.components.astrodata.YogasComponent
import com.example.ui.components.astrodata.toAvHoraTone
import com.example.ui.designsystem.AvHoraAnalyticalCard
import com.example.ui.designsystem.AvHoraExpandablePanel
import com.example.ui.designsystem.AvHoraGhostButton
import com.example.ui.designsystem.AvHoraMetricTile
import com.example.ui.designsystem.AvHoraPrimaryButton
import com.example.ui.designsystem.AvHoraResponsiveGrid
import com.example.ui.designsystem.AvHoraSecondaryButton
import com.example.ui.designsystem.AvHoraStatusBadge
import com.example.ui.designsystem.AvHoraTheme
import com.example.ui.designsystem.AvHoraTone
import com.example.ui.designsystem.LocalAvHoraViewportClass
import com.example.ui.theme.JetBrainsMonoFontFamily
import com.example.ui.viewmodel.HoroscopeUiState

private enum class CoverageWorkspaceTab(val label: String) {
    COVERAGE_AUDIT("Data Coverage & Registry"),
    DATA_MODULES("16 Reusable Data Modules")
}

private enum class ModuleGroupFilter(val label: String) {
    ALL("All 16 Modules"),
    CORE("Core Ephemeris (1–8)"),
    ADVANCED("Matrices, Dashas & Systems (9–16)")
}

@OptIn(ExperimentalLayoutApi::class)
@Composable
fun AvHoraDataCoverageScreen(
    uiState: HoroscopeUiState,
    onOpenBirthForm: () -> Unit,
    onNavigateToTarget: (RegistryDestinationTarget) -> Unit,
    modifier: Modifier = Modifier
) {
    val viewport = LocalAvHoraViewportClass.current
    val c = AvHoraTheme.colors

    var activeTab by rememberSaveable { mutableStateOf(CoverageWorkspaceTab.COVERAGE_AUDIT) }
    var selectedStatusFilter by rememberSaveable { mutableStateOf<String>("ALL") }
    var selectedTraditionFilter by rememberSaveable { mutableStateOf<String>("ALL") }
    var selectedModuleGroup by rememberSaveable { mutableStateOf(ModuleGroupFilter.ALL) }

    when (uiState) {
        is HoroscopeUiState.AwaitingBirthInput -> {
            Box(
                modifier = modifier
                    .fillMaxSize()
                    .padding(viewport.horizontalScreenPadding),
                contentAlignment = Alignment.Center
            ) {
                AvHoraAnalyticalCard(
                    overline = "AV-HORA CENTRAL DATA REGISTRY",
                    title = "No Active Birth Chart Loaded",
                    subtitle = "Calculate a birth chart or load a saved profile to inspect live data coverage, validation statuses, cross-source conflicts, and all 16 astrological data modules.",
                    leadingIcon = Icons.Default.Dataset,
                    modifier = Modifier.widthIn(max = 580.dp)
                ) {
                    AvHoraPrimaryButton(
                        text = "Enter Birth Details",
                        onClick = onOpenBirthForm,
                        leadingIcon = Icons.Default.Edit,
                        testTag = "coverage_empty_enter_birth"
                    )
                }
            }
            return
        }

        is HoroscopeUiState.Loading -> {
            Box(modifier = modifier.fillMaxSize(), contentAlignment = Alignment.Center) {
                Column(
                    horizontalAlignment = Alignment.CenterHorizontally,
                    verticalArrangement = Arrangement.spacedBy(12.dp)
                ) {
                    CircularProgressIndicator(color = c.gold)
                    Text(
                        text = "Auditing astronomical sources and building Central Data Registry…",
                        style = AvHoraTheme.typography.bodyCompact,
                        color = c.inkSecondary
                    )
                }
            }
            return
        }

        is HoroscopeUiState.Error -> {
            Box(
                modifier = modifier
                    .fillMaxSize()
                    .padding(viewport.horizontalScreenPadding),
                contentAlignment = Alignment.Center
            ) {
                AvHoraAnalyticalCard(
                    overline = "DATA COVERAGE UNAVAILABLE",
                    title = "Calculation Source Error",
                    subtitle = uiState.message,
                    badgeText = "Error",
                    badgeTone = AvHoraTone.WARNING,
                    modifier = Modifier.widthIn(max = 560.dp)
                ) {
                    AvHoraPrimaryButton(
                        text = "Open Birth Calculator",
                        onClick = onOpenBirthForm,
                        testTag = "coverage_error_retry"
                    )
                }
            }
            return
        }

        is HoroscopeUiState.Success -> {
            val parsed = uiState.data
            val snapshot = remember(parsed) { AstrologyDataRegistry.buildSnapshot(parsed) }
            val summary = snapshot.coverageSummary

            val filteredRecords = remember(snapshot, selectedStatusFilter, selectedTraditionFilter) {
                snapshot.registryRecords.filter { rec ->
                    val statusMatches = selectedStatusFilter == "ALL" || rec.validationStatus.name == selectedStatusFilter
                    val tradMatches = selectedTraditionFilter == "ALL" ||
                        rec.astrologyTradition.contains(selectedTraditionFilter, ignoreCase = true)
                    statusMatches && tradMatches
                }
            }

            val conflictRecords = remember(snapshot) {
                snapshot.recordsByStatus(RegistryValidationStatus.CONFLICTING_SOURCES)
            }

            LazyColumn(
                modifier = modifier
                    .fillMaxSize()
                    .testTag("av_hora_data_coverage_screen"),
                contentPadding = PaddingValues(
                    horizontal = viewport.horizontalScreenPadding,
                    vertical = AvHoraTheme.spacing.sectionGap
                ),
                verticalArrangement = Arrangement.spacedBy(AvHoraTheme.spacing.md)
            ) {
                // Header & Tab Switcher
                item(key = "coverage_header") {
                    AvHoraAnalyticalCard(
                        overline = "CENTRAL DATA REGISTRY & COVERAGE AUDIT",
                        title = "Complete Astrological Data Utilisation",
                        subtitle = "Active chart: ${parsed.request.place} (${parsed.request.date} ${parsed.request.time}) · Snapshot audited at ${snapshot.evaluatedAtIso}",
                        leadingIcon = Icons.Default.FactCheck,
                        badgeText = "${summary.totalFields} Registered Fields",
                        badgeTone = AvHoraTone.GOLD,
                        testTag = "coverage_header_card"
                    ) {
                        // Data integrity charter strip
                        Surface(
                            color = c.surfaceSubtle,
                            shape = AvHoraTheme.radius.cardShape,
                            border = BorderStroke(AvHoraTheme.borders.hairline, c.border),
                            modifier = Modifier.fillMaxWidth()
                        ) {
                            Text(
                                text = "Data Integrity Policy: Unavailable or unsupported fields are explicitly marked 'Unavailable' / 'Unsupported' and never coerced to 0. Missing placements are never synthesized via AI. Source calculations are preserved verbatim alongside interpretations.",
                                style = AvHoraTheme.typography.caption,
                                color = c.inkSecondary,
                                modifier = Modifier.padding(12.dp)
                            )
                        }

                        // 5-Bucket Coverage Summary Grid (factual counts, no fabricated scores)
                        AvHoraResponsiveGrid(
                            items = listOf(
                                Triple("Available (Verified)", "${summary.availableVerifiedCount}", AvHoraTone.POSITIVE),
                                Triple("Unverified / Approx", "${summary.availableUnverifiedCount}", AvHoraTone.CAUTION),
                                Triple("Missing Data", "${summary.missingDataCount}", AvHoraTone.WARNING),
                                Triple("Unsupported", "${summary.unsupportedCount}", AvHoraTone.NEUTRAL),
                                Triple("Conflicting Sources", "${summary.conflictingSourcesCount}", AvHoraTone.WARNING)
                            ),
                            mobileColumns = 2,
                            tabletColumns = 3,
                            desktopColumns = 5
                        ) { (label, count, tone) ->
                            AvHoraMetricTile(
                                label = label,
                                value = count,
                                supportingText = "of ${summary.totalFields} fields",
                                tone = tone
                            )
                        }

                        // Workspace Mode Switcher
                        FlowRow(
                            horizontalArrangement = Arrangement.spacedBy(10.dp),
                            verticalArrangement = Arrangement.spacedBy(8.dp)
                        ) {
                            CoverageWorkspaceTab.entries.forEach { tab ->
                                val isSelected = activeTab == tab
                                if (isSelected) {
                                    AvHoraPrimaryButton(
                                        text = tab.label,
                                        onClick = { activeTab = tab },
                                        leadingIcon = if (tab == CoverageWorkspaceTab.COVERAGE_AUDIT) Icons.Default.Dataset else Icons.Default.ViewModule,
                                        testTag = "coverage_tab_${tab.name.lowercase()}"
                                    )
                                } else {
                                    AvHoraSecondaryButton(
                                        text = tab.label,
                                        onClick = { activeTab = tab },
                                        leadingIcon = if (tab == CoverageWorkspaceTab.COVERAGE_AUDIT) Icons.Default.Dataset else Icons.Default.ViewModule,
                                        testTag = "coverage_tab_${tab.name.lowercase()}"
                                    )
                                }
                            }
                        }
                    }
                }

                if (activeTab == CoverageWorkspaceTab.COVERAGE_AUDIT) {
                    // Dedicated Conflicting Source Results Section
                    if (conflictRecords.isNotEmpty()) {
                        item(key = "conflict_ledger") {
                            AvHoraAnalyticalCard(
                                overline = "CROSS-SOURCE CONFLICT LEDGER",
                                title = "Conflicting Source Results (${conflictRecords.size})",
                                subtitle = "Whenever independent sources or astrological frames diverge, both readings are preserved side-by-side without overwriting raw calculations.",
                                leadingIcon = Icons.Default.SyncProblem,
                                badgeText = "${conflictRecords.size} Active",
                                badgeTone = AvHoraTone.WARNING,
                                testTag = "coverage_conflict_ledger"
                            ) {
                                Column(verticalArrangement = Arrangement.spacedBy(10.dp)) {
                                    conflictRecords.forEach { rec ->
                                        val detail = rec.conflictDetail
                                        if (detail != null) {
                                            Surface(
                                                color = c.surfaceSubtle,
                                                shape = AvHoraTheme.radius.cardShape,
                                                border = BorderStroke(AvHoraTheme.borders.standard, c.warning.copy(alpha = 0.4f)),
                                                modifier = Modifier.fillMaxWidth()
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
                                                        Text(
                                                            text = rec.fieldName,
                                                            style = AvHoraTheme.typography.cardTitle,
                                                            color = c.inkPrimary,
                                                            fontWeight = FontWeight.SemiBold,
                                                            modifier = Modifier.weight(1f)
                                                        )
                                                        AvHoraStatusBadge(text = rec.astrologyTradition, tone = AvHoraTone.BRONZE)
                                                    }
                                                    AvHoraResponsiveGrid(
                                                        items = listOf(
                                                            detail.sourceALabel to detail.sourceAValue,
                                                            detail.sourceBLabel to detail.sourceBValue
                                                        ),
                                                        mobileColumns = 1,
                                                        tabletColumns = 2,
                                                        desktopColumns = 2
                                                    ) { (srcLabel, srcVal) ->
                                                        Surface(
                                                            color = c.surfaceElevated,
                                                            shape = AvHoraTheme.radius.cardShape,
                                                            border = BorderStroke(AvHoraTheme.borders.hairline, c.border),
                                                            modifier = Modifier.fillMaxWidth()
                                                        ) {
                                                            Column(
                                                                modifier = Modifier.padding(10.dp),
                                                                verticalArrangement = Arrangement.spacedBy(4.dp)
                                                            ) {
                                                                Text(
                                                                    text = srcLabel,
                                                                    style = AvHoraTheme.typography.caption,
                                                                    fontWeight = FontWeight.SemiBold,
                                                                    color = c.gold
                                                                )
                                                                Text(
                                                                    text = srcVal,
                                                                    style = AvHoraTheme.typography.bodyCompact,
                                                                    color = c.inkPrimary
                                                                )
                                                            }
                                                        }
                                                    }
                                                    Text(
                                                        text = detail.resolutionNote,
                                                        style = AvHoraTheme.typography.caption,
                                                        color = c.inkSecondary
                                                    )
                                                }
                                            }
                                        }
                                    }
                                }
                            }
                        }
                    }

                    // Filter Controls for Central Data Registry
                    item(key = "registry_filters") {
                        AvHoraAnalyticalCard(
                            overline = "REGISTRY FILTERS",
                            title = "Filter by Validation Status & Tradition",
                            subtitle = "Showing ${filteredRecords.size} of ${summary.totalFields} registered astrological data fields.",
                            testTag = "coverage_filters_card"
                        ) {
                            Text(
                                text = "Validation Status",
                                style = AvHoraTheme.typography.caption,
                                fontWeight = FontWeight.SemiBold,
                                color = c.inkMuted
                            )
                            FlowRow(
                                horizontalArrangement = Arrangement.spacedBy(8.dp),
                                verticalArrangement = Arrangement.spacedBy(8.dp)
                            ) {
                                val statusOptions = listOf("ALL" to "All (${summary.totalFields})") +
                                    RegistryValidationStatus.entries.map { st ->
                                        st.name to "${st.shortLabel} (${snapshot.recordsByStatus(st).size})"
                                    }
                                statusOptions.forEach { (key, label) ->
                                    CoverageFilterChip(
                                        label = label,
                                        selected = selectedStatusFilter == key,
                                        onClick = { selectedStatusFilter = key },
                                        testTag = "coverage_status_filter_${key.lowercase()}"
                                    )
                                }
                            }

                            Text(
                                text = "Astrology Tradition",
                                style = AvHoraTheme.typography.caption,
                                fontWeight = FontWeight.SemiBold,
                                color = c.inkMuted
                            )
                            FlowRow(
                                horizontalArrangement = Arrangement.spacedBy(8.dp),
                                verticalArrangement = Arrangement.spacedBy(8.dp)
                            ) {
                                val tradOptions = listOf(
                                    "ALL" to "All Traditions",
                                    "Parashari" to "Parashari",
                                    "KP" to "KP System",
                                    "Jaimini" to "Jaimini",
                                    "Tajika" to "Tajika",
                                    "Western" to "Western / Hellenistic",
                                    "Multi-Tradition" to "Multi-Tradition Core"
                                )
                                tradOptions.forEach { (key, label) ->
                                    CoverageFilterChip(
                                        label = label,
                                        selected = selectedTraditionFilter == key,
                                        onClick = { selectedTraditionFilter = key },
                                        testTag = "coverage_trad_filter_${key.lowercase().replace(" ", "_")}"
                                    )
                                }
                            }
                        }
                    }

                    // Registry Field Cards with ALL 9 required metadata fields + destination links
                    items(
                        items = filteredRecords,
                        key = { it.id }
                    ) { record ->
                        RegistryFieldAuditCard(
                            record = record,
                            onNavigateToTarget = onNavigateToTarget
                        )
                    }
                } else {
                    // Tab 2: Live Preview of All 16 Reusable Astrological Data Components
                    item(key = "module_group_filters") {
                        AvHoraAnalyticalCard(
                            overline = "16 REUSABLE DATA MODULES",
                            title = "Live Astrological Data Components",
                            subtitle = "Every reusable component renders live data from the active chart, marks unavailable/unsupported fields without coercing to zero, and links to its target screen.",
                            testTag = "coverage_modules_filter_card"
                        ) {
                            FlowRow(
                                horizontalArrangement = Arrangement.spacedBy(8.dp),
                                verticalArrangement = Arrangement.spacedBy(8.dp)
                            ) {
                                ModuleGroupFilter.entries.forEach { grp ->
                                    CoverageFilterChip(
                                        label = grp.label,
                                        selected = selectedModuleGroup == grp,
                                        onClick = { selectedModuleGroup = grp },
                                        testTag = "coverage_module_group_${grp.name.lowercase()}"
                                    )
                                }
                            }
                        }
                    }

                    val activeDomains = when (selectedModuleGroup) {
                        ModuleGroupFilter.ALL -> AstrologyDataDomain.entries
                        ModuleGroupFilter.CORE -> AstrologyDataDomain.entries.filter { it.order <= 8 }
                        ModuleGroupFilter.ADVANCED -> AstrologyDataDomain.entries.filter { it.order >= 9 }
                    }

                    items(
                        items = activeDomains,
                        key = { "module_${it.name}" }
                    ) { domain ->
                        RenderAstroDataDomainModule(
                            domain = domain,
                            snapshot = snapshot,
                            onNavigateToTarget = onNavigateToTarget
                        )
                    }
                }
            }
        }
    }
}

@Composable
private fun CoverageFilterChip(
    label: String,
    selected: Boolean,
    onClick: () -> Unit,
    testTag: String
) {
    val c = AvHoraTheme.colors
    Surface(
        color = if (selected) c.goldContainer else c.surfaceSubtle,
        shape = AvHoraTheme.radius.pillShape,
        border = BorderStroke(
            width = if (selected) AvHoraTheme.borders.emphasis else AvHoraTheme.borders.hairline,
            color = if (selected) c.gold else c.border
        ),
        modifier = Modifier
            .minimumInteractiveComponentSize()
            .clickable(onClick = onClick)
            .testTag(testTag)
    ) {
        Text(
            text = label,
            style = AvHoraTheme.typography.caption,
            color = if (selected) c.gold else c.inkSecondary,
            fontWeight = if (selected) FontWeight.SemiBold else FontWeight.Medium,
            modifier = Modifier.padding(horizontal = 12.dp, vertical = 8.dp)
        )
    }
}

@Composable
private fun RegistryFieldAuditCard(
    record: AstrologyDataFieldRecord,
    onNavigateToTarget: (RegistryDestinationTarget) -> Unit
) {
    val c = AvHoraTheme.colors
    val startExpanded = record.validationStatus == RegistryValidationStatus.CONFLICTING_SOURCES ||
        record.validationStatus == RegistryValidationStatus.MISSING_DATA ||
        record.validationStatus == RegistryValidationStatus.UNSUPPORTED_CALCULATION
    var isExpanded by rememberSaveable(record.id) { mutableStateOf(startExpanded) }

    AvHoraExpandablePanel(
        title = record.fieldName,
        expanded = isExpanded,
        onToggle = { isExpanded = !isExpanded },
        subtitle = "${record.domain.shortLabel} · ${record.astrologyTradition}",
        badgeText = record.validationStatus.shortLabel,
        badgeTone = record.validationStatus.toAvHoraTone(),
        testTag = "registry_record_${record.id}"
    ) {
        Column(verticalArrangement = Arrangement.spacedBy(10.dp)) {
            // Raw source value (explicitly distinct from interpretation, never coerced to 0)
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
                        text = "RAW SOURCE VALUE",
                        style = AvHoraTheme.typography.inscriptionOverline,
                        color = c.inkMuted
                    )
                    Text(
                        text = record.rawValueSummary ?: when (record.validationStatus) {
                            RegistryValidationStatus.UNSUPPORTED_CALCULATION -> "Unsupported in current engine (never coerced to 0 or generated by AI)"
                            else -> "Unavailable in active chart payload (never coerced to 0)"
                        },
                        style = AvHoraTheme.typography.bodyCompact,
                        fontFamily = if (record.rawValueSummary == null) null else JetBrainsMonoFontFamily,
                        color = if (record.rawValueSummary == null) c.warning else c.inkPrimary
                    )
                }
            }

            if (!record.interpretedSummary.isNullOrBlank()) {
                Surface(
                    color = c.surfaceSubtle,
                    shape = AvHoraTheme.radius.cardShape,
                    border = BorderStroke(AvHoraTheme.borders.hairline, c.bronze.copy(alpha = 0.4f)),
                    modifier = Modifier.fillMaxWidth()
                ) {
                    Column(
                        modifier = Modifier.padding(12.dp),
                        verticalArrangement = Arrangement.spacedBy(4.dp)
                    ) {
                        Text(
                            text = "SEPARATE RULE-BASED INTERPRETATION (NON-DESTRUCTIVE)",
                            style = AvHoraTheme.typography.inscriptionOverline,
                            color = c.bronze
                        )
                        Text(
                            text = record.interpretedSummary,
                            style = AvHoraTheme.typography.bodyCompact,
                            color = c.inkSecondary
                        )
                    }
                }
            }

            HorizontalDivider(color = c.borderSubtle)

            // All 9 Required Central Data Registry Metadata Fields
            val metaRows = listOf(
                "1. Field Name" to record.fieldName,
                "2. Data Type" to record.dataType,
                "3. Astrology Tradition" to record.astrologyTradition,
                "4. Calculation Source" to record.calculationSource,
                "5. Calculation Settings" to record.calculationSettings,
                "6. Unit" to record.unit,
                "7. Validation Status" to "${record.validationStatus.label} — ${record.validationStatus.description}",
                "8. Last Updated" to record.lastUpdatedTimestamp,
                "9. Dependencies" to if (record.dependencies.isEmpty()) "None (Primary Input)" else record.dependencies.joinToString(", ")
            )

            Column(verticalArrangement = Arrangement.spacedBy(6.dp)) {
                metaRows.forEach { (k, v) ->
                    Row(
                        modifier = Modifier.fillMaxWidth(),
                        horizontalArrangement = Arrangement.spacedBy(10.dp),
                        verticalAlignment = Alignment.Top
                    ) {
                        Text(
                            text = k,
                            style = AvHoraTheme.typography.caption,
                            fontWeight = FontWeight.SemiBold,
                            color = c.inkMuted,
                            modifier = Modifier.widthIn(min = 132.dp, max = 148.dp)
                        )
                        Text(
                            text = v,
                            style = AvHoraTheme.typography.bodyCompact,
                            color = c.inkPrimary,
                            modifier = Modifier.weight(1f)
                        )
                    }
                }
            }

            HorizontalDivider(color = c.borderSubtle)

            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.SpaceBetween,
                verticalAlignment = Alignment.CenterVertically
            ) {
                AvHoraStatusBadge(
                    text = "Destination: ${record.destination.displayLabel}",
                    tone = AvHoraTone.INFO
                )
                if (record.destination != RegistryDestinationTarget.DATA_COVERAGE) {
                    AvHoraGhostButton(
                        text = "Open",
                        onClick = { onNavigateToTarget(record.destination) },
                        leadingIcon = Icons.AutoMirrored.Filled.OpenInNew,
                        testTag = "registry_open_${record.id}"
                    )
                }
            }
        }
    }
}

@Composable
private fun RenderAstroDataDomainModule(
    domain: AstrologyDataDomain,
    snapshot: AstrologyDataSnapshot,
    onNavigateToTarget: (RegistryDestinationTarget) -> Unit
) {
    when (domain) {
        AstrologyDataDomain.BIRTH_DATA -> BirthDataComponent(
            snapshot = snapshot,
            onOpenDestination = { onNavigateToTarget(RegistryDestinationTarget.KUNDALI_FORM) }
        )
        AstrologyDataDomain.PLANETARY_LONGITUDE -> PlanetaryLongitudeComponent(
            snapshot = snapshot,
            onOpenDestination = { onNavigateToTarget(RegistryDestinationTarget.GRAHAS_EPHEMERIS) }
        )
        AstrologyDataDomain.SIGN_HOUSE_PLACEMENTS -> SignAndHousePlacementsComponent(
            snapshot = snapshot,
            onOpenDestination = { onNavigateToTarget(RegistryDestinationTarget.KUNDALI_WORKSPACE) }
        )
        AstrologyDataDomain.NAKSHATRA_PADA -> NakshatraAndPadaComponent(
            snapshot = snapshot,
            onOpenDestination = { onNavigateToTarget(RegistryDestinationTarget.GRAHAS_EPHEMERIS) }
        )
        AstrologyDataDomain.PLANETARY_DIGNITY -> PlanetaryDignityComponent(
            snapshot = snapshot,
            onOpenDestination = { onNavigateToTarget(RegistryDestinationTarget.LIFE_INSIGHTS_PLANETS) }
        )
        AstrologyDataDomain.ASPECTS -> AspectsComponent(
            snapshot = snapshot,
            onOpenDestination = { onNavigateToTarget(RegistryDestinationTarget.PRECISION_LAB) }
        )
        AstrologyDataDomain.CONJUNCTIONS -> ConjunctionsComponent(
            snapshot = snapshot,
            onOpenDestination = { onNavigateToTarget(RegistryDestinationTarget.GRAHAS_EPHEMERIS) }
        )
        AstrologyDataDomain.RETROGRADE_COMBUSTION -> RetrogradeAndCombustionComponent(
            snapshot = snapshot,
            onOpenDestination = { onNavigateToTarget(RegistryDestinationTarget.GRAHAS_EPHEMERIS) }
        )
        AstrologyDataDomain.DIVISIONAL_CHARTS -> DivisionalChartsComponent(
            snapshot = snapshot,
            onOpenDestination = { onNavigateToTarget(RegistryDestinationTarget.VARGA_ATLAS) }
        )
        AstrologyDataDomain.SHADBALA -> ShadbalaComponent(
            snapshot = snapshot,
            onOpenDestination = { onNavigateToTarget(RegistryDestinationTarget.GRAHAS_EPHEMERIS) }
        )
        AstrologyDataDomain.BHAVABALA -> BhavabalaComponent(
            snapshot = snapshot,
            onOpenDestination = null
        )
        AstrologyDataDomain.ASHTAKAVARGA -> AshtakavargaComponent(
            snapshot = snapshot,
            onOpenDestination = { onNavigateToTarget(RegistryDestinationTarget.PRECISION_LAB) }
        )
        AstrologyDataDomain.YOGAS -> YogasComponent(
            snapshot = snapshot,
            onOpenDestination = { onNavigateToTarget(RegistryDestinationTarget.LIFE_INSIGHTS_YOGAS) }
        )
        AstrologyDataDomain.DASHA_PERIODS -> DashaPeriodsComponent(
            snapshot = snapshot,
            onOpenDestination = { onNavigateToTarget(RegistryDestinationTarget.LIFE_INSIGHTS_TIMELINE) }
        )
        AstrologyDataDomain.TRANSITS -> TransitsComponent(
            snapshot = snapshot,
            onOpenDestination = { onNavigateToTarget(RegistryDestinationTarget.LIFE_INSIGHTS_TIMELINE) }
        )
        AstrologyDataDomain.JAIMINI_FACTORS -> JaiminiFactorsComponent(
            snapshot = snapshot,
            onOpenDestination = { onNavigateToTarget(RegistryDestinationTarget.GRAHAS_EPHEMERIS) }
        )
    }
}
