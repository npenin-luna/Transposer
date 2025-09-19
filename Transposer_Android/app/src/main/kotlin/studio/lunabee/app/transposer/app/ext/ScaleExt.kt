package studio.lunabee.app.transposer.app.ext

import studio.lunabee.app.transposer.data.Scale

val Scale.UiName: String
    get() =
        "${notes.firstOrNull()?.name.orEmpty()} ${mode::class.simpleName.orEmpty()}"