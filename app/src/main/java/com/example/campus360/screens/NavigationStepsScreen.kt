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
    val steps: List<DirectionStep> =
        if (extraStopIds.isEmpty()) {
            LocationDatabase.getRoute(destinationId, startId)
        } else {
            val orderedDestIds = extraStopIds + destinationId
            LocationDatabase.getMultiStopRoute(startId, orderedDestIds)
        }
    var currentStepIndex by rememberSaveable { mutableStateOf(0) }
    val currentStep: DirectionStep? = steps.getOrNull(currentStepIndex)

    val currentBlock: String? = currentStep?.block
    val currentFloor: Int? = currentStep?.floor
    val visibleSteps: List<DirectionStep> = remember(currentStepIndex, steps) {
        if (steps.isEmpty()) {
            emptyList()
        } else if (currentBlock == null || currentFloor == null) {
            steps.drop(currentStepIndex)
        } else {
            val remaining = steps.drop(currentStepIndex)
            val sameFloorSteps = remaining.takeWhile {
                it.block == currentBlock && it.floor == currentFloor
            }
            if (sameFloorSteps.isNotEmpty()) sameFloorSteps else remaining
        }
    }
    val mapImageRes: Int = if (currentBlock != null && currentFloor != null) {
        IndoorMapDatabase.getImageRes(currentBlock, currentFloor)
    } else {
        R.drawable.campus_main_map
    }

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
                    imageRes = mapImageRes,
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
                items(visibleSteps) { step ->
                    DirectionItem(step)
                    HorizontalDivider()
                }
            }
            Button(
                onClick = {
                    if (steps.isEmpty()) {
                        onDestinationReached()
                    } else {
                        val nextIndex = currentStepIndex + visibleSteps.size
                        if (nextIndex < steps.size) {
                            currentStepIndex = nextIndex
                        } else {
                            onDestinationReached()
                        }
                    }
                },
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(16.dp)
                    .height(55.dp),
                colors = ButtonDefaults.buttonColors(containerColor = Color(0xFF2979FF))
            ) {
                val isLastSegment = steps.isNotEmpty() &&
                        currentStepIndex + visibleSteps.size >= steps.size
                Text(if (isLastSegment) "Destination Reached" else "Next")
            }
        }
    }
}