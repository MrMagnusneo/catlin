package com.mrmagnusneo.catlin

import com.mrmagnusneo.catlin.data.local.TodoJsonDataSource
import com.mrmagnusneo.catlin.data.repository.LocalTodoRepository
import com.mrmagnusneo.catlin.domain.usecase.GetTodosUseCase
import com.mrmagnusneo.catlin.domain.usecase.ToggleTodoUseCase
import java.io.File
import kotlinx.coroutines.runBlocking
import org.junit.Assert.*
import org.junit.Test

class TodoUseCasesTest {
    private val repository = LocalTodoRepository(TodoJsonDataSource {
        File("src/main/assets/todos.json").bufferedReader()
    })
    private val getTodos = GetTodosUseCase(repository)
    private val toggleTodo = ToggleTodoUseCase(repository)

    @Test
    fun returnsThreeTodos() = runBlocking {
        assertEquals(3, getTodos().size)
    }

    @Test
    fun toggleChangesCompletion() = runBlocking {
        val before = getTodos()
        val todo = before.first()
        toggleTodo(todo.id)
        assertEquals(listOf(todo.copy(isCompleted = !todo.isCompleted)) + before.drop(1), getTodos())
    }
}
