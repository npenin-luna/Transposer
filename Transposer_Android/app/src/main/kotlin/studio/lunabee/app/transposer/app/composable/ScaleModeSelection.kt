package studio.lunabee.app.transposer.app.composable

import androidx.compose.runtime.Composable
import studio.lunabee.app.transposer.app.ext.UiName
import studio.lunabee.app.transposer.core.ui.composable.CoreDropdownMenu
import studio.lunabee.app.transposer.data.Mode

@Composable
fun ScaleModeSelection(
    selected: Mode,
    onSelect: (Mode) -> Unit,
) {
    SubPartComposable(
        title = "Scale Mode"
    ) {
        CoreDropdownMenu(
            elements = Mode.OrderedModes,
            toString = { it.UiName },
            selected = selected,
            onSelect = onSelect,
        )
    }
}