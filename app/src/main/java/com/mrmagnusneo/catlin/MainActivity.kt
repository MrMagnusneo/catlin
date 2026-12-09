package com.mrmagnusneo.catlin

import android.os.Bundle
import android.util.Log
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.viewModels
import androidx.compose.material3.windowsizeclass.ExperimentalMaterial3WindowSizeClassApi
import androidx.compose.material3.windowsizeclass.calculateWindowSizeClass
import androidx.lifecycle.viewmodel.initializer
import androidx.lifecycle.viewmodel.viewModelFactory
import com.mrmagnusneo.catlin.data.local.TodoJsonDataSource
import com.mrmagnusneo.catlin.data.repository.LocalTodoRepository
import com.mrmagnusneo.catlin.domain.usecase.GetTodosUseCase
import com.mrmagnusneo.catlin.domain.usecase.ToggleTodoUseCase
import com.mrmagnusneo.catlin.navigation.ModuleThree
import com.mrmagnusneo.catlin.presentation.ui.theme.CatlinTheme
import com.mrmagnusneo.catlin.presentation.viewmodel.CounterViewModel
import com.mrmagnusneo.catlin.presentation.viewmodel.TodoViewModel

class MainActivity : ComponentActivity() {
    private val counter by viewModels<CounterViewModel>()
    private val todos by viewModels<TodoViewModel> {
        val assets = application.assets
        viewModelFactory {
            initializer {
                val repository = LocalTodoRepository(TodoJsonDataSource {
                    assets.open("todos.json").bufferedReader()
                })
                TodoViewModel(GetTodosUseCase(repository), ToggleTodoUseCase(repository))
            }
        }
    }

    @OptIn(ExperimentalMaterial3WindowSizeClassApi::class)
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        Log.d(TAG, "onCreate")
        setContent {
            CatlinTheme {
                ModuleThree(calculateWindowSizeClass(this).widthSizeClass, counter, todos)
            }
        }
    }

    override fun onStart() {
        super.onStart()
        Log.d(TAG, "onStart")
    }

    override fun onResume() {
        super.onResume()
        Log.d(TAG, "onResume")
    }

    override fun onPause() {
        super.onPause()
        Log.d(TAG, "onPause")
    }

    override fun onStop() {
        super.onStop()
        Log.d(TAG, "onStop")
    }

    override fun onDestroy() {
        super.onDestroy()
        Log.d(TAG, "onDestroy")
    }

    private companion object {
        const val TAG = "CatlinLifecycle"
    }
}
