package studio.lunabee.app.transposer.app.destination.chordprogression.composable

import androidx.compose.foundation.background
import androidx.compose.foundation.combinedClickable
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.unit.dp
import studio.lunabee.app.transposer.core.ui.theme.CoreTheme

@Composable
fun DegreeItem(
    degree: Int,
    isSelected: Boolean,
    onClick: () -> Unit,
    onLongClick: () -> Unit,
) {
    Box(
        modifier = Modifier
            .size(80.dp)
            .clip(CircleShape)
            .background(
                if (isSelected) {
                    CoreTheme.colors.accentContainer
                } else {
                    CoreTheme.colors.secondaryContainer
                }
            )
            .combinedClickable(
                onClick = onClick,
                onLongClick = onLongClick,
            ),
        contentAlignment = Alignment.Center,
    ) {
        Text(
            text = degree.toRoman(),
            color = if (isSelected) {
                CoreTheme.colors.accentContent
            } else {
                CoreTheme.colors.secondaryContent
            },
            style = CoreTheme.typography.smallHeadline,
        )
    }
}

private fun Int.toRoman(): String =
    when (this) {
        1 -> "I"
        2 -> "II"
        3 -> "III"
        4 -> "IV"
        5 -> "V"
        6 -> "VI"
        7 -> "VII"
        else -> error("Degree should not surpass seven: $this")
    }