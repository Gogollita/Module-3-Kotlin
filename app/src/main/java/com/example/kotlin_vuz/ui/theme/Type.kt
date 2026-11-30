package com.example.kotlin_vuz.ui.theme

import com.example.kotlin_vuz.R
import androidx.compose.material3.Typography
import androidx.compose.ui.text.TextStyle
import androidx.compose.ui.text.font.Font
import androidx.compose.ui.text.font.FontFamily
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.sp

val ScienceGothic = FontFamily(
    Font(R.font.sciencegothicregular),
    Font(R.font.sciencegothicbold, FontWeight.Bold),
    Font(R.font.sciencegothicmedium, FontWeight.Medium)
)

val AlbertSans = FontFamily(
    Font(R.font.albertsansregular)
)

// Set of Material typography styles to start with
val Typography = Typography(
    bodyLarge = TextStyle(
        fontFamily = FontFamily.Default,
        fontWeight = FontWeight.Normal,
        fontSize = 16.sp,
        lineHeight = 24.sp,
        letterSpacing = 0.5.sp
    ),
    titleLarge = TextStyle(
        fontFamily = FontFamily.Default,
        fontWeight = FontWeight.Normal,
        fontSize = 22.sp,
        lineHeight = 28.sp,
        letterSpacing = 0.sp
    ),
    labelSmall = TextStyle(
        fontFamily = FontFamily.Default,
        fontWeight = FontWeight.Medium,
        fontSize = 11.sp,
        lineHeight = 16.sp,
        letterSpacing = 0.5.sp
    )

)

val CustomTypography = Typography(
    displayLarge = TextStyle(
        fontFamily = ScienceGothic,
        fontWeight = FontWeight.Bold,
        fontSize = 36.sp
    )
)

