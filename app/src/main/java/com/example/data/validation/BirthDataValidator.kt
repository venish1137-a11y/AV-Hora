package com.example.data.validation

import com.example.data.model.HoroscopeRequest
import java.util.Locale
import kotlin.math.abs
import kotlin.math.floor
import kotlin.math.roundToInt

/**
 * Pure-Kotlin birth data validation, UTC time-zone conversion, and Julian Day utilities.
 *
 * Designed to avoid silent coercion of invalid dates/times (e.g., rejecting "2025-02-29",
 * "25:99:00", or "xx:yy" instead of defaulting to "00:00:00" or "1990-01-01") and to work
 * identically across JVM unit tests and Android API 24+ without requiring API 26 java.time.
 */
sealed interface BirthValidationResult {
    data class Valid(val request: HoroscopeRequest) : BirthValidationResult
    data class Invalid(val errors: List<String>) : BirthValidationResult {
        val primaryMessage: String get() = errors.firstOrNull() ?: "Invalid birth parameters."
    }
}

data class UtcConversionResult(
    val year: Int,
    val month: Int,
    val day: Int,
    val hour: Int,
    val minute: Int,
    val second: Int,
    val fractionalUtHours: Double,
    val dayShift: Int
) {
    val isoUtcDate: String
        get() = String.format(Locale.US, "%04d-%02d-%02d", year, month, day)

    val isoUtcTime: String
        get() = String.format(Locale.US, "%02d:%02d:%02d", hour, minute, second)
}

object BirthDataValidator {

    private val DATE_REGEX = Regex("""^(\d{4})-(\d{2})-(\d{2})$""")
    private val TIME_REGEX = Regex("""^(\d{1,2}):(\d{2})(?::(\d{2}))?$""")

    const val MIN_YEAR = 1800
    const val MAX_YEAR = 2100
    const val MIN_TIMEZONE = -12.0
    const val MAX_TIMEZONE = 14.0

    fun isLeapYear(year: Int): Boolean {
        return (year % 4 == 0 && year % 100 != 0) || (year % 400 == 0)
    }

    fun daysInMonth(year: Int, month: Int): Int {
        return when (month) {
            1, 3, 5, 7, 8, 10, 12 -> 31
            4, 6, 9, 11 -> 30
            2 -> if (isLeapYear(year)) 29 else 28
            else -> 0
        }
    }

    /**
     * Strictly validates birth inputs and returns either a normalized [HoroscopeRequest]
     * or an explicit list of user-facing validation errors.
     */
    fun validate(
        date: String,
        time: String,
        latitude: String,
        longitude: String,
        timezone: String,
        place: String
    ): BirthValidationResult {
        val errors = mutableListOf<String>()

        val trimmedDate = date.trim()
        val dateMatch = DATE_REGEX.matchEntire(trimmedDate)
        if (dateMatch == null) {
            errors.add("Date must use YYYY-MM-DD format (e.g., 1990-05-14).")
        } else {
            val y = dateMatch.groupValues[1].toIntOrNull()
            val m = dateMatch.groupValues[2].toIntOrNull()
            val d = dateMatch.groupValues[3].toIntOrNull()
            if (y == null || y !in MIN_YEAR..MAX_YEAR) {
                errors.add("Year must be between $MIN_YEAR and $MAX_YEAR.")
            } else if (m == null || m !in 1..12) {
                errors.add("Month must be between 01 and 12.")
            } else {
                val maxDay = daysInMonth(y, m)
                if (d == null || d !in 1..maxDay) {
                    errors.add("Day $d is invalid for $y-${"%02d".format(Locale.US, m)} (valid range: 01..$maxDay).")
                }
            }
        }

        val trimmedTime = time.trim()
        val timeMatch = TIME_REGEX.matchEntire(trimmedTime)
        var normalizedTime: String? = null
        if (timeMatch == null) {
            errors.add("Time must use 24-hour HH:MM or HH:MM:SS format (e.g., 06:30:00).")
        } else {
            val hh = timeMatch.groupValues[1].toIntOrNull()
            val mm = timeMatch.groupValues[2].toIntOrNull()
            val ss = if (timeMatch.groupValues[3].isEmpty()) 0 else timeMatch.groupValues[3].toIntOrNull()
            when {
                hh == null || hh !in 0..23 -> errors.add("Hour must be between 00 and 23.")
                mm == null || mm !in 0..59 -> errors.add("Minute must be between 00 and 59.")
                ss == null || ss !in 0..59 -> errors.add("Second must be between 00 and 59.")
                else -> normalizedTime = String.format(Locale.US, "%02d:%02d:%02d", hh, mm, ss)
            }
        }

        val lat = latitude.trim().toDoubleOrNull()
        if (lat == null || !lat.isFinite() || lat !in -90.0..90.0) {
            errors.add("Latitude must be a finite number between -90.0 and 90.0.")
        }

        val lon = longitude.trim().toDoubleOrNull()
        if (lon == null || !lon.isFinite() || lon !in -180.0..180.0) {
            errors.add("Longitude must be a finite number between -180.0 and 180.0.")
        }

        val tz = timezone.trim().toDoubleOrNull()
        if (tz == null || !tz.isFinite() || tz !in MIN_TIMEZONE..MAX_TIMEZONE) {
            errors.add("Timezone offset must be between -12.0 and +14.0 hours (UTC).")
        }

        val trimmedPlace = place.trim()
        if (trimmedPlace.isBlank()) {
            errors.add("Birth place name cannot be empty.")
        }

        if (errors.isNotEmpty() || normalizedTime == null || lat == null || lon == null || tz == null) {
            return BirthValidationResult.Invalid(errors)
        }

        return BirthValidationResult.Valid(
            HoroscopeRequest(
                date = trimmedDate,
                time = normalizedTime,
                latitude = lat,
                longitude = lon,
                timezone = tz,
                place = trimmedPlace
            )
        )
    }

