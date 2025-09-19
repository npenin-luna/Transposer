package studio.lunabee.app.transposer.app.ext

import studio.lunabee.app.transposer.data.Chord

val Chord.Denomination.UiLongName: String
    get() = when (this) {
        Chord.Denomination.Augmented -> "Augmented"
        Chord.Denomination.Diminished -> "Diminished"
        Chord.Denomination.Major -> "Major"
        Chord.Denomination.Minor -> "Minor"
    }

val Chord.Denomination.UiShortName: String
    get() = when (this) {
        Chord.Denomination.Augmented -> "+"
        Chord.Denomination.Diminished -> "°"
        Chord.Denomination.Major -> ""
        Chord.Denomination.Minor -> "-"
    }