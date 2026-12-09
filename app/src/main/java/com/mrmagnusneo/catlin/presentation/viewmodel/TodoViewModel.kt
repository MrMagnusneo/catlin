package com.mrmagnusneo.catlin.presentation.viewmodel

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.mrmagnusneo.catlin.domain.model.TodoItem
import com.mrmagnusneo.catlin.domain.usecase.GetTodosUseCase
import com.mrmagnusneo.catlin.domain.usecase.ToggleTodoUseCase
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.launch

class TodoViewModel(
    private val getTodos: GetTodosUseCase,
    private val toggleTodo: ToggleTodoUseCase,
) : ViewModel() {
    private val mutableTodos = MutableStateFlow<List<TodoItem>>(emptyList())
    val todos = mutableTodos.asStateFlow()

    init {
        viewModelScope.launch { mutableTodos.value = getTodos() }
    }

    fun toggle(id: Int) {
        viewModelScope.launch {
            toggleTodo(id)
            mutableTodos.value = getTodos()
        }
    }
}
