package com.millentec.compose.uikit.views.pages

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.LocalDensity
import androidx.compose.ui.tooling.preview.Preview
import com.millentec.compose.uikit.component.layout.UIKitGroupedCard
import com.millentec.compose.uikit.foundation.Pages
import com.millentec.compose.uikit.foundation.UIKitNavigationType
import com.millentec.compose.uikit.icons.fluenticons.FluentIcons
import com.millentec.compose.uikit.icons.fluenticons.regular.dp20.Apps
import com.millentec.compose.uikit.theme.LocalStrings
import com.millentec.compose.uikit.theme.UIKitColors
import com.millentec.compose.uikit.theme.UIKitSystemColors
import com.millentec.compose.uikit.theme.token.UIKitSpacing


import com.millentec.compose.uikit.theme.token.UIKitTypography
import com.millentec.compose.uikit.viewmodels.MainViewModel
import com.millentec.compose.uikit.views.LocalNavigationDockHeight

@Composable
@Preview
fun UIKitSymbolsPage() {
    LazyColumn(
        modifier = Modifier
            .fillMaxSize()
            .background(UIKitSystemColors.applicationBackgroundColor),
        contentPadding = PaddingValues(
            start = UIKitSpacing.screenSideSpacing,
            top = UIKitSpacing.screenSideSpacing,
            end = UIKitSpacing.screenSideSpacing,
            bottom = maxOf(
                LocalNavigationDockHeight.value + UIKitSpacing.screenSideSpacing,
                UIKitSpacing.screenSideSpacing
            )
        ) + WindowInsets.safeDrawing.asPaddingValues(LocalDensity.current)
    ) {
        val nav = MainViewModel.navigation

        item {
            Text(
                text = LocalStrings.current.designs.uikitSymbols.title,
                style = UIKitTypography.largeTitle,
                color = UIKitColors.text.primary
            )
        }

        item {
            Spacer(Modifier.height(UIKitSpacing.titleSpacing))
        }

        item {
            Spacer(Modifier.height(UIKitSpacing.titleSpacing))
        }

        item {
            UIKitGroupedCard {
                SettingCard(
                    title = LocalStrings.current.designs.uikitSymbols.all,
                    icon = FluentIcons.Apps,
                    onClick = {
                        nav.navTo(Pages.Designs_UIKitSymbols_All, type = UIKitNavigationType.Forward)
                    }
                )
                Divider()
                SettingCard(
                    title = LocalStrings.current.designs.uikitSymbols.systemUi,
                    icon = FluentIcons.Apps,
                    onClick = {
                        nav.navTo(Pages.Designs_UIKitSymbols_SystemUI, type = UIKitNavigationType.Forward)
                    }
                )
            }
        }
    }
}