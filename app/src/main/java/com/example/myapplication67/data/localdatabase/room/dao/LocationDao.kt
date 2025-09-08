package com.example.myapplication67.data.localdatabase.room.dao

import androidx.room.Dao
import androidx.room.Insert
import androidx.room.OnConflictStrategy
import androidx.room.Query
import com.example.myapplication67.data.localdatabase.room.entity.LocationEntity
import kotlinx.coroutines.flow.Flow

@Dao
interface LocationDao {

    @Query("SELECT * FROM location")
     fun getALlSavedLocation(): Flow<List<LocationEntity>>

    @Query("DELETE FROM location WHERE cityName = :cityName")
   suspend  fun deleteLocation(cityName: String)

    @Insert(onConflict = OnConflictStrategy.REPLACE)
  suspend   fun saveLocation(locationEntity: LocationEntity)
}