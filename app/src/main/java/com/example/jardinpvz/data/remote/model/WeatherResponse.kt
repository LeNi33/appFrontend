package com.example.jardinpvz.data.remote.model

import com.google.gson.annotations.SerializedName

// Estructura que coincide con lo que devuelve Open-Meteo
data class WeatherResponse(
    @SerializedName("current_weather")
    val currentWeather: CurrentWeather
)

data class CurrentWeather(
    @SerializedName("temperature")
    val temperature: Double,

    @SerializedName("weathercode")
    val weatherCode: Int, // Código que dice si llueve, hay sol, etc.

    @SerializedName("windspeed")
    val windSpeed: Double
)