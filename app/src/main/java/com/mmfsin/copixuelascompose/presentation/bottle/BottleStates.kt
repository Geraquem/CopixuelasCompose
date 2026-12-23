package com.mmfsin.copixuelascompose.presentation.bottle

data class BottleStates(
    val openInstructions: Boolean = false,

    val buttonVisible: Boolean = true,
    val buttonEnabled: Boolean = true,

    val trigger: Int = 0,

    val lastRotation: Float = 0f,
)