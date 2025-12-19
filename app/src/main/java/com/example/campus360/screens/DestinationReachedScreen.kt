package com.example.campus360.screens

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.res.colorResource
import androidx.compose.ui.unit.dp
import com.example.campus360.model.LocationItemModel

@Composable
fun DestinationReachedScreen(
    destination: LocationItemModel,
    onBackHome: () -> Unit
) {
    Scaffold { padding ->
        Box(
            modifier = Modifier
                .fillMaxSize()
                .padding(padding)
                .background(
                    Brush.verticalGradient(
                        listOf(Color(0xFF2979FF), Color(0xFF1A56DB))
                    )
                ),
            contentAlignment = Alignment.Center
        ) {
            Column(horizontalAlignment = Alignment.CenterHorizontally) {
                Text("Destination Reached!", style = MaterialTheme.typography.headlineMedium, color = Color(
                    0xFFFFFFFF
                )
                )
                Spacer(Modifier.height(8.dp))
                Text(destination.name, color = Color(0xFFFFF5F5))
                Spacer(Modifier.height(24.dp))
                OutlinedButton(onClick = onBackHome,
                    colors = ButtonDefaults.buttonColors(containerColor = Color(0xFFFFFFFF)),
                ) {
                    Text("Back to Home",color =Color(0xFF000000))
                }
            }
        }
    }
}