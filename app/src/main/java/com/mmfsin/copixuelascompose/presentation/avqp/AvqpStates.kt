package com.mmfsin.copixuelascompose.presentation.avqp

data class AvqpStates(
    val openInstructions: Boolean = false,
    val data: List<String> = emptyList(),

    val enableClick: Boolean = true,
    val positionCard: Float = 0f,
)