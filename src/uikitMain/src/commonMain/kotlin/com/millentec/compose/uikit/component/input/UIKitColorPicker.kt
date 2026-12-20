package com.millentec.compose.uikit.component.input

import androidx.compose.animation.animateColorAsState
import androidx.compose.animation.core.*
import androidx.compose.foundation.Canvas
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.gestures.detectDragGestures
import androidx.compose.foundation.gestures.detectTapGestures
import androidx.compose.foundation.layout.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.geometry.Size
import androidx.compose.ui.graphics.*
import androidx.compose.ui.graphics.drawscope.DrawScope
import androidx.compose.ui.input.pointer.pointerInput
import androidx.compose.ui.layout.onSizeChanged
import androidx.compose.ui.platform.LocalDensity
import androidx.compose.ui.platform.LocalLayoutDirection
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.*
import com.millentec.compose.uikit.foundation.UIKitHSVColor
import com.millentec.compose.uikit.foundation.graphics.contentColor
import com.millentec.compose.uikit.foundation.graphics.shadowUIKit
import com.millentec.compose.uikit.foundation.helper.toHsv
import com.millentec.compose.uikit.foundation.isDesktopOS
import com.millentec.compose.uikit.theme.UIKitColors
import com.millentec.compose.uikit.theme.UIKitElevations
import com.millentec.compose.uikit.theme.UIKitSystemColors
import com.millentec.compose.uikit.theme.token.*
import kotlin.math.ceil

@Composable
@Preview
private fun Preview() {
    Column {
        UIKitHSVColorPicker(
            color = Color.White.toHsv(),
            onColorChange = {},
        )
    }
}

data class UIKitColorSV(
    val saturation: Float,
    val value: Float,
)

