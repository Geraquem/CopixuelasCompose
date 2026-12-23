package com.mmfsin.copixuelascompose.presentation.coin.components

import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.interaction.MutableInteractionSource
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.runtime.Composable
import androidx.compose.runtime.remember
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.drawBehind
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.mmfsin.copixuelascompose.R
import com.mmfsin.copixuelascompose.domain.models.CoinResult
import com.mmfsin.copixuelascompose.presentation.core.components.BigText
import com.mmfsin.copixuelascompose.presentation.core.components.ButtonCustom
import com.mmfsin.copixuelascompose.presentation.core.components.SpacerCustom
import com.mmfsin.copixuelascompose.presentation.core.components.SpacerLarge
import com.mmfsin.copixuelascompose.presentation.core.theme.Black
import com.mmfsin.copixuelascompose.presentation.core.theme.White
import com.mmfsin.copixuelascompose.presentation.core.theme.coinColor
import com.mmfsin.copixuelascompose.presentation.core.theme.coinColorDark
import com.mmfsin.copixuelascompose.presentation.core.theme.moneda_font
import com.mmfsin.copixuelascompose.utils.FlipCoin
import com.mmfsin.copixuelascompose.utils.ShowAlpha

@Preview
@Composable
fun CoinPhasePV() {
    CoinPhase(
        topText = R.string.coin_cross,
        flipCoinValue = 0,
        coinImage = R.drawable.ic_moneda_cara,
        buttonVisible = true,
        {}, {}, {}
    )
}

@Composable
fun CoinPhase(
    topText: Int,
    flipCoinValue: Int,
    coinImage: Int,
    buttonVisible: Boolean,
    flipCoin: () -> Unit,
    updateCoinResult: (CoinResult) -> Unit,
    nextQuestion: () -> Unit,
) {
    Box(modifier = Modifier.fillMaxSize().background(coinColor)) {
        Column(
            modifier = Modifier.fillMaxSize()
                .padding(horizontal = 16.dp)
                .padding(bottom = 24.dp),
            verticalArrangement = Arrangement.Center,
            horizontalAlignment = Alignment.CenterHorizontally
        ) {
            BigText(
                text = topText,
                color = White,
                fontSize = 30.sp,
                allCaps = true,
                fontFamily = moneda_font,
            )

            SpacerCustom(38.dp)

            FlipCoin(
                trigger = flipCoinValue > 0,
                action = { result -> updateCoinResult(result) }
            ) {
                Column(
                    modifier = Modifier.clickable(
                        interactionSource = remember { MutableInteractionSource() },
                        indication = null,
                        onClick = { flipCoin() }),
                    horizontalAlignment = Alignment.CenterHorizontally
                ) {
                    Image(
                        painter = painterResource(coinImage),
                        null,
                        modifier = Modifier.size(220.dp)
                    )

                    SpacerLarge()

                    Box(
                        modifier = Modifier
                            .size(width = 120.dp, height = 10.dp)
                            .drawBehind { drawOval(color = Black.copy(alpha = 0.3f)) }
                    )
                }
            }
        }

        ShowAlpha(
            visibleTrigger = buttonVisible,
            modifier = Modifier.align(Alignment.BottomCenter)
        ) {
            ButtonCustom(
                onClick = { nextQuestion() },
                text = R.string.coin_result_another,
                color = coinColorDark,
                textColor = White,
                modifier = Modifier.fillMaxWidth()
                    .padding(horizontal = 24.dp)
                    .padding(bottom = 36.dp)
            )
        }
    }
}