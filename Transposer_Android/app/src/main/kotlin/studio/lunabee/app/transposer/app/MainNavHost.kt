package studio.lunabee.app.transposer.app

import androidx.compose.foundation.background
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import studio.lunabee.app.transposer.app.destination.chordprogression.ChordProgressionDestination
import studio.lunabee.app.transposer.app.destination.chordprogression.ChordProgressionScreen
import studio.lunabee.app.transposer.app.destination.home.HomeDestination
import studio.lunabee.app.transposer.app.destination.home.HomeScreen
import studio.lunabee.app.transposer.app.destination.transpose.TranspositionDestination
import studio.lunabee.app.transposer.app.destination.transpose.TranspositionScreen
import studio.lunabee.app.transposer.core.ui.theme.CoreTheme

@Composable
fun MainNavHost() {
    val navController = rememberNavController()

    NavHost(
        modifier = Modifier
            .background(CoreTheme.colors.primaryContainer),
        navController = navController,
        startDestination = HomeDestination::class
    ) {
        composable<HomeDestination> {
            HomeScreen(
                toTranspose = {
                    navController.navigate(TranspositionDestination)
                },
                toChordProgression = {
                    navController.navigate(ChordProgressionDestination)
                }
            )
        }

        composable<TranspositionDestination> {
            TranspositionScreen(
                onBack = {
                    navController.popBackStack()
                }
            )
        }

        composable<ChordProgressionDestination> {
            ChordProgressionScreen(
                onBack = {
                    navController.popBackStack()
                }
            )
        }
    }
}