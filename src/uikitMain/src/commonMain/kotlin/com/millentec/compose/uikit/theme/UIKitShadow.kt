package com.millentec.compose.uikit.theme

import androidx.annotation.FloatRange
import androidx.compose.runtime.Immutable
import androidx.compose.ui.graphics.BlendMode
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.shadow.Shadow
import androidx.compose.ui.unit.Dp
import androidx.compose.ui.unit.DpOffset

@Immutable
data class UIKitShadowSchema(
    val radius: Dp,
    val spread: Dp,
    val offset: DpOffset,
    val color: Color,
    @FloatRange(from = 0.0, to = 1.0) val alpha: Float,
    val blendMode: BlendMode
) {
    val value: Shadow
        get() = Shadow(
            radius = radius,
            color = color,
            spread = spread,
            offset = offset,
            alpha = alpha,
            blendMode = blendMode
        )
}

@Immutable
data class UIKitThemeElevation(
    val shadowL0: List<UIKitShadowSchema>,
    val shadowL1: List<UIKitShadowSchema>,
    val shadowL2: List<UIKitShadowSchema>,
    val shadowL3: List<UIKitShadowSchema>,
    val shadowL4: List<UIKitShadowSchema>
)