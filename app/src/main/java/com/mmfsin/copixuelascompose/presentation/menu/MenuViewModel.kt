package com.mmfsin.copixuelascompose.presentation.menu

import com.mmfsin.copixuelascompose.domain.models.GameMode
import com.mmfsin.copixuelascompose.domain.usecases.GetGameModesUseCase
import com.mmfsin.copixuelascompose.domain.usecases.GetRandomQuoteUseCase
import com.mmfsin.copixuelascompose.presentation.core.base.BaseViewModel
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.flow.update
import javax.inject.Inject

@HiltViewModel
class MenuViewModel @Inject constructor(
    private val getGameModesUseCase: GetGameModesUseCase,
    private val getRandomQuoteUseCase: GetRandomQuoteUseCase,
) : BaseViewModel<MenuStates>(MenuStates()) {

    init {
        getGameModes()
        getRandomQuote()
    }

    private fun getGameModes() {
        executeUseCase(
            { getGameModesUseCase() },
            { modes -> _uiState.update { it.copy(gameModes = modes) } },
            {},
        )
    }

    private fun getRandomQuote() {
        executeUseCase(
            { getRandomQuoteUseCase() },
            { quote -> _uiState.update { it.copy(randomQuote = quote) } },
            {},
        )
    }

    fun updateGameModeClicked(gameMode: GameMode?) = _uiState.update { it.copy(gameModeClicked = gameMode) }
}