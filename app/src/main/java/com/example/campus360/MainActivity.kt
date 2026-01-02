package com.example.campus360

import android.content.Intent
import android.os.Bundle
import android.widget.Toast
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.result.contract.ActivityResultContracts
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

    // Holds the latest scanned start node ID
    private val scannedStartIdState = mutableStateOf<String?>(null)

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        // -------- REGISTER RESULT LISTENER (Recommended API) --------
        val qrLauncher = registerForActivityResult(
            ActivityResultContracts.StartActivityForResult()
        ) { result ->
            if (result.resultCode == RESULT_OK) {
                val nodeId = result.data
                    ?.getStringExtra(QRScannerActivity.EXTRA_QR_RESULT)
                    ?.trim()

                if (nodeId.isNullOrBlank()) return@registerForActivityResult

                if (!LocationValidator.isValidGraphNode(nodeId)) {
                    Toast.makeText(
                        this,
                        "Invalid QR (unknown node): $nodeId",
                        Toast.LENGTH_LONG
                    ).show()
                    return@registerForActivityResult
                }

                // Store globally
                CurrentLocationManager.set(nodeId)

                // Trigger compose navigation
                scannedStartIdState.value = nodeId

                Toast.makeText(
                    this,
                    "Current location set: $nodeId",
                    Toast.LENGTH_SHORT
                ).show()
            }
        }

        // ----------------- COMPOSE UI -----------------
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

                            // PASS SCANNED START NODE
                            scannedStartId = scannedStartIdState.value,

                            onConsumedScannedStartId = {
                                scannedStartIdState.value = null
                            },

                            // OPEN SCANNER
                            onLaunchQrScanner = {
                                qrLauncher.launch(
                                    Intent(this, QRScannerActivity::class.java)
                                )
                            }
                        )
                    }
                }
            }
        }
    }
}