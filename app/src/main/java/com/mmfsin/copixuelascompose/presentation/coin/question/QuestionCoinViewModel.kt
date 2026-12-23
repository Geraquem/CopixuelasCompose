package com.mmfsin.copixuelascompose.presentation.coin.question

import com.mmfsin.copixuelascompose.domain.usecases.GetCoinDataUseCase
import com.mmfsin.copixuelascompose.presentation.core.base.BaseViewModel
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.flow.update
import javax.inject.Inject

@HiltViewModel
class QuestionCoinViewModel @Inject constructor(
    private val getCoinDataUseCase: GetCoinDataUseCase,
) : BaseViewModel<QuestionCoinStates>(QuestionCoinStates()) {

    init {
        getCoinQuestions()
    }

    fun openInstructions(value: Boolean) = _uiState.update { it.copy(openInstructions = value) }

    fun getCoinQuestions() {
        executeUseCase(
            { getCoinDataUseCase() },
            { data ->
                _uiState.update {
                    it.copy(
                        questions = data,
                        actualQuestion = data[(1..100).random()]
                    )
                }
            },
            {},
        )
    }
}