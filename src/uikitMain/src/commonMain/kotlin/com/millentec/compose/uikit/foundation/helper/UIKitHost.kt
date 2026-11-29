package com.millentec.compose.uikit.foundation.helper

import androidx.compose.runtime.Composable
import com.millentec.compose.uikit.component.flyout.UIKitFlyouter
import com.millentec.compose.uikit.theme.IUIKitTheme
import com.millentec.compose.uikit.theme.UIKitThemeHost

@Composable
fun UIKitHost(
    theme: IUIKitTheme = IUIKitTheme.getLight(),
    content: @Composable () -> Unit
) {
    UIKitThemeHost(theme) {
        UIKitOutsideClickHost {
            UIKitFlyouter {
                content()
            }
        }
    }
}