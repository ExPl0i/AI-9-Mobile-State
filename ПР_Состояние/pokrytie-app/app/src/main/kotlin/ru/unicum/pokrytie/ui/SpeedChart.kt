package ru.unicum.pokrytie.ui

import androidx.compose.foundation.Canvas
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.drawscope.DrawScope
import androidx.compose.ui.semantics.contentDescription
import androidx.compose.ui.semantics.semantics
import androidx.compose.ui.unit.dp
import ru.unicum.pokrytie.core.movingAverage

// Задание повышенной сложности 3. Все нужные команды import уже стоят в начале файла

/** График скорости: бледная линия – показания, яркая – скользящее среднее по [window] показаниям. */
@Composable
fun SpeedChart(speeds: List<Double>, window: Int = 5, limit: Int = 60) {
    // Canvas(modifier = Modifier.fillMaxWidth().height(120.dp)) { ... }
    // Внутри известны size.width и size.height, линию рисует drawLine(цвет, начало, конец, strokeWidth = 2.dp.toPx())
    // Точка (0, 0) – левый верхний угол, поэтому большая скорость ближе к нулю
    Todo(task = "повышенная сложность", what = "график скорости")
}
