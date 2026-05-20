package com.healthcare.arogyasahaya.data.entity

import androidx.room.Entity
import androidx.room.PrimaryKey

@Entity(tableName = "vital_logs")
data class VitalLog(
    @PrimaryKey(autoGenerate = true)
    val id: Int = 0,
    val date: Long, // Timestamp
    val bloodPressureSystolic: Int = 0,
    val bloodPressureDiastolic: Int = 0,
    val heartRate: Int = 0,
    val glucoseLevel: Float = 0f,
    val notes: String = ""
)
