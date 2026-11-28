package com.example.ui.designsystem

import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.clickable
import androidx.compose.foundation.focusable
import androidx.compose.foundation.horizontalScroll
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.ColumnScope
import androidx.compose.foundation.layout.ExperimentalLayoutApi
import androidx.compose.foundation.layout.FlowRow
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.defaultMinSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.rememberScrollState
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.MenuBook
import androidx.compose.material.icons.filled.ArrowDownward
import androidx.compose.material.icons.filled.ArrowUpward
import androidx.compose.material3.HorizontalDivider
import androidx.compose.material3.Icon
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.Immutable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.focus.onFocusChanged
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.semantics.Role
import androidx.compose.ui.semantics.heading
import androidx.compose.ui.semantics.semantics
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.unit.Dp
import androidx.compose.ui.unit.dp

// =============================================================================
// 1. REUSABLE ANALYTICAL CARD
// =============================================================================

@Composable
fun AvHoraAnalyticalCard(
    title: String,
    modifier: Modifier = Modifier,
    overline: String? = null,
    subtitle: String? = null,
    badgeText: String? = null,
    badgeTone: AvHoraTone = AvHoraTone.GOLD,
    leadingIcon: ImageVector? = null,
    highlighted: Boolean = false,
    tooltipTitle: String? = null,
    tooltipBody: String? = null,
    tooltipDevanagari: String? = null,
    sourceFooter: String? = null,
    testTag: String? = null,
    content: @Composable ColumnScope.() -> Unit
) {
    val c = AvHoraTheme.colors
    val cardTokens = AvHoraTheme.cards

    Surface(
        shape = cardTokens.shape,
        color = cardTokens.background,
        shadowElevation = cardTokens.elevation,
        border = BorderStroke(
            width = if (highlighted) AvHoraTheme.borders.emphasis else AvHoraTheme.borders.standard,
            color = if (highlighted) cardTokens.accentBorderColor else cardTokens.borderColor
        ),
        modifier = modifier
            .fillMaxWidth()
            .then(if (testTag != null) Modifier.testTag(testTag) else Modifier)
    ) {
        Column(
            modifier = Modifier
                .fillMaxWidth()
                .padding(cardTokens.contentPadding),
            verticalArrangement = Arrangement.spacedBy(AvHoraTheme.spacing.sm)
        ) {
            Row(
                modifier = Modifier.fillMaxWidth(),
                verticalAlignment = Alignment.Top,
                horizontalArrangement = Arrangement.spacedBy(AvHoraTheme.spacing.sm)
            ) {
                if (leadingIcon != null) {
                    Box(
                        modifier = Modifier
                            .size(AvHoraTheme.icons.badgeContainer)
                            .clip(AvHoraTheme.radius.buttonShape)
                            .background(c.goldContainer)
                            .border(
                                AvHoraTheme.borders.hairline,
                                c.borderAccent,
                                AvHoraTheme.radius.buttonShape
                            ),
                        contentAlignment = Alignment.Center
                    ) {
                        Icon(
                            imageVector = leadingIcon,
                            contentDescription = null,
                            tint = c.gold,
                            modifier = Modifier.size(AvHoraTheme.icons.md)
                        )
                    }
                }

                Column(
                    modifier = Modifier.weight(1f),
                    verticalArrangement = Arrangement.spacedBy(3.dp)
                ) {
                    if (!overline.isNullOrBlank()) {
                        Text(
                            text = overline.uppercase(),
                            style = AvHoraTheme.typography.inscriptionOverline,
                            color = c.bronze
                        )
                    }
                    Text(
                        text = title,
                        style = AvHoraTheme.typography.editorialHeading,
                        color = c.inkPrimary,
                        modifier = Modifier.semantics { heading() }
                    )
                    if (!subtitle.isNullOrBlank()) {
                        Text(
                            text = subtitle,
                            style = AvHoraTheme.typography.bodyCompact,
                            color = c.inkSecondary
                        )
                    }
                }

                if (!tooltipTitle.isNullOrBlank() && !tooltipBody.isNullOrBlank()) {
                    AvHoraTooltip(
                        title = tooltipTitle,
                        body = tooltipBody,
                        devanagariTerm = tooltipDevanagari
                    )
                }
            }

            if (!badgeText.isNullOrBlank()) {
                AvHoraStatusBadge(text = badgeText, tone = badgeTone)
            }

            HorizontalDivider(
                color = c.borderSubtle,
                thickness = AvHoraTheme.borders.hairline
            )

            Column(
                modifier = Modifier.fillMaxWidth(),
                verticalArrangement = Arrangement.spacedBy(AvHoraTheme.spacing.sm),
                content = content
            )

            if (!sourceFooter.isNullOrBlank()) {
                HorizontalDivider(
                    color = c.borderSubtle,
                    thickness = AvHoraTheme.borders.hairline
                )
                Text(
                    text = sourceFooter,
                    style = AvHoraTheme.typography.caption,
                    color = c.inkMuted
                )
            }
        }
    }
}

