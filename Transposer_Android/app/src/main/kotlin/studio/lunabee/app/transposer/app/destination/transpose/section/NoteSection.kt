package studio.lunabee.app.transposer.app.destination.transpose.section

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import studio.lunabee.app.transposer.app.destination.transpose.TranspositionViewModel
import studio.lunabee.app.transposer.app.destination.transpose.state.TranspositionState
import studio.lunabee.app.transposer.app.ext.UiName
import studio.lunabee.app.transposer.core.ui.theme.CoreTheme

@Composable
fun NoteSection(
    state: TranspositionState,
    viewModel: TranspositionViewModel,
) {
    Column(
        verticalArrangement = Arrangement.spacedBy(
            CoreTheme.spacing.medium,
        )
    ) {
        Box(
            modifier = Modifier
                .fillMaxWidth(),
            contentAlignment = Alignment.Center,
        ) {
            Text(
                text = state.transposedNote.UiName,
                color = CoreTheme.colors.primaryContent,
                style = CoreTheme.typography.headline,
            )
        }
    }
}