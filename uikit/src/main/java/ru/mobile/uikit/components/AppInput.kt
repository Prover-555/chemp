package ru.mobile.uikit.components

import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.text.BasicTextField
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.material3.Icon
import androidx.compose.material3.Text
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.LocalConfiguration
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.input.KeyboardType
import androidx.compose.ui.text.input.PasswordVisualTransformation
import androidx.compose.ui.text.input.VisualTransformation
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import ru.mobile.uikit.R
import ru.mobile.uikit.theme.AppTheme


/**
 * Адаптивное поле ввода текста с нижней линией и поддержкой ввода телефона.
 * Дата создания: 14-12-2026
 * Автор создания: Участник - 4
 *
 * @param value Текущее введённое значение в поле.
 * @param placeHolder Текст-подсказка.
 * @param onValueChanged Событие изменения текста при вводе.
 * @param modifier Модификатор для настройки расположения поля.
 * @param isError Флаг состояния ошибки.
 * @param keyboardOptions Параметры экранной клавиатуры (тип ввода, действия).
 * @param isPhoneNumber Флаг основного поля номера телефона для автоматического подбора ширины.
 */

@Suppress("DEPRECATION")
@Composable
fun AppInput(
    value: String,
    placeHolder: String,
    onValueChanged: (String) -> Unit,
    modifier: Modifier = Modifier,
    isError: Boolean = false,
    keyboardOptions: KeyboardOptions = KeyboardOptions.Default,
    isPhoneNumber: Boolean = false
) {
    val scale = LocalConfiguration.current.screenWidthDp / 375f
    val color = if (isError) AppTheme.colors.Error else AppTheme.colors.Pink
    val style = AppTheme.typography.Caption2_Regular.copy(lineHeight = 18.sp)
    val isPassword = keyboardOptions.keyboardType == KeyboardType.Password
    var passwordVisible by remember { mutableStateOf(false) }

    val width = when {
        isPhoneNumber -> 210.dp * scale
        keyboardOptions.keyboardType == KeyboardType.Phone -> 35.dp * scale
        else -> 263.dp * scale
    }

    BasicTextField(
        value = value,
        onValueChange = onValueChanged,
        modifier = modifier.size(width, 26.dp * scale),
        singleLine = true,
        keyboardOptions = keyboardOptions,
        visualTransformation = if (isPassword && !passwordVisible) {
            PasswordVisualTransformation()
        } else {
            VisualTransformation.None
        },
        textStyle = style.copy(
            color = if (isError) AppTheme.colors.Error
            else AppTheme.colors.Black_Two
        ),
        decorationBox = { innerTextField ->
            Column(
                modifier = Modifier.fillMaxSize(),
                verticalArrangement = Arrangement.Bottom
            ) {
                Row(
                    modifier = Modifier.fillMaxWidth().padding(bottom = 7.dp * scale),
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    Box(
                        modifier = Modifier.weight(1f),
                        contentAlignment = Alignment.CenterStart
                    ) {
                        if (value.isEmpty()) {
                            Text(placeHolder, style = style, color = AppTheme.colors.Black_Two)
                        }
                        innerTextField()
                    }
                    if (isPassword) {
                        Icon(
                            painter = painterResource(R.drawable.eye_icon),
                            contentDescription = null,
                            tint = AppTheme.colors.Black_Two,
                            modifier = Modifier
                                .size(16.dp * scale)
                                .clickable { passwordVisible = !passwordVisible }
                        )
                    }
                }
                Box(Modifier.fillMaxWidth().height(1.dp * scale).background(color))
            }
        }
    )
}

@Preview(showBackground = true, widthDp = 375)
@Composable
private fun PreviewAppInput() {
    AppTheme {
        Column(Modifier.padding(24.dp), verticalArrangement = Arrangement.spacedBy(24.dp)) {
            // 1. Обычное поле (263.dp * scale)
            AppInput(value = "", placeHolder = "Full Name", onValueChanged = {})

            // 2. Строка телефона (56.dp + 16.dp + 191.dp = 263.dp * scale)
            Row(horizontalArrangement = Arrangement.spacedBy(18.dp)) {
                AppInput(
                    value = "+234",
                    placeHolder = "+1",
                    onValueChanged = {},
                    keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Phone)
                )
                AppInput(
                    value = "",
                    placeHolder = "Your Phone",
                    onValueChanged = {},
                    keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Phone),
                    isPhoneNumber = true
                )
            }

            // 3. Поле пароля со скрытием символов и иконкой глаза
            AppInput(
                value = "password123",
                placeHolder = "Password",
                onValueChanged = {},
                keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Password)
            )
        }
    }
}

