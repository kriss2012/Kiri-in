package com.shopify.modular.core.database.db

import androidx.room.Database
import androidx.room.RoomDatabase
import com.shopify.modular.core.database.dao.WishlistDao
import com.shopify.modular.core.database.entity.WishlistItemEntity

@Database(entities = [WishlistItemEntity::class], version = 1, exportSchema = false)
abstract class KiriDatabase : RoomDatabase() {
    abstract fun wishlistDao(): WishlistDao
}
