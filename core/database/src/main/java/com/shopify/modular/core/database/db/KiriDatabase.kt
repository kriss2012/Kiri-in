package com.shopify.modular.core.database.db

import androidx.room.Database
import androidx.room.RoomDatabase
import com.shopify.modular.core.database.dao.CartDao
import com.shopify.modular.core.database.dao.NotificationDao
import com.shopify.modular.core.database.dao.WishlistDao
import com.shopify.modular.core.database.entity.CartItemEntity
import com.shopify.modular.core.database.entity.NotificationEntity
import com.shopify.modular.core.database.entity.WishlistItemEntity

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
