package com.example.module_practice_3

import com.example.module_practice_3.domain.usecase.GetTodosUseCase
import kotlinx.coroutines.test.runTest
import org.junit.Test
import org.junit.Assert.assertEquals

class GetTodosUseCaseTest {

    @Test
    fun getTodosUseCase_returnsThreeTasks() = runTest {
        val repository = FakeTodoRepository()
        val useCase = GetTodosUseCase(repository)

        val result = useCase()

        assertEquals(3, result.size)
    }
}
