package com.example.ui.components

import androidx.annotation.DrawableRes
import androidx.compose.animation.AnimatedVisibility
import androidx.compose.animation.animateContentSize
import androidx.compose.animation.core.FastOutSlowInEasing
import androidx.compose.animation.core.LinearEasing
import androidx.compose.animation.core.RepeatMode
import androidx.compose.animation.core.Spring
import androidx.compose.animation.core.animateFloat
import androidx.compose.animation.core.animateFloatAsState
import androidx.compose.animation.core.infiniteRepeatable
import androidx.compose.animation.core.rememberInfiniteTransition
import androidx.compose.animation.core.spring
import androidx.compose.animation.core.tween
import androidx.compose.animation.expandVertically
import androidx.compose.animation.fadeIn
import androidx.compose.animation.fadeOut
import androidx.compose.animation.shrinkVertically
import androidx.compose.foundation.Canvas
import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.ExperimentalLayoutApi
import androidx.compose.foundation.layout.FlowRow
import androidx.compose.foundation.layout.IntrinsicSize
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxHeight
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.lazy.LazyRow
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.OpenInNew
import androidx.compose.material.icons.filled.AutoAwesome
import androidx.compose.material.icons.filled.Clear
import androidx.compose.material.icons.filled.ExpandLess
import androidx.compose.material.icons.filled.ExpandMore
import androidx.compose.material.icons.filled.Search
import androidx.compose.material.icons.filled.UnfoldLess
import androidx.compose.material.icons.filled.UnfoldMore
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
import androidx.compose.material3.IconButton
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
import androidx.compose.ui.draw.clip
import androidx.compose.ui.draw.rotate
import androidx.compose.ui.draw.shadow
import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.PathEffect
import androidx.compose.ui.graphics.drawscope.Stroke
import androidx.compose.ui.graphics.drawscope.rotate
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.unit.dp
import com.example.data.model.DeterministicLayerOneSynthesizer
import com.example.data.model.GlobalAstrologySuiteEngine
import com.example.data.model.LocalTerminologyMode
import com.example.data.model.ModuleShastraCitation
import com.example.data.model.ParsedHoroscope
import com.example.data.model.ShastraRuleAndPredictionEngine
import com.example.data.model.SpecialistPhaseOneEngine
import com.example.data.model.SpecialistPhaseThreeEngine
import com.example.data.model.TerminologyMode
import com.example.data.model.VedicShastraEngine
import com.example.ui.theme.JetBrainsMonoFontFamily
import com.example.ui.viewmodel.AiReadingUiState

enum class KundaliSectionCategory(
    val pillarCode: String,
    val chipLabel: String,
    val shortTitle: String,
    val subtitle: String,
    val cardCountBadge: String
) {
    ESSENTIAL_OVERVIEW(
        pillarCode = "PILLAR I • #01–#06",
        chipLabel = "I. Natal Core & Synthesis (6)",
        shortTitle = "I. Executive Natal Synthesis & Core Foundation",
        subtitle = "11-Part Synthesis, House Inspector, Navagraha Degrees, 5-Limb Panchanga, Yogas & Upayas",
        cardCountBadge = "6"
    ),
    PREDICTIVE_HORIZONS(
        pillarCode = "PILLAR II • #07–#10",
        chipLabel = "II. Past • Present • Future (4)",
        shortTitle = "II. Predictive Horizons: Past, Present & Future",
        subtitle = "4-Part Time Machine (Daily/Weekly/Monthly/Yearly), Life Domains, Varshaphal & Live Gochara",
        cardCountBadge = "4"
    ),
    CORE_NATAL(
        pillarCode = "PILLAR III • #11–#14",
        chipLabel = "III. Shadbala, SAV & Chakra (4)",
        shortTitle = "III. Mathematical Strength, SAV & Chakra Matrices",
        subtitle = "6-Fold Shadbala, 337-Bindu SAV, Avakahada/Ghataka, 3-Ring Sudarshana & 28-Star SBC Vedha",
        cardCountBadge = "4"
    ),
    DASHA_TIMING(
        pillarCode = "PILLAR IV • #15–#18",
        chipLabel = "IV. Dashas, Muhurta & Siddha (4)",
        shortTitle = "IV. Multi-Dasha Chronology, Muhurta & Siddha Bio-Rhythm",
        subtitle = "4-Level Vimshottari/Yogini, Kalachakra/Ashtottari, 7-Day Muhurta & Panchapakshi/Kota Fortress",
        cardCountBadge = "4"
    ),
    KP_JAIMINI(
        pillarCode = "PILLAR V • #19–#24",
        chipLabel = "V. KP, Jaimini, BNN & BTR (6)",
        shortTitle = "V. Precision Systems: KP Sub-Lords, Jaimini, BNN Nadi & BTR",
        subtitle = "KP 12-Cusps, 1–249 Horary Prashna, Jaimini Karakas/Chara Dasha, BNN Nadi & D-60 Rectification",
        cardCountBadge = "6"
    ),
    GLOBAL_WESTERN(
        pillarCode = "PILLAR VI • #25–#27",
        chipLabel = "VI. Western, Hellenistic & 90° (3)",
        shortTitle = "VI. Global Ephemeris: Ayanamsa, Hellenistic Lots & 90° Midpoints",
        subtitle = "7-Ayanamsa Comparator, Tropical/Hellenistic 7-Lots & 90° Cosmobiology/16 Fixed Stars",
        cardCountBadge = "3"
    ),
    TRANSITS_SYNASTRY(
        pillarCode = "PILLAR VII • #28–#64",
        chipLabel = "VII. Synastry, PDF & 35 Shastras (37)",
        shortTitle = "VII. Synastry, 3-Page Master PDF & All 35 Canonical Hora, Muhurta, Prashna, Tajika, Nadi & Ratna Shastra Granthas",
        subtitle = "36-Guna Ashtakoota Matching, 3-Page Master PDF & All 35 Canonical Granthas (संस्कृत • हिन्दी • English)",
        cardCountBadge = "37"
    ),
    ALL(
        pillarCode = "ALL 7 PILLARS • #01–#64",
        chipLabel = "All 64 Modules",
        shortTitle = "Complete 7-Pillar Global Astrology & 35 Canonical Hora, Muhurta, Prashna, Tajika, Karmavipaka, Samhita, Nadi & Ratna Granthas Suite (#01–#64)",
        subtitle = "All 64 Vedic, Hora, Muhurta, Prashna, Tajika, Samhita, Nadi & Ratna Shastras (BPHS to Ratna Jyotisha Sangraha), KP, BNN, Jaimini, Siddha & Hellenistic Engines",
        cardCountBadge = "64"
    )
}

data class SpecialistToolCatalogItem(
    val id: String,
    val number: Int,
    val title: String,
    val systemBadge: String,
    val summary: String,
    val category: KundaliSectionCategory,
    val searchKeywords: String,
    val aiPrompt: String
)

