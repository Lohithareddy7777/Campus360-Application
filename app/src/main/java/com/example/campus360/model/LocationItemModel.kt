package com.example.campus360.model

enum class LocationType {
    LOCATION,
    BLOCK
}

data class LocationItemModel(
    val id: String,
    val name: String,
    val block: String,
    val floor: String,
    val category: String = "",
    val description: String = "",

    val poiX: Int? = null,
    val poiY: Int? = null,

    val modes: List<String> = listOf("Student", "Staff", "Guest"),

    val type: LocationType = LocationType.LOCATION,

    val isAccessibilityPoi: Boolean = false
)
