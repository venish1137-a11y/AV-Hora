package com.example.ui.designsystem

import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.clickable
import androidx.compose.foundation.focusable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.BoxWithConstraints
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.WindowInsets
import androidx.compose.foundation.layout.defaultMinSize
import androidx.compose.foundation.layout.fillMaxHeight
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.navigationBars
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.safeDrawing
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.statusBarsPadding
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.layout.widthIn
import androidx.compose.foundation.layout.windowInsetsPadding
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.MenuOpen
import androidx.compose.material.icons.filled.DarkMode
import androidx.compose.material.icons.filled.LightMode
import androidx.compose.material.icons.filled.Menu
import androidx.compose.material.icons.filled.Translate
import androidx.compose.material3.HorizontalDivider
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.Scaffold
import androidx.compose.material3.SnackbarHost
import androidx.compose.material3.SnackbarHostState
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.material3.VerticalDivider
import androidx.compose.material3.minimumInteractiveComponentSize
import androidx.compose.runtime.Composable
import androidx.compose.runtime.CompositionLocalProvider
import androidx.compose.runtime.Immutable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.saveable.rememberSaveable
import androidx.compose.runtime.setValue
import androidx.compose.runtime.staticCompositionLocalOf
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.focus.onFocusChanged
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.semantics.Role
import androidx.compose.ui.semantics.selected
import androidx.compose.ui.semantics.semantics
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.unit.Dp
import androidx.compose.ui.unit.dp

// =============================================================================
// RESPONSIVE VIEWPORT CLASSIFICATION (Mobile / Tablet / Desktop)
// Derived strictly from BoxWithConstraints container width (multi-window safe)
// =============================================================================

enum class AvHoraViewportClass {
    MOBILE,   // < 600.dp
    TABLET,   // 600.dp .. 1023.dp
    DESKTOP;  // >= 1024.dp

    val horizontalScreenPadding: Dp
        get() = when (this) {
            MOBILE -> 16.dp
            TABLET -> 24.dp
            DESKTOP -> 32.dp
        }

    val maxContentWidth: Dp
        get() = when (this) {
            MOBILE -> 600.dp
            TABLET -> 940.dp
            DESKTOP -> 1360.dp
        }

    val dashboardColumns: Int
        get() = when (this) {
            MOBILE -> 1
            TABLET -> 2
            DESKTOP -> 3
        }
}

val LocalAvHoraViewportClass = staticCompositionLocalOf { AvHoraViewportClass.MOBILE }

@Immutable
data class AvHoraNavDestinationItem(
    val id: String,
    val label: String,
    val sectionGroup: String,
    val selectedIcon: ImageVector,
    val unselectedIcon: ImageVector,
    val testTag: String,
    val enabled: Boolean = true
)

// =============================================================================
// ADAPTIVE RESEARCH SHELL (Desktop Dashboard + Tablet Rail + Mobile Bottom Nav)
// =============================================================================

