package com.example.campus360

import com.example.campus360.data.LocationDatabase
import com.example.campus360.model.DirectionStep
import org.junit.Assert.*
import org.junit.Test

class LocationDatabaseTest {

    @Test
    fun getRoute_usesPredefinedRoute_whenMappingExists() {
        val destId = "J203"
        val startId = "Start-J"

        val route: List<DirectionStep> = LocationDatabase.getRoute(destId, startId)

        assertTrue("Predefined route should not be empty", route.isNotEmpty())
        assertTrue("Predefined route should contain more than one step", route.size >= 2)

        val last = route.last()

        assertTrue(
            "Last step must mention room J203",
            last.instruction.contains("J203", ignoreCase = true)
        )
    }

    @Test
    fun getCampusPoisForMode_onlyReturnsLocationsWithPoiAndMode() {
        val mode = "Student"

        val pois = LocationDatabase.getCampusPoisForMode(mode)

        assertTrue("Expected at least one POI for mode $mode", pois.isNotEmpty())

        pois.forEach { poi ->
            assertNotNull("poiX must not be null", poi.poiX)
            assertNotNull("poiY must not be null", poi.poiY)
            assertTrue("POI must be available for $mode mode", poi.modes.contains(mode))
        }
    }
}
