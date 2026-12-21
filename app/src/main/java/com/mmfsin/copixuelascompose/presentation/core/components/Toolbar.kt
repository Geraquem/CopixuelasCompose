@file:OptIn(ExperimentalMaterial3Api::class)

package com.mmfsin.copixuelascompose.presentation.core.components

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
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
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.sp
import com.mmfsin.copixuelascompose.R
import com.mmfsin.copixuelascompose.presentation.core.theme.BackgroundBlack
import com.mmfsin.copixuelascompose.presentation.core.theme.BackgroundBlackSoft
import com.mmfsin.copixuelascompose.presentation.core.theme.Black
import com.mmfsin.copixuelascompose.presentation.core.theme.White
import com.mmfsin.copixuelascompose.presentation.core.theme.typewriter

@Preview
@Composable
fun CustomToolbarPV() {
    Column {
        MainToolbar()
        SpacerSmall()
        CustomToolbar({}, {}, {}, {})
    }
}

@Composable
fun MainToolbar() {
    TopAppBar(
        title = {
            Row(
                modifier = Modifier.background(White),
                verticalAlignment = Alignment.CenterVertically
            ) {
                MediumText(
                    text = R.string.app_name,
                    color = Black,
                    allCaps = true,
                    fontFamily = typewriter,
                    fontSize = 20.sp
                )
            }
        },
        colors = TopAppBarDefaults.topAppBarColors(containerColor = White),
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