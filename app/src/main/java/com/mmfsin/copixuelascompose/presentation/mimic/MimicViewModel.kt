package com.mmfsin.copixuelascompose.presentation.mimic

import com.mmfsin.copixuelascompose.domain.usecases.GetMimicDataUseCase
import com.mmfsin.copixuelascompose.presentation.core.base.BaseViewModel
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.flow.update
import javax.inject.Inject

@HiltViewModel
class MimicViewModel @Inject constructor(
    private val getMimicDataUseCase: GetMimicDataUseCase,
) : BaseViewModel<MimicStates>(MimicStates()) {

    init {
        getMimicData()
    }

    fun openInstructions(value: Boolean) = _uiState.update { it.copy(openInstructions = value) }

    private fun getMimicData() {
        executeUseCase(
            { getMimicDataUseCase() },
            { data ->
                _uiState.update { it.copy(data = data) }
                setActualData()
            },
            {},
        )
    }

    private fun setActualData() {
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

    fun onCardClick(value: Boolean) {
        _uiState.update { it.copy(visibleBox = value) }
    }
}