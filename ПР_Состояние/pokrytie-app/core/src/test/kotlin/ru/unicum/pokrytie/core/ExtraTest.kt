package ru.unicum.pokrytie.core

import kotlinx.coroutines.flow.asFlow
import kotlinx.coroutines.flow.last
import kotlinx.coroutines.flow.toList
import kotlinx.coroutines.test.runTest
import org.junit.Assert.assertArrayEquals
import org.junit.Assert.assertEquals
import org.junit.Assert.assertThrows
import org.junit.Test

/** Задания повышенной сложности: speedHistory и movingAverage. */
class ExtraTest {
    private fun check(expected: List<Double>, actual: List<Double>) =
        assertArrayEquals(expected.toDoubleArray(), actual.toDoubleArray(), 1e-9)

    private val trip = (1..100).map { sample(it).copy(speed = it.toDouble()) }

    @Test
    fun `история скорости растет по одному показанию`() = runTest {
        assertEquals(listOf(emptyList(), listOf(1.0), listOf(1.0, 2.0)), trip.take(2).asFlow().speedHistory().toList())
    }

    @Test
    fun `в истории только последние 60 показаний`() = runTest {
        assertEquals((41..100).map { it.toDouble() }, trip.asFlow().speedHistory().last())
    }

    @Test
    fun `среднее по трем числам`() = check(listOf(10.0, 15.0, 20.0, 30.0), movingAverage(listOf(10.0, 20.0, 30.0, 40.0), 3))

    @Test
    fun `окно 1 ничего не меняет, пустой список остается пустым`() {
        check(listOf(5.0, 7.0), movingAverage(listOf(5.0, 7.0), 1))
        check(emptyList(), movingAverage(emptyList(), 5))
    }

    @Test
    fun `окно меньше 1 отклоняется`() {
        assertThrows(IllegalArgumentException::class.java) { movingAverage(listOf(1.0), 0) }
    }
}
