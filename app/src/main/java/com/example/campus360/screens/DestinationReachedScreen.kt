package com.example.campus360.screens

import androidx.compose.foundation.layout.*
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.unit.dp
import com.example.campus360.model.LocationItemModel

@Composable
fun DestinationReachedScreen(
    destination: LocationItemModel,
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
                Text(destination.name)
                Spacer(Modifier.height(24.dp))
                Button(onClick = onBackToDetails, colors = ButtonDefaults.buttonColors(containerColor = Color(0xFF2979FF))
                ) {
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