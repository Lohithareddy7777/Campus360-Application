package com.example.campus360.components

import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.DpOffset

@Composable
fun TopBar(
    mode: String,
    onModeChange: (String) -> Unit
) {
    var expanded by remember { mutableStateOf(false) }

    val otherModes = listOf("Student", "Staff", "Guest").filter { it != mode }

    Box {
        Row(
            modifier = Modifier
                .fillMaxWidth()
                .background(Color.White)
                .padding(horizontal = 20.dp, vertical = 16.dp),
            horizontalArrangement = Arrangement.SpaceBetween,
            verticalAlignment = Alignment.CenterVertically
        ) {

            Text(
                text = "Campus360",
                fontSize = 26.sp,
                fontWeight = FontWeight.Bold,
                color = Color(0xFF1A2D5A)
            )

            Row(
                modifier = Modifier
                    .background(Color(0xFFE8F0FF), RoundedCornerShape(20.dp))
                    .padding(horizontal = 14.dp, vertical = 6.dp)
                    .clickable { expanded = !expanded },   // Toggle dropdown
                verticalAlignment = Alignment.CenterVertically
            ) {
                Text(
                    text = mode,
                    fontSize = 14.sp,
                    fontWeight = FontWeight.Medium,
                    color = Color(0xFF1A56DB)
                )
            }
        }

        // Dropdown
        DropdownMenu(
            expanded = expanded,
            onDismissRequest = { expanded = false },
            modifier = Modifier
                .background(Color.White,RoundedCornerShape(16.dp))
                .width(160.dp),
            offset = DpOffset(275.dp, 5.dp)
        ) {
            otherModes.forEach { option ->
                DropdownMenuItem(
                    text = { Text(option) },
                    onClick = {
                        expanded = false
                        onModeChange(option)
                    }
                )
            }
        }
    }
}
