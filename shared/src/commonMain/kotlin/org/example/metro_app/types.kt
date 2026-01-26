package org.example.metro_app

import dev.zacsweers.metro.AppScope
import dev.zacsweers.metro.ContributesBinding
import dev.zacsweers.metro.Inject
import dev.zacsweers.metro.SingleIn

interface HttpClient {
  fun makeHttpCall(): String
}

@Inject
class Engine

@Inject
@SingleIn(AppScope::class)
@ContributesBinding(AppScope::class)
class HttpClientImpl(val engine: Engine) : HttpClient {
  override fun makeHttpCall(): String {
    return "Made http call with $engine"
  }
}

fun requireCall() {
  val test = false
  require(test)
}