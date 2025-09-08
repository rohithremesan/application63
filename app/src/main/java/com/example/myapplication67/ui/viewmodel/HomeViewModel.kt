package com.example.myapplication67.ui.viewmodel

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.myapplication67.data.localdatabase.room.entity.ForecastEntity
import com.example.myapplication67.domain.RoomRepository
import com.example.myapplication67.domain.WeatherRepository
import com.example.myapplication67.ui.util.ApiResult
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.launch
import javax.inject.Inject

@HiltViewModel
class HomeViewModel @Inject constructor( private val weatherRepository: WeatherRepository) : ViewModel() {
    private val _apiResponse = MutableStateFlow<ApiResult<Any>>(ApiResult.Initial())
    val apiResponse: StateFlow<ApiResult<Any>> = _apiResponse

    fun getWeatherDetails(citName: String){
        viewModelScope.launch {
            weatherRepository.getWeatherData(citName).collect {
                when(it) {
                    is ApiResult.Error -> _apiResponse.emit(ApiResult.Error(it.errorMessage))
                    is ApiResult.Initial -> {}
                    is ApiResult.Loading -> _apiResponse.emit(ApiResult.Loading())
                    is ApiResult.Success -> _apiResponse.emit(ApiResult.Success(it.data))
                }


            }
        }

    }

    fun resetApiresponce(){
        _apiResponse.value = ApiResult.Initial()
    }

   

}