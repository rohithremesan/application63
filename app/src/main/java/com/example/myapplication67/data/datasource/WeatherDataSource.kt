package com.example.myapplication67.data.datasource

import android.util.Log
import com.example.myapplication67.BuildConfig
import com.example.myapplication67.data.model.WeatherApiResponse
import com.example.myapplication67.data.service.ApiService
import com.example.myapplication67.domain.WeatherRepository
import com.example.myapplication67.ui.util.ApiResult
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.flow
import kotlinx.coroutines.flow.flowOn
import okhttp3.Dispatcher
import javax.inject.Inject

class WeatherDataSource @Inject constructor(private val apiService: ApiService): WeatherRepository {
    override suspend fun getWeatherData(query: String): Flow<ApiResult<WeatherApiResponse>> = flow {

        emit(ApiResult.Loading())

        try {
            Log.d("API_KEY", BuildConfig.REST_API_KEY)
            val response = apiService.getWeatherData(query, BuildConfig.REST_API_KEY)
            if (response.isSuccessful){
                if (response.body()!=null){
                    emit(ApiResult.Success(response.body()!!))
                }else{
                    emit(ApiResult.Error(response.message()))
                }

            }else{
                emit(ApiResult.Error(response.message()))
            }
        }catch (e: Exception){
            emit(ApiResult.Error(e.toString()))
        }


    }.flowOn(Dispatchers.IO)

}