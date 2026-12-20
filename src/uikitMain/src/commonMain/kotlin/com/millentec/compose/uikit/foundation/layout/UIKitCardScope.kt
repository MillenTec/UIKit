package com.millentec.compose.uikit.foundation.layout

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.material3.HorizontalDivider
import androidx.compose.material3.Icon
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.unit.Dp
import androidx.compose.ui.unit.dp
import com.millentec.compose.uikit.component.layout.LocalUIKitCardColors
import com.millentec.compose.uikit.component.layout.UIKitCardColors
import com.millentec.compose.uikit.component.media.UIKitIcon
import com.millentec.compose.uikit.component.media.UIKitSymbolOptions
import com.millentec.compose.uikit.foundation.helper.UIKitInteraction
import com.millentec.compose.uikit.foundation.helper.clickableUIKit
import com.millentec.compose.uikit.foundation.isDesktopOS
import com.millentec.compose.uikit.icons.fluenticons.FluentIcons
import com.millentec.compose.uikit.icons.fluenticons.regular.dp20.ChevronArrowRight
import com.millentec.compose.uikit.symbols.UIKitImageVectorSymbol
import com.millentec.compose.uikit.symbols.UIKitSymbol
import com.millentec.compose.uikit.symbols.draw.UIKitSymbolStyle
import com.millentec.compose.uikit.theme.UIKitColors
import com.millentec.compose.uikit.theme.UIKitSystemColors
import com.millentec.compose.uikit.theme.token.UIKitDefaultSize
import com.millentec.compose.uikit.theme.token.UIKitSpacing
import com.millentec.compose.uikit.theme.token.UIKitTypography

class UIKitCardScope {
    @Deprecated("使用适用于 UIKitSymbols 的重载替换")
    @Composable
    fun SettingCard(
        modifier: Modifier = Modifier,
        title: String,
        onClick: () -> Unit,
        enabled: Boolean = true,
        icon: ImageVector? = null,
        iconColor: Color = LocalUIKitCardColors.current.text,
        description: String? = null,
        background: Color = LocalUIKitCardColors.current.surface,
        contentPadding: PaddingValues = PaddingValues(UIKitSpacing.cardPadding),
        content: @Composable BoxScope.() -> Unit = {
            Icon(
                modifier = Modifier
                    .size(UIKitTypography.footnote.lineHeight.value.dp),
                imageVector = FluentIcons.ChevronArrowRight,
                contentDescription = null,
                tint = UIKitColors.text.primary
            )
        }
    ) = SettingCard(
        modifier = modifier,
        title = title,
        colors = LocalUIKitCardColors.current,
        clickable = true,
        onClick = onClick,
        enabled = enabled,
        symbol = icon?.let { UIKitImageVectorSymbol(it) },
        symbolOptions = UIKitSymbolOptions.default(symbolStyle = UIKitSymbolStyle.Monochrome(iconColor)),
        description = description,
        contentPadding = contentPadding,
        actionSymbol = null,
        content = content
    )

    @Composable
    fun SettingCard(
        modifier: Modifier = Modifier,
        title: String,
        colors: UIKitCardColors = LocalUIKitCardColors.current,
        clickable: Boolean = true,
        onClick: (() -> Unit)? = null,
        enabled: Boolean = true,
        symbol: UIKitSymbol? = null,
        symbolOptions: UIKitSymbolOptions = UIKitSymbolOptions.default(),
        description: String? = null,
        contentPadding: PaddingValues = PaddingValues(UIKitSpacing.cardPadding),
        actionSymbol: UIKitSymbol? = null,
        actionSymbolOptions: UIKitSymbolOptions? = UIKitSymbolOptions.default(),
        actionDescription: String? = null,
        content: (@Composable BoxScope.() -> Unit)? = null
    ) {
        Box(
            modifier = modifier
                .defaultMinSize(minHeight = UIKitDefaultSize.interactiveHotspot),
            propagateMinConstraints = true
        ) {
            Row(
                modifier = Modifier
                    .fillMaxWidth()
                    .background(colors.surface)
                    .then(if (clickable && onClick != null) {
                        Modifier.clickableUIKit(
                            onClick = onClick,
                            enabled = enabled && clickable,
                            indication = if (isDesktopOS()) null else UIKitInteraction.ripple()
                        )
                    } else Modifier)
                    .padding(contentPadding),
                verticalAlignment = Alignment.CenterVertically,
            ) {
                if (symbol != null) {
                    UIKitIcon(
                        modifier = Modifier
                            .size(
                                if (description == null) UIKitTypography.body.lineHeight.value.dp
                                else UIKitTypography.title.lineHeight.value.dp
                            ),
                        symbol = symbol,
                        options = symbolOptions,
                        contentDescription = title
                    )

                    Spacer(Modifier.width(UIKitSpacing.basicSpacing))
                }

                Column(
                    modifier = Modifier
                        .weight(1f)
                ) {
                    Text(
                        text = title,
                        style = UIKitTypography.body,
                        color = UIKitColors.text.primary
                    )

                    if (description != null) {
                        Text(
                            text = description,
                            style = UIKitTypography.footnote,
                            color = UIKitColors.text.secondary
                        )
                    }
                }

                Spacer(Modifier.width(UIKitSpacing.itemSpacing))

                content?.let {
                    Box(
                        contentAlignment = Alignment.Center,
                        content = it
                    )
                }

                Spacer(Modifier.width(UIKitSpacing.itemSpacing))

                if (actionSymbol != null && actionSymbolOptions != null) {
                    UIKitIcon(
                        modifier = Modifier
                            .size(UIKitTypography.body.lineHeight.value.dp),
                        symbol = actionSymbol,
                        contentDescription = actionDescription,
                        options = actionSymbolOptions
                    )
                }
            }
        }
    }

    @Composable
    fun Divider(
        color: Color = UIKitSystemColors.separatorColor,
        lineWidth: Dp = 1.dp,
    ) {
        HorizontalDivider(
            color = color,
            thickness = lineWidth,
        )
    }

    @Composable
    fun Item(
        content: @Composable () -> Unit
    ) {
        content()
    }
}