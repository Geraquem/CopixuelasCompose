package com.mmfsin.copixuelascompose.presentation.bottle

import com.mmfsin.copixuelascompose.domain.usecases.GetCoinDataUseCase
import com.mmfsin.copixuelascompose.presentation.core.base.BaseViewModel
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.flow.update
import javax.inject.Inject

@HiltViewModel
class BottleViewModel @Inject constructor(
    private val getCoinDataUseCase: GetCoinDataUseCase,
) : BaseViewModel<BottleStates>(BottleStates()) {

    fun openInstructions(value: Boolean) = _uiState.update { it.copy(openInstructions = value) }

    fun spinBottle() {
        _uiState.update {
            it.copy(
                trigger = 1,
                buttonEnabled = false,
                buttonVisible = false
            )
        }
    }

    fun onEndSpin(spins: Float) {
        _uiState.update {
            it.copy(
                trigger = 0,
                lastRotation = spins,
                buttonEnabled = true,
                buttonVisible = true
            )
        }
    }
}