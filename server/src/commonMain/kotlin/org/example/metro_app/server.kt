package org.example.metro_app

import dev.zacsweers.metro.Binds
import dev.zacsweers.metro.ContributesTo
import dev.zacsweers.metro.GraphExtension
import dev.zacsweers.metro.Provides

class ServerGeneric : Generic

object ServerConnectionScope

@GraphExtension(ConnectionScope::class, additionalScopes = [ServerConnectionScope::class])
interface ServerGraph : ConnectionGraph<ServerGeneric> {
  val tasks: Set<Task>

  @Binds val ServerGeneric.bind: Generic

  @GraphExtension.Factory
  @ContributesTo(LoggedInScope::class)
  interface Factory {
    fun createServer(@Provides generic: ServerGeneric): ServerGraph
  }
}
