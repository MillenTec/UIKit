package com.millentec.compose.uikit.foundation.graphics

import androidx.compose.ui.graphics.Color
import kotlin.math.*

private const val RAD_TO_DEG = 180.0 / PI
private const val DEG_TO_RAD = PI / 180.0

private fun Double.radToDeg(): Double = this * RAD_TO_DEG
private fun Double.degToRad(): Double = this * DEG_TO_RAD

/**
 * 使用 OKLCH 色彩空间插值混合颜色
 * （感知均匀，色相沿色环最短路径过渡，保持色彩鲜艳度）
 *
 * @param other 要混入的颜色
 * @param fraction [other] 在结果中的占比，范围 0.0 ~ 1.0
 * @return 混合后的新颜色
 */
fun Color.mixOf(other: Color, fraction: Float): Color {
    val t = fraction.coerceIn(0f, 1f)
    val lch1 = toOkLab().toOkLch()
    val lch2 = other.toOkLab().toOkLch()

    // 色相沿最短路径插值（处理 0°/360° 环绕问题）
    var dh = lch2.h - lch1.h
    if (dh > 180f) dh -= 360f
    if (dh < -180f) dh += 360f

    // 若一端为无彩色（C≈0），直接采用另一端的色相，避免脏色
    val hStart = if (lch1.c < 1e-4f) lch2.h else lch1.h
    val hEnd = if (lch2.c < 1e-4f) lch1.h else lch1.h + dh

    val mixedLch = OkLch(
        l = lch1.l + (lch2.l - lch1.l) * t,
        c = lch1.c + (lch2.c - lch1.c) * t,
        h = hStart + (hEnd - hStart) * t
    )
    val rgb = mixedLch.toOkLab().toSrgb()
    return Color(
        red = rgb.r.coerceIn(0.0, 1.0).toFloat(),
        green = rgb.g.coerceIn(0.0, 1.0).toFloat(),
        blue = rgb.b.coerceIn(0.0, 1.0).toFloat(),
        alpha = alpha + (other.alpha - alpha) * t
    )
}

private data class OkLab(val l: Double, val a: Double, val b: Double)
private data class OkLch(val l: Double, val c: Double, val h: Double)
private data class Rgb(val r: Double, val g: Double, val b: Double)

private fun Color.toOkLab(): OkLab {
    // sRGB -> 线性 RGB
    val r = srgbToLinear(red.toDouble())
    val g = srgbToLinear(green.toDouble())
    val b = srgbToLinear(blue.toDouble())

    // 线性 RGB -> LMS
    val l = 0.4122214708 * r + 0.5363325363 * g + 0.0514459929 * b
    val m = 0.2119034982 * r + 0.6806995451 * g + 0.1073969566 * b
    val s = 0.0883024619 * r + 0.2817188376 * g + 0.6299787005 * b

    val l_ = cbrt(l)
    val m_ = cbrt(m)
    val s_ = cbrt(s)

    return OkLab(
        l = 0.2104542553 * l_ + 0.7936177850 * m_ - 0.0040720468 * s_,
        a = 1.9779984951 * l_ - 2.4285922050 * m_ + 0.4505937099 * s_,
        b = 0.0259040371 * l_ + 0.7827717662 * m_ - 0.8086757660 * s_
    )
}

private fun OkLab.toOkLch(): OkLch = OkLch(
    l = l,
    c = sqrt(a * a + b * b),
    h = atan2(b, a).radToDeg()
)

private fun OkLch.toOkLab(): OkLab {
    val rad = h.degToRad()
    return OkLab(
        l = l,
        a = c * cos(rad),
        b = c * sin(rad)
    )
}

private fun OkLab.toSrgb(): Rgb {
    val l_ = l + 0.3963377774 * a + 0.2158037573 * b
    val m_ = l - 0.1055613458 * a - 0.0638541728 * b
    val s_ = l - 0.0894841775 * a - 1.2914855480 * b

    val l3 = l_ * l_ * l_
    val m3 = m_ * m_ * m_
    val s3 = s_ * s_ * s_

    return Rgb(
        r = linearToSrgb(4.0767416621 * l3 - 3.3077115913 * m3 + 0.2309699292 * s3),
        g = linearToSrgb(-1.2684380046 * l3 + 2.6097574011 * m3 - 0.3413193965 * s3),
        b = linearToSrgb(-0.0041960863 * l3 - 0.7034186147 * m3 + 1.7076147010 * s3)
    )
}

private fun srgbToLinear(c: Double): Double =
    if (c <= 0.04045) c / 12.92 else ((c + 0.055) / 1.055).pow(2.4)

private fun linearToSrgb(c: Double): Double =
    if (c <= 0.0031308) c * 12.92 else 1.055 * c.pow(1 / 2.4) - 0.055