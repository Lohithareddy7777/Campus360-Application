package com.example.campus360.navigation

import androidx.compose.runtime.Composable
import androidx.navigation.NavHostController
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import com.example.campus360.components.LocationItemModel
import com.example.campus360.screens.NavigationScreen
import com.example.campus360.screens.SearchLocationScreen

sealed class Routes(val route: String) {
    object Search : Routes("search")
    object Navigation : Routes("navigation")
}

@Composable
fun AppNavGraph(navController: NavHostController) {

    NavHost(
        navController = navController,
        startDestination = Routes.Search.route
    ) {

        // ----------------------
        // SEARCH SCREEN ROUTE
        // ----------------------
        composable(Routes.Search.route) {
            SearchLocationScreen(
                onNavigateToNavigation = { location: LocationItemModel ->
                    navController.currentBackStackEntry
                        ?.savedStateHandle
                        ?.set("location", location)

                    navController.navigate(Routes.Navigation.route)
                }
            )
        }

        // ----------------------
        // NAVIGATION SCREEN ROUTE
        // ----------------------
        composable(Routes.Navigation.route) {

            val location =
                navController.previousBackStackEntry
                    ?.savedStateHandle
                    ?.get<LocationItemModel>("location")

            NavigationScreen(selectedLocation = location)
        }
    }
}
