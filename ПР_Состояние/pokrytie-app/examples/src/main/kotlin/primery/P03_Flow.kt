package primery

import kotlinx.coroutines.flow.first
import kotlinx.coroutines.flow.map
import kotlinx.coroutines.flow.take
import kotlinx.coroutines.runBlocking
import ru.unicum.pokrytie.core.CarSensors

// Пример 3. Flow: значения приходят со временем, и только если их кто-то собирает

fun main() = runBlocking {
    val sensors = CarSensors()
    val speeds = sensors.readings().map { "секунда ${it.t}: ${it.speed} км/ч" }
    println("поток описан, отправлено показаний: ${sensors.delivered}")

    speeds.take(3).collect { println(it) }
    println("отправлено показаний: ${sensors.delivered}")

    println("еще одно: ${speeds.first()}")
}
