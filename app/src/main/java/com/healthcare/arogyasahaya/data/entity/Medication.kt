package com.healthcare.arogyasahaya.data.entity

import androidx.room.Entity
import androidx.room.PrimaryKey

@Entity(tableName = "medications")
data class Medication(
    @PrimaryKey(autoGenerate = true)
    val id: Int = 0,
    val medicineName: String,
    val dosage: String,
    val frequency: String, // Morning, Afternoon, Night
    val timeMorning: String = "",
    val timeAfternoon: String = "",
    val timeNight: String = "",
    val isActive: Boolean = true,
    val notes: String = ""
)
