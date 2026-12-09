package com.mrmagnusneo.catlin.presentation.ui.screen

import androidx.compose.foundation.layout.*
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import com.mrmagnusneo.catlin.domain.model.TodoItem

@Composable
fun TodoDetailScreen(todo: TodoItem?, onBack: () -> Unit) {
    Column(Modifier.fillMaxSize().padding(16.dp), verticalArrangement = Arrangement.spacedBy(12.dp)) {
        TextButton(onClick = onBack) { Text("Назад") }
        if (todo != null) {
            Text(todo.title, style = MaterialTheme.typography.headlineSmall)
            Text(todo.description)
            Text(if (todo.isCompleted) "Выполнена" else "Не выполнена")
        }
    }
}
