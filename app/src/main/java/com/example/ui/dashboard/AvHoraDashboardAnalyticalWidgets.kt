package com.example.ui.dashboard

import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.AccountBalance
import androidx.compose.material.icons.filled.AutoAwesome
import androidx.compose.material.icons.filled.Balance
import androidx.compose.material.icons.filled.BarChart
import androidx.compose.material.icons.filled.CheckCircle
import androidx.compose.material.icons.filled.GridOn
import androidx.compose.material.icons.filled.Schedule
import androidx.compose.material.icons.filled.Timeline
import androidx.compose.material.icons.filled.VerifiedUser
import androidx.compose.material3.HorizontalDivider
import androidx.compose.material3.LinearProgressIndicator
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.unit.dp
import com.example.ui.designsystem.AvHoraEvidencePanel
import com.example.ui.designsystem.AvHoraMetricTile
import com.example.ui.designsystem.AvHoraResponsiveGrid
import com.example.ui.designsystem.AvHoraStatusBadge
import com.example.ui.designsystem.AvHoraTheme
import com.example.ui.designsystem.AvHoraTone
import java.util.Locale

// =============================================================================
// WIDGET 7: CURRENT MAHADASHA & ANTARDASHA
// =============================================================================

@Composable
fun CurrentMahaAntardashaWidget(
    snapshot: AvHoraDashboardSnapshot,
    onOpenTimeStudio: () -> Unit,
    modifier: Modifier = Modifier
) {
    val c = AvHoraTheme.colors
    val maha = snapshot.activeMahadasha
    val bhukti = snapshot.activeAntardasha

    DashboardResearchCard(
        overline = "07 · VIMSHOTTARI PRIMARY TIMING",
        title = "Current Mahadasha & Antardasha",
        whatItMeasures = "The 120-year lunar-mansion planetary period cycle (Mahadasha) and its active sub-period (Antardasha / Bhukti) calculated from natal Moon longitude.",
        provenance = if (maha != null) DataProvenanceTag.DERIVED_CALCULATION else DataProvenanceTag.UNAVAILABLE,
        detailActionLabel = "Open Time & Dashas Studio",
        onOpenDetail = onOpenTimeStudio,
        icon = Icons.Default.Schedule,
        testTag = "dashboard_widget_maha_antardasha",
        modifier = modifier
    ) {
        if (maha == null) {
            UnavailableInlineNotice("Vimshottari Mahadasha sequence is unavailable (requires valid birth date and Moon longitude).")
        } else {
            AvHoraResponsiveGrid(
                items = listOf(
                    Triple(
                        "Active Mahadasha",
                        "${maha.lord} Dasha",
                        "${maha.startDate} → ${maha.endDate}${if (maha.durationYears.isNotBlank()) " (${maha.durationYears})" else ""}"
                    ),
                    Triple(
                        "Active Antardasha (Bhukti)",
                        bhukti?.let { "${it.mahaLord} / ${it.bhuktiLord}" } ?: "Unavailable",
                        bhukti?.let { "${it.startDate} → ${it.endDate} (${it.durationMonths})" }
                            ?: "Could not derive Antardasha from Mahadasha dates."
                    )
                ),
                mobileColumns = 1,
                tabletColumns = 2,
                desktopColumns = 2
            ) { (lbl, value, sub) ->
                AvHoraMetricTile(
                    label = lbl,
                    value = value,
                    supportingText = sub,
                    tone = AvHoraTone.GOLD
                )
            }
            Text(
                text = "Note: Antardasha dates are derived proportionally from the active Mahadasha window in VedicShastraEngine.",
                style = AvHoraTheme.typography.caption,
                color = c.inkMuted
            )
        }
    }
}

// =============================================================================
// WIDGET 8: CURRENT SUBORDINATE DASHA PERIODS (WHERE AVAILABLE)
// =============================================================================

