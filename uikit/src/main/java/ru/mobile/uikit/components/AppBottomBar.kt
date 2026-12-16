package ru.mobile.uikit.components

import androidx.annotation.DrawableRes
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.material3.Icon
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.remember
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.Dp
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import ru.mobile.uikit.R
import ru.mobile.uikit.common.AppLoger
import ru.mobile.uikit.common.BottomBarWaveShape
import ru.mobile.uikit.theme.AppTheme

private data class BarItem(
    val title: String,
    @DrawableRes val icon: Int,
    val x: Dp,
    val width: Dp,
    val height: Dp
)

private val items = listOf(
    BarItem("Statistics", R.drawable.statistics_icon, 42.dp, 18.dp, 15.dp),
    BarItem("Discover", R.drawable.location_pin_icon, 111.dp, 13.dp, 17.dp),
    BarItem("Chat", R.drawable.chat_icon, 263.dp, 16.dp, 15.dp),
    BarItem("Profile", R.drawable.profile_icon, 335.dp, 15.dp, 15.dp)
)

/**
 * Нижняя панель навигации с центральной кнопкой.
 * Дата создания: 14-12-2026
 * Автор создания: Участник - 4
 * @param selectedIndex Индекс активной вкладки
 * (0 - Statistics, 1 - Discover, 2 - Chat, 3 - Profile).
 * @param onItemSelected Событие выбора вкладки навигации.
 * @param onScheduleClick Событие нажатия на центральную кнопку.
 * @param modifier Модификатор для настройки расположения панели извне.
 */
@Composable
fun AppBottomBar(
    selectedIndex: Int = 0,
    onItemSelected: (Int) -> Unit = {},
    onScheduleClick: () -> Unit = {},
    modifier: Modifier = Modifier
) {
    val waveShape = remember { BottomBarWaveShape() }

    BoxWithConstraints(
        modifier = modifier
            .fillMaxWidth()
            .aspectRatio(375f / 109f)
    ) {
        val scale = maxWidth / 375.dp

        Box(
            Modifier
                .fillMaxSize()
                .clip(waveShape)
                .background(Brush.linearGradient(colors = AppTheme.colors.Gradient))
        ) {
            items.forEachIndexed { index, item ->
                val textStyle = if (selectedIndex == index) {
                    AppTheme.typography.Caption2_Bold
                } else {
                    AppTheme.typography.Caption2_Regular
                }

                Box(
                    modifier = Modifier
                        .offset(x = (item.x - 40.dp) * scale, y = 45.dp * scale)
                        .width(80.dp * scale)
                        .clickable {
                            AppLoger.info("AppBottomBar", "Выбор вкладки", "${item.title} (index=$index)")
                            onItemSelected(index)
                        },
                    contentAlignment = Alignment.TopCenter
                ) {
                    Icon(
                        painter = painterResource(item.icon),
                        contentDescription = item.title,
                        tint = AppTheme.colors.White,
                        modifier = Modifier.size(item.width * scale, item.height * scale)
                    )
                    Text(
                        text = item.title,
                        style = textStyle.copy(fontSize = 10.sp * scale),
                        color = AppTheme.colors.White,
                        textAlign = TextAlign.Center,
                        maxLines = 1,
                        overflow = TextOverflow.Ellipsis,
                        modifier = Modifier
                            .offset(y = 21.dp * scale)
                            .fillMaxWidth()
                    )
                }
            }

            Box(
                modifier = Modifier
                    .offset(x = 160.dp * scale, y = 15.dp * scale)
                    .size(56.dp * scale)
                    .clip(CircleShape)
                    .border(5.dp * scale, AppTheme.colors.White, CircleShape)
                    .clickable(
                        onClick = {
                            AppLoger.info("AppBottomBar", "Нажатие на центральную кнопку", "Schedule Game")
                            onScheduleClick()
                        }
                    ),
                contentAlignment = Alignment.Center
            ) {
                Icon(
                    painter = painterResource(R.drawable.schedule_icon),
                    contentDescription = "Schedule Game",
                    tint = AppTheme.colors.White,
                    modifier = Modifier.size(24.dp * scale, 29.dp * scale)
                )
            }
        }
    }
}

@Preview(showBackground = true, widthDp = 375, heightDp = 800)
@Composable
private fun PreviewBottomBar() {
    Box(Modifier.fillMaxSize(), contentAlignment = Alignment.BottomCenter) {
        AppBottomBar()
    }
}