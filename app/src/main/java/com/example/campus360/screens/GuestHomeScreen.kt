package com.example.campus360.screens

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.campus360.R
import com.example.campus360.components.*

@Composable
fun GuestHomeScreen(
    onModeChange: (String) -> Unit,
    searchQuery: String,
    onSearchQueryChange: (String) -> Unit,
    onOpenSearch: () -> Unit,
    onOpenCategory: (String) -> Unit,
    onOpenAboutCampus: () -> Unit,
    onOpenWifi: () -> Unit
) {
    Box(
        modifier = Modifier
            .fillMaxSize()
            .background(Color(0xFFF6F9FF))
    ) {

        Column(modifier = Modifier.fillMaxWidth()) {
            TopBar(mode = "Guest", onModeChange = onModeChange)
        }

        Column(
            modifier = Modifier
                .fillMaxSize()
                .padding(top = 90.dp)
                .verticalScroll(rememberScrollState())
        ) {

            Column(modifier = Modifier.padding(horizontal = 20.dp)) {

                SearchBar(
                    query = searchQuery,
                    onQueryChange = onSearchQueryChange,
                    onSearch = { onOpenSearch() },
                    onClick = { onOpenSearch() }
                )

                Spacer(modifier = Modifier.height(26.dp))

                Text(
                    text = "Explore",
                    fontSize = 20.sp,
                    fontWeight = FontWeight.Bold,
                    color = Color(0xFF1A2D5A)
                )

                Spacer(modifier = Modifier.height(16.dp))

                Column(verticalArrangement = Arrangement.spacedBy(16.dp)) {

                    Row(
                        modifier = Modifier.fillMaxWidth(),
                        horizontalArrangement = Arrangement.SpaceBetween
                    ) {
                        FeatureCard(
                            title = "Reception",
                            subtitle = "Get help around the campus",
                            icon = R.drawable.ic_reception,
                            bgColor = Color(0xFF006FEE)
                        ) { onOpenCategory("Reception") }

                        FeatureCard(
                            title = "Wifi",
                            subtitle = "Connect to BTH",
                            icon = R.drawable.ic_wifi,
                            bgColor = Color(0xFF00C951)
                        ) { onOpenWifi() }
                    }

                    Row(
                        modifier = Modifier.fillMaxWidth(),
                        horizontalArrangement = Arrangement.SpaceBetween
                    ) {
                        FeatureCard(
                            title = "About Campus",
                            subtitle = "Know your university",
                            icon = R.drawable.ic_meetingroom,
                            bgColor = Color(0xFFF0B100)
                        ) { onOpenAboutCampus() }

                        FeatureCard(
                            title = "Parking",
                            subtitle = "Expand your knowledge",
                            icon = R.drawable.ic_parking,
                            bgColor = Color(0xFFFB2C36)
                        ) { onOpenCategory("Parking") }
                    }
                }

                Spacer(modifier = Modifier.height(30.dp))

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
                        bgColor = Color(0xFFF3E8FF)
                    ) { onOpenCategory("Library") }

                    ShortcutCard(
                        title = "Cafeteria",
                        icon = R.drawable.ic_cafe,
                        bgColor = Color(0xFFFFEDD4)
                    ) { onOpenCategory("Cafeteria") }

                    ShortcutCard(
                        title = "Washroom",
                        icon = R.drawable.ic_washrooms,
                        bgColor = Color(0xFFCEFAFE)
                    ) { onOpenCategory("Washroom") }
                }

                Spacer(modifier = Modifier.height(20.dp))

                ShortcutCard(
                    title = "Emergency",
                    icon = R.drawable.ic_emergency,
                    bgColor = Color(0xFFFFE2E2)
                ) { onOpenCategory("Emergency") }

                Spacer(modifier = Modifier.height(150.dp))
            }
        }
    }
}
