package com.nihongobuddy.app.data

import android.content.Context
import android.content.SharedPreferences

class SettingsStore(context: Context) {
    private val prefs: SharedPreferences =
        context.getSharedPreferences("nihongo_buddy_prefs", Context.MODE_PRIVATE)

    var remindersEnabled: Boolean
        get() = prefs.getBoolean(KEY_REMINDERS_ENABLED, true)
        set(value) = prefs.edit().putBoolean(KEY_REMINDERS_ENABLED, value).apply()

    var startHour: Int
        get() = prefs.getInt(KEY_START_HOUR, 9)
        set(value) = prefs.edit().putInt(KEY_START_HOUR, value.coerceIn(0, 23)).apply()

    var endHour: Int
        get() = prefs.getInt(KEY_END_HOUR, 21)
        set(value) = prefs.edit().putInt(KEY_END_HOUR, value.coerceIn(0, 23)).apply()

    var intervalMinutes: Int
        get() = prefs.getInt(KEY_INTERVAL_MINUTES, 120)
        set(value) = prefs.edit().putInt(KEY_INTERVAL_MINUTES, value.coerceAtLeast(15)).apply()

    var geminiApiKey: String
        get() = prefs.getString(KEY_GEMINI_API_KEY, "") ?: ""
        set(value) = prefs.edit().putString(KEY_GEMINI_API_KEY, value.trim()).apply()

    var preferredMode: String
        get() = prefs.getString(KEY_PREFERRED_MODE, "random") ?: "random"
        set(value) = prefs.edit().putString(KEY_PREFERRED_MODE, value).apply()

    var themeMode: String
        get() = prefs.getString(KEY_THEME_MODE, "system") ?: "system"
        set(value) = prefs.edit().putString(KEY_THEME_MODE, value).apply()

    var seedVersion: Int
        get() = prefs.getInt(KEY_SEED_VERSION, 0)
        set(value) = prefs.edit().putInt(KEY_SEED_VERSION, value).apply()

    companion object {
        private const val KEY_REMINDERS_ENABLED = "reminders_enabled"
        private const val KEY_START_HOUR = "start_hour"
        private const val KEY_END_HOUR = "end_hour"
        private const val KEY_INTERVAL_MINUTES = "interval_minutes"
        private const val KEY_GEMINI_API_KEY = "gemini_api_key"
        private const val KEY_PREFERRED_MODE = "preferred_mode"
        private const val KEY_THEME_MODE = "theme_mode"
        private const val KEY_SEED_VERSION = "seed_version"
    }
}
