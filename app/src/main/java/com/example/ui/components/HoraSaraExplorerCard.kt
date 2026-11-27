package com.example.ui.components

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
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.lazy.LazyRow
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.AutoAwesome
import androidx.compose.material.icons.filled.Bookmark
import androidx.compose.material.icons.filled.BookmarkBorder
import androidx.compose.material.icons.filled.Clear
import androidx.compose.material.icons.filled.ExpandLess
import androidx.compose.material.icons.filled.ExpandMore
import androidx.compose.material.icons.automirrored.filled.MenuBook
import androidx.compose.material.icons.filled.Search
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
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateMapOf
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.saveable.rememberSaveable
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.text.font.FontStyle
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.unit.dp
import com.example.data.local.HoraSaraShlokaEntity
import com.example.data.model.BphsLanguageFilter
import com.example.data.model.HoraSaraCanonicalCorpus
import com.example.data.model.HoraSaraDomainFilter
import com.example.data.model.ParsedHoroscope
import com.example.data.model.ShastraChartMatchEvaluator
import com.example.ui.theme.JetBrainsMonoFontFamily

@OptIn(ExperimentalLayoutApi::class)
@Composable
fun HoraSaraExplorerCard(
    verses: List<HoraSaraShlokaEntity>,
    parsed: ParsedHoroscope,
    onToggleBookmark: (Long, Boolean) -> Unit,
    onAskGoogleAi: ((String, String) -> Unit)? = null,
    modifier: Modifier = Modifier
) {
    var selectedLanguage by rememberSaveable { mutableStateOf(BphsLanguageFilter.ALL_TRILINGUAL) }
    var selectedDomainCode by rememberSaveable { mutableStateOf(HoraSaraDomainFilter.ALL.code) }
    var selectedSkandhaFilter by rememberSaveable { mutableStateOf("ALL") }
    var onlyBookmarked by rememberSaveable { mutableStateOf(false) }
    var searchQuery by rememberSaveable { mutableStateOf("") }
    val expandedVerseIds = remember { mutableStateMapOf<Long, Boolean>() }

    val selectedDomain = HoraSaraDomainFilter.entries.firstOrNull { it.code == selectedDomainCode }
        ?: HoraSaraDomainFilter.ALL

    val chartMatchedVerses = remember(verses, parsed) {
        verses.filter { v ->
            ShastraChartMatchEvaluator.evaluate(
                chartRuleKey = v.chartRuleKey,
                verseRef = v.verseReference,
                titleEnglish = v.titleEnglish,
                parsed = parsed
            ).isMatched
        }
    }

    val filteredVerses = remember(
        chartMatchedVerses,
        selectedDomainCode,
        selectedSkandhaFilter,
        onlyBookmarked,
        searchQuery
    ) {
        chartMatchedVerses.filter { v ->
            val matchesDomain = selectedDomainCode == HoraSaraDomainFilter.ALL.code ||
                v.domainCategory == selectedDomainCode
            val matchesSkandha = selectedSkandhaFilter == "ALL" || v.skandhaCode == selectedSkandhaFilter
            val matchesBookmark = !onlyBookmarked || v.isBookmarked
            val matchesSearch = if (searchQuery.isBlank()) {
                true
            } else {
                val q = searchQuery.trim().lowercase()
                v.titleSanskrit.lowercase().contains(q) ||
                    v.titleHindi.lowercase().contains(q) ||
                    v.titleEnglish.lowercase().contains(q) ||
                    v.shlokaSanskrit.lowercase().contains(q) ||
                    v.arthHindi.lowercase().contains(q) ||
                    v.meaningEnglish.lowercase().contains(q) ||
                    v.verseReference.lowercase().contains(q)
            }
            matchesDomain && matchesSkandha && matchesBookmark && matchesSearch
        }
    }

    Card(
        modifier = modifier
            .fillMaxWidth()
            .border(
                width = 1.4.dp,
                brush = Brush.horizontalGradient(
                    colors = listOf(
                        MaterialTheme.colorScheme.primary.copy(alpha = 0.85f),
                        MaterialTheme.colorScheme.secondary.copy(alpha = 0.7f)
                    )
                ),
                shape = RoundedCornerShape(22.dp)
            )
            .testTag("hora_sara_explorer_card"),
        shape = RoundedCornerShape(22.dp),
        colors = CardDefaults.cardColors(
            containerColor = MaterialTheme.colorScheme.surfaceVariant.copy(alpha = 0.94f)
        )
    ) {
        Column(
            modifier = Modifier
                .fillMaxWidth()
                .padding(16.dp),
            verticalArrangement = Arrangement.spacedBy(12.dp)
        ) {
            // 1. Canonical Header Banner
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.SpaceBetween,
                verticalAlignment = Alignment.CenterVertically
            ) {
                Row(
                    verticalAlignment = Alignment.CenterVertically,
                    horizontalArrangement = Arrangement.spacedBy(10.dp),
                    modifier = Modifier.weight(1f)
                ) {
                    Surface(
                        color = MaterialTheme.colorScheme.primaryContainer,
                        shape = CircleShape,
                        modifier = Modifier.size(42.dp)
                    ) {
                        Box(contentAlignment = Alignment.Center) {
                            Icon(
                                imageVector = Icons.AutoMirrored.Filled.MenuBook,
                                contentDescription = "Hora Sara Shastra",
                                tint = MaterialTheme.colorScheme.primary,
                                modifier = Modifier.size(22.dp)
                            )
                        }
                    }
                    Column {
                        Text(
                            text = "पृथुयशस्-प्रणीतः होरासारः • Hora Sara Shastra",
                            style = MaterialTheme.typography.titleMedium,
                            fontWeight = FontWeight.Bold,
                            color = MaterialTheme.colorScheme.primary
                        )
                        Text(
                            text = "Acharya Prithuyashas (Son of Varahamihira) • All 32 Adhyayas in संस्कृत • हिन्दी • English (Room SQLite DB)",
                            style = MaterialTheme.typography.labelSmall,
                            color = MaterialTheme.colorScheme.onSurfaceVariant
                        )
                    }
                }

                Surface(
                    color = MaterialTheme.colorScheme.secondaryContainer,
                    shape = RoundedCornerShape(50)
                ) {
                    Text(
                        text = "${filteredVerses.size}/${chartMatchedVerses.size} Matched",
                        style = MaterialTheme.typography.labelSmall,
                        fontWeight = FontWeight.Bold,
                        color = MaterialTheme.colorScheme.onSecondaryContainer,
                        modifier = Modifier.padding(horizontal = 10.dp, vertical = 5.dp)
                    )
                }
            }

            // 2. Language Switcher Bar (Sanskrit + Hindi + English)
            Surface(
                color = MaterialTheme.colorScheme.surface.copy(alpha = 0.88f),
                shape = RoundedCornerShape(14.dp),
                modifier = Modifier.fillMaxWidth()
            ) {
                Column(
                    modifier = Modifier.padding(10.dp),
                    verticalArrangement = Arrangement.spacedBy(8.dp)
                ) {
                    Row(
                        modifier = Modifier.fillMaxWidth(),
                        horizontalArrangement = Arrangement.SpaceBetween,
                        verticalAlignment = Alignment.CenterVertically
                    ) {
                        Text(
                            text = "शास्त्र भाषा चयन • Select Script / Language Version:",
                            style = MaterialTheme.typography.labelMedium,
                            fontWeight = FontWeight.SemiBold,
                            color = MaterialTheme.colorScheme.primary
                        )
                        FilterChip(
                            selected = onlyBookmarked,
                            onClick = { onlyBookmarked = !onlyBookmarked },
                            label = {
                                Text(
                                    text = if (onlyBookmarked) "★ Bookmarked" else "☆ Bookmarks",
                                    style = MaterialTheme.typography.labelSmall
                                )
                            },
                            modifier = Modifier.testTag("hora_sara_bookmark_filter_chip")
                        )
                    }

                    LazyRow(
                        horizontalArrangement = Arrangement.spacedBy(8.dp),
                        modifier = Modifier.fillMaxWidth()
                    ) {
                        items(BphsLanguageFilter.entries) { lang ->
                            val isSelected = selectedLanguage == lang
                            FilterChip(
                                selected = isSelected,
                                onClick = { selectedLanguage = lang },
                                label = {
                                    Text(
                                        text = lang.chipLabel,
                                        style = MaterialTheme.typography.labelSmall,
                                        fontWeight = if (isSelected) FontWeight.Bold else FontWeight.Normal
                                    )
                                },
                                colors = FilterChipDefaults.filterChipColors(
                                    selectedContainerColor = MaterialTheme.colorScheme.primary,
                                    selectedLabelColor = MaterialTheme.colorScheme.onPrimary
                                ),
                                modifier = Modifier.testTag("hora_sara_lang_chip_${lang.name.lowercase()}")
                            )
                        }
                    }

                    // Skandha (3-Part Division) Filter Row
                    LazyRow(
                        horizontalArrangement = Arrangement.spacedBy(8.dp),
                        modifier = Modifier.fillMaxWidth()
                    ) {
                        val skandhaItems = listOf(
                            "ALL" to "सम्पूर्ण होरासारः (Matched ${chartMatchedVerses.size})",
                            "RASI_AYURDAYA_ARISTHA" to "I. राशि-सूतिका-आयुर्दायः (Adh. 1–5)",
                            "GRAHA_BHAVA_PHALA" to "II. सप्तग्रह-भाव-युतिः (Adh. 6–18)",
                            "CHANDRA_RAJAYOGA_NAKSHATRA_STRI" to "III. चन्द्र-राजयोग-नक्षत्र-कर्मजीवः (Adh. 19–32)"
                        )
                        items(skandhaItems) { (code, label) ->
                            val isSelected = selectedSkandhaFilter == code
                            FilterChip(
                                selected = isSelected,
                                onClick = { selectedSkandhaFilter = code },
                                label = {
                                    Text(
                                        text = label,
                                        style = MaterialTheme.typography.labelSmall
                                    )
                                },
                                colors = FilterChipDefaults.filterChipColors(
                                    selectedContainerColor = MaterialTheme.colorScheme.secondaryContainer,
                                    selectedLabelColor = MaterialTheme.colorScheme.onSecondaryContainer
                                ),
                                modifier = Modifier.testTag("hora_sara_skandha_chip_${code.lowercase()}")
                            )
                        }
                    }
                }
            }

            // 3. Domain Category Filter Chips
            LazyRow(
                horizontalArrangement = Arrangement.spacedBy(8.dp),
                contentPadding = PaddingValues(horizontal = 2.dp),
                modifier = Modifier.fillMaxWidth()
            ) {
                items(HoraSaraDomainFilter.entries) { domain ->
                    val isSelected = selectedDomain == domain
                    val chipText = when (selectedLanguage) {
                        BphsLanguageFilter.SANSKRIT -> domain.labelSanskrit
                        BphsLanguageFilter.HINDI -> domain.labelHindi
                        BphsLanguageFilter.ENGLISH -> domain.labelEnglish
                        BphsLanguageFilter.ALL_TRILINGUAL -> "${domain.labelSanskrit} • ${domain.labelEnglish}"
                    }
                    FilterChip(
                        selected = isSelected,
                        onClick = { selectedDomainCode = domain.code },
                        label = {
                            Text(
                                text = chipText,
                                style = MaterialTheme.typography.labelSmall
                            )
                        },
                        modifier = Modifier.testTag("hora_sara_domain_chip_${domain.code.lowercase()}")
                    )
                }
            }

            // 4. Search Bar across Sanskrit, Hindi & English
            OutlinedTextField(
                value = searchQuery,
                onValueChange = { searchQuery = it },
                label = {
                    Text("Search Hora Sara Shlokas (संस्कृत / हिन्दी / English, e.g., Adhi-Yoga, Karma-Jiva, Jeeva-Sarma, Trimshamsa)…")
                },
                leadingIcon = {
                    Icon(
                        imageVector = Icons.Default.Search,
                        contentDescription = "Search Hora Sara"
                    )
                },
                trailingIcon = {
                    if (searchQuery.isNotBlank()) {
                        IconButton(onClick = { searchQuery = "" }) {
                            Icon(
                                imageVector = Icons.Default.Clear,
                                contentDescription = "Clear Search"
                            )
                        }
                    }
                },
                singleLine = true,
                modifier = Modifier
                    .fillMaxWidth()
                    .testTag("hora_sara_search_input")
            )

            // 5. Verse Cards List
            if (filteredVerses.isEmpty()) {
                Surface(
                    color = MaterialTheme.colorScheme.surface,
                    shape = RoundedCornerShape(14.dp),
                    modifier = Modifier.fillMaxWidth()
                ) {
                    Text(
                        text = "No Hora Sara Adhyayas match your current filter. Tap 'All 32 Adhyayas' or clear the search query.",
                        style = MaterialTheme.typography.bodySmall,
                        color = MaterialTheme.colorScheme.onSurfaceVariant,
                        modifier = Modifier.padding(16.dp)
                    )
                }
            } else {
                Column(
                    verticalArrangement = Arrangement.spacedBy(10.dp),
                    modifier = Modifier.fillMaxWidth()
                ) {
                    filteredVerses.forEach { verse ->
                        val isExpanded = expandedVerseIds[verse.id] ?: false
                        val liveVerdict = remember(verse, parsed) {
                            HoraSaraCanonicalCorpus.evaluateVerseForChart(verse, parsed)
                        }
                        val matchEvaluation = remember(verse, parsed) {
                            ShastraChartMatchEvaluator.evaluate(
                                chartRuleKey = verse.chartRuleKey,
                                verseRef = verse.verseReference,
                                titleEnglish = verse.titleEnglish,
                                parsed = parsed
                            )
                        }

                        HoraSaraVerseItemCard(
                            verse = verse,
                            languageFilter = selectedLanguage,
                            liveVerdict = liveVerdict,
                            matchReason = matchEvaluation.matchReason,
                            isExpanded = isExpanded,
                            onToggleExpand = {
                                expandedVerseIds[verse.id] = !isExpanded
                            },
                            onToggleBookmark = {
                                onToggleBookmark(verse.id, !verse.isBookmarked)
                            },
                            onAskGoogleAi = onAskGoogleAi
                        )
                    }
                }
            }
        }
    }
}

