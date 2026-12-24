package ru.unicum.pokrytie.ui

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import androidx.lifecycle.viewmodel.compose.viewModel
import ru.unicum.pokrytie.core.DashboardState
import ru.unicum.pokrytie.core.demoCars
import ru.unicum.pokrytie.core.demoReadings

// Задания З5 и З6. Все нужные команды import уже стоят в начале файла, поэтому часть из них пока серая

/** Бортовой экран: берет состояние у модели и передает его вниз, а нажатия сообщает модели. */
@Composable
fun DashboardScreen(model: DashboardViewModel = viewModel(factory = DashboardViewModel.Factory)) {
    // З5, пункт 2: замените, подпишитесь на model.state через collectAsStateWithLifecycle
    val state: DashboardState = DashboardState.Connecting
    // З6, пункт 2: замените, подпишитесь на model.carId
    val carId = demoCars.first().id

    Column(modifier = Modifier.padding(16.dp), verticalArrangement = Arrangement.spacedBy(12.dp)) {
        CarChooser(cars = demoCars, selectedId = carId, onSelect = {})   // З6, пункт 3: сообщите модели
        Text(
            text = demoCars.find { it.id == carId }?.plate ?: "номер неизвестен",
            style = MaterialTheme.typography.titleMedium,
        )
        DashboardContent(state)
    }
}

/** Вид бортового экрана для каждого из четырех состояний. */
@Composable
fun DashboardContent(state: DashboardState) {
    Column(verticalArrangement = Arrangement.spacedBy(12.dp)) {
        // З5, пункт 3: when (state) с четырьмя ветками. Части экрана готовы: StatusMessage и ReadingPanel
        Todo(task = "З5", what = "четыре состояния бортового экрана")
    }
}

@Preview(showBackground = true, widthDp = 360)
@Composable
private fun DashboardContentPreview() {
    PokrytieTheme { DashboardContent(DashboardState.Stale(demoReadings.first(), silentSeconds = 5)) }
}
