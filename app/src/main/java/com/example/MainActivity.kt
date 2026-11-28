package com.example

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.BackHandler
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.BoxWithConstraints
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.WindowInsets
import androidx.compose.foundation.layout.fillMaxHeight
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.safeDrawing
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.statusBarsPadding
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.AccountBalance
import androidx.compose.material.icons.filled.AutoAwesome
import androidx.compose.material.icons.filled.BarChart
import androidx.compose.material.icons.filled.Bookmarks
import androidx.compose.material.icons.filled.DarkMode
import androidx.compose.material.icons.filled.Dashboard
import androidx.compose.material.icons.filled.DataObject
import androidx.compose.material.icons.filled.Description
import androidx.compose.material.icons.filled.FactCheck
import androidx.compose.material.icons.filled.GridView
import androidx.compose.material.icons.filled.LightMode
import androidx.compose.material.icons.filled.LocalLibrary
import androidx.compose.material.icons.automirrored.filled.MenuBook
import androidx.compose.material.icons.automirrored.outlined.MenuBook
import androidx.compose.material.icons.filled.LocationOn
import androidx.compose.material.icons.filled.Person
import androidx.compose.material.icons.filled.Psychology
import androidx.compose.material.icons.filled.Schedule
import androidx.compose.material.icons.filled.Translate
import androidx.compose.material.icons.outlined.AccountBalance
import androidx.compose.material.icons.outlined.AutoAwesome
import androidx.compose.material.icons.outlined.BarChart
import androidx.compose.material.icons.outlined.Bookmarks
import androidx.compose.material.icons.outlined.Dashboard
import androidx.compose.material.icons.outlined.DataObject
import androidx.compose.material.icons.outlined.FactCheck
import androidx.compose.material.icons.outlined.GridView
import androidx.compose.material.icons.outlined.LocalLibrary
import androidx.compose.material.icons.outlined.Psychology
import androidx.compose.material.icons.outlined.Schedule
import androidx.compose.material3.Badge
import androidx.compose.material3.BadgedBox
import androidx.compose.material3.DropdownMenu
import androidx.compose.material3.DropdownMenuItem
import androidx.compose.material3.HorizontalDivider
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.NavigationBar
import androidx.compose.material3.NavigationBarItem
import androidx.compose.material3.NavigationRail
import androidx.compose.material3.NavigationRailItem
import androidx.compose.material3.Scaffold
import androidx.compose.material3.SnackbarHost
import androidx.compose.material3.SnackbarHostState
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.CompositionLocalProvider
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.rememberCoroutineScope
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.lifecycle.ViewModelProvider.AndroidViewModelFactory.Companion.APPLICATION_KEY
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import androidx.lifecycle.viewmodel.compose.viewModel
import androidx.lifecycle.viewmodel.initializer
import androidx.lifecycle.viewmodel.viewModelFactory
import com.example.data.firebase.configureAppCheck
import com.example.data.local.AppDatabase
import com.example.data.local.BirthChartProfileEntity
import com.example.data.model.CityPreset
import com.example.data.model.DEFAULT_CITY_PRESETS
import com.example.data.model.LocalTerminologyMode
import com.example.data.model.TerminologyMode
import com.example.data.network.JagannathaHoraApi
import com.example.data.registry.RegistryDestinationTarget
import com.example.ui.coverage.AvHoraDataCoverageScreen
import com.example.ui.dashboard.AvHoraDashboardScreen
import com.example.ui.interpretation.AvHoraInterpretationWorkspaceScreen
import com.example.ui.library.AvHoraClassicalLibraryScreen
import com.example.ui.traditions.AvHoraTraditionWorkspaceScreen
import com.example.data.repository.CloudHoroscopeRepository
import com.example.data.repository.HoroscopeRepository
import androidx.credentials.CredentialManager
import androidx.compose.ui.platform.LocalContext
import com.example.data.auth.AuthSessionState
import com.example.data.auth.ProtectedFeatureAction
import com.example.ui.components.CelestialBannerCanvas
import com.example.ui.components.CosmicStarfieldNebulaBackground
import com.example.ui.components.UnlockAiSignInDialog
import com.example.ui.components.UserAccountChip
import com.example.ui.components.authStateFlow
import com.example.ui.components.onGoogleSignInClicked
import com.example.ui.screens.AiJyotishScreen
import com.example.ui.screens.ApiExplorerScreen
import com.example.ui.screens.GrahasScreen
import com.example.ui.screens.HomeScreen
import com.example.ui.screens.KundaliScreen
import com.example.ui.screens.LifeInsightsScreen
import com.example.ui.screens.PrecisionChakraLabScreen
import com.example.ui.screens.ReportsScreen
import com.example.ui.screens.SavedChartsScreen
import com.example.ui.screens.TimeMachineScreen
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.unit.sp
import com.example.ui.screens.VargaChartsScreen
import com.example.ui.designsystem.AvHoraAdaptiveScaffold
import com.example.ui.designsystem.AvHoraEditorialHeaderContainer
import com.example.ui.designsystem.AvHoraNavDestinationItem
import com.example.ui.designsystem.AvHoraTheme
import com.example.ui.designsystem.AvHoraViewportClass
import com.example.ui.theme.EditorialSerifFontFamily
import com.example.ui.theme.MyApplicationTheme
import com.example.ui.theme.PlusJakartaFontFamily
import com.example.ui.theme.SpaceGroteskFontFamily
import com.example.ui.viewmodel.AiPreferredLanguage
import com.example.ui.viewmodel.AiReadingUiState
import com.example.ui.viewmodel.AppDestination
import com.example.ui.viewmodel.CloudChartsUiState
import com.example.ui.viewmodel.HoroscopeUiState
import com.example.ui.viewmodel.HoroscopeViewModel
import com.example.ui.viewmodel.KundaliChartStyle
import com.google.firebase.Firebase
import com.google.firebase.auth.FirebaseAuth
import com.google.firebase.auth.FirebaseUser
import com.google.firebase.auth.auth
import com.google.firebase.firestore.FirebaseFirestore
import kotlinx.coroutines.launch

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        // STEP 1: Configure App Check with launch intent before any UI, ViewModels, or Firebase operations
        configureAppCheck(this, intent)

        enableEdgeToEdge()

        setContent {
            var isDarkTheme by remember { mutableStateOf(true) }
            MyApplicationTheme(darkTheme = isDarkTheme) {
                AppNavigation(
                    isDarkTheme = isDarkTheme,
                    onToggleTheme = { isDarkTheme = !isDarkTheme }
                )
            }
        }
    }
}

