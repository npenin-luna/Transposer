package studio.lunabee.app.transposer.shared

import org.koin.core.module.Module
import org.koin.dsl.module
import studio.lunabee.app.transposer.local.RoomPlatformBuilder

actual val PlatformSpecificModule: Module = module {
    single<RoomPlatformBuilder> { RoomPlatformBuilder(context = get()) }
}
