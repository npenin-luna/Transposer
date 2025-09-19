package studio.lunabee.app.transposer.app.destination.chordprogression

import studio.lunabee.app.transposer.app.destination.transpose.state.NoteSelectionState
import studio.lunabee.app.transposer.core.ui.bottomsheet.CoreBottomSheetState
import studio.lunabee.app.transposer.data.Chord
import studio.lunabee.app.transposer.data.Interval
import studio.lunabee.app.transposer.data.Mode
import studio.lunabee.app.transposer.data.Scale
import studio.lunabee.app.transposer.data.ScaleTransformation
import studio.lunabee.app.transposer.domain.ScaleHelper
import studio.lunabee.app.transposer.domain.TranspositionHelper

data class ChordProgressionState(
    val initialNoteState: NoteSelectionState,
    val scaleMode: Mode,
    val degrees: List<Int>,
    val bottomSheetState: CoreBottomSheetState?,
    val withTransposition: Boolean,
    val selectedInterval: Interval,
    val direction: TranspositionHelper.TranspositionDirection,
    val selectedDegreeIndex: Int?,
    val scaleTransformation: ScaleTransformation?,
) {
    val transposedScale: Scale = if (withTransposition) {
        TranspositionHelper.transposeScale(
            scale = ScaleHelper.buildScale(
                initialNote = initialNoteState.selectedNote,
                mode = scaleMode,
            ),
            interval = selectedInterval,
            direction = direction,
        )
    } else {
        ScaleHelper.buildScale(
            initialNote = initialNoteState.selectedNote,
            mode = scaleMode,
        )
    }

    val selectedChord: Chord? =
        selectedDegreeIndex?.let {
            degrees.getOrNull(it)?.let { degree ->
                Chord.fromDegree(
                    degree = degree,
                    scale = transposedScale,
                )
            }
        }
}
