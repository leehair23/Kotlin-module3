package com.example.module_practice_3

import com.example.module_practice_3.domain.model.TodoItem
import com.example.module_practice_3.domain.repository.TodoRepository

class FakeTodoRepository(
    initial: List<TodoItem> = listOf(
        TodoItem(1, "Купить молоко", "2 литра, обезжиренное", false),
        TodoItem(2, "Позвонить маме", "Спросить про выходные", true),
        TodoItem(3, "Сделать ДЗ по Android", "Clean Architecture + Compose", false)
    )
) : TodoRepository {
    private val items = initial.toMutableList()

    override suspend fun getTodos(): List<TodoItem> = items.toList()

    override suspend fun toggleTodo(id: Int) {
        val index = items.indexOfFirst { it.id == id }
        if (index != -1) {
            items[index] = items[index].copy(isCompleted = !items[index].isCompleted)
        }
    }
}
