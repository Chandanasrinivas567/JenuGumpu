package com.jenugroup.app.data.local.entity

import androidx.room.Entity
import androidx.room.PrimaryKey

@Entity(tableName = "stocks")
data class Stock(
    @PrimaryKey(autoGenerate = false) val id: String,
    val honeyType: String,
    val totalQuantityKg: Double,
    val location: String,
    val lastUpdated: Long
)
