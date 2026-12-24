package ru.unicum.pokrytie

import androidx.lifecycle.Lifecycle.State.CREATED
import androidx.lifecycle.Lifecycle.State.RESUMED
import androidx.test.core.app.ActivityScenario
import org.junit.Assert.assertEquals
import org.junit.Before
import org.junit.Test
import org.junit.runner.RunWith
import org.robolectric.RobolectricTestRunner

/** Задание З1: журнал событий жизненного цикла. Экран здесь настоящий, MainActivity. */
@RunWith(RobolectricTestRunner::class)
class Z1Test {
    @Before
    fun clearJournal() = EventLog.clear()

    /** Запустить приложение, выполнить действие и вернуть события, которые оно вызвало. */
    private fun eventsOf(action: (ActivityScenario<MainActivity>) -> Unit): List<String> =
        ActivityScenario.launch(MainActivity::class.java).use { app ->
            EventLog.clear()
            action(app)
            EventLog.events.toList()
        }

    @Test
    fun `запуск приложения`() {
        ActivityScenario.launch(MainActivity::class.java).use {
            assertEquals(listOf("onCreate", "onStart", "onResume"), EventLog.events.toList())
        }
    }

    @Test
    fun `приложение свернули`() {
        assertEquals(listOf("onPause", "onStop"), eventsOf { it.moveToState(CREATED) })
    }

    @Test
    fun `приложение свернули и вернулись`() {
        val events = eventsOf {
            it.moveToState(CREATED)
            it.moveToState(RESUMED)
        }
        assertEquals(listOf("onPause", "onStop", "onStart", "onResume"), events)
    }

    @Test
    fun `телефон повернули`() {
        assertEquals(
            listOf("onPause", "onStop", "onDestroy", "onCreate", "onStart", "onResume"),
            eventsOf { it.recreate() },
        )
    }
}
