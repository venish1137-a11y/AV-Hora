package com.example.ui.screens

import androidx.compose.animation.AnimatedVisibility
import androidx.compose.foundation.border
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.heightIn
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.layout.widthIn
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.ArrowBack
import androidx.compose.material.icons.automirrored.filled.ArrowForward
import androidx.compose.material.icons.filled.BarChart
import androidx.compose.material.icons.filled.ExpandLess
import androidx.compose.material.icons.filled.ExpandMore
import androidx.compose.material.icons.filled.GridView
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.HorizontalDivider
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedButton
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.saveable.rememberSaveable
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.luminance
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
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
import com.example.data.model.BhriguNandiNadiReport
import com.example.data.model.BirthTimeRectificationReport
import com.example.data.model.ConditionalAndKalachakraReport
import com.example.data.model.GlobalWesternHellenisticTajikaReport
import com.example.data.model.HarmonicMidpointsAndFixedStarsReport
import com.example.data.model.JaiminiArgalaAndDrishtiReport
import com.example.data.model.KpCuspItem
import com.example.data.model.LaghuParashariLagnaRule
import com.example.data.model.PanchapakshiAndKotaReport
import com.example.data.model.ParsedHoroscope
import com.example.data.model.ProfessionalShastraProfile
import com.example.data.model.SarvatobhadraAndKakshyaReport
import com.example.data.model.SudarshanaAndDrishtiReport
import com.example.data.repository.CloudHoroscopeRecord
import com.example.ui.components.AshtakootaKundliMatchingCard
import com.example.ui.components.ChapterCoordinatedShastraProofBlock
import com.example.ui.components.ChapterCoordinatedTimingBlock
import com.example.ui.components.ConditionalAndKalachakraDashaCard
import com.example.ui.components.CoordinatedActiveTimeImpactCard
import com.example.ui.components.CosmicHarmonyAndPillarsDashboard
import com.example.ui.components.GlobalReportExportCard
import com.example.ui.components.HorizontalDashaTimelineCard
import com.example.ui.components.InteractiveNinePlanetArena
import com.example.ui.components.InteractiveTwelveHouseSavGraph
import com.example.ui.components.LaghuParashariVisualBoard
import com.example.ui.components.LifeInsightsDetailTopBar
import com.example.ui.components.LiveGocharaAndSadeSatiCard
import com.example.ui.components.PanchapakshiAndKotaChakraCard
import com.example.ui.components.PersonalizedMuhurtaFinderCard
import com.example.ui.components.TemporalPredictiveHorizonsCard
import com.example.ui.components.UnifiedInteractiveShastraLibraryCard
import com.example.ui.components.VarshaphalAndDailyMuhurtaCard
import com.example.ui.components.VedicPredictionsSectionCard
import com.example.ui.components.VedicRemediesSectionCard
import com.example.ui.components.themeAdaptiveAccent
import com.example.ui.viewmodel.PartnerSynastryUiState
import com.example.util.AstrologyRuleGuide
import com.example.util.CompleteAstrologyPdfContent
import com.example.util.LiveTripleCoordinationSnapshot
import com.example.util.MasterSourceEntry
import com.example.util.PlanetaryPositionResultItem
import com.example.util.ReadableLifeChapter

/**
 * Dedicated Second Page for any single Life Chapter (Chapters 1..10).
 * Displays 100% of that chapter's information clearly without cluttering Page 1.
 */
