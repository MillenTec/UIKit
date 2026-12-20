package com.millentec.compose.uikit.component.info

import androidx.compose.animation.AnimatedVisibility
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.material3.Icon
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.ReadOnlyComposable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.TextStyle
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import com.millentec.compose.uikit.component.media.UIKitIcon
import com.millentec.compose.uikit.component.media.UIKitSymbolOptions
import com.millentec.compose.uikit.foundation.graphics.shadowUIKit
import com.millentec.compose.uikit.foundation.helper.UIKitInteraction
import com.millentec.compose.uikit.foundation.helper.asGlyphSize
import com.millentec.compose.uikit.foundation.helper.clickableUIKit
import com.millentec.compose.uikit.foundation.isDesktopOS
import com.millentec.compose.uikit.icons.fluenticons.FluentIcons
import com.millentec.compose.uikit.icons.fluenticons.regular.dp20.Dismiss
import com.millentec.compose.uikit.symbols.UIKitSymbol
import com.millentec.compose.uikit.symbols.draw.UIKitSymbolStyle
import com.millentec.compose.uikit.theme.*
import com.millentec.compose.uikit.theme.token.*

@Composable
@Preview
private fun Preview() {
    UIKitTheme(UIKitLight) {
        Column(
            modifier = Modifier
                .background(UIKitSystemColors.applicationBackgroundColor)
                .padding(UIKitSpacing.mediumSpacing)
        ) {
            UIKitInfoCard(
                modifier = Modifier.fillMaxWidth(),
                style = UIKitInfoCardStyle.Info,
                header = "Info",
                body = "This the body."
            )

            Spacer(Modifier.height(UIKitSpacing.basicSpacing))

            UIKitInfoCard(
                modifier = Modifier.fillMaxWidth(),
                style = UIKitInfoCardStyle.Accent,
                header = "Highlight Info",
                body = "This the body."
            )

            Spacer(Modifier.height(UIKitSpacing.basicSpacing))

            UIKitInfoCard(
                modifier = Modifier.fillMaxWidth(),
                style = UIKitInfoCardStyle.Success,
                header = "Success",
                body = "This the body."
            )

            Spacer(Modifier.height(UIKitSpacing.basicSpacing))

            UIKitInfoCard(
                modifier = Modifier.fillMaxWidth(),
                style = UIKitInfoCardStyle.Warning,
                header = "Warning",
                body = "This the body."
            )

            Spacer(Modifier.height(UIKitSpacing.basicSpacing))

            UIKitInfoCard(
                modifier = Modifier.fillMaxWidth(),
                style = UIKitInfoCardStyle.Error,
                header = "Error",
                body = "This the body."
            )
        }
    }
}

data class UIKitInfoCardStyle(
    val surface: Color,
    val header: Color,
    val body: Color,
    val dismiss: Color,
    val symbol: UIKitSymbol?,
    val symbolOptions: UIKitSymbolOptions?
) {
    companion object {
        @Composable
        @ReadOnlyComposable
        fun default(
            surface: Color = UIKitSystemColors.cardSurfaceColor,
            header: Color = UIKitSystemColors.headerTextColor,
            body: Color = UIKitColors.text.primary,
            dismiss: Color = UIKitColors.text.primary,
            symbol: UIKitSymbol? = TODO("Info Symbol"),
            symbolOptions: UIKitSymbolOptions? = UIKitSymbolOptions(
                symbolStyle = UIKitSymbolStyle.Monochrome(UIKitColors.text.primary),
                symbolEffect = null,
                weight = 1f
            )
        ) = UIKitInfoCardStyle(
            surface = surface,
            header = header,
            body = body,
            dismiss = dismiss,
            symbol = symbol,
            symbolOptions = symbolOptions
        )

        val Info: UIKitInfoCardStyle
            @Composable @ReadOnlyComposable get() = default(
                symbol = TODO("Info Symbol"),
                symbolOptions = UIKitSymbolOptions(
                    symbolStyle = UIKitSymbolStyle.Hierarchical(UIKitColors.semantics.accent.primary),
                    symbolEffect = null,
                    weight = 1f
                )
            )

        val Accent: UIKitInfoCardStyle
            @Composable @ReadOnlyComposable get() = default(
                surface = UIKitColors.semantics.accent.fourth,
                header = UIKitColors.semantics.accent.primary,
                body = UIKitColors.text.primary,
                dismiss = UIKitColors.text.primary,
                symbol = TODO("Info Symbol Filled"),
                symbolOptions = UIKitSymbolOptions(
                    symbolStyle = UIKitSymbolStyle.Hierarchical(UIKitColors.semantics.accent.primary),
                    symbolEffect = null,
                    weight = 1f
                )
            )

        val Success: UIKitInfoCardStyle
            @Composable @ReadOnlyComposable get() = default(
                surface = UIKitColors.semantics.positive.fourth,
                header = UIKitColors.semantics.positive.primary,
                body = UIKitColors.text.primary,
                dismiss = UIKitColors.text.primary,
                symbol = TODO("Checkmark Symbol Filled"),
                symbolOptions = UIKitSymbolOptions(
                    symbolStyle = UIKitSymbolStyle.Hierarchical(UIKitColors.semantics.positive.primary),
                    symbolEffect = null,
                    weight = 1f
                )
            )

        val Warning: UIKitInfoCardStyle
            @Composable @ReadOnlyComposable get() = default(
                surface = UIKitColors.semantics.warning.fourth,
                header = UIKitColors.semantics.warning.primary,
                body = UIKitColors.text.primary,
                dismiss = UIKitColors.text.primary,
                symbol = TODO("Warning Symbol Filled"),
                symbolOptions = UIKitSymbolOptions(
                    symbolStyle = UIKitSymbolStyle.Hierarchical(UIKitColors.semantics.warning.primary),
                    symbolEffect = null,
                    weight = 1f
                )
            )

        val Error: UIKitInfoCardStyle
            @Composable @ReadOnlyComposable get() = default(
                surface = UIKitColors.semantics.negative.fourth,
                header = UIKitColors.semantics.negative.primary,
                body = UIKitColors.text.primary,
                dismiss = UIKitColors.text.primary,
                symbol = TODO("Dismiss Symbol"),
                symbolOptions = UIKitSymbolOptions(
                    symbolStyle = UIKitSymbolStyle.Hierarchical(UIKitColors.semantics.negative.primary),
                    symbolEffect = null,
                    weight = 1f
                )
            )
    }
}

