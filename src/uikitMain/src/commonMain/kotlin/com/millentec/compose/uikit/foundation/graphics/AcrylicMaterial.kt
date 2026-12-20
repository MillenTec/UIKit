package com.millentec.compose.uikit.foundation.graphics

import androidx.compose.runtime.Composable
import androidx.compose.runtime.remember
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.LocalDensity
import androidx.compose.ui.unit.Dp
import com.millentec.compose.uikit.theme.UIKitAcrylicMaterial
import com.millentec.compose.uikit.theme.token.UIKitShape
import com.skydoves.cloudy.Sky
import com.skydoves.cloudy.cloudy
import com.skydoves.cloudy.rememberSky
import com.skydoves.cloudy.sky

class UIKitAcrylicMaterialState {
    internal var _sky: Sky

    internal constructor(sky: Sky) {
        _sky = sky
    }

    fun invalidate() {
        _sky.invalidate()
    }

    fun invalidate(durationMillis: Long) {
        _sky.invalidate(durationMillis)
    }
}

@Composable
fun rememberAcrylicMaterialState(): UIKitAcrylicMaterialState {
    val sky = rememberSky()
    return remember(sky) { UIKitAcrylicMaterialState(sky) }
}

@Composable
fun Modifier.acrylicMaterial(
    state: UIKitAcrylicMaterialState,
    acrylicMaterial: UIKitAcrylicMaterial,
    shape: UIKitShape,
    enabled: Boolean = true,
): Modifier {
    return this.cloudy(
        enabled = enabled,
        shape = shape,
        sky = state._sky,
        tint = acrylicMaterial.tint,
        radius = (acrylicMaterial.blurRadius * LocalDensity.current.density).value.toInt(),
        cpuBlurEnabled = false
    )
}

@Composable
fun Modifier.acrylicMaterialSource(
    state: UIKitAcrylicMaterialState
) = this.sky(state._sky)

@Composable
fun Modifier.selfBlur(
    radius: Dp,
) = this.cloudy(
    radius = (radius * LocalDensity.current.density).value.toInt()
)