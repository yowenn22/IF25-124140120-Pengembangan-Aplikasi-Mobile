package com.yowen.laporkampus

import androidx.compose.ui.window.Window
import androidx.compose.ui.window.application

fun main() = application {
    Window(
        onCloseRequest = ::exitApplication,
        title = "LaporKampus — Yowen Daniel",
    ) {
        App()
    }
}
