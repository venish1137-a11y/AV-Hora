package com.example.ui.dashboard

import android.content.Context
import com.example.data.model.AntardashaSubPeriod
import com.example.data.model.BhriguNandiNadiReport
import com.example.data.model.ConditionalAndKalachakraReport
import com.example.data.model.DashaPeriod
import com.example.data.model.DeepGlobalShastraEngine
import com.example.data.model.GlobalAstrologySuiteEngine
import com.example.data.model.GlobalWesternHellenisticTajikaReport
import com.example.data.model.GocharaTransitSummary
import com.example.data.model.JaiminiArgalaAndDrishtiReport
import com.example.data.model.KpCuspItem
import com.example.data.model.LaghuParashariLagnaRule
import com.example.data.model.ParsedHoroscope
import com.example.data.model.PratyantardashaSubPeriod
import com.example.data.model.ProfessionalShastraProfile
import com.example.data.model.ShastraRuleAndPredictionEngine
import com.example.data.model.SookshmaDashaSubPeriod
import com.example.data.model.SpecialistPhaseThreeEngine
import com.example.data.model.SpecialistPhaseTwoEngine
import com.example.data.model.VedicShastraEngine
import com.example.data.model.YoginiDashaPeriod
import com.example.ui.designsystem.AvHoraTone

enum class DataProvenanceTag(
    val label: String,
    val tone: AvHoraTone
) {
    DIRECT_CALCULATION("Direct Calculation", AvHoraTone.POSITIVE),
    DERIVED_CALCULATION("Derived Calculation", AvHoraTone.INFO),
    APPROXIMATION("Local Approximation", AvHoraTone.CAUTION),
    INTERPRETATION("Rule-Based Interpretation", AvHoraTone.BRONZE),
    UNAVAILABLE("Unavailable in Engine", AvHoraTone.WARNING)
}

enum class AstrologyTraditionLens(
    val id: String,
    val title: String,
    val scriptLabel: String,
    val methodologySummary: String
) {
    PARASHARI(
        id = "PARASHARI",
        title = "Parashari Vedic",
        scriptLabel = "पाराशरी ज्योतिष",
        methodologySummary = "Sidereal Chitrapaksha (Lahiri), Whole-Sign Rasi houses, Vimshottari Dasha, Shodashavarga, and Brihat Parashara Hora Shastra yogas."
    ),
    KP(
        id = "KP",
        title = "KP System",
        scriptLabel = "कृष्णमूर्ति पद्धति",
        methodologySummary = "Krishnamurti Paddhati Star-Lord and Sub-Lord house cusp significators (cuspal matrix uses local Placidus approximation)."
    ),
    JAIMINI(
        id = "JAIMINI",
        title = "Jaimini Sutras",
        scriptLabel = "जैमिनी सूत्र",
        methodologySummary = "7 Chara Karakas (AK–DK), Karakamsa D-9, Arudha Lagna (AL), Upapada (UL), Rasi Drishti, Argala, and Chara Dasha."
    ),
    BNN_NADI(
        id = "BNN_NADI",
        title = "Bhrigu Nandi Nadi",
        scriptLabel = "भृगु नन्दी नाडी",
        methodologySummary = "Directional trines (East/South/West/North), planetary karaka combinations by longitude degree order, and Bhrigu Bindu."
    ),
    TAJIKA(
        id = "TAJIKA",
        title = "Tajika & Varshaphal",
        scriptLabel = "ताजिक वर्षफल",
        methodologySummary = "Annual solar-return framing, Deeptamsa orb Tajika yogas (Ithasala, Ishrafa, Nakta), and Mudda Dasha divisions."
    ),
    WESTERN_HELLENISTIC(
        id = "WESTERN_HELLENISTIC",
        title = "Western / Hellenistic",
        scriptLabel = "Tropical & Sect",
        methodologySummary = "Tropical conversion via ayanamsa offset, Diurnal/Nocturnal Sect, Annual Profection Time-Lord, and 7 Hermetic Lots."
    );

    companion object {
        fun fromId(raw: String?): AstrologyTraditionLens =
            entries.firstOrNull { it.id == raw } ?: PARASHARI
    }
}

