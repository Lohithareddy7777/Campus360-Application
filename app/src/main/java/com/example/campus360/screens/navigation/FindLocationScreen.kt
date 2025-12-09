package com.example.campus360.screens.navigation

import androidx.compose.foundation.layout.*
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import com.example.campus360.model.LocationItem

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun FindLocationScreen(
    destination: LocationItem,
    onBack: () -> Unit,
    onScanQr: () -> Unit,
    onSelectManual: () -> Unit
) {
    Scaffold(
        topBar = {
            TopAppBar(
                title = { Text("Find Your Location\nTo: ${destination.title}") },
                navigationIcon = {
                    IconButton(onClick = onBack) {
                        Icon(
                            painter = androidx.compose.ui.res.painterResource(id = com.example.campus360.R.drawable.ic_back),
                            contentDescription = "Back"
                        )
                    }
                }
            )
        }
    ) { padding ->
        Column(
            Modifier
                .fillMaxSize()
                .padding(padding)
                .padding(16.dp)
        ) {
            Row(Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                Button(
                    onClick = onScanQr,
                    modifier = Modifier.weight(1f)
                ) {
                    Text("Scan QR Code")
                }
                OutlinedButton(
                    onClick = onSelectManual,
                    modifier = Modifier.weight(1f)
                ) {
                    Text("Select Manually")
                }
            }

            Spacer(Modifier.height(24.dp))

            Card(
                modifier = Modifier
                    .fillMaxWidth()
                    .height(260.dp)
            ) {
                Box(Modifier.fillMaxSize(), contentAlignment = androidx.compose.ui.Alignment.Center) {
                    Text("QR Frame Placeholder")
                }
            }
        }
    }
}