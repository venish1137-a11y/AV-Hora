package com.example.ui.dashboard

import androidx.compose.foundation.BorderStroke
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
import androidx.compose.foundation.layout.heightIn
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.widthIn
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.MenuBook
import androidx.compose.material.icons.filled.AccountBalance
import androidx.compose.material.icons.filled.ArrowDownward
import androidx.compose.material.icons.filled.ArrowUpward
import androidx.compose.material.icons.filled.BookmarkAdd
import androidx.compose.material.icons.filled.DashboardCustomize
import androidx.compose.material.icons.filled.Edit
import androidx.compose.material.icons.filled.FactCheck
import androidx.compose.material.icons.filled.RestartAlt
import androidx.compose.material3.CircularProgressIndicator
import androidx.compose.material3.HorizontalDivider
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.Surface
import androidx.compose.material3.Switch
import androidx.compose.material3.Text
import androidx.compose.material3.minimumInteractiveComponentSize
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.unit.dp
import com.example.data.local.BirthChartProfileEntity
import com.example.data.model.TerminologyMode
import com.example.ui.designsystem.AvHoraAnalyticalCard
import com.example.ui.designsystem.AvHoraGhostButton
import com.example.ui.designsystem.AvHoraModalDialog
import com.example.ui.designsystem.AvHoraPrimaryButton
import com.example.ui.designsystem.AvHoraSecondaryButton
import com.example.ui.designsystem.AvHoraStatusBadge
import com.example.ui.designsystem.AvHoraTheme
import com.example.ui.designsystem.AvHoraTone
import com.example.ui.designsystem.AvHoraViewportClass
import com.example.ui.designsystem.LocalAvHoraViewportClass
import com.example.ui.viewmodel.FormInputState
import com.example.ui.viewmodel.HoroscopeUiState
import com.example.ui.viewmodel.KundaliChartStyle

