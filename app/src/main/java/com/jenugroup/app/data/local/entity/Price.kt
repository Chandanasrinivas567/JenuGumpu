package com.jenugroup.app.data.local.entity

import androidx.room.Entity
import androidx.room.PrimaryKey

@Entity(tableName = "prices")
data class Price(
    @PrimaryKey(autoGenerate = true) val id: Int = 0,
    val date: Long,
    val pricePerKg: Double,
    val marketName: String,
    val floralSource: String
)
