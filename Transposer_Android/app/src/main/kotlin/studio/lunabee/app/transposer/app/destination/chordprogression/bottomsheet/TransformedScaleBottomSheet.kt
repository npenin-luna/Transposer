package studio.lunabee.app.transposer.app.destination.chordprogression.bottomsheet

import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import studio.lunabee.app.transposer.app.composable.ScaleView
import studio.lunabee.app.transposer.app.ext.UiName
import studio.lunabee.app.transposer.core.ui.bottomsheet.CoreBottomSheetHolder
import studio.lunabee.app.transposer.core.ui.bottomsheet.CoreBottomSheetState
import studio.lunabee.app.transposer.core.ui.theme.CoreTheme
import studio.lunabee.app.transposer.data.Scale
import studio.lunabee.app.transposer.data.ScaleTransformation

class ScaleTransformationBottomSheet(
    private val onClose: () -> Unit,
    private val scale: Scale,
    private val onSelect: (ScaleTransformation?) -> Unit,
): CoreBottomSheetState {
    @Composable
    override fun BottomSheet() {
        CoreBottomSheetHolder(
            onClose = onClose,
        ) { closeWithAnim ->
            Column(
                modifier = Modifier
                    .verticalScroll(rememberScrollState())
                    .padding(CoreTheme.spacing.medium),
                verticalArrangement = Arrangement.spacedBy(
                    CoreTheme.spacing.medium
                )
            ) {
                ScaleTransformationView(
                    title = "Default",
                    scale = scale,
                    onClick = {
                        onSelect(null)
                        closeWithAnim()
                    }
                )
                ScaleTransformation.All.forEach { scaleTransformation ->
                    ScaleTransformationView(
                        title = scaleTransformation.UiName,
                        scale = scale.transform(scaleTransformation),
                        onClick = {
                            onSelect(scaleTransformation)
                            closeWithAnim()
                        }
                    )
                }
            }
        }
    }

    @Composable
    private fun ScaleTransformationView(
        scale: Scale,
        title: String,
        onClick: () -> Unit,
    ) {
        Column(
            modifier = Modifier
                .clickable {
                    onClick()
                },
            verticalArrangement = Arrangement.spacedBy(
                CoreTheme.spacing.small
            )
        ) {
            Text(
                text = title,
                color = CoreTheme.colors.primaryContent,
                style = CoreTheme.typography.bodyLarge,
            )
            ScaleView(
                scale = scale,
            )
        }
    }
}