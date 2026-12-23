package ru.mobile.uikit.components

import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.alpha
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.platform.LocalConfiguration
import androidx.compose.ui.semantics.Role
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import ru.mobile.uikit.common.AppLoger
import ru.mobile.uikit.theme.AppTheme

/**
 * Основная кнопка.
 * Дата создания: 14-12-2026
 * Автор создания: Участник - 4
 * @param text Текст, отображаемый по центру кнопки.
 * @param onClick Событие нажатия на кнопку.
 * @param modifier Модификатор для настройки расположения кнопки.
 * @param enabled Флаг доступности кнопки для нажатия.
 * @param useGradient Использовать горизонтальный градиент (false — сплошная заливка).
 */
@Composable
fun AppPrimaryButton(
    text: String,
    onClick: () -> Unit,
    modifier: Modifier = Modifier,
    enabled: Boolean = true,
    useGradient: Boolean = true
) {
    val scale = LocalConfiguration.current.screenWidthDp / 375f
    val buttonShape = RoundedCornerShape(100.dp)
    val backgroundBrush = if (useGradient) {
        Brush.horizontalGradient(AppTheme.colors.Gradient)
    } else {
        SolidColor(AppTheme.colors.Pink)
    }

    Box(
        modifier = modifier
            .size(width = 210.dp * scale, height = 58.dp * scale)
            .alpha(if (enabled) 1f else 0.5f)
            .clickable(
                enabled = enabled,
                role = Role.Button,
                onClick = {
                    AppLoger.info("AppPrimaryButton", "Нажатие на кнопку", text)
                    onClick()
                }
            )
            .clip(buttonShape)
            .background(
                brush = backgroundBrush,
                shape = buttonShape
            ),
        contentAlignment = Alignment.Center
    ) {
        Text(
            text = text,
            style = AppTheme.typography.Caption_Semibold.copy(
                fontSize = 14.sp * scale,
                fontWeight = FontWeight.W700,
                lineHeight = 21.sp * scale
            ),
            color = AppTheme.colors.White,
            maxLines = 1,
            overflow = TextOverflow.Ellipsis,
            textAlign = TextAlign.Center,
            modifier = Modifier.padding(bottom = 1.dp)
        )
    }
}

@Preview(showBackground = true, widthDp = 705)
@Composable
private fun PreviewPrimaryButton() {
    Box(
        modifier = Modifier.fillMaxSize(),
        contentAlignment = Alignment.Center
    ) {
        Column(verticalArrangement = Arrangement.spacedBy(16.dp)) {
            AppPrimaryButton(
                text = "Let’s Combat!",
                onClick = {}
            )
            AppPrimaryButton(
                text = "Publish",
                useGradient = false,
                onClick = {}
            )
        }
    }
}