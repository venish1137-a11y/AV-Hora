package com.example.ui.screens

import android.content.Intent
import androidx.compose.animation.AnimatedVisibility
import androidx.compose.foundation.border
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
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
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.BookmarkAdd
import androidx.compose.material.icons.filled.Code
import androidx.compose.material.icons.filled.DeleteOutline
import androidx.compose.material.icons.filled.Description
import androidx.compose.material.icons.filled.ExpandLess
import androidx.compose.material.icons.filled.ExpandMore
import androidx.compose.material.icons.filled.FolderOpen
import androidx.compose.material.icons.filled.Share
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.HorizontalDivider
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedButton
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.saveable.rememberSaveable
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.shadow
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import com.example.data.local.SavedHoroscopeEntity
import com.example.data.model.DeterministicLayerOneSynthesizer
import com.example.data.model.LocalTerminologyMode
import com.example.data.model.PredictiveHorizonPart
import com.example.data.model.TemporalEra
import com.example.data.model.TemporalPredictiveAstrologyEngine
import com.example.data.repository.CloudHoroscopeRecord
import com.example.ui.components.GlobalReportExportCard
import com.example.ui.viewmodel.AiJyotishReading
import com.example.ui.viewmodel.AiReadingUiState
import com.example.ui.viewmodel.FormInputState
import com.example.ui.viewmodel.HoroscopeUiState

