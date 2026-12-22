@file:OptIn(ExperimentalMaterial3Api::class)

package com.mmfsin.copixuelascompose.presentation.core.components

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.TopAppBar
import androidx.compose.material3.TopAppBarDefaults
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.font.FontFamily
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.mmfsin.copixuelascompose.R
import com.mmfsin.copixuelascompose.presentation.core.theme.BackgroundBlack
import com.mmfsin.copixuelascompose.presentation.core.theme.BackgroundBlackSoft
import com.mmfsin.copixuelascompose.presentation.core.theme.Black
import com.mmfsin.copixuelascompose.presentation.core.theme.GreenMedium
import com.mmfsin.copixuelascompose.presentation.core.theme.White
import com.mmfsin.copixuelascompose.presentation.core.theme.avqp_font
import com.mmfsin.copixuelascompose.presentation.core.theme.boring_party

@Preview
@Composable
fun CustomToolbarPV() {
    Column {
        MenuToolbar(R.string.error_btn)
        SpacerSmall()
        CustomToolbar({}, {}, {}, {})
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
                )
            }
        },
        colors = TopAppBarDefaults.topAppBarColors(containerColor = GreenMedium),
    )
}

@Composable
fun CustomToolbar(
    goBack: () -> Unit,
    openInGallery: () -> Unit,
    seeStats: () -> Unit,
    deleteImage: () -> Unit,
) {
    var expanded by remember { mutableStateOf(false) }

    TopAppBar(
        title = {
            Row(verticalAlignment = Alignment.CenterVertically) {
                IconButton(
                    onClick = { goBack() },
                    modifier = Modifier.background(BackgroundBlackSoft, CircleShape)
                ) {
                    Icon(
                        painterResource(R.drawable.ic_arrow_back), null,
                        tint = White
                    )
                }

                Spacer(Modifier.weight(1f))
            }
        },
        colors = TopAppBarDefaults.topAppBarColors(containerColor = BackgroundBlack),
    )
}