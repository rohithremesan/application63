package com.example.myapplication67.ui.viewmodel

import android.os.Build
import android.util.Log
import androidx.annotation.RequiresApi
import androidx.lifecycle.LiveData
import androidx.lifecycle.MutableLiveData
import androidx.lifecycle.ViewModel
import androidx.lifecycle.asLiveData
import androidx.lifecycle.viewModelScope
import com.example.myapplication67.data.localdatabase.room.entity.ForecastEntity
import com.example.myapplication67.data.localdatabase.room.entity.LocationEntity
import com.example.myapplication67.domain.RoomRepository
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.flow.SharingStarted
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.stateIn
import kotlinx.coroutines.launch
import java.time.LocalDateTime
import java.time.format.DateTimeFormatter
import java.util.Locale
import javax.inject.Inject

@HiltViewModel
class RoomViewModel @Inject constructor(private val roomRepository: RoomRepository): ViewModel() {

    private val _data = MutableLiveData<ForecastEntity>()
    val forecastData: LiveData<ForecastEntity> = _data

    val getAllSavedLocation: StateFlow<List<LocationEntity>> = roomRepository.getAllSavedLocations().stateIn(
        scope = viewModelScope,
        started = SharingStarted.Lazily
        , initialValue = emptyList()
    )

    fun getAllForecast(cityName: String): StateFlow<List<ForecastEntity>>{
       return roomRepository.getAllForecasts(cityName).stateIn(
            scope = viewModelScope,
            started = SharingStarted.Lazily
            , initialValue = emptyList()
        )
    }

    fun getForecast(id: Int){
         viewModelScope.launch {
          roomRepository.getForecast(id).collect {
              _data.value=it
          }
         }
    }

    @RequiresApi(Build.VERSION_CODES.O)
    fun saveLocation(cityName: String){
        val currentDateTime: String = LocalDateTime.now()
            .format(DateTimeFormatter.ofPattern("MMM d, h a", Locale.ENGLISH))
        viewModelScope.launch {
            roomRepository.saveLocation(LocationEntity(cityName,currentDateTime))
        }


    }

    fun saveWeatherDetails(data: List<ForecastEntity>){
        viewModelScope.launch {
            roomRepository.saveForecast(data)
        }

    }

    fun deleteLocation(cityName: String){
        viewModelScope.launch {
            roomRepository.deleteLocation(cityName)
        }

    }

    fun deleteWeatherdeatil(cityName: String){
        viewModelScope.launch {
            roomRepository.deleteForecast(cityName)
        }

    }


}