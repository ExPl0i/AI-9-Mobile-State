package ru.unicum.pokrytie

import androidx.compose.ui.semantics.SemanticsActions
import androidx.compose.ui.semantics.SemanticsProperties
import androidx.compose.ui.test.SemanticsMatcher
import androidx.compose.ui.test.SemanticsNodeInteraction
import androidx.compose.ui.test.assertIsDisplayed
import androidx.compose.ui.test.junit4.StateRestorationTester
import androidx.compose.ui.test.junit4.v2.createComposeRule
import androidx.compose.ui.test.onNodeWithText
import androidx.compose.ui.test.performSemanticsAction
import org.junit.Assert.assertEquals
import org.junit.Rule
import org.junit.Test
import org.junit.runner.RunWith
import org.robolectric.RobolectricTestRunner
import ru.unicum.pokrytie.ui.CalculatorScreen

/** Задание З2: ползунок скорости и состояние, которое переживает поворот. */
@RunWith(RobolectricTestRunner::class)
class Z2Test {
    @get:Rule
    val screen = createComposeRule()

    private fun slider(): SemanticsNodeInteraction {
        val isSlider = SemanticsMatcher.keyIsDefined(SemanticsActions.SetProgress)
        assertEquals("Сколько ползунков на экране", 1, screen.onAllNodes(isSlider).fetchSemanticsNodes().size)
        return screen.onNode(isSlider)
    }

    private fun sliderSpeed(): Float = slider().fetchSemanticsNode().config[SemanticsProperties.ProgressBarRangeInfo].current

    private fun moveSliderTo(speed: Float) {
        slider().performSemanticsAction(SemanticsActions.SetProgress) { val _ = it(speed) }
        screen.waitForIdle()
    }

    @Test
    fun `сначала на экране 60 км в час`() {
        screen.setContent { CalculatorScreen() }
        slider().assertIsDisplayed()
        screen.onNodeWithText("Скорость 60 км/ч").assertIsDisplayed()
    }

    @Test
    fun `карточки пересчитываются вслед за ползунком`() {
        screen.setContent { CalculatorScreen() }
        moveSliderTo(90f)
        screen.onNodeWithText("Скорость 90 км/ч").assertIsDisplayed()
        screen.onNodeWithText("45,5 м").assertIsDisplayed()
        screen.onNodeWithText("212,4 м").assertIsDisplayed()
    }

    @Test
    fun `ползунок стоит там, куда его передвинули`() {
        screen.setContent { CalculatorScreen() }
        assertEquals(60f, sliderSpeed(), 0f)
        moveSliderTo(90f)
        assertEquals(90f, sliderSpeed(), 0f)
    }

    @Test
    fun `после пересоздания экрана скорость прежняя`() {
        val rotation = StateRestorationTester(screen)
        rotation.setContent { CalculatorScreen() }
        moveSliderTo(90f)
        rotation.emulateSavedInstanceStateRestore()
        screen.onNodeWithText("Скорость 90 км/ч").assertIsDisplayed()
    }
}
