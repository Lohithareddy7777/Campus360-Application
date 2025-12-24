package com.example.campus360.data

import com.example.campus360.R
import com.example.campus360.model.FloorPlan


object IndoorMapDatabase {
    private val floorPlansByBlock: Map<String, List<FloorPlan>> = mapOf(

        "C" to listOf(
            FloorPlan(blockId = "C", floorIndex = 0, label = "Floor 0", imageRes = R.drawable.c2),
            FloorPlan(blockId = "C", floorIndex = 1, label = "Floor 1", imageRes = R.drawable.c3),
            FloorPlan(blockId = "C", floorIndex = 2, label = "Floor 2", imageRes = R.drawable.c4)
        ),
        "G" to listOf(
            FloorPlan(blockId = "G", floorIndex = 0, label = "Floor 0", imageRes = R.drawable.g2),
            FloorPlan(blockId = "G", floorIndex = 1, label = "Floor 1", imageRes = R.drawable.g3)
        ),
        "H" to listOf(
            FloorPlan(blockId = "H", floorIndex = 0, label = "Floor 0", imageRes = R.drawable.h3),
            FloorPlan(blockId = "H", floorIndex = 1, label = "Floor 1", imageRes = R.drawable.c5)
        ),
        "J" to listOf(
            FloorPlan(blockId = "J", floorIndex = 0, label = "Floor 0", imageRes = R.drawable.h3),
            FloorPlan(blockId = "J", floorIndex = 1, label = "Floor 1", imageRes = R.drawable.h3),
            FloorPlan(blockId = "J", floorIndex = 2, label = "Floor 2", imageRes = R.drawable.h3),
            ),
        "D" to listOf(
            FloorPlan(blockId = "D", floorIndex = 0, label = "Floor 0", imageRes = R.drawable.h3),
            FloorPlan(blockId = "D", floorIndex = 1, label = "Floor 1", imageRes = R.drawable.g4)
        ),
        "A" to listOf(
            FloorPlan(blockId = "A", floorIndex = 0, label = "Floor 0", imageRes = R.drawable.g5),
            FloorPlan(blockId = "A", floorIndex = 1, label = "Floor 1", imageRes = R.drawable.g4)
        )
    )

    fun getFloorsForBlock(blockId: String): List<FloorPlan> {
        return floorPlansByBlock[blockId] ?: floorPlansByBlock["DEFAULT"].orEmpty()
    }

    fun getImageRes(blockId: String, floorIndex: Int): Int {
        val floors = getFloorsForBlock(blockId)
        return floors.firstOrDefaultForFloor(floorIndex).imageRes
    }

    private fun List<FloorPlan>.firstOrDefaultForFloor(floorIndex: Int): FloorPlan {
        return firstOrNull { it.floorIndex == floorIndex } ?: first()
    }
}