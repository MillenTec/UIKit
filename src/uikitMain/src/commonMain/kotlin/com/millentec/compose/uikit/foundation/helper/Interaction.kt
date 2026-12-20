package com.millentec.compose.uikit.foundation.helper

import androidx.compose.animation.animateColorAsState
import androidx.compose.animation.core.LinearEasing
import androidx.compose.animation.core.animateFloatAsState
import androidx.compose.animation.core.spring
import androidx.compose.animation.core.tween
import androidx.compose.foundation.Indication
import androidx.compose.foundation.clickable
import androidx.compose.foundation.interaction.MutableInteractionSource
import androidx.compose.foundation.interaction.collectIsHoveredAsState
import androidx.compose.foundation.interaction.collectIsPressedAsState
import androidx.compose.material3.ripple
import androidx.compose.runtime.*
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.draw.drawWithCache
import androidx.compose.ui.graphics.BlendMode
import androidx.compose.ui.graphics.drawOutline
import androidx.compose.ui.graphics.graphicsLayer
import androidx.compose.ui.platform.LocalDensity
import androidx.compose.ui.platform.LocalLayoutDirection
import com.millentec.compose.uikit.theme.UIKitSystemColors
import com.millentec.compose.uikit.theme.UIKitTheme
import com.millentec.compose.uikit.theme.UIKitThemeDark
import com.millentec.compose.uikit.theme.token.UIKitMotions
import com.millentec.compose.uikit.theme.token.UIKitRectangleShape
import com.millentec.compose.uikit.theme.token.UIKitShape

@Composable
fun Modifier.clickableUIKit(
    enabled: Boolean = true,
    onClick: () -> Unit,
    indicationEnabled: Boolean = true,
    interactionSource: MutableInteractionSource? = null,
    indication: Indication? = UIKitInteraction.ripple(),
    shape: UIKitShape = UIKitRectangleShape,
    interaction: UIKitInteraction? = null
): Modifier {
    val interactionSource = interactionSource ?: remember { MutableInteractionSource() }
    val isHovered = interactionSource.collectIsHoveredAsState()
    val isPressed = interactionSource.collectIsPressedAsState()
    val shapeState = remember { mutableStateOf(shape) }

    LaunchedEffect(shapeState) {
        shapeState.value = shape
    }

    if (indicationEnabled) {
        if (interaction == null) {
            return clip(shape)
                .clickableUIKit(
                    enabled = enabled,
                    onClick = onClick,
                    indicationEnabled = indicationEnabled,
                    interactionSource = interactionSource,
                    indication = indication,
                    shape = shape
                )
        }

        return interaction.interaction(
                this,
                isHovered,
                isPressed,
                shapeState
            )
            .clickable(
                enabled = enabled,
                onClick = onClick,
                interactionSource = interactionSource,
                indication = null,
            )
    } else {
        return this
            .clip(shape)
            .clickable(
                enabled = enabled,
                onClick = onClick,
                interactionSource = interactionSource,
                indication = null,
            )
    }
}

@Composable
fun Modifier.clickableUIKit(
    enabled: Boolean = true,
    onClick: () -> Unit,
    indicationEnabled: Boolean = true,
    interactionSource: MutableInteractionSource? = null,
    indication: Indication? = UIKitInteraction.ripple(),
    shape: UIKitShape = UIKitRectangleShape,
): Modifier {
    if (indicationEnabled) {
        if (indication != null) {
            return this
                .clip(shape)
                .clickable(
                    enabled = enabled,
                    onClick = onClick,
                    interactionSource = interactionSource,
                    indication = indication,
                )
        }

        val interactionSource = interactionSource ?: remember { MutableInteractionSource() }
        val isHovered by interactionSource.collectIsHoveredAsState()
        val isPressed by interactionSource.collectIsPressedAsState()
        val layoutDirection = LocalLayoutDirection.current
        val density = LocalDensity.current

        val targetColor = when {
            isPressed -> UIKitSystemColors.pressOverlay
            isHovered -> UIKitSystemColors.hoverOverlay
            else -> UIKitSystemColors.indicationOverlay.copy(0f)
        }

        val animatedColor by animateColorAsState(
            targetValue = targetColor,
            animationSpec = tween(
                durationMillis = if (isHovered && !isPressed)
                    UIKitMotions.transformRegular
                else UIKitMotions.transformMomentary
            )
        )

        return this
            .clickable(
                enabled = enabled,
                onClick = onClick,
                interactionSource = interactionSource,
                indication = null,
            )
            .drawWithCache {
                val outline = shape.createOutline(
                    size = size,
                    layoutDirection = layoutDirection,
                    density = density
                )

                onDrawWithContent {
                    drawContent()
                    drawOutline(
                        outline = outline,
                        color = animatedColor,
                        blendMode = if (animatedColor.toHsv().value >= 0.5f)
                            BlendMode.Lighten
                        else
                            BlendMode.Darken
                    )
                }
            }
    } else {
        return this
            .clickable(
                enabled = enabled,
                onClick = onClick,
                interactionSource = interactionSource,
                indication = null,
            )
    }
}

data class UIKitInteraction(
    val interaction: @Composable Modifier.(isHover: State<Boolean>, isPress: State<Boolean>, shape: State<UIKitShape>) -> Modifier
) {
    companion object {
        val DarkenWithScale = UIKitInteraction { isHover, isPress, shape ->
            val degreeAnimated by animateFloatAsState(
                targetValue = if (isHover.value) 0.05f else 0f,
                animationSpec = tween(UIKitMotions.transformRegular, easing = LinearEasing)
            )

            val scaleAnimated by animateFloatAsState(
                targetValue = if (isPress.value) 0.9f else 1f,
                animationSpec = spring(
                    dampingRatio = UIKitMotions.regularSpringDampingRatio,
                    stiffness = UIKitMotions.regularSpringStiffness
                )
            )

            this
                .graphicsLayer {
                    scaleX = scaleAnimated
                    scaleY = scaleAnimated
                }
                .then(if (UIKitTheme is UIKitThemeDark) {
                    Modifier.lighten(
                        degreeAnimated,
                        shape.value
                    )
                } else {
                    Modifier.darken(
                        degreeAnimated,
                        shape.value
                    )
                })
        }

        @Composable
        fun ripple() = ripple(
            color = UIKitSystemColors.indicationOverlay
        )
    }
}