package com.example.campus360.components.navigation

import androidx.compose.foundation.layout.*
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.unit.dp
import com.example.campus360.R
import com.example.campus360.model.DirectionStep

@Composable
fun DirectionItem(step: DirectionStep) {
    Row(
        modifier = Modifier
            .fillMaxWidth()
            .padding(vertical = 8.dp),
        horizontalArrangement = Arrangement.spacedBy(12.dp)
    ) {
        Icon(
            painter = painterResource(id = R.drawable.ic_back),
            contentDescription = null
        )
        Column {
            Text(step.instruction, style = MaterialTheme.typography.bodyLarge)
            Text(step.distanceText, style = MaterialTheme.typography.bodySmall)
        }
    }
}
