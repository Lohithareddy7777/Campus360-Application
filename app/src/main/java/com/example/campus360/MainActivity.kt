package com.example.campus360

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.compose.runtime.*
import com.example.campus360.screens.*
import com.example.campus360.ui.theme.Campus360Theme
import kotlinx.coroutines.delay

class MainActivity : ComponentActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        setContent {

            Campus360Theme {

                var showSplash by remember { mutableStateOf(true) }
                var selectedMode by remember { mutableStateOf<String?>(null) }
                var selectedTab by remember { mutableStateOf("home") }
                var currentBlock by remember { mutableStateOf<String?>(null) }

                // Splash delay
                LaunchedEffect(Unit) {
                    delay(3000)
                    showSplash = false
                }

                when {
                    showSplash -> SplashScreen()

                    selectedMode == null -> ModeSelectionScreen { selectedMode = it }

                    selectedMode != null -> {
                        when (selectedTab) {

                            // HOME TAB
                            "home" -> when (selectedMode) {
                                "Student" -> StudentHomeScreen(
                                    onModeChange = { selectedMode = it },
                                    onTabChange = { selectedTab = it }
                                )
                                "Staff" -> StaffHomeScreen(
                                    onModeChange = { selectedMode = it },
                                    onTabChange = { selectedTab = it }
                                )
                                "Guest" -> GuestHomeScreen(
                                    onModeChange = { selectedMode = it },
                                    onTabChange = { selectedTab = it }
                                )
                            }

                            // FAVOURITES TAB
                            "favourites" -> FavouriteBlankScreen()

                            // MAP TAB
                            "map" -> CampusMapScreen(
                                mode = selectedMode!!,
                                onModeChange = { selectedMode = it },
                                onTabChange = { selectedTab = it },
                                onBlockClicked = { clicked -> currentBlock = clicked }
                            )
                        }
                    }
                }
            }
        }
    }
}