package com.millentec.compose.uikit.views.pages

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.LocalDensity
import androidx.compose.ui.platform.LocalUriHandler
import androidx.compose.ui.tooling.preview.Preview
import com.millentec.compose.uikit.additionsymbols.GitHubSymbol
import com.millentec.compose.uikit.component.layout.UIKitGroupedCard
import com.millentec.compose.uikit.theme.LocalStrings
import com.millentec.compose.uikit.theme.UIKitColors
import com.millentec.compose.uikit.theme.UIKitSystemColors
import com.millentec.compose.uikit.theme.token.UIKitSpacing
import com.millentec.compose.uikit.theme.token.UIKitTypography
import com.millentec.compose.uikit.viewmodels.MainViewModel
import com.millentec.compose.uikit.views.LocalNavigationDockHeight

@Composable
@Preview
fun HomePage() {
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
                text = LocalStrings.current.home.title,
                style = UIKitTypography.largeTitle,
                color = UIKitColors.text.primary
            )
        }

        item {
            Spacer(Modifier.height(UIKitSpacing.titleSpacing))
        }

        item {
            Text(
                text = LocalStrings.current.home.description,
                style = UIKitTypography.body,
                color = UIKitColors.text.primary
            )
        }

        item {
            Spacer(Modifier.height(UIKitSpacing.sectionSpacing))
        }

        item {
            val uriHandler = LocalUriHandler.current
            UIKitGroupedCard {
                SettingCard(
                    title = LocalStrings.current.home.viewOnGitHub,
                    icon = GitHubSymbol.toComposeVector(UIKitColors.text.primary),
                    description = LocalStrings.current.home.viewOnGitHubDescription,
                    onClick = {
                        uriHandler.openUri("https://github.com/MillenTec/UIKit")
                    }
                )
            }
        }
    }
}