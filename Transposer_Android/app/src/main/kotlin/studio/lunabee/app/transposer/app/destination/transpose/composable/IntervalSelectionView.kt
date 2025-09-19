package studio.lunabee.app.transposer.app.destination.transpose.composable

import androidx.compose.runtime.Composable
import studio.lunabee.app.transposer.app.composable.SubPartComposable
import studio.lunabee.app.transposer.app.ext.UiName
import studio.lunabee.app.transposer.core.ui.composable.CoreDropdownMenu
import studio.lunabee.app.transposer.data.Interval

@Composable
fun IntervalSelectionView(
    selectedInterval: Interval,
    onInterval: (Interval) -> Unit,
) {
    SubPartComposable(
        title = "Interval"
    ) {
        CoreDropdownMenu(
            elements = Interval.OrderedInterval,
            onSelect = onInterval,
            toString = { it.UiName },
            selected = selectedInterval,
        )
    }
}