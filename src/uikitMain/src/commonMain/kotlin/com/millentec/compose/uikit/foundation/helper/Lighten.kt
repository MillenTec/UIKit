package com.millentec.compose.uikit.foundation.helper

import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.drawWithCache
import androidx.compose.ui.graphics.*
import androidx.compose.ui.platform.LocalDensity
import androidx.compose.ui.platform.LocalLayoutDirection

@Composable
fun Modifier.lighten(
    degree: Float,
    shape: UIKitShape = RectangleShape,
): Modifier {
    val layoutDirection = LocalLayoutDirection.current
    val density = LocalDensity.current

    return this.drawWithCache {
        val outline = shape.createOutline(
            size = size,
            layoutDirection = layoutDirection,
            density = density
        )

        onDrawWithContent {
            drawContent()
            drawOutline(
                outline = outline,
                color = Color.White.copy(degree),
                blendMode = BlendMode.Lighten
            )
        }
    }
}