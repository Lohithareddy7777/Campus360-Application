package com.example.campus360.screens

import androidx.compose.foundation.Image
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.campus360.R

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun WifiScreen(
    onBack: () -> Unit
) {
    Scaffold(
        topBar = {
            TopAppBar(
                title = { Text("Campus WiFi") },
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

        Column(
            modifier = Modifier
                .fillMaxSize()
                .padding(padding)
                .verticalScroll(rememberScrollState())
        ) {

            // Optional header image (replace with WiFi illustration)
            Image(
                painter = painterResource(id = R.drawable.campus_main_map),
                contentDescription = "WiFi Banner",
                modifier = Modifier
                    .fillMaxWidth()
                    .height(220.dp),
                contentScale = ContentScale.Crop
            )

            Spacer(modifier = Modifier.height(20.dp))

            Column(
                modifier = Modifier.padding(horizontal = 20.dp),
                horizontalAlignment = Alignment.Start
            ) {

                Text(
                    text = "How to Connect to Campus WiFi",
                    fontSize = 22.sp,
                    style = MaterialTheme.typography.headlineSmall
                )

                Spacer(modifier = Modifier.height(16.dp))

                Text(
                    text =
                        """
                        Connecting to the campus WiFi is simple. Follow these steps:

                        1. Open your phone or laptop WiFi settings.
                        2. Select the network *BTH-Student* or *BTH-Guest*.
                        3. When prompted, enter your *BTH username and password*.
                        4. Accept the network certificate if asked.
                        5. Once connected, you will have access to campus internet services.

                        ⚠ If the login page does not appear:
                        • Turn WiFi off and on again  
                        • Forget the network and reconnect  
                        • Try opening a browser manually

                        For help, visit the IT Help Desk inside the library building.
                        """.trimIndent(),
                    fontSize = 16.sp,
                    lineHeight = 22.sp
                )

                Spacer(modifier = Modifier.height(40.dp))
            }
        }
    }
}
