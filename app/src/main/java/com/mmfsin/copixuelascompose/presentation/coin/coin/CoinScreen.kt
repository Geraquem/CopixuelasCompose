package com.mmfsin.copixuelascompose.presentation.coin.coin

import androidx.activity.compose.LocalActivity
import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.interaction.MutableInteractionSource
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.material3.Scaffold
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.remember
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.drawBehind
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.hilt.lifecycle.viewmodel.compose.hiltViewModel
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import com.mmfsin.copixuelascompose.domain.models.CoinResult
import com.mmfsin.copixuelascompose.domain.models.GameMode
import com.mmfsin.copixuelascompose.presentation.coin.coin.components.CoinResultSheet
import com.mmfsin.copixuelascompose.presentation.core.components.BigText
import com.mmfsin.copixuelascompose.presentation.core.components.CustomToolbar
import com.mmfsin.copixuelascompose.presentation.core.components.SpacerCustom
import com.mmfsin.copixuelascompose.presentation.core.components.SpacerLarge
import com.mmfsin.copixuelascompose.presentation.core.theme.Black
import com.mmfsin.copixuelascompose.presentation.core.theme.White
import com.mmfsin.copixuelascompose.presentation.core.theme.coinColor
import com.mmfsin.copixuelascompose.presentation.core.theme.coinColorDark
import com.mmfsin.copixuelascompose.presentation.core.theme.moneda_font
import com.mmfsin.copixuelascompose.presentation.menu.components.InstructionsDialog
import com.mmfsin.copixuelascompose.utils.FlipCoin

@Preview
@Composable
fun CoinScreenPV() {
    CoinContent(
        uiStates = CoinStates(
        ),
        {}, {}, {}, {},
        {}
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
        flipCoin = { viewModel.flipCoin() },
        updateCoinResult = { viewModel.updateCoinResult(it) },
        showResultSheet = { viewModel.showResultSheet(it) },
    )
}

@Composable
fun CoinContent(
    uiStates: CoinStates,
    goBack: () -> Unit,
    updateShowInstructions: (Boolean) -> Unit,
    flipCoin: () -> Unit,
    updateCoinResult: (CoinResult) -> Unit,
    showResultSheet: (Boolean) -> Unit,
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

        Column(
            modifier = Modifier.fillMaxSize().background(coinColor)
                .padding(innerPadding)
                .padding(horizontal = 16.dp)
                .padding(bottom = 24.dp),
            verticalArrangement = Arrangement.Center,
            horizontalAlignment = Alignment.CenterHorizontally
        ) {

            BigText(
                text = uiStates.topText,
                color = White,
                fontSize = 30.sp,
                allCaps = true,
                fontFamily = moneda_font,
            )

            SpacerCustom(38.dp)

            FlipCoin(
                trigger = uiStates.flipCoin > 0,
                action = { result -> updateCoinResult(result) }
            ) {
                Column(
                    modifier = Modifier.clickable(
                        interactionSource = remember { MutableInteractionSource() },
                        indication = null,
                        onClick = { if (uiStates.enableFlip) flipCoin() }),
                    horizontalAlignment = Alignment.CenterHorizontally
                ) {
                    Image(
                        painter = painterResource(uiStates.coinImage),
                        null,
                        modifier = Modifier.size(220.dp)
                    )

                    SpacerLarge()

                    Box(
                        modifier = Modifier
                            .size(width = 120.dp, height = 10.dp)
                            .drawBehind { drawOval(color = Black.copy(alpha = 0.3f)) }
                    )
                }
            }
        }

        if (uiStates.showResultSheet) {
            CoinResultSheet(
                question = uiStates.actualQuestion,
                nextQuestion = {}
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
}