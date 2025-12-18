package com.mamaruo.weatherdemo.ui.util

import com.mamaruo.weatherdemo.R

object WeatherIconMapper {
    fun getIconResId(code: String): Int {
        return when (code.toIntOrNull()) {
            0, 1, 2, 3 -> R.drawable.sunny_48px
            4, 5, 6, 7, 8 -> R.drawable.partly_cloudy_day_48px
            9 -> R.drawable.cloud_48px
            10, 13, 14, 15, 16, 17, 18, 19 -> R.drawable.rainy_48px
            11 -> R.drawable.thunderstorm_48px
            12 -> R.drawable.weather_hail_48px
            20 -> R.drawable.rainy_snow_48px
            21, 22, 23, 24, 25 -> R.drawable.weather_snowy_48px
            26, 27, 28, 29 -> R.drawable.snowing_heavy_48px
            30 -> R.drawable.foggy_48px
            31 -> R.drawable.dehaze_48px
            32, 33, 34 -> R.drawable.air_48px
            35 -> R.drawable.cyclone_48px
            36 -> R.drawable.tornado_48px
            else -> R.drawable.check_48px
        }
    }
}
