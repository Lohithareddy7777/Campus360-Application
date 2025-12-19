package com.example.campus360.screens

import androidx.compose.foundation.layout.*
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.unit.dp
import com.example.campus360.R
import com.example.campus360.model.LocationItemModel

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun FindLocationScreen(
    destination: LocationItemModel,
    onBack: () -> Unit,
    onScanQr: () -> Unit,
    onSelectManual: () -> Unit
) {
    Scaffold(
        topBar = {
            TopAppBar(
                title = { Text("Find Your Location\nTo: ${destination.name}") },
                navigationIcon = {
                    IconButton(onClick = onBack) {
                        Icon(
                            painter = painterResource(id = R.drawable.ic_back),
                            contentDescription = "Back",
                            modifier = Modifier
                                .size(30.dp)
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
                    modifier = Modifier.weight(1f),
                    colors = ButtonDefaults.buttonColors(containerColor = Color(0xFF2979FF))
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
                Box(Modifier.fillMaxSize(), contentAlignment = Alignment.Center) {
                    Text("QR Frame Placeholder")
                }
            }
        }
    }
}