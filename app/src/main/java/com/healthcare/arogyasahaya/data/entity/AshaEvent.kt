package com.healthcare.arogyasahaya.data.entity

import androidx.room.Entity
import androidx.room.PrimaryKey

@Entity(tableName = "asha_events")
data class AshaEvent(
    @PrimaryKey(autoGenerate = true)
    val id: Int = 0,
    val eventName: String,
    val eventDate: Long, // Timestamp
    val location: String,
    val description: String = "",
    val isCompleted: Boolean = false
)
