package com.millentec.compose.uikit.theme

import androidx.compose.runtime.Composable
import androidx.compose.runtime.ReadOnlyComposable
import androidx.compose.ui.graphics.BlendMode
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.unit.DpOffset
import androidx.compose.ui.unit.dp

open class UIKitThemeDark : UIKitBasicTheme() {
    override val colors: UIKitThemeColors by lazy {
        UIKitThemeColors(
            surface = UIKitThemeColors.UIKitSurfaceTheme(
                background = Color(0xFF151517),
                surfaceModal = Color(0xFF1A1A1C),
                surface = Color(0xFF1D1D1F),
                elevated = Color(0xFF232325),
                overlay = Color(0xFF2A2A2D),
                top = Color(0xFF323235),
                disabled = Color(0xFF27272A)
            ),
            text = UIKitThemeColors.UIKitTextTheme(
                primary = Color(0xFFF5F5F7),
                secondary = Color(0xFF98989A),
                tertiary = Color(0xFF5A5A5E),
                fourth = Color(0xFF404044),
                disabled = Color(0xFF363638),
                reversed = Color(0xFF1D1D1F)
            ),
            stroke = UIKitThemeColors.UIKitStrokeTheme(
                primary = Color(0xFF303032),
                light = Color(0xFF2A2A2D),
                thick = Color(0xFF3C3C3E),
                disabled = Color(0xFF4D4D4F)
            ),
            semantics = UIKitThemeColors.UIKitSemanticsTheme(
                accent = UIKitThemeColors.UIKitMultiColorSchema(
                    primary = Color(0xFF0091FF)
                ),
                positive = UIKitThemeColors.UIKitMultiColorSchema(
                    primary = Color(0xFF30D158)
                ),
                warning = UIKitThemeColors.UIKitMultiColorSchema(
                    primary = Color(0xFFFFD600)
                ),
                negative = UIKitThemeColors.UIKitMultiColorSchema(
                    primary = Color(0xFFFF4245)
                )
            ),
            basicColors = UIKitThemeColors.UIKitBasicColorsTheme(
                white = UIKitThemeColors.UIKitMultiColorSchema(
                    primary = Color(0xFFF5F5F7)
                ),
                black = UIKitThemeColors.UIKitMultiColorSchema(
                    primary = Color(0xFF1D1D1F)
                ),
                blue = UIKitThemeColors.UIKitMultiColorSchema(
                    primary = Color(0xFF0091FF)
                ),
                green = UIKitThemeColors.UIKitMultiColorSchema(
                    primary = Color(0xFF30D158)
                ),
                yellow = UIKitThemeColors.UIKitMultiColorSchema(
                    primary = Color(0xFFFFD600)
                ),
                red = UIKitThemeColors.UIKitMultiColorSchema(
                    primary = Color(0xFFFF4245)
                ),
                mint = UIKitThemeColors.UIKitMultiColorSchema(
                    primary = Color(0xFF00DAC3)
                ),
                teal = UIKitThemeColors.UIKitMultiColorSchema(
                    primary = Color(0xFF00D2E0)
                ),
                cyan = UIKitThemeColors.UIKitMultiColorSchema(
                    primary = Color(0xFF3CD3FE)
                ),
                indigo = UIKitThemeColors.UIKitMultiColorSchema(
                    primary = Color(0xFF6D7CFF)
                ),
                purple = UIKitThemeColors.UIKitMultiColorSchema(
                    primary = Color(0xFFDB34F2)
                ),
                pink = UIKitThemeColors.UIKitMultiColorSchema(
                    primary = Color(0xFFFF375F)
                ),
                brown = UIKitThemeColors.UIKitMultiColorSchema(
                    primary = Color(0xFFB78A66)
                ),
                orange = UIKitThemeColors.UIKitMultiColorSchema(
                    primary = Color(0xFFFF9230)
                ),
            )
        )
    }

