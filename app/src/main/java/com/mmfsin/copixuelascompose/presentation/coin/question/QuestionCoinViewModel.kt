package com.mmfsin.copixuelascompose.presentation.coin.question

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
class QuestionCoinViewModel @Inject constructor(
    private val getAvqpDataUseCase: GetAvqpDataUseCase
) : BaseViewModel<QuestionCoinStates>(QuestionCoinStates()) {

    init {
    }

    fun openInstructions(value: Boolean) = _uiState.update { it.copy(openInstructions = value) }

    fun onCardClick() {
    }
}