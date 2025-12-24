package com.example.campus360.model

enum class EdgeType {
    CORRIDOR,
    STAIRS,
    ELEVATOR,
    CONNECTOR,
    PATH
}

data class GraphEdge(
    val from: String,
    val to: String,
    val distance: Int,
    val type: EdgeType
)