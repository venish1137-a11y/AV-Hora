package com.example.ui.components

import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.clickable
import androidx.compose.foundation.focusable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.heightIn
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.ArrowBack
import androidx.compose.material.icons.automirrored.filled.KeyboardArrowRight
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.material3.minimumInteractiveComponentSize
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.focus.onFocusChanged
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.semantics.Role
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.unit.dp
import com.example.ui.designsystem.AvHoraTheme
import com.example.util.ReadableLifeChapter

/**
 * Maps semantic chapter/studio accents onto the AV-HORA editorial palette
 * (Antique Gold, Muted Bronze, Archival Sage, Astronomical Slate, Warm Ochre, Cinnabar)
 * with verified WCAG AA/AAA contrast on both Warm Ivory (Light) and Deep Espresso (Dark).
 */
@Composable
fun themeAdaptiveAccent(rawHex: Long): Color {
    val c = AvHoraTheme.colors
    return when (rawHex) {
        0xFFD4AF37L -> c.gold      // Antique Gold
        0xFF38BDF8L -> c.info      // Astronomical Slate Blue
        0xFF10B981L -> c.positive  // Archival Botanical Sage
        0xFFF59E0BL -> c.caution   // Controlled Warm Ochre
        0xFFA78BFAL -> c.bronze    // Burnished Muted Bronze
        0xFFEC4899L, 0xFFF472B6L -> c.warning // Controlled Cinnabar Terracotta
        else -> c.gold
    }
}

/**
 * Editorial Page-1 Directory Card for opening a dedicated Second Page Studio
 * (Time & Dashas, 35 Shastras, Harmony & Remedies, Planets & Houses, Yogas & Rules, Systems & Match).
 */
@Composable
fun LifeStudioDirectoryCard(
    title: String,
    subtitle: String,
    badgeText: String,
    icon: ImageVector,
    accentHex: Long,
    onClick: () -> Unit,
    modifier: Modifier = Modifier
) {
    val accent = themeAdaptiveAccent(accentHex)
    val c = AvHoraTheme.colors
    val shape = AvHoraTheme.radius.cardShape
    var isFocused by remember { mutableStateOf(false) }

    Card(
        modifier = modifier
            .fillMaxWidth()
            .onFocusChanged { isFocused = it.isFocused }
            .focusable()
            .border(
                width = if (isFocused) AvHoraTheme.borders.focusWidth else AvHoraTheme.borders.standard,
                color = if (isFocused) c.focusRing else c.border,
                shape = shape
            )
            .clip(shape)
            .clickable(role = Role.Button, onClick = onClick),
        shape = shape,
        colors = CardDefaults.cardColors(containerColor = c.surface),
        elevation = CardDefaults.cardElevation(defaultElevation = AvHoraTheme.shadows.cardElevation)
    ) {
        Row(
            modifier = Modifier
                .fillMaxWidth()
                .heightIn(min = 78.dp)
                .padding(horizontal = 16.dp, vertical = 14.dp),
            verticalAlignment = Alignment.CenterVertically,
            horizontalArrangement = Arrangement.spacedBy(14.dp)
        ) {
            Box(
                modifier = Modifier
                    .size(44.dp)
                    .clip(AvHoraTheme.radius.buttonShape)
                    .background(accent.copy(alpha = if (c.isDark) 0.14f else 0.10f))
                    .border(
                        AvHoraTheme.borders.hairline,
                        accent.copy(alpha = 0.36f),
                        AvHoraTheme.radius.buttonShape
                    ),
                contentAlignment = Alignment.Center
            ) {
                Icon(
                    imageVector = icon,
                    contentDescription = title,
                    tint = accent,
                    modifier = Modifier.size(AvHoraTheme.icons.md)
                )
            }

            Column(
                modifier = Modifier.weight(1f),
                verticalArrangement = Arrangement.spacedBy(4.dp)
            ) {
                Surface(
                    color = accent.copy(alpha = if (c.isDark) 0.14f else 0.10f),
                    shape = AvHoraTheme.radius.pillShape,
                    border = BorderStroke(AvHoraTheme.borders.hairline, accent.copy(alpha = 0.28f))
                ) {
                    Text(
                        text = badgeText,
                        style = AvHoraTheme.typography.caption,
                        fontWeight = FontWeight.SemiBold,
                        color = accent,
                        modifier = Modifier.padding(horizontal = 8.dp, vertical = 2.dp)
                    )
                }
                Text(
                    text = title,
                    style = AvHoraTheme.typography.editorialSubheading,
                    color = c.inkPrimary,
                    maxLines = 1,
                    overflow = TextOverflow.Ellipsis
                )
                Text(
                    text = subtitle,
                    style = AvHoraTheme.typography.bodyCompact,
                    color = c.inkSecondary,
                    maxLines = 2,
                    overflow = TextOverflow.Ellipsis
                )
            }

            Icon(
                imageVector = Icons.AutoMirrored.Filled.KeyboardArrowRight,
                contentDescription = "Open $title",
                tint = c.gold,
                modifier = Modifier.size(AvHoraTheme.icons.lg)
            )
        }
    }
}