// =============================================================================
// 2. REUSABLE ANALYTICAL METRIC TILE (Tabular Astronomical Readout)
// =============================================================================

@Composable
fun AvHoraMetricTile(
    label: String,
    value: String,
    modifier: Modifier = Modifier,
    supportingText: String? = null,
    statusText: String? = null,
    tone: AvHoraTone = AvHoraTone.GOLD,
    devanagariSublabel: String? = null
) {
    val c = AvHoraTheme.colors
    val tc = resolveToneColors(tone)

    Surface(
        shape = AvHoraTheme.radius.cardShape,
        color = c.surfaceSubtle,
        border = BorderStroke(AvHoraTheme.borders.hairline, c.border),
        modifier = modifier
    ) {
        Column(
            modifier = Modifier
                .fillMaxWidth()
                .padding(horizontal = 14.dp, vertical = 12.dp),
            verticalArrangement = Arrangement.spacedBy(4.dp)
        ) {
            Text(
                text = label.uppercase(),
                style = AvHoraTheme.typography.tableHeader,
                color = c.inkMuted,
                maxLines = 1,
                overflow = TextOverflow.Ellipsis
            )
            if (!devanagariSublabel.isNullOrBlank()) {
                Text(
                    text = devanagariSublabel,
                    style = AvHoraTheme.typography.devanagariLabel,
                    color = c.bronze,
                    maxLines = 1,
                    overflow = TextOverflow.Ellipsis
                )
            }
            Text(
                text = value,
                style = AvHoraTheme.typography.numericMetric,
                color = c.inkPrimary,
                maxLines = 1,
                overflow = TextOverflow.Ellipsis
            )
            if (!statusText.isNullOrBlank()) {
                Text(
                    text = statusText,
                    style = AvHoraTheme.typography.caption,
                    fontWeight = FontWeight.SemiBold,
                    color = tc.foreground,
                    maxLines = 1,
                    overflow = TextOverflow.Ellipsis
                )
            }
            if (!supportingText.isNullOrBlank()) {
                Text(
                    text = supportingText,
                    style = AvHoraTheme.typography.bodyCompact,
                    color = c.inkSecondary,
                    maxLines = 2,
                    overflow = TextOverflow.Ellipsis
                )
            }
        }
    }
}

// =============================================================================
// 3. REUSABLE EVIDENCE PANEL (Primary Textual & Astronomical Proof Block)
// =============================================================================

