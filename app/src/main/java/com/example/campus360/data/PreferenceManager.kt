package com.example.campus360.data

import android.content.Context
import androidx.core.content.edit

object PreferenceManager {

    private const val PREF_NAME = "campus360_prefs"
    private const val KEY_MODE = "selected_mode"
    private const val KEY_FAVOURITES = "favourite_locations"

    fun saveMode(context: Context, mode: String) {
        context.getSharedPreferences(PREF_NAME, Context.MODE_PRIVATE)
            .edit {
                putString(KEY_MODE, mode)
            }
    }

    fun getMode(context: Context): String? {
        return context.getSharedPreferences(PREF_NAME, Context.MODE_PRIVATE)
            .getString(KEY_MODE, null)
    }

    fun saveFavouriteIds(context: Context, ids: List<String>) {
        context.getSharedPreferences(PREF_NAME, Context.MODE_PRIVATE)
            .edit {
                putStringSet(KEY_FAVOURITES, ids.toSet())
            }
    }

    fun getFavouriteIds(context: Context): List<String> {
        val set = context
            .getSharedPreferences(PREF_NAME, Context.MODE_PRIVATE)
            .getStringSet(KEY_FAVOURITES, emptySet())

        return set?.toList() ?: emptyList()
    }
}