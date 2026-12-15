package ru.mobile.uikit.theme

import androidx.compose.runtime.Immutable
import androidx.compose.runtime.staticCompositionLocalOf
import androidx.compose.ui.text.TextStyle
import androidx.compose.ui.text.font.Font
import androidx.compose.ui.text.font.FontFamily
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.em
import androidx.compose.ui.unit.sp
import ru.mobile.uikit.R

val AppFont = FontFamily(
    Font(R.font.bold, FontWeight.Bold),
    Font(R.font.extrabold, FontWeight.ExtraBold),
    Font(R.font.medium, FontWeight.Medium),
    Font(R.font.regular, FontWeight.Normal),
    Font(R.font.semibold, FontWeight.SemiBold)
)

@Immutable
data class AppTypography(
    val Title1_Semibold: TextStyle = TextStyle(
        fontFamily = AppFont,
        fontWeight = FontWeight.SemiBold,
        fontSize = 24.sp,
        lineHeight = 28.sp,
        letterSpacing = 0.033.em
    ),
    val Title1_ExtraBold: TextStyle = Title1_Semibold.copy(fontWeight = FontWeight.ExtraBold),
    val Title2_Regular: TextStyle = TextStyle(
        fontFamily = AppFont,
        fontWeight = FontWeight.Normal,
        fontSize = 20.sp,
        lineHeight = 28.sp,
        letterSpacing = 7.6.sp
    ),
    val Title2_Semibold: TextStyle = Title2_Regular.copy(fontWeight = FontWeight.SemiBold),
    val Title2_ExtraBold: TextStyle = Title2_Regular.copy(fontWeight = FontWeight.ExtraBold),
    val Title3_Regular: TextStyle = TextStyle(
        fontFamily = AppFont,
        fontWeight = FontWeight.Normal,
        fontSize = 17.sp,
        lineHeight = 24.sp
    ),
    val Title3_Medium: TextStyle = Title3_Regular.copy(fontWeight = FontWeight.Medium),
    val Title3_SemiBold: TextStyle = Title3_Regular.copy(fontWeight = FontWeight.SemiBold),
    val HeadLine_Regular: TextStyle = TextStyle(
        fontFamily = AppFont,
        fontWeight = FontWeight.Normal,
        fontSize = 16.sp,
        lineHeight = 20.sp,
        letterSpacing = (-0.032).em
    ),
    val HeadLine_Medium: TextStyle = HeadLine_Regular.copy(fontWeight = FontWeight.Medium),
    val Text_Regular: TextStyle = TextStyle(
        fontFamily = AppFont,
        fontWeight = FontWeight.Normal,
        fontSize = 15.sp,
        lineHeight = 20.sp
    ),
    val Text_Medium: TextStyle = Text_Regular.copy(fontWeight = FontWeight.Medium),
    val Caption_Regular: TextStyle = TextStyle(
        fontFamily = AppFont,
        fontWeight = FontWeight.Normal,
        fontSize = 14.sp,
        lineHeight = 20.sp
    ),
    val Caption_Semibold: TextStyle = Caption_Regular.copy(fontWeight = FontWeight.SemiBold),
    val Caption2_Regular: TextStyle = TextStyle(
        fontFamily = AppFont,
        fontWeight = FontWeight.Normal,
        fontSize = 12.sp,
        lineHeight = 16.sp
    ),
    val Caption2_Bold: TextStyle = Caption2_Regular.copy(
        fontWeight = FontWeight.Bold,
        lineHeight = 20.sp
    )
)

internal val LocalAppTypography = staticCompositionLocalOf { AppTypography() }