enum class DashboardWidgetId(
    val id: String,
    val title: String,
    val category: String,
    val spansFullWidthOnWide: Boolean = false
) {
    BIRTH_AND_SETTINGS("birth_settings", "1. Birth Information & Calculation Settings", "Core Setup", false),
    TRADITION_SELECTOR("tradition_selector", "2. Astrology Tradition Selector", "Core Setup", false),
    ACTIVE_PROFILE("active_profile", "3. Active Chart Profile", "Core Setup", false),
    INTERACTIVE_D1_CHART("interactive_d1_chart", "4. Interactive D-1 Rasi Chart", "Charts & Ephemeris", true),
    PLANETARY_OVERVIEW("planetary_overview", "5. Planetary Position Overview", "Charts & Ephemeris", true),
    LAGNA_MOON_NAKSHATRA("lagna_moon_nakshatra", "6. Lagna, Moon Sign & Nakshatra", "Charts & Ephemeris", false),
    CURRENT_MAHA_ANTARDASHA("current_maha_antardasha", "7. Current Mahadasha & Antardasha", "Timing & Dashas", false),
    SUBORDINATE_DASHAS("subordinate_dashas", "8. Subordinate Dasha Periods", "Timing & Dashas", false),
    PLANETARY_STRENGTH("planetary_strength", "9. Planetary Strength Overview", "Strength & Matrices", false),
    BHAVABALA_OVERVIEW("bhavabala_overview", "10. Bhavabala Overview", "Strength & Matrices", false),
    ASHTAKAVARGA_SUMMARY("ashtakavarga_summary", "11. Ashtakavarga Summary", "Strength & Matrices", false),
    VERIFIED_YOGAS("verified_yogas", "12. Important Verified Yogas", "Interpretive Synthesis", false),
    TRANSIT_ACTIVITY("transit_activity", "13. Relevant Transit Activity", "Timing & Dashas", true),
    SUPPORTING_OPPOSING("supporting_opposing", "14. Supporting & Opposing Indications", "Interpretive Synthesis", true),
    CALCULATION_VERIFICATION("calculation_verification", "15. Calculation Verification Status", "Verification & Audit", true);

    companion object {
        val defaultOrder: List<DashboardWidgetId> = entries.toList()
        fun fromId(raw: String): DashboardWidgetId? = entries.firstOrNull { it.id == raw }
    }
}

enum class DashboardLayoutPreset(
    val title: String,
    val description: String,
    val enabledWidgets: Set<DashboardWidgetId>
) {
    COMPLETE_OBSERVATORY(
        title = "Complete Research Observatory (All 15)",
        description = "Displays all 15 calculation, timing, strength, synthesis, and verification modules.",
        enabledWidgets = DashboardWidgetId.entries.toSet()
    ),
    CORE_EPHEMERIS(
        title = "Core Ephemeris & Chart Focus",
        description = "Birth setup, Tradition, Profile, Interactive D-1 Chart, Planetary Table, Lagna/Moon, and Verification.",
        enabledWidgets = setOf(
            DashboardWidgetId.BIRTH_AND_SETTINGS,
            DashboardWidgetId.TRADITION_SELECTOR,
            DashboardWidgetId.ACTIVE_PROFILE,
            DashboardWidgetId.INTERACTIVE_D1_CHART,
            DashboardWidgetId.PLANETARY_OVERVIEW,
            DashboardWidgetId.LAGNA_MOON_NAKSHATRA,
            DashboardWidgetId.CALCULATION_VERIFICATION
        )
    ),
    TIMING_TRANSITS(
        title = "Dashas & Live Transits Focus",
        description = "Active Profile, Lagna/Moon, Mahadasha/Antardasha, Subordinate Dashas, Transits, and Supporting/Opposing.",
        enabledWidgets = setOf(
            DashboardWidgetId.ACTIVE_PROFILE,
            DashboardWidgetId.TRADITION_SELECTOR,
            DashboardWidgetId.LAGNA_MOON_NAKSHATRA,
            DashboardWidgetId.CURRENT_MAHA_ANTARDASHA,
            DashboardWidgetId.SUBORDINATE_DASHAS,
            DashboardWidgetId.TRANSIT_ACTIVITY,
            DashboardWidgetId.SUPPORTING_OPPOSING
        )
    ),
    STRENGTH_VERIFICATION(
        title = "Strength Matrices & Verification Audit",
        description = "Planetary Strength, Bhavabala Status, Ashtakavarga SAV, Verified Yogas, and Calculation Verification.",
        enabledWidgets = setOf(
            DashboardWidgetId.BIRTH_AND_SETTINGS,
            DashboardWidgetId.PLANETARY_OVERVIEW,
            DashboardWidgetId.PLANETARY_STRENGTH,
            DashboardWidgetId.BHAVABALA_OVERVIEW,
            DashboardWidgetId.ASHTAKAVARGA_SUMMARY,
            DashboardWidgetId.VERIFIED_YOGAS,
            DashboardWidgetId.CALCULATION_VERIFICATION
        )
    )
}

