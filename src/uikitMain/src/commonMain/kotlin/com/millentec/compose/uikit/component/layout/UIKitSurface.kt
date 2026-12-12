package com.millentec.compose.uikit.component.layout

import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.Indication
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.interaction.MutableInteractionSource
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.size
import androidx.compose.runtime.Composable
import androidx.compose.runtime.remember
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.tooling.preview.Preview
import com.millentec.compose.uikit.foundation.graphics.UIKitAcrylicMaterialState
import com.millentec.compose.uikit.foundation.graphics.acrylicMaterial
import com.millentec.compose.uikit.foundation.graphics.shadowUIKit
import com.millentec.compose.uikit.foundation.helper.UIKitInteraction
import com.millentec.compose.uikit.foundation.helper.clickableUIKit
import com.millentec.compose.uikit.theme.UIKitAcrylicMaterial
import com.millentec.compose.uikit.theme.UIKitMaterials
import com.millentec.compose.uikit.theme.UIKitShadowSchema
import com.millentec.compose.uikit.theme.UIKitSystemColors
import com.millentec.compose.uikit.theme.token.UIKitCircleShape
import com.millentec.compose.uikit.theme.token.UIKitDefaultSize
import com.millentec.compose.uikit.theme.token.UIKitRectangleShape
import com.millentec.compose.uikit.theme.token.UIKitShape

@Composable
@Preview
private fun Preview() {
    UIKitSurface(
        modifier = Modifier.size(UIKitDefaultSize.interactiveHotspot),
        shape = UIKitCircleShape,
        onClick = {}
    ) {

    }
}

@Composable
fun UIKitSurface(
    onClick: () -> Unit,
    modifier: Modifier = Modifier,
    enabled: Boolean = true,
    shape: UIKitShape = UIKitRectangleShape,
    color: Color = UIKitSystemColors.controlSurfaceColor,
    shadow: List<UIKitShadowSchema>? = null,
    acrylicEffectEnabled: Boolean = false,
    acrylicMaterialState: UIKitAcrylicMaterialState? = null,
    acrylicMaterial: UIKitAcrylicMaterial = UIKitMaterials.regular,
    border: BorderStroke? = null,
    interactionSource: MutableInteractionSource? = null,
    indication: Indication? = UIKitInteraction.ripple(),
    interaction: UIKitInteraction? = null,
    contentAlignment: Alignment = Alignment.Center,
    content: @Composable () -> Unit
) {
    val interactionSource = interactionSource ?: remember { MutableInteractionSource() }

    Box(
        modifier = modifier
            .then(
                if (shadow != null)
                    Modifier.shadowUIKit(shape, shadow)
                else Modifier
            )
            .clickableUIKit(
                enabled = enabled,
                onClick = onClick,
                interactionSource = interactionSource,
                indication = indication,
                interaction = interaction,
                shape = shape
            )
            .clip(shape)
            .background(color)
            .then(if (acrylicEffectEnabled && acrylicMaterialState != null) {
                Modifier.acrylicMaterial(
                    acrylicMaterialState,
                    shape = shape,
                    acrylicMaterial = acrylicMaterial,
                )
            } else Modifier),
        propagateMinConstraints = true
    ) {
        Box(
            modifier = Modifier
                .then(
                    if (border != null)
                        Modifier.border(border)
                    else Modifier
                ),
            contentAlignment = contentAlignment,
        ) {
            content()
        }
    }
}

@Composable
fun UIKitSurface(
    modifier: Modifier = Modifier,
    shape: UIKitShape = UIKitRectangleShape,
    color: Color = UIKitSystemColors.controlSurfaceColor,
    shadow: List<UIKitShadowSchema>? = null,
    border: BorderStroke? = null,
    content: @Composable () -> Unit
) = UIKitSurface(
    onClick = {},
    modifier = modifier,
    enabled = false,
    shape = shape,
    color = color,
    shadow = shadow,
    border = border,
    interactionSource = null,
    indication = null,
    content = content
)

@Composable
fun UIKitSurface(
    modifier: Modifier = Modifier,
    shape: UIKitShape = UIKitRectangleShape,
    color: Color = UIKitSystemColors.controlSurfaceColor,
    shadow: List<UIKitShadowSchema>? = null,
    border: BorderStroke? = null
) = UIKitSurface(
    modifier = modifier,
    shape = shape,
    color = color,
    shadow = shadow,
    border = border,
    content = {}
)
