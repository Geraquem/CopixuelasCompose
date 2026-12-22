package com.mmfsin.copixuelascompose.presentation.menu

import com.mmfsin.copixuelascompose.R
import com.mmfsin.copixuelascompose.domain.models.GameModeData

data class MenuStates(
    val isLoading: Boolean = false,

    val randomQuote: Int = R.string.quote_1,
    val gameModes: List<GameModeData> = emptyList()
)