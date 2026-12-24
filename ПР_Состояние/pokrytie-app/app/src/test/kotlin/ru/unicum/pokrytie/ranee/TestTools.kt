package ru.unicum.pokrytie.ranee

import ru.unicum.pokrytie.core.Surface

/** Покрытие по имени в перечислении. Если ученик его еще не добавил, тест объясняет, чего не хватает. */
fun surface(name: String): Surface =
    Surface.entries.find { it.name == name }
        ?: throw AssertionError("В перечислении Surface нет значения $name (занятие Т5.Б1.1, задание З1)")
