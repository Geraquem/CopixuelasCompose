package com.mmfsin.copixuelascompose.presentation.avqp

import androidx.activity.compose.LocalActivity
import androidx.compose.material3.Scaffold
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.ui.tooling.preview.Preview
import androidx.hilt.lifecycle.viewmodel.compose.hiltViewModel
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import com.mmfsin.copixuelascompose.domain.models.GameMode
import com.mmfsin.copixuelascompose.presentation.core.components.CustomToolbar

@Preview
@Composable
fun AvqpScreenPV() {
    AvqpContent(
        uiStates = AvqpStates(

        ),
        {}
    )
}

@Composable
fun AvqpScreen(viewModel: AvqpViewModel = hiltViewModel()) {
    val uiStates by viewModel.uiState.collectAsStateWithLifecycle()
    val activity = LocalActivity.current

    AvqpContent(
        uiStates = uiStates,
        goBack = { activity?.finish() }
    )
}

@Composable
fun AvqpContent(
    uiStates: AvqpStates,
    goBack: () -> Unit,
) {
    Scaffold(
        topBar = {
            CustomToolbar(
                gameMode = GameMode.AVQP,
                goBack = { goBack() },
                openInstructions = {}
            )
        }
    ) { innerPadding ->

    }
}