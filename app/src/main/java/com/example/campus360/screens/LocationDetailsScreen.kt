package com.example.campus360.screens

import androidx.activity.compose.BackHandler
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.campus360.R
import com.example.campus360.model.LocationItemModel

@Composable
fun LocationDetailsScreen(
    location: LocationItemModel,
    isFavourite: Boolean,
    onBack: () -> Unit,
    onToggleFavourite: () -> Unit,
    onStartNavigation: () -> Unit
) {
    BackHandler { onBack() }

    Column(
        modifier = Modifier
            .fillMaxSize()
            .verticalScroll(rememberScrollState())
    ) {

        Box(
            modifier = Modifier
                .fillMaxWidth()
                .height(210.dp)
                .background(
                    Brush.verticalGradient(
                        listOf(Color(0xFF2979FF), Color(0xFF1A56DB))
                    )
                )
        ) {
            IconButton(
                onClick = onBack,
                modifier = Modifier
                    .padding(16.dp)
                    .align(Alignment.TopStart)
            ) {
                Icon(
                    painter = painterResource(id = R.drawable.ic_back),
                    contentDescription = "Back",
                    tint = Color.White,
                    modifier = Modifier
                        .size(30.dp)
                )
            }

            IconButton(
                onClick = onToggleFavourite,
                modifier = Modifier
                    .padding(16.dp)
                    .align(Alignment.TopEnd)
            ) {
                Icon(
                    painter = painterResource(id = R.drawable.ic_star),
                    contentDescription = "Favourite",
                    tint = if (isFavourite) Color.Yellow else Color.White,
                    modifier = Modifier.size(30.dp)
                )
            }

            Column(
                modifier = Modifier
                    .align(Alignment.BottomStart)
                    .padding(20.dp)
            ) {
                Text(
                    text = location.category,
                    color = Color.White.copy(alpha = 0.7f),
                    fontSize = 14.sp
                )
                Spacer(modifier = Modifier.height(6.dp))
                Text(
                    text = location.name,
                    color = Color.White,
                    fontSize = 34.sp,
                    fontWeight = FontWeight.Bold
                )
            }
        }

        Column(
            modifier = Modifier
                .fillMaxWidth()
                .padding(20.dp)
        ) {

            InfoRow(
                icon = R.drawable.ic_block,
                label = "Building",
                value = location.block,
                tint = Color(0xFF2979FF)
            )

            Spacer(Modifier.height(20.dp))

            InfoRow(
                icon = R.drawable.ic_floor,
                label = "Floor",
                value = location.floor,
                tint = Color(0xFF9C27B0)
            )

            Spacer(Modifier.height(20.dp))

            InfoRow(
                icon = R.drawable.ic_location,
                label = "Description",
                value = location.category,
                tint = Color(0xFF4CAF50)
            )

            Spacer(Modifier.height(40.dp))

            Button(
                onClick = onStartNavigation,
                colors = ButtonDefaults.buttonColors(containerColor = Color(0xFF2979FF)),
                modifier = Modifier
                    .fillMaxWidth()
                    .height(55.dp)
            ) {
                Icon(
                    painter = painterResource(id = R.drawable.ic_navigation),
                    contentDescription = "Start Navigation",
                    tint = Color.White,
                    modifier = Modifier
                        .size(30.dp)
                )
                Spacer(Modifier.width(8.dp))
                Text("Start Navigation", color = Color.White, fontSize = 16.sp)
            }

            Spacer(Modifier.height(20.dp))

            OutlinedButton(
                onClick = onToggleFavourite,
                modifier = Modifier
                    .fillMaxWidth()
                    .height(55.dp),
                border = ButtonDefaults.outlinedButtonBorder(enabled = true),
                colors = ButtonDefaults.outlinedButtonColors(
                    containerColor = if (isFavourite) Color(0xFFFFF3CD) else Color.Transparent
                )
            ) {
                Icon(
                    painter = painterResource(id = R.drawable.ic_star),
                    contentDescription = "Favourite",
                    tint = Color(0xFFB58900),
                    modifier = Modifier
                        .size(30.dp)
                )
                Spacer(Modifier.width(8.dp))
                Text(
                    if (isFavourite) "Remove from Favorites" else "Save to Favorites",
                    fontSize = 16.sp
                )
            }
        }
    }
}

@Composable
private fun InfoRow(icon: Int, label: String, value: String, tint: Color) {
    Row(verticalAlignment = Alignment.CenterVertically) {
        Icon(
            painter = painterResource(icon),
            contentDescription = null,
            tint = tint
        )
        Spacer(Modifier.width(12.dp))
        Column {
            Text(label, color = Color.Gray, fontSize = 14.sp)
            Text(value, fontSize = 16.sp, fontWeight = FontWeight.Medium)
        }
    }
}