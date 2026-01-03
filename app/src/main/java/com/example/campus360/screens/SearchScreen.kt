package com.example.campus360.screens

import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.*
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import androidx.compose.foundation.clickable
import com.example.campus360.components.SearchBar
import com.example.campus360.components.TopBar
import com.example.campus360.data.LocationDatabase
import com.example.campus360.model.LocationItemModel

@Composable
fun SearchScreen(
    mode: String,
    query: String,
    onQueryChange: (String) -> Unit,
    onModeChange: (String) -> Unit,

    // ⭐ DEFAULT BEHAVIOUR → open details
    isAddStopMode: Boolean = false,
    onAddStop: (LocationItemModel) -> Unit = {},

    onLocationSelected: (LocationItemModel) -> Unit
) {
    Column(Modifier.fillMaxSize()) {

        TopBar(mode = mode, onModeChange = onModeChange)

        Column(
            modifier = Modifier
                .fillMaxSize()
                .padding(16.dp)
        ) {

            SearchBar(
                query = query,
                onQueryChange = onQueryChange
            )

            Spacer(Modifier.height(16.dp))

            val filtered = remember(query) {
                LocationDatabase.locations.filter {
                    it.name.contains(query, true) ||
                            it.block.contains(query, true) ||
                            it.category.contains(query, true)
                }
            }

            LazyColumn {
                items(filtered) { item ->

                    Text(
                        text = "${item.name} • ${item.block} • ${item.floor}",
                        modifier = Modifier
                            .fillMaxWidth()
                            .clickable {
                                if (isAddStopMode)
                                    onAddStop(item)
                                else
                                    onLocationSelected(item)
                            }
                            .padding(vertical = 12.dp),
                        style = MaterialTheme.typography.bodyLarge
                    )
                }
            }
        }
    }
}
