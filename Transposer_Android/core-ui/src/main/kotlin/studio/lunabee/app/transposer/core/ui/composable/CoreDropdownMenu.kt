package studio.lunabee.app.transposer.core.ui.composable

import androidx.compose.animation.core.animateFloatAsState
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.padding
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.rounded.ArrowDropDown
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.DropdownMenu
import androidx.compose.material3.DropdownMenuItem
import androidx.compose.material3.Icon
import androidx.compose.material3.MenuDefaults
import androidx.compose.material3.MenuItemColors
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
fun <T> CoreDropdownMenu(
    elements: List<T>,
    toString: (T) -> String,
    selected: T,
    onSelect: (selected: T) -> Unit,
) {
    var isExpanded by rememberSaveable {
        mutableStateOf(false)
    }

    val rotation by animateFloatAsState(
        targetValue = if (isExpanded) 180f else 0f,
    )

    Box {
        Card(
            colors = CardDefaults.cardColors(
                containerColor = CoreTheme.colors.secondaryContainer,
                contentColor = CoreTheme.colors.secondaryContent,
            )
        ) {
            Row(
                modifier = Modifier
                    .clickable {
                        isExpanded = !isExpanded
                    }
                    .padding(all = CoreTheme.spacing.medium),
                verticalAlignment = Alignment.CenterVertically,
                horizontalArrangement = Arrangement.spacedBy(
                    CoreTheme.spacing.medium,
                )
            ) {
                Text(
                    text = toString(selected),
                    color = CoreTheme.colors.secondaryContent,
                    style = CoreTheme.typography.body,
                )
                Icon(
                    modifier = Modifier
                        .rotate(rotation),
                    imageVector = Icons.Rounded.ArrowDropDown,
                    tint = CoreTheme.colors.secondaryContent,
                    contentDescription = null,
                )
            }
        }
        DropdownMenu(
            expanded = isExpanded,
            onDismissRequest = { isExpanded = false },
            containerColor = CoreTheme.colors.secondaryContainer,
        ) {
            elements.forEach { element ->
                DropdownMenuItem(
                    colors = MenuDefaults.itemColors(
                        textColor = CoreTheme.colors.secondaryContent,
                    ),
                    text = {
                        Text(
                            text = toString(element),
                            color = CoreTheme.colors.secondaryContent,
                            style = CoreTheme.typography.body,
                        )
                    },
                    onClick = {
                        isExpanded = false
                        onSelect(element)
                    }
                )
            }
        }
    }
}