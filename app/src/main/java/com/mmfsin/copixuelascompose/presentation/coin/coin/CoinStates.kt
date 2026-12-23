package com.mmfsin.copixuelascompose.presentation.coin.coin

import com.mmfsin.copixuelascompose.R

data class CoinStates(
    val openInstructions: Boolean = false,
    val showResultSheet: Boolean = false,

    val topText: Int = R.string.coin_spin,
    val coinImage: Int = R.drawable.ic_moneda,
    val actualQuestion: Int = R.string.empty,

    val flipCoin: Int = 0,
    val enableFlip: Boolean = true,
)