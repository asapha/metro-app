package org.example.metro_app

import dev.zacsweers.metro.Binds
import dev.zacsweers.metro.ContributesTo
import dev.zacsweers.metro.GraphExtension
import dev.zacsweers.metro.Provides

class ClientGeneric : Generic

@GraphExtension(ConnectionScope::class)
interface ClientGraph : ConnectionGraph<ClientGeneric> {
  val tasks: Set<Task>

  @Binds val ClientGeneric.bind: Generic

  @GraphExtension.Factory
  @ContributesTo(LoggedInScope::class)
  interface Factory {
    fun createClient(@Provides generic: ClientGeneric): ClientGraph
  }
}
