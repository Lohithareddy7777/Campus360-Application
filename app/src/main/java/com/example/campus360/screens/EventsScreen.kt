package com.example.campus360.screens

import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Modifier
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.unit.dp
import com.example.campus360.R
import com.example.campus360.components.EventCard

data class CampusEvent(
    val id: String,
    val title: String,
    val date: String,
    val venue: String
)

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun EventsScreen(
    onBack: () -> Unit
) {
    // Temporary dummy event list (will be replaced with local database later)
    val events = listOf(
        CampusEvent(
            id = "1",
            title = "Introduction Day",
            date = "25 August 2025",
            venue = "Main Auditorium"
        ),
        CampusEvent(
            id = "2",
            title = "Student Welcome Fair",
            date = "28 August 2025",
            venue = "BTH Courtyard"
        ),
        CampusEvent(
            id = "3",
            title = "Innovation Hackathon",
            date = "10 September 2025",
            venue = "C-Block Computer Labs"
        )
    )

    Scaffold(
        topBar = {
            TopAppBar(
                title = { Text("Campus Events") },
                navigationIcon = {
                    IconButton(onClick = onBack) {
                        Icon(
                            painter = painterResource(id = R.drawable.ic_back),
                            contentDescription = "Back"
                        )
                    }
                }
            )
        }
    ) { padding ->

        LazyColumn(
            modifier = Modifier
                .fillMaxSize()
                .padding(padding)
                .padding(horizontal = 20.dp)
        ) {
            items(events) { event ->
                EventCard(
                    title = event.title,
                    date = event.date,
                    venue = event.venue
                )
            }

            item { Spacer(modifier = Modifier.height(40.dp)) }
        }
    }
}
