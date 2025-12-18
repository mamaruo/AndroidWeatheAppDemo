package com.mamaruo.weatherdemo.ui.screen

import androidx.compose.foundation.Image
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.lazy.LazyRow
import androidx.compose.foundation.lazy.items
import androidx.compose.material3.Card
import androidx.compose.material3.CircularProgressIndicator
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.unit.dp
import com.mamaruo.weatherdemo.R
import com.mamaruo.weatherdemo.data.model.DailyForecast
import com.mamaruo.weatherdemo.ui.util.WeatherIconMapper
import com.mamaruo.weatherdemo.ui.viewmodel.WeatherUiState

@Composable
fun HomeScreen(
    uiState: WeatherUiState,
    onCityClick: () -> Unit,
    modifier: Modifier = Modifier
) {
    Column(
        modifier = modifier
            .fillMaxSize()
            .padding(16.dp),
        horizontalAlignment = Alignment.CenterHorizontally
    ) {
        Text(
            text = "2023110224 mamaruo",
            style = MaterialTheme.typography.bodySmall,
            color = MaterialTheme.colorScheme.onSurfaceVariant
        )

        Spacer(modifier = Modifier.height(24.dp))

        Text(
            text = uiState.currentCity?.getDisplayName() ?: "",
            style = MaterialTheme.typography.headlineMedium,
            modifier = Modifier.clickable { onCityClick() }
        )

        Spacer(modifier = Modifier.height(32.dp))

        if (uiState.isLoading) {
            Box(
                modifier = Modifier.fillMaxSize(),
                contentAlignment = Alignment.Center
            ) {
                CircularProgressIndicator()
            }
        } else if (uiState.error != null) {
            Text(
                text = "加载失败: ${uiState.error}",
                color = MaterialTheme.colorScheme.error
            )
        } else {
            uiState.weatherNow?.let { weather ->
                Image(
                    painter = painterResource(id = WeatherIconMapper.getIconResId(weather.code)),
                    contentDescription = weather.text,
                    modifier = Modifier.size(100.dp)
                )

                Spacer(modifier = Modifier.height(16.dp))

                Text(
                    text = "${weather.temperature}°C",
                    style = MaterialTheme.typography.displayLarge
                )

                Text(
                    text = weather.text,
                    style = MaterialTheme.typography.titleLarge
                )

                Spacer(modifier = Modifier.height(16.dp))

                if (uiState.dailyForecast.isNotEmpty()) {
                    Row(
                        verticalAlignment = Alignment.CenterVertically
                    ) {
                        Image(
                            painter = painterResource(id = R.drawable.water_drop_48px),
                            contentDescription = "降水概率",
                            modifier = Modifier.size(24.dp)
                        )
                        Spacer(modifier = Modifier.width(4.dp))
                        Text(
                            text = "${(uiState.dailyForecast.first().precip.toFloatOrNull()?.times(100)?.toInt() ?: 0)}%",
                            style = MaterialTheme.typography.bodyLarge
                        )
                    }
                }
            }

            Spacer(modifier = Modifier.height(32.dp))

            if (uiState.dailyForecast.size > 1) {
                Text(
                    text = "未来三日天气",
                    style = MaterialTheme.typography.titleMedium,
                    modifier = Modifier.align(Alignment.Start)
                )

                Spacer(modifier = Modifier.height(8.dp))

                LazyRow(
                    horizontalArrangement = Arrangement.spacedBy(12.dp)
                ) {
                    items(uiState.dailyForecast.drop(1).take(3)) { forecast ->
                        ForecastCard(forecast = forecast)
                    }
                }
            }
        }
    }
}

@Composable
fun ForecastCard(forecast: DailyForecast) {
    Card(
        modifier = Modifier.width(100.dp)
    ) {
        Column(
            modifier = Modifier
                .padding(12.dp)
                .fillMaxWidth(),
            horizontalAlignment = Alignment.CenterHorizontally
        ) {
            Text(
                text = forecast.date.substring(5),
                style = MaterialTheme.typography.bodySmall
            )

            Spacer(modifier = Modifier.height(8.dp))

            Image(
                painter = painterResource(id = WeatherIconMapper.getIconResId(forecast.codeDay)),
                contentDescription = forecast.textDay,
                modifier = Modifier.size(40.dp)
            )

            Spacer(modifier = Modifier.height(8.dp))

            Text(
                text = forecast.textDay,
                style = MaterialTheme.typography.bodySmall
            )

            Spacer(modifier = Modifier.height(4.dp))

            Text(
                text = "${forecast.low}°~${forecast.high}°",
                style = MaterialTheme.typography.bodyMedium
            )
        }
    }
}
