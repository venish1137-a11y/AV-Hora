package com.example.ui.screens

import androidx.compose.animation.AnimatedVisibility
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.clickable
import androidx.compose.foundation.horizontalScroll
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
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.layout.widthIn
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.LazyRow
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.lazy.itemsIndexed
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.ArrowBack
import androidx.compose.material.icons.automirrored.filled.ArrowForward
import androidx.compose.material.icons.automirrored.filled.Sort
import androidx.compose.material.icons.automirrored.filled.ViewList
import androidx.compose.material.icons.filled.AccountBalance
import androidx.compose.material.icons.filled.AutoAwesome
import androidx.compose.material.icons.filled.BarChart
import androidx.compose.material.icons.filled.CalendarMonth
import androidx.compose.material.icons.filled.Dashboard
import androidx.compose.material.icons.filled.ExpandLess
import androidx.compose.material.icons.filled.ExpandMore
import androidx.compose.material.icons.filled.FilterList
import androidx.compose.material.icons.automirrored.filled.MenuBook
import androidx.compose.material.icons.filled.GridView
import androidx.compose.material.icons.filled.PictureAsPdf
import androidx.compose.material.icons.filled.Public
import androidx.compose.material.icons.filled.Schedule
import androidx.compose.material.icons.filled.Search
import androidx.compose.material.icons.filled.Star
import androidx.compose.material.icons.filled.TableChart
import androidx.compose.material.icons.filled.UnfoldLess
import androidx.compose.material.icons.filled.UnfoldMore
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.FilterChip
import androidx.compose.material3.FilterChipDefaults
import androidx.compose.material3.HorizontalDivider
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedButton
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableIntStateOf
import androidx.compose.runtime.mutableStateMapOf
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.saveable.rememberSaveable
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.unit.dp
import com.example.R
import com.example.data.local.BphsShlokaEntity
import com.example.data.local.BrihatSamhitaShlokaEntity
import com.example.data.local.JatakaParijataShlokaEntity
import com.example.data.local.PhaladeepikaShlokaEntity
import com.example.data.local.SaravaliShlokaEntity
import com.example.ui.components.CosmicObservatoryHeroCard
import com.example.data.local.SarvarthaChintamaniShlokaEntity
import com.example.data.local.UttaraKalamritaShlokaEntity
import com.example.data.local.JatakaTattvaShlokaEntity
import com.example.data.local.HoraSaraShlokaEntity
import com.example.data.local.CanonicalShastraVerseEntity
import com.example.data.model.ApiSection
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
import com.example.data.model.ShastraChartMatchEvaluator
import com.example.data.model.ShastraRuleAndPredictionEngine
import com.example.data.model.UttaraKalamritaCanonicalCorpus
import com.example.ui.components.BookmarkedShlokasVaultCard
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
import com.example.ui.components.collectAllBookmarkedShlokas
import com.example.ui.theme.JetBrainsMonoFontFamily
import com.example.ui.viewmodel.HoroscopeUiState
import com.example.util.CompleteAstrologyGuidePdfExporter
import org.json.JSONArray
import org.json.JSONObject

private enum class ShastraArrangementMode(
    val id: String,
    val label: String,
    val subtitle: String,
    val icon: ImageVector
) {
    GROUPED_ACCORDION(
        id = "accordion",
        label = "Grouped List",
        subtitle = "Categorized chapters with collapsible cards & two-column rows",
        icon = Icons.AutoMirrored.Filled.ViewList
    ),
    BENTO_TILES(
        id = "bento",
        label = "Bento Tiles",
        subtitle = "Multi-column visual tile grid & stacked record cards (no horizontal scroll)",
        icon = Icons.Default.Dashboard
    ),
    CHAPTER_BOOK(
        id = "chapter",
        label = "Chapter Book",
        subtitle = "Step through one Shastra chapter at a time with quick-jump section index",
        icon = Icons.AutoMirrored.Filled.MenuBook
    ),
    COMPACT_MATRIX(
        id = "matrix",
        label = "Compact Matrix",
        subtitle = "High-density side-by-side tabular arrangement for fast numerical scanning",
        icon = Icons.Default.TableChart
    )
}

private enum class SectionSortOrder(val id: String, val label: String) {
    SHASTRA_CANONICAL("canonical", "Shastra Order"),
    ALPHABETICAL("alpha", "A → Z Title"),
    MOST_DETAILED("detailed", "Most Detailed First")
}

private enum class ShastraGroupCategory(
    val id: String,
    val shortTitle: String,
    val title: String,
    val subtitle: String,
    val icon: ImageVector
) {
    PANCHANGA_OVERVIEW(
        id = "panchanga",
        shortTitle = "Panchanga",
        title = "1. Birth & Panchanga Almanac",
        subtitle = "Tithi, Nakshatra, Yoga, Karana, Vara, Ayanamsa & Solar/Lunar timings",
        icon = Icons.Default.CalendarMonth
    ),
    GRAHA_SPHUTA(
        id = "grahas",
        shortTitle = "Grahas",
        title = "2. Graha Sphuta (Planetary Positions)",
        subtitle = "Navagraha longitudes, Nakshatra Padas, Retrograde status & Dignities",
        icon = Icons.Default.Public
    ),
    BHAVA_LAGNA(
        id = "bhavas",
        shortTitle = "Bhavas & Lagna",
        title = "3. Bhava Chalit, Houses & Special Lagnas",
        subtitle = "Udaya Lagna, 12 Bhava cusps, Hora/Ghati Lagnas & Upagrahas (Mandi/Gulika)",
        icon = Icons.Default.AccountBalance
    ),
    DIVISIONAL_VARGAS(
        id = "vargas",
        shortTitle = "Shodashavarga",
        title = "4. Divisional Charts (Shodashavarga)",
        subtitle = "D-1 Rasi, D-2 Hora, D-3 Drekkana, D-9 Navamsa, D-10 Dasamsa through D-60",
        icon = Icons.Default.GridView
    ),
    JAIMINI_PADAS(
        id = "jaimini",
        shortTitle = "Jaimini & Arudha",
        title = "5. Jaimini Chara Karakas & Arudha Padas",
        subtitle = "Atmakaraka (AK) to Darakaraka (DK), Arudha Lagna (AL), Upapada (UL) & Argala",
        icon = Icons.Default.Star
    ),
    DASHAS_PERIODS(
        id = "dashas",
        shortTitle = "Dashas",
        title = "6. Vimshottari & Planetary Dasha Periods",
        subtitle = "Mahadasha, Antardasha (Bhukti), Pratyantardasha & Yogini/Chara timelines",
        icon = Icons.Default.Schedule
    ),
    BALA_ASHTAKAVARGA(
        id = "bala",
        shortTitle = "Bala & Bindus",
        title = "7. Shadbala, Bhava Bala & Ashtakavarga",
        subtitle = "Six-fold planetary strengths, Sarvashtakavarga rekhas & Vimsopaka Bala",
        icon = Icons.Default.BarChart
    ),
    YOGAS_DRISHTI(
        id = "yogas",
        shortTitle = "Yogas & Aspects",
        title = "8. Parashari Yogas, Doshas & Drishti",
        subtitle = "Raja/Dhana yogas, planetary aspects (Graha/Rasi Drishti), Avakahada & Tarabala",
        icon = Icons.Default.AutoAwesome
    )
}

private fun classifySectionCategory(section: ApiSection): ShastraGroupCategory {
    val t = section.title.lowercase()
    return when {
        t.contains("graha sphuta") || t.contains("planetary dignities") || t.contains("avasthas") ->
            ShastraGroupCategory.GRAHA_SPHUTA

        t.contains("arudha") || t.contains("upapada") || t.contains("karakamsa") ||
            t.contains("swamsa") || t.contains("argala") || t.contains("chara karaka") ||
            t.contains("atmakaraka") || (t.contains("jaimini") && !t.contains("dasha")) ->
            ShastraGroupCategory.JAIMINI_PADAS

        t.contains("dasha") || t.contains("dasa") || t.contains("vimshottari") ||
            t.contains("mahadasha") || t.contains("antardasha") || t.contains("bhukti") ||
            t.contains("pratyantardasha") || t.contains("yogini") || t.contains("ashtottari") ||
            t.contains("kalachakra") || t.contains("period") ->
            ShastraGroupCategory.DASHAS_PERIODS

        t.contains("bala") || t.contains("shadbala") || t.contains("bhavabala") ||
            t.contains("ashtakavarga") || t.contains("sarvashtakavarga") || t.contains("bhinna") ||
            t.contains("bindu") || t.contains("rekha") || t.contains("vimsopaka") ||
            t.contains("strength") || t.contains("ishta") || t.contains("kashta") || t.contains("pinda") ->
            ShastraGroupCategory.BALA_ASHTAKAVARGA

        t.contains("panchang") || t.contains("tithi") || t.contains("vara") ||
            t.contains("karana") || t.contains("ayanamsa") || t.contains("sunrise") ||
            t.contains("sunset") || t.contains("overview") || t.contains("metadata") ||
            t.contains("birth") || t.contains("location") || t.contains("calendar") ||
            t.contains("almanac") || t.contains("samvatsara") || t.contains("masa") ->
            ShastraGroupCategory.PANCHANGA_OVERVIEW

        t.contains("house") || t.contains("bhava") || t.contains("cusp") ||
            t.contains("chalit") || t.contains("sripati") || t.contains("lagna") ||
            t.contains("ascendant") || t.contains("upagraha") || t.contains("mandi") ||
            t.contains("gulika") || t.contains("dhuma") || t.contains("sphuta") || t.contains("saham") ->
            ShastraGroupCategory.BHAVA_LAGNA

        t.contains("varga") || t.contains("navamsa") || t.contains("drekkana") ||
            (t.contains("hora") && !t.contains("horoscope")) ||
            t.contains("chaturthamsa") || t.contains("saptamsa") || t.contains("dasamsa") ||
            t.contains("dwadasamsa") || t.contains("shodasamsa") || t.contains("vimsamsa") ||
            t.contains("siddhamsa") || t.contains("bhamsa") || t.contains("trimsamsa") ||
            t.contains("khavedamsa") || t.contains("akshavedamsa") || t.contains("shashtiamsa") ||
            t.contains("divisional") ||
            Regex("\\bd[-_]?([1-9]|[1-5][0-9]|60)\\b").containsMatchIn(t) ->
            ShastraGroupCategory.DIVISIONAL_VARGAS

        t.contains("planet") || t.contains("graha") || t.contains("sun") ||
            t.contains("moon") || t.contains("mars") || t.contains("mercury") ||
            t.contains("jupiter") || t.contains("venus") || t.contains("saturn") ||
            t.contains("rahu") || t.contains("ketu") || t.contains("rasi") ||
            t.contains("rashi") || t.contains("sign") || t.contains("nakshatra") ||
            t.contains("dignity") ->
            ShastraGroupCategory.GRAHA_SPHUTA

        else -> ShastraGroupCategory.YOGAS_DRISHTI
    }
}

