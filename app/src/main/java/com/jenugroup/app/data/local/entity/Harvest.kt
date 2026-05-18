package com.jenugroup.app.data.local.entity

import androidx.room.Entity
import androidx.room.PrimaryKey

@Entity(tableName = "harvests")
data class Harvest(
    @PrimaryKey(autoGenerate = true) val id: Int = 0,
    val date: Long,
    val floralSource: String,
    val grade: String,
    val quantityKg: Double,
    val batchId: String? = null
)
