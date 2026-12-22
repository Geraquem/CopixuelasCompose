package com.mmfsin.copixuelascompose.domain.models

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontFamily
import com.mmfsin.copixuelascompose.R
import com.mmfsin.copixuelascompose.presentation.core.theme.avqpColor
import com.mmfsin.copixuelascompose.presentation.core.theme.avqpColorDark
import com.mmfsin.copixuelascompose.presentation.core.theme.avqp_font
import com.mmfsin.copixuelascompose.presentation.core.theme.bottleColor
import com.mmfsin.copixuelascompose.presentation.core.theme.bottleColorDark
import com.mmfsin.copixuelascompose.presentation.core.theme.coinColor
import com.mmfsin.copixuelascompose.presentation.core.theme.coinColorDark
import com.mmfsin.copixuelascompose.presentation.core.theme.maletin_font
import com.mmfsin.copixuelascompose.presentation.core.theme.mimicColor
import com.mmfsin.copixuelascompose.presentation.core.theme.mimicColorDark
import com.mmfsin.copixuelascompose.presentation.core.theme.moneda_font
import com.mmfsin.copixuelascompose.presentation.core.theme.pixel_font
import com.mmfsin.copixuelascompose.presentation.core.theme.pointingColor
import com.mmfsin.copixuelascompose.presentation.core.theme.pointingColorDark
import com.mmfsin.copixuelascompose.presentation.core.theme.qprefieres_font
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
    val font: FontFamily,
) {
    AVQP(
        id = 0,
        image = R.drawable.iv_mode_avqp,
        title = R.string.mode_avqp,
        color = avqpColor,
        colorDark = avqpColorDark,
        font = avqp_font
    ),
    COIN(
        id = 1,
        image = R.drawable.iv_mode_moneda,
        title = R.string.mode_moneda,
        color = coinColor,
        colorDark = coinColorDark,
        font = moneda_font
    ),
    POINTING(
        id = 2,
        image = R.drawable.iv_mode_pointing,
        title = R.string.mode_pointing,
        color = pointingColor,
        colorDark = pointingColorDark,
        font = FontFamily.SansSerif
    ),
    RATHER(
        id = 3,
        image = R.drawable.iv_mode_qprefieres,
        title = R.string.mode_qprefieres,
        color = ratherColor,
        colorDark = ratherColorDark,
        font = qprefieres_font
    ),
    BOTTLE(
        id = 4,
        image = R.drawable.iv_mode_botella,
        title = R.string.mode_botella,
        color = bottleColor,
        colorDark = bottleColorDark,
        font = avqp_font
    ),
    MIMIC(
        id = 5,
        image = R.drawable.iv_mode_mimic,
        title = R.string.mode_mimica,
        color = mimicColor,
        colorDark = mimicColorDark,
        font = avqp_font
    ),
    SUITCASE(
        id = 6,
        image = R.drawable.iv_mode_maletin,
        title = R.string.mode_maletin,
        color = suitcaseColor,
        colorDark = suitcaseColorDark,
        font = maletin_font
    );

    companion object {
        fun getGameModes(): List<GameMode> = entries
        fun getModeById(id: Int): GameMode? = entries.find { it.id == id }
    }
}