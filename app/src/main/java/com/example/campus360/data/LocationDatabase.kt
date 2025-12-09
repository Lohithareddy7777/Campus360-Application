package com.example.campus360.data

import com.example.campus360.model.LocationItem
import com.example.campus360.model.StartingPoint
import com.example.campus360.model.DirectionStep

object LocationDatabase {

    // demo locations, extend as you need
    val locations = listOf(
        LocationItem(
            id = "J203",
            title = "J203",
            block = "Building J",
            floor = "2nd Floor",
            category = "Lecture Hall",
            description = "Large lecture hall with 120 seats, equipped with modern AV systems and projector."
        ),
        LocationItem(
            id = "LIB_MAIN",
            title = "Library Information Desk",
            block = "Building A",
            floor = "1st Floor",
            category = "Library"
        ),
        LocationItem(
            id = "SPORTS_GROUND",
            title = "Sports Ground",
            block = "Outdoor",
            floor = "Ground",
            category = "Sports"
        ),
        LocationItem(
            id = "CAFE_MAIN",
            title = "Main Cafeteria",
            block = "Building G",
            floor = "Ground Floor",
            category = "Cafeteria"
        ),
        LocationItem(
            id = "EMERGENCY_EXIT_EAST",
            title = "Emergency Exit - East Wing",
            block = "Building J",
            floor = "1st Floor",
            category = "Emergency"
        )
        // add more…
    )

    val startingPoints = listOf(
        StartingPoint(
            id = "START_MAIN_ENTRANCE_J",
            title = "Main Entrance - Building J",
            subtitle = "Common starting point"
        ),
        StartingPoint(
            id = "START_LIBRARY_DESK",
            title = "Library Information Desk",
            subtitle = "Common starting point"
        ),
        StartingPoint(
            id = "START_CAFE",
            title = "Cafeteria Area",
            subtitle = "Common starting point"
        )
    )

    // very simple "routes" for demo – key = destId + startId
    private val routes: Map<String, List<DirectionStep>> = mapOf(
        "J203|START_MAIN_ENTRANCE_J" to listOf(
            DirectionStep("Starting from Main Entrance - Building J", "0m"),
            DirectionStep("Walk straight down the corridor", "20m"),
            DirectionStep("Turn right near the stairs", "15m"),
            DirectionStep("Reach J203", "45m total")
        )
    )

    fun getRoute(destId: String, startId: String): List<DirectionStep> {
        return routes["$destId|$startId"]
            ?: listOf(DirectionStep("Walk to your destination", "–"))
    }
}
