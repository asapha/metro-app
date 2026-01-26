@file:OptIn(DelicateMetroGradleApi::class, ExperimentalKotlinGradlePluginApi::class)
@file:Suppress("DEPRECATION")

import dev.zacsweers.metro.gradle.DelicateMetroGradleApi
import org.jetbrains.kotlin.gradle.ExperimentalKotlinGradlePluginApi
  import org.jetbrains.kotlin.gradle.dsl.JvmTarget

plugins {
  alias(libs.plugins.kotlinMultiplatform)
  alias(libs.plugins.androidLibrary)
  alias(libs.plugins.composeMultiplatform)
  alias(libs.plugins.composeCompiler)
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
    freeCompilerArgs.addAll("-Xcompiler-plugin-order=$metroPluginId>$powerAssertPluginId")
  }

  androidTarget { compilerOptions { jvmTarget.set(JvmTarget.JVM_11) } }

  iosArm64()
  iosSimulatorArm64()

  jvm()

  sourceSets {
    androidMain.dependencies {
      implementation(compose.preview)
      implementation(libs.androidx.activity.compose)
    }
    commonMain.dependencies {
      implementation(compose.runtime)
      implementation(compose.foundation)
      implementation(compose.material3)
      implementation(compose.ui)
      implementation(compose.components.resources)
      implementation(compose.components.uiToolingPreview)
      implementation(libs.androidx.lifecycle.viewmodelCompose)
      implementation(libs.androidx.lifecycle.runtimeCompose)
    }
    commonTest.dependencies { implementation(libs.kotlin.test) }
    jvmMain.dependencies {
      implementation(compose.desktop.currentOs)
      implementation(libs.kotlinx.coroutinesSwing)
    }
  }
}

android {
  namespace = "org.example.metro_app"
  compileSdk = libs.versions.android.compileSdk.get().toInt()

  compileOptions {
    sourceCompatibility = JavaVersion.VERSION_11
    targetCompatibility = JavaVersion.VERSION_11
  }
}

dependencies { debugImplementation(compose.uiTooling) }
