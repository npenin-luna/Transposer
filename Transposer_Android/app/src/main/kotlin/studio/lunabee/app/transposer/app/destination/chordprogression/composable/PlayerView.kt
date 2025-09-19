package studio.lunabee.app.transposer.app.destination.chordprogression.composable

import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.FlowRow
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.rounded.Pause
import androidx.compose.material.icons.rounded.PlayArrow
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButtonDefaults
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.unit.dp
import studio.lunabee.app.transposer.app.destination.chordprogression.PlayerState
import studio.lunabee.app.transposer.core.ui.theme.CoreTheme

@Composable
fun PlayerView(
    playerState: PlayerState,
    onTogglePlay: () -> Unit,
    onSetPos: (pos: Int) -> Unit,
) {
    Row(
        horizontalArrangement = Arrangement.spacedBy(
            CoreTheme.spacing.medium,
        ),
        verticalAlignment = Alignment.CenterVertically,
    ) {
        FlowRow(
            horizontalArrangement = Arrangement.spacedBy(
                CoreTheme.spacing.medium,
            ),
            verticalArrangement = Arrangement.spacedBy(
                CoreTheme.spacing.medium,
            )
        ) {
            (1..playerState.bars).forEach { bar ->
                PlayerBarItem(
                    isFocused = bar == playerState.currentPos,
                    onClick = {
                        onSetPos(bar)
                    }
                )
            }
        }

        PlayerStatus(
            isPlaying = playerState.isPlaying,
            onToggle = onTogglePlay,
        )
    }
}

@Composable
private fun PlayerStatus(
    isPlaying: Boolean,
    onToggle: () -> Unit,
) {

    val colors = if (isPlaying) {
        IconButtonDefaults.iconButtonColors(
            containerColor = CoreTheme.colors.accentContainer,
            contentColor = CoreTheme.colors.accentContent,
        )
    } else {
        IconButtonDefaults.iconButtonColors(
            containerColor = CoreTheme.colors.secondaryContainer,
            contentColor = CoreTheme.colors.secondaryContent,
        )
    }

    Box(
        modifier = Modifier
            .clip(CircleShape)
            .background(colors.containerColor)
            .size(40.dp)
            .clickable {
                onToggle()
            },
        contentAlignment = Alignment.Center,
    ) {
        Icon(
            imageVector = if (isPlaying) {
                Icons.Rounded.Pause
            } else {
                Icons.Rounded.PlayArrow
            },
            contentDescription = null,
            tint = colors.contentColor,
        )
    }
}

@Composable
private fun PlayerBarItem(
    isFocused: Boolean,
    onClick: () -> Unit,
) {
    Box(
        modifier = Modifier
            .size(40.dp)
            .clip(CircleShape)
            .background(
                if (isFocused) {
                    CoreTheme.colors.secondaryContent
                } else {
                    CoreTheme.colors.accentContent
                }
            ).clickable { onClick() }
    )
}