@Composable
fun AvHoraAdaptiveScaffold(
    brandTitle: String,
    brandSubtitle: String,
    primaryDestinations: List<AvHoraNavDestinationItem>,
    secondaryDestinations: List<AvHoraNavDestinationItem>,
    activeDestinationId: String,
    onSelectDestination: (String) -> Unit,
    showNavigation: Boolean,
    isDarkTheme: Boolean,
    onToggleTheme: () -> Unit,
    terminologyLabel: String,
    onCycleTerminology: () -> Unit,
    snackbarHostState: SnackbarHostState,
    backgroundLayer: @Composable () -> Unit,
    topBar: @Composable (viewport: AvHoraViewportClass) -> Unit,
    content: @Composable (viewport: AvHoraViewportClass) -> Unit
) {
    BoxWithConstraints(modifier = Modifier.fillMaxSize()) {
        val viewport = when {
            maxWidth >= 1024.dp -> AvHoraViewportClass.DESKTOP
            maxWidth >= 600.dp -> AvHoraViewportClass.TABLET
            else -> AvHoraViewportClass.MOBILE
        }
        // Desktop starts expanded; Tablet starts collapsed rail and can expand on demand
        var sidebarExpanded by rememberSaveable(viewport) {
            mutableStateOf(viewport == AvHoraViewportClass.DESKTOP)
        }

        CompositionLocalProvider(LocalAvHoraViewportClass provides viewport) {
            Box(modifier = Modifier.fillMaxSize()) {
                backgroundLayer()

                Scaffold(
                    containerColor = Color.Transparent,
                    contentWindowInsets = WindowInsets.safeDrawing,
                    snackbarHost = { SnackbarHost(hostState = snackbarHostState) },
                    topBar = { topBar(viewport) },
                    bottomBar = {
                        if (viewport == AvHoraViewportClass.MOBILE && showNavigation) {
                            AvHoraMobileNavigationBar(
                                destinations = primaryDestinations,
                                activeDestinationId = activeDestinationId,
                                onSelectDestination = onSelectDestination
                            )
                        }
                    }
                ) { innerPadding ->
                    Row(
                        modifier = Modifier
                            .fillMaxSize()
                            .padding(innerPadding)
                    ) {
                        if (viewport != AvHoraViewportClass.MOBILE && showNavigation) {
                            AvHoraResponsiveSidebar(
                                brandTitle = brandTitle,
                                brandSubtitle = brandSubtitle,
                                primaryDestinations = primaryDestinations,
                                secondaryDestinations = secondaryDestinations,
                                activeDestinationId = activeDestinationId,
                                expanded = sidebarExpanded,
                                onToggleExpand = { sidebarExpanded = !sidebarExpanded },
                                onSelectDestination = onSelectDestination,
                                isDarkTheme = isDarkTheme,
                                onToggleTheme = onToggleTheme,
                                terminologyLabel = terminologyLabel,
                                onCycleTerminology = onCycleTerminology
                            )
                            VerticalDivider(
                                color = AvHoraTheme.navigation.dividerColor,
                                thickness = AvHoraTheme.borders.hairline
                            )
                        }

                        Box(
                            modifier = Modifier
                                .weight(1f)
                                .fillMaxHeight(),
                            contentAlignment = Alignment.TopCenter
                        ) {
                            Box(
                                modifier = Modifier
                                    .fillMaxSize()
                                    .widthIn(max = viewport.maxContentWidth)
                            ) {
                                content(viewport)
                            }
                        }
                    }
                }
            }
        }
    }
}

// =============================================================================
// RESPONSIVE SIDEBAR (Desktop Expanded Dashboard Sidebar & Tablet Compact Rail)
// =============================================================================

