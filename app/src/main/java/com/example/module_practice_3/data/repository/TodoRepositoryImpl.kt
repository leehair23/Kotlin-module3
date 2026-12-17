package com.example.module_practice_3.data.repository

import android.content.Context
import com.example.module_practice_3.data.local.TodoJsonDataSource
import com.example.module_practice_3.data.model.TodoItemDto
import com.example.module_practice_3.domain.model.TodoItem
import com.example.module_practice_3.domain.repository.TodoRepository

class TodoRepositoryImpl(context: Context) : TodoRepository {

    private val dataSource = TodoJsonDataSource(context.applicationContext)
    private val todos: MutableList<TodoItemDto> = dataSource.getTodos().toMutableList()

    override suspend fun getTodos(): List<TodoItem> =
        todos.map { it.toDomain() }

    override suspend fun toggleTodo(id: Int) {
        val index = todos.indexOfFirst { it.id == id }
        if (index != -1) {
            val item = todos[index]
            todos[index] = item.copy(isCompleted = !item.isCompleted)
        }
    }

    private fun TodoItemDto.toDomain() = TodoItem(
        id = id,
        title = title,
        description = description,
        isCompleted = isCompleted
    )
}