@Composable
fun AvHoraEvidencePanel(
    sourceName: String,
    citationRef: String,
    summary: String,
    modifier: Modifier = Modifier,
    devanagariExcerpt: String? = null,
    astronomicalBasis: String? = null,
    verificationStatus: String? = null,
    statusTone: AvHoraTone = AvHoraTone.POSITIVE,
    onInspectSource: (() -> Unit)? = null,
    testTag: String? = null
) {
    val c = AvHoraTheme.colors
    var isFocused by remember { mutableStateOf(false) }

    Surface(
        shape = AvHoraTheme.radius.panelShape,
        color = c.surfaceSubtle,
        border = BorderStroke(
            width = if (isFocused) AvHoraTheme.borders.focusWidth else AvHoraTheme.borders.standard,
            color = if (isFocused) c.focusRing else c.borderAccent
        ),
        modifier = modifier
            .fillMaxWidth()
            .then(
                if (onInspectSource != null) {
                    Modifier
                        .onFocusChanged { isFocused = it.isFocused }
                        .focusable()
                        .clickable(role = Role.Button, onClick = onInspectSource)
                } else {
                    Modifier
                }
            )
            .then(if (testTag != null) Modifier.testTag(testTag) else Modifier)
    ) {
        Row(modifier = Modifier.fillMaxWidth()) {
            // Subtle architectural bronze-gold vertical rule (editorial research margin mark)
            Box(
                modifier = Modifier
                    .width(3.dp)
                    .defaultMinSize(minHeight = 84.dp)
                    .background(c.gold)
            )
            Column(
                modifier = Modifier
                    .weight(1f)
                    .padding(horizontal = 14.dp, vertical = 12.dp),
                verticalArrangement = Arrangement.spacedBy(8.dp)
            ) {
                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.SpaceBetween,
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    Row(
                        modifier = Modifier.weight(1f),
                        verticalAlignment = Alignment.CenterVertically,
                        horizontalArrangement = Arrangement.spacedBy(6.dp)
                    ) {
                        Icon(
                            imageVector = Icons.AutoMirrored.Filled.MenuBook,
                            contentDescription = null,
                            tint = c.gold,
                            modifier = Modifier.size(AvHoraTheme.icons.xs)
                        )
                        Text(
                            text = "$sourceName · $citationRef",
                            style = AvHoraTheme.typography.caption,
                            fontWeight = FontWeight.SemiBold,
                            color = c.gold,
                            maxLines = 2,
                            overflow = TextOverflow.Ellipsis
                        )
                    }
                    if (!verificationStatus.isNullOrBlank()) {
                        Spacer(modifier = Modifier.width(8.dp))
                        AvHoraStatusBadge(text = verificationStatus, tone = statusTone)
                    }
                }

                if (!devanagariExcerpt.isNullOrBlank()) {
                    Surface(
                        color = c.surface,
                        shape = AvHoraTheme.radius.buttonShape,
                        border = BorderStroke(AvHoraTheme.borders.hairline, c.borderSubtle),
                        modifier = Modifier.fillMaxWidth()
                    ) {
                        Text(
                            text = devanagariExcerpt,
                            style = AvHoraTheme.typography.devanagariVerse,
                            color = c.inkPrimary,
                            modifier = Modifier.padding(horizontal = 12.dp, vertical = 8.dp)
                        )
                    }
                }

                Text(
                    text = summary,
                    style = AvHoraTheme.typography.body,
                    color = c.inkPrimary
                )

                if (!astronomicalBasis.isNullOrBlank()) {
                    HorizontalDivider(color = c.borderSubtle, thickness = AvHoraTheme.borders.hairline)
                    Text(
                        text = astronomicalBasis,
                        style = AvHoraTheme.typography.numericTabular,
                        color = c.inkSecondary
                    )
                }
            }
        }
    }
}

// =============================================================================
// 4. REUSABLE DATA TABLE (Sortable, Tabular Monospace, Accessible)
// =============================================================================

@Immutable
data class AvHoraTableColumn<T>(
    val id: String,
    val title: String,
    val width: Dp,
    val alignment: TextAlign = TextAlign.Start,
    val isMonospace: Boolean = false,
    val sortKey: ((T) -> Comparable<*>)? = null,
    val valueProvider: (T) -> String,
    val toneProvider: ((T) -> AvHoraTone?)? = null
)

