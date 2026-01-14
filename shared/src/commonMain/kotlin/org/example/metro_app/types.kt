package org.example.metro_app

import dev.zacsweers.metro.ContributesBinding
import dev.zacsweers.metro.ContributesIntoSet
import dev.zacsweers.metro.Inject
import dev.zacsweers.metro.SingleIn

// @Qualifier annotation class MyQualifer1
//
// @Qualifier annotation class MyQualifer2

interface Qualified

// @MyQualifer1 @Inject @ContributesBinding(AppScope::class) class QualifiedImpl1: Qualified
//
// @MyQualifer2 @Inject @ContributesBinding(AppScope::class) class QualifiedImpl2: Qualified

object LoggedInScope

object ConnectionScope

interface ScopedDep

interface Generic

@Inject
@SingleIn(LoggedInScope::class)
@ContributesBinding(LoggedInScope::class)
class LoggedInDep : ScopedDep

interface Engine

@Inject
@SingleIn(ConnectionScope::class)
@ContributesBinding(ConnectionScope::class)
class EngineImpl : Engine

interface Dep

@Inject
// @SingleIn(ConnectionScope::class)
@ContributesBinding(ConnectionScope::class)
class DepImpl(
    val engine: Engine,
    val loggedInDep: LoggedInDep,
    val scoped: ScopedDep,
    val lateBinding: LateBinding,
  //  @MyQualifer1 val qualified1: Qualified,
  //  @MyQualifer2 val qualified2: Qualified,
) : Dep

interface ConnectionGraph<T : Generic> {
  val generic: T
  val dep: Lazy<Dep>
  //  val dep: Dep
}

interface LateBinding

interface Task {
  fun start() = println("Starting $this")
}

// @Inject
// @ContributesIntoSet(ConnectionScope::class)
// class TaskImpl1(val dep: Provider<Dep>) : Task {
//  override fun start() {
//    println("created dep: ${dep()}")
//  }
// }

@Inject @ContributesIntoSet(ConnectionScope::class) class TaskImpl2 : Task

interface Logger
