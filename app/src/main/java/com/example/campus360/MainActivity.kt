package com.example.campus360

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.compose.material3.Text
import androidx.compose.runtime.*
import androidx.compose.ui.tooling.preview.Preview
import com.example.campus360.screens.GuestHomeScreen
import com.example.campus360.screens.SplashScreen
import com.example.campus360.screens.ModeSelectionScreen
import com.example.campus360.screens.StaffHomeScreen
import com.example.campus360.screens.StudentHomeScreen
import com.example.campus360.ui.theme.Campus360Theme
import kotlinx.coroutines.delay

class MainActivity : ComponentActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        setContent {
            Campus360Theme {

                var showSplash by remember { mutableStateOf(true) }
                var selectedMode by remember { mutableStateOf<String?>(null) }

                // Show splash for 3 seconds
                LaunchedEffect(Unit) {
                    delay(3000)
                    showSplash = false
                }

                when {
                    showSplash -> SplashScreen()

                    selectedMode == null -> ModeSelectionScreen { mode ->
                        selectedMode = mode
                    }

                    selectedMode == "Student" -> StudentHomeScreen { newMode ->
                        selectedMode = newMode
                    }

                    selectedMode == "Staff" -> StaffHomeScreen { newMode ->
                        selectedMode = newMode
                    }
                    selectedMode == "Guest" -> GuestHomeScreen { newMode ->
                        selectedMode = newMode
                    }
                }
            }
        }
    }
}