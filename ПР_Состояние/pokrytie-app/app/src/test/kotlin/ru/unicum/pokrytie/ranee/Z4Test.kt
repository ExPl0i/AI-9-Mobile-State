package ru.unicum.pokrytie.ranee

import androidx.compose.ui.test.assertCountEquals
import androidx.compose.ui.test.assertIsDisplayed
import androidx.compose.ui.test.junit4.v2.createComposeRule
import androidx.compose.ui.test.onAllNodesWithText
import androidx.compose.ui.test.onNodeWithText
import org.junit.Rule
import org.junit.Test
import org.junit.runner.RunWith
import org.robolectric.RobolectricTestRunner
import ru.unicum.pokrytie.ui.SurfaceCard

/** Занятие Т5.Б1.1, задание З4: карточка покрытия. Телефон не нужен: экран показывает Robolectric. */
@RunWith(RobolectricTestRunner::class)
class Z4Test {
    @get:Rule
    val screen = createComposeRule()

    @Test
    fun `на карточке название покрытия`() {
        screen.setContent { SurfaceCard(surface = surface("WET"), distanceMeters = 35.39) }
        screen.onNodeWithText("мокрый асфальт").assertIsDisplayed()
    }

    @Test
    fun `тормозной путь с одним знаком после запятой`() {
        screen.setContent { SurfaceCard(surface = surface("WET"), distanceMeters = 35.39) }
        screen.onNodeWithText("35,4 м").assertIsDisplayed()
    }

    @Test
    fun `ноль тоже показан с одним знаком`() {
        screen.setContent { SurfaceCard(surface = surface("DRY"), distanceMeters = 0.0) }
        screen.onNodeWithText("0,0 м").assertIsDisplayed()
    }

    @Test
    fun `карточка показывает то, что ей передали`() {
        screen.setContent { SurfaceCard(surface = surface("SNOW"), distanceMeters = 94.38) }
        screen.onNodeWithText("снег и лед").assertIsDisplayed()
        screen.onNodeWithText("94,4 м").assertIsDisplayed()
        screen.onAllNodesWithText("мокрый асфальт").assertCountEquals(0)
    }
}
