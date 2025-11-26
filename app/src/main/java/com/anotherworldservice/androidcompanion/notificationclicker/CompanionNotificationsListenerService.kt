package com.anotherworldservice.androidcompanion.notificationclicker

import android.service.notification.NotificationListenerService
import android.service.notification.StatusBarNotification

/*
 * Created by Exyte on 22.11.2025.
 */
//cmd notification allow_listener com.anotherworldservice.androidcompanion.notificationclicker/com.anotherworldservice.androidcompanion.notificationclicker.CompanionNotificationsListenerService
class CompanionNotificationsListenerService : NotificationListenerService() {
    private val prefs = NotificationPrefs()

    override fun onNotificationPosted(sbn: StatusBarNotification) {
        if (sbn.tag == EXIT_PASSTHROUGH_TAG && prefs.isEnabled(this)) {
            try {
                val notification = sbn.notification
                val resume = notification.actions?.firstOrNull()?.actionIntent
                resume?.send()
            } catch (e: Exception) {
                e.printStackTrace()
            }
        }
    }

    override fun onNotificationRemoved(sbn: StatusBarNotification) {
    }
}

private const val EXIT_PASSTHROUGH_TAG = "vrshell_full_passthrough_exit_guiding_toast"