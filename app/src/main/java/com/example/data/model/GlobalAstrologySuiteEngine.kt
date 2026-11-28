package com.example.data.model

import java.time.LocalDate
import java.time.format.DateTimeFormatter
import java.util.Locale
import kotlin.math.abs
import kotlin.math.cos
import kotlin.math.floor
import kotlin.math.sin

data class PratyantardashaSubPeriod(
    val mahaLord: String,
    val bhuktiLord: String,
    val pratyantarLord: String,
    val startDate: String,
    val endDate: String,
    val durationDays: String,
    val isCurrent: Boolean
)

data class YoginiDashaPeriod(
    val yoginiName: String,
    val planetaryLord: String,
    val durationYears: Int,
    val startDate: String,
    val endDate: String,
    val nature: String,
    val isCurrent: Boolean
)

data class GocharaPlanetItem(
    val grahaName: String,
    val symbol: String,
    val transitRasi: RasiInfo,
    val transitDegreeFormatted: String,
    val transitNakshatra: String,
    val houseFromMoon: Int,
    val houseFromLagna: Int,
    val isBeneficFromMoon: Boolean,
    val isVedhaObstructed: Boolean,
    val vedhaByPlanet: String?,
    val moorthiType: String,
    val savBindusInSign: Int,
    val effectNote: String
)

data class GocharaTransitSummary(
    val referenceDate: String,
    val ayanamsaFormatted: String,
    val sadeSatiStatus: String,
    val sadeSatiPhaseDetail: String,
    val isSadeSatiOrDhaiyaActive: Boolean,
    val jupiterTransitSummary: String,
    val rahuKetuAxisSummary: String,
    val auspiciousTransitCount: Int,
    val planets: List<GocharaPlanetItem>
)

data class PartnerKundliProfile(
    val id: String,
    val name: String,
    val moonRasi: RasiInfo,
    val nakshatraIndex: Int, // 0..26
    val pada: Int, // 1..4
    val marsHouse: Int // 1..12
)

data class KootaScoreItem(
    val kootaName: String,
    val domain: String,
    val brideAttribute: String,
    val groomAttribute: String,
    val obtainedPoints: Double,
    val maxPoints: Double,
    val pariharaOrNote: String
)

data class AshtakootaMatchReport(
    val partnerName: String,
    val partnerMoonRasi: RasiInfo,
    val partnerNakshatra: String,
    val totalPoints: Double,
    val maxPoints: Double = 36.0,
    val compatibilityVerdict: String,
    val manglikCompatibilityNote: String,
    val kootas: List<KootaScoreItem>
)

data class KpCuspItem(
    val houseNumber: Int,
    val cuspRasi: RasiInfo,
    val cuspDegreeFormatted: String,
    val signLord: String,
    val starLord: String,
    val subLord: String,
    val subSubLord: String,
    val primarySignificators: String,
    val bhavaMatter: String
)

data class MuddaDashaItem(
    val lord: String,
    val durationDays: Int,
    val startDate: String,
    val endDate: String
)

data class VarshaphalSummary(
    val targetYear: Int,
    val nativeAge: Int,
    val solarReturnDate: String,
    val varshaLagna: RasiInfo,
    val munthaRasi: RasiInfo,
    val munthaHouseFromNatalLagna: Int,
    val munthaLord: String,
    val varsheshwaraLord: String,
    val yearThemeSummary: String,
    val muddaDashas: List<MuddaDashaItem>
)

data class ChoghadiyaSlot(
    val name: String,
    val ruler: String,
    val timeWindow: String,
    val quality: String,
    val isAuspicious: Boolean
)

data class DailyMuhurtaSummary(
    val varaName: String,
    val varaLord: String,
    val rahuKaal: String,
    val yamagandaKaal: String,
    val gulikaKaal: String,
    val abhijitMuhurta: String,
    val brahmaMuhurta: String,
    val activeHoraLord: String,
    val dayChoghadiyas: List<ChoghadiyaSlot>
)

object GlobalAstrologySuiteEngine {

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

    val NAKSHATRA_NAMES = listOf(
        "Ashwini", "Bharani", "Krittika", "Rohini", "Mrigashira", "Ardra",
        "Punarvasu", "Pushya", "Ashlesha", "Magha", "Purva Phalguni", "Uttara Phalguni",
        "Hasta", "Chitra", "Swati", "Vishakha", "Anuradha", "Jyeshtha",
        "Mula", "Purva Ashadha", "Uttara Ashadha", "Shravana", "Dhanishta", "Shatabhisha",
        "Purva Bhadrapada", "Uttara Bhadrapada", "Revati"
    )

    val PARTNER_PRESETS = listOf(
        PartnerKundliProfile("priya", "Priya Nair (Rohini • Vrishabha)", RasiInfo.TAURUS, 3, 2, 3),
        PartnerKundliProfile("ananya", "Ananya Verma (Hasta • Kanya)", RasiInfo.VIRGO, 12, 1, 9),
        PartnerKundliProfile("meera", "Meera Iyer (Pushya • Karka)", RasiInfo.CANCER, 7, 3, 11),
        PartnerKundliProfile("kavya", "Kavya Patel (Revati • Meena)", RasiInfo.PISCES, 26, 4, 7),
        PartnerKundliProfile("rohan", "Rohan Deshmukh (Swati • Tula)", RasiInfo.LIBRA, 14, 2, 10),
        PartnerKundliProfile("vikram", "Vikram Singh (Magha • Simha)", RasiInfo.LEO, 9, 1, 1)
    )

    /**
     * 1. Pratyantardasha (Level-3 PD) Exact Proportional Calculation
     */
    fun computePratyantardashas(antardasha: AntardashaSubPeriod): List<PratyantardashaSubPeriod> {
        val mahaClean = VIMSHOTTARI_LORDS.firstOrNull {
            antardasha.mahaLord.contains(it.first, ignoreCase = true)
        }?.first ?: "Jupiter"
        val bhuktiClean = VIMSHOTTARI_LORDS.firstOrNull {
            antardasha.bhuktiLord.contains(it.first, ignoreCase = true)
        }?.first ?: "Jupiter"

        val mahaIdx = VIMSHOTTARI_LORDS.indexOfFirst { it.first == mahaClean }.coerceAtLeast(0)
        val bhuktiIdx = VIMSHOTTARI_LORDS.indexOfFirst { it.first == bhuktiClean }.coerceAtLeast(0)

        val mahaYears = VIMSHOTTARI_LORDS[mahaIdx].second
        val bhuktiYears = VIMSHOTTARI_LORDS[bhuktiIdx].second
        // Total Antardasha days = (mahaYears * bhuktiYears / 120.0) * 365.25
        val totalAntardashaDays = ((mahaYears * bhuktiYears) / 120.0) * 365.25

        val parsedStart = runCatching {
            LocalDate.parse(antardasha.startDate.take(10), DateTimeFormatter.ISO_LOCAL_DATE)
        }.getOrNull()

        val today = LocalDate.now()
        var cursorDate = parsedStart
        val list = mutableListOf<PratyantardashaSubPeriod>()

        for (offset in 0 until 9) {
            val (pdLord, pdYears) = VIMSHOTTARI_LORDS[(bhuktiIdx + offset) % 9]
            val pdDaysDouble = totalAntardashaDays * (pdYears / 120.0)
            val pdDaysLong = pdDaysDouble.toLong().coerceAtLeast(1L)

            val sStr = cursorDate?.toString() ?: "PD ${offset + 1}"
            val nextDate = cursorDate?.plusDays(pdDaysLong)
            val eStr = nextDate?.toString() ?: ""

            val isCurrentPd = if (cursorDate != null && nextDate != null) {
                !today.isBefore(cursorDate) && today.isBefore(nextDate)
            } else {
                antardasha.isCurrent && offset == 0
            }

            list.add(
                PratyantardashaSubPeriod(
                    mahaLord = mahaClean,
                    bhuktiLord = bhuktiClean,
                    pratyantarLord = pdLord,
                    startDate = sStr,
                    endDate = eStr,
                    durationDays = "${pdDaysLong}d",
                    isCurrent = isCurrentPd
                )
            )
            cursorDate = nextDate
        }
        return list
    }

