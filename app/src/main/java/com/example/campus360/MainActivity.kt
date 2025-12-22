package com.example.campus360

import android.app.Activity
import android.content.Intent
import android.os.Bundle
import android.widget.Toast
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.compose.runtime.*
import androidx.compose.runtime.saveable.rememberSaveable
import com.example.campus360.data.CurrentLocationManager
import com.example.campus360.data.LocationValidator
import com.example.campus360.data.PreferenceManager
import com.example.campus360.navigation.AppNavigation
import com.example.campus360.qr.QRScannerActivity
import com.example.campus360.ui.theme.Campus360Theme
import kotlinx.coroutines.delay

class MainActivity : ComponentActivity() {

    companion object {
        const val REQ_SCAN_QR = 200
    }

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        setContent {
            Campus360Theme {
                var showSplash by rememberSaveable { mutableStateOf(true) }
                var selectedMode by rememberSaveable {
                    mutableStateOf(PreferenceManager.getMode(this))
                }
                var favouriteIds by rememberSaveable { mutableStateOf(listOf<String>()) }

                LaunchedEffect(Unit) {
                    delay(3000)
                    showSplash = false
                }

                when {
                    showSplash -> {
                        com.example.campus360.screens.SplashScreen()
                    }

                    selectedMode == null -> {
                        com.example.campus360.screens.ModeSelectionScreen { mode ->
                            selectedMode = mode
                            PreferenceManager.saveMode(this, mode)
                        }
                    }

                    else -> {
                        AppNavigation(
                            mode = selectedMode!!,
                            onModeChange = { newMode ->
                                selectedMode = newMode
                                PreferenceManager.saveMode(this, newMode)
                            },
                            favouriteIds = favouriteIds,
                            onToggleFavourite = { id ->
                                favouriteIds =
                                    if (favouriteIds.contains(id)) favouriteIds - id
                                    else favouriteIds + id
                            },
                            // ✅ NEW: pass a QR launcher callback down to navigation/screens
                            onLaunchQrScanner = {
                                startActivityForResult(
                                    Intent(this, QRScannerActivity::class.java),
                                    REQ_SCAN_QR
                                )
                            }
                        )
                    }
                }
            }
        }
    }

    override fun onActivityResult(requestCode: Int, resultCode: Int, data: Intent?) {
        super.onActivityResult(requestCode, resultCode, data)

        if (requestCode == REQ_SCAN_QR && resultCode == Activity.RESULT_OK) {
            val nodeId = data?.getStringExtra(QRScannerActivity.EXTRA_QR_RESULT)?.trim()
            if (nodeId.isNullOrBlank()) return

            // ✅ Validate: nodeId must exist in GraphDatabase
            if (!LocationValidator.isValidGraphNode(nodeId)) {
                Toast.makeText(this, "Invalid QR (unknown node): $nodeId", Toast.LENGTH_LONG).show()
                return
            }

            // ✅ Store current location for navigation
            CurrentLocationManager.set(nodeId)
            Toast.makeText(this, "Current location set: $nodeId", Toast.LENGTH_SHORT).show()
        }
    }
}