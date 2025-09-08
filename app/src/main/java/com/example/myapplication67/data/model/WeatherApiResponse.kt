package com.example.myapplication67.data.model

import com.google.gson.annotations.SerializedName

data class WeatherApiResponse(
    @SerializedName("cod")
    val code: String,
    val city: City,val list:List<WeatherData>)
