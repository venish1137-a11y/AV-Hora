package com.example.ui.screens

import androidx.activity.compose.BackHandler
import androidx.compose.animation.AnimatedContent
import androidx.compose.animation.fadeIn
import androidx.compose.animation.fadeOut
import androidx.compose.animation.slideInHorizontally
import androidx.compose.animation.slideOutHorizontally
import androidx.compose.animation.togetherWith
import androidx.compose.foundation.border
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.heightIn
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.widthIn
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.LazyRow
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.MenuBook
import androidx.compose.material.icons.filled.AutoAwesome
import androidx.compose.material.icons.filled.Favorite
import androidx.compose.material.icons.filled.Public
import androidx.compose.material.icons.filled.Schedule
import androidx.compose.material.icons.filled.Star
import androidx.compose.material.icons.filled.Translate
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.FilterChip
import androidx.compose.material3.FilterChipDefaults
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedButton
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableIntStateOf
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.saveable.rememberSaveable
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.luminance
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import com.example.R
import com.example.data.local.BphsShlokaEntity
import com.example.data.local.BrihatSamhitaShlokaEntity
import com.example.data.local.CanonicalShastraVerseEntity
import com.example.data.local.HoraSaraShlokaEntity
import com.example.data.local.JatakaParijataShlokaEntity
import com.example.data.local.JatakaTattvaShlokaEntity
import com.example.data.local.PhaladeepikaShlokaEntity
import com.example.data.local.SaravaliShlokaEntity
import com.example.data.local.SarvarthaChintamaniShlokaEntity
import com.example.data.local.SavedHoroscopeEntity
import com.example.data.local.UttaraKalamritaShlokaEntity
import com.example.data.model.BphsCanonicalCorpus
import com.example.data.model.BrihatSamhitaCanonicalCorpus
import com.example.data.model.DecaGranthasCanonicalCorpus
import com.example.data.model.DeepGlobalShastraEngine
import com.example.data.model.DeterministicLayerOneSynthesizer
import com.example.data.model.GlobalAstrologySuiteEngine
import com.example.data.model.HoraSaraCanonicalCorpus
import com.example.data.model.JatakaParijataCanonicalCorpus
import com.example.data.model.JatakaTattvaCanonicalCorpus
import com.example.data.model.LocalTerminologyMode
import com.example.data.model.PhaladeepikaCanonicalCorpus
import com.example.data.model.PredictiveHorizonPart
import com.example.data.model.SaravaliCanonicalCorpus
import com.example.data.model.SarvarthaChintamaniCanonicalCorpus
import com.example.data.model.ShastraRuleAndPredictionEngine
import com.example.data.model.SpecialistPhaseOneEngine
import com.example.data.model.SpecialistPhaseThreeEngine
import com.example.data.model.SpecialistPhaseTwoEngine
import com.example.data.model.TemporalEra
import com.example.data.model.TemporalPredictiveAstrologyEngine
import com.example.data.model.UttaraKalamritaCanonicalCorpus
import com.example.data.model.VedicShastraEngine
import com.example.data.repository.CloudHoroscopeRecord
import com.example.ui.components.CoordinatedLiveCommandRibbon
import com.example.ui.components.CosmicObservatoryHeroCard
import com.example.ui.components.LifeChapterDirectoryCard
import com.example.ui.components.LifeInsightsDetailTopBar
import com.example.ui.components.LifeStudioDirectoryCard
import com.example.ui.components.themeAdaptiveAccent
import com.example.ui.designsystem.AvHoraResponsiveGrid
import com.example.ui.designsystem.AvHoraTheme
import com.example.ui.designsystem.LocalAvHoraViewportClass
import com.example.ui.viewmodel.HoroscopeUiState
import com.example.ui.viewmodel.PartnerSynastryUiState
import com.example.util.CompleteAstrologyGuidePdfExporter
import com.example.util.CompleteAstrologyPdfContent
import com.example.util.LifeInsightsReadableFormatter

