package com.example.campus360.data

import com.example.campus360.model.DirectionStep
import com.example.campus360.model.LocationItemModel
import com.example.campus360.model.LocationType
import com.example.campus360.model.StartingPoint

object LocationDatabase {
    val locations = listOf(

        LocationItemModel(
            id = "BLOCK_A",
            name = "Block A",
            block = "A",
            floor = "Ground",
            category = "Block",
            type = LocationType.BLOCK,
            modes = listOf("Student", "Staff", "Guest"),
            poiX = 104,
            poiY = 397
        ),

        LocationItemModel(
            id = "BLOCK_J",
            name = "Block J",
            block = "J",
            floor = "Ground",
            category = "Block",
            type = LocationType.BLOCK,
            modes = listOf("Student", "Staff", "Guest"),
            poiX = 88,
            poiY = 252
        ),

        LocationItemModel(
            id = "BLOCK_H",
            name = "Block H",
            block = "H",
            floor = "Ground",
            category = "Block",
            type = LocationType.BLOCK,
            modes = listOf("Student", "Staff", "Guest"),
            poiX = 146,
            poiY = 346
        ),
        LocationItemModel(
            id = "BLOCK_G",
            name = "Block G",
            block = "G",
            floor = "Ground",
            category = "Block",
            type = LocationType.BLOCK,
            modes = listOf("Student", "Staff", "Guest"),
            poiX = 202,
            poiY = 418
        ),

        LocationItemModel(
            id = "BLOCK_C",
            name = "Block C",
            block = "C",
            floor = "Ground",
            category = "Block",
            type = LocationType.BLOCK,
            modes = listOf("Student", "Staff", "Guest"),
            poiX = 303,
            poiY = 528
        ),

        LocationItemModel(
            id = "BLOCK_D",
            name = "Block ",
            block = "D",
            floor = "Ground",
            category = "Block",
            type = LocationType.BLOCK,
            modes = listOf("Student", "Staff", "Guest"),
            poiX = 312,
            poiY = 450
        ),

        LocationItemModel(
            id = "LIB_MAIN",
            name = "Library Information Desk",
            block = "Building A",
            floor = "1st Floor",
            category = "Library",
            type = LocationType.LOCATION,
            modes = listOf("Student", "Guest"),
            poiX = 120,
            poiY = 210
        ),

        LocationItemModel(
            id = "CAFETERIA_MAIN",
            name = "Main Cafeteria",
            block = "Building G",
            floor = "Ground Floor",
            category = "Cafeteria",
            type = LocationType.LOCATION,
            modes = listOf("Student", "Staff", "Guest"),
            poiX = 140,
            poiY = 280
        ),

        LocationItemModel(
            id = "SPORTS_GROUND",
            name = "Sports Ground",
            block = "Outdoor",
            floor = "Ground",
            category = "Sports",
            type = LocationType.LOCATION,
            modes = listOf("Student"),
            poiX = 200,
            poiY = 330
        ),


        LocationItemModel(
            id = "EMERGENCY_EXIT_EAST",
            name = "Emergency Exit - East Wing",
            block = "Building J",
            floor = "1st Floor",
            category = "Emergency",
            type = LocationType.LOCATION,
            modes = listOf("Student", "Staff", "Guest"),
            poiX = 105,
            poiY = 180
        ),


        LocationItemModel(
            id = "STAFF_OFFICE_J2",
            name = "Staff Office J-201",
            block = "Building J",
            floor = "2nd Floor",
            category = "Staff Office",
            type = LocationType.LOCATION,
            modes = listOf("Staff"),
            poiX = 155,
            poiY = 185
        ),

        LocationItemModel(
            id = "J203",
            name = "J203",
            block = "Building J",
            floor = "2nd Floor",
            category = "Lecture Hall"
        )

    )


    val startingPoints = listOf(
        StartingPoint(
            id = "START_MAIN_ENTRANCE_J",
            name = "Main Entrance - Building J",
            block = "J",
            floor = "0"
        ),
        StartingPoint(
            id = "START_LIBRARY_DESK",
            name = "Library Information Desk",
            block = "A",
            floor = "1"
        ),
        StartingPoint(
            id = "START_CAFE",
            name = "Cafeteria Area",
            block = "G",
            floor = "0"
        )
    )


    private val routes: Map<String, List<DirectionStep>> = mapOf(
        "J203|START_MAIN_ENTRANCE_J" to listOf(
            DirectionStep("Starting from Main Entrance - Building J", "0m", block = "J", floor = 0),
            DirectionStep("Walk straight down the corridor", "20m", block = "J", floor = 0),
            DirectionStep("Go up to the 2nd floor", "10m", block = "J", floor = 2),
            DirectionStep("Continue along the corridor and reach J203", "15m", block = "J", floor = 2)
        )
    )

    fun getRoute(destId: String, startId: String): List<DirectionStep> {

        routes["$destId|$startId"]?.let { return it }


        val graphSteps = DirectionsDatabase.getShortestRouteSteps(
            startId = startId,
            destId = destId
        )
        if (graphSteps.isNotEmpty()) return graphSteps


        return listOf(DirectionStep("Walk to your destination", "–"))
    }

    fun getCampusPoisForMode(mode: String): List<LocationItemModel> {
        return locations.filter { it.poiX != null && it.poiY != null && it.modes.contains(mode) }
    }


    fun getByCategory(category: String): List<LocationItemModel> {
        return locations.filter { it.category == category }
    }

    fun getById(id: String): LocationItemModel? {
        return locations.find { it.id == id }
    }
}