@OptIn(ExperimentalLayoutApi::class)
@Composable
fun AvHoraDashboardScreen(
    uiState: HoroscopeUiState,
    formState: FormInputState,
    activeProfile: BirthChartProfileEntity?,
    savedProfileCount: Int,
    cloudChartCount: Int,
    chartStyle: KundaliChartStyle,
    selectedRasiNumber: Int?,
    terminologyMode: TerminologyMode,
    onChartStyleChange: (KundaliChartStyle) -> Unit,
    onSelectRasi: (Int?) -> Unit,
    onSaveChart: () -> Unit,
    onOpenBirthForm: () -> Unit,
    onOpenKundaliWorkspace: () -> Unit,
    onOpenGrahas: () -> Unit,
    onOpenVargaCharts: () -> Unit,
    onOpenPrecisionLab: () -> Unit,
    onOpenReports: () -> Unit,
    onOpenSavedProfiles: () -> Unit,
    onOpenLifeInsightsSection: (String) -> Unit,
    onOpenDataCoverage: () -> Unit = {},
    onOpenTraditionsWorkspace: () -> Unit = {},
    onOpenClassicalLibrary: () -> Unit = {},
    modifier: Modifier = Modifier
) {
    val context = LocalContext.current
    val viewport = LocalAvHoraViewportClass.current
    val c = AvHoraTheme.colors

    var widgetConfig by remember { mutableStateOf(DashboardPreferencesStore.load(context)) }
    var showCustomizeModal by remember { mutableStateOf(false) }

    fun updateConfig(updated: DashboardWidgetConfig) {
        widgetConfig = updated
        DashboardPreferencesStore.save(context, updated)
    }

    when (uiState) {
        is HoroscopeUiState.AwaitingBirthInput -> {
            Box(
                modifier = modifier
                    .fillMaxSize()
                    .padding(viewport.horizontalScreenPadding),
                contentAlignment = Alignment.Center
            ) {
                AvHoraAnalyticalCard(
                    overline = "AV-HORA RESEARCH DASHBOARD",
                    title = "Precision Astrology Workspace",
                    subtitle = "All core astrology tools—birth charts, divisional charts, Shadbala, Ashtakavarga, Dashas, transits, and the Classical Knowledge Library—are ready to explore immediately without signing in.",
                    modifier = Modifier
                        .widthIn(max = 600.dp)
                        .testTag("dashboard_guest_welcome_card")
                ) {
                    FlowRow(
                        horizontalArrangement = Arrangement.spacedBy(10.dp),
                        verticalArrangement = Arrangement.spacedBy(10.dp)
                    ) {
                        AvHoraPrimaryButton(
                            text = "Enter Birth Details",
                            onClick = onOpenBirthForm,
                            leadingIcon = Icons.Default.Edit,
                            testTag = "dashboard_empty_enter_birth"
                        )
                        AvHoraSecondaryButton(
                            text = "Classical Library",
                            onClick = onOpenClassicalLibrary,
                            leadingIcon = Icons.AutoMirrored.Filled.MenuBook,
                            testTag = "dashboard_empty_classical_library"
                        )
                        AvHoraSecondaryButton(
                            text = "Saved Profiles ($savedProfileCount)",
                            onClick = onOpenSavedProfiles,
                            testTag = "dashboard_empty_saved_profiles"
                        )
                    }
                }
            }
        }

        is HoroscopeUiState.Loading -> {
            Box(
                modifier = modifier.fillMaxSize(),
                contentAlignment = Alignment.Center
            ) {
                Column(
                    horizontalAlignment = Alignment.CenterHorizontally,
                    verticalArrangement = Arrangement.spacedBy(12.dp)
                ) {
                    CircularProgressIndicator(color = c.gold)
                    Text(
                        text = "Computing ephemeris & assembling research dashboard…",
                        style = AvHoraTheme.typography.body,
                        color = c.inkSecondary
                    )
                }
            }
        }

        is HoroscopeUiState.Error -> {
            Box(
                modifier = modifier
                    .fillMaxSize()
                    .padding(viewport.horizontalScreenPadding),
                contentAlignment = Alignment.Center
            ) {
                AvHoraAnalyticalCard(
                    overline = "EPHEMERIS ERROR",
                    title = "Unable to Populate Dashboard",
                    subtitle = uiState.message,
                    badgeText = uiState.statusCode?.let { "HTTP $it" } ?: "Calculation Error",
                    badgeTone = AvHoraTone.WARNING,
                    modifier = Modifier.widthIn(max = 560.dp)
                ) {
                    AvHoraPrimaryButton(
                        text = "Return to Birth Form",
                        onClick = onOpenBirthForm
                    )
                }
            }
        }

        is HoroscopeUiState.Success -> {
            val parsed = uiState.data
            val snapshot = remember(parsed) { buildDashboardSnapshot(parsed) }
            val visibleWidgets = widgetConfig.visibleOrderedWidgets
            val isWide = viewport != AvHoraViewportClass.MOBILE
            val displayName = activeProfile?.name
                ?: formState.name.takeIf { it.isNotBlank() }
                ?: parsed.request.place

            // Build adaptive layout rows: full-width widgets get their own row; compact widgets pair up on Tablet/Desktop
            val layoutRows = remember(visibleWidgets, isWide) {
                if (!isWide) {
                    visibleWidgets.map { listOf(it) }
                } else {
                    val rows = mutableListOf<List<DashboardWidgetId>>()
                    var pendingCompact: DashboardWidgetId? = null
                    for (w in visibleWidgets) {
                        if (w.spansFullWidthOnWide) {
                            pendingCompact?.let {
                                rows.add(listOf(it))
                                pendingCompact = null
                            }
                            rows.add(listOf(w))
                        } else {
                            if (pendingCompact == null) {
                                pendingCompact = w
                            } else {
                                rows.add(listOf(pendingCompact, w))
                                pendingCompact = null
                            }
                        }
                    }
                    pendingCompact?.let { rows.add(listOf(it)) }
                    rows
                }
            }

            LazyColumn(
                modifier = modifier
                    .fillMaxSize()
                    .testTag("av_hora_dashboard_list"),
                contentPadding = PaddingValues(viewport.horizontalScreenPadding),
                verticalArrangement = Arrangement.spacedBy(AvHoraTheme.spacing.md)
            ) {
                // Editorial Dashboard Command Header
                item(key = "dashboard_command_header") {
                    Surface(
                        color = c.surface,
                        shape = AvHoraTheme.radius.cardShape,
                        border = BorderStroke(AvHoraTheme.borders.standard, c.borderAccent),
                        shadowElevation = AvHoraTheme.shadows.cardElevation,
                        modifier = Modifier.fillMaxWidth()
                    ) {
                        Column(
                            modifier = Modifier
                                .fillMaxWidth()
                                .padding(18.dp),
                            verticalArrangement = Arrangement.spacedBy(10.dp)
                        ) {
                            Row(
                                modifier = Modifier.fillMaxWidth(),
                                horizontalArrangement = Arrangement.SpaceBetween,
                                verticalAlignment = Alignment.Top
                            ) {
                                Column(
                                    modifier = Modifier.weight(1f),
                                    verticalArrangement = Arrangement.spacedBy(3.dp)
                                ) {
                                    Text(
                                        text = "AV-HORA · ANALYTICAL RESEARCH DASHBOARD",
                                        style = AvHoraTheme.typography.inscriptionOverline,
                                        color = c.gold
                                    )
                                    Text(
                                        text = "$displayName — Nativity Observatory",
                                        style = AvHoraTheme.typography.editorialDisplay,
                                        color = c.inkPrimary
                                    )
                                    Text(
                                        text = "${parsed.request.place} · ${parsed.request.date} ${parsed.request.time} · ${widgetConfig.selectedTradition.title} Lens · ${visibleWidgets.size} of 15 modules visible",
                                        style = AvHoraTheme.typography.bodyCompact,
                                        color = c.inkSecondary
                                    )
                                }
                            }

                            FlowRow(
                                horizontalArrangement = Arrangement.spacedBy(8.dp),
                                verticalArrangement = Arrangement.spacedBy(8.dp)
                            ) {
                                AvHoraSecondaryButton(
                                    text = "Customize Widgets (${visibleWidgets.size}/15)",
                                    onClick = { showCustomizeModal = true },
                                    leadingIcon = Icons.Default.DashboardCustomize,
                                    testTag = "dashboard_customize_button"
                                )
                                AvHoraSecondaryButton(
                                    text = "Edit Birth Data",
                                    onClick = onOpenBirthForm,
                                    leadingIcon = Icons.Default.Edit,
                                    testTag = "dashboard_edit_birth_button"
                                )
                                AvHoraSecondaryButton(
                                    text = "Traditions",
                                    onClick = onOpenTraditionsWorkspace,
                                    leadingIcon = Icons.Default.AccountBalance,
                                    testTag = "dashboard_open_traditions"
                                )
                                AvHoraSecondaryButton(
                                    text = "Data Coverage",
                                    onClick = onOpenDataCoverage,
                                    leadingIcon = Icons.Default.FactCheck,
                                    testTag = "dashboard_open_data_coverage"
                                )
                                AvHoraSecondaryButton(
                                    text = "Classical Library",
                                    onClick = onOpenClassicalLibrary,
                                    leadingIcon = Icons.AutoMirrored.Filled.MenuBook,
                                    testTag = "dashboard_open_classical_library"
                                )
                                AvHoraSecondaryButton(
                                    text = "Save Chart",
                                    onClick = onSaveChart,
                                    leadingIcon = Icons.Default.BookmarkAdd,
                                    testTag = "dashboard_top_save_button"
                                )
                            }
                        }
                    }
                }

                if (layoutRows.isEmpty()) {
                    item(key = "dashboard_all_hidden") {
                        AvHoraAnalyticalCard(
                            overline = "CUSTOMIZATION",
                            title = "All Dashboard Widgets Hidden",
                            subtitle = "Enable one or more research modules to display live calculations and interpretations."
                        ) {
                            AvHoraPrimaryButton(
                                text = "Restore Default 15 Modules",
                                onClick = {
                                    updateConfig(
                                        widgetConfig.copy(
                                            orderedWidgets = DashboardWidgetId.defaultOrder,
                                            hiddenWidgets = emptySet()
                                        )
                                    )
                                }
                            )
                        }
                    }
                } else {
                    items(
                        count = layoutRows.size,
                        key = { idx -> layoutRows[idx].joinToString("_") { it.id } }
                    ) { rowIdx ->
                        val rowWidgets = layoutRows[rowIdx]
                        if (rowWidgets.size == 1) {
                            RenderDashboardWidget(
                                widgetId = rowWidgets.first(),
                                snapshot = snapshot,
                                formState = formState,
                                activeProfile = activeProfile,
                                savedProfileCount = savedProfileCount,
                                cloudChartCount = cloudChartCount,
                                chartStyle = chartStyle,
                                selectedRasiNumber = selectedRasiNumber,
                                terminologyMode = terminologyMode,
                                selectedTradition = widgetConfig.selectedTradition,
                                onSelectTradition = { lens ->
                                    updateConfig(widgetConfig.copy(selectedTradition = lens))
                                },
                                onChartStyleChange = onChartStyleChange,
                                onSelectRasi = onSelectRasi,
                                onSaveChart = onSaveChart,
                                onOpenBirthForm = onOpenBirthForm,
                                onOpenKundaliWorkspace = onOpenKundaliWorkspace,
                                onOpenGrahas = onOpenGrahas,
                                onOpenVargaCharts = onOpenVargaCharts,
                                onOpenPrecisionLab = onOpenPrecisionLab,
                                onOpenReports = onOpenReports,
                                onOpenSavedProfiles = onOpenSavedProfiles,
                                onOpenLifeInsightsSection = onOpenLifeInsightsSection,
                                onOpenDataCoverage = onOpenDataCoverage,
                                onOpenTraditionsWorkspace = onOpenTraditionsWorkspace,
                                modifier = Modifier.fillMaxWidth()
                            )
                        } else {
                            Row(
                                modifier = Modifier.fillMaxWidth(),
                                horizontalArrangement = Arrangement.spacedBy(AvHoraTheme.spacing.md),
                                verticalAlignment = Alignment.Top
                            ) {
                                rowWidgets.forEach { wid ->
                                    Box(modifier = Modifier.weight(1f)) {
                                        RenderDashboardWidget(
                                            widgetId = wid,
                                            snapshot = snapshot,
                                            formState = formState,
                                            activeProfile = activeProfile,
                                            savedProfileCount = savedProfileCount,
                                            cloudChartCount = cloudChartCount,
                                            chartStyle = chartStyle,
                                            selectedRasiNumber = selectedRasiNumber,
                                            terminologyMode = terminologyMode,
                                            selectedTradition = widgetConfig.selectedTradition,
                                            onSelectTradition = { lens ->
                                                updateConfig(widgetConfig.copy(selectedTradition = lens))
                                            },
                                            onChartStyleChange = onChartStyleChange,
                                            onSelectRasi = onSelectRasi,
                                            onSaveChart = onSaveChart,
                                            onOpenBirthForm = onOpenBirthForm,
                                            onOpenKundaliWorkspace = onOpenKundaliWorkspace,
                                            onOpenGrahas = onOpenGrahas,
                                            onOpenVargaCharts = onOpenVargaCharts,
                                            onOpenPrecisionLab = onOpenPrecisionLab,
                                            onOpenReports = onOpenReports,
                                            onOpenSavedProfiles = onOpenSavedProfiles,
                                            onOpenLifeInsightsSection = onOpenLifeInsightsSection,
                                            onOpenDataCoverage = onOpenDataCoverage,
                                            onOpenTraditionsWorkspace = onOpenTraditionsWorkspace,
                                            modifier = Modifier.fillMaxWidth()
                                        )
                                    }
                                }
                            }
                        }
                    }
                }

                item(key = "dashboard_bottom_spacer") {
                    Spacer(modifier = Modifier.height(16.dp))
                }
            }

            if (showCustomizeModal) {
                DashboardCustomizationModal(
                    config = widgetConfig,
                    onUpdateConfig = { updateConfig(it) },
                    onDismiss = { showCustomizeModal = false }
                )
            }
        }
    }
}

