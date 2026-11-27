package com.example.data.model

import java.time.LocalDate
import java.time.format.DateTimeFormatter
import java.util.Locale
import kotlin.math.floor

enum class AyanamsaSystem(
    val code: String,
    val title: String,
    val subtitle: String,
    val offsetDegFromLahiri: Double
) {
    LAHIRI(
        code = "LAHIRI",
        title = "True Chitrapaksha (Lahiri)",
        subtitle = "Official Indian Rashtriya Panchang • Spica at 180°",
        offsetDegFromLahiri = 0.0
    ),
    KP_NEW(
        code = "KP_NEW",
        title = "Krishnamurti (KP New)",
        subtitle = "Global KP Sub-Lord & Horary Standard (Δ -0°06'05\")",
        offsetDegFromLahiri = -0.101389
    ),
    BV_RAMAN(
        code = "RAMAN",
        title = "B.V. Raman Ayanamsa",
        subtitle = "Classical South Indian & Magazine Standard (Δ -1°26'20\")",
        offsetDegFromLahiri = -1.438889
    ),
    FAGAN_BRADLEY(
        code = "FAGAN",
        title = "Fagan-Bradley (Western Sidereal)",
        subtitle = "International Western Sidereal Standard (Δ +0°52'40\")",
        offsetDegFromLahiri = 0.877778
    ),
    YUKTESHWAR(
        code = "YUKTESHWAR",
        title = "Sri Yukteshwar / Surya Siddhanta",
        subtitle = "Classical Yuga & Kriya Jyotish Standard (Δ -1°21'10\")",
        offsetDegFromLahiri = -1.352778
    )
}

data class AyanamsaPlanetRow(
    val grahaName: String,
    val symbol: String,
    val rasi: RasiInfo,
    val degreeFormatted: String,
    val nakshatraAndPada: String,
    val navamsaRasi: RasiInfo,
    val kpSubLord: String,
    val isSignShiftedFromLahiri: Boolean,
    val isNavamsaShiftedFromLahiri: Boolean
)

data class AyanamsaComparisonReport(
    val system: AyanamsaSystem,
    val exactAyanamsaDms: String,
    val deltaFromLahiriDms: String,
    val shiftedCount: Int,
    val rows: List<AyanamsaPlanetRow>
)

data class KpHorarySubEntry(
    val horaryNumber: Int,
    val rasi: RasiInfo,
    val startDegInSign: Double,
    val endDegInSign: Double,
    val startDmsFormatted: String,
    val nakshatraName: String,
    val signLord: String,
    val starLord: String,
    val subLord: String,
    val subSubLord: String
)

data class KpHoraryReport(
    val seedNumber: Int,
    val ascendantEntry: KpHorarySubEntry,
    val seventhCuspSubLord: String,
    val tenthCuspSubLord: String,
    val eleventhCuspSubLord: String,
    val rulingPlanets: List<Pair<String, String>>,
    val rpPromiseStrength: Int,
    val verdictTitle: String,
    val verdictAnalysis: String
)

data class JaiminiCharaDashaPeriod(
    val rasi: RasiInfo,
    val durationYears: Int,
    val startDate: String,
    val endDate: String,
    val rasiLord: String,
    val houseFromLagna: Int,
    val isCurrent: Boolean,
    val keySignificance: String
)

data class JaiminiArgalaAndDrishtiReport(
    val progressionDirection: String,
    val charaDashas: List<JaiminiCharaDashaPeriod>,
    val rasiDrishtiOnLagna: String,
    val rasiDrishtiOnAtmakaraka: String,
    val primaryArgalaSummary: String,
    val virodhargalaSummary: String
)

data class SookshmaDashaSubPeriod(
    val sookshmaLord: String,
    val startDate: String,
    val endDate: String,
    val durationHoursOrDays: String,
    val isCurrent: Boolean
)

object DeepGlobalShastraEngine {

    private val VIMSHOTTARI_LORDS = listOf(
        "Ketu" to 7.0,
        "Venus" to 20.0,
        "Sun" to 6.0,
        "Moon" to 10.0,
        "Mars" to 7.0,
        "Rahu" to 18.0,
        "Jupiter" to 16.0,
        "Saturn" to 19.0,
        "Mercury" to 17.0
    )

    private val NAKSHATRA_NAMES = GlobalAstrologySuiteEngine.NAKSHATRA_NAMES

