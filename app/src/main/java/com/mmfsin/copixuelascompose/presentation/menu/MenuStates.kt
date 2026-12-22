package com.mmfsin.copixuelascompose.presentation.menu

import com.mmfsin.copixuelascompose.R
import com.mmfsin.copixuelascompose.domain.models.GameMode

data class MenuStates(
    val isLoading: Boolean = false,

    val gameModeClicked: GameMode? = null,

    val randomQuote: Int = R.string.quote_1,
    val gameModes: List<GameMode> = emptyList()
)