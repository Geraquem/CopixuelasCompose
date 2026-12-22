package com.mmfsin.copixuelascompose.presentation.avqp

import androidx.lifecycle.viewModelScope
import com.mmfsin.copixuelascompose.presentation.core.base.BaseViewModel
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.delay
import kotlinx.coroutines.flow.update
import kotlinx.coroutines.launch
import javax.inject.Inject
import kotlin.time.Duration.Companion.milliseconds

@HiltViewModel
class AvqpViewModel @Inject constructor(

) : BaseViewModel<AvqpStates>(AvqpStates()) {

    init {

    }

    fun openInstructions(value: Boolean) = _uiState.update { it.copy(openInstructions = value) }

    fun onCardClick() {
        viewModelScope.launch {
            _uiState.update {
                it.copy(
                    enableClick = false,
                    positionCard = 500f
                )
            }
            delay(200.milliseconds)
            _uiState.update { it.copy(positionCard = 0f) }
            delay(500.milliseconds)
            _uiState.update { it.copy(enableClick = true) }
        }
    }
}