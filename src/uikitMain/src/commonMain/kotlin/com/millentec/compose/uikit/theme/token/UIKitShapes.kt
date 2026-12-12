package com.millentec.compose.uikit.theme.token

import androidx.compose.foundation.shape.CutCornerShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.runtime.Composable
import androidx.compose.runtime.Immutable
import androidx.compose.runtime.ReadOnlyComposable
import androidx.compose.runtime.staticCompositionLocalOf
import androidx.compose.ui.geometry.Size
import androidx.compose.ui.graphics.Outline
import androidx.compose.ui.graphics.Shape
import androidx.compose.ui.unit.Density
import androidx.compose.ui.unit.Dp
import androidx.compose.ui.unit.LayoutDirection
import androidx.compose.ui.unit.dp

enum class UIKitCornerType {
    Rounded,
    Cut
}

open class UIKitShape(
    val topStart: Dp,
    val topEnd: Dp,
    val bottomStart: Dp,
    val bottomEnd: Dp,
    val type: UIKitCornerType
): Shape {
    constructor(all: Dp, type: UIKitCornerType): this(all, all, all, all, type)
    
    override fun createOutline(
        size: Size,
        layoutDirection: LayoutDirection,
        density: Density
    ): Outline {
        return when (type) {
            UIKitCornerType.Rounded -> {
                RoundedCornerShape(topStart, topEnd, bottomEnd, bottomStart)
                    .createOutline(size, layoutDirection, density)
            }

            UIKitCornerType.Cut -> {
                CutCornerShape(topStart, topEnd, bottomEnd, bottomStart)
                    .createOutline(size, layoutDirection, density)
            }
        }
    }
}

@Suppress("FunctionName")
fun UIKitCutCornerShape(
    topStart: Dp,
    topEnd: Dp,
    bottomStart: Dp,
    bottomEnd: Dp
) = UIKitShape(topStart, topEnd, bottomStart, bottomEnd, UIKitCornerType.Cut)

@Suppress("FunctionName")
fun UIKitCutCornerShape(
    all: Dp
) = UIKitCutCornerShape(all, all, all, all)

@Suppress("FunctionName")
fun UIKitRoundedCornerShape(
    topStart: Dp,
    topEnd: Dp,
    bottomStart: Dp,
    bottomEnd: Dp
) = UIKitShape(topStart, topEnd, bottomStart, bottomEnd, UIKitCornerType.Rounded)

@Suppress("FunctionName")
fun UIKitRoundedCornerShape(
    all: Dp
) = UIKitRoundedCornerShape(all, all, all, all)

val UIKitCircleShape: UIKitShape = UIKitShape(Dp.Infinity, UIKitCornerType.Rounded)

val UIKitRectangleShape: UIKitShape = UIKitShape(0.dp, UIKitCornerType.Rounded)

@Immutable
data class UIKitShapeTokens(
    val small: UIKitShape = UIKitRoundedCornerShape(4.dp),
    val basic: UIKitShape = UIKitRoundedCornerShape(8.dp),
    val regular: UIKitShape = UIKitRoundedCornerShape(12.dp),
    val card: UIKitShape = UIKitRoundedCornerShape(16.dp),
    val medium: UIKitShape = UIKitRoundedCornerShape(20.dp),
    val large: UIKitShape = UIKitRoundedCornerShape(32.dp)
)

val LocalUIKitShapes = staticCompositionLocalOf { UIKitShapeTokens() }
val UIKitShapes: UIKitShapeTokens
    @Composable @ReadOnlyComposable get() = LocalUIKitShapes.current