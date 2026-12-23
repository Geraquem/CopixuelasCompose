package com.mmfsin.copixuelascompose.presentation.coin.coin

import androidx.activity.compose.LocalActivity
import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.material3.Scaffold
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.drawBehind
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.hilt.lifecycle.viewmodel.compose.hiltViewModel
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import com.mmfsin.copixuelascompose.R
import com.mmfsin.copixuelascompose.domain.models.GameMode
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

@Preview
@Composable
fun CoinScreenPV() {
    CoinContent(
        uiStates = CoinStates(
            actualData = "Quién es más guarro",
        ),
        {}, {}, {}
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
        onCardClick = { viewModel.onCardClick() }
    )
}

@Composable
fun CoinContent(
    uiStates: CoinStates,
    goBack: () -> Unit,
    updateShowInstructions: (Boolean) -> Unit,
    onCardClick: () -> Unit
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
                text = R.string.coin_spin,
                color = White,
                fontSize = 30.sp,
                allCaps = true,
                fontFamily = moneda_font,
            )

            SpacerCustom(38.dp)

            Image(
                painter = painterResource(R.drawable.ic_moneda),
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

    if (uiStates.openInstructions) {
        InstructionsDialog(
            gameMode = GameMode.COIN,
            showButtons = false,
            dismiss = { updateShowInstructions(false) },
            play = {}
        )
    }
}