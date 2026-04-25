package com.kiri_in.feature.catalog.ui

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyRow
import androidx.compose.foundation.lazy.grid.GridCells
import androidx.compose.foundation.lazy.grid.LazyVerticalGrid
import androidx.compose.foundation.lazy.grid.items
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Notifications
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.unit.dp
import androidx.hilt.navigation.compose.hiltViewModel
import com.kiri_in.core.common.model.Product
import com.kiri_in.feature.cart.ui.CartViewModel
import com.kiri_in.core.designsystem.animations.shimmerLoadingAnimation
import com.kiri_in.core.designsystem.product.ProductListItem
import com.kiri_in.core.designsystem.theme.*
import com.kiri_in.feature.wishlist.ui.WishlistViewModel

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun ProductListScreen(
    onProductClick: (Product) -> Unit,
    onNotificationClick: () -> Unit,
    modifier: Modifier = Modifier,
    cartViewModel: CartViewModel = hiltViewModel(),
    catalogViewModel: CatalogViewModel = hiltViewModel(),
    wishlistViewModel: WishlistViewModel = hiltViewModel()
) {
    val products by catalogViewModel.products.collectAsState()
    val isLoading by catalogViewModel.isLoading.collectAsState()
    val selectedCategory by catalogViewModel.selectedCategory.collectAsState()

    val categories = listOf("All", "Footwear", "Electronics", "Fashion", "Audio", "Mobile")

    Scaffold(
        topBar = {
            TopAppBar(
                title = { 
                    Text("KIRI_CATALOG", style = KiriTypography.labelLarge) 
                },
                actions = {
                    IconButton(onClick = onNotificationClick) {
                        Icon(Icons.Default.Notifications, contentDescription = "Notifications")
                    }
                },
                colors = TopAppBarDefaults.topAppBarColors(
                    containerColor = Color.White.copy(alpha = 0.05f),
                    titleContentColor = ShowroomWhite,
                    actionIconContentColor = ShowroomWhite
                ),
                modifier = Modifier.background(
                    Brush.verticalGradient(listOf(Color.Black.copy(alpha = 0.3f), Color.Transparent))
                )
            )
        },
        containerColor = Color.Transparent
    ) { padding ->
        Column(modifier = modifier.padding(top = padding.calculateTopPadding())) {
            // Category Ribbon
            LazyRow(
                contentPadding = PaddingValues(horizontal = 16.dp, vertical = 8.dp),
                horizontalArrangement = Arrangement.spacedBy(8.dp)
            ) {
                if (isLoading) {
                    items(5) {
                        Box(
                            modifier = Modifier
                                .width(80.dp)
                                .height(32.dp)
                                .shimmerLoadingAnimation()
                        )
                    }
                } else {
                    items(categories) { category ->
                        val isSelected = (category == "All" && selectedCategory == null) || (category == selectedCategory)
                        FilterChip(
                            selected = isSelected,
                            onClick = { 
                                catalogViewModel.setCategory(if (category == "All") null else category)
                            },
                            label = { Text(category.uppercase(), style = KiriTypography.labelSmall) },
                            shape = RoundedCornerShape(4.dp),
                            colors = FilterChipDefaults.filterChipColors(
                                selectedContainerColor = ShowroomWhite,
                                selectedLabelColor = VelvetBlack,
                                containerColor = Color.White.copy(alpha = 0.1f),
                                labelColor = SilverMist
                            ),
                            border = FilterChipDefaults.filterChipBorder(
                                borderColor = if (isSelected) ShowroomWhite else SilverMist.copy(alpha = 0.3f),
                                borderWidth = 1.dp
                            )
                        )
                    }
                }
            }

            LazyVerticalGrid(
                columns = GridCells.Fixed(2),
                contentPadding = PaddingValues(
                    start = 8.dp,
                    end = 8.dp,
                    top = 8.dp,
                    bottom = padding.calculateBottomPadding() + 8.dp
                ),
                modifier = Modifier.fillMaxSize()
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
                        val isWished by wishlistViewModel.isWished(product.id).collectAsState(initial = false)
                        ProductListItem(
                            product = product,
                            onProductClick = onProductClick,
                            onAddToCart = { cartViewModel.addToCart(it) },
                            isWished = isWished,
                            onWishClick = {
                                if (isWished) wishlistViewModel.removeFromWishlist(product)
                                else wishlistViewModel.addToWishlist(product)
                            }
                        )
                    }
                }
            }
        }
    }
}
