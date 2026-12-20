package com.millentec.compose.uikit.component.layout

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.runtime.*
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import com.millentec.compose.uikit.foundation.graphics.shadowUIKit
import com.millentec.compose.uikit.foundation.layout.UIKitCardScope
import com.millentec.compose.uikit.theme.*
import com.millentec.compose.uikit.theme.token.UIKitShape
import com.millentec.compose.uikit.theme.token.UIKitShapes

@Composable
@Preview
private fun Preview() {
    LazyColumn {
        item {
            UIKitGroupedCard {
                SettingCard(
                    title = "Title",
                    onClick = {}
                )

                Divider()

                SettingCard(
                    title = "Title",
                    onClick = {}
                )
            }
        }
    }
}

data class UIKitCardColors(
    val surface: Color,
    val text: Color,
    val border: Color,
    val surfaceDisabled: Color,
    val textDisabled: Color,
    val borderDisabled: Color
) {
    companion object {
        @Composable
        @ReadOnlyComposable
        fun default(
            surface: Color = UIKitSystemColors.cardSurfaceColor,
            text: Color = UIKitSystemColors.labelColor,
            border: Color = UIKitSystemColors.cardBorderColor,
            surfaceDisabled: Color = UIKitColors.surface.disabled,
            textDisabled: Color = UIKitColors.text.disabled,
            borderDisabled: Color = UIKitColors.stroke.disabled
        ): UIKitCardColors {
            return UIKitCardColors(
                surface = surface,
                text = text,
                border = border,
                surfaceDisabled = surfaceDisabled,
                textDisabled = textDisabled,
                borderDisabled = borderDisabled
            )
        }
    }
}

val LocalUIKitCardColors = compositionLocalOf<UIKitCardColors> { error("No UIKitCard provides it.") }

@Composable
fun UIKitGroupedCard(
    modifier: Modifier = Modifier,
    colors: UIKitCardColors = UIKitCardColors.default(),
    shape: UIKitShape = UIKitShapes.card,
    shadow: List<UIKitShadowSchema>? = UIKitElevations.shadowL1,
    contentPadding: PaddingValues = PaddingValues(0.dp),
    content: @Composable UIKitCardScope.() -> Unit
) {
    CompositionLocalProvider(LocalUIKitCardColors provides colors) {
        CompositionLocalProvider(LocalUIKitBackSurface provides UIKitBackSurfaceType.Solid(colors.surface)) {
            val scope = remember { UIKitCardScope() }
            Column(
                modifier = modifier
                    .then(
                        if (shadow != null) {
                            Modifier.shadowUIKit(
                                shape = shape,
                                shadow = shadow
                            )
                        } else Modifier
                    )
                    .clip(shape)
                    .background(colors.surface)
                    .padding(contentPadding),
            ) {
                scope.content()
            }
        }
    }
}