@Composable
fun AppNavigation(
    isDarkTheme: Boolean,
    onToggleTheme: () -> Unit,
    auth: FirebaseAuth = Firebase.auth
) {
    val currentUser by auth.authStateFlow().collectAsStateWithLifecycle(initialValue = auth.currentUser)

    // Single persistent ViewModel across Guest <-> Authenticated <-> Guest transitions so
    // birth details, calculated charts, and active screen state are NEVER lost on sign-in or sign-out.
    val viewModel: HoroscopeViewModel = viewModel(
        key = "av_hora_persistent_vm",
        factory = viewModelFactory {
            initializer {
                val app = checkNotNull(this[APPLICATION_KEY]) {
                    "APPLICATION_KEY missing from CreationExtras"
                }
                val databaseId = app.getString(R.string.firestore_database_id)
                val firestore = FirebaseFirestore.getInstance(databaseId)
                val cloudRepository = CloudHoroscopeRepository(firestore)
                val localDatabase = AppDatabase.getInstance(app)
                val api = JagannathaHoraApi.create()
                val localRepository = HoroscopeRepository(api, localDatabase.horoscopeDao())
                HoroscopeViewModel(
                    repository = localRepository,
                    cloudRepository = cloudRepository,
                    initialUserId = auth.currentUser?.uid,
                    initialUserName = auth.currentUser?.displayName
                )
            }
        }
    )

    LaunchedEffect(currentUser) {
        viewModel.onAuthUserUpdated(currentUser)
    }

    JagannathaHoraApp(
        user = currentUser,
        viewModel = viewModel,
        isDarkTheme = isDarkTheme,
        onToggleTheme = onToggleTheme,
        onRequestSignIn = { viewModel.openOptionalSignInDialog() },
        onSignOutComplete = { viewModel.onUserSignedOut() }
    )
}

private data class NavTabItem(
    val destination: AppDestination,
    val labelRes: Int,
    val selectedIcon: ImageVector,
    val unselectedIcon: ImageVector,
    val testTag: String
)

private val NAV_ITEMS = listOf(
    NavTabItem(
        destination = AppDestination.KUNDALI,
        labelRes = R.string.nav_kundali,
        selectedIcon = Icons.Filled.GridView,
        unselectedIcon = Icons.Outlined.GridView,
        testTag = "nav_tab_kundali"
    ),
    NavTabItem(
        destination = AppDestination.LIFE_INSIGHTS,
        labelRes = R.string.nav_life_insights,
        selectedIcon = Icons.Filled.AutoAwesome,
        unselectedIcon = Icons.Outlined.AutoAwesome,
        testTag = "nav_tab_life_insights"
    ),
    NavTabItem(
        destination = AppDestination.AI_JYOTISH,
        labelRes = R.string.nav_ai,
        selectedIcon = Icons.Filled.Translate,
        unselectedIcon = Icons.Filled.Translate,
        testTag = "nav_tab_ai"
    )
)