@Composable
fun UIKitInfoCard(
    modifier: Modifier = Modifier,
    style: UIKitInfoCardStyle = UIKitInfoCardStyle.Info,
    shadow: List<UIKitShadowSchema>? = UIKitElevations.shadowL1,
    header: String,
    clickable: Boolean = false,
    onClick: () -> Unit = {},
    visible: Boolean = true,
    closeable: Boolean = true,
    onCloseRequest: () -> Unit = {},
    shape: UIKitShape = UIKitShapes.card,
    contentPadding: PaddingValues = PaddingValues(UIKitSpacing.mediumSpacing),
    body: (@Composable BoxScope.() -> Unit)? = null,
) {
    AnimatedVisibility(
        visible = visible,
    ) {
        Box {
            Column(
                modifier = modifier
                    .clip(shape)
                    .then(
                        if (shadow != null) {
                            Modifier.shadowUIKit(
                                shadow = shadow,
                                shape = shape
                            )
                        } else Modifier
                    )
                    .background(style.surface)
                    .clickableUIKit(
                        enabled = clickable,
                        onClick = onClick,
                        indication = if (isDesktopOS()) null else UIKitInteraction.ripple()
                    )
                    .padding(contentPadding)
            ) {
                Row(
                    verticalAlignment = Alignment.CenterVertically,
                ) {
                    if (style.symbol != null) {
                        UIKitIcon(
                            modifier = Modifier
                                .size(UIKitTypography.body.asGlyphSize()),
                            symbol = style.symbol,
                            contentDescription = TODO("添加本地化"),
                            options = style.symbolOptions ?: UIKitSymbolOptions.default()
                        )
                    }

                    Spacer(Modifier.width(UIKitSpacing.basicSpacing))

                    Text(
                        text = header,
                        style = UIKitTypography.headline,
                        color = style.header
                    )
                }

                if (body != null) {
                    Spacer(Modifier.height(UIKitSpacing.smallSpacing))

                    Row {
                        Spacer(Modifier.width(UIKitTypography.body.lineHeight.value.dp + UIKitSpacing.basicSpacing))
                        Box(
                            content = body
                        )
                    }
                }
            }

            if (closeable) {
                Row {
                    Spacer(Modifier.weight(1f))

                    Box(
                        modifier = Modifier
                            .padding(UIKitSpacing.basicSpacing)
                            .clip(
                                UIKitRoundedCornerShape(
                                    maxOf(shape.topEnd - UIKitSpacing.basicSpacing, UIKitShapes.regular.topEnd)
                                )
                            )
                            .size(
                                (contentPadding.calculateTopPadding() - UIKitSpacing.basicSpacing) * 2 + UIKitTypography.body.lineHeight.value.dp
                            )
                            .clickableUIKit(
                                onClick = onCloseRequest,
                                indication = if (isDesktopOS()) null else UIKitInteraction.ripple()
                            ),
                        contentAlignment = Alignment.Center
                    ) {
                        Icon(
                            modifier = Modifier
                                .size(20.dp),
                            imageVector = FluentIcons.Dismiss,
                            contentDescription = "Close Info Bar",
                            tint = UIKitColors.text.primary
                        )
                    }
                }
            }
        }
    }
}

@Composable
fun UIKitInfoCard(
    modifier: Modifier = Modifier,
    style: UIKitInfoCardStyle = UIKitInfoCardStyle.Info,
    shadow: List<UIKitShadowSchema>? = UIKitElevations.shadowL1,
    header: String,
    clickable: Boolean = false,
    onClick: () -> Unit = {},
    visible: Boolean = true,
    closeable: Boolean = true,
    onCloseRequest: () -> Unit = {},
    shape: UIKitShape = UIKitShapes.card,
    contentPadding: PaddingValues = PaddingValues(UIKitSpacing.mediumSpacing),
    body: String,
    textStyle: TextStyle = UIKitTypography.footnote
) = UIKitInfoCard(
    modifier = modifier,
    style = style,
    shadow = shadow,
    header = header,
    clickable = clickable,
    onClick = onClick,
    visible = visible,
    closeable = closeable,
    onCloseRequest = onCloseRequest,
    shape = shape,
    contentPadding = contentPadding
) {
    Text(
        text = body,
        style = textStyle,
        color = UIKitColors.text.primary
    )
}