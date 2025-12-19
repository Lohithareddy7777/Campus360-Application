package com.example.campus360

import com.example.campus360.data.IndoorMapDatabase
import org.junit.Assert.assertFalse
import org.junit.Assert.assertNotNull
import org.junit.Assert.assertNull
import org.junit.Assert.assertTrue
import org.junit.Test

class IndoorMapDatabaseTest {
    @Test
    fun indoorMapsExist_forMultipleBlocks() {
        val blocks = listOf("C", "G", "H")
        for (block in blocks) {
            val floors = IndoorMapDatabase.getFloorsForBlock(block)
            assertNotNull(
                "Floors list should not be null for block $block",
                floors
            )
            assertTrue(
                "Floors list should not be empty for block $block",
                floors.isNotEmpty()
            )
        }
    }

    @Test
    fun indoorMaps_forWrongBlocks() {
        val blocks = listOf("P","Q")
        for (block in blocks) {
            val floors = IndoorMapDatabase.getFloorsForBlock(block)
            assertFalse(
                "Floors list should be empty for block $block",
                floors.isNotEmpty()
            )
        }
    }
}