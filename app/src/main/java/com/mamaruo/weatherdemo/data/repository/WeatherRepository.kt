package com.mamaruo.weatherdemo.data.repository

import android.content.Context
import com.google.gson.Gson
import com.google.gson.reflect.TypeToken
import com.mamaruo.weatherdemo.BuildConfig
import com.mamaruo.weatherdemo.data.api.RetrofitClient
import com.mamaruo.weatherdemo.data.model.City
import com.mamaruo.weatherdemo.data.model.DailyForecast
import com.mamaruo.weatherdemo.data.model.WeatherNow

class WeatherRepository(private val context: Context) {
    private val apiKey = BuildConfig.WEATHER_API_KEY
    private val apiService = RetrofitClient.weatherApiService

    private var citiesCache: List<City>? = null

    suspend fun getWeatherNow(cityId: String): Result<WeatherNow> {
        return try {
            val response = apiService.getWeatherNow(key = apiKey, location = cityId)
            Result.success(response.results.first().now)
        } catch (e: Exception) {
            Result.failure(e)
        }
    }

    suspend fun getWeatherDaily(cityId: String, days: Int = 5): Result<List<DailyForecast>> {
        return try {
            val response = apiService.getWeatherDaily(key = apiKey, location = cityId, days = days)
            Result.success(response.results.first().daily)
        } catch (e: Exception) {
            Result.failure(e)
        }
    }

    fun getCities(): List<City> {
        if (citiesCache != null) return citiesCache!!
        
        val json = context.assets.open("citys.json").bufferedReader().use { it.readText() }
        val type = object : TypeToken<List<City>>() {}.type
        citiesCache = Gson().fromJson(json, type)
        return citiesCache!!
    }

    fun searchCities(query: String): List<City> {
        if (query.isBlank()) return emptyList()
        val lowerQuery = query.lowercase()
        return getCities().filter {
            it.fullName.lowercase().contains(lowerQuery) ||
            it.pinyin.lowercase().contains(lowerQuery)
        }.take(50)
    }

    fun getDefaultCity(): City {
        return getCities().first { it.id == "WX4FBXXFKE4F" }
    }
}
