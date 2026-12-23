package com.mmfsin.copixuelascompose.presentation.coin

import androidx.lifecycle.viewModelScope
import com.mmfsin.copixuelascompose.R
import com.mmfsin.copixuelascompose.domain.models.CoinPhase
import com.mmfsin.copixuelascompose.domain.models.CoinPhase.QUESTION
import com.mmfsin.copixuelascompose.domain.models.CoinResult
import com.mmfsin.copixuelascompose.domain.models.CoinResult.CARA
import com.mmfsin.copixuelascompose.domain.models.CoinResult.CRUZ
import com.mmfsin.copixuelascompose.domain.usecases.GetCoinDataUseCase
import com.mmfsin.copixuelascompose.presentation.core.base.BaseViewModel
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.delay
import kotlinx.coroutines.flow.update
import kotlinx.coroutines.launch
import javax.inject.Inject
import kotlin.time.Duration.Companion.milliseconds

@HiltViewModel
class CoinViewModel @Inject constructor(
    private val getCoinDataUseCase: GetCoinDataUseCase,
) : BaseViewModel<CoinStates>(CoinStates()) {

    init {
        getCoinQuestions()
    }

    fun openInstructions(value: Boolean) = _uiState.update { it.copy(openInstructions = value) }
    fun changePhase(phase: CoinPhase) = _uiState.update { it.copy(phase = phase) }
    fun showResultSheet(value: Boolean) = _uiState.update { it.copy(showResultSheet = value) }

    fun getCoinQuestions() {
        executeUseCase(
            { getCoinDataUseCase() },
            { data ->
                _uiState.update { it.copy(questions = data) }
                setActualQuestion()
            },
            {},
        )
    }

    private fun setActualQuestion() {
        val states = uiState.value
        val newPos = states.position.inc()
        if (newPos >= states.questions.size) {
            _uiState.update {
                it.copy(
                    position = 0,
                    actualQuestion = states.questions[0]
                )
            }
        } else {
            _uiState.update {
                it.copy(
                    position = newPos,
                    actualQuestion = states.questions[newPos]
                )
            }
        }
    }

    fun flipCoin() {
        val states = uiState.value
        _uiState.update {
            it.copy(
                flipCoin = states.flipCoin.inc(),
                topText = R.string.empty
            )
        }
    }

    fun updateCoinResult(result: CoinResult) {
        viewModelScope.launch {
            when (result) {
                CARA -> {
                    _uiState.update {
                        it.copy(
                            topText = R.string.coin_face,
                            coinImage = R.drawable.ic_moneda_cara
                        )
                    }
                    delay(500.milliseconds)
                    _uiState.update { it.copy(buttonVisible = true) }
                }

                CRUZ -> {
                    _uiState.update {
                        it.copy(
                            topText = R.string.coin_cross,
                            coinImage = R.drawable.ic_moneda_cruz
                        )
                    }
                    delay(500.milliseconds)
                    showResultSheet(true)
                }
            }
        }
    }

    fun nextQuestion(){
        showResultSheet(false)
        viewModelScope.launch {
            setActualQuestion()
            changePhase(QUESTION)
            _uiState.update {
                it.copy(
                    flipCoin = 0,
                    topText = R.string.coin_spin,
                    coinImage = R.drawable.ic_moneda,
                    buttonVisible = false,
                )
            }
        }
    }
}