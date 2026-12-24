package ru.unicum.pokrytie.core

// Готовый файл: занятие Т5.Б1.1, задание З2

/** Ускорение свободного падения, м/с². */
const val GRAVITY = 9.81

/**
 * Тормозной путь в метрах: s = v² / (2 · μ · g), где v – скорость в метрах в секунду.
 *
 * @param speedKmh скорость в километрах в час, не меньше нуля
 * @throws IllegalArgumentException если скорость отрицательная
 */
fun brakingDistance(speedKmh: Double, surface: Surface): Double {
    require(speedKmh >= 0) { "Скорость не может быть отрицательной: $speedKmh" }
    val speed = speedKmh / 3.6
    return speed * speed / (2 * surface.friction * GRAVITY)
}
