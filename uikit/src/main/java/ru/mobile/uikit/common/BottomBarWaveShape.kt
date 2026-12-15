package ru.mobile.uikit.common

import androidx.compose.ui.geometry.Size
import androidx.compose.ui.graphics.Outline
import androidx.compose.ui.graphics.Path
import androidx.compose.ui.graphics.Shape
import androidx.compose.ui.unit.Density
import androidx.compose.ui.unit.LayoutDirection

internal class BottomBarWaveShape : Shape {

    override fun createOutline(
        size: Size,
        layoutDirection: LayoutDirection,
        density: Density
    ): Outline {

        val x = size.width / 375f
        val y = size.height / 109f

        val path = Path().apply {

            moveTo(187.558f * x, 0f)

            cubicTo(
                194.082f * x, 0f,
                203.453f * x, 3.174f * y,
                210.105f * x, 8.064f * y
            )

            cubicTo(
                216.758f * x, 12.955f * y,
                230.813f * x, 28f * y,
                264f * x, 28f * y
            )

            lineTo(size.width, 28f * y)
            lineTo(size.width, size.height)
            lineTo(0f, size.height)
            lineTo(0f, 28f * y)
            lineTo(111.556f * x, 28f * y)

            cubicTo(
                144.042f * x, 27.838f * y,
                156.81f * x, 13.516f * y,
                165.088f * x, 8.064f * y
            )

            cubicTo(
                173.413f * x, 2.582f * y,
                181.034f * x, 0f,
                187.558f * x, 0f
            )

            close()
        }

        return Outline.Generic(path)
    }
}