package com.example.campus360.screens

import androidx.activity.compose.BackHandler
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.campus360.R
import kotlin.String
import kotlin.Unit

@Composable
fun LocationDetailsScreen(
    title: String,
    block: String,
    floor: String,
    distance: String,
    isFavorite: Boolean,
    onBack: () -> Unit,
    onNavigate: () -> Unit,
    onAddFavorite: () -> Unit,
    onRemoveFavorite: () -> Unit
) {
    BackHandler {
        onBack()
    }
    Column(
        modifier = Modifier.fillMaxSize()
    ) {

        // ---------------- HEADER ----------------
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

            // Back Button
            IconButton(
                onClick = onBack,
                modifier = Modifier
                    .padding(16.dp)
                    .align(Alignment.TopStart)
            ) {
                Icon(
                    painter = painterResource(id = R.drawable.ic_back),
                    contentDescription = "Back",
                    tint = Color.White
                )
            }

            // Title and Tag
            Column(
                modifier = Modifier
                    .align(Alignment.BottomStart)
                    .padding(20.dp)
            ) {
                // Type label (Example: Lecture Hall)
                Text(
                    text = "Location",
                    color = Color.White.copy(alpha = 0.7f),
                    fontSize = 14.sp
                )

                Spacer(modifier = Modifier.height(6.dp))

                Text(
                    text = title,
                    color = Color.White,
                    fontSize = 34.sp,
                    fontWeight = FontWeight.Bold
                )
            }
        }

        // ---------------- CONTENT ----------------
        Column(
            modifier = Modifier
                .fillMaxWidth()
                .padding(20.dp)
        ) {

            // Block
            Row(verticalAlignment = Alignment.CenterVertically) {
                Icon(
                    painter = painterResource(R.drawable.ic_block),
                    contentDescription = null,
                    tint = Color(0xFF2979FF)
                )
                Spacer(modifier = Modifier.width(12.dp))
                Column {
                    Text("Building", color = Color.Gray, fontSize = 14.sp)
                    Text(block, fontSize = 16.sp, fontWeight = FontWeight.Medium)
                }
            }

            Spacer(modifier = Modifier.height(20.dp))

            // Floor
            Row(verticalAlignment = Alignment.CenterVertically) {
                Icon(
                    painter = painterResource(R.drawable.ic_floor),
                    contentDescription = null,
                    tint = Color(0xFF9C27B0)
                )
                Spacer(modifier = Modifier.width(12.dp))
                Column {
                    Text("Floor", color = Color.Gray, fontSize = 14.sp)
                    Text(floor, fontSize = 16.sp, fontWeight = FontWeight.Medium)
                }
            }

            Spacer(modifier = Modifier.height(20.dp))

            // Distance
            Row(verticalAlignment = Alignment.CenterVertically) {
                Icon(
                    painter = painterResource(R.drawable.ic_location),
                    contentDescription = null,
                    tint = Color(0xFF4CAF50)
                )
                Spacer(modifier = Modifier.width(12.dp))
                Column {
                    Text("Distance", color = Color.Gray, fontSize = 14.sp)
                    Text(distance, fontSize = 16.sp, fontWeight = FontWeight.Medium)
                }
            }

            Spacer(modifier = Modifier.height(40.dp))

            // ---------------- BUTTONS ----------------

            // Start Navigation Button
            Button(
                onClick = onNavigate,
                colors = ButtonDefaults.buttonColors(
                    containerColor = Color(0xFF2979FF)
                ),
                modifier = Modifier
                    .fillMaxWidth()
                    .height(55.dp)
            ) {
                Icon(
                    painter = painterResource(id = R.drawable.ic_navigation),
                    contentDescription = "Start Navigation",
                    tint = Color.White
                )
                Spacer(modifier = Modifier.width(8.dp))
                Text("Start Navigation", color = Color.White, fontSize = 16.sp)
            }

            Spacer(modifier = Modifier.height(20.dp))

            // Save to Favorites button
            // Favorite toggle button
            OutlinedButton(
                onClick = {
                    if (isFavorite) onRemoveFavorite() else onAddFavorite()
                },
                modifier = Modifier
                    .fillMaxWidth()
                    .height(55.dp),
                border = ButtonDefaults.outlinedButtonBorder(enabled = true),
                colors = ButtonDefaults.outlinedButtonColors(
                    containerColor = if (isFavorite) Color(0xFFFFF4D6) else Color.White
                )
            ) {
                Icon(
                    painter = painterResource(id = R.drawable.ic_star),
                    contentDescription = "Favorite",
                    tint = if (isFavorite) Color(0xFFE0A100) else Color(0xFF444444)
                )
                Spacer(modifier = Modifier.width(8.dp))
                Text(
                    if (isFavorite) "Remove from Favorites" else "Save to Favorites",
                    fontSize = 16.sp,
                    color = if (isFavorite) Color(0xFFE0A100) else Color.Black
                )
            }
        }
    }
}
