package com.example.ui.library

import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.layout.Arrangement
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
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Clear
import androidx.compose.material.icons.filled.ReportProblem
import androidx.compose.material.icons.filled.Search
import androidx.compose.material3.FilterChip
import androidx.compose.material3.FilterChipDefaults
import androidx.compose.material3.HorizontalDivider
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Surface
import androidx.compose.material3.Switch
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
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import com.example.data.interpretation.InterpretationTopic
import com.example.data.library.ClassicalBookId
import com.example.data.library.ClassicalKnowledgeLibrary
import com.example.ui.designsystem.AvHoraAnalyticalCard
import com.example.ui.designsystem.AvHoraSecondaryButton
import com.example.ui.designsystem.AvHoraStatusBadge
import com.example.ui.designsystem.AvHoraTheme
import com.example.ui.designsystem.AvHoraTone
import com.example.ui.designsystem.LocalAvHoraViewportClass
import com.example.ui.viewmodel.HoroscopeUiState

/**
 * AV-HORA — PHASE 7: SEARCHABLE CLASSICAL ASTROLOGY KNOWLEDGE LIBRARY.
 *
 * Prioritizes:
 * 1. Phaladeepika
 * 2. Brihat Parashara Hora Shastra (BPHS)
 * 3. Brihat Jataka (explicitly declares No Verified Source Loaded — never fabricates verses)
 * 4. Saravali
 * 5. Jataka Parijata
 * 6. Uttara Kalamrita
 *
 * Supports citation deep-linking ([requestedCitationId]) from Phase 6 Evidence Panels
 * and live 6-step birth-chart application against the active [HoroscopeUiState].
 */
