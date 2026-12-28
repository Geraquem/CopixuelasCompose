package com.mmfsin.copixuelascompose.domain.usecases

import com.mmfsin.copixuelascompose.domain.models.RatherData
import com.mmfsin.copixuelascompose.domain.models.getRatherData
import javax.inject.Inject

class GetRatherDataUseCase @Inject constructor() {
    operator fun invoke(): List<RatherData> = getRatherData()//.shuffled()
}