@Composable
fun UIKitHueSlider(
    modifier: Modifier = Modifier,
    value: Float,
    enabled: Boolean = true,
    onValueChange: (Float) -> Unit,
    lineWidth: Dp = if (isDesktopOS()) 12.dp else 15.dp,
    thumbSize: DpSize = if (isDesktopOS()) DpSize(24.dp, 24.dp) else DpSize(32.dp, 32.dp),
) {
    BoxWithConstraints(
        modifier = modifier
            .padding(end = thumbSize.width),
        contentAlignment = Alignment.CenterStart,
    ) {
        val density = LocalDensity.current
        val uikitMotions = UIKitMotions
        val value = value.coerceIn(0f..360f)
        val valueChangeType = remember { mutableStateOf<UIKitSliderChangeType?>(null) }

        val maxWidthCurrent by rememberUpdatedState(maxWidth)
        val isRtl = LocalLayoutDirection.current == LayoutDirection.Rtl

        fun toOffset(value: Float): Dp {
            // NaN 输入按 0 处理, 行程无限 (宽度未约束) 时收在 0, 防止 NaN/Infinity 进入 Animatable 导致崩溃
            val fraction = if (value.isNaN()) 0f else value / 360f
            return if (maxWidthCurrent.value.isFinite()) fraction.coerceIn(0f, 1f) * maxWidthCurrent else 0.dp
        }

        fun toValue(offset: Dp): Float {
            val fraction = (offset / maxWidthCurrent).coerceIn(0f, 1f)
            return (if (fraction.isNaN()) 0f else fraction) * 360f
        }

        val thumbPressed = remember { mutableStateOf(false) }
        val thumbScaleAnimated by animateFloatAsState(
            targetValue = if (thumbPressed.value) 1.2f else 1f,
            animationSpec = tween(UIKitMotions.transformRegular, easing = FastOutSlowInEasing)
        )

        val thumbOffsetAnimated = remember {
            Animatable(
                initialValue = 0.dp,
                typeConverter = Dp.VectorConverter,
            )
        }

        val valueAnimated by animateFloatAsState(
            targetValue = if (enabled) 1f else 0.8f,
            animationSpec = tween(UIKitMotions.transformRegular, easing = LinearEasing)
        )

        val saturationAnimated by animateFloatAsState(
            targetValue = if (enabled) 1f else 0f,
            animationSpec = tween(UIKitMotions.transformRegular, easing = LinearEasing)
        )

        LaunchedEffect(value) {
            when(valueChangeType.value) {
                UIKitSliderChangeType.TrackTap -> {
                    thumbOffsetAnimated.animateTo(
                        targetValue = toOffset(value),
                        animationSpec = tween(
                            uikitMotions.motionFast,
                            easing = FastOutSlowInEasing
                        )
                    )
                    valueChangeType.value = null
                }
                UIKitSliderChangeType.ThumbDrag -> {
                    thumbOffsetAnimated.snapTo(toOffset(value))
                    valueChangeType.value = null
                }
                UIKitSliderChangeType.DragAdsorption -> {
                    thumbOffsetAnimated.animateTo(
                        targetValue = toOffset(value),
                        animationSpec = tween(
                            uikitMotions.motionMomentary,
                            easing = FastOutSlowInEasing
                        )
                    )
                    valueChangeType.value = null
                }
                UIKitSliderChangeType.Jump -> {
                    thumbOffsetAnimated.animateTo(
                        targetValue = toOffset(value),
                        animationSpec = tween(
                            uikitMotions.motionFast,
                            easing = FastOutSlowInEasing
                        )
                    )
                    valueChangeType.value = null
                }
                null -> {
                    thumbOffsetAnimated.animateTo(
                        targetValue = toOffset(value),
                        animationSpec = tween(
                            uikitMotions.motionFast,
                            easing = FastOutSlowInEasing
                        )
                    )
                }
            }
        }

        LaunchedEffect(maxWidthCurrent) {
            thumbOffsetAnimated.snapTo(toOffset(value))
        }

        UIKitBasicSlider(
            offset = toOffset(value),
            maxWidth = maxWidthCurrent,
            onOffsetChange = { offset: Dp, type: UIKitSliderChangeType ->
                valueChangeType.value = type
                onValueChange(toValue(offset))
            },
            onThumbPressed = {
                thumbPressed.value = true
            },
            onThumbReleased = {
                thumbPressed.value = false
            },
            onDragStart = {},
            onDragEnd = {},
        ) { trackInteraction: Modifier, thumbInteraction: Modifier ->
            Canvas(
                modifier = Modifier
                    .offset(x = thumbSize.width/2)
                    .fillMaxWidth()
                    .height(thumbSize.height)
                    .then(if (enabled) {
                        trackInteraction
                    } else Modifier)
            ) {
                drawLine(
                    brush = Brush.horizontalGradient(
                        colors = listOf(
                            Color.hsv(0f, saturationAnimated, valueAnimated),
                            Color.hsv(60f, saturationAnimated, valueAnimated),
                            Color.hsv(120f, saturationAnimated, valueAnimated),
                            Color.hsv(180f, saturationAnimated, valueAnimated),
                            Color.hsv(240f, saturationAnimated, valueAnimated),
                            Color.hsv(300f, saturationAnimated, valueAnimated),
                            Color.hsv(360f, saturationAnimated, valueAnimated)
                        ),
                        // RTL 下行程镜像, 渐变需同步反向以保持颜色与拇指位置一致
                        startX = if (isRtl) size.width else 0f,
                        endX = if (isRtl) 0f else size.width
                    ),
                    strokeWidth = (lineWidth * density.density).value,
                    cap = StrokeCap.Round,
                    start = Offset(
                        x = 0f,
                        y = size.height / 2
                    ),
                    end = Offset(
                        x = (maxWidthCurrent * density.density).value,
                        y = size.height / 2
                    )
                )
            }

            Box(
                modifier = Modifier
                    .offset(x = thumbOffsetAnimated.value)
                    .size(thumbSize)
                    .graphicsLayer(
                        scaleX = thumbScaleAnimated,
                        scaleY = thumbScaleAnimated,
                    )
                    .shadowUIKit(
                        shadow = UIKitElevations.shadowL1,
                        shape = UIKitCircleShape
                    )
                    .clip(UIKitCircleShape)
                    .background(Color.hsv(
                        hue = toValue(thumbOffsetAnimated.value).coerceIn(0f..360f),
                        saturation = saturationAnimated,
                        value = valueAnimated
                    ))
                    .then(if (enabled) {
                        thumbInteraction
                    } else Modifier)
            )
        }
    }
}

