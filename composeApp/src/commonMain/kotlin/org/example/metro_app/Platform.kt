package org.example.metro_app

interface Platform {
  val name: String
}

expect fun getPlatform(): Platform