val ALL_SPECIALIST_TOOLS: List<SpecialistToolCatalogItem> = listOf(
    // =========================================================================
    // PILLAR I: ESSENTIAL_OVERVIEW (#01 to #06) — Executive Synthesis & Natal Core
    // =========================================================================
    SpecialistToolCatalogItem(
        id = "layer_one_synthesis",
        number = 1,
        title = "Complete 11-Part Multi-System Synthesis (Layer 1 + Layer 2)",
        systemBadge = "11-PART SYNTHESIS",
        summary = "Instant offline 11-part narrative combining Parashari, BNN Nadi, KP, Jaimini, BTR, Siddha & Cosmobiology",
        category = KundaliSectionCategory.ESSENTIAL_OVERVIEW,
        searchKeywords = "synthesis reading interpretation summary layer 1 career wealth marriage health dasha nadi kp jaimini",
        aiPrompt = "Deepen my 11-Part Multi-System Synthesis with additional subtle interactions between my Parashari, BNN Nadi, KP, and Jaimini placements."
    ),
    SpecialistToolCatalogItem(
        id = "rasi_inspector",
        number = 2,
        title = "Interactive Rasi & Bhava House Inspector",
        systemBadge = "CORE NATAL",
        summary = "Sign lord, element, house domain & degree progress of planets in tapped sign",
        category = KundaliSectionCategory.ESSENTIAL_OVERVIEW,
        searchKeywords = "rasi house bhava sign lord occupant inspector ascendant lagna",
        aiPrompt = "Explain the planets occupying my Ascendant (1st House) and most populated Rasi, including their dignity and house lordships."
    ),
    SpecialistToolCatalogItem(
        id = "planet_table",
        number = 3,
        title = "Navagraha Planetary Telemetry & Degree Table",
        systemBadge = "EPHEMERIS",
        summary = "Exact longitudes, Nakshatra Padas, D-9 Navamsa, Avasthas, Vargottama & Pushkara",
        category = KundaliSectionCategory.ESSENTIAL_OVERVIEW,
        searchKeywords = "planet table navagraha degree nakshatra pada retrograde combust dignity vargottama pushkara",
        aiPrompt = "Analyze my strongest and most challenged planets based on dignity, Vargottama, Pushkara Navamsa, combustion, and retrogradation."
    ),
    SpecialistToolCatalogItem(
        id = "panchanga_summary",
        number = 4,
        title = "5-Limb Natal Panchanga Summary (Tithi • Vara • Star • Yoga • Karana)",
        systemBadge = "PANCHANGA",
        summary = "Natal Tithi, Vara, Janma Nakshatra, Nitya Yoga, Karana & Sidereal Ayanamsa",
        category = KundaliSectionCategory.ESSENTIAL_OVERVIEW,
        searchKeywords = "panchanga tithi vara weekday nakshatra yoga karana ayanamsa",
        aiPrompt = "How do the 5 limbs of my birth Panchanga (Tithi, Vara, Nakshatra, Yoga, Karana) shape my core temperament and vitality?"
    ),
    SpecialistToolCatalogItem(
        id = "classical_yogas",
        number = 5,
        title = "Classical Yogas, Raja/Dhana Yogas & Kuja / Kala Sarpa Doshas",
        systemBadge = "PARASHARI YOGAS",
        summary = "Pancha Mahapurusha, Gajakesari, Raja/Dhana Yogas, Neecha Bhanga & Manglik Dosha",
        category = KundaliSectionCategory.ESSENTIAL_OVERVIEW,
        searchKeywords = "yogas doshas mahapurusha gajakesari raja dhana manglik kuja kala sarpa neecha bhanga",
        aiPrompt = "Analyze all detected Raja Yogas, Dhana Yogas, Mahapurusha Yogas, and any Dosha cancellations (Parihara) in my chart."
    ),
    SpecialistToolCatalogItem(
        id = "vedic_remedies",
        number = 6,
        title = "Personalized Vedic Remedies (Upayas: Ratna, Mantra & Daana)",
        systemBadge = "UPAYAS",
        summary = "Lagna-calibrated Ratna (Gemstones), Beej Mantras, Vrata fasting & Daana charity",
        category = KundaliSectionCategory.ESSENTIAL_OVERVIEW,
        searchKeywords = "remedies gemstone mantra fasting charity upaya ratna rudraksha",
        aiPrompt = "Recommend safe, classical Vedic remedies (Mantras, Gemstones, Charity, and Lifestyle Upayas) tailored to my Lagna and active Dasha."
    ),

    // =========================================================================
    // PILLAR II: PREDICTIVE_HORIZONS (#07 to #10) — Past • Present • Future
    // =========================================================================
    SpecialistToolCatalogItem(
        id = "temporal_predictions",
        number = 7,
        title = "Past • Current • Future Predictions (Daily, Weekly, Monthly, Yearly)",
        systemBadge = "4-PART TIME MACHINE",
        summary = "Past, Current & Future across 4 Horizons (Daily, Weekly, Monthly, Yearly) using Sookshma, BNN, KP, Sudarshana, SBC & Profection",
        category = KundaliSectionCategory.PREDICTIVE_HORIZONS,
        searchKeywords = "past current future prediction daily weekly monthly yearly dina saptahika masa varsha phala time machine forecast",
        aiPrompt = "Provide a complete Past, Current, and Future astrological synthesis across Daily, Weekly, Monthly, and Yearly horizons combining my Vimshottari (to Sookshma), Jaimini Chara, Kalachakra, BNN Nadi, KP Sub-Lords, Sudarshana, Tajika Varshaphal, and Live Gochara."
    ),
    SpecialistToolCatalogItem(
        id = "life_predictions",
        number = 8,
        title = "Life Domain Predictions & Score Rings (Career, Wealth, Love, Health)",
        systemBadge = "LIFE DOMAINS",
        summary = "Career, Marriage, Health & Finance scores with functional benefic/malefic synthesis",
        category = KundaliSectionCategory.PREDICTIVE_HORIZONS,
        searchKeywords = "predictions career love marriage health wealth finance score rings",
        aiPrompt = "Give me a prioritized synthesis of my Career, Wealth, Marriage, and Health domains based on my natal chart."
    ),
    SpecialistToolCatalogItem(
        id = "varshaphal_hora",
        number = 9,
        title = "Tajika Varshaphal (Annual Solar Return) & Daily Hora",
        systemBadge = "VARSHAPHAL",
        summary = "Annual Varsha Lagna, Muntha, Varsheshwara (Year Lord), Sahams & live Planetary Hora",
        category = KundaliSectionCategory.PREDICTIVE_HORIZONS,
        searchKeywords = "varshaphal solar return muntha varsheshwara hora rahu kaal abhijit muhurta",
        aiPrompt = "Analyze my annual Tajika Varshaphal chart for this year, focusing on Muntha house placement and Varsheshwara (Year Lord)."
    ),
    SpecialistToolCatalogItem(
        id = "live_gochara",
        number = 10,
        title = "Live Gochara Transits, Vedha, Moorthi & Shani Sade Sati",
        systemBadge = "LIVE GOCHARA",
        summary = "Real-time transits from natal Moon, Vedha obstructions, Moorthi Nirnaya & Sade Sati phase",
        category = KundaliSectionCategory.PREDICTIVE_HORIZONS,
        searchKeywords = "gochara transit sade sati shani saturn jupiter rahu ketu vedha moorthi",
        aiPrompt = "Analyze my live Gochara planetary transits from my natal Moon, including Vedha obstructions, Jupiter's transit, and Shani Sade Sati."
    ),

    // =========================================================================
    // PILLAR III: CORE_NATAL (#11 to #14) — Shadbala, SAV, Avakahada & Chakras
    // =========================================================================
    SpecialistToolCatalogItem(
        id = "shadbala_sav",
        number = 11,
        title = "Shadbala (6-Fold Strength) & 337-Bindu Ashtakavarga",
        systemBadge = "SHADBALA & SAV",
        summary = "Rupas strength, Ishta/Kashta Phala, Bhava Bala & 12-House Sarvashtakavarga matrix",
        category = KundaliSectionCategory.CORE_NATAL,
        searchKeywords = "shadbala rupas ashtakavarga sav bav bindus house strength",
        aiPrompt = "Compare my Shadbala planetary Rupas with my 12-house Sarvashtakavarga (SAV) bindu distribution to identify peak life areas."
    ),
    SpecialistToolCatalogItem(
        id = "avakahada_ghataka",
        number = 12,
        title = "Avakahada (16-Point) & Ghataka Caution Chakra",
        systemBadge = "AVAKAHADA",
        summary = "Varna, Vashya, Yoni, Gana, Nadi, Paya, Tatva, Namakshar & Ghataka caution triggers",
        category = KundaliSectionCategory.CORE_NATAL,
        searchKeywords = "avakahada ghataka varna vashya yoni gana nadi paya tatva namakshar",
        aiPrompt = "Interpret my Avakahada Chakra attributes (Gana, Nadi, Yoni, Paya, Tatva) and explain how to use my Ghataka caution days."
    ),
    SpecialistToolCatalogItem(
        id = "sudarshana_drishti",
        number = 13,
        title = "3-Ring Sudarshana Chakra, Sphuta Drishti & Graha Yuddha",
        systemBadge = "SUDARSHANA",
        summary = "Lagna/Moon/Sun 3-ring wheel, exact Virupa aspects, Planetary War & 64th Navamsa",
        category = KundaliSectionCategory.CORE_NATAL,
        searchKeywords = "sudarshana chakra sphuta drishti virupa aspect graha yuddha planetary war 22nd drekkana 64th navamsa mrityu bhaga",
        aiPrompt = "Synthesize my 3-Ring Sudarshana Chakra for my current age, strongest Sphuta Drishti aspects in Virupas, and 22nd Drekkana / 64th Navamsa."
    ),
    SpecialistToolCatalogItem(
        id = "sbc_kakshya",
        number = 14,
        title = "Sarvatobhadra 28-Star Vedha, 3°45' Kakshya & Sodya Pinda",
        systemBadge = "SBC & KAKSHYA",
        summary = "Interactive 9×9 SBC grid with 3-way Star/Swara/Rasi Vedha & 8-Kakshya Bindu/Rekha transits",
        category = KundaliSectionCategory.CORE_NATAL,
        searchKeywords = "sarvatobhadra sbc vedha nakshatra swara kakshya bindu rekha shodhana sodya pinda",
        aiPrompt = "Analyze my Sarvatobhadra Chakra (SBC) 28-Nakshatra Vedha hits on my birth star and my current 3°45' Kakshya Bindu/Rekha transits."
    ),

    // =========================================================================
    // PILLAR IV: DASHA_TIMING (#15 to #18) — Multi-Dasha, Muhurta & Siddha
    // =========================================================================
    SpecialistToolCatalogItem(
        id = "vimshottari_yogini",
        number = 15,
        title = "4-Level Vimshottari (MD→AD→PD→Sookshma) & Yogini Dasha",
        systemBadge = "VIMSHOTTARI",
        summary = "Interactive 120-year Mahadasha drill-down to Sookshma level + 36-year Yogini Dasha",
        category = KundaliSectionCategory.DASHA_TIMING,
        searchKeywords = "vimshottari dasha mahadasha antardasha bhukti pratyantardasha sookshma yogini",
        aiPrompt = "Give me a detailed forecast for my active Vimshottari Mahadasha, Antardasha, and Pratyantardasha cross-checked with my Yogini Dasha."
    ),
    SpecialistToolCatalogItem(
        id = "kalachakra_ashtottari",
        number = 16,
        title = "Kalachakra Dasha (Deha/Jeeva & Gati) & 108-Yr Ashtottari",
        systemBadge = "KALACHAKRA",
        summary = "Savya/Apasavya Kalachakra with Mandooka/Simhavalokana jumps & conditional Ashtottari",
        category = KundaliSectionCategory.DASHA_TIMING,
        searchKeywords = "kalachakra dasha deha jeeva gati mandooka markata simhavalokana ashtottari",
        aiPrompt = "Analyze my Kalachakra Dasha Deha and Jeeva signs, active Gati transition, and 108-year Ashtottari Dasha period."
    ),
    SpecialistToolCatalogItem(
        id = "muhurta_finder",
        number = 17,
        title = "Personalized 7-Day Muhurta Chintamani Electional Finder",
        systemBadge = "MUHURTA",
        summary = "Activity-specific auspicious windows scored via 9-Fold Tarabala, Chandrabala & Panchaka",
        category = KundaliSectionCategory.DASHA_TIMING,
        searchKeywords = "muhurta electional finder tarabala chandrabala marriage business travel property",
        aiPrompt = "Which upcoming days and Nakshatras give me the highest Tarabala and Chandrabala for career, financial, or personal initiatives?"
    ),
    SpecialistToolCatalogItem(
        id = "panchapakshi_kota",
        number = 18,
        title = "Panchapakshi 5-Bird Bio-Rhythm & Kota Chakra Fortress",
        systemBadge = "SIDDHA & KOTA",
        summary = "5-Bird Yama oracle (Ruling/Eating/Walking/Sleeping/Dying) & 4-Ring 28-Star Fortress",
        category = KundaliSectionCategory.DASHA_TIMING,
        searchKeywords = "panchapakshi bird vulture owl crow cock peacock yama kota chakra fortress stambha swami pala",
        aiPrompt = "Explain my Panchapakshi Birth Bird daily Yama peak windows and evaluate my Kota Chakra 4-ring fortress protection score."
    ),

    // =========================================================================
    // PILLAR V: KP_JAIMINI (#19 to #24) — KP Sub-Lords, Jaimini, BNN Nadi & BTR
    // =========================================================================
    SpecialistToolCatalogItem(
        id = "kp_cusps",
        number = 19,
        title = "KP 12-Bhava Cuspal Sub-Lords & 4-Step Significators",
        systemBadge = "KP SYSTEM",
        summary = "Placidus 12 house cusps with Star/Sub/Sub-Sub Lords & 4-fold significator hierarchy",
        category = KundaliSectionCategory.KP_JAIMINI,
        searchKeywords = "kp krishnamurti paddhati cusp sub lord ssl significator placidus",
        aiPrompt = "Analyze my KP 2nd, 6th, 7th, 10th, and 11th Cuspal Sub-Lords and their 4-step house significations for career, finance, and marriage."
    ),
    SpecialistToolCatalogItem(
        id = "kp_prashna",
        number = 20,
        title = "KP 1–249 Horary (Prashna) & Live Ruling Planets",
        systemBadge = "KP PRASHNA",
        summary = "Seeded 1–249 KP Horary Ascendant verdict & live Ruling Planets (Lagna/Moon/Day Lords)",
        category = KundaliSectionCategory.KP_JAIMINI,
        searchKeywords = "kp horary prashna 249 ruling planets verdict",
        aiPrompt = "Using my KP Ruling Planets and Horary Sub-Lord significations, what is the timing and verdict for my primary goal right now?"
    ),
    SpecialistToolCatalogItem(
        id = "jaimini_karakas",
        number = 21,
        title = "Jaimini 7-Chara Karakas & Special Lagnas (AL, UL, Indu)",
        systemBadge = "JAIMINI SUTRAS",
        summary = "Atmakaraka to Darakaraka, Karakamsa, Arudha Lagna, Upapada, Indu Lagna, Yogi & Upagrahas",
        category = KundaliSectionCategory.KP_JAIMINI,
        searchKeywords = "jaimini atmakaraka karakamsa arudha lagna upapada indu lagna yogi avayogi gulika mandi",
        aiPrompt = "Synthesize my Atmakaraka in Karakamsa (D-9), Arudha Lagna (AL), Upapada Lagna (UL), and Indu Lagna for soul purpose, status, marriage, and wealth."
    ),
    SpecialistToolCatalogItem(
        id = "jaimini_chara",
        number = 22,
        title = "Jaimini Chara Dasha (Sign Dasha), Rasi Drishti & Argala",
        systemBadge = "JAIMINI DASHA",
        summary = "Padakrama/Vyutkrama sign periods, Movable/Fixed/Dual Rasi Drishti & Argala interventions",
        category = KundaliSectionCategory.KP_JAIMINI,
        searchKeywords = "jaimini chara dasha rasi drishti argala virodhargala sign dasha",
        aiPrompt = "Interpret my active Jaimini Chara Dasha sign, the Rasi Drishti it receives, and the primary Argala influences on my Lagna."
    ),
    SpecialistToolCatalogItem(
        id = "bhrigu_nandi_nadi",
        number = 23,
        title = "Bhrigu Nandi Nadi (BNN) Trines & Degree Chronology",
        systemBadge = "BNN NADI",
        summary = "East/South/West/North elemental trines by degree, Saturn/Jupiter Nadi cycles & Bhrigu Bindu",
        category = KundaliSectionCategory.KP_JAIMINI,
        searchKeywords = "bhrigu nandi nadi bnn directional trines saturn karma jupiter jeeva bhrigu bindu progression",
        aiPrompt = "Provide a Bhrigu Nandi Nadi (BNN) reading of my Saturn (Karma Karaka) and Jupiter (Jeeva Karaka) trinal circuits and Bhrigu Bindu."
    ),
    SpecialistToolCatalogItem(
        id = "btr_workbench",
        number = 24,
        title = "Birth Time Rectification (BTR) & D-60 Sensitivity Workbench",
        systemBadge = "BTR WORKBENCH",
        summary = "±30m scrubber, Pranapada & Kunda Lagna, D-60 Shastiamsha deity & cusp shift timers",
        category = KundaliSectionCategory.KP_JAIMINI,
        searchKeywords = "btr birth time rectification pranapada kunda lagna d60 shastiamsha tattwa",
        aiPrompt = "Evaluate my Birth Time Rectification (BTR) alignment across Pranapada Lagna, Kunda Lagna, and my D-60 Shastiamsha deity."
    ),

    // =========================================================================
    // PILLAR VI: GLOBAL_WESTERN (#25 to #27) — Ayanamsa, Hellenistic & 90°
    // =========================================================================
    SpecialistToolCatalogItem(
        id = "multi_ayanamsa",
        number = 25,
        title = "Global Multi-Ayanamsa Ephemeris Comparator (7 Systems)",
        systemBadge = "AYANAMSA LAB",
        summary = "Compare Lahiri, KP New, Raman, Fagan-Bradley, Yukteshwar, True Pushya & Tropical (0°)",
        category = KundaliSectionCategory.GLOBAL_WESTERN,
        searchKeywords = "ayanamsa lahiri raman kp fagan bradley yukteshwar tropical sidereal comparator",
        aiPrompt = "Which planets in my chart are boundary-sensitive and change Rasi, Nakshatra, or Navamsa across Lahiri, KP, Raman, and Fagan-Bradley Ayanamsas?"
    ),
    SpecialistToolCatalogItem(
        id = "western_hellenistic",
        number = 26,
        title = "Western Tropical, Hellenistic 7-Lots, Sect & Tajika 16-Yogas",
        systemBadge = "HELLENISTIC & TAJIKA",
        summary = "Day/Night Sect, 7 Hermetic Lots, Annual Profections & 16 Tajika Ithasala/Kamboola Yogas",
        category = KundaliSectionCategory.GLOBAL_WESTERN,
        searchKeywords = "western tropical hellenistic sect lot of fortune spirit profection time lord tajika ithasala kamboola",
        aiPrompt = "Compare my Vedic Sidereal chart with my Hellenistic Sect, Lot of Fortune & Spirit, Annual Profection Time Lord, and Tajika Ithasala Yogas."
    ),
    SpecialistToolCatalogItem(
        id = "cosmobiology_stars",
        number = 27,
        title = "90° Cosmobiology Midpoints, Harmonics & 16 Fixed Stars",
        systemBadge = "COSMOBIOLOGY",
        summary = "Interactive 90° dial, A/B=C midpoints, H4/H5/H7/H9/H10 harmonics & Royal/Behenian stars",
        category = KundaliSectionCategory.GLOBAL_WESTERN,
        searchKeywords = "cosmobiology 90 dial midpoint uranian harmonic h5 h7 h9 fixed stars aldebaran regulus antares spica sirius",
        aiPrompt = "Analyze my tightest 90° Cosmobiology Midpoint trees (including Sun/Moon), dominant Harmonic frequency, and Fixed Star / Yogatara conjunctions."
    ),

    // =========================================================================
    // PILLAR VII: TRANSITS_SYNASTRY (#28 to #29) — 36-Guna Synastry & Master PDF
    // =========================================================================
    SpecialistToolCatalogItem(
        id = "ashtakoota_synastry",
        number = 28,
        title = "Dual-Chart 36-Point Ashtakoota Synastry & Matching",
        systemBadge = "SYNASTRY",
        summary = "8-Koota Guna Milan (36 pts), Rajju/Vedha Dosha & Manglik comparison with saved or custom partner",
        category = KundaliSectionCategory.TRANSITS_SYNASTRY,
        searchKeywords = "kundli matching synastry ashtakoota guna milan 36 points compatibility partner marriage nadi bhakoot",
        aiPrompt = "What partner Rasis and Nakshatras yield the highest 36-point Ashtakoota Guna Milan and Upapada compatibility with my birth chart?"
    ),
    SpecialistToolCatalogItem(
        id = "pdf_dossier",
        number = 29,
        title = "3-Page Printable Master PDF Horoscope & All-64-Module Synthesis",
        systemBadge = "3-PAGE PDF",
        summary = "Generate, print & share a 3-page vector PDF dossier with charts, Raj Yoga activation windows, 11-Part Synthesis & 4-Part Forecasts",
        category = KundaliSectionCategory.TRANSITS_SYNASTRY,
        searchKeywords = "pdf export print share report dossier document raj yoga activation",
        aiPrompt = "Generate a concise executive summary paragraph suitable for the cover page of my 3-page printable Master PDF horoscope dossier."
    ),
    SpecialistToolCatalogItem(
        id = "bphs_grantha_codex",
        number = 30,
        title = "Brihat Parashara Hora Shastra (BPHS) Database (संस्कृत • हिन्दी • English)",
        systemBadge = "BPHS GRANTHA DB",
        summary = "Room SQLite canonical corpus of Maharshi Parashara's Purva & Uttara Khanda (Adhyayas 1–97) in Sanskrit, Hindi & English with live chart application",
        category = KundaliSectionCategory.TRANSITS_SYNASTRY,
        searchKeywords = "bphs brihat parashara hora shastra sanskrit hindi english shloka sutra adhyaya database grantha",
        aiPrompt = "Cite the most important Brihat Parashara Hora Shastra (BPHS) Sanskrit Shlokas, Hindi Bhavarth, and English meanings that govern my Ascendant, Atmakaraka, Raja Yogas, and active Dasha."
    ),
    SpecialistToolCatalogItem(
        id = "brihat_samhita_codex",
        number = 31,
        title = "Brihat Samhita Shastra (Varahamihira) Database (संस्कृत • हिन्दी • English)",
        systemBadge = "BRIHAT SAMHITA DB",
        summary = "Room SQLite canonical corpus of Acharya Varahamihira's Brihat Samhita (Adhyayas 1–106: Graha-Chara, Nakshatra-Bhakti, Vastu, Ratna & Gochara) in Sanskrit, Hindi & English",
        category = KundaliSectionCategory.TRANSITS_SYNASTRY,
        searchKeywords = "brihat samhita varahamihira shastra sanskrit hindi english graha chara nakshatra bhakti vastu ratna pariksha shakuna gochara database",
        aiPrompt = "Cite the most important Brihat Samhita (Acharya Varahamihira) Sanskrit Shlokas, Hindi Bhavarth, and English meanings that govern my Janma Nakshatra Bhakti, Vastu directional harmony, Ratna-Pariksha gemstone affinity, and live Gochara transits."
    ),
    SpecialistToolCatalogItem(
        id = "phaladeepika_codex",
        number = 32,
        title = "Phaladipika (Mantreshvara: Strength, Livelihood & Yogas) Database (संस्कृत • हिन्दी • English)",
        systemBadge = "PHALADEEPIKA DB",
        summary = "Room SQLite canonical corpus of Acharya Mantreshwara's Phaladeepika (Adhyayas 1–28: Shadbala, Karma-Jiva 10th Lord Navamsa Livelihood, Harsha/Sarala/Vimala Viparita Raja Yogas, 5-Fold Neecha-Bhanga & Gochara Vedha) in Sanskrit, Hindi & English",
        category = KundaliSectionCategory.TRANSITS_SYNASTRY,
        searchKeywords = "phaladeepika phaladipika mantreshvara mantreshwara strength livelihood yogas karma jiva viparita raja yoga harsha sarala vimala neecha bhanga sanskrit hindi english database",
        aiPrompt = "Cite the most important Phaladeepika (Acharya Mantreshwara) Sanskrit Shlokas, Hindi Bhavarth, and English meanings governing my Shadbala/Ishta-Phala, Karma-Jiva Livelihood (Navamsa dispositor of the 10th Lord), Viparita Raja Yogas (Harsha, Sarala, Vimala), Neecha-Bhanga Raja Yoga, and Gochara Vedha."
    ),
    SpecialistToolCatalogItem(
        id = "saravali_codex",
        number = 33,
        title = "Saravali (Kalyanavarma's Great Compendium of Conjunctions) Database (संस्कृत • हिन्दी • English)",
        systemBadge = "SARAVALI DB",
        summary = "Room SQLite canonical corpus of King Kalyanavarma's Saravali (Adhyayas 1–55: 21 Two-Planet, 35 Three-Planet & 4/5-Planet Conjunctions, 72-Fold Rasi-Aspect Matrices, 10th-House Karma, Sovereign Raja Yogas, 9 Avasthas, 36 Drekkanas & 108 Navamsas) in Sanskrit, Hindi & English",
        category = KundaliSectionCategory.TRANSITS_SYNASTRY,
        searchKeywords = "saravali kalyanavarma compendium of conjunctions dwigraha trigraha chaturgraha yuti rasi drishti navavastha drekkana navamsa sanskrit hindi english database",
        aiPrompt = "Cite the most important Saravali (King Kalyanavarma) Sanskrit Shlokas, Hindi Bhavarth, and English meanings governing my 2-planet, 3-planet, and multi-planet conjunctions (Yutis), planetary aspects on my Moon Sign, 10th-house Karma, Sovereign Raja Yogas, 9 Planetary Avasthas, and Hora/Drekkana/Navamsa placements."
    ),
    SpecialistToolCatalogItem(
        id = "jataka_parijata_codex",
        number = 34,
        title = "Jataka Parijata (Vaidyanatha: Houses, Royal Yogas, Longevity & Kalachakra) Database (संस्कृत • हिन्दी • English)",
        systemBadge = "JATAKA PARIJATA DB",
        summary = "Room SQLite canonical corpus of Acharya Vaidyanatha Dikshita's Jataka Parijata (Adhyayas 1–18: Parijata-adi Dashavarga Dignities, Tri-Yugma Ayurdaya Longevity, Sovereign Kalpadruma/Parijata & Pancha-Mahapurusha Raja Yogas, 32 Nabhasa Yogas, 12 Bhavas & Kalachakra Dasha Gatis) in Sanskrit, Hindi & English",
        category = KundaliSectionCategory.TRANSITS_SYNASTRY,
        searchKeywords = "jataka parijata vaidyanatha dikshita houses royal yogas longevity kalachakra dasha ayurdaya kalpadruma parijata yoga nabhasa sanskrit hindi english database",
        aiPrompt = "Cite the most important Jataka Parijata (Acharya Vaidyanatha Dikshita) Sanskrit Shlokas, Hindi Bhavarth, and English meanings governing my Dashavarga Dignities, Tri-Yugma Ayurdaya Longevity, Kalpadruma/Parijata & Pancha-Mahapurusha Raja Yogas, 32 Nabhasa Yogas, 12 Bhavas, and Savya/Apasavya Kalachakra Dasha Gatis."
    ),
    SpecialistToolCatalogItem(
        id = "sarvartha_chintamani_codex",
        number = 35,
        title = "Sarvartha Chintamani (Venkatesha: House-by-House Results, Longevity & Dashas) Database (संस्कृत • हिन्दी • English)",
        systemBadge = "SARVARTHA CHINTAMANI DB",
        summary = "Room SQLite canonical corpus of Acharya Venkatesha Daivajna's Sarvartha Chintamani (Adhyayas 1–16: Bhavesha-Navamsapa D-9 Dispositor Rule, Dashavarga Dignities, Complete 12-House Results, Ayurdaya Longevity, Harsha/Sarala/Vimala/Lakshmi Raja Yogas & All 9 Planetary Dashaphalas) in Sanskrit, Hindi & English",
        category = KundaliSectionCategory.TRANSITS_SYNASTRY,
        searchKeywords = "sarvartha chintamani venkatesha daivajna house by house results longevity dashas navamsa dispositor bhava phala dashaphala sanskrit hindi english database",
        aiPrompt = "Cite the most important Sarvartha Chintamani (Acharya Venkatesha Daivajna) Sanskrit Shlokas, Hindi Bhavarth, and English meanings governing my 12 Houses via the Navamsa Dispositor Rule (Bhavesha-Navamsapa), Dashavarga Dignities, Ayurdaya Longevity, and active Planetary Mahadasha-Antardasha."
    ),
    SpecialistToolCatalogItem(
        id = "uttara_kalamrita_codex",
        number = 36,
        title = "Uttara Kalamrita (Kalidasa's Book of Birth Charts & Planet Periods) Database (संस्कृत • हिन्दी • English)",
        systemBadge = "UTTARA KALAMRITA DB",
        summary = "Room SQLite canonical corpus of Mahakavi Kalidasa's Uttara Kalamrita (Prathama & Dwitiya Khanda: Special Lagnas Arudha/Upapada, Retrograde-Exaltation Paradox, Dharma-Karmadhipati & Viparita Raja Yogas, Exhaustive 12-Bhava & 9-Graha Karakatvas, Dasha-Bhukti & Rahu-Ketu Rules, 28-Star Kota Chakra Fortress & Varshaphal) in Sanskrit, Hindi & English",
        category = KundaliSectionCategory.TRANSITS_SYNASTRY,
        searchKeywords = "uttara kalamrita kalidasa book of birth charts and planet periods vakra retrograde paradox viparita raja yoga karakatva rahuketu dasha kota chakra varshaphal muntha sanskrit hindi english database",
        aiPrompt = "Cite the most important Uttara Kalamrita (Mahakavi Kalidasa) Sanskrit Shlokas, Hindi Bhavarth, and English meanings governing my Special Lagnas (Arudha/Upapada), Retrograde-Exaltation Paradox, Dharma-Karmadhipati & Viparita Raja Yogas, 12-Bhava & 9-Graha Karakatvas, Dasha-Bhukti & Rahu-Ketu periods, and Kota Chakra Fortress."
    ),
    SpecialistToolCatalogItem(
        id = "jataka_tattva_codex",
        number = 37,
        title = "Jataka Tattva (Mahadeva's Book on Birth Charts in Short Sutras) Database (संस्कृत • हिन्दी • English)",
        systemBadge = "JATAKA TATTVA DB",
        summary = "Room SQLite canonical corpus of Pandit Mahadeva Pathaka's Jataka Tattva (5 Tattvas: Sanjna, Sutika, Prakirna Vivekas A–L & R, Stri-Jataka & Dasha Tattva — Universal Bhava-Vriddhi Sutra, Balarishta Shield, 12-House Aphoristic Sutras, Medical Roga-Nidana, Sovereign Raja-Yogas & Dasha-Gochara Lock) in Sanskrit, Hindi & English",
        category = KundaliSectionCategory.TRANSITS_SYNASTRY,
        searchKeywords = "jataka tattva mahadeva pathaka book on birth charts in short sutras sanjna sutika prakirna viveka stri jataka dasha tattva bhava vriddhi roga nidana raja yoga bhanga sanskrit hindi english database",
        aiPrompt = "Cite the most important Jataka Tattva (Pandit Mahadeva Pathaka) Sanskrit Sutras, Hindi Sutra-Arth, and English commentaries governing my Universal Bhava-Vriddhi Sutra, Balarishta-Bhanga shield, 12-House Vivekas, Roga-Nidana medical indicators, Sovereign Raja-Yogas, Stri-Jataka / Trimshamsa, and active Vimshottari Dasha-Gochara Lock."
    ),
    SpecialistToolCatalogItem(
        id = "hora_sara_codex",
        number = 38,
        title = "Hora Sara (Prithuyashas's Book on Birth Astrology) Database (संस्कृत • हिन्दी • English)",
        systemBadge = "HORA SARA DB",
        summary = "Room SQLite canonical corpus of Acharya Prithuyashas's Hora Sara (Adhyayas 1–32: Sutikagriha & Tilaka Birthmarks, Jeeva-Sarma Ayurdaya & Arishta-Bhanga, 7 Planets in 12 Houses, Chandra Adhi/Vasumati & Surya Vesi/Vasi Yogas, 27 Janma Nakshatras, Karma-Jiva Livelihood & Stri-Jataka) in Sanskrit, Hindi & English",
        category = KundaliSectionCategory.TRANSITS_SYNASTRY,
        searchKeywords = "hora sara prithuyashas varahamihira son book on birth astrology jeeva sarma ayurdaya chandra adhi yoga vasumati vesi vasi ubhayachari nakshatra karma jiva stri jataka sanskrit hindi english database",
        aiPrompt = "Cite the most important Hora Sara (Acharya Prithuyashas) Sanskrit Shlokas, Hindi Bhavarth, and English commentaries governing my Rasi & Shadbala, Jeeva-Sarma Ayurdaya & Arishta-Bhanga, 7 Planets across the 12 Houses, Chandra Adhi/Vasumati & Surya Vesi/Vasi Yogas, Janma Nakshatra portrait, Karma-Jiva Navamsa Livelihood, and active Mahadasha-Antardasha."
    ),
    SpecialistToolCatalogItem(
        id = "bhava_kutuhala_codex",
        number = 39,
        title = "Bhava Kutuhala (Jivanatha Daivajna's Book on Birth Charts) Database (संस्कृत • हिन्दी • English)",
        systemBadge = "BHAVA KUTUHALA DB",
        summary = "Room SQLite canonical corpus of Acharya Jivanatha Daivajna's Bhava Kutuhala (17 Adhyayas: Complete 12-Bhava Judgments, Raja-Yogas, Arishta Cancellation & Gochara) in Sanskrit, Hindi & English",
        category = KundaliSectionCategory.TRANSITS_SYNASTRY,
        searchKeywords = "bhava kutuhala jivanatha daivajna book on birth charts 12 houses tanu dhana sahaja sukha putra kalatra ayus dharma karma labha vyaya sanskrit hindi english database",
        aiPrompt = "Cite the most important Bhava Kutuhala (Jivanatha Daivajna) Sanskrit Shlokas, Hindi Bhavarth, and English meanings governing my 12 Houses, Raja-Yogas, and Gochara transits."
    ),
    SpecialistToolCatalogItem(
        id = "jaimini_sutras_codex",
        number = 40,
        title = "Jaimini Sutras (Upadesa Sutras of Jaimini, Adhyayas 1 & 2) Database (संस्कृत • हिन्दी • English)",
        systemBadge = "JAIMINI SUTRAS DB",
        summary = "Room SQLite canonical corpus of Maharshi Jaimini's Upadesa Sutras (Adhyayas 1 & 2: Chara Karakas, Rashi Drishti, Argala, Karakamsha/Svamsha, Arudha Padas, Upapada, Three-Pair Ayurdaya & Chara Dasha) in Sanskrit, Hindi & English",
        category = KundaliSectionCategory.TRANSITS_SYNASTRY,
        searchKeywords = "jaimini sutras upadesa sutras adhyaya 1 2 atmakaraka karakamsha svamsha arudha lagna upapada argala rashi drishti chara dasha sanskrit hindi english database",
        aiPrompt = "Cite the most important Jaimini Upadesa Sutras (Adhyayas 1 & 2) in Sanskrit, Hindi, and English governing my Atmakaraka, Karakamsha, Arudha Lagna (AL), Upapada (UL), Argala, and Chara Dasha."
    ),
    SpecialistToolCatalogItem(
        id = "laghu_parashari_codex",
        number = 41,
        title = "Laghu Parashari (Functional Lords, Raja Yoga & Maraka Rules) Database (संस्कृत • हिन्दी • English)",
        systemBadge = "LAGHU PARASHARI DB",
        summary = "Room SQLite canonical corpus of Laghu Parashari / Ududaya Pradipa (42 Shlokas: Functional Benefics & Malefics, Kendradhipatya Dosha, Dharma-Karmadhipati Raja-Yoga, Rahu-Ketu & Maraka Rules across 12 Lagnas) in Sanskrit, Hindi & English",
        category = KundaliSectionCategory.TRANSITS_SYNASTRY,
        searchKeywords = "laghu parashari ududaya pradipa functional lords kendradhipatya dosha yogakaraka raja yoga maraka rahu ketu dasha sanskrit hindi english database",
        aiPrompt = "Cite the Laghu Parashari (Ududaya Pradipa) Sanskrit Shlokas, Hindi Bhavarth, and English rules governing my Ascendant's functional benefics, Yogakaraka, Kendradhipatya status, Marakas, and Dasha results."
    ),
    SpecialistToolCatalogItem(
        id = "laghu_jataka_codex",
        number = 42,
        title = "Laghu Jataka (Varahamihira's Short Book of Birth Astrology) Database (संस्कृत • हिन्दी • English)",
        systemBadge = "LAGHU JATAKA DB",
        summary = "Room SQLite canonical corpus of Acharya Varahamihira's Laghu Jataka / Svalpa Jataka (13 Adhyayas in Arya Meter: Rasi/Graha Pradesha, Ayurdaya, Ashtakavarga, Karmajiva, Raja-Yogas, Nabhasa & Stri-Jataka) in Sanskrit, Hindi & English",
        category = KundaliSectionCategory.TRANSITS_SYNASTRY,
        searchKeywords = "laghu jataka svalpa jataka varahamihira short book of birth astrology arya meter ayurdaya ashtakavarga rajayoga sanskrit hindi english database",
        aiPrompt = "Cite the most important Laghu Jataka (Acharya Varahamihira) Sanskrit Arya-meter verses, Hindi Bhavarth, and English commentaries for my birth chart."
    ),
    SpecialistToolCatalogItem(
        id = "vriddha_yavana_codex",
        number = 43,
        title = "Vriddha Yavana Jataka, Vol 2 (Minaraja, Chapters 40–71) Database (संस्कृत • हिन्दी • English)",
        systemBadge = "VRIDDHA YAVANA DB",
        summary = "Room SQLite canonical corpus of Minaraja's Vriddha Yavana Jataka Vol 2 (Chapters 40–71: Two-Planet & Multi-Planet Conjunctions, Sovereign Raja-Yogas, Stri-Jataka, Karma-Vijnana Livelihoods & Dashaphala) in Sanskrit, Hindi & English",
        category = KundaliSectionCategory.TRANSITS_SYNASTRY,
        searchKeywords = "vriddha yavana jataka vol 2 minaraja chapters 40 71 conjunctions rajayoga livelihood stri jataka sanskrit hindi english database",
        aiPrompt = "Cite the most important Vriddha Yavana Jataka Vol 2 (Minaraja, Chapters 40–71) Sanskrit Shlokas, Hindi Bhavarth, and English meanings for my planetary conjunctions, Raja-Yogas, and livelihood."
    ),
    SpecialistToolCatalogItem(
        id = "jatakabharana_codex",
        number = 44,
        title = "Jatakabharana (Dhundhiraja: Birth Years, House Results, Yogas & Dasha) Database (संस्कृत • हिन्दी • English)",
        systemBadge = "JATAKABHARANA DB",
        summary = "Room SQLite canonical corpus of Daivajna Dhundhiraja's Jatakabharana (60 Samvatsara Birth Years, Solstices, Seasons, Panchanga, 12 Bhavas, Balarishta-Bhanga, Raja-Yogas & Dashaphala) in Sanskrit, Hindi & English",
        category = KundaliSectionCategory.TRANSITS_SYNASTRY,
        searchKeywords = "jatakabharana dhundhiraja birth years samvatsara house results yogas dasha panchanga sanskrit hindi english database",
        aiPrompt = "Cite the most important Jatakabharana (Daivajna Dhundhiraja) Sanskrit Shlokas, Hindi Bhavarth, and English meanings governing my birth year/Panchanga, 12 houses, Raja-Yogas, and Dasha."
    ),
    SpecialistToolCatalogItem(
        id = "jataka_alankara_codex",
        number = 45,
        title = "Jataka Alankara (Ganesha Daivajna's Short Book in Verse on Birth Charts) Database (संस्कृत • हिन्दी • English)",
        systemBadge = "JATAKA ALANKARA DB",
        summary = "Room SQLite canonical corpus of Ganesha Daivajna's Jataka Alankara (7 Adhyayas in Classical Sragdhara Meter: Sanjna, 12 Bhavas, Raja-Yogas, Vishakanya Dosha-Bhanga, 4-Pillar Ayurdaya & Vansha Lineage) in Sanskrit, Hindi & English",
        category = KundaliSectionCategory.TRANSITS_SYNASTRY,
        searchKeywords = "jataka alankara ganesha daivajna short book in verse on birth charts sragdhara rajayoga vishakanya ayurdaya sanskrit hindi english database",
        aiPrompt = "Cite the most important Jataka Alankara (Ganesha Daivajna) Sanskrit verses, Hindi Bhavarth, and English meanings governing my houses, Raja-Yogas, Dosha-Bhanga, and 4 longevity pillars."
    ),
    SpecialistToolCatalogItem(
        id = "chamatkara_chintamani_codex",
        number = 46,
        title = "Chamatkara Chintamani (Narayana Bhatta: 1 Lively Verse per Planet in 12 Houses) Database (संस्कृत • हिन्दी • English)",
        systemBadge = "CHAMATKARA CHINTAMANI DB",
        summary = "Room SQLite canonical corpus of Acharya Narayana Bhatta's Chamatkara Chintamani (9 Grahas × 12 Houses = 108 Lively Verses capturing the signature of every planet in every house) in Sanskrit, Hindi & English",
        category = KundaliSectionCategory.TRANSITS_SYNASTRY,
        searchKeywords = "chamatkara chintamani narayana bhatta one lively verse for each planet in each of the 12 houses 108 verses sanskrit hindi english database",
        aiPrompt = "Cite the Chamatkara Chintamani (Narayana Bhatta) Sanskrit verses, Hindi Bhavarth, and English meanings for the house placements of all 9 planets in my birth chart."
    ),
    SpecialistToolCatalogItem(
        id = "bhrigu_sutram_codex",
        number = 47,
        title = "Bhrigu Sutram (Maharshi Bhrigu: Short Sutras on Each Planet in 12 Houses) Database (संस्कृत • हिन्दी • English)",
        systemBadge = "BHRIGU SUTRAM DB",
        summary = "Room SQLite canonical corpus of Maharshi Bhrigu's Bhrigu Sutram (Short Sutras on all 9 Planets across the 12 Houses with Specific Naisargika Bhagyodaya Activation Ages: 16, 22, 24, 25, 28, 32, 36, 42 & 48) in Sanskrit, Hindi & English",
        category = KundaliSectionCategory.TRANSITS_SYNASTRY,
        searchKeywords = "bhrigu sutram maharshi bhrigu short sutras on each planet in each of the 12 houses activation ages bhagyodaya sanskrit hindi english database",
        aiPrompt = "Cite the Bhrigu Sutram (Maharshi Bhrigu) Sanskrit Sutras, Hindi Bhavarth, and English meanings along with the specific Bhagyodaya activation ages for the planets in my chart."
    ),
    SpecialistToolCatalogItem(
        id = "manasagari_codex",
        number = 48,
        title = "Manasagari (Manasagaracharya: Birth Details, House Lords, Yogas & Dashas) Database (संस्कृत • हिन्दी • English)",
        systemBadge = "MANASAGARI DB",
        summary = "Room SQLite canonical corpus of Manasagaracharya's Manasagari (5 Adhyayas: Janma-Prakarana Panchanga, 144 Dvadasha-Bhavesha Placements, Raja-Yogas, Stri-Jataka & Synchronized Vimshottari + 8 Yogini Dashas) in Sanskrit, Hindi & English",
        category = KundaliSectionCategory.TRANSITS_SYNASTRY,
        searchKeywords = "manasagari manasagaracharya birth details house lords yogas dashas yogini dasha mangala pingala dhanya siddha sanskrit hindi english database",
        aiPrompt = "Cite the most important Manasagari Sanskrit Shlokas, Hindi Bhavarth, and English meanings governing my birth Panchanga, 12 House Lords, Raja-Yogas, and Vimshottari/Yogini Dashas."
    ),
    SpecialistToolCatalogItem(
        id = "muhurat_chintamani_codex",
        number = 49,
        title = "Muhurat Chintamani (Rama Daivajna: Choosing the Right Time for Rites & Travel) Database (संस्कृत • हिन्दी • English)",
        systemBadge = "MUHURAT CHINTAMANI DB",
        summary = "Room SQLite canonical corpus of Acharya Rama Daivajna's Muhurta Chintamani (14 Prakaranas: Panchanga Shuddhi, 7 Nakshatra Kulas, Tarabala/Chandrabala, 16 Samskaras, Vivaha, Yatra Dishashoola & Vastu Griha-Pravesha) in Sanskrit, Hindi & English",
        category = KundaliSectionCategory.TRANSITS_SYNASTRY,
        searchKeywords = "muhurat chintamani muhurta chintamani rama daivajna choosing the right time for rites and travel yatra dishashoola vastu griha pravesha samskara vivaha sanskrit hindi english database",
        aiPrompt = "Cite the most important Muhurta Chintamani (Acharya Rama Daivajna) Sanskrit Shlokas, Hindi Bhavarth, and English meanings governing my Panchanga Shuddhi, Tarabala/Chandrabala, Samskaras, travel directions (Yatra Dishashoola), and Vastu Griha-Pravesha."
    ),
    SpecialistToolCatalogItem(
        id = "muhurat_ganapati_codex",
        number = 50,
        title = "Muhurat Ganapati (Ganapati Daivajna's Book of Good Times for Every Rite) Database (संस्कृत • हिन्दी • English)",
        systemBadge = "MUHURAT GANAPATI DB",
        summary = "Room SQLite canonical corpus of Ganapati Daivajna's Muhurta Ganapati (22 Prakaranas: Samvatsara to Lagna-Bala Supremacy, Annaprashana, Vidyarambha, Upanayana, Vivaha, Commerce, Agriculture & Deva-Pratishtha) in Sanskrit, Hindi & English",
        category = KundaliSectionCategory.TRANSITS_SYNASTRY,
        searchKeywords = "muhurat ganapati muhurta ganapati book of good times for every rite lagna bala samskara vidyarambha upanayana vyavahara krishi sanskrit hindi english database",
        aiPrompt = "Cite the most important Muhurta Ganapati (Ganapati Daivajna) Sanskrit Shlokas, Hindi Bhavarth, and English meanings governing Lagna-Bala, life-cycle rites (Vidyarambha, Upanayana, Vivaha), and commercial/agricultural elections for my chart."
    ),
    SpecialistToolCatalogItem(
        id = "muhurat_martanda_codex",
        number = 51,
        title = "Muhurat Martanda (Narayana Daivajna's Classical Book on Muhurat) Database (संस्कृत • हिन्दी • English)",
        systemBadge = "MUHURAT MARTANDA DB",
        summary = "Room SQLite canonical corpus of Acharya Narayana Daivajna's Muhurta Martanda (11 Prakaranas in 160 Verses with Martanda-Vallabha Commentary: Vishanadi Tyajya Ghatis, Abhijit Muhurta, Jamitra Shuddhi, Agnyadhana & Gochara Vedha) in Sanskrit, Hindi & English",
        category = KundaliSectionCategory.TRANSITS_SYNASTRY,
        searchKeywords = "muhurat martanda muhurta martanda narayana daivajna classical book on muhurat martanda vallabha tyajya abhijit jamitra agnyadhana gochara sanskrit hindi english database",
        aiPrompt = "Cite the most important Muhurta Martanda (Acharya Narayana Daivajna) Sanskrit verses, Hindi Bhavarth, and English meanings governing Tyajya vs. Amrita Ghatis, Abhijit Muhurta, Jamitra Shuddhi, Agnyadhana, and Gochara Vedha for my chart."
    ),
    SpecialistToolCatalogItem(
        id = "vivaha_vrindavana_codex",
        number = 52,
        title = "Vivaha Vrindavana (Keshavarka's Classical Book on Vivah Muhurat) Database (संस्कृत • हिन्दी • English)",
        systemBadge = "VIVAHA VRINDAVANA DB",
        summary = "Room SQLite canonical corpus of Acharya Keshavarka's Vivaha Vrindavana (17 Adhyayas: Surya-Chandra-Guru Tribala Shuddhi, 36-Guna Ashtakoota Melapaka, Sapta-Shalaka Vedha, Lata-Pataka-Ekargala Dashadosha & Godhuli Lagna) in Sanskrit, Hindi & English",
        category = KundaliSectionCategory.TRANSITS_SYNASTRY,
        searchKeywords = "vivaha vrindavana keshavarka classical book on vivah muhurat tribala shuddhi ashtakoota melapaka sapta shalaka lata pataka ekargala dashadosha godhuli lagna sanskrit hindi english database",
        aiPrompt = "Cite the most important Vivaha Vrindavana (Acharya Keshavarka) Sanskrit Shlokas, Hindi Bhavarth, and English meanings governing Tribala Shuddhi, 36-point Ashtakoota Melapaka, Sapta-Shalaka Vedha, the 10 Dashadosha marriage blemishes, and Godhuli Lagna for my chart."
    ),
    SpecialistToolCatalogItem(
        id = "prasna_marga_codex",
        number = 53,
        title = "Prasna Marga (The Kerala Book of Prashna, the Question Chart) Database (संस्कृत • हिन्दी • English)",
        systemBadge = "PRASNA MARGA DB",
        summary = "Room SQLite canonical corpus of Panakkattu Namboothiri's Prasna Marga (32 Adhyayas: Kerala Ashtamangala Cowrie Method, Arudha/Udaya/Chhatra Rashi, Trisphuta, Prana-Deha-Mrityu Sphutas, Badhaka Sthana, Vivaha/Santana & Deva-Prashna) in Sanskrit, Hindi & English",
        category = KundaliSectionCategory.TRANSITS_SYNASTRY,
        searchKeywords = "prasna marga prashna marga kerala book of prashna question chart ashtamangala arudha chhatra trisphuta badhaka deva prashna sanskrit hindi english database",
        aiPrompt = "Cite the most important Prasna Marga (Kerala Horary Shastra) Sanskrit Shlokas, Hindi Bhavarth, and English meanings governing my Arudha/Udaya/Chhatra signs, Trisphuta, Badhaka Sthana, Vivaha/Santana questions, and Deva-Prashna."
    ),
    SpecialistToolCatalogItem(
        id = "daivajna_vallabha_codex",
        number = 54,
        title = "Daivajna Vallabha (Varahamihira's Book on Prashna) Database (संस्कृत • हिन्दी • English)",
        systemBadge = "DAIVAJNA VALLABHA DB",
        summary = "Room SQLite canonical corpus of Daivajna Vallabha attributed to Acharya Varahamihira (15 Adhyayas: Dhatu-Mula-Jiva Silent Thought Diagnostics, Labha-Alabha, Return of Travelers, Victory in Contests, Recovery from Illness, Lost Articles, Rainfall & Dream Horary) in Sanskrit, Hindi & English",
        category = KundaliSectionCategory.TRANSITS_SYNASTRY,
        searchKeywords = "daivajna vallabha varahamihira book on prashna dhatu mula jiva chinta labhalabha proshita jayaparajaya roga nashta vrishti svapna sanskrit hindi english database",
        aiPrompt = "Cite the most important Daivajna Vallabha (Varahamihira) Sanskrit Shlokas, Hindi Bhavarth, and English meanings governing Dhatu-Mula-Jiva silent question diagnostics, gain vs. loss, travelers, victory in disputes, recovery from illness, and dreams for my chart."
    ),
    SpecialistToolCatalogItem(
        id = "shatpanchashika_codex",
        number = 55,
        title = "Shatpanchashika (Prithuyashas's 56 Verses on the Question Chart) Database (संस्कृत • हिन्दी • English)",
        systemBadge = "SHATPANCHASHIKA DB",
        summary = "Room SQLite canonical corpus of Acharya Prithuyashas's Shatpanchashika (56 Verses across 7 Adhyayas: Shirshodaya vs. Prishthodaya Signs, Chara-Sthira-Dvisvabhava Gamagama, Paura vs. Yayi Victory, Proshita-Agamana, Nashta-Prapti Lost Property & Garbha/Vivaha Horary) in Sanskrit, Hindi & English",
        category = KundaliSectionCategory.TRANSITS_SYNASTRY,
        searchKeywords = "shatpanchashika prithuyashas fifty six 56 verses on the question chart prashna shirshodaya prishthodaya gamagama jayaparajaya proshita nashta prapti sanskrit hindi english database",
        aiPrompt = "Cite the most important Shatpanchashika (Acharya Prithuyashas's 56 Verses on Prashna) Sanskrit Shlokas, Hindi Bhavarth, and English meanings governing Shirshodaya/Prishthodaya signs, Chara-Sthira-Dvisvabhava movement, victory, return of travelers, and recovery of lost items for my chart."
    ),
    SpecialistToolCatalogItem(
        id = "tajika_nilakanthi_codex",
        number = 56,
        title = "Tajika Nilakanthi (Nilakantha's Book of the Yearly Chart) Database (संस्कृत • हिन्दी • English)",
        systemBadge = "TAJIKA NILAKANTHI DB",
        summary = "Room SQLite canonical corpus of Acharya Nilakantha Daivajna's Tajika Nilakanthi (Sajnana & Varsha Tantra: Varsha Pravesha, Muntha, Panchavargiya Vishvabala, 4-Fold Harsha Bala, 16 Tajika Yogas [Ithasala, Kamboola, Nakta, Radda], Varsheshvara, 50 Sahams & Mudda/Patyayini Dashas) in Sanskrit, Hindi & English",
        category = KundaliSectionCategory.TRANSITS_SYNASTRY,
        searchKeywords = "tajika nilakanthi nilakantha book of the yearly chart varshaphal muntha panchavargiya harsha bala 16 tajika yogas ithasala kamboola varsheshvara sahams mudda patyayini dasha sanskrit hindi english database",
        aiPrompt = "Cite the most important Tajika Nilakanthi (Acharya Nilakantha Daivajna) Sanskrit Shlokas, Hindi Bhavarth, and English meanings governing my Muntha, Panchavargiya & Harsha Bala, the 16 Tajika Yogas (Ithasala, Kamboola, Radda), Varsheshvara (Year Lord), Sahams, and Mudda/Patyayini Dashas."
    ),
    SpecialistToolCatalogItem(
        id = "hayanaratna_codex",
        number = 57,
        title = "Hayanaratna (Balabhadra's Classical Book on the Year Chart) Database (संस्कृत • हिन्दी • English)",
        systemBadge = "HAYANARATNA DB",
        summary = "Room SQLite canonical corpus of Acharya Balabhadra Daivajna's Hayanaratna (8 Adhyayas: Dhruvanka Solar Return, Hadda Bounds, Dvadashavargiya & Panchavargiya Bala, 36 Kamboola Grades, Muthashila vs. Radda/Manau, Tri-Pataki Chakra, 50 Sahams & 4 Annual Dashas) in Sanskrit, Hindi & English",
        category = KundaliSectionCategory.TRANSITS_SYNASTRY,
        searchKeywords = "hayanaratna balabhadra classical book on the year chart varshaphal dhruvanka hadda dvadashavarga muthashila kamboola radda tripataki chakra sahams mudda yogini patyayini dasha sanskrit hindi english database",
        aiPrompt = "Cite the most important Hayanaratna (Acharya Balabhadra Daivajna) Sanskrit Shlokas, Hindi Bhavarth, and English meanings governing my Dhruvanka Solar Return, Dvadashavarga strength, Muthashila/Kamboola yogas, Tri-Pataki Chakra progression, Sahams, and the 4 annual Dasha systems."
    ),
    SpecialistToolCatalogItem(
        id = "karma_vipaka_samhita_codex",
        number = 58,
        title = "Karma Vipaka Samhita (Birth Stars, Past Deeds and Their Remedies) Database (संस्कृत • हिन्दी • English)",
        systemBadge = "KARMA VIPAKA DB",
        summary = "Room SQLite canonical corpus of Karma Vipaka Samhita (Shiva-Parvati Dialogue across 27 Nakshatras × 4 Padas = 108 Nakshatra-Charanas: Past-Life Prarabdha Deeds, Navagraha Affliction Etiology & Prayashchitta Japa-Dana-Homa Remedies) in Sanskrit, Hindi & English",
        category = KundaliSectionCategory.TRANSITS_SYNASTRY,
        searchKeywords = "karma vipaka samhita birth stars past deeds and their remedies 108 nakshatra padas prarabdha prayashchitta dana homa shiva parvati sanskrit hindi english database",
        aiPrompt = "Cite the most important Karma Vipaka Samhita Sanskrit Shlokas, Hindi Bhavarth, and English meanings revealing the past-life Prarabdha indicators and Prayashchitta remedies for my birth Nakshatra, Pada, and planetary placements."
    ),
    SpecialistToolCatalogItem(
        id = "vira_simhavaloka_codex",
        number = 59,
        title = "Vira Simhavaloka (King Virasimha on Stars & Past Deeds Behind Illness) Database (संस्कृत • हिन्दी • English)",
        systemBadge = "VIRA SIMHAVALOKA DB",
        summary = "Room SQLite canonical corpus of King Virasimhadeva's Vira Simhavaloka (1383 CE Triple Synthesis of Jyotisha, Karmavipaka & Ayurveda: Planetary & Karmic Etiology of Fevers, Anemia, Metabolic, Neurological, Cardiac, Ocular & Progeny Conditions with Prayashchitta & Herbal Remedies) in Sanskrit, Hindi & English",
        category = KundaliSectionCategory.TRANSITS_SYNASTRY,
        searchKeywords = "vira simhavaloka virasimhavaloka king virasimha on the stars and past deeds behind illness medical astrology ayurveda karmavipaka roga nidana chikitsa rasayana sanskrit hindi english database",
        aiPrompt = "Cite the most important Vira Simhavaloka (King Virasimhadeva) Sanskrit Shlokas, Hindi Bhavarth, and English meanings uniting Jyotisha, Karmavipaka Prayashchitta, and Ayurvedic Rasayana for my constitutional health and 6th/8th/12th house placements."
    ),
    SpecialistToolCatalogItem(
        id = "bhadrabahu_samhita_codex",
        number = 60,
        title = "Bhadrabahu Samhita (Bhadrabahu's Omens for Wars, Rain, Planets & Dreams) Database (संस्कृत • हिन्दी • English)",
        systemBadge = "BHADRABAHU SAMHITA DB",
        summary = "Room SQLite canonical corpus of Shrutakevali Acharya Bhadrabahu's Bhadrabahu Samhita (27 Adhyayas: Threefold Utpata Portents, 195-Day Cloud Conception & Rainfall, 4-Fold Planetary Wars, Arghakanda Market Cycles, Military Expeditions & 14 Maha-Svapna Dream Timing) in Sanskrit, Hindi & English",
        category = KundaliSectionCategory.TRANSITS_SYNASTRY,
        searchKeywords = "bhadrabahu samhita omens for wars rain planets and dreams utpata vrishti graha yuddha arghakanda yatra shakuna maha svapna dreams sanskrit hindi english database",
        aiPrompt = "Cite the most important Bhadrabahu Samhita (Acharya Bhadrabahu) Sanskrit Shlokas, Hindi Bhavarth, and English meanings governing planetary transits/wars (Graha-Yuddha), rainfall/abundance (Subhiksha), travel/victory omens (Yatra Shakuna), and the 14 Great Dreams (Maha-Svapna) for my chart."
    ),
    SpecialistToolCatalogItem(
        id = "yuga_purana_codex",
        number = 61,
        title = "Yuga Purana (Garga's Book on the Ages and the Kali Age) Database (संस्कृत • हिन्दी • English)",
        systemBadge = "YUGA PURANA DB",
        summary = "Room SQLite canonical corpus of Maharshi Vriddha Garga's Yuga Purana (115 Shlokas from Garga Samhita: Skanda-Shiva Dialogue on the 4 Yugas, 2,700-Year Saptarshi-Chara Cycle, Kali Age Planetary Conjunctions, 12 Protected Sanctuaries & Tishya Renewal) in Sanskrit, Hindi & English",
        category = KundaliSectionCategory.TRANSITS_SYNASTRY,
        searchKeywords = "yuga purana garga book on the ages and the kali age vriddha garga samhita chaturyuga krita treta dvapara kali saptarshi chara tishya pushya sanskrit hindi english database",
        aiPrompt = "Cite the most important Yuga Purana (Maharshi Garga) Sanskrit Shlokas, Hindi Bhavarth, and English meanings on the four Yugas, the Kali Age, Saptarshi cycles, and Dharmic resilience for my chart."
    ),
    SpecialistToolCatalogItem(
        id = "nirnayasindhu_codex",
        number = 62,
        title = "Nirnayasindhu (Kamalakara Bhatta: Dates for Vratas, Mahalaya & Shraddha) Database (संस्कृत • हिन्दी • English)",
        systemBadge = "NIRNAYASINDHU DB",
        summary = "Room SQLite canonical corpus of Acharya Kamalakara Bhatta's Nirnayasindhu (1612 CE, 3 Paricchedas: Tithi-Vedha & 5 Diurnal Windows, Ekadashi/Ramanavami/Janmashtami/Navaratri/Dipavali, 16-Day Mahalaya Pitri-Paksha in Aparahna, Kutapa Kala & Adhikamasa/Samskara Purity) in Sanskrit, Hindi & English",
        category = KundaliSectionCategory.TRANSITS_SYNASTRY,
        searchKeywords = "nirnayasindhu nirnaya sindhu kamalakara bhatta dates for vratas mahalaya and shraddha tithi vedha ekadashi navaratri pitri paksha kutapa adhikamasa sanskrit hindi english database",
        aiPrompt = "Cite the most important Nirnayasindhu (Kamalakara Bhatta) Sanskrit Shlokas, Hindi Bhavarth, and English meanings governing Tithi-Vedha, Vratas (Ekadashi, Navaratri), Mahalaya Pitri-Paksha Shraddha in Kutapa/Aparahna, and Samskara purity for my birth Panchanga."
    ),
    SpecialistToolCatalogItem(
        id = "deva_keralam_codex",
        number = 63,
        title = "Deva Keralam Selections (Chandrakala Nadi by Achyuta) Database (संस्कृत • हिन्दी • English)",
        systemBadge = "DEVA KERALAM NADI DB",
        summary = "Room SQLite canonical corpus of Acharya Achyuta's Deva Keralam / Chandrakala Nadi (Selected Rules: 150 Nadi-Amshas of 0°12' Arc in Chara/Sthira/Dvisvabhava Sequence, Rasi-Tulya-Navamsa Projection, Dasha-Gochara Jupiter/Saturn/Rahu Trinal Timing & Dasha-Sandhi Remedies) in Sanskrit, Hindi & English",
        category = KundaliSectionCategory.TRANSITS_SYNASTRY,
        searchKeywords = "deva keralam selections chandrakala nadi achyuta 150 nadi amshas rasi tulya navamsa dasha gochara transit timing sanskrit hindi english database",
        aiPrompt = "Cite the most important Deva Keralam (Chandrakala Nadi) Sanskrit Shlokas, Hindi Bhavarth, and English meanings governing my 150-Nadi Amsha placement, Rasi-Tulya-Navamsa projection, and Dasha-Gochara transit timing."
    ),
    SpecialistToolCatalogItem(
        id = "ratna_jyotisha_sangraha_codex",
        number = 64,
        title = "Ratna Jyotisha Sangraha (Gemstones in Astrology: Verses from 5 Texts) Database (संस्कृत • हिन्दी • English)",
        systemBadge = "RATNA JYOTISHA DB",
        summary = "Room SQLite canonical corpus of Ratna Jyotisha Sangraha (Verses from 5 Classical Texts — Jataka Parijata, Brihat Samhita, Garuda Purana, Rasa Jala Nidhi & Bhavaprakasha: Navaratna Correspondences, 5 Quality Tests vs. Flaws, 1st-5th-9th Trinal Gem Selection, Metals/Fingers & Ayurvedic Upratnas) in Sanskrit, Hindi & English",
        category = KundaliSectionCategory.TRANSITS_SYNASTRY,
        searchKeywords = "ratna jyotisha sangraha gemstones in astrology verses from five texts navaratna manikya mukta pravala marakata pushparaga vajra nilam gomeda vaidurya garuda purana brihat samhita sanskrit hindi english database",
        aiPrompt = "Cite the most important Ratna Jyotisha Sangraha Sanskrit Shlokas, Hindi Bhavarth, and English meanings from the five classical gemological texts governing my 1st, 5th, and 9th trinal gemstones, quality tests, metal/finger settings, and Upratnas."
    )
)

