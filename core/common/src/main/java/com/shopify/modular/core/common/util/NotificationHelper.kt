package com.shopify.modular.core.common.util

import android.app.NotificationChannel
import android.app.NotificationManager
import android.content.Context
import android.os.Build
import androidx.core.app.NotificationCompat
import androidx.core.app.NotificationManagerCompat
import com.shopify.modular.core.common.R
import dagger.hilt.android.qualifiers.ApplicationContext
import javax.inject.Inject
import javax.inject.Singleton

@Singleton
class NotificationHelper @Inject constructor(
    @ApplicationContext private val context: Context
) {
    private val channelId = "kiri_cart_notifications"
    private val quotes = listOf(
        "Happiness is not in money, but in shopping.",
        "Shopping is my cardio.",
        "Treat yourself, you deserve it!",
        "Life is short, buy the shoes.",
        "Whoever said money can't buy happiness simply didn't know where to go shopping.",
        "Your style, your rules. KiriCart it!",
        "New day, new outfit, new vibes."
    )

    init {
        createNotificationChannel()
    }

    private fun createNotificationChannel() {
        if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.O) {
            val name = "KiriCart Alerts"
            val descriptionText = "Notifications for orders, sales, and quotes"
            val importance = NotificationManager.IMPORTANCE_DEFAULT
            val channel = NotificationChannel(channelId, name, importance).apply {
                description = descriptionText
            }
            val notificationManager: NotificationManager =
                context.getSystemService(Context.NOTIFICATION_SERVICE) as NotificationManager
            notificationManager.createNotificationChannel(channel)
        }
    }

    fun showNotification(title: String, message: String): String {
        val quote = quotes.random()
        val fullMessage = "$message\n\n\"$quote\""

        val builder = NotificationCompat.Builder(context, channelId)
            .setSmallIcon(android.R.drawable.ic_dialog_info) // Placeholder icon
            .setContentTitle(title)
            .setContentText(message)
            .setStyle(NotificationCompat.BigTextStyle().bigText(fullMessage))
            .setPriority(NotificationCompat.PRIORITY_DEFAULT)
            .setAutoCancel(true)

        with(NotificationManagerCompat.from(context)) {
            // notificationId is a unique int for each notification that you must define.
            notify(System.currentTimeMillis().toInt(), builder.build())
        }
        
        return quote
    }
}
