package com.example.ui.screens

import androidx.compose.foundation.border
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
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
import androidx.compose.foundation.lazy.LazyRow
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.ArrowForward
import androidx.compose.material.icons.filled.AutoAwesome
import androidx.compose.material.icons.filled.Dashboard
import androidx.compose.material.icons.filled.Public
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.CircularProgressIndicator
import androidx.compose.material3.FilterChip
import androidx.compose.material3.FilterChipDefaults
import androidx.compose.material3.Icon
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
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import com.example.R
import com.example.data.model.ParsedHoroscope
import com.example.data.model.VedicShastraEngine
import com.example.ui.components.AvakahadaAndGhatakaCard
import com.example.ui.components.BhriguNandiNadiCard
import com.example.ui.components.BirthTimeRectificationCard
import com.example.ui.components.ConditionalAndKalachakraDashaCard
import com.example.ui.components.CosmicObservatoryHeroCard
import com.example.ui.components.GlobalWesternHellenisticTajikaCard
import com.example.ui.components.HarmonicMidpointsAndFixedStarsCard
import com.example.ui.components.HorizontalDashaTimelineCard
import com.example.ui.components.JaiminiCharaDashaAndArgalaCard
import com.example.ui.components.JaiminiKarakasAndSpecialLagnasCard
import com.example.ui.components.KpCuspalAndSignificatorCard
import com.example.ui.components.KpHoraryPrashnaCard
import com.example.ui.components.KundaliSectionCategory
import com.example.ui.components.LiveGocharaAndSadeSatiCard
import com.example.ui.components.MultiAyanamsaComparatorCard
import com.example.ui.components.PanchapakshiAndKotaChakraCard
import com.example.ui.components.PersonalizedMuhurtaFinderCard
import com.example.ui.components.PillarSectionGroupBanner
import com.example.ui.components.PurusharthaBalanceCard
import com.example.ui.components.SarvatobhadraAndKakshyaCard
import com.example.ui.components.ShadbalaAndAshtakavargaCard
import com.example.ui.components.SpecialistModuleCollapsibleWrapper
import com.example.ui.components.SudarshanaAndSphutaDrishtiCard
import com.example.ui.components.TemporalPredictiveHorizonsCard
import com.example.ui.components.VarshaphalAndDailyMuhurtaCard
import com.example.ui.components.VedicPredictionsSectionCard
import com.example.ui.viewmodel.HoroscopeUiState

