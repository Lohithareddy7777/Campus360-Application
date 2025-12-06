package com.example.campus360

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.compose.runtime.*
import com.example.campus360.data.PreferenceManager
import com.example.campus360.model.LocationItem
import com.example.campus360.screens.*
import com.example.campus360.ui.theme.Campus360Theme
import kotlinx.coroutines.delay

class MainActivity : ComponentActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        setContent {
            Campus360Theme {

                var showSplash by remember { mutableStateOf(true) }
                var selectedMode by remember { mutableStateOf<String?>(PreferenceManager.getMode(this)) }
                var selectedTab by remember { mutableStateOf("home") }
                var currentBlock by remember { mutableStateOf<String?>(null) }

                // shared search query across home + search
                var searchQuery by remember { mutableStateOf("") }

                var selectedLocation by remember { mutableStateOf<LocationItem?>(null) }

                // Splash delay
                LaunchedEffect(Unit) {
                    delay(3000)
                    showSplash = false
                }

                when {
                    showSplash -> SplashScreen()

                    selectedMode == null -> ModeSelectionScreen { mode ->
                        selectedMode = mode
                        PreferenceManager.saveMode(this, mode)
                    }

                    else -> {
                        when (selectedTab) {

                            // ------------- HOME TAB -------------
                            "home" -> when (selectedMode) {
                                "Student" -> StudentHomeScreen(
                                    onModeChange = { selectedMode = it },
                                    onTabChange = { selectedTab = it },
                                    searchQuery = searchQuery,
                                    onSearchQueryChange = { searchQuery = it },
                                    onOpenSearch = { selectedTab = "search" }
                                )

                                "Staff" -> StaffHomeScreen(
                                    onModeChange = { selectedMode = it },
                                    onTabChange = { selectedTab = it },
                                    searchQuery = searchQuery,
                                    onSearchQueryChange = { searchQuery = it },
                                    onOpenSearch = { selectedTab = "search" }
                                )

                                "Guest" -> GuestHomeScreen(
                                    onModeChange = { selectedMode = it },
                                    onTabChange = { selectedTab = it },
                                    searchQuery = searchQuery,
                                    onSearchQueryChange = { searchQuery = it },
                                    onOpenSearch = { selectedTab = "search" }
                                )

                                else -> {}
                            }

                            // ------------- FAVOURITES TAB -------------
                            "favourites" -> FavouriteBlankScreen(
                                onBack = { selectedTab = "home" }
                            )

                            // ------------- MAP TAB -------------
                            "map" -> CampusMapScreen(
                                mode = selectedMode!!,
                                onModeChange = { selectedMode = it },
                                onTabChange = { selectedTab = it },
                                onBlockClicked = { clicked -> currentBlock = clicked }
                            )

                            // ------------- SEARCH "SCREEN" -------------
                            "search" -> SearchScreen(
                                mode = selectedMode!!,
                                query = searchQuery,
                                onQueryChange = { searchQuery = it },
                                onModeChange = { selectedMode = it },
                                onTabChange = { selectedTab = it },
                                onLocationSelected = { locationItem ->
                                    selectedLocation = locationItem
                                    selectedTab = "details"
                                }
                            )

                            // ------------- DETAILS "SCREEN" -------------
                            "details" -> LocationDetailsScreen(
                                title = selectedLocation?.title ?: "",
                                block = selectedLocation?.block ?: "",
                                floor = selectedLocation?.floor ?: "",
                                distance = selectedLocation?.distance ?: "",
                                onBack = { selectedTab = "search" },
                                onNavigate = { /* TODO: start navigation */ },
                                onFavorite = { /* TODO: save to favourites */ }
                            )
                        }
                    }
                }
            }
        }
    }
}