/**
 * Flagship 2-Page Master-Detail Life Insights Hub (**Life • Time • 35 Shastras**):
 * - **Page 1 (HOME)**: Clean, theme-polished Title Directory with synchronized Live Command Ribbon,
 *   6 Studio Title Cards, and 10 Life Chapter Title Cards.
 * - **Page 2 (Dedicated Detail Screen)**: Tapping any Studio or Chapter opens its spacious,
 *   full-information Second Page with Back navigation and ZERO information removed.
 */
@Composable
fun LifeInsightsScreen(
    nativeName: String,
    uiState: HoroscopeUiState,
    savedHoroscopes: List<SavedHoroscopeEntity>,
    cloudCharts: List<CloudHoroscopeRecord>,
    partnerSynastryState: PartnerSynastryUiState,
    onCalculatePartnerApi: (name: String, date: String, time: String, place: String) -> Unit,
    onOpenAiLanguageTab: () -> Unit,
    onOpenChakraLab: () -> Unit,
    onOpenVargaAtlas: () -> Unit,
    onSaveSnapshot: () -> Unit,
    requestedSectionKey: String? = null,
    onConsumeRequestedSection: () -> Unit = {},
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
    val context = LocalContext.current
    val terminologyMode = LocalTerminologyMode.current
    var activePageKey by rememberSaveable { mutableStateOf("HOME") }
    var chapterDomainFilter by rememberSaveable { mutableStateOf("ALL") }
    var preselectedGranthaModule by rememberSaveable { mutableIntStateOf(0) }

    BackHandler(enabled = activePageKey != "HOME") {
        activePageKey = "HOME"
    }

    LaunchedEffect(requestedSectionKey) {
        if (!requestedSectionKey.isNullOrBlank()) {
            activePageKey = when (requestedSectionKey.uppercase()) {
                "TIMELINE", "TIME_STUDIO" -> "TIME_STUDIO"
                "SOURCES_PDF", "SHASTRA_LIBRARY" -> "SHASTRA_LIBRARY"
                "HARMONY_OVERVIEW" -> "HARMONY_OVERVIEW"
                "PLANETS_HOUSES" -> "PLANETS_HOUSES"
                "YOGAS_RULES" -> "YOGAS_RULES"
                "SPECIALIST_MATCH" -> "SPECIALIST_MATCH"
                "CHAPTERS", "HOME" -> "HOME"
                else -> if (requestedSectionKey.uppercase().startsWith("CHAPTER_")) {
                    requestedSectionKey.uppercase()
                } else {
                    "HOME"
                }
            }
            onConsumeRequestedSection()
        }
    }

    when (uiState) {
        is HoroscopeUiState.AwaitingBirthInput -> {
            Box(
                modifier = modifier
                    .fillMaxSize()
                    .padding(24.dp),
                contentAlignment = Alignment.Center
            ) {
                Text(
                    text = "Enter your birth details in the Kundali calculator first to unlock your complete Life Insights & Predictions Hub.",
                    style = MaterialTheme.typography.titleMedium,
                    color = MaterialTheme.colorScheme.primary
                )
            }
            return
        }
        is HoroscopeUiState.Loading -> {
            Box(modifier = modifier.fillMaxSize(), contentAlignment = Alignment.Center) {
                Text(
                    text = "Preparing your complete Life Insights & 35-Shastra Hub…",
                    style = MaterialTheme.typography.titleMedium,
                    color = MaterialTheme.colorScheme.primary
                )
            }
            return
        }
        is HoroscopeUiState.Error -> {
            Box(
                modifier = modifier
                    .fillMaxSize()
                    .padding(24.dp),
                contentAlignment = Alignment.Center
            ) {
                Text(
                    text = uiState.message,
                    style = MaterialTheme.typography.bodyLarge,
                    color = MaterialTheme.colorScheme.error
                )
            }
            return
        }
        is HoroscopeUiState.Success -> {
            val parsed = uiState.data
            val displayName = nativeName.ifBlank { parsed.request.place }
            var lastChartKey by rememberSaveable { mutableStateOf("") }
            val currentChartKey = "${parsed.request.date}_${parsed.request.time}_${parsed.request.place}"
            LaunchedEffect(currentChartKey) {
                if (lastChartKey.isNotEmpty() && lastChartKey != currentChartKey) {
                    activePageKey = "HOME"
                    preselectedGranthaModule = 0
                }
                lastChartKey = currentChartKey
            }

            // Compute every deterministic engine once per chart
            val shastra = remember(parsed) { VedicShastraEngine.analyzeHoroscope(parsed) }
            val lpRule = remember(parsed) { ShastraRuleAndPredictionEngine.computeLaghuParashariRules(parsed.lagnaRasi) }
            val layerOne = remember(parsed, displayName, terminologyMode) {
                DeterministicLayerOneSynthesizer.buildLayerOneSynthesis(parsed, displayName, terminologyMode)
            }
            val kpCusps = remember(parsed) { GlobalAstrologySuiteEngine.computeKpCuspalMatrix(parsed) }
            val dailyHorizon = remember(parsed, terminologyMode) {
                TemporalPredictiveAstrologyEngine.computeHorizonPrediction(
                    parsed = parsed,
                    horizon = PredictiveHorizonPart.DAILY,
                    era = TemporalEra.CURRENT,
                    stepOffset = 0,
                    mode = terminologyMode
                )
            }
            val jaiminiChara = remember(parsed) { DeepGlobalShastraEngine.computeJaiminiCharaDashaAndArgala(parsed) }
            val btr = remember(parsed) { SpecialistPhaseOneEngine.computeBtrAnalysis(parsed, 0) }
            val sudarshana = remember(parsed) { SpecialistPhaseOneEngine.computeSudarshanaAndDrishti(parsed) }
            val sbcKakshya = remember(parsed) { SpecialistPhaseTwoEngine.computeSarvatobhadraAndKakshya(parsed) }
            val condKalachakra = remember(parsed) { SpecialistPhaseTwoEngine.computeConditionalAndKalachakraDashas(parsed) }
            val westernTajika = remember(parsed) { SpecialistPhaseTwoEngine.computeGlobalWesternHellenisticTajika(parsed) }
            val bnn = remember(parsed) { SpecialistPhaseThreeEngine.computeBhriguNandiNadi(parsed) }
            val pakshiKota = remember(parsed) { SpecialistPhaseThreeEngine.computePanchapakshiAndKotaChakra(parsed) }
            val midpointsStars = remember(parsed) { SpecialistPhaseThreeEngine.computeHarmonicMidpointsAndFixedStars(parsed) }
            val matchedGroups = remember(parsed) { CompleteAstrologyPdfContent.collectChartMatchedShastraGroups(parsed) }
            val totalMatchedVerses = remember(matchedGroups) { matchedGroups.sumOf { it.verses.size } }
            val allRules = remember(parsed, shastra, lpRule) {
                CompleteAstrologyPdfContent.buildMasterInterpretationRules(parsed, shastra, lpRule)
            }
            val masterBibliography = remember { CompleteAstrologyPdfContent.buildMasterBibliography() }

            val activeMaha = parsed.dashas.firstOrNull { it.isCurrent } ?: parsed.dashas.firstOrNull()
            val antardashas = remember(activeMaha) {
                activeMaha?.let { VedicShastraEngine.computeAntardashas(it) }.orEmpty()
            }
            val activeBhukti = antardashas.firstOrNull { it.isCurrent } ?: antardashas.firstOrNull()
            val readableChapters = remember(
                parsed, shastra, lpRule, layerOne, kpCusps, jaiminiChara,
                btr, sudarshana, condKalachakra, westernTajika, bnn, pakshiKota, midpointsStars, matchedGroups
            ) {
                LifeInsightsReadableFormatter.buildReadableLifeChapters(
                    parsed = parsed,
                    shastra = shastra,
                    lpRule = lpRule,
                    layerOne = layerOne,
                    kpCusps = kpCusps,
                    jaiminiChara = jaiminiChara,
                    btr = btr,
                    sudarshana = sudarshana,
                    condKalachakra = condKalachakra,
                    westernTajika = westernTajika,
                    bnn = bnn,
                    pakshiKota = pakshiKota,
                    midpointsStars = midpointsStars,
                    matchedGroups = matchedGroups
                )
            }
            val liveTripleSync = remember(parsed, shastra, westernTajika, matchedGroups, readableChapters, dailyHorizon.overallHarmonyScore) {
                LifeInsightsReadableFormatter.buildLiveTripleCoordination(
                    parsed = parsed,
                    shastra = shastra,
                    westernTajika = westernTajika,
                    matchedGroups = matchedGroups,
                    chapters = readableChapters,
                    harmonyScore = dailyHorizon.overallHarmonyScore
                )
            }

            AnimatedContent(
                targetState = activePageKey,
                transitionSpec = {
                    if (targetState != "HOME") {
                        (slideInHorizontally { it / 4 } + fadeIn()) togetherWith (slideOutHorizontally { -it / 5 } + fadeOut())
                    } else {
                        (slideInHorizontally { -it / 4 } + fadeIn()) togetherWith (slideOutHorizontally { it / 5 } + fadeOut())
                    }
                },
                label = "life_insights_two_page_transition",
                modifier = modifier.fillMaxSize()
            ) { pageKey ->
                when {
                    pageKey == "HOME" -> {
                        val isDark = MaterialTheme.colorScheme.surface.luminance() < 0.5f
                        val goldAccent = themeAdaptiveAccent(0xFFD4AF37L)
                        val viewport = LocalAvHoraViewportClass.current
                        val maxContentW = viewport.maxContentWidth
                        val visibleChapters = when (chapterDomainFilter) {
                            "ACTIVE_NOW" -> readableChapters.filter { it.timingWindow.isCurrentlyActive }
                            "SELF_MIND" -> readableChapters.filter { it.domainKey in setOf("SELF", "MIND", "SOUL") }
                            "CAREER_WEALTH" -> readableChapters.filter { it.domainKey in setOf("CAREER", "WEALTH") }
                            "LOVE_YOGAS" -> readableChapters.filter { it.domainKey in setOf("LOVE", "YOGAS") }
                            "HEALTH_TIME" -> readableChapters.filter { it.domainKey in setOf("HEALTH", "TIMING", "REMEDIES") }
                            else -> readableChapters
                        }

                        data class StudioCardEntry(
                            val key: String,
                            val title: String,
                            val subtitle: String,
                            val badgeText: String,
                            val icon: androidx.compose.ui.graphics.vector.ImageVector,
                            val accentHex: Long,
                            val tag: String,
                            val onClick: () -> Unit
                        )

                        val studioCards = listOf(
                            StudioCardEntry(
                                key = "time",
                                title = "Time & Dashas Studio",
                                subtitle = "4 Predictive Horizons, live Gochara transits, Vimshottari, Varshaphal, Kalachakra & Muhurta Finder.",
                                badgeText = "LIVE CLOCK • ${activeMaha?.lord ?: "—"}/${activeBhukti?.bhuktiLord ?: "—"}",
                                icon = Icons.Default.Schedule,
                                accentHex = 0xFF38BDF8L,
                                tag = "life_studio_card_time",
                                onClick = { activePageKey = "TIME_STUDIO" }
                            ),
                            StudioCardEntry(
                                key = "shastras",
                                title = "35 Classical Shastras & Bookmarks",
                                subtitle = "Complete PDF exporter, Bookmarked Vault & interactive Sanskrit/Hindi/English library (#30–#64).",
                                badgeText = "✦ $totalMatchedVerses MATCHED VERSES",
                                icon = Icons.AutoMirrored.Filled.MenuBook,
                                accentHex = 0xFFEC4899L,
                                tag = "life_studio_card_shastras",
                                onClick = {
                                    preselectedGranthaModule = 0
                                    activePageKey = "SHASTRA_LIBRARY"
                                }
                            ),
                            StudioCardEntry(
                                key = "harmony",
                                title = "Cosmic Harmony, Domains & Remedies",
                                subtitle = "4-Pillar Purushartha gauge, Life Domain Rings & personalized Vedic remedies for your chart.",
                                badgeText = "HARMONY ${dailyHorizon.overallHarmonyScore}%",
                                icon = Icons.Default.AutoAwesome,
                                accentHex = 0xFFD4AF37L,
                                tag = "life_studio_card_harmony",
                                onClick = { activePageKey = "HARMONY_OVERVIEW" }
                            ),
                            StudioCardEntry(
                                key = "planets",
                                title = "Planets & 12-House Strength Atlas",
                                subtitle = "Interactive 12-House Ashtakavarga graph, 9-Planet Arena, 16 Varga Charts & Chakra Lab.",
                                badgeText = "12 HOUSES • 9 PLANETS",
                                icon = Icons.Default.Public,
                                accentHex = 0xFF10B981L,
                                tag = "life_studio_card_planets",
                                onClick = { activePageKey = "PLANETS_HOUSES" }
                            ),
                            StudioCardEntry(
                                key = "yogas",
                                title = "Active Yogas & 12 Simple Rules",
                                subtitle = "Laghu Parashari board, every active Yoga/Dosha with Dasha dates & all 12 rules explained simply.",
                                badgeText = "${shastra.classicalYogas.size} YOGAS • 12 RULES",
                                icon = Icons.Default.Star,
                                accentHex = 0xFFF59E0BL,
                                tag = "life_studio_card_yogas",
                                onClick = { activePageKey = "YOGAS_RULES" }
                            ),
                            StudioCardEntry(
                                key = "specialist",
                                title = "Specialist Systems & 36-Guna Match",
                                subtitle = "KP 12 Cusps, Jaimini Karakas, Bhrigu Nandi Nadi, BTR D-60, Panchapakshi & Partner Synastry.",
                                badgeText = "KP • JAIMINI • 36-GUNA",
                                icon = Icons.Default.Favorite,
                                accentHex = 0xFFA78BFAL,
                                tag = "life_studio_card_specialist",
                                onClick = { activePageKey = "SPECIALIST_MATCH" }
                            )
                        )

                        LazyColumn(
                            modifier = Modifier
                                .fillMaxSize()
                                .testTag("life_insights_screen_list"),
                            contentPadding = PaddingValues(viewport.horizontalScreenPadding),
                            verticalArrangement = Arrangement.spacedBy(AvHoraTheme.spacing.md),
                            horizontalAlignment = Alignment.CenterHorizontally
                        ) {
                            // 1. Compact Editorial Hero Banner
                            item(key = "life_insights_hero") {
                                CosmicObservatoryHeroCard(
                                    drawableRes = R.drawable.img_life_insights_hero,
                                    badgeText = "LIFE • TIME • 35 SHASTRAS DIRECTORY",
                                    title = "$displayName's Life Insights",
                                    subtitle = "Clean overview on Page 1 — tap any Studio or Chapter title below to open its full dedicated reading page.",
                                    accentColor = goldAccent,
                                    metricPills = listOf(
                                        "Rising" to parsed.lagnaRasi.englishName,
                                        "Star" to parsed.panchanga.nakshatra,
                                        "Dasha" to "${activeMaha?.lord ?: "—"}/${activeBhukti?.bhuktiLord ?: "—"}",
                                        "Proof" to "$totalMatchedVerses Verses"
                                    ),
                                    actionLabel = "Export Complete PDF",
                                    onActionClick = {
                                        CompleteAstrologyGuidePdfExporter.exportAndShareCompleteGuidePdf(
                                            context = context,
                                            nativeName = displayName,
                                            parsed = parsed,
                                            aiSummary = null
                                        )
                                    },
                                    modifier = Modifier
                                        .fillMaxWidth()
                                        .widthIn(max = maxContentW)
                                )
                            }

                            // 2. Live 3-Way Synchronized Command Ribbon
                            item(key = "life_insights_triple_sync_ribbon") {
                                CoordinatedLiveCommandRibbon(
                                    snapshot = liveTripleSync,
                                    chapters = readableChapters,
                                    activeLensKey = "CHAPTERS",
                                    onSelectLens = { lensKey ->
                                        activePageKey = when (lensKey) {
                                            "TIMELINE" -> "TIME_STUDIO"
                                            "SOURCES_PDF" -> "SHASTRA_LIBRARY"
                                            else -> "HARMONY_OVERVIEW"
                                        }
                                    },
                                    onJumpToChapter = { chNum ->
                                        activePageKey = "CHAPTER_$chNum"
                                    },
                                    modifier = Modifier
                                        .fillMaxWidth()
                                        .widthIn(max = maxContentW)
                                )
                            }

                            // 3. Coordinated Studios Directory (1 col Mobile • 2 col Tablet • 3 col Desktop)
                            item(key = "studios_directory_header") {
                                SectionIntroHeader(
                                    title = "Explore Studios",
                                    subtitle = "Tap any title to open its dedicated full-screen workspace.",
                                    modifier = Modifier
                                        .fillMaxWidth()
                                        .widthIn(max = maxContentW)
                                )
                            }

                            item(key = "studios_responsive_grid") {
                                AvHoraResponsiveGrid(
                                    items = studioCards,
                                    mobileColumns = 1,
                                    tabletColumns = 2,
                                    desktopColumns = 3,
                                    modifier = Modifier
                                        .fillMaxWidth()
                                        .widthIn(max = maxContentW)
                                ) { card ->
                                    LifeStudioDirectoryCard(
                                        title = card.title,
                                        subtitle = card.subtitle,
                                        badgeText = card.badgeText,
                                        icon = card.icon,
                                        accentHex = card.accentHex,
                                        onClick = card.onClick,
                                        modifier = Modifier
                                            .fillMaxWidth()
                                            .testTag(card.tag)
                                    )
                                }
                            }

                            // 4. 10 Coordinated Life Chapters Title Directory
                            item(key = "chapters_directory_header") {
                                SectionIntroHeader(
                                    title = "Your 10 Coordinated Life Chapters",
                                    subtitle = "Tap any chapter title to read its full Planetary Position Results, Active Timing & Shastra Proof.",
                                    modifier = Modifier
                                        .fillMaxWidth()
                                        .widthIn(max = maxContentW)
                                )
                            }

                            item(key = "chapters_domain_filter_row") {
                                val domainFilters = listOf(
                                    "ALL" to "All 10",
                                    "ACTIVE_NOW" to "★ Active Now (${liveTripleSync.triggeredChapterNumbers.size})",
                                    "SELF_MIND" to "Self & Mind",
                                    "CAREER_WEALTH" to "Career & Wealth",
                                    "LOVE_YOGAS" to "Love & Yogas",
                                    "HEALTH_TIME" to "Health & Timing"
                                )
                                LazyRow(
                                    modifier = Modifier
                                        .fillMaxWidth()
                                        .widthIn(max = maxContentW),
                                    horizontalArrangement = Arrangement.spacedBy(8.dp)
                                ) {
                                    items(domainFilters) { (code, label) ->
                                        val selected = chapterDomainFilter == code
                                        FilterChip(
                                            selected = selected,
                                            onClick = { chapterDomainFilter = code },
                                            label = {
                                                Text(
                                                    text = label,
                                                    style = MaterialTheme.typography.labelSmall,
                                                    fontWeight = if (selected) FontWeight.Bold else FontWeight.Medium
                                                )
                                            },
                                            colors = FilterChipDefaults.filterChipColors(
                                                selectedContainerColor = MaterialTheme.colorScheme.primaryContainer,
                                                selectedLabelColor = MaterialTheme.colorScheme.onPrimaryContainer
                                            ),
                                            modifier = Modifier
                                                .heightIn(min = 40.dp)
                                                .testTag("chapter_filter_${code.lowercase()}")
                                        )
                                    }
                                }
                            }

                            item(key = "chapters_responsive_grid") {
                                AvHoraResponsiveGrid(
                                    items = visibleChapters,
                                    mobileColumns = 1,
                                    tabletColumns = 2,
                                    desktopColumns = 2,
                                    modifier = Modifier
                                        .fillMaxWidth()
                                        .widthIn(max = maxContentW)
                                ) { chapter ->
                                    LifeChapterDirectoryCard(
                                        chapter = chapter,
                                        onClick = { activePageKey = "CHAPTER_${chapter.chapterNumber}" },
                                        modifier = Modifier.fillMaxWidth()
                                    )
                                }
                            }

                            // 5. Subtle Footer Bridge to Optional AI Language Tab
                            item(key = "life_insights_language_bridge") {
                                Card(
                                    modifier = Modifier
                                        .fillMaxWidth()
                                        .widthIn(max = maxContentW)
                                        .border(1.dp, MaterialTheme.colorScheme.outlineVariant, RoundedCornerShape(18.dp)),
                                    shape = RoundedCornerShape(18.dp),
                                    colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surface),
                                    elevation = CardDefaults.cardElevation(defaultElevation = if (isDark) 0.dp else 1.dp)
                                ) {
                                    Row(
                                        modifier = Modifier
                                            .fillMaxWidth()
                                            .padding(14.dp),
                                        verticalAlignment = Alignment.CenterVertically,
                                        horizontalArrangement = Arrangement.spacedBy(12.dp)
                                    ) {
                                        Icon(
                                            imageVector = Icons.Default.Translate,
                                            contentDescription = "Translate language",
                                            tint = MaterialTheme.colorScheme.primary,
                                            modifier = Modifier.size(26.dp)
                                        )
                                        Column(modifier = Modifier.weight(1f)) {
                                            Text(
                                                text = "Want simpler words or another language?",
                                                style = MaterialTheme.typography.titleSmall,
                                                fontWeight = FontWeight.Bold,
                                                color = MaterialTheme.colorScheme.onSurface
                                            )
                                            Text(
                                                text = "Open the optional AI Language tab to translate any term or prediction into Hindi, Hinglish, Gujarati, Marathi, Tamil, Telugu, Bengali, or Spanish.",
                                                style = MaterialTheme.typography.bodySmall,
                                                color = MaterialTheme.colorScheme.onSurfaceVariant
                                            )
                                        }
                                        OutlinedButton(
                                            onClick = onOpenAiLanguageTab,
                                            modifier = Modifier
                                                .heightIn(min = 48.dp)
                                                .testTag("open_ai_language_from_insights")
                                        ) {
                                            Text("Translate")
                                        }
                                    }
                                }
                            }
                        }
                    }

                    pageKey.startsWith("CHAPTER_") -> {
                        val chNum = pageKey.removePrefix("CHAPTER_").toIntOrNull() ?: 1
                        val targetChapter = readableChapters.firstOrNull { it.chapterNumber == chNum }
                            ?: readableChapters.first()
                        LifeInsightsChapterDetailPage(
                            chapter = targetChapter,
                            totalChapters = readableChapters.size,
                            onBack = { activePageKey = "HOME" },
                            onOpenChapter = { nextNum -> activePageKey = "CHAPTER_$nextNum" },
                            onOpenTimeStudio = { activePageKey = "TIME_STUDIO" },
                            onOpenShastraLibrary = { moduleNum ->
                                preselectedGranthaModule = moduleNum
                                activePageKey = "SHASTRA_LIBRARY"
                            }
                        )
                    }

                    else -> {
                        LifeInsightsStudioDetailPage(
                            studioKey = pageKey,
                            displayName = displayName,
                            parsed = parsed,
                            shastra = shastra,
                            lpRule = lpRule,
                            kpCusps = kpCusps,
                            jaiminiChara = jaiminiChara,
                            btr = btr,
                            sudarshana = sudarshana,
                            sbcKakshya = sbcKakshya,
                            condKalachakra = condKalachakra,
                            westernTajika = westernTajika,
                            bnn = bnn,
                            pakshiKota = pakshiKota,
                            midpointsStars = midpointsStars,
                            dailyHarmonyScore = dailyHorizon.overallHarmonyScore,
                            allRules = allRules,
                            masterBibliography = masterBibliography,
                            liveTripleSync = liveTripleSync,
                            savedHoroscopes = savedHoroscopes,
                            cloudCharts = cloudCharts,
                            partnerSynastryState = partnerSynastryState,
                            onCalculatePartnerApi = onCalculatePartnerApi,
                            onOpenChakraLab = onOpenChakraLab,
                            onOpenVargaAtlas = onOpenVargaAtlas,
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
                            onToggleDecaShastraBookmark = onToggleDecaShastraBookmark,
                            preselectedGranthaModule = preselectedGranthaModule,
                            onBack = { activePageKey = "HOME" },
                            onOpenChapter = { chNum -> activePageKey = "CHAPTER_$chNum" },
                            onOpenShastraLibrary = { moduleNum ->
                                preselectedGranthaModule = moduleNum
                                activePageKey = "SHASTRA_LIBRARY"
                            }
                        )
                    }
                }
            }
        }
    }
}
