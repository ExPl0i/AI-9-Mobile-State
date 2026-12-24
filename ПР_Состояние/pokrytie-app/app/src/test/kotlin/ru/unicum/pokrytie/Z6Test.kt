package ru.unicum.pokrytie

import android.os.Bundle
import androidx.compose.ui.test.assertIsDisplayed
import androidx.compose.ui.test.junit4.v2.createComposeRule
import androidx.compose.ui.test.onNodeWithText
import androidx.compose.ui.test.performClick
import androidx.lifecycle.SavedStateHandle
import androidx.lifecycle.ViewModelProvider
import org.junit.Assert.assertEquals
import org.junit.Assert.assertNotSame
import org.junit.Assert.assertSame
import org.junit.Rule
import org.junit.Test
import org.junit.runner.RunWith
import org.robolectric.Robolectric
import org.robolectric.RobolectricTestRunner
import org.robolectric.android.controller.ActivityController
import ru.unicum.pokrytie.core.CarSensors
import ru.unicum.pokrytie.ui.DashboardScreen
import ru.unicum.pokrytie.ui.DashboardViewModel

/** Задание З6: выбранный автомобиль переживает завершение процесса. */
@RunWith(RobolectricTestRunner::class)
class Z6Test {
    @get:Rule
    val screen = createComposeRule()

    private fun modelOf(app: ActivityController<MainActivity>) =
        ViewModelProvider(app.get(), DashboardViewModel.Factory)[DashboardViewModel::class.java]

    @Test
    fun `сначала выбран первый автомобиль, выбор можно изменить`() {
        val model = DashboardViewModel(CarSensors(), SavedStateHandle())
        assertEquals(1, model.carId.value)
        model.selectCar(2)
        assertEquals(2, model.carId.value)
    }

    @Test
    fun `нажатие на экране меняет автомобиль`() {
        screen.setContent { DashboardScreen(DashboardViewModel(CarSensors(), SavedStateHandle())) }
        screen.onNodeWithText("А123ВС142").assertIsDisplayed()
        screen.onNodeWithText("Газель-2").performClick()
        screen.onNodeWithText("К456МН42").assertIsDisplayed()
    }

    @Test
    fun `при повороте остается та же модель`() {
        val app = Robolectric.buildActivity(MainActivity::class.java).setup()
        val before = modelOf(app)
        before.selectCar(2)
        app.recreate()
        assertSame("После поворота модель должна быть той же самой", before, modelOf(app))
        assertEquals(2, modelOf(app).carId.value)
    }

    @Test
    fun `после завершения процесса модель новая, а выбор прежний`() {
        val app = Robolectric.buildActivity(MainActivity::class.java).setup()
        val before = modelOf(app)
        before.selectCar(2)
        val saved = Bundle()                                   // то, что система хранит за приложение
        app.pause().stop().saveInstanceState(saved).destroy()

        val again = Robolectric.buildActivity(MainActivity::class.java).setup(saved)
        assertNotSame("Процесс завершен, модель должна быть новой", before, modelOf(again))
        assertEquals("Выбор автомобиля пропал вместе с процессом", 2, modelOf(again).carId.value)
    }
}
