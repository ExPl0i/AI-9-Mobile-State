package ru.unicum.pokrytie.core.ranee

import ru.unicum.pokrytie.core.*

import org.junit.Assert.assertEquals
import org.junit.Assert.assertNull
import org.junit.Test

/** Занятие Т5.Б1.1, задание З1: перечисление Surface и функция surfaceFromCode. */
class Z1Test {
    @Test
    fun `в перечислении четыре покрытия`() {
        assertEquals(setOf("DRY", "WET", "DIRT", "SNOW"), Surface.entries.map { it.name }.toSet())
    }

    @Test
    fun `у каждого покрытия код сервера`() {
        assertEquals("dry", surface("DRY").code)
        assertEquals("wet", surface("WET").code)
        assertEquals("dirt", surface("DIRT").code)
        assertEquals("snow", surface("SNOW").code)
    }

    @Test
    fun `у каждого покрытия название`() {
        assertEquals("сухой асфальт", surface("DRY").title)
        assertEquals("мокрый асфальт", surface("WET").title)
        assertEquals("грунт", surface("DIRT").title)
        assertEquals("снег и лед", surface("SNOW").title)
    }

    @Test
    fun `у каждого покрытия коэффициент сцепления`() {
        assertEquals(0.7, surface("DRY").friction, 1e-9)
        assertEquals(0.4, surface("WET").friction, 1e-9)
        assertEquals(0.5, surface("DIRT").friction, 1e-9)
        assertEquals(0.15, surface("SNOW").friction, 1e-9)
    }

    @Test
    fun `покрытие находится по коду`() {
        for (code in listOf("dry", "wet", "dirt", "snow")) {
            assertEquals("Неверное покрытие для кода $code", code, surfaceFromCode(code)?.code)
        }
    }

    @Test
    fun `для неизвестного кода возвращается null, а не ошибка`() {
        for (code in listOf("ice", "", "DRY", " wet")) {
            assertNull("Для кода \"$code\" покрытия нет", surfaceFromCode(code))
        }
    }
}
