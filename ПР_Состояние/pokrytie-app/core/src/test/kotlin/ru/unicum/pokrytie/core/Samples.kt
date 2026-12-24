package ru.unicum.pokrytie.core

/** Исправное показание для тестов: первая строка поездки с нужной секундой. */
fun sample(t: Int): Reading = demoReadings.first().copy(t = t)
