package com.millentec.compose.uikit.views.pages

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.collectAsState
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.platform.LocalDensity
import androidx.compose.ui.tooling.preview.Preview
import com.millentec.compose.uikit.component.input.UIKitRadioButton
import com.millentec.compose.uikit.foundation.helper.UIKitInteraction
import com.millentec.compose.uikit.foundation.helper.clickableUIKit
import com.millentec.compose.uikit.foundation.isDesktopOS
import com.millentec.compose.uikit.i18n.SupportedLanguages
import com.millentec.compose.uikit.i18n.SupportedLanguages.*
import com.millentec.compose.uikit.theme.AppSettings
import com.millentec.compose.uikit.theme.LocalStrings
import com.millentec.compose.uikit.theme.UIKitColors
import com.millentec.compose.uikit.theme.UIKitSystemColors
import com.millentec.compose.uikit.theme.token.UIKitShapes
import com.millentec.compose.uikit.theme.token.UIKitSpacing
import com.millentec.compose.uikit.theme.token.UIKitTypography
import com.millentec.compose.uikit.views.LocalNavigationDockHeight

@Composable
@Preview
fun LanguagesPage() {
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
        item {
            Text(
                text = LocalStrings.current.settings.language.title,
                style = UIKitTypography.largeTitle,
                color = UIKitColors.text.primary
            )
        }

        item {
            Spacer(Modifier.height(UIKitSpacing.titleSpacing))
        }

        item {
            Text(
                text = LocalStrings.current.settings.language.description,
                style = UIKitTypography.body,
                color = UIKitColors.text.primary
            )
        }

        item {
            Spacer(Modifier.height(UIKitSpacing.itemSpacing))
        }

        items(SupportedLanguages.entries.size) {
            Row(
                modifier = Modifier
                    .fillMaxWidth()
                    .clip(UIKitShapes.card)
                    .clickableUIKit(
                        onClick = {
                            AppSettings.switchLanguage(SupportedLanguages.entries[it])
                        },
                        indication = if (isDesktopOS()) null else UIKitInteraction.ripple()
                    )
                    .padding(UIKitSpacing.mediumSpacing),
                verticalAlignment = Alignment.CenterVertically,
            ) {
                UIKitRadioButton(
                    selected = AppSettings.languages.collectAsState().value == SupportedLanguages.entries[it],
                    onClick = {
                        AppSettings.switchLanguage(SupportedLanguages.entries[it])
                    }
                )

                Spacer(Modifier.width(UIKitSpacing.mediumSpacing))

                Column {
                    Text(
                        text = SupportedLanguages.entries[it].displayName,
                        style = UIKitTypography.body,
                        color = UIKitColors.text.primary
                    )

                    Text(
                        text = when (entries[it]) {
                            EnUS -> LocalStrings.current.settings.language.enUS
                            ZhCN -> LocalStrings.current.settings.language.zhCN
                            ZhTW -> LocalStrings.current.settings.language.zhTW
                            JaJP -> LocalStrings.current.settings.language.jaJP
                        },
                        style = UIKitTypography.footnote,
                        color = UIKitColors.text.secondary
                    )
                }
            }
        }
    }
}