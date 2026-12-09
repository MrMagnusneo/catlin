package com.mrmagnusneo.catlin

import androidx.compose.ui.test.*
import androidx.compose.ui.test.junit4.createAndroidComposeRule
import androidx.test.ext.junit.runners.AndroidJUnit4
import org.junit.runner.RunWith
import org.junit.Before
import org.junit.Rule
import org.junit.Test

@RunWith(AndroidJUnit4::class)
class TodoUiTest {
    @get:Rule
    val compose = createAndroidComposeRule<MainActivity>()

    @Before
    fun openList() {
        compose.onNodeWithText("Задачи").performClick()
        compose.waitUntil(5_000) {
            compose.onAllNodesWithText("Купить молоко").fetchSemanticsNodes().isNotEmpty()
        }
    }

    @Test
    fun displaysThreeTodos() {
        listOf("Купить молоко", "Позвонить маме", "Сделать ДЗ по Android").forEach {
            compose.onNodeWithText(it).assertIsDisplayed()
        }
    }

    @Test
    fun checkboxTogglesCompletion() {
        val checkbox = compose.onNodeWithTag("todo-checkbox-1")
        checkbox.assertIsOff().performClick()
        compose.waitUntil(5_000) {
            compose.onAllNodes(hasTestTag("todo-checkbox-1") and isOn())
                .fetchSemanticsNodes().isNotEmpty()
        }
        checkbox.assertIsOn()
    }

    @Test
    fun navigatesFromListToDetailAndBack() {
        compose.onNodeWithText("Купить молоко").performClick()
        compose.onNodeWithText("2 литра, обезжиренное").assertIsDisplayed()
        compose.onNodeWithText("Не выполнена").assertIsDisplayed()
        compose.onNodeWithText("Назад").performClick()
        compose.onNodeWithText("Список задач").assertIsDisplayed()
    }
}
