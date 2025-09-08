package com.example.myapplication67.data.model

import com.google.gson.annotations.SerializedName

data class WeatherData(
    @SerializedName("dt")
    val date: Long,
    val main: MainDetails,
    val weather: List<WeatherDetail>,
    val clouds: Clouds,
    val wind: Wind,
    val visibility: Int,
    val pop: Double,
    val rain: Rain?, // Nullable as it might not always be present
    @SerializedName("dt_txt") // JSON key has underscore
    val dateText: String
)
