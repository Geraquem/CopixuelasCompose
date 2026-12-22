package com.mmfsin.copixuelascompose.presentation.menu.components

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Icon
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.window.Dialog
import androidx.compose.ui.window.DialogProperties
import com.mmfsin.copixuelascompose.domain.models.GameMode
import com.mmfsin.copixuelascompose.presentation.core.components.MediumText

@Preview
@Composable
fun InstructionsDialogPV() {
    InstructionsDialog(
        GameMode.AVQP,
        {}, {}
    )
}

@Composable
fun InstructionsDialog(
    gameMode: GameMode,
    dismiss: () -> Unit,
    play: () -> Unit
) {
    Dialog(
        onDismissRequest = { dismiss() },
        properties = DialogProperties(usePlatformDefaultWidth = false)
    ) {
        Column(
            modifier = Modifier.fillMaxWidth(0.9f),
            horizontalAlignment = Alignment.CenterHorizontally
        ) {
            Box(
                modifier = Modifier.fillMaxWidth().background(gameMode.color).padding(vertical = 8.dp),
                contentAlignment = Alignment.Center
            ) {
                MediumText(text = gameMode.title)
            }
        }
    }
}
