To repro `./gradlew :composeApp:clean :composeApp:iosSimulatorArm64Test`

**Warning with 0.9.4**

```
i: <metro_app:di> @ /Users/asapha/dev/trash/metro-issue-impl/di/src/iosMain/kotlin/org/example/metro_app/graph.ios.kt:7:1: Abstract function 'bindsAsHttpClient' is not implemented in non-abstract class 'Impl'
```

**Error with 0.10.0**

```
e: file:///Users/asapha/dev/trash/metro-issue-impl/di/src/iosMain/kotlin/org/example/metro_app/graph.ios.kt:7:54 [Metro/MissingBinding] Cannot find an @Inject constructor or @Provides-annotated function/property for: org.example.metro_app.HttpClientImpl

    org.example.metro_app.HttpClientImpl is injected at
        [org.example.metro_app.IosAppGraph] org.example.metro_app.HttpClientImpl.MetroContributionToAppScope.bindsAsHttpClient(…, instance)
    org.example.metro_app.HttpClient is requested at
Mirror/create function parameter type mismatch:
  - Source:         org.example.metro_app.HttpClientImpl.MetroFactory.mirrorFunction
  - Mirror param:   org.example.metro_app.HttpClientImpl.MetroFactory
  - create() param: org.example.metro_app.Engine

This is a known bug in the Kotlin compiler, follow https://github.com/ZacSweers/metro/issues/1556

(context)
Encountered while processing declaration 'org.example.metro_app.HttpClientImpl.MetroFactory.mirrorFunction' (no source location available)


        [org.example.metro_app.IosAppGraph] org.example.metro_app.IosAppGraph.httpClient

Similar bindings:
  - HttpClient (Supertype). Type: Alias.
  - HttpClientImpl (Contributed by 'org.example.metro_app.HttpClientImpl' but that class is internal to its module and its module is not a friend module to this one.)
```
