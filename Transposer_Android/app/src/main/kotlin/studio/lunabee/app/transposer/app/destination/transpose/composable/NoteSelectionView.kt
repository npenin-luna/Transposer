package studio.lunabee.app.transposer.app.destination.transpose.composable

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.rounded.Autorenew
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.IconButtonDefaults
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import studio.lunabee.app.transposer.app.destination.transpose.state.NoteSelectionState
import studio.lunabee.app.transposer.app.ext.UiName
import studio.lunabee.app.transposer.core.ui.theme.CoreTheme

@Composable
fun NoteSelectionView(
    state: NoteSelectionState,
    listener: NoteSelectionListener,
) {
    Row(
        modifier = Modifier
            .height(100.dp),
        verticalAlignment = Alignment.CenterVertically,
        horizontalArrangement = Arrangement.spacedBy(CoreTheme.spacing.medium),
    ) {
        Box(
            modifier = Modifier
                .size(100.dp)
                .background(
                    color = CoreTheme.colors.secondaryContainer,
                    shape = RoundedCornerShape(10.dp)
                ),
            contentAlignment = Alignment.Center,
        ) {
            Text(
                text = state.selectedNote.UiName,
                color = CoreTheme.colors.secondaryContent,
                style = CoreTheme.typography.smallHeadline,
            )
        }

        Column(
            verticalArrangement = Arrangement.spacedBy(
                CoreTheme.spacing.small,
            )
        ) {
            Button(
                modifier = Modifier
                    .width(100.dp)
                    .weight(1f),
                onClick = listener::increment,
                colors = ButtonDefaults.buttonColors(
                    containerColor = CoreTheme.colors.secondaryContainer,
                ),
                shape = RoundedCornerShape(
                    topStart = 10.dp,
                    topEnd = 10.dp,
                )
            ) {
                Text(
                    text = "Up",
                    color = CoreTheme.colors.secondaryContent,
                    style = CoreTheme.typography.body,
                )
            }

            Button(
                modifier = Modifier
                    .width(100.dp)
                    .weight(1f),
                onClick = listener::decrement,
                colors = ButtonDefaults.buttonColors(
                    containerColor = CoreTheme.colors.secondaryContainer,
                ),
                shape = RoundedCornerShape(
                    bottomStart = 10.dp,
                    bottomEnd = 10.dp,
                )
            ) {
                Text(
                    text = "Down",
                    color = CoreTheme.colors.secondaryContent,
                    style = CoreTheme.typography.body,
                )
            }
        }

        if (state.enharmonic.size > 1) {
            IconButton(
                onClick = listener::switchEnharmonic,
                colors = IconButtonDefaults.iconButtonColors(
                    containerColor = CoreTheme.colors.secondaryContainer,
                    contentColor = CoreTheme.colors.secondaryContent,
                )
            ) {
                Icon(
                    imageVector = Icons.Rounded.Autorenew,
                    contentDescription = null,
                )
            }
        }
    }
}

interface NoteSelectionListener {
    fun increment()
    fun decrement()
    fun switchEnharmonic()
}