package com.shopify.modular.feature.orders.ui

import androidx.compose.animation.animateContentSize
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.CheckCircle
import androidx.compose.material.icons.filled.LocationOn
import androidx.compose.material.icons.filled.ShoppingCart
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.hilt.navigation.compose.hiltViewModel
import com.shopify.modular.core.common.util.NotificationHelper
import com.shopify.modular.core.database.dao.NotificationDao
import com.shopify.modular.core.database.entity.NotificationEntity
import com.shopify.modular.feature.notifications.ui.NotificationViewModel
import kotlinx.coroutines.delay
import kotlinx.coroutines.launch
import android.Manifest
import android.os.Build
import androidx.activity.compose.rememberLauncherForActivityResult
import androidx.activity.result.contract.ActivityResultContracts

enum class CheckoutStep {
    SHIPPING, SUMMARY, PAYMENT
}

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun CheckoutScreen(
    onOrderSuccess: () -> Unit,
    modifier: Modifier = Modifier,
    cartViewModel: CartViewModel = hiltViewModel(),
    notificationDao: NotificationDao = (hiltViewModel<NotificationViewModel>()).javaClass.let { 
        // We'll use a better way to get the DAO, for now assume it's available via a specific ViewModel or Hilt
        // Refinement: Using a dedicated OrdersViewModel is cleaner
        hiltViewModel<OrdersViewModel>()
    }.notificationDao
) {
    var currentStep by remember { mutableStateOf(CheckoutStep.SHIPPING) }
    val totalAmount by cartViewModel.totalAmount.collectAsState()
    val scope = rememberCoroutineScope()
    var isProcessing by remember { mutableStateOf(false) }

    Scaffold(
        topBar = {
            CenterAlignedTopAppBar(title = { Text("Checkout") })
        }
    ) { padding ->
        Column(
            modifier = modifier
                .fillMaxSize()
                .padding(padding)
                .verticalScroll(rememberScrollState())
                .padding(16.dp),
            horizontalAlignment = Alignment.CenterHorizontally
        ) {
            // Progress Indicator
            Row(
                modifier = Modifier.fillMaxWidth().padding(bottom = 24.dp),
                horizontalArrangement = Arrangement.SpaceEvenly
            ) {
                StepItem("Shipping", Icons.Default.LocationOn, currentStep >= CheckoutStep.SHIPPING)
                StepItem("Summary", Icons.Default.ShoppingCart, currentStep >= CheckoutStep.SUMMARY)
                StepItem("Payment", Icons.Default.CheckCircle, currentStep >= CheckoutStep.PAYMENT)
            }

            Box(modifier = Modifier.animateContentSize()) {
                when (currentStep) {
                    CheckoutStep.SHIPPING -> ShippingStep { currentStep = CheckoutStep.SUMMARY }
                    CheckoutStep.SUMMARY -> SummaryStep(totalAmount) { currentStep = CheckoutStep.PAYMENT }
                    CheckoutStep.PAYMENT -> PaymentStep(isProcessing) {
                        scope.launch {
                            isProcessing = true
                            delay(2000) // Simulate generic bank processing
                            cartViewModel.clearCart()
                            onOrderSuccess()
                        }
                    }
                }
            }
        }
    }
}

@Composable
fun StepItem(label: String, icon: ImageVector, isActive: Boolean) {
    Column(horizontalAlignment = Alignment.CenterHorizontally) {
        Icon(
            icon,
            contentDescription = label,
            tint = if (isActive) MaterialTheme.colorScheme.primary else MaterialTheme.colorScheme.outline
        )
        Text(
            label,
            style = MaterialTheme.typography.labelSmall,
            color = if (isActive) MaterialTheme.colorScheme.primary else MaterialTheme.colorScheme.outline
        )
    }
}

@Composable
fun ShippingStep(onNext: () -> Unit) {
    ShopifyCard {
        Text("Shipping Address", fontWeight = FontWeight.Bold)
        OutlinedTextField(value = "123 Kiri Lane", onValueChange = {}, label = { Text("Street") }, modifier = Modifier.fillMaxWidth())
        OutlinedTextField(value = "New Delhi", onValueChange = {}, label = { Text("City") }, modifier = Modifier.fillMaxWidth())
        OutlinedTextField(value = "110001", onValueChange = {}, label = { Text("Zip Code") }, modifier = Modifier.fillMaxWidth())
        Spacer(modifier = Modifier.height(16.dp))
        PremiumButton(text = "Continue to Summary", onClick = onNext)
    }
}

@Composable
fun SummaryStep(total: Double, onNext: () -> Unit) {
    ShopifyCard {
        Text("Order Summary", fontWeight = FontWeight.Bold)
        Row(Modifier.fillMaxWidth(), Arrangement.SpaceBetween) {
            Text("Items Total")
            Text("₹$total")
        }
        Row(Modifier.fillMaxWidth(), Arrangement.SpaceBetween) {
            Text("Shipping")
            Text("Free", color = MaterialTheme.colorScheme.primary)
        }
        Divider(Modifier.padding(vertical = 8.dp))
        Row(Modifier.fillMaxWidth(), Arrangement.SpaceBetween) {
            Text("Grand Total", fontWeight = FontWeight.ExtraBold)
            Text("₹$total", fontWeight = FontWeight.ExtraBold, color = MaterialTheme.colorScheme.primary)
        }
        Spacer(modifier = Modifier.height(16.dp))
        PremiumButton(text = "Place Order", onClick = onNext)
    }
}

@Composable
fun PaymentStep(isProcessing: Boolean, onPay: () -> Unit) {
    ShopifyCard {
        Text("Secure Payment", fontWeight = FontWeight.Bold)
        Text("Simulated Payment Gateway", style = MaterialTheme.typography.bodySmall)
        Spacer(modifier = Modifier.height(16.dp))
        if (isProcessing) {
            CircularProgressIndicator(modifier = Modifier.align(Alignment.CenterHorizontally))
            Text("Processing Transaction...", modifier = Modifier.padding(top = 8.dp))
        } else {
            PremiumButton(text = "Pay Now", onClick = onPay, isGradient = true)
        }
    }
}
