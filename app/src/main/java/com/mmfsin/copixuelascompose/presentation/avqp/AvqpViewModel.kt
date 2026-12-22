package com.mmfsin.copixuelascompose.presentation.avqp

import com.mmfsin.copixuelascompose.presentation.core.base.BaseViewModel
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.flow.update
import javax.inject.Inject

@HiltViewModel
class AvqpViewModel @Inject constructor(

) : BaseViewModel<AvqpStates>(AvqpStates()) {

    init {

    }

    fun openInstructions(value: Boolean) = _uiState.update { it.copy(openInstructions = value) }
}