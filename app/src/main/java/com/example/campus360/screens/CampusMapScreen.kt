package com.example.campus360.screens

import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import com.example.campus360.R
import com.example.campus360.components.TopBar
import com.example.campus360.components.navigation.IndoorMap

@Composable
fun CampusMapScreen(
    mode: String,
    onModeChange: (String) -> Unit,
    onBlockClicked: (String) -> Unit
) {
    Column(Modifier.fillMaxSize()) {
        TopBar(mode = mode, onModeChange = onModeChange)

        Box(
            modifier = Modifier
                .fillMaxSize()
        ) {
            // whole campus zoomable map
            IndoorMap(
                imageRes = R.drawable.campus_main_map,
                modifier = Modifier.fillMaxSize()
            )

            // transparent clickable zones – you’ll need to tweak offsets for your image
            Box(
                modifier = Modifier
                    .size(80.dp)
                    .offset(40.dp, 200.dp)
                    .clickable { onBlockClicked("A") }
            )
            Box(
                modifier = Modifier
                    .size(80.dp)
                    .offset(80.dp, 260.dp)
                    .clickable { onBlockClicked("G") }
            )
            // …add zones for C, D, H, J etc.
        }
    }
}
