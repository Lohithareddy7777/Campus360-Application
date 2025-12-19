package com.example.campus360.model

data class DirectionStep(
    val instruction: String,
    val distanceText: String,
    val block: String? = null,
    val floor: Int? = null
)
