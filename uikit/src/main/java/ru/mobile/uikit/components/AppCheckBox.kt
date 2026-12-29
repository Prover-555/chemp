package ru.mobile.uikit.components

import androidx.compose.foundation.clickable
import androidx.compose.foundation.interaction.MutableInteractionSource
import androidx.compose.foundation.layout.*
import androidx.compose.material3.Icon
import androidx.compose.runtime.Composable
import androidx.compose.runtime.remember
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.LocalConfiguration
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.semantics.Role
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.Dp
import androidx.compose.ui.unit.dp
import ru.mobile.uikit.R
import ru.mobile.uikit.common.AppLoger
import ru.mobile.uikit.theme.AppTheme

/**
 * Чекбокс (флажок).
 * Дата создания: 07-12-2026
 * Автор создания: Участник - 4
 * @param checked Текущее состояние чекбокса (true — выбран, false — не выбран).
 * @param onCheckedChange Событие, вызываемое при нажатии.
 * @param modifier Модификатор для настройки расположения и отступов.
 * @param size Размер стороны чекбокса (по умолчанию 14.dp с учётом масштаба экрана).
 */
@Composable
fun AppCheckBox(
    checked: Boolean,
    onCheckedChange: (Boolean) -> Unit,
    modifier: Modifier = Modifier,
    size: Dp = 14.dp * (LocalConfiguration.current.screenWidthDp / 375f)
) {
    Box(
        modifier = modifier
            .size(size)
            .clickable(
                interactionSource = remember { MutableInteractionSource() },
                indication = null,
                role = Role.Checkbox,
                onClick = {
                    val next = !checked
                    AppLoger.info("AppCheckBox", "Переключение", "checked=$next")
                    onCheckedChange(next)
                }
            ),
        contentAlignment = Alignment.Center
    ) {
        Icon(
            painter = painterResource(R.drawable.container_checkbox_icon),
            contentDescription = null,
            tint = AppTheme.colors.GradientFrom,
            modifier = Modifier.fillMaxSize()
        )
        if (checked) {
            Icon(
                painter = painterResource(R.drawable.checkmark_icon),
                contentDescription = null,
                tint = AppTheme.colors.Pink,
                modifier = Modifier
                    .padding(bottom = size * (1f / 14f))
                    .size(size * 0.5f, size * (5f / 14f))
            )
        }
    }
}

@Preview(showBackground = true, widthDp = 375)
@Composable
private fun PreviewCheckBox() {
    Box(Modifier.fillMaxSize(), contentAlignment = Alignment.Center) {
        Row(horizontalArrangement = Arrangement.spacedBy(10.dp)) {
            AppCheckBox(checked = true, onCheckedChange = {})
            AppCheckBox(checked = false, onCheckedChange = {})
            AppCheckBox(checked = true, onCheckedChange = {}, size = 10.dp)
        }
    }
}