@Composable
private fun RenderDashboardWidget(
    widgetId: DashboardWidgetId,
    snapshot: AvHoraDashboardSnapshot,
    formState: FormInputState,
    activeProfile: BirthChartProfileEntity?,
    savedProfileCount: Int,
    cloudChartCount: Int,
    chartStyle: KundaliChartStyle,
    selectedRasiNumber: Int?,
    terminologyMode: TerminologyMode,
    selectedTradition: AstrologyTraditionLens,
    onSelectTradition: (AstrologyTraditionLens) -> Unit,
    onChartStyleChange: (KundaliChartStyle) -> Unit,
    onSelectRasi: (Int?) -> Unit,
    onSaveChart: () -> Unit,
    onOpenBirthForm: () -> Unit,
    onOpenKundaliWorkspace: () -> Unit,
    onOpenGrahas: () -> Unit,
    onOpenVargaCharts: () -> Unit,
    onOpenPrecisionLab: () -> Unit,
    onOpenReports: () -> Unit,
    onOpenSavedProfiles: () -> Unit,
    onOpenLifeInsightsSection: (String) -> Unit,
    onOpenDataCoverage: () -> Unit,
    onOpenTraditionsWorkspace: () -> Unit,
    modifier: Modifier = Modifier
) {
    when (widgetId) {
        DashboardWidgetId.BIRTH_AND_SETTINGS -> BirthAndSettingsWidget(
            snapshot = snapshot,
            formState = formState,
            chartStyle = chartStyle,
            terminologyMode = terminologyMode,
            onEditBirthDetails = onOpenBirthForm,
            modifier = modifier
        )
        DashboardWidgetId.TRADITION_SELECTOR -> TraditionSelectorWidget(
            snapshot = snapshot,
            selectedTradition = selectedTradition,
            onSelectTradition = onSelectTradition,
            onOpenTraditionWorkspace = onOpenTraditionsWorkspace,
            modifier = modifier
        )
        DashboardWidgetId.ACTIVE_PROFILE -> ActiveChartProfileWidget(
            snapshot = snapshot,
            activeProfile = activeProfile,
            formState = formState,
            savedProfileCount = savedProfileCount,
            cloudChartCount = cloudChartCount,
            onSaveChart = onSaveChart,
            onOpenSavedProfiles = onOpenSavedProfiles,
            modifier = modifier
        )
        DashboardWidgetId.INTERACTIVE_D1_CHART -> InteractiveD1ChartWidget(
            snapshot = snapshot,
            chartStyle = chartStyle,
            selectedRasiNumber = selectedRasiNumber,
            onChartStyleChange = onChartStyleChange,
            onSelectRasi = onSelectRasi,
            onOpenVargaAtlas = onOpenVargaCharts,
            modifier = modifier
        )
        DashboardWidgetId.PLANETARY_OVERVIEW -> PlanetaryPositionOverviewWidget(
            snapshot = snapshot,
            onOpenGrahasDetail = onOpenGrahas,
            modifier = modifier
        )
        DashboardWidgetId.LAGNA_MOON_NAKSHATRA -> LagnaMoonNakshatraWidget(
            snapshot = snapshot,
            onOpenCoreDetail = onOpenKundaliWorkspace,
            modifier = modifier
        )
        DashboardWidgetId.CURRENT_MAHA_ANTARDASHA -> CurrentMahaAntardashaWidget(
            snapshot = snapshot,
            onOpenTimeStudio = { onOpenLifeInsightsSection("TIMELINE") },
            modifier = modifier
        )
        DashboardWidgetId.SUBORDINATE_DASHAS -> SubordinateDashasWidget(
            snapshot = snapshot,
            onOpenTimeStudio = { onOpenLifeInsightsSection("TIMELINE") },
            modifier = modifier
        )
        DashboardWidgetId.PLANETARY_STRENGTH -> PlanetaryStrengthWidget(
            snapshot = snapshot,
            onOpenStrengthDetail = onOpenGrahas,
            modifier = modifier
        )
        DashboardWidgetId.BHAVABALA_OVERVIEW -> BhavabalaOverviewWidget(
            snapshot = snapshot,
            onOpenHousesDetail = { onOpenLifeInsightsSection("PLANETS_HOUSES") },
            modifier = modifier
        )
        DashboardWidgetId.ASHTAKAVARGA_SUMMARY -> AshtakavargaSummaryWidget(
            snapshot = snapshot,
            onOpenPlanetsHousesDetail = { onOpenLifeInsightsSection("PLANETS_HOUSES") },
            modifier = modifier
        )
        DashboardWidgetId.VERIFIED_YOGAS -> VerifiedYogasWidget(
            snapshot = snapshot,
            onOpenYogasDetail = { onOpenLifeInsightsSection("YOGAS_RULES") },
            modifier = modifier
        )
        DashboardWidgetId.TRANSIT_ACTIVITY -> TransitActivityWidget(
            snapshot = snapshot,
            onOpenTransitsDetail = { onOpenLifeInsightsSection("TIMELINE") },
            modifier = modifier
        )
        DashboardWidgetId.SUPPORTING_OPPOSING -> SupportingOpposingWidget(
            snapshot = snapshot,
            onOpenLifeInsights = { onOpenLifeInsightsSection("HOME") },
            modifier = modifier
        )
        DashboardWidgetId.CALCULATION_VERIFICATION -> CalculationVerificationWidget(
            snapshot = snapshot,
            onOpenVerificationReports = onOpenDataCoverage,
            modifier = modifier
        )
    }
}

