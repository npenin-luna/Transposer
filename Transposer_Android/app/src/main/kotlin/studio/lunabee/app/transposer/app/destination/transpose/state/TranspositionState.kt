package studio.lunabee.app.transposer.app.destination.transpose.state

import studio.lunabee.app.transposer.app.destination.transpose.TranspositionMode
import studio.lunabee.app.transposer.core.ui.bottomsheet.CoreBottomSheetState
import studio.lunabee.app.transposer.data.Chord
import studio.lunabee.app.transposer.data.Interval
import studio.lunabee.app.transposer.data.Mode
import studio.lunabee.app.transposer.data.Note
import studio.lunabee.app.transposer.data.Scale
import studio.lunabee.app.transposer.domain.ScaleHelper
import studio.lunabee.app.transposer.domain.TranspositionHelper

data class TranspositionState(
    val noteState: NoteSelectionState,
    val chordDenomination: Chord.Denomination,
    val chordModifiers: List<Chord.Modifier>,
    val scaleMode: Mode,
    val selectedTranspositionMode: TranspositionMode,
    val selectedInterval: Interval,
    val direction: TranspositionHelper.TranspositionDirection,
    val bottomSheetState: CoreBottomSheetState?,
) {
    val transposedChord: Chord =
        TranspositionHelper.transposeChord(
            chord = Chord(
                initialNote = noteState.selectedNote,
                denomination = chordDenomination,
                modifiers = chordModifiers
            ),
            direction = direction,
            interval = selectedInterval,
        )

    val transposedNote: Note =
        TranspositionHelper.transpose(
            note = noteState.selectedNote,
            interval = selectedInterval,
            direction = direction,
        )

    val transposedScale: Scale =
        TranspositionHelper.transposeScale(
            scale = ScaleHelper.buildScale(
                initialNote = noteState.selectedNote,
                mode = scaleMode,
            ),
            interval = selectedInterval,
            direction = direction,
        )
}
