package studio.lunabee.app.transposer.app.destination.chordprogression.bottomsheet

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import studio.lunabee.app.transposer.app.destination.chordprogression.composable.DegreeList
import studio.lunabee.app.transposer.core.ui.bottomsheet.CoreBottomSheetHolder
import studio.lunabee.app.transposer.core.ui.bottomsheet.CoreBottomSheetState
import studio.lunabee.app.transposer.core.ui.theme.CoreTheme

class ScaleDegreeSelectionBottomSheet(
    private val degrees: List<Int>,
    private val onClose: () -> Unit,
    private val onSelect: (pos: Int) -> Unit,
) : CoreBottomSheetState {
    @Composable
    override fun BottomSheet() {
        CoreBottomSheetHolder(
            onClose = onClose,
        ) { closeWithAnim ->
            Column(
                modifier = Modifier
                    .padding(CoreTheme.spacing.medium),
                verticalArrangement = Arrangement.spacedBy(
                    CoreTheme.spacing.medium
                )
            ) {
                Text(
                    text = "Select a degree",
                    color = CoreTheme.colors.primaryContent,
                    style = CoreTheme.typography.subTitle,
                )
                DegreeList(
                    degrees = degrees,
                    onClick = {
                        onSelect(it)
                        closeWithAnim()
                    },
                    selectedDegreeIndex = null,
                    onLongClick = {},
                )
            }
        }
    }
}