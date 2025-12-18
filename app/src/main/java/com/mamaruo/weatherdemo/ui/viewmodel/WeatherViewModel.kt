package com.mamaruo.weatherdemo.ui.viewmodel

import android.app.Application
import androidx.lifecycle.AndroidViewModel
import androidx.lifecycle.viewModelScope
import com.mamaruo.weatherdemo.data.model.City
import com.mamaruo.weatherdemo.data.model.DailyForecast
import com.mamaruo.weatherdemo.data.model.WeatherNow
import com.mamaruo.weatherdemo.data.repository.WeatherRepository
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.launch

data class WeatherUiState(
    val isLoading: Boolean = false,
    val currentCity: City? = null,
    val weatherNow: WeatherNow? = null,
    val dailyForecast: List<DailyForecast> = emptyList(),
    val error: String? = null
)

data class SearchUiState(
    val query: String = "",
    val results: List<City> = emptyList()
)

class WeatherViewModel(application: Application) : AndroidViewModel(application) {
    private val repository = WeatherRepository(application)

    private val _weatherUiState = MutableStateFlow(WeatherUiState())
    val weatherUiState: StateFlow<WeatherUiState> = _weatherUiState.asStateFlow()

    private val _searchUiState = MutableStateFlow(SearchUiState())
    val searchUiState: StateFlow<SearchUiState> = _searchUiState.asStateFlow()

    init {
        val defaultCity = repository.getDefaultCity()
        _weatherUiState.value = _weatherUiState.value.copy(currentCity = defaultCity)
        loadWeather(defaultCity.id)
    }

    fun loadWeather(cityId: String) {
        viewModelScope.launch {
            _weatherUiState.value = _weatherUiState.value.copy(isLoading = true, error = null)

            val nowResult = repository.getWeatherNow(cityId)
            val dailyResult = repository.getWeatherDaily(cityId)

            if (nowResult.isSuccess && dailyResult.isSuccess) {
                _weatherUiState.value = _weatherUiState.value.copy(
                    isLoading = false,
                    weatherNow = nowResult.getOrNull(),
                    dailyForecast = dailyResult.getOrNull() ?: emptyList()
                )
            } else {
                _weatherUiState.value = _weatherUiState.value.copy(
                    isLoading = false,
                    error = nowResult.exceptionOrNull()?.message ?: dailyResult.exceptionOrNull()?.message
                )
            }
        }
    }

    fun selectCity(city: City) {
        _weatherUiState.value = _weatherUiState.value.copy(currentCity = city)
        loadWeather(city.id)
    }

    fun updateSearchQuery(query: String) {
        _searchUiState.value = SearchUiState(
            query = query,
            results = repository.searchCities(query)
        )
    }

    fun clearSearch() {
        _searchUiState.value = SearchUiState()
    }
}
