package com.millentec.compose.uikit.component.input

import androidx.compose.animation.core.Animatable
import androidx.compose.animation.core.VectorConverter
import androidx.compose.animation.core.spring
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.gestures.detectDragGestures
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.draw.drawBehind
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.graphicsLayer
import androidx.compose.ui.input.pointer.pointerInput
import androidx.compose.ui.platform.LocalDensity
import androidx.compose.ui.platform.LocalLayoutDirection
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.*
import com.millentec.compose.uikit.component.layout.UIKitAdaptiveCornerContainer
import com.millentec.compose.uikit.component.layout.UIKitAdaptiveCornerContainerState
import com.millentec.compose.uikit.component.layout.rememberUIKitAdaptiveCornerContainerState
import com.millentec.compose.uikit.foundation.graphics.UIKitAcrylicMaterialState
import com.millentec.compose.uikit.foundation.helper.clickableUIKit
import com.millentec.compose.uikit.foundation.layout.UIKitAlignment
import com.millentec.compose.uikit.foundation.layout.UIKitNavigationBarScope
import com.millentec.compose.uikit.icons.fluenticons.FluentIcons
import com.millentec.compose.uikit.icons.fluenticons.regular.dp20.Accessibility
import com.millentec.compose.uikit.icons.fluenticons.regular.dp20.Alert
import com.millentec.compose.uikit.icons.fluenticons.regular.dp20.Settings
import com.millentec.compose.uikit.icons.fluenticons.regular.dp20.Text
import com.millentec.compose.uikit.symbols.UIKitImageVectorSymbol
import com.millentec.compose.uikit.theme.*
import com.millentec.compose.uikit.theme.token.UIKitCircleShape
import com.millentec.compose.uikit.theme.token.UIKitMotions
import com.millentec.compose.uikit.theme.token.UIKitShapes
import com.millentec.compose.uikit.theme.token.UIKitSpacing
import kotlinx.coroutines.launch
import kotlin.math.abs
import kotlin.math.sqrt

@Preview
@Composable
private fun Preview(){
    Column(
        modifier = Modifier
            .fillMaxSize()
    ) {
        UIKitNavigationBar(
            checkedIndex = 1,
            onChecked = { },
        ) {
            TextWithIcon(
                text = "Text",
                symbol = UIKitImageVectorSymbol(FluentIcons.Text),
                contentDescription = "Text",
            )
            TextWithIcon(
                text = "Accessibility",
                symbol = UIKitImageVectorSymbol(FluentIcons.Accessibility),
                contentDescription = "Accessibility",
            )
            TextWithIcon(
                text = "Settings",
                symbol = UIKitImageVectorSymbol(FluentIcons.Settings),
                contentDescription = "Settings",
            )
            TextWithIcon(
                text = "Alert",
                symbol = UIKitImageVectorSymbol(FluentIcons.Alert),
                contentDescription = "Alert",
            )
        }
    }
}

data class UIKitNavigationBarColors(
    val materialTint: Color,
    val materialBorder: Color,
    val materialText: Color,
    val materialSelectedText: Color,
    val materialIndicator: Color,
    val fallbackSurface: Color,
    val fallbackBorder: Color,
    val fallbackText: Color,
    val fallbackSelectedText: Color,
    val fallbackIndicator: Color
) {
    companion object {
        @Composable
        @ReadOnlyComposable
        fun default(
            materialTint: Color = UIKitComponentsTheme.materialControl.surface,
            materialBorder: Color = UIKitComponentsTheme.materialControl.border,
            materialText: Color = UIKitComponentsTheme.materialControl.label,
            materialSelectedText: Color = UIKitColors.semantics.accent.primary,
            materialIndicator: Color = UIKitComponentsTheme.materialControl.overlayIndicator,
            fallbackSurface: Color = UIKitSystemColors.controlSurfaceColor,
            fallbackBorder: Color = UIKitSystemColors.controlBorderColor,
            fallbackText: Color = UIKitSystemColors.labelColor,
            fallbackSelectedText: Color = UIKitColors.semantics.accent.primary,
            fallbackIndicator: Color = UIKitColors.surface.surface
        ): UIKitNavigationBarColors = UIKitNavigationBarColors(
            materialTint = materialTint,
            materialBorder = materialBorder,
            materialText = materialText,
            materialSelectedText = materialSelectedText,
            materialIndicator = materialIndicator,
            fallbackSurface = fallbackSurface,
            fallbackBorder = fallbackBorder,
            fallbackText = fallbackText,
            fallbackSelectedText = fallbackSelectedText,
            fallbackIndicator = fallbackIndicator
        )
    }
}

