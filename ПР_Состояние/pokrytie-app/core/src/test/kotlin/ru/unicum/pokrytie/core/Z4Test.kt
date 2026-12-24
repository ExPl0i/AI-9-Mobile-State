package ru.unicum.pokrytie.core

import kotlinx.coroutines.ExperimentalCoroutinesApi
import kotlinx.coroutines.flow.launchIn
import kotlinx.coroutines.flow.onEach
import kotlinx.coroutines.test.TestScope
import kotlinx.coroutines.test.advanceTimeBy
import kotlinx.coroutines.test.runCurrent
import kotlinx.coroutines.test.runTest
import org.junit.Assert.assertEquals
import org.junit.Assert.assertNull
import org.junit.Test

/**
 * Задание З4: состояние бортового экрана.
 *
 * Время здесь виртуальное: advanceTimeBy переводит часы вперед, поэтому минута поездки проходит мгновенно.
 */
@OptIn(ExperimentalCoroutinesApi::class)
class Z4Test {
    private var state: DashboardState = DashboardState.Connecting

    /** Начать чтение датчиков: в state всегда лежит последнее состояние. */
    private fun TestScope.watch(trip: List<Reading>) {
        CarSensors(trip).readings().toDashboardStates().onEach { state = it }.launchIn(backgroundScope)
    }

    private fun TestScope.waitSeconds(seconds: Double) {
        advanceTimeBy((seconds * 1000).toLong())
        runCurrent()
    }

    @Test
    fun `исправное показание не вызывает подозрений`() = assertNull(brokenSensor(sample(1)))

    @Test
    fun `код ошибки -999 выдает датчик температуры дороги`() {
        assertEquals("температура дороги", brokenSensor(sample(1).copy(roadTemp = -999.0)))
    }

    @Test
    fun `невозможные значения остальных датчиков тоже заметны`() {
        assertEquals("скорость", brokenSensor(sample(1).copy(speed = 250.0)))
        assertEquals("проскальзывание", brokenSensor(sample(1).copy(slip = 94.97)))
        assertEquals("температура воздуха", brokenSensor(sample(1).copy(airTemp = -99.9)))
    }

    @Test
    fun `граничные значения допустимы`() {
        assertNull(brokenSensor(sample(1).copy(speed = 0.0, slip = 0.0, airTemp = -60.0, roadTemp = 80.0)))
        assertNull(brokenSensor(sample(1).copy(speed = 200.0, slip = 50.0, airTemp = 60.0, roadTemp = -60.0)))
    }

    @Test
    fun `состояние показания – работа или неисправный датчик`() {
        val broken = sample(2).copy(roadTemp = -999.0)
        assertEquals(DashboardState.Live(sample(1)), stateOf(sample(1)))
        assertEquals(DashboardState.Faulty(broken, "температура дороги"), stateOf(broken))
    }

    @Test
    fun `пока показания идут каждую секунду, данные не устаревают`() = runTest {
        watch((1..30).map { sample(it) })
        repeat(25) { i ->
            waitSeconds(if (i == 0) 1.5 else 1.0)
            assertEquals("через ${i + 1},5 с после начала", DashboardState.Live(sample(i + 1)), state)
        }
    }

    @Test
    fun `на пропуске в 10 секунд данные устаревают, потом экран возвращается в работу`() = runTest {
        watch(listOf(sample(1), sample(2)) + (13..20).map { sample(it) })   // секунд 3–12 нет

        waitSeconds(4.5)
        assertEquals("тишина 2,5 с: еще рано", DashboardState.Live(sample(2)), state)
        waitSeconds(1.0)
        assertEquals("тишина 3,5 с", DashboardState.Stale(sample(2), silentSeconds = 3), state)
        waitSeconds(7.0)
        assertEquals("тишина 10,5 с", DashboardState.Stale(sample(2), silentSeconds = 10), state)
        waitSeconds(1.0)
        assertEquals("связь вернулась", DashboardState.Live(sample(13)), state)
    }

    @Test
    fun `вся поездка из файла – пропуск на 111-й секунде, неисправность на 171-й`() = runTest {
        watch(demoReadings)
        val seen = (1..300).associateWith { second ->
            waitSeconds(if (second == 1) 1.5 else 1.0)
            state
        }
        assertEquals((113..120).toList(), seen.filterValues { it is DashboardState.Stale }.keys.toList())
        assertEquals((171..175).toList(), seen.filterValues { it is DashboardState.Faulty }.keys.toList())
        assertEquals(287, seen.values.count { it is DashboardState.Live })
    }
}
