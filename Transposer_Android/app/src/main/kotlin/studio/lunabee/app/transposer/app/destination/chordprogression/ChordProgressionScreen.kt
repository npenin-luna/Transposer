package studio.lunabee.app.transposer.app.destination.chordprogression

import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.navigationBarsPadding
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.rounded.Add
import androidx.compose.material3.Checkbox
import androidx.compose.material3.CheckboxDefaults
import androidx.compose.material3.Icon
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import org.koin.compose.viewmodel.koinViewModel
import studio.lunabee.app.transposer.app.composable.ChordView
import studio.lunabee.app.transposer.app.composable.NoteSelectionView
import studio.lunabee.app.transposer.app.composable.ScaleModeSelection
import studio.lunabee.app.transposer.app.composable.ScaleView
import studio.lunabee.app.transposer.app.destination.chordprogression.composable.DegreeList
import studio.lunabee.app.transposer.app.destination.chordprogression.composable.DropdownContent
import studio.lunabee.app.transposer.app.destination.chordprogression.composable.PlayerView
import studio.lunabee.app.transposer.app.destination.transpose.composable.DirectionSelectionView
import studio.lunabee.app.transposer.app.destination.transpose.composable.IntervalSelectionView
import studio.lunabee.app.transposer.core.ui.composable.CoreScreen
import studio.lunabee.app.transposer.core.ui.theme.CoreTheme

@Composable
fun ChordProgressionScreen(
    onBack: () -> Unit,
    viewModel: ChordProgressionViewModel = koinViewModel()
) {
    val state by viewModel.state.collectAsStateWithLifecycle()
    val playerState by viewModel.playerState.collectAsStateWithLifecycle()
    state.bottomSheetState?.BottomSheet()

    CoreScreen(
        title = "Chord Progression",
        onBack = onBack,
    ) {
        Column(
            modifier = Modifier
                .fillMaxSize()
                .verticalScroll(rememberScrollState())
                .navigationBarsPadding(),
            verticalArrangement = Arrangement.spacedBy(
                CoreTheme.spacing.medium,
            )
        ) {
            DropdownContent(
                title = "Player",
                expanded = false,
            ) {
                PlayerView(
                    playerState = playerState,
                    onTogglePlay = viewModel::togglePlayer,
                    onSetPos = viewModel::setPlayerPos,
                )
            }
            DropdownContent(
                title = "Scale selection",
                expanded = true,
            ) {
                Row(
                    horizontalArrangement = Arrangement.spacedBy(
                        CoreTheme.spacing.medium,
                    )
                ) {
                    NoteSelectionView(
                        state = state.initialNoteState,
                        listener = viewModel.noteSelectionListener,
                    )
                    ScaleModeSelection(
                        selected = state.scaleMode,
                        onSelect = viewModel::setScaleMode
                    )
                }
            }
            DropdownContent(
                title = "Transposition",
                expanded = false,
            ) {
                Column(
                    verticalArrangement = Arrangement.spacedBy(
                        CoreTheme.spacing.medium,
                    )
                ) {
                    TranspositionToggle(
                        isUsed = state.withTransposition,
                        onToggle = viewModel::toggleTransposition,
                    )
                    IntervalSelectionView(
                        selectedInterval = state.selectedInterval,
                        onInterval = viewModel::setInterval,
                    )
                    DirectionSelectionView(
                        direction = state.direction,
                        onDirection = viewModel::setDirection,
                    )
                }
            }
            ScaleView(
                modifier = Modifier
                    .clickable {
                        viewModel.selectScaleTransformation()
                    },
                scale = state.scaleTransformation?.let {
                    state.transposedScale.transform(it)
                } ?: state.transposedScale,
            )
            Row(
                modifier = Modifier
                    .fillMaxWidth()
                    .clickable {
                        viewModel.selectDegreeChord()
                    }
                    .padding(CoreTheme.spacing.small),
                verticalAlignment = Alignment.CenterVertically,
                horizontalArrangement = Arrangement.spacedBy(
                    space = CoreTheme.spacing.medium,
                    alignment = Alignment.CenterHorizontally,
                )
            ) {
                Text(
                    text = "Add degree",
                    color = CoreTheme.colors.primaryContent,
                    style = CoreTheme.typography.bodyLarge,
                )
                Icon(
                    imageVector = Icons.Rounded.Add,
                    contentDescription = null,
                    tint = CoreTheme.colors.primaryContent,
                )
            }
            DegreeList(
                degrees = state.degrees,
                selectedDegreeIndex = state.selectedDegreeIndex,
                onClick = { pos ->
                    viewModel.selectDegree(pos = pos)
                },
                onLongClick = { pos ->
                    viewModel.removeDegree(pos = pos)
                }
            )

            state.selectedChord?.let { chord ->
                ChordView(
                    chord = chord,
                )
            }
        }
    }
}

@Composable
private fun TranspositionToggle(
    isUsed: Boolean,
    onToggle: () -> Unit,
) {
    Row(
        verticalAlignment = Alignment.CenterVertically,
        horizontalArrangement = Arrangement.spacedBy(
            CoreTheme.spacing.medium,
        )
    ) {
        Checkbox(
            checked = isUsed,
            onCheckedChange = { onToggle() },
            colors = CheckboxDefaults.colors(
                checkedColor = CoreTheme.colors.secondaryContainer,
                uncheckedColor = CoreTheme.colors.primaryContent,
                checkmarkColor = CoreTheme.colors.secondaryContent,
            )
        )
        Text(
            text = "Use transposition",
            color = CoreTheme.colors.primaryContent,
            style = CoreTheme.typography.body,
        )
    }
}
