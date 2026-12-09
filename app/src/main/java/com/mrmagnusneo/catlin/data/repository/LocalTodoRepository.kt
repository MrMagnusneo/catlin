package com.mrmagnusneo.catlin.data.repository

import com.mrmagnusneo.catlin.data.local.TodoJsonDataSource
import com.mrmagnusneo.catlin.domain.model.TodoItem
import com.mrmagnusneo.catlin.domain.repository.TodoRepository
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.sync.Mutex
import kotlinx.coroutines.sync.withLock
import kotlinx.coroutines.withContext

class LocalTodoRepository(private val source: TodoJsonDataSource) : TodoRepository {
    private val lock = Mutex()
    private var cached: List<TodoItem>? = null

    private suspend fun load(): List<TodoItem> = cached ?: withContext(Dispatchers.IO) {
        source.getTodos().map { TodoItem(it.id, it.title, it.description, it.isCompleted) }
    }.also { cached = it }

    override suspend fun getTodos(): List<TodoItem> = lock.withLock { load() }

    override suspend fun toggleTodo(id: Int) {
        lock.withLock {
            cached = load().map { todo ->
                if (todo.id == id) todo.copy(isCompleted = !todo.isCompleted) else todo
            }
        }
    }
}
