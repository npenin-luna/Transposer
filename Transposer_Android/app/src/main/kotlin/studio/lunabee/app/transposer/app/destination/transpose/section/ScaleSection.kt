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
import studio.lunabee.app.transposer.app.destination.transpose.TranspositionViewModel
import studio.lunabee.app.transposer.app.destination.transpose.composable.SubPartComposable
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
        SubPartComposable(
            title = "Scale Mode"
        ) {
            CoreDropdownMenu(
                elements = Mode.OrderedModes,
                toString = { it.UiName },
                selected = state.scaleMode,
                onSelect = viewModel::setScaleMode,
            )
        }

        Box(
            modifier = Modifier
                .fillMaxWidth(),
            contentAlignment = Alignment.Center,
        ) {
            FlowRow(
                horizontalArrangement = Arrangement.spacedBy(
                    CoreTheme.spacing.medium,
                ),
                verticalArrangement = Arrangement.spacedBy(
                    CoreTheme.spacing.medium,
                )
            ) {
                state.transposedScale.notes.forEach { note ->
                    Text(
                        text = note.UiName,
                        color = CoreTheme.colors.primaryContent,
                        style = CoreTheme.typography.smallHeadline,
                    )
                }
            }
        }
    }
}