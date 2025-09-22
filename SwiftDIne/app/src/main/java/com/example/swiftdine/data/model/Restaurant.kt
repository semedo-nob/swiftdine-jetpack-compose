package com.example.swiftdine.data.model

import androidx.room.Entity
import androidx.room.PrimaryKey

@Entity(tableName = "restaurants")
data class Restaurant(
    @PrimaryKey val id: String,
    val name: String,
    val description: String,
    val imageUrl: String?,
    val address: String,
    val rating: Float
)