package com.mmfsin.copixuelascompose.presentation.menu

import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.ui.tooling.preview.Preview
import androidx.hilt.lifecycle.viewmodel.compose.hiltViewModel
import androidx.lifecycle.compose.collectAsStateWithLifecycle

@Preview
@Composable
fun MenuScreenPV() {
    MenuContent(
        uiStates = MenuStates(),

        )
}

@Composable
fun MenuScreen(viewModel: MenuViewModel = hiltViewModel()) {
    val uiStates by viewModel.uiState.collectAsStateWithLifecycle()

    MenuContent(
        uiStates = uiStates
    )
}

@Composable
fun MenuContent(
    uiStates: MenuStates,

    ) {


}