@Composable
fun <T> AvHoraDataTable(
    columns: List<AvHoraTableColumn<T>>,
    rows: List<T>,
    modifier: Modifier = Modifier,
    caption: String? = null,
    selectedRowKey: Any? = null,
    rowKeyProvider: ((T) -> Any)? = null,
    onRowClick: ((T) -> Unit)? = null,
    emptyMessage: String = "No analytical records available for the current chart.",
    testTag: String = "av_hora_data_table"
) {
    val t = AvHoraTheme.tables
    val c = AvHoraTheme.colors
    var sortColumnId by remember { mutableStateOf<String?>(null) }
    var sortAscending by remember { mutableStateOf(true) }

    val sortedRows = remember(rows, sortColumnId, sortAscending) {
        val activeCol = columns.firstOrNull { it.id == sortColumnId }
        val keyFn = activeCol?.sortKey
        if (keyFn == null) {
            rows
        } else {
            rows.sortedWith { a, b ->
                @Suppress("UNCHECKED_CAST")
                val cmp = (keyFn(a) as Comparable<Any>).compareTo(keyFn(b) as Any)
                if (sortAscending) cmp else -cmp
            }
        }
    }

    val scrollState = rememberScrollState()

    Surface(
        shape = AvHoraTheme.radius.tableShape,
        color = c.surface,
        border = BorderStroke(AvHoraTheme.borders.standard, c.border),
        shadowElevation = AvHoraTheme.shadows.cardElevation,
        modifier = modifier
            .fillMaxWidth()
            .testTag(testTag)
    ) {
        Column(modifier = Modifier.fillMaxWidth()) {
            if (!caption.isNullOrBlank()) {
                Row(
                    modifier = Modifier
                        .fillMaxWidth()
                        .background(c.surfaceSubtle)
                        .padding(horizontal = 14.dp, vertical = 10.dp),
                    horizontalArrangement = Arrangement.SpaceBetween,
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    Text(
                        text = caption,
                        style = AvHoraTheme.typography.cardTitle,
                        color = c.inkPrimary
                    )
                    Text(
                        text = "${rows.size} entries",
                        style = AvHoraTheme.typography.numericTabular,
                        color = c.inkMuted
                    )
                }
                HorizontalDivider(color = t.dividerColor, thickness = AvHoraTheme.borders.hairline)
            }

            if (sortedRows.isEmpty()) {
                Box(
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(24.dp),
                    contentAlignment = Alignment.Center
                ) {
                    Text(
                        text = emptyMessage,
                        style = AvHoraTheme.typography.bodyCompact,
                        color = c.inkMuted,
                        textAlign = TextAlign.Center
                    )
                }
            } else {
                Column(
                    modifier = Modifier
                        .fillMaxWidth()
                        .horizontalScroll(scrollState)
                ) {
                    // Header row
                    Row(
                        modifier = Modifier
                            .background(t.headerBackground)
                            .defaultMinSize(minHeight = t.headerMinHeight),
                        verticalAlignment = Alignment.CenterVertically
                    ) {
                        columns.forEach { col ->
                            val isSorted = sortColumnId == col.id
                            val canSort = col.sortKey != null
                            Row(
                                modifier = Modifier
                                    .width(col.width)
                                    .defaultMinSize(minHeight = t.headerMinHeight)
                                    .then(
                                        if (canSort) {
                                            Modifier.clickable(role = Role.Button) {
                                                if (sortColumnId == col.id) {
                                                    sortAscending = !sortAscending
                                                } else {
                                                    sortColumnId = col.id
                                                    sortAscending = true
                                                }
                                            }
                                        } else {
                                            Modifier
                                        }
                                    )
                                    .padding(
                                        horizontal = t.cellHorizontalPadding,
                                        vertical = t.cellVerticalPadding
                                    ),
                                verticalAlignment = Alignment.CenterVertically,
                                horizontalArrangement = when (col.alignment) {
                                    TextAlign.End -> Arrangement.End
                                    TextAlign.Center -> Arrangement.Center
                                    else -> Arrangement.Start
                                }
                            ) {
                                Text(
                                    text = col.title.uppercase(),
                                    style = AvHoraTheme.typography.tableHeader,
                                    color = if (isSorted) c.gold else t.headerText,
                                    maxLines = 1,
                                    overflow = TextOverflow.Ellipsis,
                                    textAlign = col.alignment
                                )
                                if (isSorted) {
                                    Spacer(modifier = Modifier.width(4.dp))
                                    Icon(
                                        imageVector = if (sortAscending) Icons.Default.ArrowUpward else Icons.Default.ArrowDownward,
                                        contentDescription = if (sortAscending) "Sorted ascending" else "Sorted descending",
                                        tint = c.gold,
                                        modifier = Modifier.size(13.dp)
                                    )
                                }
                            }
                        }
                    }

                    HorizontalDivider(color = c.border, thickness = AvHoraTheme.borders.standard)

                    // Data rows
                    sortedRows.forEachIndexed { index, row ->
                        val isSelected = selectedRowKey != null && rowKeyProvider?.invoke(row) == selectedRowKey
                        val rowBg = when {
                            isSelected -> t.rowSelectedBackground
                            index % 2 == 0 -> t.rowEvenBackground
                            else -> t.rowOddBackground
                        }

                        Row(
                            modifier = Modifier
                                .background(rowBg)
                                .defaultMinSize(minHeight = t.rowMinHeight)
                                .then(
                                    if (onRowClick != null) {
                                        Modifier
                                            .focusable()
                                            .clickable(role = Role.Button) { onRowClick(row) }
                                    } else {
                                        Modifier
                                    }
                                ),
                            verticalAlignment = Alignment.CenterVertically
                        ) {
                            columns.forEach { col ->
                                val cellValue = col.valueProvider(row)
                                val tone = col.toneProvider?.invoke(row)
                                val cellColor = if (tone != null) {
                                    resolveToneColors(tone).foreground
                                } else {
                                    c.inkPrimary
                                }

                                Box(
                                    modifier = Modifier
                                        .width(col.width)
                                        .padding(
                                            horizontal = t.cellHorizontalPadding,
                                            vertical = t.cellVerticalPadding
                                        ),
                                    contentAlignment = when (col.alignment) {
                                        TextAlign.End -> Alignment.CenterEnd
                                        TextAlign.Center -> Alignment.Center
                                        else -> Alignment.CenterStart
                                    }
                                ) {
                                    Text(
                                        text = cellValue,
                                        style = if (col.isMonospace) {
                                            AvHoraTheme.typography.numericTabular
                                        } else {
                                            AvHoraTheme.typography.tableCell
                                        },
                                        fontWeight = if (tone != null) FontWeight.SemiBold else FontWeight.Normal,
                                        color = cellColor,
                                        textAlign = col.alignment,
                                        maxLines = 2,
                                        overflow = TextOverflow.Ellipsis
                                    )
                                }
                            }
                        }

                        if (index < sortedRows.lastIndex) {
                            HorizontalDivider(
                                color = t.dividerColor,
                                thickness = AvHoraTheme.borders.hairline
                            )
                        }
                    }
                }
            }
        }
    }
}

