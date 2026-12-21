package com.mmfsin.copixuelascompose.presentation.core.theme

import androidx.compose.material3.Typography
import androidx.compose.ui.text.TextStyle
import androidx.compose.ui.text.font.Font
import androidx.compose.ui.text.font.FontFamily
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.sp
import com.mmfsin.copixuelascompose.R

val avqp_font = FontFamily(Font(R.font.avqp_font, weight = FontWeight.Normal))
val boring_party = FontFamily(Font(R.font.boring_party, weight = FontWeight.Normal))
val moneda_font = FontFamily(Font(R.font.moneda_font, weight = FontWeight.Normal))
val maletin_font = FontFamily(Font(R.font.maletin_font, weight = FontWeight.Normal))
val pixel_font = FontFamily(Font(R.font.pixel_font, weight = FontWeight.Normal))
val qprefieres_font = FontFamily(Font(R.font.qprefieres_font, weight = FontWeight.Normal))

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