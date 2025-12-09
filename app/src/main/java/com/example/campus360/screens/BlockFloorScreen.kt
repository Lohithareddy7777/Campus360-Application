package com.example.campus360.screens

import androidx.compose.foundation.layout.*
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import androidx.compose.ui.res.painterResource
import com.example.campus360.R
import com.example.campus360.components.navigation.IndoorMap

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun BlockFloorScreen(
    blockName: String,
    selectedFloor: Int,
    onFloorChange: (Int) -> Unit,
    onBack: () -> Unit
) {
    Scaffold(
        topBar = {
            CenterAlignedTopAppBar(
                title = { Text("Block $blockName • Floor $selectedFloor") },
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
            Column(
                verticalArrangement = Arrangement.spacedBy(10.dp),
            ) {
                ExtendedFloatingActionButton(
                    onClick = { onFloorChange((selectedFloor + 1) % 3) },
                    text = { Text("Floors") },
                    icon = {
                        Icon(
                            painterResource(R.drawable.ic_map),
                            contentDescription = "Floors"
                        )
                    }
                )

                ExtendedFloatingActionButton(
                    onClick = { /* TODO: Show accessibility highlights */ },
                    text = { Text("Accessibility") },
                    icon = {
                        Icon(
                            painterResource(R.drawable.ic_about),
                            contentDescription = "Accessibility"
                        )
                    }
                )
            }
        }
    ) { padding ->

        Box(
            modifier = Modifier
                .fillMaxSize()
                .padding(padding)
        ) {

            IndoorMap(
                imageRes = R.drawable.campus_main_map,  // replace per block/floor later
                modifier = Modifier.fillMaxSize()
            )
        }
    }
}
