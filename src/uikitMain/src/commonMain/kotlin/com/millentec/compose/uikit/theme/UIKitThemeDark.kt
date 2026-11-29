package com.millentec.compose.uikit.theme

import androidx.compose.ui.graphics.BlendMode
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.unit.DpOffset
import androidx.compose.ui.unit.dp

open class UIKitThemeDark: IUIKitTheme {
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
                    primary = Color(0xFF0091FF),
                    secondary = Color(0xFF1879D0),
                    tertiary = Color(0xFF1F5F9E),
                    fourth = Color(0xFF1E334C)
                ),
                positive = UIKitThemeColors.UIKitMultiColorSchema(
                    primary = Color(0xFF30D158),
                    secondary = Color(0xFF34A34E),
                    tertiary = Color(0xFF317D41),
                    fourth = Color(0xFF243E29)
                ),
                warning = UIKitThemeColors.UIKitMultiColorSchema(
                    primary = Color(0xFFFFD600),
                    secondary = Color(0xFFCFA721),
                    tertiary = Color(0xFF9D802A),
                    fourth = Color(0xFF493F24)
                ),
                negative = UIKitThemeColors.UIKitMultiColorSchema(
                    primary = Color(0xFFFF4245),
                    secondary = Color(0xFFD03737),
                    tertiary = Color(0xFF9F3231),
                    fourth = Color(0xFF4C2423)
                )
            ),
            basicColors = UIKitThemeColors.UIKitBasicColorsTheme(
                white = Color(0xFFF5F5F7),
                black = Color(0xFF1D1D1F),
                blue = UIKitThemeColors.UIKitMultiColorSchema(
                    primary = Color(0xFF0091FF),
                    secondary = Color(0xFF216FBA),
                    tertiary = Color(0xFF265282),
                    fourth = Color(0xFF212C3A)
                ),
                green = UIKitThemeColors.UIKitMultiColorSchema(
                    primary = Color(0xFF30D158),
                    secondary = Color(0xFF369A4A),
                    tertiary = Color(0xFF326D3D),
                    fourth = Color(0xFF253328)
                ),
                yellow = UIKitThemeColors.UIKitMultiColorSchema(
                    primary = Color(0xFFFFD600),
                    secondary = Color(0xFFB99D2C),
                    tertiary = Color(0xFF806F30),
                    fourth = Color(0xFF373427)
                ),
                red = UIKitThemeColors.UIKitMultiColorSchema(
                    primary = Color(0xFFFF4245),
                    secondary = Color(0xFFBB3D3C),
                    tertiary = Color(0xFF833634),
                    fourth = Color(0xFF3A2626)
                ),
                mint = UIKitThemeColors.UIKitMultiColorSchema(
                    primary = Color(0xFF00DAC3),
                    secondary = Color(0xFF2CA091),
                    tertiary = Color(0xFF2F7168),
                    fourth = Color(0xFF253433)
                ),
                teal = UIKitThemeColors.UIKitMultiColorSchema(
                    primary = Color(0xFF00D2E0),
                    secondary = Color(0xFF2B9AA4),
                    tertiary = Color(0xFF2F6D74),
                    fourth = Color(0xFF253336)
                ),
                cyan = UIKitThemeColors.UIKitMultiColorSchema(
                    primary = Color(0xFF3CD3FE),
                    secondary = Color(0xFF3D9BB9),
                    tertiary = Color(0xFF376E81),
                    fourth = Color(0xFF263339)
                ),
                indigo = UIKitThemeColors.UIKitMultiColorSchema(
                    primary = Color(0xFF6D7CFF),
                    secondary = Color(0xFF5461BA),
                    tertiary = Color(0xFF414A83),
                    fourth = Color(0xFF272A3A)
                ),
                purple = UIKitThemeColors.UIKitMultiColorSchema(
                    primary = Color(0xFFDB34F2),
                    secondary = Color(0xFFA136B1),
                    tertiary = Color(0xFF72327D),
                    fourth = Color(0xFF352539)
                ),
                pink = UIKitThemeColors.UIKitMultiColorSchema(
                    primary = Color(0xFFFF375F),
                    secondary = Color(0xFFBB384D),
                    tertiary = Color(0xFF83333D),
                    fourth = Color(0xFF3A2528)
                ),
                brown = UIKitThemeColors.UIKitMultiColorSchema(
                    primary = Color(0xFFB78A66),
                    secondary = Color(0xFF886952),
                    tertiary = Color(0xFF624E40),
                    fourth = Color(0xFF302B29)
                ),
                orange = UIKitThemeColors.UIKitMultiColorSchema(
                    primary = Color(0xFFFF9230),
                    secondary = Color(0xFFB96F34),
                    tertiary = Color(0xFF815331),
                    fourth = Color(0xFF382C26)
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

            indicationOverlay = Color(0xFFFFFFFF),
            hoverOverlay = Color(0x0DFFFFFF),
            pressOverlay = Color(0x17FFFFFF),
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
                surfaceModal = this.colors.surface.surfaceModal,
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
}