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
import androidx.compose.ui.unit.Dp
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import ru.mobile.uikit.R
import ru.mobile.uikit.theme.AppTheme

/**
 * Адаптивное поле ввода текста с нижней линией.
 * Дата создания: 22-12-2026
 * Автор создания: Участник - 4
 */
@Suppress("DEPRECATION")
@Composable
fun AppInput(
    value: String,
    placeHolder: String,
    onValueChanged: (String) -> Unit,
    modifier: Modifier = Modifier,
    inputWidth: Dp = 263.dp,
    isError: Boolean = false,
    keyboardOptions: KeyboardOptions = KeyboardOptions.Default,
    isDropdown: Boolean = false,
    onDropdownClick: (() -> Unit)? = null
) {
    val scale = LocalConfiguration.current.screenWidthDp / 375f
    val color = if (isError) AppTheme.colors.Error else AppTheme.colors.Pink
    val style = AppTheme.typography.Caption2_Regular.copy(
        fontSize = 12.sp * scale,
        lineHeight = 18.sp * scale
    )
    val isPassword = keyboardOptions.keyboardType == KeyboardType.Password
    var passwordVisible by remember { mutableStateOf(false) }

    BasicTextField(
        value = value,
        onValueChange = onValueChanged,
        readOnly = isDropdown,
        modifier = modifier
            .size(inputWidth * scale, 26.dp * scale)
            .let { if (isDropdown && onDropdownClick != null) it.clickable(onClick = onDropdownClick) else it },
        singleLine = true,
        keyboardOptions = keyboardOptions,
        visualTransformation = if (isPassword && !passwordVisible) {
            PasswordVisualTransformation()
        } else {
            VisualTransformation.None
        },
        textStyle = style.copy(
            color = if (isError) AppTheme.colors.Error else AppTheme.colors.Black_Two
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
                    when {
                        isPassword -> Icon(
                            painter = painterResource(R.drawable.eye_icon),
                            contentDescription = null,
                            tint = AppTheme.colors.Black_Two,
                            modifier = Modifier
                                .padding(end = 6.dp)
                                .size(12.dp * scale)
                                .clickable { passwordVisible = !passwordVisible }
                        )
                        isDropdown -> Icon(
                            painter = painterResource(R.drawable.dropdown_icon),
                            contentDescription = null,
                            tint = AppTheme.colors.Pink,
                            modifier = Modifier
                                .padding(end = 6.dp)
                                .size(8.dp * scale)
                                .clickable { onDropdownClick?.invoke() }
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
            AppInput(value = "", placeHolder = "Full Name", onValueChanged = {})
            Row(horizontalArrangement = Arrangement.spacedBy(18.dp)) {
                AppInput(value = "+234", placeHolder = "+1", onValueChanged = {}, inputWidth = 35.dp)
                AppInput(value = "", placeHolder = "Your Phone", onValueChanged = {}, inputWidth = 210.dp)
            }
            AppInput(
                value = "password123",
                placeHolder = "Password",
                onValueChanged = {},
                keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Password)
            )
            AppInput(
                value = "",
                placeHolder = "Category",
                onValueChanged = {},
                isDropdown = true,
                onDropdownClick = {}
            )
        }
    }
}
