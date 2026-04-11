package com.shopify.modular.feature.catalog.ui

import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.grid.GridCells
import androidx.compose.foundation.lazy.grid.LazyVerticalGrid
import androidx.compose.foundation.lazy.grid.items
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.hilt.navigation.compose.hiltViewModel
import com.shopify.modular.core.common.model.Product
import com.shopify.modular.core.common.viewmodel.CartViewModel
import com.shopify.modular.core.designsystem.animations.shimmerLoadingAnimation
import com.shopify.modular.feature.catalog.ui.components.ProductListItem

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun ProductListScreen(
    onProductClick: (Product) -> Unit,
    modifier: Modifier = Modifier,
    cartViewModel: CartViewModel = hiltViewModel(),
    catalogViewModel: CatalogViewModel = hiltViewModel()
) {
    val products by catalogViewModel.products.collectAsState()
    val isLoading by catalogViewModel.isLoading.collectAsState()

    Scaffold(
        topBar = {
            TopAppBar(
                title = { 
                    Text("Shopify Store", fontWeight = FontWeight.Bold) 
                },
                colors = TopAppBarDefaults.topAppBarColors(
                    containerColor = MaterialTheme.colorScheme.background
                )
            )
        }
    ) { padding ->
        LazyVerticalGrid(
            columns = GridCells.Fixed(2),
            contentPadding = PaddingValues(
                start = 8.dp,
                end = 8.dp,
                top = padding.calculateTopPadding() + 8.dp,
                bottom = padding.calculateBottomPadding() + 8.dp
            ),
            modifier = modifier.fillMaxSize()
        ) {
            if (isLoading) {
                items(6) {
                    Box(
                        modifier = Modifier
                            .padding(8.dp)
                            .fillMaxWidth()
                            .height(240.dp)
                            .shimmerLoadingAnimation()
                    )
                }
            } else {
                items(products) { product ->
                    ProductListItem(
                        product = product,
                        onProductClick = onProductClick,
                        onAddToCart = { cartViewModel.addToCart(it) }
                    )
                }
            }
        }
    }
}
