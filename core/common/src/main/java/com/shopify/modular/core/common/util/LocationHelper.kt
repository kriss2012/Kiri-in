package com.shopify.modular.core.common.util

import android.annotation.SuppressLint
import android.content.Context
import android.location.Geocoder
import com.google.android.gms.location.FusedLocationProviderClient
import com.google.android.gms.location.LocationServices
import com.google.android.gms.location.Priority
import dagger.hilt.android.qualifiers.ApplicationContext
import kotlinx.coroutines.tasks.await
import java.util.*
import javax.inject.Inject
import javax.inject.Singleton

@Singleton
class LocationHelper @Inject constructor(
    @ApplicationContext private val context: Context
) {
    private val fusedLocationClient: FusedLocationProviderClient =
        LocationServices.getFusedLocationProviderClient(context)

    private val centerLat = 20.664304
    private val centerLng = 75.327098
    private val maxDistanceMeters = 10000.0 // 10 km

    @SuppressLint("MissingPermission")
    suspend fun getCurrentAddress(): AddressResult? {
        return try {
            val location = fusedLocationClient.getCurrentLocation(
                Priority.PRIORITY_BALANCED_POWER_ACCURACY,
                null
            ).await()

            location?.let {
                val distance = calculateDistance(it.latitude, it.longitude, centerLat, centerLng)
                val isEligible = distance <= maxDistanceMeters

                val geocoder = Geocoder(context, Locale.getDefault())
                val addresses = try {
                    geocoder.getFromLocation(it.latitude, it.longitude, 1)
                } catch (e: Exception) {
                    null
                }
                
                if (!addresses.isNullOrEmpty()) {
                    val address = addresses[0]
                    AddressResult(
                        street = address.getAddressLine(0) ?: "",
                        city = address.locality ?: "",
                        zipCode = address.postalCode ?: "",
                        isEligible = isEligible,
                        distanceKm = distance / 1000.0
                    )
                } else {
                    // Fallback: Still return eligibility and distance even if address lookup fails
                    AddressResult(
                        street = "Unknown Street",
                        city = "Unknown City",
                        zipCode = "",
                        isEligible = isEligible,
                        distanceKm = distance / 1000.0
                    )
                }
            }
        } catch (e: Exception) {
            null
        }
    }

    private fun calculateDistance(lat1: Double, lon1: Double, lat2: Double, lon2: Double): Double {
        val r = 6371e3 // Earth radius in meters
        val phi1 = Math.toRadians(lat1)
        val phi2 = Math.toRadians(lat2)
        val deltaPhi = Math.toRadians(lat2 - lat1)
        val deltaLambda = Math.toRadians(lon2 - lon1)

        val a = Math.sin(deltaPhi / 2) * Math.sin(deltaPhi / 2) +
                Math.cos(phi1) * Math.cos(phi2) *
                Math.sin(deltaLambda / 2) * Math.sin(deltaLambda / 2)
        val c = 2 * Math.atan2(Math.sqrt(a), Math.sqrt(1 - a))

        return r * c
    }

    data class AddressResult(
        val street: String,
        val city: String,
        val zipCode: String,
        val isEligible: Boolean = true,
        val distanceKm: Double = 0.0
    )
}
