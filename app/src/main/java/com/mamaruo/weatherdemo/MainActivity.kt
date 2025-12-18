package com.mamaruo.weatherdemo

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Scaffold
import androidx.compose.runtime.Composable
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import androidx.lifecycle.viewmodel.compose.viewModel
import com.mamaruo.weatherdemo.ui.screen.HomeScreen
import com.mamaruo.weatherdemo.ui.screen.SearchScreen
import com.mamaruo.weatherdemo.ui.theme.WeatherDemoTheme
import com.mamaruo.weatherdemo.ui.viewmodel.WeatherViewModel

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            WeatherDemoTheme {
                WeatherApp()
            }
        }
    }
}

@Composable
fun WeatherApp(viewModel: WeatherViewModel = viewModel()) {
    val weatherUiState by viewModel.weatherUiState.collectAsState()
    val searchUiState by viewModel.searchUiState.collectAsState()
    var showSearch by remember { mutableStateOf(false) }

    Scaffold(modifier = Modifier.fillMaxSize()) { innerPadding ->
        if (showSearch) {
            SearchScreen(
                uiState = searchUiState,
                onQueryChange = { viewModel.updateSearchQuery(it) },
                onCitySelect = { city ->
                    viewModel.selectCity(city)
                    viewModel.clearSearch()
                    showSearch = false
                },
                onBack = {
                    viewModel.clearSearch()
                    showSearch = false
                },
                modifier = Modifier.padding(innerPadding)
            )
        } else {
            HomeScreen(
                uiState = weatherUiState,
                onCityClick = { showSearch = true },
                modifier = Modifier.padding(innerPadding)
            )
        }
    }
}
