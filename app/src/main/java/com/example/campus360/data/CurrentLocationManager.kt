package com.example.campus360.data

object CurrentLocationManager {
    private var currentNodeId: String? = null

    fun set(nodeId: String) {
        currentNodeId = nodeId
    }
}