/**
 * Editorial Page-1 Title Row for each of the 10 Coordinated Life Chapters.
 */
@Composable
fun LifeChapterDirectoryCard(
    chapter: ReadableLifeChapter,
    onClick: () -> Unit,
    modifier: Modifier = Modifier
) {
    val accent = themeAdaptiveAccent(chapter.accentHex)
    val activeAccent = AvHoraTheme.colors.gold
    val c = AvHoraTheme.colors
    val shape = AvHoraTheme.radius.cardShape
    val cleanTitle = chapter.title.substringAfter(". ").ifBlank { chapter.title }
    var isFocused by remember { mutableStateOf(false) }

    Card(
        modifier = modifier
            .fillMaxWidth()
            .onFocusChanged { isFocused = it.isFocused }
            .focusable()
            .border(
                width = when {
                    isFocused -> AvHoraTheme.borders.focusWidth
                    chapter.timingWindow.isCurrentlyActive -> AvHoraTheme.borders.emphasis
                    else -> AvHoraTheme.borders.standard
                },
                color = when {
                    isFocused -> c.focusRing
                    chapter.timingWindow.isCurrentlyActive -> activeAccent.copy(alpha = 0.55f)
                    else -> c.border
                },
                shape = shape
            )
            .clip(shape)
            .clickable(role = Role.Button, onClick = onClick)
            .testTag("life_chapter_title_card_${chapter.chapterNumber}"),
        shape = shape,
        colors = CardDefaults.cardColors(containerColor = c.surface),
        elevation = CardDefaults.cardElevation(defaultElevation = AvHoraTheme.shadows.cardElevation)
    ) {
        Row(
            modifier = Modifier
                .fillMaxWidth()
                .heightIn(min = 84.dp)
                .padding(horizontal = 16.dp, vertical = 14.dp),
            verticalAlignment = Alignment.CenterVertically,
            horizontalArrangement = Arrangement.spacedBy(14.dp)
        ) {
            Box(
                modifier = Modifier
                    .size(42.dp)
                    .clip(AvHoraTheme.radius.buttonShape)
                    .background(accent.copy(alpha = if (c.isDark) 0.14f else 0.10f))
                    .border(
                        AvHoraTheme.borders.hairline,
                        accent.copy(alpha = 0.36f),
                        AvHoraTheme.radius.buttonShape
                    ),
                contentAlignment = Alignment.Center
            ) {
                Text(
                    text = chapter.chapterNumber.toString().padStart(2, '0'),
                    style = AvHoraTheme.typography.numericTabular,
                    fontWeight = FontWeight.Bold,
                    color = accent
                )
            }

            Column(
                modifier = Modifier.weight(1f),
                verticalArrangement = Arrangement.spacedBy(4.dp)
            ) {
                Row(
                    horizontalArrangement = Arrangement.spacedBy(6.dp),
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    Surface(
                        color = accent.copy(alpha = if (c.isDark) 0.14f else 0.09f),
                        shape = AvHoraTheme.radius.pillShape,
                        border = BorderStroke(AvHoraTheme.borders.hairline, accent.copy(alpha = 0.25f))
                    ) {
                        Text(
                            text = chapter.badge,
                            style = AvHoraTheme.typography.caption,
                            fontWeight = FontWeight.SemiBold,
                            color = accent,
                            maxLines = 1,
                            overflow = TextOverflow.Ellipsis,
                            modifier = Modifier.padding(horizontal = 8.dp, vertical = 2.dp)
                        )
                    }
                    if (chapter.timingWindow.isCurrentlyActive) {
                        Surface(
                            color = c.goldContainer,
                            shape = AvHoraTheme.radius.pillShape,
                            border = BorderStroke(AvHoraTheme.borders.hairline, c.borderAccent)
                        ) {
                            Text(
                                text = "ACTIVE PERIOD",
                                style = AvHoraTheme.typography.inscriptionOverline,
                                color = activeAccent,
                                modifier = Modifier.padding(horizontal = 7.dp, vertical = 2.dp)
                            )
                        }
                    }
                }
                Text(
                    text = cleanTitle,
                    style = AvHoraTheme.typography.editorialSubheading,
                    color = c.inkPrimary,
                    maxLines = 2,
                    overflow = TextOverflow.Ellipsis
                )
                Text(
                    text = chapter.quickSummary,
                    style = AvHoraTheme.typography.bodyCompact,
                    color = c.inkSecondary,
                    maxLines = 2,
                    overflow = TextOverflow.Ellipsis
                )
            }

            Icon(
                imageVector = Icons.AutoMirrored.Filled.KeyboardArrowRight,
                contentDescription = "Open Chapter ${chapter.chapterNumber}",
                tint = c.gold,
                modifier = Modifier.size(AvHoraTheme.icons.lg)
            )
        }
    }
}

