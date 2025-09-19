package studio.lunabee.app.transposer.domain

import studio.lunabee.app.transposer.data.Interval
import studio.lunabee.app.transposer.data.Mode
import studio.lunabee.app.transposer.data.Note

object TranspositionHelper {

    /**
     * Transpose a set of notes with a given interval,
     */
    fun transpose(
        notes: List<Note>,
        initialMode: Mode,
        interval: Interval,
    ): List<Note> = buildList {
        val firstNoteIndexInMode = Note.OrderedNotes
        // Indexes of the notes in the initial mode
        val notesIndexesInMode: List<Int> =
    }

    enum class TranspositionDirection {
        Up,
        Down,
    }
}