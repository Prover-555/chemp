package ru.mobile.uikit.theme

import android.R
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Surface
import androidx.compose.material3.lightColorScheme
import androidx.compose.material3.Typography
import androidx.compose.runtime.Composable
import androidx.compose.runtime.CompositionLocalProvider
import androidx.compose.runtime.Immutable
import androidx.compose.runtime.ReadOnlyComposable
import androidx.compose.runtime.staticCompositionLocalOf
import androidx.compose.ui.graphics.Color

@Immutable
data class AppColors internal constructor(
    val Accent: Color,
    val Accent_inactive: Color,
    val Black: Color,
    val White: Color,
    val Error: Color,
    val Success: Color,
    val InputBg: Color,
    val InputStroke: Color,
    val InputIcon: Color,
    val PlaceHolder: Color,
    val Description: Color,
    val CardStroke: Color,
    val GradientFrom: Color,
    val GradientTo: Color,
    val Gradient: List<Color> = listOf(GradientFrom, GradientTo),
    val Pink: Color,
    val Black_Two: Color,
    val Pink_inactive: Color = Pink.copy(alpha = 0.35f),
    val Yellow: Color,
    val Silver: Color,
    val BrightGreen: Color,
    val Green: Color,
    val Gray: Color,
    val LightGray: Color,
    val Coral: Color,
    val DarkSlate: Color,
    val LightBlue: Color,
    val Blue: Color,
    val MediumGray: Color
)

private val MainColors = AppColors(
    Accent = Color(0xFF2074F2),
    Accent_inactive = Color(0xFFC5D2FF),
    Black = Color(0xFF2D2C2C),
    White = Color(0xFFF7F7F7),
    Error = Color(0xFFFF4646),
    Success = Color(0xFF00B412),
    InputBg = Color(0xFFF7F7FA),
    InputStroke = Color(0xFFE6E6E6),
    InputIcon = Color(0xFFBFC7D1),
    PlaceHolder = Color(0xFF98989A),
    Description = Color(0xFF8787A1),
    CardStroke = Color(0xFFF2F2F2),
    GradientFrom = Color(0xFFFF6480),
    GradientTo = Color(0xFFF22E63),
    Pink = Color(0xFFFA5075),
    Black_Two = Color(0xFF030303),
    Yellow = Color(0xFFF4C73E),
    Silver = Color(0xFFB7B7B7),
    BrightGreen = Color(0xFF19D819),
    Green = Color(0xFF08F403),
    Gray = Color(0xFF8E8E93),
    LightGray = Color(0xFFEAEAEA),
    Coral = Color(0xFFFF6978),
    DarkSlate = Color(0xFF1D2125),
    LightBlue = Color(0xFFD2EFFF),
    Blue = Color(0xFF5FB1DF),
    MediumGray = Color(0xFFBDBDBD)
)

private val LocalAppColors = staticCompositionLocalOf { MainColors }
/**
 * Тема приложения: подключает палитру и типографику ко всем компонентам.
 * Дата создания: 03-11-2026
 * Участник - 4
 */
@Composable
fun AppTheme(
    colors: AppColors = MainColors,
    typography: AppTypography = AppTypography(),
    content: @Composable () -> Unit
) {
    CompositionLocalProvider(
        LocalAppColors provides colors,
        LocalAppTypography provides typography,
        content = content
    )
}

object AppTheme {
    val colors: AppColors
        @Composable
        @ReadOnlyComposable
        get() = LocalAppColors.current

    val typography: AppTypography
        @Composable
        @ReadOnlyComposable
        get() = LocalAppTypography.current
}