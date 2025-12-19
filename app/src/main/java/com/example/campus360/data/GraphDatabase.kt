package com.example.campus360.data

import com.example.campus360.model.GraphEdge
import com.example.campus360.model.GraphNode

object GraphDatabase {

    // -------------------- NODES --------------------

    val nodes: List<GraphNode> = listOf(

        GraphNode(id = "START_MAIN_ENTRANCE_J", block = "J", floor = 0),
        GraphNode(id = "START_LIBRARY_DESK",    block = "A", floor = 1),
        GraphNode(id = "START_CAFE",            block = "G", floor = 0),

        GraphNode(id = "J203",           block = "J", floor = 2),
        GraphNode(id = "LIB_MAIN",       block = "A", floor = 1),
        GraphNode(id = "CAFETERIA_MAIN", block = "G", floor = 0)
    )


    val edges: List<GraphEdge> = listOf(
        GraphEdge(from = "START_MAIN_ENTRANCE_J", to = "J203", distance = 45),
        GraphEdge(from = "J203",                  to = "START_MAIN_ENTRANCE_J", distance = 45),


        GraphEdge(from = "START_LIBRARY_DESK",    to = "LIB_MAIN", distance = 2),
        GraphEdge(from = "LIB_MAIN",              to = "START_LIBRARY_DESK", distance = 2),


        GraphEdge(from = "START_CAFE",            to = "CAFETERIA_MAIN", distance = 2),
        GraphEdge(from = "CAFETERIA_MAIN",        to = "START_CAFE", distance = 2),


        GraphEdge(from = "START_MAIN_ENTRANCE_J", to = "LIB_MAIN",       distance = 60),
        GraphEdge(from = "LIB_MAIN",              to = "START_MAIN_ENTRANCE_J", distance = 60),

        GraphEdge(from = "START_MAIN_ENTRANCE_J", to = "CAFETERIA_MAIN", distance = 40),
        GraphEdge(from = "CAFETERIA_MAIN",        to = "START_MAIN_ENTRANCE_J", distance = 40),

        GraphEdge(from = "LIB_MAIN",              to = "CAFETERIA_MAIN", distance = 30),
        GraphEdge(from = "CAFETERIA_MAIN",        to = "LIB_MAIN",       distance = 30)

    )

    private val adjacency: Map<String, List<GraphEdge>> by lazy {
        edges.groupBy { it.from }
    }

    fun getNode(id: String): GraphNode? =
        nodes.find { it.id == id }

    fun getOutgoingEdges(nodeId: String): List<GraphEdge> =
        adjacency[nodeId] ?: emptyList()

    fun getEdge(from: String, to: String): GraphEdge? =
        edges.firstOrNull { it.from == from && it.to == to }
}
