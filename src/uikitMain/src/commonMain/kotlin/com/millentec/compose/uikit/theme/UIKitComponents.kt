package com.millentec.compose.uikit.theme

import androidx.compose.runtime.Immutable
import androidx.compose.ui.graphics.Color

@Immutable
data class UIKitThemeComponents(
    val buttonControl: UIKitButtonControlTheme,
    val toggle: UIKitToggleTheme,
    val menu: UIKitMenuTheme,
    val card: UIKitCardTheme,
    val flyout: UIKitFlyoutTheme,
    val materialControl: UIKitMaterialControlTheme
) {
    @Immutable
    data class UIKitButtonControlTheme(
        val surface: Color,
        val text: Color,
        val border: Color,
        val surfaceDisabled: Color,
        val textDisabled: Color,
        val borderDisabled: Color
    )

    @Immutable
    data class UIKitToggleTheme(
        val surface: Color,
        val thumb: Color,
        val border: Color,
        val surfaceChecked: Color,
        val thumbChecked: Color,
        val borderChecked: Color,
        val surfaceDisabled: Color,
        val thumbDisabled: Color,
        val borderDisabled: Color,
        val surfaceCheckedDisabled: Color,
        val thumbCheckedDisabled: Color,
        val borderCheckedDisabled: Color
    )

    @Immutable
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

    @Immutable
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

    @Immutable
    data class UIKitFlyoutTheme(
        val surface: Color,
        val border: Color
    )

    @Immutable
    data class UIKitMaterialControlTheme(
        val surface: Color,
        val border: Color,
        val label: Color,
        val overlayIndicator: Color
    )
}