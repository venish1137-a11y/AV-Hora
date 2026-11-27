package com.example.ui.screens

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
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.layout.widthIn
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.LazyRow
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.CompareArrows
import androidx.compose.material.icons.filled.AutoAwesome
import androidx.compose.material.icons.filled.Dashboard
import androidx.compose.material.icons.filled.Explore
import androidx.compose.material.icons.filled.FilterList
import androidx.compose.material.icons.filled.GridView
import androidx.compose.material.icons.filled.Public
import androidx.compose.material.icons.filled.Search
import androidx.compose.material.icons.filled.Star
import androidx.compose.material.icons.filled.Visibility
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.CircularProgressIndicator
import androidx.compose.material3.FilterChip
import androidx.compose.material3.FilterChipDefaults
import androidx.compose.material3.HorizontalDivider
import androidx.compose.material3.Icon
import androidx.compose.material3.LinearProgressIndicator
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedButton
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableIntStateOf
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.saveable.rememberSaveable
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.draw.shadow
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.unit.dp
import com.example.data.model.DivisionalChartData
import com.example.data.model.GrahaPosition
import com.example.data.model.RasiInfo
import com.example.ui.components.KundaliChartView
import com.example.ui.theme.JetBrainsMonoFontFamily
import com.example.ui.viewmodel.HoroscopeUiState
import com.example.ui.viewmodel.KundaliChartStyle

private enum class ChartsGalleryViewMode(
    val id: String,
    val label: String,
    val subtitle: String,
    val icon: ImageVector
) {
    ATLAS_GRID(
        id = "atlas",
        label = "Chart Atlas Grid",
        subtitle = "Visual 2-column gallery of all Shodashavarga & Jaimini charts",
        icon = Icons.Default.Dashboard
    ),
    SPOTLIGHT_INSPECTOR(
        id = "spotlight",
        label = "Spotlight Inspector",
        subtitle = "Full-size interactive Chakra with Bhava & Graha degree breakdown",
        icon = Icons.Default.Visibility
    ),
    SIDE_BY_SIDE_COMPARE(
        id = "compare",
        label = "D-1 vs Varga Compare",
        subtitle = "Compare Root D-1 Rasi side-by-side with any Divisional or Jaimini chart",
        icon = Icons.AutoMirrored.Filled.CompareArrows
    )
}

