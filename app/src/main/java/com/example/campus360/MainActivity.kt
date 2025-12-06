package com.example.campus360

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.compose.runtime.*
import com.example.campus360.data.PreferenceManager
import com.example.campus360.model.FavouriteItem
import com.example.campus360.model.LocationItem
import com.example.campus360.screens.*
import com.example.campus360.ui.theme.Campus360Theme
import kotlinx.coroutines.delay

class MainActivity : ComponentActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        setContent {
            Campus360Theme {
                val favouriteList = remember { mutableStateListOf<FavouriteItem>() }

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
                            "favourites" -> FavouriteScreen(
                                favorites = favouriteList,
                                onBack = { selectedTab = "home" },
                                onOpenDetails = { fav ->
                                    // Convert FavouriteItem to LocationItem
                                    selectedLocation = LocationItem(
                                        title = fav.title,
                                        block = fav.block,
                                        floor = fav.floor,
                                        distance = fav.distance
                                    )
                                    selectedTab = "details"
                                },
                                onDelete = { fav -> favouriteList.remove(fav) },
                                onTabChange = { selectedTab = it }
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
                            "details" -> {

                                val isFav = favouriteList.any { it.title == selectedLocation?.title }

                                LocationDetailsScreen(
                                    title = selectedLocation?.title ?: "",
                                    block = selectedLocation?.block ?: "",
                                    floor = selectedLocation?.floor ?: "",
                                    distance = selectedLocation?.distance ?: "",
                                    isFavorite = isFav,

                                    onBack = { selectedTab = "search" },

                                    onNavigate = { /* TODO */ },

                                    onAddFavorite = {
                                        if (selectedLocation != null) {
                                            favouriteList.add(
                                                FavouriteItem(
                                                    title = selectedLocation!!.title,
                                                    block = selectedLocation!!.block,
                                                    floor = selectedLocation!!.floor,
                                                    category = "Lecture Hall",
                                                    distance = selectedLocation!!.distance
                                                )
                                            )
                                        }
                                    },

                                    onRemoveFavorite = {
                                        favouriteList.removeAll { it.title == selectedLocation?.title }
                                    }
                                )
                            }
                        }
                    }
                }
            }
        }
    }
}
