package com.kiri_in.feature.cart.ui

import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Add
import androidx.compose.material.icons.filled.Remove
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.hilt.navigation.compose.hiltViewModel
import com.kiri_in.core.common.model.Product
import com.kiri_in.core.designsystem.components.PremiumButton
import com.kiri_in.core.designsystem.components.KiriCard
import com.kiri_in.core.designsystem.theme.*

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun CartScreen(
    onCheckoutClick: () -> Unit,
    modifier: Modifier = Modifier,
    viewModel: CartViewModel = hiltViewModel()
) {
    val cartItems by viewModel.cartItems.collectAsState()
    val totalAmount by viewModel.totalAmount.collectAsState()
    val quantities by viewModel.cartQuantities.collectAsState()

    Scaffold(
        topBar = {
            TopAppBar(
                title = { Text("SYSTEM_CART", style = KiriTypography.labelLarge) },
                colors = TopAppBarDefaults.topAppBarColors(
                    containerColor = VelvetBlack,
                    titleContentColor = ShowroomWhite
                )
            )
        },
        containerColor = VelvetBlack
    ) { padding ->
        if (cartItems.isEmpty()) {
            Box(modifier = Modifier.fillMaxSize().padding(padding), contentAlignment = Alignment.Center) {
                Text("EMPTY_REGISTRY", style = KiriTypography.bodySmall, color = SilverMist)
            }
        } else {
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
                        val qty = quantities[product.id] ?: 1
                        KiriCard(
                            containerColor = DarkGray,
                            modifier = Modifier.fillMaxWidth()
                        ) {
                            Row(
                                verticalAlignment = Alignment.CenterVertically,
                                modifier = Modifier.fillMaxWidth().padding(8.dp)
                            ) {
                                Column(modifier = Modifier.weight(1f)) {
                                    Text(product.name.uppercase(), style = KiriTypography.labelLarge, color = ShowroomWhite)
                                    Text("VALUE: ₹${product.price}", style = KiriTypography.bodySmall, color = SilverMist)
                                }
                                
                                Row(
                                    verticalAlignment = Alignment.CenterVertically,
                                    modifier = Modifier.background(VelvetBlack, RoundedCornerShape(4.dp)).border(BorderStroke(1.dp, SilverMist.copy(alpha = 0.2f)), RoundedCornerShape(4.dp))
                                ) {
                                    IconButton(onClick = { viewModel.updateQuantity(product.id, false) }) {
                                        Icon(Icons.Default.Remove, contentDescription = "Decrease", tint = ShowroomWhite)
                                    }
                                    Text("$qty", style = KiriTypography.labelMedium, color = ShowroomWhite, modifier = Modifier.padding(horizontal = 8.dp))
                                    IconButton(onClick = { viewModel.updateQuantity(product.id, true) }) {
                                        Icon(Icons.Default.Add, contentDescription = "Increase", tint = ShowroomWhite)
                                    }
                                }
                            }
                        }
                    }
                }

                Card(
                    modifier = Modifier.padding(16.dp).fillMaxWidth(),
                    shape = RoundedCornerShape(16.dp),
                    colors = CardDefaults.cardColors(containerColor = DarkGray),
                    border = BorderStroke(1.dp, SilverMist.copy(alpha = 0.1f))
                ) {
                    Column(modifier = Modifier.padding(24.dp)) {
                        Row(
                            modifier = Modifier.fillMaxWidth(),
                            horizontalArrangement = Arrangement.SpaceBetween
                        ) {
                            Text("TOTAL_VALUE", style = KiriTypography.labelLarge, color = SilverMist)
                            Text("₹$totalAmount", style = KiriTypography.labelLarge, color = ShowroomWhite)
                        }
                        
                        Spacer(modifier = Modifier.height(24.dp))
                        
                        PremiumButton(
                            text = "EXECUTE_CHECKOUT",
                            onClick = onCheckoutClick
                        )
                    }
                }
            }
        }
    }
}
