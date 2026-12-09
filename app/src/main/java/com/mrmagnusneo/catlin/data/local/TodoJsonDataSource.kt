package com.mrmagnusneo.catlin.data.local

import com.google.gson.Gson
import com.google.gson.reflect.TypeToken
import com.mrmagnusneo.catlin.data.model.TodoItemDto
import java.io.Reader

class TodoJsonDataSource(private val openJson: () -> Reader) {
    fun getTodos(): List<TodoItemDto> = openJson().use { reader ->
        Gson().fromJson(reader, object : TypeToken<List<TodoItemDto>>() {}.type)
    }
}