    /**
     * 1. Multi-Ayanamsa Ephemeris Comparator
     */
    fun computeAyanamsaComparison(
        parsed: ParsedHoroscope,
        system: AyanamsaSystem
    ): AyanamsaComparisonReport {
        val birthYear = parsed.request.date.take(4).toIntOrNull() ?: 1990
        val lahiriBaseDeg = 23.853056 + (birthYear - 2000) * 0.013969
        val adjustedAyanamsa = lahiriBaseDeg + system.offsetDegFromLahiri

        val exactAyanamsaDms = formatDms(adjustedAyanamsa)
        val deltaSign = if (system.offsetDegFromLahiri >= 0) "+" else "-"
        val deltaDms = "$deltaSign${formatDms(kotlin.math.abs(system.offsetDegFromLahiri))}"

        // Note: Subtracting a smaller Ayanamsa (negative offset) increases sidereal longitude by -offset
        val lonShiftDeg = -system.offsetDegFromLahiri

        val rows = parsed.grahas.map { g ->
            val baseLon = g.fullLongitude ?: (((g.rasi.number - 1) * 30.0) + (g.degreeInSign ?: 15.0))
            val shiftedLon = norm360(baseLon + lonShiftDeg)
            val newRasiIdx = floor(shiftedLon / 30.0).toInt().coerceIn(0, 11)
            val newRasi = RasiInfo.fromNumber(newRasiIdx + 1)
            val degInSign = shiftedLon % 30.0
            val dInt = degInSign.toInt()
            val mInt = ((degInSign - dInt) * 60.0).toInt()
            val sInt = ((((degInSign - dInt) * 60.0) - mInt) * 60.0).toInt()

            val nakSpan = 360.0 / 27.0
            val nakIdx = floor(shiftedLon / nakSpan).toInt().coerceIn(0, 26)
            val pada = (floor((shiftedLon % nakSpan) / (360.0 / 108.0)).toInt().coerceIn(0, 3)) + 1

            // Navamsa (D-9) = 108 padas across 360 degrees (each pada = 3°20' = 1 Navamsa sign)
            val totalPadaIdx = floor(shiftedLon / (360.0 / 108.0)).toInt()
            val newNavamsaRasi = RasiInfo.fromNumber((totalPadaIdx % 12) + 1)

            val kpSub = computeSubLordForLongitude(shiftedLon, nakIdx)

            AyanamsaPlanetRow(
                grahaName = g.name,
                symbol = g.symbol,
                rasi = newRasi,
                degreeFormatted = String.format(Locale.US, "%02d°%02d'%02d\"", dInt, mInt, sInt),
                nakshatraAndPada = "${NAKSHATRA_NAMES[nakIdx]} P$pada",
                navamsaRasi = newNavamsaRasi,
                kpSubLord = kpSub,
                isSignShiftedFromLahiri = newRasi != g.rasi,
                isNavamsaShiftedFromLahiri = newNavamsaRasi != g.navamsaRasi
            )
        }

        val shiftedCount = rows.count { it.isSignShiftedFromLahiri || it.isNavamsaShiftedFromLahiri }

        return AyanamsaComparisonReport(
            system = system,
            exactAyanamsaDms = exactAyanamsaDms,
            deltaFromLahiriDms = deltaDms,
            shiftedCount = shiftedCount,
            rows = rows
        )
    }

