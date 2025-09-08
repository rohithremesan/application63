package com.example.myapplication67.data.service

import com.example.myapplication67.data.model.WeatherApiResponse
import retrofit2.Response
import retrofit2.http.GET
import retrofit2.http.Query

interface ApiService {

    @GET("/data/2.5/forecast")
    suspend fun getWeatherData(
        @Query("q")
        query: String,
        @Query("appid") apiKey: String,): Response<WeatherApiResponse>
}