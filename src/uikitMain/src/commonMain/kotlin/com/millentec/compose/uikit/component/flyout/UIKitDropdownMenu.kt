package com.millentec.compose.uikit.component.flyout

import androidx.compose.animation.core.VisibilityThreshold
import androidx.compose.animation.core.spring
import androidx.compose.animation.expandIn
import androidx.compose.animation.shrinkOut
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.layout.onGloballyPositioned
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.Dp
import androidx.compose.ui.unit.DpOffset
import androidx.compose.ui.unit.IntSize
import androidx.compose.ui.unit.dp
import com.millentec.compose.uikit.component.layout.UIKitMenuColors
import com.millentec.compose.uikit.component.layout.UIKitVerticalMenu
import com.millentec.compose.uikit.foundation.graphics.UIKitAcrylicMaterialState
import com.millentec.compose.uikit.foundation.graphics.shadowUIKit
import com.millentec.compose.uikit.foundation.helper.LocalUIKitClientAreaHelper
import com.millentec.compose.uikit.foundation.helper.positionInClient
import com.millentec.compose.uikit.foundation.layout.UIKitMenuScope
import com.millentec.compose.uikit.icons.fluenticons.FluentIcons
import com.millentec.compose.uikit.icons.fluenticons.regular.dp20.Accessibility
import com.millentec.compose.uikit.icons.fluenticons.regular.dp20.Text
import com.millentec.compose.uikit.theme.UIKitAcrylicMaterial
import com.millentec.compose.uikit.theme.UIKitElevations
import com.millentec.compose.uikit.theme.UIKitMaterials
import com.millentec.compose.uikit.theme.UIKitShadowSchema
import com.millentec.compose.uikit.theme.token.UIKitMotions
import com.millentec.compose.uikit.theme.token.UIKitShape
import com.millentec.compose.uikit.theme.token.UIKitShapes
import com.millentec.compose.uikit.theme.token.UIKitSpacing

@Composable
@Preview
private fun Preview() {
    UIKitFlyouter {
        Box(
            modifier = Modifier
                .fillMaxSize(),
            contentAlignment = Alignment.Center,
        ) {
            UIKitDropdownMenu(
                expanded = true,
                onDismissRequest = {}
            ) {
                TextWithIcon(FluentIcons.Accessibility, "Option 1", onClick = {})
                Text("Option 2", onClick = {})
                Icon(FluentIcons.Text, onClick = {}, contentDescription = null)
            }
        }
    }
}

@Composable
fun UIKitDropdownMenu(
    modifier: Modifier = Modifier,
    expanded: Boolean,
    maxLength: Dp = (-1).dp,
    minWidth: Dp = 200.dp,
    acrylicEnabled: Boolean = false,
    acrylicMaterial: UIKitAcrylicMaterial? = UIKitMaterials.regular,
    acrylicState: UIKitAcrylicMaterialState? = null,
    colors: UIKitMenuColors = if (acrylicEnabled && acrylicMaterial != null && acrylicState != null)
        UIKitMenuColors.Material
    else UIKitMenuColors.Flyout,
    shape: UIKitShape = UIKitShapes.card,
    border: Dp? = 1.dp,
    contentPadding: PaddingValues = PaddingValues(UIKitSpacing.smallSpacing),
    alignment: Alignment = Alignment.Center,
    offset: (IntSize, IntSize) -> DpOffset = { _, _ -> DpOffset.Zero },
    onDismissRequest: (() -> Unit)? = null,
    appearPosition: Alignment = Alignment.BottomEnd,
    shadow: List<UIKitShadowSchema>? = UIKitElevations.shadowL1,
    content: @Composable UIKitMenuScope.() -> Unit
) {
    val positionOnRoot = remember { mutableStateOf(Offset.Zero) }
    val areaHelper = LocalUIKitClientAreaHelper.current

    LaunchedEffect(positionOnRoot.value) {
        acrylicState?.invalidate()
    }

    UIKitPopup(
        modifier = Modifier
            .then(if (shadow != null) {
                Modifier.shadowUIKit(
                    shape = shape,
                    shadow = shadow
                )
            } else Modifier)
            .clip(shape)
            .onGloballyPositioned {
                if (it.isAttached)
                    positionOnRoot.value = it.positionInClient(areaHelper)
            },
        alignment = alignment,
        offset = offset,
        animateAlignment = appearPosition,
        visible = expanded,
        enter = expandIn(
            expandFrom = appearPosition,
            animationSpec = spring(
                stiffness = UIKitMotions.regularSpringStiffness * 2,
                visibilityThreshold = IntSize.VisibilityThreshold
            ),
            initialSize = {
                when (appearPosition) {
                    Alignment.TopCenter, Alignment.BottomCenter -> {
                        IntSize(width = it.width, height = 0)
                    }

                    Alignment.CenterStart, Alignment.CenterEnd -> {
                        IntSize(width = 0, height = it.height)
                    }

                    else -> IntSize.Zero
                }
            }
        ),
        exit = shrinkOut(
            shrinkTowards = appearPosition,
            animationSpec = spring(
                stiffness = UIKitMotions.regularSpringStiffness * 2,
                visibilityThreshold = IntSize.VisibilityThreshold
            ),
            targetSize = {
                when (appearPosition) {
                    Alignment.TopCenter, Alignment.BottomCenter -> {
                        IntSize(width = it.width, height = 0)
                    }

                    Alignment.CenterStart, Alignment.CenterEnd -> {
                        IntSize(width = 0, height = it.height)
                    }

                    else -> IntSize.Zero
                }
            }
        ),
        onDismissRequest = onDismissRequest,
        options = UIKitFlyoutOptions(
            dismissOnClickOutside = expanded
        )
    ) {
        UIKitVerticalMenu(
            modifier = modifier,
            maxLength = maxLength,
            minWidth = minWidth,
            colors = colors,
            border = border,
            contentPadding = contentPadding,
            acrylicEnabled = acrylicEnabled,
            acrylicMaterial = acrylicMaterial,
            acrylicState = acrylicState,
            content = content
        )
    }
}