package com.example.campus360.data

object CurrentLocationManager {
    private var currentNodeId: String? = null

    fun set(nodeId: String) {
        currentNodeId = nodeId
    }

    fun getOrNull(): String? = currentNodeId

    fun require(): String =
        currentNodeId ?: error("Current location not set. Please scan a QR code.")
}