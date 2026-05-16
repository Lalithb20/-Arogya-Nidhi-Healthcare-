package com.example.arogyanidhi2.data.model

import androidx.room.Entity
import androidx.room.PrimaryKey

@Entity(tableName = "schemes")
data class Scheme(
    @PrimaryKey(autoGenerate = true) val id: Int = 0,
    val name: String,
    val description: String,
    val benefits: String,
    val eligibilityCriteria: String,
    val documentsRequired: List<String>
)
