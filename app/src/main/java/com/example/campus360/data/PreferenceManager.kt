package com.example.campus360.data

import android.content.Context

object PreferenceManager {
    private const val PREF_NAME = "campus360_prefs"
    private const val KEY_MODE = "selected_mode"

    fun saveMode(context: Context, mode: String) {
        context.getSharedPreferences(PREF_NAME, Context.MODE_PRIVATE)
            .edit()
            .putString(KEY_MODE, mode)
            .apply()
    }

    fun getMode(context: Context): String? {
        return context.getSharedPreferences(PREF_NAME, Context.MODE_PRIVATE)
            .getString(KEY_MODE, null)
    }
}
