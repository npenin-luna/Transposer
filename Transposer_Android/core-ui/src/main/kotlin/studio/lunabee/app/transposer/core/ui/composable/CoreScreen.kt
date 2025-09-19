package studio.lunabee.app.transposer.core.ui.composable

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import studio.lunabee.app.transposer.core.ui.theme.CoreTheme

@Composable
fun CoreScreen(
    onBack: (() -> Unit)? = null,
    title: String,
    content: @Composable () -> Unit,
) {
    Column {
        CoreTopBar(
            onBack = onBack,
            title = title,
        )
        Box(
            modifier = Modifier
                .fillMaxSize()
                .background(CoreTheme.colors.primaryContainer)
                .padding(horizontal = CoreTheme.spacing.medium)
        ) {
            content()
        }
    }
}