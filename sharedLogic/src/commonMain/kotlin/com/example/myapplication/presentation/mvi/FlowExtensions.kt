package com.example.myapplication.presentation.mvi

import kotlinx.coroutines.Job
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.MainScope
import kotlinx.coroutines.launch

fun <T> Flow<T>.observe(callback: (T) -> Unit): Job {
    return MainScope().launch {
        collect { callback(it) }
    }
}
