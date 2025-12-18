@file:OptIn(ExperimentalMaterial3Api::class)

package com.example.campus360.components

import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.ui.graphics.Color
import androidx.compose.foundation.layout.*
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import androidx.compose.ui.res.painterResource
import androidx.compose.foundation.shape.RoundedCornerShape
import com.example.campus360.R
import androidx.compose.foundation.clickable


@Composable
fun SearchBar(
    query: String = "",
    placeholder: String = "Search…",
    onQueryChange: (String) -> Unit = {},
    onSearch: () -> Unit = {},
    onClick: (() -> Unit)? = null // Optional click
) {
    TextField(
        value = query,
        onValueChange = { newText ->
            onQueryChange(newText)
        },
        placeholder = {
            Text(
                text = placeholder,
                color = Color.Gray
            )
        },
        leadingIcon = {
            Icon(
                painter = painterResource(id = R.drawable.ic_search),
                contentDescription = "Search",
                tint = Color(0xFF4A5C9A),
                modifier = Modifier
                    .size(24.dp)
                    .let {
                        if (onClick != null) it.clickable { onClick() }
                        else it
                    }
            )
        },
        singleLine = true,
        shape = RoundedCornerShape(16.dp),
        colors = TextFieldDefaults.colors(
            unfocusedContainerColor = Color.White,
            focusedContainerColor = Color.White,
            unfocusedIndicatorColor = Color.Transparent,
            focusedIndicatorColor = Color.Transparent,
            cursorColor = Color(0xFF4A5C9A)
        ),
        modifier = Modifier
            .fillMaxWidth()
            .height(56.dp)
            .padding(horizontal = 16.dp)
    )
}