@Composable
internal fun LifeInsightsChapterDetailPage(
    chapter: ReadableLifeChapter,
    totalChapters: Int,
    onBack: () -> Unit,
    onOpenChapter: (Int) -> Unit,
    onOpenTimeStudio: () -> Unit,
    onOpenShastraLibrary: (Int) -> Unit,
    modifier: Modifier = Modifier
) {
    val accent = themeAdaptiveAccent(chapter.accentHex)
    val isDark = MaterialTheme.colorScheme.surface.luminance() < 0.5f
    val cleanTitle = chapter.title.substringAfter(". ").ifBlank { chapter.title }
    var showTechnicalProof by rememberSaveable("detail_tech_${chapter.chapterNumber}") { mutableStateOf(false) }

    LazyColumn(
        modifier = modifier
            .fillMaxSize()
            .testTag("life_chapter_detail_page_${chapter.chapterNumber}"),
        contentPadding = PaddingValues(16.dp),
        verticalArrangement = Arrangement.spacedBy(14.dp),
        horizontalAlignment = Alignment.CenterHorizontally
    ) {
        item(key = "chapter_detail_top_bar") {
            LifeInsightsDetailTopBar(
                title = cleanTitle,
                subtitle = if (chapter.timingWindow.isCurrentlyActive) {
                    "Chapter ${chapter.chapterNumber} of $totalChapters • ★ Active in Your Current Time Window"
                } else {
                    "Chapter ${chapter.chapterNumber} of $totalChapters • Coordinated Life Reading"
                },
                badgeText = "CHAPTER ${chapter.chapterNumber.toString().padStart(2, '0')} • ${chapter.badge}",
                accentHex = chapter.accentHex,
                onBack = onBack,
                modifier = Modifier
                    .fillMaxWidth()
                    .widthIn(max = 720.dp)
            )
        }

        // 1. At a Glance Plain-English Summary
        item(key = "chapter_detail_summary") {
            Card(
                modifier = Modifier
                    .fillMaxWidth()
                    .widthIn(max = 720.dp)
                    .border(1.dp, accent.copy(alpha = 0.42f), RoundedCornerShape(18.dp)),
                shape = RoundedCornerShape(18.dp),
                colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surface),
                elevation = CardDefaults.cardElevation(defaultElevation = if (isDark) 0.dp else 1.5.dp)
            ) {
                Column(
                    modifier = Modifier.padding(16.dp),
                    verticalArrangement = Arrangement.spacedBy(6.dp)
                ) {
                    Text(
                        text = "AT A GLANCE — WHAT THIS MEANS FOR YOU",
                        style = MaterialTheme.typography.labelSmall,
                        fontWeight = FontWeight.ExtraBold,
                        color = accent
                    )
                    Text(
                        text = chapter.quickSummary,
                        style = MaterialTheme.typography.bodyLarge,
                        lineHeight = 24.sp,
                        fontWeight = FontWeight.Medium,
                        color = MaterialTheme.colorScheme.onSurface
                    )
                }
            }
        }

        // 2. Planetary Position Results
        if (chapter.positionResults.isNotEmpty()) {
            item(key = "chapter_detail_positions_header") {
                SectionIntroHeader(
                    title = "Planetary Position Results (${chapter.positionResults.size})",
                    subtitle = "Plain-English explanation of what each key placement in this chapter actively creates in your life.",
                    modifier = Modifier
                        .fillMaxWidth()
                        .widthIn(max = 720.dp)
                )
            }
            items(chapter.positionResults, key = { "${chapter.chapterNumber}_${it.placementBadge}_${it.resultHeadline}" }) { pos ->
                PlanetaryPositionResultDetailCard(
                    item = pos,
                    modifier = Modifier
                        .fillMaxWidth()
                        .widthIn(max = 720.dp)
                )
            }
        }

        // 3. Coordinated Active Timing Window
        item(key = "chapter_detail_timing") {
            ChapterCoordinatedTimingBlock(
                timing = chapter.timingWindow,
                onOpenTimeLens = onOpenTimeStudio,
                modifier = Modifier
                    .fillMaxWidth()
                    .widthIn(max = 720.dp)
            )
        }

        // 4. Coordinated Chart-Matched Shastra Proof
        if (chapter.matchedShastraProofs.isNotEmpty()) {
            item(key = "chapter_detail_shastra_proof") {
                ChapterCoordinatedShastraProofBlock(
                    chapterNumber = chapter.chapterNumber,
                    proofs = chapter.matchedShastraProofs,
                    onOpenShastraLens = onOpenShastraLibrary,
                    modifier = Modifier
                        .fillMaxWidth()
                        .widthIn(max = 720.dp)
                )
            }
        }

        // 5. Key Life Takeaways
        if (chapter.keyTakeaways.isNotEmpty()) {
            item(key = "chapter_detail_takeaways") {
                Card(
                    modifier = Modifier
                        .fillMaxWidth()
                        .widthIn(max = 720.dp)
                        .border(0.9.dp, MaterialTheme.colorScheme.outlineVariant, RoundedCornerShape(18.dp)),
                    shape = RoundedCornerShape(18.dp),
                    colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surface),
                    elevation = CardDefaults.cardElevation(defaultElevation = if (isDark) 0.dp else 1.dp)
                ) {
                    Column(
                        modifier = Modifier.padding(16.dp),
                        verticalArrangement = Arrangement.spacedBy(8.dp)
                    ) {
                        Text(
                            text = "KEY TAKEAWAYS",
                            style = MaterialTheme.typography.labelSmall,
                            fontWeight = FontWeight.ExtraBold,
                            color = accent
                        )
                        chapter.keyTakeaways.forEach { point ->
                            Row(
                                modifier = Modifier.fillMaxWidth(),
                                horizontalArrangement = Arrangement.spacedBy(8.dp),
                                verticalAlignment = Alignment.Top
                            ) {
                                Text(
                                    text = "✦",
                                    style = MaterialTheme.typography.labelMedium,
                                    color = accent,
                                    modifier = Modifier.padding(top = 2.dp)
                                )
                                Text(
                                    text = point,
                                    style = MaterialTheme.typography.bodyMedium,
                                    lineHeight = 21.sp,
                                    color = MaterialTheme.colorScheme.onSurface,
                                    modifier = Modifier.weight(1f)
                                )
                            }
                        }
                    }
                }
            }
        }

        // 6. Full Technical & Classical Shastra Breakdown (Zero Data Removed)
        if (chapter.technicalProofLines.isNotEmpty()) {
            item(key = "chapter_detail_technical_notes") {
                Card(
                    modifier = Modifier
                        .fillMaxWidth()
                        .widthIn(max = 720.dp)
                        .border(0.9.dp, MaterialTheme.colorScheme.outlineVariant, RoundedCornerShape(18.dp)),
                    shape = RoundedCornerShape(18.dp),
                    colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surface),
                    elevation = CardDefaults.cardElevation(defaultElevation = if (isDark) 0.dp else 1.dp)
                ) {
                    Column(
                        modifier = Modifier.padding(14.dp),
                        verticalArrangement = Arrangement.spacedBy(8.dp)
                    ) {
                        Row(
                            modifier = Modifier
                                .fillMaxWidth()
                                .heightIn(min = 48.dp)
                                .clickable { showTechnicalProof = !showTechnicalProof }
                                .testTag("toggle_technical_proof_${chapter.chapterNumber}"),
                            horizontalArrangement = Arrangement.SpaceBetween,
                            verticalAlignment = Alignment.CenterVertically
                        ) {
                            Text(
                                text = if (showTechnicalProof) {
                                    "Hide Full Technical & Shastra Calculations"
                                } else {
                                    "View Full Technical & Shastra Calculations (${chapter.technicalProofLines.size} notes)"
                                },
                                style = MaterialTheme.typography.labelLarge,
                                fontWeight = FontWeight.Bold,
                                color = MaterialTheme.colorScheme.primary,
                                modifier = Modifier.weight(1f)
                            )
                            Icon(
                                imageVector = if (showTechnicalProof) Icons.Default.ExpandLess else Icons.Default.ExpandMore,
                                contentDescription = "Toggle Technical Calculations",
                                tint = MaterialTheme.colorScheme.primary
                            )
                        }
                        AnimatedVisibility(visible = showTechnicalProof) {
                            Column(verticalArrangement = Arrangement.spacedBy(8.dp)) {
                                HorizontalDivider(color = MaterialTheme.colorScheme.outlineVariant)
                                chapter.technicalProofLines.forEach { line ->
                                    Row(
                                        horizontalArrangement = Arrangement.spacedBy(8.dp),
                                        verticalAlignment = Alignment.Top
                                    ) {
                                        Text(
                                            text = "•",
                                            style = MaterialTheme.typography.bodySmall,
                                            fontWeight = FontWeight.Bold,
                                            color = accent
                                        )
                                        Text(
                                            text = line,
                                            style = MaterialTheme.typography.bodySmall,
                                            lineHeight = 20.sp,
                                            color = MaterialTheme.colorScheme.onSurfaceVariant,
                                            modifier = Modifier.weight(1f)
                                        )
                                    }
                                }
                            }
                        }
                    }
                }
            }
        }

        // 7. Classical Source Attribution Footer
        item(key = "chapter_detail_sources") {
            Surface(
                color = MaterialTheme.colorScheme.surfaceVariant.copy(alpha = 0.72f),
                shape = RoundedCornerShape(12.dp),
                modifier = Modifier
                    .fillMaxWidth()
                    .widthIn(max = 720.dp)
            ) {
                Text(
                    text = "Classical Sources: ${chapter.source}",
                    style = MaterialTheme.typography.labelSmall,
                    color = MaterialTheme.colorScheme.onSurfaceVariant,
                    modifier = Modifier.padding(horizontal = 12.dp, vertical = 8.dp)
                )
            }
        }

        // 8. Chapter Pager Controls (Prev / All Titles / Next)
        item(key = "chapter_detail_pager") {
            Row(
                modifier = Modifier
                    .fillMaxWidth()
                    .widthIn(max = 720.dp),
                horizontalArrangement = Arrangement.spacedBy(8.dp)
            ) {
                OutlinedButton(
                    onClick = {
                        if (chapter.chapterNumber > 1) onOpenChapter(chapter.chapterNumber - 1) else onBack()
                    },
                    modifier = Modifier
                        .weight(1f)
                        .heightIn(min = 48.dp)
                ) {
                    Icon(Icons.AutoMirrored.Filled.ArrowBack, contentDescription = null, modifier = Modifier.size(16.dp))
                    Spacer(modifier = Modifier.width(4.dp))
                    Text(if (chapter.chapterNumber > 1) "Ch. ${chapter.chapterNumber - 1}" else "All Titles")
                }
                OutlinedButton(
                    onClick = onBack,
                    modifier = Modifier
                        .weight(1f)
                        .heightIn(min = 48.dp)
                ) {
                    Text("All Titles")
                }
                OutlinedButton(
                    onClick = {
                        if (chapter.chapterNumber < totalChapters) onOpenChapter(chapter.chapterNumber + 1) else onBack()
                    },
                    modifier = Modifier
                        .weight(1f)
                        .heightIn(min = 48.dp)
                ) {
                    Text(if (chapter.chapterNumber < totalChapters) "Ch. ${chapter.chapterNumber + 1}" else "Done")
                    Spacer(modifier = Modifier.width(4.dp))
                    Icon(Icons.AutoMirrored.Filled.ArrowForward, contentDescription = null, modifier = Modifier.size(16.dp))
                }
            }
        }
    }
}

