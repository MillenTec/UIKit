package com.millentec.compose.uikit.component.layout

import androidx.compose.animation.animateContentSize
import androidx.compose.animation.core.FastOutSlowInEasing
import androidx.compose.animation.core.tween
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.verticalScroll
import androidx.compose.runtime.*
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.Dp
import androidx.compose.ui.unit.dp
import com.millentec.compose.uikit.foundation.graphics.UIKitAcrylicMaterialState
import com.millentec.compose.uikit.foundation.graphics.acrylicMaterial
import com.millentec.compose.uikit.foundation.layout.UIKitMenuScope
import com.millentec.compose.uikit.icons.fluenticons.FluentIcons
import com.millentec.compose.uikit.icons.fluenticons.regular.dp20.Accessibility
import com.millentec.compose.uikit.icons.fluenticons.regular.dp20.Text
import com.millentec.compose.uikit.theme.UIKitAcrylicMaterial
import com.millentec.compose.uikit.theme.UIKitColors
import com.millentec.compose.uikit.theme.UIKitMaterials
import com.millentec.compose.uikit.theme.UIKitSystemColors
import com.millentec.compose.uikit.theme.token.UIKitMotions
import com.millentec.compose.uikit.theme.token.UIKitShape
import com.millentec.compose.uikit.theme.token.UIKitShapes
import com.millentec.compose.uikit.theme.token.UIKitSpacing

@Composable
@Preview
private fun Preview() {
    UIKitVerticalMenu {
        TextWithIcon(FluentIcons.Accessibility, "Option 1", onClick = {})
        Divider()
        Text("Option 2", onClick = {}, background = UIKitColors.semantics.positive.fourth)
        Icon(FluentIcons.Text, onClick = {}, contentDescription = null)
    }
}

data class UIKitMenuColors(
    val surface: Color,
    val border: Color,
    val item: Color,
    val itemText: Color,
    val itemBorder: Color,
    val itemDisabled: Color,
    val itemTextDisabled: Color,
    val itemBorderDisabled: Color,
    val divider: Color
) {
    companion object {
        @Composable
        @ReadOnlyComposable
        fun default(
            surface: Color = UIKitSystemColors.cardSurfaceColor,
            border: Color = UIKitSystemColors.cardBorderColor,
            item: Color = Color.Transparent,
            itemText: Color = UIKitSystemColors.controlTextColor,
            itemBorder: Color = Color.Transparent,
            itemDisabled: Color = Color.Transparent,
            itemTextDisabled: Color = UIKitSystemColors.controlDisabledTextColor,
            itemBorderDisabled: Color = Color.Transparent,
            divider: Color = UIKitSystemColors.separatorColor
        ): UIKitMenuColors {
            return UIKitMenuColors(
                surface = surface,
                border = border,
                item = item,
                itemText = itemText,
                itemBorder = itemBorder,
                itemDisabled = itemDisabled,
                itemTextDisabled = itemTextDisabled,
                itemBorderDisabled = itemBorderDisabled,
                divider = divider
            )
        }

        val Flyout: UIKitMenuColors
            @Composable @ReadOnlyComposable get() = UIKitMenuColors.default(
                surface = UIKitSystemColors.controlSurfaceColor,
                border = UIKitSystemColors.controlSurfaceColor,
            )

        val Material: UIKitMenuColors
            @Composable @ReadOnlyComposable get() = default(
                surface = Color.Transparent,
                border = UIKitMaterials.strokeOverlay.primary,
                divider = UIKitMaterials.strokeOverlay.primary
            )
    }
}

val LocalUIKitMenuColors = staticCompositionLocalOf <UIKitMenuColors> { error("No UIKitMenu control provides it.") }

@Composable
fun UIKitVerticalMenu(
    modifier: Modifier = Modifier,
    maxLength: Dp = (-1).dp,
    minWidth: Dp = 200.dp,
    colors: UIKitMenuColors = UIKitMenuColors.default(),
    shape: UIKitShape = UIKitShapes.card,
    border: Dp? = null,
    acrylicEnabled: Boolean = false,
    acrylicMaterial: UIKitAcrylicMaterial? = null,
    acrylicState: UIKitAcrylicMaterialState? = null,
    contentPadding: PaddingValues = PaddingValues(UIKitSpacing.smallSpacing),
    content: @Composable UIKitMenuScope.() -> Unit
) {
    CompositionLocalProvider(LocalUIKitMenuColors provides colors) {
        Column(
            modifier = modifier
                .clip(shape)
                .background(colors.surface)
                .then(if (border != null) {
                    Modifier.border(border, colors.border)
                } else Modifier)
                .defaultMinSize(minWidth = minWidth)
                .width(IntrinsicSize.Max)
                .then(
                    if (maxLength != (-1).dp) {
                        Modifier.heightIn(max = maxLength)
                    } else Modifier
                )
                .then(if (acrylicMaterial != null && acrylicState != null) {
                    Modifier.acrylicMaterial(
                        state = acrylicState,
                        acrylicMaterial = acrylicMaterial,
                        shape = shape,
                        enabled = acrylicEnabled
                    )
                } else Modifier)
                .verticalScroll(rememberScrollState())
                .padding(contentPadding)
                .animateContentSize(
                    animationSpec = tween(UIKitMotions.motionRegular, easing = FastOutSlowInEasing)
                ),
            verticalArrangement = Arrangement.spacedBy(contentPadding.calculateTopPadding())
        ) {
            val scope = remember { UIKitMenuScope() }
            scope.content()
        }
    }
}