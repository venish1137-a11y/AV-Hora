package com.example.ui.designsystem

import androidx.compose.animation.AnimatedVisibility
import androidx.compose.animation.core.tween
import androidx.compose.animation.expandVertically
import androidx.compose.animation.fadeIn
import androidx.compose.animation.fadeOut
import androidx.compose.animation.shrinkVertically
import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.clickable
import androidx.compose.foundation.focusable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.ColumnScope
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.RowScope
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.defaultMinSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.layout.widthIn
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Close
import androidx.compose.material.icons.filled.ExpandLess
import androidx.compose.material.icons.filled.ExpandMore
import androidx.compose.material.icons.outlined.Info
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.HorizontalDivider
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.OutlinedButton
import androidx.compose.material3.RichTooltip
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
import androidx.compose.material3.TooltipBox
import androidx.compose.material3.TooltipDefaults
import androidx.compose.material3.minimumInteractiveComponentSize
import androidx.compose.material3.rememberTooltipState
import androidx.compose.runtime.Composable
import androidx.compose.runtime.Immutable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.rememberCoroutineScope
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.focus.onFocusChanged
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.semantics.Role
import androidx.compose.ui.semantics.contentDescription
import androidx.compose.ui.semantics.semantics
import androidx.compose.ui.semantics.stateDescription
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.unit.dp
import androidx.compose.ui.window.Dialog
import androidx.compose.ui.window.DialogProperties
import kotlinx.coroutines.launch

enum class AvHoraTone {
    NEUTRAL,
    GOLD,
    BRONZE,
    POSITIVE,
    CAUTION,
    WARNING,
    INFO
}

@Immutable
data class AvHoraToneColors(
    val foreground: Color,
    val container: Color,
    val border: Color
)

@Composable
fun resolveToneColors(tone: AvHoraTone): AvHoraToneColors {
    val c = AvHoraTheme.colors
    return when (tone) {
        AvHoraTone.NEUTRAL -> AvHoraToneColors(
            foreground = c.inkSecondary,
            container = c.surfaceSubtle,
            border = c.border
        )
        AvHoraTone.GOLD -> AvHoraToneColors(
            foreground = c.gold,
            container = c.goldContainer,
            border = c.gold.copy(alpha = 0.42f)
        )
        AvHoraTone.BRONZE -> AvHoraToneColors(
            foreground = c.bronze,
            container = c.bronzeContainer,
            border = c.bronze.copy(alpha = 0.42f)
        )
        AvHoraTone.POSITIVE -> AvHoraToneColors(
            foreground = c.positive,
            container = c.positiveContainer,
            border = c.positive.copy(alpha = 0.40f)
        )
        AvHoraTone.CAUTION -> AvHoraToneColors(
            foreground = c.caution,
            container = c.cautionContainer,
            border = c.caution.copy(alpha = 0.40f)
        )
        AvHoraTone.WARNING -> AvHoraToneColors(
            foreground = c.warning,
            container = c.warningContainer,
            border = c.warning.copy(alpha = 0.42f)
        )
        AvHoraTone.INFO -> AvHoraToneColors(
            foreground = c.info,
            container = c.infoContainer,
            border = c.info.copy(alpha = 0.40f)
        )
    }
}

// =============================================================================
// BUTTONS (Keyboard-Focusable, >= 48dp Touch Target, High-Contrast)
// =============================================================================

@Composable
fun AvHoraPrimaryButton(
    text: String,
    onClick: () -> Unit,
    modifier: Modifier = Modifier,
    leadingIcon: ImageVector? = null,
    enabled: Boolean = true,
    testTag: String? = null
) {
    val c = AvHoraTheme.colors
    val b = AvHoraTheme.buttons
    var isFocused by remember { mutableStateOf(false) }

    Button(
        onClick = onClick,
        enabled = enabled,
        shape = b.shape,
        colors = ButtonDefaults.buttonColors(
            containerColor = c.gold,
            contentColor = c.onGold,
            disabledContainerColor = c.border,
            disabledContentColor = c.inkMuted
        ),
        contentPadding = PaddingValues(horizontal = b.horizontalPadding, vertical = b.verticalPadding),
        modifier = modifier
            .defaultMinSize(minHeight = b.minHeight)
            .onFocusChanged { isFocused = it.isFocused }
            .then(
                if (isFocused) Modifier.border(AvHoraTheme.borders.focusWidth, c.focusRing, b.shape)
                else Modifier
            )
            .then(if (testTag != null) Modifier.testTag(testTag) else Modifier)
    ) {
        if (leadingIcon != null) {
            Icon(
                imageVector = leadingIcon,
                contentDescription = null,
                modifier = Modifier.size(AvHoraTheme.icons.sm)
            )
            Spacer(modifier = Modifier.width(b.iconGap))
        }
        Text(
            text = text,
            style = AvHoraTheme.typography.cardTitle,
            maxLines = 1,
            overflow = TextOverflow.Ellipsis
        )
    }
}

