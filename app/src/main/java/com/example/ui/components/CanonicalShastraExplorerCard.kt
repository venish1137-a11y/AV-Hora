package com.example.ui.components

import androidx.compose.animation.AnimatedVisibility
import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.horizontalScroll
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.AutoAwesome
import androidx.compose.material.icons.filled.Bookmark
import androidx.compose.material.icons.filled.BookmarkBorder
import androidx.compose.material.icons.filled.ExpandLess
import androidx.compose.material.icons.filled.ExpandMore
import androidx.compose.material.icons.automirrored.filled.MenuBook
import androidx.compose.material.icons.filled.Search
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.text.font.FontFamily
import androidx.compose.ui.text.font.FontStyle
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.data.local.CanonicalShastraVerseEntity
import com.example.data.model.BphsLanguageFilter
import com.example.data.model.CanonicalGranthaSpec
import com.example.data.model.DecaGranthasCanonicalCorpus
import com.example.data.model.ParsedHoroscope
import com.example.data.model.ShastraChartMatchEvaluator
import com.example.ui.theme.NotoDevanagariFontFamily

private val ShastraGold = Color(0xFFD4AF37)
private val ShastraCardBg = Color(0xFF141824)
private val ShastraDarkBg = Color(0xFF0C1018)
private val ShastraMutedText = Color(0xFFB0BEC5)

