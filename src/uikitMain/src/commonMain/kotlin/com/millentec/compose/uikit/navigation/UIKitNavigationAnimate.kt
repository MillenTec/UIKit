package com.millentec.compose.uikit.navigation

import androidx.compose.animation.*
import androidx.compose.animation.core.FastOutSlowInEasing
import androidx.compose.animation.core.tween
import androidx.compose.ui.graphics.Color

interface UIKitNavigationAnimate {
    val jump: ContentTransform
        get() = ContentTransform(
            targetContentEnter = fadeIn(animationSpec = tween(220, easing = FastOutSlowInEasing, delayMillis = 160))
                    + slideInVertically(
                animationSpec = tween(
                    220,
                    easing = FastOutSlowInEasing,
                    delayMillis = 160
                )
            ) { 24 },
            initialContentExit = fadeOut(animationSpec = tween(160, easing = FastOutSlowInEasing))
                    + slideOutVertically(animationSpec = tween(160, easing = FastOutSlowInEasing)) { -24 }
        )

    @OptIn(ExperimentalAnimationApi::class)
    val forward: ContentTransform
        get() = ContentTransform(
            targetContentEnter = slideInHorizontally(
                animationSpec = tween(380, easing = FastOutSlowInEasing)
            ) {
                it
            },
            initialContentExit = slideOutHorizontally(
                animationSpec = tween(380, easing = FastOutSlowInEasing)
            ) {
                -420
            } + veilOut(
                animationSpec = tween(380, easing = FastOutSlowInEasing),
                targetColor = Color.Black.copy(0.2f)
            )
        )

    @OptIn(ExperimentalAnimationApi::class)
    fun backward(targetContentZIndex: Float): ContentTransform {
        return ContentTransform(
            targetContentEnter = slideInHorizontally(
                animationSpec = tween(380, easing = FastOutSlowInEasing)
            ) {
                -420
            } + unveilIn(
                animationSpec = tween(380, easing = FastOutSlowInEasing),
                initialColor = Color.Black.copy(0.2f)
            ),
            initialContentExit = slideOutHorizontally(
                animationSpec = tween(380, easing = FastOutSlowInEasing)
            ) {
                it
            },
            targetContentZIndex = -targetContentZIndex
        )
    }

    companion object {
        val Default: UIKitNavigationAnimate = object : UIKitNavigationAnimate {}
    }
}