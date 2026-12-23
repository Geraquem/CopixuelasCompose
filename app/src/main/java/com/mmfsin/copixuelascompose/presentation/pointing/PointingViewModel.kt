package com.mmfsin.copixuelascompose.presentation.pointing

import androidx.lifecycle.viewModelScope
import com.mmfsin.copixuelascompose.domain.usecases.GetPointingDataUseCase
import com.mmfsin.copixuelascompose.presentation.core.base.BaseViewModel
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.delay
import kotlinx.coroutines.flow.update
import kotlinx.coroutines.launch
import javax.inject.Inject
import kotlin.time.Duration.Companion.milliseconds

@HiltViewModel
class PointingViewModel @Inject constructor(
    private val getPointingDataUseCase: GetPointingDataUseCase
) : BaseViewModel<PointingStates>(PointingStates()) {

    init {
        getPointingData()
    }

    fun openInstructions(value: Boolean) = _uiState.update { it.copy(openInstructions = value) }

    private fun getPointingData() {
        executeUseCase(
            { getPointingDataUseCase() },
            { data ->
                _uiState.update {
                    it.copy(
                        data = data,
                        enableClick = true
                    )
                }
            },
            {},
        )
    }

    fun onCardClick() {
        val states = uiState.value
        val newPos = states.position.inc()
        viewModelScope.launch {
            _uiState.update {
                it.copy(
                    enableClick = false,
                    position = newPos,
                    positionCard = 500f
                )
            }
            delay(200.milliseconds)

            if (newPos >= states.data.size) {
                _uiState.update {
                    it.copy(
                        position = 0,
                        actualData = states.data[0]
                    )
                }
            } else {
                _uiState.update { it.copy(actualData = states.data[newPos]) }
            }

            _uiState.update { it.copy(positionCard = 0f) }
            delay(500.milliseconds)
            _uiState.update { it.copy(enableClick = true) }
        }
    }
}