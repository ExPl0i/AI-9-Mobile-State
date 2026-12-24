package ru.unicum.pokrytie.core

// Готовый файл. Менять не нужно.

/** Автомобиль из парка. */
data class Car(val id: Int, val name: String, val plate: String)

val demoCars = listOf(
    Car(1, "Газель-1", "А123ВС142"),
    Car(2, "Газель-2", "К456МН42"),
)