private fun sectionRichnessCount(section: ApiSection): Int {
    return when (section) {
        is ApiSection.KeyValueSection -> section.entries.size
        is ApiSection.TableSection -> section.rows.size * section.headers.size.coerceAtLeast(1)
    }
}

private fun sortSections(sections: List<ApiSection>, sortOrder: SectionSortOrder): List<ApiSection> {
    return when (sortOrder) {
        SectionSortOrder.SHASTRA_CANONICAL -> sections
        SectionSortOrder.ALPHABETICAL -> sections.sortedBy { it.title.lowercase() }
        SectionSortOrder.MOST_DETAILED -> sections.sortedByDescending { sectionRichnessCount(it) }
    }
}

private fun humanizeCellText(raw: String): String {
    val trimmed = raw.trim()
    if (trimmed.isEmpty() || trimmed == "null") return "—"
    if (trimmed.startsWith("{") && trimmed.endsWith("}")) {
        return runCatching {
            val obj = JSONObject(trimmed)
            val keys = obj.keys().asSequence().toList()
            keys.mapNotNull { k ->
                val v = humanizeCellText(obj.opt(k)?.toString().orEmpty())
                if (v == "—") null else "${humanizeLabel(k)}: $v"
            }.joinToString(" • ").ifBlank { "—" }
        }.getOrDefault(trimmed)
    }
    if (trimmed.startsWith("[") && trimmed.endsWith("]")) {
        return runCatching {
            val arr = JSONArray(trimmed)
            (0 until arr.length())
                .map { humanizeCellText(arr.opt(it)?.toString().orEmpty()) }
                .filter { it != "—" && it.isNotBlank() }
                .joinToString(", ")
                .ifBlank { "—" }
        }.getOrDefault(trimmed)
    }
    return trimmed
}

private fun humanizeLabel(raw: String): String {
    return raw
        .replace(Regex("(?<=[a-z])(?=[A-Z])"), " ")
        .replace(Regex("(?<=[A-Z])(?=[A-Z][a-z])"), " ")
        .replace("_", " ")
        .replace("-", " ")
        .split(" ")
        .filter { it.isNotBlank() }
        .joinToString(" ") { word ->
            word.replaceFirstChar { if (it.isLowerCase()) it.titlecase() else it.toString() }
        }
}

