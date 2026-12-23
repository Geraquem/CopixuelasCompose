package com.mmfsin.copixuelascompose.presentation.core.navigation

import androidx.compose.animation.EnterTransition
import androidx.compose.animation.ExitTransition
import androidx.compose.runtime.Composable
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import com.mmfsin.copixuelascompose.presentation.pointing.PointingScreen

@Composable
fun NavigationPointing() {
    val navController = rememberNavController()

    NavHost(
        navController = navController,
        startDestination = Pointing,
        enterTransition = { EnterTransition.None },
        exitTransition = { ExitTransition.None },
        popEnterTransition = { EnterTransition.None },
        popExitTransition = { ExitTransition.None }
    ) {
        composable<Pointing> { PointingScreen() }
    }
}