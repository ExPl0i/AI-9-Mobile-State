package primery

import ru.unicum.pokrytie.core.demoReadings

// Пример 5. Запечатанный интерфейс: полный список вариантов, у каждого свои данные

sealed interface LoadState {
    data object Loading : LoadState
    data class Data(val speed: Double) : LoadState
    data class Error(val reason: String) : LoadState
}

fun message(state: LoadState): String = when (state) {
    LoadState.Loading -> "загрузка…"
    is LoadState.Data -> "скорость ${state.speed} км/ч"
    is LoadState.Error -> "ошибка: ${state.reason}"
    // else не нужен: других вариантов нет. Уберите любую строку, и проект не соберется
}

fun main() {
    println(message(LoadState.Loading))
    println(message(LoadState.Data(demoReadings.first().speed)))
    println(message(LoadState.Error("нет связи")))
}
