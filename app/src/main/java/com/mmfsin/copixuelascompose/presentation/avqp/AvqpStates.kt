package com.mmfsin.copixuelascompose.presentation.avqp

import com.mmfsin.copixuelascompose.domain.models.AvqpData

data class AvqpStates(
    val openInstructions: Boolean = false,

    val position: Int = -1,
    val data: List<AvqpData> = emptyList(),
    val actualData: AvqpData? = null,

    val enableClick: Boolean = false,
    val positionCard: Float = 0f,
)