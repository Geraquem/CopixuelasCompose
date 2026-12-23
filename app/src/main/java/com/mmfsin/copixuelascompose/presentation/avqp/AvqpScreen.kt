package com.mmfsin.copixuelascompose.presentation.avqp

import androidx.activity.compose.LocalActivity
import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.clickable
import androidx.compose.foundation.interaction.MutableInteractionSource
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Scaffold
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.remember
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.alpha
import androidx.compose.ui.draw.shadow
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.hilt.lifecycle.viewmodel.compose.hiltViewModel
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import com.mmfsin.copixuelascompose.R
import com.mmfsin.copixuelascompose.domain.models.GameMode
import com.mmfsin.copixuelascompose.presentation.core.components.BigText
import com.mmfsin.copixuelascompose.presentation.core.components.CustomToolbar
import com.mmfsin.copixuelascompose.presentation.core.components.MediumText
import com.mmfsin.copixuelascompose.presentation.core.components.SpacerCustom
import com.mmfsin.copixuelascompose.presentation.core.components.SpacerLarge
import com.mmfsin.copixuelascompose.presentation.core.components.SpacerMedium
import com.mmfsin.copixuelascompose.presentation.core.theme.White
import com.mmfsin.copixuelascompose.presentation.core.theme.avqpColor
import com.mmfsin.copixuelascompose.presentation.core.theme.avqpColorDark
import com.mmfsin.copixuelascompose.presentation.core.theme.avqp_font
import com.mmfsin.copixuelascompose.presentation.core.theme.maletin_font
import com.mmfsin.copixuelascompose.presentation.menu.components.InstructionsDialog
import com.mmfsin.copixuelascompose.utils.AnimateY

@Preview
@Composable
fun AvqpScreenPV() {
    AvqpContent(
        uiStates = AvqpStates(
            actualData = null,
            //            actualData = AvqpData(
            //            topText = R.string.avqp_text_37,
            //                mainText = R.string.avqp_text_38,
            //                bottomText = R.string.avqp_text_26,
            //                isRule = true
            //            )
        ),
        {}, {}, {}
    )
}

@Composable
fun AvqpScreen(viewModel: AvqpViewModel = hiltViewModel()) {
    val uiStates by viewModel.uiState.collectAsStateWithLifecycle()
    val activity = LocalActivity.current

    AvqpContent(
        uiStates = uiStates,
        goBack = { activity?.finish() },
        updateShowInstructions = { viewModel.openInstructions(it) },
        onCardClick = { viewModel.onCardClick() }
    )
}

@Composable
fun AvqpContent(
    uiStates: AvqpStates,
    goBack: () -> Unit,
    updateShowInstructions: (Boolean) -> Unit,
    onCardClick: () -> Unit
) {
    Scaffold(
        topBar = {
            CustomToolbar(
                gameMode = GameMode.AVQP,
                color = avqpColor,
                goBack = { goBack() },
                openInstructions = { updateShowInstructions(true) }
            )
        }
    ) { innerPadding ->

        Column(
            modifier = Modifier.fillMaxSize().background(avqpColorDark)
                .padding(innerPadding)
                .padding(horizontal = 12.dp)
                .padding(bottom = 24.dp),
            horizontalAlignment = Alignment.CenterHorizontally
        ) {
            Image(
                painter = painterResource(R.drawable.logo_avqp), null,
                modifier = Modifier.size(200.dp)
            )

            Box(
                modifier = Modifier.weight(1f),
            ) {
                Box(
                    modifier = Modifier.fillMaxSize()
                        .padding(horizontal = 44.dp)
                        .padding(top = 24.dp)
                        .border(2.dp, White, RoundedCornerShape(12.dp))
                        .background(avqpColor, RoundedCornerShape(12.dp)),
                    contentAlignment = Alignment.Center
                ) {
                    Image(
                        painter = painterResource(R.drawable.logo_avqp), null,
                        modifier = Modifier.size(150.dp).alpha(0.5f)
                    )
                }

                AnimateY(
                    targetY = uiStates.positionCard,
                    duration = 200
                ) {
                    Box(
                        modifier = Modifier.fillMaxSize()
                            .clickable(
                                interactionSource = remember { MutableInteractionSource() },
                                indication = null,
                                onClick = { if (uiStates.enableClick) onCardClick() })
                            .padding(horizontal = 18.dp)
                            .shadow(
                                elevation = 6.dp,
                                shape = RoundedCornerShape(12.dp)
                            )
                            .border(2.dp, White, RoundedCornerShape(12.dp))
                            .background(avqpColor, RoundedCornerShape(12.dp)),
                        contentAlignment = Alignment.Center
                    ) {
                        if (uiStates.actualData == null) {
                           InitialText()
                        } else {
                            Column(
                                modifier = Modifier.padding(horizontal = 24.dp),
                                horizontalAlignment = Alignment.CenterHorizontally
                            ) {
                                if (uiStates.actualData.isRule) {
                                    BigText(
                                        text = R.string.avqp_rule,
                                        fontFamily = maletin_font,
                                        fontSize = 40.sp,
                                        allCaps = true,
                                        gravity = TextAlign.Center,
                                        color = White
                                    )
                                    SpacerMedium()
                                }

                                uiStates.actualData.topText?.let {
                                    BigText(
                                        text = it,
                                        fontFamily = avqp_font,
                                        allCaps = true,
                                        fontSize = 30.sp,
                                        gravity = TextAlign.Center,
                                        color = White
                                    )
                                    SpacerMedium()
                                }

                                BigText(
                                    text = uiStates.actualData.mainText,
                                    gravity = TextAlign.Center,
                                    color = White
                                )

                                uiStates.actualData.bottomText?.let {
                                    SpacerCustom(32.dp)
                                    MediumText(
                                        text = it,
                                        gravity = TextAlign.Center,
                                        color = White,
                                        allCaps = true,
                                        fontSize = 18.sp  ,
                                        fontFamily = avqp_font,
                                        modifier = Modifier.alpha(0.5f)
                                    )
                                }
                            }
                        }
                    }
                }
            }
        }
    }

    if (uiStates.openInstructions) {
        InstructionsDialog(
            gameMode = GameMode.AVQP,
            showButtons = false,
            dismiss = { updateShowInstructions(false) },
            play = {}
        )
    }
}

@Composable
fun InitialText() {
    Column(
        modifier = Modifier.padding(horizontal = 20.dp),
        horizontalAlignment = Alignment.CenterHorizontally
    ) {
        MediumText(
            text = R.string.avqp_initial_1,
            fontFamily = avqp_font,
            allCaps = true,
            gravity = TextAlign.Center,
            color = White
        )

        SpacerLarge()

        BigText(
            text = R.string.avqp_initial_3,
            fontFamily = maletin_font,
            fontSize = 30.sp,
            allCaps = true,
            gravity = TextAlign.Center,
            color = White
        )

        SpacerLarge()

        MediumText(
            text = R.string.avqp_initial_2,
            fontFamily = avqp_font,
            allCaps = true,
            gravity = TextAlign.Center,
            color = White
        )
    }
}