package com.mmfsin.copixuelascompose.presentation.core.theme

import androidx.compose.material3.Typography
import androidx.compose.ui.text.TextStyle
import androidx.compose.ui.text.font.Font
import androidx.compose.ui.text.font.FontFamily
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.sp
import com.mmfsin.copixuelascompose.R

//val roboto = FontFamily(Font(R.font.roboto_regular, weight = FontWeight.Normal))
//val typewriter = FontFamily(Font(R.font.x_typewriter, weight = FontWeight.Normal))
//val slemans = FontFamily(Font(R.font.slemans, weight = FontWeight.Normal))

// Set of Material typography styles to start with
val Typography = Typography(
    bodySmall = TextStyle(
        fontWeight = FontWeight.Normal,
        fontSize = 14.sp,
    ),

    bodyLarge = TextStyle(
        fontWeight = FontWeight.Normal,
        fontSize = 16.sp,
    ),

    titleLarge = TextStyle(
        fontWeight = FontWeight.Normal,
        fontSize = 20.sp,
    ),
)