@Composable
fun UIKitAlphaSlider(
    modifier: Modifier = Modifier,
    value: Float,
    color: Color,
    enabled: Boolean = true,
    onValueChange: (Float) -> Unit,
    lineWidth: Dp = if (isDesktopOS()) 12.dp else 15.dp,
    thumbSize: DpSize = if (isDesktopOS()) DpSize(24.dp, 24.dp) else DpSize(32.dp, 32.dp),
) {
    BoxWithConstraints(
        modifier = modifier
            .padding(end = thumbSize.width),
        contentAlignment = Alignment.CenterStart,
    ) {
        val density = LocalDensity.current
        val uikitMotions = UIKitMotions
        val uikitColors = UIKitColors
        val value = value.coerceIn(0f..1f)
        val valueChangeType = remember { mutableStateOf<UIKitSliderChangeType?>(null) }

        val maxWidthCurrent by rememberUpdatedState(maxWidth)
        val isRtl = LocalLayoutDirection.current == LayoutDirection.Rtl

        fun toOffset(value: Float): Dp {
            // NaN 输入按 0 处理, 行程无限 (宽度未约束) 时收在 0, 防止 NaN/Infinity 进入 Animatable 导致崩溃
            val fraction = if (value.isNaN()) 0f else value / 1f
            return if (maxWidthCurrent.value.isFinite()) fraction.coerceIn(0f, 1f) * maxWidthCurrent else 0.dp
        }

        fun toValue(offset: Dp): Float {
            val fraction = (offset / maxWidthCurrent).coerceIn(0f, 1f)
            return (if (fraction.isNaN()) 0f else fraction) * 1f
        }

        val colorAnimated by animateColorAsState(
            targetValue = if (enabled) color else UIKitColors.stroke.disabled,
            animationSpec = tween(UIKitMotions.transformRegular, easing = LinearEasing)
        )

        val thumbPressed = remember { mutableStateOf(false) }
        val thumbScaleAnimated by animateFloatAsState(
            targetValue = if (thumbPressed.value) 1.2f else 1f,
            animationSpec = tween(UIKitMotions.transformRegular, easing = FastOutSlowInEasing)
        )

        val thumbOffsetAnimated = remember {
            Animatable(
                initialValue = 0.dp,
                typeConverter = Dp.VectorConverter,
            )
        }

        LaunchedEffect(value) {
            when(valueChangeType.value) {
                UIKitSliderChangeType.TrackTap -> {
                    thumbOffsetAnimated.animateTo(
                        targetValue = toOffset(value),
                        animationSpec = tween(
                            uikitMotions.motionFast,
                            easing = FastOutSlowInEasing
                        )
                    )
                    valueChangeType.value = null
                }
                UIKitSliderChangeType.ThumbDrag -> {
                    thumbOffsetAnimated.snapTo(toOffset(value))
                    valueChangeType.value = null
                }
                UIKitSliderChangeType.DragAdsorption -> {
                    thumbOffsetAnimated.animateTo(
                        targetValue = toOffset(value),
                        animationSpec = tween(
                            uikitMotions.motionMomentary,
                            easing = FastOutSlowInEasing
                        )
                    )
                    valueChangeType.value = null
                }
                UIKitSliderChangeType.Jump -> {
                    thumbOffsetAnimated.animateTo(
                        targetValue = toOffset(value),
                        animationSpec = tween(
                            uikitMotions.motionFast,
                            easing = FastOutSlowInEasing
                        )
                    )
                    valueChangeType.value = null
                }
                null -> {
                    thumbOffsetAnimated.animateTo(
                        targetValue = toOffset(value),
                        animationSpec = tween(
                            uikitMotions.motionFast,
                            easing = FastOutSlowInEasing
                        )
                    )
                }
            }
        }

        LaunchedEffect(maxWidthCurrent) {
            thumbOffsetAnimated.snapTo(toOffset(value))
        }

        UIKitBasicSlider(
            offset = toOffset(value),
            maxWidth = maxWidthCurrent,
            onOffsetChange = { offset: Dp, type: UIKitSliderChangeType ->
                valueChangeType.value = type
                onValueChange(toValue(offset))
            },
            onThumbPressed = {
                thumbPressed.value = true
            },
            onThumbReleased = {
                thumbPressed.value = false
            },
            onDragStart = {},
            onDragEnd = {},
        ) { trackInteraction: Modifier, thumbInteraction: Modifier ->
            Canvas(
                modifier = Modifier
                    .offset(x = thumbSize.width/2)
                    .fillMaxWidth()
                    .height(thumbSize.height)
                    .then(if (enabled) {
                        trackInteraction
                    } else Modifier)
            ) {
                checkerboard(
                    blockSize = 4.dp,
                    color = Pair(uikitColors.surface.background, uikitColors.surface.top)
                )
                drawLine(
                    brush = Brush.horizontalGradient(
                        colors = listOf(
                            colorAnimated.copy(0f),
                            colorAnimated.copy(1f),
                        ),
                        // RTL 下行程镜像, 渐变需同步反向以保持颜色与拇指位置一致
                        startX = if (isRtl) size.width else 0f,
                        endX = if (isRtl) 0f else size.width
                    ),
                    strokeWidth = (lineWidth * density.density).value,
                    cap = StrokeCap.Round,
                    start = Offset(
                        x = 0f,
                        y = size.height / 2
                    ),
                    end = Offset(
                        x = (maxWidthCurrent * density.density).value,
                        y = size.height / 2
                    )
                )
            }

            Box(
                modifier = Modifier
                    .offset(x = thumbOffsetAnimated.value)
                    .size(thumbSize)
                    .graphicsLayer(
                        scaleX = thumbScaleAnimated,
                        scaleY = thumbScaleAnimated,
                    )
                    .shadowUIKit(
                        shadow = UIKitElevations.shadowL1,
                        shape = UIKitCircleShape
                    )
                    .clip(UIKitCircleShape)
                    .background(UIKitColors.basicColors.white.primary)
                    .then(if (enabled) {
                        thumbInteraction
                    } else Modifier)
            )
        }
    }
}

