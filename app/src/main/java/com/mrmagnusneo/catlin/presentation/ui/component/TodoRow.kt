package com.mrmagnusneo.catlin.presentation.ui.component

import androidx.compose.foundation.layout.*
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.unit.dp
import com.mrmagnusneo.catlin.domain.model.TodoItem

@Composable
fun TodoRow(todo: TodoItem, onToggle: () -> Unit, onOpen: () -> Unit) {
    Card(Modifier.fillMaxWidth()) {
        Row(Modifier.padding(8.dp), verticalAlignment = Alignment.CenterVertically) {
            Checkbox(todo.isCompleted, onCheckedChange = { onToggle() },
                modifier = Modifier.testTag("todo-checkbox-${todo.id}"))
            TextButton(onClick = onOpen, modifier = Modifier.weight(1f)) {
                Text(todo.title, Modifier.fillMaxWidth())
            }
        }
    }
}
