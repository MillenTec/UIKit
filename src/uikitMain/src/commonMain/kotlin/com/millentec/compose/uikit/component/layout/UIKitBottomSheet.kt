package com.millentec.compose.uikit.component.layout

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.ReadOnlyComposable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.rememberUpdatedState
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.Dp
import androidx.compose.ui.unit.dp
import com.millentec.compose.uikit.component.flyout.UIKitFlyoutOptions
import com.millentec.compose.uikit.component.flyout.UIKitFlyouter
import com.millentec.compose.uikit.component.flyout.UIKitSwipeableFlyout
import com.millentec.compose.uikit.component.flyout.UIKitSwipeableFlyoutState
import com.millentec.compose.uikit.foundation.layout.UIKitAlignment
import com.millentec.compose.uikit.theme.UIKitColors
import com.millentec.compose.uikit.theme.UIKitComponentsTheme
import com.millentec.compose.uikit.theme.UIKitSystemColors
import com.millentec.compose.uikit.theme.token.*

@Composable
@Preview
private fun Preview() {
    UIKitFlyouter {
        UIKitBottomSheet(
            modifier = Modifier.fillMaxSize(),
            expanded = true,
            state = UIKitSwipeableFlyoutState(),
            title = "Sheet",
            onDismissRequest = {}
        ) {
            Spacer(Modifier.height(500.dp))
        }
    }
}

data class UIKitBottomSheetColors(
    val surface: Color,
    val strip: Color,
    val border: Color,
    val header: Color
) {
    companion object {
        @Composable
        @ReadOnlyComposable
        fun default(
            surface: Color = UIKitComponentsTheme.flyout.surface,
            strip: Color = UIKitColors.stroke.thick,
            border: Color = UIKitComponentsTheme.flyout.border,
            header: Color = UIKitSystemColors.secondaryLabelColor
        ): UIKitBottomSheetColors {
            return UIKitBottomSheetColors(
                surface = surface,
                strip = strip,
                border = border,
                header = header
            )
        }
    }
}

@Composable
fun UIKitBottomSheet(
    modifier: Modifier = Modifier,
    expanded: Boolean,
    state: UIKitSwipeableFlyoutState,
    colors: UIKitBottomSheetColors = UIKitBottomSheetColors.default(),
    shape: UIKitShape = UIKitShapes.large,
    maxWidth: Dp = (-1).dp,
    maxHeight: Dp = 640.dp,
    minHeight: Dp = 512.dp,
    header: @Composable (BoxScope.() -> Unit)? = null,
    stripVisible: Boolean = true,
    title: String? = null,
    titleMaxWidth: Dp = (-1).dp,
    onDismissRequest: () -> Unit,
    flyoutOptions: UIKitFlyoutOptions = UIKitFlyoutOptions.Default,
    content: @Composable ColumnScope.() -> Unit
) {
    val modifierCurrent by rememberUpdatedState(modifier)
    val colorsCurrent by rememberUpdatedState(colors)
    val shapeCurrent by rememberUpdatedState(shape)
    val maxWidthCurrent by rememberUpdatedState(maxWidth)
    val maxHeightCurrent by rememberUpdatedState(maxHeight)
    val minHeightCurrent by rememberUpdatedState(minHeight)
    val headerCurrent by rememberUpdatedState(header)
    val stripVisibleCurrent by rememberUpdatedState(stripVisible)
    val titleCurrent by rememberUpdatedState(title)
    val titleMaxWidthCurrent by rememberUpdatedState(titleMaxWidth)
    val contentCurrent by rememberUpdatedState(content)

    UIKitSwipeableFlyout(
        state = state,
        visible = expanded,
        onDismissRequest = onDismissRequest,
        options = flyoutOptions,
        alignment = Alignment.BottomCenter,
        swipeDirection = UIKitAlignment.BottomCenter
    ) {
        val cornerRadius = shapeCurrent.topStart

        BoxWithConstraints(
            modifier = modifierCurrent,
            contentAlignment = Alignment.BottomCenter,
        ) {
            Column (
                modifier = Modifier
                    .then(if (maxWidthCurrent != (-1).dp) {
                        Modifier.width(minOf(maxWidthCurrent, this@BoxWithConstraints.maxWidth))
                    } else Modifier.fillMaxWidth())
                    .heightIn(min = minHeightCurrent, max = maxHeightCurrent)
                    .clip(RoundedCornerShape(
                        topStart = cornerRadius,
                        topEnd = cornerRadius
                    ))
                    .background(colorsCurrent.surface)
            ) {
                Box(
                    modifier = Modifier
                        .fillMaxWidth()
                        .heightIn(min = cornerRadius)
                        .then(it),
                    contentAlignment = Alignment.TopCenter
                ) {
                    Column(
                        horizontalAlignment = Alignment.CenterHorizontally,
                    ) {
                        if (stripVisibleCurrent) {
                            Box(
                                modifier = Modifier
                                    .padding(
                                        top = UIKitSpacing.mediumSpacing
                                    )
                                    .fillMaxWidth(0.3f)
                                    .height(3.dp)
                                    .clip(UIKitCircleShape)
                                    .background(colorsCurrent.strip)
                            )
                        }

                        titleCurrent?.let { title ->
                            if (stripVisibleCurrent) {
                                Spacer(Modifier.height(UIKitSpacing.basicSpacing))
                            }
                            
                            Text(
                                modifier = Modifier
                                    .then(if (titleMaxWidthCurrent != (-1).dp) {
                                        Modifier.widthIn(max = titleMaxWidthCurrent)
                                    } else Modifier),
                                text = title,
                                style = UIKitTypography.body,
                                color = colorsCurrent.header,
                                maxLines = 1,
                                overflow = TextOverflow.Ellipsis,
                            )

                            Spacer(Modifier.height(UIKitSpacing.basicSpacing))
                        }
                    }

                    if (headerCurrent != null) {
                        Box(content = headerCurrent ?: {})
                    }
                }

                Column(
                    content = contentCurrent,
                )
            }
        }
    }
}