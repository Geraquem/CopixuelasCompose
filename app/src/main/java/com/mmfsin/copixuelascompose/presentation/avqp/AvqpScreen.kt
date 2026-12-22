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
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.hilt.lifecycle.viewmodel.compose.hiltViewModel
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import com.mmfsin.copixuelascompose.R
import com.mmfsin.copixuelascompose.domain.models.GameMode
import com.mmfsin.copixuelascompose.presentation.core.components.BigText
import com.mmfsin.copixuelascompose.presentation.core.components.CustomToolbar
import com.mmfsin.copixuelascompose.presentation.core.theme.White
import com.mmfsin.copixuelascompose.presentation.core.theme.avqpColor
import com.mmfsin.copixuelascompose.presentation.core.theme.avqpColorDark
import com.mmfsin.copixuelascompose.presentation.core.theme.avqp_font
import com.mmfsin.copixuelascompose.presentation.menu.components.InstructionsDialog
import com.mmfsin.copixuelascompose.utils.AnimateY

@Preview
@Composable
fun AvqpScreenPV() {
    AvqpContent(
        uiStates = AvqpStates(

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
                        .border(1.dp, White, RoundedCornerShape(12.dp))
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
                            .border(1.dp, White, RoundedCornerShape(12.dp))
                            .background(avqpColor, RoundedCornerShape(12.dp)),
                        contentAlignment = Alignment.Center
                    ) {
                        BigText(
                            text = "Buenos días por la mañana",
                            fontFamily = avqp_font,
                            color = White
                        )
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