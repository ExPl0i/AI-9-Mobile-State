package ru.unicum.pokrytie.ui

import androidx.compose.foundation.isSystemInDarkTheme
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.darkColorScheme
import androidx.compose.material3.lightColorScheme
import androidx.compose.runtime.Composable
import androidx.compose.ui.graphics.Color

// Готовый файл: цвета сервиса «Покрытие» из Темы 4. Подробно о теме оформления – на занятии Т5.Б2.1.

private val LightColors = lightColorScheme(
    primary = Color(0xFF1F63C9),
    onPrimary = Color.White,
    secondaryContainer = Color(0xFFD3E4FF),        // выбранный вариант и пустая часть ползунка
    onSecondaryContainer = Color(0xFF0F1B2D),
    background = Color.White,
    onBackground = Color(0xFF0F1B2D),
    surface = Color.White,
    onSurface = Color(0xFF0F1B2D),
    surfaceVariant = Color(0xFFEAF2FF),
    surfaceContainerHighest = Color(0xFFEAF2FF),   // фон карточек Card
    onSurfaceVariant = Color(0xFF0F1B2D),
)

private val DarkColors = darkColorScheme(
    primary = Color(0xFF4C9BFF),
    onPrimary = Color(0xFF0F1B2D),
    secondaryContainer = Color(0xFF2B446B),
    onSecondaryContainer = Color(0xFFEAF2FF),
    background = Color(0xFF0F1B2D),
    onBackground = Color(0xFFEAF2FF),
    surface = Color(0xFF0F1B2D),
    onSurface = Color(0xFFEAF2FF),
    surfaceVariant = Color(0xFF1C2E4A),
    surfaceContainerHighest = Color(0xFF1C2E4A),
    onSurfaceVariant = Color(0xFFEAF2FF),
)

@Composable
fun PokrytieTheme(dark: Boolean = isSystemInDarkTheme(), content: @Composable () -> Unit) {
    MaterialTheme(colorScheme = if (dark) DarkColors else LightColors, content = content)
}