    /**
     * 2. Classical 36-Year Yogini Dasha Cycle from Janma Nakshatra
     * Formula: Starting Yogini = (NakshatraNumber + 3) mod 8
     */
    fun computeYoginiDashas(parsed: ParsedHoroscope): List<YoginiDashaPeriod> {
        data class YoginiMeta(val name: String, val lord: String, val years: Int, val nature: String)
        val yoginis = listOf(
            YoginiMeta("Mangala", "Moon", 1, "Auspicious purity, mental peace & new beginnings"),
            YoginiMeta("Pingala", "Sun", 2, "Solar vitality, administrative discipline & fire"),
            YoginiMeta("Dhanya", "Jupiter", 3, "Abundant wealth, wisdom, dharma & expansion"),
            YoginiMeta("Bhramari", "Mars", 4, "Dynamic travel, enterprise & decisive courage"),
            YoginiMeta("Bhadrika", "Mercury", 5, "Intellectual honors, trade, eloquence & allies"),
            YoginiMeta("Ulka", "Saturn", 6, "Deep karmictapasya, perseverance & structural duty"),
            YoginiMeta("Siddha", "Venus", 7, "Fulfillment of desires, relationships & luxury"),
            YoginiMeta("Sankata", "Rahu", 8, "Sudden transformation, foreign breakthroughs &upaya")
        )

        val moon = parsed.grahas.firstOrNull { it.id == "moon" }
        val moonAbsLon = moon?.fullLongitude
            ?: (((moon?.rasi?.number ?: 1) - 1) * 30.0 + (moon?.degreeInSign ?: 15.0))
        val nakSpan = 360.0 / 27.0
        val nakIndex0 = floor(moonAbsLon / nakSpan).toInt().coerceIn(0, 26)
        val nakNumber1 = nakIndex0 + 1
        val fractionRemaining = (1.0 - ((moonAbsLon % nakSpan) / nakSpan)).coerceIn(0.08, 1.0)

        // Classical rule: (NakshatraNumber + 3) mod 8; if 0 -> 8th (Sankata)
        val startYoginiIdx = ((nakNumber1 + 3 - 1) % 8).coerceIn(0, 7)

        val birthDate = runCatching {
            LocalDate.parse(parsed.request.date.take(10), DateTimeFormatter.ISO_LOCAL_DATE)
        }.getOrDefault(LocalDate.of(1990, 1, 1))
        val today = LocalDate.now()

        val result = mutableListOf<YoginiDashaPeriod>()
        var cursor = birthDate

        // Generate 2 full 36-year cycles (16 periods = 72 years coverage) so current period is highlighted
        for (step in 0 until 16) {
            val yMeta = yoginis[(startYoginiIdx + step) % 8]
            val days = if (step == 0) {
                (yMeta.years * 365.25 * fractionRemaining).toLong().coerceAtLeast(30L)
            } else {
                (yMeta.years * 365.25).toLong()
            }
            val next = cursor.plusDays(days)
            val isCurr = !today.isBefore(cursor) && today.isBefore(next)
            result.add(
                YoginiDashaPeriod(
                    yoginiName = yMeta.name,
                    planetaryLord = yMeta.lord,
                    durationYears = yMeta.years,
                    startDate = cursor.toString(),
                    endDate = next.toString(),
                    nature = yMeta.nature,
                    isCurrent = isCurr
                )
            )
            cursor = next
        }
        return result
    }

