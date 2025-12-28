package br.com.furlaneto.murilo.jogoadvinhacao.navigation

import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.navigation.NavHostController
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import br.com.furlaneto.murilo.jogoadvinhacao.ui.view.pages.GamePage
import br.com.furlaneto.murilo.jogoadvinhacao.ui.view.pages.InitialPage
import br.com.furlaneto.murilo.jogoadvinhacao.ui.view.pages.ResultPage

object AppRoutes {
    const val INITIAL = "initial"
    const val GAME = "game"
    const val RESULT = "result"
}


@Composable
fun AppNavigation(navController: NavHostController, modifier: Modifier = Modifier) {
    NavHost(
        navController = navController,
        startDestination = AppRoutes.INITIAL,
        modifier = modifier
    ) {
        composable(route = AppRoutes.INITIAL) {
            InitialPage(
                onNavigateToGame = {
                    navController.navigate(AppRoutes.GAME)
                }
            )
        }

        composable(route = AppRoutes.GAME) {
            GamePage(
                onNavigateToResult = {
                    navController.navigate(AppRoutes.RESULT)
                }
            )
        }

        composable(route = AppRoutes.RESULT) {
            ResultPage(
                onNavigateToGame = {
                    navController.navigate(AppRoutes.INITIAL) {
                        popUpTo(AppRoutes.INITIAL) { inclusive = true }
                    }
                }
            )
        }
    }
}