@Composable
fun SubordinateDashasWidget(
    snapshot: AvHoraDashboardSnapshot,
    onOpenTimeStudio: () -> Unit,
    modifier: Modifier = Modifier
) {
    val c = AvHoraTheme.colors
    val pd = snapshot.activePratyantardasha
    val sookshma = snapshot.activeSookshma
    val yogini = snapshot.activeYogini
    val chara = snapshot.jaiminiChara.charaDashas.firstOrNull { it.isCurrent }
    val kalachakra = snapshot.condKalachakra.kalachakraPeriods.firstOrNull { it.isCurrent }
    val ashtottari = if (snapshot.condKalachakra.isAshtottariApplicable) {
        snapshot.condKalachakra.ashtottariPeriods.firstOrNull { it.isCurrent }
    } else null

    DashboardResearchCard(
        overline = "08 · FINE-GRAINED & CONDITIONAL TIMING",
        title = "Current Subordinate Dasha Periods",
        whatItMeasures = "Fine-grained Vimshottari sub-levels (Pratyantardasha & Sookshma) alongside parallel classical Dasha systems where applicable.",
        provenance = if (pd != null) DataProvenanceTag.DERIVED_CALCULATION else DataProvenanceTag.UNAVAILABLE,
        detailActionLabel = "Inspect All Dasha Timelines",
        onOpenDetail = onOpenTimeStudio,
        icon = Icons.Default.Timeline,
        testTag = "dashboard_widget_subordinate_dashas",
        modifier = modifier
    ) {
        val entries = listOf(
            Triple(
                "Pratyantardasha (Level 3)",
                pd?.pratyantarLord ?: "Unavailable",
                pd?.let { "${it.startDate} → ${it.endDate} (${it.durationDays})" } ?: "Requires active Antardasha"
            ),
            Triple(
                "Sookshma Dasha (Level 4)",
                sookshma?.sookshmaLord ?: "Unavailable",
                sookshma?.let { "${it.startDate} → ${it.endDate} (${it.durationHoursOrDays})" } ?: "Requires active Pratyantardasha"
            ),
            Triple(
                "Yogini Dasha (36-Yr)",
                yogini?.let { "${it.yoginiName} (${it.planetaryLord})" } ?: "Unavailable",
                yogini?.let { "${it.startDate} → ${it.endDate}" } ?: "Not computed"
            ),
            Triple(
                "Jaimini Chara Dasha",
                chara?.rasi?.sanskritName ?: "Unavailable",
                chara?.let { "${it.startDate} → ${it.endDate} (H${it.houseFromLagna})" } ?: "Not active"
            ),
            Triple(
                "Kalachakra Dasha",
                kalachakra?.rasi?.sanskritName ?: "Unavailable",
                kalachakra?.let { "${it.startDate} → ${it.endDate} · ${it.gatiName}" } ?: "Not active"
            ),
            Triple(
                "Ashtottari / Prana (L5)",
                ashtottari?.lord ?: "Not Applicable / Prana Unavailable",
                if (ashtottari != null) {
                    "${ashtottari.startDate} → ${ashtottari.endDate} · Prana Dasha not implemented"
                } else {
                    "${snapshot.condKalachakra.ashtottariApplicabilityReason} · Prana (Level 5) unavailable"
                }
            )
        )

        AvHoraResponsiveGrid(
            items = entries,
            mobileColumns = 1,
            tabletColumns = 2,
            desktopColumns = 2
        ) { (label, value, sub) ->
            AvHoraMetricTile(
                label = label,
                value = value,
                supportingText = sub,
                tone = if (value.contains("Unavailable", true) || value.contains("Not Applicable", true)) {
                    AvHoraTone.NEUTRAL
                } else {
                    AvHoraTone.BRONZE
                }
            )
        }
        Text(
            text = "Prana Dasha (5th sub-level) is not calculated by the current engine and is marked unavailable.",
            style = AvHoraTheme.typography.caption,
            color = c.inkMuted
        )
    }
}

// =============================================================================
// WIDGET 9: PLANETARY STRENGTH OVERVIEW
// =============================================================================

