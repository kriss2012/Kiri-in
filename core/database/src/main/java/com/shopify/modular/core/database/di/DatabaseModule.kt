package com.shopify.modular.core.database.di

import android.content.Context
import androidx.room.Room
import com.shopify.modular.core.database.dao.WishlistDao
import com.shopify.modular.core.database.db.KiriDatabase
import dagger.Module
import dagger.Provides
import dagger.hilt.InstallIn
import dagger.hilt.android.qualifiers.ApplicationContext
import dagger.hilt.components.SingletonComponent
import javax.inject.Singleton

@Module
@InstallIn(SingletonComponent)
object DatabaseModule {

    @Provides
    @Singleton
    fun provideKiriDatabase(@ApplicationContext context: Context): KiriDatabase {
        return Room.databaseBuilder(
            context,
            KiriDatabase::class.java,
            "kiri_database"
        ).build()
    }

    @Provides
    fun provideWishlistDao(database: KiriDatabase): WishlistDao {
        return database.wishlistDao()
    }
}