@Composable
fun TimeMachineScreen(
    uiState: HoroscopeUiState,
    onAskGoogleAi: ((String) -> Unit)? = null,
    modifier: Modifier = Modifier
) {
    var filterPillar by rememberSaveable { mutableStateOf("ALL") } // ALL, PILLAR_II, PILLAR_IV
    var isCompactMode by rememberSaveable { mutableStateOf(true) }

    when (uiState) {
        is HoroscopeUiState.AwaitingBirthInput -> ObservatoryErrorState("Calculate your birth chart first to unlock the 4-Part Time Machine.", modifier)
        is HoroscopeUiState.Loading -> ObservatoryLoadingState("Calibrating 4-Part Time Machine & Multi-Dasha Timelines…", modifier)
        is HoroscopeUiState.Error -> ObservatoryErrorState(uiState.message, modifier)
        is HoroscopeUiState.Success -> {
            val parsed = uiState.data
            val triggerModuleAi: ((String, String) -> Unit)? = onAskGoogleAi?.let { callback ->
                { _, prompt -> callback(prompt) }
            }
            val currentDasha = parsed.dashas.firstOrNull { it.isCurrent }?.lord ?: "Guru"

            LazyColumn(
                modifier = modifier
                    .fillMaxSize()
                    .testTag("time_machine_screen_list"),
                contentPadding = PaddingValues(16.dp),
                verticalArrangement = Arrangement.spacedBy(14.dp),
                horizontalAlignment = Alignment.CenterHorizontally
            ) {
                item(key = "time_machine_hero") {
                    CosmicObservatoryHeroCard(
                        drawableRes = R.drawable.img_celestial_hero,
                        badgeText = "TAB 2 • KALA CHAKRA TIME MACHINE",
                        title = "Past • Present • Future Horizons",
                        subtitle = "Tap any heading (#07–#18) to expand Vimshottari, Kalachakra, Gochara, Varshaphal & Siddha Bird predictions",
                        accentColor = Color(0xFF38BDF8),
                        metricPills = listOf(
                            "Mahadasha" to currentDasha,
                            "Janma Star" to parsed.panchanga.nakshatra,
                            "Horizon Engines" to "8 Active",
                            "View Mode" to if (isCompactMode) "Headings First" else "All Expanded"
                        ),
                        actionLabel = if (isCompactMode) "Expand All" else "Headings Only",
                        onActionClick = { isCompactMode = !isCompactMode },
                        modifier = Modifier
                            .fillMaxWidth()
                            .widthIn(max = 680.dp)
                    )
                }

                item(key = "time_machine_filters") {
                    val chips = listOf(
                        "ALL" to "All 8 Predictive Engines",
                        "PILLAR_II" to "Pillar II: Time Machine & Gochara (#07–#10)",
                        "PILLAR_IV" to "Pillar IV: Dashas, Muhurta & Siddha (#15–#18)"
                    )
                    LazyRow(
                        modifier = Modifier
                            .fillMaxWidth()
                            .widthIn(max = 680.dp),
                        horizontalArrangement = Arrangement.spacedBy(8.dp)
                    ) {
                        items(chips) { (code, label) ->
                            FilterChip(
                                selected = filterPillar == code,
                                onClick = { filterPillar = code },
                                label = { Text(label, style = MaterialTheme.typography.labelSmall) },
                                colors = FilterChipDefaults.filterChipColors(
                                    selectedContainerColor = MaterialTheme.colorScheme.primary,
                                    selectedLabelColor = MaterialTheme.colorScheme.onPrimary
                                ),
                                modifier = Modifier.testTag("time_filter_${code.lowercase()}")
                            )
                        }
                        item {
                            FilterChip(
                                selected = isCompactMode,
                                onClick = { isCompactMode = !isCompactMode },
                                label = { Text(if (isCompactMode) "Compact" else "Expanded", style = MaterialTheme.typography.labelSmall) }
                            )
                        }
                    }
                }

                if (filterPillar == "ALL" || filterPillar == "PILLAR_II") {
                    item(key = "tm_banner_p2") {
                        PillarSectionGroupBanner(
                            category = KundaliSectionCategory.PREDICTIVE_HORIZONS,
                            isFilteredToThisCategory = filterPillar == "PILLAR_II",
                            onSelectOrResetCategory = {
                                filterPillar = if (filterPillar == "PILLAR_II") "ALL" else "PILLAR_II"
                            },
                            modifier = Modifier.fillMaxWidth().widthIn(max = 680.dp)
                        )
                    }
                    item(key = "tm_07") {
                        SpecialistModuleCollapsibleWrapper("temporal_predictions", isCompactMode, triggerModuleAi, parsed, Modifier.fillMaxWidth().widthIn(max = 680.dp)) {
                            TemporalPredictiveHorizonsCard(parsed = parsed, onAskGoogleAi = triggerModuleAi, modifier = Modifier.fillMaxWidth())
                        }
                    }
                    item(key = "tm_08") {
                        SpecialistModuleCollapsibleWrapper("life_predictions", isCompactMode, triggerModuleAi, parsed, Modifier.fillMaxWidth().widthIn(max = 680.dp)) {
                            VedicPredictionsSectionCard(parsed = parsed, modifier = Modifier.fillMaxWidth())
                        }
                    }
                    item(key = "tm_09") {
                        SpecialistModuleCollapsibleWrapper("varshaphal_hora", isCompactMode, triggerModuleAi, parsed, Modifier.fillMaxWidth().widthIn(max = 680.dp)) {
                            VarshaphalAndDailyMuhurtaCard(parsed = parsed, modifier = Modifier.fillMaxWidth())
                        }
                    }
                    item(key = "tm_10") {
                        SpecialistModuleCollapsibleWrapper("live_gochara", isCompactMode, triggerModuleAi, parsed, Modifier.fillMaxWidth().widthIn(max = 680.dp)) {
                            LiveGocharaAndSadeSatiCard(parsed = parsed, modifier = Modifier.fillMaxWidth())
                        }
                    }
                }

                if (filterPillar == "ALL" || filterPillar == "PILLAR_IV") {
                    item(key = "tm_banner_p4") {
                        PillarSectionGroupBanner(
                            category = KundaliSectionCategory.DASHA_TIMING,
                            isFilteredToThisCategory = filterPillar == "PILLAR_IV",
                            onSelectOrResetCategory = {
                                filterPillar = if (filterPillar == "PILLAR_IV") "ALL" else "PILLAR_IV"
                            },
                            modifier = Modifier.fillMaxWidth().widthIn(max = 680.dp)
                        )
                    }
                    if (parsed.dashas.isNotEmpty()) {
                        item(key = "tm_15") {
                            SpecialistModuleCollapsibleWrapper("vimshottari_yogini", isCompactMode, triggerModuleAi, parsed, Modifier.fillMaxWidth().widthIn(max = 680.dp)) {
                                HorizontalDashaTimelineCard(dashas = parsed.dashas, parsed = parsed, modifier = Modifier.fillMaxWidth())
                            }
                        }
                    }
                    item(key = "tm_16") {
                        SpecialistModuleCollapsibleWrapper("kalachakra_ashtottari", isCompactMode, triggerModuleAi, parsed, Modifier.fillMaxWidth().widthIn(max = 680.dp)) {
                            ConditionalAndKalachakraDashaCard(parsed = parsed, modifier = Modifier.fillMaxWidth())
                        }
                    }
                    item(key = "tm_17") {
                        SpecialistModuleCollapsibleWrapper("muhurta_finder", isCompactMode, triggerModuleAi, parsed, Modifier.fillMaxWidth().widthIn(max = 680.dp)) {
                            PersonalizedMuhurtaFinderCard(parsed = parsed, modifier = Modifier.fillMaxWidth())
                        }
                    }
                    item(key = "tm_18") {
                        SpecialistModuleCollapsibleWrapper("panchapakshi_kota", isCompactMode, triggerModuleAi, parsed, Modifier.fillMaxWidth().widthIn(max = 680.dp)) {
                            PanchapakshiAndKotaChakraCard(parsed = parsed, modifier = Modifier.fillMaxWidth())
                        }
                    }
                }
            }
        }
    }
}

