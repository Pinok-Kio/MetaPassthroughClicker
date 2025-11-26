package com.anotherworldservice.androidcompanion.notificationclicker

import android.content.Context
import androidx.core.content.edit

/*
 * Created by Exyte on 22.11.2025.
 */
class NotificationPrefs {

    fun isEnabled(context: Context) = context
        .getSharedPreferences(PREFS_NAME, Context.MODE_PRIVATE)
        .getBoolean(PREFS_KEY, PREF_DEFAULT_VALUE)

    fun setEnabled(context: Context, enabled: Boolean) {
        context.getSharedPreferences(PREFS_NAME, Context.MODE_PRIVATE).edit {
            putBoolean(PREFS_KEY, enabled)
        }
    }
}

private const val PREFS_NAME = "notifications_prefs"
private const val PREFS_KEY = "clicker_enabled"
private const val PREF_DEFAULT_VALUE = true