package org.example.metro_app

import androidx.compose.ui.window.ComposeUIViewController
import platform.UIKit.UIViewController

fun MainViewController(): UIViewController {
  val appGraph = createIosAppGraph()

  val loggedInGraph = appGraph.appDep.loggedInGraph.createLoggedIn()
  appGraph.appDep.test

  println("client")
  val clientConnection = loggedInGraph.client.createClient(ClientGeneric())
  clientConnection.dep.value
  clientConnection.tasks.forEach { it.start() }

  println("server")
  val serverConnection = loggedInGraph.server.createServer(ServerGeneric())
  serverConnection.dep.value
  serverConnection.tasks.forEach { it.start() }

  return ComposeUIViewController { App() }
}
