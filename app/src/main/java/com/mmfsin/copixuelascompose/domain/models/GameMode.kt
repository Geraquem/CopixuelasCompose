package com.mmfsin.copixuelascompose.domain.models

import com.mmfsin.copixuelascompose.R

data class GameModeData(
    val image: Int,
    val title: Int
)

enum class GameMode(
    val id: Int,
    val image: Int,
    val title: Int
) {
    AVQP(
        id = 0,
        image = R.drawable.iv_mode_avqp,
        title = R.string.mode_avqp
    ),
    COIN(
        id = 1,
        image = R.drawable.iv_mode_moneda,
        title = R.string.mode_moneda
    ),
    POINTING(
        id = 2,
        image = R.drawable.iv_mode_pointing,
        title = R.string.mode_pointing
    ),
    RATHER(
        id = 3,
        image = R.drawable.iv_mode_qprefieres,
        title = R.string.mode_qprefieres
    ),
    BOTTLE(
        id = 4,
        image = R.drawable.iv_mode_botella,
        title = R.string.mode_botella
    ),
    MIMIC(
        id = 5,
        image = R.drawable.iv_mode_mimic,
        title = R.string.mode_mimica
    ),
    SUITCASE(
        id = 6,
        image = R.drawable.iv_mode_maletin,
        title = R.string.mode_maletin
    );

    companion object {
        fun getGameModes(): List<GameModeData> = entries.map {
            GameModeData(
                image = it.image,
                title = it.title
            )
        }

        fun getModeById(id: Int): GameMode? = entries.find { it.id == id }
    }
}