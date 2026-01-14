rootProject.name = "metro_app"

enableFeaturePreview("TYPESAFE_PROJECT_ACCESSORS")

pluginManagement {
  repositories {
    google {
      mavenContent {
        includeGroupAndSubgroups("androidx")
        includeGroupAndSubgroups("com.android")
        includeGroupAndSubgroups("com.google")
      }
    }
    mavenCentral()
    gradlePluginPortal()
    maven("https://central.sonatype.com/repository/maven-snapshots/")
    // Latest at:
    // https://packages.jetbrains.team/maven/p/kt/dev/org/jetbrains/kotlin/compose-compiler-gradle-plugin/
    maven("https://packages.jetbrains.team/maven/p/kt/dev/")
  }
}

dependencyResolutionManagement {
  repositories {
    google {
      mavenContent {
        includeGroupAndSubgroups("androidx")
        includeGroupAndSubgroups("com.android")
        includeGroupAndSubgroups("com.google")
      }
    }
    mavenCentral()
    maven("https://central.sonatype.com/repository/maven-snapshots/")
    // Latest at:
    // https://packages.jetbrains.team/maven/p/kt/dev/org/jetbrains/kotlin/compose-compiler-gradle-plugin/
    maven("https://packages.jetbrains.team/maven/p/kt/dev/")
  }
}

plugins { id("org.gradle.toolchains.foojay-resolver-convention") version "1.0.0" }

include(":composeApp")

include(":di")

include(":client")

include(":server")

include(":shared")
