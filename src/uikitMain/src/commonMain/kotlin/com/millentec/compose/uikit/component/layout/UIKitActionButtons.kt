package com.millentec.compose.uikit.component.layout

import androidx.compose.animation.animateContentSize
import androidx.compose.animation.core.spring
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.defaultMinSize
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.layout.onSizeChanged
import androidx.compose.ui.platform.LocalDensity
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.Dp
import androidx.compose.ui.unit.DpSize
import androidx.compose.ui.unit.dp
import com.millentec.compose.uikit.foundation.graphics.UIKitAcrylicMaterialState
import com.millentec.compose.uikit.foundation.graphics.acrylicMaterial
import com.millentec.compose.uikit.foundation.graphics.shadowUIKit
import com.millentec.compose.uikit.foundation.layout.UIKitHActionButtonsScope
import com.millentec.compose.uikit.theme.UIKitAcrylicMaterial
import com.millentec.compose.uikit.theme.UIKitElevations
import com.millentec.compose.uikit.theme.UIKitShadowSchema
import com.millentec.compose.uikit.theme.UIKitSystemColors
import com.millentec.compose.uikit.theme.token.UIKitCircleShape
import com.millentec.compose.uikit.theme.token.UIKitDefaultSize
import com.millentec.compose.uikit.theme.token.UIKitMotions
import com.millentec.compose.uikit.theme.token.UIKitShape

@Composable
@Preview
private fun Preview() {
//    UIKitHActionButtons(
//
//    ) {
//        Button(
//            symbol = UIKitSymbols.systemUI.Home,
//            contentDescription = "Home",
//            onClick = { }
//        )
//
//        SearchBar(
//            watermark = "Search...",
//            onSearch = {}
//        )
//    }
}

@Composable
fun UIKitHActionButtons(
    modifier: Modifier = Modifier,
    minWidth: Dp = UIKitDefaultSize.interactiveHotspot,
    acrylicEnabled: Boolean = false,
    acrylicMaterial: UIKitAcrylicMaterial? = null,
    acrylicState: UIKitAcrylicMaterialState? = null,
    shape: UIKitShape = UIKitCircleShape,
    shadow: List<UIKitShadowSchema>? = UIKitElevations.shadowL2,
    horizontalArrangement: Arrangement.Horizontal = Arrangement.Start,
    content: @Composable UIKitHActionButtonsScope.() -> Unit
) {
    val contentScope = UIKitHActionButtonsScope()
    contentScope.content()

    val densityDpi = LocalDensity.current.density
    val rootSize = remember { mutableStateOf(DpSize.Zero) }

    Row(
        modifier = modifier
            .defaultMinSize(minHeight = minWidth)
            .then(if (shadow != null) {
                Modifier.shadowUIKit(
                    shape = shape,
                    shadow = shadow
                )
            } else Modifier)
            .clip(shape)
            .background(UIKitSystemColors.flyoutSurfaceColor, shape)
            .then(if (acrylicMaterial != null && acrylicState != null) {
                Modifier.acrylicMaterial(
                    state = acrylicState,
                    acrylicMaterial = acrylicMaterial,
                    shape = shape,
                    enabled = acrylicEnabled
                )
            } else Modifier)
            .onSizeChanged {
                rootSize.value = DpSize(
                    (it.width / densityDpi).dp,
                    (it.height / densityDpi).dp
                )
            }
            .animateContentSize(
                animationSpec = spring(
                    dampingRatio = UIKitMotions.regularSpringDampingRatio,
                    stiffness = UIKitMotions.regularSpringStiffness
                )
            ),
        verticalAlignment = Alignment.CenterVertically,
        horizontalArrangement = horizontalArrangement
    ) {
        val scope = remember { UIKitHActionButtonsScope() }

        LaunchedEffect(rootSize.value) {
            scope.rootSize.value = rootSize.value
        }

        scope.content()
    }
}