/**
 * Dedicated Second Page for each of the 6 Coordinated Studios:
 * TIME_STUDIO, SHASTRA_LIBRARY, HARMONY_OVERVIEW, PLANETS_HOUSES, YOGAS_RULES, SPECIALIST_MATCH.
 */
@Composable
internal fun LifeInsightsStudioDetailPage(
    studioKey: String,
    displayName: String,
    parsed: ParsedHoroscope,
    shastra: ProfessionalShastraProfile,
    lpRule: LaghuParashariLagnaRule,
    kpCusps: List<KpCuspItem>,
    jaiminiChara: JaiminiArgalaAndDrishtiReport,
    btr: BirthTimeRectificationReport,
    sudarshana: SudarshanaAndDrishtiReport,
    sbcKakshya: SarvatobhadraAndKakshyaReport,
    condKalachakra: ConditionalAndKalachakraReport,
    westernTajika: GlobalWesternHellenisticTajikaReport,
    bnn: BhriguNandiNadiReport,
    pakshiKota: PanchapakshiAndKotaReport,
    midpointsStars: HarmonicMidpointsAndFixedStarsReport,
    dailyHarmonyScore: Int,
    allRules: List<AstrologyRuleGuide>,
    masterBibliography: List<MasterSourceEntry>,
    liveTripleSync: LiveTripleCoordinationSnapshot,
    savedHoroscopes: List<SavedHoroscopeEntity>,
    cloudCharts: List<CloudHoroscopeRecord>,
    partnerSynastryState: PartnerSynastryUiState,
    onCalculatePartnerApi: (name: String, date: String, time: String, place: String) -> Unit,
    onOpenChakraLab: () -> Unit,
    onOpenVargaAtlas: () -> Unit,
    bphsVerses: List<BphsShlokaEntity>,
    onToggleBphsBookmark: (Long, Boolean) -> Unit,
    brihatSamhitaVerses: List<BrihatSamhitaShlokaEntity>,
    onToggleBrihatSamhitaBookmark: (Long, Boolean) -> Unit,
    phaladeepikaVerses: List<PhaladeepikaShlokaEntity>,
    onTogglePhaladeepikaBookmark: (Long, Boolean) -> Unit,
    saravaliVerses: List<SaravaliShlokaEntity>,
    onToggleSaravaliBookmark: (Long, Boolean) -> Unit,
    jatakaParijataVerses: List<JatakaParijataShlokaEntity>,
    onToggleJatakaParijataBookmark: (Long, Boolean) -> Unit,
    sarvarthaChintamaniVerses: List<SarvarthaChintamaniShlokaEntity>,
    onToggleSarvarthaChintamaniBookmark: (Long, Boolean) -> Unit,
    uttaraKalamritaVerses: List<UttaraKalamritaShlokaEntity>,
    onToggleUttaraKalamritaBookmark: (Long, Boolean) -> Unit,
    jatakaTattvaVerses: List<JatakaTattvaShlokaEntity>,
    onToggleJatakaTattvaBookmark: (Long, Boolean) -> Unit,
    horaSaraVerses: List<HoraSaraShlokaEntity>,
    onToggleHoraSaraBookmark: (Long, Boolean) -> Unit,
    decaShastraVerses: List<CanonicalShastraVerseEntity>,
    onToggleDecaShastraBookmark: (Long, Boolean) -> Unit,
    preselectedGranthaModule: Int,
    onBack: () -> Unit,
    onOpenChapter: (Int) -> Unit,
    onOpenShastraLibrary: (Int) -> Unit,
    modifier: Modifier = Modifier
) {
    val ak = shastra.jaiminiPoints.charaKarakas.firstOrNull { it.code == "AK" }
    val (barTitle, barSubtitle, barBadge, barAccentHex) = when (studioKey) {
        "TIME_STUDIO" -> Quad(
            "Time & Dashas Studio",
            "All 8 live predictive clocks, Gochara transits, Varshaphal & Muhurta finder",
            "TIME MACHINE",
            0xFF38BDF8L
        )
        "SHASTRA_LIBRARY" -> Quad(
            "35 Classical Shastras & PDF",
            "Complete PDF export, Bookmarked Vault & all 35 chart-matched Granthas",
            "SHASTRAS #30–#64",
            0xFFEC4899L
        )
        "HARMONY_OVERVIEW" -> Quad(
            "Cosmic Harmony, Domains & Remedies",
            "4-Pillar Purushartha gauge, Life Domain Rings & personalized Vedic remedies",
            "HARMONY & REMEDIES",
            0xFFD4AF37L
        )
        "PLANETS_HOUSES" -> Quad(
            "Planets & 12-House Strength Atlas",
            "Interactive 12-house Ashtakavarga graph, 9-planet arena & divisional labs",
            "ATLAS & CHARTS",
            0xFF10B981L
        )
        "YOGAS_RULES" -> Quad(
            "Active Yogas & 12 Simple Rules",
            "Laghu Parashari board, ${shastra.classicalYogas.size} chart Yogas & all 12 rules explained simply",
            "YOGAS & RULES",
            0xFFF59E0BL
        )
        else -> Quad(
            "Specialist Systems & 36-Guna Match",
            "KP 12 Cusps, Jaimini, Bhrigu Nandi Nadi, BTR D-60 & Ashtakoota synastry",
            "SYSTEMS & MATCH",
            0xFFA78BFAL
        )
    }

    LazyColumn(
        modifier = modifier
            .fillMaxSize()
            .testTag("life_studio_detail_page_${studioKey.lowercase()}"),
        contentPadding = PaddingValues(16.dp),
        verticalArrangement = Arrangement.spacedBy(16.dp),
        horizontalAlignment = Alignment.CenterHorizontally
    ) {
        item(key = "studio_top_bar") {
            LifeInsightsDetailTopBar(
                title = barTitle,
                subtitle = barSubtitle,
                badgeText = barBadge,
                accentHex = barAccentHex,
                onBack = onBack,
                modifier = Modifier
                    .fillMaxWidth()
                    .widthIn(max = 720.dp)
            )
        }

        when (studioKey) {
            "TIME_STUDIO" -> {
                item(key = "timeline_coordinated_impact") {
                    CoordinatedActiveTimeImpactCard(
                        snapshot = liveTripleSync,
                        onJumpToFirstTriggeredChapter = {
                            val firstCh = liveTripleSync.triggeredChapterNumbers.firstOrNull() ?: 1
                            onOpenChapter(firstCh)
                        },
                        onOpenShastraLens = { onOpenShastraLibrary(30) },
                        modifier = Modifier.fillMaxWidth().widthIn(max = 720.dp)
                    )
                }
                item(key = "timeline_4_horizons") {
                    TemporalPredictiveHorizonsCard(
                        parsed = parsed,
                        onAskGoogleAi = null,
                        modifier = Modifier.fillMaxWidth().widthIn(max = 720.dp)
                    )
                }
                item(key = "timeline_gochara_card") {
                    LiveGocharaAndSadeSatiCard(
                        parsed = parsed,
                        modifier = Modifier.fillMaxWidth().widthIn(max = 720.dp)
                    )
                }
                if (parsed.dashas.isNotEmpty()) {
                    item(key = "timeline_horizontal_dasha_interactive") {
                        HorizontalDashaTimelineCard(
                            dashas = parsed.dashas,
                            parsed = parsed,
                            modifier = Modifier.fillMaxWidth().widthIn(max = 720.dp)
                        )
                    }
                }
                item(key = "timeline_varshaphal_interactive") {
                    VarshaphalAndDailyMuhurtaCard(
                        parsed = parsed,
                        modifier = Modifier.fillMaxWidth().widthIn(max = 720.dp)
                    )
                }
                item(key = "timeline_kalachakra_conditional") {
                    ConditionalAndKalachakraDashaCard(
                        parsed = parsed,
                        modifier = Modifier.fillMaxWidth().widthIn(max = 720.dp)
                    )
                }
                item(key = "timeline_muhurta_finder") {
                    PersonalizedMuhurtaFinderCard(
                        parsed = parsed,
                        modifier = Modifier.fillMaxWidth().widthIn(max = 720.dp)
                    )
                }
                item(key = "timeline_panchapakshi_kota") {
                    PanchapakshiAndKotaChakraCard(
                        parsed = parsed,
                        modifier = Modifier.fillMaxWidth().widthIn(max = 720.dp)
                    )
                }
            }

            "SHASTRA_LIBRARY" -> {
                item(key = "sources_pdf_export_card") {
                    GlobalReportExportCard(
                        nativeName = displayName,
                        parsed = parsed,
                        aiSummary = null,
                        modifier = Modifier.fillMaxWidth().widthIn(max = 720.dp)
                    )
                }
                item(key = "sources_unified_35_shastra_library") {
                    UnifiedInteractiveShastraLibraryCard(
                        parsed = parsed,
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
                        preselectedModuleNumber = preselectedGranthaModule,
                        modifier = Modifier.fillMaxWidth().widthIn(max = 720.dp)
                    )
                }
                item(key = "sources_master_directory") {
                    val dirText = masterBibliography.joinToString("\n") { entry ->
                        "• [${entry.code}] ${entry.title} (${entry.sageOrAuthor}): ${entry.simplePurpose}"
                    }
                    ThemeAwareExpandableCard(
                        title = "Complete Master Source Directory (${masterBibliography.size} Classical Texts & Engines)",
                        badge = "ALL #30–#64",
                        body = dirText,
                        source = "Verified Canonical Library & Astronomical Engines",
                        accentHex = 0xFFD4AF37L,
                        defaultExpanded = false,
                        modifier = Modifier.fillMaxWidth().widthIn(max = 720.dp)
                    )
                }
            }

            "HARMONY_OVERVIEW" -> {
                item(key = "harmony_pillars_dashboard") {
                    CosmicHarmonyAndPillarsDashboard(
                        harmonyScore = dailyHarmonyScore,
                        shastra = shastra,
                        modifier = Modifier.fillMaxWidth().widthIn(max = 720.dp)
                    )
                }
                item(key = "harmony_domain_rings") {
                    VedicPredictionsSectionCard(
                        parsed = parsed,
                        modifier = Modifier.fillMaxWidth().widthIn(max = 720.dp)
                    )
                }
                item(key = "harmony_remedies_card") {
                    VedicRemediesSectionCard(
                        parsed = parsed,
                        modifier = Modifier.fillMaxWidth().widthIn(max = 720.dp)
                    )
                }
            }

            "PLANETS_HOUSES" -> {
                item(key = "planets_houses_sav_graph") {
                    InteractiveTwelveHouseSavGraph(
                        parsed = parsed,
                        shastra = shastra,
                        kpCusps = kpCusps,
                        modifier = Modifier.fillMaxWidth().widthIn(max = 720.dp)
                    )
                }
                item(key = "planets_arena_header") {
                    SectionIntroHeader(
                        title = "All 9 Planets — Interactive Strength & Plain-English Meaning",
                        subtitle = "Tap any planet card to inspect its everyday role, D-9 sign, KP Sub-Lord, and Shadbala strength.",
                        modifier = Modifier.fillMaxWidth().widthIn(max = 720.dp)
                    )
                }
                item(key = "planets_arena_list") {
                    InteractiveNinePlanetArena(
                        parsed = parsed,
                        shastra = shastra,
                        modifier = Modifier.fillMaxWidth().widthIn(max = 720.dp)
                    )
                }
                item(key = "planets_quick_labs") {
                    Row(
                        modifier = Modifier.fillMaxWidth().widthIn(max = 720.dp),
                        horizontalArrangement = Arrangement.spacedBy(10.dp)
                    ) {
                        OutlinedButton(
                            onClick = onOpenVargaAtlas,
                            modifier = Modifier.weight(1f).heightIn(min = 48.dp)
                        ) {
                            Icon(Icons.Default.GridView, contentDescription = null, modifier = Modifier.size(16.dp))
                            Spacer(modifier = Modifier.width(6.dp))
                            Text("16 Varga Charts")
                        }
                        OutlinedButton(
                            onClick = onOpenChakraLab,
                            modifier = Modifier.weight(1f).heightIn(min = 48.dp)
                        ) {
                            Icon(Icons.Default.BarChart, contentDescription = null, modifier = Modifier.size(16.dp))
                            Spacer(modifier = Modifier.width(6.dp))
                            Text("Full Chakra Lab")
                        }
                    }
                }
            }

            "YOGAS_RULES" -> {
                item(key = "yogas_laghu_parashari_board") {
                    LaghuParashariVisualBoard(
                        lpRule = lpRule,
                        modifier = Modifier.fillMaxWidth().widthIn(max = 720.dp)
                    )
                }
                item(key = "active_yogas_header") {
                    SectionIntroHeader(
                        title = "All Active Classical Yogas & Doshas (${shastra.classicalYogas.size} Active)",
                        subtitle = "Every blessing combination and caution trigger matched in your chart, with exact Dasha activation windows.",
                        modifier = Modifier.fillMaxWidth().widthIn(max = 720.dp)
                    )
                }
                items(shastra.classicalYogas, key = { "${it.name}_${it.planetsInvolved}" }) { yoga ->
                    val activation = remember(yoga, parsed) {
                        CompleteAstrologyPdfContent.computeYogaActivationWindow(yoga.planetsInvolved, parsed)
                    }
                    val accent = themeAdaptiveAccent(if (yoga.isDosha) 0xFFF59E0BL else 0xFF10B981L)
                    val isDark = MaterialTheme.colorScheme.surface.luminance() < 0.5f
                    Card(
                        modifier = Modifier
                            .fillMaxWidth()
                            .widthIn(max = 720.dp)
                            .border(1.dp, accent.copy(alpha = 0.42f), RoundedCornerShape(18.dp)),
                        shape = RoundedCornerShape(18.dp),
                        colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surface),
                        elevation = CardDefaults.cardElevation(defaultElevation = if (isDark) 0.dp else 1.5.dp)
                    ) {
                        Column(
                            modifier = Modifier.padding(14.dp),
                            verticalArrangement = Arrangement.spacedBy(6.dp)
                        ) {
                            Row(
                                modifier = Modifier.fillMaxWidth(),
                                horizontalArrangement = Arrangement.SpaceBetween,
                                verticalAlignment = Alignment.CenterVertically
                            ) {
                                Text(
                                    text = yoga.name,
                                    style = MaterialTheme.typography.titleSmall,
                                    fontWeight = FontWeight.Bold,
                                    color = MaterialTheme.colorScheme.onSurface,
                                    modifier = Modifier.weight(1f)
                                )
                                Surface(
                                    color = accent.copy(alpha = 0.14f),
                                    shape = RoundedCornerShape(999.dp)
                                ) {
                                    Text(
                                        text = if (yoga.isDosha) "WATCH-OUT • ${yoga.strengthLabel}" else "BLESSING • ${yoga.strengthLabel}",
                                        style = MaterialTheme.typography.labelSmall,
                                        fontWeight = FontWeight.Bold,
                                        color = accent,
                                        modifier = Modifier.padding(horizontal = 9.dp, vertical = 3.dp)
                                    )
                                }
                            }
                            Text(
                                text = "${yoga.sanskritCategory} • Planets: ${yoga.planetsInvolved}",
                                style = MaterialTheme.typography.labelSmall,
                                color = MaterialTheme.colorScheme.primary
                            )
                            Text(
                                text = yoga.effectSummary,
                                style = MaterialTheme.typography.bodySmall,
                                lineHeight = 20.sp,
                                color = MaterialTheme.colorScheme.onSurface
                            )
                            Surface(
                                color = accent.copy(alpha = 0.10f),
                                shape = RoundedCornerShape(10.dp),
                                modifier = Modifier.fillMaxWidth()
                            ) {
                                Text(
                                    text = "Activation Timing: $activation",
                                    style = MaterialTheme.typography.labelSmall,
                                    fontWeight = FontWeight.SemiBold,
                                    color = accent,
                                    modifier = Modifier.padding(horizontal = 10.dp, vertical = 6.dp)
                                )
                            }
                        }
                    }
                }
                item(key = "twelve_rules_header") {
                    SectionIntroHeader(
                        title = "All 12 Astrological Interpretation Rules Explained Simply",
                        subtitle = "Understand exactly how every chart formula, rule, and timing engine works in plain everyday language.",
                        modifier = Modifier.fillMaxWidth().widthIn(max = 720.dp)
                    )
                }
                items(allRules, key = { "rule_${it.ruleNumber}" }) { rule ->
                    ThemeAwareExpandableCard(
                        title = "Rule ${rule.ruleNumber}: ${rule.title}",
                        badge = "IN YOUR CHART",
                        body = "In Your Chart:\n${rule.howItAppliesToYou}\n\nHow This Rule Works Simply:\n${rule.simpleExplanation}",
                        source = rule.sourceCitation,
                        accentHex = 0xFF38BDF8L,
                        defaultExpanded = rule.ruleNumber <= 2,
                        modifier = Modifier.fillMaxWidth().widthIn(max = 720.dp)
                    )
                }
            }

            else -> {
                // SPECIALIST_MATCH
                item(key = "specialist_kp_matrix") {
                    val kpBody = kpCusps.joinToString("\n") { c ->
                        "H${c.houseNumber} (${CompleteAstrologyPdfContent.simpleHouseShort(c.houseNumber)}) • ${c.cuspRasi.englishName} ${c.cuspDegreeFormatted} | Star: ${c.starLord} | Sub-Lord: ${c.subLord} -> [${c.primarySignificators}]"
                    }
                    ThemeAwareExpandableCard(
                        title = "Krishnamurti Paddhati (KP) — All 12 House Cuspal Sub-Lords",
                        badge = "12 CUSPS",
                        body = "Rule: The Sub-Lord gives the final YES/NO promise for every house.\n\n$kpBody",
                        source = "KP Stellar System (Placidus Cusps & Vimshottari Sub-Divisions)",
                        accentHex = 0xFF38BDF8L,
                        defaultExpanded = true,
                        modifier = Modifier.fillMaxWidth().widthIn(max = 720.dp)
                    )
                }
                item(key = "specialist_jaimini") {
                    val activeChara = jaiminiChara.charaDashas.firstOrNull { it.isCurrent } ?: jaiminiChara.charaDashas.firstOrNull()
                    val jaiminiBody = buildString {
                        shastra.jaiminiPoints.charaKarakas.forEach { ck ->
                            appendLine("• ${ck.code} (${ck.sanskritTitle}): ${ck.grahaName} ${ck.degreeFormatted} in ${ck.rasiName} (D-9 ${ck.navamsaName}) — ${ck.domain}")
                        }
                        appendLine()
                        appendLine("Arudha Lagna (Public Image): ${shastra.jaiminiPoints.arudhaLagna.englishName}")
                        appendLine("Upapada Lagna (Marriage Longevity): ${shastra.jaiminiPoints.upapadaLagna.englishName}")
                        appendLine("Indu Lagna (Wealth Ascendant): ${shastra.jaiminiPoints.induLagna.englishName}")
                        appendLine("Yogi Point: ${shastra.jaiminiPoints.yogiPointFormatted} (${shastra.jaiminiPoints.yogiNakshatra}, Lord ${shastra.jaiminiPoints.yogiLord})")
                        appendLine("Argala Support: ${jaiminiChara.primaryArgalaSummary}")
                        if (activeChara != null) {
                            appendLine("Active Chara Dasha: ${activeChara.rasi.englishName} (${activeChara.startDate} to ${activeChara.endDate})")
                        }
                    }
                    ThemeAwareExpandableCard(
                        title = "Jaimini Sutras — 7 Soul Karakas, Arudha, Indu & Chara Dasha",
                        badge = "AK: ${ak?.grahaName ?: "Sun"}",
                        body = jaiminiBody.trim(),
                        source = "Jaimini Upadesa Sutras (#40) • Uttara Kalamrita (#36)",
                        accentHex = 0xFFD4AF37L,
                        defaultExpanded = false,
                        modifier = Modifier.fillMaxWidth().widthIn(max = 720.dp)
                    )
                }
                item(key = "specialist_bnn_btr") {
                    val bnnBody = buildString {
                        appendLine("Bhrigu Bindu Destiny Point: ${bnn.bhriguBinduDegreeFormatted} in ${bnn.bhriguBinduRasi.englishName} (House ${shastra.jaiminiPoints.bhriguBinduHouse}) — ${bnn.bhriguBinduActivationNote}")
                        appendLine()
                        bnn.coreKarakaReadings.forEach { kr ->
                            appendLine("• ${kr.grahaName} (${kr.natalSign.englishName} ${kr.degreeFormatted}) [${kr.chronologicalSequence}]: ${kr.nadiPrediction}")
                        }
                        appendLine()
                        appendLine("Birth Time Rectification (BTR): ${btr.currentAlignmentScore}% score • Pranapada: ${btr.pranapadaRasi.englishName} • Kunda: ${btr.kundaRasi.englishName} • Tattwa: ${btr.birthTattwa} • D-60 Deity: ${btr.d60ShastiamshaDeity} (${btr.d60Nature})")
                    }
                    ThemeAwareExpandableCard(
                        title = "Bhrigu Nandi Nadi Circuits & Birth Time Check (D-60)",
                        badge = "BTR ${btr.currentAlignmentScore}%",
                        body = bnnBody.trim(),
                        source = "Bhrigu Sutram (#47) • Deva Keralam (#63) • BPHS (#30)",
                        accentHex = 0xFF10B981L,
                        defaultExpanded = false,
                        modifier = Modifier.fillMaxWidth().widthIn(max = 720.dp)
                    )
                }
                item(key = "specialist_bio_global") {
                    val kpPts = sudarshana.karmicPoints
                    val activeKala = condKalachakra.kalachakraPeriods.firstOrNull { it.isCurrent } ?: condKalachakra.kalachakraPeriods.firstOrNull()
                    val kakshyaHits = sbcKakshya.kakshyaTransits.filter { it.hasBinduInKakshya }.joinToString(", ") { "${it.grahaName} (${it.kakshyaLord})" }
                    val globalBody = buildString {
                        appendLine("Panchapakshi Birth Bird: ${pakshiKota.birthBird.symbol} ${pakshiKota.birthBird.englishName} (${pakshiKota.birthPakshaLabel}) • Active State: ${pakshiKota.currentActiveState} (${pakshiKota.currentPowerPercent}% vitality)")
                        appendLine("Kota Chakra Inner Fortress: ${pakshiKota.kotaProtectionScore}% (${pakshiKota.kotaVerdictBadge}) • King: ${pakshiKota.kotaSwamiLord}, Guard: ${pakshiKota.kotaPalaGuard}")
                        appendLine("Avakahada Profile: ${shastra.avakahada.gana} Gana • ${shastra.avakahada.yoni} Yoni • ${shastra.avakahada.nadi} Nadi • ${shastra.avakahada.tatva} Tatva • ${shastra.avakahada.paya} Paya")
                        appendLine("Ghataka & Sensitive Points: Rasi ${shastra.avakahada.ghatakaRasi} • Tithi ${shastra.avakahada.ghatakaTithi} • Day ${shastra.avakahada.ghatakaVara} • 22nd Drekkana ${kpPts.khara22ndDrekkanaSign.englishName} (${kpPts.khara22ndDrekkanaLord}) • 64th Navamsa ${kpPts.navamsa64thFromLagnaSign.englishName}")
                        appendLine()
                        appendLine("Hellenistic Sect & Profection: ${westernTajika.sectTitle} • Active Year House H${westernTajika.profectedHouseNumber} (${westernTajika.profectedRasi.englishName}, Time Lord ${westernTajika.timeLordOfTheYear})")
                        appendLine("Kalachakra Dasha (${condKalachakra.kalachakraGroup}): Deha ${condKalachakra.dehaRasi.englishName}, Jeeva ${condKalachakra.jeevaRasi.englishName}, Active ${activeKala?.rasi?.englishName ?: "—"} (${activeKala?.gatiName ?: "—"})")
                        appendLine("Kakshya Bindu Transits: ${kakshyaHits.ifBlank { "Sun & Jupiter windows" }}")
                        appendLine("Dominant Harmonic: ${midpointsStars.dominantHarmonicTitle}")
                        midpointsStars.fixedStarConjunctions.take(3).forEach { st ->
                            appendLine("• Fixed Star ${st.starName} (${st.sanskritYogataraName}) conjunct ${st.conjunctNatalPoint}: ${st.mythicGiftAndWarning}")
                        }
                    }
                    ThemeAwareExpandableCard(
                        title = "Panchapakshi Bird, Kota Fortress, Avakahada & Global Fusion",
                        badge = "KOTA ${pakshiKota.kotaProtectionScore}%",
                        body = globalBody.trim(),
                        source = "Uttara Kalamrita (#36) • Jataka Parijata (#34) • Brihat Samhita (#31) • Vriddha Yavana (#43)",
                        accentHex = 0xFFA78BFAL,
                        defaultExpanded = false,
                        modifier = Modifier.fillMaxWidth().widthIn(max = 720.dp)
                    )
                }
                item(key = "specialist_ashtakoota_synastry") {
                    AshtakootaKundliMatchingCard(
                        parsed = parsed,
                        savedHoroscopes = savedHoroscopes,
                        cloudCharts = cloudCharts,
                        partnerSynastryState = partnerSynastryState,
                        onCalculatePartnerApi = onCalculatePartnerApi,
                        modifier = Modifier.fillMaxWidth().widthIn(max = 720.dp)
                    )
                }
            }
        }
    }
}

