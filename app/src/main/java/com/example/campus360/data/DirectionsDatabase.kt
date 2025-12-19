package com.example.campus360.data

import com.example.campus360.model.DirectionStep
import java.util.PriorityQueue

object DirectionsDatabase {

    fun getShortestPath(startId: String, destId: String): List<String> {
        if (startId == destId) return listOf(startId)

        val allNodeIds = GraphDatabase.nodes.map { it.id }.toSet()
        if (!allNodeIds.contains(startId) || !allNodeIds.contains(destId)) {
            return emptyList()
        }

        val dist = mutableMapOf<String, Int>()
        val prev = mutableMapOf<String, String?>()
        val visited = mutableSetOf<String>()
        val queue = PriorityQueue<Pair<String, Int>>(compareBy { it.second })

        // Initialize distances
        for (id in allNodeIds) {
            dist[id] = if (id == startId) 0 else Int.MAX_VALUE
            prev[id] = null
        }
        queue.add(startId to 0)

        while (queue.isNotEmpty()) {
            val (current, currentDist) = queue.poll()
            if (!visited.add(current)) continue
            if (current == destId) break

            val neighbours = GraphDatabase.getOutgoingEdges(current)
            for (edge in neighbours) {
                if (edge.distance < 0) continue

                val newDist = if (currentDist == Int.MAX_VALUE) {
                    Int.MAX_VALUE
                } else {
                    currentDist + edge.distance
                }

                val oldDist = dist[edge.to] ?: Int.MAX_VALUE
                if (newDist < oldDist) {
                    dist[edge.to] = newDist
                    prev[edge.to] = current
                    queue.add(edge.to to newDist)
                }
            }
        }

        if (dist[destId] == null || dist[destId] == Int.MAX_VALUE) {
            return emptyList()
        }

        // Reconstruct path dest → start
        val path = mutableListOf<String>()
        var current: String? = destId
        while (current != null) {
            path += current
            current = prev[current]
        }
        path.reverse()
        return path
    }

    fun getShortestRouteSteps(startId: String, destId: String): List<DirectionStep> {
        val path = getShortestPath(startId, destId)
        if (path.size < 2) return emptyList()

        val steps = mutableListOf<DirectionStep>()

        for (i in 0 until path.size - 1) {
            val fromId = path[i]
            val toId = path[i + 1]

            val edge = GraphDatabase.getEdge(fromId, toId) ?: continue
            val fromNode = GraphDatabase.getNode(fromId)
            val toNode = GraphDatabase.getNode(toId)

            val instruction = buildInstruction(fromNodeId = fromId, toNodeId = toId, fromNode = fromNode, toNode = toNode)
            val distanceText = if (edge.distance > 0) "${edge.distance}m" else "–"

            steps += DirectionStep(
                instruction = instruction,
                distanceText = distanceText,
                block = toNode?.block,
                floor = toNode?.floor
            )
        }

        return steps
    }

    private fun buildInstruction(
        fromNodeId: String,
        toNodeId: String,
        fromNode: com.example.campus360.model.GraphNode?,
        toNode: com.example.campus360.model.GraphNode?
    ): String {
        val fromName = prettyName(fromNodeId)
        val toName = prettyName(toNodeId)

        val fromFloor = fromNode?.floor
        val toFloor = toNode?.floor

        return if (fromFloor != null && toFloor != null && fromFloor != toFloor) {
            // Floor change
            "From $fromName, move to floor $toFloor in block ${toNode?.block} and continue towards $toName."
        } else if (fromNodeId.startsWith("START_")) {
            "Start at $fromName and walk towards $toName."
        } else {
            "Walk from $fromName to $toName."
        }
    }

    private fun prettyName(nodeId: String): String =
        nodeDisplayNames[nodeId] ?: nodeId

    // Human-readable labels for node ids (extend as you add nodes).
    private val nodeDisplayNames: Map<String, String> = mapOf(
        "START_MAIN_ENTRANCE_J" to "Main Entrance (Building J)",
        "START_LIBRARY_DESK"    to "Library information desk",
        "START_CAFE"            to "Cafeteria area",
        "J203"                  to "room J203",
        "LIB_MAIN"              to "the library",
        "CAFETERIA_MAIN"        to "the main cafeteria"
    )
}