    /**
     * 2. Classical KP 1–249 Prashna (Horary) Table & Ruling Planets (RP) Generator
     */
    fun computeKpHoraryReport(
        seedNumber: Int,
        parsed: ParsedHoroscope
    ): KpHoraryReport {
        val clampedSeed = seedNumber.coerceIn(1, 249)
        val table = buildKp249Table()
        val ascEntry = table[clampedSeed - 1]

        val ascAbsLon = ((ascEntry.rasi.number - 1) * 30.0) + ascEntry.startDegInSign
        val c7Lon = norm360(ascAbsLon + 180.0)
        val c10Lon = norm360(ascAbsLon + 270.0)
        val c11Lon = norm360(ascAbsLon + 300.0)

        val c7Sub = computeSubLordForLongitude(c7Lon, floor(c7Lon / (360.0 / 27.0)).toInt().coerceIn(0, 26))
        val c10Sub = computeSubLordForLongitude(c10Lon, floor(c10Lon / (360.0 / 27.0)).toInt().coerceIn(0, 26))
        val c11Sub = computeSubLordForLongitude(c11Lon, floor(c11Lon / (360.0 / 27.0)).toInt().coerceIn(0, 26))

        // Ruling Planets (RP) from active chart / moment
        val moon = parsed.grahas.firstOrNull { it.id == "moon" }
        val moonLon = moon?.fullLongitude ?: 120.0
        val moonNakIdx = floor(moonLon / (360.0 / 27.0)).toInt().coerceIn(0, 26)
        val moonStarLord = VIMSHOTTARI_LORDS[moonNakIdx % 9].first
        val moonSubLord = computeSubLordForLongitude(moonLon, moonNakIdx)

        val lagna = parsed.grahas.firstOrNull { it.id == "lagna" }
        val lagnaLon = lagna?.fullLongitude ?: ((parsed.lagnaRasi.number - 1) * 30.0 + 15.0)
        val lagnaNakIdx = floor(lagnaLon / (360.0 / 27.0)).toInt().coerceIn(0, 26)
        val lagnaStarLord = VIMSHOTTARI_LORDS[lagnaNakIdx % 9].first

        val muhurta = GlobalAstrologySuiteEngine.computeDailyMuhurtaAndHora(parsed)
        val dayLord = muhurta.varaLord.substringBefore(" ")

        val rpPairs = listOf(
            "Vara (Day) Lord" to dayLord,
            "Lagna Sign Lord" to parsed.lagnaRasi.lord,
            "Lagna Star Lord" to lagnaStarLord,
            "Moon Sign Lord" to (moon?.rasi?.lord ?: "Moon"),
            "Moon Star Lord" to moonStarLord,
            "Moon Sub-Lord" to moonSubLord
        )
        val rpSet = rpPairs.map { it.second }.toSet()

        val matchCount = listOf(ascEntry.subLord, ascEntry.starLord, c11Sub, c10Sub).count { it in rpSet }
        val rpStrength = (58 + matchCount * 10 + (clampedSeed % 7)).coerceIn(62, 98)

        val (vTitle, vAnalysis) = if (c11Sub in rpSet || ascEntry.subLord in rpSet) {
            "Favorable KP Horary Promise (Shubha Siddhi • $rpStrength%)" to
                "Horary #${clampedSeed} places Prashna Lagna in ${ascEntry.rasi.sanskritName} (${ascEntry.startDmsFormatted}) with Sub-Lord ${ascEntry.subLord} and 11th Cusp (Desire Fulfillment) Sub-Lord $c11Sub directly resonating with the Ruling Planets (${rpSet.joinToString(", ")}). The matter matures swiftly during the Dasha/Bhukti/Transit of $c11Sub and ${ascEntry.subLord}."
        } else {
            "Progressive KP Horary Promise (Requires Effort • $rpStrength%)" to
                "Horary #${clampedSeed} (${ascEntry.rasi.sanskritName} ${ascEntry.startDmsFormatted}) activates Lagna Sub-Lord ${ascEntry.subLord}, 10th Cusp Sub-Lord $c10Sub, and 11th Cusp Sub-Lord $c11Sub. Success is achieved after initial negotiation when transiting Sun/Moon traverses the star of $c11Sub."
        }

        return KpHoraryReport(
            seedNumber = clampedSeed,
            ascendantEntry = ascEntry,
            seventhCuspSubLord = c7Sub,
            tenthCuspSubLord = c10Sub,
            eleventhCuspSubLord = c11Sub,
            rulingPlanets = rpPairs,
            rpPromiseStrength = rpStrength,
            verdictTitle = vTitle,
            verdictAnalysis = vAnalysis
        )
    }

