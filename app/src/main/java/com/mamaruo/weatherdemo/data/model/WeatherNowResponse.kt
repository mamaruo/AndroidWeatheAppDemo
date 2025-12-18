package com.mamaruo.weatherdemo.data.model

import com.google.gson.annotations.SerializedName

data class WeatherNowResponse(
    val results: List<WeatherNowResult>
)

data class WeatherNowResult(
    val location: Location,
    val now: WeatherNow,
    @SerializedName("last_update") val lastUpdate: String
)

data class Location(
    val id: String,
    val name: String,
    val country: String,
    val path: String,
    val timezone: String,
    @SerializedName("timezone_offset") val timezoneOffset: String
)

data class WeatherNow(
    val text: String,
    val code: String,
    val temperature: String,
    @SerializedName("feels_like") val feelsLike: String,
    val pressure: String,
    val humidity: String,
    val visibility: String,
    @SerializedName("wind_direction") val windDirection: String,
    @SerializedName("wind_direction_degree") val windDirectionDegree: String,
    @SerializedName("wind_speed") val windSpeed: String,
    @SerializedName("wind_scale") val windScale: String
)