@Composable
fun AvHoraSecondaryButton(
    text: String,
    onClick: () -> Unit,
    modifier: Modifier = Modifier,
    leadingIcon: ImageVector? = null,
    enabled: Boolean = true,
    testTag: String? = null
) {
    val c = AvHoraTheme.colors
    val b = AvHoraTheme.buttons
    var isFocused by remember { mutableStateOf(false) }

    OutlinedButton(
        onClick = onClick,
        enabled = enabled,
        shape = b.shape,
        border = BorderStroke(
            width = if (isFocused) AvHoraTheme.borders.focusWidth else AvHoraTheme.borders.standard,
            color = if (isFocused) c.focusRing else c.borderAccent
        ),
        colors = ButtonDefaults.outlinedButtonColors(
            containerColor = c.surface,
            contentColor = c.inkPrimary,
            disabledContentColor = c.inkMuted
        ),
        contentPadding = PaddingValues(horizontal = b.horizontalPadding, vertical = b.verticalPadding),
        modifier = modifier
            .defaultMinSize(minHeight = b.minHeight)
            .onFocusChanged { isFocused = it.isFocused }
            .then(if (testTag != null) Modifier.testTag(testTag) else Modifier)
    ) {
        if (leadingIcon != null) {
            Icon(
                imageVector = leadingIcon,
                contentDescription = null,
                tint = c.gold,
                modifier = Modifier.size(AvHoraTheme.icons.sm)
            )
            Spacer(modifier = Modifier.width(b.iconGap))
        }
        Text(
            text = text,
            style = AvHoraTheme.typography.cardTitle,
            maxLines = 1,
            overflow = TextOverflow.Ellipsis
        )
    }
}

@Composable
fun AvHoraGhostButton(
    text: String,
    onClick: () -> Unit,
    modifier: Modifier = Modifier,
    leadingIcon: ImageVector? = null,
    tone: AvHoraTone = AvHoraTone.GOLD,
    enabled: Boolean = true,
    testTag: String? = null
) {
    val b = AvHoraTheme.buttons
    val toneColors = resolveToneColors(tone)
    var isFocused by remember { mutableStateOf(false) }

    TextButton(
        onClick = onClick,
        enabled = enabled,
        shape = b.shape,
        colors = ButtonDefaults.textButtonColors(
            contentColor = toneColors.foreground,
            disabledContentColor = AvHoraTheme.colors.inkMuted
        ),
        contentPadding = PaddingValues(horizontal = 12.dp, vertical = 10.dp),
        modifier = modifier
            .defaultMinSize(minHeight = b.compactMinHeight)
            .onFocusChanged { isFocused = it.isFocused }
            .then(
                if (isFocused) Modifier.border(AvHoraTheme.borders.focusWidth, AvHoraTheme.colors.focusRing, b.shape)
                else Modifier
            )
            .then(if (testTag != null) Modifier.testTag(testTag) else Modifier)
    ) {
        if (leadingIcon != null) {
            Icon(
                imageVector = leadingIcon,
                contentDescription = null,
                modifier = Modifier.size(AvHoraTheme.icons.sm)
            )
            Spacer(modifier = Modifier.width(6.dp))
        }
        Text(
            text = text,
            style = AvHoraTheme.typography.cardTitle,
            maxLines = 1,
            overflow = TextOverflow.Ellipsis
        )
    }
}

