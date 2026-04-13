package com.kiri.in.core.database.db

import androidx.room.Database
import androidx.room.RoomDatabase
import com.kiri.in.core.database.dao.CartDao
import com.kiri.in.core.database.dao.NotificationDao
import com.kiri.in.core.database.dao.WishlistDao
import com.kiri.in.core.database.entity.CartItemEntity
import com.kiri.in.core.database.entity.NotificationEntity
import com.kiri.in.core.database.entity.WishlistItemEntity

@Database(
    entities = [WishlistItemEntity::class, CartItemEntity::class, NotificationEntity::class],
    version = 1,
    exportSchema = false
)
abstract class KiriDatabase : RoomDatabase() {
    abstract fun wishlistDao(): WishlistDao
    abstract fun cartDao(): CartDao
    abstract fun notificationDao(): NotificationDao
}
