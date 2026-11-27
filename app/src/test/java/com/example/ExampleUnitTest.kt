package com.example

import com.example.data.model.HoroscopeRequest
import com.example.data.model.RasiInfo
import com.example.data.network.HoroscopeResponseParser
import com.example.data.network.JagannathaHoraApi
import org.junit.Assert.assertEquals
import org.junit.Assert.assertTrue
import org.junit.Test

class ExampleUnitTest {
    @Test
    fun request_generatesExpectedCurlCommand() {
        val request = HoroscopeRequest(
            date = "1990-01-01",
            time = "06:30:00",
            latitude = 12.9716,
            longitude = 77.5946,
            timezone = 5.5,
            place = "Bengaluru"
        )
        val curl = request.toCurlCommand(JagannathaHoraApi.ENDPOINT_URL)
        assertTrue(curl.contains("https://jagannatha-hora-359167915530.europe-west1.run.app/horoscope"))
        assertTrue(curl.contains("\"date\": \"1990-01-01\""))
        assertTrue(curl.contains("\"place\": \"Bengaluru\""))
    }

    @Test
    fun rasiInfo_resolvesSanskritAndEnglishNames() {
        assertEquals(RasiInfo.SAGITTARIUS, RasiInfo.fromNameOrNull("Dhanu"))
        assertEquals(RasiInfo.SAGITTARIUS, RasiInfo.fromNameOrNull("Sagittarius"))
        assertEquals(RasiInfo.ARIES, RasiInfo.fromNumber(1))
        assertEquals(RasiInfo.PISCES, RasiInfo.fromNumber(12))
        assertEquals("16° 27' 00\"", HoroscopeResponseParser.formatDegreesMinutesSeconds(16.45))
    }
}
