package com.mmfsin.copixuelascompose.presentation.coin.coin

import androidx.lifecycle.SavedStateHandle
import androidx.lifecycle.viewModelScope
import com.mmfsin.copixuelascompose.R
import com.mmfsin.copixuelascompose.domain.models.CoinResult
import com.mmfsin.copixuelascompose.domain.models.CoinResult.CARA
import com.mmfsin.copixuelascompose.domain.models.CoinResult.CRUZ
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
) : BaseViewModel<CoinStates>(CoinStates()) {

    private val question: Int? = savedStateHandle["question"]

    init {
        setQuestion(question)
    }

    private fun setQuestion(question: Int?) {
        question?.let {
            _uiState.update { it.copy(actualQuestion = question) }
        }
    }

    fun openInstructions(value: Boolean) = _uiState.update { it.copy(openInstructions = value) }
    fun showResultSheet(value: Boolean) = _uiState.update { it.copy(showResultSheet = value) }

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
                }

                CRUZ -> {
                    _uiState.update {
                        it.copy(
                            topText = R.string.coin_cross,
                            coinImage = R.drawable.ic_moneda_cruz
                        )
                    }
                }
            }

            delay(100.milliseconds)
            showResultSheet(true)
        }
    }

    fun flipCoin() {
        val states = uiState.value
        _uiState.update {
            it.copy(
                flipCoin = states.flipCoin.inc(),
                enableFlip = false
            )
        }
    }

    fun nextQuestion(){

    }
}