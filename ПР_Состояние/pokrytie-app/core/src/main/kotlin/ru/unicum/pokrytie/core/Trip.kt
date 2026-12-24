package ru.unicum.pokrytie.core

import kotlin.math.roundToLong

// Готовый файл: модели данных и поездки для примера. Менять не нужно.

/** Поездка из журнала. Те же поля, что в ответе сервера GET /api/trips. */
data class Trip(
    val id: Int,
    val carId: Int,
    val date: String,          // ГГГГ-ММ-ДД
    val distance: Double,      // километры
    val surface: Surface,
    val note: String = "",
)

/** Строка сводки: сколько поездок было по покрытию и какой у них средний пробег. */
data class SurfaceSummary(
    val surface: Surface,
    val trips: Int,
    val avgDistance: Double,   // километры, с округлением до 0,1
)

/** Округление до одного знака после запятой: 23.7666… → 23.8. */
fun roundToTenth(value: Double): Double = (value * 10).roundToLong() / 10.0
