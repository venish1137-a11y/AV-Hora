package com.example.ui.components

import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.clickable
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
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.ArrowBack
import androidx.compose.material.icons.automirrored.filled.KeyboardArrowRight
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.luminance
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.util.ReadableLifeChapter

/**
 * Returns a crisp, WCAG-legible jewel accent tailored to BOTH Dark Cosmic Theme
 * and Light Sacred Parchment Theme so badges, icons, and borders never wash out.
 */
@Composable
fun themeAdaptiveAccent(rawHex: Long): Color {
    val isDark = MaterialTheme.colorScheme.surface.luminance() < 0.5f
    return when (rawHex) {
        0xFFD4AF37L -> if (isDark) Color(0xFFE5C158) else Color(0xFF9A6700) // Gold / Deep Temple Amber
        0xFF38BDF8L -> if (isDark) Color(0xFF56CCF2) else Color(0xFF0369A1) // Celestial Sky / Deep Ocean
        0xFF10B981L -> if (isDark) Color(0xFF34D399) else Color(0xFF047857) // Emerald / Deep Jade
        0xFFF59E0BL -> if (isDark) Color(0xFFFBBF24) else Color(0xFFB45309) // Saffron / Deep Ochre
        0xFFA78BFAL -> if (isDark) Color(0xFFB79CFF) else Color(0xFF6D28D9) // Violet / Deep Indigo
        0xFFEC4899L, 0xFFF472B6L -> if (isDark) Color(0xFFF472B6) else Color(0xFFBE185D) // Rose / Deep Crimson
        else -> if (isDark) Color(rawHex) else MaterialTheme.colorScheme.primary
    }
}

/**
 * Clean Page-1 Directory Card for opening a dedicated Second Page Studio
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
    val isDark = MaterialTheme.colorScheme.surface.luminance() < 0.5f

    Card(
        modifier = modifier
            .fillMaxWidth()
            .border(
                width = 1.dp,
                color = if (isDark) accent.copy(alpha = 0.38f) else accent.copy(alpha = 0.28f),
                shape = RoundedCornerShape(18.dp)
            )
            .clip(RoundedCornerShape(18.dp))
            .clickable(onClick = onClick),
        shape = RoundedCornerShape(18.dp),
        colors = CardDefaults.cardColors(
            containerColor = MaterialTheme.colorScheme.surface
        ),
        elevation = CardDefaults.cardElevation(defaultElevation = if (isDark) 0.dp else 1.5.dp)
    ) {
        Row(
            modifier = Modifier
                .fillMaxWidth()
                .heightIn(min = 76.dp)
                .padding(horizontal = 14.dp, vertical = 14.dp),
            verticalAlignment = Alignment.CenterVertically,
            horizontalArrangement = Arrangement.spacedBy(14.dp)
        ) {
            Box(
                modifier = Modifier
                    .size(46.dp)
                    .clip(RoundedCornerShape(14.dp))
                    .background(accent.copy(alpha = if (isDark) 0.16f else 0.12f))
                    .border(1.dp, accent.copy(alpha = 0.35f), RoundedCornerShape(14.dp)),
                contentAlignment = Alignment.Center
            ) {
                Icon(
                    imageVector = icon,
                    contentDescription = title,
                    tint = accent,
                    modifier = Modifier.size(22.dp)
                )
            }

            Column(
                modifier = Modifier.weight(1f),
                verticalArrangement = Arrangement.spacedBy(4.dp)
            ) {
                Surface(
                    color = accent.copy(alpha = if (isDark) 0.16f else 0.11f),
                    shape = RoundedCornerShape(999.dp)
                ) {
                    Text(
                        text = badgeText,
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
                    color = MaterialTheme.colorScheme.onSurface,
                    maxLines = 1,
                    overflow = TextOverflow.Ellipsis
                )
                Text(
                    text = subtitle,
                    style = MaterialTheme.typography.bodySmall,
                    lineHeight = 18.sp,
                    color = MaterialTheme.colorScheme.onSurfaceVariant,
                    maxLines = 2,
                    overflow = TextOverflow.Ellipsis
                )
            }

            Icon(
                imageVector = Icons.AutoMirrored.Filled.KeyboardArrowRight,
                contentDescription = "Open $title",
                tint = accent,
                modifier = Modifier.size(24.dp)
            )
        }
    }
}

/**
 * Clean Page-1 Title Row for each of the 10 Coordinated Life Chapters.
 * Tapping opens the full dedicated Chapter Detail Second Page with all Planetary Position Results,
 * Active Timing, Matched Shastra Proof, Takeaways, and Technical Notes.
 */
