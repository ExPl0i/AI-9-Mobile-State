package ru.unicum.pokrytie.ui

import androidx.lifecycle.SavedStateHandle
import androidx.lifecycle.ViewModel
import androidx.lifecycle.createSavedStateHandle
import androidx.lifecycle.viewModelScope
import androidx.lifecycle.viewmodel.initializer
import androidx.lifecycle.viewmodel.viewModelFactory
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.SharingStarted
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.filterNotNull
import kotlinx.coroutines.flow.stateIn
import ru.unicum.pokrytie.core.CarSensors
import ru.unicum.pokrytie.core.DashboardState
import ru.unicum.pokrytie.core.Reading
import ru.unicum.pokrytie.core.demoCars
import ru.unicum.pokrytie.core.speedHistory
import ru.unicum.pokrytie.core.toDashboardStates

/** Сколько миллисекунд датчики читаются после того, как экран перестал их слушать. Поворот укладывается в это время. */
const val KEEP_READING_MS = 5_000L

// Все нужные команды import уже стоят в начале файла, поэтому часть из них пока серая

/** Модель бортового экрана: переживает поворот телефона и читает датчики, только пока экран виден. */
class DashboardViewModel(sensors: CarSensors, private val saved: SavedStateHandle) : ViewModel() {

    // Задание З3

    /** Последнее показание датчиков, null – показаний еще не было. */
    val reading: StateFlow<Reading?> = MutableStateFlow(null)   // замените: sensors.readings().stateIn(...)

    // Задание З5, пункт 1

    /** Состояние бортового экрана. */
    val state: StateFlow<DashboardState> = MutableStateFlow(DashboardState.Connecting)   // замените: reading. ...

    // Задание З6, пункт 1

    /** Номер выбранного автомобиля. */
    val carId: StateFlow<Int> = MutableStateFlow(demoCars.first().id)   // замените: saved.getStateFlow(...)

    fun selectCar(id: Int) {
        TODO("задание З6, функция selectCar")
    }

    // Готово: как Android создает модель. В тестах вместо настоящих датчиков передаются свои.
    companion object {
        val Factory = viewModelFactory {
            initializer { DashboardViewModel(CarSensors(), createSavedStateHandle()) }
        }
    }
}
