package com.example.ui.components

import androidx.compose.animation.AnimatedVisibility
import androidx.compose.foundation.border
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.ExperimentalLayoutApi
import androidx.compose.foundation.layout.FlowRow
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.heightIn
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.lazy.LazyRow
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.ArrowForward
import androidx.compose.material.icons.automirrored.filled.MenuBook
import androidx.compose.material.icons.filled.AutoAwesome
import androidx.compose.material.icons.filled.ExpandLess
import androidx.compose.material.icons.filled.ExpandMore
import androidx.compose.material.icons.filled.Schedule
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.FilterChip
import androidx.compose.material3.FilterChipDefaults
import androidx.compose.material3.HorizontalDivider
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedButton
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.saveable.rememberSaveable
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextOverflow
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
import com.example.data.local.UttaraKalamritaShlokaEntity
import com.example.data.model.CanonicalGranthaSpec
import com.example.data.model.ParsedHoroscope
import com.example.data.model.ShastraChartMatchEvaluator
import com.example.data.model.ShastraRuleAndPredictionEngine
import com.example.util.CoordinatedShastraProof
import com.example.util.CoordinatedTimingWindow
import com.example.util.LiveTripleCoordinationSnapshot
import com.example.util.ReadableLifeChapter

/**
 * Live 3-Way Synchronized Command Ribbon connecting LIFE + TIME + 35 SHASTRAS
 * inside the single unified Life Insights tab.
 */
