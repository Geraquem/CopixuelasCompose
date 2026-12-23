package com.mmfsin.copixuelascompose.presentation.coin

import androidx.activity.compose.LocalActivity
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Scaffold
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.tooling.preview.Preview
import androidx.hilt.lifecycle.viewmodel.compose.hiltViewModel
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import com.mmfsin.copixuelascompose.R
import com.mmfsin.copixuelascompose.domain.models.CoinPhase
import com.mmfsin.copixuelascompose.domain.models.CoinPhase.COIN
import com.mmfsin.copixuelascompose.domain.models.CoinPhase.QUESTION
import com.mmfsin.copixuelascompose.domain.models.CoinResult
import com.mmfsin.copixuelascompose.domain.models.GameMode
import com.mmfsin.copixuelascompose.presentation.coin.components.CoinPhase
import com.mmfsin.copixuelascompose.presentation.coin.components.CoinResultSheet
import com.mmfsin.copixuelascompose.presentation.coin.components.QuestionPhase
import com.mmfsin.copixuelascompose.presentation.core.components.CustomToolbar
import com.mmfsin.copixuelascompose.presentation.core.theme.coinColor
import com.mmfsin.copixuelascompose.presentation.core.theme.coinColorDark
import com.mmfsin.copixuelascompose.presentation.menu.components.InstructionsDialog

@Preview
@Composable
fun CoinScreenPV() {
    CoinContent(
        uiStates = CoinStates(
            actualQuestion = R.string.coin_question_4,
            phase = COIN
        ),
        {}, {}, {}, {},
        {}, {}
    )
}

@Composable
fun CoinScreen(viewModel: CoinViewModel = hiltViewModel()) {
    val uiStates by viewModel.uiState.collectAsStateWithLifecycle()
    val activity = LocalActivity.current

    CoinContent(
        uiStates = uiStates,
        goBack = { activity?.finish() },
        updateShowInstructions = { viewModel.openInstructions(it) },
        changePhase = { viewModel.changePhase(it) },
        flipCoin = { viewModel.flipCoin() },
        updateCoinResult = { viewModel.updateCoinResult(it) },
        nextQuestion = { viewModel.nextQuestion() },
    )
}

@Composable
fun CoinContent(
    uiStates: CoinStates,
    goBack: () -> Unit,
    updateShowInstructions: (Boolean) -> Unit,
    changePhase: (CoinPhase) -> Unit,
    flipCoin: () -> Unit,
    updateCoinResult: (CoinResult) -> Unit,
    nextQuestion: () -> Unit,
) {
    Scaffold(
        topBar = {
            CustomToolbar(
                gameMode = GameMode.COIN,
                color = coinColorDark,
                goBack = { goBack() },
                openInstructions = { updateShowInstructions(true) }
            )
        }
    ) { innerPadding ->
        Box(
            modifier = Modifier.fillMaxSize()
                .background(coinColor)
                .padding(innerPadding)
        ) {
            when (uiStates.phase) {
                QUESTION -> QuestionPhase(
                    actualQuestion = uiStates.actualQuestion,
                    navigateToCoin = { changePhase(COIN) }
                )

                COIN -> CoinPhase(
                    topText = uiStates.topText,
                    flipCoinValue = uiStates.flipCoin,
                    coinImage = uiStates.coinImage,
                    buttonVisible = uiStates.buttonVisible,
                    flipCoin = { flipCoin() },
                    updateCoinResult = { result -> updateCoinResult(result) },
                    nextQuestion = { nextQuestion() }
                )
            }
        }
    }

    if (uiStates.showResultSheet) {
        CoinResultSheet(
            question = uiStates.actualQuestion,
            nextQuestion = { nextQuestion() }
        )
    }

    if (uiStates.openInstructions) {
        InstructionsDialog(
            gameMode = GameMode.COIN,
            showButtons = false,
            dismiss = { updateShowInstructions(false) },
            play = {}
        )
    }
}