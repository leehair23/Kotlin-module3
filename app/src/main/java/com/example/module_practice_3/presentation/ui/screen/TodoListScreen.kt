package com.example.module_practice_3.presentation.ui.screen

import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.unit.dp
import com.example.module_practice_3.presentation.ui.component.TodoItemCard
import com.example.module_practice_3.presentation.viewmodel.TodoViewModel

@Composable
fun TodoListScreen(
    viewModel: TodoViewModel,
    onItemClick: (Int) -> Unit
) {
    val todos = viewModel.todos

    LazyColumn(
        modifier = Modifier
            .fillMaxSize()
            .systemBarsPadding()
            .padding(16.dp)
            .testTag("todo_list"),
        verticalArrangement = Arrangement.spacedBy(8.dp)
    ) {
        items(todos, key = { it.id }) { item ->
            TodoItemCard(
                item = item,
                onItemClick = { onItemClick(item.id) },
                onToggle = { viewModel.toggleTodo(item.id) }
            )
        }
    }
}
