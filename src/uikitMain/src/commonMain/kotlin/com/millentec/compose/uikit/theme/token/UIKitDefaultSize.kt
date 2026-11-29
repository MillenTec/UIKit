package com.millentec.compose.uikit.theme.token

import androidx.compose.runtime.Composable
import androidx.compose.runtime.Immutable
import androidx.compose.runtime.ReadOnlyComposable
import androidx.compose.runtime.staticCompositionLocalOf
import androidx.compose.ui.unit.Dp
import androidx.compose.ui.unit.dp
import com.millentec.compose.uikit.foundation.isDesktopOS

@Immutable
data class UIKitDefaultSizeTokens(
    val interactiveHotspot: Dp = 44.dp,
) {
    companion object {
        val Mobile: UIKitDefaultSizeTokens
            get() = UIKitDefaultSizeTokens()

        val Desktop: UIKitDefaultSizeTokens
            get() = UIKitDefaultSizeTokens(
                interactiveHotspot = 32.dp
            )
    }
}

val LocalUIKitDefaultSize = staticCompositionLocalOf {
    if (isDesktopOS()) UIKitDefaultSizeTokens.Desktop else UIKitDefaultSizeTokens.Mobile
}

val UIKitDefaultSize: UIKitDefaultSizeTokens
    @Composable @ReadOnlyComposable get() = LocalUIKitDefaultSize.current