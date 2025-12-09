package com.example.campus360.screens

import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import com.example.campus360.components.LocationItemModel

@Composable
fun NavigationScreen(
    selectedLocation: LocationItemModel?
) {
    if (selectedLocation == null) {
        Text("No location selected")
        return
    }

    Scaffold { innerPadding ->
        Column(
            modifier = Modifier.padding(innerPadding).padding(16.dp)
        ) {
            Text(
                "Navigation to ${selectedLocation.name}",
                style = MaterialTheme.typography.headlineMedium
            )
            Text("Building: ${selectedLocation.building}")
            Text("Floor: ${selectedLocation.floor}")
            Text("Category: ${selectedLocation.category}")
        }
    }
}