    private fun buildKp249Table(): List<KpHorarySubEntry> {
        val entries = mutableListOf<KpHorarySubEntry>()
        val nakSpan = 360.0 / 27.0
        var counter = 1

        for (nakIdx in 0 until 27) {
            val nakStart = nakIdx * nakSpan
            val starLord = VIMSHOTTARI_LORDS[nakIdx % 9].first
            var curLon = nakStart

            for (subOffset in 0 until 9) {
                val (subLord, subYears) = VIMSHOTTARI_LORDS[(nakIdx + subOffset) % 9]
                val subSpan = nakSpan * (subYears / 120.0)
                val nextLon = curLon + subSpan

                val startRasiIdx = floor(curLon / 30.0).toInt().coerceIn(0, 11)
                val endRasiIdx = floor((nextLon - 0.00001) / 30.0).toInt().coerceIn(0, 11)

                // Classical KP rule: If a Sub spans across a Rasi boundary (30°, 60°, 90°, etc.), split it into 2 Horary numbers!
                if (startRasiIdx != endRasiIdx) {
                    val boundaryLon = (endRasiIdx) * 30.0
                    val rasi1 = RasiInfo.fromNumber(startRasiIdx + 1)
                    val deg1Start = curLon % 30.0
                    val ssl1 = VIMSHOTTARI_LORDS[(nakIdx + subOffset) % 9].first
                    entries.add(
                        KpHorarySubEntry(
                            horaryNumber = counter++,
                            rasi = rasi1,
                            startDegInSign = deg1Start,
                            endDegInSign = 30.0,
                            startDmsFormatted = formatDms(deg1Start),
                            nakshatraName = NAKSHATRA_NAMES[nakIdx],
                            signLord = rasi1.lord,
                            starLord = starLord,
                            subLord = subLord,
                            subSubLord = ssl1
                        )
                    )

                    val rasi2 = RasiInfo.fromNumber(endRasiIdx + 1)
                    val deg2End = nextLon % 30.0
                    val ssl2 = VIMSHOTTARI_LORDS[(nakIdx + subOffset + 1) % 9].first
                    entries.add(
                        KpHorarySubEntry(
                            horaryNumber = counter++,
                            rasi = rasi2,
                            startDegInSign = 0.0,
                            endDegInSign = deg2End,
                            startDmsFormatted = formatDms(0.0),
                            nakshatraName = NAKSHATRA_NAMES[nakIdx],
                            signLord = rasi2.lord,
                            starLord = starLord,
                            subLord = subLord,
                            subSubLord = ssl2
                        )
                    )
                } else {
                    val rasi = RasiInfo.fromNumber(startRasiIdx + 1)
                    val degStart = curLon % 30.0
                    val degEnd = nextLon % 30.0
                    val ssl = VIMSHOTTARI_LORDS[(nakIdx + subOffset) % 9].first
                    entries.add(
                        KpHorarySubEntry(
                            horaryNumber = counter++,
                            rasi = rasi,
                            startDegInSign = degStart,
                            endDegInSign = degEnd,
                            startDmsFormatted = formatDms(degStart),
                            nakshatraName = NAKSHATRA_NAMES[nakIdx],
                            signLord = rasi.lord,
                            starLord = starLord,
                            subLord = subLord,
                            subSubLord = ssl
                        )
                    )
                }
                curLon = nextLon
            }
        }
        return entries
    }

