package com.mmfsin.copixuelascompose.presentation.mimic

import androidx.activity.compose.LocalActivity
import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.clickable
import androidx.compose.foundation.interaction.MutableInteractionSource
import androidx.compose.foundation.interaction.collectIsPressedAsState
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Scaffold
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.runtime.remember
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.hilt.lifecycle.viewmodel.compose.hiltViewModel
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import com.mmfsin.copixuelascompose.R
import com.mmfsin.copixuelascompose.domain.models.GameMode.MIMIC
import com.mmfsin.copixuelascompose.domain.models.GameMode.POINTING
import com.mmfsin.copixuelascompose.presentation.core.components.BigText
import com.mmfsin.copixuelascompose.presentation.core.components.ButtonCustom
import com.mmfsin.copixuelascompose.presentation.core.components.CustomToolbar
import com.mmfsin.copixuelascompose.presentation.core.components.MediumText
import com.mmfsin.copixuelascompose.presentation.core.components.SpacerMedium
import com.mmfsin.copixuelascompose.presentation.core.theme.White
import com.mmfsin.copixuelascompose.presentation.core.theme.avqp_font
import com.mmfsin.copixuelascompose.presentation.core.theme.mimicColor
import com.mmfsin.copixuelascompose.presentation.core.theme.mimicColorDark
import com.mmfsin.copixuelascompose.presentation.core.theme.qprefieres_font
import com.mmfsin.copixuelascompose.presentation.menu.components.InstructionsDialog
import com.mmfsin.copixuelascompose.utils.ShowAlpha

@Preview
@Composable
fun MimicScreenPV() {
    MimicContent(
        uiStates = MimicStates(

        ),
        {}, {}, {}
    )
}

@Composable
fun MimicScreen(viewModel: MimicViewModel = hiltViewModel()) {
    val uiStates by viewModel.uiState.collectAsStateWithLifecycle()
    val activity = LocalActivity.current

    MimicContent(
        uiStates = uiStates,
        goBack = { activity?.finish() },
        updateShowInstructions = { viewModel.openInstructions(it) },
        onCardClick = { viewModel.onCardClick(it) },
    )
}

@Composable
fun MimicContent(
    uiStates: MimicStates,
    goBack: () -> Unit,
    updateShowInstructions: (Boolean) -> Unit,
    onCardClick: (Boolean) -> Unit,
) {
    val interactionSource = remember { MutableInteractionSource() }
    val isPressed by interactionSource.collectIsPressedAsState()

    LaunchedEffect(isPressed) { onCardClick(!isPressed) }

    Scaffold(
        topBar = {
            CustomToolbar(
                gameMode = MIMIC,
                color = mimicColorDark,
                goBack = { goBack() },
                openInstructions = { updateShowInstructions(true) }
            )
        }
    ) { innerPadding ->
        Column(
            modifier = Modifier.fillMaxSize().background(mimicColor)
                .padding(innerPadding)
                .padding(horizontal = 16.dp)
                .padding(bottom = 24.dp, top = 24.dp),
            horizontalAlignment = Alignment.CenterHorizontally
        ) {
            ShowAlpha(
                visibleTrigger = uiStates.visibleBox,
                duration = 250
            ) {
                MediumText(
                    text = R.string.mimic_card_text,
                    gravity = TextAlign.Center,
                    allCaps = true,
                    color = White,
                    fontWeight = FontWeight.SemiBold,
                    modifier = Modifier.padding(horizontal = 24.dp)
                )
            }
            SpacerMedium()

            Box(
                modifier = Modifier.fillMaxWidth().height(250.dp),
                contentAlignment = Alignment.Center
            ) {
                uiStates.actualData?.let {
                    BigText(
                        text = it,
                        fontFamily = avqp_font,
                        allCaps = true,
                        modifier = Modifier.padding(horizontal = 16.dp)
                    )
                }
                ShowAlpha(
                    visibleTrigger = uiStates.visibleBox,
                    duration = 250
                ) {
                    Box(
                        modifier = Modifier.fillMaxWidth()
                            .height(300.dp)
                            .clickable(
                                interactionSource = interactionSource,
                                indication = null,
                                onClick = {}
                            )
                            .border(2.dp, White, RoundedCornerShape(12.dp))
                            .background(mimicColorDark, RoundedCornerShape(12.dp)),
                        contentAlignment = Alignment.Center
                    ) {
                        Image(
                            painterResource(R.drawable.logo_mimic), null,
                            modifier = Modifier.size(150.dp)
                        )
                    }
                }
            }

            Spacer(Modifier.weight(1f))

            ShowAlpha(
                visibleTrigger = uiStates.visibleCountdown
            ) {
                BigText(
                    text = "${uiStates.countdown}",
                    color = White,
                    fontSize = 64.sp,
                    fontFamily = qprefieres_font,
                    fontWeight = FontWeight.Bold
                )
            }

            Spacer(Modifier.weight(1f))

            ButtonCustom(
                onClick = {},
                text = R.string.mimic_button_start,
                color = mimicColorDark,
                textColor = White,
                modifier = Modifier.fillMaxWidth()
            )
        }
        if (uiStates.openInstructions) {
            InstructionsDialog(
                gameMode = POINTING,
                showButtons = false,
                dismiss = { updateShowInstructions(false) },
                play = {}
            )
        }
    }
}