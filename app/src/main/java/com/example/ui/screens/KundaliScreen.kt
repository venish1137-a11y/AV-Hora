package com.example.ui.screens

import androidx.compose.animation.AnimatedVisibility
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
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.layout.widthIn
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.LazyRow
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.ArrowForward
import androidx.compose.material.icons.filled.AccessTime
import androidx.compose.material.icons.filled.AutoAwesome
import androidx.compose.material.icons.filled.BookmarkAdd
import androidx.compose.material.icons.filled.CalendarMonth
import androidx.compose.material.icons.filled.Dashboard
import androidx.compose.material.icons.filled.ExpandLess
import androidx.compose.material.icons.filled.ExpandMore
import androidx.compose.material.icons.filled.LocationOn
import androidx.compose.material.icons.filled.Person
import androidx.compose.material.icons.filled.Public
import androidx.compose.material.icons.filled.Refresh
import androidx.compose.material.icons.filled.RestartAlt
import androidx.compose.material.icons.outlined.Explore
import androidx.compose.material.icons.outlined.GridView
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.LinearProgressIndicator
import androidx.compose.ui.draw.shadow
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.graphicsLayer
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.material3.AlertDialog
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.CircularProgressIndicator
import androidx.compose.material3.DatePicker
import androidx.compose.material3.DatePickerDialog
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.FilterChip
import androidx.compose.material3.FilterChipDefaults
import androidx.compose.material3.HorizontalDivider
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.ModalBottomSheet
import androidx.compose.material3.OutlinedButton
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
import androidx.compose.material3.TimePicker
import androidx.compose.material3.rememberDatePickerState
import androidx.compose.material3.rememberModalBottomSheetState
import androidx.compose.material3.rememberTimePickerState
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import com.example.ui.components.CosmicObservatoryHeroCard
import com.example.ui.components.PurusharthaBalanceCard
import com.example.ui.components.TodaysPersonalTransitBriefCard
import com.example.ui.components.navagrahaAccentColor
import com.example.ui.viewmodel.PartnerSynastryUiState
import androidx.compose.runtime.saveable.rememberSaveable
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.input.KeyboardType
import androidx.compose.ui.unit.dp
import com.example.R
import com.example.data.local.BirthChartProfileEntity
import com.example.data.local.BphsShlokaEntity
import com.example.data.local.BrihatSamhitaShlokaEntity
import com.example.data.local.JatakaParijataShlokaEntity
import com.example.data.local.PhaladeepikaShlokaEntity
import com.example.data.local.SaravaliShlokaEntity
import com.example.data.local.SarvarthaChintamaniShlokaEntity
import com.example.data.local.SavedHoroscopeEntity
import com.example.data.local.UttaraKalamritaShlokaEntity
import com.example.data.local.JatakaTattvaShlokaEntity
import com.example.data.local.HoraSaraShlokaEntity
import com.example.data.local.CanonicalShastraVerseEntity
import com.example.data.model.BphsCanonicalCorpus
import com.example.data.model.BrihatSamhitaCanonicalCorpus
import com.example.data.model.CanonicalGranthaSpec
import com.example.data.model.DecaGranthasCanonicalCorpus
import com.example.data.model.HoraSaraCanonicalCorpus
import com.example.data.model.JatakaParijataCanonicalCorpus
import com.example.data.model.JatakaTattvaCanonicalCorpus
import com.example.data.model.PhaladeepikaCanonicalCorpus
import com.example.data.model.SaravaliCanonicalCorpus
import com.example.data.model.SarvarthaChintamaniCanonicalCorpus
import com.example.data.model.UttaraKalamritaCanonicalCorpus
import com.example.data.model.CityPreset
import com.example.data.model.DEFAULT_CITY_PRESETS
import com.example.data.model.GrahaPosition
import com.example.data.model.LocalTerminologyMode
import com.example.data.model.PanchangaSummary
import com.example.data.model.ParsedHoroscope
import com.example.data.model.PlanetProfessionalMetrics
import com.example.data.model.RasiInfo
import com.example.data.model.ShastraChartMatchEvaluator
import com.example.data.model.TerminologyMode
import com.example.data.model.VedicShastraEngine
import com.example.data.model.displayTitle
import com.example.data.model.englishHouseDomain
import com.example.data.model.sanskritBhavaName
import com.example.data.repository.CloudHoroscopeRecord
import com.example.ui.components.ALL_SPECIALIST_TOOLS
import com.example.ui.components.AshtakootaKundliMatchingCard
import com.example.ui.components.AvakahadaAndGhatakaCard
import com.example.ui.components.BhriguNandiNadiCard
import com.example.ui.components.BirthTimeRectificationCard
import com.example.ui.components.BphsGranthaExplorerCard
import com.example.ui.components.BrihatSamhitaExplorerCard
import com.example.ui.components.CanonicalShastraExplorerCard
import com.example.ui.components.HoraSaraExplorerCard
import com.example.ui.components.JatakaParijataExplorerCard
import com.example.ui.components.JatakaTattvaExplorerCard
import com.example.ui.components.PhaladeepikaExplorerCard
import com.example.ui.components.SaravaliExplorerCard
import com.example.ui.components.SarvarthaChintamaniExplorerCard
import com.example.ui.components.UttaraKalamritaExplorerCard
import com.example.ui.components.ClassicalYogasAndDoshasCard
import com.example.ui.components.ConditionalAndKalachakraDashaCard
import com.example.ui.components.GlassPlanetTableSection
import com.example.ui.components.GlobalCommandCenterNavigatorCard
import com.example.ui.components.GlobalReportExportCard
import com.example.ui.components.GlobalWesternHellenisticTajikaCard
import com.example.ui.components.HarmonicMidpointsAndFixedStarsCard
import com.example.ui.components.HorizontalDashaTimelineCard
import com.example.ui.components.JaiminiCharaDashaAndArgalaCard
import com.example.ui.components.JaiminiKarakasAndSpecialLagnasCard
import com.example.ui.components.KpCuspalAndSignificatorCard
import com.example.ui.components.KpHoraryPrashnaCard
import com.example.ui.components.KundaliChartView
import com.example.ui.components.KundaliSectionCategory
import com.example.ui.components.LayerOneMultiSystemSynthesisCard
import com.example.ui.components.LiveGocharaAndSadeSatiCard
import com.example.ui.components.MultiAyanamsaComparatorCard
import com.example.ui.components.PanchapakshiAndKotaChakraCard
import com.example.ui.components.PersonalizedMuhurtaFinderCard
import com.example.ui.components.PillarSectionGroupBanner
import com.example.ui.components.SarvatobhadraAndKakshyaCard
import com.example.ui.components.ShadbalaAndAshtakavargaCard
import com.example.ui.components.SpecialistModuleCollapsibleWrapper
import com.example.ui.components.SudarshanaAndSphutaDrishtiCard
import com.example.ui.components.TemporalPredictiveHorizonsCard
import com.example.ui.components.VarshaphalAndDailyMuhurtaCard
import com.example.ui.components.VedicPredictionsSectionCard
import com.example.ui.components.VedicRemediesSectionCard
import com.example.ui.components.WorkspaceStageHeaderBanner
import com.example.ui.theme.JetBrainsMonoFontFamily
import com.example.ui.viewmodel.AiReadingUiState
import com.example.ui.viewmodel.FormInputState
import com.example.ui.viewmodel.HoroscopeUiState
import com.example.ui.viewmodel.KundaliChartStyle
import com.example.ui.viewmodel.VargaDivision
import java.time.Instant
import java.time.LocalDate
import java.time.ZoneOffset
import java.time.format.DateTimeFormatter

