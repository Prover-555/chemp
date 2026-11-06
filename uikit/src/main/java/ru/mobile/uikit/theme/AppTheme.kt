package ru.mobile.uikit.theme

import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Surface
import androidx.compose.material3.lightColorScheme
import androidx.compose.material3.Typography
import androidx.compose.runtime.Composable

/**
 * Тема приложения: подключает палитру и типографику ко всем компонентам.
 * Дата создания: 03-11-2026
 * Участник - 4
 */
@Composable
fun AppTheme(content: @Composable () -> Unit) {
    val colors = lightColorScheme(
        primary = AppColors.Accent,           // Используем Accent как основной цвет (кнопки, активные элементы)
        onPrimary = AppColors.White,          // Текст на кнопках будет белым
        background = AppColors.White,          // Светлый фон экрана
        surface = AppColors.White,             // Фон карточек и контейнеров
        onBackground = AppColors.Black,        // Основной цвет текста на экране
        onSurface = AppColors.Black,           // Текст внутри карточек
        error = AppColors.Error,               // Цвет для ошибок (автоматически применится к TextField)
        outline = AppColors.InputStroke        // Цвет для границ
    )

    val typography = Typography(
        bodyLarge = AppTypography.Text_Regular,
        titleLarge = AppTypography.Title1_Semibold
    )

    MaterialTheme(
        colorScheme = colors,
        typography = typography
    ) {
        // Задаем базовый фон для всего приложения, используя цвета из схемы
        Surface(
            color = MaterialTheme.colorScheme.background,
            content = content
        )
    }
}