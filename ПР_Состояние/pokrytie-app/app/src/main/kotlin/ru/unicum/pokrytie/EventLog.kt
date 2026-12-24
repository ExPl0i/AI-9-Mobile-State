package ru.unicum.pokrytie

import android.util.Log
import androidx.compose.runtime.mutableStateListOf

// Готовый файл. Менять не нужно.

/**
 * Список событий для раздела «События». Он живет, пока жив процесс приложения, поэтому переживает поворот.
 * В Android Studio те же события видны в окне Logcat по слову «Покрытие».
 */
object EventLog {
    val events = mutableStateListOf<String>()

    fun add(event: String) {
        events.add(event)
        Log.d("Покрытие", event)
    }

    fun clear() = events.clear()
}
