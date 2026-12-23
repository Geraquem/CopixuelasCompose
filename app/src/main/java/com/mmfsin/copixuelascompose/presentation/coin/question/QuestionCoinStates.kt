package com.mmfsin.copixuelascompose.presentation.coin.question

data class QuestionCoinStates(
    val openInstructions: Boolean = false,

    val position: Int = -1,
    val data: List<String> = emptyList(),
    val actualQuestion: String = "",
)