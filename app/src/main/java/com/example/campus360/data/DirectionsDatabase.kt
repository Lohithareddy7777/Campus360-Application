package com.example.campus360.data

import com.example.campus360.model.DirectionStep
import com.example.campus360.model.EdgeType
import com.example.campus360.model.GraphEdge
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
            val entry = queue.poll() ?: continue
            val current = entry.first
            val currentDist = entry.second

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

        val path = mutableListOf<String>()
        var current: String? = destId
        while (current != null) {
            path += current
            current = prev[current]
        }
        path.reverse()
        return path
    }
    fun getOptimizedMultiStopPath(
        startId: String,
        stops: List<String>
    ): List<String> {

        if (stops.isEmpty()) return listOf(startId)

        // Generate all permutations of stops
        val permutations = stops.permutations()

        var bestPath: List<String> = emptyList()
        var bestDistance = Int.MAX_VALUE

        for (order in permutations) {

            var totalPath = mutableListOf<String>()
            var totalDistance = 0

            var current = startId

            for (next in order) {
                val segment = getShortestPath(current, next)

                if (segment.isEmpty()) {
                    totalDistance = Int.MAX_VALUE
                    break
                }

                // add first segment completely
                if (totalPath.isEmpty()) {
                    totalPath.addAll(segment)
                } else {
                    // avoid repeating node
                    totalPath.addAll(segment.drop(1))
                }

                // compute distance
                totalDistance += segmentDistance(segment)

                current = next
            }

            if (totalDistance < bestDistance) {
                bestDistance = totalDistance
                bestPath = totalPath
            }
        }

        return bestPath
    }

    fun getShortestRouteSteps(startId: String, destId: String): List<DirectionStep> {
        val path = getShortestPath(startId, destId)
        if (path.size < 2) return emptyList()

        // Convert path → edges
        val pathEdges: List<GraphEdge> = path.zipWithNext { from, to ->
            GraphDatabase.getEdge(from, to)
        }.filterNotNull()

        if (pathEdges.isEmpty()) return emptyList()


        val groups = mutableListOf<MutableList<GraphEdge>>()
        var currentGroup = mutableListOf<GraphEdge>()
        currentGroup.add(pathEdges.first())

        for (i in 1 until pathEdges.size) {
            val prev = pathEdges[i - 1]
            val curr = pathEdges[i]

            val prevToNode = GraphDatabase.getNode(prev.to)
            val currToNode = GraphDatabase.getNode(curr.to)

            val sameType = prev.type == curr.type
            val sameFloor = prevToNode?.floor == currToNode?.floor
            val sameBlock = prevToNode?.block == currToNode?.block

            if (sameType && sameFloor && sameBlock) {
                currentGroup.add(curr)
            } else {
                groups.add(currentGroup)
                currentGroup = mutableListOf(curr)
            }
        }
        groups.add(currentGroup)
        return groups.map { buildMergedStep(it) }
    }

    private fun buildMergedStep(edges: List<GraphEdge>): DirectionStep {
        val first = edges.first()
        val last = edges.last()

        val fromNode = GraphDatabase.getNode(first.from)
        val toNode = GraphDatabase.getNode(last.to)

        val totalDistance = edges.sumOf { it.distance }
        val distanceText = if (totalDistance > 0) "${totalDistance}m" else "–"

        val instruction = when (first.type) {
            EdgeType.CORRIDOR -> {
                // For corridor groups, avoid listing room ids
                if (fromNode != null && toNode != null && fromNode.floor == toNode.floor) {
                    "Continue along the corridor for $distanceText."
                } else {
                    "Continue straight for $distanceText."
                }
            }

            EdgeType.STAIRS -> {
                val toFloor = toNode?.floor
                if (toFloor != null) "Go to floor $toFloor using the stairs."
                else "Use the stairs."
            }

            EdgeType.ELEVATOR -> {
                val toFloor = toNode?.floor
                if (toFloor != null) "Take the elevator to floor $toFloor."
                else "Take the elevator."
            }

            EdgeType.CONNECTOR -> {
                "Proceed towards ${prettyName(last.to)}."
            }

            EdgeType.PATH -> {
                "Walk down the path towards ${prettyName(last.to)}."
            }
        }

        val isOutdoor = toNode?.block == "Outdoor"
        val stepBlock = if (isOutdoor) null else toNode?.block
        val stepFloor = if (isOutdoor) null else toNode?.floor

        return DirectionStep(
            instruction = instruction,
            distanceText = distanceText,
            block = stepBlock,
            floor = stepFloor
        )
    }
    private fun prettyName(nodeId: String): String {
        val loc = LocationDatabase.locations.firstOrNull { it.id == nodeId }
        if (loc != null) return loc.name

        return nodeId
    }
    private fun segmentDistance(path: List<String>): Int {
        var sum = 0
        for (i in 0 until path.size - 1) {
            val edge = GraphDatabase.getEdge(path[i], path[i + 1])
            sum += edge?.distance ?: 9999
        }
        return sum
    }
    private fun <T> List<T>.permutations(): List<List<T>> {
        if (size <= 1) return listOf(this)

        val perms = mutableListOf<List<T>>()

        val element = first()
        val rest = drop(1).permutations()

        for (perm in rest) {
            for (i in 0..perm.size) {
                val newPerm = perm.toMutableList()
                newPerm.add(i, element)
                perms.add(newPerm)
            }
        }
        return perms
    }

}