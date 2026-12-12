package com.millentec.compose.uikit.component.layout

import androidx.compose.animation.AnimatedVisibility
import androidx.compose.animation.core.*
import androidx.compose.animation.expandIn
import androidx.compose.animation.fadeOut
import androidx.compose.animation.shrinkOut
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Icon
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.CompositionLocalProvider
import androidx.compose.runtime.getValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.graphicsLayer
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.Dp
import androidx.compose.ui.unit.IntSize
import androidx.compose.ui.unit.dp
import com.millentec.compose.uikit.foundation.graphics.shadowUIKit
import com.millentec.compose.uikit.foundation.helper.asGlyphSize
import com.millentec.compose.uikit.icons.fluenticons.FluentIcons
import com.millentec.compose.uikit.icons.fluenticons.regular.dp20.ChevronArrowDown
import com.millentec.compose.uikit.icons.fluenticons.regular.dp20.Wheelchair
import com.millentec.compose.uikit.theme.LocalBackSurface
import com.millentec.compose.uikit.theme.UIKitElevations
import com.millentec.compose.uikit.theme.UIKitSystemColors
import com.millentec.compose.uikit.theme.token.UIKitDefaultSize
import com.millentec.compose.uikit.theme.token.UIKitMotions
import com.millentec.compose.uikit.theme.token.UIKitSpacing
import com.millentec.compose.uikit.theme.token.UIKitTypography

@Composable
@Preview
private fun Preview() {
    UIKitSettingsExpander(
        expanded = true,
        onClick = {

        },
        title = "Expander",
        description = "This is a description.",
        icon = FluentIcons.Wheelchair
    ) {
        Text("Hello, World!")
    }
}

@Composable
fun UIKitSettingsExpander(
    modifier: Modifier = Modifier,
    expanded: Boolean,
    onClick: () -> Unit,
    icon: ImageVector? = null,
    iconColor: Color = UIKitSystemColors.labelColor,
    title: String,
    description: String? = null,
    cornerRadius: Dp = 16.dp,
    shadowEnabled: Boolean = false,
    background: Color = UIKitSystemColors.cardSurfaceColor,
    headerPadding: PaddingValues = PaddingValues(UIKitSpacing.basicSpacing),
    contentPadding: PaddingValues = PaddingValues(UIKitSpacing.basicSpacing),
    content: @Composable ColumnScope.() -> Unit
) {
    Box(
        modifier = modifier
            .defaultMinSize(minHeight = UIKitDefaultSize.interactiveHotspot),
        propagateMinConstraints = true
    ) {
        Column(
            modifier = Modifier
                .then(if (shadowEnabled) {
                    Modifier.shadowUIKit(
                        shape = RoundedCornerShape(cornerRadius),
                        shadow = UIKitElevations.shadowL1
                    )
                } else Modifier)
                .clip(RoundedCornerShape(cornerRadius))
                .background(background)
        ) {
            val iconRotateAnimated by animateFloatAsState(
                targetValue = if (expanded) 180f else 0f,
                animationSpec = tween(UIKitMotions.motionRegular, easing = FastOutSlowInEasing)
            )

            UIKitSettingCard(
                onClick = onClick,
                icon = icon,
                iconColor = iconColor,
                title = title,
                description = description,
                cornerRadius = cornerRadius,
                background = background,
                contentPadding = headerPadding,
                shadowEnabled = false
            ) {
                Icon(
                    modifier = Modifier
                        .size(UIKitTypography.footnote.asGlyphSize())
                        .graphicsLayer {
                            rotationZ = iconRotateAnimated
                        },
                    imageVector = FluentIcons.ChevronArrowDown,
                    contentDescription = null,
                    tint = UIKitSystemColors.labelColor
                )
            }

            AnimatedVisibility(
                visible = expanded,
                enter = expandIn(
                    expandFrom = Alignment.TopCenter,
                    animationSpec = spring(
                        stiffness = UIKitMotions.regularSpringStiffness,
                        visibilityThreshold = IntSize.VisibilityThreshold
                    )
                ) {
                    IntSize(it.width, 0)
                },
                exit = shrinkOut(
                    shrinkTowards = Alignment.TopCenter,
                    animationSpec = spring(
                        stiffness = UIKitMotions.regularSpringStiffness,
                        visibilityThreshold = IntSize.VisibilityThreshold
                    )
                ) {
                    IntSize(it.width, 0)
                } + fadeOut(
                    targetAlpha = 0.3f,
                    animationSpec = tween(
                        UIKitMotions.motionRegular,
                        easing = LinearEasing
                    )
                )
            ) {
                CompositionLocalProvider(LocalBackSurface provides background) {
                    Column(
                        modifier = Modifier
                            .fillMaxWidth()
                            .padding(contentPadding),
                        content = content
                    )
                }
            }
        }
    }
}

@Composable
fun UIKitSettingsExpander(
    modifier: Modifier = Modifier,
    expanded: Boolean,
    onClick: () -> Unit,
    icon: ImageVector? = null,
    iconColor: Color = UIKitSystemColors.labelColor,
    title: String,
    description: String? = null,
    cornerRadius: Dp = 16.dp,
    shadowEnabled: Boolean = false,
    background: Color = UIKitSystemColors.cardSurfaceColor,
    contentPadding: PaddingValues = PaddingValues(UIKitSpacing.basicSpacing),
    content: @Composable ColumnScope.() -> Unit
) = UIKitSettingsExpander(
    modifier = modifier,
    expanded = expanded,
    onClick = onClick,
    icon = icon,
    iconColor = iconColor,
    title = title,
    description = description,
    cornerRadius = cornerRadius,
    shadowEnabled = shadowEnabled,
    background = background,
    headerPadding = contentPadding,
    contentPadding = contentPadding,
    content = content
)