private data class Quad<A, B, C, D>(val first: A, val second: B, val third: C, val fourth: D)

@Composable
internal fun SectionIntroHeader(
    title: String,
    subtitle: String,
    modifier: Modifier = Modifier
) {
    Column(
        modifier = modifier.padding(top = 4.dp),
        verticalArrangement = Arrangement.spacedBy(3.dp)
    ) {
        Text(
            text = title,
            style = MaterialTheme.typography.titleMedium,
            fontWeight = FontWeight.Bold,
            color = MaterialTheme.colorScheme.onBackground
        )
        Text(
            text = subtitle,
            style = MaterialTheme.typography.bodySmall,
            color = MaterialTheme.colorScheme.onSurfaceVariant
        )
    }
}

@Composable
private fun PlanetaryPositionResultDetailCard(
    item: PlanetaryPositionResultItem,
    modifier: Modifier = Modifier
) {
    val accent = themeAdaptiveAccent(item.accentHex)
    val isDark = MaterialTheme.colorScheme.surface.luminance() < 0.5f
    Card(
        modifier = modifier
            .border(0.9.dp, accent.copy(alpha = 0.36f), RoundedCornerShape(16.dp)),
        shape = RoundedCornerShape(16.dp),
        colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surface),
        elevation = CardDefaults.cardElevation(defaultElevation = if (isDark) 0.dp else 1.dp)
    ) {
        Column(
            modifier = Modifier.padding(14.dp),
            verticalArrangement = Arrangement.spacedBy(6.dp)
        ) {
            Surface(
                color = accent.copy(alpha = if (isDark) 0.16f else 0.12f),
                shape = RoundedCornerShape(8.dp)
            ) {
                Text(
                    text = item.placementBadge,
                    style = MaterialTheme.typography.labelSmall,
                    fontWeight = FontWeight.Bold,
                    color = accent,
                    modifier = Modifier.padding(horizontal = 8.dp, vertical = 3.dp)
                )
            }
            Text(
                text = item.resultHeadline,
                style = MaterialTheme.typography.titleSmall,
                fontWeight = FontWeight.Bold,
                color = MaterialTheme.colorScheme.onSurface
            )
            Text(
                text = item.plainEnglishResult,
                style = MaterialTheme.typography.bodyMedium,
                lineHeight = 22.sp,
                color = MaterialTheme.colorScheme.onSurface.copy(alpha = 0.92f)
            )
        }
    }
}

