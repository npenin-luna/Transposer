package studio.lunabee.app.transposer.app.ext

import studio.lunabee.app.transposer.data.Note

val Note.UiName: String
    get() = "$name${alteration?.name.orEmpty()}"