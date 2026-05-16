package com.example.arogyanidhi2.data.model

import androidx.room.Entity
import androidx.room.PrimaryKey

@Entity(tableName = "hospitals")
data class Hospital(
    @PrimaryKey(autoGenerate = true) val id: Int = 0,
    val name: String,
    val address: String,
    val district: String,
    val phoneNumber: String,
    val acceptedSchemes: List<String>,
    val isGovernment: Boolean
)
