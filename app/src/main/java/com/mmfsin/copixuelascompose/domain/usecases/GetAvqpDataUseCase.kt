package com.mmfsin.copixuelascompose.domain.usecases

import com.mmfsin.copixuelascompose.domain.models.AvqpData
import com.mmfsin.copixuelascompose.domain.models.getAVQPData
import javax.inject.Inject

class GetAvqpDataUseCase @Inject constructor() {
    operator fun invoke(): List<AvqpData> = getAVQPData().shuffled()
}