package com.example.campus360

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.compose.animation.core.RepeatMode
import androidx.compose.animation.core.animateFloat
import androidx.compose.animation.core.infiniteRepeatable
import androidx.compose.animation.core.rememberInfiniteTransition
import androidx.compose.animation.core.tween
import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Text
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.campus360.ui.theme.Campus360Theme
import kotlinx.coroutines.delay

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContent {
            Campus360Theme {

                var showSplash by remember { mutableStateOf(true) }

                // Show splash for 3 seconds
                LaunchedEffect(Unit) {
                    delay(3000)
                    showSplash = false
                }

                if (showSplash) SplashScreen()
                else ModeSelectionScreen()
            }
        }
    }
}

//
// -----------------------------------------------------
// 🎬 SPLASH SCREEN WITH ANIMATED DOTS
// -----------------------------------------------------
@Composable
fun SplashScreen() {
    Box(
        modifier = Modifier
            .fillMaxSize()
            .background(
                Brush.verticalGradient(
                    listOf(Color(0xFF2979FF), Color(0xFF1A56DB))
                )
            ),
        contentAlignment = Alignment.Center
    ) {
        Column(horizontalAlignment = Alignment.CenterHorizontally) {

            Box(
                modifier = Modifier
                    .size(100.dp)
                    .background(Color(0xFFBBDEFB), CircleShape),
                contentAlignment = Alignment.Center
            ) {
                Image(
                    painter = painterResource(id = R.drawable.logo),
                    contentDescription = "Campus360 Logo",
                    modifier = Modifier.size(100.dp)
                )
            }

            Spacer(modifier = Modifier.height(40.dp))

            Text(
                text = "Campus360",
                fontSize = 28.sp,
                fontWeight = FontWeight.Bold,
                color = Color.White
            )

            Spacer(modifier = Modifier.height(8.dp))

            Text(
                text = "Navigate Smarter Inside BTH",
                fontSize = 14.sp,
                color = Color.White.copy(alpha = 0.9f)
            )

            Spacer(modifier = Modifier.height(30.dp))

            LoadingDots()
        }
    }
}

//
// -----------------------------------------------------
// ✨ ANIMATED DOTS
// -----------------------------------------------------
@Composable
fun LoadingDots() {
    val infinite = rememberInfiniteTransition()

    val alpha1 by infinite.animateFloat(
        0.3f, 1f,
        infiniteRepeatable(
            tween(800, delayMillis = 0),
            RepeatMode.Reverse
        )
    )
    val alpha2 by infinite.animateFloat(
        0.3f, 1f,
        infiniteRepeatable(
            tween(800, delayMillis = 200),
            RepeatMode.Reverse
        )
    )
    val alpha3 by infinite.animateFloat(
        0.3f, 1f,
        infiniteRepeatable(
            tween(800, delayMillis = 400),
            RepeatMode.Reverse
        )
    )

    Row(horizontalArrangement = Arrangement.spacedBy(12.dp)) {
        Dot(alpha1)
        Dot(alpha2)
        Dot(alpha3)
    }
}

@Composable
fun Dot(alpha: Float) {
    Box(
        modifier = Modifier
            .size(12.dp)
            .background(Color.White.copy(alpha = alpha), CircleShape)
    )
}

//
// -----------------------------------------------------
// 🔵 MODE SELECTION SCREEN (MATCHES YOUR FIGMA DESIGN)
// -----------------------------------------------------
@Composable
fun ModeSelectionScreen() {

    Box(
        modifier = Modifier
            .fillMaxSize()
            .background(
                Brush.verticalGradient(
                    listOf(Color(0xFFF4F8FF), Color.White)
                )
            )
    ) {

        Column(
            modifier = Modifier
                .fillMaxWidth()
                .padding(horizontal = 24.dp)
                .padding(top = 60.dp),
            horizontalAlignment = Alignment.CenterHorizontally
        ) {

            // TITLE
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

            // CARDS
            ModeCard(
                icon = R.drawable.ic_student,
                title = "Student",
                subtitle = "Access lecture halls, labs, and study areas"
            )

            Spacer(modifier = Modifier.height(20.dp))

            ModeCard(
                icon = R.drawable.ic_staff,
                title = "Staff",
                subtitle = "Find offices, meeting rooms, and facilities"
            )

            Spacer(modifier = Modifier.height(20.dp))

            ModeCard(
                icon = R.drawable.ic_guest,
                title = "Guest",
                subtitle = "Navigate to reception, cafeteria, and public areas"
            )

            Spacer(modifier = Modifier.height(60.dp))

            Text(
                text = "You can change this later in settings",
                fontSize = 12.sp,
                color = Color(0xFF8A94A6)
            )
        }
    }
}

//
// -----------------------------------------------------
// 📌 MODE CARD COMPONENT
// -----------------------------------------------------
@Composable
fun ModeCard(icon: Int, title: String, subtitle: String) {

    Box(
        modifier = Modifier
            .fillMaxWidth()
            .background(Color.White, RoundedCornerShape(20.dp))
            .padding(20.dp)
            .clickable { /* TODO: navigate */ }
    ) {

        Row(verticalAlignment = Alignment.CenterVertically) {

            // Icon circle
            Box(
                modifier = Modifier
                    .size(50.dp),
                contentAlignment = Alignment.Center
            ) {
                Image(
                    painter = painterResource(id = icon),
                    contentDescription = title,
                    modifier = Modifier.size(50.dp)
                )
            }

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

@Preview(showBackground = true)
@Composable
fun PreviewModeScreen() {
    Campus360Theme {
        ModeSelectionScreen()
    }
}