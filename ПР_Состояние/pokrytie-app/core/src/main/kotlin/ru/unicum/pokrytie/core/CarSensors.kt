package ru.unicum.pokrytie.core

import kotlinx.coroutines.delay
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.flow

// Готовый файл. Менять не нужно.

/**
 * Заменяет датчики автомобиля: раз в секунду выдает следующую строку поездки.
 *
 * Если в файле пропущены секунды, пауза между показаниями такая же длинная: связь с автомобилем пропала.
 * Поездка идет по кругу. Когда чтение остановили и начали снова, она продолжается с того же места.
 */
class CarSensors(private val trip: List<Reading> = demoReadings) {
    private var next = 0

    /** Сколько показаний отправлено. По этому счетчику видно, читает ли кто-нибудь датчики. */
    var delivered = 0
        private set

    fun readings(): Flow<Reading> = flow {
        while (true) {
            val reading = trip[next]
            val previousSecond = if (next == 0) reading.t - 1 else trip[next - 1].t
            delay((reading.t - previousSecond) * 1000L)
            next = (next + 1) % trip.size
            delivered++
            emit(reading)
        }
    }
}
