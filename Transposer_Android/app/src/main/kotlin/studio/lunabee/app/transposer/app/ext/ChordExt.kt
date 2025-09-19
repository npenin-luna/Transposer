package studio.lunabee.app.transposer.app.ext

import studio.lunabee.app.transposer.data.Chord

val Chord.UiName: String
    get() {
        val chordName = initialNote.UiName
        val denomination = denomination.UiShortName
        val modifiers = modifiers.joinToString(separator = "") { modifier ->
            modifier.UiShortName
        }

        return "$chordName$denomination$modifiers"
    }