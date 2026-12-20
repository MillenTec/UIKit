package com.millentec.compose.uikit.component.input

import androidx.compose.animation.Animatable
import androidx.compose.animation.core.LinearEasing
import androidx.compose.animation.core.tween
import androidx.compose.foundation.Indication
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.interaction.MutableInteractionSource
import androidx.compose.foundation.layout.*
import androidx.compose.material3.Text
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.text.TextStyle
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.Dp
import androidx.compose.ui.unit.DpSize
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.millentec.compose.uikit.component.layout.UIKitSurface
import com.millentec.compose.uikit.component.media.UIKitIcon
import com.millentec.compose.uikit.component.media.UIKitSymbolOptions
import com.millentec.compose.uikit.foundation.graphics.contentColor
import com.millentec.compose.uikit.foundation.helper.UIKitInteraction
import com.millentec.compose.uikit.foundation.isDesktopOS
import com.millentec.compose.uikit.icons.fluenticons.FluentIcons
import com.millentec.compose.uikit.icons.fluenticons.regular.dp20.designIdeas
import com.millentec.compose.uikit.symbols.UIKitImageVectorSymbol
import com.millentec.compose.uikit.symbols.UIKitSymbol
import com.millentec.compose.uikit.theme.*
import com.millentec.compose.uikit.theme.token.*

@Composable
@Preview
private fun Preview() {
    UIKitTheme(UIKitLight) {
        Column(
            Modifier.background(UIKitSystemColors.applicationBackgroundColor)
        ) {
            UIKitButton(
                enabled = true,
                onClick = {

                },
                icon = FluentIcons.designIdeas(UIKitColors.text.primary, layered = true),
                iconSize = DpSize(32.dp, 32.dp),
                text = "Designs"
            )

            Spacer(Modifier.height(UIKitSpacing.basicSpacing))

            UIKitButton(
                enabled = false,
                onClick = {

                },
                icon = FluentIcons.designIdeas(UIKitColors.text.primary, layered = true),
                iconSize = DpSize(32.dp, 32.dp),
                text = "Designs"
            )
        }
    }
}

data class UIKitButtonColors(
    val surface: Color,
    val text: Color,
    val border: Color,
    val surfaceDisabled: Color,
    val textDisabled: Color,
    val borderDisabled: Color,
) {
    companion object {
        @Composable
        fun default(
            surface: Color = UIKitComponentsTheme.buttonControl.surface,
            text: Color = surface.contentColor(),
            border: Color = UIKitComponentsTheme.buttonControl.border,
            surfaceDisabled: Color = UIKitComponentsTheme.buttonControl.surfaceDisabled,
            textDisabled: Color = UIKitComponentsTheme.buttonControl.textDisabled,
            borderDisabled: Color = UIKitComponentsTheme.buttonControl.borderDisabled
        ): UIKitButtonColors {
            return UIKitButtonColors(
                surface = surface,
                text = text,
                border = border,
                surfaceDisabled = surfaceDisabled,
                textDisabled = textDisabled,
                borderDisabled = borderDisabled
            )
        }
    }
}

data class UIKitButtonStyle(
    val colors: UIKitButtonColors,
    val shape: UIKitShape,
    val border: Dp?,
    val textStyle: TextStyle,
    val contentPadding: PaddingValues,
    val animateEnabled: Boolean = true,
    val interactionSource: MutableInteractionSource?,
    val indication: Indication?,
    val interaction: UIKitInteraction?,
) {
    companion object {
        @Composable
        fun default(
            colors: UIKitButtonColors = UIKitButtonColors.default(),
            shape: UIKitShape = UIKitCircleShape,
            border: Dp? = null,
            textStyle: TextStyle = UIKitTypography.body,
            contentPadding: PaddingValues = PaddingValues(UIKitSpacing.basicSpacing),
            animateEnabled: Boolean = true,
            interactionSource: MutableInteractionSource? = null,
            indication: Indication? = if (isDesktopOS()) null else UIKitInteraction.ripple(),
            interaction: UIKitInteraction? = null,
        ): UIKitButtonStyle {
            return UIKitButtonStyle(
                colors = colors,
                shape = shape,
                border = border,
                textStyle = textStyle,
                contentPadding = contentPadding,
                animateEnabled = animateEnabled,
                interactionSource = interactionSource,
                indication = indication,
                interaction = interaction
            )
        }

        val Primary: UIKitButtonStyle
            @Composable
            get() = UIKitButtonStyle.default()

        val Accent: UIKitButtonStyle
            @Composable
            get() = UIKitButtonStyle.default(
                colors = UIKitButtonColors.default(
                    surface = UIKitSystemColors.controlAccentColor,
                    text = UIKitSystemColors.controlAccentTextColor,
                    border = UIKitSystemColors.controlAccentBorderColor
                )
            )

        val Ghost: UIKitButtonStyle
            @Composable
            get() = default(
                colors = UIKitButtonColors.default(
                    surface = Color.Transparent,
                    text = when (val surface = LocalUIKitBackSurface.current) {
                        is UIKitBackSurfaceType.Material -> UIKitMaterials.textOverlay.primary
                        is UIKitBackSurfaceType.Solid -> surface.color.contentColor()
                    }
                )
            )
    }
}

