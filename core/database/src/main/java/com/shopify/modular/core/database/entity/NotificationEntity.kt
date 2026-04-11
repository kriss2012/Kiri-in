package com.shopify.modular.core.database.entity

import androidx.room.Entity
import androidx.room.PrimaryKey

@Entity(tableName = "notifications")
data class NotificationEntity(
    @PrimaryKey(autoGenerate = true)
    val id: Long = 0,
    val title: String,
    val message: String,
    val quote: String,
    val type: String, // PURCHASE, SALE, SYSTEM
    val timestamp: Long = System.currentTimeMillis()
)
