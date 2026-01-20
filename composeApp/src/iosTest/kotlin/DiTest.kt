package org.example.metro_app

import kotlin.test.Test
import kotlin.test.assertTrue

class DiTest {
  @Test
  fun `can create graph`() {
    val graph = createIosAppGraph()
    val httpClient = graph.httpClient
    val result = httpClient.makeHttpCall()
    assertTrue(result.isNotEmpty())
  }
}
