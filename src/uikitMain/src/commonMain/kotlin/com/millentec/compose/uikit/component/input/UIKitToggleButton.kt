package com.millentec.compose.uikit.component.input

import androidx.compose.animation.animateColorAsState
import androidx.compose.animation.core.LinearEasing
import androidx.compose.animation.core.tween
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.layout.*
import androidx.compose.material3.Icon
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.ReadOnlyComposable
import androidx.compose.runtime.getValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.text.TextStyle
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.Dp
import androidx.compose.ui.unit.DpSize
import androidx.compose.ui.unit.dp
import com.millentec.compose.uikit.component.layout.UIKitSurface
import com.millentec.compose.uikit.foundation.helper.UIKitInteraction
import com.millentec.compose.uikit.foundation.isDesktopOS
import com.millentec.compose.uikit.icons.fluenticons.FluentIcons
import com.millentec.compose.uikit.icons.fluenticons.regular.dp20.designIdeas
import com.millentec.compose.uikit.theme.*
import com.millentec.compose.uikit.theme.token.*

@Composable
@Preview
private fun Preview() {
    UIKitTheme(UIKitLight) {
        Column(
            Modifier.background(UIKitSystemColors.applicationBackgroundColor)
        ) {
            UIKitToggleButton(
                enabled = true,
                checked = false,
                onCheckedChange = {

                },
                icon = FluentIcons.designIdeas(UIKitColors.text.primary, layered = true),
                iconSize = DpSize(32.dp, 32.dp),
                text = "Designs"
            )

            Spacer(Modifier.height(UIKitSpacing.basicSpacing))

            UIKitToggleButton(
                enabled = true,
                checked = true,
                onCheckedChange = {

                },
                icon = FluentIcons.designIdeas(UIKitDark.colors.text.primary, layered = true),
                iconSize = DpSize(32.dp, 32.dp),
                text = "Designs"
            )

            Spacer(Modifier.height(UIKitSpacing.basicSpacing))

            UIKitToggleButton(
                enabled = false,
                checked = true,
                onCheckedChange = {

                },
                icon = FluentIcons.designIdeas(UIKitColors.text.primary, layered = true),
                iconSize = DpSize(32.dp, 32.dp),
                text = "Designs"
            )

            Spacer(Modifier.height(UIKitSpacing.basicSpacing))

            UIKitToggleButton(
                enabled = false,
                checked = false,
                onCheckedChange = {

                },
                icon = FluentIcons.designIdeas(UIKitColors.text.primary, layered = true),
                iconSize = DpSize(32.dp, 32.dp),
                text = "Designs"
            )

            Spacer(Modifier.height(UIKitSpacing.basicSpacing))
        }
    }
}

data class UIKitToggleButtonColors(
    val surface: Color,
    val content: Color,
    val border: Color,
    val surfaceChecked: Color,
    val textChecked: Color,
    val borderChecked: Color,
    val surfaceDisabled: Color,
    val contentDisabled: Color,
    val borderDisabled: Color,
    val surfaceCheckedDisabled: Color,
    val textCheckedDisabled: Color,
    val borderCheckedDisabled: Color
) {
    companion object {
        @Composable
        @ReadOnlyComposable
        fun default(
            surface: Color = UIKitComponentsTheme.buttonControl.surface,
            text: Color = UIKitComponentsTheme.buttonControl.text,
            border: Color = UIKitComponentsTheme.buttonControl.border,
            surfaceChecked: Color = UIKitSystemColors.controlAccentColor,
            textChecked: Color = UIKitSystemColors.controlAccentTextColor,
            borderChecked: Color = UIKitSystemColors.controlAccentBorderColor,
            surfaceDisabled: Color = UIKitComponentsTheme.buttonControl.surfaceDisabled,
            textDisabled: Color = UIKitComponentsTheme.buttonControl.textDisabled,
            borderDisabled: Color = UIKitComponentsTheme.buttonControl.borderDisabled,
            surfaceCheckedDisabled: Color = UIKitComponentsTheme.buttonControl.surfaceDisabled,
            textCheckedDisabled: Color = UIKitComponentsTheme.buttonControl.textDisabled,
            borderCheckedDisabled: Color = UIKitComponentsTheme.buttonControl.borderDisabled
        ): UIKitToggleButtonColors = UIKitToggleButtonColors(
            surface = surface,
            content = text,
            border = border,
            surfaceChecked = surfaceChecked,
            textChecked = textChecked,
            borderChecked = borderChecked,
            surfaceDisabled = surfaceDisabled,
            contentDisabled = textDisabled,
            borderDisabled = borderDisabled,
            surfaceCheckedDisabled = surfaceCheckedDisabled,
            textCheckedDisabled = textCheckedDisabled,
            borderCheckedDisabled = borderCheckedDisabled
        )
    }
}

