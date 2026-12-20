package com.millentec.compose.uikit.views.pages

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.material3.Icon
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.LocalDensity
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.DpOffset
import androidx.compose.ui.unit.dp
import com.millentec.compose.uikit.LocalUIKitAcrylicMaterialState
import com.millentec.compose.uikit.component.input.UIKitDropdown
import com.millentec.compose.uikit.component.input.UIKitToggleSwitch
import com.millentec.compose.uikit.component.layout.UIKitGroupedCard
import com.millentec.compose.uikit.foundation.Pages
import com.millentec.compose.uikit.foundation.UIKitNavigationType
import com.millentec.compose.uikit.icons.fluenticons.FluentIcons
import com.millentec.compose.uikit.icons.fluenticons.regular.dp20.*
import com.millentec.compose.uikit.theme.AppTheme
import com.millentec.compose.uikit.theme.LocalStrings
import com.millentec.compose.uikit.theme.ThemeType
import com.millentec.compose.uikit.theme.ThemeType.*
import com.millentec.compose.uikit.theme.UIKitColors
import com.millentec.compose.uikit.theme.token.UIKitSpacing
import com.millentec.compose.uikit.theme.token.UIKitTypography
import com.millentec.compose.uikit.viewmodels.MainViewModel
import com.millentec.compose.uikit.views.LocalNavigationDockHeight

@Composable
@Preview
fun SettingsPage() {
    LazyColumn(
        modifier = Modifier
            .fillMaxSize()
            .background(UIKitColors.surface.background),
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
                text = LocalStrings.current.settings.title,
                style = UIKitTypography.largeTitle,
                color = UIKitColors.text.primary
            )
        }

        item {
            Spacer(Modifier.height(UIKitSpacing.titleSpacing))
        }

        item {
            val themeOptionsExpanded = remember { mutableStateOf(false) }
            val acrylicEnabled = AppTheme.useAcrylic.collectAsState()

            UIKitGroupedCard {
                SettingCard(
                    onClick = {
                        themeOptionsExpanded.value = !themeOptionsExpanded.value
                    },
                    title = LocalStrings.current.settings.themeSettingTitle,
                    icon = FluentIcons.Color,
                ) {
                    UIKitDropdown(
                        onDismissRequest = {
                            themeOptionsExpanded.value = false
                        },
                        acrylicState = LocalUIKitAcrylicMaterialState.current,
                        acrylicEnabled = AppTheme.useAcrylic.collectAsState().value,
                        offset = DpOffset(
                            x = UIKitSpacing.mediumSpacing,
                            y = 0.dp
                        ),
                        expanded = themeOptionsExpanded.value,
                        clickableContent = {
                            Row(
                                verticalAlignment = Alignment.CenterVertically,
                            ) {
                                Text(
                                    text = when(AppTheme.theme.collectAsState().value) {
                                        System -> LocalStrings.current.settings.themeSystem
                                        Light -> LocalStrings.current.settings.themeLight
                                        Dark -> LocalStrings.current.settings.themeDark
                                    },
                                    style = UIKitTypography.footnote,
                                    color = UIKitColors.text.primary
                                )

                                Spacer(Modifier.width(UIKitSpacing.smallSpacing))

                                Icon(
                                    modifier = Modifier
                                        .size(UIKitTypography.footnote.lineHeight.value.dp),
                                    imageVector = FluentIcons.ChevronArrowDown,
                                    contentDescription = "Expand Dropdown Menu of Theme",
                                    tint = UIKitColors.text.primary
                                )
                            }
                        }
                    ) {
                        TextWithIcon(
                            text = LocalStrings.current.settings.themeSystem,
                            icon = FluentIcons.Person,
                            onClick = {
                                AppTheme.switchTheme(ThemeType.System)
                                themeOptionsExpanded.value = false
                            }
                        )
                        Divider()
                        TextWithIcon(
                            text = LocalStrings.current.settings.themeLight,
                            icon = FluentIcons.weatherSunny(),
                            onClick = {
                                AppTheme.switchTheme(ThemeType.Light)
                                themeOptionsExpanded.value = false
                            }
                        )
                        Divider()
                        TextWithIcon(
                            text = LocalStrings.current.settings.themeDark,
                            icon = FluentIcons.Moon,
                            onClick = {
                                AppTheme.switchTheme(ThemeType.Dark)
                                themeOptionsExpanded.value = false
                            }
                        )
                    }
                }
                Divider()
                SettingCard(
                    title = LocalStrings.current.settings.acrylicEnabledSettingTitle,
                    icon = FluentIcons.Blur,
                    onClick = {
                        AppTheme.enableAcrylic(!acrylicEnabled.value)
                    }
                ) {
                    UIKitToggleSwitch(
                        checked = acrylicEnabled.value,
                        onCheckedChange = {
                            AppTheme.enableAcrylic(it)
                        }
                    )
                }
                Divider()
                SettingCard(
                    title = LocalStrings.current.settings.languageSettingTitle,
                    icon = FluentIcons.Globe,
                    onClick = {
                        MainViewModel.navigation.navTo(Pages.Settings_Language, type = UIKitNavigationType.Forward)
                    }
                )
            }
        }
    }
}