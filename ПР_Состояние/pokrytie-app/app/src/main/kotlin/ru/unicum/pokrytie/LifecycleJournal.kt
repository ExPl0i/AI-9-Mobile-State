package ru.unicum.pokrytie

import androidx.lifecycle.DefaultLifecycleObserver
import androidx.lifecycle.LifecycleOwner

// Задание З1

/** Записывает события жизненного цикла экрана: при каждом событии вызывает [write] с его именем. */
class LifecycleJournal(private val write: (String) -> Unit) : DefaultLifecycleObserver {
    override fun onCreate(owner: LifecycleOwner) = write("onCreate")
    // Добавьте так же еще пять событий: onStart, onResume, onPause, onStop, onDestroy
}
