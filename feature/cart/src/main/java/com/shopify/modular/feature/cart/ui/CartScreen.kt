package com.shopify.modular.feature.cart.ui

import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import com.shopify.modular.core.common.model.Product
import com.shopify.modular.core.designsystem.components.PremiumButton
import com.shopify.modular.core.designsystem.components.ShopifyCard

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun CartScreen(
    onCheckoutClick: () -> Unit,
    modifier: Modifier = Modifier
) {
    // Mock Cart Data
    val cartItems = listOf(
        Product("1", "Premium Nike Shoes", "", 5999.0, "", "Footwear"),
        Product("4", "Sony WH-1000XM5", "", 29999.0, "", "Audio")
    )
    
    val totalAmount = cartItems.sumOf { it.price }

    Scaffold(
        topBar = {
            TopAppBar(title = { Text("My Cart", fontWeight = FontWeight.Bold) })
        }
    ) { padding ->
        Column(
            modifier = modifier
                .fillMaxSize()
                .padding(padding)
        ) {
            LazyColumn(
                modifier = Modifier.weight(1f),
                contentPadding = PaddingValues(16.dp),
                verticalArrangement = Arrangement.spacedBy(16.dp)
            ) {
                items(cartItems) { product ->
                    ShopifyCard {
                        Row(
                            verticalAlignment = Alignment.CenterVertically,
                            modifier = Modifier.fillMaxWidth()
                        ) {
                            Column(modifier = Modifier.weight(1f)) {
                                Text(product.name, fontWeight = FontWeight.SemiBold)
                                Text("₹${product.price}", color = MaterialTheme.colorScheme.primary)
                            }
                            Text("Qty: 1", style = MaterialTheme.typography.bodySmall)
                        }
                    }
                }
            }

            ShopifyCard(
                modifier = Modifier.padding(16.dp),
                containerColor = MaterialTheme.colorScheme.surfaceVariant
            ) {
                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.SpaceBetween
                ) {
                    Text("Total", fontWeight = FontWeight.Bold, style = MaterialTheme.typography.titleLarge)
                    Text("₹$totalAmount", fontWeight = FontWeight.Bold, style = MaterialTheme.typography.titleLarge, color = MaterialTheme.colorScheme.primary)
                }
                
                Spacer(modifier = Modifier.height(16.dp))
                
                PremiumButton(
                    text = "Checkout Now",
                    onClick = onCheckoutClick,
                    isGradient = true
                )
            }
        }
    }
}
