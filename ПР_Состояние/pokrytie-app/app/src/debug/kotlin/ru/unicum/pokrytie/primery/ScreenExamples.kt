package ru.unicum.pokrytie.primery

import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Button
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableIntStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.saveable.rememberSaveable
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import ru.unicum.pokrytie.ui.PokrytieTheme

// Примеры из раздела 2 теории. В Android Studio откройте вид Split и включите Interactive Mode: кнопки заработают.

/** Пример А. Обычная переменная: значение меняется, но экран об этом не узнает. */
@Composable
fun PlainCounter() {
    var count = 0
    Button(onClick = { count++ }) { Text("обычная переменная: $count") }
}

/** Пример Б. remember: экран обновляется, но поворот сбрасывает значение. */
@Composable
fun RememberCounter() {
    var count by remember { mutableIntStateOf(0) }
    Button(onClick = { count++ }) { Text("remember: $count") }
}

/** Пример В. rememberSaveable: значение переживает и поворот. */
@Composable
fun SaveableCounter() {
    var count by rememberSaveable { mutableIntStateOf(0) }
    Button(onClick = { count++ }) { Text("rememberSaveable: $count") }
}

@Preview(showBackground = true, widthDp = 260)
@Composable
fun Counters() {
    PokrytieTheme {
        Column(modifier = Modifier.padding(8.dp)) {
            PlainCounter()
            RememberCounter()
            SaveableCounter()
        }
    }
}

/** Пример Г. Счетчик без своего состояния: число получает сверху, о нажатии сообщает наверх. */
@Composable
fun Stepper(name: String, value: Int, onChange: (Int) -> Unit) {
    Row(verticalAlignment = Alignment.CenterVertically) {
        Button(onClick = { onChange(value - 1) }) { Text("–") }
        Text("$name: $value", modifier = Modifier.padding(horizontal = 12.dp))
        Button(onClick = { onChange(value + 1) }) { Text("+") }
    }
}

/** Состояние поднято к общему родителю, поэтому сумма всегда совпадает со счетчиками. */
@Preview(showBackground = true, widthDp = 260)
@Composable
fun Passengers() {
    var adults by rememberSaveable { mutableIntStateOf(1) }
    var children by rememberSaveable { mutableIntStateOf(0) }
    PokrytieTheme {
        Column(modifier = Modifier.padding(8.dp)) {
            Stepper("взрослых", adults, onChange = { adults = it })
            Stepper("детей", children, onChange = { children = it })
            Text("всего пассажиров: ${adults + children}")
        }
    }
}
