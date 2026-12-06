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
import com.millentec.compose.uikit.icons.fluenticons.regular.dp20.LayoutDynamic
import com.millentec.compose.uikit.icons.fluenticons.regular.dp20.chatMultiple
import com.millentec.compose.uikit.icons.fluenticons.regular.dp20.layerDiagonal
import com.millentec.compose.uikit.icons.fluenticons.regular.dp20.toggleMultiple
import com.millentec.compose.uikit.theme.LocalStrings
import com.millentec.compose.uikit.theme.UIKitColors
import com.millentec.compose.uikit.theme.UIKitSystemColors
import com.millentec.compose.uikit.theme.token.UIKitSpacing


import com.millentec.compose.uikit.theme.token.UIKitTypography
import com.millentec.compose.uikit.viewmodels.MainViewModel
import com.millentec.compose.uikit.views.LocalNavigationDockHeight

@Composable
@Preview
fun ControlsPage() {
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
                text = LocalStrings.current.controls.title,
                style = UIKitTypography.largeTitle,
                color = UIKitColors.text.primary
            )
        }

        item {
            Spacer(Modifier.height(UIKitSpacing.titleSpacing))
        }

        item {
            UIKitGroupedCard {
                SettingCard(
                    title = LocalStrings.current.controls.inputsEntrance,
                    icon = FluentIcons.toggleMultiple(UIKitColors.text.primary, true),
                    onClick = {
                        MainViewModel.navigation.navTo(Pages.Controls_BasicInputs, type = UIKitNavigationType.Forward)
                    }
                )
                Divider()
                SettingCard(
                    title = LocalStrings.current.controls.statusAndInfosEntrance,
                    icon = FluentIcons.chatMultiple(UIKitColors.text.primary, true),
                    onClick = {
                        MainViewModel.navigation.navTo(Pages.Controls_StatusAndInfo, type = UIKitNavigationType.Forward)
                    }
                )
                Divider()
                SettingCard(
                    title = LocalStrings.current.controls.flyoutsEntrance,
                    icon = FluentIcons.layerDiagonal(UIKitColors.text.primary, true),
                    onClick = {
                        MainViewModel.navigation.navTo(Pages.Controls_Flyouts, type = UIKitNavigationType.Forward)
                    }
                )
                Divider()
                SettingCard(
                    title = LocalStrings.current.controls.layoutsEntrance,
                    icon = FluentIcons.LayoutDynamic,
                    onClick = {
                        MainViewModel.navigation.navTo(Pages.Controls_Layouts, type = UIKitNavigationType.Forward)
                    }
                )
            }
        }
    }
}