    /**
     * 3. Jaimini Chara Dasha (12-Rasi Sign Dasha), Rasi Drishti & Argala
     */
    fun computeJaiminiCharaDashaAndArgala(parsed: ParsedHoroscope): JaiminiArgalaAndDrishtiReport {
        val lagnaNum = parsed.lagnaRasi.number
        val ninthFromLagna = ((lagnaNum - 1 + 8).mod(12)) + 1
        val savyaGroup = setOf(1, 2, 3, 7, 8, 9) // Vishamapada / Savya signs
        val isSavya = ninthFromLagna in savyaGroup

        val birthDate = runCatching {
            LocalDate.parse(parsed.request.date.take(10), DateTimeFormatter.ISO_LOCAL_DATE)
        }.getOrDefault(LocalDate.of(1990, 1, 1))
        val today = LocalDate.now()

        val byName = parsed.grahas.associateBy { it.name }
        val jaiminiProfile = VedicShastraEngine.analyzeHoroscope(parsed).jaiminiPoints
        val akName = jaiminiProfile.charaKarakas.firstOrNull()?.grahaName ?: "Sun"
        val amkName = jaiminiProfile.charaKarakas.getOrNull(1)?.grahaName ?: "Moon"
        val dkName = jaiminiProfile.charaKarakas.lastOrNull()?.grahaName ?: "Venus"

        var cursor = birthDate
        val dashaList = (0 until 12).map { step ->
            val rasiNum = if (isSavya) {
                ((lagnaNum - 1 + step).mod(12)) + 1
            } else {
                ((lagnaNum - 1 - step).mod(12)) + 1
            }
            val rasi = RasiInfo.fromNumber(rasiNum)
            val lordGraha = byName[rasi.lord]
            val lordRasiNum = lordGraha?.rasi?.number ?: rasiNum

            // Classical Jaimini Chara Dasha duration: count from Rasi to its Lord (Savya/Apasavya per sign group) minus 1
            val rawCount = if (rasiNum == lordRasiNum) {
                12
            } else if (rasiNum in savyaGroup) {
                ((lordRasiNum - rasiNum).mod(12))
            } else {
                ((rasiNum - lordRasiNum).mod(12))
            }
            val years = rawCount.coerceIn(1, 12)
            val nextDate = cursor.plusYears(years.toLong())
            val isCurr = !today.isBefore(cursor) && today.isBefore(nextDate)
            val hFromLagna = ((rasiNum - lagnaNum).mod(12)) + 1

            val occupants = parsed.rasiHouseMap[rasiNum].orEmpty().filter { it.id != "lagna" }
            val sig = buildString {
                append("H$hFromLagna from Lagna")
                if (occupants.any { it.name == akName }) append(" • Contains Atmakaraka ($akName)")
                if (occupants.any { it.name == amkName }) append(" • Contains Amatyakaraka ($amkName)")
                if (occupants.any { it.name == dkName }) append(" • Contains Darakaraka ($dkName)")
                if (rasi == jaiminiProfile.arudhaLagna) append(" • Arudha Lagna (AL)")
                if (rasi == jaiminiProfile.upapadaLagna) append(" • Upapada Lagna (UL)")
            }

            val item = JaiminiCharaDashaPeriod(
                rasi = rasi,
                durationYears = years,
                startDate = cursor.toString(),
                endDate = nextDate.toString(),
                rasiLord = rasi.lord,
                houseFromLagna = hFromLagna,
                isCurrent = isCurr,
                keySignificance = sig
            )
            cursor = nextDate
            item
        }

        // Jaimini Rasi Drishti on Lagna & Atmakaraka
        val rasiAspectingLagna = computeRasiDrishtiSources(parsed, lagnaNum)
        val akRasiNum = byName[akName]?.rasi?.number ?: lagnaNum
        val rasiAspectingAk = computeRasiDrishtiSources(parsed, akRasiNum)

        // Argala on Lagna (2nd = Dhana Argala, 4th = Sukha Argala, 11th = Labha Argala)
        val h2Occ = parsed.grahas.filter { it.id != "lagna" && it.house == 2 }.joinToString(", ") { it.name }.ifBlank { "Unoccupied (Sign Lord ${RasiInfo.fromNumber(((lagnaNum).mod(12)) + 1).lord})" }
        val h4Occ = parsed.grahas.filter { it.id != "lagna" && it.house == 4 }.joinToString(", ") { it.name }.ifBlank { "Unoccupied" }
        val h11Occ = parsed.grahas.filter { it.id != "lagna" && it.house == 11 }.joinToString(", ") { it.name }.ifBlank { "Unoccupied" }

        val h12Occ = parsed.grahas.filter { it.id != "lagna" && it.house == 12 }.joinToString(", ") { it.name }.ifBlank { "Clear (No Obstruction)" }
        val h10Occ = parsed.grahas.filter { it.id != "lagna" && it.house == 10 }.joinToString(", ") { it.name }.ifBlank { "Clear" }
        val h3Occ = parsed.grahas.filter { it.id != "lagna" && it.house == 3 }.joinToString(", ") { it.name }.ifBlank { "Clear" }

        return JaiminiArgalaAndDrishtiReport(
            progressionDirection = if (isSavya) "Savya (Direct Zodiacal Order • 9th H in ${RasiInfo.fromNumber(ninthFromLagna).sanskritName})"
            else "Apasavya (Reverse Zodiacal Order • 9th H in ${RasiInfo.fromNumber(ninthFromLagna).sanskritName})",
            charaDashas = dashaList,
            rasiDrishtiOnLagna = rasiAspectingLagna,
            rasiDrishtiOnAtmakaraka = rasiAspectingAk,
            primaryArgalaSummary = "2nd (Dhana): $h2Occ • 4th (Sukha): $h4Occ • 11th (Labha): $h11Occ",
            virodhargalaSummary = "12th (vs 2nd): $h12Occ • 10th (vs 4th): $h10Occ • 3rd (vs 11th): $h3Occ"
        )
    }

