package ru.mobile.uikit.theme

import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color

/** Палитра приложения.
 * Дата создания: 04-11-2026
 * Участник - 4
 */
object AppColors{
    val GradientStart = Color(0xFFFF6480)
    val GradientEnd = Color(0xFFF22E63)
    val ContainerGradient = Brush.linearGradient(listOf(GradientStart, GradientEnd))

    // Акцентный розовый: подчёркивание поля, чекбокс, иконки, подписи
    val Accent = Color(0xFFFA5075)
    val AccentInactive = Accent.copy(alpha = 0.35f)   // неактивные точки пагинации

    val TextPrimary = Color(0xFF030303)
    val OnGradient = Color(0xFFFFFFFF)                // текст и иконки на градиенте
    val Background = Color(0xFFFFFFFF)
}

