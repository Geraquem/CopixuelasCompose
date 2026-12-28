package com.mmfsin.copixuelascompose.presentation.rather

import androidx.activity.compose.LocalActivity
import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.interaction.MutableInteractionSource
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Scaffold
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.remember
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.shadow
import androidx.compose.ui.graphics.graphicsLayer
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.hilt.lifecycle.viewmodel.compose.hiltViewModel
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import com.mmfsin.copixuelascompose.R
import com.mmfsin.copixuelascompose.domain.models.GameMode.RATHER
import com.mmfsin.copixuelascompose.domain.models.RatherData
import com.mmfsin.copixuelascompose.presentation.core.components.BigText
import com.mmfsin.copixuelascompose.presentation.core.components.CustomToolbar
import com.mmfsin.copixuelascompose.presentation.core.components.MediumText
import com.mmfsin.copixuelascompose.presentation.core.components.SpacerMedium
import com.mmfsin.copixuelascompose.presentation.core.theme.Black
import com.mmfsin.copixuelascompose.presentation.core.theme.qprefieres_font
import com.mmfsin.copixuelascompose.presentation.core.theme.ratherColor
import com.mmfsin.copixuelascompose.presentation.core.theme.ratherColorDark
import com.mmfsin.copixuelascompose.presentation.menu.components.InstructionsDialog

@Preview
@Composable
fun RatherScreenPV() {
    RatherContent(
        uiStates = RatherStates(
            //            actualData = null,
            actualData = RatherData(
                titleText = R.string.rather_text_10,
                topText = R.string.rather_text_11,
                bottomText = R.string.rather_text_8,
            ),
        ),
        {}, {}, {}, {}
    )
}

@Composable
fun RatherScreen(viewModel: RatherViewModel = hiltViewModel()) {
    val uiStates by viewModel.uiState.collectAsStateWithLifecycle()
    val activity = LocalActivity.current

    RatherContent(
        uiStates = uiStates,
        goBack = { activity?.finish() },
        updateShowInstructions = { viewModel.openInstructions(it) },
        prevData = { viewModel.prevData() },
        nextData = { viewModel.nextData() },
    )
}

@Composable
fun RatherContent(
    uiStates: RatherStates,
    goBack: () -> Unit,
    updateShowInstructions: (Boolean) -> Unit,
    prevData: () -> Unit,
    nextData: () -> Unit,
) {
    Scaffold(
        topBar = {
            CustomToolbar(
                gameMode = RATHER,
                color = ratherColor,
                goBack = { goBack() },
                openInstructions = { updateShowInstructions(true) },
                blackItems = true
            )
        }
    ) { innerPadding ->

        Column(
            modifier = Modifier.fillMaxSize().background(ratherColorDark)
                .padding(innerPadding)
                .padding(18.dp),
            horizontalAlignment = Alignment.CenterHorizontally
        ) {

            uiStates.actualData?.titleText?.let {
                MediumText(
                    text = it,
                    fontFamily = qprefieres_font,
                    allCaps = true,
                    fontWeight = FontWeight.SemiBold
                )

                SpacerMedium()
            }

            Box(
                modifier = Modifier.fillMaxWidth()
                    .height(150.dp)
                    .shadow(
                        elevation = 6.dp,
                        shape = RoundedCornerShape(12.dp)
                    )
                    .background(ratherColor, RoundedCornerShape(12.dp))
                    .padding(horizontal = 16.dp, vertical = 8.dp),
                contentAlignment = Alignment.Center
            ) {
                MediumText(
                    text = uiStates.actualData?.topText ?: R.string.empty,
                    fontFamily = qprefieres_font,
                    allCaps = true,
                    gravity = TextAlign.Center,
                    fontWeight = FontWeight.SemiBold
                )
            }

            SpacerMedium()

            Row(verticalAlignment = Alignment.CenterVertically) {
                Box(
                    modifier = Modifier.weight(1f)
                        .height(2.dp)
                        .background(Black, RoundedCornerShape(topStart = 16.dp, bottomStart = 16.dp))
                )

                SpacerMedium(horizontal = true)
                BigText(
                    text = R.string.rather_or,
                    fontWeight = FontWeight.SemiBold
                )
                SpacerMedium(horizontal = true)

                Box(
                    modifier = Modifier.weight(1f)
                        .height(2.dp)
                        .background(Black, RoundedCornerShape(topEnd = 16.dp, bottomEnd = 16.dp))
                )
            }

            SpacerMedium()

            Box(
                modifier = Modifier.fillMaxWidth()
                    .height(150.dp)
                    .shadow(
                        elevation = 6.dp,
                        shape = RoundedCornerShape(12.dp)
                    )
                    .background(ratherColor, RoundedCornerShape(12.dp))
                    .padding(horizontal = 16.dp, vertical = 8.dp),
                contentAlignment = Alignment.Center
            ) {
                MediumText(
                    text = uiStates.actualData?.bottomText ?: R.string.empty,
                    fontFamily = qprefieres_font,
                    allCaps = true,
                    gravity = TextAlign.Center,
                    fontWeight = FontWeight.SemiBold
                )
            }

            Spacer(Modifier.weight(1f))

            Row(verticalAlignment = Alignment.CenterVertically) {
                if (uiStates.position > 0) {
                    Image(
                        painterResource(R.drawable.ic_quepref_next), null,
                        modifier = Modifier.size(80.dp)
                            .graphicsLayer {
                                scaleX = -1f
                            }.clickable(
                                interactionSource = remember { MutableInteractionSource() },
                                indication = null,
                                onClick = { prevData() }
                            )
                    )
                }

                Spacer(Modifier.weight(1f))

                Image(
                    painterResource(R.drawable.ic_quepref_next), null,
                    modifier = Modifier.size(80.dp)
                        .clickable(
                            interactionSource = remember { MutableInteractionSource() },
                            indication = null,
                            onClick = { nextData() }
                        )
                )
            }
        }
    }

    if (uiStates.openInstructions) {
        InstructionsDialog(
            gameMode = RATHER,
            showButtons = false,
            dismiss = { updateShowInstructions(false) },
            play = {}
        )
    }
}