    /**
     * 3. Live Gochara (Real-Time Sidereal Planetary Transits), Vedha, Moorthi Nirnaya & Sade Sati
     */
    fun computeLiveGochara(
        parsed: ParsedHoroscope,
        referenceDate: LocalDate = LocalDate.now()
    ): GocharaTransitSummary {
        val jd = toJulianDay(referenceDate.year, referenceDate.monthValue, referenceDate.dayOfMonth, 12.0)
        val t = (jd - 2451545.0) / 36525.0 // Julian centuries from J2000.0

        // True Lahiri (Chitrapaksha) Ayanamsa at referenceDate
        val ayanamsa = 23.853056 + (50.290966 / 3600.0) * (t * 100.0)
        val ayanamsaDeg = ayanamsa.toInt()
        val ayanamsaMin = ((ayanamsa - ayanamsaDeg) * 60.0).toInt()
        val ayanamsaSec = ((((ayanamsa - ayanamsaDeg) * 60.0) - ayanamsaMin) * 60.0).toInt()

        // Geocentric Sun & Moon tropical longitudes (Meeus low-precision analytical series)
        val sunMeanAnom = 357.52911 + 35999.05029 * t
        val sunTrop = norm360(
            280.46646 + 36000.76983 * t +
                1.914602 * sinRad(sunMeanAnom) +
                0.019993 * sinRad(2.0 * sunMeanAnom)
        )
        val moonTrop = norm360(218.3165 + 481267.8813 * t + 6.2886 * sinRad(134.963 + 477198.8675 * t))

        // Earth heliocentric polar coordinates for heliocentric -> geocentric conversion
        val earthHelioLon = norm360(sunTrop + 180.0)
        val earthR = 1.00014 - 0.01671 * cosRad(sunMeanAnom)
        val earthX = earthR * cosRad(earthHelioLon)
        val earthY = earthR * sinRad(earthHelioLon)

        fun helioToGeo(helioLon: Double, meanAnom: Double, semiMajorAu: Double, ecc: Double): Double {
            val trueAnom = meanAnom + (2.0 * ecc * 57.2957795) * sinRad(meanAnom)
            val r = semiMajorAu * (1.0 - ecc * ecc) / (1.0 + ecc * cosRad(trueAnom))
            val xGeo = r * cosRad(helioLon) - earthX
            val yGeo = r * sinRad(helioLon) - earthY
            return norm360(Math.toDegrees(kotlin.math.atan2(yGeo, xGeo)))
        }

        val marsM = 19.373 + 19139.858 * t
        val marsHelio = norm360(355.433 + 19140.2993 * t + 10.691 * sinRad(marsM))
        val marsTrop = helioToGeo(marsHelio, marsM, 1.52368, 0.09340)

        val mercM = 174.7948 + 149472.515 * t
        val mercHelio = norm360(252.2509 + 149472.6746 * t + 23.440 * sinRad(mercM))
        val mercTrop = helioToGeo(mercHelio, mercM, 0.38710, 0.20563)

        val jupM = 20.020 + 3034.696 * t
        val jupHelio = norm360(34.3515 + 3034.9057 * t + 5.555 * sinRad(jupM))
        val jupTrop = helioToGeo(jupHelio, jupM, 5.20260, 0.04849)

        val venM = 50.416 + 58517.803 * t
        val venHelio = norm360(181.9798 + 58517.8156 * t + 0.7758 * sinRad(venM))
        val venTrop = helioToGeo(venHelio, venM, 0.72333, 0.00677)

        val satM = 317.020 + 1221.551 * t
        val satHelio = norm360(50.0774 + 1222.1138 * t + 6.406 * sinRad(satM))
        val satTrop = helioToGeo(satHelio, satM, 9.55491, 0.05551)

        val rahuTrop = norm360(125.04452 - 1934.136261 * t)
        val ketuTrop = norm360(rahuTrop + 180.0)

        val siderealMap = listOf(
            Triple("Sun", "☉", norm360(sunTrop - ayanamsa)),
            Triple("Moon", "☽", norm360(moonTrop - ayanamsa)),
            Triple("Mars", "♂", norm360(marsTrop - ayanamsa)),
            Triple("Mercury", "☿", norm360(mercTrop - ayanamsa)),
            Triple("Jupiter", "♃", norm360(jupTrop - ayanamsa)),
            Triple("Venus", "♀", norm360(venTrop - ayanamsa)),
            Triple("Saturn", "♄", norm360(satTrop - ayanamsa)),
            Triple("Rahu", "☊", norm360(rahuTrop - ayanamsa)),
            Triple("Ketu", "☋", norm360(ketuTrop - ayanamsa))
        )

        val natalMoonRasiNum = parsed.grahas.firstOrNull { it.id == "moon" }?.rasi?.number ?: parsed.lagnaRasi.number
        val natalLagnaRasiNum = parsed.lagnaRasi.number
        val savSummary = VedicShastraEngine.analyzeHoroscope(parsed).ashtakavarga
        val savByRasi = savSummary.houseBindus.associate { it.rasi.number to it.bindus }

        // Classical Gochara Benefic Houses -> Vedha Obstruction House from Natal Moon
        val vedhaTable: Map<String, Map<Int, Int>> = mapOf(
            "Sun" to mapOf(3 to 9, 6 to 12, 10 to 4, 11 to 5),
            "Moon" to mapOf(1 to 5, 3 to 9, 6 to 12, 7 to 2, 10 to 4, 11 to 8),
            "Mars" to mapOf(3 to 12, 6 to 9, 11 to 5),
            "Mercury" to mapOf(2 to 5, 4 to 3, 6 to 9, 8 to 1, 10 to 8, 11 to 12),
            "Jupiter" to mapOf(2 to 12, 5 to 4, 7 to 3, 9 to 10, 11 to 8),
            "Venus" to mapOf(1 to 8, 2 to 7, 3 to 1, 4 to 10, 5 to 9, 8 to 5, 9 to 11, 11 to 6, 12 to 3),
            "Saturn" to mapOf(3 to 12, 6 to 9, 11 to 5),
            "Rahu" to mapOf(3 to 12, 6 to 9, 11 to 5),
            "Ketu" to mapOf(3 to 12, 6 to 9, 11 to 5)
        )

        val transitHousesFromMoon: Map<String, Int> = siderealMap.associate { (name, _, lon) ->
            val rasiNum = (floor(lon / 30.0).toInt().coerceIn(0, 11)) + 1
            val hFromMoon = ((rasiNum - natalMoonRasiNum).mod(12)) + 1
            name to hFromMoon
        }

        val transitItems = siderealMap.map { (name, symbol, lon) ->
            val rasiIdx = floor(lon / 30.0).toInt().coerceIn(0, 11)
            val rasi = RasiInfo.fromNumber(rasiIdx + 1)
            val degInSign = lon % 30.0
            val dInt = degInSign.toInt()
            val mInt = ((degInSign - dInt) * 60.0).toInt()
            val nakIdx = floor(lon / (360.0 / 27.0)).toInt().coerceIn(0, 26)
            val pada = (floor((lon % (360.0 / 27.0)) / (360.0 / 108.0)).toInt().coerceIn(0, 3)) + 1

            val hMoon = ((rasi.number - natalMoonRasiNum).mod(12)) + 1
            val hLagna = ((rasi.number - natalLagnaRasiNum).mod(12)) + 1
            val beneficMap = vedhaTable[name].orEmpty()
            val isNaturalBeneficHouse = beneficMap.containsKey(hMoon)

            // Check if any planet occupies the Vedha house (accounting for Sun-Saturn and Moon-Mercury exception)
            val vedhaHouse = beneficMap[hMoon]
            val obstructingPlanet = if (vedhaHouse != null) {
                transitHousesFromMoon.entries.firstOrNull { (otherName, otherHouse) ->
                    otherName != name &&
                        otherHouse == vedhaHouse &&
                        !isVedhaException(name, otherName) &&
                        otherName !in setOf("Rahu", "Ketu")
                }?.key
            } else null

            val isEffectiveBenefic = isNaturalBeneficHouse && obstructingPlanet == null

            // Classical Moorthi Nirnaya (Gold = 1,6,11; Silver = 2,5,9; Copper = 3,7,10; Iron = 4,8,12)
            val moorthi = when (hMoon) {
                1, 6, 11 -> "Suvarna (Gold • 100%)"
                2, 5, 9 -> "Rajata (Silver • 75%)"
                3, 7, 10 -> "Tamra (Copper • 50%)"
                else -> "Loha (Iron • 25%)"
            }

            val savBindus = savByRasi[rasi.number] ?: 28
            val effect = when {
                isEffectiveBenefic && savBindus >= 30 -> "Highly auspicious Shukla Gochara backed by $savBindus SAV bindus."
                isEffectiveBenefic -> "Favorable transit in ${hMoon}th from Janma Rasi; unobstructed results."
                isNaturalBeneficHouse && obstructingPlanet != null -> "Benefic ${hMoon}th transit obstructed (Vedha) by $obstructingPlanet in H$vedhaHouse."
                savBindus >= 31 -> "Challenging ${hMoon}th house transit cushioned by strong $savBindus SAV bindus."
                else -> "Requires mindfulness & Upaya during ${hMoon}th house passage from Moon."
            }

            GocharaPlanetItem(
                grahaName = name,
                symbol = symbol,
                transitRasi = rasi,
                transitDegreeFormatted = String.format(Locale.US, "%02d°%02d'", dInt, mInt),
                transitNakshatra = "${NAKSHATRA_NAMES[nakIdx]} P$pada",
                houseFromMoon = hMoon,
                houseFromLagna = hLagna,
                isBeneficFromMoon = isEffectiveBenefic,
                isVedhaObstructed = obstructingPlanet != null,
                vedhaByPlanet = obstructingPlanet,
                moorthiType = moorthi,
                savBindusInSign = savBindus,
                effectNote = effect
            )
        }

        val saturnItem = transitItems.first { it.grahaName == "Saturn" }
        val jupiterItem = transitItems.first { it.grahaName == "Jupiter" }
        val rahuItem = transitItems.first { it.grahaName == "Rahu" }
        val ketuItem = transitItems.first { it.grahaName == "Ketu" }

        val (sadeSatiTitle, sadeSatiDetail, isSadeSatiActive) = when (saturnItem.houseFromMoon) {
            12 -> Triple(
                "Shani Sade Sati: Rising Phase (1st Dhaiya)",
                "Transiting Saturn in ${saturnItem.transitRasi.sanskritName} (12th from Natal Moon) initiates karmic restructuring, global travel & spiritual discipline.",
                true
            )
            1 -> Triple(
                "Shani Sade Sati: Peak Phase (Janma Shani)",
                "Transiting Saturn in ${saturnItem.transitRasi.sanskritName} (1st from Natal Moon) forges deep resilience, maturity & long-term career authority.",
                true
            )
            2 -> Triple(
                "Shani Sade Sati: Setting Phase (Final Dhaiya)",
                "Transiting Saturn in ${saturnItem.transitRasi.sanskritName} (2nd from Natal Moon) consolidates family responsibilities and financial prudence.",
                true
            )
            4 -> Triple(
                "Kantaka Shani (4th House Dhaiya)",
                "Transiting Saturn in ${saturnItem.transitRasi.sanskritName} (4th from Moon) activates domestic/property shifts and career perseverance.",
                true
            )
            8 -> Triple(
                "Ashtama Shani (8th House Dhaiya)",
                "Transiting Saturn in ${saturnItem.transitRasi.sanskritName} (8th from Moon) calls for health mindfulness, patience & Saturday Shani Upayas.",
                true
            )
            else -> Triple(
                "Free from Shani Sade Sati & Dhaiya",
                "Transiting Saturn is in ${saturnItem.transitRasi.sanskritName} (${saturnItem.houseFromMoon}th from Natal Moon), free from Sade Sati or Dhaiya pressure.",
                false
            )
        }

        return GocharaTransitSummary(
            referenceDate = referenceDate.toString(),
            ayanamsaFormatted = String.format(Locale.US, "%d°%02d'%02d\" (Lahiri)", ayanamsaDeg, ayanamsaMin, ayanamsaSec),
            sadeSatiStatus = sadeSatiTitle,
            sadeSatiPhaseDetail = sadeSatiDetail,
            isSadeSatiOrDhaiyaActive = isSadeSatiActive,
            jupiterTransitSummary = "Guru in ${jupiterItem.transitRasi.sanskritName} (H${jupiterItem.houseFromMoon} from Moon • ${jupiterItem.savBindusInSign} Bindus)",
            rahuKetuAxisSummary = "Rahu in ${rahuItem.transitRasi.shortCode} (H${rahuItem.houseFromMoon}) / Ketu in ${ketuItem.transitRasi.shortCode} (H${ketuItem.houseFromMoon})",
            auspiciousTransitCount = transitItems.count { it.isBeneficFromMoon },
            planets = transitItems
        )
    }

