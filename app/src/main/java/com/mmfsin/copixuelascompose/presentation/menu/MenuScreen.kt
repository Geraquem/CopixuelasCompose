package com.mmfsin.copixuelascompose.presentation.menu

import android.content.Context
import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.aspectRatio
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.lazy.grid.GridCells
import androidx.compose.foundation.lazy.grid.LazyVerticalGrid
import androidx.compose.foundation.lazy.grid.items
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Scaffold
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.hilt.lifecycle.viewmodel.compose.hiltViewModel
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import com.mmfsin.copixuelascompose.domain.models.GameMode
import com.mmfsin.copixuelascompose.domain.models.GameMode.AVQP
import com.mmfsin.copixuelascompose.domain.models.GameMode.BOTTLE
import com.mmfsin.copixuelascompose.domain.models.GameMode.COIN
import com.mmfsin.copixuelascompose.domain.models.GameMode.Companion.getGameModes
import com.mmfsin.copixuelascompose.domain.models.GameMode.MIMIC
import com.mmfsin.copixuelascompose.domain.models.GameMode.POINTING
import com.mmfsin.copixuelascompose.domain.models.GameMode.RATHER
import com.mmfsin.copixuelascompose.domain.models.GameMode.SUITCASE
import com.mmfsin.copixuelascompose.presentation.core.components.MediumText
import com.mmfsin.copixuelascompose.presentation.core.components.MenuToolbar
import com.mmfsin.copixuelascompose.presentation.core.components.SpacerSmall
import com.mmfsin.copixuelascompose.presentation.core.theme.GreenLight
import com.mmfsin.copixuelascompose.presentation.core.theme.White
import com.mmfsin.copixuelascompose.presentation.core.theme.avqp_font
import com.mmfsin.copixuelascompose.presentation.menu.components.InstructionsDialog
import com.mmfsin.copixuelascompose.utils.NAV_AVQP
import com.mmfsin.copixuelascompose.utils.NAV_BOTTLE
import com.mmfsin.copixuelascompose.utils.NAV_COIN
import com.mmfsin.copixuelascompose.utils.NAV_MIMIC
import com.mmfsin.copixuelascompose.utils.NAV_POINTING
import com.mmfsin.copixuelascompose.utils.NAV_RATHER
import com.mmfsin.copixuelascompose.utils.NAV_SUITCASE
import com.mmfsin.copixuelascompose.utils.openBedRockActivity

@Preview
@Composable
fun MenuScreenPV() {
    MenuContent(
        uiStates = MenuStates(
            gameModes = getGameModes()
        ),
        {}, {}
        )
}

@Composable
fun MenuScreen(viewModel: MenuViewModel = hiltViewModel()) {
    val uiStates by viewModel.uiState.collectAsStateWithLifecycle()
    val context = LocalContext.current

    /*****************************************************************************************/
    context.navigateTo(POINTING)
    /*****************************************************************************************/

    MenuContent(
        uiStates = uiStates,
        updateGameModeClicked = { viewModel.updateGameModeClicked(it) },
        navigateToGameMode = { mode ->
            context.navigateTo(mode)
            viewModel.updateGameModeClicked(null)
        }
    )
}

@Composable
fun MenuContent(
    uiStates: MenuStates,
    updateGameModeClicked: (GameMode?) -> Unit,
    navigateToGameMode: (GameMode) -> Unit,
    ) {
    Scaffold(
        topBar = { MenuToolbar(uiStates.randomQuote) }
    ) { innerPadding ->

        LazyVerticalGrid(
            columns = GridCells.Fixed(2),
            overscrollEffect = null,
            modifier = Modifier.fillMaxSize().padding(innerPadding)
                .background(GreenLight),
            contentPadding = PaddingValues(8.dp),
            horizontalArrangement = Arrangement.spacedBy(8.dp),
            verticalArrangement = Arrangement.spacedBy(16.dp)
        ) {
            items(uiStates.gameModes) { item ->
                GameModeItem(
                    item,
                    onGameModeClick = { updateGameModeClicked(item) })
            }
        }
    }

    if (uiStates.gameModeClicked != null) {
        InstructionsDialog(
            gameMode = uiStates.gameModeClicked,
            showButtons = true,
            dismiss = { updateGameModeClicked(null) },
            play = { navigateToGameMode(uiStates.gameModeClicked) }
        )
    }
}

@Composable
fun GameModeItem(
    gameMode: GameMode,
    onGameModeClick: () -> Unit
) {
    Column(
        modifier = Modifier.clickable(onClick = { onGameModeClick() }),
        horizontalAlignment = Alignment.CenterHorizontally
    ) {
        Image(
            painter = painterResource(gameMode.image),
            contentDescription = null,
            modifier = Modifier
                .fillMaxWidth()
                .aspectRatio(1f)
                .clip(RoundedCornerShape(12.dp))
        )

        SpacerSmall()

        MediumText(
            modifier = Modifier.fillMaxWidth()
                .background(White, RoundedCornerShape(12.dp))
                .padding(vertical = 2.dp),
            text = gameMode.title,
            allCaps = true,
            gravity = TextAlign.Center,
            fontFamily = avqp_font
        )
    }
}

private fun Context.navigateTo(mode: GameMode) {
    val navGraph = when (mode) {
        AVQP -> NAV_AVQP
        COIN -> NAV_COIN
        POINTING -> NAV_POINTING
        RATHER -> NAV_RATHER
        BOTTLE -> NAV_BOTTLE
        MIMIC -> NAV_MIMIC
        SUITCASE -> NAV_SUITCASE
    }
    openBedRockActivity(navGraph)
}
