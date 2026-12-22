package com.mmfsin.copixuelascompose.domain.models

import androidx.compose.ui.graphics.Color
import com.mmfsin.copixuelascompose.R
import com.mmfsin.copixuelascompose.presentation.core.theme.avqpColor
import com.mmfsin.copixuelascompose.presentation.core.theme.avqpColorDark
import com.mmfsin.copixuelascompose.presentation.core.theme.bottleColor
import com.mmfsin.copixuelascompose.presentation.core.theme.bottleColorDark
import com.mmfsin.copixuelascompose.presentation.core.theme.coinColor
import com.mmfsin.copixuelascompose.presentation.core.theme.coinColorDark
import com.mmfsin.copixuelascompose.presentation.core.theme.mimicColor
import com.mmfsin.copixuelascompose.presentation.core.theme.mimicColorDark
import com.mmfsin.copixuelascompose.presentation.core.theme.pointingColor
import com.mmfsin.copixuelascompose.presentation.core.theme.pointingColorDark
import com.mmfsin.copixuelascompose.presentation.core.theme.ratherColor
import com.mmfsin.copixuelascompose.presentation.core.theme.ratherColorDark
import com.mmfsin.copixuelascompose.presentation.core.theme.suitcaseColor
import com.mmfsin.copixuelascompose.presentation.core.theme.suitcaseColorDark

enum class GameMode(
    val id: Int,
    val image: Int,
    val title: Int,
    val color: Color,
    val colorDark: Color,
) {
    AVQP(
        id = 0,
        image = R.drawable.iv_mode_avqp,
        title = R.string.mode_avqp,
        color = avqpColor,
        colorDark = avqpColorDark
    ),
    COIN(
        id = 1,
        image = R.drawable.iv_mode_moneda,
        title = R.string.mode_moneda,
        color = coinColor,
        colorDark = coinColorDark
    ),
    POINTING(
        id = 2,
        image = R.drawable.iv_mode_pointing,
        title = R.string.mode_pointing,
        color = pointingColor,
        colorDark = pointingColorDark
    ),
    RATHER(
        id = 3,
        image = R.drawable.iv_mode_qprefieres,
        title = R.string.mode_qprefieres,
        color = ratherColor,
        colorDark = ratherColorDark
    ),
    BOTTLE(
        id = 4,
        image = R.drawable.iv_mode_botella,
        title = R.string.mode_botella,
        color = bottleColor,
        colorDark = bottleColorDark
    ),
    MIMIC(
        id = 5,
        image = R.drawable.iv_mode_mimic,
        title = R.string.mode_mimica,
        color = mimicColor,
        colorDark = mimicColorDark
    ),
    SUITCASE(
        id = 6,
        image = R.drawable.iv_mode_maletin,
        title = R.string.mode_maletin,
        color = suitcaseColor,
        colorDark = suitcaseColorDark
    );

    companion object {
        fun getGameModes(): List<GameMode> = entries
        fun getModeById(id: Int): GameMode? = entries.find { it.id == id }
    }
}