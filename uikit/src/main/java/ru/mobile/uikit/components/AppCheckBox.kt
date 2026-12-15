package ru.mobile.uikit.components

import androidx.annotation.DrawableRes
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.size
import androidx.compose.material3.Icon
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import ru.mobile.uikit.R
import ru.mobile.uikit.theme.AppTheme

private val SizeCheckBox = 14.dp

private class CheckBoxIcons {
    @Composable
    private fun BaseIcon(
        @DrawableRes iconRes: Int,
        tint: Color
    ) {
        Icon(
            painter = painterResource(iconRes),
            contentDescription = null,
            tint = tint
        )
    }
    @Composable
    fun Container() {
        BaseIcon(
            iconRes = R.drawable.container_checkbox_icon,
            tint = AppTheme.colors.GradientFrom
        )
    }
    @Composable
    fun Checkmark() {
        BaseIcon(
            iconRes = R.drawable.checkmark_icon,
            tint = AppTheme.colors.Pink
        )
    }
}

/**
 * Чекбокс (флажок).
 * Дата создания: 07-12-2026
 * Автор создания: Участник - 4
 *
 * @param checked Текущее состояние чекбокса (true — выбран, false — не выбран).
 * @param onCheckedChange Событие, вызываемое при нажатии.
 * @param modifier Модификатор для настройки расположения и отступов.
 */
@Composable
fun AppCheckBox(
    checked: Boolean,
    onCheckedChange: (Boolean) -> Unit,
    modifier: Modifier = Modifier
) {
    val icons = CheckBoxIcons()

    Box(
        modifier = modifier
            .size(SizeCheckBox)
            .clickable { onCheckedChange(!checked) },
        contentAlignment = Alignment.Center
    ) {
        icons.Container()
        if (checked) {
            icons.Checkmark()
        }
    }
}

@Preview(showBackground = true)
@Composable
fun PreviewCheckBox() {
    Box(
        modifier = Modifier.fillMaxSize(),
        contentAlignment = Alignment.Center
    ) {
        Row(horizontalArrangement = Arrangement.spacedBy(10.dp)) {
            AppCheckBox(checked = true, onCheckedChange = {})
            AppCheckBox(checked = false, onCheckedChange = {})
        }
    }
}