@Composable
fun PlanetaryStrengthWidget(
    snapshot: AvHoraDashboardSnapshot,
    onOpenStrengthDetail: () -> Unit,
    modifier: Modifier = Modifier
) {
    val c = AvHoraTheme.colors
    val metricsMap = snapshot.shastra.planetMetrics
    val rankedPlanets = snapshot.parsed.grahas
        .filter { it.id != "lagna" && metricsMap.containsKey(it.id) }
        .sortedByDescending { metricsMap[it.id]?.shadbalaPercent ?: 0 }

    DashboardResearchCard(
        overline = "09 · GRAHA BALA & DIGNITY COMPOSITE",
        title = "Planetary Strength Overview",
        whatItMeasures = "Relative planetary dignity, Digbala, Vargottama, Pushkara Navamsa, Avastha, and combustion/retrograde adjustments from the existing engine.",
        provenance = DataProvenanceTag.APPROXIMATION,
        detailActionLabel = "Open Full Planetary Strength View",
        onOpenDetail = onOpenStrengthDetail,
        icon = Icons.Default.BarChart,
        sourceFooter = "Method transparency: Current engine computes a heuristic composite (68–165%), not classical 6-fold Parashari Shadbala (Sthana/Dig/Kala/Cheshta/Naisargika/Drik).",
        testTag = "dashboard_widget_planetary_strength",
        modifier = modifier
    ) {
        if (rankedPlanets.isEmpty()) {
            UnavailableInlineNotice("Planetary strength metrics are unavailable for this chart.")
        } else {
            Column(verticalArrangement = Arrangement.spacedBy(10.dp)) {
                rankedPlanets.forEach { graha ->
                    val m = metricsMap[graha.id] ?: return@forEach
                    val normalizedProgress = ((m.shadbalaPercent - 60f) / 110f).coerceIn(0.08f, 1f)
                    val barColor = when {
                        graha.isCombust -> c.warning
                        m.shadbalaPercent >= 120 -> c.positive
                        m.shadbalaPercent <= 88 -> c.caution
                        else -> c.gold
                    }

                    Column(verticalArrangement = Arrangement.spacedBy(4.dp)) {
                        Row(
                            modifier = Modifier.fillMaxWidth(),
                            horizontalArrangement = Arrangement.SpaceBetween,
                            verticalAlignment = Alignment.CenterVertically
                        ) {
                            Text(
                                text = "${graha.name} · H${graha.house} ${graha.rasi.shortCode}",
                                style = AvHoraTheme.typography.cardTitle,
                                color = c.inkPrimary
                            )
                            Text(
                                text = "${m.shadbalaPercent}% · ${String.format(Locale.US, "%.2f", m.shadbalaRupas)} Rupas",
                                style = AvHoraTheme.typography.numericTabular,
                                fontWeight = FontWeight.SemiBold,
                                color = barColor
                            )
                        }
                        LinearProgressIndicator(
                            progress = { normalizedProgress },
                            color = barColor,
                            trackColor = c.surfaceSubtle,
                            modifier = Modifier
                                .fillMaxWidth()
                                .height(6.dp)
                        )
                        val tags = buildList {
                            add(m.baladiAvastha)
                            if (m.isVargottama) add("Vargottama")
                            if (m.hasDigbala) add("Digbala")
                            if (m.isPushkaraNavamsa) add("Pushkara D-9")
                            if (graha.isCombust) add("Combust")
                            if (graha.isRetrograde) add("Retrograde")
                        }
                        Text(
                            text = tags.joinToString(" · "),
                            style = AvHoraTheme.typography.caption,
                            color = c.inkMuted,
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
// WIDGET 10: BHAVABALA OVERVIEW (HONEST UNAVAILABLE DISCLOSURE)
// =============================================================================

@Composable
fun BhavabalaOverviewWidget(
    snapshot: AvHoraDashboardSnapshot,
    onOpenHousesDetail: () -> Unit,
    modifier: Modifier = Modifier
) {
    val c = AvHoraTheme.colors
    val parsed = snapshot.parsed
    val savByHouse = snapshot.shastra.ashtakavarga.houseBindus.associateBy { it.houseNumber }

    DashboardResearchCard(
        overline = "10 · HOUSE STRENGTH MATRIX (BHAVABALA)",
        title = "Bhavabala Overview",
        whatItMeasures = "Classical Parashari house strength combining Bhavadhipati Bala (house lord's Shadbala), Bhava Digbala (directional house strength), and Bhava Drishti Bala (exact planetary aspects on the cusp).",
        provenance = DataProvenanceTag.UNAVAILABLE,
        detailActionLabel = "Open 12-House Atlas",
        onOpenDetail = onOpenHousesDetail,
        icon = Icons.Default.AccountBalance,
        sourceFooter = "Engine Audit Status: True 3-component Bhavabala is not implemented in the current calculation engine and is not fabricated.",
        testTag = "dashboard_widget_bhavabala",
        modifier = modifier
    ) {
        UnavailableInlineNotice(
            "Bhavabala (Bhavadhipati, Bhava Digbala, and Bhava Drishti Bala in Virupas/Rupas) is currently unavailable in the existing calculation engine. Below is verified Whole-Sign House Sign/Lord reference telemetry (not Bhavabala)."
        )

        val keyHouses = listOf(1, 4, 7, 10).map { hNum ->
            val rasiNum = ((parsed.lagnaRasi.number - 1 + (hNum - 1)) % 12) + 1
            val rasi = com.example.data.model.RasiInfo.fromNumber(rasiNum)
            val occCount = parsed.rasiHouseMap[rasiNum].orEmpty().count { it.id != "lagna" }
            val sav = savByHouse[hNum]?.bindus
            Triple(
                "House $hNum (${rasi.shortCode})",
                "Lord: ${rasi.lord}",
                "$occCount occupants · SAV ${sav?.let { "$it pts" } ?: "—"} · Bhavabala N/A"
            )
        }
        AvHoraResponsiveGrid(
            items = keyHouses,
            mobileColumns = 2,
            tabletColumns = 2,
            desktopColumns = 2
        ) { (hLabel, lord, sub) ->
            AvHoraMetricTile(
                label = hLabel,
                value = lord,
                supportingText = sub,
                tone = AvHoraTone.NEUTRAL
            )
        }
    }
}

// =============================================================================
// WIDGET 11: ASHTAKAVARGA SUMMARY
// =============================================================================

@Composable
fun AshtakavargaSummaryWidget(
    snapshot: AvHoraDashboardSnapshot,
    onOpenPlanetsHousesDetail: () -> Unit,
    modifier: Modifier = Modifier
) {
    val c = AvHoraTheme.colors
    val sav = snapshot.shastra.ashtakavarga
    val strongest = sav.houseBindus.maxByOrNull { it.bindus }
    val weakest = sav.houseBindus.minByOrNull { it.bindus }
    val strongHousesCount = sav.houseBindus.count { it.bindus >= 30 }
    val lowHousesCount = sav.houseBindus.count { it.bindus < 28 }

    DashboardResearchCard(
        overline = "11 · SARVASHTAKAVARGA (SAV) BINDUS",
        title = "Ashtakavarga Summary",
        whatItMeasures = "Aggregate benefic points (Rekhas/Bindus, summing to 337 across 12 signs) evaluating house support and transit receptivity; >= 30 bindus indicates strong house capacity.",
        provenance = if (snapshot.hasApiSav) DataProvenanceTag.DIRECT_CALCULATION else DataProvenanceTag.APPROXIMATION,
        detailActionLabel = "Open 12-House Ashtakavarga Graph",
        onOpenDetail = onOpenPlanetsHousesDetail,
        icon = Icons.Default.GridOn,
        sourceFooter = if (snapshot.hasApiSav) {
            "Source: Direct API Sarvashtakavarga matrix (samudhaya_ashtaka_varga)."
        } else {
            "Source notice: API SAV array was absent (e.g., offline compact cache); displaying local fallback distribution. Individual 8-source BAV tables are unavailable."
        },
        testTag = "dashboard_widget_ashtakavarga",
        modifier = modifier
    ) {
        val tiles = listOf(
            Triple("Total SAV Bindus", "${sav.totalBindus} pts", if (snapshot.hasApiSav) "API Verified" else "Local fallback"),
            Triple("Strongest House", strongest?.let { "H${it.houseNumber} (${it.rasi.shortCode}) · ${it.bindus}" } ?: "—", strongest?.tierLabel ?: "—"),
            Triple("Lowest House", weakest?.let { "H${it.houseNumber} (${it.rasi.shortCode}) · ${it.bindus}" } ?: "—", weakest?.tierLabel ?: "—"),
            Triple("House Balance", "$strongHousesCount Strong · $lowHousesCount Low", "Strong >=30 · Low <28")
        )
        AvHoraResponsiveGrid(
            items = tiles,
            mobileColumns = 2,
            tabletColumns = 2,
            desktopColumns = 2
        ) { (label, value, sub) ->
            AvHoraMetricTile(
                label = label,
                value = value,
                supportingText = sub,
                tone = when (label) {
                    "Lowest House" -> AvHoraTone.CAUTION
                    "Strongest House" -> AvHoraTone.POSITIVE
                    else -> AvHoraTone.GOLD
                }
            )
        }
        Text(
            text = "Purushartha Totals — Dharma (1,5,9): ${sav.dharmaTotal} · Artha (2,6,10): ${sav.arthaTotal} · Kama (3,7,11): ${sav.kamaTotal} · Moksha (4,8,12): ${sav.mokshaTotal}",
            style = AvHoraTheme.typography.numericTabular,
            color = c.inkSecondary
        )
    }
}

// =============================================================================
// WIDGET 12: IMPORTANT VERIFIED YOGAS
// =============================================================================

@Composable
fun VerifiedYogasWidget(
    snapshot: AvHoraDashboardSnapshot,
    onOpenYogasDetail: () -> Unit,
    modifier: Modifier = Modifier
) {
    val yogas = snapshot.shastra.classicalYogas
    val beneficialYogas = yogas.filter { !it.isDosha }
    val doshas = yogas.filter { it.isDosha }

    DashboardResearchCard(
        overline = "12 · CLASSICAL COMBINATION RULES",
        title = "Important Verified Yogas",
        whatItMeasures = "Classical Parashari planetary combinations (Pancha Mahapurusha, Gajakesari, Budhaditya, Raja/Dhana Yogas, and Dosha checks) evaluated strictly against natal positions.",
        provenance = DataProvenanceTag.INTERPRETATION,
        secondaryProvenance = DataProvenanceTag.DERIVED_CALCULATION,
        detailActionLabel = "Open All Yogas & 12 Rules",
        onOpenDetail = onOpenYogasDetail,
        icon = Icons.Default.AutoAwesome,
        sourceFooter = "Detected: ${beneficialYogas.size} Yogas · ${doshas.size} Dosha/Caution rules. Yogas require corroboration by active Dasha and planetary dignity.",
        testTag = "dashboard_widget_verified_yogas",
        modifier = modifier
    ) {
        if (yogas.isEmpty()) {
            UnavailableInlineNotice("No classical Yogas or Doshas matched the active rule set for this chart.")
        } else {
            Column(verticalArrangement = Arrangement.spacedBy(8.dp)) {
                yogas.take(4).forEach { yoga ->
                    AvHoraEvidencePanel(
                        sourceName = yoga.sanskritCategory,
                        citationRef = yoga.name,
                        summary = yoga.effectSummary,
                        astronomicalBasis = "Rule Match Planets: ${yoga.planetsInvolved}",
                        verificationStatus = yoga.strengthLabel,
                        statusTone = if (yoga.isDosha) AvHoraTone.WARNING else AvHoraTone.POSITIVE
                    )
                }
            }
        }
    }
}

// =============================================================================
// WIDGET 13: RELEVANT TRANSIT ACTIVITY
// =============================================================================

@Composable
fun TransitActivityWidget(
    snapshot: AvHoraDashboardSnapshot,
    onOpenTransitsDetail: () -> Unit,
    modifier: Modifier = Modifier
) {
    val g = snapshot.gochara
    val keyTransits = g.planets.filter {
        it.grahaName in setOf("Saturn", "Jupiter", "Rahu", "Ketu", "Sun", "Mars")
    }.ifEmpty { g.planets.take(6) }

    DashboardResearchCard(
        overline = "13 · GOCHARA (CURRENT PLANETARY TRANSITS)",
        title = "Relevant Transit Activity",
        whatItMeasures = "Current planetary sign positions relative to natal Moon (Chandra Lagna) and Lagna, including Sade Sati/Dhaiya phase, Vedha obstruction, and sign SAV bindus.",
        provenance = DataProvenanceTag.APPROXIMATION,
        secondaryProvenance = DataProvenanceTag.INTERPRETATION,
        detailActionLabel = "Open Live Gochara & Time Studio",
        onOpenDetail = onOpenTransitsDetail,
        icon = Icons.Default.CheckCircle,
        sourceFooter = "Reference date: ${g.referenceDate} · Ayanamsa ${g.ayanamsaFormatted}. Calculated locally via analytical mean-longitude approximation (not live external ephemeris).",
        testTag = "dashboard_widget_transits",
        modifier = modifier
    ) {
        AvHoraResponsiveGrid(
            items = listOf(
                Triple("Saturn Sade Sati / Dhaiya", g.sadeSatiStatus, g.sadeSatiPhaseDetail),
                Triple("Jupiter Transit", g.jupiterTransitSummary, "Slow-moving expansion indicator"),
                Triple("Rahu–Ketu Nodal Axis", g.rahuKetuAxisSummary, "Karmic transit axis")
            ),
            mobileColumns = 1,
            tabletColumns = 3,
            desktopColumns = 3
        ) { (label, value, sub) ->
            AvHoraMetricTile(
                label = label,
                value = value,
                supportingText = sub,
                tone = if (label.startsWith("Saturn") && g.isSadeSatiOrDhaiyaActive) AvHoraTone.CAUTION else AvHoraTone.INFO
            )
        }

        if (keyTransits.isNotEmpty()) {
            AvHoraResponsiveGrid(
                items = keyTransits,
                mobileColumns = 1,
                tabletColumns = 2,
                desktopColumns = 3
            ) { item ->
                val tone = when {
                    item.isVedhaObstructed -> AvHoraTone.CAUTION
                    item.isBeneficFromMoon -> AvHoraTone.POSITIVE
                    else -> AvHoraTone.NEUTRAL
                }
                AvHoraMetricTile(
                    label = "${item.grahaName} · ${item.transitRasi.sanskritName} (${item.transitDegreeFormatted})",
                    value = "H${item.houseFromMoon} from Moon",
                    statusText = when {
                        item.isVedhaObstructed -> "Vedha obstructed${item.vedhaByPlanet?.let { " by $it" } ?: ""}"
                        item.isBeneficFromMoon -> "Favorable Gochara · SAV ${item.savBindusInSign}"
                        else -> "Neutral/Challenging · SAV ${item.savBindusInSign}"
                    },
                    supportingText = item.effectNote,
                    tone = tone
                )
            }
        }
    }
}

// =============================================================================
// WIDGET 14: IMPORTANT SUPPORTING & OPPOSING INDICATIONS (NO FABRICATED SCORE)
// =============================================================================

@Composable
fun SupportingOpposingWidget(
    snapshot: AvHoraDashboardSnapshot,
    onOpenLifeInsights: () -> Unit,
    modifier: Modifier = Modifier
) {
    val c = AvHoraTheme.colors
    val parsed = snapshot.parsed
    val metrics = snapshot.shastra.planetMetrics
    val sav = snapshot.shastra.ashtakavarga

    val supportingPoints = buildList {
        add("Yogakaraka / Functional Benefics (${parsed.lagnaRasi.sanskritName}): ${snapshot.laghuParashari.functionalBenefics.joinToString(", ")}")
        val vargottama = parsed.grahas.filter { metrics[it.id]?.isVargottama == true }.map { it.name }
        if (vargottama.isNotEmpty()) add("Vargottama stability (same D-1 & D-9 sign): ${vargottama.joinToString(", ")}")
        val strongDignity = parsed.grahas.filter {
            it.dignity.contains("Exalt", true) || it.dignity.contains("Own", true) || it.dignity.contains("Moola", true)
        }.map { "${it.name} (${it.dignity})" }
        if (strongDignity.isNotEmpty()) add("Strong essential dignity: ${strongDignity.joinToString(", ")}")
        val strongSav = sav.houseBindus.filter { it.bindus >= 32 }
        if (strongSav.isNotEmpty()) {
            add("High-capacity SAV houses (>=32 bindus): " + strongSav.joinToString(", ") { "H${it.houseNumber} (${it.bindus})" })
        }
        val goodYogas = snapshot.shastra.classicalYogas.filter { !it.isDosha }.take(3).map { it.name }
        if (goodYogas.isNotEmpty()) add("Active classical Yogas: ${goodYogas.joinToString(", ")}")
    }

    val opposingPoints = buildList {
        val combust = parsed.grahas.filter { it.isCombust }.map { "${it.name} (H${it.house})" }
        if (combust.isNotEmpty()) add("Combustion (Asta) near Sun: ${combust.joinToString(", ")}")
        val debilitated = parsed.grahas.filter { it.dignity.contains("Debil", true) }.map { "${it.name} in ${it.rasi.sanskritName}" }
        if (debilitated.isNotEmpty()) add("Debilitated essential dignity: ${debilitated.joinToString(", ")}")
        val doshas = snapshot.shastra.classicalYogas.filter { it.isDosha }.map { it.name }
        if (doshas.isNotEmpty()) add("Detected Dosha / Caution checks: ${doshas.joinToString(", ")}")
        val lowSav = sav.houseBindus.filter { it.bindus < 25 }
        if (lowSav.isNotEmpty()) {
            add("Lower-support SAV houses (<25 bindus): " + lowSav.joinToString(", ") { "H${it.houseNumber} (${it.bindus})" })
        }
        if (snapshot.gochara.isSadeSatiOrDhaiyaActive) {
            add("Active Saturn transit pressure: ${snapshot.gochara.sadeSatiStatus}")
        }
        add("Functional Malefics / Badhaka (${parsed.lagnaRasi.sanskritName}): ${snapshot.laghuParashari.functionalMalefics.joinToString(", ")} · Badhaka: ${snapshot.laghuParashari.badhakaSignAndLord}")
    }

    DashboardResearchCard(
        overline = "14 · BALANCED DIAGNOSTIC SYNTHESIS",
        title = "Important Supporting & Opposing Indications",
        whatItMeasures = "Side-by-side factual ledger of chart factors strengthening versus constraining outcomes, without collapsing complex astrology into a fabricated luck score.",
        provenance = DataProvenanceTag.INTERPRETATION,
        secondaryProvenance = DataProvenanceTag.DERIVED_CALCULATION,
        detailActionLabel = "Open Full Coordinated Life Insights",
        onOpenDetail = onOpenLifeInsights,
        icon = Icons.Default.Balance,
        sourceFooter = "No composite luck rating or horoscope score is generated; evaluate each supporting and opposing factor alongside active Dasha timing.",
        testTag = "dashboard_widget_supporting_opposing",
        modifier = modifier
    ) {
        AvHoraResponsiveGrid(
            items = listOf(
                Triple("Supporting Indications", supportingPoints, AvHoraTone.POSITIVE),
                Triple("Opposing & Caution Indications", opposingPoints, AvHoraTone.WARNING)
            ),
            mobileColumns = 1,
            tabletColumns = 2,
            desktopColumns = 2
        ) { (heading, points, tone) ->
            Surface(
                color = c.surfaceSubtle,
                shape = AvHoraTheme.radius.cardShape,
                border = BorderStroke(
                    AvHoraTheme.borders.standard,
                    if (tone == AvHoraTone.POSITIVE) c.positive.copy(alpha = 0.35f) else c.warning.copy(alpha = 0.38f)
                ),
                modifier = Modifier.fillMaxWidth()
            ) {
                Column(
                    modifier = Modifier.padding(14.dp),
                    verticalArrangement = Arrangement.spacedBy(8.dp)
                ) {
                    AvHoraStatusBadge(text = heading, tone = tone)
                    if (points.isEmpty()) {
                        Text(
                            text = "No factors detected in this category.",
                            style = AvHoraTheme.typography.bodyCompact,
                            color = c.inkMuted
                        )
                    } else {
                        points.forEach { pt ->
                            Text(
                                text = "• $pt",
                                style = AvHoraTheme.typography.bodyCompact,
                                color = c.inkPrimary
                            )
                        }
                    }
                }
            }
        }
    }
}

// =============================================================================
// WIDGET 15: CALCULATION VERIFICATION STATUS
// =============================================================================

@Composable
fun CalculationVerificationWidget(
    snapshot: AvHoraDashboardSnapshot,
    onOpenVerificationReports: () -> Unit,
    modifier: Modifier = Modifier
) {
    val parsed = snapshot.parsed
    val isLiveHttp = parsed.httpStatusCode in 200..299
    val vargaCount = parsed.divisionalCharts.count { it.code.startsWith("D-") }

    DashboardResearchCard(
        overline = "15 · SCIENTIFIC TRANSPARENCY & AUDIT LOG",
        title = "Calculation Verification Status",
        whatItMeasures = "Tracks ephemeris data origin, HTTP verification status, divisional coverage, and discloses which calculations are direct API values versus local heuristics or unimplemented modules.",
        provenance = DataProvenanceTag.DIRECT_CALCULATION,
        detailActionLabel = "Open Reports & Raw JSON Inspector",
        onOpenDetail = onOpenVerificationReports,
        icon = Icons.Default.VerifiedUser,
        testTag = "dashboard_widget_verification",
        modifier = modifier
    ) {
        val statusRows = listOf(
            Triple(
                "Ephemeris Source",
                if (isLiveHttp) "HTTP ${parsed.httpStatusCode} (${parsed.responseTimeMs} ms)" else "Offline Cache / Local",
                "${parsed.grahas.size} planetary records loaded"
            ),
            Triple(
                "Divisional Charts",
                "$vargaCount Vargas Loaded",
                if (isLiveHttp) "API-parsed when present in payload" else "Compact cache uses local harmonic fallback for non-D1/D9"
            ),
            Triple(
                "Ashtakavarga (SAV)",
                if (snapshot.hasApiSav) "API Verified (337)" else "Local Fallback (337)",
                if (snapshot.hasApiSav) "Direct samudhaya_ashtaka_varga array" else "8-source BAV tables not computed locally"
            ),
            Triple(
                "Shadbala / Bhavabala",
                "Heuristic / Unavailable",
                "Shadbala uses heuristic composite · Bhavabala unimplemented"
            ),
            Triple(
                "KP Cusps & Gochara",
                "Local Approximation",
                "Placidus cusps & live Gochara use local analytical formulas"
            ),
            Triple(
                "Dasha Sequence",
                if (parsed.dashas.isNotEmpty()) "${parsed.dashas.size} Mahadashas" else "Unavailable",
                "Sub-periods derived locally from Mahadasha span"
            )
        )

        AvHoraResponsiveGrid(
            items = statusRows,
            mobileColumns = 1,
            tabletColumns = 2,
            desktopColumns = 3
        ) { (label, value, sub) ->
            val tone = when {
                value.contains("Unavailable", true) -> AvHoraTone.WARNING
                value.contains("Approximation", true) || value.contains("Fallback", true) || value.contains("Heuristic", true) -> AvHoraTone.CAUTION
                else -> AvHoraTone.POSITIVE
            }
            AvHoraMetricTile(
                label = label,
                value = value,
                supportingText = sub,
                tone = tone
            )
        }
    }
}

@Composable
private fun UnavailableInlineNotice(message: String) {
    val c = AvHoraTheme.colors
    Surface(
        color = c.warningContainer,
        shape = AvHoraTheme.radius.buttonShape,
        border = BorderStroke(AvHoraTheme.borders.hairline, c.warning.copy(alpha = 0.40f)),
        modifier = Modifier.fillMaxWidth()
    ) {
        Text(
            text = message,
            style = AvHoraTheme.typography.bodyCompact,
            color = c.warning,
            modifier = Modifier.padding(horizontal = 12.dp, vertical = 10.dp)
        )
    }
}