@Composable
fun LifeChapterDirectoryCard(
    chapter: ReadableLifeChapter,
    onClick: () -> Unit,
    modifier: Modifier = Modifier
) {
    val accent = themeAdaptiveAccent(chapter.accentHex)
    val activeAccent = themeAdaptiveAccent(0xFF38BDF8L)
    val isDark = MaterialTheme.colorScheme.surface.luminance() < 0.5f
    val cleanTitle = chapter.title.substringAfter(". ").ifBlank { chapter.title }

    Card(
        modifier = modifier
            .fillMaxWidth()
            .border(
                width = if (chapter.timingWindow.isCurrentlyActive) 1.25.dp else 0.9.dp,
                color = if (chapter.timingWindow.isCurrentlyActive) {
                    activeAccent.copy(alpha = 0.55f)
                } else {
                    MaterialTheme.colorScheme.outlineVariant
                },
                shape = RoundedCornerShape(18.dp)
            )
            .clip(RoundedCornerShape(18.dp))
            .clickable(onClick = onClick)
            .testTag("life_chapter_title_card_${chapter.chapterNumber}"),
        shape = RoundedCornerShape(18.dp),
        colors = CardDefaults.cardColors(
            containerColor = MaterialTheme.colorScheme.surface
        ),
        elevation = CardDefaults.cardElevation(defaultElevation = if (isDark) 0.dp else 1.5.dp)
    ) {
        Row(
            modifier = Modifier
                .fillMaxWidth()
                .heightIn(min = 82.dp)
                .padding(horizontal = 14.dp, vertical = 14.dp),
            verticalAlignment = Alignment.CenterVertically,
            horizontalArrangement = Arrangement.spacedBy(12.dp)
        ) {
            Box(
                modifier = Modifier
                    .size(42.dp)
                    .clip(RoundedCornerShape(12.dp))
                    .background(accent.copy(alpha = if (isDark) 0.18f else 0.12f))
                    .border(1.dp, accent.copy(alpha = 0.40f), RoundedCornerShape(12.dp)),
                contentAlignment = Alignment.Center
            ) {
                Text(
                    text = chapter.chapterNumber.toString().padStart(2, '0'),
                    style = MaterialTheme.typography.titleSmall,
                    fontWeight = FontWeight.ExtraBold,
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
                        color = accent.copy(alpha = if (isDark) 0.16f else 0.10f),
                        shape = RoundedCornerShape(999.dp)
                    ) {
                        Text(
                            text = chapter.badge,
                            style = MaterialTheme.typography.labelSmall,
                            fontWeight = FontWeight.Bold,
                            color = accent,
                            maxLines = 1,
                            overflow = TextOverflow.Ellipsis,
                            modifier = Modifier.padding(horizontal = 8.dp, vertical = 2.dp)
                        )
                    }
                    if (chapter.timingWindow.isCurrentlyActive) {
                        Surface(
                            color = activeAccent.copy(alpha = if (isDark) 0.20f else 0.14f),
                            shape = RoundedCornerShape(999.dp)
                        ) {
                            Text(
                                text = "★ ACTIVE",
                                style = MaterialTheme.typography.labelSmall,
                                fontWeight = FontWeight.ExtraBold,
                                color = activeAccent,
                                modifier = Modifier.padding(horizontal = 7.dp, vertical = 2.dp)
                            )
                        }
                    }
                }
                Text(
                    text = cleanTitle,
                    style = MaterialTheme.typography.titleSmall,
                    fontWeight = FontWeight.Bold,
                    color = MaterialTheme.colorScheme.onSurface,
                    maxLines = 2,
                    overflow = TextOverflow.Ellipsis
                )
                Text(
                    text = chapter.quickSummary,
                    style = MaterialTheme.typography.bodySmall,
                    lineHeight = 18.sp,
                    color = MaterialTheme.colorScheme.onSurfaceVariant,
                    maxLines = 2,
                    overflow = TextOverflow.Ellipsis
                )
            }

            Icon(
                imageVector = Icons.AutoMirrored.Filled.KeyboardArrowRight,
                contentDescription = "Open Chapter ${chapter.chapterNumber}",
                tint = accent,
                modifier = Modifier.size(24.dp)
            )
        }
    }
}

/**
 * Crisp Second-Page Top Navigation Bar with accessible 48dp Back button and theme-adapted accents.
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
    val isDark = MaterialTheme.colorScheme.surface.luminance() < 0.5f

    Surface(
        color = MaterialTheme.colorScheme.surface,
        tonalElevation = 3.dp,
        shape = RoundedCornerShape(18.dp),
        modifier = modifier
            .fillMaxWidth()
            .border(
                width = 1.dp,
                color = accent.copy(alpha = if (isDark) 0.42f else 0.30f),
                shape = RoundedCornerShape(18.dp)
            )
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
                    .size(48.dp)
                    .testTag("life_insights_detail_back_button")
            ) {
                Icon(
                    imageVector = Icons.AutoMirrored.Filled.ArrowBack,
                    contentDescription = "Back to Life Insights",
                    tint = accent
                )
            }
            Spacer(modifier = Modifier.width(4.dp))
            Column(
                modifier = Modifier.weight(1f),
                verticalArrangement = Arrangement.spacedBy(2.dp)
            ) {
                Surface(
                    color = accent.copy(alpha = if (isDark) 0.16f else 0.12f),
                    shape = RoundedCornerShape(999.dp)
                ) {
                    Text(
                        text = badgeText,
                        style = MaterialTheme.typography.labelSmall,
                        fontWeight = FontWeight.Bold,
                        color = accent,
                        modifier = Modifier.padding(horizontal = 8.dp, vertical = 2.dp)
                    )
                }
                Text(
                    text = title,
                    style = MaterialTheme.typography.titleMedium,
                    fontWeight = FontWeight.Bold,
                    color = MaterialTheme.colorScheme.onSurface,
                    maxLines = 2,
                    overflow = TextOverflow.Ellipsis
                )
                Text(
                    text = subtitle,
                    style = MaterialTheme.typography.labelSmall,
                    color = MaterialTheme.colorScheme.onSurfaceVariant,
                    maxLines = 1,
                    overflow = TextOverflow.Ellipsis
                )
            }
        }
    }
}
