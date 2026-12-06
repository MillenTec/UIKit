package com.millentec.compose.uikit.views.component

import androidx.compose.animation.animateColorAsState
import androidx.compose.animation.core.LinearEasing
import androidx.compose.animation.core.tween
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyRow
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.MutableState
import androidx.compose.runtime.getValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.unit.Dp
import androidx.compose.ui.unit.dp
import com.millentec.compose.uikit.foundation.helper.UIKitInteraction
import com.millentec.compose.uikit.foundation.helper.uikitClickable
import com.millentec.compose.uikit.foundation.isDesktopOS
import com.millentec.compose.uikit.theme.UIKitColors
import com.millentec.compose.uikit.theme.UIKitSystemColors
import com.millentec.compose.uikit.theme.token.UIKitMotions
import com.millentec.compose.uikit.theme.token.UIKitShapes
import com.millentec.compose.uikit.theme.token.UIKitSpacing
import com.millentec.compose.uikit.theme.token.UIKitTypography
import com.millentec.compose.uikit.views.pages.StateSelectorItem

@Composable
fun StateSelector(
    states: List<StateSelectorItem>,
    state: MutableState<Int>,
    itemWidth: Dp = 148.dp
) {
    LazyRow(
        modifier = Modifier
            .clip(UIKitShapes.regular)
            .fillMaxWidth()
    ) {
        items(states.size) { index ->
            val borderColor by animateColorAsState(
                targetValue = if (index == state.value) UIKitColors.semantics.accent.primary else Color.Transparent,
                animationSpec = tween(UIKitMotions.transformRegular, easing = LinearEasing)
            )

            Column(
                modifier = Modifier
                    .padding(
                        top = UIKitSpacing.basicSpacing,
                        bottom = UIKitSpacing.basicSpacing,
                        end = if (index == states.size - 1) 0.dp else UIKitSpacing.basicSpacing,
                    )
                    .clip(UIKitShapes.regular)
                    .width(itemWidth)
                    .background(UIKitSystemColors.cardSurfaceColor)
                    .border(
                        width = 1.dp,
                        color = borderColor,
                        shape = UIKitShapes.regular,
                    )
                    .uikitClickable(
                        onClick = {
                            state.value = index
                        },
                        indication = if (isDesktopOS()) null else UIKitInteraction.ripple()
                    )
                    .padding(UIKitSpacing.mediumSpacing),
                horizontalAlignment = Alignment.CenterHorizontally
            ) {
                Box(
                    modifier = Modifier
                        .fillMaxWidth()
                        .aspectRatio(1f),
                    contentAlignment = Alignment.Center,
                    content = states[index].statePreview
                )

                Spacer(Modifier.height(UIKitSpacing.basicSpacing))

                Text(
                    text = states[index].state,
                    style = UIKitTypography.body,
                    color = UIKitColors.text.primary,
                    maxLines = 1,
                    overflow = TextOverflow.Ellipsis,
                )
            }
        }
    }
}