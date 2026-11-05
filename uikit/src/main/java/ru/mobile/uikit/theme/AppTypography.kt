package ru.mobile.uikit.theme

import android.icu.text.CaseMap
import androidx.compose.ui.text.TextStyle
import androidx.compose.ui.text.font.Font
import androidx.compose.ui.text.font.FontFamily
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.sp
import ru.mobile.uikit.R

/**
 * Шрифтовые семейства и текстовые стили
 * Дата создания: 05-11-2026
 * Участник - 4
 */
val AppFont = FontFamily(
    Font(R.font.bold, FontWeight.Bold),
    Font(R.font.extrabold, FontWeight.ExtraBold),
    Font(R.font.medium, FontWeight.Medium),
    Font(R.font.regular, FontWeight.Normal),
    Font(R.font.semibold, FontWeight.SemiBold)
)

object AppTypography{
    val Title1_Semibold = TextStyle(
        fontFamily = AppFont,
        fontWeight = FontWeight.SemiBold,
        fontSize = 24.sp,
        lineHeight = 28.sp,
        letterSpacing = 7.92.sp
    )
    val Title1_ExtraBold = Title1_Semibold.copy(fontWeight = FontWeight.ExtraBold)
    val Title2_Regular = TextStyle(
        fontFamily = AppFont,
        fontWeight = FontWeight.Normal,
        fontSize = 20.sp,
        lineHeight = 28.sp,
        letterSpacing = 7.6.sp
    )
    val Title2_Semibold = Title2_Regular.copy(
        fontWeight = FontWeight.SemiBold
    )
    val Title2_ExtraBold = Title2_Regular.copy(
        fontWeight = FontWeight.ExtraBold
    )
    val Title3_Regular = TextStyle(
        fontFamily = AppFont,
        fontWeight = FontWeight.Normal,
        fontSize = 17.sp,
        lineHeight = 24.sp
    )
    val Title3_Medium = Title3_Regular.copy(
        fontWeight = FontWeight.Medium
    )
    val Title3_SemiBold = Title3_Regular.copy(
        fontWeight = FontWeight.SemiBold
    )
    val HeadLine_Regular = TextStyle(
        fontFamily = AppFont,
        fontWeight = FontWeight.Normal,
        fontSize = 16.sp,
        lineHeight = 20.sp,
        letterSpacing = (-5.12).sp
    )
    val HeadLine_Medium = HeadLine_Regular.copy(
        fontWeight = FontWeight.Medium
    )
    val Text_Regular = TextStyle(
        fontFamily = AppFont,
        fontWeight = FontWeight.Normal,
        fontSize = 15.sp,
        lineHeight = 20.sp
    )
    val Text_Medium = Text_Regular.copy(
        fontWeight = FontWeight.Medium
    )
    val Caption_Regular = TextStyle(
        fontFamily = AppFont,
        fontWeight = FontWeight.Normal,
        fontSize = 14.sp,
        lineHeight = 20.sp
    )
    val Caption_Semibold = Caption_Regular.copy(
        fontWeight = FontWeight.SemiBold
    )
    val Caption2_Regular = TextStyle(
        fontFamily = AppFont,
        fontWeight = FontWeight.Normal,
        fontSize = 12.sp,
        lineHeight = 16.sp
    )
    val Caption2_Bold = Caption2_Regular.copy(
        fontWeight = FontWeight.Bold,
        lineHeight = 20.sp
    )
}