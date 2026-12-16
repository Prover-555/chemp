package ru.mobile.uikit.components

import androidx.annotation.DrawableRes
import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.clickable
import androidx.compose.foundation.interaction.MutableInteractionSource
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Icon
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.remember
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.semantics.Role
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.Dp
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import ru.mobile.uikit.R
import ru.mobile.uikit.common.AppLoger
import ru.mobile.uikit.theme.AppTheme

/**
 * Карточка раздела с заголовком, описанием, иллюстрацией и кнопкой перехода.
 * Дата создания: 07-12-2026
 * Автор создания: Участник - 4
 *
 * @param headingText Текст заголовка карточки.
 * @param bodyText Основной текст описания карточки.
 * @param onClickArrow Обработчик нажатия на стрелку перехода.
 * @param imageRes Идентификатор ресурса иллюстрации справа.
 * @param modifier Модификатор для настройки расположения карточки извне.
 * @param imageWidth Базовая ширина иллюстрации (при ширине карточки 315.dp).
 * @param imageHeight Базовая высота иллюстрации (при ширине карточки 315.dp).
 * @param imageEndPadding Базовый отступ иллюстрации от правого края карточки.
 * @param imageBottomPadding Базовый отступ иллюстрации от нижнего края карточки.
 * @param backgroundDecoration Дополнительный слот для фоновых декоративных элементов (например, тени).
 */
@Composable
fun AppCard(
    headingText: String,
    bodyText: String,
    onClickArrow: () -> Unit,
    @DrawableRes imageRes: Int,
    modifier: Modifier = Modifier,
    imageWidth: Dp = 112.dp,
    imageHeight: Dp = 107.dp,
    imageEndPadding: Dp = 19.dp,
    imageBottomPadding: Dp = 22.dp,
    backgroundDecoration: @Composable BoxScope.() -> Unit = {}
) {
    BoxWithConstraints(
        modifier = modifier
            .fillMaxWidth()
            .aspectRatio(315f / 169f)
    ) {
        val scale = maxWidth / 315.dp
        val shape = RoundedCornerShape(10.dp * scale)

        Box(
            modifier = Modifier
                .fillMaxSize()
                .clip(shape)
                .background(Brush.verticalGradient(AppTheme.colors.Gradient))
                .border(1.dp, AppTheme.colors.CardStroke, shape)
        ) {
            backgroundDecoration()

            Image(
                painter = painterResource(imageRes),
                contentDescription = null,
                modifier = Modifier
                    .align(Alignment.BottomEnd)
                    .padding(
                        end = imageEndPadding * scale,
                        bottom = imageBottomPadding * scale
                    )
                    .size(
                        width = imageWidth * scale,
                        height = imageHeight * scale
                    )
            )

            Column(
                modifier = Modifier
                    .width(165.dp * scale)
                    .padding(
                        top = 27.dp * scale,
                        start = 24.dp * scale,
                        bottom = 33.dp * scale
                    ),
                verticalArrangement = Arrangement.spacedBy(10.dp * scale)
            ) {
                Text(
                    text = headingText,
                    style = AppTheme.typography.Caption2_Bold.copy(
                        fontSize = AppTheme.typography.Caption2_Bold.fontSize * scale,
                        lineHeight = 14.sp * scale
                    ),
                    color = AppTheme.colors.White,
                    maxLines = 1,
                    overflow = TextOverflow.Ellipsis
                )
                Text(
                    text = bodyText,
                    style = AppTheme.typography.Caption2_Regular.copy(
                        fontSize = 10.sp * scale,
                        lineHeight = 12.sp * scale,
                        letterSpacing = (-0.3).sp
                    ),
                    color = AppTheme.colors.White,
                    maxLines = 4,
                    overflow = TextOverflow.Ellipsis
                )
            }

            Icon(
                painter = painterResource(R.drawable.forward_arrow),
                contentDescription = null,
                tint = AppTheme.colors.White,
                modifier = Modifier
                    .align(Alignment.BottomStart)
                    .padding(start = 24.dp * scale, bottom = 23.67.dp * scale)
                    .size(width = 14.dp * scale, height = 9.33.dp * scale)
                    .clickable(
                        interactionSource = remember { MutableInteractionSource() },
                        indication = null,
                        role = Role.Button,
                        onClick = {
                            AppLoger.info("AppCard", "Переход по карточке", headingText)
                            onClickArrow()
                        }
                    )
            )
        }
    }
}

@Preview(showBackground = true, widthDp = 375)
@Composable
private fun PreviewAppCard() {
    Box(
        modifier = Modifier
            .fillMaxSize()
            .padding(horizontal = 30.dp),
        contentAlignment = Alignment.Center
    ) {
        AppCard(
            headingText = "Schedule",
            bodyText = "Easily schedule event/games then find like minded players for battle. You up for it?",
            onClickArrow = {},
            imageRes = R.drawable.image_card
        ) {
            Icon(
                painter = painterResource(R.drawable.shadow_image_card),
                tint = AppTheme.colors.GradientFrom,
                contentDescription = null,
                modifier = Modifier
                    .align(Alignment.BottomEnd)
                    .fillMaxWidth(130.85f / 315f)
                    .aspectRatio(130.85f / 14.27f)
                    .offset(x = (-7.15).dp, y = (-16.73).dp)
            )
        }
    }
}