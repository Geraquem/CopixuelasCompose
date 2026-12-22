package com.mmfsin.copixuelascompose.presentation.core.navigation

import androidx.compose.animation.EnterTransition
import androidx.compose.animation.ExitTransition
import androidx.compose.runtime.Composable
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import com.mmfsin.copixuelascompose.presentation.avqp.AvqpScreen
import com.mmfsin.copixuelascompose.presentation.menu.MenuScreen

@Composable
fun NavigationMain() {
    val navController = rememberNavController()

    NavHost(
        navController = navController,
        startDestination = Menu,
        enterTransition = { EnterTransition.None },
        exitTransition = { ExitTransition.None },
        popEnterTransition = { EnterTransition.None },
        popExitTransition = { ExitTransition.None }
    ) {
        composable<Menu> {
            MenuScreen(
                navigateToAVQP = { navController.navigate(Avqp) }
            )
        }

        composable<Avqp> {
            AvqpScreen(
                goBack = { navController.popBackStack() }
            )
        }
    }
}