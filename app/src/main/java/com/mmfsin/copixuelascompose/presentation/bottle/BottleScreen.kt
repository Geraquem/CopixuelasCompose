package com.mmfsin.copixuelascompose.presentation.bottle

import androidx.activity.compose.LocalActivity
import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.material3.Scaffold
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.hilt.lifecycle.viewmodel.compose.hiltViewModel
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import com.mmfsin.copixuelascompose.R
import com.mmfsin.copixuelascompose.domain.models.GameMode
import com.mmfsin.copixuelascompose.presentation.core.components.ButtonCustom
import com.mmfsin.copixuelascompose.presentation.core.components.CustomToolbar
import com.mmfsin.copixuelascompose.presentation.core.theme.White
import com.mmfsin.copixuelascompose.presentation.core.theme.bottleColor
import com.mmfsin.copixuelascompose.presentation.core.theme.bottleColorDark
import com.mmfsin.copixuelascompose.presentation.menu.components.InstructionsDialog
import com.mmfsin.copixuelascompose.utils.ShowAlpha
import com.mmfsin.copixuelascompose.utils.SpinTheBottle

@Preview
@Composable
fun BottleScreenPV() {
    BottleContent(
        uiStates = BottleStates(
            buttonVisible = true
        ),
        {}, {}, {}, {}
    )
}

@Composable
fun BottleScreen(viewModel: BottleViewModel = hiltViewModel()) {
    val uiStates by viewModel.uiState.collectAsStateWithLifecycle()
    val activity = LocalActivity.current

    BottleContent(
        uiStates = uiStates,
        goBack = { activity?.finish() },
        updateShowInstructions = { viewModel.openInstructions(it) },
        spinBottle = { viewModel.spinBottle() },
        onEndSpin = { viewModel.onEndSpin(it) },
    )
}

@Composable
fun BottleContent(
    uiStates: BottleStates,
    goBack: () -> Unit,
    updateShowInstructions: (Boolean) -> Unit,
    spinBottle: () -> Unit,
    onEndSpin: (Float) -> Unit,
) {
    Scaffold(
        topBar = {
            CustomToolbar(
                gameMode = GameMode.BOTTLE,
                color = bottleColorDark,
                goBack = { goBack() },
                openInstructions = { updateShowInstructions(true) }
            )
        }
    ) { innerPadding ->
        Box(
            modifier = Modifier.fillMaxSize()
                .background(bottleColor)
                .padding(innerPadding),
        ) {

            SpinTheBottle(
                trigger = uiStates.trigger,
                modifier = Modifier.align(Alignment.Center),
                spins = (2880..9000).random().toFloat(),
                duration = (2000..5000).random().toLong(),
                lastRotation = uiStates.lastRotation,
                onEnd = { spins-> onEndSpin(spins) }
            ) {
                Image(
                    painter = painterResource(R.drawable.ic_botella),
                    null,
                    modifier = Modifier.size(300.dp)
                )
            }

            ShowAlpha(
                visibleTrigger = uiStates.buttonVisible,
                duration = 250,
                modifier = Modifier.align(Alignment.BottomCenter)
            ) {
                ButtonCustom(
                    onClick = { if (uiStates.buttonEnabled) spinBottle() },
                    text = R.string.bottle_spin,
                    textColor = White,
                    color = bottleColorDark,
                    modifier = Modifier.fillMaxWidth()
                        .padding(horizontal = 24.dp)
                        .padding(bottom = 32.dp)
                )
            }
        }
    }

    if (uiStates.openInstructions) {
        InstructionsDialog(
            gameMode = GameMode.BOTTLE,
            showButtons = false,
            dismiss = { updateShowInstructions(false) },
            play = {}
        )
    }
}