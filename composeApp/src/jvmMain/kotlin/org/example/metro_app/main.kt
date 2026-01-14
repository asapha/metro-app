package org.example.metro_app

import androidx.compose.runtime.remember
import androidx.compose.ui.window.Window
import androidx.compose.ui.window.application

fun main() = application {
  val graph = remember { createJvmAppGraph() }

  Window(onCloseRequest = ::exitApplication, title = "metro_app") { App() }
}
