package com.example.campus360.model

data class LocationItem(
    val id: String,
    val title: String,
    val block: String,
    val floor: String,
    val category: String,   // e.g. "Sports", "Library", "Emergency"
    val distance: String = "~45m from your location",
    val description: String = ""
)
