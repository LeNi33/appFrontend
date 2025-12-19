package com.example.jardinpvz.data.remote

import com.example.jardinpvz.data.remote.model.WeatherResponse
import retrofit2.Call
import retrofit2.http.GET
import retrofit2.http.Query

interface WeatherApi {
    // URL base: https://api.open-meteo.com/v1/
    // Endpoint: forecast?latitude=...&longitude=...&current_weather=true

    @GET("forecast")
    fun getWeather(
        @Query("latitude") lat: Double,
        @Query("longitude") lon: Double,
        @Query("current_weather") current: Boolean = true
    ): Call<WeatherResponse>
}