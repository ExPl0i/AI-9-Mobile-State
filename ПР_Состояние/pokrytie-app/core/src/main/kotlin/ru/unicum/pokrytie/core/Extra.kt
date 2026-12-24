package ru.unicum.pokrytie.core

import java.util.Locale

// Готовый файл: занятие Т5.Б1.1, повышенная сложность

private val RUSSIAN: Locale = Locale.forLanguageTag("ru")

/**
 * Расстояние для показа на экране: до километра в метрах («35,4 м»),
 * от километра в километрах («1,25 км»).
 */
fun Double.toMetersText(): String =
    if (this < 1000) "%.1f м".format(RUSSIAN, this)
    else "%.2f км".format(RUSSIAN, this / 1000)

/**
 * Остановочный путь: за время реакции автомобиль едет с прежней скоростью, потом тормозит.
 */
fun stoppingDistance(speedKmh: Double, surface: Surface, reactionSeconds: Double = 1.0): Double {
    require(reactionSeconds >= 0) { "Время реакции не может быть отрицательным: $reactionSeconds" }
    return speedKmh / 3.6 * reactionSeconds + brakingDistance(speedKmh, surface)
}
