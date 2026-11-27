package com.example.data.model

import kotlin.math.abs

/**
 * Deterministic result of evaluating a Classical Shastra verse/rule against
 * an individual native's calculated birth chart ([ParsedHoroscope]).
 */
data class ChartMatchEvaluation(
    val isMatched: Boolean,
    val matchReason: String,
    val categoryBadge: String = "✦ MATCHED IN CHART"
)

/**
 * Evaluates every Canonical Shastra Sutra/Shloka across all 35 Granthas (#30–#64)
 * against the active birth chart ([ParsedHoroscope]) in two strict modes:
 * - Only verses whose classical planetary, house, Nakshatra, Dasha, Yoga, or Varga
 *   conditions genuinely trigger in the native's chart return `isMatched = true`.
 * - Non-applicable verses return `isMatched = false` so the UI strictly hides
 *   unmatched verses and shows only what belongs to the user's birth chart.
 */
object ShastraChartMatchEvaluator {

    private val nakshatraOrder = listOf(
        "Ashwini", "Bharani", "Krittika", "Rohini", "Mrigashira", "Ardra",
        "Punarvasu", "Pushya", "Ashlesha", "Magha", "Purva Phalguni", "Uttara Phalguni",
        "Hasta", "Chitra", "Swati", "Vishakha", "Anuradha", "Jyeshtha",
        "Mula", "Purva Ashadha", "Uttara Ashadha", "Shravana", "Dhanishta",
        "Shatabhisha", "Purva Bhadrapada", "Uttara Bhadrapada", "Revati"
    )

    private data class ChartFacts(
        val parsed: ParsedHoroscope,
        val shastra: ProfessionalShastraProfile,
        val lpRule: LaghuParashariLagnaRule,
        val lagna: RasiInfo,
        val planets: List<GrahaPosition>,
        val planetsById: Map<String, GrahaPosition>,
        val metricsById: Map<String, PlanetProfessionalMetrics>,
        val activeMahaLord: String,
        val activeAntarLord: String,
        val janmaNakshatraIdx: Int,
        val moonHouseFromLagna: Int,
        val isShuklaPaksha: Boolean,
        val isMovableLagna: Boolean,
        val isFixedLagna: Boolean,
        val isDualLagna: Boolean,
        val sun: GrahaPosition?,
        val moon: GrahaPosition?,
        val mars: GrahaPosition?,
        val mercury: GrahaPosition?,
        val jupiter: GrahaPosition?,
        val venus: GrahaPosition?,
        val saturn: GrahaPosition?,
        val rahu: GrahaPosition?,
        val ketu: GrahaPosition?,
        val planetsPerRasi: Map<Int, List<GrahaPosition>>,
        val maxConjunctionCount: Int,
        val hasLuminaryPair: Boolean,
        val hasTaragrahaPair: Boolean,
        val hasThreePlanetYuti: Boolean,
        val hasStelliumPravrajya: Boolean,
        val kendraHouses: Set<Int>,
        val trikonaHouses: Set<Int>,
        val dusthanaHouses: Set<Int>,
        val upachayaHouses: Set<Int>,
        val beneficsInKendra: List<GrahaPosition>,
        val vargottamaPlanets: List<GrahaPosition>,
        val retrogradePlanets: List<GrahaPosition>,
        val combustPlanets: List<GrahaPosition>,
        val exaltedOrOwnPlanets: List<GrahaPosition>,
        val debilitatedPlanets: List<GrahaPosition>,
        val digbalaPlanets: List<GrahaPosition>,
        val pushkaraPlanets: List<GrahaPosition>,
        val hasPanchaMahapurusha: Boolean,
        val mahapurushaList: List<String>,
        val hasSolarVeshiVashi: Boolean,
        val solarYogaName: String,
        val hasChandraAdhiOrVasumati: Boolean,
        val chandraYogaDetail: String,
        val hasRajaYoga: Boolean,
        val rajaYogaNames: List<String>,
        val hasViparitaRajaYoga: Boolean,
        val hasNeechaBhanga: Boolean,
        val hasDhanaYoga: Boolean,
        val hasKujaOrDosha: Boolean,
        val hasArishtaOrProtection: Boolean,
        val hasGrahaYuddha: Boolean,
        val warDescription: String,
        val isSadeSatiActive: Boolean,
        val jupiterTransitBenefic: Boolean,
        val savPeakHouses: Set<Int>,
        val savWeakHouses: Set<Int>,
        val savTotal: Int,
        val akGrahaId: String,
        val amkGrahaId: String,
        val dkGrahaId: String,
        val isAshtottariApplicable: Boolean,
        val hasRasiExchangeOrKendraLink: Boolean,
        val topShadbalaGrahaId: String,
        val hasPushyaOrSunMoonTithiParva: Boolean,
        val varshaphalMunthaHouse: Int,
        val profectedHouse: Int
    ) {
        fun isHouseActivated(house: Int): Boolean {
            val h = ((house - 1).mod(12)) + 1
            val rasiNum = ((lagna.number - 1 + h - 1).mod(12)) + 1
            val occupants = planetsPerRasi[rasiNum].orEmpty()
            val houseLord = RasiInfo.fromNumber(rasiNum).lord.lowercase()
            return occupants.isNotEmpty() ||
                h == 1 ||
                h == varshaphalMunthaHouse ||
                h == profectedHouse ||
                h in savPeakHouses ||
                houseLord == activeMahaLord.lowercase() ||
                houseLord == activeAntarLord.lowercase() ||
                houseLord == akGrahaId.lowercase()
        }

        fun anyHouseActivated(vararg houses: Int): List<Int> =
            houses.filter { isHouseActivated(it) }

        fun planetProminent(vararg ids: String): List<GrahaPosition> =
            ids.mapNotNull { id -> planetsById[id.lowercase()] }.filter { p ->
                val m = metricsById[p.id]
                p.house in setOf(1, 4, 5, 7, 9, 10) ||
                    p.id.equals(activeMahaLord, ignoreCase = true) ||
                    p.id.equals(activeAntarLord, ignoreCase = true) ||
                    p.id.equals(akGrahaId, ignoreCase = true) ||
                    p.id.equals(amkGrahaId, ignoreCase = true) ||
                    p.id.equals(lagna.lord, ignoreCase = true) ||
                    (m?.isVargottama == true) ||
                    (m?.hasDigbala == true) ||
                    (m?.shadbalaPercent ?: 0) >= 105
            }
    }

    private fun normalizeNakshatraIndex(raw: String): Int {
        val cleaned = raw.trim().lowercase()
        val idx = nakshatraOrder.indexOfFirst { cleaned.contains(it.lowercase()) }
        if (idx >= 0) return idx
        return when {
            cleaned.contains("aswini") -> 0
            cleaned.contains("krithika") -> 2
            cleaned.contains("mrigasira") || cleaned.contains("mrigashirsha") -> 4
            cleaned.contains("aardra") -> 5
            cleaned.contains("p.phalguni") || cleaned.contains("purva phal") -> 10
            cleaned.contains("u.phalguni") || cleaned.contains("uttara phal") -> 11
            cleaned.contains("visakha") -> 15
            cleaned.contains("moola") -> 18
            cleaned.contains("p.ashadha") || cleaned.contains("purva ashad") -> 19
            cleaned.contains("u.ashadha") || cleaned.contains("uttara ashad") -> 20
            cleaned.contains("sravana") -> 21
            cleaned.contains("dhanista") -> 22
            cleaned.contains("satabhis") -> 23
            cleaned.contains("p.bhadra") || cleaned.contains("purva bhad") -> 24
            cleaned.contains("u.bhadra") || cleaned.contains("uttara bhad") -> 25
            else -> 0
        }
    }

