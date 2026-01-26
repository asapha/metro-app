package org.hello.hello

import androidx.compose.ui.window.Window
import androidx.compose.ui.window.application
import org.example.metro_app.App

fun main() = application {
//  val graph = remember { createJvmAppGraph() }

    Window(onCloseRequest = ::exitApplication, title = "metro_app") { App() }
}