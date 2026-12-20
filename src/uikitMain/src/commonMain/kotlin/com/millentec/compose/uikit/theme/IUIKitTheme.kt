package com.millentec.compose.uikit.theme

import androidx.compose.runtime.*
import androidx.compose.ui.graphics.Color
import kotlin.uuid.Uuid

/**
 * UIKit 主题接口, 包含 UIKit 所有可主题化 DesignTokens
 *
 * ## 使用
 * 你需要使用 [UIKitTheme] 为你的页面应用主题, 一般将其放置于最顶层, 其下的所有元素都会使用传入的主题
 *
 * 你可以选择内置主题的其一或自定义主题传入 UIKitTheme, [Light] (等价于 [UIKitThemeLight]), [Dark] (等价于 [UIKitThemeDark])  或 [Default] (等价于 [Light])
 *
 * ## 自定义主题
 * 实现该接口即可自定义主题, 但你不应该直接实现 [IUIKitTheme], 你需要继承 [UIKitThemeLight] 或 [UIKitThemeDark] 并覆写你需要的字段以创建派生主题
 */
sealed interface IUIKitTheme {
    val colors: UIKitThemeColors
    val materials: UIKitThemeMaterials @Composable @ReadOnlyComposable get
    val elevations: UIKitThemeElevation @Composable @ReadOnlyComposable get
    val system: UIKitThemeSystem @Composable @ReadOnlyComposable get
    val components: UIKitThemeComponents @Composable @ReadOnlyComposable get

    companion object {
        val Default: IUIKitTheme
            get() = UIKitThemeLight()
        val Light: IUIKitTheme
            get() = UIKitThemeLight()
        val Dark: IUIKitTheme
            get() = UIKitThemeDark()
    }
}

sealed class UIKitBasicTheme: IUIKitTheme {
    protected val uuid = Uuid.random().toString()

    override fun equals(other: Any?): Boolean {
        return other is UIKitBasicTheme && other.uuid == uuid
    }

    override fun hashCode(): Int {
        return uuid.hashCode()
    }

    override fun toString(): String {
        return "UIKitTheme(uuid=$uuid)"
    }
}

val LocalUIKitTheme = staticCompositionLocalOf { IUIKitTheme.Default }

sealed class UIKitBackSurfaceType {
    sealed class Material: UIKitBackSurfaceType() {
        object Thin: Material()
        object UltraThin: Material()
        object Regular: Material()
        object Thick: Material()
    }

    data class Solid(val color: Color): UIKitBackSurfaceType()
}

val LocalUIKitBackSurface = compositionLocalOf<UIKitBackSurfaceType> { error("Back surface not initialized.") }
val LocalIsModal = compositionLocalOf { false }

val UIKitTheme: IUIKitTheme
    @Composable @ReadOnlyComposable get() = LocalUIKitTheme.current
val UIKitColors: UIKitThemeColors
    @Composable @ReadOnlyComposable get() = LocalUIKitTheme.current.colors
val UIKitMaterials: UIKitThemeMaterials
    @Composable @ReadOnlyComposable get() = LocalUIKitTheme.current.materials
val UIKitElevations: UIKitThemeElevation
    @Composable @ReadOnlyComposable get() = LocalUIKitTheme.current.elevations
val UIKitSystemColors: UIKitThemeSystem
    @Composable @ReadOnlyComposable get() = LocalUIKitTheme.current.system
val UIKitComponentsTheme: UIKitThemeComponents
    @Composable @ReadOnlyComposable get() = LocalUIKitTheme.current.components

@Composable
fun UIKitTheme(theme: IUIKitTheme, content: @Composable () -> Unit) {
    CompositionLocalProvider(LocalUIKitTheme provides theme) {
        content()
    }
}
