package com.millentec.compose.uikit.theme

import androidx.compose.ui.graphics.BlendMode
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.unit.DpOffset
import androidx.compose.ui.unit.dp

open class UIKitThemeLight: IUIKitTheme {
    override fun equals(other: Any?): Boolean {
        return if (other is IUIKitTheme) {
            this.colors == other.colors
                    && this.materials == other.materials
                    && this.elevations == other.elevations
                    && this.system == other.system
                    && this.components === other.components
        } else false
    }

    override fun toString(): String {
        return "UIKitTheme(colors=$colors, material=$materials, elevation=$elevations, system=$system, components=$components)"
    }

    override fun hashCode(): Int {
        var result = colors.hashCode()
        result = 31 * result + materials.hashCode()
        result = 31 * result + elevations.hashCode()
        result = 31 * result + system.hashCode()
        result = 31 * result + components.hashCode()
        return result
    }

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
                    primary = Color(0xFF0071E3),
                    secondary = Color(0xFF5B99EC),
                    tertiary = Color(0xFF8FB8F2),
                    fourth = Color(0xFFD7E3F6)
                ),
                positive = UIKitThemeColors.UIKitMultiColorSchema(
                    primary = Color(0xFF34C759),
                    secondary = Color(0xFF7AD588),
                    tertiary = Color(0xFFA6E1AE),
                    fourth = Color(0xFFDFEFE2)
                ),
                warning = UIKitThemeColors.UIKitMultiColorSchema(
                    primary = Color(0xFFFFCC00),
                    secondary = Color(0xFFFCD974),
                    tertiary = Color(0xFFFAE3A4),
                    fourth = Color(0xFFF7F0E0)
                ),
                negative = UIKitThemeColors.UIKitMultiColorSchema(
                    primary = Color(0xFFFF383C),
                    secondary = Color(0xFFFF8077),
                    tertiary = Color(0xFFFFAAA2),
                    fourth = Color(0xFFFCDFDD)
                )
            ),
            basicColors = UIKitThemeColors.UIKitBasicColorsTheme(
                white = Color(0xFFF5F5F7),
                black = Color(0xFF1D1D1F),
                blue = UIKitThemeColors.UIKitMultiColorSchema(
                    primary = Color(0xFF0088FF),
                    secondary = Color(0xFF63A9FF),
                    tertiary = Color(0xFF95C4FF),
                    fourth = Color(0xFFD9E7FA)
                ),
                green = UIKitThemeColors.UIKitMultiColorSchema(
                    primary = Color(0xFF34C759),
                    secondary = Color(0xFF7AD588),
                    tertiary = Color(0xFFA6E1AE),
                    fourth = Color(0xFFDFEFE2)
                ),
                yellow = UIKitThemeColors.UIKitMultiColorSchema(
                    primary = Color(0xFFFFCC00),
                    secondary = Color(0xFFFCD974),
                    tertiary = Color(0xFFFAE3A4),
                    fourth = Color(0xFFF7F0E0)
                ),
                red = UIKitThemeColors.UIKitMultiColorSchema(
                    primary = Color(0xFFFF383C),
                    secondary = Color(0xFFFF8077),
                    tertiary = Color(0xFFFFAAA2),
                    fourth = Color(0xFFFCDFDD)
                ),
                mint = UIKitThemeColors.UIKitMultiColorSchema(
                    primary = Color(0xFF00C8B3),
                    secondary = Color(0xFF73D5C6),
                    tertiary = Color(0xFFA3E0D6),
                    fourth = Color(0xFFDEEFED)
                ),
                teal = UIKitThemeColors.UIKitMultiColorSchema(
                    primary = Color(0xFF00C3D0),
                    secondary = Color(0xFF72D2DB),
                    tertiary = Color(0xFFA2DEE4),
                    fourth = Color(0xFFDEEEF2)
                ),
                cyan = UIKitThemeColors.UIKitMultiColorSchema(
                    primary = Color(0xFF00C0E8),
                    secondary = Color(0xFF72D0ED),
                    tertiary = Color(0xFFA2DDF1),
                    fourth = Color(0xFFDEEEF5)
                ),
                indigo = UIKitThemeColors.UIKitMultiColorSchema(
                    primary = Color(0xFF6155F5),
                    secondary = Color(0xFF8388FA),
                    tertiary = Color(0xFFA6AEFC),
                    fourth = Color(0xFFDDE0FA)
                ),
                purple = UIKitThemeColors.UIKitMultiColorSchema(
                    primary = Color(0xFFCB30E0),
                    secondary = Color(0xFFDA76E9),
                    tertiary = Color(0xFFE5A3EF),
                    fourth = Color(0xFFF1DDF5)
                ),
                pink = UIKitThemeColors.UIKitMultiColorSchema(
                    primary = Color(0xFFFF2D55),
                    secondary = Color(0xFFFF7C85),
                    tertiary = Color(0xFFFFA7AB),
                    fourth = Color(0xFFFCDEE0)
                ),
                brown = UIKitThemeColors.UIKitMultiColorSchema(
                    primary = Color(0xFFAC7F5E),
                    secondary = Color(0xFFC19F88),
                    tertiary = Color(0xFFD3BBAC),
                    fourth = Color(0xFFEBE4E1)
                ),
                orange = UIKitThemeColors.UIKitMultiColorSchema(
                    primary = Color(0xFFFF8D28),
                    secondary = Color(0xFFFFAD72),
                    tertiary = Color(0xFFFEC5A0),
                    fourth = Color(0xFFF9E7DE)
                ),
            )
        )
    }

    override val materials: UIKitThemeMaterials by lazy {
        UIKitThemeMaterials(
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
    }

    override val elevations: UIKitThemeElevation by lazy {
        UIKitThemeElevation(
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
    }

    override val system: UIKitThemeSystem by lazy {
        UIKitThemeSystem(
            controlSurfaceColor = this.colors.surface.top,
            controlTextColor = this.colors.text.primary,
            controlBorderColor = this.colors.stroke.primary,

            controlAccentColor = this.colors.semantics.accent.primary,
            controlAccentTextColor = this.colors.basicColors.white,
            controlAccentBorderColor = this.colors.semantics.accent.primary,

            controlDisabledColor = this.colors.surface.disabled,
            controlDisabledTextColor = this.colors.text.disabled,
            controlDisabledBorderColor = this.colors.stroke.disabled,

            controlSelectedColor = this.colors.surface.overlay,
            controlSelectedTextColor = this.colors.semantics.accent.primary,
            controlSelectedBorderColor = this.colors.semantics.accent.primary,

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

            indicationOverlay = Color(0xFF000000),
            hoverOverlay = Color(0x0D000000),
            pressOverlay = Color(0x17000000),
        )
    }

    override val components: UIKitThemeComponents by lazy {
        UIKitThemeComponents(
            buttonControl = UIKitThemeComponents.UIKitButtonControlTheme(
                surface = this.system.controlSurfaceColor,
                text = this.system.controlTextColor,
                border = this.system.controlBorderColor,
                surfaceDisabled = this.system.controlDisabledColor,
                textDisabled = this.system.controlDisabledTextColor,
                borderDisabled = this.system.controlDisabledBorderColor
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
                surface = this.colors.surface.elevated,
                surfaceModal = this.colors.surface.background,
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
}