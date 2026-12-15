package ru.mobile.uikit.components

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import ru.mobile.uikit.theme.AppTheme

private val DotSize = 10.dp
private val DotSpacing = 10.dp

/**
 * Индикатор пагинации (точки переключения страниц).
 * Дата создания: 14-12-2026
 * Автор создания: Участник - 4
 * @param countDots Общее количество точек (страниц).
 * @param activeDotNumber Номер активной точки (начиная с 1).
 * @param modifier Модификатор для настройки расположения индикатора.
 */
@Composable
fun AppPagination(
    countDots: Int,
    activeDotNumber: Int,
    modifier: Modifier = Modifier
) {
    Row(
        modifier = modifier,
        horizontalArrangement = Arrangement.spacedBy(DotSpacing),
        verticalAlignment = Alignment.CenterVertically
    ) {
        for (i in 1..countDots) {
            Box(
                modifier = Modifier
                    .size(DotSize)
                    .background(
                        color = if (i == activeDotNumber) {
                            AppTheme.colors.Pink
                        } else {
                            AppTheme.colors.Pink_inactive
                        },
                        shape = CircleShape
                    )
            )
        }
    }
}

@Preview(showBackground = true)
@Composable
private fun PreviewPagination() {
    Box(
        modifier = Modifier.fillMaxSize(),
        contentAlignment = Alignment.Center
    ) {
        AppPagination(countDots = 3, activeDotNumber = 1)
    }
}