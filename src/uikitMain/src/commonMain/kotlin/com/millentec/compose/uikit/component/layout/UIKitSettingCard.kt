package com.millentec.compose.uikit.component.layout

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Icon
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.CompositionLocalProvider
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.Dp
import androidx.compose.ui.unit.dp
import com.millentec.compose.uikit.foundation.graphics.shadowUIKit
import com.millentec.compose.uikit.foundation.helper.UIKitInteraction
import com.millentec.compose.uikit.foundation.helper.clickableUIKit
import com.millentec.compose.uikit.foundation.isDesktopOS
import com.millentec.compose.uikit.icons.fluenticons.FluentIcons
import com.millentec.compose.uikit.icons.fluenticons.regular.dp20.Apps
import com.millentec.compose.uikit.icons.fluenticons.regular.dp20.ChevronArrowRight
import com.millentec.compose.uikit.icons.fluenticons.regular.dp20.Tools
import com.millentec.compose.uikit.theme.LocalUIKitBackSurface
import com.millentec.compose.uikit.theme.UIKitBackSurfaceType
import com.millentec.compose.uikit.theme.UIKitElevations
import com.millentec.compose.uikit.theme.UIKitSystemColors
import com.millentec.compose.uikit.theme.token.UIKitDefaultSize
import com.millentec.compose.uikit.theme.token.UIKitRoundedCornerShape
import com.millentec.compose.uikit.theme.token.UIKitSpacing
import com.millentec.compose.uikit.theme.token.UIKitTypography

@Composable
@Preview
private fun Preview() {
    Column {
        UIKitSettingCard(
            onClick = {},
            title = "Hello",
            description = "This is a description",
            icon = FluentIcons.Apps
        )

        Spacer(modifier = Modifier.size(UIKitSpacing.basicSpacing))

        UIKitSettingCard(
            title = "Title",
            icon = FluentIcons.Tools
        ) {
            Text(
                text = "This is a content.",
                style = UIKitTypography.body,
                color = UIKitSystemColors.labelColor
            )
        }
    }
}

@Deprecated("Use UIKitGroupedCard instead of it.")
@Composable
fun UIKitSettingCard(
    modifier: Modifier = Modifier,
    onClick: () -> Unit,
    enabled: Boolean = true,
    icon: ImageVector? = null,
    iconColor: Color = UIKitSystemColors.labelColor,
    title: String,
    description: String? = null,
    cornerRadius: Dp = 16.dp,
    background: Color = UIKitSystemColors.cardSurfaceColor,
    contentPadding: PaddingValues = PaddingValues(UIKitSpacing.basicSpacing),
    shadowEnabled: Boolean = false,
    content: @Composable BoxScope.() -> Unit = {
        Icon(
            modifier = Modifier
                .size(UIKitTypography.body.lineHeight.value.dp),
            imageVector = FluentIcons.ChevronArrowRight,
            contentDescription = null,
            tint = UIKitSystemColors.labelColor
        )
    }
) {
    Box(
        modifier = modifier
            .defaultMinSize(minHeight = UIKitDefaultSize.interactiveHotspot),
        propagateMinConstraints = true
    ) {
        Row(
            modifier = Modifier
                .then(if (shadowEnabled) {
                    Modifier.shadowUIKit(
                        shape = UIKitRoundedCornerShape(cornerRadius),
                        shadow = UIKitElevations.shadowL1
                    )
                } else Modifier)
                .clip(RoundedCornerShape(cornerRadius))
                .fillMaxWidth()
                .background(background)
                .clickableUIKit(
                    onClick = onClick,
                    enabled = enabled,
                    indication = if (isDesktopOS()) null else UIKitInteraction.ripple()
                )
                .padding(contentPadding),
            verticalAlignment = Alignment.CenterVertically,
        ) {
            if (icon != null) {
                Icon(
                    modifier = Modifier
                        .size(UIKitTypography.body.lineHeight.value.dp),
                    imageVector = icon,
                    contentDescription = icon.name,
                    tint = iconColor
                )

                Spacer(Modifier.width(UIKitSpacing.basicSpacing))
            }

            Column(
                modifier = Modifier
                    .weight(1f)
            ) {
                Text(
                    text = title,
                    style = UIKitTypography.body,
                    color = UIKitSystemColors.labelColor
                )

                if (description != null) {
                    Text(
                        text = description,
                        style = UIKitTypography.footnote,
                        color = UIKitSystemColors.secondaryLabelColor
                    )
                }
            }

            Box(
                contentAlignment = Alignment.Center,
                content = content
            )
        }
    }
}

@Composable
fun UIKitSettingCard(
    modifier: Modifier = Modifier,
    icon: ImageVector? = null,
    iconColor: Color = UIKitSystemColors.labelColor,
    title: String,
    cornerRadius: Dp = 16.dp,
    background: Color = UIKitSystemColors.cardSurfaceColor,
    contentPadding: PaddingValues = PaddingValues(UIKitSpacing.basicSpacing),
    shadowEnabled: Boolean = false,
    content: @Composable ColumnScope.() -> Unit
) {
    Box(
        modifier = modifier,
        propagateMinConstraints = true
    ) {
        Column(
            modifier = Modifier
                .then(if (shadowEnabled) {
                    Modifier.shadowUIKit(
                        shape = UIKitRoundedCornerShape(cornerRadius),
                        shadow = UIKitElevations.shadowL1
                    )
                } else Modifier)
                .clip(RoundedCornerShape(cornerRadius))
                .fillMaxWidth()
                .background(background)
                .padding(contentPadding)
        ) {
            Row(
                verticalAlignment = Alignment.CenterVertically,
            ) {
                if (icon != null) {
                    Icon(
                        modifier = Modifier
                            .size(UIKitTypography.body.lineHeight.value.dp),
                        imageVector = icon,
                        contentDescription = icon.name,
                        tint = iconColor
                    )

                    Spacer(Modifier.width(UIKitSpacing.basicSpacing))
                }

                Text(
                    text = title,
                    style = UIKitTypography.body,
                    color = UIKitSystemColors.labelColor
                )
            }

            Spacer(Modifier.height(UIKitSpacing.basicSpacing))

            CompositionLocalProvider(LocalUIKitBackSurface provides UIKitBackSurfaceType.Solid(background)) {
                Column(
                    content = content
                )
            }
        }
    }
}