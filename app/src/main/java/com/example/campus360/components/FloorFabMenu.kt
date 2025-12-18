package com.example.campus360.components


import androidx.compose.foundation.layout.Column
import androidx.compose.material3.FloatingActionButton
import androidx.compose.material3.Button
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.graphics.Color

@Composable
fun FloorFabMenu(
    selectedFloor: Int,
    onFloorChange: (Int) -> Unit
) {
    FloatingActionButton(
        onClick = {},
        containerColor = Color(0xFF2979FF)
    ) {
        Column(horizontalAlignment = Alignment.CenterHorizontally) {
            Button(onClick = { onFloorChange(2) }) { Text("2") }
            Button(onClick = { onFloorChange(1) }) { Text("1") }
            Button(onClick = { onFloorChange(0) }) { Text("G") }
        }
    }
}