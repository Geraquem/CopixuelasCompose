package com.mmfsin.copixuelascompose.presentation.avqp

import androidx.lifecycle.viewModelScope
import com.mmfsin.copixuelascompose.domain.usecases.GetAvqpDataUseCase
import com.mmfsin.copixuelascompose.presentation.core.base.BaseViewModel
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.delay
import kotlinx.coroutines.flow.update
import kotlinx.coroutines.launch
import javax.inject.Inject
import kotlin.time.Duration.Companion.milliseconds

@HiltViewModel
class AvqpViewModel @Inject constructor(
    private val getAvqpDataUseCase: GetAvqpDataUseCase
) : BaseViewModel<AvqpStates>(AvqpStates()) {

    init {
        getAvqpData()
    }

    fun openInstructions(value: Boolean) = _uiState.update { it.copy(openInstructions = value) }

    private fun getAvqpData() {
        executeUseCase(
            { getAvqpDataUseCase() },
            { data -> _uiState.update { it.copy(data = data) } },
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
                    position = states.position.inc(),
                    positionCard = 500f
                )
            }
            delay(200.milliseconds)
            _uiState.update {
                it.copy(
                    actualData = states.data[newPos],
                    positionCard = 0f
                )
            }
            delay(500.milliseconds)
            _uiState.update { it.copy(enableClick = true) }
        }
    }
}