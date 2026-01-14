package org.example.metro_app

import dev.zacsweers.metro.ContributesIntoSet
import dev.zacsweers.metro.Inject
import dev.zacsweers.metro.SingleIn

@Inject
@SingleIn(ServerConnectionScope::class)
@ContributesIntoSet(ServerConnectionScope::class)
class DesktopServerTask : Task
