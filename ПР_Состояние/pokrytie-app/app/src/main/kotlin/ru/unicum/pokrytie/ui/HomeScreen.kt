package ru.unicum.pokrytie.ui

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import ru.unicum.pokrytie.core.Surface
import ru.unicum.pokrytie.core.brakingDistance
import kotlin.math.roundToInt

// Готовый файл: занятие Т5.Б1.1, задание З5

/** Главный экран: тормозной путь на четырех покрытиях, от короткого к длинному. */
@Composable
fun HomeScreen(speedKmh: Double, modifier: Modifier = Modifier) {
    Column(
        modifier = modifier.fillMaxWidth().padding(16.dp),
        verticalArrangement = Arrangement.spacedBy(12.dp),
    ) {
        Text(text = "Тормозной путь", style = MaterialTheme.typography.headlineMedium)
        Text(text = "Скорость ${speedKmh.roundToInt()} км/ч", style = MaterialTheme.typography.bodyLarge)
        Surface.entries
            .sortedBy { brakingDistance(speedKmh, it) }
            .forEach { SurfaceCard(surface = it, distanceMeters = brakingDistance(speedKmh, it)) }
    }
}

@Preview(showBackground = true, widthDp = 360)
@Composable
private fun HomeScreenPreview() {
    PokrytieTheme { HomeScreen(speedKmh = 60.0) }
}