@Composable
fun UIKitSVPlane(
    modifier: Modifier = Modifier,
    enabled: Boolean = true,
    hue: Float = 0f,
    saturation: Float = 0f,
    value: Float = 1f,
    onValueChange: (UIKitColorSV) -> Unit,
    thumbSize: Dp = 12.dp,
    shape: UIKitShape = UIKitRectangleShape,
) {
    BoxWithConstraints(
        modifier = Modifier
            .fillMaxSize()
            .aspectRatio(1f)
            .padding(
                bottom = thumbSize,
                end = thumbSize
            )
            .then(modifier),
        contentAlignment = Alignment.Center
    ) {
        val uikitMotions = UIKitMotions
        val hue = hue.coerceIn(0f..360f)
        val saturation = saturation.coerceIn(0f..1f)
        val value = value.coerceIn(0f..1f)
        
        val saturationCurrent by rememberUpdatedState(saturation)
        val valueCurrent by rememberUpdatedState(value)

        fun toOffset(s: Float, v: Float): DpOffset {
            val offsetX = (s / 1f) * maxWidth
            val offsetY = ((1f - v) / 1f) * maxHeight
            return DpOffset(
                x = offsetX,
                y = offsetY
            )
        }

        fun toValue(offset: DpOffset): UIKitColorSV {
            val s = (offset.x / maxWidth) * 1f
            val v = 1f - ((offset.y / maxHeight) * 1f)
            return UIKitColorSV(
                saturation = s,
                value = v,
            )
        }

        val animatedTransitionEnable = remember { mutableStateOf(false) }

        val offsetAnimated = remember { Animatable(
            initialValue = toOffset(saturation, value),
            typeConverter = DpOffset.VectorConverter
        ) }

        LaunchedEffect(value, saturation) {
            if (animatedTransitionEnable.value) {
                offsetAnimated.animateTo(
                    targetValue = toOffset(saturation, value),
                    animationSpec = tween(uikitMotions.motionFast, easing = FastOutSlowInEasing)
                )
                animatedTransitionEnable.value = false
            } else {
                offsetAnimated.snapTo(toOffset(saturation, value))
            }
        }

        val currentSV = remember(offsetAnimated.value) { mutableStateOf(toValue(offsetAnimated.value)) }

        Canvas(
            modifier = Modifier
                .offset(
                    x = thumbSize / 2,
                    y = thumbSize / 2
                )
                .then(if (enabled)
                    Modifier
                        .pointerInput(Unit) {
                            detectTapGestures(
                                onTap = {
                                    val dpOffset = DpOffset(
                                        x = it.x.toDp(),
                                        y = it.y.toDp()
                                    )
                                    animatedTransitionEnable.value = true
                                    onValueChange(toValue(dpOffset))
                                }
                            )
                        }
                        .pointerInput(Unit) {
                            detectDragGestures(
                                onDrag = { _, offset ->
                                    val dpOffset = DpOffset(
                                        x = offset.x.toDp(),
                                        y = offset.y.toDp()
                                    )
                                    val newValue = toValue(
                                        toOffset(saturationCurrent, valueCurrent) + dpOffset
                                    )
                                    val newV = newValue.value.coerceIn(0f..1f)
                                    val newS = newValue.saturation.coerceIn(0f..1f)
                                    onValueChange(
                                        UIKitColorSV(
                                            saturation = newS,
                                            value = newV,
                                        )
                                    )
                                }
                            )
                        } else Modifier)
                .clip(shape)
                .fillMaxSize()
                .aspectRatio(1f)
        ) {
            drawRect(color = Color.hsv(hue, 1f, 1f))

            drawRect(
                brush = Brush.horizontalGradient(
                    listOf(Color.White, Color.hsv(hue, 1f, 1f).copy(alpha = 0f))
                )
            )

            drawRect(
                brush = Brush.verticalGradient(
                    listOf(Color.Black.copy(alpha = 0f), Color.Black)
                ),
                blendMode = BlendMode.Multiply
            )
        }

        Box(
            modifier = Modifier
                .fillMaxSize()
                .aspectRatio(1f)
        ) {
            val thumbSaturationAnimated = remember {
                Animatable(
                    initialValue = saturation,
                    typeConverter = Float.VectorConverter
                )
            }

            LaunchedEffect(enabled) {
                if (enabled) {
                    thumbSaturationAnimated.animateTo(
                        targetValue = saturationCurrent,
                        animationSpec = tween(uikitMotions.transformRegular, easing = LinearEasing)
                    )
                } else {
                    thumbSaturationAnimated.animateTo(
                        targetValue = 0f,
                        animationSpec = tween(uikitMotions.transformRegular, easing = LinearEasing)
                    )
                }
            }

            LaunchedEffect(saturationCurrent) {
                thumbSaturationAnimated.snapTo(saturationCurrent)
            }

            val thumbColorRgb = remember(hue, thumbSaturationAnimated.value, currentSV.value.value) { Color.hsv(
                hue = hue,
                saturation = thumbSaturationAnimated.value,
                value = currentSV.value.value
            ) }
            val borderColorAnimated = animateColorAsState(
                targetValue = thumbColorRgb.contentColor(),
                animationSpec = tween(UIKitMotions.transformFast, easing = LinearEasing)
            )
            Box(
                modifier = Modifier
                    .offset(
                        x = offsetAnimated.value.x,
                        y = offsetAnimated.value.y
                    )
                    .clip(UIKitCircleShape)
                    .size(thumbSize)
                    .background(thumbColorRgb)
                    .border(
                        width = 0.5.dp,
                        color = borderColorAnimated.value,
                        shape = UIKitCircleShape
                    )
            )
        }
    }
}

