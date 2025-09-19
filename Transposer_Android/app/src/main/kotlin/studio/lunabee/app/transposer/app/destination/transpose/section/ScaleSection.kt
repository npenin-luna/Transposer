package studio.lunabee.app.transposer.app.destination.transpose.section

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.FlowRow
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import studio.lunabee.app.transposer.app.composable.ScaleModeSelection
import studio.lunabee.app.transposer.app.composable.ScaleView
import studio.lunabee.app.transposer.app.destination.transpose.TranspositionViewModel
import studio.lunabee.app.transposer.app.composable.SubPartComposable
import studio.lunabee.app.transposer.app.destination.transpose.state.TranspositionState
import studio.lunabee.app.transposer.app.ext.UiName
import studio.lunabee.app.transposer.core.ui.composable.CoreDropdownMenu
import studio.lunabee.app.transposer.core.ui.theme.CoreTheme
import studio.lunabee.app.transposer.data.Mode

@Composable
fun ScaleSection(
    state: TranspositionState,
    viewModel: TranspositionViewModel,
) {
    Column(
        verticalArrangement = Arrangement.spacedBy(
            CoreTheme.spacing.medium,
        )
    ) {
        ScaleModeSelection(
            selected = state.scaleMode,
            onSelect = viewModel::setScaleMode
        )
        ScaleView(
            scale = state.transposedScale,
        )
    }
}