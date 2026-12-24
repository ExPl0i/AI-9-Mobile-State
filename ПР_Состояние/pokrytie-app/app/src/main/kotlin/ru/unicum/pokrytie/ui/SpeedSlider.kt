package ru.unicum.pokrytie.ui

import androidx.compose.material3.Slider
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier

// Готовый файл. Менять не нужно.

/**
 * Ползунок скорости от 0 до 120 км/ч с шагом 5.
 *
 * Скорость он не хранит: показывает [speedKmh], а о движении пальца сообщает через [onSpeedChange].
 */
@Suppress("DEPRECATION")   // у Slider появился второй вариант с другими параметрами, нам удобнее этот
@Composable
fun SpeedSlider(speedKmh: Float, onSpeedChange: (Float) -> Unit, modifier: Modifier = Modifier) {
    Slider(
        value = speedKmh,
        onValueChange = onSpeedChange,
        valueRange = 0f..120f,
        steps = 23,   // промежуточных делений между 0 и 120
        modifier = modifier,
    )
}
