package studio.lunabee.app.transposer.app.ext

import studio.lunabee.app.transposer.data.Chord

val Chord.Modifier.UiLongName: String
    get() = when(this) {
        Chord.Modifier.MinorSeventh -> "Minor Seventh"
        Chord.Modifier.MajorSeventh -> "Major Seventh"
    }

val Chord.Modifier.UiShortName: String
    get() = when(this) {
        Chord.Modifier.MinorSeventh -> "7"
        Chord.Modifier.MajorSeventh -> "M7"
    }