@OptIn(ExperimentalLayoutApi::class)
@Composable
fun ApiExplorerScreen(
    curlCommand: String,
    uiState: HoroscopeUiState,
    onCopiedMessage: (String) -> Unit,
    onOpenAllCharts: () -> Unit = {},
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
    onAskGoogleAi: ((String) -> Unit)? = null,
    modifier: Modifier = Modifier
) {
    var activeClassicalSection by rememberSaveable { mutableStateOf("ALL_SECTIONS") }
    var activeGranthaTab by rememberSaveable { mutableStateOf("ALL_GRANTHAS") }
    var searchQuery by rememberSaveable { mutableStateOf("") }
    var selectedCategoryId by rememberSaveable { mutableStateOf("all") }
    var arrangementModeId by rememberSaveable { mutableStateOf(ShastraArrangementMode.BENTO_TILES.id) }
    var sortOrderId by rememberSaveable { mutableStateOf(SectionSortOrder.SHASTRA_CANONICAL.id) }
    var activeChapterIndex by rememberSaveable { mutableIntStateOf(0) }
    val expandedSectionMap = remember { mutableStateMapOf<String, Boolean>() }
    var defaultExpanded by rememberSaveable { mutableStateOf(false) }

    val arrangementMode = ShastraArrangementMode.entries.firstOrNull { it.id == arrangementModeId }
        ?: ShastraArrangementMode.BENTO_TILES
    val sortOrder = SectionSortOrder.entries.firstOrNull { it.id == sortOrderId }
        ?: SectionSortOrder.SHASTRA_CANONICAL

    when (uiState) {
        is HoroscopeUiState.AwaitingBirthInput -> {
            Box(
                modifier = modifier
                    .fillMaxSize()
                    .padding(24.dp),
                contentAlignment = Alignment.Center
            ) {
                Text(
                    text = "Enter your birth details in the Birth Chart Calculator first to reveal matched Shastra Grantha shlokas.",
                    style = MaterialTheme.typography.titleMedium,
                    color = MaterialTheme.colorScheme.primary
                )
            }
        }

        is HoroscopeUiState.Loading -> {
            Box(
                modifier = modifier.fillMaxSize(),
                contentAlignment = Alignment.Center
            ) {
                Text(
                    text = "Arranging Vedic Shastra Compendium…",
                    style = MaterialTheme.typography.titleMedium,
                    color = MaterialTheme.colorScheme.primary
                )
            }
        }

        is HoroscopeUiState.Error -> {
            Box(
                modifier = modifier
                    .fillMaxSize()
                    .padding(24.dp),
                contentAlignment = Alignment.Center
            ) {
                Text(
                    text = "Unable to load horoscope data: ${uiState.message}",
                    style = MaterialTheme.typography.bodyLarge,
                    color = MaterialTheme.colorScheme.error
                )
            }
        }

        is HoroscopeUiState.Success -> {
            val parsed = uiState.data

            val matchedBphsCount = remember(bphsVerses, parsed) {
                bphsVerses.count { ShastraChartMatchEvaluator.evaluate(it.chartRuleKey, it.verseReference, it.titleEnglish, parsed).isMatched }
            }
            val matchedBrihatSamhitaCount = remember(brihatSamhitaVerses, parsed) {
                brihatSamhitaVerses.count { ShastraChartMatchEvaluator.evaluate(it.chartRuleKey, it.verseReference, it.titleEnglish, parsed).isMatched }
            }
            val matchedPhaladeepikaCount = remember(phaladeepikaVerses, parsed) {
                phaladeepikaVerses.count { ShastraChartMatchEvaluator.evaluate(it.chartRuleKey, it.verseReference, it.titleEnglish, parsed).isMatched }
            }
            val matchedSaravaliCount = remember(saravaliVerses, parsed) {
                saravaliVerses.count { ShastraChartMatchEvaluator.evaluate(it.chartRuleKey, it.verseReference, it.titleEnglish, parsed).isMatched }
            }
            val matchedJatakaParijataCount = remember(jatakaParijataVerses, parsed) {
                jatakaParijataVerses.count { ShastraChartMatchEvaluator.evaluate(it.chartRuleKey, it.verseReference, it.titleEnglish, parsed).isMatched }
            }
            val matchedSarvarthaCount = remember(sarvarthaChintamaniVerses, parsed) {
                sarvarthaChintamaniVerses.count { ShastraChartMatchEvaluator.evaluate(it.chartRuleKey, it.verseReference, it.titleEnglish, parsed).isMatched }
            }
            val matchedUttaraKalamritaCount = remember(uttaraKalamritaVerses, parsed) {
                uttaraKalamritaVerses.count { ShastraChartMatchEvaluator.evaluate(it.chartRuleKey, it.verseReference, it.titleEnglish, parsed).isMatched }
            }
            val matchedJatakaTattvaCount = remember(jatakaTattvaVerses, parsed) {
                jatakaTattvaVerses.count { ShastraChartMatchEvaluator.evaluate(it.chartRuleKey, it.verseReference, it.titleEnglish, parsed).isMatched }
            }
            val matchedHoraSaraCount = remember(horaSaraVerses, parsed) {
                horaSaraVerses.count { ShastraChartMatchEvaluator.evaluate(it.chartRuleKey, it.verseReference, it.titleEnglish, parsed).isMatched }
            }
            val matchedDecaCountsByGrantha = remember(decaShastraVerses, parsed) {
                CanonicalGranthaSpec.entries.associate { spec ->
                    val count = decaShastraVerses.count { v ->
                        v.granthaCode == spec.granthaCode &&
                            ShastraChartMatchEvaluator.evaluate(v.chartRuleKey, v.verseReference, v.titleEnglish, parsed).isMatched
                    }
                    spec.granthaCode to count
                }
            }
            val matchedDecaTotalCount = matchedDecaCountsByGrantha.values.sum()
            val matchedTotalGranthaCount = matchedBphsCount + matchedBrihatSamhitaCount + matchedPhaladeepikaCount +
                matchedSaravaliCount + matchedJatakaParijataCount + matchedSarvarthaCount +
                matchedUttaraKalamritaCount + matchedJatakaTattvaCount + matchedHoraSaraCount + matchedDecaTotalCount
            val activeGranthasCount = listOf(
                matchedBphsCount, matchedBrihatSamhitaCount, matchedPhaladeepikaCount,
                matchedSaravaliCount, matchedJatakaParijataCount, matchedSarvarthaCount,
                matchedUttaraKalamritaCount, matchedJatakaTattvaCount, matchedHoraSaraCount
            ).count { it > 0 } + matchedDecaCountsByGrantha.values.count { it > 0 }

            val activeTabMatchedCount = when (activeGranthaTab) {
                "ALL_GRANTHAS" -> matchedTotalGranthaCount
                "BPHS" -> matchedBphsCount
                "BRIHAT_SAMHITA" -> matchedBrihatSamhitaCount
                "PHALADEEPIKA" -> matchedPhaladeepikaCount
                "SARAVALI" -> matchedSaravaliCount
                "JATAKA_PARIJATA" -> matchedJatakaParijataCount
                "SARVARTHA_CHINTAMANI" -> matchedSarvarthaCount
                "UTTARA_KALAMRITA" -> matchedUttaraKalamritaCount
                "JATAKA_TATTVA" -> matchedJatakaTattvaCount
                "HORA_SARA" -> matchedHoraSaraCount
                else -> matchedDecaCountsByGrantha[activeGranthaTab] ?: 0
            }
            LaunchedEffect(parsed, activeGranthaTab, activeTabMatchedCount) {
                if (activeGranthaTab != "ALL_GRANTHAS" && activeTabMatchedCount == 0) {
                    activeGranthaTab = "ALL_GRANTHAS"
                }
            }

            val filteredSections = remember(parsed.dynamicSections, searchQuery, sortOrder) {
                val base = if (searchQuery.isBlank()) {
                    parsed.dynamicSections
                } else {
                    val q = searchQuery.trim().lowercase()
                    parsed.dynamicSections.filter { sec ->
                        sec.title.lowercase().contains(q) ||
                            when (sec) {
                                is ApiSection.KeyValueSection -> sec.entries.any {
                                    it.first.lowercase().contains(q) || it.second.lowercase().contains(q)
                                }
                                is ApiSection.TableSection -> sec.headers.any { it.lowercase().contains(q) } ||
                                    sec.rows.any { row -> row.any { cell -> cell.lowercase().contains(q) } }
                            }
                    }
                }
                sortSections(base, sortOrder)
            }

            val groupedSections = remember(filteredSections) {
                ShastraGroupCategory.entries.associateWith { cat ->
                    filteredSections.filter { classifySectionCategory(it) == cat }
                }.filterValues { it.isNotEmpty() }
            }

            val populatedCategories = remember(groupedSections) {
                groupedSections.keys.toList()
            }

            val visibleGroups = remember(groupedSections, selectedCategoryId, arrangementMode, activeChapterIndex) {
                if (arrangementMode == ShastraArrangementMode.CHAPTER_BOOK && populatedCategories.isNotEmpty()) {
                    val safeIdx = activeChapterIndex.coerceIn(0, populatedCategories.lastIndex)
                    val activeCat = populatedCategories[safeIdx]
                    groupedSections.filterKeys { it == activeCat }
                } else if (selectedCategoryId == "all") {
                    groupedSections
                } else {
                    groupedSections.filterKeys { it.id == selectedCategoryId }
                }
            }

            LazyColumn(
                modifier = modifier
                    .fillMaxSize()
                    .testTag("api_explorer_list"),
                contentPadding = PaddingValues(16.dp),
                verticalArrangement = Arrangement.spacedBy(14.dp),
                horizontalAlignment = Alignment.CenterHorizontally
            ) {
                item(key = "shastra_library_hero") {
                    CosmicObservatoryHeroCard(
                        drawableRes = R.drawable.img_shastra_mandala,
                        badgeText = "TAB 4 • MATCHED SHASTRA GRANTHAS & API LAB",
                        title = "Chart-Matched Vedic Shastra Compendium",
                        subtitle = "Showing only the $matchedTotalGranthaCount Shastra sutras across $activeGranthasCount Granthas that deterministically match ${parsed.lagnaRasi.sanskritName} Lagna & your natal placements.",
                        accentColor = Color(0xFFF59E0B),
                        metricPills = listOf(
                            "Granthas" to "$activeGranthasCount / 35 Matched",
                            "Shlokas" to "$matchedTotalGranthaCount Matched",
                            "Languages" to "संस्कृत • हिं • En",
                            "Database" to "Room SQLite v19"
                        ),
                        modifier = Modifier
                            .fillMaxWidth()
                            .widthIn(max = 720.dp)
                    )
                }

                item(key = "shastra_complete_guide_pdf_cta") {
                    val pdfContext = LocalContext.current
                    Card(
                        modifier = Modifier
                            .fillMaxWidth()
                            .widthIn(max = 720.dp)
                            .border(
                                1.dp,
                                MaterialTheme.colorScheme.primary.copy(alpha = 0.45f),
                                RoundedCornerShape(16.dp)
                            ),
                        shape = RoundedCornerShape(16.dp),
                        colors = CardDefaults.cardColors(
                            containerColor = MaterialTheme.colorScheme.surfaceVariant.copy(alpha = 0.85f)
                        )
                    ) {
                        Column(
                            modifier = Modifier
                                .fillMaxWidth()
                                .padding(14.dp),
                            verticalArrangement = Arrangement.spacedBy(8.dp)
                        ) {
                            Text(
                                text = "Download Complete Rules & $matchedTotalGranthaCount Shastra Sources PDF",
                                style = MaterialTheme.typography.titleSmall,
                                fontWeight = FontWeight.Bold,
                                color = MaterialTheme.colorScheme.primary
                            )
                            Text(
                                text = "Exports an easy-to-read illustrated handbook containing all 12 interpretation rules, your charts, life readings, and every matched classical Shastra verse across all $activeGranthasCount texts with exact rule-match proof.",
                                style = MaterialTheme.typography.bodySmall,
                                color = MaterialTheme.colorScheme.onSurfaceVariant
                            )
                            Button(
                                onClick = {
                                    CompleteAstrologyGuidePdfExporter.exportAndShareCompleteGuidePdf(
                                        context = pdfContext,
                                        nativeName = parsed.request.place,
                                        parsed = parsed,
                                        aiSummary = null
                                    )
                                },
                                modifier = Modifier
                                    .fillMaxWidth()
                                    .heightIn(min = 48.dp)
                                    .testTag("shastra_export_complete_pdf_button"),
                                colors = ButtonDefaults.buttonColors(
                                    containerColor = MaterialTheme.colorScheme.primary,
                                    contentColor = MaterialTheme.colorScheme.onPrimary
                                )
                            ) {
                                Icon(
                                    imageVector = Icons.Default.PictureAsPdf,
                                    contentDescription = "Export Complete Rules and Shastra PDF",
                                    modifier = Modifier.size(18.dp)
                                )
                                Spacer(modifier = Modifier.width(8.dp))
                                Text(
                                    text = "Export Complete Astrology Guide PDF",
                                    fontWeight = FontWeight.Bold
                                )
                            }
                        }
                    }
                }

                // Feature 2: Unified "My Bookmarked Shlokas" Study Vault across all 35 Granthas (10 Room tables)
                item(key = "bookmarked_shlokas_study_vault") {
                    val allBookmarked = remember(
                        bphsVerses,
                        brihatSamhitaVerses,
                        phaladeepikaVerses,
                        saravaliVerses,
                        jatakaParijataVerses,
                        sarvarthaChintamaniVerses,
                        uttaraKalamritaVerses,
                        jatakaTattvaVerses,
                        horaSaraVerses,
                        decaShastraVerses
                    ) {
                        collectAllBookmarkedShlokas(
                            bphsVerses = bphsVerses,
                            onToggleBphsBookmark = onToggleBphsBookmark,
                            brihatSamhitaVerses = brihatSamhitaVerses,
                            onToggleBrihatSamhitaBookmark = onToggleBrihatSamhitaBookmark,
                            phaladeepikaVerses = phaladeepikaVerses,
                            onTogglePhaladeepikaBookmark = onTogglePhaladeepikaBookmark,
                            saravaliVerses = saravaliVerses,
                            onToggleSaravaliBookmark = onToggleSaravaliBookmark,
                            jatakaParijataVerses = jatakaParijataVerses,
                            onToggleJatakaParijataBookmark = onToggleJatakaParijataBookmark,
                            sarvarthaChintamaniVerses = sarvarthaChintamaniVerses,
                            onToggleSarvarthaChintamaniBookmark = onToggleSarvarthaChintamaniBookmark,
                            uttaraKalamritaVerses = uttaraKalamritaVerses,
                            onToggleUttaraKalamritaBookmark = onToggleUttaraKalamritaBookmark,
                            jatakaTattvaVerses = jatakaTattvaVerses,
                            onToggleJatakaTattvaBookmark = onToggleJatakaTattvaBookmark,
                            horaSaraVerses = horaSaraVerses,
                            onToggleHoraSaraBookmark = onToggleHoraSaraBookmark,
                            decaShastraVerses = decaShastraVerses,
                            onToggleDecaShastraBookmark = onToggleDecaShastraBookmark
                        )
                    }
                    BookmarkedShlokasVaultCard(
                        bookmarkedItems = allBookmarked,
                        onAskGoogleAi = onAskGoogleAi,
                        modifier = Modifier
                            .fillMaxWidth()
                            .widthIn(max = 720.dp)
                    )
                }

                // 00. Categorized 6-Section Classical Library (#30–#64) & Active Chart Shloka Badge Dashboard
                item(key = "canonical_grantha_selector_strip") {
                    val laghuRules = remember(parsed) { ShastraRuleAndPredictionEngine.computeLaghuParashariRules(parsed.lagnaRasi) }
                    val nadiBhrigu = remember(parsed) { ShastraRuleAndPredictionEngine.computeNadiAndBhriguSynthesis(parsed) }
                    val ratnaKarma = remember(parsed) { ShastraRuleAndPredictionEngine.computeRatnaAndKarmaVipakaSynthesis(parsed) }
                    val tajikaSummary = remember(parsed) { ShastraRuleAndPredictionEngine.computeTajikaNilakanthiAndHayanaratnaSummary(parsed) }
                    val prashnaSummary = remember(parsed) { ShastraRuleAndPredictionEngine.computeClassicalPrashnaTrisphutaSummary(parsed) }
                    var showRuleEngineSummary by rememberSaveable { mutableStateOf(false) }

                    Surface(
                        color = MaterialTheme.colorScheme.surfaceVariant.copy(alpha = 0.94f),
                        shape = RoundedCornerShape(16.dp),
                        modifier = Modifier
                            .fillMaxWidth()
                            .widthIn(max = 720.dp)
                            .border(
                                1.2.dp,
                                MaterialTheme.colorScheme.primary.copy(alpha = 0.55f),
                                RoundedCornerShape(16.dp)
                            )
                    ) {
                        Column(
                            modifier = Modifier.padding(12.dp),
                            verticalArrangement = Arrangement.spacedBy(10.dp)
                        ) {
                            Row(
                                modifier = Modifier.fillMaxWidth(),
                                horizontalArrangement = Arrangement.SpaceBetween,
                                verticalAlignment = Alignment.CenterVertically
                            ) {
                                Column(modifier = Modifier.weight(1f)) {
                                    Text(
                                        text = "35 Canonical Shastra Granthas (#30–#64 • Room SQLite v19)",
                                        style = MaterialTheme.typography.titleSmall,
                                        fontWeight = FontWeight.Bold,
                                        color = MaterialTheme.colorScheme.primary
                                    )
                                    Text(
                                        text = "Categorized 6-Section Classical Library • संस्कृत (Devanagari + IAST) • हिन्दी • English",
                                        style = MaterialTheme.typography.labelSmall,
                                        color = MaterialTheme.colorScheme.onSurfaceVariant
                                    )
                                }
                                Surface(
                                    color = MaterialTheme.colorScheme.primaryContainer,
                                    shape = RoundedCornerShape(50)
                                ) {
                                    Text(
                                        text = "✦ MATCHED SHLOKAS ($matchedTotalGranthaCount)",
                                        style = MaterialTheme.typography.labelSmall,
                                        fontWeight = FontWeight.Bold,
                                        color = MaterialTheme.colorScheme.onPrimaryContainer,
                                        modifier = Modifier.padding(horizontal = 10.dp, vertical = 4.dp)
                                    )
                                }
                            }

                            // Active Chart Shloka & Rule Engine Trigger Summary Strip (Heading-First -> Tap to Expand)
                            Surface(
                                color = MaterialTheme.colorScheme.surface.copy(alpha = 0.9f),
                                shape = RoundedCornerShape(12.dp),
                                modifier = Modifier
                                    .fillMaxWidth()
                                    .clickable { showRuleEngineSummary = !showRuleEngineSummary }
                            ) {
                                Column(
                                    modifier = Modifier.padding(10.dp),
                                    verticalArrangement = Arrangement.spacedBy(4.dp)
                                ) {
                                    Row(
                                        modifier = Modifier.fillMaxWidth(),
                                        horizontalArrangement = Arrangement.SpaceBetween,
                                        verticalAlignment = Alignment.CenterVertically
                                    ) {
                                        Text(
                                            text = "ACTIVE RULE ENGINE TRIGGERS (${parsed.lagnaRasi.sanskritName} Lagna) — Tap to ${if (showRuleEngineSummary) "Hide" else "View"}",
                                            style = MaterialTheme.typography.labelSmall,
                                            fontWeight = FontWeight.Bold,
                                            color = MaterialTheme.colorScheme.secondary,
                                            modifier = Modifier.weight(1f)
                                        )
                                        Icon(
                                            imageVector = if (showRuleEngineSummary) Icons.Default.ExpandLess else Icons.Default.ExpandMore,
                                            contentDescription = "Toggle Rule Engine Summary",
                                            tint = MaterialTheme.colorScheme.secondary,
                                            modifier = Modifier.size(18.dp)
                                        )
                                    }
                                    AnimatedVisibility(visible = showRuleEngineSummary) {
                                        Text(
                                            text = "• [A & B: #30–#48 Hora & Jataka] Laghu Parashari (#41) Yogakaraka: ${laghuRules.yogakarakaPlanet} • Maraka: ${laghuRules.marakaLords2And7}\n" +
                                                "• [C & D: #49–#55 Muhurta & Prashna] $prashnaSummary\n" +
                                                "• [E & F: #56–#64 Tajika, Nadi & Ratna] ${tajikaSummary.lines().firstOrNull().orEmpty()} • $nadiBhrigu • ${ratnaKarma.substringBefore(";")}",
                                            style = MaterialTheme.typography.labelSmall,
                                            color = MaterialTheme.colorScheme.onSurfaceVariant
                                        )
                                    }
                                }
                            }

                            // 6-Section Classical Library Category Filter Row (A through F)
                            val classicalSections = listOf(
                                "ALL_SECTIONS" to "All 6 Sections (#30–#64)",
                                "SECTION_A" to "A. Hora & Samhita Mahagranthas (#30–#38)",
                                "SECTION_B" to "B. Jataka, Sutra & Bhava (#39–#48)",
                                "SECTION_C" to "C. Muhurta & Vivaha (#49–#52)",
                                "SECTION_D" to "D. Prashna Horary (#53–#55)",
                                "SECTION_E" to "E. Tajika Varshaphal (#56–#57)",
                                "SECTION_F" to "F. Karmavipaka, Nadi & Ratna (#58–#64)"
                            )
                            LazyRow(
                                horizontalArrangement = Arrangement.spacedBy(6.dp),
                                modifier = Modifier.fillMaxWidth()
                            ) {
                                items(classicalSections) { (secCode, secLabel) ->
                                    val isSecSelected = activeClassicalSection == secCode
                                    FilterChip(
                                        selected = isSecSelected,
                                        onClick = {
                                            activeClassicalSection = secCode
                                            activeGranthaTab = "ALL_GRANTHAS"
                                        },
                                        label = {
                                            Text(
                                                text = secLabel,
                                                style = MaterialTheme.typography.labelSmall,
                                                fontWeight = if (isSecSelected) FontWeight.Bold else FontWeight.Medium
                                            )
                                        },
                                        colors = FilterChipDefaults.filterChipColors(
                                            selectedContainerColor = MaterialTheme.colorScheme.secondary,
                                            selectedLabelColor = MaterialTheme.colorScheme.onSecondary
                                        )
                                    )
                                }
                            }

                            LazyRow(
                                horizontalArrangement = Arrangement.spacedBy(8.dp),
                                modifier = Modifier.fillMaxWidth()
                            ) {
                                val decaTabs = CanonicalGranthaSpec.entries.mapIndexedNotNull { idx, spec ->
                                    val count = matchedDecaCountsByGrantha[spec.granthaCode] ?: 0
                                    if (count > 0) {
                                        spec.granthaCode to "#${idx + 39} ${spec.tabTitle} ($count)"
                                    } else {
                                        null
                                    }
                                }
                                val primaryTabs = buildList {
                                    add("ALL_GRANTHAS" to "Matched Granthas ($matchedTotalGranthaCount Shlokas)")
                                    if (matchedBphsCount > 0) add("BPHS" to "#30 बृहत्पाराशरहोराशास्त्रम् • BPHS ($matchedBphsCount)")
                                    if (matchedBrihatSamhitaCount > 0) add("BRIHAT_SAMHITA" to "#31 वराहमिहिर बृहत्संहिता • Brihat Samhita ($matchedBrihatSamhitaCount)")
                                    if (matchedPhaladeepikaCount > 0) add("PHALADEEPIKA" to "#32 मन्त्रेश्वर फलदीपिका • Phaladipika ($matchedPhaladeepikaCount)")
                                    if (matchedSaravaliCount > 0) add("SARAVALI" to "#33 कल्याणवर्मा सारावली • Saravali ($matchedSaravaliCount)")
                                    if (matchedJatakaParijataCount > 0) add("JATAKA_PARIJATA" to "#34 वैद्यनाथ जातकपारिजातः • Jataka Parijata ($matchedJatakaParijataCount)")
                                    if (matchedSarvarthaCount > 0) add("SARVARTHA_CHINTAMANI" to "#35 वेंकटेश सर्वार्थचिन्तामणिः • Sarvartha Chintamani ($matchedSarvarthaCount)")
                                    if (matchedUttaraKalamritaCount > 0) add("UTTARA_KALAMRITA" to "#36 कालिदास उत्तरकालामृतम् • Uttara Kalamrita ($matchedUttaraKalamritaCount)")
                                    if (matchedJatakaTattvaCount > 0) add("JATAKA_TATTVA" to "#37 महादेव जातकतत्त्वम् • Jataka Tattva ($matchedJatakaTattvaCount)")
                                    if (matchedHoraSaraCount > 0) add("HORA_SARA" to "#38 पृथुयशस् होरासारः • Hora Sara ($matchedHoraSaraCount)")
                                }
                                val granthaTabs = primaryTabs + decaTabs
                                items(granthaTabs) { (code, label) ->
                                    val selected = activeGranthaTab == code
                                    FilterChip(
                                        selected = selected,
                                        onClick = { activeGranthaTab = code },
                                        label = {
                                            Text(
                                                text = label,
                                                style = MaterialTheme.typography.labelSmall,
                                                fontWeight = if (selected) FontWeight.Bold else FontWeight.Medium
                                            )
                                        },
                                        colors = FilterChipDefaults.filterChipColors(
                                            selectedContainerColor = MaterialTheme.colorScheme.primary,
                                            selectedLabelColor = MaterialTheme.colorScheme.onPrimary
                                        ),
                                        modifier = Modifier.testTag("grantha_tab_${code.lowercase()}")
                                    )
                                }
                            }
                        }
                    }
                }

                val showSectionA = activeClassicalSection == "ALL_SECTIONS" || activeClassicalSection == "SECTION_A"

                // 0A. Canonical Brihat Parashara Hora Shastra (BPHS) Trilingual Room Database Card (#30)
                if (matchedBphsCount > 0 && ((activeGranthaTab == "ALL_GRANTHAS" && showSectionA) || activeGranthaTab == "BPHS")) {
                    item(key = "bphs_trilingual_grantha_codex") {
                        BphsGranthaExplorerCard(
                            verses = bphsVerses,
                            parsed = parsed,
                            onToggleBookmark = onToggleBphsBookmark,
                            onAskGoogleAi = if (onAskGoogleAi != null) {
                                { _, prompt -> onAskGoogleAi(prompt) }
                            } else null,
                            modifier = Modifier
                                .fillMaxWidth()
                                .widthIn(max = 720.dp)
                        )
                    }
                }

                // 0B. Canonical Brihat Samhita (Acharya Varahamihira) Trilingual Room Database Card (#31)
                if (matchedBrihatSamhitaCount > 0 && ((activeGranthaTab == "ALL_GRANTHAS" && showSectionA) || activeGranthaTab == "BRIHAT_SAMHITA")) {
                    item(key = "brihat_samhita_trilingual_grantha_codex") {
                        BrihatSamhitaExplorerCard(
                            verses = brihatSamhitaVerses,
                            parsed = parsed,
                            onToggleBookmark = onToggleBrihatSamhitaBookmark,
                            onAskGoogleAi = if (onAskGoogleAi != null) {
                                { _, prompt -> onAskGoogleAi(prompt) }
                            } else null,
                            modifier = Modifier
                                .fillMaxWidth()
                                .widthIn(max = 720.dp)
                        )
                    }
                }

                // 0C. Canonical Phaladeepika (Acharya Mantreshwara: On Strength, Livelihood & Yogas) Trilingual Room Database Card (#32)
                if (matchedPhaladeepikaCount > 0 && ((activeGranthaTab == "ALL_GRANTHAS" && showSectionA) || activeGranthaTab == "PHALADEEPIKA")) {
                    item(key = "phaladeepika_trilingual_grantha_codex") {
                        PhaladeepikaExplorerCard(
                            verses = phaladeepikaVerses,
                            parsed = parsed,
                            onToggleBookmark = onTogglePhaladeepikaBookmark,
                            onAskGoogleAi = if (onAskGoogleAi != null) {
                                { _, prompt -> onAskGoogleAi(prompt) }
                            } else null,
                            modifier = Modifier
                                .fillMaxWidth()
                                .widthIn(max = 720.dp)
                        )
                    }
                }

                // 0D. Canonical Saravali (King Kalyanavarma: Great Compendium of Conjunctions) Trilingual Room Database Card (#33)
                if (matchedSaravaliCount > 0 && ((activeGranthaTab == "ALL_GRANTHAS" && showSectionA) || activeGranthaTab == "SARAVALI")) {
                    item(key = "saravali_trilingual_grantha_codex") {
                        SaravaliExplorerCard(
                            verses = saravaliVerses,
                            parsed = parsed,
                            onToggleBookmark = onToggleSaravaliBookmark,
                            onAskGoogleAi = if (onAskGoogleAi != null) {
                                { _, prompt -> onAskGoogleAi(prompt) }
                            } else null,
                            modifier = Modifier
                                .fillMaxWidth()
                                .widthIn(max = 720.dp)
                        )
                    }
                }

                // 0E. Canonical Jataka Parijata (Acharya Vaidyanatha Dikshita: Houses, Royal Yogas, Longevity & Kalachakra) Trilingual Room Database Card (#34)
                if (matchedJatakaParijataCount > 0 && ((activeGranthaTab == "ALL_GRANTHAS" && showSectionA) || activeGranthaTab == "JATAKA_PARIJATA")) {
                    item(key = "jataka_parijata_trilingual_grantha_codex") {
                        JatakaParijataExplorerCard(
                            verses = jatakaParijataVerses,
                            parsed = parsed,
                            onToggleBookmark = onToggleJatakaParijataBookmark,
                            onAskGoogleAi = if (onAskGoogleAi != null) {
                                { _, prompt -> onAskGoogleAi(prompt) }
                            } else null,
                            modifier = Modifier
                                .fillMaxWidth()
                                .widthIn(max = 720.dp)
                        )
                    }
                }

                // 0F. Canonical Sarvartha Chintamani (Acharya Venkatesha Daivajna: House-by-House Results, Longevity & Dashas) Trilingual Room Database Card (#35)
                if (matchedSarvarthaCount > 0 && ((activeGranthaTab == "ALL_GRANTHAS" && showSectionA) || activeGranthaTab == "SARVARTHA_CHINTAMANI")) {
                    item(key = "sarvartha_chintamani_trilingual_grantha_codex") {
                        SarvarthaChintamaniExplorerCard(
                            verses = sarvarthaChintamaniVerses,
                            parsed = parsed,
                            onToggleBookmark = onToggleSarvarthaChintamaniBookmark,
                            onAskGoogleAi = if (onAskGoogleAi != null) {
                                { _, prompt -> onAskGoogleAi(prompt) }
                            } else null,
                            modifier = Modifier
                                .fillMaxWidth()
                                .widthIn(max = 720.dp)
                        )
                    }
                }

                // 0G. Canonical Uttara Kalamrita (Mahakavi Kalidasa: Book of Birth Charts & Planet Periods) Trilingual Room Database Card (#36)
                if (matchedUttaraKalamritaCount > 0 && ((activeGranthaTab == "ALL_GRANTHAS" && showSectionA) || activeGranthaTab == "UTTARA_KALAMRITA")) {
                    item(key = "uttara_kalamrita_trilingual_grantha_codex") {
                        UttaraKalamritaExplorerCard(
                            verses = uttaraKalamritaVerses,
                            parsed = parsed,
                            onToggleBookmark = onToggleUttaraKalamritaBookmark,
                            onAskGoogleAi = if (onAskGoogleAi != null) {
                                { _, prompt -> onAskGoogleAi(prompt) }
                            } else null,
                            modifier = Modifier
                                .fillMaxWidth()
                                .widthIn(max = 720.dp)
                        )
                    }
                }

                // 0H. Canonical Jataka Tattva (Pandit Mahadeva Pathaka: Book on Birth Charts in Short Sutras) Trilingual Room Database Card (#37)
                if (matchedJatakaTattvaCount > 0 && ((activeGranthaTab == "ALL_GRANTHAS" && showSectionA) || activeGranthaTab == "JATAKA_TATTVA")) {
                    item(key = "jataka_tattva_trilingual_grantha_codex") {
                        JatakaTattvaExplorerCard(
                            verses = jatakaTattvaVerses,
                            parsed = parsed,
                            onToggleBookmark = onToggleJatakaTattvaBookmark,
                            onAskGoogleAi = if (onAskGoogleAi != null) {
                                { _, prompt -> onAskGoogleAi(prompt) }
                            } else null,
                            modifier = Modifier
                                .fillMaxWidth()
                                .widthIn(max = 720.dp)
                        )
                    }
                }

                // 0I. Canonical Hora Sara (Acharya Prithuyashas: Book on Birth Astrology) Trilingual Room Database Card (#38)
                if (matchedHoraSaraCount > 0 && ((activeGranthaTab == "ALL_GRANTHAS" && showSectionA) || activeGranthaTab == "HORA_SARA")) {
                    item(key = "hora_sara_trilingual_grantha_codex") {
                        HoraSaraExplorerCard(
                            verses = horaSaraVerses,
                            parsed = parsed,
                            onToggleBookmark = onToggleHoraSaraBookmark,
                            onAskGoogleAi = if (onAskGoogleAi != null) {
                                { _, prompt -> onAskGoogleAi(prompt) }
                            } else null,
                            modifier = Modifier
                                .fillMaxWidth()
                                .widthIn(max = 720.dp)
                        )
                    }
                }

                // 0J..0S. Canonical 26 Shastras (#39 Bhava Kutuhala through #64 Ratna Jyotisha Sangraha) across Sections B, C, D, E, F
                CanonicalGranthaSpec.entries.forEach { spec ->
                    val specMatchedCount = matchedDecaCountsByGrantha[spec.granthaCode] ?: 0
                    val matchesClassicalSection = when (activeClassicalSection) {
                        "ALL_SECTIONS" -> true
                        "SECTION_B" -> spec.granthaOrder in 1..10      // #39–#48
                        "SECTION_C" -> spec.granthaOrder in 11..14     // #49–#52
                        "SECTION_D" -> spec.granthaOrder in 15..17     // #53–#55
                        "SECTION_E" -> spec.granthaOrder in 18..19     // #56–#57
                        "SECTION_F" -> spec.granthaOrder in 20..26     // #58–#64
                        else -> false
                    }
                    if (specMatchedCount > 0 && ((activeGranthaTab == "ALL_GRANTHAS" && matchesClassicalSection) || activeGranthaTab == spec.granthaCode)) {
                        item(key = "deca_shastra_codex_${spec.granthaCode}") {
                            CanonicalShastraExplorerCard(
                                granthaSpec = spec,
                                verses = decaShastraVerses,
                                parsed = parsed,
                                onToggleBookmark = onToggleDecaShastraBookmark,
                                onAskGoogleAi = if (onAskGoogleAi != null) {
                                    { _, prompt -> onAskGoogleAi(prompt) }
                                } else null,
                                modifier = Modifier
                                    .fillMaxWidth()
                                    .widthIn(max = 720.dp)
                            )
                        }
                    }
                }

                // 0. Visual Shastra Charts Atlas Quick-Launch Card
                if (parsed.divisionalCharts.isNotEmpty()) {
                    item {
                        Card(
                            modifier = Modifier
                                .fillMaxWidth()
                                .widthIn(max = 720.dp)
                                .border(
                                    width = 1.5.dp,
                                    brush = Brush.horizontalGradient(
                                        colors = listOf(
                                            MaterialTheme.colorScheme.primary,
                                            MaterialTheme.colorScheme.secondary
                                        )
                                    ),
                                    shape = RoundedCornerShape(20.dp)
                                )
                                .clickable(onClick = onOpenAllCharts)
                                .testTag("shastra_open_charts_atlas_card"),
                            shape = RoundedCornerShape(20.dp),
                            colors = CardDefaults.cardColors(
                                containerColor = MaterialTheme.colorScheme.surfaceVariant
                            )
                        ) {
                            Row(
                                modifier = Modifier
                                    .fillMaxWidth()
                                    .background(
                                        Brush.horizontalGradient(
                                            colors = listOf(
                                                MaterialTheme.colorScheme.primaryContainer.copy(alpha = 0.65f),
                                                MaterialTheme.colorScheme.secondaryContainer.copy(alpha = 0.5f)
                                            )
                                        )
                                    )
                                    .padding(16.dp),
                                horizontalArrangement = Arrangement.SpaceBetween,
                                verticalAlignment = Alignment.CenterVertically
                            ) {
                                Row(
                                    verticalAlignment = Alignment.CenterVertically,
                                    horizontalArrangement = Arrangement.spacedBy(12.dp),
                                    modifier = Modifier.weight(1f)
                                ) {
                                    Surface(
                                        color = MaterialTheme.colorScheme.primary,
                                        shape = CircleShape,
                                        modifier = Modifier.size(44.dp)
                                    ) {
                                        Box(contentAlignment = Alignment.Center) {
                                            Icon(
                                                imageVector = Icons.Default.GridView,
                                                contentDescription = null,
                                                tint = MaterialTheme.colorScheme.onPrimary,
                                                modifier = Modifier.size(22.dp)
                                            )
                                        }
                                    }
                                    Column(verticalArrangement = Arrangement.spacedBy(2.dp)) {
                                        Text(
                                            text = "Visual Shastra & Varga Charts Atlas (${parsed.divisionalCharts.size} Charts)",
                                            style = MaterialTheme.typography.titleMedium,
                                            fontWeight = FontWeight.Bold,
                                            color = MaterialTheme.colorScheme.primary
                                        )
                                        Text(
                                            text = "View all 23 Divisional Vargas (D-1 to D-144), Chandra, Surya, Karakamsa, Arudha Pada, Upagraha & SAV Bindu Chakras in interactive South/North Indian Kundali diagrams.",
                                            style = MaterialTheme.typography.bodySmall,
                                            color = MaterialTheme.colorScheme.onSurfaceVariant
                                        )
                                    }
                                }
                                Spacer(modifier = Modifier.width(8.dp))
                                Surface(
                                    color = MaterialTheme.colorScheme.primary,
                                    shape = RoundedCornerShape(50)
                                ) {
                                    Row(
                                        modifier = Modifier.padding(horizontal = 12.dp, vertical = 8.dp),
                                        verticalAlignment = Alignment.CenterVertically,
                                        horizontalArrangement = Arrangement.spacedBy(4.dp)
                                    ) {
                                        Text(
                                            text = "Open Charts",
                                            style = MaterialTheme.typography.labelMedium,
                                            fontWeight = FontWeight.Bold,
                                            color = MaterialTheme.colorScheme.onPrimary
                                        )
                                        Icon(
                                            imageVector = Icons.AutoMirrored.Filled.ArrowForward,
                                            contentDescription = null,
                                            tint = MaterialTheme.colorScheme.onPrimary,
                                            modifier = Modifier.size(16.dp)
                                        )
                                    }
                                }
                            }
                        }
                    }
                }

                // 1. Natal Overview & Arrangement Controls Card
                item {
                    Card(
                        modifier = Modifier
                            .fillMaxWidth()
                            .widthIn(max = 720.dp)
                            .border(
                                1.dp,
                                MaterialTheme.colorScheme.primary.copy(alpha = 0.45f),
                                RoundedCornerShape(20.dp)
                            ),
                        shape = RoundedCornerShape(20.dp),
                        colors = CardDefaults.cardColors(
                            containerColor = MaterialTheme.colorScheme.surfaceVariant
                        )
                    ) {
                        Column(
                            modifier = Modifier.padding(16.dp),
                            verticalArrangement = Arrangement.spacedBy(12.dp)
                        ) {
                            Row(
                                modifier = Modifier.fillMaxWidth(),
                                horizontalArrangement = Arrangement.SpaceBetween,
                                verticalAlignment = Alignment.CenterVertically
                            ) {
                                Column(modifier = Modifier.weight(1f)) {
                                    Text(
                                        text = "Vedic Shastra Compendium",
                                        style = MaterialTheme.typography.headlineSmall,
                                        color = MaterialTheme.colorScheme.primary
                                    )
                                    Text(
                                        text = "${parsed.request.place} • ${parsed.request.date} at ${parsed.request.time} • ${populatedCategories.size} Chapters (${filteredSections.size} Sections)",
                                        style = MaterialTheme.typography.bodySmall,
                                        color = MaterialTheme.colorScheme.onSurfaceVariant
                                    )
                                }

                                OutlinedButton(
                                    onClick = {
                                        val nextState = !defaultExpanded
                                        defaultExpanded = nextState
                                        expandedSectionMap.clear()
                                    },
                                    contentPadding = PaddingValues(horizontal = 12.dp, vertical = 6.dp),
                                    modifier = Modifier.testTag("toggle_expand_all_button")
                                ) {
                                    Icon(
                                        imageVector = if (defaultExpanded) Icons.Default.UnfoldLess else Icons.Default.UnfoldMore,
                                        contentDescription = null,
                                        modifier = Modifier.size(16.dp)
                                    )
                                    Spacer(modifier = Modifier.width(6.dp))
                                    Text(if (defaultExpanded) "Collapse" else "Expand")
                                }
                            }

                            // 4 Key Natal Highlights Strip
                            FlowRow(
                                modifier = Modifier.fillMaxWidth(),
                                maxItemsInEachRow = 2,
                                horizontalArrangement = Arrangement.spacedBy(8.dp),
                                verticalArrangement = Arrangement.spacedBy(8.dp)
                            ) {
                                SummaryBadge(
                                    label = "Udaya Lagna",
                                    value = "${parsed.lagnaRasi.sanskritName} (${parsed.lagnaRasi.englishName})",
                                    modifier = Modifier.weight(1f)
                                )
                                SummaryBadge(
                                    label = "Chandra Rasi",
                                    value = parsed.panchanga.rasiOfMoon,
                                    modifier = Modifier.weight(1f)
                                )
                                SummaryBadge(
                                    label = "Janma Nakshatra",
                                    value = parsed.panchanga.nakshatra,
                                    modifier = Modifier.weight(1f)
                                )
                                SummaryBadge(
                                    label = "Tithi & Vara",
                                    value = "${parsed.panchanga.tithi} • ${parsed.panchanga.vara}",
                                    modifier = Modifier.weight(1f)
                                )
                            }

                            HorizontalDivider(color = MaterialTheme.colorScheme.outline.copy(alpha = 0.25f))

                            // Arrangement Mode Selector (4 Layouts)
                            Column(verticalArrangement = Arrangement.spacedBy(6.dp)) {
                                Text(
                                    text = "View Arrangement: ${arrangementMode.label} — ${arrangementMode.subtitle}",
                                    style = MaterialTheme.typography.labelMedium,
                                    color = MaterialTheme.colorScheme.secondary
                                )
                                LazyRow(
                                    horizontalArrangement = Arrangement.spacedBy(8.dp),
                                    verticalAlignment = Alignment.CenterVertically
                                ) {
                                    items(ShastraArrangementMode.entries) { mode ->
                                        FilterChip(
                                            selected = arrangementMode == mode,
                                            onClick = { arrangementModeId = mode.id },
                                            label = { Text(mode.label) },
                                            leadingIcon = {
                                                Icon(
                                                    imageVector = mode.icon,
                                                    contentDescription = null,
                                                    modifier = Modifier.size(16.dp)
                                                )
                                            },
                                            colors = FilterChipDefaults.filterChipColors(
                                                selectedContainerColor = MaterialTheme.colorScheme.primary,
                                                selectedLabelColor = MaterialTheme.colorScheme.onPrimary,
                                                selectedLeadingIconColor = MaterialTheme.colorScheme.onPrimary
                                            ),
                                            modifier = Modifier.testTag("arrangement_mode_${mode.id}")
                                        )
                                    }
                                }
                            }

                            // Sort Order Selector (3 Sort Modes)
                            Row(
                                modifier = Modifier.fillMaxWidth(),
                                verticalAlignment = Alignment.CenterVertically,
                                horizontalArrangement = Arrangement.spacedBy(8.dp)
                            ) {
                                Icon(
                                    imageVector = Icons.AutoMirrored.Filled.Sort,
                                    contentDescription = null,
                                    tint = MaterialTheme.colorScheme.onSurfaceVariant,
                                    modifier = Modifier.size(16.dp)
                                )
                                Text(
                                    text = "Order:",
                                    style = MaterialTheme.typography.labelSmall,
                                    color = MaterialTheme.colorScheme.onSurfaceVariant
                                )
                                LazyRow(horizontalArrangement = Arrangement.spacedBy(6.dp)) {
                                    items(SectionSortOrder.entries) { order ->
                                        FilterChip(
                                            selected = sortOrder == order,
                                            onClick = { sortOrderId = order.id },
                                            label = { Text(order.label) },
                                            colors = FilterChipDefaults.filterChipColors(
                                                selectedContainerColor = MaterialTheme.colorScheme.secondaryContainer,
                                                selectedLabelColor = MaterialTheme.colorScheme.onSecondaryContainer
                                            )
                                        )
                                    }
                                }
                            }
                        }
                    }
                }

                // 2. Search Bar & Category Chapter Filter / Book Pager Bar
                item {
                    Column(
                        modifier = Modifier
                            .fillMaxWidth()
                            .widthIn(max = 720.dp),
                        verticalArrangement = Arrangement.spacedBy(10.dp)
                    ) {
                        OutlinedTextField(
                            value = searchQuery,
                            onValueChange = { searchQuery = it },
                            label = { Text("Filter any planet, varga, yoga, dasha, bindu, or house…") },
                            leadingIcon = {
                                Icon(Icons.Default.Search, contentDescription = null)
                            },
                            singleLine = true,
                            modifier = Modifier
                                .fillMaxWidth()
                                .testTag("api_search_input")
                        )

                        if (arrangementMode == ShastraArrangementMode.CHAPTER_BOOK && populatedCategories.isNotEmpty()) {
                            val safeIdx = activeChapterIndex.coerceIn(0, populatedCategories.lastIndex)
                            val activeCat = populatedCategories[safeIdx]
                            ChapterPagerHeaderCard(
                                currentIndex = safeIdx,
                                totalChapters = populatedCategories.size,
                                category = activeCat,
                                sectionCount = groupedSections[activeCat]?.size ?: 0,
                                onPrevious = {
                                    activeChapterIndex =
                                        if (safeIdx > 0) safeIdx - 1 else populatedCategories.lastIndex
                                },
                                onNext = {
                                    activeChapterIndex =
                                        if (safeIdx < populatedCategories.lastIndex) safeIdx + 1 else 0
                                }
                            )
                        } else {
                            LazyRow(
                                horizontalArrangement = Arrangement.spacedBy(8.dp),
                                verticalAlignment = Alignment.CenterVertically
                            ) {
                                item {
                                    FilterChip(
                                        selected = selectedCategoryId == "all",
                                        onClick = { selectedCategoryId = "all" },
                                        label = {
                                            Text("All Chapters (${filteredSections.size})")
                                        },
                                        leadingIcon = {
                                            Icon(
                                                imageVector = Icons.Default.FilterList,
                                                contentDescription = null,
                                                modifier = Modifier.size(16.dp)
                                            )
                                        },
                                        colors = FilterChipDefaults.filterChipColors(
                                            selectedContainerColor = MaterialTheme.colorScheme.primaryContainer,
                                            selectedLabelColor = MaterialTheme.colorScheme.onPrimaryContainer
                                        )
                                    )
                                }

                                items(populatedCategories) { category ->
                                    val count = groupedSections[category]?.size ?: 0
                                    FilterChip(
                                        selected = selectedCategoryId == category.id,
                                        onClick = {
                                            selectedCategoryId =
                                                if (selectedCategoryId == category.id) "all" else category.id
                                        },
                                        label = {
                                            Text("${category.shortTitle} ($count)")
                                        },
                                        leadingIcon = {
                                            Icon(
                                                imageVector = category.icon,
                                                contentDescription = null,
                                                modifier = Modifier.size(16.dp)
                                            )
                                        },
                                        colors = FilterChipDefaults.filterChipColors(
                                            selectedContainerColor = MaterialTheme.colorScheme.primaryContainer,
                                            selectedLabelColor = MaterialTheme.colorScheme.onPrimaryContainer
                                        )
                                    )
                                }
                            }
                        }
                    }
                }

                // 3. Render Sections According to Selected Arrangement Mode
                visibleGroups.forEach { (category, sectionsInGroup) ->
                    item(key = "group_header_${category.id}") {
                        ShastraGroupBanner(
                            category = category,
                            sectionCount = sectionsInGroup.size,
                            sections = sectionsInGroup,
                            modifier = Modifier
                                .fillMaxWidth()
                                .widthIn(max = 720.dp)
                        )
                    }

                    itemsIndexed(
                        items = sectionsInGroup,
                        key = { idx, sec -> "${category.id}_${idx}_${sec.title}" }
                    ) { idx, section ->
                        val sectionKey = "${category.id}_${idx}_${section.title}"
                        val isExpanded = expandedSectionMap[sectionKey] ?: (defaultExpanded && idx < 2)
                        ArrangedSectionCard(
                            section = section,
                            arrangementMode = arrangementMode,
                            isExpanded = isExpanded,
                            onToggleExpand = {
                                expandedSectionMap[sectionKey] = !isExpanded
                            },
                            modifier = Modifier
                                .fillMaxWidth()
                                .widthIn(max = 720.dp)
                        )
                    }
                }
            }
        }
    }
}

