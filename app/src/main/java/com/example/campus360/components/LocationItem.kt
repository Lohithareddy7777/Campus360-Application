package com.example.campus360.components

import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import com.example.campus360.components.LocationItemModel

@Composable
fun LocationItem(
    item: LocationItemModel,
    onNavigateClick: (LocationItemModel) -> Unit
) {
    Card(
        modifier = Modifier
            .padding(8.dp)
            .fillMaxWidth()
            .clickable { onNavigateClick(item) }
    ) {
        Row(
            modifier = Modifier.padding(16.dp),
            horizontalArrangement = Arrangement.SpaceBetween
        ) {
            Column {
                Text(text = item.name, style = MaterialTheme.typography.titleMedium)
                Text("${item.building} • ${item.floor}")
                Text(item.category, color = MaterialTheme.colorScheme.primary)
                Text(item.distance)
            }

            Button(onClick = { onNavigateClick(item) }) {
                Text("Navigate")
            }
        }
    }
}
