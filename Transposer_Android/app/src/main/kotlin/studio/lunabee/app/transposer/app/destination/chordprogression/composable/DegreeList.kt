package studio.lunabee.app.transposer.app.destination.chordprogression.composable

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.FlowRow
import androidx.compose.runtime.Composable
import studio.lunabee.app.transposer.core.ui.theme.CoreTheme

@Composable
fun DegreeList(
    degrees: List<Int>,
    selectedDegree: Int?,
    onClick: (degree: Int) -> Unit,
    onLongClick: (degree: Int) -> Unit,
) {
    FlowRow(
        horizontalArrangement = Arrangement.spacedBy(
            CoreTheme.spacing.medium,
        ),
        verticalArrangement = Arrangement.spacedBy(
            CoreTheme.spacing.medium,
        )
    ) {
        degrees.forEach { degree ->
            DegreeItem(
                degree = degree,
                onClick = { onClick(degree) },
                isSelected = selectedDegree == degree,
                onLongClick = { onLongClick(degree) }
            )
        }
    }
}