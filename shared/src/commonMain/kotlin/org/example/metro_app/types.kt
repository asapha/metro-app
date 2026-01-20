package org.example.metro_app

import dev.zacsweers.metro.AppScope
import dev.zacsweers.metro.ContributesBinding
import dev.zacsweers.metro.Inject

interface HttpClient {
  fun makeHttpCall(): String
}

@Inject class Engine

@Inject
@ContributesBinding(AppScope::class)
class HttpClientImpl(val engine: Engine) : HttpClient {
  override fun makeHttpCall(): String {
    return "Made http call with $engine"
  }
}
