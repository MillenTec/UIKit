package com.millentec.compose.uikit.foundation.helper

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.runtime.Composable
import androidx.compose.runtime.CompositionLocalProvider
import androidx.compose.ui.Modifier
import com.millentec.compose.uikit.component.flyout.UIKitFlyouter
import com.millentec.compose.uikit.theme.IUIKitTheme
import com.millentec.compose.uikit.theme.LocalUIKitBackSurface
import com.millentec.compose.uikit.theme.UIKitBackSurfaceType
import com.millentec.compose.uikit.theme.UIKitTheme

@Composable
fun UIKitHost(
    theme: IUIKitTheme = IUIKitTheme.Default,
    content: @Composable () -> Unit
) {
    UIKitTheme(theme) {
        Box(
            modifier = Modifier
                .fillMaxSize()
                .background(UIKitTheme.system.applicationBackgroundColor)
        ) {
            CompositionLocalProvider(LocalUIKitBackSurface provides UIKitBackSurfaceType.Solid(UIKitTheme.system.applicationBackgroundColor)) {
                UIKitOutsideClickHost {
                    UIKitFlyouter {
                        content()
                    }
                }
            }
        }
    }
}