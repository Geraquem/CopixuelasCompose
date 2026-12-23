package com.mmfsin.copixuelascompose.presentation.coin.question

import androidx.activity.compose.LocalActivity
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.clickable
import androidx.compose.foundation.interaction.MutableInteractionSource
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.remember
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.shadow
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.text.AnnotatedString
import androidx.compose.ui.text.font.FontFamily
import androidx.compose.ui.text.fromHtml
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.hilt.lifecycle.viewmodel.compose.hiltViewModel
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import com.mmfsin.copixuelascompose.R
import com.mmfsin.copixuelascompose.domain.models.GameMode
import com.mmfsin.copixuelascompose.presentation.core.components.BigText
import com.mmfsin.copixuelascompose.presentation.core.components.ButtonCustom
import com.mmfsin.copixuelascompose.presentation.core.components.CustomToolbar
import com.mmfsin.copixuelascompose.presentation.core.components.MediumText
import com.mmfsin.copixuelascompose.presentation.core.components.SpacerCustom
import com.mmfsin.copixuelascompose.presentation.core.components.SpacerSmall
import com.mmfsin.copixuelascompose.presentation.core.theme.White
import com.mmfsin.copixuelascompose.presentation.core.theme.avqp_font
import com.mmfsin.copixuelascompose.presentation.core.theme.coinColor
import com.mmfsin.copixuelascompose.presentation.core.theme.coinColorDark
import com.mmfsin.copixuelascompose.presentation.core.theme.moneda_font
import com.mmfsin.copixuelascompose.presentation.menu.components.InstructionsDialog

@Preview
@Composable
fun QuestionQuestionCoinScreenPV() {
    QuestionCoinContent(
        uiStates = QuestionCoinStates(
            actualQuestion = "Quién es más guarro",
        ),
        {}, {}, {},{}
    )
}

@Composable
fun QuestionCoinScreen(
    viewModel: QuestionCoinViewModel = hiltViewModel(),
    navigateToCoin: (String) -> Unit
) {
    val uiStates by viewModel.uiState.collectAsStateWithLifecycle()
    val activity = LocalActivity.current

    QuestionCoinContent(
        uiStates = uiStates,
        goBack = { activity?.finish() },
        updateShowInstructions = { viewModel.openInstructions(it) },
        onCardClick = { viewModel.onCardClick() },
        navigateToCoin = { navigateToCoin(it) }
    )
}

@Composable
fun QuestionCoinContent(
    uiStates: QuestionCoinStates,
    goBack: () -> Unit,
    updateShowInstructions: (Boolean) -> Unit,
    onCardClick: () -> Unit,
    navigateToCoin: (String) -> Unit
) {
    Scaffold(
        topBar = {
            CustomToolbar(
                gameMode = GameMode.COIN,
                color = coinColorDark,
                goBack = { goBack() },
                openInstructions = { updateShowInstructions(true) }
            )
        }
    ) { innerPadding ->

        Column(
            modifier = Modifier.fillMaxSize().background(coinColor)
                .padding(innerPadding)
                .padding(horizontal = 16.dp)
                .padding(bottom = 24.dp),
            verticalArrangement = Arrangement.Center
        ) {

            BigText(
                text = R.string.coin_question_is,
                color = White,
                allCaps = true,
                fontFamily = moneda_font,
                modifier = Modifier.padding(horizontal = 4.dp)
            )

            SpacerSmall()

            Box(
                modifier = Modifier.fillMaxWidth().height(250.dp)
                    .clickable(
                        interactionSource = remember { MutableInteractionSource() },
                        indication = null,
                        onClick = { onCardClick() })
                    .shadow(
                        elevation = 6.dp,
                        shape = RoundedCornerShape(12.dp)
                    )
                    .border(1.dp, White, RoundedCornerShape(12.dp))
                    .background(coinColorDark, RoundedCornerShape(12.dp)),
                contentAlignment = Alignment.Center
            ) {
                BigText(
                    text = uiStates.actualQuestion,
                    color = White,
                    allCaps = true,
                    fontFamily = avqp_font,
                    modifier = Modifier.padding(horizontal = 4.dp)
                )
            }

            SpacerCustom(32.dp)

            Text(
                text = AnnotatedString.fromHtml(stringResource(R.string.coin_text_button_1).uppercase()),
                fontSize = 14.sp,
                fontFamily = FontFamily.SansSerif,
                color = White,
                modifier = Modifier.padding(horizontal = 4.dp)
            )

            MediumText(
                text = R.string.coin_text_button_2,
                fontSize = 14.sp,
                color = White,
                allCaps = true,
                fontFamily = FontFamily.SansSerif,
                modifier = Modifier.padding(horizontal = 4.dp)
            )

            SpacerSmall()

            ButtonCustom(
                onClick = { navigateToCoin("hooooliiiitaaaaaaaaaaaa") },
                text = R.string.coin_button_text,
                modifier = Modifier.fillMaxWidth(),
                color = coinColorDark,
                textColor = White,
            )
        }
    }

    if (uiStates.openInstructions) {
        InstructionsDialog(
            gameMode = GameMode.COIN,
            showButtons = false,
            dismiss = { updateShowInstructions(false) },
            play = {}
        )
    }
}