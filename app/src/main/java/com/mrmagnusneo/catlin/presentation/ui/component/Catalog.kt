package com.mrmagnusneo.catlin.presentation.ui.component

import androidx.annotation.DrawableRes
import androidx.compose.foundation.Image
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.unit.dp
import com.mrmagnusneo.catlin.R

data class CatalogEntry(val title: String, val description: String, @DrawableRes val image: Int)

private val entries = listOf(
    "Котлин" to "Язык разработки",
    "Compose" to "Компонуемые интерфейсы",
    "LazyColumn" to "Прокручиваемый список",
    "Material 3" to "Палитра, типографика и формы",
    "Activity" to "Жизненный цикл экрана",
    "ViewModel" to "Состояние при повороте",
    "Navigation" to "Переход между экранами",
    "WindowSizeClass" to "Адаптация под размер окна",
    "Repository" to "Доступ к данным",
    "JSON" to "Локальный источник задач",
).map { (title, description) -> CatalogEntry(title, description, R.drawable.circle) }

@Composable
fun Catalog(modifier: Modifier = Modifier) {
    LazyColumn(modifier, verticalArrangement = Arrangement.spacedBy(8.dp)) {
        items(entries, key = { it.title }) { entry ->
            Card(Modifier.fillMaxWidth()) {
                Row(
                    Modifier.padding(12.dp),
                    horizontalArrangement = Arrangement.spacedBy(12.dp),
                    verticalAlignment = Alignment.CenterVertically,
                ) {
                    Image(painterResource(entry.image), null, Modifier.size(36.dp))
                    Column {
                        Text(entry.title, style = MaterialTheme.typography.titleMedium)
                        Text(entry.description, style = MaterialTheme.typography.bodyMedium)
                    }
                }
            }
        }
    }
}
