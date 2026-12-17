package com.example.module_practice_3.ui_practice1_to_practice6.components.list

import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import com.example.module_practice_3.ui_practice1_to_practice6.components.list_item.ListItemCard
import com.example.module_practice_3.ui_practice1_to_practice6.models.ListItemModel
import com.example.module_practice_3.R

val sampleItems = listOf(
    ListItemModel(
        id = 1,
        title = "Cloudy Day",
        description = "A beautiful cloudy sky.",
        imageRes = R.drawable.cloud
    ),
    ListItemModel(
        id = 2,
        title = "City Street",
        description = "A busy street view.",
        imageRes = R.drawable.street
    ),
    ListItemModel(
        id = 3,
        title = "Green Tree",
        description = "A tall tree in the park.",
        imageRes = R.drawable.tree
    ),
    // Since you only have 3 images, I'm repeating them for items 4 and 5
    // to demonstrate the LazyColumn scrolling better.
    ListItemModel(
        id = 4,
        title = "Another Cloudy Day",
        description = "More clouds in the sky.",
        imageRes = R.drawable.cloud
    ),
    ListItemModel(
        id = 5,
        title = "Another Street",
        description = "Another busy street.",
        imageRes = R.drawable.street
    )
)

@Composable
fun LazyListScreen(
    modifier: Modifier = Modifier,
    items: List<ListItemModel> = sampleItems
) {
    LazyColumn(
        modifier = modifier.fillMaxSize(),
        contentPadding = PaddingValues(16.dp),
        verticalArrangement = Arrangement.spacedBy(12.dp)
    ) {
        items(
            items = items,
            key = { it.id }
        ) { item ->
            ListItemCard(item = item)
        }
    }
}
