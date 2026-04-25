package com.kiri_in.feature.search.ui

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.grid.GridCells
import androidx.compose.foundation.lazy.grid.LazyVerticalGrid
import androidx.compose.foundation.lazy.grid.items
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Search
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import androidx.hilt.navigation.compose.hiltViewModel
import com.kiri_in.core.common.model.Product
import com.kiri_in.feature.cart.ui.CartViewModel
import com.kiri_in.core.designsystem.animations.shimmerLoadingAnimation
import com.kiri_in.core.designsystem.product.ProductListItem
import com.kiri_in.core.designsystem.theme.*

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun SearchScreen(
    onProductClick: (Product) -> Unit,
    modifier: Modifier = Modifier,
    searchViewModel: SearchViewModel = hiltViewModel(),
    cartViewModel: CartViewModel = hiltViewModel()
) {
    val searchQuery by searchViewModel.searchQuery.collectAsState()
    val searchResults by searchViewModel.searchResults.collectAsState()
    val isLoading by searchViewModel.isLoading.collectAsState()

    Scaffold(
        containerColor = Color.Transparent,
        topBar = {
            SearchBar(
                query = searchQuery,
                onQueryChange = { searchViewModel.onQueryChange(it) },
                onSearch = { /* Handled by debounce */ },
                active = true,
                onActiveChange = { },
                placeholder = { Text("SEARCH_PRODUCTS", style = KiriTypography.labelSmall) },
                leadingIcon = { Icon(Icons.Default.Search, contentDescription = "Search Icon", tint = ShowroomWhite) },
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(16.dp),
                colors = SearchBarDefaults.colors(
                    containerColor = Color.White.copy(alpha = 0.08f),
                    dividerColor = SilverMist.copy(alpha = 0.2f),
                    inputFieldColors = TextFieldDefaults.colors(
                        focusedTextColor = ShowroomWhite,
                        unfocusedTextColor = ShowroomWhite,
                        cursorColor = ShowroomWhite
                    )
                )
            ) {
                // Search Results Grid
                if (isLoading) {
                    Box(modifier = Modifier.fillMaxSize().padding(16.dp).shimmerLoadingAnimation())
                } else if (searchResults.isNotEmpty()) {
                    LazyVerticalGrid(
                        columns = GridCells.Fixed(2),
                        contentPadding = PaddingValues(16.dp),
                        modifier = Modifier.fillMaxSize()
                    ) {
                        items(searchResults) { product ->
                            ProductListItem(
                                product = product,
                                onProductClick = onProductClick,
                                onAddToCart = { cartViewModel.addToCart(it) }
                            )
                        }
                    }
                } else if (searchQuery.isNotBlank()) {
                    Column(
                        modifier = Modifier.fillMaxSize().padding(32.dp),
                        horizontalAlignment = Alignment.CenterHorizontally,
                        verticalArrangement = Arrangement.Center
                    ) {
                        Text(
                            text = "NO_RESULTS_FOR \"$searchQuery\"",
                            style = KiriTypography.headlineMedium,
                            color = ShowroomWhite,
                            textAlign = TextAlign.Center
                        )
                        Spacer(modifier = Modifier.height(8.dp))
                        Text(
                            text = "CHECK_SPELLING_OR_TRY_GENERAL_KEYWORDS",
                            style = KiriTypography.bodySmall,
                            color = SilverMist,
                            textAlign = TextAlign.Center
                        )
                        Spacer(modifier = Modifier.height(24.dp))
                        TextButton(onClick = { searchViewModel.onQueryChange("") }) {
                            Text("CLEAR_SEARCH", style = KiriTypography.labelSmall, color = ShowroomWhite)
                        }
                    }
                }
            }
        }
    ) { padding ->
        if (searchQuery.isBlank()) {
            Box(
                modifier = modifier
                    .fillMaxSize()
                    .padding(padding),
                contentAlignment = Alignment.Center
            ) {
                Text(
                    "INITIATE_SEARCH_SEQUENCE", 
                    style = KiriTypography.labelSmall, 
                    color = SilverMist
                )
            }
        }
    }
}
