package com.example.module_practice_3.domain.repository

import com.example.module_practice_3.domain.model.TodoItem

interface TodoRepository {
    suspend fun getTodos(): List<TodoItem>
    suspend fun toggleTodo(id: Int)
}
