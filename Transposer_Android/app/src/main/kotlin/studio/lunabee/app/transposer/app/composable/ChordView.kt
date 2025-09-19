package studio.lunabee.app.transposer.app.composable

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.FlowRow
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import studio.lunabee.app.transposer.app.ext.UiName
import studio.lunabee.app.transposer.core.ui.theme.CoreTheme
import studio.lunabee.app.transposer.data.Chord

@Composable
fun ChordView(
    chord: Chord,
    modifier: Modifier = Modifier,
) {
    Box(
        modifier = modifier.fillMaxWidth(),
        contentAlignment = Alignment.Center,
    ) {
        Column(
            verticalArrangement = Arrangement
                .spacedBy(CoreTheme.spacing.medium),
            horizontalAlignment = Alignment.CenterHorizontally,
        ) {
            Text(
                text = chord.UiName,
                color = CoreTheme.colors.primaryContent,
                style = CoreTheme.typography.headline,
            )
            FlowRow(
                horizontalArrangement = Arrangement.spacedBy(
                    CoreTheme.spacing.medium,
                ),
                verticalArrangement = Arrangement.spacedBy(
                    CoreTheme.spacing.medium,
                )
            ) {
                chord.notes.forEach { note ->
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