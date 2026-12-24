package ru.unicum.pokrytie.core.ranee

import ru.unicum.pokrytie.core.*

import org.junit.Assert.assertEquals
import org.junit.Assert.assertThrows
import org.junit.Test

/** Занятие Т5.Б1.1, задания повышенной сложности: toMetersText и stoppingDistance. */
class ExtraTest {
    @Test
    fun `до километра расстояние в метрах с запятой`() {
        assertEquals("35,4 м", 35.3937.toMetersText())
        assertEquals("0,0 м", 0.0.toMetersText())
    }

    @Test
    fun `от километра расстояние в километрах`() {
        assertEquals("1,00 км", 1000.0.toMetersText())
        assertEquals("1,25 км", 1254.0.toMetersText())
    }

    @Test
    fun `за секунду реакции автомобиль проезжает 16,7 м`() {
        val reaction = stoppingDistance(60.0, surface("DRY")) - brakingDistance(60.0, surface("DRY"))
        assertEquals(16.7, reaction, 0.05)
    }

    @Test
    fun `при нулевой реакции остается тормозной путь`() {
        assertEquals(35.4, stoppingDistance(60.0, surface("WET"), reactionSeconds = 0.0), 0.05)
    }

    @Test
    fun `отрицательное время реакции отклоняется`() {
        assertThrows(IllegalArgumentException::class.java) {
            stoppingDistance(60.0, surface("DRY"), reactionSeconds = -0.5)
        }
    }
}