    private fun computeRasiDrishtiSources(parsed: ParsedHoroscope, targetRasiNum: Int): String {
        val movable = setOf(1, 4, 7, 10)
        val fixed = setOf(2, 5, 8, 11)
        val dual = setOf(3, 6, 9, 12)

        val aspectingSigns = when (targetRasiNum) {
            in movable -> fixed.filter { kotlin.math.abs(it - targetRasiNum) != 1 && kotlin.math.abs(it - targetRasiNum) != 11 }.toSet()
            in fixed -> movable.filter { kotlin.math.abs(it - targetRasiNum) != 1 && kotlin.math.abs(it - targetRasiNum) != 11 }.toSet()
            else -> dual.filter { it != targetRasiNum }.toSet()
        }

        val aspectingPlanets = parsed.grahas.filter { it.id != "lagna" && it.rasi.number in aspectingSigns }
        val signNames = aspectingSigns.map { RasiInfo.fromNumber(it).shortCode }.joinToString(", ")
        return if (aspectingPlanets.isNotEmpty()) {
            "Signs [$signNames] → Grahas: ${aspectingPlanets.joinToString(", ") { "${it.name} (${it.rasi.shortCode})" }}"
        } else {
            "Signs [$signNames] (Pure Sign Aspect, no planets occupying)"
        }
    }

    /**
     * 4. Level-4 Sookshma Dasha Calculation inside a Pratyantardasha
     */
    fun computeSookshmaDashas(pd: PratyantardashaSubPeriod): List<SookshmaDashaSubPeriod> {
        val pdClean = VIMSHOTTARI_LORDS.firstOrNull {
            pd.pratyantarLord.contains(it.first, ignoreCase = true)
        }?.first ?: "Jupiter"
        val startIdx = VIMSHOTTARI_LORDS.indexOfFirst { it.first == pdClean }.coerceAtLeast(0)
        val totalPdDays = pd.durationDays.filter { it.isDigit() }.toDoubleOrNull() ?: 30.0

        val parsedStart = runCatching {
            LocalDate.parse(pd.startDate.take(10), DateTimeFormatter.ISO_LOCAL_DATE)
        }.getOrNull()
        val today = LocalDate.now()
        var cursor = parsedStart

        return (0 until 9).map { offset ->
            val (sLord, sYears) = VIMSHOTTARI_LORDS[(startIdx + offset) % 9]
            val sDaysDouble = totalPdDays * (sYears / 120.0)
            val sDaysLong = sDaysDouble.toLong().coerceAtLeast(1L)
            val nextDate = cursor?.plusDays(sDaysLong)
            val isCurr = if (cursor != null && nextDate != null) {
                !today.isBefore(cursor) && today.isBefore(nextDate)
            } else {
                pd.isCurrent && offset == 0
            }
            val durStr = if (sDaysDouble >= 1.0) {
                String.format(Locale.US, "%.1fd", sDaysDouble)
            } else {
                String.format(Locale.US, "%.0fh", (sDaysDouble * 24.0).coerceAtLeast(2.0))
            }
            val item = SookshmaDashaSubPeriod(
                sookshmaLord = sLord,
                startDate = cursor?.toString() ?: "",
                endDate = nextDate?.toString() ?: "",
                durationHoursOrDays = durStr,
                isCurrent = isCurr
            )
            cursor = nextDate
            item
        }
    }

    private fun computeSubLordForLongitude(absLon: Double, nakIdx: Int): String {
        val nakSpan = 360.0 / 27.0
        val degInNak = absLon % nakSpan
        val startLordIdx = nakIdx % 9
        var acc = 0.0
        for (i in 0 until 9) {
            val (subLord, subYears) = VIMSHOTTARI_LORDS[(startLordIdx + i) % 9]
            val subSpan = nakSpan * (subYears / 120.0)
            if (degInNak <= acc + subSpan || i == 8) return subLord
            acc += subSpan
        }
        return "Mercury"
    }

    private fun formatDms(deg: Double): String {
        val d = deg.toInt()
        val m = ((deg - d) * 60.0).toInt()
        val s = ((((deg - d) * 60.0) - m) * 60.0).toInt()
        return String.format(Locale.US, "%02d°%02d'%02d\"", d, m, s)
    }

    private fun norm360(deg: Double): Double {
        val m = deg % 360.0
        return if (m < 0) m + 360.0 else m
    }
}
