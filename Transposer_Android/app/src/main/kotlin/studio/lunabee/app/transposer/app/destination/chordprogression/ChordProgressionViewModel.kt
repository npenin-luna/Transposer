package studio.lunabee.app.transposer.app.destination.chordprogression

import androidx.lifecycle.ViewModel
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import studio.lunabee.app.transposer.app.composable.NoteSelectionListener
import studio.lunabee.app.transposer.app.destination.chordprogression.bottomsheet.ScaleDegreeSelectionBottomSheet
import studio.lunabee.app.transposer.app.destination.chordprogression.bottomsheet.ScaleTransformationBottomSheet
import studio.lunabee.app.transposer.app.destination.transpose.state.NoteSelectionState
import studio.lunabee.app.transposer.data.Interval
import studio.lunabee.app.transposer.data.Mode
import studio.lunabee.app.transposer.data.Note
import studio.lunabee.app.transposer.data.ext.safeMod
import studio.lunabee.app.transposer.domain.TranspositionHelper

class ChordProgressionViewModel : ViewModel() {
    private val _state: MutableStateFlow<ChordProgressionState> = MutableStateFlow(
        ChordProgressionState(
            initialNoteState = NoteSelectionState(
                enharmonic = Note.AllNotesWithEnharmonics.first(),
                switched = false,
            ),
            scaleMode = Mode.Ionian,
            bottomSheetState = null,
            selectedInterval = Interval.Second.Minor,
            direction = TranspositionHelper.TranspositionDirection.Down,
            selectedDegree = null,
            degrees = emptyList(),
            withTransposition = false,
            scaleTransformation = null,
        )
    )
    val state: StateFlow<ChordProgressionState> = _state.asStateFlow()

    val noteSelectionListener = object : NoteSelectionListener {
        override fun increment() {
            val currentIndex: Int = Note.Companion.AllNotesWithEnharmonics.indexOfFirst {
                it.contains(_state.value.initialNoteState.selectedNote)
            }
            val nextIndex: Int = (currentIndex + 1) safeMod Note.Companion.AllNotesWithEnharmonics.size
            _state.value = _state.value.copy(
                initialNoteState = NoteSelectionState(
                    enharmonic = Note.Companion.AllNotesWithEnharmonics[nextIndex],
                    switched = false,
                ),
            )
        }

        override fun decrement() {
            val currentIndex: Int = Note.Companion.AllNotesWithEnharmonics.indexOfFirst {
                it.contains(_state.value.initialNoteState.selectedNote)
            }
            val previousIndex: Int = (currentIndex - 1) safeMod Note.Companion.AllNotesWithEnharmonics.size
            _state.value = _state.value.copy(
                initialNoteState = NoteSelectionState(
                    enharmonic = Note.Companion.AllNotesWithEnharmonics[previousIndex],
                    switched = false,
                )
            )
        }

        override fun switchEnharmonic() {
            _state.value = _state.value.copy(
                initialNoteState = _state.value.initialNoteState.copy(
                    switched = !_state.value.initialNoteState.switched
                )
            )
        }
    }

    fun setScaleMode(scaleMode: Mode) {
        _state.value = _state.value.copy(
            scaleMode = scaleMode,
        )
    }

    fun selectDegreeChord() {
        val availableDegreesNotes = _state.value.transposedScale.notes
            .dropLast(1)
            .mapIndexed { index, note -> index + 1 }
            .filter { !_state.value.degrees.contains(it) }
            .distinct()
        println("DEGREES: $availableDegreesNotes")

        _state.value = _state.value.copy(
            bottomSheetState = ScaleDegreeSelectionBottomSheet(
                degrees = availableDegreesNotes,
                onClose = {
                    _state.value = _state.value.copy(
                        bottomSheetState = null,
                    )
                },
                onSelect = {
                    addDegreeChord(degree = it)
                }
            )
        )
    }

    fun addDegreeChord(degree: Int) {
        _state.value = _state.value.copy(
            degrees = (_state.value.degrees + degree).toSet().toList(),
        )
    }

    fun selectDegree(degree: Int) {
        _state.value = _state.value.copy(
            selectedDegree = degree,
        )
    }

    fun toggleTransposition() {
        _state.value = _state.value.copy(
            withTransposition = !_state.value.withTransposition,
        )
    }

    fun removeDegree(degree: Int) {
        _state.value = _state.value.copy(
            degrees = _state.value.degrees - degree,
            selectedDegree = if (degree == _state.value.selectedDegree) {
                null
            } else {
                _state.value.selectedDegree
            }
        )
    }

    fun setInterval(interval: Interval) {
        _state.value = _state.value.copy(
            selectedInterval = interval,
        )
    }

    fun setDirection(direction: TranspositionHelper.TranspositionDirection) {
        _state.value = _state.value.copy(
            direction = direction,
        )
    }

    fun selectScaleTransformation() {
        _state.value = _state.value.copy(
            bottomSheetState = ScaleTransformationBottomSheet(
                onClose = {
                    _state.value = _state.value.copy(
                        bottomSheetState = null,
                    )
                },
                onSelect = {
                    _state.value = _state.value.copy(
                        scaleTransformation = it,
                    )
                },
                scale = _state.value.transposedScale,
            )
        )
    }
}