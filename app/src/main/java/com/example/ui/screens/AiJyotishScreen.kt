package com.example.ui.screens

import androidx.compose.animation.AnimatedVisibility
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
import androidx.compose.foundation.layout.heightIn
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.layout.widthIn
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.Send
import androidx.compose.material.icons.filled.AutoAwesome
import androidx.compose.material.icons.filled.CloudUpload
import androidx.compose.material.icons.filled.ExpandLess
import androidx.compose.material.icons.filled.ExpandMore
import androidx.compose.material.icons.filled.TipsAndUpdates
import androidx.compose.material.icons.filled.Translate
import androidx.compose.material3.AssistChip
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.CircularProgressIndicator
import androidx.compose.material3.FilterChip
import androidx.compose.material3.FilterChipDefaults
import androidx.compose.material3.HorizontalDivider
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedButton
import androidx.compose.material3.OutlinedTextField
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
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import com.example.R
import com.example.ui.components.CosmicObservatoryHeroCard
import com.example.ui.viewmodel.AiJyotishReading
import com.example.ui.viewmodel.AiPreferredLanguage
import com.example.ui.viewmodel.AiReadingUiState
import com.example.ui.viewmodel.HoroscopeUiState

private data class SimpleLanguagePrompt(
    val badge: String,
    val label: String,
    val prompt: String
)

private val SIMPLE_LANGUAGE_PROMPTS = listOf(
    SimpleLanguagePrompt(
        badge = "START HERE",
        label = "Explain my birth chart in super simple everyday words",
        prompt = "Explain my Rising Sign, Moon Sign, Birth Star, and main personality strengths in very simple, everyday words with zero astrology jargon."
    ),
    SimpleLanguagePrompt(
        badge = "YOGAS",
        label = "Translate my active Yogas & Doshas simply",
        prompt = "Translate all active Yogas and Doshas in my birth chart into plain, reassuring everyday language — what good things they bring and what simple habits help."
    ),
    SimpleLanguagePrompt(
        badge = "TIMING",
        label = "What does my current Dasha & transit mean right now?",
        prompt = "Explain my current Mahadasha, Antardasha, and live planetary transits in simple, practical day-to-day terms — what to focus on and what to be patient with."
    ),
    SimpleLanguagePrompt(
        badge = "CAREER",
        label = "Explain my career & money path simply",
        prompt = "Explain my career direction, 10th house strengths, wealth points (Indu Lagna & SAV), and best work style in simple, easy-to-follow words."
    ),
    SimpleLanguagePrompt(
        badge = "LOVE",
        label = "Explain my marriage & relationships simply",
        prompt = "Explain my 7th house, Darakaraka, Upapada Lagna, and relationship style in simple, warm, everyday words."
    ),
    SimpleLanguagePrompt(
        badge = "TERMS",
        label = "Explain KP Sub-Lords, Shadbala & Laghu Parashari simply",
        prompt = "I don't understand technical words like KP Sub-Lord, Shadbala, Laghu Parashari, and Arudha Lagna. Explain what they mean for MY specific chart like I'm a complete beginner."
    ),
    SimpleLanguagePrompt(
        badge = "SHASTRAS",
        label = "Summarize my matched classical Shastra verses simply",
        prompt = "Summarize the key classical Sanskrit Shastra rules that match my chart into 5 simple, practical life lessons anyone can understand."
    ),
    SimpleLanguagePrompt(
        badge = "REMEDIES",
        label = "Simple daily habits & remedies for my chart",
        prompt = "Give me simple, practical daily habits, mindset tips, and traditional remedies suited to my chart in clear everyday language."
    )
)

/**
 * Dedicated Secondary AI Tab (**AI Language & Simple Translator**):
 * Houses 100% of the app's AI capabilities exclusively in this tab as a secondary option
 * for users who want predictions, classical terms, or Shastra rules explained in simple
 * everyday words or translated into their preferred language.
 */
