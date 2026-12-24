package ru.unicum.pokrytie

import androidx.lifecycle.SavedStateHandle
import kotlinx.coroutines.CoroutineScope
import kotlinx.coroutines.ExperimentalCoroutinesApi
import kotlinx.coroutines.flow.launchIn
import kotlinx.coroutines.test.StandardTestDispatcher
import org.junit.Assert.assertEquals
import org.junit.Assert.assertNull
import org.junit.Rule
import org.junit.Test
import org.junit.runner.RunWith
import org.robolectric.RobolectricTestRunner
import ru.unicum.pokrytie.core.CarSensors
import ru.unicum.pokrytie.ui.DashboardViewModel

/** Задание З3: модель экрана читает датчики. Время виртуальное: пять секунд проходят мгновенно. */
@OptIn(ExperimentalCoroutinesApi::class)
@RunWith(RobolectricTestRunner::class)
class Z3Test {
    private val clock = StandardTestDispatcher()

    @get:Rule
    val mainClock = MainClock(clock)

    private val sensors = CarSensors((1..100).map { sample(it) })
    private val model by lazy { DashboardViewModel(sensors, SavedStateHandle()) }

    /** Слушатель вместо экрана. */
    private fun listen() = model.reading.launchIn(CoroutineScope(clock))

    private fun waitSeconds(seconds: Double) {
        clock.scheduler.advanceTimeBy((seconds * 1000).toLong())
        clock.scheduler.runCurrent()
    }

    @Test
    fun `сначала null, через секунду первое показание`() {
        assertNull(model.reading.value)
        listen()
        waitSeconds(1.5)
        assertEquals("Секунда первого показания", 1, model.reading.value?.t)
    }

    @Test
    fun `за 5 секунд пришло 5 показаний`() {
        listen()
        waitSeconds(5.5)
        assertEquals("Сколько показаний отправили датчики", 5, sensors.delivered)
        assertEquals("Секунда последнего показания в reading", 5, model.reading.value?.t)
    }

    @Test
    fun `слушателей не осталось – датчики больше не читаются`() {
        val listener = listen()
        waitSeconds(3.5)
        listener.cancel()
        waitSeconds(10.0)
        assertEquals("Сколько показаний отправили датчики", 3, sensors.delivered)
    }

    @Test
    fun `два слушателя получают одни и те же показания`() {
        listen()
        listen()
        waitSeconds(5.5)
        assertEquals("Датчики должны читаться один раз, а не дважды", 5, sensors.delivered)
    }
}
