package com.millentec.compose.uikit.component.media

import androidx.annotation.FloatRange
import androidx.compose.animation.core.FastOutLinearInEasing
import androidx.compose.animation.core.LinearOutSlowInEasing
import androidx.compose.animation.core.animateFloatAsState
import androidx.compose.animation.core.tween
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.rememberUpdatedState
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.drawWithContent
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.graphicsLayer
import androidx.compose.ui.unit.Dp
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.times
import com.millentec.compose.uikit.component.flyout.UIKitSwipeableFlyoutState
import com.millentec.compose.uikit.foundation.graphics.selfBlur
import com.millentec.compose.uikit.theme.UIKitSystemColors
import com.millentec.compose.uikit.theme.token.UIKitMotions

@Composable
fun Modifier.modalUIKit(
    @FloatRange(from = 0.0, to = 1.0) progress: Float,
    scale: Float = -0.1f,
    blurRadius: Dp = 10.dp,
    overlay: Color = UIKitSystemColors.modalMaskColor
): Modifier {
    val enabledCurrent by rememberUpdatedState(progress != 0f)

    return if (enabledCurrent) {
        this
            .then(
                if (blurRadius > 0.dp && progress > 0f) {
                    Modifier.selfBlur(radius = (progress * blurRadius).coerceIn(0.dp..blurRadius))
                } else Modifier
            )
            .drawWithContent {
                drawContent()
                if (progress > 0f) {
                    drawRect(
                        alpha = progress.coerceIn(0f..1f),
                        color = overlay,
                        size = size
                    )
                }
            }
            .then(
                if (scale != 0f && progress > 0f) {
                    graphicsLayer {
                        scaleX = (1f + (progress * scale))
                        scaleY = 1f + (progress * scale)
                    }
                } else Modifier)
    } else this
}

@Composable
fun Modifier.modalUIKit(
    @FloatRange(from = 0.0, to = 1.0) progress: Float
): Modifier = modalUIKit(progress)

@Composable
fun Modifier.modalUIKit(
    visible: Boolean
): Modifier {
    val progress by animateFloatAsState(
        targetValue = if (visible) 1f else 0f,
        animationSpec = tween(
            UIKitMotions.transformRegular,
            easing = if (visible) LinearOutSlowInEasing else FastOutLinearInEasing
        )
    )

    return this.modalUIKit(progress)
}

@Composable
fun Modifier.modalUIKit(
    state: UIKitSwipeableFlyoutState
): Modifier = modalUIKit(state.progress.value)