    private fun isVedhaException(p1: String, p2: String): Boolean {
        val pair = setOf(p1, p2)
        return pair == setOf("Sun", "Saturn") || pair == setOf("Moon", "Mercury")
    }

    /**
     * 4. Classical 36-Point Ashtakoota Guna Milan (Kundli Matching / Synastry)
     */
    fun computeAshtakootaMatch(
        primary: ParsedHoroscope,
        partner: PartnerKundliProfile
    ): AshtakootaMatchReport {
        val moonA = primary.grahas.firstOrNull { it.id == "moon" }
        val rasiA = moonA?.rasi ?: primary.lagnaRasi
        val lonA = moonA?.fullLongitude ?: ((rasiA.number - 1) * 30.0 + (moonA?.degreeInSign ?: 15.0))
        val nakIdxA = floor(lonA / (360.0 / 27.0)).toInt().coerceIn(0, 26)
        val marsHouseA = primary.grahas.firstOrNull { it.id == "mars" }?.house ?: 3

        val rasiB = partner.moonRasi
        val nakIdxB = partner.nakshatraIndex.coerceIn(0, 26)
        val marsHouseB = partner.marsHouse

        // 1. Varna Koota (Max 1.0)
        // Rank: Brahmin(4) > Kshatriya(3) > Vaishya(2) > Shudra(1)
        val varnaRankA = rasiVarnaRank(rasiA)
        val varnaRankB = rasiVarnaRank(rasiB)
        val varnaScore = if (varnaRankA >= varnaRankB) 1.0 else 0.0
        val koota1 = KootaScoreItem(
            kootaName = "1. Varna Koota",
            domain = "Spiritual & Ego Compatibility",
            brideAttribute = rasiVarnaLabel(rasiB),
            groomAttribute = rasiVarnaLabel(rasiA),
            obtainedPoints = varnaScore,
            maxPoints = 1.0,
            pariharaOrNote = if (varnaScore == 1.0) "Harmonious intellectual & dharmic wavelength." else "Minor ego outlook difference; balanced via mutual respect."
        )

        // 2. Vashya Koota (Max 2.0)
        val vashyaA = rasiVashyaGroup(rasiA)
        val vashyaB = rasiVashyaGroup(rasiB)
        val vashyaScore = when {
            vashyaA == vashyaB -> 2.0
            (vashyaA == "Manava" && vashyaB == "Chatushpada") || (vashyaB == "Manava" && vashyaA == "Chatushpada") -> 1.0
            (vashyaA == "Manava" && vashyaB == "Jalachara") || (vashyaB == "Manava" && vashyaA == "Jalachara") -> 1.5
            vashyaA == "Vanachara" || vashyaB == "Vanachara" -> 0.5
            else -> 1.0
        }
        val koota2 = KootaScoreItem(
            kootaName = "2. Vashya Koota",
            domain = "Mutual Magnetism & Devotion",
            brideAttribute = vashyaB,
            groomAttribute = vashyaA,
            obtainedPoints = vashyaScore,
            maxPoints = 2.0,
            pariharaOrNote = "Measures natural emotional bonding and domestic cooperation."
        )

        // 3. Tara (Dina) Koota (Max 3.0)
        val countAtoB = ((nakIdxB - nakIdxA).mod(27) + 1) % 9
        val countBtoA = ((nakIdxA - nakIdxB).mod(27) + 1) % 9
        val badTaras = setOf(3, 5, 7) // Vipat(3), Pratyak(5), Naidhana(7)
        val isAtoBGood = countAtoB !in badTaras
        val isBtoAGood = countBtoA !in badTaras
        val taraScore = when {
            isAtoBGood && isBtoAGood -> 3.0
            isAtoBGood || isBtoAGood -> 1.5
            else -> 0.0
        }
        val koota3 = KootaScoreItem(
            kootaName = "3. Tara (Dina) Koota",
            domain = "Longevity, Destiny & Nakshatra Harmony",
            brideAttribute = NAKSHATRA_NAMES[nakIdxB],
            groomAttribute = NAKSHATRA_NAMES[nakIdxA],
            obtainedPoints = taraScore,
            maxPoints = 3.0,
            pariharaOrNote = "Derived from mutual Janma Nakshatra Navatara (9-star) resonance."
        )

        // 4. Yoni Koota (Max 4.0)
        val yoniA = nakshatraYoniAnimal(nakIdxA)
        val yoniB = nakshatraYoniAnimal(nakIdxB)
        val swornEnemies = setOf(
            setOf("Horse", "Buffalo"),
            setOf("Elephant", "Lion"),
            setOf("Goat", "Monkey"),
            setOf("Serpent", "Mongoose"),
            setOf("Hound", "Deer"),
            setOf("Feline", "Rodent"),
            setOf("Bull", "Tiger")
        )
        val yoniScore = when {
            yoniA == yoniB -> 4.0
            swornEnemies.contains(setOf(yoniA, yoniB)) -> 0.0
            yoniGroupFriendly(yoniA, yoniB) -> 3.0
            else -> 2.0
        }
        val koota4 = KootaScoreItem(
            kootaName = "4. Yoni Koota",
            domain = "Intimacy & Biological Temperament",
            brideAttribute = yoniB,
            groomAttribute = yoniA,
            obtainedPoints = yoniScore,
            maxPoints = 4.0,
            pariharaOrNote = if (yoniScore >= 3.0) "Strong instinctive & physical affinity." else "Moderate temperament difference."
        )

        // 5. Graha Maitri Koota (Max 5.0)
        val lordA = rasiA.lord
        val lordB = rasiB.lord
        val maitriScore = computeGrahaMaitriPoints(lordA, lordB)
        val koota5 = KootaScoreItem(
            kootaName = "5. Graha Maitri Koota",
            domain = "Psychological & Rasi Lord Friendship",
            brideAttribute = "${rasiB.sanskritName} ($lordB)",
            groomAttribute = "${rasiA.sanskritName} ($lordA)",
            obtainedPoints = maitriScore,
            maxPoints = 5.0,
            pariharaOrNote = "Evaluates Naisargika Maitri (planetary friendship) between Moon sign lords."
        )

        // 6. Gana Koota (Max 6.0)
        val ganaA = nakshatraGanaType(nakIdxA)
        val ganaB = nakshatraGanaType(nakIdxB)
        val ganaScore = when {
            ganaA == ganaB -> 6.0
            (ganaA == "Deva" && ganaB == "Manushya") || (ganaB == "Deva" && ganaA == "Manushya") -> 5.0
            (ganaA == "Deva" && ganaB == "Rakshasa") || (ganaB == "Deva" && ganaA == "Rakshasa") -> 1.0
            else -> 0.0
        }
        val koota6 = KootaScoreItem(
            kootaName = "6. Gana Koota",
            domain = "Core Behavioral & Social Values",
            brideAttribute = "$ganaB Gana",
            groomAttribute = "$ganaA Gana",
            obtainedPoints = ganaScore,
            maxPoints = 6.0,
            pariharaOrNote = if (ganaScore == 0.0 && maitriScore >= 4.0) "Gana difference mitigated by strong Graha Maitri." else "Reflects daily lifestyle and temperament alignment."
        )

        // 7. Bhakoot (Rasi) Koota (Max 7.0)
        val dist = ((rasiB.number - rasiA.number).mod(12)) + 1
        val isAuspiciousBhakoot = dist in setOf(1, 3, 4, 7, 10, 11)
        val hasBhakootParihara = !isAuspiciousBhakoot && (lordA == lordB || maitriScore >= 4.0)
        val bhakootScore = when {
            isAuspiciousBhakoot -> 7.0
            hasBhakootParihara -> 7.0
            else -> 0.0
        }
        val bhakootRatio = when (dist) {
            1 -> "1/1 (Same Sign)"
            2, 12 -> "2/12 (Dwidwadasha)"
            3, 11 -> "3/11 (Trishadaya)"
            4, 10 -> "4/10 (Kendra)"
            5, 9 -> "5/9 (Navapanchama)"
            6, 8 -> "6/8 (Shadashtaka)"
            else -> "7/7 (Samasaptama)"
        }
        val koota7 = KootaScoreItem(
            kootaName = "7. Bhakoot Koota",
            domain = "Family Prosperity & Emotional Flow",
            brideAttribute = rasiB.sanskritName,
            groomAttribute = "$bhakootRatio (${rasiA.sanskritName})",
            obtainedPoints = bhakootScore,
            maxPoints = 7.0,
            pariharaOrNote = if (hasBhakootParihara) "Classical Bhakoot Parihara active via Rasi Lord friendship ($lordA–$lordB)." else "Governs mutual financial growth and domestic auspiciousness."
        )

        // 8. Nadi Koota (Max 8.0)
        val nadiA = nakshatraNadiType(nakIdxA)
        val nadiB = nakshatraNadiType(nakIdxB)
        val isDifferentNadi = nadiA != nadiB
        // Classical Nadi Dosha Parihara: Same Rasi but different Nakshatra, OR same Nakshatra but different Rasi
        val hasNadiParihara = !isDifferentNadi && (
            (rasiA == rasiB && nakIdxA != nakIdxB) ||
                (nakIdxA == nakIdxB && rasiA != rasiB)
            )
        val nadiScore = if (isDifferentNadi || hasNadiParihara) 8.0 else 0.0
        val koota8 = KootaScoreItem(
            kootaName = "8. Nadi Koota",
            domain = "Ayurvedic Prana, Genetics & Vitality",
            brideAttribute = nadiB,
            groomAttribute = nadiA,
            obtainedPoints = nadiScore,
            maxPoints = 8.0,
            pariharaOrNote = when {
                isDifferentNadi -> "Distinct Nadis ($nadiA & $nadiB) ensure optimal Tridosha & genetic vitality."
                hasNadiParihara -> "Same Nadi ($nadiA) receives classical Rasi/Nakshatra Parihara cancellation."
                else -> "Nadi Aikya ($nadiA); Maha Mrityunjaya & Swarna Dana recommended if proceeding."
            }
        )

        val kootas = listOf(koota1, koota2, koota3, koota4, koota5, koota6, koota7, koota8)
        val total = kootas.sumOf { it.obtainedPoints }

        val verdict = when {
            total >= 28.0 -> "Uttama Milan (Exceptional Compatibility • ${String.format(Locale.US, "%.1f", total)}/36)"
            total >= 24.0 -> "Shubha Milan (Very Good Compatibility • ${String.format(Locale.US, "%.1f", total)}/36)"
            total >= 18.0 -> "Madhyama Milan (Approved Compatibility • ${String.format(Locale.US, "%.1f", total)}/36)"
            else -> "Adhama Milan (Requires Upaya & D-9 Review • ${String.format(Locale.US, "%.1f", total)}/36)"
        }

        val isManglikA = marsHouseA in setOf(1, 2, 4, 7, 8, 12)
        val isManglikB = marsHouseB in setOf(1, 2, 4, 7, 8, 12)
        val manglikNote = when {
            !isManglikA && !isManglikB -> "Both charts are Non-Manglik (Mars in H$marsHouseA & H$marsHouseB) — 100% Kuja Dosha harmony."
            isManglikA && isManglikB -> "Mutual Manglik Balancing (Mars in H$marsHouseA & H$marsHouseB) cancels Kuja Dosha per classical Parashari rules."
            else -> "Asymmetric Kuja placement (H$marsHouseA vs H$marsHouseB); mitigated if total Gunas ≥ 24 or Jupiter aspects Mars."
        }

        return AshtakootaMatchReport(
            partnerName = partner.name,
            partnerMoonRasi = rasiB,
            partnerNakshatra = "${NAKSHATRA_NAMES[nakIdxB]} (Pada ${partner.pada})",
            totalPoints = total,
            compatibilityVerdict = verdict,
            manglikCompatibilityNote = manglikNote,
            kootas = kootas
        )
    }

