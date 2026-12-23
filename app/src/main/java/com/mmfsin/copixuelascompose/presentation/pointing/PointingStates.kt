package com.mmfsin.copixuelascompose.presentation.pointing

data class PointingStates(
    val openInstructions: Boolean = false,

    val position: Int = -1,
    val data: List<Int> = emptyList(),
    val actualData: Int? = null,

    val enableClick: Boolean = false,
    val positionCard: Float = 0f,
)