@OptIn(ExperimentalLayoutApi::class)
@Composable
fun AiJyotishScreen(
    horoscopeUiState: HoroscopeUiState,
    selectedLanguage: AiPreferredLanguage,
    onSelectLanguage: (AiPreferredLanguage) -> Unit,
    structuredReadingState: AiReadingUiState<AiJyotishReading>,
    streamConsultationState: AiReadingUiState<String>,
    onGenerateStructuredReading: () -> Unit,
    onAskCustomQuestion: (String) -> Unit,
    onSaveChartWithAiToCloud: () -> Unit,
    modifier: Modifier = Modifier
) {
    var customQuestion by rememberSaveable { mutableStateOf("") }
    var showSecondaryReading by rememberSaveable { mutableStateOf(false) }

    LazyColumn(
        modifier = modifier
            .fillMaxSize()
            .testTag("ai_language_screen_list"),
        contentPadding = PaddingValues(16.dp),
        verticalArrangement = Arrangement.spacedBy(16.dp),
        horizontalAlignment = Alignment.CenterHorizontally
    ) {
        // 1. Dedicated AI Language Hero Banner
        item(key = "ai_language_hero") {
            CosmicObservatoryHeroCard(
                drawableRes = R.drawable.img_shastra_mandala,
                badgeText = "SECONDARY OPTION • AI LANGUAGE TRANSLATOR",
                title = "AI Simple Language Helper",
                subtitle = "Don't understand an astrology term, Sanskrit shloka, or prediction? Pick your language below and let AI translate & explain your chart in simple, everyday words.",
                accentColor = Color(0xFF38BDF8),
                metricPills = listOf(
                    "Role" to "Language & Simplicity",
                    "Languages" to "9 Supported",
                    "Active" to selectedLanguage.displayLabel,
                    "AI Scope" to "This Tab Only"
                ),
                modifier = Modifier
                    .fillMaxWidth()
                    .widthIn(max = 680.dp)
            )
        }

        // 2. Choose Your Preferred Language Card
        item(key = "ai_language_picker_card") {
            Card(
                modifier = Modifier
                    .fillMaxWidth()
                    .widthIn(max = 680.dp)
                    .border(
                        1.2.dp,
                        Brush.horizontalGradient(
                            colors = listOf(
                                MaterialTheme.colorScheme.primary,
                                MaterialTheme.colorScheme.secondary
                            )
                        ),
                        RoundedCornerShape(20.dp)
                    )
                    .testTag("ai_language_picker_card"),
                shape = RoundedCornerShape(20.dp),
                colors = CardDefaults.cardColors(
                    containerColor = MaterialTheme.colorScheme.surfaceVariant
                )
            ) {
                Column(
                    modifier = Modifier.padding(16.dp),
                    verticalArrangement = Arrangement.spacedBy(10.dp)
                ) {
                    Row(
                        verticalAlignment = Alignment.CenterVertically,
                        horizontalArrangement = Arrangement.spacedBy(10.dp)
                    ) {
                        Surface(
                            color = MaterialTheme.colorScheme.primaryContainer,
                            shape = CircleShape,
                            modifier = Modifier.size(38.dp)
                        ) {
                            Box(contentAlignment = Alignment.Center) {
                                Icon(
                                    imageVector = Icons.Default.Translate,
                                    contentDescription = "Choose Language",
                                    tint = MaterialTheme.colorScheme.primary
                                )
                            }
                        }
                        Column {
                            Text(
                                text = "Step 1: Choose Your Language",
                                style = MaterialTheme.typography.titleMedium,
                                fontWeight = FontWeight.Bold
                            )
                            Text(
                                text = "AI answers and secondary predictions will be written strictly in simple ${selectedLanguage.displayLabel} (${selectedLanguage.nativeScriptLabel}).",
                                style = MaterialTheme.typography.bodySmall,
                                color = MaterialTheme.colorScheme.onSurfaceVariant
                            )
                        }
                    }

                    FlowRow(
                        horizontalArrangement = Arrangement.spacedBy(8.dp),
                        verticalArrangement = Arrangement.spacedBy(6.dp)
                    ) {
                        AiPreferredLanguage.entries.forEach { lang ->
                            val isSelected = selectedLanguage == lang
                            FilterChip(
                                selected = isSelected,
                                onClick = { onSelectLanguage(lang) },
                                label = {
                                    Text(
                                        text = if (lang == AiPreferredLanguage.SIMPLE_ENGLISH) lang.displayLabel else "${lang.displayLabel} • ${lang.nativeScriptLabel}",
                                        style = MaterialTheme.typography.labelMedium,
                                        fontWeight = if (isSelected) FontWeight.Bold else FontWeight.Normal
                                    )
                                },
                                colors = FilterChipDefaults.filterChipColors(
                                    selectedContainerColor = MaterialTheme.colorScheme.primary,
                                    selectedLabelColor = MaterialTheme.colorScheme.onPrimary
                                ),
                                modifier = Modifier.testTag("ai_lang_chip_${lang.code}")
                            )
                        }
                    }
                }
            }
        }

        if (horoscopeUiState !is HoroscopeUiState.Success) {
            item(key = "ai_language_awaiting_chart") {
                Card(
                    modifier = Modifier
                        .fillMaxWidth()
                        .widthIn(max = 680.dp),
                    shape = RoundedCornerShape(18.dp),
                    colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surfaceVariant)
                ) {
                    Text(
                        text = "Calculate your birth chart on the Kundali tab first so AI can explain and translate your exact chart details.",
                        style = MaterialTheme.typography.bodyMedium,
                        color = MaterialTheme.colorScheme.onSurfaceVariant,
                        modifier = Modifier.padding(18.dp)
                    )
                }
            }
            return@LazyColumn
        }

        val parsed = horoscopeUiState.data

        // 3. Step 2: Ask or Paste Any Term / Prediction You Didn't Understand
        item(key = "ai_language_qa_card") {
            Card(
                modifier = Modifier
                    .fillMaxWidth()
                    .widthIn(max = 680.dp),
                shape = RoundedCornerShape(20.dp),
                colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surfaceVariant)
            ) {
                Column(
                    modifier = Modifier.padding(16.dp),
                    verticalArrangement = Arrangement.spacedBy(12.dp)
                ) {
                    Row(verticalAlignment = Alignment.CenterVertically) {
                        Icon(
                            imageVector = Icons.Default.TipsAndUpdates,
                            contentDescription = null,
                            tint = MaterialTheme.colorScheme.secondary
                        )
                        Spacer(modifier = Modifier.width(8.dp))
                        Column {
                            Text(
                                text = "Step 2: Explain Anything in ${selectedLanguage.displayLabel}",
                                style = MaterialTheme.typography.titleMedium,
                                fontWeight = FontWeight.Bold
                            )
                            Text(
                                text = "Tap a quick topic or type any astrology word, shloka, or question you didn't understand.",
                                style = MaterialTheme.typography.bodySmall,
                                color = MaterialTheme.colorScheme.onSurfaceVariant
                            )
                        }
                    }

                    FlowRow(
                        horizontalArrangement = Arrangement.spacedBy(8.dp),
                        verticalArrangement = Arrangement.spacedBy(6.dp)
                    ) {
                        SIMPLE_LANGUAGE_PROMPTS.forEach { item ->
                            AssistChip(
                                onClick = {
                                    customQuestion = item.label
                                    onAskCustomQuestion(item.prompt)
                                },
                                label = {
                                    Text(
                                        text = "[${item.badge}] ${item.label}",
                                        style = MaterialTheme.typography.bodySmall
                                    )
                                }
                            )
                        }
                    }

                    Row(
                        modifier = Modifier.fillMaxWidth(),
                        horizontalArrangement = Arrangement.spacedBy(8.dp),
                        verticalAlignment = Alignment.CenterVertically
                    ) {
                        OutlinedTextField(
                            value = customQuestion,
                            onValueChange = { customQuestion = it },
                            label = { Text("Paste any term or ask in ${selectedLanguage.displayLabel}…") },
                            modifier = Modifier
                                .weight(1f)
                                .testTag("ai_question_input")
                        )
                        Button(
                            onClick = {
                                if (customQuestion.isNotBlank()) {
                                    onAskCustomQuestion(customQuestion)
                                }
                            },
                            enabled = customQuestion.isNotBlank() && streamConsultationState !is AiReadingUiState.Loading,
                            modifier = Modifier
                                .height(54.dp)
                                .testTag("send_ai_question_button"),
                            shape = RoundedCornerShape(14.dp)
                        ) {
                            Icon(
                                imageVector = Icons.AutoMirrored.Filled.Send,
                                contentDescription = "Explain Simply"
                            )
                        }
                    }

                    when (streamConsultationState) {
                        is AiReadingUiState.Idle -> {}
                        is AiReadingUiState.Loading -> {
                            Row(
                                verticalAlignment = Alignment.CenterVertically,
                                horizontalArrangement = Arrangement.spacedBy(10.dp),
                                modifier = Modifier.padding(top = 4.dp)
                            ) {
                                CircularProgressIndicator(modifier = Modifier.size(20.dp), strokeWidth = 2.dp)
                                Text(
                                    text = "Translating into simple ${selectedLanguage.displayLabel}…",
                                    style = MaterialTheme.typography.bodySmall
                                )
                            }
                        }
                        is AiReadingUiState.Streaming -> {
                            Surface(
                                color = MaterialTheme.colorScheme.surface,
                                shape = RoundedCornerShape(14.dp),
                                modifier = Modifier.fillMaxWidth()
                            ) {
                                Column(modifier = Modifier.padding(14.dp)) {
                                    Text(
                                        text = "Explaining in ${selectedLanguage.displayLabel}…",
                                        style = MaterialTheme.typography.labelSmall,
                                        color = MaterialTheme.colorScheme.secondary
                                    )
                                    Spacer(modifier = Modifier.height(6.dp))
                                    Text(
                                        text = streamConsultationState.partialText,
                                        style = MaterialTheme.typography.bodyMedium,
                                        color = MaterialTheme.colorScheme.onSurface
                                    )
                                }
                            }
                        }
                        is AiReadingUiState.Success -> {
                            Surface(
                                color = MaterialTheme.colorScheme.surface,
                                shape = RoundedCornerShape(14.dp),
                                modifier = Modifier.fillMaxWidth()
                            ) {
                                Text(
                                    text = streamConsultationState.data,
                                    style = MaterialTheme.typography.bodyMedium,
                                    color = MaterialTheme.colorScheme.onSurface,
                                    modifier = Modifier.padding(14.dp)
                                )
                            }
                        }
                        is AiReadingUiState.Error -> {
                            Text(
                                text = streamConsultationState.message,
                                style = MaterialTheme.typography.bodySmall,
                                color = MaterialTheme.colorScheme.error
                            )
                        }
                    }
                }
            }
        }

        // 4. Step 3: Optional Secondary Full Prediction Translated by AI into Chosen Language
        item(key = "ai_secondary_prediction_card") {
            Card(
                modifier = Modifier
                    .fillMaxWidth()
                    .widthIn(max = 680.dp)
                    .border(
                        1.dp,
                        MaterialTheme.colorScheme.primary.copy(alpha = 0.45f),
                        RoundedCornerShape(20.dp)
                    ),
                shape = RoundedCornerShape(20.dp),
                colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surfaceVariant)
            ) {
                Column(
                    modifier = Modifier.padding(16.dp),
                    verticalArrangement = Arrangement.spacedBy(12.dp)
                ) {
                    Row(
                        verticalAlignment = Alignment.CenterVertically,
                        horizontalArrangement = Arrangement.spacedBy(10.dp)
                    ) {
                        Icon(
                            imageVector = Icons.Default.AutoAwesome,
                            contentDescription = null,
                            tint = MaterialTheme.colorScheme.primary
                        )
                        Column {
                            Text(
                                text = "Step 3: Secondary AI Full Prediction (${selectedLanguage.displayLabel})",
                                style = MaterialTheme.typography.titleMedium,
                                fontWeight = FontWeight.Bold
                            )
                            Text(
                                text = "Optional: Rewrite your entire 11-part chart prediction in simple ${selectedLanguage.displayLabel} for ${parsed.request.place} (${parsed.lagnaRasi.englishName} Lagna).",
                                style = MaterialTheme.typography.bodySmall,
                                color = MaterialTheme.colorScheme.onSurfaceVariant
                            )
                        }
                    }

                    Row(
                        modifier = Modifier.fillMaxWidth(),
                        horizontalArrangement = Arrangement.spacedBy(10.dp)
                    ) {
                        Button(
                            onClick = {
                                showSecondaryReading = true
                                onGenerateStructuredReading()
                            },
                            enabled = structuredReadingState !is AiReadingUiState.Loading,
                            modifier = Modifier
                                .weight(1f)
                                .heightIn(min = 48.dp)
                                .testTag("generate_ai_reading_button"),
                            colors = ButtonDefaults.buttonColors(
                                containerColor = MaterialTheme.colorScheme.primary,
                                contentColor = MaterialTheme.colorScheme.onPrimary
                            )
                        ) {
                            Icon(Icons.Default.Translate, contentDescription = null, modifier = Modifier.size(18.dp))
                            Spacer(modifier = Modifier.width(8.dp))
                            Text("Translate Full Reading (${selectedLanguage.displayLabel})")
                        }

                        OutlinedButton(
                            onClick = onSaveChartWithAiToCloud,
                            modifier = Modifier
                                .heightIn(min = 48.dp)
                                .testTag("save_ai_to_cloud_button")
                        ) {
                            Icon(Icons.Default.CloudUpload, contentDescription = null, modifier = Modifier.size(18.dp))
                            Spacer(modifier = Modifier.width(6.dp))
                            Text("Sync")
                        }
                    }

                    when (structuredReadingState) {
                        is AiReadingUiState.Idle -> {}
                        is AiReadingUiState.Loading -> {
                            Row(
                                verticalAlignment = Alignment.CenterVertically,
                                horizontalArrangement = Arrangement.spacedBy(12.dp),
                                modifier = Modifier.padding(top = 6.dp)
                            ) {
                                CircularProgressIndicator(modifier = Modifier.size(24.dp))
                                Text(
                                    text = "Translating all 11 life chapters into simple ${selectedLanguage.displayLabel}…",
                                    style = MaterialTheme.typography.bodySmall
                                )
                            }
                        }
                        is AiReadingUiState.Streaming -> {}
                        is AiReadingUiState.Error -> {
                            Text(
                                text = structuredReadingState.message,
                                style = MaterialTheme.typography.bodySmall,
                                color = MaterialTheme.colorScheme.error
                            )
                        }
                        is AiReadingUiState.Success -> {
                            if (showSecondaryReading) {
                                SimpleAiReadingChaptersList(reading = structuredReadingState.data)
                            } else {
                                OutlinedButton(
                                    onClick = { showSecondaryReading = true },
                                    modifier = Modifier.fillMaxWidth()
                                ) {
                                    Text("View Generated Simple-Language Chapters")
                                }
                            }
                        }
                    }
                }
            }
        }
    }
}

