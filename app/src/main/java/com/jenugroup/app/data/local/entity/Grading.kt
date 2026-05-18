package com.jenugroup.app.data.local.entity

import androidx.room.Entity
import androidx.room.PrimaryKey

@Entity(tableName = "gradings")
data class Grading(
    @PrimaryKey(autoGenerate = false) val id: String,
    val harvestId: String,
    val moistureContent: Double,
    val colorGrade: String,
    val gradeLevel: String,
    val dateGraded: Long
)
