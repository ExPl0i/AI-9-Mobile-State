package ru.unicum.pokrytie.core

import kotlinx.coroutines.ExperimentalCoroutinesApi
import kotlinx.coroutines.delay
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.transformLatest

/** Состояние бортового экрана. Других вариантов нет, поэтому when по нему не требует else. */
sealed interface DashboardState {
    /** Ни одного показания еще не было. */
    data object Connecting : DashboardState

    /** Показания приходят, датчики исправны. */
    data class Live(val reading: Reading) : DashboardState

    /** Показаний нет уже [silentSeconds] секунд, на экране последние известные. */
    data class Stale(val reading: Reading, val silentSeconds: Int) : DashboardState

    /** Показания приходят, но датчик [sensor] прислал невозможное значение. */
    data class Faulty(val reading: Reading, val sensor: String) : DashboardState
}

/** Через сколько секунд тишины данные считаются устаревшими. */
const val STALE_AFTER_SECONDS = 3

// Задание З4. Проверка: gradlew z4

/** Название датчика, который прислал невозможное значение, или null, если все исправны. */
fun brokenSensor(reading: Reading): String? =
    TODO("задание З4, функция brokenSensor")

/** Состояние сразу после того, как пришло показание. */
fun stateOf(reading: Reading): DashboardState =
    TODO("задание З4, функция stateOf")

/**
 * Превращает поток показаний в поток состояний.
 *
 * Новое показание отменяет ожидание предыдущего: если оно пришло вовремя, до Stale дело не доходит.
 */
@OptIn(ExperimentalCoroutinesApi::class)
fun Flow<Reading>.toDashboardStates(): Flow<DashboardState> =
    // transformLatest { reading ->
    //     1. отправить состояние показания: emit(...)
    //     2. подождать STALE_AFTER_SECONDS секунд: delay(...)
    //     3. раз в секунду отправлять Stale с растущим числом секунд
    // }
    TODO("задание З4, функция toDashboardStates")
