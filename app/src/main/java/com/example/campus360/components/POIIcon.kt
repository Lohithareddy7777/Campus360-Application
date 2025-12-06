package com.example.campus360.components

import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.offset
import androidx.compose.foundation.layout.size
import androidx.compose.material3.Icon
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.unit.dp

@Composable
fun POIIcon(icon: Int, xDp: Int, yDp: Int, onClick: () -> Unit) {
    Icon(
        painter = painterResource(id = icon),
        contentDescription = null,
        tint = Color.Unspecified,
        modifier = Modifier
            .size(32.dp)
            .offset(xDp.dp, yDp.dp)
            .clickable { onClick() }
    )
}
