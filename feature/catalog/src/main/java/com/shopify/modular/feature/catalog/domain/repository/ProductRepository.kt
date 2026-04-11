package com.shopify.modular.feature.catalog.domain.repository

import com.shopify.modular.core.common.model.Product
import com.shopify.modular.core.network.api.KiriApiService
import javax.inject.Inject
import javax.inject.Singleton

@Singleton
class ProductRepository @Inject constructor(
    private val apiService: KiriApiService
) {
    suspend fun getProducts(search: String? = null, category: String? = null): List<Product> {
        return try {
            apiService.getProducts(search, category)
        } catch (e: Exception) {
            // Future: Handle error or return cached data
            emptyList()
        }
    }
}
