package com.example.campus360.components

import androidx.compose.animation.core.*
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.unit.dp

@Composable
fun LoadingDots() {
    val infinite = rememberInfiniteTransition()

    val alpha1 by infinite.animateFloat(
        initialValue = 0.3f,
        targetValue = 1f,
        animationSpec = infiniteRepeatable(
            tween(800, delayMillis = 0),
            RepeatMode.Reverse
        )
    )
    val alpha2 by infinite.animateFloat(
        initialValue = 0.3f,
        targetValue = 1f,
        animationSpec = infiniteRepeatable(
            tween(800, delayMillis = 200),
            RepeatMode.Reverse
        )
    )
    val alpha3 by infinite.animateFloat(
        initialValue = 0.3f,
        targetValue = 1f,
        animationSpec = infiniteRepeatable(
            tween(800, delayMillis = 400),
            RepeatMode.Reverse
        )
    )

    Row(horizontalArrangement = Arrangement.spacedBy(12.dp)) {
        Dot(alpha1)
        Dot(alpha2)
        Dot(alpha3)
    }
}

@Composable
private fun Dot(alpha: Float) {
    Box(
        modifier = Modifier
            .size(12.dp)
            .background(Color.White.copy(alpha), CircleShape)
    )
}
