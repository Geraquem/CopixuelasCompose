package com.mmfsin.copixuelascompose.presentation.mimic

data class MimicStates(
    val openInstructions: Boolean = false,

    val visibleBox: Boolean = true,
    val visibleCountdown: Boolean = false,

    val countdown: Int = 30,

    val position: Int = -1,
    val data: List<Int> = emptyList(),
    val actualData: Int? = null,
)