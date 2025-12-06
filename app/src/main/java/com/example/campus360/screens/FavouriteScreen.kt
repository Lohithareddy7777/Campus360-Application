package com.example.campus360.screens

import androidx.activity.compose.BackHandler
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material3.Text
import androidx.compose.runtime.*
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.campus360.components.BottomNavBar
import com.example.campus360.components.FavouriteCard
import com.example.campus360.model.FavouriteItem

@Composable
fun FavouriteScreen(
    favorites: List<FavouriteItem>,
    onBack: () -> Unit,
    onOpenDetails: (FavouriteItem) -> Unit,
    onDelete: (FavouriteItem) -> Unit,
    onTabChange: (String) -> Unit
) {
    BackHandler { onBack() }   // Works correctly

    Column(modifier = Modifier.fillMaxSize()) {

        Text(
            text = "Favorites",
            fontSize = 24.sp,
            modifier = Modifier.padding(20.dp)
        )

        LazyColumn(
            modifier = Modifier.weight(1f)
        ) {
            items(favorites) { item ->
                FavouriteCard(
                    item = item,
                    onClick = { onOpenDetails(item) },
                    onDelete = { onDelete(item) }
                )
            }
        }

        BottomNavBar(
            selectedTab = "favourites",
            onTabSelected = onTabChange
        )
    }
}