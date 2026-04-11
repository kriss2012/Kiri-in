package com.shopify.modular.core.database.dao

import androidx.room.*
import com.shopify.modular.core.database.entity.WishlistItemEntity
import kotlinx.coroutines.flow.Flow

@Dao
interface WishlistDao {
    @Query("SELECT * FROM wishlist_items ORDER BY addedAt DESC")
    fun getAllWishlistItems(): Flow<List<WishlistItemEntity>>

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun addToWishlist(item: WishlistItemEntity)

    @Delete
    suspend fun removeFromWishlist(item: WishlistItemEntity)

    @Query("SELECT EXISTS(SELECT * FROM wishlist_items WHERE id = :productId)")
    fun isProductInWishlist(productId: String): Flow<Boolean>
}