val LocalUIKitNavigationBarColors = staticCompositionLocalOf<UIKitNavigationBarColors> { error("No NavigationBar control provides it.") }

@Composable
fun UIKitNavigationBar(
    modifier: Modifier = Modifier,
    checkedIndex: Int,
    onChecked: (Int) -> Unit,
    colors: UIKitNavigationBarColors = UIKitNavigationBarColors.default(),
    border: Dp? = 1.dp,
    minHeight: Dp = 56.dp,
    minMargin: Dp = UIKitSpacing.mediumSpacing,
    position: UIKitAlignment = UIKitAlignment.BottomCenter,
    acrylicEnabled: Boolean = false,
    acrylicMaterial: UIKitAcrylicMaterial = UIKitMaterials.regular,
    acrylicState: UIKitAcrylicMaterialState? = null,
    shadow: List<UIKitShadowSchema>? = UIKitElevations.shadowL1,
    maxWidth: Dp = (-1).dp,
    content: @Composable UIKitNavigationBarScope.() -> Unit,
) {
    val state: UIKitAdaptiveCornerContainerState = rememberUIKitAdaptiveCornerContainerState(
        expectHeight = minHeight,
        expectWidth = minHeight,
        minMargin = minMargin,
        expectCornerRadius = UIKitShapes.regular.topStart,
        fallbackCornerRadius = UIKitCircleShape.topStart,
        position = position,
        fillHeight = false,
        fillWidth = true
    )

    UIKitNavigationBar(
        modifier = modifier,
        checkedIndex = checkedIndex,
        onChecked = onChecked,
        colors = colors,
        border = border,
        state = state,
        acrylicEnabled = acrylicEnabled,
        acrylicMaterial = acrylicMaterial,
        acrylicState = acrylicState,
        shadow = shadow,
        maxWidth = maxWidth,
        content = content
    )
}

