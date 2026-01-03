package com.example.campus360.navigation

import androidx.compose.foundation.layout.padding
import androidx.compose.runtime.*
import androidx.compose.runtime.saveable.rememberSaveable
import androidx.compose.ui.Modifier
import androidx.navigation.NavType
import androidx.navigation.compose.*
import androidx.navigation.navArgument
import com.example.campus360.components.BottomNavBar
import com.example.campus360.data.CurrentLocationManager
import com.example.campus360.data.LocationDatabase
import com.example.campus360.model.FavouriteItem
import com.example.campus360.screens.*

@Composable
fun AppNavigation(
    mode: String,
    onModeChange: (String) -> Unit,
    favouriteIds: List<String>,
    onToggleFavourite: (String) -> Unit,
    scannedStartId: String?,                  
    onConsumedScannedStartId: () -> Unit,    
    onLaunchQrScanner: () -> Unit
) {
    val navController = rememberNavController()

    var searchQuery by rememberSaveable { mutableStateOf("") }
    var selectedTab by rememberSaveable { mutableStateOf("home") }
    var multiStops by rememberSaveable { mutableStateOf<List<String>>(emptyList()) }


    val favourites = remember(favouriteIds) {
        favouriteIds.mapNotNull { id ->
            LocationDatabase.locations.find { it.id == id }?.let {
                FavouriteItem(
                    id = it.id,
                    name = it.name,
                    block = it.block,
                    category = it.category,
                    floor = it.floor
                )
            }
        }
    }

    val navBackStackEntry by navController.currentBackStackEntryAsState()
    val currentRoute = navBackStackEntry?.destination?.route ?: "home"

    androidx.compose.material3.Scaffold(
        bottomBar = {
            val hide = currentRoute.startsWith("find_location") ||
                    currentRoute.startsWith("navigation_steps") ||
                    currentRoute.startsWith("destination_reached")

            if (!hide) {
                BottomNavBar(
                    selectedTab = selectedTab,
                    onTabSelected = { tab ->
                        selectedTab = tab
                        navController.navigate(tab) {
                            popUpTo("home") { inclusive = false }
                        }
                    }
                )
            }
        }
    ) { innerPadding ->

        NavHost(
            navController = navController,
            startDestination = "home",
            modifier = Modifier.padding(innerPadding)
        ) {

            // ---------------- HOME ----------------
            composable("home") {
                when (mode) {
                    "Student" -> StudentHomeScreen(
                        onModeChange = onModeChange,
                        searchQuery = searchQuery,
                        onSearchQueryChange = { searchQuery = it },
                        onOpenSearch = { navController.navigate("search") },
                        onOpenCategory = { category -> navController.navigate("category/$category") },
                        onOpenEvent = { navController.navigate("events") }
                    )

                    "Staff" -> StaffHomeScreen(
                        onModeChange = onModeChange,
                        searchQuery = searchQuery,
                        onSearchQueryChange = { searchQuery = it },
                        onOpenSearch = { navController.navigate("search") },
                        onOpenCategory = { category -> navController.navigate("category/$category") }
                    )

                    "Guest" -> GuestHomeScreen(
                        onModeChange = onModeChange,
                        searchQuery = searchQuery,
                        onSearchQueryChange = { searchQuery = it },
                        onOpenSearch = { navController.navigate("search") },
                        onOpenCategory = { category -> navController.navigate("category/$category") },
                        onOpenAboutCampus = { navController.navigate("about_campus") },
                        onOpenWifi = { navController.navigate("wifi") },
                    )
                }
            }

            // ---------------- MAP ----------------
            composable("map") {
                CampusMapScreen(
                    mode = mode,
                    onModeChange = onModeChange,
                    onBlockClicked = { blockId -> navController.navigate("block_floor/$blockId/0") },
                    onPoiClicked = { locationId -> navController.navigate("details/$locationId") }
                )
            }

            composable(
                "block_floor/{blockId}/{floor}",
                arguments = listOf(
                    navArgument("blockId") { type = NavType.StringType },
                    navArgument("floor") { type = NavType.IntType }
                )
            ) { entry ->
                val block = entry.arguments?.getString("blockId")
                val floor = entry.arguments?.getInt("floor")

                if (block.isNullOrBlank() || floor == null) {
                    ErrorScreen(
                        message = "Could not open this floor. Missing block or floor information.",
                        onBack = { navController.popBackStack() }
                    )
                } else {
                    BlockFloorScreen(
                        blockName = block,
                        selectedFloor = floor,
                        onFloorChange = { newFloor ->
                            navController.navigate("block_floor/$block/$newFloor") {
                                popUpTo("block_floor/$block/$floor") { inclusive = true }
                            }
                        },
                        onBack = { navController.popBackStack() }
                    )
                }
            }


            // ---------------- FAVOURITES ----------------
            composable("favourites") {
                FavouriteScreen(
                    favourites = favourites,
                    onBack = { navController.popBackStack() },
                    onOpenDetails = { fav -> navController.navigate("details/${fav.id}") },
                    onDelete = { fav -> onToggleFavourite(fav.id) }
                )
            }

            // ---------------- SEARCH ----------------
            composable("search") {
                SearchScreen(
                    mode = mode,
                    query = searchQuery,
                    onQueryChange = { searchQuery = it },
                    onModeChange = onModeChange,
                    onLocationSelected = { loc -> navController.navigate("details/${loc.id}") }
                )
            }

            // ---------------- DETAILS ----------------
            composable(
                "details/{locId}",
                arguments = listOf(navArgument("locId") { type = NavType.StringType })
            ) { entry ->
                val id = entry.arguments?.getString("locId")
                val loc = id?.let { LocationDatabase.getById(it) }
                val isFav = if (id != null) favouriteIds.contains(id) else false

                if (id == null || loc == null) {
                    ErrorScreen(
                        message = "We couldn't open that location. Please try again.",
                        onBack = { navController.popBackStack() }
                    )
                } else {
                    LocationDetailsScreen(
                        location = loc,
                        isFavourite = isFav,
                        onBack = { navController.popBackStack() },
                        onToggleFavourite = { onToggleFavourite(id) },
                        onStartNavigation = {
                            multiStops = emptyList()
                            navController.navigate("find_location/$id")
                        }
                    )
                }
            }


            // ---------------- ABOUT CAMPUS ----------------
            composable("about_campus") { AboutCampusScreen(onBack = { navController.popBackStack() }) }

            // ---------------- WIFI ----------------
            composable("wifi") { WifiScreen(onBack = { navController.popBackStack() }) }

            composable("events") { EventsScreen(onBack = { navController.popBackStack() }) }


            // ---------------- FIND LOCATION ----------------
            composable(
                "find_location/{destId}",
                arguments = listOf(navArgument("destId") { type = NavType.StringType })
            ) { entry ->
                val destId = entry.arguments?.getString("destId")
                val dest = destId?.let { LocationDatabase.getById(it) }

                if (destId.isNullOrBlank() || dest == null) {
                    ErrorScreen(
                        message = "We couldn't find that destination. Please search again.",
                        onBack = { navController.popBackStack() }
                    )
                } else {
                    // Stops currently selected for this route
                    val currentStops = multiStops
                    val stopLocations = currentStops.mapNotNull { stopId ->
                        LocationDatabase.getById(stopId)
                    }

                    // Listen for new scanned start IDs while on this screen
                    val startFromQr = scannedStartId

                    LaunchedEffect(startFromQr) {
                        if (startFromQr != null) {
                            // Clear so we don't re-trigger
                            onConsumedScannedStartId()

                            val stopsParam =
                                if (multiStops.isNotEmpty()) multiStops.joinToString(",")
                                else ""
                            navController.navigate(
                                "navigation_steps/$destId/$startFromQr/$stopsParam"
                            )
                        }
                    }

                    FindLocationScreen(
                        destination = dest,
                        stops = stopLocations,
                        onBack = { navController.popBackStack() },
                        onScanQr = { onLaunchQrScanner() },
                        onSelectManual = {
                            navController.navigate("select_manual/$destId")
                        },
                        onAddStop = {
                            navController.navigate("search_add_stop/$destId")
                        }
                    )
                }
            }

            // ---------------- ADD STOP (SEARCH) ----------------
            composable(
                "search_add_stop/{destId}",
                arguments = listOf(navArgument("destId") { type = NavType.StringType })
            ) { entry ->
                val destId = entry.arguments?.getString("destId")

                if (destId.isNullOrBlank()) {
                    ErrorScreen(
                        message = "We couldn't add a stop because the destination information was missing.",
                        onBack = { navController.popBackStack() }
                    )
                } else {
                    SearchScreen(
                        mode = mode,
                        query = searchQuery,
                        onQueryChange = { searchQuery = it },
                        onModeChange = onModeChange,
                        isAddStopMode = true,
                        onAddStop = { loc ->
                            if (loc.id != destId && !multiStops.contains(loc.id)) {
                                multiStops = multiStops + loc.id
                            }
                            navController.popBackStack()
                        },
                        onLocationSelected = { }
                    )
                }
            }



            // ---------------- SELECT MANUAL ----------------
            composable(
                "select_manual/{destId}",
                arguments = listOf(navArgument("destId") { type = NavType.StringType })
            ) { entry ->
                val id = entry.arguments?.getString("destId")
                val dest = id?.let { LocationDatabase.getById(it) }

                if (id == null || dest == null) {
                    ErrorScreen(
                        message = "We couldn't find that destination. Please try again.",
                        onBack = { navController.popBackStack() }
                    )
                } else {
                    SelectManualLocationScreen(
                        destination = dest,
                        onBack = { navController.popBackStack() },
                        onStartFrom = { start ->
                            val stopsParam =
                                if (multiStops.isNotEmpty()) multiStops.joinToString(",")
                                else ""
                            navController.navigate("navigation_steps/$id/$start/$stopsParam")
                        }
                    )
                }
            }


            // ---------------- NAVIGATION STEPS ----------------
            composable(
                "navigation_steps/{destId}/{startId}/{stops}",
                arguments = listOf(
                    navArgument("destId") { type = NavType.StringType },
                    navArgument("startId") { type = NavType.StringType },
                    navArgument("stops") { type = NavType.StringType }
                )
            ) { entry ->
                val start = entry.arguments?.getString("startId")
                val destId = entry.arguments?.getString("destId")
                val stopsParam = entry.arguments?.getString("stops") ?: ""
                val extraStops = stopsParam
                    .split(",")
                    .mapNotNull { it.takeIf { it.isNotBlank() } }

                val destination = destId?.let { LocationDatabase.getById(it) }

                if (start.isNullOrBlank() || destId.isNullOrBlank() || destination == null) {
                    ErrorScreen(
                        message = "We couldn't start navigation because some route information was missing.",
                        onBack = { navController.popBackStack() }
                    )
                } else {
                    NavigationStepsScreen(
                        destination = destination,
                        destinationId = destId,
                        startId = start,
                        extraStopIds = extraStops,
                        onBack = { navController.popBackStack() },
                        onDestinationReached = {
                            navController.navigate("destination_reached/$destId") {
                                popUpTo("home") { inclusive = false }
                            }
                        }
                    )
                }
            }



            // ---------------- DESTINATION REACHED ----------------
            composable(
                "destination_reached/{destId}",
                arguments = listOf(navArgument("destId") { type = NavType.StringType })
            ) { entry ->
                val id = entry.arguments?.getString("destId")
                val dest = id?.let { LocationDatabase.getById(it) }

                if (id == null || dest == null) {
                    ErrorScreen(
                        message = "We couldn't show the destination details because they were missing.",
                        onBack = {
                            navController.navigate("home") {
                                popUpTo("home") { inclusive = true }
                            }
                        }
                    )
                } else {
                    DestinationReachedScreen(
                        destination = dest,
                        onBackHome = {
                            navController.navigate("home") {
                                popUpTo("home") { inclusive = true }
                            }
                        }
                    )
                }
            }


            // ---------------- CATEGORY LIST ----------------
            composable(
                "category/{category}",
                arguments = listOf(navArgument("category") { type = NavType.StringType })
            ) { entry ->
                val category = entry.arguments?.getString("category")

                if (category.isNullOrBlank()) {
                    ErrorScreen(
                        message = "We couldn't open this category.",
                        onBack = { navController.popBackStack() }
                    )
                } else {
                    CategoryListScreen(
                        category = category,
                        onBack = { navController.popBackStack() },
                        onOpenDetails = { loc -> navController.navigate("details/${loc.id}") }
                    )
                }
            }
        }
    }
}