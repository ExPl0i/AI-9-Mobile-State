package ru.unicum.pokrytie.core.ranee

import ru.unicum.pokrytie.core.*

import org.junit.Assert.assertEquals
import org.junit.Test

/**
 * Занятие Т5.Б1.1, задание З3: сводка по покрытиям.
 *
 * Ожидаемые числа получены в PostgreSQL запросом сервера «Покрытие» GET /api/trips/summary на тех же поездках.
 */
class Z3Test {
    /** Сводка обычными строками, чтобы разницу было легко прочитать. */
    private fun rows(trips: List<Trip>) =
        summary(trips).map { "${it.surface.code}: ${it.trips}, ${it.avgDistance}" }

    private fun trip(id: Int, distance: Double, surfaceName: String) =
        Trip(id, carId = 1, date = "2027-04-01", distance = distance, surface = surface(surfaceName))

    @Test
    fun `сводка совпадает с ответом сервера`() {
        assertEquals(listOf("dirt: 3, 9.2", "dry: 4, 56.5", "snow: 2, 5.6", "wet: 3, 23.8"), rows(demoTrips))
    }

    @Test
    fun `порядок поездок не влияет на сводку`() = assertEquals(rows(demoTrips), rows(demoTrips.reversed()))

    @Test
    fun `покрытия без поездок в сводку не попадают`() {
        assertEquals(listOf("snow: 1, 7.3"), rows(listOf(trip(1, 7.25, "SNOW"))))
    }

    @Test
    fun `средний пробег округляется до одного знака`() {
        assertEquals(listOf("wet: 2, 10.1"), rows(listOf(trip(1, 10.0, "WET"), trip(2, 10.1, "WET"))))
    }

    @Test
    fun `для пустого журнала сводка пустая`() = assertEquals(emptyList<String>(), rows(emptyList()))
}
