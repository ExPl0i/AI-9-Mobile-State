package ru.unicum.pokrytie.core

import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.runningFold

// Задания повышенной сложности. Проверка: gradlew extra

/** Скорости за последние [limit] показаний, от старых к новым. Первым приходит пустой список. */
fun Flow<Reading>.speedHistory(limit: Int = 60): Flow<List<Double>> =
    TODO("повышенная сложность 1, функция speedHistory")   // пригодится runningFold

/**
 * Скользящее среднее: каждое число заменяется средним из него самого и предыдущих, всего не больше [window] чисел.
 */
fun movingAverage(values: List<Double>, window: Int): List<Double> =
    TODO("повышенная сложность 2, функция movingAverage")