data class DashboardWidgetConfig(
    val orderedWidgets: List<DashboardWidgetId> = DashboardWidgetId.defaultOrder,
    val hiddenWidgets: Set<DashboardWidgetId> = emptySet(),
    val selectedTradition: AstrologyTraditionLens = AstrologyTraditionLens.PARASHARI
) {
    val visibleOrderedWidgets: List<DashboardWidgetId>
        get() = orderedWidgets.filter { it !in hiddenWidgets }
}

object DashboardPreferencesStore {
    private const val PREFS_NAME = "av_hora_dashboard_prefs"
    private const val KEY_ORDER = "widget_order_csv"
    private const val KEY_HIDDEN = "widget_hidden_csv"
    private const val KEY_TRADITION = "selected_tradition"

    fun load(context: Context): DashboardWidgetConfig {
        val prefs = context.getSharedPreferences(PREFS_NAME, Context.MODE_PRIVATE)
        val rawOrder = prefs.getString(KEY_ORDER, null)
        val parsedOrder = rawOrder
            ?.split(",")
            ?.mapNotNull { DashboardWidgetId.fromId(it.trim()) }
            ?.distinct()
            .orEmpty()
        val completeOrder = parsedOrder + DashboardWidgetId.defaultOrder.filter { it !in parsedOrder }

        val rawHidden = prefs.getString(KEY_HIDDEN, null)
        val hidden = rawHidden
            ?.split(",")
            ?.mapNotNull { DashboardWidgetId.fromId(it.trim()) }
            ?.toSet()
            ?: emptySet()

        val tradition = AstrologyTraditionLens.fromId(prefs.getString(KEY_TRADITION, null))
        return DashboardWidgetConfig(
            orderedWidgets = completeOrder,
            hiddenWidgets = hidden,
            selectedTradition = tradition
        )
    }

    fun save(context: Context, config: DashboardWidgetConfig) {
        val prefs = context.getSharedPreferences(PREFS_NAME, Context.MODE_PRIVATE)
        prefs.edit()
            .putString(KEY_ORDER, config.orderedWidgets.joinToString(",") { it.id })
            .putString(KEY_HIDDEN, config.hiddenWidgets.joinToString(",") { it.id })
            .putString(KEY_TRADITION, config.selectedTradition.id)
            .apply()
    }
}

/**
 * Snapshot of all existing calculation-engine outputs for the active [ParsedHoroscope].
 * Strictly reads existing engines without altering any calculation logic or inventing scores.
 */
