package com.millentec.compose.uikit.foundation.helper

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.runtime.Composable
import androidx.compose.runtime.CompositionLocalProvider
import androidx.compose.ui.Modifier
import com.millentec.compose.uikit.component.flyout.UIKitFlyouter
import com.millentec.compose.uikit.theme.*

@Composable
fun UIKitHost(
    theme: IUIKitTheme = IUIKitTheme.Default,
    content: @Composable () -> Unit
) {
    UIKitTheme(theme) {
        Box(
            modifier = Modifier
                .fillMaxSize()
                .background(UIKitColors.surface.background)
        ) {
            CompositionLocalProvider(LocalUIKitBackSurface provides UIKitBackSurfaceType.Solid(UIKitColors.surface.background)) {
                UIKitOutsideClickHost {
                    UIKitFlyouter {
                        content()
                    }
                }
            }
        }
    }
}