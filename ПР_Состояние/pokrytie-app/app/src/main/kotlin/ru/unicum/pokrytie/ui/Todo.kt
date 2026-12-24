package ru.unicum.pokrytie.ui

import androidx.compose.foundation.border
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp

// Готовый файл. Менять не нужно.

/** Заглушка на месте невыполненного задания. */
@Composable
fun Todo(task: String, what: String) {
    Text(
        text = "Не выполнено, $task: $what",
        color = MaterialTheme.colorScheme.primary,
        modifier = Modifier
            .fillMaxWidth()
            .border(1.dp, MaterialTheme.colorScheme.primary)
            .padding(16.dp),
    )
}
