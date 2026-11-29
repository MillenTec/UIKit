package com.millentec.compose.uikit.theme.token

import androidx.compose.runtime.Composable
import androidx.compose.runtime.staticCompositionLocalOf
import androidx.compose.ui.unit.Dp
import androidx.compose.ui.unit.dp
import com.millentec.compose.uikit.foundation.isDesktopOS

data class UIKitSpacingTokens(
    val noneSpacing: Dp = 0.dp,
    val smallSpacing: Dp = 4.dp,
    val basicSpacing: Dp = 8.dp,
    val mediumSpacing: Dp = 12.dp,
    val x2Spacing: Dp = 16.dp,
    val x3Spacing: Dp = 24.dp,
    val x4Spacing: Dp = 32.dp,
    val x5Spacing: Dp = 40.dp,
    val x6Spacing: Dp = 48.dp,

    val screenSideSpacing: Dp = 16.dp,
    val titleSpacing: Dp = 16.dp,
    val sectionSpacing: Dp = 24.dp,
    val subheadSpacing: Dp = 12.dp,
    val itemSpacing: Dp = 8.dp,
    val cardPadding: Dp = 12.dp,

    val interactiveHotspot: Dp = if (isDesktopOS()) 24.dp else 44.dp
)

val LocalUIKitSpacing = staticCompositionLocalOf { UIKitSpacingTokens() }
val UIKitSpacing: UIKitSpacingTokens
    @Composable get() = LocalUIKitSpacing.current