package com.example.module_practice_3

import com.example.module_practice_3.domain.usecase.GetTodosUseCase
import com.example.module_practice_3.domain.usecase.ToggleTodoUseCase
import kotlinx.coroutines.test.runTest
import org.junit.Assert
import org.junit.Test

class ToggleTodoUseCaseTest {

    @Test
    fun toggleTodo_changesIsCompleted() = runTest {
        val repository = FakeTodoRepository()
        val getUseCase = GetTodosUseCase(repository)
        val toggleUseCase = ToggleTodoUseCase(repository)

        // id = 1 starts as not completed
        Assert.assertFalse(getUseCase().first { it.id == 1 }.isCompleted)

        toggleUseCase(1)

        Assert.assertTrue(getUseCase().first { it.id == 1 }.isCompleted)
    }
}