@OptIn(ExperimentalLayoutApi::class)
@Composable
private fun DashboardCustomizationModal(
    config: DashboardWidgetConfig,
    onUpdateConfig: (DashboardWidgetConfig) -> Unit,
    onDismiss: () -> Unit
) {
    val c = AvHoraTheme.colors

    AvHoraModalDialog(
        overline = "WORKSPACE CONFIGURATION",
        title = "Customize Dashboard Widgets",
        subtitle = "Toggle visibility, reorder modules, or apply a focused research preset. Preferences are saved locally.",
        onDismissRequest = onDismiss,
        testTag = "dashboard_customization_modal",
        actions = {
            AvHoraGhostButton(
                text = "Reset Default",
                leadingIcon = Icons.Default.RestartAlt,
                onClick = {
                    onUpdateConfig(
                        config.copy(
                            orderedWidgets = DashboardWidgetId.defaultOrder,
                            hiddenWidgets = emptySet()
                        )
                    )
                }
            )
            AvHoraPrimaryButton(
                text = "Done",
                onClick = onDismiss,
                testTag = "dashboard_customization_done"
            )
        }
    ) {
        Column(
            modifier = Modifier
                .fillMaxWidth()
                .heightIn(max = 430.dp)
                .verticalScroll(rememberScrollState()),
            verticalArrangement = Arrangement.spacedBy(10.dp)
        ) {
            Text(
                text = "RESEARCH PRESETS",
                style = AvHoraTheme.typography.inscriptionOverline,
                color = c.bronze
            )
            FlowRow(
                horizontalArrangement = Arrangement.spacedBy(6.dp),
                verticalArrangement = Arrangement.spacedBy(6.dp)
            ) {
                DashboardLayoutPreset.entries.forEach { preset ->
                    AvHoraSecondaryButton(
                        text = preset.title.substringBefore(" ("),
                        onClick = {
                            val hidden = DashboardWidgetId.entries.toSet() - preset.enabledWidgets
                            onUpdateConfig(config.copy(hiddenWidgets = hidden))
                        }
                    )
                }
            }

            HorizontalDivider(color = c.borderSubtle, thickness = AvHoraTheme.borders.hairline)

            Text(
                text = "WIDGET ORDER & VISIBILITY (${config.visibleOrderedWidgets.size}/${DashboardWidgetId.entries.size})",
                style = AvHoraTheme.typography.inscriptionOverline,
                color = c.bronze
            )

            config.orderedWidgets.forEachIndexed { idx, wid ->
                val isVisible = wid !in config.hiddenWidgets
                Surface(
                    color = c.surfaceSubtle,
                    shape = AvHoraTheme.radius.buttonShape,
                    border = BorderStroke(AvHoraTheme.borders.hairline, c.border),
                    modifier = Modifier.fillMaxWidth()
                ) {
                    Row(
                        modifier = Modifier
                            .fillMaxWidth()
                            .padding(horizontal = 10.dp, vertical = 6.dp),
                        verticalAlignment = Alignment.CenterVertically,
                        horizontalArrangement = Arrangement.spacedBy(6.dp)
                    ) {
                        Column(modifier = Modifier.weight(1f)) {
                            Text(
                                text = wid.title,
                                style = AvHoraTheme.typography.cardTitle,
                                color = if (isVisible) c.inkPrimary else c.inkMuted,
                                maxLines = 1,
                                overflow = TextOverflow.Ellipsis
                            )
                            AvHoraStatusBadge(text = wid.category, tone = AvHoraTone.NEUTRAL)
                        }

                        IconButton(
                            enabled = idx > 0,
                            onClick = {
                                val mutable = config.orderedWidgets.toMutableList()
                                val item = mutable.removeAt(idx)
                                mutable.add(idx - 1, item)
                                onUpdateConfig(config.copy(orderedWidgets = mutable))
                            },
                            modifier = Modifier
                                .minimumInteractiveComponentSize()
                                .size(48.dp)
                        ) {
                            Icon(
                                imageVector = Icons.Default.ArrowUpward,
                                contentDescription = "Move ${wid.title} up",
                                tint = if (idx > 0) c.gold else c.inkMuted
                            )
                        }

                        IconButton(
                            enabled = idx < config.orderedWidgets.lastIndex,
                            onClick = {
                                val mutable = config.orderedWidgets.toMutableList()
                                val item = mutable.removeAt(idx)
                                mutable.add(idx + 1, item)
                                onUpdateConfig(config.copy(orderedWidgets = mutable))
                            },
                            modifier = Modifier
                                .minimumInteractiveComponentSize()
                                .size(48.dp)
                        ) {
                            Icon(
                                imageVector = Icons.Default.ArrowDownward,
                                contentDescription = "Move ${wid.title} down",
                                tint = if (idx < config.orderedWidgets.lastIndex) c.gold else c.inkMuted
                            )
                        }

                        Switch(
                            checked = isVisible,
                            onCheckedChange = { checked ->
                                val updatedHidden = if (checked) {
                                    config.hiddenWidgets - wid
                                } else {
                                    config.hiddenWidgets + wid
                                }
                                onUpdateConfig(config.copy(hiddenWidgets = updatedHidden))
                            },
                            modifier = Modifier.testTag("dashboard_toggle_${wid.id}")
                        )
                    }
                }
            }
        }
    }
}
