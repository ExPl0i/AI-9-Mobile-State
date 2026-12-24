package primery

import kotlinx.coroutines.cancelAndJoin
import kotlinx.coroutines.delay
import kotlinx.coroutines.launch
import kotlinx.coroutines.runBlocking

// Пример 2. Отмена: сопрограмма останавливается в ближайшем месте ожидания

fun main() = runBlocking {
    val reading = launch {
        var second = 1
        while (true) {        // бесконечный цикл, но отменить его можно
            delay(1000)
            println("показание $second")
            second++
        }
    }
    delay(2500)
    println("экран закрыт")
    reading.cancelAndJoin()
    delay(2000)
    println("новых показаний нет, сопрограмма отменена: ${reading.isCancelled}")
}