@OptIn(ExperimentalMaterial3Api::class, ExperimentalLayoutApi::class)
@Composable
fun KundaliScreen(
    formState: FormInputState,
    uiState: HoroscopeUiState,
    chartStyle: KundaliChartStyle,
    selectedDivision: VargaDivision,
    selectedRasiNumber: Int?,
    onDateChange: (String) -> Unit,
    onTimeChange: (String) -> Unit,
    onPlaceChange: (String) -> Unit,
    onLatitudeChange: (String) -> Unit,
    onLongitudeChange: (String) -> Unit,
    onTimezoneChange: (String) -> Unit,
    onSelectCityPreset: (CityPreset) -> Unit,
    onResetBengaluru: () -> Unit,
    onCalculate: () -> Unit,
    onSaveChart: () -> Unit,
    onChartStyleChange: (KundaliChartStyle) -> Unit,
    onDivisionChange: (VargaDivision) -> Unit,
    onSelectRasi: (Int) -> Unit,
    onOpenAllCharts: () -> Unit = {},
    onNameChange: (String) -> Unit = {},
    birthProfiles: List<BirthChartProfileEntity> = emptyList(),
    activeProfileId: Long? = null,
    onLoadBirthProfile: (BirthChartProfileEntity) -> Unit = {},
    onSaveOrUpdateBirthProfile: (
        id: Long,
        name: String,
        relationshipTag: String,
        date: String,
        time: String,
        place: String,
        latitude: String,
        longitude: String,
        timezone: String,
        notes: String,
        isDefaultProfile: Boolean,
        isFavorite: Boolean
    ) -> Unit = { _, _, _, _, _, _, _, _, _, _, _, _ -> },
    savedHoroscopes: List<SavedHoroscopeEntity> = emptyList(),
    cloudCharts: List<CloudHoroscopeRecord> = emptyList(),
    aiSummary: String? = null,
    onSetTerminologyMode: (TerminologyMode) -> Unit = {},
    streamConsultationState: AiReadingUiState<String> = AiReadingUiState.Idle,
    onAskGoogleAi: ((String) -> Unit)? = null,
    onOpenAiScreen: (() -> Unit)? = null,
    onOpenLifeInsights: (() -> Unit)? = null,
    onOpenTimeMachine: () -> Unit = {},
    onOpenReports: () -> Unit = {},
    partnerSynastryState: PartnerSynastryUiState = PartnerSynastryUiState.Idle,
    onCalculatePartnerApi: ((name: String, date: String, time: String, place: String) -> Unit)? = null,
    requestedOpenBirthForm: Boolean = false,
    requestedFocusedToolId: String? = null,
    onConsumeNavigationRequests: () -> Unit = {},
    bphsVerses: List<BphsShlokaEntity> = BphsCanonicalCorpus.getSeedVerses(),
    onToggleBphsBookmark: (Long, Boolean) -> Unit = { _, _ -> },
    brihatSamhitaVerses: List<BrihatSamhitaShlokaEntity> = BrihatSamhitaCanonicalCorpus.getSeedVerses(),
    onToggleBrihatSamhitaBookmark: (Long, Boolean) -> Unit = { _, _ -> },
    phaladeepikaVerses: List<PhaladeepikaShlokaEntity> = PhaladeepikaCanonicalCorpus.getSeedVerses(),
    onTogglePhaladeepikaBookmark: (Long, Boolean) -> Unit = { _, _ -> },
    saravaliVerses: List<SaravaliShlokaEntity> = SaravaliCanonicalCorpus.getSeedVerses(),
    onToggleSaravaliBookmark: (Long, Boolean) -> Unit = { _, _ -> },
    jatakaParijataVerses: List<JatakaParijataShlokaEntity> = JatakaParijataCanonicalCorpus.getSeedVerses(),
    onToggleJatakaParijataBookmark: (Long, Boolean) -> Unit = { _, _ -> },
    sarvarthaChintamaniVerses: List<SarvarthaChintamaniShlokaEntity> = SarvarthaChintamaniCanonicalCorpus.getSeedVerses(),
    onToggleSarvarthaChintamaniBookmark: (Long, Boolean) -> Unit = { _, _ -> },
    uttaraKalamritaVerses: List<UttaraKalamritaShlokaEntity> = UttaraKalamritaCanonicalCorpus.getSeedVerses(),
    onToggleUttaraKalamritaBookmark: (Long, Boolean) -> Unit = { _, _ -> },
    jatakaTattvaVerses: List<JatakaTattvaShlokaEntity> = JatakaTattvaCanonicalCorpus.getSeedVerses(),
    onToggleJatakaTattvaBookmark: (Long, Boolean) -> Unit = { _, _ -> },
    horaSaraVerses: List<HoraSaraShlokaEntity> = HoraSaraCanonicalCorpus.getSeedVerses(),
    onToggleHoraSaraBookmark: (Long, Boolean) -> Unit = { _, _ -> },
    decaShastraVerses: List<CanonicalShastraVerseEntity> = DecaGranthasCanonicalCorpus.getSeedVerses(),
    onToggleDecaShastraBookmark: (Long, Boolean) -> Unit = { _, _ -> },
    modifier: Modifier = Modifier
) {
    val terminologyMode = LocalTerminologyMode.current
    var selectedCategory by rememberSaveable { mutableStateOf(KundaliSectionCategory.ESSENTIAL_OVERVIEW) }
    var toolSearchQuery by rememberSaveable { mutableStateOf("") }
    var focusedToolId by rememberSaveable { mutableStateOf<String?>(null) }
    var isCompactAccordionMode by rememberSaveable { mutableStateOf(true) }
    var activeAiModalModuleTitle by rememberSaveable { mutableStateOf<String?>(null) }
    var activeAiModalPrompt by rememberSaveable { mutableStateOf("") }
    var isFormExpanded by rememberSaveable { mutableStateOf(uiState is HoroscopeUiState.AwaitingBirthInput) }
    var showDatePicker by rememberSaveable { mutableStateOf(false) }
    var showTimePicker by rememberSaveable { mutableStateOf(false) }
    var showSaveOfflineProfileDialog by rememberSaveable { mutableStateOf(false) }
    var citySearchQuery by rememberSaveable { mutableStateOf("") }
    var showDualSplitVarga by rememberSaveable { mutableStateOf(false) }
    var showRasiInspectorSheet by rememberSaveable { mutableStateOf(false) }

    LaunchedEffect(uiState) {
        when (uiState) {
            is HoroscopeUiState.AwaitingBirthInput -> isFormExpanded = true
            is HoroscopeUiState.Success -> isFormExpanded = false
            else -> Unit
        }
    }

    LaunchedEffect(requestedOpenBirthForm, requestedFocusedToolId) {
        if (requestedOpenBirthForm) {
            isFormExpanded = true
            onConsumeNavigationRequests()
        } else if (requestedFocusedToolId != null) {
            isFormExpanded = false
            focusedToolId = requestedFocusedToolId
            onConsumeNavigationRequests()
        }
    }

    if (showRasiInspectorSheet && uiState is HoroscopeUiState.Success) {
        val parsedSuccess = uiState.data
        val matchedChartForSheet = parsedSuccess.divisionalCharts.firstOrNull {
            it.code.equals(selectedDivision.code, ignoreCase = true)
        }
        val sheetHouseMap = when (selectedDivision) {
            VargaDivision.D1_RASI -> parsedSuccess.rasiHouseMap
            VargaDivision.D9_NAVAMSA -> matchedChartForSheet?.houseMap ?: parsedSuccess.navamsaHouseMap
            else -> matchedChartForSheet?.houseMap ?: parsedSuccess.rasiHouseMap
        }
        val sheetLagna = when (selectedDivision) {
            VargaDivision.D1_RASI -> parsedSuccess.lagnaRasi
            VargaDivision.D9_NAVAMSA -> matchedChartForSheet?.lagnaRasi ?: parsedSuccess.navamsaLagnaRasi
            else -> matchedChartForSheet?.lagnaRasi ?: parsedSuccess.lagnaRasi
        }
        val sheetRasiNum = selectedRasiNumber ?: sheetLagna.number
        val sheetRasi = RasiInfo.fromNumber(sheetRasiNum)
        val sheetHouseNum = ((sheetRasiNum - sheetLagna.number).mod(12)) + 1
        val sheetOccupants = sheetHouseMap[sheetRasiNum].orEmpty()
        val sheetMetrics = remember(parsedSuccess) {
            VedicShastraEngine.analyzeHoroscope(parsedSuccess).planetMetrics
        }
        val bottomSheetState = rememberModalBottomSheetState(skipPartiallyExpanded = true)
        ModalBottomSheet(
            onDismissRequest = { showRasiInspectorSheet = false },
            sheetState = bottomSheetState,
            containerColor = MaterialTheme.colorScheme.surface
        ) {
            Column(
                modifier = Modifier
                    .fillMaxWidth()
                    .verticalScroll(rememberScrollState())
                    .padding(horizontal = 16.dp, vertical = 8.dp)
                    .padding(bottom = 24.dp),
                verticalArrangement = Arrangement.spacedBy(10.dp)
            ) {
                Text(
                    text = "Tap-to-Inspect House & Planet Telemetry (${selectedDivision.code})",
                    style = MaterialTheme.typography.labelMedium,
                    fontWeight = FontWeight.Bold,
                    color = MaterialTheme.colorScheme.primary
                )
                SelectedRasiInspectorCard(
                    rasi = sheetRasi,
                    houseNumber = sheetHouseNum,
                    occupants = sheetOccupants,
                    division = selectedDivision,
                    planetMetrics = sheetMetrics,
                    modifier = Modifier.fillMaxWidth()
                )
            }
        }
    }

    if (activeAiModalModuleTitle != null) {
        AlertDialog(
            onDismissRequest = { activeAiModalModuleTitle = null },
            title = {
                Row(
                    verticalAlignment = Alignment.CenterVertically,
                    horizontalArrangement = Arrangement.spacedBy(8.dp)
                ) {
                    Icon(
                        imageVector = Icons.Default.AutoAwesome,
                        contentDescription = null,
                        tint = MaterialTheme.colorScheme.primary
                    )
                    Column {
                        Text(
                            text = "Google AI (Gemini 3.8 Flash)",
                            style = MaterialTheme.typography.titleMedium,
                            fontWeight = FontWeight.Bold,
                            color = MaterialTheme.colorScheme.primary
                        )
                        Text(
                            text = activeAiModalModuleTitle.orEmpty(),
                            style = MaterialTheme.typography.labelSmall,
                            color = MaterialTheme.colorScheme.onSurfaceVariant
                        )
                    }
                }
            },
            text = {
                Column(
                    verticalArrangement = Arrangement.spacedBy(10.dp),
                    modifier = Modifier.fillMaxWidth()
                ) {
                    Surface(
                        color = MaterialTheme.colorScheme.surface,
                        shape = RoundedCornerShape(10.dp),
                        modifier = Modifier.fillMaxWidth()
                    ) {
                        Text(
                            text = "Query: $activeAiModalPrompt",
                            style = MaterialTheme.typography.labelSmall,
                            color = MaterialTheme.colorScheme.secondary,
                            modifier = Modifier.padding(8.dp)
                        )
                    }
                    when (streamConsultationState) {
                        is AiReadingUiState.Idle, is AiReadingUiState.Loading -> {
                            Row(
                                verticalAlignment = Alignment.CenterVertically,
                                horizontalArrangement = Arrangement.spacedBy(12.dp),
                                modifier = Modifier.padding(vertical = 12.dp)
                            ) {
                                CircularProgressIndicator(
                                    modifier = Modifier.size(24.dp),
                                    color = MaterialTheme.colorScheme.primary
                                )
                                Text(
                                    text = "Synthesizing specialist telemetry with Gemini 3.8 Flash…",
                                    style = MaterialTheme.typography.bodySmall
                                )
                            }
                        }
                        is AiReadingUiState.Streaming -> {
                            Text(
                                text = streamConsultationState.partialText,
                                style = MaterialTheme.typography.bodySmall,
                                color = MaterialTheme.colorScheme.onSurface
                            )
                        }
                        is AiReadingUiState.Success -> {
                            Text(
                                text = streamConsultationState.data,
                                style = MaterialTheme.typography.bodySmall,
                                color = MaterialTheme.colorScheme.onSurface
                            )
                        }
                        is AiReadingUiState.Error -> {
                            Text(
                                text = streamConsultationState.message,
                                style = MaterialTheme.typography.bodySmall,
                                color = MaterialTheme.colorScheme.error
                            )
                        }
                    }
                }
            },
            confirmButton = {
                if (onOpenAiScreen != null) {
                    TextButton(
                        onClick = {
                            activeAiModalModuleTitle = null
                            onOpenAiScreen()
                        }
                    ) {
                        Text("Open AI Language")
                    }
                }
            },
            dismissButton = {
                TextButton(onClick = { activeAiModalModuleTitle = null }) {
                    Text("Close")
                }
            }
        )
    }

    if (showSaveOfflineProfileDialog) {
        val currentActiveProfile = birthProfiles.firstOrNull { it.id == activeProfileId }
        OfflineBirthProfileEditorDialog(
            initialProfile = currentActiveProfile?.takeIf {
                it.name.equals(formState.name.trim(), ignoreCase = true)
            },
            initialName = formState.name,
            initialDate = formState.date,
            initialTime = formState.time,
            initialPlace = formState.place,
            initialLatitude = formState.latitude,
            initialLongitude = formState.longitude,
            initialTimezone = formState.timezone,
            onDismiss = { showSaveOfflineProfileDialog = false },
            onConfirmSave = { id, name, rel, date, time, place, lat, lon, tz, notes, isDefault, isFav ->
                onSaveOrUpdateBirthProfile(
                    id,
                    name,
                    rel,
                    date,
                    time,
                    place,
                    lat,
                    lon,
                    tz,
                    notes,
                    isDefault,
                    isFav
                )
                showSaveOfflineProfileDialog = false
            }
        )
    }

    if (showDatePicker) {
        val initialMillis = remember(formState.date) {
            runCatching {
                LocalDate.parse(formState.date, DateTimeFormatter.ISO_LOCAL_DATE)
                    .atStartOfDay(ZoneOffset.UTC)
                    .toInstant()
                    .toEpochMilli()
            }.getOrDefault(631152000000L) // 1990-01-01
        }
        val datePickerState = rememberDatePickerState(initialSelectedDateMillis = initialMillis)
        DatePickerDialog(
            onDismissRequest = { showDatePicker = false },
            confirmButton = {
                TextButton(
                    onClick = {
                        datePickerState.selectedDateMillis?.let { millis ->
                            val picked = Instant.ofEpochMilli(millis)
                                .atZone(ZoneOffset.UTC)
                                .toLocalDate()
                                .format(DateTimeFormatter.ISO_LOCAL_DATE)
                            onDateChange(picked)
                        }
                        showDatePicker = false
                    }
                ) {
                    Text("Apply Date")
                }
            },
            dismissButton = {
                TextButton(onClick = { showDatePicker = false }) {
                    Text("Cancel")
                }
            }
        ) {
            DatePicker(state = datePickerState)
        }
    }

    if (showTimePicker) {
        val parts = formState.time.split(":")
        val initHour = parts.getOrNull(0)?.toIntOrNull()?.coerceIn(0, 23) ?: 6
        val initMin = parts.getOrNull(1)?.toIntOrNull()?.coerceIn(0, 59) ?: 30
        val timePickerState = rememberTimePickerState(
            initialHour = initHour,
            initialMinute = initMin,
            is24Hour = true
        )
        AlertDialog(
            onDismissRequest = { showTimePicker = false },
            title = { Text("Select Birth Time (24h)") },
            text = {
                Box(modifier = Modifier.fillMaxWidth(), contentAlignment = Alignment.Center) {
                    TimePicker(state = timePickerState)
                }
            },
            confirmButton = {
                TextButton(
                    onClick = {
                        val sec = parts.getOrNull(2)?.toIntOrNull()?.coerceIn(0, 59) ?: 0
                        val formatted = "%02d:%02d:%02d".format(
                            timePickerState.hour,
                            timePickerState.minute,
                            sec
                        )
                        onTimeChange(formatted)
                        showTimePicker = false
                    }
                ) {
                    Text("Apply Time")
                }
            },
            dismissButton = {
                TextButton(onClick = { showTimePicker = false }) {
                    Text("Cancel")
                }
            }
        )
    }

    val successDataForGranthas = (uiState as? HoroscopeUiState.Success)?.data
    val hasMatchedBphs = remember(bphsVerses, successDataForGranthas) {
        successDataForGranthas != null && bphsVerses.any {
            ShastraChartMatchEvaluator.evaluate(it.chartRuleKey, it.verseReference, it.titleEnglish, successDataForGranthas).isMatched
        }
    }
    val hasMatchedBrihatSamhita = remember(brihatSamhitaVerses, successDataForGranthas) {
        successDataForGranthas != null && brihatSamhitaVerses.any {
            ShastraChartMatchEvaluator.evaluate(it.chartRuleKey, it.verseReference, it.titleEnglish, successDataForGranthas).isMatched
        }
    }
    val hasMatchedPhaladeepika = remember(phaladeepikaVerses, successDataForGranthas) {
        successDataForGranthas != null && phaladeepikaVerses.any {
            ShastraChartMatchEvaluator.evaluate(it.chartRuleKey, it.verseReference, it.titleEnglish, successDataForGranthas).isMatched
        }
    }
    val hasMatchedSaravali = remember(saravaliVerses, successDataForGranthas) {
        successDataForGranthas != null && saravaliVerses.any {
            ShastraChartMatchEvaluator.evaluate(it.chartRuleKey, it.verseReference, it.titleEnglish, successDataForGranthas).isMatched
        }
    }
    val hasMatchedJatakaParijata = remember(jatakaParijataVerses, successDataForGranthas) {
        successDataForGranthas != null && jatakaParijataVerses.any {
            ShastraChartMatchEvaluator.evaluate(it.chartRuleKey, it.verseReference, it.titleEnglish, successDataForGranthas).isMatched
        }
    }
    val hasMatchedSarvartha = remember(sarvarthaChintamaniVerses, successDataForGranthas) {
        successDataForGranthas != null && sarvarthaChintamaniVerses.any {
            ShastraChartMatchEvaluator.evaluate(it.chartRuleKey, it.verseReference, it.titleEnglish, successDataForGranthas).isMatched
        }
    }
    val hasMatchedUttaraKalamrita = remember(uttaraKalamritaVerses, successDataForGranthas) {
        successDataForGranthas != null && uttaraKalamritaVerses.any {
            ShastraChartMatchEvaluator.evaluate(it.chartRuleKey, it.verseReference, it.titleEnglish, successDataForGranthas).isMatched
        }
    }
    val hasMatchedJatakaTattva = remember(jatakaTattvaVerses, successDataForGranthas) {
        successDataForGranthas != null && jatakaTattvaVerses.any {
            ShastraChartMatchEvaluator.evaluate(it.chartRuleKey, it.verseReference, it.titleEnglish, successDataForGranthas).isMatched
        }
    }
    val hasMatchedHoraSara = remember(horaSaraVerses, successDataForGranthas) {
        successDataForGranthas != null && horaSaraVerses.any {
            ShastraChartMatchEvaluator.evaluate(it.chartRuleKey, it.verseReference, it.titleEnglish, successDataForGranthas).isMatched
        }
    }
    val matchedDecaGranthaCodes = remember(decaShastraVerses, successDataForGranthas) {
        if (successDataForGranthas == null) emptySet()
        else decaShastraVerses
            .filter { v ->
                ShastraChartMatchEvaluator.evaluate(
                    chartRuleKey = v.chartRuleKey,
                    verseRef = v.verseReference,
                    titleEnglish = v.titleEnglish,
                    parsed = successDataForGranthas
                ).isMatched
            }
            .map { it.granthaCode }
            .toSet()
    }

    LazyColumn(
        modifier = modifier.fillMaxSize(),
        contentPadding = PaddingValues(horizontal = 16.dp, vertical = 14.dp),
        verticalArrangement = Arrangement.spacedBy(16.dp),
        horizontalAlignment = Alignment.CenterHorizontally
    ) {
        // 0. Luminous Royal Vedic Observatory Hero Banner
        item(key = "observatory_hero_banner") {
            val successData = (uiState as? HoroscopeUiState.Success)?.data
            val activeDashaLord = successData?.dashas?.firstOrNull { it.isCurrent }?.lord ?: "Calculating"
            CosmicObservatoryHeroCard(
                drawableRes = R.drawable.img_celestial_hero,
                badgeText = "ROYAL VEDIC OBSERVATORY • 64 ENGINES • 35 GRANTHAS",
                title = successData?.let {
                    "${formState.name.ifBlank { "Janma Kundali" }} • ${it.lagnaRasi.sanskritName} Lagna"
                } ?: "Vedic & Global Astrology Observatory",
                subtitle = if (successData != null) {
                    "${successData.request.place} • ${successData.request.date} ${successData.request.time} IST"
                } else {
                    "Sidereal D-1..D-60 Vargas, Shadbala, KP Sub-Lords, Jaimini & 35 Classical Texts"
                },
                metricPills = if (successData != null) {
                    listOf(
                        "Lagna" to successData.lagnaRasi.sanskritName,
                        "Chandra Rasi" to successData.panchanga.rasiOfMoon,
                        "Nakshatra" to successData.panchanga.nakshatra,
                        "Active Dasha" to "$activeDashaLord MD"
                    )
                } else {
                    listOf(
                        "Charts" to "D-1 to D-60",
                        "Modules" to "#01 – #64",
                        "Granthas" to "35 Shastras",
                        "Precision" to "Swiss Ephemeris"
                    )
                },
                actionLabel = if (isFormExpanded) "Hide Form" else "Edit Birth Data",
                onActionClick = { isFormExpanded = !isFormExpanded },
                modifier = Modifier
                    .fillMaxWidth()
                    .widthIn(max = 680.dp)
            )
        }

        // 1. Birth Data & API Request Builder Card
        item(key = "stage_01_header") {
            WorkspaceStageHeaderBanner(
                stageBadge = "STAGE 01",
                title = "Birth Data, Coordinates & Offline Profiles",
                subtitle = "Select a saved birth profile or expand to enter Date, Time, City & Timezone",
                modifier = Modifier
                    .fillMaxWidth()
                    .widthIn(max = 680.dp)
            )
        }
        item {
            Card(
                modifier = Modifier
                    .fillMaxWidth()
                    .widthIn(max = 680.dp)
                    .border(
                        1.dp,
                        MaterialTheme.colorScheme.outline.copy(alpha = 0.6f),
                        RoundedCornerShape(20.dp)
                    ),
                shape = RoundedCornerShape(20.dp),
                colors = CardDefaults.cardColors(
                    containerColor = MaterialTheme.colorScheme.surfaceVariant.copy(alpha = 0.85f)
                )
            ) {
                Column(modifier = Modifier.padding(16.dp)) {
                    Row(
                        modifier = Modifier
                            .fillMaxWidth()
                            .clickable { isFormExpanded = !isFormExpanded },
                        verticalAlignment = Alignment.CenterVertically,
                        horizontalArrangement = Arrangement.SpaceBetween
                    ) {
                        Row(verticalAlignment = Alignment.CenterVertically) {
                            Icon(
                                imageVector = Icons.Default.LocationOn,
                                contentDescription = "Birth Location",
                                tint = MaterialTheme.colorScheme.primary
                            )
                            Spacer(modifier = Modifier.width(10.dp))
                            Column {
                                Text(
                                    text = "Birth Chart Calculator Engine",
                                    style = MaterialTheme.typography.titleLarge,
                                    color = MaterialTheme.colorScheme.primary
                                )
                                Text(
                                    text = if (formState.date.isBlank() || formState.time.isBlank()) {
                                        "Enter your birth name, date, time & city below to compute your matched chart"
                                    } else {
                                        "${formState.name.ifBlank { "My Birth Chart" }} • ${formState.place} • ${formState.date} ${formState.time}"
                                    },
                                    style = MaterialTheme.typography.labelMedium,
                                    color = MaterialTheme.colorScheme.onSurfaceVariant
                                )
                            }
                        }
                        IconButton(
                            onClick = { isFormExpanded = !isFormExpanded },
                            modifier = Modifier.testTag("toggle_birth_form_button")
                        ) {
                            Icon(
                                imageVector = if (isFormExpanded) Icons.Default.ExpandLess else Icons.Default.ExpandMore,
                                contentDescription = if (isFormExpanded) "Collapse form" else "Expand form"
                            )
                        }
                    }

                    // Offline Saved Profiles Quick-Select Strip (always visible in Birth Details header)
                    if (birthProfiles.isNotEmpty()) {
                        Column(
                            modifier = Modifier
                                .fillMaxWidth()
                                .padding(top = 10.dp),
                            verticalArrangement = Arrangement.spacedBy(6.dp)
                        ) {
                            Row(
                                modifier = Modifier.fillMaxWidth(),
                                horizontalArrangement = Arrangement.SpaceBetween,
                                verticalAlignment = Alignment.CenterVertically
                            ) {
                                Text(
                                    text = "Offline Saved Profiles (Room DB • Tap for Zero Re-Entry)",
                                    style = MaterialTheme.typography.labelMedium,
                                    fontWeight = FontWeight.SemiBold,
                                    color = MaterialTheme.colorScheme.primary
                                )
                                Text(
                                    text = "${birthProfiles.size} stored",
                                    style = MaterialTheme.typography.labelSmall,
                                    color = MaterialTheme.colorScheme.onSurfaceVariant
                                )
                            }
                            LazyRow(
                                horizontalArrangement = Arrangement.spacedBy(8.dp),
                                modifier = Modifier
                                    .fillMaxWidth()
                                    .testTag("offline_profiles_quick_row")
                            ) {
                                items(birthProfiles, key = { "quick_profile_${it.id}" }) { profile ->
                                    val isSelected = activeProfileId == profile.id ||
                                        (formState.name.equals(profile.name, ignoreCase = true) &&
                                            formState.date == profile.date &&
                                            formState.time == profile.time)
                                    val starPrefix = if (profile.isFavorite) "★ " else ""
                                    val defaultSuffix = if (profile.isDefaultProfile) " • Default" else ""
                                    FilterChip(
                                        selected = isSelected,
                                        onClick = { onLoadBirthProfile(profile) },
                                        label = {
                                            Text(
                                                text = "$starPrefix${profile.name} (${profile.relationshipTag} • ${profile.place}$defaultSuffix)",
                                                maxLines = 1,
                                                overflow = TextOverflow.Ellipsis
                                            )
                                        },
                                        colors = FilterChipDefaults.filterChipColors(
                                            selectedContainerColor = MaterialTheme.colorScheme.primary,
                                            selectedLabelColor = MaterialTheme.colorScheme.onPrimary
                                        ),
                                        modifier = Modifier.testTag("quick_profile_chip_${profile.id}")
                                    )
                                }
                            }
                        }
                    }

                    AnimatedVisibility(visible = isFormExpanded) {
                        Column(
                            modifier = Modifier.padding(top = 12.dp),
                            verticalArrangement = Arrangement.spacedBy(12.dp)
                        ) {
                            // City Presets & Global Search Row
                            Row(
                                modifier = Modifier.fillMaxWidth(),
                                horizontalArrangement = Arrangement.SpaceBetween,
                                verticalAlignment = Alignment.CenterVertically
                            ) {
                                Text(
                                    text = "Global City Presets (${DEFAULT_CITY_PRESETS.size} Metropolises)",
                                    style = MaterialTheme.typography.labelLarge,
                                    color = MaterialTheme.colorScheme.onSurfaceVariant
                                )
                            }
                            OutlinedTextField(
                                value = citySearchQuery,
                                onValueChange = { citySearchQuery = it },
                                label = { Text("Search Global City or Country (e.g. London, Tokyo, Ujjain)…") },
                                singleLine = true,
                                modifier = Modifier
                                    .fillMaxWidth()
                                    .testTag("city_search_input")
                            )
                            val filteredPresets = remember(citySearchQuery) {
                                if (citySearchQuery.isBlank()) {
                                    DEFAULT_CITY_PRESETS
                                } else {
                                    val q = citySearchQuery.trim().lowercase()
                                    DEFAULT_CITY_PRESETS.filter {
                                        it.name.lowercase().contains(q) || it.country.lowercase().contains(q)
                                    }
                                }
                            }
                            LazyRow(
                                horizontalArrangement = Arrangement.spacedBy(8.dp),
                                modifier = Modifier.testTag("city_presets_row")
                            ) {
                                items(filteredPresets) { preset ->
                                    val isSelected = formState.place.equals(preset.name, ignoreCase = true)
                                    FilterChip(
                                        selected = isSelected,
                                        onClick = { onSelectCityPreset(preset) },
                                        label = { Text("${preset.name} (${preset.country})") },
                                        colors = FilterChipDefaults.filterChipColors(
                                            selectedContainerColor = MaterialTheme.colorScheme.primaryContainer,
                                            selectedLabelColor = MaterialTheme.colorScheme.onPrimaryContainer
                                        )
                                    )
                                }
                            }

                            // Name Field
                            OutlinedTextField(
                                value = formState.name,
                                onValueChange = onNameChange,
                                label = { Text("Full Name") },
                                singleLine = true,
                                leadingIcon = {
                                    Icon(
                                        imageVector = Icons.Default.Person,
                                        contentDescription = "Name",
                                        tint = MaterialTheme.colorScheme.primary
                                    )
                                },
                                modifier = Modifier
                                    .fillMaxWidth()
                                    .testTag("input_name")
                            )

                            // Date & Time Row
                            Row(
                                modifier = Modifier.fillMaxWidth(),
                                horizontalArrangement = Arrangement.spacedBy(10.dp)
                            ) {
                                OutlinedTextField(
                                    value = formState.date,
                                    onValueChange = onDateChange,
                                    label = { Text("Date (YYYY-MM-DD)") },
                                    singleLine = true,
                                    trailingIcon = {
                                        IconButton(onClick = { showDatePicker = true }) {
                                            Icon(
                                                imageVector = Icons.Default.CalendarMonth,
                                                contentDescription = "Pick Date",
                                                tint = MaterialTheme.colorScheme.primary
                                            )
                                        }
                                    },
                                    modifier = Modifier
                                        .weight(1f)
                                        .testTag("input_date")
                                )

                                OutlinedTextField(
                                    value = formState.time,
                                    onValueChange = onTimeChange,
                                    label = { Text("Time (HH:MM:SS)") },
                                    singleLine = true,
                                    trailingIcon = {
                                        IconButton(onClick = { showTimePicker = true }) {
                                            Icon(
                                                imageVector = Icons.Default.AccessTime,
                                                contentDescription = "Pick Time",
                                                tint = MaterialTheme.colorScheme.primary
                                            )
                                        }
                                    },
                                    modifier = Modifier
                                        .weight(1f)
                                        .testTag("input_time")
                                )
                            }

                            // Place & Timezone Row
                            Row(
                                modifier = Modifier.fillMaxWidth(),
                                horizontalArrangement = Arrangement.spacedBy(10.dp)
                            ) {
                                OutlinedTextField(
                                    value = formState.place,
                                    onValueChange = onPlaceChange,
                                    label = { Text("Place") },
                                    singleLine = true,
                                    modifier = Modifier
                                        .weight(1.2f)
                                        .testTag("input_place")
                                )

                                OutlinedTextField(
                                    value = formState.timezone,
                                    onValueChange = onTimezoneChange,
                                    label = { Text("Timezone (UTC)") },
                                    singleLine = true,
                                    keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Decimal),
                                    modifier = Modifier
                                        .weight(0.8f)
                                        .testTag("input_timezone")
                                )
                            }

                            // Latitude & Longitude Row
                            Row(
                                modifier = Modifier.fillMaxWidth(),
                                horizontalArrangement = Arrangement.spacedBy(10.dp)
                            ) {
                                OutlinedTextField(
                                    value = formState.latitude,
                                    onValueChange = onLatitudeChange,
                                    label = { Text("Latitude") },
                                    singleLine = true,
                                    keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Decimal),
                                    modifier = Modifier
                                        .weight(1f)
                                        .testTag("input_latitude")
                                )

                                OutlinedTextField(
                                    value = formState.longitude,
                                    onValueChange = onLongitudeChange,
                                    label = { Text("Longitude") },
                                    singleLine = true,
                                    keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Decimal),
                                    modifier = Modifier
                                        .weight(1f)
                                        .testTag("input_longitude")
                                )
                            }

                            if (formState.validationError != null) {
                                Text(
                                    text = formState.validationError,
                                    style = MaterialTheme.typography.bodySmall,
                                    color = MaterialTheme.colorScheme.error
                                )
                            }

                            // Action Buttons Row
                            Row(
                                modifier = Modifier.fillMaxWidth(),
                                horizontalArrangement = Arrangement.spacedBy(10.dp),
                                verticalAlignment = Alignment.CenterVertically
                            ) {
                                Button(
                                    onClick = onCalculate,
                                    modifier = Modifier
                                        .weight(1f)
                                        .height(50.dp)
                                        .shadow(
                                            elevation = 14.dp,
                                            shape = RoundedCornerShape(14.dp),
                                            ambientColor = MaterialTheme.colorScheme.primary,
                                            spotColor = MaterialTheme.colorScheme.primary
                                        )
                                        .border(
                                            width = 1.dp,
                                            color = MaterialTheme.colorScheme.onPrimary.copy(alpha = 0.35f),
                                            shape = RoundedCornerShape(14.dp)
                                        )
                                        .testTag("calculate_horoscope_button"),
                                    colors = ButtonDefaults.buttonColors(
                                        containerColor = MaterialTheme.colorScheme.primary,
                                        contentColor = MaterialTheme.colorScheme.onPrimary
                                    ),
                                    shape = RoundedCornerShape(14.dp)
                                ) {
                                    Icon(
                                        imageVector = Icons.Default.AutoAwesome,
                                        contentDescription = null,
                                        modifier = Modifier.size(18.dp)
                                    )
                                    Spacer(modifier = Modifier.width(8.dp))
                                    Text(
                                        text = "Generate Kundli",
                                        style = MaterialTheme.typography.labelLarge,
                                        fontWeight = FontWeight.Bold
                                    )
                                }

                                OutlinedButton(
                                    onClick = { showSaveOfflineProfileDialog = true },
                                    modifier = Modifier
                                        .height(50.dp)
                                        .testTag("save_offline_profile_button"),
                                    shape = RoundedCornerShape(14.dp)
                                ) {
                                    Icon(
                                        imageVector = Icons.Default.BookmarkAdd,
                                        contentDescription = null,
                                        modifier = Modifier.size(18.dp)
                                    )
                                    Spacer(modifier = Modifier.width(6.dp))
                                    Text("Save Profile")
                                }

                                OutlinedButton(
                                    onClick = onResetBengaluru,
                                    modifier = Modifier
                                        .height(48.dp)
                                        .testTag("reset_defaults_button"),
                                    shape = RoundedCornerShape(14.dp)
                                ) {
                                    Icon(
                                        imageVector = Icons.Default.RestartAlt,
                                        contentDescription = "Reset to Bengaluru 1990-01-01"
                                    )
                                }
                            }
                        }
                    }
                }
            }
        }

        // 2. Main State Display (AwaitingBirthInput / Loading / Error / Success Kundali)
        when (uiState) {
            is HoroscopeUiState.AwaitingBirthInput -> {
                item(key = "awaiting_birth_input_guide") {
                    Card(
                        modifier = Modifier
                            .fillMaxWidth()
                            .widthIn(max = 680.dp)
                            .border(
                                1.dp,
                                MaterialTheme.colorScheme.primary.copy(alpha = 0.45f),
                                RoundedCornerShape(20.dp)
                            )
                            .testTag("awaiting_birth_input_card"),
                        shape = RoundedCornerShape(20.dp),
                        colors = CardDefaults.cardColors(
                            containerColor = MaterialTheme.colorScheme.surfaceVariant.copy(alpha = 0.92f)
                        )
                    ) {
                        Column(
                            modifier = Modifier
                                .fillMaxWidth()
                                .padding(20.dp),
                            verticalArrangement = Arrangement.spacedBy(8.dp)
                        ) {
                            Text(
                                text = "Step 1: Enter Your Birth Details Above",
                                style = MaterialTheme.typography.titleMedium,
                                fontWeight = FontWeight.Bold,
                                color = MaterialTheme.colorScheme.primary
                            )
                            Text(
                                text = "Fill in your Name, Date, Birth Time, and Birth City (or pick from 46 global presets) above, then tap Generate Kundli.",
                                style = MaterialTheme.typography.bodySmall,
                                color = MaterialTheme.colorScheme.onSurface
                            )
                            Text(
                                text = "Once calculated, the engine automatically evaluates all 64 Astrological Modules and all 35 Shastra Granthas (#30–#64) and shows ONLY the shlokas, yogas, dashas, and remedies that genuinely match your birth chart.",
                                style = MaterialTheme.typography.bodySmall,
                                color = MaterialTheme.colorScheme.onSurfaceVariant
                            )
                        }
                    }
                }
            }

            is HoroscopeUiState.Loading -> {
                item {
                    Card(
                        modifier = Modifier
                            .fillMaxWidth()
                            .widthIn(max = 680.dp),
                        shape = RoundedCornerShape(20.dp),
                        colors = CardDefaults.cardColors(
                            containerColor = MaterialTheme.colorScheme.surfaceVariant
                        )
                    ) {
                        Column(
                            modifier = Modifier
                                .fillMaxWidth()
                                .padding(36.dp),
                            horizontalAlignment = Alignment.CenterHorizontally,
                            verticalArrangement = Arrangement.spacedBy(14.dp)
                        ) {
                            CircularProgressIndicator(
                                color = MaterialTheme.colorScheme.primary,
                                modifier = Modifier.testTag("loading_indicator")
                            )
                            Text(
                                text = "Calculating Vedic Horoscope…",
                                style = MaterialTheme.typography.titleMedium,
                                color = MaterialTheme.colorScheme.onSurface
                            )
                            Text(
                                text = "POST https://jagannatha-hora-359167915530.europe-west1.run.app/horoscope",
                                style = MaterialTheme.typography.labelSmall,
                                color = MaterialTheme.colorScheme.onSurfaceVariant
                            )
                        }
                    }
                }
            }

            is HoroscopeUiState.Error -> {
                item {
                    Card(
                        modifier = Modifier
                            .fillMaxWidth()
                            .widthIn(max = 680.dp)
                            .border(1.dp, MaterialTheme.colorScheme.error, RoundedCornerShape(20.dp)),
                        shape = RoundedCornerShape(20.dp),
                        colors = CardDefaults.cardColors(
                            containerColor = MaterialTheme.colorScheme.surfaceVariant
                        )
                    ) {
                        Column(
                            modifier = Modifier
                                .fillMaxWidth()
                                .padding(20.dp),
                            verticalArrangement = Arrangement.spacedBy(10.dp)
                        ) {
                            Text(
                                text = "Horoscope API Request Failed",
                                style = MaterialTheme.typography.titleMedium,
                                color = MaterialTheme.colorScheme.error
                            )
                            Text(
                                text = uiState.message,
                                style = MaterialTheme.typography.bodyMedium,
                                color = MaterialTheme.colorScheme.onSurface
                            )
                            if (!uiState.errorBody.isNullOrBlank()) {
                                Surface(
                                    color = MaterialTheme.colorScheme.surface,
                                    shape = RoundedCornerShape(10.dp),
                                    modifier = Modifier.fillMaxWidth()
                                ) {
                                    Text(
                                        text = uiState.errorBody,
                                        style = MaterialTheme.typography.labelSmall,
                                        color = MaterialTheme.colorScheme.onSurfaceVariant,
                                        modifier = Modifier.padding(10.dp)
                                    )
                                }
                            }
                            Button(
                                onClick = onCalculate,
                                modifier = Modifier.testTag("retry_button")
                            ) {
                                Icon(Icons.Default.Refresh, contentDescription = null)
                                Spacer(modifier = Modifier.width(8.dp))
                                Text("Retry POST /horoscope")
                            }
                        }
                    }
                }
            }

            is HoroscopeUiState.Success -> {
                val parsed = uiState.data
                val matchedVargaChart = parsed.divisionalCharts.firstOrNull {
                    it.code.equals(selectedDivision.code, ignoreCase = true)
                }
                val activeHouseMap = when (selectedDivision) {
                    VargaDivision.D1_RASI -> parsed.rasiHouseMap
                    VargaDivision.D9_NAVAMSA -> matchedVargaChart?.houseMap ?: parsed.navamsaHouseMap
                    else -> matchedVargaChart?.houseMap ?: parsed.rasiHouseMap
                }
                val activeLagna = when (selectedDivision) {
                    VargaDivision.D1_RASI -> parsed.lagnaRasi
                    VargaDivision.D9_NAVAMSA -> matchedVargaChart?.lagnaRasi ?: parsed.navamsaLagnaRasi
                    else -> matchedVargaChart?.lagnaRasi ?: parsed.lagnaRasi
                }

                // Feature 6: Today's Personal Transit Brief (Daily Harmony Ring, Active Dasha, Hora & Quick Actions)
                item(key = "todays_personal_transit_brief") {
                    TodaysPersonalTransitBriefCard(
                        parsed = parsed,
                        nativeName = formState.name.ifBlank { parsed.request.place },
                        onOpenTimeMachine = onOpenTimeMachine,
                        onOpenReports = onOpenReports,
                        onAskGoogleAi = null,
                        modifier = Modifier
                            .fillMaxWidth()
                            .widthIn(max = 680.dp)
                    )
                }

                // Flagship Life Insights Studio Launch Banner
                if (onOpenLifeInsights != null) {
                    item(key = "open_life_insights_studio_banner") {
                        Surface(
                            color = MaterialTheme.colorScheme.surface,
                            shape = RoundedCornerShape(18.dp),
                            modifier = Modifier
                                .fillMaxWidth()
                                .widthIn(max = 680.dp)
                                .border(
                                    width = 1.3.dp,
                                    brush = Brush.horizontalGradient(
                                        colors = listOf(
                                            Color(0xFFD4AF37),
                                            Color(0xFF38BDF8),
                                            Color(0xFFA78BFA)
                                        )
                                    ),
                                    shape = RoundedCornerShape(18.dp)
                                )
                                .clickable(onClick = onOpenLifeInsights)
                                .testTag("open_life_insights_from_kundali")
                        ) {
                            Row(
                                modifier = Modifier
                                    .fillMaxWidth()
                                    .background(
                                        Brush.horizontalGradient(
                                            colors = listOf(
                                                Color(0xFFD4AF37).copy(alpha = 0.16f),
                                                Color(0xFF38BDF8).copy(alpha = 0.12f)
                                            )
                                        )
                                    )
                                    .padding(horizontal = 14.dp, vertical = 12.dp),
                                horizontalArrangement = Arrangement.SpaceBetween,
                                verticalAlignment = Alignment.CenterVertically
                            ) {
                                Row(
                                    verticalAlignment = Alignment.CenterVertically,
                                    horizontalArrangement = Arrangement.spacedBy(10.dp),
                                    modifier = Modifier.weight(1f)
                                ) {
                                    Surface(
                                        color = Color(0xFFD4AF37).copy(alpha = 0.22f),
                                        shape = CircleShape,
                                        modifier = Modifier.size(38.dp)
                                    ) {
                                        Box(contentAlignment = Alignment.Center) {
                                            Icon(
                                                imageVector = Icons.Default.AutoAwesome,
                                                contentDescription = null,
                                                tint = Color(0xFFD4AF37),
                                                modifier = Modifier.size(20.dp)
                                            )
                                        }
                                    }
                                    Column {
                                        Text(
                                            text = "Enter Life Insights Studio",
                                            style = MaterialTheme.typography.titleSmall,
                                            fontWeight = FontWeight.Bold,
                                            color = MaterialTheme.colorScheme.onSurface
                                        )
                                        Text(
                                            text = "Interactive graphics, 11 chapters, 12 rules, timeline, synastry & all 35 matched Shastra sources",
                                            style = MaterialTheme.typography.labelSmall,
                                            color = MaterialTheme.colorScheme.onSurfaceVariant
                                        )
                                    }
                                }
                                Icon(
                                    imageVector = Icons.AutoMirrored.Filled.ArrowForward,
                                    contentDescription = "Open Life Insights",
                                    tint = Color(0xFFD4AF37)
                                )
                            }
                        }
                    }
                }

                // Feature 5: Purushartha 4-Pillar Life-Balance Visual Meter (Dharma • Artha • Kama • Moksha)
                item(key = "purushartha_life_balance_meter") {
                    PurusharthaBalanceCard(
                        parsed = parsed,
                        onAskGoogleAi = null,
                        modifier = Modifier
                            .fillMaxWidth()
                            .widthIn(max = 680.dp)
                    )
                }

                // Status & Controls Bar
                item {
                    Row(
                        modifier = Modifier
                            .fillMaxWidth()
                            .widthIn(max = 680.dp),
                        horizontalArrangement = Arrangement.SpaceBetween,
                        verticalAlignment = Alignment.CenterVertically
                    ) {
                        Surface(
                            color = MaterialTheme.colorScheme.secondaryContainer,
                            shape = RoundedCornerShape(50),
                            modifier = Modifier.testTag("api_status_badge")
                        ) {
                            Row(
                                modifier = Modifier.padding(horizontal = 12.dp, vertical = 6.dp),
                                verticalAlignment = Alignment.CenterVertically
                            ) {
                                Box(
                                    modifier = Modifier
                                        .size(8.dp)
                                        .clip(CircleShape)
                                        .background(MaterialTheme.colorScheme.secondary)
                                )
                                Spacer(modifier = Modifier.width(6.dp))
                                Text(
                                    text = "Lagna: ${parsed.lagnaRasi.sanskritName} • ${parsed.panchanga.nakshatra}",
                                    style = MaterialTheme.typography.labelMedium,
                                    color = MaterialTheme.colorScheme.onSecondaryContainer
                                )
                            }
                        }

                        OutlinedButton(
                            onClick = onSaveChart,
                            modifier = Modifier.testTag("save_chart_button"),
                            shape = RoundedCornerShape(50),
                            contentPadding = PaddingValues(horizontal = 14.dp, vertical = 8.dp)
                        ) {
                            Icon(
                                imageVector = Icons.Default.BookmarkAdd,
                                contentDescription = null,
                                modifier = Modifier.size(18.dp)
                            )
                            Spacer(modifier = Modifier.width(6.dp))
                            Text("Save Chart")
                        }
                    }
                }

                // Stage 02 Header + Chart Style & Varga Division Switcher
                item(key = "stage_02_header") {
                    WorkspaceStageHeaderBanner(
                        stageBadge = "STAGE 02",
                        title = "Interactive Kundli Chart, 12-Rasi Orbit & 16-Varga Visualizer",
                        subtitle = "Switch D-1 / D-9 / D-10, South / North / 3D Sphere & tap any Rasi cell to inspect",
                        modifier = Modifier
                            .fillMaxWidth()
                            .widthIn(max = 680.dp)
                    )
                }
                item {
                    Card(
                        modifier = Modifier
                            .fillMaxWidth()
                            .widthIn(max = 680.dp),
                        shape = RoundedCornerShape(22.dp),
                        colors = CardDefaults.cardColors(
                            containerColor = MaterialTheme.colorScheme.surfaceVariant.copy(alpha = 0.7f)
                        )
                    ) {
                        Column(
                            modifier = Modifier
                                .fillMaxWidth()
                                .padding(14.dp),
                            horizontalAlignment = Alignment.CenterHorizontally,
                            verticalArrangement = Arrangement.spacedBy(12.dp)
                        ) {
                            Column(
                                modifier = Modifier.fillMaxWidth(),
                                verticalArrangement = Arrangement.spacedBy(8.dp)
                            ) {
                                Row(
                                    modifier = Modifier.fillMaxWidth(),
                                    horizontalArrangement = Arrangement.SpaceBetween,
                                    verticalAlignment = Alignment.CenterVertically
                                ) {
                                    Text(
                                        text = "Synchronized Shodashavarga (D-1 to D-60)",
                                        style = MaterialTheme.typography.labelMedium,
                                        fontWeight = FontWeight.Bold,
                                        color = MaterialTheme.colorScheme.primary
                                    )
                                    FilterChip(
                                        selected = showDualSplitVarga,
                                        onClick = { showDualSplitVarga = !showDualSplitVarga },
                                        label = {
                                            Text(
                                                text = if (showDualSplitVarga) "Split: D-1 + ${selectedDivision.code}" else "Dual Split D-1",
                                                style = MaterialTheme.typography.labelSmall
                                            )
                                        },
                                        modifier = Modifier.testTag("toggle_dual_varga_split")
                                    )
                                }

                                LazyRow(
                                    modifier = Modifier.fillMaxWidth(),
                                    horizontalArrangement = Arrangement.spacedBy(6.dp)
                                ) {
                                    items(VargaDivision.entries) { div ->
                                        FilterChip(
                                            selected = selectedDivision == div,
                                            onClick = { onDivisionChange(div) },
                                            label = {
                                                Text(
                                                    text = div.label,
                                                    maxLines = 1,
                                                    overflow = TextOverflow.Ellipsis
                                                )
                                            },
                                            colors = FilterChipDefaults.filterChipColors(
                                                selectedContainerColor = MaterialTheme.colorScheme.primary,
                                                selectedLabelColor = MaterialTheme.colorScheme.onPrimary
                                            ),
                                            modifier = Modifier.testTag("division_chip_${div.code}")
                                        )
                                    }
                                }

                                Row(
                                    modifier = Modifier.fillMaxWidth(),
                                    horizontalArrangement = Arrangement.spacedBy(8.dp)
                                ) {
                                    FilterChip(
                                        selected = chartStyle == KundaliChartStyle.SOUTH_INDIAN,
                                        onClick = { onChartStyleChange(KundaliChartStyle.SOUTH_INDIAN) },
                                        leadingIcon = {
                                            Icon(
                                                imageVector = Icons.Outlined.GridView,
                                                contentDescription = null,
                                                modifier = Modifier.size(16.dp)
                                            )
                                        },
                                        label = {
                                            Text(
                                                text = "South",
                                                maxLines = 1,
                                                overflow = TextOverflow.Ellipsis
                                            )
                                        },
                                        modifier = Modifier
                                            .weight(1f)
                                            .testTag("style_south_indian")
                                    )
                                    FilterChip(
                                        selected = chartStyle == KundaliChartStyle.NORTH_INDIAN,
                                        onClick = { onChartStyleChange(KundaliChartStyle.NORTH_INDIAN) },
                                        leadingIcon = {
                                            Icon(
                                                imageVector = Icons.Outlined.Explore,
                                                contentDescription = null,
                                                modifier = Modifier.size(16.dp)
                                            )
                                        },
                                        label = {
                                            Text(
                                                text = "North",
                                                maxLines = 1,
                                                overflow = TextOverflow.Ellipsis
                                            )
                                        },
                                        modifier = Modifier
                                            .weight(1f)
                                            .testTag("style_north_indian")
                                    )
                                    FilterChip(
                                        selected = chartStyle == KundaliChartStyle.EAST_INDIAN,
                                        onClick = { onChartStyleChange(KundaliChartStyle.EAST_INDIAN) },
                                        leadingIcon = {
                                            Icon(
                                                imageVector = Icons.Outlined.GridView,
                                                contentDescription = null,
                                                modifier = Modifier.size(16.dp)
                                            )
                                        },
                                        label = {
                                            Text(
                                                text = "East",
                                                maxLines = 1,
                                                overflow = TextOverflow.Ellipsis
                                            )
                                        },
                                        modifier = Modifier
                                            .weight(1f)
                                            .testTag("style_east_indian")
                                    )
                                    FilterChip(
                                        selected = chartStyle == KundaliChartStyle.CELESTIAL_3D_ORRERY,
                                        onClick = { onChartStyleChange(KundaliChartStyle.CELESTIAL_3D_ORRERY) },
                                        leadingIcon = {
                                            Icon(
                                                imageVector = Icons.Default.Public,
                                                contentDescription = null,
                                                modifier = Modifier.size(16.dp)
                                            )
                                        },
                                        label = {
                                            Text(
                                                text = "3D Sphere",
                                                maxLines = 1,
                                                overflow = TextOverflow.Ellipsis
                                            )
                                        },
                                        colors = FilterChipDefaults.filterChipColors(
                                            selectedContainerColor = MaterialTheme.colorScheme.primary,
                                            selectedLabelColor = MaterialTheme.colorScheme.onPrimary,
                                            selectedLeadingIconColor = MaterialTheme.colorScheme.onPrimary
                                        ),
                                        modifier = Modifier
                                            .weight(1.15f)
                                            .testTag("style_3d_orrery")
                                    )
                                }
                            }

                            // Interactive Kundali Canvas (Optional Dual Split: Primary D-1 Rasi + Synchronized Varga)
                            if (showDualSplitVarga && selectedDivision != VargaDivision.D1_RASI) {
                                Text(
                                    text = "Primary Natal D-1 Rasi Chakra (${parsed.lagnaRasi.sanskritName})",
                                    style = MaterialTheme.typography.labelSmall,
                                    fontWeight = FontWeight.Bold,
                                    color = MaterialTheme.colorScheme.secondary
                                )
                                KundaliChartView(
                                    chartTitle = "Rasi (D-1)",
                                    placeSubtitle = "${parsed.request.place} (${parsed.request.latitude}°, ${parsed.request.longitude}°)",
                                    dateTimeSubtitle = "${parsed.request.date} • ${parsed.request.time}",
                                    lagnaRasi = parsed.lagnaRasi,
                                    houseMap = parsed.rasiHouseMap,
                                    chartStyle = chartStyle,
                                    selectedRasiNumber = selectedRasiNumber,
                                    onSelectRasi = { rNum ->
                                        onSelectRasi(rNum)
                                        showRasiInspectorSheet = true
                                    },
                                    modifier = Modifier.widthIn(max = 460.dp)
                                )
                            }

                            KundaliChartView(
                                chartTitle = matchedVargaChart?.title ?: selectedDivision.label,
                                placeSubtitle = matchedVargaChart?.sanskritSubtitle ?: "${parsed.request.place} (${parsed.request.latitude}°, ${parsed.request.longitude}°)",
                                dateTimeSubtitle = "${parsed.request.date} • ${parsed.request.time}",
                                lagnaRasi = activeLagna,
                                houseMap = activeHouseMap,
                                chartStyle = chartStyle,
                                selectedRasiNumber = selectedRasiNumber,
                                onSelectRasi = { rNum ->
                                    onSelectRasi(rNum)
                                    showRasiInspectorSheet = true
                                },
                                modifier = Modifier.widthIn(max = 460.dp)
                            )

                            // Interactive 12-Rasi Quick Orbit Selector Strip
                            LazyRow(
                                modifier = Modifier.fillMaxWidth(),
                                horizontalArrangement = Arrangement.spacedBy(6.dp)
                            ) {
                                items(RasiInfo.entries) { rasiItem ->
                                    val activeRasiNum = selectedRasiNumber ?: activeLagna.number
                                    val isRasiSelected = rasiItem.number == activeRasiNum
                                    val countInSign = activeHouseMap[rasiItem.number]?.size ?: 0
                                    Surface(
                                        color = if (isRasiSelected) {
                                            MaterialTheme.colorScheme.primary
                                        } else {
                                            MaterialTheme.colorScheme.surface.copy(alpha = 0.85f)
                                        },
                                        shape = RoundedCornerShape(50),
                                        modifier = Modifier
                                            .border(
                                                width = 1.dp,
                                                color = if (isRasiSelected) MaterialTheme.colorScheme.primary
                                                else MaterialTheme.colorScheme.outline.copy(alpha = 0.35f),
                                                shape = RoundedCornerShape(50)
                                            )
                                            .clickable {
                                                onSelectRasi(rasiItem.number)
                                                showRasiInspectorSheet = true
                                            }
                                    ) {
                                        Row(
                                            modifier = Modifier.padding(horizontal = 10.dp, vertical = 5.dp),
                                            verticalAlignment = Alignment.CenterVertically,
                                            horizontalArrangement = Arrangement.spacedBy(4.dp)
                                        ) {
                                            Text(
                                                text = "${rasiItem.symbol} ${rasiItem.shortCode}",
                                                style = MaterialTheme.typography.labelSmall,
                                                fontWeight = FontWeight.Bold,
                                                color = if (isRasiSelected) MaterialTheme.colorScheme.onPrimary
                                                else MaterialTheme.colorScheme.onSurface
                                            )
                                            if (countInSign > 0) {
                                                Surface(
                                                    color = if (isRasiSelected) {
                                                        MaterialTheme.colorScheme.onPrimary.copy(alpha = 0.22f)
                                                    } else {
                                                        MaterialTheme.colorScheme.secondaryContainer
                                                    },
                                                    shape = CircleShape
                                                ) {
                                                    Text(
                                                        text = countInSign.toString(),
                                                        style = MaterialTheme.typography.labelSmall,
                                                        color = if (isRasiSelected) MaterialTheme.colorScheme.onPrimary
                                                        else MaterialTheme.colorScheme.onSecondaryContainer,
                                                        modifier = Modifier.padding(horizontal = 5.dp, vertical = 1.dp)
                                                    )
                                                }
                                            }
                                        }
                                    }
                                }
                            }

                            Text(
                                text = "Tap any Rasi / Bhava cell on the 3D chart or Zodiac pill above to inspect its occupants & lord.",
                                style = MaterialTheme.typography.bodySmall,
                                color = MaterialTheme.colorScheme.onSurfaceVariant
                            )

                            if (parsed.divisionalCharts.isNotEmpty()) {
                                Surface(
                                    color = MaterialTheme.colorScheme.surface,
                                    shape = RoundedCornerShape(16.dp),
                                    modifier = Modifier
                                        .fillMaxWidth()
                                        .border(
                                            width = 1.dp,
                                            brush = Brush.horizontalGradient(
                                                colors = listOf(
                                                    MaterialTheme.colorScheme.primary.copy(alpha = 0.7f),
                                                    MaterialTheme.colorScheme.secondary.copy(alpha = 0.7f)
                                                )
                                            ),
                                            shape = RoundedCornerShape(16.dp)
                                        )
                                        .clickable(onClick = onOpenAllCharts)
                                        .testTag("open_all_varga_charts_banner")
                                ) {
                                    Row(
                                        modifier = Modifier
                                            .fillMaxWidth()
                                            .background(
                                                Brush.horizontalGradient(
                                                    colors = listOf(
                                                        MaterialTheme.colorScheme.primaryContainer.copy(alpha = 0.55f),
                                                        MaterialTheme.colorScheme.secondaryContainer.copy(alpha = 0.45f)
                                                    )
                                                )
                                            )
                                            .padding(horizontal = 14.dp, vertical = 12.dp),
                                        horizontalArrangement = Arrangement.SpaceBetween,
                                        verticalAlignment = Alignment.CenterVertically
                                    ) {
                                        Row(
                                            verticalAlignment = Alignment.CenterVertically,
                                            horizontalArrangement = Arrangement.spacedBy(10.dp),
                                            modifier = Modifier.weight(1f)
                                        ) {
                                            Surface(
                                                color = MaterialTheme.colorScheme.primary,
                                                shape = CircleShape,
                                                modifier = Modifier.size(36.dp)
                                            ) {
                                                Box(contentAlignment = Alignment.Center) {
                                                    Icon(
                                                        imageVector = Icons.Default.Dashboard,
                                                        contentDescription = null,
                                                        tint = MaterialTheme.colorScheme.onPrimary,
                                                        modifier = Modifier.size(20.dp)
                                                    )
                                                }
                                            }
                                            Column {
                                                Text(
                                                    text = "Explore All ${parsed.divisionalCharts.size} Shastra & Varga Charts",
                                                    style = MaterialTheme.typography.titleSmall,
                                                    fontWeight = FontWeight.Bold,
                                                    color = MaterialTheme.colorScheme.primary
                                                )
                                                Text(
                                                    text = "Shodashavarga (D-1 to D-144), Karakamsa, Arudha Padas, Upagraha & SAV Chakras",
                                                    style = MaterialTheme.typography.labelSmall,
                                                    color = MaterialTheme.colorScheme.onSurfaceVariant
                                                )
                                            }
                                        }
                                        Icon(
                                            imageVector = Icons.AutoMirrored.Filled.ArrowForward,
                                            contentDescription = "Open All Shastra Charts",
                                            tint = MaterialTheme.colorScheme.primary
                                        )
                                    }
                                }
                            }
                        }
                    }
                }

                // Navagraha Live Orbital Glow Strip (tap any planet to inspect its Rasi & House telemetry)
                item(key = "navagraha_orbital_strip") {
                    LazyRow(
                        modifier = Modifier
                            .fillMaxWidth()
                            .widthIn(max = 680.dp),
                        horizontalArrangement = Arrangement.spacedBy(8.dp)
                    ) {
                        items(parsed.grahas) { graha ->
                            val gColor = navagrahaAccentColor(graha.id)
                            Surface(
                                color = MaterialTheme.colorScheme.surface.copy(alpha = 0.90f),
                                shape = RoundedCornerShape(14.dp),
                                modifier = Modifier
                                    .border(
                                        1.dp,
                                        gColor.copy(alpha = 0.55f),
                                        RoundedCornerShape(14.dp)
                                    )
                                    .clickable {
                                        onSelectRasi(graha.rasi.number)
                                        showRasiInspectorSheet = true
                                    }
                            ) {
                                Row(
                                    modifier = Modifier.padding(horizontal = 10.dp, vertical = 7.dp),
                                    verticalAlignment = Alignment.CenterVertically,
                                    horizontalArrangement = Arrangement.spacedBy(7.dp)
                                ) {
                                    Box(
                                        modifier = Modifier
                                            .size(26.dp)
                                            .background(gColor.copy(alpha = 0.22f), CircleShape)
                                            .border(1.dp, gColor, CircleShape),
                                        contentAlignment = Alignment.Center
                                    ) {
                                        Text(
                                            text = graha.symbol,
                                            style = MaterialTheme.typography.labelMedium,
                                            fontWeight = FontWeight.Bold,
                                            color = gColor
                                        )
                                    }
                                    Column {
                                        Text(
                                            text = "${graha.shortLabel}${if (graha.isRetrograde) " (R)" else ""}",
                                            style = MaterialTheme.typography.labelSmall,
                                            fontWeight = FontWeight.Bold,
                                            color = MaterialTheme.colorScheme.onSurface
                                        )
                                        Text(
                                            text = "${graha.rasi.shortCode} • H${graha.house}",
                                            style = MaterialTheme.typography.labelSmall,
                                            color = gColor
                                        )
                                    }
                                }
                            }
                        }
                    }
                }

                // Pillar I Sub-Tabs (#01 Synthesis, #04 Panchanga, #05 Yogas & Doshas, #06 Remedies)
                item(key = "pillar_one_subtabs") {
                    val pillarOneQuickTabs = listOf(
                        null to "All 64 Modules",
                        "layer_one_synthesis" to "#01 11-Part Synthesis",
                        "rasi_inspector" to "#02 House Inspector",
                        "planet_table" to "#03 Navagraha Table",
                        "panchanga_summary" to "#04 5-Limb Panchanga",
                        "classical_yogas" to "#05 Yogas & Doshas",
                        "vedic_remedies" to "#06 Upayas & Remedies"
                    )
                    LazyRow(
                        modifier = Modifier
                            .fillMaxWidth()
                            .widthIn(max = 680.dp),
                        horizontalArrangement = Arrangement.spacedBy(8.dp)
                    ) {
                        items(pillarOneQuickTabs) { (toolKey, label) ->
                            val isSelected = if (toolKey == null) {
                                focusedToolId == null && selectedCategory == KundaliSectionCategory.ALL
                            } else {
                                focusedToolId == toolKey
                            }
                            FilterChip(
                                selected = isSelected,
                                onClick = {
                                    focusedToolId = toolKey
                                    selectedCategory = if (toolKey == null) KundaliSectionCategory.ALL else KundaliSectionCategory.ESSENTIAL_OVERVIEW
                                },
                                label = { Text(label, style = MaterialTheme.typography.labelSmall) },
                                colors = FilterChipDefaults.filterChipColors(
                                    selectedContainerColor = MaterialTheme.colorScheme.secondary,
                                    selectedLabelColor = MaterialTheme.colorScheme.onSecondary
                                ),
                                modifier = Modifier.testTag("pillar1_subtab_${toolKey ?: "all"}")
                            )
                        }
                    }
                }

                // Stage 03 Header + Global Command Center Navigator
                item(key = "stage_03_header") {
                    WorkspaceStageHeaderBanner(
                        stageBadge = "STAGE 03",
                        title = "7-Pillar Astrological Suite & 35 Matched Shastras (#01–#64)",
                        subtitle = "Filter by Pillar I–VII, search any engine, or browse all 64 modules & matched Granthas in order",
                        modifier = Modifier
                            .fillMaxWidth()
                            .widthIn(max = 680.dp)
                    )
                }
                item {
                    GlobalCommandCenterNavigatorCard(
                        parsed = parsed,
                        selectedCategory = selectedCategory,
                        onSelectCategory = { selectedCategory = it },
                        searchQuery = toolSearchQuery,
                        onSearchQueryChange = { toolSearchQuery = it },
                        focusedToolId = focusedToolId,
                        onSelectFocusedToolId = { focusedToolId = it },
                        isCompactAccordionMode = isCompactAccordionMode,
                        onToggleCompactAccordionMode = { isCompactAccordionMode = !isCompactAccordionMode },
                        terminologyMode = terminologyMode,
                        onSetTerminologyMode = onSetTerminologyMode,
                        streamConsultationState = streamConsultationState,
                        onAskGoogleAiInline = onAskGoogleAi,
                        onOpenFullAiScreen = onOpenAiScreen,
                        modifier = Modifier
                            .fillMaxWidth()
                            .widthIn(max = 680.dp)
                    )
                }

                val triggerModuleAi: ((String, String) -> Unit)? = onAskGoogleAi?.let { callback ->
                    { title, prompt ->
                        activeAiModalModuleTitle = title
                        activeAiModalPrompt = prompt
                        callback(prompt)
                    }
                }

                fun shouldShowTool(toolId: String): Boolean {
                    if (focusedToolId != null) return focusedToolId == toolId
                    val meta = ALL_SPECIALIST_TOOLS.firstOrNull { it.id == toolId } ?: return true
                    if (toolSearchQuery.isNotBlank()) {
                        val q = toolSearchQuery.trim().lowercase()
                        return meta.title.lowercase().contains(q) ||
                            meta.systemBadge.lowercase().contains(q) ||
                            meta.summary.lowercase().contains(q) ||
                            meta.searchKeywords.lowercase().contains(q)
                    }
                    if (selectedCategory == KundaliSectionCategory.ALL) return true
                    return meta.category == selectedCategory
                }

                fun shouldShowPillarBanner(pillar: KundaliSectionCategory): Boolean {
                    if (focusedToolId != null) return false
                    return ALL_SPECIALIST_TOOLS.any { it.category == pillar && shouldShowTool(it.id) }
                }

                val inspectedRasiNum = selectedRasiNumber ?: activeLagna.number
                val inspectedRasi = RasiInfo.fromNumber(inspectedRasiNum)
                val inspectedHouseNum = ((inspectedRasiNum - activeLagna.number).mod(12)) + 1
                val inspectedOccupants = activeHouseMap[inspectedRasiNum].orEmpty()

                // =========================================================================
                // PILLAR I: ESSENTIAL_OVERVIEW (#01 to #06) — Executive Synthesis & Natal Core
                // =========================================================================
                if (shouldShowPillarBanner(KundaliSectionCategory.ESSENTIAL_OVERVIEW)) {
                    item(key = "pillar_banner_essential_overview") {
                        PillarSectionGroupBanner(
                            category = KundaliSectionCategory.ESSENTIAL_OVERVIEW,
                            isFilteredToThisCategory = selectedCategory == KundaliSectionCategory.ESSENTIAL_OVERVIEW,
                            onSelectOrResetCategory = {
                                selectedCategory = if (selectedCategory == KundaliSectionCategory.ESSENTIAL_OVERVIEW) {
                                    KundaliSectionCategory.ALL
                                } else {
                                    KundaliSectionCategory.ESSENTIAL_OVERVIEW
                                }
                            },
                            modifier = Modifier.fillMaxWidth().widthIn(max = 680.dp)
                        )
                    }
                }

                // #01 Complete 11-Part Multi-System Synthesis (Layer 1 + Layer 2)
                if (shouldShowTool("layer_one_synthesis")) {
                    item(key = "tool_layer_one_synthesis") {
                        SpecialistModuleCollapsibleWrapper(
                            toolId = "layer_one_synthesis",
                            isCompactMode = isCompactAccordionMode,
                            onAskGoogleAi = triggerModuleAi,
                            parsed = parsed,
                            modifier = Modifier.fillMaxWidth().widthIn(max = 680.dp)
                        ) {
                            LayerOneMultiSystemSynthesisCard(
                                parsed = parsed,
                                nativeName = formState.name.ifBlank { parsed.request.place },
                                onAskGoogleAi = triggerModuleAi,
                                onOpenFullAiScreen = onOpenAiScreen,
                                modifier = Modifier.fillMaxWidth()
                            )
                        }
                    }
                }

                // #02 Interactive Rasi & Bhava House Inspector
                if (shouldShowTool("rasi_inspector")) {
                    item(key = "tool_rasi_inspector") {
                        val shastraMetricsForInspector = remember(parsed) {
                            VedicShastraEngine.analyzeHoroscope(parsed).planetMetrics
                        }
                        SpecialistModuleCollapsibleWrapper(
                            toolId = "rasi_inspector",
                            isCompactMode = isCompactAccordionMode,
                            onAskGoogleAi = triggerModuleAi,
                            parsed = parsed,
                            modifier = Modifier.fillMaxWidth().widthIn(max = 680.dp)
                        ) {
                            SelectedRasiInspectorCard(
                                rasi = inspectedRasi,
                                houseNumber = inspectedHouseNum,
                                occupants = inspectedOccupants,
                                division = selectedDivision,
                                planetMetrics = shastraMetricsForInspector,
                                modifier = Modifier.fillMaxWidth()
                            )
                        }
                    }
                }

                // #03 Navagraha Planetary Telemetry & Degree Table
                if (shouldShowTool("planet_table")) {
                    item(key = "tool_planet_table") {
                        SpecialistModuleCollapsibleWrapper(
                            toolId = "planet_table",
                            isCompactMode = isCompactAccordionMode,
                            onAskGoogleAi = triggerModuleAi,
                            parsed = parsed,
                            modifier = Modifier.fillMaxWidth().widthIn(max = 680.dp)
                        ) {
                            GlassPlanetTableSection(
                                grahas = parsed.grahas,
                                onSelectRasi = onSelectRasi,
                                modifier = Modifier.fillMaxWidth()
                            )
                        }
                    }
                }

                // #04 5-Limb Natal Panchanga Summary
                if (shouldShowTool("panchanga_summary")) {
                    item(key = "tool_panchanga_summary") {
                        SpecialistModuleCollapsibleWrapper(
                            toolId = "panchanga_summary",
                            isCompactMode = isCompactAccordionMode,
                            onAskGoogleAi = triggerModuleAi,
                            parsed = parsed,
                            modifier = Modifier.fillMaxWidth().widthIn(max = 680.dp)
                        ) {
                            PanchangaSummaryCard(
                                panchanga = parsed.panchanga,
                                parsed = parsed,
                                modifier = Modifier.fillMaxWidth()
                            )
                        }
                    }
                }

                // #05 Classical Yogas, Raja/Dhana Yogas & Doshas
                if (shouldShowTool("classical_yogas")) {
                    item(key = "tool_classical_yogas") {
                        SpecialistModuleCollapsibleWrapper(
                            toolId = "classical_yogas",
                            isCompactMode = isCompactAccordionMode,
                            onAskGoogleAi = triggerModuleAi,
                            parsed = parsed,
                            modifier = Modifier.fillMaxWidth().widthIn(max = 680.dp)
                        ) {
                            ClassicalYogasAndDoshasCard(
                                parsed = parsed,
                                modifier = Modifier.fillMaxWidth()
                            )
                        }
                    }
                }

                // #06 Personalized Vedic Remedies (Upayas)
                if (shouldShowTool("vedic_remedies")) {
                    item(key = "tool_vedic_remedies") {
                        SpecialistModuleCollapsibleWrapper(
                            toolId = "vedic_remedies",
                            isCompactMode = isCompactAccordionMode,
                            onAskGoogleAi = triggerModuleAi,
                            parsed = parsed,
                            modifier = Modifier.fillMaxWidth().widthIn(max = 680.dp)
                        ) {
                            VedicRemediesSectionCard(
                                parsed = parsed,
                                modifier = Modifier.fillMaxWidth()
                            )
                        }
                    }
                }

                // =========================================================================
                // PILLAR II: PREDICTIVE_HORIZONS (#07 to #10) — Past • Present • Future
                // =========================================================================
                if (shouldShowPillarBanner(KundaliSectionCategory.PREDICTIVE_HORIZONS)) {
                    item(key = "pillar_banner_predictive_horizons") {
                        PillarSectionGroupBanner(
                            category = KundaliSectionCategory.PREDICTIVE_HORIZONS,
                            isFilteredToThisCategory = selectedCategory == KundaliSectionCategory.PREDICTIVE_HORIZONS,
                            onSelectOrResetCategory = {
                                selectedCategory = if (selectedCategory == KundaliSectionCategory.PREDICTIVE_HORIZONS) {
                                    KundaliSectionCategory.ALL
                                } else {
                                    KundaliSectionCategory.PREDICTIVE_HORIZONS
                                }
                            },
                            modifier = Modifier.fillMaxWidth().widthIn(max = 680.dp)
                        )
                    }
                }

                // #07 Past • Current • Future Predictions (Daily, Weekly, Monthly, Yearly)
                if (shouldShowTool("temporal_predictions")) {
                    item(key = "tool_temporal_predictions") {
                        SpecialistModuleCollapsibleWrapper(
                            toolId = "temporal_predictions",
                            isCompactMode = isCompactAccordionMode,
                            onAskGoogleAi = triggerModuleAi,
                            parsed = parsed,
                            modifier = Modifier.fillMaxWidth().widthIn(max = 680.dp)
                        ) {
                            TemporalPredictiveHorizonsCard(
                                parsed = parsed,
                                onAskGoogleAi = triggerModuleAi,
                                modifier = Modifier.fillMaxWidth()
                            )
                        }
                    }
                }

                // #08 Life Domain Predictions & Score Rings
                if (shouldShowTool("life_predictions")) {
                    item(key = "tool_life_predictions") {
                        SpecialistModuleCollapsibleWrapper(
                            toolId = "life_predictions",
                            isCompactMode = isCompactAccordionMode,
                            onAskGoogleAi = triggerModuleAi,
                            parsed = parsed,
                            modifier = Modifier.fillMaxWidth().widthIn(max = 680.dp)
                        ) {
                            VedicPredictionsSectionCard(
                                parsed = parsed,
                                modifier = Modifier.fillMaxWidth()
                            )
                        }
                    }
                }

                // #09 Tajika Varshaphal (Solar Return) & Daily Hora
                if (shouldShowTool("varshaphal_hora")) {
                    item(key = "tool_varshaphal_hora") {
                        SpecialistModuleCollapsibleWrapper(
                            toolId = "varshaphal_hora",
                            isCompactMode = isCompactAccordionMode,
                            onAskGoogleAi = triggerModuleAi,
                            parsed = parsed,
                            modifier = Modifier.fillMaxWidth().widthIn(max = 680.dp)
                        ) {
                            VarshaphalAndDailyMuhurtaCard(
                                parsed = parsed,
                                modifier = Modifier.fillMaxWidth()
                            )
                        }
                    }
                }

                // #10 Live Gochara Transits, Vedha, Moorthi & Shani Sade Sati
                if (shouldShowTool("live_gochara")) {
                    item(key = "tool_live_gochara") {
                        SpecialistModuleCollapsibleWrapper(
                            toolId = "live_gochara",
                            isCompactMode = isCompactAccordionMode,
                            onAskGoogleAi = triggerModuleAi,
                            parsed = parsed,
                            modifier = Modifier.fillMaxWidth().widthIn(max = 680.dp)
                        ) {
                            LiveGocharaAndSadeSatiCard(
                                parsed = parsed,
                                modifier = Modifier.fillMaxWidth()
                            )
                        }
                    }
                }

                // =========================================================================
                // PILLAR III: CORE_NATAL (#11 to #14) — Shadbala, SAV, Avakahada & Chakras
                // =========================================================================
                if (shouldShowPillarBanner(KundaliSectionCategory.CORE_NATAL)) {
                    item(key = "pillar_banner_core_natal") {
                        PillarSectionGroupBanner(
                            category = KundaliSectionCategory.CORE_NATAL,
                            isFilteredToThisCategory = selectedCategory == KundaliSectionCategory.CORE_NATAL,
                            onSelectOrResetCategory = {
                                selectedCategory = if (selectedCategory == KundaliSectionCategory.CORE_NATAL) {
                                    KundaliSectionCategory.ALL
                                } else {
                                    KundaliSectionCategory.CORE_NATAL
                                }
                            },
                            modifier = Modifier.fillMaxWidth().widthIn(max = 680.dp)
                        )
                    }
                }

                // #11 Shadbala (6-Fold Strength) & 337-Bindu Ashtakavarga
                if (shouldShowTool("shadbala_sav")) {
                    item(key = "tool_shadbala_sav") {
                        SpecialistModuleCollapsibleWrapper(
                            toolId = "shadbala_sav",
                            isCompactMode = isCompactAccordionMode,
                            onAskGoogleAi = triggerModuleAi,
                            parsed = parsed,
                            modifier = Modifier.fillMaxWidth().widthIn(max = 680.dp)
                        ) {
                            ShadbalaAndAshtakavargaCard(
                                parsed = parsed,
                                modifier = Modifier.fillMaxWidth()
                            )
                        }
                    }
                }

                // #12 Avakahada (16-Point) & Ghataka Caution Chakra
                if (shouldShowTool("avakahada_ghataka")) {
                    item(key = "tool_avakahada_ghataka") {
                        SpecialistModuleCollapsibleWrapper(
                            toolId = "avakahada_ghataka",
                            isCompactMode = isCompactAccordionMode,
                            onAskGoogleAi = triggerModuleAi,
                            parsed = parsed,
                            modifier = Modifier.fillMaxWidth().widthIn(max = 680.dp)
                        ) {
                            AvakahadaAndGhatakaCard(
                                parsed = parsed,
                                modifier = Modifier.fillMaxWidth()
                            )
                        }
                    }
                }

                // #13 3-Ring Sudarshana Chakra, Sphuta Drishti & Graha Yuddha
                if (shouldShowTool("sudarshana_drishti")) {
                    item(key = "tool_sudarshana_drishti") {
                        SpecialistModuleCollapsibleWrapper(
                            toolId = "sudarshana_drishti",
                            isCompactMode = isCompactAccordionMode,
                            onAskGoogleAi = triggerModuleAi,
                            parsed = parsed,
                            modifier = Modifier.fillMaxWidth().widthIn(max = 680.dp)
                        ) {
                            SudarshanaAndSphutaDrishtiCard(
                                parsed = parsed,
                                modifier = Modifier.fillMaxWidth()
                            )
                        }
                    }
                }

                // #14 Sarvatobhadra 28-Star Vedha, 3°45' Kakshya & Sodya Pinda
                if (shouldShowTool("sbc_kakshya")) {
                    item(key = "tool_sbc_kakshya") {
                        SpecialistModuleCollapsibleWrapper(
                            toolId = "sbc_kakshya",
                            isCompactMode = isCompactAccordionMode,
                            onAskGoogleAi = triggerModuleAi,
                            parsed = parsed,
                            modifier = Modifier.fillMaxWidth().widthIn(max = 680.dp)
                        ) {
                            SarvatobhadraAndKakshyaCard(
                                parsed = parsed,
                                modifier = Modifier.fillMaxWidth()
                            )
                        }
                    }
                }

                // =========================================================================
                // PILLAR IV: DASHA_TIMING (#15 to #18) — Multi-Dasha, Muhurta & Siddha
                // =========================================================================
                if (shouldShowPillarBanner(KundaliSectionCategory.DASHA_TIMING)) {
                    item(key = "pillar_banner_dasha_timing") {
                        PillarSectionGroupBanner(
                            category = KundaliSectionCategory.DASHA_TIMING,
                            isFilteredToThisCategory = selectedCategory == KundaliSectionCategory.DASHA_TIMING,
                            onSelectOrResetCategory = {
                                selectedCategory = if (selectedCategory == KundaliSectionCategory.DASHA_TIMING) {
                                    KundaliSectionCategory.ALL
                                } else {
                                    KundaliSectionCategory.DASHA_TIMING
                                }
                            },
                            modifier = Modifier.fillMaxWidth().widthIn(max = 680.dp)
                        )
                    }
                }

                // #15 4-Level Vimshottari (MD→AD→PD→Sookshma) & Yogini Dasha
                if (shouldShowTool("vimshottari_yogini") && parsed.dashas.isNotEmpty()) {
                    item(key = "tool_vimshottari_yogini") {
                        SpecialistModuleCollapsibleWrapper(
                            toolId = "vimshottari_yogini",
                            isCompactMode = isCompactAccordionMode,
                            onAskGoogleAi = triggerModuleAi,
                            parsed = parsed,
                            modifier = Modifier.fillMaxWidth().widthIn(max = 680.dp)
                        ) {
                            HorizontalDashaTimelineCard(
                                dashas = parsed.dashas,
                                parsed = parsed,
                                modifier = Modifier.fillMaxWidth()
                            )
                        }
                    }
                }

                // #16 Kalachakra Dasha (Deha/Jeeva & Gati) & 108-Yr Ashtottari
                if (shouldShowTool("kalachakra_ashtottari")) {
                    item(key = "tool_kalachakra_ashtottari") {
                        SpecialistModuleCollapsibleWrapper(
                            toolId = "kalachakra_ashtottari",
                            isCompactMode = isCompactAccordionMode,
                            onAskGoogleAi = triggerModuleAi,
                            parsed = parsed,
                            modifier = Modifier.fillMaxWidth().widthIn(max = 680.dp)
                        ) {
                            ConditionalAndKalachakraDashaCard(
                                parsed = parsed,
                                modifier = Modifier.fillMaxWidth()
                            )
                        }
                    }
                }

                // #17 Personalized 7-Day Muhurta Chintamani Electional Finder
                if (shouldShowTool("muhurta_finder")) {
                    item(key = "tool_muhurta_finder") {
                        SpecialistModuleCollapsibleWrapper(
                            toolId = "muhurta_finder",
                            isCompactMode = isCompactAccordionMode,
                            onAskGoogleAi = triggerModuleAi,
                            parsed = parsed,
                            modifier = Modifier.fillMaxWidth().widthIn(max = 680.dp)
                        ) {
                            PersonalizedMuhurtaFinderCard(
                                parsed = parsed,
                                modifier = Modifier.fillMaxWidth()
                            )
                        }
                    }
                }

                // #18 Panchapakshi 5-Bird Bio-Rhythm & Kota Chakra Fortress
                if (shouldShowTool("panchapakshi_kota")) {
                    item(key = "tool_panchapakshi_kota") {
                        SpecialistModuleCollapsibleWrapper(
                            toolId = "panchapakshi_kota",
                            isCompactMode = isCompactAccordionMode,
                            onAskGoogleAi = triggerModuleAi,
                            parsed = parsed,
                            modifier = Modifier.fillMaxWidth().widthIn(max = 680.dp)
                        ) {
                            PanchapakshiAndKotaChakraCard(
                                parsed = parsed,
                                modifier = Modifier.fillMaxWidth()
                            )
                        }
                    }
                }

                // =========================================================================
                // PILLAR V: KP_JAIMINI (#19 to #24) — KP Sub-Lords, Jaimini, BNN Nadi & BTR
                // =========================================================================
                if (shouldShowPillarBanner(KundaliSectionCategory.KP_JAIMINI)) {
                    item(key = "pillar_banner_kp_jaimini") {
                        PillarSectionGroupBanner(
                            category = KundaliSectionCategory.KP_JAIMINI,
                            isFilteredToThisCategory = selectedCategory == KundaliSectionCategory.KP_JAIMINI,
                            onSelectOrResetCategory = {
                                selectedCategory = if (selectedCategory == KundaliSectionCategory.KP_JAIMINI) {
                                    KundaliSectionCategory.ALL
                                } else {
                                    KundaliSectionCategory.KP_JAIMINI
                                }
                            },
                            modifier = Modifier.fillMaxWidth().widthIn(max = 680.dp)
                        )
                    }
                }

                // #19 KP 12-Bhava Cuspal Sub-Lords & 4-Step Significators
                if (shouldShowTool("kp_cusps")) {
                    item(key = "tool_kp_cusps") {
                        SpecialistModuleCollapsibleWrapper(
                            toolId = "kp_cusps",
                            isCompactMode = isCompactAccordionMode,
                            onAskGoogleAi = triggerModuleAi,
                            parsed = parsed,
                            modifier = Modifier.fillMaxWidth().widthIn(max = 680.dp)
                        ) {
                            KpCuspalAndSignificatorCard(
                                parsed = parsed,
                                modifier = Modifier.fillMaxWidth()
                            )
                        }
                    }
                }

                // #20 KP 1–249 Horary (Prashna) & Live Ruling Planets
                if (shouldShowTool("kp_prashna")) {
                    item(key = "tool_kp_prashna") {
                        SpecialistModuleCollapsibleWrapper(
                            toolId = "kp_prashna",
                            isCompactMode = isCompactAccordionMode,
                            onAskGoogleAi = triggerModuleAi,
                            parsed = parsed,
                            modifier = Modifier.fillMaxWidth().widthIn(max = 680.dp)
                        ) {
                            KpHoraryPrashnaCard(
                                parsed = parsed,
                                modifier = Modifier.fillMaxWidth()
                            )
                        }
                    }
                }

                // #21 Jaimini 7-Chara Karakas & Special Lagnas (AL, UL, Indu)
                if (shouldShowTool("jaimini_karakas")) {
                    item(key = "tool_jaimini_karakas") {
                        SpecialistModuleCollapsibleWrapper(
                            toolId = "jaimini_karakas",
                            isCompactMode = isCompactAccordionMode,
                            onAskGoogleAi = triggerModuleAi,
                            parsed = parsed,
                            modifier = Modifier.fillMaxWidth().widthIn(max = 680.dp)
                        ) {
                            JaiminiKarakasAndSpecialLagnasCard(
                                parsed = parsed,
                                modifier = Modifier.fillMaxWidth()
                            )
                        }
                    }
                }

                // #22 Jaimini Chara Dasha (Sign Dasha), Rasi Drishti & Argala
                if (shouldShowTool("jaimini_chara")) {
                    item(key = "tool_jaimini_chara") {
                        SpecialistModuleCollapsibleWrapper(
                            toolId = "jaimini_chara",
                            isCompactMode = isCompactAccordionMode,
                            onAskGoogleAi = triggerModuleAi,
                            parsed = parsed,
                            modifier = Modifier.fillMaxWidth().widthIn(max = 680.dp)
                        ) {
                            JaiminiCharaDashaAndArgalaCard(
                                parsed = parsed,
                                modifier = Modifier.fillMaxWidth()
                            )
                        }
                    }
                }

                // #23 Bhrigu Nandi Nadi (BNN) Trines & Degree Chronology
                if (shouldShowTool("bhrigu_nandi_nadi")) {
                    item(key = "tool_bhrigu_nandi_nadi") {
                        SpecialistModuleCollapsibleWrapper(
                            toolId = "bhrigu_nandi_nadi",
                            isCompactMode = isCompactAccordionMode,
                            onAskGoogleAi = triggerModuleAi,
                            parsed = parsed,
                            modifier = Modifier.fillMaxWidth().widthIn(max = 680.dp)
                        ) {
                            BhriguNandiNadiCard(
                                parsed = parsed,
                                modifier = Modifier.fillMaxWidth()
                            )
                        }
                    }
                }

                // #24 Birth Time Rectification (BTR) & D-60 Sensitivity Workbench
                if (shouldShowTool("btr_workbench")) {
                    item(key = "tool_btr_workbench") {
                        SpecialistModuleCollapsibleWrapper(
                            toolId = "btr_workbench",
                            isCompactMode = isCompactAccordionMode,
                            onAskGoogleAi = triggerModuleAi,
                            parsed = parsed,
                            modifier = Modifier.fillMaxWidth().widthIn(max = 680.dp)
                        ) {
                            BirthTimeRectificationCard(
                                parsed = parsed,
                                onApplyRectifiedTime = { rectifiedTime ->
                                    onTimeChange(rectifiedTime)
                                    onCalculate()
                                },
                                modifier = Modifier.fillMaxWidth()
                            )
                        }
                    }
                }

                // =========================================================================
                // PILLAR VI: GLOBAL_WESTERN (#25 to #27) — Ayanamsa, Hellenistic & 90°
                // =========================================================================
                if (shouldShowPillarBanner(KundaliSectionCategory.GLOBAL_WESTERN)) {
                    item(key = "pillar_banner_global_western") {
                        PillarSectionGroupBanner(
                            category = KundaliSectionCategory.GLOBAL_WESTERN,
                            isFilteredToThisCategory = selectedCategory == KundaliSectionCategory.GLOBAL_WESTERN,
                            onSelectOrResetCategory = {
                                selectedCategory = if (selectedCategory == KundaliSectionCategory.GLOBAL_WESTERN) {
                                    KundaliSectionCategory.ALL
                                } else {
                                    KundaliSectionCategory.GLOBAL_WESTERN
                                }
                            },
                            modifier = Modifier.fillMaxWidth().widthIn(max = 680.dp)
                        )
                    }
                }

                // #25 Global Multi-Ayanamsa Ephemeris Comparator (7 Systems)
                if (shouldShowTool("multi_ayanamsa")) {
                    item(key = "tool_multi_ayanamsa") {
                        SpecialistModuleCollapsibleWrapper(
                            toolId = "multi_ayanamsa",
                            isCompactMode = isCompactAccordionMode,
                            onAskGoogleAi = triggerModuleAi,
                            parsed = parsed,
                            modifier = Modifier.fillMaxWidth().widthIn(max = 680.dp)
                        ) {
                            MultiAyanamsaComparatorCard(
                                parsed = parsed,
                                modifier = Modifier.fillMaxWidth()
                            )
                        }
                    }
                }

                // #26 Western Tropical, Hellenistic 7-Lots, Sect & Tajika 16-Yogas
                if (shouldShowTool("western_hellenistic")) {
                    item(key = "tool_western_hellenistic") {
                        SpecialistModuleCollapsibleWrapper(
                            toolId = "western_hellenistic",
                            isCompactMode = isCompactAccordionMode,
                            onAskGoogleAi = triggerModuleAi,
                            parsed = parsed,
                            modifier = Modifier.fillMaxWidth().widthIn(max = 680.dp)
                        ) {
                            GlobalWesternHellenisticTajikaCard(
                                parsed = parsed,
                                modifier = Modifier.fillMaxWidth()
                            )
                        }
                    }
                }

                // #27 90° Cosmobiology Midpoints, Harmonics & 16 Fixed Stars
                if (shouldShowTool("cosmobiology_stars")) {
                    item(key = "tool_cosmobiology_stars") {
                        SpecialistModuleCollapsibleWrapper(
                            toolId = "cosmobiology_stars",
                            isCompactMode = isCompactAccordionMode,
                            onAskGoogleAi = triggerModuleAi,
                            parsed = parsed,
                            modifier = Modifier.fillMaxWidth().widthIn(max = 680.dp)
                        ) {
                            HarmonicMidpointsAndFixedStarsCard(
                                parsed = parsed,
                                modifier = Modifier.fillMaxWidth()
                            )
                        }
                    }
                }

                // =========================================================================
                // PILLAR VII: TRANSITS_SYNASTRY (#28 to #29) — 36-Guna Synastry & Master PDF
                // =========================================================================
                if (shouldShowPillarBanner(KundaliSectionCategory.TRANSITS_SYNASTRY)) {
                    item(key = "pillar_banner_transits_synastry") {
                        PillarSectionGroupBanner(
                            category = KundaliSectionCategory.TRANSITS_SYNASTRY,
                            isFilteredToThisCategory = selectedCategory == KundaliSectionCategory.TRANSITS_SYNASTRY,
                            onSelectOrResetCategory = {
                                selectedCategory = if (selectedCategory == KundaliSectionCategory.TRANSITS_SYNASTRY) {
                                    KundaliSectionCategory.ALL
                                } else {
                                    KundaliSectionCategory.TRANSITS_SYNASTRY
                                }
                            },
                            modifier = Modifier.fillMaxWidth().widthIn(max = 680.dp)
                        )
                    }
                }

                // #28 Dual-Chart 36-Point Ashtakoota Synastry & Matching
                if (shouldShowTool("ashtakoota_synastry")) {
                    item(key = "tool_ashtakoota_synastry") {
                        val combinedLocalProfiles = remember(birthProfiles, savedHoroscopes) {
                            val fromProfiles = birthProfiles.map { p ->
                                SavedHoroscopeEntity(
                                    id = p.id + 100_000L,
                                    title = "${p.name} (${p.relationshipTag} • ${p.place})",
                                    date = p.date,
                                    time = p.time,
                                    latitude = p.latitude,
                                    longitude = p.longitude,
                                    timezone = p.timezone,
                                    place = p.place,
                                    rawJsonResponse = p.cachedRawJson,
                                    lagnaName = p.cachedLagnaName,
                                    moonRasiName = p.cachedMoonRasi,
                                    nakshatraName = p.cachedNakshatra,
                                    httpStatusCode = 200,
                                    responseTimeMs = 0L,
                                    personName = p.name,
                                    relationshipTag = p.relationshipTag,
                                    notes = p.notes,
                                    isFavorite = p.isFavorite
                                )
                            }
                            (fromProfiles + savedHoroscopes).distinctBy { "${it.date}_${it.time}_${it.place.lowercase()}" }
                        }
                        SpecialistModuleCollapsibleWrapper(
                            toolId = "ashtakoota_synastry",
                            isCompactMode = isCompactAccordionMode,
                            onAskGoogleAi = triggerModuleAi,
                            parsed = parsed,
                            modifier = Modifier.fillMaxWidth().widthIn(max = 680.dp)
                        ) {
                            AshtakootaKundliMatchingCard(
                                parsed = parsed,
                                savedHoroscopes = combinedLocalProfiles,
                                cloudCharts = cloudCharts,
                                partnerSynastryState = partnerSynastryState,
                                onCalculatePartnerApi = onCalculatePartnerApi,
                                modifier = Modifier.fillMaxWidth()
                            )
                        }
                    }
                }

                // #29 3-Page Printable Master PDF Horoscope & All-29-Engine Synthesis
                if (shouldShowTool("pdf_dossier")) {
                    item(key = "tool_pdf_dossier") {
                        SpecialistModuleCollapsibleWrapper(
                            toolId = "pdf_dossier",
                            isCompactMode = isCompactAccordionMode,
                            onAskGoogleAi = triggerModuleAi,
                            parsed = parsed,
                            modifier = Modifier.fillMaxWidth().widthIn(max = 680.dp)
                        ) {
                            GlobalReportExportCard(
                                nativeName = formState.name.ifBlank { "My Birth Chart" },
                                parsed = parsed,
                                aiSummary = aiSummary,
                                modifier = Modifier.fillMaxWidth()
                            )
                        }
                    }
                }

                // #30 Brihat Parashara Hora Shastra (BPHS) Trilingual Grantha Database (संस्कृत • हिन्दी • English)
                if (hasMatchedBphs && shouldShowTool("bphs_grantha_codex")) {
                    item(key = "tool_bphs_grantha_codex") {
                        SpecialistModuleCollapsibleWrapper(
                            toolId = "bphs_grantha_codex",
                            isCompactMode = isCompactAccordionMode,
                            onAskGoogleAi = triggerModuleAi,
                            parsed = parsed,
                            modifier = Modifier.fillMaxWidth().widthIn(max = 680.dp)
                        ) {
                            BphsGranthaExplorerCard(
                                verses = bphsVerses,
                                parsed = parsed,
                                onToggleBookmark = onToggleBphsBookmark,
                                onAskGoogleAi = triggerModuleAi,
                                modifier = Modifier.fillMaxWidth()
                            )
                        }
                    }
                }

                // #31 Brihat Samhita Shastra (Varahamihira) Trilingual Grantha Database (संस्कृत • हिन्दी • English)
                if (hasMatchedBrihatSamhita && shouldShowTool("brihat_samhita_codex")) {
                    item(key = "tool_brihat_samhita_codex") {
                        SpecialistModuleCollapsibleWrapper(
                            toolId = "brihat_samhita_codex",
                            isCompactMode = isCompactAccordionMode,
                            onAskGoogleAi = triggerModuleAi,
                            parsed = parsed,
                            modifier = Modifier.fillMaxWidth().widthIn(max = 680.dp)
                        ) {
                            BrihatSamhitaExplorerCard(
                                verses = brihatSamhitaVerses,
                                parsed = parsed,
                                onToggleBookmark = onToggleBrihatSamhitaBookmark,
                                onAskGoogleAi = triggerModuleAi,
                                modifier = Modifier.fillMaxWidth()
                            )
                        }
                    }
                }

                // #32 Phaladipika (Mantreshvara: On Strength, Livelihood & Yogas) Trilingual Grantha Database (संस्कृत • हिन्दी • English)
                if (hasMatchedPhaladeepika && shouldShowTool("phaladeepika_codex")) {
                    item(key = "tool_phaladeepika_codex") {
                        SpecialistModuleCollapsibleWrapper(
                            toolId = "phaladeepika_codex",
                            isCompactMode = isCompactAccordionMode,
                            onAskGoogleAi = triggerModuleAi,
                            parsed = parsed,
                            modifier = Modifier.fillMaxWidth().widthIn(max = 680.dp)
                        ) {
                            PhaladeepikaExplorerCard(
                                verses = phaladeepikaVerses,
                                parsed = parsed,
                                onToggleBookmark = onTogglePhaladeepikaBookmark,
                                onAskGoogleAi = triggerModuleAi,
                                modifier = Modifier.fillMaxWidth()
                            )
                        }
                    }
                }

                // #33 Saravali (Kalyanavarma: Great Compendium of Conjunctions) Trilingual Grantha Database (संस्कृत • हिन्दी • English)
                if (hasMatchedSaravali && shouldShowTool("saravali_codex")) {
                    item(key = "tool_saravali_codex") {
                        SpecialistModuleCollapsibleWrapper(
                            toolId = "saravali_codex",
                            isCompactMode = isCompactAccordionMode,
                            onAskGoogleAi = triggerModuleAi,
                            parsed = parsed,
                            modifier = Modifier.fillMaxWidth().widthIn(max = 680.dp)
                        ) {
                            SaravaliExplorerCard(
                                verses = saravaliVerses,
                                parsed = parsed,
                                onToggleBookmark = onToggleSaravaliBookmark,
                                onAskGoogleAi = triggerModuleAi,
                                modifier = Modifier.fillMaxWidth()
                            )
                        }
                    }
                }

                // #34 Jataka Parijata (Vaidyanatha: Houses, Royal Yogas, Longevity & Kalachakra) Trilingual Grantha Database (संस्कृत • हिन्दी • English)
                if (hasMatchedJatakaParijata && shouldShowTool("jataka_parijata_codex")) {
                    item(key = "tool_jataka_parijata_codex") {
                        SpecialistModuleCollapsibleWrapper(
                            toolId = "jataka_parijata_codex",
                            isCompactMode = isCompactAccordionMode,
                            onAskGoogleAi = triggerModuleAi,
                            parsed = parsed,
                            modifier = Modifier.fillMaxWidth().widthIn(max = 680.dp)
                        ) {
                            JatakaParijataExplorerCard(
                                verses = jatakaParijataVerses,
                                parsed = parsed,
                                onToggleBookmark = onToggleJatakaParijataBookmark,
                                onAskGoogleAi = triggerModuleAi,
                                modifier = Modifier.fillMaxWidth()
                            )
                        }
                    }
                }

                // #35 Sarvartha Chintamani (Venkatesha Daivajna: House-by-House Results, Longevity & Dashas) Trilingual Grantha Database (संस्कृत • हिन्दी • English)
                if (hasMatchedSarvartha && shouldShowTool("sarvartha_chintamani_codex")) {
                    item(key = "tool_sarvartha_chintamani_codex") {
                        SpecialistModuleCollapsibleWrapper(
                            toolId = "sarvartha_chintamani_codex",
                            isCompactMode = isCompactAccordionMode,
                            onAskGoogleAi = triggerModuleAi,
                            parsed = parsed,
                            modifier = Modifier.fillMaxWidth().widthIn(max = 680.dp)
                        ) {
                            SarvarthaChintamaniExplorerCard(
                                verses = sarvarthaChintamaniVerses,
                                parsed = parsed,
                                onToggleBookmark = onToggleSarvarthaChintamaniBookmark,
                                onAskGoogleAi = triggerModuleAi,
                                modifier = Modifier.fillMaxWidth()
                            )
                        }
                    }
                }

                // #36 Uttara Kalamrita (Mahakavi Kalidasa: Book of Birth Charts & Planet Periods) Trilingual Grantha Database (संस्कृत • हिन्दी • English)
                if (hasMatchedUttaraKalamrita && shouldShowTool("uttara_kalamrita_codex")) {
                    item(key = "tool_uttara_kalamrita_codex") {
                        SpecialistModuleCollapsibleWrapper(
                            toolId = "uttara_kalamrita_codex",
                            isCompactMode = isCompactAccordionMode,
                            onAskGoogleAi = triggerModuleAi,
                            parsed = parsed,
                            modifier = Modifier.fillMaxWidth().widthIn(max = 680.dp)
                        ) {
                            UttaraKalamritaExplorerCard(
                                verses = uttaraKalamritaVerses,
                                parsed = parsed,
                                onToggleBookmark = onToggleUttaraKalamritaBookmark,
                                onAskGoogleAi = triggerModuleAi,
                                modifier = Modifier.fillMaxWidth()
                            )
                        }
                    }
                }

                // #37 Jataka Tattva (Pandit Mahadeva Pathaka: Book on Birth Charts in Short Sutras) Trilingual Grantha Database (संस्कृत • हिन्दी • English)
                if (hasMatchedJatakaTattva && shouldShowTool("jataka_tattva_codex")) {
                    item(key = "tool_jataka_tattva_codex") {
                        SpecialistModuleCollapsibleWrapper(
                            toolId = "jataka_tattva_codex",
                            isCompactMode = isCompactAccordionMode,
                            onAskGoogleAi = triggerModuleAi,
                            parsed = parsed,
                            modifier = Modifier.fillMaxWidth().widthIn(max = 680.dp)
                        ) {
                            JatakaTattvaExplorerCard(
                                verses = jatakaTattvaVerses,
                                parsed = parsed,
                                onToggleBookmark = onToggleJatakaTattvaBookmark,
                                onAskGoogleAi = triggerModuleAi,
                                modifier = Modifier.fillMaxWidth()
                            )
                        }
                    }
                }

                // #38 Hora Sara (Acharya Prithuyashas: Book on Birth Astrology) Trilingual Grantha Database (संस्कृत • हिन्दी • English)
                if (hasMatchedHoraSara && shouldShowTool("hora_sara_codex")) {
                    item(key = "tool_hora_sara_codex") {
                        SpecialistModuleCollapsibleWrapper(
                            toolId = "hora_sara_codex",
                            isCompactMode = isCompactAccordionMode,
                            onAskGoogleAi = triggerModuleAi,
                            parsed = parsed,
                            modifier = Modifier.fillMaxWidth().widthIn(max = 680.dp)
                        ) {
                            HoraSaraExplorerCard(
                                verses = horaSaraVerses,
                                parsed = parsed,
                                onToggleBookmark = onToggleHoraSaraBookmark,
                                onAskGoogleAi = triggerModuleAi,
                                modifier = Modifier.fillMaxWidth()
                            )
                        }
                    }
                }

                // #39..#64 Canonical Shastras (only render Granthas with >= 1 verse matched to this birth chart)
                CanonicalGranthaSpec.entries.forEach { spec ->
                    val hasMatchedInGrantha = spec.granthaCode in matchedDecaGranthaCodes
                    if (hasMatchedInGrantha && shouldShowTool(spec.toolId)) {
                        item(key = "tool_${spec.toolId}") {
                            SpecialistModuleCollapsibleWrapper(
                                toolId = spec.toolId,
                                isCompactMode = isCompactAccordionMode,
                                onAskGoogleAi = triggerModuleAi,
                                parsed = parsed,
                                modifier = Modifier.fillMaxWidth().widthIn(max = 680.dp)
                            ) {
                                CanonicalShastraExplorerCard(
                                    granthaSpec = spec,
                                    verses = decaShastraVerses,
                                    parsed = parsed,
                                    onToggleBookmark = onToggleDecaShastraBookmark,
                                    onAskGoogleAi = triggerModuleAi,
                                    modifier = Modifier.fillMaxWidth()
                                )
                            }
                        }
                    }
                }

                // Unobtrusive Trust Disclaimer at the bottom of the Chart screen
                item(key = "chart_trust_disclaimer") {
                    TrustDisclaimerBanner(
                        modifier = Modifier
                            .fillMaxWidth()
                            .widthIn(max = 680.dp)
                            .padding(top = 6.dp, bottom = 12.dp)
                    )
                }
            }
        }
    }
}