@Composable
fun AvHoraResponsiveSidebar(
    brandTitle: String,
    brandSubtitle: String,
    primaryDestinations: List<AvHoraNavDestinationItem>,
    secondaryDestinations: List<AvHoraNavDestinationItem>,
    activeDestinationId: String,
    expanded: Boolean,
    onToggleExpand: () -> Unit,
    onSelectDestination: (String) -> Unit,
    isDarkTheme: Boolean,
    onToggleTheme: () -> Unit,
    terminologyLabel: String,
    onCycleTerminology: () -> Unit,
    modifier: Modifier = Modifier
) {
    val nav = AvHoraTheme.navigation
    val c = AvHoraTheme.colors
    val sidebarWidth = if (expanded) nav.sidebarExpandedWidth else nav.sidebarCollapsedWidth

    Surface(
        color = nav.railBackground,
        modifier = modifier
            .width(sidebarWidth)
            .fillMaxHeight()
            .testTag("av_hora_responsive_sidebar")
    ) {
        Column(
            modifier = Modifier
                .fillMaxSize()
                .padding(horizontal = if (expanded) 12.dp else 8.dp, vertical = 12.dp),
            verticalArrangement = Arrangement.SpaceBetween
        ) {
            Column(
                modifier = Modifier
                    .weight(1f)
                    .verticalScroll(rememberScrollState()),
                verticalArrangement = Arrangement.spacedBy(6.dp)
            ) {
                // Sidebar header & collapse button
                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = if (expanded) Arrangement.SpaceBetween else Arrangement.Center,
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    if (expanded) {
                        Column(
                            modifier = Modifier
                                .weight(1f)
                                .padding(start = 6.dp),
                            verticalArrangement = Arrangement.spacedBy(1.dp)
                        ) {
                            Text(
                                text = brandTitle,
                                style = AvHoraTheme.typography.editorialSubheading,
                                color = c.inkPrimary,
                                maxLines = 1,
                                overflow = TextOverflow.Ellipsis
                            )
                            Text(
                                text = brandSubtitle,
                                style = AvHoraTheme.typography.caption,
                                color = c.bronze,
                                maxLines = 1,
                                overflow = TextOverflow.Ellipsis
                            )
                        }
                    }

                    IconButton(
                        onClick = onToggleExpand,
                        modifier = Modifier
                            .minimumInteractiveComponentSize()
                            .size(48.dp)
                            .testTag("sidebar_collapse_toggle")
                    ) {
                        Icon(
                            imageVector = if (expanded) Icons.AutoMirrored.Filled.MenuOpen else Icons.Default.Menu,
                            contentDescription = if (expanded) "Collapse sidebar" else "Expand sidebar",
                            tint = c.gold
                        )
                    }
                }

                HorizontalDivider(color = c.borderSubtle, thickness = AvHoraTheme.borders.hairline)
                Spacer(modifier = Modifier.height(4.dp))

                if (expanded) {
                    Text(
                        text = "WORKSPACE",
                        style = AvHoraTheme.typography.inscriptionOverline,
                        color = c.inkMuted,
                        modifier = Modifier.padding(horizontal = 10.dp, vertical = 4.dp)
                    )
                }

                primaryDestinations.forEach { item ->
                    AvHoraSidebarItem(
                        item = item,
                        selected = activeDestinationId == item.id,
                        expanded = expanded,
                        onClick = { onSelectDestination(item.id) }
                    )
                }

                if (secondaryDestinations.isNotEmpty()) {
                    Spacer(modifier = Modifier.height(8.dp))
                    HorizontalDivider(color = c.borderSubtle, thickness = AvHoraTheme.borders.hairline)
                    Spacer(modifier = Modifier.height(4.dp))
                    if (expanded) {
                        Text(
                            text = "RESEARCH ARCHIVES",
                            style = AvHoraTheme.typography.inscriptionOverline,
                            color = c.inkMuted,
                            modifier = Modifier.padding(horizontal = 10.dp, vertical = 4.dp)
                        )
                    }
                    secondaryDestinations.forEach { item ->
                        AvHoraSidebarItem(
                            item = item,
                            selected = activeDestinationId == item.id,
                            expanded = expanded,
                            onClick = { onSelectDestination(item.id) }
                        )
                    }
                }
            }

            // Bottom quick research controls (Terminology + Theme)
            Column(verticalArrangement = Arrangement.spacedBy(6.dp)) {
                HorizontalDivider(color = c.borderSubtle, thickness = AvHoraTheme.borders.hairline)
                AvHoraSidebarActionRow(
                    icon = Icons.Default.Translate,
                    label = "Script: $terminologyLabel",
                    contentDescription = "Cycle terminology mode",
                    expanded = expanded,
                    onClick = onCycleTerminology
                )
                AvHoraSidebarActionRow(
                    icon = if (isDarkTheme) Icons.Default.LightMode else Icons.Default.DarkMode,
                    label = if (isDarkTheme) "Warm Ivory Theme" else "Deep Espresso Theme",
                    contentDescription = if (isDarkTheme) "Switch to Warm Ivory Light Theme" else "Switch to Deep Espresso Dark Theme",
                    expanded = expanded,
                    onClick = onToggleTheme
                )
            }
        }
    }
}

