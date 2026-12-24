package ru.unicum.pokrytie.core.ranee

import ru.unicum.pokrytie.core.*

import org.junit.Assert.assertEquals
import org.junit.Assert.assertThrows
import org.junit.Test

/** Занятие Т5.Б1.1, задание З2: тормозной путь. */
class Z2Test {
    @Test
    fun `сухой асфальт, 60 км в час`() = assertEquals(20.2, brakingDistance(60.0, surface("DRY")), 0.05)

    @Test
    fun `мокрый асфальт, 60 км в час`() = assertEquals(35.4, brakingDistance(60.0, surface("WET")), 0.05)

    @Test
    fun `грунт, 60 км в час`() = assertEquals(28.3, brakingDistance(60.0, surface("DIRT")), 0.05)

    @Test
    fun `снег и лед, 60 км в час`() = assertEquals(94.4, brakingDistance(60.0, surface("SNOW")), 0.05)

    @Test
    fun `вдвое большая скорость дает вчетверо больший путь`() {
        val slow = brakingDistance(45.0, surface("DRY"))
        val fast = brakingDistance(90.0, surface("DRY"))
        assertEquals(4.0, fast / slow, 1e-9)
    }

    @Test
    fun `стоящему автомобилю тормозить не нужно`() = assertEquals(0.0, brakingDistance(0.0, surface("DRY")), 0.0)

    @Test
    fun `отрицательная скорость отклоняется`() {
        assertThrows(IllegalArgumentException::class.java) { brakingDistance(-1.0, surface("DRY")) }
    }
}
