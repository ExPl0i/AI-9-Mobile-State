package primery

import kotlinx.coroutines.cancelChildren
import kotlinx.coroutines.delay
import kotlinx.coroutines.flow.SharingStarted
import kotlinx.coroutines.flow.launchIn
import kotlinx.coroutines.flow.stateIn
import kotlinx.coroutines.job
import kotlinx.coroutines.runBlocking
import ru.unicum.pokrytie.core.CarSensors

// Пример 4. StateFlow помнит последнее значение и читает датчики, только пока есть слушатели

fun main() = runBlocking {
    val sensors = CarSensors()
    val reading = sensors.readings().stateIn(this, SharingStarted.WhileSubscribed(), initialValue = null)
    println("слушателей нет: значение ${reading.value}")

    val screen = reading.launchIn(this)     // экран начал слушать
    delay(3500)
    println("экран слушал 3,5 с: секунда ${reading.value?.t}, отправлено ${sensors.delivered}")

    screen.cancel()                         // экран свернули
    delay(3000)
    println("еще 3 с без экрана: секунда ${reading.value?.t}, отправлено ${sensors.delivered}")

    coroutineContext.job.cancelChildren()   // конец примера
}
