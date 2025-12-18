package com.example.campus360.screens

import androidx.compose.foundation.Image
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.gestures.detectTransformGestures
import androidx.compose.material3.Scaffold
import androidx.compose.runtime.*
import androidx.compose.ui.Modifier
import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.graphics.graphicsLayer
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.unit.dp
import com.example.campus360.R
import com.example.campus360.components.BottomNavBar
import com.example.campus360.components.POIIcon
import com.example.campus360.components.TopBar
import androidx.compose.ui.input.pointer.pointerInput
import androidx.compose.foundation.clickable
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.verticalScroll

@Composable
fun CampusMapScreen(
    mode: String,
    onModeChange: (String) -> Unit,
    onTabChange: (String) -> Unit,
    onBlockClicked: (String) -> Unit
) {
    var scale by remember { mutableFloatStateOf(1f) }
    var offset by remember { mutableStateOf(Offset.Zero) }

    Scaffold(
        topBar = { TopBar(mode = mode, onModeChange = onModeChange) },
        bottomBar = {
            BottomNavBar(
                selectedTab = "map",
                onTabSelected = onTabChange
            )
        }
    ) { padding ->

        Box(
            modifier = Modifier
                .fillMaxSize()
                .padding(bottom = padding.calculateBottomPadding())
                .pointerInput(Unit) {
                    detectTransformGestures { _, pan, zoom, _ ->
                        scale = (scale * zoom).coerceIn(0.8f, 3f)
                        offset += pan
                    }
                }
        ) {
            Column(
                modifier = Modifier
                    .fillMaxSize()
                    .verticalScroll(rememberScrollState())
            ) {
                Box(
                    modifier = Modifier
                        .fillMaxSize()
                        .graphicsLayer(
                            scaleX = scale,
                            scaleY = scale,
                            translationX = offset.x,
                            translationY = offset.y
                        )
                ) {
                    Image(
                        painter = painterResource(id = R.drawable.campus_main_map),
                        contentDescription = "Campus Map",
                        contentScale = ContentScale.FillWidth,
                        modifier = Modifier.fillMaxWidth()
                    )

                    // Block click zones (inside the transformed box so they move with map)
                    Box(
                        modifier = Modifier
                            .size(80.dp)
                            .offset(x = 120.dp, y = 320.dp)
                            .pointerInput(Unit) {} // keep hitbox stable
                            .clickableWithZoom { onBlockClicked("A") }
                    )

                    // POIs
                    if (mode == "Student") {
                        POIIcon(R.drawable.ic_library, 180, 300) {}
                        POIIcon(R.drawable.ic_cafe, 240, 350) {}
                        POIIcon(R.drawable.ic_sports, 110, 420) {}
                    } else if (mode == "Staff") {
                        POIIcon(R.drawable.ic_staffroom, 210, 300) {}
                        POIIcon(R.drawable.ic_meetingroom, 260, 330) {}
                    } else if (mode == "Guest") {
                        POIIcon(R.drawable.ic_reception, 150, 360) {}
                        POIIcon(R.drawable.ic_parking, 300, 500) {}
                    }
                }
            }
        }
    }
}

// Simple helper extension (can also just use .clickable directly)


private fun Modifier.clickableWithZoom(onClick: () -> Unit): Modifier =
    this.clickable { onClick() }
