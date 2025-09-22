package com.example.swiftdine.data.model

import androidx.room.Entity
import androidx.room.PrimaryKey

@Entity(tableName = "orders")
data class Order(
    @PrimaryKey val id: String,
    val userId: String,
    val restaurantId: String,
    val items: List<CartItem>,
    val total: Double,
    val status: String,
    val createdAt: Long
)