@Composable
private fun ChapterPagerHeaderCard(
    currentIndex: Int,
    totalChapters: Int,
    category: ShastraGroupCategory,
    sectionCount: Int,
    onPrevious: () -> Unit,
    onNext: () -> Unit
) {
    Surface(
        color = MaterialTheme.colorScheme.secondaryContainer.copy(alpha = 0.65f),
        shape = RoundedCornerShape(16.dp),
        modifier = Modifier.fillMaxWidth()
    ) {
        Row(
            modifier = Modifier
                .fillMaxWidth()
                .padding(horizontal = 8.dp, vertical = 8.dp),
            verticalAlignment = Alignment.CenterVertically,
            horizontalArrangement = Arrangement.SpaceBetween
        ) {
            IconButton(onClick = onPrevious) {
                Icon(
                    imageVector = Icons.AutoMirrored.Filled.ArrowBack,
                    contentDescription = "Previous Chapter",
                    tint = MaterialTheme.colorScheme.primary
                )
            }

            Column(
                horizontalAlignment = Alignment.CenterHorizontally,
                modifier = Modifier.weight(1f)
            ) {
                Text(
                    text = "Chapter ${currentIndex + 1} of $totalChapters • $sectionCount Sections",
                    style = MaterialTheme.typography.labelSmall,
                    color = MaterialTheme.colorScheme.secondary
                )
                Text(
                    text = category.title,
                    style = MaterialTheme.typography.titleMedium,
                    fontWeight = FontWeight.Bold,
                    color = MaterialTheme.colorScheme.onSecondaryContainer
                )
            }

            IconButton(onClick = onNext) {
                Icon(
                    imageVector = Icons.AutoMirrored.Filled.ArrowForward,
                    contentDescription = "Next Chapter",
                    tint = MaterialTheme.colorScheme.primary
                )
            }
        }
    }
}