@OptIn(ExperimentalLayoutApi::class)
@Composable
fun VargaChartsScreen(
    uiState: HoroscopeUiState,
    chartStyle: KundaliChartStyle,
    onChartStyleChange: (KundaliChartStyle) -> Unit,
    modifier: Modifier = Modifier
) {
    var viewModeId by rememberSaveable { mutableStateOf(ChartsGalleryViewMode.ATLAS_GRID.id) }
    var selectedCategory by rememberSaveable { mutableStateOf("All") }
    var searchQuery by rememberSaveable { mutableStateOf("") }
    var activeChartKey by rememberSaveable { mutableStateOf("D-9_navamsa") }
    var inspectedRasiNum by rememberSaveable { mutableIntStateOf(1) }

    val viewMode = ChartsGalleryViewMode.entries.firstOrNull { it.id == viewModeId }
        ?: ChartsGalleryViewMode.ATLAS_GRID

    when (uiState) {
        is HoroscopeUiState.AwaitingBirthInput -> {
            Box(
                modifier = modifier.fillMaxSize(),
                contentAlignment = Alignment.Center
            ) {
                Text(
                    text = "Calculate your birth chart first to view your Shodashavarga D-1..D-60 Chakras.",
                    style = MaterialTheme.typography.titleMedium,
                    color = MaterialTheme.colorScheme.primary
                )
            }
        }
        is HoroscopeUiState.Loading -> {
            Box(
                modifier = modifier.fillMaxSize(),
                contentAlignment = Alignment.Center
            ) {
                Column(
                    horizontalAlignment = Alignment.CenterHorizontally,
                    verticalArrangement = Arrangement.spacedBy(12.dp)
                ) {
                    CircularProgressIndicator(color = MaterialTheme.colorScheme.primary)
                    Text(
                        text = "Rendering Shodashavarga & Jaimini Chakras…",
                        style = MaterialTheme.typography.titleMedium,
                        color = MaterialTheme.colorScheme.primary
                    )
                }
            }
        }

        is HoroscopeUiState.Error -> {
            Box(
                modifier = modifier
                    .fillMaxSize()
                    .padding(24.dp),
                contentAlignment = Alignment.Center
            ) {
                Text(
                    text = "Unable to load Shastra charts: ${uiState.message}",
                    style = MaterialTheme.typography.bodyLarge,
                    color = MaterialTheme.colorScheme.error
                )
            }
        }

        is HoroscopeUiState.Success -> {
            val parsed = uiState.data
            val allCharts = parsed.divisionalCharts

            val categories = remember(allCharts) {
                listOf("All") + allCharts.map { it.category }.distinct()
            }

            val filteredCharts = remember(allCharts, selectedCategory, searchQuery) {
                allCharts.filter { chart ->
                    val catMatch = selectedCategory == "All" || chart.category == selectedCategory
                    val q = searchQuery.trim().lowercase()
                    val queryMatch = q.isEmpty() ||
                        chart.code.lowercase().contains(q) ||
                        chart.title.lowercase().contains(q) ||
                        chart.sanskritSubtitle.lowercase().contains(q) ||
                        chart.lagnaRasi.sanskritName.lowercase().contains(q) ||
                        chart.lagnaRasi.englishName.lowercase().contains(q)
                    catMatch && queryMatch
                }
            }

            val selectedChart = remember(allCharts, activeChartKey) {
                allCharts.firstOrNull { it.key == activeChartKey }
                    ?: allCharts.firstOrNull { it.code == "D-9" }
                    ?: allCharts.firstOrNull()
            }

            val d1Chart = remember(allCharts) {
                allCharts.firstOrNull { it.code == "D-1" } ?: allCharts.firstOrNull()
            }

            // Compute Vargottama planets (planets in the same Rasi in both D-1 and D-9)
            val vargottamaGrahas = remember(parsed.grahas) {
                parsed.grahas.filter { g ->
                    g.id != "lagna" && g.rasi == g.navamsaRasi
                }
            }

            LazyColumn(
                modifier = modifier
                    .fillMaxSize()
                    .testTag("varga_charts_screen_list"),
                contentPadding = PaddingValues(horizontal = 16.dp, vertical = 14.dp),
                verticalArrangement = Arrangement.spacedBy(16.dp),
                horizontalAlignment = Alignment.CenterHorizontally
            ) {
                // 1. Royal Celestial Observatory Hero Card
                item {
                    Card(
                        modifier = Modifier
                            .fillMaxWidth()
                            .widthIn(max = 760.dp)
                            .border(
                                width = 1.5.dp,
                                brush = Brush.linearGradient(
                                    colors = listOf(
                                        MaterialTheme.colorScheme.primary.copy(alpha = 0.75f),
                                        MaterialTheme.colorScheme.secondary.copy(alpha = 0.45f),
                                        MaterialTheme.colorScheme.primary.copy(alpha = 0.75f)
                                    )
                                ),
                                shape = RoundedCornerShape(22.dp)
                            ),
                        shape = RoundedCornerShape(22.dp),
                        colors = CardDefaults.cardColors(
                            containerColor = MaterialTheme.colorScheme.surfaceVariant
                        )
                    ) {
                        Column(
                            modifier = Modifier
                                .fillMaxWidth()
                                .background(
                                    Brush.verticalGradient(
                                        colors = listOf(
                                            MaterialTheme.colorScheme.primaryContainer.copy(alpha = 0.45f),
                                            MaterialTheme.colorScheme.surfaceVariant
                                        )
                                    )
                                )
                                .padding(16.dp),
                            verticalArrangement = Arrangement.spacedBy(12.dp)
                        ) {
                            // Header Title & Subtitle (Full Width — zero crowding)
                            Row(
                                verticalAlignment = Alignment.CenterVertically,
                                modifier = Modifier.fillMaxWidth()
                            ) {
                                Surface(
                                    color = MaterialTheme.colorScheme.primary,
                                    shape = CircleShape,
                                    modifier = Modifier.size(44.dp)
                                ) {
                                    Box(contentAlignment = Alignment.Center) {
                                        Icon(
                                            imageVector = Icons.Default.AutoAwesome,
                                            contentDescription = null,
                                            tint = MaterialTheme.colorScheme.onPrimary,
                                            modifier = Modifier.size(22.dp)
                                        )
                                    }
                                }
                                Spacer(modifier = Modifier.width(12.dp))
                                Column(modifier = Modifier.weight(1f)) {
                                    Text(
                                        text = "Shodashavarga & Shastra Chakras",
                                        style = MaterialTheme.typography.titleLarge,
                                        fontWeight = FontWeight.Bold,
                                        color = MaterialTheme.colorScheme.primary
                                    )
                                    Text(
                                        text = "${allCharts.size} Complete Vedic Charts • ${parsed.request.place} (${parsed.request.date})",
                                        style = MaterialTheme.typography.bodySmall,
                                        color = MaterialTheme.colorScheme.onSurfaceVariant
                                    )
                                }
                            }

                            // Dedicated Full-Width Chart Style Switcher (South / North / 3D Sphere)
                            Column(verticalArrangement = Arrangement.spacedBy(6.dp)) {
                                Text(
                                    text = "Chart Visualization Style",
                                    style = MaterialTheme.typography.labelMedium,
                                    color = MaterialTheme.colorScheme.secondary
                                )
                                Row(
                                    modifier = Modifier.fillMaxWidth(),
                                    horizontalArrangement = Arrangement.spacedBy(8.dp)
                                ) {
                                    FilterChip(
                                        selected = chartStyle == KundaliChartStyle.SOUTH_INDIAN,
                                        onClick = { onChartStyleChange(KundaliChartStyle.SOUTH_INDIAN) },
                                        leadingIcon = {
                                            Icon(
                                                imageVector = Icons.Default.GridView,
                                                contentDescription = null,
                                                modifier = Modifier.size(15.dp)
                                            )
                                        },
                                        label = {
                                            Text(
                                                text = "South",
                                                maxLines = 1,
                                                overflow = TextOverflow.Ellipsis
                                            )
                                        },
                                        modifier = Modifier
                                            .weight(1f)
                                            .testTag("varga_style_south")
                                    )
                                    FilterChip(
                                        selected = chartStyle == KundaliChartStyle.NORTH_INDIAN,
                                        onClick = { onChartStyleChange(KundaliChartStyle.NORTH_INDIAN) },
                                        leadingIcon = {
                                            Icon(
                                                imageVector = Icons.Default.Explore,
                                                contentDescription = null,
                                                modifier = Modifier.size(15.dp)
                                            )
                                        },
                                        label = {
                                            Text(
                                                text = "North",
                                                maxLines = 1,
                                                overflow = TextOverflow.Ellipsis
                                            )
                                        },
                                        modifier = Modifier
                                            .weight(1f)
                                            .testTag("varga_style_north")
                                    )
                                    FilterChip(
                                        selected = chartStyle == KundaliChartStyle.EAST_INDIAN,
                                        onClick = { onChartStyleChange(KundaliChartStyle.EAST_INDIAN) },
                                        leadingIcon = {
                                            Icon(
                                                imageVector = Icons.Default.GridView,
                                                contentDescription = null,
                                                modifier = Modifier.size(15.dp)
                                            )
                                        },
                                        label = {
                                            Text(
                                                text = "East",
                                                maxLines = 1,
                                                overflow = TextOverflow.Ellipsis
                                            )
                                        },
                                        modifier = Modifier
                                            .weight(1f)
                                            .testTag("varga_style_east")
                                    )
                                    FilterChip(
                                        selected = chartStyle == KundaliChartStyle.CELESTIAL_3D_ORRERY,
                                        onClick = { onChartStyleChange(KundaliChartStyle.CELESTIAL_3D_ORRERY) },
                                        leadingIcon = {
                                            Icon(
                                                imageVector = Icons.Default.Public,
                                                contentDescription = null,
                                                modifier = Modifier.size(15.dp)
                                            )
                                        },
                                        label = {
                                            Text(
                                                text = "3D Sphere",
                                                maxLines = 1,
                                                overflow = TextOverflow.Ellipsis
                                            )
                                        },
                                        colors = FilterChipDefaults.filterChipColors(
                                            selectedContainerColor = MaterialTheme.colorScheme.primary,
                                            selectedLabelColor = MaterialTheme.colorScheme.onPrimary,
                                            selectedLeadingIconColor = MaterialTheme.colorScheme.onPrimary
                                        ),
                                        modifier = Modifier
                                            .weight(1.15f)
                                            .testTag("varga_style_3d_orrery")
                                    )
                                }
                            }

                            // Vargottama & Key Lagnas Highlight Strip (2-column Lagnas + Full-width Vargottama)
                            Column(
                                modifier = Modifier.fillMaxWidth(),
                                verticalArrangement = Arrangement.spacedBy(8.dp)
                            ) {
                                Row(
                                    modifier = Modifier.fillMaxWidth(),
                                    horizontalArrangement = Arrangement.spacedBy(8.dp)
                                ) {
                                    ObservatoryStatPill(
                                        label = "D-1 Udaya Lagna",
                                        value = "${parsed.lagnaRasi.symbol} ${parsed.lagnaRasi.sanskritName}",
                                        modifier = Modifier.weight(1f)
                                    )
                                    ObservatoryStatPill(
                                        label = "D-9 Navamsa Lagna",
                                        value = "${parsed.navamsaLagnaRasi.symbol} ${parsed.navamsaLagnaRasi.sanskritName}",
                                        modifier = Modifier.weight(1f)
                                    )
                                }
                                ObservatoryStatPill(
                                    label = "Vargottama Grahas (Same Rasi in D-1 & D-9)",
                                    value = if (vargottamaGrahas.isEmpty()) {
                                        "None in D-1 / D-9"
                                    } else {
                                        vargottamaGrahas.joinToString(", ") { "${it.symbol} ${it.name} (${it.rasi.sanskritName})" }
                                    },
                                    modifier = Modifier.fillMaxWidth()
                                )
                            }

                            HorizontalDivider(color = MaterialTheme.colorScheme.outline.copy(alpha = 0.3f))

                            // View Mode Selector (Atlas Grid / Spotlight Inspector / Side-by-Side Compare)
                            Column(verticalArrangement = Arrangement.spacedBy(6.dp)) {
                                Text(
                                    text = "Gallery Layout: ${viewMode.label} — ${viewMode.subtitle}",
                                    style = MaterialTheme.typography.labelMedium,
                                    color = MaterialTheme.colorScheme.secondary
                                )
                                LazyRow(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                                    items(ChartsGalleryViewMode.entries) { mode ->
                                        FilterChip(
                                            selected = viewMode == mode,
                                            onClick = { viewModeId = mode.id },
                                            label = { Text(mode.label) },
                                            leadingIcon = {
                                                Icon(
                                                    imageVector = mode.icon,
                                                    contentDescription = null,
                                                    modifier = Modifier.size(16.dp)
                                                )
                                            },
                                            colors = FilterChipDefaults.filterChipColors(
                                                selectedContainerColor = MaterialTheme.colorScheme.primary,
                                                selectedLabelColor = MaterialTheme.colorScheme.onPrimary,
                                                selectedLeadingIconColor = MaterialTheme.colorScheme.onPrimary
                                            ),
                                            modifier = Modifier.testTag("charts_mode_${mode.id}")
                                        )
                                    }
                                }
                            }
                        }
                    }
                }

                // 2. Search & Category Filter Bar
                item {
                    Column(
                        modifier = Modifier
                            .fillMaxWidth()
                            .widthIn(max = 760.dp),
                        verticalArrangement = Arrangement.spacedBy(10.dp)
                    ) {
                        OutlinedTextField(
                            value = searchQuery,
                            onValueChange = { searchQuery = it },
                            label = { Text("Search chart (e.g., D-10, Career, Navamsa, Marriage, Karakamsa, Arudha, D-60)…") },
                            leadingIcon = {
                                Icon(Icons.Default.Search, contentDescription = null)
                            },
                            singleLine = true,
                            shape = RoundedCornerShape(14.dp),
                            modifier = Modifier
                                .fillMaxWidth()
                                .testTag("varga_search_input")
                        )

                        LazyRow(
                            horizontalArrangement = Arrangement.spacedBy(8.dp),
                            verticalAlignment = Alignment.CenterVertically
                        ) {
                            items(categories) { category ->
                                val count = if (category == "All") {
                                    allCharts.size
                                } else {
                                    allCharts.count { it.category == category }
                                }
                                FilterChip(
                                    selected = selectedCategory == category,
                                    onClick = { selectedCategory = category },
                                    label = { Text("$category ($count)") },
                                    leadingIcon = {
                                        Icon(
                                            imageVector = if (category == "All") Icons.Default.FilterList else Icons.Default.Star,
                                            contentDescription = null,
                                            modifier = Modifier.size(15.dp)
                                        )
                                    },
                                    colors = FilterChipDefaults.filterChipColors(
                                        selectedContainerColor = MaterialTheme.colorScheme.secondaryContainer,
                                        selectedLabelColor = MaterialTheme.colorScheme.onSecondaryContainer
                                    )
                                )
                            }
                        }
                    }
                }

                // 3. Render According to Selected View Mode
                when (viewMode) {
                    ChartsGalleryViewMode.ATLAS_GRID -> {
                        val groupedByCategory = filteredCharts.groupBy { it.category }
                        groupedByCategory.forEach { (categoryName, chartsInCat) ->
                            item(key = "atlas_cat_$categoryName") {
                                CategorySectionBanner(
                                    title = categoryName,
                                    count = chartsInCat.size,
                                    modifier = Modifier
                                        .fillMaxWidth()
                                        .widthIn(max = 760.dp)
                                )
                            }

                            val chartPairs = chartsInCat.chunked(2)
                            items(
                                items = chartPairs,
                                key = { pair -> "atlas_row_${pair.first().key}" }
                            ) { pair ->
                                Row(
                                    modifier = Modifier
                                        .fillMaxWidth()
                                        .widthIn(max = 760.dp),
                                    horizontalArrangement = Arrangement.spacedBy(12.dp)
                                ) {
                                    pair.forEach { chartData ->
                                        MiniVargaAtlasCard(
                                            chart = chartData,
                                            chartStyle = chartStyle,
                                            isSelected = chartData.key == activeChartKey,
                                            onSelectChart = {
                                                activeChartKey = chartData.key
                                                inspectedRasiNum = chartData.lagnaRasi.number
                                                viewModeId = ChartsGalleryViewMode.SPOTLIGHT_INSPECTOR.id
                                            },
                                            onCompareWithD1 = {
                                                activeChartKey = chartData.key
                                                viewModeId = ChartsGalleryViewMode.SIDE_BY_SIDE_COMPARE.id
                                            },
                                            modifier = Modifier.weight(1f)
                                        )
                                    }
                                    if (pair.size == 1) {
                                        Spacer(modifier = Modifier.weight(1f))
                                    }
                                }
                            }
                        }
                    }

                    ChartsGalleryViewMode.SPOTLIGHT_INSPECTOR -> {
                        item(key = "spotlight_selector_strip") {
                            QuickChartSelectorStrip(
                                charts = filteredCharts.ifEmpty { allCharts },
                                selectedKey = selectedChart?.key.orEmpty(),
                                onSelectChart = { chart ->
                                    activeChartKey = chart.key
                                    inspectedRasiNum = chart.lagnaRasi.number
                                },
                                modifier = Modifier
                                    .fillMaxWidth()
                                    .widthIn(max = 760.dp)
                            )
                        }

                        if (selectedChart != null) {
                            item(key = "spotlight_main_${selectedChart.key}") {
                                SpotlightChartDetailCard(
                                    chart = selectedChart,
                                    placeSubtitle = "${parsed.request.place} (${parsed.request.latitude}°, ${parsed.request.longitude}°)",
                                    dateTimeSubtitle = "${parsed.request.date} • ${parsed.request.time}",
                                    chartStyle = chartStyle,
                                    selectedRasiNumber = inspectedRasiNum,
                                    onSelectRasi = { rNum -> inspectedRasiNum = rNum },
                                    onCompareClick = {
                                        viewModeId = ChartsGalleryViewMode.SIDE_BY_SIDE_COMPARE.id
                                    },
                                    modifier = Modifier
                                        .fillMaxWidth()
                                        .widthIn(max = 760.dp)
                                )
                            }
                        }
                    }

                    ChartsGalleryViewMode.SIDE_BY_SIDE_COMPARE -> {
                        item(key = "compare_selector_strip") {
                            QuickChartSelectorStrip(
                                charts = filteredCharts.ifEmpty { allCharts },
                                selectedKey = selectedChart?.key.orEmpty(),
                                onSelectChart = { chart ->
                                    activeChartKey = chart.key
                                    inspectedRasiNum = chart.lagnaRasi.number
                                },
                                modifier = Modifier
                                    .fillMaxWidth()
                                    .widthIn(max = 760.dp)
                            )
                        }

                        if (d1Chart != null && selectedChart != null) {
                            item(key = "compare_card_${selectedChart.key}") {
                                SideBySideComparisonCard(
                                    d1Chart = d1Chart,
                                    comparisonChart = selectedChart,
                                    chartStyle = chartStyle,
                                    selectedRasiNumber = inspectedRasiNum,
                                    onSelectRasi = { rNum -> inspectedRasiNum = rNum },
                                    modifier = Modifier
                                        .fillMaxWidth()
                                        .widthIn(max = 760.dp)
                                )
                            }
                        }
                    }
                }
            }
        }
    }
}

