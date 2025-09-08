package com.example.myapplication67.data.localdatabase.room.entity

import androidx.room.Entity
import androidx.room.PrimaryKey

@Entity(tableName = "location")
data class LocationEntity(
   @PrimaryKey
    val cityName: String,
    val lastUpdatedTime: String
)
