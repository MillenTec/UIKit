package com.millentec.compose.uikit.theme

import androidx.annotation.FloatRange
import androidx.compose.runtime.Composable
import androidx.compose.runtime.Immutable
import androidx.compose.runtime.ReadOnlyComposable
import androidx.compose.ui.graphics.Color
import com.millentec.compose.uikit.foundation.graphics.mixOf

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
        @FloatRange(from = 0.0, to = 1.0) private val secondaryProp: Float = 0.72f,
        @FloatRange(from = 0.0, to = 1.0) private val tertiaryProp: Float = 0.48f,
        @FloatRange(from = 0.0, to = 1.0) private val fourthProp: Float = 0.14f
    ) {
        val secondary: Color
            @Composable @ReadOnlyComposable get() = when(val surface = LocalUIKitBackSurface.current) {
                is UIKitBackSurfaceType.Material -> primary.copy(alpha = secondaryProp)
                is UIKitBackSurfaceType.Solid -> surface.color.mixOf(primary, secondaryProp)
            }
        val tertiary: Color
            @Composable @ReadOnlyComposable get() = when(val surface = LocalUIKitBackSurface.current) {
                is UIKitBackSurfaceType.Material -> primary.copy(alpha = tertiaryProp)
                is UIKitBackSurfaceType.Solid -> surface.color.mixOf(primary, tertiaryProp)
            }
        val fourth: Color
            @Composable @ReadOnlyComposable get() = when(val surface = LocalUIKitBackSurface.current) {
                is UIKitBackSurfaceType.Material -> primary.copy(alpha = fourthProp)
                is UIKitBackSurfaceType.Solid -> surface.color.mixOf(primary, fourthProp)
            }
    }

    @Immutable
    data class UIKitSemanticsTheme(
        val accent: UIKitMultiColorSchema,
        val positive: UIKitMultiColorSchema,
        val warning: UIKitMultiColorSchema,
        val negative: UIKitMultiColorSchema
    )

    @Immutable
    data class UIKitBasicColorsTheme(
        val white: UIKitMultiColorSchema,
        val black: UIKitMultiColorSchema,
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
