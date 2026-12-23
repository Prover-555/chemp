package ru.mobile.uikit.components

import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.LocalConfiguration
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import ru.mobile.uikit.R
import ru.mobile.uikit.common.AppLoger
import ru.mobile.uikit.theme.AppTheme
import java.time.LocalDate
import java.time.format.DateTimeFormatter
import java.util.Locale

private val DateFormatter = DateTimeFormatter.ofPattern("EEE, MMM d,yyyy", Locale.ENGLISH)
private fun LocalDate.formatSelect() = format(DateFormatter).uppercase(Locale.ENGLISH)

/**
 * Селектор выбора даты с автоматическим форматированием в вид "MON, NOV 4, 2019" и выпадающим списком.
 * Дата создания: 15-12-2026
 * Автор создания: Участник - 4
 *
 * @param selectedDate Выбранная дата.
 * @param items Список дат для выбора в выпадающем меню.
 * @param onSelect Обработчик выбора даты из списка.
 * @param expanded Флаг открытия выпадающего меню.
 * @param onExpandedChange Событие изменения состояния открытия меню.
 * @param modifier Модификатор для настройки расположения селектора извне.
 * @param label Верхний заголовок-подпись селектора (по умолчанию "FROM").
 */
@Composable
fun AppSelect(
    selectedDate: LocalDate,
    items: List<LocalDate>,
    onSelect: (LocalDate) -> Unit,
    expanded: Boolean,
    onExpandedChange: (Boolean) -> Unit,
    modifier: Modifier = Modifier,
    label: String = "FROM"
) {
    val scale = LocalConfiguration.current.screenWidthDp / 375f
    val valueStyle = AppTheme.typography.Caption2_Regular.copy(
        fontSize = 12.sp * scale,
        lineHeight = 18.sp * scale
    )

    Box(modifier = modifier) {
        Column(
            modifier = Modifier
                .widthIn(min = 147.dp * scale)
                .clickable {
                    AppLoger.info("AppSelect", "Открытие списка", label)
                    onExpandedChange(true)
                },
            verticalArrangement = Arrangement.spacedBy(10.dp * scale)
        ) {
            Text(
                label,
                style = AppTheme.typography.Caption2_Regular.copy(
                    fontSize = 8.sp * scale,
                    lineHeight = 12.sp * scale
                ),
                color = AppTheme.colors.Pink
            )
            Row(
                verticalAlignment = Alignment.CenterVertically,
                horizontalArrangement = Arrangement.spacedBy(16.dp * scale)
            ) {
                Text(
                    selectedDate.formatSelect(),
                    style = valueStyle,
                    color = AppTheme.colors.Black_Two
                )
                Icon(
                    painterResource(R.drawable.dropdown_icon),
                    null,
                    tint = AppTheme.colors.Pink,
                    modifier = Modifier.size(8.dp * scale)
                )
            }
        }

        DropdownMenu(expanded = expanded, onDismissRequest = { onExpandedChange(false) }) {
            items.forEach { date ->
                DropdownMenuItem(
                    text = {
                        Text(
                            date.formatSelect(),
                            style = valueStyle,
                            color = AppTheme.colors.Black_Two
                        )
                    },
                    onClick = {
                        AppLoger.info("AppSelect", "Выбор даты", date.formatSelect())
                        onSelect(date)
                        onExpandedChange(false)
                    }
                )
            }
        }
    }
}

@Preview(showBackground = true)
@Composable
private fun PreviewSelect() {
    val items = List(3) { LocalDate.now().plusDays(it.toLong()) }
    var selected by remember { mutableStateOf(items.first()) }
    var expanded by remember { mutableStateOf(false) }

    Box(Modifier.fillMaxSize(), contentAlignment = Alignment.Center) {
        AppSelect(selected, items, { selected = it }, expanded, { expanded = it })
    }
}