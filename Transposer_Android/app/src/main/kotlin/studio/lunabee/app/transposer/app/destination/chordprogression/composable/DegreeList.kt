package studio.lunabee.app.transposer.app.destination.chordprogression.composable

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.FlowRow
import androidx.compose.runtime.Composable
import studio.lunabee.app.transposer.core.ui.theme.CoreTheme

@Composable
fun DegreeList(
    degrees: List<Int>,
    selectedDegreeIndex: Int?,
    onClick: (pos: Int) -> Unit,
    onLongClick: (pos: Int) -> Unit,
) {
    FlowRow(
        horizontalArrangement = Arrangement.spacedBy(
            CoreTheme.spacing.medium,
        ),
        verticalArrangement = Arrangement.spacedBy(
            CoreTheme.spacing.medium,
        )
    ) {
        degrees.forEachIndexed { index, degree ->
            DegreeItem(
                degree = degree,
                onClick = { onClick(index) },
                isSelected = selectedDegreeIndex == index,
                onLongClick = { onLongClick(index) }
            )
        }
    }
}