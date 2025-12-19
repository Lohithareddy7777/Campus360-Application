package com.example.campus360.screens

import androidx.compose.foundation.layout.*
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.unit.dp
import com.example.campus360.R
import com.example.campus360.data.IndoorMapDatabase
import com.example.campus360.navigation.IndoorMap

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun BlockFloorScreen(
    blockName: String,          // e.g. "C", "G", "J"
    selectedFloor: Int,         // index used by IndoorMapDatabase
    onFloorChange: (Int) -> Unit,
    onBack: () -> Unit
) {
    // Floors available for this block
    val floorsForBlock = IndoorMapDatabase.getFloorsForBlock(blockName)
    val currentFloorPlan = floorsForBlock.firstOrNull { it.floorIndex == selectedFloor }
        ?: floorsForBlock.first()
    val imageRes = currentFloorPlan.imageRes

    var isFloorMenuExpanded by remember { mutableStateOf(false) }

    Scaffold(
        topBar = {
            CenterAlignedTopAppBar(
                title = { Text("Block $blockName • ${currentFloorPlan.label}") },
                navigationIcon = {
                    IconButton(onClick = onBack) {
                        Icon(
                            painter = painterResource(id = R.drawable.ic_back),
                            contentDescription = "Back"
                        )
                    }
                }
            )
        },

        floatingActionButton = {
            // Single FAB with a dropdown menu for the other floors
            Box(contentAlignment = Alignment.BottomEnd) {
                ExtendedFloatingActionButton(
                    onClick = { isFloorMenuExpanded = !isFloorMenuExpanded },
                    text = { Text("Floors") },
                    icon = {
                        Icon(
                            painterResource(R.drawable.ic_map),
                            contentDescription = "Floors"
                        )
                    }
                )

                DropdownMenu(
                    expanded = isFloorMenuExpanded,
                    onDismissRequest = { isFloorMenuExpanded = false }
                ) {
                    // Show only the *other* floors as options
                    floorsForBlock
                        .filter { it.floorIndex != currentFloorPlan.floorIndex }
                        .forEach { floorPlan ->
                            DropdownMenuItem(
                                text = { Text(floorPlan.label) },
                                onClick = {
                                    isFloorMenuExpanded = false
                                    onFloorChange(floorPlan.floorIndex)
                                }
                            )
                        }
                }
            }
        }
    ) { padding ->

        Box(
            modifier = Modifier
                .fillMaxSize()
                .padding(padding)
        ) {
            IndoorMap(
                imageRes = imageRes,
                modifier = Modifier.fillMaxSize()
            )
        }
    }
}
