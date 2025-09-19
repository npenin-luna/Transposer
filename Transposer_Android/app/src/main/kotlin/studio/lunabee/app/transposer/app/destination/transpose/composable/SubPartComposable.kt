package studio.lunabee.app.transposer.app.destination.transpose.composable

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import studio.lunabee.app.transposer.core.ui.theme.CoreTheme

@Composable
fun SubPartComposable(
    title: String,
    content: @Composable () -> Unit,
) {
    Column(
        verticalArrangement = Arrangement.spacedBy(
            CoreTheme.spacing.small,
        )
    ) {
        Text(
            text = title,
            color = CoreTheme.colors.primaryContent,
            style = CoreTheme.typography.bodyLarge,
        )
        content()
    }
}