package com.example.campus360.screens

import androidx.compose.foundation.Image
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.clickable
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Modifier
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import com.example.campus360.R
import com.example.campus360.components.POIIcon
import com.example.campus360.components.TopBar
import com.example.campus360.components.BottomNavBar

@Composable
fun CampusMapScreen(
    mode: String,
    onModeChange: (String) -> Unit,
    onTabChange: (String) -> Unit,   // <-- ADD THIS
    onBlockClicked: (String) -> Unit
) {
    Scaffold(
        topBar = {
            TopBar(mode = mode, onModeChange = onModeChange)
        },

        bottomBar = {
            BottomNavBar(
                selectedTab = "map",      // The current tab is map
                onTabSelected = onTabChange
            )
        }
    ) { padding ->

        Box(
            modifier = Modifier
                .fillMaxSize()
                .padding(bottom = padding.calculateBottomPadding()) // prevents overlap
        ) {

            // Main Campus Map
            Image(
                painter = painterResource(id = R.drawable.campus_main_map),
                contentDescription = "Campus Map",
                contentScale = ContentScale.FillWidth,
                modifier = Modifier.fillMaxWidth()
            )

            // Click Zones -----------

            Box(
                modifier = Modifier
                    .size(80.dp)
                    .offset(x = 120.dp, y = 320.dp)
                    .clickable { onBlockClicked("A") }
            )
        }

        // POIs depending on mode
        if (mode == "Student") {
            POIIcon(R.drawable.ic_library, 180, 300) {}
            POIIcon(R.drawable.ic_cafe, 240, 350) {}
            POIIcon(R.drawable.ic_sports, 110, 420) {}
        }

        if (mode == "Staff") {
            POIIcon(R.drawable.ic_staff, 210, 300) {}
            POIIcon(R.drawable.ic_staff, 260, 330) {}
        }

        if (mode == "Guest") {
            POIIcon(R.drawable.ic_guest, 150, 360) {}
            POIIcon(R.drawable.ic_guest, 300, 500) {}
        }
    }
}
@Preview(showBackground = true)
@Composable
fun PreviewCampusMapScreen() {
    CampusMapScreen(
        mode = "",
        onModeChange = {},
        onTabChange = {},
        onBlockClicked = {}
    )
}