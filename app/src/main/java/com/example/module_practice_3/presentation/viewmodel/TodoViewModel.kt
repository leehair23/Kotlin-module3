package com.example.module_practice_3.presentation.viewmodel

import androidx.compose.runtime.mutableStateOf
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.module_practice_3.domain.model.TodoItem
import com.example.module_practice_3.domain.usecase.GetTodosUseCase
import com.example.module_practice_3.domain.usecase.ToggleTodoUseCase
import kotlinx.coroutines.launch
import androidx.compose.runtime.getValue
import androidx.compose.runtime.setValue

class TodoViewModel(
    private val getTodosUseCase: GetTodosUseCase,
    private val toggleTodoUseCase: ToggleTodoUseCase
) : ViewModel() {

    var todos by mutableStateOf<List<TodoItem>>(emptyList())
        private set

    init {
        loadTodos()
    }

    fun loadTodos() {
        viewModelScope.launch {
            todos = getTodosUseCase()
        }
    }

    fun toggleTodo(id: Int) {
        viewModelScope.launch {
            toggleTodoUseCase(id)
            todos = getTodosUseCase()
        }
    }

    fun getTodoById(id: Int): TodoItem? = todos.firstOrNull { it.id == id }
}
