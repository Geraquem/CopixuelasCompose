package com.mmfsin.copixuelascompose.presentation.core.navigation

import androidx.compose.animation.EnterTransition
import androidx.compose.animation.ExitTransition
import androidx.compose.runtime.Composable
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import com.mmfsin.copixuelascompose.presentation.avqp.AvqpScreen
import com.mmfsin.copixuelascompose.presentation.mimic.MimicScreen

@Composable
fun NavigationMimic() {
    val navController = rememberNavController()

    NavHost(
        navController = navController,
        startDestination = Mimic,
        enterTransition = { EnterTransition.None },
        exitTransition = { ExitTransition.None },
        popEnterTransition = { EnterTransition.None },
        popExitTransition = { ExitTransition.None }
    ) {
        composable<Mimic> { MimicScreen() }
    }
}