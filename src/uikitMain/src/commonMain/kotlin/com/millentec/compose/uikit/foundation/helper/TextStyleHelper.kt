package com.millentec.compose.uikit.foundation.helper

import androidx.compose.ui.text.TextStyle
import androidx.compose.ui.unit.Dp
import androidx.compose.ui.unit.dp

fun TextStyle.asGlyphSize(): Dp {
    return this.lineHeight.value.dp
}