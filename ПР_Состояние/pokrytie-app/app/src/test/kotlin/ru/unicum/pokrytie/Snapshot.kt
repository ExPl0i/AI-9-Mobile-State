package ru.unicum.pokrytie

import android.graphics.Bitmap
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.width
import androidx.compose.material3.Surface
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.asAndroidBitmap
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.semantics.SemanticsActions
import androidx.compose.ui.test.SemanticsMatcher
import androidx.compose.ui.test.captureToImage
import androidx.compose.ui.test.junit4.StateRestorationTester
import androidx.compose.ui.test.junit4.v2.createComposeRule
import androidx.compose.ui.test.onFirst
import androidx.compose.ui.test.onNodeWithTag
import androidx.compose.ui.test.onNodeWithText
import androidx.compose.ui.test.performClick
import androidx.compose.ui.test.performSemanticsAction
import androidx.compose.ui.unit.dp
import org.junit.Before
import org.junit.Rule
import org.junit.Test
import org.junit.runner.RunWith
import org.robolectric.RobolectricTestRunner
import org.robolectric.annotation.Config
import ru.unicum.pokrytie.core.DashboardState
import ru.unicum.pokrytie.core.demoReadings
import ru.unicum.pokrytie.primery.Counters
import ru.unicum.pokrytie.primery.Passengers
import ru.unicum.pokrytie.ui.AppScreen
import ru.unicum.pokrytie.ui.DashboardContent
import ru.unicum.pokrytie.ui.PokrytieTheme
import ru.unicum.pokrytie.ui.SpeedChart
import java.io.File

/**
 * Снимки экрана без телефона: gradlew snapshot. Картинки появляются в папке app/build/snapshots.
 * Это не проверка заданий, а способ увидеть экран, если рядом нет телефона и эмулятора.
 */
@RunWith(RobolectricTestRunner::class)
class Snapshot {
    @get:Rule
    val screen = createComposeRule()

    @Before
    fun clearJournal() = EventLog.clear()

    private fun save(name: String) {
        val folder = File(System.getProperty("snapshots.dir") ?: "build/snapshots").apply { mkdirs() }
        val bitmap = screen.onNodeWithTag("снимок").captureToImage().asAndroidBitmap()
        File(folder, "$name.png").outputStream().use { bitmap.compress(Bitmap.CompressFormat.PNG, 100, it) }
    }

    /** Приложение целиком: открыть раздел [section], передвинуть ползунок на [speed], сохранить снимок. */
    private fun saveApp(name: String, section: String? = null, speed: Float? = null, dark: Boolean = false) {
        screen.setContent { Box(Modifier.testTag("снимок")) { PokrytieTheme(dark = dark) { AppScreen() } } }
        if (section != null) screen.onNodeWithText(section).performClick()
        val slider = screen.onAllNodes(SemanticsMatcher.keyIsDefined(SemanticsActions.SetProgress))
        if (speed != null && slider.fetchSemanticsNodes().isNotEmpty()) {
            slider.onFirst().performSemanticsAction(SemanticsActions.SetProgress) { val _ = it(speed) }
        }
        save(name)
    }

    private fun saveDashboard(name: String, state: DashboardState, speeds: List<Double> = emptyList()) {
        screen.setContent {
            Box(Modifier.testTag("снимок")) {
                PokrytieTheme(dark = false) {
                    Surface(Modifier.width(360.dp)) { 
                        Column(Modifier.padding(16.dp), verticalArrangement = Arrangement.spacedBy(12.dp)) {
                            DashboardContent(state)
                            if (speeds.isNotEmpty()) SpeedChart(speeds)
                        }
                    }
                }
            }
        }
        save(name)
    }

    private fun small(content: @Composable () -> Unit): @Composable () -> Unit = {
        Box(Modifier.testTag("снимок")) { PokrytieTheme(dark = false) { Surface(Modifier.width(260.dp)) { content() } } }
    }

    @Test fun `калькулятор`() = saveApp("calculator")

    @Test fun `калькулятор, 90 км в час`() = saveApp("calculator_90", speed = 90f)

    @Test fun `калькулятор, темный вид`() = saveApp("calculator_dark", dark = true)

    @Config(qualifiers = "ru-w891dp-h411dp-land-xxhdpi")
    @Test fun `калькулятор, телефон повернут`() = saveApp("calculator_land", speed = 90f)

    @Test fun `бортовой экран`() = saveApp("dashboard", section = "Бортовой экран")

    @Test fun `события`() {
        listOf("onCreate", "onStart", "onResume", "onPause", "onStop", "onDestroy", "onCreate", "onStart", "onResume")
            .forEach(EventLog::add)
        saveApp("events", section = "События")
    }

    @Test fun `состояние – подключение`() = saveDashboard("state_connecting", DashboardState.Connecting)

    @Test fun `состояние – работа`() = saveDashboard("state_live", DashboardState.Live(reading(60)))

    @Test fun `график скорости`() =
        saveDashboard("chart", DashboardState.Live(reading(60)), demoReadings.take(60).map { it.speed })

    @Test fun `состояние – данные устарели`() = saveDashboard("state_stale", DashboardState.Stale(reading(110), 7))

    @Test fun `состояние – неисправный датчик`() =
        saveDashboard("state_faulty", DashboardState.Faulty(reading(172), "температура дороги"))

    @Test fun `примеры А, Б, В – три нажатия и поворот`() {
        val rotation = StateRestorationTester(screen)
        rotation.setContent(small { Counters() })
        repeat(3) {
            for (name in listOf("обычная переменная", "remember", "rememberSaveable")) {
                screen.onNodeWithText("$name:", substring = true).performClick()
            }
        }
        save("primer_counters")
        rotation.emulateSavedInstanceStateRestore()
        save("primer_counters_rotated")
    }

    @Test fun `пример Г`() {
        screen.setContent(small { Passengers() })
        save("primer_passengers")
    }

    private fun reading(t: Int) = demoReadings.first { it.t == t }
}