@OptIn(ExperimentalLayoutApi::class)
@Composable
private fun SelectedRasiInspectorCard(
    rasi: RasiInfo,
    houseNumber: Int,
    occupants: List<GrahaPosition>,
    division: VargaDivision,
    planetMetrics: Map<String, PlanetProfessionalMetrics> = emptyMap(),
    modifier: Modifier = Modifier
) {
    val terminologyMode = LocalTerminologyMode.current
    val houseTitle = when (terminologyMode) {
        TerminologyMode.BILINGUAL -> "${sanskritBhavaName(houseNumber)} • H$houseNumber"
        TerminologyMode.VEDIC_SANSKRIT -> sanskritBhavaName(houseNumber)
        TerminologyMode.GLOBAL_ENGLISH -> englishHouseDomain(houseNumber)
    }
    val houseKarakatva = englishHouseDomain(houseNumber)

    Card(
        modifier = modifier.border(
            1.dp,
            MaterialTheme.colorScheme.primary.copy(alpha = 0.4f),
            RoundedCornerShape(18.dp)
        ),
        shape = RoundedCornerShape(18.dp),
        colors = CardDefaults.cardColors(
            containerColor = MaterialTheme.colorScheme.surfaceVariant
        )
    ) {
        Column(
            modifier = Modifier.padding(16.dp),
            verticalArrangement = Arrangement.spacedBy(10.dp)
        ) {
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.SpaceBetween,
                verticalAlignment = Alignment.CenterVertically
            ) {
                Row(verticalAlignment = Alignment.CenterVertically) {
                    Surface(
                        color = MaterialTheme.colorScheme.primaryContainer,
                        shape = RoundedCornerShape(10.dp)
                    ) {
                        Text(
                            text = "${rasi.symbol} H$houseNumber",
                            style = MaterialTheme.typography.titleMedium,
                            color = MaterialTheme.colorScheme.onPrimaryContainer,
                            modifier = Modifier.padding(horizontal = 10.dp, vertical = 4.dp)
                        )
                    }
                    Spacer(modifier = Modifier.width(10.dp))
                    Column {
                        Text(
                            text = "${rasi.displayTitle(terminologyMode)} • $houseTitle",
                            style = MaterialTheme.typography.titleMedium,
                            color = MaterialTheme.colorScheme.onSurface
                        )
                        Text(
                            text = "Lord: ${rasi.lord} • Element: ${rasi.element} • ${division.code}",
                            style = MaterialTheme.typography.bodySmall,
                            color = MaterialTheme.colorScheme.onSurfaceVariant
                        )
                        Text(
                            text = "Karakatva: $houseKarakatva",
                            style = MaterialTheme.typography.labelSmall,
                            color = MaterialTheme.colorScheme.secondary
                        )
                    }
                }
            }

            HorizontalDivider(color = MaterialTheme.colorScheme.outline.copy(alpha = 0.35f))

            if (occupants.isEmpty()) {
                Text(
                    text = "No Grahas occupying ${rasi.displayTitle(terminologyMode)} in ${division.label}. Evaluated via Bhava Lord ${rasi.lord}.",
                    style = MaterialTheme.typography.bodyMedium,
                    color = MaterialTheme.colorScheme.onSurfaceVariant
                )
            } else {
                occupants.forEach { g ->
                    val metrics = planetMetrics[g.id]
                    val degProgress = ((g.degreeInSign ?: 15.0).toFloat() / 30f).coerceIn(0.04f, 1f)
                    Column(
                        modifier = Modifier
                            .fillMaxWidth()
                            .clip(RoundedCornerShape(12.dp))
                            .background(
                                Brush.horizontalGradient(
                                    colors = listOf(
                                        MaterialTheme.colorScheme.surface.copy(alpha = 0.85f),
                                        MaterialTheme.colorScheme.surfaceVariant.copy(alpha = 0.65f)
                                    )
                                )
                            )
                            .border(
                                1.dp,
                                MaterialTheme.colorScheme.outline.copy(alpha = 0.25f),
                                RoundedCornerShape(12.dp)
                            )
                            .padding(horizontal = 12.dp, vertical = 9.dp),
                        verticalArrangement = Arrangement.spacedBy(6.dp)
                    ) {
                        Row(
                            modifier = Modifier.fillMaxWidth(),
                            horizontalArrangement = Arrangement.SpaceBetween,
                            verticalAlignment = Alignment.CenterVertically
                        ) {
                            Row(verticalAlignment = Alignment.CenterVertically, modifier = Modifier.weight(1f)) {
                                Surface(
                                    color = MaterialTheme.colorScheme.primaryContainer,
                                    shape = CircleShape,
                                    modifier = Modifier.size(32.dp)
                                ) {
                                    Box(contentAlignment = Alignment.Center) {
                                        Text(
                                            text = g.symbol,
                                            style = MaterialTheme.typography.titleMedium,
                                            color = MaterialTheme.colorScheme.onPrimaryContainer
                                        )
                                    }
                                }
                                Spacer(modifier = Modifier.width(10.dp))
                                Column {
                                    val retroBadge = if (g.isRetrograde && g.id !in setOf("rahu", "ketu")) " (R)" else ""
                                    val karakaBadge = if (g.karaka.isNotBlank()) " [${g.karaka}]" else ""
                                    Text(
                                        text = "${g.displayTitle(terminologyMode)}$retroBadge$karakaBadge",
                                        style = MaterialTheme.typography.titleSmall,
                                        color = MaterialTheme.colorScheme.onSurface
                                    )
                                    if (g.nakshatra != "—") {
                                        Text(
                                            text = "Nakshatra: ${g.nakshatra}${g.pada?.let { " • Pada $it" } ?: ""} (${g.nakshatraLord}) • D-9: ${g.navamsaRasi.sanskritName}",
                                            style = MaterialTheme.typography.bodySmall,
                                            color = MaterialTheme.colorScheme.onSurfaceVariant
                                        )
                                    } else {
                                        Text(
                                            text = "D-9 Navamsa: ${g.navamsaRasi.sanskritName}",
                                            style = MaterialTheme.typography.bodySmall,
                                            color = MaterialTheme.colorScheme.onSurfaceVariant
                                        )
                                    }
                                }
                            }
                            Column(horizontalAlignment = Alignment.End) {
                                Text(
                                    text = g.formattedDegree,
                                    fontFamily = JetBrainsMonoFontFamily,
                                    style = MaterialTheme.typography.labelMedium,
                                    color = MaterialTheme.colorScheme.primary
                                )
                                if (g.dignity.isNotBlank()) {
                                    Text(
                                        text = g.dignity,
                                        style = MaterialTheme.typography.bodySmall,
                                        color = MaterialTheme.colorScheme.secondary
                                    )
                                }
                            }
                        }

                        if (g.degreeInSign != null) {
                            LinearProgressIndicator(
                                progress = { degProgress },
                                modifier = Modifier
                                    .fillMaxWidth()
                                    .height(4.dp)
                                    .clip(RoundedCornerShape(50)),
                                color = MaterialTheme.colorScheme.primary,
                                trackColor = MaterialTheme.colorScheme.outline.copy(alpha = 0.2f)
                            )
                        }

                        if (metrics != null || g.isCombust || g.isRetrograde) {
                            FlowRow(
                                horizontalArrangement = Arrangement.spacedBy(6.dp),
                                verticalArrangement = Arrangement.spacedBy(4.dp)
                            ) {
                                if (metrics != null) {
                                    Surface(
                                        color = MaterialTheme.colorScheme.primaryContainer.copy(alpha = 0.65f),
                                        shape = RoundedCornerShape(6.dp)
                                    ) {
                                        Text(
                                            text = "Baladi: ${metrics.baladiAvastha.substringBefore(" (")}",
                                            style = MaterialTheme.typography.labelSmall,
                                            color = MaterialTheme.colorScheme.onPrimaryContainer,
                                            modifier = Modifier.padding(horizontal = 6.dp, vertical = 2.dp)
                                        )
                                    }
                                    Surface(
                                        color = MaterialTheme.colorScheme.secondaryContainer.copy(alpha = 0.65f),
                                        shape = RoundedCornerShape(6.dp)
                                    ) {
                                        Text(
                                            text = "Jagradadi: ${metrics.jagradadiAvastha.substringBefore(" (")}",
                                            style = MaterialTheme.typography.labelSmall,
                                            color = MaterialTheme.colorScheme.onSecondaryContainer,
                                            modifier = Modifier.padding(horizontal = 6.dp, vertical = 2.dp)
                                        )
                                    }
                                    if (metrics.isVargottama) {
                                        Surface(
                                            color = MaterialTheme.colorScheme.primary.copy(alpha = 0.18f),
                                            shape = RoundedCornerShape(6.dp)
                                        ) {
                                            Text(
                                                text = "✦ Vargottama",
                                                style = MaterialTheme.typography.labelSmall,
                                                fontWeight = FontWeight.Bold,
                                                color = MaterialTheme.colorScheme.primary,
                                                modifier = Modifier.padding(horizontal = 6.dp, vertical = 2.dp)
                                            )
                                        }
                                    }
                                    if (metrics.isPushkaraNavamsa) {
                                        Surface(
                                            color = MaterialTheme.colorScheme.secondary.copy(alpha = 0.18f),
                                            shape = RoundedCornerShape(6.dp)
                                        ) {
                                            Text(
                                                text = "◈ Pushkara Navamsa",
                                                style = MaterialTheme.typography.labelSmall,
                                                fontWeight = FontWeight.Bold,
                                                color = MaterialTheme.colorScheme.secondary,
                                                modifier = Modifier.padding(horizontal = 6.dp, vertical = 2.dp)
                                            )
                                        }
                                    }
                                    if (metrics.hasDigbala) {
                                        Surface(
                                            color = MaterialTheme.colorScheme.tertiaryContainer.copy(alpha = 0.7f),
                                            shape = RoundedCornerShape(6.dp)
                                        ) {
                                            Text(
                                                text = "↑ Digbala",
                                                style = MaterialTheme.typography.labelSmall,
                                                color = MaterialTheme.colorScheme.onTertiaryContainer,
                                                modifier = Modifier.padding(horizontal = 6.dp, vertical = 2.dp)
                                            )
                                        }
                                    }
                                    Surface(
                                        color = MaterialTheme.colorScheme.surface,
                                        shape = RoundedCornerShape(6.dp)
                                    ) {
                                        Text(
                                            text = "Shadbala: ${String.format("%.2f", metrics.shadbalaRupas)}R (${metrics.shadbalaPercent}%)",
                                            fontFamily = JetBrainsMonoFontFamily,
                                            style = MaterialTheme.typography.labelSmall,
                                            color = MaterialTheme.colorScheme.onSurface,
                                            modifier = Modifier.padding(horizontal = 6.dp, vertical = 2.dp)
                                        )
                                    }
                                    Surface(
                                        color = MaterialTheme.colorScheme.surface,
                                        shape = RoundedCornerShape(6.dp)
                                    ) {
                                        Text(
                                            text = "KP Sub: ${metrics.kpSubLord}",
                                            style = MaterialTheme.typography.labelSmall,
                                            color = MaterialTheme.colorScheme.onSurfaceVariant,
                                            modifier = Modifier.padding(horizontal = 6.dp, vertical = 2.dp)
                                        )
                                    }
                                }
                                if (g.isCombust) {
                                    Surface(
                                        color = MaterialTheme.colorScheme.errorContainer,
                                        shape = RoundedCornerShape(6.dp)
                                    ) {
                                        Text(
                                            text = "☄ Combust (Astangata)",
                                            style = MaterialTheme.typography.labelSmall,
                                            color = MaterialTheme.colorScheme.onErrorContainer,
                                            modifier = Modifier.padding(horizontal = 6.dp, vertical = 2.dp)
                                        )
                                    }
                                }
                                if (g.isRetrograde && g.id !in setOf("rahu", "ketu")) {
                                    Surface(
                                        color = MaterialTheme.colorScheme.secondaryContainer,
                                        shape = RoundedCornerShape(6.dp)
                                    ) {
                                        Text(
                                            text = "℞ Vakri (Retrograde)",
                                            style = MaterialTheme.typography.labelSmall,
                                            color = MaterialTheme.colorScheme.onSecondaryContainer,
                                            modifier = Modifier.padding(horizontal = 6.dp, vertical = 2.dp)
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

@OptIn(ExperimentalLayoutApi::class)
@Composable
private fun PanchangaSummaryCard(
    panchanga: PanchangaSummary,
    parsed: ParsedHoroscope,
    modifier: Modifier = Modifier
) {
    val terminologyMode = LocalTerminologyMode.current
    val items = when (terminologyMode) {
        TerminologyMode.GLOBAL_ENGLISH -> listOf(
            Triple("☉", "Ascendant (1st House)", "${parsed.lagnaRasi.englishName} (${parsed.lagnaDegreeFormatted})"),
            Triple("☽", "Moon Sign", panchanga.rasiOfMoon),
            Triple("✦", "Lunar Constellation", panchanga.nakshatra),
            Triple("📅", "Solar Weekday", panchanga.vara),
            Triple("🌓", "Lunar Phase (Tithi)", panchanga.tithi),
            Triple("☸", "Luni-Solar Angle (Yoga)", panchanga.yoga),
            Triple("⚡", "Half-Lunar Day (Karana)", panchanga.karana),
            Triple("🧭", "Sidereal Ayanamsa", panchanga.ayanamsa)
        )
        TerminologyMode.VEDIC_SANSKRIT -> listOf(
            Triple("☉", "Udaya Lagna", "${parsed.lagnaRasi.sanskritName} (${parsed.lagnaDegreeFormatted})"),
            Triple("☽", "Chandra Rasi", panchanga.rasiOfMoon),
            Triple("✦", "Janma Nakshatra", panchanga.nakshatra),
            Triple("📅", "Vasara (Vara)", panchanga.vara),
            Triple("🌓", "Tithi", panchanga.tithi),
            Triple("☸", "Nitya Yoga", panchanga.yoga),
            Triple("⚡", "Karana", panchanga.karana),
            Triple("🧭", "Chitrapaksha Ayanamsa", panchanga.ayanamsa)
        )
        TerminologyMode.BILINGUAL -> listOf(
            Triple("☉", "Udaya Lagna (Ascendant)", "${parsed.lagnaRasi.sanskritName} / ${parsed.lagnaRasi.englishName} (${parsed.lagnaDegreeFormatted})"),
            Triple("☽", "Chandra Rasi (Moon Sign)", panchanga.rasiOfMoon),
            Triple("✦", "Janma Nakshatra (Birth Star)", panchanga.nakshatra),
            Triple("📅", "Vara (Weekday)", panchanga.vara),
            Triple("🌓", "Tithi (Lunar Day)", panchanga.tithi),
            Triple("☸", "Nitya Yoga", panchanga.yoga),
            Triple("⚡", "Karana (Half-Tithi)", panchanga.karana),
            Triple("🧭", "Ayanamsa (Sidereal Offset)", panchanga.ayanamsa)
        )
    }

    Card(
        modifier = modifier
            .shadow(
                elevation = 10.dp,
                shape = RoundedCornerShape(20.dp),
                ambientColor = MaterialTheme.colorScheme.primary,
                spotColor = MaterialTheme.colorScheme.secondary
            )
            .border(
                width = 1.2.dp,
                brush = Brush.linearGradient(
                    colors = listOf(
                        MaterialTheme.colorScheme.primary.copy(alpha = 0.65f),
                        MaterialTheme.colorScheme.secondary.copy(alpha = 0.45f)
                    )
                ),
                shape = RoundedCornerShape(20.dp)
            ),
        shape = RoundedCornerShape(20.dp),
        colors = CardDefaults.cardColors(
            containerColor = MaterialTheme.colorScheme.surfaceVariant
        )
    ) {
        Column(
            modifier = Modifier
                .fillMaxWidth()
                .background(
                    Brush.verticalGradient(
                        colors = listOf(
                            MaterialTheme.colorScheme.primaryContainer.copy(alpha = 0.25f),
                            MaterialTheme.colorScheme.surfaceVariant
                        )
                    )
                )
                .padding(16.dp),
            verticalArrangement = Arrangement.spacedBy(12.dp)
        ) {
            Text(
                text = "Panchanga & Astral Natal Summary",
                style = MaterialTheme.typography.titleLarge,
                color = MaterialTheme.colorScheme.primary
            )

            FlowRow(
                modifier = Modifier.fillMaxWidth(),
                maxItemsInEachRow = 2,
                horizontalArrangement = Arrangement.spacedBy(10.dp),
                verticalArrangement = Arrangement.spacedBy(10.dp)
            ) {
                items.forEach { (glyph, label, value) ->
                    Surface(
                        modifier = Modifier
                            .weight(1f)
                            .border(
                                1.dp,
                                MaterialTheme.colorScheme.outline.copy(alpha = 0.3f),
                                RoundedCornerShape(14.dp)
                            ),
                        color = MaterialTheme.colorScheme.surface.copy(alpha = 0.9f),
                        shape = RoundedCornerShape(14.dp)
                    ) {
                        Row(
                            modifier = Modifier.padding(12.dp),
                            verticalAlignment = Alignment.CenterVertically,
                            horizontalArrangement = Arrangement.spacedBy(10.dp)
                        ) {
                            Surface(
                                color = MaterialTheme.colorScheme.primaryContainer.copy(alpha = 0.65f),
                                shape = CircleShape,
                                modifier = Modifier.size(34.dp)
                            ) {
                                Box(contentAlignment = Alignment.Center) {
                                    Text(
                                        text = glyph,
                                        style = MaterialTheme.typography.titleSmall,
                                        color = MaterialTheme.colorScheme.primary
                                    )
                                }
                            }
                            Column(modifier = Modifier.weight(1f)) {
                                Text(
                                    text = label,
                                    style = MaterialTheme.typography.bodySmall,
                                    color = MaterialTheme.colorScheme.onSurfaceVariant
                                )
                                Spacer(modifier = Modifier.height(2.dp))
                                Text(
                                    text = value,
                                    style = MaterialTheme.typography.titleSmall,
                                    fontWeight = FontWeight.SemiBold,
                                    color = MaterialTheme.colorScheme.onSurface
                                )
                            }
                        }
                    }
                }
            }
        }
    }
}
