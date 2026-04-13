package com.shopify.modular.feature.search.ui

import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.grid.GridCells
import androidx.compose.foundation.lazy.grid.LazyVerticalGrid
import androidx.compose.foundation.lazy.grid.items
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Search
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import androidx.hilt.navigation.compose.hiltViewModel
import com.shopify.modular.core.common.model.Product
import com.shopify.modular.core.common.viewmodel.CartViewModel
import com.shopify.modular.core.designsystem.animations.shimmerLoadingAnimation
import com.shopify.modular.feature.catalog.ui.components.ProductListItem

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
        topBar = {
            SearchBar(
                query = searchQuery,
                onQueryChange = { searchViewModel.onQueryChange(it) },
                onSearch = { /* Handled by debounce */ },
                active = true,
                onActiveChange = { },
                placeholder = { Text("Search Products...") },
                leadingIcon = { Icon(Icons.Default.Search, contentDescription = "Search Icon") },
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(16.dp)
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
                        horizontalAlignment = androidx.compose.ui.Alignment.CenterHorizontally,
                        verticalArrangement = Arrangement.Center
                    ) {
                        Text(
                            text = "No results for \"$searchQuery\"",
                            style = MaterialTheme.typography.headlineSmall,
                            fontWeight = FontWeight.Bold
                        )
                        Spacer(modifier = Modifier.height(8.dp))
                        Text(
                            text = "Check the spelling or try a more general keyword.",
                            style = MaterialTheme.typography.bodyMedium,
                            color = MaterialTheme.colorScheme.onSurfaceVariant,
                            textAlign = androidx.compose.ui.text.style.TextAlign.Center
                        )
                        Spacer(modifier = Modifier.height(24.dp))
                        Button(onClick = { searchViewModel.onQueryChange("") }) {
                            Text("Clear Search")
                        }
                    }
                }
            }
        }
    ) { padding ->
        // This is a placeholder for the "Initial state" (trending items etc.)
        if (searchQuery.isBlank()) {
            Box(
                modifier = modifier
                    .fillMaxSize()
                    .padding(padding),
                contentAlignment = androidx.compose.ui.Alignment.Center
            ) {
                Text("Start typing to search Kiri-in", style = MaterialTheme.typography.bodyLarge)
            }
        }
    }
}
