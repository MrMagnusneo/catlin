package com.mrmagnusneo.catlin.presentation.ui.screen

import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import com.mrmagnusneo.catlin.domain.model.TodoItem
import com.mrmagnusneo.catlin.presentation.ui.component.TodoRow

@Composable
fun TodoListScreen(todos: List<TodoItem>, onToggle: (Int) -> Unit, onOpen: (Int) -> Unit, onBack: () -> Unit) {
    LazyColumn(
        Modifier.fillMaxSize().padding(horizontal = 16.dp),
        verticalArrangement = Arrangement.spacedBy(8.dp),
    ) {
        item { TextButton(onClick = onBack) { Text("Назад") } }
        item { Text("Список задач", style = MaterialTheme.typography.headlineSmall) }
        items(todos, key = { it.id }) { todo ->
            TodoRow(todo, { onToggle(todo.id) }, { onOpen(todo.id) })
        }
    }
}
