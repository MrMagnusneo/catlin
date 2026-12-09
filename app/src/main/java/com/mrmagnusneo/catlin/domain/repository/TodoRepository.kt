package com.mrmagnusneo.catlin.domain.repository

import com.mrmagnusneo.catlin.domain.model.TodoItem

interface TodoRepository {
    suspend fun getTodos(): List<TodoItem>
    suspend fun toggleTodo(id: Int)
}