@Composable
private fun ObservatoryStatPill(
    label: String,
    value: String,
    modifier: Modifier = Modifier
) {
    Surface(
        color = MaterialTheme.colorScheme.background.copy(alpha = 0.72f),
        shape = RoundedCornerShape(12.dp),
        modifier = modifier.border(
            1.dp,
            MaterialTheme.colorScheme.outline.copy(alpha = 0.35f),
            RoundedCornerShape(12.dp)
        )
    ) {
        Column(modifier = Modifier.padding(horizontal = 12.dp, vertical = 8.dp)) {
            Text(
                text = label,
                style = MaterialTheme.typography.labelSmall,
                color = MaterialTheme.colorScheme.secondary,
                maxLines = 1,
                overflow = TextOverflow.Ellipsis
            )
            Text(
                text = value,
                style = MaterialTheme.typography.bodyMedium,
                fontWeight = FontWeight.SemiBold,
                color = MaterialTheme.colorScheme.onSurface,
                maxLines = 1,
                overflow = TextOverflow.Ellipsis
            )
        }
    }
}

@Composable
private fun CategorySectionBanner(
    title: String,
    count: Int,
    modifier: Modifier = Modifier
) {
    Surface(
        modifier = modifier,
        color = MaterialTheme.colorScheme.primaryContainer.copy(alpha = 0.45f),
        shape = RoundedCornerShape(14.dp)
    ) {
        Row(
            modifier = Modifier
                .fillMaxWidth()
                .padding(horizontal = 14.dp, vertical = 10.dp),
            horizontalArrangement = Arrangement.SpaceBetween,
            verticalAlignment = Alignment.CenterVertically
        ) {
            Text(
                text = title,
                style = MaterialTheme.typography.titleMedium,
                fontWeight = FontWeight.Bold,
                color = MaterialTheme.colorScheme.primary,
                modifier = Modifier.weight(1f)
            )
            Spacer(modifier = Modifier.width(8.dp))
            Surface(
                color = MaterialTheme.colorScheme.primary,
                shape = RoundedCornerShape(50)
            ) {
                Text(
                    text = "$count Charts",
                    style = MaterialTheme.typography.labelSmall,
                    color = MaterialTheme.colorScheme.onPrimary,
                    modifier = Modifier.padding(horizontal = 10.dp, vertical = 4.dp)
                )
            }
        }
    }
}

