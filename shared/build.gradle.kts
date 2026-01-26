@file:OptIn(DelicateMetroGradleApi::class, ExperimentalKotlinGradlePluginApi::class)
@file:Suppress("DEPRECATION")

import dev.zacsweers.metro.gradle.DelicateMetroGradleApi
import org.jetbrains.kotlin.gradle.ExperimentalKotlinGradlePluginApi
import org.jetbrains.kotlin.gradle.dsl.JvmTarget

plugins {
  alias(libs.plugins.kotlinMultiplatform)
  alias(libs.plugins.androidLibrary)
  alias(libs.plugins.metro)
  alias(libs.plugins.kotlinPowerAssert)
}

powerAssert {
  functions.addAll("kotlin.require")
  includedSourceSets.addAll("jvmTest", "jvmMain")
}

metro {
  generateContributionHintsInFir.set(true)
  //  reportsDestination.set(project.layout.buildDirectory.dir(("metro-reports")))
}

kotlin {
  compilerOptions {
    val powerAssertPluginId = "org.jetbrains.kotlin.powerassert"
    val metroPluginId = "dev.zacsweers.metro.compiler"

    freeCompilerArgs.addAll("-Xcompiler-plugin-order=$powerAssertPluginId>$metroPluginId")
    //    freeCompilerArgs.addAll("-Xcompiler-plugin-order=$metroPluginId>$powerAssertPluginId")
  }

  androidTarget { compilerOptions { jvmTarget.set(JvmTarget.JVM_11) } }

  iosArm64()
  iosSimulatorArm64()

  jvm()

  sourceSets { commonTest.dependencies { implementation(libs.kotlin.test) } }
}

android {
  namespace = "org.example.metro_app"
  compileSdk = libs.versions.android.compileSdk.get().toInt()

  compileOptions {
    sourceCompatibility = JavaVersion.VERSION_11
    targetCompatibility = JavaVersion.VERSION_11
  }
}
