package ru.unicum.pokrytie.ui

import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.padding
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableFloatStateOf
import androidx.compose.runtime.saveable.rememberSaveable
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp

// Задание З2. Все нужные команды import уже стоят в начале файла, поэтому часть из них пока серая

/** Калькулятор: хранит скорость и передает ее ползунку и карточкам. */
@Composable
fun CalculatorScreen() {
    // 1. Заведите состояние speedKmh со значением 60f: сначала через remember, потом через rememberSaveable
    // 2. Поставьте над карточками SpeedSlider и передайте ему скорость и функцию, которая ее меняет
    // 3. Передайте скорость в HomeScreen: speedKmh.toDouble()
    Column {
        Todo(task = "З2", what = "ползунок скорости")
        HomeScreen(speedKmh = 60.0)
    }
}

@Preview(showBackground = true, widthDp = 360)
@Composable
private fun CalculatorScreenPreview() {
    PokrytieTheme { CalculatorScreen() }
}
