package com.example.campus360.screens

import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.runtime.saveable.rememberSaveable
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.unit.dp
import com.example.campus360.R
import com.example.campus360.data.IndoorMapDatabase
import com.example.campus360.data.LocationDatabase
import com.example.campus360.model.DirectionStep
import com.example.campus360.model.LocationItemModel
import com.example.campus360.navigation.DirectionItem
import com.example.campus360.navigation.IndoorMap

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun NavigationStepsScreen(
    destination: LocationItemModel,
    destinationId: String,
    startId: String,
    extraStopIds: List<String> = emptyList(),
    onBack: () -> Unit,
    onDestinationReached: () -> Unit
) {

    // --- Build route safely ---
    val steps: List<DirectionStep> =
        if (extraStopIds.isEmpty())
            LocationDatabase.getRoute(destinationId, startId)
        else {
            val ordered = extraStopIds + destinationId
            LocationDatabase.getMultiStopRoute(startId, ordered)
        }

    var currentStepIndex by rememberSaveable { mutableStateOf(0) }
    val currentStep = steps.getOrNull(currentStepIndex)

    val currentBlock = currentStep?.block
    val currentFloor = currentStep?.floor

    // --- Visible steps for this section ---
    val visibleSteps by remember(currentStepIndex, steps) {
        mutableStateOf(
            when {
                steps.isEmpty() -> emptyList()
                currentBlock == null || currentFloor == null -> steps.drop(currentStepIndex)
                else -> {
                    val remaining = steps.drop(currentStepIndex)
                    val sameFloor = remaining.takeWhile {
                        it.block == currentBlock && it.floor == currentFloor
                    }
                    if (sameFloor.isNotEmpty()) sameFloor else remaining
                }
            }
        )
    }

    // --- SAFE MAP LOADING ---
    val mapImageRes: Int = try {
        if (currentBlock != null && currentFloor != null)
            IndoorMapDatabase.getImageRes(currentBlock, currentFloor)
        else
            IndoorMapDatabase.getImageRes("A", 0) // guaranteed to exist
    } catch (e: Exception) {
        R.drawable.campus_main_map // last-resort fallback
    }

    val hasNoRoute = steps.isEmpty()

    Scaffold(
        topBar = {
            TopAppBar(
                title = { Text("Map\nTo: ${destination.name}") },
                navigationIcon = {
                    IconButton(onClick = onBack) {
                        Icon(
                            painter = painterResource(id = R.drawable.ic_back),
                            contentDescription = "Back",
                            modifier = Modifier.size(30.dp)
                        )
                    }
                },
                actions = {
                    TextButton(onClick = onBack) { Text("Cancel") }
                }
            )
        }
    ) { padding ->

        Column(
            modifier = Modifier
                .fillMaxSize()
                .padding(padding)
        ) {

            // --- Map card ---
            Card(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(16.dp)
                    .height(220.dp)
            ) {
                IndoorMap(
                    imageRes = mapImageRes,
                    modifier = Modifier.fillMaxSize()
                )
            }

            Text(
                text = "Step-by-Step Directions",
                modifier = Modifier.padding(horizontal = 16.dp),
                style = MaterialTheme.typography.titleMedium
            )

            if (hasNoRoute) {
                Text(
                    text = "No route is available between the selected locations.",
                    color = Color.Red,
                    modifier = Modifier.padding(16.dp)
                )
                Spacer(Modifier.weight(1f))
            } else {
                Spacer(Modifier.height(8.dp))
                LazyColumn(
                    modifier = Modifier
                        .weight(1f)
                        .padding(horizontal = 16.dp)
                ) {
                    items(visibleSteps) { step ->
                        DirectionItem(step)
                        HorizontalDivider()
                    }
                }
            }

            Button(
                onClick = {
                    if (hasNoRoute) onBack()
                    else {
                        val next = currentStepIndex + visibleSteps.size
                        if (next < steps.size) currentStepIndex = next
                        else onDestinationReached()
                    }
                },
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(16.dp)
                    .height(55.dp),
                colors = ButtonDefaults.buttonColors(containerColor = Color(0xFF2979FF))
            ) {
                val label =
                    if (hasNoRoute) "Back"
                    else if (currentStepIndex + visibleSteps.size >= steps.size)
                        "Destination Reached"
                    else "Next"

                Text(label)
            }
        }
    }
}
