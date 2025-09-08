package com.example.myapplication67.data.localdatabase.room.dao

import android.R
import androidx.room.Dao
import androidx.room.Delete
import androidx.room.Insert
import androidx.room.OnConflictStrategy
import androidx.room.Query
import com.example.myapplication67.data.localdatabase.room.entity.ForecastEntity
import kotlinx.coroutines.flow.Flow

@Dao
interface ForecastDao {

    @Query("SELECT * FROM forecast WHERE city = :cityName")
    fun getAllForecast(cityName: String): Flow<List<ForecastEntity>>
    @Query("SELECT * FROM forecast WHERE id = :id")
    fun getForecast(id: Int): Flow<ForecastEntity>

    @Insert(onConflict = OnConflictStrategy.REPLACE)
   suspend fun insertAll(forecast: List<ForecastEntity>)

  @Query("DELETE FROM forecast WHERE city = :cityName")
    suspend fun deleteForecast(cityName: String)

}