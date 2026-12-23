package com.mmfsin.copixuelascompose.presentation.rather

import com.mmfsin.copixuelascompose.domain.models.AvqpData

data class RatherStates(
    val openInstructions: Boolean = false,

    val position: Int = -1,
    val data: List<AvqpData> = emptyList(),
    val actualData: AvqpData? = null,

    val enableClick: Boolean = false,
)