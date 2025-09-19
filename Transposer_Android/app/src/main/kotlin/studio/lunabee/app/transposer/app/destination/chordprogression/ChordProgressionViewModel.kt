package studio.lunabee.app.transposer.app.destination.chordprogression

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import kotlinx.coroutines.Job
import kotlinx.coroutines.delay
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.launch
import studio.lunabee.app.transposer.app.composable.NoteSelectionListener
import studio.lunabee.app.transposer.app.destination.chordprogression.bottomsheet.ScaleDegreeSelectionBottomSheet
import studio.lunabee.app.transposer.app.destination.chordprogression.bottomsheet.ScaleTransformationBottomSheet
import studio.lunabee.app.transposer.app.destination.transpose.state.NoteSelectionState
import studio.lunabee.app.transposer.data.Interval
import studio.lunabee.app.transposer.data.Mode
import studio.lunabee.app.transposer.data.Note
import studio.lunabee.app.transposer.data.ext.safeMod
import studio.lunabee.app.transposer.domain.TranspositionHelper
import kotlin.time.Duration.Companion.seconds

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
            selectedDegreeIndex = null,
            degrees = emptyList(),
            withTransposition = false,
            scaleTransformation = null,
        )
    )
    val state: StateFlow<ChordProgressionState> = _state.asStateFlow()

    private val _playerState: MutableStateFlow<PlayerState> = MutableStateFlow(
        PlayerState(
            isPlaying = false,
            currentPos = 1,
            tempo = 1.seconds,
            bars = 4
        )
    )
    val playerState: StateFlow<PlayerState> = _playerState.asStateFlow()
    private var playerJob: Job? = null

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
            .distinct()

        _state.value = _state.value.copy(
            bottomSheetState = ScaleDegreeSelectionBottomSheet(
                degrees = availableDegreesNotes,
                onClose = {
                    _state.value = _state.value.copy(
                        bottomSheetState = null,
                    )
                },
                onSelect = { pos ->
                    _state.value = _state.value.copy(
                        degrees = (_state.value.degrees + (pos + 1)),
                    )
                }
            )
        )
    }

    fun selectDegree(pos: Int) {
        _state.value = _state.value.copy(
            selectedDegreeIndex = pos,
        )
    }

    fun toggleTransposition() {
        _state.value = _state.value.copy(
            withTransposition = !_state.value.withTransposition,
        )
    }

    fun removeDegree(pos: Int) {
        _state.value = _state.value.copy(
            degrees = _state.value.degrees.filterIndexed { index,  _ -> index != pos },
            selectedDegreeIndex = if (pos == _state.value.selectedDegreeIndex) {
                null
            } else {
                _state.value.selectedDegreeIndex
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

    private fun launchPlayer() {
        playerJob = viewModelScope.launch {
            _playerState.value = _playerState.value.copy(
                isPlaying = true,
            )

            if (_state.value.selectedDegreeIndex == null && _state.value.degrees.isNotEmpty()) {
                _state.value = _state.value.copy(
                    selectedDegreeIndex = 0,
                )
            }
            while (_playerState.value.isPlaying) {
                delay(_playerState.value.tempo)
                _playerState.value = _playerState.value.copy(
                    currentPos = if (_playerState.value.currentPos == _playerState.value.bars) {
                        val degreeIndex = _state.value.selectedDegreeIndex ?: _state.value.degrees.firstOrNull()
                        degreeIndex?.let {
                            val nextDegreeIndex = (degreeIndex + 1) safeMod _state.value.degrees.size

                            _state.value = _state.value.copy(
                                selectedDegreeIndex = nextDegreeIndex,
                            )
                        }
                        1
                    } else {
                        _playerState.value.currentPos + 1
                    },
                )
            }
        }
    }

    private fun stopPlayer() {
        playerJob?.cancel()
        playerJob = null
        _playerState.value = _playerState.value.copy(
            isPlaying = false,
        )
    }

    fun togglePlayer() {
        if (_playerState.value.isPlaying) {
            stopPlayer()
        } else {
            launchPlayer()
        }
    }

    fun setPlayerPos(pos: Int) {
        _playerState.value = _playerState.value.copy(
            currentPos = pos,
        )
    }
}