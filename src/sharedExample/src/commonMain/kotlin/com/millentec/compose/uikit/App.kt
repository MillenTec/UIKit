package com.millentec.compose.uikit

import androidx.compose.foundation.isSystemInDarkTheme
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.WindowInsets
import androidx.compose.foundation.layout.statusBars
import androidx.compose.runtime.Composable
import androidx.compose.runtime.CompositionLocalProvider
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.compositionLocalOf
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.drawWithContent
import androidx.compose.ui.geometry.Size
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.platform.LocalDensity
import androidx.compose.ui.tooling.preview.Preview
import com.millentec.compose.uikit.foundation.graphics.UIKitAcrylicMaterialState
import com.millentec.compose.uikit.foundation.graphics.acrylicMaterialSource
import com.millentec.compose.uikit.foundation.graphics.rememberAcrylicMaterialState
import com.millentec.compose.uikit.foundation.helper.UIKitHost
import com.millentec.compose.uikit.i18n.SupportedLanguages
import com.millentec.compose.uikit.i18n.strings.Japanese
import com.millentec.compose.uikit.i18n.strings.SimplifiedChinese
import com.millentec.compose.uikit.i18n.strings.TraditionalChinese
import com.millentec.compose.uikit.i18n.strings.UnitedStatesEnglish
import com.millentec.compose.uikit.theme.*
import com.millentec.compose.uikit.views.MainView

val LocalUIKitAcrylicMaterialState = compositionLocalOf<UIKitAcrylicMaterialState> { error("not provided") }

@Composable
@Preview
fun App() {
    CompositionLocalProvider(LocalUIKitAcrylicMaterialState provides rememberAcrylicMaterialState()) {
        CompositionLocalProvider(
            LocalStrings provides when (AppSettings.languages.collectAsState().value) {
                SupportedLanguages.EnUS -> UnitedStatesEnglish()
                SupportedLanguages.ZhCN -> SimplifiedChinese()
                SupportedLanguages.ZhTW -> TraditionalChinese()
                SupportedLanguages.JaJP -> Japanese()
            }
        ) {
            UIKitHost(
                when (AppTheme.theme.collectAsState().value) {
                    ThemeType.System -> if (isSystemInDarkTheme()) IUIKitTheme.Dark else IUIKitTheme.Light
                    ThemeType.Light -> IUIKitTheme.Light
                    ThemeType.Dark -> IUIKitTheme.Dark
                }
            ) {
                val uikitTheme = UIKitTheme.colors
                val statusBarHeight = WindowInsets.statusBars.getTop(LocalDensity.current)

                IsStatusBarDarkMode(LocalUIKitTheme.current is UIKitThemeDark)

                Box(
                    modifier = Modifier
                        .acrylicMaterialSource(LocalUIKitAcrylicMaterialState.current)
                        .drawWithContent {
                            drawContent()
                            drawRect(
                                brush = Brush.verticalGradient(
                                    colors = listOf(
                                        uikitTheme.surface.background.copy(0.8f),
                                        uikitTheme.surface.background.copy(0f),
                                    ),
                                    startY = 0f,
                                    endY = statusBarHeight.toFloat()
                                ),
                                size = Size(
                                    width = size.width,
                                    height = statusBarHeight.toFloat()
                                )
                            )
                        }
                ) {
                    MainView()
                }
            }
        }
    }
}