    override val materials: UIKitThemeMaterials
        @Composable @ReadOnlyComposable get() = UIKitThemeMaterials(
            ultraThin = UIKitAcrylicMaterial(
                blurRadius = 20.dp,
                tint = this.colors.surface.top,
                alpha = 0.48f
            ),
            thin = UIKitAcrylicMaterial(
                blurRadius = 20.dp,
                tint = this.colors.surface.top,
                alpha = 0.62f
            ),
            regular = UIKitAcrylicMaterial(
                blurRadius = 20.dp,
                tint = this.colors.surface.top,
                alpha = 0.84f
            ),
            thick = UIKitAcrylicMaterial(
                blurRadius = 20.dp,
                tint = this.colors.surface.top,
                alpha = 0.90f
            ),
            surfaceOverlay = UIKitThemeColors.UIKitSurfaceTheme(
                background = this.colors.surface.background.copy(0.42f),
                surfaceModal = this.colors.surface.surfaceModal.copy(0.42f),
                surface = this.colors.surface.surface.copy(0.42f),
                elevated = this.colors.surface.elevated.copy(0.42f),
                overlay = this.colors.surface.overlay.copy(0.42f),
                top = this.colors.surface.top.copy(0.42f),
                disabled = this.colors.surface.disabled.copy(0.62f),
            ),
            textOverlay = UIKitThemeColors.UIKitTextTheme(
                primary = this.colors.text.primary,
                secondary = this.colors.text.primary.copy(0.84f),
                tertiary = this.colors.text.primary.copy(0.62f),
                fourth = this.colors.text.primary.copy(0.42f),
                disabled = this.colors.text.disabled,
                reversed = this.colors.text.reversed
            ),
            strokeOverlay = UIKitThemeColors.UIKitStrokeTheme(
                primary = Color(0x60C8C8CD),
                light = Color(0x1EC8C8CD),
                thick = Color(0x9EC8C8CD),
                disabled = Color(0x38C8C8CD)
            )
        )

    override val elevations: UIKitThemeElevation
        @Composable @ReadOnlyComposable get() = UIKitThemeElevation(
            shadowL0 = listOf(
                UIKitShadowSchema(
                    radius = 0.dp,
                    spread = 0.dp,
                    offset = DpOffset(0.dp, 0.dp),
                    color = Color(0xFF000000),
                    alpha = 0f,
                    blendMode = BlendMode.Darken
                )
            ),
            shadowL1 = listOf(
                UIKitShadowSchema(
                    radius = 2.dp,
                    spread = 0.dp,
                    offset = DpOffset(0.dp, 1.dp),
                    color = Color(0xFF000000),
                    alpha = 0.04f,
                    blendMode = BlendMode.Darken
                ),
                UIKitShadowSchema(
                    radius = 8.dp,
                    spread = 0.dp,
                    offset = DpOffset(0.dp, 2.dp),
                    color = Color(0xFF000000),
                    alpha = 0.06f,
                    blendMode = BlendMode.Darken
                )
            ),
            shadowL2 = listOf(
                UIKitShadowSchema(
                    radius = 3.dp,
                    spread = 0.dp,
                    offset = DpOffset(0.dp, 1.dp),
                    color = Color(0xFF000000),
                    alpha = 0.06f,
                    blendMode = BlendMode.Darken
                ),
                UIKitShadowSchema(
                    radius = 16.dp,
                    spread = 0.dp,
                    offset = DpOffset(0.dp, 4.dp),
                    color = Color(0xFF000000),
                    alpha = 0.1f,
                    blendMode = BlendMode.Darken
                )
            ),
            shadowL3 = listOf(
                UIKitShadowSchema(
                    radius = 6.dp,
                    spread = 0.dp,
                    offset = DpOffset(0.dp, 1.dp),
                    color = Color(0xFF000000),
                    alpha = 0.08f,
                    blendMode = BlendMode.Darken
                ),
                UIKitShadowSchema(
                    radius = 32.dp,
                    spread = 0.dp,
                    offset = DpOffset(0.dp, 8.dp),
                    color = Color(0xFF000000),
                    alpha = 0.16f,
                    blendMode = BlendMode.Darken
                )
            ),
            shadowL4 = listOf(
                UIKitShadowSchema(
                    radius = 8.dp,
                    spread = 0.dp,
                    offset = DpOffset(0.dp, 4.dp),
                    color = Color(0xFF000000),
                    alpha = 0.1f,
                    blendMode = BlendMode.Darken
                ),
                UIKitShadowSchema(
                    radius = 48.dp,
                    spread = 0.dp,
                    offset = DpOffset(0.dp, 16.dp),
                    color = Color(0xFF000000),
                    alpha = 0.2f,
                    blendMode = BlendMode.Darken
                )
            ),
        )

