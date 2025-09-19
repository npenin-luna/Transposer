package studio.lunabee.app.transposer.app.ext

import studio.lunabee.app.transposer.data.Mode

val Mode.UiName: String
    get() = when(this) {
        Mode.Aeolian -> "Aeolian (Minor)"
        Mode.Dorian -> "Dorian"
        Mode.Ionian -> "Ionian (Major)"
        Mode.Locrian -> "Locrian"
        Mode.Lydian -> "Lydian"
        Mode.Mixolydian -> "Mixolydian"
        Mode.Phrygian -> "Phrygian"
    }