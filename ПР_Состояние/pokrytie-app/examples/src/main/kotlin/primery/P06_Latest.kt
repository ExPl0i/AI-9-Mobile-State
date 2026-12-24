package primery

import kotlinx.coroutines.ExperimentalCoroutinesApi
import kotlinx.coroutines.delay
import kotlinx.coroutines.flow.flow
import kotlinx.coroutines.flow.transformLatest
import kotlinx.coroutines.runBlocking

// Пример 6. transformLatest: новое значение отменяет работу, начатую для предыдущего

@OptIn(ExperimentalCoroutinesApi::class)
fun main() = runBlocking {
    val bus = flow {              // автобусы: второй пришел через секунду, третий через четыре
        emit("автобус 1")
        delay(1000)
        emit("автобус 2")
        delay(4000)
        emit("автобус 3")
    }
    bus.transformLatest { name ->
        emit("$name пришел")
        delay(2000)               // если за 2 секунды придет следующий, эта строка не закончится
        emit("после «$name» 2 секунды никого")
    }.collect { println(it) }
}
