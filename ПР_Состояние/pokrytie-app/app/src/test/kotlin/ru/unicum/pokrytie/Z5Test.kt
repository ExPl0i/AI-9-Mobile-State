package ru.unicum.pokrytie

import androidx.compose.runtime.CompositionLocalProvider
import androidx.compose.ui.test.ComposeUiTestConfig
import androidx.compose.ui.test.assertCountEquals
import androidx.compose.ui.test.assertIsDisplayed
import androidx.compose.ui.test.junit4.v2.createComposeRule
import androidx.compose.ui.test.onAllNodesWithText
import androidx.compose.ui.test.onNodeWithText
import androidx.lifecycle.Lifecycle
import androidx.lifecycle.LifecycleOwner
import androidx.lifecycle.LifecycleRegistry
import androidx.lifecycle.SavedStateHandle
import androidx.lifecycle.compose.LocalLifecycleOwner
import androidx.lifecycle.viewModelScope
import kotlinx.coroutines.ExperimentalCoroutinesApi
import kotlinx.coroutines.cancel
import kotlinx.coroutines.test.StandardTestDispatcher
import org.junit.After
import org.junit.Assert.assertEquals
import org.junit.Assert.assertTrue
import org.junit.Rule
import org.junit.Test
import org.junit.rules.RuleChain
import org.junit.runner.RunWith
import org.robolectric.RobolectricTestRunner
import ru.unicum.pokrytie.core.CarSensors
import ru.unicum.pokrytie.core.DashboardState
import ru.unicum.pokrytie.ui.DashboardContent
import ru.unicum.pokrytie.ui.DashboardScreen
import ru.unicum.pokrytie.ui.DashboardViewModel

/** Задание З5: бортовой экран. Часы экрана и часы датчиков здесь общие и виртуальные. */
@OptIn(ExperimentalCoroutinesApi::class)
@RunWith(RobolectricTestRunner::class)
class Z5Test {
    private val clock = StandardTestDispatcher()
    private val screen = createComposeRule(ComposeUiTestConfig(effectContext = clock))

    @get:Rule
    val rules: RuleChain = RuleChain.outerRule(MainClock(clock)).around(screen)

    /** Жизненный цикл, которым управляет тест: STARTED – экран виден, CREATED – приложение свернуто. */
    private val phone = object : LifecycleOwner {
        override val lifecycle = LifecycleRegistry.createUnsafe(this)
    }
    private val sensors = CarSensors((1..100).map { sample(it) })

    private val model by lazy { DashboardViewModel(sensors, SavedStateHandle()) }

    /** Остановить модель после теста: иначе бесконечная поездка не даст ему закончиться. */
    @After
    fun stopModel() = model.viewModelScope.cancel()

    private fun openDashboard() {
        phone.lifecycle.currentState = Lifecycle.State.RESUMED
        screen.setContent {
            CompositionLocalProvider(LocalLifecycleOwner provides phone) { DashboardScreen(model) }
        }
    }

    private fun waitSeconds(seconds: Double) {
        screen.mainClock.advanceTimeBy((seconds * 1000).toLong())
        screen.waitForIdle()
    }

    @Test
    fun `подключение`() {
        screen.setContent { DashboardContent(DashboardState.Connecting) }
        screen.onNodeWithText("Подключаемся к автомобилю…").assertIsDisplayed()
    }

    @Test
    fun `работа – показания без тревоги`() {
        screen.setContent { DashboardContent(DashboardState.Live(sample(1))) }
        screen.onNodeWithText("22 км/ч").assertIsDisplayed()
        screen.onAllNodesWithText("Данные устарели", substring = true).assertCountEquals(0)
        screen.onAllNodesWithText("Неисправен датчик", substring = true).assertCountEquals(0)
    }

    @Test
    fun `данные устарели – сообщение и последние показания`() {
        screen.setContent { DashboardContent(DashboardState.Stale(sample(1), silentSeconds = 7)) }
        screen.onNodeWithText("Данные устарели: нет показаний 7 с").assertIsDisplayed()
        screen.onNodeWithText("22 км/ч").assertIsDisplayed()
    }

    @Test
    fun `неисправный датчик – его имя и показания остальных`() {
        val reading = sample(1).copy(roadTemp = -999.0)
        screen.setContent { DashboardContent(DashboardState.Faulty(reading, "температура дороги")) }
        screen.onNodeWithText("Неисправен датчик: температура дороги").assertIsDisplayed()
        screen.onNodeWithText("22 км/ч").assertIsDisplayed()
        screen.onAllNodesWithText("-999", substring = true).assertCountEquals(0)
    }

    @Test
    fun `экран показывает состояние модели`() {
        openDashboard()
        screen.onNodeWithText("Подключаемся к автомобилю…").assertIsDisplayed()
        waitSeconds(3.5)
        screen.onNodeWithText("секунда поездки 3").assertIsDisplayed()
    }

    @Test
    fun `в фоне счетчик показаний не растет, после возврата растет снова`() {
        openDashboard()
        waitSeconds(3.5)
        phone.lifecycle.currentState = Lifecycle.State.CREATED      // свернули
        waitSeconds(10.0)                                           // 5 секунд запаса на поворот уже прошли
        val afterHide = sensors.delivered
        waitSeconds(20.0)
        assertEquals("Датчики читаются, хотя экрана не видно", afterHide, sensors.delivered)

        phone.lifecycle.currentState = Lifecycle.State.RESUMED      // вернулись
        waitSeconds(5.0)
        assertTrue("После возврата чтение не началось", sensors.delivered > afterHide)
    }

    @Test
    fun `короткое исчезновение экрана, как при повороте, чтение не прерывает`() {
        openDashboard()
        waitSeconds(3.5)
        phone.lifecycle.currentState = Lifecycle.State.CREATED
        waitSeconds(2.0)
        assertEquals("За 2 секунды без экрана должны прийти еще 2 показания", 5, sensors.delivered)
    }
}