@OptIn(ExperimentalLayoutApi::class)
@Composable
fun CoordinatedLiveCommandRibbon(
    snapshot: LiveTripleCoordinationSnapshot,
    chapters: List<ReadableLifeChapter>,
    activeLensKey: String,
    onSelectLens: (String) -> Unit,
    onJumpToChapter: (Int) -> Unit,
    modifier: Modifier = Modifier
) {
    val goldAccent = themeAdaptiveAccent(0xFFD4AF37L)
    val skyAccent = themeAdaptiveAccent(0xFF38BDF8L)
    val roseAccent = themeAdaptiveAccent(0xFFEC4899L)

    Card(
        modifier = modifier
            .border(
                1.dp,
                MaterialTheme.colorScheme.primary.copy(alpha = 0.42f),
                RoundedCornerShape(20.dp)
            )
            .testTag("coordinated_live_command_ribbon"),
        shape = RoundedCornerShape(20.dp),
        colors = CardDefaults.cardColors(
            containerColor = MaterialTheme.colorScheme.surface
        ),
        elevation = CardDefaults.cardElevation(defaultElevation = 2.dp)
    ) {
        Column(
            modifier = Modifier
                .fillMaxWidth()
                .padding(14.dp),
            verticalArrangement = Arrangement.spacedBy(12.dp)
        ) {
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.SpaceBetween,
                verticalAlignment = Alignment.CenterVertically
            ) {
                Column(modifier = Modifier.weight(1f)) {
                    Text(
                        text = "SYNCHRONIZED LIFE • TIME • SHASTRA HUB",
                        style = MaterialTheme.typography.labelSmall,
                        fontWeight = FontWeight.ExtraBold,
                        color = MaterialTheme.colorScheme.primary
                    )
                    Text(
                        text = "Tap any pillar or chapter title below to open its full dedicated page",
                        style = MaterialTheme.typography.bodySmall,
                        color = MaterialTheme.colorScheme.onSurfaceVariant
                    )
                }
            }

            // 3 Interactive Synchronized Pillars (Tap to jump between Life, Time, and Shastra)
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.spacedBy(8.dp)
            ) {
                SyncPillarTile(
                    tag = "LIFE",
                    primaryText = snapshot.lifeFocusLabel,
                    secondaryText = snapshot.lifeFocusDetail,
                    icon = Icons.Default.AutoAwesome,
                    accent = goldAccent,
                    isSelected = activeLensKey == "CHAPTERS",
                    onClick = { onSelectLens("CHAPTERS") },
                    modifier = Modifier
                        .weight(1f)
                        .testTag("sync_pillar_life")
                )
                SyncPillarTile(
                    tag = "TIME",
                    primaryText = snapshot.activeTimeLabel,
                    secondaryText = snapshot.activeTimeDetail,
                    icon = Icons.Default.Schedule,
                    accent = skyAccent,
                    isSelected = activeLensKey == "TIMELINE",
                    onClick = { onSelectLens("TIMELINE") },
                    modifier = Modifier
                        .weight(1f)
                        .testTag("sync_pillar_time")
                )
                SyncPillarTile(
                    tag = "SHASTRA",
                    primaryText = snapshot.shastraProofLabel,
                    secondaryText = snapshot.shastraProofDetail,
                    icon = Icons.AutoMirrored.Filled.MenuBook,
                    accent = roseAccent,
                    isSelected = activeLensKey == "SOURCES_PDF",
                    onClick = { onSelectLens("SOURCES_PDF") },
                    modifier = Modifier
                        .weight(1f)
                        .testTag("sync_pillar_shastra")
                )
            }

            // Live Triggered Chapters Strip
            val triggeredList = remember(chapters, snapshot.triggeredChapterNumbers) {
                chapters.filter { it.chapterNumber in snapshot.triggeredChapterNumbers }
            }
            if (triggeredList.isNotEmpty()) {
                Surface(
                    color = skyAccent.copy(alpha = 0.09f),
                    shape = RoundedCornerShape(14.dp),
                    modifier = Modifier
                        .fillMaxWidth()
                        .border(0.9.dp, skyAccent.copy(alpha = 0.30f), RoundedCornerShape(14.dp))
                ) {
                    Column(
                        modifier = Modifier.padding(10.dp),
                        verticalArrangement = Arrangement.spacedBy(6.dp)
                    ) {
                        Text(
                            text = "ILLUMINATED RIGHT NOW BY YOUR ACTIVE TIME CLOCK (TAP TO OPEN)",
                            style = MaterialTheme.typography.labelSmall,
                            fontWeight = FontWeight.ExtraBold,
                            color = skyAccent
                        )
                        FlowRow(
                            horizontalArrangement = Arrangement.spacedBy(6.dp),
                            verticalArrangement = Arrangement.spacedBy(6.dp)
                        ) {
                            triggeredList.take(5).forEach { ch ->
                                val chipAccent = themeAdaptiveAccent(ch.accentHex)
                                val shortLabel = ch.title.substringAfter(". ").substringBefore(",")
                                Surface(
                                    color = chipAccent.copy(alpha = 0.14f),
                                    shape = RoundedCornerShape(999.dp),
                                    modifier = Modifier
                                        .clickable { onJumpToChapter(ch.chapterNumber) }
                                        .testTag("sync_active_chapter_${ch.chapterNumber}")
                                ) {
                                    Text(
                                        text = "★ Ch.${ch.chapterNumber}: $shortLabel",
                                        style = MaterialTheme.typography.labelSmall,
                                        fontWeight = FontWeight.Bold,
                                        color = chipAccent,
                                        modifier = Modifier.padding(horizontal = 10.dp, vertical = 6.dp)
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

@Composable
private fun SyncPillarTile(
    tag: String,
    primaryText: String,
    secondaryText: String,
    icon: ImageVector,
    accent: Color,
    isSelected: Boolean,
    onClick: () -> Unit,
    modifier: Modifier = Modifier
) {
    Surface(
        color = if (isSelected) accent.copy(alpha = 0.18f) else MaterialTheme.colorScheme.surfaceVariant.copy(alpha = 0.55f),
        shape = RoundedCornerShape(14.dp),
        modifier = modifier
            .heightIn(min = 84.dp)
            .border(
                width = if (isSelected) 1.4.dp else 0.8.dp,
                color = if (isSelected) accent else MaterialTheme.colorScheme.outline.copy(alpha = 0.3f),
                shape = RoundedCornerShape(14.dp)
            )
            .clickable(onClick = onClick)
    ) {
        Column(
            modifier = Modifier.padding(10.dp),
            verticalArrangement = Arrangement.spacedBy(4.dp)
        ) {
            Row(
                verticalAlignment = Alignment.CenterVertically,
                horizontalArrangement = Arrangement.spacedBy(4.dp)
            ) {
                Icon(
                    imageVector = icon,
                    contentDescription = tag,
                    tint = accent,
                    modifier = Modifier.size(14.dp)
                )
                Text(
                    text = tag,
                    style = MaterialTheme.typography.labelSmall,
                    fontWeight = FontWeight.ExtraBold,
                    color = accent
                )
            }
            Text(
                text = primaryText,
                style = MaterialTheme.typography.labelMedium,
                fontWeight = FontWeight.Bold,
                color = MaterialTheme.colorScheme.onSurface,
                maxLines = 1,
                overflow = TextOverflow.Ellipsis
            )
            Text(
                text = secondaryText,
                style = MaterialTheme.typography.labelSmall,
                color = MaterialTheme.colorScheme.onSurfaceVariant,
                maxLines = 2,
                overflow = TextOverflow.Ellipsis
            )
        }
    }
}

/**
 * Inline Coordinated Timing Strip rendered directly inside every Life Chapter card.
 */
@Composable
fun ChapterCoordinatedTimingBlock(
    timing: CoordinatedTimingWindow,
    onOpenTimeLens: () -> Unit,
    modifier: Modifier = Modifier
) {
    val accent = themeAdaptiveAccent(0xFF38BDF8L)
    Surface(
        color = accent.copy(alpha = if (timing.isCurrentlyActive) 0.12f else 0.08f),
        shape = RoundedCornerShape(14.dp),
        modifier = modifier
            .fillMaxWidth()
            .border(
                width = if (timing.isCurrentlyActive) 1.2.dp else 0.8.dp,
                color = accent.copy(alpha = 0.42f),
                shape = RoundedCornerShape(14.dp)
            )
    ) {
        Column(
            modifier = Modifier.padding(12.dp),
            verticalArrangement = Arrangement.spacedBy(6.dp)
        ) {
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.SpaceBetween,
                verticalAlignment = Alignment.CenterVertically
            ) {
                Row(
                    verticalAlignment = Alignment.CenterVertically,
                    horizontalArrangement = Arrangement.spacedBy(6.dp),
                    modifier = Modifier.weight(1f)
                ) {
                    Icon(
                        imageVector = Icons.Default.Schedule,
                        contentDescription = "Active Timing",
                        tint = accent,
                        modifier = Modifier.size(16.dp)
                    )
                    Text(
                        text = timing.badge,
                        style = MaterialTheme.typography.labelSmall,
                        fontWeight = FontWeight.ExtraBold,
                        color = accent
                    )
                }
                Surface(
                    color = accent.copy(alpha = 0.18f),
                    shape = RoundedCornerShape(999.dp),
                    modifier = Modifier.clickable(onClick = onOpenTimeLens)
                ) {
                    Row(
                        modifier = Modifier.padding(horizontal = 8.dp, vertical = 4.dp),
                        verticalAlignment = Alignment.CenterVertically,
                        horizontalArrangement = Arrangement.spacedBy(3.dp)
                    ) {
                        Text(
                            text = "Full Time",
                            style = MaterialTheme.typography.labelSmall,
                            fontWeight = FontWeight.Bold,
                            color = accent
                        )
                        Icon(
                            imageVector = Icons.AutoMirrored.Filled.ArrowForward,
                            contentDescription = "Open Time & Dashas",
                            tint = accent,
                            modifier = Modifier.size(12.dp)
                        )
                    }
                }
            }
            Text(
                text = timing.headline,
                style = MaterialTheme.typography.titleSmall,
                fontWeight = FontWeight.Bold,
                color = MaterialTheme.colorScheme.onSurface
            )
            Text(
                text = timing.timingSummary,
                style = MaterialTheme.typography.bodySmall,
                lineHeight = 20.sp,
                color = MaterialTheme.colorScheme.onSurface.copy(alpha = 0.92f)
            )
        }
    }
}

/**
 * Inline Coordinated Shastra Proof Strip rendered directly inside every Life Chapter card.
 */
@Composable
fun ChapterCoordinatedShastraProofBlock(
    chapterNumber: Int,
    proofs: List<CoordinatedShastraProof>,
    onOpenShastraLens: (Int) -> Unit,
    modifier: Modifier = Modifier
) {
    if (proofs.isEmpty()) return
    var expanded by rememberSaveable("ch_shastra_proof_$chapterNumber") { mutableStateOf(true) }
    val accent = themeAdaptiveAccent(0xFFEC4899L)
    val matchGreen = themeAdaptiveAccent(0xFF10B981L)

    Surface(
        color = accent.copy(alpha = 0.08f),
        shape = RoundedCornerShape(14.dp),
        modifier = modifier
            .fillMaxWidth()
            .border(0.9.dp, accent.copy(alpha = 0.35f), RoundedCornerShape(14.dp))
    ) {
        Column(
            modifier = Modifier.padding(12.dp),
            verticalArrangement = Arrangement.spacedBy(8.dp)
        ) {
            Row(
                modifier = Modifier
                    .fillMaxWidth()
                    .clickable { expanded = !expanded }
                    .testTag("toggle_chapter_shastra_proof_$chapterNumber"),
                horizontalArrangement = Arrangement.SpaceBetween,
                verticalAlignment = Alignment.CenterVertically
            ) {
                Row(
                    verticalAlignment = Alignment.CenterVertically,
                    horizontalArrangement = Arrangement.spacedBy(6.dp),
                    modifier = Modifier.weight(1f)
                ) {
                    Icon(
                        imageVector = Icons.AutoMirrored.Filled.MenuBook,
                        contentDescription = "Matched Shastra Verses",
                        tint = accent,
                        modifier = Modifier.size(16.dp)
                    )
                    Text(
                        text = "CHART-MATCHED SHASTRA PROOF (${proofs.size} Verses)",
                        style = MaterialTheme.typography.labelSmall,
                        fontWeight = FontWeight.ExtraBold,
                        color = accent
                    )
                }
                Icon(
                    imageVector = if (expanded) Icons.Default.ExpandLess else Icons.Default.ExpandMore,
                    contentDescription = if (expanded) "Hide Shastra Proof" else "Show Shastra Proof",
                    tint = accent
                )
            }

            // Always show compact 1-line summary of the first proof even when collapsed
            if (!expanded) {
                val top = proofs.first()
                Text(
                    text = "${top.granthaBadge} (${top.verseReference}): ${top.titleEnglish} — tap to inspect exact match proof",
                    style = MaterialTheme.typography.bodySmall,
                    color = MaterialTheme.colorScheme.onSurfaceVariant,
                    maxLines = 2,
                    overflow = TextOverflow.Ellipsis,
                    modifier = Modifier.clickable { expanded = true }
                )
            }

            AnimatedVisibility(visible = expanded) {
                Column(verticalArrangement = Arrangement.spacedBy(10.dp)) {
                    HorizontalDivider(color = accent.copy(alpha = 0.22f))
                    proofs.forEach { proof ->
                        Surface(
                            color = MaterialTheme.colorScheme.surface.copy(alpha = 0.90f),
                            shape = RoundedCornerShape(12.dp),
                            modifier = Modifier.fillMaxWidth()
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
                                        text = "${proof.granthaBadge} • ${proof.verseReference}",
                                        style = MaterialTheme.typography.labelSmall,
                                        fontWeight = FontWeight.Bold,
                                        color = accent,
                                        modifier = Modifier.weight(1f)
                                    )
                                }
                                Text(
                                    text = proof.titleEnglish,
                                    style = MaterialTheme.typography.labelMedium,
                                    fontWeight = FontWeight.Bold,
                                    color = MaterialTheme.colorScheme.onSurface
                                )
                                Text(
                                    text = "✦ Why It Matches You: ${proof.matchReason}",
                                    style = MaterialTheme.typography.labelSmall,
                                    fontWeight = FontWeight.SemiBold,
                                    color = matchGreen
                                )
                                Text(
                                    text = proof.meaningEnglish,
                                    style = MaterialTheme.typography.bodySmall,
                                    lineHeight = 20.sp,
                                    color = MaterialTheme.colorScheme.onSurfaceVariant
                                )
                            }
                        }
                    }

                    OutlinedButton(
                        onClick = { onOpenShastraLens(proofs.first().granthaModuleNumber) },
                        modifier = Modifier
                            .fillMaxWidth()
                            .heightIn(min = 44.dp)
                    ) {
                        Icon(
                            imageVector = Icons.AutoMirrored.Filled.MenuBook,
                            contentDescription = null,
                            modifier = Modifier.size(16.dp)
                        )
                        Spacer(modifier = Modifier.width(6.dp))
                        Text("Open Full 35 Shastras & Sanskrit/Hindi Verses")
                    }
                }
            }
        }
    }
}

/**
 * Top coordination banner inside the Time & Dashas lens tying the live planetary clock
 * back to the triggered Life Chapters and matched Shastra sources.
 */
@Composable
fun CoordinatedActiveTimeImpactCard(
    snapshot: LiveTripleCoordinationSnapshot,
    onJumpToFirstTriggeredChapter: () -> Unit,
    onOpenShastraLens: () -> Unit,
    modifier: Modifier = Modifier
) {
    val accent = themeAdaptiveAccent(0xFF38BDF8L)
    Card(
        modifier = modifier
            .border(1.dp, accent.copy(alpha = 0.45f), RoundedCornerShape(20.dp))
            .testTag("coordinated_active_time_impact_card"),
        shape = RoundedCornerShape(20.dp),
        colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surface),
        elevation = CardDefaults.cardElevation(defaultElevation = 2.dp)
    ) {
        Column(
            modifier = Modifier
                .fillMaxWidth()
                .padding(14.dp),
            verticalArrangement = Arrangement.spacedBy(8.dp)
        ) {
            Text(
                text = "HOW YOUR ACTIVE TIME COORDINATES WITH YOUR LIFE & SHASTRAS",
                style = MaterialTheme.typography.labelSmall,
                fontWeight = FontWeight.ExtraBold,
                color = accent
            )
            Text(
                text = snapshot.activePeriodLifeHeadline,
                style = MaterialTheme.typography.titleSmall,
                fontWeight = FontWeight.Bold,
                color = MaterialTheme.colorScheme.onSurface
            )
            Text(
                text = snapshot.activePeriodLifeExplanation,
                style = MaterialTheme.typography.bodySmall,
                lineHeight = 20.sp,
                color = MaterialTheme.colorScheme.onSurfaceVariant
            )
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.spacedBy(8.dp)
            ) {
                OutlinedButton(
                    onClick = onJumpToFirstTriggeredChapter,
                    modifier = Modifier
                        .weight(1f)
                        .heightIn(min = 48.dp)
                ) {
                    Icon(Icons.Default.AutoAwesome, contentDescription = null, modifier = Modifier.size(16.dp))
                    Spacer(modifier = Modifier.width(6.dp))
                    Text("Life Chapters")
                }
                OutlinedButton(
                    onClick = onOpenShastraLens,
                    modifier = Modifier
                        .weight(1f)
                        .heightIn(min = 48.dp)
                ) {
                    Icon(Icons.AutoMirrored.Filled.MenuBook, contentDescription = null, modifier = Modifier.size(16.dp))
                    Spacer(modifier = Modifier.width(6.dp))
                    Text("35 Shastras")
                }
            }
        }
    }
}

/**
 * Unified Interactive 35-Grantha Classical Shastra Library (Room SQLite + Sanskrit/Hindi/English
 * + Bookmarks + Strict Chart-Matched Filtering) embedded directly inside the unified Life Insights tab.
 */
@Composable
fun UnifiedInteractiveShastraLibraryCard(
    parsed: ParsedHoroscope,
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
    preselectedModuleNumber: Int = 0,
    modifier: Modifier = Modifier
) {
    var activeClassicalSection by rememberSaveable { mutableStateOf("ALL_SECTIONS") }
    var activeGranthaTab by rememberSaveable(preselectedModuleNumber) {
        mutableStateOf(
            when (preselectedModuleNumber) {
                30 -> "BPHS"
                31 -> "BRIHAT_SAMHITA"
                32 -> "PHALADEEPIKA"
                33 -> "SARAVALI"
                34 -> "JATAKA_PARIJATA"
                35 -> "SARVARTHA_CHINTAMANI"
                36 -> "UTTARA_KALAMRITA"
                37 -> "JATAKA_TATTVA"
                38 -> "HORA_SARA"
                in 39..64 -> CanonicalGranthaSpec.entries.getOrNull(preselectedModuleNumber - 39)?.granthaCode ?: "ALL_GRANTHAS"
                else -> "ALL_GRANTHAS"
            }
        )
    }
    var showRuleEngineSummary by rememberSaveable { mutableStateOf(false) }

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
    val matchedTotalGranthaCount = matchedBphsCount + matchedBrihatSamhitaCount + matchedPhaladeepikaCount +
        matchedSaravaliCount + matchedJatakaParijataCount + matchedSarvarthaCount +
        matchedUttaraKalamritaCount + matchedJatakaTattvaCount + matchedHoraSaraCount +
        matchedDecaCountsByGrantha.values.sum()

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

    val allBookmarked = remember(
        bphsVerses, brihatSamhitaVerses, phaladeepikaVerses, saravaliVerses, jatakaParijataVerses,
        sarvarthaChintamaniVerses, uttaraKalamritaVerses, jatakaTattvaVerses, horaSaraVerses, decaShastraVerses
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

    val laghuRules = remember(parsed) { ShastraRuleAndPredictionEngine.computeLaghuParashariRules(parsed.lagnaRasi) }
    val nadiBhrigu = remember(parsed) { ShastraRuleAndPredictionEngine.computeNadiAndBhriguSynthesis(parsed) }
    val ratnaKarma = remember(parsed) { ShastraRuleAndPredictionEngine.computeRatnaAndKarmaVipakaSynthesis(parsed) }
    val tajikaSummary = remember(parsed) { ShastraRuleAndPredictionEngine.computeTajikaNilakanthiAndHayanaratnaSummary(parsed) }
    val prashnaSummary = remember(parsed) { ShastraRuleAndPredictionEngine.computeClassicalPrashnaTrisphutaSummary(parsed) }

    Column(
        modifier = modifier,
        verticalArrangement = Arrangement.spacedBy(14.dp)
    ) {
        // 1. Unified Bookmarked Shlokas Study Vault
        BookmarkedShlokasVaultCard(
            bookmarkedItems = allBookmarked,
            onAskGoogleAi = null,
            modifier = Modifier.fillMaxWidth()
        )

        // 2. Categorized 6-Section Classical Library Selector & Active Rule Engine Triggers
        val libraryAccent = themeAdaptiveAccent(0xFFEC4899L)
        Surface(
            color = MaterialTheme.colorScheme.surface,
            tonalElevation = 2.dp,
            shape = RoundedCornerShape(18.dp),
            modifier = Modifier
                .fillMaxWidth()
                .border(1.dp, libraryAccent.copy(alpha = 0.42f), RoundedCornerShape(18.dp))
        ) {
            Column(
                modifier = Modifier.padding(14.dp),
                verticalArrangement = Arrangement.spacedBy(10.dp)
            ) {
                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.SpaceBetween,
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    Column(modifier = Modifier.weight(1f)) {
                        Text(
                            text = "35 Canonical Shastra Granthas (#30–#64)",
                            style = MaterialTheme.typography.titleSmall,
                            fontWeight = FontWeight.Bold,
                            color = MaterialTheme.colorScheme.primary
                        )
                        Text(
                            text = "Strictly filtered to your chart • संस्कृत • हिन्दी • English • Bookmarkable",
                            style = MaterialTheme.typography.labelSmall,
                            color = MaterialTheme.colorScheme.onSurfaceVariant
                        )
                    }
                    Surface(
                        color = MaterialTheme.colorScheme.primaryContainer,
                        shape = RoundedCornerShape(50)
                    ) {
                        Text(
                            text = "✦ $matchedTotalGranthaCount MATCHED",
                            style = MaterialTheme.typography.labelSmall,
                            fontWeight = FontWeight.Bold,
                            color = MaterialTheme.colorScheme.onPrimaryContainer,
                            modifier = Modifier.padding(horizontal = 10.dp, vertical = 4.dp)
                        )
                    }
                }

                // Active Rule Engine Trigger Strip
                Surface(
                    color = MaterialTheme.colorScheme.surface.copy(alpha = 0.92f),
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
                                text = "ACTIVE RULE TRIGGERS (${parsed.lagnaRasi.sanskritName} Lagna) — Tap to ${if (showRuleEngineSummary) "Hide" else "View"}",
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
                                lineHeight = 18.sp,
                                color = MaterialTheme.colorScheme.onSurfaceVariant
                            )
                        }
                    }
                }

                // 6-Section Classical Library Category Filter Row (A through F)
                val classicalSections = listOf(
                    "ALL_SECTIONS" to "All 6 Sections (#30–#64)",
                    "SECTION_A" to "A. Hora & Samhita (#30–#38)",
                    "SECTION_B" to "B. Jataka & Sutra (#39–#48)",
                    "SECTION_C" to "C. Muhurta & Vivaha (#49–#52)",
                    "SECTION_D" to "D. Prashna Horary (#53–#55)",
                    "SECTION_E" to "E. Tajika Varshaphal (#56–#57)",
                    "SECTION_F" to "F. Karma, Nadi & Ratna (#58–#64)"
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

                // Specific Grantha Filter Chips
                LazyRow(
                    horizontalArrangement = Arrangement.spacedBy(8.dp),
                    modifier = Modifier.fillMaxWidth()
                ) {
                    val primaryTabs = buildList {
                        add("ALL_GRANTHAS" to "All Matched ($matchedTotalGranthaCount)")
                        if (matchedBphsCount > 0) add("BPHS" to "#30 BPHS ($matchedBphsCount)")
                        if (matchedBrihatSamhitaCount > 0) add("BRIHAT_SAMHITA" to "#31 Brihat Samhita ($matchedBrihatSamhitaCount)")
                        if (matchedPhaladeepikaCount > 0) add("PHALADEEPIKA" to "#32 Phaladipika ($matchedPhaladeepikaCount)")
                        if (matchedSaravaliCount > 0) add("SARAVALI" to "#33 Saravali ($matchedSaravaliCount)")
                        if (matchedJatakaParijataCount > 0) add("JATAKA_PARIJATA" to "#34 Jataka Parijata ($matchedJatakaParijataCount)")
                        if (matchedSarvarthaCount > 0) add("SARVARTHA_CHINTAMANI" to "#35 Sarvartha ($matchedSarvarthaCount)")
                        if (matchedUttaraKalamritaCount > 0) add("UTTARA_KALAMRITA" to "#36 Uttara Kalamrita ($matchedUttaraKalamritaCount)")
                        if (matchedJatakaTattvaCount > 0) add("JATAKA_TATTVA" to "#37 Jataka Tattva ($matchedJatakaTattvaCount)")
                        if (matchedHoraSaraCount > 0) add("HORA_SARA" to "#38 Hora Sara ($matchedHoraSaraCount)")
                    }
                    val decaTabs = CanonicalGranthaSpec.entries.mapIndexedNotNull { idx, spec ->
                        val count = matchedDecaCountsByGrantha[spec.granthaCode] ?: 0
                        if (count > 0) spec.granthaCode to "#${idx + 39} ${spec.tabTitle} ($count)" else null
                    }
                    items(primaryTabs + decaTabs) { (code, label) ->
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
                            modifier = Modifier.testTag("unified_grantha_tab_${code.lowercase()}")
                        )
                    }
                }
            }
        }

        // 3. Interactive Trilingual Room Grantha Explorer Cards (Strictly Matched + Bookmarkable)
        val showSectionA = activeClassicalSection == "ALL_SECTIONS" || activeClassicalSection == "SECTION_A"

        if (matchedBphsCount > 0 && ((activeGranthaTab == "ALL_GRANTHAS" && showSectionA) || activeGranthaTab == "BPHS")) {
            BphsGranthaExplorerCard(
                verses = bphsVerses,
                parsed = parsed,
                onToggleBookmark = onToggleBphsBookmark,
                onAskGoogleAi = null,
                modifier = Modifier.fillMaxWidth()
            )
        }
        if (matchedBrihatSamhitaCount > 0 && ((activeGranthaTab == "ALL_GRANTHAS" && showSectionA) || activeGranthaTab == "BRIHAT_SAMHITA")) {
            BrihatSamhitaExplorerCard(
                verses = brihatSamhitaVerses,
                parsed = parsed,
                onToggleBookmark = onToggleBrihatSamhitaBookmark,
                onAskGoogleAi = null,
                modifier = Modifier.fillMaxWidth()
            )
        }
        if (matchedPhaladeepikaCount > 0 && ((activeGranthaTab == "ALL_GRANTHAS" && showSectionA) || activeGranthaTab == "PHALADEEPIKA")) {
            PhaladeepikaExplorerCard(
                verses = phaladeepikaVerses,
                parsed = parsed,
                onToggleBookmark = onTogglePhaladeepikaBookmark,
                onAskGoogleAi = null,
                modifier = Modifier.fillMaxWidth()
            )
        }
        if (matchedSaravaliCount > 0 && ((activeGranthaTab == "ALL_GRANTHAS" && showSectionA) || activeGranthaTab == "SARAVALI")) {
            SaravaliExplorerCard(
                verses = saravaliVerses,
                parsed = parsed,
                onToggleBookmark = onToggleSaravaliBookmark,
                onAskGoogleAi = null,
                modifier = Modifier.fillMaxWidth()
            )
        }
        if (matchedJatakaParijataCount > 0 && ((activeGranthaTab == "ALL_GRANTHAS" && showSectionA) || activeGranthaTab == "JATAKA_PARIJATA")) {
            JatakaParijataExplorerCard(
                verses = jatakaParijataVerses,
                parsed = parsed,
                onToggleBookmark = onToggleJatakaParijataBookmark,
                onAskGoogleAi = null,
                modifier = Modifier.fillMaxWidth()
            )
        }
        if (matchedSarvarthaCount > 0 && ((activeGranthaTab == "ALL_GRANTHAS" && showSectionA) || activeGranthaTab == "SARVARTHA_CHINTAMANI")) {
            SarvarthaChintamaniExplorerCard(
                verses = sarvarthaChintamaniVerses,
                parsed = parsed,
                onToggleBookmark = onToggleSarvarthaChintamaniBookmark,
                onAskGoogleAi = null,
                modifier = Modifier.fillMaxWidth()
            )
        }
        if (matchedUttaraKalamritaCount > 0 && ((activeGranthaTab == "ALL_GRANTHAS" && showSectionA) || activeGranthaTab == "UTTARA_KALAMRITA")) {
            UttaraKalamritaExplorerCard(
                verses = uttaraKalamritaVerses,
                parsed = parsed,
                onToggleBookmark = onToggleUttaraKalamritaBookmark,
                onAskGoogleAi = null,
                modifier = Modifier.fillMaxWidth()
            )
        }
        if (matchedJatakaTattvaCount > 0 && ((activeGranthaTab == "ALL_GRANTHAS" && showSectionA) || activeGranthaTab == "JATAKA_TATTVA")) {
            JatakaTattvaExplorerCard(
                verses = jatakaTattvaVerses,
                parsed = parsed,
                onToggleBookmark = onToggleJatakaTattvaBookmark,
                onAskGoogleAi = null,
                modifier = Modifier.fillMaxWidth()
            )
        }
        if (matchedHoraSaraCount > 0 && ((activeGranthaTab == "ALL_GRANTHAS" && showSectionA) || activeGranthaTab == "HORA_SARA")) {
            HoraSaraExplorerCard(
                verses = horaSaraVerses,
                parsed = parsed,
                onToggleBookmark = onToggleHoraSaraBookmark,
                onAskGoogleAi = null,
                modifier = Modifier.fillMaxWidth()
            )
        }

        CanonicalGranthaSpec.entries.forEach { spec ->
            val specMatchedCount = matchedDecaCountsByGrantha[spec.granthaCode] ?: 0
            val matchesClassicalSection = when (activeClassicalSection) {
                "ALL_SECTIONS" -> true
                "SECTION_B" -> spec.granthaOrder in 1..10
                "SECTION_C" -> spec.granthaOrder in 11..14
                "SECTION_D" -> spec.granthaOrder in 15..17
                "SECTION_E" -> spec.granthaOrder in 18..19
                "SECTION_F" -> spec.granthaOrder in 20..26
                else -> false
            }
            if (specMatchedCount > 0 && ((activeGranthaTab == "ALL_GRANTHAS" && matchesClassicalSection) || activeGranthaTab == spec.granthaCode)) {
                CanonicalShastraExplorerCard(
                    granthaSpec = spec,
                    verses = decaShastraVerses,
                    parsed = parsed,
                    onToggleBookmark = onToggleDecaShastraBookmark,
                    onAskGoogleAi = null,
                    modifier = Modifier.fillMaxWidth()
                )
            }
        }
    }
}
