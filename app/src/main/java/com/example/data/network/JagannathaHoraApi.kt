package com.example.data.network

import com.example.BuildConfig
import com.example.data.model.HoroscopeRequest
import com.squareup.moshi.Moshi
import com.squareup.moshi.kotlin.reflect.KotlinJsonAdapterFactory
import okhttp3.OkHttpClient
import okhttp3.ResponseBody
import okhttp3.logging.HttpLoggingInterceptor
import retrofit2.Response
import retrofit2.Retrofit
import retrofit2.converter.moshi.MoshiConverterFactory
import retrofit2.http.Body
import retrofit2.http.Headers
import retrofit2.http.POST
import java.util.concurrent.TimeUnit

interface JagannathaHoraApi {
    @Headers(
        "Content-Type: application/json",
        "Accept: application/json"
    )
    @POST("horoscope")
    suspend fun calculateHoroscope(
        @Body request: HoroscopeRequest
    ): Response<ResponseBody>

    companion object {
        const val BASE_URL = "https://jagannatha-hora-359167915530.europe-west1.run.app/"
        const val ENDPOINT_URL = "https://jagannatha-hora-359167915530.europe-west1.run.app/horoscope"

        fun create(baseUrl: String = BASE_URL): JagannathaHoraApi {
            val logging = HttpLoggingInterceptor().apply {
                level = if (BuildConfig.DEBUG) {
                    HttpLoggingInterceptor.Level.BASIC
                } else {
                    HttpLoggingInterceptor.Level.NONE
                }
            }
            // Generous timeouts to gracefully handle Cloud Run cold starts
            val client = OkHttpClient.Builder()
                .connectTimeout(45, TimeUnit.SECONDS)
                .readTimeout(60, TimeUnit.SECONDS)
                .writeTimeout(45, TimeUnit.SECONDS)
                .addInterceptor(logging)
                .build()

            val moshi = Moshi.Builder()
                .addLast(KotlinJsonAdapterFactory())
                .build()

            return Retrofit.Builder()
                .baseUrl(baseUrl)
                .client(client)
                .addConverterFactory(MoshiConverterFactory.create(moshi))
                .build()
                .create(JagannathaHoraApi::class.java)
        }
    }
}
