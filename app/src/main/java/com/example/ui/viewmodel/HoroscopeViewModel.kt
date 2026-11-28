package com.example.ui.viewmodel

import android.util.Log
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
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
import com.example.data.model.AyanamsaSystem
import com.example.data.model.BphsCanonicalCorpus
import com.example.data.model.BrihatSamhitaCanonicalCorpus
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
import com.example.data.model.DeepGlobalShastraEngine
import com.example.data.model.DeterministicLayerOneSynthesizer
import com.example.data.model.GlobalAstrologySuiteEngine
import com.example.data.model.HoroscopeRequest
import com.example.data.model.ParsedHoroscope
import com.example.data.model.ShastraRuleAndPredictionEngine
import com.example.data.model.SpecialistPhaseOneEngine
import com.example.data.model.SpecialistPhaseThreeEngine
import com.example.data.model.SpecialistPhaseTwoEngine
import com.example.data.model.TerminologyMode
import com.example.data.model.VedicShastraEngine
import com.example.data.auth.AuthDialogState
import com.example.data.auth.AuthSessionState
import com.example.data.auth.AvHoraAuthGateCoordinator
import com.example.data.auth.ProtectedFeatureAction
import com.example.data.auth.ProtectedGateDecision
import com.example.data.interpretation.EvidenceAiInterpretationEngine
import com.example.data.interpretation.EvidenceInterpretationReport
import com.example.data.interpretation.EvidencePipelineBuilder
import com.example.data.interpretation.InterpretationTopic
import com.example.data.network.JagannathaHoraApi
import com.example.data.repository.CloudHoroscopeRecord
import com.example.data.repository.CloudHoroscopeRepository
import com.example.data.repository.HoroscopeCallResult
import com.example.data.repository.HoroscopeRepository
import com.example.data.tradition.VedicJyotishAdapter
import com.example.data.validation.BirthDataValidator
import com.example.data.validation.BirthValidationResult
import com.example.ui.components.validateFirebaseUserSession
import com.google.firebase.Firebase
import com.google.firebase.ai.ai
import com.google.firebase.ai.type.Schema
import com.google.firebase.ai.type.generationConfig
import com.google.firebase.auth.FirebaseUser
import com.google.firebase.auth.auth
import kotlinx.coroutines.CancellationException
import kotlinx.coroutines.ExperimentalCoroutinesApi
import kotlinx.coroutines.TimeoutCancellationException
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.SharingStarted
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.catch
import kotlinx.coroutines.flow.distinctUntilChanged
import kotlinx.coroutines.flow.flatMapLatest
import kotlinx.coroutines.flow.flowOf
import kotlinx.coroutines.flow.map
import kotlinx.coroutines.flow.stateIn
import kotlinx.coroutines.flow.update
import kotlinx.coroutines.launch
import kotlinx.coroutines.withTimeout
import org.json.JSONObject

private const val TAG = "HoroscopeVM"

enum class KundaliChartStyle {
    SOUTH_INDIAN,
    NORTH_INDIAN,
    EAST_INDIAN,
    CELESTIAL_3D_ORRERY
}

enum class VargaDivision(val label: String, val code: String) {
    D1_RASI("Rasi (D-1)", "D-1"),
    D2_HORA("Hora (D-2)", "D-2"),
    D3_DREKKANA("Drekkana (D-3)", "D-3"),
    D4_CHATURTHAMSA("Chaturthamsa (D-4)", "D-4"),
    D7_SAPTAMSA("Saptamsa (D-7)", "D-7"),
    D9_NAVAMSA("Navamsa (D-9)", "D-9"),
    D10_DASAMSA("Dasamsa (D-10)", "D-10"),
    D12_DWADASAMSA("Dwadasamsa (D-12)", "D-12"),
    D16_SHODASAMSA("Shodasamsa (D-16)", "D-16"),
    D20_VIMSAMSA("Vimsamsa (D-20)", "D-20"),
    D24_CHATURVIMSAMSA("Siddhamsa (D-24)", "D-24"),
    D27_BHAMSA("Bhamsa (D-27)", "D-27"),
    D30_TRIMSAMSA("Trimsamsa (D-30)", "D-30"),
    D40_KHAVEDAMSA("Khavedamsa (D-40)", "D-40"),
    D45_AKSHAVEDAMSA("Akshavedamsa (D-45)", "D-45"),
    D60_SHASHTIAMSA("Shashtiamsa (D-60)", "D-60")
}

enum class AppDestination {
    HOME,
    KUNDALI,
    LIFE_INSIGHTS,
    TIME_MACHINE,
    PRECISION_LAB,
    VARGA_CHARTS,
    GRAHAS,
    AI_JYOTISH,
    REPORTS,
    DATA_COVERAGE,
    TRADITIONS,
    CLASSICAL_LIBRARY,
    API_EXPLORER,
    SAVED
}

enum class AiPreferredLanguage(
    val code: String,
    val displayLabel: String,
    val nativeScriptLabel: String,
    val promptInstruction: String
) {
    SIMPLE_ENGLISH(
        code = "en_simple",
        displayLabel = "Simple English",
        nativeScriptLabel = "Plain Everyday English",
        promptInstruction = "Write strictly in ultra-simple, warm, everyday English that a complete beginner with zero astrology background can easily understand. Translate any Sanskrit or astrological term into plain words."
    ),
    HINDI(
        code = "hi",
        displayLabel = "Hindi",
        nativeScriptLabel = "सरल हिंदी",
        promptInstruction = "Write the entire explanation strictly in simple, natural, everyday Hindi (Devanagari script) that anyone can easily understand without heavy Sanskrit jargon."
    ),
    HINGLISH(
        code = "hi_en",
        displayLabel = "Hinglish",
        nativeScriptLabel = "Simple Hinglish",
        promptInstruction = "Write strictly in friendly, crystal-clear conversational Hinglish (Hindi written in Roman English letters mixed with simple English words) so it feels effortless to read."
    ),
    GUJARATI(
        code = "gu",
        displayLabel = "Gujarati",
        nativeScriptLabel = "સરળ ગુજરાતી",
        promptInstruction = "Write the entire explanation strictly in simple, warm, everyday Gujarati script that is effortless to understand."
    ),
    MARATHI(
        code = "mr",
        displayLabel = "Marathi",
        nativeScriptLabel = "सोपी मराठी",
        promptInstruction = "Write the entire explanation strictly in simple, natural everyday Marathi (Devanagari script)."
    ),
    TAMIL(
        code = "ta",
        displayLabel = "Tamil",
        nativeScriptLabel = "எளிய தமிழ்",
        promptInstruction = "Write the entire explanation strictly in clear, friendly, everyday Tamil script."
    ),
    TELUGU(
        code = "te",
        displayLabel = "Telugu",
        nativeScriptLabel = "సులభమైన తెలుగు",
        promptInstruction = "Write the entire explanation strictly in clear, friendly, everyday Telugu script."
    ),
    BENGALI(
        code = "bn",
        displayLabel = "Bengali",
        nativeScriptLabel = "সহজ বাংলা",
        promptInstruction = "Write the entire explanation strictly in clear, warm, everyday Bengali script."
    ),
    SPANISH(
        code = "es",
        displayLabel = "Spanish",
        nativeScriptLabel = "Español Sencillo",
        promptInstruction = "Write the entire explanation strictly in clear, simple, friendly everyday Spanish."
    )
}

sealed class HoroscopeUiState {
    data object AwaitingBirthInput : HoroscopeUiState()
    data object Loading : HoroscopeUiState()
    data class Success(val data: ParsedHoroscope) : HoroscopeUiState()
    data class Error(
        val message: String,
        val statusCode: Int? = null,
        val errorBody: String? = null
    ) : HoroscopeUiState()
}

data class AiJyotishReading(
    val headline: String,
    val personalityAndLagna: String,
    val moonAndNakshatra: String,
    val soulPurposeAndKarakamsa: String = "",
    val careerAndDharma: String,
    val wealthAndInduLagna: String = "",
    val marriageAndUpapada: String = "",
    val yogasAndDoshaAnalysis: String = "",
    val healthAndAyurvedaNadi: String = "",
    val dashaForecast: String,
    val auspiciousRemedies: List<String>
) {
    fun toPlainSummary(): String {
        return buildString {
            appendLine(headline)
            appendLine()
            appendLine("Lagna & Natal Disposition: $personalityAndLagna")
            appendLine("Moon & Nakshatra: $moonAndNakshatra")
            if (soulPurposeAndKarakamsa.isNotBlank()) {
                appendLine("Atmakaraka & Karakamsa: $soulPurposeAndKarakamsa")
            }
            appendLine("Career & Dharma: $careerAndDharma")
            if (wealthAndInduLagna.isNotBlank()) {
                appendLine("Wealth & Indu Lagna: $wealthAndInduLagna")
            }
            if (marriageAndUpapada.isNotBlank()) {
                appendLine("Marriage & Upapada (UL): $marriageAndUpapada")
            }
            if (yogasAndDoshaAnalysis.isNotBlank()) {
                appendLine("Classical Yogas & Doshas: $yogasAndDoshaAnalysis")
            }
            if (healthAndAyurvedaNadi.isNotBlank()) {
                appendLine("Ayurvedic Nadi & Vitality: $healthAndAyurvedaNadi")
            }
            appendLine("Dasha & Bhukti Outlook: $dashaForecast")
            if (auspiciousRemedies.isNotEmpty()) {
                appendLine("Remedies: ${auspiciousRemedies.joinToString("; ")}")
            }
        }.trim()
    }
}

sealed interface AiReadingUiState<out T> {
    data object Idle : AiReadingUiState<Nothing>
    data object Loading : AiReadingUiState<Nothing>
    data class Streaming(val partialText: String) : AiReadingUiState<Nothing>
    data class Success<T>(val data: T) : AiReadingUiState<T>
    data class Error(val message: String) : AiReadingUiState<Nothing>
}

sealed interface CloudChartsUiState {
    data object Guest : CloudChartsUiState
    data object Loading : CloudChartsUiState
    data class Success(val charts: List<CloudHoroscopeRecord>) : CloudChartsUiState
    data class Error(val message: String) : CloudChartsUiState
}

sealed interface PartnerSynastryUiState {
    data object Idle : PartnerSynastryUiState
    data class Loading(val partnerLabel: String) : PartnerSynastryUiState
    data class Success(
        val partnerName: String,
        val partnerPlace: String,
        val parsed: ParsedHoroscope,
        val nakshatraIndex: Int,
        val pada: Int,
        val moonRasiNum: Int,
        val marsHouse: Int
    ) : PartnerSynastryUiState
    data class Error(val message: String) : PartnerSynastryUiState
}

data class FormInputState(
    val name: String = "",
    val date: String = "",
    val time: String = "",
    val latitude: String = "12.9716",
    val longitude: String = "77.5946",
    val timezone: String = "5.5",
    val place: String = "Bengaluru",
    val validationError: String? = null
) {
    fun validateForm(): BirthValidationResult {
        return BirthDataValidator.validate(
            date = date,
            time = time,
            latitude = latitude,
            longitude = longitude,
            timezone = timezone,
            place = place
        )
    }

    fun toRequestOrNull(): HoroscopeRequest? {
        return (validateForm() as? BirthValidationResult.Valid)?.request
    }

    fun toPreviewRequest(): HoroscopeRequest {
        (validateForm() as? BirthValidationResult.Valid)?.request?.let { return it }
        return HoroscopeRequest(
            date = date.trim().ifBlank { "1990-01-01" },
            time = time.trim().ifBlank { "06:30:00" },
            latitude = latitude.trim().toDoubleOrNull()?.takeIf { it.isFinite() && it in -90.0..90.0 } ?: 12.9716,
            longitude = longitude.trim().toDoubleOrNull()?.takeIf { it.isFinite() && it in -180.0..180.0 } ?: 77.5946,
            timezone = timezone.trim().toDoubleOrNull()?.takeIf { it.isFinite() && it in -12.0..14.0 } ?: 5.5,
            place = place.trim().ifBlank { "Bengaluru" }
        )
    }
}

