package org.example.metro_app

import dev.zacsweers.metro.AppScope
import dev.zacsweers.metro.ContributesBinding
import dev.zacsweers.metro.ContributesTo
import dev.zacsweers.metro.GraphExtension
import dev.zacsweers.metro.Inject
import dev.zacsweers.metro.Provides

// @Inject
// @SingleIn(ConnectionScope::class)
// @ContributesIntoSet(ConnectionScope::class)
// class AnotherTask(val dep: Dep) : Task

@Inject @ContributesBinding(ConnectionScope::class) class LateBindingImpl : LateBinding

@Inject class AppDep(val test: Test, val loggedInGraph: LoggedInGraph.Factory)

interface AppGraph {
  val appDep: AppDep

  //  val test: Interface

  //  @Binds
  //  val Test.test: Interface

  @Provides
  fun provideTest(appDep: AppDep): Interface {
    return Test()
  }
}

interface Interface

@Inject class Test : Interface

@GraphExtension(LoggedInScope::class)
interface LoggedInGraph {
  val scoped: ScopedDep

  val client: ClientGraph.Factory
  val server: ServerGraph.Factory

  @GraphExtension.Factory
  @ContributesTo(AppScope::class)
  interface Factory {
    fun createLoggedIn(): LoggedInGraph
  }
}

fun apiChange(): String = ""
