package com.mmfsin.copixuelascompose.presentation.core.navigation

import androidx.compose.animation.EnterTransition
import androidx.compose.animation.ExitTransition
import androidx.compose.runtime.Composable
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import com.mmfsin.copixuelascompose.presentation.coin.coin.CoinScreen
import com.mmfsin.copixuelascompose.presentation.coin.question.QuestionCoinScreen

@Composable
fun NavigationCoin() {
    val navController = rememberNavController()

    NavHost(
        navController = navController,
        startDestination = QuestionCoin,
        enterTransition = { EnterTransition.None },
        exitTransition = { ExitTransition.None },
        popEnterTransition = { EnterTransition.None },
        popExitTransition = { ExitTransition.None }
    ) {
        composable<QuestionCoin> {
            QuestionCoinScreen(
                navigateToCoin = { question ->
                    navController.navigate(Coin(question))
                }
            )
        }

        composable<Coin> {
            CoinScreen(goBack = { navController.popBackStack() })
        }
    }
}