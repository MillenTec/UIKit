package com.millentec.compose.uikit.theme

import androidx.compose.runtime.Immutable
import androidx.compose.ui.graphics.Color

@Immutable
data class UIKitThemeSystem(
    val controlSurfaceColor: Color,
    val controlTextColor: Color,
    val controlBorderColor: Color,

    val controlAccentColor: Color,
    val controlAccentTextColor: Color,
    val controlAccentBorderColor: Color,

    val controlDisabledColor: Color,
    val controlDisabledTextColor: Color,
    val controlDisabledBorderColor: Color,

    val controlSelectedColor: Color,
    val controlSelectedTextColor: Color,
    val controlSelectedBorderColor: Color,

    val gridColor: Color,
    val separatorColor: Color,

    val labelColor: Color,
    val headerTextColor: Color,
    val secondaryLabelColor: Color,
    val tertiaryLabelColor: Color,
    val fourthLabelColor: Color,
    val placeholderTextColor: Color,
    val linkTextColor: Color,

    val selectedTextBackgroundColor: Color,
    val cursorColor: Color,

    val indicationOverlay: Color,
    val hoverOverlay: Color,
    val pressOverlay: Color,
)