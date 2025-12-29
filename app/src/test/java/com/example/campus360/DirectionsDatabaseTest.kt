package com.example.campus360

import com.example.campus360.data.DirectionsDatabase
import com.example.campus360.data.GraphDatabase
import com.example.campus360.model.DirectionStep
import org.junit.Assert.*
import org.junit.Test

class DirectionsDatabaseTest {
    @Test
    fun shortestRouteSteps_sameStartAndDestination_returnsEmptyList() {
        val nodeId = "Start-J"
        val steps: List<DirectionStep> =
            DirectionsDatabase.getShortestRouteSteps(startId = nodeId, destId = nodeId)
        assertTrue(steps.isEmpty())
    }
}