@Composable
fun AvHoraIconButton(
    icon: ImageVector,
    contentDescription: String,
    onClick: () -> Unit,
    modifier: Modifier = Modifier,
    tint: Color = AvHoraTheme.colors.gold,
    containerColor: Color = AvHoraTheme.colors.surfaceSubtle,
    testTag: String? = null
) {
    val c = AvHoraTheme.colors
    var isFocused by remember { mutableStateOf(false) }

    IconButton(
        onClick = onClick,
        modifier = modifier
            .minimumInteractiveComponentSize()
            .size(AvHoraTheme.icons.touchTargetMin)
            .clip(AvHoraTheme.radius.buttonShape)
            .background(containerColor)
            .border(
                width = if (isFocused) AvHoraTheme.borders.focusWidth else AvHoraTheme.borders.standard,
                color = if (isFocused) c.focusRing else c.border,
                shape = AvHoraTheme.radius.buttonShape
            )
            .onFocusChanged { isFocused = it.isFocused }
            .then(if (testTag != null) Modifier.testTag(testTag) else Modifier)
    ) {
        Icon(
            imageVector = icon,
            contentDescription = contentDescription,
            tint = tint,
            modifier = Modifier.size(AvHoraTheme.icons.md)
        )
    }
}

// =============================================================================
// SEMANTIC STATUS BADGE
// =============================================================================

@Composable
fun AvHoraStatusBadge(
    text: String,
    modifier: Modifier = Modifier,
    tone: AvHoraTone = AvHoraTone.GOLD,
    leadingIcon: ImageVector? = null,
    isDevanagari: Boolean = false
) {
    val tc = resolveToneColors(tone)
    Surface(
        color = tc.container,
        shape = AvHoraTheme.radius.pillShape,
        border = BorderStroke(AvHoraTheme.borders.hairline, tc.border),
        modifier = modifier
    ) {
        Row(
            modifier = Modifier.padding(horizontal = 10.dp, vertical = 4.dp),
            verticalAlignment = Alignment.CenterVertically,
            horizontalArrangement = Arrangement.spacedBy(5.dp)
        ) {
            if (leadingIcon != null) {
                Icon(
                    imageVector = leadingIcon,
                    contentDescription = null,
                    tint = tc.foreground,
                    modifier = Modifier.size(AvHoraTheme.icons.xs)
                )
            }
            Text(
                text = text,
                style = if (isDevanagari) AvHoraTheme.typography.devanagariLabel else AvHoraTheme.typography.caption,
                fontWeight = FontWeight.SemiBold,
                color = tc.foreground,
                maxLines = 1,
                overflow = TextOverflow.Ellipsis
            )
        }
    }
}

// =============================================================================
// TOOLTIP (Editorial Rich Tooltip with Accessible Tap & Hover/Focus Support)
// =============================================================================

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun AvHoraTooltip(
    title: String,
    body: String,
    modifier: Modifier = Modifier,
    devanagariTerm: String? = null,
    triggerContentDescription: String = "Information about $title",
    anchor: @Composable (() -> Unit)? = null
) {
    val tooltipState = rememberTooltipState(isPersistent = true)
    val scope = rememberCoroutineScope()
    val t = AvHoraTheme.tooltips

    TooltipBox(
        positionProvider = TooltipDefaults.rememberRichTooltipPositionProvider(),
        tooltip = {
            RichTooltip(
                title = {
                    Column(verticalArrangement = Arrangement.spacedBy(2.dp)) {
                        Text(
                            text = title,
                            style = AvHoraTheme.typography.cardTitle,
                            color = t.titleColor
                        )
                        if (!devanagariTerm.isNullOrBlank()) {
                            Text(
                                text = devanagariTerm,
                                style = AvHoraTheme.typography.devanagariLabel,
                                color = t.bodyColor.copy(alpha = 0.85f)
                            )
                        }
                    }
                },
                colors = TooltipDefaults.richTooltipColors(
                    containerColor = t.background,
                    titleContentColor = t.titleColor,
                    contentColor = t.bodyColor
                ),
                shape = t.shape,
                shadowElevation = AvHoraTheme.shadows.tooltipElevation,
                modifier = Modifier
                    .widthIn(max = t.maxWidth)
                    .border(AvHoraTheme.borders.standard, t.borderColor, t.shape)
            ) {
                Text(
                    text = body,
                    style = AvHoraTheme.typography.bodyCompact,
                    color = t.bodyColor
                )
            }
        },
        state = tooltipState,
        modifier = modifier
    ) {
        if (anchor != null) {
            Box(
                modifier = Modifier
                    .clickable(role = Role.Button) { scope.launch { tooltipState.show() } }
                    .semantics { contentDescription = triggerContentDescription }
            ) {
                anchor()
            }
        } else {
            IconButton(
                onClick = { scope.launch { tooltipState.show() } },
                modifier = Modifier
                    .minimumInteractiveComponentSize()
                    .size(48.dp)
            ) {
                Icon(
                    imageVector = Icons.Outlined.Info,
                    contentDescription = triggerContentDescription,
                    tint = AvHoraTheme.colors.bronze,
                    modifier = Modifier.size(AvHoraTheme.icons.sm)
                )
            }
        }
    }
}