private fun DrawScope.checkerboard(
    blockSize: Dp = 8.dp,
    color: Pair<Color, Color>,
) {
    val size = blockSize.toPx()
    val vertical = ceil(this.size.height / size).toInt()
    val horizontal = ceil(this.size.width / size).toInt()

    for (v in 0..vertical) {
        val x = v * size
        val vn = v % 2

        for (h in 0..horizontal) {
            val y = h * size
            val hn = h % 2

            drawRect(
                topLeft = Offset(x, y),
                size = Size(size, size),
                color = if ((vn + hn) % 2 == 0) color.first else color.second
            )
        }
    }
}

@Composable
fun UIKitHSVColorPicker(
    modifier: Modifier = Modifier,
    enabled: Boolean = true,
    color: UIKitHSVColor = Color.White.toHsv(),
    onColorChange: (UIKitHSVColor) -> Unit,
    hasColorPreviewBox: Boolean = true,
    hasAlphaSlider: Boolean = true,
    colorPreviewBoxBackground: (DrawScope.() -> Unit)? = null
) {
    Column(
        modifier = modifier,
        horizontalAlignment = Alignment.CenterHorizontally,
    ) {
        val uiKitMotions = UIKitMotions
        val uikitColors = UIKitColors
        val colorPreviewBoxBackground = colorPreviewBoxBackground ?: {
            checkerboard(
                blockSize = 8.dp,
                color = Pair(uikitColors.surface.background, uikitColors.surface.top)
            )
        }

        val hue = remember { mutableStateOf(color.hue) }
        val svPlaneThumbSize = 12.dp
        val colorSv = remember { mutableStateOf(UIKitColorSV(
            color.saturation,
            color.value,
        )) }
        val alpha = remember { mutableStateOf(1f) }

        LaunchedEffect(color) {
            hue.value = color.hue
            colorSv.value = UIKitColorSV(
                color.saturation,
                color.value,
            )
            alpha.value = color.alpha
        }

        LaunchedEffect(hue.value, colorSv.value, alpha.value) {
            onColorChange(
                UIKitHSVColor(
                    hue = hue.value,
                    saturation = colorSv.value.saturation,
                    value = colorSv.value.value,
                    alpha = alpha.value
                )
            )
        }

        val svPlaneSize = remember { mutableStateOf(IntSize.Zero) }
        Row {
            UIKitSVPlane(
                modifier = Modifier
                    .aspectRatio(1f)
                    .weight(1f)
                    .onSizeChanged {
                        svPlaneSize.value = it
                    },
                hue = hue.value,
                enabled = enabled,
                saturation = colorSv.value.saturation,
                value = colorSv.value.value,
                onValueChange = {
                    colorSv.value = it
                },
                thumbSize = svPlaneThumbSize,
                shape = UIKitShapes.small
            )

            if (hasColorPreviewBox) {
                Spacer(Modifier.width(UIKitSpacing.mediumSpacing))

                val colorPreviewSaturationAnimated = remember {
                    Animatable(
                        initialValue = colorSv.value.saturation,
                        typeConverter = Float.VectorConverter,
                    )
                }

                LaunchedEffect(enabled) {
                    colorPreviewSaturationAnimated.animateTo(
                        targetValue = if (enabled) colorSv.value.saturation else 0f,
                        animationSpec = tween(uiKitMotions.transformRegular, easing = LinearEasing)
                    )
                }

                LaunchedEffect(colorSv.value.saturation) {
                    colorPreviewSaturationAnimated.snapTo(colorSv.value.saturation)
                }

                Box(
                    modifier = Modifier
                        .padding(
                            end = svPlaneThumbSize / 2,
                            top = svPlaneThumbSize / 2
                        )
                        .border(1.dp, UIKitSystemColors.controlBorderColor)
                        .clip(UIKitShapes.regular)
                        .height(
                            svPlaneSize.value.height.dp / LocalDensity.current.density - svPlaneThumbSize,
                        )
                        .width(48.dp)
                ) {
                    Canvas(
                        modifier = Modifier
                            .fillMaxSize()
                    ) {
                        colorPreviewBoxBackground()
                        drawRect(
                            color = Color.hsv(
                                hue = hue.value,
                                saturation = colorPreviewSaturationAnimated.value,
                                value = colorSv.value.value,
                                alpha = alpha.value
                            )
                        )
                    }
                }
            }
        }

        Spacer(modifier = Modifier.height(UIKitSpacing.mediumSpacing))

        UIKitHueSlider(
            value = hue.value,
            enabled = enabled,
            onValueChange = {
                hue.value = it
            }
        )

        if (hasAlphaSlider) {
            Spacer(modifier = Modifier.height(UIKitSpacing.mediumSpacing))

            UIKitAlphaSlider(
                enabled = enabled,
                value = alpha.value,
                color = Color.hsv(
                    hue = hue.value,
                    saturation = colorSv.value.saturation,
                    value = colorSv.value.value
                ),
                onValueChange = {
                    alpha.value = it
                }
            )
        }
    }
}