package ru.unicum.pokrytie

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import ru.unicum.pokrytie.ui.AppScreen
import ru.unicum.pokrytie.ui.PokrytieTheme

// Готовый файл. Менять не нужно.

/** Экран, который Android открывает по нажатию на значок. Внутри него рисует Compose. */
class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        lifecycle.addObserver(LifecycleJournal(EventLog::add))   // журнал из задания З1
        enableEdgeToEdge()
        setContent {
            PokrytieTheme { AppScreen() }
        }
    }
}
