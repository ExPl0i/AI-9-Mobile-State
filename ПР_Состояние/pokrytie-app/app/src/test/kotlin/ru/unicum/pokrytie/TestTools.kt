package ru.unicum.pokrytie

import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.ExperimentalCoroutinesApi
import kotlinx.coroutines.test.TestDispatcher
import kotlinx.coroutines.test.resetMain
import kotlinx.coroutines.test.setMain
import org.junit.rules.TestWatcher
import org.junit.runner.Description
import ru.unicum.pokrytie.core.Reading
import ru.unicum.pokrytie.core.demoReadings

/** Исправное показание для тестов: первая строка поездки с нужной секундой. */
fun sample(t: Int): Reading = demoReadings.first().copy(t = t)

/** На время теста сопрограммы главного потока работают по виртуальным часам [dispatcher]. */
@OptIn(ExperimentalCoroutinesApi::class)
class MainClock(private val dispatcher: TestDispatcher) : TestWatcher() {
    override fun starting(description: Description) = Dispatchers.setMain(dispatcher)
    override fun finished(description: Description) = Dispatchers.resetMain()
}
