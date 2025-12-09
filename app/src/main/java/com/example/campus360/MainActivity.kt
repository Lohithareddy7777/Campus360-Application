package com.example.campus360

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.compose.runtime.*
import androidx.compose.runtime.saveable.rememberSaveable
import com.example.campus360.data.PreferenceManager
import com.example.campus360.navigation.AppNavigation
import com.example.campus360.ui.theme.Campus360Theme
import kotlinx.coroutines.delay

class MainActivity : ComponentActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        setContent {
            Campus360Theme {

                var showSplash by rememberSaveable { mutableStateOf(true) }

                // Mode is persisted using PreferenceManager
                var selectedMode by rememberSaveable {
                    mutableStateOf(PreferenceManager.getMode(this))
                }

                // favourites are stored as list of location IDs
                var favouriteIds by rememberSaveable { mutableStateOf(listOf<String>()) }

                LaunchedEffect(Unit) {
                    delay(3000)
                    showSplash = false
                }

                when {
                    showSplash -> {
                        com.example.campus360.screens.SplashScreen()
                    }

                    // first ever launch – no mode stored yet
                    selectedMode == null -> {
                        com.example.campus360.screens.ModeSelectionScreen { mode ->
                            selectedMode = mode
                            PreferenceManager.saveMode(this, mode)
                        }
                    }

                    else -> {
                        AppNavigation(
                            mode = selectedMode!!,
                            onModeChange = { newMode ->
                                selectedMode = newMode
                                PreferenceManager.saveMode(this, newMode)
                            },
                            favouriteIds = favouriteIds,
                            onToggleFavourite = { id ->
                                favouriteIds =
                                    if (favouriteIds.contains(id))
                                        favouriteIds - id
                                    else
                                        favouriteIds + id
                            }
                        )
                    }
                }
            }
        }
    }
}
