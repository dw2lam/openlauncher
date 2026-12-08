package com.openlauncher.app.model

import androidx.annotation.StringRes
import com.openlauncher.app.R

data class WeatherState(
    val temperatureCelsius: Double,
    val weatherCode: Int,
    val windspeedKmh: Double,
    val isDay: Boolean
) {
    // roundToInt, not toInt — truncation displayed 20.9° as 20°
    fun temperatureDisplay(metric: Boolean): String =
        if (metric) "${Math.round(temperatureCelsius)}°C"
        else "${Math.round(celsiusToFahrenheit(temperatureCelsius))}°F"

    @get:StringRes val conditionLabelRes: Int get() = wmoCodeToLabelRes(weatherCode)
    val conditionIcon: String get() = wmoCodeToEmoji(weatherCode, isDay)
}

private fun celsiusToFahrenheit(c: Double) = c * 9.0 / 5.0 + 32.0

@StringRes
private fun wmoCodeToLabelRes(code: Int): Int = when (code) {
    0 -> R.string.weather_condition_clear
    1, 2, 3 -> R.string.weather_condition_cloudy
    45, 48 -> R.string.weather_condition_foggy
    51, 53, 55 -> R.string.weather_condition_drizzle
    61, 63, 65 -> R.string.weather_condition_rain
    71, 73, 75 -> R.string.weather_condition_snow
    80, 81, 82 -> R.string.weather_condition_showers
    95 -> R.string.weather_condition_thunderstorm
    96, 99 -> R.string.weather_condition_hail
    else -> R.string.weather_condition_unknown
}

private fun wmoCodeToEmoji(code: Int, isDay: Boolean): String = when (code) {
    0 -> if (isDay) "☀️" else "🌙"
    1, 2 -> if (isDay) "⛅" else "🌤"
    3 -> "☁️"
    45, 48 -> "🌫️"
    51, 53, 55, 61, 63, 65, 80, 81, 82 -> "🌧️"
    71, 73, 75 -> "❄️"
    95, 96, 99 -> "⛈️"
    else -> "🌡️"
}