@Composable
private fun MiniVargaAtlasCard(
    chart: DivisionalChartData,
    chartStyle: KundaliChartStyle,
    isSelected: Boolean,
    onSelectChart: () -> Unit,
    onCompareWithD1: () -> Unit,
    modifier: Modifier = Modifier
) {
    Card(
        modifier = modifier
            .shadow(
                elevation = if (isSelected) 12.dp else 5.dp,
                shape = RoundedCornerShape(18.dp),
                ambientColor = MaterialTheme.colorScheme.primary,
                spotColor = MaterialTheme.colorScheme.secondary
            )
            .border(
                width = if (isSelected) 2.dp else 1.2.dp,
                brush = Brush.linearGradient(
                    colors = if (isSelected) {
                        listOf(
                            MaterialTheme.colorScheme.primary,
                            MaterialTheme.colorScheme.secondary
                        )
                    } else {
                        listOf(
                            MaterialTheme.colorScheme.primary.copy(alpha = 0.45f),
                            MaterialTheme.colorScheme.outline.copy(alpha = 0.35f)
                        )
                    }
                ),
                shape = RoundedCornerShape(18.dp)
            )
            .clickable(onClick = onSelectChart)
            .testTag("atlas_chart_card_${chart.code}"),
        shape = RoundedCornerShape(18.dp),
        colors = CardDefaults.cardColors(
            containerColor = MaterialTheme.colorScheme.surfaceVariant.copy(alpha = 0.92f)
        )
    ) {
        Column(
            modifier = Modifier
                .fillMaxWidth()
                .padding(10.dp),
            verticalArrangement = Arrangement.spacedBy(8.dp)
        ) {
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.SpaceBetween,
                verticalAlignment = Alignment.CenterVertically
            ) {
                Surface(
                    color = MaterialTheme.colorScheme.primary,
                    shape = RoundedCornerShape(8.dp)
                ) {
                    Text(
                        text = chart.code,
                        style = MaterialTheme.typography.labelSmall,
                        fontWeight = FontWeight.Bold,
                        color = MaterialTheme.colorScheme.onPrimary,
                        maxLines = 1,
                        modifier = Modifier.padding(horizontal = 7.dp, vertical = 3.dp)
                    )
                }

                Spacer(modifier = Modifier.width(4.dp))

                Surface(
                    color = MaterialTheme.colorScheme.secondaryContainer,
                    shape = RoundedCornerShape(50),
                    modifier = Modifier.weight(1f, fill = false)
                ) {
                    Text(
                        text = "${chart.lagnaRasi.symbol} ${chart.lagnaRasi.sanskritName}",
                        style = MaterialTheme.typography.labelSmall,
                        color = MaterialTheme.colorScheme.onSecondaryContainer,
                        maxLines = 1,
                        overflow = TextOverflow.Ellipsis,
                        modifier = Modifier.padding(horizontal = 7.dp, vertical = 3.dp)
                    )
                }
            }

            Column(verticalArrangement = Arrangement.spacedBy(2.dp)) {
                Text(
                    text = chart.title,
                    style = MaterialTheme.typography.titleSmall,
                    fontWeight = FontWeight.Bold,
                    color = MaterialTheme.colorScheme.onSurface,
                    maxLines = 1,
                    overflow = TextOverflow.Ellipsis
                )
                Text(
                    text = chart.sanskritSubtitle,
                    style = MaterialTheme.typography.labelSmall,
                    color = MaterialTheme.colorScheme.onSurfaceVariant,
                    maxLines = 1,
                    overflow = TextOverflow.Ellipsis
                )
            }

            KundaliChartView(
                chartTitle = chart.code,
                placeSubtitle = "",
                dateTimeSubtitle = "",
                lagnaRasi = chart.lagnaRasi,
                houseMap = chart.houseMap,
                chartStyle = chartStyle,
                selectedRasiNumber = chart.lagnaRasi.number,
                onSelectRasi = { onSelectChart() },
                isCompact = true
            )

            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.SpaceBetween,
                verticalAlignment = Alignment.CenterVertically
            ) {
                Text(
                    text = "Inspect",
                    style = MaterialTheme.typography.labelSmall,
                    fontWeight = FontWeight.SemiBold,
                    color = MaterialTheme.colorScheme.primary
                )
                Surface(
                    color = MaterialTheme.colorScheme.secondary.copy(alpha = 0.14f),
                    shape = RoundedCornerShape(6.dp),
                    modifier = Modifier.clickable(onClick = onCompareWithD1)
                ) {
                    Text(
                        text = "Compare D-1 →",
                        style = MaterialTheme.typography.labelSmall,
                        fontWeight = FontWeight.SemiBold,
                        color = MaterialTheme.colorScheme.secondary,
                        modifier = Modifier.padding(horizontal = 6.dp, vertical = 2.dp)
                    )
                }
            }
        }
    }
}