    /**
     * Validates an existing [HoroscopeRequest] instance directly.
     */
    fun validateRequest(request: HoroscopeRequest): BirthValidationResult {
        return validate(
            date = request.date,
            time = request.time,
            latitude = request.latitude.toString(),
            longitude = request.longitude.toString(),
            timezone = request.timezone.toString(),
            place = request.place
        )
    }

    /**
     * Formats a UTC timezone offset cleanly with explicit sign (never "UTC+-5.0").
     */
    fun formatUtcOffset(timezoneHours: Double): String {
        val sign = if (timezoneHours >= 0.0) "+" else "-"
        val absVal = abs(timezoneHours)
        val formatted = if (absVal == absVal.toLong().toDouble()) {
            String.format(Locale.US, "%.1f", absVal)
        } else {
            absVal.toBigDecimal().stripTrailingZeros().toPlainString()
        }
        return "UTC$sign$formatted"
    }

    /**
     * Converts a validated local civil date/time and UTC offset into exact UTC calendar date/time,
     * properly handling previous-day and next-day rollovers across month/year boundaries.
     */
    fun toUtcDateTime(request: HoroscopeRequest): UtcConversionResult? {
        if (validateRequest(request) is BirthValidationResult.Invalid) return null
        val dMatch = DATE_REGEX.matchEntire(request.date.trim()) ?: return null
        val tMatch = TIME_REGEX.matchEntire(request.time.trim()) ?: return null

        var y = dMatch.groupValues[1].toInt()
        var m = dMatch.groupValues[2].toInt()
        var d = dMatch.groupValues[3].toInt()
        val hh = tMatch.groupValues[1].toInt()
        val mm = tMatch.groupValues[2].toInt()
        val ss = if (tMatch.groupValues[3].isEmpty()) 0 else tMatch.groupValues[3].toInt()

        val totalLocalSeconds = hh * 3600 + mm * 60 + ss
        val tzSeconds = (request.timezone * 3600.0).roundToInt()
        var utcSeconds = totalLocalSeconds - tzSeconds
        var dayShift = 0

        while (utcSeconds < 0) {
            utcSeconds += 86400
            dayShift -= 1
            d -= 1
            if (d < 1) {
                m -= 1
                if (m < 1) {
                    m = 12
                    y -= 1
                }
                d = daysInMonth(y, m)
            }
        }
        while (utcSeconds >= 86400) {
            utcSeconds -= 86400
            dayShift += 1
            d += 1
            if (d > daysInMonth(y, m)) {
                d = 1
                m += 1
                if (m > 12) {
                    m = 1
                    y += 1
                }
            }
        }

        val utcH = utcSeconds / 3600
        val utcM = (utcSeconds % 3600) / 60
        val utcS = utcSeconds % 60
        val fractionalUtHours = utcSeconds / 3600.0

        return UtcConversionResult(
            year = y,
            month = m,
            day = d,
            hour = utcH,
            minute = utcM,
            second = utcS,
            fractionalUtHours = fractionalUtHours,
            dayShift = dayShift
        )
    }

    /**
     * Computes exact Astronomical Julian Day (UT) using Jean Meeus' Gregorian calendar algorithm.
     * Returns null if the request date/time/timezone fails validation (never silently substitutes defaults).
     */
    fun computeJulianDay(request: HoroscopeRequest): Double? {
        val utc = toUtcDateTime(request) ?: return null
        var jy = utc.year
        var jm = utc.month
        if (jm <= 2) {
            jy -= 1
            jm += 12
        }
        val a = jy / 100
        val b = 2 - a + (a / 4)
        return floor(365.25 * (jy + 4716)) +
            floor(30.6001 * (jm + 1)) +
            utc.day +
            (utc.fractionalUtHours / 24.0) +
            b - 1524.5
    }

    /**
     * Computes Local Mean Time (LMT) minus Standard Zone Time in minutes.
     * Standard meridian = timezone * 15°; every 1° east adds +4 minutes.
     */
    fun computeLmtOffsetMinutes(longitude: Double, timezone: Double): Double {
        val standardMeridian = timezone * 15.0
        return (longitude - standardMeridian) * 4.0
    }
}
