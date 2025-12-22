package com.example.campus360.data

object LocationValidator {
    fun isValidGraphNode(nodeId: String): Boolean {
        return GraphDatabase.getNode(nodeId) != null
    }
}