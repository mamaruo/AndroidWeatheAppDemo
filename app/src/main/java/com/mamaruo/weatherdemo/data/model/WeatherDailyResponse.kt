package com.mamaruo.weatherdemo.data.model

import com.google.gson.annotations.SerializedName

data class WeatherDailyResponse(
    val results: List<WeatherDailyResult>
)

data class WeatherDailyResult(
    val location: Location,
    val daily: List<DailyForecast>,
    @SerializedName("last_update") val lastUpdate: String
)

data class DailyForecast(
    val date: String,
    @SerializedName("text_day") val textDay: String,
    @SerializedName("code_day") val codeDay: String,
    @SerializedName("text_night") val textNight: String,
    @SerializedName("code_night") val codeNight: String,
    val high: String,
    val low: String,
    val precip: String,
    @SerializedName("wind_direction") val windDirection: String,
    @SerializedName("wind_direction_degree") val windDirectionDegree: String,
    @SerializedName("wind_speed") val windSpeed: String,
    @SerializedName("wind_scale") val windScale: String,
    val rainfall: String,
    val humidity: String
)
