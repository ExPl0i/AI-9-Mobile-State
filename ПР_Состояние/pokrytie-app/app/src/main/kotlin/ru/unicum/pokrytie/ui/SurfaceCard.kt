package ru.unicum.pokrytie.ui

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Card
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import ru.unicum.pokrytie.core.Surface
import java.util.Locale

// Готовый файл: занятие Т5.Б1.1, задание З4

private val RUSSIAN: Locale = Locale.forLanguageTag("ru")

/** Карточка покрытия: название слева, тормозной путь справа. */
@Composable
fun SurfaceCard(surface: Surface, distanceMeters: Double, modifier: Modifier = Modifier) {
    Card(modifier = modifier.fillMaxWidth()) {
        Row(
            modifier = Modifier.fillMaxWidth().padding(16.dp),
            horizontalArrangement = Arrangement.SpaceBetween,
            verticalAlignment = Alignment.CenterVertically,
        ) {
            Text(text = surface.title, style = MaterialTheme.typography.titleMedium)
            Text(
                text = "%.1f м".format(RUSSIAN, distanceMeters),
                style = MaterialTheme.typography.titleLarge,
                fontWeight = FontWeight.Bold,
            )
        }
    }
}

@Preview(showBackground = true, widthDp = 360)
@Composable
private fun SurfaceCardPreview() {
    PokrytieTheme { SurfaceCard(surface = Surface.WET, distanceMeters = 35.39) }
}