@Composable
fun UIKitToggleButton(
    modifier: Modifier = Modifier,
    checked: Boolean,
    onCheckedChange: ((Boolean) -> Unit),
    shape: UIKitShape = UIKitCircleShape,
    colors: UIKitToggleButtonColors = UIKitToggleButtonColors.default(),
    hasBorder: Boolean = false,
    borderWidth: Dp = 1.dp,
    contentPadding: PaddingValues = PaddingValues(UIKitSpacing.basicSpacing),
    enabled: Boolean = true,
    content: @Composable BoxScope.() -> Unit
) {
    val backgroundColorAnimated = animateColorAsState(
        targetValue = if (!enabled) colors.surfaceDisabled else if (checked) colors.surfaceChecked else colors.surface,
        animationSpec = tween(if (enabled) UIKitMotions.transformMomentary else UIKitMotions.transformRegular, easing = LinearEasing)
    )

    val borderColorAnimated = animateColorAsState(
        targetValue = if (!enabled) colors.borderDisabled else if (checked) colors.borderChecked else colors.border,
        animationSpec = tween(if (enabled) UIKitMotions.transformMomentary else UIKitMotions.transformRegular, easing = LinearEasing)
    )

    UIKitSurface(
        modifier = modifier
            .defaultMinSize(
                minWidth = 120.dp,
                minHeight = UIKitDefaultSize.interactiveHotspot
            )
            .then(if (hasBorder)
                Modifier.border(
                    width = borderWidth,
                    color = borderColorAnimated.value,
                    shape = shape)
            else Modifier),
        shape = shape,
        color = backgroundColorAnimated.value,
        enabled = enabled,
        onClick = { onCheckedChange(!checked) },
        indication = if (isDesktopOS()) null else UIKitInteraction.ripple()
    ) {
        Box(
            modifier = Modifier
                .padding(contentPadding),
            contentAlignment = Alignment.Center,
            content = content,
        )
    }
}

@Composable
fun UIKitToggleButton(
    text: String,
    checked: Boolean,
    modifier: Modifier = Modifier,
    shape: UIKitShape = UIKitCircleShape,
    colors: UIKitToggleButtonColors = UIKitToggleButtonColors.default(),
    hasBorder: Boolean = false,
    borderWidth: Dp = 1.dp,
    contentPadding: PaddingValues = PaddingValues(UIKitSpacing.basicSpacing),
    enabled: Boolean = true,
    onCheckedChange: (Boolean) -> Unit,
    textStyle: TextStyle = UIKitTypography.body,
) = UIKitToggleButton(
    modifier = modifier,
    checked = checked,
    shape = shape,
    colors = colors,
    hasBorder = hasBorder,
    borderWidth = borderWidth,
    contentPadding = contentPadding,
    enabled = enabled,
    onCheckedChange = onCheckedChange
) {
    val contentColorAnimated by animateColorAsState(
        targetValue = if (!enabled) colors.contentDisabled else if (checked) colors.textChecked else colors.content,
        animationSpec = tween(if (enabled) UIKitMotions.transformMomentary else UIKitMotions.transformRegular, easing = LinearEasing)
    )

    Text(
        text = text,
        style = textStyle,
        color = contentColorAnimated
    )
}

@Composable
fun UIKitToggleButton(
    icon: ImageVector,
    checked: Boolean,
    modifier: Modifier = Modifier,
    shape: UIKitShape = UIKitCircleShape,
    colors: UIKitToggleButtonColors = UIKitToggleButtonColors.default(),
    hasBorder: Boolean = false,
    borderWidth: Dp = 1.dp,
    contentPadding: PaddingValues = PaddingValues(UIKitSpacing.basicSpacing),
    enabled: Boolean = true,
    onCheckedChange: (Boolean) -> Unit,
    iconSize: DpSize = DpSize(icon.defaultWidth, icon.defaultHeight),
) = UIKitToggleButton(
    modifier = modifier,
    checked = checked,
    shape = shape,
    colors = colors,
    hasBorder = hasBorder,
    borderWidth = borderWidth,
    contentPadding = contentPadding,
    enabled = enabled,
    onCheckedChange = onCheckedChange
) {
    val contentColorAnimated by animateColorAsState(
        targetValue = if (!enabled) colors.contentDisabled else if (checked) colors.textChecked else colors.content,
        animationSpec = tween(if (enabled) UIKitMotions.transformMomentary else UIKitMotions.transformRegular, easing = LinearEasing)
    )

    Icon(
        modifier = Modifier
            .size(iconSize),
        imageVector = icon,
        contentDescription = null,
        tint = contentColorAnimated
    )
}

@Composable
fun UIKitToggleButton(
    icon: ImageVector,
    text: String,
    checked: Boolean,
    modifier: Modifier = Modifier,
    shape: UIKitShape = UIKitCircleShape,
    colors: UIKitToggleButtonColors = UIKitToggleButtonColors.default(),
    hasBorder: Boolean = false,
    borderWidth: Dp = 1.dp,
    contentPadding: PaddingValues = PaddingValues(UIKitSpacing.basicSpacing),
    enabled: Boolean = true,
    onCheckedChange: (Boolean) -> Unit,
    iconSize: DpSize = DpSize(icon.defaultWidth, icon.defaultHeight),
    textStyle: TextStyle = UIKitTypography.body
) = UIKitToggleButton(
    modifier = modifier,
    checked = checked,
    shape = shape,
    colors = colors,
    hasBorder = hasBorder,
    borderWidth = borderWidth,
    contentPadding = contentPadding,
    enabled = enabled,
    onCheckedChange = onCheckedChange
) {
    val contentColorAnimated by animateColorAsState(
        targetValue = if (!enabled) colors.contentDisabled else if (checked) colors.textChecked else colors.content,
        animationSpec = tween(if (enabled) UIKitMotions.transformMomentary else UIKitMotions.transformRegular, easing = LinearEasing)
    )

    Row(
        verticalAlignment = Alignment.CenterVertically,
    ) {
        Icon(
            modifier = Modifier
                .size(iconSize),
            imageVector = icon,
            contentDescription = null,
            tint = contentColorAnimated,
        )

        Spacer(Modifier.width(UIKitSpacing.smallSpacing))

        Text(
            text = text,
            style = textStyle,
            color = contentColorAnimated
        )
    }
}