@OptIn(ExperimentalLayoutApi::class)
@Composable
fun AvHoraClassicalLibraryScreen(
    horoscopeUiState: HoroscopeUiState,
    requestedCitationId: String? = null,
    onConsumeRequestedCitationId: () -> Unit = {},
    modifier: Modifier = Modifier
) {
    val viewport = LocalAvHoraViewportClass.current
    val c = AvHoraTheme.colors
    val parsed = (horoscopeUiState as? HoroscopeUiState.Success)?.data

    var searchQuery by rememberSaveable { mutableStateOf("") }
    var selectedBookName by rememberSaveable { mutableStateOf<String?>(null) }
    var selectedTopicName by rememberSaveable { mutableStateOf<String?>(null) }
    var onlyChartMatched by rememberSaveable { mutableStateOf(false) }
    var focusedCitationId by rememberSaveable { mutableStateOf<String?>(null) }

    LaunchedEffect(requestedCitationId) {
        if (!requestedCitationId.isNullOrBlank()) {
            val found = ClassicalKnowledgeLibrary.getByCitationId(requestedCitationId)
            if (found != null) {
                focusedCitationId = found.citationId
                searchQuery = found.citationId
                selectedBookName = found.bookId.name
                selectedTopicName = null
                onlyChartMatched = false
            }
            onConsumeRequestedCitationId()
        }
    }

    val selectedBook = selectedBookName?.let { runCatching { ClassicalBookId.valueOf(it) }.getOrNull() }
    val selectedTopic = selectedTopicName?.let { runCatching { InterpretationTopic.valueOf(it) }.getOrNull() }
    val bookSummaries = remember { ClassicalKnowledgeLibrary.getBookSummaries() }

    val filteredRecords = remember(searchQuery, selectedBook, selectedTopic, onlyChartMatched, parsed) {
        ClassicalKnowledgeLibrary.search(
            query = searchQuery,
            bookFilter = selectedBook,
            topicFilter = selectedTopic,
            onlyChartMatched = onlyChartMatched,
            parsed = parsed
        )
    }

    LazyColumn(
        modifier = modifier
            .fillMaxSize()
            .testTag("av_hora_classical_library_screen"),
        contentPadding = PaddingValues(viewport.horizontalScreenPadding),
        verticalArrangement = Arrangement.spacedBy(AvHoraTheme.spacing.md)
    ) {
        // 1. Editorial Header & Textual Integrity Disclosure
        item(key = "library_header") {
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
                    verticalArrangement = Arrangement.spacedBy(8.dp)
                ) {
                    Text(
                        text = "AV-HORA · PHASE 7 CLASSICAL ASTROLOGY KNOWLEDGE LIBRARY",
                        style = AvHoraTheme.typography.inscriptionOverline,
                        color = c.gold
                    )
                    Text(
                        text = "Searchable Shastra Research Archive",
                        style = AvHoraTheme.typography.editorialDisplay,
                        color = c.inkPrimary
                    )
                    Text(
                        text = "Indexes available local extracts for Phaladeepika, BPHS, Saravali, Jataka Parijata, and Uttara Kalamrita with full provenance transparency. Brihat Jataka is honestly flagged as having no verified primary source loaded yet. Traditional textual extracts are strictly separated from modern commentary.",
                        style = AvHoraTheme.typography.bodyCompact,
                        color = c.inkSecondary
                    )
                    FlowRow(
                        horizontalArrangement = Arrangement.spacedBy(6.dp),
                        verticalArrangement = Arrangement.spacedBy(6.dp)
                    ) {
                        AvHoraStatusBadge(
                            text = "${ClassicalKnowledgeLibrary.allRecords().size} Indexed Records",
                            tone = AvHoraTone.GOLD
                        )
                        AvHoraStatusBadge(
                            text = "5 of 6 Priority Texts Loaded",
                            tone = AvHoraTone.POSITIVE
                        )
                        AvHoraStatusBadge(
                            text = "Brihat Jataka: No Verified Source",
                            tone = AvHoraTone.WARNING
                        )
                        AvHoraStatusBadge(
                            text = if (parsed != null) "6-Step Live Chart Mode Ready" else "Browse Mode (No Chart Loaded)",
                            tone = if (parsed != null) AvHoraTone.POSITIVE else AvHoraTone.NEUTRAL
                        )
                    }
                }
            }
        }

        // 2. Prioritized 6-Treatise Coverage Shelf
        item(key = "library_book_shelf") {
            ClassicalBookShelfCard(
                summaries = bookSummaries,
                selectedBookCode = selectedBook?.shortCode,
                onSelectBook = { summary ->
                    selectedBookName = if (selectedBook == summary.bookId) null else summary.bookId.name
                    focusedCitationId = null
                }
            )
        }

        // 3. Search & Filter Control Panel
        item(key = "library_search_panel") {
            AvHoraAnalyticalCard(
                overline = "RESEARCH FILTER & CITATION LOOKUP",
                title = "Search Classical Rules (${filteredRecords.size} Shown)",
                leadingIcon = Icons.Default.Search,
                testTag = "library_search_card"
            ) {
                OutlinedTextField(
                    value = searchQuery,
                    onValueChange = {
                        searchQuery = it
                        focusedCitationId = null
                    },
                    label = { Text("Search Citation ID, Sanskrit, IAST, chapter, yoga, or topic…") },
                    trailingIcon = {
                        if (searchQuery.isNotBlank()) {
                            IconButton(onClick = {
                                searchQuery = ""
                                focusedCitationId = null
                            }) {
                                Icon(Icons.Default.Clear, contentDescription = "Clear search")
                            }
                        }
                    },
                    modifier = Modifier
                        .fillMaxWidth()
                        .testTag("library_search_input")
                )

                Text(
                    text = "FILTER BY PRIORITIZED TREATISE",
                    style = AvHoraTheme.typography.inscriptionOverline,
                    color = c.bronze
                )
                FlowRow(
                    horizontalArrangement = Arrangement.spacedBy(6.dp),
                    verticalArrangement = Arrangement.spacedBy(6.dp)
                ) {
                    FilterChip(
                        selected = selectedBook == null,
                        onClick = { selectedBookName = null },
                        label = { Text("All 6 Treatises", style = AvHoraTheme.typography.caption) },
                        colors = FilterChipDefaults.filterChipColors(selectedContainerColor = c.goldContainer),
                        modifier = Modifier.testTag("library_filter_book_ALL")
                    )
                    ClassicalBookId.entries.sortedBy { it.priorityRank }.forEach { book ->
                        val isSel = selectedBook == book
                        FilterChip(
                            selected = isSel,
                            onClick = { selectedBookName = if (isSel) null else book.name },
                            label = {
                                Text(
                                    text = book.titleEnglish,
                                    style = AvHoraTheme.typography.caption,
                                    fontWeight = if (isSel) FontWeight.Bold else FontWeight.Normal
                                )
                            },
                            colors = FilterChipDefaults.filterChipColors(selectedContainerColor = c.goldContainer),
                            modifier = Modifier.testTag("library_filter_book_${book.shortCode}")
                        )
                    }
                }

                HorizontalDivider(color = c.borderSubtle, thickness = AvHoraTheme.borders.hairline)

                Text(
                    text = "FILTER BY INTERPRETATION DOMAIN",
                    style = AvHoraTheme.typography.inscriptionOverline,
                    color = c.bronze
                )
                FlowRow(
                    horizontalArrangement = Arrangement.spacedBy(6.dp),
                    verticalArrangement = Arrangement.spacedBy(6.dp)
                ) {
                    FilterChip(
                        selected = selectedTopic == null,
                        onClick = { selectedTopicName = null },
                        label = { Text("All Topics", style = AvHoraTheme.typography.caption) },
                        colors = FilterChipDefaults.filterChipColors(selectedContainerColor = c.goldContainer)
                    )
                    InterpretationTopic.entries
                        .filter { it != InterpretationTopic.CUSTOM_INQUIRY }
                        .forEach { topic ->
                            val isSel = selectedTopic == topic
                            FilterChip(
                                selected = isSel,
                                onClick = { selectedTopicName = if (isSel) null else topic.name },
                                label = { Text(topic.title, style = AvHoraTheme.typography.caption) },
                                colors = FilterChipDefaults.filterChipColors(selectedContainerColor = c.goldContainer)
                            )
                        }
                }

                if (parsed != null) {
                    HorizontalDivider(color = c.borderSubtle, thickness = AvHoraTheme.borders.hairline)
                    Row(
                        modifier = Modifier.fillMaxWidth(),
                        horizontalArrangement = Arrangement.SpaceBetween,
                        verticalAlignment = Alignment.CenterVertically
                    ) {
                        Column(modifier = Modifier.weight(1f)) {
                            Text(
                                text = "Show Only Active Chart-Matched Rules",
                                style = AvHoraTheme.typography.cardTitle,
                                color = c.inkPrimary
                            )
                            Text(
                                text = "Filter to rules triggered in ${parsed.request.place} (${parsed.lagnaRasi.sanskritName} Lagna).",
                                style = AvHoraTheme.typography.caption,
                                color = c.inkSecondary
                            )
                        }
                        Switch(
                            checked = onlyChartMatched,
                            onCheckedChange = { onlyChartMatched = it },
                            modifier = Modifier.testTag("library_chart_matched_toggle")
                        )
                    }
                }
            }
        }

        // 4. Explicit Honest Notice for Brihat Jataka (No Verified Source Available)
        if (selectedBook == ClassicalBookId.BRIHAT_JATAKA) {
            val bjSummary = bookSummaries.first { it.bookId == ClassicalBookId.BRIHAT_JATAKA }
            item(key = "library_brihat_jataka_unavailable") {
                AvHoraAnalyticalCard(
                    overline = "TEXTUAL INTEGRITY NOTICE · PRIORITY #3",
                    title = "Brihat Jataka (बृहज्जातकम्) — No Verified Source Available",
                    subtitle = "Acharya Varahamihira",
                    badgeText = "NO VERIFIED SOURCE",
                    badgeTone = AvHoraTone.WARNING,
                    leadingIcon = Icons.Default.ReportProblem,
                    highlighted = true,
                    testTag = "library_brihat_jataka_notice"
                ) {
                    Text(
                        text = bjSummary.unavailabilityNotice.orEmpty(),
                        style = AvHoraTheme.typography.body,
                        color = c.inkPrimary
                    )
                    Text(
                        text = "What is needed to verify Brihat Jataka: A vetted Sanskrit moola text (e.g., Bhattotpala commentary edition) with chapter/shloka numbering, named translator, and page provenance.",
                        style = AvHoraTheme.typography.bodyCompact,
                        color = c.inkSecondary
                    )
                    AvHoraSecondaryButton(
                        text = "View All Available Treatises",
                        onClick = { selectedBookName = null }
                    )
                }
            }
        } else if (filteredRecords.isEmpty()) {
            item(key = "library_empty_results") {
                AvHoraAnalyticalCard(
                    overline = "SEARCH RESULTS",
                    title = "No Matching Classical Records",
                    subtitle = "Try clearing filters or searching by treatise name, Sanskrit keyword, chapter number, or Citation ID (e.g., CIT-PD-01)."
                ) {
                    AvHoraSecondaryButton(
                        text = "Reset Library Filters",
                        onClick = {
                            searchQuery = ""
                            selectedBookName = null
                            selectedTopicName = null
                            onlyChartMatched = false
                        }
                    )
                }
            }
        } else {
            items(
                count = filteredRecords.size,
                key = { idx -> filteredRecords[idx].citationId }
            ) { idx ->
                val record = filteredRecords[idx]
                val applicationReport = remember(record.citationId, parsed) {
                    parsed?.let { ClassicalKnowledgeLibrary.applyVerseToChart(record, it) }
                }
                ClassicalVerseBibliographicCard(
                    record = record,
                    applicationReport = applicationReport,
                    initiallyExpanded = focusedCitationId == record.citationId
                )
            }
        }

        item(key = "library_bottom_spacer") {
            Spacer(modifier = Modifier.height(16.dp))
        }
    }
}