@Composable
private fun AvHoraSidebarItem(
    item: AvHoraNavDestinationItem,
    selected: Boolean,
    expanded: Boolean,
    onClick: () -> Unit
) {
    val nav = AvHoraTheme.navigation
    val c = AvHoraTheme.colors
    var isFocused by remember { mutableStateOf(false) }
    val shape = AvHoraTheme.radius.buttonShape

    val containerBg = if (selected) nav.activeIndicatorBackground else Color.Transparent
    val contentColor = if (selected) nav.activeContent else nav.inactiveContent
    val borderColor = when {
        isFocused -> c.focusRing
        selected -> c.borderAccent
        else -> Color.Transparent
    }

    Row(
        modifier = Modifier
            .fillMaxWidth()
            .defaultMinSize(minHeight = nav.itemMinTouchTarget)
            .clip(shape)
            .background(containerBg)
            .border(
                width = if (isFocused) AvHoraTheme.borders.focusWidth else AvHoraTheme.borders.hairline,
                color = borderColor,
                shape = shape
            )
            .onFocusChanged { isFocused = it.isFocused }
            .focusable()
            .clickable(enabled = item.enabled, role = Role.Tab, onClick = onClick)
            .semantics { this.selected = selected }
            .testTag(item.testTag)
            .padding(horizontal = if (expanded) 12.dp else 0.dp, vertical = 10.dp),
        verticalAlignment = Alignment.CenterVertically,
        horizontalArrangement = if (expanded) Arrangement.Start else Arrangement.Center
    ) {
        Icon(
            imageVector = if (selected) item.selectedIcon else item.unselectedIcon,
            contentDescription = item.label,
            tint = contentColor,
            modifier = Modifier.size(AvHoraTheme.icons.md)
        )
        if (expanded) {
            Spacer(modifier = Modifier.width(12.dp))
            Text(
                text = item.label,
                style = AvHoraTheme.typography.cardTitle,
                fontWeight = if (selected) FontWeight.Bold else FontWeight.Medium,
                color = contentColor,
                maxLines = 1,
                overflow = TextOverflow.Ellipsis
            )
        }
    }
}

@Composable
private fun AvHoraSidebarActionRow(
    icon: ImageVector,
    label: String,
    contentDescription: String,
    expanded: Boolean,
    onClick: () -> Unit
) {
    val c = AvHoraTheme.colors
    var isFocused by remember { mutableStateOf(false) }
    val shape = AvHoraTheme.radius.buttonShape

    Row(
        modifier = Modifier
            .fillMaxWidth()
            .defaultMinSize(minHeight = 48.dp)
            .clip(shape)
            .border(
                width = if (isFocused) AvHoraTheme.borders.focusWidth else 0.dp,
                color = if (isFocused) c.focusRing else Color.Transparent,
                shape = shape
            )
            .onFocusChanged { isFocused = it.isFocused }
            .focusable()
            .clickable(role = Role.Button, onClick = onClick)
            .padding(horizontal = if (expanded) 12.dp else 0.dp, vertical = 10.dp),
        verticalAlignment = Alignment.CenterVertically,
        horizontalArrangement = if (expanded) Arrangement.Start else Arrangement.Center
    ) {
        Icon(
            imageVector = icon,
            contentDescription = contentDescription,
            tint = c.bronze,
            modifier = Modifier.size(AvHoraTheme.icons.sm)
        )
        if (expanded) {
            Spacer(modifier = Modifier.width(12.dp))
            Text(
                text = label,
                style = AvHoraTheme.typography.bodyCompact,
                color = c.inkSecondary,
                maxLines = 1,
                overflow = TextOverflow.Ellipsis
            )
        }
    }
}

// =============================================================================
// MOBILE NAVIGATION BAR (Safe NavigationBar Insets, 48dp+ Targets, Editorial Pill)
// =============================================================================