@OptIn(ExperimentalLayoutApi::class)
@Composable
private fun HoraSaraVerseItemCard(
    verse: HoraSaraShlokaEntity,
    languageFilter: BphsLanguageFilter,
    liveVerdict: com.example.data.model.BphsLiveChartApplication,
    matchReason: String,
    isExpanded: Boolean,
    onToggleExpand: () -> Unit,
    onToggleBookmark: () -> Unit,
    onAskGoogleAi: ((String, String) -> Unit)?
) {
    Surface(
        color = MaterialTheme.colorScheme.surface,
        shape = RoundedCornerShape(16.dp),
        modifier = Modifier
            .fillMaxWidth()
            .border(
                width = 1.dp,
                color = MaterialTheme.colorScheme.primary.copy(alpha = 0.35f),
                shape = RoundedCornerShape(16.dp)
            )
            .testTag("hora_sara_verse_card_${verse.chapterNumber}")
    ) {
        Column(
            modifier = Modifier
                .fillMaxWidth()
                .padding(14.dp),
            verticalArrangement = Arrangement.spacedBy(10.dp)
        ) {
            // Header Row
            Row(
                modifier = Modifier
                    .fillMaxWidth()
                    .clickable(onClick = onToggleExpand),
                horizontalArrangement = Arrangement.SpaceBetween,
                verticalAlignment = Alignment.Top
            ) {
                Column(
                    modifier = Modifier.weight(1f),
                    verticalArrangement = Arrangement.spacedBy(4.dp)
                ) {
                    FlowRow(
                        horizontalArrangement = Arrangement.spacedBy(6.dp),
                        verticalArrangement = Arrangement.spacedBy(4.dp)
                    ) {
                        Surface(
                            color = MaterialTheme.colorScheme.primaryContainer,
                            shape = RoundedCornerShape(6.dp)
                        ) {
                            Text(
                                text = verse.verseReference,
                                style = MaterialTheme.typography.labelSmall,
                                fontFamily = JetBrainsMonoFontFamily,
                                fontWeight = FontWeight.Bold,
                                color = MaterialTheme.colorScheme.onPrimaryContainer,
                                modifier = Modifier.padding(horizontal = 8.dp, vertical = 3.dp)
                            )
                        }
                        Surface(
                            color = MaterialTheme.colorScheme.tertiaryContainer,
                            shape = RoundedCornerShape(6.dp)
                        ) {
                            Text(
                                text = "✦ $matchReason",
                                style = MaterialTheme.typography.labelSmall,
                                fontWeight = FontWeight.SemiBold,
                                color = MaterialTheme.colorScheme.onTertiaryContainer,
                                modifier = Modifier.padding(horizontal = 8.dp, vertical = 3.dp)
                            )
                        }
                    }

                    val primaryTitle = when (languageFilter) {
                        BphsLanguageFilter.SANSKRIT -> verse.titleSanskrit
                        BphsLanguageFilter.HINDI -> verse.titleHindi
                        BphsLanguageFilter.ENGLISH -> verse.titleEnglish
                        BphsLanguageFilter.ALL_TRILINGUAL -> verse.titleSanskrit
                    }
                    Text(
                        text = primaryTitle,
                        style = MaterialTheme.typography.titleSmall,
                        fontWeight = FontWeight.Bold,
                        color = MaterialTheme.colorScheme.primary
                    )

                    if (languageFilter == BphsLanguageFilter.ALL_TRILINGUAL) {
                        Text(
                            text = "${verse.titleHindi} • ${verse.titleEnglish}",
                            style = MaterialTheme.typography.labelSmall,
                            color = MaterialTheme.colorScheme.onSurfaceVariant,
                            maxLines = if (isExpanded) 3 else 1,
                            overflow = TextOverflow.Ellipsis
                        )
                    }
                }

                Row(verticalAlignment = Alignment.CenterVertically) {
                    IconButton(
                        onClick = onToggleBookmark,
                        modifier = Modifier
                            .size(36.dp)
                            .testTag("hora_sara_bookmark_btn_${verse.chapterNumber}")
                    ) {
                        Icon(
                            imageVector = if (verse.isBookmarked) Icons.Default.Bookmark else Icons.Default.BookmarkBorder,
                            contentDescription = "Bookmark Hora Sara Adhyaya",
                            tint = if (verse.isBookmarked) MaterialTheme.colorScheme.primary else MaterialTheme.colorScheme.onSurfaceVariant
                        )
                    }
                    IconButton(
                        onClick = onToggleExpand,
                        modifier = Modifier.size(36.dp)
                    ) {
                        Icon(
                            imageVector = if (isExpanded) Icons.Default.ExpandLess else Icons.Default.ExpandMore,
                            contentDescription = if (isExpanded) "Collapse Adhyaya" else "Expand Adhyaya"
                        )
                    }
                }
            }

            // Expandable Live Application, Trilingual Shloka & Commentary Panels
            AnimatedVisibility(visible = isExpanded) {
                Column(
                    verticalArrangement = Arrangement.spacedBy(10.dp),
                    modifier = Modifier.fillMaxWidth()
                ) {
                    // Live Birth Chart Application Banner
                    Surface(
                        color = MaterialTheme.colorScheme.primaryContainer.copy(alpha = 0.42f),
                        shape = RoundedCornerShape(12.dp),
                        modifier = Modifier.fillMaxWidth()
                    ) {
                        Column(
                            modifier = Modifier.padding(10.dp),
                            verticalArrangement = Arrangement.spacedBy(4.dp)
                        ) {
                            Text(
                                text = "जन्मकुण्डली-समन्वयः • Live Application to Your Birth Chart:",
                                style = MaterialTheme.typography.labelSmall,
                                fontWeight = FontWeight.Bold,
                                color = MaterialTheme.colorScheme.primary
                            )
                            if (languageFilter == BphsLanguageFilter.SANSKRIT || languageFilter == BphsLanguageFilter.ALL_TRILINGUAL) {
                                Text(
                                    text = "• संस्कृतम्: ${liveVerdict.verdictSanskrit}",
                                    style = MaterialTheme.typography.bodySmall,
                                    fontWeight = FontWeight.SemiBold,
                                    color = MaterialTheme.colorScheme.onSurface
                                )
                            }
                            if (languageFilter == BphsLanguageFilter.HINDI || languageFilter == BphsLanguageFilter.ALL_TRILINGUAL) {
                                Text(
                                    text = "• हिन्दी: ${liveVerdict.verdictHindi}",
                                    style = MaterialTheme.typography.bodySmall,
                                    color = MaterialTheme.colorScheme.onSurface
                                )
                            }
                            if (languageFilter == BphsLanguageFilter.ENGLISH || languageFilter == BphsLanguageFilter.ALL_TRILINGUAL) {
                                Text(
                                    text = "• English: ${liveVerdict.verdictEnglish}",
                                    style = MaterialTheme.typography.bodySmall,
                                    color = MaterialTheme.colorScheme.onSurfaceVariant
                                )
                            }
                        }
                    }

                    HorizontalDivider(color = MaterialTheme.colorScheme.outline.copy(alpha = 0.25f))

                    // 1. Sanskrit Shloka Block (Devanagari + IAST)
                    if (languageFilter == BphsLanguageFilter.SANSKRIT || languageFilter == BphsLanguageFilter.ALL_TRILINGUAL) {
                        Surface(
                            color = MaterialTheme.colorScheme.surfaceVariant.copy(alpha = 0.7f),
                            shape = RoundedCornerShape(12.dp),
                            modifier = Modifier.fillMaxWidth()
                        ) {
                            Column(
                                modifier = Modifier.padding(12.dp),
                                verticalArrangement = Arrangement.spacedBy(6.dp)
                            ) {
                                Text(
                                    text = "१. संस्कृत मूल श्लोकः (Original Sanskrit Shloka & IAST):",
                                    style = MaterialTheme.typography.labelMedium,
                                    fontWeight = FontWeight.Bold,
                                    color = MaterialTheme.colorScheme.primary
                                )
                                Text(
                                    text = verse.shlokaSanskrit,
                                    style = MaterialTheme.typography.bodyMedium,
                                    fontStyle = FontStyle.Italic,
                                    color = MaterialTheme.colorScheme.onSurface
                                )
                            }
                        }
                    }

                    // 2. Hindi Bhavarth Block
                    if (languageFilter == BphsLanguageFilter.HINDI || languageFilter == BphsLanguageFilter.ALL_TRILINGUAL) {
                        Surface(
                            color = MaterialTheme.colorScheme.surfaceVariant.copy(alpha = 0.55f),
                            shape = RoundedCornerShape(12.dp),
                            modifier = Modifier.fillMaxWidth()
                        ) {
                            Column(
                                modifier = Modifier.padding(12.dp),
                                verticalArrangement = Arrangement.spacedBy(6.dp)
                            ) {
                                Text(
                                    text = "२. हिन्दी भावार्थ एवं व्याख्या (Hindi Translation & Bhavarth):",
                                    style = MaterialTheme.typography.labelMedium,
                                    fontWeight = FontWeight.Bold,
                                    color = MaterialTheme.colorScheme.secondary
                                )
                                Text(
                                    text = verse.arthHindi,
                                    style = MaterialTheme.typography.bodySmall,
                                    color = MaterialTheme.colorScheme.onSurface
                                )
                            }
                        }
                    }

                    // 3. English Meaning Block
                    if (languageFilter == BphsLanguageFilter.ENGLISH || languageFilter == BphsLanguageFilter.ALL_TRILINGUAL) {
                        Surface(
                            color = MaterialTheme.colorScheme.surfaceVariant.copy(alpha = 0.55f),
                            shape = RoundedCornerShape(12.dp),
                            modifier = Modifier.fillMaxWidth()
                        ) {
                            Column(
                                modifier = Modifier.padding(12.dp),
                                verticalArrangement = Arrangement.spacedBy(6.dp)
                            ) {
                                Text(
                                    text = "3. English Translation & Classical Commentary:",
                                    style = MaterialTheme.typography.labelMedium,
                                    fontWeight = FontWeight.Bold,
                                    color = MaterialTheme.colorScheme.tertiary
                                )
                                Text(
                                    text = verse.meaningEnglish,
                                    style = MaterialTheme.typography.bodySmall,
                                    color = MaterialTheme.colorScheme.onSurface
                                )
                            }
                        }
                    }

                    if (onAskGoogleAi != null) {
                        Row(
                            modifier = Modifier.fillMaxWidth(),
                            horizontalArrangement = Arrangement.End
                        ) {
                            OutlinedButton(
                                onClick = {
                                    onAskGoogleAi(
                                        verse.titleEnglish,
                                        "Using Acharya Prithuyashas's Hora Sara (${verse.verseReference} — ${verse.titleEnglish}), explain in Sanskrit, Hindi, and English how this Shloka applies to my birth chart (${liveVerdict.verdictEnglish})."
                                    )
                                },
                                contentPadding = PaddingValues(horizontal = 12.dp, vertical = 6.dp)
                            ) {
                                Icon(
                                    imageVector = Icons.Default.AutoAwesome,
                                    contentDescription = null,
                                    modifier = Modifier.size(15.dp)
                                )
                                Spacer(modifier = Modifier.width(6.dp))
                                Text(
                                    text = "Ask AI on Adhyaya ${verse.chapterNumber}",
                                    style = MaterialTheme.typography.labelSmall
                                )
                            }
                        }
                    }
                }
            }
        }
    }
}
