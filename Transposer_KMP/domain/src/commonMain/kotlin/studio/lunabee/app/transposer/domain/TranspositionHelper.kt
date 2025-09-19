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
        interval: Interval,
        direction: TranspositionDirection,
    ): List<Note> = notes.map { note ->
        when (direction) {
            TranspositionDirection.Up -> note + interval
            TranspositionDirection.Down -> note - interval
        }
    }

    enum class TranspositionDirection {
        Up,
        Down,
    }
}