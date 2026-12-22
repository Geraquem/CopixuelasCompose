package com.mmfsin.copixuelascompose.presentation.coin

import com.mmfsin.copixuelascompose.domain.models.AvqpData

data class CoinStates(
    val openInstructions: Boolean = false,

    val position: Int = -1,
    val data: List<String> = emptyList(),
    val actualData: String? = null,

    val enableClick: Boolean = false,
    val positionCard: Float = 0f,
)