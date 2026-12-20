package com.millentec.compose.uikit.component.input

import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.BoxScope
import androidx.compose.runtime.Composable
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.layout.onGloballyPositioned
import androidx.compose.ui.platform.LocalDensity
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.Dp
import androidx.compose.ui.unit.DpOffset
import androidx.compose.ui.unit.IntSize
import androidx.compose.ui.unit.dp
import com.millentec.compose.uikit.component.flyout.UIKitDropdownMenu
import com.millentec.compose.uikit.component.flyout.UIKitFlyouter
import com.millentec.compose.uikit.component.layout.UIKitMenuColors
import com.millentec.compose.uikit.foundation.graphics.UIKitAcrylicMaterialState
import com.millentec.compose.uikit.foundation.helper.LocalUIKitClientAreaHelper
import com.millentec.compose.uikit.foundation.helper.positionInClient
import com.millentec.compose.uikit.foundation.layout.UIKitMenuScope
import com.millentec.compose.uikit.theme.UIKitAcrylicMaterial
import com.millentec.compose.uikit.theme.token.UIKitShape
import com.millentec.compose.uikit.theme.token.UIKitShapes
import com.millentec.compose.uikit.theme.token.UIKitSpacing

@Composable
@Preview
private fun Preview() {
    UIKitFlyouter {

    }
}

@Composable
fun UIKitDropdown(
    modifier: Modifier = Modifier,
    expanded: Boolean,
    shape: UIKitShape = UIKitShapes.card,
    maxLength: Dp = 360.dp,
    minWidth: Dp = 200.dp,
    offset: DpOffset = DpOffset.Zero,
    onDismissRequest: (() -> Unit)? = null,
    colors: UIKitMenuColors = UIKitMenuColors.default(),
    appearPosition: Alignment? = null,
    acrylicEnabled: Boolean = false,
    acrylicMaterial: UIKitAcrylicMaterial? = null,
    acrylicState: UIKitAcrylicMaterialState? = null,
    border: Dp? = 1.dp,
    clickableContent: @Composable BoxScope.() -> Unit,
    content: @Composable UIKitMenuScope.() -> Unit
) {
    val areaHelper = LocalUIKitClientAreaHelper.current
    val uikitSpacing = UIKitSpacing

    val position = remember { mutableStateOf(Offset.Zero) }
    val buttonSize = remember { mutableStateOf(IntSize.Zero) }
    val contentSize = remember { mutableStateOf(IntSize.Zero) }
    val densityDpi = LocalDensity.current.density
    val rootSize = remember { mutableStateOf(IntSize.Zero) }

    Box(
        modifier = modifier
            .onGloballyPositioned {
                if (it.isAttached) {
                    position.value = it.positionInClient(areaHelper)
                    buttonSize.value = it.size
                }
            },
        content = clickableContent
    )

    UIKitDropdownMenu(
        expanded = expanded,
        colors = colors,
        border = border,
        acrylicEnabled = acrylicEnabled,
        acrylicMaterial = acrylicMaterial,
        acrylicState = acrylicState,
        shape = shape,
        maxLength = maxLength,
        minWidth = minWidth,
        alignment = Alignment.TopStart,
        appearPosition = appearPosition ?: (if (rootSize.value.height -(position.value.y + buttonSize.value.height + (uikitSpacing.mediumSpacing * densityDpi).value) >= contentSize.value.height)
            Alignment.TopCenter
        else Alignment.BottomCenter),
        offset = { root, content ->
            rootSize.value = root
            contentSize.value = content
            DpOffset(
                x = (position.value.x / densityDpi).dp - (if (rootSize.value.width - position.value.x >= contentSize.value.width) 0.dp
                else ((contentSize.value.width - buttonSize.value.width) / densityDpi).dp),
                y = (position.value.y / densityDpi).dp + (
                        if (rootSize.value.height -(position.value.y + buttonSize.value.height + (uikitSpacing.mediumSpacing * densityDpi).value) >= contentSize.value.height)
                            ((buttonSize.value.height / densityDpi).dp + uikitSpacing.mediumSpacing)
                            else (-(contentSize.value.height / densityDpi).dp - uikitSpacing.mediumSpacing)
                )
            ) + offset
        },
        onDismissRequest = onDismissRequest,
        content = content
    )
}