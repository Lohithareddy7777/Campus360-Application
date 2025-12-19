package com.example.campus360.screens

import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.campus360.components.FavouriteCard
import com.example.campus360.model.FavouriteItem

@Composable
fun FavouriteScreen(
    favourites: List<FavouriteItem>,
    onBack: () -> Unit,
    onOpenDetails: (FavouriteItem) -> Unit,
    onDelete: (FavouriteItem) -> Unit
) {
    Column(modifier = Modifier.fillMaxSize()) {

        Row(
            modifier = Modifier
                .fillMaxWidth()
                .padding(20.dp),
            verticalAlignment = Alignment.CenterVertically
        ) {
            Text(text = "Favorites", fontSize = 24.sp)
        }

        if (favourites.isEmpty()) {
            Box(
                modifier = Modifier.fillMaxSize(),
                contentAlignment = Alignment.Center
            ) {
                Text("No favourites yet")
            }
        } else {
            LazyColumn {
                items(favourites) { item ->
                    FavouriteCard(
                        item = item,
                        onClick = { onOpenDetails(item) },
                        onDelete = { onDelete(item) }
                    )
                }
            }
        }
    }
}