@Composable
fun ReportsScreen(
    formState: FormInputState,
    uiState: HoroscopeUiState,
    structuredReadingState: AiReadingUiState<AiJyotishReading>,
    aiSummary: String?,
    savedHoroscopes: List<SavedHoroscopeEntity>,
    cloudCharts: List<CloudHoroscopeRecord>,
    curlCommand: String,
    onSaveCurrentReading: () -> Unit,
    onLoadSavedHoroscope: (SavedHoroscopeEntity) -> Unit,
    onDeleteSavedHoroscope: (SavedHoroscopeEntity) -> Unit,
    onLoadCloudHoroscope: (CloudHoroscopeRecord) -> Unit,
    onDeleteCloudHoroscope: (String) -> Unit,
    onOpenChartWorkspace: () -> Unit,
    onCopiedMessage: (String) -> Unit,
    modifier: Modifier = Modifier
) {
    val context = LocalContext.current
    val terminologyMode = LocalTerminologyMode.current
    var expandFullSynthesisReport by rememberSaveable { mutableStateOf(false) }
    var expandTemporalReport by rememberSaveable { mutableStateOf(false) }
    var expandDeveloperInspector by rememberSaveable { mutableStateOf(false) }

    fun shareTextReport(title: String, body: String) {
        val sendIntent = Intent(Intent.ACTION_SEND).apply {
            type = "text/plain"
            putExtra(Intent.EXTRA_SUBJECT, title)
            putExtra(Intent.EXTRA_TEXT, body)
        }
        context.startActivity(Intent.createChooser(sendIntent, "Share Astrological Report"))
    }

    LazyColumn(
        modifier = modifier
            .fillMaxSize()
            .testTag("reports_screen_list"),
        contentPadding = PaddingValues(horizontal = 16.dp, vertical = 16.dp),
        verticalArrangement = Arrangement.spacedBy(16.dp),
        horizontalAlignment = Alignment.CenterHorizontally
    ) {
        // 1. Screen Intro & Save Current Snapshot Action
        item {
            Row(
                modifier = Modifier
                    .fillMaxWidth()
                    .widthIn(max = 680.dp),
                horizontalArrangement = Arrangement.SpaceBetween,
                verticalAlignment = Alignment.CenterVertically
            ) {
                Column(modifier = Modifier.weight(1f)) {
                    Text(
                        text = "Reports & Printable Dossiers",
                        style = MaterialTheme.typography.headlineSmall,
                        fontWeight = FontWeight.Bold,
                        color = MaterialTheme.colorScheme.onBackground
                    )
                    Text(
                        text = "Download PDF reports, share complete readings, or reopen saved chart snapshots",
                        style = MaterialTheme.typography.bodySmall,
                        color = MaterialTheme.colorScheme.onSurfaceVariant
                    )
                }
                OutlinedButton(
                    onClick = onSaveCurrentReading,
                    shape = RoundedCornerShape(12.dp),
                    modifier = Modifier.testTag("reports_save_snapshot_button")
                ) {
                    Icon(
                        imageVector = Icons.Default.BookmarkAdd,
                        contentDescription = "Save Reading",
                        modifier = Modifier.size(16.dp)
                    )
                    Spacer(modifier = Modifier.width(6.dp))
                    Text("Save Snapshot")
                }
            }
        }

        // 2. Primary Printable 2-Page PDF Horoscope Dossier Card (contains the single primary CTA button)
        if (uiState is HoroscopeUiState.Success) {
            val parsed = uiState.data
            val nativeName = formState.name.ifBlank { parsed.request.place }
            val reading = (structuredReadingState as? AiReadingUiState.Success)?.data
                ?: DeterministicLayerOneSynthesizer.buildLayerOneSynthesis(parsed, nativeName, terminologyMode)

            item {
                GlobalReportExportCard(
                    nativeName = nativeName,
                    parsed = parsed,
                    aiSummary = aiSummary ?: reading.toPlainSummary(),
                    modifier = Modifier
                        .fillMaxWidth()
                        .widthIn(max = 680.dp)
                )
            }

            // 3. Report Card 1: 11-Part Natal Synthesis Report (Clean Card with Share & Progressive Disclosure)
            item {
                Card(
                    modifier = Modifier
                        .fillMaxWidth()
                        .widthIn(max = 680.dp)
                        .shadow(elevation = 4.dp, shape = RoundedCornerShape(18.dp))
                        .border(1.dp, MaterialTheme.colorScheme.outline, RoundedCornerShape(18.dp))
                        .testTag("report_card_11part_synthesis"),
                    shape = RoundedCornerShape(18.dp),
                    colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surface)
                ) {
                    Column(
                        modifier = Modifier.padding(18.dp),
                        verticalArrangement = Arrangement.spacedBy(12.dp)
                    ) {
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
                                Icon(
                                    imageVector = Icons.Default.Description,
                                    contentDescription = null,
                                    tint = MaterialTheme.colorScheme.primary
                                )
                                Column {
                                    Text(
                                        text = "Complete 11-Part Natal Reading",
                                        style = MaterialTheme.typography.titleMedium,
                                        fontWeight = FontWeight.Bold,
                                        color = MaterialTheme.colorScheme.onSurface
                                    )
                                    Text(
                                        text = reading.headline,
                                        style = MaterialTheme.typography.bodySmall,
                                        color = MaterialTheme.colorScheme.onSurfaceVariant
                                    )
                                }
                            }
                            OutlinedButton(
                                onClick = {
                                    shareTextReport(
                                        title = "11-Part Astrological Reading — $nativeName",
                                        body = reading.toPlainSummary()
                                    )
                                },
                                shape = RoundedCornerShape(10.dp),
                                contentPadding = PaddingValues(horizontal = 12.dp, vertical = 6.dp)
                            ) {
                                Icon(
                                    imageVector = Icons.Default.Share,
                                    contentDescription = "Share Reading",
                                    modifier = Modifier.size(15.dp)
                                )
                                Spacer(modifier = Modifier.width(6.dp))
                                Text("Share", style = MaterialTheme.typography.labelMedium)
                            }
                        }

                        Text(
                            text = reading.personalityAndLagna,
                            style = MaterialTheme.typography.bodyMedium,
                            color = MaterialTheme.colorScheme.onSurface
                        )

                        Surface(
                            color = MaterialTheme.colorScheme.surfaceVariant,
                            shape = RoundedCornerShape(12.dp),
                            modifier = Modifier
                                .fillMaxWidth()
                                .clickable { expandFullSynthesisReport = !expandFullSynthesisReport }
                        ) {
                            Row(
                                modifier = Modifier
                                    .fillMaxWidth()
                                    .padding(horizontal = 14.dp, vertical = 10.dp),
                                horizontalArrangement = Arrangement.SpaceBetween,
                                verticalAlignment = Alignment.CenterVertically
                            ) {
                                Text(
                                    text = if (expandFullSynthesisReport) "Hide Full 11-Part Chapters" else "Read All 11 Chapters (Career, Wealth, Marriage, Yogas, Remedies)",
                                    style = MaterialTheme.typography.labelMedium,
                                    fontWeight = FontWeight.SemiBold,
                                    color = MaterialTheme.colorScheme.primary
                                )
                                Icon(
                                    imageVector = if (expandFullSynthesisReport) Icons.Default.ExpandLess else Icons.Default.ExpandMore,
                                    contentDescription = null,
                                    tint = MaterialTheme.colorScheme.primary
                                )
                            }
                        }

                        AnimatedVisibility(visible = expandFullSynthesisReport) {
                            Column(verticalArrangement = Arrangement.spacedBy(10.dp)) {
                                ReportSectionBlock("Moon, Nakshatra & Bio-Rhythm", reading.moonAndNakshatra)
                                ReportSectionBlock("Soul Purpose & Karakamsa", reading.soulPurposeAndKarakamsa)
                                ReportSectionBlock("Career, Dharma & 10th Cusp", reading.careerAndDharma)
                                ReportSectionBlock("Wealth, Indu Lagna & Lots", reading.wealthAndInduLagna)
                                ReportSectionBlock("Marriage, Upapada & 7th Cusp", reading.marriageAndUpapada)
                                ReportSectionBlock("Classical Yogas & Doshas", reading.yogasAndDoshaAnalysis)
                                ReportSectionBlock("Health, Nadi & Kota Fortress", reading.healthAndAyurvedaNadi)
                                ReportSectionBlock("Dasha & Transit Forecast", reading.dashaForecast)
                                ReportSectionBlock(
                                    "Personalized Vedic Remedies",
                                    reading.auspiciousRemedies.joinToString("\n• ", prefix = "• ")
                                )
                            }
                        }
                    }
                }
            }

            // 4. Report Card 2: 4-Part Past • Current • Future Forecast Report (Daily, Weekly, Monthly, Yearly)
            item {
                val daily = remember(parsed, terminologyMode) {
                    TemporalPredictiveAstrologyEngine.computeHorizonPrediction(parsed, PredictiveHorizonPart.DAILY, TemporalEra.CURRENT, 0, terminologyMode)
                }
                val weekly = remember(parsed, terminologyMode) {
                    TemporalPredictiveAstrologyEngine.computeHorizonPrediction(parsed, PredictiveHorizonPart.WEEKLY, TemporalEra.CURRENT, 0, terminologyMode)
                }
                val monthly = remember(parsed, terminologyMode) {
                    TemporalPredictiveAstrologyEngine.computeHorizonPrediction(parsed, PredictiveHorizonPart.MONTHLY, TemporalEra.CURRENT, 0, terminologyMode)
                }
                val yearly = remember(parsed, terminologyMode) {
                    TemporalPredictiveAstrologyEngine.computeHorizonPrediction(parsed, PredictiveHorizonPart.YEARLY, TemporalEra.CURRENT, 0, terminologyMode)
                }

                Card(
                    modifier = Modifier
                        .fillMaxWidth()
                        .widthIn(max = 680.dp)
                        .shadow(elevation = 4.dp, shape = RoundedCornerShape(18.dp))
                        .border(1.dp, MaterialTheme.colorScheme.outline, RoundedCornerShape(18.dp))
                        .testTag("report_card_4part_forecast"),
                    shape = RoundedCornerShape(18.dp),
                    colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surface)
                ) {
                    Column(
                        modifier = Modifier.padding(18.dp),
                        verticalArrangement = Arrangement.spacedBy(12.dp)
                    ) {
                        Row(
                            modifier = Modifier.fillMaxWidth(),
                            horizontalArrangement = Arrangement.SpaceBetween,
                            verticalAlignment = Alignment.CenterVertically
                        ) {
                            Column(modifier = Modifier.weight(1f)) {
                                Text(
                                    text = "4-Part Temporal Forecast Report",
                                    style = MaterialTheme.typography.titleMedium,
                                    fontWeight = FontWeight.Bold,
                                    color = MaterialTheme.colorScheme.onSurface
                                )
                                Text(
                                    text = "Daily (${daily.overallHarmonyScore}%) • Weekly (${weekly.overallHarmonyScore}%) • Monthly (${monthly.overallHarmonyScore}%) • Yearly (${yearly.overallHarmonyScore}%)",
                                    style = MaterialTheme.typography.bodySmall,
                                    color = MaterialTheme.colorScheme.primary
                                )
                            }
                            OutlinedButton(
                                onClick = {
                                    val body = buildString {
                                        appendLine("4-PART TEMPORAL FORECAST — $nativeName")
                                        appendLine()
                                        appendLine("1. DAILY: ${daily.periodDateRangeLabel} (${daily.overallHarmonyScore}%)")
                                        appendLine(daily.executiveSynthesis)
                                        appendLine()
                                        appendLine("2. WEEKLY: ${weekly.periodDateRangeLabel} (${weekly.overallHarmonyScore}%)")
                                        appendLine(weekly.executiveSynthesis)
                                        appendLine()
                                        appendLine("3. MONTHLY: ${monthly.periodDateRangeLabel} (${monthly.overallHarmonyScore}%)")
                                        appendLine(monthly.executiveSynthesis)
                                        appendLine()
                                        appendLine("4. YEARLY: ${yearly.periodDateRangeLabel} (${yearly.overallHarmonyScore}%)")
                                        appendLine(yearly.executiveSynthesis)
                                    }
                                    shareTextReport("4-Part Forecast — $nativeName", body)
                                },
                                shape = RoundedCornerShape(10.dp),
                                contentPadding = PaddingValues(horizontal = 12.dp, vertical = 6.dp)
                            ) {
                                Icon(
                                    imageVector = Icons.Default.Share,
                                    contentDescription = "Share Forecast",
                                    modifier = Modifier.size(15.dp)
                                )
                                Spacer(modifier = Modifier.width(6.dp))
                                Text("Share", style = MaterialTheme.typography.labelMedium)
                            }
                        }

                        Surface(
                            color = MaterialTheme.colorScheme.surfaceVariant,
                            shape = RoundedCornerShape(12.dp),
                            modifier = Modifier
                                .fillMaxWidth()
                                .clickable { expandTemporalReport = !expandTemporalReport }
                        ) {
                            Row(
                                modifier = Modifier
                                    .fillMaxWidth()
                                    .padding(horizontal = 14.dp, vertical = 10.dp),
                                horizontalArrangement = Arrangement.SpaceBetween,
                                verticalAlignment = Alignment.CenterVertically
                            ) {
                                Text(
                                    text = if (expandTemporalReport) "Hide 4-Part Forecast Details" else "View Daily, Weekly, Monthly & Yearly Chapters",
                                    style = MaterialTheme.typography.labelMedium,
                                    fontWeight = FontWeight.SemiBold,
                                    color = MaterialTheme.colorScheme.primary
                                )
                                Icon(
                                    imageVector = if (expandTemporalReport) Icons.Default.ExpandLess else Icons.Default.ExpandMore,
                                    contentDescription = null,
                                    tint = MaterialTheme.colorScheme.primary
                                )
                            }
                        }

                        AnimatedVisibility(visible = expandTemporalReport) {
                            Column(verticalArrangement = Arrangement.spacedBy(10.dp)) {
                                ReportSectionBlock("1. Daily (${daily.periodDateRangeLabel})", daily.executiveSynthesis)
                                ReportSectionBlock("2. Weekly (${weekly.periodDateRangeLabel})", weekly.executiveSynthesis)
                                ReportSectionBlock("3. Monthly (${monthly.periodDateRangeLabel})", monthly.executiveSynthesis)
                                ReportSectionBlock("4. Yearly (${yearly.periodDateRangeLabel})", yearly.executiveSynthesis)
                            }
                        }
                    }
                }
            }
        }

        // 5. Saved Reading Snapshots (Local & Cloud)
        item {
            Column(
                modifier = Modifier
                    .fillMaxWidth()
                    .widthIn(max = 680.dp),
                verticalArrangement = Arrangement.spacedBy(10.dp)
            ) {
                Text(
                    text = "Saved Reading Snapshots (${savedHoroscopes.size + cloudCharts.size})",
                    style = MaterialTheme.typography.titleMedium,
                    fontWeight = FontWeight.Bold,
                    color = MaterialTheme.colorScheme.onBackground
                )

                if (savedHoroscopes.isEmpty() && cloudCharts.isEmpty()) {
                    Surface(
                        color = MaterialTheme.colorScheme.surface,
                        shape = RoundedCornerShape(16.dp),
                        modifier = Modifier
                            .fillMaxWidth()
                            .border(1.dp, MaterialTheme.colorScheme.outline, RoundedCornerShape(16.dp))
                    ) {
                        Text(
                            text = "No saved snapshots yet. Tap 'Save Snapshot' at the top right to store your current chart and reading.",
                            style = MaterialTheme.typography.bodyMedium,
                            color = MaterialTheme.colorScheme.onSurfaceVariant,
                            modifier = Modifier.padding(16.dp)
                        )
                    }
                }
            }
        }

        items(savedHoroscopes, key = { "report_local_${it.id}" }) { item ->
            Card(
                modifier = Modifier
                    .fillMaxWidth()
                    .widthIn(max = 680.dp)
                    .border(1.dp, MaterialTheme.colorScheme.outline, RoundedCornerShape(16.dp)),
                shape = RoundedCornerShape(16.dp),
                colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surface)
            ) {
                Row(
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(16.dp),
                    horizontalArrangement = Arrangement.SpaceBetween,
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    Column(modifier = Modifier.weight(1f)) {
                        Text(
                            text = "${item.place} • ${item.lagnaName} Ascendant",
                            style = MaterialTheme.typography.titleSmall,
                            fontWeight = FontWeight.SemiBold,
                            color = MaterialTheme.colorScheme.onSurface
                        )
                        Text(
                            text = "${item.date} at ${item.time.take(5)} • ${item.nakshatraName} Moon",
                            style = MaterialTheme.typography.bodySmall,
                            color = MaterialTheme.colorScheme.onSurfaceVariant
                        )
                    }
                    Row(horizontalArrangement = Arrangement.spacedBy(4.dp)) {
                        IconButton(
                            onClick = {
                                onLoadSavedHoroscope(item)
                                onOpenChartWorkspace()
                            }
                        ) {
                            Icon(
                                imageVector = Icons.Default.FolderOpen,
                                contentDescription = "Open Chart",
                                tint = MaterialTheme.colorScheme.primary
                            )
                        }
                        IconButton(
                            onClick = {
                                shareTextReport(
                                    title = "Saved Horoscope — ${item.place}",
                                    body = "Birth Chart: ${item.place} (${item.date} at ${item.time})\nAscendant: ${item.lagnaName}\nNakshatra: ${item.nakshatraName}"
                                )
                            }
                        ) {
                            Icon(
                                imageVector = Icons.Default.Share,
                                contentDescription = "Share Snapshot",
                                tint = MaterialTheme.colorScheme.onSurfaceVariant
                            )
                        }
                        IconButton(onClick = { onDeleteSavedHoroscope(item) }) {
                            Icon(
                                imageVector = Icons.Default.DeleteOutline,
                                contentDescription = "Delete Snapshot",
                                tint = MaterialTheme.colorScheme.onSurfaceVariant
                            )
                        }
                    }
                }
            }
        }

        items(cloudCharts, key = { "report_cloud_${it.id}" }) { record ->
            Card(
                modifier = Modifier
                    .fillMaxWidth()
                    .widthIn(max = 680.dp)
                    .border(1.dp, MaterialTheme.colorScheme.outline, RoundedCornerShape(16.dp)),
                shape = RoundedCornerShape(16.dp),
                colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surface)
            ) {
                Column(
                    modifier = Modifier.padding(16.dp),
                    verticalArrangement = Arrangement.spacedBy(8.dp)
                ) {
                    Row(
                        modifier = Modifier.fillMaxWidth(),
                        horizontalArrangement = Arrangement.SpaceBetween,
                        verticalAlignment = Alignment.CenterVertically
                    ) {
                        Column(modifier = Modifier.weight(1f)) {
                            Text(
                                text = "${record.place} • ${record.lagnaName} (Cloud Synced)",
                                style = MaterialTheme.typography.titleSmall,
                                fontWeight = FontWeight.SemiBold,
                                color = MaterialTheme.colorScheme.onSurface
                            )
                            Text(
                                text = "${record.date} at ${record.time.take(5)} • ${record.nakshatraName} Moon",
                                style = MaterialTheme.typography.bodySmall,
                                color = MaterialTheme.colorScheme.onSurfaceVariant
                            )
                        }
                        Row {
                            IconButton(
                                onClick = {
                                    onLoadCloudHoroscope(record)
                                    onOpenChartWorkspace()
                                }
                            ) {
                                Icon(
                                    imageVector = Icons.Default.FolderOpen,
                                    contentDescription = "Open Cloud Chart",
                                    tint = MaterialTheme.colorScheme.primary
                                )
                            }
                            IconButton(onClick = { onDeleteCloudHoroscope(record.id) }) {
                                Icon(
                                    imageVector = Icons.Default.DeleteOutline,
                                    contentDescription = "Delete Cloud Chart",
                                    tint = MaterialTheme.colorScheme.onSurfaceVariant
                                )
                            }
                        }
                    }
                    if (!record.aiReading.isNullOrBlank()) {
                        Text(
                            text = record.aiReading.take(220) + if (record.aiReading.length > 220) "…" else "",
                            style = MaterialTheme.typography.bodySmall,
                            color = MaterialTheme.colorScheme.onSurfaceVariant
                        )
                    }
                }
            }
        }

        // 6. Progressive Disclosure: Technical Ephemeris & API JSON Inspector
        item {
            Column(
                modifier = Modifier
                    .fillMaxWidth()
                    .widthIn(max = 680.dp),
                verticalArrangement = Arrangement.spacedBy(8.dp)
            ) {
                Surface(
                    color = MaterialTheme.colorScheme.surface,
                    shape = RoundedCornerShape(14.dp),
                    modifier = Modifier
                        .fillMaxWidth()
                        .border(1.dp, MaterialTheme.colorScheme.outline, RoundedCornerShape(14.dp))
                        .clickable { expandDeveloperInspector = !expandDeveloperInspector }
                ) {
                    Row(
                        modifier = Modifier
                            .fillMaxWidth()
                            .padding(14.dp),
                        horizontalArrangement = Arrangement.SpaceBetween,
                        verticalAlignment = Alignment.CenterVertically
                    ) {
                        Row(
                            verticalAlignment = Alignment.CenterVertically,
                            horizontalArrangement = Arrangement.spacedBy(10.dp)
                        ) {
                            Icon(
                                imageVector = Icons.Default.Code,
                                contentDescription = null,
                                tint = MaterialTheme.colorScheme.onSurfaceVariant
                            )
                            Column {
                                Text(
                                    text = "Advanced Ephemeris Data & JSON Export",
                                    style = MaterialTheme.typography.titleSmall,
                                    color = MaterialTheme.colorScheme.onSurface
                                )
                                Text(
                                    text = "Inspect raw astronomical response & copy cURL command",
                                    style = MaterialTheme.typography.bodySmall,
                                    color = MaterialTheme.colorScheme.onSurfaceVariant
                                )
                            }
                        }
                        Icon(
                            imageVector = if (expandDeveloperInspector) Icons.Default.ExpandLess else Icons.Default.ExpandMore,
                            contentDescription = "Toggle Inspector",
                            tint = MaterialTheme.colorScheme.primary
                        )
                    }
                }

                AnimatedVisibility(visible = expandDeveloperInspector) {
                    ApiExplorerScreen(
                        curlCommand = curlCommand,
                        uiState = uiState,
                        onCopiedMessage = onCopiedMessage,
                        onOpenAllCharts = onOpenChartWorkspace,
                        modifier = Modifier
                            .fillMaxWidth()
                            .height(540.dp)
                    )
                }
            }
        }

        // 7. Trust Disclaimer
        item {
            TrustDisclaimerBanner(
                modifier = Modifier
                    .fillMaxWidth()
                    .widthIn(max = 680.dp)
            )
        }
    }
}

@Composable
private fun ReportSectionBlock(
    title: String,
    content: String
) {
    if (content.isBlank()) return
    Surface(
        color = MaterialTheme.colorScheme.surfaceVariant.copy(alpha = 0.6f),
        shape = RoundedCornerShape(12.dp),
        modifier = Modifier.fillMaxWidth()
    ) {
        Column(
            modifier = Modifier.padding(12.dp),
            verticalArrangement = Arrangement.spacedBy(4.dp)
        ) {
            Text(
                text = title,
                style = MaterialTheme.typography.labelLarge,
                fontWeight = FontWeight.SemiBold,
                color = MaterialTheme.colorScheme.primary
            )
            Text(
                text = content,
                style = MaterialTheme.typography.bodySmall,
                color = MaterialTheme.colorScheme.onSurface
            )
        }
    }
}
