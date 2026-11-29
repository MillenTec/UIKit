package com.millentec.compose.uikit.theme

import androidx.compose.ui.graphics.Color

data class UIKitThemeComponents(
    val buttonControl: UIKitButtonControlTheme,
    val menu: UIKitMenuTheme,
    val card: UIKitCardTheme,
    val flyout: UIKitFlyoutTheme,
    val materialControl: UIKitMaterialControlTheme
) {
    data class UIKitButtonControlTheme(
        val surface: Color,
        val text: Color,
        val border: Color,
        val surfaceDisabled: Color,
        val textDisabled: Color,
        val borderDisabled: Color
    )

    data class UIKitMenuTheme(
        val surface: Color,
        val text: Color,
        val border: Color,
        val separator: Color,
        val itemSurface: Color,
        val itemBorder: Color,
        val selectedSurface: Color,
        val selectedText: Color,
        val selectedBorder: Color,
        val disabledSurface: Color,
        val disabledText: Color,
        val disabledBorder: Color,
        val disabledSeparator: Color
    )

    data class UIKitCardTheme(
        val surface: Color,
        val header: Color,
        val label: Color,
        val border: Color,
        val disabledSurface: Color,
        val disabledHeader: Color,
        val disabledLabel: Color,
        val disabledBorder: Color
    )

    data class UIKitFlyoutTheme(
        val surface: Color,
        val surfaceModal: Color,
        val border: Color
    )

    data class UIKitMaterialControlTheme(
        val surface: Color,
        val border: Color,
        val label: Color,
        val overlayIndicator: Color
    )
}