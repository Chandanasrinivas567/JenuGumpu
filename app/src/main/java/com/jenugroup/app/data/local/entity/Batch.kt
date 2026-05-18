package com.jenugroup.app.data.local.entity

import androidx.room.Entity
import androidx.room.PrimaryKey

@Entity(tableName = "batches")
data class Batch(
    @PrimaryKey(autoGenerate = false) val id: String,
    val dateCreated: Long,
    val totalQuantityKg: Double,
    val status: String, // e.g. "Pending", "Sold"
    val blockchainHash: String = ""
)