@Composable
fun UIKitButton(
    modifier: Modifier = Modifier,
    enabled: Boolean = true,
    style: UIKitButtonStyle = UIKitButtonStyle.Primary,
    onClick: () -> Unit,
    content: @Composable BoxScope.() -> Unit
) {
    val uiKitMotions by rememberUpdatedState(UIKitMotions)

    val backgroundColorAnimated = remember { Animatable(
        initialValue = if (enabled) style.colors.surface else style.colors.surfaceDisabled,
    ) }

    val borderColorAnimated = remember { Animatable(
        initialValue = if (enabled) style.colors.border else style.colors.borderDisabled
    ) }

    LaunchedEffect(enabled, style.colors) {
        if (style.animateEnabled) {
            backgroundColorAnimated.animateTo(
                targetValue = if (enabled) style.colors.surface else style.colors.surfaceDisabled,
                animationSpec = tween(uiKitMotions.transformRegular, easing = LinearEasing)
            )
            borderColorAnimated.animateTo(
                targetValue = if (enabled) style.colors.border else style.colors.borderDisabled,
                animationSpec = tween(uiKitMotions.transformRegular, easing = LinearEasing)
            )
        } else {
            backgroundColorAnimated.snapTo(
                targetValue = if (enabled) style.colors.surface else style.colors.surfaceDisabled
            )
            borderColorAnimated.snapTo(
                targetValue = if (enabled) style.colors.border else style.colors.borderDisabled
            )
        }
    }

    UIKitSurface(
        modifier = modifier
            .defaultMinSize(
                minWidth = 120.dp,
                minHeight = UIKitDefaultSize.interactiveHotspot
            )
            .then(if (style.border != null)
                Modifier.border(
                    width = style.border,
                    color = borderColorAnimated.value,
                    shape = style.shape)
            else Modifier),
        shape = style.shape,
        color = backgroundColorAnimated.value,
        enabled = enabled,
        onClick = onClick,
        interactionSource = style.interactionSource,
        indication = style.indication,
        interaction = style.interaction
    ) {
        Box(
            modifier = Modifier
                .padding(style.contentPadding),
            contentAlignment = Alignment.Center,
            content = content,
        )
    }
}

@Composable
fun UIKitButton(
    text: String,
    modifier: Modifier = Modifier,
    enabled: Boolean = true,
    style: UIKitButtonStyle = UIKitButtonStyle.Primary,
    onClick: () -> Unit
) = UIKitButton(
    modifier = modifier,
    enabled = enabled,
    style = style,
    onClick = onClick,
) {
    val uiKitMotions by rememberUpdatedState(UIKitMotions)

    val contentColorAnimated = remember { Animatable(
        initialValue = if (enabled) style.colors.text else style.colors.textDisabled
    ) }

    LaunchedEffect(enabled, style.colors) {
        if (style.animateEnabled) {
            contentColorAnimated.animateTo(
                targetValue = if (enabled) style.colors.text else style.colors.textDisabled,
                animationSpec = tween(uiKitMotions.transformRegular, easing = LinearEasing)
            )
        } else {
            contentColorAnimated.snapTo(
                targetValue = if (enabled) style.colors.text else style.colors.textDisabled
            )
        }
    }

    Text(
        text = text,
        style = style.textStyle,
        color = contentColorAnimated.value
    )
}