/**
 * Editorial Second-Page Top Navigation Bar with accessible 48dp Back button and AV-HORA tokens.
 */
@Composable
fun LifeInsightsDetailTopBar(
    title: String,
    subtitle: String,
    badgeText: String,
    accentHex: Long,
    onBack: () -> Unit,
    modifier: Modifier = Modifier
) {
    val accent = themeAdaptiveAccent(accentHex)
    val c = AvHoraTheme.colors
    val shape = AvHoraTheme.radius.cardShape

    Surface(
        color = c.surface,
        tonalElevation = AvHoraTheme.shadows.cardElevation,
        shape = shape,
        border = BorderStroke(AvHoraTheme.borders.standard, c.borderAccent),
        modifier = modifier
            .fillMaxWidth()
            .testTag("life_insights_detail_top_bar")
    ) {
        Row(
            modifier = Modifier
                .fillMaxWidth()
                .padding(horizontal = 8.dp, vertical = 10.dp),
            verticalAlignment = Alignment.CenterVertically
        ) {
            IconButton(
                onClick = onBack,
                modifier = Modifier
                    .minimumInteractiveComponentSize()
                    .size(48.dp)
                    .testTag("life_insights_detail_back_button")
            ) {
                Icon(
                    imageVector = Icons.AutoMirrored.Filled.ArrowBack,
                    contentDescription = "Back to Life Insights",
                    tint = c.gold
                )
            }
            Spacer(modifier = Modifier.width(6.dp))
            Column(
                modifier = Modifier.weight(1f),
                verticalArrangement = Arrangement.spacedBy(2.dp)
            ) {
                Surface(
                    color = accent.copy(alpha = if (c.isDark) 0.14f else 0.10f),
                    shape = AvHoraTheme.radius.pillShape,
                    border = BorderStroke(AvHoraTheme.borders.hairline, accent.copy(alpha = 0.28f))
                ) {
                    Text(
                        text = badgeText,
                        style = AvHoraTheme.typography.caption,
                        fontWeight = FontWeight.SemiBold,
                        color = accent,
                        modifier = Modifier.padding(horizontal = 8.dp, vertical = 2.dp)
                    )
                }
                Text(
                    text = title,
                    style = AvHoraTheme.typography.editorialHeading,
                    color = c.inkPrimary,
                    maxLines = 2,
                    overflow = TextOverflow.Ellipsis
                )
                Text(
                    text = subtitle,
                    style = AvHoraTheme.typography.caption,
                    color = c.inkSecondary,
                    maxLines = 1,
                    overflow = TextOverflow.Ellipsis
                )
            }
        }
    }
}
