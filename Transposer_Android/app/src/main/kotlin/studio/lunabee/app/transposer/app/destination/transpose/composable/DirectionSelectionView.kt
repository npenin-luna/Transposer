package studio.lunabee.app.transposer.app.destination.transpose.composable

import androidx.compose.runtime.Composable
import studio.lunabee.app.transposer.app.composable.SubPartComposable
import studio.lunabee.app.transposer.core.ui.composable.CoreDropdownMenu
import studio.lunabee.app.transposer.domain.TranspositionHelper

@Composable
fun DirectionSelectionView(
    direction: TranspositionHelper.TranspositionDirection,
    onDirection: (TranspositionHelper.TranspositionDirection) -> Unit,
) {
    SubPartComposable(
        title = "Direction"
    ) {
        CoreDropdownMenu(
            selected = direction,
            elements = TranspositionHelper.TranspositionDirection.entries,
            toString = { it.name },
            onSelect = onDirection
        )
    }
}