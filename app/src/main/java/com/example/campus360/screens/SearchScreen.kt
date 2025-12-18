package com.example.campus360.screens

import androidx.activity.compose.BackHandler
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import com.example.campus360.components.BottomNavBar
import com.example.campus360.components.SearchBar
import com.example.campus360.components.TopBar
import androidx.compose.material3.HorizontalDivider
import com.example.campus360.model.LocationItem

@Composable
fun SearchScreen(
    mode: String,
    query: String,
    onQueryChange: (String) -> Unit,
    onModeChange: (String) -> Unit,
    onTabChange: (String) -> Unit,
    onLocationSelected: (LocationItem) -> Unit
) {
    // Example dummy results
    val allItems = listOf(
        LocationItem("Library", "Building A", "1st Floor", "30m"),
        LocationItem("Cafeteria", "Building B", "Ground Floor", "50m"),
        LocationItem("Sports Ground", "Outdoor", "N/A", "120m"),
        LocationItem("Admin Office", "Building C", "2nd Floor", "40m"),
        LocationItem("Staff Room", "Building D", "3rd Floor", "60m"),
        LocationItem("Lecture Hall A", "Building E", "1st Floor", "25m"),
        LocationItem("Washrooms", "Building A", "Ground Floor", "20m")
    )
    BackHandler {
        onTabChange("home")
    }
    val filtered = allItems.filter {
        it.title.contains(query, ignoreCase = true)
                || it.block.contains(query, ignoreCase = true)
                || it.floor.contains(query, ignoreCase = true)
    }

    Scaffold(
        topBar = { TopBar(mode = mode, onModeChange = onModeChange) },
        bottomBar = {
            BottomNavBar(
                selectedTab = "search",  // no tab highlighted but bar visible
                onTabSelected = onTabChange
            )
        }
    ) { padding ->

        Column(
            modifier = Modifier
                .fillMaxSize()
                .padding(padding)
                .padding(16.dp)
        ) {

            SearchBar(
                query = query,
                onQueryChange = onQueryChange,
                onSearch = { /* just filter */ }
            )

            Spacer(modifier = Modifier.height(20.dp))

            LazyColumn {
                items(filtered) { item ->
                    Text(
                        text = "${item.title} • ${item.block} • ${item.floor}",
                        modifier = Modifier
                            .fillMaxWidth()
                            .padding(12.dp)
                            .clickable { onLocationSelected(item) },
                        style = MaterialTheme.typography.bodyLarge
                    )
                    HorizontalDivider()
                }

            }
        }
    }
}
