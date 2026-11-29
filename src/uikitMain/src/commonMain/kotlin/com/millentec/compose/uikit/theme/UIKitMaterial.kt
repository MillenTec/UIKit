package com.millentec.compose.uikit.theme

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.unit.Dp

data class UIKitAcrylicMaterial(
    val blurRadius: Dp,
    val tint: Color,
    val alpha: Float
)

data class UIKitThemeMaterial(
    val ultraThin: UIKitAcrylicMaterial,
    val thin: UIKitAcrylicMaterial,
    val regular: UIKitAcrylicMaterial,
    val thick: UIKitAcrylicMaterial,

    val surfaceOverlay: UIKitThemeColors.UIKitSurfaceTheme,
    val textOverlay: UIKitThemeColors.UIKitTextTheme,
    val strokeOverlay: UIKitThemeColors.UIKitStrokeTheme,
)