    override val system: UIKitThemeSystem
        @Composable @ReadOnlyComposable get() = UIKitThemeSystem(
            applicationBackgroundColor = this.colors.surface.background,

            controlSurfaceColor = this.colors.surface.top,
            controlTextColor = this.colors.text.primary,
            controlBorderColor = this.colors.stroke.primary,

            controlAccentColor = this.colors.semantics.accent.primary,
            controlAccentTextColor = this.colors.basicColors.white.primary,
            controlAccentBorderColor = this.colors.semantics.accent.primary,

            controlDisabledColor = this.colors.surface.disabled,
            controlDisabledTextColor = this.colors.text.disabled,
            controlDisabledBorderColor = this.colors.stroke.disabled,

            controlSelectedColor = this.colors.surface.overlay,
            controlSelectedTextColor = this.colors.semantics.accent.primary,
            controlSelectedBorderColor = this.colors.semantics.accent.primary,

            cardSurfaceColor = when (val surface = LocalUIKitBackSurface.current) {
                is UIKitBackSurfaceType.Material -> this.materials.surfaceOverlay.surface
                is UIKitBackSurfaceType.Solid -> {
                    when (surface.color) {
                        this.colors.surface.background -> this.colors.surface.surface
                        this.colors.surface.surfaceModal -> this.colors.surface.elevated
                        this.colors.surface.elevated -> this.colors.surface.overlay
                        this.colors.surface.overlay -> this.colors.surface.top
                        else -> this.colors.surface.surface
                    }
                }
            },
            cardBorderColor = Color.Transparent,

            flyoutSurfaceColor = this.colors.surface.elevated,
            modalSurfaceColor = this.colors.surface.surfaceModal,
            modalMaskColor = Color.Black.copy(0.2f),

            gridColor = this.colors.stroke.primary,
            separatorColor = this.colors.stroke.primary,

            labelColor = this.colors.text.primary,
            headerTextColor = this.colors.text.primary,
            secondaryLabelColor = this.colors.text.secondary,
            tertiaryLabelColor = this.colors.text.tertiary,
            fourthLabelColor = this.colors.text.fourth,
            placeholderTextColor = this.colors.text.secondary,
            linkTextColor = this.colors.semantics.accent.primary,

            selectedTextBackgroundColor = this.colors.semantics.accent.primary.copy(0.3f),
            cursorColor = this.colors.semantics.accent.primary,

            indicationOverlay = Color(0xFFFFFFFF),
            hoverOverlay = Color(0x0DFFFFFF),
            pressOverlay = Color(0x17FFFFFF),
        )

    override val components: UIKitThemeComponents
        @Composable @ReadOnlyComposable get() = UIKitThemeComponents(
            buttonControl = UIKitThemeComponents.UIKitButtonControlTheme(
                surface = this.system.controlSurfaceColor,
                text = this.system.controlTextColor,
                border = this.system.controlBorderColor,
                surfaceDisabled = this.system.controlDisabledColor,
                textDisabled = this.system.controlDisabledTextColor,
                borderDisabled = this.system.controlDisabledBorderColor
            ),
            toggle = UIKitThemeComponents.UIKitToggleTheme(
                surface = this.colors.surface.surface,
                thumb = Color(0xFF7D7D7F),
                border = this.system.controlBorderColor,
                surfaceChecked = this.system.controlAccentColor,
                thumbChecked = this.colors.basicColors.white.primary,
                borderChecked = this.system.controlAccentColor,
                surfaceDisabled = this.system.controlDisabledColor,
                thumbDisabled = this.system.controlDisabledBorderColor,
                borderDisabled = this.system.controlDisabledBorderColor,
                surfaceCheckedDisabled = this.system.controlDisabledColor,
                thumbCheckedDisabled = this.system.controlDisabledBorderColor,
                borderCheckedDisabled = this.system.controlDisabledBorderColor
            ),
            menu = UIKitThemeComponents.UIKitMenuTheme(
                surface = this.colors.surface.surface,
                text = this.system.labelColor,
                border = this.system.controlBorderColor,
                itemSurface = Color.Transparent,
                itemBorder = Color.Transparent,
                separator = this.system.separatorColor,
                selectedSurface = this.system.controlSelectedColor,
                selectedText = this.system.controlSelectedTextColor,
                selectedBorder = this.system.controlSelectedBorderColor,
                disabledSurface = this.system.controlDisabledBorderColor,
                disabledText = this.system.controlDisabledTextColor,
                disabledBorder = this.system.controlDisabledBorderColor,
                disabledSeparator = this.colors.stroke.disabled
            ),
            card = UIKitThemeComponents.UIKitCardTheme(
                surface = this.colors.surface.surface,
                header = this.system.headerTextColor,
                label = this.system.labelColor,
                border = this.system.controlBorderColor,
                disabledSurface = this.system.controlDisabledColor,
                disabledHeader = this.system.controlDisabledTextColor,
                disabledLabel = this.system.controlDisabledTextColor,
                disabledBorder = this.system.controlDisabledBorderColor
            ),
            flyout = UIKitThemeComponents.UIKitFlyoutTheme(
                surface = if (LocalIsModal.current) this.system.modalSurfaceColor else this.system.flyoutSurfaceColor,
                border = this.system.controlBorderColor
            ),
            materialControl = UIKitThemeComponents.UIKitMaterialControlTheme(
                surface = this.colors.surface.top,
                border = this.materials.strokeOverlay.primary,
                label = this.system.labelColor,
                overlayIndicator = Color(0x40FFFFFF)
            )
        )
}

val UIKitDark: UIKitThemeDark
    get() {
        if (dark == null)
            dark = UIKitThemeDark()

        return dark!!
    }

private var dark: UIKitThemeDark? = null