package org.example.metro_app.types

import dev.zacsweers.metro.ContributesIntoSet
import dev.zacsweers.metro.Inject
import org.example.metro_app.Logger
import org.example.metro_app.ServerConnectionScope
import org.example.metro_app.Task

@Inject
// @SingleIn(ServerConnectionScope::class)
@ContributesIntoSet(ServerConnectionScope::class)
class IosServerTask(
  //  private val lateBinding: LateBinding,
  private val logger: Logger
) : Task {
  override fun start() {
    println("got: $logger")
  }
}
