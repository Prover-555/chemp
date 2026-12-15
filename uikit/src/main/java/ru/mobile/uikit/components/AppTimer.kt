package ru.mobile.uikit.components

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.aspectRatio
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import ru.mobile.uikit.common.formatAsTimer
import ru.mobile.uikit.theme.AppColors
import ru.mobile.uikit.theme.AppTheme
import ru.mobile.uikit.theme.AppTypography

private val HeightTimer = 100.dp
private val TitleSpace = 7.dp

/**
 * Карточка-таймер
 * Дата создания: 14-12-2026
 * Автор создания: Участник - 4
 * @param timeInt Значение времени в секундах для отображения.
 * @param modifier Модификатор для настройки расположения таймера.
 * @param title Текст заголовка над значением времени (по умолчанию "Timer").
 */

@Composable
fun AppTimer(timeInt: Int, modifier: Modifier = Modifier, title: String = "Timer") {
    val time: String = timeInt.formatAsTimer()
    Box(
        modifier = modifier
            .height(HeightTimer)
            .aspectRatio(295f/100f)
            .background(
                brush = Brush.verticalGradient(
                    AppTheme.colors.Gradient
                ),
                shape = RoundedCornerShape(10.dp)
            ),
        contentAlignment = Alignment.TopCenter
    ){
        Column(
            horizontalAlignment = Alignment.CenterHorizontally
        ){
            Spacer(modifier = Modifier.height(TitleSpace))
            Text(
                title,
                style = AppTheme.typography.Caption2_Regular,
                color = AppTheme.colors.White,
                textAlign = TextAlign.Center
            )
            Spacer(modifier = Modifier.height(14.dp))
            Text(
                time,
                style = AppTheme.typography.Title1_ExtraBold.copy(
                    fontWeight = FontWeight.W700,
                    fontSize = 30.sp
                ),
                fontSize = 30.sp,
                color = AppTheme.colors.White,
                textAlign = TextAlign.Center
            )
        }
    }
}

@Preview(showBackground = true)
@Composable
fun PreviewTimer(){
    Box(
        modifier = Modifier.fillMaxSize(),
        contentAlignment = Alignment.Center
    ){
        AppTimer(60)
    }
}