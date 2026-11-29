package com.millentec.compose.uikit.theme

import androidx.compose.runtime.Immutable
import androidx.compose.ui.graphics.Color

@Immutable
data class UIKitThemeColors(
    val surface: UIKitSurfaceTheme,
    val text: UIKitTextTheme,
    val stroke: UIKitStrokeTheme,
    val semantics: UIKitSemanticsTheme,
    val basicColors: UIKitBasicColorsTheme,
) {
    @Immutable
    data class UIKitSurfaceTheme(
        val background: Color,
        val surfaceModal: Color,
        val surface: Color,
        val elevated: Color,
        val overlay: Color,
        val top: Color,
        val disabled: Color
    )

    @Immutable
    data class UIKitTextTheme(
        val primary: Color,
        val secondary: Color,
        val tertiary: Color,
        val fourth: Color,
        val disabled: Color,
        val reversed: Color
    )

    @Immutable
    data class UIKitStrokeTheme(
        val primary: Color,
        val light: Color,
        val thick: Color,
        val disabled: Color
    )

    @Immutable
    data class UIKitMultiColorSchema(
        val primary: Color,
        val secondary: Color,
        val tertiary: Color,
        val fourth: Color
    )

    @Immutable
    data class UIKitSemanticsTheme(
        val accent: UIKitMultiColorSchema,
        val positive: UIKitMultiColorSchema,
        val warning: UIKitMultiColorSchema,
        val negative: UIKitMultiColorSchema
    )

    @Immutable
    data class UIKitBasicColorsTheme(
        val white: Color,
        val black: Color,
        val blue: UIKitMultiColorSchema,
        val green: UIKitMultiColorSchema,
        val yellow: UIKitMultiColorSchema,
        val red: UIKitMultiColorSchema,
        val mint: UIKitMultiColorSchema,
        val teal: UIKitMultiColorSchema,
        val cyan: UIKitMultiColorSchema,
        val indigo: UIKitMultiColorSchema,
        val purple: UIKitMultiColorSchema,
        val pink: UIKitMultiColorSchema,
        val brown: UIKitMultiColorSchema,
        val orange: UIKitMultiColorSchema,
    )
}
