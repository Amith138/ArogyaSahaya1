package com.healthcare.arogyasahaya.data.entity

import androidx.room.Entity
import androidx.room.PrimaryKey

@Entity(tableName = "user_profile")
data class UserProfile(
    @PrimaryKey(autoGenerate = true)
    val id: Int = 0,
    val name: String,
    val age: Int,
    val chronicConditions: String, // Comma-separated conditions
    val emergencyContact: String,
    val bloodGroup: String = ""
)
