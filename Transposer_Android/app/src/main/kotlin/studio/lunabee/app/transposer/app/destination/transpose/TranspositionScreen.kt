package studio.lunabee.app.transposer.app.destination.transpose

import androidx.compose.animation.AnimatedContent
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.navigationBarsPadding
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.verticalScroll
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.ui.Modifier
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import org.koin.compose.viewmodel.koinViewModel
import studio.lunabee.app.transposer.app.destination.transpose.composable.DirectionSelectionView
import studio.lunabee.app.transposer.app.destination.transpose.composable.IntervalSelectionView
import studio.lunabee.app.transposer.app.destination.transpose.composable.NoteSelectionView
import studio.lunabee.app.transposer.app.destination.transpose.composable.SubPartComposable
import studio.lunabee.app.transposer.app.destination.transpose.section.ChordSection
import studio.lunabee.app.transposer.app.destination.transpose.section.NoteSection
import studio.lunabee.app.transposer.app.destination.transpose.section.ScaleSection
import studio.lunabee.app.transposer.core.ui.composable.CoreDropdownMenu
import studio.lunabee.app.transposer.core.ui.composable.CoreScreen
import studio.lunabee.app.transposer.core.ui.theme.CoreTheme

@Composable
fun TranspositionScreen(
    onBack: () -> Unit,
    viewModel: TranspositionViewModel = koinViewModel(),
) {
    val state by viewModel.state.collectAsStateWithLifecycle()

    state.bottomSheetState?.BottomSheet()

    CoreScreen(
        onBack = onBack,
        title = "Transposition",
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
            SubPartComposable(
                title = "Select Transposition Mode"
            ) {
                CoreDropdownMenu(
                    elements = TranspositionMode.entries,
                    selected = state.selectedTranspositionMode,
                    toString = { it.value },
                    onSelect = viewModel::setTranspositionMode
                )
            }

            NoteSelectionView(
                state = state.noteState,
                listener = viewModel.noteListener,
            )

            IntervalSelectionView(
                selectedInterval = state.selectedInterval,
                onInterval = viewModel::setInterval,
            )
            DirectionSelectionView(
                direction = state.direction,
                onDirection = viewModel::setDirection,
            )

            AnimatedContent(
                targetState = state.selectedTranspositionMode,
            ) { mode ->
                when (mode) {
                    TranspositionMode.Note -> NoteSection(
                        state = state,
                        viewModel = viewModel,
                    )

                    TranspositionMode.Scale -> ScaleSection(
                        state = state,
                        viewModel = viewModel,
                    )

                    TranspositionMode.Chord -> ChordSection(
                        state = state,
                        viewModel = viewModel,
                    )
                }
            }
        }
    }
}