@Composable
private fun QuickChartSelectorStrip(
    charts: List<DivisionalChartData>,
    selectedKey: String,
    onSelectChart: (DivisionalChartData) -> Unit,
    modifier: Modifier = Modifier
) {
    LazyRow(
        modifier = modifier,
        horizontalArrangement = Arrangement.spacedBy(8.dp),
        verticalAlignment = Alignment.CenterVertically
    ) {
        items(charts, key = { "strip_${it.key}" }) { chart ->
            val selected = chart.key == selectedKey
            FilterChip(
                selected = selected,
                onClick = { onSelectChart(chart) },
                label = {
                    Text("${chart.code} • ${chart.lagnaRasi.sanskritName}")
                },
                colors = FilterChipDefaults.filterChipColors(
                    selectedContainerColor = MaterialTheme.colorScheme.primary,
                    selectedLabelColor = MaterialTheme.colorScheme.onPrimary
                )
            )
        }
    }
}

@OptIn(ExperimentalLayoutApi::class)
@Composable
private fun SpotlightChartDetailCard(
    chart: DivisionalChartData,
    placeSubtitle: String,
    dateTimeSubtitle: String,
    chartStyle: KundaliChartStyle,
    selectedRasiNumber: Int,
    onSelectRasi: (Int) -> Unit,
    onCompareClick: () -> Unit,
    modifier: Modifier = Modifier
) {
    val activeRasi = RasiInfo.fromNumber(selectedRasiNumber)
    val activeHouse = ((selectedRasiNumber - chart.lagnaRasi.number).mod(12)) + 1
    val occupants = chart.houseMap[selectedRasiNumber].orEmpty()

    Card(
        modifier = modifier.border(
            1.2.dp,
            MaterialTheme.colorScheme.primary.copy(alpha = 0.5f),
            RoundedCornerShape(22.dp)
        ),
        shape = RoundedCornerShape(22.dp),
        colors = CardDefaults.cardColors(
            containerColor = MaterialTheme.colorScheme.surfaceVariant
        )
    ) {
        Column(
            modifier = Modifier
                .fillMaxWidth()
                .padding(16.dp),
            verticalArrangement = Arrangement.spacedBy(14.dp),
            horizontalAlignment = Alignment.CenterHorizontally
        ) {
            FlowRow(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.SpaceBetween,
                verticalArrangement = Arrangement.spacedBy(8.dp)
            ) {
                Column(modifier = Modifier.weight(1f)) {
                    Row(verticalAlignment = Alignment.CenterVertically) {
                        Surface(
                            color = MaterialTheme.colorScheme.primary,
                            shape = RoundedCornerShape(8.dp)
                        ) {
                            Text(
                                text = chart.code,
                                style = MaterialTheme.typography.labelLarge,
                                fontWeight = FontWeight.Bold,
                                color = MaterialTheme.colorScheme.onPrimary,
                                modifier = Modifier.padding(horizontal = 10.dp, vertical = 4.dp)
                            )
                        }
                        Spacer(modifier = Modifier.width(10.dp))
                        Text(
                            text = chart.title,
                            style = MaterialTheme.typography.titleLarge,
                            fontWeight = FontWeight.Bold,
                            color = MaterialTheme.colorScheme.primary
                        )
                    }
                    Spacer(modifier = Modifier.height(4.dp))
                    Text(
                        text = chart.sanskritSubtitle,
                        style = MaterialTheme.typography.bodyMedium,
                        color = MaterialTheme.colorScheme.onSurfaceVariant
                    )
                }

                OutlinedButton(
                    onClick = onCompareClick,
                    shape = RoundedCornerShape(12.dp)
                ) {
                    Icon(
                        imageVector = Icons.AutoMirrored.Filled.CompareArrows,
                        contentDescription = null,
                        modifier = Modifier.size(16.dp)
                    )
                    Spacer(modifier = Modifier.width(6.dp))
                    Text("Compare D-1")
                }
            }

            KundaliChartView(
                chartTitle = chart.title,
                placeSubtitle = placeSubtitle,
                dateTimeSubtitle = dateTimeSubtitle,
                lagnaRasi = chart.lagnaRasi,
                houseMap = chart.houseMap,
                chartStyle = chartStyle,
                selectedRasiNumber = selectedRasiNumber,
                onSelectRasi = onSelectRasi,
                modifier = Modifier.widthIn(max = 460.dp)
            )

            // Interactive 12-Rasi Quick Orbit Selector Strip
            LazyRow(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.spacedBy(6.dp)
            ) {
                items(RasiInfo.entries) { rasiItem ->
                    val isRasiSelected = rasiItem.number == selectedRasiNumber
                    val countInSign = chart.houseMap[rasiItem.number]?.size ?: 0
                    Surface(
                        color = if (isRasiSelected) {
                            MaterialTheme.colorScheme.primary
                        } else {
                            MaterialTheme.colorScheme.surface.copy(alpha = 0.85f)
                        },
                        shape = RoundedCornerShape(50),
                        modifier = Modifier
                            .border(
                                width = 1.dp,
                                color = if (isRasiSelected) MaterialTheme.colorScheme.primary
                                else MaterialTheme.colorScheme.outline.copy(alpha = 0.35f),
                                shape = RoundedCornerShape(50)
                            )
                            .clickable { onSelectRasi(rasiItem.number) }
                    ) {
                        Row(
                            modifier = Modifier.padding(horizontal = 10.dp, vertical = 5.dp),
                            verticalAlignment = Alignment.CenterVertically,
                            horizontalArrangement = Arrangement.spacedBy(4.dp)
                        ) {
                            Text(
                                text = "${rasiItem.symbol} ${rasiItem.shortCode}",
                                style = MaterialTheme.typography.labelSmall,
                                fontWeight = FontWeight.Bold,
                                color = if (isRasiSelected) MaterialTheme.colorScheme.onPrimary
                                else MaterialTheme.colorScheme.onSurface
                            )
                            if (countInSign > 0) {
                                Surface(
                                    color = if (isRasiSelected) {
                                        MaterialTheme.colorScheme.onPrimary.copy(alpha = 0.22f)
                                    } else {
                                        MaterialTheme.colorScheme.secondaryContainer
                                    },
                                    shape = CircleShape
                                ) {
                                    Text(
                                        text = countInSign.toString(),
                                        style = MaterialTheme.typography.labelSmall,
                                        color = if (isRasiSelected) MaterialTheme.colorScheme.onPrimary
                                        else MaterialTheme.colorScheme.onSecondaryContainer,
                                        modifier = Modifier.padding(horizontal = 5.dp, vertical = 1.dp)
                                    )
                                }
                            }
                        }
                    }
                }
            }

            // Selected Bhava / Rasi Cell Inspector
            Surface(
                color = MaterialTheme.colorScheme.background.copy(alpha = 0.65f),
                shape = RoundedCornerShape(16.dp),
                modifier = Modifier
                    .fillMaxWidth()
                    .border(
                        1.dp,
                        MaterialTheme.colorScheme.outline.copy(alpha = 0.35f),
                        RoundedCornerShape(16.dp)
                    )
            ) {
                Column(
                    modifier = Modifier.padding(14.dp),
                    verticalArrangement = Arrangement.spacedBy(8.dp)
                ) {
                    FlowRow(
                        modifier = Modifier.fillMaxWidth(),
                        horizontalArrangement = Arrangement.SpaceBetween,
                        verticalArrangement = Arrangement.spacedBy(4.dp)
                    ) {
                        Text(
                            text = "Bhava $activeHouse • ${activeRasi.symbol} ${activeRasi.sanskritName} (${activeRasi.englishName})",
                            style = MaterialTheme.typography.titleSmall,
                            fontWeight = FontWeight.Bold,
                            color = MaterialTheme.colorScheme.primary
                        )
                        Text(
                            text = "Sign Lord: ${activeRasi.lord} • ${activeRasi.element}",
                            style = MaterialTheme.typography.labelSmall,
                            color = MaterialTheme.colorScheme.secondary
                        )
                    }

                    if (occupants.isEmpty()) {
                        Text(
                            text = "No Grahas or Sphutas occupy ${activeRasi.sanskritName} in ${chart.title}.",
                            style = MaterialTheme.typography.bodySmall,
                            color = MaterialTheme.colorScheme.onSurfaceVariant
                        )
                    } else {
                        FlowRow(
                            modifier = Modifier.fillMaxWidth(),
                            maxItemsInEachRow = 2,
                            horizontalArrangement = Arrangement.spacedBy(8.dp),
                            verticalArrangement = Arrangement.spacedBy(8.dp)
                        ) {
                            occupants.forEach { g ->
                                Surface(
                                    modifier = Modifier.weight(1f),
                                    color = MaterialTheme.colorScheme.surfaceVariant,
                                    shape = RoundedCornerShape(10.dp)
                                ) {
                                    Row(
                                        modifier = Modifier.padding(horizontal = 10.dp, vertical = 8.dp),
                                        horizontalArrangement = Arrangement.SpaceBetween,
                                        verticalAlignment = Alignment.CenterVertically
                                    ) {
                                        Column(modifier = Modifier.weight(1f)) {
                                            Text(
                                                text = "${g.symbol} ${g.name} (${g.shortLabel})",
                                                style = MaterialTheme.typography.bodyMedium,
                                                fontWeight = FontWeight.Bold,
                                                color = MaterialTheme.colorScheme.onSurface,
                                                maxLines = 1,
                                                overflow = TextOverflow.Ellipsis
                                            )
                                            Text(
                                                text = g.dignity.ifBlank { g.sanskritName },
                                                style = MaterialTheme.typography.labelSmall,
                                                color = MaterialTheme.colorScheme.secondary,
                                                maxLines = 1,
                                                overflow = TextOverflow.Ellipsis
                                            )
                                        }
                                        Spacer(modifier = Modifier.width(6.dp))
                                        Text(
                                            text = g.formattedDegree,
                                            fontFamily = JetBrainsMonoFontFamily,
                                            style = MaterialTheme.typography.labelSmall,
                                            color = MaterialTheme.colorScheme.primary
                                        )
                                    }
                                }
                            }
                        }
                    }
                }
            }

            HorizontalDivider(color = MaterialTheme.colorScheme.outline.copy(alpha = 0.3f))

            // Complete Planetary Positions Table for this Chart
            Text(
                text = "All Positions in ${chart.title}",
                style = MaterialTheme.typography.titleMedium,
                color = MaterialTheme.colorScheme.primary,
                modifier = Modifier.fillMaxWidth()
            )

            Column(
                modifier = Modifier.fillMaxWidth(),
                verticalArrangement = Arrangement.spacedBy(6.dp)
            ) {
                chart.grahas.forEachIndexed { idx, g ->
                    val rowBg = if (idx % 2 == 0) {
                        MaterialTheme.colorScheme.background.copy(alpha = 0.55f)
                    } else {
                        MaterialTheme.colorScheme.surface.copy(alpha = 0.35f)
                    }
                    Row(
                        modifier = Modifier
                            .fillMaxWidth()
                            .clip(RoundedCornerShape(10.dp))
                            .background(rowBg)
                            .clickable { onSelectRasi(g.rasi.number) }
                            .padding(horizontal = 12.dp, vertical = 8.dp),
                        horizontalArrangement = Arrangement.SpaceBetween,
                        verticalAlignment = Alignment.CenterVertically
                    ) {
                        Row(
                            verticalAlignment = Alignment.CenterVertically,
                            modifier = Modifier.weight(1.1f)
                        ) {
                            Text(
                                text = g.symbol,
                                style = MaterialTheme.typography.titleMedium,
                                color = MaterialTheme.colorScheme.primary
                            )
                            Spacer(modifier = Modifier.width(8.dp))
                            Column {
                                val retro = if (g.isRetrograde && g.id !in setOf("rahu", "ketu")) " (R)" else ""
                                val karaka = if (g.karaka.isNotBlank()) " [${g.karaka}]" else ""
                                Text(
                                    text = "${g.name}$retro$karaka",
                                    style = MaterialTheme.typography.bodyMedium,
                                    fontWeight = FontWeight.Bold,
                                    color = MaterialTheme.colorScheme.onSurface
                                )
                                if (g.dignity.isNotBlank()) {
                                    Text(
                                        text = g.dignity,
                                        style = MaterialTheme.typography.labelSmall,
                                        color = MaterialTheme.colorScheme.secondary
                                    )
                                }
                            }
                        }

                        Column(
                            horizontalAlignment = Alignment.CenterHorizontally,
                            modifier = Modifier.weight(0.9f)
                        ) {
                            Text(
                                text = "${g.rasi.symbol} ${g.rasi.sanskritName}",
                                style = MaterialTheme.typography.bodyMedium,
                                fontWeight = FontWeight.SemiBold,
                                color = MaterialTheme.colorScheme.primary
                            )
                            Text(
                                text = "House ${g.house} • Lord ${g.rasi.lord}",
                                style = MaterialTheme.typography.labelSmall,
                                color = MaterialTheme.colorScheme.onSurfaceVariant
                            )
                        }

                        Text(
                            text = g.formattedDegree,
                            fontFamily = JetBrainsMonoFontFamily,
                            style = MaterialTheme.typography.labelMedium,
                            color = MaterialTheme.colorScheme.onSurfaceVariant
                        )
                    }
                }
            }
        }
    }
}

