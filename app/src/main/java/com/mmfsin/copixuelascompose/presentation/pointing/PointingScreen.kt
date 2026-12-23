package com.mmfsin.copixuelascompose.presentation.pointing

import androidx.activity.compose.LocalActivity
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.clickable
import androidx.compose.foundation.interaction.MutableInteractionSource
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Scaffold
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.remember
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.shadow
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.hilt.lifecycle.viewmodel.compose.hiltViewModel
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import com.mmfsin.copixuelascompose.R
import com.mmfsin.copixuelascompose.domain.models.GameMode.POINTING
import com.mmfsin.copixuelascompose.presentation.core.components.BigText
import com.mmfsin.copixuelascompose.presentation.core.components.CustomToolbar
import com.mmfsin.copixuelascompose.presentation.core.components.MediumText
import com.mmfsin.copixuelascompose.presentation.core.components.SpacerCustom
import com.mmfsin.copixuelascompose.presentation.core.components.SpacerLarge
import com.mmfsin.copixuelascompose.presentation.core.components.SpacerMedium
import com.mmfsin.copixuelascompose.presentation.core.components.SpacerSmall
import com.mmfsin.copixuelascompose.presentation.core.theme.White
import com.mmfsin.copixuelascompose.presentation.core.theme.avqp_font
import com.mmfsin.copixuelascompose.presentation.core.theme.maletin_font
import com.mmfsin.copixuelascompose.presentation.core.theme.pointingColor
import com.mmfsin.copixuelascompose.presentation.core.theme.pointingColorDark
import com.mmfsin.copixuelascompose.presentation.core.theme.qprefieres_font
import com.mmfsin.copixuelascompose.presentation.menu.components.InstructionsDialog
import com.mmfsin.copixuelascompose.utils.AnimateY

@Preview
@Composable
fun PointingScreenPV() {
    PointingContent(
        uiStates = PointingStates(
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
fun PointingScreen(viewModel: PointingViewModel = hiltViewModel()) {
    val uiStates by viewModel.uiState.collectAsStateWithLifecycle()
    val activity = LocalActivity.current

    PointingContent(
        uiStates = uiStates,
        goBack = { activity?.finish() },
        updateShowInstructions = { viewModel.openInstructions(it) },
        onCardClick = { viewModel.onCardClick() }
    )
}

@Composable
fun PointingContent(
    uiStates: PointingStates,
    goBack: () -> Unit,
    updateShowInstructions: (Boolean) -> Unit,
    onCardClick: () -> Unit
) {
    Scaffold(
        topBar = {
            CustomToolbar(
                gameMode = POINTING,
                color = pointingColorDark,
                goBack = { goBack() },
                openInstructions = { updateShowInstructions(true) }
            )
        }
    ) { innerPadding ->

        Column(
            modifier = Modifier.fillMaxSize().background(pointingColor)
                .padding(innerPadding)
                .padding(horizontal = 12.dp)
                .padding(bottom = 24.dp),
        ) {

            SpacerMedium()

            TopRules()

            SpacerMedium()

            Box(
                modifier = Modifier.weight(1f),
            ) {
                Box(
                    modifier = Modifier.fillMaxSize()
                        .padding(horizontal = 44.dp)
                        .padding(top = 24.dp)
                        .border(2.dp, White, RoundedCornerShape(12.dp))
                        .background(pointingColorDark, RoundedCornerShape(12.dp))
                )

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
                            .background(pointingColorDark, RoundedCornerShape(12.dp)),
                        contentAlignment = Alignment.Center
                    ) {
                        if (uiStates.actualData == null) {
                            InitialText()
                        } else {
                            Column(
                                modifier = Modifier.padding(horizontal = 24.dp),
                                horizontalAlignment = Alignment.CenterHorizontally
                            ) {
                                BigText(
                                    text = uiStates.actualData,
                                    fontFamily = avqp_font,
                                    allCaps = true,
                                    fontSize = 30.sp,
                                    gravity = TextAlign.Center,
                                    color = White
                                )
                            }
                        }
                    }
                }
            }
        }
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

@Composable
fun TopRules() {
    Column(
        modifier = Modifier.fillMaxWidth().padding(horizontal = 16.dp)
    ) {
        MediumText(text = R.string.pointing_rule_title)
        SpacerSmall()
        RuleText("1", R.string.pointing_rule_1)
        SpacerSmall()
        RuleText("2", R.string.pointing_rule_2)
    }
}

@Composable
fun RuleText(number: String, text: Int) {
    Row(verticalAlignment = Alignment.CenterVertically) {
        MediumText(
            text = number,
            gravity = TextAlign.Center,
            fontWeight = FontWeight.SemiBold,
            fontFamily = qprefieres_font,
            modifier = Modifier.size(24.dp)
                .background(pointingColorDark, CircleShape)
        )
        SpacerSmall(horizontal = true)
        MediumText(
            text = text,
            modifier = Modifier.fillMaxWidth()
        )
    }
}

@Composable
fun InitialText() {
    Column(
        modifier = Modifier.padding(horizontal = 20.dp),
        horizontalAlignment = Alignment.CenterHorizontally
    ) {
        BigText(
            text = R.string.pointing_press_to_start,
            fontFamily = maletin_font,
            fontSize = 30.sp,
            allCaps = true,
            gravity = TextAlign.Center,
            color = White
        )
    }
}