@Composable
fun JagannathaHoraApp(
    user: FirebaseUser?,
    viewModel: HoroscopeViewModel,
    isDarkTheme: Boolean,
    onToggleTheme: () -> Unit,
    onRequestSignIn: () -> Unit = {},
    onSignOutComplete: () -> Unit = {}
) {
    val context = LocalContext.current
    val credentialManager = remember(context) { CredentialManager.create(context) }

    val formState by viewModel.formState.collectAsStateWithLifecycle()
    val uiState by viewModel.uiState.collectAsStateWithLifecycle()
    val authSessionState by viewModel.authSessionState.collectAsStateWithLifecycle()
    val authDialogState by viewModel.authDialogState.collectAsStateWithLifecycle()
    val structuredReadingState by viewModel.structuredReadingState.collectAsStateWithLifecycle()
    val streamConsultationState by viewModel.streamConsultationState.collectAsStateWithLifecycle()
    val selectedInterpretationTraditionId by viewModel.selectedInterpretationTraditionId.collectAsStateWithLifecycle()
    val selectedInterpretationTopic by viewModel.selectedInterpretationTopic.collectAsStateWithLifecycle()
    val evidenceInterpretationState by viewModel.evidenceInterpretationState.collectAsStateWithLifecycle()
    val aiPreferredLanguage by viewModel.aiPreferredLanguage.collectAsStateWithLifecycle()
    val currentDestination by viewModel.currentDestination.collectAsStateWithLifecycle()
    val chartStyle by viewModel.chartStyle.collectAsStateWithLifecycle()
    val selectedDivision by viewModel.selectedDivision.collectAsStateWithLifecycle()
    val selectedRasiNumber by viewModel.selectedRasiNumber.collectAsStateWithLifecycle()
    val terminologyMode by viewModel.terminologyMode.collectAsStateWithLifecycle()
    val birthProfiles by viewModel.birthProfiles.collectAsStateWithLifecycle()
    val activeProfileId by viewModel.activeProfileId.collectAsStateWithLifecycle()
    val savedHoroscopes by viewModel.savedHoroscopes.collectAsStateWithLifecycle()
    val bphsVerses by viewModel.bphsVerses.collectAsStateWithLifecycle()
    val brihatSamhitaVerses by viewModel.brihatSamhitaVerses.collectAsStateWithLifecycle()
    val phaladeepikaVerses by viewModel.phaladeepikaVerses.collectAsStateWithLifecycle()
    val saravaliVerses by viewModel.saravaliVerses.collectAsStateWithLifecycle()
    val jatakaParijataVerses by viewModel.jatakaParijataVerses.collectAsStateWithLifecycle()
    val sarvarthaChintamaniVerses by viewModel.sarvarthaChintamaniVerses.collectAsStateWithLifecycle()
    val uttaraKalamritaVerses by viewModel.uttaraKalamritaVerses.collectAsStateWithLifecycle()
    val jatakaTattvaVerses by viewModel.jatakaTattvaVerses.collectAsStateWithLifecycle()
    val horaSaraVerses by viewModel.horaSaraVerses.collectAsStateWithLifecycle()
    val decaShastraVerses by viewModel.decaShastraVerses.collectAsStateWithLifecycle()
    val cloudChartsState by viewModel.cloudChartsState.collectAsStateWithLifecycle()
    val partnerSynastryState by viewModel.partnerSynastryState.collectAsStateWithLifecycle()
    val snackbarMessage by viewModel.snackbarMessage.collectAsStateWithLifecycle()
    val requestedOpenBirthForm by viewModel.requestedOpenBirthForm.collectAsStateWithLifecycle()
    val requestedFocusedToolId by viewModel.requestedFocusedToolId.collectAsStateWithLifecycle()
    val requestedLifeInsightsSection by viewModel.requestedLifeInsightsSection.collectAsStateWithLifecycle()
    val requestedCitationId by viewModel.requestedCitationId.collectAsStateWithLifecycle()

    val snackbarHostState = remember { SnackbarHostState() }
    val coroutineScope = rememberCoroutineScope()

    val cloudChartsList = (cloudChartsState as? CloudChartsUiState.Success)?.charts.orEmpty()
    val currentAiSummary = (evidenceInterpretationState as? AiReadingUiState.Success)?.data?.executiveSummary
        ?: (structuredReadingState as? AiReadingUiState.Success)?.data?.toPlainSummary()
        ?: (streamConsultationState as? AiReadingUiState.Success)?.data

    val hasCalculatedChart = uiState is HoroscopeUiState.Success

    // Contextual "Unlock AI Intelligence" modal — shown ONLY when a guest explicitly triggers
    // an AI intelligence or Cloud Firestore feature (or when an active session expires).
    UnlockAiSignInDialog(
        dialogState = authDialogState,
        sessionState = authSessionState,
        onToggleAiConsent = viewModel::setAiDataConsent,
        onContinueWithGoogle = {
            viewModel.onContextualSignInStarted()
            onGoogleSignInClicked(
                context = context,
                credentialManager = credentialManager,
                onAuthSuccess = {
                    viewModel.onContextualSignInSuccess(Firebase.auth.currentUser)
                },
                onAuthError = { message ->
                    viewModel.onContextualSignInFailure(message)
                },
                scope = coroutineScope,
                onAuthCancelled = {
                    viewModel.onContextualSignInCancelled()
                }
            )
        },
        onConfirmConsentOnly = viewModel::confirmAiConsentAndResume,
        onDismiss = viewModel::onContextualSignInCancelled
    )

    val defaultBackDestination = AppDestination.HOME
    if (currentDestination != defaultBackDestination) {
        BackHandler {
            viewModel.navigateTo(defaultBackDestination)
        }
    }

    LaunchedEffect(snackbarMessage) {
        snackbarMessage?.let { msg ->
            snackbarHostState.showSnackbar(msg)
            viewModel.clearSnackbar()
        }
    }

    val primaryNavDestinations = listOf(
        AvHoraNavDestinationItem(
            id = AppDestination.HOME.name,
            label = stringResource(R.string.nav_dashboard),
            sectionGroup = "Workspace",
            selectedIcon = Icons.Filled.Dashboard,
            unselectedIcon = Icons.Outlined.Dashboard,
            testTag = "nav_tab_dashboard"
        ),
        AvHoraNavDestinationItem(
            id = AppDestination.KUNDALI.name,
            label = stringResource(R.string.nav_kundali),
            sectionGroup = "Workspace",
            selectedIcon = Icons.Filled.GridView,
            unselectedIcon = Icons.Outlined.GridView,
            testTag = "nav_tab_kundali"
        ),
        AvHoraNavDestinationItem(
            id = AppDestination.LIFE_INSIGHTS.name,
            label = stringResource(R.string.nav_life_insights),
            sectionGroup = "Workspace",
            selectedIcon = Icons.Filled.AutoAwesome,
            unselectedIcon = Icons.Outlined.AutoAwesome,
            testTag = "nav_tab_life_insights"
        ),
        AvHoraNavDestinationItem(
            id = AppDestination.AI_JYOTISH.name,
            label = stringResource(R.string.nav_ai),
            sectionGroup = "Workspace",
            selectedIcon = Icons.Filled.Translate,
            unselectedIcon = Icons.Filled.Translate,
            testTag = "nav_tab_ai"
        )
    )

    val secondaryNavDestinations = listOf(
        AvHoraNavDestinationItem(
            id = AppDestination.GRAHAS.name,
            label = stringResource(R.string.nav_grahas),
            sectionGroup = "Research Archives",
            selectedIcon = Icons.Filled.DataObject,
            unselectedIcon = Icons.Outlined.DataObject,
            testTag = "nav_tab_grahas"
        ),
        AvHoraNavDestinationItem(
            id = AppDestination.VARGA_CHARTS.name,
            label = stringResource(R.string.nav_charts),
            sectionGroup = "Research Archives",
            selectedIcon = Icons.AutoMirrored.Filled.MenuBook,
            unselectedIcon = Icons.AutoMirrored.Outlined.MenuBook,
            testTag = "nav_tab_vargas"
        ),
        AvHoraNavDestinationItem(
            id = AppDestination.PRECISION_LAB.name,
            label = stringResource(R.string.nav_precision_lab),
            sectionGroup = "Research Archives",
            selectedIcon = Icons.Filled.BarChart,
            unselectedIcon = Icons.Outlined.BarChart,
            testTag = "nav_tab_precision_lab"
        ),
        AvHoraNavDestinationItem(
            id = AppDestination.REPORTS.name,
            label = stringResource(R.string.nav_reports),
            sectionGroup = "Research Archives",
            selectedIcon = Icons.Filled.Description,
            unselectedIcon = Icons.Filled.Description,
            testTag = "nav_tab_reports"
        ),
        AvHoraNavDestinationItem(
            id = AppDestination.DATA_COVERAGE.name,
            label = stringResource(R.string.nav_data_coverage),
            sectionGroup = "Research Archives",
            selectedIcon = Icons.Filled.FactCheck,
            unselectedIcon = Icons.Outlined.FactCheck,
            testTag = "nav_tab_data_coverage"
        ),
        AvHoraNavDestinationItem(
            id = AppDestination.TRADITIONS.name,
            label = stringResource(R.string.nav_traditions),
            sectionGroup = "Research Archives",
            selectedIcon = Icons.Filled.AccountBalance,
            unselectedIcon = Icons.Outlined.AccountBalance,
            testTag = "nav_tab_traditions"
        ),
        AvHoraNavDestinationItem(
            id = AppDestination.CLASSICAL_LIBRARY.name,
            label = stringResource(R.string.nav_classical_library),
            sectionGroup = "Research Archives",
            selectedIcon = Icons.Filled.LocalLibrary,
            unselectedIcon = Icons.Outlined.LocalLibrary,
            testTag = "nav_tab_classical_library"
        ),
        AvHoraNavDestinationItem(
            id = AppDestination.SAVED.name,
            label = stringResource(R.string.nav_saved),
            sectionGroup = "Research Archives",
            selectedIcon = Icons.Filled.Bookmarks,
            unselectedIcon = Icons.Outlined.Bookmarks,
            testTag = "nav_tab_saved"
        )
    )

    CompositionLocalProvider(LocalTerminologyMode provides terminologyMode) {
        val activeNavId = when (currentDestination) {
            AppDestination.TIME_MACHINE, AppDestination.API_EXPLORER -> AppDestination.LIFE_INSIGHTS.name
            else -> currentDestination.name
        }

        AvHoraAdaptiveScaffold(
            brandTitle = stringResource(R.string.app_name),
            brandSubtitle = stringResource(R.string.app_subtitle),
            primaryDestinations = primaryNavDestinations,
            secondaryDestinations = secondaryNavDestinations,
            activeDestinationId = activeNavId,
            onSelectDestination = { destId ->
                runCatching { AppDestination.valueOf(destId) }.getOrNull()?.let { viewModel.navigateTo(it) }
            },
            showNavigation = true,
            isDarkTheme = isDarkTheme,
            onToggleTheme = onToggleTheme,
            terminologyLabel = terminologyMode.shortChipLabel,
            onCycleTerminology = viewModel::cycleTerminologyMode,
            snackbarHostState = snackbarHostState,
            backgroundLayer = {
                CosmicStarfieldNebulaBackground(
                    isDarkTheme = isDarkTheme,
                    modifier = Modifier.fillMaxSize()
                )
            },
            topBar = { viewport ->
                val activeProfile = birthProfiles.firstOrNull { it.id == activeProfileId }
                val activeProfileSummary = if (!hasCalculatedChart) {
                    "AV-HORA Research Workspace"
                } else {
                    activeProfile?.let { "${it.relationshipTag}: ${it.name} (${it.place})" }
                        ?: "${formState.name.ifBlank { user?.displayName ?: "My Chart" }} • ${formState.place}"
                }
                CelestialTopHeader(
                    user = user,
                    isDarkTheme = isDarkTheme,
                    terminologyMode = terminologyMode,
                    onCycleTerminologyMode = viewModel::cycleTerminologyMode,
                    chartStyle = chartStyle,
                    onChartStyleChange = viewModel::setChartStyle,
                    activeProfileSummary = activeProfileSummary,
                    birthProfiles = birthProfiles,
                    onLoadBirthProfile = viewModel::loadBirthProfileOffline,
                    onSelectCityPreset = viewModel::applyCityPreset,
                    onOpenSavedProfiles = { viewModel.navigateTo(AppDestination.SAVED) },
                    onOpenChakraLab = { viewModel.navigateTo(AppDestination.PRECISION_LAB) },
                    onOpenReports = { viewModel.navigateTo(AppDestination.REPORTS) },
                    hasCalculatedChart = hasCalculatedChart,
                    onToggleTheme = onToggleTheme,
                    onSignInClick = onRequestSignIn,
                    onSignOutComplete = onSignOutComplete,
                    viewport = viewport
                )
            }
        ) { _ ->
            val effectiveDestination = if (!hasCalculatedChart &&
                currentDestination != AppDestination.HOME &&
                currentDestination != AppDestination.KUNDALI &&
                currentDestination != AppDestination.SAVED &&
                currentDestination != AppDestination.CLASSICAL_LIBRARY
            ) {
                AppDestination.KUNDALI
            } else {
                currentDestination
            }
            when (effectiveDestination) {
                            AppDestination.HOME -> {
                                val activeProfile = birthProfiles.firstOrNull { it.id == activeProfileId }
                                AvHoraDashboardScreen(
                                    uiState = uiState,
                                    formState = formState,
                                    activeProfile = activeProfile,
                                    savedProfileCount = birthProfiles.size,
                                    cloudChartCount = cloudChartsList.size,
                                    chartStyle = chartStyle,
                                    selectedRasiNumber = selectedRasiNumber,
                                    terminologyMode = terminologyMode,
                                    onChartStyleChange = viewModel::setChartStyle,
                                    onSelectRasi = viewModel::selectRasiNumber,
                                    onSaveChart = { viewModel.saveCurrentHoroscope() },
                                    onOpenBirthForm = viewModel::navigateToNewChartForm,
                                    onOpenKundaliWorkspace = { viewModel.navigateTo(AppDestination.KUNDALI) },
                                    onOpenGrahas = { viewModel.navigateTo(AppDestination.GRAHAS) },
                                    onOpenVargaCharts = { viewModel.navigateTo(AppDestination.VARGA_CHARTS) },
                                    onOpenPrecisionLab = { viewModel.navigateTo(AppDestination.PRECISION_LAB) },
                                    onOpenReports = { viewModel.navigateTo(AppDestination.REPORTS) },
                                    onOpenSavedProfiles = { viewModel.navigateTo(AppDestination.SAVED) },
                                    onOpenLifeInsightsSection = viewModel::navigateToLifeInsightsSection,
                                    onOpenDataCoverage = { viewModel.navigateTo(AppDestination.DATA_COVERAGE) },
                                    onOpenTraditionsWorkspace = { viewModel.navigateTo(AppDestination.TRADITIONS) },
                                    onOpenClassicalLibrary = { viewModel.openClassicalCitation(null) }
                                )
                            }

                            AppDestination.KUNDALI -> {
                                KundaliScreen(
                                    formState = formState,
                                    uiState = uiState,
                                    chartStyle = chartStyle,
                                    selectedDivision = selectedDivision,
                                    selectedRasiNumber = selectedRasiNumber,
                                    onDateChange = viewModel::updateDate,
                                    onTimeChange = viewModel::updateTime,
                                    onPlaceChange = viewModel::updatePlace,
                                    onLatitudeChange = viewModel::updateLatitude,
                                    onLongitudeChange = viewModel::updateLongitude,
                                    onTimezoneChange = viewModel::updateTimezone,
                                    onSelectCityPreset = viewModel::applyCityPreset,
                                    onResetBengaluru = viewModel::resetToDefaultBengaluru,
                                    onCalculate = viewModel::calculateHoroscope,
                                    onSaveChart = { viewModel.saveCurrentHoroscope() },
                                    onChartStyleChange = viewModel::setChartStyle,
                                    onDivisionChange = viewModel::setDivision,
                                    onSelectRasi = viewModel::selectRasiNumber,
                                    onOpenAllCharts = { viewModel.navigateTo(AppDestination.VARGA_CHARTS) },
                                    onNameChange = viewModel::updateName,
                                    birthProfiles = birthProfiles,
                                    activeProfileId = activeProfileId,
                                    onLoadBirthProfile = viewModel::loadBirthProfileOffline,
                                    onSaveOrUpdateBirthProfile = { id, name, rel, date, time, place, lat, lon, tz, notes, isDefault, isFav ->
                                        viewModel.saveOrUpdateOfflineProfile(
                                            id = id,
                                            name = name,
                                            relationshipTag = rel,
                                            date = date,
                                            time = time,
                                            place = place,
                                            latitude = lat,
                                            longitude = lon,
                                            timezone = tz,
                                            notes = notes,
                                            isDefaultProfile = isDefault,
                                            isFavorite = isFav,
                                            loadImmediately = true
                                        )
                                    },
                                    savedHoroscopes = savedHoroscopes,
                                    cloudCharts = cloudChartsList,
                                    aiSummary = currentAiSummary,
                                    onSetTerminologyMode = viewModel::setTerminologyMode,
                                    streamConsultationState = streamConsultationState,
                                    onAskGoogleAi = null,
                                    onOpenAiScreen = null,
                                    onOpenLifeInsights = { viewModel.navigateTo(AppDestination.LIFE_INSIGHTS) },
                                    onOpenTimeMachine = { viewModel.navigateTo(AppDestination.TIME_MACHINE) },
                                    onOpenReports = { viewModel.navigateTo(AppDestination.REPORTS) },
                                    partnerSynastryState = partnerSynastryState,
                                    onCalculatePartnerApi = viewModel::calculatePartnerSynastryChart,
                                    requestedOpenBirthForm = requestedOpenBirthForm,
                                    requestedFocusedToolId = requestedFocusedToolId,
                                    onConsumeNavigationRequests = viewModel::consumeChartNavigationRequests,
                                    bphsVerses = bphsVerses,
                                    onToggleBphsBookmark = viewModel::toggleBphsVerseBookmark,
                                    brihatSamhitaVerses = brihatSamhitaVerses,
                                    onToggleBrihatSamhitaBookmark = viewModel::toggleBrihatSamhitaVerseBookmark,
                                    phaladeepikaVerses = phaladeepikaVerses,
                                    onTogglePhaladeepikaBookmark = viewModel::togglePhaladeepikaVerseBookmark,
                                    saravaliVerses = saravaliVerses,
                                    onToggleSaravaliBookmark = viewModel::toggleSaravaliVerseBookmark,
                                    jatakaParijataVerses = jatakaParijataVerses,
                                    onToggleJatakaParijataBookmark = viewModel::toggleJatakaParijataVerseBookmark,
                                    sarvarthaChintamaniVerses = sarvarthaChintamaniVerses,
                                    onToggleSarvarthaChintamaniBookmark = viewModel::toggleSarvarthaChintamaniVerseBookmark,
                                    uttaraKalamritaVerses = uttaraKalamritaVerses,
                                    onToggleUttaraKalamritaBookmark = viewModel::toggleUttaraKalamritaVerseBookmark,
                                    jatakaTattvaVerses = jatakaTattvaVerses,
                                    onToggleJatakaTattvaBookmark = viewModel::toggleJatakaTattvaVerseBookmark,
                                    horaSaraVerses = horaSaraVerses,
                                    onToggleHoraSaraBookmark = viewModel::toggleHoraSaraVerseBookmark,
                                    decaShastraVerses = decaShastraVerses,
                                    onToggleDecaShastraBookmark = viewModel::toggleDecaShastraVerseBookmark
                                )
                            }

                            AppDestination.LIFE_INSIGHTS, AppDestination.TIME_MACHINE, AppDestination.API_EXPLORER -> {
                                LifeInsightsScreen(
                                    nativeName = formState.name.ifBlank { user?.displayName ?: "My Birth Chart" },
                                    uiState = uiState,
                                    savedHoroscopes = savedHoroscopes,
                                    cloudCharts = cloudChartsList,
                                    partnerSynastryState = partnerSynastryState,
                                    onCalculatePartnerApi = viewModel::calculatePartnerSynastryChart,
                                    onOpenAiLanguageTab = { viewModel.navigateTo(AppDestination.AI_JYOTISH) },
                                    onOpenChakraLab = { viewModel.navigateTo(AppDestination.PRECISION_LAB) },
                                    onOpenVargaAtlas = { viewModel.navigateTo(AppDestination.VARGA_CHARTS) },
                                    onSaveSnapshot = { viewModel.saveCurrentHoroscope() },
                                    requestedSectionKey = requestedLifeInsightsSection,
                                    onConsumeRequestedSection = viewModel::consumeLifeInsightsSectionRequest,
                                    bphsVerses = bphsVerses,
                                    onToggleBphsBookmark = viewModel::toggleBphsVerseBookmark,
                                    brihatSamhitaVerses = brihatSamhitaVerses,
                                    onToggleBrihatSamhitaBookmark = viewModel::toggleBrihatSamhitaVerseBookmark,
                                    phaladeepikaVerses = phaladeepikaVerses,
                                    onTogglePhaladeepikaBookmark = viewModel::togglePhaladeepikaVerseBookmark,
                                    saravaliVerses = saravaliVerses,
                                    onToggleSaravaliBookmark = viewModel::toggleSaravaliVerseBookmark,
                                    jatakaParijataVerses = jatakaParijataVerses,
                                    onToggleJatakaParijataBookmark = viewModel::toggleJatakaParijataVerseBookmark,
                                    sarvarthaChintamaniVerses = sarvarthaChintamaniVerses,
                                    onToggleSarvarthaChintamaniBookmark = viewModel::toggleSarvarthaChintamaniVerseBookmark,
                                    uttaraKalamritaVerses = uttaraKalamritaVerses,
                                    onToggleUttaraKalamritaBookmark = viewModel::toggleUttaraKalamritaVerseBookmark,
                                    jatakaTattvaVerses = jatakaTattvaVerses,
                                    onToggleJatakaTattvaBookmark = viewModel::toggleJatakaTattvaVerseBookmark,
                                    horaSaraVerses = horaSaraVerses,
                                    onToggleHoraSaraBookmark = viewModel::toggleHoraSaraVerseBookmark,
                                    decaShastraVerses = decaShastraVerses,
                                    onToggleDecaShastraBookmark = viewModel::toggleDecaShastraVerseBookmark
                                )
                            }

                            AppDestination.PRECISION_LAB -> {
                                PrecisionChakraLabScreen(
                                    uiState = uiState,
                                    onApplyRectifiedTime = { rectifiedTime ->
                                        viewModel.updateTime(rectifiedTime)
                                        viewModel.calculateHoroscope()
                                    },
                                    onAskGoogleAi = null,
                                    onOpenVargaAtlas = { viewModel.navigateTo(AppDestination.VARGA_CHARTS) },
                                    onOpenGrahasTable = { viewModel.navigateTo(AppDestination.GRAHAS) }
                                )
                            }

                            AppDestination.VARGA_CHARTS -> {
                                VargaChartsScreen(
                                    uiState = uiState,
                                    chartStyle = chartStyle,
                                    onChartStyleChange = viewModel::setChartStyle
                                )
                            }

                            AppDestination.GRAHAS -> {
                                GrahasScreen(
                                    uiState = uiState,
                                    onOpenDataCoverage = { viewModel.navigateTo(AppDestination.DATA_COVERAGE) }
                                )
                            }

                            AppDestination.AI_JYOTISH -> {
                                AvHoraInterpretationWorkspaceScreen(
                                    horoscopeUiState = uiState,
                                    selectedTraditionId = selectedInterpretationTraditionId,
                                    onSelectTraditionId = viewModel::setInterpretationTraditionId,
                                    selectedTopic = selectedInterpretationTopic,
                                    onSelectTopic = viewModel::setInterpretationTopic,
                                    selectedLanguage = aiPreferredLanguage,
                                    onSelectLanguage = viewModel::setAiPreferredLanguage,
                                    evidenceReportState = evidenceInterpretationState,
                                    onRunEvidenceInterpretation = viewModel::runEvidenceBasedInterpretation,
                                    streamConsultationState = streamConsultationState,
                                    onAskCustomQuestion = viewModel::askJyotishQuestionStream,
                                    onSaveChartWithAiToCloud = { viewModel.requestCloudSyncCurrentHoroscope() },
                                    onOpenBirthForm = viewModel::navigateToNewChartForm,
                                    onOpenCitationInLibrary = viewModel::openClassicalCitation,
                                    onOpenClassicalLibrary = { viewModel.openClassicalCitation(null) },
                                    isAuthenticated = authSessionState is AuthSessionState.Authenticated
                                )
                            }

                            AppDestination.REPORTS -> {
                                ReportsScreen(
                                    formState = formState,
                                    uiState = uiState,
                                    structuredReadingState = structuredReadingState,
                                    aiSummary = currentAiSummary,
                                    savedHoroscopes = savedHoroscopes,
                                    cloudCharts = cloudChartsList,
                                    curlCommand = viewModel.currentCurlCommand(),
                                    onSaveCurrentReading = { viewModel.saveCurrentHoroscope() },
                                    onLoadSavedHoroscope = viewModel::loadSavedHoroscope,
                                    onDeleteSavedHoroscope = { entity -> viewModel.deleteSavedHoroscope(entity.id) },
                                    onLoadCloudHoroscope = viewModel::loadCloudHoroscope,
                                    onDeleteCloudHoroscope = viewModel::deleteCloudHoroscope,
                                    onOpenChartWorkspace = { viewModel.navigateTo(AppDestination.KUNDALI) },
                                    onCopiedMessage = { msg ->
                                        coroutineScope.launch {
                                            snackbarHostState.showSnackbar(msg)
                                        }
                                    }
                                )
                            }

                            AppDestination.DATA_COVERAGE -> {
                                AvHoraDataCoverageScreen(
                                    uiState = uiState,
                                    onOpenBirthForm = viewModel::navigateToNewChartForm,
                                    onNavigateToTarget = { target ->
                                        when (target) {
                                            RegistryDestinationTarget.DASHBOARD -> viewModel.navigateTo(AppDestination.HOME)
                                            RegistryDestinationTarget.KUNDALI_FORM -> viewModel.navigateToNewChartForm()
                                            RegistryDestinationTarget.KUNDALI_WORKSPACE -> viewModel.navigateTo(AppDestination.KUNDALI)
                                            RegistryDestinationTarget.GRAHAS_EPHEMERIS -> viewModel.navigateTo(AppDestination.GRAHAS)
                                            RegistryDestinationTarget.VARGA_ATLAS -> viewModel.navigateTo(AppDestination.VARGA_CHARTS)
                                            RegistryDestinationTarget.PRECISION_LAB -> viewModel.navigateTo(AppDestination.PRECISION_LAB)
                                            RegistryDestinationTarget.LIFE_INSIGHTS_PLANETS -> viewModel.navigateToLifeInsightsSection("PLANETS_HOUSES")
                                            RegistryDestinationTarget.LIFE_INSIGHTS_YOGAS -> viewModel.navigateToLifeInsightsSection("YOGAS_RULES")
                                            RegistryDestinationTarget.LIFE_INSIGHTS_TIMELINE -> viewModel.navigateToLifeInsightsSection("TIME_STUDIO")
                                            RegistryDestinationTarget.LIFE_INSIGHTS_SHASTRA -> viewModel.navigateToLifeInsightsSection("SHASTRA_LIBRARY")
                                            RegistryDestinationTarget.REPORTS_EXPORT -> viewModel.navigateTo(AppDestination.REPORTS)
                                            RegistryDestinationTarget.DATA_COVERAGE -> viewModel.navigateTo(AppDestination.DATA_COVERAGE)
                                        }
                                    }
                                )
                            }

                            AppDestination.TRADITIONS -> {
                                AvHoraTraditionWorkspaceScreen(
                                    uiState = uiState,
                                    onOpenBirthForm = viewModel::navigateToNewChartForm
                                )
                            }

                            AppDestination.CLASSICAL_LIBRARY -> {
                                AvHoraClassicalLibraryScreen(
                                    horoscopeUiState = uiState,
                                    requestedCitationId = requestedCitationId,
                                    onConsumeRequestedCitationId = viewModel::consumeRequestedCitationId
                                )
                            }

                            AppDestination.SAVED -> {
                                SavedChartsScreen(
                                    cloudChartsState = cloudChartsState,
                                    birthProfiles = birthProfiles,
                                    activeProfileId = activeProfileId,
                                    savedHoroscopes = savedHoroscopes,
                                    onLoadBirthProfile = viewModel::loadBirthProfileOffline,
                                    onSaveOrUpdateBirthProfile = { id, name, rel, date, time, place, lat, lon, tz, notes, isDefault, isFav ->
                                        viewModel.saveOrUpdateOfflineProfile(
                                            id = id,
                                            name = name,
                                            relationshipTag = rel,
                                            date = date,
                                            time = time,
                                            place = place,
                                            latitude = lat,
                                            longitude = lon,
                                            timezone = tz,
                                            notes = notes,
                                            isDefaultProfile = isDefault,
                                            isFavorite = isFav,
                                            loadImmediately = true
                                        )
                                    },
                                    onSetDefaultBirthProfile = viewModel::setDefaultBirthProfile,
                                    onToggleFavoriteBirthProfile = viewModel::toggleBirthProfileFavorite,
                                    onDeleteBirthProfile = viewModel::deleteBirthProfile,
                                    onLoadCloudHoroscope = viewModel::loadCloudHoroscope,
                                    onDeleteCloudHoroscope = viewModel::deleteCloudHoroscope,
                                    onLoadHoroscope = viewModel::loadSavedHoroscope,
                                    onDeleteHoroscope = viewModel::deleteSavedHoroscope,
                                    onToggleFavoriteHoroscope = viewModel::toggleSavedHoroscopeFavorite,
                                    onResetAllOfflineCharts = viewModel::resetAllOfflineSavedCharts,
                                    isDarkTheme = isDarkTheme,
                                    onToggleTheme = onToggleTheme,
                                    terminologyMode = terminologyMode,
                                    onSetTerminologyMode = viewModel::setTerminologyMode,
                                    onRequestCloudSignIn = {
                                        viewModel.openOptionalSignInDialog(
                                            ProtectedFeatureAction.EnableCloudAccountSync
                                        )
                                    }
                                )
                            }
            }
        }
    }
}