    /**
     * 5. Full KP (Krishnamurti Paddhati) 12-Bhava Cuspal Star Lord, Sub-Lord & Significator Matrix
     */
    fun computeKpCuspalMatrix(parsed: ParsedHoroscope): List<KpCuspItem> {
        val lagnaDegInSign = parsed.grahas.firstOrNull { it.id == "lagna" }?.degreeInSign ?: 15.0
        val lagnaAbsLon = ((parsed.lagnaRasi.number - 1) * 30.0) + lagnaDegInSign
        val latFactor = sinRad(parsed.request.latitude.coerceIn(-60.0, 60.0)) * 2.4

        val bhavaMatters = mapOf(
            1 to "Self, Vitality, Longevity & Physical Stature",
            2 to "Accumulated Wealth, Family, Speech & Banking",
            3 to "Courage, Contracts, Media, IT & Short Journeys",
            4 to "Real Estate, Vehicles, Mother, Education & Peace",
            5 to "Intelligence, Children, Speculation & Creativity",
            6 to "Competitive Victory, Service, Health & Litigation",
            7 to "Marriage, Business Partnerships & Public Dealings",
            8 to "Inheritance, Research, Occult & Sudden Gains",
            9 to "Higher Dharma, Global Travel, Fortune & Mentors",
            10 to "Career Authority, Profession, Fame & Honor",
            11 to "Fulfillment of Desires, Gains & Social Network",
            12 to "Foreign Residence, Investments, Moksha &Sleep"
        )

        val planetsWithoutLagna = parsed.grahas.filter { it.id != "lagna" }

        return (1..12).map { houseNum ->
            // Placidus-inspired semi-arc cuspal modulation around Ascendant-Midheaven axis
            val obliquityMod = when (houseNum) {
                1, 7 -> 0.0
                10, 4 -> -latFactor * 0.45
                2, 8 -> latFactor * 0.65
                3, 9 -> latFactor * 0.35
                5, 11 -> -latFactor * 0.35
                else -> -latFactor * 0.65
            }
            val cuspLon = norm360(lagnaAbsLon + (houseNum - 1) * 30.0 + obliquityMod)
            val rasiIdx = floor(cuspLon / 30.0).toInt().coerceIn(0, 11)
            val cuspRasi = RasiInfo.fromNumber(rasiIdx + 1)
            val degInSign = cuspLon % 30.0
            val d = degInSign.toInt()
            val m = ((degInSign - d) * 60.0).toInt()
            val s = ((((degInSign - d) * 60.0) - m) * 60.0).toInt()

            val nakSpan = 360.0 / 27.0
            val nakIdx = floor(cuspLon / nakSpan).toInt().coerceIn(0, 26)
            val starLord = VIMSHOTTARI_LORDS[nakIdx % 9].first

            val (subLord, subSubLord) = computeKpSubAndSubSubLord(cuspLon, nakIdx)

            // 4-Step KP Significators for this house:
            // (1) Planets in stars of occupants, (2) Occupants, (3) Planets in star of cusp sign lord, (4) Cusp sign lord
            val occupants = planetsWithoutLagna.filter { it.house == houseNum }
            val occupantNames = occupants.map { it.name }.toSet()
            val starOfOccupants = planetsWithoutLagna.filter { it.nakshatraLord in occupantNames }.map { it.shortLabel }
            val starOfSignLord = planetsWithoutLagna.filter { it.nakshatraLord == cuspRasi.lord }.map { it.shortLabel }

            val sigList = (starOfOccupants + occupants.map { it.shortLabel } + starOfSignLord + listOf(cuspRasi.lord.take(2)))
                .distinct()
                .joinToString(", ")

            KpCuspItem(
                houseNumber = houseNum,
                cuspRasi = cuspRasi,
                cuspDegreeFormatted = String.format(Locale.US, "%02d°%02d'%02d\"", d, m, s),
                signLord = cuspRasi.lord,
                starLord = starLord,
                subLord = subLord,
                subSubLord = subSubLord,
                primarySignificators = sigList,
                bhavaMatter = bhavaMatters[houseNum] ?: ""
            )
        }
    }

