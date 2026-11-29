package com.millentec.compose.uikit.foundation.graphics

import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.dropShadow
import androidx.compose.ui.graphics.Shape
import com.millentec.compose.uikit.theme.UIKitShadowSchema

fun Modifier.shadowUIKit(
    shape: Shape,
    shadow: List<UIKitShadowSchema>
): Modifier {
    shadow.forEach {
        this.dropShadow(shape, it.value)
    }

    return this
}

fun Modifier.shadowUIKit(
    shape: Shape,
    shadow: UIKitShadowSchema
): Modifier {
    return this.shadowUIKit(shape, listOf(shadow))
}