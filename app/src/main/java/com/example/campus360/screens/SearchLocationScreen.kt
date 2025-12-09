package com.example.campus360.screens

import androidx.compose.foundation.layout.*
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import com.example.campus360.components.LocationItem
import com.example.campus360.components.LocationItemModel

@Composable
fun SearchLocationScreen(
    onNavigateToNavigation: (LocationItemModel) -> Unit
) {
    var search by remember { mutableStateOf("") }

    // Dummy data (replace with real API/local DB)
    val locations = listOf(
        LocationItemModel("1", "J203", "Building J", "2nd Floor", "Lecture Hall", "~45m away"),
        LocationItemModel("2", "J105", "Building J", "1st Floor", "Lecture Hall", "~32m away"),
        LocationItemModel("3", "G315", "Building G", "3rd Floor", "Lecture Hall", "~78m away"),
        LocationItemModel("4", "Dr. Anderson's Office", "Building J", "3rd Floor", "Office", "~52m away")
    )

    Column(modifier = Modifier.fillMaxSize().padding(16.dp)) {

        // In SearchLocationScreen.kt
        OutlinedTextField(
            value = search,
            onValueChange = { search = it },
            modifier = Modifier.fillMaxWidth(),
            placeholder = { Text("Search room, office, lab...") },
            // You could force the text color here if needed:
            // colors = TextFieldDefaults.outlinedTextFieldColors(
            //     textColor = Color.Red
            // )
        )

        Spacer(Modifier.height(16.dp))

        val filtered = locations.filter {
            it.name.contains(search, ignoreCase = true) ||
                    it.category.contains(search, ignoreCase = true)
        }

        filtered.forEach { item ->
            LocationItem(item = item, onNavigateClick = {
                onNavigateToNavigation(it)
            })
        }
    }
}
