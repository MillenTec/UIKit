package com.millentec.compose.uikit.theme.token

import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.runtime.Composable
import androidx.compose.runtime.Immutable
import androidx.compose.runtime.ReadOnlyComposable
import androidx.compose.runtime.staticCompositionLocalOf
import androidx.compose.ui.graphics.RectangleShape
import androidx.compose.ui.graphics.Shape
import androidx.compose.ui.unit.dp

@Immutable
data class UIKitShapeTokens(
    val none: Shape = RectangleShape,
    val small: Shape = RoundedCornerShape(4.dp),
    val basic: Shape = RoundedCornerShape(8.dp),
    val regular: Shape = RoundedCornerShape(12.dp),
    val card: Shape = RoundedCornerShape(16.dp),
    val medium: Shape = RoundedCornerShape(20.dp),
    val large: Shape = RoundedCornerShape(32.dp),
)

val LocalUIKitShapes = staticCompositionLocalOf { UIKitShapeTokens() }
val UIKitShapes: UIKitShapeTokens
    @Composable @ReadOnlyComposable get() = LocalUIKitShapes.current