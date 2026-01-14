package org.example.metro_app

import dev.zacsweers.metro.AppScope
import dev.zacsweers.metro.ContributesBinding
import dev.zacsweers.metro.DependencyGraph
import dev.zacsweers.metro.Inject
import dev.zacsweers.metro.SingleIn
import dev.zacsweers.metro.createGraph

@DependencyGraph(AppScope::class) internal interface IosAppGraph : AppGraph

fun createIosAppGraph(): AppGraph = createGraph<IosAppGraph>()

@Inject @SingleIn(AppScope::class) @ContributesBinding(AppScope::class) class IosLogger : Logger
