package com.mmfsin.copixuelascompose.presentation.rather

import com.mmfsin.copixuelascompose.domain.usecases.GetRatherDataUseCase
import com.mmfsin.copixuelascompose.presentation.core.base.BaseViewModel
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.flow.update
import javax.inject.Inject

@HiltViewModel
class RatherViewModel @Inject constructor(
    private val getRatherDataUseCase: GetRatherDataUseCase
) : BaseViewModel<RatherStates>(RatherStates()) {

    init {
        getRatherData()
    }

    fun openInstructions(value: Boolean) = _uiState.update { it.copy(openInstructions = value) }

    private fun getRatherData() {
        executeUseCase(
            { getRatherDataUseCase() },
            { data ->
                _uiState.update { it.copy(data = data) }
                nextData()
            },
            {},
        )
    }

    fun prevData() {
        val states = uiState.value
        val prevPos = states.position.dec()
        if (prevPos < 0) {
            _uiState.update {
                it.copy(
                    position = 0,
                    actualData = states.data[0]
                )
            }
        } else {
            _uiState.update {
                it.copy(
                    position = prevPos,
                    actualData = states.data[prevPos]
                )
            }
        }
    }

    fun nextData() {
        val states = uiState.value
        val newPos = states.position.inc()
        if (newPos >= states.data.size) {
            _uiState.update {
                it.copy(
                    position = 0,
                    actualData = states.data[0]
                )
            }
        } else {
            _uiState.update {
                it.copy(
                    position = newPos,
                    actualData = states.data[newPos]
                )
            }
        }
    }
}