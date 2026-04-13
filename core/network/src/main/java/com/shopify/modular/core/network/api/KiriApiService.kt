package com.shopify.modular.core.network.api

import com.shopify.modular.core.common.model.Product
import retrofit2.http.Body
import retrofit2.http.GET
import retrofit2.http.POST
import retrofit2.http.Path
import retrofit2.http.Query

interface KiriApiService {
    @GET("products")
    suspend fun getProducts(
        @Query("search") search: String? = null,
        @Query("category") category: String? = null
    ): List<Product>

    @GET("products/{id}")
    suspend fun getProductById(@Path("id") id: String): Product

    @POST("orders")
    suspend fun placeOrder(@Body order: Map<String, String>): Map<String, String>
}