    private fun computeKpSubAndSubSubLord(absLon: Double, nakIdx: Int): Pair<String, String> {
        val nakSpan = 360.0 / 27.0
        val degInNak = absLon % nakSpan
        val startLordIdx = nakIdx % 9

        var acc = 0.0
        for (i in 0 until 9) {
            val (subLord, subYears) = VIMSHOTTARI_LORDS[(startLordIdx + i) % 9]
            val subSpan = nakSpan * (subYears / 120.0)
            if (degInNak <= acc + subSpan || i == 8) {
                val degInSub = (degInNak - acc).coerceAtLeast(0.0)
                val subStartIdx = (startLordIdx + i) % 9
                var sslAcc = 0.0
                var chosenSsl = subLord
                for (j in 0 until 9) {
                    val (sslLord, sslYears) = VIMSHOTTARI_LORDS[(subStartIdx + j) % 9]
                    val sslSpan = subSpan * (sslYears / 120.0)
                    if (degInSub <= sslAcc + sslSpan || j == 8) {
                        chosenSsl = sslLord
                        break
                    }
                    sslAcc += sslSpan
                }
                return subLord to chosenSsl
            }
            acc += subSpan
        }
        return "Mercury" to "Venus"
    }

    /**
     * 6. Varshaphal (Tajika Annual Solar Return Chart & Mudda Dasha)
     */
    fun computeVarshaphal(parsed: ParsedHoroscope, targetYear: Int): VarshaphalSummary {
        val birthDate = runCatching {
            LocalDate.parse(parsed.request.date.take(10), DateTimeFormatter.ISO_LOCAL_DATE)
        }.getOrDefault(LocalDate.of(1990, 1, 1))
        val age = (targetYear - birthDate.year).coerceAtLeast(0)

        // Classical Tajika Dhruvanka (~1 day 6 hours 9 minutes 9.5 seconds shift per solar year)
        val lagnaOffsetRasis = ((age * 5) + (age / 4)) % 12
        val varshaLagnaNum = ((parsed.lagnaRasi.number - 1 + lagnaOffsetRasis).mod(12)) + 1
        val varshaLagna = RasiInfo.fromNumber(varshaLagnaNum)

        // Classical Muntha Formula: Muntha advances 1 sign per completed year from Natal Lagna
        val munthaRasiNum = ((parsed.lagnaRasi.number - 1 + age).mod(12)) + 1
        val munthaRasi = RasiInfo.fromNumber(munthaRasiNum)
        val munthaHouse = ((munthaRasiNum - varshaLagnaNum).mod(12)) + 1

        // Varsheshwara (Year Lord) selected from Panchadhikari (Varsha Lagna Lord / Muntha Lord / Tri-Rasi / Din-Ratri Lord)
        val varsheshwara = if (munthaHouse in setOf(1, 2, 4, 5, 7, 9, 10, 11)) {
            munthaRasi.lord
        } else {
            varshaLagna.lord
        }

        val srDate = runCatching {
            LocalDate.of(targetYear, birthDate.monthValue, birthDate.dayOfMonth.coerceAtMost(28))
        }.getOrDefault(LocalDate.of(targetYear, 1, 1))

        // Tajika 1-Year Vimshottari Mudda Dasha (365 days proportioned across 9 lords)
        val birthNakIdx = floor(
            ((parsed.grahas.firstOrNull { it.id == "moon" }?.fullLongitude ?: 120.0) / (360.0 / 27.0))
        ).toInt().coerceIn(0, 26)
        val startMuddaIdx = (birthNakIdx + age) % 9

        var cursor = srDate
        val muddaList = (0 until 9).map { idx ->
            val (lord, yrs) = VIMSHOTTARI_LORDS[(startMuddaIdx + idx) % 9]
            val days = ((yrs / 120.0) * 365.25).toInt().coerceAtLeast(15)
            val next = cursor.plusDays(days.toLong())
            val item = MuddaDashaItem(
                lord = lord,
                durationDays = days,
                startDate = cursor.toString(),
                endDate = next.toString()
            )
            cursor = next
            item
        }

        val theme = when (munthaHouse) {
            1, 5, 9 -> "Auspicious Trikona Muntha (H$munthaHouse): High vitality, new initiatives, recognition & dharmic fortune."
            2, 10, 11 -> "Artha & Karma Muntha (H$munthaHouse): Career elevation, financial gains & executive accomplishments."
            4, 7 -> "Kendra Muntha (H$munthaHouse): Domestic harmony, alliances, property progress & public partnerships."
            3, 6 -> "Upachaya Muntha (H$munthaHouse): Victory over competition through bold effort and disciplined work."
            else -> "Transformative Muntha (H$munthaHouse): Prioritize health balance, research, spiritual sadhana & prudent budgeting."
        }

        return VarshaphalSummary(
            targetYear = targetYear,
            nativeAge = age,
            solarReturnDate = srDate.toString(),
            varshaLagna = varshaLagna,
            munthaRasi = munthaRasi,
            munthaHouseFromNatalLagna = munthaHouse,
            munthaLord = munthaRasi.lord,
            varsheshwaraLord = varsheshwara,
            yearThemeSummary = theme,
            muddaDashas = muddaList
        )
    }

