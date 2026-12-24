package primery

import kotlinx.coroutines.async
import kotlinx.coroutines.coroutineScope
import kotlinx.coroutines.delay
import kotlinx.coroutines.runBlocking
import kotlin.time.measureTime

// Пример 1. Функция suspend умеет ждать, не занимая поток

suspend fun readSensor(name: String): String {
    delay(1000)               // ждем секунду, поток в это время свободен
    return "$name: ответ"
}

suspend fun oneByOne() {
    println(readSensor("скорость"))
    println(readSensor("температура"))
}

suspend fun together() = coroutineScope {
    val speed = async { readSensor("скорость") }
    val temperature = async { readSensor("температура") }
    println(speed.await())
    println(temperature.await())
}

fun main() = runBlocking {
    val first = measureTime { oneByOne() }
    println("по очереди: ${first.inWholeSeconds} с")
    val second = measureTime { together() }
    println("вместе: ${second.inWholeSeconds} с")
}
