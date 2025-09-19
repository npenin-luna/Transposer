package studio.lunabee.app.transposer.app.destination.home

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import studio.lunabee.app.transposer.core.ui.composable.CoreScreen
import studio.lunabee.app.transposer.core.ui.theme.CoreTheme

@Composable
fun HomeScreen(
    toTranspose: () -> Unit,
    toChordProgression: () -> Unit,
) {
    CoreScreen(
        onBack = null,
        title = "Transposer",
    ) {
        Column(
            modifier = Modifier
                .fillMaxSize(),
            verticalArrangement = Arrangement.Center,
            horizontalAlignment = Alignment.CenterHorizontally,
        ) {
            Button(
                onClick = toTranspose,
                colors = ButtonDefaults.buttonColors(
                    contentColor = CoreTheme.colors.secondaryContent,
                    containerColor = CoreTheme.colors.secondaryContainer,
                )
            ) {
                Text(
                    text = "Transpose",
                    color = CoreTheme.colors.secondaryContent,
                    style = CoreTheme.typography.body,
                )
            }

            Button(
                onClick = toChordProgression,
                colors = ButtonDefaults.buttonColors(
                    contentColor = CoreTheme.colors.secondaryContent,
                    containerColor = CoreTheme.colors.secondaryContainer,
                )
            ) {
                Text(
                    text = "Chord Progression",
                    color = CoreTheme.colors.secondaryContent,
                    style = CoreTheme.typography.body,
                )
            }
        }
    }
}