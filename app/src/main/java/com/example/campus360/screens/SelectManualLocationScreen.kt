package com.example.campus360.screens

import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.unit.dp
import com.example.campus360.R
import com.example.campus360.data.LocationDatabase
import com.example.campus360.model.LocationItemModel

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun SelectManualLocationScreen(
    destination: LocationItemModel,
    onBack: () -> Unit,
    onStartFrom: (String) -> Unit
) {
    val startingPoints = LocationDatabase.startingPoints

    Scaffold(
        topBar = {
            TopAppBar(
                title = { Text("Select your current location\nTo: ${destination.name}") },
                navigationIcon = {
                    IconButton(onClick = onBack) {
                        Icon(
                            painter = painterResource(id = R.drawable.ic_back),
                            contentDescription = "Back",
                            modifier = Modifier
                                .size(30.dp)
                        )
                    }
                }
            )
        }
    ) { padding ->
        Column(
            Modifier
                .fillMaxSize()
                .padding(padding)
                .padding(16.dp)
        ) {

            Text("Select your current location", style = MaterialTheme.typography.titleMedium)
            Spacer(Modifier.height(8.dp))

            LazyColumn {
                items(startingPoints) { sp ->
                    Card(
                        colors = CardDefaults.cardColors(containerColor = Color.White),
                        elevation = CardDefaults.cardElevation(defaultElevation = 4.dp),
                        modifier = Modifier
                            .fillMaxWidth()
                            .padding(vertical = 6.dp)
                            .clickable { onStartFrom(sp.id)
                            }
                    ) {
                        Column(Modifier.padding(16.dp)) {
                            Text(sp.name, style = MaterialTheme.typography.titleMedium)
                            Text(sp.block, style = MaterialTheme.typography.bodySmall)
                        }
                    }
                }
            }
        }
    }
}