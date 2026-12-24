package ru.unicum.pokrytie.ui

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.FilterChip
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.alpha
import androidx.compose.ui.unit.dp
import ru.unicum.pokrytie.core.Car
import ru.unicum.pokrytie.core.Reading
import ru.unicum.pokrytie.core.brokenSensor
import java.util.Locale

// Готовый файл: части бортового экрана. Они ничего не хранят, а показывают то, что им передали. Менять не нужно.

private val RUSSIAN: Locale = Locale.forLanguageTag("ru")

/** Полоса с сообщением. Тревожное сообщение выделено красным. */
@Composable
fun StatusMessage(text: String, alarm: Boolean = false) {
    val colors = MaterialTheme.colorScheme
    Card(
        modifier = Modifier.fillMaxWidth(),
        colors = if (alarm) CardDefaults.cardColors(colors.errorContainer, colors.onErrorContainer) else CardDefaults.cardColors(),
    ) {
        Text(text = text, modifier = Modifier.padding(16.dp), style = MaterialTheme.typography.titleMedium)
    }
}

/** Показания датчиков. С [faded] = true они бледнее: так выглядят данные, которым нельзя верить. */
@Composable
fun ReadingPanel(reading: Reading, faded: Boolean = false) {
    val broken = brokenSensor(reading)
    Card(modifier = Modifier.fillMaxWidth().alpha(if (faded) 0.45f else 1f)) {
        Column(modifier = Modifier.padding(16.dp), verticalArrangement = Arrangement.spacedBy(12.dp)) {
            Value("скорость", "%.0f км/ч", reading.speed, broken)
            Value("температура дороги", "%.1f °C", reading.roadTemp, broken)
            Value("температура воздуха", "%.1f °C", reading.airTemp, broken)
            Value("проскальзывание", "%.1f %%", reading.slip, broken)
            Text("секунда поездки ${reading.t}", style = MaterialTheme.typography.bodySmall)
        }
    }
}

/** Строка панели. У неисправного датчика вместо числа стоит прочерк. */
@Composable
private fun Value(name: String, format: String, value: Double, broken: String?) {
    Row(
        modifier = Modifier.fillMaxWidth(),
        horizontalArrangement = Arrangement.spacedBy(12.dp),
        verticalAlignment = Alignment.CenterVertically,
    ) {
        Text(name, modifier = Modifier.weight(1f))   // при крупном шрифте переносится название, а не число
        Text(if (name == broken) "–" else format.format(RUSSIAN, value), style = MaterialTheme.typography.titleLarge)
    }
}

/** Выбор автомобиля: нажатый вариант сообщается через [onSelect]. */
@Composable
fun CarChooser(cars: List<Car>, selectedId: Int, onSelect: (Int) -> Unit) {
    Row(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
        cars.forEach { car ->
            FilterChip(selected = car.id == selectedId, onClick = { onSelect(car.id) }, label = { Text(car.name) })
        }
    }
}
