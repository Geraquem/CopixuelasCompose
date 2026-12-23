package com.mmfsin.copixuelascompose.presentation.coin

import com.mmfsin.copixuelascompose.R
import com.mmfsin.copixuelascompose.domain.models.CoinPhase
import com.mmfsin.copixuelascompose.domain.models.CoinPhase.QUESTION

data class CoinStates(
    val openInstructions: Boolean = false,

    val showResultSheet: Boolean = false,
    val buttonVisible: Boolean = false,

    val position: Int = -1,
    val questions: List<Int> = emptyList(),
    val actualQuestion: Int = R.string.empty,

    val phase: CoinPhase = QUESTION,

    val topText: Int = R.string.coin_spin,
    val coinImage: Int = R.drawable.ic_moneda,

    val flipCoin: Int = 0,
)