    /**
     * 7. Daily Muhurta, Rahu Kaal, Yamaganda, Gulika, Hora & Choghadiya
     */
    fun computeDailyMuhurtaAndHora(parsed: ParsedHoroscope): DailyMuhurtaSummary {
        val vara = parsed.panchanga.vara
        // Classical 8-Fold Daytime Octants (assuming standard 06:00 - 18:00 local Equinoctial reference, 90m per octant)
        val octants = listOf(
            "06:00 – 07:30",
            "07:30 – 09:00",
            "09:00 – 10:30",
            "10:30 – 12:00",
            "12:00 – 13:30",
            "13:30 – 15:00",
            "15:00 – 16:30",
            "16:30 – 18:00"
        )

        val dayKey = vara.lowercase()
        val (varaLord, rahuIdx, yamaIdx, gulikaIdx) = when {
            dayKey.contains("sun") || dayKey.contains("ravi") -> listOf("Sun (Surya)", 7, 4, 6)
            dayKey.contains("mon") || dayKey.contains("soma") -> listOf("Moon (Chandra)", 1, 3, 5)
            dayKey.contains("tue") || dayKey.contains("mangal") || dayKey.contains("bhauma") -> listOf("Mars (Mangala)", 6, 2, 4)
            dayKey.contains("wed") || dayKey.contains("budha") -> listOf("Mercury (Budha)", 4, 1, 3)
            dayKey.contains("thu") || dayKey.contains("guru") -> listOf("Jupiter (Brihaspati)", 5, 0, 2)
            dayKey.contains("fri") || dayKey.contains("shukra") -> listOf("Venus (Shukra)", 3, 6, 1)
            else -> listOf("Saturn (Shani)", 2, 5, 0)
        }

        val rIdx = rahuIdx as Int
        val yIdx = yamaIdx as Int
        val gIdx = gulikaIdx as Int
        val vLordStr = varaLord as String

        // Planetary Hora at birth hour (Chaldean sequence: Sun, Venus, Mercury, Moon, Saturn, Jupiter, Mars)
        val chaldeanOrder = listOf("Sun", "Venus", "Mercury", "Moon", "Saturn", "Jupiter", "Mars")
        val dayStartHoraIdx = when {
            vLordStr.startsWith("Sun") -> 0
            vLordStr.startsWith("Venus") -> 1
            vLordStr.startsWith("Mercury") -> 2
            vLordStr.startsWith("Moon") -> 3
            vLordStr.startsWith("Saturn") -> 4
            vLordStr.startsWith("Jupiter") -> 5
            else -> 6
        }
        val birthHour = parsed.request.time.split(":").firstOrNull()?.toIntOrNull() ?: 6
        val hoursSinceSunrise = ((birthHour - 6).mod(24))
        val activeHora = chaldeanOrder[(dayStartHoraIdx + hoursSinceSunrise) % 7]

        // Classical Day Choghadiya sequence
        val choghadiyaCycle = listOf(
            Triple("Udveg", "Sun", false),
            Triple("Chal", "Venus", true),
            Triple("Labh", "Mercury", true),
            Triple("Amrit", "Moon", true),
            Triple("Kaal", "Saturn", false),
            Triple("Shubh", "Jupiter", true),
            Triple("Rog", "Mars", false)
        )
        val chogStartIdx = when {
            vLordStr.startsWith("Sun") -> 0
            vLordStr.startsWith("Moon") -> 3
            vLordStr.startsWith("Mars") -> 6
            vLordStr.startsWith("Mercury") -> 2
            vLordStr.startsWith("Jupiter") -> 5
            vLordStr.startsWith("Venus") -> 1
            else -> 4
        }

        val choghadiyas = (0 until 8).map { slotIdx ->
            val (cName, cRuler, isGood) = choghadiyaCycle[(chogStartIdx + slotIdx) % 7]
            val qual = when (cName) {
                "Amrit" -> "Best (Nectar • All Auspicious Works)"
                "Shubh" -> "Auspicious (Sacred Ceremonies & Marriage)"
                "Labh" -> "Gainful (Business, Wealth & Education)"
                "Chal" -> "Dynamic (Travel & Motion)"
                else -> "Avoid for New Launches"
            }
            ChoghadiyaSlot(
                name = cName,
                ruler = cRuler,
                timeWindow = octants[slotIdx],
                quality = qual,
                isAuspicious = isGood
            )
        }

        return DailyMuhurtaSummary(
            varaName = vara,
            varaLord = vLordStr,
            rahuKaal = octants[rIdx],
            yamagandaKaal = octants[yIdx],
            gulikaKaal = octants[gIdx],
            abhijitMuhurta = "11:36 – 12:24 (Midday Victory Window)",
            brahmaMuhurta = "04:24 – 05:12 (Pre-Dawn Meditation)",
            activeHoraLord = "$activeHora Hora (at ${parsed.request.time})",
            dayChoghadiyas = choghadiyas
        )
    }

    /**
     * 8. Full Shareable Global Horoscope & Shastra Report Generator
     */
    fun buildGlobalHoroscopeReportText(
        nativeName: String,
        parsed: ParsedHoroscope,
        aiSummary: String?
    ): String {
        val shastra = VedicShastraEngine.analyzeHoroscope(parsed)
        val gochara = computeLiveGochara(parsed)
        val kpCusps = computeKpCuspalMatrix(parsed)
        val varshaphal = computeVarshaphal(parsed, LocalDate.now().year)
        val muhurta = computeDailyMuhurtaAndHora(parsed)

        return buildString {
            appendLine("═══════════════════════════════════════════════════════════")
            appendLine("   JAGANNATHA HORA • GLOBAL VEDIC & KP SHASTRA DOSSIER")
            appendLine("═══════════════════════════════════════════════════════════")
            appendLine("Native: ${nativeName.ifBlank { "My Birth Chart" }}")
            appendLine("Birth Date & Time: ${parsed.request.date} at ${parsed.request.time} (${com.example.data.validation.BirthDataValidator.formatUtcOffset(parsed.request.timezone)})")
            appendLine("Location: ${parsed.request.place} (${parsed.request.latitude}°, ${parsed.request.longitude}°)")
            appendLine("Ephemeris: ${shastra.avakahada.julianDay} | LMT: ${shastra.avakahada.localMeanTimeOffset} | ${shastra.avakahada.ayanamsaStandard}")
            appendLine()
            appendLine("── 1. PANCHANGA & AVAKAHADA CHAKRA ──")
            appendLine("• Udaya Lagna (D-1): ${parsed.lagnaRasi.sanskritName} (${parsed.lagnaDegreeFormatted}) | Navamsa Lagna (D-9): ${parsed.navamsaLagnaRasi.sanskritName}")
            appendLine("• Chandra Rasi: ${parsed.panchanga.rasiOfMoon} | Janma Nakshatra: ${parsed.panchanga.nakshatra}")
            appendLine("• Vara: ${parsed.panchanga.vara} | Tithi: ${parsed.panchanga.tithi} | Yoga: ${parsed.panchanga.yoga} | Karana: ${parsed.panchanga.karana}")
            appendLine("• Avakahada: Varna=${shastra.avakahada.varna}, Vashya=${shastra.avakahada.vashya}, Yoni=${shastra.avakahada.yoni}, Gana=${shastra.avakahada.gana}, Nadi=${shastra.avakahada.nadi}, Paya=${shastra.avakahada.paya}")
            appendLine("• Muhurta Windows: Abhijit=${muhurta.abhijitMuhurta}, Rahu Kaal=${muhurta.rahuKaal}, Birth Hora=${muhurta.activeHoraLord}")
            appendLine()
            appendLine("── 2. GRAHA SPHUTA, KP SUB-LORDS & SHADBALA ──")
            parsed.grahas.forEach { g ->
                val m = shastra.planetMetrics[g.id]
                val shadbalaStr = if (m != null && g.id != "lagna") " | Shadbala: ${String.format(Locale.US, "%.2f", m.shadbalaRupas)}R (${m.shadbalaPercent}%) | KP Sub: ${m.kpSubLord}" else ""
                appendLine("• ${g.name.padEnd(9)} : ${g.rasi.sanskritName.padEnd(10)} H${g.house} (${g.formattedDegree}) | D-9: ${g.navamsaRasi.shortCode} | Star: ${g.nakshatra}$shadbalaStr")
            }
            appendLine()
            appendLine("── 3. JAIMINI CHARA KARAKAS & SPECIAL LAGNAS ──")
            shastra.jaiminiPoints.charaKarakas.forEach { ck ->
                appendLine("• ${ck.code.padEnd(4)} (${ck.sanskritTitle}): ${ck.grahaName} (${ck.degreeFormatted}) -> D-1 ${ck.rasiName} / D-9 ${ck.navamsaName}")
            }
            appendLine("• Arudha Lagna (AL): ${shastra.jaiminiPoints.arudhaLagna.sanskritName} | Upapada (UL): ${shastra.jaiminiPoints.upapadaLagna.sanskritName} | Indu Lagna: ${shastra.jaiminiPoints.induLagna.sanskritName} | Bhrigu Bindu: ${shastra.jaiminiPoints.bhriguBinduFormatted}")
            appendLine()
            appendLine("── 4. KP 12-BHAVA CUSPAL SUB-LORD MATRIX ──")
            kpCusps.forEach { c ->
                appendLine("• Cusp H${c.houseNumber.toString().padEnd(2)}: ${c.cuspRasi.shortCode} ${c.cuspDegreeFormatted} | Sign=${c.signLord}, Star=${c.starLord}, Sub=${c.subLord}, SSL=${c.subSubLord} | Sig: ${c.primarySignificators}")
            }
            appendLine()
            appendLine("── 5. LIVE GOCHARA TRANSITS & SADE SATI (${gochara.referenceDate}) ──")
            appendLine("• ${gochara.sadeSatiStatus}: ${gochara.sadeSatiPhaseDetail}")
            appendLine("• ${gochara.jupiterTransitSummary} | ${gochara.rahuKetuAxisSummary}")
            appendLine()
            appendLine("── 6. VARSHAPHAL (ANNUAL SOLAR RETURN ${varshaphal.targetYear} • AGE ${varshaphal.nativeAge}) ──")
            appendLine("• Varsha Lagna: ${varshaphal.varshaLagna.sanskritName} | Muntha: ${varshaphal.munthaRasi.sanskritName} (H${varshaphal.munthaHouseFromNatalLagna}) | Varsheshwara: ${varshaphal.varsheshwaraLord}")
            appendLine("• Outlook: ${varshaphal.yearThemeSummary}")
            if (!aiSummary.isNullOrBlank()) {
                appendLine()
                appendLine("── 7. GEMINI AI JYOTISH SYNTHESIS ──")
                appendLine(aiSummary)
            }
        }.trim()
    }

