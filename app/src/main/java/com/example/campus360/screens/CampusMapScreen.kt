// screens/CampusMapScreen.kt
package com.example.campus360.screens

import androidx.compose.foundation.layout.*
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import com.example.campus360.R
import com.example.campus360.components.POIIcon
import com.example.campus360.components.TopBar
import com.example.campus360.model.LocationType
import com.example.campus360.navigation.IndoorMap
import com.example.campus360.data.LocationDatabase
import com.example.campus360.model.LocationItemModel

@Composable
fun CampusMapScreen(
    mode: String,
    onModeChange: (String) -> Unit,
    onBlockClicked: (String) -> Unit,
    onPoiClicked: (String) -> Unit  // NEW
) {
    val pois = LocationDatabase.getCampusPoisForMode(mode)

    Column(Modifier.fillMaxSize()) {
        TopBar(mode = mode, onModeChange = onModeChange)

        Box(
            modifier = Modifier
                .fillMaxSize()
        ) {
            IndoorMap(
                imageRes = R.drawable.campus_main_map,
                modifier = Modifier.fillMaxSize()
            ) {
                pois.forEach { loc ->
                    val x = loc.poiX ?: return@forEach
                    val y = loc.poiY ?: return@forEach

                    when (loc.type) {
                        LocationType.BLOCK -> {
                            // Click block → Indoor block map
                            POIIcon(
                                icon = R.drawable.ic_b,
                                xDp = x,
                                yDp = y
                            ) {
                                onBlockClicked(loc.block)
                            }
                        }
                        else -> {
                            // Click POI → Location details
                            val iconRes = when (loc.category) {
                                "Library" -> R.drawable.ic_library
                                "Cafeteria" -> R.drawable.ic_cafe
                                "Sports" -> R.drawable.ic_sports
                                else -> R.drawable.ic_location
                            }

                            POIIcon(
                                icon = iconRes,
                                xDp = x,
                                yDp = y
                            ) {
                                onPoiClicked(loc.id)
                            }
                        }
                    }
                }
            }
        }
    }
}
