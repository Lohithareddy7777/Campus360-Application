package com.example.campus360.components

import androidx.compose.foundation.layout.size
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.unit.dp
import com.example.campus360.R

@Composable
fun BottomNavBar(
    selectedTab: String,
    onTabSelected: (String) -> Unit
) {
    NavigationBar(
        containerColor = Color.White,
        tonalElevation = 4.dp
    ) {
        NavigationBarItem(
            selected = selectedTab == "home",
            onClick = { onTabSelected("home") },
            label = { Text("Home") },
            icon = {
                Icon(
                    painter = androidx.compose.ui.res.painterResource(R.drawable.ic_home),
                    contentDescription = "Home",
                    modifier = Modifier.size(30.dp)
                )
            }
        )

        NavigationBarItem(
            selected = selectedTab == "map",
            onClick = { onTabSelected("map") },
            label = { Text("Map") },
            icon = {
                Icon(
                    painter = androidx.compose.ui.res.painterResource(R.drawable.ic_map),
                    contentDescription = "Map",
                    modifier = Modifier.size(30.dp)
                )
            }
        )

        NavigationBarItem(
            selected = selectedTab == "favourites",
            onClick = { onTabSelected("favourites") },
            label = { Text("Favourites") },
            icon = {
                Icon(
                    painter = androidx.compose.ui.res.painterResource(R.drawable.ic_star),
                    contentDescription = "Favourites",
                    modifier = Modifier.size(30.dp)
                )
            }
        )
    }
}
