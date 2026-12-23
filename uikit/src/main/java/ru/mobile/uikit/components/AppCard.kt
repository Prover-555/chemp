package ru.mobile.uikit.components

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
import androidx.compose.ui.platform.LocalLayoutDirection
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.semantics.Role
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.Dp
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.em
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
 * @param modifier Модификатор для настройки расположения карточки извне.
 * @param contentPadding Отступы для общей колонки текста и стрелки перехода (при ширине карточки 315.dp).
 * @param imagePadding Отступы для иллюстрации (при ширине карточки 315.dp).
 * @param bodyWidth Базовая ширина текста описания (при ширине карточки 315.dp).
 * @param backgroundDecoration Дополнительный слот для фоновых декоративных элементов (например, тени).
 * @param imageContent Слот для внешней иллюстрации (рисуется под текстом).
 */
@Composable
fun AppCard(
    headingText: String,
    bodyText: String,
    onClickArrow: () -> Unit,
    modifier: Modifier = Modifier,
    contentPadding: PaddingValues = PaddingValues(start = 24.dp, top = 30.dp, bottom = 23.67.dp),
    imagePadding: PaddingValues = PaddingValues(end = 22.dp, bottom = 19.dp),
    bodyWidth: Dp = 165.dp,
    backgroundDecoration: @Composable BoxScope.() -> Unit = {},
    imageContent: @Composable BoxScope.(scale: Float) -> Unit = {}
) {
    val dir = LocalLayoutDirection.current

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

            Box(
                modifier = Modifier
                    .fillMaxSize()
                    .padding(
                        start = imagePadding.calculateStartPadding(dir) * scale,
                        top = imagePadding.calculateTopPadding() * scale,
                        end = imagePadding.calculateEndPadding(dir) * scale,
                        bottom = imagePadding.calculateBottomPadding() * scale
                    )
            ) {
                imageContent(scale)
            }

            Column(
                modifier = Modifier
                    .fillMaxHeight()
                    .padding(
                        start = contentPadding.calculateStartPadding(dir) * scale,
                        top = contentPadding.calculateTopPadding() * scale,
                        end = contentPadding.calculateEndPadding(dir) * scale,
                        bottom = contentPadding.calculateBottomPadding() * scale
                    ),
                verticalArrangement = Arrangement.SpaceBetween
            ) {
                Column(verticalArrangement = Arrangement.spacedBy(10.dp * scale)) {
                    Text(
                        text = headingText,
                        style = AppTheme.typography.Caption2_Bold.copy(
                            fontSize = AppTheme.typography.Caption2_Bold.fontSize * scale,
                            lineHeight = 18.sp * scale,
                            letterSpacing = (-0.03).em
                        ),
                        color = AppTheme.colors.White,
                        maxLines = 1,
                        overflow = TextOverflow.Ellipsis
                    )
                    Text(
                        text = bodyText,
                        style = AppTheme.typography.Caption2_Regular.copy(
                            fontSize = 10.sp * scale,
                            lineHeight = 15.sp * scale,
                            letterSpacing = (-0.03).sp
                        ),
                        color = AppTheme.colors.White,
                        maxLines = 4,
                        overflow = TextOverflow.Ellipsis,
                        modifier = Modifier.width(bodyWidth * scale)
                    )
                }

                Icon(
                    painter = painterResource(R.drawable.forward_arrow),
                    contentDescription = null,
                    tint = AppTheme.colors.White,
                    modifier = Modifier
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
}

@Preview(showBackground = true, widthDp = 605)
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
            backgroundDecoration = {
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
            },
            imageContent = { scale ->
                Image(
                    painter = painterResource(R.drawable.image_card),
                    contentDescription = null,
                    modifier = Modifier
                        .align(Alignment.BottomEnd)
                        .size(width = 112.dp * scale, height = 107.dp * scale)
                )
            }
        )
    }
}
