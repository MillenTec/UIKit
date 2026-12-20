package com.millentec.compose.uikit.theme

import androidx.compose.runtime.Composable
import androidx.compose.runtime.ReadOnlyComposable
import androidx.compose.ui.graphics.BlendMode
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.unit.DpOffset
import androidx.compose.ui.unit.dp

open class UIKitThemeLight : UIKitBasicTheme() {
    override val colors: UIKitThemeColors by lazy {
        UIKitThemeColors(
            surface = UIKitThemeColors.UIKitSurfaceTheme(
                background = Color(0xFFFFFFFF),
                surfaceModal = Color(0xFFF9F9FA),
                surface = Color(0xFFF5F5F7),
                elevated = Color(0xFFEFEFF4),
                overlay = Color(0xFFE8E8ED),
                top = Color(0xFFE2E2E7),
                disabled = Color(0xFFEFEFF2)
            ),
            text = UIKitThemeColors.UIKitTextTheme(
                primary = Color(0xFF1D1D1F),
                secondary = Color(0xFF8A8A8E),
                tertiary = Color(0xFFC4C4C6),
                fourth = Color(0xFFDCDCDD),
                disabled = Color(0xFFB9B9BB),
                reversed = Color(0xFFF5F5F7)
            ),
            stroke = UIKitThemeColors.UIKitStrokeTheme(
                primary = Color(0xFFE8E8ED),
                light = Color(0xFFEEEEF1),
                thick = Color(0xFFE0E0E2),
                disabled = Color(0xFFB9B9BB)
            ),
            semantics = UIKitThemeColors.UIKitSemanticsTheme(
                accent = UIKitThemeColors.UIKitMultiColorSchema(
                    primary = Color(0xFF0071E3)
                ),
                positive = UIKitThemeColors.UIKitMultiColorSchema(
                    primary = Color(0xFF34C759)
                ),
                warning = UIKitThemeColors.UIKitMultiColorSchema(
                    primary = Color(0xFFFFCC00)
                ),
                negative = UIKitThemeColors.UIKitMultiColorSchema(
                    primary = Color(0xFFFF383C)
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
                    primary = Color(0xFF0088FF)
                ),
                green = UIKitThemeColors.UIKitMultiColorSchema(
                    primary = Color(0xFF34C759)
                ),
                yellow = UIKitThemeColors.UIKitMultiColorSchema(
                    primary = Color(0xFFFFCC00)
                ),
                red = UIKitThemeColors.UIKitMultiColorSchema(
                    primary = Color(0xFFFF383C)
                ),
                mint = UIKitThemeColors.UIKitMultiColorSchema(
                    primary = Color(0xFF00C8B3)
                ),
                teal = UIKitThemeColors.UIKitMultiColorSchema(
                    primary = Color(0xFF00C3D0)
                ),
                cyan = UIKitThemeColors.UIKitMultiColorSchema(
                    primary = Color(0xFF00C0E8)
                ),
                indigo = UIKitThemeColors.UIKitMultiColorSchema(
                    primary = Color(0xFF6155F5)
                ),
                purple = UIKitThemeColors.UIKitMultiColorSchema(
                    primary = Color(0xFFCB30E0)
                ),
                pink = UIKitThemeColors.UIKitMultiColorSchema(
                    primary = Color(0xFFFF2D55)
                ),
                brown = UIKitThemeColors.UIKitMultiColorSchema(
                    primary = Color(0xFFAC7F5E)
                ),
                orange = UIKitThemeColors.UIKitMultiColorSchema(
                    primary = Color(0xFFFF8D28)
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

            controlSurfaceColor = when (LocalUIKitBackSurface.current) {
                is UIKitBackSurfaceType.Material -> this.materials.surfaceOverlay.top
                is UIKitBackSurfaceType.Solid -> this.colors.surface.top
            },
            controlTextColor = this.colors.text.primary,
            controlBorderColor = when (LocalUIKitBackSurface.current) {
                is UIKitBackSurfaceType.Material -> this.materials.strokeOverlay.primary
                is UIKitBackSurfaceType.Solid -> this.colors.stroke.primary
            },

            controlAccentColor = this.colors.semantics.accent.primary,
            controlAccentTextColor = this.colors.basicColors.white.primary,
            controlAccentBorderColor = this.colors.semantics.accent.primary,

            controlDisabledColor = when (LocalUIKitBackSurface.current) {
                is UIKitBackSurfaceType.Material -> this.materials.surfaceOverlay.disabled
                is UIKitBackSurfaceType.Solid -> this.colors.surface.disabled
            },
            controlDisabledTextColor = when (LocalUIKitBackSurface.current) {
                is UIKitBackSurfaceType.Material -> this.materials.textOverlay.primary
                is UIKitBackSurfaceType.Solid -> this.colors.text.primary
            },
            controlDisabledBorderColor = when (LocalUIKitBackSurface.current) {
                is UIKitBackSurfaceType.Material -> this.materials.strokeOverlay.disabled
                is UIKitBackSurfaceType.Solid -> this.colors.stroke.disabled
            },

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
            modalSurfaceColor = this.colors.surface.background,
            modalMaskColor = Color.Black.copy(0.2f),

            gridColor = when (LocalUIKitBackSurface.current) {
                is UIKitBackSurfaceType.Material -> this.materials.strokeOverlay.primary
                is UIKitBackSurfaceType.Solid -> this.colors.stroke.primary
            },
            separatorColor = when (LocalUIKitBackSurface.current) {
                is UIKitBackSurfaceType.Material -> this.materials.strokeOverlay.primary
                is UIKitBackSurfaceType.Solid -> this.colors.stroke.primary
            },

            labelColor = when (LocalUIKitBackSurface.current) {
                is UIKitBackSurfaceType.Material -> this.materials.textOverlay.primary
                is UIKitBackSurfaceType.Solid -> this.colors.text.primary
            },
            headerTextColor = when (LocalUIKitBackSurface.current) {
                is UIKitBackSurfaceType.Material -> this.materials.textOverlay.primary
                is UIKitBackSurfaceType.Solid -> this.colors.text.primary
            },
            secondaryLabelColor = when (LocalUIKitBackSurface.current) {
                is UIKitBackSurfaceType.Material -> this.materials.textOverlay.secondary
                is UIKitBackSurfaceType.Solid -> this.colors.text.secondary
            },
            tertiaryLabelColor = when (LocalUIKitBackSurface.current) {
                is UIKitBackSurfaceType.Material -> this.materials.textOverlay.tertiary
                is UIKitBackSurfaceType.Solid -> this.colors.text.tertiary
            },
            fourthLabelColor = when (LocalUIKitBackSurface.current) {
                is UIKitBackSurfaceType.Material -> this.materials.textOverlay.fourth
                is UIKitBackSurfaceType.Solid -> this.colors.text.fourth
            },
            placeholderTextColor = when (LocalUIKitBackSurface.current) {
                is UIKitBackSurfaceType.Material -> this.materials.textOverlay.secondary
                is UIKitBackSurfaceType.Solid -> this.colors.text.secondary
            },
            linkTextColor = this.colors.semantics.accent.primary,

            selectedTextBackgroundColor = this.colors.semantics.accent.primary.copy(0.3f),
            cursorColor = this.colors.semantics.accent.primary,

            indicationOverlay = Color(0xFF000000),
            hoverOverlay = Color(0x0D000000),
            pressOverlay = Color(0x17000000),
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
                thumb = Color(0xFF666668),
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
                overlayIndicator = Color(0x401D1D1F)
            )
        )
}

val UIKitLight: UIKitThemeLight
    get() {
        if (light == null)
            light = UIKitThemeLight()

        return light!!
    }

private var light: UIKitThemeLight? = null