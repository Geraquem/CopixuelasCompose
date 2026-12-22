package com.mmfsin.copixuelascompose.domain.usecases

import com.mmfsin.copixuelascompose.R
import com.mmfsin.copixuelascompose.domain.models.GameMode.Companion.getGameModes
import com.mmfsin.copixuelascompose.domain.models.GameModeData
import javax.inject.Inject

class GetRandomQuoteUseCase @Inject constructor() {
    operator fun invoke(): Int {
        val randomQuotes = listOf(
            R.string.quote_1,
            R.string.quote_2,
            R.string.quote_3,
            R.string.quote_4,
            R.string.quote_5,
            R.string.quote_6,
            R.string.quote_7,
            R.string.quote_8,
        )

        return randomQuotes.random()
    }
}