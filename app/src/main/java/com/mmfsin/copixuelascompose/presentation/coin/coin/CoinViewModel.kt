package com.mmfsin.copixuelascompose.presentation.coin.coin

import androidx.lifecycle.SavedStateHandle
import androidx.lifecycle.viewModelScope
import com.mmfsin.copixuelascompose.domain.usecases.GetAvqpDataUseCase
import com.mmfsin.copixuelascompose.presentation.coin.question.QuestionCoinStates
import com.mmfsin.copixuelascompose.presentation.core.base.BaseViewModel
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.delay
import kotlinx.coroutines.flow.update
import kotlinx.coroutines.launch
import javax.inject.Inject
import kotlin.time.Duration.Companion.milliseconds

@HiltViewModel
class CoinViewModel @Inject constructor(
    savedStateHandle: SavedStateHandle,
    private val getAvqpDataUseCase: GetAvqpDataUseCase
) : BaseViewModel<CoinStates>(CoinStates()) {

    private val question: String? = savedStateHandle["question"]

    init {
        println("---------------------------------question: $question")
        getAvqpData()
    }

    fun openInstructions(value: Boolean) = _uiState.update { it.copy(openInstructions = value) }

    private fun getAvqpData() {
        executeUseCase(
            { getAvqpDataUseCase() },
            { data ->
                _uiState.update {
                    it.copy(
//                        data = data,
                        enableClick = true
                    )
                }
            },
            {},
        )
    }

    fun onCardClick() {
    }
}