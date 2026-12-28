package com.mmfsin.copixuelascompose.presentation.rather

import com.mmfsin.copixuelascompose.domain.models.RatherData

data class RatherStates(
    val openInstructions: Boolean = false,

    val position: Int = -1,
    val data: List<RatherData> = emptyList(),
    val actualData: RatherData? = null,
)