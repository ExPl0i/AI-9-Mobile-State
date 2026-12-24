package ru.unicum.pokrytie.ui

import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.PrimaryTabRow
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Tab
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.saveable.rememberSaveable
import androidx.compose.runtime.saveable.rememberSaveableStateHolder
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import ru.unicum.pokrytie.EventLog

// Готовый файл. Менять не нужно. На занятии Т5.Б2.1 его заменит настоящая навигация.

enum class Section(val title: String) {
    CALCULATOR("Калькулятор"),
    DASHBOARD("Бортовой экран"),
    EVENTS("События"),
}

/** Три раздела приложения и переключатель между ними. */
@Composable
fun AppScreen() {
    var section by rememberSaveable { mutableStateOf(Section.CALCULATOR) }
    val keeper = rememberSaveableStateHolder()   // хранит rememberSaveable разделов, которых сейчас нет на экране

    Scaffold(modifier = Modifier.fillMaxSize()) { systemBars ->
        Column(modifier = Modifier.padding(systemBars)) {
            PrimaryTabRow(selectedTabIndex = section.ordinal) {
                Section.entries.forEach {
                    Tab(selected = it == section, onClick = { section = it }, text = { Text(it.title) })
                }
            }
            keeper.SaveableStateProvider(section) {
                Column(modifier = Modifier.fillMaxSize().verticalScroll(rememberScrollState())) {
                    when (section) {
                        Section.CALCULATOR -> CalculatorScreen()
                        Section.DASHBOARD -> DashboardScreen()
                        Section.EVENTS -> EventsScreen()
                    }
                }
            }
        }
    }
}

/** События жизненного цикла, которые записал ваш LifecycleJournal. */
@Composable
fun EventsScreen(events: List<String> = EventLog.events) {
    Column(modifier = Modifier.fillMaxWidth().padding(16.dp)) {
        TextButton(onClick = EventLog::clear) { Text("Очистить") }
        if (events.isEmpty()) Text("Событий нет")
        events.forEachIndexed { i, event -> Text("${i + 1}. $event") }
    }
}
