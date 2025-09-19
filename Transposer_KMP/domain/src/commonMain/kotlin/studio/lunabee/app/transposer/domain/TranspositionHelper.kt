package studio.lunabee.app.transposer.domain

import studio.lunabee.app.transposer.data.Chord
import studio.lunabee.app.transposer.data.Interval
import studio.lunabee.app.transposer.data.Note
import studio.lunabee.app.transposer.data.Scale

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

    /**
     * Transpose a set of notes with a given interval,
     */
    fun transpose(
        note: Note,
        interval: Interval,
        direction: TranspositionDirection,
    ): Note = when (direction) {
        TranspositionDirection.Up -> note + interval
        TranspositionDirection.Down -> note - interval
    }

    fun transposeScale(
        scale: Scale,
        interval: Interval,
        direction: TranspositionDirection,
    ): Scale {
        if (scale.notes.isEmpty()) return scale

        val transposedInitialNote = transpose(
            note = scale.notes.first(),
            interval = interval,
            direction = direction
        )

        return ScaleHelper.buildScale(
            initialNote = transposedInitialNote,
            mode = scale.mode,
        )
    }

    fun transposeChord(
        chord: Chord,
        interval: Interval,
        direction: TranspositionDirection,
    ): Chord {
        if (chord.notes.isEmpty()) return chord

        return Chord(
            initialNote = transpose(
                note = chord.notes.first(),
                interval = interval,
                direction = direction,
            ),
            denomination = chord.denomination,
            modifiers = chord.modifiers,
        )
    }

    enum class TranspositionDirection {
        Up,
        Down,
    }
}