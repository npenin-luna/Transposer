package studio.lunabee.app.transposer.core.ui.composable

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.statusBarsPadding
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.rounded.ArrowBack
import androidx.compose.material.icons.rounded.ArrowBack
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.IconButtonDefaults
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import studio.lunabee.app.transposer.core.ui.theme.CoreTheme

@Composable
fun CoreTopBar(
    onBack: (() -> Unit)?,
    title: String,
) {
    Row(
        modifier = Modifier
            .background(CoreTheme.colors.primaryContainer)
            .statusBarsPadding()
            .padding(CoreTheme.spacing.medium),
        verticalAlignment = Alignment.CenterVertically,
        horizontalArrangement = Arrangement.spacedBy(CoreTheme.spacing.medium)
    ) {
        onBack?.let {
            IconButton(
                onClick = onBack,
                colors = IconButtonDefaults.iconButtonColors(
                    containerColor = Color.Transparent,
                    contentColor = CoreTheme.colors.primaryContent,
                )
            ) {
                Icon(
                    imageVector = Icons.AutoMirrored.Rounded.ArrowBack,
                    contentDescription = null,
                )
            }
        }
        Text(
            text = title,
            color = CoreTheme.colors.primaryContent,
            style = CoreTheme.typography.title,
        )
    }
}