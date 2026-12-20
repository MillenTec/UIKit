package com.millentec.compose.uikit.foundation.helper

import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.drawWithCache
import androidx.compose.ui.graphics.BlendMode
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.drawOutline
import androidx.compose.ui.platform.LocalDensity
import androidx.compose.ui.platform.LocalLayoutDirection
import com.millentec.compose.uikit.theme.token.UIKitRectangleShape
import com.millentec.compose.uikit.theme.token.UIKitShape

@Composable
fun Modifier.lighten(
    degree: Float,
    shape: UIKitShape = UIKitRectangleShape,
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