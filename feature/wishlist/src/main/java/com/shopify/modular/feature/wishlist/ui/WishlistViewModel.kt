package com.shopify.modular.feature.wishlist.ui

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.shopify.modular.core.common.model.Product
import com.shopify.modular.core.database.dao.WishlistDao
import com.shopify.modular.core.database.entity.WishlistItemEntity
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.flow.SharingStarted
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.map
import kotlinx.coroutines.flow.stateIn
import kotlinx.coroutines.launch
import javax.inject.Inject

@HiltViewModel
class WishlistViewModel @Inject constructor(
    private val wishlistDao: WishlistDao
) : ViewModel() {

    val wishlistItems: StateFlow<List<Product>> = wishlistDao.getAllWishlistItems()
        .map { entities ->
            entities.map { entity ->
                Product(entity.id, entity.name, entity.description, entity.price, entity.imageUrl, entity.category)
            }
        }
        .stateIn(viewModelScope, SharingStarted.WhileSubscribed(5000), emptyList())

    fun removeFromWishlist(product: Product) {
        viewModelScope.launch {
            wishlistDao.removeFromWishlist(
                WishlistItemEntity(product.id, product.name, product.description, product.price, product.imageUrl, product.category)
            )
        }
    }
    
    fun addToWishlist(product: Product) {
        viewModelScope.launch {
            wishlistDao.addToWishlist(
                WishlistItemEntity(product.id, product.name, product.description, product.price, product.imageUrl, product.category)
            )
        }
    }
    
    fun isWished(productId: String) = wishlistDao.isProductInWishlist(productId)
}
