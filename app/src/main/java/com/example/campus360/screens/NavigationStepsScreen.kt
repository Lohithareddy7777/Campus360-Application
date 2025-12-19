package com.example.campus360.screens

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
import com.example.campus360.navigation.DirectionItem
import com.example.campus360.navigation.IndoorMap
import com.example.campus360.data.LocationDatabase

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun NavigationStepsScreen(
    destinationId: String,
    startId: String,
    onBack: () -> Unit,
    onDestinationReached: () -> Unit
) {
    val steps = LocationDatabase.getRoute(destinationId, startId)

    Scaffold(
        topBar = {
            TopAppBar(
                title = { Text("Indoor Map\nTo: $destinationId") },
                navigationIcon = {
                    IconButton(onClick = onBack) {
                        Icon(
                            painter = painterResource(id = R.drawable.ic_back),
                            contentDescription = "Back",
                            modifier = Modifier
                                .size(30.dp)
                        )
                    }
                },
                actions = {
                    TextButton(onClick = onBack) {
                        Text("Cancel")
                    }
                }
            )
        }
    ) { padding ->
        Column(
            Modifier
                .fillMaxSize()
                .padding(padding)
        ) {

            Card(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(16.dp)
                    .height(220.dp)
            ) {
                IndoorMap(
                    imageRes = R.drawable.campus_main_map,
                    modifier = Modifier.fillMaxSize()
                )
            }

            Text(
                text = "Step-by-Step Directions",
                modifier = Modifier.padding(horizontal = 16.dp),
                style = MaterialTheme.typography.titleMedium
            )

            Spacer(Modifier.height(8.dp))

            LazyColumn(
                modifier = Modifier
                    .weight(1f)
                    .padding(horizontal = 16.dp)
            ) {
                items(steps) { step ->
                    DirectionItem(step)
                    HorizontalDivider()
                }
            }

            Button(
                onClick = onDestinationReached,
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(16.dp)
                    .height(55.dp),
                colors = ButtonDefaults.buttonColors(containerColor = Color(0xFF2979FF))
            ) {
                Text("Next / Destination Reached")
            }
        }
    }
}

