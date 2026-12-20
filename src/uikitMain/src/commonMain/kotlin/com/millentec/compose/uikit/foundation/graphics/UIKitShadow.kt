package com.millentec.compose.uikit.foundation.graphics

import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.dropShadow
import com.millentec.compose.uikit.theme.UIKitShadowSchema
import com.millentec.compose.uikit.theme.token.UIKitShape

fun Modifier.shadowUIKit(
    shape: UIKitShape,
    shadow: List<UIKitShadowSchema>
): Modifier {
    shadow.forEach {
        this.dropShadow(shape, it.value)
    }

    return this
}

fun Modifier.shadowUIKit(
    shape: UIKitShape,
    shadow: UIKitShadowSchema
): Modifier {
    return this.shadowUIKit(shape, listOf(shadow))
}