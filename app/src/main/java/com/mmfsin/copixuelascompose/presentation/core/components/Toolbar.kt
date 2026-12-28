package com.mmfsin.copixuelascompose.presentation.core.components

import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.TopAppBar
import androidx.compose.material3.TopAppBarDefaults
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.mmfsin.copixuelascompose.R
import com.mmfsin.copixuelascompose.domain.models.GameMode
import com.mmfsin.copixuelascompose.presentation.core.theme.Black
import com.mmfsin.copixuelascompose.presentation.core.theme.GreenMedium
import com.mmfsin.copixuelascompose.presentation.core.theme.White
import com.mmfsin.copixuelascompose.presentation.core.theme.avqpColor
import com.mmfsin.copixuelascompose.presentation.core.theme.avqp_font
import com.mmfsin.copixuelascompose.presentation.core.theme.boring_party

@Preview
@Composable
fun CustomToolbarPV() {
    Column {
        MenuToolbar(R.string.error_btn)
        SpacerSmall()
        CustomToolbar(gameMode = GameMode.AVQP, avqpColor, {}, {})
    }
}

@Composable
fun MenuToolbar(randomText: Int) {
    TopAppBar(
        title = {
            Column(
                modifier = Modifier.fillMaxWidth().padding(vertical = 16.dp),
                horizontalAlignment = Alignment.CenterHorizontally
            ) {
                MediumText(
                    text = R.string.app_name,
                    color = Black,
                    allCaps = true,
                    fontFamily = boring_party,
                    fontSize = 64.sp
                )

                SpacerSmall()

                SmallText(
                    text = randomText,
                    allCaps = true,
                    fontFamily = avqp_font,
                    gravity = TextAlign.Center
                )
            }
        },
        colors = TopAppBarDefaults.topAppBarColors(containerColor = GreenMedium),
    )
}

@Composable
fun CustomToolbar(
    gameMode: GameMode,
    color: Color,
    goBack: () -> Unit,
    openInstructions: () -> Unit,
    blackItems: Boolean = false,
) {
    TopAppBar(
        title = {
            Row(verticalAlignment = Alignment.CenterVertically) {
                IconButton(onClick = { goBack() }) {
                    Icon(
                        painterResource(R.drawable.ic_arrow_back), null,
                        tint = if(blackItems) Black else White
                    )
                }
                SpacerSmall(horizontal = true)
                BigText(
                    text = gameMode.title,
                    fontFamily = gameMode.font,
                    allCaps = true,
                    color = if(blackItems) Black else White
                )

                Spacer(Modifier.weight(1f))

                IconButton(onClick = { openInstructions() }) {
                    Icon(
                        painterResource(R.drawable.ic_question), null,
                        tint = if(blackItems) Black else White
                    )
                }
            }
        },
        colors = TopAppBarDefaults.topAppBarColors(containerColor = color),
    )
}