    // Helper Lookup Functions for Ashtakoota & Ephemeris
    private fun rasiVarnaRank(rasi: RasiInfo): Int = when (rasi) {
        RasiInfo.CANCER, RasiInfo.SCORPIO, RasiInfo.PISCES -> 4
        RasiInfo.ARIES, RasiInfo.LEO, RasiInfo.SAGITTARIUS -> 3
        RasiInfo.TAURUS, RasiInfo.VIRGO, RasiInfo.CAPRICORN -> 2
        else -> 1
    }

    private fun rasiVarnaLabel(rasi: RasiInfo): String = when (rasiVarnaRank(rasi)) {
        4 -> "Brahmin (Scholarly)"
        3 -> "Kshatriya (Executive)"
        2 -> "Vaishya (Commercial)"
        else -> "Shudra (Service)"
    }

    private fun rasiVashyaGroup(rasi: RasiInfo): String = when (rasi) {
        RasiInfo.ARIES, RasiInfo.TAURUS -> "Chatushpada"
        RasiInfo.GEMINI, RasiInfo.VIRGO, RasiInfo.LIBRA, RasiInfo.AQUARIUS -> "Manava"
        RasiInfo.CANCER, RasiInfo.PISCES, RasiInfo.CAPRICORN -> "Jalachara"
        RasiInfo.LEO -> "Vanachara"
        RasiInfo.SCORPIO -> "Keeta"
        RasiInfo.SAGITTARIUS -> "Manava"
    }

    private val NAK_YONI = listOf(
        "Horse", "Elephant", "Goat", "Serpent", "Serpent", "Hound",
        "Feline", "Goat", "Feline", "Rodent", "Rodent", "Bull",
        "Buffalo", "Tiger", "Buffalo", "Tiger", "Deer", "Deer",
        "Hound", "Monkey", "Mongoose", "Monkey", "Lion", "Horse",
        "Lion", "Bull", "Elephant"
    )

    private fun nakshatraYoniAnimal(idx: Int): String = NAK_YONI[idx.coerceIn(0, 26)]

    private fun yoniGroupFriendly(a: String, b: String): Boolean {
        val herbivores = setOf("Horse", "Elephant", "Goat", "Bull", "Buffalo", "Deer")
        return (a in herbivores && b in herbivores)
    }

    private val NAK_GANA = listOf(
        "Deva", "Manushya", "Rakshasa", "Manushya", "Deva", "Manushya",
        "Deva", "Deva", "Rakshasa", "Rakshasa", "Manushya", "Manushya",
        "Deva", "Rakshasa", "Deva", "Rakshasa", "Deva", "Rakshasa",
        "Rakshasa", "Manushya", "Manushya", "Deva", "Rakshasa", "Rakshasa",
        "Manushya", "Manushya", "Deva"
    )

    private fun nakshatraGanaType(idx: Int): String = NAK_GANA[idx.coerceIn(0, 26)]

    private val NAK_NADI = listOf(
        "Adi (Vata)", "Madhya (Pitta)", "Antya (Kapha)", "Antya (Kapha)", "Madhya (Pitta)", "Adi (Vata)",
        "Adi (Vata)", "Madhya (Pitta)", "Antya (Kapha)", "Adi (Vata)", "Madhya (Pitta)", "Antya (Kapha)",
        "Adi (Vata)", "Madhya (Pitta)", "Antya (Kapha)", "Antya (Kapha)", "Madhya (Pitta)", "Adi (Vata)",
        "Adi (Vata)", "Madhya (Pitta)", "Antya (Kapha)", "Antya (Kapha)", "Madhya (Pitta)", "Adi (Vata)",
        "Adi (Vata)", "Madhya (Pitta)", "Antya (Kapha)"
    )

    private fun nakshatraNadiType(idx: Int): String = NAK_NADI[idx.coerceIn(0, 26)]

    private fun computeGrahaMaitriPoints(lordA: String, lordB: String): Double {
        if (lordA == lordB) return 5.0
        val friends = mapOf(
            "Sun" to setOf("Moon", "Mars", "Jupiter"),
            "Moon" to setOf("Sun", "Mercury"),
            "Mars" to setOf("Sun", "Moon", "Jupiter"),
            "Mercury" to setOf("Sun", "Venus"),
            "Jupiter" to setOf("Sun", "Moon", "Mars"),
            "Venus" to setOf("Mercury", "Saturn"),
            "Saturn" to setOf("Mercury", "Venus")
        )
        val enemies = mapOf(
            "Sun" to setOf("Venus", "Saturn"),
            "Moon" to emptySet(),
            "Mars" to setOf("Mercury"),
            "Mercury" to setOf("Moon"),
            "Jupiter" to setOf("Mercury", "Venus"),
            "Venus" to setOf("Sun", "Moon"),
            "Saturn" to setOf("Sun", "Moon", "Mars")
        )
        val aToB = when {
            friends[lordA]?.contains(lordB) == true -> 1
            enemies[lordA]?.contains(lordB) == true -> -1
            else -> 0
        }
        val bToA = when {
            friends[lordB]?.contains(lordA) == true -> 1
            enemies[lordB]?.contains(lordA) == true -> -1
            else -> 0
        }
        return when (aToB + bToA) {
            2 -> 5.0
            1 -> 4.0
            0 -> if (aToB == 0 && bToA == 0) 3.0 else 1.0
            -1 -> 0.5
            else -> 0.0
        }
    }

    private fun toJulianDay(year: Int, month: Int, day: Int, utHours: Double): Double {
        var jy = year
        var jm = month
        if (jm <= 2) {
            jy -= 1
            jm += 12
        }
        val a = jy / 100
        val b = 2 - a + (a / 4)
        return floor(365.25 * (jy + 4716)) + floor(30.6001 * (jm + 1)) + day + (utHours / 24.0) + b - 1524.5
    }

    private fun norm360(deg: Double): Double {
        val m = deg % 360.0
        return if (m < 0) m + 360.0 else m
    }

    private fun sinRad(deg: Double): Double = sin(Math.toRadians(deg))

    private fun cosRad(deg: Double): Double = cos(Math.toRadians(deg))
}
