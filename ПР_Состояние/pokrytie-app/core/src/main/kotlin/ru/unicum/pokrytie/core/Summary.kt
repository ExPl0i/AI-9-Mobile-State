package ru.unicum.pokrytie.core

// Готовый файл: занятие Т5.Б1.1, задание З3

/**
 * Сводка по покрытиям: число поездок и средний пробег.
 *
 * Строки идут по коду покрытия в алфавитном порядке, как в ответе сервера GET /api/trips/summary.
 * Покрытий, по которым не ездили, в сводке нет.
 */
fun summary(trips: List<Trip>): List<SurfaceSummary> =
    trips
        .groupBy { it.surface }
        .map { (surface, group) ->
            SurfaceSummary(
                surface = surface,
                trips = group.size,
                avgDistance = roundToTenth(group.sumOf { it.distance } / group.size),
            )
        }
        .sortedBy { it.surface.code }
