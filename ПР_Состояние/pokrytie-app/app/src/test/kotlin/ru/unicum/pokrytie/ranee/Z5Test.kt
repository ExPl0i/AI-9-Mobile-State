package ru.unicum.pokrytie.ranee

import androidx.compose.ui.semantics.SemanticsProperties
import androidx.compose.ui.semantics.getOrNull
import androidx.compose.ui.test.SemanticsMatcher
import androidx.compose.ui.test.assertCountEquals
import androidx.compose.ui.test.assertIsDisplayed
import androidx.compose.ui.test.hasText
import androidx.compose.ui.test.junit4.v2.createComposeRule
import androidx.compose.ui.test.onAllNodesWithText
import androidx.compose.ui.test.onNodeWithText
import org.junit.Assert.assertEquals
import org.junit.Rule
import org.junit.Test
import org.junit.runner.RunWith
import org.robolectric.RobolectricTestRunner
import ru.unicum.pokrytie.ui.HomeScreen

/** Занятие Т5.Б1.1, задание З5: главный экран из четырех карточек. */
@RunWith(RobolectricTestRunner::class)
class Z5Test {
    @get:Rule
    val screen = createComposeRule()

    /** Тексты экрана сверху вниз, которые заканчиваются на « м». */
    private fun distances(): List<String> =
        screen.onAllNodes(hasText(" м", substring = true) and endsWithMeters)
            .fetchSemanticsNodes()
            .sortedBy { it.boundsInRoot.top }
            .map { node -> node.config[SemanticsProperties.Text].first().text }

    private val endsWithMeters = SemanticsMatcher("текст заканчивается на « м»") { node ->
        node.config.getOrNull(SemanticsProperties.Text)?.any { it.text.endsWith(" м") } == true
    }

    @Test
    fun `на экране скорость`() {
        screen.setContent { HomeScreen(speedKmh = 60.0) }
        screen.onNodeWithText("60 км/ч", substring = true).assertIsDisplayed()
    }

    @Test
    fun `на экране четыре покрытия`() {
        screen.setContent { HomeScreen(speedKmh = 60.0) }
        for (title in listOf("сухой асфальт", "мокрый асфальт", "грунт", "снег и лед")) {
            screen.onAllNodesWithText(title).assertCountEquals(1)
            screen.onNodeWithText(title).assertIsDisplayed()
        }
    }

    @Test
    fun `карточки идут по возрастанию тормозного пути`() {
        screen.setContent { HomeScreen(speedKmh = 60.0) }
        assertEquals(listOf("20,2 м", "28,3 м", "35,4 м", "94,4 м"), distances())
    }

    @Test
    fun `при другой скорости числа другие`() {
        screen.setContent { HomeScreen(speedKmh = 90.0) }
        screen.onNodeWithText("90 км/ч", substring = true).assertIsDisplayed()
        assertEquals(listOf("45,5 м", "63,7 м", "79,6 м", "212,4 м"), distances())
    }
}
