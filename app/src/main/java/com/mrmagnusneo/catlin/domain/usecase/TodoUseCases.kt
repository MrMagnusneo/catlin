package com.mrmagnusneo.catlin.domain.usecase

import com.mrmagnusneo.catlin.domain.repository.TodoRepository

class GetTodosUseCase(private val repository: TodoRepository) {
    suspend operator fun invoke() = repository.getTodos()
}

class ToggleTodoUseCase(private val repository: TodoRepository) {
    suspend operator fun invoke(id: Int) = repository.toggleTodo(id)
}
