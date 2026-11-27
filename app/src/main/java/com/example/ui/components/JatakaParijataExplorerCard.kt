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
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.lazy.LazyRow
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.AutoAwesome
import androidx.compose.material.icons.filled.Clear
import androidx.compose.material.icons.filled.ExpandLess
import androidx.compose.material.icons.filled.ExpandMore
import androidx.compose.material.icons.automirrored.filled.MenuBook
import androidx.compose.material.icons.filled.Search
import androidx.compose.material.icons.filled.Star
import androidx.compose.material.icons.filled.Translate
import androidx.compose.material.icons.filled.UnfoldLess
import androidx.compose.material.icons.filled.UnfoldMore
import androidx.compose.material.icons.outlined.StarBorder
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
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.data.local.JatakaParijataShlokaEntity
import com.example.data.model.BphsLanguageFilter
import com.example.data.model.JatakaParijataCanonicalCorpus
import com.example.data.model.JatakaParijataDomainFilter
import com.example.data.model.ParsedHoroscope
import com.example.data.model.ShastraChartMatchEvaluator
import com.example.ui.theme.JetBrainsMonoFontFamily
import com.example.ui.theme.PlusJakartaFontFamily
import com.example.ui.theme.SpaceGroteskFontFamily

@OptIn(ExperimentalLayoutApi::class)
@Composable
fun JatakaParijataExplorerCard(
    verses: List<JatakaParijataShlokaEntity>,
    parsed: ParsedHoroscope?,
    onToggleBookmark: (Long, Boolean) -> Unit,
    onAskGoogleAi: ((String, String) -> Unit)? = null,
    modifier: Modifier = Modifier
) {
    var selectedLanguage by rememberSaveable { mutableStateOf(BphsLanguageFilter.ALL_TRILINGUAL) }
    var selectedSkandhaFilter by rememberSaveable { mutableStateOf("ALL") } // ALL, RASI_BALA_AYURDAYA, RAJAYOGA_NABHASA_CHANDRA, DWADASHABHAVA_KALACHAKRA, BOOKMARKED
    var selectedDomainCode by rememberSaveable { mutableStateOf("ALL") }
    var searchQuery by rememberSaveable { mutableStateOf("") }
    var expandAll by rememberSaveable { mutableStateOf(false) }
    val expandedVerseMap = remember { mutableStateMapOf<Long, Boolean>() }

    val chartMatchedVerses = remember(verses, parsed) {
        if (parsed == null) {
            emptyList()
        } else {
            verses.filter { v ->
                ShastraChartMatchEvaluator.evaluate(
                    chartRuleKey = v.chartRuleKey,
                    verseRef = v.verseReference,
                    titleEnglish = v.titleEnglish,
                    parsed = parsed
                ).isMatched
            }
        }
    }

    val filteredVerses = remember(
        chartMatchedVerses,
        selectedSkandhaFilter,
        selectedDomainCode,
        searchQuery
    ) {
        chartMatchedVerses.filter { v ->
            val matchesSkandha = when (selectedSkandhaFilter) {
                "RASI_BALA_AYURDAYA" -> v.skandhaCode == "RASI_BALA_AYURDAYA"
                "RAJAYOGA_NABHASA_CHANDRA" -> v.skandhaCode == "RAJAYOGA_NABHASA_CHANDRA"
                "DWADASHABHAVA_KALACHAKRA" -> v.skandhaCode == "DWADASHABHAVA_KALACHAKRA"
                "BOOKMARKED" -> v.isBookmarked
                else -> true
            }
            val matchesDomain = selectedDomainCode == "ALL" || v.domainCategory == selectedDomainCode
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
                    v.verseReference.lowercase().contains(q) ||
                    v.domainCategory.lowercase().contains(q)
            }
            matchesSkandha && matchesDomain && matchesSearch
        }
    }

    val ayurdayaCount = remember(chartMatchedVerses) { chartMatchedVerses.count { it.skandhaCode == "RASI_BALA_AYURDAYA" } }
    val rajayogaCount = remember(chartMatchedVerses) { chartMatchedVerses.count { it.skandhaCode == "RAJAYOGA_NABHASA_CHANDRA" } }
    val kalachakraBhavaCount = remember(chartMatchedVerses) { chartMatchedVerses.count { it.skandhaCode == "DWADASHABHAVA_KALACHAKRA" } }
    val bookmarkedCount = remember(chartMatchedVerses) { chartMatchedVerses.count { it.isBookmarked } }

    Card(
        modifier = modifier
            .fillMaxWidth()
            .border(
                width = 1.5.dp,
                brush = Brush.horizontalGradient(
                    colors = listOf(
                        MaterialTheme.colorScheme.primary,
                        MaterialTheme.colorScheme.tertiary,
                        MaterialTheme.colorScheme.secondary
                    )
                ),
                shape = RoundedCornerShape(20.dp)
            )
            .testTag("jataka_parijata_explorer_card"),
        shape = RoundedCornerShape(20.dp),
        colors = CardDefaults.cardColors(
            containerColor = MaterialTheme.colorScheme.surfaceVariant.copy(alpha = 0.95f)
        )
    ) {
        Column(
            modifier = Modifier
                .fillMaxWidth()
                .padding(16.dp),
            verticalArrangement = Arrangement.spacedBy(12.dp)
        ) {
            // 1. Header Banner with Trilingual Jataka Parijata (Acharya Vaidyanatha Dikshita) Identity
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.SpaceBetween,
                verticalAlignment = Alignment.Top
            ) {
                Row(
                    verticalAlignment = Alignment.CenterVertically,
                    horizontalArrangement = Arrangement.spacedBy(10.dp),
                    modifier = Modifier.weight(1f)
                ) {
                    Surface(
                        color = MaterialTheme.colorScheme.tertiaryContainer,
                        shape = CircleShape,
                        modifier = Modifier
                            .size(44.dp)
                            .border(
                                1.5.dp,
                                MaterialTheme.colorScheme.primary,
                                CircleShape
                            )
                    ) {
                        Box(contentAlignment = Alignment.Center) {
                            Icon(
                                imageVector = Icons.AutoMirrored.Filled.MenuBook,
                                contentDescription = null,
                                tint = MaterialTheme.colorScheme.onTertiaryContainer,
                                modifier = Modifier.size(22.dp)
                            )
                        }
                    }

                    Column(verticalArrangement = Arrangement.spacedBy(2.dp)) {
                        Column(
                            verticalArrangement = Arrangement.spacedBy(4.dp)
                        ) {
                            Surface(
                                color = MaterialTheme.colorScheme.primary,
                                shape = RoundedCornerShape(6.dp)
                            ) {
                                Text(
                                    text = "ACHARYA VAIDYANATHA DIKSHITA • ROOM DB",
                                    fontFamily = JetBrainsMonoFontFamily,
                                    fontSize = 10.sp,
                                    fontWeight = FontWeight.Bold,
                                    color = MaterialTheme.colorScheme.onPrimary,
                                    modifier = Modifier.padding(horizontal = 6.dp, vertical = 2.dp)
                                )
                            }
                            Text(
                                text = "संस्कृत • हिन्दी • English",
                                fontFamily = SpaceGroteskFontFamily,
                                fontSize = 11.sp,
                                fontWeight = FontWeight.Bold,
                                color = MaterialTheme.colorScheme.primary
                            )
                        }
                        Text(
                            text = "वैद्यनाथ कृत जातकपारिजातः • Jataka Parijata (Houses, Royal Yogas, Longevity & Kalachakra)",
                            fontFamily = SpaceGroteskFontFamily,
                            fontSize = 17.sp,
                            fontWeight = FontWeight.Bold,
                            color = MaterialTheme.colorScheme.primary
                        )
                        Text(
                            text = "Acharya Vaidyanatha Dikshita's 18-Adhyaya Classical Masterpiece on Dashavarga Dignities (Parijata-adi), Tri-Yugma Ayurdaya Longevity, Sovereign Kalpadruma/Parijata & Pancha-Mahapurusha Raja Yogas, 32 Nabhasa Yogas, 12 Bhavas & Savya/Apasavya Kalachakra Dasha Gatis in Sanskrit, Hindi & English.",
                            style = MaterialTheme.typography.bodySmall,
                            color = MaterialTheme.colorScheme.onSurfaceVariant
                        )
                    }
                }

                Spacer(modifier = Modifier.width(8.dp))

                OutlinedButton(
                    onClick = {
                        expandAll = !expandAll
                        expandedVerseMap.clear()
                    },
                    contentPadding = PaddingValues(horizontal = 10.dp, vertical = 6.dp),
                    modifier = Modifier.testTag("jataka_parijata_expand_all_button")
                ) {
                    Icon(
                        imageVector = if (expandAll) Icons.Default.UnfoldLess else Icons.Default.UnfoldMore,
                        contentDescription = null,
                        modifier = Modifier.size(15.dp)
                    )
                    Spacer(modifier = Modifier.width(4.dp))
                    Text(
                        text = if (expandAll) "Collapse" else "Expand All",
                        style = MaterialTheme.typography.labelSmall,
                        fontWeight = FontWeight.Bold
                    )
                }
            }

            // 2. Trilingual Language Switcher Bar (All 3 / Sanskrit / Hindi / English)
            Surface(
                color = MaterialTheme.colorScheme.surface.copy(alpha = 0.90f),
                shape = RoundedCornerShape(14.dp),
                modifier = Modifier
                    .fillMaxWidth()
                    .border(
                        1.dp,
                        MaterialTheme.colorScheme.primary.copy(alpha = 0.35f),
                        RoundedCornerShape(14.dp)
                    )
            ) {
                Column(
                    modifier = Modifier.padding(10.dp),
                    verticalArrangement = Arrangement.spacedBy(8.dp)
                ) {
                    Row(
                        verticalAlignment = Alignment.CenterVertically,
                        horizontalArrangement = Arrangement.spacedBy(6.dp)
                    ) {
                        Icon(
                            imageVector = Icons.Default.Translate,
                            contentDescription = null,
                            tint = MaterialTheme.colorScheme.primary,
                            modifier = Modifier.size(16.dp)
                        )
                        Text(
                            text = "Select Jataka Parijata Script & Translation Language:",
                            fontFamily = SpaceGroteskFontFamily,
                            fontSize = 12.sp,
                            fontWeight = FontWeight.Bold,
                            color = MaterialTheme.colorScheme.primary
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
                                        fontFamily = PlusJakartaFontFamily,
                                        fontWeight = if (isSelected) FontWeight.Bold else FontWeight.Medium,
                                        fontSize = 12.sp
                                    )
                                },
                                colors = FilterChipDefaults.filterChipColors(
                                    selectedContainerColor = MaterialTheme.colorScheme.primary,
                                    selectedLabelColor = MaterialTheme.colorScheme.onPrimary
                                ),
                                modifier = Modifier.testTag("jataka_parijata_lang_${lang.name.lowercase()}")
                            )
                        }
                    }
                }
            }

            // 3. Skandha & Bookmark Filter Pills (Ayurdaya / Raja Yogas & Nabhasa / 12 Bhavas & Kalachakra / Bookmarked)
            LazyRow(
                horizontalArrangement = Arrangement.spacedBy(8.dp),
                modifier = Modifier.fillMaxWidth()
            ) {
                val skandhaOptions = listOf(
                    "ALL" to "Matched Jataka Parijata (${chartMatchedVerses.size})",
                    "RASI_BALA_AYURDAYA" to "राशि-बल-आयुर्दाय स्कन्धः • Dignities, Balarishta & Ayurdaya ($ayurdayaCount)",
                    "RAJAYOGA_NABHASA_CHANDRA" to "राजयोग-नाभस-चन्द्र स्कन्धः • Parijata Raja Yogas, Nabhasa & Moon ($rajayogaCount)",
                    "DWADASHABHAVA_KALACHAKRA" to "द्वादशभाव-कालचक्र स्कन्धः • 12 Bhavas, Ashtakavarga & Kalachakra ($kalachakraBhavaCount)",
                    "BOOKMARKED" to "★ Saved Shlokas ($bookmarkedCount)"
                )
                items(skandhaOptions) { (code, label) ->
                    val isSelected = selectedSkandhaFilter == code
                    FilterChip(
                        selected = isSelected,
                        onClick = { selectedSkandhaFilter = code },
                        label = {
                            Text(
                                text = label,
                                style = MaterialTheme.typography.labelSmall,
                                fontWeight = if (isSelected) FontWeight.Bold else FontWeight.Medium
                            )
                        },
                        colors = FilterChipDefaults.filterChipColors(
                            selectedContainerColor = MaterialTheme.colorScheme.secondaryContainer,
                            selectedLabelColor = MaterialTheme.colorScheme.onSecondaryContainer
                        ),
                        modifier = Modifier.testTag("jataka_parijata_skandha_${code.lowercase()}")
                    )
                }
            }

            // 4. Subject Domain Filters
            LazyRow(
                horizontalArrangement = Arrangement.spacedBy(6.dp),
                modifier = Modifier.fillMaxWidth()
            ) {
                items(JatakaParijataDomainFilter.entries) { domain ->
                    val isSelected = selectedDomainCode == domain.code
                    FilterChip(
                        selected = isSelected,
                        onClick = {
                            selectedDomainCode = if (isSelected && domain.code != "ALL") "ALL" else domain.code
                        },
                        label = {
                            Text(
                                text = domain.title,
                                style = MaterialTheme.typography.labelSmall,
                                fontWeight = if (isSelected) FontWeight.Bold else FontWeight.Normal
                            )
                        },
                        modifier = Modifier.testTag("jataka_parijata_domain_${domain.code.lowercase()}")
                    )
                }
            }

            // 5. Trilingual Search Field
            OutlinedTextField(
                value = searchQuery,
                onValueChange = { searchQuery = it },
                label = {
                    Text("Search Jataka Parijata in Sanskrit (श्लोक), Hindi (हिन्दी), or English…")
                },
                leadingIcon = {
                    Icon(
                        imageVector = Icons.Default.Search,
                        contentDescription = null,
                        tint = MaterialTheme.colorScheme.primary
                    )
                },
                trailingIcon = {
                    if (searchQuery.isNotBlank()) {
                        IconButton(onClick = { searchQuery = "" }) {
                            Icon(
                                imageVector = Icons.Default.Clear,
                                contentDescription = "Clear search"
                            )
                        }
                    }
                },
                singleLine = true,
                modifier = Modifier
                    .fillMaxWidth()
                    .testTag("jataka_parijata_search_input")
            )

            // 6. Status Count Strip
            Column(
                modifier = Modifier.fillMaxWidth(),
                verticalArrangement = Arrangement.spacedBy(4.dp)
            ) {
                Text(
                    text = "Showing ${filteredVerses.size} of ${chartMatchedVerses.size} Chart-Matched Jataka Parijata Adhyayas (Ch. 1–18)",
                    fontFamily = JetBrainsMonoFontFamily,
                    style = MaterialTheme.typography.labelSmall,
                    color = MaterialTheme.colorScheme.secondary
                )
                if (parsed != null) {
                    Text(
                        text = "Live Chart: ${parsed.lagnaRasi.sanskritName} • ${parsed.panchanga.nakshatra}",
                        fontFamily = JetBrainsMonoFontFamily,
                        style = MaterialTheme.typography.labelSmall,
                        color = MaterialTheme.colorScheme.primary
                    )
                }
            }

            // 7. Render Jataka Parijata Adhyaya & Shloka Cards
            if (filteredVerses.isEmpty()) {
                Surface(
                    color = MaterialTheme.colorScheme.surface,
                    shape = RoundedCornerShape(14.dp),
                    modifier = Modifier.fillMaxWidth()
                ) {
                    Column(
                        modifier = Modifier.padding(20.dp),
                        horizontalAlignment = Alignment.CenterHorizontally,
                        verticalArrangement = Arrangement.spacedBy(6.dp)
                    ) {
                        Text(
                            text = "No matching Jataka Parijata Shlokas found.",
                            style = MaterialTheme.typography.titleSmall,
                            color = MaterialTheme.colorScheme.primary
                        )
                        Text(
                            text = "Try clearing the search box or switching the Skandha filter above.",
                            style = MaterialTheme.typography.bodySmall,
                            color = MaterialTheme.colorScheme.onSurfaceVariant
                        )
                    }
                }
            } else {
                Column(
                    verticalArrangement = Arrangement.spacedBy(10.dp),
                    modifier = Modifier.fillMaxWidth()
                ) {
                    filteredVerses.forEach { verse ->
                        val isExpanded = expandedVerseMap[verse.id] ?: expandAll
                        JatakaParijataShlokaItemCard(
                            verse = verse,
                            parsed = parsed,
                            selectedLanguage = selectedLanguage,
                            isExpanded = isExpanded,
                            onToggleExpand = {
                                expandedVerseMap[verse.id] = !isExpanded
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
private fun JatakaParijataShlokaItemCard(
    verse: JatakaParijataShlokaEntity,
    parsed: ParsedHoroscope?,
    selectedLanguage: BphsLanguageFilter,
    isExpanded: Boolean,
    onToggleExpand: () -> Unit,
    onToggleBookmark: () -> Unit,
    onAskGoogleAi: ((String, String) -> Unit)?
) {
    val liveEvaluation = remember(verse.id, parsed) {
        parsed?.let { JatakaParijataCanonicalCorpus.evaluateVerseForChart(verse, it) }
    }
    val matchEvaluation = remember(verse.id, parsed) {
        parsed?.let {
            ShastraChartMatchEvaluator.evaluate(
                chartRuleKey = verse.chartRuleKey,
                verseRef = verse.verseReference,
                titleEnglish = verse.titleEnglish,
                parsed = it
            )
        }
    }
    val skandhaLabel = when (verse.skandhaCode) {
        "RASI_BALA_AYURDAYA" -> "राशि-बल-आयुर्दाय स्कन्धः • DIGNITIES, BALARISHTA & AYURDAYA"
        "RAJAYOGA_NABHASA_CHANDRA" -> "राजयोग-नाभस-चन्द्र स्कन्धः • PARIJATA RAJA YOGAS, NABHASA & MOON"
        else -> "द्वादशभाव-कालचक्र स्कन्धः • 12 BHAVAS, ASHTAKAVARGA & KALACHAKRA"
    }

    val showSanskrit = selectedLanguage == BphsLanguageFilter.ALL_TRILINGUAL ||
        selectedLanguage == BphsLanguageFilter.SANSKRIT
    val showHindi = selectedLanguage == BphsLanguageFilter.ALL_TRILINGUAL ||
        selectedLanguage == BphsLanguageFilter.HINDI
    val showEnglish = selectedLanguage == BphsLanguageFilter.ALL_TRILINGUAL ||
        selectedLanguage == BphsLanguageFilter.ENGLISH

    Surface(
        color = MaterialTheme.colorScheme.surface.copy(alpha = 0.94f),
        shape = RoundedCornerShape(16.dp),
        modifier = Modifier
            .fillMaxWidth()
            .border(
                width = if (isExpanded) 1.3.dp else 1.dp,
                color = if (isExpanded) {
                    MaterialTheme.colorScheme.primary.copy(alpha = 0.65f)
                } else {
                    MaterialTheme.colorScheme.outline.copy(alpha = 0.30f)
                },
                shape = RoundedCornerShape(16.dp)
            )
            .testTag("jataka_parijata_verse_card_${verse.id}")
    ) {
        Column(
            modifier = Modifier
                .fillMaxWidth()
                .padding(14.dp),
            verticalArrangement = Arrangement.spacedBy(10.dp)
        ) {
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
                            color = MaterialTheme.colorScheme.tertiaryContainer,
                            shape = RoundedCornerShape(6.dp)
                        ) {
                            Text(
                                text = skandhaLabel,
                                fontFamily = JetBrainsMonoFontFamily,
                                fontSize = 10.sp,
                                fontWeight = FontWeight.Bold,
                                color = MaterialTheme.colorScheme.onTertiaryContainer,
                                modifier = Modifier.padding(horizontal = 6.dp, vertical = 2.dp)
                            )
                        }
                        Surface(
                            color = MaterialTheme.colorScheme.primaryContainer,
                            shape = RoundedCornerShape(6.dp)
                        ) {
                            Text(
                                text = verse.verseReference,
                                fontFamily = JetBrainsMonoFontFamily,
                                fontSize = 10.sp,
                                fontWeight = FontWeight.SemiBold,
                                color = MaterialTheme.colorScheme.onPrimaryContainer,
                                modifier = Modifier.padding(horizontal = 6.dp, vertical = 2.dp)
                            )
                        }
                        if (matchEvaluation != null && matchEvaluation.isMatched) {
                            Surface(
                                color = MaterialTheme.colorScheme.tertiaryContainer,
                                shape = RoundedCornerShape(6.dp)
                            ) {
                                Text(
                                    text = "✦ ${matchEvaluation.matchReason}",
                                    fontFamily = JetBrainsMonoFontFamily,
                                    fontSize = 9.5.sp,
                                    fontWeight = FontWeight.Bold,
                                    color = MaterialTheme.colorScheme.onTertiaryContainer,
                                    modifier = Modifier.padding(horizontal = 6.dp, vertical = 2.dp)
                                )
                            }
                        }
                    }

                    if (showSanskrit) {
                        Text(
                            text = verse.titleSanskrit,
                            fontFamily = SpaceGroteskFontFamily,
                            fontSize = 15.sp,
                            fontWeight = FontWeight.Bold,
                            color = MaterialTheme.colorScheme.primary
                        )
                    }
                    if (showHindi) {
                        Text(
                            text = verse.titleHindi,
                            fontFamily = PlusJakartaFontFamily,
                            fontSize = 13.5.sp,
                            fontWeight = FontWeight.SemiBold,
                            color = MaterialTheme.colorScheme.secondary
                        )
                    }
                    if (showEnglish) {
                        Text(
                            text = verse.titleEnglish,
                            fontFamily = PlusJakartaFontFamily,
                            fontSize = 13.5.sp,
                            fontWeight = FontWeight.SemiBold,
                            color = MaterialTheme.colorScheme.onSurface
                        )
                    }

                    if (!isExpanded && liveEvaluation != null) {
                        Text(
                            text = liveEvaluation.badgeLabel,
                            fontFamily = JetBrainsMonoFontFamily,
                            style = MaterialTheme.typography.labelSmall,
                            color = MaterialTheme.colorScheme.primary,
                            maxLines = 1,
                            overflow = TextOverflow.Ellipsis
                        )
                    }
                }

                Row(
                    verticalAlignment = Alignment.CenterVertically,
                    horizontalArrangement = Arrangement.spacedBy(2.dp)
                ) {
                    if (onAskGoogleAi != null) {
                        Surface(
                            color = MaterialTheme.colorScheme.secondaryContainer,
                            shape = RoundedCornerShape(50),
                            modifier = Modifier
                                .clickable {
                                    val aiPrompt = buildString {
                                        append("Explain Acharya Vaidyanatha Dikshita's Jataka Parijata (${verse.verseReference} — ${verse.titleEnglish} / ${verse.titleSanskrit}) ")
                                        append("in Sanskrit, Hindi, and English, and interpret how this Jataka Parijata Sutra on Houses, Royal Yogas, Longevity & Kalachakra Dasha applies to my birth chart: ")
                                        append(verse.shlokaSanskrit)
                                    }
                                    onAskGoogleAi(verse.titleEnglish, aiPrompt)
                                }
                                .testTag("jataka_parijata_ask_ai_${verse.id}")
                        ) {
                            Row(
                                modifier = Modifier.padding(horizontal = 8.dp, vertical = 4.dp),
                                verticalAlignment = Alignment.CenterVertically,
                                horizontalArrangement = Arrangement.spacedBy(4.dp)
                            ) {
                                Icon(
                                    imageVector = Icons.Default.AutoAwesome,
                                    contentDescription = "Ask AI about this Jataka Parijata Adhyaya",
                                    tint = MaterialTheme.colorScheme.onSecondaryContainer,
                                    modifier = Modifier.size(12.dp)
                                )
                                Text(
                                    text = "Ask AI",
                                    style = MaterialTheme.typography.labelSmall,
                                    fontWeight = FontWeight.Bold,
                                    color = MaterialTheme.colorScheme.onSecondaryContainer
                                )
                            }
                        }
                    }

                    IconButton(
                        onClick = onToggleBookmark,
                        modifier = Modifier
                            .size(34.dp)
                            .testTag("jataka_parijata_bookmark_${verse.id}")
                    ) {
                        Icon(
                            imageVector = if (verse.isBookmarked) Icons.Default.Star else Icons.Outlined.StarBorder,
                            contentDescription = if (verse.isBookmarked) "Remove Bookmark" else "Bookmark Shloka",
                            tint = if (verse.isBookmarked) {
                                MaterialTheme.colorScheme.primary
                            } else {
                                MaterialTheme.colorScheme.onSurfaceVariant
                            },
                            modifier = Modifier.size(19.dp)
                        )
                    }

                    IconButton(
                        onClick = onToggleExpand,
                        modifier = Modifier.size(32.dp)
                    ) {
                        Icon(
                            imageVector = if (isExpanded) Icons.Default.ExpandLess else Icons.Default.ExpandMore,
                            contentDescription = if (isExpanded) "Collapse Shloka" else "Expand Shloka",
                            tint = MaterialTheme.colorScheme.primary
                        )
                    }
                }
            }

            AnimatedVisibility(visible = isExpanded) {
                Column(
                    modifier = Modifier.fillMaxWidth(),
                    verticalArrangement = Arrangement.spacedBy(10.dp)
                ) {
                    HorizontalDivider(color = MaterialTheme.colorScheme.outline.copy(alpha = 0.25f))

                    // 1. SANSKRIT MOOLA SHLOKA + IAST TRANSLITERATION
                    if (showSanskrit) {
                        Surface(
                            color = MaterialTheme.colorScheme.primaryContainer.copy(alpha = 0.38f),
                            shape = RoundedCornerShape(12.dp),
                            modifier = Modifier
                                .fillMaxWidth()
                                .border(
                                    1.dp,
                                    MaterialTheme.colorScheme.primary.copy(alpha = 0.45f),
                                    RoundedCornerShape(12.dp)
                                )
                        ) {
                            Column(
                                modifier = Modifier.padding(12.dp),
                                verticalArrangement = Arrangement.spacedBy(6.dp)
                            ) {
                                Surface(
                                    color = MaterialTheme.colorScheme.primary,
                                    shape = RoundedCornerShape(4.dp)
                                ) {
                                    Text(
                                        text = "संस्कृत मूल श्लोक • SANSKRIT MOOLA SHLOKA & IAST",
                                        fontFamily = JetBrainsMonoFontFamily,
                                        fontSize = 10.sp,
                                        fontWeight = FontWeight.Bold,
                                        color = MaterialTheme.colorScheme.onPrimary,
                                        modifier = Modifier.padding(horizontal = 6.dp, vertical = 2.dp)
                                    )
                                }
                                Text(
                                    text = verse.shlokaSanskrit,
                                    style = MaterialTheme.typography.bodyMedium,
                                    fontWeight = FontWeight.Medium,
                                    color = MaterialTheme.colorScheme.onSurface,
                                    lineHeight = 22.sp
                                )
                            }
                        }
                    }

                    // 2. HINDI ANUVAD EVAM BHAVARTH
                    if (showHindi) {
                        Surface(
                            color = MaterialTheme.colorScheme.secondaryContainer.copy(alpha = 0.42f),
                            shape = RoundedCornerShape(12.dp),
                            modifier = Modifier
                                .fillMaxWidth()
                                .border(
                                    1.dp,
                                    MaterialTheme.colorScheme.secondary.copy(alpha = 0.40f),
                                    RoundedCornerShape(12.dp)
                                )
                        ) {
                            Column(
                                modifier = Modifier.padding(12.dp),
                                verticalArrangement = Arrangement.spacedBy(6.dp)
                            ) {
                                Surface(
                                    color = MaterialTheme.colorScheme.secondary,
                                    shape = RoundedCornerShape(4.dp)
                                ) {
                                    Text(
                                        text = "हिन्दी अनुवाद एवं भावार्थ • HINDI TRANSLATION & BHAVARTH",
                                        fontFamily = JetBrainsMonoFontFamily,
                                        fontSize = 10.sp,
                                        fontWeight = FontWeight.Bold,
                                        color = MaterialTheme.colorScheme.onSecondary,
                                        modifier = Modifier.padding(horizontal = 6.dp, vertical = 2.dp)
                                    )
                                }
                                Text(
                                    text = verse.arthHindi,
                                    style = MaterialTheme.typography.bodyMedium,
                                    color = MaterialTheme.colorScheme.onSurface,
                                    lineHeight = 21.sp
                                )
                            }
                        }
                    }

                    // 3. ENGLISH TRANSLATION & COMMENTARY
                    if (showEnglish) {
                        Surface(
                            color = MaterialTheme.colorScheme.surfaceVariant.copy(alpha = 0.70f),
                            shape = RoundedCornerShape(12.dp),
                            modifier = Modifier
                                .fillMaxWidth()
                                .border(
                                    1.dp,
                                    MaterialTheme.colorScheme.outline.copy(alpha = 0.35f),
                                    RoundedCornerShape(12.dp)
                                )
                        ) {
                            Column(
                                modifier = Modifier.padding(12.dp),
                                verticalArrangement = Arrangement.spacedBy(6.dp)
                            ) {
                                Surface(
                                    color = MaterialTheme.colorScheme.tertiaryContainer,
                                    shape = RoundedCornerShape(4.dp)
                                ) {
                                    Text(
                                        text = "ENGLISH TRANSLATION & CLASSICAL COMMENTARY",
                                        fontFamily = JetBrainsMonoFontFamily,
                                        fontSize = 10.sp,
                                        fontWeight = FontWeight.Bold,
                                        color = MaterialTheme.colorScheme.onTertiaryContainer,
                                        modifier = Modifier.padding(horizontal = 6.dp, vertical = 2.dp)
                                    )
                                }
                                Text(
                                    text = verse.meaningEnglish,
                                    style = MaterialTheme.typography.bodyMedium,
                                    color = MaterialTheme.colorScheme.onSurface,
                                    lineHeight = 21.sp
                                )
                            }
                        }
                    }

                    // 4. LIVE NATAL CHART APPLICATION (IN SANSKRIT, HINDI & ENGLISH)
                    if (liveEvaluation != null) {
                        Surface(
                            color = MaterialTheme.colorScheme.surface,
                            shape = RoundedCornerShape(12.dp),
                            modifier = Modifier
                                .fillMaxWidth()
                                .background(
                                    Brush.horizontalGradient(
                                        colors = listOf(
                                            MaterialTheme.colorScheme.tertiaryContainer.copy(alpha = 0.30f),
                                            MaterialTheme.colorScheme.primaryContainer.copy(alpha = 0.25f)
                                        )
                                    ),
                                    shape = RoundedCornerShape(12.dp)
                                )
                                .border(
                                    1.2.dp,
                                    MaterialTheme.colorScheme.primary.copy(alpha = 0.65f),
                                    RoundedCornerShape(12.dp)
                                )
                        ) {
                            Column(
                                modifier = Modifier.padding(12.dp),
                                verticalArrangement = Arrangement.spacedBy(6.dp)
                            ) {
                                Text(
                                    text = "आपकी जन्म-कुंडली में जातकपारिजात का प्रत्यक्ष फलित • Live Jataka Parijata Application",
                                    fontFamily = SpaceGroteskFontFamily,
                                    fontSize = 12.5.sp,
                                    fontWeight = FontWeight.Bold,
                                    color = MaterialTheme.colorScheme.primary
                                )

                                Text(
                                    text = liveEvaluation.badgeLabel,
                                    fontFamily = JetBrainsMonoFontFamily,
                                    style = MaterialTheme.typography.labelSmall,
                                    fontWeight = FontWeight.Bold,
                                    color = MaterialTheme.colorScheme.secondary
                                )

                                if (showSanskrit) {
                                    Text(
                                        text = "• संस्कृत फलितम्: ${liveEvaluation.sanskritApplication}",
                                        style = MaterialTheme.typography.bodySmall,
                                        fontWeight = FontWeight.Medium,
                                        color = MaterialTheme.colorScheme.primary
                                    )
                                }
                                if (showHindi) {
                                    Text(
                                        text = "• हिन्दी फलित: ${liveEvaluation.hindiApplication}",
                                        style = MaterialTheme.typography.bodySmall,
                                        color = MaterialTheme.colorScheme.onSurface
                                    )
                                }
                                if (showEnglish) {
                                    Text(
                                        text = "• English Chart Verdict: ${liveEvaluation.englishApplication}",
                                        style = MaterialTheme.typography.bodySmall,
                                        color = MaterialTheme.colorScheme.onSurfaceVariant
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