@Composable
fun UIKitNavigationBar(
    modifier: Modifier = Modifier,
    checkedIndex: Int,
    onChecked: (Int) -> Unit,
    colors: UIKitNavigationBarColors = UIKitNavigationBarColors.default(),
    border: Dp? = 1.dp,
    state: UIKitAdaptiveCornerContainerState,
    acrylicEnabled: Boolean = false,
    acrylicMaterial: UIKitAcrylicMaterial? = UIKitMaterials.regular,
    acrylicState: UIKitAcrylicMaterialState? = null,
    shadow: List<UIKitShadowSchema>? = UIKitElevations.shadowL1,
    maxWidth: Dp = (-1).dp,
    content: @Composable UIKitNavigationBarScope.() -> Unit
) {
    CompositionLocalProvider(LocalUIKitNavigationBarColors provides colors) {
        val scope = UIKitNavigationBarScope()
        scope.content()

        val items by rememberUpdatedState(scope.items)

        Box(
            modifier = modifier,
            contentAlignment = Alignment.BottomCenter
        ) {
            Row(
                modifier = Modifier
                    .then(
                        if (maxWidth == (-1).dp)
                            Modifier.fillMaxWidth()
                        else Modifier.width(maxWidth)
                    ),
                horizontalArrangement = Arrangement.Center
            ) {
                UIKitAdaptiveCornerContainer(
                    state = state,
                    background = colors.fallbackSurface,
                    acrylicEnabled = acrylicEnabled,
                    acrylicMaterial = acrylicMaterial?.copy(
                        tint = colors.materialTint
                    ),
                    acrylicState = acrylicState,
                    shadow = shadow
                ) {
                    BoxWithConstraints(
                        modifier = Modifier
                            .then(run {
                                val target = if (acrylicEnabled && acrylicMaterial != null && acrylicState != null)
                                    colors.materialBorder
                                else colors.fallbackBorder

                                if (border != null && target.alpha > 0f)
                                    Modifier.border(border, target)
                                else Modifier
                            })
                    ) {
                        val isRtl = LocalLayoutDirection.current == LayoutDirection.Rtl
                        val isRtlCurrent by rememberUpdatedState(isRtl)
                        val itemWidth = (this.maxWidth - UIKitSpacing.smallSpacing * 2) / items.size
                        val targetOffset = itemWidth * checkedIndex
                        val draggingOffset = remember { mutableStateOf(0.dp) }
                        val isDragging = remember { mutableStateOf(false) }
                        val currentOffset = targetOffset + draggingOffset.value
                        val densityDpi = LocalDensity.current.density
                        val targetIndicatorScale = remember { mutableStateOf(1f) }
                        val scope = rememberCoroutineScope()
                        val overDragOffset = remember { mutableStateOf(0.dp) }

                        val currentCheckedIndex by rememberUpdatedState(checkedIndex)
                        val itemCount by rememberUpdatedState(items.size)
                        val currentItemWidth by rememberUpdatedState(itemWidth)
                        val currentOverDragOffset by rememberUpdatedState(overDragOffset)

                        val offsetAnimated = remember { Animatable(currentOffset, Dp.VectorConverter) }
                        val indicatorScaleAnimated = remember { Animatable(1f, Float.VectorConverter) }

                        LaunchedEffect(targetIndicatorScale.value) {
                            indicatorScaleAnimated.snapTo(targetIndicatorScale.value)
                        }

                        val uiKitMotions = UIKitMotions
                        LaunchedEffect(checkedIndex) {
                            if (isDragging.value) {
                                offsetAnimated.snapTo(currentOffset)
                                return@LaunchedEffect
                            }
                            offsetAnimated.animateTo(
                                currentOffset,
                                animationSpec = spring(
                                    dampingRatio = uiKitMotions.regularSpringDampingRatio,
                                    stiffness = uiKitMotions.regularSpringStiffness
                                )
                            )
                        }

                        LaunchedEffect(draggingOffset.value) {
                            if (draggingOffset.value == 0.dp && !isDragging.value) {
                                offsetAnimated.animateTo(
                                    currentOffset,
                                    animationSpec = spring(
                                        dampingRatio = uiKitMotions.regularSpringDampingRatio,
                                        stiffness = uiKitMotions.regularSpringStiffness
                                    )
                                )
                                return@LaunchedEffect
                            }
                            offsetAnimated.snapTo(currentOffset)
                        }

                        LaunchedEffect(this.maxWidth) {
                            offsetAnimated.snapTo(currentOffset)
                        }

                        Box(
                            modifier = Modifier
                                .offset { IntOffset(offsetAnimated.value.roundToPx(), 0) }
                                .padding(UIKitSpacing.smallSpacing)
                                .graphicsLayer {
                                    scaleX = indicatorScaleAnimated.value
                                    // RTL 下条目顺序镜像, 指示器缩放时的边缘锚定方向需随之镜像
                                    val directionSign = if (isRtl) -1f else 1f
                                    val halfShrink =
                                        ((itemWidth * (1f - indicatorScaleAnimated.value)).value * densityDpi) / 2
                                    translationX =
                                        if (checkedIndex == itemCount - 1) halfShrink * directionSign
                                        else -halfShrink * directionSign
                                }
                                .clip(RoundedCornerShape(state.cornerRadius - UIKitSpacing.smallSpacing))
                                .fillMaxHeight()
                                .width(itemWidth)
                                .drawBehind {
                                    drawRect(
                                        if (acrylicEnabled && acrylicMaterial != null && acrylicState != null)
                                            colors.materialIndicator else colors.fallbackIndicator
                                    )
                                }
                                .pointerInput(Unit) {
                                    detectDragGestures(
                                        onDragStart = {
                                            isDragging.value = true
                                        },
                                        onDrag = { _, offset ->
                                            // RTL 下条目顺序镜像, 拖拽增量需沿行程轴 (序号增大方向) 反向
                                            val dragDelta = if (isRtlCurrent) -offset.x else offset.x
                                            val newOffset = draggingOffset.value + (dragDelta / densityDpi).dp
                                            val maxOverDragScale = 0.8f
                                            val maxOverDragOffset = 100.dp

                                            if (currentCheckedIndex == 0 && newOffset < 0.dp) {
                                                overDragOffset.value = currentOverDragOffset.value + newOffset
                                                val offset = overDragOffset.value.coerceAtLeast(-maxOverDragOffset)
                                                val scaleDiff =
                                                    (1f - maxOverDragScale) * sqrt(abs(offset.value) / maxOverDragOffset.value)
                                                val resultScale = 1f - scaleDiff
                                                targetIndicatorScale.value = resultScale
                                            } else if (currentCheckedIndex == itemCount - 1 && newOffset > 0.dp) {
                                                overDragOffset.value = currentOverDragOffset.value + newOffset
                                                val offset = overDragOffset.value.coerceAtMost(maxOverDragOffset)
                                                val scaleDiff =
                                                    (1f - maxOverDragScale) * sqrt(abs(offset.value) / maxOverDragOffset.value)
                                                val resultScale = 1f - scaleDiff
                                                targetIndicatorScale.value = resultScale
                                            } else {
                                                if (currentOverDragOffset.value != 0.dp) {
                                                    // 这两者本身不可能出现(除非 overDrag 计算有 Bug), 但仍需防御性编程
                                                    if (newOffset < 0.dp && currentOverDragOffset.value < 0.dp) overDragOffset.value =
                                                        0.dp
                                                    else if (newOffset > 0.dp && currentOverDragOffset.value > 0.dp) overDragOffset.value =
                                                        0.dp
                                                    else {
                                                        overDragOffset.value = currentOverDragOffset.value + newOffset
                                                        val offset = if (overDragOffset.value > 0.dp)
                                                            overDragOffset.value.coerceAtMost(maxOverDragOffset)
                                                        else
                                                            overDragOffset.value.coerceAtLeast(-maxOverDragOffset)
                                                        val scaleDiff =
                                                            (1f - maxOverDragScale) * sqrt(abs(offset.value) / maxOverDragOffset.value)
                                                        val resultScale = 1f - scaleDiff
                                                        targetIndicatorScale.value = resultScale
                                                    }
                                                } else {
                                                    draggingOffset.value = newOffset
                                                    if (indicatorScaleAnimated.value != 1f) {
                                                        scope.launch {
                                                            indicatorScaleAnimated.snapTo(1f)
                                                        }
                                                    }
                                                }
                                            }

                                            if (draggingOffset.value > currentItemWidth / 2) {
                                                if (currentCheckedIndex < itemCount - 1) {
                                                    onChecked(currentCheckedIndex + 1)
                                                    draggingOffset.value -= currentItemWidth
                                                } else {
                                                    draggingOffset.value = currentItemWidth / 2
                                                }
                                            } else if (draggingOffset.value < -(currentItemWidth / 2)) {
                                                if (currentCheckedIndex > 0) {
                                                    onChecked(currentCheckedIndex - 1)
                                                    draggingOffset.value += currentItemWidth
                                                } else {
                                                    draggingOffset.value = -(currentItemWidth / 2)
                                                }
                                            }
                                        },
                                        onDragEnd = {
                                            draggingOffset.value = 0.dp
                                            overDragOffset.value = 0.dp
                                            isDragging.value = false
                                            scope.launch {
                                                indicatorScaleAnimated.animateTo(
                                                    1f, animationSpec = spring(
                                                        dampingRatio = uiKitMotions.regularSpringDampingRatio,
                                                        stiffness = uiKitMotions.regularSpringStiffness
                                                    )
                                                )
                                            }
                                        },
                                        onDragCancel = {
                                            draggingOffset.value = 0.dp
                                            overDragOffset.value = 0.dp
                                            isDragging.value = false
                                            scope.launch {
                                                indicatorScaleAnimated.animateTo(
                                                    1f, animationSpec = spring(
                                                        dampingRatio = uiKitMotions.regularSpringDampingRatio,
                                                        stiffness = uiKitMotions.regularSpringStiffness
                                                    )
                                                )
                                            }
                                        }
                                    )
                                }
                        )


                        Row(
                            modifier = Modifier
                                .fillMaxSize()
                                .padding(UIKitSpacing.smallSpacing)
                        ) {
                            items.forEachIndexed { index, item ->
                                val checked = index == checkedIndex

                                Column(
                                    modifier = Modifier
                                        .fillMaxHeight()
                                        .weight(1f)
                                        .background(Color.Transparent)
                                        .then(
                                            if (checked) Modifier else
                                                Modifier.clickableUIKit(
                                                    onClick = {
                                                        onChecked(index)
                                                    },
                                                    indicationEnabled = false
                                                )
                                        )  // 将 padding 置于 checkable 之后可以最大化可交互面积
                                        .padding(UIKitSpacing.smallSpacing),
                                    verticalArrangement = Arrangement.Center,
                                    horizontalAlignment = Alignment.CenterHorizontally,
                                ) {
                                    item.Content(checked)
                                }
                            }
                        }
                    }
                }
            }
        }
    }
}