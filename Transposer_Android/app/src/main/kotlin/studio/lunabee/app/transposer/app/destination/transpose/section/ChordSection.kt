package studio.lunabee.app.transposer.app.destination.transpose.section

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.FlowRow
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.size
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.rounded.Add
import androidx.compose.material.icons.rounded.Delete
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.IconButtonDefaults
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.unit.dp
import studio.lunabee.app.transposer.app.destination.transpose.TranspositionViewModel
import studio.lunabee.app.transposer.app.destination.transpose.composable.BoxedItemMode
import studio.lunabee.app.transposer.app.destination.transpose.composable.SubPartComposable
import studio.lunabee.app.transposer.app.destination.transpose.state.TranspositionState
import studio.lunabee.app.transposer.app.ext.UiLongName
import studio.lunabee.app.transposer.app.ext.UiName
import studio.lunabee.app.transposer.core.ui.composable.CoreDropdownMenu
import studio.lunabee.app.transposer.core.ui.theme.CoreTheme
import studio.lunabee.app.transposer.data.Chord

@Composable
fun ChordSection(
    state: TranspositionState,
    viewModel: TranspositionViewModel,
) {
    Column(
        verticalArrangement = Arrangement.spacedBy(
            CoreTheme.spacing.medium,
        )
    ) {
        SubPartComposable(
            title = "Denomination"
        ) {
            CoreDropdownMenu(
                elements = Chord.Denomination.All,
                toString = { it.UiLongName },
                selected = state.chordDenomination,
                onSelect = viewModel::setChordDenomination,
            )
        }

        Column {
            Row(
                verticalAlignment = Alignment.CenterVertically,
                horizontalArrangement = Arrangement.spacedBy(
                    CoreTheme.spacing.medium,
                )
            ) {
                Text(
                    modifier = Modifier.weight(1f),
                    text = "Modifiers",
                    color = CoreTheme.colors.primaryContent,
                    style = CoreTheme.typography.bodyLarge,
                )
                IconButton(
                    onClick = viewModel::selectChordModifier,
                    colors = IconButtonDefaults.iconButtonColors(
                        containerColor = Color.Transparent,
                        contentColor = CoreTheme.colors.primaryContent,
                    )
                ) {
                    Icon(
                        imageVector = Icons.Rounded.Add,
                        contentDescription = null,
                        tint = CoreTheme.colors.primaryContent,
                    )
                }
            }
            ChordModifierList(
                onRemove = viewModel::removeChordModifier,
                modifiers = state.chordModifiers,
            )
            Box(
                modifier = Modifier.fillMaxWidth(),
                contentAlignment = Alignment.Center,
            ) {
                Column(
                    verticalArrangement = Arrangement
                        .spacedBy(CoreTheme.spacing.medium),
                    horizontalAlignment = Alignment.CenterHorizontally,
                ) {
                    Text(
                        text = state.transposedChord.UiName,
                        color = CoreTheme.colors.primaryContent,
                        style = CoreTheme.typography.headline,
                    )
                    FlowRow(
                        horizontalArrangement = Arrangement.spacedBy(
                            CoreTheme.spacing.medium,
                        ),
                        verticalArrangement = Arrangement.spacedBy(
                            CoreTheme.spacing.medium,
                        )
                    ) {
                        state.transposedChord.notes.forEach { note ->
                            Text(
                                text = note.UiName,
                                color = CoreTheme.colors.primaryContent,
                                style = CoreTheme.typography.smallHeadline,
                            )
                        }
                    }
                }
            }
        }
    }
}

@Composable
private fun ChordModifierList(
    onRemove: (Chord.Modifier) -> Unit,
    modifiers: List<Chord.Modifier>
) {
    Column(
        modifier = Modifier
            .fillMaxWidth(),
        verticalArrangement = Arrangement.spacedBy(2.dp)
    ) {
        modifiers.forEachIndexed { index, modifier ->
            ChordModifierItem(
                chordModifier = modifier,
                onRemove = { onRemove(modifier) },
                mode = BoxedItemMode.fromList(
                    index = index,
                    list = modifiers,
                )
            )
        }
    }
}

@Composable
private fun ChordModifierItem(
    mode: BoxedItemMode,
    chordModifier: Chord.Modifier,
    onRemove: () -> Unit,
) {
    Row(
        modifier = Modifier
            .fillMaxWidth()
            .clip(mode.shape())
            .background(CoreTheme.colors.secondaryContainer),
        verticalAlignment = Alignment.CenterVertically,
        horizontalArrangement = Arrangement.spacedBy(
            CoreTheme.spacing.small,
        )
    ) {
        Spacer(
            modifier = Modifier.size(48.dp)
        )
        Text(
            modifier = Modifier
                .weight(1f),
            text = chordModifier.UiLongName,
            color = CoreTheme.colors.secondaryContent,
            style = CoreTheme.typography.body,
        )
        IconButton(
            onClick = onRemove,
            colors = IconButtonDefaults.iconButtonColors(
                containerColor = Color.Transparent,
                contentColor = CoreTheme.colors.errorContent,
            )
        ) {
            Icon(
                imageVector = Icons.Rounded.Delete,
                contentDescription = null,
                tint = CoreTheme.colors.errorContainer,
            )
        }
    }
}