@Composable
private fun SummaryBadge(
    label: String,
    value: String,
    modifier: Modifier = Modifier
) {
    Surface(
        color = MaterialTheme.colorScheme.background,
        shape = RoundedCornerShape(12.dp),
        modifier = modifier
    ) {
        Column(modifier = Modifier.padding(horizontal = 12.dp, vertical = 8.dp)) {
            Text(
                text = label,
                style = MaterialTheme.typography.labelSmall,
                color = MaterialTheme.colorScheme.secondary
            )
            Text(
                text = value,
                style = MaterialTheme.typography.bodyMedium,
                fontWeight = FontWeight.SemiBold,
                color = MaterialTheme.colorScheme.onSurface,
                maxLines = 1,
                overflow = TextOverflow.Ellipsis
            )
        }
    }
}

@OptIn(ExperimentalLayoutApi::class)
@Composable
private fun ShastraGroupBanner(
    category: ShastraGroupCategory,
    sectionCount: Int,
    sections: List<ApiSection>,
    modifier: Modifier = Modifier
) {
    Surface(
        modifier = modifier.padding(top = 6.dp),
        color = MaterialTheme.colorScheme.primaryContainer.copy(alpha = 0.35f),
        shape = RoundedCornerShape(16.dp)
    ) {
        Column(
            modifier = Modifier
                .fillMaxWidth()
                .padding(horizontal = 14.dp, vertical = 12.dp),
            verticalArrangement = Arrangement.spacedBy(8.dp)
        ) {
            Row(
                modifier = Modifier.fillMaxWidth(),
                verticalAlignment = Alignment.CenterVertically,
                horizontalArrangement = Arrangement.SpaceBetween
            ) {
                Row(
                    verticalAlignment = Alignment.CenterVertically,
                    modifier = Modifier.weight(1f)
                ) {
                    Box(
                        modifier = Modifier
                            .size(38.dp)
                            .clip(CircleShape)
                            .background(MaterialTheme.colorScheme.primaryContainer),
                        contentAlignment = Alignment.Center
                    ) {
                        Icon(
                            imageVector = category.icon,
                            contentDescription = null,
                            tint = MaterialTheme.colorScheme.onPrimaryContainer,
                            modifier = Modifier.size(20.dp)
                        )
                    }
                    Spacer(modifier = Modifier.width(12.dp))
                    Column {
                        Text(
                            text = category.title,
                            style = MaterialTheme.typography.titleMedium,
                            fontWeight = FontWeight.Bold,
                            color = MaterialTheme.colorScheme.primary
                        )
                        Text(
                            text = category.subtitle,
                            style = MaterialTheme.typography.bodySmall,
                            color = MaterialTheme.colorScheme.onSurfaceVariant
                        )
                    }
                }

                Surface(
                    color = MaterialTheme.colorScheme.primary,
                    shape = RoundedCornerShape(50)
                ) {
                    Text(
                        text = "$sectionCount ${if (sectionCount == 1) "section" else "sections"}",
                        style = MaterialTheme.typography.labelSmall,
                        color = MaterialTheme.colorScheme.onPrimary,
                        modifier = Modifier.padding(horizontal = 10.dp, vertical = 4.dp)
                    )
                }
            }

            // Section Sub-Index Pills inside each Chapter Group
            if (sections.size > 1) {
                FlowRow(
                    horizontalArrangement = Arrangement.spacedBy(6.dp),
                    verticalArrangement = Arrangement.spacedBy(6.dp)
                ) {
                    sections.take(10).forEach { sec ->
                        Surface(
                            color = MaterialTheme.colorScheme.surface.copy(alpha = 0.8f),
                            shape = RoundedCornerShape(50)
                        ) {
                            Text(
                                text = sec.title,
                                style = MaterialTheme.typography.labelSmall,
                                color = MaterialTheme.colorScheme.onSurfaceVariant,
                                modifier = Modifier.padding(horizontal = 10.dp, vertical = 3.dp)
                            )
                        }
                    }
                }
            }
        }
    }
}

