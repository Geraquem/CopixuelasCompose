package com.mmfsin.copixuelascompose.presentation.menu.components

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.text.AnnotatedString
import androidx.compose.ui.text.font.FontFamily
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.fromHtml
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.compose.ui.window.Dialog
import androidx.compose.ui.window.DialogProperties
import com.mmfsin.copixuelascompose.R
import com.mmfsin.copixuelascompose.domain.models.GameMode
import com.mmfsin.copixuelascompose.presentation.core.components.BigText
import com.mmfsin.copixuelascompose.presentation.core.components.ButtonCustom
import com.mmfsin.copixuelascompose.presentation.core.components.MediumText
import com.mmfsin.copixuelascompose.presentation.core.components.SpacerCustom
import com.mmfsin.copixuelascompose.presentation.core.components.SpacerLarge
import com.mmfsin.copixuelascompose.presentation.core.components.SpacerMedium
import com.mmfsin.copixuelascompose.presentation.core.components.SpacerSmall
import com.mmfsin.copixuelascompose.presentation.core.theme.GrayLight
import com.mmfsin.copixuelascompose.presentation.core.theme.GrayMedium
import com.mmfsin.copixuelascompose.presentation.core.theme.avqp_font

@Preview
@Composable
fun InstructionsDialogPV() {
    DialogContent(
        GameMode.AVQP,
        showButtons = false,
        {}, {}
    )
}

@Composable
fun InstructionsDialog(
    gameMode: GameMode, showButtons: Boolean,
    dismiss: () -> Unit,
    play: () -> Unit
) {
    Dialog(
        onDismissRequest = { dismiss() },
        properties = DialogProperties(usePlatformDefaultWidth = false)
    ) {
        DialogContent(gameMode, showButtons, dismiss, play)
    }
}

@Composable
fun DialogContent(
    gameMode: GameMode, showButtons: Boolean,
    dismiss: () -> Unit,
    play: () -> Unit
) {
    Column(
        modifier = Modifier.fillMaxWidth(0.9f),
        horizontalAlignment = Alignment.CenterHorizontally
    ) {
        Box(
            modifier = Modifier.fillMaxWidth()
                .background(GrayMedium, RoundedCornerShape(topEnd = 12.dp, topStart = 12.dp))
                .padding(vertical = 12.dp),
            contentAlignment = Alignment.Center
        ) {
            MediumText(
                text = R.string.instr_how_to_play,
                fontFamily = avqp_font,
                allCaps = true,
                fontSize = 24.sp
            )
        }
        Column(
            Modifier.fillMaxWidth()
                .background(GrayLight, RoundedCornerShape(bottomEnd = 12.dp, bottomStart = 12.dp))
                .padding(12.dp)
        ) {

            when (gameMode) {
                GameMode.AVQP -> {
                    BigText(text = R.string.instr_avqp_1)
                    SpacerMedium()
                    BigText(
                        text = R.string.instr_avqp_2,
                        fontWeight = FontWeight.SemiBold,
                    )
                    SpacerMedium()
                    BigText(text = R.string.instr_avqp_3)
                    SpacerLarge()
                    Text(
                        text = AnnotatedString.fromHtml(stringResource(R.string.instr_avqp_4)),
                        fontSize = 22.sp,
                        fontFamily = FontFamily.SansSerif
                    )
                    SpacerMedium()
                    Text(
                        text = AnnotatedString.fromHtml(stringResource(R.string.instr_avqp_5)),
                        fontSize = 22.sp,
                        fontFamily = FontFamily.SansSerif
                    )
                }

                else -> {}
            }

            SpacerCustom(32.dp)

            Row(
                modifier = Modifier.align(Alignment.End),
                verticalAlignment = Alignment.CenterVertically
            ) {
                if (showButtons) {
                    TextButton(onClick = { dismiss() }) {
                        MediumText(
                            text = R.string.instr_button_cancel,
                            allCaps = true
                        )
                    }

                    SpacerSmall(horizontal = true)

                    ButtonCustom(
                        onClick = { play() },
                        text = R.string.instr_button_play,
                        textModifier = Modifier.padding(horizontal = 24.dp),
                        color = GrayMedium
                    )
                } else {
                    TextButton(onClick = { dismiss() }) {
                        MediumText(
                            text = R.string.instr_button_close,
                            allCaps = true
                        )
                    }
                }
            }
        }
    }
}