@Composable
@Suppress("ModifierParameter")
fun UIKitButton(
    symbol: UIKitSymbol,
    contentDescription: String?,
    symbolOption: UIKitSymbolOptions = UIKitSymbolOptions.default(),
    modifier: Modifier = Modifier,
    enabled: Boolean = true,
    style: UIKitButtonStyle = UIKitButtonStyle.Primary,
    onClick: () -> Unit
) = UIKitButton(
    modifier = modifier,
    enabled = enabled,
    style = style,
    onClick = onClick
) {
    UIKitIcon(
        modifier = Modifier
            .size(style.textStyle.lineHeight.value.dp),
        symbol = symbol,
        contentDescription = contentDescription,
        options = symbolOption
    )
}

@Composable
@Suppress("ModifierParameter")
fun UIKitButton(
    symbol: UIKitSymbol,
    text: String,
    contentDescription: String? = text,
    symbolOption: UIKitSymbolOptions = UIKitSymbolOptions.default(),
    modifier: Modifier = Modifier,
    enabled: Boolean = true,
    style: UIKitButtonStyle = UIKitButtonStyle.Primary,
    onClick: () -> Unit
) = UIKitButton(
    modifier = modifier,
    enabled = enabled,
    style = style,
    onClick = onClick
) {
    val uiKitMotions by rememberUpdatedState(UIKitMotions)

    val contentColorAnimated = remember { Animatable(
        initialValue = if (enabled) style.colors.text else style.colors.textDisabled
    ) }

    LaunchedEffect(enabled, style.colors) {
        if (style.animateEnabled) {
            contentColorAnimated.animateTo(
                targetValue = if (enabled) style.colors.text else style.colors.textDisabled,
                animationSpec = tween(uiKitMotions.transformRegular, easing = LinearEasing)
            )
        } else {
            contentColorAnimated.snapTo(
                targetValue = if (enabled) style.colors.text else style.colors.textDisabled
            )
        }
    }

    Row(
        verticalAlignment = Alignment.CenterVertically,
    ) {
        UIKitIcon(
            modifier = Modifier
                .size(style.textStyle.lineHeight.value.dp),
            symbol = symbol,
            contentDescription = contentDescription,
            options = symbolOption
        )

        Spacer(Modifier.width(UIKitSpacing.smallSpacing))

        Text(
            text = text,
            style = style.textStyle,
            color = contentColorAnimated.value
        )
    }
}

@Deprecated("替换为使用 UIKitButtonStyle 的重载", ReplaceWith(
    "UIKitButton( modifier = modifier, enabled = enabled, style = UIKitButtonStyle( colors = colors, shape = shape, border = border, contentPadding = contentPadding, textStyle = UIKitTypography.body, interactionSource = interactionSource, indication = indication, interaction = interaction, ), onClick = onClick, content = content )",
    "com.millentec.compose.uikit.theme.getUIKitTypography"
))
@Composable
fun UIKitButton(
    modifier: Modifier = Modifier,
    shape: UIKitShape = UIKitCircleShape,
    colors: UIKitButtonColors = UIKitButtonColors.default(),
    border: Dp? = null,
    contentPadding: PaddingValues = PaddingValues(UIKitSpacing.basicSpacing),
    enabled: Boolean = true,
    onClick: () -> Unit,
    interactionSource: MutableInteractionSource? = null,
    indication: Indication? = if (isDesktopOS()) null else UIKitInteraction.ripple(),
    interaction: UIKitInteraction? = null,
    content: @Composable BoxScope.() -> Unit
) = UIKitButton(
    modifier = modifier,
    enabled = enabled,
    style = UIKitButtonStyle(
        colors = colors,
        shape = shape,
        border = border,
        contentPadding = contentPadding,
        textStyle = UIKitTypography.body,
        interactionSource = interactionSource,
        indication = indication,
        interaction = interaction,
    ),
    onClick = onClick,
    content = content
)

@Deprecated("替换为使用 UIKitButtonStyle 的重载",
    ReplaceWith("UIKitButton( text = text, modifier = modifier, enabled = enabled, style = UIKitButtonStyle( colors = colors, shape = shape, border = border, contentPadding = contentPadding, textStyle = textStyle, interactionSource = interactionSource, indication = indication, interaction = interaction, ), onClick = onClick )")
)
@Composable
fun UIKitButton(
    text: String,
    modifier: Modifier = Modifier,
    shape: UIKitShape = UIKitCircleShape,
    colors: UIKitButtonColors = UIKitButtonColors.default(),
    border: Dp? = null,
    contentPadding: PaddingValues = PaddingValues(UIKitSpacing.basicSpacing),
    enabled: Boolean = true,
    onClick: () -> Unit,
    interactionSource: MutableInteractionSource? = null,
    indication: Indication? = if (isDesktopOS()) null else UIKitInteraction.ripple(),
    interaction: UIKitInteraction? = null,
    textStyle: TextStyle = UIKitTypography.body,
) = UIKitButton(
    text = text,
    modifier = modifier,
    enabled = enabled,
    style = UIKitButtonStyle(
        colors = colors,
        shape = shape,
        border = border,
        contentPadding = contentPadding,
        textStyle = textStyle,
        interactionSource = interactionSource,
        indication = indication,
        interaction = interaction,
    ),
    onClick = onClick
)