@Composable
fun AvHoraMobileNavigationBar(
    destinations: List<AvHoraNavDestinationItem>,
    activeDestinationId: String,
    onSelectDestination: (String) -> Unit,
    modifier: Modifier = Modifier
) {
    val nav = AvHoraTheme.navigation
    val c = AvHoraTheme.colors

    Surface(
        color = nav.containerBackground,
        tonalElevation = AvHoraTheme.shadows.navigationElevation,
        modifier = modifier
            .fillMaxWidth()
            .testTag("av_hora_mobile_nav_bar")
    ) {
        Column(modifier = Modifier.fillMaxWidth()) {
            HorizontalDivider(
                color = nav.dividerColor,
                thickness = AvHoraTheme.borders.hairline
            )
            Row(
                modifier = Modifier
                    .fillMaxWidth()
                    .windowInsetsPadding(WindowInsets.navigationBars)
                    .defaultMinSize(minHeight = nav.mobileBarMinHeight)
                    .padding(horizontal = 8.dp, vertical = 6.dp),
                horizontalArrangement = Arrangement.SpaceEvenly,
                verticalAlignment = Alignment.CenterVertically
            ) {
                destinations.forEach { item ->
                    val isSelected = activeDestinationId == item.id
                    val contentColor = if (isSelected) nav.activeContent else nav.inactiveContent
                    var isFocused by remember { mutableStateOf(false) }

                    Column(
                        modifier = Modifier
                            .weight(1f)
                            .defaultMinSize(minHeight = nav.itemMinTouchTarget)
                            .clip(AvHoraTheme.radius.buttonShape)
                            .border(
                                width = if (isFocused) AvHoraTheme.borders.focusWidth else 0.dp,
                                color = if (isFocused) c.focusRing else Color.Transparent,
                                shape = AvHoraTheme.radius.buttonShape
                            )
                            .onFocusChanged { isFocused = it.isFocused }
                            .focusable()
                            .clickable(role = Role.Tab) { onSelectDestination(item.id) }
                            .semantics { selected = isSelected }
                            .testTag(item.testTag)
                            .padding(vertical = 4.dp, horizontal = 4.dp),
                        horizontalAlignment = Alignment.CenterHorizontally,
                        verticalArrangement = Arrangement.spacedBy(3.dp)
                    ) {
                        Box(
                            modifier = Modifier
                                .clip(AvHoraTheme.radius.pillShape)
                                .background(
                                    if (isSelected) nav.activeIndicatorBackground else Color.Transparent
                                )
                                .border(
                                    width = if (isSelected) AvHoraTheme.borders.hairline else 0.dp,
                                    color = if (isSelected) c.borderAccent else Color.Transparent,
                                    shape = AvHoraTheme.radius.pillShape
                                )
                                .padding(horizontal = 16.dp, vertical = 4.dp),
                            contentAlignment = Alignment.Center
                        ) {
                            Icon(
                                imageVector = if (isSelected) item.selectedIcon else item.unselectedIcon,
                                contentDescription = item.label,
                                tint = contentColor,
                                modifier = Modifier.size(AvHoraTheme.icons.md)
                            )
                        }
                        Text(
                            text = item.label,
                            style = AvHoraTheme.typography.caption,
                            fontWeight = if (isSelected) FontWeight.Bold else FontWeight.Medium,
                            color = contentColor,
                            maxLines = 1,
                            overflow = TextOverflow.Ellipsis
                        )
                    }
                }
            }
        }
    }
}

// =============================================================================
// REUSABLE RESPONSIVE GRID (1 Col Mobile • 2 Col Tablet • 3 Col Desktop)
// =============================================================================

@Composable
fun <T> AvHoraResponsiveGrid(
    items: List<T>,
    modifier: Modifier = Modifier,
    mobileColumns: Int = 1,
    tabletColumns: Int = 2,
    desktopColumns: Int = 3,
    horizontalSpacing: Dp = AvHoraTheme.spacing.sm,
    verticalSpacing: Dp = AvHoraTheme.spacing.sm,
    itemContent: @Composable (T) -> Unit
) {
    val viewport = LocalAvHoraViewportClass.current
    val columns = when (viewport) {
        AvHoraViewportClass.MOBILE -> mobileColumns
        AvHoraViewportClass.TABLET -> tabletColumns
        AvHoraViewportClass.DESKTOP -> desktopColumns
    }.coerceAtLeast(1)

    Column(
        modifier = modifier.fillMaxWidth(),
        verticalArrangement = Arrangement.spacedBy(verticalSpacing)
    ) {
        items.chunked(columns).forEach { rowItems ->
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.spacedBy(horizontalSpacing)
            ) {
                rowItems.forEach { item ->
                    Box(modifier = Modifier.weight(1f)) {
                        itemContent(item)
                    }
                }
                repeat(columns - rowItems.size) {
                    Spacer(modifier = Modifier.weight(1f))
                }
            }
        }
    }
}

// =============================================================================
// EDITORIAL HEADER BAR CONTAINER (Safe StatusBar Padding + Hairline Rule)
// =============================================================================

@Composable
fun AvHoraEditorialHeaderContainer(
    modifier: Modifier = Modifier,
    content: @Composable () -> Unit
) {
    val c = AvHoraTheme.colors
    Surface(
        color = c.surface,
        modifier = modifier.fillMaxWidth()
    ) {
        Column(modifier = Modifier.fillMaxWidth()) {
            Box(
                modifier = Modifier
                    .fillMaxWidth()
                    .statusBarsPadding()
            ) {
                content()
            }
            HorizontalDivider(
                color = c.border,
                thickness = AvHoraTheme.borders.hairline
            )
        }
    }
}
