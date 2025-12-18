package com.example.campus360.screens

import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Text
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

@Composable
fun ModeSelectionScreen(onModeSelected: (String) -> Unit) {
    Column(
        modifier = Modifier
            .fillMaxSize()
            .background(
                Brush.verticalGradient(
                    colors = listOf(Color(0xFFF4F8FF), Color.White)
                )
            )
            .padding(horizontal = 24.dp, vertical = 30.dp),
        horizontalAlignment = Alignment.CenterHorizontally
    ) {

        Spacer(modifier = Modifier.height(40.dp))

        // Main header
        Text(
            text = "Select Your Mode",
            fontSize = 26.sp,
            fontWeight = FontWeight.Bold,
            color = Color(0xFF1A365D)
        )

        Spacer(modifier = Modifier.height(8.dp))

        Text(
            text = "Your mode helps customize the navigation\nexperience",
            fontSize = 14.sp,
            color = Color(0xFF4A5568),
            lineHeight = 18.sp
        )

        Spacer(modifier = Modifier.height(40.dp))

        // Student Mode
        ModeCard(
            icon = R.drawable.ic_student,
            title = "Student",
            subtitle = "Access lecture halls, labs, and study areas"
        ) { onModeSelected("Student") }

        Spacer(modifier = Modifier.height(20.dp))

        // Staff
        ModeCard(
            icon = R.drawable.ic_staff,
            title = "Staff",
            subtitle = "Find offices, meeting rooms, and facilities"
        ) { onModeSelected("Staff") }

        Spacer(modifier = Modifier.height(20.dp))

        // Guest
        ModeCard(
            icon = R.drawable.ic_guest,
            title = "Guest",
            subtitle = "Navigate to reception, cafeteria, and public areas"
        ) { onModeSelected("Guest") }

        Spacer(modifier = Modifier.height(60.dp))

        Text(
            text = "You can change this later in settings",
            fontSize = 12.sp,
            color = Color(0xFF8A94A6)
        )
    }
}

@Composable
fun ModeCard(
    icon: Int,
    title: String,
    subtitle: String,
    onClick: () -> Unit
) {
    Box(
        modifier = Modifier
            .fillMaxWidth()
            .background(Color.White, RoundedCornerShape(20.dp))
            .padding(20.dp)
            .then(Modifier)
            .clickable { onClick() }
    ) {
        Row(verticalAlignment = Alignment.CenterVertically) {

            Image(
                painter = painterResource(id = icon),
                contentDescription = title,
                modifier = Modifier.size(50.dp)
            )

            Spacer(modifier = Modifier.width(16.dp))

            Column {
                Text(
                    text = title,
                    fontSize = 18.sp,
                    fontWeight = FontWeight.SemiBold,
                    color = Color(0xFF102A43)
                )

                Spacer(modifier = Modifier.height(4.dp))

                Text(
                    text = subtitle,
                    fontSize = 14.sp,
                    color = Color(0xFF4A5568)
                )
            }
        }
    }
}


@Preview
@Composable
fun PreviewModeSelection() {
    ModeSelectionScreen {}
}
