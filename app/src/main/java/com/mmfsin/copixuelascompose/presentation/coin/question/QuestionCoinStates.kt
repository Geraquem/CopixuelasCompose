package com.mmfsin.copixuelascompose.presentation.coin.question

import com.mmfsin.copixuelascompose.R

data class QuestionCoinStates(
    val openInstructions: Boolean = false,

    val position: Int = -1,
    val questions: List<Int> = emptyList(),
    val actualQuestion: Int = R.string.empty,
)