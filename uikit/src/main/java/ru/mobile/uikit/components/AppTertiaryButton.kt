package ru.mobile.uikit.components

import androidx.annotation.DrawableRes
import androidx.compose.foundation.clickable
import androidx.compose.foundation.interaction.MutableInteractionSource
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.aspectRatio
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.material3.Icon
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.remember
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.platform.LocalConfiguration
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.semantics.Role
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import ru.mobile.uikit.R
import ru.mobile.uikit.common.AppLoger
import ru.mobile.uikit.theme.AppTheme

private object AppIcons {
    val RectangleBack = R.drawable.rectangle_back_icon
    val PathBack = R.drawable.path_back_icon
    val TriangleBack = R.drawable.triangle_back_icon

    @Composable
    fun Base(
        @DrawableRes iconRes: Int,
        modifier: Modifier = Modifier,
        tint: Color = AppTheme.colors.Pink
    ) {
        Icon(
            painter = painterResource(iconRes),
            contentDescription = null,
            tint = tint,
            modifier = modifier
        )
    }

    @Composable
    fun Logout(
        modifier: Modifier = Modifier,
        scale: Float = 1f
    ) {
        Box(
            modifier = modifier.size(18.dp * scale),
            contentAlignment = Alignment.CenterEnd
        ) {
            Base(RectangleBack)
            Base(PathBack)
            Base(TriangleBack, modifier = Modifier.padding(end = 7.62.dp * scale))
        }
    }
}

/**
 * Кнопка действия с составной иконкой и текстом.
 * Дата создания: 14-12-2026
 * Автор создания: Участник - 4
 * @param onClick Событие нажатия на кнопку.
 * @param modifier Модификатор для настройки расположения кнопки.
 * @param text Текст кнопки (по умолчанию "Logout").
 */
@Composable
fun AppTertiaryButton(
    onClick: () -> Unit,
    modifier: Modifier = Modifier,
    text: String = "Logout"
) {
    val scale = LocalConfiguration.current.screenWidthDp / 375f

    Row(
        modifier = modifier
            .height(24.dp * scale)
            .aspectRatio(89f / 24f)
            .clickable(
                interactionSource = remember { MutableInteractionSource() },
                indication = null,
                role = Role.Button,
                onClick = {
                    AppLoger.info("AppTertiaryButton", "Нажатие на кнопку", text)
                    onClick()
                }
            ),
        verticalAlignment = Alignment.CenterVertically
    ) {
        AppIcons.Logout(scale = scale)
        Spacer(Modifier.width(18.dp * scale))
        Text(
            text = text,
            style = AppTheme.typography.HeadLine_Regular.copy(
                lineHeight = 24.sp * scale,
                letterSpacing = (-0.3).sp
            ),
            color = AppTheme.colors.Black_Two,
            textAlign = TextAlign.Center
        )
    }
}

@Preview(showBackground = true, widthDp = 375)
@Composable
fun PreviewTertiaryButton() {
    Box(
        modifier = Modifier.fillMaxSize(),
        contentAlignment = Alignment.Center
    ) {
        AppTertiaryButton(onClick = {})
    }
}