@Deprecated("替换为使用全新 UIKitSymbol 和 UIKitButtonStyle 的重载", ReplaceWith(
    "UIKitButton( symbol = UIKitImageVectorSymbol(icon), contentDescription = contentDescription, modifier = modifier, enabled = enabled, style = UIKitButtonStyle( colors = colors, shape = shape, border = border, contentPadding = contentPadding, textStyle = UIKitTypography.body.copy(lineHeight = maxOf(iconSize.height, iconSize.width).value.sp), interactionSource = interactionSource, indication = indication, interaction = interaction, ), onClick = onClick )",
    "com.millentec.compose.uikit.symbols.UIKitImageVectorSymbol",
    "com.millentec.compose.uikit.theme.getUIKitTypography",
    "androidx.compose.ui.unit.sp"
))
@Composable
fun UIKitButton(
    modifier: Modifier = Modifier,
    icon: ImageVector,
    iconSize: DpSize = DpSize(icon.defaultWidth, icon.defaultHeight),
    shape: UIKitShape = UIKitCircleShape,
    colors: UIKitButtonColors = UIKitButtonColors.default(),
    border: Dp? = null,
    contentPadding: PaddingValues = PaddingValues(UIKitSpacing.basicSpacing),
    enabled: Boolean = true,
    onClick: () -> Unit,
    interactionSource: MutableInteractionSource? = null,
    indication: Indication? = if (isDesktopOS()) null else UIKitInteraction.ripple(),
    interaction: UIKitInteraction? = null,
    contentDescription: String? = null,
) = UIKitButton(
    symbol = UIKitImageVectorSymbol(icon),
    contentDescription = contentDescription,
    modifier = modifier,
    enabled = enabled,
    style = UIKitButtonStyle(
        colors = colors,
        shape = shape,
        border = border,
        contentPadding = contentPadding,
        textStyle = UIKitTypography.body.copy(lineHeight = maxOf(iconSize.height, iconSize.width).value.sp),
        interactionSource = interactionSource,
        indication = indication,
        interaction = interaction,
    ),
    onClick = onClick
)

@Deprecated("替换为使用全新 UIKitSymbol 和 UIKitButtonStyle 的重载", ReplaceWith(
    "UIKitButton( modifier = modifier, enabled = enabled, symbol = UIKitImageVectorSymbol(icon), text = text, style = UIKitButtonStyle( colors = colors, shape = shape, border = border, contentPadding = contentPadding, textStyle = textStyle, interactionSource = interactionSource, indication = indication, interaction = interaction, ), onClick = onClick )",
    "com.millentec.compose.uikit.symbols.UIKitImageVectorSymbol"
))
@Composable
fun UIKitButton(
    modifier: Modifier = Modifier,
    icon: ImageVector,
    iconSize: DpSize = DpSize(icon.defaultWidth, icon.defaultHeight),
    text: String,
    shape: UIKitShape = UIKitCircleShape,
    colors: UIKitButtonColors = UIKitButtonColors.default(),
    border: Dp? = null,
    contentPadding: PaddingValues = PaddingValues(UIKitSpacing.basicSpacing),
    enabled: Boolean = true,
    onClick: () -> Unit,
    interactionSource: MutableInteractionSource? = null,
    indication: Indication? = if (isDesktopOS()) null else UIKitInteraction.ripple(),
    interaction: UIKitInteraction? = null,
    textStyle: TextStyle = UIKitTypography.body
) = UIKitButton(
    modifier = modifier,
    enabled = enabled,
    symbol = UIKitImageVectorSymbol(icon),
    text = text,
    style = UIKitButtonStyle(
        colors = colors,
        shape = shape,
        border = border,
        contentPadding = contentPadding,
        textStyle = textStyle,
        interactionSource = interactionSource,
        indication = indication,
        interaction = interaction,
    ),
    onClick = onClick
)