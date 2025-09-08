package com.example.myapplication67.data.localdatabase.room.entity

import androidx.room.Entity
import androidx.room.PrimaryKey

@Entity(tableName = "forecast")
data class ForecastEntity(
    @PrimaryKey(autoGenerate = true)
    val id:Int,
    val time: String,
    val date: String,
    val day: String,
    val temperature: String,
    val feelsLike: String,
    val pressure: Int,
    val humidity: Int,
    val windSpeed: String,
    val icon: String,
    val city: String,
    val weatherDescription: String
)
