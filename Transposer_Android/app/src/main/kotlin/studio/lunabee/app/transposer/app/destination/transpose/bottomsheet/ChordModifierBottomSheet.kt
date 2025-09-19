package studio.lunabee.app.transposer.app.destination.transpose.bottomsheet

import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.unit.dp
import studio.lunabee.app.transposer.app.destination.transpose.composable.BoxedItemMode
import studio.lunabee.app.transposer.app.ext.UiLongName
import studio.lunabee.app.transposer.core.ui.bottomsheet.CoreBottomSheetHolder
import studio.lunabee.app.transposer.core.ui.bottomsheet.CoreBottomSheetState
import studio.lunabee.app.transposer.core.ui.theme.CoreTheme
import studio.lunabee.app.transposer.data.Chord

class ChordModifierBottomSheet(
    private val modifiers: List<Chord.Modifier>,
    private val onSelect: (Chord.Modifier) -> Unit,
    private val onDismiss: () -> Unit,
): CoreBottomSheetState {
    @Composable
    override fun BottomSheet() {
        CoreBottomSheetHolder(
            onClose = onDismiss,
        ) { closeWithAnim ->
            Column(
                modifier = Modifier
                    .padding(CoreTheme.spacing.medium),
                verticalArrangement = Arrangement.spacedBy(
                    CoreTheme.spacing.medium
                )
            ) {
                Text(
                    text = "Choose a modifier",
                    color = CoreTheme.colors.primaryContent,
                    style = CoreTheme.typography.subTitle,
                )
                Column(
                    verticalArrangement = Arrangement.spacedBy(2.dp)
                ) {
                    modifiers.forEachIndexed { index, modifier ->
                        val mode = BoxedItemMode.fromList(
                            index = index,
                            list = modifiers,
                        )

                        Box(
                            modifier = Modifier
                                .fillMaxWidth()
                                .clip(mode.shape())
                                .background(CoreTheme.colors.secondaryContainer)
                                .clickable {
                                    onSelect(modifier)
                                    closeWithAnim()
                                }
                                .padding(CoreTheme.spacing.large),
                            contentAlignment = Alignment.Center,
                        ) {
                            Text(
                                text = modifier.UiLongName,
                                color = CoreTheme.colors.secondaryContent,
                                style = CoreTheme.typography.body,
                            )
                        }
                    }
                }
            }
        }
    }
}