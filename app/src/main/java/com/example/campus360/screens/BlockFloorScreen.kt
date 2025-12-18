package com.example.campus360.screens

import androidx.compose.foundation.Image
import androidx.compose.foundation.layout.*
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.Scaffold
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.unit.dp
import com.example.campus360.components.FloorFabMenu
import com.example.campus360.R

@Composable
fun BlockFloorScreen(
    blockName: String,
    selectedFloor: Int,
    onFloorChange: (Int) -> Unit,
    onBack: () -> Unit
) {

    Scaffold(
        floatingActionButton = {
            FloorFabMenu(selectedFloor, onFloorChange)
        }
    ) { padding ->

        Box(
            modifier = Modifier
                .fillMaxSize()
                .padding(padding)
        ) {

            Image(
                painter = painterResource(
                    id = when (selectedFloor) {
                        0 -> R.drawable.campus_main_map
                        1 -> R.drawable.campus_main_map
                        2 -> R.drawable.campus_main_map
                        else -> R.drawable.campus_main_map
                    }
                ),
                contentDescription = "$blockName Floor Map",
                contentScale = ContentScale.Fit,
                modifier = Modifier.fillMaxSize()
            )

            // ⭐ Accessibility button now correctly placed
            IconButton(
                onClick = { /* highlight elevators/ramps */ },
                modifier = Modifier
                    .align(Alignment.TopEnd)
                    .padding(16.dp)
            ) {
                Icon(
                    painter = painterResource(R.drawable.ic_emergency),
                    contentDescription = "Accessibility",
                    tint = Color(0xFF2979FF)
                )
            }
        }
    }
}