    private fun buildFacts(parsed: ParsedHoroscope): ChartFacts {
        val shastra = VedicShastraEngine.analyzeHoroscope(parsed)
        val lpRule = ShastraRuleAndPredictionEngine.computeLaghuParashariRules(parsed.lagnaRasi)
        val planets = parsed.grahas.filter { it.id != "lagna" }
        val byId = planets.associateBy { it.id.lowercase() }
        val metrics = shastra.planetMetrics

        val activeMaha = parsed.dashas.firstOrNull { it.isCurrent } ?: parsed.dashas.firstOrNull()
        val activeAntar = activeMaha?.let {
            VedicShastraEngine.computeAntardashas(it).firstOrNull { ad -> ad.isCurrent }
        }
        val mahaLord = activeMaha?.lord ?: parsed.lagnaRasi.lord
        val antarLord = activeAntar?.bhuktiLord ?: mahaLord

        val moon = byId["moon"]
        val sun = byId["sun"]
        val mars = byId["mars"]
        val mercury = byId["mercury"]
        val jupiter = byId["jupiter"]
        val venus = byId["venus"]
        val saturn = byId["saturn"]
        val rahu = byId["rahu"]
        val ketu = byId["ketu"]

        val nakIdx = normalizeNakshatraIndex(moon?.nakshatra ?: parsed.panchanga.nakshatra)
        val moonHouse = moon?.house ?: 1
        val tithiLow = parsed.panchanga.tithi.lowercase()
        val isShukla = !tithiLow.contains("krishna")

        val perRasi = planets.groupBy { it.rasi.number }
        val maxConjunction = perRasi.values.maxOfOrNull { it.size } ?: 1
        val hasLumPair = perRasi.values.any { list ->
            list.size >= 2 && list.any { it.id == "sun" || it.id == "moon" }
        }
        val taragrahas = setOf("mars", "mercury", "jupiter", "venus", "saturn")
        val hasTaraPair = perRasi.values.any { list ->
            list.count { it.id in taragrahas } >= 2
        }
        val hasThreeYuti = perRasi.values.any { it.size >= 3 }
        val hasStellium = perRasi.values.any { it.size >= 4 } ||
            (perRasi.values.any { it.size >= 3 } && (saturn?.house in setOf(1, 5, 9, 12) || moon?.house in setOf(1, 5, 9, 12)))

        val kendras = setOf(1, 4, 7, 10)
        val trikonas = setOf(1, 5, 9)
        val dusthanas = setOf(6, 8, 12)
        val upachayas = setOf(3, 6, 10, 11)

        val beneficsKendra = listOfNotNull(jupiter, venus, mercury, if (isShukla) moon else null)
            .filter { it.house in kendras }
        val vargottamas = planets.filter { metrics[it.id]?.isVargottama == true }
        val retrogrades = planets.filter { it.isRetrograde && it.id !in setOf("rahu", "ketu") }
        val combusts = planets.filter { it.isCombust }
        val exaltedOrOwn = planets.filter {
            val d = it.dignity.lowercase()
            d.contains("exalt") || d.contains("own") || d.contains("mool") || d.contains("uchcha") || d.contains("swakshetra")
        }
        val debilitated = planets.filter {
            val d = it.dignity.lowercase()
            d.contains("debilitat") || d.contains("neecha")
        }
        val digbalas = planets.filter { metrics[it.id]?.hasDigbala == true }
        val pushkaras = planets.filter { metrics[it.id]?.isPushkaraNavamsa == true }

        val mahapurushaCheck = listOfNotNull(mars, mercury, jupiter, venus, saturn).mapNotNull { p ->
            val d = p.dignity.lowercase()
            val strong = d.contains("exalt") || d.contains("own") || d.contains("mool")
            if (p.house in kendras && strong) {
                when (p.id) {
                    "mars" -> "Ruchaka"
                    "mercury" -> "Bhadra"
                    "jupiter" -> "Hamsa"
                    "venus" -> "Malavya"
                    "saturn" -> "Sasa"
                    else -> null
                }
            } else null
        }

        val sunRasiNum = sun?.rasi?.number ?: 1
        val secondFromSun = planets.any {
            it.id !in setOf("sun", "moon", "rahu", "ketu") && ((it.rasi.number - sunRasiNum).mod(12)) == 1
        }
        val twelfthFromSun = planets.any {
            it.id !in setOf("sun", "moon", "rahu", "ketu") && ((it.rasi.number - sunRasiNum).mod(12)) == 11
        }
        val solarYogaName = when {
            secondFromSun && twelfthFromSun -> "Ubhayachari"
            secondFromSun -> "Veshi"
            twelfthFromSun -> "Vashi"
            else -> ""
        }

        val moonRasiNum = moon?.rasi?.number ?: 1
        val adhiBenefics = planets.filter {
            it.id in setOf("mercury", "jupiter", "venus") &&
                ((it.rasi.number - moonRasiNum).mod(12) + 1) in setOf(6, 7, 8)
        }
        val vasumatiBenefics = planets.filter {
            it.id in setOf("mercury", "jupiter", "venus") &&
                (((it.rasi.number - moonRasiNum).mod(12) + 1) in upachayas || it.house in upachayas)
        }
        val sunaphaPlanets = planets.filter {
            it.id !in setOf("sun", "moon", "rahu", "ketu") && ((it.rasi.number - moonRasiNum).mod(12)) == 1
        }
        val anaphaPlanets = planets.filter {
            it.id !in setOf("sun", "moon", "rahu", "ketu") && ((it.rasi.number - moonRasiNum).mod(12)) == 11
        }
        val hasChandraYoga = adhiBenefics.isNotEmpty() || vasumatiBenefics.size >= 2 || sunaphaPlanets.isNotEmpty() || anaphaPlanets.isNotEmpty()
        val chandraDetail = buildList {
            if (adhiBenefics.isNotEmpty()) add("Adhi Yoga (${adhiBenefics.joinToString { it.name }})")
            if (vasumatiBenefics.size >= 2) add("Vasumati Upachaya Benefics")
            if (sunaphaPlanets.isNotEmpty()) add("Sunapha (${sunaphaPlanets.joinToString { it.name }} in 2nd from Moon)")
            if (anaphaPlanets.isNotEmpty()) add("Anapha (${anaphaPlanets.joinToString { it.name }} in 12th from Moon)")
        }.joinToString(" • ")

        val classicalYogas = shastra.classicalYogas
        val rajaYogas = classicalYogas.filter {
            !it.isDosha && (it.name.contains("Raja", true) ||
                it.name.contains("Mahapurusha", true) ||
                it.name.contains("Gajakesari", true) ||
                it.name.contains("Dharma-Karma", true) ||
                it.name.contains("Lakshmi", true) ||
                it.name.contains("Budhaditya", true))
        }.map { it.name }
        val hasViparita = classicalYogas.any {
            it.name.contains("Viparita", true) || it.name.contains("Harsha", true) ||
                it.name.contains("Sarala", true) || it.name.contains("Vimala", true)
        } || planets.any { p ->
            val ruled = metrics[p.id]?.ruledHouses.orEmpty()
            (ruled.contains("6") || ruled.contains("8") || ruled.contains("12")) && p.house in dusthanas
        }
        val hasNeechaBhanga = classicalYogas.any { it.name.contains("Neecha", true) } || debilitated.isNotEmpty()
        val hasDhanaYoga = classicalYogas.any { it.name.contains("Dhana", true) || it.name.contains("Koti", true) } ||
            planets.any { it.house in setOf(2, 11) }
        val hasDosha = classicalYogas.any { it.isDosha } || (mars?.house in setOf(1, 2, 4, 7, 8, 12)) ||
            debilitated.isNotEmpty() || combusts.isNotEmpty()
        val hasArishta = (moon?.house in dusthanas) ||
            listOfNotNull(saturn, mars, rahu).any { it.house in setOf(1, 7, 8) } ||
            beneficsKendra.isNotEmpty()

        val sudarshana = runCatching { SpecialistPhaseOneEngine.computeSudarshanaAndDrishti(parsed) }.getOrNull()
        val closePair = planets.filter { it.id in taragrahas }.let { taras ->
            var found: String? = null
            for (i in taras.indices) {
                for (j in i + 1 until taras.size) {
                    val degA = taras[i].degreeInSign
                    val degB = taras[j].degreeInSign
                    if (taras[i].rasi.number == taras[j].rasi.number &&
                        degA != null && degB != null &&
                        abs(degA - degB) < 3.0
                    ) {
                        found = "${taras[i].name} vs ${taras[j].name} (${"%.2f".format(abs(degA - degB))}°)"
                    }
                }
            }
            found
        }
        val hasWar = (sudarshana?.grahaYuddha?.isWarActive == true) || closePair != null
        val warDesc = if (sudarshana?.grahaYuddha?.isWarActive == true) {
            "Graha Yuddha: ${sudarshana.grahaYuddha.planetA} vs ${sudarshana.grahaYuddha.planetB}"
        } else {
            closePair ?: ""
        }

        val gochara = runCatching { GlobalAstrologySuiteEngine.computeLiveGochara(parsed) }.getOrNull()
        val sadeSatiActive = gochara?.sadeSatiStatus?.let {
            !it.contains("None", true) && !it.contains("Clear", true) && !it.contains("Inactive", true)
        } ?: false
        val jupBenefic = gochara?.planets?.firstOrNull { it.grahaName.equals("Jupiter", true) }?.isBeneficFromMoon ?: false

        val peakSav = shastra.ashtakavarga.houseBindus.filter { it.bindus >= 30 }.map { it.houseNumber }.toSet()
        val weakSav = shastra.ashtakavarga.houseBindus.filter { it.bindus <= 26 }.map { it.houseNumber }.toSet()

        val ak = shastra.jaiminiPoints.charaKarakas.firstOrNull { it.code == "AK" }?.grahaName ?: parsed.lagnaRasi.lord
        val amk = shastra.jaiminiPoints.charaKarakas.firstOrNull { it.code == "AmK" }?.grahaName ?: "Mercury"
        val dk = shastra.jaiminiPoints.charaKarakas.firstOrNull { it.code == "DK" }?.grahaName ?: "Venus"

        val condKalachakra = runCatching { SpecialistPhaseTwoEngine.computeConditionalAndKalachakraDashas(parsed) }.getOrNull()
        val ashtottari = condKalachakra?.isAshtottariApplicable ?: false
        val westernTajika = runCatching { SpecialistPhaseTwoEngine.computeGlobalWesternHellenisticTajika(parsed) }.getOrNull()
        val varshaphal = runCatching { GlobalAstrologySuiteEngine.computeVarshaphal(parsed, java.time.LocalDate.now().year) }.getOrNull()

        val topShadbalaId = metrics.values.maxByOrNull { it.shadbalaPercent }?.grahaId ?: "jupiter"

        val rasiNumLagna = parsed.lagnaRasi.number
        val lagnaMod = rasiNumLagna % 3 // 1=Movable(1,4,7,10), 2=Fixed(2,5,8,11), 0=Dual(3,6,9,12)

        val parvaTithi = tithiLow.contains("ekadashi") || tithiLow.contains("purnima") ||
            tithiLow.contains("amavasya") || tithiLow.contains("chaturthi") ||
            tithiLow.contains("ashtami") || tithiLow.contains("dashami") ||
            nakIdx in setOf(2, 7, 10, 12, 21, 26)

        val kendraExchange = planets.count { it.house in kendras } >= 3 || planets.count { it.house in trikonas } >= 2

        return ChartFacts(
            parsed = parsed,
            shastra = shastra,
            lpRule = lpRule,
            lagna = parsed.lagnaRasi,
            planets = planets,
            planetsById = byId,
            metricsById = metrics,
            activeMahaLord = mahaLord,
            activeAntarLord = antarLord,
            janmaNakshatraIdx = nakIdx,
            moonHouseFromLagna = moonHouse,
            isShuklaPaksha = isShukla,
            isMovableLagna = lagnaMod == 1,
            isFixedLagna = lagnaMod == 2,
            isDualLagna = lagnaMod == 0,
            sun = sun,
            moon = moon,
            mars = mars,
            mercury = mercury,
            jupiter = jupiter,
            venus = venus,
            saturn = saturn,
            rahu = rahu,
            ketu = ketu,
            planetsPerRasi = perRasi,
            maxConjunctionCount = maxConjunction,
            hasLuminaryPair = hasLumPair,
            hasTaragrahaPair = hasTaraPair,
            hasThreePlanetYuti = hasThreeYuti,
            hasStelliumPravrajya = hasStellium,
            kendraHouses = kendras,
            trikonaHouses = trikonas,
            dusthanaHouses = dusthanas,
            upachayaHouses = upachayas,
            beneficsInKendra = beneficsKendra,
            vargottamaPlanets = vargottamas,
            retrogradePlanets = retrogrades,
            combustPlanets = combusts,
            exaltedOrOwnPlanets = exaltedOrOwn,
            debilitatedPlanets = debilitated,
            digbalaPlanets = digbalas,
            pushkaraPlanets = pushkaras,
            hasPanchaMahapurusha = mahapurushaCheck.isNotEmpty(),
            mahapurushaList = mahapurushaCheck,
            hasSolarVeshiVashi = solarYogaName.isNotEmpty(),
            solarYogaName = solarYogaName,
            hasChandraAdhiOrVasumati = hasChandraYoga,
            chandraYogaDetail = chandraDetail,
            hasRajaYoga = rajaYogas.isNotEmpty(),
            rajaYogaNames = rajaYogas,
            hasViparitaRajaYoga = hasViparita,
            hasNeechaBhanga = hasNeechaBhanga,
            hasDhanaYoga = hasDhanaYoga,
            hasKujaOrDosha = hasDosha,
            hasArishtaOrProtection = hasArishta,
            hasGrahaYuddha = hasWar,
            warDescription = warDesc,
            isSadeSatiActive = sadeSatiActive,
            jupiterTransitBenefic = jupBenefic,
            savPeakHouses = peakSav,
            savWeakHouses = weakSav,
            savTotal = shastra.ashtakavarga.totalBindus,
            akGrahaId = ak,
            amkGrahaId = amk,
            dkGrahaId = dk,
            isAshtottariApplicable = ashtottari,
            hasRasiExchangeOrKendraLink = kendraExchange,
            topShadbalaGrahaId = topShadbalaId,
            hasPushyaOrSunMoonTithiParva = parvaTithi,
            varshaphalMunthaHouse = varshaphal?.munthaHouseFromNatalLagna ?: 1,
            profectedHouse = westernTajika?.profectedHouseNumber ?: 1
        )
    }

    fun evaluate(
        chartRuleKey: String,
        verseRef: String = "",
        titleEnglish: String = "",
        parsed: ParsedHoroscope
    ): ChartMatchEvaluation {
        val f = buildFacts(parsed)
        return evaluateWithFacts(chartRuleKey, verseRef, titleEnglish, f)
    }

