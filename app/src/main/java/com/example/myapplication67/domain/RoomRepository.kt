package com.example.myapplication67.domain

import android.R
import com.example.myapplication67.data.localdatabase.room.dao.ForecastDao
import com.example.myapplication67.data.localdatabase.room.dao.LocationDao
import com.example.myapplication67.data.localdatabase.room.entity.ForecastEntity
import com.example.myapplication67.data.localdatabase.room.entity.LocationEntity
import kotlinx.coroutines.flow.Flow
import javax.inject.Inject

class RoomRepository @Inject constructor( private val forecastDao: ForecastDao,private val locationDao: LocationDao) {

     fun getAllForecasts(cityName: String): Flow<List<ForecastEntity>> = forecastDao.getAllForecast(cityName)
    fun getForecast(id: Int): Flow<ForecastEntity> = forecastDao.getForecast(id)

     fun  getAllSavedLocations(): Flow<List<LocationEntity>> = locationDao.getALlSavedLocation()

   suspend  fun  saveLocation(locationEntity: LocationEntity) =  locationDao.saveLocation(locationEntity)
   suspend  fun  saveForecast(forecatItems: List<ForecastEntity>) = forecastDao.insertAll(forecatItems)

   suspend  fun deleteForecast(cityName: String) = forecastDao.deleteForecast(cityName)
    suspend fun deleteLocation(cityName: String) = locationDao.deleteLocation(cityName)
}