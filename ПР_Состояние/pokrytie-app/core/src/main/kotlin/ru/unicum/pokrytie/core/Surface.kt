package ru.unicum.pokrytie.core

// Готовый файл: занятие Т5.Б1.1, задание З1

/**
 * Тип дорожного покрытия.
 *
 * @property code код, которым покрытие обозначает сервер «Покрытие»: "dry", "wet", "dirt", "snow"
 * @property title название для человека
 * @property friction коэффициент сцепления шин с дорогой
 */
enum class Surface(val code: String, val title: String, val friction: Double) {
    DRY("dry", "сухой асфальт", 0.7),
    WET("wet", "мокрый асфальт", 0.4),
    DIRT("dirt", "грунт", 0.5),
    SNOW("snow", "снег и лед", 0.15),
}

/** Покрытие по коду сервера. Если такого кода нет, возвращает null. */
fun surfaceFromCode(code: String): Surface? =
    Surface.entries.find { it.code == code }
