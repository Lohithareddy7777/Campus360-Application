package com.example.campus360.screens

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.Text
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.campus360.R
import com.example.campus360.components.BottomNavBar
import com.example.campus360.components.TopBar
import com.example.campus360.components.SearchBar
import com.example.campus360.components.FeatureCard
import com.example.campus360.components.ShortcutCard

@Composable
fun StudentHomeScreen(onModeChange: (String) -> Unit) {

    // Keeps track of which bottom tab is selected
    var selectedTab by remember { mutableStateOf("home") }

    Box(
        modifier = Modifier
            .fillMaxSize()
            .background(Color(0xFFF6F9FF))
    ) {

        // ===================== MAIN CONTENT (Scrolls) =====================
        Column(
            modifier = Modifier
                .fillMaxSize()
                .verticalScroll(rememberScrollState())
                .padding(bottom = 90.dp) // space for nav bar
        ) {

            TopBar(mode = "Student", onModeChange = onModeChange)

            Spacer(modifier = Modifier.height(20.dp))

            Column(modifier = Modifier.padding(horizontal = 20.dp)) {

                // Search Bar
                SearchBar(
                    placeholder = "Search rooms, labs, offices…",
                    onClick = { /* TODO */ }
                )

                Spacer(modifier = Modifier.height(26.dp))

                // Explore Title
                Text(
                    text = "Explore",
                    fontSize = 20.sp,
                    fontWeight = FontWeight.Bold,
                    color = Color(0xFF1A2D5A)
                )

                Spacer(modifier = Modifier.height(16.dp))

                // Feature Grid
                Column(verticalArrangement = Arrangement.spacedBy(16.dp)) {

                    Row(
                        modifier = Modifier.fillMaxWidth(),
                        horizontalArrangement = Arrangement.SpaceBetween
                    ) {
                        FeatureCard(
                            title = "Sports",
                            icon = R.drawable.ic_sports,
                            bgColor = Color(0xFFEDF7FF)
                        ) {}

                        FeatureCard(
                            title = "Events",
                            icon = R.drawable.ic_events,
                            bgColor = Color(0xFFFFF3E8)
                        ) {}
                    }

                    Row(
                        modifier = Modifier.fillMaxWidth(),
                        horizontalArrangement = Arrangement.SpaceBetween
                    ) {
                        FeatureCard(
                            title = "Classrooms",
                            icon = R.drawable.ic_classroom,
                            bgColor = Color(0xFFFFEDED)
                        ) {}

                        FeatureCard(
                            title = "Thesis Area",
                            icon = R.drawable.ic_study,
                            bgColor = Color(0xFFEFFBF3)
                        ) {}
                    }
                }

                Spacer(modifier = Modifier.height(30.dp))

                // Quick Shortcuts
                Text(
                    text = "Quick Shortcuts",
                    fontSize = 18.sp,
                    fontWeight = FontWeight.Bold,
                    color = Color(0xFF1A2D5A)
                )

                Spacer(modifier = Modifier.height(16.dp))

                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.SpaceBetween
                ) {
                    ShortcutCard(
                        title = "Library",
                        icon = R.drawable.ic_library,
                        bgColor = Color(0xFFE8EAFE)
                    ) {}

                    ShortcutCard(
                        title = "Cafeteria",
                        icon = R.drawable.ic_cafe,
                        bgColor = Color(0xFFFFEDE1)
                    ) {}

                    ShortcutCard(
                        title = "Washrooms",
                        icon = R.drawable.ic_washroom,
                        bgColor = Color(0xFFE8F9FF)
                    ) {}
                }
                Spacer(modifier = Modifier.height(50.dp))
                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.SpaceBetween
                ) {
                    ShortcutCard(
                        title = "Emergency",
                        icon = R.drawable.ic_emergency,
                        bgColor = Color(0xFFE8EAFE)
                    ) {}
                }


                Spacer(modifier = Modifier.height(100.dp))
            }
        }

        // ===================== BOTTOM NAV BAR (Fixed position) =====================
        Box(
            modifier = Modifier
                .align(Alignment.BottomCenter)
        ) {
            BottomNavBar(
                selectedTab = selectedTab,
                onTabSelected = { selectedTab = it }
            )
        }
    }
}