@Composable
private fun SimpleAiReadingChaptersList(reading: AiJyotishReading) {
    val sections = remember(reading) {
        listOf(
            "1. Personality & Rising Sign" to reading.personalityAndLagna,
            "2. Mind, Emotions & Birth Star" to reading.moonAndNakshatra,
            "3. Soul Purpose" to reading.soulPurposeAndKarakamsa,
            "4. Career & Work Path" to reading.careerAndDharma,
            "5. Wealth & Savings" to reading.wealthAndInduLagna,
            "6. Love & Marriage" to reading.marriageAndUpapada,
            "7. Special Strengths (Yogas) & Cautions" to reading.yogasAndDoshaAnalysis,
            "8. Health & Energy Balance" to reading.healthAndAyurvedaNadi,
            "9. Current Timing Forecast" to reading.dashaForecast,
            "10. Practical Remedies & Tips" to reading.auspiciousRemedies.mapIndexed { i, r -> "${i + 1}. $r" }.joinToString("\n")
        ).filter { it.second.isNotBlank() }
    }

    Column(verticalArrangement = Arrangement.spacedBy(8.dp)) {
        HorizontalDivider(color = MaterialTheme.colorScheme.outline.copy(alpha = 0.3f))
        Text(
            text = reading.headline,
            style = MaterialTheme.typography.titleSmall,
            fontWeight = FontWeight.Bold,
            color = MaterialTheme.colorScheme.primary
        )
        sections.forEach { (title, body) ->
            var expanded by rememberSaveable(title) { mutableStateOf(title.startsWith("1.")) }
            Surface(
                color = MaterialTheme.colorScheme.surface,
                shape = RoundedCornerShape(12.dp),
                modifier = Modifier
                    .fillMaxWidth()
                    .clickable { expanded = !expanded }
            ) {
                Column(
                    modifier = Modifier.padding(12.dp),
                    verticalArrangement = Arrangement.spacedBy(6.dp)
                ) {
                    Row(
                        modifier = Modifier.fillMaxWidth(),
                        horizontalArrangement = Arrangement.SpaceBetween,
                        verticalAlignment = Alignment.CenterVertically
                    ) {
                        Text(
                            text = title,
                            style = MaterialTheme.typography.labelLarge,
                            fontWeight = FontWeight.Bold,
                            modifier = Modifier.weight(1f)
                        )
                        Icon(
                            imageVector = if (expanded) Icons.Default.ExpandLess else Icons.Default.ExpandMore,
                            contentDescription = "Toggle Chapter"
                        )
                    }
                    AnimatedVisibility(visible = expanded) {
                        Text(
                            text = body,
                            style = MaterialTheme.typography.bodySmall,
                            color = MaterialTheme.colorScheme.onSurface
                        )
                    }
                }
            }
        }
    }
}
