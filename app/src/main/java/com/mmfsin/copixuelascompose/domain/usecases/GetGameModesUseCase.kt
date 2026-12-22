package com.mmfsin.copixuelascompose.domain.usecases

import com.mmfsin.copixuelascompose.domain.models.GameMode
import com.mmfsin.copixuelascompose.domain.models.GameMode.Companion.getGameModes
import javax.inject.Inject

class GetGameModesUseCase @Inject constructor() {
    operator fun invoke(): List<GameMode> = getGameModes()
}