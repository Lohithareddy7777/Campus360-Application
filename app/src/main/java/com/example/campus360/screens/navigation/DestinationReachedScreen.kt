package com.example.campus360.screens.navigation

import androidx.compose.foundation.layout.*
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import com.example.campus360.model.LocationItem

@Composable
fun DestinationReachedScreen(
    destination: LocationItem,
    onBackToDetails: () -> Unit,
    onBackHome: () -> Unit
) {
    Scaffold { padding ->
        Box(
            modifier = Modifier
                .fillMaxSize()
                .padding(padding),
            contentAlignment = Alignment.Center
        ) {
            Column(horizontalAlignment = Alignment.CenterHorizontally) {
                Text("Destination Reached!", style = MaterialTheme.typography.headlineMedium)
                Spacer(Modifier.height(8.dp))
                Text(destination.title)
                Spacer(Modifier.height(24.dp))
                Button(onClick = onBackToDetails) {
                    Text("Back to Details")
                }
                Spacer(Modifier.height(8.dp))
                OutlinedButton(onClick = onBackHome) {
                    Text("Back to Home")
                }
            }
        }
    }
}