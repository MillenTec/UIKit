package com.millentec.compose.uikit.navigation

import androidx.compose.animation.AnimatedContent
import androidx.compose.animation.AnimatedContentScope
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.remember
import com.millentec.compose.uikit.BackHandler
import com.millentec.compose.uikit.foundation.UIKitNavigationType

data class UIKitNavigationPage<S>(
    val target: S,
    val navType: UIKitNavigationType
)

@Composable
fun <S> UIKitNavigationView(
    targetPage: UIKitNavigationPage<S>,
    homePage: S,
    animate: UIKitNavigationAnimate = UIKitNavigationAnimate.Default,
    content: @Composable AnimatedContentScope.(S) -> Unit
) {
    val state = remember(homePage) { UIKitNavigationState(targetPage.target, homePage) }

    LaunchedEffect(targetPage) {
        state.navTo(targetPage.target, type = targetPage.navType)
    }

    UIKitNavigationView(
        state = state,
        animate = animate,
        content = content
    )
}

@Composable
fun <S> UIKitNavigationView(
    state: UIKitNavigationState<S>,
    animate: UIKitNavigationAnimate = UIKitNavigationAnimate.Default,
    content: @Composable AnimatedContentScope.(S) -> Unit
) {
    val type = state.pageSwitchType.collectAsState()
    val page = state.page.collectAsState()

    BackHandler(state.hasHistoryPages.collectAsState().value) {
        state.goBack()
    }

    AnimatedContent(
        targetState = page.value,
        transitionSpec = {
            when(val t = type.value) {
                PageSwitchAnimateType.Jump -> animate.jump
                PageSwitchAnimateType.Forward -> animate.forward
                is PageSwitchAnimateType.Backward -> animate.backward(t.depth.toFloat())
            }
        },
        content = content
    )
}