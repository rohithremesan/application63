package com.example.myapplication67.data.localdatabase.room.database

import androidx.room.Database
import androidx.room.RoomDatabase
import com.example.myapplication67.data.localdatabase.room.dao.ForecastDao
import com.example.myapplication67.data.localdatabase.room.dao.LocationDao
import com.example.myapplication67.data.localdatabase.room.entity.ForecastEntity
import com.example.myapplication67.data.localdatabase.room.entity.LocationEntity

@Database(entities = [ForecastEntity::class, LocationEntity::class], version = 1)
abstract class ForecastDatabase: RoomDatabase() {

    abstract  fun provideForecastDao(): ForecastDao
    abstract fun provideLocationDao(): LocationDao
}