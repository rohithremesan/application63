package com.example.myapplication67.data.model

import com.google.gson.annotations.SerializedName

data class MainDetails(
    @SerializedName("temp")
    val temperature: Double,

    @SerializedName("feels_like")
    val feelsLike: Double,

    @SerializedName("temp_min")
    val temperatureMin: Double,

    @SerializedName("temp_max")
    val temperatureMax: Double,

    val pressure: Int,

    @SerializedName("sea_level")
    val seaLevel: Int,

    @SerializedName("grnd_level")
    val groundLevel: Int,

    val humidity: Int,

    @SerializedName("temp_kf")
    val tempKf: Double // Or Int if it's always an integer
)