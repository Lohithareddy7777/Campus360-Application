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
fun StaffHomeScreen(
    onModeChange: (String) -> Unit,
    onTabChange: (String) -> Unit,
    searchQuery: String,
    onSearchQueryChange: (String) -> Unit,
    onOpenSearch: () -> Unit
) {
    var searchQuery by remember { mutableStateOf("") }

    Box(
        modifier = Modifier
            .fillMaxSize()
            .background(Color(0xFFF6F9FF))
    ) {

        // ===================== TOP BAR (Fixed) =====================
        Column(modifier = Modifier.fillMaxWidth()) {
            TopBar(mode = "Staff", onModeChange = onModeChange)
        }
        // ===================== MAIN SCROLLABLE CONTENT =====================
        Column(
            modifier = Modifier
                .fillMaxSize()
                .padding(top = 91.dp, bottom = 90.dp) // space for both bars
                .verticalScroll(rememberScrollState())
        ) {

            Column(modifier = Modifier.padding(horizontal = 20.dp)) {

                SearchBar(
                    query = searchQuery,
                    onQueryChange = onSearchQueryChange,
                    onSearch = { onOpenSearch() },
                    onClick = { onOpenSearch()
                    }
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
                            title = "Staff rooms",
                            icon = R.drawable.ic_staffroom,
                            bgColor = Color(0xFF006FEE),
                            subtitle = "Explore play areas"
                        ) {}

                        FeatureCard(
                            title = "Lecture halls",
                            icon = R.drawable.ic_classroom,
                            bgColor = Color(0xFF00C951),
                            subtitle = "Find out what's new"
                        ) {}
                    }

                    Row(
                        modifier = Modifier.fillMaxWidth(),
                        horizontalArrangement = Arrangement.SpaceBetween
                    ) {
                        FeatureCard(
                            title = "Meeting rooms",
                            icon = R.drawable.ic_meetingroom,
                            bgColor = Color(0xFFF0B100),
                            subtitle = "Track your classrooms"
                        ) {}

                        FeatureCard(
                            title = "Parking",
                            icon = R.drawable.ic_parking,
                            bgColor = Color(0xFFFB2C36),
                            subtitle = "Expand your knowledge"
                        ) {}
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
                    ) {}

                    ShortcutCard(
                        title = "Cafeteria",
                        icon = R.drawable.ic_cafe,
                        bgColor = Color(0xFFFFEDD4)
                    ) {}

                    ShortcutCard(
                        title = "Washroom",
                        icon = R.drawable.ic_washrooms,
                        bgColor = Color(0xFFCEFAFE)
                    ) {}
                }

                Spacer(modifier = Modifier.height(20.dp))

                ShortcutCard(
                    title = "Emergency",
                    icon = R.drawable.ic_emergency,
                    bgColor = Color(0xFFFFE2E2)
                ) {}

                Spacer(modifier = Modifier.height(150.dp))
            }
        }

        // ===================== BOTTOM NAV BAR =====================
        Box(modifier = Modifier.align(Alignment.BottomCenter)) {
            BottomNavBar(
                selectedTab = "home",
                onTabSelected = onTabChange
            )
        }
    }
}