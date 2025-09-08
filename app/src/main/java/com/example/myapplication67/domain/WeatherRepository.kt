package com.example.myapplication67.domain

import com.example.myapplication67.data.model.WeatherApiResponse
import com.example.myapplication67.ui.util.ApiResult
import kotlinx.coroutines.flow.Flow

interface WeatherRepository {

    suspend fun getWeatherData(query: String): Flow<ApiResult<WeatherApiResponse>>
}