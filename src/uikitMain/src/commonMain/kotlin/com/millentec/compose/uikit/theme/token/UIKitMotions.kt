package com.millentec.compose.uikit.theme.token

import androidx.compose.runtime.Composable
import androidx.compose.runtime.Immutable
import androidx.compose.runtime.ReadOnlyComposable
import androidx.compose.runtime.staticCompositionLocalOf

@Immutable
data class UIKitMotionTokens(
    val regularSpringDampingRatio: Float = 0.7f,
    val regularSpringStiffness: Float = 240f,

    val transformMomentary: Int = 50,
    val transformFast: Int = 100,
    val transformRegular: Int = 200,
    val transformMedium: Int = 300,
    val transformSlow: Int = 500,

    val motionMomentary: Int = 100,
    val motionFast: Int = 300,
    val motionRegular: Int = 400,
    val motionMedium: Int = 600,
    val motionSlow: Int = 800,
)

val LocalUIKitMotions = staticCompositionLocalOf { UIKitMotionTokens() }
val UIKitMotions: UIKitMotionTokens
    @Composable @ReadOnlyComposable get() = LocalUIKitMotions.current