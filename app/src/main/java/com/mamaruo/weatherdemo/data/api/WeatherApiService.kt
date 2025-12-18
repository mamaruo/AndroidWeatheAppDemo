package com.mamaruo.weatherdemo.data.api

import com.mamaruo.weatherdemo.data.model.WeatherDailyResponse
import com.mamaruo.weatherdemo.data.model.WeatherNowResponse
import retrofit2.http.GET
import retrofit2.http.Query

interface WeatherApiService {
    @GET("v3/weather/now.json")
    suspend fun getWeatherNow(
        @Query("key") key: String,
        @Query("location") location: String,
        @Query("language") language: String = "zh-Hans",
        @Query("unit") unit: String = "c"
    ): WeatherNowResponse

    @GET("v3/weather/daily.json")
    suspend fun getWeatherDaily(
        @Query("key") key: String,
        @Query("location") location: String,
        @Query("language") language: String = "zh-Hans",
        @Query("unit") unit: String = "c",
        @Query("start") start: Int = 0,
        @Query("days") days: Int = 5
    ): WeatherDailyResponse
}