@OptIn(ExperimentalLayoutApi::class)
@Composable
fun GlobalCommandCenterNavigatorCard(
    parsed: ParsedHoroscope,
    selectedCategory: KundaliSectionCategory,
    onSelectCategory: (KundaliSectionCategory) -> Unit,
    searchQuery: String,
    onSearchQueryChange: (String) -> Unit,
    focusedToolId: String?,
    onSelectFocusedToolId: (String?) -> Unit,
    isCompactAccordionMode: Boolean,
    onToggleCompactAccordionMode: () -> Unit,
    terminologyMode: TerminologyMode,
    onSetTerminologyMode: (TerminologyMode) -> Unit,
    streamConsultationState: AiReadingUiState<String> = AiReadingUiState.Idle,
    onAskGoogleAiInline: ((String) -> Unit)? = null,
    onOpenFullAiScreen: (() -> Unit)? = null,
    modifier: Modifier = Modifier
) {
    val activeMaha = remember(parsed) { parsed.dashas.firstOrNull { it.isCurrent } ?: parsed.dashas.firstOrNull() }
    val activeBhukti = remember(activeMaha) {
        activeMaha?.let { VedicShastraEngine.computeAntardashas(it).firstOrNull { b -> b.isCurrent } }
    }
    val btr = remember(parsed) { SpecialistPhaseOneEngine.computeBtrAnalysis(parsed, 0) }
    val pakshiKota = remember(parsed) { SpecialistPhaseThreeEngine.computePanchapakshiAndKotaChakra(parsed) }
    val gochara = remember(parsed) { GlobalAstrologySuiteEngine.computeLiveGochara(parsed) }
    var showInlineAiCopilot by rememberSaveable { mutableStateOf(false) }
    var activeAiPromptLabel by rememberSaveable { mutableStateOf("") }

    Card(
        modifier = modifier
            .border(
                width = 1.2.dp,
                brush = Brush.horizontalGradient(
                    colors = listOf(
                        MaterialTheme.colorScheme.primary.copy(alpha = 0.8f),
                        MaterialTheme.colorScheme.secondary.copy(alpha = 0.6f)
                    )
                ),
                shape = RoundedCornerShape(20.dp)
            )
            .testTag("kundali_section_category_bar"),
        shape = RoundedCornerShape(20.dp),
        colors = CardDefaults.cardColors(
            containerColor = MaterialTheme.colorScheme.surfaceVariant.copy(alpha = 0.94f)
        )
    ) {
        Column(
            modifier = Modifier
                .fillMaxWidth()
                .padding(14.dp),
            verticalArrangement = Arrangement.spacedBy(12.dp)
        ) {
            // 1. Top Bar: Global Astrological Command Center + Terminology Switcher
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.SpaceBetween,
                verticalAlignment = Alignment.CenterVertically
            ) {
                Column(modifier = Modifier.weight(1f)) {
                    Text(
                        text = if (onAskGoogleAiInline != null) {
                            "Global Astrology & Google AI Command Center"
                        } else {
                            "Global Astrology Observatory Command Center"
                        },
                        style = MaterialTheme.typography.titleSmall,
                        fontWeight = FontWeight.Bold,
                        color = MaterialTheme.colorScheme.primary
                    )
                    Text(
                        text = if (onAskGoogleAiInline != null) {
                            "64 Modules • 7 Pillars • 35 Shastras • Gemini AI"
                        } else {
                            "64 Modules • 7 Pillars • 35 Chart-Matched Shastras"
                        },
                        style = MaterialTheme.typography.labelSmall,
                        color = MaterialTheme.colorScheme.onSurfaceVariant
                    )
                }

                // Inline Terminology Mode Switcher Chips
                Row(
                    horizontalArrangement = Arrangement.spacedBy(4.dp),
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    TerminologyMode.entries.forEach { mode ->
                        val isModeSelected = terminologyMode == mode
                        Surface(
                            color = if (isModeSelected) {
                                MaterialTheme.colorScheme.primary
                            } else {
                                MaterialTheme.colorScheme.surface
                            },
                            shape = RoundedCornerShape(50),
                            modifier = Modifier
                                .border(
                                    1.dp,
                                    if (isModeSelected) MaterialTheme.colorScheme.primary
                                    else MaterialTheme.colorScheme.outline.copy(alpha = 0.35f),
                                    RoundedCornerShape(50)
                                )
                                .clickable { onSetTerminologyMode(mode) }
                                .testTag("terminology_chip_${mode.name.lowercase()}")
                        ) {
                            Text(
                                text = mode.shortChipLabel,
                                style = MaterialTheme.typography.labelSmall,
                                fontWeight = if (isModeSelected) FontWeight.Bold else FontWeight.Normal,
                                color = if (isModeSelected) {
                                    MaterialTheme.colorScheme.onPrimary
                                } else {
                                    MaterialTheme.colorScheme.onSurfaceVariant
                                },
                                modifier = Modifier.padding(horizontal = 8.dp, vertical = 4.dp)
                            )
                        }
                    }
                }
            }

            // 2. 4-Pill Executive Telemetry Strip (Instant Global Snapshot)
            FlowRow(
                modifier = Modifier.fillMaxWidth(),
                maxItemsInEachRow = 2,
                horizontalArrangement = Arrangement.spacedBy(8.dp),
                verticalArrangement = Arrangement.spacedBy(8.dp)
            ) {
                ExecutiveSnapshotTile(
                    label = "Ascendant & Moon Star",
                    value = "${parsed.lagnaRasi.shortCode} • ${parsed.panchanga.nakshatra}",
                    subValue = "D-9: ${parsed.navamsaLagnaRasi.sanskritName}",
                    modifier = Modifier.weight(1f)
                )
                ExecutiveSnapshotTile(
                    label = "Active Vimshottari",
                    value = "${activeMaha?.lord ?: "—"} → ${activeBhukti?.bhuktiLord ?: "—"}",
                    subValue = "Ends ${activeBhukti?.endDate ?: activeMaha?.endDate ?: "—"}",
                    modifier = Modifier.weight(1f)
                )
                ExecutiveSnapshotTile(
                    label = "Siddha Bird & BTR",
                    value = "${pakshiKota.birthBird.symbol} ${pakshiKota.birthBird.englishName} (${pakshiKota.currentPowerPercent}%)",
                    subValue = "BTR Alignment: ${btr.currentAlignmentScore}%",
                    modifier = Modifier.weight(1f)
                )
                ExecutiveSnapshotTile(
                    label = "Gochara & Kota Fortress",
                    value = gochara.sadeSatiStatus.take(22),
                    subValue = "Kota Security: ${pakshiKota.kotaProtectionScore}%",
                    modifier = Modifier.weight(1f)
                )
            }

            // 3. Google AI Inline Copilot Trigger Bar (Only shown when explicitly enabled)
            if (onAskGoogleAiInline != null) {
            Surface(
                color = MaterialTheme.colorScheme.surface,
                shape = RoundedCornerShape(14.dp),
                modifier = Modifier
                    .fillMaxWidth()
                    .border(
                        1.dp,
                        MaterialTheme.colorScheme.primary.copy(alpha = 0.45f),
                        RoundedCornerShape(14.dp)
                    )
            ) {
                Column(
                    modifier = Modifier.padding(12.dp),
                    verticalArrangement = Arrangement.spacedBy(8.dp)
                ) {
                    Row(
                        modifier = Modifier.fillMaxWidth(),
                        horizontalArrangement = Arrangement.SpaceBetween,
                        verticalAlignment = Alignment.CenterVertically
                    ) {
                        Row(
                            verticalAlignment = Alignment.CenterVertically,
                            horizontalArrangement = Arrangement.spacedBy(8.dp),
                            modifier = Modifier.weight(1f)
                        ) {
                            Surface(
                                color = MaterialTheme.colorScheme.primaryContainer,
                                shape = CircleShape,
                                modifier = Modifier.size(30.dp)
                            ) {
                                Box(contentAlignment = Alignment.Center) {
                                    Icon(
                                        imageVector = Icons.Default.AutoAwesome,
                                        contentDescription = null,
                                        tint = MaterialTheme.colorScheme.primary,
                                        modifier = Modifier.size(16.dp)
                                    )
                                }
                            }
                            Column {
                                Text(
                                    text = "Google AI (Gemini 3.8 Flash) Chart Copilot",
                                    style = MaterialTheme.typography.labelLarge,
                                    fontWeight = FontWeight.Bold,
                                    color = MaterialTheme.colorScheme.primary
                                )
                                Text(
                                    text = "Tap any topic below for an instant multi-system AI synthesis right on this screen",
                                    style = MaterialTheme.typography.labelSmall,
                                    color = MaterialTheme.colorScheme.onSurfaceVariant
                                )
                            }
                        }

                        Row(horizontalArrangement = Arrangement.spacedBy(4.dp)) {
                            if (onOpenFullAiScreen != null) {
                                OutlinedButton(
                                    onClick = onOpenFullAiScreen,
                                    contentPadding = PaddingValues(horizontal = 10.dp, vertical = 4.dp),
                                    modifier = Modifier
                                        .height(32.dp)
                                        .testTag("open_full_ai_hub_button")
                                ) {
                                    Text("AI Hub", style = MaterialTheme.typography.labelSmall)
                                    Spacer(modifier = Modifier.width(4.dp))
                                    Icon(
                                        imageVector = Icons.AutoMirrored.Filled.OpenInNew,
                                        contentDescription = "Open Full AI Hub",
                                        modifier = Modifier.size(13.dp)
                                    )
                                }
                            }
                            IconButton(
                                onClick = { showInlineAiCopilot = !showInlineAiCopilot },
                                modifier = Modifier.size(32.dp)
                            ) {
                                Icon(
                                    imageVector = if (showInlineAiCopilot) Icons.Default.ExpandLess else Icons.Default.ExpandMore,
                                    contentDescription = "Toggle AI Copilot",
                                    tint = MaterialTheme.colorScheme.primary
                                )
                            }
                        }
                    }

                    val quickCopilotTopics = listOf(
                        "Past • Current • Future (4 Parts)" to "Synthesize my Past, Current, and Future predictions across all 4 horizons (Daily, Weekly, Monthly, and Yearly) using Vimshottari Sookshma, BNN Nadi, KP Sub-Lords, Sudarshana, and Gochara.",
                        "Executive 360° Summary" to "Provide a concise, high-impact 360° executive summary of my chart combining Parashari, BNN Nadi, KP Cusps, Jaimini Karakas, and current Dasha.",
                        "Career & Wealth Peak" to "Synthesize my Career & Wealth potential using 10th/11th KP Cusps, Saturn/Jupiter BNN Nadi circuit, Indu Lagna, and SAV bindus.",
                        "Marriage & Synastry" to "Synthesize my Marriage & Relationship destiny using 7th House, D-9 Navamsa, Upapada Lagna (UL), Darakaraka (DK), and Venus BNN circuit.",
                        "Active Dasha & Transits" to "What major life events are triggered right now by my Vimshottari MD/AD/PD, Kalachakra Dasha, Live Gochara, and Kota Chakra?",
                        "Cosmobiology & Fixed Stars" to "Interpret my 90° Cosmobiology Sun/Moon midpoint, dominant Harmonic, Hellenistic Lots, and Fixed Star conjunctions."
                    )

                    LazyRow(
                        horizontalArrangement = Arrangement.spacedBy(6.dp),
                        modifier = Modifier.fillMaxWidth()
                    ) {
                        items(quickCopilotTopics) { (chipTitle, promptText) ->
                            AssistChip(
                                onClick = {
                                    activeAiPromptLabel = chipTitle
                                    showInlineAiCopilot = true
                                    onAskGoogleAiInline(promptText)
                                },
                                leadingIcon = {
                                    Icon(
                                        imageVector = Icons.Default.AutoAwesome,
                                        contentDescription = null,
                                        tint = MaterialTheme.colorScheme.primary,
                                        modifier = Modifier.size(14.dp)
                                    )
                                },
                                label = {
                                    Text(
                                        text = chipTitle,
                                        style = MaterialTheme.typography.labelSmall
                                    )
                                }
                            )
                        }
                    }

                    AnimatedVisibility(visible = showInlineAiCopilot) {
                        Column(
                            modifier = Modifier
                                .fillMaxWidth()
                                .padding(top = 4.dp),
                            verticalArrangement = Arrangement.spacedBy(6.dp)
                        ) {
                            if (activeAiPromptLabel.isNotBlank()) {
                                Text(
                                    text = "Topic: $activeAiPromptLabel",
                                    style = MaterialTheme.typography.labelSmall,
                                    fontWeight = FontWeight.Bold,
                                    color = MaterialTheme.colorScheme.secondary
                                )
                            }
                            when (streamConsultationState) {
                                is AiReadingUiState.Idle -> {
                                    Text(
                                        text = "Tap any topic chip above or tap '✦ Ask AI' on any of the 64 modules below to stream a live Gemini 3.8 Flash explanation here.",
                                        style = MaterialTheme.typography.bodySmall,
                                        color = MaterialTheme.colorScheme.onSurfaceVariant
                                    )
                                }
                                is AiReadingUiState.Loading -> {
                                    Row(
                                        verticalAlignment = Alignment.CenterVertically,
                                        horizontalArrangement = Arrangement.spacedBy(10.dp),
                                        modifier = Modifier.padding(vertical = 6.dp)
                                    ) {
                                        CircularProgressIndicator(
                                            modifier = Modifier.size(18.dp),
                                            strokeWidth = 2.dp,
                                            color = MaterialTheme.colorScheme.primary
                                        )
                                        Text(
                                            text = "Gemini 3.8 Flash is analyzing all 64 modules & 35 Shastras…",
                                            style = MaterialTheme.typography.bodySmall,
                                            color = MaterialTheme.colorScheme.onSurface
                                        )
                                    }
                                }
                                is AiReadingUiState.Streaming -> {
                                    Surface(
                                        color = MaterialTheme.colorScheme.surfaceVariant.copy(alpha = 0.7f),
                                        shape = RoundedCornerShape(10.dp),
                                        modifier = Modifier.fillMaxWidth()
                                    ) {
                                        Text(
                                            text = streamConsultationState.partialText,
                                            style = MaterialTheme.typography.bodySmall,
                                            color = MaterialTheme.colorScheme.onSurface,
                                            modifier = Modifier.padding(10.dp)
                                        )
                                    }
                                }
                                is AiReadingUiState.Success -> {
                                    Surface(
                                        color = MaterialTheme.colorScheme.surfaceVariant.copy(alpha = 0.7f),
                                        shape = RoundedCornerShape(10.dp),
                                        modifier = Modifier.fillMaxWidth()
                                    ) {
                                        Text(
                                            text = streamConsultationState.data,
                                            style = MaterialTheme.typography.bodySmall,
                                            color = MaterialTheme.colorScheme.onSurface,
                                            modifier = Modifier.padding(10.dp)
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
            }
            }

            // 4. Instant Search Bar + Compact Accordion Mode Toggle
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.spacedBy(8.dp),
                verticalAlignment = Alignment.CenterVertically
            ) {
                OutlinedTextField(
                    value = searchQuery,
                    onValueChange = {
                        onSearchQueryChange(it)
                        if (it.isNotBlank() && focusedToolId != null) {
                            onSelectFocusedToolId(null)
                        }
                    },
                    placeholder = {
                        Text(
                            text = "Search 64 modules & 35 Shastras (e.g. Career, BTR, Nadi, KP, Tajika, Ratna)…",
                            style = MaterialTheme.typography.bodySmall,
                            maxLines = 1,
                            overflow = TextOverflow.Ellipsis
                        )
                    },
                    leadingIcon = {
                        Icon(
                            imageVector = Icons.Default.Search,
                            contentDescription = "Search Astrological Tools",
                            tint = MaterialTheme.colorScheme.primary,
                            modifier = Modifier.size(18.dp)
                        )
                    },
                    trailingIcon = {
                        if (searchQuery.isNotBlank() || focusedToolId != null) {
                            IconButton(
                                onClick = {
                                    onSearchQueryChange("")
                                    onSelectFocusedToolId(null)
                                }
                            ) {
                                Icon(
                                    imageVector = Icons.Default.Clear,
                                    contentDescription = "Clear Search",
                                    modifier = Modifier.size(18.dp)
                                )
                            }
                        }
                    },
                    singleLine = true,
                    modifier = Modifier
                        .weight(1f)
                        .testTag("specialist_tool_search_input")
                )

                FilterChip(
                    selected = isCompactAccordionMode,
                    onClick = onToggleCompactAccordionMode,
                    leadingIcon = {
                        Icon(
                            imageVector = if (isCompactAccordionMode) Icons.Default.UnfoldMore else Icons.Default.UnfoldLess,
                            contentDescription = null,
                            modifier = Modifier.size(16.dp)
                        )
                    },
                    label = {
                        Text(
                            text = if (isCompactAccordionMode) "Compact" else "Expanded",
                            style = MaterialTheme.typography.labelSmall
                        )
                    },
                    modifier = Modifier.testTag("toggle_compact_accordion_mode")
                )
            }

            // 5. 6 Categorized Domain Sub-Tabs (+ All 28)
            LazyRow(
                horizontalArrangement = Arrangement.spacedBy(8.dp),
                modifier = Modifier.fillMaxWidth()
            ) {
                items(KundaliSectionCategory.entries) { cat ->
                    val selected = selectedCategory == cat && searchQuery.isBlank() && focusedToolId == null
                    FilterChip(
                        selected = selected,
                        onClick = {
                            onSearchQueryChange("")
                            onSelectFocusedToolId(null)
                            onSelectCategory(cat)
                        },
                        label = {
                            Text(
                                text = cat.chipLabel,
                                fontWeight = if (selected) FontWeight.Bold else FontWeight.Medium
                            )
                        },
                        colors = FilterChipDefaults.filterChipColors(
                            selectedContainerColor = MaterialTheme.colorScheme.primary,
                            selectedLabelColor = MaterialTheme.colorScheme.onPrimary
                        ),
                        modifier = Modifier.testTag("category_tab_${cat.name.lowercase()}")
                    )
                }
            }

            // 6. Quick-Jump Tool Pills within the Selected Category (or Search Matches)
            val toolsInView = remember(selectedCategory, searchQuery) {
                if (searchQuery.isNotBlank()) {
                    val q = searchQuery.trim().lowercase()
                    ALL_SPECIALIST_TOOLS.filter {
                        it.title.lowercase().contains(q) ||
                            it.systemBadge.lowercase().contains(q) ||
                            it.summary.lowercase().contains(q) ||
                            it.searchKeywords.lowercase().contains(q)
                    }
                } else if (selectedCategory == KundaliSectionCategory.ALL) {
                    ALL_SPECIALIST_TOOLS
                } else {
                    ALL_SPECIALIST_TOOLS.filter { it.category == selectedCategory }
                }
            }

            if (toolsInView.isNotEmpty()) {
                LazyRow(
                    horizontalArrangement = Arrangement.spacedBy(6.dp),
                    modifier = Modifier.fillMaxWidth()
                ) {
                    if (focusedToolId != null) {
                        item {
                            FilterChip(
                                selected = false,
                                onClick = { onSelectFocusedToolId(null) },
                                label = {
                                    Text(
                                        text = "Show All (${toolsInView.size})",
                                        style = MaterialTheme.typography.labelSmall,
                                        fontWeight = FontWeight.Bold
                                    )
                                }
                            )
                        }
                    }
                    items(toolsInView, key = { it.id }) { tool ->
                        val isToolFocused = focusedToolId == tool.id
                        val numLabel = String.format("#%02d", tool.number)
                        FilterChip(
                            selected = isToolFocused,
                            onClick = {
                                onSelectFocusedToolId(if (isToolFocused) null else tool.id)
                            },
                            label = {
                                Text(
                                    text = "$numLabel ${tool.title.substringBefore(" (")}",
                                    style = MaterialTheme.typography.labelSmall
                                )
                            },
                            colors = FilterChipDefaults.filterChipColors(
                                selectedContainerColor = MaterialTheme.colorScheme.secondaryContainer,
                                selectedLabelColor = MaterialTheme.colorScheme.onSecondaryContainer
                            ),
                            modifier = Modifier.testTag("quick_jump_tool_${tool.id}")
                        )
                    }
                }
            }

            Text(
                text = if (focusedToolId != null) {
                    val focused = ALL_SPECIALIST_TOOLS.firstOrNull { it.id == focusedToolId }
                    val numStr = focused?.let { String.format("#%02d", it.number) } ?: ""
                    "Focused Module: $numStr ${focused?.title ?: ""} — ${focused?.summary ?: ""} (Tap chip again to show all in category)"
                } else if (searchQuery.isNotBlank()) {
                    "Showing ${toolsInView.size} matching specialist modules for \"$searchQuery\""
                } else {
                    "${selectedCategory.pillarCode} • ${selectedCategory.subtitle} • Terminology: ${terminologyMode.label}"
                },
                style = MaterialTheme.typography.bodySmall,
                color = MaterialTheme.colorScheme.onSurfaceVariant
            )
        }
    }
}

/**
 * Distinct, high-contrast section group header banner for each of the 7 Astrological Pillars (#01–#29)
 * so users scanning the Kundali workspace immediately see how all 29 modules are grouped.
 */
@Composable
fun PillarSectionGroupBanner(
    category: KundaliSectionCategory,
    isFilteredToThisCategory: Boolean,
    onSelectOrResetCategory: () -> Unit,
    modifier: Modifier = Modifier
) {
    Surface(
        color = MaterialTheme.colorScheme.surfaceVariant.copy(alpha = 0.92f),
        shape = RoundedCornerShape(16.dp),
        modifier = modifier
            .border(
                width = 1.2.dp,
                brush = Brush.horizontalGradient(
                    colors = listOf(
                        MaterialTheme.colorScheme.primary.copy(alpha = 0.85f),
                        MaterialTheme.colorScheme.secondary.copy(alpha = 0.55f)
                    )
                ),
                shape = RoundedCornerShape(16.dp)
            )
            .testTag("pillar_group_banner_${category.name.lowercase()}")
    ) {
        Row(
            modifier = Modifier
                .fillMaxWidth()
                .padding(horizontal = 14.dp, vertical = 10.dp),
            horizontalArrangement = Arrangement.SpaceBetween,
            verticalAlignment = Alignment.CenterVertically
        ) {
            Column(
                modifier = Modifier.weight(1f),
                verticalArrangement = Arrangement.spacedBy(2.dp)
            ) {
                Row(
                    verticalAlignment = Alignment.CenterVertically,
                    horizontalArrangement = Arrangement.spacedBy(8.dp)
                ) {
                    Surface(
                        color = MaterialTheme.colorScheme.primary,
                        shape = RoundedCornerShape(6.dp)
                    ) {
                        Text(
                            text = category.pillarCode,
                            fontFamily = JetBrainsMonoFontFamily,
                            style = MaterialTheme.typography.labelSmall,
                            fontWeight = FontWeight.Bold,
                            color = MaterialTheme.colorScheme.onPrimary,
                            modifier = Modifier.padding(horizontal = 8.dp, vertical = 2.dp)
                        )
                    }
                    Text(
                        text = "${category.cardCountBadge} Modules",
                        fontFamily = JetBrainsMonoFontFamily,
                        style = MaterialTheme.typography.labelSmall,
                        color = MaterialTheme.colorScheme.secondary
                    )
                }
                Text(
                    text = category.shortTitle,
                    style = MaterialTheme.typography.titleSmall,
                    fontWeight = FontWeight.Bold,
                    color = MaterialTheme.colorScheme.primary
                )
                Text(
                    text = category.subtitle,
                    style = MaterialTheme.typography.labelSmall,
                    color = MaterialTheme.colorScheme.onSurfaceVariant,
                    maxLines = 2,
                    overflow = TextOverflow.Ellipsis
                )
            }

            Spacer(modifier = Modifier.width(8.dp))

            Surface(
                color = if (isFilteredToThisCategory) {
                    MaterialTheme.colorScheme.secondaryContainer
                } else {
                    MaterialTheme.colorScheme.surface
                },
                shape = RoundedCornerShape(50),
                modifier = Modifier
                    .border(
                        1.dp,
                        MaterialTheme.colorScheme.primary.copy(alpha = 0.5f),
                        RoundedCornerShape(50)
                    )
                    .clickable(onClick = onSelectOrResetCategory)
            ) {
                Text(
                    text = if (isFilteredToThisCategory) "Show All 64" else "Focus Pillar",
                    style = MaterialTheme.typography.labelSmall,
                    fontWeight = FontWeight.Bold,
                    color = if (isFilteredToThisCategory) {
                        MaterialTheme.colorScheme.onSecondaryContainer
                    } else {
                        MaterialTheme.colorScheme.primary
                    },
                    modifier = Modifier.padding(horizontal = 10.dp, vertical = 6.dp)
                )
            }
        }
    }
}

/**
 * Top-level stage banner used to separate the primary workflow stages on KundaliScreen and AiJyotishScreen.
 */
@Composable
fun WorkspaceStageHeaderBanner(
    stageBadge: String,
    title: String,
    subtitle: String,
    modifier: Modifier = Modifier
) {
    Surface(
        color = MaterialTheme.colorScheme.surface.copy(alpha = 0.90f),
        shape = RoundedCornerShape(14.dp),
        modifier = modifier
            .border(
                width = 1.dp,
                color = MaterialTheme.colorScheme.primary.copy(alpha = 0.45f),
                shape = RoundedCornerShape(14.dp)
            )
    ) {
        Row(
            modifier = Modifier
                .fillMaxWidth()
                .padding(horizontal = 12.dp, vertical = 8.dp),
            verticalAlignment = Alignment.CenterVertically,
            horizontalArrangement = Arrangement.spacedBy(10.dp)
        ) {
            Surface(
                color = MaterialTheme.colorScheme.primaryContainer,
                shape = RoundedCornerShape(8.dp)
            ) {
                Text(
                    text = stageBadge,
                    fontFamily = JetBrainsMonoFontFamily,
                    style = MaterialTheme.typography.labelSmall,
                    fontWeight = FontWeight.Bold,
                    color = MaterialTheme.colorScheme.onPrimaryContainer,
                    modifier = Modifier.padding(horizontal = 8.dp, vertical = 4.dp)
                )
            }
            Column(modifier = Modifier.weight(1f)) {
                Text(
                    text = title,
                    style = MaterialTheme.typography.labelLarge,
                    fontWeight = FontWeight.Bold,
                    color = MaterialTheme.colorScheme.primary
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

@Composable
private fun ExecutiveSnapshotTile(
    label: String,
    value: String,
    subValue: String,
    modifier: Modifier = Modifier
) {
    Surface(
        color = MaterialTheme.colorScheme.surface.copy(alpha = 0.88f),
        shape = RoundedCornerShape(12.dp),
        modifier = modifier.border(
            1.dp,
            MaterialTheme.colorScheme.outline.copy(alpha = 0.28f),
            RoundedCornerShape(12.dp)
        )
    ) {
        Column(
            modifier = Modifier.padding(horizontal = 10.dp, vertical = 8.dp),
            verticalArrangement = Arrangement.spacedBy(2.dp)
        ) {
            Text(
                text = label,
                style = MaterialTheme.typography.labelSmall,
                color = MaterialTheme.colorScheme.onSurfaceVariant,
                maxLines = 1,
                overflow = TextOverflow.Ellipsis
            )
            Text(
                text = value,
                style = MaterialTheme.typography.labelLarge,
                fontWeight = FontWeight.Bold,
                color = MaterialTheme.colorScheme.primary,
                maxLines = 1,
                overflow = TextOverflow.Ellipsis
            )
            Text(
                text = subValue,
                fontFamily = JetBrainsMonoFontFamily,
                style = MaterialTheme.typography.labelSmall,
                color = MaterialTheme.colorScheme.secondary,
                maxLines = 1,
                overflow = TextOverflow.Ellipsis
            )
        }
    }
}

fun pillarAccentColor(category: KundaliSectionCategory): Color {
    return when (category) {
        KundaliSectionCategory.ESSENTIAL_OVERVIEW -> Color(0xFFD4AF37)    // Solar Gold
        KundaliSectionCategory.PREDICTIVE_HORIZONS -> Color(0xFF38BDF8)   // Celestial Cyan
        KundaliSectionCategory.CORE_NATAL -> Color(0xFF2DD4BF)            // Sacred Jade
        KundaliSectionCategory.DASHA_TIMING -> Color(0xFFFF6B35)          // Dawn Saffron
        KundaliSectionCategory.KP_JAIMINI -> Color(0xFFA855F7)            // Mystic Amethyst
        KundaliSectionCategory.GLOBAL_WESTERN -> Color(0xFFF472B6)        // Astral Rose
        KundaliSectionCategory.TRANSITS_SYNASTRY -> Color(0xFFF59E0B)     // Temple Amber
        KundaliSectionCategory.ALL -> Color(0xFFD4AF37)
    }
}

/**
 * Luminous Royal Vedic Observatory hero card featuring custom astronomical/manuscript artwork,
 * animated rotating golden ecliptic rings, and live metric pills for visual wow-factor.
 */
@OptIn(ExperimentalLayoutApi::class)
@Composable
fun CosmicObservatoryHeroCard(
    @DrawableRes drawableRes: Int,
    badgeText: String,
    title: String,
    subtitle: String,
    metricPills: List<Pair<String, String>>,
    modifier: Modifier = Modifier,
    accentColor: Color = MaterialTheme.colorScheme.primary,
    actionLabel: String? = null,
    onActionClick: (() -> Unit)? = null
) {
    val infiniteTransition = rememberInfiniteTransition(label = "hero_orbital_spin")
    val ringRotation by infiniteTransition.animateFloat(
        initialValue = 0f,
        targetValue = 360f,
        animationSpec = infiniteRepeatable(
            animation = tween(durationMillis = 32000, easing = LinearEasing),
            repeatMode = RepeatMode.Restart
        ),
        label = "hero_ring_deg"
    )
    val pulseGlow by infiniteTransition.animateFloat(
        initialValue = 0.45f,
        targetValue = 0.90f,
        animationSpec = infiniteRepeatable(
            animation = tween(durationMillis = 2600, easing = FastOutSlowInEasing),
            repeatMode = RepeatMode.Reverse
        ),
        label = "hero_glow_alpha"
    )

    Card(
        modifier = modifier
            .shadow(
                elevation = 16.dp,
                shape = RoundedCornerShape(22.dp),
                ambientColor = accentColor.copy(alpha = 0.45f),
                spotColor = accentColor.copy(alpha = 0.45f)
            )
            .border(
                width = 1.2.dp,
                brush = Brush.linearGradient(
                    colors = listOf(
                        accentColor.copy(alpha = 0.85f),
                        Color(0xFF38BDF8).copy(alpha = 0.45f),
                        accentColor.copy(alpha = 0.75f)
                    )
                ),
                shape = RoundedCornerShape(22.dp)
            ),
        shape = RoundedCornerShape(22.dp),
        colors = CardDefaults.cardColors(containerColor = Color(0xFF0B0F19))
    ) {
        Box(modifier = Modifier.fillMaxWidth()) {
            // 1. Background Observatory Artwork
            Image(
                painter = painterResource(id = drawableRes),
                contentDescription = title,
                contentScale = ContentScale.Crop,
                modifier = Modifier
                    .matchParentSize()
            )

            // 2. Deep Indigo/Obsidian Readability Gradient Scrim
            Box(
                modifier = Modifier
                    .matchParentSize()
                    .background(
                        Brush.verticalGradient(
                            colors = listOf(
                                Color(0xFF0B0F19).copy(alpha = 0.55f),
                                Color(0xFF0E1525).copy(alpha = 0.80f),
                                Color(0xFF090D16).copy(alpha = 0.96f)
                            )
                        )
                    )
            )

            // 3. Subtle Animated Celestial Astrolabe Ring in Top-Right Corner
            Canvas(
                modifier = Modifier
                    .align(Alignment.TopEnd)
                    .size(132.dp)
                    .padding(6.dp)
            ) {
                val center = Offset(size.width * 0.68f, size.height * 0.34f)
                val radius = size.minDimension * 0.42f
                drawCircle(
                    brush = Brush.radialGradient(
                        colors = listOf(
                            accentColor.copy(alpha = 0.24f * pulseGlow),
                            Color.Transparent
                        ),
                        center = center,
                        radius = radius * 1.4f
                    ),
                    radius = radius * 1.4f,
                    center = center
                )
                rotate(degrees = ringRotation, pivot = center) {
                    drawCircle(
                        color = accentColor.copy(alpha = 0.52f),
                        radius = radius,
                        center = center,
                        style = Stroke(
                            width = 1.6f,
                            pathEffect = PathEffect.dashPathEffect(floatArrayOf(10f, 8f), 0f)
                        )
                    )
                }
                rotate(degrees = -ringRotation * 0.6f, pivot = center) {
                    drawCircle(
                        color = Color(0xFF38BDF8).copy(alpha = 0.42f),
                        radius = radius * 0.72f,
                        center = center,
                        style = Stroke(
                            width = 1.2f,
                            pathEffect = PathEffect.dashPathEffect(floatArrayOf(6f, 10f), 0f)
                        )
                    )
                }
            }

            // 4. Foreground Crisp Headings & Luminous Metric Pills
            Column(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(16.dp),
                verticalArrangement = Arrangement.spacedBy(10.dp)
            ) {
                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.SpaceBetween,
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    Surface(
                        color = accentColor.copy(alpha = 0.22f),
                        shape = RoundedCornerShape(50),
                        modifier = Modifier.border(
                            1.dp,
                            accentColor.copy(alpha = 0.65f),
                            RoundedCornerShape(50)
                        )
                    ) {
                        Text(
                            text = badgeText,
                            fontFamily = JetBrainsMonoFontFamily,
                            style = MaterialTheme.typography.labelSmall,
                            fontWeight = FontWeight.Bold,
                            color = Color(0xFFFFF3C4),
                            modifier = Modifier.padding(horizontal = 10.dp, vertical = 4.dp)
                        )
                    }

                    if (actionLabel != null && onActionClick != null) {
                        Surface(
                            color = accentColor,
                            shape = RoundedCornerShape(50),
                            modifier = Modifier.clickable(onClick = onActionClick)
                        ) {
                            Text(
                                text = actionLabel,
                                style = MaterialTheme.typography.labelSmall,
                                fontWeight = FontWeight.Bold,
                                color = Color(0xFF0B0F19),
                                modifier = Modifier.padding(horizontal = 12.dp, vertical = 5.dp)
                            )
                        }
                    }
                }

                Column(verticalArrangement = Arrangement.spacedBy(3.dp)) {
                    Text(
                        text = title,
                        style = MaterialTheme.typography.titleLarge,
                        fontWeight = FontWeight.Bold,
                        color = Color(0xFFF9FAFB)
                    )
                    Text(
                        text = subtitle,
                        style = MaterialTheme.typography.bodySmall,
                        color = Color(0xFFD1D5DB),
                        maxLines = 2,
                        overflow = TextOverflow.Ellipsis
                    )
                }

                if (metricPills.isNotEmpty()) {
                    FlowRow(
                        modifier = Modifier.fillMaxWidth(),
                        horizontalArrangement = Arrangement.spacedBy(8.dp),
                        verticalArrangement = Arrangement.spacedBy(6.dp)
                    ) {
                        metricPills.forEach { (label, value) ->
                            Surface(
                                color = Color(0xFF111827).copy(alpha = 0.86f),
                                shape = RoundedCornerShape(10.dp),
                                modifier = Modifier.border(
                                    0.9.dp,
                                    accentColor.copy(alpha = 0.40f),
                                    RoundedCornerShape(10.dp)
                                )
                            ) {
                                Column(
                                    modifier = Modifier.padding(horizontal = 10.dp, vertical = 6.dp),
                                    verticalArrangement = Arrangement.spacedBy(1.dp)
                                ) {
                                    Text(
                                        text = label.uppercase(),
                                        fontFamily = JetBrainsMonoFontFamily,
                                        style = MaterialTheme.typography.labelSmall,
                                        color = accentColor,
                                        maxLines = 1
                                    )
                                    Text(
                                        text = value,
                                        style = MaterialTheme.typography.labelMedium,
                                        fontWeight = FontWeight.Bold,
                                        color = Color(0xFFF3F4F6),
                                        maxLines = 1,
                                        overflow = TextOverflow.Ellipsis
                                    )
                                }
                            }
                        }
                    }
                }
            }
        }
    }
}

/**
 * Wraps each specialist astrological module card in a crisp HEADING-FIRST interactive card:
 * - Collapsed (Default): Shows ONLY Pillar accent stripe + Module #XX Pill + Bold Heading +
 *   compact "Tap for full reading" cue + quick Shastra / Ask AI chips & animated chevron.
 * - Tapped (Expanded): Smoothly reveals Summary, Layer 1 Synthesis Banner, Governing Granthas,
 *   and full interactive module visualization.
 */
@Composable
fun SpecialistModuleCollapsibleWrapper(
    toolId: String,
    isCompactMode: Boolean,
    onAskGoogleAi: ((toolTitle: String, prompt: String) -> Unit)? = null,
    parsed: ParsedHoroscope? = null,
    modifier: Modifier = Modifier,
    content: @Composable () -> Unit
) {
    val terminologyMode = LocalTerminologyMode.current
    val meta = remember(toolId) { ALL_SPECIALIST_TOOLS.firstOrNull { it.id == toolId } }
    var isExpanded by rememberSaveable(toolId, isCompactMode) { mutableStateOf(!isCompactMode) }
    val layerOneReading = remember(toolId, parsed, terminologyMode) {
        parsed?.let { DeterministicLayerOneSynthesizer.buildModuleLayerOneReading(toolId, it, terminologyMode) }
    }
    val shastraCitation = remember(toolId, parsed) {
        if (parsed != null && (meta?.number ?: 99) <= 29) {
            ShastraRuleAndPredictionEngine.getModuleShastraCitation(toolId, parsed)
        } else null
    }
    var showShastraRulePanel by rememberSaveable(toolId) { mutableStateOf(false) }
    var selectedShastraLang by rememberSaveable(toolId) { mutableStateOf("ALL") }

    val pillarColor = meta?.let { pillarAccentColor(it.category) } ?: MaterialTheme.colorScheme.primary
    val chevronRotation by animateFloatAsState(
        targetValue = if (isExpanded) 180f else 0f,
        animationSpec = spring(stiffness = Spring.StiffnessMediumLow),
        label = "module_chevron_rot"
    )

    Column(
        modifier = modifier.animateContentSize(
            animationSpec = spring(
                dampingRatio = Spring.DampingRatioNoBouncy,
                stiffness = Spring.StiffnessMediumLow
            )
        ),
        verticalArrangement = Arrangement.spacedBy(8.dp)
    ) {
        if (meta != null) {
            val formattedNum = String.format("#%02d", meta.number)
            Surface(
                color = if (isExpanded) {
                    MaterialTheme.colorScheme.surface.copy(alpha = 0.96f)
                } else {
                    MaterialTheme.colorScheme.surfaceVariant.copy(alpha = 0.72f)
                },
                shape = RoundedCornerShape(16.dp),
                modifier = Modifier
                    .fillMaxWidth()
                    .shadow(
                        elevation = if (isExpanded) 8.dp else 2.dp,
                        shape = RoundedCornerShape(16.dp),
                        ambientColor = pillarColor.copy(alpha = 0.35f)
                    )
                    .border(
                        width = if (isExpanded) 1.3.dp else 1.dp,
                        brush = Brush.horizontalGradient(
                            colors = listOf(
                                pillarColor.copy(alpha = if (isExpanded) 0.78f else 0.42f),
                                MaterialTheme.colorScheme.outline.copy(alpha = 0.25f)
                            )
                        ),
                        shape = RoundedCornerShape(16.dp)
                    )
                    .clickable { isExpanded = !isExpanded }
                    .testTag("module_header_${meta.id}")
            ) {
                Column(modifier = Modifier.fillMaxWidth()) {
                    Row(
                        modifier = Modifier
                            .fillMaxWidth()
                            .height(IntrinsicSize.Min)
                    ) {
                        // Luminous Pillar Left Accent Stripe
                        Box(
                            modifier = Modifier
                                .width(4.dp)
                                .fillMaxHeight()
                                .background(
                                    Brush.verticalGradient(
                                        colors = listOf(
                                            pillarColor,
                                            pillarColor.copy(alpha = 0.35f)
                                        )
                                    )
                                )
                        )

                        Column(
                            modifier = Modifier
                                .weight(1f)
                                .padding(horizontal = 12.dp, vertical = 10.dp),
                            verticalArrangement = Arrangement.spacedBy(8.dp)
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
                                    Surface(
                                        color = pillarColor.copy(alpha = 0.18f),
                                        shape = RoundedCornerShape(9.dp),
                                        modifier = Modifier.border(
                                            1.dp,
                                            pillarColor.copy(alpha = 0.55f),
                                            RoundedCornerShape(9.dp)
                                        )
                                    ) {
                                        Text(
                                            text = formattedNum,
                                            fontFamily = JetBrainsMonoFontFamily,
                                            style = MaterialTheme.typography.labelSmall,
                                            fontWeight = FontWeight.ExtraBold,
                                            color = pillarColor,
                                            modifier = Modifier.padding(horizontal = 8.dp, vertical = 4.dp)
                                        )
                                    }
                                    Column(modifier = Modifier.weight(1f)) {
                                        Text(
                                            text = meta.title,
                                            style = MaterialTheme.typography.titleSmall,
                                            fontWeight = FontWeight.Bold,
                                            color = MaterialTheme.colorScheme.onSurface,
                                            maxLines = if (isExpanded) 2 else 1,
                                            overflow = TextOverflow.Ellipsis
                                        )
                                        Row(
                                            verticalAlignment = Alignment.CenterVertically,
                                            horizontalArrangement = Arrangement.spacedBy(6.dp)
                                        ) {
                                            Text(
                                                text = meta.systemBadge,
                                                fontFamily = JetBrainsMonoFontFamily,
                                                style = MaterialTheme.typography.labelSmall,
                                                color = pillarColor,
                                                maxLines = 1
                                            )
                                            if (!isExpanded) {
                                                Text(
                                                    text = "• Tap to view details",
                                                    style = MaterialTheme.typography.labelSmall,
                                                    color = MaterialTheme.colorScheme.onSurfaceVariant,
                                                    maxLines = 1,
                                                    overflow = TextOverflow.Ellipsis
                                                )
                                            }
                                        }
                                    }
                                }

                                Row(
                                    verticalAlignment = Alignment.CenterVertically,
                                    horizontalArrangement = Arrangement.spacedBy(4.dp)
                                ) {
                                    if (shastraCitation != null) {
                                        Surface(
                                            color = if (showShastraRulePanel) {
                                                MaterialTheme.colorScheme.primary
                                            } else {
                                                MaterialTheme.colorScheme.tertiaryContainer.copy(alpha = 0.85f)
                                            },
                                            shape = RoundedCornerShape(50),
                                            modifier = Modifier
                                                .clickable { showShastraRulePanel = !showShastraRulePanel }
                                                .testTag("shastra_rule_toggle_${meta.id}")
                                        ) {
                                            Text(
                                                text = "शास्त्र",
                                                style = MaterialTheme.typography.labelSmall,
                                                fontWeight = FontWeight.Bold,
                                                color = if (showShastraRulePanel) {
                                                    MaterialTheme.colorScheme.onPrimary
                                                } else {
                                                    MaterialTheme.colorScheme.onTertiaryContainer
                                                },
                                                modifier = Modifier.padding(horizontal = 8.dp, vertical = 4.dp)
                                            )
                                        }
                                    }

                                    if (onAskGoogleAi != null) {
                                        Surface(
                                            color = MaterialTheme.colorScheme.secondaryContainer,
                                            shape = RoundedCornerShape(50),
                                            modifier = Modifier
                                                .clickable {
                                                    onAskGoogleAi(meta.title, meta.aiPrompt)
                                                }
                                                .testTag("ask_ai_module_${meta.id}")
                                        ) {
                                            Row(
                                                modifier = Modifier.padding(horizontal = 8.dp, vertical = 4.dp),
                                                verticalAlignment = Alignment.CenterVertically,
                                                horizontalArrangement = Arrangement.spacedBy(3.dp)
                                            ) {
                                                Icon(
                                                    imageVector = Icons.Default.AutoAwesome,
                                                    contentDescription = "Ask Google AI",
                                                    tint = MaterialTheme.colorScheme.onSecondaryContainer,
                                                    modifier = Modifier.size(12.dp)
                                                )
                                                Text(
                                                    text = "AI",
                                                    style = MaterialTheme.typography.labelSmall,
                                                    fontWeight = FontWeight.Bold,
                                                    color = MaterialTheme.colorScheme.onSecondaryContainer
                                                )
                                            }
                                        }
                                    }

                                    Icon(
                                        imageVector = Icons.Default.ExpandMore,
                                        contentDescription = if (isExpanded) "Collapse section" else "Expand section",
                                        tint = pillarColor,
                                        modifier = Modifier
                                            .size(22.dp)
                                            .rotate(chevronRotation)
                                    )
                                }
                            }

                            // Explanatory Summary + Layer 1 Deterministic Synthesis appear ONLY when expanded!
                            AnimatedVisibility(
                                visible = isExpanded,
                                enter = expandVertically() + fadeIn(),
                                exit = shrinkVertically() + fadeOut()
                            ) {
                                Column(verticalArrangement = Arrangement.spacedBy(8.dp)) {
                                    Text(
                                        text = meta.summary,
                                        style = MaterialTheme.typography.bodySmall,
                                        color = MaterialTheme.colorScheme.onSurfaceVariant
                                    )

                                    if (!layerOneReading.isNullOrBlank()) {
                                        Surface(
                                            color = MaterialTheme.colorScheme.surfaceVariant.copy(alpha = 0.65f),
                                            shape = RoundedCornerShape(10.dp),
                                            modifier = Modifier
                                                .fillMaxWidth()
                                                .border(
                                                    0.8.dp,
                                                    pillarColor.copy(alpha = 0.28f),
                                                    RoundedCornerShape(10.dp)
                                                )
                                        ) {
                                            Column(
                                                modifier = Modifier.padding(horizontal = 10.dp, vertical = 8.dp),
                                                verticalArrangement = Arrangement.spacedBy(4.dp)
                                            ) {
                                                Text(
                                                    text = layerOneReading,
                                                    style = MaterialTheme.typography.labelSmall,
                                                    color = MaterialTheme.colorScheme.onSurface
                                                )
                                                if (shastraCitation != null) {
                                                    Text(
                                                        text = "Governing Granthas: ${shastraCitation.granthaBadges.joinToString(" • ")}",
                                                        style = MaterialTheme.typography.labelSmall,
                                                        fontWeight = FontWeight.SemiBold,
                                                        color = pillarColor
                                                    )
                                                }
                                            }
                                        }
                                    }
                                }
                            }

                            // Interactive Canonical Shastra Rule Engine & Trilingual Sutra Panel (संस्कृत • हिन्दी • English)
                            AnimatedVisibility(
                                visible = showShastraRulePanel && shastraCitation != null,
                                enter = expandVertically() + fadeIn(),
                                exit = shrinkVertically() + fadeOut()
                            ) {
                                if (shastraCitation != null) {
                                    ModuleCanonicalShastraCitationPanel(
                                        citation = shastraCitation,
                                        selectedLang = selectedShastraLang,
                                        onSelectLang = { selectedShastraLang = it }
                                    )
                                }
                            }
                        }
                    }
                }
            }
        }

        AnimatedVisibility(
            visible = isExpanded,
            enter = expandVertically() + fadeIn(),
            exit = shrinkVertically() + fadeOut()
        ) {
            content()
        }
    }
}

@Composable
private fun ModuleCanonicalShastraCitationPanel(
    citation: ModuleShastraCitation,
    selectedLang: String,
    onSelectLang: (String) -> Unit
) {
    Surface(
        color = MaterialTheme.colorScheme.surface,
        shape = RoundedCornerShape(12.dp),
        modifier = Modifier
            .fillMaxWidth()
            .border(
                1.dp,
                MaterialTheme.colorScheme.primary.copy(alpha = 0.5f),
                RoundedCornerShape(12.dp)
            )
    ) {
        Column(
            modifier = Modifier.padding(10.dp),
            verticalArrangement = Arrangement.spacedBy(6.dp)
        ) {
            Text(
                text = "✦ Canonical Shastra Rule & Prediction Engine: ${citation.primaryGranthaTitle}",
                style = MaterialTheme.typography.labelMedium,
                fontWeight = FontWeight.Bold,
                color = MaterialTheme.colorScheme.primary
            )
            Text(
                text = "Ref: ${citation.chapterAndVerseRef} • Executed Rule: ${citation.executedRuleFormula}",
                fontFamily = JetBrainsMonoFontFamily,
                style = MaterialTheme.typography.labelSmall,
                color = MaterialTheme.colorScheme.onSurfaceVariant
            )

            Row(
                horizontalArrangement = Arrangement.spacedBy(6.dp),
                modifier = Modifier.fillMaxWidth()
            ) {
                listOf(
                    "ALL" to "All 3 (त्रिभाषी)",
                    "SA" to "संस्कृत",
                    "HI" to "हिन्दी",
                    "EN" to "English"
                ).forEach { (code, label) ->
                    val isSelected = selectedLang == code
                    Surface(
                        color = if (isSelected) MaterialTheme.colorScheme.primary else MaterialTheme.colorScheme.surfaceVariant,
                        shape = RoundedCornerShape(50),
                        modifier = Modifier.clickable { onSelectLang(code) }
                    ) {
                        Text(
                            text = label,
                            style = MaterialTheme.typography.labelSmall,
                            fontWeight = if (isSelected) FontWeight.Bold else FontWeight.Normal,
                            color = if (isSelected) MaterialTheme.colorScheme.onPrimary else MaterialTheme.colorScheme.onSurfaceVariant,
                            modifier = Modifier.padding(horizontal = 8.dp, vertical = 3.dp)
                        )
                    }
                }
            }

            if (selectedLang == "ALL" || selectedLang == "SA") {
                Surface(
                    color = MaterialTheme.colorScheme.primaryContainer.copy(alpha = 0.35f),
                    shape = RoundedCornerShape(8.dp),
                    modifier = Modifier.fillMaxWidth()
                ) {
                    Column(modifier = Modifier.padding(8.dp), verticalArrangement = Arrangement.spacedBy(2.dp)) {
                        Text(
                            text = "संस्कृत मूल श्लोक (Sanskrit Sutra): ${citation.sanskritShloka}",
                            style = MaterialTheme.typography.labelSmall,
                            fontWeight = FontWeight.Bold,
                            color = MaterialTheme.colorScheme.primary
                        )
                        Text(
                            text = "IAST: ${citation.iastTransliteration}",
                            style = MaterialTheme.typography.labelSmall,
                            color = MaterialTheme.colorScheme.onSurfaceVariant
                        )
                    }
                }
            }

            if (selectedLang == "ALL" || selectedLang == "HI") {
                Text(
                    text = "हिन्दी भावार्थ एवं फलादेश: ${citation.hindiBhavartha}",
                    style = MaterialTheme.typography.labelSmall,
                    color = MaterialTheme.colorScheme.onSurface
                )
            }

            if (selectedLang == "ALL" || selectedLang == "EN") {
                Text(
                    text = "English Canonical Prediction: ${citation.englishPrediction}",
                    style = MaterialTheme.typography.labelSmall,
                    color = MaterialTheme.colorScheme.secondary
                )
            }
        }
    }
}

private enum class LayerOneSynthesisTab(val label: String) {
    ALL("All 11 Sections"),
    IDENTITY_SOUL("1. Identity, Moon & Soul"),
    CAREER_WEALTH_LOVE("2. Career, Wealth & Marriage"),
    YOGAS_HEALTH("3. Yogas, Doshas & Nadi"),
    DASHA_REMEDIES("4. Dashas & Upayas")
}

/**
 * Renders the complete 11-Part Multi-System Synthesis directly in Layer 1 on the Kundli Screen
 * (zero network wait, 100% deterministic & offline-capable) combining Parashari, BNN Nadi, KP Cusps,
 * Jaimini Karakas, BTR, Sudarshana, Panchapakshi, Kota Chakra, Hellenistic Lots, and 90° Cosmobiology.
 */
@Composable
fun LayerOneMultiSystemSynthesisCard(
    parsed: ParsedHoroscope,
    nativeName: String,
    onAskGoogleAi: ((String, String) -> Unit)? = null,
    onOpenFullAiScreen: (() -> Unit)? = null,
    modifier: Modifier = Modifier
) {
    val terminologyMode = LocalTerminologyMode.current
    val reading = remember(parsed, nativeName, terminologyMode) {
        DeterministicLayerOneSynthesizer.buildLayerOneSynthesis(parsed, nativeName, terminologyMode)
    }
    var selectedTab by rememberSaveable { mutableStateOf(LayerOneSynthesisTab.IDENTITY_SOUL) }

    Card(
        modifier = modifier
            .border(
                width = 1.2.dp,
                brush = Brush.horizontalGradient(
                    colors = listOf(
                        MaterialTheme.colorScheme.primary,
                        MaterialTheme.colorScheme.secondary
                    )
                ),
                shape = RoundedCornerShape(20.dp)
            )
            .testTag("layer_one_eleven_part_synthesis_card"),
        shape = RoundedCornerShape(20.dp),
        colors = CardDefaults.cardColors(
            containerColor = MaterialTheme.colorScheme.surfaceVariant.copy(alpha = 0.94f)
        )
    ) {
        Column(
            modifier = Modifier.padding(16.dp),
            verticalArrangement = Arrangement.spacedBy(12.dp)
        ) {
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.SpaceBetween,
                verticalAlignment = Alignment.CenterVertically
            ) {
                Column(modifier = Modifier.weight(1f)) {
                    Row(
                        verticalAlignment = Alignment.CenterVertically,
                        horizontalArrangement = Arrangement.spacedBy(6.dp)
                    ) {
                        Surface(
                            color = MaterialTheme.colorScheme.primaryContainer,
                            shape = RoundedCornerShape(6.dp)
                        ) {
                            Text(
                                text = "LAYER 1 + 2 UNIFIED",
                                fontFamily = JetBrainsMonoFontFamily,
                                style = MaterialTheme.typography.labelSmall,
                                fontWeight = FontWeight.Bold,
                                color = MaterialTheme.colorScheme.onPrimaryContainer,
                                modifier = Modifier.padding(horizontal = 6.dp, vertical = 2.dp)
                            )
                        }
                        Text(
                            text = "Instant 11-Part Multi-System Synthesis",
                            style = MaterialTheme.typography.titleMedium,
                            fontWeight = FontWeight.Bold,
                            color = MaterialTheme.colorScheme.primary
                        )
                    }
                    Spacer(modifier = Modifier.height(2.dp))
                    Text(
                        text = reading.headline,
                        style = MaterialTheme.typography.labelSmall,
                        color = MaterialTheme.colorScheme.onSurfaceVariant
                    )
                }

                if (onOpenFullAiScreen != null) {
                    OutlinedButton(
                        onClick = onOpenFullAiScreen,
                        contentPadding = PaddingValues(horizontal = 10.dp, vertical = 4.dp),
                        modifier = Modifier.height(32.dp)
                    ) {
                        Icon(
                            imageVector = Icons.Default.AutoAwesome,
                            contentDescription = null,
                            modifier = Modifier.size(14.dp)
                        )
                        Spacer(modifier = Modifier.width(4.dp))
                        Text("Gemini AI", style = MaterialTheme.typography.labelSmall)
                    }
                }
            }

            LazyRow(
                horizontalArrangement = Arrangement.spacedBy(6.dp),
                modifier = Modifier.fillMaxWidth()
            ) {
                items(LayerOneSynthesisTab.entries) { tab ->
                    val isSelected = selectedTab == tab
                    FilterChip(
                        selected = isSelected,
                        onClick = { selectedTab = tab },
                        label = {
                            Text(
                                text = tab.label,
                                style = MaterialTheme.typography.labelSmall,
                                fontWeight = if (isSelected) FontWeight.Bold else FontWeight.Normal
                            )
                        },
                        colors = FilterChipDefaults.filterChipColors(
                            selectedContainerColor = MaterialTheme.colorScheme.primary,
                            selectedLabelColor = MaterialTheme.colorScheme.onPrimary
                        )
                    )
                }
            }

            val showIdentity = selectedTab == LayerOneSynthesisTab.ALL ||
                selectedTab == LayerOneSynthesisTab.IDENTITY_SOUL
            val showCareerWealthLove = selectedTab == LayerOneSynthesisTab.ALL ||
                selectedTab == LayerOneSynthesisTab.CAREER_WEALTH_LOVE
            val showYogasHealth = selectedTab == LayerOneSynthesisTab.ALL ||
                selectedTab == LayerOneSynthesisTab.YOGAS_HEALTH
            val showDashaRemedies = selectedTab == LayerOneSynthesisTab.ALL ||
                selectedTab == LayerOneSynthesisTab.DASHA_REMEDIES

            if (showIdentity) {
                LayerOneSynthesisBlock(
                    title = "1. Lagna, Arudha Lagna (AL), BTR & Hellenistic Sect",
                    body = reading.personalityAndLagna,
                    onAskAi = onAskGoogleAi?.let { fn ->
                        {
                            fn(
                                "Lagna, Arudha & BTR Synthesis",
                                "Expand on my Ascendant, Arudha Lagna (AL), Pranapada/Kunda BTR alignment, D-60 deity, and Hellenistic Sect."
                            )
                        }
                    }
                )
                LayerOneSynthesisBlock(
                    title = "2. Moon, Nakshatra, KP Sub-Lord, Siddha Bird & 90° Midpoint",
                    body = reading.moonAndNakshatra,
                    onAskAi = onAskGoogleAi?.let { fn ->
                        {
                            fn(
                                "Moon, Nakshatra & Sun/Moon Midpoint",
                                "Expand on my Chandra Rasi, Janma Nakshatra, KP Moon Sub-Lord, Panchapakshi Birth Bird, and Sun/Moon 90° Midpoint."
                            )
                        }
                    }
                )
                LayerOneSynthesisBlock(
                    title = "3. Atmakaraka, Karakamsa (D-9), Bhrigu Bindu & Fixed Stars",
                    body = reading.soulPurposeAndKarakamsa,
                    onAskAi = onAskGoogleAi?.let { fn ->
                        {
                            fn(
                                "Atmakaraka, Bhrigu Bindu & Fixed Stars",
                                "Expand on my Jaimini Atmakaraka in Karakamsa, Bhrigu Bindu destiny point, dominant Harmonic, and Fixed Star conjunctions."
                            )
                        }
                    }
                )
            }

            if (showCareerWealthLove) {
                LayerOneSynthesisBlock(
                    title = "4. Career, KP 10th Cusp Sub-Lord, BNN Saturn & SAV",
                    body = reading.careerAndDharma,
                    onAskAi = onAskGoogleAi?.let { fn ->
                        {
                            fn(
                                "Career, KP 10th Cusp & BNN Saturn",
                                "Expand on my 10th house career, KP 10th Cusp Sub-Lord, Jaimini Amatyakaraka, and Bhrigu Nandi Nadi Saturn circuit."
                            )
                        }
                    }
                )
                LayerOneSynthesisBlock(
                    title = "5. Wealth, Indu Lagna, KP 2/11 Cusps, BNN Jupiter & Lot of Fortune",
                    body = reading.wealthAndInduLagna,
                    onAskAi = onAskGoogleAi?.let { fn ->
                        {
                            fn(
                                "Wealth, Indu Lagna & BNN Jupiter",
                                "Expand on my wealth creation potential via Indu Lagna, Yogi Point, KP 2nd/11th Cusps, Lot of Fortune, and BNN Jupiter."
                            )
                        }
                    }
                )
                LayerOneSynthesisBlock(
                    title = "6. Marriage, Darakaraka (DK), Upapada (UL), KP 7th Cusp & BNN Venus",
                    body = reading.marriageAndUpapada,
                    onAskAi = onAskGoogleAi?.let { fn ->
                        {
                            fn(
                                "Marriage, Upapada (UL) & BNN Venus",
                                "Expand on my marriage and spouse indicators via 7th house, Darakaraka, Upapada Lagna, KP 7th Cusp, and BNN Venus."
                            )
                        }
                    }
                )
            }

            if (showYogasHealth) {
                LayerOneSynthesisBlock(
                    title = "7. Classical Yogas, Tajika 16-Yogas, Sphuta Drishti & Graha Yuddha",
                    body = reading.yogasAndDoshaAnalysis,
                    onAskAi = onAskGoogleAi?.let { fn ->
                        {
                            fn(
                                "Classical Yogas, Sphuta Drishti & Tajika",
                                "Expand on my active Parashari/Jaimini Yogas, Tajika Ithasala Yogas, Sphuta Drishti Virupa peaks, and Graha Yuddha."
                            )
                        }
                    }
                )
                LayerOneSynthesisBlock(
                    title = "8. Ayurvedic Nadi, Kota Chakra Fortress, 22nd Drekkana & 64th Navamsa",
                    body = reading.healthAndAyurvedaNadi,
                    onAskAi = onAskGoogleAi?.let { fn ->
                        {
                            fn(
                                "Vitality, Kota Chakra & 64th Navamsa",
                                "Expand on my Ayurvedic Nadi constitution, Kota Chakra 4-ring fortress protection, 22nd Drekkana, and 64th Navamsa."
                            )
                        }
                    }
                )
            }

            if (showDashaRemedies) {
                LayerOneSynthesisBlock(
                    title = "9. 4-Level Vimshottari, Kalachakra, Chara Dasha, Profection & Gochara",
                    body = reading.dashaForecast,
                    onAskAi = onAskGoogleAi?.let { fn ->
                        {
                            fn(
                                "Multi-System Dasha & Transit Timing",
                                "Expand on the convergence of my Vimshottari MD/AD/PD, Kalachakra Dasha, Chara Dasha, Annual Profection, and Live Gochara."
                            )
                        }
                    }
                )
                var showSection10 by rememberSaveable { mutableStateOf(false) }
                Surface(
                    color = MaterialTheme.colorScheme.surface,
                    shape = RoundedCornerShape(12.dp),
                    modifier = Modifier
                        .fillMaxWidth()
                        .border(
                            1.dp,
                            MaterialTheme.colorScheme.outline.copy(alpha = 0.25f),
                            RoundedCornerShape(12.dp)
                        )
                        .clickable { showSection10 = !showSection10 }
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
                            Column(modifier = Modifier.weight(1f)) {
                                Text(
                                    text = "10. Classical Vedic Upayas & Panchapakshi Bio-Rhythm Alignment",
                                    style = MaterialTheme.typography.labelLarge,
                                    fontWeight = FontWeight.Bold,
                                    color = MaterialTheme.colorScheme.secondary
                                )
                                if (!showSection10) {
                                    Text(
                                        text = "Tap to read ${reading.auspiciousRemedies.size} personalized remedies",
                                        style = MaterialTheme.typography.labelSmall,
                                        color = MaterialTheme.colorScheme.onSurfaceVariant
                                    )
                                }
                            }
                            Icon(
                                imageVector = if (showSection10) Icons.Default.ExpandLess else Icons.Default.ExpandMore,
                                contentDescription = if (showSection10) "Collapse remedies" else "Expand remedies",
                                tint = MaterialTheme.colorScheme.primary
                            )
                        }
                        AnimatedVisibility(visible = showSection10) {
                            Column(verticalArrangement = Arrangement.spacedBy(6.dp)) {
                                reading.auspiciousRemedies.forEach { remedy ->
                                    Row(
                                        modifier = Modifier.fillMaxWidth(),
                                        horizontalArrangement = Arrangement.spacedBy(8.dp)
                                    ) {
                                        Text(
                                            text = "✦",
                                            color = MaterialTheme.colorScheme.primary,
                                            style = MaterialTheme.typography.bodySmall
                                        )
                                        Text(
                                            text = remedy,
                                            style = MaterialTheme.typography.bodySmall,
                                            color = MaterialTheme.colorScheme.onSurface
                                        )
                                    }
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
private fun LayerOneSynthesisBlock(
    title: String,
    body: String,
    onAskAi: (() -> Unit)? = null
) {
    var isExpanded by rememberSaveable(title) { mutableStateOf(false) }

    Surface(
        color = MaterialTheme.colorScheme.surface,
        shape = RoundedCornerShape(12.dp),
        modifier = Modifier
            .fillMaxWidth()
            .border(
                1.dp,
                if (isExpanded) MaterialTheme.colorScheme.primary.copy(alpha = 0.45f)
                else MaterialTheme.colorScheme.outline.copy(alpha = 0.25f),
                RoundedCornerShape(12.dp)
            )
            .clickable { isExpanded = !isExpanded }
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
                Column(modifier = Modifier.weight(1f)) {
                    Text(
                        text = title,
                        style = MaterialTheme.typography.labelLarge,
                        fontWeight = FontWeight.Bold,
                        color = MaterialTheme.colorScheme.secondary
                    )
                    if (!isExpanded) {
                        Text(
                            text = "Tap heading to read full synthesis",
                            style = MaterialTheme.typography.labelSmall,
                            color = MaterialTheme.colorScheme.onSurfaceVariant
                        )
                    }
                }
                Row(
                    verticalAlignment = Alignment.CenterVertically,
                    horizontalArrangement = Arrangement.spacedBy(6.dp)
                ) {
                    if (onAskAi != null) {
                        Surface(
                            color = MaterialTheme.colorScheme.secondaryContainer,
                            shape = RoundedCornerShape(50),
                            modifier = Modifier.clickable(onClick = onAskAi)
                        ) {
                            Row(
                                modifier = Modifier.padding(horizontal = 8.dp, vertical = 3.dp),
                                verticalAlignment = Alignment.CenterVertically,
                                horizontalArrangement = Arrangement.spacedBy(4.dp)
                            ) {
                                Icon(
                                    imageVector = Icons.Default.AutoAwesome,
                                    contentDescription = "Deepen with Gemini AI",
                                    tint = MaterialTheme.colorScheme.onSecondaryContainer,
                                    modifier = Modifier.size(11.dp)
                                )
                                Text(
                                    text = "Deepen",
                                    style = MaterialTheme.typography.labelSmall,
                                    color = MaterialTheme.colorScheme.onSecondaryContainer
                                )
                            }
                        }
                    }
                    Icon(
                        imageVector = if (isExpanded) Icons.Default.ExpandLess else Icons.Default.ExpandMore,
                        contentDescription = if (isExpanded) "Collapse section" else "Expand section",
                        tint = MaterialTheme.colorScheme.primary,
                        modifier = Modifier.size(20.dp)
                    )
                }
            }
            AnimatedVisibility(visible = isExpanded) {
                Text(
                    text = body,
                    style = MaterialTheme.typography.bodySmall,
                    color = MaterialTheme.colorScheme.onSurface
                )
            }
        }
    }
}
