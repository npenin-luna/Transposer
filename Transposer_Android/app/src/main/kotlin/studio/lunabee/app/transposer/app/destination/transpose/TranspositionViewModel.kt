package studio.lunabee.app.transposer.app.destination.transpose

import androidx.lifecycle.ViewModel
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import studio.lunabee.app.transposer.app.destination.transpose.bottomsheet.ChordModifierBottomSheet
import studio.lunabee.app.transposer.app.destination.transpose.composable.NoteSelectionListener
import studio.lunabee.app.transposer.app.destination.transpose.state.NoteSelectionState
import studio.lunabee.app.transposer.app.destination.transpose.state.TranspositionState
import studio.lunabee.app.transposer.data.Chord
import studio.lunabee.app.transposer.data.Interval
import studio.lunabee.app.transposer.data.Mode
import studio.lunabee.app.transposer.data.Note
import studio.lunabee.app.transposer.data.ext.safeMod
import studio.lunabee.app.transposer.domain.TranspositionHelper

class TranspositionViewModel : ViewModel() {
    private val _state: MutableStateFlow<TranspositionState> = MutableStateFlow(
        TranspositionState(
            noteState = NoteSelectionState(
                enharmonic = Note.AllNotesWithEnharmonics.first(),
                switched = false,
            ),
            selectedInterval = Interval.OrderedInterval.first(),
            direction = TranspositionHelper.TranspositionDirection.Down,
            chordDenomination = Chord.Denomination.Major,
            chordModifiers = emptyList(),
            selectedTranspositionMode = TranspositionMode.Note,
            scaleMode = Mode.Ionian,
            bottomSheetState = null,
        )
    )
    val state: StateFlow<TranspositionState> = _state.asStateFlow()

    val noteListener = object : NoteSelectionListener {
        override fun increment() {
            val currentIndex: Int = Note.Companion.AllNotesWithEnharmonics.indexOfFirst { it.contains(_state.value.noteState.selectedNote) }
            val nextIndex: Int = (currentIndex + 1) safeMod Note.Companion.AllNotesWithEnharmonics.size
            _state.value = _state.value.copy(
                noteState = NoteSelectionState(
                    enharmonic = Note.Companion.AllNotesWithEnharmonics[nextIndex],
                    switched = false,
                )
            )
        }

        override fun decrement() {
            val currentIndex: Int = Note.Companion.AllNotesWithEnharmonics.indexOfFirst {
                it.contains(_state.value.noteState.selectedNote)
            }
            val previousIndex: Int = (currentIndex - 1) safeMod Note.Companion.AllNotesWithEnharmonics.size
            _state.value = _state.value.copy(
                noteState = NoteSelectionState(
                    enharmonic = Note.Companion.AllNotesWithEnharmonics[previousIndex],
                    switched = false,
                )
            )
        }

        override fun switchEnharmonic() {
            _state.value = _state.value.copy(
                noteState = _state.value.noteState.copy(
                    switched = !_state.value.noteState.switched
                )
            )
        }
    }

    fun setTranspositionMode(transpositionMode: TranspositionMode) {
        _state.value = _state.value.copy(
            selectedTranspositionMode = transpositionMode ,
        )
    }

    fun setDirection(direction: TranspositionHelper.TranspositionDirection) {
        _state.value = _state.value.copy(
            direction = direction,
        )
    }

    fun setInterval(interval: Interval) {
        _state.value = _state.value.copy(
            selectedInterval = interval,
        )
    }

    fun setScaleMode(mode: Mode) {
        _state.value = _state.value.copy(
            scaleMode = mode,
        )
    }

    fun setChordDenomination(denomination: Chord.Denomination) {
        _state.value = _state.value.copy(
            chordDenomination = denomination,
        )
    }

    fun selectChordModifier() {
        _state.value = _state.value.copy(
            bottomSheetState = ChordModifierBottomSheet(
                modifiers = Chord.Modifier.All - _state.value.chordModifiers,
                onSelect = {
                    addChordModifier(it)
                },
                onDismiss = {
                    _state.value = _state.value.copy(
                        bottomSheetState = null,
                    )
                }
            )
        )
    }

    private fun addChordModifier(modifier: Chord.Modifier) {
        _state.value = _state.value.copy(
            chordModifiers = (_state.value.chordModifiers + modifier)
                .toSet()
                .toList()
        )
    }

    fun removeChordModifier(modifier: Chord.Modifier) {
        _state.value = _state.value.copy(
            chordModifiers = (_state.value.chordModifiers - modifier)
        )
    }
}