class HoroscopeViewModel(
    private val repository: HoroscopeRepository,
    private val cloudRepository: CloudHoroscopeRepository,
    private val initialUserId: String? = null,
    private val initialUserName: String? = null
) : ViewModel() {

    private val authGate = AvHoraAuthGateCoordinator(
        sessionValidator = { validateFirebaseUserSession(Firebase.auth.currentUser) }
    )

    val authSessionState: StateFlow<AuthSessionState> = authGate.sessionState
    val authDialogState: StateFlow<AuthDialogState> = authGate.dialogState

    private val jyotishReadingSchema = Schema.obj(
        properties = mapOf(
            "headline" to Schema.string(description = "A concise, authoritative Vedic Jyotish headline summarizing the chart's primary Raja/Dhana Yoga, Lagna, and Atmakaraka."),
            "personalityAndLagna" to Schema.string(description = "Detailed Parashari & Jaimini analysis of the Ascendant (Lagna), its lord, Arudha Lagna (AL), and 1st house influences."),
            "moonAndNakshatra" to Schema.string(description = "Analysis of Chandra Rasi, Janma Nakshatra, Pada, KP Sub-Lord, Avakahada Gana/Yoni/Varna, and mental disposition."),
            "soulPurposeAndKarakamsa" to Schema.string(description = "Jaimini analysis of the Atmakaraka (AK), Amatyakaraka (AmK), Karakamsa Lagna (D-9), and Bhrigu Bindu destiny point."),
            "careerAndDharma" to Schema.string(description = "Analysis of 9th and 10th houses, Dashamsha (D-10) & Navamsa (D-9) synergy, Shadbala leader, and Sarvashtakavarga bindus."),
            "wealthAndInduLagna" to Schema.string(description = "Analysis of Dhana Yogas, 2nd & 11th houses, Indu Lagna (IL), Yogi/Avayogi points, and Artha Trikona strength."),
            "marriageAndUpapada" to Schema.string(description = "Analysis of 7th house, Darakaraka (DK), Upapada Lagna (UL), Navamsa (D-9), and Kuja/Manglik Dosha status."),
            "yogasAndDoshaAnalysis" to Schema.string(description = "Synthesis of active classical Parashari/Jaimini Yogas, Vargottama planets, and any Dosha cancellations (Parihara)."),
            "healthAndAyurvedaNadi" to Schema.string(description = "Ayurvedic Nadi (Vata/Pitta/Kapha) constitution, 6th/8th house vitality, and Ghataka caution factors."),
            "dashaForecast" to Schema.string(description = "Interpretation of the active Vimshottari Mahadasha and current Antardasha (Bhukti) sub-period with timing insights."),
            "auspiciousRemedies" to Schema.array(
                items = Schema.string(),
                description = "4 traditional, practical Vedic Upayas (Ratna gemstone, Beeja Mantra, Dana charity, and Vrata/deity sadhana) tailored to this chart."
            )
        )
    )

    // Lazy initialization of Firebase AI Logic Gemini models
    private val structuredAiModel by lazy {
        Firebase.ai.generativeModel(
            modelName = "gemini-3.8-flash",
            generationConfig = generationConfig {
                responseMimeType = "application/json"
                responseSchema = jyotishReadingSchema
            }
        )
    }

    private val streamingAiModel by lazy {
        Firebase.ai.generativeModel(
            modelName = "gemini-3.8-flash"
        )
    }

    private val evidenceInterpretationAiModel by lazy {
        Firebase.ai.generativeModel(
            modelName = "gemini-3.8-flash",
            generationConfig = generationConfig {
                responseMimeType = "application/json"
                responseSchema = EvidenceAiInterpretationEngine.buildResponseSchema()
            }
        )
    }

    private val _formState = MutableStateFlow(
        FormInputState(name = initialUserName?.takeIf { it.isNotBlank() } ?: "")
    )
    val formState: StateFlow<FormInputState> = _formState.asStateFlow()

    private val _uiState = MutableStateFlow<HoroscopeUiState>(HoroscopeUiState.AwaitingBirthInput)
    val uiState: StateFlow<HoroscopeUiState> = _uiState.asStateFlow()

    private val _structuredReadingState =
        MutableStateFlow<AiReadingUiState<AiJyotishReading>>(AiReadingUiState.Idle)
    val structuredReadingState: StateFlow<AiReadingUiState<AiJyotishReading>> =
        _structuredReadingState.asStateFlow()

    private val _streamConsultationState =
        MutableStateFlow<AiReadingUiState<String>>(AiReadingUiState.Idle)
    val streamConsultationState: StateFlow<AiReadingUiState<String>> =
        _streamConsultationState.asStateFlow()

    private val _selectedInterpretationTraditionId = MutableStateFlow(VedicJyotishAdapter.id)
    val selectedInterpretationTraditionId: StateFlow<String> =
        _selectedInterpretationTraditionId.asStateFlow()

    private val _selectedInterpretationTopic = MutableStateFlow(InterpretationTopic.GENERAL_NATIVITY)
    val selectedInterpretationTopic: StateFlow<InterpretationTopic> =
        _selectedInterpretationTopic.asStateFlow()

    private val _evidenceInterpretationState =
        MutableStateFlow<AiReadingUiState<EvidenceInterpretationReport>>(AiReadingUiState.Idle)
    val evidenceInterpretationState: StateFlow<AiReadingUiState<EvidenceInterpretationReport>> =
        _evidenceInterpretationState.asStateFlow()

    fun setInterpretationTraditionId(traditionId: String) {
        if (_selectedInterpretationTraditionId.value != traditionId) {
            _selectedInterpretationTraditionId.value = traditionId
            _evidenceInterpretationState.value = AiReadingUiState.Idle
        }
    }

    fun setInterpretationTopic(topic: InterpretationTopic) {
        if (_selectedInterpretationTopic.value != topic) {
            _selectedInterpretationTopic.value = topic
            _evidenceInterpretationState.value = AiReadingUiState.Idle
        }
    }

    private val _currentDestination = MutableStateFlow(AppDestination.KUNDALI)
    val currentDestination: StateFlow<AppDestination> = _currentDestination.asStateFlow()

    private val _requestedOpenBirthForm = MutableStateFlow(false)
    val requestedOpenBirthForm: StateFlow<Boolean> = _requestedOpenBirthForm.asStateFlow()

    private val _requestedFocusedToolId = MutableStateFlow<String?>(null)
    val requestedFocusedToolId: StateFlow<String?> = _requestedFocusedToolId.asStateFlow()

    private val _requestedLifeInsightsSection = MutableStateFlow<String?>(null)
    val requestedLifeInsightsSection: StateFlow<String?> = _requestedLifeInsightsSection.asStateFlow()

    private val _requestedCitationId = MutableStateFlow<String?>(null)
    val requestedCitationId: StateFlow<String?> = _requestedCitationId.asStateFlow()

    private val _chartStyle = MutableStateFlow(KundaliChartStyle.NORTH_INDIAN)
    val chartStyle: StateFlow<KundaliChartStyle> = _chartStyle.asStateFlow()

    private val _selectedDivision = MutableStateFlow(VargaDivision.D1_RASI)
    val selectedDivision: StateFlow<VargaDivision> = _selectedDivision.asStateFlow()

    private val _selectedRasiNumber = MutableStateFlow<Int?>(null)
    val selectedRasiNumber: StateFlow<Int?> = _selectedRasiNumber.asStateFlow()

    private val _isDarkTheme = MutableStateFlow(true)
    val isDarkTheme: StateFlow<Boolean> = _isDarkTheme.asStateFlow()

    private val _terminologyMode = MutableStateFlow(TerminologyMode.BILINGUAL)
    val terminologyMode: StateFlow<TerminologyMode> = _terminologyMode.asStateFlow()

    private val _snackbarMessage = MutableStateFlow<String?>(null)
    val snackbarMessage: StateFlow<String?> = _snackbarMessage.asStateFlow()

    private val _activeProfileId = MutableStateFlow<Long?>(null)
    val activeProfileId: StateFlow<Long?> = _activeProfileId.asStateFlow()

    private val _activeCloudDocId = MutableStateFlow<String?>(null)
    val activeCloudDocId: StateFlow<String?> = _activeCloudDocId.asStateFlow()

    private val _partnerSynastryState = MutableStateFlow<PartnerSynastryUiState>(PartnerSynastryUiState.Idle)
    val partnerSynastryState: StateFlow<PartnerSynastryUiState> = _partnerSynastryState.asStateFlow()

    private val _aiPreferredLanguage = MutableStateFlow(AiPreferredLanguage.SIMPLE_ENGLISH)
    val aiPreferredLanguage: StateFlow<AiPreferredLanguage> = _aiPreferredLanguage.asStateFlow()

    fun setAiPreferredLanguage(language: AiPreferredLanguage) {
        _aiPreferredLanguage.value = language
    }

    val birthProfiles: StateFlow<List<BirthChartProfileEntity>> = repository.birthProfiles
        .catch { e ->
            Log.e(TAG, "Error reading local Room birth profiles", e)
            emit(emptyList())
        }
        .stateIn(
            scope = viewModelScope,
            started = SharingStarted.WhileSubscribed(5000),
            initialValue = emptyList()
        )

    val savedHoroscopes: StateFlow<List<SavedHoroscopeEntity>> = repository.savedHoroscopes
        .catch { e ->
            Log.e(TAG, "Error reading local saved horoscopes", e)
            emit(emptyList())
        }
        .stateIn(
            scope = viewModelScope,
            started = SharingStarted.WhileSubscribed(5000),
            initialValue = emptyList()
        )

    val bphsVerses: StateFlow<List<BphsShlokaEntity>> = repository.bphsVerses
        .map { rows -> rows.ifEmpty { BphsCanonicalCorpus.getSeedVerses() } }
        .catch { e ->
            Log.e(TAG, "Error reading local Room BPHS Shastra verses", e)
            emit(BphsCanonicalCorpus.getSeedVerses())
        }
        .stateIn(
            scope = viewModelScope,
            started = SharingStarted.WhileSubscribed(5000),
            initialValue = BphsCanonicalCorpus.getSeedVerses()
        )

    val brihatSamhitaVerses: StateFlow<List<BrihatSamhitaShlokaEntity>> = repository.brihatSamhitaVerses
        .map { rows -> rows.ifEmpty { BrihatSamhitaCanonicalCorpus.getSeedVerses() } }
        .catch { e ->
            Log.e(TAG, "Error reading local Room Brihat Samhita verses", e)
            emit(BrihatSamhitaCanonicalCorpus.getSeedVerses())
        }
        .stateIn(
            scope = viewModelScope,
            started = SharingStarted.WhileSubscribed(5000),
            initialValue = BrihatSamhitaCanonicalCorpus.getSeedVerses()
        )

    val phaladeepikaVerses: StateFlow<List<PhaladeepikaShlokaEntity>> = repository.phaladeepikaVerses
        .map { rows -> rows.ifEmpty { PhaladeepikaCanonicalCorpus.getSeedVerses() } }
        .catch { e ->
            Log.e(TAG, "Error reading local Room Phaladeepika verses", e)
            emit(PhaladeepikaCanonicalCorpus.getSeedVerses())
        }
        .stateIn(
            scope = viewModelScope,
            started = SharingStarted.WhileSubscribed(5000),
            initialValue = PhaladeepikaCanonicalCorpus.getSeedVerses()
        )

    val saravaliVerses: StateFlow<List<SaravaliShlokaEntity>> = repository.saravaliVerses
        .map { rows -> rows.ifEmpty { SaravaliCanonicalCorpus.getSeedVerses() } }
        .catch { e ->
            Log.e(TAG, "Error reading local Room Saravali verses", e)
            emit(SaravaliCanonicalCorpus.getSeedVerses())
        }
        .stateIn(
            scope = viewModelScope,
            started = SharingStarted.WhileSubscribed(5000),
            initialValue = SaravaliCanonicalCorpus.getSeedVerses()
        )

    val jatakaParijataVerses: StateFlow<List<JatakaParijataShlokaEntity>> = repository.jatakaParijataVerses
        .map { rows -> rows.ifEmpty { JatakaParijataCanonicalCorpus.getSeedVerses() } }
        .catch { e ->
            Log.e(TAG, "Error reading local Room Jataka Parijata verses", e)
            emit(JatakaParijataCanonicalCorpus.getSeedVerses())
        }
        .stateIn(
            scope = viewModelScope,
            started = SharingStarted.WhileSubscribed(5000),
            initialValue = JatakaParijataCanonicalCorpus.getSeedVerses()
        )

    val sarvarthaChintamaniVerses: StateFlow<List<SarvarthaChintamaniShlokaEntity>> = repository.sarvarthaChintamaniVerses
        .map { rows -> rows.ifEmpty { SarvarthaChintamaniCanonicalCorpus.getSeedVerses() } }
        .catch { e ->
            Log.e(TAG, "Error reading local Room Sarvartha Chintamani verses", e)
            emit(SarvarthaChintamaniCanonicalCorpus.getSeedVerses())
        }
        .stateIn(
            scope = viewModelScope,
            started = SharingStarted.WhileSubscribed(5000),
            initialValue = SarvarthaChintamaniCanonicalCorpus.getSeedVerses()
        )

    val uttaraKalamritaVerses: StateFlow<List<UttaraKalamritaShlokaEntity>> = repository.uttaraKalamritaVerses
        .map { rows -> rows.ifEmpty { UttaraKalamritaCanonicalCorpus.getSeedVerses() } }
        .catch { e ->
            Log.e(TAG, "Error reading local Room Uttara Kalamrita verses", e)
            emit(UttaraKalamritaCanonicalCorpus.getSeedVerses())
        }
        .stateIn(
            scope = viewModelScope,
            started = SharingStarted.WhileSubscribed(5000),
            initialValue = UttaraKalamritaCanonicalCorpus.getSeedVerses()
        )

    val jatakaTattvaVerses: StateFlow<List<JatakaTattvaShlokaEntity>> = repository.jatakaTattvaVerses
        .map { rows -> rows.ifEmpty { JatakaTattvaCanonicalCorpus.getSeedVerses() } }
        .catch { e ->
            Log.e(TAG, "Error reading local Room Jataka Tattva verses", e)
            emit(JatakaTattvaCanonicalCorpus.getSeedVerses())
        }
        .stateIn(
            scope = viewModelScope,
            started = SharingStarted.WhileSubscribed(5000),
            initialValue = JatakaTattvaCanonicalCorpus.getSeedVerses()
        )

    val horaSaraVerses: StateFlow<List<HoraSaraShlokaEntity>> = repository.horaSaraVerses
        .map { rows -> rows.ifEmpty { HoraSaraCanonicalCorpus.getSeedVerses() } }
        .catch { e ->
            Log.e(TAG, "Error reading local Room Hora Sara verses", e)
            emit(HoraSaraCanonicalCorpus.getSeedVerses())
        }
        .stateIn(
            scope = viewModelScope,
            started = SharingStarted.WhileSubscribed(5000),
            initialValue = HoraSaraCanonicalCorpus.getSeedVerses()
        )

    val decaShastraVerses: StateFlow<List<CanonicalShastraVerseEntity>> = repository.decaShastraVerses
        .map { rows -> rows.ifEmpty { DecaGranthasCanonicalCorpus.getSeedVerses() } }
        .catch { e ->
            Log.e(TAG, "Error reading local Room 10 Canonical Shastra verses", e)
            emit(DecaGranthasCanonicalCorpus.getSeedVerses())
        }
        .stateIn(
            scope = viewModelScope,
            started = SharingStarted.WhileSubscribed(5000),
            initialValue = DecaGranthasCanonicalCorpus.getSeedVerses()
        )

    // Reactive Cloud Firestore observation strictly gated behind validated Authenticated session.
    // In Guest or AuthenticationError states, ZERO Firestore listeners are active and local
    // Room charts/profiles remain completely preserved.
    @OptIn(ExperimentalCoroutinesApi::class)
    val cloudChartsState: StateFlow<CloudChartsUiState> = authSessionState
        .map { session -> (session as? AuthSessionState.Authenticated)?.userId }
        .distinctUntilChanged()
        .flatMapLatest { uid ->
            if (uid.isNullOrBlank()) {
                flowOf(CloudChartsUiState.Guest)
            } else {
                cloudRepository
                    .observeUserHoroscopes(uid)
                    .map<List<CloudHoroscopeRecord>, CloudChartsUiState> { CloudChartsUiState.Success(it) }
                    .catch { error ->
                        Log.w(TAG, "Error observing Cloud Firestore horoscopes", error)
                        emit(CloudChartsUiState.Error(error.message ?: "Failed to observe cloud charts"))
                    }
            }
        }
        .stateIn(
            scope = viewModelScope,
            started = SharingStarted.WhileSubscribed(5000L),
            initialValue = CloudChartsUiState.Guest
        )

    init {
        if (!initialUserId.isNullOrBlank()) {
            authGate.syncObservedProviderUser(
                userId = initialUserId,
                displayName = initialUserName,
                email = null
            )
        }
        // AV-HORA opens directly to the main Research Dashboard in Guest or Authenticated mode —
        // no mandatory login wall or forced sign-in screen.
        _uiState.value = HoroscopeUiState.AwaitingBirthInput
        _currentDestination.value = AppDestination.HOME
        // Seed the 35 Canonical Shastra Grantha tables into Room (no starter birth profiles)
        // so verse IDs and Shastra bookmarks persist reliably in SQLite.
        viewModelScope.launch {
            runCatching { repository.ensureStarterProfilesSeeded() }
                .onFailure { Log.w(TAG, "Failed to seed Shastra Grantha tables", it) }
        }
    }

    // ==================== OPTIONAL AUTHENTICATION & PENDING ACTION RESUMPTION ====================

    fun onAuthUserUpdated(user: FirebaseUser?) {
        authGate.syncObservedProviderUser(
            userId = user?.uid,
            displayName = user?.displayName,
            email = user?.email
        )
    }

    fun openOptionalSignInDialog(
        action: ProtectedFeatureAction = ProtectedFeatureAction.EnableCloudAccountSync
    ) {
        authGate.openOptionalSignInDialog(action)
    }

    fun setAiDataConsent(granted: Boolean) {
        authGate.setAiDataConsent(granted)
    }

    fun onContextualSignInStarted() {
        authGate.onSignInStarted()
    }

    fun onContextualSignInSuccess(user: FirebaseUser?) {
        val resolvedUser = user ?: Firebase.auth.currentUser
        if (resolvedUser == null || resolvedUser.uid.isBlank()) {
            authGate.onSignInFailed("Sign-in succeeded, but no active account session was returned. Please retry.")
            return
        }
        val pendingAction = authGate.onSignInSucceeded(
            userId = resolvedUser.uid,
            displayName = resolvedUser.displayName,
            email = resolvedUser.email,
            aiConsentGranted = authDialogState.value.aiDataConsentGranted
        )
        _snackbarMessage.value = "Signed in as ${resolvedUser.displayName ?: resolvedUser.email ?: "Account"}. AI & Cloud sync unlocked."
        resumePendingProtectedAction(pendingAction)
    }

    fun onContextualSignInFailure(message: String) {
        authGate.onSignInFailed(message)
    }

    fun onContextualSignInCancelled() {
        authGate.onSignInCancelled()
    }

    fun onUserSignedOut() {
        authGate.onSignedOut()
        _activeCloudDocId.value = null
        _snackbarMessage.value = "Signed out. You remain in Guest mode with all local charts preserved."
    }

    fun confirmAiConsentAndResume() {
        val pendingAction = authGate.confirmConsentForAuthenticatedUser()
        resumePendingProtectedAction(pendingAction)
    }

    private fun resumePendingProtectedAction(action: ProtectedFeatureAction?) {
        when (action) {
            is ProtectedFeatureAction.RunEvidenceAiInterpretation -> {
                executeEvidenceBasedInterpretation(
                    traditionId = action.traditionId,
                    topic = action.topic,
                    customQuestion = action.customQuestion
                )
            }
            is ProtectedFeatureAction.AskAiConsultation -> {
                executeAskJyotishQuestionStream(action.question)
            }
            is ProtectedFeatureAction.GenerateStructuredAiReading -> {
                executeStructuredJyotishReading()
            }
            is ProtectedFeatureAction.SyncChartToCloud -> {
                executeCloudSyncForCurrentHoroscope(action.customTitle)
            }
            is ProtectedFeatureAction.EnableCloudAccountSync, null -> {
                // Account session is now active; cloudChartsState begins syncing automatically.
            }
        }
    }

    fun resetToNewChartCalculator() {
        _activeProfileId.value = null
        _activeCloudDocId.value = null
        _partnerSynastryState.value = PartnerSynastryUiState.Idle
        _uiState.value = HoroscopeUiState.AwaitingBirthInput
        _structuredReadingState.value = AiReadingUiState.Idle
        _streamConsultationState.value = AiReadingUiState.Idle
        _evidenceInterpretationState.value = AiReadingUiState.Idle
        _requestedOpenBirthForm.value = true
        _currentDestination.value = AppDestination.KUNDALI
    }

    fun navigateTo(destination: AppDestination) {
        if (_uiState.value !is HoroscopeUiState.Success &&
            destination != AppDestination.HOME &&
            destination != AppDestination.KUNDALI &&
            destination != AppDestination.SAVED &&
            destination != AppDestination.CLASSICAL_LIBRARY
        ) {
            _requestedOpenBirthForm.value = true
            _currentDestination.value = AppDestination.KUNDALI
            _snackbarMessage.value = "Enter birth details and tap Generate Kundli first."
            return
        }
        when (destination) {
            AppDestination.TIME_MACHINE -> {
                _requestedLifeInsightsSection.value = "TIMELINE"
                _currentDestination.value = AppDestination.LIFE_INSIGHTS
            }
            AppDestination.API_EXPLORER -> {
                _requestedLifeInsightsSection.value = "SOURCES_PDF"
                _currentDestination.value = AppDestination.LIFE_INSIGHTS
            }
            else -> {
                _currentDestination.value = destination
            }
        }
    }

    fun navigateToLifeInsightsSection(sectionKey: String) {
        if (_uiState.value !is HoroscopeUiState.Success) {
            _requestedOpenBirthForm.value = true
            _currentDestination.value = AppDestination.KUNDALI
            _snackbarMessage.value = "Enter birth details and tap Generate Kundli first."
            return
        }
        _requestedLifeInsightsSection.value = sectionKey
        _currentDestination.value = AppDestination.LIFE_INSIGHTS
    }

    fun consumeLifeInsightsSectionRequest() {
        _requestedLifeInsightsSection.value = null
    }

    fun openClassicalCitation(citationId: String? = null) {
        _requestedCitationId.value = citationId
        _currentDestination.value = AppDestination.CLASSICAL_LIBRARY
    }

    fun consumeRequestedCitationId() {
        _requestedCitationId.value = null
    }

    fun navigateToNewChartForm() {
        _requestedOpenBirthForm.value = true
        _requestedFocusedToolId.value = null
        _currentDestination.value = AppDestination.KUNDALI
    }

    fun navigateToChartTool(toolId: String) {
        _requestedOpenBirthForm.value = false
        _requestedFocusedToolId.value = toolId
        _currentDestination.value = AppDestination.KUNDALI
    }

    fun consumeChartNavigationRequests() {
        _requestedOpenBirthForm.value = false
        _requestedFocusedToolId.value = null
    }

    fun toggleTheme() {
        _isDarkTheme.update { !it }
    }

    fun setTerminologyMode(mode: TerminologyMode) {
        _terminologyMode.value = mode
    }

    fun cycleTerminologyMode() {
        _terminologyMode.update { it.next() }
    }

    fun setChartStyle(style: KundaliChartStyle) {
        _chartStyle.value = style
    }

    fun setDivision(division: VargaDivision) {
        _selectedDivision.value = division
    }

    fun selectRasiNumber(rasiNumber: Int?) {
        _selectedRasiNumber.update { current ->
            if (current == rasiNumber) null else rasiNumber
        }
    }

    fun updateName(name: String) {
        _formState.update { it.copy(name = name, validationError = null) }
    }

    fun updateDate(date: String) {
        _formState.update { it.copy(date = date, validationError = null) }
    }

    fun updateTime(time: String) {
        _formState.update { it.copy(time = time, validationError = null) }
    }

    fun updatePlace(place: String) {
        _formState.update { it.copy(place = place, validationError = null) }
    }

    fun updateLatitude(lat: String) {
        _formState.update { it.copy(latitude = lat, validationError = null) }
    }

    fun updateLongitude(lon: String) {
        _formState.update { it.copy(longitude = lon, validationError = null) }
    }

    fun updateTimezone(tz: String) {
        _formState.update { it.copy(timezone = tz, validationError = null) }
    }

    fun applyCityPreset(preset: CityPreset) {
        _formState.update {
            it.copy(
                place = preset.name,
                latitude = preset.latitude.toString(),
                longitude = preset.longitude.toString(),
                timezone = preset.timezone.toString(),
                validationError = null
            )
        }
    }

    fun resetToDefaultBengaluru() {
        _formState.update {
            FormInputState(
                name = it.name,
                date = "",
                time = "",
                place = "Bengaluru",
                latitude = "12.9716",
                longitude = "77.5946",
                timezone = "5.5"
            )
        }
        _uiState.value = HoroscopeUiState.AwaitingBirthInput
    }

    fun calculateHoroscope(silentIfCachedAlreadyLoaded: Boolean = false) {
        val currentForm = _formState.value
        val validation = currentForm.validateForm()
        val request = when (validation) {
            is BirthValidationResult.Valid -> validation.request
            is BirthValidationResult.Invalid -> {
                _formState.update { it.copy(validationError = validation.primaryMessage) }
                return
            }
        }

        if (!silentIfCachedAlreadyLoaded) {
            _uiState.value = HoroscopeUiState.Loading
        }
        viewModelScope.launch {
            when (
                val result = repository.fetchHoroscope(
                    request = request,
                    personName = currentForm.name,
                    autoPersistProfile = true
                )
            ) {
                is HoroscopeCallResult.Success -> {
                    _uiState.value = HoroscopeUiState.Success(result.parsed)
                    _selectedRasiNumber.value = result.parsed.lagnaRasi.number
                    _structuredReadingState.value = AiReadingUiState.Success(
                        DeterministicLayerOneSynthesizer.buildLayerOneSynthesis(
                            parsed = result.parsed,
                            nativeName = currentForm.name.ifBlank { request.place },
                            mode = _terminologyMode.value
                        )
                    )
                    if (result.isFromOfflineCache && !silentIfCachedAlreadyLoaded) {
                        _snackbarMessage.value =
                            "Loaded ${currentForm.name.ifBlank { request.place }}'s chart from offline Room SQLite cache."
                    }
                    // Clear activeCloudDocId if birth details no longer match the loaded cloud chart
                    val currentCloudList = (cloudChartsState.value as? CloudChartsUiState.Success)?.charts.orEmpty()
                    val matchingCloud = currentCloudList.firstOrNull {
                        it.date == request.date && it.time == request.time && it.place.equals(request.place, ignoreCase = true)
                    }
                    _activeCloudDocId.value = matchingCloud?.id
                    if (!silentIfCachedAlreadyLoaded) {
                        _requestedOpenBirthForm.value = false
                        _currentDestination.value = AppDestination.HOME
                    }
                }
                is HoroscopeCallResult.Error -> {
                    if (!silentIfCachedAlreadyLoaded) {
                        _uiState.value = HoroscopeUiState.Error(
                            message = result.message,
                            statusCode = result.statusCode,
                            errorBody = result.errorBody
                        )
                    }
                }
            }
        }
    }

    /**
     * Real Dual-Chart Synastry Ephemeris Calculation:
     * Calls the live Jagannatha Hora REST API for the partner's exact birth date, time & city
     * to derive true sidereal Moon Nakshatra, Pada, Moon Rasi, Lagna, Navamsa & Mars House.
     */
    fun calculatePartnerSynastryChart(
        partnerName: String,
        date: String,
        time: String,
        place: String
    ) {
        val cleanDate = date.trim()
        val rawTime = time.trim()
        val cleanPlace = place.trim().ifBlank { _formState.value.place.ifBlank { "Bengaluru" } }
        if (!Regex("""^\d{4}-\d{2}-\d{2}$""").matches(cleanDate)) {
            _partnerSynastryState.value = PartnerSynastryUiState.Error("Enter partner birth date as YYYY-MM-DD (e.g., 1994-08-22).")
            return
        }
        val timeParts = rawTime.split(":")
        val normalizedTime = when (timeParts.size) {
            2 -> "%02d:%02d:00".format(timeParts[0].toIntOrNull() ?: 12, timeParts[1].toIntOrNull() ?: 0)
            3 -> "%02d:%02d:%02d".format(
                timeParts[0].toIntOrNull() ?: 12,
                timeParts[1].toIntOrNull() ?: 0,
                timeParts[2].toIntOrNull() ?: 0
            )
            else -> {
                _partnerSynastryState.value = PartnerSynastryUiState.Error("Enter partner birth time as HH:MM or HH:MM:SS (e.g., 10:15:00).")
                return
            }
        }

        val matchedCity = DEFAULT_CITY_PRESETS.firstOrNull {
            it.name.equals(cleanPlace, ignoreCase = true) ||
                cleanPlace.contains(it.name, ignoreCase = true) ||
                it.name.contains(cleanPlace, ignoreCase = true)
        }
        val fallbackForm = _formState.value
        val req = HoroscopeRequest(
            date = cleanDate,
            time = normalizedTime,
            latitude = matchedCity?.latitude ?: fallbackForm.latitude.toDoubleOrNull() ?: 12.9716,
            longitude = matchedCity?.longitude ?: fallbackForm.longitude.toDoubleOrNull() ?: 77.5946,
            timezone = matchedCity?.timezone ?: fallbackForm.timezone.toDoubleOrNull() ?: 5.5,
            place = matchedCity?.name ?: cleanPlace
        )

        val label = partnerName.trim().ifBlank { "Partner" }
        _partnerSynastryState.value = PartnerSynastryUiState.Loading(label)

        viewModelScope.launch {
            when (
                val result = repository.fetchHoroscope(
                    request = req,
                    personName = label,
                    autoPersistProfile = false
                )
            ) {
                is HoroscopeCallResult.Success -> {
                    val partnerParsed = result.parsed
                    val moon = partnerParsed.grahas.firstOrNull { it.id == "moon" }
                    val mars = partnerParsed.grahas.firstOrNull { it.id == "mars" }
                    val nakIdxFromLon = moon?.fullLongitude?.let { lon ->
                        (((lon % 360.0 + 360.0) % 360.0) / (360.0 / 27.0)).toInt().coerceIn(0, 26)
                    }
                    val nakIdxFromName = moon?.nakshatra?.let { starName ->
                        GlobalAstrologySuiteEngine.NAKSHATRA_NAMES.indexOfFirst {
                            starName.contains(it, ignoreCase = true)
                        }.takeIf { it >= 0 }
                    }
                    val finalNakIdx = nakIdxFromLon ?: nakIdxFromName ?: 0
                    val finalPada = moon?.pada?.coerceIn(1, 4) ?: moon?.fullLongitude?.let { lon ->
                        val rem = ((lon % 360.0 + 360.0) % 360.0) % (360.0 / 27.0)
                        ((rem / (360.0 / 108.0)).toInt() + 1).coerceIn(1, 4)
                    } ?: 1
                    val finalMoonRasi = moon?.rasi?.number ?: 1
                    val finalMarsHouse = mars?.house?.coerceIn(1, 12) ?: 1

                    _partnerSynastryState.value = PartnerSynastryUiState.Success(
                        partnerName = label,
                        partnerPlace = req.place,
                        parsed = partnerParsed,
                        nakshatraIndex = finalNakIdx,
                        pada = finalPada,
                        moonRasiNum = finalMoonRasi,
                        marsHouse = finalMarsHouse
                    )
                    _snackbarMessage.value =
                        "Calculated live ephemeris for $label: Moon in ${moon?.rasi?.sanskritName ?: "Rasi"} (${GlobalAstrologySuiteEngine.NAKSHATRA_NAMES[finalNakIdx]} P$finalPada), Mars H$finalMarsHouse."
                }
                is HoroscopeCallResult.Error -> {
                    _partnerSynastryState.value = PartnerSynastryUiState.Error(
                        "Partner ephemeris API failed: ${result.message}"
                    )
                }
            }
        }
    }

    fun generateStructuredJyotishReading() {
        if (_uiState.value !is HoroscopeUiState.Success) {
            _structuredReadingState.value =
                AiReadingUiState.Error("Calculate a horoscope first before generating an AI reading.")
            return
        }
        viewModelScope.launch {
            when (authGate.evaluateProtectedAction(ProtectedFeatureAction.GenerateStructuredAiReading)) {
                is ProtectedGateDecision.Allow -> executeStructuredJyotishReading()
                is ProtectedGateDecision.RequireSignInOrConsent -> {
                    // Contextual "Unlock AI Intelligence" dialog is now displayed with pending action stored.
                }
            }
        }
    }

    private fun executeStructuredJyotishReading() {
        val current = (_uiState.value as? HoroscopeUiState.Success)?.data ?: run {
            _structuredReadingState.value =
                AiReadingUiState.Error("Calculate a horoscope first before generating an AI reading.")
            return
        }

        val lang = _aiPreferredLanguage.value
        val prompt = buildChartContextPrompt(current) +
            "\n\nLANGUAGE & SIMPLICITY RULE (CRITICAL): ${lang.promptInstruction}\n" +
            "Provide a warm, easy-to-understand, jargon-free secondary prediction for this birth chart in ${lang.displayLabel} (${lang.nativeScriptLabel}) so the user clearly understands every life area."

        viewModelScope.launch {
            _structuredReadingState.value = AiReadingUiState.Loading
            try {
                val response = withTimeout(60_000L) {
                    structuredAiModel.generateContent(prompt)
                }
                val jsonString = response.text
                if (jsonString.isNullOrBlank()) {
                    _structuredReadingState.value =
                        AiReadingUiState.Error("Gemini returned an empty response.")
                    return@launch
                }

                // Parse raw JSON directly without regex or code fence stripping
                val json = JSONObject(jsonString)
                val remediesArr = json.optJSONArray("auspiciousRemedies")
                val remedies = if (remediesArr != null) {
                    (0 until remediesArr.length()).map { remediesArr.optString(it) }.filter { it.isNotBlank() }
                } else {
                    emptyList()
                }

                val reading = AiJyotishReading(
                    headline = json.optString("headline", "Simple Language Astrological Reading"),
                    personalityAndLagna = json.optString("personalityAndLagna", ""),
                    moonAndNakshatra = json.optString("moonAndNakshatra", ""),
                    soulPurposeAndKarakamsa = json.optString("soulPurposeAndKarakamsa", ""),
                    careerAndDharma = json.optString("careerAndDharma", ""),
                    wealthAndInduLagna = json.optString("wealthAndInduLagna", ""),
                    marriageAndUpapada = json.optString("marriageAndUpapada", ""),
                    yogasAndDoshaAnalysis = json.optString("yogasAndDoshaAnalysis", ""),
                    healthAndAyurvedaNadi = json.optString("healthAndAyurvedaNadi", ""),
                    dashaForecast = json.optString("dashaForecast", ""),
                    auspiciousRemedies = remedies
                )
                _structuredReadingState.value = AiReadingUiState.Success(reading)
            } catch (e: TimeoutCancellationException) {
                Log.e(TAG, "Gemini structured reading timed out", e)
                _structuredReadingState.value =
                    AiReadingUiState.Error("Generation timed out after 60 seconds. Please try again.")
            } catch (e: CancellationException) {
                throw e
            } catch (e: Exception) {
                Log.e(TAG, "Firebase AI structured reading failed", e)
                _structuredReadingState.value =
                    AiReadingUiState.Error(e.localizedMessage ?: "Failed to generate reading.")
            }
        }
    }

    fun runEvidenceBasedInterpretation(
        traditionId: String = _selectedInterpretationTraditionId.value,
        topic: InterpretationTopic = _selectedInterpretationTopic.value,
        customQuestion: String? = null
    ) {
        if (_uiState.value !is HoroscopeUiState.Success) {
            _evidenceInterpretationState.value =
                AiReadingUiState.Error("Calculate or load a verified birth chart before running the 12-step interpretation engine.")
            return
        }

        _selectedInterpretationTraditionId.value = traditionId
        _selectedInterpretationTopic.value = topic

        val action = ProtectedFeatureAction.RunEvidenceAiInterpretation(
            traditionId = traditionId,
            topic = topic,
            customQuestion = customQuestion
        )
        viewModelScope.launch {
            when (authGate.evaluateProtectedAction(action)) {
                is ProtectedGateDecision.Allow -> {
                    executeEvidenceBasedInterpretation(traditionId, topic, customQuestion)
                }
                is ProtectedGateDecision.RequireSignInOrConsent -> {
                    // Contextual "Unlock AI Intelligence" dialog opened; resumes automatically after auth.
                }
            }
        }
    }

    private fun executeEvidenceBasedInterpretation(
        traditionId: String,
        topic: InterpretationTopic,
        customQuestion: String?
    ) {
        val current = (_uiState.value as? HoroscopeUiState.Success)?.data ?: run {
            _evidenceInterpretationState.value =
                AiReadingUiState.Error("Calculate or load a verified birth chart before running the 12-step interpretation engine.")
            return
        }

        _selectedInterpretationTraditionId.value = traditionId
        _selectedInterpretationTopic.value = topic

        val lang = _aiPreferredLanguage.value
        val dossier = EvidencePipelineBuilder.buildDossier(
            parsed = current,
            traditionId = traditionId,
            topic = topic,
            customQuestion = customQuestion
        )
        val prompt = EvidencePipelineBuilder.buildGroundedAiPrompt(
            dossier = dossier,
            languageInstruction = lang.promptInstruction,
            languageDisplayLabel = lang.displayLabel
        )

        viewModelScope.launch {
            _evidenceInterpretationState.value = AiReadingUiState.Loading
            try {
                val response = withTimeout(60_000L) {
                    evidenceInterpretationAiModel.generateContent(prompt)
                }
                val jsonString = response.text
                if (jsonString.isNullOrBlank()) {
                    _evidenceInterpretationState.value =
                        AiReadingUiState.Error("AI model returned an empty response. No fallback prediction was substituted.")
                    return@launch
                }

                // Direct JSON parsing (no regex/code-fence stripping) + integrity audit
                val report = EvidenceAiInterpretationEngine.parseAndValidateJsonResponse(
                    dossier = dossier,
                    rawJson = jsonString,
                    languageLabel = lang.displayLabel
                )
                _evidenceInterpretationState.value = AiReadingUiState.Success(report)
            } catch (e: TimeoutCancellationException) {
                Log.e(TAG, "Evidence-based interpretation timed out", e)
                _evidenceInterpretationState.value =
                    AiReadingUiState.Error("Interpretation timed out after 60 seconds. Please try again.")
            } catch (e: CancellationException) {
                throw e
            } catch (e: Exception) {
                Log.e(TAG, "Firebase AI evidence interpretation failed", e)
                _evidenceInterpretationState.value =
                    AiReadingUiState.Error(e.localizedMessage ?: "Failed to generate evidence-based interpretation.")
            }
        }
    }

    fun askJyotishQuestionStream(question: String) {
        val trimmed = question.trim()
        if (trimmed.isBlank()) return
        viewModelScope.launch {
            when (authGate.evaluateProtectedAction(ProtectedFeatureAction.AskAiConsultation(trimmed))) {
                is ProtectedGateDecision.Allow -> executeAskJyotishQuestionStream(trimmed)
                is ProtectedGateDecision.RequireSignInOrConsent -> {
                    // Contextual "Unlock AI Intelligence" dialog opened; resumes automatically after auth.
                }
            }
        }
    }

    private fun executeAskJyotishQuestionStream(question: String) {
        val current = (_uiState.value as? HoroscopeUiState.Success)?.data
        val contextBlock = if (current != null) buildChartContextPrompt(current) else "No chart loaded yet."
        val lang = _aiPreferredLanguage.value
        val prompt = """
            You are a direct, honest astrology research explainer helping a user understand astrological concepts or verified chart placements in clear language.
            TARGET LANGUAGE & STYLE (MANDATORY): ${lang.promptInstruction}
            STRICT INTEGRITY RULES:
            - Never invent planetary positions, missing calculations, Sanskrit verses, or chapter numbers.
            - Never promise guaranteed future events.
            - Do not exaggerate positive or negative results; if evidence is mixed or contradictory, state that plainly.
            Ground every explanation strictly in the verified chart telemetry below:

            $contextBlock

            User Question or Term to Explain: $question
        """.trimIndent()

        viewModelScope.launch {
            _streamConsultationState.value = AiReadingUiState.Loading
            val accumulatedText = StringBuilder()
            try {
                withTimeout(60_000L) {
                    streamingAiModel.generateContentStream(prompt).collect { chunk ->
                        val chunkText = chunk.text.orEmpty()
                        accumulatedText.append(chunkText)
                        _streamConsultationState.value =
                            AiReadingUiState.Streaming(accumulatedText.toString())
                    }
                }
                if (accumulatedText.isNotBlank()) {
                    _streamConsultationState.value =
                        AiReadingUiState.Success(accumulatedText.toString())
                } else {
                    _streamConsultationState.value =
                        AiReadingUiState.Error("Model returned an empty response.")
                }
            } catch (e: TimeoutCancellationException) {
                Log.e(TAG, "Gemini streaming consultation timed out", e)
                _streamConsultationState.value =
                    AiReadingUiState.Error("Streaming consultation timed out after 60 seconds.")
            } catch (e: CancellationException) {
                throw e
            } catch (e: Exception) {
                Log.e(TAG, "Gemini streaming consultation failed", e)
                _streamConsultationState.value =
                    AiReadingUiState.Error(e.localizedMessage ?: "Streaming consultation failed.")
            }
        }
    }

    private fun buildChartContextPrompt(parsed: ParsedHoroscope): String {
        val profile = VedicShastraEngine.analyzeHoroscope(parsed)
        val metricsById = profile.planetMetrics
        val grahaLines = parsed.grahas.joinToString("\n") { g ->
            val m = metricsById[g.id]
            val extra = if (m != null) {
                ", KP_SubLord=${m.kpSubLord}, Shadbala=${m.shadbalaRupas}R(${m.shadbalaPercent}%), Avastha=${m.baladiAvastha}/${m.jagradadiAvastha}, Vargottama=${m.isVargottama}, PushkaraD9=${m.isPushkaraNavamsa}, Digbala=${m.hasDigbala}, Lordships=${m.ruledHouses}(${m.functionalNature})"
            } else ""
            "- ${g.name} (${g.sanskritName}): Rasi=${g.rasi.sanskritName} (${g.rasi.englishName}), House=${g.house}, Deg=${g.formattedDegree}, Nakshatra=${g.nakshatra} (Pada ${g.pada ?: 1}, Lord ${g.nakshatraLord}), Navamsa(D9)=${g.navamsaRasi.sanskritName}, Retrograde=${g.isRetrograde}, Combust=${g.isCombust}, Karaka=${g.karaka.ifBlank { "none" }}, Dignity=${g.dignity.ifBlank { "neutral" }}$extra"
        }
        val activeMaha = parsed.dashas.firstOrNull { it.isCurrent } ?: parsed.dashas.firstOrNull()
        val antardashas = if (activeMaha != null) {
            VedicShastraEngine.computeAntardashas(activeMaha)
        } else emptyList()
        val activeBhukti = antardashas.firstOrNull { it.isCurrent } ?: antardashas.firstOrNull()
        val pratyantardashas = if (activeBhukti != null) {
            GlobalAstrologySuiteEngine.computePratyantardashas(activeBhukti)
        } else emptyList()
        val activePd = pratyantardashas.firstOrNull { it.isCurrent } ?: pratyantardashas.firstOrNull()
        val yoginiDashas = GlobalAstrologySuiteEngine.computeYoginiDashas(parsed)
        val activeYogini = yoginiDashas.firstOrNull { it.isCurrent } ?: yoginiDashas.firstOrNull()

        val gochara = GlobalAstrologySuiteEngine.computeLiveGochara(parsed)
        val gocharaLine = gochara.planets.joinToString(", ") {
            "${it.grahaName}=${it.transitRasi.sanskritName}(H${it.houseFromMoon} from Moon, ${if (it.isBeneficFromMoon) "Shubha" else if (it.isVedhaObstructed) "Vedha" else "Neutral"}, ${it.savBindusInSign}pts)"
        }
        val kpCusps = GlobalAstrologySuiteEngine.computeKpCuspalMatrix(parsed)
        val kpCuspLine = kpCusps.joinToString(", ") {
            "Cusp${it.houseNumber}=${it.cuspRasi.shortCode} ${it.cuspDegreeFormatted}(Star:${it.starLord}, Sub:${it.subLord}, SSL:${it.subSubLord}, Sig:[${it.primarySignificators}])"
        }
        val varshaphal = GlobalAstrologySuiteEngine.computeVarshaphal(parsed, java.time.LocalDate.now().year)
        val muhurta = GlobalAstrologySuiteEngine.computeDailyMuhurtaAndHora(parsed)
        val jaiminiChara = DeepGlobalShastraEngine.computeJaiminiCharaDashaAndArgala(parsed)
        val activeCharaDasha = jaiminiChara.charaDashas.firstOrNull { it.isCurrent } ?: jaiminiChara.charaDashas.firstOrNull()
        val kpHorary = DeepGlobalShastraEngine.computeKpHoraryReport(108, parsed)
        val rpLine = kpHorary.rulingPlanets.joinToString(", ") { "${it.first}=${it.second}" }
        val btr = SpecialistPhaseOneEngine.computeBtrAnalysis(parsed, 0)
        val sudarshana = SpecialistPhaseOneEngine.computeSudarshanaAndDrishti(parsed)
        val topSphutaDrishti = sudarshana.topSphutaDrishtis.take(8).joinToString(", ") {
            "${it.aspectingGraha}->${it.targetGraha}(${"%.1f".format(it.angularSeparationDeg)}°=${it.virupas}v ${it.aspectTypeLabel})"
        }
        val grahaYuddhaSummary = if (!sudarshana.grahaYuddha.isWarActive) {
            "None (${sudarshana.grahaYuddha.planetA}/${sudarshana.grahaYuddha.planetB} at ${sudarshana.grahaYuddha.separationDegrees}°)"
        } else {
            "Active War: ${sudarshana.grahaYuddha.planetA} vs ${sudarshana.grahaYuddha.planetB} (${sudarshana.grahaYuddha.separationDegrees}° sep, Victor=${sudarshana.grahaYuddha.victorPlanet})"
        }
        val activeSudarshanaHouseItem = sudarshana.houses.firstOrNull { it.houseNumber == sudarshana.activeSudarshanaYearHouse }
        val kpPoints = sudarshana.karmicPoints
        val sbcKakshya = SpecialistPhaseTwoEngine.computeSarvatobhadraAndKakshya(parsed)
        val kakshyaSummary = sbcKakshya.kakshyaTransits.joinToString(", ") {
            "${it.grahaName}=${it.transitRasi.shortCode}(Kakshya#${it.kakshyaIndex} ${it.kakshyaLord}:${if (it.hasBinduInKakshya) "Bindu" else "Rekha"})"
        }
        val pindaSummary = sbcKakshya.shodhanaRows.joinToString(", ") {
            "${it.grahaName}:SodyaPinda=${it.sodyaPinda}(Star:${it.triggerNakshatraName})"
        }
        val condKalachakra = SpecialistPhaseTwoEngine.computeConditionalAndKalachakraDashas(parsed)
        val activeKalachakra = condKalachakra.kalachakraPeriods.firstOrNull { it.isCurrent } ?: condKalachakra.kalachakraPeriods.firstOrNull()
        val activeAshtottari = condKalachakra.ashtottariPeriods.firstOrNull { it.isCurrent } ?: condKalachakra.ashtottariPeriods.firstOrNull()
        val westernTajika = SpecialistPhaseTwoEngine.computeGlobalWesternHellenisticTajika(parsed)
        val lotsSummary = westernTajika.hermeticLots.take(4).joinToString(", ") {
            "${it.lotName.substringBefore(" (")}=${it.siderealRasi.shortCode} ${it.degreeFormatted}(H${it.houseFromLagna})"
        }
        val tajikaSummary = westernTajika.tajikaYogas.take(4).joinToString(", ") {
            "${it.yogaName}(${it.fasterPlanet}->${it.slowerPlanet}, orb=${it.exactOrbDegrees}°)"
        }
        val bnnReport = SpecialistPhaseThreeEngine.computeBhriguNandiNadi(parsed)
        val bnnKarakaSummary = bnnReport.coreKarakaReadings.joinToString(" | ") {
            "${it.karakaTitle.substringBefore(" (")}:${it.grahaName} in ${it.natalSign.shortCode}(Seq:${it.chronologicalSequence})"
        }
        val pakshiKota = SpecialistPhaseThreeEngine.computePanchapakshiAndKotaChakra(parsed)
        val midpointsStars = SpecialistPhaseThreeEngine.computeHarmonicMidpointsAndFixedStars(parsed)
        val midpointSummary = midpointsStars.midpointHits.take(4).joinToString(", ") {
            "${it.cosmobiologyFormula} (orb=${it.exactOrbDegrees}°)"
        }
        val fixedStarSummary = midpointsStars.fixedStarConjunctions.take(4).joinToString(", ") {
            "${it.starName}(${it.sanskritYogataraName}) conj ${it.conjunctNatalPoint}"
        }

        val dashaLines = parsed.dashas.joinToString("\n") { d ->
            "- ${d.lord} Mahadasha: ${d.startDate} to ${d.endDate} (${d.durationYears})${if (d.isCurrent) " [CURRENT]" else ""}"
        }
        val jaimini = profile.jaiminiPoints
        val karakaLines = jaimini.charaKarakas.joinToString(", ") { ck ->
            "${ck.code}(${ck.sanskritTitle})=${ck.grahaName} in ${ck.rasiName}(D9:${ck.navamsaName})"
        }
        val yogaLines = profile.classicalYogas.joinToString("\n") { y ->
            "- ${y.name} [${y.sanskritCategory} - ${y.strengthLabel}]: ${y.effectSummary}"
        }
        val savHouseLines = profile.ashtakavarga.houseBindus.joinToString(", ") { hb ->
            "H${hb.houseNumber}(${hb.rasi.shortCode})=${hb.bindus}pts"
        }
        val strongestHouse = profile.ashtakavarga.houseBindus.maxByOrNull { it.bindus }?.houseNumber ?: 1
        val weakestHouse = profile.ashtakavarga.houseBindus.minByOrNull { it.bindus }?.houseNumber ?: 12
        val avk = profile.avakahada

        return """
            Terminology Preference: ${_terminologyMode.value.label} (${_terminologyMode.value.description})
            Native Name: ${_formState.value.name.ifBlank { "Native" }}
            Birth Details: Place=${parsed.request.place}, Date=${parsed.request.date}, Time=${parsed.request.time}, Lat=${parsed.request.latitude}, Lon=${parsed.request.longitude}, Timezone=${BirthDataValidator.formatUtcOffset(parsed.request.timezone)}
            Astronomical Calibration: JulianDay=${avk.julianDay}, LMT_Correction=${avk.localMeanTimeOffset}, SiderealMode=${avk.ayanamsaStandard}
            Ascendant (Lagna): ${parsed.lagnaRasi.sanskritName} (${parsed.lagnaRasi.englishName}) ${parsed.lagnaDegreeFormatted} | Navamsa Lagna (D-9): ${parsed.navamsaLagnaRasi.sanskritName}
            Birth Time Rectification (BTR) & D-60 Shastiamsha: PranapadaLagna=${btr.pranapadaRasi.sanskritName} (${btr.pranapadaDegreeFormatted}, Aligned=${btr.isPranapadaAligned}), KundaLagna=${btr.kundaRasi.sanskritName} (Aligned=${btr.isKundaAligned}), BirthTattwa=${btr.birthTattwa}, D60_Shastiamsha=${btr.d60ShastiamshaDeity} (${btr.d60Nature}), RectificationScore=${btr.currentAlignmentScore}%, BestRectifiedCandidate=${btr.recommendedCandidate.formattedTime} (${btr.recommendedCandidate.alignmentScore}%)
            Panchanga & Muhurta: Vara=${parsed.panchanga.vara}, Tithi=${parsed.panchanga.tithi}, Nakshatra=${parsed.panchanga.nakshatra}, Yoga=${parsed.panchanga.yoga}, Karana=${parsed.panchanga.karana}, Ayanamsa=${parsed.panchanga.ayanamsa}, NatalHora=${muhurta.activeHoraLord}, RahuKaal=${muhurta.rahuKaal}, Abhijit=${muhurta.abhijitMuhurta}
            Avakahada & Ghataka Chakra: Varna=${avk.varna}, Vashya=${avk.vashya}, Yoni=${avk.yoni}, Gana=${avk.gana}, Nadi=${avk.nadi}, Paya=${avk.paya}, Tatva=${avk.tatva}, Namakshar=${avk.namakshar}, Deity=${avk.nakshatraDeity} | Ghataka Caution: Rasi=${avk.ghatakaRasi}, Tithi=${avk.ghatakaTithi}, Vara=${avk.ghatakaVara}, Star=${avk.ghatakaNakshatra}
            Sudarshana Chakra (3-Ring Synthesis) & Vulnerable Points: ActiveSudarshanaYear=Age ${sudarshana.nativeAgeYears} (House H${sudarshana.activeSudarshanaYearHouse}: ${activeSudarshanaHouseItem?.synthesisNote ?: ""}) | 22nd Drekkana (Khara)=${kpPoints.khara22ndDrekkanaSign.sanskritName} (Lord ${kpPoints.khara22ndDrekkanaLord}, ${kpPoints.drekkanaNature}) | 64th Navamsa from Lagna=${kpPoints.navamsa64thFromLagnaSign.sanskritName} (Lord ${kpPoints.navamsa64thFromLagnaLord}) | 64th Navamsa from Moon=${kpPoints.navamsa64thFromMoonSign.sanskritName} (Lord ${kpPoints.navamsa64thFromMoonLord}) | MrityuBhaga=${kpPoints.mrityuBhagaStatus} | Graha Yuddha: $grahaYuddhaSummary
            Sphuta Drishti (Exact Longitudinal Aspect Strengths in Virupas, max 60v): $topSphutaDrishti
            Bhrigu Nandi Nadi (BNN Directional Trines & Degree Chronology): $bnnKarakaSummary | BhriguBindu=${bnnReport.bhriguBinduRasi.sanskritName} ${bnnReport.bhriguBinduDegreeFormatted}
            Panchapakshi Shastra & Kota Chakra (28-Nakshatra Fortress): BirthBird=${pakshiKota.birthBird.englishName} (${pakshiKota.birthBird.sanskritTamilName}, Paksha=${pakshiKota.birthPakshaLabel}, CurrentState=${pakshiKota.currentActiveState} ${pakshiKota.currentPowerPercent}%) | KotaSwami=${pakshiKota.kotaSwamiLord}, KotaPala=${pakshiKota.kotaPalaGuard}, Protection=${pakshiKota.kotaProtectionScore}% (${pakshiKota.kotaVerdictBadge})
            Cosmobiology 90° Midpoints, Harmonics & Fixed Stars: DominantHarmonic=${midpointsStars.dominantHarmonicTitle} | TopMidpoints: $midpointSummary | FixedStars: $fixedStarSummary
            Sarvatobhadra Chakra (28-Star Vedha), 3°45' Kakshya Transits & Sodya Pinda: NatalStar28=${sbcKakshya.natalStar28} | Kakshyas: $kakshyaSummary | Shodhana Sodya Pinda & Trigger Stars: $pindaSummary
            Kalachakra & Conditional Ashtottari (108-Yr) Dashas: KalachakraGroup=${condKalachakra.kalachakraGroup}, DehaRasi=${condKalachakra.dehaRasi.sanskritName}, JeevaRasi=${condKalachakra.jeevaRasi.sanskritName}, ActiveKalachakra=${activeKalachakra?.rasi?.sanskritName ?: "N/A"} (${activeKalachakra?.gatiName ?: ""}: ${activeKalachakra?.startDate ?: ""} to ${activeKalachakra?.endDate ?: ""}) | AshtottariApplicable=${condKalachakra.isAshtottariApplicable}, ActiveAshtottari=${activeAshtottari?.lord ?: "N/A"} (Bhukti:${activeAshtottari?.activeAntardashaLord ?: ""})
            Global Western Tropical, Hellenistic Sect, Hermetic Lots & Tajika 16-Yogas: Sect=${westernTajika.sectTitle} (SectLight=${westernTajika.sectLight}, Benefic=${westernTajika.sectBenefic}) | AnnualProfection=Age ${westernTajika.profectedAge} H${westernTajika.profectedHouseNumber} (${westernTajika.profectedRasi.sanskritName}, TimeLord=${westernTajika.timeLordOfTheYear}) | HermeticLots: $lotsSummary | TajikaYogas: $tajikaSummary
            Jaimini Chara Karakas: $karakaLines
            Jaimini Special Lagnas, Chara Dasha & Argala: Arudha Lagna (AL)=${jaimini.arudhaLagna.sanskritName}, Upapada Lagna (UL)=${jaimini.upapadaLagna.sanskritName}, Indu Lagna (Wealth)=${jaimini.induLagna.sanskritName}, Bhrigu Bindu=${jaimini.bhriguBinduFormatted} (H${jaimini.bhriguBinduHouse}), Yogi=${jaimini.yogiPointFormatted} (${jaimini.yogiNakshatra}, Lord ${jaimini.yogiLord}), Avayogi Lord=${jaimini.avayogiLord} | Active Jaimini Chara Dasha: ${activeCharaDasha?.rasi?.sanskritName ?: "N/A"} (${activeCharaDasha?.startDate ?: ""} to ${activeCharaDasha?.endDate ?: ""}) | Rasi Drishti on Lagna: ${jaiminiChara.rasiDrishtiOnLagna} | Argala: ${jaiminiChara.primaryArgalaSummary}
            KP 12-Bhava Cuspal Sub-Lords & Significators: $kpCuspLine | KP Ruling Planets (RP): $rpLine
            Sarvashtakavarga (SAV ${profile.ashtakavarga.totalBindus} Total): $savHouseLines | Strongest House=H$strongestHouse, Weakest House=H$weakestHouse | Purushartha Bindus: Dharma=${profile.ashtakavarga.dharmaTotal}, Artha=${profile.ashtakavarga.arthaTotal}, Kama=${profile.ashtakavarga.kamaTotal}, Moksha=${profile.ashtakavarga.mokshaTotal}
            Planetary Positions (D-1, D-9, KP Sub-Lords, Shadbala, Avasthas):
            $grahaLines
            Live Gochara Transits (${gochara.referenceDate}) & Sade Sati: ${gochara.sadeSatiStatus} (${gochara.sadeSatiPhaseDetail}) | ${gochara.jupiterTransitSummary} | ${gochara.rahuKetuAxisSummary} | Transits: $gocharaLine
            Tajika Varshaphal (${varshaphal.targetYear}, Age ${varshaphal.nativeAge}): VarshaLagna=${varshaphal.varshaLagna.sanskritName}, Muntha=${varshaphal.munthaRasi.sanskritName} (H${varshaphal.munthaHouseFromNatalLagna}), Varsheshwara=${varshaphal.varsheshwaraLord}
            Detected Classical Yogas & Doshas:
            $yogaLines
            Vimshottari Mahadashas:
            $dashaLines
            Current Active Dasha Hierarchy (MD -> AD -> PD): ${activeMaha?.lord ?: "N/A"} Mahadasha -> ${activeBhukti?.bhuktiLord ?: "N/A"} Antardasha -> ${activePd?.pratyantarLord ?: "N/A"} Pratyantardasha (${activePd?.startDate ?: ""} to ${activePd?.endDate ?: ""}) | Active Yogini Dasha: ${activeYogini?.yoginiName ?: "N/A"} (${activeYogini?.planetaryLord ?: ""})
            ${buildMatchedGranthaVersesContext(parsed)}
            ${ShastraRuleAndPredictionEngine.buildThirtyFiveGranthaAiContextBlock(parsed)}
        """.trimIndent()
    }

    private fun buildMatchedGranthaVersesContext(parsed: ParsedHoroscope): String {
        val matched = buildList {
            bphsVerses.value.forEach { v ->
                val ev = com.example.data.model.ShastraChartMatchEvaluator.evaluate(v.chartRuleKey, v.verseReference, v.titleEnglish, parsed)
                if (ev.isMatched) add("[#30 BPHS ${v.verseReference}] ${v.titleEnglish} -> ${ev.matchReason}")
            }
            brihatSamhitaVerses.value.forEach { v ->
                val ev = com.example.data.model.ShastraChartMatchEvaluator.evaluate(v.chartRuleKey, v.verseReference, v.titleEnglish, parsed)
                if (ev.isMatched) add("[#31 Brihat Samhita ${v.verseReference}] ${v.titleEnglish} -> ${ev.matchReason}")
            }
            phaladeepikaVerses.value.forEach { v ->
                val ev = com.example.data.model.ShastraChartMatchEvaluator.evaluate(v.chartRuleKey, v.verseReference, v.titleEnglish, parsed)
                if (ev.isMatched) add("[#32 Phaladeepika ${v.verseReference}] ${v.titleEnglish} -> ${ev.matchReason}")
            }
            saravaliVerses.value.forEach { v ->
                val ev = com.example.data.model.ShastraChartMatchEvaluator.evaluate(v.chartRuleKey, v.verseReference, v.titleEnglish, parsed)
                if (ev.isMatched) add("[#33 Saravali ${v.verseReference}] ${v.titleEnglish} -> ${ev.matchReason}")
            }
            jatakaParijataVerses.value.forEach { v ->
                val ev = com.example.data.model.ShastraChartMatchEvaluator.evaluate(v.chartRuleKey, v.verseReference, v.titleEnglish, parsed)
                if (ev.isMatched) add("[#34 Jataka Parijata ${v.verseReference}] ${v.titleEnglish} -> ${ev.matchReason}")
            }
            decaShastraVerses.value.forEach { v ->
                val ev = com.example.data.model.ShastraChartMatchEvaluator.evaluate(v.chartRuleKey, v.verseReference, v.titleEnglish, parsed)
                if (ev.isMatched) add("[${v.granthaCode} ${v.verseReference}] ${v.titleEnglish} -> ${ev.matchReason}")
            }
        }.take(24)
        return "Strictly Chart-Matched Shastra Verses (${matched.size} active rules shown; unmatched verses excluded):\n" +
            matched.joinToString("\n")
    }

    /**
     * Public chart save action: always saves locally to Room DB without requiring sign-in,
     * and additionally syncs to Cloud Firestore automatically if the user has a valid
     * authenticated session.
     */
    fun saveCurrentHoroscope(customTitle: String = "") {
        val current = (_uiState.value as? HoroscopeUiState.Success)?.data ?: return
        val currentForm = _formState.value
        val activeProfile = birthProfiles.value.firstOrNull { it.id == _activeProfileId.value }

        viewModelScope.launch {
            repository.saveHoroscope(
                title = customTitle,
                parsed = current,
                personName = currentForm.name,
                relationshipTag = activeProfile?.relationshipTag ?: "Self",
                notes = activeProfile?.notes ?: ""
            )
            when (authGate.verifyDirectProtectedAccess(requiresAiConsent = false)) {
                is ProtectedGateDecision.Allow -> {
                    executeCloudSyncForCurrentHoroscope(customTitle)
                }
                is ProtectedGateDecision.RequireSignInOrConsent -> {
                    _snackbarMessage.value =
                        "Saved ${currentForm.name.ifBlank { current.request.place }} locally on this device (Guest mode). Sign in anytime to sync across devices."
                }
            }
        }
    }

    /**
     * Explicit Cloud Firestore sync action (e.g. clicking "Sync" in the AI Interpretation
     * workspace or Saved Charts). Requests contextual sign-in if Guest and resumes cloud
     * sync automatically once authenticated.
     */
    fun requestCloudSyncCurrentHoroscope(customTitle: String = "") {
        if (_uiState.value !is HoroscopeUiState.Success) {
            _snackbarMessage.value = "Calculate or load a chart before syncing to Cloud Firestore."
            return
        }
        viewModelScope.launch {
            when (authGate.evaluateProtectedAction(ProtectedFeatureAction.SyncChartToCloud(customTitle))) {
                is ProtectedGateDecision.Allow -> executeCloudSyncForCurrentHoroscope(customTitle)
                is ProtectedGateDecision.RequireSignInOrConsent -> {
                    // Contextual sign-in dialog shown; resumes cloud sync automatically upon login.
                }
            }
        }
    }

    private fun executeCloudSyncForCurrentHoroscope(customTitle: String = "") {
        val current = (_uiState.value as? HoroscopeUiState.Success)?.data ?: return
        val currentForm = _formState.value
        val aiSummary = (_evidenceInterpretationState.value as? AiReadingUiState.Success)?.data?.executiveSummary
            ?: (_structuredReadingState.value as? AiReadingUiState.Success)?.data?.toPlainSummary()
            ?: (_streamConsultationState.value as? AiReadingUiState.Success)?.data
        val activeProfile = birthProfiles.value.firstOrNull { it.id == _activeProfileId.value }

        viewModelScope.launch {
            // Ensure local copy is always preserved alongside cloud sync
            repository.saveHoroscope(
                title = customTitle,
                parsed = current,
                personName = currentForm.name,
                relationshipTag = activeProfile?.relationshipTag ?: "Self",
                notes = activeProfile?.notes ?: ""
            )

            val existingCloudCharts = (cloudChartsState.value as? CloudChartsUiState.Success)?.charts.orEmpty()
            val existingDocId = _activeCloudDocId.value?.takeIf { id ->
                existingCloudCharts.any {
                    it.id == id &&
                        it.date == current.request.date &&
                        it.time == current.request.time &&
                        it.place.equals(current.request.place, ignoreCase = true)
                }
            } ?: existingCloudCharts.firstOrNull {
                it.date == current.request.date &&
                    it.time == current.request.time &&
                    it.place.equals(current.request.place, ignoreCase = true)
            }?.id

            if (existingDocId != null && !aiSummary.isNullOrBlank()) {
                val updateRes = cloudRepository.updateHoroscopeAiReading(
                    horoscopeId = existingDocId,
                    aiReading = aiSummary
                )
                if (updateRes.isSuccess) {
                    _activeCloudDocId.value = existingDocId
                    _snackbarMessage.value =
                        "Updated Cloud Firestore chart for ${currentForm.name.ifBlank { current.request.place }} with latest AI interpretation."
                } else {
                    _snackbarMessage.value =
                        "Saved locally on device; Cloud update error: ${updateRes.exceptionOrNull()?.localizedMessage ?: "Failed"}"
                }
            } else if (existingDocId != null) {
                _activeCloudDocId.value = existingDocId
                _snackbarMessage.value =
                    "Chart for ${currentForm.name.ifBlank { current.request.place }} is already synced to Cloud Firestore."
            } else {
                val cloudRes = cloudRepository.saveParsedHoroscopeToCloud(
                    title = customTitle.ifBlank { "${currentForm.name.ifBlank { current.request.place }} • ${current.request.place} (${current.request.date})" },
                    parsed = current,
                    aiReading = aiSummary
                )
                if (cloudRes.isSuccess) {
                    _activeCloudDocId.value = cloudRes.getOrNull()
                    _snackbarMessage.value =
                        "Saved ${currentForm.name.ifBlank { current.request.place }} locally & synced to Cloud Firestore."
                } else {
                    _snackbarMessage.value =
                        "Saved locally on device; Cloud sync error: ${cloudRes.exceptionOrNull()?.localizedMessage ?: "Failed"}"
                }
            }
        }
    }

    fun loadBirthProfileOffline(profile: BirthChartProfileEntity) {
        _activeProfileId.value = profile.id
        _formState.value = FormInputState(
            name = profile.name,
            date = profile.date,
            time = profile.time,
            latitude = profile.latitude.toString(),
            longitude = profile.longitude.toString(),
            timezone = profile.timezone.toString(),
            place = profile.place
        )
        viewModelScope.launch {
            repository.touchBirthProfileUsed(profile.id)
            val cachedParsed = repository.parseBirthProfileOffline(profile)
            if (cachedParsed != null) {
                _uiState.value = HoroscopeUiState.Success(cachedParsed)
                _selectedRasiNumber.value = cachedParsed.lagnaRasi.number
                _structuredReadingState.value = AiReadingUiState.Success(
                    DeterministicLayerOneSynthesizer.buildLayerOneSynthesis(
                        parsed = cachedParsed,
                        nativeName = profile.name,
                        mode = _terminologyMode.value
                    )
                )
                _currentDestination.value = AppDestination.HOME
                _snackbarMessage.value =
                    "Loaded ${profile.name} (${profile.place}) instantly from offline Room Database."
                // Refresh silently in background if online
                calculateHoroscope(silentIfCachedAlreadyLoaded = true)
            } else {
                _currentDestination.value = AppDestination.KUNDALI
                _snackbarMessage.value = "Loaded ${profile.name}'s birth profile. Calculating Kundli…"
                calculateHoroscope(silentIfCachedAlreadyLoaded = false)
            }
        }
    }

    fun saveCurrentFormToOfflineProfile(
        relationshipTag: String = "Self",
        notes: String = "",
        setAsDefault: Boolean = false,
        isFavorite: Boolean = true
    ) {
        val currentForm = _formState.value
        val validation = currentForm.validateForm()
        val req = when (validation) {
            is BirthValidationResult.Valid -> validation.request
            is BirthValidationResult.Invalid -> {
                _formState.update { it.copy(validationError = validation.primaryMessage) }
                return
            }
        }
        val currentParsed = (_uiState.value as? HoroscopeUiState.Success)?.data?.takeIf {
            it.request.date == req.date && it.request.time == req.time &&
                it.request.place.equals(req.place, ignoreCase = true)
        }
        viewModelScope.launch {
            val savedId = repository.saveOrUpdateBirthProfile(
                name = currentForm.name.ifBlank { req.place },
                relationshipTag = relationshipTag,
                date = req.date,
                time = req.time,
                latitude = req.latitude,
                longitude = req.longitude,
                timezone = req.timezone,
                place = req.place,
                notes = notes,
                isDefaultProfile = setAsDefault,
                isFavorite = isFavorite,
                parsedHoroscope = currentParsed
            )
            _activeProfileId.value = savedId
            _snackbarMessage.value =
                "Saved '${currentForm.name.ifBlank { req.place }}' to offline Room Birth Profiles${if (setAsDefault) " (Default Startup Profile)" else ""}."
        }
    }

    fun saveOrUpdateOfflineProfile(
        id: Long = 0L,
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
        isFavorite: Boolean,
        loadImmediately: Boolean = true
    ) {
        val lat = latitude.trim().toDoubleOrNull()
        val lon = longitude.trim().toDoubleOrNull()
        val tz = timezone.trim().toDoubleOrNull()
        if (name.isBlank() || date.isBlank() || time.isBlank() || place.isBlank() ||
            lat == null || lon == null || tz == null ||
            lat !in -90.0..90.0 || lon !in -180.0..180.0 || tz !in -14.0..14.0
        ) {
            _snackbarMessage.value = "Please enter valid Name, Date, Time, Place, Latitude, Longitude, and Timezone."
            return
        }

        val currentParsed = (_uiState.value as? HoroscopeUiState.Success)?.data?.takeIf {
            it.request.date == date.trim() && it.request.time == time.trim() &&
                it.request.place.equals(place.trim(), ignoreCase = true)
        }

        viewModelScope.launch {
            val savedId = repository.saveOrUpdateBirthProfile(
                id = id,
                name = name.trim(),
                relationshipTag = relationshipTag,
                date = date.trim(),
                time = time.trim(),
                latitude = lat,
                longitude = lon,
                timezone = tz,
                place = place.trim(),
                notes = notes.trim(),
                isDefaultProfile = isDefaultProfile,
                isFavorite = isFavorite,
                parsedHoroscope = currentParsed
            )
            _activeProfileId.value = savedId
            if (loadImmediately) {
                _formState.value = FormInputState(
                    name = name.trim(),
                    date = date.trim(),
                    time = time.trim(),
                    latitude = lat.toString(),
                    longitude = lon.toString(),
                    timezone = tz.toString(),
                    place = place.trim()
                )
                calculateHoroscope(silentIfCachedAlreadyLoaded = false)
            }
            _snackbarMessage.value = "Saved offline birth profile for ${name.trim()} in Room DB."
        }
    }

    fun setDefaultBirthProfile(profile: BirthChartProfileEntity) {
        viewModelScope.launch {
            repository.setDefaultBirthProfile(profile.id)
            _activeProfileId.value = profile.id
            _snackbarMessage.value = "'${profile.name}' set as Default Startup Profile."
        }
    }

    fun toggleBirthProfileFavorite(profile: BirthChartProfileEntity) {
        viewModelScope.launch {
            repository.toggleBirthProfileFavorite(profile.id, !profile.isFavorite)
        }
    }

    fun deleteBirthProfile(id: Long) {
        viewModelScope.launch {
            repository.deleteBirthProfile(id)
            if (_activeProfileId.value == id) {
                _activeProfileId.value = null
            }
            _snackbarMessage.value = "Deleted offline birth profile."
        }
    }

    fun loadSavedHoroscope(entity: SavedHoroscopeEntity) {
        _formState.value = FormInputState(
            name = entity.personName.ifBlank { entity.title.substringBefore("•").trim().ifBlank { "Birth Chart" } },
            date = entity.date,
            time = entity.time,
            latitude = entity.latitude.toString(),
            longitude = entity.longitude.toString(),
            timezone = entity.timezone.toString(),
            place = entity.place
        )
        viewModelScope.launch {
            val parsed = repository.parseSavedEntity(entity)
            _uiState.value = HoroscopeUiState.Success(parsed)
            _selectedRasiNumber.value = parsed.lagnaRasi.number
            _currentDestination.value = AppDestination.HOME
            _snackbarMessage.value = "Loaded saved chart for ${entity.place} from Room DB."
        }
    }

    fun loadCloudHoroscope(record: CloudHoroscopeRecord) {
        _activeCloudDocId.value = record.id
        _formState.value = FormInputState(
            name = record.title.substringBefore("•").trim().ifBlank { "Birth Chart" },
            date = record.date,
            time = record.time,
            latitude = record.latitude.toString(),
            longitude = record.longitude.toString(),
            timezone = record.timezone.toString(),
            place = record.place
        )
        viewModelScope.launch {
            val entity = SavedHoroscopeEntity(
                title = record.title,
                date = record.date,
                time = record.time,
                latitude = record.latitude,
                longitude = record.longitude,
                timezone = record.timezone,
                place = record.place,
                rawJsonResponse = record.rawJsonResponse,
                lagnaName = record.lagnaName,
                moonRasiName = record.moonRasiName,
                nakshatraName = record.nakshatraName,
                httpStatusCode = 200,
                responseTimeMs = 0L
            )
            val parsed = repository.parseSavedEntity(entity)
            _uiState.value = HoroscopeUiState.Success(parsed)
            _selectedRasiNumber.value = parsed.lagnaRasi.number
            if (!record.aiReading.isNullOrBlank()) {
                _streamConsultationState.value = AiReadingUiState.Success(record.aiReading)
            }
            _currentDestination.value = AppDestination.HOME
            _snackbarMessage.value = "Loaded Cloud Firestore chart for ${record.place}."
        }
    }

    fun deleteSavedHoroscope(id: Long) {
        viewModelScope.launch {
            repository.deleteSavedHoroscope(id)
            _snackbarMessage.value = "Removed local chart."
        }
    }

    fun resetAllOfflineSavedCharts() {
        viewModelScope.launch {
            repository.clearAllOfflineCharts()
            _activeProfileId.value = null
            _activeCloudDocId.value = null
            _partnerSynastryState.value = PartnerSynastryUiState.Idle
            _formState.value = FormInputState(
                name = initialUserName?.takeIf { it.isNotBlank() } ?: ""
            )
            _structuredReadingState.value = AiReadingUiState.Idle
            _streamConsultationState.value = AiReadingUiState.Idle
            _evidenceInterpretationState.value = AiReadingUiState.Idle
            _uiState.value = HoroscopeUiState.AwaitingBirthInput
            _requestedOpenBirthForm.value = true
            _currentDestination.value = AppDestination.KUNDALI
            _snackbarMessage.value = "All offline saved chart data has been reset."
        }
    }

    fun toggleSavedHoroscopeFavorite(entity: SavedHoroscopeEntity) {
        viewModelScope.launch {
            repository.toggleSavedHoroscopeFavorite(entity.id, !entity.isFavorite)
        }
    }

    fun deleteCloudHoroscope(docId: String) {
        viewModelScope.launch {
            when (val gate = authGate.verifyDirectProtectedAccess(requiresAiConsent = false)) {
                is ProtectedGateDecision.RequireSignInOrConsent -> {
                    _snackbarMessage.value = gate.reason
                    return@launch
                }
                is ProtectedGateDecision.Allow -> Unit
            }
            val res = cloudRepository.deleteCloudHoroscope(docId)
            if (res.isSuccess) {
                if (_activeCloudDocId.value == docId) {
                    _activeCloudDocId.value = null
                }
                _snackbarMessage.value = "Deleted chart from Cloud Firestore."
            } else {
                _snackbarMessage.value =
                    "Failed to delete cloud chart: ${res.exceptionOrNull()?.localizedMessage ?: "Error"}"
            }
        }
    }

    fun toggleBphsVerseBookmark(id: Long, isBookmarked: Boolean) {
        viewModelScope.launch {
            repository.toggleBphsVerseBookmark(id, isBookmarked)
            _snackbarMessage.value = if (isBookmarked) {
                "Bookmarked BPHS Adhyaya in local Room Shastra database."
            } else {
                "Removed BPHS Adhyaya bookmark."
            }
        }
    }

    fun toggleBrihatSamhitaVerseBookmark(id: Long, isBookmarked: Boolean) {
        viewModelScope.launch {
            repository.toggleBrihatSamhitaVerseBookmark(id, isBookmarked)
            _snackbarMessage.value = if (isBookmarked) {
                "Bookmarked Brihat Samhita Adhyaya in local Room Shastra database."
            } else {
                "Removed Brihat Samhita Adhyaya bookmark."
            }
        }
    }

    fun togglePhaladeepikaVerseBookmark(id: Long, isBookmarked: Boolean) {
        viewModelScope.launch {
            repository.togglePhaladeepikaVerseBookmark(id, isBookmarked)
            _snackbarMessage.value = if (isBookmarked) {
                "Bookmarked Phaladeepika Adhyaya in local Room Shastra database."
            } else {
                "Removed Phaladeepika Adhyaya bookmark."
            }
        }
    }

    fun toggleSaravaliVerseBookmark(id: Long, isBookmarked: Boolean) {
        viewModelScope.launch {
            repository.toggleSaravaliVerseBookmark(id, isBookmarked)
            _snackbarMessage.value = if (isBookmarked) {
                "Bookmarked Saravali Adhyaya in local Room Shastra database."
            } else {
                "Removed Saravali Adhyaya bookmark."
            }
        }
    }

    fun toggleJatakaParijataVerseBookmark(id: Long, isBookmarked: Boolean) {
        viewModelScope.launch {
            repository.toggleJatakaParijataVerseBookmark(id, isBookmarked)
            _snackbarMessage.value = if (isBookmarked) {
                "Bookmarked Jataka Parijata Adhyaya in local Room Shastra database."
            } else {
                "Removed Jataka Parijata Adhyaya bookmark."
            }
        }
    }

    fun toggleSarvarthaChintamaniVerseBookmark(id: Long, isBookmarked: Boolean) {
        viewModelScope.launch {
            repository.toggleSarvarthaChintamaniVerseBookmark(id, isBookmarked)
            _snackbarMessage.value = if (isBookmarked) {
                "Bookmarked Sarvartha Chintamani Adhyaya in local Room Shastra database."
            } else {
                "Removed Sarvartha Chintamani Adhyaya bookmark."
            }
        }
    }

    fun toggleUttaraKalamritaVerseBookmark(id: Long, isBookmarked: Boolean) {
        viewModelScope.launch {
            repository.toggleUttaraKalamritaVerseBookmark(id, isBookmarked)
            _snackbarMessage.value = if (isBookmarked) {
                "Bookmarked Uttara Kalamrita Kahandam in local Room Shastra database."
            } else {
                "Removed Uttara Kalamrita Kahandam bookmark."
            }
        }
    }

    fun toggleJatakaTattvaVerseBookmark(id: Long, isBookmarked: Boolean) {
        viewModelScope.launch {
            repository.toggleJatakaTattvaVerseBookmark(id, isBookmarked)
            _snackbarMessage.value = if (isBookmarked) {
                "Bookmarked Jataka Tattva Sutra in local Room Shastra database."
            } else {
                "Removed Jataka Tattva Sutra bookmark."
            }
        }
    }

    fun toggleHoraSaraVerseBookmark(id: Long, isBookmarked: Boolean) {
        viewModelScope.launch {
            repository.toggleHoraSaraVerseBookmark(id, isBookmarked)
            _snackbarMessage.value = if (isBookmarked) {
                "Bookmarked Hora Sara Adhyaya in local Room Shastra database."
            } else {
                "Removed Hora Sara Adhyaya bookmark."
            }
        }
    }

    fun toggleDecaShastraVerseBookmark(id: Long, isBookmarked: Boolean) {
        viewModelScope.launch {
            repository.toggleDecaShastraVerseBookmark(id, isBookmarked)
            _snackbarMessage.value = if (isBookmarked) {
                "Bookmarked Shastra Sutra/Shloka in local Room Shastra database."
            } else {
                "Removed Shastra Sutra/Shloka bookmark."
            }
        }
    }

    fun clearSnackbar() {
        _snackbarMessage.value = null
    }

    fun currentCurlCommand(): String {
        return _formState.value.toPreviewRequest().toCurlCommand(JagannathaHoraApi.ENDPOINT_URL)
    }
}