// =============================================================================
// 5. REUSABLE CHART FRAME (For Kundali, Divisional, SAV & Strength Diagrams)
// =============================================================================

@OptIn(ExperimentalLayoutApi::class)
@Composable
fun AvHoraChartFrame(
    title: String,
    modifier: Modifier = Modifier,
    subtitle: String? = null,
    legendItems: List<Pair<String, AvHoraTone>> = emptyList(),
    chartContent: @Composable () -> Unit
) {
    val c = AvHoraTheme.colors
    val ch = AvHoraTheme.charts

    Surface(
        shape = AvHoraTheme.radius.cardShape,
        color = ch.canvasBackground,
        border = BorderStroke(AvHoraTheme.borders.standard, c.border),
        shadowElevation = AvHoraTheme.shadows.cardElevation,
        modifier = modifier.fillMaxWidth()
    ) {
        Column(
            modifier = Modifier
                .fillMaxWidth()
                .padding(AvHoraTheme.spacing.md),
            verticalArrangement = Arrangement.spacedBy(AvHoraTheme.spacing.sm)
        ) {
            Column(verticalArrangement = Arrangement.spacedBy(2.dp)) {
                Text(
                    text = title,
                    style = AvHoraTheme.typography.editorialSubheading,
                    color = c.inkPrimary
                )
                if (!subtitle.isNullOrBlank()) {
                    Text(
                        text = subtitle,
                        style = AvHoraTheme.typography.bodyCompact,
                        color = c.inkSecondary
                    )
                }
            }

            if (legendItems.isNotEmpty()) {
                FlowRow(
                    horizontalArrangement = Arrangement.spacedBy(8.dp),
                    verticalArrangement = Arrangement.spacedBy(6.dp)
                ) {
                    legendItems.forEach { (label, tone) ->
                        AvHoraStatusBadge(text = label, tone = tone)
                    }
                }
            }

            HorizontalDivider(color = c.borderSubtle, thickness = AvHoraTheme.borders.hairline)

            Box(
                modifier = Modifier.fillMaxWidth(),
                contentAlignment = Alignment.Center
            ) {
                chartContent()
            }
        }
    }
}
