package com.shopify.modular.core.common.viewmodel

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.shopify.modular.core.common.model.Product
import com.shopify.modular.core.database.dao.CartDao
import com.shopify.modular.core.database.entity.CartItemEntity
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.flow.SharingStarted
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.map
import kotlinx.coroutines.flow.stateIn
import kotlinx.coroutines.launch
import javax.inject.Inject

@HiltViewModel
class CartViewModel @Inject constructor(
    private val cartDao: CartDao
) : ViewModel() {

    val cartItems: StateFlow<List<Product>> = cartDao.getAllCartItems()
        .map { entities ->
            entities.map { entity ->
                Product(entity.id, entity.name, entity.description, entity.price, entity.imageUrl, entity.category)
            }
        }
        .stateIn(viewModelScope, SharingStarted.WhileSubscribed(5000), emptyList())

    val totalAmount: StateFlow<Double> = cartDao.getAllCartItems()
        .map { it.sumOf { item -> item.price * item.quantity } }
        .stateIn(viewModelScope, SharingStarted.WhileSubscribed(5000), 0.0)

    fun addToCart(product: Product) {
        viewModelScope.launch {
            cartDao.addToCart(
                CartItemEntity(product.id, product.name, product.description, product.price, product.imageUrl, product.category)
            )
        }
    }

    fun removeFromCart(productId: String) {
        viewModelScope.launch {
            // Room handles delete by entity primary key
            // Note: In a production app, we would fetch the entity or use a Query
            // Here we create a dummy entity with the same ID
            cartDao.removeFromCart(
                CartItemEntity(productId, "", "", 0.0, "", "")
            )
        }
    }

    val cartQuantities: StateFlow<Map<String, Int>> = cartDao.getAllCartItems()
        .map { it.associate { item -> item.id to item.quantity } }
        .stateIn(viewModelScope, SharingStarted.WhileSubscribed(5000), emptyMap())

    fun updateQuantity(productId: String, increment: Boolean) {
        viewModelScope.launch {
            if (increment) cartDao.incrementQuantity(productId)
            else cartDao.decrementQuantity(productId)
        }
    }

    fun clearCart() {
        viewModelScope.launch {
            cartDao.clearCart()
        }
    }
}
