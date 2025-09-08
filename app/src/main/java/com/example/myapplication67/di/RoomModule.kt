package com.example.myapplication67.di

import android.app.Application
import android.content.Context
import androidx.room.Room
import androidx.room.RoomDatabase
import com.example.myapplication67.data.localdatabase.room.dao.ForecastDao
import com.example.myapplication67.data.localdatabase.room.dao.LocationDao
import com.example.myapplication67.data.localdatabase.room.database.ForecastDatabase
import dagger.Module
import dagger.Provides
import dagger.hilt.InstallIn
import dagger.hilt.android.qualifiers.ApplicationContext
import dagger.hilt.components.SingletonComponent
import javax.inject.Singleton

@Module
@InstallIn(SingletonComponent::class)
object RoomModule {

    @Provides
    @Singleton
    fun provideDatabase(@ApplicationContext appContext: Context): ForecastDatabase{
        return Room.databaseBuilder(appContext, ForecastDatabase::class.java,"forecastdatabase").build()
    }

    @Provides
    @Singleton
    fun provideForecastDao(forecastDatabase:ForecastDatabase): ForecastDao = forecastDatabase.provideForecastDao()

    @Provides
    @Singleton
    fun provideLocationDao(forecastDatabase: ForecastDatabase): LocationDao = forecastDatabase.provideLocationDao()



}