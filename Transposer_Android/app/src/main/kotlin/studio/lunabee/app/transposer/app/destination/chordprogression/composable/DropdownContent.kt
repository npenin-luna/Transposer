package studio.lunabee.app.transposer.app.destination.chordprogression.composable

import androidx.compose.animation.AnimatedVisibility
import androidx.compose.animation.core.animateFloatAsState
import androidx.compose.animation.expandVertically
import androidx.compose.animation.shrinkVertically
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.rounded.ArrowDropDown
import androidx.compose.material3.Icon
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.saveable.rememberSaveable
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.rotate
import studio.lunabee.app.transposer.core.ui.theme.CoreTheme

@Composable
fun DropdownContent(
    title: String,
    expanded: Boolean,
    content: @Composable () -> Unit,
) {
    var isExpanded by rememberSaveable {
        mutableStateOf(expanded)
    }

    val rotation by animateFloatAsState(
        targetValue = if (isExpanded) 180f else 0f,
    )

    Column {
        Row(
            modifier = Modifier
                .fillMaxWidth()
                .clickable {
                    isExpanded = !isExpanded
                }
                .padding(vertical = CoreTheme.spacing.medium),
            verticalAlignment = Alignment.CenterVertically,
            horizontalArrangement = Arrangement.spacedBy(
                CoreTheme.spacing.medium,
            )
        ) {
            Text(
                text = title,
                color = CoreTheme.colors.primaryContent,
                style = CoreTheme.typography.bodyLarge,
            )
            Icon(
                modifier = Modifier
                    .rotate(rotation),
                imageVector = Icons.Rounded.ArrowDropDown,
                tint = CoreTheme.colors.primaryContent,
                contentDescription = null,
            )
        }
        AnimatedVisibility(
            visible = isExpanded,
            enter = expandVertically(),
            exit = shrinkVertically(),
        ) {
            content()
        }
    }
}