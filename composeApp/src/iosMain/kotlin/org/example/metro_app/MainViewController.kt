package org.example.metro_app

import androidx.compose.ui.window.ComposeUIViewController
import platform.UIKit.UIViewController

fun MainViewController(): UIViewController {
  val appGraph = createIosAppGraph()
//  appGraph.httpClient

  return ComposeUIViewController { App() }
}
