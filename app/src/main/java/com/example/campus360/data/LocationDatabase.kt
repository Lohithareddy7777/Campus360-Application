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
            poiX = 92,
            poiY = 232
        ),

        LocationItemModel(
            id = "BLOCK_H",
            name = "Block H",
            block = "H",
            floor = "Ground",
            category = "Block",
            type = LocationType.BLOCK,
            modes = listOf("Student", "Staff", "Guest"),
            poiX = 154,
            poiY = 328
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
            poiY = 395
        ),

        LocationItemModel(
            id = "BLOCK_C",
            name = "Block C",
            block = "C",
            floor = "Ground",
            category = "Block",
            type = LocationType.BLOCK,
            modes = listOf("Student", "Staff", "Guest"),
            poiX = 300,
            poiY = 515
        ),

        LocationItemModel(
            id = "BLOCK_D",
            name = "Block D",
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
            name = "Library",
            block = "H",
            floor = "1st Floor",
            category = "Library",
            type = LocationType.LOCATION,
            modes = listOf("Student", "Guest"),
            poiX = 129,
            poiY = 325
        ),

        LocationItemModel(
            id = "ID",
            name = "Information Desk",
            block = "H",
            floor = "Ground Floor",
            category = "Library"
        ),

        LocationItemModel(
            id = "CAFETERIA_MAIN",
            name = "Main Cafeteria",
            block = "J",
            floor = "Ground Floor",
            category = "Cafeteria",
            type = LocationType.LOCATION,
            modes = listOf("Student", "Staff", "Guest"),
            poiX = 82,
            poiY = 260
        ),

        LocationItemModel(
            id = "INDOOR_GROUND",
            name = "Indoor Sports Ground",
            block = "Outdoor",
            floor = "Ground",
            category = "Sports"
        ),

        LocationItemModel(
            id = "VOL_GROUND",
            name = "Volleyball Ground",
            block = "Outdoor",
            floor = "Ground",
            category = "Sports",
            type = LocationType.LOCATION,
            modes = listOf("Student"),
            poiX = 45,
            poiY = 300
        ),


        LocationItemModel(
            id = "EMERGENCY_EXIT_J1",
            name = "Emergency Exit - J1",
            block = "J",
            floor = "1st Floor",
            category = "Emergency"
        ),

        LocationItemModel(
            id = "EMERGENCY_EXIT_J2",
            name = "Emergency Exit - J2",
            block = "J",
            floor = "2nd Floor",
            category = "Emergency"
        ),

        LocationItemModel(
            id = "EMERGENCY_EXIT_J0",
            name = "Emergency Exit - J0",
            block = "J",
            floor = "Ground Floor",
            category = "Emergency"
        ),

        LocationItemModel(
            id = "EMERGENCY_EXIT_H1",
            name = "Emergency Exit - H1",
            block = "H",
            floor = "1st Floor",
            category = "Emergency"
        ),

        LocationItemModel(
            id = "EMERGENCY_EXIT_H2",
            name = "Emergency Exit - H2",
            block = "H",
            floor = "2nd Floor",
            category = "Emergency"
        ),

        LocationItemModel(
            id = "EMERGENCY_EXIT_H0",
            name = "Emergency Exit - H0",
            block = "H",
            floor = "Ground Floor",
            category = "Emergency"
        ),

        LocationItemModel(
            id = "EMERGENCY_EXIT_C1",
            name = "Emergency Exit - C1",
            block = "C",
            floor = "1st Floor",
            category = "Emergency"
        ),

        LocationItemModel(
            id = "EMERGENCY_EXIT_C2",
            name = "Emergency Exit - C2",
            block = "C",
            floor = "2nd Floor",
            category = "Emergency"
        ),

        LocationItemModel(
            id = "EMERGENCY_EXIT_C0",
            name = "Emergency Exit - C0",
            block = "C",
            floor = "Ground Floor",
            category = "Emergency"
        ),

        LocationItemModel(
            id = "EMERGENCY_EXIT_A1",
            name = "Emergency Exit - A1",
            block = "A",
            floor = "1st Floor",
            category = "Emergency"
        ),

        LocationItemModel(
            id = "EMERGENCY_EXIT_A0",
            name = "Emergency Exit - A0",
            block = "A",
            floor = "Ground Floor",
            category = "Emergency"
        ),

        LocationItemModel(
            id = "EMERGENCY_EXIT_D1",
            name = "Emergency Exit - D1",
            block = "D",
            floor = "1st Floor",
            category = "Emergency"
        ),

        LocationItemModel(
            id = "EMERGENCY_EXIT_D0",
            name = "Emergency Exit - D0",
            block = "D",
            floor = "Ground Floor",
            category = "Emergency"
        ),

        LocationItemModel(
            id = "EMERGENCY_EXIT_G1",
            name = "Emergency Exit - G1",
            block = "G",
            floor = "1st Floor",
            category = "Emergency"
        ),

        LocationItemModel(
            id = "EMERGENCY_EXIT_G0",
            name = "Emergency Exit - G0",
            block = "G",
            floor = "Ground Floor",
            category = "Emergency"
        ),

        LocationItemModel(
            id = "WASHROOM_G0",
            name = "Washroom - G0",
            block = "G",
            floor = "Ground Floor",
            category = "Washroom"
        ),
        LocationItemModel(
            id = "WASHROOM_G1",
            name = "Washroom - G1",
            block = "G",
            floor = "1st Floor",
            category = "Washroom"
        ),


        LocationItemModel(
            id = "WASHROOM_D0",
            name = "Washroom - D0",
            block = "D",
            floor = "Ground Floor",
            category = "Washroom"
        ),
        LocationItemModel(
            id = "WASHROOM_D1",
            name = "Washroom - D1",
            block = "D",
            floor = "1st Floor",
            category = "Washroom"
        ),


        LocationItemModel(
            id = "WASHROOM_A0",
            name = "Washroom - A0",
            block = "A",
            floor = "Ground Floor",
            category = "Washroom"
        ),

        LocationItemModel(
            id = "WASHROOM_C0",
            name = "Washroom - C0",
            block = "C",
            floor = "Ground Floor",
            category = "Washroom"
        ),
        LocationItemModel(
            id = "WASHROOM_C1",
            name = "Washroom - C1",
            block = "C",
            floor = "1st Floor",
            category = "Washroom"
        ),
        LocationItemModel(
            id = "WASHROOM_C2",
            name = "Washroom - C2",
            block = "C",
            floor = "2nd Floor",
            category = "Washroom"
        ),

        LocationItemModel(
            id = "WASHROOM_H0",
            name = "Washroom - H0",
            block = "H",
            floor = "Ground Floor",
            category = "Washroom"
        ),
        LocationItemModel(
            id = "WASHROOM_H1",
            name = "Washroom - H1",
            block = "H",
            floor = "1st Floor",
            category = "Washroom"
        ),

        LocationItemModel(
            id = "WASHROOM_J0",
            name = "Washroom - J0",
            block = "J",
            floor = "Ground Floor",
            category = "Washroom"
        ),
        LocationItemModel(
            id = "WASHROOM_J1",
            name = "Washroom - J1",
            block = "J",
            floor = "1st Floor",
            category = "Washroom"
        ),
        LocationItemModel(
            id = "WASHROOM_J2",
            name = "Washroom - J2",
            block = "J",
            floor = "2nd Floor",
            category = "Washroom"
        ),

        LocationItemModel(
            id = "SOG001",
            name = "Staff Office G001",
            block = "G",
            floor = "Ground Floor",
            category = "Staff Office"
        ),

        LocationItemModel(
            id = "SOG002",
            name = "Staff Office G002",
            block = "G",
            floor = "Ground Floor",
            category = "Staff Office"
        ),

        LocationItemModel(
            id = "SOG003",
            name = "Staff Office G003",
            block = "G",
            floor = "Ground Floor",
            category = "Staff Office"
        ),

        LocationItemModel(
            id = "SOG004",
            name = "Staff Office G004",
            block = "G",
            floor = "Ground Floor",
            category = "Staff Office"
        ),

        LocationItemModel(
            id = "SOG005",
            name = "Staff Office G005",
            block = "G",
            floor = "Ground Floor",
            category = "Staff Office"
        ),


        LocationItemModel(
            id = "SOG101",
            name = "Staff Office G101",
            block = "G",
            floor = "1st Floor",
            category = "Staff Office"
        ),

        LocationItemModel(
            id = "SOG102",
            name = "Staff Office G102",
            block = "G",
            floor = "1st Floor",
            category = "Staff Office"
        ),

        LocationItemModel(
            id = "SOG103",
            name = "Staff Office G103",
            block = "G",
            floor = "1st Floor",
            category = "Staff Office"
        ),

        LocationItemModel(
            id = "SOG104",
            name = "Staff Office G104",
            block = "G",
            floor = "1st Floor",
            category = "Staff Office"
        ),

        LocationItemModel(
            id = "SOG105",
            name = "Staff Office G105",
            block = "G",
            floor = "1st Floor",
            category = "Staff Office"
        ),


        LocationItemModel(
            id = "J101",
            name = "Class J101",
            block = "J",
            floor = "1st Floor",
            category = "Lecture Hall"
        ),

        LocationItemModel(
            id = "J102",
            name = "Class J102",
            block = "J",
            floor = "1st Floor",
            category = "Lecture Hall"
        ),

        LocationItemModel(
            id = "J103",
            name = "Class J103",
            block = "J",
            floor = "1st Floor",
            category = "Lecture Hall"
        ),

        LocationItemModel(
            id = "J104",
            name = "Class J104",
            block = "J",
            floor = "1st Floor",
            category = "Lecture Hall"
        ),

        LocationItemModel(
            id = "J105",
            name = "Class J105",
            block = "J",
            floor = "1st Floor",
            category = "Lecture Hall"
        ),

        LocationItemModel(
            id = "J106",
            name = "Class J106",
            block = "J",
            floor = "1st Floor",
            category = "Lecture Hall"
        ),

        LocationItemModel(
            id = "J107",
            name = "Class J107",
            block = "J",
            floor = "1st Floor",
            category = "Lecture Hall"
        ),

        LocationItemModel(
            id = "J108",
            name = "Class J108",
            block = "J",
            floor = "1st Floor",
            category = "Lecture Hall"
        ),

        LocationItemModel(
            id = "J109",
            name = "Class J109",
            block = "J",
            floor = "1st Floor",
            category = "Lecture Hall"
        ),

        LocationItemModel(
            id = "J110",
            name = "Class J110",
            block = "J",
            floor = "1st Floor",
            category = "Lecture Hall"
        ),


        LocationItemModel(
            id = "J201",
            name = "Class J201",
            block = "J",
            floor = "2nd Floor",
            category = "Lecture Hall"
        ),

        LocationItemModel(
            id = "J202",
            name = "Class J202",
            block = "J",
            floor = "2nd Floor",
            category = "Lecture Hall"
        ),

        LocationItemModel(
            id = "J203",
            name = "Class J203",
            block = "J",
            floor = "2nd Floor",
            category = "Lecture Hall"
        ),

        LocationItemModel(
            id = "J204",
            name = "Class J204",
            block = "J",
            floor = "2nd Floor",
            category = "Lecture Hall"
        ),

        LocationItemModel(
            id = "J205",
            name = "Class J205",
            block = "J",
            floor = "2nd Floor",
            category = "Lecture Hall"
        ),

        LocationItemModel(
            id = "J206",
            name = "Class J206",
            block = "J",
            floor = "2nd Floor",
            category = "Lecture Hall"
        ),

        LocationItemModel(
            id = "J207",
            name = "Class J207",
            block = "J",
            floor = "2nd Floor",
            category = "Lecture Hall"
        ),

        LocationItemModel(
            id = "J208",
            name = "Class J208",
            block = "J",
            floor = "2nd Floor",
            category = "Lecture Hall"
        ),

        LocationItemModel(
            id = "J209",
            name = "Class J209",
            block = "J",
            floor = "2nd Floor",
            category = "Lecture Hall"
        ),

        LocationItemModel(
            id = "J210",
            name = "Class J210",
            block = "J",
            floor = "2nd Floor",
            category = "Lecture Hall"
        ),

        LocationItemModel(
            id = "THESIS",
            name = "Thesis Area",
            block = "D",
            floor = "Ground Floor",
            category = "Thesis Area",
            type = LocationType.LOCATION,
            modes = listOf("Student"),
            poiX = 290,
            poiY = 405
        ),

        LocationItemModel(
            id = "LAB-D1",
            name = "Laboratory D101",
            block = "D",
            floor = "1st Floor",
            category = "Laboratory"
        ),

        LocationItemModel(
            id = "LAB-D2",
            name = "Laboratory D102",
            block = "D",
            floor = "1st Floor",
            category = "Laboratory"
        ),

        LocationItemModel(
            id = "RECEPTION",
            name = "Main Reception",
            block = "A",
            floor = "Ground Floor",
            category = "Reception",
            type = LocationType.LOCATION,
            modes = listOf("Guest"),
            poiX = 95,
            poiY = 365
        ),

        LocationItemModel(
            id = "MR",
            name = "Meeting Room",
            block = "A",
            floor = "1st Floor",
            category = "Meeting Room",
            type = LocationType.LOCATION,
            modes = listOf("Staff"),
            poiX = 110,
            poiY = 390
        ),

        LocationItemModel(
            id = "LAB-C1",
            name = "Laboratory C001",
            block = "C",
            floor = "Ground Floor",
            category = "Laboratory"
        ),

        LocationItemModel(
            id = "LAB-C2",
            name = "Laboratory C002",
            block = "C",
            floor = "Ground Floor",
            category = "Laboratory"
        ),

        LocationItemModel(
            id = "C101",
            name = "Class C101",
            block = "C",
            floor = "1st Floor",
            category = "Lecture Hall"
        ),

        LocationItemModel(
            id = "C102",
            name = "Class C102",
            block = "C",
            floor = "1st Floor",
            category = "Lecture Hall"
        ),

        LocationItemModel(
            id = "C103",
            name = "Class C103",
            block = "C",
            floor = "1st Floor",
            category = "Lecture Hall"
        ),

        LocationItemModel(
            id = "C104",
            name = "Class C104",
            block = "C",
            floor = "1st Floor",
            category = "Lecture Hall"
        ),

        LocationItemModel(
            id = "C105",
            name = "Class C105",
            block = "C",
            floor = "1st Floor",
            category = "Lecture Hall"
        ),

        LocationItemModel(
            id = "C106",
            name = "Class C106",
            block = "C",
            floor = "1st Floor",
            category = "Lecture Hall"
        ),

        LocationItemModel(
            id = "C107",
            name = "Class C107",
            block = "C",
            floor = "1st Floor",
            category = "Lecture Hall"
        ),

        LocationItemModel(
            id = "C108",
            name = "Class C108",
            block = "C",
            floor = "1st Floor",
            category = "Lecture Hall"
        ),

        LocationItemModel(
            id = "C109",
            name = "Class C109",
            block = "C",
            floor = "1st Floor",
            category = "Lecture Hall"
        ),

        LocationItemModel(
            id = "C110",
            name = "Class C110",
            block = "C",
            floor = "1st Floor",
            category = "Lecture Hall"
        ),


        LocationItemModel(
            id = "C201",
            name = "Class C201",
            block = "C",
            floor = "2nd Floor",
            category = "Lecture Hall"
        ),

        LocationItemModel(
            id = "C202",
            name = "Class C202",
            block = "C",
            floor = "2nd Floor",
            category = "Lecture Hall"
        ),

        LocationItemModel(
            id = "C203",
            name = "Class C203",
            block = "C",
            floor = "2nd Floor",
            category = "Lecture Hall"
        ),

        LocationItemModel(
            id = "C204",
            name = "Class C204",
            block = "C",
            floor = "2nd Floor",
            category = "Lecture Hall"
        ),

        LocationItemModel(
            id = "C205",
            name = "Class C205",
            block = "C",
            floor = "2nd Floor",
            category = "Lecture Hall"
        ),

        LocationItemModel(
            id = "C206",
            name = "Class C206",
            block = "C",
            floor = "2nd Floor",
            category = "Lecture Hall"
        ),

        LocationItemModel(
            id = "C207",
            name = "Class C207",
            block = "C",
            floor = "2nd Floor",
            category = "Lecture Hall"
        ),

        LocationItemModel(
            id = "C208",
            name = "Class C208",
            block = "C",
            floor = "2nd Floor",
            category = "Lecture Hall"
        ),

        LocationItemModel(
            id = "C209",
            name = "Class C209",
            block = "C",
            floor = "2nd Floor",
            category = "Lecture Hall"
        ),

        LocationItemModel(
            id = "C210",
            name = "Class C210",
            block = "C",
            floor = "2nd Floor",
            category = "Lecture Hall"
        ),

        LocationItemModel(
            id ="Start-J",
            name = "J-Block Entrance",
            block = "J",
            floor = "Ground Floor"
        ),

        LocationItemModel(
            id ="Start-H",
            name = "H-Block Entrance",
            block = "H",
            floor = "Ground Floor"
        ),

        LocationItemModel(
            id ="Start-G",
            name = "G-Block Entrance",
            block = "G",
            floor = "Ground Floor"
        ),

        LocationItemModel(
            id ="Start-D",
            name = "D-Block Entrance",
            block = "D",
            floor = "Ground Floor"
        ),

        LocationItemModel(
            id ="Start-A",
            name = "A-Block Entrance",
            block = "A",
            floor = "Ground Floor"
        ),

        LocationItemModel(
            id ="Start-C",
            name = "C-Block Entrance",
            block = "C",
            floor = "Ground Floor"
        ),

        LocationItemModel(
            id ="C-D",
            name = "C-D Pathway",
            block = "C",
            floor = "1st Floor"
        ),

        LocationItemModel(
            id ="D-G",
            name = "D-G Pathway",
            block = "G",
            floor = "1st Floor"
        ),

        LocationItemModel(
            id ="G-A",
            name = "G-A Pathway",
            block = "G",
            floor = "1st Floor"
        ),


        LocationItemModel(
            id ="G-H",
            name = "G-H Pathway",
            block = "G",
            floor = "1st Floor"
        ),

        LocationItemModel(
            id ="J-H",
            name = "J-H Pathway",
            block = "H",
            floor = "1st Floor"
        ),

        LocationItemModel(
            id ="A-H",
            name = "A-H Pathway",
            block = "H",
            floor = "1st Floor"
        ),

        LocationItemModel(
            id = "PA-1",
            name = "Parking Area - A",
            block = "Outdoor",
            floor = "Ground Floor",
            category = "Parking",
            type = LocationType.LOCATION,
            modes = listOf("Guest"),
            poiX = 202,
            poiY = 500
        ),

        LocationItemModel(
            id = "PA-2",
            name = "Parking Area - B",
            block = "Outdoor",
            floor = "Ground Floor",
            category = "Parking",
            type = LocationType.LOCATION,
            modes = listOf("Guest"),
            poiX = 312,
            poiY = 252
        ),

        )


    val startingPoints = listOf(
        StartingPoint(
            id = "Start-C",
            name = "C-Block Entrance",
            block = "C",
            floor = "Ground Floor"
        ),
        StartingPoint(
            id = "Start-D",
            name = "D-Block Entrance",
            block = "D",
            floor = "Ground Floor"
        ),
        StartingPoint(
            id = "Start-G",
            name = "G-Block Entrance",
            block = "G",
            floor = "Ground Floor"
        ),
        StartingPoint(
            id = "Start-H",
            name = "H-Block Entrance",
            block = "H",
            floor = "Ground Floor"
        ),
        StartingPoint(
            id = "Start-A",
            name = "A-Block Entrance",
            block = "A",
            floor = "Ground Floor"
        ),
        StartingPoint(
            id = "Start-J",
            name = "J-Block Entrance",
            block = "J",
            floor = "Ground Floor"
        ),
        StartingPoint(
            id = "ID",
            name = "Information Desk",
            block = "H",
            floor = "Ground Floor"
        ),
        StartingPoint(
            id = "CAFETERIA_MAIN",
            name = "Cafeteria Area",
            block = "J",
            floor = "Ground Floor"
        ),
        StartingPoint(
            id = "PA-1",
            name = "Parking Area - A",
            block = "Outdoor",
            floor = "Ground Floor"
        ),
    )


    private val routes: Map<String, List<DirectionStep>> = mapOf(
        "J203|Start-J" to listOf(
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

    /**
     * Multi-stop routing:
     *  - startId: graph node where the user starts
     *  - destIdsInAnyOrder: list of location/node ids the user wants to visit
     *
     * We try all permutations of destIdsInAnyOrder and pick the one with the
     * lowest total graph distance, using existing DirectionsDatabase / GraphDatabase.
     */
    fun getMultiStopRoute(
        startId: String,
        destIdsInAnyOrder: List<String>
    ): List<DirectionStep> {
        if (destIdsInAnyOrder.isEmpty()) return emptyList()

        val permutations = destIdsInAnyOrder.permutations()

        var bestOrder: List<String>? = null
        var bestDistance = Int.MAX_VALUE

        for (order in permutations) {
            var current = startId
            var total = 0
            var feasible = true

            for (dest in order) {
                val path = DirectionsDatabase.getShortestPath(current, dest)
                if (path.isEmpty()) {
                    feasible = false
                    break
                }
                total += pathDistance(path)
                current = dest
            }

            if (feasible && total < bestDistance) {
                bestDistance = total
                bestOrder = order.toList()
            }
        }

        val finalOrder = bestOrder ?: destIdsInAnyOrder

        val allSteps = mutableListOf<DirectionStep>()
        var current = startId
        for (dest in finalOrder) {
            val segmentSteps = DirectionsDatabase.getShortestRouteSteps(
                startId = current,
                destId = dest
            )
            allSteps.addAll(segmentSteps)
            current = dest
        }
        return allSteps
    }

    // Helpers used only for multi-stop routing

    private fun pathDistance(path: List<String>): Int {
        if (path.size < 2) return 0
        var sum = 0
        for (i in 0 until path.size - 1) {
            val edge = GraphDatabase.getEdge(path[i], path[i + 1])
            sum += edge?.distance ?: 9999
        }
        return sum
    }

    private fun <T> List<T>.permutations(): List<List<T>> {
        if (size <= 1) return listOf(this)

        val result = mutableListOf<List<T>>()
        val first = first()
        val subPerms = drop(1).permutations()

        for (perm in subPerms) {
            for (i in 0..perm.size) {
                val list = perm.toMutableList()
                list.add(i, first)
                result.add(list)
            }
        }
        return result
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