@OptIn(ExperimentalLayoutApi::class)
@Composable
private fun ArrangedSectionCard(
    section: ApiSection,
    arrangementMode: ShastraArrangementMode,
    isExpanded: Boolean,
    onToggleExpand: () -> Unit,
    modifier: Modifier = Modifier
) {
    val itemCountLabel = when (section) {
        is ApiSection.KeyValueSection -> "${section.entries.size} attributes"
        is ApiSection.TableSection -> "${section.rows.size} records • ${section.headers.size} fields"
    }

    Card(
        modifier = modifier.border(
            1.dp,
            MaterialTheme.colorScheme.outline.copy(alpha = 0.35f),
            RoundedCornerShape(16.dp)
        ),
        shape = RoundedCornerShape(16.dp),
        colors = CardDefaults.cardColors(
            containerColor = MaterialTheme.colorScheme.surfaceVariant
        )
    ) {
        Column(modifier = Modifier.fillMaxWidth()) {
            Row(
                modifier = Modifier
                    .fillMaxWidth()
                    .clickable(onClick = onToggleExpand)
                    .padding(horizontal = 16.dp, vertical = 14.dp),
                horizontalArrangement = Arrangement.SpaceBetween,
                verticalAlignment = Alignment.CenterVertically
            ) {
                Column(modifier = Modifier.weight(1f)) {
                    Text(
                        text = section.title,
                        style = MaterialTheme.typography.titleMedium,
                        color = MaterialTheme.colorScheme.primary
                    )
                    Text(
                        text = itemCountLabel,
                        style = MaterialTheme.typography.labelSmall,
                        color = MaterialTheme.colorScheme.onSurfaceVariant
                    )
                }

                Icon(
                    imageVector = if (isExpanded) Icons.Default.ExpandLess else Icons.Default.ExpandMore,
                    contentDescription = if (isExpanded) "Collapse section" else "Expand section",
                    tint = MaterialTheme.colorScheme.primary
                )
            }

            AnimatedVisibility(visible = isExpanded) {
                Column(
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(start = 16.dp, end = 16.dp, bottom = 16.dp),
                    verticalArrangement = Arrangement.spacedBy(10.dp)
                ) {
                    HorizontalDivider(color = MaterialTheme.colorScheme.outline.copy(alpha = 0.25f))

                    when (section) {
                        is ApiSection.KeyValueSection -> {
                            when (arrangementMode) {
                                ShastraArrangementMode.BENTO_TILES,
                                ShastraArrangementMode.CHAPTER_BOOK -> {
                                    // Multi-column Bento Tile Grid
                                    FlowRow(
                                        modifier = Modifier.fillMaxWidth(),
                                        maxItemsInEachRow = 2,
                                        horizontalArrangement = Arrangement.spacedBy(8.dp),
                                        verticalArrangement = Arrangement.spacedBy(8.dp)
                                    ) {
                                        section.entries.forEach { (key, value) ->
                                            Surface(
                                                modifier = Modifier.weight(1f),
                                                color = MaterialTheme.colorScheme.background.copy(alpha = 0.7f),
                                                shape = RoundedCornerShape(12.dp)
                                            ) {
                                                Column(
                                                    modifier = Modifier.padding(12.dp),
                                                    verticalArrangement = Arrangement.spacedBy(4.dp)
                                                ) {
                                                    Text(
                                                        text = humanizeLabel(key),
                                                        style = MaterialTheme.typography.labelSmall,
                                                        color = MaterialTheme.colorScheme.secondary
                                                    )
                                                    Text(
                                                        text = humanizeCellText(value),
                                                        style = MaterialTheme.typography.bodyMedium,
                                                        fontWeight = FontWeight.SemiBold,
                                                        color = MaterialTheme.colorScheme.onSurface
                                                    )
                                                }
                                            }
                                        }
                                    }
                                }

                                ShastraArrangementMode.GROUPED_ACCORDION,
                                ShastraArrangementMode.COMPACT_MATRIX -> {
                                    section.entries.forEachIndexed { idx, (key, value) ->
                                        val rowBg = if (idx % 2 == 0) {
                                            MaterialTheme.colorScheme.background.copy(alpha = 0.55f)
                                        } else {
                                            MaterialTheme.colorScheme.surface.copy(alpha = 0.35f)
                                        }
                                        Row(
                                            modifier = Modifier
                                                .fillMaxWidth()
                                                .clip(RoundedCornerShape(8.dp))
                                                .background(rowBg)
                                                .padding(horizontal = 12.dp, vertical = 8.dp),
                                            horizontalArrangement = Arrangement.SpaceBetween,
                                            verticalAlignment = Alignment.Top
                                        ) {
                                            Text(
                                                text = humanizeLabel(key),
                                                style = MaterialTheme.typography.bodyMedium,
                                                fontWeight = FontWeight.Medium,
                                                color = MaterialTheme.colorScheme.onSurfaceVariant,
                                                modifier = Modifier.weight(0.42f)
                                            )
                                            Spacer(modifier = Modifier.width(12.dp))
                                            Text(
                                                text = humanizeCellText(value),
                                                style = MaterialTheme.typography.bodyMedium,
                                                fontWeight = FontWeight.SemiBold,
                                                color = MaterialTheme.colorScheme.onSurface,
                                                modifier = Modifier.weight(0.58f)
                                            )
                                        }
                                    }
                                }
                            }
                        }

                        is ApiSection.TableSection -> {
                            var showAllRows by rememberSaveable(section.title) { mutableStateOf(false) }
                            val maxInitialRows = 15
                            val displayedRows = if (showAllRows || section.rows.size <= maxInitialRows) {
                                section.rows
                            } else {
                                section.rows.take(maxInitialRows)
                            }

                            when (arrangementMode) {
                                ShastraArrangementMode.BENTO_TILES,
                                ShastraArrangementMode.CHAPTER_BOOK -> {
                                    // Render each table row as a structured Mini-Card with key-value badges (no horizontal scroll!)
                                    Column(verticalArrangement = Arrangement.spacedBy(8.dp)) {
                                        displayedRows.forEachIndexed { rIdx, row ->
                                            val primaryTitle = row.firstOrNull()?.let { humanizeCellText(it) }
                                                ?: "Record ${rIdx + 1}"
                                            val primaryHeader = section.headers.firstOrNull()?.let { humanizeLabel(it) }
                                                ?: "Item"

                                            Surface(
                                                color = MaterialTheme.colorScheme.background.copy(alpha = 0.65f),
                                                shape = RoundedCornerShape(12.dp),
                                                modifier = Modifier
                                                    .fillMaxWidth()
                                                    .border(
                                                        1.dp,
                                                        MaterialTheme.colorScheme.outline.copy(alpha = 0.2f),
                                                        RoundedCornerShape(12.dp)
                                                    )
                                            ) {
                                                Column(
                                                    modifier = Modifier.padding(12.dp),
                                                    verticalArrangement = Arrangement.spacedBy(8.dp)
                                                ) {
                                                    Row(
                                                        modifier = Modifier.fillMaxWidth(),
                                                        horizontalArrangement = Arrangement.SpaceBetween,
                                                        verticalAlignment = Alignment.CenterVertically
                                                    ) {
                                                        Text(
                                                            text = primaryTitle,
                                                            style = MaterialTheme.typography.titleSmall,
                                                            fontWeight = FontWeight.Bold,
                                                            color = MaterialTheme.colorScheme.primary
                                                        )
                                                        Surface(
                                                            color = MaterialTheme.colorScheme.primaryContainer.copy(alpha = 0.6f),
                                                            shape = RoundedCornerShape(50)
                                                        ) {
                                                            Text(
                                                                text = "$primaryHeader #${rIdx + 1}",
                                                                style = MaterialTheme.typography.labelSmall,
                                                                color = MaterialTheme.colorScheme.onPrimaryContainer,
                                                                modifier = Modifier.padding(horizontal = 8.dp, vertical = 2.dp)
                                                            )
                                                        }
                                                    }

                                                    if (row.size > 1) {
                                                        FlowRow(
                                                            modifier = Modifier.fillMaxWidth(),
                                                            maxItemsInEachRow = 2,
                                                            horizontalArrangement = Arrangement.spacedBy(8.dp),
                                                            verticalArrangement = Arrangement.spacedBy(6.dp)
                                                        ) {
                                                            for (cIdx in 1 until row.size) {
                                                                val colHeader = section.headers.getOrNull(cIdx)
                                                                    ?.let { humanizeLabel(it) }
                                                                    ?: "Field $cIdx"
                                                                val cellVal = humanizeCellText(row[cIdx])
                                                                if (cellVal != "—") {
                                                                    Surface(
                                                                        modifier = Modifier.weight(1f),
                                                                        color = MaterialTheme.colorScheme.surfaceVariant.copy(alpha = 0.6f),
                                                                        shape = RoundedCornerShape(8.dp)
                                                                    ) {
                                                                        Column(
                                                                            modifier = Modifier.padding(
                                                                                horizontal = 10.dp,
                                                                                vertical = 6.dp
                                                                            )
                                                                        ) {
                                                                            Text(
                                                                                text = colHeader,
                                                                                style = MaterialTheme.typography.labelSmall,
                                                                                color = MaterialTheme.colorScheme.onSurfaceVariant
                                                                            )
                                                                            Text(
                                                                                text = cellVal,
                                                                                style = MaterialTheme.typography.bodySmall,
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
                                        }
                                    }
                                }

                                ShastraArrangementMode.GROUPED_ACCORDION,
                                ShastraArrangementMode.COMPACT_MATRIX -> {
                                    Column(
                                        modifier = Modifier
                                            .fillMaxWidth()
                                            .horizontalScroll(rememberScrollState())
                                    ) {
                                        Row(
                                            modifier = Modifier
                                                .background(
                                                    MaterialTheme.colorScheme.primaryContainer.copy(alpha = 0.55f),
                                                    RoundedCornerShape(8.dp)
                                                )
                                                .padding(vertical = 8.dp, horizontal = 12.dp),
                                            horizontalArrangement = Arrangement.spacedBy(16.dp)
                                        ) {
                                            section.headers.forEach { header ->
                                                Text(
                                                    text = humanizeLabel(header),
                                                    style = MaterialTheme.typography.labelLarge,
                                                    fontWeight = FontWeight.Bold,
                                                    color = MaterialTheme.colorScheme.primary,
                                                    modifier = Modifier.widthIn(min = 100.dp)
                                                )
                                            }
                                        }
                                        Spacer(modifier = Modifier.height(4.dp))
                                        displayedRows.forEachIndexed { rIdx, row ->
                                            val rowBg = if (rIdx % 2 == 0) {
                                                MaterialTheme.colorScheme.background.copy(alpha = 0.5f)
                                            } else {
                                                MaterialTheme.colorScheme.surface.copy(alpha = 0.25f)
                                            }
                                            Row(
                                                modifier = Modifier
                                                    .clip(RoundedCornerShape(6.dp))
                                                    .background(rowBg)
                                                    .padding(vertical = 8.dp, horizontal = 12.dp),
                                                horizontalArrangement = Arrangement.spacedBy(16.dp),
                                                verticalAlignment = Alignment.CenterVertically
                                            ) {
                                                row.forEachIndexed { cIdx, cell ->
                                                    val readableCell = humanizeCellText(cell)
                                                    Text(
                                                        text = readableCell,
                                                        fontFamily = if (cIdx == 0) null else JetBrainsMonoFontFamily,
                                                        fontWeight = if (cIdx == 0) FontWeight.SemiBold else FontWeight.Normal,
                                                        style = MaterialTheme.typography.bodySmall,
                                                        color = if (cIdx == 0) MaterialTheme.colorScheme.primary else MaterialTheme.colorScheme.onSurface,
                                                        modifier = Modifier.widthIn(min = 100.dp)
                                                    )
                                                }
                                            }
                                        }
                                    }
                                }
                            }

                            if (section.rows.size > maxInitialRows) {
                                OutlinedButton(
                                    onClick = { showAllRows = !showAllRows },
                                    modifier = Modifier.fillMaxWidth()
                                ) {
                                    Text(
                                        if (showAllRows) {
                                            "Show First $maxInitialRows Records"
                                        } else {
                                            "Show All ${section.rows.size} Records (+${section.rows.size - maxInitialRows} more)"
                                        }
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
