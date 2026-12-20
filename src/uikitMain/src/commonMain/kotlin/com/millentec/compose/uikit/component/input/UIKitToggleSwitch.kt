package com.millentec.compose.uikit.component.input

import androidx.compose.animation.animateColorAsState
import androidx.compose.animation.core.*
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.layout.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.draw.drawBehind
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.Dp
import androidx.compose.ui.unit.DpSize
import androidx.compose.ui.unit.IntOffset
import androidx.compose.ui.unit.dp
import com.millentec.compose.uikit.foundation.helper.clickableUIKit
import com.millentec.compose.uikit.foundation.isDesktopOS
import com.millentec.compose.uikit.theme.UIKitComponentsTheme
import com.millentec.compose.uikit.theme.UIKitLight
import com.millentec.compose.uikit.theme.UIKitTheme
import com.millentec.compose.uikit.theme.token.UIKitCircleShape
import com.millentec.compose.uikit.theme.token.UIKitMotions
import com.millentec.compose.uikit.theme.token.UIKitShape
import com.millentec.compose.uikit.theme.token.UIKitSpacing

@Composable
@Preview
private fun Preview() {
    UIKitTheme(UIKitLight) {
        Column {
            UIKitToggleSwitch(
                checked = false,
                onCheckedChange = {},
            )
            Spacer(Modifier.height(UIKitSpacing.basicSpacing))
            UIKitToggleSwitch(
                checked = true,
                onCheckedChange = {},
            )
            Spacer(Modifier.height(UIKitSpacing.basicSpacing))
            UIKitToggleSwitch(
                checked = false,
                enabled = false,
                onCheckedChange = {},
            )
            Spacer(Modifier.height(UIKitSpacing.basicSpacing))
            UIKitToggleSwitch(
                checked = true,
                enabled = false,
                onCheckedChange = {},
            )
        }
    }
}

data class UIKitToggleSwitchColors(
    val surface: Color,
    val thumb: Color,
    val border: Color,
    val surfaceChecked: Color,
    val borderChecked: Color,
    val thumbChecked: Color,
    val surfaceDisabled: Color,
    val thumbDisabled: Color,
    val borderDisabled: Color,
    val surfaceCheckedDisabled: Color,
    val thumbCheckedDisabled: Color,
    val borderCheckedDisabled: Color
) {
    companion object {
        @Composable
        @ReadOnlyComposable
        fun default(
            surface: Color = UIKitComponentsTheme.toggle.surface,
            thumb: Color = UIKitComponentsTheme.toggle.thumb,
            border: Color = UIKitComponentsTheme.toggle.border,
            surfaceChecked: Color = UIKitComponentsTheme.toggle.surfaceChecked,
            thumbChecked: Color = UIKitComponentsTheme.toggle.thumbChecked,
            borderChecked: Color = UIKitComponentsTheme.toggle.borderChecked,
            surfaceDisabled: Color = UIKitComponentsTheme.toggle.surfaceDisabled,
            thumbDisabled: Color = UIKitComponentsTheme.toggle.thumbDisabled,
            borderDisabled: Color = UIKitComponentsTheme.toggle.borderDisabled,
            surfaceCheckedDisabled: Color = UIKitComponentsTheme.toggle.surfaceCheckedDisabled,
            thumbCheckedDisabled: Color = UIKitComponentsTheme.toggle.thumbCheckedDisabled,
            borderCheckedDisabled: Color = UIKitComponentsTheme.toggle.borderCheckedDisabled
        ) = UIKitToggleSwitchColors(
            surface = surface,
            thumb = thumb,
            border = border,
            surfaceChecked = surfaceChecked,
            thumbChecked = thumbChecked,
            borderChecked = borderChecked,
            surfaceDisabled = surfaceDisabled,
            thumbDisabled = thumbDisabled,
            borderDisabled = borderDisabled,
            surfaceCheckedDisabled = surfaceCheckedDisabled,
            thumbCheckedDisabled = thumbCheckedDisabled,
            borderCheckedDisabled = borderCheckedDisabled
        )
    }
}

@Composable
fun UIKitToggleSwitch(
    modifier: Modifier = Modifier,
    size: DpSize = DpSize(48.dp, 24.dp),
    shape: UIKitShape = UIKitCircleShape,
    enabled: Boolean = true,
    checked: Boolean,
    colors: UIKitToggleSwitchColors = UIKitToggleSwitchColors.default(),
    onCheckedChange: ((Boolean) -> Unit),
) {
    Box(
        modifier = modifier,
        contentAlignment = Alignment.Center,
    ) {
        val backgroundColorAnimated by animateColorAsState(
            targetValue = if (!enabled) colors.surfaceDisabled else if (checked) colors.surfaceChecked else colors.surface,
            animationSpec = tween(if (enabled) UIKitMotions.transformMomentary else UIKitMotions.transformRegular, easing = LinearEasing)
        )

        val thumbColorAnimated by animateColorAsState(
            targetValue = if (!enabled) colors.thumbDisabled else if (checked) colors.thumbChecked else colors.thumb,
            animationSpec = tween(if (enabled) UIKitMotions.transformFast else UIKitMotions.transformRegular, easing = LinearEasing)
        )

        val borderColorAnimated by animateColorAsState(
            targetValue = if (!enabled) colors.borderDisabled else if (checked) colors.borderChecked else colors.border,
            animationSpec = tween(if (enabled) UIKitMotions.transformMomentary else UIKitMotions.transformRegular, easing = LinearEasing)
        )

        val thumbSizeUnchecked = size.height - UIKitSpacing.basicSpacing
        val thumbSizeChecked = size.height - UIKitSpacing.smallSpacing

        val thumbSizeAnimated by animateDpAsState(
            targetValue = if (checked) thumbSizeChecked else thumbSizeUnchecked,
            animationSpec = tween(UIKitMotions.motionFast, easing = FastOutSlowInEasing)
        )

        val thumbOffsetUnchecked = UIKitSpacing.basicSpacing / 2
        val thumbOffsetChecked = size.width - UIKitSpacing.smallSpacing / 2 - (size.height - UIKitSpacing.smallSpacing)

        val thumbOffsetAnimated = remember { Animatable(
            initialValue = thumbOffsetUnchecked,
            typeConverter = Dp.VectorConverter
        ) }

        val uikitMotions = UIKitMotions
        LaunchedEffect(checked) {
            thumbOffsetAnimated.animateTo(
                if (checked) thumbOffsetChecked else thumbOffsetUnchecked,
                animationSpec = spring(dampingRatio = uikitMotions.regularSpringDampingRatio, stiffness = uikitMotions.regularSpringStiffness)
            )
        }

        Row(
            modifier = Modifier
                .clip(shape)
                .size(size)
                .background(backgroundColorAnimated)
                .border(
                    width = 1.dp,
                    color = borderColorAnimated,
                    shape = shape
                )
                .clickableUIKit(
                    enabled = enabled,
                    onClick = { onCheckedChange(!checked) },
                    indicationEnabled = isDesktopOS(),
                    indication = null
                ),
            verticalAlignment = Alignment.CenterVertically
        ) {
            Box(
                modifier = Modifier
                    .offset { IntOffset((thumbOffsetAnimated.value).roundToPx(), 0) }
                    .clip(shape)
                    .size(thumbSizeAnimated)
                    .drawBehind {
                        drawRect(thumbColorAnimated)
                    }
            )
        }
    }
}