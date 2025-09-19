package studio.lunabee.app.transposer.app.composable

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.FlowRow
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import studio.lunabee.app.transposer.app.ext.UiName
import studio.lunabee.app.transposer.core.ui.theme.CoreTheme
import studio.lunabee.app.transposer.data.Scale

@Composable
fun ScaleView(
    scale: Scale,
    modifier: Modifier = Modifier,
) {
    Box(
        modifier = modifier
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
            scale.notes.forEach { note ->
                Text(
                    text = note.UiName,
                    color = CoreTheme.colors.primaryContent,
                    style = CoreTheme.typography.smallHeadline,
                )
            }
        }
    }
}