@Composable
fun PrecisionChakraLabScreen(
    uiState: HoroscopeUiState,
    onApplyRectifiedTime: (String) -> Unit,
    onAskGoogleAi: ((String) -> Unit)? = null,
    onOpenVargaAtlas: () -> Unit,
    onOpenGrahasTable: () -> Unit,
    modifier: Modifier = Modifier
) {
    var filterPillar by rememberSaveable { mutableStateOf("ALL") } // ALL, PILLAR_III, PILLAR_V, PILLAR_VI
    var isCompactMode by rememberSaveable { mutableStateOf(true) }

    when (uiState) {
        is HoroscopeUiState.AwaitingBirthInput -> ObservatoryErrorState("Calculate your birth chart first to unlock Precision & Chakra Lab matrices.", modifier)
        is HoroscopeUiState.Loading -> ObservatoryLoadingState("Computing Shadbala, 337-Bindu SAV, KP Cusps & Jaimini Matrices…", modifier)
        is HoroscopeUiState.Error -> ObservatoryErrorState(uiState.message, modifier)
        is HoroscopeUiState.Success -> {
            val parsed = uiState.data
            val shastra = remember(parsed) { VedicShastraEngine.analyzeHoroscope(parsed) }
            val topSavHouse = shastra.ashtakavarga.houseBindus.maxByOrNull { it.bindus }
            val akName = shastra.jaiminiPoints.charaKarakas.firstOrNull()?.grahaName ?: "Sun"
            val triggerModuleAi: ((String, String) -> Unit)? = onAskGoogleAi?.let { callback ->
                { _, prompt -> callback(prompt) }
            }

            LazyColumn(
                modifier = modifier
                    .fillMaxSize()
                    .testTag("precision_lab_screen_list"),
                contentPadding = PaddingValues(16.dp),
                verticalArrangement = Arrangement.spacedBy(14.dp),
                horizontalAlignment = Alignment.CenterHorizontally
            ) {
                item(key = "pl_hero") {
                    CosmicObservatoryHeroCard(
                        drawableRes = R.drawable.img_shastra_mandala,
                        badgeText = "TAB 3 • PRECISION & CHAKRA LAB",
                        title = "Shadbala, 337-Bindu SAV & Chakra Matrices",
                        subtitle = "Tap any heading (#11–#27) to explore 9×9 Sarvatobhadra, KP Cusps, Jaimini, BNN Nadi, BTR & 90° Dial",
                        accentColor = Color(0xFFA855F7),
                        metricPills = listOf(
                            "SAV Peak" to "H${topSavHouse?.houseNumber ?: 1} (${topSavHouse?.bindus ?: 30}b)",
                            "Atmakaraka" to akName,
                            "Arudha Lagna" to shastra.jaiminiPoints.arudhaLagna.sanskritName,
                            "Lab Engines" to "13 Active"
                        ),
                        actionLabel = if (isCompactMode) "Expand All" else "Headings Only",
                        onActionClick = { isCompactMode = !isCompactMode },
                        modifier = Modifier
                            .fillMaxWidth()
                            .widthIn(max = 680.dp)
                    )
                }

                // Quick Links to Full 23-Chart Varga Atlas & Navagraha Telemetry Table
                item(key = "pl_quick_atlas") {
                    Row(
                        modifier = Modifier
                            .fillMaxWidth()
                            .widthIn(max = 680.dp),
                        horizontalArrangement = Arrangement.spacedBy(8.dp)
                    ) {
                        OutlinedButton(
                            onClick = onOpenVargaAtlas,
                            modifier = Modifier
                                .weight(1f)
                                .testTag("open_varga_atlas_from_lab"),
                            shape = RoundedCornerShape(14.dp)
                        ) {
                            Icon(Icons.Default.Dashboard, contentDescription = null, modifier = Modifier.size(16.dp))
                            Spacer(modifier = Modifier.width(6.dp))
                            Text("All ${parsed.divisionalCharts.size} Varga Atlas", maxLines = 1)
                        }
                        OutlinedButton(
                            onClick = onOpenGrahasTable,
                            modifier = Modifier
                                .weight(1f)
                                .testTag("open_grahas_from_lab"),
                            shape = RoundedCornerShape(14.dp)
                        ) {
                            Icon(Icons.Default.Public, contentDescription = null, modifier = Modifier.size(16.dp))
                            Spacer(modifier = Modifier.width(6.dp))
                            Text("Graha Telemetry", maxLines = 1)
                        }
                    }
                }

                item(key = "pl_filters") {
                    val chips = listOf(
                        "ALL" to "All 13 Precision Lab Engines",
                        "PILLAR_III" to "Pillar III: Shadbala & Chakras (#11–#14)",
                        "PILLAR_V" to "Pillar V: KP, Jaimini, BNN & BTR (#19–#24)",
                        "PILLAR_VI" to "Pillar VI: Ayanamsa, Lots & 90° (#25–#27)"
                    )
                    LazyRow(
                        modifier = Modifier
                            .fillMaxWidth()
                            .widthIn(max = 680.dp),
                        horizontalArrangement = Arrangement.spacedBy(8.dp)
                    ) {
                        items(chips) { (code, label) ->
                            FilterChip(
                                selected = filterPillar == code,
                                onClick = { filterPillar = code },
                                label = { Text(label, style = MaterialTheme.typography.labelSmall) },
                                colors = FilterChipDefaults.filterChipColors(
                                    selectedContainerColor = MaterialTheme.colorScheme.primary,
                                    selectedLabelColor = MaterialTheme.colorScheme.onPrimary
                                ),
                                modifier = Modifier.testTag("lab_filter_${code.lowercase()}")
                            )
                        }
                        item {
                            FilterChip(
                                selected = isCompactMode,
                                onClick = { isCompactMode = !isCompactMode },
                                label = { Text(if (isCompactMode) "Compact" else "Expanded", style = MaterialTheme.typography.labelSmall) }
                            )
                        }
                    }
                }

                if (filterPillar == "ALL" || filterPillar == "PILLAR_III") {
                    item(key = "pl_banner_p3") {
                        PillarSectionGroupBanner(
                            category = KundaliSectionCategory.CORE_NATAL,
                            isFilteredToThisCategory = filterPillar == "PILLAR_III",
                            onSelectOrResetCategory = {
                                filterPillar = if (filterPillar == "PILLAR_III") "ALL" else "PILLAR_III"
                            },
                            modifier = Modifier.fillMaxWidth().widthIn(max = 680.dp)
                        )
                    }
                    item(key = "pl_11") {
                        SpecialistModuleCollapsibleWrapper("shadbala_sav", isCompactMode, triggerModuleAi, parsed, Modifier.fillMaxWidth().widthIn(max = 680.dp)) {
                            ShadbalaAndAshtakavargaCard(parsed = parsed, modifier = Modifier.fillMaxWidth())
                        }
                    }
                    item(key = "pl_11b_purushartha") {
                        PurusharthaBalanceCard(
                            parsed = parsed,
                            onAskGoogleAi = onAskGoogleAi,
                            modifier = Modifier
                                .fillMaxWidth()
                                .widthIn(max = 680.dp)
                        )
                    }
                    item(key = "pl_12") {
                        SpecialistModuleCollapsibleWrapper("avakahada_ghataka", isCompactMode, triggerModuleAi, parsed, Modifier.fillMaxWidth().widthIn(max = 680.dp)) {
                            AvakahadaAndGhatakaCard(parsed = parsed, modifier = Modifier.fillMaxWidth())
                        }
                    }
                    item(key = "pl_13") {
                        SpecialistModuleCollapsibleWrapper("sudarshana_drishti", isCompactMode, triggerModuleAi, parsed, Modifier.fillMaxWidth().widthIn(max = 680.dp)) {
                            SudarshanaAndSphutaDrishtiCard(parsed = parsed, modifier = Modifier.fillMaxWidth())
                        }
                    }
                    item(key = "pl_14") {
                        SpecialistModuleCollapsibleWrapper("sbc_kakshya", isCompactMode, triggerModuleAi, parsed, Modifier.fillMaxWidth().widthIn(max = 680.dp)) {
                            SarvatobhadraAndKakshyaCard(parsed = parsed, modifier = Modifier.fillMaxWidth())
                        }
                    }
                }

                if (filterPillar == "ALL" || filterPillar == "PILLAR_V") {
                    item(key = "pl_banner_p5") {
                        PillarSectionGroupBanner(
                            category = KundaliSectionCategory.KP_JAIMINI,
                            isFilteredToThisCategory = filterPillar == "PILLAR_V",
                            onSelectOrResetCategory = {
                                filterPillar = if (filterPillar == "PILLAR_V") "ALL" else "PILLAR_V"
                            },
                            modifier = Modifier.fillMaxWidth().widthIn(max = 680.dp)
                        )
                    }
                    item(key = "pl_19") {
                        SpecialistModuleCollapsibleWrapper("kp_cusps", isCompactMode, triggerModuleAi, parsed, Modifier.fillMaxWidth().widthIn(max = 680.dp)) {
                            KpCuspalAndSignificatorCard(parsed = parsed, modifier = Modifier.fillMaxWidth())
                        }
                    }
                    item(key = "pl_20") {
                        SpecialistModuleCollapsibleWrapper("kp_prashna", isCompactMode, triggerModuleAi, parsed, Modifier.fillMaxWidth().widthIn(max = 680.dp)) {
                            KpHoraryPrashnaCard(parsed = parsed, modifier = Modifier.fillMaxWidth())
                        }
                    }
                    item(key = "pl_21") {
                        SpecialistModuleCollapsibleWrapper("jaimini_karakas", isCompactMode, triggerModuleAi, parsed, Modifier.fillMaxWidth().widthIn(max = 680.dp)) {
                            JaiminiKarakasAndSpecialLagnasCard(parsed = parsed, modifier = Modifier.fillMaxWidth())
                        }
                    }
                    item(key = "pl_22") {
                        SpecialistModuleCollapsibleWrapper("jaimini_chara", isCompactMode, triggerModuleAi, parsed, Modifier.fillMaxWidth().widthIn(max = 680.dp)) {
                            JaiminiCharaDashaAndArgalaCard(parsed = parsed, modifier = Modifier.fillMaxWidth())
                        }
                    }
                    item(key = "pl_23") {
                        SpecialistModuleCollapsibleWrapper("bhrigu_nandi_nadi", isCompactMode, triggerModuleAi, parsed, Modifier.fillMaxWidth().widthIn(max = 680.dp)) {
                            BhriguNandiNadiCard(parsed = parsed, modifier = Modifier.fillMaxWidth())
                        }
                    }
                    item(key = "pl_24") {
                        SpecialistModuleCollapsibleWrapper("btr_workbench", isCompactMode, triggerModuleAi, parsed, Modifier.fillMaxWidth().widthIn(max = 680.dp)) {
                            BirthTimeRectificationCard(
                                parsed = parsed,
                                onApplyRectifiedTime = onApplyRectifiedTime,
                                modifier = Modifier.fillMaxWidth()
                            )
                        }
                    }
                }

                if (filterPillar == "ALL" || filterPillar == "PILLAR_VI") {
                    item(key = "pl_banner_p6") {
                        PillarSectionGroupBanner(
                            category = KundaliSectionCategory.GLOBAL_WESTERN,
                            isFilteredToThisCategory = filterPillar == "PILLAR_VI",
                            onSelectOrResetCategory = {
                                filterPillar = if (filterPillar == "PILLAR_VI") "ALL" else "PILLAR_VI"
                            },
                            modifier = Modifier.fillMaxWidth().widthIn(max = 680.dp)
                        )
                    }
                    item(key = "pl_25") {
                        SpecialistModuleCollapsibleWrapper("multi_ayanamsa", isCompactMode, triggerModuleAi, parsed, Modifier.fillMaxWidth().widthIn(max = 680.dp)) {
                            MultiAyanamsaComparatorCard(parsed = parsed, modifier = Modifier.fillMaxWidth())
                        }
                    }
                    item(key = "pl_26") {
                        SpecialistModuleCollapsibleWrapper("western_hellenistic", isCompactMode, triggerModuleAi, parsed, Modifier.fillMaxWidth().widthIn(max = 680.dp)) {
                            GlobalWesternHellenisticTajikaCard(parsed = parsed, modifier = Modifier.fillMaxWidth())
                        }
                    }
                    item(key = "pl_27") {
                        SpecialistModuleCollapsibleWrapper("cosmobiology_stars", isCompactMode, triggerModuleAi, parsed, Modifier.fillMaxWidth().widthIn(max = 680.dp)) {
                            HarmonicMidpointsAndFixedStarsCard(parsed = parsed, modifier = Modifier.fillMaxWidth())
                        }
                    }
                }
            }
        }
    }
}

@Composable
private fun ObservatoryLoadingState(message: String, modifier: Modifier = Modifier) {
    Box(modifier = modifier.fillMaxSize(), contentAlignment = Alignment.Center) {
        Column(
            horizontalAlignment = Alignment.CenterHorizontally,
            verticalArrangement = Arrangement.spacedBy(12.dp),
            modifier = Modifier.padding(24.dp)
        ) {
            CircularProgressIndicator(color = MaterialTheme.colorScheme.primary)
            Text(
                text = message,
                style = MaterialTheme.typography.titleSmall,
                color = MaterialTheme.colorScheme.primary,
                fontWeight = FontWeight.SemiBold
            )
        }
    }
}

@Composable
private fun ObservatoryErrorState(message: String, modifier: Modifier = Modifier) {
    Box(modifier = modifier.fillMaxSize().padding(24.dp), contentAlignment = Alignment.Center) {
        Text(
            text = "Observatory Calculation Error: $message",
            style = MaterialTheme.typography.bodyLarge,
            color = MaterialTheme.colorScheme.error
        )
    }
}
