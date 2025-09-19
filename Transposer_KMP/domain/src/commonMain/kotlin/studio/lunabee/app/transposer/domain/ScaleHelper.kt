package studio.lunabee.app.transposer.domain

import studio.lunabee.app.transposer.data.Mode
import studio.lunabee.app.transposer.data.Note
import studio.lunabee.app.transposer.data.Scale

object ScaleHelper {
    fun buildScale(
        initialNote: Note,
        mode: Mode,
    ): Scale {
        val scaleNotes: List<Note> = buildList {
            var currentNote = initialNote
            add(initialNote)

            mode.steps.forEach { step ->
                val nextNote = currentNote + step
                add(nextNote)
                currentNote = nextNote
            }
        }

        return Scale(
            mode = mode,
            notes = scaleNotes,
        )
    }
}