// =============================================================================
// MODAL DIALOG (Editorial Ivory / Deep Espresso Frame)
// =============================================================================

@Composable
fun AvHoraModalDialog(
    title: String,
    onDismissRequest: () -> Unit,
    modifier: Modifier = Modifier,
    overline: String? = null,
    subtitle: String? = null,
    testTag: String = "av_hora_modal_dialog",
    actions: (@Composable RowScope.() -> Unit)? = null,
    content: @Composable ColumnScope.() -> Unit
) {
    val m = AvHoraTheme.modals
    val c = AvHoraTheme.colors

    Dialog(
        onDismissRequest = onDismissRequest,
        properties = DialogProperties(usePlatformDefaultWidth = false)
    ) {
        Surface(
            shape = m.shape,
            color = m.background,
            tonalElevation = AvHoraTheme.shadows.modalElevation,
            shadowElevation = AvHoraTheme.shadows.modalElevation,
            border = BorderStroke(AvHoraTheme.borders.standard, m.borderColor),
            modifier = modifier
                .fillMaxWidth()
                .padding(horizontal = 20.dp, vertical = 24.dp)
                .widthIn(max = m.maxWidth)
                .testTag(testTag)
        ) {
            Column(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(m.contentPadding),
                verticalArrangement = Arrangement.spacedBy(AvHoraTheme.spacing.md)
            ) {
                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.SpaceBetween,
                    verticalAlignment = Alignment.Top
                ) {
                    Column(
                        modifier = Modifier.weight(1f),
                        verticalArrangement = Arrangement.spacedBy(4.dp)
                    ) {
                        if (!overline.isNullOrBlank()) {
                            Text(
                                text = overline.uppercase(),
                                style = AvHoraTheme.typography.inscriptionOverline,
                                color = c.gold
                            )
                        }
                        Text(
                            text = title,
                            style = AvHoraTheme.typography.editorialHeading,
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
                    Spacer(modifier = Modifier.width(8.dp))
                    IconButton(
                        onClick = onDismissRequest,
                        modifier = Modifier
                            .minimumInteractiveComponentSize()
                            .size(48.dp)
                            .testTag("${testTag}_close")
                    ) {
                        Icon(
                            imageVector = Icons.Default.Close,
                            contentDescription = "Close $title",
                            tint = c.inkSecondary
                        )
                    }
                }

                HorizontalDivider(color = c.borderSubtle, thickness = AvHoraTheme.borders.hairline)

                Column(
                    modifier = Modifier.fillMaxWidth(),
                    verticalArrangement = Arrangement.spacedBy(AvHoraTheme.spacing.sm),
                    content = content
                )

                if (actions != null) {
                    HorizontalDivider(color = c.borderSubtle, thickness = AvHoraTheme.borders.hairline)
                    Row(
                        modifier = Modifier.fillMaxWidth(),
                        horizontalArrangement = Arrangement.End,
                        verticalAlignment = Alignment.CenterVertically,
                        content = actions
                    )
                }
            }
        }
    }
}

// =============================================================================
// EXPANDABLE PANEL (Calm, Keyboard-Accessible Research Disclosure Panel)
// =============================================================================

@Composable
fun AvHoraExpandablePanel(
    title: String,
    expanded: Boolean,
    onToggle: () -> Unit,
    modifier: Modifier = Modifier,
    overline: String? = null,
    subtitle: String? = null,
    badgeText: String? = null,
    badgeTone: AvHoraTone = AvHoraTone.BRONZE,
    leadingIcon: ImageVector? = null,
    testTag: String? = null,
    content: @Composable ColumnScope.() -> Unit
) {
    val p = AvHoraTheme.panels
    val c = AvHoraTheme.colors
    var isFocused by remember { mutableStateOf(false) }

    val borderColor = when {
        isFocused -> c.focusRing
        expanded -> p.expandedBorderColor
        else -> p.borderColor
    }

    Surface(
        shape = p.shape,
        color = if (expanded) p.expandedBackground else p.background,
        border = BorderStroke(
            width = if (isFocused) AvHoraTheme.borders.focusWidth else AvHoraTheme.borders.standard,
            color = borderColor
        ),
        shadowElevation = AvHoraTheme.shadows.cardElevation,
        modifier = modifier
            .fillMaxWidth()
            .then(if (testTag != null) Modifier.testTag(testTag) else Modifier)
    ) {
        Column(modifier = Modifier.fillMaxWidth()) {
            Row(
                modifier = Modifier
                    .fillMaxWidth()
                    .defaultMinSize(minHeight = p.headerMinHeight)
                    .onFocusChanged { isFocused = it.isFocused }
                    .focusable()
                    .clickable(role = Role.Button, onClick = onToggle)
                    .semantics {
                        stateDescription = if (expanded) "Expanded" else "Collapsed"
                    }
                    .padding(p.headerPadding),
                verticalAlignment = Alignment.CenterVertically,
                horizontalArrangement = Arrangement.spacedBy(AvHoraTheme.spacing.sm)
            ) {
                if (leadingIcon != null) {
                    Box(
                        modifier = Modifier
                            .size(36.dp)
                            .clip(AvHoraTheme.radius.buttonShape)
                            .background(c.goldContainer)
                            .border(AvHoraTheme.borders.hairline, c.borderAccent, AvHoraTheme.radius.buttonShape),
                        contentAlignment = Alignment.Center
                    ) {
                        Icon(
                            imageVector = leadingIcon,
                            contentDescription = null,
                            tint = c.gold,
                            modifier = Modifier.size(AvHoraTheme.icons.sm)
                        )
                    }
                }

                Column(
                    modifier = Modifier.weight(1f),
                    verticalArrangement = Arrangement.spacedBy(2.dp)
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
                        style = AvHoraTheme.typography.editorialSubheading,
                        color = c.inkPrimary,
                        maxLines = 2,
                        overflow = TextOverflow.Ellipsis
                    )
                    if (!subtitle.isNullOrBlank()) {
                        Text(
                            text = subtitle,
                            style = AvHoraTheme.typography.bodyCompact,
                            color = c.inkSecondary,
                            maxLines = 2,
                            overflow = TextOverflow.Ellipsis
                        )
                    }
                }

                if (!badgeText.isNullOrBlank()) {
                    AvHoraStatusBadge(text = badgeText, tone = badgeTone)
                }

                Icon(
                    imageVector = if (expanded) Icons.Default.ExpandLess else Icons.Default.ExpandMore,
                    contentDescription = if (expanded) "Collapse $title" else "Expand $title",
                    tint = c.gold,
                    modifier = Modifier.size(AvHoraTheme.icons.lg)
                )
            }

            AnimatedVisibility(
                visible = expanded,
                enter = fadeIn(tween(180)) + expandVertically(tween(200)),
                exit = fadeOut(tween(140)) + shrinkVertically(tween(180))
            ) {
                Column(modifier = Modifier.fillMaxWidth()) {
                    HorizontalDivider(
                        color = c.borderSubtle,
                        thickness = AvHoraTheme.borders.hairline,
                        modifier = Modifier.padding(horizontal = 16.dp)
                    )
                    Spacer(modifier = Modifier.height(12.dp))
                    Column(
                        modifier = Modifier
                            .fillMaxWidth()
                            .padding(p.bodyPadding),
                        verticalArrangement = Arrangement.spacedBy(AvHoraTheme.spacing.sm),
                        content = content
                    )
                }
            }
        }
    }
}