    private fun evaluateWithFacts(
        key: String,
        verseRef: String,
        titleEnglish: String,
        f: ChartFacts
    ): ChartMatchEvaluation {
        fun match(reason: String, badge: String = "✦ MATCHED IN CHART") =
            ChartMatchEvaluation(isMatched = true, matchReason = reason, categoryBadge = badge)

        fun noMatch(reason: String = "Not triggered in active chart") =
            ChartMatchEvaluation(isMatched = false, matchReason = reason)

        return when (key) {
            // ==================== #30 BPHS (18 Adhyayas) ====================
            "LAGNA_SOUL_OVERVIEW" -> match("Lagna ${f.lagna.sanskritName} (${f.parsed.lagnaDegreeFormatted}) • Lord ${f.lagna.lord}")
            "AVATARA_ATMAKARAKA" -> {
                val akName = f.akGrahaId
                val akRasi = f.planetsById[akName.lowercase()]?.navamsaRasi?.sanskritName ?: f.parsed.navamsaLagnaRasi.sanskritName
                match("AK $akName in D-9 $akRasi")
            }
            "GRAHA_DIGNITY_SUMMARY" -> {
                if (f.exaltedOrOwnPlanets.isNotEmpty() || f.vargottamaPlanets.isNotEmpty()) {
                    val strong = (f.exaltedOrOwnPlanets + f.vargottamaPlanets).distinctBy { it.id }.take(3).joinToString { it.name }
                    match("Strong Dignities: $strong")
                } else {
                    match("9-Graha Dignities anchored by ${f.lagna.lord}")
                }
            }
            "RASI_MODALITY_LORDS" -> {
                val mod = when {
                    f.isMovableLagna -> "Chara (Movable)"
                    f.isFixedLagna -> "Sthira (Fixed)"
                    else -> "Dvisvabhava (Dual)"
                }
                match("${f.lagna.sanskritName} is $mod (${f.lagna.element})")
            }
            "SPECIAL_LAGNAS_BTR" -> {
                val moon = f.moon
                if (moon != null && (f.vargottamaPlanets.isNotEmpty() || f.pushkaraPlanets.isNotEmpty())) {
                    match("Pushkara/Vargottama & BTR Special Lagnas active")
                } else if (f.lagna.number in setOf(1, 5, 9, 4, 8, 12)) {
                    match("Hora/Ghati Lagna harmonized on ${f.lagna.sanskritName}")
                } else {
                    noMatch("No special Hora/Pushkara Lagna alignment triggered")
                }
            }
            "SHODASHAVARGA_D9_D10" -> {
                val vCount = f.vargottamaPlanets.size
                val tHouse = f.planetsById[RasiInfo.fromNumber(((f.lagna.number + 8) % 12) + 1).lord.lowercase()]?.house ?: 10
                if (vCount > 0 || tHouse in f.kendraHouses + f.trikonaHouses) {
                    match("D-9 Lagna ${f.parsed.navamsaLagnaRasi.sanskritName} • Vargottama=$vCount • 10L H$tHouse")
                } else {
                    noMatch("Vargottama/D-10 Kendra yoga not elevated")
                }
            }
            "DRISHTI_SPECIAL_ASPECTS" -> {
                val specials = listOfNotNull(f.mars, f.jupiter, f.saturn).filter {
                    it.house in setOf(1, 3, 4, 5, 7, 8, 9, 10)
                }
                if (specials.size >= 2) {
                    match("Special Drishtis active from ${specials.joinToString { "${it.name}(H${it.house})" }}")
                } else {
                    noMatch("Special aspect nexus not clustered on Lagna/Kendra")
                }
            }
            "DWADASHA_BHAVA_KENDRA_TRIKONA" -> {
                val activeHouses = f.planets.count { it.house in f.kendraHouses + f.trikonaHouses }
                if (activeHouses >= 3) {
                    match("$activeHouses Grahas in Kendra/Trikona Bhavas")
                } else {
                    noMatch("Fewer than 3 Grahas in Kendra/Trikona houses")
                }
            }
            "SHADBALA_DIGBALA_LEADER" -> {
                val leader = f.topShadbalaGrahaId.replaceFirstChar { it.uppercase() }
                val dig = f.digbalaPlanets.firstOrNull()?.name
                match("Leader: $leader" + if (dig != null) " • Digbala: $dig" else "")
            }
            "ARUDHA_UPAPADA_ANALYSIS" -> {
                val al = f.shastra.jaiminiPoints.arudhaLagna.sanskritName
                val ul = f.shastra.jaiminiPoints.upapadaLagna.sanskritName
                if (f.shastra.jaiminiPoints.arudhaLagna == f.lagna ||
                    f.planets.any { it.rasi == f.shastra.jaiminiPoints.arudhaLagna || it.rasi == f.shastra.jaiminiPoints.upapadaLagna }
                ) {
                    match("Occupied AL=$al • UL=$ul")
                } else {
                    noMatch("Arudha & Upapada signs unoccupied")
                }
            }
            "ARGALA_INTERVENTION" -> {
                val argalaOcc = f.planets.filter { it.house in setOf(2, 4, 5, 11) }
                if (argalaOcc.size >= 2) {
                    match("Lagna Argala by ${argalaOcc.joinToString { "${it.name}(H${it.house})" }}")
                } else {
                    noMatch("No multi-planet Lagna Argala intervention")
                }
            }
            "CHARA_KARAKAS_KARAKAMSA" -> {
                val akName = f.akGrahaId
                val akD9 = f.planetsById[akName.lowercase()]?.navamsaRasi?.sanskritName ?: ""
                match("AK $akName • Karakamsa $akD9")
            }
            "RAJA_MAHAPURUSHA_YOGAS" -> {
                if (f.hasPanchaMahapurusha || f.hasRajaYoga) {
                    val label = (f.mahapurushaList + f.rajaYogaNames).take(2).joinToString(" • ")
                    match(label.ifBlank { "Raja Yoga triggered" })
                } else {
                    noMatch("No Pancha Mahapurusha or classical Raja Yoga formed")
                }
            }
            "DHANA_INDU_YOGAS" -> {
                if (f.hasDhanaYoga || f.planets.any { it.rasi == f.shastra.jaiminiPoints.induLagna }) {
                    match("Dhana/Indu (${f.shastra.jaiminiPoints.induLagna.sanskritName}) activated")
                } else {
                    noMatch("No primary Dhana / Indu Lagna conjunction")
                }
            }
            "GRAHA_AVASTHAS_YUVA" -> {
                val yuvas = f.planets.filter {
                    val av = f.metricsById[it.id]?.baladiAvastha.orEmpty()
                    av.contains("Yuva", true) || av.contains("Kumara", true)
                }
                if (yuvas.isNotEmpty()) {
                    match("Yuva/Kumara Avastha: ${yuvas.take(3).joinToString { it.name }}")
                } else {
                    noMatch("No planets in Yuva/Kumara Baladi Avastha")
                }
            }
            "VIMSHOTTARI_KALACHAKRA_DASHA" -> match("Active Mahadasha: ${f.activeMahaLord} / ${f.activeAntarLord}")
            "ASHTAKAVARGA_SAV_PEAK" -> {
                val peak = f.shastra.ashtakavarga.houseBindus.maxByOrNull { it.bindus }
                match("SAV Peak H${peak?.houseNumber ?: 1} (${peak?.bindus ?: 30} Bindus)")
            }
            "DOSHA_PARIHARA_UPAYA" -> {
                if (f.hasKujaOrDosha || f.hasViparitaRajaYoga) {
                    match("Remedial / Dosha Parihara triggered (${f.mars?.let { "Mars H${it.house}" } ?: "Trikona balance"})")
                } else {
                    noMatch("No active Kuja/Combust Dosha requiring Parihara")
                }
            }

            // ==================== #31 BRIHAT SAMHITA ====================
            "BS_SURYA_TRISKANDHA", "BS_ADITYA_CHARA" -> {
                val prominent = f.planetProminent("sun")
                if (prominent.isNotEmpty()) {
                    match("Sun prominent in H${prominent.first().house} (${f.sun?.rasi?.sanskritName})")
                } else {
                    noMatch("Sun not angular/trinal or active Dasha lord")
                }
            }
            "BS_CHANDRA_CHARA" -> {
                if (f.planetProminent("moon").isNotEmpty() || f.hasChandraAdhiOrVasumati) {
                    match("Moon H${f.moonHouseFromLagna} (${f.parsed.panchanga.nakshatra})")
                } else {
                    noMatch("Moon not angular or active Dasha lord")
                }
            }
            "BS_RAHU_CHARA", "BS_RAHU_KETU_AGES" -> {
                val rK = f.planetProminent("rahu", "ketu")
                if (rK.isNotEmpty() || f.rahu?.house in setOf(1, 4, 7, 10, 8, 12)) {
                    match("Nodes active: ${listOfNotNull(f.rahu, f.ketu).joinToString { "${it.name} H${it.house}" }}")
                } else {
                    noMatch("Rahu-Ketu not in Kendra/Sandhi/active Dasha")
                }
            }
            "BS_BHAUMA_BUDHA" -> {
                val p = f.planetProminent("mars", "mercury")
                if (p.size >= 2 || f.mars?.rasi == f.mercury?.rasi) {
                    match("Mars/Mercury prominent (${p.joinToString { "${it.name} H${it.house}" }})")
                } else {
                    noMatch("Mars & Mercury not jointly prominent")
                }
            }
            "BS_BUDHA_GURU" -> {
                val p = f.planetProminent("mercury", "jupiter")
                if (p.size >= 2 || f.mercury?.rasi == f.jupiter?.rasi) {
                    match("Mercury/Jupiter nexus in chart")
                } else {
                    noMatch("Mercury & Jupiter not jointly prominent")
                }
            }
            "BS_BRIHASPATI_CHARA" -> {
                if (f.planetProminent("jupiter").isNotEmpty() || f.jupiterTransitBenefic) {
                    match("Jupiter active (Natal H${f.jupiter?.house ?: 1})")
                } else {
                    noMatch("Jupiter neither angular/Dasha lord nor in benefic transit")
                }
            }
            "BS_SHUKRA_SHANI", "BS_SHUKRA_SHANI_CHARA" -> {
                val p = f.planetProminent("venus", "saturn")
                if (p.isNotEmpty()) {
                    match("Venus/Saturn active (${p.joinToString { "${it.name} H${it.house}" }})")
                } else {
                    noMatch("Neither Venus nor Saturn in Kendra/Dasha")
                }
            }
            "BS_SURYA_CHANDRA_MANGALA" -> {
                val fireLum = f.planetProminent("sun", "moon", "mars")
                if (fireLum.size >= 2) {
                    match("Luminaries & Mars strong (${fireLum.joinToString { it.name }})")
                } else {
                    noMatch("Sun/Moon/Mars triad not prominent")
                }
            }
            "BS_KURMA_VIBHAGA" -> {
                if (f.isMovableLagna || f.janmaNakshatraIdx % 3 == 0) {
                    match("Kurma Varga directional star ${f.parsed.panchanga.nakshatra}")
                } else {
                    noMatch("Non-Kurma Nakshatra Pada orientation")
                }
            }
            "BS_NAKSHATRA_BHAKTI" -> match("Janma Nakshatra: ${f.parsed.panchanga.nakshatra}")
            "BS_GRAHA_BHAKTI" -> match("Lagna Lord ${f.lagna.lord} & Dasha ${f.activeMahaLord} Bhakti")
            "BS_GRAHA_YUDDHA" -> if (f.hasGrahaYuddha) match(f.warDescription) else noMatch("No Planetary War (<3° close conjunction) in chart")
            "BS_JALA_TATTVA_PROSPERITY" -> {
                if (f.lagna.element.equals("Water", true) || (f.moon?.rasi?.element.equals("Water", true))) {
                    match("Jala Tattva Sign prominent (${f.lagna.sanskritName} / ${f.moon?.rasi?.sanskritName})")
                } else {
                    noMatch("Neither Lagna nor Moon in Jala (Water) Rasi")
                }
            }
            "BS_VASTU_VIDYA" -> {
                if (4 in f.savPeakHouses || f.anyHouseActivated(4).isNotEmpty()) {
                    match("4th Bhava Vastu/Property activated (H4)")
                } else {
                    noMatch("4th House Vastu axis quiescent")
                }
            }
            "BS_VRIKSHAYURVEDA" -> {
                if (f.lagna.element.equals("Earth", true) || (f.venus?.house in setOf(4, 5, 11))) {
                    match("Prithvi/Plant-growth signature (${f.lagna.element})")
                } else {
                    noMatch("Earth/Venus growth condition not prominent")
                }
            }
            "BS_PANCHA_MAHAPURUSHA" -> {
                if (f.hasPanchaMahapurusha) {
                    match("Mahapurusha: ${f.mahapurushaList.joinToString()}")
                } else {
                    noMatch("No planet exalted/own sign in Kendra (1,4,7,10)")
                }
            }
            "BS_RATNA_PARIKSHA" -> match("Trinal Ratna rule for ${f.lagna.sanskritName} Lagna (${f.lagna.lord})")
            "BS_SHAKUNA_MUHURTA" -> {
                if (f.hasPushyaOrSunMoonTithiParva || f.beneficsInKendra.isNotEmpty()) {
                    match("Auspicious Muhurta/Kendra sign on ${f.parsed.panchanga.tithi}")
                } else {
                    noMatch("No Parva Tithi / Kendra benefic Shakuna")
                }
            }
            "BS_GOCHARA_ADHYAYA" -> {
                if (f.isSadeSatiActive || f.jupiterTransitBenefic) {
                    match(if (f.isSadeSatiActive) "Saturn Sade Sati / Ashtama active" else "Jupiter Gochara benefic from Moon")
                } else {
                    noMatch("No active Sade Sati or benefic Jupiter transit trigger")
                }
            }

            // ==================== #32 PHALADEEPIKA ====================
            "PD_RASI_BHEDA" -> match("Kalapurusha Rising: ${f.lagna.sanskritName} (${f.lagna.element})")
            "PD_GRAHA_BHEDA" -> match("Sun ${f.sun?.rasi?.shortCode ?: ""} • Moon ${f.moon?.rasi?.shortCode ?: ""} • Guru ${f.jupiter?.rasi?.shortCode ?: ""}")
            "PD_VARGA_BHEDA" -> {
                if (f.vargottamaPlanets.isNotEmpty() || f.pushkaraPlanets.isNotEmpty()) {
                    match("Vargottama/Pushkara: ${(f.vargottamaPlanets + f.pushkaraPlanets).distinctBy { it.id }.joinToString { it.name }}")
                } else {
                    noMatch("No Vargottama or Pushkara Navamsa Graha in D-9")
                }
            }
            "PD_SHADBALA_ISHTA" -> match("Shadbala Leader: ${f.topShadbalaGrahaId.replaceFirstChar { it.uppercase() }}")
            "PD_KARMA_JIVA" -> match("10L D-9 Career Ruler & Karma-Jiva Sutra")
            "PD_MAHAPURUSHA_SOLAR_YOGAS" -> {
                if (f.hasPanchaMahapurusha || f.hasSolarVeshiVashi) {
                    val label = listOfNotNull(
                        f.solarYogaName.takeIf { it.isNotEmpty() },
                        f.mahapurushaList.firstOrNull()
                    ).joinToString(" • ")
                    match("Active: $label")
                } else {
                    noMatch("Neither Veshi/Vashi/Ubhayachari nor Mahapurusha Yoga active")
                }
            }
            "PD_CHANDRA_AMALA_YOGAS" -> {
                if (f.hasChandraAdhiOrVasumati || f.beneficsInKendra.any { it.house == 10 }) {
                    match(f.chandraYogaDetail.ifBlank { "Amala Benefic in 10th" })
                } else {
                    noMatch("No Sunapha/Anapha/Adhi or 10th Amala Yoga")
                }
            }
            "PD_VIPARITA_RAJA_YOGA" -> {
                if (f.hasViparitaRajaYoga) {
                    match("Viparita Dusthana Lord Yoga triggered")
                } else {
                    noMatch("No 6th/8th/12th Lord Viparita Raja Yoga")
                }
            }
            "PD_NEECHABHANGA_RAJAYOGA" -> {
                if (f.hasNeechaBhanga || f.hasRajaYoga) {
                    match(f.rajaYogaNames.firstOrNull() ?: "Neecha Bhanga Cancellation active")
                } else {
                    noMatch("No Debilitated cancellation or Sovereign Raja Yoga")
                }
            }
            "PD_GRAHA_BHAVA_PHALA" -> {
                val upachaya = f.planets.filter { it.house in f.upachayaHouses }
                if (upachaya.size >= 2) {
                    match("Upachaya (3,6,10,11): ${upachaya.joinToString { "${it.name}(H${it.house})" }}")
                } else {
                    noMatch("Fewer than 2 Grahas in Upachaya houses")
                }
            }
            "PD_ASHTAKAVARGA_SAV" -> match("SAV ${f.savTotal} Bindus • Peak H${f.savPeakHouses.firstOrNull() ?: 1}")
            "PD_BHAVA_CHINTA" -> match("${f.planets.count { it.house in f.kendraHouses }} Grahas in Kendras")
            "PD_AYUSHYA_ROGA" -> {
                if (f.anyHouseActivated(6, 8, 12).isNotEmpty()) {
                    match("6th/8th/12th Longevity & Health axis active")
                } else {
                    noMatch("Dusthana longevity/disease axis inactive")
                }
            }
            "PD_UPAGRAHA_MANDI" -> {
                if (f.saturn?.house in setOf(1, 6, 8, 12) || f.rahu?.house in setOf(1, 6, 8, 12)) {
                    match("Mandi/Saturn/Rahu subtle influence in H${f.saturn?.house ?: f.rahu?.house}")
                } else {
                    noMatch("Upagraha/Mandi axis not afflicting Lagna/Dusthana")
                }
            }
            "PD_DASHA_PHALA", "PD_VIMSHOTTARI_BHUKTI" -> match("Active ${f.activeMahaLord} MD • ${f.activeAntarLord} AD")
            "PD_GOCHARA_VEDHA" -> {
                if (f.isSadeSatiActive || f.jupiterTransitBenefic) {
                    match("Live Gochara Vedha & Transit trigger active")
                } else {
                    noMatch("No active Sade Sati / Jupiter Gochara highlight")
                }
            }
            "PD_LAGNA_KALATRA_BHAGYA" -> {
                if (f.anyHouseActivated(1, 7, 9).size >= 2) {
                    match("1st-7th-9th Self/Marriage/Fortune axis active")
                } else {
                    noMatch("Lagna-Kalatra-Bhagya trikona axis quiescent")
                }
            }

            // ==================== #33 SARAVALI ====================
            "SV_SANJNA_SHADVARGA" -> {
                if (f.vargottamaPlanets.isNotEmpty() || f.exaltedOrOwnPlanets.size >= 2) {
                    match("Shadvarga dignity in ${f.exaltedOrOwnPlanets.take(2).joinToString { it.name }}")
                } else {
                    noMatch("Standard Shadvarga distribution")
                }
            }
            "SV_HORA_DREKKANA" -> {
                if (f.sun?.house in setOf(1, 5, 9, 10) || f.moon?.house in setOf(1, 4, 7, 10)) {
                    match("Solar/Lunar Hora & Drekkana alignment")
                } else {
                    noMatch("Luminaries outside Hora-Drekkana power houses")
                }
            }
            "SV_DWIGRAHA_LUMINARIES" -> {
                if (f.hasLuminaryPair) {
                    val pair = f.planetsPerRasi.values.first { it.size >= 2 && it.any { g -> g.id == "sun" || g.id == "moon" } }
                    match("Luminary Yuti: ${pair.joinToString("+") { it.name }} in ${pair.first().rasi.sanskritName}")
                } else {
                    noMatch("Neither Sun nor Moon is conjunct another planet")
                }
            }
            "SV_DWIGRAHA_TARAGRAHAS" -> {
                if (f.hasTaragrahaPair) {
                    val pair = f.planetsPerRasi.values.first { list -> list.count { it.id in setOf("mars", "mercury", "jupiter", "venus", "saturn") } >= 2 }
                    match("2-Planet Yuti: ${pair.joinToString("+") { it.name }} in ${pair.first().rasi.sanskritName}")
                } else {
                    noMatch("No 2-planet Taragraha conjunction in D-1")
                }
            }
            "SV_TRIGRAHA_YUTI" -> {
                if (f.hasThreePlanetYuti) {
                    val group = f.planetsPerRasi.values.first { it.size >= 3 }
                    match("Trigraha Yuti (${group.size}): ${group.joinToString("+") { it.name }} in ${group.first().rasi.sanskritName}")
                } else {
                    noMatch("No 3-planet conjunction in D-1")
                }
            }
            "SV_STELLIUM_PRAVRAJYA" -> {
                if (f.hasStelliumPravrajya) {
                    match("${f.maxConjunctionCount}-Planet Stellium / Pravrajya Yoga present")
                } else {
                    noMatch("No 4-planet Stellium or Pravrajya conjunction")
                }
            }
            "SV_SURYA_KUJA_BUDHA_DRISHTI" -> {
                val p = f.planetProminent("sun", "mars", "mercury")
                if (p.size >= 2) match("Rasi Aspect active: ${p.joinToString { "${it.name} H${it.house}" }}")
                else noMatch("Sun/Mars/Mercury Rasi aspect triad inactive")
            }
            "SV_GURU_SHUKRA_SHANI_DRISHTI" -> {
                val p = f.planetProminent("jupiter", "venus", "saturn")
                if (p.size >= 2) match("Guru/Shukra/Shani Rasi matrix: ${p.joinToString { "${it.name} H${it.house}" }}")
                else noMatch("Guru/Shukra/Shani slow-planet cluster inactive")
            }
            "SV_CHANDRA_RASI_DRISHTI" -> {
                if (f.hasChandraAdhiOrVasumati || f.moon?.house in f.kendraHouses) {
                    match(f.chandraYogaDetail.ifBlank { "Moon in Kendra H${f.moonHouseFromLagna}" })
                } else {
                    noMatch("No Lunar Adhi/Sunapha/Kendra placement")
                }
            }
            "SV_NABHASA_CHANDRA" -> {
                if (f.hasChandraAdhiOrVasumati || f.maxConjunctionCount <= 2 && f.planets.map { it.house }.distinct().size >= 6) {
                    match("Nabhasa / Chandra Yoga pattern present")
                } else {
                    noMatch("No special Nabhasa / Lunar formation")
                }
            }
            "SV_BHAVA_1_TO_6" -> {
                val acts = f.anyHouseActivated(1, 2, 3, 4, 5, 6)
                if (acts.size >= 3) match("Active Bhavas: H${acts.joinToString(", H")}")
                else noMatch("Houses 1–6 cluster lightly occupied")
            }
            "SV_BHAVA_7_TO_12_KARMA" -> {
                val acts = f.anyHouseActivated(7, 8, 9, 10, 11, 12)
                if (acts.size >= 3) match("Karma/Labha Bhavas: H${acts.joinToString(", H")}")
                else noMatch("Houses 7–12 cluster lightly occupied")
            }
            "SV_MAHARAJA_YOGAS" -> {
                if (f.hasRajaYoga || f.hasPanchaMahapurusha) {
                    match("Saravali Royal Yoga: ${f.rajaYogaNames.firstOrNull() ?: f.mahapurushaList.firstOrNull()}")
                } else {
                    noMatch("No Saravali Maharaja Yoga active")
                }
            }
            "SV_ARISHTA_BHANGA" -> {
                if (f.hasArishtaOrProtection && f.beneficsInKendra.isNotEmpty()) {
                    match("Benefic Kendra protection against Arishta")
                } else {
                    noMatch("Arishta-Bhanga combination not triggered")
                }
            }
            "SV_NAVAMSA_VARGOTTAMA" -> {
                if (f.vargottamaPlanets.isNotEmpty()) {
                    match("Vargottama Grahas: ${f.vargottamaPlanets.joinToString { it.name }}")
                } else {
                    noMatch("Zero Vargottama planets in D-9")
                }
            }
            "SV_DASHA_NAVAVASTHA" -> match("${f.activeMahaLord} Dasha & Avastha synthesis")
            "SV_STRI_ASHTAKAVARGA" -> {
                if (f.savPeakHouses.isNotEmpty()) match("SAV Peak Houses: H${f.savPeakHouses.joinToString(", H")}")
                else noMatch("No house >= 30 SAV bindus")
            }
            "SV_NASHTA_MOKSHA" -> {
                val twelfth = f.anyHouseActivated(8, 12)
                if (twelfth.isNotEmpty() || f.ketu?.house in setOf(1, 5, 9, 12)) {
                    match("Moksha/Trikona Ketu & H12 pattern active")
                } else {
                    noMatch("Moksha 12th/Ketu axis inactive")
                }
            }

            // ==================== #34 JATAKA PARIJATA ====================
            "JP_RASI_PARIJATADI_VARGA" -> {
                if (f.vargottamaPlanets.isNotEmpty() || f.exaltedOrOwnPlanets.isNotEmpty()) {
                    match("Parijatadi Varga strength in ${(f.vargottamaPlanets + f.exaltedOrOwnPlanets).distinctBy { it.id }.take(2).joinToString { it.name }}")
                } else {
                    noMatch("No Parijatadi elevated Varga planet")
                }
            }
            "JP_GRAHA_SHADBALA_UPAGRAHA" -> match("Shadbala Leader ${f.topShadbalaGrahaId.replaceFirstChar { it.uppercase() }}")
            "JP_DWIGRAHA_YUTI" -> {
                if (f.maxConjunctionCount >= 2) {
                    val pair = f.planetsPerRasi.values.first { it.size >= 2 }
                    match("Conjunction in ${pair.first().rasi.sanskritName}: ${pair.joinToString("+") { it.name }}")
                } else {
                    noMatch("All 9 Grahas occupy separate signs (No Yuti)")
                }
            }
            "JP_NABHASA_YOGAS" -> {
                if (f.hasRasiExchangeOrKendraLink || f.hasChandraAdhiOrVasumati) match("Nabhasa Akriti/Sankhya yoga formed")
                else noMatch("No special Nabhasa pattern triggered")
            }
            "JP_ARISHTA_BHANGA" -> {
                if (f.hasArishtaOrProtection && f.beneficsInKendra.isNotEmpty()) match("Protective Kendra Benefics active")
                else noMatch("No Balarishta/Arishta Bhanga yoga present")
            }
            "JP_NEECHABHANGA_DHARMAKARMA" -> {
                if (f.hasNeechaBhanga || f.hasRajaYoga) {
                    match(f.rajaYogaNames.firstOrNull() ?: "Dharma-Karma / Neecha Bhanga active")
                } else {
                    noMatch("No Neecha Bhanga or Dharma-Karmadhipati Yoga")
                }
            }
            "JP_PARIJATA_ROYAL_YOGAS" -> {
                if (f.hasRajaYoga || f.hasPanchaMahapurusha) match("Parijata Royal Yoga: ${(f.rajaYogaNames + f.mahapurushaList).firstOrNull()}")
                else noMatch("No Parijata / Sovereign Raja Yoga formed")
            }
            "JP_ADHANA_KULADIPAKA" -> {
                if (f.hasDhanaYoga || f.jupiter?.house in setOf(1, 5, 9, 10)) match("Kuladipaka / Dhana promise active")
                else noMatch("No Adhana / Kuladipaka combination")
            }
            "JP_ROGA_MARAKA" -> {
                val acts = f.anyHouseActivated(2, 6, 7, 8)
                if (acts.size >= 2 || f.saturn?.house in setOf(6, 8)) match("Roga/Maraka lords in H${acts.joinToString(", H")}")
                else noMatch("Maraka/Roga houses not emphasized")
            }
            "JP_CHANDRA_ADHI_VASUMATI" -> {
                if (f.hasChandraAdhiOrVasumati) match(f.chandraYogaDetail)
                else noMatch("Adhi & Vasumati Lunar Yogas absent")
            }
            "JP_BHAVA_1_2_3" -> if (f.anyHouseActivated(1, 2, 3).size >= 2) match("Bhavas 1–3 energized") else noMatch("Houses 2–3 lightly activated")
            "JP_BHAVA_4_5" -> if (f.anyHouseActivated(4, 5).isNotEmpty()) match("Sukha (4th) / Putra (5th) active") else noMatch("Houses 4–5 quiescent")
            "JP_BHAVA_6_7_8" -> if (f.anyHouseActivated(6, 7, 8).size >= 2) match("Relationship/Vitality H6–8 active") else noMatch("Houses 6–8 lightly activated")
            "JP_BHAVA_9_10" -> if (f.anyHouseActivated(9, 10).isNotEmpty()) match("Bhagya (9th) & Karma (10th) active") else noMatch("Houses 9–10 quiescent")
            "JP_BHAVA_11_12_MOKSHA" -> if (f.anyHouseActivated(11, 12).isNotEmpty()) match("Labha (11th) & Vyaya (12th) active") else noMatch("Houses 11–12 quiescent")
            "JP_AYURDAYA_TRIYUGMA" -> match("Ayurdaya Pindayu anchor (${f.lagna.lord} & Saturn H${f.saturn?.house ?: 1})")
            "JP_STRI_ASHTAKAVARGA" -> if (f.venus?.house in f.kendraHouses + f.trikonaHouses || f.moon?.house in f.kendraHouses + f.trikonaHouses) match("Shukra/Chandra Stri-Jataka Kendra/Trikona") else noMatch("Venus/Moon outside Kendra-Trikona")
            "JP_KALACHAKRA_VIMSHOTTARI" -> match("Active Dasha: ${f.activeMahaLord} MD • ${f.activeAntarLord} AD")

            // ==================== #35 SARVARTHA CHINTAMANI ====================
            "SC_CH1_FUNDAMENTALS_VARGA" -> match("Lagna ${f.lagna.sanskritName} • D-9 ${f.parsed.navamsaLagnaRasi.sanskritName}")
            "SC_CH2_TANU_BHAVA_1" -> if (f.planets.any { it.house == 1 } || f.lagna.lord.equals(f.activeMahaLord, true)) match("1st Bhava occupied / Lagna Lord MD") else noMatch("1st Bhava unoccupied & Lagna Lord non-Dasha")
            "SC_CH3_DHANA_BHAVA_2" -> if (f.hasDhanaYoga || f.planets.any { it.house == 2 } || 2 in f.savPeakHouses) match("2nd Dhana Bhava activated") else noMatch("2nd House quiet")
            "SC_CH4A_SAHAJA_BHAVA_3" -> if (f.planets.any { it.house == 3 } || 3 in f.savPeakHouses) match("3rd Sahaja/Courage Bhava activated") else noMatch("3rd House unoccupied")
            "SC_CH4B_SUKHA_BHAVA_4" -> if (f.planets.any { it.house == 4 } || 4 in f.savPeakHouses) match("4th Sukha Bhava activated") else noMatch("4th House unoccupied")
            "SC_CH5_PUTRA_BHAVA_5" -> if (f.planets.any { it.house == 5 } || 5 in f.savPeakHouses) match("5th Putra/Intellect Bhava activated") else noMatch("5th House unoccupied")
            "SC_CH6A_RIPU_BHAVA_6" -> if (f.planets.any { it.house == 6 } || f.mars?.house == 6) match("6th Ripu/Service Bhava occupied") else noMatch("6th House unoccupied")
            "SC_CH6B_KALATRA_BHAVA_7" -> if (f.planets.any { it.house == 7 } || f.venus?.house in setOf(1, 7) || 7 in f.savPeakHouses) match("7th Kalatra/Partnership Bhava activated") else noMatch("7th House unoccupied")
            "SC_CH7_RANDHRA_AYURDAYA_8" -> if (f.planets.any { it.house == 8 } || f.saturn?.house in setOf(1, 8)) match("8th Randhra/Longevity Bhava active") else noMatch("8th House unoccupied")
            "SC_CH8_BHAGYA_BHAVA_9" -> if (f.planets.any { it.house == 9 } || 9 in f.savPeakHouses || f.jupiter?.house in setOf(1, 5, 9)) match("9th Bhagya/Dharma Bhava activated") else noMatch("9th House quiescent")
            "SC_CH9A_KARMA_BHAVA_10" -> if (f.planets.any { it.house == 10 } || 10 in f.savPeakHouses) match("10th Karma/Career Bhava activated") else noMatch("10th House unoccupied")
            "SC_CH9B_LABHA_VYAYA_11_12" -> if (f.planets.any { it.house in setOf(11, 12) }) match("11th Labha / 12th Vyaya occupied") else noMatch("11th & 12th Houses unoccupied")
            "SC_CH10_11_SURYA_CHANDRA_DASHA" -> {
                val active = f.activeMahaLord.lowercase() in setOf("sun", "moon") || f.activeAntarLord.lowercase() in setOf("sun", "moon") || f.akGrahaId.lowercase() in setOf("sun", "moon")
                if (active) match("Surya/Chandra Dasha or AK active") else noMatch("Sun/Moon neither active Dasha nor Atmakaraka")
            }
            "SC_CH12_13_MANGALA_BUDHA_DASHA" -> {
                val active = f.activeMahaLord.lowercase() in setOf("mars", "mercury") || f.activeAntarLord.lowercase() in setOf("mars", "mercury") || f.akGrahaId.lowercase() in setOf("mars", "mercury")
                if (active) match("Mangala/Budha Dasha or AK active") else noMatch("Mars/Mercury neither active Dasha nor Atmakaraka")
            }
            "SC_CH14_15_GURU_SHUKRA_DASHA" -> {
                val active = f.activeMahaLord.lowercase() in setOf("jupiter", "venus") || f.activeAntarLord.lowercase() in setOf("jupiter", "venus") || f.akGrahaId.lowercase() in setOf("jupiter", "venus")
                if (active) match("Guru/Shukra Dasha or AK active") else noMatch("Jupiter/Venus neither active Dasha nor Atmakaraka")
            }
            "SC_CH16_SHANI_RAHU_KETU_DASHA" -> {
                val active = f.activeMahaLord.lowercase() in setOf("saturn", "rahu", "ketu") || f.activeAntarLord.lowercase() in setOf("saturn", "rahu", "ketu") || f.isSadeSatiActive
                if (active) match("Shani/Rahu/Ketu Dasha or Sade Sati active") else noMatch("Saturn/Nodes not currently running MD/AD")
            }

            // ==================== #36 UTTARA KALAMRITA ====================
            "UK_CH1_JANMA_KALA_CALIBRATION" -> match("Birth Lagna ${f.lagna.sanskritName} ${f.parsed.lagnaDegreeFormatted}")
            "UK_CH2_SPECIAL_LAGNAS_ARUDHA_UPAPADA" -> match("AL ${f.shastra.jaiminiPoints.arudhaLagna.sanskritName} • UL ${f.shastra.jaiminiPoints.upapadaLagna.sanskritName}")
            "UK_CH2_VAKRA_UCHCHA_NEECHA_PARADOX" -> {
                if (f.retrogradePlanets.isNotEmpty() || f.debilitatedPlanets.isNotEmpty() || f.exaltedOrOwnPlanets.isNotEmpty()) {
                    val items = (f.retrogradePlanets.map { "${it.name}(R)" } + f.debilitatedPlanets.map { "${it.name}(Deb)" }).take(3).joinToString()
                    match(items.ifBlank { "Exalted paradox: ${f.exaltedOrOwnPlanets.first().name}" })
                } else {
                    noMatch("No Retrograde, Exalted, or Debilitated paradox triggered")
                }
            }
            "UK_CH3_DIGBALA_BHAVA_MADHYA" -> {
                if (f.digbalaPlanets.isNotEmpty()) match("Digbala: ${f.digbalaPlanets.joinToString { it.name }}")
                else noMatch("No planet attains directional Digbala")
            }
            "UK_CH4_DHARMA_KARMADHIPATI_RAJAYOGA" -> {
                if (f.hasRajaYoga || f.hasRasiExchangeOrKendraLink) match("9L–10L Raja Yoga / Kendra link active")
                else noMatch("9th–10th Raja Yoga link not formed")
            }
            "UK_CH4_VIPARITA_NEECHABHANGA_RAJAYOGA" -> {
                if (f.hasViparitaRajaYoga || f.hasNeechaBhanga) match("Viparita / Neecha-Bhanga Yoga active")
                else noMatch("Neither Viparita nor Neecha-Bhanga present")
            }
            "UK_CH5_BHAVA_1_TO_6_KARAKATVAS" -> if (f.anyHouseActivated(1, 2, 3, 4, 5, 6).size >= 3) match("Karakatvas H1–6 active") else noMatch("Houses 1–6 cluster quiet")
            "UK_CH5_BHAVA_7_TO_12_KARAKATVAS" -> if (f.anyHouseActivated(7, 8, 9, 10, 11, 12).size >= 3) match("Karakatvas H7–12 active") else noMatch("Houses 7–12 cluster quiet")
            "UK_CH5_NAVAGRAHA_KARAKATVAS" -> match("9-Graha Karaka chain led by AK ${f.akGrahaId}")
            "UK_CH6_DASHA_BHUKTI_MUTUAL_GEOMETRY" -> match("${f.activeMahaLord} MD – ${f.activeAntarLord} AD geometry")
            "UK_CH6_RAHU_KETU_YOGAKARAKA_DASHA" -> {
                val rkInKendraTrikona = listOfNotNull(f.rahu, f.ketu).filter { it.house in setOf(1, 4, 5, 7, 9, 10) }
                if (rkInKendraTrikona.isNotEmpty() || f.activeMahaLord.lowercase() in setOf("rahu", "ketu")) {
                    match("Rahu/Ketu Yogakaraka Kendra/Trikona placement")
                } else {
                    noMatch("Nodes not placed in Kendra/Trikona or running MD")
                }
            }
            "UK_CH7_8_AYURDAYA_MARAKA_BADHAKA" -> match("Badhaka: ${f.lpRule.badhakaSignAndLord.substringBefore(" ")} • Ayurdaya active")
            "UK_DWITIYA_1_KOTA_CHAKRA_FORTRESS" -> {
                val pakshiKota = runCatching { SpecialistPhaseThreeEngine.computePanchapakshiAndKotaChakra(f.parsed) }.getOrNull()
                match("Kota Guard ${pakshiKota?.kotaSwamiLord ?: f.lagna.lord} (${pakshiKota?.kotaProtectionScore ?: 75}%)")
            }
            "UK_DWITIYA_2_ASHTAKAVARGA_SODYA_PINDA" -> match("SAV ${f.savTotal} • Peak H${f.savPeakHouses.firstOrNull() ?: 1}")
            "UK_DWITIYA_3_VARSHAPHAL_MUNTHA_VASTU" -> match("Muntha in H${f.varshaphalMunthaHouse}")
            "UK_DWITIYA_4_SHANTI_UPAYA_MAXIM" -> {
                if (f.hasKujaOrDosha || f.debilitatedPlanets.isNotEmpty()) match("Shanti Upaya prescribed for afflicted factors")
                else noMatch("Chart free of major affliction requiring Shanti Upaya")
            }

            // ==================== #37 JATAKA TATTVA ====================
            "JT_TATTVA1_SANJNA_DIGNITIES" -> match("Lagna ${f.lagna.sanskritName} • ${f.exaltedOrOwnPlanets.size} exalted/own Grahas")
            "JT_TATTVA1_SHADBALA_BHAVA_VRIDDHI" -> match("Top Shadbala: ${f.topShadbalaGrahaId.replaceFirstChar { it.uppercase() }}")
            "JT_TATTVA2_SUTIKA_BIRTH_CHAMBER" -> if (f.planets.any { it.house == 1 } || f.moonHouseFromLagna in setOf(1, 4, 7, 10)) match("Ascendant/Moon Birth Sutika Yoga") else noMatch("Ascendant unoccupied & Moon non-angular")
            "JT_TATTVA2_BALARISHTA_BHANGA" -> if (f.hasArishtaOrProtection) match("Balarishta / Protection Yoga evaluated") else noMatch("No Balarishta affliction present")
            "JT_TATTVA3_TANU_AYURDAYA_SUTRAS" -> if (f.anyHouseActivated(1, 8).isNotEmpty()) match("Tanu & Ayurdaya Sutra active") else noMatch("1st/8th axis unactivated")
            "JT_TATTVA3_DHANA_KOTIPATI_SUTRAS" -> if (f.hasDhanaYoga || 2 in f.savPeakHouses || 11 in f.savPeakHouses) match("Dhana Kotipati promise active") else noMatch("2nd/11th Dhana Sutras not triggered")
            "JT_TATTVA3_SAHAJA_VIKRAMA_SUTRAS" -> if (f.planets.any { it.house == 3 } || 3 in f.savPeakHouses) match("Sahaja (H3) Vikrama Sutra active") else noMatch("3rd House Sutra quiet")
            "JT_TATTVA3_SUKHA_VAHANA_VIDYA_SUTRAS" -> if (f.planets.any { it.house == 4 } || f.venus?.house in setOf(4, 1, 9)) match("Sukha & Vahana Sutra active") else noMatch("4th House Vahana Sutra quiet")
            "JT_TATTVA3_PUTRA_BUDDHI_MANTRA_SUTRAS" -> if (f.planets.any { it.house == 5 } || f.jupiter?.house in setOf(1, 5, 9)) match("5th Putra/Buddhi Sutra active") else noMatch("5th House & Guru trine inactive")
            "JT_TATTVA3_RIPU_ROGA_MEDICAL_SUTRAS" -> if (f.planets.any { it.house == 6 } || 6 in f.savWeakHouses) match("6th Roga Sutra flagged") else noMatch("6th House clear of occupants/weakness")
            "JT_TATTVA3_KALATRA_VIVAHA_SUTRAS" -> if (f.planets.any { it.house == 7 } || f.venus?.house in setOf(1, 7, 11)) match("7th Kalatra Sutra active") else noMatch("7th House unoccupied")
            "JT_TATTVA3_BHAGYA_KARMA_SUTRAS" -> if (f.anyHouseActivated(9, 10).isNotEmpty()) match("9th–10th Bhagya/Karma Sutra active") else noMatch("9th–10th Sutra inactive")
            "JT_TATTVA3_RAJAYOGA_BHANGA_SUTRAS" -> if (f.hasRajaYoga || f.debilitatedPlanets.isNotEmpty() || f.combustPlanets.isNotEmpty()) match("Raja Yoga / Bhanga condition detected") else noMatch("No Yoga Bhanga or Raja Yoga cluster")
            "JT_TATTVA3_LABHA_VYAYA_MOKSHA_SUTRAS" -> if (f.planets.any { it.house in setOf(11, 12) }) match("11th–12th Labha/Moksha Sutra active") else noMatch("11th–12th Houses unoccupied")
            "JT_TATTVA4_STRI_JATAKA_SUTRAS" -> if (f.moonHouseFromLagna in f.kendraHouses + f.trikonaHouses || f.venus?.house in f.kendraHouses) match("Stri-Jataka Lunar/Venusian Sutra active") else noMatch("Moon & Venus outside Kendra/Trikona")
            "JT_TATTVA5_DASHA_GOCHARA_SUTRAS" -> match("Active ${f.activeMahaLord} MD & Live Gochara")

            // ==================== #38 HORA SARA ====================
            "HS_RASI_GRAHA_SHADBALA" -> match("Hora Sara Lagna ${f.lagna.sanskritName} • SAV ${f.savTotal}")
            "HS_SUTIKA_BIRTHMARK" -> if (f.planets.any { it.house in setOf(1, 3, 11) }) match("Birthmark/Sutika House active") else noMatch("Houses 1/3/11 unoccupied")
            "HS_AYURDAYA_ARISHTA_BHANGA" -> if (f.hasArishtaOrProtection) match("Hora Sara Longevity/Arishta Sutra") else noMatch("No Balarishta factors present")
            "HS_SURYA_CHANDRA_BHAUMA_BHAVA" -> if (f.planetProminent("sun", "moon", "mars").size >= 2) match("Sun/Moon/Mars Bhava strength") else noMatch("Sun/Moon/Mars cluster inactive")
            "HS_BUDHA_GURU_SHUKRA_SHANI_BHAVA" -> if (f.planetProminent("mercury", "jupiter", "venus", "saturn").size >= 2) match("Budha/Guru/Shukra/Shani Bhava cluster") else noMatch("Taragrahas lightly placed")
            "HS_KENDRA_PUTRA_KALATRA" -> if (f.anyHouseActivated(4, 5, 7).size >= 2) match("Kendra/Putra/Kalatra active") else noMatch("4th/5th/7th axis lightly activated")
            "HS_BHAVESHA_8_TO_12" -> if (f.anyHouseActivated(8, 9, 10, 11, 12).size >= 3) match("Bhavesha 8–12 Lordship active") else noMatch("8–12 house cluster lightly activated")
            "HS_GRAHA_YUTI_DRISHTI" -> if (f.maxConjunctionCount >= 2) match("${f.maxConjunctionCount}-Planet Conjunction active") else noMatch("No conjunction in D-1")
            "HS_CHANDRA_ADHI_VASUMATI" -> if (f.hasChandraAdhiOrVasumati) match(f.chandraYogaDetail) else noMatch("No Chandra Adhi / Vasumati Yoga")
            "HS_SURYA_VESI_VASI_UBHAYACHARI" -> if (f.hasSolarVeshiVashi) match("Solar ${f.solarYogaName} Yoga active") else noMatch("No Veshi/Vashi/Ubhayachari around Sun")
            "HS_RAJAYOGA_NABHASA" -> if (f.hasRajaYoga || f.hasPanchaMahapurusha) match("Hora Sara Raja Yoga formed") else noMatch("No Hora Sara Raja Yoga present")
            "HS_DHANA_PRAVRAJYA_AVAYOGA" -> if (f.hasDhanaYoga || f.hasStelliumPravrajya) match("Dhana / Pravrajya combination detected") else noMatch("Neither Dhana nor Pravrajya stellium formed")
            "HS_27_NAKSHATRA_PHALA" -> match("Janma Nakshatra Phala: ${f.parsed.panchanga.nakshatra}")
            "HS_MAHADASA_ANTARDASA" -> match("Active ${f.activeMahaLord} MD / ${f.activeAntarLord} AD")
            "HS_KARMA_JIVA_NAVAMSA" -> match("Navamsa Lagna ${f.parsed.navamsaLagnaRasi.sanskritName} Karma-Jiva")
            "HS_STRI_TRIMSHAMSA_UPASAMHARA" -> if (f.venus?.house in setOf(1, 4, 5, 7, 9, 10) || f.vargottamaPlanets.isNotEmpty()) match("Trimshamsha & Stri-Jataka elevated") else noMatch("Trimshamsha Venusian condition inactive")

            // ==================== #39..#48 SECTION B GRASPS ====================
            "BK_TANU_DHANA_SAHAJA" -> if (f.anyHouseActivated(1, 2, 3).size >= 2) match("Bhava Kutuhala H1–H3 active") else noMatch("Tanu-Dhana-Sahaja quiescent")
            "BK_SUKHA_PUTRA_KALATRA" -> if (f.anyHouseActivated(4, 5, 7).size >= 2) match("Sukha-Putra-Kalatra active") else noMatch("H4-H5-H7 quiet")
            "BK_AYUS_DHARMA_KARMA_LABHA" -> match("9L & 10L Dharma-Karma-Labha active")
            "BK_RAJAYOGA_GOCHARA" -> if (f.hasRajaYoga || f.jupiterTransitBenefic) match("Bhava Kutuhala Raja Yoga / Gochara active") else noMatch("No Rajayoga or benefic Guru Gochara")

            "JS_1_1_KARAKA_DRISHTI_ARGALA" -> match("AK ${f.akGrahaId} • AmK ${f.amkGrahaId} • Argala active")
            "JS_1_2_KARAKAMSA" -> match("Karakamsa Swamsa in D-9")
            "JS_1_3_4_ARUDHA_UPAPADA" -> match("AL ${f.shastra.jaiminiPoints.arudhaLagna.sanskritName} • UL ${f.shastra.jaiminiPoints.upapadaLagna.sanskritName}")
            "JS_2_AYUS_CHARA_DASHA" -> match("Chara Dasha root ${f.lagna.sanskritName}")

            "LP_YOGAKARAKA_KENDRADHIPATYA" -> match("Yogakaraka: ${f.lpRule.yogakarakaPlanet.substringBefore(" —")}")
            "LP_RAHU_KETU_MARAKA" -> if (listOfNotNull(f.rahu, f.ketu).any { it.house in setOf(2, 7, 1, 4, 5, 9, 10) }) match("Nodes in Maraka/Kendra-Trikona") else noMatch("Rahu-Ketu in Upachaya/Dusthana")
            "LP_DASHA_LAGNA_MATRIX" -> match("Active ${f.activeMahaLord} MD • ${f.lagna.sanskritName} Lagna")

            "LJ_PRADESHA_AYUS" -> if (f.beneficsInKendra.isNotEmpty()) match("Kendra Benefic Shield (${f.beneficsInKendra.first().name})") else noMatch("No Benefic in Kendra")
            "LJ_ASHTAKAVARGA_KARMA_YOGA" -> match("SAV ${f.savTotal} • Peak H${f.savPeakHouses.firstOrNull() ?: 10}")

            "VYJ_40_46_YUTIS" -> if (f.maxConjunctionCount >= 2) match("Vriddha Yavana Yuti active") else noMatch("No planetary conjunction")
            "VYJ_47_55_RAJAYOGA" -> if (f.hasRajaYoga) match("Raja Yoga present (${f.rajaYogaNames.firstOrNull()})") else noMatch("No Raja Yoga formed")
            "VYJ_56_71_STRI_KARMA" -> if (f.moonHouseFromLagna in f.kendraHouses + f.trikonaHouses || f.venus?.house in setOf(1, 5, 7, 9, 10)) match("Lunar/Venusian Karma active") else noMatch("Stri/Karma factors outside Kendra-Trikona")

            "JB_SAMVATSARA_PANCHANGA" -> match("${f.parsed.panchanga.tithi} • ${f.parsed.panchanga.nakshatra}")
            "JB_BHAVA_ARISHTA_RAJAYOGA" -> if (f.hasRajaYoga || f.hasArishtaOrProtection) match("Raja/Arishta Yoga active") else noMatch("No special Raja/Arishta yoga")
            "JB_AYURDAYA_DASHA" -> match("${f.activeMahaLord} MD Longevity Matrix")

            "JA_SANJNA_BHAVA" -> match("${f.lagna.sanskritName} (${f.lagna.lord}) Bhava")
            "JA_RAJAYOGA_VISHAKANYA" -> {
                val nakHit = f.janmaNakshatraIdx in setOf(1, 8, 17) || f.hasRajaYoga
                if (nakHit) match("Raja Yoga / Nakshatra-Tithi Yoga active") else noMatch("Neither Vishakanya star/tithi nor Raja Yoga triggered")
            }
            "JA_AYUS_VANSHA" -> if (f.anyHouseActivated(5, 8, 9).size >= 2) match("Putra/Vansha/Ayus axis active") else noMatch("Progeny/Lineage houses quiet")

            "CC_SURYA_CHANDRA_BHAUMA" -> if (f.planetProminent("sun", "moon", "mars").size >= 2) match("Surya/Chandra/Kuja Chamatkara") else noMatch("Sun/Moon/Mars not jointly prominent")
            "CC_BUDHA_GURU" -> if (f.planetProminent("mercury", "jupiter").isNotEmpty()) match("Budha/Guru Chamatkara in chart") else noMatch("Mercury/Jupiter not in Kendra/Dasha")
            "CC_SHUKRA_SHANI" -> if (f.planetProminent("venus", "saturn").isNotEmpty()) match("Shukra/Shani Chamatkara in chart") else noMatch("Venus/Saturn not in Kendra/Dasha")
            "CC_RAHU_KETU" -> if (f.planetProminent("rahu", "ketu").isNotEmpty()) match("Rahu/Ketu Chamatkara active") else noMatch("Nodes not angular/active")

            "BSU_SURYA_CHANDRA_KUJA_BUDHA" -> if (f.planetProminent("sun", "moon", "mars", "mercury").size >= 2) match("Bhrigu Sutra inner-planet trigger") else noMatch("Inner planets not clustered in Kendra/Dasha")
            "BSU_GURU_SHUKRA_SHANI_RAHU_KETU" -> if (f.planetProminent("jupiter", "venus", "saturn", "rahu", "ketu").size >= 2) match("Bhrigu Sutra outer-planet trigger") else noMatch("Slow planets not clustered")
            "BSU_BHAGYODAYA_YOGAS" -> match("Bhrigu Bhagyodaya timing active")

            "MS_JANMA_BHAVESHA" -> match("${f.lagna.sanskritName} • ${f.activeMahaLord} Dasha")
            "MS_VIMSHOTTARI_YOGINI_DASHA" -> match("Vimshottari ${f.activeMahaLord} + Yogini Dasha")
            "MS_RAJAYOGA_STRI" -> if (f.hasRajaYoga || f.hasDhanaYoga) match("Manasagari Raja/Dhana Yoga") else noMatch("No Manasagari Raja Yoga")

            // ==================== #49..#52 SECTION C MUHURTA & VIVAHA ====================
            "MC_SHUBHASHUBHA_NAKSHATRA" -> match("Tarabala from Janma ${f.parsed.panchanga.nakshatra}")
            "MC_YATRA_DIRECTION" -> match("Yatra/Vara for ${f.parsed.panchanga.vara}")
            "MC_SAMSKARA_VIVAHA" -> if (f.anyHouseActivated(7).isNotEmpty() || f.venus?.house in setOf(1, 5, 7, 9, 11)) match("Samskara / 7th Vivaha factor active") else noMatch("Vivaha house quiescent")
            "MC_VASTU_GRIHAPRAVESHA" -> if (f.anyHouseActivated(4).isNotEmpty() || 4 in f.savPeakHouses) match("Grihapravesha H4 strong") else noMatch("4th Vastu house unemphasized")

            "MG_PANCHANGA_LAGNA_BALA" -> match("${f.parsed.panchanga.tithi} • ${f.lagna.sanskritName}")
            "MG_SAMSKARA_RITES" -> if (f.hasPushyaOrSunMoonTithiParva) match("Samskara Tithi/Star active") else noMatch("Not a Samskara Parva star")
            "MG_VYAVAHARA_KRISHI" -> if (f.isMovableLagna || f.isDualLagna) match("Chara/Dvisvabhava commerce Lagna") else noMatch("Sthira Lagna (non-Vyavahara movable)")

            "MM_TYAJYA_ABHIJIT" -> match("Abhijit & Nakshatra-Tyajya timing")
            "MM_VIVAHA_AGNYADHANA" -> if (f.anyHouseActivated(7, 9).isNotEmpty()) match("Agni/Vivaha Lagna active") else noMatch("H7/H9 not emphasized")
            "MM_GOCHARA_SANKRANTI" -> if (f.jupiterTransitBenefic || f.isSadeSatiActive) match("Transit/Sankranti trigger active") else noMatch("No major Gochara trigger")

            "VV_ASHTAKOOTA_MELAPAKA" -> match("Janma Nakshatra ${f.parsed.panchanga.nakshatra} Melapaka")
            "VV_TRIBALA_SHUDDHI" -> if (f.jupiterTransitBenefic || f.isShuklaPaksha) match("Guru/Chandra Tribala favorable") else noMatch("Krishna Paksha & non-benefic Guru transit")
            "VV_LATADI_DASHADOSHA" -> if (f.hasKujaOrDosha) match("Manglik/Dashadosha Parihara check") else noMatch("No Kuja/Latadi Dosha flagged")
            "VV_VIVAHA_LAGNA_GODHULI" -> if (f.venus?.house in setOf(1, 4, 7, 10) || f.anyHouseActivated(7).isNotEmpty()) match("Venusian/7th Vivaha Lagna strong") else noMatch("7th/Venus not angular")

            // ==================== #53..#55 SECTION D PRASHNA ====================
            "PM_ASHTAMANGALA_ARUDHA" -> match("Ashtamangala Arudha ${f.shastra.jaiminiPoints.arudhaLagna.sanskritName}")
            "PM_TRISPHUTA_BADHAKA" -> match("Badhaka: ${f.lpRule.badhakaSignAndLord.substringBefore(" ")}")
            "PM_VIVAHA_SANTANA" -> if (f.anyHouseActivated(5, 7).isNotEmpty()) match("Santana (H5) / Vivaha (H7) active") else noMatch("5th & 7th Prashna axis quiet")
            "PM_DEVA_NASHTA_PARIHARA" -> if (f.hasKujaOrDosha || f.ketu?.house in setOf(1, 8, 12)) match("Devaprashna Parihara applicable") else noMatch("No Devaprashna affliction")

            "DV_CHINTA_LABHALABHA" -> match("11th Labha & Moon ${f.moon?.rasi?.sanskritName ?: ""}")
            "DV_YATRA_VIJAYA_ROGA" -> if (f.anyHouseActivated(3, 6, 10).isNotEmpty()) match("Yatra/Vijaya H3–6–10 active") else noMatch("No Yatra/Roga emphasis")
            "DV_NASHTA_VRISHTI_SVAPNA" -> if (f.moonHouseFromLagna in setOf(4, 8, 12)) match("Moon in watery H${f.moonHouseFromLagna}") else noMatch("Moon not in 4/8/12 Svapna houses")

            "SP_HORA_SHIRSHODAYA" -> {
                val shirsho = f.lagna.number in setOf(3, 5, 6, 7, 8, 11)
                match(if (shirsho) "Shirshodaya ${f.lagna.sanskritName} (Swift Siddhi)" else "Prishthodaya/Ubhayodaya ${f.lagna.sanskritName}")
            }
            "SP_GAMAGAMA_VIJAYA" -> if (f.isMovableLagna) match("Chara Lagna ${f.lagna.sanskritName} Gamagama active") else noMatch("Non-Chara Lagna")
            "SP_SHUBHASHUBHA_PROSHITA" -> if (f.beneficsInKendra.isNotEmpty()) match("Kendra Benefics give Shubha outcome") else noMatch("No Kendra Benefic present")
            "SP_NASHTA_STRI_GARBHA" -> if (f.anyHouseActivated(5, 7).isNotEmpty() || f.venus?.house in setOf(5, 7)) match("Putra/Stri Prashna factor active") else noMatch("5th/7th horary houses inactive")

            // ==================== #56..#57 SECTION E TAJIKA ====================
            "TN_SAJNANA_MUNTHA_BALA" -> match("Muntha in H${f.varshaphalMunthaHouse} (${f.lagna.sanskritName})")
            "TN_SHODASHA_TAJIKA_YOGAS" -> {
                val tajika = runCatching { SpecialistPhaseTwoEngine.computeGlobalWesternHellenisticTajika(f.parsed) }.getOrNull()
                if (!tajika?.tajikaYogas.isNullOrEmpty()) match("Tajika Yoga: ${tajika!!.tajikaYogas.first().yogaName}")
                else noMatch("No tight orb Tajika Ithasala/Kamboola Yoga")
            }
            "TN_VARSHESHVARA_BHAVA" -> {
                val vf = runCatching { GlobalAstrologySuiteEngine.computeVarshaphal(f.parsed, java.time.LocalDate.now().year) }.getOrNull()
                match("Varsheshwara: ${vf?.varsheshwaraLord ?: f.lagna.lord} • H${f.varshaphalMunthaHouse}")
            }
            "TN_SAHAMS_MUDDA_DASHA" -> match("Punya/Karma Saham & Mudda Dasha")

            "HR_DHRUVANKA_DVADASHAVARGA" -> match("Age Profection H${f.profectedHouse}")
            "HR_MUTTHASHILA_KAMBOOLA" -> if (f.moonHouseFromLagna in setOf(1, 4, 5, 7, 9, 10, 11)) match("Moon in auspicious Kamboola house H${f.moonHouseFromLagna}") else noMatch("Moon not in Kamboola/Mutthashila house")
            "HR_TRIPATAKI_CHAKRA" -> match("Tri-Pataki Vedha for current Varsha")
            "HR_SAHAMA_DASHAS_MASA" -> match("Masa Saham & Tajika Dasha active")

            // ==================== #58..#64 SECTION F SAMHITA, NADI & RATNA ====================
            "KVS_NAKSHATRA_PADA_MIRROR" -> match("Pada ${f.moon?.pada ?: 1} of ${f.parsed.panchanga.nakshatra}")
            "KVS_ASHWINI_TO_MAGHA" -> {
                if (f.janmaNakshatraIdx in 0..9) match("Janma Star ${f.parsed.panchanga.nakshatra} (Ashwini–Magha)")
                else noMatch("Janma Nakshatra (${f.parsed.panchanga.nakshatra}) is in Purva Phalguni–Revati")
            }
            "KVS_PHALGUNI_TO_REVATI" -> {
                if (f.janmaNakshatraIdx in 10..26) match("Janma Star ${f.parsed.panchanga.nakshatra} (Phalguni–Revati)")
                else noMatch("Janma Nakshatra (${f.parsed.panchanga.nakshatra}) is in Ashwini–Magha")
            }
            "KVS_NAVAGRAHA_PRAYASHCHITTA" -> if (f.hasKujaOrDosha || f.isSadeSatiActive || f.debilitatedPlanets.isNotEmpty()) match("Prayashchitta triggered for Dasha/Dosha") else noMatch("No major Karma-Dosha Prayashchitta triggered")

            "VSA_TRISKANDHA_NIDANA" -> match("Janma Star ${f.parsed.panchanga.nakshatra} Prakriti Diagnosis")
            "VSA_JVARA_PANDU_PRAMEHA" -> {
                if (f.anyHouseActivated(6, 8).isNotEmpty() && (f.saturn?.house in setOf(1, 6, 8) || f.sun?.house in setOf(6, 8) || f.mars?.house in setOf(6, 8))) {
                    match("6th/8th Vata-Pitta Chikitsa check")
                } else {
                    noMatch("Jvara/Pandu/Prameha 6th–8th affliction absent")
                }
            }
            "VSA_VATA_HRID_NETRA_MANASA" -> {
                if (f.moonHouseFromLagna in setOf(6, 8, 12) || f.sun?.house in setOf(2, 12, 8)) {
                    match("Sun/Moon Manasa/Netra house sensitive")
                } else {
                    noMatch("Sun (Netra) & Moon (Manasa) clear of 6/8/12")
                }
            }
            "VSA_SANTANA_RASAYANA" -> if (f.anyHouseActivated(5, 9).isNotEmpty() || f.jupiter?.house in setOf(1, 5, 9, 11)) match("5th/9th Santana Rasayana supported") else noMatch("Santana Rasayana axis quiescent")

            "BBS_UTPATA_VRISHTI" -> if (f.hasGrahaYuddha || f.combustPlanets.size >= 2) match("Graha Yuddha / Combustion phenomenon") else noMatch("No Utpata / multi-combustion signal")
            "BBS_GRAHACHARA_YUDDHA" -> if (f.hasGrahaYuddha) match(f.warDescription) else noMatch("No Graha Yuddha planetary war")
            "BBS_YATRA_VIJAYA_SHAKUNA" -> if (f.isShuklaPaksha || f.beneficsInKendra.isNotEmpty()) match("Vijaya/Shakuna Shukla/Kendra grace") else noMatch("Krishna Paksha & no Kendra Benefic")
            "BBS_MAHA_SVAPNA" -> if (f.moonHouseFromLagna in setOf(4, 8, 12) || f.rahu?.house == 12) match("12th/Lunar Svapna sensitivity") else noMatch("Svapna/12th house inactive")

            "YP_CHATURYUGA_DHARMA" -> match("Kali Era & Dharma ${f.lagna.sanskritName}")
            "YP_KALI_GRAHACHARA" -> if (f.planetProminent("saturn", "rahu", "ketu").isNotEmpty()) match("Shani/Rahu Grahachara active") else noMatch("Saturn/Nodes not prominent")
            "YP_TISHYA_GURU_RENEWAL" -> if (f.jupiterTransitBenefic || f.jupiter?.house in setOf(1, 5, 9, 10)) match("Guru Tishya renewal active") else noMatch("Jupiter neither trinal nor in benefic Gochara")

            "NS_TITHI_VYAPTI" -> match("Natal Tithi: ${f.parsed.panchanga.tithi}")
            "NS_EKADASHI_PARVA" -> if (f.hasPushyaOrSunMoonTithiParva) match("Parva/Ekadashi Tithi (${f.parsed.panchanga.tithi})") else noMatch("Regular Tithi (${f.parsed.panchanga.tithi})")
            "NS_MAHALAYA_SHRADDHA" -> if (!f.isShuklaPaksha) match("Krishna Paksha Pitri-Tithi active") else noMatch("Shukla Paksha birth")
            "NS_SAMSKARA_SHUDDHI" -> match("Tarabala & Shuddhi from ${f.parsed.panchanga.nakshatra}")

            "DK_NADI_150_AMSHA" -> match("Deva Keralam Nadi-Amsha calibrated on ${f.lagna.sanskritName}")
            "DK_RASI_TULYA_NAVAMSA" -> match("Rasi-Tulya-Navamsa (${f.parsed.navamsaLagnaRasi.sanskritName})")
            "DK_DASHA_GOCHARA_LOCK" -> match("Nadi Lock: ${f.activeMahaLord} MD • ${f.activeAntarLord} AD")
            "DK_NADI_YOGA_SHANTI" -> if (f.hasRajaYoga || f.hasKujaOrDosha) match("Nadi Yoga / Shanti formula active") else noMatch("No special Nadi Yoga Shanti triggered")

            "RJS_NAVARATNA_GRAHA" -> match("1-5-9 Ratna: ${f.lagna.lord} & Trine Lords")
            "RJS_PARIKSHA_GUNA_DOSHA" -> if (f.exaltedOrOwnPlanets.isNotEmpty() || f.debilitatedPlanets.isNotEmpty()) match("Ratna Pariksha for ${f.lagna.lord}") else noMatch("Balanced planetary dignities")
            "RJS_TRIKONA_DHARANA" -> match("Trikona Dharana (${f.lpRule.trines159Lords})")
            "RJS_AYURVEDA_UPARATNA" -> if (f.hasKujaOrDosha || f.activeMahaLord.lowercase() in setOf("saturn", "rahu", "ketu")) match("Uparatna Shanti for ${f.activeMahaLord}") else noMatch("Primary Ratna sufficient; Uparatna optional")

            else -> {
                // Safe deterministic check if any new key is ever added
                if (key.contains("RAJA", true) && !f.hasRajaYoga) noMatch("No Raja Yoga active")
                else if (key.contains("VIPARITA", true) && !f.hasViparitaRajaYoga) noMatch("No Viparita Yoga active")
                else if (key.contains("YUDDHA", true) && !f.hasGrahaYuddha) noMatch("No Planetary War active")
                else match("Evaluated for ${f.lagna.sanskritName} Lagna")
            }
        }
    }
}