@Composable
private fun CelestialTopHeader(
    user: FirebaseUser?,
    isDarkTheme: Boolean,
    terminologyMode: TerminologyMode,
    onCycleTerminologyMode: () -> Unit,
    chartStyle: KundaliChartStyle = KundaliChartStyle.SOUTH_INDIAN,
    onChartStyleChange: (KundaliChartStyle) -> Unit = {},
    activeProfileSummary: String = "Self • Bengaluru",
    birthProfiles: List<BirthChartProfileEntity> = emptyList(),
    onLoadBirthProfile: (BirthChartProfileEntity) -> Unit = {},
    onSelectCityPreset: (CityPreset) -> Unit = {},
    onOpenSavedProfiles: () -> Unit = {},
    onOpenChakraLab: () -> Unit = {},
    onOpenReports: () -> Unit = {},
    hasCalculatedChart: Boolean = false,
    onToggleTheme: () -> Unit,
    onSignInClick: () -> Unit = {},
    onSignOutComplete: () -> Unit = {},
    viewport: AvHoraViewportClass = AvHoraViewportClass.MOBILE
) {
    var showProfileDropdown by remember { mutableStateOf(false) }
    val c = AvHoraTheme.colors

    AvHoraEditorialHeaderContainer {
        Box(modifier = Modifier.fillMaxWidth()) {
            CelestialBannerCanvas(
                modifier = Modifier.matchParentSize()
            )

            Column(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(
                        horizontal = if (viewport == AvHoraViewportClass.MOBILE) 14.dp else 24.dp,
                        vertical = 8.dp
                    ),
                verticalArrangement = Arrangement.spacedBy(6.dp)
            ) {
                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.SpaceBetween,
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    Row(
                        verticalAlignment = Alignment.CenterVertically,
                        modifier = Modifier.weight(1f)
                    ) {
                        Surface(
                            color = c.goldContainer,
                            shape = AvHoraTheme.radius.buttonShape,
                            modifier = Modifier
                                .size(38.dp)
                                .border(
                                    width = AvHoraTheme.borders.standard,
                                    color = c.borderAccent,
                                    shape = AvHoraTheme.radius.buttonShape
                                )
                        ) {
                            Box(contentAlignment = Alignment.Center) {
                                Text(
                                    text = "☉",
                                    fontFamily = EditorialSerifFontFamily,
                                    fontSize = 20.sp,
                                    fontWeight = FontWeight.Bold,
                                    color = c.gold
                                )
                            }
                        }
                        Spacer(modifier = Modifier.width(10.dp))
                        Column(
                            verticalArrangement = Arrangement.spacedBy(1.dp)
                        ) {
                            Text(
                                text = stringResource(R.string.app_name),
                                style = AvHoraTheme.typography.editorialSubheading,
                                fontWeight = FontWeight.Bold,
                                color = c.inkPrimary,
                                maxLines = 1,
                                overflow = TextOverflow.Ellipsis
                            )
                            Text(
                                text = stringResource(R.string.app_subtitle),
                                style = AvHoraTheme.typography.caption,
                                color = c.bronze,
                                maxLines = 1,
                                overflow = TextOverflow.Ellipsis
                            )
                        }
                    }

                    Spacer(modifier = Modifier.width(8.dp))

                    Row(
                        verticalAlignment = Alignment.CenterVertically,
                        horizontalArrangement = Arrangement.spacedBy(6.dp)
                    ) {
                        // One-Tap Terminology Mode Switcher Pill (Bilingual -> Sanskrit -> English)
                        Surface(
                            color = MaterialTheme.colorScheme.surface.copy(alpha = 0.85f),
                            shape = RoundedCornerShape(50),
                            modifier = Modifier
                                .border(
                                    1.dp,
                                    MaterialTheme.colorScheme.primary.copy(alpha = 0.55f),
                                    RoundedCornerShape(50)
                                )
                                .clickable(onClick = onCycleTerminologyMode)
                                .testTag("header_terminology_mode_button")
                        ) {
                            Row(
                                modifier = Modifier.padding(horizontal = 9.dp, vertical = 5.dp),
                                verticalAlignment = Alignment.CenterVertically,
                                horizontalArrangement = Arrangement.spacedBy(4.dp)
                            ) {
                                Icon(
                                    imageVector = Icons.Default.Translate,
                                    contentDescription = "Switch Terminology Mode",
                                    tint = MaterialTheme.colorScheme.primary,
                                    modifier = Modifier.size(13.dp)
                                )
                                Text(
                                    text = terminologyMode.shortChipLabel,
                                    fontFamily = SpaceGroteskFontFamily,
                                    fontSize = 11.sp,
                                    fontWeight = FontWeight.Bold,
                                    letterSpacing = (-0.1).sp,
                                    color = MaterialTheme.colorScheme.primary,
                                    maxLines = 1
                                )
                            }
                        }

                        UserAccountChip(
                            user = user,
                            onSignOutComplete = onSignOutComplete,
                            onSignInClick = onSignInClick
                        )
                        IconButton(
                            onClick = onToggleTheme,
                            modifier = Modifier
                                .size(32.dp)
                                .clip(CircleShape)
                                .background(MaterialTheme.colorScheme.surface.copy(alpha = 0.8f))
                                .border(1.dp, MaterialTheme.colorScheme.outline.copy(alpha = 0.4f), CircleShape)
                                .testTag("theme_toggle_button")
                        ) {
                            Icon(
                                imageVector = if (isDarkTheme) Icons.Default.LightMode else Icons.Default.DarkMode,
                                contentDescription = if (isDarkTheme) "Switch to Light Theme" else "Switch to Dark Theme",
                                tint = MaterialTheme.colorScheme.primary,
                                modifier = Modifier.size(16.dp)
                            )
                        }
                    }
                }

                // Global Command Strip: Active Birth Profile Switcher Pill + Instant Chart Style Toggle (South | North | East | 3D)
                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.SpaceBetween,
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    Box(modifier = Modifier.weight(1f)) {
                        Surface(
                            color = MaterialTheme.colorScheme.surface.copy(alpha = 0.88f),
                            shape = RoundedCornerShape(50),
                            modifier = Modifier
                                .border(
                                    1.dp,
                                    MaterialTheme.colorScheme.secondary.copy(alpha = 0.5f),
                                    RoundedCornerShape(50)
                                )
                                .clickable { showProfileDropdown = true }
                                .testTag("header_active_profile_switcher_pill")
                        ) {
                            Row(
                                modifier = Modifier.padding(horizontal = 10.dp, vertical = 4.dp),
                                verticalAlignment = Alignment.CenterVertically,
                                horizontalArrangement = Arrangement.spacedBy(5.dp)
                            ) {
                                Icon(
                                    imageVector = Icons.Default.Person,
                                    contentDescription = "Active Birth Profile Switcher",
                                    tint = MaterialTheme.colorScheme.secondary,
                                    modifier = Modifier.size(13.dp)
                                )
                                Text(
                                    text = activeProfileSummary,
                                    style = MaterialTheme.typography.labelSmall,
                                    fontWeight = FontWeight.SemiBold,
                                    color = MaterialTheme.colorScheme.onSurface,
                                    maxLines = 1,
                                    overflow = TextOverflow.Ellipsis
                                )
                            }
                        }

                        DropdownMenu(
                            expanded = showProfileDropdown,
                            onDismissRequest = { showProfileDropdown = false }
                        ) {
                            DropdownMenuItem(
                                text = {
                                    Text(
                                        text = "Open Offline Birth Profile Vault (${birthProfiles.size} Saved)",
                                        fontWeight = FontWeight.Bold,
                                        color = MaterialTheme.colorScheme.primary
                                    )
                                },
                                leadingIcon = {
                                    Icon(
                                        imageVector = Icons.Filled.Bookmarks,
                                        contentDescription = null,
                                        tint = MaterialTheme.colorScheme.primary
                                    )
                                },
                                onClick = {
                                    showProfileDropdown = false
                                    onOpenSavedProfiles()
                                }
                            )
                            if (hasCalculatedChart) {
                                DropdownMenuItem(
                                    text = {
                                        Text(
                                            text = "Precision & Chakra Lab (13 Matrices)",
                                            fontWeight = FontWeight.Bold,
                                            color = MaterialTheme.colorScheme.primary
                                        )
                                    },
                                    leadingIcon = {
                                        Icon(
                                            imageVector = Icons.Filled.BarChart,
                                            contentDescription = null,
                                            tint = MaterialTheme.colorScheme.primary
                                        )
                                    },
                                    onClick = {
                                        showProfileDropdown = false
                                        onOpenChakraLab()
                                    }
                                )
                                DropdownMenuItem(
                                    text = {
                                        Text(
                                            text = "11-Part Reports & Share Dossier",
                                            fontWeight = FontWeight.Bold,
                                            color = MaterialTheme.colorScheme.secondary
                                        )
                                    },
                                    leadingIcon = {
                                        Icon(
                                            imageVector = Icons.Filled.Description,
                                            contentDescription = null,
                                            tint = MaterialTheme.colorScheme.secondary
                                        )
                                    },
                                    onClick = {
                                        showProfileDropdown = false
                                        onOpenReports()
                                    }
                                )
                            }
                            if (birthProfiles.isNotEmpty()) {
                                HorizontalDivider()
                                birthProfiles.take(6).forEach { profile ->
                                    DropdownMenuItem(
                                        text = {
                                            Text("${profile.relationshipTag}: ${profile.name} • ${profile.place} (${profile.date})")
                                        },
                                        leadingIcon = {
                                            Icon(
                                                imageVector = Icons.Default.Person,
                                                contentDescription = null
                                            )
                                        },
                                        onClick = {
                                            showProfileDropdown = false
                                            onLoadBirthProfile(profile)
                                        }
                                    )
                                }
                            }
                            HorizontalDivider()
                            DEFAULT_CITY_PRESETS.take(6).forEach { preset ->
                                DropdownMenuItem(
                                    text = {
                                        Text("Preset City: ${preset.name}, ${preset.country}")
                                    },
                                    leadingIcon = {
                                        Icon(
                                            imageVector = Icons.Default.LocationOn,
                                            contentDescription = null,
                                            tint = MaterialTheme.colorScheme.secondary
                                        )
                                    },
                                    onClick = {
                                        showProfileDropdown = false
                                        onSelectCityPreset(preset)
                                    }
                                )
                            }
                        }
                    }

                    Spacer(modifier = Modifier.width(8.dp))

                    // Instant Chart Style Toggle: South | North | East | 3D
                    Surface(
                        color = MaterialTheme.colorScheme.surface.copy(alpha = 0.88f),
                        shape = RoundedCornerShape(50),
                        modifier = Modifier.border(
                            1.dp,
                            MaterialTheme.colorScheme.primary.copy(alpha = 0.45f),
                            RoundedCornerShape(50)
                        )
                    ) {
                        Row(
                            modifier = Modifier.padding(horizontal = 4.dp, vertical = 2.dp),
                            verticalAlignment = Alignment.CenterVertically,
                            horizontalArrangement = Arrangement.spacedBy(2.dp)
                        ) {
                            val styles = listOf(
                                KundaliChartStyle.SOUTH_INDIAN to "South",
                                KundaliChartStyle.NORTH_INDIAN to "North",
                                KundaliChartStyle.EAST_INDIAN to "East",
                                KundaliChartStyle.CELESTIAL_3D_ORRERY to "3D"
                            )
                            styles.forEach { (style, label) ->
                                val isSelected = chartStyle == style
                                Surface(
                                    color = if (isSelected) MaterialTheme.colorScheme.primary else Color.Transparent,
                                    shape = RoundedCornerShape(50),
                                    modifier = Modifier
                                        .clickable { onChartStyleChange(style) }
                                        .testTag("header_chart_style_${label.lowercase()}")
                                ) {
                                    Text(
                                        text = label,
                                        fontFamily = SpaceGroteskFontFamily,
                                        fontSize = 10.5.sp,
                                        fontWeight = if (isSelected) FontWeight.Bold else FontWeight.Medium,
                                        color = if (isSelected) MaterialTheme.colorScheme.onPrimary else MaterialTheme.colorScheme.onSurfaceVariant,
                                        modifier = Modifier.padding(horizontal = 7.dp, vertical = 3.dp)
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
