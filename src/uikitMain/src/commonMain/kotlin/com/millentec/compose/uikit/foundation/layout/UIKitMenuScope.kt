package com.millentec.compose.uikit.foundation.layout

import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.layout.*
import androidx.compose.material3.HorizontalDivider
import androidx.compose.material3.Icon
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.unit.Dp
import androidx.compose.ui.unit.dp
import com.millentec.compose.uikit.component.layout.LocalUIKitMenuColors
import com.millentec.compose.uikit.component.layout.UIKitMenuColors
import com.millentec.compose.uikit.foundation.helper.UIKitInteraction
import com.millentec.compose.uikit.foundation.helper.clickableUIKit
import com.millentec.compose.uikit.foundation.helper.maxOf
import com.millentec.compose.uikit.foundation.helper.minus
import com.millentec.compose.uikit.foundation.isDesktopOS
import com.millentec.compose.uikit.theme.UIKitSystemColors
import com.millentec.compose.uikit.theme.token.UIKitShape
import com.millentec.compose.uikit.theme.token.UIKitShapes
import com.millentec.compose.uikit.theme.token.UIKitSpacing
import com.millentec.compose.uikit.theme.token.UIKitTypography

class UIKitMenuScope {
    @Composable
    fun Text(
        text: String,
        colors: UIKitMenuColors = LocalUIKitMenuColors.current,
        border: Dp? = null,
        minHeight: Dp = if (isDesktopOS()) 24.dp else 32.dp,
        contentPadding: PaddingValues = PaddingValues(UIKitSpacing.basicSpacing),
        shape: UIKitShape = maxOf(UIKitShapes.card - UIKitSpacing.smallSpacing, UIKitShapes.small),
        onClick: () -> Unit
    ) {
        Column(
            modifier = Modifier
                .defaultMinSize(minHeight = minHeight)
                .fillMaxWidth()
                .clip(shape)
                .background(colors.item)
                .then(if (border != null) {
                    Modifier.border(border, colors.itemBorder)
                } else Modifier)
                .clickableUIKit(
                    onClick = onClick,
                    indication = if (isDesktopOS()) null else UIKitInteraction.ripple(),
                )
                .padding(contentPadding),
            verticalArrangement = Arrangement.Center,
        ) {
            Text(
                text = text,
                style = UIKitTypography.body,
                color = colors.itemText,
                overflow = TextOverflow.Ellipsis,
            )
        }
    }

    @Composable
    fun Icon(
        icon: ImageVector,
        colors: UIKitMenuColors = LocalUIKitMenuColors.current,
        border: Dp? = null,
        onClick: () -> Unit,
        minHeight: Dp = if (isDesktopOS()) 24.dp else 32.dp,
        contentDescription: String?,
        contentPadding: PaddingValues = PaddingValues(UIKitSpacing.basicSpacing),
        shape: UIKitShape = maxOf(UIKitShapes.card - UIKitSpacing.smallSpacing, UIKitShapes.small),
    ) {
        Column(
            modifier = Modifier
                .defaultMinSize(minHeight = minHeight)
                .fillMaxWidth()
                .clip(shape)
                .background(colors.item)
                .then(if (border != null) {
                    Modifier.border(border, colors.itemBorder)
                } else Modifier)
                .clickableUIKit(
                    onClick = onClick,
                    indication = if (isDesktopOS()) null else UIKitInteraction.ripple(),
                    shape = shape
                )
                .padding(contentPadding),
            verticalArrangement = Arrangement.Center,
        ) {
            Icon(
                modifier = Modifier
                    .size(UIKitTypography.body.lineHeight.value.dp),
                imageVector = icon,
                contentDescription = contentDescription,
                tint = colors.itemText,
            )
        }
    }

    @Composable
    fun TextWithIcon(
        icon: ImageVector,
        text: String,
        colors: UIKitMenuColors = LocalUIKitMenuColors.current,
        border: Dp? = null,
        contentDescription: String? = text,
        onClick: () -> Unit,
        minHeight: Dp = if (isDesktopOS()) 24.dp else 32.dp,
        contentPadding: PaddingValues = PaddingValues(UIKitSpacing.basicSpacing),
        background: Color = Color.Transparent,
        shape: UIKitShape = maxOf(UIKitShapes.card - UIKitSpacing.smallSpacing, UIKitShapes.small),
    ) {
        Row(
            modifier = Modifier
                .defaultMinSize(minHeight = minHeight)
                .fillMaxWidth()
                .clip(shape)
                .background(background)
                .then(if (border != null) {
                    Modifier.border(border, colors.itemBorder)
                } else Modifier)
                .clickableUIKit(
                    onClick = onClick,
                    indication = if (isDesktopOS()) null else UIKitInteraction.ripple(),
                    shape = shape
                )
                .padding(contentPadding),
            verticalAlignment = Alignment.CenterVertically
        ) {
            Icon(
                modifier = Modifier
                    .size(UIKitTypography.body.lineHeight.value.dp),
                imageVector = icon,
                contentDescription = contentDescription,
                tint = colors.itemText,
            )

            Spacer(Modifier.width(UIKitSpacing.basicSpacing))

            Text(
                text = text,
                style = UIKitTypography.body,
                color = colors.itemText,
                overflow = TextOverflow.Ellipsis,
            )
        }
    }

    @Composable
    fun Divider(
        color: Color = UIKitSystemColors.separatorColor,
        width: Dp = 1.dp,
        spacing: Dp = 0.dp,
    ) {
        Row(
            modifier = Modifier
                .height(spacing)
                .padding(horizontal = UIKitSpacing.basicSpacing),
            verticalAlignment = Alignment.CenterVertically
        ) {
            HorizontalDivider(
                color = color,
                thickness = width,
            )
        }
    }

    @Composable
    fun Item(
        content: @Composable () -> Unit,
    ) {
        content()
    }
}