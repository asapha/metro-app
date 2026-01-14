package org.example.metro_app

import dev.zacsweers.metro.AppScope
import dev.zacsweers.metro.DependencyGraph
import dev.zacsweers.metro.createGraph

@DependencyGraph(AppScope::class)
interface IosAppGraph {
  val myInterface: MyInterface
}

fun createJvmAppGraph(): IosAppGraph = createGraph()
