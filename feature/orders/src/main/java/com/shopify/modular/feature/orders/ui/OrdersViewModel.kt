package com.shopify.modular.feature.orders.ui

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.shopify.modular.core.common.util.LocationHelper
import com.shopify.modular.core.common.util.NotificationHelper
import com.shopify.modular.core.database.dao.NotificationDao
import com.shopify.modular.core.database.entity.NotificationEntity
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.launch
import javax.inject.Inject

@HiltViewModel
class OrdersViewModel @Inject constructor(
    private val notificationHelper: NotificationHelper,
    private val notificationDao: NotificationDao,
    private val locationHelper: LocationHelper
) : ViewModel() {

    private val _detectedAddress = MutableStateFlow<LocationHelper.AddressResult?>(null)
    val detectedAddress = _detectedAddress.asStateFlow()

    fun detectLocation() {
        viewModelScope.launch {
            _detectedAddress.value = locationHelper.getCurrentAddress()
        }
    }

    fun finalizeOrder(total: Double) {
        viewModelScope.launch {
            val title = "Order Placed Successfully! 🎉"
            val message = "Your order for ₹$total is being prepared."
            
            // Trigger System Notification and get the random quote used
            val quote = notificationHelper.showNotification(title, message)
            
            // Save to local notification history
            notificationDao.addNotification(
                NotificationEntity(
                    title = title,
                    message = message,
                    quote = quote,
                    type = "PURCHASE"
                )
            )
        }
    }
}