@Composable
private fun SideBySideComparisonCard(
    d1Chart: DivisionalChartData,
    comparisonChart: DivisionalChartData,
    chartStyle: KundaliChartStyle,
    selectedRasiNumber: Int,
    onSelectRasi: (Int) -> Unit,
    modifier: Modifier = Modifier
) {
    Card(
        modifier = modifier.border(
            1.2.dp,
            MaterialTheme.colorScheme.primary.copy(alpha = 0.5f),
            RoundedCornerShape(22.dp)
        ),
        shape = RoundedCornerShape(22.dp),
        colors = CardDefaults.cardColors(
            containerColor = MaterialTheme.colorScheme.surfaceVariant
        )
    ) {
        Column(
            modifier = Modifier
                .fillMaxWidth()
                .padding(16.dp),
            verticalArrangement = Arrangement.spacedBy(14.dp)
        ) {
            Text(
                text = "Harmonic Synergy: ${d1Chart.code} Root Chart vs ${comparisonChart.title}",
                style = MaterialTheme.typography.titleLarge,
                fontWeight = FontWeight.Bold,
                color = MaterialTheme.colorScheme.primary
            )
            Text(
                text = comparisonChart.sanskritSubtitle,
                style = MaterialTheme.typography.bodySmall,
                color = MaterialTheme.colorScheme.onSurfaceVariant
            )

            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.spacedBy(10.dp)
            ) {
                Column(
                    modifier = Modifier.weight(1f),
                    horizontalAlignment = Alignment.CenterHorizontally,
                    verticalArrangement = Arrangement.spacedBy(6.dp)
                ) {
                    Text(
                        text = "${d1Chart.code} • ${d1Chart.lagnaRasi.sanskritName}",
                        style = MaterialTheme.typography.titleSmall,
                        fontWeight = FontWeight.Bold,
                        color = MaterialTheme.colorScheme.primary,
                        maxLines = 1,
                        overflow = TextOverflow.Ellipsis
                    )
                    KundaliChartView(
                        chartTitle = d1Chart.code,
                        placeSubtitle = "",
                        dateTimeSubtitle = "",
                        lagnaRasi = d1Chart.lagnaRasi,
                        houseMap = d1Chart.houseMap,
                        chartStyle = chartStyle,
                        selectedRasiNumber = selectedRasiNumber,
                        onSelectRasi = onSelectRasi,
                        isCompact = true
                    )
                }

                Column(
                    modifier = Modifier.weight(1f),
                    horizontalAlignment = Alignment.CenterHorizontally,
                    verticalArrangement = Arrangement.spacedBy(6.dp)
                ) {
                    Text(
                        text = "${comparisonChart.code} • ${comparisonChart.lagnaRasi.sanskritName}",
                        style = MaterialTheme.typography.titleSmall,
                        fontWeight = FontWeight.Bold,
                        color = MaterialTheme.colorScheme.secondary,
                        maxLines = 1,
                        overflow = TextOverflow.Ellipsis
                    )
                    KundaliChartView(
                        chartTitle = comparisonChart.code,
                        placeSubtitle = "",
                        dateTimeSubtitle = "",
                        lagnaRasi = comparisonChart.lagnaRasi,
                        houseMap = comparisonChart.houseMap,
                        chartStyle = chartStyle,
                        selectedRasiNumber = selectedRasiNumber,
                        onSelectRasi = onSelectRasi,
                        isCompact = true
                    )
                }
            }

            // Synchronized 12-Rasi Quick Selector Strip for Both Charts
            LazyRow(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.spacedBy(6.dp)
            ) {
                items(RasiInfo.entries) { rasiItem ->
                    val isRasiSelected = rasiItem.number == selectedRasiNumber
                    Surface(
                        color = if (isRasiSelected) {
                            MaterialTheme.colorScheme.primary
                        } else {
                            MaterialTheme.colorScheme.surface.copy(alpha = 0.85f)
                        },
                        shape = RoundedCornerShape(50),
                        modifier = Modifier
                            .border(
                                width = 1.dp,
                                color = if (isRasiSelected) MaterialTheme.colorScheme.primary
                                else MaterialTheme.colorScheme.outline.copy(alpha = 0.35f),
                                shape = RoundedCornerShape(50)
                            )
                            .clickable { onSelectRasi(rasiItem.number) }
                    ) {
                        Text(
                            text = "${rasiItem.symbol} ${rasiItem.sanskritName}",
                            style = MaterialTheme.typography.labelSmall,
                            fontWeight = FontWeight.Bold,
                            color = if (isRasiSelected) MaterialTheme.colorScheme.onPrimary
                            else MaterialTheme.colorScheme.onSurface,
                            modifier = Modifier.padding(horizontal = 10.dp, vertical = 5.dp)
                        )
                    }
                }
            }

            HorizontalDivider(color = MaterialTheme.colorScheme.outline.copy(alpha = 0.3f))

            Text(
                text = "Planetary Shift & Vargottama Alignment (${d1Chart.code} → ${comparisonChart.code})",
                style = MaterialTheme.typography.titleSmall,
                fontWeight = FontWeight.Bold,
                color = MaterialTheme.colorScheme.primary
            )

            val compById = comparisonChart.grahas.associateBy { it.id }
            d1Chart.grahas.forEachIndexed { idx, d1G ->
                val vG = compById[d1G.id] ?: return@forEachIndexed
                val isSameRasi = d1G.rasi == vG.rasi && d1Chart.key != comparisonChart.key
                val rowBg = if (isSameRasi) {
                    MaterialTheme.colorScheme.primaryContainer.copy(alpha = 0.55f)
                } else if (idx % 2 == 0) {
                    MaterialTheme.colorScheme.background.copy(alpha = 0.5f)
                } else {
                    MaterialTheme.colorScheme.surface.copy(alpha = 0.3f)
                }

                Row(
                    modifier = Modifier
                        .fillMaxWidth()
                        .clip(RoundedCornerShape(10.dp))
                        .background(rowBg)
                        .clickable { onSelectRasi(vG.rasi.number) }
                        .padding(horizontal = 12.dp, vertical = 8.dp),
                    horizontalArrangement = Arrangement.SpaceBetween,
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    Text(
                        text = "${d1G.symbol} ${d1G.name}",
                        style = MaterialTheme.typography.bodyMedium,
                        fontWeight = FontWeight.Bold,
                        color = MaterialTheme.colorScheme.onSurface,
                        modifier = Modifier.weight(0.32f)
                    )
                    Text(
                        text = "${d1G.rasi.sanskritName} (H${d1G.house})",
                        style = MaterialTheme.typography.bodySmall,
                        color = MaterialTheme.colorScheme.onSurfaceVariant,
                        modifier = Modifier.weight(0.30f)
                    )
                    Text(
                        text = "→ ${vG.rasi.sanskritName} (H${vG.house})",
                        style = MaterialTheme.typography.bodySmall,
                        fontWeight = FontWeight.Bold,
                        color = if (isSameRasi) MaterialTheme.colorScheme.primary
                        else MaterialTheme.colorScheme.secondary,
                        modifier = Modifier.weight(0.38f)
                    )
                }
            }
        }
    }
}
