package com.shopify.modular.core.database.dao

import androidx.room.*
import com.shopify.modular.core.database.entity.CartItemEntity
import kotlinx.coroutines.flow.Flow

@Dao
interface CartDao {
    @Query("SELECT * FROM cart_items")
    fun getAllCartItems(): Flow<List<CartItemEntity>>

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun addToCart(item: CartItemEntity)

    @Query("UPDATE cart_items SET quantity = quantity + 1 WHERE id = :id")
    suspend fun incrementQuantity(id: String)

    @Query("UPDATE cart_items SET quantity = CASE WHEN quantity > 1 THEN quantity - 1 ELSE quantity END WHERE id = :id")
    suspend fun decrementQuantity(id: String)

    @Update
    suspend fun updateQuantity(item: CartItemEntity)

    @Delete
    suspend fun removeFromCart(item: CartItemEntity)

    @Query("DELETE FROM cart_items")
    suspend fun clearCart()

    @Query("SELECT SUM(quantity) FROM cart_items")
    fun getCartCount(): Flow<Int?>
}