@Composable
fun CanonicalShastraExplorerCard(
    granthaSpec: CanonicalGranthaSpec?,
    verses: List<CanonicalShastraVerseEntity>,
    parsed: ParsedHoroscope,
    onToggleBookmark: (Long, Boolean) -> Unit,
    onAskGoogleAi: ((String, String) -> Unit)? = null,
    modifier: Modifier = Modifier
) {
    var selectedGrantha by remember(granthaSpec) {
        mutableStateOf(granthaSpec)
    }
    var selectedLanguage by remember { mutableStateOf(BphsLanguageFilter.ALL_TRILINGUAL) }
    var searchQuery by remember { mutableStateOf("") }
    var bookmarkedOnly by remember { mutableStateOf(false) }
    var expandAllVerses by remember { mutableStateOf(false) }
    val expandedVerseMap = remember { mutableStateMapOf<Long, Boolean>() }

    val activeSpec = selectedGrantha ?: granthaSpec

    val chartMatchedAllVerses = remember(verses, parsed) {
        val source = if (verses.isEmpty()) DecaGranthasCanonicalCorpus.getSeedVerses() else verses
        source.filter { v ->
            ShastraChartMatchEvaluator.evaluate(
                chartRuleKey = v.chartRuleKey,
                verseRef = v.verseReference,
                titleEnglish = v.titleEnglish,
                parsed = parsed
            ).isMatched
        }
    }

    val matchedSpecs = remember(chartMatchedAllVerses) {
        CanonicalGranthaSpec.entries.filter { spec ->
            chartMatchedAllVerses.any { it.granthaCode == spec.granthaCode }
        }
    }

    val baseVerses = remember(verses, activeSpec, parsed) {
        val source = if (verses.isEmpty()) DecaGranthasCanonicalCorpus.getSeedVerses() else verses
        val scoped = if (activeSpec != null) {
            val filtered = source.filter { it.granthaCode == activeSpec.granthaCode }
            filtered.ifEmpty { DecaGranthasCanonicalCorpus.getSeedVersesForGrantha(activeSpec.granthaCode) }
        } else {
            source
        }
        scoped.filter { v ->
            ShastraChartMatchEvaluator.evaluate(
                chartRuleKey = v.chartRuleKey,
                verseRef = v.verseReference,
                titleEnglish = v.titleEnglish,
                parsed = parsed
            ).isMatched
        }
    }

    val displayedVerses = remember(baseVerses, searchQuery, bookmarkedOnly) {
        baseVerses.filter { v ->
            val matchesBookmark = !bookmarkedOnly || v.isBookmarked
            val q = searchQuery.trim()
            val matchesQuery = q.isEmpty() ||
                v.titleSanskrit.contains(q, ignoreCase = true) ||
                v.titleHindi.contains(q, ignoreCase = true) ||
                v.titleEnglish.contains(q, ignoreCase = true) ||
                v.shlokaSanskrit.contains(q, ignoreCase = true) ||
                v.arthHindi.contains(q, ignoreCase = true) ||
                v.meaningEnglish.contains(q, ignoreCase = true) ||
                v.domainCategory.contains(q, ignoreCase = true) ||
                v.verseReference.contains(q, ignoreCase = true)
            matchesBookmark && matchesQuery
        }
    }

    Card(
        modifier = modifier
            .fillMaxWidth()
            .testTag("canonical_shastra_card_${activeSpec?.granthaCode ?: "ALL"}"),
        shape = RoundedCornerShape(16.dp),
        colors = CardDefaults.cardColors(containerColor = ShastraCardBg),
        border = BorderStroke(1.dp, ShastraGold.copy(alpha = 0.45f))
    ) {
        Column(
            modifier = Modifier
                .fillMaxWidth()
                .padding(14.dp),
            verticalArrangement = Arrangement.spacedBy(12.dp)
        ) {
            // Header Banner
            Row(
                modifier = Modifier.fillMaxWidth(),
                verticalAlignment = Alignment.CenterVertically,
                horizontalArrangement = Arrangement.SpaceBetween
            ) {
                Row(
                    verticalAlignment = Alignment.CenterVertically,
                    horizontalArrangement = Arrangement.spacedBy(10.dp),
                    modifier = Modifier.weight(1f)
                ) {
                    Box(
                        modifier = Modifier
                            .size(40.dp)
                            .clip(RoundedCornerShape(10.dp))
                            .background(ShastraGold.copy(alpha = 0.16f)),
                        contentAlignment = Alignment.Center
                    ) {
                        Icon(
                            imageVector = Icons.AutoMirrored.Filled.MenuBook,
                            contentDescription = "Canonical Shastra Codex",
                            tint = ShastraGold,
                            modifier = Modifier.size(22.dp)
                        )
                    }
                    Column {
                        Text(
                            text = activeSpec?.headerTitle
                                ?: "२६ महाग्रन्थ संहिता • 26 Canonical Jyotish Shastras (#39–#64)",
                            color = ShastraGold,
                            fontSize = 15.sp,
                            fontWeight = FontWeight.ExtraBold
                        )
                        Text(
                            text = activeSpec?.subtitle
                                ?: "Sanskrit (संस्कृत) • Hindi (हिन्दी) • English Room SQLite Edition",
                            color = ShastraMutedText,
                            fontSize = 11.sp
                        )
                    }
                }

                Surface(
                    shape = RoundedCornerShape(8.dp),
                    color = ShastraGold.copy(alpha = 0.15f),
                    border = BorderStroke(1.dp, ShastraGold.copy(alpha = 0.4f))
                ) {
                    Text(
                        text = activeSpec?.systemBadge ?: "26 SHASTRAS • SQLITE",
                        color = ShastraGold,
                        fontSize = 9.sp,
                        fontWeight = FontWeight.Bold,
                        modifier = Modifier.padding(horizontal = 8.dp, vertical = 4.dp)
                    )
                }
            }

            // Grantha Filter Chips or Author Lineage Bar
            if (granthaSpec == null) {
                Row(
                    modifier = Modifier
                        .fillMaxWidth()
                        .horizontalScroll(rememberScrollState()),
                    horizontalArrangement = Arrangement.spacedBy(6.dp)
                ) {
                    FilterChip(
                        selected = selectedGrantha == null,
                        onClick = { selectedGrantha = null },
                        label = { Text("Matched Shastras (${chartMatchedAllVerses.size})", fontSize = 11.sp) }
                    )
                    matchedSpecs.forEach { spec ->
                        val specCount = chartMatchedAllVerses.count { it.granthaCode == spec.granthaCode }
                        FilterChip(
                            selected = selectedGrantha == spec,
                            onClick = { selectedGrantha = spec },
                            label = { Text("${spec.granthaOrder}. ${spec.tabTitle} ($specCount)", fontSize = 11.sp) }
                        )
                    }
                }
            } else {
                Surface(
                    modifier = Modifier.fillMaxWidth(),
                    shape = RoundedCornerShape(10.dp),
                    color = ShastraDarkBg.copy(alpha = 0.7f),
                    border = BorderStroke(1.dp, ShastraGold.copy(alpha = 0.22f))
                ) {
                    Column(
                        modifier = Modifier
                            .fillMaxWidth()
                            .padding(horizontal = 12.dp, vertical = 8.dp),
                        verticalArrangement = Arrangement.spacedBy(3.dp)
                    ) {
                        Text(
                            text = "आचार्य/प्रणेता: ${granthaSpec.authorSanskrit}",
                            color = Color(0xFFFFE082),
                            fontSize = 11.sp,
                            fontWeight = FontWeight.SemiBold
                        )
                        Text(
                            text = "${displayedVerses.size} Chart-Matched Adhyaya Sutras",
                            color = ShastraMutedText,
                            fontSize = 11.sp
                        )
                    }
                }
            }

            // 4-Way Trilingual Selector + Bookmark Filter
            Row(
                modifier = Modifier
                    .fillMaxWidth()
                    .horizontalScroll(rememberScrollState()),
                horizontalArrangement = Arrangement.spacedBy(8.dp),
                verticalAlignment = Alignment.CenterVertically
            ) {
                BphsLanguageFilter.entries.forEach { lang ->
                    val isSelected = selectedLanguage == lang
                    FilterChip(
                        selected = isSelected,
                        onClick = { selectedLanguage = lang },
                        label = {
                            Text(
                                text = lang.chipLabel,
                                fontSize = 11.sp,
                                fontWeight = if (isSelected) FontWeight.Bold else FontWeight.Normal
                            )
                        },
                        colors = FilterChipDefaults.filterChipColors(
                            selectedContainerColor = ShastraGold.copy(alpha = 0.22f),
                            selectedLabelColor = ShastraGold
                        ),
                        modifier = Modifier.testTag("deca_lang_${lang.name}")
                    )
                }

                FilterChip(
                    selected = bookmarkedOnly,
                    onClick = { bookmarkedOnly = !bookmarkedOnly },
                    label = {
                        Text(
                            text = if (bookmarkedOnly) "★ Saved Only" else "☆ Saved",
                            fontSize = 11.sp
                        )
                    }
                )

                FilterChip(
                    selected = expandAllVerses,
                    onClick = {
                        expandAllVerses = !expandAllVerses
                        expandedVerseMap.clear()
                    },
                    label = {
                        Text(
                            text = if (expandAllVerses) "Headings Only" else "Expand All",
                            fontSize = 11.sp
                        )
                    }
                )
            }

            // Search Bar
            OutlinedTextField(
                value = searchQuery,
                onValueChange = { searchQuery = it },
                modifier = Modifier
                    .fillMaxWidth()
                    .testTag("deca_shastra_search_input"),
                singleLine = true,
                placeholder = {
                    Text(
                        "Search Sanskrit श्लोक / सूत्र, Hindi भावार्थ, or English commentary...",
                        fontSize = 12.sp,
                        color = ShastraMutedText
                    )
                },
                leadingIcon = {
                    Icon(
                        imageVector = Icons.Default.Search,
                        contentDescription = "Search Shastra",
                        tint = ShastraGold
                    )
                },
                colors = OutlinedTextFieldDefaults.colors(
                    focusedBorderColor = ShastraGold,
                    unfocusedBorderColor = ShastraGold.copy(alpha = 0.3f),
                    focusedTextColor = Color.White,
                    unfocusedTextColor = Color.White
                )
            )

            // Verses List (Strict Heading-First -> Tap to Expand)
            if (displayedVerses.isEmpty()) {
                Surface(
                    modifier = Modifier.fillMaxWidth(),
                    shape = RoundedCornerShape(12.dp),
                    color = ShastraDarkBg.copy(alpha = 0.75f),
                    border = BorderStroke(1.dp, ShastraGold.copy(alpha = 0.25f))
                ) {
                    Text(
                        text = "No verses in this Grantha match your birth chart.",
                        color = ShastraMutedText,
                        fontSize = 12.sp,
                        modifier = Modifier.padding(16.dp)
                    )
                }
            }
            displayedVerses.forEach { verse ->
                val liveVerdict = remember(verse, parsed) {
                    DecaGranthasCanonicalCorpus.evaluateVerseForChart(verse, parsed)
                }
                val matchEvaluation = remember(verse, parsed) {
                    ShastraChartMatchEvaluator.evaluate(
                        chartRuleKey = verse.chartRuleKey,
                        verseRef = verse.verseReference,
                        titleEnglish = verse.titleEnglish,
                        parsed = parsed
                    )
                }
                val specForVerse = CanonicalGranthaSpec.fromGranthaCode(verse.granthaCode)
                val isVerseExpanded = expandedVerseMap[verse.id] ?: expandAllVerses

                Surface(
                    modifier = Modifier
                        .fillMaxWidth()
                        .clickable { expandedVerseMap[verse.id] = !isVerseExpanded },
                    shape = RoundedCornerShape(12.dp),
                    color = ShastraDarkBg.copy(alpha = 0.85f),
                    border = BorderStroke(
                        width = if (isVerseExpanded) 1.3.dp else 1.dp,
                        color = if (isVerseExpanded) ShastraGold.copy(alpha = 0.65f) else ShastraGold.copy(alpha = 0.28f)
                    )
                ) {
                    Column(
                        modifier = Modifier
                            .fillMaxWidth()
                            .padding(12.dp),
                        verticalArrangement = Arrangement.spacedBy(8.dp)
                    ) {
                        // Top Row: Reference Badge + Bookmark + Ask AI + Expand Chevron
                        Row(
                            modifier = Modifier.fillMaxWidth(),
                            horizontalArrangement = Arrangement.SpaceBetween,
                            verticalAlignment = Alignment.CenterVertically
                        ) {
                            Column(modifier = Modifier.weight(1f), verticalArrangement = Arrangement.spacedBy(3.dp)) {
                                Row(
                                    verticalAlignment = Alignment.CenterVertically,
                                    horizontalArrangement = Arrangement.spacedBy(6.dp)
                                ) {
                                    Text(
                                        text = "${specForVerse?.tabTitle ?: verse.granthaCode} • ${verse.verseReference}",
                                        color = ShastraGold,
                                        fontSize = 11.sp,
                                        fontWeight = FontWeight.Bold
                                    )
                                    Surface(
                                        shape = RoundedCornerShape(50),
                                        color = Color(0xFF4DB6AC).copy(alpha = 0.22f),
                                        border = BorderStroke(0.8.dp, Color(0xFF4DB6AC).copy(alpha = 0.6f))
                                    ) {
                                        Text(
                                            text = "✦ ${matchEvaluation.matchReason}",
                                            color = Color(0xFF80CBC4),
                                            fontSize = 8.5.sp,
                                            fontWeight = FontWeight.ExtraBold,
                                            modifier = Modifier.padding(horizontal = 6.dp, vertical = 1.5.dp)
                                        )
                                    }
                                }
                                Text(
                                    text = "${verse.skandhaCode} • ${verse.domainCategory}",
                                    color = Color(0xFF80CBC4),
                                    fontSize = 10.sp,
                                    fontWeight = FontWeight.Medium
                                )
                            }
                            Row(
                                verticalAlignment = Alignment.CenterVertically,
                                horizontalArrangement = Arrangement.spacedBy(2.dp)
                            ) {
                                if (onAskGoogleAi != null) {
                                    IconButton(
                                        onClick = {
                                            onAskGoogleAi(
                                                "${specForVerse?.headerTitle ?: verse.granthaCode} (${verse.verseReference})",
                                                "Explain ${verse.titleEnglish} (${verse.titleSanskrit}) and how it applies to my chart: ${liveVerdict.verdictEnglish}"
                                            )
                                        },
                                        modifier = Modifier.size(34.dp)
                                    ) {
                                        Icon(
                                            imageVector = Icons.Default.AutoAwesome,
                                            contentDescription = "Ask AI about this Sutra",
                                            tint = ShastraGold,
                                            modifier = Modifier.size(17.dp)
                                        )
                                    }
                                }
                                IconButton(
                                    onClick = { onToggleBookmark(verse.id, !verse.isBookmarked) },
                                    modifier = Modifier.size(34.dp)
                                ) {
                                    Icon(
                                        imageVector = if (verse.isBookmarked) Icons.Default.Bookmark else Icons.Default.BookmarkBorder,
                                        contentDescription = "Bookmark Verse",
                                        tint = if (verse.isBookmarked) ShastraGold else ShastraMutedText,
                                        modifier = Modifier.size(17.dp)
                                    )
                                }
                                Icon(
                                    imageVector = if (isVerseExpanded) Icons.Default.ExpandLess else Icons.Default.ExpandMore,
                                    contentDescription = if (isVerseExpanded) "Collapse Shloka" else "Expand Shloka",
                                    tint = ShastraGold,
                                    modifier = Modifier.size(20.dp)
                                )
                            }
                        }

                        // Trilingual Headings
                        Column(verticalArrangement = Arrangement.spacedBy(2.dp)) {
                            if (selectedLanguage == BphsLanguageFilter.ALL_TRILINGUAL || selectedLanguage == BphsLanguageFilter.SANSKRIT) {
                                Text(
                                    text = "संस्कृतम्: ${verse.titleSanskrit}",
                                    color = Color(0xFFFFD54F),
                                    fontFamily = NotoDevanagariFontFamily,
                                    fontSize = 13.sp,
                                    fontWeight = FontWeight.Bold
                                )
                            }
                            if (selectedLanguage == BphsLanguageFilter.ALL_TRILINGUAL || selectedLanguage == BphsLanguageFilter.HINDI) {
                                Text(
                                    text = "हिन्दी: ${verse.titleHindi}",
                                    color = Color(0xFFFFCC80),
                                    fontFamily = NotoDevanagariFontFamily,
                                    fontSize = 12.sp,
                                    fontWeight = FontWeight.SemiBold
                                )
                            }
                            if (selectedLanguage == BphsLanguageFilter.ALL_TRILINGUAL || selectedLanguage == BphsLanguageFilter.ENGLISH) {
                                Text(
                                    text = "English: ${verse.titleEnglish}",
                                    color = Color.White,
                                    fontSize = 12.sp,
                                    fontWeight = FontWeight.SemiBold
                                )
                            }
                            if (!isVerseExpanded) {
                                Text(
                                    text = "Tap heading to read संस्कृत श्लोक, हिन्दी भावार्थ, English & Live Verdict",
                                    color = ShastraMutedText,
                                    fontSize = 10.5.sp
                                )
                            }
                        }

                        AnimatedVisibility(visible = isVerseExpanded) {
                            Column(verticalArrangement = Arrangement.spacedBy(8.dp)) {
                                // 1. Sanskrit Moola Shloka / Sutra Block
                                if (selectedLanguage == BphsLanguageFilter.ALL_TRILINGUAL || selectedLanguage == BphsLanguageFilter.SANSKRIT) {
                                    Surface(
                                        modifier = Modifier.fillMaxWidth(),
                                        shape = RoundedCornerShape(8.dp),
                                        color = Color(0xFF231C0D),
                                        border = BorderStroke(1.dp, Color(0xFFFFD54F).copy(alpha = 0.35f))
                                    ) {
                                        Column(modifier = Modifier.padding(10.dp)) {
                                            Text(
                                                text = "॥ संस्कृत मूल श्लोक / सूत्र (Sanskrit Original & IAST) ॥",
                                                color = Color(0xFFFFD54F),
                                                fontSize = 10.sp,
                                                fontWeight = FontWeight.Bold
                                            )
                                            Spacer(modifier = Modifier.height(4.dp))
                                            Text(
                                                text = verse.shlokaSanskrit,
                                                color = Color(0xFFFFF8E1),
                                                fontSize = 12.5.sp,
                                                fontFamily = NotoDevanagariFontFamily,
                                                lineHeight = 20.sp
                                            )
                                        }
                                    }
                                }

                                // 2. Hindi Bhavartha Block
                                if (selectedLanguage == BphsLanguageFilter.ALL_TRILINGUAL || selectedLanguage == BphsLanguageFilter.HINDI) {
                                    Surface(
                                        modifier = Modifier.fillMaxWidth(),
                                        shape = RoundedCornerShape(8.dp),
                                        color = Color(0xFF1F1914),
                                        border = BorderStroke(1.dp, Color(0xFFFFB74D).copy(alpha = 0.3f))
                                    ) {
                                        Column(modifier = Modifier.padding(10.dp)) {
                                            Text(
                                                text = "॥ हिन्दी भावार्थ एवं शास्त्रीय व्याख्या ॥",
                                                color = Color(0xFFFFB74D),
                                                fontSize = 10.sp,
                                                fontWeight = FontWeight.Bold
                                            )
                                            Spacer(modifier = Modifier.height(4.dp))
                                            Text(
                                                text = verse.arthHindi,
                                                color = Color(0xFFFFF3E0),
                                                fontFamily = NotoDevanagariFontFamily,
                                                fontSize = 12.sp,
                                                lineHeight = 19.sp
                                            )
                                        }
                                    }
                                }

                                // 3. English Translation & Commentary Block
                                if (selectedLanguage == BphsLanguageFilter.ALL_TRILINGUAL || selectedLanguage == BphsLanguageFilter.ENGLISH) {
                                    Surface(
                                        modifier = Modifier.fillMaxWidth(),
                                        shape = RoundedCornerShape(8.dp),
                                        color = Color(0xFF121A24),
                                        border = BorderStroke(1.dp, Color(0xFF64B5F6).copy(alpha = 0.3f))
                                    ) {
                                        Column(modifier = Modifier.padding(10.dp)) {
                                            Text(
                                                text = "ENGLISH TRANSLATION & CLASSICAL COMMENTARY",
                                                color = Color(0xFF90CAF9),
                                                fontSize = 10.sp,
                                                fontWeight = FontWeight.Bold
                                            )
                                            Spacer(modifier = Modifier.height(4.dp))
                                            Text(
                                                text = verse.meaningEnglish,
                                                color = Color(0xFFE3F2FD),
                                                fontSize = 12.sp,
                                                lineHeight = 18.sp
                                            )
                                        }
                                    }
                                }

                                // Live Chart Application Banner (Trilingual)
                                Surface(
                                    modifier = Modifier.fillMaxWidth(),
                                    shape = RoundedCornerShape(8.dp),
                                    color = Color(0xFF0E221B),
                                    border = BorderStroke(1.dp, Color(0xFF4DB6AC).copy(alpha = 0.45f))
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
                                                text = "⚡ जन्मकुण्डली प्रत्यक्ष अनुप्रयोग • LIVE BIRTH CHART VERDICT",
                                                color = Color(0xFF80CBC4),
                                                fontSize = 10.sp,
                                                fontWeight = FontWeight.ExtraBold
                                            )
                                            Surface(
                                                shape = RoundedCornerShape(6.dp),
                                                color = Color(0xFF4DB6AC).copy(alpha = 0.18f)
                                            ) {
                                                Text(
                                                    text = liveVerdict.badgeLabel,
                                                    color = Color(0xFF80CBC4),
                                                    fontSize = 9.sp,
                                                    fontWeight = FontWeight.Bold,
                                                    modifier = Modifier.padding(horizontal = 6.dp, vertical = 2.dp)
                                                )
                                            }
                                        }
                                        if (selectedLanguage == BphsLanguageFilter.ALL_TRILINGUAL || selectedLanguage == BphsLanguageFilter.SANSKRIT) {
                                            Text(
                                                text = "• संस्कृतम्: ${liveVerdict.verdictSanskrit}",
                                                color = Color(0xFFFFE082),
                                                fontSize = 11.sp,
                                                fontStyle = FontStyle.Italic
                                            )
                                        }
                                        if (selectedLanguage == BphsLanguageFilter.ALL_TRILINGUAL || selectedLanguage == BphsLanguageFilter.HINDI) {
                                            Text(
                                                text = "• हिन्दी: ${liveVerdict.verdictHindi}",
                                                color = Color(0xFFE0F2F1),
                                                fontSize = 11.sp
                                            )
                                        }
                                        if (selectedLanguage == BphsLanguageFilter.ALL_TRILINGUAL || selectedLanguage == BphsLanguageFilter.ENGLISH) {
                                            Text(
                                                text = "• English: ${liveVerdict.verdictEnglish}",
                                                color = Color(0xFFB2DFDB),
                                                fontSize = 11.sp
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
