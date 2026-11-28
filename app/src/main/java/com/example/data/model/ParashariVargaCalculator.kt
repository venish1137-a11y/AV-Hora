package com.example.data.model

import kotlin.math.floor

/**
 * Authentic Brihat Parashara Hora Shastra (BPHS Chapter 6) Divisional Chart (Varga) Rasi Calculator.
 *
 * Replaces the generic harmonic remainder formula previously used when compact offline JSON
 * omitted individual Varga payloads, ensuring D-2 Hora, D-3 Drekkana, D-4 Chaturthamsa,
 * D-7 Saptamsa, D-9 Navamsa, D-10 Dasamsa, D-12 Dwadasamsa, D-16 Shodasamsa, D-20 Vimsamsa,
 * D-24 Siddhamsa, D-27 Bhamsa, D-30 Trimsamsa (unequal degrees), D-40 Khavedamsa,
 * D-45 Akshavedamsa, and D-60 Shashtiamsa follow classical Parashari rules.
 */
object ParashariVargaCalculator {

    fun computeVargaRasi(fullLongitude: Double, divisor: Int): RasiInfo {
        val norm = fullLongitude.mod(360.0)
        val signIndex0 = floor(norm / 30.0).toInt().coerceIn(0, 11) // 0=Aries .. 11=Pisces
        val degInSign = norm - (signIndex0 * 30.0)
        val isOddSign = (signIndex0 % 2 == 0) // 0=Aries(1, odd), 1=Taurus(2, even)
        val modality = signIndex0 % 3 // 0=Movable (Chara), 1=Fixed (Sthira), 2=Dual (Dwiswabhava)
        val element = signIndex0 % 4  // 0=Fire, 1=Earth, 2=Air, 3=Water

        val rasiNumber = when (divisor) {
            1 -> signIndex0 + 1

            // D-2 Hora (BPHS 6.5-6): Odd 0-15° Sun(Leo=5), 15-30° Moon(Cancer=4); Even reversed
            2 -> {
                val firstHalf = degInSign < 15.0
                if (isOddSign) {
                    if (firstHalf) 5 else 4
                } else {
                    if (firstHalf) 4 else 5
                }
            }

            // D-3 Drekkana (BPHS 6.7-8): 1st, 5th (+4), 9th (+8) from sign
            3 -> {
                val part = floor(degInSign / 10.0).toInt().coerceIn(0, 2)
                ((signIndex0 + part * 4).mod(12)) + 1
            }

            // D-4 Chaturthamsa / Turyamsa (BPHS 6.9): 1st, 4th (+3), 7th (+6), 10th (+9)
            4 -> {
                val part = floor(degInSign / 7.5).toInt().coerceIn(0, 3)
                ((signIndex0 + part * 3).mod(12)) + 1
            }

            // D-7 Saptamsa (BPHS 6.10): Odd from same sign; Even from 7th sign (+6)
            7 -> {
                val part = floor(degInSign / (30.0 / 7.0)).toInt().coerceIn(0, 6)
                val start = if (isOddSign) signIndex0 else (signIndex0 + 6).mod(12)
                ((start + part).mod(12)) + 1
            }

            // D-9 Navamsa (BPHS 6.11): Fire->Aries(0), Earth->Capricorn(9), Air->Libra(6), Water->Cancer(3)
            9 -> {
                val part = floor(degInSign / (30.0 / 9.0)).toInt().coerceIn(0, 8)
                val start = when (element) {
                    0 -> 0
                    1 -> 9
                    2 -> 6
                    else -> 3
                }
                ((start + part).mod(12)) + 1
            }

            // D-10 Dasamsa (BPHS 6.12): Odd from same sign; Even from 9th sign (+8)
            10 -> {
                val part = floor(degInSign / 3.0).toInt().coerceIn(0, 9)
                val start = if (isOddSign) signIndex0 else (signIndex0 + 8).mod(12)
                ((start + part).mod(12)) + 1
            }

            // D-12 Dwadasamsa (BPHS 6.13): Always starts from same sign
            12 -> {
                val part = floor(degInSign / 2.5).toInt().coerceIn(0, 11)
                ((signIndex0 + part).mod(12)) + 1
            }

            // D-16 Shodasamsa (BPHS 6.14): Movable->Aries(0), Fixed->Leo(4), Dual->Sagittarius(8)
            16 -> {
                val part = floor(degInSign / (30.0 / 16.0)).toInt().coerceIn(0, 15)
                val start = when (modality) {
                    0 -> 0
                    1 -> 4
                    else -> 8
                }
                ((start + part).mod(12)) + 1
            }

            // D-20 Vimsamsa (BPHS 6.15): Movable->Aries(0), Fixed->Sagittarius(8), Dual->Leo(4)
            20 -> {
                val part = floor(degInSign / 1.5).toInt().coerceIn(0, 19)
                val start = when (modality) {
                    0 -> 0
                    1 -> 8
                    else -> 4
                }
                ((start + part).mod(12)) + 1
            }

            // D-24 Chaturvimsamsa / Siddhamsa (BPHS 6.16): Odd->Leo(4), Even->Cancer(3)
            24 -> {
                val part = floor(degInSign / 1.25).toInt().coerceIn(0, 23)
                val start = if (isOddSign) 4 else 3
                ((start + part).mod(12)) + 1
            }

            // D-27 Bhamsa / Nakshatramsa (BPHS 6.17): Fire->Aries(0), Earth->Cancer(3), Air->Libra(6), Water->Capricorn(9)
            27 -> {
                val part = floor(degInSign / (30.0 / 27.0)).toInt().coerceIn(0, 26)
                val start = element * 3
                ((start + part).mod(12)) + 1
            }

            // D-30 Trimsamsa (BPHS 6.18-19): Classical unequal degree divisions
            30 -> {
                if (isOddSign) {
                    when {
                        degInSign < 5.0 -> 1   // Aries (Mars)
                        degInSign < 10.0 -> 11 // Aquarius (Saturn)
                        degInSign < 18.0 -> 9  // Sagittarius (Jupiter)
                        degInSign < 25.0 -> 3  // Gemini (Mercury)
                        else -> 7              // Libra (Venus)
                    }
                } else {
                    when {
                        degInSign < 5.0 -> 2   // Taurus (Venus)
                        degInSign < 12.0 -> 6  // Virgo (Mercury)
                        degInSign < 20.0 -> 12 // Pisces (Jupiter)
                        degInSign < 25.0 -> 10 // Capricorn (Saturn)
                        else -> 8              // Scorpio (Mars)
                    }
                }
            }

            // D-40 Khavedamsa (BPHS 6.20): Odd->Aries(0), Even->Libra(6)
            40 -> {
                val part = floor(degInSign / 0.75).toInt().coerceIn(0, 39)
                val start = if (isOddSign) 0 else 6
                ((start + part).mod(12)) + 1
            }

            // D-45 Akshavedamsa (BPHS 6.21): Movable->Aries(0), Fixed->Leo(4), Dual->Sagittarius(8)
            45 -> {
                val part = floor(degInSign / (30.0 / 45.0)).toInt().coerceIn(0, 44)
                val start = when (modality) {
                    0 -> 0
                    1 -> 4
                    else -> 8
                }
                ((start + part).mod(12)) + 1
            }

            // D-60 Shashtiamsa (BPHS 6.22): Starts from same sign
            60 -> {
                val part = floor(degInSign / 0.5).toInt().coerceIn(0, 59)
                ((signIndex0 + part).mod(12)) + 1
            }

            // Higher non-Shodashavarga harmonics
            else -> {
                val span = 30.0 / divisor.coerceAtLeast(1)
                val totalParts = floor(norm / span).toInt()
                (totalParts.mod(12)) + 1
            }
        }

        return RasiInfo.fromNumber(rasiNumber)
    }
}
