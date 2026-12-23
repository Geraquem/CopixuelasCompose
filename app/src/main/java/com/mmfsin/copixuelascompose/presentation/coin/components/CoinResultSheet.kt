@file:OptIn(ExperimentalMaterial3Api::class)

package com.mmfsin.copixuelascompose.presentation.coin.components

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.ModalBottomSheet
import androidx.compose.material3.ModalBottomSheetProperties
import androidx.compose.material3.SheetValue
import androidx.compose.material3.rememberBottomSheetState
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.mmfsin.copixuelascompose.R
import com.mmfsin.copixuelascompose.presentation.core.components.BigText
import com.mmfsin.copixuelascompose.presentation.core.components.ButtonCustom
import com.mmfsin.copixuelascompose.presentation.core.components.SpacerCustom
import com.mmfsin.copixuelascompose.presentation.core.components.SpacerSmall
import com.mmfsin.copixuelascompose.presentation.core.theme.Black
import com.mmfsin.copixuelascompose.presentation.core.theme.White
import com.mmfsin.copixuelascompose.presentation.core.theme.avqp_font
import com.mmfsin.copixuelascompose.presentation.core.theme.coinColor
import com.mmfsin.copixuelascompose.presentation.core.theme.coinColorDark
import com.mmfsin.copixuelascompose.presentation.core.theme.moneda_font

@Preview
@Composable
fun CoinResultSheetPV() {
    CoinResultContent(R.string.coin_question_4, {})
}

@Composable
fun CoinResultSheet(
    question: Int,
    nextQuestion: () -> Unit
) {
    val sheetState = rememberBottomSheetState(
        initialValue = SheetValue.Hidden,
    )

    ModalBottomSheet(
        onDismissRequest = { },
        dragHandle = { },
        sheetState = sheetState,
        sheetGesturesEnabled = false,
        properties = ModalBottomSheetProperties(
            shouldDismissOnBackPress = false,
            shouldDismissOnClickOutside = false,
        )
    ) {
        CoinResultContent(question, nextQuestion)
    }
}

@Composable
fun CoinResultContent(
    question: Int,
    nextQuestion: () -> Unit
) {
    Column(
        modifier = Modifier.fillMaxWidth()
            .background(White)
            .padding(horizontal = 16.dp, vertical = 24.dp),
    ) {
        BigText(
            text = R.string.coin_result_question_was,
            color = coinColorDark,
            fontFamily = moneda_font,
            allCaps = true
        )

        SpacerSmall()

        BigText(
            text = question,
            color = Black,
            fontFamily = avqp_font,
            fontSize = 28.sp,
            allCaps = true,
            modifier = Modifier.fillMaxWidth()
        )

        SpacerCustom(50.dp)

        ButtonCustom(
            onClick = { nextQuestion() },
            text = R.string.coin_result_another,
            color = coinColor,
            textColor = White,
            modifier = Modifier.fillMaxWidth()
        )
    }
}