data class AvHoraDashboardSnapshot(
    val parsed: ParsedHoroscope,
    val shastra: ProfessionalShastraProfile,
    val laghuParashari: LaghuParashariLagnaRule,
    val kpCusps: List<KpCuspItem>,
    val gochara: GocharaTransitSummary,
    val activeMahadasha: DashaPeriod?,
    val antardashas: List<AntardashaSubPeriod>,
    val activeAntardasha: AntardashaSubPeriod?,
    val pratyantardashas: List<PratyantardashaSubPeriod>,
    val activePratyantardasha: PratyantardashaSubPeriod?,
    val sookshmadashas: List<SookshmaDashaSubPeriod>,
    val activeSookshma: SookshmaDashaSubPeriod?,
    val activeYogini: YoginiDashaPeriod?,
    val jaiminiChara: JaiminiArgalaAndDrishtiReport,
    val condKalachakra: ConditionalAndKalachakraReport,
    val westernTajika: GlobalWesternHellenisticTajikaReport,
    val bnnReport: BhriguNandiNadiReport,
    val hasApiSav: Boolean,
    val hasD1VedicData: Boolean
)

fun buildDashboardSnapshot(parsed: ParsedHoroscope): AvHoraDashboardSnapshot {
    val shastra = VedicShastraEngine.analyzeHoroscope(parsed)
    val lpRule = ShastraRuleAndPredictionEngine.computeLaghuParashariRules(parsed.lagnaRasi)
    val kpCusps = GlobalAstrologySuiteEngine.computeKpCuspalMatrix(parsed)
    val gochara = GlobalAstrologySuiteEngine.computeLiveGochara(parsed)

    val activeMaha = parsed.dashas.firstOrNull { it.isCurrent } ?: parsed.dashas.firstOrNull()
    val antardashas = activeMaha?.let { VedicShastraEngine.computeAntardashas(it) }.orEmpty()
    val activeBhukti = antardashas.firstOrNull { it.isCurrent } ?: antardashas.firstOrNull()
    val pratyantars = activeBhukti?.let { GlobalAstrologySuiteEngine.computePratyantardashas(it) }.orEmpty()
    val activePd = pratyantars.firstOrNull { it.isCurrent } ?: pratyantars.firstOrNull()
    val sookshmas = activePd?.let { DeepGlobalShastraEngine.computeSookshmaDashas(it) }.orEmpty()
    val activeSookshma = sookshmas.firstOrNull { it.isCurrent } ?: sookshmas.firstOrNull()

    val yoginis = GlobalAstrologySuiteEngine.computeYoginiDashas(parsed)
    val activeYogini = yoginis.firstOrNull { it.isCurrent } ?: yoginis.firstOrNull()
    val jaiminiChara = DeepGlobalShastraEngine.computeJaiminiCharaDashaAndArgala(parsed)
    val condKalachakra = SpecialistPhaseTwoEngine.computeConditionalAndKalachakraDashas(parsed)
    val westernTajika = SpecialistPhaseTwoEngine.computeGlobalWesternHellenisticTajika(parsed)
    val bnnReport = SpecialistPhaseThreeEngine.computeBhriguNandiNadi(parsed)

    val hasApiSav = parsed.divisionalCharts.any {
        it.key == "sarvashtakavarga_chakra" || it.code == "SAV"
    }
    val hasD1Data = parsed.grahas.isNotEmpty() && parsed.rasiHouseMap.values.any { it.isNotEmpty() }

    return AvHoraDashboardSnapshot(
        parsed = parsed,
        shastra = shastra,
        laghuParashari = lpRule,
        kpCusps = kpCusps,
        gochara = gochara,
        activeMahadasha = activeMaha,
        antardashas = antardashas,
        activeAntardasha = activeBhukti,
        pratyantardashas = pratyantars,
        activePratyantardasha = activePd,
        sookshmadashas = sookshmas,
        activeSookshma = activeSookshma,
        activeYogini = activeYogini,
        jaiminiChara = jaiminiChara,
        condKalachakra = condKalachakra,
        westernTajika = westernTajika,
        bnnReport = bnnReport,
        hasApiSav = hasApiSav,
        hasD1VedicData = hasD1Data
    )
}