@Composable
internal fun ThemeAwareExpandableCard(
    title: String,
    badge: String,
    body: String,
    source: String,
    accentHex: Long,
    defaultExpanded: Boolean,
    modifier: Modifier = Modifier
) {
    val accent = themeAdaptiveAccent(accentHex)
    val isDark = MaterialTheme.colorScheme.surface.luminance() < 0.5f
    var expanded by rememberSaveable(title) { mutableStateOf(defaultExpanded) }

    Card(
        modifier = modifier
            .border(
                width = if (expanded) 1.2.dp else 0.85.dp,
                color = if (expanded) accent.copy(alpha = 0.55f) else MaterialTheme.colorScheme.outlineVariant,
                shape = RoundedCornerShape(18.dp)
            )
            .clickable { expanded = !expanded },
        shape = RoundedCornerShape(18.dp),
        colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surface),
        elevation = CardDefaults.cardElevation(defaultElevation = if (isDark) 0.dp else 1.5.dp)
    ) {
        Column(
            modifier = Modifier
                .fillMaxWidth()
                .padding(14.dp),
            verticalArrangement = Arrangement.spacedBy(8.dp)
        ) {
            Row(
                modifier = Modifier
                    .fillMaxWidth()
                    .heightIn(min = 48.dp),
                horizontalArrangement = Arrangement.SpaceBetween,
                verticalAlignment = Alignment.CenterVertically
            ) {
                Column(
                    modifier = Modifier.weight(1f),
                    verticalArrangement = Arrangement.spacedBy(4.dp)
                ) {
                    Surface(
                        color = accent.copy(alpha = if (isDark) 0.16f else 0.11f),
                        shape = RoundedCornerShape(999.dp)
                    ) {
                        Text(
                            text = badge,
                            style = MaterialTheme.typography.labelSmall,
                            fontWeight = FontWeight.Bold,
                            color = accent,
                            modifier = Modifier.padding(horizontal = 8.dp, vertical = 2.dp)
                        )
                    }
                    Text(
                        text = title,
                        style = MaterialTheme.typography.titleSmall,
                        fontWeight = FontWeight.Bold,
                        color = MaterialTheme.colorScheme.onSurface
                    )
                }
                Icon(
                    imageVector = if (expanded) Icons.Default.ExpandLess else Icons.Default.ExpandMore,
                    contentDescription = if (expanded) "Collapse" else "Expand",
                    tint = accent
                )
            }

            AnimatedVisibility(visible = expanded) {
                Column(verticalArrangement = Arrangement.spacedBy(10.dp)) {
                    HorizontalDivider(color = MaterialTheme.colorScheme.outlineVariant)
                    Text(
                        text = body,
                        style = MaterialTheme.typography.bodyMedium,
                        lineHeight = 22.sp,
                        color = MaterialTheme.colorScheme.onSurface
                    )
                    Surface(
                        color = MaterialTheme.colorScheme.surfaceVariant.copy(alpha = 0.72f),
                        shape = RoundedCornerShape(10.dp),
                        modifier = Modifier.fillMaxWidth()
                    ) {
                        Text(
                            text = "Source: $source",
                            style = MaterialTheme.typography.labelSmall,
                            color = MaterialTheme.colorScheme.onSurfaceVariant,
                            modifier = Modifier.padding(horizontal = 10.dp, vertical = 6.dp)
                        )
                    }
                }
            }
        }
    }
}
