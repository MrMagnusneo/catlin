package com.mrmagnusneo.catlin.navigation

import androidx.compose.foundation.layout.*
import androidx.compose.material3.*
import androidx.compose.material3.windowsizeclass.WindowWidthSizeClass
import androidx.compose.runtime.*
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import androidx.navigation.NavType
import androidx.navigation.compose.*
import androidx.navigation.navArgument
import com.mrmagnusneo.catlin.presentation.ui.component.Catalog
import com.mrmagnusneo.catlin.presentation.ui.screen.TodoDetailScreen
import com.mrmagnusneo.catlin.presentation.ui.screen.TodoListScreen
import com.mrmagnusneo.catlin.presentation.viewmodel.CounterViewModel
import com.mrmagnusneo.catlin.presentation.viewmodel.TodoViewModel

@Composable
fun ModuleThree(width: WindowWidthSizeClass, counter: CounterViewModel, viewModel: TodoViewModel) {
    val nav = rememberNavController()
    val todos by viewModel.todos.collectAsState()

    Surface(Modifier.fillMaxSize()) {
        NavHost(nav, "Home", Modifier.safeDrawingPadding()) {
            composable("Home") {
                Home(width, counter, { nav.navigate("Details") }, { nav.navigate("List") })
            }
            composable("Details") {
                Column(Modifier.padding(16.dp)) {
                    TextButton(onClick = { nav.popBackStack() }) { Text("Назад") }
                    Text("Модуль 3. Списки, состояние и навигация",
                        style = MaterialTheme.typography.headlineSmall)
                }
            }
            composable("List") {
                TodoListScreen(todos, viewModel::toggle, { nav.navigate("Detail/$it") },
                    { nav.popBackStack() })
            }
            composable("Detail/{id}", listOf(navArgument("id") { type = NavType.IntType })) { entry ->
                TodoDetailScreen(todos.find { it.id == entry.arguments?.getInt("id") }) {
                    nav.popBackStack()
                }
            }
        }
    }
}

@Composable
private fun Home(
    width: WindowWidthSizeClass,
    counter: CounterViewModel,
    onDetails: () -> Unit,
    onTodos: () -> Unit,
) {
    val controls: @Composable () -> Unit = {
        Text("Модуль 3", style = MaterialTheme.typography.headlineSmall)
        Text("Счётчик: ${counter.count}")
        Button(onClick = counter::increment) { Text("Увеличить") }
        OutlinedButton(onClick = onDetails) { Text("Подробнее") }
        OutlinedButton(onClick = onTodos) { Text("Задачи") }
    }

    val content = Modifier.fillMaxSize().padding(16.dp)
    when (width) {
        WindowWidthSizeClass.Medium, WindowWidthSizeClass.Expanded -> {
            Row(content, horizontalArrangement = Arrangement.spacedBy(16.dp)) {
                Catalog(Modifier.weight(1f))
                Column(Modifier.weight(1f), verticalArrangement = Arrangement.spacedBy(4.dp)) {
                    controls()
                }
            }
        }
        else -> Column(content, verticalArrangement = Arrangement.spacedBy(4.dp)) {
            controls()
            Catalog(Modifier.weight(1f))
        }
    }
}
